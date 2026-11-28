package com.apple.android.music.playback.player.mediasource;

import android.net.Uri;
import android.util.Pair;
import com.apple.android.music.playback.model.PlayerHlsMediaItem;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerRadioMediaItem;
import com.apple.android.music.playback.player.PlaybackEventControl;
import com.apple.android.music.playback.player.PlayerMediaItemPositionProvider;
import com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory;
import com.google.android.exoplayer2.drm.appledrm.DrmManager;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerMediaSourceFactory {
    public static final int CONNECT_TIMEOUT = 4000;
    public static final int READ_LONG_TIMEOUT = 10000;
    public static final int READ_TIMEOUT = 2000;
    private static final String TAG = "PlayerMediaSourceFactory";

    private static MediaSource createHlsMediaSource(PlayerHlsMediaItem playerHlsMediaItem, PlayerDataSourceFactory playerDataSourceFactory, String[] strArr, PlaybackEventControl playbackEventControl, TransferListener transferListener, MediaSourcePrepareListener mediaSourcePrepareListener, DrmManager drmManager) {
        Pair<String, String> assetUrlForPreferredFlavor = playerHlsMediaItem.getAssetUrlForPreferredFlavor(strArr);
        String keyServerUrl = playerHlsMediaItem.getKeyServerUrl(strArr);
        String keyCertUrl = playerHlsMediaItem.getKeyCertUrl(strArr);
        Uri uri = null;
        if (assetUrlForPreferredFlavor == null || assetUrlForPreferredFlavor.first == null) {
            return null;
        }
        String strUrl = playerHlsMediaItem.url();
        String strMo17001id = playerHlsMediaItem.mo17001id();
        Uri uri2 = Uri.parse((String) assetUrlForPreferredFlavor.first);
        Uri uri3 = (keyServerUrl == null || keyServerUrl.isEmpty()) ? null : Uri.parse(keyServerUrl);
        if (keyCertUrl != null && !keyCertUrl.isEmpty()) {
            uri = Uri.parse(keyCertUrl);
        }
        return new PlayerHlsMediaSource(strMo17001id, strUrl, uri2, playerDataSourceFactory, uri3, uri, (String) assetUrlForPreferredFlavor.second, playbackEventControl, transferListener, mediaSourcePrepareListener, drmManager);
    }

    private static MediaSource createM3uMediaSource(PlayerMediaItem playerMediaItem, PlayerDataSourceFactory playerDataSourceFactory, String[] strArr, PlaybackEventControl playbackEventControl, MediaSourcePrepareListener mediaSourcePrepareListener) {
        Object obj;
        Pair<String, String> assetUrlForPreferredFlavor = playerMediaItem.getAssetUrlForPreferredFlavor(strArr);
        if (assetUrlForPreferredFlavor == null || (obj = assetUrlForPreferredFlavor.first) == null) {
            return null;
        }
        return new PlayerM3uMediaSource(playerMediaItem.getUrl(), Uri.parse((String) obj), playerDataSourceFactory, (String) assetUrlForPreferredFlavor.second, playbackEventControl, mediaSourcePrepareListener);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0079  */
    public static MediaSource createMediaSource(PlayerMediaItem playerMediaItem, PlayerDataSourceFactory playerDataSourceFactory, PlaybackAssetRequestManager playbackAssetRequestManager, PlayerMediaItemPositionProvider playerMediaItemPositionProvider, PlaybackEventControl playbackEventControl, String str, TransferListener transferListener, MediaSourcePrepareListener mediaSourcePrepareListener, DrmManager drmManager) {
        MediaSourcePrepareListener mediaSourcePrepareListener2;
        MediaSource mediaSourceCreatePlsMediaSource;
        if (playerMediaItem instanceof PlayerRadioMediaItem) {
            String[] strArrPreferredFlavorsForAudio = playbackAssetRequestManager.getFlavorSelector().preferredFlavorsForAudio();
            PlayerRadioMediaItem playerRadioMediaItem = (PlayerRadioMediaItem) playerMediaItem;
            PlayerMediaItem mediaItem = playerRadioMediaItem.getMediaItem(strArrPreferredFlavorsForAudio);
            PlayerRadioMediaItem.StreamType streamType = ((PlayerRadioMediaItem) mediaItem).getStreamType();
            if (streamType == PlayerRadioMediaItem.StreamType.HLS) {
                playerDataSourceFactory.setConnectTimeout(4000);
                playerDataSourceFactory.setReadTimeout(2000);
                mediaSourceCreatePlsMediaSource = createHlsMediaSource((PlayerHlsMediaItem) mediaItem, playerDataSourceFactory, strArrPreferredFlavorsForAudio, playbackEventControl, transferListener, mediaSourcePrepareListener, drmManager);
                mediaSourcePrepareListener2 = mediaSourcePrepareListener;
            } else {
                mediaSourcePrepareListener2 = mediaSourcePrepareListener;
                if (streamType == PlayerRadioMediaItem.StreamType.M3U) {
                    playerDataSourceFactory.setConnectTimeout(4000);
                    playerDataSourceFactory.setReadTimeout(2000);
                    mediaSourceCreatePlsMediaSource = createM3uMediaSource(mediaItem, playerDataSourceFactory, strArrPreferredFlavorsForAudio, playbackEventControl, mediaSourcePrepareListener2);
                } else if (streamType == PlayerRadioMediaItem.StreamType.Shoutcast) {
                    playerDataSourceFactory.setConnectTimeout(4000);
                    playerDataSourceFactory.setReadTimeout(10000);
                    mediaSourceCreatePlsMediaSource = createUrlStreamMediaSource(mediaItem, playerDataSourceFactory, strArrPreferredFlavorsForAudio, playbackEventControl, mediaSourcePrepareListener2);
                } else if (streamType == PlayerRadioMediaItem.StreamType.PLS) {
                    playerDataSourceFactory.setConnectTimeout(4000);
                    playerDataSourceFactory.setReadTimeout(2000);
                    mediaSourceCreatePlsMediaSource = createPlsMediaSource(mediaItem, playerDataSourceFactory, strArrPreferredFlavorsForAudio, playbackEventControl, mediaSourcePrepareListener2);
                } else {
                    Objects.toString(playerRadioMediaItem.getStreamType());
                }
            }
            if (mediaSourceCreatePlsMediaSource != null) {
                return mediaSourceCreatePlsMediaSource;
            }
            playerDataSourceFactory.setConnectTimeout(4000);
            playerDataSourceFactory.setReadTimeout(2000);
            return new PlaybackAssetMediaSource(playerMediaItem, playerDataSourceFactory, playbackAssetRequestManager, playerMediaItemPositionProvider, playbackEventControl, str, mediaSourcePrepareListener2, drmManager);
        }
        mediaSourcePrepareListener2 = mediaSourcePrepareListener;
        mediaSourceCreatePlsMediaSource = null;
        if (mediaSourceCreatePlsMediaSource != null) {
            return mediaSourceCreatePlsMediaSource;
        }
        playerDataSourceFactory.setConnectTimeout(4000);
        playerDataSourceFactory.setReadTimeout(2000);
        return new PlaybackAssetMediaSource(playerMediaItem, playerDataSourceFactory, playbackAssetRequestManager, playerMediaItemPositionProvider, playbackEventControl, str, mediaSourcePrepareListener2, drmManager);
    }

    private static MediaSource createPlsMediaSource(PlayerMediaItem playerMediaItem, PlayerDataSourceFactory playerDataSourceFactory, String[] strArr, PlaybackEventControl playbackEventControl, MediaSourcePrepareListener mediaSourcePrepareListener) {
        Object obj;
        Pair<String, String> assetUrlForPreferredFlavor = playerMediaItem.getAssetUrlForPreferredFlavor(strArr);
        if (assetUrlForPreferredFlavor == null || (obj = assetUrlForPreferredFlavor.first) == null) {
            return null;
        }
        return new PlayerPlsMediaSource(playerMediaItem.getUrl(), Uri.parse((String) obj), playerDataSourceFactory, (String) assetUrlForPreferredFlavor.second, playbackEventControl, mediaSourcePrepareListener);
    }

    private static MediaSource createUrlStreamMediaSource(PlayerMediaItem playerMediaItem, PlayerDataSourceFactory playerDataSourceFactory, String[] strArr, PlaybackEventControl playbackEventControl, MediaSourcePrepareListener mediaSourcePrepareListener) {
        Object obj;
        Pair<String, String> assetUrlForPreferredFlavor = playerMediaItem.getAssetUrlForPreferredFlavor(strArr);
        if (assetUrlForPreferredFlavor == null || (obj = assetUrlForPreferredFlavor.first) == null) {
            return null;
        }
        return new PlayerUrlStreamMediaSource(playerMediaItem.getUrl(), Uri.parse((String) obj), playerDataSourceFactory, (String) assetUrlForPreferredFlavor.second, playbackEventControl, mediaSourcePrepareListener);
    }
}
