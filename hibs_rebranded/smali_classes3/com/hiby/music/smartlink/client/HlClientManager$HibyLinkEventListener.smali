.class Lcom/hiby/music/smartlink/client/HlClientManager$HibyLinkEventListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/client/HlClientManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "HibyLinkEventListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/client/HlClientManager;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/HlClientManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager$HibyLinkEventListener;->this$0:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onActionCallBack(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager$HibyLinkEventListener;->this$0:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3, p4}, Lcom/hiby/music/smartlink/client/HlClientManager;->access$000(Lcom/hiby/music/smartlink/client/HlClientManager;I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public onClose(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager$HibyLinkEventListener;->this$0:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/hiby/music/smartlink/client/HlClientManager;->close(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public onConnectionCallBack(IILcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager$HibyLinkEventListener;->this$0:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 2
    .line 3
    invoke-static {p1, p2, p3}, Lcom/hiby/music/smartlink/client/HlClientManager;->access$200(Lcom/hiby/music/smartlink/client/HlClientManager;ILcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public onNotifyCallback(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager$HibyLinkEventListener;->this$0:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3, p4}, Lcom/hiby/music/smartlink/client/HlClientManager;->access$300(Lcom/hiby/music/smartlink/client/HlClientManager;I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public onOpen(Ljava/lang/String;I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager$HibyLinkEventListener;->this$0:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/hiby/music/smartlink/client/HlClientManager;->mAddress:Lcom/hiby/music/smartlink/source/Address;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/Address;->uuid()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->getInstance()Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->prepare()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager$HibyLinkEventListener;->this$0:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2}, Lcom/hiby/music/smartlink/client/HlClientManager;->open(Ljava/lang/String;I)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v2, "onOpen, name: "

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p1, ",mode:"

    .line 42
    .line 43
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p1, ",openResult:"

    .line 50
    .line 51
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string p1, ",GlobalHandle:"

    .line 58
    .line 59
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lcom/hiby/music/smartlink/client/HlClientManager;->access$100()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const-string p2, "HlClientManager"

    .line 74
    .line 75
    invoke-static {p2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 76
    .line 77
    .line 78
    const/4 p1, -0x1

    .line 79
    if-eq v0, p1, :cond_0

    .line 80
    .line 81
    invoke-static {}, Lcom/hiby/music/smartlink/tools/FunctionUtil;->getInstance()Lcom/hiby/music/smartlink/tools/FunctionUtil;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/tools/FunctionUtil;->checkIsEnableHeartbeatCheck()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_0

    .line 90
    .line 91
    invoke-static {}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->getInstance()Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager$HibyLinkEventListener;->this$0:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 96
    .line 97
    iget-object p2, p2, Lcom/hiby/music/smartlink/client/HlClientManager;->mAddress:Lcom/hiby/music/smartlink/source/Address;

    .line 98
    .line 99
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/source/Address;->getAddress()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    invoke-virtual {p1, p2}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->openHeartbeatConnection(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :cond_0
    return v0

    .line 107
    :cond_1
    const/4 p1, 0x0

    .line 108
    return p1
.end method

.method public onRead(I[BI)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager$HibyLinkEventListener;->this$0:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/hiby/music/smartlink/client/HlClientManager;->read(I[BI)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public onWrite(I[BI)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager$HibyLinkEventListener;->this$0:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/hiby/music/smartlink/client/HlClientManager;->write(I[BI)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
