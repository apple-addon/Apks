package p303od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum f extends java.lang.Enum<p303od.f> implements p342qd.b {
    private static final /* synthetic */ p303od.f[] $VALUES = null;
    public static final p303od.f ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT = null;
    public static final p303od.f ACCEPT_EMPTY_STRING_AS_NULL_OBJECT = null;
    public static final p303od.f ACCEPT_FLOAT_AS_INT = null;
    public static final p303od.f ACCEPT_SINGLE_VALUE_AS_ARRAY = null;
    public static final p303od.f ADJUST_DATES_TO_CONTEXT_TIME_ZONE = null;
    public static final p303od.f EAGER_DESERIALIZER_FETCH = null;
    public static final p303od.f FAIL_ON_IGNORED_PROPERTIES = null;
    public static final p303od.f FAIL_ON_INVALID_SUBTYPE = null;
    public static final p303od.f FAIL_ON_MISSING_CREATOR_PROPERTIES = null;
    public static final p303od.f FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY = null;
    public static final p303od.f FAIL_ON_NULL_CREATOR_PROPERTIES = null;
    public static final p303od.f FAIL_ON_NULL_FOR_PRIMITIVES = null;
    public static final p303od.f FAIL_ON_NUMBERS_FOR_ENUMS = null;
    public static final p303od.f FAIL_ON_READING_DUP_TREE_KEY = null;
    public static final p303od.f FAIL_ON_TRAILING_TOKENS = null;
    public static final p303od.f FAIL_ON_UNKNOWN_PROPERTIES = null;
    public static final p303od.f FAIL_ON_UNRESOLVED_OBJECT_IDS = null;
    public static final p303od.f READ_DATE_TIMESTAMPS_AS_NANOSECONDS = null;
    public static final p303od.f READ_ENUMS_USING_TO_STRING = null;
    public static final p303od.f READ_UNKNOWN_ENUM_VALUES_AS_NULL = null;
    public static final p303od.f READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE = null;
    public static final p303od.f UNWRAP_ROOT_VALUE = null;
    public static final p303od.f UNWRAP_SINGLE_VALUE_ARRAYS = null;
    public static final p303od.f USE_BIG_DECIMAL_FOR_FLOATS = null;
    public static final p303od.f USE_BIG_INTEGER_FOR_INTS = null;
    public static final p303od.f USE_JAVA_ARRAY_FOR_JSON_ARRAY = null;
    public static final p303od.f USE_LONG_FOR_INTS = null;
    public static final p303od.f WRAP_EXCEPTIONS = null;
    private final boolean _defaultState;
    private final int _mask;

    static {
            od.f r1 = new od.f
            java.lang.String r0 = "USE_BIG_DECIMAL_FOR_FLOATS"
            r2 = 0
            r1.<init>(r0, r2, r2)
            p303od.f.USE_BIG_DECIMAL_FOR_FLOATS = r1
            od.f r0 = new od.f
            java.lang.String r3 = "USE_BIG_INTEGER_FOR_INTS"
            r4 = 1
            r0.<init>(r3, r4, r2)
            p303od.f.USE_BIG_INTEGER_FOR_INTS = r0
            od.f r3 = new od.f
            java.lang.String r5 = "USE_LONG_FOR_INTS"
            r6 = 2
            r3.<init>(r5, r6, r2)
            p303od.f.USE_LONG_FOR_INTS = r3
            od.f r5 = new od.f
            java.lang.String r6 = "USE_JAVA_ARRAY_FOR_JSON_ARRAY"
            r7 = 3
            r5.<init>(r6, r7, r2)
            p303od.f.USE_JAVA_ARRAY_FOR_JSON_ARRAY = r5
            r6 = r5
            od.f r5 = new od.f
            java.lang.String r7 = "FAIL_ON_UNKNOWN_PROPERTIES"
            r8 = 4
            r5.<init>(r7, r8, r4)
            p303od.f.FAIL_ON_UNKNOWN_PROPERTIES = r5
            r7 = r6
            od.f r6 = new od.f
            java.lang.String r8 = "FAIL_ON_NULL_FOR_PRIMITIVES"
            r9 = 5
            r6.<init>(r8, r9, r2)
            p303od.f.FAIL_ON_NULL_FOR_PRIMITIVES = r6
            r8 = r7
            od.f r7 = new od.f
            java.lang.String r9 = "FAIL_ON_NUMBERS_FOR_ENUMS"
            r10 = 6
            r7.<init>(r9, r10, r2)
            p303od.f.FAIL_ON_NUMBERS_FOR_ENUMS = r7
            r9 = r8
            od.f r8 = new od.f
            java.lang.String r10 = "FAIL_ON_INVALID_SUBTYPE"
            r11 = 7
            r8.<init>(r10, r11, r4)
            p303od.f.FAIL_ON_INVALID_SUBTYPE = r8
            r10 = r9
            od.f r9 = new od.f
            java.lang.String r11 = "FAIL_ON_READING_DUP_TREE_KEY"
            r12 = 8
            r9.<init>(r11, r12, r2)
            p303od.f.FAIL_ON_READING_DUP_TREE_KEY = r9
            r11 = r10
            od.f r10 = new od.f
            java.lang.String r12 = "FAIL_ON_IGNORED_PROPERTIES"
            r13 = 9
            r10.<init>(r12, r13, r2)
            p303od.f.FAIL_ON_IGNORED_PROPERTIES = r10
            r12 = r11
            od.f r11 = new od.f
            java.lang.String r13 = "FAIL_ON_UNRESOLVED_OBJECT_IDS"
            r14 = 10
            r11.<init>(r13, r14, r4)
            p303od.f.FAIL_ON_UNRESOLVED_OBJECT_IDS = r11
            r13 = r12
            od.f r12 = new od.f
            java.lang.String r14 = "FAIL_ON_MISSING_CREATOR_PROPERTIES"
            r15 = 11
            r12.<init>(r14, r15, r2)
            p303od.f.FAIL_ON_MISSING_CREATOR_PROPERTIES = r12
            r14 = r13
            od.f r13 = new od.f
            java.lang.String r15 = "FAIL_ON_NULL_CREATOR_PROPERTIES"
            r4 = 12
            r13.<init>(r15, r4, r2)
            p303od.f.FAIL_ON_NULL_CREATOR_PROPERTIES = r13
            r4 = r14
            od.f r14 = new od.f
            java.lang.String r15 = "FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY"
            r2 = 13
            r18 = r0
            r0 = 1
            r14.<init>(r15, r2, r0)
            p303od.f.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY = r14
            od.f r15 = new od.f
            java.lang.String r2 = "FAIL_ON_TRAILING_TOKENS"
            r0 = 14
            r19 = r1
            r1 = 0
            r15.<init>(r2, r0, r1)
            p303od.f.FAIL_ON_TRAILING_TOKENS = r15
            od.f r0 = new od.f
            java.lang.String r2 = "WRAP_EXCEPTIONS"
            r1 = 15
            r20 = r3
            r3 = 1
            r0.<init>(r2, r1, r3)
            p303od.f.WRAP_EXCEPTIONS = r0
            od.f r1 = new od.f
            java.lang.String r2 = "ACCEPT_SINGLE_VALUE_AS_ARRAY"
            r3 = 16
            r21 = r0
            r0 = 0
            r1.<init>(r2, r3, r0)
            p303od.f.ACCEPT_SINGLE_VALUE_AS_ARRAY = r1
            od.f r2 = new od.f
            java.lang.String r3 = "UNWRAP_SINGLE_VALUE_ARRAYS"
            r17 = r1
            r1 = 17
            r2.<init>(r3, r1, r0)
            p303od.f.UNWRAP_SINGLE_VALUE_ARRAYS = r2
            od.f r1 = new od.f
            java.lang.String r3 = "UNWRAP_ROOT_VALUE"
            r22 = r2
            r2 = 18
            r1.<init>(r3, r2, r0)
            p303od.f.UNWRAP_ROOT_VALUE = r1
            od.f r2 = new od.f
            java.lang.String r3 = "ACCEPT_EMPTY_STRING_AS_NULL_OBJECT"
            r23 = r1
            r1 = 19
            r2.<init>(r3, r1, r0)
            p303od.f.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT = r2
            od.f r1 = new od.f
            java.lang.String r3 = "ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT"
            r24 = r2
            r2 = 20
            r1.<init>(r3, r2, r0)
            p303od.f.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT = r1
            od.f r2 = new od.f
            java.lang.String r3 = "ACCEPT_FLOAT_AS_INT"
            r0 = 21
            r26 = r1
            r1 = 1
            r2.<init>(r3, r0, r1)
            p303od.f.ACCEPT_FLOAT_AS_INT = r2
            od.f r0 = new od.f
            java.lang.String r1 = "READ_ENUMS_USING_TO_STRING"
            r3 = 22
            r27 = r2
            r2 = 0
            r0.<init>(r1, r3, r2)
            p303od.f.READ_ENUMS_USING_TO_STRING = r0
            od.f r1 = new od.f
            java.lang.String r3 = "READ_UNKNOWN_ENUM_VALUES_AS_NULL"
            r25 = r0
            r0 = 23
            r1.<init>(r3, r0, r2)
            p303od.f.READ_UNKNOWN_ENUM_VALUES_AS_NULL = r1
            od.f r0 = new od.f
            java.lang.String r3 = "READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE"
            r28 = r1
            r1 = 24
            r0.<init>(r3, r1, r2)
            p303od.f.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE = r0
            od.f r1 = new od.f
            java.lang.String r2 = "READ_DATE_TIMESTAMPS_AS_NANOSECONDS"
            r3 = 25
            r29 = r0
            r0 = 1
            r1.<init>(r2, r3, r0)
            p303od.f.READ_DATE_TIMESTAMPS_AS_NANOSECONDS = r1
            od.f r2 = new od.f
            java.lang.String r3 = "ADJUST_DATES_TO_CONTEXT_TIME_ZONE"
            r16 = r1
            r1 = 26
            r2.<init>(r3, r1, r0)
            p303od.f.ADJUST_DATES_TO_CONTEXT_TIME_ZONE = r2
            od.f r1 = new od.f
            java.lang.String r3 = "EAGER_DESERIALIZER_FETCH"
            r30 = r2
            r2 = 27
            r1.<init>(r3, r2, r0)
            p303od.f.EAGER_DESERIALIZER_FETCH = r1
            r2 = r26
            r26 = r16
            r16 = r21
            r21 = r2
            r2 = r18
            r3 = r20
            r18 = r22
            r20 = r24
            r22 = r27
            r24 = r28
            r27 = r30
            r28 = r1
            r1 = r19
            r19 = r23
            r23 = r25
            r25 = r29
            od.f[] r0 = new p303od.f[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28}
            p303od.f.$VALUES = r0
            return
    }

    public f(java.lang.String r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0._defaultState = r3
            r1 = 1
            int r2 = r0.ordinal()
            int r1 = r1 << r2
            r0._mask = r1
            return
    }

    public static p303od.f valueOf(java.lang.String r1) {
            java.lang.Class<od.f> r0 = p303od.f.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            od.f r1 = (p303od.f) r1
            return r1
    }

    public static p303od.f[] values() {
            od.f[] r0 = p303od.f.$VALUES
            java.lang.Object r0 = r0.clone()
            od.f[] r0 = (p303od.f[]) r0
            return r0
    }

    @Override // p342qd.b
    public final boolean a() {
            r0 = this;
            boolean r0 = r0._defaultState
            return r0
    }

    @Override // p342qd.b
    public final int e() {
            r0 = this;
            int r0 = r0._mask
            return r0
    }
}
