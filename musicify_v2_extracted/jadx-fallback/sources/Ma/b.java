package Ma;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.content.res.Resources f12372a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Ma.b.a> {
        private static final /* synthetic */ Ma.b.a[] $VALUES = null;
        public static final Ma.b.a ALLOW = null;
        public static final Ma.b.a DISALLOW = null;
        private final boolean allow;

        static {
                Ma.b$a r0 = new Ma.b$a
                java.lang.String r1 = "ALLOW"
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3)
                Ma.b.a.ALLOW = r0
                Ma.b$a r1 = new Ma.b$a
                java.lang.String r4 = "DISALLOW"
                r1.<init>(r4, r3, r2)
                Ma.b.a.DISALLOW = r1
                Ma.b$a[] r0 = new Ma.b.a[]{r0, r1}
                Ma.b.a.$VALUES = r0
                return
        }

        public a(java.lang.String r1, int r2, boolean r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.allow = r3
                return
        }

        public static Ma.b.a valueOf(java.lang.String r1) {
                java.lang.Class<Ma.b$a> r0 = Ma.b.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Ma.b$a r1 = (Ma.b.a) r1
                return r1
        }

        public static Ma.b.a[] values() {
                Ma.b$a[] r0 = Ma.b.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Ma.b$a[] r0 = (Ma.b.a[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: Ma.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0117b extends java.lang.Enum<Ma.b.EnumC0117b> {
        private static final /* synthetic */ Ma.b.EnumC0117b[] $VALUES = null;
        public static final Ma.b.EnumC0117b DOWNLOAD_LOCATION_INTERNAL_STORAGE = null;
        public static final Ma.b.EnumC0117b DOWNLOAD_LOCATION_SD_CARD = null;
        private java.lang.String displayString;

        static {
                Ma.b$b r0 = new Ma.b$b
                android.content.res.Resources r1 = Ma.b.f12372a
                r2 = 2130903055(0x7f03000f, float:1.7412917E38)
                java.lang.String[] r3 = r1.getStringArray(r2)
                r4 = 0
                r3 = r3[r4]
                java.lang.String r5 = "DOWNLOAD_LOCATION_INTERNAL_STORAGE"
                r0.<init>(r5, r4, r3)
                Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE = r0
                Ma.b$b r3 = new Ma.b$b
                java.lang.String[] r1 = r1.getStringArray(r2)
                r2 = 1
                r1 = r1[r2]
                java.lang.String r4 = "DOWNLOAD_LOCATION_SD_CARD"
                r3.<init>(r4, r2, r1)
                Ma.b.EnumC0117b.DOWNLOAD_LOCATION_SD_CARD = r3
                Ma.b$b[] r0 = new Ma.b.EnumC0117b[]{r0, r3}
                Ma.b.EnumC0117b.$VALUES = r0
                return
        }

        public EnumC0117b(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.displayString = r3
                return
        }

        public static Ma.b.EnumC0117b valueOf(java.lang.String r1) {
                java.lang.Class<Ma.b$b> r0 = Ma.b.EnumC0117b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Ma.b$b r1 = (Ma.b.EnumC0117b) r1
                return r1
        }

        public static Ma.b.EnumC0117b[] values() {
                Ma.b$b[] r0 = Ma.b.EnumC0117b.$VALUES
                java.lang.Object r0 = r0.clone()
                Ma.b$b[] r0 = (Ma.b.EnumC0117b[]) r0
                return r0
        }

        @Override // java.lang.Enum
        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.displayString
                return r0
        }
    }

    static {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            Ma.b.f12372a = r0
            return
    }
}
