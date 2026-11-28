.class public final Lׅ/pb;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/bluetooth/BluetoothProfile$ServiceListener;


# instance fields
.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/pb;->В:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/pb;->B:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final В(I)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final onServiceConnected(ILandroid/bluetooth/BluetoothProfile;)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/pb;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    instance-of p1, p2, Landroid/bluetooth/BluetoothA2dp;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iget-object p1, p0, Lׅ/pb;->B:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p1, Lׅ/q31;

    .line 16
    .line 17
    iget-object v0, p1, Lׅ/q31;->А:Ljava/lang/Object;

    .line 18
    .line 19
    monitor-enter v0

    .line 20
    :try_start_0
    iget v1, p1, Lׅ/q31;->х:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    if-eq v1, v2, :cond_0

    .line 24
    .line 25
    monitor-exit v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    :try_start_1
    check-cast p2, Landroid/bluetooth/BluetoothA2dp;

    .line 28
    .line 29
    iput-object p2, p1, Lׅ/q31;->A:Landroid/bluetooth/BluetoothA2dp;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    .line 31
    monitor-exit v0

    .line 32
    iget-object p1, p0, Lׅ/pb;->B:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, Lׅ/q31;

    .line 35
    .line 36
    iget-object p1, p1, Lׅ/q31;->В:Landroid/content/ServiceConnection;

    .line 37
    .line 38
    const/4 p2, 0x0

    .line 39
    invoke-interface {p1, p2, p2}, Landroid/content/ServiceConnection;->onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    monitor-exit v0

    .line 45
    throw p1

    .line 46
    :cond_1
    :goto_0
    return-void

    .line 47
    :pswitch_0
    iget-object v0, p0, Lׅ/pb;->B:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v0, Lׅ/g7;

    .line 50
    .line 51
    :try_start_2
    iget-object v1, v0, Lׅ/g7;->A:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v1, Landroid/content/Context;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    .line 55
    if-nez v1, :cond_2

    .line 56
    .line 57
    if-eqz p2, :cond_4

    .line 58
    .line 59
    :goto_1
    invoke-static {p2}, Lׅ/g7;->j(Landroid/bluetooth/BluetoothProfile;)V

    .line 60
    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_2
    if-eqz p2, :cond_3

    .line 64
    .line 65
    const/4 v2, 0x2

    .line 66
    if-ne p1, v2, :cond_3

    .line 67
    .line 68
    :try_start_3
    invoke-static {v0, v1, p2}, Lׅ/g7;->A(Lׅ/g7;Landroid/content/Context;Landroid/bluetooth/BluetoothProfile;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :catchall_1
    move-exception p1

    .line 73
    goto :goto_4

    .line 74
    :cond_3
    :goto_2
    if-eqz p2, :cond_4

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_4
    :goto_3
    return-void

    .line 78
    :goto_4
    if-eqz p2, :cond_5

    .line 79
    .line 80
    invoke-static {p2}, Lׅ/g7;->j(Landroid/bluetooth/BluetoothProfile;)V

    .line 81
    .line 82
    .line 83
    :cond_5
    throw p1

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onServiceDisconnected(I)V
    .locals 1

    .line 1
    iget p1, p0, Lׅ/pb;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/pb;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lׅ/q31;

    .line 9
    .line 10
    invoke-virtual {p1}, Lׅ/q31;->destroy()V

    .line 11
    .line 12
    .line 13
    iget-object p1, p1, Lׅ/q31;->В:Landroid/content/ServiceConnection;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-interface {p1, v0}, Landroid/content/ServiceConnection;->onServiceDisconnected(Landroid/content/ComponentName;)V

    .line 17
    .line 18
    .line 19
    :pswitch_0
    return-void

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
