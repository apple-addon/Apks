.class public Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/upstream/DataSource;


# static fields
.field private static final FORMAT_KEY:Ljava/lang/String; = "fmt:"

.field private static final FORMAT_VERSION_KEY:Ljava/lang/String; = "fmtVer:"

.field private static final TAG:Ljava/lang/String; = "PlayerFootHillPDataSource"


# instance fields
.field private final adamId:Ljava/lang/String;

.field private final downloadDir:Ljava/lang/String;

.field private final drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

.field private final keyCertUri:Landroid/net/Uri;

.field private keyContext:[B

.field private keyFormat:Ljava/lang/String;

.field private keyFormatVersion:Ljava/lang/String;

.field private final keyServerProtocolType:Ljava/lang/String;

.field private final keyServerUri:Landroid/net/Uri;

.field private licenseExpiryTimeInMillis:J

.field private persistentKey:Z

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private readOffset:I

.field private final storeId:Ljava/lang/String;

.field private uri:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 8
    .line 9
    iput-object p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->storeId:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->adamId:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->keyServerUri:Landroid/net/Uri;

    .line 14
    .line 15
    iput-object p5, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->keyCertUri:Landroid/net/Uri;

    .line 16
    .line 17
    iput-object p6, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->keyServerProtocolType:Ljava/lang/String;

    .line 18
    .line 19
    iput-object p7, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->downloadDir:Ljava/lang/String;

    .line 20
    .line 21
    const-wide/16 p1, -0x1

    .line 22
    .line 23
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->licenseExpiryTimeInMillis:J

    .line 24
    .line 25
    iput-object p8, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public addTransferListener(Lcom/google/android/exoplayer2/upstream/TransferListener;)V
    .locals 0

    .line 1
    return-void
.end method

.method public close()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public getResponseHeaders()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUri()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->uri:Landroid/net/Uri;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->uri:Landroid/net/Uri;

    .line 7
    .line 8
    return-object p0
.end method

.method public isReadingFromNetwork()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public licenseExpiryTimeInMillis()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->licenseExpiryTimeInMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public open(Lcom/google/android/exoplayer2/upstream/DataSpec;)J
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 6
    .line 7
    iput-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->uri:Landroid/net/Uri;

    .line 8
    .line 9
    const-string v1, "fmtVer:"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 16
    .line 17
    const/4 v2, 0x4

    .line 18
    invoke-virtual {v1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iput-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->keyFormat:Ljava/lang/String;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x7

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->keyFormatVersion:Ljava/lang/String;

    .line 33
    .line 34
    iget-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->uri:Landroid/net/Uri;

    .line 35
    .line 36
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->keyContext:[B

    .line 41
    .line 42
    const-wide/16 p0, 0x0

    .line 43
    .line 44
    return-wide p0

    .line 45
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 46
    .line 47
    const-string p1, "the dataSpec key is null"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0
.end method

.method public read([BII)I
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->storeId:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->adamId:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "read() storeId: %s, adamId: %s, offset: %d, readLength: %d"

    .line 18
    .line 19
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->uri:Landroid/net/Uri;

    .line 23
    .line 24
    if-eqz v0, :cond_6

    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->keyContext:[B

    .line 27
    .line 28
    if-nez v0, :cond_4

    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->adamId:Ljava/lang/String;

    .line 31
    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->storeId:Ljava/lang/String;

    .line 35
    .line 36
    :cond_0
    move-object v2, v0

    .line 37
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 38
    .line 39
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->keyServerUri:Landroid/net/Uri;

    .line 40
    .line 41
    const-string v3, ""

    .line 42
    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    move-object v0, v3

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :goto_0
    iget-object v4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->uri:Landroid/net/Uri;

    .line 52
    .line 53
    if-nez v4, :cond_2

    .line 54
    .line 55
    move-object v4, v3

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    :goto_1
    iget-object v5, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->keyServerProtocolType:Ljava/lang/String;

    .line 62
    .line 63
    iget-object v6, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->keyFormatVersion:Ljava/lang/String;

    .line 64
    .line 65
    iget-object v7, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->keyCertUri:Landroid/net/Uri;

    .line 66
    .line 67
    if-nez v7, :cond_3

    .line 68
    .line 69
    :goto_2
    move-object v7, v3

    .line 70
    goto :goto_3

    .line 71
    :cond_3
    invoke-virtual {v7}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    goto :goto_2

    .line 76
    :goto_3
    iget-object v8, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->downloadDir:Ljava/lang/String;

    .line 77
    .line 78
    move-object v3, v0

    .line 79
    invoke-interface/range {v1 .. v8}, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;->provisionKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v1}, Ljava/lang/String;->getBytes()[B

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    iput-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->keyContext:[B

    .line 92
    .line 93
    const/4 v1, 0x0

    .line 94
    iput v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->readOffset:I

    .line 95
    .line 96
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getExpiryTimeInMillis()J

    .line 97
    .line 98
    .line 99
    move-result-wide v0

    .line 100
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->licenseExpiryTimeInMillis:J

    .line 101
    .line 102
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->keyContext:[B

    .line 103
    .line 104
    array-length v1, v0

    .line 105
    add-int/lit8 v1, v1, -0x1

    .line 106
    .line 107
    iget v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->readOffset:I

    .line 108
    .line 109
    if-le v1, v2, :cond_5

    .line 110
    .line 111
    array-length v0, v0

    .line 112
    sub-int/2addr v0, v2

    .line 113
    invoke-static {v0, p3}, Ljava/lang/Math;->min(II)I

    .line 114
    .line 115
    .line 116
    move-result p3

    .line 117
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->keyContext:[B

    .line 118
    .line 119
    iget v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->readOffset:I

    .line 120
    .line 121
    invoke-static {v0, v1, p1, p2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 122
    .line 123
    .line 124
    iget p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->readOffset:I

    .line 125
    .line 126
    add-int/2addr p1, p3

    .line 127
    iput p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->readOffset:I

    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_5
    const/4 p3, -0x1

    .line 131
    :goto_4
    return p3

    .line 132
    :cond_6
    new-instance p0, Ljava/io/IOException;

    .line 133
    .line 134
    const-string p1, "the dataSpec uri is null"

    .line 135
    .line 136
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw p0
.end method

.method public setPersistentEncryption(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;->persistentKey:Z

    .line 2
    .line 3
    return-void
.end method
