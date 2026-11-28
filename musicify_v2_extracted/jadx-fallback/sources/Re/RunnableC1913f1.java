package Re;

/* JADX INFO: renamed from: Re.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1913f1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f17826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f17827c;

    public RunnableC1913f1(Re.V0 r2, Re.k4 r3) {
            r1 = this;
            r0 = 0
            r1.f17825a = r0
            r1.<init>()
            r1.f17826b = r3
            r1.f17827c = r2
            return
    }

    public RunnableC1913f1(Ve.v r2, Ve.k r3) {
            r1 = this;
            r0 = 1
            r1.f17825a = r0
            r1.<init>()
            r1.f17826b = r3
            java.util.Objects.requireNonNull(r2)
            r1.f17827c = r2
            return
    }

    public RunnableC1913f1(p248lh.b r2) {
            r1 = this;
            r0 = 2
            r1.f17825a = r0
            r1.<init>()
            r1.f17827c = r2
            lh.h r2 = new lh.h
            r2.<init>()
            r1.f17826b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r9 = this;
            int r0 = r9.f17825a
            switch(r0) {
                case 0: goto L34;
                case 1: goto L1f;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r9.f17826b
            lh.h r0 = (p248lh.h) r0
            lh.g r0 = r0.b()
            if (r0 == 0) goto L17
            java.lang.Object r9 = r9.f17827c
            lh.b r9 = (p248lh.b) r9
            r9.c(r0)
            return
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "No pending post available"
            r9.<init>(r0)
            throw r9
        L1f:
            java.lang.Object r0 = r9.f17827c
            Ve.v r0 = (Ve.v) r0
            java.lang.Object r1 = r0.f24214b
            monitor-enter(r1)
            Ve.e r0 = r0.f24215c     // Catch: java.lang.Throwable -> L31
            java.lang.Object r9 = r9.f17826b     // Catch: java.lang.Throwable -> L31
            Ve.k r9 = (Ve.k) r9     // Catch: java.lang.Throwable -> L31
            r0.b(r9)     // Catch: java.lang.Throwable -> L31
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L31
            return
        L31:
            r9 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L31
            throw r9
        L34:
            java.lang.Object r0 = r9.f17827c
            Re.V0 r0 = (Re.V0) r0
            Re.c4 r1 = r0.f17654f
            r1.i0()
            Re.c4 r0 = r0.f17654f
            F9.k.f(r0)
            java.lang.Object r9 = r9.f17826b
            Re.k4 r9 = (Re.k4) r9
            p283ne.C5538m.h(r9)
            java.lang.String r1 = r9.f17942a
            p283ne.C5538m.e(r1)
            Re.j r2 = r0.Y()
            Re.S<java.lang.Boolean> r3 = Re.I.f17408x0
            r4 = 0
            boolean r2 = r2.r(r4, r3)
            r3 = 0
            if (r2 == 0) goto L8c
            se.a r2 = r0.b()
            r2.getClass()
            long r5 = java.lang.System.currentTimeMillis()
            Re.j r2 = r0.Y()
            Re.S<java.lang.Integer> r7 = Re.I.f17367g0
            int r2 = r2.m(r4, r7)
            r0.Y()
            Re.S<java.lang.Long> r7 = Re.I.f17360e
            java.lang.Object r7 = r7.a(r4)
            java.lang.Long r7 = (java.lang.Long) r7
            long r7 = r7.longValue()
            long r5 = r5 - r7
        L81:
            if (r3 >= r2) goto Lac
            boolean r7 = r0.R(r5, r4)
            if (r7 == 0) goto Lac
            int r3 = r3 + 1
            goto L81
        L8c:
            r0.Y()
            Re.S<java.lang.Integer> r2 = Re.I.l
            java.lang.Object r2 = r2.a(r4)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            long r5 = (long) r2
        L9c:
            long r7 = (long) r3
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 >= 0) goto Lac
            r7 = 0
            boolean r2 = r0.R(r7, r1)
            if (r2 == 0) goto Lac
            int r3 = r3 + 1
            goto L9c
        Lac:
            Re.j r2 = r0.Y()
            Re.S<java.lang.Boolean> r3 = Re.I.f17410y0
            boolean r2 = r2.r(r4, r3)
            if (r2 == 0) goto Lc2
            Re.O0 r2 = r0.k()
            r2.g()
            r0.J()
        Lc2:
            Re.j r2 = r0.Y()
            Re.S<java.lang.Boolean> r3 = Re.I.f17327P0
            boolean r2 = r2.r(r4, r3)
            if (r2 == 0) goto L127
            int r9 = r9.f17958i0
            com.google.android.gms.internal.measurement.S1$b r9 = com.google.android.gms.internal.measurement.S1.b.e(r9)
            Re.b4 r2 = r0.f17775k
            r2.g()
            Re.R0 r3 = r2.f18141a
            Re.j r3 = r3.f17595g
            Re.S<java.lang.Boolean> r5 = Re.I.f17325O0
            boolean r3 = r3.r(r4, r5)
            if (r3 == 0) goto L127
            com.google.android.gms.internal.measurement.S1$b r3 = com.google.android.gms.internal.measurement.S1.b.zzb
            if (r9 != r3) goto L127
            boolean r9 = Re.b4.o(r1)
            if (r9 == 0) goto Lf0
            goto L127
        Lf0:
            Re.G0 r9 = r2.l()
            com.google.android.gms.internal.measurement.t1 r9 = r9.z(r1)
            if (r9 == 0) goto L127
            boolean r2 = r9.N()
            if (r2 == 0) goto L127
            com.google.android.gms.internal.measurement.y1 r9 = r9.E()
            java.lang.String r9 = r9.w()
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L127
            Re.m0 r9 = r0.j()
            java.lang.String r2 = "[sgtm] Going background, trigger client side upload. appId"
            Re.o0 r9 = r9.f17987H
            r9.a(r1, r2)
            se.a r9 = r0.b()
            r9.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            r0.E(r2, r1)
        L127:
            return
    }
}
