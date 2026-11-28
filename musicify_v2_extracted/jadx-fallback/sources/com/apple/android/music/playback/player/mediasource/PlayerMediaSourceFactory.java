package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerMediaSourceFactory {
    public static final int CONNECT_TIMEOUT = 4000;
    public static final int READ_LONG_TIMEOUT = 10000;
    public static final int READ_TIMEOUT = 2000;
    private static final java.lang.String TAG = "PlayerMediaSourceFactory";

    public PlayerMediaSourceFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    private static com.google.android.exoplayer2.source.MediaSource createHlsMediaSource(com.apple.android.music.playback.model.PlayerHlsMediaItem r18, com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r19, java.lang.String[] r20, com.apple.android.music.playback.player.PlaybackEventControl r21, com.google.android.exoplayer2.upstream.TransferListener r22, com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener r23, com.google.android.exoplayer2.drm.appledrm.DrmManager r24) {
            r0 = r18
            r1 = r20
            android.util.Pair r2 = r0.getAssetUrlForPreferredFlavor(r1)
            java.lang.String r3 = r0.getKeyServerUrl(r1)
            java.lang.String r1 = r0.getKeyCertUrl(r1)
            r4 = 0
            if (r2 == 0) goto L5b
            java.lang.Object r5 = r2.first
            if (r5 != 0) goto L18
            goto L5b
        L18:
            java.lang.String r8 = r0.url()
            java.lang.String r7 = r0.id()
            java.lang.Object r0 = r2.first
            java.lang.String r0 = (java.lang.String) r0
            android.net.Uri r9 = android.net.Uri.parse(r0)
            if (r3 == 0) goto L37
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L31
            goto L37
        L31:
            android.net.Uri r0 = android.net.Uri.parse(r3)
            r11 = r0
            goto L38
        L37:
            r11 = r4
        L38:
            if (r1 == 0) goto L45
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L41
            goto L45
        L41:
            android.net.Uri r4 = android.net.Uri.parse(r1)
        L45:
            r12 = r4
            com.apple.android.music.playback.player.mediasource.PlayerHlsMediaSource r6 = new com.apple.android.music.playback.player.mediasource.PlayerHlsMediaSource
            java.lang.Object r0 = r2.second
            r13 = r0
            java.lang.String r13 = (java.lang.String) r13
            r10 = r19
            r14 = r21
            r15 = r22
            r16 = r23
            r17 = r24
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r6
        L5b:
            return r4
    }

    private static com.google.android.exoplayer2.source.MediaSource createM3uMediaSource(com.apple.android.music.playback.model.PlayerMediaItem r8, com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r9, java.lang.String[] r10, com.apple.android.music.playback.player.PlaybackEventControl r11, com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener r12) {
            android.util.Pair r10 = r8.getAssetUrlForPreferredFlavor(r10)
            if (r10 == 0) goto L23
            java.lang.Object r0 = r10.first
            if (r0 != 0) goto Lb
            goto L23
        Lb:
            java.lang.String r0 = (java.lang.String) r0
            android.net.Uri r3 = android.net.Uri.parse(r0)
            java.lang.String r2 = r8.getUrl()
            com.apple.android.music.playback.player.mediasource.PlayerM3uMediaSource r1 = new com.apple.android.music.playback.player.mediasource.PlayerM3uMediaSource
            java.lang.Object r8 = r10.second
            r5 = r8
            java.lang.String r5 = (java.lang.String) r5
            r4 = r9
            r6 = r11
            r7 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L23:
            r8 = 0
            return r8
    }

    public static com.google.android.exoplayer2.source.MediaSource createMediaSource(com.apple.android.music.playback.model.PlayerMediaItem r10, com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r11, com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager r12, com.apple.android.music.playback.player.PlayerMediaItemPositionProvider r13, com.apple.android.music.playback.player.PlaybackEventControl r14, java.lang.String r15, com.google.android.exoplayer2.upstream.TransferListener r16, com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener r17, com.google.android.exoplayer2.drm.appledrm.DrmManager r18) {
            boolean r0 = r10 instanceof com.apple.android.music.playback.model.PlayerRadioMediaItem
            r7 = 2000(0x7d0, float:2.803E-42)
            r8 = 4000(0xfa0, float:5.605E-42)
            if (r0 == 0) goto L73
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector r0 = r12.getFlavorSelector()
            java.lang.String[] r2 = r0.preferredFlavorsForAudio()
            r0 = r10
            com.apple.android.music.playback.model.PlayerRadioMediaItem r0 = (com.apple.android.music.playback.model.PlayerRadioMediaItem) r0
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r0.getMediaItem(r2)
            r3 = r1
            com.apple.android.music.playback.model.PlayerRadioMediaItem r3 = (com.apple.android.music.playback.model.PlayerRadioMediaItem) r3
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r3 = r3.getStreamType()
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r4 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.HLS
            if (r3 != r4) goto L39
            r11.setConnectTimeout(r8)
            r11.setReadTimeout(r7)
            r0 = r1
            com.apple.android.music.playback.model.PlayerHlsMediaItem r0 = (com.apple.android.music.playback.model.PlayerHlsMediaItem) r0
            r1 = r11
            r3 = r14
            r4 = r16
            r5 = r17
            r6 = r18
            com.google.android.exoplayer2.source.MediaSource r0 = createHlsMediaSource(r0, r1, r2, r3, r4, r5, r6)
            r4 = r5
            goto L76
        L39:
            r4 = r17
            r6 = r2
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r9 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.M3U
            if (r3 != r9) goto L4b
            r11.setConnectTimeout(r8)
            r11.setReadTimeout(r7)
            com.google.android.exoplayer2.source.MediaSource r0 = createM3uMediaSource(r1, r11, r6, r14, r4)
            goto L76
        L4b:
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r9 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Shoutcast
            if (r3 != r9) goto L5c
            r11.setConnectTimeout(r8)
            r0 = 10000(0x2710, float:1.4013E-41)
            r11.setReadTimeout(r0)
            com.google.android.exoplayer2.source.MediaSource r0 = createUrlStreamMediaSource(r1, r11, r6, r14, r4)
            goto L76
        L5c:
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r9 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.PLS
            if (r3 != r9) goto L6b
            r11.setConnectTimeout(r8)
            r11.setReadTimeout(r7)
            com.google.android.exoplayer2.source.MediaSource r0 = createPlsMediaSource(r1, r11, r6, r14, r4)
            goto L76
        L6b:
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = r0.getStreamType()
            java.util.Objects.toString(r0)
            goto L75
        L73:
            r4 = r17
        L75:
            r0 = 0
        L76:
            if (r0 == 0) goto L79
            return r0
        L79:
            r11.setConnectTimeout(r8)
            r11.setReadTimeout(r7)
            com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaSource r0 = new com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaSource
            r1 = r10
            r2 = r11
            r3 = r12
            r5 = r14
            r6 = r15
            r8 = r18
            r7 = r4
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    private static com.google.android.exoplayer2.source.MediaSource createPlsMediaSource(com.apple.android.music.playback.model.PlayerMediaItem r8, com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r9, java.lang.String[] r10, com.apple.android.music.playback.player.PlaybackEventControl r11, com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener r12) {
            android.util.Pair r10 = r8.getAssetUrlForPreferredFlavor(r10)
            if (r10 == 0) goto L23
            java.lang.Object r0 = r10.first
            if (r0 != 0) goto Lb
            goto L23
        Lb:
            java.lang.String r0 = (java.lang.String) r0
            android.net.Uri r3 = android.net.Uri.parse(r0)
            java.lang.String r2 = r8.getUrl()
            com.apple.android.music.playback.player.mediasource.PlayerPlsMediaSource r1 = new com.apple.android.music.playback.player.mediasource.PlayerPlsMediaSource
            java.lang.Object r8 = r10.second
            r5 = r8
            java.lang.String r5 = (java.lang.String) r5
            r4 = r9
            r6 = r11
            r7 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L23:
            r8 = 0
            return r8
    }

    private static com.google.android.exoplayer2.source.MediaSource createUrlStreamMediaSource(com.apple.android.music.playback.model.PlayerMediaItem r8, com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r9, java.lang.String[] r10, com.apple.android.music.playback.player.PlaybackEventControl r11, com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener r12) {
            android.util.Pair r10 = r8.getAssetUrlForPreferredFlavor(r10)
            if (r10 == 0) goto L23
            java.lang.Object r0 = r10.first
            if (r0 != 0) goto Lb
            goto L23
        Lb:
            java.lang.String r0 = (java.lang.String) r0
            android.net.Uri r3 = android.net.Uri.parse(r0)
            java.lang.String r2 = r8.getUrl()
            com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource r1 = new com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaSource
            java.lang.Object r8 = r10.second
            r5 = r8
            java.lang.String r5 = (java.lang.String) r5
            r4 = r9
            r6 = r11
            r7 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L23:
            r8 = 0
            return r8
    }
}
