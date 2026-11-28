package Y6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum a extends java.lang.Enum<Y6.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Y6.a[] $VALUES = null;
    public static final Y6.a APPLE_SUBSCRIBE = null;
    public static final Y6.a CARRIER_CHECK = null;
    public static final Y6.a GOOGLE_SUBSCRIBE = null;
    public static final Y6.a NAVIGATE = null;
    public static final Y6.a OPEN_EXTERNAL_LINK = null;
    public static final Y6.a PLAY = null;
    public static final Y6.a REFRESH = null;
    public static final Y6.a SHARE = null;

    static {
            Y6.a r0 = new Y6.a
            java.lang.String r1 = "NAVIGATE"
            r2 = 0
            r0.<init>(r1, r2)
            Y6.a.NAVIGATE = r0
            Y6.a r1 = new Y6.a
            java.lang.String r2 = "OPEN_EXTERNAL_LINK"
            r3 = 1
            r1.<init>(r2, r3)
            Y6.a.OPEN_EXTERNAL_LINK = r1
            Y6.a r2 = new Y6.a
            java.lang.String r3 = "PLAY"
            r4 = 2
            r2.<init>(r3, r4)
            Y6.a.PLAY = r2
            Y6.a r3 = new Y6.a
            java.lang.String r4 = "REFRESH"
            r5 = 3
            r3.<init>(r4, r5)
            Y6.a.REFRESH = r3
            Y6.a r4 = new Y6.a
            java.lang.String r5 = "SHARE"
            r6 = 4
            r4.<init>(r5, r6)
            Y6.a.SHARE = r4
            Y6.a r5 = new Y6.a
            java.lang.String r6 = "CARRIER_CHECK"
            r7 = 5
            r5.<init>(r6, r7)
            Y6.a.CARRIER_CHECK = r5
            Y6.a r6 = new Y6.a
            java.lang.String r7 = "APPLE_SUBSCRIBE"
            r8 = 6
            r6.<init>(r7, r8)
            Y6.a.APPLE_SUBSCRIBE = r6
            Y6.a r7 = new Y6.a
            java.lang.String r8 = "GOOGLE_SUBSCRIBE"
            r9 = 7
            r7.<init>(r8, r9)
            Y6.a.GOOGLE_SUBSCRIBE = r7
            Y6.a[] r0 = new Y6.a[]{r0, r1, r2, r3, r4, r5, r6, r7}
            Y6.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Y6.a.$ENTRIES = r0
            return
    }

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Y6.a valueOf(java.lang.String r1) {
            java.lang.Class<Y6.a> r0 = Y6.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Y6.a r1 = (Y6.a) r1
            return r1
    }

    public static Y6.a[] values() {
            Y6.a[] r0 = Y6.a.$VALUES
            java.lang.Object r0 = r0.clone()
            Y6.a[] r0 = (Y6.a[]) r0
            return r0
    }
}
