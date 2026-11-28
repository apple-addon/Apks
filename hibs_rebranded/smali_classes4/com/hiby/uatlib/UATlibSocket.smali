.class public Lcom/hiby/uatlib/UATlibSocket;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public btCmdSocket:Landroid/bluetooth/BluetoothSocket;

.field public btDataSocket:Landroid/bluetooth/BluetoothSocket;


# direct methods
.method public constructor <init>(Landroid/bluetooth/BluetoothSocket;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p1, v0}, Lcom/hiby/uatlib/UATlibSocket;->init(Landroid/bluetooth/BluetoothSocket;Landroid/bluetooth/BluetoothSocket;)V

    return-void
.end method

.method public constructor <init>(Landroid/bluetooth/BluetoothSocket;Landroid/bluetooth/BluetoothSocket;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/hiby/uatlib/UATlibSocket;->init(Landroid/bluetooth/BluetoothSocket;Landroid/bluetooth/BluetoothSocket;)V

    return-void
.end method


# virtual methods
.method public getCmdSocket()Landroid/bluetooth/BluetoothSocket;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibSocket;->btCmdSocket:Landroid/bluetooth/BluetoothSocket;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDataSocket()Landroid/bluetooth/BluetoothSocket;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibSocket;->btDataSocket:Landroid/bluetooth/BluetoothSocket;

    .line 2
    .line 3
    return-object v0
.end method

.method public init(Landroid/bluetooth/BluetoothSocket;Landroid/bluetooth/BluetoothSocket;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/uatlib/UATlibSocket;->btCmdSocket:Landroid/bluetooth/BluetoothSocket;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/hiby/uatlib/UATlibSocket;->btDataSocket:Landroid/bluetooth/BluetoothSocket;

    .line 4
    .line 5
    return-void
.end method
