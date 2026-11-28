package p274n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G3.f f65703c = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n4.g.a f65704b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        boolean evaluate(int r1, int r2, int r3, int r4, int r5);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f65705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f65706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f65707c;

        public b(int r1, boolean r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f65705a = r1
                r0.f65706b = r2
                r0.f65707c = r3
                return
        }
    }

    static {
            G3.f r0 = new G3.f
            r0.<init>()
            p274n4.g.f65703c = r0
            return
    }

    public g(n4.g.a r2) {
            r1 = this;
            r0 = 19
            r1.<init>(r0)
            r1.f65704b = r2
            return
    }

    public static java.lang.String A1(int r1, int r2, int r3, int r4, int r5) {
            r0 = 2
            if (r1 != r0) goto L1c
            java.util.Locale r1 = java.util.Locale.US
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r4}
            java.lang.String r3 = "%c%c%c"
            java.lang.String r1 = java.lang.String.format(r1, r3, r2)
            return r1
        L1c:
            java.util.Locale r1 = java.util.Locale.US
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r4, r5}
            java.lang.String r3 = "%c%c%c%c"
            java.lang.String r1 = java.lang.String.format(r1, r3, r2)
            return r1
    }

    public static int B1(byte[] r2, int r3, int r4) {
            int r0 = C1(r2, r3)
            if (r4 == 0) goto L25
            r1 = 3
            if (r4 != r1) goto La
            goto L25
        La:
            int r4 = r2.length
            int r4 = r4 + (-1)
            if (r0 >= r4) goto L23
            int r4 = r0 - r3
            int r4 = r4 % 2
            if (r4 != 0) goto L1c
            int r4 = r0 + 1
            r4 = r2[r4]
            if (r4 != 0) goto L1c
            return r0
        L1c:
            int r0 = r0 + 1
            int r0 = C1(r2, r0)
            goto La
        L23:
            int r2 = r2.length
            return r2
        L25:
            return r0
    }

    public static int C1(byte[] r1, int r2) {
        L0:
            int r0 = r1.length
            if (r2 >= r0) goto Lb
            r0 = r1[r2]
            if (r0 != 0) goto L8
            return r2
        L8:
            int r2 = r2 + 1
            goto L0
        Lb:
            int r1 = r1.length
            return r1
    }

    public static int D1(int r5, C3.K r6) {
            byte[] r0 = r6.f1638a
            int r6 = r6.f1639b
            r1 = r6
        L5:
            int r2 = r1 + 1
            int r3 = r6 + r5
            if (r2 >= r3) goto L25
            r3 = r0[r1]
            r4 = 255(0xff, float:3.57E-43)
            r3 = r3 & r4
            if (r3 != r4) goto L23
            r3 = r0[r2]
            if (r3 != 0) goto L23
            int r3 = r1 - r6
            int r1 = r1 + 2
            int r3 = r5 - r3
            int r3 = r3 + (-2)
            java.lang.System.arraycopy(r0, r1, r0, r2, r3)
            int r5 = r5 + (-1)
        L23:
            r1 = r2
            goto L5
        L25:
            return r5
    }

    public static boolean E1(C3.K r18, int r19, int r20, boolean r21) {
            r1 = r18
            r0 = r19
            int r2 = r1.f1639b
        L6:
            int r3 = r1.a()     // Catch: java.lang.Throwable -> L20
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lac
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L23
            int r7 = r1.m()     // Catch: java.lang.Throwable -> L20
            long r8 = r1.C()     // Catch: java.lang.Throwable -> L20
            int r10 = r1.H()     // Catch: java.lang.Throwable -> L20
            goto L2d
        L20:
            r0 = move-exception
            goto Lb0
        L23:
            int r7 = r1.D()     // Catch: java.lang.Throwable -> L20
            int r8 = r1.D()     // Catch: java.lang.Throwable -> L20
            long r8 = (long) r8
            r10 = r6
        L2d:
            r11 = 0
            if (r7 != 0) goto L3b
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3b
            if (r10 != 0) goto L3b
            r1.N(r2)
            return r4
        L3b:
            r7 = 4
            if (r0 != r7) goto L6c
            if (r21 != 0) goto L6c
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L4c
            r1.N(r2)
            return r6
        L4c:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6c:
            if (r0 != r7) goto L7c
            r3 = r10 & 64
            if (r3 == 0) goto L74
            r3 = r4
            goto L75
        L74:
            r3 = r6
        L75:
            r7 = r10 & 1
            if (r7 == 0) goto L7a
            goto L8c
        L7a:
            r4 = r6
            goto L8c
        L7c:
            if (r0 != r3) goto L8a
            r3 = r10 & 32
            if (r3 == 0) goto L84
            r3 = r4
            goto L85
        L84:
            r3 = r6
        L85:
            r7 = r10 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L7a
            goto L8c
        L8a:
            r3 = r6
            r4 = r3
        L8c:
            if (r4 == 0) goto L90
            int r3 = r3 + 4
        L90:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L99
            r1.N(r2)
            return r6
        L99:
            int r3 = r1.a()     // Catch: java.lang.Throwable -> L20
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La6
            r1.N(r2)
            return r6
        La6:
            int r3 = (int) r8
            r1.O(r3)     // Catch: java.lang.Throwable -> L20
            goto L6
        Lac:
            r1.N(r2)
            return r4
        Lb0:
            r1.N(r2)
            throw r0
    }

    public static p274n4.a i1(C3.K r7, int r8, int r9) {
            int r0 = r7.A()
            java.nio.charset.Charset r1 = z1(r0)
            int r8 = r8 + (-1)
            byte[] r2 = new byte[r8]
            r3 = 0
            r7.k(r2, r3, r8)
            java.lang.String r7 = "image/"
            r4 = 2
            if (r9 != r4) goto L39
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r7)
            java.lang.String r7 = new java.lang.String
            r5 = 3
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.ISO_8859_1
            r7.<init>(r2, r3, r5, r6)
            java.lang.String r7 = Fi.i.l(r7)
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            java.lang.String r9 = "image/jpg"
            boolean r9 = r9.equals(r7)
            if (r9 == 0) goto L37
            java.lang.String r7 = "image/jpeg"
        L37:
            r9 = r4
            goto L57
        L39:
            int r9 = C1(r2, r3)
            java.lang.String r5 = new java.lang.String
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.ISO_8859_1
            r5.<init>(r2, r3, r9, r6)
            java.lang.String r3 = Fi.i.l(r5)
            r5 = 47
            int r5 = r3.indexOf(r5)
            r6 = -1
            if (r5 != r6) goto L56
            java.lang.String r7 = r7.concat(r3)
            goto L57
        L56:
            r7 = r3
        L57:
            int r3 = r9 + 1
            r3 = r2[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r9 = r9 + r4
            int r4 = B1(r2, r9, r0)
            java.lang.String r5 = new java.lang.String
            int r6 = r4 - r9
            r5.<init>(r2, r9, r6, r1)
            int r9 = y1(r0)
            int r9 = r9 + r4
            if (r8 > r9) goto L73
            byte[] r8 = C3.d0.f1725f
            goto L77
        L73:
            byte[] r8 = java.util.Arrays.copyOfRange(r2, r9, r8)
        L77:
            n4.a r9 = new n4.a
            r9.<init>(r7, r5, r3, r8)
            return r9
    }

    public static p274n4.c j1(C3.K r14, int r15, int r16, boolean r17, int r18, n4.g.a r19) {
            int r0 = r14.f1639b
            byte[] r1 = r14.f1638a
            int r1 = C1(r1, r0)
            java.lang.String r3 = new java.lang.String
            byte[] r2 = r14.f1638a
            int r4 = r1 - r0
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.ISO_8859_1
            r3.<init>(r2, r0, r4, r5)
            int r1 = r1 + 1
            r14.N(r1)
            int r4 = r14.m()
            int r5 = r14.m()
            long r1 = r14.C()
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r8 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            r9 = -1
            if (r8 != 0) goto L30
            r1 = r9
        L30:
            long r11 = r14.C()
            int r6 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r6 != 0) goto L3a
            r8 = r9
            goto L3b
        L3a:
            r8 = r11
        L3b:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            int r0 = r0 + r15
        L41:
            int r7 = r14.f1639b
            if (r7 >= r0) goto L57
            r7 = r16
            r10 = r17
            r11 = r18
            r12 = r19
            n4.h r13 = m1(r7, r14, r10, r11, r12)
            if (r13 == 0) goto L41
            r6.add(r13)
            goto L41
        L57:
            r14 = 0
            n4.h[] r14 = new p274n4.h[r14]
            java.lang.Object[] r14 = r6.toArray(r14)
            r10 = r14
            n4.h[] r10 = (p274n4.h[]) r10
            r6 = r1
            n4.c r2 = new n4.c
            r2.<init>(r3, r4, r5, r6, r8, r10)
            return r2
    }

    public static p274n4.d k1(C3.K r16, int r17, int r18, boolean r19, int r20, n4.g.a r21) {
            r0 = r16
            int r1 = r0.f1639b
            byte[] r2 = r0.f1638a
            int r2 = C1(r2, r1)
            java.lang.String r3 = new java.lang.String
            byte[] r4 = r0.f1638a
            int r5 = r2 - r1
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.ISO_8859_1
            r3.<init>(r4, r1, r5, r6)
            r4 = 1
            int r2 = r2 + r4
            r0.N(r2)
            int r2 = r0.A()
            r5 = r2 & 2
            r6 = 0
            if (r5 == 0) goto L25
            r5 = r4
            goto L26
        L25:
            r5 = r6
        L26:
            r2 = r2 & r4
            if (r2 == 0) goto L2b
            r2 = r4
            goto L2c
        L2b:
            r2 = r6
        L2c:
            int r7 = r0.A()
            java.lang.String[] r8 = new java.lang.String[r7]
            r9 = r6
        L33:
            if (r9 >= r7) goto L51
            int r10 = r0.f1639b
            byte[] r11 = r0.f1638a
            int r11 = C1(r11, r10)
            java.lang.String r12 = new java.lang.String
            byte[] r13 = r0.f1638a
            int r14 = r11 - r10
            java.nio.charset.Charset r15 = java.nio.charset.StandardCharsets.ISO_8859_1
            r12.<init>(r13, r10, r14, r15)
            r8[r9] = r12
            int r11 = r11 + r4
            r0.N(r11)
            int r9 = r9 + 1
            goto L33
        L51:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r1 = r1 + r17
        L58:
            int r7 = r0.f1639b
            if (r7 >= r1) goto L6e
            r7 = r18
            r9 = r19
            r10 = r20
            r11 = r21
            n4.h r12 = m1(r7, r0, r9, r10, r11)
            if (r12 == 0) goto L58
            r4.add(r12)
            goto L58
        L6e:
            n4.h[] r0 = new p274n4.h[r6]
            java.lang.Object[] r0 = r4.toArray(r0)
            n4.h[] r0 = (p274n4.h[]) r0
            n4.d r1 = new n4.d
            r21 = r0
            r16 = r1
            r19 = r2
            r17 = r3
            r18 = r5
            r20 = r8
            r16.<init>(r17, r18, r19, r20, r21)
            r0 = r16
            return r0
    }

    public static p274n4.e l1(int r7, C3.K r8) {
            r0 = 4
            if (r7 >= r0) goto L5
            r7 = 0
            return r7
        L5:
            int r1 = r8.A()
            java.nio.charset.Charset r2 = z1(r1)
            r3 = 3
            byte[] r4 = new byte[r3]
            r5 = 0
            r8.k(r4, r5, r3)
            java.lang.String r6 = new java.lang.String
            r6.<init>(r4, r5, r3)
            int r7 = r7 - r0
            byte[] r0 = new byte[r7]
            r8.k(r0, r5, r7)
            int r7 = B1(r0, r5, r1)
            java.lang.String r8 = new java.lang.String
            r8.<init>(r0, r5, r7, r2)
            int r3 = y1(r1)
            int r3 = r3 + r7
            int r7 = B1(r0, r3, r1)
            java.lang.String r7 = r1(r0, r3, r7, r2)
            n4.e r0 = new n4.e
            r0.<init>(r6, r8, r7)
            return r0
    }

    public static p274n4.h m1(int r18, C3.K r19, boolean r20, int r21, n4.g.a r22) {
            r3 = r18
            r6 = r19
            int r2 = r6.A()
            int r1 = r6.A()
            int r4 = r6.A()
            r7 = 0
            r8 = 3
            if (r3 < r8) goto L1a
            int r0 = r6.A()
            r5 = r0
            goto L1b
        L1a:
            r5 = r7
        L1b:
            r9 = 4
            if (r3 != r9) goto L3d
            int r0 = r6.E()
            if (r20 != 0) goto L3b
            r10 = r0 & 255(0xff, float:3.57E-43)
            int r11 = r0 >> 8
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << 7
            r10 = r10 | r11
            int r11 = r0 >> 16
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << 14
            r10 = r10 | r11
            int r0 = r0 >> 24
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 21
            r0 = r0 | r10
        L3b:
            r10 = r0
            goto L49
        L3d:
            if (r3 != r8) goto L44
            int r0 = r6.E()
            goto L3b
        L44:
            int r0 = r6.D()
            goto L3b
        L49:
            if (r3 < r8) goto L51
            int r0 = r6.H()
            r11 = r0
            goto L52
        L51:
            r11 = r7
        L52:
            r12 = 0
            if (r2 != 0) goto L65
            if (r1 != 0) goto L65
            if (r4 != 0) goto L65
            if (r5 != 0) goto L65
            if (r10 != 0) goto L65
            if (r11 != 0) goto L65
            int r0 = r6.f1640c
            r6.N(r0)
            return r12
        L65:
            int r0 = r6.f1639b
            int r13 = r0 + r10
            int r0 = r6.f1640c
            if (r13 <= r0) goto L78
            java.lang.String r0 = "Frame size exceeds remaining tag data"
            C3.C1005x.g(r0)
            int r0 = r6.f1640c
            r6.N(r0)
            return r12
        L78:
            if (r22 == 0) goto L8f
            r0 = r3
            r3 = r1
            r1 = r0
            r0 = r22
            boolean r14 = r0.evaluate(r1, r2, r3, r4, r5)
            r15 = r3
            r3 = r1
            r1 = r15
            r15 = r2
            r2 = r4
            r4 = r5
            if (r14 != 0) goto L92
            r6.N(r13)
            return r12
        L8f:
            r15 = r2
            r2 = r4
            r4 = r5
        L92:
            r0 = 1
            if (r3 != r8) goto Laf
            r5 = r11 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto L9b
            r5 = r0
            goto L9c
        L9b:
            r5 = r7
        L9c:
            r8 = r11 & 64
            if (r8 == 0) goto La2
            r8 = r0
            goto La3
        La2:
            r8 = r7
        La3:
            r11 = r11 & 32
            if (r11 == 0) goto La9
            r11 = r0
            goto Laa
        La9:
            r11 = r7
        Laa:
            r16 = r7
            r14 = r11
            r11 = r5
            goto Le2
        Laf:
            if (r3 != r9) goto Ldc
            r5 = r11 & 64
            if (r5 == 0) goto Lb7
            r5 = r0
            goto Lb8
        Lb7:
            r5 = r7
        Lb8:
            r8 = r11 & 8
            if (r8 == 0) goto Lbe
            r8 = r0
            goto Lbf
        Lbe:
            r8 = r7
        Lbf:
            r14 = r11 & 4
            if (r14 == 0) goto Lc5
            r14 = r0
            goto Lc6
        Lc5:
            r14 = r7
        Lc6:
            r16 = r11 & 2
            if (r16 == 0) goto Lcd
            r16 = r0
            goto Lcf
        Lcd:
            r16 = r7
        Lcf:
            r11 = r11 & r0
            if (r11 == 0) goto Ld4
            r11 = r0
            goto Ld5
        Ld4:
            r11 = r7
        Ld5:
            r17 = r14
            r14 = r5
            r5 = r8
            r8 = r17
            goto Le2
        Ldc:
            r5 = r7
            r8 = r5
            r11 = r8
            r14 = r11
            r16 = r14
        Le2:
            if (r5 != 0) goto Le6
            if (r8 == 0) goto Leb
        Le6:
            r1 = r6
            r16 = r12
            goto L258
        Leb:
            if (r14 == 0) goto Lf2
            int r10 = r10 + (-1)
            r6.O(r0)
        Lf2:
            if (r11 == 0) goto Lf9
            int r10 = r10 + (-4)
            r6.O(r9)
        Lf9:
            if (r16 == 0) goto Lff
            int r10 = D1(r10, r6)
        Lff:
            r0 = 2
            r8 = 84
            r5 = 88
            if (r15 != r8) goto L12b
            if (r1 != r5) goto L12b
            if (r2 != r5) goto L12b
            if (r3 == r0) goto L10e
            if (r4 != r5) goto L12b
        L10e:
            n4.m r0 = v1(r10, r6)     // Catch: java.lang.Throwable -> L11c java.lang.Throwable -> L120
        L112:
            r9 = r10
            r10 = r2
            r2 = r9
            r9 = r1
            r11 = r4
            r1 = r6
            r16 = r12
            goto L228
        L11c:
            r0 = move-exception
            r1 = r6
            goto L22f
        L120:
            r0 = move-exception
            r9 = r10
            r10 = r2
            r2 = r9
            r9 = r1
            r11 = r4
            r1 = r6
            r16 = r12
            goto L233
        L12b:
            if (r15 != r8) goto L136
            java.lang.String r0 = A1(r3, r15, r1, r2, r4)     // Catch: java.lang.Throwable -> L11c java.lang.Throwable -> L120
            n4.m r0 = t1(r10, r6, r0)     // Catch: java.lang.Throwable -> L11c java.lang.Throwable -> L120
            goto L112
        L136:
            r9 = 87
            if (r15 != r9) goto L147
            if (r1 != r5) goto L147
            if (r2 != r5) goto L147
            if (r3 == r0) goto L142
            if (r4 != r5) goto L147
        L142:
            n4.n r0 = x1(r10, r6)     // Catch: java.lang.Throwable -> L11c java.lang.Throwable -> L120
            goto L112
        L147:
            if (r15 != r9) goto L152
            java.lang.String r0 = A1(r3, r15, r1, r2, r4)     // Catch: java.lang.Throwable -> L11c java.lang.Throwable -> L120
            n4.n r0 = w1(r10, r6, r0)     // Catch: java.lang.Throwable -> L11c java.lang.Throwable -> L120
            goto L112
        L152:
            r5 = 73
            r9 = 80
            if (r15 != r9) goto L167
            r11 = 82
            if (r1 != r11) goto L167
            if (r2 != r5) goto L167
            r11 = 86
            if (r4 != r11) goto L167
            n4.l r0 = q1(r10, r6)     // Catch: java.lang.Throwable -> L11c java.lang.Throwable -> L120
            goto L112
        L167:
            r11 = 71
            r14 = 79
            if (r15 != r11) goto L17e
            r11 = 69
            if (r1 != r11) goto L17e
            if (r2 != r14) goto L17e
            r11 = 66
            if (r4 == r11) goto L179
            if (r3 != r0) goto L17e
        L179:
            n4.f r0 = n1(r10, r6)     // Catch: java.lang.Throwable -> L11c java.lang.Throwable -> L120
            goto L112
        L17e:
            r11 = 65
            r16 = r12
            r12 = 67
            if (r3 != r0) goto L18d
            if (r15 != r9) goto L1aa
            if (r1 != r5) goto L1aa
            if (r2 != r12) goto L1aa
            goto L195
        L18d:
            if (r15 != r11) goto L1aa
            if (r1 != r9) goto L1aa
            if (r2 != r5) goto L1aa
            if (r4 != r12) goto L1aa
        L195:
            n4.a r0 = i1(r6, r10, r3)     // Catch: java.lang.Throwable -> L11c java.lang.Throwable -> L1a1
        L199:
            r9 = r10
            r10 = r2
            r2 = r9
            r9 = r1
            r11 = r4
            r1 = r6
            goto L228
        L1a1:
            r0 = move-exception
            r9 = r10
            r10 = r2
            r2 = r9
            r9 = r1
            r11 = r4
            r1 = r6
            goto L233
        L1aa:
            r5 = 77
            if (r15 != r12) goto L1bb
            if (r1 != r14) goto L1bb
            if (r2 != r5) goto L1bb
            if (r4 == r5) goto L1b6
            if (r3 != r0) goto L1bb
        L1b6:
            n4.e r0 = l1(r10, r6)     // Catch: java.lang.Throwable -> L11c java.lang.Throwable -> L1a1
            goto L199
        L1bb:
            if (r15 != r12) goto L1e5
            r0 = 72
            if (r1 != r0) goto L1e5
            if (r2 != r11) goto L1e5
            if (r4 != r9) goto L1e5
            r5 = r10
            r10 = r2
            r2 = r5
            r5 = r21
            r9 = r1
            r11 = r4
            r1 = r6
            r4 = r20
            r6 = r22
            n4.c r0 = j1(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L1da java.lang.Throwable -> L1df
            r3 = r18
            r1 = r19
            goto L228
        L1da:
            r0 = move-exception
            r1 = r19
            goto L22f
        L1df:
            r0 = move-exception
            r3 = r18
            r1 = r19
            goto L233
        L1e5:
            r0 = r10
            r10 = r2
            r2 = r0
            r9 = r1
            r11 = r4
            r0 = r5
            if (r15 != r12) goto L206
            if (r9 != r8) goto L206
            if (r10 != r14) goto L206
            if (r11 != r12) goto L206
            r3 = r18
            r1 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            n4.d r0 = k1(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L202 java.lang.Throwable -> L204
            goto L228
        L202:
            r0 = move-exception
            goto L22f
        L204:
            r0 = move-exception
            goto L233
        L206:
            r3 = r18
            r1 = r19
            if (r15 != r0) goto L219
            r0 = 76
            if (r9 != r0) goto L219
            if (r10 != r0) goto L219
            if (r11 != r8) goto L219
            n4.k r0 = o1(r2, r1)     // Catch: java.lang.Throwable -> L202 java.lang.Throwable -> L204
            goto L228
        L219:
            java.lang.String r0 = A1(r3, r15, r9, r10, r11)     // Catch: java.lang.Throwable -> L202 java.lang.Throwable -> L204
            byte[] r4 = new byte[r2]     // Catch: java.lang.Throwable -> L202 java.lang.Throwable -> L204
            r1.k(r4, r7, r2)     // Catch: java.lang.Throwable -> L202 java.lang.Throwable -> L204
            n4.b r5 = new n4.b     // Catch: java.lang.Throwable -> L202 java.lang.Throwable -> L204
            r5.<init>(r0, r4)     // Catch: java.lang.Throwable -> L202 java.lang.Throwable -> L204
            r0 = r5
        L228:
            r1.N(r13)
            r12 = r0
            r0 = r16
            goto L238
        L22f:
            r1.N(r13)
            throw r0
        L233:
            r1.N(r13)
            r12 = r16
        L238:
            if (r12 != 0) goto L257
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "Failed to decode frame: id="
            r1.<init>(r4)
            java.lang.String r3 = A1(r3, r15, r9, r10, r11)
            r1.append(r3)
            java.lang.String r3 = ", frameSize="
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            C3.C1005x.h(r1, r0)
        L257:
            return r12
        L258:
            java.lang.String r0 = "Skipping unsupported compressed or encrypted frame"
            C3.C1005x.g(r0)
            r1.N(r13)
            return r16
    }

    public static p274n4.f n1(int r6, C3.K r7) {
            int r0 = r7.A()
            java.nio.charset.Charset r1 = z1(r0)
            int r6 = r6 + (-1)
            byte[] r2 = new byte[r6]
            r3 = 0
            r7.k(r2, r3, r6)
            int r7 = C1(r2, r3)
            java.lang.String r4 = new java.lang.String
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.ISO_8859_1
            r4.<init>(r2, r3, r7, r5)
            java.lang.String r3 = p509z3.A.n(r4)
            int r7 = r7 + 1
            int r4 = B1(r2, r7, r0)
            java.lang.String r7 = r1(r2, r7, r4, r1)
            int r5 = y1(r0)
            int r5 = r5 + r4
            int r4 = B1(r2, r5, r0)
            java.lang.String r1 = r1(r2, r5, r4, r1)
            int r0 = y1(r0)
            int r0 = r0 + r4
            if (r6 > r0) goto L40
            byte[] r6 = C3.d0.f1725f
            goto L44
        L40:
            byte[] r6 = java.util.Arrays.copyOfRange(r2, r0, r6)
        L44:
            n4.f r0 = new n4.f
            r0.<init>(r3, r7, r1, r6)
            return r0
    }

    public static p274n4.k o1(int r10, C3.K r11) {
            int r1 = r11.H()
            int r2 = r11.D()
            int r3 = r11.D()
            int r0 = r11.A()
            int r4 = r11.A()
            C3.I r5 = new C3.I
            r5.<init>()
            r5.k(r11)
            int r10 = r10 + (-10)
            int r10 = r10 * 8
            int r11 = r0 + r4
            int r10 = r10 / r11
            r11 = r4
            int[] r4 = new int[r10]
            r6 = r5
            int[] r5 = new int[r10]
            r7 = 0
        L2a:
            if (r7 >= r10) goto L3b
            int r8 = r6.g(r0)
            int r9 = r6.g(r11)
            r4[r7] = r8
            r5[r7] = r9
            int r7 = r7 + 1
            goto L2a
        L3b:
            n4.k r0 = new n4.k
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public static p274n4.l q1(int r4, C3.K r5) {
            byte[] r0 = new byte[r4]
            r1 = 0
            r5.k(r0, r1, r4)
            int r5 = C1(r0, r1)
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.ISO_8859_1
            r2.<init>(r0, r1, r5, r3)
            int r5 = r5 + 1
            if (r4 > r5) goto L18
            byte[] r4 = C3.d0.f1725f
            goto L1c
        L18:
            byte[] r4 = java.util.Arrays.copyOfRange(r0, r5, r4)
        L1c:
            n4.l r5 = new n4.l
            r5.<init>(r2, r4)
            return r5
    }

    public static java.lang.String r1(byte[] r1, int r2, int r3, java.nio.charset.Charset r4) {
            if (r3 <= r2) goto Ld
            int r0 = r1.length
            if (r3 <= r0) goto L6
            goto Ld
        L6:
            java.lang.String r0 = new java.lang.String
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3, r4)
            return r0
        Ld:
            java.lang.String r1 = ""
            return r1
    }

    public static p274n4.m t1(int r4, C3.K r5, java.lang.String r6) {
            r0 = 0
            r1 = 1
            if (r4 >= r1) goto L5
            return r0
        L5:
            int r2 = r5.A()
            int r4 = r4 - r1
            byte[] r1 = new byte[r4]
            r3 = 0
            r5.k(r1, r3, r4)
            Uf.l0 r4 = u1(r1, r2, r3)
            n4.m r5 = new n4.m
            r5.<init>(r6, r0, r4)
            return r5
    }

    public static Uf.l0 u1(byte[] r6, int r7, int r8) {
            int r0 = r6.length
            java.lang.String r1 = ""
            if (r8 < r0) goto La
            Uf.l0 r6 = Uf.E.E(r1)
            return r6
        La:
            Uf.E$b r0 = Uf.E.f22670b
            Uf.E$a r0 = new Uf.E$a
            r0.<init>()
            int r2 = B1(r6, r8, r7)
        L15:
            if (r8 >= r2) goto L2f
            java.lang.String r3 = new java.lang.String
            int r4 = r2 - r8
            java.nio.charset.Charset r5 = z1(r7)
            r3.<init>(r6, r8, r4, r5)
            r0.c(r3)
            int r8 = y1(r7)
            int r8 = r8 + r2
            int r2 = B1(r6, r8, r7)
            goto L15
        L2f:
            Uf.l0 r6 = r0.g()
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L3d
            Uf.l0 r6 = Uf.E.E(r1)
        L3d:
            return r6
    }

    public static p274n4.m v1(int r4, C3.K r5) {
            r0 = 1
            if (r4 >= r0) goto L5
            r4 = 0
            return r4
        L5:
            int r1 = r5.A()
            int r4 = r4 - r0
            byte[] r0 = new byte[r4]
            r2 = 0
            r5.k(r0, r2, r4)
            int r4 = B1(r0, r2, r1)
            java.lang.String r5 = new java.lang.String
            java.nio.charset.Charset r3 = z1(r1)
            r5.<init>(r0, r2, r4, r3)
            int r2 = y1(r1)
            int r2 = r2 + r4
            Uf.l0 r4 = u1(r0, r1, r2)
            n4.m r0 = new n4.m
            java.lang.String r1 = "TXXX"
            r0.<init>(r1, r5, r4)
            return r0
    }

    public static p274n4.n w1(int r3, C3.K r4, java.lang.String r5) {
            byte[] r0 = new byte[r3]
            r1 = 0
            r4.k(r0, r1, r3)
            int r3 = C1(r0, r1)
            java.lang.String r4 = new java.lang.String
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.ISO_8859_1
            r4.<init>(r0, r1, r3, r2)
            n4.n r3 = new n4.n
            r0 = 0
            r3.<init>(r5, r0, r4)
            return r3
    }

    public static p274n4.n x1(int r4, C3.K r5) {
            r0 = 1
            if (r4 >= r0) goto L5
            r4 = 0
            return r4
        L5:
            int r1 = r5.A()
            int r4 = r4 - r0
            byte[] r0 = new byte[r4]
            r2 = 0
            r5.k(r0, r2, r4)
            int r4 = B1(r0, r2, r1)
            java.lang.String r5 = new java.lang.String
            java.nio.charset.Charset r3 = z1(r1)
            r5.<init>(r0, r2, r4, r3)
            int r1 = y1(r1)
            int r1 = r1 + r4
            int r4 = C1(r0, r1)
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.ISO_8859_1
            java.lang.String r4 = r1(r0, r1, r4, r2)
            n4.n r0 = new n4.n
            java.lang.String r1 = "WXXX"
            r0.<init>(r1, r5, r4)
            return r0
    }

    public static int y1(int r1) {
            if (r1 == 0) goto L8
            r0 = 3
            if (r1 != r0) goto L6
            goto L8
        L6:
            r1 = 2
            return r1
        L8:
            r1 = 1
            return r1
    }

    public static java.nio.charset.Charset z1(int r1) {
            r0 = 1
            if (r1 == r0) goto L12
            r0 = 2
            if (r1 == r0) goto Lf
            r0 = 3
            if (r1 == r0) goto Lc
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.ISO_8859_1
            return r1
        Lc:
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            return r1
        Lf:
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_16BE
            return r1
        L12:
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_16
            return r1
    }

    @Override // p082de.AbstractC4927f
    public final p509z3.z K0(p176i4.a r1, java.nio.ByteBuffer r2) {
            r0 = this;
            byte[] r1 = r2.array()
            int r2 = r2.limit()
            z3.z r0 = r0.h1(r2, r1)
            return r0
    }

    public final p509z3.z h1(int r12, byte[] r13) {
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            C3.K r1 = new C3.K
            r1.<init>(r13, r12)
            int r12 = r1.a()
            r13 = 4
            r2 = 2
            r3 = 10
            r4 = 0
            r5 = 1
            r6 = 0
            if (r12 >= r3) goto L1f
            java.lang.String r12 = "Data too short to be an ID3 tag"
            C3.C1005x.g(r12)
        L1c:
            r9 = r6
            goto L97
        L1f:
            int r12 = r1.D()
            r7 = 4801587(0x494433, float:6.728456E-39)
            if (r12 == r7) goto L40
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            java.lang.String r7 = "%06X"
            java.lang.String r12 = java.lang.String.format(r7, r12)
            java.lang.String r7 = "Unexpected first three bytes of ID3 tag header: 0x"
            java.lang.String r12 = r7.concat(r12)
            C3.C1005x.g(r12)
            goto L1c
        L40:
            int r12 = r1.A()
            r1.O(r5)
            int r7 = r1.A()
            int r8 = r1.z()
            if (r12 != r2) goto L5b
            r9 = r7 & 64
            if (r9 == 0) goto L82
            java.lang.String r12 = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme"
            C3.C1005x.g(r12)
            goto L1c
        L5b:
            r9 = 3
            if (r12 != r9) goto L6c
            r9 = r7 & 64
            if (r9 == 0) goto L82
            int r9 = r1.m()
            r1.O(r9)
            int r9 = r9 + r13
            int r8 = r8 - r9
            goto L82
        L6c:
            if (r12 != r13) goto L91
            r9 = r7 & 64
            if (r9 == 0) goto L7c
            int r9 = r1.z()
            int r10 = r9 + (-4)
            r1.O(r10)
            int r8 = r8 - r9
        L7c:
            r9 = r7 & 16
            if (r9 == 0) goto L82
            int r8 = r8 + (-10)
        L82:
            if (r12 >= r13) goto L8a
            r7 = r7 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L8a
            r7 = r5
            goto L8b
        L8a:
            r7 = r4
        L8b:
            n4.g$b r9 = new n4.g$b
            r9.<init>(r12, r7, r8)
            goto L97
        L91:
            java.lang.String r7 = "Skipped ID3 tag with unsupported majorVersion="
            A3.f.f(r12, r7)
            goto L1c
        L97:
            if (r9 != 0) goto L9a
            return r6
        L9a:
            int r12 = r1.f1639b
            int r7 = r9.f65705a
            if (r7 != r2) goto La1
            r3 = 6
        La1:
            boolean r2 = r9.f65706b
            int r8 = r9.f65707c
            if (r2 == 0) goto Lab
            int r8 = D1(r8, r1)
        Lab:
            int r12 = r12 + r8
            r1.M(r12)
            boolean r12 = E1(r1, r7, r3, r4)
            if (r12 != 0) goto Lc5
            if (r7 != r13) goto Lbf
            boolean r12 = E1(r1, r13, r3, r5)
            if (r12 == 0) goto Lbf
            r4 = r5
            goto Lc5
        Lbf:
            java.lang.String r11 = "Failed to validate ID3 tag with majorVersion="
            A3.f.f(r7, r11)
            return r6
        Lc5:
            int r12 = r1.a()
            if (r12 < r3) goto Ld7
            n4.g$a r12 = r11.f65704b
            n4.h r12 = m1(r7, r1, r4, r3, r12)
            if (r12 == 0) goto Lc5
            r0.add(r12)
            goto Lc5
        Ld7:
            z3.z r11 = new z3.z
            r11.<init>(r0)
            return r11
    }
}
