.class public Lcom/apple/android/music/playback/player/mediasource/PlsPlaylistParser;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/upstream/ParsingLoadable$Parser;


# static fields
.field private static final TAG:Ljava/lang/String; = "PlsPlaylistParser"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public parse(Landroid/net/Uri;Ljava/io/InputStream;)Ljava/lang/Object;
    .locals 6

    .line 1
    const-string p0, "playlist"

    .line 2
    .line 3
    new-instance p1, Lcom/apple/android/music/playback/player/mediasource/PlsPlaylist;

    .line 4
    .line 5
    invoke-direct {p1}, Lcom/apple/android/music/playback/player/mediasource/PlsPlaylist;-><init>()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/IniParser;

    .line 9
    .line 10
    invoke-direct {v0, p2}, Lcom/apple/android/music/playback/player/mediasource/IniParser;-><init>(Ljava/io/InputStream;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/player/mediasource/IniParser;->getSectionKeys(Ljava/lang/String;)[Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    array-length v1, p2

    .line 18
    const/4 v2, 0x0

    .line 19
    :goto_0
    if-ge v2, v1, :cond_1

    .line 20
    .line 21
    aget-object v3, p2, v2

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v4}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    const-string v5, "file"

    .line 32
    .line 33
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_0

    .line 38
    .line 39
    invoke-virtual {v0, p0, v3}, Lcom/apple/android/music/playback/player/mediasource/IniParser;->getSectionKeyValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {p1, v3}, Lcom/apple/android/music/playback/player/mediasource/PlsPlaylist;->addStreamUrl(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catch_0
    :cond_1
    return-object p1
.end method
