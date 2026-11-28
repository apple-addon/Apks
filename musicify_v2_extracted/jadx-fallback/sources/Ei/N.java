package Ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements Jd.b, p245le.InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Ei.N f3418a = null;

    static {
            Ei.N r0 = new Ei.N
            r0.<init>()
            Ei.N.f3418a = r0
            return
    }

    public static final U0.e a(U0.d r13, long r14, long r16, long r18, long r20) {
            U0.e r0 = new U0.e
            float r3 = r13.f21747c
            float r4 = r13.f21748d
            float r1 = r13.f21745a
            float r2 = r13.f21746b
            r5 = r14
            r7 = r16
            r9 = r18
            r11 = r20
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r11)
            return r0
    }

    public static final U0.e b(float r17, float r18, float r19, float r20, long r21) {
            r0 = 32
            long r1 = r21 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r21 & r2
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r5 = (long) r1
            int r1 = java.lang.Float.floatToRawIntBits(r4)
            long r7 = (long) r1
            long r0 = r5 << r0
            long r2 = r2 & r7
            long r9 = r0 | r2
            U0.e r4 = new U0.e
            r11 = r9
            r13 = r9
            r15 = r9
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r4.<init>(r5, r6, r7, r8, r9, r11, r13, r15)
            return r4
    }

    public static final void c(Ei.J r1, p087dj.c r2, java.util.ArrayList r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1 instanceof Ei.O
            if (r0 == 0) goto L14
            Ei.O r1 = (Ei.O) r1
            r1.c(r2, r3)
            return
        L14:
            java.util.List r1 = r1.b(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            r3.addAll(r1)
            return
    }

    public static final Nj.C d(java.util.concurrent.Executor r1) {
            boolean r0 = r1 instanceof Nj.X
            if (r0 == 0) goto L8
            r0 = r1
            Nj.X r0 = (Nj.X) r0
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 == 0) goto L11
            Nj.C r0 = r0.f13593a
            if (r0 != 0) goto L10
            goto L11
        L10:
            return r0
        L11:
            Nj.j0 r0 = new Nj.j0
            r0.<init>(r1)
            return r0
    }

    public static final boolean e(Ei.J r1, p087dj.c r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1 instanceof Ei.O
            if (r0 == 0) goto L15
            Ei.O r1 = (Ei.O) r1
            boolean r1 = r1.a(r2)
            return r1
        L15:
            java.util.ArrayList r1 = g(r1, r2)
            boolean r1 = r1.isEmpty()
            return r1
    }

    public static final boolean f(U0.e r6) {
            long r0 = r6.f21753e
            r2 = 32
            long r2 = r0 >>> r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L24
            long r2 = r6.f21754f
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L24
            long r2 = r6.f21755g
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L24
            long r2 = r6.f21756h
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 != 0) goto L24
            r6 = 1
            return r6
        L24:
            r6 = 0
            return r6
    }

    public static final java.util.ArrayList g(Ei.J r1, p087dj.c r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            c(r1, r2, r0)
            return r0
    }

    public static final void h(android.view.View r1, p089e.C r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 2131364704(0x7f0a0b60, float:1.8349253E38)
            r1.setTag(r0, r2)
            return
    }

    public static final android.graphics.BlendMode i(int r1) {
            if (r1 != 0) goto L5
            android.graphics.BlendMode r1 = android.graphics.BlendMode.CLEAR
            return r1
        L5:
            r0 = 27
            if (r1 != r0) goto Lc
            android.graphics.BlendMode r1 = android.graphics.BlendMode.COLOR
            return r1
        Lc:
            r0 = 19
            if (r1 != r0) goto L13
            android.graphics.BlendMode r1 = android.graphics.BlendMode.COLOR_BURN
            return r1
        L13:
            r0 = 18
            if (r1 != r0) goto L1a
            android.graphics.BlendMode r1 = android.graphics.BlendMode.COLOR_DODGE
            return r1
        L1a:
            r0 = 16
            if (r1 != r0) goto L21
            android.graphics.BlendMode r1 = android.graphics.BlendMode.DARKEN
            return r1
        L21:
            r0 = 22
            if (r1 != r0) goto L28
            android.graphics.BlendMode r1 = android.graphics.BlendMode.DIFFERENCE
            return r1
        L28:
            r0 = 2
            if (r1 != r0) goto L2e
            android.graphics.BlendMode r1 = android.graphics.BlendMode.DST
            return r1
        L2e:
            r0 = 10
            if (r1 != r0) goto L35
            android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_ATOP
            return r1
        L35:
            r0 = 6
            if (r1 != r0) goto L3b
            android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_IN
            return r1
        L3b:
            r0 = 8
            if (r1 != r0) goto L42
            android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_OUT
            return r1
        L42:
            r0 = 4
            if (r1 != r0) goto L48
            android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_OVER
            return r1
        L48:
            r0 = 23
            if (r1 != r0) goto L4f
            android.graphics.BlendMode r1 = android.graphics.BlendMode.EXCLUSION
            return r1
        L4f:
            r0 = 20
            if (r1 != r0) goto L56
            android.graphics.BlendMode r1 = android.graphics.BlendMode.HARD_LIGHT
            return r1
        L56:
            r0 = 25
            if (r1 != r0) goto L5d
            android.graphics.BlendMode r1 = android.graphics.BlendMode.HUE
            return r1
        L5d:
            r0 = 17
            if (r1 != r0) goto L64
            android.graphics.BlendMode r1 = android.graphics.BlendMode.LIGHTEN
            return r1
        L64:
            r0 = 28
            if (r1 != r0) goto L6b
            android.graphics.BlendMode r1 = android.graphics.BlendMode.LUMINOSITY
            return r1
        L6b:
            r0 = 13
            if (r1 != r0) goto L72
            android.graphics.BlendMode r1 = android.graphics.BlendMode.MODULATE
            return r1
        L72:
            r0 = 24
            if (r1 != r0) goto L79
            android.graphics.BlendMode r1 = android.graphics.BlendMode.MULTIPLY
            return r1
        L79:
            r0 = 15
            if (r1 != r0) goto L80
            android.graphics.BlendMode r1 = android.graphics.BlendMode.OVERLAY
            return r1
        L80:
            r0 = 26
            if (r1 != r0) goto L87
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SATURATION
            return r1
        L87:
            r0 = 14
            if (r1 != r0) goto L8e
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SCREEN
            return r1
        L8e:
            r0 = 21
            if (r1 != r0) goto L95
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SOFT_LIGHT
            return r1
        L95:
            r0 = 1
            if (r1 != r0) goto L9b
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC
            return r1
        L9b:
            r0 = 9
            if (r1 != r0) goto La2
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_ATOP
            return r1
        La2:
            r0 = 5
            if (r1 != r0) goto La8
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_IN
            return r1
        La8:
            r0 = 7
            if (r1 != r0) goto Lae
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_OUT
            return r1
        Lae:
            r0 = 3
            if (r1 != r0) goto Lb4
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_OVER
            return r1
        Lb4:
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_IN
            return r1
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            Ve.l r3 = (Ve.l) r3
            ge.K r2 = (p146ge.K) r2
            ge.b r1 = p038be.Q.f35930H
            android.os.IInterface r1 = r2.z()
            ge.j r1 = (p146ge.C5001j) r1
            ke.c r2 = com.google.android.gms.internal.cast.C4498s2.a()
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.b(r0, r2)
            r2 = 19
            r1.M3(r0, r2)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r3.b(r1)
            return
    }

    @Override // Zh.a
    public java.lang.Object get() {
            r15 = this;
            B3.h r15 = new B3.h
            r15.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Ed.e r1 = Ed.e.DEFAULT
            java.util.Set r7 = java.util.Collections.EMPTY_SET
            java.lang.String r8 = "Null flags"
            if (r7 == 0) goto L8b
            Nd.c r2 = new Nd.c
            r3 = 30000(0x7530, double:1.4822E-319)
            r5 = 86400000(0x5265c00, double:4.2687272E-316)
            r2.<init>(r3, r5, r7)
            r0.put(r1, r2)
            Ed.e r1 = Ed.e.HIGHEST
            if (r7 == 0) goto L85
            Nd.c r2 = new Nd.c
            r3 = 1000(0x3e8, double:4.94E-321)
            r5 = 86400000(0x5265c00, double:4.2687272E-316)
            r2.<init>(r3, r5, r7)
            r0.put(r1, r2)
            Ed.e r1 = Ed.e.VERY_LOW
            if (r7 == 0) goto L7f
            Nd.e$b r2 = Nd.e.b.DEVICE_IDLE
            Nd.e$b[] r2 = new Nd.e.b[]{r2}
            java.util.HashSet r3 = new java.util.HashSet
            java.util.List r2 = java.util.Arrays.asList(r2)
            r3.<init>(r2)
            java.util.Set r14 = java.util.Collections.unmodifiableSet(r3)
            if (r14 == 0) goto L79
            Nd.c r9 = new Nd.c
            r10 = 86400000(0x5265c00, double:4.2687272E-316)
            r12 = 86400000(0x5265c00, double:4.2687272E-316)
            r9.<init>(r10, r12, r14)
            r0.put(r1, r9)
            java.util.Set r1 = r0.keySet()
            int r1 = r1.size()
            Ed.e[] r2 = Ed.e.values()
            int r2 = r2.length
            if (r1 < r2) goto L71
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            Nd.b r1 = new Nd.b
            r1.<init>(r15, r0)
            return r1
        L71:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "Not all priorities have been configured"
            r15.<init>(r0)
            throw r15
        L79:
            java.lang.NullPointerException r15 = new java.lang.NullPointerException
            r15.<init>(r8)
            throw r15
        L7f:
            java.lang.NullPointerException r15 = new java.lang.NullPointerException
            r15.<init>(r8)
            throw r15
        L85:
            java.lang.NullPointerException r15 = new java.lang.NullPointerException
            r15.<init>(r8)
            throw r15
        L8b:
            java.lang.NullPointerException r15 = new java.lang.NullPointerException
            r15.<init>(r8)
            throw r15
    }
}
