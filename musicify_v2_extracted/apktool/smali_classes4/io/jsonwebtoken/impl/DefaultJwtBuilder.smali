.class public Lio/jsonwebtoken/impl/DefaultJwtBuilder;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lio/jsonwebtoken/JwtBuilder;


# instance fields
.field public a:Loh/e;

.field public b:Loh/a;

.field public c:Ljava/lang/String;

.field public d:Loh/h;

.field public e:Ljava/security/Key;

.field public f:Lth/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lth/n<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "*>;>;"
        }
    .end annotation
.end field

.field public g:Lth/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lth/g<",
            "[B",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lth/h;->a:Lth/k;

    .line 5
    .line 6
    iput-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->g:Lth/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Loh/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lph/a;

    .line 6
    .line 7
    invoke-direct {v0}, Lph/d;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    .line 13
    .line 14
    return-object p0
.end method

.method public final addClaims(Ljava/util/Map;)Lio/jsonwebtoken/JwtBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lio/jsonwebtoken/JwtBuilder;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a()Loh/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final base64UrlEncodeWith(Lth/g;)Lio/jsonwebtoken/JwtBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lth/g<",
            "[B",
            "Ljava/lang/String;",
            ">;)",
            "Lio/jsonwebtoken/JwtBuilder;"
        }
    .end annotation

    .line 1
    const-string v0, "base64UrlEncoder cannot be null."

    .line 2
    .line 3
    invoke-static {p1, v0}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->g:Lth/g;

    .line 7
    .line 8
    return-object p0
.end method

.method public final claim(Ljava/lang/String;Ljava/lang/Object;)Lio/jsonwebtoken/JwtBuilder;
    .locals 1

    .line 1
    invoke-static {p1}, Lvh/c;->a(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a()Loh/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object p0

    .line 21
    :cond_1
    if-nez p2, :cond_2

    .line 22
    .line 23
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_2
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    const-string p1, "Claim property name cannot be null or empty."

    .line 34
    .line 35
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p0
.end method

.method public final compact()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->f:Lth/n;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-static {}, Lsh/a;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Lsh/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    check-cast v0, Lth/n;

    .line 10
    .line 11
    iput-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->f:Lth/n;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception p0

    .line 15
    new-instance v0, Lvh/d;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-direct {v0, v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    throw v0

    .line 25
    :cond_0
    :goto_0
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->c:Ljava/lang/String;

    .line 26
    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    :cond_1
    const-string v0, ""

    .line 40
    .line 41
    iput-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->c:Ljava/lang/String;

    .line 42
    .line 43
    :cond_2
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->c:Ljava/lang/String;

    .line 44
    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    .line 48
    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v0, "Both \'payload\' and \'claims\' cannot both be specified. Choose either one."

    .line 61
    .line 62
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_4
    :goto_1
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a:Loh/e;

    .line 67
    .line 68
    if-nez v0, :cond_5

    .line 69
    .line 70
    new-instance v0, Lph/b;

    .line 71
    .line 72
    invoke-direct {v0}, Lph/d;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a:Loh/e;

    .line 76
    .line 77
    :cond_5
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a:Loh/e;

    .line 78
    .line 79
    instance-of v1, v0, Loh/f;

    .line 80
    .line 81
    if-eqz v1, :cond_6

    .line 82
    .line 83
    check-cast v0, Loh/f;

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_6
    new-instance v1, Lph/c;

    .line 87
    .line 88
    invoke-direct {v1, v0}, Lph/d;-><init>(Ljava/util/Map;)V

    .line 89
    .line 90
    .line 91
    move-object v0, v1

    .line 92
    :goto_2
    iget-object v1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->e:Ljava/security/Key;

    .line 93
    .line 94
    if-eqz v1, :cond_7

    .line 95
    .line 96
    iget-object v1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->d:Loh/h;

    .line 97
    .line 98
    invoke-virtual {v1}, Loh/h;->o()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-interface {v0, v1}, Loh/f;->e(Ljava/lang/String;)Lph/c;

    .line 103
    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_7
    sget-object v1, Loh/h;->NONE:Loh/h;

    .line 107
    .line 108
    invoke-virtual {v1}, Loh/h;->o()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-interface {v0, v1}, Loh/f;->e(Ljava/lang/String;)Lph/c;

    .line 113
    .line 114
    .line 115
    :goto_3
    invoke-static {v0}, LE1/M;->l(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    :try_start_1
    invoke-static {v0}, LE1/M;->l(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    iget-object v1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->f:Lth/n;

    .line 122
    .line 123
    invoke-interface {v1, v0}, Lth/n;->serialize(Ljava/lang/Object;)[B

    .line 124
    .line 125
    .line 126
    move-result-object v0
    :try_end_1
    .catch Lth/m; {:try_start_1 .. :try_end_1} :catch_2

    .line 127
    iget-object v1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->g:Lth/g;

    .line 128
    .line 129
    invoke-interface {v1, v0}, Lth/g;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, Ljava/lang/String;

    .line 134
    .line 135
    :try_start_2
    iget-object v1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->c:Ljava/lang/String;

    .line 136
    .line 137
    if-eqz v1, :cond_8

    .line 138
    .line 139
    sget-object v2, Lvh/c;->a:Ljava/nio/charset/Charset;

    .line 140
    .line 141
    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    goto :goto_4

    .line 146
    :cond_8
    iget-object v1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    .line 147
    .line 148
    invoke-static {v1}, LE1/M;->l(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    iget-object v2, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->f:Lth/n;

    .line 152
    .line 153
    invoke-interface {v2, v1}, Lth/n;->serialize(Ljava/lang/Object;)[B

    .line 154
    .line 155
    .line 156
    move-result-object v1
    :try_end_2
    .catch Lth/m; {:try_start_2 .. :try_end_2} :catch_1

    .line 157
    :goto_4
    iget-object v2, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->g:Lth/g;

    .line 158
    .line 159
    invoke-interface {v2, v1}, Lth/g;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    check-cast v1, Ljava/lang/String;

    .line 164
    .line 165
    new-instance v2, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const/16 v0, 0x2e

    .line 174
    .line 175
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    iget-object v2, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->e:Ljava/security/Key;

    .line 186
    .line 187
    if-eqz v2, :cond_9

    .line 188
    .line 189
    iget-object v3, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->d:Loh/h;

    .line 190
    .line 191
    new-instance v4, Lrh/a;

    .line 192
    .line 193
    iget-object p0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->g:Lth/g;

    .line 194
    .line 195
    invoke-direct {v4, v3, v2, p0}, Lrh/a;-><init>(Loh/h;Ljava/security/Key;Lth/g;)V

    .line 196
    .line 197
    .line 198
    sget-object p0, Lrh/a;->c:Ljava/nio/charset/Charset;

    .line 199
    .line 200
    invoke-virtual {v1, p0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    iget-object v2, v4, Lrh/a;->a:Lrh/g;

    .line 205
    .line 206
    invoke-interface {v2, p0}, Lrh/h;->a([B)[B

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    iget-object v2, v4, Lrh/a;->b:Lth/g;

    .line 211
    .line 212
    invoke-interface {v2, p0}, Lth/g;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    check-cast p0, Ljava/lang/String;

    .line 217
    .line 218
    new-instance v2, Ljava/lang/StringBuilder;

    .line 219
    .line 220
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    return-object p0

    .line 237
    :cond_9
    new-instance p0, Ljava/lang/StringBuilder;

    .line 238
    .line 239
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    return-object p0

    .line 253
    :catch_1
    move-exception p0

    .line 254
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 255
    .line 256
    new-instance v1, Ljava/lang/StringBuilder;

    .line 257
    .line 258
    const-string v2, "Unable to serialize claims object to json: "

    .line 259
    .line 260
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 275
    .line 276
    .line 277
    throw v0

    .line 278
    :catch_2
    move-exception p0

    .line 279
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 280
    .line 281
    const-string v1, "Unable to serialize header to json."

    .line 282
    .line 283
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 284
    .line 285
    .line 286
    throw v0
.end method

.method public final compressWith(Loh/c;)Lio/jsonwebtoken/JwtBuilder;
    .locals 1

    .line 1
    const-string v0, "compressionCodec cannot be null"

    .line 2
    .line 3
    invoke-static {p1, v0}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final serializeToJsonWith(Lth/n;)Lio/jsonwebtoken/JwtBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lth/n<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "*>;>;)",
            "Lio/jsonwebtoken/JwtBuilder;"
        }
    .end annotation

    .line 1
    const-string v0, "Serializer cannot be null."

    .line 2
    .line 3
    invoke-static {p1, v0}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->f:Lth/n;

    .line 7
    .line 8
    return-object p0
.end method

.method public final setAudience(Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;
    .locals 2

    .line 2
    invoke-static {p1}, Lvh/c;->a(Ljava/lang/String;)Z

    move-result v0

    const-string v1, "aud"

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p0}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a()Loh/a;

    move-result-object v0

    check-cast v0, Lph/a;

    .line 4
    invoke-virtual {v0, v1, p1}, Lph/d;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-object p0

    .line 5
    :cond_0
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    if-eqz v0, :cond_1

    .line 6
    check-cast v0, Lph/a;

    .line 7
    invoke-virtual {v0, v1, p1}, Lph/d;->c(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-object p0
.end method

.method public final bridge synthetic setAudience(Ljava/lang/String;)Loh/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->setAudience(Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;

    return-object p0
.end method

.method public final setClaims(Ljava/util/Map;)Lio/jsonwebtoken/JwtBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "*>;)",
            "Lio/jsonwebtoken/JwtBuilder;"
        }
    .end annotation

    .line 2
    new-instance v0, Lph/a;

    .line 3
    invoke-direct {v0, p1}, Lph/d;-><init>(Ljava/util/Map;)V

    .line 4
    iput-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    return-object p0
.end method

.method public final setClaims(Loh/a;)Lio/jsonwebtoken/JwtBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    return-object p0
.end method

.method public final setExpiration(Ljava/util/Date;)Lio/jsonwebtoken/JwtBuilder;
    .locals 2

    .line 2
    const-string v0, "exp"

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a()Loh/a;

    move-result-object v1

    check-cast v1, Lph/a;

    .line 4
    invoke-virtual {v1, v0, p1}, Lph/d;->b(Ljava/lang/String;Ljava/util/Date;)Ljava/lang/Object;

    return-object p0

    .line 5
    :cond_0
    iget-object v1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    if-eqz v1, :cond_1

    .line 6
    check-cast v1, Lph/a;

    .line 7
    invoke-virtual {v1, v0, p1}, Lph/d;->b(Ljava/lang/String;Ljava/util/Date;)Ljava/lang/Object;

    :cond_1
    return-object p0
.end method

.method public final bridge synthetic setExpiration(Ljava/util/Date;)Loh/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->setExpiration(Ljava/util/Date;)Lio/jsonwebtoken/JwtBuilder;

    return-object p0
.end method

.method public final setHeader(Ljava/util/Map;)Lio/jsonwebtoken/JwtBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lio/jsonwebtoken/JwtBuilder;"
        }
    .end annotation

    .line 2
    new-instance v0, Lph/b;

    .line 3
    invoke-direct {v0, p1}, Lph/d;-><init>(Ljava/util/Map;)V

    .line 4
    iput-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a:Loh/e;

    return-object p0
.end method

.method public final setHeader(Loh/e;)Lio/jsonwebtoken/JwtBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a:Loh/e;

    return-object p0
.end method

.method public final setHeaderParam(Ljava/lang/String;Ljava/lang/Object;)Lio/jsonwebtoken/JwtBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a:Loh/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lph/b;

    .line 6
    .line 7
    invoke-direct {v0}, Lph/d;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a:Loh/e;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a:Loh/e;

    .line 13
    .line 14
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public final setHeaderParams(Ljava/util/Map;)Lio/jsonwebtoken/JwtBuilder;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lio/jsonwebtoken/JwtBuilder;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a:Loh/e;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    new-instance v0, Lph/b;

    .line 15
    .line 16
    invoke-direct {v0}, Lph/d;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a:Loh/e;

    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a:Loh/e;

    .line 22
    .line 23
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Ljava/util/Map$Entry;

    .line 42
    .line 43
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    :goto_1
    return-object p0
.end method

.method public final setId(Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;
    .locals 2

    .line 2
    invoke-static {p1}, Lvh/c;->a(Ljava/lang/String;)Z

    move-result v0

    const-string v1, "jti"

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p0}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a()Loh/a;

    move-result-object v0

    check-cast v0, Lph/a;

    .line 4
    invoke-virtual {v0, v1, p1}, Lph/d;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-object p0

    .line 5
    :cond_0
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    if-eqz v0, :cond_1

    .line 6
    check-cast v0, Lph/a;

    .line 7
    invoke-virtual {v0, v1, p1}, Lph/d;->c(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-object p0
.end method

.method public final bridge synthetic setId(Ljava/lang/String;)Loh/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->setId(Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;

    return-object p0
.end method

.method public final setIssuedAt(Ljava/util/Date;)Lio/jsonwebtoken/JwtBuilder;
    .locals 2

    .line 2
    const-string v0, "iat"

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a()Loh/a;

    move-result-object v1

    check-cast v1, Lph/a;

    .line 4
    invoke-virtual {v1, v0, p1}, Lph/d;->b(Ljava/lang/String;Ljava/util/Date;)Ljava/lang/Object;

    return-object p0

    .line 5
    :cond_0
    iget-object v1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    if-eqz v1, :cond_1

    .line 6
    check-cast v1, Lph/a;

    .line 7
    invoke-virtual {v1, v0, p1}, Lph/d;->b(Ljava/lang/String;Ljava/util/Date;)Ljava/lang/Object;

    :cond_1
    return-object p0
.end method

.method public final bridge synthetic setIssuedAt(Ljava/util/Date;)Loh/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->setIssuedAt(Ljava/util/Date;)Lio/jsonwebtoken/JwtBuilder;

    return-object p0
.end method

.method public final setIssuer(Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;
    .locals 2

    .line 2
    invoke-static {p1}, Lvh/c;->a(Ljava/lang/String;)Z

    move-result v0

    const-string v1, "iss"

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p0}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a()Loh/a;

    move-result-object v0

    check-cast v0, Lph/a;

    .line 4
    invoke-virtual {v0, v1, p1}, Lph/d;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-object p0

    .line 5
    :cond_0
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    if-eqz v0, :cond_1

    .line 6
    check-cast v0, Lph/a;

    .line 7
    invoke-virtual {v0, v1, p1}, Lph/d;->c(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-object p0
.end method

.method public final bridge synthetic setIssuer(Ljava/lang/String;)Loh/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->setIssuer(Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;

    return-object p0
.end method

.method public final setNotBefore(Ljava/util/Date;)Lio/jsonwebtoken/JwtBuilder;
    .locals 2

    .line 2
    const-string v0, "nbf"

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a()Loh/a;

    move-result-object v1

    check-cast v1, Lph/a;

    .line 4
    invoke-virtual {v1, v0, p1}, Lph/d;->b(Ljava/lang/String;Ljava/util/Date;)Ljava/lang/Object;

    return-object p0

    .line 5
    :cond_0
    iget-object v1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    if-eqz v1, :cond_1

    .line 6
    check-cast v1, Lph/a;

    .line 7
    invoke-virtual {v1, v0, p1}, Lph/d;->b(Ljava/lang/String;Ljava/util/Date;)Ljava/lang/Object;

    :cond_1
    return-object p0
.end method

.method public final bridge synthetic setNotBefore(Ljava/util/Date;)Loh/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->setNotBefore(Ljava/util/Date;)Lio/jsonwebtoken/JwtBuilder;

    return-object p0
.end method

.method public final setPayload(Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setSubject(Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;
    .locals 2

    .line 2
    invoke-static {p1}, Lvh/c;->a(Ljava/lang/String;)Z

    move-result v0

    const-string v1, "sub"

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p0}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->a()Loh/a;

    move-result-object v0

    check-cast v0, Lph/a;

    .line 4
    invoke-virtual {v0, v1, p1}, Lph/d;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-object p0

    .line 5
    :cond_0
    iget-object v0, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->b:Loh/a;

    if-eqz v0, :cond_1

    .line 6
    check-cast v0, Lph/a;

    .line 7
    invoke-virtual {v0, v1, p1}, Lph/d;->c(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-object p0
.end method

.method public final bridge synthetic setSubject(Ljava/lang/String;)Loh/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->setSubject(Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;

    return-object p0
.end method

.method public final signWith(Ljava/security/Key;)Lio/jsonwebtoken/JwtBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lwh/a;
        }
    .end annotation

    .line 1
    const-string v0, "Key argument cannot be null."

    invoke-static {p1, v0}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p1}, Loh/h;->e(Ljava/security/Key;)Loh/h;

    move-result-object v0

    .line 3
    invoke-virtual {p0, p1, v0}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->signWith(Ljava/security/Key;Loh/h;)Lio/jsonwebtoken/JwtBuilder;

    return-object p0
.end method

.method public final signWith(Ljava/security/Key;Loh/h;)Lio/jsonwebtoken/JwtBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lwh/a;
        }
    .end annotation

    .line 4
    const-string v0, "Key argument cannot be null."

    invoke-static {p1, v0}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    const-string v0, "SignatureAlgorithm cannot be null."

    invoke-static {p2, v0}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p2, p1}, Loh/h;->a(Ljava/security/Key;)V

    .line 7
    iput-object p2, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->d:Loh/h;

    .line 8
    iput-object p1, p0, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->e:Ljava/security/Key;

    return-object p0
.end method

.method public final signWith(Loh/h;Ljava/lang/String;)Lio/jsonwebtoken/JwtBuilder;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lwh/a;
        }
    .end annotation

    .line 15
    invoke-static {p2}, Lvh/c;->a(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 16
    invoke-virtual {p1}, Loh/h;->q()Z

    move-result v0

    const-string v1, "Base64-encoded key bytes may only be specified for HMAC signatures.  If using RSA or Elliptic Curve, use the signWith(SignatureAlgorithm, Key) method instead."

    invoke-static {v1, v0}, LE1/M;->m(Ljava/lang/String;Z)V

    .line 17
    sget-object v0, Lth/e;->a:Lth/j;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    const-string v1, "Decode argument cannot be null."

    invoke-static {p2, v1}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    :try_start_0
    iget-object v0, v0, Lth/j;->a:Lth/b;

    invoke-virtual {v0, p2}, Lth/b;->c(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2
    :try_end_0
    .catch Lth/f; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    check-cast p2, [B

    .line 21
    invoke-virtual {p0, p1, p2}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->signWith(Loh/h;[B)Lio/jsonwebtoken/JwtBuilder;

    return-object p0

    :catch_0
    move-exception p0

    .line 22
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Unable to decode input: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 23
    new-instance p2, Lth/f;

    .line 24
    invoke-direct {p2, p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 25
    throw p2

    :catch_1
    move-exception p0

    .line 26
    throw p0

    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "base64-encoded secret key cannot be null or empty."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public final signWith(Loh/h;Ljava/security/Key;)Lio/jsonwebtoken/JwtBuilder;
    .locals 0

    .line 28
    invoke-virtual {p0, p2, p1}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->signWith(Ljava/security/Key;Loh/h;)Lio/jsonwebtoken/JwtBuilder;

    return-object p0
.end method

.method public final signWith(Loh/h;[B)Lio/jsonwebtoken/JwtBuilder;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lwh/a;
        }
    .end annotation

    .line 9
    const-string v0, "SignatureAlgorithm cannot be null."

    invoke-static {p1, v0}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    .line 10
    array-length v0, p2

    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p1}, Loh/h;->q()Z

    move-result v0

    const-string v1, "Key bytes may only be specified for HMAC signatures.  If using RSA or Elliptic Curve, use the signWith(SignatureAlgorithm, Key) method instead."

    invoke-static {v1, v0}, LE1/M;->m(Ljava/lang/String;Z)V

    .line 12
    new-instance v0, Ljavax/crypto/spec/SecretKeySpec;

    invoke-virtual {p1}, Loh/h;->n()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p2, v1}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 13
    invoke-virtual {p0, v0, p1}, Lio/jsonwebtoken/impl/DefaultJwtBuilder;->signWith(Ljava/security/Key;Loh/h;)Lio/jsonwebtoken/JwtBuilder;

    return-object p0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "secret key byte array cannot be null or empty."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
