.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SambaLoginThread"
.end annotation


# instance fields
.field private callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

.field private path:Ljava/lang/String;

.field private smbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;->path:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 9
    .line 10
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;->smbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    new-instance v0, LXb/j0;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;->path:Ljava/lang/String;

    .line 9
    .line 10
    invoke-direct {v0, v1}, LXb/j0;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, LXb/j0;->c0()[LXb/j0;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;->onSuccess()V

    .line 19
    .line 20
    .line 21
    goto :goto_2

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception v0

    .line 25
    goto :goto_1

    .line 26
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;

    .line 29
    .line 30
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;->smbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    invoke-static {v2, v4, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 38
    .line 39
    .line 40
    throw v0

    .line 41
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 42
    .line 43
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;

    .line 44
    .line 45
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;->smbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 46
    .line 47
    invoke-static {v2, v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-interface {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 52
    .line 53
    .line 54
    :goto_2
    return-void
.end method
