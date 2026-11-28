.class public final synthetic Lׅ/b0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/b0;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p1, p0, Lׅ/b0;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, Lׅ/b0;->B:I

    .line 2
    .line 3
    const-class v1, Landroid/bluetooth/BluetoothDevice;

    .line 4
    .line 5
    const-class v2, Landroid/bluetooth/BluetoothA2dp;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x4

    .line 9
    const-string v5, ""

    .line 10
    .line 11
    const/4 v6, 0x2

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x1

    .line 14
    packed-switch v0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    const-string v0, "http(s?)://.*$|www\\.[\\w.-=_&;]+|\\([^)]*\\)|\\[[^\\]]*\\]"

    .line 18
    .line 19
    invoke-static {v0, v6}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0

    .line 28
    :pswitch_0
    sget-object v0, Lׅ/mi0;->В:Ljava/nio/ByteBuffer;

    .line 29
    .line 30
    invoke-static {v0, v6}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-lt v1, v8, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-static {v0, v8}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-ne v0, v4, :cond_1

    .line 42
    .line 43
    :goto_0
    const/4 v7, 0x1

    .line 44
    :cond_1
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0

    .line 49
    :pswitch_1
    return-object v3

    .line 50
    :pswitch_2
    new-instance v0, Lׅ/xp;

    .line 51
    .line 52
    invoke-direct {v0}, Lׅ/xp;-><init>()V

    .line 53
    .line 54
    .line 55
    return-object v0

    .line 56
    :pswitch_3
    invoke-static {}, Lׅ/mr;->m()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_4

    .line 61
    .line 62
    invoke-static {v8}, Lׅ/qz0;->Х(Z)Ljava/util/ArrayList;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_2

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    const/4 v2, 0x0

    .line 78
    :cond_3
    if-ge v2, v1, :cond_4

    .line 79
    .line 80
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    add-int/lit8 v2, v2, 0x1

    .line 85
    .line 86
    check-cast v3, Ljava/lang/String;

    .line 87
    .line 88
    invoke-static {v3, v8}, Lׅ/qz0;->Н(Ljava/lang/String;Z)I

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    if-ne v4, v6, :cond_3

    .line 93
    .line 94
    invoke-static {v3}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    iget-object v3, v3, Lׅ/x10;->F:Lׅ/zh0;

    .line 99
    .line 100
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 101
    .line 102
    if-eqz v3, :cond_3

    .line 103
    .line 104
    const/4 v7, 0x1

    .line 105
    :cond_4
    :goto_1
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    return-object v0

    .line 110
    :pswitch_4
    sget-object v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->Companion:Lׅ/jj1;

    .line 111
    .line 112
    const-string v0, "[^.,\\-\\d]"

    .line 113
    .line 114
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    return-object v0

    .line 119
    :pswitch_5
    new-instance v0, Lׅ/zg1;

    .line 120
    .line 121
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 122
    .line 123
    .line 124
    return-object v0

    .line 125
    :pswitch_6
    invoke-static {}, Lorg/xmlpull/v1/XmlPullParserFactory;->newInstance()Lorg/xmlpull/v1/XmlPullParserFactory;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v0}, Lorg/xmlpull/v1/XmlPullParserFactory;->newPullParser()Lorg/xmlpull/v1/XmlPullParser;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    return-object v0

    .line 134
    :pswitch_7
    new-instance v0, Lׅ/cx;

    .line 135
    .line 136
    invoke-direct {v0}, Lׅ/cx;-><init>()V

    .line 137
    .line 138
    .line 139
    return-object v0

    .line 140
    :pswitch_8
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 141
    .line 142
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 143
    .line 144
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    return-object v0

    .line 149
    :pswitch_9
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 150
    .line 151
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 152
    .line 153
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    return-object v0

    .line 158
    :pswitch_a
    new-instance v0, Lׅ/bx;

    .line 159
    .line 160
    const-class v1, Lׅ/s51;

    .line 161
    .line 162
    invoke-direct {v0, v7, v4, v1}, Lׅ/bx;-><init>(ZILjava/lang/Class;)V

    .line 163
    .line 164
    .line 165
    return-object v0

    .line 166
    :pswitch_b
    sget-object v0, Lׅ/ik1;->В:Ljava/nio/ByteBuffer;

    .line 167
    .line 168
    return-object v0

    .line 169
    :pswitch_c
    new-instance v0, Lkotlin/text/Regex;

    .line 170
    .line 171
    const-string v1, "[\ud83c\udf00-\ud83d\ude4f]|[\ud83d\ude80-\ud83d\udeff]"

    .line 172
    .line 173
    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0}, Lkotlin/text/Regex;->toPattern()Ljava/util/regex/Pattern;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-virtual {v0, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    return-object v0

    .line 189
    :pswitch_d
    new-instance v0, Lׅ/xp;

    .line 190
    .line 191
    invoke-direct {v0}, Lׅ/xp;-><init>()V

    .line 192
    .line 193
    .line 194
    return-object v0

    .line 195
    :pswitch_e
    sget-object v0, Lׅ/vb;->В:Lkotlin/Lazy;

    .line 196
    .line 197
    sget-object v0, Lׅ/vb;->В:Lkotlin/Lazy;

    .line 198
    .line 199
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    check-cast v0, Ljava/lang/Class;

    .line 204
    .line 205
    new-array v3, v6, [Ljava/lang/Class;

    .line 206
    .line 207
    aput-object v1, v3, v7

    .line 208
    .line 209
    aput-object v0, v3, v8

    .line 210
    .line 211
    const-string v0, "setCodecConfigPreference"

    .line 212
    .line 213
    invoke-virtual {v2, v0, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    return-object v0

    .line 218
    :pswitch_f
    new-array v0, v8, [Ljava/lang/Class;

    .line 219
    .line 220
    aput-object v1, v0, v7

    .line 221
    .line 222
    const-string v1, "getCodecStatus"

    .line 223
    .line 224
    invoke-virtual {v2, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    return-object v0

    .line 229
    :pswitch_10
    const-string v0, "android.bluetooth.BluetoothCodecConfig"

    .line 230
    .line 231
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    return-object v0

    .line 236
    :pswitch_11
    sget v0, Lׅ/w0;->Х:I

    .line 237
    .line 238
    const-class v0, Ljava/lang/String;

    .line 239
    .line 240
    :try_start_0
    const-string v1, "android.os.ServiceManager"

    .line 241
    .line 242
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    const-string v2, "getService"

    .line 247
    .line 248
    new-array v4, v8, [Ljava/lang/Class;

    .line 249
    .line 250
    aput-object v0, v4, v7

    .line 251
    .line 252
    invoke-virtual {v1, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    new-array v2, v8, [Ljava/lang/Object;

    .line 257
    .line 258
    const-string v4, "audio"

    .line 259
    .line 260
    aput-object v4, v2, v7

    .line 261
    .line 262
    invoke-virtual {v1, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    const-string v2, "null cannot be cast to non-null type android.os.IBinder"

    .line 267
    .line 268
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    check-cast v1, Landroid/os/IBinder;

    .line 272
    .line 273
    const-string v2, "android.media.IAudioService$Stub"

    .line 274
    .line 275
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    const-string v4, "asInterface"

    .line 280
    .line 281
    new-array v9, v8, [Ljava/lang/Class;

    .line 282
    .line 283
    const-class v10, Landroid/os/IBinder;

    .line 284
    .line 285
    aput-object v10, v9, v7

    .line 286
    .line 287
    invoke-virtual {v2, v4, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    new-array v4, v8, [Ljava/lang/Object;

    .line 292
    .line 293
    aput-object v1, v4, v7

    .line 294
    .line 295
    invoke-virtual {v2, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    new-instance v2, Lׅ/z9;

    .line 303
    .line 304
    const-string v4, "android.media.AudioDeviceAttributes"

    .line 305
    .line 306
    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    const/4 v9, 0x3

    .line 311
    new-array v10, v9, [Ljava/lang/Class;

    .line 312
    .line 313
    sget-object v11, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 314
    .line 315
    aput-object v11, v10, v7

    .line 316
    .line 317
    aput-object v11, v10, v8

    .line 318
    .line 319
    aput-object v0, v10, v6

    .line 320
    .line 321
    invoke-virtual {v4, v10}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 326
    .line 327
    .line 328
    move-result-object v4

    .line 329
    const/16 v10, 0x8

    .line 330
    .line 331
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 332
    .line 333
    .line 334
    move-result-object v10

    .line 335
    new-array v11, v9, [Ljava/lang/Object;

    .line 336
    .line 337
    aput-object v4, v11, v7

    .line 338
    .line 339
    aput-object v10, v11, v8

    .line 340
    .line 341
    aput-object v5, v11, v6

    .line 342
    .line 343
    invoke-virtual {v0, v11}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    const-string v4, "getDeviceVolumeBehavior"

    .line 348
    .line 349
    invoke-static {v8, v1, v4}, Lׅ/w0;->О(ILjava/lang/Object;Ljava/lang/String;)Ljava/lang/reflect/Method;

    .line 350
    .line 351
    .line 352
    move-result-object v4

    .line 353
    const-string v5, "setDeviceVolumeBehavior"

    .line 354
    .line 355
    invoke-static {v9, v1, v5}, Lׅ/w0;->О(ILjava/lang/Object;Ljava/lang/String;)Ljava/lang/reflect/Method;

    .line 356
    .line 357
    .line 358
    move-result-object v5

    .line 359
    invoke-direct {v2, v1, v0, v4, v5}, Lׅ/z9;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 360
    .line 361
    .line 362
    move-object v3, v2

    .line 363
    goto :goto_2

    .line 364
    :catchall_0
    move-exception v0

    .line 365
    const-string v1, "AbsVolShellService"

    .line 366
    .line 367
    const-string v2, "resolve FAIL"

    .line 368
    .line 369
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 370
    .line 371
    .line 372
    :goto_2
    return-object v3

    .line 373
    :pswitch_12
    const-string v0, "2b3aa1645779a9e634744faf9b01e9102b0c9b88fd6deced7934df86b949af7e3f6d674174f3804eb0dabdac90ae17486e898c5063a66f861c116ea033da8301a8e4d0dcd76a6ca2dff3aa8dbd251d465bc826836807ec0dbb3e790ff3d54fbf"

    .line 374
    .line 375
    invoke-static {v0}, Lkotlin/text/HexExtensionsKt;->hexToByteArray$default(Ljava/lang/String;)[B

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    return-object v0

    .line 380
    :pswitch_13
    const-string v0, "ffd8ffe2019c4943435f50524f46494c450001010000018c00000000024000006d6e74725247422058595a2000000000000000000000000061637370000000000000000000000000000000000000000000000000000000000000f6d6000100000000d32d000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000067258595a000000cc000000146758595a000000e0000000146258595a000000f40000001472545243000001080000002c67545243000001340000002c62545243000001600000002c58595a200000000000009c1800004fa5000004fc58595a20000000000000348d0000a02c00000f9558595a2000000000000026310000102f0000be9c637572760000000000000010000000a9030b076c0dfa16d5221a2fde4037533568ea81649cb0badbdbf2ffff63757276000000000000001000000123048d0a3d12341c7228f637c048d15c2971c789aba3d6c048df00ffff637572760000000000000010000001f506cf0e2117b6236f313340ee529266127b63927bab51c5dde219ffffffe000104a46494600010100000100010000ffdb004300100b0c0e0c0a100e0d0e1211101318281a181616183123251d283a333d3c3933383740485c4e404457453738506d51575f626768673e4d71797064785c656763ffdb0043011112121815182f1a1a2f634238426363636363636363636363636363636363636363636363636363636363636363636363636363636363636363636363636363ffc00011080008000803011100021101031101ffc40014000100000000000000000000000000000000ffc40014100100000000000000000000000000000000ffc40014010100000000000000000000000000000000ffc40014110100000000000000000000000000000000ffda000c03010002110311003f0003ffd9"

    .line 381
    .line 382
    invoke-static {v0}, Lkotlin/text/HexExtensionsKt;->hexToByteArray$default(Ljava/lang/String;)[B

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    return-object v0

    .line 387
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
