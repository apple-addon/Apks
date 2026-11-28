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
    .locals 13

    .line 1
    iget v0, p0, Lׅ/pb;->В:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    if-ne p1, v1, :cond_1

    .line 10
    .line 11
    instance-of p1, p2, Landroid/bluetooth/BluetoothA2dp;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lׅ/pb;->B:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p1, Lׅ/t41;

    .line 18
    .line 19
    iget-object v0, p1, Lׅ/t41;->А:Ljava/lang/Object;

    .line 20
    .line 21
    monitor-enter v0

    .line 22
    :try_start_0
    iget v1, p1, Lׅ/t41;->х:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    if-eq v1, v3, :cond_0

    .line 25
    .line 26
    monitor-exit v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :try_start_1
    check-cast p2, Landroid/bluetooth/BluetoothA2dp;

    .line 29
    .line 30
    iput-object p2, p1, Lׅ/t41;->A:Landroid/bluetooth/BluetoothA2dp;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    .line 32
    monitor-exit v0

    .line 33
    iget-object p1, p0, Lׅ/pb;->B:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, Lׅ/t41;

    .line 36
    .line 37
    iget-object p1, p1, Lׅ/t41;->В:Landroid/content/ServiceConnection;

    .line 38
    .line 39
    invoke-interface {p1, v2, v2}, Landroid/content/ServiceConnection;->onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V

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
    const-string v0, ""

    .line 48
    .line 49
    const-string v4, "BTAnalyzeHelper"

    .line 50
    .line 51
    iget-object v5, p0, Lׅ/pb;->B:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v5, Lׅ/i7;

    .line 54
    .line 55
    iget-object v5, v5, Lׅ/i7;->A:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v5, Lcom/auris/audioplayer/player/PlayerService;

    .line 58
    .line 59
    if-eqz p2, :cond_7

    .line 60
    .line 61
    if-ne p1, v1, :cond_7

    .line 62
    .line 63
    const-string p1, "getCodecStatus"

    .line 64
    .line 65
    const-class v6, Landroid/bluetooth/BluetoothA2dp;

    .line 66
    .line 67
    :try_start_2
    move-object v7, p2

    .line 68
    check-cast v7, Landroid/bluetooth/BluetoothA2dp;

    .line 69
    .line 70
    invoke-virtual {v7}, Landroid/bluetooth/BluetoothA2dp;->getConnectedDevices()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    if-lez v9, :cond_6

    .line 79
    .line 80
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    sub-int/2addr v9, v3

    .line 85
    invoke-interface {v8, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    check-cast v8, Landroid/bluetooth/BluetoothDevice;
    :try_end_2
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 90
    .line 91
    :try_start_3
    sget-object v9, Lׅ/i7;->y:Ljava/lang/reflect/Method;

    .line 92
    .line 93
    const/4 v10, 0x0

    .line 94
    const/16 v11, 0x1c

    .line 95
    .line 96
    if-nez v9, :cond_3

    .line 97
    .line 98
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 99
    .line 100
    if-lt v9, v11, :cond_2

    .line 101
    .line 102
    new-array v9, v3, [Ljava/lang/Class;

    .line 103
    .line 104
    const-class v12, Landroid/bluetooth/BluetoothDevice;

    .line 105
    .line 106
    aput-object v12, v9, v10

    .line 107
    .line 108
    invoke-virtual {v6, p1, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 109
    .line 110
    .line 111
    move-result-object v9

    .line 112
    sput-object v9, Lׅ/i7;->y:Ljava/lang/reflect/Method;

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :catchall_1
    move-exception p1

    .line 116
    goto :goto_4

    .line 117
    :catch_0
    move-exception p1

    .line 118
    goto :goto_5

    .line 119
    :catch_1
    move-exception p1

    .line 120
    goto :goto_6

    .line 121
    :cond_2
    invoke-virtual {v6, p1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    sput-object v9, Lׅ/i7;->y:Ljava/lang/reflect/Method;

    .line 126
    .line 127
    :cond_3
    :goto_1
    if-eqz v9, :cond_5

    .line 128
    .line 129
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 130
    .line 131
    if-lt p1, v11, :cond_4

    .line 132
    .line 133
    new-array p1, v3, [Ljava/lang/Object;

    .line 134
    .line 135
    aput-object v8, p1, v10

    .line 136
    .line 137
    invoke-virtual {v9, v7, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    goto :goto_2

    .line 142
    :cond_4
    invoke-virtual {v9, v7, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    :goto_2
    invoke-static {p1}, Lׅ/t21;->А(Ljava/lang/Object;)Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 147
    .line 148
    .line 149
    move-result-object v2
    :try_end_3
    .catch Ljava/lang/SecurityException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 150
    :cond_5
    :goto_3
    move-object p1, v2

    .line 151
    move-object v2, v8

    .line 152
    goto :goto_7

    .line 153
    :catchall_2
    move-exception p1

    .line 154
    move-object v8, v2

    .line 155
    goto :goto_4

    .line 156
    :catch_2
    move-exception p1

    .line 157
    move-object v8, v2

    .line 158
    goto :goto_5

    .line 159
    :catch_3
    move-exception p1

    .line 160
    move-object v8, v2

    .line 161
    goto :goto_6

    .line 162
    :cond_6
    move-object p1, v2

    .line 163
    goto :goto_7

    .line 164
    :goto_4
    invoke-static {v4, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 165
    .line 166
    .line 167
    goto :goto_3

    .line 168
    :goto_5
    new-instance v3, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    invoke-static {v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 181
    .line 182
    .line 183
    goto :goto_3

    .line 184
    :goto_6
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    new-instance v3, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-static {v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 201
    .line 202
    .line 203
    goto :goto_3

    .line 204
    :goto_7
    sget-object v3, Lcom/auris/audioplayer/player/bt/BTReceiver;->В:Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 205
    .line 206
    invoke-static {v5, v2, p1}, Lׅ/k1;->y(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;)Lׅ/q01;

    .line 207
    .line 208
    .line 209
    :cond_7
    :try_start_4
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    if-eqz p1, :cond_8

    .line 214
    .line 215
    invoke-virtual {p1, v1, p2}, Landroid/bluetooth/BluetoothAdapter;->closeProfileProxy(ILandroid/bluetooth/BluetoothProfile;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 216
    .line 217
    .line 218
    goto :goto_8

    .line 219
    :catchall_3
    move-exception p1

    .line 220
    invoke-static {v4, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 221
    .line 222
    .line 223
    :cond_8
    :goto_8
    return-void

    .line 224
    nop

    .line 225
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
    check-cast p1, Lׅ/t41;

    .line 9
    .line 10
    invoke-virtual {p1}, Lׅ/t41;->destroy()V

    .line 11
    .line 12
    .line 13
    iget-object p1, p1, Lׅ/t41;->В:Landroid/content/ServiceConnection;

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
