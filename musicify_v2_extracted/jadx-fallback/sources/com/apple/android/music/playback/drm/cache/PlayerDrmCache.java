package com.apple.android.music.playback.drm.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001aH\u0016J\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010 \u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010!\u001a\u00020\u0015H\u0016J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%H\u0002J\u001a\u0010&\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J\u001a\u0010'\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;", "Lcom/apple/android/music/playback/drm/cache/DrmCache;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "drmDataStorageFolderName", "assetCertificateDataFileName", "radioCertificateDataFileName", "sharedLicenseKeyDataFileName", "contentLicenseKeyFileName", "readAssetCertificateData", "Lcom/apple/android/music/playback/drm/model/CertificateData;", "writeAssetCertificateData", "Ljava/io/File;", "certificateData", "clearAssetCertificateData", "", "readRadioCertificateData", "writeRadioCertificateData", "clearRadioCertificateData", "readSharedLicenseKeyData", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "writeSharedLicenseKeyData", "licenseKeyData", "readContentLicenseKeyData", "assetId", "licenseKeyDir", "writeContentLicenseKeyData", "clearSharedLicenseKeyData", "clearContentLicenseKeyData", "getDrmStorage", "context", "Landroid/content/Context;", "getMediaAssetCacheStorage", "convertPersistentKeyDataToLicenseKeyData", "persistentKeyFile", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerDrmCache implements com.apple.android.music.playback.drm.cache.DrmCache {
    private final java.lang.String TAG;
    private final java.lang.String assetCertificateDataFileName;
    private final java.lang.String contentLicenseKeyFileName;
    private final java.lang.String drmDataStorageFolderName;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private final java.lang.String radioCertificateDataFileName;
    private final java.lang.String sharedLicenseKeyDataFileName;

    public PlayerDrmCache(com.apple.android.music.playback.player.MediaPlayerContext r2) {
            r1 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.playerContext = r2
            java.lang.String r2 = "PlayerDrmCache"
            r1.TAG = r2
            java.lang.String r2 = "foothill"
            r1.drmDataStorageFolderName = r2
            java.lang.String r2 = "fpsCert.nfo"
            r1.assetCertificateDataFileName = r2
            java.lang.String r2 = "radioFpsCert.nfo"
            r1.radioCertificateDataFileName = r2
            java.lang.String r2 = "sharedKey.nfo"
            r1.sharedLicenseKeyDataFileName = r2
            java.lang.String r2 = "contentKey.nfo"
            r1.contentLicenseKeyFileName = r2
            return
    }

    private final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData convertPersistentKeyDataToLicenseKeyData(java.lang.String r21, java.io.File r22) {
            r20 = this;
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L8f
            r1 = r22
            java.lang.String r0 = li.d.j(r1, r0)     // Catch: java.lang.Exception -> L8f
            gk.c$a r2 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Exception -> L8f
            r2.getClass()     // Catch: java.lang.Exception -> L8f
            com.apple.android.music.playback.drm.model.PersistentKeyData$Companion r3 = com.apple.android.music.playback.drm.model.PersistentKeyData.Companion     // Catch: java.lang.Exception -> L8f
            bk.c r3 = r3.serializer()     // Catch: java.lang.Exception -> L8f
            java.lang.Object r0 = r2.b(r3, r0)     // Catch: java.lang.Exception -> L8f
            com.apple.android.music.playback.drm.model.PersistentKeyData r0 = (com.apple.android.music.playback.drm.model.PersistentKeyData) r0     // Catch: java.lang.Exception -> L8f
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1 = new com.google.android.exoplayer2.drm.appledrm.LicenseKeyData     // Catch: java.lang.Exception -> L8f
            com.apple.android.music.playback.drm.model.PersistentKeyMetadata r2 = r0.getMetadata()     // Catch: java.lang.Exception -> L8f
            if (r2 == 0) goto L27
            java.lang.String r2 = r2.getStoreId()     // Catch: java.lang.Exception -> L8f
            if (r2 != 0) goto L29
        L27:
            r2 = r21
        L29:
            com.apple.android.music.playback.drm.model.PersistentKeyMetadata r3 = r0.getMetadata()     // Catch: java.lang.Exception -> L8f
            java.lang.String r4 = ""
            if (r3 == 0) goto L37
            java.lang.String r3 = r3.getKeyServerUri()     // Catch: java.lang.Exception -> L8f
            if (r3 != 0) goto L38
        L37:
            r3 = r4
        L38:
            com.apple.android.music.playback.drm.model.PersistentKeyMetadata r5 = r0.getMetadata()     // Catch: java.lang.Exception -> L8f
            if (r5 == 0) goto L44
            java.lang.String r5 = r5.getKeyUri()     // Catch: java.lang.Exception -> L8f
            if (r5 != 0) goto L45
        L44:
            r5 = r4
        L45:
            java.lang.String r6 = r0.getPersistentKey()     // Catch: java.lang.Exception -> L8f
            if (r6 != 0) goto L4c
            r6 = r4
        L4c:
            com.apple.android.music.playback.drm.model.PersistentKeyMetadata r7 = r0.getMetadata()     // Catch: java.lang.Exception -> L8f
            if (r7 == 0) goto L58
            java.lang.String r7 = r7.getKeyServerProtocolType()     // Catch: java.lang.Exception -> L8f
            if (r7 != 0) goto L59
        L58:
            r7 = r4
        L59:
            com.apple.android.music.playback.drm.model.PersistentKeyMetadata r8 = r0.getMetadata()     // Catch: java.lang.Exception -> L8f
            if (r8 == 0) goto L65
            java.lang.String r8 = r8.getKeyFormatVersion()     // Catch: java.lang.Exception -> L8f
            if (r8 != 0) goto L66
        L65:
            r8 = r4
        L66:
            com.apple.android.music.playback.drm.model.PersistentKeyMetadata r0 = r0.getMetadata()     // Catch: java.lang.Exception -> L8f
            if (r0 == 0) goto L74
            java.lang.String r0 = r0.getKeyCertUri()     // Catch: java.lang.Exception -> L8f
            if (r0 != 0) goto L73
            goto L74
        L73:
            r4 = r0
        L74:
            long r12 = r22.lastModified()     // Catch: java.lang.Exception -> L8f
            long r14 = r22.lastModified()     // Catch: java.lang.Exception -> L8f
            r9 = 1
            r10 = 0
            r16 = 0
            r18 = 0
            r19 = r8
            r8 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r19
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r16, r18)     // Catch: java.lang.Exception -> L8f
            return r1
        L8f:
            r0 = move-exception
            r0.toString()
            r0 = 0
            return r0
    }

    private final java.io.File getDrmStorage(android.content.Context r8) {
            r7 = this;
            java.io.File r0 = new java.io.File
            java.io.File r8 = r8.getFilesDir()
            java.lang.String r1 = r7.drmDataStorageFolderName
            r0.<init>(r8, r1)
            boolean r8 = r0.exists()
            if (r8 != 0) goto L2a
            boolean r8 = r0.mkdirs()
            if (r8 == 0) goto L18
            goto L2a
        L18:
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r1 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r7 = r7.drmDataStorageFolderName
            java.lang.String r8 = "Unable to create directory "
            java.lang.String r3 = A.b.e(r8, r7)
            r5 = 4
            r6 = 0
            r2 = -1
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            throw r1
        L2a:
            return r0
    }

    private final java.io.File getMediaAssetCacheStorage(com.apple.android.music.playback.player.MediaPlayerContext r8, java.lang.String r9) {
            r7 = this;
            java.io.File r7 = r8.getAssetCacheDirectory()
            if (r7 == 0) goto L5a
            boolean r8 = r7.exists()
            if (r8 == 0) goto L5a
            java.io.File r8 = new java.io.File     // Catch: java.lang.Exception -> L28
            java.lang.String r0 = "HLS"
            java.util.Locale r1 = java.util.Locale.ROOT     // Catch: java.lang.Exception -> L28
            java.lang.String r0 = r0.toLowerCase(r1)     // Catch: java.lang.Exception -> L28
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Exception -> L28
            r8.<init>(r7, r0)     // Catch: java.lang.Exception -> L28
            boolean r7 = r8.exists()     // Catch: java.lang.Exception -> L28
            if (r7 != 0) goto L2b
            r8.mkdir()     // Catch: java.lang.Exception -> L28
            goto L2b
        L28:
            r0 = move-exception
            r7 = r0
            goto L3a
        L2b:
            java.io.File r7 = new java.io.File     // Catch: java.lang.Exception -> L28
            r7.<init>(r8, r9)     // Catch: java.lang.Exception -> L28
            boolean r8 = r7.exists()     // Catch: java.lang.Exception -> L28
            if (r8 != 0) goto L39
            r7.mkdir()     // Catch: java.lang.Exception -> L28
        L39:
            return r7
        L3a:
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r0 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "getMediaAssetCacheStorage() assetId: "
            r8.<init>(r1)
            r8.append(r9)
            java.lang.String r9 = ". "
            r8.append(r9)
            r8.append(r7)
            java.lang.String r2 = r8.toString()
            r4 = 4
            r5 = 0
            r1 = -1
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        L5a:
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r1 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r7 = "getMediaAssetCacheStorage() unable to create asset directory to write key for assetId: "
            java.lang.String r3 = A.b.e(r7, r9)
            r5 = 4
            r6 = 0
            r2 = -1
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            throw r1
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public void clearAssetCertificateData() {
            r3 = this;
            java.io.File r0 = new java.io.File
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r3.playerContext
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r2 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.io.File r1 = r3.getDrmStorage(r1)
            java.lang.String r3 = r3.assetCertificateDataFileName
            r0.<init>(r1, r3)
            boolean r3 = r0.exists()
            if (r3 == 0) goto L1f
            r0.delete()
        L1f:
            return
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public void clearContentLicenseKeyData(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "assetId"
            kotlin.jvm.internal.l.g(r3, r0)
            java.io.File r0 = new java.io.File
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r2.playerContext
            java.io.File r3 = r2.getMediaAssetCacheStorage(r1, r3)
            java.lang.String r2 = r2.contentLicenseKeyFileName
            r0.<init>(r3, r2)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L1b
            r0.delete()
        L1b:
            return
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public void clearRadioCertificateData() {
            r3 = this;
            java.io.File r0 = new java.io.File
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r3.playerContext
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r2 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.io.File r1 = r3.getDrmStorage(r1)
            java.lang.String r3 = r3.radioCertificateDataFileName
            r0.<init>(r1, r3)
            boolean r3 = r0.exists()
            if (r3 == 0) goto L1f
            r0.delete()
        L1f:
            return
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public void clearSharedLicenseKeyData() {
            r3 = this;
            java.io.File r0 = new java.io.File
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r3.playerContext
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r2 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.io.File r1 = r3.getDrmStorage(r1)
            java.lang.String r3 = r3.sharedLicenseKeyDataFileName
            r0.<init>(r1, r3)
            boolean r3 = r0.exists()
            if (r3 == 0) goto L1f
            r0.delete()
        L1f:
            return
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public com.apple.android.music.playback.drm.model.CertificateData readAssetCertificateData() throws com.apple.android.music.playback.drm.exceptions.DrmCertificateException {
            r6 = this;
            java.io.File r0 = new java.io.File
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r6.playerContext
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r2 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.io.File r1 = r6.getDrmStorage(r1)
            java.lang.String r6 = r6.assetCertificateDataFileName
            r0.<init>(r1, r6)
            boolean r6 = r0.exists()
            if (r6 != 0) goto L1e
            r6 = 0
            return r6
        L1e:
            com.apple.android.music.playback.drm.model.CertificateData r6 = new com.apple.android.music.playback.drm.model.CertificateData     // Catch: java.io.IOException -> L2a
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b     // Catch: java.io.IOException -> L2a
            java.lang.String r0 = li.d.j(r0, r1)     // Catch: java.io.IOException -> L2a
            r6.<init>(r0)     // Catch: java.io.IOException -> L2a
            return r6
        L2a:
            r0 = move-exception
            r6 = r0
            com.apple.android.music.playback.drm.exceptions.DrmCertificateException r0 = new com.apple.android.music.playback.drm.exceptions.DrmCertificateException
            java.lang.String r6 = r6.getMessage()
            java.lang.String r1 = "Error reading asset certificate from device. Message: "
            java.lang.String r2 = A.b.e(r1, r6)
            r1 = -1
            r3 = 0
            r4 = 4
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public com.google.android.exoplayer2.drm.appledrm.LicenseKeyData readContentLicenseKeyData(java.lang.String r9, java.lang.String r10) throws com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException {
            r8 = this;
            java.lang.String r1 = ". Message: "
            java.lang.String r0 = "assetId"
            kotlin.jvm.internal.l.g(r9, r0)
            if (r10 == 0) goto Lf
            java.io.File r0 = new java.io.File
            r0.<init>(r10)
            goto L15
        Lf:
            com.apple.android.music.playback.player.MediaPlayerContext r10 = r8.playerContext
            java.io.File r0 = r8.getMediaAssetCacheStorage(r10, r9)
        L15:
            java.io.File r10 = new java.io.File
            java.lang.String r2 = r8.contentLicenseKeyFileName
            r10.<init>(r0, r2)
            boolean r2 = r10.exists()
            if (r2 == 0) goto L65
            gk.c$a r8 = gk.AbstractC5005c.f58899d     // Catch: java.io.IOException -> L3a java.lang.IllegalArgumentException -> L3d
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b     // Catch: java.io.IOException -> L3a java.lang.IllegalArgumentException -> L3d
            java.lang.String r10 = li.d.j(r10, r0)     // Catch: java.io.IOException -> L3a java.lang.IllegalArgumentException -> L3d
            r8.getClass()     // Catch: java.io.IOException -> L3a java.lang.IllegalArgumentException -> L3d
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$Companion r0 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.Companion     // Catch: java.io.IOException -> L3a java.lang.IllegalArgumentException -> L3d
            bk.c r0 = r0.serializer()     // Catch: java.io.IOException -> L3a java.lang.IllegalArgumentException -> L3d
            java.lang.Object r8 = r8.b(r0, r10)     // Catch: java.io.IOException -> L3a java.lang.IllegalArgumentException -> L3d
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r8 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r8     // Catch: java.io.IOException -> L3a java.lang.IllegalArgumentException -> L3d
            return r8
        L3a:
            r0 = move-exception
            r8 = r0
            goto L40
        L3d:
            r0 = move-exception
            r8 = r0
            goto L54
        L40:
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r2 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r8 = r8.getMessage()
            java.lang.String r10 = "Error reading content license key data with assetId: "
            java.lang.String r4 = J4.C1480w1.d(r10, r9, r1, r8)
            r3 = -1
            r5 = 0
            r6 = 4
            r7 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            throw r2
        L54:
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r10 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r0 = r8.getMessage()
            java.lang.String r2 = "Error parsing content license key file with assetId: "
            java.lang.String r9 = J4.C1480w1.d(r2, r9, r1, r0)
            r0 = -1
            r10.<init>(r0, r9, r8)
            throw r10
        L65:
            java.io.File r10 = new java.io.File
            java.lang.String r1 = "persistentKey.nfo"
            r10.<init>(r0, r1)
            boolean r1 = r10.exists()
            r2 = 0
            if (r1 == 0) goto L8d
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1 = r8.convertPersistentKeyDataToLicenseKeyData(r9, r10)
            if (r1 == 0) goto L8d
            if (r0 == 0) goto L7f
            java.lang.String r2 = r0.getAbsolutePath()
        L7f:
            java.io.File r8 = r8.writeContentLicenseKeyData(r1, r9, r2)
            boolean r8 = r8.exists()
            if (r8 == 0) goto L8c
            r10.delete()
        L8c:
            return r1
        L8d:
            return r2
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public com.apple.android.music.playback.drm.model.CertificateData readRadioCertificateData() throws com.apple.android.music.playback.drm.exceptions.DrmCertificateException {
            r6 = this;
            java.io.File r0 = new java.io.File
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r6.playerContext
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r2 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.io.File r1 = r6.getDrmStorage(r1)
            java.lang.String r6 = r6.radioCertificateDataFileName
            r0.<init>(r1, r6)
            boolean r6 = r0.exists()
            if (r6 != 0) goto L1e
            r6 = 0
            return r6
        L1e:
            com.apple.android.music.playback.drm.model.CertificateData r6 = new com.apple.android.music.playback.drm.model.CertificateData     // Catch: java.io.IOException -> L2a
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b     // Catch: java.io.IOException -> L2a
            java.lang.String r0 = li.d.j(r0, r1)     // Catch: java.io.IOException -> L2a
            r6.<init>(r0)     // Catch: java.io.IOException -> L2a
            return r6
        L2a:
            r0 = move-exception
            r6 = r0
            com.apple.android.music.playback.drm.exceptions.DrmCertificateException r0 = new com.apple.android.music.playback.drm.exceptions.DrmCertificateException
            java.lang.String r6 = r6.getMessage()
            java.lang.String r1 = "Error reading radio certificate from device. Message: "
            java.lang.String r2 = A.b.e(r1, r6)
            r1 = -1
            r3 = 0
            r4 = 4
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public com.google.android.exoplayer2.drm.appledrm.LicenseKeyData readSharedLicenseKeyData() throws com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException {
            r6 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r6.playerContext
            android.content.Context r0 = r0.getApplicationContext()
            java.lang.String r1 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.io.File r0 = r6.getDrmStorage(r0)
            java.io.File r1 = new java.io.File
            java.lang.String r2 = r6.sharedLicenseKeyDataFileName
            r1.<init>(r0, r2)
            boolean r2 = r1.exists()
            if (r2 == 0) goto L5d
            gk.c$a r6 = gk.AbstractC5005c.f58899d     // Catch: java.io.IOException -> L34 java.lang.IllegalArgumentException -> L4a
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b     // Catch: java.io.IOException -> L34 java.lang.IllegalArgumentException -> L4a
            java.lang.String r0 = li.d.j(r1, r0)     // Catch: java.io.IOException -> L34 java.lang.IllegalArgumentException -> L4a
            r6.getClass()     // Catch: java.io.IOException -> L34 java.lang.IllegalArgumentException -> L4a
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$Companion r1 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.Companion     // Catch: java.io.IOException -> L34 java.lang.IllegalArgumentException -> L4a
            bk.c r1 = r1.serializer()     // Catch: java.io.IOException -> L34 java.lang.IllegalArgumentException -> L4a
            java.lang.Object r6 = r6.b(r1, r0)     // Catch: java.io.IOException -> L34 java.lang.IllegalArgumentException -> L4a
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r6 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r6     // Catch: java.io.IOException -> L34 java.lang.IllegalArgumentException -> L4a
            return r6
        L34:
            r0 = move-exception
            r6 = r0
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r0 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r6 = r6.getMessage()
            java.lang.String r1 = "Error reading shared license key data. Message: "
            java.lang.String r2 = A.b.e(r1, r6)
            r1 = -1
            r3 = 0
            r4 = 4
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        L4a:
            r0 = move-exception
            r6 = r0
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r0 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r1 = r6.getMessage()
            java.lang.String r2 = "Error parsing shared license key data. Message: "
            java.lang.String r1 = A.b.e(r2, r1)
            r2 = -1
            r0.<init>(r2, r1, r6)
            throw r0
        L5d:
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "persistentKey.nfo"
            r1.<init>(r0, r2)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L80
            java.lang.String r0 = "0"
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r6.convertPersistentKeyDataToLicenseKeyData(r0, r1)
            if (r0 == 0) goto L80
            java.io.File r6 = r6.writeSharedLicenseKeyData(r0)
            boolean r6 = r6.exists()
            if (r6 == 0) goto L7f
            r1.delete()
        L7f:
            return r0
        L80:
            r6 = 0
            return r6
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public java.io.File writeAssetCertificateData(com.apple.android.music.playback.drm.model.CertificateData r7) throws com.apple.android.music.playback.drm.exceptions.DrmCertificateException {
            r6 = this;
            java.lang.String r0 = "certificateData"
            kotlin.jvm.internal.l.g(r7, r0)
            java.io.File r0 = new java.io.File
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r6.playerContext
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r2 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.io.File r1 = r6.getDrmStorage(r1)
            java.lang.String r6 = r6.assetCertificateDataFileName
            r0.<init>(r1, r6)
            java.lang.String r6 = r7.getCertificate()     // Catch: java.io.IOException -> L23
            li.d.l(r0, r6)     // Catch: java.io.IOException -> L23
            return r0
        L23:
            r0 = move-exception
            r6 = r0
            com.apple.android.music.playback.drm.exceptions.DrmCertificateException r0 = new com.apple.android.music.playback.drm.exceptions.DrmCertificateException
            java.lang.String r6 = r6.getMessage()
            java.lang.String r7 = "Error writing asset certificate to device. Message: "
            java.lang.String r2 = A.b.e(r7, r6)
            r1 = -1
            r3 = 0
            r4 = 4
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public java.io.File writeContentLicenseKeyData(com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r10, java.lang.String r11, java.lang.String r12) {
            r9 = this;
            java.lang.String r1 = ". Message: "
            java.lang.String r2 = "Error writing content license key data to device with assetId: "
            java.lang.String r0 = "licenseKeyData"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "assetId"
            kotlin.jvm.internal.l.g(r11, r0)
            if (r12 == 0) goto L16
            java.io.File r0 = new java.io.File
            r0.<init>(r12)
            goto L1c
        L16:
            com.apple.android.music.playback.player.MediaPlayerContext r12 = r9.playerContext
            java.io.File r0 = r9.getMediaAssetCacheStorage(r12, r11)
        L1c:
            java.io.File r12 = new java.io.File
            java.lang.String r9 = r9.contentLicenseKeyFileName
            r12.<init>(r0, r9)
            gk.c$a r9 = gk.AbstractC5005c.f58899d     // Catch: java.lang.IllegalArgumentException -> L36 java.io.IOException -> L39
            r9.getClass()     // Catch: java.lang.IllegalArgumentException -> L36 java.io.IOException -> L39
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$Companion r0 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.Companion     // Catch: java.lang.IllegalArgumentException -> L36 java.io.IOException -> L39
            bk.c r0 = r0.serializer()     // Catch: java.lang.IllegalArgumentException -> L36 java.io.IOException -> L39
            java.lang.String r9 = r9.d(r0, r10)     // Catch: java.lang.IllegalArgumentException -> L36 java.io.IOException -> L39
            li.d.l(r12, r9)     // Catch: java.lang.IllegalArgumentException -> L36 java.io.IOException -> L39
            return r12
        L36:
            r0 = move-exception
            r9 = r0
            goto L3c
        L39:
            r0 = move-exception
            r9 = r0
            goto L4e
        L3c:
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r3 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r9 = r9.getMessage()
            java.lang.String r5 = J4.C1480w1.d(r2, r11, r1, r9)
            r4 = -1
            r6 = 0
            r7 = 4
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            throw r3
        L4e:
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r3 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r9 = r9.getMessage()
            java.lang.String r5 = J4.C1480w1.d(r2, r11, r1, r9)
            r4 = -1
            r6 = 0
            r7 = 4
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            throw r3
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public java.io.File writeRadioCertificateData(com.apple.android.music.playback.drm.model.CertificateData r7) throws com.apple.android.music.playback.drm.exceptions.DrmCertificateException {
            r6 = this;
            java.lang.String r0 = "certificateData"
            kotlin.jvm.internal.l.g(r7, r0)
            java.io.File r0 = new java.io.File
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r6.playerContext
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r2 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.io.File r1 = r6.getDrmStorage(r1)
            java.lang.String r6 = r6.radioCertificateDataFileName
            r0.<init>(r1, r6)
            java.lang.String r6 = r7.getCertificate()     // Catch: java.io.IOException -> L23
            li.d.l(r0, r6)     // Catch: java.io.IOException -> L23
            return r0
        L23:
            r0 = move-exception
            r6 = r0
            com.apple.android.music.playback.drm.exceptions.DrmCertificateException r0 = new com.apple.android.music.playback.drm.exceptions.DrmCertificateException
            java.lang.String r6 = r6.getMessage()
            java.lang.String r7 = "Error writing radio certificate to device. Message: "
            java.lang.String r2 = A.b.e(r7, r6)
            r1 = -1
            r3 = 0
            r4 = 4
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public java.io.File writeSharedLicenseKeyData(com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r9) throws com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException {
            r8 = this;
            java.lang.String r1 = "Error writing shared license key data to device. Message: "
            java.lang.String r0 = "licenseKeyData"
            kotlin.jvm.internal.l.g(r9, r0)
            java.io.File r0 = new java.io.File
            com.apple.android.music.playback.player.MediaPlayerContext r2 = r8.playerContext
            android.content.Context r2 = r2.getApplicationContext()
            java.lang.String r3 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.io.File r2 = r8.getDrmStorage(r2)
            java.lang.String r8 = r8.sharedLicenseKeyDataFileName
            r0.<init>(r2, r8)
            gk.c$a r8 = gk.AbstractC5005c.f58899d     // Catch: java.lang.IllegalArgumentException -> L30 java.io.IOException -> L33
            r8.getClass()     // Catch: java.lang.IllegalArgumentException -> L30 java.io.IOException -> L33
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$Companion r2 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.Companion     // Catch: java.lang.IllegalArgumentException -> L30 java.io.IOException -> L33
            bk.c r2 = r2.serializer()     // Catch: java.lang.IllegalArgumentException -> L30 java.io.IOException -> L33
            java.lang.String r8 = r8.d(r2, r9)     // Catch: java.lang.IllegalArgumentException -> L30 java.io.IOException -> L33
            li.d.l(r0, r8)     // Catch: java.lang.IllegalArgumentException -> L30 java.io.IOException -> L33
            return r0
        L30:
            r0 = move-exception
            r8 = r0
            goto L36
        L33:
            r0 = move-exception
            r8 = r0
            goto L48
        L36:
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r2 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r8 = r8.getMessage()
            java.lang.String r4 = A.b.e(r1, r8)
            r3 = -1
            r5 = 0
            r6 = 4
            r7 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            throw r2
        L48:
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r2 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r8 = r8.getMessage()
            java.lang.String r4 = A.b.e(r1, r8)
            r3 = -1
            r5 = 0
            r6 = 4
            r7 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            throw r2
    }
}
