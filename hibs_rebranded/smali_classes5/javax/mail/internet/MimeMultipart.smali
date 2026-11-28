.class public Ljavax/mail/internet/MimeMultipart;
.super Ljavax/mail/Multipart;
.source "SourceFile"


# static fields
.field private static bmparse:Z = true

.field private static ignoreMissingBoundaryParameter:Z = true

.field private static ignoreMissingEndBoundary:Z = true


# instance fields
.field private complete:Z

.field protected ds:Ljavax/activation/DataSource;

.field protected parsed:Z

.field private preamble:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    :try_start_0
    const-string v0, "mail.mime.multipart.ignoremissingendboundary"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    const/4 v1, 0x0

    .line 8
    const-string v2, "false"

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    :try_start_1
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x1

    .line 22
    :goto_0
    sput-boolean v0, Ljavax/mail/internet/MimeMultipart;->ignoreMissingEndBoundary:Z

    .line 23
    .line 24
    const-string v0, "mail.mime.multipart.ignoremissingboundaryparameter"

    .line 25
    .line 26
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v0, 0x1

    .line 41
    :goto_1
    sput-boolean v0, Ljavax/mail/internet/MimeMultipart;->ignoreMissingBoundaryParameter:Z

    .line 42
    .line 43
    const-string v0, "mail.mime.multipart.bmparse"

    .line 44
    .line 45
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    const/4 v1, 0x1

    .line 59
    :goto_2
    sput-boolean v1, Ljavax/mail/internet/MimeMultipart;->bmparse:Z
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0

    .line 60
    .line 61
    :catch_0
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "mixed"

    invoke-direct {p0, v0}, Ljavax/mail/internet/MimeMultipart;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljavax/mail/Multipart;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Ljavax/mail/internet/MimeMultipart;->ds:Ljavax/activation/DataSource;

    const/4 v1, 0x1

    .line 4
    iput-boolean v1, p0, Ljavax/mail/internet/MimeMultipart;->parsed:Z

    .line 5
    iput-boolean v1, p0, Ljavax/mail/internet/MimeMultipart;->complete:Z

    .line 6
    iput-object v0, p0, Ljavax/mail/internet/MimeMultipart;->preamble:Ljava/lang/String;

    .line 7
    invoke-static {}, Ljavax/mail/internet/UniqueValue;->getUniqueBoundaryValue()Ljava/lang/String;

    move-result-object v1

    .line 8
    new-instance v2, Ljavax/mail/internet/ContentType;

    const-string v3, "multipart"

    invoke-direct {v2, v3, p1, v0}, Ljavax/mail/internet/ContentType;-><init>(Ljava/lang/String;Ljava/lang/String;Ljavax/mail/internet/ParameterList;)V

    .line 9
    const-string p1, "boundary"

    invoke-virtual {v2, p1, v1}, Ljavax/mail/internet/ContentType;->setParameter(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    invoke-virtual {v2}, Ljavax/mail/internet/ContentType;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ljavax/mail/Multipart;->contentType:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljavax/activation/DataSource;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 11
    invoke-direct {p0}, Ljavax/mail/Multipart;-><init>()V

    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Ljavax/mail/internet/MimeMultipart;->ds:Ljavax/activation/DataSource;

    const/4 v1, 0x1

    .line 13
    iput-boolean v1, p0, Ljavax/mail/internet/MimeMultipart;->parsed:Z

    .line 14
    iput-boolean v1, p0, Ljavax/mail/internet/MimeMultipart;->complete:Z

    .line 15
    iput-object v0, p0, Ljavax/mail/internet/MimeMultipart;->preamble:Ljava/lang/String;

    .line 16
    instance-of v0, p1, Ljavax/mail/MessageAware;

    if-eqz v0, :cond_0

    .line 17
    move-object v0, p1

    check-cast v0, Ljavax/mail/MessageAware;

    invoke-interface {v0}, Ljavax/mail/MessageAware;->getMessageContext()Ljavax/mail/MessageContext;

    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljavax/mail/MessageContext;->getPart()Ljavax/mail/Part;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljavax/mail/Multipart;->setParent(Ljavax/mail/Part;)V

    .line 19
    :cond_0
    instance-of v0, p1, Ljavax/mail/MultipartDataSource;

    if-eqz v0, :cond_1

    .line 20
    check-cast p1, Ljavax/mail/MultipartDataSource;

    invoke-virtual {p0, p1}, Ljavax/mail/Multipart;->setMultipartDataSource(Ljavax/mail/MultipartDataSource;)V

    return-void

    :cond_1
    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Ljavax/mail/internet/MimeMultipart;->parsed:Z

    .line 22
    iput-object p1, p0, Ljavax/mail/internet/MimeMultipart;->ds:Ljavax/activation/DataSource;

    .line 23
    invoke-interface {p1}, Ljavax/activation/DataSource;->getContentType()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ljavax/mail/Multipart;->contentType:Ljava/lang/String;

    return-void
.end method

.method private declared-synchronized parsebm()V
    .locals 31
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-boolean v0, v1, Ljavax/mail/internet/MimeMultipart;->parsed:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    iget-object v0, v1, Ljavax/mail/internet/MimeMultipart;->ds:Ljavax/activation/DataSource;

    .line 11
    .line 12
    invoke-interface {v0}, Ljavax/activation/DataSource;->getInputStream()Ljava/io/InputStream;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    instance-of v2, v0, Ljava/io/ByteArrayInputStream;

    .line 17
    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    instance-of v2, v0, Ljava/io/BufferedInputStream;

    .line 21
    .line 22
    if-nez v2, :cond_1

    .line 23
    .line 24
    instance-of v2, v0, Ljavax/mail/internet/SharedInputStream;

    .line 25
    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    new-instance v2, Ljava/io/BufferedInputStream;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto/16 :goto_26

    .line 36
    .line 37
    :catch_0
    move-exception v0

    .line 38
    goto/16 :goto_25

    .line 39
    .line 40
    :cond_1
    move-object v2, v0

    .line 41
    :goto_0
    :try_start_2
    nop

    .line 42
    instance-of v0, v2, Ljavax/mail/internet/SharedInputStream;

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    move-object v0, v2

    .line 47
    check-cast v0, Ljavax/mail/internet/SharedInputStream;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    const/4 v0, 0x0

    .line 51
    :goto_1
    new-instance v4, Ljavax/mail/internet/ContentType;

    .line 52
    .line 53
    iget-object v5, v1, Ljavax/mail/Multipart;->contentType:Ljava/lang/String;

    .line 54
    .line 55
    invoke-direct {v4, v5}, Ljavax/mail/internet/ContentType;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v5, "boundary"

    .line 59
    .line 60
    invoke-virtual {v4, v5}, Ljavax/mail/internet/ContentType;->getParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    if-eqz v4, :cond_3

    .line 65
    .line 66
    new-instance v5, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    const-string v6, "--"

    .line 69
    .line 70
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    goto :goto_2

    .line 81
    :cond_3
    sget-boolean v4, Ljavax/mail/internet/MimeMultipart;->ignoreMissingBoundaryParameter:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 82
    .line 83
    if-eqz v4, :cond_34

    .line 84
    .line 85
    const/4 v4, 0x0

    .line 86
    :goto_2
    :try_start_3
    new-instance v5, Lcom/sun/mail/util/LineInputStream;

    .line 87
    .line 88
    invoke-direct {v5, v2}, Lcom/sun/mail/util/LineInputStream;-><init>(Ljava/io/InputStream;)V

    .line 89
    .line 90
    .line 91
    const/4 v6, 0x0

    .line 92
    const/4 v7, 0x0

    .line 93
    :goto_3
    invoke-virtual {v5}, Lcom/sun/mail/util/LineInputStream;->readLine()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    const/16 v9, 0x9

    .line 98
    .line 99
    const/16 v10, 0x20

    .line 100
    .line 101
    const/4 v12, 0x0

    .line 102
    const/4 v13, 0x1

    .line 103
    if-nez v8, :cond_4

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_4
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 107
    .line 108
    .line 109
    move-result v14

    .line 110
    sub-int/2addr v14, v13

    .line 111
    :goto_4
    if-gez v14, :cond_5

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_5
    invoke-virtual {v8, v14}, Ljava/lang/String;->charAt(I)C

    .line 115
    .line 116
    .line 117
    move-result v15

    .line 118
    if-eq v15, v10, :cond_33

    .line 119
    .line 120
    if-eq v15, v9, :cond_33

    .line 121
    .line 122
    :goto_5
    add-int/lit8 v14, v14, 0x1

    .line 123
    .line 124
    invoke-virtual {v8, v12, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    if-eqz v4, :cond_7

    .line 129
    .line 130
    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v14

    .line 134
    if-eqz v14, :cond_6

    .line 135
    .line 136
    goto :goto_6

    .line 137
    :cond_6
    move-object/from16 v26, v5

    .line 138
    .line 139
    goto/16 :goto_20

    .line 140
    .line 141
    :catchall_1
    move-exception v0

    .line 142
    goto/16 :goto_24

    .line 143
    .line 144
    :catch_1
    move-exception v0

    .line 145
    goto/16 :goto_23

    .line 146
    .line 147
    :cond_7
    const-string v14, "--"

    .line 148
    .line 149
    invoke-virtual {v8, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 150
    .line 151
    .line 152
    move-result v14

    .line 153
    if-eqz v14, :cond_6

    .line 154
    .line 155
    move-object v4, v8

    .line 156
    :goto_6
    if-eqz v8, :cond_2f

    .line 157
    .line 158
    if-eqz v6, :cond_8

    .line 159
    .line 160
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    iput-object v6, v1, Ljavax/mail/internet/MimeMultipart;->preamble:Ljava/lang/String;

    .line 165
    .line 166
    :cond_8
    invoke-static {v4}, Lcom/sun/mail/util/ASCIIUtility;->getBytes(Ljava/lang/String;)[B

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    array-length v6, v4

    .line 171
    const/16 v7, 0x100

    .line 172
    .line 173
    new-array v7, v7, [I

    .line 174
    .line 175
    const/4 v8, 0x0

    .line 176
    :goto_7
    if-lt v8, v6, :cond_2e

    .line 177
    .line 178
    new-array v8, v6, [I

    .line 179
    .line 180
    move v14, v6

    .line 181
    :goto_8
    if-gtz v14, :cond_2a

    .line 182
    .line 183
    add-int/lit8 v14, v6, -0x1

    .line 184
    .line 185
    aput v13, v8, v14

    .line 186
    .line 187
    const-wide/16 v15, 0x0

    .line 188
    .line 189
    move-wide/from16 v17, v15

    .line 190
    .line 191
    const/16 v19, 0x0

    .line 192
    .line 193
    :goto_9
    if-eqz v19, :cond_9

    .line 194
    .line 195
    goto :goto_a

    .line 196
    :cond_9
    if-eqz v0, :cond_e

    .line 197
    .line 198
    invoke-interface {v0}, Ljavax/mail/internet/SharedInputStream;->getPosition()J

    .line 199
    .line 200
    .line 201
    move-result-wide v15

    .line 202
    :cond_a
    invoke-virtual {v5}, Lcom/sun/mail/util/LineInputStream;->readLine()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v20

    .line 206
    if-eqz v20, :cond_b

    .line 207
    .line 208
    invoke-virtual/range {v20 .. v20}, Ljava/lang/String;->length()I

    .line 209
    .line 210
    .line 211
    move-result v21

    .line 212
    if-gtz v21, :cond_a

    .line 213
    .line 214
    :cond_b
    if-nez v20, :cond_d

    .line 215
    .line 216
    sget-boolean v0, Ljavax/mail/internet/MimeMultipart;->ignoreMissingEndBoundary:Z

    .line 217
    .line 218
    if-eqz v0, :cond_c

    .line 219
    .line 220
    iput-boolean v12, v1, Ljavax/mail/internet/MimeMultipart;->complete:Z
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 221
    .line 222
    :goto_a
    :try_start_4
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 223
    .line 224
    .line 225
    :catch_2
    :try_start_5
    iput-boolean v13, v1, Ljavax/mail/internet/MimeMultipart;->parsed:Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 226
    .line 227
    monitor-exit p0

    .line 228
    return-void

    .line 229
    :cond_c
    :try_start_6
    new-instance v0, Ljavax/mail/MessagingException;

    .line 230
    .line 231
    const-string v3, "missing multipart end boundary"

    .line 232
    .line 233
    invoke-direct {v0, v3}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    throw v0

    .line 237
    :cond_d
    move-wide/from16 v22, v15

    .line 238
    .line 239
    const/4 v15, 0x0

    .line 240
    goto :goto_b

    .line 241
    :cond_e
    invoke-virtual {v1, v2}, Ljavax/mail/internet/MimeMultipart;->createInternetHeaders(Ljava/io/InputStream;)Ljavax/mail/internet/InternetHeaders;

    .line 242
    .line 243
    .line 244
    move-result-object v20

    .line 245
    move-wide/from16 v22, v15

    .line 246
    .line 247
    move-object/from16 v15, v20

    .line 248
    .line 249
    :goto_b
    invoke-virtual {v2}, Ljava/io/InputStream;->markSupported()Z

    .line 250
    .line 251
    .line 252
    move-result v16

    .line 253
    if-eqz v16, :cond_29

    .line 254
    .line 255
    if-nez v0, :cond_f

    .line 256
    .line 257
    new-instance v16, Ljava/io/ByteArrayOutputStream;

    .line 258
    .line 259
    invoke-direct/range {v16 .. v16}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 260
    .line 261
    .line 262
    move-object/from16 v3, v16

    .line 263
    .line 264
    goto :goto_c

    .line 265
    :cond_f
    invoke-interface {v0}, Ljavax/mail/internet/SharedInputStream;->getPosition()J

    .line 266
    .line 267
    .line 268
    move-result-wide v17

    .line 269
    const/4 v3, 0x0

    .line 270
    :goto_c
    new-array v9, v6, [B

    .line 271
    .line 272
    new-array v10, v6, [B

    .line 273
    .line 274
    const/4 v13, 0x0

    .line 275
    const/16 v24, 0x1

    .line 276
    .line 277
    :goto_d
    add-int/lit16 v11, v6, 0x3ec

    .line 278
    .line 279
    invoke-virtual {v2, v11}, Ljava/io/InputStream;->mark(I)V

    .line 280
    .line 281
    .line 282
    invoke-static {v2, v9, v12, v6}, Ljavax/mail/internet/MimeMultipart;->readFully(Ljava/io/InputStream;[BII)I

    .line 283
    .line 284
    .line 285
    move-result v11

    .line 286
    if-ge v11, v6, :cond_12

    .line 287
    .line 288
    sget-boolean v19, Ljavax/mail/internet/MimeMultipart;->ignoreMissingEndBoundary:Z

    .line 289
    .line 290
    if-eqz v19, :cond_11

    .line 291
    .line 292
    if-eqz v0, :cond_10

    .line 293
    .line 294
    invoke-interface {v0}, Ljavax/mail/internet/SharedInputStream;->getPosition()J

    .line 295
    .line 296
    .line 297
    move-result-wide v17

    .line 298
    :cond_10
    iput-boolean v12, v1, Ljavax/mail/internet/MimeMultipart;->complete:Z

    .line 299
    .line 300
    move-object/from16 v26, v5

    .line 301
    .line 302
    move-object v12, v7

    .line 303
    move-object/from16 v28, v8

    .line 304
    .line 305
    move-wide/from16 v7, v17

    .line 306
    .line 307
    const/16 v19, 0x1

    .line 308
    .line 309
    const/16 v29, 0x0

    .line 310
    .line 311
    goto/16 :goto_16

    .line 312
    .line 313
    :cond_11
    new-instance v0, Ljavax/mail/MessagingException;

    .line 314
    .line 315
    const-string v3, "missing multipart end boundary"

    .line 316
    .line 317
    invoke-direct {v0, v3}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    throw v0

    .line 321
    :cond_12
    move/from16 v25, v14

    .line 322
    .line 323
    :goto_e
    if-gez v25, :cond_13

    .line 324
    .line 325
    move-object/from16 v26, v5

    .line 326
    .line 327
    goto :goto_f

    .line 328
    :cond_13
    aget-byte v12, v9, v25

    .line 329
    .line 330
    move-object/from16 v26, v5

    .line 331
    .line 332
    aget-byte v5, v4, v25

    .line 333
    .line 334
    if-eq v12, v5, :cond_28

    .line 335
    .line 336
    :goto_f
    if-gez v25, :cond_23

    .line 337
    .line 338
    const/16 v5, 0xd

    .line 339
    .line 340
    if-nez v24, :cond_16

    .line 341
    .line 342
    add-int/lit8 v25, v13, -0x1

    .line 343
    .line 344
    aget-byte v12, v10, v25

    .line 345
    .line 346
    if-eq v12, v5, :cond_14

    .line 347
    .line 348
    const/16 v5, 0xa

    .line 349
    .line 350
    if-ne v12, v5, :cond_16

    .line 351
    .line 352
    goto :goto_10

    .line 353
    :cond_14
    const/16 v5, 0xa

    .line 354
    .line 355
    :goto_10
    if-ne v12, v5, :cond_15

    .line 356
    .line 357
    const/4 v5, 0x2

    .line 358
    if-lt v13, v5, :cond_15

    .line 359
    .line 360
    add-int/lit8 v5, v13, -0x2

    .line 361
    .line 362
    aget-byte v5, v10, v5

    .line 363
    .line 364
    const/16 v12, 0xd

    .line 365
    .line 366
    if-ne v5, v12, :cond_15

    .line 367
    .line 368
    const/4 v5, 0x2

    .line 369
    goto :goto_11

    .line 370
    :cond_15
    const/4 v5, 0x1

    .line 371
    goto :goto_11

    .line 372
    :cond_16
    const/4 v5, 0x0

    .line 373
    :goto_11
    if-nez v24, :cond_18

    .line 374
    .line 375
    if-lez v5, :cond_17

    .line 376
    .line 377
    goto :goto_12

    .line 378
    :cond_17
    move-object/from16 v27, v4

    .line 379
    .line 380
    move-object v12, v7

    .line 381
    move-object/from16 v28, v8

    .line 382
    .line 383
    goto/16 :goto_19

    .line 384
    .line 385
    :cond_18
    :goto_12
    if-eqz v0, :cond_19

    .line 386
    .line 387
    invoke-interface {v0}, Ljavax/mail/internet/SharedInputStream;->getPosition()J

    .line 388
    .line 389
    .line 390
    move-result-wide v17

    .line 391
    move-object v12, v7

    .line 392
    move-object/from16 v28, v8

    .line 393
    .line 394
    int-to-long v7, v6

    .line 395
    sub-long v17, v17, v7

    .line 396
    .line 397
    int-to-long v7, v5

    .line 398
    sub-long v17, v17, v7

    .line 399
    .line 400
    goto :goto_13

    .line 401
    :cond_19
    move-object v12, v7

    .line 402
    move-object/from16 v28, v8

    .line 403
    .line 404
    :goto_13
    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    .line 405
    .line 406
    .line 407
    move-result v7

    .line 408
    const/16 v8, 0x2d

    .line 409
    .line 410
    if-ne v7, v8, :cond_1a

    .line 411
    .line 412
    move/from16 v29, v5

    .line 413
    .line 414
    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    .line 415
    .line 416
    .line 417
    move-result v5

    .line 418
    if-ne v5, v8, :cond_1b

    .line 419
    .line 420
    const/4 v5, 0x1

    .line 421
    iput-boolean v5, v1, Ljavax/mail/internet/MimeMultipart;->complete:Z

    .line 422
    .line 423
    move-wide/from16 v7, v17

    .line 424
    .line 425
    const/16 v19, 0x1

    .line 426
    .line 427
    goto :goto_16

    .line 428
    :cond_1a
    move/from16 v29, v5

    .line 429
    .line 430
    :cond_1b
    :goto_14
    const/16 v5, 0x20

    .line 431
    .line 432
    if-eq v7, v5, :cond_22

    .line 433
    .line 434
    const/16 v8, 0x9

    .line 435
    .line 436
    if-eq v7, v8, :cond_22

    .line 437
    .line 438
    const/16 v5, 0xa

    .line 439
    .line 440
    if-ne v7, v5, :cond_1c

    .line 441
    .line 442
    goto :goto_15

    .line 443
    :cond_1c
    const/16 v8, 0xd

    .line 444
    .line 445
    if-ne v7, v8, :cond_21

    .line 446
    .line 447
    const/4 v7, 0x1

    .line 448
    invoke-virtual {v2, v7}, Ljava/io/InputStream;->mark(I)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    .line 452
    .line 453
    .line 454
    move-result v7

    .line 455
    if-eq v7, v5, :cond_1d

    .line 456
    .line 457
    invoke-virtual {v2}, Ljava/io/InputStream;->reset()V

    .line 458
    .line 459
    .line 460
    :cond_1d
    :goto_15
    move-wide/from16 v7, v17

    .line 461
    .line 462
    :goto_16
    if-eqz v0, :cond_1e

    .line 463
    .line 464
    move-object/from16 v27, v4

    .line 465
    .line 466
    move-wide/from16 v4, v22

    .line 467
    .line 468
    invoke-interface {v0, v4, v5, v7, v8}, Ljavax/mail/internet/SharedInputStream;->newStream(JJ)Ljava/io/InputStream;

    .line 469
    .line 470
    .line 471
    move-result-object v3

    .line 472
    invoke-virtual {v1, v3}, Ljavax/mail/internet/MimeMultipart;->createMimeBodyPart(Ljava/io/InputStream;)Ljavax/mail/internet/MimeBodyPart;

    .line 473
    .line 474
    .line 475
    move-result-object v3

    .line 476
    move-wide/from16 v22, v4

    .line 477
    .line 478
    goto :goto_18

    .line 479
    :cond_1e
    move-object/from16 v27, v4

    .line 480
    .line 481
    move-wide/from16 v4, v22

    .line 482
    .line 483
    sub-int v13, v13, v29

    .line 484
    .line 485
    if-lez v13, :cond_1f

    .line 486
    .line 487
    move-wide/from16 v22, v4

    .line 488
    .line 489
    const/4 v4, 0x0

    .line 490
    invoke-virtual {v3, v10, v4, v13}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 491
    .line 492
    .line 493
    goto :goto_17

    .line 494
    :cond_1f
    move-wide/from16 v22, v4

    .line 495
    .line 496
    :goto_17
    iget-boolean v4, v1, Ljavax/mail/internet/MimeMultipart;->complete:Z

    .line 497
    .line 498
    if-nez v4, :cond_20

    .line 499
    .line 500
    if-lez v11, :cond_20

    .line 501
    .line 502
    const/4 v4, 0x0

    .line 503
    invoke-virtual {v3, v9, v4, v11}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 504
    .line 505
    .line 506
    :cond_20
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 507
    .line 508
    .line 509
    move-result-object v3

    .line 510
    invoke-virtual {v1, v15, v3}, Ljavax/mail/internet/MimeMultipart;->createMimeBodyPart(Ljavax/mail/internet/InternetHeaders;[B)Ljavax/mail/internet/MimeBodyPart;

    .line 511
    .line 512
    .line 513
    move-result-object v3

    .line 514
    :goto_18
    invoke-super {v1, v3}, Ljavax/mail/Multipart;->addBodyPart(Ljavax/mail/BodyPart;)V

    .line 515
    .line 516
    .line 517
    move-wide/from16 v17, v7

    .line 518
    .line 519
    move-object v7, v12

    .line 520
    move-wide/from16 v15, v22

    .line 521
    .line 522
    move-object/from16 v5, v26

    .line 523
    .line 524
    move-object/from16 v4, v27

    .line 525
    .line 526
    move-object/from16 v8, v28

    .line 527
    .line 528
    const/16 v9, 0x9

    .line 529
    .line 530
    const/16 v10, 0x20

    .line 531
    .line 532
    const/4 v12, 0x0

    .line 533
    const/4 v13, 0x1

    .line 534
    goto/16 :goto_9

    .line 535
    .line 536
    :cond_21
    move-object/from16 v27, v4

    .line 537
    .line 538
    :goto_19
    const/16 v25, 0x0

    .line 539
    .line 540
    goto :goto_1a

    .line 541
    :cond_22
    move-object/from16 v27, v4

    .line 542
    .line 543
    const/16 v4, 0xa

    .line 544
    .line 545
    const/16 v8, 0xd

    .line 546
    .line 547
    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    .line 548
    .line 549
    .line 550
    move-result v7

    .line 551
    move-object/from16 v4, v27

    .line 552
    .line 553
    goto :goto_14

    .line 554
    :cond_23
    move-object/from16 v27, v4

    .line 555
    .line 556
    move-object v12, v7

    .line 557
    move-object/from16 v28, v8

    .line 558
    .line 559
    :goto_1a
    add-int/lit8 v4, v25, 0x1

    .line 560
    .line 561
    aget-byte v5, v9, v25

    .line 562
    .line 563
    and-int/lit8 v5, v5, 0x7f

    .line 564
    .line 565
    aget v5, v12, v5

    .line 566
    .line 567
    sub-int/2addr v4, v5

    .line 568
    aget v5, v28, v25

    .line 569
    .line 570
    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    .line 571
    .line 572
    .line 573
    move-result v4

    .line 574
    const/4 v5, 0x2

    .line 575
    if-ge v4, v5, :cond_26

    .line 576
    .line 577
    if-nez v0, :cond_24

    .line 578
    .line 579
    const/4 v4, 0x1

    .line 580
    if-le v13, v4, :cond_24

    .line 581
    .line 582
    add-int/lit8 v4, v13, -0x1

    .line 583
    .line 584
    const/4 v5, 0x0

    .line 585
    invoke-virtual {v3, v10, v5, v4}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 586
    .line 587
    .line 588
    :cond_24
    invoke-virtual {v2}, Ljava/io/InputStream;->reset()V

    .line 589
    .line 590
    .line 591
    const-wide/16 v4, 0x1

    .line 592
    .line 593
    invoke-direct {v1, v2, v4, v5}, Ljavax/mail/internet/MimeMultipart;->skipFully(Ljava/io/InputStream;J)V

    .line 594
    .line 595
    .line 596
    const/4 v5, 0x1

    .line 597
    if-lt v13, v5, :cond_25

    .line 598
    .line 599
    add-int/lit8 v13, v13, -0x1

    .line 600
    .line 601
    aget-byte v4, v10, v13

    .line 602
    .line 603
    const/4 v7, 0x0

    .line 604
    aput-byte v4, v10, v7

    .line 605
    .line 606
    aget-byte v4, v9, v7

    .line 607
    .line 608
    aput-byte v4, v10, v5

    .line 609
    .line 610
    const/4 v13, 0x2

    .line 611
    goto :goto_1c

    .line 612
    :cond_25
    const/4 v4, 0x0

    .line 613
    aget-byte v7, v9, v4

    .line 614
    .line 615
    aput-byte v7, v10, v4

    .line 616
    .line 617
    const/4 v13, 0x1

    .line 618
    goto :goto_1c

    .line 619
    :cond_26
    const/4 v5, 0x1

    .line 620
    if-lez v13, :cond_27

    .line 621
    .line 622
    if-nez v0, :cond_27

    .line 623
    .line 624
    const/4 v7, 0x0

    .line 625
    invoke-virtual {v3, v10, v7, v13}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 626
    .line 627
    .line 628
    goto :goto_1b

    .line 629
    :cond_27
    const/4 v7, 0x0

    .line 630
    :goto_1b
    invoke-virtual {v2}, Ljava/io/InputStream;->reset()V

    .line 631
    .line 632
    .line 633
    int-to-long v7, v4

    .line 634
    invoke-direct {v1, v2, v7, v8}, Ljavax/mail/internet/MimeMultipart;->skipFully(Ljava/io/InputStream;J)V

    .line 635
    .line 636
    .line 637
    move v13, v4

    .line 638
    move-object/from16 v30, v10

    .line 639
    .line 640
    move-object v10, v9

    .line 641
    move-object/from16 v9, v30

    .line 642
    .line 643
    :goto_1c
    move-object v7, v12

    .line 644
    move-object/from16 v5, v26

    .line 645
    .line 646
    move-object/from16 v4, v27

    .line 647
    .line 648
    move-object/from16 v8, v28

    .line 649
    .line 650
    const/4 v12, 0x0

    .line 651
    const/16 v24, 0x0

    .line 652
    .line 653
    goto/16 :goto_d

    .line 654
    .line 655
    :cond_28
    move-object/from16 v27, v4

    .line 656
    .line 657
    move-object v12, v7

    .line 658
    move-object/from16 v28, v8

    .line 659
    .line 660
    const/4 v5, 0x1

    .line 661
    add-int/lit8 v25, v25, -0x1

    .line 662
    .line 663
    move-object/from16 v5, v26

    .line 664
    .line 665
    const/4 v12, 0x0

    .line 666
    goto/16 :goto_e

    .line 667
    .line 668
    :cond_29
    new-instance v0, Ljavax/mail/MessagingException;

    .line 669
    .line 670
    const-string v3, "Stream doesn\'t support mark"

    .line 671
    .line 672
    invoke-direct {v0, v3}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 673
    .line 674
    .line 675
    throw v0

    .line 676
    :cond_2a
    move-object/from16 v27, v4

    .line 677
    .line 678
    move-object/from16 v26, v5

    .line 679
    .line 680
    move-object v12, v7

    .line 681
    move-object/from16 v28, v8

    .line 682
    .line 683
    const/4 v5, 0x1

    .line 684
    add-int/lit8 v3, v6, -0x1

    .line 685
    .line 686
    :goto_1d
    if-ge v3, v14, :cond_2c

    .line 687
    .line 688
    :goto_1e
    if-gtz v3, :cond_2b

    .line 689
    .line 690
    goto :goto_1f

    .line 691
    :cond_2b
    add-int/lit8 v3, v3, -0x1

    .line 692
    .line 693
    aput v14, v28, v3

    .line 694
    .line 695
    goto :goto_1e

    .line 696
    :cond_2c
    aget-byte v4, v27, v3

    .line 697
    .line 698
    sub-int v7, v3, v14

    .line 699
    .line 700
    aget-byte v7, v27, v7

    .line 701
    .line 702
    if-ne v4, v7, :cond_2d

    .line 703
    .line 704
    add-int/lit8 v4, v3, -0x1

    .line 705
    .line 706
    aput v14, v28, v4

    .line 707
    .line 708
    add-int/lit8 v3, v3, -0x1

    .line 709
    .line 710
    goto :goto_1d

    .line 711
    :cond_2d
    :goto_1f
    add-int/lit8 v14, v14, -0x1

    .line 712
    .line 713
    move-object v7, v12

    .line 714
    move-object/from16 v5, v26

    .line 715
    .line 716
    move-object/from16 v4, v27

    .line 717
    .line 718
    move-object/from16 v8, v28

    .line 719
    .line 720
    const/16 v9, 0x9

    .line 721
    .line 722
    const/16 v10, 0x20

    .line 723
    .line 724
    const/4 v12, 0x0

    .line 725
    const/4 v13, 0x1

    .line 726
    goto/16 :goto_8

    .line 727
    .line 728
    :cond_2e
    move-object/from16 v27, v4

    .line 729
    .line 730
    move-object/from16 v26, v5

    .line 731
    .line 732
    move-object v12, v7

    .line 733
    const/16 v3, 0x9

    .line 734
    .line 735
    const/4 v5, 0x1

    .line 736
    aget-byte v4, v27, v8

    .line 737
    .line 738
    add-int/lit8 v8, v8, 0x1

    .line 739
    .line 740
    aput v8, v12, v4

    .line 741
    .line 742
    move-object v7, v12

    .line 743
    move-object/from16 v5, v26

    .line 744
    .line 745
    move-object/from16 v4, v27

    .line 746
    .line 747
    const/16 v9, 0x9

    .line 748
    .line 749
    const/16 v10, 0x20

    .line 750
    .line 751
    const/4 v12, 0x0

    .line 752
    const/4 v13, 0x1

    .line 753
    goto/16 :goto_7

    .line 754
    .line 755
    :cond_2f
    new-instance v0, Ljavax/mail/MessagingException;

    .line 756
    .line 757
    const-string v3, "Missing start boundary"

    .line 758
    .line 759
    invoke-direct {v0, v3}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 760
    .line 761
    .line 762
    throw v0

    .line 763
    :goto_20
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 764
    .line 765
    .line 766
    move-result v3
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 767
    if-lez v3, :cond_32

    .line 768
    .line 769
    if-nez v7, :cond_30

    .line 770
    .line 771
    :try_start_7
    const-string v3, "line.separator"

    .line 772
    .line 773
    const-string v5, "\n"

    .line 774
    .line 775
    invoke-static {v3, v5}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 776
    .line 777
    .line 778
    move-result-object v3
    :try_end_7
    .catch Ljava/lang/SecurityException; {:try_start_7 .. :try_end_7} :catch_3
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 779
    :goto_21
    move-object v7, v3

    .line 780
    goto :goto_22

    .line 781
    :catch_3
    :try_start_8
    const-string v3, "\n"

    .line 782
    .line 783
    goto :goto_21

    .line 784
    :cond_30
    :goto_22
    if-nez v6, :cond_31

    .line 785
    .line 786
    new-instance v3, Ljava/lang/StringBuffer;

    .line 787
    .line 788
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 789
    .line 790
    .line 791
    move-result v5

    .line 792
    const/4 v9, 0x2

    .line 793
    add-int/2addr v5, v9

    .line 794
    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 795
    .line 796
    .line 797
    move-object v6, v3

    .line 798
    :cond_31
    invoke-virtual {v6, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 799
    .line 800
    .line 801
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 802
    .line 803
    .line 804
    :cond_32
    move-object/from16 v5, v26

    .line 805
    .line 806
    goto/16 :goto_3

    .line 807
    .line 808
    :cond_33
    move-object/from16 v26, v5

    .line 809
    .line 810
    const/16 v3, 0x9

    .line 811
    .line 812
    const/4 v5, 0x1

    .line 813
    const/4 v9, 0x2

    .line 814
    const/4 v10, 0x0

    .line 815
    add-int/lit8 v14, v14, -0x1

    .line 816
    .line 817
    move-object/from16 v5, v26

    .line 818
    .line 819
    const/16 v9, 0x9

    .line 820
    .line 821
    const/16 v10, 0x20

    .line 822
    .line 823
    const/4 v12, 0x0

    .line 824
    const/4 v13, 0x1

    .line 825
    goto/16 :goto_4

    .line 826
    .line 827
    :goto_23
    :try_start_9
    new-instance v3, Ljavax/mail/MessagingException;

    .line 828
    .line 829
    const-string v4, "IO Error"

    .line 830
    .line 831
    invoke-direct {v3, v4, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 832
    .line 833
    .line 834
    throw v3
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 835
    :goto_24
    :try_start_a
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_4
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 836
    .line 837
    .line 838
    :catch_4
    :try_start_b
    throw v0

    .line 839
    :cond_34
    new-instance v0, Ljavax/mail/MessagingException;

    .line 840
    .line 841
    const-string v2, "Missing boundary parameter"

    .line 842
    .line 843
    invoke-direct {v0, v2}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 844
    .line 845
    .line 846
    throw v0

    .line 847
    :goto_25
    new-instance v2, Ljavax/mail/MessagingException;

    .line 848
    .line 849
    const-string v3, "No inputstream from datasource"

    .line 850
    .line 851
    invoke-direct {v2, v3, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 852
    .line 853
    .line 854
    throw v2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 855
    :goto_26
    monitor-exit p0

    .line 856
    throw v0
.end method

.method private static readFully(Ljava/io/InputStream;[BII)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p3, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    :goto_0
    if-gtz p3, :cond_1

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Ljava/io/InputStream;->read([BII)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-gtz v1, :cond_3

    .line 13
    .line 14
    :goto_1
    if-lez v0, :cond_2

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_2
    const/4 v0, -0x1

    .line 18
    :goto_2
    return v0

    .line 19
    :cond_3
    add-int/2addr p2, v1

    .line 20
    add-int/2addr v0, v1

    .line 21
    sub-int/2addr p3, v1

    .line 22
    goto :goto_0
.end method

.method private skipFully(Ljava/io/InputStream;J)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-gtz v2, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1, p2, p3}, Ljava/io/InputStream;->skip(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    cmp-long v4, v2, v0

    .line 13
    .line 14
    if-lez v4, :cond_1

    .line 15
    .line 16
    sub-long/2addr p2, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    new-instance p1, Ljava/io/EOFException;

    .line 19
    .line 20
    const-string p2, "can\'t skip"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method


# virtual methods
.method public declared-synchronized addBodyPart(Ljavax/mail/BodyPart;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Ljavax/mail/internet/MimeMultipart;->parse()V

    .line 2
    invoke-super {p0, p1}, Ljavax/mail/Multipart;->addBodyPart(Ljavax/mail/BodyPart;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized addBodyPart(Ljavax/mail/BodyPart;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    monitor-enter p0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Ljavax/mail/internet/MimeMultipart;->parse()V

    .line 5
    invoke-super {p0, p1, p2}, Ljavax/mail/Multipart;->addBodyPart(Ljavax/mail/BodyPart;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public createInternetHeaders(Ljava/io/InputStream;)Ljavax/mail/internet/InternetHeaders;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljavax/mail/internet/InternetHeaders;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljavax/mail/internet/InternetHeaders;-><init>(Ljava/io/InputStream;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public createMimeBodyPart(Ljava/io/InputStream;)Ljavax/mail/internet/MimeBodyPart;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 2
    new-instance v0, Ljavax/mail/internet/MimeBodyPart;

    invoke-direct {v0, p1}, Ljavax/mail/internet/MimeBodyPart;-><init>(Ljava/io/InputStream;)V

    return-object v0
.end method

.method public createMimeBodyPart(Ljavax/mail/internet/InternetHeaders;[B)Ljavax/mail/internet/MimeBodyPart;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljavax/mail/internet/MimeBodyPart;

    invoke-direct {v0, p1, p2}, Ljavax/mail/internet/MimeBodyPart;-><init>(Ljavax/mail/internet/InternetHeaders;[B)V

    return-object v0
.end method

.method public declared-synchronized getBodyPart(I)Ljavax/mail/BodyPart;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Ljavax/mail/internet/MimeMultipart;->parse()V

    .line 2
    invoke-super {p0, p1}, Ljavax/mail/Multipart;->getBodyPart(I)Ljavax/mail/BodyPart;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized getBodyPart(Ljava/lang/String;)Ljavax/mail/BodyPart;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    monitor-enter p0

    .line 3
    :try_start_0
    invoke-virtual {p0}, Ljavax/mail/internet/MimeMultipart;->parse()V

    .line 4
    invoke-virtual {p0}, Ljavax/mail/internet/MimeMultipart;->getCount()I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    :goto_0
    if-lt v1, v0, :cond_0

    .line 5
    monitor-exit p0

    const/4 p1, 0x0

    return-object p1

    .line 6
    :cond_0
    :try_start_1
    invoke-virtual {p0, v1}, Ljavax/mail/internet/MimeMultipart;->getBodyPart(I)Ljavax/mail/BodyPart;

    move-result-object v2

    check-cast v2, Ljavax/mail/internet/MimeBodyPart;

    .line 7
    invoke-virtual {v2}, Ljavax/mail/internet/MimeBodyPart;->getContentID()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_1

    .line 8
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v3, :cond_1

    .line 9
    monitor-exit p0

    return-object v2

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 10
    :goto_1
    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized getCount()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Ljavax/mail/internet/MimeMultipart;->parse()V

    .line 3
    .line 4
    .line 5
    invoke-super {p0}, Ljavax/mail/Multipart;->getCount()I

    .line 6
    .line 7
    .line 8
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    monitor-exit p0

    .line 10
    return v0

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    monitor-exit p0

    .line 13
    throw v0
.end method

.method public declared-synchronized getPreamble()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Ljavax/mail/internet/MimeMultipart;->parse()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Ljavax/mail/internet/MimeMultipart;->preamble:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-object v0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0

    .line 11
    throw v0
.end method

.method public declared-synchronized isComplete()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Ljavax/mail/internet/MimeMultipart;->parse()V

    .line 3
    .line 4
    .line 5
    iget-boolean v0, p0, Ljavax/mail/internet/MimeMultipart;->complete:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return v0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0

    .line 11
    throw v0
.end method

.method public declared-synchronized parse()V
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-boolean v0, v1, Ljavax/mail/internet/MimeMultipart;->parsed:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    sget-boolean v0, Ljavax/mail/internet/MimeMultipart;->bmparse:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-direct/range {p0 .. p0}, Ljavax/mail/internet/MimeMultipart;->parsebm()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    goto/16 :goto_1c

    .line 21
    .line 22
    :cond_1
    :try_start_2
    iget-object v0, v1, Ljavax/mail/internet/MimeMultipart;->ds:Ljavax/activation/DataSource;

    .line 23
    .line 24
    invoke-interface {v0}, Ljavax/activation/DataSource;->getInputStream()Ljava/io/InputStream;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    instance-of v2, v0, Ljava/io/ByteArrayInputStream;

    .line 29
    .line 30
    if-nez v2, :cond_2

    .line 31
    .line 32
    instance-of v2, v0, Ljava/io/BufferedInputStream;

    .line 33
    .line 34
    if-nez v2, :cond_2

    .line 35
    .line 36
    instance-of v2, v0, Ljavax/mail/internet/SharedInputStream;

    .line 37
    .line 38
    if-nez v2, :cond_2

    .line 39
    .line 40
    new-instance v2, Ljava/io/BufferedInputStream;

    .line 41
    .line 42
    invoke-direct {v2, v0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catch_0
    move-exception v0

    .line 47
    goto/16 :goto_1b

    .line 48
    .line 49
    :cond_2
    move-object v2, v0

    .line 50
    :goto_0
    :try_start_3
    nop

    .line 51
    instance-of v0, v2, Ljavax/mail/internet/SharedInputStream;

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    move-object v0, v2

    .line 56
    check-cast v0, Ljavax/mail/internet/SharedInputStream;

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    const/4 v0, 0x0

    .line 60
    :goto_1
    new-instance v4, Ljavax/mail/internet/ContentType;

    .line 61
    .line 62
    iget-object v5, v1, Ljavax/mail/Multipart;->contentType:Ljava/lang/String;

    .line 63
    .line 64
    invoke-direct {v4, v5}, Ljavax/mail/internet/ContentType;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string v5, "boundary"

    .line 68
    .line 69
    invoke-virtual {v4, v5}, Ljavax/mail/internet/ContentType;->getParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    if-eqz v4, :cond_4

    .line 74
    .line 75
    new-instance v5, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    const-string v6, "--"

    .line 78
    .line 79
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    goto :goto_2

    .line 90
    :cond_4
    sget-boolean v4, Ljavax/mail/internet/MimeMultipart;->ignoreMissingBoundaryParameter:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 91
    .line 92
    if-eqz v4, :cond_2a

    .line 93
    .line 94
    const/4 v4, 0x0

    .line 95
    :goto_2
    :try_start_4
    new-instance v5, Lcom/sun/mail/util/LineInputStream;

    .line 96
    .line 97
    invoke-direct {v5, v2}, Lcom/sun/mail/util/LineInputStream;-><init>(Ljava/io/InputStream;)V

    .line 98
    .line 99
    .line 100
    const/4 v6, 0x0

    .line 101
    const/4 v7, 0x0

    .line 102
    :cond_5
    :goto_3
    invoke-virtual {v5}, Lcom/sun/mail/util/LineInputStream;->readLine()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    const/16 v9, 0x9

    .line 107
    .line 108
    const/16 v10, 0x20

    .line 109
    .line 110
    const/4 v11, 0x0

    .line 111
    const/4 v12, 0x1

    .line 112
    if-nez v8, :cond_6

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_6
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 116
    .line 117
    .line 118
    move-result v13

    .line 119
    sub-int/2addr v13, v12

    .line 120
    :goto_4
    if-gez v13, :cond_7

    .line 121
    .line 122
    goto :goto_5

    .line 123
    :cond_7
    invoke-virtual {v8, v13}, Ljava/lang/String;->charAt(I)C

    .line 124
    .line 125
    .line 126
    move-result v14

    .line 127
    if-eq v14, v10, :cond_29

    .line 128
    .line 129
    if-eq v14, v9, :cond_29

    .line 130
    .line 131
    :goto_5
    add-int/lit8 v13, v13, 0x1

    .line 132
    .line 133
    invoke-virtual {v8, v11, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    if-eqz v4, :cond_8

    .line 138
    .line 139
    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v13

    .line 143
    if-eqz v13, :cond_26

    .line 144
    .line 145
    goto :goto_6

    .line 146
    :catchall_1
    move-exception v0

    .line 147
    goto/16 :goto_1a

    .line 148
    .line 149
    :catch_1
    move-exception v0

    .line 150
    goto/16 :goto_19

    .line 151
    .line 152
    :cond_8
    const-string v13, "--"

    .line 153
    .line 154
    invoke-virtual {v8, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 155
    .line 156
    .line 157
    move-result v13

    .line 158
    if-eqz v13, :cond_26

    .line 159
    .line 160
    move-object v4, v8

    .line 161
    :goto_6
    if-eqz v8, :cond_25

    .line 162
    .line 163
    if-eqz v6, :cond_9

    .line 164
    .line 165
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    iput-object v6, v1, Ljavax/mail/internet/MimeMultipart;->preamble:Ljava/lang/String;

    .line 170
    .line 171
    :cond_9
    invoke-static {v4}, Lcom/sun/mail/util/ASCIIUtility;->getBytes(Ljava/lang/String;)[B

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    array-length v6, v4

    .line 176
    const-wide/16 v7, 0x0

    .line 177
    .line 178
    move-wide v13, v7

    .line 179
    const/4 v15, 0x0

    .line 180
    :goto_7
    if-eqz v15, :cond_a

    .line 181
    .line 182
    goto :goto_8

    .line 183
    :cond_a
    if-eqz v0, :cond_f

    .line 184
    .line 185
    invoke-interface {v0}, Ljavax/mail/internet/SharedInputStream;->getPosition()J

    .line 186
    .line 187
    .line 188
    move-result-wide v7

    .line 189
    :cond_b
    invoke-virtual {v5}, Lcom/sun/mail/util/LineInputStream;->readLine()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v16

    .line 193
    if-eqz v16, :cond_c

    .line 194
    .line 195
    invoke-virtual/range {v16 .. v16}, Ljava/lang/String;->length()I

    .line 196
    .line 197
    .line 198
    move-result v17

    .line 199
    if-gtz v17, :cond_b

    .line 200
    .line 201
    :cond_c
    if-nez v16, :cond_e

    .line 202
    .line 203
    sget-boolean v0, Ljavax/mail/internet/MimeMultipart;->ignoreMissingEndBoundary:Z

    .line 204
    .line 205
    if-eqz v0, :cond_d

    .line 206
    .line 207
    iput-boolean v11, v1, Ljavax/mail/internet/MimeMultipart;->complete:Z
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 208
    .line 209
    :goto_8
    :try_start_5
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 210
    .line 211
    .line 212
    :catch_2
    :try_start_6
    iput-boolean v12, v1, Ljavax/mail/internet/MimeMultipart;->parsed:Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 213
    .line 214
    monitor-exit p0

    .line 215
    return-void

    .line 216
    :cond_d
    :try_start_7
    new-instance v0, Ljavax/mail/MessagingException;

    .line 217
    .line 218
    const-string v3, "missing multipart end boundary"

    .line 219
    .line 220
    invoke-direct {v0, v3}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    throw v0

    .line 224
    :cond_e
    const/4 v3, 0x0

    .line 225
    goto :goto_9

    .line 226
    :cond_f
    invoke-virtual {v1, v2}, Ljavax/mail/internet/MimeMultipart;->createInternetHeaders(Ljava/io/InputStream;)Ljavax/mail/internet/InternetHeaders;

    .line 227
    .line 228
    .line 229
    move-result-object v16

    .line 230
    move-object/from16 v3, v16

    .line 231
    .line 232
    :goto_9
    invoke-virtual {v2}, Ljava/io/InputStream;->markSupported()Z

    .line 233
    .line 234
    .line 235
    move-result v17

    .line 236
    if-eqz v17, :cond_24

    .line 237
    .line 238
    if-nez v0, :cond_10

    .line 239
    .line 240
    new-instance v17, Ljava/io/ByteArrayOutputStream;

    .line 241
    .line 242
    invoke-direct/range {v17 .. v17}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 243
    .line 244
    .line 245
    move-object/from16 v11, v17

    .line 246
    .line 247
    goto :goto_a

    .line 248
    :cond_10
    invoke-interface {v0}, Ljavax/mail/internet/SharedInputStream;->getPosition()J

    .line 249
    .line 250
    .line 251
    move-result-wide v13

    .line 252
    const/4 v11, 0x0

    .line 253
    :goto_a
    const/16 v18, 0x1

    .line 254
    .line 255
    const/16 v19, -0x1

    .line 256
    .line 257
    const/16 v20, -0x1

    .line 258
    .line 259
    :goto_b
    if-eqz v18, :cond_1a

    .line 260
    .line 261
    add-int/lit16 v9, v6, 0x3ec

    .line 262
    .line 263
    invoke-virtual {v2, v9}, Ljava/io/InputStream;->mark(I)V

    .line 264
    .line 265
    .line 266
    const/4 v9, 0x0

    .line 267
    :goto_c
    if-lt v9, v6, :cond_11

    .line 268
    .line 269
    goto :goto_d

    .line 270
    :cond_11
    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    .line 271
    .line 272
    .line 273
    move-result v10

    .line 274
    aget-byte v12, v4, v9

    .line 275
    .line 276
    and-int/lit16 v12, v12, 0xff

    .line 277
    .line 278
    if-eq v10, v12, :cond_19

    .line 279
    .line 280
    :goto_d
    if-ne v9, v6, :cond_16

    .line 281
    .line 282
    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    .line 283
    .line 284
    .line 285
    move-result v9

    .line 286
    const/16 v10, 0x2d

    .line 287
    .line 288
    if-ne v9, v10, :cond_12

    .line 289
    .line 290
    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    .line 291
    .line 292
    .line 293
    move-result v12

    .line 294
    if-ne v12, v10, :cond_12

    .line 295
    .line 296
    const/4 v10, 0x1

    .line 297
    iput-boolean v10, v1, Ljavax/mail/internet/MimeMultipart;->complete:Z

    .line 298
    .line 299
    const/4 v10, 0x0

    .line 300
    :goto_e
    const/4 v15, 0x1

    .line 301
    goto/16 :goto_13

    .line 302
    .line 303
    :cond_12
    :goto_f
    const/16 v10, 0x20

    .line 304
    .line 305
    if-eq v9, v10, :cond_15

    .line 306
    .line 307
    const/16 v12, 0x9

    .line 308
    .line 309
    if-eq v9, v12, :cond_15

    .line 310
    .line 311
    const/16 v10, 0xa

    .line 312
    .line 313
    if-ne v9, v10, :cond_13

    .line 314
    .line 315
    goto :goto_10

    .line 316
    :cond_13
    const/16 v12, 0xd

    .line 317
    .line 318
    if-ne v9, v12, :cond_16

    .line 319
    .line 320
    const/4 v9, 0x1

    .line 321
    invoke-virtual {v2, v9}, Ljava/io/InputStream;->mark(I)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    .line 325
    .line 326
    .line 327
    move-result v9

    .line 328
    if-eq v9, v10, :cond_14

    .line 329
    .line 330
    invoke-virtual {v2}, Ljava/io/InputStream;->reset()V

    .line 331
    .line 332
    .line 333
    :cond_14
    :goto_10
    const/4 v10, 0x0

    .line 334
    goto :goto_13

    .line 335
    :cond_15
    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    .line 336
    .line 337
    .line 338
    move-result v9

    .line 339
    goto :goto_f

    .line 340
    :cond_16
    invoke-virtual {v2}, Ljava/io/InputStream;->reset()V

    .line 341
    .line 342
    .line 343
    move/from16 v10, v19

    .line 344
    .line 345
    const/4 v12, -0x1

    .line 346
    if-eqz v11, :cond_18

    .line 347
    .line 348
    if-eq v10, v12, :cond_18

    .line 349
    .line 350
    invoke-virtual {v11, v10}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 351
    .line 352
    .line 353
    move/from16 v9, v20

    .line 354
    .line 355
    if-eq v9, v12, :cond_17

    .line 356
    .line 357
    invoke-virtual {v11, v9}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 358
    .line 359
    .line 360
    :cond_17
    const/16 v19, -0x1

    .line 361
    .line 362
    const/16 v20, -0x1

    .line 363
    .line 364
    goto :goto_12

    .line 365
    :cond_18
    move/from16 v19, v20

    .line 366
    .line 367
    goto :goto_11

    .line 368
    :cond_19
    move/from16 v10, v19

    .line 369
    .line 370
    move/from16 v19, v20

    .line 371
    .line 372
    const/4 v12, -0x1

    .line 373
    add-int/lit8 v9, v9, 0x1

    .line 374
    .line 375
    const/4 v12, 0x1

    .line 376
    move/from16 v19, v10

    .line 377
    .line 378
    const/16 v10, 0x20

    .line 379
    .line 380
    goto :goto_c

    .line 381
    :cond_1a
    move/from16 v10, v19

    .line 382
    .line 383
    move/from16 v19, v20

    .line 384
    .line 385
    const/4 v12, -0x1

    .line 386
    :goto_11
    move/from16 v20, v19

    .line 387
    .line 388
    move/from16 v19, v10

    .line 389
    .line 390
    :goto_12
    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    .line 391
    .line 392
    .line 393
    move-result v9

    .line 394
    if-gez v9, :cond_1d

    .line 395
    .line 396
    sget-boolean v9, Ljavax/mail/internet/MimeMultipart;->ignoreMissingEndBoundary:Z

    .line 397
    .line 398
    if-eqz v9, :cond_1c

    .line 399
    .line 400
    const/4 v10, 0x0

    .line 401
    iput-boolean v10, v1, Ljavax/mail/internet/MimeMultipart;->complete:Z

    .line 402
    .line 403
    goto :goto_e

    .line 404
    :goto_13
    if-eqz v0, :cond_1b

    .line 405
    .line 406
    invoke-interface {v0, v7, v8, v13, v14}, Ljavax/mail/internet/SharedInputStream;->newStream(JJ)Ljava/io/InputStream;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    invoke-virtual {v1, v3}, Ljavax/mail/internet/MimeMultipart;->createMimeBodyPart(Ljava/io/InputStream;)Ljavax/mail/internet/MimeBodyPart;

    .line 411
    .line 412
    .line 413
    move-result-object v3

    .line 414
    goto :goto_14

    .line 415
    :cond_1b
    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 416
    .line 417
    .line 418
    move-result-object v9

    .line 419
    invoke-virtual {v1, v3, v9}, Ljavax/mail/internet/MimeMultipart;->createMimeBodyPart(Ljavax/mail/internet/InternetHeaders;[B)Ljavax/mail/internet/MimeBodyPart;

    .line 420
    .line 421
    .line 422
    move-result-object v3

    .line 423
    :goto_14
    invoke-super {v1, v3}, Ljavax/mail/Multipart;->addBodyPart(Ljavax/mail/BodyPart;)V

    .line 424
    .line 425
    .line 426
    const/16 v9, 0x9

    .line 427
    .line 428
    const/16 v10, 0x20

    .line 429
    .line 430
    const/4 v11, 0x0

    .line 431
    const/4 v12, 0x1

    .line 432
    goto/16 :goto_7

    .line 433
    .line 434
    :cond_1c
    new-instance v0, Ljavax/mail/MessagingException;

    .line 435
    .line 436
    const-string v3, "missing multipart end boundary"

    .line 437
    .line 438
    invoke-direct {v0, v3}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    throw v0

    .line 442
    :cond_1d
    const/16 v10, 0xd

    .line 443
    .line 444
    if-eq v9, v10, :cond_20

    .line 445
    .line 446
    const/16 v10, 0xa

    .line 447
    .line 448
    if-ne v9, v10, :cond_1e

    .line 449
    .line 450
    goto :goto_15

    .line 451
    :cond_1e
    if-eqz v11, :cond_1f

    .line 452
    .line 453
    invoke-virtual {v11, v9}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 454
    .line 455
    .line 456
    :cond_1f
    const/16 v10, 0x20

    .line 457
    .line 458
    const/4 v12, 0x1

    .line 459
    const/16 v18, 0x0

    .line 460
    .line 461
    goto/16 :goto_b

    .line 462
    .line 463
    :cond_20
    :goto_15
    if-eqz v0, :cond_21

    .line 464
    .line 465
    invoke-interface {v0}, Ljavax/mail/internet/SharedInputStream;->getPosition()J

    .line 466
    .line 467
    .line 468
    move-result-wide v13

    .line 469
    const-wide/16 v21, 0x1

    .line 470
    .line 471
    sub-long v13, v13, v21

    .line 472
    .line 473
    :cond_21
    const/16 v10, 0xd

    .line 474
    .line 475
    if-ne v9, v10, :cond_23

    .line 476
    .line 477
    const/4 v10, 0x1

    .line 478
    invoke-virtual {v2, v10}, Ljava/io/InputStream;->mark(I)V

    .line 479
    .line 480
    .line 481
    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    .line 482
    .line 483
    .line 484
    move-result v10

    .line 485
    const/16 v12, 0xa

    .line 486
    .line 487
    if-ne v10, v12, :cond_22

    .line 488
    .line 489
    move/from16 v19, v9

    .line 490
    .line 491
    move/from16 v20, v10

    .line 492
    .line 493
    :goto_16
    const/16 v10, 0x20

    .line 494
    .line 495
    const/4 v12, 0x1

    .line 496
    const/16 v18, 0x1

    .line 497
    .line 498
    goto/16 :goto_b

    .line 499
    .line 500
    :cond_22
    invoke-virtual {v2}, Ljava/io/InputStream;->reset()V

    .line 501
    .line 502
    .line 503
    :cond_23
    move/from16 v19, v9

    .line 504
    .line 505
    goto :goto_16

    .line 506
    :cond_24
    new-instance v0, Ljavax/mail/MessagingException;

    .line 507
    .line 508
    const-string v3, "Stream doesn\'t support mark"

    .line 509
    .line 510
    invoke-direct {v0, v3}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    throw v0

    .line 514
    :cond_25
    new-instance v0, Ljavax/mail/MessagingException;

    .line 515
    .line 516
    const-string v3, "Missing start boundary"

    .line 517
    .line 518
    invoke-direct {v0, v3}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 519
    .line 520
    .line 521
    throw v0

    .line 522
    :cond_26
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 523
    .line 524
    .line 525
    move-result v3
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 526
    if-lez v3, :cond_5

    .line 527
    .line 528
    if-nez v7, :cond_27

    .line 529
    .line 530
    :try_start_8
    const-string v3, "line.separator"

    .line 531
    .line 532
    const-string v7, "\n"

    .line 533
    .line 534
    invoke-static {v3, v7}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v3
    :try_end_8
    .catch Ljava/lang/SecurityException; {:try_start_8 .. :try_end_8} :catch_3
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 538
    :goto_17
    move-object v7, v3

    .line 539
    goto :goto_18

    .line 540
    :catch_3
    :try_start_9
    const-string v3, "\n"

    .line 541
    .line 542
    goto :goto_17

    .line 543
    :cond_27
    :goto_18
    if-nez v6, :cond_28

    .line 544
    .line 545
    new-instance v3, Ljava/lang/StringBuffer;

    .line 546
    .line 547
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 548
    .line 549
    .line 550
    move-result v6

    .line 551
    add-int/lit8 v6, v6, 0x2

    .line 552
    .line 553
    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 554
    .line 555
    .line 556
    move-object v6, v3

    .line 557
    :cond_28
    invoke-virtual {v6, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 558
    .line 559
    .line 560
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_1
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 561
    .line 562
    .line 563
    goto/16 :goto_3

    .line 564
    .line 565
    :cond_29
    add-int/lit8 v13, v13, -0x1

    .line 566
    .line 567
    const/16 v9, 0x9

    .line 568
    .line 569
    const/16 v10, 0x20

    .line 570
    .line 571
    const/4 v11, 0x0

    .line 572
    const/4 v12, 0x1

    .line 573
    goto/16 :goto_4

    .line 574
    .line 575
    :goto_19
    :try_start_a
    new-instance v3, Ljavax/mail/MessagingException;

    .line 576
    .line 577
    const-string v4, "IO Error"

    .line 578
    .line 579
    invoke-direct {v3, v4, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 580
    .line 581
    .line 582
    throw v3
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 583
    :goto_1a
    :try_start_b
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_4
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 584
    .line 585
    .line 586
    :catch_4
    :try_start_c
    throw v0

    .line 587
    :cond_2a
    new-instance v0, Ljavax/mail/MessagingException;

    .line 588
    .line 589
    const-string v2, "Missing boundary parameter"

    .line 590
    .line 591
    invoke-direct {v0, v2}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 592
    .line 593
    .line 594
    throw v0

    .line 595
    :goto_1b
    new-instance v2, Ljavax/mail/MessagingException;

    .line 596
    .line 597
    const-string v3, "No inputstream from datasource"

    .line 598
    .line 599
    invoke-direct {v2, v3, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 600
    .line 601
    .line 602
    throw v2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 603
    :goto_1c
    monitor-exit p0

    .line 604
    throw v0
.end method

.method public removeBodyPart(I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 3
    invoke-virtual {p0}, Ljavax/mail/internet/MimeMultipart;->parse()V

    .line 4
    invoke-super {p0, p1}, Ljavax/mail/Multipart;->removeBodyPart(I)V

    return-void
.end method

.method public removeBodyPart(Ljavax/mail/BodyPart;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljavax/mail/internet/MimeMultipart;->parse()V

    .line 2
    invoke-super {p0, p1}, Ljavax/mail/Multipart;->removeBodyPart(Ljavax/mail/BodyPart;)Z

    move-result p1

    return p1
.end method

.method public declared-synchronized setPreamble(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Ljavax/mail/internet/MimeMultipart;->preamble:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p0

    .line 8
    throw p1
.end method

.method public declared-synchronized setSubType(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljavax/mail/internet/ContentType;

    .line 3
    .line 4
    iget-object v1, p0, Ljavax/mail/Multipart;->contentType:Ljava/lang/String;

    .line 5
    .line 6
    invoke-direct {v0, v1}, Ljavax/mail/internet/ContentType;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljavax/mail/internet/ContentType;->setSubType(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljavax/mail/internet/ContentType;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Ljavax/mail/Multipart;->contentType:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    monitor-exit p0

    .line 22
    throw p1
.end method

.method public updateHeaders()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Ljavax/mail/Multipart;->parts:Ljava/util/Vector;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v1, p0, Ljavax/mail/Multipart;->parts:Ljava/util/Vector;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljavax/mail/internet/MimeBodyPart;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljavax/mail/internet/MimeBodyPart;->updateHeaders()V

    .line 20
    .line 21
    .line 22
    add-int/lit8 v0, v0, 0x1

    .line 23
    .line 24
    goto :goto_0
.end method

.method public declared-synchronized writeTo(Ljava/io/OutputStream;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Ljavax/mail/internet/MimeMultipart;->parse()V

    .line 3
    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v1, "--"

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ljavax/mail/internet/ContentType;

    .line 13
    .line 14
    iget-object v2, p0, Ljavax/mail/Multipart;->contentType:Ljava/lang/String;

    .line 15
    .line 16
    invoke-direct {v1, v2}, Ljavax/mail/internet/ContentType;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v2, "boundary"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljavax/mail/internet/ContentType;->getParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lcom/sun/mail/util/LineOutputStream;

    .line 33
    .line 34
    invoke-direct {v1, p1}, Lcom/sun/mail/util/LineOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 35
    .line 36
    .line 37
    iget-object v2, p0, Ljavax/mail/internet/MimeMultipart;->preamble:Ljava/lang/String;

    .line 38
    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    invoke-static {v2}, Lcom/sun/mail/util/ASCIIUtility;->getBytes(Ljava/lang/String;)[B

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v1, v2}, Ljava/io/OutputStream;->write([B)V

    .line 46
    .line 47
    .line 48
    array-length v3, v2

    .line 49
    if-lez v3, :cond_0

    .line 50
    .line 51
    array-length v3, v2

    .line 52
    add-int/lit8 v3, v3, -0x1

    .line 53
    .line 54
    aget-byte v3, v2, v3

    .line 55
    .line 56
    const/16 v4, 0xd

    .line 57
    .line 58
    if-eq v3, v4, :cond_0

    .line 59
    .line 60
    array-length v3, v2

    .line 61
    add-int/lit8 v3, v3, -0x1

    .line 62
    .line 63
    aget-byte v2, v2, v3

    .line 64
    .line 65
    const/16 v3, 0xa

    .line 66
    .line 67
    if-eq v2, v3, :cond_0

    .line 68
    .line 69
    invoke-virtual {v1}, Lcom/sun/mail/util/LineOutputStream;->writeln()V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catchall_0
    move-exception p1

    .line 74
    goto :goto_2

    .line 75
    :cond_0
    :goto_0
    const/4 v2, 0x0

    .line 76
    :goto_1
    iget-object v3, p0, Ljavax/mail/Multipart;->parts:Ljava/util/Vector;

    .line 77
    .line 78
    invoke-virtual {v3}, Ljava/util/Vector;->size()I

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    if-lt v2, v3, :cond_1

    .line 83
    .line 84
    new-instance p1, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    const-string v0, "--"

    .line 94
    .line 95
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {v1, p1}, Lcom/sun/mail/util/LineOutputStream;->writeln(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    .line 104
    .line 105
    monitor-exit p0

    .line 106
    return-void

    .line 107
    :cond_1
    :try_start_1
    invoke-virtual {v1, v0}, Lcom/sun/mail/util/LineOutputStream;->writeln(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    iget-object v3, p0, Ljavax/mail/Multipart;->parts:Ljava/util/Vector;

    .line 111
    .line 112
    invoke-virtual {v3, v2}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    check-cast v3, Ljavax/mail/internet/MimeBodyPart;

    .line 117
    .line 118
    invoke-virtual {v3, p1}, Ljavax/mail/internet/MimeBodyPart;->writeTo(Ljava/io/OutputStream;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1}, Lcom/sun/mail/util/LineOutputStream;->writeln()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 122
    .line 123
    .line 124
    add-int/lit8 v2, v2, 0x1

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :goto_2
    monitor-exit p0

    .line 128
    throw p1
.end method
