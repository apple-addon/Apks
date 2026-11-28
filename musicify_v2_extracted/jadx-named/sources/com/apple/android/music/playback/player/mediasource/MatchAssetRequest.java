package com.apple.android.music.playback.player.mediasource;

import android.os.Looper;
import com.apple.android.music.playback.configurations.PlaybackStoreConfiguration;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.model.MediaAssetNotFoundException;
import com.apple.android.music.playback.model.NetworkConnectionDeniedException;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.UnhandledDialogException;
import com.apple.android.music.playback.player.MediaPlayerContext;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import p006A6.C0087m;
import p306Oc.C4446c;
import p603dc.C18088c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class MatchAssetRequest extends BaseAssetRequest {
    private static final String BAG_KEY = "paidRedownloadProduct";
    private static final String TAG = "MatchAssetRequest";

    public MatchAssetRequest(PlayerMediaItem playerMediaItem, MediaPlayerContext mediaPlayerContext, PlaybackLeaseManager playbackLeaseManager, AssetFlavorSelector assetFlavorSelector, Looper looper, AssetRequestCallback assetRequestCallback) {
        super(playerMediaItem, mediaPlayerContext, playbackLeaseManager, assetFlavorSelector, looper, assetRequestCallback);
    }

    private MediaAssetInfo assetInfoFromCacheByOtherProtectionType(long j10, String[] strArr) throws IOException {
        MediaAssetInfo mediaAssetInfoAssetInfoFromCache = assetInfoFromCache(j10, strArr, 2);
        if (mediaAssetInfoAssetInfoFromCache != null) {
            requestLease(shouldWaitForLease(false, true));
            String playbackStoreId = this.mediaItem.getPlaybackStoreId();
            String title = this.mediaItem.getTitle();
            StringBuilder sb2 = new StringBuilder("Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_PURCHASE_DP_INFO. id = ");
            sb2.append(playbackStoreId);
            sb2.append(", title = ");
            sb2.append(title);
            return mediaAssetInfoAssetInfoFromCache;
        }
        MediaAssetInfo mediaAssetInfoAssetInfoFromCache2 = assetInfoFromCache(j10, strArr, 6);
        if (mediaAssetInfoAssetInfoFromCache2 != null) {
            requestLease(shouldWaitForLease(false, true));
            String playbackStoreId2 = this.mediaItem.getPlaybackStoreId();
            String title2 = this.mediaItem.getTitle();
            StringBuilder sb3 = new StringBuilder("Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_PURCHASE_SINF. id = ");
            sb3.append(playbackStoreId2);
            sb3.append(", title = ");
            sb3.append(title2);
            return mediaAssetInfoAssetInfoFromCache2;
        }
        MediaAssetInfo mediaAssetInfoAssetInfoFromCache3 = assetInfoFromCache(j10, strArr, 1);
        if (mediaAssetInfoAssetInfoFromCache3 == null) {
            return null;
        }
        String playbackStoreId3 = this.mediaItem.getPlaybackStoreId();
        String title3 = this.mediaItem.getTitle();
        StringBuilder sb4 = new StringBuilder("Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_NONE. id = ");
        sb4.append(playbackStoreId3);
        sb4.append(", title = ");
        sb4.append(title3);
        return mediaAssetInfoAssetInfoFromCache3;
    }

    private MediaAssetInfo assetInfoFromCacheByPastisProtectionType(long j10, String[] strArr) throws IOException {
        MediaAssetInfo mediaAssetInfoAssetInfoFromCache = assetInfoFromCache(j10, strArr, 7);
        if (mediaAssetInfoAssetInfoFromCache == null) {
            String[] preferredFlavors = getPreferredFlavors();
            if (preferredFlavors == null || preferredFlavors.length == 0) {
                throw new IOException(new IllegalStateException("No asset flavors specified"));
            }
            return assetInfoFromCacheByOtherProtectionType(j10, preferredFlavors);
        }
        requestLease(shouldWaitForLease(false, true));
        String playbackStoreId = this.mediaItem.getPlaybackStoreId();
        String title = this.mediaItem.getTitle();
        StringBuilder sb2 = new StringBuilder("Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_PASTIS_FMP4. id = ");
        sb2.append(playbackStoreId);
        sb2.append(", title = ");
        sb2.append(title);
        return mediaAssetInfoAssetInfoFromCache;
    }

    private MediaAssetInfo assetInfoFromNetwork(long j10, String str, String[] strArr, int i10) throws UnhandledDialogException {
        try {
            return assetInfoFromPurchasePlaybackRequest(j10, str, strArr, i10);
        } catch (RuntimeException e10) {
            e10.getMessage();
            C4446c.m6770h().m26776a();
            throw e10;
        }
    }

    private MediaAssetInfo assetInfoFromPurchasePlaybackRequest(long j10, String str, String[] strArr, int i10) {
        return PurchaseAssetUtils.INSTANCE.requestPlaybackAsset(j10, BAG_KEY, str, strArr, 2);
    }

    private MediaAssetInfo assetInfoFromWebPlaybackRequest(long j10, String str, int i10) {
        HashMap map = new HashMap();
        map.put("isLibrary", "true");
        map.put("clientType", "3");
        WebPlaybackRequest webPlaybackRequest = new WebPlaybackRequest(this.playerContext.getApplicationContext(), str, map);
        webPlaybackRequest.run();
        return webPlaybackRequest.assetInfoForFlavor(j10, this.mediaItem.getSubscriptionStoreId(), i10);
    }

    @Override // com.apple.android.music.playback.player.mediasource.BaseAssetRequest
    public MediaAssetInfo requestAsset() throws IOException {
        long playbackStoreId = getPlaybackStoreId(this.mediaItem);
        PlaybackStoreConfiguration playbackStoreConfiguration = this.playerContext.getPlaybackStoreConfiguration();
        boolean z10 = this.playerContext.isHlsStreamingEnabled() && playbackStoreConfiguration.isHlsConfigurationValid() && this.mediaItem.getType() == 1;
        String[] preferredFlavors = getPreferredFlavors();
        if (preferredFlavors == null || preferredFlavors.length == 0) {
            throw new IOException(new IllegalStateException("No asset flavors specified"));
        }
        String playbackStoreId2 = this.mediaItem.getPlaybackStoreId();
        String title = this.mediaItem.getTitle();
        int type = this.mediaItem.getType();
        boolean zIsHlsStreamingEnabled = this.playerContext.isHlsStreamingEnabled();
        boolean zIsHlsConfigurationValid = playbackStoreConfiguration.isHlsConfigurationValid();
        String string = Arrays.toString(preferredFlavors);
        StringBuilder sbM226b = C0087m.m226b("requestAsset() playbackStoreId: ", playbackStoreId2, ", title: ", title, ", itemType:");
        sbM226b.append(type);
        sbM226b.append(", isHlsStreamingEnabled: ");
        sbM226b.append(zIsHlsStreamingEnabled);
        sbM226b.append(", isHlsConfigurationValid: ");
        sbM226b.append(zIsHlsConfigurationValid);
        sbM226b.append(", preferredFlavors: ");
        sbM226b.append(string);
        sbM226b.append(", endpointType: 2");
        MediaAssetInfo mediaAssetInfoAssetInfoFromDownload = assetInfoFromDownload(this.mediaItem, 2, 1);
        if (mediaAssetInfoAssetInfoFromDownload != null) {
            requestLease(shouldWaitForLease(true, false));
            C0087m.m226b("Using asset info from download: id = ", this.mediaItem.getPlaybackStoreId(), ", title = ", this.mediaItem.getTitle(), ", assetInfo: ").append(mediaAssetInfoAssetInfoFromDownload);
            throwIfAgeVerificationNeeded();
            return mediaAssetInfoAssetInfoFromDownload;
        }
        MediaAssetInfo mediaAssetInfoAssetInfoFromCacheByPastisProtectionType = z10 ? assetInfoFromCacheByPastisProtectionType(playbackStoreId, preferredFlavors) : assetInfoFromCacheByOtherProtectionType(playbackStoreId, preferredFlavors);
        if (mediaAssetInfoAssetInfoFromCacheByPastisProtectionType != null) {
            C0087m.m226b("Using asset info from cache: id = ", this.mediaItem.getPlaybackStoreId(), ", title = ", this.mediaItem.getTitle(), ", assetInfo: ").append(mediaAssetInfoAssetInfoFromCacheByPastisProtectionType);
            throwIfAgeVerificationNeeded();
            return mediaAssetInfoAssetInfoFromCacheByPastisProtectionType;
        }
        if (!this.playerContext.canMakeNetworkRequestWithCurrentConditions()) {
            throw new NetworkConnectionDeniedException("Network is unreachable with current settings");
        }
        checkCaptivePortal();
        String playbackEndpointParams = this.mediaItem.getPlaybackEndpointParams();
        if (playbackEndpointParams == null || playbackEndpointParams.isEmpty()) {
            throw new IOException(new IllegalArgumentException("Invalid request parameters specified"));
        }
        MediaAssetInfo mediaAssetInfoAssetInfoFromNetwork = assetInfoFromNetwork(playbackStoreId, playbackEndpointParams, preferredFlavors, 2);
        if (mediaAssetInfoAssetInfoFromNetwork != null) {
            requestLease(shouldWaitForLease(false, false));
            return mediaAssetInfoAssetInfoFromNetwork;
        }
        MediaAssetNotFoundException mediaAssetNotFoundException = new MediaAssetNotFoundException(this.mediaItem);
        C18088c.m24076c(mediaAssetNotFoundException);
        throw mediaAssetNotFoundException;
    }
}
