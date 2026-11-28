package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p311p0.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p311p0.p0 f67695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f67696b;

        public a(p311p0.p0 r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f67695a = r1
                r0.f67696b = r2
                return
        }

        @Override // p311p0.r
        public final long a() {
                r2 = this;
                p0.p0 r0 = r2.f67695a
                boolean r2 = r2.f67696b
                long r0 = r0.l(r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p024b0.InterfaceC3024m1 f67697a;

        public b(p024b0.InterfaceC3024m1 r1) {
                r0 = this;
                r0.<init>()
                r0.f67697a = r1
                return
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final java.lang.Object invoke(p173i1.E r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r2 = this;
                b0.Z0 r0 = new b0.Z0
                r1 = 0
                b0.m1 r2 = r2.f67697a
                r0.<init>(r3, r2, r1)
                java.lang.Object r2 = Nj.H.e(r0, r4)
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                if (r2 != r3) goto L11
                goto L13
            L11:
                kotlin.Unit r2 = kotlin.Unit.f62964a
            L13:
                if (r2 != r3) goto L16
                return r2
            L16:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f67698a = null;

        static {
                b0.F0[] r0 = p024b0.F0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                b0.F0 r1 = p024b0.F0.Cursor     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                b0.F0 r1 = p024b0.F0.SelectionStart     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                b0.F0 r1 = p024b0.F0.SelectionEnd     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                p0.s0.c.f67698a = r0
                return
        }
    }

    public static final void a(boolean r12, K1.g r13, p311p0.p0 r14, p506z0.InterfaceC6988n r15, int r16) {
            r11 = r16
            r0 = -1344558920(0xffffffffafdba8b8, float:-3.995575E-10)
            r2 = r15
            z0.q r8 = r15.i(r0)
            r0 = r11 & 6
            r2 = 4
            if (r0 != 0) goto L1a
            boolean r0 = r8.c(r12)
            if (r0 == 0) goto L17
            r0 = r2
            goto L18
        L17:
            r0 = 2
        L18:
            r0 = r0 | r11
            goto L1b
        L1a:
            r0 = r11
        L1b:
            r3 = r11 & 48
            r4 = 32
            if (r3 != 0) goto L30
            int r3 = r13.ordinal()
            boolean r3 = r8.e(r3)
            if (r3 == 0) goto L2d
            r3 = r4
            goto L2f
        L2d:
            r3 = 16
        L2f:
            r0 = r0 | r3
        L30:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L40
            boolean r3 = r8.C(r14)
            if (r3 == 0) goto L3d
            r3 = 256(0x100, float:3.59E-43)
            goto L3f
        L3d:
            r3 = 128(0x80, float:1.8E-43)
        L3f:
            r0 = r0 | r3
        L40:
            r3 = r0 & 147(0x93, float:2.06E-43)
            r5 = 1
            r6 = 146(0x92, float:2.05E-43)
            r7 = 0
            if (r3 == r6) goto L4a
            r3 = r5
            goto L4b
        L4a:
            r3 = r7
        L4b:
            r6 = r0 & 1
            boolean r3 = r8.s(r6, r3)
            if (r3 == 0) goto Lf2
            r3 = r0 & 14
            if (r3 != r2) goto L59
            r6 = r5
            goto L5a
        L59:
            r6 = r7
        L5a:
            boolean r9 = r8.O(r14)
            r6 = r6 | r9
            java.lang.Object r9 = r8.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != 0) goto L69
            if (r9 != r10) goto L71
        L69:
            p0.n0 r9 = new p0.n0
            r9.<init>(r14, r12)
            r8.t(r9)
        L71:
            b0.m1 r9 = (p024b0.InterfaceC3024m1) r9
            boolean r6 = r8.C(r14)
            if (r3 != r2) goto L7a
            goto L7b
        L7a:
            r5 = r7
        L7b:
            r2 = r6 | r5
            java.lang.Object r3 = r8.A()
            if (r2 != 0) goto L85
            if (r3 != r10) goto L8d
        L85:
            p0.s0$a r3 = new p0.s0$a
            r3.<init>(r14, r12)
            r8.t(r3)
        L8d:
            p0.r r3 = (p311p0.r) r3
            E1.L r2 = r14.n()
            long r5 = r2.f3072b
            boolean r2 = p507z1.W.h(r5)
            if (r12 == 0) goto La5
            E1.L r5 = r14.n()
            long r5 = r5.f3072b
            long r4 = r5 >> r4
        La3:
            int r4 = (int) r4
            goto Lb2
        La5:
            E1.L r4 = r14.n()
            long r4 = r4.f3072b
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            goto La3
        Lb2:
            b0.U0 r5 = r14.f67661d
            if (r5 == 0) goto Lc4
            b0.O1 r5 = r5.d()
            if (r5 == 0) goto Lc4
            z1.Q r5 = r5.f34333a
            float r4 = p024b0.N1.a(r5, r4)
        Lc2:
            r6 = r4
            goto Lc6
        Lc4:
            r4 = 0
            goto Lc2
        Lc6:
            O0.i$a r4 = O0.i.a.f14365a
            boolean r5 = r8.C(r9)
            java.lang.Object r7 = r8.A()
            if (r5 != 0) goto Ld4
            if (r7 != r10) goto Ldc
        Ld4:
            p0.s0$b r7 = new p0.s0$b
            r7.<init>(r9)
            r8.t(r7)
        Ldc:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r7 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r7
            O0.i r7 = p173i1.M.b(r4, r9, r7)
            int r0 = r0 << 3
            r9 = r0 & 1008(0x3f0, float:1.413E-42)
            r10 = 16
            r4 = 0
            r1 = r12
            r0 = r3
            r3 = r2
            r2 = r13
            p311p0.C5627j.b(r0, r1, r2, r3, r4, r6, r7, r8, r9, r10)
            goto Lf5
        Lf2:
            r8.I()
        Lf5:
            z0.S0 r0 = r8.a0()
            if (r0 == 0) goto L102
            b0.e0 r2 = new b0.e0
            r2.<init>(r12, r13, r14, r11)
            r0.f85921d = r2
        L102:
            return
    }
}
