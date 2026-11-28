.class Lorg/teleal/cling/android/AndroidWifiSwitchableRouter$1;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;


# direct methods
.method public constructor <init>(Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter$1;->this$0:Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p1, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter$1;->this$0:Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;

    .line 15
    .line 16
    invoke-virtual {p1}, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->getConnectivityManager()Landroid/net/ConnectivityManager;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 p2, 0x1

    .line 21
    invoke-virtual {p1, p2}, Landroid/net/ConnectivityManager;->getNetworkInfo(I)Landroid/net/NetworkInfo;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    invoke-static {}, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->access$000()Ljava/util/logging/Logger;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string p2, "WiFi state changed, trying to disable router"

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Ljava/util/logging/Logger;->info(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter$1;->this$0:Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;

    .line 41
    .line 42
    invoke-virtual {p1}, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->disable()Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-static {}, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->access$000()Ljava/util/logging/Logger;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const-string p2, "WiFi state changed, trying to enable router"

    .line 51
    .line 52
    invoke-virtual {p1, p2}, Ljava/util/logging/Logger;->info(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter$1;->this$0:Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;

    .line 56
    .line 57
    invoke-virtual {p1}, Lorg/teleal/cling/android/AndroidWifiSwitchableRouter;->enable()Z

    .line 58
    .line 59
    .line 60
    :goto_0
    return-void
.end method
