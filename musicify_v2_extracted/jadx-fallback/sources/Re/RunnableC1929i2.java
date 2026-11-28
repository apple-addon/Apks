package Re;

/* JADX INFO: renamed from: Re.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1929i2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f17882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f17883b;

    public RunnableC1929i2(Re.I1 r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f17882a = r2
            r0.f17883b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r10 = this;
            Re.I1 r0 = r10.f17883b
            r0.g()
            r0.n()
            Re.m0 r1 = r0.j()
            java.lang.String r2 = "Resetting analytics data (FE)"
            Re.o0 r1 = r1.f17997y
            r1.b(r2)
            Re.B3 r1 = r0.l()
            r1.g()
            Re.H3 r1 = r1.f17193f
            Re.G3 r2 = r1.f17294c
            r2.a()
            Re.B3 r2 = r1.f17295d
            Re.R0 r3 = r2.f18141a
            Re.j r3 = r3.f17595g
            Re.S<java.lang.Boolean> r4 = Re.I.f17353b1
            r5 = 0
            boolean r3 = r3.r(r5, r4)
            r6 = 0
            if (r3 == 0) goto L40
            Re.R0 r2 = r2.f18141a
            se.a r2 = r2.f17572H
            r2.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            r1.f17292a = r2
            goto L42
        L40:
            r1.f17292a = r6
        L42:
            long r2 = r1.f17292a
            r1.f17293b = r2
            Re.R0 r1 = r0.f18141a
            Re.b0 r2 = r1.o()
            r2.r()
            boolean r2 = r1.i()
            Re.x0 r3 = r0.d()
            Re.y0 r4 = r3.f18201g
            long r8 = r10.f17882a
            r4.b(r8)
            Re.x0 r10 = r3.d()
            Re.A0 r10 = r10.f18193Y
            java.lang.String r10 = r10.a()
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 != 0) goto L73
            Re.A0 r10 = r3.f18193Y
            r10.b(r5)
        L73:
            Re.y0 r10 = r3.f18187Q
            r10.b(r6)
            Re.y0 r10 = r3.f18188T
            r10.b(r6)
            Re.R0 r10 = r3.f18141a
            Re.j r10 = r10.f17595g
            java.lang.String r4 = "firebase_analytics_collection_deactivated"
            java.lang.Boolean r10 = r10.q(r4)
            if (r10 == 0) goto L90
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L90
            goto L95
        L90:
            r10 = r2 ^ 1
            r3.o(r10)
        L95:
            Re.A0 r10 = r3.f18194Z
            r10.b(r5)
            Re.y0 r10 = r3.f18195a0
            r10.b(r6)
            Re.z0 r10 = r3.f18196b0
            r10.b(r5)
            Re.K2 r10 = r1.s()
            r10.g()
            r10.n()
            r3 = 0
            Re.k4 r3 = r10.B(r3)
            Re.R0 r4 = r10.f18141a
            Re.e0 r4 = r4.p()
            r4.r()
            Re.Z2 r4 = new Re.Z2
            r4.<init>(r10, r3)
            r10.t(r4)
            Re.B3 r10 = r0.l()
            Re.J3 r10 = r10.f17192e
            r10.a()
            r10 = r2 ^ 1
            r0.f17420U = r10
            Re.K2 r10 = r1.s()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r10.s(r0)
            return
    }
}
