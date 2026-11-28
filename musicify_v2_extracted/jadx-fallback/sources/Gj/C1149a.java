package Gj;

/* JADX INFO: renamed from: Gj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1149a implements Re.Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f5511b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f5512c = 30000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f5513d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f5514e = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5515a;

    public /* synthetic */ C1149a(int r1) {
            r0 = this;
            r0.f5515a = r1
            r0.<init>()
            return
    }

    public static final long b(int r2) {
            if (r2 <= 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            if (r0 != 0) goto Lc
            java.lang.String r0 = "The span value should be higher than 0"
            R.d.a(r0)
        Lc:
            long r0 = (long) r2
            return r0
    }

    public static final void c(java.lang.String r10, java.lang.String r11, java.util.ArrayList r12, p308oi.l r13, p506z0.InterfaceC6988n r14, int r15) {
            java.lang.String r0 = "continueWithStandardDialog"
            kotlin.jvm.internal.l.g(r13, r0)
            r0 = 1908698201(0x71c46c59, float:1.9452815E30)
            z0.q r7 = r14.i(r0)
            boolean r14 = r7.O(r10)
            if (r14 == 0) goto L14
            r14 = 4
            goto L15
        L14:
            r14 = 2
        L15:
            r14 = r14 | r15
            boolean r0 = r7.O(r11)
            if (r0 == 0) goto L1f
            r0 = 32
            goto L21
        L1f:
            r0 = 16
        L21:
            r14 = r14 | r0
            boolean r0 = r7.C(r12)
            if (r0 == 0) goto L2b
            r0 = 256(0x100, float:3.59E-43)
            goto L2d
        L2b:
            r0 = 128(0x80, float:1.8E-43)
        L2d:
            r14 = r14 | r0
            boolean r0 = r7.C(r13)
            if (r0 == 0) goto L37
            r0 = 2048(0x800, float:2.87E-42)
            goto L39
        L37:
            r0 = 1024(0x400, float:1.435E-42)
        L39:
            r14 = r14 | r0
            r14 = r14 & 1171(0x493, float:1.641E-42)
            r0 = 1170(0x492, float:1.64E-42)
            if (r14 != r0) goto L4b
            boolean r14 = r7.j()
            if (r14 != 0) goto L47
            goto L4b
        L47:
            r7.I()
            goto L97
        L4b:
            r14 = -1334126396(0xffffffffb07ad8c4, float:-9.125751E-10)
            r7.P(r14)
            java.lang.Object r14 = r7.A()
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r14 != r0) goto L62
            Sa.i r14 = new Sa.i
            r0 = 1
            r14.<init>(r0)
            r7.t(r14)
        L62:
            r1 = r14
            oi.a r1 = (p308oi.a) r1
            r14 = 0
            r7.Y(r14)
            X6.g r14 = new X6.g
            r14.<init>(r10)
            r0 = -45209293(0xfffffffffd4e2933, float:-1.712718E37)
            r2 = 1
            H0.h r4 = H0.i.c(r0, r2, r14, r7)
            X6.h r14 = new X6.h
            r14.<init>(r11)
            r0 = 903280436(0x35d6f734, float:1.6016188E-6)
            H0.h r5 = H0.i.c(r0, r2, r14, r7)
            X6.i r14 = new X6.i
            r14.<init>(r12, r13)
            r0 = -1297480507(0xffffffffb2aa04c5, float:-1.9792774E-8)
            H0.h r6 = H0.i.c(r0, r2, r14, r7)
            r2 = 0
            r3 = 0
            r8 = 224262(0x36c06, float:3.14258E-40)
            r9 = 6
            com.apple.android.music.ui.modal.C4116p.b(r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L97:
            z0.S0 r14 = r7.a0()
            if (r14 == 0) goto Laa
            X6.f r0 = new X6.f
            r6 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r14.f85921d = r0
        Laa:
            return
    }

    public static final long d(java.lang.String r17) {
            r0 = r17
            r1 = 1
            int r2 = r0.length()
            if (r2 == 0) goto L193
            int r3 = Hj.a.f6551d
            r3 = 0
            char r4 = r0.charAt(r3)
            r5 = 43
            r6 = 45
            if (r4 == r5) goto L1a
            if (r4 == r6) goto L1a
            r4 = r3
            goto L1b
        L1a:
            r4 = r1
        L1b:
            if (r4 <= 0) goto L1f
            r5 = r1
            goto L20
        L1f:
            r5 = r3
        L20:
            if (r5 == 0) goto L2a
            boolean r5 = Gj.A.c0(r0, r6)
            if (r5 == 0) goto L2a
            r5 = r1
            goto L2b
        L2a:
            r5 = r3
        L2b:
            if (r2 <= r4) goto L18b
            char r6 = r0.charAt(r4)
            r7 = 80
            if (r6 != r7) goto L185
            int r4 = r4 + r1
            if (r4 == r2) goto L17f
            r6 = 0
            r7 = 0
            r9 = r3
        L3c:
            if (r4 >= r2) goto L177
            char r10 = r0.charAt(r4)
            r11 = 84
            if (r10 != r11) goto L53
            if (r9 != 0) goto L4d
            int r4 = r4 + r1
            if (r4 == r2) goto L4d
            r9 = r1
            goto L3c
        L4d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L53:
            r10 = r4
        L54:
            int r11 = r0.length()
            if (r10 >= r11) goto L71
            char r11 = r0.charAt(r10)
            r12 = 48
            if (r12 > r11) goto L67
            r12 = 58
            if (r11 >= r12) goto L67
            goto L6f
        L67:
            java.lang.String r12 = "+-."
            boolean r11 = Gj.A.G(r12, r11)
            if (r11 == 0) goto L71
        L6f:
            int r10 = r10 + r1
            goto L54
        L71:
            java.lang.String r10 = r0.substring(r4, r10)
            java.lang.String r11 = "substring(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            int r12 = r10.length()
            if (r12 == 0) goto L171
            int r12 = r10.length()
            int r12 = r12 + r4
            if (r12 < 0) goto L165
            int r4 = r0.length()
            if (r12 >= r4) goto L165
            char r4 = r0.charAt(r12)
            int r12 = r12 + r1
            if (r9 != 0) goto Laf
            r13 = 68
            if (r4 != r13) goto L9b
            Hj.c r4 = Hj.c.DAYS
            goto Ld7
        L9b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid or unsupported duration ISO non-time unit: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Laf:
            r13 = 72
            if (r4 == r13) goto Ld5
            r13 = 77
            if (r4 == r13) goto Ld2
            r13 = 83
            if (r4 != r13) goto Lbe
            Hj.c r4 = Hj.c.SECONDS
            goto Ld7
        Lbe:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid duration ISO time unit: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Ld2:
            Hj.c r4 = Hj.c.MINUTES
            goto Ld7
        Ld5:
            Hj.c r4 = Hj.c.HOURS
        Ld7:
            if (r6 == 0) goto Le8
            int r6 = r6.compareTo(r4)
            if (r6 <= 0) goto Le0
            goto Le8
        Le0:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unexpected order of duration components"
            r0.<init>(r1)
            throw r0
        Le8:
            r6 = 46
            r13 = 6
            int r6 = Gj.A.N(r10, r6, r3, r13)
            Hj.c r13 = Hj.c.SECONDS
            if (r4 != r13) goto L158
            if (r6 <= 0) goto L158
            java.lang.String r13 = r10.substring(r3, r6)
            kotlin.jvm.internal.l.f(r13, r11)
            long r13 = s(r13)
            long r13 = v(r13, r4)
            long r7 = Hj.a.s(r7, r13)
            java.lang.String r6 = r10.substring(r6)
            kotlin.jvm.internal.l.f(r6, r11)
            double r10 = java.lang.Double.parseDouble(r6)
            Hj.c r6 = Hj.c.NANOSECONDS
            double r13 = Gj.f.f(r10, r4, r6)
            boolean r6 = java.lang.Double.isNaN(r13)
            if (r6 != 0) goto L150
            long r13 = p347qi.a.c(r13)
            r15 = -4611686018426999999(0xc00000000005eb41, double:-2.0000000001722644)
            int r6 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r6 > 0) goto L13a
            r15 = 4611686018427000000(0x3ffffffffffa14c0, double:1.999999999913868)
            int r6 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r6 >= 0) goto L13a
            long r10 = k(r13)
            goto L148
        L13a:
            Hj.c r6 = Hj.c.MILLISECONDS
            double r10 = Gj.f.f(r10, r4, r6)
            long r10 = p347qi.a.c(r10)
            long r10 = j(r10)
        L148:
            long r7 = Hj.a.s(r7, r10)
        L14c:
            r6 = r4
            r4 = r12
            goto L3c
        L150:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Duration value cannot be NaN."
            r0.<init>(r1)
            throw r0
        L158:
            long r10 = s(r10)
            long r10 = v(r10, r4)
            long r7 = Hj.a.s(r7, r10)
            goto L14c
        L165:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Missing unit for value "
            java.lang.String r1 = r1.concat(r10)
            r0.<init>(r1)
            throw r0
        L171:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L177:
            if (r5 == 0) goto L17e
            long r0 = Hj.a.v(r7)
            return r0
        L17e:
            return r7
        L17f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L185:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L18b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No components"
            r0.<init>(r1)
            throw r0
        L193:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The string is empty"
            r0.<init>(r1)
            throw r0
    }

    public static final java.lang.Object e(java.util.List r6, K2.X r7, p150gi.c r8) {
            boolean r0 = r8 instanceof K2.C1579g
            if (r0 == 0) goto L13
            r0 = r8
            K2.g r0 = (K2.C1579g) r0
            int r1 = r0.f9994d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9994d = r1
            goto L18
        L13:
            K2.g r0 = new K2.g
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f9993c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9994d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.util.Iterator r6 = r0.f9992b
            java.io.Serializable r7 = r0.f9991a
            kotlin.jvm.internal.F r7 = (kotlin.jvm.internal.F) r7
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L30
            goto L67
        L30:
            r8 = move-exception
            goto L80
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            java.io.Serializable r6 = r0.f9991a
            java.util.List r6 = (java.util.List) r6
            p020ai.r.b(r8)
            goto L5c
        L42:
            p020ai.r.b(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            K2.h r2 = new K2.h
            r5 = 0
            r2.<init>(r6, r8, r5)
            r0.f9991a = r8
            r0.f9994d = r4
            java.lang.Object r6 = r7.a(r2, r0)
            if (r6 != r1) goto L5b
            goto L95
        L5b:
            r6 = r8
        L5c:
            kotlin.jvm.internal.F r7 = new kotlin.jvm.internal.F
            r7.<init>()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L67:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L8d
            java.lang.Object r8 = r6.next()
            oi.l r8 = (p308oi.l) r8
            r0.f9991a = r7     // Catch: java.lang.Throwable -> L30
            r0.f9992b = r6     // Catch: java.lang.Throwable -> L30
            r0.f9994d = r3     // Catch: java.lang.Throwable -> L30
            java.lang.Object r8 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L30
            if (r8 != r1) goto L67
            goto L95
        L80:
            T r2 = r7.f62969a
            if (r2 != 0) goto L87
            r7.f62969a = r8
            goto L67
        L87:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            L0.a.g(r2, r8)
            goto L67
        L8d:
            T r6 = r7.f62969a
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            if (r6 != 0) goto L96
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L95:
            return r1
        L96:
            throw r6
    }

    public static final U0.d f(p252m1.A r6) {
            m1.A r0 = r6.E()
            if (r0 == 0) goto Lc
            r1 = 1
            U0.d r6 = r0.N(r6, r1)
            return r6
        Lc:
            U0.d r0 = new U0.d
            long r1 = r6.a()
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            float r1 = (float) r1
            long r2 = r6.a()
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r6 = (int) r2
            float r6 = (float) r6
            r2 = 0
            r0.<init>(r2, r2, r1, r6)
            return r0
    }

    public static final U0.d g(p252m1.A r14, boolean r15) {
            m1.A r0 = m(r14)
            long r1 = r0.a()
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            float r1 = (float) r1
            long r4 = r0.a()
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            int r2 = (int) r4
            float r2 = (float) r2
            U0.d r14 = r0.N(r14, r15)
            float r4 = r14.f21745a
            r5 = 0
            if (r15 == 0) goto L2c
            int r8 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r8 >= 0) goto L27
            r4 = r5
        L27:
            int r8 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r8 <= 0) goto L2c
            r4 = r1
        L2c:
            float r8 = r14.f21746b
            if (r15 == 0) goto L3a
            int r9 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r9 >= 0) goto L35
            r8 = r5
        L35:
            int r9 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r9 <= 0) goto L3a
            r8 = r2
        L3a:
            float r9 = r14.f21747c
            if (r15 == 0) goto L4a
            int r10 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r10 >= 0) goto L43
            r9 = r5
        L43:
            int r10 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r10 <= 0) goto L48
            goto L49
        L48:
            r1 = r9
        L49:
            r9 = r1
        L4a:
            float r14 = r14.f21748d
            if (r15 == 0) goto L5b
            int r15 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r15 >= 0) goto L53
            goto L54
        L53:
            r5 = r14
        L54:
            int r14 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r14 <= 0) goto L59
            goto L5a
        L59:
            r2 = r5
        L5a:
            r14 = r2
        L5b:
            int r15 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r15 != 0) goto L60
            goto L64
        L60:
            int r15 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r15 != 0) goto L67
        L64:
            U0.d r14 = U0.d.f21744e
            return r14
        L67:
            int r15 = java.lang.Float.floatToRawIntBits(r4)
            long r1 = (long) r15
            int r15 = java.lang.Float.floatToRawIntBits(r8)
            long r10 = (long) r15
            long r1 = r1 << r3
            long r10 = r10 & r6
            long r1 = r1 | r10
            long r1 = r0.p(r1)
            int r15 = java.lang.Float.floatToRawIntBits(r9)
            long r10 = (long) r15
            int r15 = java.lang.Float.floatToRawIntBits(r8)
            long r12 = (long) r15
            long r10 = r10 << r3
            long r12 = r12 & r6
            long r10 = r10 | r12
            long r10 = r0.p(r10)
            int r15 = java.lang.Float.floatToRawIntBits(r9)
            long r8 = (long) r15
            int r15 = java.lang.Float.floatToRawIntBits(r14)
            long r12 = (long) r15
            long r8 = r8 << r3
            long r12 = r12 & r6
            long r8 = r8 | r12
            long r8 = r0.p(r8)
            int r15 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r15
            int r14 = java.lang.Float.floatToRawIntBits(r14)
            long r14 = (long) r14
            long r4 = r4 << r3
            long r14 = r14 & r6
            long r14 = r14 | r4
            long r14 = r0.p(r14)
            long r4 = r1 >> r3
            int r0 = (int) r4
            float r0 = java.lang.Float.intBitsToFloat(r0)
            long r4 = r10 >> r3
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            long r12 = r14 >> r3
            int r5 = (int) r12
            float r5 = java.lang.Float.intBitsToFloat(r5)
            long r12 = r8 >> r3
            int r3 = (int) r12
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r12 = java.lang.Math.min(r5, r3)
            float r12 = java.lang.Math.min(r4, r12)
            float r12 = java.lang.Math.min(r0, r12)
            float r3 = java.lang.Math.max(r5, r3)
            float r3 = java.lang.Math.max(r4, r3)
            float r0 = java.lang.Math.max(r0, r3)
            long r1 = r1 & r6
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r2 = r10 & r6
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r14 = r14 & r6
            int r14 = (int) r14
            float r14 = java.lang.Float.intBitsToFloat(r14)
            long r3 = r8 & r6
            int r15 = (int) r3
            float r15 = java.lang.Float.intBitsToFloat(r15)
            float r3 = java.lang.Math.min(r14, r15)
            float r3 = java.lang.Math.min(r2, r3)
            float r3 = java.lang.Math.min(r1, r3)
            float r14 = java.lang.Math.max(r14, r15)
            float r14 = java.lang.Math.max(r2, r14)
            float r14 = java.lang.Math.max(r1, r14)
            U0.d r15 = new U0.d
            r15.<init>(r12, r3, r0, r14)
            return r15
    }

    public static void h(int r5) {
            r0 = 2
            if (r0 > r5) goto L8
            r1 = 37
            if (r5 >= r1) goto L8
            return
        L8:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "radix "
            java.lang.String r3 = " was not in valid range "
            java.lang.StringBuilder r5 = J3.C1334e.c(r5, r2, r3)
            ui.f r2 = new ui.f
            r3 = 1
            r4 = 36
            r2.<init>(r0, r4, r3)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            r1.<init>(r5)
            throw r1
    }

    public static final long i(long r2) {
            r0 = 1
            long r2 = r2 << r0
            r0 = 1
            long r2 = r2 + r0
            int r0 = Hj.a.f6551d
            int r0 = Hj.b.f6553a
            return r2
    }

    public static final long j(long r6) {
            r0 = -4611686018426(0xfffffbce4217d286, double:NaN)
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 > 0) goto L1c
            r0 = 4611686018427(0x431bde82d7b, double:2.278475631111E-311)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 >= 0) goto L1c
            r0 = 1000000(0xf4240, float:1.401298E-39)
            long r0 = (long) r0
            long r6 = r6 * r0
            long r6 = k(r6)
            return r6
        L1c:
            r2 = -4611686018427387903(0xc000000000000001, double:-2.0000000000000004)
            r4 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            r0 = r6
            long r6 = p425ui.j.j(r0, r2, r4)
            long r6 = i(r6)
            return r6
    }

    public static final long k(long r1) {
            r0 = 1
            long r1 = r1 << r0
            int r0 = Hj.a.f6551d
            int r0 = Hj.b.f6553a
            return r1
    }

    public static final boolean l(char r2, char r3, boolean r4) {
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            r1 = 0
            if (r4 != 0) goto L8
            return r1
        L8:
            char r2 = java.lang.Character.toUpperCase(r2)
            char r3 = java.lang.Character.toUpperCase(r3)
            if (r2 == r3) goto L1e
            char r2 = java.lang.Character.toLowerCase(r2)
            char r3 = java.lang.Character.toLowerCase(r3)
            if (r2 != r3) goto L1d
            goto L1e
        L1d:
            return r1
        L1e:
            return r0
    }

    public static final p252m1.A m(p252m1.A r2) {
            m1.A r0 = r2.E()
        L4:
            r1 = r0
            r0 = r2
            r2 = r1
            if (r2 == 0) goto Le
            m1.A r0 = r2.E()
            goto L4
        Le:
            boolean r2 = r0 instanceof p291o1.AbstractC5558d0
            if (r2 == 0) goto L16
            r2 = r0
            o1.d0 r2 = (p291o1.AbstractC5558d0) r2
            goto L17
        L16:
            r2 = 0
        L17:
            if (r2 != 0) goto L1a
            return r0
        L1a:
            o1.d0 r0 = r2.f66712V
        L1c:
            r1 = r0
            r0 = r2
            r2 = r1
            if (r2 == 0) goto L24
            o1.d0 r0 = r2.f66712V
            goto L1c
        L24:
            return r0
    }

    public static final java.lang.String n(p252m1.Z r1) {
            java.lang.Object r0 = p252m1.D.a(r1)
            if (r0 != 0) goto La
            java.lang.String r0 = Ei.k0.h(r1)
        La:
            if (r0 == 0) goto L14
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L13
            goto L14
        L13:
            return r1
        L14:
            java.lang.String r1 = "null"
            return r1
    }

    public static int o(java.lang.String r24) {
            r2 = 19
            r3 = 18
            r4 = 17
            r5 = 16
            r6 = 15
            r7 = 14
            r8 = 13
            r9 = 12
            r10 = 11
            r11 = 10
            r12 = 9
            r13 = 8
            r14 = 7
            r15 = 6
            r16 = 5
            r17 = 4
            r18 = 3
            r19 = 1
            r20 = 0
            r21 = -1
            if (r24 != 0) goto L29
            return r21
        L29:
            r22 = 21
            java.lang.String r0 = p509z3.A.n(r24)
            r0.getClass()
            int r23 = r0.hashCode()
            switch(r23) {
                case -2123537834: goto L214;
                case -1662384011: goto L206;
                case -1662384007: goto L1f9;
                case -1662095187: goto L1eb;
                case -1606874997: goto L1dd;
                case -1487656890: goto L1cf;
                case -1487464693: goto L1c2;
                case -1487464690: goto L1b3;
                case -1487394660: goto L1a4;
                case -1487018032: goto L195;
                case -1248337486: goto L186;
                case -1079884372: goto L177;
                case -1004728940: goto L168;
                case -879272239: goto L159;
                case -879258763: goto L14a;
                case -387023398: goto L13b;
                case -43467528: goto L12c;
                case 13915911: goto L11d;
                case 187078296: goto L10e;
                case 187078297: goto Lff;
                case 187078669: goto Lef;
                case 187090232: goto Ldf;
                case 187091926: goto Lcf;
                case 187099443: goto Lbf;
                case 1331848029: goto Laf;
                case 1503095341: goto L9f;
                case 1504578661: goto L8f;
                case 1504619009: goto L7f;
                case 1504824762: goto L6f;
                case 1504831518: goto L5f;
                case 1505118770: goto L4f;
                case 2039520277: goto L3f;
                default: goto L39;
            }
        L39:
            r0 = r21
            r23 = 20
            goto L223
        L3f:
            r23 = 20
            java.lang.String r1 = "video/x-matroska"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4b
            goto L21e
        L4b:
            r0 = 31
            goto L223
        L4f:
            r23 = 20
            java.lang.String r1 = "audio/webm"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5b
            goto L21e
        L5b:
            r0 = 30
            goto L223
        L5f:
            r23 = 20
            java.lang.String r1 = "audio/mpeg"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6b
            goto L21e
        L6b:
            r0 = 29
            goto L223
        L6f:
            r23 = 20
            java.lang.String r1 = "audio/midi"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L7b
            goto L21e
        L7b:
            r0 = 28
            goto L223
        L7f:
            r23 = 20
            java.lang.String r1 = "audio/flac"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L8b
            goto L21e
        L8b:
            r0 = 27
            goto L223
        L8f:
            r23 = 20
            java.lang.String r1 = "audio/eac3"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L9b
            goto L21e
        L9b:
            r0 = 26
            goto L223
        L9f:
            r23 = 20
            java.lang.String r1 = "audio/3gpp"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lab
            goto L21e
        Lab:
            r0 = 25
            goto L223
        Laf:
            r23 = 20
            java.lang.String r1 = "video/mp4"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lbb
            goto L21e
        Lbb:
            r0 = 24
            goto L223
        Lbf:
            r23 = 20
            java.lang.String r1 = "audio/wav"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lcb
            goto L21e
        Lcb:
            r0 = 23
            goto L223
        Lcf:
            r23 = 20
            java.lang.String r1 = "audio/ogg"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Ldb
            goto L21e
        Ldb:
            r0 = 22
            goto L223
        Ldf:
            r23 = 20
            java.lang.String r1 = "audio/mp4"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Leb
            goto L21e
        Leb:
            r0 = r22
            goto L223
        Lef:
            r23 = 20
            java.lang.String r1 = "audio/amr"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lfb
            goto L21e
        Lfb:
            r0 = r23
            goto L223
        Lff:
            r23 = 20
            java.lang.String r1 = "audio/ac4"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L10b
            goto L21e
        L10b:
            r0 = r2
            goto L223
        L10e:
            r23 = 20
            java.lang.String r1 = "audio/ac3"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L11a
            goto L21e
        L11a:
            r0 = r3
            goto L223
        L11d:
            r23 = 20
            java.lang.String r1 = "video/x-flv"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L129
            goto L21e
        L129:
            r0 = r4
            goto L223
        L12c:
            r23 = 20
            java.lang.String r1 = "application/webm"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L138
            goto L21e
        L138:
            r0 = r5
            goto L223
        L13b:
            r23 = 20
            java.lang.String r1 = "audio/x-matroska"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L147
            goto L21e
        L147:
            r0 = r6
            goto L223
        L14a:
            r23 = 20
            java.lang.String r1 = "image/png"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L156
            goto L21e
        L156:
            r0 = r7
            goto L223
        L159:
            r23 = 20
            java.lang.String r1 = "image/bmp"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L165
            goto L21e
        L165:
            r0 = r8
            goto L223
        L168:
            r23 = 20
            java.lang.String r1 = "text/vtt"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L174
            goto L21e
        L174:
            r0 = r9
            goto L223
        L177:
            r23 = 20
            java.lang.String r1 = "video/x-msvideo"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L183
            goto L21e
        L183:
            r0 = r10
            goto L223
        L186:
            r23 = 20
            java.lang.String r1 = "application/mp4"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L192
            goto L21e
        L192:
            r0 = r11
            goto L223
        L195:
            r23 = 20
            java.lang.String r1 = "image/webp"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1a1
            goto L21e
        L1a1:
            r0 = r12
            goto L223
        L1a4:
            r23 = 20
            java.lang.String r1 = "image/jpeg"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1b0
            goto L21e
        L1b0:
            r0 = r13
            goto L223
        L1b3:
            r23 = 20
            java.lang.String r1 = "image/heif"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1bf
            goto L21e
        L1bf:
            r0 = r14
            goto L223
        L1c2:
            r23 = 20
            java.lang.String r1 = "image/heic"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1cd
            goto L21e
        L1cd:
            r0 = r15
            goto L223
        L1cf:
            r23 = 20
            java.lang.String r1 = "image/avif"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1da
            goto L21e
        L1da:
            r0 = r16
            goto L223
        L1dd:
            r23 = 20
            java.lang.String r1 = "audio/amr-wb"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1e8
            goto L21e
        L1e8:
            r0 = r17
            goto L223
        L1eb:
            r23 = 20
            java.lang.String r1 = "video/webm"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1f6
            goto L21e
        L1f6:
            r0 = r18
            goto L223
        L1f9:
            r23 = 20
            java.lang.String r1 = "video/mp2t"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L204
            goto L21e
        L204:
            r0 = 2
            goto L223
        L206:
            r23 = 20
            java.lang.String r1 = "video/mp2p"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L211
            goto L21e
        L211:
            r0 = r19
            goto L223
        L214:
            r23 = 20
            java.lang.String r1 = "audio/eac3-joc"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L221
        L21e:
            r0 = r21
            goto L223
        L221:
            r0 = r20
        L223:
            switch(r0) {
                case 0: goto L23b;
                case 1: goto L23a;
                case 2: goto L239;
                case 3: goto L238;
                case 4: goto L237;
                case 5: goto L236;
                case 6: goto L235;
                case 7: goto L235;
                case 8: goto L234;
                case 9: goto L233;
                case 10: goto L232;
                case 11: goto L231;
                case 12: goto L230;
                case 13: goto L22f;
                case 14: goto L22e;
                case 15: goto L238;
                case 16: goto L238;
                case 17: goto L22d;
                case 18: goto L23b;
                case 19: goto L22c;
                case 20: goto L237;
                case 21: goto L232;
                case 22: goto L22b;
                case 23: goto L22a;
                case 24: goto L232;
                case 25: goto L237;
                case 26: goto L23b;
                case 27: goto L229;
                case 28: goto L228;
                case 29: goto L227;
                case 30: goto L238;
                case 31: goto L238;
                default: goto L226;
            }
        L226:
            return r21
        L227:
            return r14
        L228:
            return r6
        L229:
            return r17
        L22a:
            return r9
        L22b:
            return r12
        L22c:
            return r19
        L22d:
            return r16
        L22e:
            return r4
        L22f:
            return r2
        L230:
            return r8
        L231:
            return r5
        L232:
            return r13
        L233:
            return r3
        L234:
            return r7
        L235:
            return r23
        L236:
            return r22
        L237:
            return r18
        L238:
            return r15
        L239:
            return r10
        L23a:
            return r11
        L23b:
            return r20
    }

    public static int p(android.net.Uri r6) {
            java.lang.String r6 = r6.getLastPathSegment()
            r0 = -1
            if (r6 != 0) goto L8
            return r0
        L8:
            java.lang.String r1 = ".ac3"
            boolean r1 = r6.endsWith(r1)
            if (r1 != 0) goto L1b1
            java.lang.String r1 = ".ec3"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L1a
            goto L1b1
        L1a:
            java.lang.String r1 = ".ac4"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L24
            r6 = 1
            return r6
        L24:
            java.lang.String r1 = ".adts"
            boolean r1 = r6.endsWith(r1)
            if (r1 != 0) goto L1af
            java.lang.String r1 = ".aac"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L36
            goto L1af
        L36:
            java.lang.String r1 = ".amr"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L40
            r6 = 3
            return r6
        L40:
            java.lang.String r1 = ".flac"
            boolean r1 = r6.endsWith(r1)
            r2 = 4
            if (r1 == 0) goto L4a
            return r2
        L4a:
            java.lang.String r1 = ".flv"
            boolean r1 = r6.endsWith(r1)
            r3 = 5
            if (r1 == 0) goto L54
            return r3
        L54:
            java.lang.String r1 = ".mid"
            boolean r1 = r6.endsWith(r1)
            if (r1 != 0) goto L1ac
            java.lang.String r1 = ".midi"
            boolean r1 = r6.endsWith(r1)
            if (r1 != 0) goto L1ac
            java.lang.String r1 = ".smf"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L6e
            goto L1ac
        L6e:
            int r1 = r6.length()
            int r1 = r1 - r2
            java.lang.String r4 = ".mk"
            boolean r1 = r6.startsWith(r4, r1)
            if (r1 != 0) goto L1aa
            java.lang.String r1 = ".webm"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L85
            goto L1aa
        L85:
            java.lang.String r1 = ".mp3"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L8f
            r6 = 7
            return r6
        L8f:
            java.lang.String r1 = ".mp4"
            boolean r4 = r6.endsWith(r1)
            if (r4 != 0) goto L1a7
            int r4 = r6.length()
            int r4 = r4 - r2
            java.lang.String r5 = ".m4"
            boolean r4 = r6.startsWith(r5, r4)
            if (r4 != 0) goto L1a7
            int r4 = r6.length()
            int r4 = r4 - r3
            boolean r1 = r6.startsWith(r1, r4)
            if (r1 != 0) goto L1a7
            int r1 = r6.length()
            int r1 = r1 - r3
            java.lang.String r3 = ".cmf"
            boolean r1 = r6.startsWith(r3, r1)
            if (r1 == 0) goto Lbe
            goto L1a7
        Lbe:
            int r1 = r6.length()
            int r1 = r1 - r2
            java.lang.String r3 = ".og"
            boolean r1 = r6.startsWith(r3, r1)
            if (r1 != 0) goto L1a4
            java.lang.String r1 = ".opus"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto Ld5
            goto L1a4
        Ld5:
            java.lang.String r1 = ".ps"
            boolean r1 = r6.endsWith(r1)
            if (r1 != 0) goto L1a1
            java.lang.String r1 = ".mpeg"
            boolean r1 = r6.endsWith(r1)
            if (r1 != 0) goto L1a1
            java.lang.String r1 = ".mpg"
            boolean r1 = r6.endsWith(r1)
            if (r1 != 0) goto L1a1
            java.lang.String r1 = ".m2p"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto Lf7
            goto L1a1
        Lf7:
            java.lang.String r1 = ".ts"
            boolean r3 = r6.endsWith(r1)
            if (r3 != 0) goto L19e
            int r3 = r6.length()
            int r3 = r3 - r2
            boolean r1 = r6.startsWith(r1, r3)
            if (r1 == 0) goto L10c
            goto L19e
        L10c:
            java.lang.String r1 = ".wav"
            boolean r1 = r6.endsWith(r1)
            if (r1 != 0) goto L19b
            java.lang.String r1 = ".wave"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L11e
            goto L19b
        L11e:
            java.lang.String r1 = ".vtt"
            boolean r1 = r6.endsWith(r1)
            if (r1 != 0) goto L198
            java.lang.String r1 = ".webvtt"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L12f
            goto L198
        L12f:
            java.lang.String r1 = ".jpg"
            boolean r1 = r6.endsWith(r1)
            if (r1 != 0) goto L195
            java.lang.String r1 = ".jpeg"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L140
            goto L195
        L140:
            java.lang.String r1 = ".avi"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L14b
            r6 = 16
            return r6
        L14b:
            java.lang.String r1 = ".png"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L156
            r6 = 17
            return r6
        L156:
            java.lang.String r1 = ".webp"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L161
            r6 = 18
            return r6
        L161:
            java.lang.String r1 = ".bmp"
            boolean r1 = r6.endsWith(r1)
            if (r1 != 0) goto L192
            java.lang.String r1 = ".dib"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L172
            goto L192
        L172:
            java.lang.String r1 = ".heic"
            boolean r1 = r6.endsWith(r1)
            if (r1 != 0) goto L18f
            java.lang.String r1 = ".heif"
            boolean r1 = r6.endsWith(r1)
            if (r1 == 0) goto L183
            goto L18f
        L183:
            java.lang.String r1 = ".avif"
            boolean r6 = r6.endsWith(r1)
            if (r6 == 0) goto L18e
            r6 = 21
            return r6
        L18e:
            return r0
        L18f:
            r6 = 20
            return r6
        L192:
            r6 = 19
            return r6
        L195:
            r6 = 14
            return r6
        L198:
            r6 = 13
            return r6
        L19b:
            r6 = 12
            return r6
        L19e:
            r6 = 11
            return r6
        L1a1:
            r6 = 10
            return r6
        L1a4:
            r6 = 9
            return r6
        L1a7:
            r6 = 8
            return r6
        L1aa:
            r6 = 6
            return r6
        L1ac:
            r6 = 15
            return r6
        L1af:
            r6 = 2
            return r6
        L1b1:
            r6 = 0
            return r6
    }

    public static boolean q(char r1) {
            boolean r0 = java.lang.Character.isWhitespace(r1)
            if (r0 != 0) goto Lf
            boolean r1 = java.lang.Character.isSpaceChar(r1)
            if (r1 == 0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public static final void r(java.lang.String r4, java.lang.String r5) {
            java.lang.String r4 = "msg"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r4, r5)
            r5 = 3900(0xf3c, float:5.465E-42)
            E.a.c(r5, r5)
            int r5 = r4.length()
            int r0 = r5 / 3900
            int r1 = r5 % 3900
            r2 = 0
            if (r1 != 0) goto L20
            r1 = r2
            goto L21
        L20:
            r1 = 1
        L21:
            int r0 = r0 + r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
        L27:
            if (r2 < 0) goto L47
            if (r2 >= r5) goto L47
            int r0 = r2 + 3900
            if (r0 < 0) goto L34
            if (r0 <= r5) goto L32
            goto L34
        L32:
            r3 = r0
            goto L35
        L34:
            r3 = r5
        L35:
            java.lang.CharSequence r2 = r4.subSequence(r2, r3)
            java.lang.String r3 = "it"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r2 = r2.toString()
            r1.add(r2)
            r2 = r0
            goto L27
        L47:
            java.util.Iterator r4 = r1.iterator()
        L4b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L58
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            goto L4b
        L58:
            return
    }

    public static final long s(java.lang.String r10) {
            int r0 = r10.length()
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto L16
            java.lang.String r3 = "+-"
            char r4 = r10.charAt(r2)
            boolean r3 = Gj.A.G(r3, r4)
            if (r3 == 0) goto L16
            r3 = r1
            goto L17
        L16:
            r3 = r2
        L17:
            int r4 = r0 - r3
            r5 = 58
            r6 = 48
            r7 = 16
            if (r4 <= r7) goto L4d
            r4 = r3
        L22:
            if (r3 >= r0) goto L38
            char r8 = r10.charAt(r3)
            if (r8 != r6) goto L2f
            if (r4 != r3) goto L35
            int r4 = r4 + 1
            goto L35
        L2f:
            r9 = 49
            if (r9 > r8) goto L4d
            if (r8 >= r5) goto L4d
        L35:
            int r3 = r3 + 1
            goto L22
        L38:
            int r3 = r0 - r4
            if (r3 <= r7) goto L4d
            char r10 = r10.charAt(r2)
            r0 = 45
            if (r10 != r0) goto L47
            r0 = -9223372036854775808
            return r0
        L47:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            return r0
        L4d:
            java.lang.String r3 = "+"
            boolean r2 = Gj.w.E(r10, r3, r2)
            if (r2 == 0) goto L68
            if (r0 <= r1) goto L68
            char r0 = r10.charAt(r1)
            if (r6 > r0) goto L68
            if (r0 >= r5) goto L68
            java.lang.String r10 = Gj.B.m0(r1, r10)
            long r0 = java.lang.Long.parseLong(r10)
            return r0
        L68:
            long r0 = java.lang.Long.parseLong(r10)
            return r0
    }

    public static java.lang.String t(char r4) {
            java.lang.String r0 = java.lang.String.valueOf(r4)
            java.lang.String r1 = "null cannot be cast to non-null type java.lang.String"
            kotlin.jvm.internal.l.e(r0, r1)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r1)
            java.lang.String r2 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            int r2 = r0.length()
            r3 = 1
            if (r2 <= r3) goto L47
            r2 = 329(0x149, float:4.61E-43)
            if (r4 != r2) goto L20
            return r0
        L20:
            r4 = 0
            char r4 = r0.charAt(r4)
            java.lang.String r0 = r0.substring(r3)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r4)
            r1.append(r0)
            java.lang.String r4 = r1.toString()
            return r4
        L47:
            char r4 = java.lang.Character.toTitleCase(r4)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            return r4
    }

    public static final long u(int r2, Hj.c r3) {
            java.lang.String r0 = "unit"
            kotlin.jvm.internal.l.g(r3, r0)
            Hj.c r0 = Hj.c.SECONDS
            int r0 = r3.compareTo(r0)
            if (r0 > 0) goto L19
            long r0 = (long) r2
            Hj.c r2 = Hj.c.NANOSECONDS
            long r2 = Gj.f.h(r0, r3, r2)
            long r2 = k(r2)
            return r2
        L19:
            long r0 = (long) r2
            long r2 = v(r0, r3)
            return r2
    }

    public static final long v(long r7, Hj.c r9) {
            java.lang.String r0 = "unit"
            kotlin.jvm.internal.l.g(r9, r0)
            Hj.c r0 = Hj.c.NANOSECONDS
            r1 = 4611686018426999999(0x3ffffffffffa14bf, double:1.9999999999138678)
            long r1 = Gj.f.h(r1, r0, r9)
            long r3 = -r1
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 > 0) goto L22
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 > 0) goto L22
            long r7 = Gj.f.h(r7, r9, r0)
            long r7 = k(r7)
            return r7
        L22:
            Hj.c r0 = Hj.c.MILLISECONDS
            long r1 = Gj.f.g(r7, r9, r0)
            r3 = -4611686018427387903(0xc000000000000001, double:-2.0000000000000004)
            r5 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            long r7 = p425ui.j.j(r1, r3, r5)
            long r7 = i(r7)
            return r7
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f5515a
            switch(r2) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.X()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.U4 r2 = com.google.android.gms.internal.measurement.U4.f53616b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.X4 r2 = (com.google.android.gms.internal.measurement.X4) r2
            boolean r2 = r2.c()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
