package p291o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class L extends p252m1.y0 implements p291o1.W, p291o1.Z {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final o1.L.a f66547L = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public F.K<p252m1.F0, F.L<p291o1.O0<p291o1.E>>> f66548H;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o1.L.b f66549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p308oi.l<? super p252m1.H0, kotlin.Unit> f66550g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p291o1.C0 f66551h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f66552j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f66553k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p252m1.X f66554x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p291o1.F0 f66555y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<p291o1.C0, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o1.L.a f66556a = null;

        static {
                o1.L$a r0 = new o1.L$a
                r1 = 1
                r0.<init>(r1)
                o1.L.a.f66556a = r0
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(p291o1.C0 r15) {
                r14 = this;
                r1 = r15
                o1.C0 r1 = (p291o1.C0) r1
                boolean r14 = r1.Z0()
                if (r14 == 0) goto L71
                o1.L r0 = r1.f66462b
                boolean r14 = r0.l
                if (r14 == 0) goto L10
                goto L71
            L10:
                m1.b0 r14 = r1.f66461a
                oi.l r14 = r14.o()
                F.K<m1.F0, F.L<o1.O0<o1.E>>> r15 = r0.f66548H
                if (r14 != 0) goto L65
                if (r15 == 0) goto L71
                java.lang.Object[] r14 = r15.f3549c
                long[] r1 = r15.f3547a
                int r2 = r1.length
                int r2 = r2 + (-2)
                if (r2 < 0) goto L61
                r3 = 0
                r4 = r3
            L27:
                r5 = r1[r4]
                long r7 = ~r5
                r9 = 7
                long r7 = r7 << r9
                long r7 = r7 & r5
                r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r7 = r7 & r9
                int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r7 == 0) goto L5c
                int r7 = r4 - r2
                int r7 = ~r7
                int r7 = r7 >>> 31
                r8 = 8
                int r7 = 8 - r7
                r9 = r3
            L41:
                if (r9 >= r7) goto L5a
                r10 = 255(0xff, double:1.26E-321)
                long r10 = r10 & r5
                r12 = 128(0x80, double:6.3E-322)
                int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r10 >= 0) goto L56
                int r10 = r4 << 3
                int r10 = r10 + r9
                r10 = r14[r10]
                F.L r10 = (F.L) r10
                r0.M0(r10)
            L56:
                long r5 = r5 >> r8
                int r9 = r9 + 1
                goto L41
            L5a:
                if (r7 != r8) goto L61
            L5c:
                if (r4 == r2) goto L61
                int r4 = r4 + 1
                goto L27
            L61:
                r15.g()
                goto L71
            L65:
                r4 = 0
                r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
                r0.l0(r1, r2, r4)
                r0.f66550g = r14
            L71:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements p252m1.H0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f66557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f66558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f66559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p291o1.L f66560d;

        public b(p291o1.L r3) {
                r2 = this;
                r2.<init>()
                r2.f66560d = r3
                r0 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
                r2.f66558b = r0
                r0 = 0
                r2.f66559c = r0
                return
        }

        @Override // p252m1.H0
        public final void C0(p252m1.F0 r6, float r7) {
                r5 = this;
                o1.L r5 = r5.f66560d
                o1.F0 r0 = r5.f66555y
                if (r0 != 0) goto Ld
                o1.F0 r0 = new o1.F0
                r0.<init>()
                r5.f66555y = r0
            Ld:
                m1.F0[] r5 = r0.f66517b
                int r5 = p042bi.n.Y(r5, r6)
                r1 = 1
                if (r5 >= 0) goto L55
                int r5 = r0.f66516a
                m1.F0[] r2 = r0.f66517b
                int r3 = r2.length
                if (r5 != r3) goto L42
                int r3 = r5 * 2
                java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
                java.lang.String r4 = "copyOf(...)"
                kotlin.jvm.internal.l.f(r2, r4)
                m1.F0[] r2 = (p252m1.F0[]) r2
                r0.f66517b = r2
                float[] r2 = r0.f66518c
                float[] r2 = java.util.Arrays.copyOf(r2, r3)
                kotlin.jvm.internal.l.f(r2, r4)
                r0.f66518c = r2
                byte[] r2 = r0.f66519d
                byte[] r2 = java.util.Arrays.copyOf(r2, r3)
                kotlin.jvm.internal.l.f(r2, r4)
                r0.f66519d = r2
            L42:
                m1.F0[] r2 = r0.f66517b
                r2[r5] = r6
                byte[] r6 = r0.f66519d
                r2 = 3
                r6[r5] = r2
                float[] r6 = r0.f66518c
                r6[r5] = r7
                int r5 = r0.f66516a
                int r5 = r5 + r1
                r0.f66516a = r5
                return
            L55:
                float[] r6 = r0.f66518c
                r2 = r6[r5]
                int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                if (r2 != 0) goto L68
                byte[] r6 = r0.f66519d
                r7 = r6[r5]
                r0 = 2
                if (r7 != r0) goto L67
                r7 = 0
                r6[r5] = r7
            L67:
                return
            L68:
                r6[r5] = r7
                byte[] r6 = r0.f66519d
                r6[r5] = r1
                return
        }

        @Override // p252m1.H0
        public final p252m1.A e1() {
                r6 = this;
                r0 = 1
                r6.f66557a = r0
                o1.L r0 = r6.f66560d
                m1.A r1 = r0.e1()
                long r2 = r6.f66558b
                r4 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
                boolean r2 = O1.j.b(r2, r4)
                if (r2 == 0) goto L28
                r2 = 0
                long r2 = r1.y(r2)
                long r2 = E1.M.s(r2)
                r6.f66558b = r2
                long r2 = r1.a()
                r6.f66559c = r2
            L28:
                o1.E r6 = r0.T1()
                o1.J r6 = r6.f66496j0
                r6.b()
                return r1
        }

        @Override // O1.c
        public final float getDensity() {
                r0 = this;
                o1.L r0 = r0.f66560d
                float r0 = r0.getDensity()
                return r0
        }

        @Override // O1.c
        public final float y1() {
                r0 = this;
                o1.L r0 = r0.f66560d
                float r0 = r0.y1()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p291o1.L f66561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f66562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f66563c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p291o1.C0 f66564d;

        public c(p291o1.L r1, long r2, long r4, p291o1.C0 r6) {
                r0 = this;
                r0.f66561a = r1
                r0.f66562b = r2
                r0.f66563c = r4
                r0.f66564d = r6
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r4 = this;
                o1.L r0 = r4.f66561a
                o1.L$b r1 = r0.I0()
                r2 = 0
                r1.f66557a = r2
                o1.L$b r1 = r0.I0()
                long r2 = r4.f66562b
                r1.f66558b = r2
                o1.L$b r1 = r0.I0()
                long r2 = r4.f66563c
                r1.f66559c = r2
                o1.C0 r4 = r4.f66564d
                m1.b0 r4 = r4.f66461a
                oi.l r4 = r4.o()
                if (r4 == 0) goto L2a
                o1.L$b r0 = r0.I0()
                r4.invoke(r0)
            L2a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            o1.L$a r0 = o1.L.a.f66556a
            p291o1.L.f66547L = r0
            return
    }

    public L() {
            r1 = this;
            r1.<init>()
            m1.z0$a r0 = p252m1.z0.f65027a
            m1.X r0 = new m1.X
            r0.<init>(r1)
            r1.f66554x = r0
            return
    }

    public static void J0(p291o1.AbstractC5558d0 r1) {
            o1.d0 r0 = r1.f66711U
            if (r0 == 0) goto L7
            o1.E r0 = r0.f66708M
            goto L8
        L7:
            r0 = 0
        L8:
            o1.E r1 = r1.f66708M
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L1a
            o1.J r1 = r1.f66496j0
            o1.T r1 = r1.f66543p
            o1.G r1 = r1.f66632a0
            r1.g()
            return
        L1a:
            o1.J r1 = r1.f66496j0
            o1.T r1 = r1.f66543p
            o1.b r1 = r1.g()
            if (r1 == 0) goto L2d
            o1.T r1 = (p291o1.T) r1
            o1.G r1 = r1.f66632a0
            if (r1 == 0) goto L2d
            r1.g()
        L2d:
            return
    }

    public abstract p291o1.L A0();

    public abstract long B0();

    public final o1.L.b I0() {
            r1 = this;
            o1.L$b r0 = r1.f66549f
            if (r0 != 0) goto Lb
            o1.L$b r0 = new o1.L$b
            r0.<init>(r1)
            r1.f66549f = r0
        Lb:
            return r0
    }

    public final void M0(F.L<p291o1.O0<p291o1.E>> r14) {
            r13 = this;
            java.lang.Object[] r0 = r14.f3555b
            long[] r14 = r14.f3554a
            int r1 = r14.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L57
            r2 = 0
            r3 = r2
        Lb:
            r4 = r14[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L52
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L25:
            if (r8 >= r6) goto L50
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L4c
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            o1.O0 r9 = (p291o1.O0) r9
            java.lang.Object r9 = r9.get()
            o1.E r9 = (p291o1.E) r9
            if (r9 == 0) goto L4c
            boolean r10 = r13.k0()
            if (r10 == 0) goto L49
            r9.d0(r2)
            goto L4c
        L49:
            r9.f0(r2)
        L4c:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L25
        L50:
            if (r6 != r7) goto L57
        L52:
            if (r3 == r1) goto L57
            int r3 = r3 + 1
            goto Lb
        L57:
            return
    }

    public abstract void O0();

    @Override // p291o1.W
    public abstract p291o1.E T1();

    public final void c0(p291o1.E r32, p252m1.F0 r33) {
            r31 = this;
            r0 = r31
            r1 = r33
            F.K<m1.F0, F.L<o1.O0<o1.E>>> r2 = r0.f66548H
            r7 = 7
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r10 = 8
            if (r2 == 0) goto L108
            java.lang.Object[] r12 = r2.f3549c
            long[] r2 = r2.f3547a
            int r13 = r2.length
            int r13 = r13 + (-2)
            if (r13 < 0) goto L108
            r14 = 0
            r15 = 128(0x80, double:6.3E-322)
        L1c:
            r3 = r2[r14]
            r17 = 255(0xff, double:1.26E-321)
            long r5 = ~r3
            long r5 = r5 << r7
            long r5 = r5 & r3
            long r5 = r5 & r8
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r5 == 0) goto Lf0
            int r5 = r14 - r13
            int r5 = ~r5
            int r5 = r5 >>> 31
            int r5 = 8 - r5
            r6 = 0
        L30:
            if (r6 >= r5) goto Le4
            long r19 = r3 & r17
            int r19 = (r19 > r15 ? 1 : (r19 == r15 ? 0 : -1))
            if (r19 >= 0) goto Lc6
            int r19 = r14 << 3
            int r19 = r19 + r6
            r19 = r12[r19]
            r20 = r7
            r7 = r19
            F.L r7 = (F.L) r7
            r21 = r8
            java.lang.Object[] r8 = r7.f3555b
            long[] r9 = r7.f3554a
            int r11 = r9.length
            int r11 = r11 + (-2)
            if (r11 < 0) goto Lbb
            r23 = r15
            r15 = 0
            r16 = r10
        L54:
            r25 = r11
            r10 = r9[r15]
            r26 = r2
            r27 = r3
            long r2 = ~r10
            long r2 = r2 << r20
            long r2 = r2 & r10
            long r2 = r2 & r21
            int r2 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r2 == 0) goto Lab
            int r2 = r15 - r25
            int r2 = ~r2
            int r2 = r2 >>> 31
            int r2 = 8 - r2
            r3 = 0
        L6e:
            if (r3 >= r2) goto La2
            long r29 = r10 & r17
            int r4 = (r29 > r23 ? 1 : (r29 == r23 ? 0 : -1))
            if (r4 >= 0) goto L97
            int r4 = r15 << 3
            int r4 = r4 + r3
            r29 = r8[r4]
            o1.O0 r29 = (p291o1.O0) r29
            java.lang.Object r29 = r29.get()
            o1.E r29 = (p291o1.E) r29
            r30 = r3
            if (r29 == 0) goto L91
            boolean r3 = r29.b()
            r29 = r6
            r6 = 1
            if (r3 != r6) goto L93
            goto L9b
        L91:
            r29 = r6
        L93:
            r7.m(r4)
            goto L9b
        L97:
            r30 = r3
            r29 = r6
        L9b:
            long r10 = r10 >> r16
            int r3 = r30 + 1
            r6 = r29
            goto L6e
        La2:
            r29 = r6
            r3 = r16
            if (r2 != r3) goto Lc3
        La8:
            r11 = r25
            goto Lae
        Lab:
            r29 = r6
            goto La8
        Lae:
            if (r15 == r11) goto Lc3
            int r15 = r15 + 1
            r2 = r26
            r3 = r27
            r6 = r29
            r16 = 8
            goto L54
        Lbb:
            r26 = r2
            r27 = r3
            r29 = r6
            r23 = r15
        Lc3:
            r3 = 8
            goto Ld3
        Lc6:
            r26 = r2
            r27 = r3
            r29 = r6
            r20 = r7
            r21 = r8
            r23 = r15
            r3 = r10
        Ld3:
            long r6 = r27 >> r3
            int r2 = r29 + 1
            r10 = r3
            r3 = r6
            r7 = r20
            r8 = r21
            r15 = r23
            r6 = r2
            r2 = r26
            goto L30
        Le4:
            r26 = r2
            r20 = r7
            r21 = r8
            r3 = r10
            r23 = r15
            if (r5 != r3) goto L110
            goto Lf8
        Lf0:
            r26 = r2
            r20 = r7
            r21 = r8
            r23 = r15
        Lf8:
            if (r14 == r13) goto L110
            int r14 = r14 + 1
            r7 = r20
            r8 = r21
            r15 = r23
            r2 = r26
            r10 = 8
            goto L1c
        L108:
            r20 = r7
            r21 = r8
            r17 = 255(0xff, double:1.26E-321)
            r23 = 128(0x80, double:6.3E-322)
        L110:
            F.K<m1.F0, F.L<o1.O0<o1.E>>> r2 = r0.f66548H
            if (r2 == 0) goto L164
            long[] r3 = r2.f3547a
            int r4 = r3.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L164
            r5 = 0
        L11c:
            r6 = r3[r5]
            long r8 = ~r6
            long r8 = r8 << r20
            long r8 = r8 & r6
            long r8 = r8 & r21
            int r8 = (r8 > r21 ? 1 : (r8 == r21 ? 0 : -1))
            if (r8 == 0) goto L15d
            int r8 = r5 - r4
            int r8 = ~r8
            int r8 = r8 >>> 31
            r16 = 8
            int r10 = 8 - r8
            r8 = 0
        L132:
            if (r8 >= r10) goto L158
            long r11 = r6 & r17
            int r9 = (r11 > r23 ? 1 : (r11 == r23 ? 0 : -1))
            if (r9 >= 0) goto L152
            int r9 = r5 << 3
            int r9 = r9 + r8
            java.lang.Object[] r11 = r2.f3548b
            r11 = r11[r9]
            java.lang.Object[] r12 = r2.f3549c
            r12 = r12[r9]
            F.L r12 = (F.L) r12
            m1.F0 r11 = (p252m1.F0) r11
            boolean r11 = r12.b()
            if (r11 == 0) goto L152
            r2.l(r9)
        L152:
            r9 = 8
            long r6 = r6 >> r9
            int r8 = r8 + 1
            goto L132
        L158:
            r9 = 8
            if (r10 != r9) goto L164
            goto L15f
        L15d:
            r9 = 8
        L15f:
            if (r5 == r4) goto L164
            int r5 = r5 + 1
            goto L11c
        L164:
            F.K<m1.F0, F.L<o1.O0<o1.E>>> r2 = r0.f66548H
            r3 = 0
            if (r2 != 0) goto L170
            F.K r2 = new F.K
            r2.<init>(r3)
            r0.f66548H = r2
        L170:
            java.lang.Object r0 = r2.d(r1)
            if (r0 != 0) goto L17e
            F.L r0 = new F.L
            r0.<init>(r3)
            r2.m(r1, r0)
        L17e:
            F.L r0 = (F.L) r0
            o1.O0 r1 = new o1.O0
            r2 = r32
            r1.<init>(r2)
            r0.k(r1)
            return
    }

    public abstract int e0(p252m1.AbstractC5433a r1);

    public abstract p252m1.A e1();

    @Override // p252m1.InterfaceC5440d0
    public final p252m1.InterfaceC5436b0 e2(int r9, int r10, java.util.Map r11, androidx.compose.ui.platform.a.C0347a.c r12, p308oi.l r13) {
            r8 = this;
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r9 & r0
            if (r1 != 0) goto La
            r0 = r0 & r10
            if (r0 != 0) goto La
            goto L28
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Size("
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = " x "
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ") is out of range. Each dimension must be between 0 and 16777215."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            p234l1.a.b(r0)
        L28:
            o1.M r1 = new o1.M
            r7 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
    }

    @Override // p252m1.InterfaceC5442e0
    public final int h(p252m1.AbstractC5433a r4) {
            r3 = this;
            boolean r0 = r3.u0()
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != 0) goto L9
            goto Lf
        L9:
            int r0 = r3.e0(r4)
            if (r0 != r1) goto L10
        Lf:
            return r1
        L10:
            boolean r4 = r4 instanceof p252m1.Q0
            if (r4 == 0) goto L1b
            long r3 = r3.f65023e
            r1 = 32
            long r3 = r3 >> r1
        L19:
            int r3 = (int) r3
            goto L24
        L1b:
            long r3 = r3.f65023e
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            goto L19
        L24:
            int r0 = r0 + r3
            return r0
    }

    @Override // p291o1.Z
    public final void k(boolean r5) {
            r4 = this;
            o1.L r0 = r4.A0()
            r1 = 0
            if (r0 == 0) goto Lc
            o1.E r0 = r0.T1()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            o1.E r2 = r4.T1()
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L1a
            r4.f66552j = r5
            return
        L1a:
            if (r0 == 0) goto L21
            o1.J r2 = r0.f66496j0
            o1.E$d r2 = r2.f66532d
            goto L22
        L21:
            r2 = r1
        L22:
            o1.E$d r3 = o1.E.d.LayingOut
            if (r2 == r3) goto L32
            if (r0 == 0) goto L2c
            o1.J r0 = r0.f66496j0
            o1.E$d r1 = r0.f66532d
        L2c:
            o1.E$d r0 = o1.E.d.LookaheadLayingOut
            if (r1 != r0) goto L31
            goto L32
        L31:
            return
        L32:
            r4.f66552j = r5
            return
    }

    @Override // p252m1.InterfaceC5474v
    public boolean k0() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void l0(p291o1.C0 r24, long r25, long r27) {
            r23 = this;
            r1 = r23
            F.K<m1.F0, F.L<o1.O0<o1.E>>> r7 = r1.f66548H
            o1.F0 r0 = r1.f66555y
            if (r0 != 0) goto Lf
            o1.F0 r0 = new o1.F0
            r0.<init>()
            r1.f66555y = r0
        Lf:
            r8 = r0
            o1.E r0 = r1.T1()
            androidx.compose.ui.platform.a r0 = r0.f66468L
            if (r0 == 0) goto L32
            o1.A0 r9 = r0.getSnapshotObserver()
            if (r9 == 0) goto L32
            o1.L$c r0 = new o1.L$c
            r6 = r24
            r2 = r25
            r4 = r27
            r0.<init>(r1, r2, r4, r6)
            M0.t r1 = r9.f66444a
            o1.L$a r2 = p291o1.L.f66547L
            r6 = r24
            r1.c(r6, r2, r0)
        L32:
            boolean r0 = r23.k0()
            int r1 = r8.f66516a
            r3 = 0
        L39:
            F.L<o1.O0<o1.E>> r4 = r8.f66520e
            F.L<m1.F0> r5 = r8.f66521f
            if (r3 >= r1) goto L6a
            byte[] r6 = r8.f66519d
            r6 = r6[r3]
            r9 = 3
            if (r6 != r9) goto L51
            m1.F0[] r4 = r8.f66517b
            r4 = r4[r3]
            kotlin.jvm.internal.l.d(r4)
            r5.k(r4)
            goto L67
        L51:
            if (r6 == 0) goto L67
            if (r7 == 0) goto L67
            m1.F0[] r5 = r8.f66517b
            r5 = r5[r3]
            kotlin.jvm.internal.l.d(r5)
            java.lang.Object r5 = r7.k(r5)
            F.L r5 = (F.L) r5
            if (r5 == 0) goto L67
            r4.j(r5)
        L67:
            int r3 = r3 + 1
            goto L39
        L6a:
            int r1 = r8.f66516a
            r3 = 0
            r6 = 0
        L6e:
            r7 = 2
            if (r3 >= r1) goto L89
            byte[] r9 = r8.f66519d
            r10 = r9[r3]
            if (r10 != r7) goto L7a
            int r6 = r6 + 1
            goto L84
        L7a:
            if (r6 <= 0) goto L84
            int r10 = r3 - r6
            m1.F0[] r11 = r8.f66517b
            r12 = r11[r3]
            r11[r10] = r12
        L84:
            r9[r3] = r7
            int r3 = r3 + 1
            goto L6e
        L89:
            int r1 = r8.f66516a
            int r3 = r1 - r6
        L8d:
            r9 = 0
            if (r3 >= r1) goto L97
            m1.F0[] r10 = r8.f66517b
            r10[r3] = r9
            int r3 = r3 + 1
            goto L8d
        L97:
            int r1 = r8.f66516a
            int r1 = r1 - r6
            r8.f66516a = r1
            o1.L r1 = r23.A0()
            java.lang.Object[] r3 = r5.f3555b
            long[] r6 = r5.f3554a
            int r8 = r6.length
            int r8 = r8 - r7
            r14 = 7
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r24 = r7
            r7 = 8
            if (r8 < 0) goto L149
            r26 = 128(0x80, double:6.3E-322)
            r9 = 0
        Lb5:
            r10 = r6[r9]
            r17 = 255(0xff, double:1.26E-321)
            long r12 = ~r10
            long r12 = r12 << r14
            long r12 = r12 & r10
            long r12 = r12 & r15
            int r12 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r12 == 0) goto L135
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = 0
        Lc9:
            if (r13 >= r12) goto L12b
            long r19 = r10 & r17
            int r19 = (r19 > r26 ? 1 : (r19 == r26 ? 0 : -1))
            if (r19 >= 0) goto L116
            int r19 = r9 << 3
            int r19 = r19 + r13
            r19 = r3[r19]
            r28 = r14
            r14 = r19
            m1.F0 r14 = (p252m1.F0) r14
            r19 = r15
            if (r1 != 0) goto Le4
            r15 = r23
            goto Le5
        Le4:
            r15 = r1
        Le5:
            r21 = r7
            r2 = r15
        Le8:
            o1.F0 r7 = r2.f66555y
            if (r7 == 0) goto Lf8
            m1.F0[] r7 = r7.f66517b
            boolean r7 = p042bi.n.N(r7, r14)
            r22 = r0
            r0 = 1
            if (r7 != r0) goto Lfa
            goto L100
        Lf8:
            r22 = r0
        Lfa:
            o1.L r0 = r2.A0()
            if (r0 != 0) goto L112
        L100:
            F.K<m1.F0, F.L<o1.O0<o1.E>>> r0 = r2.f66548H
            if (r0 == 0) goto L10b
            java.lang.Object r0 = r0.k(r14)
            F.L r0 = (F.L) r0
            goto L10c
        L10b:
            r0 = 0
        L10c:
            if (r0 == 0) goto L11e
            r15.M0(r0)
            goto L11e
        L112:
            r2 = r0
            r0 = r22
            goto Le8
        L116:
            r22 = r0
            r21 = r7
            r28 = r14
            r19 = r15
        L11e:
            long r10 = r10 >> r21
            int r13 = r13 + 1
            r14 = r28
            r15 = r19
            r7 = r21
            r0 = r22
            goto Lc9
        L12b:
            r22 = r0
            r0 = r7
            r28 = r14
            r19 = r15
            if (r12 != r0) goto L153
            goto L13b
        L135:
            r22 = r0
            r28 = r14
            r19 = r15
        L13b:
            if (r9 == r8) goto L153
            int r9 = r9 + 1
            r14 = r28
            r15 = r19
            r0 = r22
            r7 = 8
            goto Lb5
        L149:
            r22 = r0
            r28 = r14
            r19 = r15
            r26 = 128(0x80, double:6.3E-322)
            r17 = 255(0xff, double:1.26E-321)
        L153:
            r5.e()
            java.lang.Object[] r0 = r4.f3555b
            long[] r1 = r4.f3554a
            int r2 = r1.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L1af
            r3 = 0
        L160:
            r5 = r1[r3]
            long r7 = ~r5
            long r7 = r7 << r28
            long r7 = r7 & r5
            long r7 = r7 & r19
            int r7 = (r7 > r19 ? 1 : (r7 == r19 ? 0 : -1))
            if (r7 == 0) goto L1a7
            int r7 = r3 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r21 = 8
            int r7 = 8 - r7
            r8 = 0
        L176:
            if (r8 >= r7) goto L1a1
            long r9 = r5 & r17
            int r9 = (r9 > r26 ? 1 : (r9 == r26 ? 0 : -1))
            if (r9 >= 0) goto L19b
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            o1.O0 r9 = (p291o1.O0) r9
            java.lang.Object r9 = r9.get()
            o1.E r9 = (p291o1.E) r9
            if (r9 == 0) goto L19b
            if (r22 == 0) goto L194
            r10 = 0
            r9.d0(r10)
            goto L198
        L194:
            r10 = 0
            r9.f0(r10)
        L198:
            r9 = 8
            goto L19d
        L19b:
            r10 = 0
            goto L198
        L19d:
            long r5 = r5 >> r9
            int r8 = r8 + 1
            goto L176
        L1a1:
            r9 = 8
            r10 = 0
            if (r7 != r9) goto L1af
            goto L1aa
        L1a7:
            r9 = 8
            r10 = 0
        L1aa:
            if (r3 == r2) goto L1af
            int r3 = r3 + 1
            goto L160
        L1af:
            r4.e()
            return
    }

    public final void n0(p252m1.InterfaceC5436b0 r15) {
            r14 = this;
            F.K<m1.F0, F.L<o1.O0<o1.E>>> r0 = r14.f66548H
            boolean r1 = r14.l
            if (r1 == 0) goto L8
            goto Lbd
        L8:
            oi.l r1 = r15.o()
            r2 = 0
            if (r1 != 0) goto L59
            if (r0 == 0) goto Lbd
            java.lang.Object[] r15 = r0.f3549c
            long[] r1 = r0.f3547a
            int r3 = r1.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L55
            r4 = r2
        L1b:
            r5 = r1[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L50
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r2
        L35:
            if (r9 >= r7) goto L4e
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4a
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r15[r10]
            F.L r10 = (F.L) r10
            r14.M0(r10)
        L4a:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L35
        L4e:
            if (r7 != r8) goto L55
        L50:
            if (r4 == r3) goto L55
            int r4 = r4 + 1
            goto L1b
        L55:
            r0.g()
            return
        L59:
            oi.l<? super m1.H0, kotlin.Unit> r0 = r14.f66550g
            r3 = 1
            if (r0 == r1) goto L60
            r0 = r3
            goto L61
        L60:
            r0 = r2
        L61:
            r4 = 0
            if (r0 != 0) goto L9a
            o1.L$b r1 = r14.I0()
            boolean r1 = r1.f66557a
            if (r1 == 0) goto L9a
            m1.A r0 = r14.e1()
            long r4 = r0.y(r4)
            long r4 = E1.M.s(r4)
            long r0 = r0.a()
            o1.L$b r6 = r14.I0()
            long r6 = r6.f66558b
            boolean r6 = O1.j.b(r4, r6)
            if (r6 == 0) goto L95
            o1.L$b r6 = r14.I0()
            long r6 = r6.f66559c
            boolean r6 = O1.l.b(r0, r6)
            if (r6 != 0) goto L96
        L95:
            r2 = r3
        L96:
            r3 = r4
            r5 = r0
            r0 = r2
            goto La1
        L9a:
            r1 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            r5 = r4
            r3 = r1
        La1:
            if (r0 == 0) goto Lbd
            o1.C0 r0 = r14.f66551h
            if (r0 == 0) goto Lac
            r0.f66461a = r15
        La9:
            r1 = r14
            r2 = r0
            goto Lb4
        Lac:
            o1.C0 r0 = new o1.C0
            r0.<init>(r15, r14)
            r14.f66551h = r0
            goto La9
        Lb4:
            r1.l0(r2, r3, r5)
            oi.l r14 = r15.o()
            r1.f66550g = r14
        Lbd:
            return
    }

    public abstract p291o1.L p0();

    public abstract boolean u0();

    public abstract p252m1.InterfaceC5436b0 w0();
}
