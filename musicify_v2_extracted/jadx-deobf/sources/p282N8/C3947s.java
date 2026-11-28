package p282N8;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.Delegator;
import java.util.HashMap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: N8.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3947s implements InterfaceC3945q, Delegator<InterfaceC3945q> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3933e f13481a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3933e f13482b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ CollectionItemView f13483c;

    public C3947s(C3933e c3933e, CollectionItemView collectionItemView) {
        this.f13482b = c3933e;
        this.f13483c = collectionItemView;
        this.f13481a = c3933e;
    }

    @Override // com.apple.android.music.model.extensions.Delegator
    public final InterfaceC3945q getDelegate() {
        return this.f13482b;
    }

    @Override // p282N8.InterfaceC3945q
    public final C3932d getMetricImpressionLogger() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return "NowPlaying_".concat(getMetricPageId());
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return this.f13481a.f13426c.getMetricPageContext();
    }

    @Override // p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        String id2 = this.f13483c.getId();
        C19981l.m26524f(id2, "getId(...)");
        return id2;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageSearchTerm() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return this.f13481a.getMetricPageType();
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return this.f13481a.f13426c.getMetricPageUrl();
    }

    @Override // p282N8.InterfaceC3945q
    public final String getRefApp() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getRefUrl() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF50253h0() {
        return true;
    }

    @Override // p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return false;
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public final boolean getIsPageReadyForMetric() {
        return this.f13481a.f13426c.getIsPageReadyForMetric();
    }
}
