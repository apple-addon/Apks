.class Lcom/auraudio/music/tools/HiByLinkDeviceTool$2;
.super Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/HiByLinkDeviceTool;->onChangeDevice(Lcom/hiby/music/smartlink/source/Address;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

.field final synthetic val$address:Lcom/hiby/music/smartlink/source/Address;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$2;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$2;->val$address:Lcom/hiby/music/smartlink/source/Address;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onDisconnected(Lcom/hiby/music/smartlink/source/ActionMsg;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onDisconnected ,msg:"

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
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$2;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$2;->val$address:Lcom/hiby/music/smartlink/source/Address;

    .line 24
    .line 25
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$1100(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
