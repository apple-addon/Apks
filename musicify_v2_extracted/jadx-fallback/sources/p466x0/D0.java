package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f82481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f82482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f82483c;

    public D0(long r1, p507z1.X r3, H0.h r4) {
            r0 = this;
            r0.<init>()
            r0.f82481a = r1
            r0.f82482b = r3
            r0.f82483c = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            r4 = r7
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r8 = (java.lang.Number) r8
            int r7 = r8.intValue()
            r8 = r7 & 3
            r0 = 2
            r1 = 1
            if (r8 == r0) goto L11
            r8 = r1
            goto L12
        L11:
            r8 = 0
        L12:
            r7 = r7 & r1
            boolean r7 = r4.s(r7, r8)
            if (r7 == 0) goto L24
            z1.X r2 = r6.f82482b
            long r0 = r6.f82481a
            H0.h r3 = r6.f82483c
            r5 = 0
            p466x0.G0.b(r0, r2, r3, r4, r5)
            goto L27
        L24:
            r4.I()
        L27:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
