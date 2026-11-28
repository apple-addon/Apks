.class public final synthetic Lcom/auraudio/music/smartplayer/meta/playlist/v3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$OnErrorListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/a;->a:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    return-void
.end method


# virtual methods
.method public final onError(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;IILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/a;->a:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    move-object v1, p1

    move v2, p2

    move v3, p3

    move-object v4, p4

    move v5, p5

    move-object v6, p6

    invoke-static/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->b(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;IILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method
