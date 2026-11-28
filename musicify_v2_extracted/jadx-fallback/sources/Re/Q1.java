package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Q1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f17565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f17566c;

    public /* synthetic */ Q1() {
            r1 = this;
            r0 = 0
            r1.f17564a = r0
            r1.<init>()
            return
    }

    public Q1(p146ge.I r2, p146ge.J r3, p146ge.C4997f r4) {
            r1 = this;
            r0 = 1
            r1.f17564a = r0
            r1.<init>()
            r1.f17565b = r3
            r1.f17566c = r4
            java.util.Objects.requireNonNull(r2)
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r11 = this;
            int r0 = r11.f17564a
            switch(r0) {
                case 0: goto Ld0;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r11.f17565b
            ge.J r0 = (p146ge.J) r0
            java.lang.Object r11 = r11.f17566c
            ge.f r11 = (p146ge.C4997f) r11
            be.d r1 = r11.f58787d
            be.d r2 = r0.f58744f0
            boolean r2 = p146ge.C4992a.d(r1, r2)
            ce.W r3 = r0.f58746h0
            if (r2 != 0) goto L1e
            r0.f58744f0 = r1
            r3.onApplicationMetadataChanged(r1)
        L1e:
            double r1 = r11.f58784a
            boolean r4 = java.lang.Double.isNaN(r1)
            r5 = 1
            r6 = 0
            if (r4 != 0) goto L3d
            double r7 = r0.f58755q0
            double r7 = r1 - r7
            double r7 = java.lang.Math.abs(r7)
            r9 = 4502148214488346440(0x3e7ad7f29abcaf48, double:1.0E-7)
            int r4 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r4 <= 0) goto L3d
            r0.f58755q0 = r1
            r1 = r5
            goto L3e
        L3d:
            r1 = r6
        L3e:
            boolean r2 = r0.f58752n0
            boolean r4 = r11.f58785b
            if (r4 == r2) goto L47
            r0.f58752n0 = r4
            r1 = r5
        L47:
            double r7 = r11.f58790g
            java.lang.Double.isNaN(r7)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            boolean r4 = r0.f58754p0
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r4}
            ge.b r4 = p146ge.J.f58742y0
            java.lang.String r7 = "hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b"
            r4.a(r7, r2)
            if (r3 == 0) goto L6c
            if (r1 != 0) goto L69
            boolean r1 = r0.f58754p0
            if (r1 == 0) goto L6c
        L69:
            r3.onVolumeChanged()
        L6c:
            int r1 = r0.f58757s0
            int r2 = r11.f58786c
            if (r2 == r1) goto L76
            r0.f58757s0 = r2
            r1 = r5
            goto L77
        L76:
            r1 = r6
        L77:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            boolean r7 = r0.f58754p0
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r7}
            java.lang.String r7 = "hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b"
            r4.a(r7, r2)
            if (r3 == 0) goto L97
            if (r1 != 0) goto L92
            boolean r1 = r0.f58754p0
            if (r1 == 0) goto L97
        L92:
            int r1 = r0.f58757s0
            r3.onActiveInputStateChanged(r1)
        L97:
            int r1 = r0.f58758t0
            int r2 = r11.f58788e
            if (r2 == r1) goto La0
            r0.f58758t0 = r2
            goto La1
        La0:
            r5 = r6
        La1:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)
            boolean r2 = r0.f58754p0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b"
            r4.a(r2, r1)
            if (r3 == 0) goto Lc1
            if (r5 != 0) goto Lbc
            boolean r1 = r0.f58754p0
            if (r1 == 0) goto Lc1
        Lbc:
            int r1 = r0.f58758t0
            r3.onStandbyStateChanged(r1)
        Lc1:
            be.y r1 = r0.f58756r0
            be.y r11 = r11.f58789f
            boolean r1 = p146ge.C4992a.d(r1, r11)
            if (r1 != 0) goto Lcd
            r0.f58756r0 = r11
        Lcd:
            r0.f58754p0 = r6
            return
        Ld0:
            java.lang.Object r0 = r11.f17565b
            Re.I1 r0 = (Re.I1) r0
            Re.R0 r0 = r0.f18141a
            Re.K2 r0 = r0.s()
            Re.B2 r1 = Re.B2.zzd
            Re.B2[] r1 = new Re.B2[]{r1}
            Re.U3 r1 = Re.U3.a0(r1)
            r0.g()
            r0.n()
            r2 = 0
            Re.k4 r2 = r0.B(r2)
            Re.R2 r3 = new Re.R2
            r3.<init>()
            r3.f17605a = r0
            java.lang.Object r11 = r11.f17566c
            java.util.concurrent.atomic.AtomicReference r11 = (java.util.concurrent.atomic.AtomicReference) r11
            r3.f17606b = r11
            r3.f17607c = r2
            r3.f17608d = r1
            r0.t(r3)
            return
    }
}
