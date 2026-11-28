package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016j\u0002\b\u0004j\u0002\b\u0005¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "", "<init>", "(Ljava/lang/String;I)V", "Phone", "Tablet", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum Platform extends java.lang.Enum<com.apple.mediaservices.amsuikit.pageview.Platform> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.Platform[] $VALUES = null;
    public static final com.apple.mediaservices.amsuikit.pageview.Platform Phone = null;
    public static final com.apple.mediaservices.amsuikit.pageview.Platform Tablet = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amsuikit.pageview.Platform[] r0 = com.apple.mediaservices.amsuikit.pageview.Platform.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amsuikit.pageview.Platform r1 = com.apple.mediaservices.amsuikit.pageview.Platform.Phone     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amsuikit.pageview.Platform r1 = com.apple.mediaservices.amsuikit.pageview.Platform.Tablet     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amsuikit.pageview.Platform.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    private static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.Platform[] $values() {
            com.apple.mediaservices.amsuikit.pageview.Platform r0 = com.apple.mediaservices.amsuikit.pageview.Platform.Phone
            com.apple.mediaservices.amsuikit.pageview.Platform r1 = com.apple.mediaservices.amsuikit.pageview.Platform.Tablet
            com.apple.mediaservices.amsuikit.pageview.Platform[] r0 = new com.apple.mediaservices.amsuikit.pageview.Platform[]{r0, r1}
            return r0
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.Platform r0 = new com.apple.mediaservices.amsuikit.pageview.Platform
            java.lang.String r1 = "Phone"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.Platform.Phone = r0
            com.apple.mediaservices.amsuikit.pageview.Platform r0 = new com.apple.mediaservices.amsuikit.pageview.Platform
            java.lang.String r1 = "Tablet"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.Platform.Tablet = r0
            com.apple.mediaservices.amsuikit.pageview.Platform[] r0 = $values()
            com.apple.mediaservices.amsuikit.pageview.Platform.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.mediaservices.amsuikit.pageview.Platform.$ENTRIES = r0
            return
    }

    private Platform(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.mediaservices.amsuikit.pageview.Platform> getEntries() {
            hi.a r0 = com.apple.mediaservices.amsuikit.pageview.Platform.$ENTRIES
            return r0
    }

    public static com.apple.mediaservices.amsuikit.pageview.Platform valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.mediaservices.amsuikit.pageview.Platform> r0 = com.apple.mediaservices.amsuikit.pageview.Platform.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.mediaservices.amsuikit.pageview.Platform r1 = (com.apple.mediaservices.amsuikit.pageview.Platform) r1
            return r1
    }

    public static com.apple.mediaservices.amsuikit.pageview.Platform[] values() {
            com.apple.mediaservices.amsuikit.pageview.Platform[] r0 = com.apple.mediaservices.amsuikit.pageview.Platform.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.mediaservices.amsuikit.pageview.Platform[] r0 = (com.apple.mediaservices.amsuikit.pageview.Platform[]) r0
            return r0
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
            r1 = this;
            int[] r0 = com.apple.mediaservices.amsuikit.pageview.Platform.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L17
            r0 = 2
            if (r1 != r0) goto L11
            java.lang.String r1 = "androidTablet"
            return r1
        L11:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L17:
            java.lang.String r1 = "androidPhone"
            return r1
    }
}
