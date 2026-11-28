package Hi;

/* JADX INFO: renamed from: Hi.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1213l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f6513b;

    public /* synthetic */ C1213l(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6512a = r2
            r0.f6513b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            int r0 = r4.f6512a
            switch(r0) {
                case 0: goto L35;
                default: goto L5;
            }
        L5:
            java.lang.Object r4 = r4.f6513b
            yi.y$a r4 = (p503yi.C6951y.a) r4
            r4.getClass()
            vi.l<java.lang.Object>[] r0 = p503yi.C6951y.a.f85801n
            r1 = 13
            r1 = r0[r1]
            yi.j0$a r1 = r4.l
            java.lang.Object r1 = r1.invoke()
            java.lang.String r2 = "getValue(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.util.Collection r1 = (java.util.Collection) r1
            r3 = 14
            r0 = r0[r3]
            yi.j0$a r4 = r4.f85811m
            java.lang.Object r4 = r4.invoke()
            kotlin.jvm.internal.l.f(r4, r2)
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r4 = p042bi.v.u0(r4, r1)
            return r4
        L35:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Scope for type parameter "
            r0.<init>(r1)
            java.lang.Object r4 = r4.f6513b
            Hi.m r4 = (Hi.C1214m) r4
            dj.f r1 = r4.f6514a
            java.lang.String r1 = r1.e()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            Hi.n r4 = r4.f6515b
            java.util.List r4 = r4.getUpperBounds()
            nj.l r4 = nj.w.a.a(r0, r4)
            return r4
    }
}
