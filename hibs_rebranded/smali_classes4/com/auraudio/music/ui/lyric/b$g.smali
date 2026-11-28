.class public Lcom/auraudio/music/ui/lyric/b$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/lyric/b;->D0(Ljava/lang/String;Ljava/lang/String;)V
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
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b$g;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b$g;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPosition()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setPositionRefreshNow(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b$g;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 25
    .line 26
    iget-object v0, v0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 33
    .line 34
    .line 35
    return-void
.end method
