.class public final Lׅ/j52;
.super Landroid/content/BroadcastReceiver;
.source "_"


# instance fields
.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/j52;->В:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/j52;->B:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget v2, v0, Lׅ/j52;->В:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const-string v2, "android.hardware.usb.action.USB_DEVICE_DETACHED"

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    const/16 v3, 0x21

    .line 25
    .line 26
    const-string v4, "device"

    .line 27
    .line 28
    if-lt v2, v3, :cond_0

    .line 29
    .line 30
    const-class v2, Landroid/hardware/usb/UsbDevice;

    .line 31
    .line 32
    invoke-virtual {v1, v4, v2}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Landroid/hardware/usb/UsbDevice;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v1, v4}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Landroid/hardware/usb/UsbDevice;

    .line 44
    .line 45
    :goto_0
    if-eqz v1, :cond_1

    .line 46
    .line 47
    iget-object v2, v0, Lׅ/j52;->B:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v2, Lׅ/mm;

    .line 50
    .line 51
    invoke-virtual {v1}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    iget-object v4, v2, Lׅ/mm;->x:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v4, Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_1

    .line 64
    .line 65
    iget-object v3, v2, Lׅ/mm;->X:Ljava/lang/Object;

    .line 66
    .line 67
    move-object v4, v3

    .line 68
    check-cast v4, Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 69
    .line 70
    iget-object v3, v4, Lcom/maxmpz/audioplayer/processing/Pipeline2;->h:Lׅ/pz0;

    .line 71
    .line 72
    iget-object v3, v3, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 73
    .line 74
    iget v5, v3, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 75
    .line 76
    const/4 v10, 0x0

    .line 77
    const/4 v11, 0x0

    .line 78
    const/4 v6, 0x1

    .line 79
    const/4 v7, 0x0

    .line 80
    const/4 v8, 0x1

    .line 81
    const/4 v9, 0x0

    .line 82
    invoke-virtual/range {v4 .. v11}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->В(IIIIIII)Z

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1}, Landroid/hardware/usb/UsbDevice;->getProductName()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v16

    .line 89
    const/16 v17, 0x0

    .line 90
    .line 91
    const/16 v18, 0x1

    .line 92
    .line 93
    const/4 v13, 0x1

    .line 94
    const/4 v14, 0x3

    .line 95
    const-string v15, "UsbAudioLifecycleManager"

    .line 96
    .line 97
    move-object/from16 v12, p1

    .line 98
    .line 99
    invoke-static/range {v12 .. v18}, Lׅ/ra0;->р(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 100
    .line 101
    .line 102
    iget-object v1, v2, Lׅ/mm;->x:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v1, Ljava/lang/String;

    .line 105
    .line 106
    if-eqz v1, :cond_1

    .line 107
    .line 108
    iget-object v1, v2, Lׅ/mm;->B:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v1, Landroid/content/Context;

    .line 111
    .line 112
    iget-object v3, v2, Lׅ/mm;->y:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v3, Lׅ/j52;

    .line 115
    .line 116
    :try_start_0
    invoke-virtual {v1, v3}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 117
    .line 118
    .line 119
    :catchall_0
    const/4 v1, 0x0

    .line 120
    iput-object v1, v2, Lׅ/mm;->x:Ljava/lang/Object;

    .line 121
    .line 122
    :cond_1
    return-void

    .line 123
    :pswitch_0
    iget-object v2, v0, Lׅ/j52;->B:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v2, Lׅ/sx1;

    .line 126
    .line 127
    iget-object v3, v2, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v3, Lׅ/e11;

    .line 130
    .line 131
    const-string v4, "com.maxmpz.audioplayer.USB_PERMISSION"

    .line 132
    .line 133
    invoke-virtual {v1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v4

    .line 141
    if-eqz v4, :cond_4

    .line 142
    .line 143
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 144
    .line 145
    const/16 v5, 0x21

    .line 146
    .line 147
    const-string v6, "device"

    .line 148
    .line 149
    if-lt v4, v5, :cond_2

    .line 150
    .line 151
    const-class v4, Landroid/hardware/usb/UsbDevice;

    .line 152
    .line 153
    invoke-virtual {v1, v6, v4}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    check-cast v4, Landroid/hardware/usb/UsbDevice;

    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_2
    invoke-virtual {v1, v6}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    check-cast v4, Landroid/hardware/usb/UsbDevice;

    .line 165
    .line 166
    :goto_1
    const-string v5, "permission"

    .line 167
    .line 168
    const/4 v6, 0x0

    .line 169
    invoke-virtual {v1, v5, v6}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    if-eqz v1, :cond_3

    .line 174
    .line 175
    if-eqz v4, :cond_3

    .line 176
    .line 177
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 178
    .line 179
    invoke-virtual {v3, v4, v1}, Lׅ/e11;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_3
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 184
    .line 185
    invoke-virtual {v3, v4, v1}, Lׅ/e11;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    :goto_2
    iget-boolean v1, v2, Lׅ/sx1;->B:Z

    .line 189
    .line 190
    if-eqz v1, :cond_4

    .line 191
    .line 192
    iput-boolean v6, v2, Lׅ/sx1;->B:Z

    .line 193
    .line 194
    iget-object v1, v2, Lׅ/sx1;->A:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast v1, Landroid/content/Context;

    .line 197
    .line 198
    iget-object v2, v2, Lׅ/sx1;->K:Ljava/lang/Object;

    .line 199
    .line 200
    check-cast v2, Lׅ/j52;

    .line 201
    .line 202
    :try_start_1
    invoke-virtual {v1, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 203
    .line 204
    .line 205
    :catchall_1
    :cond_4
    return-void

    .line 206
    nop

    .line 207
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
