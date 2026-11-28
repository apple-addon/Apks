package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum y extends java.lang.Enum<p200j8.y> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p200j8.y[] $VALUES = null;
    public static final p200j8.y NextWeekend = null;
    public static final p200j8.y ThisMonth = null;
    public static final p200j8.y ThisWeekend = null;
    public static final p200j8.y Today = null;
    public static final p200j8.y Tomorrow = null;
    private final int resId;

    static {
            j8.y r0 = new j8.y
            r1 = 2132020011(0x7f140b2b, float:1.9678373E38)
            java.lang.String r2 = "Today"
            r3 = 0
            r0.<init>(r2, r3, r1)
            p200j8.y.Today = r0
            j8.y r1 = new j8.y
            r2 = 2132020013(0x7f140b2d, float:1.9678377E38)
            java.lang.String r3 = "Tomorrow"
            r4 = 1
            r1.<init>(r3, r4, r2)
            p200j8.y.Tomorrow = r1
            j8.y r2 = new j8.y
            r3 = 2132020002(0x7f140b22, float:1.9678355E38)
            java.lang.String r4 = "ThisWeekend"
            r5 = 2
            r2.<init>(r4, r5, r3)
            p200j8.y.ThisWeekend = r2
            j8.y r3 = new j8.y
            r4 = 2132019080(0x7f140788, float:1.9676485E38)
            java.lang.String r5 = "NextWeekend"
            r6 = 3
            r3.<init>(r5, r6, r4)
            p200j8.y.NextWeekend = r3
            j8.y r4 = new j8.y
            r5 = 2132020001(0x7f140b21, float:1.9678353E38)
            java.lang.String r6 = "ThisMonth"
            r7 = 4
            r4.<init>(r6, r7, r5)
            p200j8.y.ThisMonth = r4
            j8.y[] r0 = new p200j8.y[]{r0, r1, r2, r3, r4}
            p200j8.y.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p200j8.y.$ENTRIES = r0
            return
    }

    public y(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.resId = r3
            return
    }

    public static p169hi.a<p200j8.y> a() {
            hi.a r0 = p200j8.y.$ENTRIES
            return r0
    }

    public static p200j8.y valueOf(java.lang.String r1) {
            java.lang.Class<j8.y> r0 = p200j8.y.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            j8.y r1 = (p200j8.y) r1
            return r1
    }

    public static p200j8.y[] values() {
            j8.y[] r0 = p200j8.y.$VALUES
            java.lang.Object r0 = r0.clone()
            j8.y[] r0 = (p200j8.y[]) r0
            return r0
    }

    public final int e() {
            r0 = this;
            int r0 = r0.resId
            return r0
    }
}
