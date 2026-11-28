package com.apple.android.music.playback.player.mediasource;

import android.os.Looper;
import android.webkit.URLUtil;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.model.MediaAssetNotFoundException;
import com.apple.android.music.playback.model.NetworkConnectionDeniedException;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.cache.MediaAssetCacheManager;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class AccountLessAssetRequest extends BaseAssetRequest {
    private static final String TAG = "AccountLessAssetRequest";

    public AccountLessAssetRequest(PlayerMediaItem playerMediaItem, MediaPlayerContext mediaPlayerContext, PlaybackLeaseManager playbackLeaseManager, AssetFlavorSelector assetFlavorSelector, Looper looper, AssetRequestCallback assetRequestCallback) {
        super(playerMediaItem, mediaPlayerContext, playbackLeaseManager, assetFlavorSelector, looper, assetRequestCallback);
    }

    private MediaAssetInfo assetInfoFromItem(PlayerMediaItem playerMediaItem) throws IOException {
        String assetUrl;
        if (playerMediaItem.getType() != 7 || (assetUrl = playerMediaItem.getAssetUrl()) == null || assetUrl.isEmpty()) {
            return null;
        }
        long playbackStoreId = getPlaybackStoreId(playerMediaItem);
        MediaAssetInfo mediaAssetInfo = new MediaAssetInfo(playbackStoreId, playbackStoreId, (playerMediaItem.getType() == 1 || playerMediaItem.getType() == 5) ? MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HIGH_BITRATE : MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_480P, 3, 1, URLUtil.isFileUrl(assetUrl) ? MediaAssetInfo.MediaAssetInfoType.CACHED : MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD);
        mediaAssetInfo.setDownloadUrl(assetUrl);
        return mediaAssetInfo;
    }

    @Override // com.apple.android.music.playback.player.mediasource.BaseAssetRequest
    public MediaAssetInfo requestAsset() throws IOException {
        MediaAssetInfo mediaAssetInfoAssetInfoFromItem = assetInfoFromItem(this.mediaItem);
        if (mediaAssetInfoAssetInfoFromItem != null) {
            return mediaAssetInfoAssetInfoFromItem;
        }
        long playbackStoreId = getPlaybackStoreId(this.mediaItem);
        String[] preferredFlavors = getPreferredFlavors();
        if (preferredFlavors == null || preferredFlavors.length == 0) {
            throw new IOException(new IllegalStateException("No asset flavors specified"));
        }
        String.format("Requesting asset: id = %d, title = %s, flavors = %s", Long.valueOf(playbackStoreId), this.mediaItem.getTitle(), Arrays.toString(preferredFlavors));
        String str = (isCellularDataSaverEnabled() || this.playerContext.isConnectedToWifi()) ? preferredFlavors[0] : preferredFlavors[preferredFlavors.length - 1];
        MediaAssetInfo assetInfo = MediaAssetCacheManager.getAssetInfo(playbackStoreId, 3, str);
        if (assetInfo != null) {
            throwIfAgeVerificationNeeded();
            return assetInfo;
        }
        MediaAssetInfo assetInfo2 = MediaAssetCacheManager.getAssetInfo(playbackStoreId, 1, str);
        if (assetInfo2 != null) {
            throwIfAgeVerificationNeeded();
            return assetInfo2;
        }
        if (!this.playerContext.canMakeNetworkRequestWithCurrentConditions()) {
            throw new NetworkConnectionDeniedException("Network is unreachable with current settings");
        }
        AccountlessPlaybackRequest accountlessPlaybackRequest = new AccountlessPlaybackRequest(Long.parseLong(this.mediaItem.getPlaybackStoreId()));
        accountlessPlaybackRequest.run();
        MediaAssetInfo mediaAssetInfoAssetInfoForFlavor = accountlessPlaybackRequest.assetInfoForFlavor(preferredFlavors);
        if (mediaAssetInfoAssetInfoForFlavor == null || mediaAssetInfoAssetInfoForFlavor.getDownloadUrl() == null || mediaAssetInfoAssetInfoForFlavor.getDownloadUrl().isEmpty()) {
            throw new MediaAssetNotFoundException(this.mediaItem);
        }
        return mediaAssetInfoAssetInfoForFlavor;
    }
}
