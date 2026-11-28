.class public Lcom/hiby/music/smartlink/client/ble/HlBleManager;
.super Lcom/hiby/music/smartlink/client/HlClientManager;
.source "SourceFile"


# static fields
.field public static final TAG:Ljava/lang/String; = "HlBleManager"


# instance fields
.field private mTask:Lcom/hiby/music/smartlink/client/ble/HlBleTask;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;)V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/hiby/music/smartlink/client/HlClientManager;-><init>(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;I)V

    .line 3
    .line 4
    .line 5
    new-instance v0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/source/Address;->uuid()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/source/Address;->getBluetoothDevice()Landroid/bluetooth/BluetoothDevice;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-direct {v0, p1, v1, p2}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/bluetooth/BluetoothDevice;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleManager;->mTask:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public close(I)I
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleManager;->mTask:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->close()Z

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return p1
.end method

.method public open(Ljava/lang/String;I)I
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/hiby/music/smartlink/client/HlClientManager;->open(Ljava/lang/String;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleManager;->mTask:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->connect()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, -0x1

    .line 15
    return p1
.end method

.method public read(I[BI)I
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleManager;->mTask:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->read([BI)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public write(I[BI)I
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleManager;->mTask:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->write([BI)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
