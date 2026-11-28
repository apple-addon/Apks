package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0006R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "", "rgbHexString", "", "getRgbHexString", "()Ljava/lang/String;", "ColorName", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IViewColor {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;", "", "internal", "", "<init>", "(Ljava/lang/String;II)V", "getInternal$AMSKit_fullRelease", "()I", "DefaultPlatformBackground", "SystemBackground", "SystemBlue", "SystemClear", "SystemGroupedBackground", "SecondarySystemBackground", "SecondarySystemGroupedBackground", "TertiarySystemBackground", "TertiarySystemGroupedBackground", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum ColorName extends java.lang.Enum<com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName DefaultPlatformBackground = null;
        public static final com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName SecondarySystemBackground = null;
        public static final com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName SecondarySystemGroupedBackground = null;
        public static final com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName SystemBackground = null;
        public static final com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName SystemBlue = null;
        public static final com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName SystemClear = null;
        public static final com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName SystemGroupedBackground = null;
        public static final com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName TertiarySystemBackground = null;
        public static final com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName TertiarySystemGroupedBackground = null;
        private final int internal;

        private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName[] $values() {
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r0 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.DefaultPlatformBackground
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r1 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SystemBackground
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r2 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SystemBlue
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r3 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SystemClear
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r4 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SystemGroupedBackground
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r5 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SecondarySystemBackground
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r6 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SecondarySystemGroupedBackground
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r7 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.TertiarySystemBackground
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r8 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.TertiarySystemGroupedBackground
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName[] r0 = new com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r0 = new com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName
                java.lang.String r1 = "DefaultPlatformBackground"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.DefaultPlatformBackground = r0
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r0 = new com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName
                java.lang.String r1 = "SystemBackground"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SystemBackground = r0
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r0 = new com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName
                java.lang.String r1 = "SystemBlue"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SystemBlue = r0
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r0 = new com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName
                java.lang.String r1 = "SystemClear"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SystemClear = r0
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r0 = new com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName
                java.lang.String r1 = "SystemGroupedBackground"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SystemGroupedBackground = r0
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r0 = new com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName
                java.lang.String r1 = "SecondarySystemBackground"
                r2 = 5
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SecondarySystemBackground = r0
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r0 = new com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName
                java.lang.String r1 = "SecondarySystemGroupedBackground"
                r2 = 6
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.SecondarySystemGroupedBackground = r0
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r0 = new com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName
                java.lang.String r1 = "TertiarySystemBackground"
                r2 = 7
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.TertiarySystemBackground = r0
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r0 = new com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName
                java.lang.String r1 = "TertiarySystemGroupedBackground"
                r2 = 8
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.TertiarySystemGroupedBackground = r0
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName[] r0 = $values()
                com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.$ENTRIES = r0
                return
        }

        private ColorName(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.internal = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName> r0 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName r1 = (com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName[] values() {
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName[] r0 = com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.webcontainers.IViewColor$ColorName[] r0 = (com.apple.mediaservices.amskit.webcontainers.IViewColor.ColorName[]) r0
                return r0
        }

        public final int getInternal$AMSKit_fullRelease() {
                r0 = this;
                int r0 = r0.internal
                return r0
        }
    }

    java.lang.String getRgbHexString();
}
