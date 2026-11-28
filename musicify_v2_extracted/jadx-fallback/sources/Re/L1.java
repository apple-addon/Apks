package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class L1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.I1 f17471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.util.concurrent.atomic.AtomicReference f17472b;

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            Re.I1 r0 = r6.f17471a
            Re.x0 r1 = r0.d()
            Re.z0 r1 = r1.f18185L
            android.os.Bundle r1 = r1.a()
            Re.R0 r0 = r0.f18141a
            Re.K2 r0 = J3.C1344j.d(r0)
            r2 = 0
            Re.k4 r2 = r0.B(r2)
            Re.R0 r3 = r0.f18141a
            Re.j r3 = r3.f17595g
            Re.S<java.lang.Boolean> r4 = Re.I.f17374i1
            r5 = 0
            boolean r3 = r3.r(r5, r4)
            java.util.concurrent.atomic.AtomicReference r6 = r6.f17472b
            if (r3 == 0) goto L37
            Re.O2 r3 = new Re.O2
            r3.<init>()
            r3.f17500a = r0
            r3.f17501b = r6
            r3.f17502c = r2
            r3.f17503d = r1
            r0.t(r3)
            return
        L37:
            Re.T2 r3 = new Re.T2
            r3.<init>(r0, r6, r2, r1)
            r0.t(r3)
            return
    }
}
