.class Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$BluetoothReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "BluetoothReceiver"
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;


# direct methods
.method private constructor <init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$BluetoothReceiver;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$BluetoothReceiver;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;)V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "android.bluetooth.device.action.FOUND"

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const-string p1, "android.bluetooth.device.extra.DEVICE"

    .line 14
    .line 15
    invoke-virtual {p2, p1}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Landroid/bluetooth/BluetoothDevice;

    .line 20
    .line 21
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$BluetoothReceiver;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-static {p2, p1, v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->access$800(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;Landroid/bluetooth/BluetoothDevice;Z)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method
