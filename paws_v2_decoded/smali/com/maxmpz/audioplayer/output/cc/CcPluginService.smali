.class public Lcom/maxmpz/audioplayer/output/cc/CcPluginService;
.super Lׅ/jg0;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public C:I

.field public H:Lׅ/qj;

.field public final K:Ljava/lang/Object;

.field public O:Lcom/maxmpz/widget/MsgBus;

.field public final P:Landroid/os/Handler;

.field public a:Lcom/maxmpz/audioplayer/processing/Pipeline2;

.field public final b:Ljava/lang/Object;

.field public c:J

.field public d:Z

.field public e:Z

.field public f:I

.field public g:Landroid/net/wifi/WifiManager$WifiLock;

.field public h:Lׅ/bk;

.field public i:I

.field public j:I

.field public k:Ljava/util/concurrent/atomic/AtomicInteger;

.field public l:Z

.field public m:Z

.field public n:Z

.field public o:I

.field public p:Lׅ/ak;

.field public q:Z

.field public r:Lorg/json/JSONObject;

.field public s:Z

.field public x:Lׅ/gk;

.field public y:Lׅ/yj;

.field public О:Lcom/maxmpz/widget/StateBus;

.field public Р:Lׅ/vb1;

.field public С:Ljava/lang/String;

.field public о:Lcom/maxmpz/widget/MsgBus;

.field public р:Lׅ/z4;

.field public с:Lcom/maxmpz/audioplayer/output/cc/NativeRef;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/jg0;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->K:Ljava/lang/Object;

    .line 10
    .line 11
    new-instance p1, Landroid/os/Handler;

    .line 12
    .line 13
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->P:Landroid/os/Handler;

    .line 21
    .line 22
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 23
    .line 24
    iput-object p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 25
    .line 26
    new-instance p1, Ljava/lang/Object;

    .line 27
    .line 28
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->b:Ljava/lang/Object;

    .line 32
    .line 33
    const/4 p1, -0x1

    .line 34
    iput p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->j:I

    .line 35
    .line 36
    return-void
.end method

.method public static native native_get_samples(J[B)I
.end method

.method public static native native_register(JLcom/maxmpz/audioplayer/output/cc/CcPluginService;)V
.end method

.method public static К(Z)Ljava/lang/String;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, Ljava/net/NetworkInterface;->getNetworkInterfaces()Ljava/util/Enumeration;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-static {v1}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    :cond_0
    if-ge v4, v2, :cond_6

    .line 17
    .line 18
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    add-int/lit8 v4, v4, 0x1

    .line 23
    .line 24
    check-cast v5, Ljava/net/NetworkInterface;

    .line 25
    .line 26
    invoke-virtual {v5}, Ljava/net/NetworkInterface;->getInetAddresses()Ljava/util/Enumeration;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    invoke-static {v5}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    const/4 v7, 0x0

    .line 39
    :cond_1
    if-ge v7, v6, :cond_0

    .line 40
    .line 41
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    add-int/lit8 v7, v7, 0x1

    .line 46
    .line 47
    check-cast v8, Ljava/net/InetAddress;

    .line 48
    .line 49
    invoke-virtual {v8}, Ljava/net/InetAddress;->isLoopbackAddress()Z

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    if-nez v9, :cond_1

    .line 54
    .line 55
    invoke-virtual {v8}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    if-nez v8, :cond_2

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    const/16 v9, 0x3a

    .line 63
    .line 64
    invoke-virtual {v8, v9}, Ljava/lang/String;->indexOf(I)I

    .line 65
    .line 66
    .line 67
    move-result v9

    .line 68
    if-gez v9, :cond_3

    .line 69
    .line 70
    const/4 v9, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    const/4 v9, 0x0

    .line 73
    :goto_0
    if-eqz p0, :cond_4

    .line 74
    .line 75
    if-eqz v9, :cond_1

    .line 76
    .line 77
    return-object v8

    .line 78
    :cond_4
    if-nez v9, :cond_1

    .line 79
    .line 80
    const/16 p0, 0x25

    .line 81
    .line 82
    invoke-virtual {v8, p0}, Ljava/lang/String;->indexOf(I)I

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    if-gez p0, :cond_5

    .line 87
    .line 88
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 89
    .line 90
    invoke-virtual {v8, p0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0

    .line 95
    :catch_0
    move-exception p0

    .line 96
    goto :goto_2

    .line 97
    :cond_5
    invoke-virtual {v8, v3, p0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 102
    .line 103
    invoke-virtual {p0, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 107
    return-object p0

    .line 108
    :cond_6
    :goto_1
    return-object v0

    .line 109
    :goto_2
    const-string v1, "CcPluginService"

    .line 110
    .line 111
    const-string v2, ""

    .line 112
    .line 113
    invoke-static {v1, v2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 114
    .line 115
    .line 116
    return-object v0
.end method


# virtual methods
.method public final B()I
    .locals 1

    .line 1
    const v0, 0x7f0202a2

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final H(Lorg/json/JSONObject;)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->H:Lׅ/qj;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {}, Lׅ/vp0;->x()V

    .line 11
    .line 12
    .line 13
    iget-object v2, v2, Lׅ/qj;->А:Lׅ/ao1;

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    invoke-virtual {v2}, Lׅ/ao1;->А()Lׅ/rj;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-nez v2, :cond_2

    .line 23
    .line 24
    :goto_0
    return-void

    .line 25
    :cond_2
    const/4 v3, 0x1

    .line 26
    iput-boolean v3, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->n:Z

    .line 27
    .line 28
    const-string v4, "low_watermark_s"

    .line 29
    .line 30
    const-wide/16 v5, 0x0

    .line 31
    .line 32
    invoke-virtual {v0, v4, v5, v6}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    .line 33
    .line 34
    .line 35
    move-result-wide v4

    .line 36
    double-to-float v4, v4

    .line 37
    const/4 v5, 0x0

    .line 38
    const/4 v6, 0x2

    .line 39
    const/4 v7, 0x0

    .line 40
    cmpl-float v5, v4, v5

    .line 41
    .line 42
    if-lez v5, :cond_3

    .line 43
    .line 44
    iget-object v5, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->b:Ljava/lang/Object;

    .line 45
    .line 46
    monitor-enter v5

    .line 47
    :try_start_0
    iget-object v8, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->a:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 48
    .line 49
    monitor-exit v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    if-eqz v8, :cond_3

    .line 51
    .line 52
    const/high16 v5, 0x447a0000    # 1000.0f

    .line 53
    .line 54
    mul-float v4, v4, v5

    .line 55
    .line 56
    float-to-double v4, v4

    .line 57
    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    .line 58
    .line 59
    .line 60
    move-result-wide v4

    .line 61
    double-to-int v4, v4

    .line 62
    invoke-virtual {v8, v7, v6, v4}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->С(III)Z

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    :try_start_1
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    throw v0

    .line 69
    :cond_3
    :goto_1
    iget-object v4, v1, Lׅ/jg0;->B:Landroid/content/Context;

    .line 70
    .line 71
    invoke-static {}, Lׅ/vp0;->x()V

    .line 72
    .line 73
    .line 74
    iget-object v5, v2, Lׅ/rj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 75
    .line 76
    const/4 v8, 0x0

    .line 77
    if-eqz v5, :cond_8

    .line 78
    .line 79
    iget-object v9, v5, Lcom/google/android/gms/cast/CastDevice;->X:Ljava/net/InetAddress;

    .line 80
    .line 81
    invoke-virtual {v9}, Ljava/net/InetAddress;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    const-string v10, "/"

    .line 86
    .line 87
    invoke-virtual {v9, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    if-eqz v10, :cond_4

    .line 92
    .line 93
    invoke-virtual {v9, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v9

    .line 97
    :cond_4
    new-instance v10, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    iget-object v11, v5, Lcom/google/android/gms/cast/CastDevice;->y:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const/16 v11, 0x20

    .line 108
    .line 109
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const/16 v9, 0xa

    .line 116
    .line 117
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v11, "hi_res_audio_supported"

    .line 121
    .line 122
    invoke-virtual {v0, v11, v7}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 123
    .line 124
    .line 125
    move-result v11

    .line 126
    const-string v12, "display_supported"

    .line 127
    .line 128
    invoke-virtual {v0, v12, v7}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 129
    .line 130
    .line 131
    move-result v12

    .line 132
    const v13, 0x7f0803b6

    .line 133
    .line 134
    .line 135
    invoke-virtual {v4, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v13

    .line 139
    const v14, 0x7f080305

    .line 140
    .line 141
    .line 142
    invoke-virtual {v4, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v14

    .line 146
    const v15, 0x7f0803b5

    .line 147
    .line 148
    .line 149
    const v16, 0x7f0807fd

    .line 150
    .line 151
    .line 152
    if-eqz v11, :cond_5

    .line 153
    .line 154
    const v11, 0x7f0807fd

    .line 155
    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_5
    const v11, 0x7f0803b5

    .line 159
    .line 160
    .line 161
    :goto_2
    invoke-virtual {v4, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v11

    .line 165
    const/16 v17, 0x1

    .line 166
    .line 167
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-virtual {v11, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    new-array v11, v6, [Ljava/lang/Object;

    .line 176
    .line 177
    aput-object v14, v11, v7

    .line 178
    .line 179
    aput-object v3, v11, v17

    .line 180
    .line 181
    invoke-static {v13, v11}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    const v3, 0x7f08021d

    .line 192
    .line 193
    .line 194
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    if-eqz v12, :cond_6

    .line 199
    .line 200
    const v15, 0x7f0807fd

    .line 201
    .line 202
    .line 203
    :cond_6
    invoke-virtual {v4, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v11

    .line 207
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 208
    .line 209
    .line 210
    move-result-object v12

    .line 211
    invoke-virtual {v11, v12}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v11

    .line 215
    new-array v12, v6, [Ljava/lang/Object;

    .line 216
    .line 217
    aput-object v3, v12, v7

    .line 218
    .line 219
    aput-object v11, v12, v17

    .line 220
    .line 221
    invoke-static {v13, v12}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    const-string v3, "user_agent"

    .line 229
    .line 230
    const v11, 0x7f080a51

    .line 231
    .line 232
    .line 233
    invoke-virtual {v4, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v11

    .line 237
    invoke-virtual {v0, v3, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    const-string v0, "\nSession ID: "

    .line 248
    .line 249
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    invoke-static {}, Lׅ/vp0;->x()V

    .line 253
    .line 254
    .line 255
    iget-object v0, v2, Lׅ/zn1;->В:Lׅ/qg2;

    .line 256
    .line 257
    if-eqz v0, :cond_7

    .line 258
    .line 259
    :try_start_2
    check-cast v0, Lׅ/hg2;

    .line 260
    .line 261
    invoke-virtual {v0}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    const/4 v3, 0x3

    .line 266
    invoke-virtual {v0, v3, v2}, Lׅ/kc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0

    .line 275
    .line 276
    .line 277
    move-object v8, v2

    .line 278
    goto :goto_3

    .line 279
    :catch_0
    move-exception v0

    .line 280
    sget-object v2, Lׅ/zn1;->B:Lׅ/zm0;

    .line 281
    .line 282
    const-class v3, Lׅ/qg2;

    .line 283
    .line 284
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    new-array v6, v6, [Ljava/lang/Object;

    .line 289
    .line 290
    const-string v9, "getSessionId"

    .line 291
    .line 292
    aput-object v9, v6, v7

    .line 293
    .line 294
    aput-object v3, v6, v17

    .line 295
    .line 296
    const-string v3, "Unable to call %s on %s."

    .line 297
    .line 298
    invoke-virtual {v2, v0, v3, v6}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    :cond_7
    :goto_3
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 302
    .line 303
    .line 304
    new-instance v11, Lׅ/mz0;

    .line 305
    .line 306
    iget-object v13, v5, Lcom/google/android/gms/cast/CastDevice;->x:Ljava/lang/String;

    .line 307
    .line 308
    const v0, 0x7f08020e

    .line 309
    .line 310
    .line 311
    invoke-virtual {v4, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v14

    .line 315
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v15

    .line 319
    iget v0, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->i:I

    .line 320
    .line 321
    iget v2, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->j:I

    .line 322
    .line 323
    invoke-static {v2}, Lׅ/yn1;->K(I)I

    .line 324
    .line 325
    .line 326
    move-result v19

    .line 327
    const/16 v20, 0x0

    .line 328
    .line 329
    const/16 v21, 0x0

    .line 330
    .line 331
    const/4 v12, 0x5

    .line 332
    const/16 v16, 0x0

    .line 333
    .line 334
    move/from16 v17, v0

    .line 335
    .line 336
    move/from16 v18, v2

    .line 337
    .line 338
    invoke-direct/range {v11 .. v21}, Lׅ/mz0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III[I[I)V

    .line 339
    .line 340
    .line 341
    move-object v5, v11

    .line 342
    goto :goto_4

    .line 343
    :cond_8
    move-object v5, v8

    .line 344
    :goto_4
    iget-object v0, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 345
    .line 346
    const/4 v3, 0x5

    .line 347
    const/4 v4, 0x0

    .line 348
    const v2, 0x7f0d03d8

    .line 349
    .line 350
    .line 351
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 352
    .line 353
    .line 354
    return-void
.end method

.method public final K()Lorg/json/JSONObject;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->r:Lorg/json/JSONObject;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->r:Lorg/json/JSONObject;

    .line 11
    .line 12
    :try_start_0
    const-string v1, "pa"

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception v1

    .line 20
    const-string v2, "CcPluginService"

    .line 21
    .line 22
    const-string v3, ""

    .line 23
    .line 24
    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 25
    .line 26
    .line 27
    :cond_0
    :goto_0
    return-object v0
.end method

.method public final O(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->y:Lׅ/yj;

    .line 2
    .line 3
    if-eqz v0, :cond_9

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->m:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :cond_0
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->n:Z

    .line 12
    .line 13
    if-eqz v1, :cond_9

    .line 14
    .line 15
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->q:Z

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    goto/16 :goto_1

    .line 20
    .line 21
    :cond_1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->Р:Lׅ/vb1;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    if-eq p1, v2, :cond_6

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    if-eq p1, v2, :cond_3

    .line 28
    .line 29
    if-eqz v1, :cond_8

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->K()Lorg/json/JSONObject;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {}, Lׅ/vp0;->x()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Lׅ/vb1;->o()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    invoke-static {}, Lׅ/vb1;->О()Lׅ/ox1;

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    new-instance v0, Lׅ/cg2;

    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    invoke-direct {v0, v1, p1, v2}, Lׅ/cg2;-><init>(Lׅ/vb1;Lorg/json/JSONObject;I)V

    .line 52
    .line 53
    .line 54
    invoke-static {v0}, Lׅ/vb1;->C(Lׅ/rh2;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    if-eqz v1, :cond_8

    .line 59
    .line 60
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->s:Z

    .line 61
    .line 62
    if-eqz p1, :cond_4

    .line 63
    .line 64
    const-string p1, "PAUSE_AND_PLAY_TO_END"

    .line 65
    .line 66
    invoke-virtual {v0, p1}, Lׅ/j92;->e(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->K()Lorg/json/JSONObject;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {}, Lׅ/vp0;->x()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Lׅ/vb1;->o()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-nez v0, :cond_5

    .line 82
    .line 83
    invoke-static {}, Lׅ/vb1;->О()Lׅ/ox1;

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_5
    new-instance v0, Lׅ/cg2;

    .line 88
    .line 89
    const/4 v2, 0x0

    .line 90
    invoke-direct {v0, v1, p1, v2}, Lׅ/cg2;-><init>(Lׅ/vb1;Lorg/json/JSONObject;I)V

    .line 91
    .line 92
    .line 93
    invoke-static {v0}, Lׅ/vb1;->C(Lׅ/rh2;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_6
    if-eqz v1, :cond_8

    .line 98
    .line 99
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->K()Lorg/json/JSONObject;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {}, Lׅ/vp0;->x()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1}, Lׅ/vb1;->o()Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-nez v0, :cond_7

    .line 111
    .line 112
    invoke-static {}, Lׅ/vb1;->О()Lׅ/ox1;

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_7
    new-instance v0, Lׅ/cg2;

    .line 117
    .line 118
    const/4 v2, 0x2

    .line 119
    invoke-direct {v0, v1, p1, v2}, Lׅ/cg2;-><init>(Lׅ/vb1;Lorg/json/JSONObject;I)V

    .line 120
    .line 121
    .line 122
    invoke-static {v0}, Lׅ/vb1;->C(Lׅ/rh2;)V

    .line 123
    .line 124
    .line 125
    :cond_8
    :goto_0
    const/4 p1, 0x0

    .line 126
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->s:Z

    .line 127
    .line 128
    :cond_9
    :goto_1
    return-void
.end method

.method public final P(Lcom/maxmpz/audioplayer/processing/Pipeline2;)V
    .locals 13

    .line 1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->a:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    iput-object p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->a:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 14
    .line 15
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 16
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->p()V

    .line 17
    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 22
    .line 23
    .line 24
    :cond_1
    const/16 v0, 0x1000

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->Р(I)J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    const-wide/16 v4, 0x0

    .line 31
    .line 32
    cmp-long v6, v0, v4

    .line 33
    .line 34
    if-eqz v6, :cond_f

    .line 35
    .line 36
    const-wide/high16 v6, -0x8000000000000000L

    .line 37
    .line 38
    cmp-long v8, v0, v6

    .line 39
    .line 40
    if-nez v8, :cond_2

    .line 41
    .line 42
    goto/16 :goto_6

    .line 43
    .line 44
    :cond_2
    iput-wide v0, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->c:J

    .line 45
    .line 46
    invoke-static {v0, v1, p0}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->native_register(JLcom/maxmpz/audioplayer/output/cc/CcPluginService;)V

    .line 47
    .line 48
    .line 49
    const/16 v0, 0x1001

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->Р(I)J

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    cmp-long v8, v0, v4

    .line 56
    .line 57
    if-eqz v8, :cond_e

    .line 58
    .line 59
    cmp-long v4, v0, v6

    .line 60
    .line 61
    if-nez v4, :cond_3

    .line 62
    .line 63
    goto/16 :goto_5

    .line 64
    .line 65
    :cond_3
    const/16 v4, 0x1003

    .line 66
    .line 67
    invoke-virtual {p1, v4, v3}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H(II)I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-gtz v4, :cond_4

    .line 72
    .line 73
    const-string p1, "CcPluginService"

    .line 74
    .line 75
    const-string v0, "handlePipelineLoad !packetFrames="

    .line 76
    .line 77
    invoke-static {v4, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    new-instance v1, Ljava/lang/Exception;

    .line 82
    .line 83
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-static {p1, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_4
    const/16 v4, 0x1004

    .line 94
    .line 95
    invoke-virtual {p1, v4, v3}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H(II)I

    .line 96
    .line 97
    .line 98
    move-result v9

    .line 99
    if-gtz v9, :cond_5

    .line 100
    .line 101
    const-string p1, "CcPluginService"

    .line 102
    .line 103
    const-string v0, "handlePipelineLoad !packetBytes="

    .line 104
    .line 105
    invoke-static {v9, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    new-instance v1, Ljava/lang/Exception;

    .line 110
    .line 111
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 112
    .line 113
    .line 114
    invoke-static {p1, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_5
    const/16 v4, 0x1005

    .line 122
    .line 123
    invoke-virtual {p1, v4, v3}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H(II)I

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    iput v4, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->f:I

    .line 128
    .line 129
    if-gtz v4, :cond_6

    .line 130
    .line 131
    const-string p1, "CcPluginService"

    .line 132
    .line 133
    new-instance v0, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    const-string v1, "handlePipelineLoad !outputBufMs="

    .line 136
    .line 137
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iget v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->f:I

    .line 141
    .line 142
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    new-instance v1, Ljava/lang/Exception;

    .line 150
    .line 151
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 152
    .line 153
    .line 154
    invoke-static {p1, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :cond_6
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    iget v4, p1, Lׅ/m31;->Х:I

    .line 166
    .line 167
    iput v4, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->i:I

    .line 168
    .line 169
    iget p1, p1, Lׅ/m31;->y:I

    .line 170
    .line 171
    iput p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->j:I

    .line 172
    .line 173
    if-lez v4, :cond_d

    .line 174
    .line 175
    if-eq p1, v2, :cond_7

    .line 176
    .line 177
    const/16 v4, 0x14

    .line 178
    .line 179
    if-eq p1, v4, :cond_7

    .line 180
    .line 181
    const/16 v4, 0x13

    .line 182
    .line 183
    if-eq p1, v4, :cond_7

    .line 184
    .line 185
    const/4 v4, 0x3

    .line 186
    if-eq p1, v4, :cond_7

    .line 187
    .line 188
    goto/16 :goto_4

    .line 189
    .line 190
    :cond_7
    new-instance v7, Lcom/maxmpz/audioplayer/output/cc/NativeRef;

    .line 191
    .line 192
    invoke-direct {v7, v0, v1}, Lcom/maxmpz/audioplayer/output/cc/NativeRef;-><init>(J)V

    .line 193
    .line 194
    .line 195
    iget-object p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->K:Ljava/lang/Object;

    .line 196
    .line 197
    monitor-enter p1

    .line 198
    :try_start_1
    iput-object v7, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->с:Lcom/maxmpz/audioplayer/output/cc/NativeRef;

    .line 199
    .line 200
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 201
    invoke-static {v2}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->К(Z)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-eqz v0, :cond_8

    .line 210
    .line 211
    invoke-static {v3}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->К(Z)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    :cond_8
    move-object v8, p1

    .line 216
    invoke-static {v8}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 217
    .line 218
    .line 219
    move-result p1

    .line 220
    if-eqz p1, :cond_9

    .line 221
    .line 222
    const-string p1, "CcPluginService"

    .line 223
    .line 224
    const-string v0, "Can\'t obtain device ip"

    .line 225
    .line 226
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 227
    .line 228
    .line 229
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 230
    .line 231
    .line 232
    return-void

    .line 233
    :cond_9
    iput-boolean v3, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->d:Z

    .line 234
    .line 235
    iput-boolean v3, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->l:Z

    .line 236
    .line 237
    iput-boolean v3, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->n:Z

    .line 238
    .line 239
    iput-boolean v3, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->m:Z

    .line 240
    .line 241
    sget-object p1, Lׅ/p20;->R1:Lׅ/mt1;

    .line 242
    .line 243
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 244
    .line 245
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->e:Z

    .line 246
    .line 247
    new-instance v12, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 248
    .line 249
    invoke-direct {v12}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 250
    .line 251
    .line 252
    iput-object v12, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 253
    .line 254
    new-instance v5, Lׅ/gk;

    .line 255
    .line 256
    iget-object v6, p0, Lׅ/jg0;->B:Landroid/content/Context;

    .line 257
    .line 258
    iget v10, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->i:I

    .line 259
    .line 260
    iget v11, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->j:I

    .line 261
    .line 262
    invoke-direct/range {v5 .. v12}, Lׅ/gk;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/output/cc/NativeRef;Ljava/lang/String;IIILjava/util/concurrent/atomic/AtomicInteger;)V

    .line 263
    .line 264
    .line 265
    iput-object v5, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->x:Lׅ/gk;

    .line 266
    .line 267
    const/4 p1, 0x0

    .line 268
    :try_start_2
    invoke-virtual {v5}, Lׅ/gk;->х()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    .line 269
    .line 270
    .line 271
    iget-object v0, v5, Lׅ/gk;->А:Ljava/net/ServerSocket;

    .line 272
    .line 273
    if-nez v0, :cond_a

    .line 274
    .line 275
    const/4 v0, -0x1

    .line 276
    goto :goto_1

    .line 277
    :cond_a
    iget-object v0, v5, Lׅ/gk;->А:Ljava/net/ServerSocket;

    .line 278
    .line 279
    invoke-virtual {v0}, Ljava/net/ServerSocket;->getLocalPort()I

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    :goto_1
    iput v0, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->o:I

    .line 284
    .line 285
    iput-object v8, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->С:Ljava/lang/String;

    .line 286
    .line 287
    iput v3, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->C:I

    .line 288
    .line 289
    new-instance v0, Ljava/lang/StringBuilder;

    .line 290
    .line 291
    const-string v1, "http://"

    .line 292
    .line 293
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    iget-object v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->С:Ljava/lang/String;

    .line 297
    .line 298
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    const-string v1, ":"

    .line 302
    .line 303
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    iget v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->o:I

    .line 307
    .line 308
    const-string v4, "/cc/black_poweramp_logo.png"

    .line 309
    .line 310
    invoke-static {v1, v4, v0}, Lׅ/hw1;->у(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    iput-object v0, v5, Lׅ/gk;->p:Ljava/lang/String;

    .line 315
    .line 316
    :try_start_3
    new-instance v0, Ljava/net/InetSocketAddress;

    .line 317
    .line 318
    iget v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->o:I

    .line 319
    .line 320
    add-int/2addr v1, v2

    .line 321
    invoke-direct {v0, v8, v1}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 322
    .line 323
    .line 324
    new-instance v1, Lׅ/yj;

    .line 325
    .line 326
    iget-object v2, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 327
    .line 328
    invoke-direct {v1, p0, v0, v9, v2}, Lׅ/yj;-><init>(Lcom/maxmpz/audioplayer/output/cc/CcPluginService;Ljava/net/InetSocketAddress;ILjava/util/concurrent/atomic/AtomicInteger;)V

    .line 329
    .line 330
    .line 331
    iput-object v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->y:Lׅ/yj;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 332
    .line 333
    :try_start_4
    iget-object v0, v1, Lׅ/j92;->o:Ljava/lang/Thread;

    .line 334
    .line 335
    if-nez v0, :cond_b

    .line 336
    .line 337
    new-instance v0, Ljava/lang/Thread;

    .line 338
    .line 339
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 343
    .line 344
    .line 345
    return-void

    .line 346
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 347
    .line 348
    const-class v2, Lׅ/yj;

    .line 349
    .line 350
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    const-string v4, " can only be started once."

    .line 355
    .line 356
    invoke-virtual {v2, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    throw v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 364
    :catch_0
    move-exception v0

    .line 365
    goto :goto_2

    .line 366
    :catch_1
    move-exception v0

    .line 367
    move-object v1, p1

    .line 368
    :goto_2
    const-string v2, "CcPluginService"

    .line 369
    .line 370
    const-string v4, "Failed to start ws server"

    .line 371
    .line 372
    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 373
    .line 374
    .line 375
    if-eqz v1, :cond_c

    .line 376
    .line 377
    const/16 v0, 0x3e8

    .line 378
    .line 379
    :try_start_5
    invoke-virtual {v1, v0}, Lׅ/j92;->v(I)V
    :try_end_5
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_2

    .line 380
    .line 381
    .line 382
    goto :goto_3

    .line 383
    :catch_2
    move-exception v0

    .line 384
    const-string v1, "CcPluginService"

    .line 385
    .line 386
    const-string v2, ""

    .line 387
    .line 388
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 389
    .line 390
    .line 391
    :cond_c
    :goto_3
    iput-object p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->y:Lׅ/yj;

    .line 392
    .line 393
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 394
    .line 395
    .line 396
    return-void

    .line 397
    :catch_3
    move-exception v0

    .line 398
    const-string v1, "CcPluginService"

    .line 399
    .line 400
    const-string v2, "Failed to start web server"

    .line 401
    .line 402
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 403
    .line 404
    .line 405
    invoke-virtual {v5}, Lׅ/gk;->Х()V

    .line 406
    .line 407
    .line 408
    iput-object p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->x:Lׅ/gk;

    .line 409
    .line 410
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 411
    .line 412
    .line 413
    return-void

    .line 414
    :catchall_0
    move-exception v0

    .line 415
    :try_start_6
    monitor-exit p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 416
    throw v0

    .line 417
    :cond_d
    :goto_4
    const-string p1, "CcPluginService"

    .line 418
    .line 419
    new-instance v0, Ljava/lang/StringBuilder;

    .line 420
    .line 421
    const-string v1, "handlePipelineLoad FAIL mSampleRate="

    .line 422
    .line 423
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    iget v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->i:I

    .line 427
    .line 428
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 429
    .line 430
    .line 431
    const-string v1, " mSampleFormat="

    .line 432
    .line 433
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 434
    .line 435
    .line 436
    iget v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->j:I

    .line 437
    .line 438
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 439
    .line 440
    .line 441
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 446
    .line 447
    .line 448
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 449
    .line 450
    .line 451
    return-void

    .line 452
    :cond_e
    :goto_5
    const-string p1, "CcPluginService"

    .line 453
    .line 454
    const-string v2, "handlePipelineLoad !nativeRefPtr="

    .line 455
    .line 456
    invoke-static {v2, v0, v1}, Lׅ/hw1;->К(Ljava/lang/String;J)Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    new-instance v1, Ljava/lang/Exception;

    .line 461
    .line 462
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 463
    .line 464
    .line 465
    invoke-static {p1, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 466
    .line 467
    .line 468
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 469
    .line 470
    .line 471
    return-void

    .line 472
    :cond_f
    :goto_6
    const-string p1, "CcPluginService"

    .line 473
    .line 474
    const-string v2, "handlePipelineLoad !outputCtxPtr="

    .line 475
    .line 476
    invoke-static {v2, v0, v1}, Lׅ/hw1;->К(Ljava/lang/String;J)Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    invoke-static {p1, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    iput-wide v4, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->c:J

    .line 484
    .line 485
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 486
    .line 487
    .line 488
    return-void

    .line 489
    :catchall_1
    move-exception v0

    .line 490
    move-object p1, v0

    .line 491
    :try_start_7
    monitor-exit v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 492
    throw p1
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 2

    .line 1
    const p1, 0x7f0d0096

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_1

    .line 5
    .line 6
    check-cast p5, Lׅ/m22;

    .line 7
    .line 8
    if-nez p5, :cond_0

    .line 9
    .line 10
    goto/16 :goto_0

    .line 11
    .line 12
    :cond_0
    iget p1, p5, Lׅ/m22;->e:I

    .line 13
    .line 14
    invoke-static {p1}, Lׅ/ww0;->k(I)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-virtual {p0, p5, p1}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->О(Lׅ/m22;Z)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    const p1, 0x7f0d0099

    .line 23
    .line 24
    .line 25
    if-ne p2, p1, :cond_2

    .line 26
    .line 27
    iget-object p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->H:Lׅ/qj;

    .line 28
    .line 29
    if-eqz p1, :cond_8

    .line 30
    .line 31
    invoke-static {}, Lׅ/vp0;->x()V

    .line 32
    .line 33
    .line 34
    iget-object p1, p1, Lׅ/qj;->А:Lׅ/ao1;

    .line 35
    .line 36
    invoke-virtual {p1}, Lׅ/ao1;->А()Lׅ/rj;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_8

    .line 41
    .line 42
    invoke-virtual {p1}, Lׅ/zn1;->В()Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    if-eqz p2, :cond_8

    .line 47
    .line 48
    int-to-long p2, p3

    .line 49
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->K()Lorg/json/JSONObject;

    .line 50
    .line 51
    .line 52
    move-result-object p4

    .line 53
    new-instance p5, Lׅ/bs0;

    .line 54
    .line 55
    invoke-direct {p5, p2, p3, p4}, Lׅ/bs0;-><init>(JLorg/json/JSONObject;)V

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lׅ/vp0;->x()V

    .line 59
    .line 60
    .line 61
    iget-object p1, p1, Lׅ/rj;->у:Lׅ/vb1;

    .line 62
    .line 63
    if-eqz p1, :cond_8

    .line 64
    .line 65
    invoke-virtual {p1, p5}, Lׅ/vb1;->P(Lׅ/bs0;)Lcom/google/android/gms/common/api/internal/BasePendingResult;

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    const p1, 0x7f0d0097

    .line 70
    .line 71
    .line 72
    if-ne p2, p1, :cond_3

    .line 73
    .line 74
    invoke-virtual {p0, p3}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->O(I)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_3
    const p1, 0x7f0d0389

    .line 79
    .line 80
    .line 81
    const/4 p4, 0x1

    .line 82
    if-ne p2, p1, :cond_4

    .line 83
    .line 84
    iput-boolean p4, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->s:Z

    .line 85
    .line 86
    return-void

    .line 87
    :cond_4
    const p1, 0x7f0d0098

    .line 88
    .line 89
    .line 90
    if-ne p2, p1, :cond_5

    .line 91
    .line 92
    goto/16 :goto_0

    .line 93
    .line 94
    :cond_5
    const p1, 0x7f0d009b

    .line 95
    .line 96
    .line 97
    const-string p5, ""

    .line 98
    .line 99
    const-string v0, "CcPluginService"

    .line 100
    .line 101
    const-string v1, "msg"

    .line 102
    .line 103
    if-ne p2, p1, :cond_6

    .line 104
    .line 105
    iget-object p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->H:Lׅ/qj;

    .line 106
    .line 107
    if-eqz p1, :cond_8

    .line 108
    .line 109
    invoke-static {}, Lׅ/vp0;->x()V

    .line 110
    .line 111
    .line 112
    iget-object p1, p1, Lׅ/qj;->А:Lׅ/ao1;

    .line 113
    .line 114
    invoke-virtual {p1}, Lׅ/ao1;->А()Lׅ/rj;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    if-eqz p1, :cond_8

    .line 119
    .line 120
    invoke-virtual {p1}, Lׅ/zn1;->В()Z

    .line 121
    .line 122
    .line 123
    move-result p2

    .line 124
    if-eqz p2, :cond_8

    .line 125
    .line 126
    new-instance p2, Lorg/json/JSONObject;

    .line 127
    .line 128
    invoke-direct {p2}, Lorg/json/JSONObject;-><init>()V

    .line 129
    .line 130
    .line 131
    :try_start_0
    const-string p4, "SHUFFLE"

    .line 132
    .line 133
    invoke-virtual {p2, v1, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 134
    .line 135
    .line 136
    const-string p4, "shuffle"

    .line 137
    .line 138
    invoke-virtual {p2, p4, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 139
    .line 140
    .line 141
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    invoke-virtual {p1, p2}, Lׅ/rj;->х(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 146
    .line 147
    .line 148
    goto :goto_0

    .line 149
    :catch_0
    move-exception p1

    .line 150
    invoke-static {v0, p5, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_6
    const p1, 0x7f0d009a

    .line 155
    .line 156
    .line 157
    if-ne p2, p1, :cond_7

    .line 158
    .line 159
    iget-object p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->H:Lׅ/qj;

    .line 160
    .line 161
    if-eqz p1, :cond_8

    .line 162
    .line 163
    invoke-static {}, Lׅ/vp0;->x()V

    .line 164
    .line 165
    .line 166
    iget-object p1, p1, Lׅ/qj;->А:Lׅ/ao1;

    .line 167
    .line 168
    invoke-virtual {p1}, Lׅ/ao1;->А()Lׅ/rj;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    if-eqz p1, :cond_8

    .line 173
    .line 174
    invoke-virtual {p1}, Lׅ/zn1;->В()Z

    .line 175
    .line 176
    .line 177
    move-result p2

    .line 178
    if-eqz p2, :cond_8

    .line 179
    .line 180
    new-instance p2, Lorg/json/JSONObject;

    .line 181
    .line 182
    invoke-direct {p2}, Lorg/json/JSONObject;-><init>()V

    .line 183
    .line 184
    .line 185
    :try_start_1
    const-string p4, "REPEAT"

    .line 186
    .line 187
    invoke-virtual {p2, v1, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 188
    .line 189
    .line 190
    const-string p4, "repeat"

    .line 191
    .line 192
    invoke-virtual {p2, p4, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 193
    .line 194
    .line 195
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    invoke-virtual {p1, p2}, Lׅ/rj;->х(Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 200
    .line 201
    .line 202
    goto :goto_0

    .line 203
    :catch_1
    move-exception p1

    .line 204
    invoke-static {v0, p5, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 205
    .line 206
    .line 207
    goto :goto_0

    .line 208
    :cond_7
    const p1, 0x7f0d0044

    .line 209
    .line 210
    .line 211
    if-ne p2, p1, :cond_8

    .line 212
    .line 213
    iget-object p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->О:Lcom/maxmpz/widget/StateBus;

    .line 214
    .line 215
    if-eqz p1, :cond_8

    .line 216
    .line 217
    const p2, 0x7f0d00a2

    .line 218
    .line 219
    .line 220
    invoke-interface {p1, p2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    check-cast p1, Lׅ/m22;

    .line 225
    .line 226
    if-eqz p1, :cond_8

    .line 227
    .line 228
    invoke-virtual {p0, p1, p4}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->О(Lׅ/m22;Z)V

    .line 229
    .line 230
    .line 231
    :cond_8
    :goto_0
    return-void
.end method

.method public onFlush()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/wj;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lׅ/wj;-><init>(Lcom/maxmpz/audioplayer/output/cc/CcPluginService;I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->P:Landroid/os/Handler;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onOutputRelease()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->c:J

    .line 4
    .line 5
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlay()V
    .locals 0

    .line 1
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    return-void
.end method

.method public onVolume(F)V
    .locals 3

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->P:Landroid/os/Handler;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-ne v0, v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->Р(F)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    new-instance v0, Lׅ/vj;

    .line 22
    .line 23
    invoke-direct {v0, p0, p1}, Lׅ/vj;-><init>(Lcom/maxmpz/audioplayer/output/cc/CcPluginService;F)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final p()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->K:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->x:Lׅ/gk;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    :try_start_1
    invoke-virtual {v1}, Lׅ/gk;->Х()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    :try_start_2
    const-string v3, "CcPluginService"

    .line 15
    .line 16
    const-string v4, ""

    .line 17
    .line 18
    invoke-static {v3, v4, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 19
    .line 20
    .line 21
    :goto_0
    iput-object v2, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->x:Lׅ/gk;

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :catchall_1
    move-exception v1

    .line 25
    goto :goto_3

    .line 26
    :cond_0
    :goto_1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->y:Lׅ/yj;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    const/16 v4, 0x3e8

    .line 32
    .line 33
    :try_start_3
    invoke-virtual {v1, v4}, Lׅ/j92;->v(I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :catchall_2
    move-exception v1

    .line 38
    :try_start_4
    const-string v4, "CcPluginService"

    .line 39
    .line 40
    const-string v5, ""

    .line 41
    .line 42
    invoke-static {v4, v5, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 43
    .line 44
    .line 45
    :goto_2
    iput-object v2, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->y:Lׅ/yj;

    .line 46
    .line 47
    iput-boolean v3, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->d:Z

    .line 48
    .line 49
    :cond_1
    iput v3, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->o:I

    .line 50
    .line 51
    iput-object v2, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->С:Ljava/lang/String;

    .line 52
    .line 53
    iput v3, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->C:I

    .line 54
    .line 55
    monitor-exit v0

    .line 56
    return-void

    .line 57
    :goto_3
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 58
    throw v1
.end method

.method public final y()V
    .locals 0

    .line 1
    return-void
.end method

.method public final А()I
    .locals 1

    .line 1
    const v0, 0x7f020287

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final Н(Lׅ/m22;Ljava/lang/String;Z)Lcom/google/android/gms/cast/MediaMetadata;
    .locals 8

    .line 1
    new-instance v0, Lcom/google/android/gms/cast/MediaMetadata;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Lcom/google/android/gms/cast/MediaMetadata;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p1, Lׅ/m22;->Y:Lׅ/rg1;

    .line 8
    .line 9
    invoke-interface {v1}, Lׅ/rg1;->Р()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-lez v2, :cond_0

    .line 15
    .line 16
    const/16 v4, 0xc

    .line 17
    .line 18
    if-gt v2, v4, :cond_0

    .line 19
    .line 20
    check-cast v1, Lׅ/ff1;

    .line 21
    .line 22
    invoke-interface {v1}, Lׅ/ff1;->K0()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v1, v3

    .line 28
    :goto_0
    const/4 v2, 0x0

    .line 29
    const-string v4, ""

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    new-instance v5, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    const-string v6, "http://"

    .line 36
    .line 37
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v6, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->С:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v6, ":"

    .line 46
    .line 47
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget v6, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->o:I

    .line 51
    .line 52
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v6, "/aa/"

    .line 56
    .line 57
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, "/"

    .line 64
    .line 65
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-wide v6, p1, Lׅ/m22;->В:J

    .line 69
    .line 70
    invoke-virtual {v5, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    if-eqz p3, :cond_1

    .line 74
    .line 75
    new-instance p3, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    const-string v1, "?"

    .line 78
    .line 79
    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 83
    .line 84
    .line 85
    move-result-wide v6

    .line 86
    invoke-virtual {p3, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p3

    .line 93
    goto :goto_1

    .line 94
    :cond_1
    move-object p3, v4

    .line 95
    :goto_1
    invoke-virtual {v5, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p3

    .line 102
    invoke-static {p3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    new-instance v1, Lcom/google/android/gms/common/images/WebImage;

    .line 107
    .line 108
    invoke-direct {v1, p3, v2, v2}, Lcom/google/android/gms/common/images/WebImage;-><init>(Landroid/net/Uri;II)V

    .line 109
    .line 110
    .line 111
    iget-object p3, v0, Lcom/google/android/gms/cast/MediaMetadata;->B:Ljava/util/List;

    .line 112
    .line 113
    invoke-interface {p3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    :cond_2
    const p3, 0x7f080a51

    .line 117
    .line 118
    .line 119
    iget-object v1, p0, Lׅ/jg0;->B:Landroid/content/Context;

    .line 120
    .line 121
    invoke-virtual {v1, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p3

    .line 125
    sget-object v5, Lׅ/a20;->a:Lׅ/mt1;

    .line 126
    .line 127
    iget-boolean v5, v5, Lׅ/hh;->А:Z

    .line 128
    .line 129
    invoke-virtual {p1, p3, v5}, Lׅ/m22;->К(Ljava/lang/String;Z)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p3

    .line 133
    const-string v5, "com.google.android.gms.cast.metadata.TITLE"

    .line 134
    .line 135
    invoke-virtual {v0, v5, p3}, Lcom/google/android/gms/cast/MediaMetadata;->В(Ljava/lang/String;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    const p3, 0x7f080a52

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p3

    .line 145
    sget-object v5, Lׅ/a20;->b:Lׅ/mt1;

    .line 146
    .line 147
    iget-boolean v5, v5, Lׅ/hh;->А:Z

    .line 148
    .line 149
    invoke-virtual {p1, p3, v5}, Lׅ/m22;->y(Ljava/lang/String;Z)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p3

    .line 153
    const-string v5, "com.google.android.gms.cast.metadata.ALBUM_TITLE"

    .line 154
    .line 155
    invoke-virtual {v0, v5, p3}, Lcom/google/android/gms/cast/MediaMetadata;->В(Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    sget-object p3, Lׅ/p20;->v2:Lׅ/mt1;

    .line 159
    .line 160
    iget-boolean p3, p3, Lׅ/hh;->А:Z

    .line 161
    .line 162
    if-eqz p3, :cond_5

    .line 163
    .line 164
    const p3, 0x7f0801e4

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p3

    .line 171
    invoke-virtual {p1, p3}, Lׅ/m22;->H(Ljava/lang/String;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p3

    .line 175
    if-eqz p3, :cond_3

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_3
    move-object p3, v4

    .line 179
    :goto_2
    const-string v5, "_decoderInfo"

    .line 180
    .line 181
    invoke-virtual {v0, v5, p3}, Lcom/google/android/gms/cast/MediaMetadata;->В(Ljava/lang/String;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    const-string p3, "_catLabel"

    .line 185
    .line 186
    iget-object v5, p1, Lׅ/m22;->Н:Ljava/lang/String;

    .line 187
    .line 188
    invoke-virtual {v0, p3, v5}, Lcom/google/android/gms/cast/MediaMetadata;->В(Ljava/lang/String;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    const-string p3, "_counter"

    .line 192
    .line 193
    invoke-virtual {p1}, Lׅ/m22;->Х()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    invoke-virtual {v0, p3, v5}, Lcom/google/android/gms/cast/MediaMetadata;->В(Ljava/lang/String;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    if-eqz p2, :cond_4

    .line 201
    .line 202
    goto :goto_3

    .line 203
    :cond_4
    move-object p2, v4

    .line 204
    :goto_3
    const-string p3, "_nextTrackInfo"

    .line 205
    .line 206
    invoke-virtual {v0, p3, p2}, Lcom/google/android/gms/cast/MediaMetadata;->В(Ljava/lang/String;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    iget p2, p1, Lׅ/m22;->H:I

    .line 210
    .line 211
    const/4 p3, 0x2

    .line 212
    const-string v5, "_catIcon"

    .line 213
    .line 214
    invoke-static {p3, v5}, Lcom/google/android/gms/cast/MediaMetadata;->B(ILjava/lang/String;)V

    .line 215
    .line 216
    .line 217
    iget-object p3, v0, Lcom/google/android/gms/cast/MediaMetadata;->A:Landroid/os/Bundle;

    .line 218
    .line 219
    invoke-virtual {p3, v5, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 220
    .line 221
    .line 222
    :cond_5
    const p2, 0x7f080a53

    .line 223
    .line 224
    .line 225
    invoke-virtual {v1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    invoke-virtual {p1, p2, v2}, Lׅ/m22;->у(Ljava/lang/String;Z)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    iget-object p3, p1, Lׅ/m22;->О:Ljava/lang/String;

    .line 234
    .line 235
    iget-wide v1, p1, Lׅ/m22;->х:J

    .line 236
    .line 237
    const-wide/16 v5, 0x3e8

    .line 238
    .line 239
    cmp-long p1, v1, v5

    .line 240
    .line 241
    if-eqz p1, :cond_7

    .line 242
    .line 243
    if-eqz p3, :cond_7

    .line 244
    .line 245
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 246
    .line 247
    .line 248
    move-result p1

    .line 249
    if-nez p1, :cond_6

    .line 250
    .line 251
    goto :goto_4

    .line 252
    :cond_6
    move-object v3, p3

    .line 253
    :cond_7
    :goto_4
    const-string p1, "com.google.android.gms.cast.metadata.ARTIST"

    .line 254
    .line 255
    invoke-virtual {v0, p1, p2}, Lcom/google/android/gms/cast/MediaMetadata;->В(Ljava/lang/String;Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    if-eqz v3, :cond_8

    .line 259
    .line 260
    move-object v4, v3

    .line 261
    :cond_8
    const-string p1, "com.google.android.gms.cast.metadata.ALBUM_ARTIST"

    .line 262
    .line 263
    invoke-virtual {v0, p1, v4}, Lcom/google/android/gms/cast/MediaMetadata;->В(Ljava/lang/String;Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    return-object v0
.end method

.method public final О(Lׅ/m22;Z)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->H:Lׅ/qj;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_1

    .line 8
    .line 9
    :cond_0
    iget-object v2, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->О:Lcom/maxmpz/widget/StateBus;

    .line 10
    .line 11
    if-nez v2, :cond_1

    .line 12
    .line 13
    goto/16 :goto_1

    .line 14
    .line 15
    :cond_1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 16
    .line 17
    .line 18
    iget-object v0, v0, Lׅ/qj;->А:Lׅ/ao1;

    .line 19
    .line 20
    invoke-virtual {v0}, Lׅ/ao1;->А()Lׅ/rj;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_4

    .line 25
    .line 26
    invoke-virtual {v0}, Lׅ/zn1;->В()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_4

    .line 31
    .line 32
    const v3, 0x7f0d00c2

    .line 33
    .line 34
    .line 35
    invoke-interface {v2, v3}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    move-object/from16 v4, p1

    .line 40
    .line 41
    move/from16 v5, p2

    .line 42
    .line 43
    invoke-virtual {v1, v4, v3, v5}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->Н(Lׅ/m22;Ljava/lang/String;Z)Lcom/google/android/gms/cast/MediaMetadata;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    const v3, 0x7f0d00aa

    .line 48
    .line 49
    .line 50
    invoke-interface {v2, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    const/4 v3, 0x0

    .line 55
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    invoke-virtual {v4}, Lׅ/m22;->Н()I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    const/16 v4, 0x3e8

    .line 64
    .line 65
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    int-to-long v9, v3

    .line 70
    const-wide/16 v3, 0x0

    .line 71
    .line 72
    cmp-long v5, v9, v3

    .line 73
    .line 74
    if-gez v5, :cond_3

    .line 75
    .line 76
    const-wide/16 v3, -0x1

    .line 77
    .line 78
    cmp-long v5, v9, v3

    .line 79
    .line 80
    if-nez v5, :cond_2

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 84
    .line 85
    const-string v2, "Invalid stream duration"

    .line 86
    .line 87
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw v0

    .line 91
    :cond_3
    :goto_0
    new-instance v4, Lcom/google/android/gms/cast/MediaInfo;

    .line 92
    .line 93
    const/16 v22, 0x0

    .line 94
    .line 95
    const/16 v23, 0x0

    .line 96
    .line 97
    const-string v5, ""

    .line 98
    .line 99
    const/4 v6, 0x1

    .line 100
    const-string v7, "audio/wav"

    .line 101
    .line 102
    const/4 v11, 0x0

    .line 103
    const/4 v12, 0x0

    .line 104
    const/4 v13, 0x0

    .line 105
    const/4 v14, 0x0

    .line 106
    const/4 v15, 0x0

    .line 107
    const/16 v16, 0x0

    .line 108
    .line 109
    const/16 v17, 0x0

    .line 110
    .line 111
    const-wide/16 v18, -0x1

    .line 112
    .line 113
    const/16 v20, 0x0

    .line 114
    .line 115
    const/16 v21, 0x0

    .line 116
    .line 117
    invoke-direct/range {v4 .. v23}, Lcom/google/android/gms/cast/MediaInfo;-><init>(Ljava/lang/String;ILjava/lang/String;Lcom/google/android/gms/cast/MediaMetadata;JLjava/util/ArrayList;Lcom/google/android/gms/cast/TextTrackStyle;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Lcom/google/android/gms/cast/VastAdsRequest;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    new-instance v3, Lorg/json/JSONObject;

    .line 121
    .line 122
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 123
    .line 124
    .line 125
    :try_start_0
    const-string v5, "msg"

    .line 126
    .line 127
    const-string v6, "UPDATE_METADATA"

    .line 128
    .line 129
    invoke-virtual {v3, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 130
    .line 131
    .line 132
    const-string v5, "mediainfo"

    .line 133
    .line 134
    invoke-virtual {v4}, Lcom/google/android/gms/cast/MediaInfo;->В()Lorg/json/JSONObject;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    invoke-virtual {v3, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 139
    .line 140
    .line 141
    const-string v4, "pos"

    .line 142
    .line 143
    invoke-virtual {v3, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-virtual {v0, v2}, Lׅ/rj;->х(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :catch_0
    move-exception v0

    .line 155
    const-string v2, "CcPluginService"

    .line 156
    .line 157
    const-string v3, ""

    .line 158
    .line 159
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 160
    .line 161
    .line 162
    :cond_4
    :goto_1
    return-void
.end method

.method public final Р(F)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->H:Lׅ/qj;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Lׅ/vp0;->x()V

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, Lׅ/qj;->А:Lׅ/ao1;

    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/ao1;->А()Lׅ/rj;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/zn1;->В()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    :try_start_0
    invoke-static {}, Lׅ/vp0;->x()V

    .line 23
    .line 24
    .line 25
    iget-object v1, v0, Lׅ/rj;->y:Lׅ/hi2;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1}, Lׅ/hi2;->Н()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    invoke-virtual {v1}, Lׅ/hi2;->Н()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    const-string v3, "Not connected to device"

    .line 40
    .line 41
    invoke-static {v3, v2}, Lׅ/vp0;->Н(Ljava/lang/String;Z)V

    .line 42
    .line 43
    .line 44
    iget-wide v1, v1, Lׅ/hi2;->o:D

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const-wide/16 v1, 0x0

    .line 48
    .line 49
    :goto_0
    float-to-double v3, p1

    .line 50
    cmpl-double p1, v1, v3

    .line 51
    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    invoke-virtual {v0, v3, v4}, Lׅ/rj;->Х(D)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    const-string v0, "CcPluginService"

    .line 60
    .line 61
    const-string v1, ""

    .line 62
    .line 63
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 64
    .line 65
    .line 66
    :cond_1
    return-void
.end method

.method public final Х(ILׅ/d51;)V
    .locals 4

    .line 1
    instance-of v0, p2, Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    check-cast p2, Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p()Lׅ/pz0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v0, v0, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 12
    .line 13
    iget-object v1, p0, Lׅ/jg0;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 14
    .line 15
    if-ne v0, v1, :cond_3

    .line 16
    .line 17
    const/16 v0, 0x10

    .line 18
    .line 19
    if-eq p1, v0, :cond_2

    .line 20
    .line 21
    const/16 v0, 0x11

    .line 22
    .line 23
    if-eq p1, v0, :cond_0

    .line 24
    .line 25
    const/16 v0, 0x13

    .line 26
    .line 27
    if-eq p1, v0, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 32
    .line 33
    .line 34
    iget-wide p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->c:J

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    const-wide/16 v1, 0x0

    .line 38
    .line 39
    cmp-long v3, p1, v1

    .line 40
    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    invoke-static {p1, p2, v0}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->native_register(JLcom/maxmpz/audioplayer/output/cc/CcPluginService;)V

    .line 44
    .line 45
    .line 46
    iput-wide v1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->c:J

    .line 47
    .line 48
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->b:Ljava/lang/Object;

    .line 49
    .line 50
    monitor-enter p1

    .line 51
    :try_start_0
    iput-object v0, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->a:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 52
    .line 53
    monitor-exit p1

    .line 54
    return-void

    .line 55
    :catchall_0
    move-exception p2

    .line 56
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    throw p2

    .line 58
    :cond_2
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->P(Lcom/maxmpz/audioplayer/processing/Pipeline2;)V

    .line 59
    .line 60
    .line 61
    :cond_3
    :goto_0
    return-void
.end method

.method public final о(Lׅ/rj;)V
    .locals 10

    .line 1
    :try_start_0
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p1, Lׅ/rj;->y:Lׅ/hi2;

    .line 5
    .line 6
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lׅ/hi2;->Н()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lׅ/hi2;->Н()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const-string v3, "Not connected to device"

    .line 21
    .line 22
    invoke-static {v3, v2}, Lׅ/vp0;->Н(Ljava/lang/String;Z)V

    .line 23
    .line 24
    .line 25
    iget-wide v2, p1, Lׅ/hi2;->o:D
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-wide v2, v0

    .line 29
    :goto_0
    invoke-static {v2, v3}, Ljava/lang/Double;->isNaN(D)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_2

    .line 34
    .line 35
    cmpg-double p1, v2, v0

    .line 36
    .line 37
    if-ltz p1, :cond_2

    .line 38
    .line 39
    invoke-static {v2, v3}, Ljava/lang/Double;->isInfinite(D)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iget-object v4, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 47
    .line 48
    double-to-float p1, v2

    .line 49
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    const/4 v9, 0x0

    .line 54
    const v6, 0x7f0d00e1

    .line 55
    .line 56
    .line 57
    const/16 v8, 0x1e0

    .line 58
    .line 59
    move-object v5, p0

    .line 60
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    :goto_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    const-string v0, "updateCurrentVolume IGNORE volume="

    .line 67
    .line 68
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const-string v0, "CcPluginService"

    .line 79
    .line 80
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 81
    .line 82
    .line 83
    :catchall_0
    return-void
.end method

.method public final р(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->p()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->K:Ljava/lang/Object;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iget-object v0, p0, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->P:Landroid/os/Handler;

    .line 9
    .line 10
    new-instance v1, Lׅ/xj;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1}, Lׅ/xj;-><init>(Lcom/maxmpz/audioplayer/output/cc/CcPluginService;Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw p1
.end method

.method public final у()V
    .locals 35

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "urn:x-cast:com.maxmpz.audioplayer"

    .line 4
    .line 5
    const-string v3, ":"

    .line 6
    .line 7
    const-string v4, "ws://"

    .line 8
    .line 9
    const-string v5, "http://"

    .line 10
    .line 11
    iget-object v0, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->H:Lׅ/qj;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto/16 :goto_a

    .line 16
    .line 17
    :cond_0
    invoke-static {}, Lׅ/vp0;->x()V

    .line 18
    .line 19
    .line 20
    iget-object v0, v0, Lׅ/qj;->А:Lׅ/ao1;

    .line 21
    .line 22
    invoke-virtual {v0}, Lׅ/ao1;->А()Lׅ/rj;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    iget-object v7, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р:Lׅ/z4;

    .line 27
    .line 28
    if-eqz v7, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0, v7}, Lׅ/ao1;->х(Lׅ/z4;)V

    .line 31
    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    iput-object v0, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р:Lׅ/z4;

    .line 35
    .line 36
    :cond_1
    const/4 v7, 0x0

    .line 37
    const-string v8, "CcPluginService"

    .line 38
    .line 39
    if-nez v6, :cond_2

    .line 40
    .line 41
    const-string v0, "continueSessionLoadOnGuiThread FAIL !castSession"

    .line 42
    .line 43
    invoke-static {v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v7}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    invoke-static {}, Lׅ/vp0;->x()V

    .line 51
    .line 52
    .line 53
    iget-object v9, v6, Lׅ/rj;->у:Lׅ/vb1;

    .line 54
    .line 55
    if-nez v9, :cond_3

    .line 56
    .line 57
    const-string v0, "continueSessionLoadOnGuiThread FAIL !remoteMediaClient"

    .line 58
    .line 59
    invoke-static {v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v7}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_3
    iget-object v0, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->С:Ljava/lang/String;

    .line 67
    .line 68
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    const-string v10, " !mPort="

    .line 73
    .line 74
    if-nez v0, :cond_16

    .line 75
    .line 76
    iget v0, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->o:I

    .line 77
    .line 78
    if-eqz v0, :cond_16

    .line 79
    .line 80
    iget v0, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->C:I

    .line 81
    .line 82
    if-nez v0, :cond_4

    .line 83
    .line 84
    goto/16 :goto_b

    .line 85
    .line 86
    :cond_4
    invoke-virtual {v1, v6}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о(Lׅ/rj;)V

    .line 87
    .line 88
    .line 89
    iget-object v11, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->g:Landroid/net/wifi/WifiManager$WifiLock;

    .line 90
    .line 91
    iget-object v12, v1, Lׅ/jg0;->B:Landroid/content/Context;

    .line 92
    .line 93
    const-string v13, ""

    .line 94
    .line 95
    if-nez v11, :cond_6

    .line 96
    .line 97
    :try_start_0
    const-string v0, "wifi"

    .line 98
    .line 99
    invoke-virtual {v12, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    check-cast v0, Landroid/net/wifi/WifiManager;

    .line 104
    .line 105
    const-string v14, "Poweramp Cast"

    .line 106
    .line 107
    const/4 v15, 0x3

    .line 108
    invoke-virtual {v0, v15, v14}, Landroid/net/wifi/WifiManager;->createWifiLock(ILjava/lang/String;)Landroid/net/wifi/WifiManager$WifiLock;

    .line 109
    .line 110
    .line 111
    move-result-object v14

    .line 112
    iput-object v14, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->g:Landroid/net/wifi/WifiManager$WifiLock;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 113
    .line 114
    if-eqz v14, :cond_5

    .line 115
    .line 116
    :try_start_1
    invoke-virtual {v14, v7}, Landroid/net/wifi/WifiManager$WifiLock;->setReferenceCounted(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :catchall_0
    move-exception v0

    .line 121
    move-object v11, v14

    .line 122
    goto :goto_1

    .line 123
    :cond_5
    :goto_0
    move-object v11, v14

    .line 124
    goto :goto_2

    .line 125
    :catchall_1
    move-exception v0

    .line 126
    :goto_1
    invoke-static {v8, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 127
    .line 128
    .line 129
    :cond_6
    :goto_2
    if-eqz v11, :cond_7

    .line 130
    .line 131
    :try_start_2
    invoke-virtual {v11}, Landroid/net/wifi/WifiManager$WifiLock;->acquire()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 132
    .line 133
    .line 134
    goto :goto_3

    .line 135
    :catchall_2
    move-exception v0

    .line 136
    invoke-static {v8, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 137
    .line 138
    .line 139
    :cond_7
    :goto_3
    iput-object v9, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->Р:Lׅ/vb1;

    .line 140
    .line 141
    :try_start_3
    new-instance v0, Lׅ/zj;

    .line 142
    .line 143
    invoke-direct {v0, v1}, Lׅ/zj;-><init>(Lcom/maxmpz/audioplayer/output/cc/CcPluginService;)V

    .line 144
    .line 145
    .line 146
    invoke-static {}, Lׅ/vp0;->x()V

    .line 147
    .line 148
    .line 149
    iget-object v11, v6, Lׅ/rj;->y:Lׅ/hi2;

    .line 150
    .line 151
    if-eqz v11, :cond_8

    .line 152
    .line 153
    invoke-virtual {v11}, Lׅ/hi2;->Н()Z

    .line 154
    .line 155
    .line 156
    move-result v14

    .line 157
    if-eqz v14, :cond_8

    .line 158
    .line 159
    invoke-virtual {v11, v2, v0}, Lׅ/hi2;->K(Ljava/lang/String;Lׅ/oj;)Lׅ/ew0;
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 160
    .line 161
    .line 162
    goto :goto_4

    .line 163
    :catch_0
    move-exception v0

    .line 164
    invoke-static {v8, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 165
    .line 166
    .line 167
    :cond_8
    :goto_4
    new-instance v0, Lׅ/bk;

    .line 168
    .line 169
    invoke-direct {v0, v1, v6}, Lׅ/bk;-><init>(Lcom/maxmpz/audioplayer/output/cc/CcPluginService;Lׅ/rj;)V

    .line 170
    .line 171
    .line 172
    iput-object v0, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->h:Lׅ/bk;

    .line 173
    .line 174
    invoke-static {}, Lׅ/vp0;->x()V

    .line 175
    .line 176
    .line 177
    iget-object v2, v6, Lׅ/rj;->A:Ljava/util/HashSet;

    .line 178
    .line 179
    invoke-virtual {v2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    new-instance v0, Lorg/json/JSONObject;

    .line 183
    .line 184
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 185
    .line 186
    .line 187
    :try_start_4
    const-string v2, "msg"

    .line 188
    .line 189
    const-string v11, "INIT"

    .line 190
    .line 191
    invoke-virtual {v0, v2, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 192
    .line 193
    .line 194
    const-string v2, "output_buf_ms"

    .line 195
    .line 196
    iget v11, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->f:I

    .line 197
    .line 198
    invoke-virtual {v0, v2, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 199
    .line 200
    .line 201
    const-string v2, "sample_rate"

    .line 202
    .line 203
    iget v11, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->i:I

    .line 204
    .line 205
    invoke-virtual {v0, v2, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 206
    .line 207
    .line 208
    const-string v2, "sample_fmt"

    .line 209
    .line 210
    iget v11, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->j:I

    .line 211
    .line 212
    const/16 v14, 0x13

    .line 213
    .line 214
    if-ne v11, v14, :cond_9

    .line 215
    .line 216
    const/16 v11, 0x14

    .line 217
    .line 218
    :cond_9
    invoke-virtual {v0, v2, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 219
    .line 220
    .line 221
    const-string v2, "build"

    .line 222
    .line 223
    const-class v11, Lcom/maxmpz/audioplayer/Application;

    .line 224
    .line 225
    invoke-static {v12, v11}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 226
    .line 227
    .line 228
    move-result-object v11

    .line 229
    check-cast v11, Lcom/maxmpz/audioplayer/Application;

    .line 230
    .line 231
    invoke-static {v11}, Lcom/maxmpz/app/base/BaseApplication;->О(Landroid/content/Context;)I

    .line 232
    .line 233
    .line 234
    move-result v11

    .line 235
    invoke-virtual {v0, v2, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 236
    .line 237
    .line 238
    const-string v2, "uri"

    .line 239
    .line 240
    new-instance v11, Ljava/lang/StringBuilder;

    .line 241
    .line 242
    invoke-direct {v11, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    iget-object v12, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->С:Ljava/lang/String;

    .line 246
    .line 247
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    iget v12, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->o:I

    .line 254
    .line 255
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v11

    .line 262
    invoke-virtual {v0, v2, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 263
    .line 264
    .line 265
    const-string v2, "force_cc_aa"

    .line 266
    .line 267
    iget-boolean v11, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->e:Z

    .line 268
    .line 269
    invoke-virtual {v0, v2, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 270
    .line 271
    .line 272
    new-instance v2, Ljava/lang/StringBuilder;

    .line 273
    .line 274
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    iget-object v4, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->С:Ljava/lang/String;

    .line 278
    .line 279
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    iget v4, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->C:I

    .line 286
    .line 287
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    const-string v4, "/"

    .line 291
    .line 292
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    const-string v4, "ws_uri"

    .line 300
    .line 301
    invoke-virtual {v0, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_1

    .line 302
    .line 303
    .line 304
    goto :goto_5

    .line 305
    :catch_1
    nop

    .line 306
    :goto_5
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-virtual {v6, v0}, Lׅ/rj;->х(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    iget-object v0, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->p:Lׅ/ak;

    .line 314
    .line 315
    if-nez v0, :cond_a

    .line 316
    .line 317
    new-instance v0, Lׅ/ak;

    .line 318
    .line 319
    invoke-direct {v0, v7, v1}, Lׅ/ak;-><init>(ILjava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    iput-object v0, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->p:Lׅ/ak;

    .line 323
    .line 324
    invoke-virtual {v9, v0}, Lׅ/vb1;->Р(Lׅ/ak;)V

    .line 325
    .line 326
    .line 327
    :cond_a
    iget-object v0, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->О:Lcom/maxmpz/widget/StateBus;

    .line 328
    .line 329
    if-eqz v0, :cond_15

    .line 330
    .line 331
    const v2, 0x7f0d00a2

    .line 332
    .line 333
    .line 334
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    check-cast v0, Lׅ/m22;

    .line 339
    .line 340
    if-eqz v0, :cond_15

    .line 341
    .line 342
    iget-object v2, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->Р:Lׅ/vb1;

    .line 343
    .line 344
    if-nez v2, :cond_b

    .line 345
    .line 346
    const-string v0, "loadTrackIntoCC IGNORE !mRemoteMediaClient"

    .line 347
    .line 348
    invoke-static {v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 349
    .line 350
    .line 351
    goto/16 :goto_a

    .line 352
    .line 353
    :cond_b
    iget-object v4, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->С:Ljava/lang/String;

    .line 354
    .line 355
    invoke-static {v4}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 356
    .line 357
    .line 358
    move-result v4

    .line 359
    if-nez v4, :cond_14

    .line 360
    .line 361
    iget v4, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->o:I

    .line 362
    .line 363
    if-nez v4, :cond_c

    .line 364
    .line 365
    goto/16 :goto_9

    .line 366
    .line 367
    :cond_c
    iget-object v4, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->О:Lcom/maxmpz/widget/StateBus;

    .line 368
    .line 369
    if-nez v4, :cond_d

    .line 370
    .line 371
    goto/16 :goto_a

    .line 372
    .line 373
    :cond_d
    const v6, 0x7f0d00c2

    .line 374
    .line 375
    .line 376
    invoke-interface {v4, v6}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v6

    .line 380
    invoke-virtual {v1, v0, v6, v7}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->Н(Lׅ/m22;Ljava/lang/String;Z)Lcom/google/android/gms/cast/MediaMetadata;

    .line 381
    .line 382
    .line 383
    move-result-object v18

    .line 384
    new-instance v6, Ljava/lang/StringBuilder;

    .line 385
    .line 386
    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    iget-object v5, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->С:Ljava/lang/String;

    .line 390
    .line 391
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    iget v3, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->o:I

    .line 398
    .line 399
    const-string v5, "/wav"

    .line 400
    .line 401
    invoke-static {v3, v5, v6}, Lׅ/hw1;->у(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v15

    .line 405
    const v3, 0x7f0d00aa

    .line 406
    .line 407
    .line 408
    invoke-interface {v4, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 409
    .line 410
    .line 411
    move-result v3

    .line 412
    invoke-static {v7, v3}, Ljava/lang/Math;->max(II)I

    .line 413
    .line 414
    .line 415
    move-result v3

    .line 416
    invoke-virtual {v0}, Lׅ/m22;->Н()I

    .line 417
    .line 418
    .line 419
    move-result v0

    .line 420
    int-to-float v0, v0

    .line 421
    const/high16 v5, 0x43fa0000    # 500.0f

    .line 422
    .line 423
    add-float/2addr v0, v5

    .line 424
    const/high16 v5, 0x447a0000    # 1000.0f

    .line 425
    .line 426
    div-float/2addr v0, v5

    .line 427
    float-to-int v5, v0

    .line 428
    new-instance v6, Lorg/json/JSONObject;

    .line 429
    .line 430
    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    .line 431
    .line 432
    .line 433
    const v0, 0x7f0d00a8

    .line 434
    .line 435
    .line 436
    invoke-interface {v4, v0}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 437
    .line 438
    .line 439
    move-result v0

    .line 440
    const v7, 0x7f0d00a9

    .line 441
    .line 442
    .line 443
    invoke-interface {v4, v7}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 444
    .line 445
    .line 446
    move-result v4

    .line 447
    if-eqz v0, :cond_e

    .line 448
    .line 449
    :try_start_5
    const-string v7, "shuffle"

    .line 450
    .line 451
    invoke-virtual {v6, v7, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_5
    .catch Lorg/json/JSONException; {:try_start_5 .. :try_end_5} :catch_2

    .line 452
    .line 453
    .line 454
    goto :goto_6

    .line 455
    :catch_2
    move-exception v0

    .line 456
    invoke-static {v8, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 457
    .line 458
    .line 459
    :cond_e
    :goto_6
    if-eqz v4, :cond_f

    .line 460
    .line 461
    :try_start_6
    const-string v0, "repeat"

    .line 462
    .line 463
    invoke-virtual {v6, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_6
    .catch Lorg/json/JSONException; {:try_start_6 .. :try_end_6} :catch_3

    .line 464
    .line 465
    .line 466
    goto :goto_7

    .line 467
    :catch_3
    move-exception v0

    .line 468
    invoke-static {v8, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 469
    .line 470
    .line 471
    :cond_f
    :goto_7
    int-to-long v4, v5

    .line 472
    const-wide/16 v7, 0x3e8

    .line 473
    .line 474
    mul-long v19, v4, v7

    .line 475
    .line 476
    const-wide/16 v4, 0x0

    .line 477
    .line 478
    cmp-long v0, v19, v4

    .line 479
    .line 480
    if-gez v0, :cond_11

    .line 481
    .line 482
    const-wide/16 v4, -0x1

    .line 483
    .line 484
    cmp-long v0, v19, v4

    .line 485
    .line 486
    if-nez v0, :cond_10

    .line 487
    .line 488
    goto :goto_8

    .line 489
    :cond_10
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 490
    .line 491
    const-string v2, "Invalid stream duration"

    .line 492
    .line 493
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    throw v0

    .line 497
    :cond_11
    :goto_8
    new-instance v14, Lcom/google/android/gms/cast/MediaInfo;

    .line 498
    .line 499
    const/16 v32, 0x0

    .line 500
    .line 501
    const/16 v33, 0x0

    .line 502
    .line 503
    const/16 v16, 0x1

    .line 504
    .line 505
    const-string v17, "audio/wav"

    .line 506
    .line 507
    const/16 v21, 0x0

    .line 508
    .line 509
    const/16 v22, 0x0

    .line 510
    .line 511
    const/16 v23, 0x0

    .line 512
    .line 513
    const/16 v24, 0x0

    .line 514
    .line 515
    const/16 v25, 0x0

    .line 516
    .line 517
    const/16 v26, 0x0

    .line 518
    .line 519
    const/16 v27, 0x0

    .line 520
    .line 521
    const-wide/16 v28, -0x1

    .line 522
    .line 523
    const/16 v30, 0x0

    .line 524
    .line 525
    const/16 v31, 0x0

    .line 526
    .line 527
    invoke-direct/range {v14 .. v33}, Lcom/google/android/gms/cast/MediaInfo;-><init>(Ljava/lang/String;ILjava/lang/String;Lcom/google/android/gms/cast/MediaMetadata;JLjava/util/ArrayList;Lcom/google/android/gms/cast/TextTrackStyle;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Lcom/google/android/gms/cast/VastAdsRequest;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    move-object/from16 v20, v14

    .line 531
    .line 532
    int-to-long v3, v3

    .line 533
    sget-object v22, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 534
    .line 535
    const-wide/high16 v7, 0x4000000000000000L    # 2.0

    .line 536
    .line 537
    const-wide/high16 v9, 0x3ff0000000000000L    # 1.0

    .line 538
    .line 539
    invoke-static {v9, v10, v7, v8}, Ljava/lang/Double;->compare(DD)I

    .line 540
    .line 541
    .line 542
    move-result v0

    .line 543
    if-gtz v0, :cond_13

    .line 544
    .line 545
    const-wide/high16 v7, 0x3fe0000000000000L    # 0.5

    .line 546
    .line 547
    invoke-static {v9, v10, v7, v8}, Ljava/lang/Double;->compare(DD)I

    .line 548
    .line 549
    .line 550
    move-result v0

    .line 551
    if-ltz v0, :cond_13

    .line 552
    .line 553
    new-instance v19, Lcom/google/android/gms/cast/MediaLoadRequestData;

    .line 554
    .line 555
    const/16 v32, 0x0

    .line 556
    .line 557
    const-wide/16 v33, 0x0

    .line 558
    .line 559
    const/16 v21, 0x0

    .line 560
    .line 561
    const/16 v27, 0x0

    .line 562
    .line 563
    const/16 v29, 0x0

    .line 564
    .line 565
    const/16 v30, 0x0

    .line 566
    .line 567
    const/16 v31, 0x0

    .line 568
    .line 569
    move-wide/from16 v23, v3

    .line 570
    .line 571
    move-object/from16 v28, v6

    .line 572
    .line 573
    move-wide/from16 v25, v9

    .line 574
    .line 575
    invoke-direct/range {v19 .. v34}, Lcom/google/android/gms/cast/MediaLoadRequestData;-><init>(Lcom/google/android/gms/cast/MediaInfo;Lcom/google/android/gms/cast/MediaQueueData;Ljava/lang/Boolean;JD[JLorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 576
    .line 577
    .line 578
    move-object/from16 v0, v19

    .line 579
    .line 580
    invoke-static {}, Lׅ/vp0;->x()V

    .line 581
    .line 582
    .line 583
    invoke-virtual {v2}, Lׅ/vb1;->o()Z

    .line 584
    .line 585
    .line 586
    move-result v3

    .line 587
    if-nez v3, :cond_12

    .line 588
    .line 589
    invoke-static {}, Lׅ/vb1;->О()Lׅ/ox1;

    .line 590
    .line 591
    .line 592
    goto :goto_a

    .line 593
    :cond_12
    new-instance v3, Lׅ/tf2;

    .line 594
    .line 595
    const/4 v4, 0x1

    .line 596
    invoke-direct {v3, v2, v0, v4}, Lׅ/tf2;-><init>(Lׅ/vb1;Ljava/lang/Object;I)V

    .line 597
    .line 598
    .line 599
    invoke-static {v3}, Lׅ/vb1;->C(Lׅ/rh2;)V

    .line 600
    .line 601
    .line 602
    goto :goto_a

    .line 603
    :cond_13
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 604
    .line 605
    const-string v2, "playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX"

    .line 606
    .line 607
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 608
    .line 609
    .line 610
    throw v0

    .line 611
    :cond_14
    :goto_9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 612
    .line 613
    const-string v2, "loadTrackIntoCC !mIp="

    .line 614
    .line 615
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 616
    .line 617
    .line 618
    iget-object v2, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->С:Ljava/lang/String;

    .line 619
    .line 620
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 621
    .line 622
    .line 623
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 624
    .line 625
    .line 626
    iget v2, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->o:I

    .line 627
    .line 628
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 629
    .line 630
    .line 631
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 632
    .line 633
    .line 634
    move-result-object v0

    .line 635
    invoke-static {v8, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 636
    .line 637
    .line 638
    :cond_15
    :goto_a
    return-void

    .line 639
    :cond_16
    :goto_b
    new-instance v0, Ljava/lang/StringBuilder;

    .line 640
    .line 641
    const-string v2, "continueSessionLoadOnGuiThread FAIL !mIp="

    .line 642
    .line 643
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 644
    .line 645
    .line 646
    iget-object v2, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->С:Ljava/lang/String;

    .line 647
    .line 648
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 649
    .line 650
    .line 651
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 652
    .line 653
    .line 654
    iget v2, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->o:I

    .line 655
    .line 656
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 657
    .line 658
    .line 659
    const-string v2, " !mWSPort="

    .line 660
    .line 661
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 662
    .line 663
    .line 664
    iget v2, v1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->C:I

    .line 665
    .line 666
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 667
    .line 668
    .line 669
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 670
    .line 671
    .line 672
    move-result-object v0

    .line 673
    invoke-static {v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 674
    .line 675
    .line 676
    invoke-virtual {v1, v7}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->р(Z)V

    .line 677
    .line 678
    .line 679
    return-void
.end method
