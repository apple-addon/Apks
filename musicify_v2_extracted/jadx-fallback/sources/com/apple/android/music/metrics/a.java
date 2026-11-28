package com.apple.android.music.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements N8.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f45416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f45417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N8.q f45418c;

    public a(java.lang.String r1, java.lang.String r2, N8.q r3) {
            r0 = this;
            r0.<init>()
            r0.f45417b = r1
            r0.f45416a = r2
            r0.f45418c = r3
            return
    }

    @Override // N8.q
    public final N8.d getMetricImpressionLogger() {
            r0 = this;
            N8.q r0 = r0.f45418c
            N8.d r0 = r0.getMetricImpressionLogger()
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPage() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f45417b
            r0.append(r1)
            java.lang.String r1 = "_"
            r0.append(r1)
            java.lang.String r2 = r2.f45416a
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            N8.q r0 = r0.f45418c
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
            r0 = this;
            java.lang.String r0 = r0.f45416a
            return r0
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
            java.lang.String r0 = r0.f45417b
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageUrl() {
            r0 = this;
            N8.q r0 = r0.f45418c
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
            N8.q r0 = r0.f45418c
            boolean r0 = r0.isMetricImpressionEnabled()
            return r0
    }

    @Override // N8.q
    public final boolean isPageReadyForMetric() {
            r0 = this;
            N8.q r0 = r0.f45418c
            boolean r0 = r0.isPageReadyForMetric()
            return r0
    }
}
