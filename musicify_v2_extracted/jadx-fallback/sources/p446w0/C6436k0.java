package p446w0;

/* JADX INFO: renamed from: w0.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6436k0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f79304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f79305b;

    public C6436k0(long r1, H0.h r3) {
            r0 = this;
            r0.<init>()
            r0.f79304a = r1
            r0.f79305b = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
            r3 = this;
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r0 = r5 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = 0
        L11:
            r5 = r5 & r2
            boolean r5 = r4.s(r5, r0)
            if (r5 == 0) goto L2d
            z0.T r5 = p446w0.C6519w0.f79895a
            V0.y r0 = new V0.y
            long r1 = r3.f79304a
            r0.<init>(r1)
            z0.P0 r5 = r5.b(r0)
            H0.h r3 = r3.f79305b
            r0 = 8
            p506z0.F.a(r5, r3, r4, r0)
            goto L30
        L2d:
            r4.I()
        L30:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
