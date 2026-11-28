.class Lorg/teleal/cling/android/AndroidUpnpServiceImpl$1;
.super Lorg/teleal/cling/UpnpServiceImpl;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/teleal/cling/android/AndroidUpnpServiceImpl;->onCreate()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/teleal/cling/android/AndroidUpnpServiceImpl;

.field final synthetic val$connectivityManager:Landroid/net/ConnectivityManager;

.field final synthetic val$wifiManager:Landroid/net/wifi/WifiManager;


# direct methods
.method public varargs constructor <init>(Lorg/teleal/cling/android/AndroidUpnpServiceImpl;Lorg/teleal/cling/UpnpServiceConfiguration;[Lorg/teleal/cling/registry/RegistryListener;Landroid/net/wifi/WifiManager;Landroid/net/ConnectivityManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$1;->this$0:Lorg/teleal/cling/android/AndroidUpnpServiceImpl;

    .line 2
    .line 3
    iput-object p4, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$1;->val$wifiManager:Landroid/net/wifi/WifiManager;

    .line 4
    .line 5
    iput-object p5, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$1;->val$connectivityManager:Landroid/net/ConnectivityManager;

    .line 6
    .line 7
    invoke-direct {p0, p2, p3}, Lorg/teleal/cling/UpnpServiceImpl;-><init>(Lorg/teleal/cling/UpnpServiceConfiguration;[Lorg/teleal/cling/registry/RegistryListener;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public createRouter(Lorg/teleal/cling/protocol/ProtocolFactory;Lorg/teleal/cling/registry/Registry;)Lorg/teleal/cling/transport/Router;
    .locals 3

    .line 1
    iget-object p2, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$1;->this$0:Lorg/teleal/cling/android/AndroidUpnpServiceImpl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lorg/teleal/cling/UpnpServiceImpl;->getConfiguration()Lorg/teleal/cling/UpnpServiceConfiguration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$1;->val$wifiManager:Landroid/net/wifi/WifiManager;

    .line 8
    .line 9
    iget-object v2, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$1;->val$connectivityManager:Landroid/net/ConnectivityManager;

    .line 10
    .line 11
    invoke-virtual {p2, v0, p1, v1, v2}, Lorg/teleal/cling/android/AndroidUpnpServiceImpl;->createRouter(Lorg/teleal/cling/UpnpServiceConfiguration;Lorg/teleal/cling/protocol/ProtocolFactory;Landroid/net/wifi/WifiManager;Landroid/net/ConnectivityManager;)Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-boolean p2, Lorg/teleal/cling/model/ModelUtil;->ANDROID_EMULATOR:Z

    .line 16
    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    iget-object p2, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$1;->this$0:Lorg/teleal/cling/android/AndroidUpnpServiceImpl;

    .line 20
    .line 21
    invoke-virtual {p2}, Lorg/teleal/cling/android/AndroidUpnpServiceImpl;->isListeningForConnectivityChanges()Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    iget-object p2, p0, Lorg/teleal/cling/android/AndroidUpnpServiceImpl$1;->this$0:Lorg/teleal/cling/android/AndroidUpnpServiceImpl;

    .line 28
    .line 29
    invoke-virtual {p1}, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->getBroadcastReceiver()Landroid/content/BroadcastReceiver;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    new-instance v1, Landroid/content/IntentFilter;

    .line 34
    .line 35
    const-string v2, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 36
    .line 37
    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v0, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 41
    .line 42
    .line 43
    :cond_0
    return-object p1
.end method
