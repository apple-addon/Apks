package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends Wi.j.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap<p087dj.f, p190ij.g<?>> f25118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Wi.j f25119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ei.InterfaceC1072e f25120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p087dj.b f25121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.List<Fi.b> f25122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ei.b0 f25123g;

    public k(Wi.j r1, Ei.InterfaceC1072e r2, p087dj.b r3, java.util.List<Fi.b> r4, Ei.b0 r5) {
            r0 = this;
            r0.f25119c = r1
            r0.f25120d = r2
            r0.f25121e = r3
            r0.f25122f = r4
            r0.f25123g = r5
            r0.<init>(r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f25118b = r1
            return
    }

    @Override // Wi.u.a
    public final void a() {
            r7 = this;
            java.util.HashMap<dj.f, ij.g<?>> r0 = r7.f25118b
            Wi.j r1 = r7.f25119c
            r1.getClass()
            dj.b r2 = r7.f25121e
            java.lang.String r3 = "arguments"
            kotlin.jvm.internal.l.g(r0, r3)
            dj.b r3 = Ai.b.f495b
            boolean r3 = r2.equals(r3)
            r4 = 0
            if (r3 != 0) goto L18
            goto L42
        L18:
            java.lang.String r3 = "value"
            dj.f r3 = p087dj.f.o(r3)
            java.lang.Object r3 = r0.get(r3)
            boolean r5 = r3 instanceof p190ij.t
            r6 = 0
            if (r5 == 0) goto L2a
            ij.t r3 = (p190ij.t) r3
            goto L2b
        L2a:
            r3 = r6
        L2b:
            if (r3 != 0) goto L2e
            goto L42
        L2e:
            T r3 = r3.f59905a
            boolean r5 = r3 instanceof ij.t.a.b
            if (r5 == 0) goto L37
            r6 = r3
            ij.t$a$b r6 = (ij.t.a.b) r6
        L37:
            if (r6 != 0) goto L3a
            goto L42
        L3a:
            ij.f r3 = r6.f59915a
            dj.b r3 = r3.f59903a
            boolean r4 = r1.o(r3)
        L42:
            if (r4 == 0) goto L45
            goto L4b
        L45:
            boolean r1 = r1.o(r2)
            if (r1 == 0) goto L4c
        L4b:
            return
        L4c:
            Fi.c r1 = new Fi.c
            Ei.e r2 = r7.f25120d
            uj.H r2 = r2.m()
            Ei.b0 r3 = r7.f25123g
            r1.<init>(r2, r0, r3)
            java.util.List<Fi.b> r7 = r7.f25122f
            r7.add(r1)
            return
    }
}
