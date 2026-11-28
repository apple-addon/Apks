.class public final Lׅ/w8;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static К:Z


# instance fields
.field public A:I

.field public B:J

.field public X:Z

.field public final x:Lׅ/v8;

.field public final y:Lׅ/u8;

.field public А:I

.field public final В:Lcom/maxmpz/audioplayer/Application;

.field public Х:J

.field public final у:Lׅ/q6;

.field public х:J


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/Application;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/w8;->В:Lcom/maxmpz/audioplayer/Application;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Lׅ/v8;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p0, p1, v1}, Lׅ/v8;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/w8;->x:Lׅ/v8;

    .line 17
    .line 18
    new-instance p1, Lׅ/u8;

    .line 19
    .line 20
    invoke-direct {p1, p0, v0}, Lׅ/u8;-><init>(Lׅ/w8;Lׅ/v8;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lׅ/w8;->y:Lׅ/u8;

    .line 24
    .line 25
    new-instance p1, Lׅ/q6;

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    invoke-direct {p1, v0, p0}, Lׅ/q6;-><init>(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lׅ/w8;->у:Lׅ/q6;

    .line 32
    .line 33
    return-void
.end method

.method public static А(I)I
    .locals 5

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/32 v2, 0xea60

    .line 6
    .line 7
    .line 8
    cmp-long v4, v0, v2

    .line 9
    .line 10
    if-lez v4, :cond_0

    .line 11
    .line 12
    return p0

    .line 13
    :cond_0
    const/16 p0, 0x2710

    .line 14
    .line 15
    return p0
.end method

.method public static final В(Lׅ/w8;Ljava/lang/String;)V
    .locals 10

    .line 1
    invoke-virtual {p0, p1}, Lׅ/w8;->B(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-static {v2}, Lׅ/w8;->А(I)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    sget-object v4, Lׅ/p20;->Q0:Lׅ/mt1;

    .line 18
    .line 19
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 20
    .line 21
    const/16 v5, 0x3e8

    .line 22
    .line 23
    if-eqz v4, :cond_1

    .line 24
    .line 25
    const/16 v6, 0x1f4

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/16 v6, 0x3e8

    .line 29
    .line 30
    :goto_0
    add-int/2addr v6, v3

    .line 31
    if-eqz v4, :cond_2

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    const/16 v5, 0x2ee0

    .line 35
    .line 36
    :goto_1
    add-int/2addr v5, v3

    .line 37
    iget-wide v3, p0, Lׅ/w8;->B:J

    .line 38
    .line 39
    const-wide/16 v7, 0x0

    .line 40
    .line 41
    cmp-long v9, v3, v7

    .line 42
    .line 43
    if-eqz v9, :cond_4

    .line 44
    .line 45
    sub-long v3, v0, v3

    .line 46
    .line 47
    int-to-long v7, v5

    .line 48
    cmp-long v9, v3, v7

    .line 49
    .line 50
    if-gtz v9, :cond_4

    .line 51
    .line 52
    iget v3, p0, Lׅ/w8;->А:I

    .line 53
    .line 54
    const/4 v4, 0x2

    .line 55
    if-ge v3, v4, :cond_3

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_3
    const/16 v2, 0x8

    .line 59
    .line 60
    invoke-virtual {p0, p1, v5, v2}, Lׅ/w8;->Х(Ljava/lang/String;II)V

    .line 61
    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    :goto_2
    iget v3, p0, Lׅ/w8;->А:I

    .line 65
    .line 66
    add-int/lit8 v3, v3, 0x1

    .line 67
    .line 68
    iput v3, p0, Lׅ/w8;->А:I

    .line 69
    .line 70
    invoke-virtual {p0, p1, v6, v2}, Lׅ/w8;->Х(Ljava/lang/String;II)V

    .line 71
    .line 72
    .line 73
    :goto_3
    iput-wide v0, p0, Lׅ/w8;->B:J

    .line 74
    .line 75
    return-void
.end method


# virtual methods
.method public final A(Landroid/content/Intent;)V
    .locals 13

    .line 1
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v1}, Lׅ/w8;->А(I)I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    sget v3, Lׅ/fk1;->Х:I

    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    add-int/2addr v3, v4

    .line 14
    sput v3, Lׅ/fk1;->Х:I

    .line 15
    .line 16
    const-string v3, "android.intent.action.MEDIA_MOUNTED"

    .line 17
    .line 18
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    const/16 v5, 0x11

    .line 23
    .line 24
    iget-object v6, p0, Lׅ/w8;->x:Lׅ/v8;

    .line 25
    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    iput-boolean v4, p0, Lׅ/w8;->X:Z

    .line 29
    .line 30
    sget-object p1, Lׅ/p20;->P0:Lׅ/mt1;

    .line 31
    .line 32
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 33
    .line 34
    if-eqz p1, :cond_6

    .line 35
    .line 36
    sget-object p1, Lׅ/p20;->S0:Lׅ/mt1;

    .line 37
    .line 38
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 39
    .line 40
    if-eqz p1, :cond_6

    .line 41
    .line 42
    invoke-virtual {v6, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 43
    .line 44
    .line 45
    const-string p1, "media mounted"

    .line 46
    .line 47
    invoke-virtual {v6, v4, v5, v1, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1, v4}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 52
    .line 53
    .line 54
    int-to-long v0, v2

    .line 55
    invoke-virtual {v6, p1, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_0
    const-string v3, "android.hardware.usb.action.USB_STATE"

    .line 60
    .line 61
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_6

    .line 66
    .line 67
    const-string v0, "connected"

    .line 68
    .line 69
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    const-string v3, "mtp"

    .line 74
    .line 75
    if-nez v0, :cond_5

    .line 76
    .line 77
    const-string v0, "host_connected"

    .line 78
    .line 79
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-nez v0, :cond_5

    .line 84
    .line 85
    invoke-virtual {p1, v3, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_2

    .line 90
    .line 91
    iget-boolean p1, p0, Lׅ/w8;->X:Z

    .line 92
    .line 93
    if-eqz p1, :cond_1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_1
    const/4 p1, 0x0

    .line 97
    goto :goto_1

    .line 98
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 99
    :goto_1
    if-nez p1, :cond_3

    .line 100
    .line 101
    sget-object v0, Lׅ/p20;->w0:Lׅ/mt1;

    .line 102
    .line 103
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 104
    .line 105
    if-eqz v0, :cond_3

    .line 106
    .line 107
    const v0, 0x7f0d015b

    .line 108
    .line 109
    .line 110
    iget-object v3, p0, Lׅ/w8;->В:Lcom/maxmpz/audioplayer/Application;

    .line 111
    .line 112
    invoke-static {v3, v0}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    const v7, 0x7f0d035f

    .line 117
    .line 118
    .line 119
    invoke-interface {v0, v7}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Ljava/util/List;

    .line 124
    .line 125
    if-eqz v0, :cond_3

    .line 126
    .line 127
    const-string v7, "com.google.android.projection.gearhead"

    .line 128
    .line 129
    invoke-interface {v0, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-eqz v0, :cond_3

    .line 134
    .line 135
    const-string v0, "PAUSE"

    .line 136
    .line 137
    const-string v7, "pause_on_headset USB disconnection/AA"

    .line 138
    .line 139
    const-string v8, "AppScannerSupport"

    .line 140
    .line 141
    invoke-static {v4, v8, v0, v7}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    const v0, 0x7f0d0034

    .line 145
    .line 146
    .line 147
    invoke-static {v3, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    const/16 v11, 0x10

    .line 152
    .line 153
    const-string v12, "AppScannerSupport"

    .line 154
    .line 155
    const/4 v8, 0x0

    .line 156
    const v9, 0x7f0d00cc

    .line 157
    .line 158
    .line 159
    const/4 v10, 0x0

    .line 160
    invoke-interface/range {v7 .. v12}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    :cond_3
    if-eqz p1, :cond_4

    .line 164
    .line 165
    sget-object p1, Lׅ/p20;->P0:Lׅ/mt1;

    .line 166
    .line 167
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 168
    .line 169
    if-eqz p1, :cond_4

    .line 170
    .line 171
    sget-object p1, Lׅ/p20;->S0:Lׅ/mt1;

    .line 172
    .line 173
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 174
    .line 175
    if-eqz p1, :cond_4

    .line 176
    .line 177
    invoke-virtual {v6, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 178
    .line 179
    .line 180
    const-string p1, "usb disconnected"

    .line 181
    .line 182
    invoke-virtual {v6, v4, v5, v1, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-virtual {p1, v4}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 187
    .line 188
    .line 189
    int-to-long v2, v2

    .line 190
    invoke-virtual {v6, p1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 191
    .line 192
    .line 193
    :cond_4
    iput-boolean v1, p0, Lׅ/w8;->X:Z

    .line 194
    .line 195
    return-void

    .line 196
    :cond_5
    invoke-virtual {p1, v3, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    iput-boolean p1, p0, Lׅ/w8;->X:Z

    .line 201
    .line 202
    :cond_6
    return-void
.end method

.method public final B(Ljava/lang/String;)Z
    .locals 9

    .line 1
    iget v0, p0, Lׅ/w8;->A:I

    .line 2
    .line 3
    const-string v1, " cause="

    .line 4
    .line 5
    const-string v2, "AppScannerSupport"

    .line 6
    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    new-instance v3, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v4, "ignoring scan request as disableScanRequestCount="

    .line 12
    .line 13
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 39
    .line 40
    .line 41
    move-result-wide v3

    .line 42
    iget-wide v5, p0, Lׅ/w8;->Х:J

    .line 43
    .line 44
    sub-long v5, v3, v5

    .line 45
    .line 46
    const-wide/16 v7, 0xbb8

    .line 47
    .line 48
    cmp-long v0, v5, v7

    .line 49
    .line 50
    if-gez v0, :cond_2

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    sget-wide v5, Lׅ/fk1;->x:J

    .line 54
    .line 55
    sub-long v5, v3, v5

    .line 56
    .line 57
    const-wide/16 v7, 0x2af8

    .line 58
    .line 59
    cmp-long v0, v5, v7

    .line 60
    .line 61
    if-gez v0, :cond_3

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    iget-wide v5, p0, Lׅ/w8;->х:J

    .line 65
    .line 66
    sub-long/2addr v3, v5

    .line 67
    const-wide/16 v5, 0x1388

    .line 68
    .line 69
    cmp-long v0, v3, v5

    .line 70
    .line 71
    if-gez v0, :cond_4

    .line 72
    .line 73
    new-instance v0, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    const-string v5, "ignoring scan request as deltaTime="

    .line 76
    .line 77
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    :goto_0
    iget-object p1, p0, Lׅ/w8;->x:Lׅ/v8;

    .line 97
    .line 98
    const/4 v0, 0x1

    .line 99
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 100
    .line 101
    .line 102
    return v0

    .line 103
    :cond_4
    const/4 p1, 0x0

    .line 104
    return p1
.end method

.method public final Х(Ljava/lang/String;II)V
    .locals 4

    .line 1
    sget-object v0, Lׅ/p20;->P0:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lׅ/p20;->T0:Lׅ/mt1;

    .line 8
    .line 9
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/w8;->x:Lׅ/v8;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 17
    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {v2}, Lׅ/w8;->А(I)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    or-int/lit8 p3, p3, 0x11

    .line 25
    .line 26
    invoke-virtual {v0, v1, p3, v2, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, v1}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 31
    .line 32
    .line 33
    add-int/2addr v3, p2

    .line 34
    int-to-long p2, v3

    .line 35
    invoke-virtual {v0, p1, p2, p3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public final х()V
    .locals 6

    .line 1
    sget-boolean v0, Lׅ/w8;->К:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    sput-boolean v0, Lׅ/w8;->К:Z

    .line 8
    .line 9
    const-class v1, Lcom/maxmpz/app/base/BaseApplication;

    .line 10
    .line 11
    iget-object v2, p0, Lׅ/w8;->В:Lcom/maxmpz/audioplayer/Application;

    .line 12
    .line 13
    invoke-static {v2, v1}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/maxmpz/app/base/BaseApplication;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/maxmpz/app/base/BaseApplication;->O()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-static {v1}, Lcom/maxmpz/app/base/BaseApplication;->О(Landroid/content/Context;)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    const/4 v5, 0x0

    .line 28
    if-eq v3, v4, :cond_2

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/maxmpz/app/base/BaseApplication;->O()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    const/16 v3, 0x31b

    .line 35
    .line 36
    if-ge v1, v3, :cond_1

    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v1, 0x0

    .line 41
    :goto_0
    const-string v3, "version change"

    .line 42
    .line 43
    invoke-static {v2, v3, v1}, Lcom/maxmpz/milk/scanner/MilkScanService;->B(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 44
    .line 45
    .line 46
    :cond_2
    const-string v1, "initial scan"

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Lׅ/w8;->B(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_3

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    sget-object v2, Lׅ/p20;->R0:Lׅ/mt1;

    .line 56
    .line 57
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 58
    .line 59
    if-eqz v2, :cond_5

    .line 60
    .line 61
    sget-object v2, Lׅ/p20;->P0:Lׅ/mt1;

    .line 62
    .line 63
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 64
    .line 65
    if-nez v2, :cond_4

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    iget-object v2, p0, Lׅ/w8;->x:Lׅ/v8;

    .line 69
    .line 70
    invoke-virtual {v2, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 71
    .line 72
    .line 73
    const/16 v3, 0x7d0

    .line 74
    .line 75
    invoke-static {v3}, Lׅ/w8;->А(I)I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    invoke-virtual {v2, v0, v5, v5, v1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v1, v0}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 84
    .line 85
    .line 86
    int-to-long v3, v3

    .line 87
    invoke-virtual {v2, v1, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 88
    .line 89
    .line 90
    :cond_5
    :goto_1
    return-void
.end method
