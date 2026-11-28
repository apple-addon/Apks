package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S extends o1.E.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p252m1.P f64903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p252m1.N0, O1.a, p252m1.InterfaceC5436b0> f64904c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p252m1.InterfaceC5436b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.InterfaceC5436b0 f64905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p252m1.P f64906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f64907c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p252m1.InterfaceC5436b0 f64908d;

        public a(p252m1.InterfaceC5436b0 r1, p252m1.P r2, int r3, p252m1.InterfaceC5436b0 r4) {
                r0 = this;
                r0.<init>()
                r0.f64906b = r2
                r0.f64907c = r3
                r0.f64908d = r4
                r0.f64905a = r1
                return
        }

        @Override // p252m1.InterfaceC5436b0
        public final int e() {
                r0 = this;
                m1.b0 r0 = r0.f64905a
                int r0 = r0.e()
                return r0
        }

        @Override // p252m1.InterfaceC5436b0
        public final int g() {
                r0 = this;
                m1.b0 r0 = r0.f64905a
                int r0 = r0.g()
                return r0
        }

        @Override // p252m1.InterfaceC5436b0
        public final java.util.Map<p252m1.AbstractC5433a, java.lang.Integer> j() {
                r0 = this;
                m1.b0 r0 = r0.f64905a
                java.util.Map r0 = r0.j()
                return r0
        }

        @Override // p252m1.InterfaceC5436b0
        public final void n() {
                r17 = this;
                r0 = r17
                m1.P r1 = r0.f64906b
                int r2 = r0.f64907c
                r1.f64870e = r2
                m1.b0 r0 = r0.f64908d
                r0.n()
                F.K<java.lang.Object, m1.M0$b> r0 = r1.f64876x
                long[] r2 = r0.f3547a
                int r3 = r2.length
                int r3 = r3 + (-2)
                if (r3 < 0) goto L78
                r5 = 0
            L17:
                r6 = r2[r5]
                long r8 = ~r6
                r10 = 7
                long r8 = r8 << r10
                long r8 = r8 & r6
                r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r8 = r8 & r10
                int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                if (r8 == 0) goto L73
                int r8 = r5 - r3
                int r8 = ~r8
                int r8 = r8 >>> 31
                r9 = 8
                int r8 = 8 - r8
                r10 = 0
            L31:
                if (r10 >= r8) goto L71
                r11 = 255(0xff, double:1.26E-321)
                long r11 = r11 & r6
                r13 = 128(0x80, double:6.3E-322)
                int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r11 >= 0) goto L6d
                int r11 = r5 << 3
                int r11 = r11 + r10
                java.lang.Object[] r12 = r0.f3548b
                r12 = r12[r11]
                java.lang.Object[] r13 = r0.f3549c
                r13 = r13[r11]
                m1.M0$b r13 = (m1.M0.b) r13
                B0.c<java.lang.Object> r14 = r1.f64877y
                int r15 = r14.r(r12)
                if (r15 < 0) goto L55
                int r4 = r1.f64870e
                if (r15 < r4) goto L6d
            L55:
                if (r15 < 0) goto L5f
                java.lang.Object r4 = p252m1.K0.f64844b
                T[] r14 = r14.f755a
                r16 = r14[r15]
                r14[r15] = r4
            L5f:
                F.K<java.lang.Object, o1.E> r4 = r1.f64875k
                boolean r4 = r4.a(r12)
                if (r4 == 0) goto L6a
                r13.dispose()
            L6a:
                r0.l(r11)
            L6d:
                long r6 = r6 >> r9
                int r10 = r10 + 1
                goto L31
            L71:
                if (r8 != r9) goto L78
            L73:
                if (r5 == r3) goto L78
                int r5 = r5 + 1
                goto L17
            L78:
                int r0 = r1.f64869d
                r1.h(r0)
                return
        }

        @Override // p252m1.InterfaceC5436b0
        public final p308oi.l<p252m1.H0, kotlin.Unit> o() {
                r0 = this;
                m1.b0 r0 = r0.f64905a
                oi.l r0 = r0.o()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p252m1.InterfaceC5436b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.InterfaceC5436b0 f64909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p252m1.P f64910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f64911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p252m1.InterfaceC5436b0 f64912d;

        public b(p252m1.InterfaceC5436b0 r1, p252m1.P r2, int r3, p252m1.InterfaceC5436b0 r4) {
                r0 = this;
                r0.<init>()
                r0.f64910b = r2
                r0.f64911c = r3
                r0.f64912d = r4
                r0.f64909a = r1
                return
        }

        @Override // p252m1.InterfaceC5436b0
        public final int e() {
                r0 = this;
                m1.b0 r0 = r0.f64909a
                int r0 = r0.e()
                return r0
        }

        @Override // p252m1.InterfaceC5436b0
        public final int g() {
                r0 = this;
                m1.b0 r0 = r0.f64909a
                int r0 = r0.g()
                return r0
        }

        @Override // p252m1.InterfaceC5436b0
        public final java.util.Map<p252m1.AbstractC5433a, java.lang.Integer> j() {
                r0 = this;
                m1.b0 r0 = r0.f64909a
                java.util.Map r0 = r0.j()
                return r0
        }

        @Override // p252m1.InterfaceC5436b0
        public final void n() {
                r2 = this;
                m1.P r0 = r2.f64910b
                int r1 = r2.f64911c
                r0.f64869d = r1
                m1.b0 r2 = r2.f64912d
                r2.n()
                o1.E r2 = r0.f64866a
                o1.E r2 = r2.f66495j
                if (r2 != 0) goto L16
                int r2 = r0.f64869d
                r0.h(r2)
            L16:
                return
        }

        @Override // p252m1.InterfaceC5436b0
        public final p308oi.l<p252m1.H0, kotlin.Unit> o() {
                r0 = this;
                m1.b0 r0 = r0.f64909a
                oi.l r0 = r0.o()
                return r0
        }
    }

    public S(p252m1.P r1, p308oi.p<? super p252m1.N0, ? super O1.a, ? extends p252m1.InterfaceC5436b0> r2, java.lang.String r3) {
            r0 = this;
            r0.f64903b = r1
            r0.f64904c = r2
            r0.<init>(r3)
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r3, java.util.List<? extends p252m1.Z> r4, long r5) {
            r2 = this;
            m1.P r4 = r2.f64903b
            O1.n r0 = r3.getLayoutDirection()
            m1.P$c r1 = r4.f64873h
            r1.f64888a = r0
            float r0 = r3.getDensity()
            r1.f64889b = r0
            float r0 = r3.y1()
            r1.f64890c = r0
            boolean r3 = r3.k0()
            oi.p<m1.N0, O1.a, m1.b0> r2 = r2.f64904c
            r0 = 0
            if (r3 != 0) goto L3c
            o1.E r3 = r4.f64866a
            o1.E r3 = r3.f66495j
            if (r3 == 0) goto L3c
            r4.f64870e = r0
            O1.a r3 = new O1.a
            r3.<init>(r5)
            m1.P$a r5 = r4.f64874j
            java.lang.Object r2 = r2.invoke(r5, r3)
            m1.b0 r2 = (p252m1.InterfaceC5436b0) r2
            int r3 = r4.f64870e
            m1.S$a r5 = new m1.S$a
            r5.<init>(r2, r4, r3, r2)
            return r5
        L3c:
            r4.f64869d = r0
            O1.a r3 = new O1.a
            r3.<init>(r5)
            java.lang.Object r2 = r2.invoke(r1, r3)
            m1.b0 r2 = (p252m1.InterfaceC5436b0) r2
            int r3 = r4.f64869d
            m1.S$b r5 = new m1.S$b
            r5.<init>(r2, r4, r3, r2)
            return r5
    }
}
