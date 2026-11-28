.class Lcom/hiby/uatlib/UATlib$serviceMessageHandler;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/uatlib/UATlib;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "serviceMessageHandler"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/uatlib/UATlib;


# direct methods
.method public constructor <init>(Lcom/hiby/uatlib/UATlib;Landroid/os/Looper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/uatlib/UATlib$serviceMessageHandler;->this$0:Lcom/hiby/uatlib/UATlib;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 5

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/uatlib/UATlib$UATlibMassage;->convert(I)Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/hiby/uatlib/UATlib$11;->$SwitchMap$com$hiby$uatlib$UATlib$UATlibMassage:[I

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    aget v0, v1, v0

    .line 14
    .line 15
    const-class v1, Lcom/hiby/uatlib/UATlibDevice;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    packed-switch v0, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_1

    .line 25
    .line 26
    :pswitch_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p1, Lcom/hiby/uatlib/UATlibSocket;

    .line 29
    .line 30
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v3, "DeviceDisconnected Message"

    .line 35
    .line 36
    invoke-static {v0, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    if-eqz p1, :cond_3

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/hiby/uatlib/UATlibSocket;->getCmdSocket()Landroid/bluetooth/BluetoothSocket;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1}, Lcom/hiby/uatlib/UATlibSocket;->getCmdSocket()Landroid/bluetooth/BluetoothSocket;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    const-string v4, "DeviceDisconnected"

    .line 54
    .line 55
    invoke-static {v3, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    const-wide/16 v3, 0x0

    .line 59
    .line 60
    invoke-static {v3, v4}, Lcom/hiby/uatlib/UATlib;->access$702(J)J

    .line 61
    .line 62
    .line 63
    invoke-static {v2}, Lcom/hiby/uatlib/UATlib;->access$802(Z)Z

    .line 64
    .line 65
    .line 66
    sget-object v3, Lcom/hiby/uatlib/UATlib$UATlibStatus;->Disconnected:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 67
    .line 68
    invoke-static {v3}, Lcom/hiby/uatlib/UATlib;->access$302(Lcom/hiby/uatlib/UATlib$UATlibStatus;)Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 69
    .line 70
    .line 71
    new-instance v3, Landroid/os/Bundle;

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-direct {v3, v1}, Landroid/os/Bundle;-><init>(Ljava/lang/ClassLoader;)V

    .line 78
    .line 79
    .line 80
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->BTDevice:Lcom/hiby/uatlib/UATlib$Keys;

    .line 81
    .line 82
    iget-object v1, v1, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$500()Lcom/hiby/uatlib/UATlibDevice;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-virtual {v3, v1, v4}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 89
    .line 90
    .line 91
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->StreamState:Lcom/hiby/uatlib/UATlib$Keys;

    .line 92
    .line 93
    iget-object v1, v1, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-virtual {v3, v1, v4}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 100
    .line 101
    .line 102
    iget-object v1, p0, Lcom/hiby/uatlib/UATlib$serviceMessageHandler;->this$0:Lcom/hiby/uatlib/UATlib;

    .line 103
    .line 104
    sget-object v4, Lcom/hiby/uatlib/UATlib$Events;->StatusChanged:Lcom/hiby/uatlib/UATlib$Events;

    .line 105
    .line 106
    invoke-static {v1, v4, v3, v2}, Lcom/hiby/uatlib/UATlib;->access$600(Lcom/hiby/uatlib/UATlib;Lcom/hiby/uatlib/UATlib$Events;Landroid/os/Bundle;Z)V

    .line 107
    .line 108
    .line 109
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v1}, Lcom/hiby/uatlib/UATlibJNI;->done()V

    .line 114
    .line 115
    .line 116
    if-eqz v0, :cond_0

    .line 117
    .line 118
    :try_start_0
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :catch_0
    move-exception v0

    .line 123
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 124
    .line 125
    .line 126
    :cond_0
    :goto_0
    if-eqz p1, :cond_3

    .line 127
    .line 128
    :try_start_1
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :catch_1
    move-exception p1

    .line 133
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 134
    .line 135
    .line 136
    goto :goto_1

    .line 137
    :pswitch_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast p1, Lcom/hiby/uatlib/UATlibSocket;

    .line 140
    .line 141
    invoke-virtual {p1}, Lcom/hiby/uatlib/UATlibSocket;->getCmdSocket()Landroid/bluetooth/BluetoothSocket;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {p1}, Lcom/hiby/uatlib/UATlibSocket;->getDataSocket()Landroid/bluetooth/BluetoothSocket;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$500()Lcom/hiby/uatlib/UATlibDevice;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    if-eqz v3, :cond_1

    .line 154
    .line 155
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$500()Lcom/hiby/uatlib/UATlibDevice;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    invoke-virtual {v3}, Lcom/hiby/uatlib/UATlibDevice;->getBTAddr()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    invoke-virtual {v4}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    if-nez v3, :cond_2

    .line 176
    .line 177
    :cond_1
    :try_start_2
    new-instance v3, Lcom/hiby/uatlib/UATlibDevice;

    .line 178
    .line 179
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 180
    .line 181
    .line 182
    move-result-object v4

    .line 183
    invoke-direct {v3, v4}, Lcom/hiby/uatlib/UATlibDevice;-><init>(Landroid/bluetooth/BluetoothDevice;)V

    .line 184
    .line 185
    .line 186
    invoke-static {v3}, Lcom/hiby/uatlib/UATlib;->access$502(Lcom/hiby/uatlib/UATlibDevice;)Lcom/hiby/uatlib/UATlibDevice;
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 187
    .line 188
    .line 189
    :cond_2
    sget-object v3, Lcom/hiby/uatlib/UATlib$UATlibStatus;->Connected:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 190
    .line 191
    invoke-static {v3}, Lcom/hiby/uatlib/UATlib;->access$302(Lcom/hiby/uatlib/UATlib$UATlibStatus;)Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 192
    .line 193
    .line 194
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    invoke-virtual {v3, v0, p1}, Lcom/hiby/uatlib/UATlibJNI;->init(Landroid/bluetooth/BluetoothSocket;Landroid/bluetooth/BluetoothSocket;)Z

    .line 199
    .line 200
    .line 201
    new-instance p1, Landroid/os/Bundle;

    .line 202
    .line 203
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-direct {p1, v0}, Landroid/os/Bundle;-><init>(Ljava/lang/ClassLoader;)V

    .line 208
    .line 209
    .line 210
    sget-object v0, Lcom/hiby/uatlib/UATlib$Keys;->BTDevice:Lcom/hiby/uatlib/UATlib$Keys;

    .line 211
    .line 212
    iget-object v0, v0, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 213
    .line 214
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$500()Lcom/hiby/uatlib/UATlibDevice;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 219
    .line 220
    .line 221
    sget-object v0, Lcom/hiby/uatlib/UATlib$Keys;->StreamState:Lcom/hiby/uatlib/UATlib$Keys;

    .line 222
    .line 223
    iget-object v0, v0, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 224
    .line 225
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 230
    .line 231
    .line 232
    iget-object v0, p0, Lcom/hiby/uatlib/UATlib$serviceMessageHandler;->this$0:Lcom/hiby/uatlib/UATlib;

    .line 233
    .line 234
    sget-object v1, Lcom/hiby/uatlib/UATlib$Events;->StatusChanged:Lcom/hiby/uatlib/UATlib$Events;

    .line 235
    .line 236
    invoke-static {v0, v1, p1, v2}, Lcom/hiby/uatlib/UATlib;->access$600(Lcom/hiby/uatlib/UATlib;Lcom/hiby/uatlib/UATlib$Events;Landroid/os/Bundle;Z)V

    .line 237
    .line 238
    .line 239
    :cond_3
    :goto_1
    :pswitch_2
    return-void

    .line 240
    :catch_2
    move-exception p1

    .line 241
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 242
    .line 243
    .line 244
    return-void

    .line 245
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch
.end method
