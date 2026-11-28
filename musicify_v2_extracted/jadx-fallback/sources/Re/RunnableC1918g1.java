package Re;

/* JADX INFO: renamed from: Re.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1918g1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.C1926i f17841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.V0 f17842b;

    public RunnableC1918g1(Re.V0 r1, Re.C1926i r2) {
            r0 = this;
            r0.<init>()
            r0.f17841a = r2
            r0.f17842b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            Re.V0 r0 = r2.f17842b
            Re.c4 r1 = r0.f17654f
            r1.i0()
            Re.i r2 = r2.f17841a
            Re.i4 r1 = r2.f17868c
            java.lang.Object r1 = r1.a()
            Re.c4 r0 = r0.f17654f
            if (r1 != 0) goto L25
            r0.getClass()
            java.lang.String r1 = r2.f17866a
            p283ne.C5538m.h(r1)
            Re.k4 r1 = r0.T(r1)
            if (r1 == 0) goto L36
            r0.p(r2, r1)
            return
        L25:
            r0.getClass()
            java.lang.String r1 = r2.f17866a
            p283ne.C5538m.h(r1)
            Re.k4 r1 = r0.T(r1)
            if (r1 == 0) goto L36
            r0.N(r2, r1)
        L36:
            return
    }
}
