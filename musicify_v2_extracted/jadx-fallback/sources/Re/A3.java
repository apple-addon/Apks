package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f17177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.B3 f17178b;

    public A3(Re.B3 r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f17177a = r2
            r0.f17178b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            Re.B3 r0 = r6.f17178b
            r0.g()
            r0.p()
            Re.m0 r1 = r0.j()
            long r2 = r6.f17177a
            java.lang.Long r6 = java.lang.Long.valueOf(r2)
            Re.o0 r1 = r1.f17987H
            java.lang.String r4 = "Activity resumed, time"
            r1.a(r6, r4)
            Re.R0 r6 = r0.f18141a
            Re.j r1 = r6.f17595g
            Re.S<java.lang.Boolean> r4 = Re.I.f17350a1
            r5 = 0
            boolean r1 = r1.r(r5, r4)
            Re.j r6 = r6.f17595g
            Re.H3 r4 = r0.f17193f
            if (r1 == 0) goto L43
            boolean r6 = r6.t()
            if (r6 != 0) goto L34
            boolean r6 = r0.f17191d
            if (r6 == 0) goto L63
        L34:
            Re.B3 r6 = r4.f17295d
            r6.g()
            Re.G3 r6 = r4.f17294c
            r6.a()
            r4.f17292a = r2
            r4.f17293b = r2
            goto L63
        L43:
            boolean r6 = r6.t()
            if (r6 != 0) goto L55
            Re.x0 r6 = r0.d()
            Re.w0 r6 = r6.f18190V
            boolean r6 = r6.b()
            if (r6 == 0) goto L63
        L55:
            Re.B3 r6 = r4.f17295d
            r6.g()
            Re.G3 r6 = r4.f17294c
            r6.a()
            r4.f17292a = r2
            r4.f17293b = r2
        L63:
            Re.C3 r6 = r0.f17194g
            java.lang.Object r1 = r6.f17211b
            Re.B3 r1 = (Re.B3) r1
            r1.g()
            java.lang.Object r6 = r6.f17210a
            Re.F3 r6 = (Re.F3) r6
            if (r6 == 0) goto L77
            com.google.android.gms.internal.measurement.j0 r2 = r1.f17190c
            r2.removeCallbacks(r6)
        L77:
            Re.x0 r6 = r1.d()
            Re.w0 r6 = r6.f18190V
            r2 = 0
            r6.a(r2)
            r1.g()
            r1.f17191d = r2
            Re.R0 r6 = r1.f18141a
            Re.j r6 = r6.f17595g
            Re.S<java.lang.Boolean> r2 = Re.I.f17345Y0
            boolean r6 = r6.r(r5, r2)
            if (r6 == 0) goto Lac
            Re.I1 r6 = r1.h()
            boolean r6 = r6.f17415H
            if (r6 == 0) goto Lac
            Re.m0 r6 = r1.j()
            java.lang.String r2 = "Retrying trigger URI registration in foreground"
            Re.o0 r6 = r6.f17987H
            r6.b(r2)
            Re.I1 r6 = r1.h()
            r6.H()
        Lac:
            Re.J3 r6 = r0.f17192e
            Re.B3 r0 = r6.f17443a
            r0.g()
            Re.B3 r0 = r6.f17443a
            Re.R0 r1 = r0.f18141a
            boolean r1 = r1.i()
            if (r1 == 0) goto Lcb
            Re.R0 r0 = r0.f18141a
            se.a r0 = r0.f17572H
            r0.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            r6.b(r0)
        Lcb:
            return
    }
}
