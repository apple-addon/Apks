.class public final Lcom/apple/android/music/playback/player/ExoPlayerHlsParser$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/ExoPlayerHlsParser;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J&\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\u00082\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u000c\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/ExoPlayerHlsParser$Companion;",
        "",
        "<init>",
        "()V",
        "getVariantsFromHlsMasterPlaylist",
        "",
        "Landroid/net/Uri;",
        "Lcom/apple/android/music/playback/player/HlsFormat;",
        "Lcom/apple/android/music/playback/player/HlsMasterPlaylistVariant;",
        "uri",
        "masterPlaylist",
        "",
        "getPlaylistFromHlsPlaylist",
        "Lcom/apple/android/music/playback/player/HlsPlaylistData;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoPlayerHlsParser$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getPlaylistFromHlsPlaylist(Landroid/net/Uri;Ljava/lang/String;)Lcom/apple/android/music/playback/player/HlsPlaylistData;
    .locals 11

    .line 1
    const-string p0, "uri"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "masterPlaylist"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;-><init>(Z)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 18
    .line 19
    sget-object v2, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 20
    .line 21
    invoke-virtual {p2, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const-string v2, "getBytes(...)"

    .line 26
    .line 27
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v1, p2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1, v1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parse(Landroid/net/Uri;Ljava/io/InputStream;)Lcom/google/android/exoplayer2/source/hls/playlist/HlsPlaylist;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    instance-of p2, p0, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist;

    .line 38
    .line 39
    if-eqz p2, :cond_6

    .line 40
    .line 41
    check-cast p0, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist;

    .line 42
    .line 43
    iget-object p0, p0, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist;->segments:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    if-lez p2, :cond_6

    .line 50
    .line 51
    invoke-static {v0, p0}, LJ3/x;->b(ILjava/util/List;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    check-cast p2, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;

    .line 56
    .line 57
    iget-object v1, p2, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;->url:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object v0, p2, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;->url:Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {p1, v0}, Lcom/google/android/exoplayer2/util/UriUtil;->resolveToUri(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    const-string p1, "toString(...)"

    .line 74
    .line 75
    invoke-static {v2, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iget-wide v3, p2, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;->byterangeLength:J

    .line 79
    .line 80
    iget-wide v5, p2, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;->byterangeOffset:J

    .line 81
    .line 82
    add-long/2addr v3, v5

    .line 83
    iget-object p1, p2, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;->fullSegmentEncryptionKeyUri:Ljava/lang/String;

    .line 84
    .line 85
    const-string v0, ""

    .line 86
    .line 87
    if-nez p1, :cond_0

    .line 88
    .line 89
    move-object v5, v0

    .line 90
    goto :goto_0

    .line 91
    :cond_0
    move-object v5, p1

    .line 92
    :goto_0
    iget-object p1, p2, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;->encryptionKeyFormat:Ljava/lang/String;

    .line 93
    .line 94
    if-nez p1, :cond_1

    .line 95
    .line 96
    move-object v6, v0

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    move-object v6, p1

    .line 99
    :goto_1
    iget-object p1, p2, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;->encryptionKeyFormatVersion:Ljava/lang/String;

    .line 100
    .line 101
    if-nez p1, :cond_2

    .line 102
    .line 103
    move-object v7, v0

    .line 104
    goto :goto_2

    .line 105
    :cond_2
    move-object v7, p1

    .line 106
    :goto_2
    const/4 p1, 0x0

    .line 107
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    check-cast p0, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;

    .line 112
    .line 113
    iget-object p1, p0, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;->fullSegmentEncryptionKeyUri:Ljava/lang/String;

    .line 114
    .line 115
    if-nez p1, :cond_3

    .line 116
    .line 117
    move-object v8, v0

    .line 118
    goto :goto_3

    .line 119
    :cond_3
    move-object v8, p1

    .line 120
    :goto_3
    iget-object p1, p0, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;->encryptionKeyFormat:Ljava/lang/String;

    .line 121
    .line 122
    if-nez p1, :cond_4

    .line 123
    .line 124
    move-object v9, v0

    .line 125
    goto :goto_4

    .line 126
    :cond_4
    move-object v9, p1

    .line 127
    :goto_4
    iget-object p0, p0, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMediaPlaylist$Segment;->encryptionKeyFormatVersion:Ljava/lang/String;

    .line 128
    .line 129
    if-nez p0, :cond_5

    .line 130
    .line 131
    move-object v10, v0

    .line 132
    goto :goto_5

    .line 133
    :cond_5
    move-object v10, p0

    .line 134
    :goto_5
    new-instance v0, Lcom/apple/android/music/playback/player/HlsPlaylistData;

    .line 135
    .line 136
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    invoke-direct/range {v0 .. v10}, Lcom/apple/android/music/playback/player/HlsPlaylistData;-><init>(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    return-object v0

    .line 143
    :cond_6
    const/4 p0, 0x0

    .line 144
    return-object p0
.end method

.method public final getVariantsFromHlsMasterPlaylist(Landroid/net/Uri;Ljava/lang/String;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Landroid/net/Uri;",
            "Lcom/apple/android/music/playback/player/HlsFormat;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "uri"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "masterPlaylist"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;-><init>(Z)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 23
    .line 24
    sget-object v2, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 25
    .line 26
    invoke-virtual {p2, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const-string v2, "getBytes(...)"

    .line 31
    .line 32
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-direct {v1, p2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;->parse(Landroid/net/Uri;Ljava/io/InputStream;)Lcom/google/android/exoplayer2/source/hls/playlist/HlsPlaylist;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    instance-of p2, p1, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;

    .line 43
    .line 44
    if-eqz p2, :cond_2

    .line 45
    .line 46
    check-cast p1, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;

    .line 47
    .line 48
    iget-object p1, p1, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;->variants:Ljava/util/List;

    .line 49
    .line 50
    const-string p2, "variants"

    .line 51
    .line 52
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    check-cast p1, Ljava/lang/Iterable;

    .line 56
    .line 57
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    if-eqz p2, :cond_2

    .line 66
    .line 67
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    check-cast p2, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;

    .line 72
    .line 73
    iget-object v0, p2, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->url:Landroid/net/Uri;

    .line 74
    .line 75
    new-instance v1, Lcom/apple/android/music/playback/player/HlsFormat;

    .line 76
    .line 77
    iget-object v2, p2, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->audioGroupId:Ljava/lang/String;

    .line 78
    .line 79
    const-string v3, ""

    .line 80
    .line 81
    if-nez v2, :cond_0

    .line 82
    .line 83
    move-object v2, v3

    .line 84
    :cond_0
    iget-object p2, p2, Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist$Variant;->format:Lcom/google/android/exoplayer2/Format;

    .line 85
    .line 86
    iget-object v4, p2, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 87
    .line 88
    if-nez v4, :cond_1

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_1
    move-object v3, v4

    .line 92
    :goto_1
    iget v4, p2, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 93
    .line 94
    iget p2, p2, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 95
    .line 96
    invoke-direct {v1, v2, v3, v4, p2}, Lcom/apple/android/music/playback/player/HlsFormat;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    .line 97
    .line 98
    .line 99
    invoke-interface {p0, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_2
    return-object p0
.end method
