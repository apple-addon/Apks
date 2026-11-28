package p377s6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T implements p377s6.P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.gms.internal.play_billing.L2 f75264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p377s6.U f75265c;

    public T(android.content.Context r6, com.google.android.gms.internal.play_billing.L2 r7) {
            r5 = this;
            s6.U r0 = new s6.U
            r0.<init>()
            Hd.y.b(r6)     // Catch: java.lang.Throwable -> L28
            Hd.y r6 = Hd.y.a()     // Catch: java.lang.Throwable -> L28
            Fd.a r1 = Fd.a.f4375e     // Catch: java.lang.Throwable -> L28
            Hd.v r6 = r6.c(r1)     // Catch: java.lang.Throwable -> L28
            java.lang.String r1 = "PLAY_BILLING_LIBRARY"
            java.lang.String r2 = "proto"
            Ed.c r3 = new Ed.c     // Catch: java.lang.Throwable -> L28
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L28
            Hj.d r2 = new Hj.d     // Catch: java.lang.Throwable -> L28
            r4 = 5
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L28
            Hd.x r6 = r6.a(r1, r3, r2)     // Catch: java.lang.Throwable -> L28
            r0.f75267b = r6     // Catch: java.lang.Throwable -> L28
            goto L2b
        L28:
            r6 = 1
            r0.f75266a = r6
        L2b:
            r5.<init>()
            r5.f75265c = r0
            r5.f75264b = r7
            return
    }

    public final void a(com.google.android.gms.internal.play_billing.C4822u2 r2) {
            r1 = this;
            com.google.android.gms.internal.play_billing.L2 r0 = r1.f75264b     // Catch: java.lang.Throwable -> L6
            r1.i(r2, r0)     // Catch: java.lang.Throwable -> L6
            return
        L6:
            java.lang.String r1 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r1)
            return
    }

    public final void b(com.google.android.gms.internal.play_billing.C4822u2 r3, int r4) {
            r2 = this;
            com.google.android.gms.internal.play_billing.L2 r0 = r2.f75264b     // Catch: java.lang.Throwable -> L1e
            com.google.android.gms.internal.play_billing.l1 r0 = r0.l()     // Catch: java.lang.Throwable -> L1e
            com.google.android.gms.internal.play_billing.K2 r0 = (com.google.android.gms.internal.play_billing.K2) r0     // Catch: java.lang.Throwable -> L1e
            r0.e()     // Catch: java.lang.Throwable -> L1e
            com.google.android.gms.internal.play_billing.p1 r1 = r0.f54127b     // Catch: java.lang.Throwable -> L1e
            com.google.android.gms.internal.play_billing.L2 r1 = (com.google.android.gms.internal.play_billing.L2) r1     // Catch: java.lang.Throwable -> L1e
            com.google.android.gms.internal.play_billing.L2.G(r1, r4)     // Catch: java.lang.Throwable -> L1e
            com.google.android.gms.internal.play_billing.p1 r4 = r0.b()     // Catch: java.lang.Throwable -> L1e
            com.google.android.gms.internal.play_billing.L2 r4 = (com.google.android.gms.internal.play_billing.L2) r4     // Catch: java.lang.Throwable -> L1e
            r2.f75264b = r4     // Catch: java.lang.Throwable -> L1e
            r2.a(r3)     // Catch: java.lang.Throwable -> L1e
            return
        L1e:
            java.lang.String r2 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r2)
            return
    }

    public final void c(com.google.android.gms.internal.play_billing.C4822u2 r3, int r4, long r5) {
            r2 = this;
            com.google.android.gms.internal.play_billing.L2 r0 = r2.f75264b     // Catch: java.lang.Throwable -> L34
            com.google.android.gms.internal.play_billing.l1 r0 = r0.l()     // Catch: java.lang.Throwable -> L34
            com.google.android.gms.internal.play_billing.K2 r0 = (com.google.android.gms.internal.play_billing.K2) r0     // Catch: java.lang.Throwable -> L34
            r0.e()     // Catch: java.lang.Throwable -> L34
            com.google.android.gms.internal.play_billing.p1 r1 = r0.f54127b     // Catch: java.lang.Throwable -> L34
            com.google.android.gms.internal.play_billing.L2 r1 = (com.google.android.gms.internal.play_billing.L2) r1     // Catch: java.lang.Throwable -> L34
            com.google.android.gms.internal.play_billing.L2.G(r1, r4)     // Catch: java.lang.Throwable -> L34
            com.google.android.gms.internal.play_billing.p1 r4 = r0.b()     // Catch: java.lang.Throwable -> L34
            com.google.android.gms.internal.play_billing.L2 r4 = (com.google.android.gms.internal.play_billing.L2) r4     // Catch: java.lang.Throwable -> L34
            r2.f75264b = r4     // Catch: java.lang.Throwable -> L34
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 != 0) goto L21
            goto L30
        L21:
            com.google.android.gms.internal.play_billing.l1 r4 = r4.l()     // Catch: java.lang.Throwable -> L34
            com.google.android.gms.internal.play_billing.K2 r4 = (com.google.android.gms.internal.play_billing.K2) r4     // Catch: java.lang.Throwable -> L34
            r4.i(r5)     // Catch: java.lang.Throwable -> L34
            com.google.android.gms.internal.play_billing.p1 r4 = r4.b()     // Catch: java.lang.Throwable -> L34
            com.google.android.gms.internal.play_billing.L2 r4 = (com.google.android.gms.internal.play_billing.L2) r4     // Catch: java.lang.Throwable -> L34
        L30:
            r2.i(r3, r4)     // Catch: java.lang.Throwable -> L34
            return
        L34:
            java.lang.String r2 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r2)
            return
    }

    public final void d(com.google.android.gms.internal.play_billing.C4822u2 r3, long r4, boolean r6) {
            r2 = this;
            com.google.android.gms.internal.play_billing.l1 r0 = r3.l()     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.t2 r0 = (com.google.android.gms.internal.play_billing.C4818t2) r0     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.V2 r3 = r3.y()     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.l1 r3 = r3.l()     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.R2 r3 = (com.google.android.gms.internal.play_billing.R2) r3     // Catch: java.lang.Throwable -> L4e
            r3.e()     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.p1 r1 = r3.f54127b     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.V2 r1 = (com.google.android.gms.internal.play_billing.V2) r1     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.V2.u(r1, r6)     // Catch: java.lang.Throwable -> L4e
            r0.e()     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.p1 r6 = r0.f54127b     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.u2 r6 = (com.google.android.gms.internal.play_billing.C4822u2) r6     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.p1 r3 = r3.b()     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.V2 r3 = (com.google.android.gms.internal.play_billing.V2) r3     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.C4822u2.t(r6, r3)     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.p1 r3 = r0.b()     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.u2 r3 = (com.google.android.gms.internal.play_billing.C4822u2) r3     // Catch: java.lang.Throwable -> L4e
            r0 = 0
            int r6 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r6 != 0) goto L39
            com.google.android.gms.internal.play_billing.L2 r4 = r2.f75264b     // Catch: java.lang.Throwable -> L4e
            goto L4a
        L39:
            com.google.android.gms.internal.play_billing.L2 r6 = r2.f75264b     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.l1 r6 = r6.l()     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.K2 r6 = (com.google.android.gms.internal.play_billing.K2) r6     // Catch: java.lang.Throwable -> L4e
            r6.i(r4)     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.p1 r4 = r6.b()     // Catch: java.lang.Throwable -> L4e
            com.google.android.gms.internal.play_billing.L2 r4 = (com.google.android.gms.internal.play_billing.L2) r4     // Catch: java.lang.Throwable -> L4e
        L4a:
            r2.i(r3, r4)     // Catch: java.lang.Throwable -> L4e
            return
        L4e:
            java.lang.String r2 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r2)
            return
    }

    public final void e(com.google.android.gms.internal.play_billing.C4822u2 r3, int r4, long r5, boolean r7) {
            r2 = this;
            com.google.android.gms.internal.play_billing.L2 r0 = r2.f75264b     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.l1 r0 = r0.l()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.K2 r0 = (com.google.android.gms.internal.play_billing.K2) r0     // Catch: java.lang.Throwable -> L68
            r0.e()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.p1 r1 = r0.f54127b     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.L2 r1 = (com.google.android.gms.internal.play_billing.L2) r1     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.L2.G(r1, r4)     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.p1 r4 = r0.b()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.L2 r4 = (com.google.android.gms.internal.play_billing.L2) r4     // Catch: java.lang.Throwable -> L68
            r2.f75264b = r4     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.l1 r4 = r3.l()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.t2 r4 = (com.google.android.gms.internal.play_billing.C4818t2) r4     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.V2 r3 = r3.y()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.l1 r3 = r3.l()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.R2 r3 = (com.google.android.gms.internal.play_billing.R2) r3     // Catch: java.lang.Throwable -> L68
            r3.e()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.p1 r0 = r3.f54127b     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.V2 r0 = (com.google.android.gms.internal.play_billing.V2) r0     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.V2.u(r0, r7)     // Catch: java.lang.Throwable -> L68
            r4.e()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.p1 r7 = r4.f54127b     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.u2 r7 = (com.google.android.gms.internal.play_billing.C4822u2) r7     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.p1 r3 = r3.b()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.V2 r3 = (com.google.android.gms.internal.play_billing.V2) r3     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.C4822u2.t(r7, r3)     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.p1 r3 = r4.b()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.u2 r3 = (com.google.android.gms.internal.play_billing.C4822u2) r3     // Catch: java.lang.Throwable -> L68
            r0 = 0
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 != 0) goto L53
            com.google.android.gms.internal.play_billing.L2 r4 = r2.f75264b     // Catch: java.lang.Throwable -> L68
            goto L64
        L53:
            com.google.android.gms.internal.play_billing.L2 r4 = r2.f75264b     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.l1 r4 = r4.l()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.K2 r4 = (com.google.android.gms.internal.play_billing.K2) r4     // Catch: java.lang.Throwable -> L68
            r4.i(r5)     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.p1 r4 = r4.b()     // Catch: java.lang.Throwable -> L68
            com.google.android.gms.internal.play_billing.L2 r4 = (com.google.android.gms.internal.play_billing.L2) r4     // Catch: java.lang.Throwable -> L68
        L64:
            r2.i(r3, r4)     // Catch: java.lang.Throwable -> L68
            return
        L68:
            java.lang.String r2 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r2)
            return
    }

    public final void f(com.android.billingclient.api.d r4, long r5) {
            r3 = this;
            com.google.android.gms.internal.play_billing.H2 r0 = com.google.android.gms.internal.play_billing.J2.t()     // Catch: java.lang.Throwable -> L7f
            r0.e()     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.p1 r1 = r0.f54127b     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.J2 r1 = (com.google.android.gms.internal.play_billing.J2) r1     // Catch: java.lang.Throwable -> L7f
            r2 = 4
            com.google.android.gms.internal.play_billing.J2.y(r1, r2)     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.F2 r1 = com.google.android.gms.internal.play_billing.F2.zze     // Catch: java.lang.Throwable -> L7f
            r0.e()     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.p1 r2 = r0.f54127b     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.J2 r2 = (com.google.android.gms.internal.play_billing.J2) r2     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.J2.u(r2, r1)     // Catch: java.lang.Throwable -> L7f
            if (r4 == 0) goto L42
            com.google.android.gms.internal.play_billing.y2 r1 = com.google.android.gms.internal.play_billing.B2.u()     // Catch: java.lang.Throwable -> L7f
            int r2 = r4.f37672a     // Catch: java.lang.Throwable -> L7f
            r1.h(r2)     // Catch: java.lang.Throwable -> L7f
            java.lang.String r4 = r4.f37674c     // Catch: java.lang.Throwable -> L7f
            r1.e()     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.p1 r2 = r1.f54127b     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.B2 r2 = (com.google.android.gms.internal.play_billing.B2) r2     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.B2.w(r2, r4)     // Catch: java.lang.Throwable -> L7f
            r0.e()     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.p1 r4 = r0.f54127b     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.J2 r4 = (com.google.android.gms.internal.play_billing.J2) r4     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.p1 r1 = r1.b()     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.B2 r1 = (com.google.android.gms.internal.play_billing.B2) r1     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.J2.v(r4, r1)     // Catch: java.lang.Throwable -> L7f
        L42:
            com.google.android.gms.internal.play_billing.W2 r4 = com.google.android.gms.internal.play_billing.X2.v()     // Catch: java.lang.Throwable -> L7f
            r1 = 0
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 != 0) goto L4f
            com.google.android.gms.internal.play_billing.L2 r5 = r3.f75264b     // Catch: java.lang.Throwable -> L7f
            goto L60
        L4f:
            com.google.android.gms.internal.play_billing.L2 r1 = r3.f75264b     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.l1 r1 = r1.l()     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.K2 r1 = (com.google.android.gms.internal.play_billing.K2) r1     // Catch: java.lang.Throwable -> L7f
            r1.i(r5)     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.p1 r5 = r1.b()     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.L2 r5 = (com.google.android.gms.internal.play_billing.L2) r5     // Catch: java.lang.Throwable -> L7f
        L60:
            r4.g(r5)     // Catch: java.lang.Throwable -> L7f
            r4.e()     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.p1 r5 = r4.f54127b     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.X2 r5 = (com.google.android.gms.internal.play_billing.X2) r5     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.p1 r6 = r0.b()     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.J2 r6 = (com.google.android.gms.internal.play_billing.J2) r6     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.X2.z(r5, r6)     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.p1 r4 = r4.b()     // Catch: java.lang.Throwable -> L7f
            com.google.android.gms.internal.play_billing.X2 r4 = (com.google.android.gms.internal.play_billing.X2) r4     // Catch: java.lang.Throwable -> L7f
            s6.U r3 = r3.f75265c     // Catch: java.lang.Throwable -> L7f
            r3.a(r4)     // Catch: java.lang.Throwable -> L7f
            return
        L7f:
            java.lang.String r3 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r3)
            return
    }

    public final void g(com.google.android.gms.internal.play_billing.d3 r5) {
            r4 = this;
            com.google.android.gms.internal.play_billing.W2 r0 = com.google.android.gms.internal.play_billing.X2.v()     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.L2 r1 = r4.f75264b     // Catch: java.lang.Throwable -> L48
            r0.g(r1)     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.H2 r1 = com.google.android.gms.internal.play_billing.J2.t()     // Catch: java.lang.Throwable -> L48
            r1.e()     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.p1 r2 = r1.f54127b     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.J2 r2 = (com.google.android.gms.internal.play_billing.J2) r2     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.J2.w(r2)     // Catch: java.lang.Throwable -> L48
            r1.e()     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.p1 r2 = r1.f54127b     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.J2 r2 = (com.google.android.gms.internal.play_billing.J2) r2     // Catch: java.lang.Throwable -> L48
            r3 = 2
            com.google.android.gms.internal.play_billing.J2.y(r2, r3)     // Catch: java.lang.Throwable -> L48
            r1.e()     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.p1 r2 = r1.f54127b     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.J2 r2 = (com.google.android.gms.internal.play_billing.J2) r2     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.J2.x(r2, r5)     // Catch: java.lang.Throwable -> L48
            r0.e()     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.p1 r5 = r0.f54127b     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.X2 r5 = (com.google.android.gms.internal.play_billing.X2) r5     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.p1 r1 = r1.b()     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.J2 r1 = (com.google.android.gms.internal.play_billing.J2) r1     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.X2.z(r5, r1)     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.p1 r5 = r0.b()     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.play_billing.X2 r5 = (com.google.android.gms.internal.play_billing.X2) r5     // Catch: java.lang.Throwable -> L48
            s6.U r4 = r4.f75265c     // Catch: java.lang.Throwable -> L48
            r4.a(r5)     // Catch: java.lang.Throwable -> L48
            return
        L48:
            java.lang.String r4 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r4)
            return
    }

    public final void h(com.google.android.gms.internal.play_billing.f3 r3) {
            r2 = this;
            s6.U r0 = r2.f75265c     // Catch: java.lang.Throwable -> L1f
            com.google.android.gms.internal.play_billing.W2 r1 = com.google.android.gms.internal.play_billing.X2.v()     // Catch: java.lang.Throwable -> L1f
            com.google.android.gms.internal.play_billing.L2 r2 = r2.f75264b     // Catch: java.lang.Throwable -> L1f
            r1.g(r2)     // Catch: java.lang.Throwable -> L1f
            r1.e()     // Catch: java.lang.Throwable -> L1f
            com.google.android.gms.internal.play_billing.p1 r2 = r1.f54127b     // Catch: java.lang.Throwable -> L1f
            com.google.android.gms.internal.play_billing.X2 r2 = (com.google.android.gms.internal.play_billing.X2) r2     // Catch: java.lang.Throwable -> L1f
            com.google.android.gms.internal.play_billing.X2.t(r2, r3)     // Catch: java.lang.Throwable -> L1f
            com.google.android.gms.internal.play_billing.p1 r2 = r1.b()     // Catch: java.lang.Throwable -> L1f
            com.google.android.gms.internal.play_billing.X2 r2 = (com.google.android.gms.internal.play_billing.X2) r2     // Catch: java.lang.Throwable -> L1f
            r0.a(r2)     // Catch: java.lang.Throwable -> L1f
            return
        L1f:
            java.lang.String r2 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r2)
            return
    }

    public final void i(com.google.android.gms.internal.play_billing.C4822u2 r2, com.google.android.gms.internal.play_billing.L2 r3) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            com.google.android.gms.internal.play_billing.W2 r0 = com.google.android.gms.internal.play_billing.X2.v()     // Catch: java.lang.Throwable -> L20
            r0.g(r3)     // Catch: java.lang.Throwable -> L20
            r0.e()     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.play_billing.p1 r3 = r0.f54127b     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.play_billing.X2 r3 = (com.google.android.gms.internal.play_billing.X2) r3     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.play_billing.X2.w(r3, r2)     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.play_billing.p1 r2 = r0.b()     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.play_billing.X2 r2 = (com.google.android.gms.internal.play_billing.X2) r2     // Catch: java.lang.Throwable -> L20
            s6.U r1 = r1.f75265c     // Catch: java.lang.Throwable -> L20
            r1.a(r2)     // Catch: java.lang.Throwable -> L20
            return
        L20:
            java.lang.String r1 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r1)
            return
    }

    public final void j(com.google.android.gms.internal.play_billing.C4834x2 r2, com.google.android.gms.internal.play_billing.L2 r3) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            com.google.android.gms.internal.play_billing.W2 r0 = com.google.android.gms.internal.play_billing.X2.v()     // Catch: java.lang.Throwable -> L20
            r0.g(r3)     // Catch: java.lang.Throwable -> L20
            r0.e()     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.play_billing.p1 r3 = r0.f54127b     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.play_billing.X2 r3 = (com.google.android.gms.internal.play_billing.X2) r3     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.play_billing.X2.x(r3, r2)     // Catch: java.lang.Throwable -> L20
            s6.U r1 = r1.f75265c     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.play_billing.p1 r2 = r0.b()     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.play_billing.X2 r2 = (com.google.android.gms.internal.play_billing.X2) r2     // Catch: java.lang.Throwable -> L20
            r1.a(r2)     // Catch: java.lang.Throwable -> L20
            return
        L20:
            java.lang.String r1 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r1)
            return
    }
}
