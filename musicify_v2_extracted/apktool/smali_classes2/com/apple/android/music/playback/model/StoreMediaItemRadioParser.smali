.class public final Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final RELEASE_DATE_FORMAT:Ljava/text/DateFormat;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v1, "MMM dd, yyyy"

    .line 4
    .line 5
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->RELEASE_DATE_FORMAT:Ljava/text/DateFormat;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static deserializeFromDictionary(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)Lcom/apple/android/music/playback/model/StoreMediaItem;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/StoreMediaItem;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseAdamId(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseAlbumId(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseExplicit(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "metadata"

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    new-instance v2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-direct {v2, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v2, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseMetadata(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseMetadata(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 43
    .line 44
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {p0}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    iput-object p0, v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetsRootDir:Ljava/lang/String;

    .line 57
    .line 58
    return-object v0
.end method

.method private static parseAdamId(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v0, "adam-id"

    .line 7
    .line 8
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseLong(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const-string v0, "id"

    .line 15
    .line 16
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseLong(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :cond_1
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    iput-object p0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 27
    .line 28
    :cond_2
    :goto_0
    return-void
.end method

.method private static parseAlbumId(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v0, "album-id"

    .line 7
    .line 8
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseLong(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    iput-object p0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 19
    .line 20
    :cond_1
    :goto_0
    return-void
.end method

.method private static parseArtistId(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 1

    .line 1
    const-string v0, "artistId"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseLong(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iput-object p0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistId:Ljava/lang/String;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method private static parseArtwork(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)Ljava/lang/String;
    .locals 10

    .line 1
    const-string v0, "artwork"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_4

    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-direct {v1, v3}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFGetTypeID(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)J

    .line 20
    .line 21
    .line 22
    move-result-wide v3

    .line 23
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFArrayGetTypeID()J

    .line 24
    .line 25
    .line 26
    move-result-wide v5

    .line 27
    cmp-long v3, v3, v5

    .line 28
    .line 29
    const-string v4, "url"

    .line 30
    .line 31
    if-nez v3, :cond_2

    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-direct {v3, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->size()J

    .line 43
    .line 44
    .line 45
    move-result-wide v5

    .line 46
    long-to-int p0, v5

    .line 47
    const/4 v0, 0x0

    .line 48
    :goto_0
    if-ge v0, p0, :cond_1

    .line 49
    .line 50
    new-instance v5, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    .line 51
    .line 52
    invoke-virtual {v3, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->get(I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    invoke-direct {v5, v6}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 57
    .line 58
    .line 59
    const-string v6, "width"

    .line 60
    .line 61
    invoke-static {v5, v6}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseLong(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/Long;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    if-eqz v6, :cond_0

    .line 66
    .line 67
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 68
    .line 69
    .line 70
    move-result-wide v6

    .line 71
    const-wide/16 v8, 0x0

    .line 72
    .line 73
    cmp-long v6, v6, v8

    .line 74
    .line 75
    if-lez v6, :cond_0

    .line 76
    .line 77
    invoke-static {v5, v4}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    :cond_0
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 82
    .line 83
    .line 84
    add-int/lit8 v0, v0, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_2
    invoke-static {v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFGetTypeID(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)J

    .line 92
    .line 93
    .line 94
    move-result-wide v5

    .line 95
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDictionaryGetTypeID()J

    .line 96
    .line 97
    .line 98
    move-result-wide v7

    .line 99
    cmp-long v3, v5, v7

    .line 100
    .line 101
    if-nez v3, :cond_3

    .line 102
    .line 103
    new-instance v2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    .line 104
    .line 105
    invoke-virtual {p0, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-direct {v2, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 110
    .line 111
    .line 112
    invoke-static {v2, v4}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 117
    .line 118
    .line 119
    move-object v2, p0

    .line 120
    :cond_3
    :goto_1
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 121
    .line 122
    .line 123
    :cond_4
    return-object v2
.end method

.method private static parseAsset(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;JI)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 10

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v6

    .line 7
    new-instance v1, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 8
    .line 9
    const/4 v7, 0x3

    .line 10
    sget-object v9, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 11
    .line 12
    move-wide v4, p1

    .line 13
    move-wide v2, p1

    .line 14
    move v8, p3

    .line 15
    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 16
    .line 17
    .line 18
    const-string p1, "URL"

    .line 19
    .line 20
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string p1, "downloadKey"

    .line 28
    .line 29
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadKey(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string p1, "sinfs"

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-eqz p2, :cond_2

    .line 43
    .line 44
    new-instance p2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;

    .line 45
    .line 46
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-direct {p2, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->size()J

    .line 54
    .line 55
    .line 56
    move-result-wide p0

    .line 57
    long-to-int p0, p0

    .line 58
    const/4 p1, 0x0

    .line 59
    :goto_0
    if-ge p1, p0, :cond_1

    .line 60
    .line 61
    new-instance p3, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    .line 62
    .line 63
    invoke-virtual {p2, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->get(I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-direct {p3, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 68
    .line 69
    .line 70
    const-string v0, "id"

    .line 71
    .line 72
    invoke-static {p3, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseLong(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/Long;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    const-string v2, "dpInfo"

    .line 77
    .line 78
    invoke-static {p3, v2}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseData(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)[B

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    const-string v3, "sinf1"

    .line 83
    .line 84
    invoke-static {p3, v3}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseData(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)[B

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    const-string v4, "sinf2"

    .line 89
    .line 90
    invoke-static {p3, v4}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseData(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)[B

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    if-eqz v0, :cond_0

    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/Long;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    invoke-virtual {v1, v5, v2}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->addDpInfo(I[B)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/Long;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    invoke-virtual {v1, v0, v3, v4}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->addSinf(I[B[B)V

    .line 108
    .line 109
    .line 110
    :cond_0
    invoke-virtual {p3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 111
    .line 112
    .line 113
    add-int/lit8 p1, p1, 0x1

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_1
    invoke-virtual {p2}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 117
    .line 118
    .line 119
    :cond_2
    return-object v1
.end method

.method public static parseAssetInfo(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/util/Map;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "asset-info"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_3

    .line 8
    .line 9
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-direct {v1, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseDrmType(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-nez p0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 25
    .line 26
    .line 27
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    new-instance v0, LF/a;

    .line 31
    .line 32
    invoke-direct {v0}, LF/a;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v2, "assets"

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    new-instance v3, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-direct {v3, v2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->size()J

    .line 53
    .line 54
    .line 55
    move-result-wide v4

    .line 56
    long-to-int v2, v4

    .line 57
    const/4 v4, 0x0

    .line 58
    :goto_0
    if-ge v4, v2, :cond_1

    .line 59
    .line 60
    new-instance v5, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    .line 61
    .line 62
    invoke-virtual {v3, v4}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->get(I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    invoke-direct {v5, v6}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 67
    .line 68
    .line 69
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 70
    .line 71
    .line 72
    move-result-wide v6

    .line 73
    invoke-static {v5, v6, v7, p0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseAsset(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;JI)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v6}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFlavor()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-virtual {v0, v5, v6}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    add-int/lit8 v4, v4, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 91
    .line 92
    .line 93
    :cond_2
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 94
    .line 95
    .line 96
    return-object v0

    .line 97
    :cond_3
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 98
    .line 99
    return-object p0
.end method

.method private static parseBoolean(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method

.method private static parseData(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)[B
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;->asJavaType()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, [B

    .line 21
    .line 22
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 23
    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    new-array p0, p0, [B

    .line 28
    .line 29
    return-object p0
.end method

.method private static parseDrmType(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)I
    .locals 1

    .line 1
    const-string v0, "drm-type"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "dpinfo"

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x4

    .line 16
    return p0

    .line 17
    :cond_0
    const-string v0, "subscription"

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    const/4 p0, 0x3

    .line 26
    return p0

    .line 27
    :cond_1
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method private static parseDuration(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 6

    .line 1
    const-string v0, "assets"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-direct {v1, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->size()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    long-to-int p0, v2

    .line 23
    if-lez p0, :cond_1

    .line 24
    .line 25
    new-instance p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-virtual {v1, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->get(I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-direct {p0, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 33
    .line 34
    .line 35
    const-string v0, "duration"

    .line 36
    .line 37
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseLong(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 44
    .line 45
    .line 46
    move-result-wide v2

    .line 47
    const-wide/16 v4, 0x3e8

    .line 48
    .line 49
    mul-long/2addr v2, v4

    .line 50
    iput-wide v2, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 51
    .line 52
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 53
    .line 54
    .line 55
    :cond_1
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void
.end method

.method private static parseExplicit(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 1

    .line 1
    const-string v0, "is-explicit"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseBoolean(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/16 p0, 0x1f4

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 p0, 0x64

    .line 19
    .line 20
    :goto_0
    iput p0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->explicitContentRating:I

    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method private static parseKind(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)I
    .locals 1

    .line 1
    const-string v0, "kind"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "Song"

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method private static parseLong(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/Long;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;->longValue()J

    .line 17
    .line 18
    .line 19
    move-result-wide p0

    .line 20
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 21
    .line 22
    .line 23
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method

.method private static parseLyricsFlag(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 1

    .line 1
    const-string v0, "hasLyrics"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseBoolean(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    iput-boolean p0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->lyricsAvailable:Z

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method private static parseMetadata(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 3

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseAdamId(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseAlbumId(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseKind(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 12
    .line 13
    const-string v0, "name"

    .line 14
    .line 15
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->title:Ljava/lang/String;

    .line 20
    .line 21
    const-string v0, "collectionName"

    .line 22
    .line 23
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTitle:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseArtistId(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 30
    .line 31
    .line 32
    const-string v0, "artistName"

    .line 33
    .line 34
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistName:Ljava/lang/String;

    .line 39
    .line 40
    const-string v0, "url"

    .line 41
    .line 42
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->url:Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseArtwork(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseReleaseDate(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)Ljava/util/Date;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->releaseDate:Ljava/util/Date;

    .line 59
    .line 60
    const-string v0, "isVocalAttenuationAllowed"

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    const/4 v2, 0x0

    .line 67
    if-eqz v1, :cond_0

    .line 68
    .line 69
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseBoolean(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/Boolean;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v1, v0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    iput-boolean v0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->isVocalAttenuationAllowed:Z

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_0
    iput-boolean v2, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->isVocalAttenuationAllowed:Z

    .line 83
    .line 84
    :goto_0
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseOffers(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 85
    .line 86
    .line 87
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseLyricsFlag(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 88
    .line 89
    .line 90
    iput v2, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkBgColor:I

    .line 91
    .line 92
    return-void
.end method

.method private static parseOffers(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 5

    .line 1
    const-string v0, "offers"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-direct {v1, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->size()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    long-to-int p0, v2

    .line 23
    const/4 v0, 0x0

    .line 24
    :goto_0
    if-ge v0, p0, :cond_1

    .line 25
    .line 26
    new-instance v2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->get(I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-direct {v2, v3}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 33
    .line 34
    .line 35
    const-string v3, "type"

    .line 36
    .line 37
    invoke-static {v2, v3}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    const-string v4, "subscription"

    .line 42
    .line 43
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_0

    .line 48
    .line 49
    const/4 p0, 0x1

    .line 50
    iput-boolean p0, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->available:Z

    .line 51
    .line 52
    invoke-static {v2, p1}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseDuration(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/music/playback/model/StoreMediaItem;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_0
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 60
    .line 61
    .line 62
    add-int/lit8 v0, v0, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    :goto_1
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 66
    .line 67
    .line 68
    :cond_2
    return-void
.end method

.method private static parseReleaseDate(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)Ljava/util/Date;
    .locals 2

    .line 1
    const-string v0, "releaseDate"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->parseString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    :try_start_0
    sget-object v1, Lcom/apple/android/music/playback/model/StoreMediaItemRadioParser;->RELEASE_DATE_FORMAT:Ljava/text/DateFormat;

    .line 18
    .line 19
    invoke-virtual {v1, p0}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 20
    .line 21
    .line 22
    move-result-object p0
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    return-object p0

    .line 24
    :catch_0
    :cond_1
    :goto_0
    return-object v0
.end method

.method private static parseString(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->containsKey(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->get(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 21
    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return-object p0
.end method
