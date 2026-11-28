package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum x extends java.lang.Enum<p109ej.x> {
    private static final /* synthetic */ p109ej.x[] $VALUES = null;
    public static final p109ej.x BOOL = null;
    public static final p109ej.x BYTES = null;
    public static final p109ej.x DOUBLE = null;
    public static final p109ej.x ENUM = null;
    public static final p109ej.x FIXED32 = null;
    public static final p109ej.x FIXED64 = null;
    public static final p109ej.x FLOAT = null;
    public static final p109ej.x GROUP = null;
    public static final p109ej.x INT32 = null;
    public static final p109ej.x INT64 = null;
    public static final p109ej.x MESSAGE = null;
    public static final p109ej.x SFIXED32 = null;
    public static final p109ej.x SFIXED64 = null;
    public static final p109ej.x SINT32 = null;
    public static final p109ej.x SINT64 = null;
    public static final p109ej.x STRING = null;
    public static final p109ej.x UINT32 = null;
    public static final p109ej.x UINT64 = null;
    private final p109ej.y javaType;
    private final int wireType;

    /* JADX INFO: compiled from: MusicApp */
    public static enum a extends p109ej.x {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static enum b extends p109ej.x {
        @Override // p109ej.x
        public final boolean g() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static enum c extends p109ej.x {
        @Override // p109ej.x
        public final boolean g() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static enum d extends p109ej.x {
        @Override // p109ej.x
        public final boolean g() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    static {
            r9 = 8
            ej.x r10 = new ej.x
            ej.y r11 = p109ej.y.DOUBLE
            java.lang.String r12 = "DOUBLE"
            r13 = 0
            r14 = 1
            r10.<init>(r12, r13, r11, r14)
            p109ej.x.DOUBLE = r10
            ej.x r11 = new ej.x
            ej.y r12 = p109ej.y.FLOAT
            java.lang.String r15 = "FLOAT"
            r0 = 5
            r11.<init>(r15, r14, r12, r0)
            p109ej.x.FLOAT = r11
            ej.x r12 = new ej.x
            ej.y r15 = p109ej.y.LONG
            java.lang.String r1 = "INT64"
            r2 = 2
            r12.<init>(r1, r2, r15, r13)
            p109ej.x.INT64 = r12
            ej.x r1 = new ej.x
            java.lang.String r3 = "UINT64"
            r4 = 3
            r1.<init>(r3, r4, r15, r13)
            p109ej.x.UINT64 = r1
            ej.x r3 = new ej.x
            ej.y r5 = p109ej.y.INT
            java.lang.String r6 = "INT32"
            r7 = 4
            r3.<init>(r6, r7, r5, r13)
            p109ej.x.INT32 = r3
            ej.x r6 = new ej.x
            r24 = r7
            java.lang.String r7 = "FIXED64"
            r6.<init>(r7, r0, r15, r14)
            p109ej.x.FIXED64 = r6
            ej.x r7 = new ej.x
            java.lang.String r14 = "FIXED32"
            r4 = 6
            r7.<init>(r14, r4, r5, r0)
            p109ej.x.FIXED32 = r7
            ej.x r14 = new ej.x
            r27 = r4
            r4 = 7
            ej.y r0 = p109ej.y.BOOLEAN
            java.lang.String r8 = "BOOL"
            r14.<init>(r8, r4, r0, r13)
            p109ej.x.BOOL = r14
            ej.x$a r0 = new ej.x$a
            ej.y r8 = p109ej.y.STRING
            r30 = r4
            java.lang.String r4 = "STRING"
            r0.<init>(r4, r9, r8, r2)
            p109ej.x.STRING = r0
            ej.x$b r4 = new ej.x$b
            ej.y r8 = p109ej.y.MESSAGE
            r31 = r9
            java.lang.String r9 = "GROUP"
            r2 = 9
            r13 = 3
            r4.<init>(r9, r2, r8, r13)
            p109ej.x.GROUP = r4
            ej.x$c r2 = new ej.x$c
            java.lang.String r9 = "MESSAGE"
            r34 = r0
            r0 = 10
            r13 = 2
            r2.<init>(r9, r0, r8, r13)
            p109ej.x.MESSAGE = r2
            ej.x$d r0 = new ej.x$d
            ej.y r8 = p109ej.y.BYTE_STRING
            java.lang.String r9 = "BYTES"
            r35 = r1
            r1 = 11
            r0.<init>(r9, r1, r8, r13)
            p109ej.x.BYTES = r0
            ej.x r1 = new ej.x
            java.lang.String r8 = "UINT32"
            r9 = 0
            r13 = 12
            r1.<init>(r8, r13, r5, r9)
            p109ej.x.UINT32 = r1
            ej.x r8 = new ej.x
            ej.y r13 = p109ej.y.ENUM
            r36 = r0
            java.lang.String r0 = "ENUM"
            r37 = r1
            r1 = 13
            r8.<init>(r0, r1, r13, r9)
            p109ej.x.ENUM = r8
            ej.x r0 = new ej.x
            java.lang.String r1 = "SFIXED32"
            r9 = 5
            r13 = 14
            r0.<init>(r1, r13, r5, r9)
            p109ej.x.SFIXED32 = r0
            ej.x r1 = new ej.x
            java.lang.String r9 = "SFIXED64"
            r38 = r0
            r0 = 15
            r13 = 1
            r1.<init>(r9, r0, r15, r13)
            p109ej.x.SFIXED64 = r1
            ej.x r0 = new ej.x
            java.lang.String r9 = "SINT32"
            r32 = r1
            r1 = 16
            r13 = 0
            r0.<init>(r9, r1, r5, r13)
            p109ej.x.SINT32 = r0
            ej.x r1 = new ej.x
            java.lang.String r5 = "SINT64"
            r9 = 17
            r1.<init>(r5, r9, r15, r13)
            p109ej.x.SINT64 = r1
            r5 = 18
            ej.x[] r5 = new p109ej.x[r5]
            r5[r13] = r10
            r25 = 1
            r5[r25] = r11
            r33 = 2
            r5[r33] = r12
            r26 = 3
            r5[r26] = r35
            r5[r24] = r3
            r28 = 5
            r5[r28] = r6
            r5[r27] = r7
            r5[r30] = r14
            r5[r31] = r34
            r29 = 9
            r5[r29] = r4
            r23 = 10
            r5[r23] = r2
            r22 = 11
            r5[r22] = r36
            r21 = 12
            r5[r21] = r37
            r20 = 13
            r5[r20] = r8
            r19 = 14
            r5[r19] = r38
            r18 = 15
            r5[r18] = r32
            r17 = 16
            r5[r17] = r0
            r16 = 17
            r5[r16] = r1
            p109ej.x.$VALUES = r5
            return
    }

    public x(java.lang.String r1, int r2, p109ej.y r3, int r4) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.javaType = r3
            r0.wireType = r4
            return
    }

    public static p109ej.x valueOf(java.lang.String r1) {
            java.lang.Class<ej.x> r0 = p109ej.x.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ej.x r1 = (p109ej.x) r1
            return r1
    }

    public static p109ej.x[] values() {
            ej.x[] r0 = p109ej.x.$VALUES
            java.lang.Object r0 = r0.clone()
            ej.x[] r0 = (p109ej.x[]) r0
            return r0
    }

    public final p109ej.y a() {
            r0 = this;
            ej.y r0 = r0.javaType
            return r0
    }

    public final int e() {
            r0 = this;
            int r0 = r0.wireType
            return r0
    }

    public boolean g() {
            r0 = this;
            boolean r0 = r0 instanceof ej.x.a
            r0 = r0 ^ 1
            return r0
    }
}
