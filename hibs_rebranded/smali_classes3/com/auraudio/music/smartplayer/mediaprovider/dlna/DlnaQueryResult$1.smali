.class Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->loadFileAsync(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

.field final synthetic val$retryTimes:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->val$retryTimes:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFail(Lorg/teleal/cling/model/message/UpnpResponse;Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lorg/teleal/cling/model/message/UpnpResponse;->getStatusCode()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/16 p2, 0x1f4

    .line 8
    .line 9
    if-ne p1, p2, :cond_0

    .line 10
    .line 11
    iget p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->val$retryTimes:I

    .line 12
    .line 13
    add-int/lit8 p2, p1, -0x1

    .line 14
    .line 15
    if-lez p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 18
    .line 19
    add-int/lit8 p1, p1, -0x1

    .line 20
    .line 21
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->loadFileAsync(I)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;)Landroid/util/SparseArray;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public onProgress(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 4
    .line 5
    const-string v1, "dir_list"

    .line 6
    .line 7
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/util/List;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->access$102(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 17
    .line 18
    const-string v1, "file_list"

    .line 19
    .line 20
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/util/List;

    .line 25
    .line 26
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->access$202(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 30
    .line 31
    const-string v1, "everything"

    .line 32
    .line 33
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Ljava/util/List;

    .line 38
    .line 39
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->access$302(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;)Landroid/util/SparseArray;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public onSuccess(Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    monitor-enter v0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 11
    .line 12
    const-string v2, "dir_list"

    .line 13
    .line 14
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Ljava/util/List;

    .line 19
    .line 20
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->access$102(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 24
    .line 25
    const-string v2, "file_list"

    .line 26
    .line 27
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Ljava/util/List;

    .line 32
    .line 33
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->access$202(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 37
    .line 38
    const-string v2, "everything"

    .line 39
    .line 40
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Ljava/util/List;

    .line 45
    .line 46
    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->access$302(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto :goto_1

    .line 52
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;)Landroid/util/SparseArray;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQueryResult;)V

    .line 64
    .line 65
    .line 66
    monitor-exit v0

    .line 67
    return-void

    .line 68
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    throw p1
.end method
