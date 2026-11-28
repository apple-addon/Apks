package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class AssetFlavorSelector {
    private static final java.util.Map<java.lang.String, java.lang.Integer> BITRATES = null;
    private static final java.lang.String[] DEFAULT_AUDIO_FLAVORS_CELLULAR = null;
    private static final java.lang.String[] DEFAULT_AUDIO_FLAVORS_DATA_SAVER = null;
    private static final java.lang.String[] DEFAULT_AUDIO_FLAVORS_WIFI = null;
    private static final java.lang.String[] DEFAULT_VIDEO_FLAVORS_CELLULAR = null;
    private static final java.lang.String[] DEFAULT_VIDEO_FLAVORS_DATA_SAVER = null;
    private static final java.lang.String[] DEFAULT_VIDEO_FLAVORS_WIFI = null;
    private static final java.lang.String TAG = "AssetFlavorSelector";
    private final com.google.android.exoplayer2.upstream.BandwidthMeter bandwidthMonitor;
    private final android.net.ConnectivityManager connectivityManager;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;

    static {
            java.lang.String r0 = "LWHQ"
            java.lang.String r1 = "LW"
            java.lang.String r2 = "SLW"
            java.lang.String[] r3 = new java.lang.String[]{r0, r1, r2}
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_AUDIO_FLAVORS_WIFI = r3
            java.lang.String[] r3 = new java.lang.String[]{r2, r1, r0}
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_AUDIO_FLAVORS_DATA_SAVER = r3
            java.lang.String[] r3 = new java.lang.String[]{r1, r2}
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_AUDIO_FLAVORS_CELLULAR = r3
            java.lang.String r3 = "720p"
            java.lang.String r4 = "hdmv"
            java.lang.String r5 = "480p"
            java.lang.String r6 = "sdmv"
            java.lang.String[] r7 = new java.lang.String[]{r3, r4, r5, r6}
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_VIDEO_FLAVORS_WIFI = r7
            java.lang.String[] r7 = new java.lang.String[]{r6, r5, r4, r3}
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_VIDEO_FLAVORS_DATA_SAVER = r7
            java.lang.String[] r7 = new java.lang.String[]{r5, r6}
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_VIDEO_FLAVORS_CELLULAR = r7
            F.a r7 = new F.a
            r8 = 4
            r7.<init>(r8)
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.BITRATES = r7
            r8 = 320(0x140, float:4.48E-43)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            java.lang.String r10 = "HQ"
            r7.put(r10, r9)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r7.put(r0, r8)
            r0 = 128(0x80, float:1.8E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.put(r1, r0)
            r0 = 64
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.put(r2, r0)
            r0 = 5000(0x1388, float:7.006E-42)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r7.put(r3, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.put(r4, r0)
            r0 = 3000(0xbb8, float:4.204E-42)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r7.put(r5, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.put(r6, r0)
            return
    }

    public AssetFlavorSelector(com.apple.android.music.playback.player.MediaPlayerContext r1, com.google.android.exoplayer2.upstream.BandwidthMeter r2) {
            r0 = this;
            r0.<init>()
            r0.playerContext = r1
            r0.bandwidthMonitor = r2
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r2 = "connectivity"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1
            r0.connectivityManager = r1
            return
    }

    private java.lang.String[] addHlsWithOrdering(java.lang.String[] r4, boolean r5) {
            r3 = this;
            int r3 = r4.length
            int r3 = r3 + 1
            java.lang.String[] r3 = new java.lang.String[r3]
            r0 = 0
            if (r5 == 0) goto La
            r1 = r0
            goto Lb
        La:
            int r1 = r4.length
        Lb:
            java.lang.String r2 = "HLS"
            r3[r1] = r2
            int r1 = r4.length
            java.lang.System.arraycopy(r4, r0, r3, r5, r1)
            return r3
    }

    private java.lang.String[] adjustAudioFlavorSelection(java.lang.String[] r8) {
            r7 = this;
            java.util.Arrays.toString(r8)
            com.google.android.exoplayer2.upstream.BandwidthMeter r7 = r7.bandwidthMonitor
            long r0 = r7.getBitrateEstimate()
            r2 = -1
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 != 0) goto L10
            return r8
        L10:
            java.util.ArrayList r7 = new java.util.ArrayList
            int r2 = r8.length
            r7.<init>(r2)
            int r2 = r8.length
            r3 = 0
        L18:
            if (r3 >= r2) goto L35
            r4 = r8[r3]
            java.util.Map<java.lang.String, java.lang.Integer> r5 = com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.BITRATES
            java.lang.Object r5 = r5.get(r4)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L2f
            int r5 = r5.intValue()
            long r5 = (long) r5
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 > 0) goto L32
        L2f:
            r7.add(r4)
        L32:
            int r3 = r3 + 1
            goto L18
        L35:
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L40
            java.lang.String r8 = "SLW"
            r7.add(r8)
        L40:
            java.lang.Object[] r8 = r7.toArray()
            java.util.Arrays.toString(r8)
            int r8 = r7.size()
            java.lang.String[] r8 = new java.lang.String[r8]
            java.lang.Object[] r7 = r7.toArray(r8)
            java.lang.String[] r7 = (java.lang.String[]) r7
            return r7
    }

    private java.lang.String[] adjustVideoFlavorSelection(java.lang.String[] r10) {
            r9 = this;
            com.google.android.exoplayer2.upstream.BandwidthMeter r0 = r9.bandwidthMonitor
            long r0 = r0.getBitrateEstimate()
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r10.length
            r2.<init>(r3)
            int r3 = r10.length
            r4 = 0
        Le:
            if (r4 >= r3) goto L39
            r5 = r10[r4]
            java.util.Map<java.lang.String, java.lang.Integer> r6 = com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.BITRATES
            java.lang.Object r6 = r6.get(r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            com.apple.android.music.playback.player.MediaPlayerContext r7 = r9.playerContext
            boolean r7 = r7.canPlayVideoFlavorType(r5)
            if (r7 == 0) goto L36
            r7 = -1
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 == 0) goto L33
            if (r6 == 0) goto L33
            int r6 = r6.intValue()
            long r6 = (long) r6
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 > 0) goto L36
        L33:
            r2.add(r5)
        L36:
            int r4 = r4 + 1
            goto Le
        L39:
            boolean r10 = r2.isEmpty()
            if (r10 == 0) goto L7e
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r10 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            com.apple.android.music.playback.player.MediaPlayerContext r9 = r9.playerContext
            boolean r9 = r9.isConnectedToWifi()
            java.lang.String r0 = "480p"
            java.lang.String r1 = "sdmv"
            if (r9 != 0) goto L55
            boolean r3 = r10.isCellularDataSaverEnabled()
            if (r3 != 0) goto L61
        L55:
            boolean r3 = r10.isDebugBuild()
            if (r3 == 0) goto L78
            boolean r3 = r10.isForceCellularDataSaverEnabled()
            if (r3 == 0) goto L78
        L61:
            if (r9 != 0) goto L67
            boolean r9 = r10.isCellularDataSaverEnabled()
        L67:
            boolean r9 = r10.isDebugBuild()
            if (r9 == 0) goto L71
            boolean r9 = r10.isForceCellularDataSaverEnabled()
        L71:
            r2.add(r1)
            r2.add(r0)
            goto L7e
        L78:
            r2.add(r0)
            r2.add(r1)
        L7e:
            java.lang.Object[] r9 = r2.toArray()
            java.util.Arrays.toString(r9)
            int r9 = r2.size()
            java.lang.String[] r9 = new java.lang.String[r9]
            java.lang.Object[] r9 = r2.toArray(r9)
            java.lang.String[] r9 = (java.lang.String[]) r9
            return r9
    }

    private java.lang.String[] preferredFlavorsForVideo() {
            r2 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            r0.isDebugBuild()
            r0.isForceCellularDataSaverEnabled()
            boolean r1 = r0.isDebugBuild()
            if (r1 == 0) goto L20
            boolean r1 = r0.isForceCellularDataSaverEnabled()
            if (r1 == 0) goto L20
            java.lang.String[] r0 = com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_VIDEO_FLAVORS_DATA_SAVER
            java.util.Arrays.toString(r0)
            java.lang.String[] r2 = r2.adjustVideoFlavorSelection(r0)
            return r2
        L20:
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r2.playerContext
            boolean r1 = r1.canMakeNetworkRequestWithCurrentConditions()
            if (r1 != 0) goto L2e
            java.lang.String[] r2 = com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_VIDEO_FLAVORS_WIFI
            java.util.Arrays.toString(r2)
            return r2
        L2e:
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r2.playerContext
            boolean r1 = r1.isConnectedToWifi()
            if (r1 == 0) goto L3d
            java.lang.String[] r0 = com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_VIDEO_FLAVORS_WIFI
            java.lang.String[] r2 = r2.adjustVideoFlavorSelection(r0)
            return r2
        L3d:
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r2.playerContext
            r1.shouldPlayHighQualityAssetOnCellular()
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r2.playerContext
            boolean r1 = r1.shouldPlayHighQualityAssetOnCellular()
            if (r1 == 0) goto L51
            java.lang.String[] r0 = com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_VIDEO_FLAVORS_WIFI
            java.lang.String[] r2 = r2.adjustVideoFlavorSelection(r0)
            return r2
        L51:
            r0.isCellularDataSaverEnabled()
            boolean r0 = r0.isCellularDataSaverEnabled()
            if (r0 == 0) goto L61
            java.lang.String[] r0 = com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_VIDEO_FLAVORS_DATA_SAVER
            java.lang.String[] r2 = r2.adjustVideoFlavorSelection(r0)
            return r2
        L61:
            java.lang.String[] r0 = com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_VIDEO_FLAVORS_CELLULAR
            java.lang.String[] r2 = r2.adjustVideoFlavorSelection(r0)
            return r2
    }

    public java.lang.String[] preferredFlavorsForAudio() {
            r3 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r3.playerContext
            boolean r1 = r1.isHlsStreamingEnabled()
            if (r1 == 0) goto L1a
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r3.playerContext
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r1 = r1.getPlaybackStoreConfiguration()
            boolean r1 = r1.isHlsConfigurationValid()
            if (r1 == 0) goto L1a
            r1 = 1
            goto L1b
        L1a:
            r1 = 0
        L1b:
            r0.isDebugBuild()
            r0.isForceCellularDataSaverEnabled()
            boolean r2 = r0.isDebugBuild()
            if (r2 == 0) goto L38
            boolean r2 = r0.isForceCellularDataSaverEnabled()
            if (r2 == 0) goto L38
            java.lang.String[] r0 = com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_AUDIO_FLAVORS_DATA_SAVER
            java.lang.String[] r0 = r3.adjustAudioFlavorSelection(r0)
            java.lang.String[] r3 = r3.addHlsWithOrdering(r0, r1)
            return r3
        L38:
            com.apple.android.music.playback.player.MediaPlayerContext r2 = r3.playerContext
            boolean r2 = r2.canMakeNetworkRequestWithCurrentConditions()
            if (r2 != 0) goto L4a
            java.lang.String[] r0 = com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_AUDIO_FLAVORS_WIFI
            java.util.Arrays.toString(r0)
            java.lang.String[] r3 = r3.addHlsWithOrdering(r0, r1)
            return r3
        L4a:
            com.apple.android.music.playback.player.MediaPlayerContext r2 = r3.playerContext
            boolean r2 = r2.isConnectedToWifi()
            if (r2 == 0) goto L5d
            java.lang.String[] r0 = com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_AUDIO_FLAVORS_WIFI
            java.lang.String[] r0 = r3.adjustAudioFlavorSelection(r0)
            java.lang.String[] r3 = r3.addHlsWithOrdering(r0, r1)
            return r3
        L5d:
            com.apple.android.music.playback.player.MediaPlayerContext r2 = r3.playerContext
            r2.shouldPlayHighQualityAssetOnCellular()
            com.apple.android.music.playback.player.MediaPlayerContext r2 = r3.playerContext
            boolean r2 = r2.shouldPlayHighQualityAssetOnCellular()
            if (r2 == 0) goto L75
            java.lang.String[] r0 = com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_AUDIO_FLAVORS_WIFI
            java.lang.String[] r0 = r3.adjustAudioFlavorSelection(r0)
            java.lang.String[] r3 = r3.addHlsWithOrdering(r0, r1)
            return r3
        L75:
            r0.isCellularDataSaverEnabled()
            boolean r0 = r0.isCellularDataSaverEnabled()
            if (r0 == 0) goto L89
            java.lang.String[] r0 = com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_AUDIO_FLAVORS_DATA_SAVER
            java.lang.String[] r0 = r3.adjustAudioFlavorSelection(r0)
            java.lang.String[] r3 = r3.addHlsWithOrdering(r0, r1)
            return r3
        L89:
            java.lang.String[] r0 = com.apple.android.music.playback.player.mediasource.AssetFlavorSelector.DEFAULT_AUDIO_FLAVORS_CELLULAR
            java.lang.String[] r0 = r3.adjustAudioFlavorSelection(r0)
            java.lang.String[] r3 = r3.addHlsWithOrdering(r0, r1)
            return r3
    }

    public java.lang.String[] preferredFlavorsForMediaItem(com.apple.android.music.playback.model.PlayerMediaItem r1) {
            r0 = this;
            int r1 = r1.getType()
            switch(r1) {
                case 1: goto Le;
                case 2: goto L9;
                case 3: goto L9;
                case 4: goto L9;
                case 5: goto Le;
                case 6: goto L9;
                default: goto L7;
            }
        L7:
            r0 = 0
            return r0
        L9:
            java.lang.String[] r0 = r0.preferredFlavorsForVideo()
            return r0
        Le:
            java.lang.String[] r0 = r0.preferredFlavorsForAudio()
            return r0
    }
}
