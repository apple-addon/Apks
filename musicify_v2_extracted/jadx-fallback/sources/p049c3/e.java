package p049c3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum e extends java.lang.Enum<p049c3.e> implements androidx.glance.appwidget.protobuf.C2902z.a {
    private static final /* synthetic */ p049c3.e[] $VALUES = null;
    public static final p049c3.e CENTER_HORIZONTALLY = null;
    public static final int CENTER_HORIZONTALLY_VALUE = 2;
    public static final p049c3.e END = null;
    public static final int END_VALUE = 3;
    public static final p049c3.e START = null;
    public static final int START_VALUE = 1;
    public static final p049c3.e UNRECOGNIZED = null;
    public static final p049c3.e UNSPECIFIED_HORIZONTAL_ALIGNMENT = null;
    public static final int UNSPECIFIED_HORIZONTAL_ALIGNMENT_VALUE = 0;
    private static final androidx.glance.appwidget.protobuf.C2902z.b<p049c3.e> internalValueMap = null;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.glance.appwidget.protobuf.C2902z.b<p049c3.e> {
    }

    static {
            c3.e r0 = new c3.e
            java.lang.String r1 = "UNSPECIFIED_HORIZONTAL_ALIGNMENT"
            r2 = 0
            r0.<init>(r1, r2, r2)
            p049c3.e.UNSPECIFIED_HORIZONTAL_ALIGNMENT = r0
            c3.e r1 = new c3.e
            java.lang.String r2 = "START"
            r3 = 1
            r1.<init>(r2, r3, r3)
            p049c3.e.START = r1
            c3.e r2 = new c3.e
            java.lang.String r3 = "CENTER_HORIZONTALLY"
            r4 = 2
            r2.<init>(r3, r4, r4)
            p049c3.e.CENTER_HORIZONTALLY = r2
            c3.e r3 = new c3.e
            java.lang.String r4 = "END"
            r5 = 3
            r3.<init>(r4, r5, r5)
            p049c3.e.END = r3
            c3.e r4 = new c3.e
            r5 = -1
            java.lang.String r6 = "UNRECOGNIZED"
            r7 = 4
            r4.<init>(r6, r7, r5)
            p049c3.e.UNRECOGNIZED = r4
            c3.e[] r0 = new p049c3.e[]{r0, r1, r2, r3, r4}
            p049c3.e.$VALUES = r0
            c3.e$a r0 = new c3.e$a
            r0.<init>()
            p049c3.e.internalValueMap = r0
            return
    }

    public e(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static p049c3.e valueOf(java.lang.String r1) {
            java.lang.Class<c3.e> r0 = p049c3.e.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            c3.e r1 = (p049c3.e) r1
            return r1
    }

    public static p049c3.e[] values() {
            c3.e[] r0 = p049c3.e.$VALUES
            java.lang.Object r0 = r0.clone()
            c3.e[] r0 = (p049c3.e[]) r0
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.C2902z.a
    public final int getNumber() {
            r1 = this;
            c3.e r0 = p049c3.e.UNRECOGNIZED
            if (r1 == r0) goto L7
            int r1 = r1.value
            return r1
        L7:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Can't get the number of an unknown enum value."
            r1.<init>(r0)
            throw r1
    }
}
