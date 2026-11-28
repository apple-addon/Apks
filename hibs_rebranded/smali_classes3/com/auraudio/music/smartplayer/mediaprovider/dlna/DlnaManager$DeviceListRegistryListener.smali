.class public Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;
.super Lorg/teleal/cling/registry/DefaultRegistryListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DeviceListRegistryListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 2
    .line 3
    invoke-direct {p0}, Lorg/teleal/cling/registry/DefaultRegistryListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public declared-synchronized deviceAdded(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->getDevice()Lorg/teleal/cling/model/meta/Device;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Lorg/teleal/cling/model/meta/Device;->getType()Lorg/teleal/cling/model/types/DeviceType;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lorg/teleal/cling/model/types/DeviceType;->getType()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "MediaServer"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/4 v1, 0x0

    .line 33
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 34
    .line 35
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-ge v1, v2, :cond_1

    .line 44
    .line 45
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 46
    .line 47
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    if-eqz v2, :cond_0

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 62
    .line 63
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;

    .line 72
    .line 73
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_0

    .line 82
    .line 83
    const/4 v0, 0x1

    .line 84
    goto :goto_1

    .line 85
    :catchall_0
    move-exception p1

    .line 86
    goto :goto_2

    .line 87
    :cond_0
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    if-nez v0, :cond_2

    .line 91
    .line 92
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 93
    .line 94
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 102
    .line 103
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 115
    .line 116
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    if-eqz p1, :cond_3

    .line 121
    .line 122
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 123
    .line 124
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 129
    .line 130
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;->onResponse(Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 135
    .line 136
    .line 137
    :cond_3
    monitor-exit p0

    .line 138
    return-void

    .line 139
    :goto_2
    monitor-exit p0

    .line 140
    throw p1
.end method

.method public declared-synchronized deviceRemoved(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->getDevice()Lorg/teleal/cling/model/meta/Device;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Lorg/teleal/cling/model/meta/Device;->getType()Lorg/teleal/cling/model/types/DeviceType;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lorg/teleal/cling/model/types/DeviceType;->getType()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "MediaServer"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 44
    .line 45
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto :goto_1

    .line 59
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_1

    .line 66
    .line 67
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 68
    .line 69
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 74
    .line 75
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;->onResponse(Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    .line 81
    .line 82
    :cond_1
    monitor-exit p0

    .line 83
    return-void

    .line 84
    :goto_1
    monitor-exit p0

    .line 85
    throw p1
.end method

.method public localDeviceAdded(Lorg/teleal/cling/registry/Registry;Lorg/teleal/cling/model/meta/LocalDevice;)V
    .locals 4

    .line 1
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;

    .line 2
    .line 3
    invoke-virtual {p2}, Lorg/teleal/cling/model/meta/Device;->getDetails()Lorg/teleal/cling/model/meta/DeviceDetails;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lorg/teleal/cling/model/meta/DeviceDetails;->getFriendlyName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p2}, Lorg/teleal/cling/model/meta/Device;->getDisplayString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v3, "(REMOTE) "

    .line 21
    .line 22
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lorg/teleal/cling/model/meta/Device;->getType()Lorg/teleal/cling/model/types/DeviceType;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Lorg/teleal/cling/model/types/DeviceType;->getDisplayString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-direct {p1, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;-><init>(Lorg/teleal/cling/model/meta/Device;[Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->deviceAdded(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public localDeviceRemoved(Lorg/teleal/cling/registry/Registry;Lorg/teleal/cling/model/meta/LocalDevice;)V
    .locals 1

    .line 1
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;

    .line 2
    .line 3
    invoke-virtual {p2}, Lorg/teleal/cling/model/meta/Device;->getDisplayString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    filled-new-array {v0}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p1, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;-><init>(Lorg/teleal/cling/model/meta/Device;[Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->deviceRemoved(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public remoteDeviceAdded(Lorg/teleal/cling/registry/Registry;Lorg/teleal/cling/model/meta/RemoteDevice;)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Lorg/teleal/cling/model/meta/Device;->getType()Lorg/teleal/cling/model/types/DeviceType;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lorg/teleal/cling/model/types/DeviceType;->getNamespace()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "schemas-upnp-org"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;

    .line 18
    .line 19
    invoke-virtual {p2}, Lorg/teleal/cling/model/meta/Device;->getDetails()Lorg/teleal/cling/model/meta/DeviceDetails;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lorg/teleal/cling/model/meta/DeviceDetails;->getFriendlyName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p2}, Lorg/teleal/cling/model/meta/Device;->getDisplayString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    new-instance v2, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v3, "(REMOTE) "

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2}, Lorg/teleal/cling/model/meta/Device;->getType()Lorg/teleal/cling/model/types/DeviceType;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Lorg/teleal/cling/model/types/DeviceType;->getDisplayString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-direct {p1, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;-><init>(Lorg/teleal/cling/model/meta/Device;[Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->deviceAdded(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;)V

    .line 64
    .line 65
    .line 66
    :cond_0
    return-void
.end method

.method public remoteDeviceRemoved(Lorg/teleal/cling/registry/Registry;Lorg/teleal/cling/model/meta/RemoteDevice;)V
    .locals 1

    .line 1
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;

    .line 2
    .line 3
    invoke-virtual {p2}, Lorg/teleal/cling/model/meta/Device;->getDisplayString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    filled-new-array {v0}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p1, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;-><init>(Lorg/teleal/cling/model/meta/Device;[Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->deviceRemoved(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
