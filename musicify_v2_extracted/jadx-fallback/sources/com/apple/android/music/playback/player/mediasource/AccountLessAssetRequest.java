package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class AccountLessAssetRequest extends com.apple.android.music.playback.player.mediasource.BaseAssetRequest {
    private static final java.lang.String TAG = "AccountLessAssetRequest";

    public AccountLessAssetRequest(com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.player.MediaPlayerContext r2, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r3, com.apple.android.music.playback.player.mediasource.AssetFlavorSelector r4, android.os.Looper r5, com.apple.android.music.playback.player.mediasource.AssetRequestCallback r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    private com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromItem(com.apple.android.music.playback.model.PlayerMediaItem r13) throws java.io.IOException {
            r12 = this;
            int r0 = r13.getType()
            r1 = 7
            r2 = 0
            if (r0 == r1) goto L9
            return r2
        L9:
            java.lang.String r0 = r13.getAssetUrl()
            if (r0 == 0) goto L49
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L16
            goto L49
        L16:
            long r4 = r12.getPlaybackStoreId(r13)
            boolean r12 = android.webkit.URLUtil.isFileUrl(r0)
            int r1 = r13.getType()
            r2 = 1
            if (r1 == r2) goto L31
            int r13 = r13.getType()
            r1 = 5
            if (r13 != r1) goto L2d
            goto L31
        L2d:
            java.lang.String r13 = "480p"
        L2f:
            r8 = r13
            goto L34
        L31:
            java.lang.String r13 = "HQ"
            goto L2f
        L34:
            com.apple.android.music.playback.model.MediaAssetInfo r3 = new com.apple.android.music.playback.model.MediaAssetInfo
            if (r12 == 0) goto L3c
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r12 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.CACHED
        L3a:
            r11 = r12
            goto L3f
        L3c:
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r12 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD
            goto L3a
        L3f:
            r9 = 3
            r10 = 1
            r6 = r4
            r3.<init>(r4, r6, r8, r9, r10, r11)
            r3.setDownloadUrl(r0)
            return r3
        L49:
            return r2
    }

    @Override // com.apple.android.music.playback.player.mediasource.BaseAssetRequest
    public com.apple.android.music.playback.model.MediaAssetInfo requestAsset() throws java.io.IOException {
            r6 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r6.mediaItem
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r6.assetInfoFromItem(r0)
            if (r0 == 0) goto L9
            return r0
        L9:
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r6.mediaItem
            long r0 = r6.getPlaybackStoreId(r0)
            java.lang.String[] r2 = r6.getPreferredFlavors()
            if (r2 == 0) goto L9f
            int r3 = r2.length
            if (r3 == 0) goto L9f
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r6.mediaItem
            java.lang.String r4 = r4.getTitle()
            java.lang.String r5 = java.util.Arrays.toString(r2)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r5}
            java.lang.String r4 = "Requesting asset: id = %d, title = %s, flavors = %s"
            java.lang.String.format(r4, r3)
            boolean r3 = r6.isCellularDataSaverEnabled()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L3a
            r3 = r2[r5]
            goto L49
        L3a:
            com.apple.android.music.playback.player.MediaPlayerContext r3 = r6.playerContext
            boolean r3 = r3.isConnectedToWifi()
            if (r3 == 0) goto L45
            r3 = r2[r5]
            goto L49
        L45:
            int r3 = r2.length
            int r3 = r3 - r4
            r3 = r2[r3]
        L49:
            r5 = 3
            com.apple.android.music.playback.model.MediaAssetInfo r5 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.getAssetInfo(r0, r5, r3)
            if (r5 == 0) goto L54
            r6.throwIfAgeVerificationNeeded()
            return r5
        L54:
            com.apple.android.music.playback.model.MediaAssetInfo r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.getAssetInfo(r0, r4, r3)
            if (r0 == 0) goto L5e
            r6.throwIfAgeVerificationNeeded()
            return r0
        L5e:
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r6.playerContext
            boolean r0 = r0.canMakeNetworkRequestWithCurrentConditions()
            if (r0 == 0) goto L97
            com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest r0 = new com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r6.mediaItem
            java.lang.String r1 = r1.getPlaybackStoreId()
            long r3 = java.lang.Long.parseLong(r1)
            r0.<init>(r3)
            r0.run()
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r0.assetInfoForFlavor(r2)
            if (r0 == 0) goto L8f
            java.lang.String r1 = r0.getDownloadUrl()
            if (r1 == 0) goto L8f
            java.lang.String r1 = r0.getDownloadUrl()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L8f
            return r0
        L8f:
            com.apple.android.music.playback.model.MediaAssetNotFoundException r0 = new com.apple.android.music.playback.model.MediaAssetNotFoundException
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r6.mediaItem
            r0.<init>(r6)
            throw r0
        L97:
            com.apple.android.music.playback.model.NetworkConnectionDeniedException r6 = new com.apple.android.music.playback.model.NetworkConnectionDeniedException
            java.lang.String r0 = "Network is unreachable with current settings"
            r6.<init>(r0)
            throw r6
        L9f:
            java.io.IOException r6 = new java.io.IOException
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No asset flavors specified"
            r0.<init>(r1)
            r6.<init>(r0)
            throw r6
    }
}
