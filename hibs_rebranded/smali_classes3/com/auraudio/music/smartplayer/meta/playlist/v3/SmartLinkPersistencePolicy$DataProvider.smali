.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DataProvider"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public add(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public addAll(Ljava/lang/String;Ljava/util/List;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)I"
        }
    .end annotation

    const/4 p1, 0x0

    return p1
.end method

.method public addPlayCount(ILjava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
    .locals 0

    const/4 p1, -0x1

    return p1
.end method

.method public beginBatchUpdate(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public clear(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->reset(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public endBatchUpdate(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public find(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public insert(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public insertAll(Ljava/lang/String;Ljava/util/List;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation

    const/4 p1, -0x1

    return p1
.end method

.method public insertOrMoveAll(Ljava/lang/String;Ljava/util/List;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation

    const/4 p1, -0x1

    return p1
.end method

.method public load(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->getItems(Ljava/lang/String;II)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const/4 v0, 0x1

    .line 18
    if-ne p2, v0, :cond_0

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 26
    .line 27
    return-object p1

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    return-object p1
.end method

.method public loadToList(Ljava/lang/String;II)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "II)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->getItemsFromRemote(Ljava/lang/String;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public move(Ljava/lang/String;II)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public pauseGetItems(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->pauseGetItems(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public playIndex(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;II)Z
    .locals 0

    .line 1
    iget-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;

    .line 2
    .line 3
    invoke-static {p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p4, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->playIndex(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public position(Ljava/lang/String;Ljava/lang/String;)J
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    const-wide/16 p1, 0x0

    return-wide p1
.end method

.method public realSize(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->getRealSize(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public remove(Ljava/lang/String;I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public remove(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    .line 2
    const/4 p1, 0x0

    return p1
.end method

.method public removeAll(Ljava/lang/String;[I)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public resumeGetItems(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->resumeGetItems(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setPlaylistSize(Ljava/lang/String;ZIII)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    move-object v2, p1

    .line 8
    move v3, p2

    .line 9
    move v4, p3

    .line 10
    move v5, p4

    .line 11
    move v6, p5

    .line 12
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->setSize(Ljava/lang/String;ZIII)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public setRealSize(Ljava/lang/String;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->setRealSize(Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public size(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPersistenceImpl;->getSize(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
