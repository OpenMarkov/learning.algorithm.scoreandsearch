package org.openmarkov.learning.algorithm.scoreAndSearch;

import org.openmarkov.core.exception.ConstraintViolationException;
import org.openmarkov.core.exception.NodeNotFoundException;
import org.openmarkov.core.exception.ProbNodeNotFoundException;
import org.openmarkov.core.learning.algorithm.LearningAlgorithm;
import org.openmarkov.core.learning.editionsgenerator.EditionsGenerator;
import org.openmarkov.core.learning.util.ModelNetUse;
import org.openmarkov.core.model.graph.Link;
import org.openmarkov.core.model.network.ProbNet;
import org.openmarkov.core.model.network.ProbNode;
import org.openmarkov.core.model.network.constraint.ModelNetworkConstraint;

/** This class implements the basic structure of any algorithm based on the
 * score-and-search approach.
 * The particular behavior of each algorithm is given by the 
 * <code>editionsGenerator</code> class.
 * @author joliva
 * @author manuel
 * @author fjdiez
 * @version 1.0
 * @since OpenMarkov 1.0 */
public abstract class ScoreAndSearchAlgorithm extends LearningAlgorithm {
    
    /**
     * Constructor for ScoreAndSearchAlgorithm.
     * @param learnedNet
     * @param modelNet
     * @param editionsGenerator
     * @param cases
     */
    public ScoreAndSearchAlgorithm (EditionsGenerator editionsGenerator,
                                    double alpha)
    {
        super (editionsGenerator, alpha);
    }

	/**
	 * Initializes the algorithm depending on the model net use selected
	 * by the user.
	 * @param boolean[] modelNetUse use of the model net selected by the user.
	 * @param <code>ProbNet</code> modelNet model network used to initialize
	 * the algorithm.
	 * @throws ProbNodeNotFoundException 
	 * @throws NodeNotFoundException 
	 */
    @Override
    public void init(int[][] cases, ProbNet probNet, ProbNet modelNet, ModelNetUse modelNetUse) {
    	
    	/* If the option "Use only nodes" is not selected, we add
    	 * the links of the model net to the learnedNet we are going to 
    	 * learn.
    	 */
    	if(!modelNetUse.isOnlyUseNodes() && (modelNet != null)){
            for (Link link : modelNet.getGraph ().getLinks ())
            {
                try
                {
                    probNet.addLink (probNet.getVariable (((ProbNode) link.getNode1 ().getObject ()).getVariable ().getName ()),
                                     probNet.getVariable (((ProbNode) link.getNode2 ().getObject ()).getVariable ().getName ()),
                                        link.isDirected ());
                }
                catch (NodeNotFoundException e)
                {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                catch (ProbNodeNotFoundException e)
                {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        	
        	try {
        	    probNet.addConstraint(new ModelNetworkConstraint(modelNetUse, 
    					modelNet), false);
    		} catch (ConstraintViolationException e) {
    		}
    	}
    }

}
