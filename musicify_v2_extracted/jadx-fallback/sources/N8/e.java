package N8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements N8.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Boolean f13255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f13256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N8.q f13257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f13258d;

    public e(java.lang.String r1, java.lang.String r2, java.lang.Boolean r3, N8.q r4) {
            r0 = this;
            r0.<init>()
            r0.f13258d = r1
            r0.f13255a = r3
            r0.f13256b = r2
            r0.f13257c = r4
            return
    }

    public static java.util.HashMap a(java.lang.String r2, java.lang.String r3) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            if (r3 == 0) goto L4c
            java.lang.String r1 = "pageId"
            r0.put(r1, r3)
            if (r2 == 0) goto L2c
            java.lang.String r1 = "pageType"
            r0.put(r1, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            java.lang.String r2 = "_"
            r1.append(r2)
            r1.append(r3)
            java.lang.String r2 = r1.toString()
            java.lang.String r1 = "page"
            r0.put(r1, r2)
        L2c:
            int r2 = r3.hashCode()
            r1 = -984666206(0xffffffffc54f2fa2, float:-3314.977)
            if (r2 == r1) goto L49
            r1 = -921571084(0xffffffffc911f0f4, float:-597775.25)
            if (r2 == r1) goto L46
            r1 = -472148164(0xffffffffe3db973c, float:-8.101469E21)
            if (r2 == r1) goto L40
            goto L4c
        L40:
            java.lang.String r2 = "LyricsTimeSync"
        L42:
            r3.equals(r2)
            return r0
        L46:
            java.lang.String r2 = "LyricsSyllable"
            goto L42
        L49:
            java.lang.String r2 = "LyricsStatic"
            goto L42
        L4c:
            return r0
    }

    @Override // N8.q
    public final N8.d getMetricImpressionLogger() {
            r0 = this;
            N8.q r0 = r0.f13257c
            N8.d r0 = r0.getMetricImpressionLogger()
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPage() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "NowPlaying_"
            r0.<init>(r1)
            java.lang.String r2 = r2.f13258d
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            N8.q r0 = r0.f13257c
            java.lang.String r0 = r0.getMetricPageContext()
            return r0
    }

    @Override // N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r3 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "lyricsLanguage"
            java.lang.String r2 = r3.f13256b
            r0.put(r1, r2)
            java.lang.Boolean r3 = r3.f13255a
            if (r3 == 0) goto L1f
            boolean r3 = r3.booleanValue()
            r3 = r3 ^ 1
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r1 = "currentItemHasTimeSyncedLyrics"
            r0.put(r1, r3)
        L1f:
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            java.lang.String r0 = r0.f13258d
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
            java.lang.String r0 = "NowPlaying"
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageUrl() {
            r0 = this;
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
            N8.q r0 = r0.f13257c
            boolean r0 = r0.isMetricImpressionEnabled()
            return r0
    }

    @Override // N8.q
    public final boolean isPageReadyForMetric() {
            r0 = this;
            N8.q r0 = r0.f13257c
            boolean r0 = r0.isPageReadyForMetric()
            return r0
    }
}
