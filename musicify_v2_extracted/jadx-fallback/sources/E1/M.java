package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M implements Re.Q, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3074a;

    public /* synthetic */ M(int r1) {
            r0 = this;
            r0.f3074a = r1
            r0.<init>()
            return
    }

    public static final long b(int r6) {
            long r0 = (long) r6
            r6 = 32
            long r0 = r0 << r6
            r6 = 0
            long r2 = (long) r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            int r6 = p133g1.a.f58460F
            return r0
    }

    public static final void c(O0.i r5, p506z0.InterfaceC6988n r6) {
            S.h1 r0 = S.C2068h1.f18779a
            long r1 = r6.m()
            int r1 = java.lang.Long.hashCode(r1)
            O0.i r5 = O0.h.c(r5, r6)
            z0.J0 r2 = r6.q()
            o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
            r3.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r4 = r6.k()
            if (r4 == 0) goto L50
            r6.G()
            boolean r4 = r6.g()
            if (r4 == 0) goto L2c
            r6.H(r3)
            goto L2f
        L2c:
            r6.r()
        L2f:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r3, r6)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r0, r6)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r0, r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r5, r0)
            r6.u()
            return
        L50:
            Nj.K.g()
            r5 = 0
            throw r5
    }

    public static final void d(F.C1094b r1, int r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int[] r0 = new int[r2]
            r1.f3584a = r0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1.f3585b = r2
            return
    }

    public static final boolean e(p506z0.InterfaceC6988n r1, int r2) {
            z0.J r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r1 = r1.y(r0)
            android.content.res.Resources r1 = (android.content.res.Resources) r1
            boolean r1 = r1.getBoolean(r2)
            return r1
    }

    public static final float f(p506z0.InterfaceC6988n r2, int r3) {
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r2.y(r0)
            O1.c r0 = (O1.c) r0
            z0.J r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r2 = r2.y(r1)
            android.content.res.Resources r2 = (android.content.res.Resources) r2
            float r2 = r2.getDimension(r3)
            float r3 = r0.getDensity()
            float r2 = r2 / r3
            return r2
    }

    public static final O4.C1812w g(androidx.fragment.app.ComponentCallbacksC2867o r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = r3
        L6:
            if (r0 == 0) goto L29
            boolean r1 = r0 instanceof androidx.navigation.fragment.NavHostFragment
            if (r1 == 0) goto L13
            androidx.navigation.fragment.NavHostFragment r0 = (androidx.navigation.fragment.NavHostFragment) r0
            O4.J r3 = r0.d1()
            return r3
        L13:
            androidx.fragment.app.G r1 = r0.getParentFragmentManager()
            androidx.fragment.app.o r1 = r1.f30903y
            boolean r2 = r1 instanceof androidx.navigation.fragment.NavHostFragment
            if (r2 == 0) goto L24
            androidx.navigation.fragment.NavHostFragment r1 = (androidx.navigation.fragment.NavHostFragment) r1
            O4.J r3 = r1.d1()
            return r3
        L24:
            androidx.fragment.app.o r0 = r0.getParentFragment()
            goto L6
        L29:
            android.view.View r0 = r3.getView()
            if (r0 == 0) goto L34
            O4.w r3 = O4.Q.a(r0)
            return r3
        L34:
            boolean r0 = r3 instanceof androidx.fragment.app.DialogFragment
            r1 = 0
            if (r0 == 0) goto L3d
            r0 = r3
            androidx.fragment.app.DialogFragment r0 = (androidx.fragment.app.DialogFragment) r0
            goto L3e
        L3d:
            r0 = r1
        L3e:
            if (r0 == 0) goto L50
            android.app.Dialog r0 = r0.getDialog()
            if (r0 == 0) goto L50
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L50
            android.view.View r1 = r0.getDecorView()
        L50:
            if (r1 == 0) goto L57
            O4.w r3 = O4.Q.a(r1)
            return r3
        L57:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " does not have a NavController set"
            java.lang.String r3 = A.b.d(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public static final p507z1.C7015c h(E1.L r3) {
            z1.c r0 = r3.f3071a
            r0.getClass()
            long r1 = r3.f3072b
            int r3 = p507z1.W.g(r1)
            int r1 = p507z1.W.f(r1)
            z1.c r3 = r0.d(r3, r1)
            return r3
    }

    public static final p507z1.C7015c i(E1.L r4, int r5) {
            z1.c r0 = r4.f3071a
            long r1 = r4.f3072b
            int r3 = p507z1.W.f(r1)
            int r1 = p507z1.W.f(r1)
            int r2 = r1 + r5
            r1 = r1 ^ r2
            r5 = r5 ^ r2
            r5 = r5 & r1
            z1.c r4 = r4.f3071a
            if (r5 >= 0) goto L1b
            java.lang.String r5 = r4.f86347b
            int r2 = r5.length()
        L1b:
            java.lang.String r4 = r4.f86347b
            int r4 = r4.length()
            int r4 = java.lang.Math.min(r2, r4)
            z1.c r4 = r0.d(r3, r4)
            return r4
    }

    public static final p507z1.C7015c j(E1.L r4, int r5) {
            z1.c r0 = r4.f3071a
            long r1 = r4.f3072b
            int r4 = p507z1.W.g(r1)
            int r3 = r4 - r5
            r5 = r5 ^ r4
            r4 = r4 ^ r3
            r4 = r4 & r5
            r5 = 0
            if (r4 >= 0) goto L11
            r3 = r5
        L11:
            int r4 = java.lang.Math.max(r5, r3)
            int r5 = p507z1.W.g(r1)
            z1.c r4 = r0.d(r4, r5)
            return r4
    }

    public static final int k(F.C1094b r4, java.lang.Object r5, int r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.f3586c
            if (r0 != 0) goto Lb
            r4 = -1
            return r4
        Lb:
            int[] r1 = r4.f3584a     // Catch: java.lang.IndexOutOfBoundsException -> L53
            int r2 = r4.f3586c     // Catch: java.lang.IndexOutOfBoundsException -> L53
            int r1 = G.a.a(r2, r6, r1)     // Catch: java.lang.IndexOutOfBoundsException -> L53
            if (r1 >= 0) goto L16
            goto L20
        L16:
            java.lang.Object[] r2 = r4.f3585b
            r2 = r2[r1]
            boolean r2 = kotlin.jvm.internal.l.c(r5, r2)
            if (r2 == 0) goto L21
        L20:
            return r1
        L21:
            int r2 = r1 + 1
        L23:
            if (r2 >= r0) goto L39
            int[] r3 = r4.f3584a
            r3 = r3[r2]
            if (r3 != r6) goto L39
            java.lang.Object[] r3 = r4.f3585b
            r3 = r3[r2]
            boolean r3 = kotlin.jvm.internal.l.c(r5, r3)
            if (r3 == 0) goto L36
            return r2
        L36:
            int r2 = r2 + 1
            goto L23
        L39:
            int r1 = r1 + (-1)
        L3b:
            if (r1 < 0) goto L51
            int[] r0 = r4.f3584a
            r0 = r0[r1]
            if (r0 != r6) goto L51
            java.lang.Object[] r0 = r4.f3585b
            r0 = r0[r1]
            boolean r0 = kotlin.jvm.internal.l.c(r5, r0)
            if (r0 == 0) goto L4e
            return r1
        L4e:
            int r1 = r1 + (-1)
            goto L3b
        L51:
            int r4 = ~r2
            return r4
        L53:
            java.util.ConcurrentModificationException r4 = new java.util.ConcurrentModificationException
            r4.<init>()
            throw r4
    }

    public static void l(java.lang.Object r4) {
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            boolean r1 = r0.isInstance(r4)
            if (r1 != 0) goto L31
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "object argument must be a map.Object of class ["
            r2.<init>(r3)
            if (r4 == 0) goto L1c
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            goto L1e
        L1c:
            java.lang.String r4 = "null"
        L1e:
            r2.append(r4)
            java.lang.String r4 = "] must be an instance of "
            r2.append(r4)
            r2.append(r0)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4)
            throw r1
        L31:
            return
    }

    public static void m(java.lang.String r0, boolean r1) {
            if (r1 == 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
    }

    public static void n(java.lang.Object r0, java.lang.String r1) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r1)
            throw r0
    }

    public static final long o(long r6, long r8) {
            r0 = 32
            long r1 = r6 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r2 = r8 >> r0
            int r2 = (int) r2
            float r2 = (float) r2
            float r1 = r1 + r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r2
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            long r7 = r8 & r2
            int r7 = (int) r7
            float r7 = (float) r7
            float r6 = r6 + r7
            int r7 = java.lang.Float.floatToRawIntBits(r1)
            long r7 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r4 = (long) r6
            long r6 = r7 << r0
            long r8 = r4 & r2
            long r6 = r6 | r8
            return r6
    }

    public static final void p(gk.z r1, java.lang.String r2, java.lang.Boolean r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            gk.B r3 = gk.m.a(r3)
            r1.b(r3, r2)
            return
    }

    public static final void q(gk.z r1, java.lang.String r2, java.lang.String r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            gk.B r3 = gk.m.c(r3)
            r1.b(r3, r2)
            return
    }

    public static final void r(android.util.SparseArray r4, android.util.SparseArray r5) {
            int r0 = r5.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L15
            int r2 = r5.keyAt(r1)
            java.lang.Object r3 = r5.valueAt(r1)
            r4.put(r2, r3)
            int r1 = r1 + 1
            goto L5
        L15:
            return
    }

    public static final long s(long r6) {
            r0 = 32
            long r1 = r6 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            int r1 = java.lang.Math.round(r1)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r2
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            int r6 = java.lang.Math.round(r6)
            long r4 = (long) r1
            long r0 = r4 << r0
            long r6 = (long) r6
            long r6 = r6 & r2
            long r6 = r6 | r0
            return r6
    }

    public static final double t(long r4) {
            r0 = 11
            long r0 = r4 >>> r0
            double r0 = (double) r0
            r2 = 2048(0x800, float:2.87E-42)
            double r2 = (double) r2
            double r0 = r0 * r2
            r2 = 2047(0x7ff, double:1.0114E-320)
            long r4 = r4 & r2
            double r4 = (double) r4
            double r0 = r0 + r4
            return r0
    }

    public static final java.lang.String u(int r8, long r9) {
            r0 = 0
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            java.lang.String r1 = "toString(...)"
            if (r0 < 0) goto L13
            Gj.C1149a.h(r8)
            java.lang.String r8 = java.lang.Long.toString(r9, r8)
            kotlin.jvm.internal.l.f(r8, r1)
            return r8
        L13:
            r0 = 1
            long r2 = r9 >>> r0
            long r4 = (long) r8
            long r2 = r2 / r4
            long r2 = r2 << r0
            long r6 = r2 * r4
            long r9 = r9 - r6
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 < 0) goto L24
            long r9 = r9 - r4
            r4 = 1
            long r2 = r2 + r4
        L24:
            Gj.C1149a.h(r8)
            java.lang.String r0 = java.lang.Long.toString(r2, r8)
            kotlin.jvm.internal.l.f(r0, r1)
            Gj.C1149a.h(r8)
            java.lang.String r8 = java.lang.Long.toString(r9, r8)
            kotlin.jvm.internal.l.f(r8, r1)
            java.lang.String r8 = r0.concat(r8)
            return r8
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f3074a
            switch(r2) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.P()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.S5 r2 = com.google.android.gms.internal.measurement.S5.f53598b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.V5 r2 = (com.google.android.gms.internal.measurement.V5) r2
            boolean r2 = r2.b()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    @Override // com.airbnb.epoxy.b0
    public /* bridge */ /* synthetic */ void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            c8.a r1 = (p054c8.a) r1
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
            return
    }
}
