package li;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends p378s7.x {
    public static boolean h(java.io.File r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            li.c r0 = li.c.BOTTOM_UP
            java.lang.String r1 = "direction"
            kotlin.jvm.internal.l.g(r0, r1)
            li.b r1 = new li.b
            r1.<init>(r4, r0)
            li.b$b r4 = new li.b$b
            r4.<init>(r1)
            r0 = 1
        L17:
            r1 = r0
        L18:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L35
            java.lang.Object r2 = r4.next()
            java.io.File r2 = (java.io.File) r2
            boolean r3 = r2.delete()
            if (r3 != 0) goto L30
            boolean r2 = r2.exists()
            if (r2 != 0) goto L33
        L30:
            if (r1 == 0) goto L33
            goto L17
        L33:
            r1 = 0
            goto L18
        L35:
            return r1
    }

    public static byte[] i(java.io.File r9) {
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r0.<init>(r9)
            long r1 = r9.length()     // Catch: java.lang.Throwable -> L23
            r3 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            java.lang.String r4 = "File "
            if (r3 > 0) goto L8d
            int r1 = (int) r1
            byte[] r2 = new byte[r1]     // Catch: java.lang.Throwable -> L23
            r3 = 0
            r5 = r1
            r6 = r3
        L18:
            if (r5 <= 0) goto L26
            int r7 = r0.read(r2, r6, r5)     // Catch: java.lang.Throwable -> L23
            if (r7 < 0) goto L26
            int r5 = r5 - r7
            int r6 = r6 + r7
            goto L18
        L23:
            r9 = move-exception
            goto Lac
        L26:
            java.lang.String r7 = "copyOf(...)"
            if (r5 <= 0) goto L32
            byte[] r2 = java.util.Arrays.copyOf(r2, r6)     // Catch: java.lang.Throwable -> L23
            kotlin.jvm.internal.l.f(r2, r7)     // Catch: java.lang.Throwable -> L23
            goto L6f
        L32:
            int r5 = r0.read()     // Catch: java.lang.Throwable -> L23
            r6 = -1
            if (r5 != r6) goto L3a
            goto L6f
        L3a:
            li.a r6 = new li.a     // Catch: java.lang.Throwable -> L23
            r8 = 8193(0x2001, float:1.1481E-41)
            r6.<init>(r8)     // Catch: java.lang.Throwable -> L23
            r6.write(r5)     // Catch: java.lang.Throwable -> L23
            r5 = 8192(0x2000, float:1.148E-41)
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L23
            int r8 = r0.read(r5)     // Catch: java.lang.Throwable -> L23
        L4c:
            if (r8 < 0) goto L56
            r6.write(r5, r3, r8)     // Catch: java.lang.Throwable -> L23
            int r8 = r0.read(r5)     // Catch: java.lang.Throwable -> L23
            goto L4c
        L56:
            int r5 = r6.size()     // Catch: java.lang.Throwable -> L23
            int r5 = r5 + r1
            if (r5 < 0) goto L73
            byte[] r9 = r6.a()     // Catch: java.lang.Throwable -> L23
            byte[] r2 = java.util.Arrays.copyOf(r2, r5)     // Catch: java.lang.Throwable -> L23
            kotlin.jvm.internal.l.f(r2, r7)     // Catch: java.lang.Throwable -> L23
            int r4 = r6.size()     // Catch: java.lang.Throwable -> L23
            p242la.C5335f0.h(r1, r9, r3, r2, r4)     // Catch: java.lang.Throwable -> L23
        L6f:
            r0.close()
            return r2
        L73:
            java.lang.OutOfMemoryError r1 = new java.lang.OutOfMemoryError     // Catch: java.lang.Throwable -> L23
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
            r2.<init>()     // Catch: java.lang.Throwable -> L23
            r2.append(r4)     // Catch: java.lang.Throwable -> L23
            r2.append(r9)     // Catch: java.lang.Throwable -> L23
            java.lang.String r9 = " is too big to fit in memory."
            r2.append(r9)     // Catch: java.lang.Throwable -> L23
            java.lang.String r9 = r2.toString()     // Catch: java.lang.Throwable -> L23
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L23
            throw r1     // Catch: java.lang.Throwable -> L23
        L8d:
            java.lang.OutOfMemoryError r3 = new java.lang.OutOfMemoryError     // Catch: java.lang.Throwable -> L23
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L23
            r5.append(r9)     // Catch: java.lang.Throwable -> L23
            java.lang.String r9 = " is too big ("
            r5.append(r9)     // Catch: java.lang.Throwable -> L23
            r5.append(r1)     // Catch: java.lang.Throwable -> L23
            java.lang.String r9 = " bytes) to fit in memory."
            r5.append(r9)     // Catch: java.lang.Throwable -> L23
            java.lang.String r9 = r5.toString()     // Catch: java.lang.Throwable -> L23
            r3.<init>(r9)     // Catch: java.lang.Throwable -> L23
            throw r3     // Catch: java.lang.Throwable -> L23
        Lac:
            throw r9     // Catch: java.lang.Throwable -> Lad
        Lad:
            r1 = move-exception
            Bd.c.g(r0, r9)
            throw r1
    }

    public static java.lang.String j(java.io.File r2, java.nio.charset.Charset r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "charset"
            kotlin.jvm.internal.l.g(r3, r0)
            java.io.InputStreamReader r0 = new java.io.InputStreamReader
            java.io.FileInputStream r1 = new java.io.FileInputStream
            r1.<init>(r2)
            r0.<init>(r1, r3)
            java.lang.String r2 = com.apple.android.music.library3.librarypin.p.n(r0)     // Catch: java.lang.Throwable -> L1c
            r0.close()
            return r2
        L1c:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L1e
        L1e:
            r3 = move-exception
            Bd.c.g(r0, r2)
            throw r3
    }

    public static java.io.File k(java.io.File r8) {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "image_cache"
            r0.<init>(r1)
            java.lang.String r1 = r0.getPath()
            java.lang.String r2 = "getPath(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            char r2 = java.io.File.separatorChar
            r3 = 0
            r4 = 4
            int r5 = Gj.A.N(r1, r2, r3, r4)
            r6 = 1
            if (r5 != 0) goto L3e
            int r5 = r1.length()
            if (r5 <= r6) goto L3c
            char r5 = r1.charAt(r6)
            if (r5 != r2) goto L3c
            r5 = 2
            int r5 = Gj.A.N(r1, r2, r5, r4)
            if (r5 < 0) goto L3c
            int r5 = r5 + r6
            int r4 = Gj.A.N(r1, r2, r5, r4)
            if (r4 < 0) goto L37
            int r4 = r4 + r6
            goto L5c
        L37:
            int r4 = r1.length()
            goto L5c
        L3c:
            r4 = r6
            goto L5c
        L3e:
            r4 = 58
            if (r5 <= 0) goto L4d
            int r7 = r5 + (-1)
            char r7 = r1.charAt(r7)
            if (r7 != r4) goto L4d
            int r4 = r5 + 1
            goto L5c
        L4d:
            r7 = -1
            if (r5 != r7) goto L5b
            boolean r4 = Gj.A.I(r1, r4)
            if (r4 == 0) goto L5b
            int r4 = r1.length()
            goto L5c
        L5b:
            r4 = r3
        L5c:
            if (r4 <= 0) goto L60
            r1 = r6
            goto L61
        L60:
            r1 = r3
        L61:
            if (r1 == 0) goto L64
            return r0
        L64:
            java.lang.String r8 = r8.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r8, r1)
            int r1 = r8.length()
            if (r1 != 0) goto L74
            r3 = r6
        L74:
            if (r3 != 0) goto L95
            boolean r1 = Gj.A.I(r8, r2)
            if (r1 == 0) goto L7d
            goto L95
        L7d:
            java.io.File r1 = new java.io.File
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r8)
            r3.append(r2)
            r3.append(r0)
            java.lang.String r8 = r3.toString()
            r1.<init>(r8)
            return r1
        L95:
            java.io.File r1 = new java.io.File
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r8)
            r2.append(r0)
            java.lang.String r8 = r2.toString()
            r1.<init>(r8)
            return r1
    }

    public static void l(java.io.File r2, java.lang.String r3) {
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "text"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "charset"
            kotlin.jvm.internal.l.g(r0, r1)
            java.io.FileOutputStream r1 = new java.io.FileOutputStream
            r1.<init>(r2)
            m(r1, r3, r0)     // Catch: java.lang.Throwable -> L1f
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1f
            r1.close()
            return
        L1f:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L21
        L21:
            r3 = move-exception
            Bd.c.g(r1, r2)
            throw r3
    }

    public static final void m(java.io.FileOutputStream r9, java.lang.String r10, java.nio.charset.Charset r11) {
            java.lang.String r0 = "text"
            kotlin.jvm.internal.l.g(r10, r0)
            int r0 = r10.length()
            r1 = 16384(0x4000, float:2.2959E-41)
            if (r0 >= r1) goto L1a
            byte[] r10 = r10.getBytes(r11)
            java.lang.String r11 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            r9.write(r10)
            return
        L1a:
            java.nio.charset.CharsetEncoder r11 = r11.newEncoder()
            java.nio.charset.CodingErrorAction r0 = java.nio.charset.CodingErrorAction.REPLACE
            java.nio.charset.CharsetEncoder r11 = r11.onMalformedInput(r0)
            java.nio.charset.CharsetEncoder r11 = r11.onUnmappableCharacter(r0)
            r0 = 8192(0x2000, float:1.148E-41)
            java.nio.CharBuffer r1 = java.nio.CharBuffer.allocate(r0)
            kotlin.jvm.internal.l.d(r11)
            float r2 = r11.maxBytesPerChar()
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            float r2 = (float) r2
            int r2 = (int) r2
            int r0 = r0 * r2
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            java.lang.String r2 = "allocate(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            r2 = 0
            r3 = r2
            r4 = r3
        L49:
            int r5 = r10.length()
            if (r3 >= r5) goto Lae
            int r5 = 8192 - r4
            int r6 = r10.length()
            int r6 = r6 - r3
            int r5 = java.lang.Math.min(r5, r6)
            int r6 = r3 + r5
            char[] r7 = r1.array()
            java.lang.String r8 = "array(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            r10.getChars(r3, r6, r7, r4)
            int r5 = r5 + r4
            r1.limit(r5)
            int r3 = r10.length()
            r4 = 1
            if (r6 != r3) goto L75
            r3 = r4
            goto L76
        L75:
            r3 = r2
        L76:
            java.nio.charset.CoderResult r3 = r11.encode(r1, r0, r3)
            boolean r3 = r3.isUnderflow()
            if (r3 == 0) goto La6
            byte[] r3 = r0.array()
            int r5 = r0.position()
            r9.write(r3, r2, r5)
            int r3 = r1.position()
            int r5 = r1.limit()
            if (r3 == r5) goto L9d
            char r3 = r1.get()
            r1.put(r2, r3)
            goto L9e
        L9d:
            r4 = r2
        L9e:
            r1.clear()
            r0.clear()
            r3 = r6
            goto L49
        La6:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Check failed."
            r9.<init>(r10)
            throw r9
        Lae:
            return
    }
}
