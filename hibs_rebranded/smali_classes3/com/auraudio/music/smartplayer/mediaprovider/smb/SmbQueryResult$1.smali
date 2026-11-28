.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->loadFileAsync()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###\u52a0\u8f7d\u6587\u4ef6\u5217\u8868\u5931\u8d25 msg->"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;)Landroid/util/SparseArray;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;)V

    .line 33
    .line 34
    .line 35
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
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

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
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$002(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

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
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$102(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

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
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$202(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;)Landroid/util/SparseArray;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public onSuccess(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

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
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$002(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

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
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$102(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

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
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$202(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;)Landroid/util/SparseArray;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method
