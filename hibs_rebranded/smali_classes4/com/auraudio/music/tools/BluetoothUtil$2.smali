.class Lcom/auraudio/music/tools/BluetoothUtil$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/bluetooth/BluetoothProfile$ServiceListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/BluetoothUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/BluetoothUtil;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/BluetoothUtil;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/BluetoothUtil$2;->this$0:Lcom/auraudio/music/tools/BluetoothUtil;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onServiceConnected(ILandroid/bluetooth/BluetoothProfile;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/tools/BluetoothUtil$2;->this$0:Lcom/auraudio/music/tools/BluetoothUtil;

    .line 5
    .line 6
    check-cast p2, Landroid/bluetooth/BluetoothHeadset;

    .line 7
    .line 8
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/BluetoothUtil;->access$102(Lcom/auraudio/music/tools/BluetoothUtil;Landroid/bluetooth/BluetoothHeadset;)Landroid/bluetooth/BluetoothHeadset;

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onServiceDisconnected(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/tools/BluetoothUtil$2;->this$0:Lcom/auraudio/music/tools/BluetoothUtil;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/BluetoothUtil;->access$102(Lcom/auraudio/music/tools/BluetoothUtil;Landroid/bluetooth/BluetoothHeadset;)Landroid/bluetooth/BluetoothHeadset;

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
