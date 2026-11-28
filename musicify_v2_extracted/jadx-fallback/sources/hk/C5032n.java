package hk;

/* JADX INFO: renamed from: hk.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5032n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.InputStream f59360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.nio.charset.CharsetDecoder f59361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.nio.ByteBuffer f59362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f59363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public char f59364e;

    public C5032n(java.io.InputStream r3, java.nio.charset.Charset r4) {
            r2 = this;
            java.lang.String r0 = "charset"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>()
            r2.f59360a = r3
            java.nio.charset.CharsetDecoder r3 = r4.newDecoder()
            java.nio.charset.CodingErrorAction r4 = java.nio.charset.CodingErrorAction.REPLACE
            java.nio.charset.CharsetDecoder r3 = r3.onMalformedInput(r4)
            java.nio.charset.CharsetDecoder r3 = r3.onUnmappableCharacter(r4)
            r2.f59361b = r3
            hk.h r3 = hk.C5026h.f59351c
            monitor-enter(r3)
            bi.l<byte[]> r4 = r3.f59352a     // Catch: java.lang.Throwable -> L3a
            boolean r0 = r4.isEmpty()     // Catch: java.lang.Throwable -> L3a
            r1 = 0
            if (r0 == 0) goto L28
            r4 = r1
            goto L2c
        L28:
            java.lang.Object r4 = r4.removeLast()     // Catch: java.lang.Throwable -> L3a
        L2c:
            byte[] r4 = (byte[]) r4     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L3c
            int r0 = r3.f59353b     // Catch: java.lang.Throwable -> L3a
            int r1 = r4.length     // Catch: java.lang.Throwable -> L3a
            int r1 = r1 / 2
            int r0 = r0 - r1
            r3.f59353b = r0     // Catch: java.lang.Throwable -> L3a
            r1 = r4
            goto L3c
        L3a:
            r2 = move-exception
            goto L4d
        L3c:
            monitor-exit(r3)
            if (r1 != 0) goto L43
            r3 = 8196(0x2004, float:1.1485E-41)
            byte[] r1 = new byte[r3]
        L43:
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r1)
            r2.f59362c = r3
            r3.flip()
            return
        L4d:
            monitor-exit(r3)
            throw r2
    }

    public final int a(char[] r11, int r12, int r13) {
            r10 = this;
            r0 = 0
            if (r13 != 0) goto L4
            return r0
        L4:
            if (r12 < 0) goto Lfc
            int r1 = r11.length
            if (r12 >= r1) goto Lfc
            if (r13 < 0) goto Lfc
            int r1 = r12 + r13
            int r2 = r11.length
            if (r1 > r2) goto Lfc
            boolean r1 = r10.f59363d
            r2 = 1
            if (r1 == 0) goto L24
            char r1 = r10.f59364e
            r11[r12] = r1
            int r12 = r12 + 1
            int r13 = r13 + (-1)
            r10.f59363d = r0
            if (r13 != 0) goto L22
            return r2
        L22:
            r1 = r2
            goto L25
        L24:
            r1 = r0
        L25:
            r3 = -1
            if (r13 != r2) goto L6e
            boolean r13 = r10.f59363d
            if (r13 == 0) goto L31
            r10.f59363d = r0
            char r10 = r10.f59364e
            goto L63
        L31:
            r13 = 2
            char[] r4 = new char[r13]
            int r5 = r10.a(r4, r0, r13)
            if (r5 == r3) goto L62
            if (r5 == r2) goto L5f
            if (r5 != r13) goto L47
            char r13 = r4[r2]
            r10.f59364e = r13
            r10.f59363d = r2
            char r10 = r4[r0]
            goto L63
        L47:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Unreachable state: "
            r11.<init>(r12)
            r11.append(r5)
            java.lang.String r11 = r11.toString()
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        L5f:
            char r10 = r4[r0]
            goto L63
        L62:
            r10 = r3
        L63:
            if (r10 != r3) goto L69
            if (r1 != 0) goto L68
            return r3
        L68:
            return r1
        L69:
            char r10 = (char) r10
            r11[r12] = r10
            int r1 = r1 + r2
            return r1
        L6e:
            java.nio.CharBuffer r11 = java.nio.CharBuffer.wrap(r11, r12, r13)
            int r12 = r11.position()
            if (r12 == 0) goto L7c
            java.nio.CharBuffer r11 = r11.slice()
        L7c:
            r4 = r11
            r11 = r0
        L7e:
            java.nio.charset.CharsetDecoder r12 = r10.f59361b
            java.nio.ByteBuffer r13 = r10.f59362c
            java.nio.charset.CoderResult r5 = r12.decode(r13, r4, r11)
            boolean r6 = r5.isUnderflow()
            if (r6 == 0) goto Ldc
            if (r11 != 0) goto Le5
            boolean r5 = r4.hasRemaining()
            if (r5 == 0) goto Le5
            r13.compact()
            int r5 = r13.limit()     // Catch: java.lang.Throwable -> Ld7
            int r6 = r13.position()     // Catch: java.lang.Throwable -> Ld7
            if (r6 > r5) goto La3
            int r5 = r5 - r6
            goto La4
        La3:
            r5 = r0
        La4:
            java.io.InputStream r7 = r10.f59360a     // Catch: java.lang.Throwable -> Ld7
            byte[] r8 = r13.array()     // Catch: java.lang.Throwable -> Ld7
            int r9 = r13.arrayOffset()     // Catch: java.lang.Throwable -> Ld7
            int r9 = r9 + r6
            int r5 = r7.read(r8, r9, r5)     // Catch: java.lang.Throwable -> Ld7
            if (r5 >= 0) goto Lb9
            r13.flip()
            goto Lc4
        Lb9:
            int r6 = r6 + r5
            r13.position(r6)     // Catch: java.lang.Throwable -> Ld7
            r13.flip()
            int r5 = r13.remaining()
        Lc4:
            if (r5 >= 0) goto L7e
            int r11 = r4.position()
            if (r11 != 0) goto Ld2
            boolean r11 = r13.hasRemaining()
            if (r11 == 0) goto Le6
        Ld2:
            r12.reset()
            r11 = r2
            goto L7e
        Ld7:
            r10 = move-exception
            r13.flip()
            throw r10
        Ldc:
            boolean r13 = r5.isOverflow()
            if (r13 == 0) goto Lf8
            r4.position()
        Le5:
            r2 = r11
        Le6:
            if (r2 == 0) goto Leb
            r12.reset()
        Leb:
            int r10 = r4.position()
            if (r10 != 0) goto Lf2
            goto Lf6
        Lf2:
            int r3 = r4.position()
        Lf6:
            int r3 = r3 + r1
            return r3
        Lf8:
            r5.throwException()
            goto L7e
        Lfc:
            java.lang.String r10 = "Unexpected arguments: "
            java.lang.String r0 = ", "
            java.lang.StringBuilder r10 = A.e.d(r10, r12, r0, r13, r0)
            int r11 = r11.length
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
    }
}
