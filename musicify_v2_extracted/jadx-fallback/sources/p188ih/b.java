package p188ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum b extends java.lang.Enum<p188ih.b> {
    private static final /* synthetic */ p188ih.b[] $VALUES = null;
    public static final p188ih.b ALPHANUMERIC = null;
    public static final p188ih.b BYTE = null;
    public static final p188ih.b ECI = null;
    public static final p188ih.b FNC1_FIRST_POSITION = null;
    public static final p188ih.b FNC1_SECOND_POSITION = null;
    public static final p188ih.b HANZI = null;
    public static final p188ih.b KANJI = null;
    public static final p188ih.b NUMERIC = null;
    public static final p188ih.b STRUCTURED_APPEND = null;
    public static final p188ih.b TERMINATOR = null;
    private final int bits;
    private final int[] characterCountBitsForVersions;

    static {
            ih.b r0 = new ih.b
            r1 = 0
            int[] r2 = new int[]{r1, r1, r1}
            java.lang.String r3 = "TERMINATOR"
            r0.<init>(r3, r1, r2, r1)
            p188ih.b.TERMINATOR = r0
            ih.b r2 = new ih.b
            r3 = 14
            r4 = 10
            r5 = 12
            int[] r3 = new int[]{r4, r5, r3}
            java.lang.String r6 = "NUMERIC"
            r7 = 1
            r2.<init>(r6, r7, r3, r7)
            p188ih.b.NUMERIC = r2
            r3 = r2
            ih.b r2 = new ih.b
            r6 = 9
            r7 = 11
            r8 = 13
            int[] r7 = new int[]{r6, r7, r8}
            java.lang.String r9 = "ALPHANUMERIC"
            r10 = 2
            r2.<init>(r9, r10, r7, r10)
            p188ih.b.ALPHANUMERIC = r2
            r7 = r3
            ih.b r3 = new ih.b
            r9 = 3
            int[] r10 = new int[]{r1, r1, r1}
            java.lang.String r11 = "STRUCTURED_APPEND"
            r3.<init>(r11, r9, r10, r9)
            p188ih.b.STRUCTURED_APPEND = r3
            ih.b r9 = new ih.b
            r10 = 16
            r11 = 8
            int[] r10 = new int[]{r11, r10, r10}
            java.lang.String r12 = "BYTE"
            r13 = 4
            r9.<init>(r12, r13, r10, r13)
            p188ih.b.BYTE = r9
            ih.b r10 = new ih.b
            int[] r12 = new int[]{r1, r1, r1}
            java.lang.String r13 = "ECI"
            r14 = 5
            r15 = 7
            r10.<init>(r13, r14, r12, r15)
            p188ih.b.ECI = r10
            ih.b r12 = new ih.b
            r13 = 6
            int[] r8 = new int[]{r11, r4, r5}
            java.lang.String r4 = "KANJI"
            r12.<init>(r4, r13, r8, r11)
            p188ih.b.KANJI = r12
            r4 = r7
            ih.b r7 = new ih.b
            java.lang.String r8 = "FNC1_FIRST_POSITION"
            int[] r13 = new int[]{r1, r1, r1}
            r7.<init>(r8, r15, r13, r14)
            p188ih.b.FNC1_FIRST_POSITION = r7
            ih.b r8 = new ih.b
            java.lang.String r13 = "FNC1_SECOND_POSITION"
            int[] r1 = new int[]{r1, r1, r1}
            r8.<init>(r13, r11, r1, r6)
            p188ih.b.FNC1_SECOND_POSITION = r8
            r1 = r4
            r4 = r9
            ih.b r9 = new ih.b
            java.lang.String r13 = "HANZI"
            r14 = 10
            int[] r5 = new int[]{r11, r14, r5}
            r11 = 13
            r9.<init>(r13, r6, r5, r11)
            p188ih.b.HANZI = r9
            r5 = r10
            r6 = r12
            ih.b[] r0 = new p188ih.b[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
            p188ih.b.$VALUES = r0
            return
    }

    public b(java.lang.String r1, int r2, int[] r3, int r4) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.characterCountBitsForVersions = r3
            r0.bits = r4
            return
    }

    public static p188ih.b valueOf(java.lang.String r1) {
            java.lang.Class<ih.b> r0 = p188ih.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ih.b r1 = (p188ih.b) r1
            return r1
    }

    public static p188ih.b[] values() {
            ih.b[] r0 = p188ih.b.$VALUES
            java.lang.Object r0 = r0.clone()
            ih.b[] r0 = (p188ih.b[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.bits
            return r0
    }

    public final int e(p188ih.c r2) {
            r1 = this;
            int r2 = r2.f59892a
            r0 = 9
            if (r2 > r0) goto L8
            r2 = 0
            goto Lf
        L8:
            r0 = 26
            if (r2 > r0) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 2
        Lf:
            int[] r1 = r1.characterCountBitsForVersions
            r1 = r1[r2]
            return r1
    }
}
