package com.apple.android.music.library3.librarypin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class o implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44724a;

    public /* synthetic */ o(int r1) {
            r0 = this;
            r0.f44724a = r1
            r0.<init>()
            return
    }

    public static V0.C2541g b(int r25, int r26, int r27) {
            W0.o r0 = W0.e.f24666e
            V0.C2542h.b(r27)
            int r1 = android.os.Build.VERSION.SDK_INT
            android.graphics.Bitmap$Config r5 = V0.C2542h.b(r27)
            boolean r2 = kotlin.jvm.internal.l.c(r0, r0)
            if (r2 == 0) goto L1a
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.SRGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
        L17:
            r7 = r0
            goto L188
        L1a:
            W0.o r2 = W0.e.f24677q
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L29
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.ACES
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        L29:
            W0.o r2 = W0.e.f24678r
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L38
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.ACESCG
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        L38:
            W0.o r2 = W0.e.f24675o
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L47
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.ADOBE_RGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        L47:
            W0.o r2 = W0.e.f24671j
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L56
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.BT2020
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        L56:
            W0.o r2 = W0.e.f24670i
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L65
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.BT709
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        L65:
            W0.k r2 = W0.e.f24680t
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L74
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.CIE_LAB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        L74:
            W0.r r2 = W0.e.f24679s
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L83
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.CIE_XYZ
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        L83:
            W0.o r2 = W0.e.f24672k
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L92
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.DCI_P3
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        L92:
            W0.o r2 = W0.e.l
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto La2
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.DISPLAY_P3
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        La2:
            W0.o r2 = W0.e.f24668g
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto Lb2
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.EXTENDED_SRGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        Lb2:
            W0.o r2 = W0.e.f24669h
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto Lc2
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.LINEAR_EXTENDED_SRGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        Lc2:
            W0.o r2 = W0.e.f24667f
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto Ld2
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.LINEAR_SRGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        Ld2:
            W0.o r2 = W0.e.f24673m
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto Le2
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.NTSC_1953
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        Le2:
            W0.o r2 = W0.e.f24676p
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto Lf2
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.PRO_PHOTO_RGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        Lf2:
            W0.o r2 = W0.e.f24674n
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L102
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.SMPTE_C
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        L102:
            r2 = 34
            r3 = 0
            if (r1 < r2) goto L12e
            W0.o r1 = W0.e.f24682v
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L118
            android.graphics.ColorSpace$Named r1 = V0.F.a()
            android.graphics.ColorSpace r1 = android.graphics.ColorSpace.get(r1)
            goto L12a
        L118:
            W0.o r1 = W0.e.w
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L129
            android.graphics.ColorSpace$Named r1 = V0.G.a()
            android.graphics.ColorSpace r1 = android.graphics.ColorSpace.get(r1)
            goto L12a
        L129:
            r1 = r3
        L12a:
            if (r1 == 0) goto L12e
        L12c:
            r7 = r1
            goto L188
        L12e:
            if (r0 == 0) goto L180
            W0.q r1 = r0.f24705d
            float[] r9 = r1.a()
            W0.p r1 = r0.f24708g
            if (r1 == 0) goto L157
            android.graphics.ColorSpace$Rgb$TransferParameters r10 = new android.graphics.ColorSpace$Rgb$TransferParameters
            double r2 = r1.f24724e
            double r6 = r1.f24725f
            double r11 = r1.f24721b
            double r13 = r1.f24722c
            r17 = r2
            double r2 = r1.f24723d
            r15 = r2
            double r2 = r1.f24726g
            r21 = r2
            double r1 = r1.f24720a
            r23 = r1
            r19 = r6
            r10.<init>(r11, r13, r15, r17, r19, r21, r23)
            r3 = r10
        L157:
            if (r3 == 0) goto L163
            android.graphics.ColorSpace$Rgb r1 = new android.graphics.ColorSpace$Rgb
            java.lang.String r2 = r0.f24659a
            float[] r0 = r0.f24709h
            r1.<init>(r2, r0, r9, r3)
            goto L12c
        L163:
            android.graphics.ColorSpace$Rgb r6 = new android.graphics.ColorSpace$Rgb
            java.lang.String r7 = r0.f24659a
            V0.D r10 = new V0.D
            W0.o$c r1 = r0.l
            r10.<init>(r1)
            V0.E r11 = new V0.E
            W0.o$b r1 = r0.f24715o
            r11.<init>(r1)
            float[] r8 = r0.f24709h
            float r12 = r0.f24706e
            float r13 = r0.f24707f
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            r7 = r6
            goto L188
        L180:
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.SRGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            goto L17
        L188:
            r2 = 0
            r6 = 1
            r3 = r25
            r4 = r26
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r2, r3, r4, r5, r6, r7)
            V0.g r1 = new V0.g
            r1.<init>(r0)
            return r1
    }

    public static final p158h6.f c(android.content.Context r4, p276n6.l r5, D1.v r6) {
            java.lang.Class<android.net.ConnectivityManager> r0 = android.net.ConnectivityManager.class
            java.lang.Object r0 = r4.getSystemService(r0)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            r1 = 0
            java.lang.String r2 = "NetworkObserver"
            if (r0 == 0) goto L30
            java.lang.String r3 = "android.permission.ACCESS_NETWORK_STATE"
            int r4 = p235l2.a.a(r4, r3)
            if (r4 != 0) goto L30
            h6.h r4 = new h6.h     // Catch: java.lang.Exception -> L1b
            r4.<init>(r0, r5)     // Catch: java.lang.Exception -> L1b
            return r4
        L1b:
            r4 = move-exception
            if (r6 == 0) goto L29
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r0 = "Failed to register network observer."
            r5.<init>(r0, r4)
            r4 = 6
            r6.h(r2, r4, r1, r5)
        L29:
            H1.n r4 = new H1.n
            r5 = 7
            r4.<init>(r5)
            return r4
        L30:
            if (r6 == 0) goto L38
            java.lang.String r4 = "Unable to register network observer."
            r5 = 5
            r6.h(r2, r5, r4, r1)
        L38:
            H1.n r4 = new H1.n
            r5 = 7
            r4.<init>(r5)
            return r4
    }

    public static final boolean d(int r2, android.view.KeyEvent r3) {
            long r0 = p133g1.c.i(r3)
            r3 = 32
            long r0 = r0 >> r3
            int r3 = (int) r0
            if (r3 != r2) goto Lc
            r2 = 1
            return r2
        Lc:
            r2 = 0
            return r2
    }

    public static int e(int r4, android.content.Context r5, java.lang.String r6) {
            r0 = 1
            if (r6 != 0) goto L4
            return r0
        L4:
            android.content.pm.PackageManager r5 = r5.getPackageManager()
            java.lang.String[] r4 = r5.getPackagesForUid(r4)
            if (r4 == 0) goto L24
            int r5 = r4.length
            if (r5 != 0) goto L12
            goto L24
        L12:
            int r5 = r4.length
            r1 = 0
            r2 = r1
        L15:
            if (r2 >= r5) goto L23
            r3 = r4[r2]
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L20
            return r1
        L20:
            int r2 = r2 + 1
            goto L15
        L23:
            return r0
        L24:
            r4 = 2
            return r4
    }

    public static p086di.a f(p308oi.l... r1) {
            int r0 = r1.length
            if (r0 <= 0) goto L9
            di.a r0 = new di.a
            r0.<init>(r1)
            return r0
        L9:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Failed requirement."
            r1.<init>(r0)
            throw r1
    }

    public static int g(java.lang.Comparable r0, java.lang.Comparable r1) {
            if (r0 != r1) goto L4
            r0 = 0
            return r0
        L4:
            if (r0 != 0) goto L8
            r0 = -1
            return r0
        L8:
            if (r1 != 0) goto Lc
            r0 = 1
            return r0
        Lc:
            int r0 = r0.compareTo(r1)
            return r0
    }

    public static void h(J4.InterfaceC1449q r0) {
            if (r0 == 0) goto L5
            r0.B()     // Catch: android.os.RemoteException -> L5
        L5:
            return
    }

    public static boolean i(Ei.InterfaceC1069b r2) {
            java.lang.String r0 = "callableMemberDescriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<dj.f> r0 = Ni.C1682h.f13517d
            dj.f r1 = r2.getName()
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L12
            goto L62
        L12:
            java.util.Set<dj.c> r0 = Ni.C1682h.f13516c
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            dj.c r1 = p232kj.d.c(r2)
            boolean r0 = p042bi.v.T(r0, r1)
            if (r0 == 0) goto L2b
            java.util.List r0 = r2.g()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2b
            goto L60
        L2b:
            boolean r0 = Bi.m.A(r2)
            if (r0 != 0) goto L32
            goto L62
        L32:
            java.util.Collection r2 = r2.k()
            java.lang.String r0 = "getOverriddenDescriptors(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r0 = r2
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L47
            goto L62
        L47:
            java.util.Iterator r2 = r2.iterator()
        L4b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L62
            java.lang.Object r0 = r2.next()
            Ei.b r0 = (Ei.InterfaceC1069b) r0
            kotlin.jvm.internal.l.d(r0)
            boolean r0 = i(r0)
            if (r0 == 0) goto L4b
        L60:
            r2 = 1
            return r2
        L62:
            r2 = 0
            return r2
    }

    public static final boolean j(p173i1.C5058o r7) {
            java.lang.Object r0 = r7.f59518a
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        Lb:
            r4 = 1
            if (r3 >= r1) goto L3c
            java.lang.Object r5 = r0.get(r3)
            i1.x r5 = (p173i1.x) r5
            int r5 = r5.f59539i
            r6 = 2
            if (r5 != r6) goto L1c
            int r3 = r3 + 1
            goto Lb
        L1c:
            android.view.MotionEvent r0 = r7.a()
            if (r0 == 0) goto L2b
            r1 = 8194(0x2002, float:1.1482E-41)
            boolean r0 = r0.isFromSource(r1)
            if (r0 != r4) goto L2b
            goto L3c
        L2b:
            android.view.MotionEvent r7 = r7.a()
            if (r7 == 0) goto L3b
            r0 = 1048584(0x100008, float:1.469379E-39)
            boolean r7 = r7.isFromSource(r0)
            if (r7 != r4) goto L3b
            goto L3c
        L3b:
            return r2
        L3c:
            return r4
    }

    public static java.lang.Comparable k(O1.f r1, java.lang.Comparable r2) {
            int r0 = r1.compareTo(r2)
            if (r0 > 0) goto L7
            return r1
        L7:
            return r2
    }

    public static final int l(si.c.a r2, p425ui.f r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r2 = r3.isEmpty()
            if (r2 != 0) goto L33
            r2 = 2147483647(0x7fffffff, float:NaN)
            int r0 = r3.f76976a
            int r3 = r3.f76977b
            if (r3 >= r2) goto L1d
            int r3 = r3 + 1
            si.a r2 = p387si.c.f75703b
            int r2 = r2.c(r0, r3)
            return r2
        L1d:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 <= r2) goto L2c
            int r0 = r0 + (-1)
            si.a r2 = p387si.c.f75703b
            int r2 = r2.c(r0, r3)
            int r2 = r2 + 1
            return r2
        L2c:
            si.a r2 = p387si.c.f75703b
            int r2 = r2.b()
            return r2
        L33:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot get random in empty range: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    public static final int m(int r3) {
            r0 = 306783378(0x12492492, float:6.3469493E-28)
            r0 = r0 & r3
            r1 = 613566756(0x24924924, float:6.344131E-17)
            r1 = r1 & r3
            r2 = -920350135(0xffffffffc9249249, float:-674084.56)
            r3 = r3 & r2
            int r2 = r1 >> 1
            r2 = r2 | r0
            r3 = r3 | r2
            int r0 = r0 << 1
            r0 = r0 & r1
            r3 = r3 | r0
            return r3
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            int r0 = r0.f44724a
            switch(r0) {
                case 3: goto L12;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r0 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.L4 r0 = (com.google.android.gms.internal.measurement.L4) r0
            java.lang.String r0 = r0.K()
            return r0
        L12:
            com.google.android.gms.internal.measurement.z5 r0 = com.google.android.gms.internal.measurement.C4739z5.f53934b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.C5 r0 = (com.google.android.gms.internal.measurement.C5) r0
            boolean r0 = r0.a()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
