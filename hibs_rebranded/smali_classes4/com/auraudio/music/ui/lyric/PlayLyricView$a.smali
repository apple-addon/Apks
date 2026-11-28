.class public Lcom/auraudio/music/ui/lyric/PlayLyricView$a;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/lyric/PlayLyricView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/lyric/PlayLyricView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/lyric/PlayLyricView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView$a;->a:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView$a;->a:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->c(Lcom/auraudio/music/ui/lyric/PlayLyricView;)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView$a;->a:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->d(Lcom/auraudio/music/ui/lyric/PlayLyricView;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget p1, p1, Landroid/os/Message;->what:I

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView$a;->a:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->e(Lcom/auraudio/music/ui/lyric/PlayLyricView;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-ne p1, v0, :cond_1

    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView$a;->a:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->f(Lcom/auraudio/music/ui/lyric/PlayLyricView;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    :goto_0
    return-void
.end method
