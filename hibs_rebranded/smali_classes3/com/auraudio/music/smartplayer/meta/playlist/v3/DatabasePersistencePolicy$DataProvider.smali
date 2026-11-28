.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DataProvider"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->saveItem(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 14
    .line 15
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mH:Landroid/os/Handler;

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return p2
.end method

.method public addAll(Ljava/lang/String;Ljava/util/List;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->saveAudioInfoList(Ljava/lang/String;Ljava/util/List;)I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-lez p2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 14
    .line 15
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mH:Landroid/os/Handler;

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return p2
.end method

.method public addPlayCount(ILjava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addPlayCount(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public beginBatchUpdate(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$100()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "beginBatchUpdate 1"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mName2Callback:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->beginTransaction()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->beginBatchedUpdates()V

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$100()Lorg/apache/log4j/Logger;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v0, "beginBatchUpdate 2"

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public clear(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->clear(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 14
    .line 15
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mH:Landroid/os/Handler;

    .line 16
    .line 17
    const/4 v1, 0x5

    .line 18
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$100()Lorg/apache/log4j/Logger;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string v0, "clear ok."

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public endBatchUpdate(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$100()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "endBatchUpdate 1"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mName2Callback:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->endTransaction()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->endBatchedUpdates()V

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$100()Lorg/apache/log4j/Logger;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v0, "endBatchUpdate 2"

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public find(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->findAudioInfoByUuid(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public insert(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->insert(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 14
    .line 15
    iget-object p3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mH:Landroid/os/Handler;

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    invoke-virtual {p3, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return p2
.end method

.method public insertAll(Ljava/lang/String;Ljava/util/List;I)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, p1, p2, p3, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->insertAll(Ljava/lang/String;Ljava/util/List;IZ)I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-ltz p2, :cond_0

    .line 13
    .line 14
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 15
    .line 16
    iget-object p3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mH:Landroid/os/Handler;

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    invoke-virtual {p3, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return p2
.end method

.method public insertOrMoveAll(Ljava/lang/String;Ljava/util/List;I)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, p1, p2, p3, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->insertAll(Ljava/lang/String;Ljava/util/List;IZ)I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-ltz p2, :cond_0

    .line 13
    .line 14
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 15
    .line 16
    iget-object p3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mH:Landroid/os/Handler;

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    invoke-virtual {p3, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return p2
.end method

.method public load(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public loadToList(Ljava/lang/String;II)Ljava/util/List;
    .locals 1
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->restore(Ljava/lang/String;II)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public move(Ljava/lang/String;II)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->move(Ljava/lang/String;II)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 14
    .line 15
    iget-object p3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mH:Landroid/os/Handler;

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    invoke-virtual {p3, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return p2
.end method

.method public pauseGetItems(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public playIndex(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;II)Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->getInstance()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->playIndex(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;II)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public position(Ljava/lang/String;Ljava/lang/String;)J
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->position(Ljava/lang/String;Ljava/lang/String;)J

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    return-wide p1
.end method

.method public realSize(Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->size(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public remove(Ljava/lang/String;I)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$100()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "remove name "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", position "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->delete(Ljava/lang/String;I)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mH:Landroid/os/Handler;

    const/4 v1, 0x2

    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 4
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$100()Lorg/apache/log4j/Logger;

    move-result-object p1

    const-string v0, "remove ok."

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    return p2
.end method

.method public remove(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$100()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "remove name "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", uuid "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->delete(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mH:Landroid/os/Handler;

    const/4 v1, 0x2

    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 8
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$100()Lorg/apache/log4j/Logger;

    move-result-object p1

    const-string v0, "remove ok."

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    return p2
.end method

.method public removeAll(Ljava/lang/String;[I)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$100()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "removeAll name "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->delete(Ljava/lang/String;[I)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_0

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 38
    .line 39
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mH:Landroid/os/Handler;

    .line 40
    .line 41
    const/4 v1, 0x2

    .line 42
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 47
    .line 48
    .line 49
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$100()Lorg/apache/log4j/Logger;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    new-instance v0, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v1, "remove ok. success:"

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    return p2
.end method

.method public resumeGetItems(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public setPlaylistSize(Ljava/lang/String;ZIII)V
    .locals 0

    return-void
.end method

.method public setRealSize(Ljava/lang/String;I)V
    .locals 0

    return-void
.end method

.method public size(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy$DataProvider;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistencePolicy;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->getSize(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
