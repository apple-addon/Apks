.class public Lcom/auraudio/music/ui/lyric/b$l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/lyric/PlayLyricView$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/lyric/b;->a0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/lyric/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/lyric/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b$l;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/b$l;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 18
    .line 19
    invoke-static {v2}, Lcom/auraudio/music/ui/lyric/b;->u(Lcom/auraudio/music/ui/lyric/b;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/b$l;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 26
    .line 27
    invoke-static {v2}, Lcom/auraudio/music/ui/lyric/b;->s(Lcom/auraudio/music/ui/lyric/b;)Lcom/auraudio/music/ui/lyric/b$n;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/b$l;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 34
    .line 35
    invoke-static {v2}, Lcom/auraudio/music/ui/lyric/b;->s(Lcom/auraudio/music/ui/lyric/b;)Lcom/auraudio/music/ui/lyric/b$n;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v2}, Lcom/auraudio/music/ui/lyric/b$n;->b()V

    .line 40
    .line 41
    .line 42
    :cond_0
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Ljava/lang/Integer;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    add-int/2addr v1, p1

    .line 55
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/b$l;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 56
    .line 57
    iget-object v2, v2, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 58
    .line 59
    invoke-virtual {v2}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    add-int/lit8 p1, p1, 0x32

    .line 64
    .line 65
    iput p1, v2, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C:I

    .line 66
    .line 67
    int-to-long v2, v1

    .line 68
    invoke-interface {v0, v2, v3}, Lcom/auraudio/music/smartplayer/player/IPlayer;->seek(J)Z

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b$l;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 72
    .line 73
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/b;->s(Lcom/auraudio/music/ui/lyric/b;)Lcom/auraudio/music/ui/lyric/b$n;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-interface {p1, v1}, Lcom/auraudio/music/ui/lyric/b$n;->a(I)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 82
    .line 83
    const-string v0, "tag -n 12-6 Cannot roll automatically...."

    .line 84
    .line 85
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    :cond_2
    :goto_0
    return-void
.end method
