package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum k extends java.lang.Enum<com.fasterxml.jackson.core.k> {
    private static final /* synthetic */ com.fasterxml.jackson.core.k[] $VALUES = null;
    public static final com.fasterxml.jackson.core.k END_ARRAY = null;
    public static final com.fasterxml.jackson.core.k END_OBJECT = null;
    public static final com.fasterxml.jackson.core.k FIELD_NAME = null;
    public static final com.fasterxml.jackson.core.k NOT_AVAILABLE = null;
    public static final com.fasterxml.jackson.core.k START_ARRAY = null;
    public static final com.fasterxml.jackson.core.k START_OBJECT = null;
    public static final com.fasterxml.jackson.core.k VALUE_EMBEDDED_OBJECT = null;
    public static final com.fasterxml.jackson.core.k VALUE_FALSE = null;
    public static final com.fasterxml.jackson.core.k VALUE_NULL = null;
    public static final com.fasterxml.jackson.core.k VALUE_NUMBER_FLOAT = null;
    public static final com.fasterxml.jackson.core.k VALUE_NUMBER_INT = null;
    public static final com.fasterxml.jackson.core.k VALUE_STRING = null;
    public static final com.fasterxml.jackson.core.k VALUE_TRUE = null;
    final int _id;
    final boolean _isBoolean;
    final boolean _isNumber;
    final boolean _isScalar;
    final boolean _isStructEnd;
    final boolean _isStructStart;
    final java.lang.String _serialized;
    final byte[] _serializedBytes;
    final char[] _serializedChars;

    static {
            com.fasterxml.jackson.core.k r0 = new com.fasterxml.jackson.core.k
            r1 = -1
            java.lang.String r2 = "NOT_AVAILABLE"
            r3 = 0
            r4 = 0
            r0.<init>(r3, r1, r2, r4)
            com.fasterxml.jackson.core.k.NOT_AVAILABLE = r0
            com.fasterxml.jackson.core.k r1 = new com.fasterxml.jackson.core.k
            r2 = 1
            java.lang.String r3 = "{"
            java.lang.String r5 = "START_OBJECT"
            r1.<init>(r2, r2, r5, r3)
            com.fasterxml.jackson.core.k.START_OBJECT = r1
            com.fasterxml.jackson.core.k r2 = new com.fasterxml.jackson.core.k
            r3 = 2
            java.lang.String r5 = "}"
            java.lang.String r6 = "END_OBJECT"
            r2.<init>(r3, r3, r6, r5)
            com.fasterxml.jackson.core.k.END_OBJECT = r2
            com.fasterxml.jackson.core.k r3 = new com.fasterxml.jackson.core.k
            r5 = 3
            java.lang.String r6 = "["
            java.lang.String r7 = "START_ARRAY"
            r3.<init>(r5, r5, r7, r6)
            com.fasterxml.jackson.core.k.START_ARRAY = r3
            com.fasterxml.jackson.core.k r5 = new com.fasterxml.jackson.core.k
            r6 = 4
            java.lang.String r7 = "]"
            java.lang.String r8 = "END_ARRAY"
            r5.<init>(r6, r6, r8, r7)
            com.fasterxml.jackson.core.k.END_ARRAY = r5
            r6 = r5
            com.fasterxml.jackson.core.k r5 = new com.fasterxml.jackson.core.k
            java.lang.String r7 = "FIELD_NAME"
            r8 = 5
            r5.<init>(r8, r8, r7, r4)
            com.fasterxml.jackson.core.k.FIELD_NAME = r5
            r7 = r6
            com.fasterxml.jackson.core.k r6 = new com.fasterxml.jackson.core.k
            java.lang.String r8 = "VALUE_EMBEDDED_OBJECT"
            r9 = 6
            r10 = 12
            r6.<init>(r9, r10, r8, r4)
            com.fasterxml.jackson.core.k.VALUE_EMBEDDED_OBJECT = r6
            r8 = r7
            com.fasterxml.jackson.core.k r7 = new com.fasterxml.jackson.core.k
            java.lang.String r11 = "VALUE_STRING"
            r12 = 7
            r7.<init>(r12, r9, r11, r4)
            com.fasterxml.jackson.core.k.VALUE_STRING = r7
            r9 = r8
            com.fasterxml.jackson.core.k r8 = new com.fasterxml.jackson.core.k
            java.lang.String r11 = "VALUE_NUMBER_INT"
            r13 = 8
            r8.<init>(r13, r12, r11, r4)
            com.fasterxml.jackson.core.k.VALUE_NUMBER_INT = r8
            r11 = r9
            com.fasterxml.jackson.core.k r9 = new com.fasterxml.jackson.core.k
            java.lang.String r12 = "VALUE_NUMBER_FLOAT"
            r14 = 9
            r9.<init>(r14, r13, r12, r4)
            com.fasterxml.jackson.core.k.VALUE_NUMBER_FLOAT = r9
            com.fasterxml.jackson.core.k r4 = new com.fasterxml.jackson.core.k
            java.lang.String r12 = "true"
            java.lang.String r13 = "VALUE_TRUE"
            r15 = 10
            r4.<init>(r15, r14, r13, r12)
            com.fasterxml.jackson.core.k.VALUE_TRUE = r4
            r12 = r4
            r4 = r11
            com.fasterxml.jackson.core.k r11 = new com.fasterxml.jackson.core.k
            java.lang.String r13 = "false"
            java.lang.String r14 = "VALUE_FALSE"
            r10 = 11
            r11.<init>(r10, r15, r14, r13)
            com.fasterxml.jackson.core.k.VALUE_FALSE = r11
            r13 = r12
            com.fasterxml.jackson.core.k r12 = new com.fasterxml.jackson.core.k
            java.lang.String r14 = "VALUE_NULL"
            java.lang.String r15 = "null"
            r16 = r0
            r0 = 12
            r12.<init>(r0, r10, r14, r15)
            com.fasterxml.jackson.core.k.VALUE_NULL = r12
            r10 = r13
            r0 = r16
            com.fasterxml.jackson.core.k[] r0 = new com.fasterxml.jackson.core.k[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
            com.fasterxml.jackson.core.k.$VALUES = r0
            return
    }

    public k(int r3, int r4, java.lang.String r5, java.lang.String r6) {
            r2 = this;
            r2.<init>(r5, r3)
            r3 = 0
            if (r6 != 0) goto Le
            r5 = 0
            r2._serialized = r5
            r2._serializedChars = r5
            r2._serializedBytes = r5
            goto L2a
        Le:
            r2._serialized = r6
            char[] r5 = r6.toCharArray()
            r2._serializedChars = r5
            int r5 = r5.length
            byte[] r6 = new byte[r5]
            r2._serializedBytes = r6
            r6 = r3
        L1c:
            if (r6 >= r5) goto L2a
            byte[] r0 = r2._serializedBytes
            char[] r1 = r2._serializedChars
            char r1 = r1[r6]
            byte r1 = (byte) r1
            r0[r6] = r1
            int r6 = r6 + 1
            goto L1c
        L2a:
            r2._id = r4
            r5 = 10
            r6 = 1
            if (r4 == r5) goto L38
            r5 = 9
            if (r4 != r5) goto L36
            goto L38
        L36:
            r5 = r3
            goto L39
        L38:
            r5 = r6
        L39:
            r2._isBoolean = r5
            r5 = 7
            if (r4 == r5) goto L45
            r5 = 8
            if (r4 != r5) goto L43
            goto L45
        L43:
            r5 = r3
            goto L46
        L45:
            r5 = r6
        L46:
            r2._isNumber = r5
            if (r4 == r6) goto L50
            r5 = 3
            if (r4 != r5) goto L4e
            goto L50
        L4e:
            r5 = r3
            goto L51
        L50:
            r5 = r6
        L51:
            r2._isStructStart = r5
            r0 = 2
            if (r4 == r0) goto L5c
            r0 = 4
            if (r4 != r0) goto L5a
            goto L5c
        L5a:
            r0 = r3
            goto L5d
        L5c:
            r0 = r6
        L5d:
            r2._isStructEnd = r0
            if (r5 != 0) goto L6a
            if (r0 != 0) goto L6a
            r5 = 5
            if (r4 == r5) goto L6a
            r5 = -1
            if (r4 == r5) goto L6a
            r3 = r6
        L6a:
            r2._isScalar = r3
            return
    }

    public static com.fasterxml.jackson.core.k valueOf(java.lang.String r1) {
            java.lang.Class<com.fasterxml.jackson.core.k> r0 = com.fasterxml.jackson.core.k.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.fasterxml.jackson.core.k r1 = (com.fasterxml.jackson.core.k) r1
            return r1
    }

    public static com.fasterxml.jackson.core.k[] values() {
            com.fasterxml.jackson.core.k[] r0 = com.fasterxml.jackson.core.k.$VALUES
            java.lang.Object r0 = r0.clone()
            com.fasterxml.jackson.core.k[] r0 = (com.fasterxml.jackson.core.k[]) r0
            return r0
    }
}
