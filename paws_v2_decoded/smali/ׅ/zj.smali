.class public final Lׅ/zj;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/oj;


# instance fields
.field public final synthetic В:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/output/cc/CcPluginService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/zj;->В:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final В(Ljava/lang/String;)V
    .locals 9

    .line 1
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-lez v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static {v0}, Ljava/lang/Character;->isDigit(C)Z

    .line 19
    .line 20
    .line 21
    move-result v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/16 v0, 0xa

    .line 25
    .line 26
    :try_start_1
    invoke-static {p1, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget-object v2, p0, Lׅ/zj;->В:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 31
    .line 32
    iget-object v2, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 33
    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    monitor-enter v2
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 37
    :try_start_2
    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/Object;->notify()V

    .line 41
    .line 42
    .line 43
    monitor-exit v2

    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 47
    :try_start_3
    throw v0
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_0

    .line 48
    :catch_0
    move-exception v0

    .line 49
    goto/16 :goto_0

    .line 50
    .line 51
    :catch_1
    move-exception v0

    .line 52
    :try_start_4
    const-string v2, "CcPluginService"

    .line 53
    .line 54
    const-string v3, ""

    .line 55
    .line 56
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 57
    .line 58
    .line 59
    :cond_0
    new-instance v0, Lorg/json/JSONObject;

    .line 60
    .line 61
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string v2, "msg"

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-eqz v3, :cond_3

    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    sparse-switch v3, :sswitch_data_0

    .line 81
    .line 82
    .line 83
    goto/16 :goto_1

    .line 84
    .line 85
    :sswitch_0
    const-string v0, "PAUSE"

    .line 86
    .line 87
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_3

    .line 92
    .line 93
    iget-object v2, p0, Lׅ/zj;->В:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 94
    .line 95
    iget-object v1, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 96
    .line 97
    const-string v6, "handleCCPause"

    .line 98
    .line 99
    const v3, 0x7f0d00cc

    .line 100
    .line 101
    .line 102
    const/4 v4, 0x0

    .line 103
    const/4 v5, 0x0

    .line 104
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_1

    .line 108
    .line 109
    :sswitch_1
    const-string v0, "STOP"

    .line 110
    .line 111
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_3

    .line 116
    .line 117
    iget-object v2, p0, Lׅ/zj;->В:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 118
    .line 119
    iget-object v1, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 120
    .line 121
    const-string v6, "handleCCStop"

    .line 122
    .line 123
    const v3, 0x7f0d00cc

    .line 124
    .line 125
    .line 126
    const/4 v4, 0x0

    .line 127
    const/4 v5, 0x0

    .line 128
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    goto/16 :goto_1

    .line 132
    .line 133
    :sswitch_2
    const-string v3, "SEEK"

    .line 134
    .line 135
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    if-eqz v2, :cond_3

    .line 140
    .line 141
    iget-object v4, p0, Lׅ/zj;->В:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 142
    .line 143
    const-string v2, "pos_ms"

    .line 144
    .line 145
    const/4 v3, -0x1

    .line 146
    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 147
    .line 148
    .line 149
    move-result v6

    .line 150
    const-string v2, "relative_time_s"

    .line 151
    .line 152
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-ltz v6, :cond_1

    .line 157
    .line 158
    iget-object v3, v4, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 159
    .line 160
    const/4 v7, 0x1

    .line 161
    const/4 v8, 0x0

    .line 162
    const v5, 0x7f0d00d3

    .line 163
    .line 164
    .line 165
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    goto/16 :goto_1

    .line 169
    .line 170
    :cond_1
    if-eqz v0, :cond_3

    .line 171
    .line 172
    if-lez v0, :cond_2

    .line 173
    .line 174
    const/4 v1, 0x1

    .line 175
    :cond_2
    mul-int/lit16 v0, v0, 0x3e8

    .line 176
    .line 177
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    iget-object v3, v4, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 182
    .line 183
    invoke-static {v1}, Lׅ/t52;->toArg(Z)I

    .line 184
    .line 185
    .line 186
    move-result v6

    .line 187
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 188
    .line 189
    const v5, 0x7f0d0316

    .line 190
    .line 191
    .line 192
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    goto/16 :goto_1

    .line 196
    .line 197
    :sswitch_3
    const-string v0, "PREV"

    .line 198
    .line 199
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_3

    .line 204
    .line 205
    iget-object v2, p0, Lׅ/zj;->В:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 206
    .line 207
    iget-object v1, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 208
    .line 209
    const/4 v5, 0x0

    .line 210
    const/4 v6, 0x0

    .line 211
    const v3, 0x7f0d00d0

    .line 212
    .line 213
    .line 214
    const/4 v4, 0x0

    .line 215
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    goto/16 :goto_1

    .line 219
    .line 220
    :sswitch_4
    const-string v0, "NEXT"

    .line 221
    .line 222
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    if-eqz v0, :cond_3

    .line 227
    .line 228
    iget-object v2, p0, Lׅ/zj;->В:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 229
    .line 230
    iget-object v1, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 231
    .line 232
    const/4 v5, 0x0

    .line 233
    const/4 v6, 0x0

    .line 234
    const v3, 0x7f0d00cf

    .line 235
    .line 236
    .line 237
    const/4 v4, 0x0

    .line 238
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    goto :goto_1

    .line 242
    :sswitch_5
    const-string v3, "SHUFFLE"

    .line 243
    .line 244
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-eqz v2, :cond_3

    .line 249
    .line 250
    iget-object v4, p0, Lׅ/zj;->В:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 251
    .line 252
    const-string v2, "shuffle"

    .line 253
    .line 254
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 255
    .line 256
    .line 257
    move-result v6

    .line 258
    iget-object v3, v4, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 259
    .line 260
    const/4 v7, 0x0

    .line 261
    const/4 v8, 0x0

    .line 262
    const v5, 0x7f0d00d9

    .line 263
    .line 264
    .line 265
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    goto :goto_1

    .line 269
    :sswitch_6
    const-string v0, "RESUME"

    .line 270
    .line 271
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_3

    .line 276
    .line 277
    iget-object v2, p0, Lׅ/zj;->В:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 278
    .line 279
    iget-object v1, v2, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 280
    .line 281
    const-string v6, "handleCCResume"

    .line 282
    .line 283
    const v3, 0x7f0d00cd

    .line 284
    .line 285
    .line 286
    const/4 v4, 0x0

    .line 287
    const/4 v5, 0x0

    .line 288
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    goto :goto_1

    .line 292
    :sswitch_7
    const-string v3, "REPEAT"

    .line 293
    .line 294
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v2

    .line 298
    if-eqz v2, :cond_3

    .line 299
    .line 300
    iget-object v4, p0, Lׅ/zj;->В:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 301
    .line 302
    const-string v2, "repeat"

    .line 303
    .line 304
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 305
    .line 306
    .line 307
    move-result v6

    .line 308
    iget-object v3, v4, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->о:Lcom/maxmpz/widget/MsgBus;

    .line 309
    .line 310
    const/4 v7, 0x0

    .line 311
    const/4 v8, 0x0

    .line 312
    const v5, 0x7f0d00d8

    .line 313
    .line 314
    .line 315
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    goto :goto_1

    .line 319
    :sswitch_8
    const-string v1, "INITED"

    .line 320
    .line 321
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v1

    .line 325
    if-eqz v1, :cond_3

    .line 326
    .line 327
    iget-object v1, p0, Lׅ/zj;->В:Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 328
    .line 329
    invoke-virtual {v1, v0}, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;->H(Lorg/json/JSONObject;)V
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_0

    .line 330
    .line 331
    .line 332
    goto :goto_1

    .line 333
    :goto_0
    const-string v1, "CcPluginService"

    .line 334
    .line 335
    new-instance v2, Ljava/lang/StringBuilder;

    .line 336
    .line 337
    const-string v3, "message="

    .line 338
    .line 339
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object p1

    .line 349
    invoke-static {v1, p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 350
    .line 351
    .line 352
    :cond_3
    :goto_1
    return-void

    .line 353
    :sswitch_data_0
    .sparse-switch
        -0x7f009e51 -> :sswitch_8
        -0x7020de65 -> :sswitch_7
        -0x701f43d3 -> :sswitch_6
        -0x59af2d27 -> :sswitch_5
        0x2482f3 -> :sswitch_4
        0x259a33 -> :sswitch_3
        0x26c678 -> :sswitch_2
        0x270002 -> :sswitch_1
        0x4862dd6 -> :sswitch_0
    .end sparse-switch
.end method
