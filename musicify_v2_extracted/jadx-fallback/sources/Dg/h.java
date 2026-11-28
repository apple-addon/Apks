package Dg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f2880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dg.k f2881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dg.i f2882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p133g1.c f2883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Dg.a f2884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Dg.c f2885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p443vg.E f2886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<Dg.d> f2887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<Ve.l<Dg.d>> f2888i;

    public h(android.content.Context r4, Dg.k r5, p133g1.c r6, Dg.i r7, Dg.a r8, Dg.c r9, p443vg.E r10) {
            r3 = this;
            r3.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r3.f2887h = r0
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            Ve.l r2 = new Ve.l
            r2.<init>()
            r1.<init>(r2)
            r3.f2888i = r1
            r3.f2880a = r4
            r3.f2881b = r5
            r3.f2883d = r6
            r3.f2882c = r7
            r3.f2884e = r8
            r3.f2885f = r9
            r3.f2886g = r10
            Dg.d r3 = Dg.b.b(r6)
            r0.set(r3)
            return
    }

    public final Dg.d a(Dg.e r10) {
            r9 = this;
            r0 = 0
            Dg.e r1 = Dg.e.SKIP_CACHE_LOOKUP     // Catch: java.lang.Exception -> L5f
            boolean r1 = r1.equals(r10)     // Catch: java.lang.Exception -> L5f
            if (r1 != 0) goto L5f
            Dg.a r1 = r9.f2884e     // Catch: java.lang.Exception -> L5f
            org.json.JSONObject r1 = r1.c()     // Catch: java.lang.Exception -> L5f
            java.lang.String r2 = "FirebaseCrashlytics"
            r3 = 3
            if (r1 == 0) goto L5c
            Dg.i r4 = r9.f2882c     // Catch: java.lang.Exception -> L5f
            r4.getClass()     // Catch: java.lang.Exception -> L5f
            java.lang.String r5 = "settings_version"
            int r5 = r1.getInt(r5)     // Catch: java.lang.Exception -> L5f
            if (r5 == r3) goto L27
            Dg.b r5 = new Dg.b     // Catch: java.lang.Exception -> L5f
            r5.<init>()     // Catch: java.lang.Exception -> L5f
            goto L2c
        L27:
            Dg.l r5 = new Dg.l     // Catch: java.lang.Exception -> L5f
            r5.<init>()     // Catch: java.lang.Exception -> L5f
        L2c:
            java.lang.Object r4 = r4.f2889a     // Catch: java.lang.Exception -> L5f
            g1.c r4 = (p133g1.c) r4     // Catch: java.lang.Exception -> L5f
            Dg.d r4 = r5.a(r4, r1)     // Catch: java.lang.Exception -> L5f
            r1.toString()     // Catch: java.lang.Exception -> L5f
            android.util.Log.isLoggable(r2, r3)     // Catch: java.lang.Exception -> L5f
            g1.c r9 = r9.f2883d     // Catch: java.lang.Exception -> L5f
            r9.getClass()     // Catch: java.lang.Exception -> L5f
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L5f
            Dg.e r9 = Dg.e.IGNORE_CACHE_EXPIRATION     // Catch: java.lang.Exception -> L5f
            boolean r9 = r9.equals(r10)     // Catch: java.lang.Exception -> L5f
            r10 = 2
            if (r9 != 0) goto L56
            long r7 = r4.f2869c     // Catch: java.lang.Exception -> L5f
            int r9 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r9 >= 0) goto L56
            android.util.Log.isLoggable(r2, r10)     // Catch: java.lang.Exception -> L5f
            return r0
        L56:
            android.util.Log.isLoggable(r2, r10)     // Catch: java.lang.Exception -> L5a
            return r4
        L5a:
            r0 = r4
            goto L5f
        L5c:
            android.util.Log.isLoggable(r2, r3)     // Catch: java.lang.Exception -> L5f
        L5f:
            return r0
    }

    public final Dg.d b() {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference<Dg.d> r0 = r0.f2887h
            java.lang.Object r0 = r0.get()
            Dg.d r0 = (Dg.d) r0
            return r0
    }
}
