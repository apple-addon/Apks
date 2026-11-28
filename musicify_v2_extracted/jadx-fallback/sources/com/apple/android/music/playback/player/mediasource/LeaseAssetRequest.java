package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class LeaseAssetRequest extends com.apple.android.music.playback.player.mediasource.BaseAssetRequest {
    private static final java.lang.String TAG = "LeaseAssetRequest";

    public LeaseAssetRequest(com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.player.MediaPlayerContext r2, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r3, com.apple.android.music.playback.player.mediasource.AssetFlavorSelector r4, android.os.Looper r5, com.apple.android.music.playback.player.mediasource.AssetRequestCallback r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    private com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromCacheByOtherProtectionType(long r1, java.lang.String[] r3, com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r4) throws java.io.IOException {
            r0 = this;
            r4 = 3
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r0.assetInfoFromCache(r1, r3, r4)
            if (r1 == 0) goto L26
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r0.mediaItem
            java.lang.String r2 = r2.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.mediaItem
            java.lang.String r0 = r0.getTitle()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_SUBSCRIPTION. id = "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = ", title = "
            r3.append(r2)
            r3.append(r0)
            return r1
        L26:
            r0 = 0
            return r0
    }

    private com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromCacheByPastisProtectionType(long r2, java.lang.String[] r4, com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r5) throws java.io.IOException {
            r1 = this;
            r0 = 7
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r1.assetInfoFromCache(r2, r4, r0)
            if (r0 == 0) goto L26
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r1.mediaItem
            java.lang.String r2 = r2.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r1.mediaItem
            java.lang.String r1 = r1.getTitle()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_PASTIS_FMP4. id = "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = ", title = "
            r3.append(r2)
            r3.append(r1)
            return r0
        L26:
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r1.assetInfoFromCacheByOtherProtectionType(r2, r4, r5)
            return r1
    }

    private com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromNetwork(long r5, java.lang.String[] r7, com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r8) {
            r4 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r4.mediaItem
            java.lang.String r0 = r0.getTitle()
            java.lang.String r1 = java.util.Arrays.toString(r7)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "assetInfoFromNetwork() called with: title="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", playbackStoreId="
            r2.append(r0)
            r2.append(r5)
            java.lang.String r0 = ", sortedPreferredFlavors="
            r2.append(r0)
            r2.append(r1)
            int r0 = r7.length
            r1 = 0
        L26:
            if (r1 >= r0) goto L5c
            r2 = r7[r1]
            com.apple.android.music.playback.model.MediaAssetInfo r3 = r4.assetInfoFromFastPlaybackData(r5, r2, r8)
            if (r3 == 0) goto L59
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r4.mediaItem
            java.lang.String r4 = r4.getTitle()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "assetInfoFromNetwork() found FastPlayback for title: "
            r7.<init>(r8)
            r7.append(r4)
            java.lang.String r4 = ", playbackStoreId: "
            r7.append(r4)
            r7.append(r5)
            java.lang.String r4 = ", flavor: "
            r7.append(r4)
            r7.append(r2)
            java.lang.String r4 = ", mediaAssetInfo: "
            r7.append(r4)
            r7.append(r3)
            return r3
        L59:
            int r1 = r1 + 1
            goto L26
        L5c:
            com.apple.android.music.playback.model.MediaAssetInfo r8 = r4.assetInfoFromMediaApi(r5, r7, r8)
            if (r8 == 0) goto L63
            return r8
        L63:
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r8 = r4.leaseManager     // Catch: java.lang.Exception -> L78 android.os.OperationCanceledException -> L7a
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r4.mediaItem     // Catch: java.lang.Exception -> L78 android.os.OperationCanceledException -> L7a
            java.lang.String r0 = r0.getPlaybackQueryParams()     // Catch: java.lang.Exception -> L78 android.os.OperationCanceledException -> L7a
            com.apple.android.music.playback.model.MediaAssetInfo r5 = r8.requestAsset(r5, r0, r7)     // Catch: java.lang.Exception -> L78 android.os.OperationCanceledException -> L7a
            if (r5 == 0) goto L83
            r5.getFlavor()     // Catch: java.lang.Exception -> L78 android.os.OperationCanceledException -> L7a
            r5.toString()     // Catch: java.lang.Exception -> L78 android.os.OperationCanceledException -> L7a
            return r5
        L78:
            r5 = move-exception
            goto L7c
        L7a:
            r5 = move-exception
            goto L80
        L7c:
            r5.toString()
            goto L83
        L80:
            r5.toString()
        L83:
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r4.mediaItem
            java.lang.String r5 = r5.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r4.mediaItem
            java.lang.String r4 = r4.getTitle()
            java.lang.String r6 = java.util.Arrays.toString(r7)
            java.lang.String r7 = "assetInfoFromNetwork() could not find any available asset. playbackStoreId: "
            java.lang.String r8 = ", title: "
            java.lang.String r0 = ", sortedPreferredFlavors: "
            java.lang.StringBuilder r4 = A6.m.b(r7, r5, r8, r4, r0)
            r4.append(r6)
            r4 = 0
            return r4
    }

    private com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromTrailerMediaItem(com.apple.android.music.playback.model.PlayerMediaItem r10) {
            r9 = this;
            java.util.Objects.toString(r10)
            com.apple.android.music.playback.model.MediaAssetInfo r0 = new com.apple.android.music.playback.model.MediaAssetInfo
            r7 = 1
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r8 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.UNKNOWN
            r1 = 0
            r3 = 0
            java.lang.String r5 = "sdmv"
            r6 = 3
            r0.<init>(r1, r3, r5, r6, r7, r8)
            java.lang.String r9 = r10.getAssetUrl()
            r0.setDownloadUrl(r9)
            return r0
    }

    private boolean shouldUseAssetForPlayback(com.apple.android.music.playback.model.MediaAssetInfo r2, java.lang.String[] r3) {
            r1 = this;
            java.lang.String r2 = r2.getFlavor()
            r0 = 0
            r3 = r3[r0]
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 != 0) goto L17
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r1.playerContext
            boolean r1 = r1.canMakeNetworkRequestWithCurrentConditions()
            if (r1 != 0) goto L16
            goto L17
        L16:
            return r0
        L17:
            r1 = 1
            return r1
    }

    @Override // com.apple.android.music.playback.player.mediasource.BaseAssetRequest
    public void postRequestAsset(com.apple.android.music.playback.model.MediaAssetInfo r10) {
            r9 = this;
            java.util.Objects.toString(r10)
            r0 = 3
            if (r10 == 0) goto L92
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = r10.getType()
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r2 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD_WITH_MINISINF
            if (r1 == r2) goto L18
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = r10.getType()
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r2 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.CACHE_WITH_MINISINF
            if (r1 == r2) goto L18
            goto L92
        L18:
            r10 = 4
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r9.mediaItem     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            long r1 = r9.getPlaybackStoreId(r1)     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            java.lang.String[] r3 = r9.getPreferredFlavors()     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            if (r3 == 0) goto L6f
            int r4 = r3.length     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            if (r4 == 0) goto L6f
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r4 = r9.leaseManager     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r9.mediaItem     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            java.lang.String r5 = r5.getPlaybackQueryParams()     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            com.apple.android.music.playback.model.MediaAssetInfo r3 = r4.requestAsset(r1, r5, r3)     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            if (r3 != 0) goto L37
            return
        L37:
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r4 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            r4.addAssetInfo(r3)     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r9.mediaItem     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            java.lang.String r4 = r4.getPlaybackStoreId()     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            java.lang.String r5 = r3.getFlavor()     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r6 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            r6.cleanCache(r4, r5)     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            java.lang.String[] r4 = com.apple.android.music.playback.model.MediaAssetFlavorType.AUDIO_FLAVORS_SORTED     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            int r6 = r4.length     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            int r6 = r6 + (-1)
        L50:
            if (r6 < 0) goto L67
            r7 = r4[r6]     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            boolean r8 = r7.equals(r5)     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            if (r8 == 0) goto L5b
            goto L67
        L5b:
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r8 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            r8.removeAsset(r1, r7)     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            int r6 = r6 + (-1)
            goto L50
        L63:
            r0 = move-exception
            goto L7c
        L65:
            r0 = move-exception
            goto L87
        L67:
            android.os.Message r0 = r9.obtainMessage(r0, r3)     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            r0.sendToTarget()     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            return
        L6f:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            java.lang.String r2 = "No asset flavors specified"
            r1.<init>(r2)     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            r0.<init>(r1)     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
            throw r0     // Catch: java.lang.Exception -> L63 android.os.OperationCanceledException -> L65
        L7c:
            r0.toString()
            android.os.Message r9 = r9.obtainMessage(r10, r0)
            r9.sendToTarget()
            goto L91
        L87:
            r0.toString()
            android.os.Message r9 = r9.obtainMessage(r10, r0)
            r9.sendToTarget()
        L91:
            return
        L92:
            android.os.Message r9 = r9.obtainMessage(r0, r10)
            r9.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.BaseAssetRequest
    public com.apple.android.music.playback.model.MediaAssetInfo requestAsset() throws java.io.IOException {
            r18 = this;
            r0 = r18
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r0.mediaItem
            java.lang.String r1 = r1.getAssetUrl()
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r0.mediaItem
            java.lang.String r2 = r2.getTitle()
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r0.mediaItem
            int r3 = r3.getType()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r1}
            java.lang.String r3 = "requestAsset() title: %s, type: %d, assetUrl: %s"
            java.lang.String.format(r3, r2)
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r0.mediaItem
            int r2 = r2.getType()
            r3 = 7
            if (r2 != r3) goto L39
            if (r1 == 0) goto L39
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L39
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r0.mediaItem
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r0.assetInfoFromTrailerMediaItem(r1)
            return r0
        L39:
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r0.mediaItem
            long r1 = r0.getPlaybackStoreId(r1)
            com.apple.android.music.playback.player.MediaPlayerContext r4 = r0.playerContext
            int r4 = r4.getCrossFadeState()
            r5 = 2
            r6 = 1
            if (r4 == r5) goto L4b
            r4 = r6
            goto L4c
        L4b:
            r4 = 0
        L4c:
            if (r4 == 0) goto L53
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r0.mediaItem
            r0.fetchAudioAnalysisIfAvailable(r5)
        L53:
            com.apple.android.music.playback.player.MediaPlayerContext r5 = r0.playerContext
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r5 = r5.getPlaybackStoreConfiguration()
            com.apple.android.music.playback.player.MediaPlayerContext r8 = r0.playerContext
            boolean r8 = r8.isHlsStreamingEnabled()
            if (r8 == 0) goto L71
            boolean r8 = r5.isHlsConfigurationValid()
            if (r8 == 0) goto L71
            com.apple.android.music.playback.model.PlayerMediaItem r8 = r0.mediaItem
            int r8 = r8.getType()
            if (r8 != r6) goto L71
            r8 = r6
            goto L72
        L71:
            r8 = 0
        L72:
            java.lang.String[] r9 = r0.getPreferredFlavors()
            if (r9 == 0) goto L1b0
            int r10 = r9.length
            if (r10 == 0) goto L1b0
            if (r8 == 0) goto L7e
            goto L7f
        L7e:
            r3 = 3
        L7f:
            com.apple.android.music.playback.model.PlayerMediaItem r11 = r0.mediaItem
            java.lang.String r11 = r11.getTitle()
            com.apple.android.music.playback.model.PlayerMediaItem r12 = r0.mediaItem
            java.lang.String r12 = r12.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r13 = r0.mediaItem
            int r13 = r13.getType()
            com.apple.android.music.playback.player.MediaPlayerContext r14 = r0.playerContext
            boolean r14 = r14.isHlsStreamingEnabled()
            boolean r15 = r5.isHlsConfigurationValid()
            java.lang.String r6 = java.util.Arrays.toString(r9)
            java.lang.String r7 = "requestAsset() title: "
            java.lang.String r10 = ", playbackStoreId: "
            r16 = r1
            java.lang.String r1 = ", itemType:"
            java.lang.StringBuilder r1 = A6.m.b(r7, r11, r10, r12, r1)
            r1.append(r13)
            java.lang.String r2 = ", isHlsStreamingEnabled: "
            r1.append(r2)
            r1.append(r14)
            java.lang.String r2 = ", isHlsConfigurationValid: "
            r1.append(r2)
            r1.append(r15)
            java.lang.String r2 = ", preferredFlavors: "
            r1.append(r2)
            r1.append(r6)
            java.lang.String r2 = ", shouldPlayHlsStream: "
            r1.append(r2)
            r1.append(r8)
            java.lang.String r2 = ", endpointType: 3, protectionType: "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r2 = ", shouldFetchAudioAnalysis: "
            r1.append(r2)
            r1.append(r4)
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r0.mediaItem
            r2 = 3
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r0.assetInfoFromDownload(r1, r2, r3)
            if (r1 == 0) goto L10b
            r2 = 1
            r3 = 0
            boolean r2 = r0.shouldWaitForLease(r2, r3)
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r0.mediaItem
            java.lang.String r3 = r3.getTitle()
            java.lang.Long r4 = java.lang.Long.valueOf(r16)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r5, r1}
            java.lang.String r4 = "requestAsset() Using downloadedAssetInfo. title = %s, id = %d, shouldWaitForLease = %s, downloadedAssetInfo: %s"
            java.lang.String.format(r4, r3)
            r0.throwIfAgeVerificationNeeded()
            r0.requestLease(r2)
            return r1
        L10b:
            if (r8 == 0) goto L114
            r1 = r16
            com.apple.android.music.playback.model.MediaAssetInfo r3 = r0.assetInfoFromCacheByPastisProtectionType(r1, r9, r5)
            goto L11a
        L114:
            r1 = r16
            com.apple.android.music.playback.model.MediaAssetInfo r3 = r0.assetInfoFromCacheByOtherProtectionType(r1, r9, r5)
        L11a:
            java.lang.String r4 = ", assetInfo: "
            java.lang.String r6 = ", shouldWaitForLease: "
            java.lang.String r7 = ", id = "
            if (r3 == 0) goto L150
            boolean r8 = r0.shouldUseAssetForPlayback(r3, r9)
            if (r8 == 0) goto L150
            r8 = 1
            r11 = 0
            boolean r1 = r0.shouldWaitForLease(r11, r8)
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r0.mediaItem
            java.lang.String r2 = r2.getTitle()
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r0.mediaItem
            java.lang.String r5 = r5.getPlaybackStoreId()
            java.lang.String r8 = "requestAsset() Using cachedAssetInfo title = "
            java.lang.StringBuilder r2 = A6.m.b(r8, r2, r7, r5, r6)
            r2.append(r1)
            r2.append(r4)
            r2.append(r3)
            r0.throwIfAgeVerificationNeeded()
            r0.requestLease(r1)
            return r3
        L150:
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r0.mediaItem
            java.lang.String r3 = r3.getTitle()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r11 = "requestAsset() No cache/download for title: "
            r8.<init>(r11)
            r8.append(r3)
            r8.append(r10)
            r8.append(r1)
            java.lang.String r3 = ". Fetching from network."
            r8.append(r3)
            com.apple.android.music.playback.player.MediaPlayerContext r3 = r0.playerContext
            boolean r3 = r3.canMakeNetworkRequestWithCurrentConditions()
            if (r3 == 0) goto L1a8
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r0.assetInfoFromNetwork(r1, r9, r5)
            if (r1 == 0) goto L19d
            r3 = 0
            boolean r2 = r0.shouldWaitForLease(r3, r3)
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r0.mediaItem
            java.lang.String r3 = r3.getTitle()
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r0.mediaItem
            java.lang.String r5 = r5.getPlaybackStoreId()
            java.lang.String r8 = "requestAsset() Using assetInfo fetched from network. title = "
            java.lang.StringBuilder r3 = A6.m.b(r8, r3, r7, r5, r6)
            r3.append(r2)
            r3.append(r4)
            r3.append(r1)
            r0.requestLease(r2)
            return r1
        L19d:
            com.apple.android.music.playback.model.MediaAssetNotFoundException r1 = new com.apple.android.music.playback.model.MediaAssetNotFoundException
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.mediaItem
            r1.<init>(r0)
            p080dc.c.c(r1)
            throw r1
        L1a8:
            com.apple.android.music.playback.model.NetworkConnectionDeniedException r0 = new com.apple.android.music.playback.model.NetworkConnectionDeniedException
            java.lang.String r1 = "Network is unreachable with current settings"
            r0.<init>(r1)
            throw r0
        L1b0:
            java.io.IOException r0 = new java.io.IOException
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "No asset flavors specified"
            r1.<init>(r2)
            r0.<init>(r1)
            throw r0
    }
}
