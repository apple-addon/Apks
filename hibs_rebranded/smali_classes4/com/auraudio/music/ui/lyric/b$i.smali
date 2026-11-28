.class public Lcom/auraudio/music/ui/lyric/b$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/lyric/b;->C0(Ljava/lang/String;)V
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
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b$i;->a:Lcom/auraudio/music/ui/lyric/b;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b$i;->a:Lcom/auraudio/music/ui/lyric/b;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b$i;->a:Lcom/auraudio/music/ui/lyric/b;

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
    invoke-virtual {v0}, Landroid/view/View;->forceLayout()V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b$i;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 36
    .line 37
    iget-object v0, v0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b$i;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 47
    .line 48
    iget-object v0, v0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 55
    .line 56
    .line 57
    return-void
.end method
