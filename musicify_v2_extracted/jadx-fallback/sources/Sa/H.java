package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum H extends java.lang.Enum<Sa.H> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Sa.H[] $VALUES = null;
    public static final Sa.H INTERNAL_FEATURES = null;
    public static final Sa.H JINGLE_IP = null;
    private final java.lang.Integer placeholderRes;
    private final java.lang.Integer subtitleRes;
    private final int titleRes;

    static {
            Sa.H r0 = new Sa.H
            r1 = 2132018164(0x7f1403f4, float:1.9674627E38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            r1 = 2132018165(0x7f1403f5, float:1.9674629E38)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r2 = 0
            r3 = 2132018163(0x7f1403f3, float:1.9674625E38)
            java.lang.String r1 = "INTERNAL_FEATURES"
            r0.<init>(r1, r2, r3, r4, r5)
            Sa.H.INTERNAL_FEATURES = r0
            Sa.H r1 = new Sa.H
            r5 = 0
            r6 = 0
            java.lang.String r2 = "JINGLE_IP"
            r3 = 1
            r4 = 2132018127(0x7f1403cf, float:1.9674552E38)
            r1.<init>(r2, r3, r4, r5, r6)
            Sa.H.JINGLE_IP = r1
            Sa.H[] r0 = new Sa.H[]{r0, r1}
            Sa.H.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Sa.H.$ENTRIES = r0
            return
    }

    public H(java.lang.String r1, int r2, int r3, java.lang.Integer r4, java.lang.Integer r5) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.titleRes = r3
            r0.subtitleRes = r4
            r0.placeholderRes = r5
            return
    }

    public static Sa.H valueOf(java.lang.String r1) {
            java.lang.Class<Sa.H> r0 = Sa.H.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Sa.H r1 = (Sa.H) r1
            return r1
    }

    public static Sa.H[] values() {
            Sa.H[] r0 = Sa.H.$VALUES
            java.lang.Object r0 = r0.clone()
            Sa.H[] r0 = (Sa.H[]) r0
            return r0
    }

    public final java.lang.Integer a() {
            r0 = this;
            java.lang.Integer r0 = r0.placeholderRes
            return r0
    }

    public final java.lang.Integer e() {
            r0 = this;
            java.lang.Integer r0 = r0.subtitleRes
            return r0
    }

    public final int g() {
            r0 = this;
            int r0 = r0.titleRes
            return r0
    }
}
