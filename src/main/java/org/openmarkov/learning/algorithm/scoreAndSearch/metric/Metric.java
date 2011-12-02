package org.openmarkov.learning.algorithm.scoreAndSearch.metric;

import org.openmarkov.core.action.PNEdit;
import org.openmarkov.core.action.PNUndoableEditListener;
import org.openmarkov.core.model.network.ProbNet;

/** This abstract class defines the basic elements of a metric.
 * @author joliva
 * @author manuel
 * @author fjdiez
 * @author ibermejo
 * @version 1.1
 * @since OpenMarkov 1.0 */
public abstract class Metric implements PNUndoableEditListener{
	
    // Attributes
    // Constructor
    /**
     */
    public Metric() {}
    
    //Methods
    /**
     * Scores the network with the given edition.
     * @param probNet
     * @param cases
     * @param edition
     * @return
     */
    public abstract double score(ProbNet probNet, int[][] cases, PNEdit edition);

    /**
     * Scores the network
     * @param probNet
     * @param cases
     * @return
     */
    public abstract double score(ProbNet probNet, int[][] cases);
    
    /** @return <code>String</code> with the class name */
    @Override
    public String toString() {
        return this.getClass().getName();
    }
}
