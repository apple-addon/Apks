package p049c3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum k extends java.lang.Enum<p049c3.k> implements androidx.glance.appwidget.protobuf.C2902z.a {
    private static final /* synthetic */ p049c3.k[] $VALUES = null;
    public static final p049c3.k BOTTOM = null;
    public static final int BOTTOM_VALUE = 3;
    public static final p049c3.k CENTER_VERTICALLY = null;
    public static final int CENTER_VERTICALLY_VALUE = 2;
    public static final p049c3.k TOP = null;
    public static final int TOP_VALUE = 1;
    public static final p049c3.k UNRECOGNIZED = null;
    public static final p049c3.k UNSPECIFIED_VERTICAL_ALIGNMENT = null;
    public static final int UNSPECIFIED_VERTICAL_ALIGNMENT_VALUE = 0;
    private static final androidx.glance.appwidget.protobuf.C2902z.b<p049c3.k> internalValueMap = null;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.glance.appwidget.protobuf.C2902z.b<p049c3.k> {
    }

    static {
            c3.k r0 = new c3.k
            java.lang.String r1 = "UNSPECIFIED_VERTICAL_ALIGNMENT"
            r2 = 0
            r0.<init>(r1, r2, r2)
            p049c3.k.UNSPECIFIED_VERTICAL_ALIGNMENT = r0
            c3.k r1 = new c3.k
            java.lang.String r2 = "TOP"
            r3 = 1
            r1.<init>(r2, r3, r3)
            p049c3.k.TOP = r1
            c3.k r2 = new c3.k
            java.lang.String r3 = "CENTER_VERTICALLY"
            r4 = 2
            r2.<init>(r3, r4, r4)
            p049c3.k.CENTER_VERTICALLY = r2
            c3.k r3 = new c3.k
            java.lang.String r4 = "BOTTOM"
            r5 = 3
            r3.<init>(r4, r5, r5)
            p049c3.k.BOTTOM = r3
            c3.k r4 = new c3.k
            r5 = -1
            java.lang.String r6 = "UNRECOGNIZED"
            r7 = 4
            r4.<init>(r6, r7, r5)
            p049c3.k.UNRECOGNIZED = r4
            c3.k[] r0 = new p049c3.k[]{r0, r1, r2, r3, r4}
            p049c3.k.$VALUES = r0
            c3.k$a r0 = new c3.k$a
            r0.<init>()
            p049c3.k.internalValueMap = r0
            return
    }

    public k(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static p049c3.k valueOf(java.lang.String r1) {
            java.lang.Class<c3.k> r0 = p049c3.k.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            c3.k r1 = (p049c3.k) r1
            return r1
    }

    public static p049c3.k[] values() {
            c3.k[] r0 = p049c3.k.$VALUES
            java.lang.Object r0 = r0.clone()
            c3.k[] r0 = (p049c3.k[]) r0
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.C2902z.a
    public final int getNumber() {
            r1 = this;
            c3.k r0 = p049c3.k.UNRECOGNIZED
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
