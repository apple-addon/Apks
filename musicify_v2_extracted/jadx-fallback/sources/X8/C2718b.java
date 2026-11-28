package X8;

/* JADX INFO: renamed from: X8.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C2718b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ eightbitlab.com.blurview.BlurTarget f25977a;

    public C2718b(eightbitlab.com.blurview.BlurTarget r1) {
            r0 = this;
            r0.<init>()
            r0.f25977a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
            r1 = this;
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r0 = 2
            if (r3 != r0) goto L18
            boolean r3 = r2.j()
            if (r3 != 0) goto L14
            goto L18
        L14:
            r2.I()
            goto L27
        L18:
            z0.E1 r3 = Rb.n.f17006a
            eightbitlab.com.blurview.BlurTarget r1 = r1.f25977a
            z0.P0 r1 = r3.b(r1)
            H0.h r3 = X8.C2717a.f25973a
            r0 = 56
            p506z0.F.a(r1, r3, r2, r0)
        L27:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
