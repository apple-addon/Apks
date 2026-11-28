.class Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;
.super Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/HiByLinkDeviceTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onConnect()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getConnectDevice()Lcom/hiby/music/smartlink/source/Address;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$500(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 14
    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 19
    .line 20
    invoke-static {v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$500(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->saveHibyLinkDevice(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;)Z

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->saveLastHibyLinkDevice(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 42
    .line 43
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$500(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$600(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getHasPairedList()Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$702(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 60
    .line 61
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$700(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$800(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 69
    .line 70
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getUnPairedList()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$902(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)Ljava/util/List;

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 78
    .line 79
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$900(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$1000(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)V

    .line 84
    .line 85
    .line 86
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const/4 v1, 0x1

    .line 91
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    const-string v3, "LastConnectIsClient"

    .line 96
    .line 97
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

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
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$500(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$500(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$600(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadHibyLinkDevice(Landroid/content/Context;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$702(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$700(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$800(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getUnPairedList()Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$902(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 71
    .line 72
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$900(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$1000(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method
