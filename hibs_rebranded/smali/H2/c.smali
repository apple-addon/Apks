.class public LH2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/g;


# static fields
.field public static final c:Z

.field public static d:I = 0xbb8

.field public static e:I = 0x1000


# instance fields
.field public final a:LH2/i;

.field public final b:LH2/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-boolean v0, LG2/u;->b:Z

    .line 2
    .line 3
    sput-boolean v0, LH2/c;->c:Z

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(LH2/i;)V
    .locals 2

    .line 1
    new-instance v0, LH2/d;

    sget v1, LH2/c;->e:I

    invoke-direct {v0, v1}, LH2/d;-><init>(I)V

    invoke-direct {p0, p1, v0}, LH2/c;-><init>(LH2/i;LH2/d;)V

    return-void
.end method

.method public constructor <init>(LH2/i;LH2/d;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LH2/c;->a:LH2/i;

    .line 4
    iput-object p2, p0, LH2/c;->b:LH2/d;

    return-void
.end method

.method public static c(Ljava/lang/String;LG2/m;LG2/t;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LG2/m<",
            "*>;",
            "LG2/t;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG2/t;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    invoke-virtual {p1}, LG2/m;->getRetryPolicy()LG2/q;

    .line 5
    .line 6
    .line 7
    move-result-object v3

    .line 8
    invoke-virtual {p1}, LG2/m;->getTimeoutMs()I

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    :try_start_0
    invoke-interface {v3, p2}, LG2/q;->b(LG2/t;)V
    :try_end_0
    .catch LG2/t; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    new-array v2, v2, [Ljava/lang/Object;

    .line 20
    .line 21
    aput-object p0, v2, v1

    .line 22
    .line 23
    aput-object p2, v2, v0

    .line 24
    .line 25
    const-string p0, "%s-retry [timeout=%s]"

    .line 26
    .line 27
    invoke-static {p0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p1, p0}, LG2/m;->addMarker(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catch_0
    move-exception p2

    .line 36
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    new-array v2, v2, [Ljava/lang/Object;

    .line 41
    .line 42
    aput-object p0, v2, v1

    .line 43
    .line 44
    aput-object v3, v2, v0

    .line 45
    .line 46
    const-string p0, "%s-timeout-giveup [timeout=%s]"

    .line 47
    .line 48
    invoke-static {p0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p1, p0}, LG2/m;->addMarker(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p2
.end method

.method public static d([Lorg/apache/http/Header;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lorg/apache/http/Header;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/TreeMap;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/String;->CASE_INSENSITIVE_ORDER:Ljava/util/Comparator;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/TreeMap;-><init>(Ljava/util/Comparator;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    array-length v2, p0

    .line 10
    if-ge v1, v2, :cond_0

    .line 11
    .line 12
    aget-object v2, p0, v1

    .line 13
    .line 14
    invoke-interface {v2}, Lorg/apache/http/Header;->getName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    aget-object v3, p0, v1

    .line 19
    .line 20
    invoke-interface {v3}, Lorg/apache/http/Header;->getValue()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-object v0
.end method


# virtual methods
.method public a(LG2/m;)LG2/j;
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG2/m<",
            "*>;)",
            "LG2/j;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG2/t;
        }
    .end annotation

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    const/4 v10, 0x2

    .line 6
    const/4 v11, 0x0

    .line 7
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 8
    .line 9
    .line 10
    move-result-wide v12

    .line 11
    :goto_0
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/16 v14, 0x12e

    .line 16
    .line 17
    const/16 v15, 0x12d

    .line 18
    .line 19
    const/4 v6, 0x0

    .line 20
    :try_start_0
    new-instance v0, Ljava/util/HashMap;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual/range {p1 .. p1}, LG2/m;->getCacheEntry()LG2/c$a;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v7, v0, v2}, LH2/c;->b(Ljava/util/Map;LG2/c$a;)V

    .line 30
    .line 31
    .line 32
    iget-object v2, v7, LH2/c;->a:LH2/i;

    .line 33
    .line 34
    invoke-interface {v2, v8, v0}, LH2/i;->a(LG2/m;Ljava/util/Map;)Lorg/apache/http/HttpResponse;

    .line 35
    .line 36
    .line 37
    move-result-object v16
    :try_end_0
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Lorg/apache/http/conn/ConnectTimeoutException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_8

    .line 38
    :try_start_1
    invoke-interface/range {v16 .. v16}, Lorg/apache/http/HttpResponse;->getStatusLine()Lorg/apache/http/StatusLine;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0}, Lorg/apache/http/StatusLine;->getStatusCode()I

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    invoke-interface/range {v16 .. v16}, Lorg/apache/http/HttpMessage;->getAllHeaders()[Lorg/apache/http/Header;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-static {v2}, LH2/c;->d([Lorg/apache/http/Header;)Ljava/util/Map;

    .line 51
    .line 52
    .line 53
    move-result-object v4
    :try_end_1
    .catch Ljava/net/SocketTimeoutException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Lorg/apache/http/conn/ConnectTimeoutException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_7

    .line 54
    const/16 v1, 0x130

    .line 55
    .line 56
    if-ne v5, v1, :cond_1

    .line 57
    .line 58
    :try_start_2
    invoke-virtual/range {p1 .. p1}, LG2/m;->getCacheEntry()LG2/c$a;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-nez v0, :cond_0

    .line 63
    .line 64
    new-instance v0, LG2/j;

    .line 65
    .line 66
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 67
    .line 68
    .line 69
    move-result-wide v1

    .line 70
    sub-long v22, v1, v12

    .line 71
    .line 72
    const/16 v18, 0x130

    .line 73
    .line 74
    const/16 v19, 0x0

    .line 75
    .line 76
    const/16 v21, 0x1

    .line 77
    .line 78
    move-object/from16 v17, v0

    .line 79
    .line 80
    move-object/from16 v20, v4

    .line 81
    .line 82
    invoke-direct/range {v17 .. v23}, LG2/j;-><init>(I[BLjava/util/Map;ZJ)V

    .line 83
    .line 84
    .line 85
    return-object v0

    .line 86
    :catch_0
    move-exception v0

    .line 87
    move-object/from16 v20, v4

    .line 88
    .line 89
    move-object/from16 v19, v6

    .line 90
    .line 91
    move-object/from16 v6, v16

    .line 92
    .line 93
    goto/16 :goto_5

    .line 94
    .line 95
    :catch_1
    move-exception v0

    .line 96
    goto/16 :goto_a

    .line 97
    .line 98
    :catch_2
    const/4 v1, 0x1

    .line 99
    goto/16 :goto_b

    .line 100
    .line 101
    :catch_3
    const/4 v1, 0x1

    .line 102
    goto/16 :goto_c

    .line 103
    .line 104
    :cond_0
    iget-object v1, v0, LG2/c$a;->f:Ljava/util/Map;

    .line 105
    .line 106
    invoke-interface {v1, v4}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 107
    .line 108
    .line 109
    new-instance v1, LG2/j;

    .line 110
    .line 111
    iget-object v2, v0, LG2/c$a;->a:[B

    .line 112
    .line 113
    iget-object v0, v0, LG2/c$a;->f:Ljava/util/Map;

    .line 114
    .line 115
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 116
    .line 117
    .line 118
    move-result-wide v17

    .line 119
    sub-long v22, v17, v12

    .line 120
    .line 121
    const/16 v18, 0x130

    .line 122
    .line 123
    const/16 v21, 0x1

    .line 124
    .line 125
    move-object/from16 v17, v1

    .line 126
    .line 127
    move-object/from16 v19, v2

    .line 128
    .line 129
    move-object/from16 v20, v0

    .line 130
    .line 131
    invoke-direct/range {v17 .. v23}, LG2/j;-><init>(I[BLjava/util/Map;ZJ)V
    :try_end_2
    .catch Ljava/net/SocketTimeoutException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Lorg/apache/http/conn/ConnectTimeoutException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/net/MalformedURLException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 132
    .line 133
    .line 134
    return-object v1

    .line 135
    :cond_1
    if-eq v5, v15, :cond_2

    .line 136
    .line 137
    if-ne v5, v14, :cond_3

    .line 138
    .line 139
    :cond_2
    :try_start_3
    const-string v1, "Location"

    .line 140
    .line 141
    invoke-interface {v4, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    check-cast v1, Ljava/lang/String;

    .line 146
    .line 147
    invoke-virtual {v8, v1}, LG2/m;->setRedirectUrl(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :cond_3
    invoke-interface/range {v16 .. v16}, Lorg/apache/http/HttpResponse;->getEntity()Lorg/apache/http/HttpEntity;

    .line 151
    .line 152
    .line 153
    move-result-object v1
    :try_end_3
    .catch Ljava/net/SocketTimeoutException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Lorg/apache/http/conn/ConnectTimeoutException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/net/MalformedURLException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_6

    .line 154
    if-eqz v1, :cond_4

    .line 155
    .line 156
    :try_start_4
    invoke-interface/range {v16 .. v16}, Lorg/apache/http/HttpResponse;->getEntity()Lorg/apache/http/HttpEntity;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-virtual {v7, v1}, LH2/c;->e(Lorg/apache/http/HttpEntity;)[B

    .line 161
    .line 162
    .line 163
    move-result-object v1
    :try_end_4
    .catch Ljava/net/SocketTimeoutException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Lorg/apache/http/conn/ConnectTimeoutException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/net/MalformedURLException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 164
    :goto_1
    move-object/from16 v24, v1

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_4
    :try_start_5
    new-array v1, v11, [B
    :try_end_5
    .catch Ljava/net/SocketTimeoutException; {:try_start_5 .. :try_end_5} :catch_3
    .catch Lorg/apache/http/conn/ConnectTimeoutException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/net/MalformedURLException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_6

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :goto_2
    :try_start_6
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 171
    .line 172
    .line 173
    move-result-wide v1
    :try_end_6
    .catch Ljava/net/SocketTimeoutException; {:try_start_6 .. :try_end_6} :catch_3
    .catch Lorg/apache/http/conn/ConnectTimeoutException; {:try_start_6 .. :try_end_6} :catch_2
    .catch Ljava/net/MalformedURLException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_5

    .line 174
    sub-long v2, v1, v12

    .line 175
    .line 176
    move-object/from16 v1, p0

    .line 177
    .line 178
    move-object/from16 v25, v4

    .line 179
    .line 180
    move-object/from16 v4, p1

    .line 181
    .line 182
    move v9, v5

    .line 183
    move-object/from16 v5, v24

    .line 184
    .line 185
    move-object v6, v0

    .line 186
    :try_start_7
    invoke-virtual/range {v1 .. v6}, LH2/c;->g(JLG2/m;[BLorg/apache/http/StatusLine;)V

    .line 187
    .line 188
    .line 189
    const/16 v0, 0xc8

    .line 190
    .line 191
    if-lt v9, v0, :cond_5

    .line 192
    .line 193
    const/16 v0, 0x12b

    .line 194
    .line 195
    if-gt v9, v0, :cond_5

    .line 196
    .line 197
    new-instance v0, LG2/j;

    .line 198
    .line 199
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 200
    .line 201
    .line 202
    move-result-wide v1

    .line 203
    sub-long v22, v1, v12

    .line 204
    .line 205
    const/16 v21, 0x0

    .line 206
    .line 207
    move-object/from16 v17, v0

    .line 208
    .line 209
    move/from16 v18, v9

    .line 210
    .line 211
    move-object/from16 v19, v24

    .line 212
    .line 213
    move-object/from16 v20, v25

    .line 214
    .line 215
    invoke-direct/range {v17 .. v23}, LG2/j;-><init>(I[BLjava/util/Map;ZJ)V

    .line 216
    .line 217
    .line 218
    return-object v0

    .line 219
    :catch_4
    move-exception v0

    .line 220
    :goto_3
    move-object/from16 v6, v16

    .line 221
    .line 222
    move-object/from16 v19, v24

    .line 223
    .line 224
    move-object/from16 v20, v25

    .line 225
    .line 226
    goto :goto_5

    .line 227
    :cond_5
    new-instance v0, Ljava/io/IOException;

    .line 228
    .line 229
    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    .line 230
    .line 231
    .line 232
    throw v0
    :try_end_7
    .catch Ljava/net/SocketTimeoutException; {:try_start_7 .. :try_end_7} :catch_3
    .catch Lorg/apache/http/conn/ConnectTimeoutException; {:try_start_7 .. :try_end_7} :catch_2
    .catch Ljava/net/MalformedURLException; {:try_start_7 .. :try_end_7} :catch_1
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4

    .line 233
    :catch_5
    move-exception v0

    .line 234
    move-object/from16 v25, v4

    .line 235
    .line 236
    goto :goto_3

    .line 237
    :catch_6
    move-exception v0

    .line 238
    move-object/from16 v25, v4

    .line 239
    .line 240
    move-object/from16 v6, v16

    .line 241
    .line 242
    move-object/from16 v20, v25

    .line 243
    .line 244
    :goto_4
    const/16 v19, 0x0

    .line 245
    .line 246
    goto :goto_5

    .line 247
    :catch_7
    move-exception v0

    .line 248
    move-object/from16 v20, v1

    .line 249
    .line 250
    move-object/from16 v6, v16

    .line 251
    .line 252
    goto :goto_4

    .line 253
    :catch_8
    move-exception v0

    .line 254
    move-object/from16 v20, v1

    .line 255
    .line 256
    const/4 v6, 0x0

    .line 257
    goto :goto_4

    .line 258
    :goto_5
    if-eqz v6, :cond_d

    .line 259
    .line 260
    invoke-interface {v6}, Lorg/apache/http/HttpResponse;->getStatusLine()Lorg/apache/http/StatusLine;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    invoke-interface {v0}, Lorg/apache/http/StatusLine;->getStatusCode()I

    .line 265
    .line 266
    .line 267
    move-result v0

    .line 268
    if-eq v0, v15, :cond_6

    .line 269
    .line 270
    if-ne v0, v14, :cond_7

    .line 271
    .line 272
    :cond_6
    const/4 v1, 0x1

    .line 273
    goto :goto_6

    .line 274
    :cond_7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-virtual/range {p1 .. p1}, LG2/m;->getUrl()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v2

    .line 282
    new-array v3, v10, [Ljava/lang/Object;

    .line 283
    .line 284
    aput-object v1, v3, v11

    .line 285
    .line 286
    const/4 v1, 0x1

    .line 287
    aput-object v2, v3, v1

    .line 288
    .line 289
    const-string v2, "Unexpected response code %d for %s"

    .line 290
    .line 291
    invoke-static {v2, v3}, LG2/u;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    goto :goto_7

    .line 295
    :goto_6
    invoke-virtual/range {p1 .. p1}, LG2/m;->getOriginUrl()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    invoke-virtual/range {p1 .. p1}, LG2/m;->getUrl()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v3

    .line 303
    new-array v4, v10, [Ljava/lang/Object;

    .line 304
    .line 305
    aput-object v2, v4, v11

    .line 306
    .line 307
    aput-object v3, v4, v1

    .line 308
    .line 309
    const-string v2, "Request at %s has been redirected to %s"

    .line 310
    .line 311
    invoke-static {v2, v4}, LG2/u;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    :goto_7
    if-eqz v19, :cond_c

    .line 315
    .line 316
    new-instance v2, LG2/j;

    .line 317
    .line 318
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 319
    .line 320
    .line 321
    move-result-wide v3

    .line 322
    sub-long v22, v3, v12

    .line 323
    .line 324
    const/16 v21, 0x0

    .line 325
    .line 326
    move-object/from16 v17, v2

    .line 327
    .line 328
    move/from16 v18, v0

    .line 329
    .line 330
    invoke-direct/range {v17 .. v23}, LG2/j;-><init>(I[BLjava/util/Map;ZJ)V

    .line 331
    .line 332
    .line 333
    const/16 v3, 0x191

    .line 334
    .line 335
    if-eq v0, v3, :cond_b

    .line 336
    .line 337
    const/16 v3, 0x193

    .line 338
    .line 339
    if-ne v0, v3, :cond_8

    .line 340
    .line 341
    goto :goto_9

    .line 342
    :cond_8
    if-eq v0, v15, :cond_a

    .line 343
    .line 344
    if-ne v0, v14, :cond_9

    .line 345
    .line 346
    goto :goto_8

    .line 347
    :cond_9
    new-instance v0, LG2/r;

    .line 348
    .line 349
    invoke-direct {v0, v2}, LG2/r;-><init>(LG2/j;)V

    .line 350
    .line 351
    .line 352
    throw v0

    .line 353
    :cond_a
    :goto_8
    new-instance v0, LG2/a;

    .line 354
    .line 355
    invoke-direct {v0, v2}, LG2/a;-><init>(LG2/j;)V

    .line 356
    .line 357
    .line 358
    const-string v2, "redirect"

    .line 359
    .line 360
    invoke-static {v2, v8, v0}, LH2/c;->c(Ljava/lang/String;LG2/m;LG2/t;)V

    .line 361
    .line 362
    .line 363
    goto/16 :goto_0

    .line 364
    .line 365
    :cond_b
    :goto_9
    new-instance v0, LG2/a;

    .line 366
    .line 367
    invoke-direct {v0, v2}, LG2/a;-><init>(LG2/j;)V

    .line 368
    .line 369
    .line 370
    const-string v2, "auth"

    .line 371
    .line 372
    invoke-static {v2, v8, v0}, LH2/c;->c(Ljava/lang/String;LG2/m;LG2/t;)V

    .line 373
    .line 374
    .line 375
    goto/16 :goto_0

    .line 376
    .line 377
    :cond_c
    new-instance v0, LG2/i;

    .line 378
    .line 379
    const/4 v1, 0x0

    .line 380
    invoke-direct {v0, v1}, LG2/i;-><init>(LG2/j;)V

    .line 381
    .line 382
    .line 383
    throw v0

    .line 384
    :cond_d
    new-instance v1, LG2/k;

    .line 385
    .line 386
    invoke-direct {v1, v0}, LG2/k;-><init>(Ljava/lang/Throwable;)V

    .line 387
    .line 388
    .line 389
    throw v1

    .line 390
    :goto_a
    new-instance v1, Ljava/lang/RuntimeException;

    .line 391
    .line 392
    new-instance v2, Ljava/lang/StringBuilder;

    .line 393
    .line 394
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 395
    .line 396
    .line 397
    const-string v3, "Bad URL "

    .line 398
    .line 399
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    invoke-virtual/range {p1 .. p1}, LG2/m;->getUrl()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v3

    .line 406
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v2

    .line 413
    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 414
    .line 415
    .line 416
    throw v1

    .line 417
    :goto_b
    new-instance v0, LG2/s;

    .line 418
    .line 419
    invoke-direct {v0}, LG2/s;-><init>()V

    .line 420
    .line 421
    .line 422
    const-string v2, "connection"

    .line 423
    .line 424
    invoke-static {v2, v8, v0}, LH2/c;->c(Ljava/lang/String;LG2/m;LG2/t;)V

    .line 425
    .line 426
    .line 427
    goto/16 :goto_0

    .line 428
    .line 429
    :goto_c
    new-instance v0, LG2/s;

    .line 430
    .line 431
    invoke-direct {v0}, LG2/s;-><init>()V

    .line 432
    .line 433
    .line 434
    const-string v2, "socket"

    .line 435
    .line 436
    invoke-static {v2, v8, v0}, LH2/c;->c(Ljava/lang/String;LG2/m;LG2/t;)V

    .line 437
    .line 438
    .line 439
    goto/16 :goto_0
.end method

.method public final b(Ljava/util/Map;LG2/c$a;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LG2/c$a;",
            ")V"
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p2, LG2/c$a;->b:Ljava/lang/String;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    const-string v1, "If-None-Match"

    .line 9
    .line 10
    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    :cond_1
    iget-wide v0, p2, LG2/c$a;->c:J

    .line 14
    .line 15
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    cmp-long v4, v0, v2

    .line 18
    .line 19
    if-lez v4, :cond_2

    .line 20
    .line 21
    new-instance v0, Ljava/util/Date;

    .line 22
    .line 23
    iget-wide v1, p2, LG2/c$a;->c:J

    .line 24
    .line 25
    invoke-direct {v0, v1, v2}, Ljava/util/Date;-><init>(J)V

    .line 26
    .line 27
    .line 28
    const-string p2, "If-Modified-Since"

    .line 29
    .line 30
    invoke-static {v0}, Lorg/apache/http/impl/cookie/DateUtils;->formatDate(Ljava/util/Date;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {p1, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_2
    return-void
.end method

.method public final e(Lorg/apache/http/HttpEntity;)[B
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            LG2/r;
        }
    .end annotation

    .line 1
    const-string v0, "Error occured when calling consumingContent"

    .line 2
    .line 3
    new-instance v1, LH2/q;

    .line 4
    .line 5
    iget-object v2, p0, LH2/c;->b:LH2/d;

    .line 6
    .line 7
    invoke-interface {p1}, Lorg/apache/http/HttpEntity;->getContentLength()J

    .line 8
    .line 9
    .line 10
    move-result-wide v3

    .line 11
    long-to-int v4, v3

    .line 12
    invoke-direct {v1, v2, v4}, LH2/q;-><init>(LH2/d;I)V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    :try_start_0
    invoke-interface {p1}, Lorg/apache/http/HttpEntity;->getContent()Ljava/io/InputStream;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    iget-object v5, p0, LH2/c;->b:LH2/d;

    .line 24
    .line 25
    const/16 v6, 0x400

    .line 26
    .line 27
    invoke-virtual {v5, v6}, LH2/d;->a(I)[B

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    :goto_0
    invoke-virtual {v4, v3}, Ljava/io/InputStream;->read([B)I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    const/4 v6, -0x1

    .line 36
    if-eq v5, v6, :cond_0

    .line 37
    .line 38
    invoke-virtual {v1, v3, v2, v5}, LH2/q;->write([BII)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v4

    .line 43
    goto :goto_2

    .line 44
    :cond_0
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 45
    .line 46
    .line 47
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    :try_start_1
    invoke-interface {p1}, Lorg/apache/http/HttpEntity;->consumeContent()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :catch_0
    new-array p1, v2, [Ljava/lang/Object;

    .line 53
    .line 54
    invoke-static {v0, p1}, LG2/u;->f(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :goto_1
    iget-object p1, p0, LH2/c;->b:LH2/d;

    .line 58
    .line 59
    invoke-virtual {p1, v3}, LH2/d;->b([B)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, LH2/q;->close()V

    .line 63
    .line 64
    .line 65
    return-object v4

    .line 66
    :cond_1
    :try_start_2
    new-instance v4, LG2/r;

    .line 67
    .line 68
    invoke-direct {v4}, LG2/r;-><init>()V

    .line 69
    .line 70
    .line 71
    throw v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 72
    :goto_2
    :try_start_3
    invoke-interface {p1}, Lorg/apache/http/HttpEntity;->consumeContent()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 73
    .line 74
    .line 75
    goto :goto_3

    .line 76
    :catch_1
    new-array p1, v2, [Ljava/lang/Object;

    .line 77
    .line 78
    invoke-static {v0, p1}, LG2/u;->f(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :goto_3
    iget-object p1, p0, LH2/c;->b:LH2/d;

    .line 82
    .line 83
    invoke-virtual {p1, v3}, LH2/d;->b([B)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1}, LH2/q;->close()V

    .line 87
    .line 88
    .line 89
    throw v4
.end method

.method public f(Ljava/lang/String;Ljava/lang/String;J)V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sub-long/2addr v0, p3

    .line 6
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    const/4 p4, 0x3

    .line 11
    new-array p4, p4, [Ljava/lang/Object;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    aput-object p1, p4, v0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    aput-object p3, p4, p1

    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    aput-object p2, p4, p1

    .line 21
    .line 22
    const-string p1, "HTTP ERROR(%s) %d ms to fetch %s"

    .line 23
    .line 24
    invoke-static {p1, p4}, LG2/u;->f(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final g(JLG2/m;[BLorg/apache/http/StatusLine;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "LG2/m<",
            "*>;[B",
            "Lorg/apache/http/StatusLine;",
            ")V"
        }
    .end annotation

    .line 1
    sget-boolean v0, LH2/c;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget v0, LH2/c;->d:I

    .line 6
    .line 7
    int-to-long v0, v0

    .line 8
    cmp-long v2, p1, v0

    .line 9
    .line 10
    if-lez v2, :cond_2

    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x5

    .line 13
    new-array v0, v0, [Ljava/lang/Object;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    aput-object p3, v0, v1

    .line 17
    .line 18
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const/4 p2, 0x1

    .line 23
    aput-object p1, v0, p2

    .line 24
    .line 25
    if-eqz p4, :cond_1

    .line 26
    .line 27
    array-length p1, p4

    .line 28
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const-string p1, "null"

    .line 34
    .line 35
    :goto_0
    const/4 p2, 0x2

    .line 36
    aput-object p1, v0, p2

    .line 37
    .line 38
    invoke-interface {p5}, Lorg/apache/http/StatusLine;->getStatusCode()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const/4 p2, 0x3

    .line 47
    aput-object p1, v0, p2

    .line 48
    .line 49
    invoke-virtual {p3}, LG2/m;->getRetryPolicy()LG2/q;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-interface {p1}, LG2/q;->a()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const/4 p2, 0x4

    .line 62
    aput-object p1, v0, p2

    .line 63
    .line 64
    const-string p1, "HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]"

    .line 65
    .line 66
    invoke-static {p1, v0}, LG2/u;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    return-void
.end method
