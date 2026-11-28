package N8;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.Delegator;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements q, Delegator<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f13311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f13312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f13313c;

    public s(e eVar, CollectionItemView collectionItemView) {
        this.f13312b = eVar;
        this.f13313c = collectionItemView;
        this.f13311a = eVar;
    }

    @Override // com.apple.android.music.model.extensions.Delegator
    public final q getDelegate() {
        return this.f13312b;
    }

    @Override // N8.q
    public final d getMetricImpressionLogger() {
        return null;
    }

    @Override // N8.q
    public final String getMetricPage() {
        return "NowPlaying_".concat(getMetricPageId());
    }

    @Override // N8.q
    public final String getMetricPageContext() {
        return this.f13311a.f13257c.getMetricPageContext();
    }

    @Override // N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // N8.q
    public final String getMetricPageId() {
        String id2 = this.f13313c.getId();
        kotlin.jvm.internal.l.f(id2, "getId(...)");
        return id2;
    }

    @Override // N8.q
    public final String getMetricPageSearchTerm() {
        return null;
    }

    @Override // N8.q
    public final String getMetricPageType() {
        return this.f13311a.getMetricPageType();
    }

    @Override // N8.q
    public final String getMetricPageUrl() {
        return this.f13311a.f13257c.getMetricPageUrl();
    }

    @Override // N8.q
    public final String getRefApp() {
        return null;
    }

    @Override // N8.q
    public final String getRefUrl() {
        return null;
    }

    @Override // N8.q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF48888h0() {
        return true;
    }

    @Override // N8.q
    public final boolean isMetricImpressionEnabled() {
        return false;
    }

    @Override // N8.q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public final boolean getIsPageReadyForMetric() {
        return this.f13311a.f13257c.getIsPageReadyForMetric();
    }
}
