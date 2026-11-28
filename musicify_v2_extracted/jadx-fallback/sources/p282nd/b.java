package p282nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p282nd.i f65860a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.ThreadLocal<java.lang.ref.SoftReference<p282nd.a>> f65861b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.ThreadLocal<java.lang.ref.SoftReference<p205jd.b>> f65862c = null;

    static {
            java.lang.String r0 = "com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.lang.String r1 = "true"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L11
            nd.i r0 = nd.i.a.f65895a
            goto L12
        L11:
            r0 = 0
        L12:
            p282nd.b.f65860a = r0
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            p282nd.b.f65861b = r0
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            p282nd.b.f65862c = r0
            return
    }

    public static p205jd.b a() {
            java.lang.ThreadLocal<java.lang.ref.SoftReference<jd.b>> r0 = p282nd.b.f65862c
            java.lang.Object r1 = r0.get()
            java.lang.ref.SoftReference r1 = (java.lang.ref.SoftReference) r1
            if (r1 != 0) goto Lc
            r1 = 0
            goto L12
        Lc:
            java.lang.Object r1 = r1.get()
            jd.b r1 = (p205jd.b) r1
        L12:
            if (r1 != 0) goto L21
            jd.b r1 = new jd.b
            r1.<init>()
            java.lang.ref.SoftReference r2 = new java.lang.ref.SoftReference
            r2.<init>(r1)
            r0.set(r2)
        L21:
            return r1
    }

    public static byte[] b(java.lang.String r13) {
            jd.b r0 = a()
            nd.c r1 = r0.f61100b
            r2 = 0
            if (r1 != 0) goto L10
            nd.c r1 = new nd.c
            r1.<init>(r2)
            r0.f61100b = r1
        L10:
            int r3 = r13.length()
            r1.reset()
            byte[] r4 = r1.f65867d
            r5 = 0
            r6 = r5
            r7 = r6
        L1c:
            if (r6 >= r3) goto L14e
            int[] r8 = p205jd.a.f61095d
        L20:
            char r9 = r13.charAt(r6)
            r10 = 127(0x7f, float:1.78E-43)
            if (r9 > r10) goto L44
            r11 = r8[r9]
            if (r11 == 0) goto L2d
            goto L44
        L2d:
            int r10 = r4.length
            if (r7 < r10) goto L36
            r1.a()
            byte[] r4 = r1.f65867d
            r7 = r5
        L36:
            int r10 = r7 + 1
            byte r9 = (byte) r9
            r4[r7] = r9
            int r6 = r6 + 1
            if (r6 < r3) goto L42
            r7 = r10
            goto L14e
        L42:
            r7 = r10
            goto L20
        L44:
            int r9 = r4.length
            if (r7 < r9) goto L4d
            r1.a()
            byte[] r4 = r1.f65867d
            r7 = r5
        L4d:
            int r9 = r6 + 1
            char r11 = r13.charAt(r6)
            if (r11 > r10) goto La0
            r4 = r8[r11]
            r1.f65868e = r7
            r6 = 92
            r1.b(r6)
            if (r4 >= 0) goto L95
            r4 = 117(0x75, float:1.64E-43)
            r1.b(r4)
            byte[] r4 = p205jd.b.f61098e
            r6 = 255(0xff, float:3.57E-43)
            if (r11 <= r6) goto L7e
            int r6 = r11 >> 8
            int r7 = r11 >> 12
            r7 = r4[r7]
            r1.b(r7)
            r6 = r6 & 15
            r6 = r4[r6]
            r1.b(r6)
            r11 = r11 & 255(0xff, float:3.57E-43)
            goto L86
        L7e:
            r6 = 48
            r1.b(r6)
            r1.b(r6)
        L86:
            int r6 = r11 >> 4
            r6 = r4[r6]
            r1.b(r6)
            r6 = r11 & 15
            r4 = r4[r6]
            r1.b(r4)
            goto L99
        L95:
            byte r4 = (byte) r4
            r1.b(r4)
        L99:
            int r7 = r1.f65868e
            byte[] r4 = r1.f65867d
        L9d:
            r6 = r9
            goto L1c
        La0:
            r8 = 2047(0x7ff, float:2.868E-42)
            if (r11 > r8) goto Lb3
            int r6 = r7 + 1
            int r8 = r11 >> 6
            r8 = r8 | 192(0xc0, float:2.69E-43)
            byte r8 = (byte) r8
            r4[r7] = r8
            r7 = r11 & 63
            r7 = r7 | 128(0x80, float:1.8E-43)
            goto L13d
        Lb3:
            r8 = 55296(0xd800, float:7.7486E-41)
            if (r11 < r8) goto L119
            r8 = 57343(0xdfff, float:8.0355E-41)
            if (r11 <= r8) goto Lbe
            goto L119
        Lbe:
            r8 = 56319(0xdbff, float:7.892E-41)
            if (r11 > r8) goto L115
            if (r9 >= r3) goto L111
            int r6 = r6 + 2
            char r8 = r13.charAt(r9)
            int r8 = p205jd.b.a(r11, r8)
            r9 = 1114111(0x10ffff, float:1.561202E-39)
            if (r8 > r9) goto L10d
            int r9 = r7 + 1
            int r10 = r8 >> 18
            r10 = r10 | 240(0xf0, float:3.36E-43)
            byte r10 = (byte) r10
            r4[r7] = r10
            int r7 = r4.length
            if (r9 < r7) goto Le6
            r1.a()
            byte[] r4 = r1.f65867d
            r9 = r5
        Le6:
            int r7 = r9 + 1
            int r10 = r8 >> 12
            r10 = r10 & 63
            r10 = r10 | 128(0x80, float:1.8E-43)
            byte r10 = (byte) r10
            r4[r9] = r10
            int r9 = r4.length
            if (r7 < r9) goto Lfa
            r1.a()
            byte[] r4 = r1.f65867d
            r7 = r5
        Lfa:
            int r9 = r7 + 1
            int r10 = r8 >> 6
            r10 = r10 & 63
            r10 = r10 | 128(0x80, float:1.8E-43)
            byte r10 = (byte) r10
            r4[r7] = r10
            r7 = r8 & 63
            r7 = r7 | 128(0x80, float:1.8E-43)
            r12 = r9
            r9 = r6
        L10b:
            r6 = r12
            goto L13d
        L10d:
            p205jd.b.b(r8)
            throw r2
        L111:
            p205jd.b.b(r11)
            throw r2
        L115:
            p205jd.b.b(r11)
            throw r2
        L119:
            int r6 = r7 + 1
            int r8 = r11 >> 12
            r8 = r8 | 224(0xe0, float:3.14E-43)
            byte r8 = (byte) r8
            r4[r7] = r8
            int r7 = r4.length
            if (r6 < r7) goto L12b
            r1.a()
            byte[] r4 = r1.f65867d
            r6 = r5
        L12b:
            int r7 = r6 + 1
            int r8 = r11 >> 6
            r8 = r8 & 63
            r8 = r8 | 128(0x80, float:1.8E-43)
            byte r8 = (byte) r8
            r4[r6] = r8
            r6 = r11 & 63
            r6 = r6 | 128(0x80, float:1.8E-43)
            r12 = r7
            r7 = r6
            goto L10b
        L13d:
            int r8 = r4.length
            if (r6 < r8) goto L146
            r1.a()
            byte[] r4 = r1.f65867d
            r6 = r5
        L146:
            int r8 = r6 + 1
            byte r7 = (byte) r7
            r4[r6] = r7
            r7 = r8
            goto L9d
        L14e:
            nd.c r13 = r0.f61100b
            r13.f65868e = r7
            byte[] r13 = r13.c()
            return r13
    }
}
