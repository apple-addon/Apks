package O5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14751c;

    public /* synthetic */ a() {
            r1 = this;
            r0 = 1
            r1.f14749a = r0
            r1.<init>()
            return
    }

    public /* synthetic */ a(int r1, java.lang.Object r2, java.lang.Object r3, boolean r4) {
            r0 = this;
            r0.f14749a = r1
            r0.f14750b = r2
            r0.f14751c = r3
            r0.<init>()
            return
    }

    public /* synthetic */ a(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f14749a = r2
            r0.f14751c = r1
            r0.f14750b = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r10 = this;
            r0 = 0
            r1 = 1
            int r2 = r10.f14749a
            switch(r2) {
                case 0: goto L18f;
                case 1: goto L17c;
                case 2: goto Le6;
                case 3: goto L18;
                default: goto L7;
            }
        L7:
            java.lang.Object r0 = r10.f14750b
            le.h r0 = (p245le.C5403h) r0
            java.lang.Object r10 = r10.f14751c
            le.h$b r10 = (p245le.C5403h.b) r10
            java.lang.Object r0 = r0.f64424b
            if (r0 != 0) goto L14
            goto L17
        L14:
            r10.a(r0)
        L17:
            return
        L18:
            java.lang.Object r2 = r10.f14750b
            be.P r2 = (p038be.P) r2
            be.Q r2 = r2.f35929f
            r2.getClass()
            java.lang.Object r10 = r10.f14751c
            ge.f r10 = (p146ge.C4997f) r10
            be.d r3 = r10.f58787d
            be.d r4 = r2.f35947u
            boolean r4 = p146ge.C4992a.d(r3, r4)
            ce.W r5 = r2.f35936E
            if (r4 != 0) goto L36
            r2.f35947u = r3
            r5.onApplicationMetadataChanged(r3)
        L36:
            double r3 = r10.f58784a
            boolean r6 = java.lang.Double.isNaN(r3)
            if (r6 != 0) goto L53
            double r6 = r2.w
            double r6 = r3 - r6
            double r6 = java.lang.Math.abs(r6)
            r8 = 4502148214488346440(0x3e7ad7f29abcaf48, double:1.0E-7)
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L53
            r2.w = r3
            r3 = r1
            goto L54
        L53:
            r3 = r0
        L54:
            boolean r4 = r2.f35949x
            boolean r6 = r10.f58785b
            if (r6 == r4) goto L5d
            r2.f35949x = r6
            r3 = r1
        L5d:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            boolean r6 = r2.f35940n
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r6}
            ge.b r6 = p038be.Q.f35930H
            java.lang.String r7 = "hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b"
            r6.a(r7, r4)
            if (r5 == 0) goto L7d
            if (r3 != 0) goto L7a
            boolean r3 = r2.f35940n
            if (r3 == 0) goto L7d
        L7a:
            r5.onVolumeChanged()
        L7d:
            double r3 = r10.f58790g
            java.lang.Double.isNaN(r3)
            int r3 = r2.f35950y
            int r4 = r10.f58786c
            if (r4 == r3) goto L8c
            r2.f35950y = r4
            r3 = r1
            goto L8d
        L8c:
            r3 = r0
        L8d:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            boolean r7 = r2.f35940n
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r7}
            java.lang.String r7 = "hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b"
            r6.a(r7, r4)
            if (r5 == 0) goto Lad
            if (r3 != 0) goto La8
            boolean r3 = r2.f35940n
            if (r3 == 0) goto Lad
        La8:
            int r3 = r2.f35950y
            r5.onActiveInputStateChanged(r3)
        Lad:
            int r3 = r2.f35951z
            int r4 = r10.f58788e
            if (r4 == r3) goto Lb6
            r2.f35951z = r4
            goto Lb7
        Lb6:
            r1 = r0
        Lb7:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
            boolean r4 = r2.f35940n
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}
            java.lang.String r4 = "hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b"
            r6.a(r4, r3)
            if (r5 == 0) goto Ld7
            if (r1 != 0) goto Ld2
            boolean r1 = r2.f35940n
            if (r1 == 0) goto Ld7
        Ld2:
            int r1 = r2.f35951z
            r5.onStandbyStateChanged(r1)
        Ld7:
            be.y r1 = r2.f35932A
            be.y r10 = r10.f58789f
            boolean r1 = p146ge.C4992a.d(r1, r10)
            if (r1 != 0) goto Le3
            r2.f35932A = r10
        Le3:
            r2.f35940n = r0
            return
        Le6:
            java.lang.Object r2 = r10.f14751c
            Re.I1 r2 = (Re.I1) r2
            Re.x0 r3 = r2.d()
            r3.g()
            r3.g()
            android.content.SharedPreferences r4 = r3.q()
            r5 = 0
            java.lang.String r6 = "dma_consent_settings"
            java.lang.String r4 = r4.getString(r6, r5)
            Re.y r4 = Re.C2005y.b(r4)
            java.lang.Object r10 = r10.f14750b
            Re.y r10 = (Re.C2005y) r10
            int r4 = r4.f18218a
            int r5 = r10.f18218a
            boolean r4 = Re.C2007y1.h(r5, r4)
            if (r4 == 0) goto L16c
            android.content.SharedPreferences r3 = r3.q()
            android.content.SharedPreferences$Editor r3 = r3.edit()
            java.lang.String r4 = r10.f18219b
            r3.putString(r6, r4)
            r3.apply()
            Re.m0 r3 = r2.j()
            java.lang.String r4 = "Setting DMA consent(FE)"
            Re.o0 r3 = r3.f17987H
            r3.a(r10, r4)
            Re.R0 r10 = r2.f18141a
            Re.K2 r2 = J3.C1344j.d(r10)
            boolean r3 = r2.y()
            if (r3 != 0) goto L139
            goto L146
        L139:
            Re.o4 r2 = r2.e()
            int r2 = r2.n0()
            r3 = 241200(0x3ae30, float:3.37993E-40)
            if (r2 < r3) goto L155
        L146:
            Re.K2 r10 = J3.C1344j.d(r10)
            Re.M2 r0 = new Re.M2
            r0.<init>()
            r0.f17479a = r10
            r10.t(r0)
            goto L17b
        L155:
            Re.K2 r10 = J3.C1344j.d(r10)
            boolean r2 = r10.x()
            if (r2 == 0) goto L17b
            Re.k4 r0 = r10.B(r0)
            Re.N1 r2 = new Re.N1
            r2.<init>(r10, r1, r0)
            r10.t(r2)
            goto L17b
        L16c:
            Re.m0 r10 = r2.j()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            Re.o0 r10 = r10.f17996x
            java.lang.String r1 = "Lower precedence consent source ignored, proposed source"
            r10.a(r0, r1)
        L17b:
            return
        L17c:
            java.lang.Object r0 = r10.f14750b
            Re.V0 r0 = (Re.V0) r0
            Re.c4 r1 = r0.f17654f
            r1.i0()
            Re.c4 r0 = r0.f17654f
            java.lang.Object r10 = r10.f14751c
            Re.k4 r10 = (Re.k4) r10
            r0.c0(r10)
            return
        L18f:
            M5.r r0 = M5.r.a()
            int r1 = O5.b.f14752e
            java.lang.Object r1 = r10.f14750b
            U5.z r1 = (U5.z) r1
            r0.getClass()
            java.lang.Object r10 = r10.f14751c
            O5.b r10 = (O5.b) r10
            O5.c r10 = r10.f14753a
            U5.z[] r0 = new U5.z[]{r1}
            r10.b(r0)
            return
    }
}
