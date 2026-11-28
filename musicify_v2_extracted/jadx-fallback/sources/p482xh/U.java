package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Object, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p482xh.C6870o<java.lang.Object>> f83978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.G f83979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p482xh.Q<java.lang.Object>, java.lang.Object, java.lang.Boolean> f83980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p482xh.Q<java.lang.Object>> f83981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6995q0 f83982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f83983f;

    public U(kotlin.jvm.internal.F<p482xh.C6870o<java.lang.Object>> r1, Nj.G r2, p308oi.p<? super p482xh.Q<java.lang.Object>, java.lang.Object, java.lang.Boolean> r3, kotlin.jvm.internal.F<p482xh.Q<java.lang.Object>> r4, p506z0.InterfaceC6995q0 r5, p506z0.InterfaceC7000t0<java.lang.Boolean> r6) {
            r0 = this;
            r0.f83978a = r1
            r0.f83979b = r2
            r0.f83980c = r3
            r0.f83981d = r4
            r0.f83982e = r5
            r0.f83983f = r6
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Boolean invoke(java.lang.Object r8) {
            r7 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r8, r0)
            kotlin.jvm.internal.F<xh.o<java.lang.Object>> r0 = r7.f83978a
            T r0 = r0.f62969a
            r1 = 0
            if (r0 == 0) goto L89
            xh.o r0 = (p482xh.C6870o) r0
            float r2 = r0.g()
            z0.q0 r3 = r7.f83982e
            float r4 = r3.a()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r5 = 0
            z0.t0<java.lang.Boolean> r6 = r7.f83983f
            if (r4 != 0) goto L26
            java.lang.Object r4 = r6.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            goto L35
        L26:
            float r4 = r3.a()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 >= 0) goto L30
            r4 = 1
            goto L31
        L30:
            r4 = r5
        L31:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
        L35:
            r6.setValue(r4)
            r3.o(r2)
            xh.Y r3 = r0.e()
            boolean r3 = r3.f(r8)
            if (r3 != 0) goto L6a
            if (r4 == 0) goto L54
            xh.Y r8 = r0.e()
            boolean r3 = r4.booleanValue()
            java.lang.Object r8 = r8.a(r2, r3)
            goto L5c
        L54:
            xh.Y r8 = r0.e()
            java.lang.Object r8 = r8.b(r2)
        L5c:
            if (r8 == 0) goto L7e
            xh.T r2 = new xh.T
            r2.<init>(r0, r8, r1)
            Nj.G r7 = r7.f83979b
            r8 = 3
            Nj.C1699g.c(r7, r1, r1, r2, r8)
            goto L7e
        L6a:
            kotlin.jvm.internal.F<xh.Q<java.lang.Object>> r0 = r7.f83981d
            T r0 = r0.f62969a
            if (r0 == 0) goto L83
            xh.Q r0 = (p482xh.Q) r0
            oi.p<xh.Q<java.lang.Object>, java.lang.Object, java.lang.Boolean> r7 = r7.f83980c
            java.lang.Object r7 = r7.invoke(r0, r8)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r5 = r7.booleanValue()
        L7e:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r5)
            return r7
        L83:
            java.lang.String r7 = "state"
            kotlin.jvm.internal.l.m(r7)
            throw r1
        L89:
            java.lang.String r7 = "draggableState"
            kotlin.jvm.internal.l.m(r7)
            throw r1
    }
}
