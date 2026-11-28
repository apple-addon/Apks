package com.apple.android.music.playback.player.mediasource;

import android.os.Looper;
import android.os.OperationCanceledException;
import com.apple.android.music.playback.configurations.PlaybackStoreConfiguration;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.model.MediaAssetNotFoundException;
import com.apple.android.music.playback.model.NetworkConnectionDeniedException;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.cache.MediaAssetCacheManager;
import com.apple.android.music.playback.player.fastplayback.FastPlaybackCache;
import java.io.IOException;
import java.util.Arrays;
import java.util.Objects;
import p006A6.C0087m;
import p603dc.C18088c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class LeaseAssetRequest extends BaseAssetRequest {
    private static final String TAG = "LeaseAssetRequest";

    public LeaseAssetRequest(PlayerMediaItem playerMediaItem, MediaPlayerContext mediaPlayerContext, PlaybackLeaseManager playbackLeaseManager, AssetFlavorSelector assetFlavorSelector, Looper looper, AssetRequestCallback assetRequestCallback) {
        super(playerMediaItem, mediaPlayerContext, playbackLeaseManager, assetFlavorSelector, looper, assetRequestCallback);
    }

    private MediaAssetInfo assetInfoFromCacheByOtherProtectionType(long j10, String[] strArr, PlaybackStoreConfiguration playbackStoreConfiguration) throws IOException {
        MediaAssetInfo mediaAssetInfoAssetInfoFromCache = assetInfoFromCache(j10, strArr, 3);
        if (mediaAssetInfoAssetInfoFromCache == null) {
            return null;
        }
        String playbackStoreId = this.mediaItem.getPlaybackStoreId();
        String title = this.mediaItem.getTitle();
        StringBuilder sb2 = new StringBuilder("Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_SUBSCRIPTION. id = ");
        sb2.append(playbackStoreId);
        sb2.append(", title = ");
        sb2.append(title);
        return mediaAssetInfoAssetInfoFromCache;
    }

    private MediaAssetInfo assetInfoFromCacheByPastisProtectionType(long j10, String[] strArr, PlaybackStoreConfiguration playbackStoreConfiguration) throws IOException {
        MediaAssetInfo mediaAssetInfoAssetInfoFromCache = assetInfoFromCache(j10, strArr, 7);
        if (mediaAssetInfoAssetInfoFromCache == null) {
            return assetInfoFromCacheByOtherProtectionType(j10, strArr, playbackStoreConfiguration);
        }
        String playbackStoreId = this.mediaItem.getPlaybackStoreId();
        String title = this.mediaItem.getTitle();
        StringBuilder sb2 = new StringBuilder("Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_PASTIS_FMP4. id = ");
        sb2.append(playbackStoreId);
        sb2.append(", title = ");
        sb2.append(title);
        return mediaAssetInfoAssetInfoFromCache;
    }

    private MediaAssetInfo assetInfoFromNetwork(long j10, String[] strArr, PlaybackStoreConfiguration playbackStoreConfiguration) {
        String title = this.mediaItem.getTitle();
        String string = Arrays.toString(strArr);
        StringBuilder sb2 = new StringBuilder("assetInfoFromNetwork() called with: title=");
        sb2.append(title);
        sb2.append(", playbackStoreId=");
        sb2.append(j10);
        sb2.append(", sortedPreferredFlavors=");
        sb2.append(string);
        for (String str : strArr) {
            MediaAssetInfo mediaAssetInfoAssetInfoFromFastPlaybackData = assetInfoFromFastPlaybackData(j10, str, playbackStoreConfiguration);
            if (mediaAssetInfoAssetInfoFromFastPlaybackData != null) {
                String title2 = this.mediaItem.getTitle();
                StringBuilder sb3 = new StringBuilder("assetInfoFromNetwork() found FastPlayback for title: ");
                sb3.append(title2);
                sb3.append(", playbackStoreId: ");
                sb3.append(j10);
                sb3.append(", flavor: ");
                sb3.append(str);
                sb3.append(", mediaAssetInfo: ");
                sb3.append(mediaAssetInfoAssetInfoFromFastPlaybackData);
                return mediaAssetInfoAssetInfoFromFastPlaybackData;
            }
        }
        MediaAssetInfo mediaAssetInfoAssetInfoFromMediaApi = assetInfoFromMediaApi(j10, strArr, playbackStoreConfiguration);
        if (mediaAssetInfoAssetInfoFromMediaApi != null) {
            return mediaAssetInfoAssetInfoFromMediaApi;
        }
        try {
            MediaAssetInfo mediaAssetInfoRequestAsset = this.leaseManager.requestAsset(j10, this.mediaItem.getPlaybackQueryParams(), strArr);
            if (mediaAssetInfoRequestAsset != null) {
                mediaAssetInfoRequestAsset.getFlavor();
                mediaAssetInfoRequestAsset.toString();
                return mediaAssetInfoRequestAsset;
            }
        } catch (OperationCanceledException e10) {
            e10.toString();
        } catch (Exception e11) {
            e11.toString();
        }
        C0087m.m226b("assetInfoFromNetwork() could not find any available asset. playbackStoreId: ", this.mediaItem.getPlaybackStoreId(), ", title: ", this.mediaItem.getTitle(), ", sortedPreferredFlavors: ").append(Arrays.toString(strArr));
        return null;
    }

    private MediaAssetInfo assetInfoFromTrailerMediaItem(PlayerMediaItem playerMediaItem) {
        Objects.toString(playerMediaItem);
        MediaAssetInfo mediaAssetInfo = new MediaAssetInfo(0L, 0L, MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_SD_MUSIC_VIDEO, 3, 1, MediaAssetInfo.MediaAssetInfoType.UNKNOWN);
        mediaAssetInfo.setDownloadUrl(playerMediaItem.getAssetUrl());
        return mediaAssetInfo;
    }

    private boolean shouldUseAssetForPlayback(MediaAssetInfo mediaAssetInfo, String[] strArr) {
        return Objects.equals(mediaAssetInfo.getFlavor(), strArr[0]) || !this.playerContext.canMakeNetworkRequestWithCurrentConditions();
    }

    @Override // com.apple.android.music.playback.player.mediasource.BaseAssetRequest
    public void postRequestAsset(MediaAssetInfo mediaAssetInfo) {
        Objects.toString(mediaAssetInfo);
        if (mediaAssetInfo == null || !(mediaAssetInfo.getType() == MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD_WITH_MINISINF || mediaAssetInfo.getType() == MediaAssetInfo.MediaAssetInfoType.CACHE_WITH_MINISINF)) {
            obtainMessage(3, mediaAssetInfo).sendToTarget();
            return;
        }
        try {
            long playbackStoreId = getPlaybackStoreId(this.mediaItem);
            String[] preferredFlavors = getPreferredFlavors();
            if (preferredFlavors == null || preferredFlavors.length == 0) {
                throw new IOException(new IllegalStateException("No asset flavors specified"));
            }
            MediaAssetInfo mediaAssetInfoRequestAsset = this.leaseManager.requestAsset(playbackStoreId, this.mediaItem.getPlaybackQueryParams(), preferredFlavors);
            if (mediaAssetInfoRequestAsset == null) {
                return;
            }
            MediaAssetCacheManager.INSTANCE.addAssetInfo(mediaAssetInfoRequestAsset);
            String playbackStoreId2 = this.mediaItem.getPlaybackStoreId();
            String flavor = mediaAssetInfoRequestAsset.getFlavor();
            FastPlaybackCache.INSTANCE.cleanCache(playbackStoreId2, flavor);
            String[] strArr = MediaAssetFlavorType.AUDIO_FLAVORS_SORTED;
            for (int length = strArr.length - 1; length >= 0; length--) {
                String str = strArr[length];
                if (str.equals(flavor)) {
                    break;
                }
                MediaAssetCacheManager.INSTANCE.removeAsset(playbackStoreId, str);
            }
            obtainMessage(3, mediaAssetInfoRequestAsset).sendToTarget();
        } catch (OperationCanceledException e10) {
            e10.toString();
            obtainMessage(4, e10).sendToTarget();
        } catch (Exception e11) {
            e11.toString();
            obtainMessage(4, e11).sendToTarget();
        }
    }

    @Override // com.apple.android.music.playback.player.mediasource.BaseAssetRequest
    public MediaAssetInfo requestAsset() throws IOException {
        long j10;
        MediaAssetInfo mediaAssetInfoAssetInfoFromCacheByOtherProtectionType;
        String assetUrl = this.mediaItem.getAssetUrl();
        String.format("requestAsset() title: %s, type: %d, assetUrl: %s", this.mediaItem.getTitle(), Integer.valueOf(this.mediaItem.getType()), assetUrl);
        if (this.mediaItem.getType() == 7 && assetUrl != null && !assetUrl.isEmpty()) {
            return assetInfoFromTrailerMediaItem(this.mediaItem);
        }
        long playbackStoreId = getPlaybackStoreId(this.mediaItem);
        boolean z10 = this.playerContext.getCrossFadeState() != 2;
        if (z10) {
            fetchAudioAnalysisIfAvailable(this.mediaItem);
        }
        PlaybackStoreConfiguration playbackStoreConfiguration = this.playerContext.getPlaybackStoreConfiguration();
        boolean z11 = this.playerContext.isHlsStreamingEnabled() && playbackStoreConfiguration.isHlsConfigurationValid() && this.mediaItem.getType() == 1;
        String[] preferredFlavors = getPreferredFlavors();
        if (preferredFlavors == null || preferredFlavors.length == 0) {
            throw new IOException(new IllegalStateException("No asset flavors specified"));
        }
        int i10 = z11 ? 7 : 3;
        String title = this.mediaItem.getTitle();
        String playbackStoreId2 = this.mediaItem.getPlaybackStoreId();
        int type = this.mediaItem.getType();
        boolean zIsHlsStreamingEnabled = this.playerContext.isHlsStreamingEnabled();
        boolean zIsHlsConfigurationValid = playbackStoreConfiguration.isHlsConfigurationValid();
        String string = Arrays.toString(preferredFlavors);
        StringBuilder sbM226b = C0087m.m226b("requestAsset() title: ", title, ", playbackStoreId: ", playbackStoreId2, ", itemType:");
        sbM226b.append(type);
        sbM226b.append(", isHlsStreamingEnabled: ");
        sbM226b.append(zIsHlsStreamingEnabled);
        sbM226b.append(", isHlsConfigurationValid: ");
        sbM226b.append(zIsHlsConfigurationValid);
        sbM226b.append(", preferredFlavors: ");
        sbM226b.append(string);
        sbM226b.append(", shouldPlayHlsStream: ");
        sbM226b.append(z11);
        sbM226b.append(", endpointType: 3, protectionType: ");
        sbM226b.append(i10);
        sbM226b.append(", shouldFetchAudioAnalysis: ");
        sbM226b.append(z10);
        MediaAssetInfo mediaAssetInfoAssetInfoFromDownload = assetInfoFromDownload(this.mediaItem, 3, i10);
        if (mediaAssetInfoAssetInfoFromDownload != null) {
            boolean zShouldWaitForLease = shouldWaitForLease(true, false);
            String.format("requestAsset() Using downloadedAssetInfo. title = %s, id = %d, shouldWaitForLease = %s, downloadedAssetInfo: %s", this.mediaItem.getTitle(), Long.valueOf(playbackStoreId), Boolean.valueOf(zShouldWaitForLease), mediaAssetInfoAssetInfoFromDownload);
            throwIfAgeVerificationNeeded();
            requestLease(zShouldWaitForLease);
            return mediaAssetInfoAssetInfoFromDownload;
        }
        if (z11) {
            j10 = playbackStoreId;
            mediaAssetInfoAssetInfoFromCacheByOtherProtectionType = assetInfoFromCacheByPastisProtectionType(j10, preferredFlavors, playbackStoreConfiguration);
        } else {
            j10 = playbackStoreId;
            mediaAssetInfoAssetInfoFromCacheByOtherProtectionType = assetInfoFromCacheByOtherProtectionType(j10, preferredFlavors, playbackStoreConfiguration);
        }
        if (mediaAssetInfoAssetInfoFromCacheByOtherProtectionType != null && shouldUseAssetForPlayback(mediaAssetInfoAssetInfoFromCacheByOtherProtectionType, preferredFlavors)) {
            boolean zShouldWaitForLease2 = shouldWaitForLease(false, true);
            StringBuilder sbM226b2 = C0087m.m226b("requestAsset() Using cachedAssetInfo title = ", this.mediaItem.getTitle(), ", id = ", this.mediaItem.getPlaybackStoreId(), ", shouldWaitForLease: ");
            sbM226b2.append(zShouldWaitForLease2);
            sbM226b2.append(", assetInfo: ");
            sbM226b2.append(mediaAssetInfoAssetInfoFromCacheByOtherProtectionType);
            throwIfAgeVerificationNeeded();
            requestLease(zShouldWaitForLease2);
            return mediaAssetInfoAssetInfoFromCacheByOtherProtectionType;
        }
        String title2 = this.mediaItem.getTitle();
        StringBuilder sb2 = new StringBuilder("requestAsset() No cache/download for title: ");
        sb2.append(title2);
        sb2.append(", playbackStoreId: ");
        sb2.append(j10);
        sb2.append(". Fetching from network.");
        if (!this.playerContext.canMakeNetworkRequestWithCurrentConditions()) {
            throw new NetworkConnectionDeniedException("Network is unreachable with current settings");
        }
        MediaAssetInfo mediaAssetInfoAssetInfoFromNetwork = assetInfoFromNetwork(j10, preferredFlavors, playbackStoreConfiguration);
        if (mediaAssetInfoAssetInfoFromNetwork == null) {
            MediaAssetNotFoundException mediaAssetNotFoundException = new MediaAssetNotFoundException(this.mediaItem);
            C18088c.m24076c(mediaAssetNotFoundException);
            throw mediaAssetNotFoundException;
        }
        boolean zShouldWaitForLease3 = shouldWaitForLease(false, false);
        StringBuilder sbM226b3 = C0087m.m226b("requestAsset() Using assetInfo fetched from network. title = ", this.mediaItem.getTitle(), ", id = ", this.mediaItem.getPlaybackStoreId(), ", shouldWaitForLease: ");
        sbM226b3.append(zShouldWaitForLease3);
        sbM226b3.append(", assetInfo: ");
        sbM226b3.append(mediaAssetInfoAssetInfoFromNetwork);
        requestLease(zShouldWaitForLease3);
        return mediaAssetInfoAssetInfoFromNetwork;
    }
}
