.class public final LF3/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LF3/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF3/o$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/ArrayList;

.field public final c:LF3/f;

.field public d:LF3/s;

.field public e:LF3/a;

.field public f:LF3/d;

.field public g:LF3/f;

.field public h:LF3/D;

.field public i:LF3/e;

.field public j:LF3/z;

.field public k:LF3/f;


# direct methods
.method public constructor <init>(Landroid/content/Context;LF3/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LF3/o;->a:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iput-object p2, p0, LF3/o;->c:LF3/f;

    .line 14
    .line 15
    new-instance p1, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LF3/o;->b:Ljava/util/ArrayList;

    .line 21
    .line 22
    return-void
.end method

.method public static d(LF3/f;LF3/C;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0, p1}, LF3/f;->a(LF3/C;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method


# virtual methods
.method public final a(LF3/C;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LF3/o;->c:LF3/f;

    .line 5
    .line 6
    invoke-interface {v0, p1}, LF3/f;->a(LF3/C;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LF3/o;->b:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LF3/o;->d:LF3/s;

    .line 15
    .line 16
    invoke-static {v0, p1}, LF3/o;->d(LF3/f;LF3/C;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LF3/o;->e:LF3/a;

    .line 20
    .line 21
    invoke-static {v0, p1}, LF3/o;->d(LF3/f;LF3/C;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LF3/o;->f:LF3/d;

    .line 25
    .line 26
    invoke-static {v0, p1}, LF3/o;->d(LF3/f;LF3/C;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LF3/o;->g:LF3/f;

    .line 30
    .line 31
    invoke-static {v0, p1}, LF3/o;->d(LF3/f;LF3/C;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, LF3/o;->h:LF3/D;

    .line 35
    .line 36
    invoke-static {v0, p1}, LF3/o;->d(LF3/f;LF3/C;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, LF3/o;->i:LF3/e;

    .line 40
    .line 41
    invoke-static {v0, p1}, LF3/o;->d(LF3/f;LF3/C;)V

    .line 42
    .line 43
    .line 44
    iget-object p0, p0, LF3/o;->j:LF3/z;

    .line 45
    .line 46
    invoke-static {p0, p1}, LF3/o;->d(LF3/f;LF3/C;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final b(LF3/n;)J
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/o;->k:LF3/f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v0, v1

    .line 9
    :goto_0
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p1, LF3/n;->a:Landroid/net/Uri;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget v2, LC3/d0;->a:I

    .line 19
    .line 20
    iget-object v2, p1, LF3/n;->a:Landroid/net/Uri;

    .line 21
    .line 22
    invoke-virtual {v2}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    iget-object v5, p0, LF3/o;->a:Landroid/content/Context;

    .line 31
    .line 32
    if-nez v4, :cond_f

    .line 33
    .line 34
    const-string v4, "file"

    .line 35
    .line 36
    invoke-static {v3, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    goto/16 :goto_3

    .line 43
    .line 44
    :cond_1
    const-string v2, "asset"

    .line 45
    .line 46
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    iget-object v0, p0, LF3/o;->e:LF3/a;

    .line 53
    .line 54
    if-nez v0, :cond_2

    .line 55
    .line 56
    new-instance v0, LF3/a;

    .line 57
    .line 58
    invoke-direct {v0, v5}, LF3/a;-><init>(Landroid/content/Context;)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, LF3/o;->e:LF3/a;

    .line 62
    .line 63
    invoke-virtual {p0, v0}, LF3/o;->c(LF3/f;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    iget-object v0, p0, LF3/o;->e:LF3/a;

    .line 67
    .line 68
    iput-object v0, p0, LF3/o;->k:LF3/f;

    .line 69
    .line 70
    goto/16 :goto_4

    .line 71
    .line 72
    :cond_3
    const-string v2, "content"

    .line 73
    .line 74
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_5

    .line 79
    .line 80
    iget-object v0, p0, LF3/o;->f:LF3/d;

    .line 81
    .line 82
    if-nez v0, :cond_4

    .line 83
    .line 84
    new-instance v0, LF3/d;

    .line 85
    .line 86
    invoke-direct {v0, v5}, LF3/d;-><init>(Landroid/content/Context;)V

    .line 87
    .line 88
    .line 89
    iput-object v0, p0, LF3/o;->f:LF3/d;

    .line 90
    .line 91
    invoke-virtual {p0, v0}, LF3/o;->c(LF3/f;)V

    .line 92
    .line 93
    .line 94
    :cond_4
    iget-object v0, p0, LF3/o;->f:LF3/d;

    .line 95
    .line 96
    iput-object v0, p0, LF3/o;->k:LF3/f;

    .line 97
    .line 98
    goto/16 :goto_4

    .line 99
    .line 100
    :cond_5
    const-string v2, "rtmp"

    .line 101
    .line 102
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    iget-object v3, p0, LF3/o;->c:LF3/f;

    .line 107
    .line 108
    if-eqz v2, :cond_7

    .line 109
    .line 110
    iget-object v0, p0, LF3/o;->g:LF3/f;

    .line 111
    .line 112
    if-nez v0, :cond_6

    .line 113
    .line 114
    :try_start_0
    const-string v0, "androidx.media3.datasource.rtmp.RtmpDataSource"

    .line 115
    .line 116
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    new-array v2, v1, [Ljava/lang/Class;

    .line 121
    .line 122
    invoke-virtual {v0, v2}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    new-array v1, v1, [Ljava/lang/Object;

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    check-cast v0, LF3/f;

    .line 133
    .line 134
    iput-object v0, p0, LF3/o;->g:LF3/f;

    .line 135
    .line 136
    invoke-virtual {p0, v0}, LF3/o;->c(LF3/f;)V
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :catch_0
    move-exception p0

    .line 141
    new-instance p1, Ljava/lang/RuntimeException;

    .line 142
    .line 143
    const-string v0, "Error instantiating RTMP extension"

    .line 144
    .line 145
    invoke-direct {p1, v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 146
    .line 147
    .line 148
    throw p1

    .line 149
    :catch_1
    const-string v0, "Attempting to play RTMP stream without depending on the RTMP extension"

    .line 150
    .line 151
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    :goto_1
    iget-object v0, p0, LF3/o;->g:LF3/f;

    .line 155
    .line 156
    if-nez v0, :cond_6

    .line 157
    .line 158
    iput-object v3, p0, LF3/o;->g:LF3/f;

    .line 159
    .line 160
    :cond_6
    iget-object v0, p0, LF3/o;->g:LF3/f;

    .line 161
    .line 162
    iput-object v0, p0, LF3/o;->k:LF3/f;

    .line 163
    .line 164
    goto/16 :goto_4

    .line 165
    .line 166
    :cond_7
    const-string v2, "udp"

    .line 167
    .line 168
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    if-eqz v2, :cond_9

    .line 173
    .line 174
    iget-object v0, p0, LF3/o;->h:LF3/D;

    .line 175
    .line 176
    if-nez v0, :cond_8

    .line 177
    .line 178
    new-instance v0, LF3/D;

    .line 179
    .line 180
    invoke-direct {v0}, LF3/D;-><init>()V

    .line 181
    .line 182
    .line 183
    iput-object v0, p0, LF3/o;->h:LF3/D;

    .line 184
    .line 185
    invoke-virtual {p0, v0}, LF3/o;->c(LF3/f;)V

    .line 186
    .line 187
    .line 188
    :cond_8
    iget-object v0, p0, LF3/o;->h:LF3/D;

    .line 189
    .line 190
    iput-object v0, p0, LF3/o;->k:LF3/f;

    .line 191
    .line 192
    goto/16 :goto_4

    .line 193
    .line 194
    :cond_9
    const-string v2, "data"

    .line 195
    .line 196
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    if-eqz v2, :cond_b

    .line 201
    .line 202
    iget-object v0, p0, LF3/o;->i:LF3/e;

    .line 203
    .line 204
    if-nez v0, :cond_a

    .line 205
    .line 206
    new-instance v0, LF3/e;

    .line 207
    .line 208
    invoke-direct {v0, v1}, LF3/b;-><init>(Z)V

    .line 209
    .line 210
    .line 211
    iput-object v0, p0, LF3/o;->i:LF3/e;

    .line 212
    .line 213
    invoke-virtual {p0, v0}, LF3/o;->c(LF3/f;)V

    .line 214
    .line 215
    .line 216
    :cond_a
    iget-object v0, p0, LF3/o;->i:LF3/e;

    .line 217
    .line 218
    iput-object v0, p0, LF3/o;->k:LF3/f;

    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_b
    const-string v1, "rawresource"

    .line 222
    .line 223
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    if-nez v1, :cond_d

    .line 228
    .line 229
    const-string v1, "android.resource"

    .line 230
    .line 231
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    if-eqz v0, :cond_c

    .line 236
    .line 237
    goto :goto_2

    .line 238
    :cond_c
    iput-object v3, p0, LF3/o;->k:LF3/f;

    .line 239
    .line 240
    goto :goto_4

    .line 241
    :cond_d
    :goto_2
    iget-object v0, p0, LF3/o;->j:LF3/z;

    .line 242
    .line 243
    if-nez v0, :cond_e

    .line 244
    .line 245
    new-instance v0, LF3/z;

    .line 246
    .line 247
    invoke-direct {v0, v5}, LF3/z;-><init>(Landroid/content/Context;)V

    .line 248
    .line 249
    .line 250
    iput-object v0, p0, LF3/o;->j:LF3/z;

    .line 251
    .line 252
    invoke-virtual {p0, v0}, LF3/o;->c(LF3/f;)V

    .line 253
    .line 254
    .line 255
    :cond_e
    iget-object v0, p0, LF3/o;->j:LF3/z;

    .line 256
    .line 257
    iput-object v0, p0, LF3/o;->k:LF3/f;

    .line 258
    .line 259
    goto :goto_4

    .line 260
    :cond_f
    :goto_3
    invoke-virtual {v2}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    if-eqz v0, :cond_11

    .line 265
    .line 266
    const-string v2, "/android_asset/"

    .line 267
    .line 268
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 269
    .line 270
    .line 271
    move-result v0

    .line 272
    if-eqz v0, :cond_11

    .line 273
    .line 274
    iget-object v0, p0, LF3/o;->e:LF3/a;

    .line 275
    .line 276
    if-nez v0, :cond_10

    .line 277
    .line 278
    new-instance v0, LF3/a;

    .line 279
    .line 280
    invoke-direct {v0, v5}, LF3/a;-><init>(Landroid/content/Context;)V

    .line 281
    .line 282
    .line 283
    iput-object v0, p0, LF3/o;->e:LF3/a;

    .line 284
    .line 285
    invoke-virtual {p0, v0}, LF3/o;->c(LF3/f;)V

    .line 286
    .line 287
    .line 288
    :cond_10
    iget-object v0, p0, LF3/o;->e:LF3/a;

    .line 289
    .line 290
    iput-object v0, p0, LF3/o;->k:LF3/f;

    .line 291
    .line 292
    goto :goto_4

    .line 293
    :cond_11
    iget-object v0, p0, LF3/o;->d:LF3/s;

    .line 294
    .line 295
    if-nez v0, :cond_12

    .line 296
    .line 297
    new-instance v0, LF3/s;

    .line 298
    .line 299
    invoke-direct {v0, v1}, LF3/b;-><init>(Z)V

    .line 300
    .line 301
    .line 302
    iput-object v0, p0, LF3/o;->d:LF3/s;

    .line 303
    .line 304
    invoke-virtual {p0, v0}, LF3/o;->c(LF3/f;)V

    .line 305
    .line 306
    .line 307
    :cond_12
    iget-object v0, p0, LF3/o;->d:LF3/s;

    .line 308
    .line 309
    iput-object v0, p0, LF3/o;->k:LF3/f;

    .line 310
    .line 311
    :goto_4
    iget-object p0, p0, LF3/o;->k:LF3/f;

    .line 312
    .line 313
    invoke-interface {p0, p1}, LF3/f;->b(LF3/n;)J

    .line 314
    .line 315
    .line 316
    move-result-wide p0

    .line 317
    return-wide p0
.end method

.method public final c(LF3/f;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, LF3/o;->b:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-ge v0, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, LF3/C;

    .line 15
    .line 16
    invoke-interface {p1, v1}, LF3/f;->a(LF3/C;)V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method

.method public final close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/o;->k:LF3/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    invoke-interface {v0}, LF3/f;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, LF3/o;->k:LF3/f;

    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    iput-object v1, p0, LF3/o;->k:LF3/f;

    .line 14
    .line 15
    throw v0

    .line 16
    :cond_0
    return-void
.end method

.method public final getResponseHeaders()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LF3/o;->k:LF3/f;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-interface {p0}, LF3/f;->getResponseHeaders()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final getUri()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, LF3/o;->k:LF3/f;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    invoke-interface {p0}, LF3/f;->getUri()Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final read([BII)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LF3/o;->k:LF3/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1, p2, p3}, Lz3/m;->read([BII)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method
