.class public Lcom/auraudio/music/ui/lyric/b$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/lyric/PlayLyricView$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/lyric/b;->c0(Landroid/view/ViewGroup;Ljava/lang/String;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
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
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b$f;->a:Lcom/auraudio/music/ui/lyric/b;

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
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/b$f;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 14
    .line 15
    invoke-static {v2}, Lcom/auraudio/music/ui/lyric/b;->s(Lcom/auraudio/music/ui/lyric/b;)Lcom/auraudio/music/ui/lyric/b$n;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/b$f;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 22
    .line 23
    invoke-static {v2}, Lcom/auraudio/music/ui/lyric/b;->s(Lcom/auraudio/music/ui/lyric/b;)Lcom/auraudio/music/ui/lyric/b$n;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-interface {v2}, Lcom/auraudio/music/ui/lyric/b$n;->b()V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget v1, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 31
    .line 32
    add-int/2addr v1, p1

    .line 33
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/b$f;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 34
    .line 35
    iget-object v2, v2, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 36
    .line 37
    invoke-virtual {v2}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    add-int/lit8 p1, p1, 0x32

    .line 42
    .line 43
    iput p1, v2, Lcom/auraudio/music/ui/lyric/PlayLyricView;->C:I

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->seek(I)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b$f;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 49
    .line 50
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/b;->s(Lcom/auraudio/music/ui/lyric/b;)Lcom/auraudio/music/ui/lyric/b$n;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-interface {p1, v1}, Lcom/auraudio/music/ui/lyric/b$n;->a(I)V

    .line 55
    .line 56
    .line 57
    :cond_1
    return-void
.end method
