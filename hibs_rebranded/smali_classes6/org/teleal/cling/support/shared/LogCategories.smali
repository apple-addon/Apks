.class public Lorg/teleal/cling/support/shared/LogCategories;
.super Ljava/util/ArrayList;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/ArrayList<",
        "Lorg/teleal/common/swingfwk/logging/LogCategory;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lorg/teleal/common/swingfwk/logging/LogCategory;

    .line 9
    .line 10
    new-instance v2, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 11
    .line 12
    new-instance v3, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 13
    .line 14
    const-class v4, Lorg/teleal/cling/transport/spi/DatagramIO;

    .line 15
    .line 16
    invoke-virtual {v4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    sget-object v5, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 21
    .line 22
    invoke-direct {v3, v4, v5}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 23
    .line 24
    .line 25
    new-instance v4, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 26
    .line 27
    const-class v6, Lorg/teleal/cling/transport/spi/MulticastReceiver;

    .line 28
    .line 29
    invoke-virtual {v6}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    invoke-direct {v4, v6, v5}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 34
    .line 35
    .line 36
    const/4 v6, 0x2

    .line 37
    new-array v7, v6, [Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 38
    .line 39
    const/4 v8, 0x0

    .line 40
    aput-object v3, v7, v8

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    aput-object v4, v7, v3

    .line 44
    .line 45
    const-string v4, "UDP communication"

    .line 46
    .line 47
    invoke-direct {v2, v4, v7}, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;)V

    .line 48
    .line 49
    .line 50
    new-instance v4, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 51
    .line 52
    new-instance v7, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 53
    .line 54
    const-class v9, Lorg/teleal/cling/transport/spi/DatagramProcessor;

    .line 55
    .line 56
    invoke-virtual {v9}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    sget-object v10, Ljava/util/logging/Level;->FINER:Ljava/util/logging/Level;

    .line 61
    .line 62
    invoke-direct {v7, v9, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 63
    .line 64
    .line 65
    new-array v9, v3, [Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 66
    .line 67
    aput-object v7, v9, v8

    .line 68
    .line 69
    const-string v7, "UDP datagram processing and content"

    .line 70
    .line 71
    invoke-direct {v4, v7, v9}, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;)V

    .line 72
    .line 73
    .line 74
    new-instance v7, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 75
    .line 76
    new-instance v9, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 77
    .line 78
    const-class v11, Lorg/teleal/cling/transport/spi/UpnpStream;

    .line 79
    .line 80
    invoke-virtual {v11}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v11

    .line 84
    invoke-direct {v9, v11, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 85
    .line 86
    .line 87
    new-instance v11, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 88
    .line 89
    const-class v12, Lorg/teleal/cling/transport/spi/StreamServer;

    .line 90
    .line 91
    invoke-virtual {v12}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v12

    .line 95
    invoke-direct {v11, v12, v5}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 96
    .line 97
    .line 98
    new-instance v12, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 99
    .line 100
    const-class v13, Lorg/teleal/cling/transport/spi/StreamClient;

    .line 101
    .line 102
    invoke-virtual {v13}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v13

    .line 106
    invoke-direct {v12, v13, v5}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 107
    .line 108
    .line 109
    const/4 v13, 0x3

    .line 110
    new-array v14, v13, [Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 111
    .line 112
    aput-object v9, v14, v8

    .line 113
    .line 114
    aput-object v11, v14, v3

    .line 115
    .line 116
    aput-object v12, v14, v6

    .line 117
    .line 118
    const-string v9, "TCP communication"

    .line 119
    .line 120
    invoke-direct {v7, v9, v14}, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;)V

    .line 121
    .line 122
    .line 123
    new-instance v9, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 124
    .line 125
    new-instance v11, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 126
    .line 127
    const-class v12, Lorg/teleal/cling/transport/spi/SOAPActionProcessor;

    .line 128
    .line 129
    invoke-virtual {v12}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v12

    .line 133
    invoke-direct {v11, v12, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 134
    .line 135
    .line 136
    new-array v12, v3, [Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 137
    .line 138
    aput-object v11, v12, v8

    .line 139
    .line 140
    const-string v11, "SOAP action message processing and content"

    .line 141
    .line 142
    invoke-direct {v9, v11, v12}, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;)V

    .line 143
    .line 144
    .line 145
    new-instance v11, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 146
    .line 147
    new-instance v12, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 148
    .line 149
    const-class v14, Lorg/teleal/cling/transport/spi/GENAEventProcessor;

    .line 150
    .line 151
    invoke-virtual {v14}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v14

    .line 155
    invoke-direct {v12, v14, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 156
    .line 157
    .line 158
    new-array v14, v3, [Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 159
    .line 160
    aput-object v12, v14, v8

    .line 161
    .line 162
    const-string v12, "GENA event message processing and content"

    .line 163
    .line 164
    invoke-direct {v11, v12, v14}, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;)V

    .line 165
    .line 166
    .line 167
    new-instance v12, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 168
    .line 169
    new-instance v14, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 170
    .line 171
    const-class v15, Lorg/teleal/cling/model/message/UpnpHeaders;

    .line 172
    .line 173
    invoke-virtual {v15}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v15

    .line 177
    invoke-direct {v14, v15, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 178
    .line 179
    .line 180
    new-array v15, v3, [Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 181
    .line 182
    aput-object v14, v15, v8

    .line 183
    .line 184
    const-string v14, "HTTP header processing"

    .line 185
    .line 186
    invoke-direct {v12, v14, v15}, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;)V

    .line 187
    .line 188
    .line 189
    const/4 v14, 0x6

    .line 190
    new-array v15, v14, [Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 191
    .line 192
    aput-object v2, v15, v8

    .line 193
    .line 194
    aput-object v4, v15, v3

    .line 195
    .line 196
    aput-object v7, v15, v6

    .line 197
    .line 198
    aput-object v9, v15, v13

    .line 199
    .line 200
    const/4 v2, 0x4

    .line 201
    aput-object v11, v15, v2

    .line 202
    .line 203
    const/4 v4, 0x5

    .line 204
    aput-object v12, v15, v4

    .line 205
    .line 206
    const-string v7, "Network"

    .line 207
    .line 208
    invoke-direct {v1, v7, v15}, Lorg/teleal/common/swingfwk/logging/LogCategory;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$Group;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    new-instance v1, Lorg/teleal/common/swingfwk/logging/LogCategory;

    .line 215
    .line 216
    new-instance v7, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 217
    .line 218
    new-instance v9, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 219
    .line 220
    const-class v11, Lorg/teleal/cling/protocol/ProtocolFactory;

    .line 221
    .line 222
    invoke-virtual {v11}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v12

    .line 226
    invoke-direct {v9, v12, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 227
    .line 228
    .line 229
    new-instance v12, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 230
    .line 231
    const-string v15, "org.teleal.cling.protocol.async"

    .line 232
    .line 233
    invoke-direct {v12, v15, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 234
    .line 235
    .line 236
    new-array v15, v6, [Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 237
    .line 238
    aput-object v9, v15, v8

    .line 239
    .line 240
    aput-object v12, v15, v3

    .line 241
    .line 242
    const-string v9, "Discovery (Notification & Search)"

    .line 243
    .line 244
    invoke-direct {v7, v9, v15}, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;)V

    .line 245
    .line 246
    .line 247
    new-instance v9, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 248
    .line 249
    new-instance v12, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 250
    .line 251
    invoke-virtual {v11}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v15

    .line 255
    invoke-direct {v12, v15, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 256
    .line 257
    .line 258
    new-instance v15, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 259
    .line 260
    const-class v16, Lorg/teleal/cling/protocol/RetrieveRemoteDescriptors;

    .line 261
    .line 262
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v14

    .line 266
    invoke-direct {v15, v14, v5}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 267
    .line 268
    .line 269
    new-instance v14, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 270
    .line 271
    const-class v16, Lorg/teleal/cling/protocol/sync/ReceivingRetrieval;

    .line 272
    .line 273
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    invoke-direct {v14, v2, v5}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 278
    .line 279
    .line 280
    new-instance v2, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 281
    .line 282
    const-class v16, Lorg/teleal/cling/binding/xml/DeviceDescriptorBinder;

    .line 283
    .line 284
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v13

    .line 288
    invoke-direct {v2, v13, v5}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 289
    .line 290
    .line 291
    new-instance v13, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 292
    .line 293
    const-class v16, Lorg/teleal/cling/binding/xml/ServiceDescriptorBinder;

    .line 294
    .line 295
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v6

    .line 299
    invoke-direct {v13, v6, v5}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 300
    .line 301
    .line 302
    new-array v5, v4, [Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 303
    .line 304
    aput-object v12, v5, v8

    .line 305
    .line 306
    aput-object v15, v5, v3

    .line 307
    .line 308
    const/4 v6, 0x2

    .line 309
    aput-object v14, v5, v6

    .line 310
    .line 311
    const/4 v6, 0x3

    .line 312
    aput-object v2, v5, v6

    .line 313
    .line 314
    const/4 v2, 0x4

    .line 315
    aput-object v13, v5, v2

    .line 316
    .line 317
    const-string v2, "Description"

    .line 318
    .line 319
    invoke-direct {v9, v2, v5}, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;)V

    .line 320
    .line 321
    .line 322
    new-instance v2, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 323
    .line 324
    new-instance v5, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 325
    .line 326
    invoke-virtual {v11}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v6

    .line 330
    invoke-direct {v5, v6, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 331
    .line 332
    .line 333
    new-instance v6, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 334
    .line 335
    const-class v12, Lorg/teleal/cling/protocol/sync/ReceivingAction;

    .line 336
    .line 337
    invoke-virtual {v12}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v12

    .line 341
    invoke-direct {v6, v12, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 342
    .line 343
    .line 344
    new-instance v12, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 345
    .line 346
    const-class v13, Lorg/teleal/cling/protocol/sync/SendingAction;

    .line 347
    .line 348
    invoke-virtual {v13}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v13

    .line 352
    invoke-direct {v12, v13, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 353
    .line 354
    .line 355
    const/4 v13, 0x3

    .line 356
    new-array v14, v13, [Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 357
    .line 358
    aput-object v5, v14, v8

    .line 359
    .line 360
    aput-object v6, v14, v3

    .line 361
    .line 362
    const/4 v5, 0x2

    .line 363
    aput-object v12, v14, v5

    .line 364
    .line 365
    const-string v5, "Control"

    .line 366
    .line 367
    invoke-direct {v2, v5, v14}, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;)V

    .line 368
    .line 369
    .line 370
    new-instance v5, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 371
    .line 372
    new-instance v6, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 373
    .line 374
    const-string v12, "org.teleal.cling.model.gena"

    .line 375
    .line 376
    invoke-direct {v6, v12, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 377
    .line 378
    .line 379
    new-instance v12, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 380
    .line 381
    invoke-virtual {v11}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v11

    .line 385
    invoke-direct {v12, v11, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 386
    .line 387
    .line 388
    new-instance v11, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 389
    .line 390
    const-class v13, Lorg/teleal/cling/protocol/sync/ReceivingEvent;

    .line 391
    .line 392
    invoke-virtual {v13}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v13

    .line 396
    invoke-direct {v11, v13, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 397
    .line 398
    .line 399
    new-instance v13, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 400
    .line 401
    const-class v14, Lorg/teleal/cling/protocol/sync/ReceivingSubscribe;

    .line 402
    .line 403
    invoke-virtual {v14}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v14

    .line 407
    invoke-direct {v13, v14, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 408
    .line 409
    .line 410
    new-instance v14, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 411
    .line 412
    const-class v15, Lorg/teleal/cling/protocol/sync/ReceivingUnsubscribe;

    .line 413
    .line 414
    invoke-virtual {v15}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v15

    .line 418
    invoke-direct {v14, v15, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 419
    .line 420
    .line 421
    new-instance v15, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 422
    .line 423
    const-class v16, Lorg/teleal/cling/protocol/sync/SendingEvent;

    .line 424
    .line 425
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v4

    .line 429
    invoke-direct {v15, v4, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 430
    .line 431
    .line 432
    new-instance v4, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 433
    .line 434
    const-class v16, Lorg/teleal/cling/protocol/sync/SendingSubscribe;

    .line 435
    .line 436
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v3

    .line 440
    invoke-direct {v4, v3, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 441
    .line 442
    .line 443
    new-instance v3, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 444
    .line 445
    const-class v16, Lorg/teleal/cling/protocol/sync/SendingUnsubscribe;

    .line 446
    .line 447
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v8

    .line 451
    invoke-direct {v3, v8, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 452
    .line 453
    .line 454
    new-instance v8, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 455
    .line 456
    const-class v16, Lorg/teleal/cling/protocol/sync/SendingRenewal;

    .line 457
    .line 458
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v0

    .line 462
    invoke-direct {v8, v0, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 463
    .line 464
    .line 465
    const/16 v0, 0x9

    .line 466
    .line 467
    new-array v0, v0, [Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 468
    .line 469
    const/16 v16, 0x0

    .line 470
    .line 471
    aput-object v6, v0, v16

    .line 472
    .line 473
    const/4 v6, 0x1

    .line 474
    aput-object v12, v0, v6

    .line 475
    .line 476
    const/4 v6, 0x2

    .line 477
    aput-object v11, v0, v6

    .line 478
    .line 479
    const/4 v6, 0x3

    .line 480
    aput-object v13, v0, v6

    .line 481
    .line 482
    const/4 v6, 0x4

    .line 483
    aput-object v14, v0, v6

    .line 484
    .line 485
    const/4 v11, 0x5

    .line 486
    aput-object v15, v0, v11

    .line 487
    .line 488
    const/4 v11, 0x6

    .line 489
    aput-object v4, v0, v11

    .line 490
    .line 491
    const/4 v4, 0x7

    .line 492
    aput-object v3, v0, v4

    .line 493
    .line 494
    const/16 v3, 0x8

    .line 495
    .line 496
    aput-object v8, v0, v3

    .line 497
    .line 498
    const-string v3, "GENA "

    .line 499
    .line 500
    invoke-direct {v5, v3, v0}, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;)V

    .line 501
    .line 502
    .line 503
    new-array v0, v6, [Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 504
    .line 505
    const/4 v3, 0x0

    .line 506
    aput-object v7, v0, v3

    .line 507
    .line 508
    const/4 v3, 0x1

    .line 509
    aput-object v9, v0, v3

    .line 510
    .line 511
    const/4 v3, 0x2

    .line 512
    aput-object v2, v0, v3

    .line 513
    .line 514
    const/4 v2, 0x3

    .line 515
    aput-object v5, v0, v2

    .line 516
    .line 517
    const-string v2, "UPnP Protocol"

    .line 518
    .line 519
    invoke-direct {v1, v2, v0}, Lorg/teleal/common/swingfwk/logging/LogCategory;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$Group;)V

    .line 520
    .line 521
    .line 522
    move-object/from16 v0, p0

    .line 523
    .line 524
    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    new-instance v1, Lorg/teleal/common/swingfwk/logging/LogCategory;

    .line 528
    .line 529
    new-instance v2, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 530
    .line 531
    new-instance v3, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 532
    .line 533
    const-class v4, Lorg/teleal/cling/transport/Router;

    .line 534
    .line 535
    invoke-virtual {v4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v4

    .line 539
    invoke-direct {v3, v4, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 540
    .line 541
    .line 542
    const/4 v4, 0x1

    .line 543
    new-array v5, v4, [Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 544
    .line 545
    const/4 v6, 0x0

    .line 546
    aput-object v3, v5, v6

    .line 547
    .line 548
    const-string v3, "Router"

    .line 549
    .line 550
    invoke-direct {v2, v3, v5}, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;)V

    .line 551
    .line 552
    .line 553
    new-instance v3, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 554
    .line 555
    new-instance v5, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 556
    .line 557
    const-class v7, Lorg/teleal/cling/registry/Registry;

    .line 558
    .line 559
    invoke-virtual {v7}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 560
    .line 561
    .line 562
    move-result-object v7

    .line 563
    invoke-direct {v5, v7, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 564
    .line 565
    .line 566
    new-array v7, v4, [Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 567
    .line 568
    aput-object v5, v7, v6

    .line 569
    .line 570
    const-string v4, "Registry"

    .line 571
    .line 572
    invoke-direct {v3, v4, v7}, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;)V

    .line 573
    .line 574
    .line 575
    new-instance v4, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 576
    .line 577
    new-instance v5, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 578
    .line 579
    const-string v6, "org.teleal.cling.binding.annotations"

    .line 580
    .line 581
    invoke-direct {v5, v6, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 582
    .line 583
    .line 584
    new-instance v6, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 585
    .line 586
    const-class v7, Lorg/teleal/cling/model/meta/LocalService;

    .line 587
    .line 588
    invoke-virtual {v7}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 589
    .line 590
    .line 591
    move-result-object v7

    .line 592
    invoke-direct {v6, v7, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 593
    .line 594
    .line 595
    new-instance v7, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 596
    .line 597
    const-string v8, "org.teleal.cling.model.action"

    .line 598
    .line 599
    invoke-direct {v7, v8, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 600
    .line 601
    .line 602
    new-instance v8, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 603
    .line 604
    const-string v9, "org.teleal.cling.model.state"

    .line 605
    .line 606
    invoke-direct {v8, v9, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 607
    .line 608
    .line 609
    new-instance v9, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 610
    .line 611
    const-class v11, Lorg/teleal/cling/model/DefaultServiceManager;

    .line 612
    .line 613
    invoke-virtual {v11}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 614
    .line 615
    .line 616
    move-result-object v11

    .line 617
    invoke-direct {v9, v11, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 618
    .line 619
    .line 620
    const/4 v11, 0x5

    .line 621
    new-array v11, v11, [Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 622
    .line 623
    const/4 v12, 0x0

    .line 624
    aput-object v5, v11, v12

    .line 625
    .line 626
    const/4 v5, 0x1

    .line 627
    aput-object v6, v11, v5

    .line 628
    .line 629
    const/4 v6, 0x2

    .line 630
    aput-object v7, v11, v6

    .line 631
    .line 632
    const/4 v6, 0x3

    .line 633
    aput-object v8, v11, v6

    .line 634
    .line 635
    const/4 v6, 0x4

    .line 636
    aput-object v9, v11, v6

    .line 637
    .line 638
    const-string v7, "Local service binding & invocation"

    .line 639
    .line 640
    invoke-direct {v4, v7, v11}, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;)V

    .line 641
    .line 642
    .line 643
    new-instance v7, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 644
    .line 645
    new-instance v8, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 646
    .line 647
    const-string v9, "org.teleal.cling.controlpoint"

    .line 648
    .line 649
    invoke-direct {v8, v9, v10}, Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;-><init>(Ljava/lang/String;Ljava/util/logging/Level;)V

    .line 650
    .line 651
    .line 652
    new-array v9, v5, [Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;

    .line 653
    .line 654
    const/4 v10, 0x0

    .line 655
    aput-object v8, v9, v10

    .line 656
    .line 657
    const-string v8, "Control Point interaction"

    .line 658
    .line 659
    invoke-direct {v7, v8, v9}, Lorg/teleal/common/swingfwk/logging/LogCategory$Group;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$LoggerLevel;)V

    .line 660
    .line 661
    .line 662
    new-array v6, v6, [Lorg/teleal/common/swingfwk/logging/LogCategory$Group;

    .line 663
    .line 664
    aput-object v2, v6, v10

    .line 665
    .line 666
    aput-object v3, v6, v5

    .line 667
    .line 668
    const/4 v2, 0x2

    .line 669
    aput-object v4, v6, v2

    .line 670
    .line 671
    const/4 v2, 0x3

    .line 672
    aput-object v7, v6, v2

    .line 673
    .line 674
    const-string v2, "Core"

    .line 675
    .line 676
    invoke-direct {v1, v2, v6}, Lorg/teleal/common/swingfwk/logging/LogCategory;-><init>(Ljava/lang/String;[Lorg/teleal/common/swingfwk/logging/LogCategory$Group;)V

    .line 677
    .line 678
    .line 679
    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 680
    .line 681
    .line 682
    return-void
.end method
