package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum A extends java.lang.Enum<androidx.datastore.preferences.protobuf.A> {
    private static final /* synthetic */ androidx.datastore.preferences.protobuf.A[] $VALUES = null;
    public static final androidx.datastore.preferences.protobuf.A BOOLEAN = null;
    public static final androidx.datastore.preferences.protobuf.A BYTE_STRING = null;
    public static final androidx.datastore.preferences.protobuf.A DOUBLE = null;
    public static final androidx.datastore.preferences.protobuf.A ENUM = null;
    public static final androidx.datastore.preferences.protobuf.A FLOAT = null;
    public static final androidx.datastore.preferences.protobuf.A INT = null;
    public static final androidx.datastore.preferences.protobuf.A LONG = null;
    public static final androidx.datastore.preferences.protobuf.A MESSAGE = null;
    public static final androidx.datastore.preferences.protobuf.A STRING = null;
    public static final androidx.datastore.preferences.protobuf.A VOID = null;
    private final java.lang.Class<?> boxedType;
    private final java.lang.Object defaultDefault;
    private final java.lang.Class<?> type;

    static {
            androidx.datastore.preferences.protobuf.A r0 = new androidx.datastore.preferences.protobuf.A
            r2 = 0
            java.lang.Class<java.lang.Void> r3 = java.lang.Void.class
            java.lang.String r1 = "VOID"
            java.lang.Class<java.lang.Void> r4 = java.lang.Void.class
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.datastore.preferences.protobuf.A.VOID = r0
            androidx.datastore.preferences.protobuf.A r1 = new androidx.datastore.preferences.protobuf.A
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            java.lang.Class<java.lang.Integer> r5 = java.lang.Integer.class
            java.lang.String r2 = "INT"
            r3 = 1
            java.lang.Class r4 = java.lang.Integer.TYPE
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.datastore.preferences.protobuf.A.INT = r1
            androidx.datastore.preferences.protobuf.A r2 = new androidx.datastore.preferences.protobuf.A
            r5 = 0
            java.lang.Long r10 = java.lang.Long.valueOf(r5)
            java.lang.Class r8 = java.lang.Long.TYPE
            java.lang.Class<java.lang.Long> r9 = java.lang.Long.class
            java.lang.String r6 = "LONG"
            r7 = 2
            r5 = r2
            r5.<init>(r6, r7, r8, r9, r10)
            androidx.datastore.preferences.protobuf.A.LONG = r2
            androidx.datastore.preferences.protobuf.A r3 = new androidx.datastore.preferences.protobuf.A
            r5 = 0
            java.lang.Float r10 = java.lang.Float.valueOf(r5)
            java.lang.Class r8 = java.lang.Float.TYPE
            java.lang.Class<java.lang.Float> r9 = java.lang.Float.class
            java.lang.String r6 = "FLOAT"
            r7 = 3
            r5 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            androidx.datastore.preferences.protobuf.A.FLOAT = r3
            androidx.datastore.preferences.protobuf.A r5 = new androidx.datastore.preferences.protobuf.A
            r6 = 0
            java.lang.Double r10 = java.lang.Double.valueOf(r6)
            java.lang.Class r8 = java.lang.Double.TYPE
            java.lang.Class<java.lang.Double> r9 = java.lang.Double.class
            java.lang.String r6 = "DOUBLE"
            r7 = 4
            r5.<init>(r6, r7, r8, r9, r10)
            androidx.datastore.preferences.protobuf.A.DOUBLE = r5
            androidx.datastore.preferences.protobuf.A r6 = new androidx.datastore.preferences.protobuf.A
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            java.lang.Class r9 = java.lang.Boolean.TYPE
            java.lang.Class<java.lang.Boolean> r10 = java.lang.Boolean.class
            java.lang.String r7 = "BOOLEAN"
            r8 = 5
            r6.<init>(r7, r8, r9, r10, r11)
            androidx.datastore.preferences.protobuf.A.BOOLEAN = r6
            androidx.datastore.preferences.protobuf.A r7 = new androidx.datastore.preferences.protobuf.A
            r9 = 6
            java.lang.Class<java.lang.String> r10 = java.lang.String.class
            java.lang.String r8 = "STRING"
            java.lang.Class<java.lang.String> r11 = java.lang.String.class
            java.lang.String r12 = ""
            r7.<init>(r8, r9, r10, r11, r12)
            r13 = r7
            androidx.datastore.preferences.protobuf.A.STRING = r13
            androidx.datastore.preferences.protobuf.A r7 = new androidx.datastore.preferences.protobuf.A
            androidx.datastore.preferences.protobuf.h$f r12 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b
            java.lang.Class<androidx.datastore.preferences.protobuf.h> r10 = androidx.datastore.preferences.protobuf.AbstractC2835h.class
            java.lang.Class<androidx.datastore.preferences.protobuf.h> r11 = androidx.datastore.preferences.protobuf.AbstractC2835h.class
            java.lang.String r8 = "BYTE_STRING"
            r9 = 7
            r7.<init>(r8, r9, r10, r11, r12)
            r14 = r7
            androidx.datastore.preferences.protobuf.A.BYTE_STRING = r14
            androidx.datastore.preferences.protobuf.A r7 = new androidx.datastore.preferences.protobuf.A
            java.lang.String r8 = "ENUM"
            r9 = 8
            java.lang.Class<java.lang.Integer> r11 = java.lang.Integer.class
            r12 = 0
            r10 = r4
            r7.<init>(r8, r9, r10, r11, r12)
            androidx.datastore.preferences.protobuf.A.ENUM = r7
            androidx.datastore.preferences.protobuf.A r9 = new androidx.datastore.preferences.protobuf.A
            r17 = 9
            java.lang.Class<java.lang.Object> r18 = java.lang.Object.class
            java.lang.String r16 = "MESSAGE"
            java.lang.Class<java.lang.Object> r19 = java.lang.Object.class
            r20 = 0
            r15 = r9
            r15.<init>(r16, r17, r18, r19, r20)
            androidx.datastore.preferences.protobuf.A.MESSAGE = r9
            r4 = r5
            r5 = r6
            r8 = r7
            r6 = r13
            r7 = r14
            androidx.datastore.preferences.protobuf.A[] r0 = new androidx.datastore.preferences.protobuf.A[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
            androidx.datastore.preferences.protobuf.A.$VALUES = r0
            return
    }

    public A(java.lang.String r1, int r2, java.lang.Class r3, java.lang.Class r4, java.io.Serializable r5) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.type = r3
            r0.boxedType = r4
            r0.defaultDefault = r5
            return
    }

    public static androidx.datastore.preferences.protobuf.A valueOf(java.lang.String r1) {
            java.lang.Class<androidx.datastore.preferences.protobuf.A> r0 = androidx.datastore.preferences.protobuf.A.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.datastore.preferences.protobuf.A r1 = (androidx.datastore.preferences.protobuf.A) r1
            return r1
    }

    public static androidx.datastore.preferences.protobuf.A[] values() {
            androidx.datastore.preferences.protobuf.A[] r0 = androidx.datastore.preferences.protobuf.A.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.datastore.preferences.protobuf.A[] r0 = (androidx.datastore.preferences.protobuf.A[]) r0
            return r0
    }

    public final java.lang.Class<?> a() {
            r0 = this;
            java.lang.Class<?> r0 = r0.boxedType
            return r0
    }
}
