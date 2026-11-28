.class public final Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/drm/cache/DrmCache;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\u0008\u0010\u0014\u001a\u00020\u0015H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\u0008\u0010\u0018\u001a\u00020\u0015H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001aH\u0016J\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u00072\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010 \u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00072\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0008\u0010!\u001a\u00020\u0015H\u0016J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%H\u0002J\u001a\u0010&\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J\u001a\u0010\'\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \u0008*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"
    }
    d2 = {
        "Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;",
        "Lcom/apple/android/music/playback/drm/cache/DrmCache;",
        "playerContext",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "<init>",
        "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "drmDataStorageFolderName",
        "assetCertificateDataFileName",
        "radioCertificateDataFileName",
        "sharedLicenseKeyDataFileName",
        "contentLicenseKeyFileName",
        "readAssetCertificateData",
        "Lcom/apple/android/music/playback/drm/model/CertificateData;",
        "writeAssetCertificateData",
        "Ljava/io/File;",
        "certificateData",
        "clearAssetCertificateData",
        "",
        "readRadioCertificateData",
        "writeRadioCertificateData",
        "clearRadioCertificateData",
        "readSharedLicenseKeyData",
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "writeSharedLicenseKeyData",
        "licenseKeyData",
        "readContentLicenseKeyData",
        "assetId",
        "licenseKeyDir",
        "writeContentLicenseKeyData",
        "clearSharedLicenseKeyData",
        "clearContentLicenseKeyData",
        "getDrmStorage",
        "context",
        "Landroid/content/Context;",
        "getMediaAssetCacheStorage",
        "convertPersistentKeyDataToLicenseKeyData",
        "persistentKeyFile",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final TAG:Ljava/lang/String;

.field private final assetCertificateDataFileName:Ljava/lang/String;

.field private final contentLicenseKeyFileName:Ljava/lang/String;

.field private final drmDataStorageFolderName:Ljava/lang/String;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private final radioCertificateDataFileName:Ljava/lang/String;

.field private final sharedLicenseKeyDataFileName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V
    .locals 1

    .line 1
    const-string v0, "playerContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 10
    .line 11
    const-string p1, "PlayerDrmCache"

    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->TAG:Ljava/lang/String;

    .line 14
    .line 15
    const-string p1, "foothill"

    .line 16
    .line 17
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->drmDataStorageFolderName:Ljava/lang/String;

    .line 18
    .line 19
    const-string p1, "fpsCert.nfo"

    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->assetCertificateDataFileName:Ljava/lang/String;

    .line 22
    .line 23
    const-string p1, "radioFpsCert.nfo"

    .line 24
    .line 25
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->radioCertificateDataFileName:Ljava/lang/String;

    .line 26
    .line 27
    const-string p1, "sharedKey.nfo"

    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->sharedLicenseKeyDataFileName:Ljava/lang/String;

    .line 30
    .line 31
    const-string p1, "contentKey.nfo"

    .line 32
    .line 33
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->contentLicenseKeyFileName:Ljava/lang/String;

    .line 34
    .line 35
    return-void
.end method

.method private final convertPersistentKeyDataToLicenseKeyData(Ljava/lang/String;Ljava/io/File;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 20

    .line 1
    :try_start_0
    sget-object v0, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    invoke-static {v1, v0}, Lli/d;->j(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v2, Lgk/c;->d:Lgk/c$a;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    sget-object v3, Lcom/apple/android/music/playback/drm/model/PersistentKeyData;->Companion:Lcom/apple/android/music/playback/drm/model/PersistentKeyData$Companion;

    .line 15
    .line 16
    invoke-virtual {v3}, Lcom/apple/android/music/playback/drm/model/PersistentKeyData$Companion;->serializer()Lbk/c;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v2, v3, v0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/apple/android/music/playback/drm/model/PersistentKeyData;

    .line 25
    .line 26
    new-instance v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/model/PersistentKeyData;->getMetadata()Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    invoke-virtual {v2}, Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;->getStoreId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    if-nez v2, :cond_1

    .line 39
    .line 40
    :cond_0
    move-object/from16 v2, p1

    .line 41
    .line 42
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/model/PersistentKeyData;->getMetadata()Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;

    .line 43
    .line 44
    .line 45
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    const-string v4, ""

    .line 47
    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    :try_start_1
    invoke-virtual {v3}, Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;->getKeyServerUri()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    if-nez v3, :cond_3

    .line 55
    .line 56
    :cond_2
    move-object v3, v4

    .line 57
    :cond_3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/model/PersistentKeyData;->getMetadata()Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    if-eqz v5, :cond_4

    .line 62
    .line 63
    invoke-virtual {v5}, Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;->getKeyUri()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    if-nez v5, :cond_5

    .line 68
    .line 69
    :cond_4
    move-object v5, v4

    .line 70
    :cond_5
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/model/PersistentKeyData;->getPersistentKey()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    if-nez v6, :cond_6

    .line 75
    .line 76
    move-object v6, v4

    .line 77
    :cond_6
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/model/PersistentKeyData;->getMetadata()Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    if-eqz v7, :cond_7

    .line 82
    .line 83
    invoke-virtual {v7}, Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;->getKeyServerProtocolType()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    if-nez v7, :cond_8

    .line 88
    .line 89
    :cond_7
    move-object v7, v4

    .line 90
    :cond_8
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/model/PersistentKeyData;->getMetadata()Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    if-eqz v8, :cond_9

    .line 95
    .line 96
    invoke-virtual {v8}, Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;->getKeyFormatVersion()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    if-nez v8, :cond_a

    .line 101
    .line 102
    :cond_9
    move-object v8, v4

    .line 103
    :cond_a
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/model/PersistentKeyData;->getMetadata()Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    if-eqz v0, :cond_c

    .line 108
    .line 109
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;->getKeyCertUri()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-nez v0, :cond_b

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_b
    move-object v4, v0

    .line 117
    :cond_c
    :goto_0
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->lastModified()J

    .line 118
    .line 119
    .line 120
    move-result-wide v12

    .line 121
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->lastModified()J

    .line 122
    .line 123
    .line 124
    move-result-wide v14

    .line 125
    const/4 v9, 0x1

    .line 126
    const-wide/16 v10, 0x0

    .line 127
    .line 128
    const-wide/16 v16, 0x0

    .line 129
    .line 130
    const/16 v18, 0x0

    .line 131
    .line 132
    move-object/from16 v19, v8

    .line 133
    .line 134
    move-object v8, v4

    .line 135
    move-object v4, v5

    .line 136
    move-object v5, v6

    .line 137
    move-object v6, v7

    .line 138
    move-object/from16 v7, v19

    .line 139
    .line 140
    invoke-direct/range {v1 .. v18}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 141
    .line 142
    .line 143
    return-object v1

    .line 144
    :catch_0
    move-exception v0

    .line 145
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    const/4 v0, 0x0

    .line 149
    return-object v0
.end method

.method private final getDrmStorage(Landroid/content/Context;)Ljava/io/File;
    .locals 7

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->drmDataStorageFolderName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v1, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->drmDataStorageFolderName:Ljava/lang/String;

    .line 28
    .line 29
    const-string p1, "Unable to create directory "

    .line 30
    .line 31
    invoke-static {p1, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const/4 v5, 0x4

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v2, -0x1

    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 40
    .line 41
    .line 42
    throw v1

    .line 43
    :cond_1
    :goto_0
    return-object v0
.end method

.method private final getMediaAssetCacheStorage(Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/lang/String;)Ljava/io/File;
    .locals 7

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getAssetCacheDirectory()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_2

    .line 12
    .line 13
    :try_start_0
    new-instance p1, Ljava/io/File;

    .line 14
    .line 15
    const-string v0, "HLS"

    .line 16
    .line 17
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "toLowerCase(...)"

    .line 24
    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p1, p0, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-nez p0, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/io/File;->mkdir()Z

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catch_0
    move-exception v0

    .line 42
    move-object p0, v0

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    :goto_0
    new-instance p0, Ljava/io/File;

    .line 45
    .line 46
    invoke-direct {p0, p1, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-nez p1, :cond_1

    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/io/File;->mkdir()Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    .line 57
    .line 58
    :cond_1
    return-object p0

    .line 59
    :goto_1
    new-instance v0, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 60
    .line 61
    new-instance p1, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    const-string v1, "getMediaAssetCacheStorage() assetId: "

    .line 64
    .line 65
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p2, ". "

    .line 72
    .line 73
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    const/4 v4, 0x4

    .line 84
    const/4 v5, 0x0

    .line 85
    const/4 v1, -0x1

    .line 86
    const/4 v3, 0x0

    .line 87
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 88
    .line 89
    .line 90
    throw v0

    .line 91
    :cond_2
    new-instance v1, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 92
    .line 93
    const-string p0, "getMediaAssetCacheStorage() unable to create asset directory to write key for assetId: "

    .line 94
    .line 95
    invoke-static {p0, p2}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    const/4 v5, 0x4

    .line 100
    const/4 v6, 0x0

    .line 101
    const/4 v2, -0x1

    .line 102
    const/4 v4, 0x0

    .line 103
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 104
    .line 105
    .line 106
    throw v1
.end method


# virtual methods
.method public clearAssetCertificateData()V
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "getApplicationContext(...)"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->getDrmStorage(Landroid/content/Context;)Ljava/io/File;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->assetCertificateDataFileName:Ljava/lang/String;

    .line 19
    .line 20
    invoke-direct {v0, v1, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public clearContentLicenseKeyData(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "assetId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/io/File;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 9
    .line 10
    invoke-direct {p0, v1, p1}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->getMediaAssetCacheStorage(Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/lang/String;)Ljava/io/File;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->contentLicenseKeyFileName:Ljava/lang/String;

    .line 15
    .line 16
    invoke-direct {v0, p1, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public clearRadioCertificateData()V
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "getApplicationContext(...)"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->getDrmStorage(Landroid/content/Context;)Ljava/io/File;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->radioCertificateDataFileName:Ljava/lang/String;

    .line 19
    .line 20
    invoke-direct {v0, v1, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public clearSharedLicenseKeyData()V
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "getApplicationContext(...)"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->getDrmStorage(Landroid/content/Context;)Ljava/io/File;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->sharedLicenseKeyDataFileName:Ljava/lang/String;

    .line 19
    .line 20
    invoke-direct {v0, v1, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public readAssetCertificateData()Lcom/apple/android/music/playback/drm/model/CertificateData;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "getApplicationContext(...)"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->getDrmStorage(Landroid/content/Context;)Ljava/io/File;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->assetCertificateDataFileName:Ljava/lang/String;

    .line 19
    .line 20
    invoke-direct {v0, v1, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x0

    .line 30
    return-object p0

    .line 31
    :cond_0
    :try_start_0
    new-instance p0, Lcom/apple/android/music/playback/drm/model/CertificateData;

    .line 32
    .line 33
    sget-object v1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 34
    .line 35
    invoke-static {v0, v1}, Lli/d;->j(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/drm/model/CertificateData;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    return-object p0

    .line 43
    :catch_0
    move-exception v0

    .line 44
    move-object p0, v0

    .line 45
    new-instance v0, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;

    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    const-string v1, "Error reading asset certificate from device. Message: "

    .line 52
    .line 53
    invoke-static {v1, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    const/4 v1, -0x1

    .line 58
    const/4 v3, 0x0

    .line 59
    const/4 v4, 0x4

    .line 60
    const/4 v5, 0x0

    .line 61
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 62
    .line 63
    .line 64
    throw v0
.end method

.method public readContentLicenseKeyData(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;
        }
    .end annotation

    .line 1
    const-string v1, ". Message: "

    .line 2
    .line 3
    const-string v0, "assetId"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/io/File;

    .line 11
    .line 12
    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 17
    .line 18
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->getMediaAssetCacheStorage(Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/lang/String;)Ljava/io/File;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :goto_0
    new-instance p2, Ljava/io/File;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->contentLicenseKeyFileName:Ljava/lang/String;

    .line 25
    .line 26
    invoke-direct {p2, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    :try_start_0
    sget-object p0, Lgk/c;->d:Lgk/c$a;

    .line 36
    .line 37
    sget-object v0, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 38
    .line 39
    invoke-static {p2, v0}, Lli/d;->j(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    sget-object v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->Companion:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;->serializer()Lbk/c;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p0, v0, p2}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    return-object p0

    .line 59
    :catch_0
    move-exception v0

    .line 60
    move-object p0, v0

    .line 61
    goto :goto_1

    .line 62
    :catch_1
    move-exception v0

    .line 63
    move-object p0, v0

    .line 64
    goto :goto_2

    .line 65
    :goto_1
    new-instance v2, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 66
    .line 67
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const-string p2, "Error reading content license key data with assetId: "

    .line 72
    .line 73
    invoke-static {p2, p1, v1, p0}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    const/4 v3, -0x1

    .line 78
    const/4 v5, 0x0

    .line 79
    const/4 v6, 0x4

    .line 80
    const/4 v7, 0x0

    .line 81
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 82
    .line 83
    .line 84
    throw v2

    .line 85
    :goto_2
    new-instance p2, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 86
    .line 87
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    const-string v2, "Error parsing content license key file with assetId: "

    .line 92
    .line 93
    invoke-static {v2, p1, v1, v0}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    const/4 v0, -0x1

    .line 98
    invoke-direct {p2, v0, p1, p0}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    throw p2

    .line 102
    :cond_1
    new-instance p2, Ljava/io/File;

    .line 103
    .line 104
    const-string v1, "persistentKey.nfo"

    .line 105
    .line 106
    invoke-direct {p2, v0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    const/4 v2, 0x0

    .line 114
    if-eqz v1, :cond_4

    .line 115
    .line 116
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->convertPersistentKeyDataToLicenseKeyData(Ljava/lang/String;Ljava/io/File;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    if-eqz v1, :cond_4

    .line 121
    .line 122
    if-eqz v0, :cond_2

    .line 123
    .line 124
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    :cond_2
    invoke-virtual {p0, v1, p1, v2}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->writeContentLicenseKeyData(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 133
    .line 134
    .line 135
    move-result p0

    .line 136
    if-eqz p0, :cond_3

    .line 137
    .line 138
    invoke-virtual {p2}, Ljava/io/File;->delete()Z

    .line 139
    .line 140
    .line 141
    :cond_3
    return-object v1

    .line 142
    :cond_4
    return-object v2
.end method

.method public readRadioCertificateData()Lcom/apple/android/music/playback/drm/model/CertificateData;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "getApplicationContext(...)"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->getDrmStorage(Landroid/content/Context;)Ljava/io/File;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->radioCertificateDataFileName:Ljava/lang/String;

    .line 19
    .line 20
    invoke-direct {v0, v1, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x0

    .line 30
    return-object p0

    .line 31
    :cond_0
    :try_start_0
    new-instance p0, Lcom/apple/android/music/playback/drm/model/CertificateData;

    .line 32
    .line 33
    sget-object v1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 34
    .line 35
    invoke-static {v0, v1}, Lli/d;->j(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/drm/model/CertificateData;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    return-object p0

    .line 43
    :catch_0
    move-exception v0

    .line 44
    move-object p0, v0

    .line 45
    new-instance v0, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;

    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    const-string v1, "Error reading radio certificate from device. Message: "

    .line 52
    .line 53
    invoke-static {v1, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    const/4 v1, -0x1

    .line 58
    const/4 v3, 0x0

    .line 59
    const/4 v4, 0x4

    .line 60
    const/4 v5, 0x0

    .line 61
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 62
    .line 63
    .line 64
    throw v0
.end method

.method public readSharedLicenseKeyData()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getApplicationContext(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->getDrmStorage(Landroid/content/Context;)Ljava/io/File;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Ljava/io/File;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->sharedLicenseKeyDataFileName:Ljava/lang/String;

    .line 19
    .line 20
    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    :try_start_0
    sget-object p0, Lgk/c;->d:Lgk/c$a;

    .line 30
    .line 31
    sget-object v0, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 32
    .line 33
    invoke-static {v1, v0}, Lli/d;->j(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    sget-object v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->Companion:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;->serializer()Lbk/c;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p0, v1, v0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    return-object p0

    .line 53
    :catch_0
    move-exception v0

    .line 54
    move-object p0, v0

    .line 55
    new-instance v0, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 56
    .line 57
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    const-string v1, "Error reading shared license key data. Message: "

    .line 62
    .line 63
    invoke-static {v1, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    const/4 v1, -0x1

    .line 68
    const/4 v3, 0x0

    .line 69
    const/4 v4, 0x4

    .line 70
    const/4 v5, 0x0

    .line 71
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 72
    .line 73
    .line 74
    throw v0

    .line 75
    :catch_1
    move-exception v0

    .line 76
    move-object p0, v0

    .line 77
    new-instance v0, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 78
    .line 79
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    const-string v2, "Error parsing shared license key data. Message: "

    .line 84
    .line 85
    invoke-static {v2, v1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    const/4 v2, -0x1

    .line 90
    invoke-direct {v0, v2, v1, p0}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    throw v0

    .line 94
    :cond_0
    new-instance v1, Ljava/io/File;

    .line 95
    .line 96
    const-string v2, "persistentKey.nfo"

    .line 97
    .line 98
    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_2

    .line 106
    .line 107
    const-string v0, "0"

    .line 108
    .line 109
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->convertPersistentKeyDataToLicenseKeyData(Ljava/lang/String;Ljava/io/File;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-eqz v0, :cond_2

    .line 114
    .line 115
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->writeSharedLicenseKeyData(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Ljava/io/File;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 120
    .line 121
    .line 122
    move-result p0

    .line 123
    if-eqz p0, :cond_1

    .line 124
    .line 125
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 126
    .line 127
    .line 128
    :cond_1
    return-object v0

    .line 129
    :cond_2
    const/4 p0, 0x0

    .line 130
    return-object p0
.end method

.method public writeAssetCertificateData(Lcom/apple/android/music/playback/drm/model/CertificateData;)Ljava/io/File;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;
        }
    .end annotation

    .line 1
    const-string v0, "certificateData"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/io/File;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 9
    .line 10
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "getApplicationContext(...)"

    .line 15
    .line 16
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->getDrmStorage(Landroid/content/Context;)Ljava/io/File;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->assetCertificateDataFileName:Ljava/lang/String;

    .line 24
    .line 25
    invoke-direct {v0, v1, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :try_start_0
    invoke-virtual {p1}, Lcom/apple/android/music/playback/drm/model/CertificateData;->getCertificate()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {v0, p0}, Lli/d;->l(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    return-object v0

    .line 36
    :catch_0
    move-exception v0

    .line 37
    move-object p0, v0

    .line 38
    new-instance v0, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const-string p1, "Error writing asset certificate to device. Message: "

    .line 45
    .line 46
    invoke-static {p1, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const/4 v1, -0x1

    .line 51
    const/4 v3, 0x0

    .line 52
    const/4 v4, 0x4

    .line 53
    const/4 v5, 0x0

    .line 54
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 55
    .line 56
    .line 57
    throw v0
.end method

.method public writeContentLicenseKeyData(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;
    .locals 9

    .line 1
    const-string v1, ". Message: "

    .line 2
    .line 3
    const-string v2, "Error writing content license key data to device with assetId: "

    .line 4
    .line 5
    const-string v0, "licenseKeyData"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "assetId"

    .line 11
    .line 12
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    if-eqz p3, :cond_0

    .line 16
    .line 17
    new-instance v0, Ljava/io/File;

    .line 18
    .line 19
    invoke-direct {v0, p3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p3, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 24
    .line 25
    invoke-direct {p0, p3, p2}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->getMediaAssetCacheStorage(Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/lang/String;)Ljava/io/File;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :goto_0
    new-instance p3, Ljava/io/File;

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->contentLicenseKeyFileName:Ljava/lang/String;

    .line 32
    .line 33
    invoke-direct {p3, v0, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    sget-object p0, Lgk/c;->d:Lgk/c$a;

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    sget-object v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->Companion:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;->serializer()Lbk/c;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p0, v0, p1}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-static {p3, p0}, Lli/d;->l(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    .line 53
    .line 54
    return-object p3

    .line 55
    :catch_0
    move-exception v0

    .line 56
    move-object p0, v0

    .line 57
    goto :goto_1

    .line 58
    :catch_1
    move-exception v0

    .line 59
    move-object p0, v0

    .line 60
    goto :goto_2

    .line 61
    :goto_1
    new-instance v3, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 62
    .line 63
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-static {v2, p2, v1, p0}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    const/4 v4, -0x1

    .line 72
    const/4 v6, 0x0

    .line 73
    const/4 v7, 0x4

    .line 74
    const/4 v8, 0x0

    .line 75
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 76
    .line 77
    .line 78
    throw v3

    .line 79
    :goto_2
    new-instance v3, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 80
    .line 81
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-static {v2, p2, v1, p0}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    const/4 v4, -0x1

    .line 90
    const/4 v6, 0x0

    .line 91
    const/4 v7, 0x4

    .line 92
    const/4 v8, 0x0

    .line 93
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 94
    .line 95
    .line 96
    throw v3
.end method

.method public writeRadioCertificateData(Lcom/apple/android/music/playback/drm/model/CertificateData;)Ljava/io/File;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;
        }
    .end annotation

    .line 1
    const-string v0, "certificateData"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/io/File;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 9
    .line 10
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "getApplicationContext(...)"

    .line 15
    .line 16
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->getDrmStorage(Landroid/content/Context;)Ljava/io/File;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->radioCertificateDataFileName:Ljava/lang/String;

    .line 24
    .line 25
    invoke-direct {v0, v1, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :try_start_0
    invoke-virtual {p1}, Lcom/apple/android/music/playback/drm/model/CertificateData;->getCertificate()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {v0, p0}, Lli/d;->l(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    return-object v0

    .line 36
    :catch_0
    move-exception v0

    .line 37
    move-object p0, v0

    .line 38
    new-instance v0, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const-string p1, "Error writing radio certificate to device. Message: "

    .line 45
    .line 46
    invoke-static {p1, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const/4 v1, -0x1

    .line 51
    const/4 v3, 0x0

    .line 52
    const/4 v4, 0x4

    .line 53
    const/4 v5, 0x0

    .line 54
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 55
    .line 56
    .line 57
    throw v0
.end method

.method public writeSharedLicenseKeyData(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Ljava/io/File;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;
        }
    .end annotation

    .line 1
    const-string v1, "Error writing shared license key data to device. Message: "

    .line 2
    .line 3
    const-string v0, "licenseKeyData"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljava/io/File;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 11
    .line 12
    invoke-interface {v2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-string v3, "getApplicationContext(...)"

    .line 17
    .line 18
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->getDrmStorage(Landroid/content/Context;)Ljava/io/File;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->sharedLicenseKeyDataFileName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-direct {v0, v2, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :try_start_0
    sget-object p0, Lgk/c;->d:Lgk/c$a;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    sget-object v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->Companion:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;

    .line 36
    .line 37
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;->serializer()Lbk/c;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {p0, v2, p1}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {v0, p0}, Lli/d;->l(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    return-object v0

    .line 49
    :catch_0
    move-exception v0

    .line 50
    move-object p0, v0

    .line 51
    goto :goto_0

    .line 52
    :catch_1
    move-exception v0

    .line 53
    move-object p0, v0

    .line 54
    goto :goto_1

    .line 55
    :goto_0
    new-instance v2, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 56
    .line 57
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-static {v1, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    const/4 v3, -0x1

    .line 66
    const/4 v5, 0x0

    .line 67
    const/4 v6, 0x4

    .line 68
    const/4 v7, 0x0

    .line 69
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 70
    .line 71
    .line 72
    throw v2

    .line 73
    :goto_1
    new-instance v2, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 74
    .line 75
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-static {v1, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    const/4 v3, -0x1

    .line 84
    const/4 v5, 0x0

    .line 85
    const/4 v6, 0x4

    .line 86
    const/4 v7, 0x0

    .line 87
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 88
    .line 89
    .line 90
    throw v2
.end method
