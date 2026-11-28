.class Lcom/auraudio/music/Presenter/UsbHidHelper$5;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/UsbHidHelper;->registerExternalLyricEnable()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/UsbHidHelper$5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->lambda$onReceive$1()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/UsbHidHelper$5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->lambda$onReceive$0()V

    return-void
.end method

.method private synthetic lambda$onReceive$0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->startLyricLoop()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$onReceive$1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->stopLyricLoop()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    .line 8
    const-string v0, "action_external_lyric"

    .line 9
    .line 10
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    const-string v0, "action_update_cover"

    .line 17
    .line 18
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-nez p2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 26
    .line 27
    invoke-static {p2}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$1800(Lcom/auraudio/music/Presenter/UsbHidHelper;)Landroid/hardware/usb/UsbDevice;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {p2, p1, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$2700(Lcom/auraudio/music/Presenter/UsbHidHelper;Landroid/content/Context;Landroid/hardware/usb/UsbDevice;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 35
    .line 36
    const/4 p2, 0x0

    .line 37
    invoke-static {p1, p2}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$2800(Lcom/auraudio/music/Presenter/UsbHidHelper;Z)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const-string p2, "*** registerExternalLyricEnable gqz"

    .line 48
    .line 49
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, LZ6/n;->R0()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_2

    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 64
    .line 65
    const/4 p2, 0x1

    .line 66
    invoke-static {p1, p2}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$2302(Lcom/auraudio/music/Presenter/UsbHidHelper;Z)Z

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 70
    .line 71
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$2400(Lcom/auraudio/music/Presenter/UsbHidHelper;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 78
    .line 79
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$2500(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-nez p1, :cond_3

    .line 88
    .line 89
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 90
    .line 91
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$2600(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 96
    .line 97
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$200(Lcom/auraudio/music/Presenter/UsbHidHelper;)Landroid/os/Handler;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    new-instance p2, Lcom/auraudio/music/Presenter/F5;

    .line 102
    .line 103
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/F5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper$5;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 107
    .line 108
    .line 109
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 110
    .line 111
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$200(Lcom/auraudio/music/Presenter/UsbHidHelper;)Landroid/os/Handler;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    new-instance p2, Lcom/auraudio/music/Presenter/G5;

    .line 116
    .line 117
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/G5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper$5;)V

    .line 118
    .line 119
    .line 120
    const-wide/16 v0, 0x64

    .line 121
    .line 122
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$5;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 127
    .line 128
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$2600(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 129
    .line 130
    .line 131
    :goto_0
    return-void
.end method
