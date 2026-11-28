package N8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements N8.q, com.apple.android.music.model.extensions.Delegator<N8.q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N8.e f13311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N8.e f13312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f13313c;

    public s(N8.e r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            r0.<init>()
            r0.f13312b = r1
            r0.f13313c = r2
            r0.f13311a = r1
            return
    }

    @Override // com.apple.android.music.model.extensions.Delegator
    public final N8.q getDelegate() {
            r0 = this;
            N8.e r0 = r0.f13312b
            return r0
    }

    @Override // N8.q
    public final N8.d getMetricImpressionLogger() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPage() {
            r1 = this;
            java.lang.String r1 = r1.getMetricPageId()
            java.lang.String r0 = "NowPlaying_"
            java.lang.String r1 = r0.concat(r1)
            return r1
    }

    @Override // N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            N8.e r0 = r0.f13311a
            N8.q r0 = r0.f13257c
            java.lang.String r0 = r0.getMetricPageContext()
            return r0
    }

    @Override // N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageId() {
            r1 = this;
            com.apple.android.music.model.CollectionItemView r1 = r1.f13313c
            java.lang.String r1 = r1.getId()
            java.lang.String r0 = "getId(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // N8.q
    public final java.lang.String getMetricPageSearchTerm() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            N8.e r0 = r0.f13311a
            java.lang.String r0 = r0.getMetricPageType()
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageUrl() {
            r0 = this;
            N8.e r0 = r0.f13311a
            N8.q r0 = r0.f13257c
            java.lang.String r0 = r0.getMetricPageUrl()
            return r0
    }

    @Override // N8.q
    public final java.lang.String getRefApp() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getRefUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final boolean isMetricEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final boolean isPageReadyForMetric() {
            r0 = this;
            N8.e r0 = r0.f13311a
            N8.q r0 = r0.f13257c
            boolean r0 = r0.isPageReadyForMetric()
            return r0
    }
}
