package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String[] f59328a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f59329b = null;

    static {
            r0 = 93
            java.lang.String[] r1 = new java.lang.String[r0]
            r2 = 0
            r3 = r2
        L6:
            r4 = 32
            if (r3 >= r4) goto L3c
            int r4 = r3 >> 12
            char r4 = b(r4)
            int r5 = r3 >> 8
            char r5 = b(r5)
            int r6 = r3 >> 4
            char r6 = b(r6)
            char r7 = b(r3)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "\\u"
            r8.<init>(r9)
            r8.append(r4)
            r8.append(r5)
            r8.append(r6)
            r8.append(r7)
            java.lang.String r4 = r8.toString()
            r1[r3] = r4
            int r3 = r3 + 1
            goto L6
        L3c:
            java.lang.String r3 = "\\\""
            r5 = 34
            r1[r5] = r3
            java.lang.String r3 = "\\\\"
            r6 = 92
            r1[r6] = r3
            java.lang.String r3 = "\\t"
            r7 = 9
            r1[r7] = r3
            java.lang.String r3 = "\\b"
            r8 = 8
            r1[r8] = r3
            java.lang.String r3 = "\\n"
            r9 = 10
            r1[r9] = r3
            java.lang.String r3 = "\\r"
            r10 = 13
            r1[r10] = r3
            java.lang.String r3 = "\\f"
            r11 = 12
            r1[r11] = r3
            hk.Y.f59328a = r1
            byte[] r0 = new byte[r0]
        L6a:
            if (r2 >= r4) goto L72
            r1 = 1
            r0[r2] = r1
            int r2 = r2 + 1
            goto L6a
        L72:
            r0[r5] = r5
            r0[r6] = r6
            r1 = 116(0x74, float:1.63E-43)
            r0[r7] = r1
            r1 = 98
            r0[r8] = r1
            r1 = 110(0x6e, float:1.54E-43)
            r0[r9] = r1
            r1 = 114(0x72, float:1.6E-43)
            r0[r10] = r1
            r1 = 102(0x66, float:1.43E-43)
            r0[r11] = r1
            hk.Y.f59329b = r0
            return
    }

    public static final void a(java.lang.String r7, java.lang.StringBuilder r8) {
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 34
            r8.append(r0)
            int r1 = r7.length()
            r2 = 0
            r3 = r2
        L10:
            if (r2 >= r1) goto L2c
            char r4 = r7.charAt(r2)
            java.lang.String[] r5 = hk.Y.f59328a
            int r6 = r5.length
            if (r4 >= r6) goto L29
            r6 = r5[r4]
            if (r6 == 0) goto L29
            r8.append(r7, r3, r2)
            r3 = r5[r4]
            r8.append(r3)
            int r3 = r2 + 1
        L29:
            int r2 = r2 + 1
            goto L10
        L2c:
            if (r3 == 0) goto L36
            int r1 = r7.length()
            r8.append(r7, r3, r1)
            goto L39
        L36:
            r8.append(r7)
        L39:
            r8.append(r0)
            return
    }

    public static final char b(int r1) {
            r1 = r1 & 15
            r0 = 10
            if (r1 >= r0) goto La
            int r1 = r1 + 48
        L8:
            char r1 = (char) r1
            return r1
        La:
            int r1 = r1 + 87
            goto L8
    }
}
