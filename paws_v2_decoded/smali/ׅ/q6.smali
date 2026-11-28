.class public final Lׅ/q6;
.super Landroid/content/BroadcastReceiver;
.source "_"


# instance fields
.field public final B:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/q6;->В:I

    iput-object p2, p0, Lׅ/q6;->B:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/ju;Lׅ/aw1;)V
    .locals 0

    const/4 p1, 0x5

    iput p1, p0, Lׅ/q6;->В:I

    iput-object p2, p0, Lׅ/q6;->B:Ljava/lang/Object;

    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/z01;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Lׅ/q6;->В:I

    .line 2
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    iput-object p1, p0, Lׅ/q6;->B:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 4

    .line 1
    iget p1, p0, Lׅ/q6;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string p1, "volume"

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-static {}, Lׅ/ju;->X()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    if-ltz p1, :cond_2

    .line 24
    .line 25
    const/16 v0, 0x2711

    .line 26
    .line 27
    if-ge p1, v0, :cond_2

    .line 28
    .line 29
    iget-object v0, p0, Lׅ/q6;->B:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, Lׅ/aw1;

    .line 32
    .line 33
    invoke-virtual {v0, p2, p1}, Lׅ/of;->К(Landroid/content/Intent;I)V

    .line 34
    .line 35
    .line 36
    :cond_2
    :goto_0
    return-void

    .line 37
    :pswitch_0
    iget-object p1, p0, Lׅ/q6;->B:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p1, Lׅ/pb1;

    .line 40
    .line 41
    invoke-virtual {p1}, Lׅ/pb1;->В()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_1
    iget-object p1, p0, Lׅ/q6;->B:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, Lׅ/z01;

    .line 48
    .line 49
    iget-object v0, p1, Lׅ/z01;->H:Lׅ/d11;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    :try_start_0
    const-string v2, "device"

    .line 53
    .line 54
    invoke-virtual {p2, v2}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    instance-of v2, p2, Landroid/hardware/usb/UsbDevice;

    .line 59
    .line 60
    if-eqz v2, :cond_3

    .line 61
    .line 62
    check-cast p2, Landroid/hardware/usb/UsbDevice;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :catchall_0
    move-exception p2

    .line 66
    goto :goto_3

    .line 67
    :cond_3
    move-object p2, v1

    .line 68
    :goto_1
    if-eqz p2, :cond_4

    .line 69
    .line 70
    invoke-virtual {p2}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    goto :goto_4

    .line 75
    :cond_4
    :goto_2
    move-object p2, v1

    .line 76
    goto :goto_4

    .line 77
    :goto_3
    const-string v2, "PSRouterUsbDetachReceiver"

    .line 78
    .line 79
    const-string v3, ""

    .line 80
    .line 81
    invoke-static {v2, v3, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :goto_4
    iget-object v2, v0, Lׅ/d11;->A:Ljava/lang/String;

    .line 86
    .line 87
    if-eqz v2, :cond_6

    .line 88
    .line 89
    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    if-nez p2, :cond_5

    .line 94
    .line 95
    goto :goto_5

    .line 96
    :cond_5
    iget-object p2, v0, Lׅ/d11;->A:Ljava/lang/String;

    .line 97
    .line 98
    new-instance v2, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    const-string v3, "onUsbDeviceDetached failedDevicePath=>null was="

    .line 101
    .line 102
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    const-string v2, "PSRouterUsbExclusiveLock"

    .line 113
    .line 114
    invoke-static {v2, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    iput-object v1, v0, Lׅ/d11;->A:Ljava/lang/String;

    .line 118
    .line 119
    :cond_6
    :goto_5
    iget p2, p1, Lׅ/z01;->р:I

    .line 120
    .line 121
    const/4 v0, 0x3

    .line 122
    if-eq p2, v0, :cond_7

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :cond_7
    iget-object p2, p1, Lׅ/z01;->у:Lׅ/v8;

    .line 126
    .line 127
    const/4 v0, 0x1

    .line 128
    invoke-virtual {p2, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 129
    .line 130
    .line 131
    iget-object p1, p1, Lׅ/z01;->у:Lׅ/v8;

    .line 132
    .line 133
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 134
    .line 135
    .line 136
    :goto_6
    return-void

    .line 137
    :pswitch_2
    iget-object p1, p0, Lׅ/q6;->B:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 140
    .line 141
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 142
    .line 143
    .line 144
    move-result p2

    .line 145
    if-nez p2, :cond_9

    .line 146
    .line 147
    iget p2, p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->n:I

    .line 148
    .line 149
    add-int/lit8 v0, p2, 0x1

    .line 150
    .line 151
    iput v0, p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->n:I

    .line 152
    .line 153
    const/4 v0, 0x3

    .line 154
    if-lt p2, v0, :cond_9

    .line 155
    .line 156
    const/4 p2, 0x0

    .line 157
    const/4 v0, 0x0

    .line 158
    :goto_7
    iget-object v1, p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->F:Lׅ/u92;

    .line 159
    .line 160
    iget-object v1, v1, Lׅ/u92;->x:Landroid/util/SparseArray;

    .line 161
    .line 162
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    if-ge v0, v1, :cond_9

    .line 167
    .line 168
    iget-object v1, p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->F:Lׅ/u92;

    .line 169
    .line 170
    iget-object v1, v1, Lׅ/u92;->x:Landroid/util/SparseArray;

    .line 171
    .line 172
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    check-cast v1, Lׅ/t92;

    .line 177
    .line 178
    if-eqz v1, :cond_8

    .line 179
    .line 180
    iget-object v2, p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->F:Lׅ/u92;

    .line 181
    .line 182
    iget-object v2, v2, Lׅ/u92;->x:Landroid/util/SparseArray;

    .line 183
    .line 184
    invoke-virtual {v2, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    invoke-virtual {p1, v2, v1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->updateWidgetInFragment(ILׅ/t92;Z)V

    .line 189
    .line 190
    .line 191
    :cond_8
    add-int/lit8 v0, v0, 0x1

    .line 192
    .line 193
    goto :goto_7

    .line 194
    :cond_9
    return-void

    .line 195
    :pswitch_3
    iget-object p1, p0, Lׅ/q6;->B:Ljava/lang/Object;

    .line 196
    .line 197
    check-cast p1, Lׅ/w8;

    .line 198
    .line 199
    const-string p2, "system media finished"

    .line 200
    .line 201
    invoke-static {p1, p2}, Lׅ/w8;->В(Lׅ/w8;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :pswitch_4
    iget-object p1, p0, Lׅ/q6;->B:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast p1, Lׅ/r6;

    .line 208
    .line 209
    invoke-virtual {p1}, Lׅ/r6;->х()V

    .line 210
    .line 211
    .line 212
    return-void

    .line 213
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
