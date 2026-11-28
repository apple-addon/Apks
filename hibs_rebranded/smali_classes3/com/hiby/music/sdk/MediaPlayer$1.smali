.class Lcom/hiby/music/sdk/MediaPlayer$1;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/sdk/MediaPlayer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "device"

    .line 6
    .line 7
    invoke-virtual {p2, v1}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Landroid/hardware/usb/UsbDevice;

    .line 12
    .line 13
    const-string v2, "android.hardware.usb.action.USB_DEVICE_ATTACHED"

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x1

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/hiby/music/sdk/Util;->checkAppProduct()Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    invoke-static {p1}, Lcom/hiby/music/sdk/Util;->isUsbLaunchEnable(Landroid/content/Context;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 36
    .line 37
    invoke-static {p1, v3}, Lcom/hiby/music/sdk/MediaPlayer;->access$602(Lcom/hiby/music/sdk/MediaPlayer;Z)Z

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 41
    .line 42
    invoke-static {p1, v1}, Lcom/hiby/music/sdk/MediaPlayer;->access$700(Lcom/hiby/music/sdk/MediaPlayer;Landroid/hardware/usb/UsbDevice;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$800(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-eqz p1, :cond_8

    .line 52
    .line 53
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 54
    .line 55
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$800(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-interface {p1, v3}, Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;->onState(Z)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_1

    .line 63
    .line 64
    :cond_1
    const-string p1, "android.hardware.usb.action.USB_DEVICE_DETACHED"

    .line 65
    .line 66
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    const/4 v2, 0x0

    .line 71
    if-eqz p1, :cond_3

    .line 72
    .line 73
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 74
    .line 75
    invoke-static {p1, v2}, Lcom/hiby/music/sdk/MediaPlayer;->access$602(Lcom/hiby/music/sdk/MediaPlayer;Z)Z

    .line 76
    .line 77
    .line 78
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    new-instance p2, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    const-string v0, "usb detached : "

    .line 88
    .line 89
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->usbDisconnected()V

    .line 111
    .line 112
    .line 113
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 114
    .line 115
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->notifyUsbHidDeviceDisconnected()V

    .line 116
    .line 117
    .line 118
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->updateRender()V

    .line 121
    .line 122
    .line 123
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 124
    .line 125
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->isPlaying()Z

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    if-eqz p1, :cond_2

    .line 130
    .line 131
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-virtual {p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->isUSbOnlyForHiby()Z

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    if-eqz p1, :cond_2

    .line 140
    .line 141
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 142
    .line 143
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->pause()V

    .line 144
    .line 145
    .line 146
    :cond_2
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 147
    .line 148
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$800(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    if-eqz p1, :cond_8

    .line 153
    .line 154
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 155
    .line 156
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$800(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-interface {p1, v2}, Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;->onState(Z)V

    .line 161
    .line 162
    .line 163
    goto/16 :goto_1

    .line 164
    .line 165
    :cond_3
    const-string p1, "com.hiby.music.sdk.SMART_USB_PREPARED"

    .line 166
    .line 167
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-eqz p1, :cond_8

    .line 172
    .line 173
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 174
    .line 175
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$900(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 176
    .line 177
    .line 178
    invoke-static {}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->isLHDCDevice()Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-eqz p1, :cond_4

    .line 183
    .line 184
    return-void

    .line 185
    :cond_4
    const-string p1, "usb_device_type"

    .line 186
    .line 187
    invoke-virtual {p2, p1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    new-instance v0, Ljava/lang/StringBuilder;

    .line 196
    .line 197
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 198
    .line 199
    .line 200
    const-string v1, "Mediaplayer ACTION_SMART_USB_PREPARED, type : "

    .line 201
    .line 202
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-virtual {p2, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    if-nez p1, :cond_5

    .line 216
    .line 217
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    invoke-virtual {p1}, Lcom/hiby/music/sdk/SmartAv;->native_resume()V

    .line 222
    .line 223
    .line 224
    return-void

    .line 225
    :cond_5
    const/4 p2, 0x2

    .line 226
    if-ne p1, p2, :cond_6

    .line 227
    .line 228
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 229
    .line 230
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$1000(Lcom/hiby/music/sdk/MediaPlayer;)Landroid/util/SparseArray;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    const/16 p2, 0xe6

    .line 235
    .line 236
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    check-cast p1, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 241
    .line 242
    goto :goto_0

    .line 243
    :cond_6
    if-ne p1, v3, :cond_7

    .line 244
    .line 245
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 246
    .line 247
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$1000(Lcom/hiby/music/sdk/MediaPlayer;)Landroid/util/SparseArray;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    const/16 p2, 0xe3

    .line 252
    .line 253
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    check-cast p1, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 258
    .line 259
    goto :goto_0

    .line 260
    :cond_7
    const/4 p1, 0x0

    .line 261
    :goto_0
    if-eqz p1, :cond_8

    .line 262
    .line 263
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 264
    .line 265
    .line 266
    move-result-object p2

    .line 267
    new-instance v0, Ljava/lang/StringBuilder;

    .line 268
    .line 269
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 270
    .line 271
    .line 272
    const-string v1, "targetRender "

    .line 273
    .line 274
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->displayName()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    const-string v1, ", devices "

    .line 285
    .line 286
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 290
    .line 291
    .line 292
    move-result v1

    .line 293
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    invoke-virtual {p2, v0}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 301
    .line 302
    .line 303
    iget-object p2, p0, Lcom/hiby/music/sdk/MediaPlayer$1;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 304
    .line 305
    invoke-virtual {p2, p1}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 306
    .line 307
    .line 308
    :cond_8
    :goto_1
    return-void
.end method
