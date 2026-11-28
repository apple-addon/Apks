package Bh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1446a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f1446a = r1
            r0.<init>()
            return
    }

    public static final void b(p251m0.q r3, boolean r4, H0.h r5, p506z0.InterfaceC6988n r6, int r7) {
            r0 = -579239002(0xffffffffdd7983a6, float:-1.1237123E18)
            z0.q r6 = r6.i(r0)
            r0 = r7 & 6
            if (r0 != 0) goto L16
            boolean r0 = r6.C(r3)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r7
            goto L17
        L16:
            r0 = r7
        L17:
            r1 = r7 & 48
            if (r1 != 0) goto L27
            boolean r1 = r6.c(r4)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
        L27:
            r1 = r7 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L37
            boolean r1 = r6.C(r5)
            if (r1 == 0) goto L34
            r1 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r1 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r1
        L37:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 == r2) goto L3f
            r1 = 1
            goto L40
        L3f:
            r1 = 0
        L40:
            r2 = r0 & 1
            boolean r1 = r6.s(r2, r1)
            if (r1 == 0) goto L4e
            r0 = r0 & 1022(0x3fe, float:1.432E-42)
            p024b0.Z.a(r3, r4, r5, r6, r0)
            goto L51
        L4e:
            r6.I()
        L51:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L5e
            b0.e0 r0 = new b0.e0
            r0.<init>(r3, r4, r5, r7)
            r6.f85921d = r0
        L5e:
            return
    }

    public static final void c(p311p0.p0 r3, H0.h r4, p506z0.InterfaceC6988n r5, int r6) {
            r0 = 2080741862(0x7c0599e6, float:2.7747877E36)
            z0.q r5 = r5.i(r0)
            r0 = r6 & 6
            if (r0 != 0) goto L16
            boolean r0 = r5.C(r3)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r6
            goto L17
        L16:
            r0 = r6
        L17:
            r1 = r6 & 48
            if (r1 != 0) goto L27
            boolean r1 = r5.C(r4)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
        L27:
            r1 = r0 & 19
            r2 = 18
            if (r1 == r2) goto L2f
            r1 = 1
            goto L30
        L2f:
            r1 = 0
        L30:
            r2 = r0 & 1
            boolean r1 = r5.s(r2, r1)
            if (r1 == 0) goto L3e
            r0 = r0 & 126(0x7e, float:1.77E-43)
            p024b0.Z.b(r3, r4, r5, r0)
            goto L41
        L3e:
            r5.I()
        L41:
            z0.S0 r5 = r5.a0()
            if (r5 == 0) goto L4f
            b0.f0 r0 = new b0.f0
            r1 = 0
            r0.<init>(r3, r4, r6, r1)
            r5.f85921d = r0
        L4f:
            return
    }

    public static final java.net.InetAddress d(int r17, int r18, java.lang.String r19) {
            r0 = r18
            r1 = r19
            r2 = 16
            byte[] r3 = new byte[r2]
            r4 = 0
            r5 = -1
            r6 = r17
            r7 = r4
            r8 = r5
            r9 = r8
        Lf:
            if (r6 >= r0) goto Lcb
            if (r7 != r2) goto L15
            goto Lcf
        L15:
            int r10 = r6 + 2
            r11 = 255(0xff, float:3.57E-43)
            if (r10 > r0) goto L31
            java.lang.String r12 = "::"
            boolean r12 = Gj.w.D(r1, r12, r6, r4)
            if (r12 == 0) goto L31
            if (r8 == r5) goto L27
            goto Lcf
        L27:
            int r7 = r7 + 2
            r8 = r7
            if (r10 != r0) goto L2e
            goto Lcb
        L2e:
            r9 = r10
            goto L9e
        L31:
            if (r7 == 0) goto L3d
            java.lang.String r10 = ":"
            boolean r10 = Gj.w.D(r1, r10, r6, r4)
            if (r10 == 0) goto L40
            int r6 = r6 + 1
        L3d:
            r9 = r6
            goto L9e
        L40:
            java.lang.String r10 = "."
            boolean r6 = Gj.w.D(r1, r10, r6, r4)
            if (r6 == 0) goto Lcf
            int r6 = r7 + (-2)
            r10 = r6
        L4b:
            if (r9 >= r0) goto L97
            if (r10 != r2) goto L51
            goto Lcf
        L51:
            if (r10 == r6) goto L5f
            char r12 = r1.charAt(r9)
            r13 = 46
            if (r12 == r13) goto L5d
            goto Lcf
        L5d:
            int r9 = r9 + 1
        L5f:
            r13 = r4
            r12 = r9
        L61:
            if (r12 >= r0) goto L8a
            char r14 = r1.charAt(r12)
            r15 = 48
            int r16 = kotlin.jvm.internal.l.h(r14, r15)
            if (r16 < 0) goto L8a
            r17 = r15
            r15 = 57
            int r15 = kotlin.jvm.internal.l.h(r14, r15)
            if (r15 <= 0) goto L7a
            goto L8a
        L7a:
            if (r13 != 0) goto L7f
            if (r9 == r12) goto L7f
            goto Lcf
        L7f:
            int r13 = r13 * 10
            int r13 = r13 + r14
            int r13 = r13 + (-48)
            if (r13 <= r11) goto L87
            goto Lcf
        L87:
            int r12 = r12 + 1
            goto L61
        L8a:
            int r9 = r12 - r9
            if (r9 != 0) goto L8f
            goto Lcf
        L8f:
            int r9 = r10 + 1
            byte r13 = (byte) r13
            r3[r10] = r13
            r10 = r9
            r9 = r12
            goto L4b
        L97:
            int r0 = r7 + 2
            if (r10 != r0) goto Lcf
            int r7 = r7 + 2
            goto Lcb
        L9e:
            r10 = r4
            r6 = r9
        La0:
            if (r6 >= r0) goto Lb2
            char r12 = r1.charAt(r6)
            int r12 = kk.b.r(r12)
            if (r12 == r5) goto Lb2
            int r10 = r10 << 4
            int r10 = r10 + r12
            int r6 = r6 + 1
            goto La0
        Lb2:
            int r12 = r6 - r9
            if (r12 == 0) goto Lcf
            r13 = 4
            if (r12 <= r13) goto Lba
            goto Lcf
        Lba:
            int r12 = r7 + 1
            int r13 = r10 >>> 8
            r11 = r11 & r13
            byte r11 = (byte) r11
            r3[r7] = r11
            int r7 = r7 + 2
            r10 = r10 & 255(0xff, float:3.57E-43)
            byte r10 = (byte) r10
            r3[r12] = r10
            goto Lf
        Lcb:
            if (r7 == r2) goto Ldd
            if (r8 != r5) goto Ld1
        Lcf:
            r0 = 0
            return r0
        Ld1:
            int r0 = r7 - r8
            int r1 = 16 - r0
            java.lang.System.arraycopy(r3, r8, r3, r1, r0)
            int r2 = r2 - r7
            int r2 = r2 + r8
            java.util.Arrays.fill(r3, r8, r2, r4)
        Ldd:
            java.net.InetAddress r0 = java.net.InetAddress.getByAddress(r3)
            return r0
    }

    public static final boolean e(android.os.Bundle r2) {
            r0 = 0
            if (r2 == 0) goto Ld
            java.lang.String r1 = "albumsShowReleaseYear"
            boolean r2 = r2.getBoolean(r1)
            r1 = 1
            if (r2 != r1) goto Ld
            return r1
        Ld:
            return r0
    }

    public static final void f(F.C1093a r8, p308oi.l r9) {
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r8, r0)
            F.a r0 = new F.a
            r1 = 999(0x3e7, float:1.4E-42)
            r0.<init>(r1)
            int r2 = r8.f3590c
            r3 = 0
            r4 = r3
            r5 = r4
        L11:
            if (r4 >= r2) goto L2c
            java.lang.Object r6 = r8.h(r4)
            java.lang.Object r7 = r8.l(r4)
            r0.put(r6, r7)
            int r4 = r4 + 1
            int r5 = r5 + 1
            if (r5 != r1) goto L11
            r9.invoke(r0)
            r0.clear()
            r5 = r3
            goto L11
        L2c:
            if (r5 <= 0) goto L31
            r9.invoke(r0)
        L31:
            return
    }

    public static final O0.i g(O0.i r2) {
            K.y0 r0 = new K.y0
            r1 = 2
            r0.<init>(r1)
            r1 = 0
            O0.i r2 = p447w1.v.b(r2, r1, r0)
            return r2
    }

    public static final long h(java.lang.String r4, long r5, long r7, long r9) {
            int r0 = Uj.z.f22965a
            java.lang.String r0 = java.lang.System.getProperty(r4)     // Catch: java.lang.SecurityException -> L7
            goto L8
        L7:
            r0 = 0
        L8:
            if (r0 != 0) goto Lb
            return r5
        Lb:
            java.lang.Long r5 = Gj.v.r(r0)
            r6 = 39
            java.lang.String r1 = "System property '"
            if (r5 == 0) goto L4d
            long r2 = r5.longValue()
            int r5 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r5 > 0) goto L22
            int r5 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r5 > 0) goto L22
            return r2
        L22:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = "' should be in range "
            r0.append(r4)
            r0.append(r7)
            java.lang.String r4 = ".."
            java.lang.String r7 = ", but is '"
            J3.B.c(r0, r4, r9, r7)
            r0.append(r2)
            r0.append(r6)
            java.lang.String r4 = r0.toString()
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L4d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r1)
            r7.append(r4)
            java.lang.String r4 = "' has unrecognized value '"
            r7.append(r4)
            r7.append(r0)
            r7.append(r6)
            java.lang.String r4 = r7.toString()
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public static int i(int r7, int r8, java.lang.String r9) {
            r8 = r8 & 8
            if (r8 == 0) goto L8
            r8 = 2147483647(0x7fffffff, float:NaN)
            goto Lb
        L8:
            r8 = 2097150(0x1ffffe, float:2.938733E-39)
        Lb:
            long r1 = (long) r7
            r7 = 1
            long r3 = (long) r7
            long r5 = (long) r8
            r0 = r9
            long r7 = h(r0, r1, r3, r5)
            int r7 = (int) r7
            return r7
    }

    public static void j(java.lang.Throwable r1) {
            boolean r0 = r1 instanceof java.lang.VirtualMachineError
            if (r0 != 0) goto L13
            boolean r0 = r1 instanceof java.lang.ThreadDeath
            if (r0 != 0) goto L10
            boolean r0 = r1 instanceof java.lang.LinkageError
            if (r0 != 0) goto Ld
            return
        Ld:
            java.lang.LinkageError r1 = (java.lang.LinkageError) r1
            throw r1
        L10:
            java.lang.ThreadDeath r1 = (java.lang.ThreadDeath) r1
            throw r1
        L13:
            java.lang.VirtualMachineError r1 = (java.lang.VirtualMachineError) r1
            throw r1
    }

    public static final java.lang.String k(java.lang.String r9) {
            r0 = 1
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r9, r1)
            java.lang.String r1 = ":"
            r2 = 0
            boolean r1 = Gj.A.F(r9, r1, r2)
            r3 = -1
            if (r1 == 0) goto Lac
            java.lang.String r1 = "["
            boolean r1 = Gj.w.E(r9, r1, r2)
            if (r1 == 0) goto L2a
            java.lang.String r1 = "]"
            boolean r1 = Gj.w.x(r9, r1, r2)
            if (r1 == 0) goto L2a
            int r1 = r9.length()
            int r1 = r1 - r0
            java.net.InetAddress r1 = d(r0, r1, r9)
            goto L32
        L2a:
            int r1 = r9.length()
            java.net.InetAddress r1 = d(r2, r1, r9)
        L32:
            if (r1 != 0) goto L36
            goto Lf5
        L36:
            byte[] r4 = r1.getAddress()
            int r5 = r4.length
            r6 = 4
            r7 = 16
            if (r5 != r7) goto L96
            r9 = r2
            r1 = r9
        L42:
            int r5 = r4.length
            if (r9 >= r5) goto L60
            r5 = r9
        L46:
            if (r5 >= r7) goto L55
            r8 = r4[r5]
            if (r8 != 0) goto L55
            int r8 = r5 + 1
            r8 = r4[r8]
            if (r8 != 0) goto L55
            int r5 = r5 + 2
            goto L46
        L55:
            int r8 = r5 - r9
            if (r8 <= r1) goto L5d
            if (r8 < r6) goto L5d
            r3 = r9
            r1 = r8
        L5d:
            int r9 = r5 + 2
            goto L42
        L60:
            wk.f r9 = new wk.f
            r9.<init>()
        L65:
            int r5 = r4.length
            if (r2 >= r5) goto L91
            r5 = 58
            if (r2 != r3) goto L76
            r9.o0(r5)
            int r2 = r2 + r1
            if (r2 != r7) goto L65
            r9.o0(r5)
            goto L65
        L76:
            if (r2 <= 0) goto L7b
            r9.o0(r5)
        L7b:
            r5 = r4[r2]
            byte[] r6 = kk.b.f62957a
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 8
            int r6 = r2 + 1
            r6 = r4[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r5 = r5 | r6
            long r5 = (long) r5
            r9.A0(r5)
            int r2 = r2 + 2
            goto L65
        L91:
            java.lang.String r9 = r9.z()
            return r9
        L96:
            int r0 = r4.length
            if (r0 != r6) goto L9e
            java.lang.String r9 = r1.getHostAddress()
            return r9
        L9e:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.String r1 = "Invalid IPv6 address: '"
            r2 = 39
            java.lang.String r9 = J3.J.c(r2, r1, r9)
            r0.<init>(r9)
            throw r0
        Lac:
            java.lang.String r9 = java.net.IDN.toASCII(r9)     // Catch: java.lang.IllegalArgumentException -> Lf5
            java.lang.String r1 = "toASCII(host)"
            kotlin.jvm.internal.l.f(r9, r1)     // Catch: java.lang.IllegalArgumentException -> Lf5
            java.util.Locale r1 = java.util.Locale.US     // Catch: java.lang.IllegalArgumentException -> Lf5
            java.lang.String r4 = "US"
            kotlin.jvm.internal.l.f(r1, r4)     // Catch: java.lang.IllegalArgumentException -> Lf5
            java.lang.String r9 = r9.toLowerCase(r1)     // Catch: java.lang.IllegalArgumentException -> Lf5
            java.lang.String r1 = "this as java.lang.String).toLowerCase(locale)"
            kotlin.jvm.internal.l.f(r9, r1)     // Catch: java.lang.IllegalArgumentException -> Lf5
            int r1 = r9.length()     // Catch: java.lang.IllegalArgumentException -> Lf5
            if (r1 != 0) goto Lcc
            goto Lf5
        Lcc:
            int r1 = r9.length()     // Catch: java.lang.IllegalArgumentException -> Lf5
            r4 = r2
        Ld1:
            if (r4 >= r1) goto Lf4
            char r5 = r9.charAt(r4)     // Catch: java.lang.IllegalArgumentException -> Lf5
            r6 = 31
            int r6 = kotlin.jvm.internal.l.h(r5, r6)     // Catch: java.lang.IllegalArgumentException -> Lf5
            if (r6 <= 0) goto Lf5
            r6 = 127(0x7f, float:1.78E-43)
            int r6 = kotlin.jvm.internal.l.h(r5, r6)     // Catch: java.lang.IllegalArgumentException -> Lf5
            if (r6 < 0) goto Le8
            goto Lf5
        Le8:
            java.lang.String r6 = " #%/:?@[\\]"
            r7 = 6
            int r5 = Gj.A.N(r6, r5, r2, r7)     // Catch: java.lang.IllegalArgumentException -> Lf5
            if (r5 == r3) goto Lf2
            goto Lf5
        Lf2:
            int r4 = r4 + r0
            goto Ld1
        Lf4:
            return r9
        Lf5:
            r9 = 0
            return r9
    }

    public static final int l(U.w r5) {
            java.util.List r0 = r5.h()
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 == 0) goto Lc
            return r2
        Lc:
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r3 = r2
        L14:
            if (r2 >= r1) goto L24
            java.lang.Object r4 = r0.get(r2)
            U.l r4 = (U.InterfaceC2412l) r4
            int r4 = r4.getSize()
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L14
        L24:
            int r0 = r0.size()
            int r3 = r3 / r0
            int r5 = r5.l()
            int r5 = r5 + r3
            return r5
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f1446a
            switch(r2) {
                case 3: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.Q()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            java.lang.String r2 = r2.u()
            return r2
    }
}
