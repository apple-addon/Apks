package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60826a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60827b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f60828c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60829d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60830e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> f60831f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> f60832g = null;

    static {
            java.lang.String r0 = "key_appwidget_chart_playlist"
            O2.h.d(r0)
            java.lang.String r0 = "key_appwidget_chart_playlist_id"
            O2.e$a r0 = O2.h.d(r0)
            p202ja.h1.f60826a = r0
            java.lang.String r0 = "key_appwidget_dynamic_background"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.h1.f60827b = r0
            java.lang.String r0 = "key_appwidget_recommendation"
            O2.h.d(r0)
            java.lang.String r0 = "key_appwidget_recommendation_type"
            O2.e$a r0 = O2.h.b(r0)
            p202ja.h1.f60828c = r0
            java.lang.String r0 = "key_appwidget_vibrant_background_supported"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.h1.f60829d = r0
            java.lang.String r0 = "key_widget_config_enter_event"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.h1.f60830e = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r1 = 0
            r0.<init>(r1)
            p202ja.h1.f60831f = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>(r1)
            p202ja.h1.f60832g = r0
            return
    }

    public static Qj.C1824b0 a() {
            ja.E0 r0 = c()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.h1.f60829d
            Qj.g r0 = r0.c(r2, r1)
            ja.f1 r1 = new ja.f1
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            Qj.b0 r2 = new Qj.b0
            r2.<init>(r0, r1)
            return r2
    }

    public static final boolean b() {
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r0 = p202ja.h1.f60832g
            java.lang.Object r1 = r0.get()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto Lf
            boolean r0 = r1.booleanValue()
            return r0
        Lf:
            ja.E0 r1 = c()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r3 = p202ja.h1.f60830e
            java.lang.Object r1 = r1.d(r3, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r2 = r1.booleanValue()
        L21:
            r3 = 0
            boolean r3 = r0.compareAndSet(r3, r1)
            if (r3 == 0) goto L29
            goto L2f
        L29:
            java.lang.Object r3 = r0.get()
            if (r3 == 0) goto L21
        L2f:
            java.lang.Object r0 = r0.get()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L3c
            boolean r0 = r0.booleanValue()
            return r0
        L3c:
            return r2
    }

    public static p202ja.E0 c() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r0 = r0.e()
            return r0
    }

    public static final void d(boolean r2) {
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r0 = p202ja.h1.f60831f
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            r0.set(r1)
            ja.E0 r0 = c()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            O2.e$a<java.lang.Boolean> r1 = p202ja.h1.f60829d
            r0.h(r1, r2)
            return
    }
}
