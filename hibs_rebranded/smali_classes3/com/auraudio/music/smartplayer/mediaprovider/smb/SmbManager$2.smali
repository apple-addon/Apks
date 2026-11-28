.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getFileListCallback()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$900(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 9
    .line 10
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$900(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 15
    .line 16
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 27
    .line 28
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$900(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 33
    .line 34
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-interface {v1, v2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    const-string v1, "notify all waiter."

    .line 42
    .line 43
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 47
    .line 48
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$900(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 60
    .line 61
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$1000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    throw p1
.end method

.method public onProgress(Ljava/util/Map;)V
    .locals 0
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
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Landroid/util/LruCache;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1, p1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$900(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    monitor-enter v0

    .line 23
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 24
    .line 25
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$900(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 30
    .line 31
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-interface {v1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 42
    .line 43
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$900(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 48
    .line 49
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-interface {v1, v2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    const-string v1, "notify all waiter."

    .line 57
    .line 58
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 62
    .line 63
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$900(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :catchall_0
    move-exception p1

    .line 72
    goto :goto_1

    .line 73
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 75
    .line 76
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$1000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onSuccess(Ljava/util/Map;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    throw p1
.end method
