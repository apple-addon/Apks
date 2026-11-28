package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum r0 extends java.lang.Enum<androidx.datastore.preferences.protobuf.r0> {
    private static final /* synthetic */ androidx.datastore.preferences.protobuf.r0[] $VALUES = null;
    public static final androidx.datastore.preferences.protobuf.r0 BOOLEAN = null;
    public static final androidx.datastore.preferences.protobuf.r0 BYTE_STRING = null;
    public static final androidx.datastore.preferences.protobuf.r0 DOUBLE = null;
    public static final androidx.datastore.preferences.protobuf.r0 ENUM = null;
    public static final androidx.datastore.preferences.protobuf.r0 FLOAT = null;
    public static final androidx.datastore.preferences.protobuf.r0 INT = null;
    public static final androidx.datastore.preferences.protobuf.r0 LONG = null;
    public static final androidx.datastore.preferences.protobuf.r0 MESSAGE = null;
    public static final androidx.datastore.preferences.protobuf.r0 STRING = null;
    private final java.lang.Object defaultDefault;

    static {
            androidx.datastore.preferences.protobuf.r0 r0 = new androidx.datastore.preferences.protobuf.r0
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.String r3 = "INT"
            r0.<init>(r3, r1, r2)
            androidx.datastore.preferences.protobuf.r0.INT = r0
            androidx.datastore.preferences.protobuf.r0 r1 = new androidx.datastore.preferences.protobuf.r0
            r2 = 0
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "LONG"
            r4 = 1
            r1.<init>(r3, r4, r2)
            androidx.datastore.preferences.protobuf.r0.LONG = r1
            androidx.datastore.preferences.protobuf.r0 r2 = new androidx.datastore.preferences.protobuf.r0
            r3 = 0
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.String r4 = "FLOAT"
            r5 = 2
            r2.<init>(r4, r5, r3)
            androidx.datastore.preferences.protobuf.r0.FLOAT = r2
            androidx.datastore.preferences.protobuf.r0 r3 = new androidx.datastore.preferences.protobuf.r0
            r4 = 0
            java.lang.Double r4 = java.lang.Double.valueOf(r4)
            java.lang.String r5 = "DOUBLE"
            r6 = 3
            r3.<init>(r5, r6, r4)
            androidx.datastore.preferences.protobuf.r0.DOUBLE = r3
            androidx.datastore.preferences.protobuf.r0 r4 = new androidx.datastore.preferences.protobuf.r0
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            java.lang.String r6 = "BOOLEAN"
            r7 = 4
            r4.<init>(r6, r7, r5)
            androidx.datastore.preferences.protobuf.r0.BOOLEAN = r4
            androidx.datastore.preferences.protobuf.r0 r5 = new androidx.datastore.preferences.protobuf.r0
            java.lang.String r6 = ""
            java.lang.String r7 = "STRING"
            r8 = 5
            r5.<init>(r7, r8, r6)
            androidx.datastore.preferences.protobuf.r0.STRING = r5
            androidx.datastore.preferences.protobuf.r0 r6 = new androidx.datastore.preferences.protobuf.r0
            androidx.datastore.preferences.protobuf.h$f r7 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b
            java.lang.String r8 = "BYTE_STRING"
            r9 = 6
            r6.<init>(r8, r9, r7)
            androidx.datastore.preferences.protobuf.r0.BYTE_STRING = r6
            androidx.datastore.preferences.protobuf.r0 r7 = new androidx.datastore.preferences.protobuf.r0
            java.lang.String r8 = "ENUM"
            r9 = 7
            r10 = 0
            r7.<init>(r8, r9, r10)
            androidx.datastore.preferences.protobuf.r0.ENUM = r7
            androidx.datastore.preferences.protobuf.r0 r8 = new androidx.datastore.preferences.protobuf.r0
            java.lang.String r9 = "MESSAGE"
            r11 = 8
            r8.<init>(r9, r11, r10)
            androidx.datastore.preferences.protobuf.r0.MESSAGE = r8
            androidx.datastore.preferences.protobuf.r0[] r0 = new androidx.datastore.preferences.protobuf.r0[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
            androidx.datastore.preferences.protobuf.r0.$VALUES = r0
            return
    }

    public r0(java.lang.String r1, int r2, java.io.Serializable r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.defaultDefault = r3
            return
    }

    public static androidx.datastore.preferences.protobuf.r0 valueOf(java.lang.String r1) {
            java.lang.Class<androidx.datastore.preferences.protobuf.r0> r0 = androidx.datastore.preferences.protobuf.r0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.datastore.preferences.protobuf.r0 r1 = (androidx.datastore.preferences.protobuf.r0) r1
            return r1
    }

    public static androidx.datastore.preferences.protobuf.r0[] values() {
            androidx.datastore.preferences.protobuf.r0[] r0 = androidx.datastore.preferences.protobuf.r0.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.datastore.preferences.protobuf.r0[] r0 = (androidx.datastore.preferences.protobuf.r0[]) r0
            return r0
    }
}
