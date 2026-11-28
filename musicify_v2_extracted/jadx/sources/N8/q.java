package N8;

import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface q {
    d getMetricImpressionLogger();

    String getMetricPage();

    String getMetricPageContext();

    HashMap<String, Object> getMetricPageDetails();

    String getMetricPageId();

    String getMetricPageSearchTerm();

    String getMetricPageType();

    String getMetricPageUrl();

    String getRefApp();

    String getRefUrl();

    boolean isMetricEnabled();

    boolean isMetricImpressionEnabled();

    boolean isPageReadyForMetric();
}
