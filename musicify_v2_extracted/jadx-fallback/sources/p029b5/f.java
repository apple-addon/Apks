package p029b5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f35088a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f35089b = null;

    static {
            r0 = 4
            byte[] r1 = new byte[r0]
            r1 = {x0010: FILL_ARRAY_DATA , data: [112, 114, 111, 0} // fill-array
            p029b5.f.f35088a = r1
            byte[] r0 = new byte[r0]
            r0 = {x0016: FILL_ARRAY_DATA , data: [112, 114, 109, 0} // fill-array
            p029b5.f.f35089b = r0
            return
    }

    public static byte[] a(p029b5.b[] r8, byte[] r9) throws java.io.IOException {
            int r0 = r8.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r2 >= r0) goto L30
            r4 = r8[r2]
            java.lang.String r5 = r4.f35077a
            java.lang.String r6 = r4.f35078b
            java.lang.String r5 = b(r9, r5, r6)
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r5 = r5.getBytes(r6)
            int r5 = r5.length
            int r5 = r5 + 16
            int r6 = r4.f35081e
            int r6 = r6 * 2
            int r6 = r6 + r5
            int r5 = r4.f35082f
            int r6 = r6 + r5
            int r4 = r4.f35083g
            int r4 = r4 * 2
            int r4 = r4 + 7
            r4 = r4 & (-8)
            int r4 = r4 / 8
            int r4 = r4 + r6
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L4
        L30:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>(r3)
            byte[] r2 = p029b5.g.f35092c
            boolean r2 = java.util.Arrays.equals(r9, r2)
            if (r2 == 0) goto L53
            int r2 = r8.length
        L3e:
            if (r1 >= r2) goto L72
            r4 = r8[r1]
            java.lang.String r5 = r4.f35077a
            java.lang.String r6 = r4.f35078b
            java.lang.String r5 = b(r9, r5, r6)
            k(r0, r4, r5)
            j(r0, r4)
            int r1 = r1 + 1
            goto L3e
        L53:
            int r2 = r8.length
            r4 = r1
        L55:
            if (r4 >= r2) goto L67
            r5 = r8[r4]
            java.lang.String r6 = r5.f35077a
            java.lang.String r7 = r5.f35078b
            java.lang.String r6 = b(r9, r6, r7)
            k(r0, r5, r6)
            int r4 = r4 + 1
            goto L55
        L67:
            int r9 = r8.length
        L68:
            if (r1 >= r9) goto L72
            r2 = r8[r1]
            j(r0, r2)
            int r1 = r1 + 1
            goto L68
        L72:
            int r8 = r0.size()
            if (r8 != r3) goto L7d
            byte[] r8 = r0.toByteArray()
            return r8
        L7d:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "The bytes saved do not match expectation. actual="
            r8.<init>(r9)
            int r9 = r0.size()
            r8.append(r9)
            java.lang.String r9 = " expected="
            r8.append(r9)
            r8.append(r3)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r8)
            throw r9
    }

    public static java.lang.String b(byte[] r6, java.lang.String r7, java.lang.String r8) {
            byte[] r0 = p029b5.g.f35094e
            boolean r1 = java.util.Arrays.equals(r6, r0)
            byte[] r2 = p029b5.g.f35093d
            java.lang.String r3 = "!"
            java.lang.String r4 = ":"
            if (r1 == 0) goto Lf
            goto L15
        Lf:
            boolean r1 = java.util.Arrays.equals(r6, r2)
            if (r1 == 0) goto L17
        L15:
            r1 = r4
            goto L18
        L17:
            r1 = r3
        L18:
            int r5 = r7.length()
            if (r5 > 0) goto L34
            boolean r6 = r3.equals(r1)
            if (r6 == 0) goto L29
            java.lang.String r6 = r8.replace(r4, r3)
            return r6
        L29:
            boolean r6 = r4.equals(r1)
            if (r6 == 0) goto L80
            java.lang.String r6 = r8.replace(r3, r4)
            return r6
        L34:
            java.lang.String r5 = "classes.dex"
            boolean r5 = r8.equals(r5)
            if (r5 == 0) goto L3d
            return r7
        L3d:
            boolean r5 = r8.contains(r3)
            if (r5 != 0) goto L6a
            boolean r5 = r8.contains(r4)
            if (r5 == 0) goto L4a
            goto L6a
        L4a:
            java.lang.String r1 = ".apk"
            boolean r1 = r8.endsWith(r1)
            if (r1 == 0) goto L53
            goto L80
        L53:
            java.lang.StringBuilder r7 = G3.f.c(r7)
            boolean r0 = java.util.Arrays.equals(r6, r0)
            if (r0 == 0) goto L5e
            goto L64
        L5e:
            boolean r6 = java.util.Arrays.equals(r6, r2)
            if (r6 == 0) goto L65
        L64:
            r3 = r4
        L65:
            java.lang.String r6 = J3.B.a(r7, r3, r8)
            return r6
        L6a:
            boolean r6 = r3.equals(r1)
            if (r6 == 0) goto L75
            java.lang.String r6 = r8.replace(r4, r3)
            return r6
        L75:
            boolean r6 = r4.equals(r1)
            if (r6 == 0) goto L80
            java.lang.String r6 = r8.replace(r3, r4)
            return r6
        L80:
            return r8
    }

    public static int[] c(java.io.ByteArrayInputStream r5, int r6) throws java.io.IOException {
            int[] r0 = new int[r6]
            r1 = 0
            r2 = r1
        L4:
            if (r1 >= r6) goto L12
            r3 = 2
            long r3 = p029b5.c.d(r3, r5)
            int r3 = (int) r3
            int r2 = r2 + r3
            r0[r1] = r2
            int r1 = r1 + 1
            goto L4
        L12:
            return r0
    }

    public static p029b5.b[] d(java.io.FileInputStream r6, byte[] r7, byte[] r8, p029b5.b[] r9) throws java.io.IOException {
            byte[] r0 = p029b5.g.f35095f
            boolean r1 = java.util.Arrays.equals(r7, r0)
            java.lang.String r2 = "Unsupported meta version"
            java.lang.String r3 = "Content found after the end of file"
            r4 = 4
            if (r1 == 0) goto L60
            byte[] r1 = p029b5.g.f35090a
            boolean r8 = java.util.Arrays.equals(r1, r8)
            if (r8 != 0) goto L58
            boolean r7 = java.util.Arrays.equals(r7, r0)
            if (r7 == 0) goto L52
            r7 = 1
            long r7 = p029b5.c.d(r7, r6)
            int r7 = (int) r7
            long r0 = p029b5.c.d(r4, r6)
            long r4 = p029b5.c.d(r4, r6)
            int r8 = (int) r4
            int r0 = (int) r0
            byte[] r8 = p029b5.c.c(r6, r8, r0)
            int r6 = r6.read()
            if (r6 > 0) goto L4c
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream
            r6.<init>(r8)
            b5.b[] r7 = e(r6, r7, r9)     // Catch: java.lang.Throwable -> L42
            r6.close()
            return r7
        L42:
            r7 = move-exception
            r6.close()     // Catch: java.lang.Throwable -> L47
            goto L4b
        L47:
            r6 = move-exception
            r7.addSuppressed(r6)
        L4b:
            throw r7
        L4c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r3)
            throw r6
        L52:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r2)
            throw r6
        L58:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher"
            r6.<init>(r7)
            throw r6
        L60:
            byte[] r0 = p029b5.g.f35096g
            boolean r7 = java.util.Arrays.equals(r7, r0)
            if (r7 == 0) goto L9f
            r7 = 2
            long r0 = p029b5.c.d(r7, r6)
            int r7 = (int) r0
            long r0 = p029b5.c.d(r4, r6)
            long r4 = p029b5.c.d(r4, r6)
            int r2 = (int) r4
            int r0 = (int) r0
            byte[] r0 = p029b5.c.c(r6, r2, r0)
            int r6 = r6.read()
            if (r6 > 0) goto L99
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream
            r6.<init>(r0)
            b5.b[] r7 = f(r6, r8, r7, r9)     // Catch: java.lang.Throwable -> L8f
            r6.close()
            return r7
        L8f:
            r7 = move-exception
            r6.close()     // Catch: java.lang.Throwable -> L94
            goto L98
        L94:
            r6 = move-exception
            r7.addSuppressed(r6)
        L98:
            throw r7
        L99:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r3)
            throw r6
        L9f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r2)
            throw r6
    }

    public static p029b5.b[] e(java.io.ByteArrayInputStream r8, int r9, p029b5.b[] r10) throws java.io.IOException {
            int r0 = r8.available()
            r1 = 0
            if (r0 != 0) goto La
            b5.b[] r8 = new p029b5.b[r1]
            return r8
        La:
            int r0 = r10.length
            if (r9 != r0) goto L55
            java.lang.String[] r0 = new java.lang.String[r9]
            int[] r2 = new int[r9]
            r3 = r1
        L12:
            if (r3 >= r9) goto L31
            r4 = 2
            long r5 = p029b5.c.d(r4, r8)
            int r5 = (int) r5
            long r6 = p029b5.c.d(r4, r8)
            int r4 = (int) r6
            r2[r3] = r4
            java.lang.String r4 = new java.lang.String
            byte[] r5 = p029b5.c.b(r5, r8)
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8
            r4.<init>(r5, r6)
            r0[r3] = r4
            int r3 = r3 + 1
            goto L12
        L31:
            if (r1 >= r9) goto L54
            r3 = r10[r1]
            java.lang.String r4 = r3.f35078b
            r5 = r0[r1]
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L4c
            r4 = r2[r1]
            r3.f35081e = r4
            int[] r4 = c(r8, r4)
            r3.f35084h = r4
            int r1 = r1 + 1
            goto L31
        L4c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Order of dexfiles in metadata did not match baseline"
            r8.<init>(r9)
            throw r8
        L54:
            return r10
        L55:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Mismatched number of dex files found in metadata"
            r8.<init>(r9)
            throw r8
    }

    public static p029b5.b[] f(java.io.ByteArrayInputStream r10, byte[] r11, int r12, p029b5.b[] r13) throws java.io.IOException {
            int r0 = r10.available()
            r1 = 0
            if (r0 != 0) goto La
            b5.b[] r10 = new p029b5.b[r1]
            return r10
        La:
            int r0 = r13.length
            if (r12 != r0) goto L83
            r0 = r1
        Le:
            if (r0 >= r12) goto L82
            r2 = 2
            p029b5.c.d(r2, r10)
            long r3 = p029b5.c.d(r2, r10)
            int r3 = (int) r3
            java.lang.String r4 = new java.lang.String
            byte[] r3 = p029b5.c.b(r3, r10)
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8
            r4.<init>(r3, r5)
            r3 = 4
            long r5 = p029b5.c.d(r3, r10)
            long r2 = p029b5.c.d(r2, r10)
            int r2 = (int) r2
            int r3 = r13.length
            r7 = 0
            if (r3 > 0) goto L33
            goto L5f
        L33:
            java.lang.String r3 = "!"
            int r3 = r4.indexOf(r3)
            if (r3 >= 0) goto L41
            java.lang.String r3 = ":"
            int r3 = r4.indexOf(r3)
        L41:
            if (r3 <= 0) goto L4a
            int r3 = r3 + 1
            java.lang.String r3 = r4.substring(r3)
            goto L4b
        L4a:
            r3 = r4
        L4b:
            r8 = r1
        L4c:
            int r9 = r13.length
            if (r8 >= r9) goto L5f
            r9 = r13[r8]
            java.lang.String r9 = r9.f35078b
            boolean r9 = r9.equals(r3)
            if (r9 == 0) goto L5c
            r7 = r13[r8]
            goto L5f
        L5c:
            int r8 = r8 + 1
            goto L4c
        L5f:
            if (r7 == 0) goto L76
            r7.f35080d = r5
            int[] r3 = c(r10, r2)
            byte[] r4 = p029b5.g.f35094e
            boolean r4 = java.util.Arrays.equals(r11, r4)
            if (r4 == 0) goto L73
            r7.f35081e = r2
            r7.f35084h = r3
        L73:
            int r0 = r0 + 1
            goto Le
        L76:
            java.lang.String r10 = "Missing profile key: "
            java.lang.String r10 = r10.concat(r4)
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            r11.<init>(r10)
            throw r11
        L82:
            return r13
        L83:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Mismatched number of dex files found in metadata"
            r10.<init>(r11)
            throw r10
    }

    public static p029b5.b[] g(java.io.FileInputStream r5, byte[] r6, java.lang.String r7) throws java.io.IOException {
            byte[] r0 = p029b5.g.f35091b
            boolean r6 = java.util.Arrays.equals(r6, r0)
            if (r6 == 0) goto L42
            r6 = 1
            long r0 = p029b5.c.d(r6, r5)
            int r6 = (int) r0
            r0 = 4
            long r1 = p029b5.c.d(r0, r5)
            long r3 = p029b5.c.d(r0, r5)
            int r0 = (int) r3
            int r1 = (int) r1
            byte[] r0 = p029b5.c.c(r5, r0, r1)
            int r5 = r5.read()
            if (r5 > 0) goto L3a
            java.io.ByteArrayInputStream r5 = new java.io.ByteArrayInputStream
            r5.<init>(r0)
            b5.b[] r6 = h(r5, r7, r6)     // Catch: java.lang.Throwable -> L30
            r5.close()
            return r6
        L30:
            r6 = move-exception
            r5.close()     // Catch: java.lang.Throwable -> L35
            goto L39
        L35:
            r5 = move-exception
            r6.addSuppressed(r5)
        L39:
            throw r6
        L3a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Content found after the end of file"
            r5.<init>(r6)
            throw r5
        L42:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Unsupported version"
            r5.<init>(r6)
            throw r5
    }

    public static p029b5.b[] h(java.io.ByteArrayInputStream r19, java.lang.String r20, int r21) throws java.io.IOException {
            r0 = r19
            r1 = r21
            int r2 = r0.available()
            r3 = 0
            if (r2 != 0) goto Le
            b5.b[] r0 = new p029b5.b[r3]
            return r0
        Le:
            b5.b[] r2 = new p029b5.b[r1]
            r4 = r3
        L11:
            r5 = 2
            if (r4 >= r1) goto L50
            long r6 = p029b5.c.d(r5, r0)
            int r6 = (int) r6
            long r7 = p029b5.c.d(r5, r0)
            int r14 = (int) r7
            r5 = 4
            long r7 = p029b5.c.d(r5, r0)
            long r12 = p029b5.c.d(r5, r0)
            long r9 = p029b5.c.d(r5, r0)
            b5.b r5 = new b5.b
            java.lang.String r11 = new java.lang.String
            byte[] r6 = p029b5.c.b(r6, r0)
            java.nio.charset.Charset r15 = java.nio.charset.StandardCharsets.UTF_8
            r11.<init>(r6, r15)
            int r15 = (int) r7
            int r6 = (int) r9
            int[] r7 = new int[r14]
            java.util.TreeMap r18 = new java.util.TreeMap
            r18.<init>()
            r10 = r20
            r9 = r5
            r16 = r6
            r17 = r7
            r9.<init>(r10, r11, r12, r14, r15, r16, r17, r18)
            r2[r4] = r9
            int r4 = r4 + 1
            goto L11
        L50:
            r4 = r3
        L51:
            if (r4 >= r1) goto L10c
            r6 = r2[r4]
            int r7 = r0.available()
            int r8 = r6.f35082f
            int r7 = r7 - r8
            r8 = r3
        L5d:
            int r9 = r0.available()
            java.util.TreeMap<java.lang.Integer, java.lang.Integer> r10 = r6.f35085i
            r11 = 7
            if (r9 <= r7) goto La6
            long r12 = p029b5.c.d(r5, r0)
            int r9 = (int) r12
            int r8 = r8 + r9
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r12 = 1
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            r10.put(r9, r13)
            long r9 = p029b5.c.d(r5, r0)
            int r9 = (int) r9
        L7d:
            if (r9 <= 0) goto L5d
            p029b5.c.d(r5, r0)
            long r13 = p029b5.c.d(r12, r0)
            int r10 = (int) r13
            r13 = 6
            if (r10 != r13) goto L8b
            goto La3
        L8b:
            if (r10 != r11) goto L8e
            goto La3
        L8e:
            if (r10 <= 0) goto La3
            p029b5.c.d(r12, r0)
            long r13 = p029b5.c.d(r12, r0)
            int r13 = (int) r13
        L98:
            if (r13 <= 0) goto La0
            p029b5.c.d(r5, r0)
            int r13 = r13 + (-1)
            goto L98
        La0:
            int r10 = r10 + (-1)
            goto L8e
        La3:
            int r9 = r9 + (-1)
            goto L7d
        La6:
            int r8 = r0.available()
            if (r8 != r7) goto L104
            int r7 = r6.f35081e
            int[] r7 = c(r0, r7)
            r6.f35084h = r7
            int r6 = r6.f35083g
            int r7 = r6 * 2
            int r7 = r7 + r11
            r7 = r7 & (-8)
            int r7 = r7 / 8
            byte[] r7 = p029b5.c.b(r7, r0)
            java.util.BitSet r7 = java.util.BitSet.valueOf(r7)
            r8 = r3
        Lc6:
            if (r8 >= r6) goto L100
            boolean r9 = r7.get(r8)
            if (r9 == 0) goto Ld0
            r9 = r5
            goto Ld1
        Ld0:
            r9 = r3
        Ld1:
            int r11 = r8 + r6
            boolean r11 = r7.get(r11)
            if (r11 == 0) goto Ldb
            r9 = r9 | 4
        Ldb:
            if (r9 == 0) goto Lfd
            java.lang.Integer r11 = java.lang.Integer.valueOf(r8)
            java.lang.Object r11 = r10.get(r11)
            java.lang.Integer r11 = (java.lang.Integer) r11
            if (r11 != 0) goto Led
            java.lang.Integer r11 = java.lang.Integer.valueOf(r3)
        Led:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r8)
            int r11 = r11.intValue()
            r9 = r9 | r11
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r10.put(r12, r9)
        Lfd:
            int r8 = r8 + 1
            goto Lc6
        L100:
            int r4 = r4 + 1
            goto L51
        L104:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Read too much data during profile line parse"
            r0.<init>(r1)
            throw r0
        L10c:
            return r2
    }

    public static boolean i(java.io.ByteArrayOutputStream r18, byte[] r19, p029b5.b[] r20) throws java.io.IOException {
            r0 = r18
            r1 = r19
            r2 = r20
            byte[] r3 = p029b5.g.f35090a
            boolean r4 = java.util.Arrays.equals(r1, r3)
            r5 = 4
            r6 = 0
            r7 = 1
            if (r4 == 0) goto L252
            java.util.ArrayList r1 = new java.util.ArrayList
            r4 = 3
            r1.<init>(r4)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>(r4)
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream
            r4.<init>()
            int r9 = r2.length     // Catch: java.lang.Throwable -> L5f
            p029b5.c.f(r4, r9)     // Catch: java.lang.Throwable -> L5f
            r9 = 2
            r10 = r6
            r11 = r9
        L28:
            int r12 = r2.length     // Catch: java.lang.Throwable -> L5f
            if (r10 >= r12) goto L61
            r12 = r2[r10]     // Catch: java.lang.Throwable -> L5f
            long r13 = r12.f35079c     // Catch: java.lang.Throwable -> L5f
            p029b5.c.e(r4, r13, r5)     // Catch: java.lang.Throwable -> L5f
            long r13 = r12.f35080d     // Catch: java.lang.Throwable -> L5f
            p029b5.c.e(r4, r13, r5)     // Catch: java.lang.Throwable -> L5f
            int r13 = r12.f35083g     // Catch: java.lang.Throwable -> L5f
            long r13 = (long) r13     // Catch: java.lang.Throwable -> L5f
            p029b5.c.e(r4, r13, r5)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r13 = r12.f35077a     // Catch: java.lang.Throwable -> L5f
            java.lang.String r12 = r12.f35078b     // Catch: java.lang.Throwable -> L5f
            java.lang.String r12 = b(r3, r13, r12)     // Catch: java.lang.Throwable -> L5f
            int r11 = r11 + 14
            java.nio.charset.Charset r13 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L5f
            byte[] r14 = r12.getBytes(r13)     // Catch: java.lang.Throwable -> L5f
            int r14 = r14.length     // Catch: java.lang.Throwable -> L5f
            p029b5.c.f(r4, r14)     // Catch: java.lang.Throwable -> L5f
            int r11 = r11 + r14
            byte[] r12 = r12.getBytes(r13)     // Catch: java.lang.Throwable -> L5f
            r4.write(r12)     // Catch: java.lang.Throwable -> L5f
            int r10 = r10 + 1
            goto L28
        L5c:
            r1 = r0
            goto L249
        L5f:
            r0 = move-exception
            goto L5c
        L61:
            byte[] r3 = r4.toByteArray()     // Catch: java.lang.Throwable -> L5f
            int r10 = r3.length     // Catch: java.lang.Throwable -> L5f
            java.lang.String r12 = ", does not match actual size "
            java.lang.String r13 = "Expected size "
            if (r11 != r10) goto L22d
            b5.h r10 = new b5.h     // Catch: java.lang.Throwable -> L5f
            b5.d r11 = p029b5.d.DEX_FILES     // Catch: java.lang.Throwable -> L5f
            r10.<init>(r11, r3, r6)     // Catch: java.lang.Throwable -> L5f
            r4.close()
            r1.add(r10)
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            r4 = r6
            r10 = r4
        L80:
            int r11 = r2.length     // Catch: java.lang.Throwable -> Lb3
            if (r4 >= r11) goto Lb5
            r11 = r2[r4]     // Catch: java.lang.Throwable -> Lb3
            p029b5.c.f(r3, r4)     // Catch: java.lang.Throwable -> Lb3
            int r10 = r10 + 4
            int r14 = r11.f35081e     // Catch: java.lang.Throwable -> Lb3
            p029b5.c.f(r3, r14)     // Catch: java.lang.Throwable -> Lb3
            int r14 = r11.f35081e     // Catch: java.lang.Throwable -> Lb3
            int r14 = r14 * r9
            int r10 = r10 + r14
            int[] r11 = r11.f35084h     // Catch: java.lang.Throwable -> Lb3
            int r14 = r11.length     // Catch: java.lang.Throwable -> Lb3
            r15 = r6
            r16 = r15
        L99:
            if (r15 >= r14) goto Lab
            r17 = r11[r15]     // Catch: java.lang.Throwable -> Lb3
            r19 = r9
            int r9 = r17 - r16
            p029b5.c.f(r3, r9)     // Catch: java.lang.Throwable -> Lb3
            int r15 = r15 + 1
            r9 = r19
            r16 = r17
            goto L99
        Lab:
            r19 = r9
            int r4 = r4 + 1
            goto L80
        Lb0:
            r1 = r0
            goto L224
        Lb3:
            r0 = move-exception
            goto Lb0
        Lb5:
            r19 = r9
            byte[] r4 = r3.toByteArray()     // Catch: java.lang.Throwable -> Lb3
            int r9 = r4.length     // Catch: java.lang.Throwable -> Lb3
            if (r10 != r9) goto L208
            b5.h r9 = new b5.h     // Catch: java.lang.Throwable -> Lb3
            b5.d r10 = p029b5.d.CLASSES     // Catch: java.lang.Throwable -> Lb3
            r9.<init>(r10, r4, r7)     // Catch: java.lang.Throwable -> Lb3
            r3.close()
            r1.add(r9)
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            r4 = r6
            r9 = r4
        Ld2:
            int r10 = r2.length     // Catch: java.lang.Throwable -> L139
            if (r4 >= r10) goto L153
            r10 = r2[r4]     // Catch: java.lang.Throwable -> L139
            java.util.TreeMap<java.lang.Integer, java.lang.Integer> r11 = r10.f35085i     // Catch: java.lang.Throwable -> L139
            java.util.Set r11 = r11.entrySet()     // Catch: java.lang.Throwable -> L139
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> L139
            r14 = r6
        Le2:
            boolean r15 = r11.hasNext()     // Catch: java.lang.Throwable -> L139
            if (r15 == 0) goto Lfa
            java.lang.Object r15 = r11.next()     // Catch: java.lang.Throwable -> L139
            java.util.Map$Entry r15 = (java.util.Map.Entry) r15     // Catch: java.lang.Throwable -> L139
            java.lang.Object r15 = r15.getValue()     // Catch: java.lang.Throwable -> L139
            java.lang.Integer r15 = (java.lang.Integer) r15     // Catch: java.lang.Throwable -> L139
            int r15 = r15.intValue()     // Catch: java.lang.Throwable -> L139
            r14 = r14 | r15
            goto Le2
        Lfa:
            java.io.ByteArrayOutputStream r11 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L139
            r11.<init>()     // Catch: java.lang.Throwable -> L139
            l(r11, r14, r10)     // Catch: java.lang.Throwable -> L148
            byte[] r15 = r11.toByteArray()     // Catch: java.lang.Throwable -> L148
            r11.close()     // Catch: java.lang.Throwable -> L139
            java.io.ByteArrayOutputStream r11 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L139
            r11.<init>()     // Catch: java.lang.Throwable -> L139
            m(r11, r10)     // Catch: java.lang.Throwable -> L13d
            byte[] r10 = r11.toByteArray()     // Catch: java.lang.Throwable -> L13d
            r11.close()     // Catch: java.lang.Throwable -> L139
            p029b5.c.f(r3, r4)     // Catch: java.lang.Throwable -> L139
            int r11 = r15.length     // Catch: java.lang.Throwable -> L139
            int r11 = r11 + 2
            int r6 = r10.length     // Catch: java.lang.Throwable -> L139
            int r11 = r11 + r6
            int r9 = r9 + 6
            r17 = r8
            long r7 = (long) r11     // Catch: java.lang.Throwable -> L139
            p029b5.c.e(r3, r7, r5)     // Catch: java.lang.Throwable -> L139
            p029b5.c.f(r3, r14)     // Catch: java.lang.Throwable -> L139
            r3.write(r15)     // Catch: java.lang.Throwable -> L139
            r3.write(r10)     // Catch: java.lang.Throwable -> L139
            int r9 = r9 + r11
            int r4 = r4 + 1
            r8 = r17
            r6 = 0
            r7 = 1
            goto Ld2
        L139:
            r0 = move-exception
            r1 = r0
            goto L1ff
        L13d:
            r0 = move-exception
            r1 = r0
            r11.close()     // Catch: java.lang.Throwable -> L143
            goto L147
        L143:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.lang.Throwable -> L139
        L147:
            throw r1     // Catch: java.lang.Throwable -> L139
        L148:
            r0 = move-exception
            r1 = r0
            r11.close()     // Catch: java.lang.Throwable -> L14e
            goto L152
        L14e:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.lang.Throwable -> L139
        L152:
            throw r1     // Catch: java.lang.Throwable -> L139
        L153:
            r17 = r8
            byte[] r2 = r3.toByteArray()     // Catch: java.lang.Throwable -> L139
            int r4 = r2.length     // Catch: java.lang.Throwable -> L139
            if (r9 != r4) goto L1e3
            b5.h r4 = new b5.h     // Catch: java.lang.Throwable -> L139
            b5.d r7 = p029b5.d.METHODS     // Catch: java.lang.Throwable -> L139
            r6 = 1
            r4.<init>(r7, r2, r6)     // Catch: java.lang.Throwable -> L139
            r3.close()
            r1.add(r4)
            long r2 = (long) r5
            long r2 = r2 + r2
            r7 = 4
            long r2 = r2 + r7
            int r4 = r1.size()
            int r4 = r4 * 16
            long r7 = (long) r4
            long r2 = r2 + r7
            int r4 = r1.size()
            long r7 = (long) r4
            p029b5.c.e(r0, r7, r5)
            r4 = 0
        L180:
            int r7 = r1.size()
            if (r4 >= r7) goto L1cb
            java.lang.Object r7 = r1.get(r4)
            b5.h r7 = (p029b5.h) r7
            b5.d r8 = r7.f35097a
            long r8 = r8.a()
            p029b5.c.e(r0, r8, r5)
            p029b5.c.e(r0, r2, r5)
            byte[] r8 = r7.f35098b
            boolean r7 = r7.f35099c
            if (r7 == 0) goto L1b5
            int r7 = r8.length
            long r9 = (long) r7
            byte[] r7 = p029b5.c.a(r8)
            r11 = r17
            r11.add(r7)
            int r8 = r7.length
            long r12 = (long) r8
            p029b5.c.e(r0, r12, r5)
            p029b5.c.e(r0, r9, r5)
            int r7 = r7.length
        L1b2:
            long r7 = (long) r7
            long r2 = r2 + r7
            goto L1c6
        L1b5:
            r11 = r17
            r11.add(r8)
            int r7 = r8.length
            long r9 = (long) r7
            p029b5.c.e(r0, r9, r5)
            r9 = 0
            p029b5.c.e(r0, r9, r5)
            int r7 = r8.length
            goto L1b2
        L1c6:
            int r4 = r4 + 1
            r17 = r11
            goto L180
        L1cb:
            r11 = r17
            r1 = 0
        L1ce:
            int r2 = r11.size()
            if (r1 >= r2) goto L1e0
            java.lang.Object r2 = r11.get(r1)
            byte[] r2 = (byte[]) r2
            r0.write(r2)
            int r1 = r1 + 1
            goto L1ce
        L1e0:
            r6 = 1
            goto L37e
        L1e3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L139
            r0.<init>()     // Catch: java.lang.Throwable -> L139
            r0.append(r13)     // Catch: java.lang.Throwable -> L139
            r0.append(r9)     // Catch: java.lang.Throwable -> L139
            r0.append(r12)     // Catch: java.lang.Throwable -> L139
            int r1 = r2.length     // Catch: java.lang.Throwable -> L139
            r0.append(r1)     // Catch: java.lang.Throwable -> L139
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L139
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L139
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L139
            throw r1     // Catch: java.lang.Throwable -> L139
        L1ff:
            r3.close()     // Catch: java.lang.Throwable -> L203
            goto L207
        L203:
            r0 = move-exception
            r1.addSuppressed(r0)
        L207:
            throw r1
        L208:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb3
            r0.<init>()     // Catch: java.lang.Throwable -> Lb3
            r0.append(r13)     // Catch: java.lang.Throwable -> Lb3
            r0.append(r10)     // Catch: java.lang.Throwable -> Lb3
            r0.append(r12)     // Catch: java.lang.Throwable -> Lb3
            int r1 = r4.length     // Catch: java.lang.Throwable -> Lb3
            r0.append(r1)     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lb3
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb3
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lb3
            throw r1     // Catch: java.lang.Throwable -> Lb3
        L224:
            r3.close()     // Catch: java.lang.Throwable -> L228
            goto L22c
        L228:
            r0 = move-exception
            r1.addSuppressed(r0)
        L22c:
            throw r1
        L22d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f
            r0.<init>()     // Catch: java.lang.Throwable -> L5f
            r0.append(r13)     // Catch: java.lang.Throwable -> L5f
            r0.append(r11)     // Catch: java.lang.Throwable -> L5f
            r0.append(r12)     // Catch: java.lang.Throwable -> L5f
            int r1 = r3.length     // Catch: java.lang.Throwable -> L5f
            r0.append(r1)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L5f
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L5f
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L5f
            throw r1     // Catch: java.lang.Throwable -> L5f
        L249:
            r4.close()     // Catch: java.lang.Throwable -> L24d
            goto L251
        L24d:
            r0 = move-exception
            r1.addSuppressed(r0)
        L251:
            throw r1
        L252:
            byte[] r3 = p029b5.g.f35091b
            boolean r4 = java.util.Arrays.equals(r1, r3)
            if (r4 == 0) goto L277
            byte[] r1 = a(r2, r3)
            int r2 = r2.length
            long r2 = (long) r2
            r6 = 1
            p029b5.c.e(r0, r2, r6)
            int r2 = r1.length
            long r2 = (long) r2
            p029b5.c.e(r0, r2, r5)
            byte[] r1 = p029b5.c.a(r1)
            int r2 = r1.length
            long r2 = (long) r2
            p029b5.c.e(r0, r2, r5)
            r0.write(r1)
        L275:
            r6 = 1
            return r6
        L277:
            r6 = 1
            byte[] r3 = p029b5.g.f35093d
            boolean r4 = java.util.Arrays.equals(r1, r3)
            if (r4 == 0) goto L2ed
            int r1 = r2.length
            long r7 = (long) r1
            p029b5.c.e(r0, r7, r6)
            int r1 = r2.length
            r4 = 0
        L287:
            if (r4 >= r1) goto L1e0
            r7 = r2[r4]
            java.util.TreeMap<java.lang.Integer, java.lang.Integer> r8 = r7.f35085i
            int r8 = r8.size()
            int r8 = r8 * r5
            java.lang.String r9 = r7.f35078b
            java.lang.String r10 = r7.f35077a
            java.lang.String r9 = b(r3, r10, r9)
            java.nio.charset.Charset r10 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r11 = r9.getBytes(r10)
            int r11 = r11.length
            p029b5.c.f(r0, r11)
            int[] r11 = r7.f35084h
            int r11 = r11.length
            p029b5.c.f(r0, r11)
            long r11 = (long) r8
            p029b5.c.e(r0, r11, r5)
            long r11 = r7.f35079c
            p029b5.c.e(r0, r11, r5)
            byte[] r8 = r9.getBytes(r10)
            r0.write(r8)
            java.util.TreeMap<java.lang.Integer, java.lang.Integer> r8 = r7.f35085i
            java.util.Set r8 = r8.keySet()
            java.util.Iterator r8 = r8.iterator()
        L2c4:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L2dc
            java.lang.Object r9 = r8.next()
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            p029b5.c.f(r0, r9)
            r9 = 0
            p029b5.c.f(r0, r9)
            goto L2c4
        L2dc:
            int[] r7 = r7.f35084h
            int r8 = r7.length
            r9 = 0
        L2e0:
            if (r9 >= r8) goto L2ea
            r10 = r7[r9]
            p029b5.c.f(r0, r10)
            int r9 = r9 + 1
            goto L2e0
        L2ea:
            int r4 = r4 + 1
            goto L287
        L2ed:
            byte[] r3 = p029b5.g.f35092c
            boolean r4 = java.util.Arrays.equals(r1, r3)
            if (r4 == 0) goto L312
            byte[] r1 = a(r2, r3)
            int r2 = r2.length
            long r2 = (long) r2
            r6 = 1
            p029b5.c.e(r0, r2, r6)
            int r2 = r1.length
            long r2 = (long) r2
            p029b5.c.e(r0, r2, r5)
            byte[] r1 = p029b5.c.a(r1)
            int r2 = r1.length
            long r2 = (long) r2
            p029b5.c.e(r0, r2, r5)
            r0.write(r1)
            goto L275
        L312:
            byte[] r3 = p029b5.g.f35094e
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 == 0) goto L37f
            int r1 = r2.length
            p029b5.c.f(r0, r1)
            int r1 = r2.length
            r9 = 0
        L320:
            if (r9 >= r1) goto L1e0
            r4 = r2[r9]
            java.lang.String r7 = r4.f35077a
            java.lang.String r8 = r4.f35078b
            java.lang.String r7 = b(r3, r7, r8)
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r10 = r7.getBytes(r8)
            int r10 = r10.length
            p029b5.c.f(r0, r10)
            java.util.TreeMap<java.lang.Integer, java.lang.Integer> r10 = r4.f35085i
            int r11 = r10.size()
            p029b5.c.f(r0, r11)
            int[] r11 = r4.f35084h
            int r11 = r11.length
            p029b5.c.f(r0, r11)
            long r11 = r4.f35079c
            p029b5.c.e(r0, r11, r5)
            byte[] r7 = r7.getBytes(r8)
            r0.write(r7)
            java.util.Set r7 = r10.keySet()
            java.util.Iterator r7 = r7.iterator()
        L359:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L36d
            java.lang.Object r8 = r7.next()
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            p029b5.c.f(r0, r8)
            goto L359
        L36d:
            int[] r4 = r4.f35084h
            int r7 = r4.length
            r8 = 0
        L371:
            if (r8 >= r7) goto L37b
            r10 = r4[r8]
            p029b5.c.f(r0, r10)
            int r8 = r8 + 1
            goto L371
        L37b:
            int r9 = r9 + 1
            goto L320
        L37e:
            return r6
        L37f:
            r16 = 0
            return r16
    }

    public static void j(java.io.ByteArrayOutputStream r8, p029b5.b r9) throws java.io.IOException {
            m(r8, r9)
            int[] r0 = r9.f35084h
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L8:
            if (r2 >= r1) goto L15
            r4 = r0[r2]
            int r3 = r4 - r3
            p029b5.c.f(r8, r3)
            int r2 = r2 + 1
            r3 = r4
            goto L8
        L15:
            int r0 = r9.f35083g
            int r1 = r0 * 2
            int r1 = r1 + 7
            r1 = r1 & (-8)
            int r1 = r1 / 8
            byte[] r1 = new byte[r1]
            java.util.TreeMap<java.lang.Integer, java.lang.Integer> r9 = r9.f35085i
            java.util.Set r9 = r9.entrySet()
            java.util.Iterator r9 = r9.iterator()
        L2b:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L6e
            java.lang.Object r2 = r9.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r2 = r2.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r4 = r2 & 2
            r5 = 1
            if (r4 == 0) goto L5c
            int r4 = r3 / 8
            r6 = r1[r4]
            int r7 = r3 % 8
            int r7 = r5 << r7
            r6 = r6 | r7
            byte r6 = (byte) r6
            r1[r4] = r6
        L5c:
            r2 = r2 & 4
            if (r2 == 0) goto L2b
            int r3 = r3 + r0
            int r2 = r3 / 8
            r4 = r1[r2]
            int r3 = r3 % 8
            int r3 = r5 << r3
            r3 = r3 | r4
            byte r3 = (byte) r3
            r1[r2] = r3
            goto L2b
        L6e:
            r8.write(r1)
            return
    }

    public static void k(java.io.ByteArrayOutputStream r4, p029b5.b r5, java.lang.String r6) throws java.io.IOException {
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r1 = r6.getBytes(r0)
            int r1 = r1.length
            p029b5.c.f(r4, r1)
            int r1 = r5.f35081e
            p029b5.c.f(r4, r1)
            int r1 = r5.f35082f
            long r1 = (long) r1
            r3 = 4
            p029b5.c.e(r4, r1, r3)
            long r1 = r5.f35079c
            p029b5.c.e(r4, r1, r3)
            int r5 = r5.f35083g
            long r1 = (long) r5
            p029b5.c.e(r4, r1, r3)
            byte[] r5 = r6.getBytes(r0)
            r4.write(r5)
            return
    }

    public static void l(java.io.ByteArrayOutputStream r10, int r11, p029b5.b r12) throws java.io.IOException {
            r0 = r11 & (-2)
            int r0 = java.lang.Integer.bitCount(r0)
            int r1 = r12.f35083g
            int r0 = r0 * r1
            int r0 = r0 + 7
            r0 = r0 & (-8)
            int r0 = r0 / 8
            byte[] r0 = new byte[r0]
            java.util.TreeMap<java.lang.Integer, java.lang.Integer> r12 = r12.f35085i
            java.util.Set r12 = r12.entrySet()
            java.util.Iterator r12 = r12.iterator()
        L1b:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L61
            java.lang.Object r2 = r12.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r2 = r2.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r4 = 1
            r5 = 0
            r6 = r4
        L3e:
            r7 = 4
            if (r6 > r7) goto L1b
            if (r6 != r4) goto L46
        L43:
            int r6 = r6 << 1
            goto L3e
        L46:
            r7 = r6 & r11
            if (r7 != 0) goto L4b
            goto L43
        L4b:
            r7 = r6 & r2
            if (r7 != r6) goto L5e
            int r7 = r5 * r1
            int r7 = r7 + r3
            int r8 = r7 / 8
            r9 = r0[r8]
            int r7 = r7 % 8
            int r7 = r4 << r7
            r7 = r7 | r9
            byte r7 = (byte) r7
            r0[r8] = r7
        L5e:
            int r5 = r5 + 1
            goto L43
        L61:
            r10.write(r0)
            return
    }

    public static void m(java.io.ByteArrayOutputStream r4, p029b5.b r5) throws java.io.IOException {
            java.util.TreeMap<java.lang.Integer, java.lang.Integer> r5 = r5.f35085i
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
            r0 = 0
            r1 = r0
        Lc:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L3b
            java.lang.Object r2 = r5.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r2 = r2.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r2 = r2 & 1
            if (r2 != 0) goto L31
            goto Lc
        L31:
            int r1 = r3 - r1
            p029b5.c.f(r4, r1)
            p029b5.c.f(r4, r0)
            r1 = r3
            goto Lc
        L3b:
            return
    }
}
