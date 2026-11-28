package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f83909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O1.c f83910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f83911c;

    public A(H0.h r1, O1.c r2, int r3) {
            r0 = this;
            r0.f83909a = r1
            r0.f83910b = r2
            r0.f83911c = r3
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r2 = this;
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r4 = r4 & 11
            r0 = 2
            if (r4 != r0) goto L18
            boolean r4 = r3.j()
            if (r4 != 0) goto L14
            goto L18
        L14:
            r3.I()
            goto L31
        L18:
            O1.c r4 = r2.f83910b
            int r0 = r2.f83911c
            float r4 = r4.q1(r0)
            r0 = 13
            r1 = 0
            S.T0 r4 = S.O0.b(r1, r4, r1, r1, r0)
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            H0.h r2 = r2.f83909a
            r2.invoke(r4, r3, r0)
        L31:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
