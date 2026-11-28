package X8;

/* JADX INFO: renamed from: X8.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C2719c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ eightbitlab.com.blurview.BlurTarget f25979a;

    public C2719c(eightbitlab.com.blurview.BlurTarget r1) {
            r0 = this;
            r0.<init>()
            r0.f25979a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r2 = this;
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r4 = r4 & 3
            r0 = 2
            if (r4 != r0) goto L18
            boolean r4 = r3.j()
            if (r4 != 0) goto L14
            goto L18
        L14:
            r3.I()
            goto L2d
        L18:
            X8.b r4 = new X8.b
            eightbitlab.com.blurview.BlurTarget r2 = r2.f25979a
            r4.<init>(r2)
            r2 = 1365126553(0x515e2d99, float:5.9640484E10)
            r0 = 1
            H0.h r2 = H0.i.c(r2, r0, r4, r3)
            r4 = 48
            r1 = 0
            p036bc.e.b(r1, r2, r3, r4, r0)
        L2d:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
