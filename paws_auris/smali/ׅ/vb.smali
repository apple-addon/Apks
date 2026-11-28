.class public final Lׅ/vb;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/bluetooth/BluetoothProfile$ServiceListener;


# instance fields
.field public final synthetic A:Landroid/bluetooth/BluetoothAdapter;

.field public final synthetic B:Lׅ/p41;

.field public final synthetic А:Lׅ/j30;

.field public final synthetic В:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/p41;Lׅ/j30;Landroid/bluetooth/BluetoothAdapter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/vb;->В:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/vb;->B:Lׅ/p41;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/vb;->А:Lׅ/j30;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/vb;->A:Landroid/bluetooth/BluetoothAdapter;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onServiceConnected(ILandroid/bluetooth/BluetoothProfile;)V
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    iget-object v1, p0, Lׅ/vb;->A:Landroid/bluetooth/BluetoothAdapter;

    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    :try_start_0
    instance-of p1, p2, Landroid/bluetooth/BluetoothA2dp;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    sget-object p1, Lׅ/wb;->В:Lkotlin/Lazy;

    .line 11
    .line 12
    iget-object p1, p0, Lׅ/vb;->В:Landroid/content/Context;

    .line 13
    .line 14
    move-object v0, p2

    .line 15
    check-cast v0, Landroid/bluetooth/BluetoothA2dp;

    .line 16
    .line 17
    iget-object v2, p0, Lׅ/vb;->B:Lׅ/p41;

    .line 18
    .line 19
    iget-object v3, p0, Lׅ/vb;->А:Lׅ/j30;

    .line 20
    .line 21
    iget-object v3, v3, Lׅ/j30;->h:Lׅ/qi0;

    .line 22
    .line 23
    iget-boolean v3, v3, Lׅ/ih;->А:Z

    .line 24
    .line 25
    invoke-static {p1, v0, v2, v3}, Lׅ/wb;->В(Landroid/content/Context;Landroid/bluetooth/BluetoothA2dp;Lׅ/p41;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    :try_start_1
    const-string v0, "BTCodecParameters"

    .line 31
    .line 32
    const-string v2, "applyWithA2dp failed"

    .line 33
    .line 34
    invoke-static {v0, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 35
    .line 36
    .line 37
    invoke-static {v1, p2}, Lׅ/wb;->B(Landroid/bluetooth/BluetoothAdapter;Landroid/bluetooth/BluetoothProfile;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catchall_1
    move-exception p1

    .line 42
    invoke-static {v1, p2}, Lׅ/wb;->B(Landroid/bluetooth/BluetoothAdapter;Landroid/bluetooth/BluetoothProfile;)V

    .line 43
    .line 44
    .line 45
    throw p1

    .line 46
    :cond_0
    :goto_0
    invoke-static {v1, p2}, Lׅ/wb;->B(Landroid/bluetooth/BluetoothAdapter;Landroid/bluetooth/BluetoothProfile;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final onServiceDisconnected(I)V
    .locals 0

    .line 1
    return-void
.end method
