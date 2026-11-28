package p477xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum a extends java.lang.Enum<p477xc.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p477xc.a[] $VALUES = null;
    public static final p477xc.a GroupSessionRouteTypeAppleTV = null;
    public static final p477xc.a GroupSessionRouteTypeCarKit = null;
    public static final p477xc.a GroupSessionRouteTypeCarPlay = null;
    public static final p477xc.a GroupSessionRouteTypeHomePod = null;
    public static final p477xc.a GroupSessionRouteTypeHomePodMini = null;
    public static final p477xc.a GroupSessionRouteTypeSpeaker = null;
    public static final p477xc.a GroupSessionRouteTypeUnknown = null;
    private final int type;

    static {
            xc.a r0 = new xc.a
            java.lang.String r1 = "GroupSessionRouteTypeUnknown"
            r2 = 0
            r0.<init>(r1, r2, r2)
            p477xc.a.GroupSessionRouteTypeUnknown = r0
            xc.a r1 = new xc.a
            java.lang.String r2 = "GroupSessionRouteTypeCarKit"
            r3 = 1
            r1.<init>(r2, r3, r3)
            p477xc.a.GroupSessionRouteTypeCarKit = r1
            xc.a r2 = new xc.a
            java.lang.String r3 = "GroupSessionRouteTypeCarPlay"
            r4 = 2
            r2.<init>(r3, r4, r4)
            p477xc.a.GroupSessionRouteTypeCarPlay = r2
            xc.a r3 = new xc.a
            java.lang.String r4 = "GroupSessionRouteTypeSpeaker"
            r5 = 3
            r6 = 5
            r3.<init>(r4, r5, r6)
            p477xc.a.GroupSessionRouteTypeSpeaker = r3
            xc.a r4 = new xc.a
            r5 = 8
            java.lang.String r7 = "GroupSessionRouteTypeHomePod"
            r8 = 4
            r4.<init>(r7, r8, r5)
            p477xc.a.GroupSessionRouteTypeHomePod = r4
            xc.a r5 = new xc.a
            java.lang.String r7 = "GroupSessionRouteTypeHomePodMini"
            r8 = 9
            r5.<init>(r7, r6, r8)
            p477xc.a.GroupSessionRouteTypeHomePodMini = r5
            xc.a r6 = new xc.a
            r7 = 11
            java.lang.String r8 = "GroupSessionRouteTypeAppleTV"
            r9 = 6
            r6.<init>(r8, r9, r7)
            p477xc.a.GroupSessionRouteTypeAppleTV = r6
            xc.a[] r0 = new p477xc.a[]{r0, r1, r2, r3, r4, r5, r6}
            p477xc.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p477xc.a.$ENTRIES = r0
            return
    }

    public a(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.type = r3
            return
    }

    public static p477xc.a valueOf(java.lang.String r1) {
            java.lang.Class<xc.a> r0 = p477xc.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            xc.a r1 = (p477xc.a) r1
            return r1
    }

    public static p477xc.a[] values() {
            xc.a[] r0 = p477xc.a.$VALUES
            java.lang.Object r0 = r0.clone()
            xc.a[] r0 = (p477xc.a[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.type
            return r0
    }
}
