.class Lcom/auraudio/music/tools/UsbDeviceService$13;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/UsbDeviceService;->checkAutoUpdateVersion(Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/UsbDeviceService;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/user/Callback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$13;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/UsbDeviceService$13;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$13;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;)V
    .locals 5

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    move-result-object v1

    const-wide/16 v2, 0x0

    const-string v4, "UpdateNotNow"

    invoke-virtual {v0, v4, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getLongShareprefence(Ljava/lang/String;Landroid/content/Context;J)J

    move-result-wide v0

    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long/2addr v2, v0

    const-wide/32 v0, 0x5265c00

    cmp-long v4, v2, v0

    if-lez v4, :cond_0

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$13;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService$13;->onSuccess(Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;)V

    return-void
.end method
