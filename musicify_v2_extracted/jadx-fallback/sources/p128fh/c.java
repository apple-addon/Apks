package p128fh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum c extends java.lang.Enum<p128fh.c> {
    private static final /* synthetic */ p128fh.c[] $VALUES = null;
    public static final p128fh.c ASCII = null;
    public static final p128fh.c Big5 = null;
    public static final p128fh.c Cp1250 = null;
    public static final p128fh.c Cp1251 = null;
    public static final p128fh.c Cp1252 = null;
    public static final p128fh.c Cp1256 = null;
    public static final p128fh.c Cp437 = null;
    public static final p128fh.c EUC_KR = null;
    public static final p128fh.c GB18030 = null;
    public static final p128fh.c ISO8859_1 = null;
    public static final p128fh.c ISO8859_13 = null;
    public static final p128fh.c ISO8859_15 = null;
    public static final p128fh.c ISO8859_16 = null;
    public static final p128fh.c ISO8859_2 = null;
    public static final p128fh.c ISO8859_3 = null;
    public static final p128fh.c ISO8859_4 = null;
    public static final p128fh.c ISO8859_5 = null;
    public static final p128fh.c ISO8859_7 = null;
    public static final p128fh.c ISO8859_9 = null;
    private static final java.util.Map<java.lang.String, p128fh.c> NAME_TO_ECI = null;
    public static final p128fh.c SJIS = null;
    public static final p128fh.c UTF8 = null;
    public static final p128fh.c UnicodeBigUnmarked = null;
    private static final java.util.Map<java.lang.Integer, p128fh.c> VALUE_TO_ECI = null;
    private final java.lang.String[] otherEncodingNames;
    private final int[] values;

    static {
            fh.c r1 = new fh.c
            r0 = 0
            r2 = 2
            int[] r3 = new int[]{r0, r2}
            java.lang.String[] r4 = new java.lang.String[r0]
            java.lang.String r5 = "Cp437"
            r1.<init>(r5, r0, r3, r4)
            p128fh.c.Cp437 = r1
            fh.c r3 = new fh.c
            r4 = 1
            r5 = 3
            int[] r6 = new int[]{r4, r5}
            java.lang.String r7 = "ISO-8859-1"
            java.lang.String[] r7 = new java.lang.String[]{r7}
            java.lang.String r8 = "ISO8859_1"
            r3.<init>(r8, r4, r6, r7)
            p128fh.c.ISO8859_1 = r3
            r4 = r3
            fh.c r3 = new fh.c
            java.lang.String r6 = "ISO-8859-2"
            java.lang.String[] r6 = new java.lang.String[]{r6}
            java.lang.String r7 = "ISO8859_2"
            r8 = 4
            r3.<init>(r7, r2, r8, r6)
            p128fh.c.ISO8859_2 = r3
            r2 = r4
            fh.c r4 = new fh.c
            java.lang.String r6 = "ISO-8859-3"
            java.lang.String[] r6 = new java.lang.String[]{r6}
            java.lang.String r7 = "ISO8859_3"
            r9 = 5
            r4.<init>(r7, r5, r9, r6)
            p128fh.c.ISO8859_3 = r4
            fh.c r5 = new fh.c
            java.lang.String r6 = "ISO-8859-4"
            java.lang.String[] r6 = new java.lang.String[]{r6}
            java.lang.String r7 = "ISO8859_4"
            r10 = 6
            r5.<init>(r7, r8, r10, r6)
            p128fh.c.ISO8859_4 = r5
            fh.c r6 = new fh.c
            java.lang.String r7 = "ISO-8859-5"
            java.lang.String[] r7 = new java.lang.String[]{r7}
            java.lang.String r8 = "ISO8859_5"
            r11 = 7
            r6.<init>(r8, r9, r11, r7)
            p128fh.c.ISO8859_5 = r6
            fh.c r7 = new fh.c
            java.lang.String r8 = "ISO-8859-7"
            java.lang.String[] r8 = new java.lang.String[]{r8}
            java.lang.String r9 = "ISO8859_7"
            r12 = 9
            r7.<init>(r9, r10, r12, r8)
            p128fh.c.ISO8859_7 = r7
            fh.c r8 = new fh.c
            java.lang.String r9 = "ISO-8859-9"
            java.lang.String[] r9 = new java.lang.String[]{r9}
            java.lang.String r10 = "ISO8859_9"
            r13 = 11
            r8.<init>(r10, r11, r13, r9)
            p128fh.c.ISO8859_9 = r8
            fh.c r9 = new fh.c
            java.lang.String r10 = "ISO-8859-13"
            java.lang.String[] r10 = new java.lang.String[]{r10}
            java.lang.String r11 = "ISO8859_13"
            r14 = 8
            r15 = 15
            r9.<init>(r11, r14, r15, r10)
            p128fh.c.ISO8859_13 = r9
            fh.c r10 = new fh.c
            java.lang.String r11 = "ISO-8859-15"
            java.lang.String[] r11 = new java.lang.String[]{r11}
            java.lang.String r14 = "ISO8859_15"
            r0 = 17
            r10.<init>(r14, r12, r0, r11)
            p128fh.c.ISO8859_15 = r10
            fh.c r11 = new fh.c
            java.lang.String r12 = "ISO-8859-16"
            java.lang.String[] r12 = new java.lang.String[]{r12}
            java.lang.String r14 = "ISO8859_16"
            r0 = 10
            r15 = 18
            r11.<init>(r14, r0, r15, r12)
            p128fh.c.ISO8859_16 = r11
            fh.c r12 = new fh.c
            java.lang.String r0 = "Shift_JIS"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.String r14 = "SJIS"
            r15 = 20
            r12.<init>(r14, r13, r15, r0)
            p128fh.c.SJIS = r12
            fh.c r13 = new fh.c
            java.lang.String r0 = "windows-1250"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.String r14 = "Cp1250"
            r15 = 12
            r20 = r1
            r1 = 21
            r13.<init>(r14, r15, r1, r0)
            p128fh.c.Cp1250 = r13
            fh.c r14 = new fh.c
            java.lang.String r0 = "windows-1251"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.String r15 = "Cp1251"
            r1 = 13
            r22 = r2
            r2 = 22
            r14.<init>(r15, r1, r2, r0)
            p128fh.c.Cp1251 = r14
            fh.c r15 = new fh.c
            java.lang.String r0 = "windows-1252"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.String r1 = "Cp1252"
            r2 = 14
            r24 = r3
            r3 = 23
            r15.<init>(r1, r2, r3, r0)
            p128fh.c.Cp1252 = r15
            fh.c r0 = new fh.c
            java.lang.String r1 = "windows-1256"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            java.lang.String r2 = "Cp1256"
            r3 = 24
            r25 = r4
            r4 = 15
            r0.<init>(r2, r4, r3, r1)
            p128fh.c.Cp1256 = r0
            fh.c r1 = new fh.c
            java.lang.String r2 = "UTF-16BE"
            java.lang.String r3 = "UnicodeBig"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}
            java.lang.String r3 = "UnicodeBigUnmarked"
            r4 = 16
            r17 = r0
            r0 = 25
            r1.<init>(r3, r4, r0, r2)
            p128fh.c.UnicodeBigUnmarked = r1
            fh.c r0 = new fh.c
            java.lang.String r2 = "UTF-8"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            java.lang.String r3 = "UTF8"
            r4 = 26
            r26 = r1
            r1 = 17
            r0.<init>(r3, r1, r4, r2)
            p128fh.c.UTF8 = r0
            fh.c r1 = new fh.c
            r2 = 27
            r3 = 170(0xaa, float:2.38E-43)
            int[] r2 = new int[]{r2, r3}
            java.lang.String r3 = "US-ASCII"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            java.lang.String r4 = "ASCII"
            r16 = r0
            r0 = 18
            r1.<init>(r4, r0, r2, r3)
            p128fh.c.ASCII = r1
            fh.c r0 = new fh.c
            r2 = 28
            int[] r2 = new int[]{r2}
            r3 = 0
            java.lang.String[] r4 = new java.lang.String[r3]
            java.lang.String r3 = "Big5"
            r18 = r1
            r1 = 19
            r0.<init>(r3, r1, r2, r4)
            p128fh.c.Big5 = r0
            fh.c r1 = new fh.c
            java.lang.String r2 = "EUC_CN"
            java.lang.String r3 = "GBK"
            java.lang.String r4 = "GB2312"
            java.lang.String[] r2 = new java.lang.String[]{r4, r2, r3}
            java.lang.String r3 = "GB18030"
            r4 = 29
            r27 = r0
            r0 = 20
            r1.<init>(r3, r0, r4, r2)
            p128fh.c.GB18030 = r1
            fh.c r0 = new fh.c
            java.lang.String r2 = "EUC-KR"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            java.lang.String r3 = "EUC_KR"
            r4 = 30
            r19 = r1
            r1 = 21
            r0.<init>(r3, r1, r4, r2)
            p128fh.c.EUC_KR = r0
            r21 = r19
            r1 = r20
            r2 = r22
            r3 = r24
            r4 = r25
            r20 = r27
            r23 = 0
            r22 = r0
            r19 = r18
            r18 = r16
            r16 = r17
            r17 = r26
            fh.c[] r0 = new p128fh.c[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22}
            p128fh.c.$VALUES = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            p128fh.c.VALUE_TO_ECI = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            p128fh.c.NAME_TO_ECI = r0
            fh.c[] r0 = values()
            int r1 = r0.length
            r3 = r23
        L1e4:
            if (r3 >= r1) goto L21a
            r2 = r0[r3]
            int[] r4 = r2.values
            int r5 = r4.length
            r6 = r23
        L1ed:
            if (r6 >= r5) goto L1fd
            r7 = r4[r6]
            java.util.Map<java.lang.Integer, fh.c> r8 = p128fh.c.VALUE_TO_ECI
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r8.put(r7, r2)
            int r6 = r6 + 1
            goto L1ed
        L1fd:
            java.util.Map<java.lang.String, fh.c> r4 = p128fh.c.NAME_TO_ECI
            java.lang.String r5 = r2.name()
            r4.put(r5, r2)
            java.lang.String[] r4 = r2.otherEncodingNames
            int r5 = r4.length
            r6 = r23
        L20b:
            if (r6 >= r5) goto L217
            r7 = r4[r6]
            java.util.Map<java.lang.String, fh.c> r8 = p128fh.c.NAME_TO_ECI
            r8.put(r7, r2)
            int r6 = r6 + 1
            goto L20b
        L217:
            int r3 = r3 + 1
            goto L1e4
        L21a:
            return
    }

    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public c(java.lang.String r1, int r2, int r3, java.lang.String... r4) {
            r0 = this;
            r0.<init>(r1, r2)
            int[] r1 = new int[]{r3}
            r0.values = r1
            r0.otherEncodingNames = r4
            return
    }

    public c(java.lang.String r1, int r2, int[] r3, java.lang.String... r4) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.values = r3
            r0.otherEncodingNames = r4
            return
    }

    public static p128fh.c a(java.nio.charset.Charset r1) {
            java.util.Map<java.lang.String, fh.c> r0 = p128fh.c.NAME_TO_ECI
            java.lang.String r1 = r1.name()
            java.lang.Object r1 = r0.get(r1)
            fh.c r1 = (p128fh.c) r1
            return r1
    }

    public static p128fh.c e(java.lang.String r1) {
            java.util.Map<java.lang.String, fh.c> r0 = p128fh.c.NAME_TO_ECI
            java.lang.Object r1 = r0.get(r1)
            fh.c r1 = (p128fh.c) r1
            return r1
    }

    public static p128fh.c valueOf(java.lang.String r1) {
            java.lang.Class<fh.c> r0 = p128fh.c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            fh.c r1 = (p128fh.c) r1
            return r1
    }

    public static p128fh.c[] values() {
            fh.c[] r0 = p128fh.c.$VALUES
            java.lang.Object r0 = r0.clone()
            fh.c[] r0 = (p128fh.c[]) r0
            return r0
    }

    public final int g() {
            r1 = this;
            int[] r1 = r1.values
            r0 = 0
            r1 = r1[r0]
            return r1
    }
}
