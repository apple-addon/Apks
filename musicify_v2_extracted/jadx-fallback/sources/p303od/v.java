package p303od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum v extends java.lang.Enum<p303od.v> implements p342qd.b {
    private static final /* synthetic */ p303od.v[] $VALUES = null;
    public static final p303od.v CLOSE_CLOSEABLE = null;
    public static final p303od.v EAGER_SERIALIZER_FETCH = null;
    public static final p303od.v FAIL_ON_EMPTY_BEANS = null;
    public static final p303od.v FAIL_ON_SELF_REFERENCES = null;
    public static final p303od.v FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS = null;
    public static final p303od.v FLUSH_AFTER_WRITE_VALUE = null;
    public static final p303od.v INDENT_OUTPUT = null;
    public static final p303od.v ORDER_MAP_ENTRIES_BY_KEYS = null;
    public static final p303od.v USE_EQUALITY_FOR_OBJECT_ID = null;
    public static final p303od.v WRAP_EXCEPTIONS = null;
    public static final p303od.v WRAP_ROOT_VALUE = null;

    @java.lang.Deprecated
    public static final p303od.v WRITE_BIGDECIMAL_AS_PLAIN = null;
    public static final p303od.v WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS = null;
    public static final p303od.v WRITE_DATES_AS_TIMESTAMPS = null;
    public static final p303od.v WRITE_DATES_WITH_ZONE_ID = null;
    public static final p303od.v WRITE_DATE_KEYS_AS_TIMESTAMPS = null;
    public static final p303od.v WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS = null;
    public static final p303od.v WRITE_DURATIONS_AS_TIMESTAMPS = null;

    @java.lang.Deprecated
    public static final p303od.v WRITE_EMPTY_JSON_ARRAYS = null;
    public static final p303od.v WRITE_ENUMS_USING_INDEX = null;
    public static final p303od.v WRITE_ENUMS_USING_TO_STRING = null;

    @java.lang.Deprecated
    public static final p303od.v WRITE_NULL_MAP_VALUES = null;
    public static final p303od.v WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED = null;
    private final boolean _defaultState;
    private final int _mask;

    static {
            od.v r1 = new od.v
            java.lang.String r0 = "WRAP_ROOT_VALUE"
            r2 = 0
            r1.<init>(r0, r2, r2)
            p303od.v.WRAP_ROOT_VALUE = r1
            od.v r0 = new od.v
            java.lang.String r3 = "INDENT_OUTPUT"
            r4 = 1
            r0.<init>(r3, r4, r2)
            p303od.v.INDENT_OUTPUT = r0
            od.v r3 = new od.v
            java.lang.String r5 = "FAIL_ON_EMPTY_BEANS"
            r6 = 2
            r3.<init>(r5, r6, r4)
            p303od.v.FAIL_ON_EMPTY_BEANS = r3
            od.v r5 = new od.v
            java.lang.String r6 = "FAIL_ON_SELF_REFERENCES"
            r7 = 3
            r5.<init>(r6, r7, r4)
            p303od.v.FAIL_ON_SELF_REFERENCES = r5
            r6 = r5
            od.v r5 = new od.v
            java.lang.String r7 = "WRAP_EXCEPTIONS"
            r8 = 4
            r5.<init>(r7, r8, r4)
            p303od.v.WRAP_EXCEPTIONS = r5
            r7 = r6
            od.v r6 = new od.v
            java.lang.String r8 = "FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS"
            r9 = 5
            r6.<init>(r8, r9, r4)
            p303od.v.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS = r6
            r8 = r7
            od.v r7 = new od.v
            java.lang.String r9 = "CLOSE_CLOSEABLE"
            r10 = 6
            r7.<init>(r9, r10, r2)
            p303od.v.CLOSE_CLOSEABLE = r7
            r9 = r8
            od.v r8 = new od.v
            java.lang.String r10 = "FLUSH_AFTER_WRITE_VALUE"
            r11 = 7
            r8.<init>(r10, r11, r4)
            p303od.v.FLUSH_AFTER_WRITE_VALUE = r8
            r10 = r9
            od.v r9 = new od.v
            java.lang.String r11 = "WRITE_DATES_AS_TIMESTAMPS"
            r12 = 8
            r9.<init>(r11, r12, r4)
            p303od.v.WRITE_DATES_AS_TIMESTAMPS = r9
            r11 = r10
            od.v r10 = new od.v
            java.lang.String r12 = "WRITE_DATE_KEYS_AS_TIMESTAMPS"
            r13 = 9
            r10.<init>(r12, r13, r2)
            p303od.v.WRITE_DATE_KEYS_AS_TIMESTAMPS = r10
            r12 = r11
            od.v r11 = new od.v
            java.lang.String r13 = "WRITE_DATES_WITH_ZONE_ID"
            r14 = 10
            r11.<init>(r13, r14, r2)
            p303od.v.WRITE_DATES_WITH_ZONE_ID = r11
            r13 = r12
            od.v r12 = new od.v
            java.lang.String r14 = "WRITE_DURATIONS_AS_TIMESTAMPS"
            r15 = 11
            r12.<init>(r14, r15, r4)
            p303od.v.WRITE_DURATIONS_AS_TIMESTAMPS = r12
            r14 = r13
            od.v r13 = new od.v
            java.lang.String r15 = "WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS"
            r4 = 12
            r13.<init>(r15, r4, r2)
            p303od.v.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS = r13
            r4 = r14
            od.v r14 = new od.v
            java.lang.String r15 = "WRITE_ENUMS_USING_TO_STRING"
            r17 = r0
            r0 = 13
            r14.<init>(r15, r0, r2)
            p303od.v.WRITE_ENUMS_USING_TO_STRING = r14
            od.v r15 = new od.v
            java.lang.String r0 = "WRITE_ENUMS_USING_INDEX"
            r18 = r1
            r1 = 14
            r15.<init>(r0, r1, r2)
            p303od.v.WRITE_ENUMS_USING_INDEX = r15
            od.v r0 = new od.v
            java.lang.String r1 = "WRITE_NULL_MAP_VALUES"
            r2 = 15
            r20 = r3
            r3 = 1
            r0.<init>(r1, r2, r3)
            p303od.v.WRITE_NULL_MAP_VALUES = r0
            od.v r1 = new od.v
            java.lang.String r2 = "WRITE_EMPTY_JSON_ARRAYS"
            r21 = r0
            r0 = 16
            r1.<init>(r2, r0, r3)
            p303od.v.WRITE_EMPTY_JSON_ARRAYS = r1
            od.v r0 = new od.v
            java.lang.String r2 = "WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED"
            r3 = 17
            r22 = r1
            r1 = 0
            r0.<init>(r2, r3, r1)
            p303od.v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED = r0
            od.v r2 = new od.v
            java.lang.String r3 = "WRITE_BIGDECIMAL_AS_PLAIN"
            r19 = r0
            r0 = 18
            r2.<init>(r3, r0, r1)
            p303od.v.WRITE_BIGDECIMAL_AS_PLAIN = r2
            od.v r0 = new od.v
            java.lang.String r3 = "WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS"
            r1 = 19
            r24 = r2
            r2 = 1
            r0.<init>(r3, r1, r2)
            p303od.v.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS = r0
            od.v r1 = new od.v
            java.lang.String r3 = "ORDER_MAP_ENTRIES_BY_KEYS"
            r2 = 20
            r25 = r0
            r0 = 0
            r1.<init>(r3, r2, r0)
            p303od.v.ORDER_MAP_ENTRIES_BY_KEYS = r1
            od.v r2 = new od.v
            java.lang.String r3 = "EAGER_SERIALIZER_FETCH"
            r0 = 21
            r26 = r1
            r1 = 1
            r2.<init>(r3, r0, r1)
            p303od.v.EAGER_SERIALIZER_FETCH = r2
            od.v r0 = new od.v
            java.lang.String r1 = "USE_EQUALITY_FOR_OBJECT_ID"
            r3 = 22
            r16 = r2
            r2 = 0
            r0.<init>(r1, r3, r2)
            p303od.v.USE_EQUALITY_FOR_OBJECT_ID = r0
            r23 = r0
            r2 = r17
            r1 = r18
            r18 = r19
            r3 = r20
            r17 = r22
            r19 = r24
            r20 = r25
            r22 = r16
            r16 = r21
            r21 = r26
            od.v[] r0 = new p303od.v[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23}
            p303od.v.$VALUES = r0
            return
    }

    public v(java.lang.String r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0._defaultState = r3
            r1 = 1
            int r2 = r0.ordinal()
            int r1 = r1 << r2
            r0._mask = r1
            return
    }

    public static p303od.v valueOf(java.lang.String r1) {
            java.lang.Class<od.v> r0 = p303od.v.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            od.v r1 = (p303od.v) r1
            return r1
    }

    public static p303od.v[] values() {
            od.v[] r0 = p303od.v.$VALUES
            java.lang.Object r0 = r0.clone()
            od.v[] r0 = (p303od.v[]) r0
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

    public final boolean g(int r1) {
            r0 = this;
            int r0 = r0._mask
            r0 = r0 & r1
            if (r0 == 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }
}
