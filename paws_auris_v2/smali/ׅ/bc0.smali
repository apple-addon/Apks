.class public final Lׅ/bc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/x00;


# static fields
.field public static final X:Ljava/util/List;

.field public static final x:Ljava/util/List;


# instance fields
.field public volatile A:Lׅ/hc0;

.field public final B:Lׅ/fa1;

.field public final А:Lׅ/ac0;

.field public final В:Lׅ/da1;

.field public volatile Х:Z

.field public final х:Lokhttp3/Protocol;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    const-string v10, ":scheme"

    .line 2
    .line 3
    const-string v11, ":authority"

    .line 4
    .line 5
    const-string v0, "connection"

    .line 6
    .line 7
    const-string v1, "host"

    .line 8
    .line 9
    const-string v2, "keep-alive"

    .line 10
    .line 11
    const-string v3, "proxy-connection"

    .line 12
    .line 13
    const-string v4, "te"

    .line 14
    .line 15
    const-string v5, "transfer-encoding"

    .line 16
    .line 17
    const-string v6, "encoding"

    .line 18
    .line 19
    const-string v7, "upgrade"

    .line 20
    .line 21
    const-string v8, ":method"

    .line 22
    .line 23
    const-string v9, ":path"

    .line 24
    .line 25
    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lׅ/vb2;->Н([Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lׅ/bc0;->X:Ljava/util/List;

    .line 34
    .line 35
    const-string v7, "encoding"

    .line 36
    .line 37
    const-string v8, "upgrade"

    .line 38
    .line 39
    const-string v1, "connection"

    .line 40
    .line 41
    const-string v2, "host"

    .line 42
    .line 43
    const-string v3, "keep-alive"

    .line 44
    .line 45
    const-string v4, "proxy-connection"

    .line 46
    .line 47
    const-string v5, "te"

    .line 48
    .line 49
    const-string v6, "transfer-encoding"

    .line 50
    .line 51
    filled-new-array/range {v1 .. v8}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Lׅ/vb2;->Н([Ljava/lang/Object;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lׅ/bc0;->x:Ljava/util/List;

    .line 60
    .line 61
    return-void
.end method

.method public constructor <init>(Lokhttp3/OkHttpClient;Lׅ/da1;Lׅ/fa1;Lׅ/ac0;)V
    .locals 1

    .line 1
    const-string v0, "client"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "chain"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "http2Connection"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Lׅ/bc0;->В:Lׅ/da1;

    .line 20
    .line 21
    iput-object p3, p0, Lׅ/bc0;->B:Lׅ/fa1;

    .line 22
    .line 23
    iput-object p4, p0, Lׅ/bc0;->А:Lׅ/ac0;

    .line 24
    .line 25
    invoke-virtual {p1}, Lokhttp3/OkHttpClient;->protocols()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    sget-object p2, Lokhttp3/Protocol;->H2_PRIOR_KNOWLEDGE:Lokhttp3/Protocol;

    .line 30
    .line 31
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    sget-object p2, Lokhttp3/Protocol;->HTTP_2:Lokhttp3/Protocol;

    .line 39
    .line 40
    :goto_0
    iput-object p2, p0, Lׅ/bc0;->х:Lokhttp3/Protocol;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final A()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/bc0;->A:Lׅ/hc0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v2, v0, Lׅ/hc0;->Р:Lׅ/fc0;

    .line 8
    .line 9
    iget-boolean v3, v2, Lׅ/fc0;->A:Z

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    if-eqz v3, :cond_0

    .line 13
    .line 14
    iget-object v2, v2, Lׅ/fc0;->x:Lokio/Buffer;

    .line 15
    .line 16
    invoke-virtual {v2}, Lokio/Buffer;->exhausted()Z

    .line 17
    .line 18
    .line 19
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    const/4 v2, 0x0

    .line 27
    :goto_0
    monitor-exit v0

    .line 28
    if-ne v2, v4, :cond_1

    .line 29
    .line 30
    return v4

    .line 31
    :cond_1
    return v1

    .line 32
    :goto_1
    monitor-exit v0

    .line 33
    throw v1

    .line 34
    :cond_2
    return v1
.end method

.method public final B()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/bc0;->A:Lׅ/hc0;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, v0, Lׅ/hc0;->P:Lׅ/ec0;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/ec0;->close()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final X(Lokhttp3/Response;)J
    .locals 2

    .line 1
    invoke-static {p1}, Lׅ/kc0;->В(Lokhttp3/Response;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    invoke-static {p1}, Lׅ/vb2;->Х(Lokhttp3/Response;)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    return-wide v0
.end method

.method public final cancel()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/bc0;->Х:Z

    .line 3
    .line 4
    iget-object v0, p0, Lׅ/bc0;->A:Lׅ/hc0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    sget-object v1, Lׅ/i00;->Р:Lׅ/i00;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lׅ/hc0;->х(Lׅ/i00;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final x(Lokhttp3/Response;)Lokio/Source;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/bc0;->A:Lׅ/hc0;

    .line 2
    .line 3
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lׅ/hc0;->Р:Lׅ/fc0;

    .line 7
    .line 8
    return-object p1
.end method

.method public final y()Lׅ/w00;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/bc0;->В:Lׅ/da1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final А(Lokhttp3/Request;)V
    .locals 14

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/bc0;->A:Lׅ/hc0;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p1}, Lokhttp3/Request;->body()Lokhttp3/RequestBody;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x1

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    :goto_0
    invoke-virtual {p1}, Lokhttp3/Request;->headers()Lokhttp3/Headers;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    new-instance v4, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-virtual {v3}, Lokhttp3/Headers;->size()I

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    add-int/lit8 v5, v5, 0x4

    .line 33
    .line 34
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lׅ/z90;

    .line 38
    .line 39
    sget-object v6, Lׅ/z90;->Х:Lokio/ByteString;

    .line 40
    .line 41
    invoke-virtual {p1}, Lokhttp3/Request;->method()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    invoke-direct {v5, v7, v6}, Lׅ/z90;-><init>(Ljava/lang/String;Lokio/ByteString;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    new-instance v5, Lׅ/z90;

    .line 52
    .line 53
    sget-object v6, Lׅ/z90;->X:Lokio/ByteString;

    .line 54
    .line 55
    invoke-virtual {p1}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    const-string v8, "url"

    .line 60
    .line 61
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v7}, Lokhttp3/HttpUrl;->encodedPath()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    invoke-virtual {v7}, Lokhttp3/HttpUrl;->encodedQuery()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    if-eqz v7, :cond_2

    .line 73
    .line 74
    new-instance v9, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const/16 v8, 0x3f

    .line 83
    .line 84
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    :cond_2
    invoke-direct {v5, v8, v6}, Lׅ/z90;-><init>(Ljava/lang/String;Lokio/ByteString;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    const-string v5, "Host"

    .line 101
    .line 102
    invoke-virtual {p1, v5}, Lokhttp3/Request;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    if-eqz v5, :cond_3

    .line 107
    .line 108
    new-instance v6, Lׅ/z90;

    .line 109
    .line 110
    sget-object v7, Lׅ/z90;->y:Lokio/ByteString;

    .line 111
    .line 112
    invoke-direct {v6, v5, v7}, Lׅ/z90;-><init>(Ljava/lang/String;Lokio/ByteString;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    :cond_3
    new-instance v5, Lׅ/z90;

    .line 119
    .line 120
    sget-object v6, Lׅ/z90;->x:Lokio/ByteString;

    .line 121
    .line 122
    invoke-virtual {p1}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {p1}, Lokhttp3/HttpUrl;->scheme()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-direct {v5, p1, v6}, Lׅ/z90;-><init>(Ljava/lang/String;Lokio/ByteString;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3}, Lokhttp3/Headers;->size()I

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    const/4 v5, 0x0

    .line 141
    :goto_1
    if-ge v5, p1, :cond_6

    .line 142
    .line 143
    invoke-virtual {v3, v5}, Lokhttp3/Headers;->name(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 148
    .line 149
    invoke-virtual {v6, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    sget-object v7, Lׅ/bc0;->X:Ljava/util/List;

    .line 154
    .line 155
    invoke-interface {v7, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v7

    .line 159
    if-eqz v7, :cond_4

    .line 160
    .line 161
    const-string v7, "te"

    .line 162
    .line 163
    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    if-eqz v7, :cond_5

    .line 168
    .line 169
    invoke-virtual {v3, v5}, Lokhttp3/Headers;->value(I)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v7

    .line 173
    const-string v8, "trailers"

    .line 174
    .line 175
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v7

    .line 179
    if-eqz v7, :cond_5

    .line 180
    .line 181
    :cond_4
    new-instance v7, Lׅ/z90;

    .line 182
    .line 183
    invoke-virtual {v3, v5}, Lokhttp3/Headers;->value(I)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v8

    .line 187
    invoke-direct {v7, v6, v8}, Lׅ/z90;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    :cond_5
    add-int/lit8 v5, v5, 0x1

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_6
    iget-object v8, p0, Lׅ/bc0;->А:Lׅ/ac0;

    .line 197
    .line 198
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 199
    .line 200
    .line 201
    xor-int/lit8 v9, v0, 0x1

    .line 202
    .line 203
    iget-object p1, v8, Lׅ/ac0;->f:Lׅ/ic0;

    .line 204
    .line 205
    monitor-enter p1

    .line 206
    :try_start_0
    monitor-enter v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 207
    :try_start_1
    iget v3, v8, Lׅ/ac0;->y:I

    .line 208
    .line 209
    const v5, 0x3fffffff    # 1.9999999f

    .line 210
    .line 211
    .line 212
    if-le v3, v5, :cond_7

    .line 213
    .line 214
    sget-object v3, Lׅ/i00;->H:Lׅ/i00;

    .line 215
    .line 216
    invoke-virtual {v8, v3}, Lׅ/ac0;->х(Lׅ/i00;)V

    .line 217
    .line 218
    .line 219
    goto :goto_2

    .line 220
    :catchall_0
    move-exception v0

    .line 221
    goto/16 :goto_3

    .line 222
    .line 223
    :cond_7
    :goto_2
    iget-boolean v3, v8, Lׅ/ac0;->K:Z

    .line 224
    .line 225
    if-nez v3, :cond_d

    .line 226
    .line 227
    iget v7, v8, Lׅ/ac0;->y:I

    .line 228
    .line 229
    add-int/lit8 v3, v7, 0x2

    .line 230
    .line 231
    iput v3, v8, Lׅ/ac0;->y:I

    .line 232
    .line 233
    new-instance v6, Lׅ/hc0;

    .line 234
    .line 235
    const/4 v11, 0x0

    .line 236
    const/4 v10, 0x0

    .line 237
    invoke-direct/range {v6 .. v11}, Lׅ/hc0;-><init>(ILׅ/ac0;ZZLokhttp3/Headers;)V

    .line 238
    .line 239
    .line 240
    if-eqz v0, :cond_8

    .line 241
    .line 242
    iget-wide v10, v8, Lׅ/ac0;->b:J

    .line 243
    .line 244
    iget-wide v12, v8, Lׅ/ac0;->d:J

    .line 245
    .line 246
    cmp-long v0, v10, v12

    .line 247
    .line 248
    if-gez v0, :cond_8

    .line 249
    .line 250
    iget-wide v10, v6, Lׅ/hc0;->x:J

    .line 251
    .line 252
    iget-wide v12, v6, Lׅ/hc0;->y:J

    .line 253
    .line 254
    cmp-long v0, v10, v12

    .line 255
    .line 256
    if-ltz v0, :cond_9

    .line 257
    .line 258
    :cond_8
    const/4 v1, 0x1

    .line 259
    :cond_9
    invoke-virtual {v6}, Lׅ/hc0;->x()Z

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    if-eqz v0, :cond_a

    .line 264
    .line 265
    iget-object v0, v8, Lׅ/ac0;->A:Ljava/util/LinkedHashMap;

    .line 266
    .line 267
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    invoke-interface {v0, v2, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 272
    .line 273
    .line 274
    :cond_a
    :try_start_2
    monitor-exit v8

    .line 275
    iget-object v0, v8, Lׅ/ac0;->f:Lׅ/ic0;

    .line 276
    .line 277
    invoke-virtual {v0, v9, v7, v4}, Lׅ/ic0;->х(ZILjava/util/ArrayList;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 278
    .line 279
    .line 280
    monitor-exit p1

    .line 281
    if-eqz v1, :cond_b

    .line 282
    .line 283
    iget-object p1, v8, Lׅ/ac0;->f:Lׅ/ic0;

    .line 284
    .line 285
    invoke-virtual {p1}, Lׅ/ic0;->flush()V

    .line 286
    .line 287
    .line 288
    :cond_b
    iput-object v6, p0, Lׅ/bc0;->A:Lׅ/hc0;

    .line 289
    .line 290
    iget-boolean p1, p0, Lׅ/bc0;->Х:Z

    .line 291
    .line 292
    if-nez p1, :cond_c

    .line 293
    .line 294
    iget-object p1, p0, Lׅ/bc0;->A:Lׅ/hc0;

    .line 295
    .line 296
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    iget-object p1, p1, Lׅ/hc0;->р:Lׅ/gc0;

    .line 300
    .line 301
    iget-object v0, p0, Lׅ/bc0;->B:Lׅ/fa1;

    .line 302
    .line 303
    iget v0, v0, Lׅ/fa1;->X:I

    .line 304
    .line 305
    int-to-long v0, v0

    .line 306
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 307
    .line 308
    invoke-virtual {p1, v0, v1, v2}, Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;

    .line 309
    .line 310
    .line 311
    iget-object p1, p0, Lׅ/bc0;->A:Lׅ/hc0;

    .line 312
    .line 313
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    iget-object p1, p1, Lׅ/hc0;->p:Lׅ/gc0;

    .line 317
    .line 318
    iget-object v0, p0, Lׅ/bc0;->B:Lׅ/fa1;

    .line 319
    .line 320
    iget v0, v0, Lׅ/fa1;->x:I

    .line 321
    .line 322
    int-to-long v0, v0

    .line 323
    invoke-virtual {p1, v0, v1, v2}, Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;

    .line 324
    .line 325
    .line 326
    return-void

    .line 327
    :cond_c
    iget-object p1, p0, Lׅ/bc0;->A:Lׅ/hc0;

    .line 328
    .line 329
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    sget-object v0, Lׅ/i00;->Р:Lׅ/i00;

    .line 333
    .line 334
    invoke-virtual {p1, v0}, Lׅ/hc0;->х(Lׅ/i00;)V

    .line 335
    .line 336
    .line 337
    new-instance p1, Ljava/io/IOException;

    .line 338
    .line 339
    const-string v0, "Canceled"

    .line 340
    .line 341
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    throw p1

    .line 345
    :catchall_1
    move-exception v0

    .line 346
    goto :goto_4

    .line 347
    :cond_d
    :try_start_3
    new-instance v0, Lׅ/wn;

    .line 348
    .line 349
    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    .line 350
    .line 351
    .line 352
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 353
    :goto_3
    :try_start_4
    monitor-exit v8

    .line 354
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 355
    :goto_4
    monitor-exit p1

    .line 356
    throw v0
.end method

.method public final В()Lokhttp3/Headers;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/bc0;->A:Lׅ/hc0;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v1, v0, Lׅ/hc0;->Р:Lׅ/fc0;

    .line 8
    .line 9
    iget-boolean v2, v1, Lׅ/fc0;->A:Z

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    iget-object v1, v1, Lׅ/fc0;->X:Lokio/Buffer;

    .line 14
    .line 15
    invoke-virtual {v1}, Lokio/Buffer;->exhausted()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iget-object v1, v0, Lׅ/hc0;->Р:Lׅ/fc0;

    .line 22
    .line 23
    iget-object v1, v1, Lׅ/fc0;->x:Lokio/Buffer;

    .line 24
    .line 25
    invoke-virtual {v1}, Lokio/Buffer;->exhausted()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    iget-object v1, v0, Lׅ/hc0;->Р:Lׅ/fc0;

    .line 32
    .line 33
    iget-object v1, v1, Lׅ/fc0;->y:Lokhttp3/Headers;

    .line 34
    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    sget-object v1, Lokhttp3/Headers;->EMPTY:Lokhttp3/Headers;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v1

    .line 41
    goto :goto_2

    .line 42
    :cond_0
    :goto_0
    monitor-exit v0

    .line 43
    return-object v1

    .line 44
    :cond_1
    :try_start_1
    invoke-virtual {v0}, Lׅ/hc0;->Х()Lׅ/i00;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    iget-object v1, v0, Lׅ/hc0;->O:Ljava/io/IOException;

    .line 51
    .line 52
    if-eqz v1, :cond_2

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    new-instance v1, Lׅ/ux1;

    .line 56
    .line 57
    invoke-virtual {v0}, Lׅ/hc0;->Х()Lׅ/i00;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    invoke-direct {v1, v2}, Lׅ/ux1;-><init>(Lׅ/i00;)V

    .line 65
    .line 66
    .line 67
    :goto_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    :cond_3
    monitor-exit v0

    .line 69
    const/4 v0, 0x0

    .line 70
    return-object v0

    .line 71
    :goto_2
    monitor-exit v0

    .line 72
    throw v1
.end method

.method public final К(Z)Lokhttp3/Response$Builder;
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/bc0;->A:Lׅ/hc0;

    .line 2
    .line 3
    if-eqz v0, :cond_f

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :cond_0
    :goto_0
    :try_start_0
    iget-object v1, v0, Lׅ/hc0;->K:Ljava/util/ArrayDeque;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_7

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/hc0;->Х()Lׅ/i00;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-nez v1, :cond_7

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    if-nez p1, :cond_3

    .line 23
    .line 24
    iget-object v3, v0, Lׅ/hc0;->A:Lׅ/ac0;

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iget-object v3, v0, Lׅ/hc0;->P:Lׅ/ec0;

    .line 30
    .line 31
    iget-boolean v4, v3, Lׅ/ec0;->X:Z

    .line 32
    .line 33
    if-nez v4, :cond_2

    .line 34
    .line 35
    iget-boolean v3, v3, Lׅ/ec0;->B:Z

    .line 36
    .line 37
    if-eqz v3, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v3, 0x0

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    :goto_1
    const/4 v3, 0x1

    .line 43
    :goto_2
    if-eqz v3, :cond_4

    .line 44
    .line 45
    :cond_3
    const/4 v2, 0x1

    .line 46
    :cond_4
    if-eqz v2, :cond_5

    .line 47
    .line 48
    iget-object v1, v0, Lׅ/hc0;->р:Lׅ/gc0;

    .line 49
    .line 50
    invoke-virtual {v1}, Lokio/AsyncTimeout;->enter()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    goto :goto_3

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    goto/16 :goto_8

    .line 56
    .line 57
    :cond_5
    :goto_3
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 58
    .line 59
    .line 60
    if-eqz v2, :cond_0

    .line 61
    .line 62
    :try_start_2
    iget-object v1, v0, Lׅ/hc0;->р:Lׅ/gc0;

    .line 63
    .line 64
    invoke-virtual {v1}, Lׅ/gc0;->А()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :catchall_1
    move-exception p1

    .line 69
    goto :goto_4

    .line 70
    :catch_0
    :try_start_3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    .line 75
    .line 76
    .line 77
    new-instance p1, Ljava/io/InterruptedIOException;

    .line 78
    .line 79
    invoke-direct {p1}, Ljava/io/InterruptedIOException;-><init>()V

    .line 80
    .line 81
    .line 82
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 83
    :goto_4
    if-eqz v2, :cond_6

    .line 84
    .line 85
    :try_start_4
    iget-object v1, v0, Lׅ/hc0;->р:Lׅ/gc0;

    .line 86
    .line 87
    invoke-virtual {v1}, Lׅ/gc0;->А()V

    .line 88
    .line 89
    .line 90
    :cond_6
    throw p1

    .line 91
    :cond_7
    iget-object v1, v0, Lׅ/hc0;->K:Ljava/util/ArrayDeque;

    .line 92
    .line 93
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_d

    .line 98
    .line 99
    iget-object v1, v0, Lׅ/hc0;->K:Ljava/util/ArrayDeque;

    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    check-cast v1, Lokhttp3/Headers;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 106
    .line 107
    monitor-exit v0

    .line 108
    iget-object v0, p0, Lׅ/bc0;->х:Lokhttp3/Protocol;

    .line 109
    .line 110
    const-string v3, "protocol"

    .line 111
    .line 112
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    new-instance v3, Lokhttp3/Headers$Builder;

    .line 116
    .line 117
    invoke-direct {v3}, Lokhttp3/Headers$Builder;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1}, Lokhttp3/Headers;->size()I

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    const/4 v5, 0x0

    .line 125
    move-object v6, v5

    .line 126
    :goto_5
    if-ge v2, v4, :cond_a

    .line 127
    .line 128
    invoke-virtual {v1, v2}, Lokhttp3/Headers;->name(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    invoke-virtual {v1, v2}, Lokhttp3/Headers;->value(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v8

    .line 136
    const-string v9, ":status"

    .line 137
    .line 138
    invoke-static {v7, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v9

    .line 142
    if-eqz v9, :cond_8

    .line 143
    .line 144
    new-instance v6, Ljava/lang/StringBuilder;

    .line 145
    .line 146
    const-string v7, "HTTP/1.1 "

    .line 147
    .line 148
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    invoke-static {v6}, Lׅ/yn1;->e(Ljava/lang/String;)Lׅ/c7;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    goto :goto_6

    .line 163
    :cond_8
    sget-object v9, Lׅ/bc0;->x:Ljava/util/List;

    .line 164
    .line 165
    invoke-interface {v9, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v9

    .line 169
    if-nez v9, :cond_9

    .line 170
    .line 171
    invoke-virtual {v3, v7, v8}, Lokhttp3/Headers$Builder;->addLenient$okhttp(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Headers$Builder;

    .line 172
    .line 173
    .line 174
    :cond_9
    :goto_6
    add-int/lit8 v2, v2, 0x1

    .line 175
    .line 176
    goto :goto_5

    .line 177
    :cond_a
    if-eqz v6, :cond_c

    .line 178
    .line 179
    new-instance v1, Lokhttp3/Response$Builder;

    .line 180
    .line 181
    invoke-direct {v1}, Lokhttp3/Response$Builder;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1, v0}, Lokhttp3/Response$Builder;->protocol(Lokhttp3/Protocol;)Lokhttp3/Response$Builder;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    iget v1, v6, Lׅ/c7;->B:I

    .line 189
    .line 190
    invoke-virtual {v0, v1}, Lokhttp3/Response$Builder;->code(I)Lokhttp3/Response$Builder;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    iget-object v1, v6, Lׅ/c7;->A:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast v1, Ljava/lang/String;

    .line 197
    .line 198
    invoke-virtual {v0, v1}, Lokhttp3/Response$Builder;->message(Ljava/lang/String;)Lokhttp3/Response$Builder;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {v3}, Lokhttp3/Headers$Builder;->build()Lokhttp3/Headers;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-virtual {v0, v1}, Lokhttp3/Response$Builder;->headers(Lokhttp3/Headers;)Lokhttp3/Response$Builder;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    if-eqz p1, :cond_b

    .line 211
    .line 212
    invoke-virtual {v0}, Lokhttp3/Response$Builder;->getCode$okhttp()I

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    const/16 v1, 0x64

    .line 217
    .line 218
    if-ne p1, v1, :cond_b

    .line 219
    .line 220
    return-object v5

    .line 221
    :cond_b
    return-object v0

    .line 222
    :cond_c
    new-instance p1, Ljava/net/ProtocolException;

    .line 223
    .line 224
    const-string v0, "Expected \':status\' header not present"

    .line 225
    .line 226
    invoke-direct {p1, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    throw p1

    .line 230
    :cond_d
    :try_start_5
    iget-object p1, v0, Lׅ/hc0;->O:Ljava/io/IOException;

    .line 231
    .line 232
    if-eqz p1, :cond_e

    .line 233
    .line 234
    goto :goto_7

    .line 235
    :cond_e
    new-instance p1, Lׅ/ux1;

    .line 236
    .line 237
    invoke-virtual {v0}, Lׅ/hc0;->Х()Lׅ/i00;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    invoke-direct {p1, v1}, Lׅ/ux1;-><init>(Lׅ/i00;)V

    .line 245
    .line 246
    .line 247
    :goto_7
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 248
    :goto_8
    monitor-exit v0

    .line 249
    throw p1

    .line 250
    :cond_f
    new-instance p1, Ljava/io/IOException;

    .line 251
    .line 252
    const-string v0, "stream wasn\'t created"

    .line 253
    .line 254
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    throw p1
.end method

.method public final Х()Lokio/Socket;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/bc0;->A:Lׅ/hc0;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final у(Lokhttp3/Request;J)Lokio/Sink;
    .locals 0

    .line 1
    const-string p2, "request"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/bc0;->A:Lׅ/hc0;

    .line 7
    .line 8
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p1, Lׅ/hc0;->P:Lׅ/ec0;

    .line 12
    .line 13
    return-object p1
.end method

.method public final х()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/bc0;->А:Lׅ/ac0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ac0;->f:Lׅ/ic0;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/ic0;->flush()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
