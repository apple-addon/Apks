.class public Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;
.super Lorg/teleal/cling/transport/SwitchableRouterImpl;
.source "SourceFile"


# static fields
.field private static log:Ljava/util/logging/Logger;


# instance fields
.field final broadcastReceiver:Landroid/content/BroadcastReceiver;

.field private final connectivityManager:Landroid/net/ConnectivityManager;

.field private multicastLock:Landroid/net/wifi/WifiManager$MulticastLock;

.field private final wifiManager:Landroid/net/wifi/WifiManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lorg/teleal/cling/transport/Router;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->log:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lorg/teleal/cling/UpnpServiceConfiguration;Lorg/teleal/cling/protocol/ProtocolFactory;Landroid/net/wifi/WifiManager;Landroid/net/ConnectivityManager;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lorg/teleal/cling/transport/SwitchableRouterImpl;-><init>(Lorg/teleal/cling/UpnpServiceConfiguration;Lorg/teleal/cling/protocol/ProtocolFactory;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter$1;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter$1;-><init>(Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->broadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 10
    .line 11
    iput-object p3, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->wifiManager:Landroid/net/wifi/WifiManager;

    .line 12
    .line 13
    iput-object p4, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->connectivityManager:Landroid/net/ConnectivityManager;

    .line 14
    .line 15
    invoke-virtual {p0}, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->getConnectivityManager()Landroid/net/ConnectivityManager;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 p2, 0x1

    .line 20
    invoke-virtual {p1, p2}, Landroid/net/ConnectivityManager;->getNetworkInfo(I)Landroid/net/NetworkInfo;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    sget-boolean p1, Lorg/teleal/cling/model/ModelUtil;->ANDROID_EMULATOR:Z

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    :cond_0
    sget-object p1, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->log:Ljava/util/logging/Logger;

    .line 35
    .line 36
    const-string p2, "WiFi is enabled (or running on Android emulator), starting router immediately"

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Ljava/util/logging/Logger;->info(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->enable()Z

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method

.method public static synthetic access$000()Ljava/util/logging/Logger;
    .locals 1

    .line 1
    sget-object v0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->log:Ljava/util/logging/Logger;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public disable()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/teleal/cling/transport/SwitchableRouterImpl$RouterLockAcquisitionException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/transport/SwitchableRouterImpl;->writeLock:Ljava/util/concurrent/locks/Lock;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lorg/teleal/cling/transport/SwitchableRouterImpl;->lock(Ljava/util/concurrent/locks/Lock;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->multicastLock:Landroid/net/wifi/WifiManager$MulticastLock;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$MulticastLock;->isHeld()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->multicastLock:Landroid/net/wifi/WifiManager$MulticastLock;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$MulticastLock;->release()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->multicastLock:Landroid/net/wifi/WifiManager$MulticastLock;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    invoke-super {p0}, Lorg/teleal/cling/transport/SwitchableRouterImpl;->disable()Z

    .line 28
    .line 29
    .line 30
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    iget-object v1, p0, Lorg/teleal/cling/transport/SwitchableRouterImpl;->writeLock:Ljava/util/concurrent/locks/Lock;

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Lorg/teleal/cling/transport/SwitchableRouterImpl;->unlock(Ljava/util/concurrent/locks/Lock;)V

    .line 34
    .line 35
    .line 36
    return v0

    .line 37
    :goto_1
    iget-object v1, p0, Lorg/teleal/cling/transport/SwitchableRouterImpl;->writeLock:Ljava/util/concurrent/locks/Lock;

    .line 38
    .line 39
    invoke-virtual {p0, v1}, Lorg/teleal/cling/transport/SwitchableRouterImpl;->unlock(Ljava/util/concurrent/locks/Lock;)V

    .line 40
    .line 41
    .line 42
    throw v0
.end method

.method public enable()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/teleal/cling/transport/SwitchableRouterImpl$RouterLockAcquisitionException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/transport/SwitchableRouterImpl;->writeLock:Ljava/util/concurrent/locks/Lock;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lorg/teleal/cling/transport/SwitchableRouterImpl;->lock(Ljava/util/concurrent/locks/Lock;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-super {p0}, Lorg/teleal/cling/transport/SwitchableRouterImpl;->enable()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->getWifiManager()Landroid/net/wifi/WifiManager;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Landroid/net/wifi/WifiManager;->createMulticastLock(Ljava/lang/String;)Landroid/net/wifi/WifiManager$MulticastLock;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iput-object v1, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->multicastLock:Landroid/net/wifi/WifiManager$MulticastLock;

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/net/wifi/WifiManager$MulticastLock;->acquire()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    :goto_0
    iget-object v1, p0, Lorg/teleal/cling/transport/SwitchableRouterImpl;->writeLock:Ljava/util/concurrent/locks/Lock;

    .line 37
    .line 38
    invoke-virtual {p0, v1}, Lorg/teleal/cling/transport/SwitchableRouterImpl;->unlock(Ljava/util/concurrent/locks/Lock;)V

    .line 39
    .line 40
    .line 41
    return v0

    .line 42
    :goto_1
    iget-object v1, p0, Lorg/teleal/cling/transport/SwitchableRouterImpl;->writeLock:Ljava/util/concurrent/locks/Lock;

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Lorg/teleal/cling/transport/SwitchableRouterImpl;->unlock(Ljava/util/concurrent/locks/Lock;)V

    .line 45
    .line 46
    .line 47
    throw v0
.end method

.method public getBroadcastReceiver()Landroid/content/BroadcastReceiver;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->broadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 2
    .line 3
    return-object v0
.end method

.method public getConnectivityManager()Landroid/net/ConnectivityManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->connectivityManager:Landroid/net/ConnectivityManager;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLockTimeoutMillis()I
    .locals 1

    const/16 v0, 0x2710

    return v0
.end method

.method public getWifiManager()Landroid/net/wifi/WifiManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->wifiManager:Landroid/net/wifi/WifiManager;

    .line 2
    .line 3
    return-object v0
.end method

.method public handleStartFailure(Lorg/teleal/cling/transport/spi/InitializationException;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->multicastLock:Landroid/net/wifi/WifiManager$MulticastLock;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$MulticastLock;->isHeld()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->multicastLock:Landroid/net/wifi/WifiManager$MulticastLock;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$MulticastLock;->release()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->multicastLock:Landroid/net/wifi/WifiManager$MulticastLock;

    .line 18
    .line 19
    :cond_0
    invoke-super {p0, p1}, Lorg/teleal/cling/transport/SwitchableRouterImpl;->handleStartFailure(Lorg/teleal/cling/transport/spi/InitializationException;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
