package N8;

import com.apple.android.music.AMApplicationObserver;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class b implements q {
    @Override // N8.q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public final d getF26924a() {
        return null;
    }

    @Override // N8.q
    public String getMetricPage() {
        return "";
    }

    @Override // N8.q
    public String getMetricPageContext() {
        return "";
    }

    @Override // N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // N8.q
    public String getMetricPageId() {
        return "";
    }

    @Override // N8.q
    public final String getMetricPageSearchTerm() {
        return null;
    }

    @Override // N8.q
    public String getMetricPageType() {
        return "";
    }

    @Override // N8.q
    public String getMetricPageUrl() {
        return "";
    }

    @Override // N8.q
    public String getRefApp() {
        return "";
    }

    @Override // N8.q
    public String getRefUrl() {
        return null;
    }

    @Override // N8.q
    /* JADX INFO: renamed from: isMetricEnabled */
    public boolean getF48986g0() {
        return this instanceof AMApplicationObserver.a;
    }

    @Override // N8.q
    public final boolean isMetricImpressionEnabled() {
        return false;
    }

    @Override // N8.q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public boolean getIsPageReadyForMetric() {
        return this instanceof Q9.b;
    }
}
