package Rb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.List<java.lang.String> f16989a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p020ai.t f16990b = null;

    static {
            java.lang.String r0 = "logcat"
            java.lang.String r1 = "-d"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.util.List r0 = p042bi.o.t(r0)
            Rb.I.f16989a = r0
            F7.i r0 = new F7.i
            r1 = 1
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            Rb.I.f16990b = r0
            return
    }

    public static final boolean a(p506z0.InterfaceC6988n r1) {
            r0 = 1970345633(0x757116a1, float:3.0561585E32)
            r1.P(r0)
            r0 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r0 = E1.M.e(r1, r0)
            r1.J()
            return r0
    }

    public static final boolean b(android.content.Context r3) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            android.content.Context r3 = r3.getApplicationContext()
            android.content.ContentResolver r3 = r3.getContentResolver()
            java.lang.String r0 = "transition_animation_scale"
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = android.provider.Settings.Global.getFloat(r3, r0, r1)
            java.lang.String r2 = "window_animation_scale"
            float r3 = android.provider.Settings.Global.getFloat(r3, r2, r1)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L21
            goto L25
        L21:
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L27
        L25:
            r3 = 0
            return r3
        L27:
            r3 = 1
            return r3
    }

    public static void c(java.lang.String r10, int r11, java.lang.String r12, int r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, boolean r18, java.util.Map r19, N8.d r20, java.lang.String r21, java.lang.String r22, int r23) {
            r0 = r20
            r1 = r23
            r2 = r1 & 8
            r3 = 0
            if (r2 == 0) goto La
            r13 = r3
        La:
            r2 = r1 & 16
            r4 = 0
            if (r2 == 0) goto L11
            r2 = r4
            goto L12
        L11:
            r2 = r14
        L12:
            r5 = r1 & 32
            if (r5 == 0) goto L18
            r5 = r4
            goto L19
        L18:
            r5 = r15
        L19:
            r6 = r1 & 64
            if (r6 == 0) goto L1f
            r6 = r4
            goto L21
        L1f:
            r6 = r16
        L21:
            r7 = r1 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L27
            r7 = r4
            goto L29
        L27:
            r7 = r17
        L29:
            r8 = r1 & 256(0x100, float:3.59E-43)
            if (r8 == 0) goto L2e
            goto L30
        L2e:
            r3 = r18
        L30:
            r8 = r1 & 512(0x200, float:7.17E-43)
            if (r8 == 0) goto L36
            r8 = r4
            goto L38
        L36:
            r8 = r19
        L38:
            r9 = r1 & 2048(0x800, float:2.87E-42)
            if (r9 == 0) goto L3e
            r9 = r4
            goto L40
        L3e:
            r9 = r21
        L40:
            r1 = r1 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L45
            goto L47
        L45:
            r4 = r22
        L47:
            N8.c$b r1 = new N8.c$b
            r1.<init>()
            r1.f13233a = r10
            r1.f13236d = r11
            r1.f13234b = r12
            N8.c$c r10 = N8.c.Companion
            r10.getClass()
            java.lang.String r10 = N8.c.C0128c.a(r13)
            r1.f13235c = r10
            r1.f13241i = r2
            r1.f13240h = r5
            r1.f13245n = r7
            r1.l = r3
            long r10 = java.lang.System.currentTimeMillis()
            r1.b(r10)
            r1.f13242j = r9
            r1.f13243k = r4
            r1.f13246o = r8
            if (r0 == 0) goto L7b
            N8.c r10 = r1.a()
            r0.k(r10, r6)
        L7b:
            return
    }

    public static final boolean d(p506z0.InterfaceC6988n r5) {
            r0 = -53406782(0xfffffffffcd113c2, float:-8.684726E36)
            r5.P(r0)
            r0 = 876169936(0x34394ad0, float:1.7256684E-7)
            r5.P(r0)
            java.lang.Object r0 = r5.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L33
            boolean r0 = A.b.g()
            if (r0 == 0) goto L27
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L27
            r0 = 1
            goto L28
        L27:
            r0 = 0
        L28:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            z0.C0 r0 = C4.f.h(r0)
            r5.t(r0)
        L33:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r5.J()
            z0.O0<androidx.lifecycle.C> r2 = p333q3.c.f69365a
            java.lang.Object r2 = r5.y(r2)
            androidx.lifecycle.C r2 = (androidx.lifecycle.C) r2
            r3 = 876175577(0x343960d9, float:1.72647E-7)
            r5.P(r3)
            boolean r3 = r5.C(r2)
            java.lang.Object r4 = r5.A()
            if (r3 != 0) goto L52
            if (r4 != r1) goto L5b
        L52:
            Rb.D r4 = new Rb.D
            r1 = 0
            r4.<init>(r2, r0, r1)
            r5.t(r4)
        L5b:
            oi.p r4 = (p308oi.p) r4
            r5.J()
            p506z0.V.g(r2, r4, r5)
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r5.J()
            return r0
    }

    public static final boolean e(p506z0.InterfaceC6988n r9) {
            r0 = -1097088201(0xffffffffbe9bc337, float:-0.30422375)
            r9.P(r0)
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r9.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            r1 = 1509760862(0x59fd1f5e, float:8.905957E15)
            r9.P(r1)
            boolean r1 = r9.O(r0)
            java.lang.Object r2 = r9.A()
            if (r1 != 0) goto L22
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto Ld5
        L22:
            ai.t r1 = Rb.I.f16990b
            java.lang.Object r1 = r1.getValue()
            s2.b r1 = (p373s2.b) r1
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "devicePerformance"
            kotlin.jvm.internal.l.g(r1, r2)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 0
            r4 = 31
            if (r2 >= r4) goto L3d
            goto Lce
        L3d:
            java.lang.String r5 = "activity"
            java.lang.Object r0 = r0.getSystemService(r5)
            boolean r5 = r0 instanceof android.app.ActivityManager
            if (r5 == 0) goto L4a
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            goto L4b
        L4a:
            r0 = 0
        L4b:
            r5 = 1
            if (r0 == 0) goto L58
            boolean r6 = r0.isLowRamDevice()
            if (r6 != r5) goto L58
            Rb.o r0 = Rb.o.LOW
            goto Lc4
        L58:
            int r1 = r1.a()
            if (r1 == 0) goto L70
            r0 = 33
            if (r1 < r0) goto L65
            Rb.o r0 = Rb.o.HIGH
            goto L6c
        L65:
            if (r1 < r4) goto L6a
            Rb.o r0 = Rb.o.MID
            goto L6c
        L6a:
            Rb.o r0 = Rb.o.LOW
        L6c:
            java.util.Objects.toString(r0)
            goto Lc4
        L70:
            if (r0 != 0) goto L75
            Rb.o r0 = Rb.o.MID
            goto Lc4
        L75:
            android.app.ActivityManager$MemoryInfo r1 = new android.app.ActivityManager$MemoryInfo
            r1.<init>()
            r0.getMemoryInfo(r1)
            long r0 = r1.totalMem
            double r0 = (double) r0
            r6 = 4742290407621132288(0x41d0000000000000, double:1.073741824E9)
            double r0 = r0 / r6
            java.lang.Runtime r6 = java.lang.Runtime.getRuntime()
            int r6 = r6.availableProcessors()
            r7 = 4619004367821864960(0x401a000000000000, double:6.5)
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 < 0) goto La5
            r7 = 4
            if (r6 > r7) goto L95
            goto La5
        L95:
            r7 = 4621256167635550208(0x4022000000000000, double:9.0)
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 < 0) goto La2
            r7 = 6
            if (r6 > r7) goto L9f
            goto La2
        L9f:
            Rb.o r6 = Rb.o.HIGH
            goto La7
        La2:
            Rb.o r6 = Rb.o.MID
            goto La7
        La5:
            Rb.o r6 = Rb.o.LOW
        La7:
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r5)
            java.lang.String r1 = "%.2f"
            java.lang.String.format(r1, r0)
            if (r2 < r4) goto Lc0
            J3.C0.a()
            J3.D0.a()
        Lc0:
            java.util.Objects.toString(r6)
            r0 = r6
        Lc4:
            Rb.o r1 = Rb.o.LOW
            if (r0 != r1) goto Lc9
            r3 = r5
        Lc9:
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r0 = android.os.Build.MODEL
            r3 = r3 ^ r5
        Lce:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            r9.t(r2)
        Ld5:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            r9.J()
            r9.J()
            return r0
    }
}
