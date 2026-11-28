.class Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MetaCallback"
.end annotation


# instance fields
.field nf:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;->nf:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCancel()V
    .locals 0

    return-void
.end method

.method public onComplete(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;->nf:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    and-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;->nf:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->access$300(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/util/List;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 44
    .line 45
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->setAudio(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 46
    .line 47
    .line 48
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;->nf:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 49
    .line 50
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;)I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-ne v2, v1, :cond_0

    .line 59
    .line 60
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;->nf:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 61
    .line 62
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->setAudio(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;->nf:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getAudio()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    return-object p1

    .line 73
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$MetaCallback;->nf:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 74
    .line 75
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->setAudio(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 76
    .line 77
    .line 78
    return-object p1
.end method

.method public onError()V
    .locals 0

    return-void
.end method
