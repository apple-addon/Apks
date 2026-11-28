.class public final Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParserFactory;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/source/hls/playlist/HlsPlaylistParserFactory;


# instance fields
.field private persistentEncryptionKey:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParserFactory;->persistentEncryptionKey:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public createPlaylistParser()Lcom/google/android/exoplayer2/upstream/ParsingLoadable$Parser;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/exoplayer2/upstream/ParsingLoadable$Parser<",
            "Lcom/google/android/exoplayer2/source/hls/playlist/HlsPlaylist;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;

    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParserFactory;->persistentEncryptionKey:Z

    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;-><init>(Z)V

    return-object v0
.end method

.method public createPlaylistParser(Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;)Lcom/google/android/exoplayer2/upstream/ParsingLoadable$Parser;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;",
            ")",
            "Lcom/google/android/exoplayer2/upstream/ParsingLoadable$Parser<",
            "Lcom/google/android/exoplayer2/source/hls/playlist/HlsPlaylist;",
            ">;"
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;

    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParserFactory;->persistentEncryptionKey:Z

    invoke-direct {v0, p1, p0}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParser;-><init>(Lcom/google/android/exoplayer2/source/hls/playlist/HlsMasterPlaylist;Z)V

    return-object v0
.end method
