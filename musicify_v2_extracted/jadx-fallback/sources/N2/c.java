package N2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f12665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L2.b<O2.e> f12666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.l<android.content.Context, java.util.List<K2.InterfaceC1577e<O2.e>>> f12667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nj.G f12668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Object f12669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile O2.c f12670f;

    public c(java.lang.String r2, L2.b<O2.e> r3, p308oi.l<? super android.content.Context, ? extends java.util.List<? extends K2.InterfaceC1577e<O2.e>>> r4, Nj.G r5) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f12665a = r2
            r1.f12666b = r3
            r1.f12667c = r4
            r1.f12668d = r5
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r1.f12669e = r2
            return
    }

    public final java.lang.Object a(java.lang.Object r7, p445vi.l r8) {
            r6 = this;
            android.content.Context r7 = (android.content.Context) r7
            java.lang.String r0 = "thisRef"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "property"
            kotlin.jvm.internal.l.g(r8, r0)
            O2.c r8 = r6.f12670f
            if (r8 != 0) goto L71
            java.lang.Object r8 = r6.f12669e
            monitor-enter(r8)
            O2.c r0 = r6.f12670f     // Catch: java.lang.Throwable -> L66
            if (r0 != 0) goto L68
            android.content.Context r7 = r7.getApplicationContext()     // Catch: java.lang.Throwable -> L66
            L2.b<O2.e> r0 = r6.f12666b     // Catch: java.lang.Throwable -> L66
            oi.l<android.content.Context, java.util.List<K2.e<O2.e>>> r1 = r6.f12667c     // Catch: java.lang.Throwable -> L66
            java.lang.String r2 = "applicationContext"
            kotlin.jvm.internal.l.f(r7, r2)     // Catch: java.lang.Throwable -> L66
            java.lang.Object r1 = r1.invoke(r7)     // Catch: java.lang.Throwable -> L66
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L66
            Nj.G r2 = r6.f12668d     // Catch: java.lang.Throwable -> L66
            N2.b r3 = new N2.b     // Catch: java.lang.Throwable -> L66
            r3.<init>(r7, r6)     // Catch: java.lang.Throwable -> L66
            java.lang.String r7 = "migrations"
            kotlin.jvm.internal.l.g(r1, r7)     // Catch: java.lang.Throwable -> L66
            K2.P r7 = new K2.P     // Catch: java.lang.Throwable -> L66
            O2.g r4 = O2.g.f14423a     // Catch: java.lang.Throwable -> L66
            O2.d r5 = new O2.d     // Catch: java.lang.Throwable -> L66
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L66
            r7.<init>(r4, r5)     // Catch: java.lang.Throwable -> L66
            O2.c r3 = new O2.c     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto L47
            goto L4c
        L47:
            L2.a r0 = new L2.a     // Catch: java.lang.Throwable -> L66
            r0.<init>()     // Catch: java.lang.Throwable -> L66
        L4c:
            K2.f r4 = new K2.f     // Catch: java.lang.Throwable -> L66
            r5 = 0
            r4.<init>(r1, r5)     // Catch: java.lang.Throwable -> L66
            java.util.List r1 = Bd.c.l(r4)     // Catch: java.lang.Throwable -> L66
            K2.m r4 = new K2.m     // Catch: java.lang.Throwable -> L66
            r4.<init>(r7, r1, r0, r2)     // Catch: java.lang.Throwable -> L66
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L66
            O2.c r7 = new O2.c     // Catch: java.lang.Throwable -> L66
            r7.<init>(r3)     // Catch: java.lang.Throwable -> L66
            r6.f12670f = r7     // Catch: java.lang.Throwable -> L66
            goto L68
        L66:
            r6 = move-exception
            goto L6f
        L68:
            O2.c r6 = r6.f12670f     // Catch: java.lang.Throwable -> L66
            kotlin.jvm.internal.l.d(r6)     // Catch: java.lang.Throwable -> L66
            monitor-exit(r8)
            return r6
        L6f:
            monitor-exit(r8)
            throw r6
        L71:
            return r8
    }
}
