.class public Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SearchWifiThread"
.end annotation


# instance fields
.field private callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

.field private context:Landroid/content/Context;

.field private isCancel:Z

.field mIsScanning:Z

.field final synthetic this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;Landroid/content/Context;Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->isCancel:Z

    .line 8
    .line 9
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->mIsScanning:Z

    .line 10
    .line 11
    iput-object p2, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->context:Landroid/content/Context;

    .line 12
    .line 13
    iput-object p3, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public cancelThread()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->isCancel:Z

    .line 3
    .line 4
    return-void
.end method

.method public isScanning()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->mIsScanning:Z

    .line 2
    .line 3
    return v0
.end method

.method public run()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->context:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "ServerDiscoverUtil"

    .line 6
    .line 7
    const-string v1, "###context is null"

    .line 8
    .line 9
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isWifiConnected(Landroid/content/Context;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x2

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-interface {v0, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onFail(I)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void

    .line 28
    :cond_2
    const/4 v0, 0x1

    .line 29
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->mIsScanning:Z

    .line 30
    .line 31
    const-wide/16 v2, 0x0

    .line 32
    .line 33
    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 34
    .line 35
    .line 36
    move-result-wide v4

    .line 37
    const-wide/16 v6, 0x1388

    .line 38
    .line 39
    sub-long v8, v6, v2

    .line 40
    .line 41
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->context:Landroid/content/Context;

    .line 42
    .line 43
    invoke-static {v8, v9, v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->scanWifiServer(JLandroid/content/Context;)Lcom/hiby/music/smartlink/source/Address;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-boolean v8, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->isCancel:Z

    .line 48
    .line 49
    if-eqz v8, :cond_4

    .line 50
    .line 51
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 52
    .line 53
    if-eqz v0, :cond_6

    .line 54
    .line 55
    invoke-interface {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onCancel()V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_4
    if-eqz v0, :cond_5

    .line 60
    .line 61
    iget-object v8, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 62
    .line 63
    if-eqz v8, :cond_5

    .line 64
    .line 65
    invoke-interface {v8, v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onDiscover(Lcom/hiby/music/smartlink/source/Address;)V

    .line 66
    .line 67
    .line 68
    :cond_5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 69
    .line 70
    .line 71
    move-result-wide v8

    .line 72
    sub-long/2addr v8, v4

    .line 73
    add-long/2addr v2, v8

    .line 74
    cmp-long v0, v2, v6

    .line 75
    .line 76
    if-gez v0, :cond_6

    .line 77
    .line 78
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->isCancel:Z

    .line 79
    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    :cond_6
    :goto_0
    const/4 v0, 0x0

    .line 83
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->mIsScanning:Z

    .line 84
    .line 85
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->isCancel:Z

    .line 86
    .line 87
    if-nez v0, :cond_7

    .line 88
    .line 89
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 90
    .line 91
    if-eqz v0, :cond_7

    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->cancelThread()V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 97
    .line 98
    invoke-interface {v0, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onFinish(I)V

    .line 99
    .line 100
    .line 101
    :cond_7
    return-void
.end method
