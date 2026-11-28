.class Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 2
    .line 3
    check-cast p2, Lorg/teleal/cling/android/AndroidUpnpService;

    .line 4
    .line 5
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$002(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;Lorg/teleal/cling/android/AndroidUpnpService;)Lorg/teleal/cling/android/AndroidUpnpService;

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Lorg/teleal/cling/android/AndroidUpnpService;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-interface {p1}, Lorg/teleal/cling/android/AndroidUpnpService;->getRegistry()Lorg/teleal/cling/registry/Registry;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 37
    .line 38
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-interface {p1, p2}, Lorg/teleal/cling/registry/Registry;->addListener(Lorg/teleal/cling/registry/RegistryListener;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Lorg/teleal/cling/android/AndroidUpnpService;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {p1}, Lorg/teleal/cling/android/AndroidUpnpService;->getRegistry()Lorg/teleal/cling/registry/Registry;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-interface {p1}, Lorg/teleal/cling/registry/Registry;->getDevices()Ljava/util/Collection;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-eqz p2, :cond_0

    .line 68
    .line 69
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    check-cast p2, Lorg/teleal/cling/model/meta/Device;

    .line 74
    .line 75
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 76
    .line 77
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;

    .line 82
    .line 83
    invoke-direct {v1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;-><init>(Lorg/teleal/cling/model/meta/Device;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;->deviceAdded(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_0
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 91
    .line 92
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Lorg/teleal/cling/android/AndroidUpnpService;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-interface {p1}, Lorg/teleal/cling/android/AndroidUpnpService;->getControlPoint()Lorg/teleal/cling/controlpoint/ControlPoint;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-interface {p1}, Lorg/teleal/cling/controlpoint/ControlPoint;->search()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :catchall_0
    move-exception p1

    .line 105
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 106
    .line 107
    .line 108
    :goto_1
    return-void
.end method

.method public onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$002(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;Lorg/teleal/cling/android/AndroidUpnpService;)Lorg/teleal/cling/android/AndroidUpnpService;

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;->onDismissProgress(Ljava/util/List;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method
