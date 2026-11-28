.class public Lcom/hiby/music/smartlink/client/bt/HlBtManager;
.super Lcom/hiby/music/smartlink/client/HlClientManager;
.source "SourceFile"


# static fields
.field protected static final CLIENT_UUID:Ljava/util/UUID;

.field public static final TAG:Ljava/lang/String; = "HlBtManager"


# instance fields
.field private mTask:Lcom/hiby/music/smartlink/client/bt/HlBtTask;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "00002902-0000-1000-8000-00805f9b34fb"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hiby/music/smartlink/client/bt/HlBtManager;->CLIENT_UUID:Ljava/util/UUID;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;)V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/hiby/music/smartlink/client/HlClientManager;-><init>(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;I)V

    .line 3
    .line 4
    .line 5
    new-instance p1, Lcom/hiby/music/smartlink/client/bt/HlBtTask;

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/source/Address;->uuid()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/source/Address;->getBluetoothDevice()Landroid/bluetooth/BluetoothDevice;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    sget-object v1, Lcom/hiby/music/smartlink/client/bt/HlBtManager;->CLIENT_UUID:Ljava/util/UUID;

    .line 16
    .line 17
    invoke-direct {p1, v0, p2, v1}, Lcom/hiby/music/smartlink/client/bt/HlBtTask;-><init>(Ljava/lang/String;Landroid/bluetooth/BluetoothDevice;Ljava/util/UUID;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/bt/HlBtManager;->mTask:Lcom/hiby/music/smartlink/client/bt/HlBtTask;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public close(I)I
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/bt/HlBtManager;->mTask:Lcom/hiby/music/smartlink/client/bt/HlBtTask;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->close()Z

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
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/bt/HlBtManager;->mTask:Lcom/hiby/music/smartlink/client/bt/HlBtTask;

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->connect()Z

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
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/bt/HlBtManager;->mTask:Lcom/hiby/music/smartlink/client/bt/HlBtTask;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3}, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->read([BI)I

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
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/bt/HlBtManager;->mTask:Lcom/hiby/music/smartlink/client/bt/HlBtTask;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3}, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->write([BI)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
