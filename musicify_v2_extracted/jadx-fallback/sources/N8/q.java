package N8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface q {
    N8.d getMetricImpressionLogger();

    java.lang.String getMetricPage();

    java.lang.String getMetricPageContext();

    java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails();

    java.lang.String getMetricPageId();

    java.lang.String getMetricPageSearchTerm();

    java.lang.String getMetricPageType();

    java.lang.String getMetricPageUrl();

    java.lang.String getRefApp();

    java.lang.String getRefUrl();

    boolean isMetricEnabled();

    boolean isMetricImpressionEnabled();

    boolean isPageReadyForMetric();
}
