.class Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "TimeOutTask"
.end annotation


# instance fields
.field private index:I

.field private state:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;->SCAN_DONE:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->state:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$008(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)I

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$000(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->index:I

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public cancelTask()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/util/TimerTask;->cancel()Z

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$100(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Ljava/util/Timer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$100(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Ljava/util/Timer;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    :catch_0
    :cond_0
    return-void
.end method

.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->state:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$200(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$100(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Ljava/util/Timer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_5

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$100(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Ljava/util/Timer;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$2;->$SwitchMap$com$hiby$music$smartplayer$contentprovider$filescan$IScanFile$ScanState:[I

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->state:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    aget v0, v0, v1

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    if-eq v0, v1, :cond_4

    .line 41
    .line 42
    const/4 v1, 0x2

    .line 43
    if-eq v0, v1, :cond_3

    .line 44
    .line 45
    const/4 v1, 0x3

    .line 46
    if-eq v0, v1, :cond_2

    .line 47
    .line 48
    const/4 v1, 0x4

    .line 49
    if-eq v0, v1, :cond_1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 53
    .line 54
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$600(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-eqz v0, :cond_5

    .line 59
    .line 60
    iget v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->index:I

    .line 61
    .line 62
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 63
    .line 64
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$000(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-ne v0, v1, :cond_5

    .line 69
    .line 70
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 71
    .line 72
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$600(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;->TimeOut()V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 81
    .line 82
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$500(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    if-eqz v0, :cond_5

    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 89
    .line 90
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$500(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;->onTimeout()V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 99
    .line 100
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$400(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    if-eqz v0, :cond_5

    .line 105
    .line 106
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 107
    .line 108
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$400(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;->onTimeOut()V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 117
    .line 118
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$300(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    if-eqz v0, :cond_5

    .line 123
    .line 124
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile$TimeOutTask;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 125
    .line 126
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;->access$300(Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;->onDisable()V

    .line 131
    .line 132
    .line 133
    :catch_0
    :cond_5
    :goto_0
    return-void
.end method
