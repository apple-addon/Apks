.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaFileThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SambaFileThread"
.end annotation


# instance fields
.field private callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

.field private mRootName:Ljava/lang/String;

.field private path:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaFileThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaFileThread;->path:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaFileThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 9
    .line 10
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaFileThread;->mRootName:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaFileThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaFileThread;->path:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaFileThread;->mRootName:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaFileThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
