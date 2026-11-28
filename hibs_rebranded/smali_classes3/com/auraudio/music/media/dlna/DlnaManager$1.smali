.class Lcom/auraudio/music/media/dlna/DlnaManager$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/dlna/dlnaserver/IDMCCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/media/dlna/DlnaManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/media/dlna/DlnaManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/dlna/DlnaManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public ContentNotify(Ljava/lang/String;III)V
    .locals 0

    return-void
.end method

.method public DeviceNotify(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###device name: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->nameString:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, " type:"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->typeString:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, " baseUrl:"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->baseUrlString:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget v0, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->type:I

    .line 44
    .line 45
    sget v1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_DMR:I

    .line 46
    .line 47
    if-eq v0, v1, :cond_0

    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 51
    .line 52
    invoke-static {v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$200(Lcom/auraudio/music/media/dlna/DlnaManager;)Ljava/util/Map;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    monitor-enter v0

    .line 57
    :try_start_0
    iget v1, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->stateNow:I

    .line 58
    .line 59
    if-nez v1, :cond_1

    .line 60
    .line 61
    iget-object v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 62
    .line 63
    invoke-static {v1}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$200(Lcom/auraudio/music/media/dlna/DlnaManager;)Ljava/util/Map;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iget-object v2, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 68
    .line 69
    invoke-interface {v1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catchall_0
    move-exception p1

    .line 74
    goto :goto_1

    .line 75
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 76
    .line 77
    invoke-static {v1}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$200(Lcom/auraudio/music/media/dlna/DlnaManager;)Ljava/util/Map;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    iget-object v2, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 82
    .line 83
    invoke-interface {v1, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 87
    .line 88
    invoke-static {v1}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$308(Lcom/auraudio/music/media/dlna/DlnaManager;)J

    .line 89
    .line 90
    .line 91
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 93
    .line 94
    invoke-static {v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$400(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/auraudio/music/media/dlna/DlnaManager$OnDeviceNotifyFunc;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    if-eqz v0, :cond_2

    .line 99
    .line 100
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 101
    .line 102
    invoke-static {v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$400(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/auraudio/music/media/dlna/DlnaManager$OnDeviceNotifyFunc;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-interface {v0, p1}, Lcom/auraudio/music/media/dlna/DlnaManager$OnDeviceNotifyFunc;->onNotify(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V

    .line 107
    .line 108
    .line 109
    :cond_2
    return-void

    .line 110
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 111
    throw p1
.end method

.method public PlayStatusNotify(Ljava/lang/String;Lcom/hiby/dlna/dlnaserver/RenderStatus;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$500(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$500(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v0, v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    goto :goto_4

    .line 24
    :cond_0
    iget-object p1, p2, Lcom/hiby/dlna/dlnaserver/RenderStatus;->durationString:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 35
    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    check-cast v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->setDMCing(Z)V

    .line 42
    .line 43
    .line 44
    iget-object v2, p2, Lcom/hiby/dlna/dlnaserver/RenderStatus;->stateString:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->setDmcPlayingState(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :try_start_0
    const-string v2, ":"

    .line 50
    .line 51
    invoke-virtual {p1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const/4 v2, 0x0

    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    array-length v3, p1

    .line 59
    const/4 v4, 0x3

    .line 60
    if-lt v3, v4, :cond_1

    .line 61
    .line 62
    aget-object v2, p1, v2

    .line 63
    .line 64
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    mul-int/lit16 v2, v2, 0xe10

    .line 69
    .line 70
    aget-object v1, p1, v1

    .line 71
    .line 72
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    mul-int/lit8 v1, v1, 0x3c

    .line 77
    .line 78
    add-int/2addr v2, v1

    .line 79
    const/4 v1, 0x2

    .line 80
    aget-object p1, p1, v1

    .line 81
    .line 82
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    :goto_0
    add-int/2addr v2, p1

    .line 87
    mul-int/lit16 v2, v2, 0x3e8

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :catchall_0
    move-exception p1

    .line 91
    goto :goto_2

    .line 92
    :cond_1
    aget-object v2, p1, v2

    .line 93
    .line 94
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    mul-int/lit8 v2, v2, 0x3c

    .line 99
    .line 100
    aget-object p1, p1, v1

    .line 101
    .line 102
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    goto :goto_0

    .line 107
    :cond_2
    :goto_1
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->setDmcPosition(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 108
    .line 109
    .line 110
    goto :goto_3

    .line 111
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 112
    .line 113
    .line 114
    :goto_3
    iget-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 115
    .line 116
    invoke-static {p1}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$600(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/auraudio/music/media/dlna/DlnaManager$OnPlayStatusNotify;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    if-eqz p1, :cond_3

    .line 121
    .line 122
    iget-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 123
    .line 124
    invoke-static {p1}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$600(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/auraudio/music/media/dlna/DlnaManager$OnPlayStatusNotify;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    iget-object p2, p2, Lcom/hiby/dlna/dlnaserver/RenderStatus;->stateString:Ljava/lang/String;

    .line 129
    .line 130
    invoke-interface {p1, p2}, Lcom/auraudio/music/media/dlna/DlnaManager$OnPlayStatusNotify;->onChanged(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    :cond_3
    :goto_4
    return-void
.end method

.method public asBinder()Landroid/os/IBinder;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
