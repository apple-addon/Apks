package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0082\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;", "", "placement", "", "serviceType", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getPlacement", "()Ljava/lang/String;", "getServiceType", "Arcade", "FitnessPlus", "ICloud", "TvChannels", "TvPlus", "Music", "Companion", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final enum PlacementType extends java.lang.Enum<com.apple.mediaservices.amsuikit.pageview.PlacementType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PlacementType[] $VALUES = null;
    public static final com.apple.mediaservices.amsuikit.pageview.PlacementType Arcade = null;
    public static final com.apple.mediaservices.amsuikit.pageview.PlacementType.Companion Companion = null;
    public static final com.apple.mediaservices.amsuikit.pageview.PlacementType FitnessPlus = null;
    public static final com.apple.mediaservices.amsuikit.pageview.PlacementType ICloud = null;
    public static final com.apple.mediaservices.amsuikit.pageview.PlacementType Music = null;
    public static final com.apple.mediaservices.amsuikit.pageview.PlacementType TvChannels = null;
    public static final com.apple.mediaservices.amsuikit.pageview.PlacementType TvPlus = null;
    private final java.lang.String placement;
    private final java.lang.String serviceType;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PlacementType$Companion;", "", "<init>", "()V", "fromUrl", "Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;", "uri", "Landroid/net/Uri;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.mediaservices.amsuikit.pageview.PlacementType fromUrl(android.net.Uri r7) {
                r6 = this;
                java.lang.String r6 = "uri"
                kotlin.jvm.internal.l.g(r7, r6)
                java.lang.String r6 = r7.getHost()
                if (r6 == 0) goto L12
                java.lang.String r0 = "."
                java.lang.String r6 = Gj.A.i0(r6, r0)
                goto L13
            L12:
                r6 = 0
            L13:
                if (r6 == 0) goto L68
                int r0 = r6.hashCode()
                switch(r0) {
                    case -847338008: goto L5d;
                    case 3714: goto L47;
                    case 3000946: goto L3c;
                    case 3321850: goto L31;
                    case 104263205: goto L26;
                    case 951351530: goto L1d;
                    default: goto L1c;
                }
            L1c:
                goto L68
            L1d:
                java.lang.String r0 = "connect"
                boolean r6 = r6.equals(r0)
                if (r6 == 0) goto L68
                goto L39
            L26:
                java.lang.String r0 = "music"
                boolean r6 = r6.equals(r0)
                if (r6 == 0) goto L68
                com.apple.mediaservices.amsuikit.pageview.PlacementType r6 = com.apple.mediaservices.amsuikit.pageview.PlacementType.Music
                return r6
            L31:
                java.lang.String r0 = "link"
                boolean r6 = r6.equals(r0)
                if (r6 == 0) goto L68
            L39:
                com.apple.mediaservices.amsuikit.pageview.PlacementType r6 = com.apple.mediaservices.amsuikit.pageview.PlacementType.ICloud
                return r6
            L3c:
                java.lang.String r0 = "apps"
                boolean r6 = r6.equals(r0)
                if (r6 == 0) goto L68
                com.apple.mediaservices.amsuikit.pageview.PlacementType r6 = com.apple.mediaservices.amsuikit.pageview.PlacementType.Arcade
                return r6
            L47:
                java.lang.String r0 = "tv"
                boolean r6 = r6.equals(r0)
                if (r6 == 0) goto L68
                java.lang.String r6 = "tvc"
                java.lang.String r6 = r7.getQueryParameter(r6)
                if (r6 == 0) goto L5a
                com.apple.mediaservices.amsuikit.pageview.PlacementType r6 = com.apple.mediaservices.amsuikit.pageview.PlacementType.TvChannels
                return r6
            L5a:
                com.apple.mediaservices.amsuikit.pageview.PlacementType r6 = com.apple.mediaservices.amsuikit.pageview.PlacementType.TvPlus
                return r6
            L5d:
                java.lang.String r0 = "fitness"
                boolean r6 = r6.equals(r0)
                if (r6 == 0) goto L68
                com.apple.mediaservices.amsuikit.pageview.PlacementType r6 = com.apple.mediaservices.amsuikit.pageview.PlacementType.FitnessPlus
                return r6
            L68:
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r1 = com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.ChannelLinkFailed
                java.lang.String r6 = "unknown placement for uri="
                java.lang.String r2 = J3.C.e(r7, r6)
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                r4 = 0
                r5 = 0
                java.lang.String r3 = ""
                r0.<init>(r1, r2, r3, r4, r5)
                throw r0
        }
    }

    private static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PlacementType[] $values() {
            com.apple.mediaservices.amsuikit.pageview.PlacementType r0 = com.apple.mediaservices.amsuikit.pageview.PlacementType.Arcade
            com.apple.mediaservices.amsuikit.pageview.PlacementType r1 = com.apple.mediaservices.amsuikit.pageview.PlacementType.FitnessPlus
            com.apple.mediaservices.amsuikit.pageview.PlacementType r2 = com.apple.mediaservices.amsuikit.pageview.PlacementType.ICloud
            com.apple.mediaservices.amsuikit.pageview.PlacementType r3 = com.apple.mediaservices.amsuikit.pageview.PlacementType.TvChannels
            com.apple.mediaservices.amsuikit.pageview.PlacementType r4 = com.apple.mediaservices.amsuikit.pageview.PlacementType.TvPlus
            com.apple.mediaservices.amsuikit.pageview.PlacementType r5 = com.apple.mediaservices.amsuikit.pageview.PlacementType.Music
            com.apple.mediaservices.amsuikit.pageview.PlacementType[] r0 = new com.apple.mediaservices.amsuikit.pageview.PlacementType[]{r0, r1, r2, r3, r4, r5}
            return r0
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.PlacementType r0 = new com.apple.mediaservices.amsuikit.pageview.PlacementType
            java.lang.String r1 = "Arcade"
            r2 = 0
            java.lang.String r3 = "arcadeGeneric"
            java.lang.String r4 = "arcade"
            r0.<init>(r1, r2, r3, r4)
            com.apple.mediaservices.amsuikit.pageview.PlacementType.Arcade = r0
            com.apple.mediaservices.amsuikit.pageview.PlacementType r0 = new com.apple.mediaservices.amsuikit.pageview.PlacementType
            java.lang.String r1 = "FitnessPlus"
            r2 = 1
            java.lang.String r3 = "fitnessPlusAppLaunch"
            java.lang.String r4 = "fitness-plus"
            r0.<init>(r1, r2, r3, r4)
            com.apple.mediaservices.amsuikit.pageview.PlacementType.FitnessPlus = r0
            com.apple.mediaservices.amsuikit.pageview.PlacementType r0 = new com.apple.mediaservices.amsuikit.pageview.PlacementType
            java.lang.String r1 = "ICloud"
            r2 = 2
            java.lang.String r3 = "iCloudSettingsAppLaunch"
            java.lang.String r4 = "icloud"
            r0.<init>(r1, r2, r3, r4)
            com.apple.mediaservices.amsuikit.pageview.PlacementType.ICloud = r0
            com.apple.mediaservices.amsuikit.pageview.PlacementType r0 = new com.apple.mediaservices.amsuikit.pageview.PlacementType
            java.lang.String r1 = "TvChannels"
            r2 = 3
            java.lang.String r3 = "tvChannelsAppLaunch"
            java.lang.String r4 = "tv-channels"
            r0.<init>(r1, r2, r3, r4)
            com.apple.mediaservices.amsuikit.pageview.PlacementType.TvChannels = r0
            com.apple.mediaservices.amsuikit.pageview.PlacementType r0 = new com.apple.mediaservices.amsuikit.pageview.PlacementType
            java.lang.String r1 = "TvPlus"
            r2 = 4
            java.lang.String r3 = "tvPlusAppLaunch"
            java.lang.String r4 = "tv-plus"
            r0.<init>(r1, r2, r3, r4)
            com.apple.mediaservices.amsuikit.pageview.PlacementType.TvPlus = r0
            com.apple.mediaservices.amsuikit.pageview.PlacementType r0 = new com.apple.mediaservices.amsuikit.pageview.PlacementType
            java.lang.String r1 = "Music"
            r2 = 5
            java.lang.String r3 = "musicAppLaunch"
            java.lang.String r4 = "music"
            r0.<init>(r1, r2, r3, r4)
            com.apple.mediaservices.amsuikit.pageview.PlacementType.Music = r0
            com.apple.mediaservices.amsuikit.pageview.PlacementType[] r0 = $values()
            com.apple.mediaservices.amsuikit.pageview.PlacementType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.mediaservices.amsuikit.pageview.PlacementType.$ENTRIES = r0
            com.apple.mediaservices.amsuikit.pageview.PlacementType$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.PlacementType$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.PlacementType.Companion = r0
            return
    }

    private PlacementType(java.lang.String r1, int r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.placement = r3
            r0.serviceType = r4
            return
    }

    public static p169hi.a<com.apple.mediaservices.amsuikit.pageview.PlacementType> getEntries() {
            hi.a r0 = com.apple.mediaservices.amsuikit.pageview.PlacementType.$ENTRIES
            return r0
    }

    public static com.apple.mediaservices.amsuikit.pageview.PlacementType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.mediaservices.amsuikit.pageview.PlacementType> r0 = com.apple.mediaservices.amsuikit.pageview.PlacementType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.mediaservices.amsuikit.pageview.PlacementType r1 = (com.apple.mediaservices.amsuikit.pageview.PlacementType) r1
            return r1
    }

    public static com.apple.mediaservices.amsuikit.pageview.PlacementType[] values() {
            com.apple.mediaservices.amsuikit.pageview.PlacementType[] r0 = com.apple.mediaservices.amsuikit.pageview.PlacementType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.mediaservices.amsuikit.pageview.PlacementType[] r0 = (com.apple.mediaservices.amsuikit.pageview.PlacementType[]) r0
            return r0
    }

    public final java.lang.String getPlacement() {
            r0 = this;
            java.lang.String r0 = r0.placement
            return r0
    }

    public final java.lang.String getServiceType() {
            r0 = this;
            java.lang.String r0 = r0.serviceType
            return r0
    }
}
