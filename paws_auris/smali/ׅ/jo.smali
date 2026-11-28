.class public final Lׅ/jo;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/dl1;
.implements Lׅ/h20;


# instance fields
.field public final A:I

.field public final B:Lׅ/pb1;

.field public C:Lׅ/ob1;

.field public final H:Lokhttp3/Request;

.field public final K:Ljava/util/List;

.field public O:Lokhttp3/Handshake;

.field public final P:Z

.field public final X:I

.field public o:Lׅ/ft0;

.field public p:Ljava/net/Socket;

.field public final x:Z

.field public final y:Lׅ/nb1;

.field public final А:I

.field public final В:Lׅ/e02;

.field public final К:Lokhttp3/Route;

.field public final Н:I

.field public О:Ljava/net/Socket;

.field public final Р:I

.field public final Х:I

.field public о:Lokhttp3/Protocol;

.field public volatile р:Z

.field public final у:Lׅ/sb1;

.field public final х:I


# direct methods
.method public constructor <init>(Lׅ/e02;Lׅ/pb1;IIIIIZLׅ/nb1;Lׅ/sb1;Lokhttp3/Route;Ljava/util/List;ILokhttp3/Request;IZ)V
    .locals 1

    .line 1
    const-string v0, "taskRunner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "connectionPool"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "route"

    .line 12
    .line 13
    invoke-static {p11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lׅ/jo;->В:Lׅ/e02;

    .line 20
    .line 21
    iput-object p2, p0, Lׅ/jo;->B:Lׅ/pb1;

    .line 22
    .line 23
    iput p3, p0, Lׅ/jo;->А:I

    .line 24
    .line 25
    iput p4, p0, Lׅ/jo;->A:I

    .line 26
    .line 27
    iput p5, p0, Lׅ/jo;->х:I

    .line 28
    .line 29
    iput p6, p0, Lׅ/jo;->Х:I

    .line 30
    .line 31
    iput p7, p0, Lׅ/jo;->X:I

    .line 32
    .line 33
    iput-boolean p8, p0, Lׅ/jo;->x:Z

    .line 34
    .line 35
    iput-object p9, p0, Lׅ/jo;->y:Lׅ/nb1;

    .line 36
    .line 37
    iput-object p10, p0, Lׅ/jo;->у:Lׅ/sb1;

    .line 38
    .line 39
    iput-object p11, p0, Lׅ/jo;->К:Lokhttp3/Route;

    .line 40
    .line 41
    iput-object p12, p0, Lׅ/jo;->K:Ljava/util/List;

    .line 42
    .line 43
    iput p13, p0, Lׅ/jo;->Н:I

    .line 44
    .line 45
    iput-object p14, p0, Lׅ/jo;->H:Lokhttp3/Request;

    .line 46
    .line 47
    move/from16 p1, p15

    .line 48
    .line 49
    iput p1, p0, Lׅ/jo;->Р:I

    .line 50
    .line 51
    move/from16 p1, p16

    .line 52
    .line 53
    iput-boolean p1, p0, Lׅ/jo;->P:Z

    .line 54
    .line 55
    return-void
.end method

.method public static K(Lׅ/jo;ILokhttp3/Request;IZI)Lׅ/jo;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    and-int/lit8 v1, p5, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, v0, Lׅ/jo;->Н:I

    .line 8
    .line 9
    move v15, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move/from16 v15, p1

    .line 12
    .line 13
    :goto_0
    and-int/lit8 v1, p5, 0x2

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iget-object v1, v0, Lׅ/jo;->H:Lokhttp3/Request;

    .line 18
    .line 19
    move-object/from16 v16, v1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move-object/from16 v16, p2

    .line 23
    .line 24
    :goto_1
    and-int/lit8 v1, p5, 0x4

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    iget v1, v0, Lׅ/jo;->Р:I

    .line 29
    .line 30
    move/from16 v17, v1

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move/from16 v17, p3

    .line 34
    .line 35
    :goto_2
    and-int/lit8 v1, p5, 0x8

    .line 36
    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    iget-boolean v1, v0, Lׅ/jo;->P:Z

    .line 40
    .line 41
    move/from16 v18, v1

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_3
    move/from16 v18, p4

    .line 45
    .line 46
    :goto_3
    new-instance v2, Lׅ/jo;

    .line 47
    .line 48
    iget-object v3, v0, Lׅ/jo;->В:Lׅ/e02;

    .line 49
    .line 50
    iget-object v4, v0, Lׅ/jo;->B:Lׅ/pb1;

    .line 51
    .line 52
    iget v5, v0, Lׅ/jo;->А:I

    .line 53
    .line 54
    iget v6, v0, Lׅ/jo;->A:I

    .line 55
    .line 56
    iget v7, v0, Lׅ/jo;->х:I

    .line 57
    .line 58
    iget v8, v0, Lׅ/jo;->Х:I

    .line 59
    .line 60
    iget v9, v0, Lׅ/jo;->X:I

    .line 61
    .line 62
    iget-boolean v10, v0, Lׅ/jo;->x:Z

    .line 63
    .line 64
    iget-object v11, v0, Lׅ/jo;->y:Lׅ/nb1;

    .line 65
    .line 66
    iget-object v12, v0, Lׅ/jo;->у:Lׅ/sb1;

    .line 67
    .line 68
    iget-object v13, v0, Lׅ/jo;->К:Lokhttp3/Route;

    .line 69
    .line 70
    iget-object v14, v0, Lׅ/jo;->K:Ljava/util/List;

    .line 71
    .line 72
    invoke-direct/range {v2 .. v18}, Lׅ/jo;-><init>(Lׅ/e02;Lׅ/pb1;IIIIIZLׅ/nb1;Lׅ/sb1;Lokhttp3/Route;Ljava/util/List;ILokhttp3/Request;IZ)V

    .line 73
    .line 74
    .line 75
    return-object v2
.end method


# virtual methods
.method public final A()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/jo;->о:Lokhttp3/Protocol;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final B()Lׅ/cl1;
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lׅ/jo;->B:Lׅ/pb1;

    .line 4
    .line 5
    iget-object v4, v1, Lׅ/jo;->y:Lׅ/nb1;

    .line 6
    .line 7
    iget-object v0, v4, Lׅ/nb1;->y:Lokhttp3/EventListener;

    .line 8
    .line 9
    iget-object v9, v4, Lׅ/nb1;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    .line 11
    iget-object v14, v1, Lׅ/jo;->p:Ljava/net/Socket;

    .line 12
    .line 13
    if-eqz v14, :cond_13

    .line 14
    .line 15
    invoke-virtual {v1}, Lׅ/jo;->A()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_12

    .line 20
    .line 21
    iget-object v3, v1, Lׅ/jo;->К:Lokhttp3/Route;

    .line 22
    .line 23
    invoke-virtual {v3}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-virtual {v5}, Lokhttp3/Address;->connectionSpecs()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-virtual {v9, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    const/4 v7, 0x0

    .line 35
    :try_start_0
    iget-object v8, v1, Lׅ/jo;->H:Lokhttp3/Request;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_8
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    if-eqz v8, :cond_2

    .line 38
    .line 39
    :try_start_1
    invoke-virtual {v1}, Lׅ/jo;->К()Lׅ/cl1;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    iget-object v10, v8, Lׅ/cl1;->B:Lׅ/dl1;

    .line 44
    .line 45
    if-nez v10, :cond_0

    .line 46
    .line 47
    iget-object v10, v8, Lׅ/cl1;->А:Ljava/lang/Throwable;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    .line 49
    if-eqz v10, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    const/4 v6, 0x0

    .line 54
    goto/16 :goto_c

    .line 55
    .line 56
    :catch_0
    move-exception v0

    .line 57
    move-object v8, v0

    .line 58
    move-object/from16 v23, v3

    .line 59
    .line 60
    move-object v0, v7

    .line 61
    move-object/from16 v22, v0

    .line 62
    .line 63
    :goto_0
    const/16 v21, 0x0

    .line 64
    .line 65
    goto/16 :goto_8

    .line 66
    .line 67
    :cond_0
    :goto_1
    invoke-virtual {v9, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    iget-object v0, v1, Lׅ/jo;->О:Ljava/net/Socket;

    .line 71
    .line 72
    if-eqz v0, :cond_1

    .line 73
    .line 74
    invoke-static {v0}, Lׅ/hc2;->A(Ljava/net/Socket;)V

    .line 75
    .line 76
    .line 77
    :cond_1
    invoke-static {v14}, Lׅ/hc2;->A(Ljava/net/Socket;)V

    .line 78
    .line 79
    .line 80
    return-object v8

    .line 81
    :cond_2
    :try_start_2
    invoke-virtual {v3}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 82
    .line 83
    .line 84
    move-result-object v8

    .line 85
    invoke-virtual {v8}, Lokhttp3/Address;->sslSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 86
    .line 87
    .line 88
    move-result-object v8
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_8
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 89
    const/4 v10, 0x1

    .line 90
    const-string v11, "socket"

    .line 91
    .line 92
    if-eqz v8, :cond_6

    .line 93
    .line 94
    :try_start_3
    iget-object v8, v1, Lׅ/jo;->o:Lׅ/ft0;

    .line 95
    .line 96
    if-eqz v8, :cond_5

    .line 97
    .line 98
    iget-object v8, v8, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v8, Lokio/BufferedSource;

    .line 101
    .line 102
    invoke-interface {v8}, Lokio/BufferedSource;->getBuffer()Lokio/Buffer;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    invoke-virtual {v8}, Lokio/Buffer;->exhausted()Z

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    if-eqz v8, :cond_4

    .line 111
    .line 112
    iget-object v8, v1, Lׅ/jo;->o:Lׅ/ft0;

    .line 113
    .line 114
    if-eqz v8, :cond_3

    .line 115
    .line 116
    iget-object v8, v8, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v8, Lokio/BufferedSink;

    .line 119
    .line 120
    invoke-interface {v8}, Lokio/BufferedSink;->getBuffer()Lokio/Buffer;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    invoke-virtual {v8}, Lokio/Buffer;->exhausted()Z

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    if-eqz v8, :cond_4

    .line 129
    .line 130
    invoke-virtual {v0, v4}, Lokhttp3/EventListener;->secureConnectStart(Lokhttp3/Call;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v3}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    invoke-virtual {v8}, Lokhttp3/Address;->sslSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    invoke-virtual {v3}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 142
    .line 143
    .line 144
    move-result-object v12

    .line 145
    invoke-virtual {v12}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 146
    .line 147
    .line 148
    move-result-object v12

    .line 149
    invoke-virtual {v12}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v12

    .line 153
    invoke-virtual {v3}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 154
    .line 155
    .line 156
    move-result-object v13

    .line 157
    invoke-virtual {v13}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 158
    .line 159
    .line 160
    move-result-object v13

    .line 161
    invoke-virtual {v13}, Lokhttp3/HttpUrl;->port()I

    .line 162
    .line 163
    .line 164
    move-result v13

    .line 165
    invoke-virtual {v8, v14, v12, v13, v10}, Ljavax/net/ssl/SSLSocketFactory;->createSocket(Ljava/net/Socket;Ljava/lang/String;IZ)Ljava/net/Socket;

    .line 166
    .line 167
    .line 168
    move-result-object v8

    .line 169
    const-string v12, "null cannot be cast to non-null type javax.net.ssl.SSLSocket"

    .line 170
    .line 171
    invoke-static {v8, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    check-cast v8, Ljavax/net/ssl/SSLSocket;

    .line 175
    .line 176
    invoke-virtual {v1, v5, v8}, Lׅ/jo;->H(Ljava/util/List;Ljavax/net/ssl/SSLSocket;)Lׅ/jo;

    .line 177
    .line 178
    .line 179
    move-result-object v12

    .line 180
    iget v13, v12, Lׅ/jo;->Р:I

    .line 181
    .line 182
    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v13

    .line 186
    check-cast v13, Lokhttp3/ConnectionSpec;

    .line 187
    .line 188
    invoke-virtual {v12, v5, v8}, Lׅ/jo;->Н(Ljava/util/List;Ljavax/net/ssl/SSLSocket;)Lׅ/jo;

    .line 189
    .line 190
    .line 191
    move-result-object v5
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 192
    :try_start_4
    iget-boolean v12, v12, Lׅ/jo;->P:Z

    .line 193
    .line 194
    invoke-virtual {v13, v8, v12}, Lokhttp3/ConnectionSpec;->apply$okhttp(Ljavax/net/ssl/SSLSocket;Z)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1, v8, v13}, Lׅ/jo;->у(Ljavax/net/ssl/SSLSocket;Lokhttp3/ConnectionSpec;)V

    .line 198
    .line 199
    .line 200
    iget-object v8, v1, Lׅ/jo;->O:Lokhttp3/Handshake;

    .line 201
    .line 202
    invoke-virtual {v0, v4, v8}, Lokhttp3/EventListener;->secureConnectEnd(Lokhttp3/Call;Lokhttp3/Handshake;)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 203
    .line 204
    .line 205
    :goto_2
    const/4 v8, 0x1

    .line 206
    goto :goto_4

    .line 207
    :catch_1
    move-exception v0

    .line 208
    move-object v8, v0

    .line 209
    move-object/from16 v23, v3

    .line 210
    .line 211
    move-object v0, v5

    .line 212
    move-object/from16 v22, v7

    .line 213
    .line 214
    goto/16 :goto_0

    .line 215
    .line 216
    :cond_3
    :try_start_5
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    throw v7

    .line 220
    :cond_4
    new-instance v0, Ljava/io/IOException;

    .line 221
    .line 222
    const-string v5, "TLS tunnel buffered too many bytes!"

    .line 223
    .line 224
    invoke-direct {v0, v5}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    throw v0

    .line 228
    :cond_5
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    throw v7
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 232
    :cond_6
    :try_start_6
    iput-object v14, v1, Lׅ/jo;->О:Ljava/net/Socket;

    .line 233
    .line 234
    invoke-virtual {v3}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    invoke-virtual {v5}, Lokhttp3/Address;->protocols()Ljava/util/List;

    .line 239
    .line 240
    .line 241
    move-result-object v5

    .line 242
    sget-object v8, Lokhttp3/Protocol;->H2_PRIOR_KNOWLEDGE:Lokhttp3/Protocol;

    .line 243
    .line 244
    invoke-interface {v5, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v5

    .line 248
    if-eqz v5, :cond_7

    .line 249
    .line 250
    goto :goto_3

    .line 251
    :cond_7
    sget-object v8, Lokhttp3/Protocol;->HTTP_1_1:Lokhttp3/Protocol;

    .line 252
    .line 253
    :goto_3
    iput-object v8, v1, Lׅ/jo;->о:Lokhttp3/Protocol;
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_8
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 254
    .line 255
    move-object v5, v7

    .line 256
    goto :goto_2

    .line 257
    :goto_4
    :try_start_7
    new-instance v10, Lׅ/ob1;

    .line 258
    .line 259
    move-object v12, v11

    .line 260
    iget-object v11, v1, Lׅ/jo;->В:Lׅ/e02;

    .line 261
    .line 262
    move-object v13, v12

    .line 263
    iget-object v12, v1, Lׅ/jo;->B:Lׅ/pb1;

    .line 264
    .line 265
    move-object v15, v13

    .line 266
    iget-object v13, v1, Lׅ/jo;->К:Lokhttp3/Route;

    .line 267
    .line 268
    move-object/from16 v16, v15

    .line 269
    .line 270
    iget-object v15, v1, Lׅ/jo;->О:Ljava/net/Socket;

    .line 271
    .line 272
    invoke-static {v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    iget-object v6, v1, Lׅ/jo;->O:Lokhttp3/Handshake;

    .line 276
    .line 277
    iget-object v8, v1, Lׅ/jo;->о:Lokhttp3/Protocol;

    .line 278
    .line 279
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 280
    .line 281
    .line 282
    :try_start_8
    iget-object v7, v1, Lׅ/jo;->o:Lׅ/ft0;
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_6
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 283
    .line 284
    if-eqz v7, :cond_8

    .line 285
    .line 286
    move-object/from16 v23, v3

    .line 287
    .line 288
    :try_start_9
    iget v3, v1, Lׅ/jo;->X:I

    .line 289
    .line 290
    move/from16 v19, v3

    .line 291
    .line 292
    iget-object v3, v2, Lׅ/pb1;->B:Lׅ/oo;

    .line 293
    .line 294
    move-object/from16 v20, v3

    .line 295
    .line 296
    move-object/from16 v16, v6

    .line 297
    .line 298
    move-object/from16 v18, v7

    .line 299
    .line 300
    move-object/from16 v17, v8

    .line 301
    .line 302
    const/4 v8, 0x1

    .line 303
    invoke-direct/range {v10 .. v20}, Lׅ/ob1;-><init>(Lׅ/e02;Lׅ/pb1;Lokhttp3/Route;Ljava/net/Socket;Ljava/net/Socket;Lokhttp3/Handshake;Lokhttp3/Protocol;Lׅ/ft0;ILׅ/oo;)V

    .line 304
    .line 305
    .line 306
    iput-object v10, v1, Lׅ/jo;->C:Lׅ/ob1;

    .line 307
    .line 308
    invoke-virtual {v10}, Lׅ/ob1;->у()V

    .line 309
    .line 310
    .line 311
    invoke-virtual/range {v23 .. v23}, Lokhttp3/Route;->socketAddress()Ljava/net/InetSocketAddress;

    .line 312
    .line 313
    .line 314
    move-result-object v3

    .line 315
    invoke-virtual/range {v23 .. v23}, Lokhttp3/Route;->proxy()Ljava/net/Proxy;

    .line 316
    .line 317
    .line 318
    move-result-object v6

    .line 319
    iget-object v7, v1, Lׅ/jo;->о:Lokhttp3/Protocol;

    .line 320
    .line 321
    invoke-virtual {v0, v4, v3, v6, v7}, Lokhttp3/EventListener;->connectEnd(Lokhttp3/Call;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Lokhttp3/Protocol;)V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_3
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 322
    .line 323
    .line 324
    :try_start_a
    new-instance v0, Lׅ/cl1;

    .line 325
    .line 326
    const/4 v3, 0x6

    .line 327
    const/4 v6, 0x0

    .line 328
    invoke-direct {v0, v1, v6, v6, v3}, Lׅ/cl1;-><init>(Lׅ/dl1;Lׅ/jo;Ljava/lang/Throwable;I)V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_2
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 329
    .line 330
    .line 331
    invoke-virtual {v9, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    return-object v0

    .line 335
    :catchall_1
    move-exception v0

    .line 336
    const/4 v6, 0x1

    .line 337
    goto/16 :goto_c

    .line 338
    .line 339
    :catch_2
    move-exception v0

    .line 340
    move-object v8, v0

    .line 341
    move-object v0, v5

    .line 342
    const/16 v21, 0x1

    .line 343
    .line 344
    :goto_5
    const/16 v22, 0x0

    .line 345
    .line 346
    goto :goto_8

    .line 347
    :catch_3
    move-exception v0

    .line 348
    move-object v8, v0

    .line 349
    move-object v0, v5

    .line 350
    const/16 v21, 0x0

    .line 351
    .line 352
    goto :goto_5

    .line 353
    :cond_8
    move-object/from16 v23, v3

    .line 354
    .line 355
    :try_start_b
    invoke-static/range {v16 .. v16}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_5
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 356
    .line 357
    .line 358
    const/16 v22, 0x0

    .line 359
    .line 360
    :try_start_c
    throw v22
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_4
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 361
    :catch_4
    move-exception v0

    .line 362
    goto :goto_6

    .line 363
    :catch_5
    move-exception v0

    .line 364
    goto :goto_7

    .line 365
    :goto_6
    move-object v8, v0

    .line 366
    move-object v0, v5

    .line 367
    goto/16 :goto_0

    .line 368
    .line 369
    :catch_6
    move-exception v0

    .line 370
    move-object/from16 v23, v3

    .line 371
    .line 372
    :goto_7
    const/16 v22, 0x0

    .line 373
    .line 374
    goto :goto_6

    .line 375
    :catch_7
    move-exception v0

    .line 376
    move-object/from16 v23, v3

    .line 377
    .line 378
    move-object/from16 v22, v7

    .line 379
    .line 380
    goto :goto_6

    .line 381
    :catch_8
    move-exception v0

    .line 382
    move-object/from16 v23, v3

    .line 383
    .line 384
    move-object/from16 v22, v7

    .line 385
    .line 386
    move-object v8, v0

    .line 387
    move-object/from16 v0, v22

    .line 388
    .line 389
    goto/16 :goto_0

    .line 390
    .line 391
    :goto_8
    :try_start_d
    iget-object v3, v4, Lׅ/nb1;->y:Lokhttp3/EventListener;

    .line 392
    .line 393
    invoke-virtual/range {v23 .. v23}, Lokhttp3/Route;->socketAddress()Ljava/net/InetSocketAddress;

    .line 394
    .line 395
    .line 396
    move-result-object v5

    .line 397
    invoke-virtual/range {v23 .. v23}, Lokhttp3/Route;->proxy()Ljava/net/Proxy;

    .line 398
    .line 399
    .line 400
    move-result-object v6

    .line 401
    const/4 v7, 0x0

    .line 402
    invoke-virtual/range {v3 .. v8}, Lokhttp3/EventListener;->connectFailed(Lokhttp3/Call;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Lokhttp3/Protocol;Ljava/io/IOException;)V

    .line 403
    .line 404
    .line 405
    iget-object v2, v2, Lׅ/pb1;->B:Lׅ/oo;

    .line 406
    .line 407
    iget-boolean v2, v1, Lׅ/jo;->x:Z

    .line 408
    .line 409
    if-eqz v2, :cond_d

    .line 410
    .line 411
    instance-of v2, v8, Ljava/net/ProtocolException;

    .line 412
    .line 413
    if-eqz v2, :cond_9

    .line 414
    .line 415
    goto :goto_a

    .line 416
    :cond_9
    instance-of v2, v8, Ljava/io/InterruptedIOException;

    .line 417
    .line 418
    if-eqz v2, :cond_a

    .line 419
    .line 420
    goto :goto_a

    .line 421
    :cond_a
    instance-of v2, v8, Ljavax/net/ssl/SSLHandshakeException;

    .line 422
    .line 423
    if-eqz v2, :cond_b

    .line 424
    .line 425
    invoke-virtual {v8}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 426
    .line 427
    .line 428
    move-result-object v2

    .line 429
    instance-of v2, v2, Ljava/security/cert/CertificateException;

    .line 430
    .line 431
    if-eqz v2, :cond_b

    .line 432
    .line 433
    goto :goto_a

    .line 434
    :cond_b
    instance-of v2, v8, Ljavax/net/ssl/SSLPeerUnverifiedException;

    .line 435
    .line 436
    if-eqz v2, :cond_c

    .line 437
    .line 438
    goto :goto_a

    .line 439
    :cond_c
    instance-of v2, v8, Ljavax/net/ssl/SSLException;

    .line 440
    .line 441
    if-eqz v2, :cond_d

    .line 442
    .line 443
    move-object v7, v0

    .line 444
    goto :goto_b

    .line 445
    :goto_9
    move/from16 v6, v21

    .line 446
    .line 447
    goto :goto_c

    .line 448
    :cond_d
    :goto_a
    move-object/from16 v7, v22

    .line 449
    .line 450
    :goto_b
    new-instance v0, Lׅ/cl1;

    .line 451
    .line 452
    invoke-direct {v0, v1, v7, v8}, Lׅ/cl1;-><init>(Lׅ/dl1;Lׅ/dl1;Ljava/lang/Throwable;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 453
    .line 454
    .line 455
    invoke-virtual {v9, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    if-nez v21, :cond_f

    .line 459
    .line 460
    iget-object v2, v1, Lׅ/jo;->О:Ljava/net/Socket;

    .line 461
    .line 462
    if-eqz v2, :cond_e

    .line 463
    .line 464
    invoke-static {v2}, Lׅ/hc2;->A(Ljava/net/Socket;)V

    .line 465
    .line 466
    .line 467
    :cond_e
    invoke-static {v14}, Lׅ/hc2;->A(Ljava/net/Socket;)V

    .line 468
    .line 469
    .line 470
    :cond_f
    return-object v0

    .line 471
    :catchall_2
    move-exception v0

    .line 472
    goto :goto_9

    .line 473
    :goto_c
    invoke-virtual {v9, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 474
    .line 475
    .line 476
    if-nez v6, :cond_11

    .line 477
    .line 478
    iget-object v2, v1, Lׅ/jo;->О:Ljava/net/Socket;

    .line 479
    .line 480
    if-eqz v2, :cond_10

    .line 481
    .line 482
    invoke-static {v2}, Lׅ/hc2;->A(Ljava/net/Socket;)V

    .line 483
    .line 484
    .line 485
    :cond_10
    invoke-static {v14}, Lׅ/hc2;->A(Ljava/net/Socket;)V

    .line 486
    .line 487
    .line 488
    :cond_11
    throw v0

    .line 489
    :cond_12
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 490
    .line 491
    const-string v2, "already connected"

    .line 492
    .line 493
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    throw v0

    .line 497
    :cond_13
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 498
    .line 499
    const-string v2, "TCP not connected"

    .line 500
    .line 501
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    throw v0
.end method

.method public final H(Ljava/util/List;Ljavax/net/ssl/SSLSocket;)Lׅ/jo;
    .locals 3

    .line 1
    const-string v0, "connectionSpecs"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lׅ/jo;->Р:I

    .line 7
    .line 8
    const/4 v1, -0x1

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {p0, p1, p2}, Lׅ/jo;->Н(Ljava/util/List;Ljavax/net/ssl/SSLSocket;)Lׅ/jo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    new-instance v0, Ljava/net/UnknownServiceException;

    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v2, "Unable to find acceptable protocols. isFallback="

    .line 24
    .line 25
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-boolean v2, p0, Lׅ/jo;->P:Z

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v2, ", modes="

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p1, ", supported protocols="

    .line 42
    .line 43
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2}, Ljavax/net/ssl/SSLSocket;->getEnabledProtocols()[Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-direct {v0, p1}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw v0
.end method

.method public final X(Lׅ/nb1;Ljava/io/IOException;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final cancel()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/jo;->р:Z

    .line 3
    .line 4
    iget-object v0, p0, Lׅ/jo;->p:Ljava/net/Socket;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {v0}, Lׅ/hc2;->A(Ljava/net/Socket;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final x()V
    .locals 0

    .line 1
    return-void
.end method

.method public final y()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/jo;->К:Lokhttp3/Route;

    .line 2
    .line 3
    invoke-virtual {v0}, Lokhttp3/Route;->proxy()Ljava/net/Proxy;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, -0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object v1, Lׅ/io;->В:[I

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    aget v0, v1, v0

    .line 22
    .line 23
    :goto_0
    const/4 v1, 0x1

    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    const/4 v1, 0x2

    .line 27
    if-eq v0, v1, :cond_1

    .line 28
    .line 29
    new-instance v0, Ljava/net/Socket;

    .line 30
    .line 31
    iget-object v1, p0, Lׅ/jo;->К:Lokhttp3/Route;

    .line 32
    .line 33
    invoke-virtual {v1}, Lokhttp3/Route;->proxy()Ljava/net/Proxy;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-direct {v0, v1}, Ljava/net/Socket;-><init>(Ljava/net/Proxy;)V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    iget-object v0, p0, Lׅ/jo;->К:Lokhttp3/Route;

    .line 42
    .line 43
    invoke-virtual {v0}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Lokhttp3/Address;->socketFactory()Ljavax/net/SocketFactory;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Ljavax/net/SocketFactory;->createSocket()Ljava/net/Socket;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :goto_1
    iput-object v0, p0, Lׅ/jo;->p:Ljava/net/Socket;

    .line 59
    .line 60
    iget-boolean v1, p0, Lׅ/jo;->р:Z

    .line 61
    .line 62
    if-nez v1, :cond_3

    .line 63
    .line 64
    iget v1, p0, Lׅ/jo;->Х:I

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 67
    .line 68
    .line 69
    :try_start_0
    sget-object v1, Lׅ/r41;->В:Lׅ/r41;

    .line 70
    .line 71
    sget-object v1, Lׅ/r41;->В:Lׅ/r41;

    .line 72
    .line 73
    iget-object v2, p0, Lׅ/jo;->К:Lokhttp3/Route;

    .line 74
    .line 75
    invoke-virtual {v2}, Lokhttp3/Route;->socketAddress()Ljava/net/InetSocketAddress;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    iget v3, p0, Lׅ/jo;->х:I

    .line 80
    .line 81
    invoke-virtual {v1, v0, v2, v3}, Lׅ/r41;->Х(Ljava/net/Socket;Ljava/net/InetSocketAddress;I)V
    :try_end_0
    .catch Ljava/net/ConnectException; {:try_start_0 .. :try_end_0} :catch_1

    .line 82
    .line 83
    .line 84
    :try_start_1
    invoke-static {v0}, Lokio/Okio;->socket(Ljava/net/Socket;)Lokio/Socket;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const-string v1, "<this>"

    .line 89
    .line 90
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    new-instance v1, Lׅ/ft0;

    .line 94
    .line 95
    invoke-direct {v1, v0}, Lׅ/ft0;-><init>(Lokio/Socket;)V

    .line 96
    .line 97
    .line 98
    iput-object v1, p0, Lׅ/jo;->o:Lׅ/ft0;
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_0

    .line 99
    .line 100
    return-void

    .line 101
    :catch_0
    move-exception v0

    .line 102
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    const-string v2, "throw with null exception"

    .line 107
    .line 108
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    if-nez v1, :cond_2

    .line 113
    .line 114
    return-void

    .line 115
    :cond_2
    new-instance v1, Ljava/io/IOException;

    .line 116
    .line 117
    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    throw v1

    .line 121
    :catch_1
    move-exception v0

    .line 122
    new-instance v1, Ljava/net/ConnectException;

    .line 123
    .line 124
    new-instance v2, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    const-string v3, "Failed to connect to "

    .line 127
    .line 128
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    iget-object v3, p0, Lׅ/jo;->К:Lokhttp3/Route;

    .line 132
    .line 133
    invoke-virtual {v3}, Lokhttp3/Route;->socketAddress()Ljava/net/InetSocketAddress;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-direct {v1, v2}, Ljava/net/ConnectException;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 148
    .line 149
    .line 150
    throw v1

    .line 151
    :cond_3
    new-instance v0, Ljava/io/IOException;

    .line 152
    .line 153
    const-string v1, "canceled"

    .line 154
    .line 155
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    throw v0
.end method

.method public final А()Lׅ/ob1;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/jo;->y:Lׅ/nb1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/nb1;->B:Lokhttp3/OkHttpClient;

    .line 4
    .line 5
    invoke-virtual {v0}, Lokhttp3/OkHttpClient;->getRouteDatabase$okhttp()Lׅ/zk1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lׅ/jo;->К:Lokhttp3/Route;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lׅ/zk1;->В(Lokhttp3/Route;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/jo;->C:Lׅ/ob1;

    .line 15
    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lׅ/jo;->К:Lokhttp3/Route;

    .line 20
    .line 21
    const-string v2, "route"

    .line 22
    .line 23
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lׅ/jo;->у:Lׅ/sb1;

    .line 27
    .line 28
    iget-object v2, p0, Lׅ/jo;->K:Ljava/util/List;

    .line 29
    .line 30
    invoke-virtual {v1, p0, v2}, Lׅ/sb1;->х(Lׅ/jo;Ljava/util/List;)Lׅ/gk1;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    iget-object v0, v1, Lׅ/gk1;->В:Lׅ/ob1;

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_0
    monitor-enter v0

    .line 40
    :try_start_0
    iget-object v1, p0, Lׅ/jo;->B:Lׅ/pb1;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    sget-object v2, Lׅ/hc2;->В:Ljava/util/TimeZone;

    .line 46
    .line 47
    iget-object v2, v1, Lׅ/pb1;->Х:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 48
    .line 49
    invoke-virtual {v2, v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    iget-object v2, v1, Lׅ/pb1;->A:Lׅ/d02;

    .line 53
    .line 54
    iget-object v1, v1, Lׅ/pb1;->х:Lׅ/ew;

    .line 55
    .line 56
    invoke-static {v2, v1}, Lׅ/d02;->х(Lׅ/d02;Lׅ/uz1;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Lׅ/jo;->y:Lׅ/nb1;

    .line 60
    .line 61
    invoke-virtual {v1, v0}, Lׅ/nb1;->B(Lׅ/ob1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    .line 64
    monitor-exit v0

    .line 65
    iget-object v1, p0, Lׅ/jo;->y:Lׅ/nb1;

    .line 66
    .line 67
    iget-object v2, v1, Lׅ/nb1;->y:Lokhttp3/EventListener;

    .line 68
    .line 69
    invoke-virtual {v2, v1, v0}, Lokhttp3/EventListener;->connectionAcquired(Lokhttp3/Call;Lokhttp3/Connection;)V

    .line 70
    .line 71
    .line 72
    return-object v0

    .line 73
    :catchall_0
    move-exception v1

    .line 74
    monitor-exit v0

    .line 75
    throw v1
.end method

.method public final В()Lׅ/dl1;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lׅ/jo;

    .line 4
    .line 5
    iget v2, v0, Lׅ/jo;->Р:I

    .line 6
    .line 7
    iget-boolean v3, v0, Lׅ/jo;->P:Z

    .line 8
    .line 9
    move/from16 v16, v2

    .line 10
    .line 11
    iget-object v2, v0, Lׅ/jo;->В:Lׅ/e02;

    .line 12
    .line 13
    move/from16 v17, v3

    .line 14
    .line 15
    iget-object v3, v0, Lׅ/jo;->B:Lׅ/pb1;

    .line 16
    .line 17
    iget v4, v0, Lׅ/jo;->А:I

    .line 18
    .line 19
    iget v5, v0, Lׅ/jo;->A:I

    .line 20
    .line 21
    iget v6, v0, Lׅ/jo;->х:I

    .line 22
    .line 23
    iget v7, v0, Lׅ/jo;->Х:I

    .line 24
    .line 25
    iget v8, v0, Lׅ/jo;->X:I

    .line 26
    .line 27
    iget-boolean v9, v0, Lׅ/jo;->x:Z

    .line 28
    .line 29
    iget-object v10, v0, Lׅ/jo;->y:Lׅ/nb1;

    .line 30
    .line 31
    iget-object v11, v0, Lׅ/jo;->у:Lׅ/sb1;

    .line 32
    .line 33
    iget-object v12, v0, Lׅ/jo;->К:Lokhttp3/Route;

    .line 34
    .line 35
    iget-object v13, v0, Lׅ/jo;->K:Ljava/util/List;

    .line 36
    .line 37
    iget v14, v0, Lׅ/jo;->Н:I

    .line 38
    .line 39
    iget-object v15, v0, Lׅ/jo;->H:Lokhttp3/Request;

    .line 40
    .line 41
    invoke-direct/range {v1 .. v17}, Lׅ/jo;-><init>(Lׅ/e02;Lׅ/pb1;IIIIIZLׅ/nb1;Lׅ/sb1;Lokhttp3/Route;Ljava/util/List;ILokhttp3/Request;IZ)V

    .line 42
    .line 43
    .line 44
    return-object v1
.end method

.method public final К()Lׅ/cl1;
    .locals 15

    .line 1
    iget-object v1, p0, Lׅ/jo;->H:Lokhttp3/Request;

    .line 2
    .line 3
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v2, p0, Lׅ/jo;->К:Lokhttp3/Route;

    .line 7
    .line 8
    invoke-virtual {v2}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-virtual {v3}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    new-instance v4, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v5, "CONNECT "

    .line 19
    .line 20
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const/4 v5, 0x1

    .line 24
    invoke-static {v3, v5}, Lׅ/hc2;->К(Lokhttp3/HttpUrl;Z)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v3, " HTTP/1.1"

    .line 32
    .line 33
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    :goto_0
    new-instance v4, Lׅ/ad0;

    .line 41
    .line 42
    iget-object v6, p0, Lׅ/jo;->o:Lׅ/ft0;

    .line 43
    .line 44
    const-string v7, "socket"

    .line 45
    .line 46
    const/4 v8, 0x0

    .line 47
    if-eqz v6, :cond_a

    .line 48
    .line 49
    invoke-direct {v4, v8, p0, v6}, Lׅ/ad0;-><init>(Lokhttp3/OkHttpClient;Lׅ/h20;Lׅ/ft0;)V

    .line 50
    .line 51
    .line 52
    iget-object v6, p0, Lׅ/jo;->o:Lׅ/ft0;

    .line 53
    .line 54
    if-eqz v6, :cond_9

    .line 55
    .line 56
    iget-object v6, v6, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v6, Lokio/BufferedSource;

    .line 59
    .line 60
    invoke-interface {v6}, Lokio/Source;->timeout()Lokio/Timeout;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    iget v9, p0, Lׅ/jo;->А:I

    .line 65
    .line 66
    int-to-long v9, v9

    .line 67
    sget-object v11, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 68
    .line 69
    invoke-virtual {v6, v9, v10, v11}, Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;

    .line 70
    .line 71
    .line 72
    iget-object v6, p0, Lׅ/jo;->o:Lׅ/ft0;

    .line 73
    .line 74
    if-eqz v6, :cond_8

    .line 75
    .line 76
    iget-object v6, v6, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v6, Lokio/BufferedSink;

    .line 79
    .line 80
    invoke-interface {v6}, Lokio/Sink;->timeout()Lokio/Timeout;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    iget v7, p0, Lׅ/jo;->A:I

    .line 85
    .line 86
    int-to-long v9, v7

    .line 87
    invoke-virtual {v6, v9, v10, v11}, Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1}, Lokhttp3/Request;->headers()Lokhttp3/Headers;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    invoke-virtual {v4, v6, v3}, Lׅ/ad0;->H(Lokhttp3/Headers;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v4}, Lׅ/ad0;->B()V

    .line 98
    .line 99
    .line 100
    const/4 v6, 0x0

    .line 101
    invoke-virtual {v4, v6}, Lׅ/ad0;->К(Z)Lokhttp3/Response$Builder;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v6, v1}, Lokhttp3/Response$Builder;->request(Lokhttp3/Request;)Lokhttp3/Response$Builder;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v1}, Lokhttp3/Response$Builder;->build()Lokhttp3/Response;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    const-string v6, "response"

    .line 117
    .line 118
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v1}, Lׅ/hc2;->Х(Lokhttp3/Response;)J

    .line 122
    .line 123
    .line 124
    move-result-wide v6

    .line 125
    const-wide/16 v9, -0x1

    .line 126
    .line 127
    cmp-long v11, v6, v9

    .line 128
    .line 129
    if-nez v11, :cond_0

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_0
    invoke-virtual {v1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 133
    .line 134
    .line 135
    move-result-object v9

    .line 136
    invoke-virtual {v9}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 137
    .line 138
    .line 139
    move-result-object v9

    .line 140
    invoke-virtual {v4, v9, v6, v7}, Lׅ/ad0;->Н(Lokhttp3/HttpUrl;J)Lׅ/xc0;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    const v6, 0x7fffffff

    .line 145
    .line 146
    .line 147
    invoke-static {v4, v6}, Lׅ/hc2;->y(Lokio/Source;I)Z

    .line 148
    .line 149
    .line 150
    invoke-virtual {v4}, Lׅ/xc0;->close()V

    .line 151
    .line 152
    .line 153
    :goto_1
    invoke-virtual {v1}, Lokhttp3/Response;->code()I

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    const/16 v6, 0xc8

    .line 158
    .line 159
    const/4 v7, 0x2

    .line 160
    if-eq v4, v6, :cond_4

    .line 161
    .line 162
    const/16 v6, 0x197

    .line 163
    .line 164
    if-ne v4, v6, :cond_3

    .line 165
    .line 166
    invoke-virtual {v2}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    invoke-virtual {v4}, Lokhttp3/Address;->proxyAuthenticator()Lokhttp3/Authenticator;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    invoke-interface {v4, v2, v1}, Lokhttp3/Authenticator;->authenticate(Lokhttp3/Route;Lokhttp3/Response;)Lokhttp3/Request;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    if-eqz v4, :cond_2

    .line 179
    .line 180
    const-string v6, "Connection"

    .line 181
    .line 182
    invoke-static {v1, v6, v8, v7, v8}, Lokhttp3/Response;->header$default(Lokhttp3/Response;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    const-string v6, "close"

    .line 187
    .line 188
    invoke-static {v6, v1}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    if-eqz v1, :cond_1

    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_1
    move-object v1, v4

    .line 196
    goto/16 :goto_0

    .line 197
    .line 198
    :cond_2
    new-instance v1, Ljava/io/IOException;

    .line 199
    .line 200
    const-string v2, "Failed to authenticate with proxy"

    .line 201
    .line 202
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    throw v1

    .line 206
    :cond_3
    new-instance v2, Ljava/io/IOException;

    .line 207
    .line 208
    new-instance v3, Ljava/lang/StringBuilder;

    .line 209
    .line 210
    const-string v4, "Unexpected response code for CONNECT: "

    .line 211
    .line 212
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v1}, Lokhttp3/Response;->code()I

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-direct {v2, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    throw v2

    .line 230
    :cond_4
    move-object v4, v8

    .line 231
    :goto_2
    if-nez v4, :cond_5

    .line 232
    .line 233
    new-instance v1, Lׅ/cl1;

    .line 234
    .line 235
    const/4 v2, 0x6

    .line 236
    invoke-direct {v1, p0, v8, v8, v2}, Lׅ/cl1;-><init>(Lׅ/dl1;Lׅ/jo;Ljava/lang/Throwable;I)V

    .line 237
    .line 238
    .line 239
    return-object v1

    .line 240
    :cond_5
    iget-object v1, p0, Lׅ/jo;->p:Ljava/net/Socket;

    .line 241
    .line 242
    if-eqz v1, :cond_6

    .line 243
    .line 244
    invoke-static {v1}, Lׅ/hc2;->A(Ljava/net/Socket;)V

    .line 245
    .line 246
    .line 247
    :cond_6
    iget v1, p0, Lׅ/jo;->Н:I

    .line 248
    .line 249
    add-int/2addr v1, v5

    .line 250
    const/16 v3, 0x15

    .line 251
    .line 252
    iget-object v10, p0, Lׅ/jo;->y:Lׅ/nb1;

    .line 253
    .line 254
    if-ge v1, v3, :cond_7

    .line 255
    .line 256
    iget-object v3, v10, Lׅ/nb1;->y:Lokhttp3/EventListener;

    .line 257
    .line 258
    invoke-virtual {v2}, Lokhttp3/Route;->socketAddress()Ljava/net/InetSocketAddress;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    invoke-virtual {v2}, Lokhttp3/Route;->proxy()Ljava/net/Proxy;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    invoke-virtual {v3, v10, v5, v2, v8}, Lokhttp3/EventListener;->connectEnd(Lokhttp3/Call;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Lokhttp3/Protocol;)V

    .line 267
    .line 268
    .line 269
    new-instance v6, Lׅ/cl1;

    .line 270
    .line 271
    move-object v2, v4

    .line 272
    const/4 v4, 0x0

    .line 273
    const/16 v5, 0xc

    .line 274
    .line 275
    const/4 v3, 0x0

    .line 276
    move-object v0, p0

    .line 277
    invoke-static/range {v0 .. v5}, Lׅ/jo;->K(Lׅ/jo;ILokhttp3/Request;IZI)Lׅ/jo;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    const/4 v2, 0x4

    .line 282
    invoke-direct {v6, p0, v1, v8, v2}, Lׅ/cl1;-><init>(Lׅ/dl1;Lׅ/jo;Ljava/lang/Throwable;I)V

    .line 283
    .line 284
    .line 285
    return-object v6

    .line 286
    :cond_7
    new-instance v14, Ljava/net/ProtocolException;

    .line 287
    .line 288
    const-string v1, "Too many tunnel connections attempted: 21"

    .line 289
    .line 290
    invoke-direct {v14, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    iget-object v9, v10, Lׅ/nb1;->y:Lokhttp3/EventListener;

    .line 294
    .line 295
    invoke-virtual {v2}, Lokhttp3/Route;->socketAddress()Ljava/net/InetSocketAddress;

    .line 296
    .line 297
    .line 298
    move-result-object v11

    .line 299
    invoke-virtual {v2}, Lokhttp3/Route;->proxy()Ljava/net/Proxy;

    .line 300
    .line 301
    .line 302
    move-result-object v12

    .line 303
    const/4 v13, 0x0

    .line 304
    invoke-virtual/range {v9 .. v14}, Lokhttp3/EventListener;->connectFailed(Lokhttp3/Call;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Lokhttp3/Protocol;Ljava/io/IOException;)V

    .line 305
    .line 306
    .line 307
    iget-object v1, p0, Lׅ/jo;->B:Lׅ/pb1;

    .line 308
    .line 309
    iget-object v1, v1, Lׅ/pb1;->B:Lׅ/oo;

    .line 310
    .line 311
    new-instance v1, Lׅ/cl1;

    .line 312
    .line 313
    invoke-direct {v1, p0, v8, v14, v7}, Lׅ/cl1;-><init>(Lׅ/dl1;Lׅ/jo;Ljava/lang/Throwable;I)V

    .line 314
    .line 315
    .line 316
    return-object v1

    .line 317
    :cond_8
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    throw v8

    .line 321
    :cond_9
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    throw v8

    .line 325
    :cond_a
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    throw v8
.end method

.method public final Н(Ljava/util/List;Ljavax/net/ssl/SSLSocket;)Lׅ/jo;
    .locals 9

    .line 1
    const-string v0, "connectionSpecs"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lׅ/jo;->Р:I

    .line 7
    .line 8
    add-int/lit8 v1, v0, 0x1

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    move v6, v1

    .line 15
    :goto_0
    if-ge v6, v2, :cond_2

    .line 16
    .line 17
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lokhttp3/ConnectionSpec;

    .line 22
    .line 23
    invoke-virtual {v1, p2}, Lokhttp3/ConnectionSpec;->isCompatible(Ljavax/net/ssl/SSLSocket;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    const/4 p1, -0x1

    .line 30
    if-eq v0, p1, :cond_0

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    const/4 v7, 0x1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    const/4 v7, 0x0

    .line 37
    :goto_1
    const/4 v8, 0x3

    .line 38
    const/4 v4, 0x0

    .line 39
    const/4 v5, 0x0

    .line 40
    move-object v3, p0

    .line 41
    invoke-static/range {v3 .. v8}, Lׅ/jo;->K(Lׅ/jo;ILokhttp3/Request;IZI)Lׅ/jo;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1

    .line 46
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 p1, 0x0

    .line 50
    return-object p1
.end method

.method public final Х()Lׅ/cl1;
    .locals 11

    .line 1
    iget-object v1, p0, Lׅ/jo;->B:Lׅ/pb1;

    .line 2
    .line 3
    iget-object v3, p0, Lׅ/jo;->y:Lׅ/nb1;

    .line 4
    .line 5
    iget-object v8, v3, Lׅ/nb1;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 6
    .line 7
    iget-object v2, p0, Lׅ/jo;->К:Lokhttp3/Route;

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/jo;->p:Ljava/net/Socket;

    .line 10
    .line 11
    if-nez v0, :cond_3

    .line 12
    .line 13
    invoke-virtual {v8, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    const/4 v9, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    :try_start_0
    iget-object v0, v3, Lׅ/nb1;->y:Lokhttp3/EventListener;

    .line 19
    .line 20
    invoke-virtual {v2}, Lokhttp3/Route;->socketAddress()Ljava/net/InetSocketAddress;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    invoke-virtual {v2}, Lokhttp3/Route;->proxy()Ljava/net/Proxy;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    invoke-virtual {v0, v3, v5, v6}, Lokhttp3/EventListener;->connectStart(Lokhttp3/Call;Ljava/net/InetSocketAddress;Ljava/net/Proxy;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, v1, Lׅ/pb1;->B:Lׅ/oo;

    .line 32
    .line 33
    invoke-virtual {p0}, Lׅ/jo;->y()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    :try_start_1
    new-instance v0, Lׅ/cl1;

    .line 38
    .line 39
    const/4 v5, 0x6

    .line 40
    invoke-direct {v0, p0, v9, v9, v5}, Lׅ/cl1;-><init>(Lׅ/dl1;Lׅ/jo;Ljava/lang/Throwable;I)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    .line 43
    invoke-virtual {v8, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    goto :goto_2

    .line 49
    :catch_0
    move-exception v0

    .line 50
    move-object v7, v0

    .line 51
    const/4 v10, 0x1

    .line 52
    goto :goto_0

    .line 53
    :catch_1
    move-exception v0

    .line 54
    move-object v7, v0

    .line 55
    const/4 v10, 0x0

    .line 56
    :goto_0
    :try_start_2
    invoke-virtual {v2}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Lokhttp3/Address;->proxy()Ljava/net/Proxy;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-nez v0, :cond_0

    .line 65
    .line 66
    invoke-virtual {v2}, Lokhttp3/Route;->proxy()Ljava/net/Proxy;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    sget-object v4, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    .line 75
    .line 76
    if-eq v0, v4, :cond_0

    .line 77
    .line 78
    invoke-virtual {v2}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Lokhttp3/Address;->proxySelector()Ljava/net/ProxySelector;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v2}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-virtual {v4}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-virtual {v4}, Lokhttp3/HttpUrl;->uri()Ljava/net/URI;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-virtual {v2}, Lokhttp3/Route;->proxy()Ljava/net/Proxy;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    invoke-virtual {v5}, Ljava/net/Proxy;->address()Ljava/net/SocketAddress;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-virtual {v0, v4, v5, v7}, Ljava/net/ProxySelector;->connectFailed(Ljava/net/URI;Ljava/net/SocketAddress;Ljava/io/IOException;)V

    .line 107
    .line 108
    .line 109
    :cond_0
    move-object v4, v2

    .line 110
    goto :goto_1

    .line 111
    :catchall_1
    move-exception v0

    .line 112
    move v4, v10

    .line 113
    goto :goto_2

    .line 114
    :goto_1
    iget-object v2, v3, Lׅ/nb1;->y:Lokhttp3/EventListener;

    .line 115
    .line 116
    move-object v5, v4

    .line 117
    invoke-virtual {v5}, Lokhttp3/Route;->socketAddress()Ljava/net/InetSocketAddress;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    invoke-virtual {v5}, Lokhttp3/Route;->proxy()Ljava/net/Proxy;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    const/4 v6, 0x0

    .line 126
    invoke-virtual/range {v2 .. v7}, Lokhttp3/EventListener;->connectFailed(Lokhttp3/Call;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Lokhttp3/Protocol;Ljava/io/IOException;)V

    .line 127
    .line 128
    .line 129
    iget-object v0, v1, Lׅ/pb1;->B:Lׅ/oo;

    .line 130
    .line 131
    new-instance v0, Lׅ/cl1;

    .line 132
    .line 133
    const/4 v1, 0x2

    .line 134
    invoke-direct {v0, p0, v9, v7, v1}, Lׅ/cl1;-><init>(Lׅ/dl1;Lׅ/jo;Ljava/lang/Throwable;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 135
    .line 136
    .line 137
    invoke-virtual {v8, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    if-nez v10, :cond_1

    .line 141
    .line 142
    iget-object v1, p0, Lׅ/jo;->p:Ljava/net/Socket;

    .line 143
    .line 144
    if-eqz v1, :cond_1

    .line 145
    .line 146
    invoke-static {v1}, Lׅ/hc2;->A(Ljava/net/Socket;)V

    .line 147
    .line 148
    .line 149
    :cond_1
    return-object v0

    .line 150
    :goto_2
    invoke-virtual {v8, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    if-nez v4, :cond_2

    .line 154
    .line 155
    iget-object v1, p0, Lׅ/jo;->p:Ljava/net/Socket;

    .line 156
    .line 157
    if-eqz v1, :cond_2

    .line 158
    .line 159
    invoke-static {v1}, Lׅ/hc2;->A(Ljava/net/Socket;)V

    .line 160
    .line 161
    .line 162
    :cond_2
    throw v0

    .line 163
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 164
    .line 165
    const-string v1, "TCP already connected"

    .line 166
    .line 167
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw v0
.end method

.method public final у(Ljavax/net/ssl/SSLSocket;Lokhttp3/ConnectionSpec;)V
    .locals 9

    .line 1
    const-string v0, "Hostname "

    .line 2
    .line 3
    const-string v1, "\n            |Hostname "

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/jo;->К:Lokhttp3/Route;

    .line 6
    .line 7
    invoke-virtual {v2}, Lokhttp3/Route;->address()Lokhttp3/Address;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    :try_start_0
    invoke-virtual {p2}, Lokhttp3/ConnectionSpec;->supportsTlsExtensions()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    sget-object v3, Lׅ/r41;->В:Lׅ/r41;

    .line 18
    .line 19
    sget-object v3, Lׅ/r41;->В:Lׅ/r41;

    .line 20
    .line 21
    invoke-virtual {v2}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {v4}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v2}, Lokhttp3/Address;->protocols()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v3, p1, v4, v5}, Lׅ/r41;->х(Ljavax/net/ssl/SSLSocket;Ljava/lang/String;Ljava/util/List;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p2

    .line 38
    goto/16 :goto_3

    .line 39
    .line 40
    :cond_0
    :goto_0
    invoke-virtual {p1}, Ljavax/net/ssl/SSLSocket;->startHandshake()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Ljavax/net/ssl/SSLSocket;->getSession()Ljavax/net/ssl/SSLSession;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    sget-object v4, Lokhttp3/Handshake;->Companion:Lokhttp3/Handshake$Companion;

    .line 48
    .line 49
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v4, v3}, Lokhttp3/Handshake$Companion;->get(Ljavax/net/ssl/SSLSession;)Lokhttp3/Handshake;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v2}, Lokhttp3/Address;->hostnameVerifier()Ljavax/net/ssl/HostnameVerifier;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {v6}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    invoke-interface {v5, v6, v3}, Ljavax/net/ssl/HostnameVerifier;->verify(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-nez v3, :cond_2

    .line 76
    .line 77
    invoke-virtual {v4}, Lokhttp3/Handshake;->peerCertificates()Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-nez v3, :cond_1

    .line 86
    .line 87
    const/4 v0, 0x0

    .line 88
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    const-string v0, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    .line 93
    .line 94
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    check-cast p2, Ljava/security/cert/X509Certificate;

    .line 98
    .line 99
    new-instance v0, Ljavax/net/ssl/SSLPeerUnverifiedException;

    .line 100
    .line 101
    new-instance v3, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v1}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string v1, " not verified:\n            |    certificate: "

    .line 118
    .line 119
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    sget-object v1, Lokhttp3/CertificatePinner;->Companion:Lokhttp3/CertificatePinner$Companion;

    .line 123
    .line 124
    invoke-virtual {v1, p2}, Lokhttp3/CertificatePinner$Companion;->pin(Ljava/security/cert/Certificate;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v1, "\n            |    DN: "

    .line 132
    .line 133
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {p2}, Ljava/security/cert/X509Certificate;->getSubjectDN()Ljava/security/Principal;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-interface {v1}, Ljava/security/Principal;->getName()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v1, "\n            |    subjectAltNames: "

    .line 148
    .line 149
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const/4 v1, 0x7

    .line 153
    invoke-static {p2, v1}, Lׅ/lz0;->В(Ljava/security/cert/X509Certificate;I)Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    const/4 v2, 0x2

    .line 158
    invoke-static {p2, v2}, Lׅ/lz0;->В(Ljava/security/cert/X509Certificate;I)Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    invoke-static {v1, p2}, Lkotlin/collections/CollectionsKt;->o(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    const-string p2, "\n            "

    .line 170
    .line 171
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    invoke-static {p2}, Lkotlin/text/StringsKt;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    invoke-direct {v0, p2}, Ljavax/net/ssl/SSLPeerUnverifiedException;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw v0

    .line 186
    :cond_1
    new-instance p2, Ljavax/net/ssl/SSLPeerUnverifiedException;

    .line 187
    .line 188
    new-instance v1, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v2}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    invoke-virtual {v0}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    const-string v0, " not verified (no certificates)"

    .line 205
    .line 206
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-direct {p2, v0}, Ljavax/net/ssl/SSLPeerUnverifiedException;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    throw p2

    .line 217
    :cond_2
    invoke-virtual {v2}, Lokhttp3/Address;->certificatePinner()Lokhttp3/CertificatePinner;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    new-instance v1, Lokhttp3/Handshake;

    .line 225
    .line 226
    invoke-virtual {v4}, Lokhttp3/Handshake;->tlsVersion()Lokhttp3/TlsVersion;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    invoke-virtual {v4}, Lokhttp3/Handshake;->cipherSuite()Lokhttp3/CipherSuite;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    invoke-virtual {v4}, Lokhttp3/Handshake;->localCertificates()Ljava/util/List;

    .line 235
    .line 236
    .line 237
    move-result-object v6

    .line 238
    new-instance v7, Lׅ/pk;

    .line 239
    .line 240
    const/4 v8, 0x1

    .line 241
    invoke-direct {v7, v0, v4, v2, v8}, Lׅ/pk;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 242
    .line 243
    .line 244
    invoke-direct {v1, v3, v5, v6, v7}, Lokhttp3/Handshake;-><init>(Lokhttp3/TlsVersion;Lokhttp3/CipherSuite;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V

    .line 245
    .line 246
    .line 247
    iput-object v1, p0, Lׅ/jo;->O:Lokhttp3/Handshake;

    .line 248
    .line 249
    invoke-virtual {v2}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    invoke-virtual {v2}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    new-instance v3, Lׅ/О;

    .line 258
    .line 259
    const/4 v4, 0x6

    .line 260
    invoke-direct {v3, v4, v1}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v0, v2, v3}, Lokhttp3/CertificatePinner;->check$okhttp(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {p2}, Lokhttp3/ConnectionSpec;->supportsTlsExtensions()Z

    .line 267
    .line 268
    .line 269
    move-result p2

    .line 270
    if-eqz p2, :cond_3

    .line 271
    .line 272
    sget-object p2, Lׅ/r41;->В:Lׅ/r41;

    .line 273
    .line 274
    sget-object p2, Lׅ/r41;->В:Lׅ/r41;

    .line 275
    .line 276
    invoke-virtual {p2, p1}, Lׅ/r41;->X(Ljavax/net/ssl/SSLSocket;)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object p2

    .line 280
    goto :goto_1

    .line 281
    :cond_3
    const/4 p2, 0x0

    .line 282
    :goto_1
    iput-object p1, p0, Lׅ/jo;->О:Ljava/net/Socket;

    .line 283
    .line 284
    invoke-static {p1}, Lokio/Okio;->socket(Ljava/net/Socket;)Lokio/Socket;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    const-string v1, "<this>"

    .line 289
    .line 290
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    new-instance v1, Lׅ/ft0;

    .line 294
    .line 295
    invoke-direct {v1, v0}, Lׅ/ft0;-><init>(Lokio/Socket;)V

    .line 296
    .line 297
    .line 298
    iput-object v1, p0, Lׅ/jo;->o:Lׅ/ft0;

    .line 299
    .line 300
    if-eqz p2, :cond_4

    .line 301
    .line 302
    sget-object v0, Lokhttp3/Protocol;->Companion:Lokhttp3/Protocol$Companion;

    .line 303
    .line 304
    invoke-virtual {v0, p2}, Lokhttp3/Protocol$Companion;->get(Ljava/lang/String;)Lokhttp3/Protocol;

    .line 305
    .line 306
    .line 307
    move-result-object p2

    .line 308
    goto :goto_2

    .line 309
    :cond_4
    sget-object p2, Lokhttp3/Protocol;->HTTP_1_1:Lokhttp3/Protocol;

    .line 310
    .line 311
    :goto_2
    iput-object p2, p0, Lׅ/jo;->о:Lokhttp3/Protocol;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 312
    .line 313
    sget-object p1, Lׅ/r41;->В:Lׅ/r41;

    .line 314
    .line 315
    sget-object p1, Lׅ/r41;->В:Lׅ/r41;

    .line 316
    .line 317
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 318
    .line 319
    .line 320
    return-void

    .line 321
    :goto_3
    sget-object v0, Lׅ/r41;->В:Lׅ/r41;

    .line 322
    .line 323
    sget-object v0, Lׅ/r41;->В:Lׅ/r41;

    .line 324
    .line 325
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 326
    .line 327
    .line 328
    invoke-static {p1}, Lׅ/hc2;->A(Ljava/net/Socket;)V

    .line 329
    .line 330
    .line 331
    throw p2
.end method

.method public final х()Lokhttp3/Route;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/jo;->К:Lokhttp3/Route;

    .line 2
    .line 3
    return-object v0
.end method
