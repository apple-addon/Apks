package p049c3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum d extends java.lang.Enum<p049c3.d> implements androidx.glance.appwidget.protobuf.C2902z.a {
    private static final /* synthetic */ p049c3.d[] $VALUES = null;
    public static final p049c3.d EXACT = null;
    public static final int EXACT_VALUE = 1;
    public static final p049c3.d EXPAND = null;
    public static final int EXPAND_VALUE = 4;
    public static final p049c3.d FILL = null;
    public static final int FILL_VALUE = 3;
    public static final p049c3.d UNKNOWN_DIMENSION_TYPE = null;
    public static final int UNKNOWN_DIMENSION_TYPE_VALUE = 0;
    public static final p049c3.d UNRECOGNIZED = null;
    public static final p049c3.d WRAP = null;
    public static final int WRAP_VALUE = 2;
    private static final androidx.glance.appwidget.protobuf.C2902z.b<p049c3.d> internalValueMap = null;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.glance.appwidget.protobuf.C2902z.b<p049c3.d> {
    }

    static {
            c3.d r0 = new c3.d
            java.lang.String r1 = "UNKNOWN_DIMENSION_TYPE"
            r2 = 0
            r0.<init>(r1, r2, r2)
            p049c3.d.UNKNOWN_DIMENSION_TYPE = r0
            c3.d r1 = new c3.d
            java.lang.String r2 = "EXACT"
            r3 = 1
            r1.<init>(r2, r3, r3)
            p049c3.d.EXACT = r1
            c3.d r2 = new c3.d
            java.lang.String r3 = "WRAP"
            r4 = 2
            r2.<init>(r3, r4, r4)
            p049c3.d.WRAP = r2
            c3.d r3 = new c3.d
            java.lang.String r4 = "FILL"
            r5 = 3
            r3.<init>(r4, r5, r5)
            p049c3.d.FILL = r3
            c3.d r4 = new c3.d
            java.lang.String r5 = "EXPAND"
            r6 = 4
            r4.<init>(r5, r6, r6)
            p049c3.d.EXPAND = r4
            c3.d r5 = new c3.d
            r6 = -1
            java.lang.String r7 = "UNRECOGNIZED"
            r8 = 5
            r5.<init>(r7, r8, r6)
            p049c3.d.UNRECOGNIZED = r5
            c3.d[] r0 = new p049c3.d[]{r0, r1, r2, r3, r4, r5}
            p049c3.d.$VALUES = r0
            c3.d$a r0 = new c3.d$a
            r0.<init>()
            p049c3.d.internalValueMap = r0
            return
    }

    public d(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static p049c3.d valueOf(java.lang.String r1) {
            java.lang.Class<c3.d> r0 = p049c3.d.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            c3.d r1 = (p049c3.d) r1
            return r1
    }

    public static p049c3.d[] values() {
            c3.d[] r0 = p049c3.d.$VALUES
            java.lang.Object r0 = r0.clone()
            c3.d[] r0 = (p049c3.d[]) r0
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.C2902z.a
    public final int getNumber() {
            r1 = this;
            c3.d r0 = p049c3.d.UNRECOGNIZED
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
