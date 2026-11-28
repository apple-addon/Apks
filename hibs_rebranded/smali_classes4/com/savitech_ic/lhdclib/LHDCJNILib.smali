.class final Lcom/savitech_ic/lhdclib/LHDCJNILib;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static final LHDC_BLOCK_SIZE:I = 0x200

.field private static final TAG:Ljava/lang/String; = "LHDCJNILib"

.field private static currentConf:Lcom/savitech_ic/lhdclib/LHDCConf;

.field private static encIsStart:Z

.field private static fileData:[B

.field private static fileEnding:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "lhdc"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCJNILib;->currentConf:Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    sput-boolean v0, Lcom/savitech_ic/lhdclib/LHDCJNILib;->encIsStart:Z

    .line 11
    .line 12
    new-array v1, v0, [B

    .line 13
    .line 14
    sput-object v1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->fileData:[B

    .line 15
    .line 16
    sput-boolean v0, Lcom/savitech_ic/lhdclib/LHDCJNILib;->fileEnding:Z

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synchronized native LHDC_Close()V
.end method

.method private static synchronized native LHDC_Encode([B)[B
.end method

.method private static synchronized native LHDC_LoadQualityTable([B)I
.end method

.method private static synchronized native LHDC_Open(Lcom/savitech_ic/lhdclib/LHDCConf;)V
.end method

.method public static synchronized native LHDC_ResetLHDCEncAlignmentBuf()V
.end method

.method private static synchronized native LHDC_SetBitRate(I)V
.end method

.method public static synchronized native _verifyFirmware([B)Z
.end method

.method public static native dldr_exit()V
.end method

.method public static native dldr_init([B)I
.end method

.method public static native dldr_poll()I
.end method

.method public static native dldr_remaining_jobs()I
.end method

.method public static declared-synchronized encFrames([B)[B
    .locals 2

    .line 1
    const-class v0, Lcom/savitech_ic/lhdclib/LHDCJNILib;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-boolean v1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->encIsStart:Z

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-static {p0}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->LHDC_Encode([B)[B

    .line 9
    .line 10
    .line 11
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :goto_0
    monitor-exit v0

    .line 17
    return-object p0

    .line 18
    :goto_1
    monitor-exit v0

    .line 19
    throw p0
.end method

.method public static declared-synchronized encStart(Lcom/savitech_ic/lhdclib/LHDCConf;)V
    .locals 2

    .line 1
    const-class v0, Lcom/savitech_ic/lhdclib/LHDCJNILib;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-boolean v1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->encIsStart:Z

    .line 5
    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    sput-object p0, Lcom/savitech_ic/lhdclib/LHDCJNILib;->currentConf:Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/savitech_ic/lhdclib/LHDCConf;->QualityTable:[B

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-static {p0}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->LHDC_LoadQualityTable([B)I

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCJNILib;->currentConf:Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 21
    .line 22
    invoke-static {p0}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->LHDC_Open(Lcom/savitech_ic/lhdclib/LHDCConf;)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    sput-boolean p0, Lcom/savitech_ic/lhdclib/LHDCJNILib;->encIsStart:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    :cond_1
    monitor-exit v0

    .line 29
    return-void

    .line 30
    :goto_1
    monitor-exit v0

    .line 31
    throw p0
.end method

.method public static declared-synchronized encStop()V
    .locals 2

    .line 1
    const-class v0, Lcom/savitech_ic/lhdclib/LHDCJNILib;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-boolean v1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->encIsStart:Z

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->LHDC_Close()V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    sput-boolean v1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->encIsStart:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :goto_1
    monitor-exit v0

    .line 20
    throw v1
.end method

.method public static eventNotifyEntery(I[B)V
    .locals 14

    .line 1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->sharedLib()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const v1, 0x8001

    .line 9
    .line 10
    .line 11
    if-eq p0, v1, :cond_2

    .line 12
    .line 13
    packed-switch p0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x1b

    .line 17
    .line 18
    packed-switch p0, :pswitch_data_1

    .line 19
    .line 20
    .line 21
    goto/16 :goto_1

    .line 22
    .line 23
    :pswitch_0
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object p1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getShort()S

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    new-instance p1, Landroid/os/Bundle;

    .line 38
    .line 39
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p1, v1, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->ResetStream:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 50
    .line 51
    invoke-virtual {v0, p0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_1

    .line 55
    .line 56
    :pswitch_1
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    sget-object p1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 61
    .line 62
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    new-instance p1, Landroid/os/Bundle;

    .line 71
    .line 72
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {p1, v1, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 80
    .line 81
    .line 82
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->AllowBufferSizeUpdated:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 83
    .line 84
    invoke-virtual {v0, p0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    goto/16 :goto_1

    .line 88
    .line 89
    :pswitch_2
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    sget-object p1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 94
    .line 95
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    new-instance p1, Landroid/os/Bundle;

    .line 104
    .line 105
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {p1, v1, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 113
    .line 114
    .line 115
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->AllowFrameSizeUpdate:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 116
    .line 117
    invoke-virtual {v0, p0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    goto/16 :goto_1

    .line 121
    .line 122
    :pswitch_3
    const/16 p0, 0x12

    .line 123
    .line 124
    invoke-static {p0, p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getParaInteger(I[B)I

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->TAG:Ljava/lang/String;

    .line 129
    .line 130
    new-instance v2, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 133
    .line 134
    .line 135
    const-string v3, "Test result => "

    .line 136
    .line 137
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 148
    .line 149
    .line 150
    new-instance v1, Landroid/os/Bundle;

    .line 151
    .line 152
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 153
    .line 154
    .line 155
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    invoke-virtual {v1, p0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 160
    .line 161
    .line 162
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->TestResultNotify:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 163
    .line 164
    invoke-virtual {v0, p0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    goto/16 :goto_1

    .line 168
    .line 169
    :pswitch_4
    const/16 p0, 0x11

    .line 170
    .line 171
    invoke-static {p0, p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getParaInteger(I[B)I

    .line 172
    .line 173
    .line 174
    move-result p1

    .line 175
    new-instance v1, Landroid/os/Bundle;

    .line 176
    .line 177
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 178
    .line 179
    .line 180
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    invoke-virtual {v1, p0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 185
    .line 186
    .line 187
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->ButtonNotify:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 188
    .line 189
    invoke-virtual {v0, p0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCJNILib;->TAG:Ljava/lang/String;

    .line 193
    .line 194
    new-instance v0, Ljava/lang/StringBuilder;

    .line 195
    .line 196
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 197
    .line 198
    .line 199
    const-string v1, "Button Notify value => "

    .line 200
    .line 201
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    invoke-static {p0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 212
    .line 213
    .line 214
    goto/16 :goto_1

    .line 215
    .line 216
    :pswitch_5
    const/4 p0, 0x2

    .line 217
    invoke-static {p0, p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getParaString(I[B)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    sget-object p1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->TAG:Ljava/lang/String;

    .line 222
    .line 223
    new-instance v0, Ljava/lang/StringBuilder;

    .line 224
    .line 225
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 226
    .line 227
    .line 228
    const-string v1, "I Got ID_NOTIFY_ERROR : "

    .line 229
    .line 230
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    invoke-static {p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 241
    .line 242
    .line 243
    goto/16 :goto_1

    .line 244
    .line 245
    :pswitch_6
    const/16 p0, 0x8

    .line 246
    .line 247
    invoke-static {p0, p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getParaInteger(I[B)I

    .line 248
    .line 249
    .line 250
    move-result p1

    .line 251
    new-instance v1, Landroid/os/Bundle;

    .line 252
    .line 253
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 254
    .line 255
    .line 256
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    invoke-virtual {v1, p0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 261
    .line 262
    .line 263
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->StreamStatusChanged:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 264
    .line 265
    invoke-virtual {v0, p0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCJNILib;->TAG:Ljava/lang/String;

    .line 269
    .line 270
    new-instance v0, Ljava/lang/StringBuilder;

    .line 271
    .line 272
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 273
    .line 274
    .line 275
    const-string v1, "Stream state => "

    .line 276
    .line 277
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    if-nez p1, :cond_1

    .line 281
    .line 282
    const-string p1, "stop"

    .line 283
    .line 284
    goto :goto_0

    .line 285
    :cond_1
    const-string p1, "start"

    .line 286
    .line 287
    :goto_0
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 295
    .line 296
    .line 297
    goto/16 :goto_1

    .line 298
    .line 299
    :pswitch_7
    const/4 p0, 0x7

    .line 300
    invoke-static {p0, p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getParaInteger(I[B)I

    .line 301
    .line 302
    .line 303
    move-result p1

    .line 304
    new-instance v1, Landroid/os/Bundle;

    .line 305
    .line 306
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 307
    .line 308
    .line 309
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    invoke-virtual {v1, p0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 314
    .line 315
    .line 316
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->VolumeUpdated:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 317
    .line 318
    invoke-virtual {v0, p0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCJNILib;->TAG:Ljava/lang/String;

    .line 322
    .line 323
    new-instance v0, Ljava/lang/StringBuilder;

    .line 324
    .line 325
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 326
    .line 327
    .line 328
    const-string v1, "Volume value => "

    .line 329
    .line 330
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object p1

    .line 340
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 341
    .line 342
    .line 343
    goto/16 :goto_1

    .line 344
    .line 345
    :pswitch_8
    const/16 p0, 0x9

    .line 346
    .line 347
    invoke-static {p0, p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getParaString(I[B)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    const/16 v2, 0xa

    .line 352
    .line 353
    invoke-static {v2, p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getParaString(I[B)Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    const/16 v4, 0xb

    .line 358
    .line 359
    invoke-static {v4, p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getParaString(I[B)Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v5

    .line 363
    const/16 v6, 0xc

    .line 364
    .line 365
    invoke-static {v6, p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getParaString(I[B)Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v7

    .line 369
    const/16 v8, 0xd

    .line 370
    .line 371
    invoke-static {v8, p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getParaString(I[B)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v9

    .line 375
    const/4 v10, 0x4

    .line 376
    invoke-static {v10, p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getParaString(I[B)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v11

    .line 380
    const/16 v12, 0x19

    .line 381
    .line 382
    invoke-static {v12, p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getParaInteger(I[B)I

    .line 383
    .line 384
    .line 385
    move-result p1

    .line 386
    new-instance v13, Landroid/os/Bundle;

    .line 387
    .line 388
    invoke-direct {v13}, Landroid/os/Bundle;-><init>()V

    .line 389
    .line 390
    .line 391
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object p0

    .line 395
    invoke-virtual {v13, p0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object p0

    .line 402
    invoke-virtual {v13, p0, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object p0

    .line 409
    invoke-virtual {v13, p0, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object p0

    .line 416
    invoke-virtual {v13, p0, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object p0

    .line 423
    invoke-virtual {v13, p0, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object p0

    .line 430
    invoke-virtual {v13, p0, v11}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    invoke-static {v12}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object p0

    .line 437
    invoke-virtual {v13, p0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 438
    .line 439
    .line 440
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->SessionOpenSuccess:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 441
    .line 442
    invoke-virtual {v0, p0, v13}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 443
    .line 444
    .line 445
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCJNILib;->TAG:Ljava/lang/String;

    .line 446
    .line 447
    new-instance p1, Ljava/lang/StringBuilder;

    .line 448
    .line 449
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 450
    .line 451
    .line 452
    const-string v0, "Session Notify["

    .line 453
    .line 454
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 455
    .line 456
    .line 457
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 458
    .line 459
    .line 460
    const-string v0, "]/["

    .line 461
    .line 462
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 463
    .line 464
    .line 465
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 466
    .line 467
    .line 468
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 469
    .line 470
    .line 471
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 472
    .line 473
    .line 474
    const-string v0, "]"

    .line 475
    .line 476
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 477
    .line 478
    .line 479
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object p1

    .line 483
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 484
    .line 485
    .line 486
    goto :goto_1

    .line 487
    :cond_2
    const/16 p0, 0x15

    .line 488
    .line 489
    invoke-static {p0, p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getParaBinary(I[B)[B

    .line 490
    .line 491
    .line 492
    move-result-object p1

    .line 493
    array-length v1, p1

    .line 494
    if-lez v1, :cond_4

    .line 495
    .line 496
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCJNILib;->fileData:[B

    .line 497
    .line 498
    const/4 v0, 0x0

    .line 499
    if-nez p0, :cond_3

    .line 500
    .line 501
    array-length p0, p1

    .line 502
    new-array p0, p0, [B

    .line 503
    .line 504
    sput-object p0, Lcom/savitech_ic/lhdclib/LHDCJNILib;->fileData:[B

    .line 505
    .line 506
    array-length v1, p1

    .line 507
    invoke-static {p1, v0, p0, v0, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 508
    .line 509
    .line 510
    goto :goto_1

    .line 511
    :cond_3
    array-length v1, p0

    .line 512
    array-length v2, p1

    .line 513
    add-int/2addr v1, v2

    .line 514
    new-array v1, v1, [B

    .line 515
    .line 516
    sput-object v1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->fileData:[B

    .line 517
    .line 518
    array-length v2, p0

    .line 519
    invoke-static {p0, v0, v1, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 520
    .line 521
    .line 522
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->fileData:[B

    .line 523
    .line 524
    array-length p0, p0

    .line 525
    array-length v2, p1

    .line 526
    invoke-static {p1, v0, v1, p0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 527
    .line 528
    .line 529
    goto :goto_1

    .line 530
    :cond_4
    new-instance p1, Landroid/os/Bundle;

    .line 531
    .line 532
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 533
    .line 534
    .line 535
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object p0

    .line 539
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->fileData:[B

    .line 540
    .line 541
    invoke-virtual {p1, p0, v1}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 542
    .line 543
    .line 544
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->FileTransferEnd:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 545
    .line 546
    invoke-virtual {v0, p0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 547
    .line 548
    .line 549
    const/4 p0, 0x1

    .line 550
    sput-boolean p0, Lcom/savitech_ic/lhdclib/LHDCJNILib;->fileEnding:Z

    .line 551
    .line 552
    const/4 p0, 0x0

    .line 553
    sput-object p0, Lcom/savitech_ic/lhdclib/LHDCJNILib;->fileData:[B

    .line 554
    .line 555
    :goto_1
    return-void

    .line 556
    nop

    .line 557
    :pswitch_data_0
    .packed-switch 0xca
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    :pswitch_data_1
    .packed-switch 0xd2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static declared-synchronized fileIsReady()Z
    .locals 2

    .line 1
    const-class v0, Lcom/savitech_ic/lhdclib/LHDCJNILib;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-boolean v1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->fileEnding:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0

    .line 10
    throw v1
.end method

.method public static declared-synchronized getBytesNumberPerFrame()I
    .locals 3

    .line 1
    const-class v0, Lcom/savitech_ic/lhdclib/LHDCJNILib;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->currentConf:Lcom/savitech_ic/lhdclib/LHDCConf;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    :try_start_1
    invoke-virtual {v1}, Lcom/savitech_ic/lhdclib/LHDCConf;->getBytesPerSample()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    sget-object v2, Lcom/savitech_ic/lhdclib/LHDCJNILib;->currentConf:Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 16
    .line 17
    iget v2, v2, Lcom/savitech_ic/lhdclib/LHDCConf;->Channels:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    .line 19
    mul-int/lit16 v2, v2, 0x200

    .line 20
    .line 21
    mul-int v2, v2, v1

    .line 22
    .line 23
    monitor-exit v0

    .line 24
    return v2

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    monitor-exit v0

    .line 27
    throw v1
.end method

.method public static synchronized native getFirmwareInformation([B)Lcom/savitech_ic/lhdclib/LHDCFwInfo;
.end method

.method public static native getParaBinary(I[B)[B
.end method

.method public static native getParaInteger(I[B)I
.end method

.method public static native getParaString(I[B)Ljava/lang/String;
.end method

.method public static native isSupport24Bits()Z
.end method

.method public static native isSupport96KSR()Z
.end method

.method public static native isSupportedFrame()Z
.end method

.method public static native isSupportedVolumeChanged()Z
.end method

.method public static native packageCloseSession()[B
.end method

.method public static native packageDataStream([BI)[B
.end method

.method public static native packageDataStreamWithFrame(I[BI)[B
.end method

.method public static native packageGetVolume()[B
.end method

.method public static native packageOpenSession(Ljava/lang/String;)[B
.end method

.method public static native packageReadFile(Ljava/lang/String;)[B
.end method

.method public static native packageSetVolume(I)[B
.end method

.method public static native packageStartStream(II)[B
.end method

.method public static native packageStartTestStream(II)[B
.end method

.method public static native packageStopStream()[B
.end method

.method public static native packageUnblockData()[B
.end method

.method public static native parseRecvCommand([BI)V
.end method

.method public static native protocolExit()V
.end method

.method public static native protocolInit()V
.end method

.method public static declared-synchronized resetFileDataTransfer()V
    .locals 2

    .line 1
    const-class v0, Lcom/savitech_ic/lhdclib/LHDCJNILib;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    sput-object v1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->fileData:[B

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    sput-boolean v1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->fileEnding:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0

    .line 14
    throw v1
.end method

.method public static declared-synchronized setBitRate(I)V
    .locals 1

    .line 1
    const-class v0, Lcom/savitech_ic/lhdclib/LHDCJNILib;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p0}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->LHDC_SetBitRate(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit v0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p0

    .line 10
    monitor-exit v0

    .line 11
    throw p0
.end method

.method public static native setFrameNo(I)V
.end method

.method private static writeUpgradeFwJob([B)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->sharedLib()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCJNILib;->TAG:Ljava/lang/String;

    .line 8
    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v3, "Send job"

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    aget-byte v3, p0, v3

    .line 21
    .line 22
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v3, "/"

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const/4 v4, 0x1

    .line 31
    aget-byte v4, p0, v4

    .line 32
    .line 33
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const/4 v3, 0x2

    .line 40
    aget-byte v3, p0, v3

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, p0}, Lcom/savitech_ic/lhdclib/LHDCLib;->writeCmd([B)V

    .line 53
    .line 54
    .line 55
    :cond_0
    return-void
.end method
