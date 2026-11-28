package com.apple.android.music.playback.player.mediasource;

import android.net.ConnectivityManager;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import p108F.C1199a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class AssetFlavorSelector {
    private static final Map<String, Integer> BITRATES;
    private static final String TAG = "AssetFlavorSelector";
    private final BandwidthMeter bandwidthMonitor;
    private final ConnectivityManager connectivityManager;
    private final MediaPlayerContext playerContext;
    private static final String[] DEFAULT_AUDIO_FLAVORS_WIFI = {MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HIGH_BITRATE_LIGHTWEIGHT, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_LOW_BITRATE, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_ULTRA_LOW_BITRATE};
    private static final String[] DEFAULT_AUDIO_FLAVORS_DATA_SAVER = {MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_ULTRA_LOW_BITRATE, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_LOW_BITRATE, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HIGH_BITRATE_LIGHTWEIGHT};
    private static final String[] DEFAULT_AUDIO_FLAVORS_CELLULAR = {MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_LOW_BITRATE, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_ULTRA_LOW_BITRATE};
    private static final String[] DEFAULT_VIDEO_FLAVORS_WIFI = {MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_720P, MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_HD_MUSIC_VIDEO, MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_480P, MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_SD_MUSIC_VIDEO};
    private static final String[] DEFAULT_VIDEO_FLAVORS_DATA_SAVER = {MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_SD_MUSIC_VIDEO, MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_480P, MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_HD_MUSIC_VIDEO, MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_720P};
    private static final String[] DEFAULT_VIDEO_FLAVORS_CELLULAR = {MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_480P, MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_SD_MUSIC_VIDEO};

    static {
        C1199a c1199a = new C1199a(4);
        BITRATES = c1199a;
        c1199a.put(MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HIGH_BITRATE, 320);
        c1199a.put(MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HIGH_BITRATE_LIGHTWEIGHT, 320);
        c1199a.put(MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_LOW_BITRATE, 128);
        c1199a.put(MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_ULTRA_LOW_BITRATE, 64);
        c1199a.put(MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_720P, 5000);
        c1199a.put(MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_HD_MUSIC_VIDEO, 5000);
        c1199a.put(MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_480P, 3000);
        c1199a.put(MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_SD_MUSIC_VIDEO, 3000);
    }

    public AssetFlavorSelector(MediaPlayerContext mediaPlayerContext, BandwidthMeter bandwidthMeter) {
        this.playerContext = mediaPlayerContext;
        this.bandwidthMonitor = bandwidthMeter;
        this.connectivityManager = (ConnectivityManager) mediaPlayerContext.getApplicationContext().getSystemService("connectivity");
    }

    private String[] addHlsWithOrdering(String[] strArr, boolean z10) {
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[z10 ? 0 : strArr.length] = MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS;
        System.arraycopy(strArr, 0, strArr2, z10 ? 1 : 0, strArr.length);
        return strArr2;
    }

    private String[] adjustAudioFlavorSelection(String[] strArr) {
        Arrays.toString(strArr);
        long bitrateEstimate = this.bandwidthMonitor.getBitrateEstimate();
        if (bitrateEstimate == -1) {
            return strArr;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            Integer num = BITRATES.get(str);
            if (num == null || num.intValue() <= bitrateEstimate) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_ULTRA_LOW_BITRATE);
        }
        Arrays.toString(arrayList.toArray());
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private String[] adjustVideoFlavorSelection(String[] strArr) {
        long bitrateEstimate = this.bandwidthMonitor.getBitrateEstimate();
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            Integer num = BITRATES.get(str);
            if (this.playerContext.canPlayVideoFlavorType(str) && (bitrateEstimate == -1 || num == null || num.intValue() <= bitrateEstimate)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
            boolean zIsConnectedToWifi = this.playerContext.isConnectedToWifi();
            if ((zIsConnectedToWifi || !mediaPlaybackPreferences.isCellularDataSaverEnabled()) && !(mediaPlaybackPreferences.isDebugBuild() && mediaPlaybackPreferences.isForceCellularDataSaverEnabled())) {
                arrayList.add(MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_480P);
                arrayList.add(MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_SD_MUSIC_VIDEO);
            } else {
                if (!zIsConnectedToWifi) {
                    mediaPlaybackPreferences.isCellularDataSaverEnabled();
                }
                if (mediaPlaybackPreferences.isDebugBuild()) {
                    mediaPlaybackPreferences.isForceCellularDataSaverEnabled();
                }
                arrayList.add(MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_SD_MUSIC_VIDEO);
                arrayList.add(MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_480P);
            }
        }
        Arrays.toString(arrayList.toArray());
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private String[] preferredFlavorsForVideo() {
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        mediaPlaybackPreferences.isDebugBuild();
        mediaPlaybackPreferences.isForceCellularDataSaverEnabled();
        if (mediaPlaybackPreferences.isDebugBuild() && mediaPlaybackPreferences.isForceCellularDataSaverEnabled()) {
            String[] strArr = DEFAULT_VIDEO_FLAVORS_DATA_SAVER;
            Arrays.toString(strArr);
            return adjustVideoFlavorSelection(strArr);
        }
        if (!this.playerContext.canMakeNetworkRequestWithCurrentConditions()) {
            String[] strArr2 = DEFAULT_VIDEO_FLAVORS_WIFI;
            Arrays.toString(strArr2);
            return strArr2;
        }
        if (this.playerContext.isConnectedToWifi()) {
            return adjustVideoFlavorSelection(DEFAULT_VIDEO_FLAVORS_WIFI);
        }
        this.playerContext.shouldPlayHighQualityAssetOnCellular();
        if (this.playerContext.shouldPlayHighQualityAssetOnCellular()) {
            return adjustVideoFlavorSelection(DEFAULT_VIDEO_FLAVORS_WIFI);
        }
        mediaPlaybackPreferences.isCellularDataSaverEnabled();
        return mediaPlaybackPreferences.isCellularDataSaverEnabled() ? adjustVideoFlavorSelection(DEFAULT_VIDEO_FLAVORS_DATA_SAVER) : adjustVideoFlavorSelection(DEFAULT_VIDEO_FLAVORS_CELLULAR);
    }

    public String[] preferredFlavorsForAudio() {
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        boolean z10 = this.playerContext.isHlsStreamingEnabled() && this.playerContext.getPlaybackStoreConfiguration().isHlsConfigurationValid();
        mediaPlaybackPreferences.isDebugBuild();
        mediaPlaybackPreferences.isForceCellularDataSaverEnabled();
        if (mediaPlaybackPreferences.isDebugBuild() && mediaPlaybackPreferences.isForceCellularDataSaverEnabled()) {
            return addHlsWithOrdering(adjustAudioFlavorSelection(DEFAULT_AUDIO_FLAVORS_DATA_SAVER), z10);
        }
        if (!this.playerContext.canMakeNetworkRequestWithCurrentConditions()) {
            String[] strArr = DEFAULT_AUDIO_FLAVORS_WIFI;
            Arrays.toString(strArr);
            return addHlsWithOrdering(strArr, z10);
        }
        if (this.playerContext.isConnectedToWifi()) {
            return addHlsWithOrdering(adjustAudioFlavorSelection(DEFAULT_AUDIO_FLAVORS_WIFI), z10);
        }
        this.playerContext.shouldPlayHighQualityAssetOnCellular();
        if (this.playerContext.shouldPlayHighQualityAssetOnCellular()) {
            return addHlsWithOrdering(adjustAudioFlavorSelection(DEFAULT_AUDIO_FLAVORS_WIFI), z10);
        }
        mediaPlaybackPreferences.isCellularDataSaverEnabled();
        return mediaPlaybackPreferences.isCellularDataSaverEnabled() ? addHlsWithOrdering(adjustAudioFlavorSelection(DEFAULT_AUDIO_FLAVORS_DATA_SAVER), z10) : addHlsWithOrdering(adjustAudioFlavorSelection(DEFAULT_AUDIO_FLAVORS_CELLULAR), z10);
    }

    public String[] preferredFlavorsForMediaItem(PlayerMediaItem playerMediaItem) {
        switch (playerMediaItem.getType()) {
            case 1:
            case 5:
                return preferredFlavorsForAudio();
            case 2:
            case 3:
            case 4:
            case 6:
                return preferredFlavorsForVideo();
            default:
                return null;
        }
    }
}
