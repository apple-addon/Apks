.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getLoginCallback()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;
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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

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
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onSuccess()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->saveSmbDevice(Landroid/content/Context;Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;->onSuccess()V

    .line 23
    .line 24
    .line 25
    return-void
.end method
