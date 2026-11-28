package p282N8;

import com.apple.android.music.AMApplicationObserver;
import java.util.HashMap;
import p345Q9.C4758b;

/* JADX INFO: renamed from: N8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3930b implements InterfaceC3945q {
    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public final C3932d getF27290a() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public String getMetricPage() {
        return "";
    }

    @Override // p282N8.InterfaceC3945q
    public String getMetricPageContext() {
        return "";
    }

    @Override // p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public String getMetricPageId() {
        return "";
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageSearchTerm() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public String getMetricPageType() {
        return "";
    }

    @Override // p282N8.InterfaceC3945q
    public String getMetricPageUrl() {
        return "";
    }

    @Override // p282N8.InterfaceC3945q
    public String getRefApp() {
        return "";
    }

    @Override // p282N8.InterfaceC3945q
    public String getRefUrl() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled */
    public boolean getF50353g0() {
        return this instanceof AMApplicationObserver.C10534a;
    }

    @Override // p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return false;
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public boolean getIsPageReadyForMetric() {
        return this instanceof C4758b;
    }
}
