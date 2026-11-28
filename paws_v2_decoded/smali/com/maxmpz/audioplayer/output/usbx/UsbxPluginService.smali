.class public final Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;
.super Lׅ/jg0;
.source "_"


# instance fields
.field public final H:Lcom/maxmpz/widget/StateBus;

.field public K:Ljava/lang/String;

.field public x:Lׅ/k52;

.field public y:Z

.field public final Р:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/jg0;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 2
    .line 3
    .line 4
    const p2, 0x7f0d0033

    .line 5
    .line 6
    .line 7
    invoke-static {p1, p2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    iput-object p2, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->H:Lcom/maxmpz/widget/StateBus;

    .line 12
    .line 13
    const p2, 0x7f0d0034

    .line 14
    .line 15
    .line 16
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->Р:Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final B()I
    .locals 1

    .line 1
    const v0, 0x7f0205a9

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final X(IIILׅ/d51;)Z
    .locals 13

    .line 1
    move/from16 v7, p3

    .line 2
    .line 3
    const/16 v0, 0x13

    .line 4
    .line 5
    const/4 v11, 0x1

    .line 6
    const/4 v12, 0x0

    .line 7
    if-eq p1, v0, :cond_2

    .line 8
    .line 9
    const/16 v0, 0x14

    .line 10
    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    invoke-super/range {p0 .. p4}, Lׅ/jg0;->X(IIILׅ/d51;)Z

    .line 14
    .line 15
    .line 16
    return v12

    .line 17
    :cond_0
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    mul-float p1, p1, p1

    .line 22
    .line 23
    if-eqz v7, :cond_1

    .line 24
    .line 25
    const/16 v0, 0x5e0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/16 v0, 0xda0

    .line 29
    .line 30
    :goto_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->Р:Lcom/maxmpz/widget/MsgBus;

    .line 31
    .line 32
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    iget-object v2, p0, Lׅ/jg0;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 37
    .line 38
    const v3, 0x7f0d00e1

    .line 39
    .line 40
    .line 41
    invoke-interface {v1, v3, p1, v0, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return v11

    .line 45
    :cond_2
    const-string p1, "UsbxPluginService"

    .line 46
    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    const-string v1, "handleUsbxEndDeviceMeta sampleRate="

    .line 50
    .line 51
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v1, " sampleFmt="

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    new-instance v0, Lׅ/mz0;

    .line 73
    .line 74
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->y:Z

    .line 75
    .line 76
    const/4 v1, 0x0

    .line 77
    if-eqz p1, :cond_3

    .line 78
    .line 79
    iget-object p1, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->x:Lׅ/k52;

    .line 80
    .line 81
    if-eqz p1, :cond_3

    .line 82
    .line 83
    iget-object v2, p1, Lׅ/k52;->Х:Ljava/lang/Object;

    .line 84
    .line 85
    monitor-enter v2

    .line 86
    :try_start_0
    iget-object p1, p1, Lׅ/k52;->x:Landroid/hardware/usb/UsbDevice;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    .line 88
    monitor-exit v2

    .line 89
    if-eqz p1, :cond_3

    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    :cond_3
    move-object v2, v1

    .line 96
    goto :goto_1

    .line 97
    :catchall_0
    move-exception v0

    .line 98
    move-object p1, v0

    .line 99
    monitor-exit v2

    .line 100
    throw p1

    .line 101
    :goto_1
    invoke-static {v7}, Lׅ/yn1;->K(I)I

    .line 102
    .line 103
    .line 104
    move-result v8

    .line 105
    filled-new-array {p2}, [I

    .line 106
    .line 107
    .line 108
    move-result-object v9

    .line 109
    filled-new-array {v7}, [I

    .line 110
    .line 111
    .line 112
    move-result-object v10

    .line 113
    const/4 v1, 0x3

    .line 114
    const/4 v3, 0x0

    .line 115
    const/4 v4, 0x0

    .line 116
    const/4 v5, 0x0

    .line 117
    move v6, p2

    .line 118
    invoke-direct/range {v0 .. v10}, Lׅ/mz0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III[I[I)V

    .line 119
    .line 120
    .line 121
    iget-object p1, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->Р:Lcom/maxmpz/widget/MsgBus;

    .line 122
    .line 123
    const v1, 0x7f0d03d8

    .line 124
    .line 125
    .line 126
    const/4 v2, 0x3

    .line 127
    invoke-interface {p1, v1, v2, v12, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    return v11
.end method

.method public final x(I[BLׅ/d51;)Z
    .locals 3

    .line 1
    const/16 v0, 0x12

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne p1, v0, :cond_1

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    array-length p1, p2

    .line 9
    const/16 p3, 0x20

    .line 10
    .line 11
    if-le p1, p3, :cond_0

    .line 12
    .line 13
    new-instance p1, Ljava/lang/String;

    .line 14
    .line 15
    array-length v0, p2

    .line 16
    sub-int/2addr v0, p3

    .line 17
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 18
    .line 19
    invoke-direct {p1, p2, p3, v0, v2}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    iget-object p2, p0, Lׅ/jg0;->B:Landroid/content/Context;

    .line 25
    .line 26
    const p3, 0x7f0d0033

    .line 27
    .line 28
    .line 29
    invoke-static {p2, p3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    const p3, 0x7f0d0676

    .line 34
    .line 35
    .line 36
    invoke-interface {p2, p3, v1, v1, p1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_1
    invoke-super {p0, p1, p2, p3}, Lׅ/jg0;->x(I[BLׅ/d51;)Z

    .line 42
    .line 43
    .line 44
    return v1
.end method

.method public final А()I
    .locals 1

    .line 1
    const v0, 0x7f0205a8

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final Х(ILׅ/d51;)V
    .locals 3

    .line 1
    instance-of v0, p2, Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    check-cast p2, Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 7
    .line 8
    invoke-virtual {p2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p()Lׅ/pz0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v0, v0, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/jg0;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 15
    .line 16
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/16 v1, 0x10

    .line 21
    .line 22
    if-eq p1, v1, :cond_2

    .line 23
    .line 24
    const/16 v1, 0x13

    .line 25
    .line 26
    if-eq p1, v1, :cond_2

    .line 27
    .line 28
    const/16 p2, 0x14

    .line 29
    .line 30
    if-eq p1, p2, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->у()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_2
    invoke-virtual {p2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object p1, p1, Lׅ/m31;->Н:Lׅ/pz0;

    .line 42
    .line 43
    iget-object p1, p1, Lׅ/pz0;->x:Ljava/lang/String;

    .line 44
    .line 45
    if-eqz p1, :cond_4

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_3

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    const-string v1, "Unknown USB"

    .line 55
    .line 56
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_5

    .line 61
    .line 62
    :cond_4
    :goto_0
    const/4 p1, 0x0

    .line 63
    :cond_5
    iget-object v1, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->K:Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-nez v1, :cond_6

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->у()V

    .line 72
    .line 73
    .line 74
    :cond_6
    if-eqz v0, :cond_8

    .line 75
    .line 76
    if-eqz p1, :cond_8

    .line 77
    .line 78
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->y:Z

    .line 79
    .line 80
    if-nez v0, :cond_7

    .line 81
    .line 82
    new-instance v0, Lׅ/k52;

    .line 83
    .line 84
    iget-object v1, p0, Lׅ/jg0;->B:Landroid/content/Context;

    .line 85
    .line 86
    iget v2, p0, Lׅ/jg0;->A:I

    .line 87
    .line 88
    invoke-direct {v0, v1, p2, v2}, Lׅ/k52;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/processing/Pipeline2;I)V

    .line 89
    .line 90
    .line 91
    iput-object v0, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->x:Lׅ/k52;

    .line 92
    .line 93
    const/4 p2, 0x1

    .line 94
    iput-boolean p2, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->y:Z

    .line 95
    .line 96
    iput-object p1, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->K:Ljava/lang/String;

    .line 97
    .line 98
    :cond_7
    :goto_1
    return-void

    .line 99
    :cond_8
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->у()V

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public final у()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->x:Lׅ/k52;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    :try_start_0
    iget-object v3, v0, Lׅ/k52;->X:Landroid/hardware/usb/UsbDeviceConnection;

    .line 12
    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v3}, Landroid/hardware/usb/UsbDeviceConnection;->close()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v3

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    iput-object v2, v0, Lׅ/k52;->X:Landroid/hardware/usb/UsbDeviceConnection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :goto_1
    const-string v4, "UsbxService"

    .line 25
    .line 26
    const-string v5, ""

    .line 27
    .line 28
    invoke-static {v4, v5, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 29
    .line 30
    .line 31
    :goto_2
    iget-object v3, v0, Lׅ/k52;->y:Lׅ/sx1;

    .line 32
    .line 33
    iget-boolean v4, v3, Lׅ/sx1;->B:Z

    .line 34
    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    iput-boolean v1, v3, Lׅ/sx1;->B:Z

    .line 38
    .line 39
    iget-object v4, v3, Lׅ/sx1;->A:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v4, Landroid/content/Context;

    .line 42
    .line 43
    iget-object v3, v3, Lׅ/sx1;->K:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v3, Lׅ/j52;

    .line 46
    .line 47
    :try_start_1
    invoke-virtual {v4, v3}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 48
    .line 49
    .line 50
    goto :goto_3

    .line 51
    :catchall_1
    nop

    .line 52
    :cond_1
    :goto_3
    iget-object v0, v0, Lׅ/k52;->х:Lׅ/mm;

    .line 53
    .line 54
    iget-object v3, v0, Lׅ/mm;->x:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v3, Ljava/lang/String;

    .line 57
    .line 58
    if-eqz v3, :cond_2

    .line 59
    .line 60
    iget-object v3, v0, Lׅ/mm;->B:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v3, Landroid/content/Context;

    .line 63
    .line 64
    iget-object v4, v0, Lׅ/mm;->y:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v4, Lׅ/j52;

    .line 67
    .line 68
    :try_start_2
    invoke-virtual {v3, v4}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 69
    .line 70
    .line 71
    :catchall_2
    iput-object v2, v0, Lׅ/mm;->x:Ljava/lang/Object;

    .line 72
    .line 73
    :cond_2
    iput-object v2, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->x:Lׅ/k52;

    .line 74
    .line 75
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->y:Z

    .line 76
    .line 77
    iput-object v2, p0, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->K:Ljava/lang/String;

    .line 78
    .line 79
    :cond_3
    return-void
.end method
