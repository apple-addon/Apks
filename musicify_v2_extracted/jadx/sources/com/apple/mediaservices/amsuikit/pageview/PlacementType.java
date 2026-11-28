package com.apple.mediaservices.amsuikit.pageview;

import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0082\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;", "", "placement", "", "serviceType", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getPlacement", "()Ljava/lang/String;", "getServiceType", "Arcade", "FitnessPlus", "ICloud", "TvChannels", "TvPlus", "Music", "Companion", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
enum PlacementType {
    Arcade("arcadeGeneric", "arcade"),
    FitnessPlus("fitnessPlusAppLaunch", "fitness-plus"),
    ICloud("iCloudSettingsAppLaunch", "icloud"),
    TvChannels("tvChannelsAppLaunch", "tv-channels"),
    TvPlus("tvPlusAppLaunch", "tv-plus"),
    Music("musicAppLaunch", "music");

    private final String placement;
    private final String serviceType;
    private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PlacementType$Companion;", "", "<init>", "()V", "fromUrl", "Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;", "uri", "Landroid/net/Uri;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
        
            if (r6.equals("connect") != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
        
            if (r6.equals(com.apple.android.music.mediaapi.models.internals.OfferKt.LINK_OFFER) != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
        
            return com.apple.mediaservices.amsuikit.pageview.PlacementType.ICloud;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.apple.mediaservices.amsuikit.pageview.PlacementType fromUrl(android.net.Uri r7) {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.PlacementType.Companion.fromUrl(android.net.Uri):com.apple.mediaservices.amsuikit.pageview.PlacementType");
        }

        private Companion() {
        }
    }

    PlacementType(String str, String str2) {
        this.placement = str;
        this.serviceType = str2;
    }

    public static p169hi.a<PlacementType> getEntries() {
        return $ENTRIES;
    }

    public final String getPlacement() {
        return this.placement;
    }

    public final String getServiceType() {
        return this.serviceType;
    }
}
