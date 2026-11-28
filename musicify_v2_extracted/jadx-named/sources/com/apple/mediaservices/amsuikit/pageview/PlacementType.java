package com.apple.mediaservices.amsuikit.pageview;

import android.net.Uri;
import com.apple.applemediaservices.onboardingkit.p587ui.BuildConfig;
import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p195J3.C2448C;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0082\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;", "", "placement", "", "serviceType", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getPlacement", "()Ljava/lang/String;", "getServiceType", "Arcade", "FitnessPlus", "ICloud", "TvChannels", "TvPlus", "Music", "Companion", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
enum PlacementType {
    Arcade("arcadeGeneric", "arcade"),
    FitnessPlus("fitnessPlusAppLaunch", "fitness-plus"),
    ICloud("iCloudSettingsAppLaunch", "icloud"),
    TvChannels("tvChannelsAppLaunch", "tv-channels"),
    TvPlus("tvPlusAppLaunch", "tv-plus"),
    Music("musicAppLaunch", "music");

    private final String placement;
    private final String serviceType;
    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PlacementType$Companion;", "", "<init>", "()V", "fromUrl", "Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;", "uri", "Landroid/net/Uri;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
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
        */
        public final PlacementType fromUrl(Uri uri) {
            C19981l.m26525g(uri, "uri");
            String host = uri.getHost();
            String strM2878i0 = host != null ? C1708A.m2878i0(host, ".") : null;
            if (strM2878i0 != null) {
                switch (strM2878i0.hashCode()) {
                    case -847338008:
                        if (strM2878i0.equals("fitness")) {
                            return PlacementType.FitnessPlus;
                        }
                        break;
                    case 3714:
                        if (strM2878i0.equals(BuildConfig.FLAVOR)) {
                            return uri.getQueryParameter(CarrierLinkQueryParameters.TV_CHANNEL) != null ? PlacementType.TvChannels : PlacementType.TvPlus;
                        }
                        break;
                    case 3000946:
                        if (strM2878i0.equals("apps")) {
                            return PlacementType.Arcade;
                        }
                        break;
                    case 3321850:
                        break;
                    case 104263205:
                        if (strM2878i0.equals("music")) {
                            return PlacementType.Music;
                        }
                        break;
                    case 951351530:
                        break;
                }
            }
            throw new AMSException(AMSErrorCode.ChannelLink.ChannelLinkFailed, C2448C.m3856e(uri, "unknown placement for uri="), "", (Throwable) null, (AMSAnyMap) null);
        }

        private Companion() {
        }
    }

    PlacementType(String str, String str2) {
        this.placement = str;
        this.serviceType = str2;
    }

    public static InterfaceC18961a<PlacementType> getEntries() {
        return $ENTRIES;
    }

    public final String getPlacement() {
        return this.placement;
    }

    public final String getServiceType() {
        return this.serviceType;
    }
}
