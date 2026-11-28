package p282N8;

import java.util.HashMap;

/* JADX INFO: renamed from: N8.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC3945q {
    C3932d getMetricImpressionLogger();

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
