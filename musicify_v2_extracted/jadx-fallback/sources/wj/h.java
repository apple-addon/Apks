package wj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum h extends java.lang.Enum<wj.h> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ wj.h[] $VALUES = null;
    public static final wj.h CAPTURED_TYPE_SCOPE = null;
    public static final wj.h ERASED_RECEIVER_TYPE_SCOPE = null;
    public static final wj.h ERROR_TYPE_SCOPE = null;
    public static final wj.h INTEGER_LITERAL_TYPE_SCOPE = null;
    public static final wj.h NON_CLASSIFIER_SUPER_TYPE_SCOPE = null;
    public static final wj.h SCOPE_FOR_ABBREVIATION_TYPE = null;
    public static final wj.h SCOPE_FOR_ERROR_CLASS = null;
    public static final wj.h SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE = null;
    public static final wj.h STUB_TYPE_SCOPE = null;
    public static final wj.h UNSUPPORTED_TYPE_SCOPE = null;
    private final java.lang.String debugMessage;

    static {
            wj.h r0 = new wj.h
            java.lang.String r1 = "No member resolution should be done on captured type, it used only during constraint system resolution"
            java.lang.String r2 = "CAPTURED_TYPE_SCOPE"
            r3 = 0
            r0.<init>(r2, r3, r1)
            wj.h.CAPTURED_TYPE_SCOPE = r0
            wj.h r1 = new wj.h
            java.lang.String r2 = "Scope for integer literal type (%s)"
            java.lang.String r3 = "INTEGER_LITERAL_TYPE_SCOPE"
            r4 = 1
            r1.<init>(r3, r4, r2)
            wj.h.INTEGER_LITERAL_TYPE_SCOPE = r1
            wj.h r2 = new wj.h
            java.lang.String r3 = "Error scope for erased receiver type"
            java.lang.String r4 = "ERASED_RECEIVER_TYPE_SCOPE"
            r5 = 2
            r2.<init>(r4, r5, r3)
            wj.h.ERASED_RECEIVER_TYPE_SCOPE = r2
            wj.h r3 = new wj.h
            java.lang.String r4 = "Scope for abbreviation %s"
            java.lang.String r5 = "SCOPE_FOR_ABBREVIATION_TYPE"
            r6 = 3
            r3.<init>(r5, r6, r4)
            wj.h.SCOPE_FOR_ABBREVIATION_TYPE = r3
            wj.h r4 = new wj.h
            java.lang.String r5 = "Scope for stub type %s"
            java.lang.String r6 = "STUB_TYPE_SCOPE"
            r7 = 4
            r4.<init>(r6, r7, r5)
            wj.h.STUB_TYPE_SCOPE = r4
            wj.h r5 = new wj.h
            java.lang.String r6 = "A scope for common supertype which is not a normal classifier"
            java.lang.String r7 = "NON_CLASSIFIER_SUPER_TYPE_SCOPE"
            r8 = 5
            r5.<init>(r7, r8, r6)
            wj.h.NON_CLASSIFIER_SUPER_TYPE_SCOPE = r5
            wj.h r6 = new wj.h
            java.lang.String r7 = "Scope for error type %s"
            java.lang.String r8 = "ERROR_TYPE_SCOPE"
            r9 = 6
            r6.<init>(r8, r9, r7)
            wj.h.ERROR_TYPE_SCOPE = r6
            wj.h r7 = new wj.h
            java.lang.String r8 = "Scope for unsupported type %s"
            java.lang.String r9 = "UNSUPPORTED_TYPE_SCOPE"
            r10 = 7
            r7.<init>(r9, r10, r8)
            wj.h.UNSUPPORTED_TYPE_SCOPE = r7
            wj.h r8 = new wj.h
            java.lang.String r9 = "Error scope for class %s with arguments: %s"
            java.lang.String r10 = "SCOPE_FOR_ERROR_CLASS"
            r11 = 8
            r8.<init>(r10, r11, r9)
            wj.h.SCOPE_FOR_ERROR_CLASS = r8
            wj.h r9 = new wj.h
            java.lang.String r10 = "Error resolution candidate for call %s"
            java.lang.String r11 = "SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE"
            r12 = 9
            r9.<init>(r11, r12, r10)
            wj.h.SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE = r9
            wj.h[] r0 = new wj.h[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
            wj.h.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            wj.h.$ENTRIES = r0
            return
    }

    public h(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.debugMessage = r3
            return
    }

    public static wj.h valueOf(java.lang.String r1) {
            java.lang.Class<wj.h> r0 = wj.h.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            wj.h r1 = (wj.h) r1
            return r1
    }

    public static wj.h[] values() {
            wj.h[] r0 = wj.h.$VALUES
            java.lang.Object r0 = r0.clone()
            wj.h[] r0 = (wj.h[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.debugMessage
            return r0
    }
}
