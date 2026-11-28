.class public abstract Ljavax/mail/Transport;
.super Ljavax/mail/Service;
.source "SourceFile"


# instance fields
.field private transportListeners:Ljava/util/Vector;


# direct methods
.method public constructor <init>(Ljavax/mail/Session;Ljavax/mail/URLName;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljavax/mail/Service;-><init>(Ljavax/mail/Session;Ljavax/mail/URLName;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Ljavax/mail/Transport;->transportListeners:Ljava/util/Vector;

    .line 6
    .line 7
    return-void
.end method

.method public static send(Ljavax/mail/Message;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljavax/mail/Message;->saveChanges()V

    .line 2
    invoke-virtual {p0}, Ljavax/mail/Message;->getAllRecipients()[Ljavax/mail/Address;

    move-result-object v0

    invoke-static {p0, v0}, Ljavax/mail/Transport;->send0(Ljavax/mail/Message;[Ljavax/mail/Address;)V

    return-void
.end method

.method public static send(Ljavax/mail/Message;[Ljavax/mail/Address;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 3
    invoke-virtual {p0}, Ljavax/mail/Message;->saveChanges()V

    .line 4
    invoke-static {p0, p1}, Ljavax/mail/Transport;->send0(Ljavax/mail/Message;[Ljavax/mail/Address;)V

    return-void
.end method

.method private static send0(Ljavax/mail/Message;[Ljavax/mail/Address;)V
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "No recipient addresses"

    .line 6
    .line 7
    if-eqz v0, :cond_15

    .line 8
    .line 9
    array-length v3, v0

    .line 10
    if-eqz v3, :cond_15

    .line 11
    .line 12
    new-instance v3, Ljava/util/Hashtable;

    .line 13
    .line 14
    invoke-direct {v3}, Ljava/util/Hashtable;-><init>()V

    .line 15
    .line 16
    .line 17
    new-instance v4, Ljava/util/Vector;

    .line 18
    .line 19
    invoke-direct {v4}, Ljava/util/Vector;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v5, Ljava/util/Vector;

    .line 23
    .line 24
    invoke-direct {v5}, Ljava/util/Vector;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v6, Ljava/util/Vector;

    .line 28
    .line 29
    invoke-direct {v6}, Ljava/util/Vector;-><init>()V

    .line 30
    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v8, 0x0

    .line 34
    :goto_0
    array-length v9, v0

    .line 35
    if-lt v8, v9, :cond_13

    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/util/Hashtable;->size()I

    .line 38
    .line 39
    .line 40
    move-result v8

    .line 41
    if-eqz v8, :cond_12

    .line 42
    .line 43
    iget-object v2, v1, Ljavax/mail/Message;->session:Ljavax/mail/Session;

    .line 44
    .line 45
    const/4 v9, 0x0

    .line 46
    if-eqz v2, :cond_0

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-static {}, Ljava/lang/System;->getProperties()Ljava/util/Properties;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {v2, v9}, Ljavax/mail/Session;->getDefaultInstance(Ljava/util/Properties;Ljavax/mail/Authenticator;)Ljavax/mail/Session;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    :goto_1
    const/4 v10, 0x1

    .line 58
    if-ne v8, v10, :cond_1

    .line 59
    .line 60
    aget-object v3, v0, v7

    .line 61
    .line 62
    invoke-virtual {v2, v3}, Ljavax/mail/Session;->getTransport(Ljavax/mail/Address;)Ljavax/mail/Transport;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    :try_start_0
    invoke-virtual {v2}, Ljavax/mail/Service;->connect()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2, v1, v0}, Ljavax/mail/Transport;->sendMessage(Ljavax/mail/Message;[Ljavax/mail/Address;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2}, Ljavax/mail/Service;->close()V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :catchall_0
    move-exception v0

    .line 77
    invoke-virtual {v2}, Ljavax/mail/Service;->close()V

    .line 78
    .line 79
    .line 80
    throw v0

    .line 81
    :cond_1
    invoke-virtual {v3}, Ljava/util/Hashtable;->elements()Ljava/util/Enumeration;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    move-object v13, v9

    .line 86
    const/4 v0, 0x0

    .line 87
    :goto_2
    invoke-interface {v3}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    if-nez v8, :cond_7

    .line 92
    .line 93
    if-nez v0, :cond_3

    .line 94
    .line 95
    invoke-virtual {v4}, Ljava/util/Vector;->size()I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-nez v0, :cond_3

    .line 100
    .line 101
    invoke-virtual {v6}, Ljava/util/Vector;->size()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_2

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_2
    return-void

    .line 109
    :cond_3
    :goto_3
    invoke-virtual {v5}, Ljava/util/Vector;->size()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-lez v0, :cond_4

    .line 114
    .line 115
    invoke-virtual {v5}, Ljava/util/Vector;->size()I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    new-array v0, v0, [Ljavax/mail/Address;

    .line 120
    .line 121
    invoke-virtual {v5, v0}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    move-object v14, v0

    .line 125
    goto :goto_4

    .line 126
    :cond_4
    move-object v14, v9

    .line 127
    :goto_4
    invoke-virtual {v6}, Ljava/util/Vector;->size()I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-lez v0, :cond_5

    .line 132
    .line 133
    invoke-virtual {v6}, Ljava/util/Vector;->size()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    new-array v0, v0, [Ljavax/mail/Address;

    .line 138
    .line 139
    invoke-virtual {v6, v0}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    move-object v15, v0

    .line 143
    goto :goto_5

    .line 144
    :cond_5
    move-object v15, v9

    .line 145
    :goto_5
    invoke-virtual {v4}, Ljava/util/Vector;->size()I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    if-lez v0, :cond_6

    .line 150
    .line 151
    invoke-virtual {v4}, Ljava/util/Vector;->size()I

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    new-array v9, v0, [Ljavax/mail/Address;

    .line 156
    .line 157
    invoke-virtual {v4, v9}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    :cond_6
    move-object/from16 v16, v9

    .line 161
    .line 162
    new-instance v0, Ljavax/mail/SendFailedException;

    .line 163
    .line 164
    const-string v12, "Sending failed"

    .line 165
    .line 166
    move-object v11, v0

    .line 167
    invoke-direct/range {v11 .. v16}, Ljavax/mail/SendFailedException;-><init>(Ljava/lang/String;Ljava/lang/Exception;[Ljavax/mail/Address;[Ljavax/mail/Address;[Ljavax/mail/Address;)V

    .line 168
    .line 169
    .line 170
    throw v0

    .line 171
    :cond_7
    invoke-interface {v3}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v8

    .line 175
    check-cast v8, Ljava/util/Vector;

    .line 176
    .line 177
    invoke-virtual {v8}, Ljava/util/Vector;->size()I

    .line 178
    .line 179
    .line 180
    move-result v11

    .line 181
    new-array v12, v11, [Ljavax/mail/Address;

    .line 182
    .line 183
    invoke-virtual {v8, v12}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    aget-object v8, v12, v7

    .line 187
    .line 188
    invoke-virtual {v2, v8}, Ljavax/mail/Session;->getTransport(Ljavax/mail/Address;)Ljavax/mail/Transport;

    .line 189
    .line 190
    .line 191
    move-result-object v8

    .line 192
    if-nez v8, :cond_9

    .line 193
    .line 194
    const/4 v8, 0x0

    .line 195
    :goto_6
    if-lt v8, v11, :cond_8

    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_8
    aget-object v14, v12, v8

    .line 199
    .line 200
    invoke-virtual {v4, v14}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    add-int/lit8 v8, v8, 0x1

    .line 204
    .line 205
    goto :goto_6

    .line 206
    :cond_9
    :try_start_1
    invoke-virtual {v8}, Ljavax/mail/Service;->connect()V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v8, v1, v12}, Ljavax/mail/Transport;->sendMessage(Ljavax/mail/Message;[Ljavax/mail/Address;)V
    :try_end_1
    .catch Ljavax/mail/SendFailedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljavax/mail/MessagingException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 210
    .line 211
    .line 212
    invoke-virtual {v8}, Ljavax/mail/Service;->close()V

    .line 213
    .line 214
    .line 215
    goto/16 :goto_2

    .line 216
    .line 217
    :catchall_1
    move-exception v0

    .line 218
    goto :goto_10

    .line 219
    :catch_0
    move-exception v0

    .line 220
    goto :goto_7

    .line 221
    :catch_1
    move-exception v0

    .line 222
    goto :goto_9

    .line 223
    :goto_7
    if-nez v13, :cond_a

    .line 224
    .line 225
    move-object v13, v0

    .line 226
    goto :goto_8

    .line 227
    :cond_a
    :try_start_2
    invoke-virtual {v13, v0}, Ljavax/mail/MessagingException;->setNextException(Ljava/lang/Exception;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 228
    .line 229
    .line 230
    :cond_b
    :goto_8
    invoke-virtual {v8}, Ljavax/mail/Service;->close()V

    .line 231
    .line 232
    .line 233
    const/4 v0, 0x1

    .line 234
    goto/16 :goto_2

    .line 235
    .line 236
    :goto_9
    if-nez v13, :cond_c

    .line 237
    .line 238
    move-object v13, v0

    .line 239
    goto :goto_a

    .line 240
    :cond_c
    :try_start_3
    invoke-virtual {v13, v0}, Ljavax/mail/MessagingException;->setNextException(Ljava/lang/Exception;)Z

    .line 241
    .line 242
    .line 243
    :goto_a
    invoke-virtual {v0}, Ljavax/mail/SendFailedException;->getInvalidAddresses()[Ljavax/mail/Address;

    .line 244
    .line 245
    .line 246
    move-result-object v11

    .line 247
    if-eqz v11, :cond_e

    .line 248
    .line 249
    const/4 v12, 0x0

    .line 250
    :goto_b
    array-length v14, v11

    .line 251
    if-lt v12, v14, :cond_d

    .line 252
    .line 253
    goto :goto_c

    .line 254
    :cond_d
    aget-object v14, v11, v12

    .line 255
    .line 256
    invoke-virtual {v4, v14}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    add-int/lit8 v12, v12, 0x1

    .line 260
    .line 261
    goto :goto_b

    .line 262
    :cond_e
    :goto_c
    invoke-virtual {v0}, Ljavax/mail/SendFailedException;->getValidSentAddresses()[Ljavax/mail/Address;

    .line 263
    .line 264
    .line 265
    move-result-object v11

    .line 266
    if-eqz v11, :cond_10

    .line 267
    .line 268
    const/4 v12, 0x0

    .line 269
    :goto_d
    array-length v14, v11

    .line 270
    if-lt v12, v14, :cond_f

    .line 271
    .line 272
    goto :goto_e

    .line 273
    :cond_f
    aget-object v14, v11, v12

    .line 274
    .line 275
    invoke-virtual {v5, v14}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    add-int/lit8 v12, v12, 0x1

    .line 279
    .line 280
    goto :goto_d

    .line 281
    :cond_10
    :goto_e
    invoke-virtual {v0}, Ljavax/mail/SendFailedException;->getValidUnsentAddresses()[Ljavax/mail/Address;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    if-eqz v0, :cond_b

    .line 286
    .line 287
    const/4 v11, 0x0

    .line 288
    :goto_f
    array-length v12, v0

    .line 289
    if-lt v11, v12, :cond_11

    .line 290
    .line 291
    goto :goto_8

    .line 292
    :cond_11
    aget-object v12, v0, v11

    .line 293
    .line 294
    invoke-virtual {v6, v12}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 295
    .line 296
    .line 297
    add-int/lit8 v11, v11, 0x1

    .line 298
    .line 299
    goto :goto_f

    .line 300
    :goto_10
    invoke-virtual {v8}, Ljavax/mail/Service;->close()V

    .line 301
    .line 302
    .line 303
    throw v0

    .line 304
    :cond_12
    new-instance v0, Ljavax/mail/SendFailedException;

    .line 305
    .line 306
    invoke-direct {v0, v2}, Ljavax/mail/SendFailedException;-><init>(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    throw v0

    .line 310
    :cond_13
    aget-object v9, v0, v8

    .line 311
    .line 312
    invoke-virtual {v9}, Ljavax/mail/Address;->getType()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v9

    .line 316
    invoke-virtual {v3, v9}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v9

    .line 320
    if-eqz v9, :cond_14

    .line 321
    .line 322
    aget-object v9, v0, v8

    .line 323
    .line 324
    invoke-virtual {v9}, Ljavax/mail/Address;->getType()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v9

    .line 328
    invoke-virtual {v3, v9}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v9

    .line 332
    check-cast v9, Ljava/util/Vector;

    .line 333
    .line 334
    aget-object v10, v0, v8

    .line 335
    .line 336
    invoke-virtual {v9, v10}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    goto :goto_11

    .line 340
    :cond_14
    new-instance v9, Ljava/util/Vector;

    .line 341
    .line 342
    invoke-direct {v9}, Ljava/util/Vector;-><init>()V

    .line 343
    .line 344
    .line 345
    aget-object v10, v0, v8

    .line 346
    .line 347
    invoke-virtual {v9, v10}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    aget-object v10, v0, v8

    .line 351
    .line 352
    invoke-virtual {v10}, Ljavax/mail/Address;->getType()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v10

    .line 356
    invoke-virtual {v3, v10, v9}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    :goto_11
    add-int/lit8 v8, v8, 0x1

    .line 360
    .line 361
    goto/16 :goto_0

    .line 362
    .line 363
    :cond_15
    new-instance v0, Ljavax/mail/SendFailedException;

    .line 364
    .line 365
    invoke-direct {v0, v2}, Ljavax/mail/SendFailedException;-><init>(Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    throw v0
.end method


# virtual methods
.method public declared-synchronized addTransportListener(Ljavax/mail/event/TransportListener;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Ljavax/mail/Transport;->transportListeners:Ljava/util/Vector;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Ljava/util/Vector;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Ljavax/mail/Transport;->transportListeners:Ljava/util/Vector;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    iget-object v0, p0, Ljavax/mail/Transport;->transportListeners:Ljava/util/Vector;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-void

    .line 23
    :goto_1
    monitor-exit p0

    .line 24
    throw p1
.end method

.method public notifyTransportListeners(I[Ljavax/mail/Address;[Ljavax/mail/Address;[Ljavax/mail/Address;Ljavax/mail/Message;)V
    .locals 8

    .line 1
    iget-object v0, p0, Ljavax/mail/Transport;->transportListeners:Ljava/util/Vector;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljavax/mail/event/TransportEvent;

    .line 7
    .line 8
    move-object v1, v0

    .line 9
    move-object v2, p0

    .line 10
    move v3, p1

    .line 11
    move-object v4, p2

    .line 12
    move-object v5, p3

    .line 13
    move-object v6, p4

    .line 14
    move-object v7, p5

    .line 15
    invoke-direct/range {v1 .. v7}, Ljavax/mail/event/TransportEvent;-><init>(Ljavax/mail/Transport;I[Ljavax/mail/Address;[Ljavax/mail/Address;[Ljavax/mail/Address;Ljavax/mail/Message;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Ljavax/mail/Transport;->transportListeners:Ljava/util/Vector;

    .line 19
    .line 20
    invoke-virtual {p0, v0, p1}, Ljavax/mail/Service;->queueEvent(Ljavax/mail/event/MailEvent;Ljava/util/Vector;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public declared-synchronized removeTransportListener(Ljavax/mail/event/TransportListener;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Ljavax/mail/Transport;->transportListeners:Ljava/util/Vector;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/Vector;->removeElement(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :goto_1
    monitor-exit p0

    .line 15
    throw p1
.end method

.method public abstract sendMessage(Ljavax/mail/Message;[Ljavax/mail/Address;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation
.end method
