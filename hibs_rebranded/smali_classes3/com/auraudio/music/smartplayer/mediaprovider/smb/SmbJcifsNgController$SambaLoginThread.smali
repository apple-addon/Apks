.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SambaLoginThread"
.end annotation


# instance fields
.field private callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

.field private path:Ljava/lang/String;

.field private smbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;->path:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 9
    .line 10
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;->smbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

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
    const/4 v0, 0x0

    .line 7
    :try_start_0
    new-instance v1, LLb/P;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;->path:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;->smbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 14
    .line 15
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ldb/d;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-direct {v1, v2, v3}, LLb/P;-><init>(Ljava/lang/String;Ldb/d;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, LLb/P;->c1()[LLb/P;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 26
    .line 27
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;->onSuccess()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v1

    .line 32
    goto :goto_1

    .line 33
    :catch_0
    move-exception v0

    .line 34
    :try_start_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v2, "###\u5f02\u5e38 "

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 59
    .line 60
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 61
    .line 62
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;->smbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 63
    .line 64
    invoke-static {v2, v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-interface {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 69
    .line 70
    .line 71
    :goto_0
    return-void

    .line 72
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 73
    .line 74
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 75
    .line 76
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;->smbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 77
    .line 78
    invoke-static {v3, v0, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-interface {v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 83
    .line 84
    .line 85
    throw v1
.end method
