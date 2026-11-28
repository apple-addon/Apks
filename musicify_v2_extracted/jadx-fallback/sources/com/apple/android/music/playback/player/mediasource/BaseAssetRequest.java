package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseAssetRequest extends android.os.Handler implements java.lang.Runnable {
    private static final java.lang.String APPLE_CAPTIVE_URL = "https://www.apple.com";
    protected static final int MESSAGE_POST_REQUEST_ASSETINFO_COMPLETE = 3;
    protected static final int MESSAGE_POST_REQUEST_ASSETINFO_ERROR = 4;
    private static final int MESSAGE_REQUEST_COMPLETE = 1;
    private static final int MESSAGE_REQUEST_ERROR = 2;
    private static final java.lang.String TAG = "BaseAssetRequest";
    private final com.apple.android.music.playback.player.mediasource.AssetRequestCallback callback;
    private final com.apple.android.music.playback.player.mediasource.AssetFlavorSelector flavorSelector;
    final com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager leaseManager;
    private final p455w9.InterfaceC6589a mediaApi;
    final com.apple.android.music.playback.model.PlayerMediaItem mediaItem;
    final com.apple.android.music.playback.player.MediaPlayerContext playerContext;

    /* JADX INFO: compiled from: MusicApp */
    public static class RequestAssetUnhandledException extends java.lang.Exception {
        public RequestAssetUnhandledException(java.lang.Exception r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    public BaseAssetRequest(com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.player.MediaPlayerContext r2, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r3, com.apple.android.music.playback.player.mediasource.AssetFlavorSelector r4, android.os.Looper r5, com.apple.android.music.playback.player.mediasource.AssetRequestCallback r6) {
            r0 = this;
            r0.<init>(r5)
            r0.mediaItem = r1
            r0.playerContext = r2
            r0.leaseManager = r3
            r0.flavorSelector = r4
            r0.callback = r6
            w9.a r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.getMediaApiWithHTTPCache()
            r0.mediaApi = r1
            return
    }

    private com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromCachedData(long r2, java.lang.String r4, int r5) {
            r1 = this;
            java.lang.String r0 = "HLS"
            boolean r0 = java.util.Objects.equals(r4, r0)
            if (r0 == 0) goto Ld
            com.apple.android.music.playback.model.MediaAssetInfo r4 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.getHlsAssetInfo(r2)
            goto L11
        Ld:
            com.apple.android.music.playback.model.MediaAssetInfo r4 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.getAssetInfo(r2, r5, r4)
        L11:
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r1.mediaItem
            java.lang.String r1 = r1.getTitle()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r4}
            java.lang.String r2 = "assetInfoFromCachedData() for title: %s, playbackStoreId: %d, returned mediaAssetInfo: %s"
            java.lang.String.format(r2, r1)
            return r4
    }

    private com.apple.android.music.playback.model.MediaAssetInfo createMediaAssetInfoWithCrabsConfiguration(long r10, java.lang.String r12, java.lang.String r13, com.apple.android.music.playback.player.fastplayback.FastPlaybackData r14) {
            r9 = this;
            java.util.Objects.toString(r14)
            com.apple.android.music.playback.model.MediaAssetInfo r0 = new com.apple.android.music.playback.model.MediaAssetInfo
            r7 = 3
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r8 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD_WITH_MINISINF
            r6 = 3
            r3 = r10
            r1 = r10
            r5 = r13
            r0.<init>(r1, r3, r5, r6, r7, r8)
            r0.setDownloadUrl(r12)
            java.lang.String r9 = r14.getMiniSinf()
            r10 = 0
            byte[] r9 = android.util.Base64.decode(r9, r10)
            r0.setMiniSinf(r9)
            return r0
    }

    private com.apple.android.music.playback.model.MediaAssetInfo createMediaAssetInfoWithHlsConfiguration(long r10, java.lang.String r12, com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r13) {
            r9 = this;
            com.apple.android.music.playback.model.MediaAssetInfo r0 = new com.apple.android.music.playback.model.MediaAssetInfo
            r7 = 7
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r8 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.HLS_SUBPLAYBACK_DISPATCH
            java.lang.String r5 = "HLS"
            r6 = 3
            r3 = r10
            r1 = r10
            r0.<init>(r1, r3, r5, r6, r7, r8)
            r0.setDownloadUrl(r12)
            java.lang.String r9 = "simplified"
            r0.setKeyServerProtocolType(r9)
            java.lang.String r9 = r13.getLicenseServerUrl()
            r0.setKeyServerUrl(r9)
            java.lang.String r9 = r13.getCertificateUrl()
            r0.setKeyCertUrl(r9)
            java.lang.String r9 = ".m3u8"
            r0.setFileExtension(r9)
            return r0
    }

    private void fetchMiniSinfs(java.lang.String r3, java.util.Map<com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor, java.lang.String> r4) {
            r2 = this;
            java.util.Objects.toString(r4)
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r2 = com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.getMiniSinfConfigBlocking()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L14:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getKey()
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = (com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor) r1
            java.lang.String r1 = r1.name()
            r0.add(r1)
            goto L14
        L2e:
            boolean r4 = r0.isEmpty()
            if (r4 == 0) goto L35
            return
        L35:
            java.util.List r4 = java.util.List.of(r3)
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsData r2 = com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.getMiniSinfsBlocking(r4, r0, r2)
            java.util.Map r2 = r2.getMiniSinfsByAdamId(r3)
            if (r2 != 0) goto L44
            return
        L44:
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L4c:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L6a
            java.lang.Object r4 = r2.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE
            java.lang.Object r1 = r4.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = (java.lang.String) r4
            r0.addMiniSinf(r3, r1, r4)
            goto L4c
        L6a:
            return
    }

    private java.util.Map<com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor, java.lang.String> requestExtendedAssetUrls(com.apple.android.music.playback.model.PlayerMediaItem r6) {
            r5 = this;
            java.util.Objects.toString(r6)
            w9.a r0 = r5.mediaApi
            r1 = 0
            if (r0 != 0) goto La
            goto Lba
        La:
            java.lang.System.currentTimeMillis()
            w9.a r5 = r5.mediaApi
            java.lang.String r0 = "mediaApi"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "mediaItem"
            kotlin.jvm.internal.l.g(r6, r0)
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            java.lang.Thread r0 = r0.getThread()
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            kotlin.jvm.internal.l.c(r0, r2)
            dc.g r0 = new dc.g
            r0.<init>(r5, r6, r1)
            ei.f r5 = p108ei.f.f57341a
            java.lang.Object r5 = Nj.C1699g.d(r5, r0)
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            if (r5 != 0) goto L39
            goto Lba
        L39:
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getData()
            if (r5 == 0) goto Lba
            int r0 = r5.length
            if (r0 != 0) goto L44
            goto Lba
        L44:
            r0 = 0
            r5 = r5[r0]
            java.lang.String r2 = r5.getId()
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r5.getAttributes()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
            if (r5 == 0) goto L5c
            boolean r4 = r5.isDownloaded()
            if (r4 == 0) goto L5c
            r0 = 1
        L5c:
            boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r4 == 0) goto L67
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r5 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r5
            java.lang.Integer r5 = r5.getEndPointType()
            goto L68
        L67:
            r5 = r1
        L68:
            r4 = 3
            if (r5 == 0) goto L70
            int r5 = r5.intValue()
            goto L71
        L70:
            r5 = r4
        L71:
            if (r2 == 0) goto Lba
            if (r0 != 0) goto Lba
            if (r5 == r4) goto L78
            goto Lba
        L78:
            if (r3 == 0) goto L7f
            java.util.Map r5 = r3.getExtendedAssetUrls()
            goto L80
        L7f:
            r5 = r1
        L80:
            if (r5 == 0) goto Lba
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L89
            goto Lba
        L89:
            java.util.Set r0 = r5.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L91:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lb3
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r1.getKey()
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r3 = (com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor) r3
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r4 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE
            java.lang.String r3 = r3.name()
            r4.addAssetUrl(r2, r3, r1)
            goto L91
        Lb3:
            r6.getPlaybackStoreId()
            java.lang.System.currentTimeMillis()
            return r5
        Lba:
            return r1
    }

    public com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromCache(long r7, java.lang.String[] r9, int r10) {
            r6 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r6.mediaItem
            java.lang.String r0 = r0.getTitle()
            java.lang.String r1 = java.util.Arrays.toString(r9)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "assetInfoFromCache() title: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", playbackStoreId: "
            r2.append(r0)
            r2.append(r7)
            java.lang.String r3 = ", protectionType: "
            r2.append(r3)
            r2.append(r10)
            java.lang.String r4 = ", sortedPreferredFlavors: "
            r2.append(r4)
            r2.append(r1)
            int r1 = r9.length
            r2 = 0
        L2e:
            if (r2 >= r1) goto L60
            r4 = r9[r2]
            com.apple.android.music.playback.model.MediaAssetInfo r5 = r6.assetInfoFromCachedData(r7, r4, r10)
            if (r5 == 0) goto L5d
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r6.mediaItem
            java.lang.String r6 = r6.getTitle()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r1 = "assetInfoFromCache() Asset found in cache for title: "
            r9.<init>(r1)
            r9.append(r6)
            r9.append(r0)
            r9.append(r7)
            r9.append(r3)
            r9.append(r10)
            java.lang.String r6 = ", foundFlavor: "
            r9.append(r6)
            r9.append(r4)
            return r5
        L5d:
            int r2 = r2 + 1
            goto L2e
        L60:
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r6.mediaItem
            java.lang.String r6 = r6.getTitle()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "assetInfoFromCache() No asset found in cache for title: "
            r9.<init>(r10)
            r9.append(r6)
            r9.append(r0)
            r9.append(r7)
            r6 = 0
            return r6
    }

    public com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromDownload(com.apple.android.music.playback.model.PlayerMediaItem r2, int r3, int r4) throws java.io.IOException {
            r1 = this;
            r0 = 0
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r1.assetInfoFromDownload(r2, r3, r4, r0)
            return r1
    }

    public com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromDownload(com.apple.android.music.playback.model.PlayerMediaItem r17, int r18, int r19, boolean r20) throws java.io.IOException {
            r16 = this;
            r1 = r17
            java.lang.String r0 = r1.getTitle()
            java.lang.String r2 = r1.getPlaybackStoreId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r18)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r19)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r20)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2, r3, r4, r5}
            java.lang.String r2 = "assetInfoFromDownload() title: %s, playbackStoreId: %s, endpointType: %d, protectionType: %d, isRetry: %b"
            java.lang.String.format(r2, r0)
            java.lang.String r0 = r1.getDownloadMediaAssetUrl()
            java.lang.String r2 = ", playbackStoreId: "
            r3 = 0
            if (r0 == 0) goto L122
            boolean r4 = r0.isEmpty()
            if (r4 == 0) goto L30
            goto L122
        L30:
            android.net.Uri r4 = android.net.Uri.parse(r0)
            boolean r5 = com.apple.android.music.playback.util.PlaybackUtil.isFileUri(r4)
            if (r5 != 0) goto L4e
            java.lang.String r4 = r1.getTitle()
            java.lang.String r1 = r1.getPlaybackStoreId()
            java.lang.String r5 = "assetInfoFromDownload() invalid scheme for title: "
            java.lang.String r6 = ",  assetUrl: "
            java.lang.StringBuilder r1 = A6.m.b(r5, r4, r2, r1, r6)
            r1.append(r0)
            return r3
        L4e:
            java.lang.String r0 = r4.getPath()
            r5 = 3
            if (r0 != 0) goto L6f
            java.lang.String r0 = r1.getTitle()
            java.lang.String r2 = r1.getPlaybackStoreId()
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2, r4}
            java.lang.String r2 = "assetInfoFromDownload() assetUriPath is null for title: %s, playbackStoreId: %s,  assetUri: %s"
            java.lang.String.format(r2, r0)
            com.apple.android.music.playback.model.DownloadedMediaAssetNotFoundException r0 = new com.apple.android.music.playback.model.DownloadedMediaAssetNotFoundException
            r0.<init>(r1, r5)
            p080dc.c.c(r0)
            return r3
        L6f:
            java.io.File r6 = new java.io.File
            r6.<init>(r0)
            boolean r7 = r6.exists()
            if (r7 != 0) goto L96
            java.lang.String r4 = r1.getTitle()
            java.lang.String r6 = r1.getPlaybackStoreId()
            java.lang.String r7 = "assetInfoFromDownload() file does not exists for title: "
            java.lang.String r8 = ",  assetUriPath: "
            java.lang.StringBuilder r2 = A6.m.b(r7, r4, r2, r6, r8)
            r2.append(r0)
            com.apple.android.music.playback.model.DownloadedMediaAssetNotFoundException r0 = new com.apple.android.music.playback.model.DownloadedMediaAssetNotFoundException
            r0.<init>(r1, r5)
            p080dc.c.c(r0)
            return r3
        L96:
            boolean r0 = r6.canRead()
            if (r0 != 0) goto La8
            r4.getPath()
            com.apple.android.music.playback.model.DownloadedMediaAssetReadPermissionException r0 = new com.apple.android.music.playback.model.DownloadedMediaAssetReadPermissionException
            r0.<init>(r1, r5)
            p080dc.c.c(r0)
            return r3
        La8:
            int r0 = r1.getDownloadMediaAssetType()
            long r8 = r16.getPlaybackStoreId(r17)
            r2 = 1
            r4 = 2
            if (r0 != r4) goto Lb8
            java.lang.String r5 = "HLS"
        Lb6:
            r12 = r5
            goto Lc4
        Lb8:
            int r5 = r1.getType()
            if (r5 != r2) goto Lc1
            java.lang.String r5 = "HQ"
            goto Lb6
        Lc1:
            java.lang.String r5 = "720p"
            goto Lb6
        Lc4:
            com.apple.android.music.playback.model.MediaAssetInfo r7 = new com.apple.android.music.playback.model.MediaAssetInfo
            if (r0 != r4) goto Lcb
            r5 = 7
            r14 = r5
            goto Lcd
        Lcb:
            r14 = r19
        Lcd:
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r15 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.DOWNLOADED
            r10 = r8
            r13 = r18
            r7.<init>(r8, r10, r12, r13, r14, r15)
            android.net.Uri r5 = android.net.Uri.fromFile(r6)
            java.lang.String r5 = r5.toString()
            r7.setDownloadUrl(r5)
            long r8 = r6.length()
            r7.setFileSize(r8)
            if (r0 != r2) goto L10d
            com.apple.android.music.playback.player.mediasource.SinfExtractor r0 = new com.apple.android.music.playback.player.mediasource.SinfExtractor
            r0.<init>(r6)
            r0.extractSinfs(r7)     // Catch: java.lang.Exception -> Lf2
            goto L11e
        Lf2:
            r0 = move-exception
            if (r20 != 0) goto L100
            r4 = r16
            r13 = r18
            r5 = r19
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r4.assetInfoFromDownload(r1, r13, r5, r2)
            return r0
        L100:
            com.apple.android.music.playback.model.DownloadedSinfExtractionException r2 = new com.apple.android.music.playback.model.DownloadedSinfExtractionException
            java.lang.String r0 = r0.getMessage()
            r2.<init>(r1, r0)
            p080dc.c.c(r2)
            return r3
        L10d:
            if (r0 != r4) goto L11e
            java.lang.String r0 = "https://s.mzstatic.com/skdtool_2021_certbundle.bin"
            r7.setKeyCertUrl(r0)
            java.lang.String r0 = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps"
            r7.setKeyServerUrl(r0)
            java.lang.String r0 = "simplified"
            r7.setKeyServerProtocolType(r0)
        L11e:
            r7.toString()
            return r7
        L122:
            java.lang.String r0 = r1.getTitle()
            java.lang.String r1 = r1.getPlaybackStoreId()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "assetInfoFromDownload() downloadMediaAssetUrl is null or empty for title: "
            r4.<init>(r5)
            r4.append(r0)
            r4.append(r2)
            r4.append(r1)
            java.lang.String r0 = ",  "
            r4.append(r0)
            return r3
    }

    public com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromFastPlaybackData(long r9, java.lang.String r11, com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r12) {
            r8 = this;
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE
            java.lang.String r1 = java.lang.Long.toString(r9)
            com.apple.android.music.playback.player.fastplayback.FastPlaybackData r7 = r0.getFastPlaybackData(r1, r11)
            java.lang.String r5 = r7.getAssetUrl()
            r7.getMiniSinf()
            boolean r0 = r5.isEmpty()
            r1 = 0
            if (r0 == 0) goto L19
            return r1
        L19:
            java.lang.String r0 = "HLS"
            boolean r0 = r11.equals(r0)
            boolean r2 = r12.isHlsConfigurationValid()
            if (r0 == 0) goto L2c
            if (r2 == 0) goto L2c
            com.apple.android.music.playback.model.MediaAssetInfo r8 = r8.createMediaAssetInfoWithHlsConfiguration(r9, r5, r12)
            return r8
        L2c:
            boolean r12 = r7.isValid()
            if (r12 == 0) goto L3a
            r2 = r8
            r3 = r9
            r6 = r11
            com.apple.android.music.playback.model.MediaAssetInfo r8 = r2.createMediaAssetInfoWithCrabsConfiguration(r3, r5, r6, r7)
            return r8
        L3a:
            r7.toString()
            return r1
    }

    public com.apple.android.music.playback.model.MediaAssetInfo assetInfoFromMediaApi(long r8, java.lang.String[] r10, com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r11) {
            r7 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r7.mediaItem
            java.util.Map r0 = r7.requestExtendedAssetUrls(r0)
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            int r2 = r10.length
            r3 = 0
            r4 = r3
        Ld:
            if (r3 >= r2) goto L32
            r5 = r10[r3]
            java.lang.String r6 = "HLS"
            boolean r6 = java.util.Objects.equals(r5, r6)
            if (r6 != 0) goto L25
            if (r4 != 0) goto L25
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r7.mediaItem
            java.lang.String r4 = r4.getPlaybackStoreId()
            r7.fetchMiniSinfs(r4, r0)
            r4 = 1
        L25:
            com.apple.android.music.playback.model.MediaAssetInfo r5 = r7.assetInfoFromFastPlaybackData(r8, r5, r11)
            if (r5 == 0) goto L2f
            r5.toString()
            return r5
        L2f:
            int r3 = r3 + 1
            goto Ld
        L32:
            return r1
    }

    public void checkCaptivePortal() throws com.apple.android.music.playback.model.NetworkConnectionDeniedException {
            r1 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r1.playerContext
            boolean r0 = r0.pingAppleCaptivePortal()
            if (r0 != 0) goto L1b
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r1.playerContext
            java.lang.String r0 = "https://www.apple.com"
            boolean r1 = r1.isHostReachable(r0)
            if (r1 == 0) goto L13
            goto L1b
        L13:
            com.apple.android.music.playback.model.NetworkConnectionDeniedException r1 = new com.apple.android.music.playback.model.NetworkConnectionDeniedException
            java.lang.String r0 = "Checking captive portal, Host is unreachable with current settings "
            r1.<init>(r0)
            throw r1
        L1b:
            return
    }

    public void fetchAudioAnalysisIfAvailable(com.apple.android.music.playback.model.PlayerMediaItem r2) {
            r1 = this;
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.getName()
            n9.d r1 = p279n9.d.f65794d
            if (r1 != 0) goto L12
            n9.d r1 = new n9.d
            r1.<init>()
            p279n9.d.f65794d = r1
        L12:
            n9.d r1 = p279n9.d.f65794d
            kotlin.jvm.internal.l.d(r1)
            java.lang.String r2 = r2.getSubscriptionStoreId()
            java.util.List r2 = java.util.Collections.singletonList(r2)
            o9.g r0 = p299o9.g.PLAYBACK
            r1.d(r2, r0)
            return
    }

    public long getPlaybackStoreId(com.apple.android.music.playback.model.PlayerMediaItem r1) throws java.io.IOException {
            r0 = this;
            java.lang.String r0 = r1.getPlaybackStoreId()     // Catch: java.lang.NumberFormatException -> L9
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L9
            return r0
        L9:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r0)
            throw r1
    }

    public java.lang.String[] getPreferredFlavors() {
            r1 = this;
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector r0 = r1.flavorSelector
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r1.mediaItem
            java.lang.String[] r1 = r0.preferredFlavorsForMediaItem(r1)
            return r1
    }

    public int getSubscriptionStatusForCurrentUser() throws java.io.IOException {
            r8 = this;
            long r0 = J3.F.b()
            lb.b r8 = D1.v.e()     // Catch: R8.b -> L73
            lb.b$b r8 = r8.h()     // Catch: R8.b -> L73
            com.apple.android.music.foothill.impl.e r8 = r8.f64311b     // Catch: R8.b -> L73
            java.util.ArrayList r8 = r8.a()     // Catch: R8.b -> L73
            r8.size()
            r2 = -1
            r3 = 0
        L17:
            int r4 = r8.size()
            if (r3 >= r4) goto L72
            java.lang.Object r4 = r8.get(r3)
            S8.f r4 = (S8.f) r4
            long r5 = r4.f19184a
            int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r7 == 0) goto L2a
            goto L6f
        L2a:
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            int r4 = r4.f19185b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            if (r4 != 0) goto L39
            java.lang.String r6 = "kFPSubscriptionInitialState"
            goto L65
        L39:
            r6 = 1
            if (r4 != r6) goto L3f
            java.lang.String r6 = "kFPSubscriptionCanStreamContent"
            goto L65
        L3f:
            r6 = 2
            if (r4 != r6) goto L45
            java.lang.String r6 = "kFPSubscriptionCanPlayContent"
            goto L65
        L45:
            r6 = 3
            if (r4 != r6) goto L4b
            java.lang.String r6 = "kFPSubscriptionCanStreamAndPlayContent"
            goto L65
        L4b:
            r6 = 4
            if (r4 != r6) goto L51
            java.lang.String r6 = "kFPSubscriptionCanPlayContentButExpired"
            goto L65
        L51:
            r6 = 8
            if (r4 != r6) goto L58
            java.lang.String r6 = "kFPSubscriptionHasBeenCleaned"
            goto L65
        L58:
            r6 = 9
            if (r4 != r6) goto L5f
            java.lang.String r6 = "kFPSubscriptionHasBeenRemoved"
            goto L65
        L5f:
            java.lang.String r6 = "Unknown Subscription State: "
            java.lang.String r6 = F9.c.a(r4, r6)
        L65:
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r5, r6}
            java.lang.String r5 = "getSubscriptionStatus() FairPlay account id (%d) currentFairPlaySubscriptionStatus: %d - %s "
            java.lang.String.format(r5, r2)
            r2 = r4
        L6f:
            int r3 = r3 + 1
            goto L17
        L72:
            return r2
        L73:
            r8 = move-exception
            r8.toString()
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Error getting subscription status. "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
            throw r0
    }

    @Override // android.os.Handler
    public void handleMessage(android.os.Message r3) {
            r2 = this;
            int r0 = r3.what
            r1 = 1
            if (r0 == r1) goto L33
            r1 = 2
            if (r0 == r1) goto L27
            r1 = 3
            if (r0 == r1) goto L1b
            r1 = 4
            if (r0 == r1) goto Lf
            return
        Lf:
            com.apple.android.music.playback.player.mediasource.AssetRequestCallback r0 = r2.callback
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r2.mediaItem
            java.lang.Object r3 = r3.obj
            java.lang.Exception r3 = (java.lang.Exception) r3
            r0.onPostAssetRequestError(r2, r3)
            return
        L1b:
            com.apple.android.music.playback.player.mediasource.AssetRequestCallback r0 = r2.callback
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r2.mediaItem
            java.lang.Object r3 = r3.obj
            com.apple.android.music.playback.model.MediaAssetInfo r3 = (com.apple.android.music.playback.model.MediaAssetInfo) r3
            r0.onPostAssetRequestComplete(r2, r3)
            return
        L27:
            com.apple.android.music.playback.player.mediasource.AssetRequestCallback r0 = r2.callback
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r2.mediaItem
            java.lang.Object r3 = r3.obj
            java.io.IOException r3 = (java.io.IOException) r3
            r0.onAssetRequestError(r2, r3)
            return
        L33:
            com.apple.android.music.playback.player.mediasource.AssetRequestCallback r0 = r2.callback
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r2.mediaItem
            java.lang.Object r3 = r3.obj
            com.apple.android.music.playback.model.MediaAssetInfo r3 = (com.apple.android.music.playback.model.MediaAssetInfo) r3
            r0.onAssetRequestComplete(r2, r3)
            return
    }

    public boolean isCellularDataSaverEnabled() {
            r1 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r1.playerContext
            boolean r1 = r1.isConnectedToWifi()
            if (r1 != 0) goto L12
            boolean r1 = r0.isCellularDataSaverEnabled()
            if (r1 != 0) goto L1e
        L12:
            boolean r1 = r0.isDebugBuild()
            if (r1 == 0) goto L20
            boolean r1 = r0.isForceCellularDataSaverEnabled()
            if (r1 == 0) goto L20
        L1e:
            r1 = 1
            return r1
        L20:
            r1 = 0
            return r1
    }

    public void postRequestAsset(com.apple.android.music.playback.model.MediaAssetInfo r2) {
            r1 = this;
            r0 = 3
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    public abstract com.apple.android.music.playback.model.MediaAssetInfo requestAsset() throws java.io.IOException;

    public void requestLease() throws java.io.IOException {
            r1 = this;
            r0 = 1
            r1.requestLease(r0)
            return
    }

    public void requestLease(boolean r3) throws java.io.IOException {
            r2 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r2.playerContext
            boolean r0 = r0.shouldUseLeaseForSubscriptionPlayback()
            if (r0 != 0) goto L9
            goto L43
        L9:
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r0 = r2.leaseManager
            boolean r0 = r0.shouldForceLeaseAcquisition()
            r1 = 0
            if (r0 != 0) goto L25
            int r0 = r2.getSubscriptionStatusForCurrentUser()
            if (r0 != 0) goto L19
            goto L25
        L19:
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r3 = r2.leaseManager
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r2.mediaItem
            java.lang.String r2 = r2.getPlaybackStoreId()
            r3.requestLeaseAsync(r2, r1)
            return
        L25:
            if (r3 == 0) goto L38
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r3 = r2.leaseManager     // Catch: java.lang.Exception -> L33
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r2.mediaItem     // Catch: java.lang.Exception -> L33
            java.lang.String r2 = r2.getPlaybackStoreId()     // Catch: java.lang.Exception -> L33
            r3.requestLeaseAwait(r2)     // Catch: java.lang.Exception -> L33
            goto L43
        L33:
            r2 = move-exception
            r2.getMessage()
            goto L43
        L38:
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r3 = r2.leaseManager
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r2.mediaItem
            java.lang.String r2 = r2.getPlaybackStoreId()
            r3.requestLeaseAsync(r2, r1)
        L43:
            return
    }

    @Override // java.lang.Runnable
    public void run() {
            r3 = this;
            java.lang.System.currentTimeMillis()
            r0 = 0
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r3.requestAsset()     // Catch: java.io.IOException -> L14 java.lang.Exception -> L16 android.os.OperationCanceledException -> L28
            r1 = 1
            android.os.Message r1 = r3.obtainMessage(r1, r0)     // Catch: java.io.IOException -> L14 java.lang.Exception -> L16 android.os.OperationCanceledException -> L28
            r1.sendToTarget()     // Catch: java.io.IOException -> L14 java.lang.Exception -> L16 android.os.OperationCanceledException -> L28
            java.lang.System.currentTimeMillis()     // Catch: java.io.IOException -> L14 java.lang.Exception -> L16 android.os.OperationCanceledException -> L28
            goto L28
        L14:
            r1 = move-exception
            goto L20
        L16:
            r3 = move-exception
            com.apple.android.music.playback.player.mediasource.BaseAssetRequest$RequestAssetUnhandledException r0 = new com.apple.android.music.playback.player.mediasource.BaseAssetRequest$RequestAssetUnhandledException
            r0.<init>(r3)
            p080dc.c.c(r0)
            throw r3
        L20:
            r2 = 2
            android.os.Message r1 = r3.obtainMessage(r2, r1)
            r1.sendToTarget()
        L28:
            if (r0 == 0) goto L2d
            r3.postRequestAsset(r0)
        L2d:
            java.lang.System.currentTimeMillis()
            return
    }

    public boolean shouldWaitForLease(boolean r14, boolean r15) {
            r13 = this;
            long r0 = J3.F.b()
            r2 = 1
            lb.b r3 = D1.v.e()     // Catch: R8.b -> L8f
            lb.b$b r3 = r3.h()     // Catch: R8.b -> L8f
            com.apple.android.music.foothill.impl.e r3 = r3.f64311b     // Catch: R8.b -> L8f
            java.util.ArrayList r3 = r3.a()     // Catch: R8.b -> L8f
            r3.size()
            r4 = 0
            r6 = r2
            r5 = r4
        L19:
            int r7 = r3.size()
            if (r5 >= r7) goto L8e
            java.lang.Object r7 = r3.get(r5)
            S8.f r7 = (S8.f) r7
            long r8 = r7.f19184a
            int r10 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r10 == 0) goto L2d
            goto L8b
        L2d:
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            int r7 = r7.f19185b
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)
            r10 = 3
            r11 = 2
            if (r7 != 0) goto L3e
            java.lang.String r12 = "kFPSubscriptionInitialState"
            goto L67
        L3e:
            if (r7 != r2) goto L43
            java.lang.String r12 = "kFPSubscriptionCanStreamContent"
            goto L67
        L43:
            if (r7 != r11) goto L48
            java.lang.String r12 = "kFPSubscriptionCanPlayContent"
            goto L67
        L48:
            if (r7 != r10) goto L4d
            java.lang.String r12 = "kFPSubscriptionCanStreamAndPlayContent"
            goto L67
        L4d:
            r12 = 4
            if (r7 != r12) goto L53
            java.lang.String r12 = "kFPSubscriptionCanPlayContentButExpired"
            goto L67
        L53:
            r12 = 8
            if (r7 != r12) goto L5a
            java.lang.String r12 = "kFPSubscriptionHasBeenCleaned"
            goto L67
        L5a:
            r12 = 9
            if (r7 != r12) goto L61
            java.lang.String r12 = "kFPSubscriptionHasBeenRemoved"
            goto L67
        L61:
            java.lang.String r12 = "Unknown Subscription State: "
            java.lang.String r12 = F9.c.a(r7, r12)
        L67:
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r9, r12}
            java.lang.String r9 = "shouldWaitForLease() FairPlay account id (%d) currentFairPlaySubscriptionStatus: %d - %s"
            java.lang.String.format(r9, r8)
            if (r7 != 0) goto L74
        L72:
            r6 = r2
            goto L8b
        L74:
            if (r7 != r2) goto L81
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r6 = r13.leaseManager
            boolean r6 = r6.isCurrentLeaseExpired()
            if (r6 == 0) goto L8a
            if (r15 != 0) goto L8a
            goto L72
        L81:
            if (r7 != r11) goto L88
            if (r14 != 0) goto L8a
            if (r15 != 0) goto L8a
            goto L72
        L88:
            if (r7 != r10) goto L8b
        L8a:
            r6 = r4
        L8b:
            int r5 = r5 + 1
            goto L19
        L8e:
            return r6
        L8f:
            r13 = move-exception
            r13.toString()
            return r2
    }

    public void throwIfAgeVerificationNeeded() throws com.apple.android.music.playback.model.ErrorConditionException {
            r4 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r4.playerContext
            long r0 = r0.getAgeVerificationExpirationDate()
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r4.mediaItem
            boolean r4 = r4.isExplicitContent()
            if (r4 == 0) goto L27
            r2 = 0
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 > 0) goto L27
            long r2 = java.lang.System.currentTimeMillis()
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L1d
            goto L27
        L1d:
            com.apple.android.music.playback.model.ErrorConditionException r4 = new com.apple.android.music.playback.model.ErrorConditionException
            java.lang.String r0 = "PLAYBACK_ERRORCODE_AGE_VERIFICATION_REQUIRED"
            r1 = 3770(0xeba, float:5.283E-42)
            r4.<init>(r0, r1)
            throw r4
        L27:
            return
    }
}
