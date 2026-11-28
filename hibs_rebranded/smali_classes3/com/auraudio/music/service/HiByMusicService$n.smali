.class public Lcom/auraudio/music/service/HiByMusicService$n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/service/HiByMusicService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "n"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/service/HiByMusicService;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/service/HiByMusicService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$n;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public Dragchange()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService$n;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/service/HiByMusicService;->F(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public playMusicwillChange()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService$n;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/service/HiByMusicService;->n(Lcom/auraudio/music/service/HiByMusicService;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public playStateChange(Z)V
    .locals 1

    .line 1
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LJ4/p;->a0(Z)V

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$n;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->z(Lcom/auraudio/music/service/HiByMusicService;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$n;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-static {p1, v0}, Lcom/auraudio/music/service/HiByMusicService;->n(Lcom/auraudio/music/service/HiByMusicService;Z)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
