package wj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum b extends java.lang.Enum<wj.b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ wj.b[] $VALUES = null;
    public static final wj.b ERROR_CLASS = null;
    public static final wj.b ERROR_FUNCTION = null;
    public static final wj.b ERROR_MODULE = null;
    public static final wj.b ERROR_PROPERTY = null;
    public static final wj.b ERROR_SCOPE = null;
    public static final wj.b ERROR_TYPE = null;
    public static final wj.b PARENT_OF_ERROR_SCOPE = null;
    private final java.lang.String debugText;

    static {
            wj.b r0 = new wj.b
            java.lang.String r1 = "<Error class: %s>"
            java.lang.String r2 = "ERROR_CLASS"
            r3 = 0
            r0.<init>(r2, r3, r1)
            wj.b.ERROR_CLASS = r0
            wj.b r1 = new wj.b
            java.lang.String r2 = "<Error function>"
            java.lang.String r3 = "ERROR_FUNCTION"
            r4 = 1
            r1.<init>(r3, r4, r2)
            wj.b.ERROR_FUNCTION = r1
            wj.b r2 = new wj.b
            java.lang.String r3 = "<Error scope>"
            java.lang.String r4 = "ERROR_SCOPE"
            r5 = 2
            r2.<init>(r4, r5, r3)
            wj.b.ERROR_SCOPE = r2
            wj.b r3 = new wj.b
            java.lang.String r4 = "<Error module>"
            java.lang.String r5 = "ERROR_MODULE"
            r6 = 3
            r3.<init>(r5, r6, r4)
            wj.b.ERROR_MODULE = r3
            wj.b r4 = new wj.b
            java.lang.String r5 = "<Error property>"
            java.lang.String r6 = "ERROR_PROPERTY"
            r7 = 4
            r4.<init>(r6, r7, r5)
            wj.b.ERROR_PROPERTY = r4
            wj.b r5 = new wj.b
            java.lang.String r6 = "[Error type: %s]"
            java.lang.String r7 = "ERROR_TYPE"
            r8 = 5
            r5.<init>(r7, r8, r6)
            wj.b.ERROR_TYPE = r5
            wj.b r6 = new wj.b
            java.lang.String r7 = "<Fake parent for error lexical scope>"
            java.lang.String r8 = "PARENT_OF_ERROR_SCOPE"
            r9 = 6
            r6.<init>(r8, r9, r7)
            wj.b.PARENT_OF_ERROR_SCOPE = r6
            wj.b[] r0 = new wj.b[]{r0, r1, r2, r3, r4, r5, r6}
            wj.b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            wj.b.$ENTRIES = r0
            return
    }

    public b(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.debugText = r3
            return
    }

    public static wj.b valueOf(java.lang.String r1) {
            java.lang.Class<wj.b> r0 = wj.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            wj.b r1 = (wj.b) r1
            return r1
    }

    public static wj.b[] values() {
            wj.b[] r0 = wj.b.$VALUES
            java.lang.Object r0 = r0.clone()
            wj.b[] r0 = (wj.b[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.debugText
            return r0
    }
}
