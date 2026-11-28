package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum BannerTargetLocation extends java.lang.Enum<com.apple.android.music.model.notifications.BannerTargetLocation> {
    private static final /* synthetic */ com.apple.android.music.model.notifications.BannerTargetLocation[] $VALUES = null;
    public static final com.apple.android.music.model.notifications.BannerTargetLocation Browse = null;
    public static final com.apple.android.music.model.notifications.BannerTargetLocation Default = null;
    public static final com.apple.android.music.model.notifications.BannerTargetLocation ForYou = null;
    public static final com.apple.android.music.model.notifications.BannerTargetLocation Radio = null;
    public static final com.apple.android.music.model.notifications.BannerTargetLocation Unknown = null;
    private final java.lang.String location;

    private static /* synthetic */ com.apple.android.music.model.notifications.BannerTargetLocation[] $values() {
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = com.apple.android.music.model.notifications.BannerTargetLocation.ForYou
            com.apple.android.music.model.notifications.BannerTargetLocation r1 = com.apple.android.music.model.notifications.BannerTargetLocation.Browse
            com.apple.android.music.model.notifications.BannerTargetLocation r2 = com.apple.android.music.model.notifications.BannerTargetLocation.Radio
            com.apple.android.music.model.notifications.BannerTargetLocation r3 = com.apple.android.music.model.notifications.BannerTargetLocation.Unknown
            com.apple.android.music.model.notifications.BannerTargetLocation r4 = com.apple.android.music.model.notifications.BannerTargetLocation.Default
            com.apple.android.music.model.notifications.BannerTargetLocation[] r0 = new com.apple.android.music.model.notifications.BannerTargetLocation[]{r0, r1, r2, r3, r4}
            return r0
    }

    static {
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = new com.apple.android.music.model.notifications.BannerTargetLocation
            r1 = 0
            java.lang.String r2 = "for_you_tab"
            java.lang.String r3 = "ForYou"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.notifications.BannerTargetLocation.ForYou = r0
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = new com.apple.android.music.model.notifications.BannerTargetLocation
            r1 = 1
            java.lang.String r2 = "browse_tab"
            java.lang.String r3 = "Browse"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.notifications.BannerTargetLocation.Browse = r0
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = new com.apple.android.music.model.notifications.BannerTargetLocation
            r1 = 2
            java.lang.String r2 = "radio_tab"
            java.lang.String r3 = "Radio"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.notifications.BannerTargetLocation.Radio = r0
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = new com.apple.android.music.model.notifications.BannerTargetLocation
            r1 = 3
            java.lang.String r2 = ""
            java.lang.String r3 = "Unknown"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.notifications.BannerTargetLocation.Unknown = r0
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = new com.apple.android.music.model.notifications.BannerTargetLocation
            r1 = 4
            java.lang.String r2 = "default"
            java.lang.String r3 = "Default"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.notifications.BannerTargetLocation.Default = r0
            com.apple.android.music.model.notifications.BannerTargetLocation[] r0 = $values()
            com.apple.android.music.model.notifications.BannerTargetLocation.$VALUES = r0
            return
    }

    private BannerTargetLocation(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.location = r3
            return
    }

    public static com.apple.android.music.model.notifications.BannerTargetLocation getEnum(java.lang.String r5) {
            com.apple.android.music.model.notifications.BannerTargetLocation[] r0 = values()
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L16
            r3 = r0[r2]
            java.lang.String r4 = r3.location
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L13
            return r3
        L13:
            int r2 = r2 + 1
            goto L6
        L16:
            r5 = 0
            return r5
    }

    public static com.apple.android.music.model.notifications.BannerTargetLocation valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.model.notifications.BannerTargetLocation> r0 = com.apple.android.music.model.notifications.BannerTargetLocation.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.model.notifications.BannerTargetLocation r1 = (com.apple.android.music.model.notifications.BannerTargetLocation) r1
            return r1
    }

    public static com.apple.android.music.model.notifications.BannerTargetLocation[] values() {
            com.apple.android.music.model.notifications.BannerTargetLocation[] r0 = com.apple.android.music.model.notifications.BannerTargetLocation.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.model.notifications.BannerTargetLocation[] r0 = (com.apple.android.music.model.notifications.BannerTargetLocation[]) r0
            return r0
    }

    public java.lang.String getLocation() {
            r0 = this;
            java.lang.String r0 = r0.location
            return r0
    }
}
