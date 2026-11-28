package p128fh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.ArrayList f58164c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.nio.charset.CharsetEncoder[] f58165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f58166b;

    static {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            p128fh.d.f58164c = r0
            java.lang.String r17 = "windows-1251"
            java.lang.String r18 = "windows-1252"
            java.lang.String r1 = "IBM437"
            java.lang.String r2 = "ISO-8859-2"
            java.lang.String r3 = "ISO-8859-3"
            java.lang.String r4 = "ISO-8859-4"
            java.lang.String r5 = "ISO-8859-5"
            java.lang.String r6 = "ISO-8859-6"
            java.lang.String r7 = "ISO-8859-7"
            java.lang.String r8 = "ISO-8859-8"
            java.lang.String r9 = "ISO-8859-9"
            java.lang.String r10 = "ISO-8859-10"
            java.lang.String r11 = "ISO-8859-11"
            java.lang.String r12 = "ISO-8859-13"
            java.lang.String r13 = "ISO-8859-14"
            java.lang.String r14 = "ISO-8859-15"
            java.lang.String r15 = "ISO-8859-16"
            java.lang.String r16 = "windows-1250"
            java.lang.String r19 = "windows-1256"
            java.lang.String r20 = "Shift_JIS"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20}
            r1 = 0
        L34:
            r2 = 20
            if (r1 >= r2) goto L50
            r2 = r0[r1]
            fh.c r3 = p128fh.c.e(r2)
            if (r3 == 0) goto L4d
            java.util.ArrayList r3 = p128fh.d.f58164c     // Catch: java.nio.charset.UnsupportedCharsetException -> L4d
            java.nio.charset.Charset r2 = java.nio.charset.Charset.forName(r2)     // Catch: java.nio.charset.UnsupportedCharsetException -> L4d
            java.nio.charset.CharsetEncoder r2 = r2.newEncoder()     // Catch: java.nio.charset.UnsupportedCharsetException -> L4d
            r3.add(r2)     // Catch: java.nio.charset.UnsupportedCharsetException -> L4d
        L4d:
            int r1 = r1 + 1
            goto L34
        L50:
            return
    }

    public d(java.lang.String r10, java.nio.charset.Charset r11) {
            r9 = this;
            r9.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.ISO_8859_1
            java.nio.charset.CharsetEncoder r1 = r1.newEncoder()
            r0.add(r1)
            r1 = 0
            r2 = 1
            if (r11 == 0) goto L23
            java.lang.String r3 = r11.name()
            java.lang.String r4 = "UTF"
            boolean r3 = r3.startsWith(r4)
            if (r3 == 0) goto L23
            r3 = r2
            goto L24
        L23:
            r3 = r1
        L24:
            r4 = r1
        L25:
            int r5 = r10.length()
            r6 = -1
            if (r4 >= r5) goto L73
            java.util.Iterator r5 = r0.iterator()
        L30:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L4a
            java.lang.Object r7 = r5.next()
            java.nio.charset.CharsetEncoder r7 = (java.nio.charset.CharsetEncoder) r7
            char r8 = r10.charAt(r4)
            if (r8 == r6) goto L48
            boolean r7 = r7.canEncode(r8)
            if (r7 == 0) goto L30
        L48:
            r5 = r2
            goto L4b
        L4a:
            r5 = r1
        L4b:
            if (r5 != 0) goto L6d
            java.util.ArrayList r6 = p128fh.d.f58164c
            java.util.Iterator r6 = r6.iterator()
        L53:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L6d
            java.lang.Object r7 = r6.next()
            java.nio.charset.CharsetEncoder r7 = (java.nio.charset.CharsetEncoder) r7
            char r8 = r10.charAt(r4)
            boolean r8 = r7.canEncode(r8)
            if (r8 == 0) goto L53
            r0.add(r7)
            r5 = r2
        L6d:
            if (r5 != 0) goto L70
            r3 = r2
        L70:
            int r4 = r4 + 1
            goto L25
        L73:
            int r10 = r0.size()
            if (r10 != r2) goto L88
            if (r3 != 0) goto L88
            java.lang.Object r10 = r0.get(r1)
            java.nio.charset.CharsetEncoder r10 = (java.nio.charset.CharsetEncoder) r10
            java.nio.charset.CharsetEncoder[] r10 = new java.nio.charset.CharsetEncoder[]{r10}
            r9.f58165a = r10
            goto Lc0
        L88:
            int r10 = r0.size()
            int r10 = r10 + 2
            java.nio.charset.CharsetEncoder[] r10 = new java.nio.charset.CharsetEncoder[r10]
            r9.f58165a = r10
            java.util.Iterator r10 = r0.iterator()
            r0 = r1
        L97:
            boolean r3 = r10.hasNext()
            if (r3 == 0) goto Lab
            java.lang.Object r3 = r10.next()
            java.nio.charset.CharsetEncoder r3 = (java.nio.charset.CharsetEncoder) r3
            java.nio.charset.CharsetEncoder[] r4 = r9.f58165a
            int r5 = r0 + 1
            r4[r0] = r3
            r0 = r5
            goto L97
        Lab:
            java.nio.charset.CharsetEncoder[] r10 = r9.f58165a
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            java.nio.charset.CharsetEncoder r3 = r3.newEncoder()
            r10[r0] = r3
            java.nio.charset.CharsetEncoder[] r10 = r9.f58165a
            int r0 = r0 + r2
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_16BE
            java.nio.charset.CharsetEncoder r2 = r2.newEncoder()
            r10[r0] = r2
        Lc0:
            if (r11 == 0) goto Le6
        Lc2:
            java.nio.charset.CharsetEncoder[] r10 = r9.f58165a
            int r0 = r10.length
            if (r1 >= r0) goto Le6
            r10 = r10[r1]
            if (r10 == 0) goto Le3
            java.lang.String r10 = r11.name()
            java.nio.charset.CharsetEncoder[] r0 = r9.f58165a
            r0 = r0[r1]
            java.nio.charset.Charset r0 = r0.charset()
            java.lang.String r0 = r0.name()
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto Le3
            r6 = r1
            goto Le6
        Le3:
            int r1 = r1 + 1
            goto Lc2
        Le6:
            r9.f58166b = r6
            return
    }
}
