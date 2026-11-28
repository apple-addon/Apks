package T0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20697a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f20698b = null;

        static {
                O1.n[] r0 = O1.n.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                O1.n r2 = O1.n.Ltr     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                O1.n r3 = O1.n.Rtl     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                T0.L.a.f20697a = r0
                T0.H[] r0 = T0.H.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T0.H r3 = T0.H.Active     // Catch: java.lang.NoSuchFieldError -> L2a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2a
            L2a:
                T0.H r1 = T0.H.ActiveParent     // Catch: java.lang.NoSuchFieldError -> L32
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L32
            L32:
                T0.H r1 = T0.H.Captured     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                T0.H r1 = T0.H.Inactive     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                T0.L.a.f20698b = r0
                return
        }
    }

    public static final T0.J a(T0.J r1) {
            o1.q0 r1 = p291o1.C5571k.h(r1)
            T0.r r1 = r1.getFocusOwner()
            T0.J r1 = r1.f()
            if (r1 == 0) goto L13
            boolean r0 = r1.f14366H
            if (r0 == 0) goto L13
            return r1
        L13:
            r1 = 0
            return r1
    }

    public static final U0.d b(T0.J r3) {
            boolean r0 = r3.f14366H
            U0.d r1 = U0.d.f21744e
            if (r0 != 0) goto L7
            goto L1f
        L7:
            o1.d0 r0 = r3.f14374h
            if (r0 == 0) goto L1f
            m1.A r0 = Gj.C1149a.m(r0)
            boolean r2 = r0.b()
            if (r2 == 0) goto L16
            goto L17
        L16:
            r0 = 0
        L17:
            if (r0 != 0) goto L1a
            goto L1f
        L1a:
            U0.d r3 = r3.u2(r0)
            return r3
        L1f:
            return r1
    }

    public static final T0.J c(T0.J r9) {
            O0.i$c r0 = r9.f14367a
            boolean r0 = r0.f14366H
            r1 = 0
            if (r0 != 0) goto L9
            goto Lb2
        L9:
            if (r0 != 0) goto L10
            java.lang.String r0 = "visitChildren called on an unattached node"
            p234l1.a.b(r0)
        L10:
            B0.c r0 = new B0.c
            r2 = 16
            O0.i$c[] r3 = new O0.i.c[r2]
            r4 = 0
            r0.<init>(r4, r3)
            O0.i$c r9 = r9.f14367a
            O0.i$c r3 = r9.f14372f
            if (r3 != 0) goto L24
            p291o1.C5571k.a(r0, r9)
            goto L27
        L24:
            r0.e(r3)
        L27:
            int r9 = r0.f757c
            if (r9 == 0) goto Lb2
            int r9 = r9 + (-1)
            java.lang.Object r9 = r0.t(r9)
            O0.i$c r9 = (O0.i.c) r9
            int r3 = r9.f14370d
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L3d
            p291o1.C5571k.a(r0, r9)
            goto L27
        L3d:
            if (r9 == 0) goto L27
            int r3 = r9.f14369c
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto Laf
            r3 = r1
        L46:
            if (r9 == 0) goto L27
            boolean r5 = r9 instanceof T0.J
            r6 = 1
            if (r5 == 0) goto L74
            T0.J r9 = (T0.J) r9
            O0.i$c r5 = r9.f14367a
            boolean r5 = r5.f14366H
            if (r5 == 0) goto Laa
            T0.H r5 = r9.w2()
            int[] r7 = T0.L.a.f20698b
            int r5 = r5.ordinal()
            r5 = r7[r5]
            if (r5 == r6) goto L73
            r6 = 2
            if (r5 == r6) goto L73
            r6 = 3
            if (r5 == r6) goto L73
            r9 = 4
            if (r5 != r9) goto L6d
            goto Laa
        L6d:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        L73:
            return r9
        L74:
            int r5 = r9.f14369c
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto Laa
            boolean r5 = r9 instanceof p291o1.AbstractC5575m
            if (r5 == 0) goto Laa
            r5 = r9
            o1.m r5 = (p291o1.AbstractC5575m) r5
            O0.i$c r5 = r5.f66782M
            r7 = r4
        L84:
            if (r5 == 0) goto La7
            int r8 = r5.f14369c
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto La4
            int r7 = r7 + 1
            if (r7 != r6) goto L92
            r9 = r5
            goto La4
        L92:
            if (r3 != 0) goto L9b
            B0.c r3 = new B0.c
            O0.i$c[] r8 = new O0.i.c[r2]
            r3.<init>(r4, r8)
        L9b:
            if (r9 == 0) goto La1
            r3.e(r9)
            r9 = r1
        La1:
            r3.e(r5)
        La4:
            O0.i$c r5 = r5.f14372f
            goto L84
        La7:
            if (r7 != r6) goto Laa
            goto L46
        Laa:
            O0.i$c r9 = p291o1.C5571k.b(r3)
            goto L46
        Laf:
            O0.i$c r9 = r9.f14372f
            goto L3d
        Lb2:
            return r1
    }

    public static final boolean d(T0.J r2) {
            o1.d0 r0 = r2.f14374h
            if (r0 == 0) goto L1e
            o1.E r0 = r0.f66708M
            if (r0 == 0) goto L1e
            boolean r0 = r0.h()
            r1 = 1
            if (r0 != r1) goto L1e
            o1.d0 r2 = r2.f14374h
            if (r2 == 0) goto L1e
            o1.E r2 = r2.f66708M
            if (r2 == 0) goto L1e
            boolean r2 = r2.b()
            if (r2 != r1) goto L1e
            return r1
        L1e:
            r2 = 0
            return r2
    }
}
