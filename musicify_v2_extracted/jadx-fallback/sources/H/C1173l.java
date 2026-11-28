package H;

/* JADX INFO: renamed from: H.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1173l implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H.r<?> f5824a;

    /* JADX INFO: renamed from: H.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0[] f5825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ H.C1173l f5826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f5827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f5828d;

        public a(p252m1.y0[] r1, H.C1173l r2, int r3, int r4) {
                r0 = this;
                r0.f5825a = r1
                r0.f5826b = r2
                r0.f5827c = r3
                r0.f5828d = r4
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r17) {
                r16 = this;
                r0 = r16
                r1 = r17
                m1.y0$a r1 = (m1.y0.a) r1
                m1.y0[] r2 = r0.f5825a
                int r3 = r2.length
                r4 = 0
            La:
                if (r4 >= r3) goto L46
                r5 = r2[r4]
                if (r5 == 0) goto L43
                H.l r6 = r0.f5826b
                H.r<?> r6 = r6.f5824a
                O0.c r7 = r6.f5855b
                int r6 = r5.f65019a
                int r8 = r5.f65020b
                long r9 = (long) r6
                r6 = 32
                long r9 = r9 << r6
                long r11 = (long) r8
                r13 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r11 = r11 & r13
                long r8 = r9 | r11
                int r10 = r0.f5827c
                long r10 = (long) r10
                long r10 = r10 << r6
                int r12 = r0.f5828d
                r15 = r6
                r17 = r7
                long r6 = (long) r12
                long r6 = r6 & r13
                long r10 = r10 | r6
                O1.n r12 = O1.n.Ltr
                r7 = r17
                long r6 = r7.a(r8, r10, r12)
                long r8 = r6 >> r15
                int r8 = (int) r8
                long r6 = r6 & r13
                int r6 = (int) r6
                m1.y0.a.i(r1, r5, r8, r6)
            L43:
                int r4 = r4 + 1
                goto La
            L46:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public C1173l(H.r<?> r1) {
            r0 = this;
            r0.<init>()
            r0.f5824a = r1
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final int g(p252m1.InterfaceC5474v r5, java.util.List<? extends p252m1.InterfaceC5472u> r6, int r7) {
            r4 = this;
            boolean r4 = r6.isEmpty()
            r5 = 0
            if (r4 == 0) goto L9
            r4 = 0
            goto L38
        L9:
            java.lang.Object r4 = r6.get(r5)
            m1.u r4 = (p252m1.InterfaceC5472u) r4
            int r4 = r4.v(r7)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r0 = p042bi.o.s(r6)
            r1 = 1
            if (r1 > r0) goto L38
        L1e:
            java.lang.Object r2 = r6.get(r1)
            m1.u r2 = (p252m1.InterfaceC5472u) r2
            int r2 = r2.v(r7)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r2.compareTo(r4)
            if (r3 <= 0) goto L33
            r4 = r2
        L33:
            if (r1 == r0) goto L38
            int r1 = r1 + 1
            goto L1e
        L38:
            if (r4 == 0) goto L3f
            int r4 = r4.intValue()
            return r4
        L3f:
            return r5
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r22, java.util.List<? extends p252m1.Z> r23, long r24) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r4 = 1
            int r5 = r1.size()
            m1.y0[] r6 = new p252m1.y0[r5]
            r7 = r1
            java.util.Collection r7 = (java.util.Collection) r7
            int r8 = r7.size()
            r9 = 0
            r12 = 0
        L17:
            r15 = 32
            r16 = 0
            if (r12 >= r8) goto L5f
            java.lang.Object r17 = r1.get(r12)
            r18 = 0
            r11 = r17
            m1.Z r11 = (p252m1.Z) r11
            r19 = 4294967295(0xffffffff, double:2.1219957905E-314)
            java.lang.Object r13 = r11.d()
            boolean r14 = r13 instanceof H.r.a
            if (r14 == 0) goto L38
            r16 = r13
            H.r$a r16 = (H.r.a) r16
        L38:
            r13 = r16
            if (r13 == 0) goto L5d
            z0.C0 r13 = r13.f5860a
            java.lang.Object r13 = r13.getValue()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != r4) goto L5d
            m1.y0 r9 = r11.z(r2)
            int r10 = r9.f65019a
            int r11 = r9.f65020b
            long r13 = (long) r10
            long r13 = r13 << r15
            long r10 = (long) r11
            long r10 = r10 & r19
            long r10 = r10 | r13
            kotlin.Unit r13 = kotlin.Unit.f62964a
            r6[r12] = r9
            r9 = r10
        L5d:
            int r12 = r12 + r4
            goto L17
        L5f:
            r18 = 0
            r19 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r7 = r7.size()
            r8 = r18
        L6c:
            if (r8 >= r7) goto L80
            java.lang.Object r11 = r1.get(r8)
            m1.Z r11 = (p252m1.Z) r11
            r12 = r6[r8]
            if (r12 != 0) goto L7e
            m1.y0 r11 = r11.z(r2)
            r6[r8] = r11
        L7e:
            int r8 = r8 + r4
            goto L6c
        L80:
            boolean r1 = r22.k0()
            if (r1 == 0) goto L8a
            long r1 = r9 >> r15
            int r1 = (int) r1
            goto Lb8
        L8a:
            if (r5 != 0) goto L8f
            r1 = r16
            goto Lb1
        L8f:
            r1 = r6[r18]
            int r2 = r5 + (-1)
            if (r2 != 0) goto L96
            goto Lb1
        L96:
            if (r1 == 0) goto L9b
            int r3 = r1.f65019a
            goto L9d
        L9b:
            r3 = r18
        L9d:
            if (r4 > r2) goto Lb1
            r7 = r4
        La0:
            r8 = r6[r7]
            if (r8 == 0) goto La7
            int r11 = r8.f65019a
            goto La9
        La7:
            r11 = r18
        La9:
            if (r3 >= r11) goto Lad
            r1 = r8
            r3 = r11
        Lad:
            if (r7 == r2) goto Lb1
            int r7 = r7 + r4
            goto La0
        Lb1:
            if (r1 == 0) goto Lb6
            int r1 = r1.f65019a
            goto Lb8
        Lb6:
            r1 = r18
        Lb8:
            boolean r2 = r22.k0()
            if (r2 == 0) goto Lc2
            long r2 = r9 & r19
            int r11 = (int) r2
            goto Lf2
        Lc2:
            if (r5 != 0) goto Lc7
        Lc4:
            r2 = r16
            goto Leb
        Lc7:
            r2 = r6[r18]
            int r5 = r5 - r4
            if (r5 != 0) goto Lcd
            goto Leb
        Lcd:
            if (r2 == 0) goto Ld2
            int r3 = r2.f65020b
            goto Ld4
        Ld2:
            r3 = r18
        Ld4:
            if (r4 > r5) goto Le8
            r7 = r4
        Ld7:
            r8 = r6[r7]
            if (r8 == 0) goto Lde
            int r9 = r8.f65020b
            goto Le0
        Lde:
            r9 = r18
        Le0:
            if (r3 >= r9) goto Le4
            r2 = r8
            r3 = r9
        Le4:
            if (r7 == r5) goto Le8
            int r7 = r7 + r4
            goto Ld7
        Le8:
            r16 = r2
            goto Lc4
        Leb:
            if (r2 == 0) goto Lf0
            int r11 = r2.f65020b
            goto Lf2
        Lf0:
            r11 = r18
        Lf2:
            boolean r2 = r22.k0()
            if (r2 != 0) goto L10a
            long r2 = (long) r1
            long r2 = r2 << r15
            long r4 = (long) r11
            long r4 = r4 & r19
            long r2 = r2 | r4
            H.r<?> r4 = r0.f5824a
            O1.l r5 = new O1.l
            r5.<init>(r2)
            z0.C0 r2 = r4.f5857d
            r2.setValue(r5)
        L10a:
            H.l$a r2 = new H.l$a
            r2.<init>(r6, r0, r1, r11)
            bi.y r0 = p042bi.y.f36259a
            r3 = r22
            m1.b0 r0 = r3.G0(r1, r11, r0, r2)
            return r0
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(p252m1.InterfaceC5474v r5, java.util.List<? extends p252m1.InterfaceC5472u> r6, int r7) {
            r4 = this;
            boolean r4 = r6.isEmpty()
            r5 = 0
            if (r4 == 0) goto L9
            r4 = 0
            goto L38
        L9:
            java.lang.Object r4 = r6.get(r5)
            m1.u r4 = (p252m1.InterfaceC5472u) r4
            int r4 = r4.o(r7)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r0 = p042bi.o.s(r6)
            r1 = 1
            if (r1 > r0) goto L38
        L1e:
            java.lang.Object r2 = r6.get(r1)
            m1.u r2 = (p252m1.InterfaceC5472u) r2
            int r2 = r2.o(r7)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r2.compareTo(r4)
            if (r3 <= 0) goto L33
            r4 = r2
        L33:
            if (r1 == r0) goto L38
            int r1 = r1 + 1
            goto L1e
        L38:
            if (r4 == 0) goto L3f
            int r4 = r4.intValue()
            return r4
        L3f:
            return r5
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(p252m1.InterfaceC5474v r5, java.util.List<? extends p252m1.InterfaceC5472u> r6, int r7) {
            r4 = this;
            boolean r4 = r6.isEmpty()
            r5 = 0
            if (r4 == 0) goto L9
            r4 = 0
            goto L38
        L9:
            java.lang.Object r4 = r6.get(r5)
            m1.u r4 = (p252m1.InterfaceC5472u) r4
            int r4 = r4.f(r7)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r0 = p042bi.o.s(r6)
            r1 = 1
            if (r1 > r0) goto L38
        L1e:
            java.lang.Object r2 = r6.get(r1)
            m1.u r2 = (p252m1.InterfaceC5472u) r2
            int r2 = r2.f(r7)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r2.compareTo(r4)
            if (r3 <= 0) goto L33
            r4 = r2
        L33:
            if (r1 == r0) goto L38
            int r1 = r1 + 1
            goto L1e
        L38:
            if (r4 == 0) goto L3f
            int r4 = r4.intValue()
            return r4
        L3f:
            return r5
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(p252m1.InterfaceC5474v r5, java.util.List<? extends p252m1.InterfaceC5472u> r6, int r7) {
            r4 = this;
            boolean r4 = r6.isEmpty()
            r5 = 0
            if (r4 == 0) goto L9
            r4 = 0
            goto L38
        L9:
            java.lang.Object r4 = r6.get(r5)
            m1.u r4 = (p252m1.InterfaceC5472u) r4
            int r4 = r4.x(r7)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r0 = p042bi.o.s(r6)
            r1 = 1
            if (r1 > r0) goto L38
        L1e:
            java.lang.Object r2 = r6.get(r1)
            m1.u r2 = (p252m1.InterfaceC5472u) r2
            int r2 = r2.x(r7)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r2.compareTo(r4)
            if (r3 <= 0) goto L33
            r4 = r2
        L33:
            if (r1 == r0) goto L38
            int r1 = r1 + 1
            goto L1e
        L38:
            if (r4 == 0) goto L3f
            int r4 = r4.intValue()
            return r4
        L3f:
            return r5
    }
}
