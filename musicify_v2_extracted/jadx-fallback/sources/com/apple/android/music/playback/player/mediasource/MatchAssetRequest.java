package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class MatchAssetRequest extends com.apple.android.music.playback.player.mediasource.BaseAssetRequest {
    private static final java.lang.String BAG_KEY = "paidRedownloadProduct";
    private static final java.lang.String TAG = "MatchAssetRequest";

    public MatchAssetRequest(com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.player.MediaPlayerContext r2, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r3, com.apple.android.music.playback.player.mediasource.AssetFlavorSelector r4, android.os.Looper r5, com.apple.android.music.playback.player.mediasource.AssetRequestCallback r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    private com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromCacheByOtherProtectionType(long r5, java.lang.String[] r7) throws java.io.IOException {
            r4 = this;
            r0 = 2
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r4.assetInfoFromCache(r5, r7, r0)
            r1 = 0
            java.lang.String r2 = ", title = "
            r3 = 1
            if (r0 == 0) goto L2f
            boolean r5 = r4.shouldWaitForLease(r1, r3)
            r4.requestLease(r5)
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r4.mediaItem
            java.lang.String r5 = r5.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r4.mediaItem
            java.lang.String r4 = r4.getTitle()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_PURCHASE_DP_INFO. id = "
            r6.<init>(r7)
            r6.append(r5)
            r6.append(r2)
            r6.append(r4)
            return r0
        L2f:
            r0 = 6
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r4.assetInfoFromCache(r5, r7, r0)
            if (r0 == 0) goto L5a
            boolean r5 = r4.shouldWaitForLease(r1, r3)
            r4.requestLease(r5)
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r4.mediaItem
            java.lang.String r5 = r5.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r4.mediaItem
            java.lang.String r4 = r4.getTitle()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_PURCHASE_SINF. id = "
            r6.<init>(r7)
            r6.append(r5)
            r6.append(r2)
            r6.append(r4)
            return r0
        L5a:
            com.apple.android.music.playback.model.MediaAssetInfo r5 = r4.assetInfoFromCache(r5, r7, r3)
            if (r5 == 0) goto L7d
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r4.mediaItem
            java.lang.String r6 = r6.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r4.mediaItem
            java.lang.String r4 = r4.getTitle()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_NONE. id = "
            r7.<init>(r0)
            r7.append(r6)
            r7.append(r2)
            r7.append(r4)
            return r5
        L7d:
            r4 = 0
            return r4
    }

    private com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromCacheByPastisProtectionType(long r2, java.lang.String[] r4) throws java.io.IOException {
            r1 = this;
            r0 = 7
            com.apple.android.music.playback.model.MediaAssetInfo r4 = r1.assetInfoFromCache(r2, r4, r0)
            if (r4 == 0) goto L2f
            r2 = 0
            r3 = 1
            boolean r2 = r1.shouldWaitForLease(r2, r3)
            r1.requestLease(r2)
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r1.mediaItem
            java.lang.String r2 = r2.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r1.mediaItem
            java.lang.String r1 = r1.getTitle()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Using asset info from cache with MediaAssetProtectionType.PROTECTION_TYPE_PASTIS_FMP4. id = "
            r3.<init>(r0)
            r3.append(r2)
            java.lang.String r2 = ", title = "
            r3.append(r2)
            r3.append(r1)
            return r4
        L2f:
            java.lang.String[] r4 = r1.getPreferredFlavors()
            if (r4 == 0) goto L3d
            int r0 = r4.length
            if (r0 == 0) goto L3d
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r1.assetInfoFromCacheByOtherProtectionType(r2, r4)
            return r1
        L3d:
            java.io.IOException r1 = new java.io.IOException
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "No asset flavors specified"
            r2.<init>(r3)
            r1.<init>(r2)
            throw r1
    }

    private com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromNetwork(long r2, java.lang.String r4, java.lang.String[] r5, int r6) throws com.apple.android.music.playback.model.UnhandledDialogException {
            r1 = this;
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r1.assetInfoFromPurchasePlaybackRequest(r2, r4, r5, r6)     // Catch: java.lang.RuntimeException -> L5
            return r1
        L5:
            r0 = move-exception
            r1 = r0
            r1.getMessage()
            lb.a r2 = Oc.c.h()
            r2.a()
            throw r1
    }

    private com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromPurchasePlaybackRequest(long r8, java.lang.String r10, java.lang.String[] r11, int r12) {
            r7 = this;
            com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils r0 = com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils.INSTANCE
            java.lang.String r3 = "paidRedownloadProduct"
            r6 = 2
            r1 = r8
            r4 = r10
            r5 = r11
            com.apple.android.music.playback.model.MediaAssetInfo r7 = r0.requestPlaybackAsset(r1, r3, r4, r5, r6)
            return r7
    }

    private com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromWebPlaybackRequest(long r4, java.lang.String r6, int r7) {
            r3 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "isLibrary"
            java.lang.String r2 = "true"
            r0.put(r1, r2)
            java.lang.String r1 = "clientType"
            java.lang.String r2 = "3"
            r0.put(r1, r2)
            com.apple.android.music.playback.player.mediasource.WebPlaybackRequest r1 = new com.apple.android.music.playback.player.mediasource.WebPlaybackRequest
            com.apple.android.music.playback.player.MediaPlayerContext r2 = r3.playerContext
            android.content.Context r2 = r2.getApplicationContext()
            r1.<init>(r2, r6, r0)
            r1.run()
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r3.mediaItem
            java.lang.String r3 = r3.getSubscriptionStoreId()
            com.apple.android.music.playback.model.MediaAssetInfo r3 = r1.assetInfoForFlavor(r4, r3, r7)
            return r3
    }

    @Override // com.apple.android.music.playback.player.mediasource.BaseAssetRequest
    public com.apple.android.music.playback.model.MediaAssetInfo requestAsset() throws java.io.IOException {
            r15 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r15.mediaItem
            long r2 = r15.getPlaybackStoreId(r0)
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r15.playerContext
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r0.getPlaybackStoreConfiguration()
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r15.playerContext
            boolean r1 = r1.isHlsStreamingEnabled()
            r7 = 0
            r4 = 1
            if (r1 == 0) goto L26
            boolean r1 = r0.isHlsConfigurationValid()
            if (r1 == 0) goto L26
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r15.mediaItem
            int r1 = r1.getType()
            if (r1 != r4) goto L26
            r1 = r4
            goto L27
        L26:
            r1 = r7
        L27:
            java.lang.String[] r5 = r15.getPreferredFlavors()
            if (r5 == 0) goto L115
            int r6 = r5.length
            if (r6 == 0) goto L115
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r15.mediaItem
            java.lang.String r6 = r6.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r8 = r15.mediaItem
            java.lang.String r8 = r8.getTitle()
            com.apple.android.music.playback.model.PlayerMediaItem r9 = r15.mediaItem
            int r9 = r9.getType()
            com.apple.android.music.playback.player.MediaPlayerContext r10 = r15.playerContext
            boolean r10 = r10.isHlsStreamingEnabled()
            boolean r0 = r0.isHlsConfigurationValid()
            java.lang.String r11 = java.util.Arrays.toString(r5)
            java.lang.String r12 = "requestAsset() playbackStoreId: "
            java.lang.String r13 = ", title: "
            java.lang.String r14 = ", itemType:"
            java.lang.StringBuilder r6 = A6.m.b(r12, r6, r13, r8, r14)
            r6.append(r9)
            java.lang.String r8 = ", isHlsStreamingEnabled: "
            r6.append(r8)
            r6.append(r10)
            java.lang.String r8 = ", isHlsConfigurationValid: "
            r6.append(r8)
            r6.append(r0)
            java.lang.String r0 = ", preferredFlavors: "
            r6.append(r0)
            r6.append(r11)
            java.lang.String r0 = ", endpointType: 2"
            r6.append(r0)
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r15.mediaItem
            r6 = 2
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r15.assetInfoFromDownload(r0, r6, r4)
            java.lang.String r8 = ", assetInfo: "
            java.lang.String r9 = ", title = "
            if (r0 == 0) goto La7
            boolean r1 = r15.shouldWaitForLease(r4, r7)
            r15.requestLease(r1)
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r15.mediaItem
            java.lang.String r1 = r1.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r15.mediaItem
            java.lang.String r2 = r2.getTitle()
            java.lang.String r3 = "Using asset info from download: id = "
            java.lang.StringBuilder r1 = A6.m.b(r3, r1, r9, r2, r8)
            r1.append(r0)
            r15.throwIfAgeVerificationNeeded()
            return r0
        La7:
            if (r1 == 0) goto Lae
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r15.assetInfoFromCacheByPastisProtectionType(r2, r5)
            goto Lb2
        Lae:
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r15.assetInfoFromCacheByOtherProtectionType(r2, r5)
        Lb2:
            if (r0 == 0) goto Lcd
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r15.mediaItem
            java.lang.String r1 = r1.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r15.mediaItem
            java.lang.String r2 = r2.getTitle()
            java.lang.String r3 = "Using asset info from cache: id = "
            java.lang.StringBuilder r1 = A6.m.b(r3, r1, r9, r2, r8)
            r1.append(r0)
            r15.throwIfAgeVerificationNeeded()
            return r0
        Lcd:
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r15.playerContext
            boolean r0 = r0.canMakeNetworkRequestWithCurrentConditions()
            if (r0 == 0) goto L10d
            r15.checkCaptivePortal()
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r15.mediaItem
            java.lang.String r4 = r0.getPlaybackEndpointParams()
            if (r4 == 0) goto L100
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L100
            r1 = r15
            com.apple.android.music.playback.model.MediaAssetInfo r15 = r1.assetInfoFromNetwork(r2, r4, r5, r6)
            if (r15 == 0) goto Lf5
            boolean r0 = r1.shouldWaitForLease(r7, r7)
            r1.requestLease(r0)
            return r15
        Lf5:
            com.apple.android.music.playback.model.MediaAssetNotFoundException r15 = new com.apple.android.music.playback.model.MediaAssetNotFoundException
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r1.mediaItem
            r15.<init>(r0)
            p080dc.c.c(r15)
            throw r15
        L100:
            java.io.IOException r15 = new java.io.IOException
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Invalid request parameters specified"
            r0.<init>(r1)
            r15.<init>(r0)
            throw r15
        L10d:
            com.apple.android.music.playback.model.NetworkConnectionDeniedException r15 = new com.apple.android.music.playback.model.NetworkConnectionDeniedException
            java.lang.String r0 = "Network is unreachable with current settings"
            r15.<init>(r0)
            throw r15
        L115:
            java.io.IOException r15 = new java.io.IOException
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No asset flavors specified"
            r0.<init>(r1)
            r15.<init>(r0)
            throw r15
    }
}
