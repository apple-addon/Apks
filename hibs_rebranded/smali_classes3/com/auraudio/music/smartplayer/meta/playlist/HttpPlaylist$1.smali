.class Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist;->getCueList(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueListInterface;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$mCueListInterface:Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueListInterface;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueListInterface;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$1;->val$mCueListInterface:Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueListInterface;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onfinish(Lvd/c;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lvd/c;->c()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lvd/p;

    .line 28
    .line 29
    invoke-virtual {v1}, Lvd/p;->m()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$1;->val$mCueListInterface:Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueListInterface;

    .line 38
    .line 39
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueListInterface;->cueList(Ljava/util/List;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
