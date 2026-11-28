.class public Lorg/teleal/cling/android/AndroidUpnpServiceImpl;
.super Landroid/app/Service;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/teleal/cling/android/AndroidUpnpServiceImpl$Binder;
    }
.end annotation


# instance fields
.field protected binder:Lorg/teleal/cling/android/AndroidUpnpServiceImpl$Binder;

.field protected upnpService:Lorg/teleal/cling/UpnpService;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$Binder;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$Binder;-><init>(Lorg/teleal/cling/android/AndroidUpnpServiceImpl;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl;->binder:Lorg/teleal/cling/android/AndroidUpnpServiceImpl$Binder;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public createConfiguration(Landroid/net/wifi/WifiManager;)Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;
    .locals 1

    .line 1
    new-instance v0, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;-><init>(Landroid/net/wifi/WifiManager;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public createRouter(Lorg/teleal/cling/UpnpServiceConfiguration;Lorg/teleal/cling/protocol/ProtocolFactory;Landroid/net/wifi/WifiManager;Landroid/net/ConnectivityManager;)Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;
    .locals 1

    .line 1
    new-instance v0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;-><init>(Lorg/teleal/cling/UpnpServiceConfiguration;Lorg/teleal/cling/protocol/ProtocolFactory;Landroid/net/wifi/WifiManager;Landroid/net/ConnectivityManager;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public isListeningForConnectivityChanges()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    iget-object p1, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl;->binder:Lorg/teleal/cling/android/AndroidUpnpServiceImpl$Binder;

    .line 2
    .line 3
    return-object p1
.end method

.method public onCreate()V
    .locals 7

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    const-string v0, "wifi"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    move-object v5, v0

    .line 11
    check-cast v5, Landroid/net/wifi/WifiManager;

    .line 12
    .line 13
    const-string v0, "connectivity"

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    move-object v6, v0

    .line 20
    check-cast v6, Landroid/net/ConnectivityManager;

    .line 21
    .line 22
    new-instance v0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$1;

    .line 23
    .line 24
    invoke-virtual {p0, v5}, Lorg/teleal/cling/android/AndroidUpnpServiceImpl;->createConfiguration(Landroid/net/wifi/WifiManager;)Lorg/teleal/cling/android/AndroidUpnpServiceConfiguration;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const/4 v1, 0x0

    .line 29
    new-array v4, v1, [Lorg/teleal/cling/registry/RegistryListener;

    .line 30
    .line 31
    move-object v1, v0

    .line 32
    move-object v2, p0

    .line 33
    invoke-direct/range {v1 .. v6}, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$1;-><init>(Lorg/teleal/cling/android/AndroidUpnpServiceImpl;Lorg/teleal/cling/UpnpServiceConfiguration;[Lorg/teleal/cling/registry/RegistryListener;Landroid/net/wifi/WifiManager;Landroid/net/ConnectivityManager;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl;->upnpService:Lorg/teleal/cling/UpnpService;

    .line 37
    .line 38
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    sget-boolean v0, Lorg/teleal/cling/model/ModelUtil;->ANDROID_EMULATOR:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lorg/teleal/cling/android/AndroidUpnpServiceImpl;->isListeningForConnectivityChanges()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl;->upnpService:Lorg/teleal/cling/UpnpService;

    .line 12
    .line 13
    invoke-interface {v0}, Lorg/teleal/cling/UpnpService;->getRouter()Lorg/teleal/cling/transport/Router;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;

    .line 18
    .line 19
    invoke-virtual {v0}, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->getBroadcastReceiver()Landroid/content/BroadcastReceiver;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v0, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl;->upnpService:Lorg/teleal/cling/UpnpService;

    .line 27
    .line 28
    invoke-interface {v0}, Lorg/teleal/cling/UpnpService;->shutdown()V

    .line 29
    .line 30
    .line 31
    return-void
.end method
