package H;

/* JADX INFO: renamed from: H.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1160e0 extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5787b;

    public /* synthetic */ C1160e0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5786a = r2
            r0.f5787b = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f5786a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            w1.L r2 = (p447w1.L) r2
            java.lang.Object r1 = r1.f5787b
            U1.F r1 = (U1.F) r1
            U1.H.a(r2, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L11:
            java.lang.Object r1 = r1.f5787b
            I.C0 r1 = (I.C0) r1
            z0.C0 r1 = r1.f6561d
            java.lang.Object r1 = r1.getValue()
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            r1 = r1 ^ 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
