package S1;

/* JADX INFO: renamed from: S1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2111f extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f19047a;

    public C2111f(p506z0.InterfaceC7000t0 r1) {
            r0 = this;
            r0.f19047a = r1
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
            r4 = this;
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r0 = r6 & 3
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == r2) goto L11
            r0 = r3
            goto L12
        L11:
            r0 = r1
        L12:
            r6 = r6 & r3
            boolean r6 = r5.s(r6, r0)
            if (r6 == 0) goto L3a
            O0.i$a r6 = O0.i.a.f14365a
            java.lang.Object r0 = r5.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r2) goto L28
            S1.e r0 = S1.C2110e.f19046a
            r5.t(r0)
        L28:
            oi.l r0 = (p308oi.l) r0
            O0.i r6 = p447w1.v.b(r6, r1, r0)
            z0.t0 r4 = r4.f19047a
            java.lang.Object r4 = r4.getValue()
            oi.p r4 = (p308oi.p) r4
            S1.C2115j.b(r6, r4, r5, r1)
            goto L3d
        L3a:
            r5.I()
        L3d:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
