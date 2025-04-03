module org.openmarkov.learning.algorithm.scoreandsearch {
	requires org.openmarkov.core;
	requires org.openmarkov.learning.core;
	requires org.openmarkov.plugin;
    requires java.desktop;
    
    exports org.openmarkov.learning.algorithm.scoreAndSearch;
	exports org.openmarkov.learning.algorithm.scoreAndSearch.metric;
	exports org.openmarkov.learning.algorithm.scoreAndSearch.metric.annotation;
	exports org.openmarkov.learning.algorithm.scoreAndSearch.metric.util;

}
