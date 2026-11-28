package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s extends G3.h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.regex.Pattern f4630g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.util.regex.Pattern f4631h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.util.regex.Pattern f4632j = null;

    static {
            java.lang.String r0 = "^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$"
            r1 = 32
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0, r1)
            G3.s.f4630g = r0
            java.lang.String r0 = "^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0, r1)
            G3.s.f4631h = r0
            java.lang.String r0 = "^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0, r1)
            G3.s.f4632j = r0
            return
    }

    public static G3.s e(java.io.File r16, long r17, long r19, G3.j r21) {
            r0 = r21
            java.lang.String r1 = r16.getName()
            java.lang.String r2 = ".v3.exo"
            boolean r2 = r1.endsWith(r2)
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 != 0) goto Ldc
            java.lang.String r1 = r16.getName()
            java.util.regex.Pattern r2 = G3.s.f4631h
            java.util.regex.Matcher r2 = r2.matcher(r1)
            boolean r7 = r2.matches()
            if (r7 == 0) goto L89
            java.lang.String r1 = r2.group(r5)
            r1.getClass()
            int r7 = C3.d0.f1720a
            int r7 = r1.length()
            r8 = 0
            r9 = r8
            r10 = r9
        L32:
            if (r9 >= r7) goto L3f
            char r11 = r1.charAt(r9)
            r12 = 37
            if (r11 != r12) goto L3d
            int r10 = r10 + r5
        L3d:
            int r9 = r9 + r5
            goto L32
        L3f:
            if (r10 != 0) goto L42
            goto L9e
        L42:
            int r9 = r10 * 2
            int r9 = r7 - r9
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r9)
            java.util.regex.Pattern r12 = C3.d0.f1728i
            java.util.regex.Matcher r12 = r12.matcher(r1)
        L51:
            if (r10 <= 0) goto L78
            boolean r13 = r12.find()
            if (r13 == 0) goto L78
            java.lang.String r13 = r12.group(r5)
            r13.getClass()
            r14 = 16
            int r13 = java.lang.Integer.parseInt(r13, r14)
            char r13 = (char) r13
            int r14 = r12.start()
            r11.append(r1, r8, r14)
            r11.append(r13)
            int r8 = r12.end()
            int r10 = r10 + (-1)
            goto L51
        L78:
            if (r8 >= r7) goto L7d
            r11.append(r1, r8, r7)
        L7d:
            int r1 = r11.length()
            if (r1 == r9) goto L84
            goto L9d
        L84:
            java.lang.String r1 = r11.toString()
            goto L9e
        L89:
            java.util.regex.Pattern r2 = G3.s.f4630g
            java.util.regex.Matcher r2 = r2.matcher(r1)
            boolean r1 = r2.matches()
            if (r1 == 0) goto L9d
            java.lang.String r1 = r2.group(r5)
            r1.getClass()
            goto L9e
        L9d:
            r1 = r6
        L9e:
            if (r1 != 0) goto La2
        La0:
            r1 = r6
            goto Ld2
        La2:
            java.io.File r7 = r16.getParentFile()
            r7.getClass()
            G3.i r1 = r0.d(r1)
            java.lang.String r8 = r2.group(r4)
            r8.getClass()
            long r9 = java.lang.Long.parseLong(r8)
            java.lang.String r2 = r2.group(r3)
            r2.getClass()
            long r11 = java.lang.Long.parseLong(r2)
            int r8 = r1.f4587a
            java.io.File r1 = g(r7, r8, r9, r11)
            r2 = r16
            boolean r2 = r2.renameTo(r1)
            if (r2 != 0) goto Ld2
            goto La0
        Ld2:
            if (r1 != 0) goto Ld5
            return r6
        Ld5:
            java.lang.String r2 = r1.getName()
            r15 = r1
            r1 = r2
            goto Ldf
        Ldc:
            r2 = r16
            r15 = r2
        Ldf:
            java.util.regex.Pattern r2 = G3.s.f4632j
            java.util.regex.Matcher r1 = r2.matcher(r1)
            boolean r2 = r1.matches()
            if (r2 != 0) goto Lec
            return r6
        Lec:
            java.lang.String r2 = r1.group(r5)
            r2.getClass()
            int r2 = java.lang.Integer.parseInt(r2)
            android.util.SparseArray<java.lang.String> r0 = r0.f4595b
            java.lang.Object r0 = r0.get(r2)
            r8 = r0
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L103
            return r6
        L103:
            r9 = -1
            int r0 = (r17 > r9 ? 1 : (r17 == r9 ? 0 : -1))
            if (r0 != 0) goto L10f
            long r9 = r15.length()
            r11 = r9
            goto L111
        L10f:
            r11 = r17
        L111:
            r9 = 0
            int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r0 != 0) goto L118
            return r6
        L118:
            java.lang.String r0 = r1.group(r4)
            r0.getClass()
            long r9 = java.lang.Long.parseLong(r0)
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r0 != 0) goto L139
            java.lang.String r0 = r1.group(r3)
            r0.getClass()
            long r0 = java.lang.Long.parseLong(r0)
            r13 = r0
            goto L13b
        L139:
            r13 = r19
        L13b:
            G3.s r7 = new G3.s
            r7.<init>(r8, r9, r11, r13, r15)
            return r7
    }

    public static java.io.File g(java.io.File r2, int r3, long r4, long r6) {
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r3 = "."
            r1.append(r3)
            r1.append(r4)
            r1.append(r3)
            java.lang.String r3 = ".v3.exo"
            java.lang.String r3 = F9.k.b(r6, r3, r1)
            r0.<init>(r2, r3)
            return r0
    }
}
