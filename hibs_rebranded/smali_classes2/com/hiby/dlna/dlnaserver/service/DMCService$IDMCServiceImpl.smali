.class Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;
.super Lcom/hiby/dlna/dlnaserver/IDMCService$Stub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/dlna/dlnaserver/service/DMCService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "IDMCServiceImpl"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;


# direct methods
.method private constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMCService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    invoke-direct {p0}, Lcom/hiby/dlna/dlnaserver/IDMCService$Stub;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMCService;)V

    return-void
.end method


# virtual methods
.method public addDMCCallback(Lcom/hiby/dlna/dlnaserver/IDMCCallback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1400(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    monitor-enter v0

    .line 11
    :try_start_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 12
    .line 13
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1400(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 21
    .line 22
    sget v1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_UNKNOWN:I

    .line 23
    .line 24
    invoke-static {p1, v1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1500(Lcom/hiby/dlna/dlnaserver/service/DMCService;I)V

    .line 25
    .line 26
    .line 27
    monitor-exit v0

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw p1
.end method

.method public getContents(Ljava/lang/String;ILjava/util/List;II)I
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "Ljava/util/List<",
            "Lcom/hiby/dlna/dlnaserver/ContentInfo;",
            ">;II)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 9
    .line 10
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_7

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 29
    .line 30
    invoke-virtual {v2, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->hitThisDevice(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    if-nez p2, :cond_1

    .line 37
    .line 38
    iget-object v2, v2, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->videoContents:Ljava/util/ArrayList;

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_5

    .line 43
    :cond_1
    const/4 v3, 0x1

    .line 44
    if-ne p2, v3, :cond_2

    .line 45
    .line 46
    iget-object v2, v2, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->audioContents:Ljava/util/ArrayList;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    iget-object v2, v2, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->imageContents:Ljava/util/ArrayList;

    .line 50
    .line 51
    :goto_1
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    :try_start_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    sub-int/2addr v3, p4

    .line 57
    if-ltz v3, :cond_6

    .line 58
    .line 59
    if-gez p5, :cond_3

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_3
    if-ge p5, v3, :cond_4

    .line 63
    .line 64
    move v3, p5

    .line 65
    :cond_4
    move v4, p4

    .line 66
    :goto_2
    add-int v5, p4, v3

    .line 67
    .line 68
    if-ge v4, v5, :cond_5

    .line 69
    .line 70
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    check-cast v5, Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 75
    .line 76
    invoke-interface {p3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    add-int/lit8 v4, v4, 0x1

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :catchall_1
    move-exception p1

    .line 83
    goto :goto_4

    .line 84
    :cond_5
    monitor-exit v2

    .line 85
    goto :goto_0

    .line 86
    :cond_6
    :goto_3
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 87
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 88
    const/4 p1, -0x1

    .line 89
    return p1

    .line 90
    :goto_4
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 91
    :try_start_4
    throw p1

    .line 92
    :cond_7
    monitor-exit v0

    .line 93
    const/4 p1, 0x0

    .line 94
    return p1

    .line 95
    :goto_5
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 96
    throw p1
.end method

.method public getOnLineDevices(Ljava/util/List;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/hiby/dlna/dlnaserver/DlnaDevice;",
            ">;I)V"
        }
    .end annotation

    .line 1
    sget v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_DMS:I

    .line 2
    .line 3
    if-ne p2, v0, :cond_1

    .line 4
    .line 5
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 6
    .line 7
    invoke-static {p2}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    monitor-enter v0

    .line 12
    :try_start_0
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 13
    .line 14
    invoke-static {p2}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 33
    .line 34
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->device:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 35
    .line 36
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    monitor-exit v0

    .line 43
    goto :goto_4

    .line 44
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    throw p1

    .line 46
    :cond_1
    sget v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_DMR:I

    .line 47
    .line 48
    if-ne p2, v0, :cond_3

    .line 49
    .line 50
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 51
    .line 52
    invoke-static {p2}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1300(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    monitor-enter p2

    .line 57
    :try_start_1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 58
    .line 59
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1300(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_2

    .line 72
    .line 73
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 78
    .line 79
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->device:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 80
    .line 81
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :catchall_1
    move-exception p1

    .line 86
    goto :goto_3

    .line 87
    :cond_2
    monitor-exit p2

    .line 88
    goto :goto_4

    .line 89
    :goto_3
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 90
    throw p1

    .line 91
    :cond_3
    :goto_4
    return-void
.end method

.method public playControl(Ljava/lang/String;ILjava/lang/String;)I
    .locals 5

    .line 1
    sget v0, Lcom/hiby/dlna/dlnaserver/service/DMCService$AVTransportOpr;->AVT_UNKNOWN:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-lt p2, v0, :cond_0

    .line 5
    .line 6
    const-string p1, "DMCService"

    .line 7
    .line 8
    const-string p2, "Unknow playControl Command"

    .line 9
    .line 10
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1300(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    monitor-enter v0

    .line 21
    :try_start_0
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 22
    .line 23
    invoke-static {v2}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1300(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_2

    .line 36
    .line 37
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 42
    .line 43
    invoke-virtual {v3, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->hitThisDevice(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_1

    .line 48
    .line 49
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 50
    .line 51
    iget-object v1, v3, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->avtActionUrl:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {p1, v1, p2, p3}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$2000(Lcom/hiby/dlna/dlnaserver/service/DMCService;Ljava/lang/String;ILjava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    monitor-exit v0

    .line 58
    return p1

    .line 59
    :catchall_0
    move-exception p1

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    monitor-exit v0

    .line 62
    return v1

    .line 63
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    throw p1
.end method

.method public refreshContents(Ljava/lang/String;)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 9
    .line 10
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 29
    .line 30
    invoke-virtual {v2, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->hitThisDevice(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->refreshContents()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    monitor-exit v0

    .line 43
    const/4 p1, 0x0

    .line 44
    return p1

    .line 45
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p1
.end method

.method public removeDMCCallback(Lcom/hiby/dlna/dlnaserver/IDMCCallback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1400(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    monitor-enter p1

    .line 8
    :try_start_0
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1400(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 15
    .line 16
    .line 17
    monitor-exit p1

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw v0
.end method

.method public searchDevice(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1500(Lcom/hiby/dlna/dlnaserver/service/DMCService;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setAutoStartup(Z)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$2100(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$2102(Lcom/hiby/dlna/dlnaserver/service/DMCService;Z)Z

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const-string v1, "DlnaServer"

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    :goto_0
    if-eqz v0, :cond_1

    .line 33
    .line 34
    const-string v1, "DMCAutoStart"

    .line 35
    .line 36
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 37
    .line 38
    .line 39
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 40
    .line 41
    .line 42
    :cond_1
    return p1
.end method

.method public start_stop_DMC(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1600(Lcom/hiby/dlna/dlnaserver/service/DMCService;Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1700(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 19
    .line 20
    new-instance v2, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;

    .line 21
    .line 22
    invoke-direct {v2, v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$1;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0, v2}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1702(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;)Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;

    .line 26
    .line 27
    .line 28
    :cond_0
    if-eqz p1, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1700(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-static {v0, v1, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1900(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCObserver;Z)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 41
    .line 42
    invoke-static {p1, v1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$1702(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;)Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;

    .line 43
    .line 44
    .line 45
    :cond_2
    :goto_0
    return-void
.end method
