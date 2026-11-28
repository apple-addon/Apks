.class public final Lcg/d$a;
.super Lbg/f$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcg/d;->c()Lbg/f$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbg/f$a<",
        "Lig/e;",
        "Lig/d;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lcg/d;


# direct methods
.method public constructor <init>(Lcg/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcg/d$a;->b:Lcg/d;

    .line 2
    .line 3
    const-class p1, Lig/e;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lbg/f$a;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/crypto/tink/shaded/protobuf/P;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    check-cast p1, Lig/e;

    .line 4
    .line 5
    new-instance v2, Lcg/e;

    .line 6
    .line 7
    const-class v3, Ljg/n;

    .line 8
    .line 9
    invoke-direct {v2, v3}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    new-array v3, v1, [Lbg/f$b;

    .line 13
    .line 14
    aput-object v2, v3, v0

    .line 15
    .line 16
    new-instance v2, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    array-length v4, v3

    .line 22
    move v5, v0

    .line 23
    :goto_0
    const-string v6, "KeyTypeManager constructed with duplicate factories for primitive "

    .line 24
    .line 25
    if-ge v5, v4, :cond_1

    .line 26
    .line 27
    aget-object v7, v3, v5

    .line 28
    .line 29
    iget-object v8, v7, Lbg/f$b;->a:Ljava/lang/Class;

    .line 30
    .line 31
    invoke-virtual {v2, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v8

    .line 35
    iget-object v9, v7, Lbg/f$b;->a:Ljava/lang/Class;

    .line 36
    .line 37
    if-nez v8, :cond_0

    .line 38
    .line 39
    invoke-virtual {v2, v9, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    add-int/2addr v5, v1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 45
    .line 46
    new-instance p1, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {p1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v9, p1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_1
    array-length v4, v3

    .line 60
    if-lez v4, :cond_2

    .line 61
    .line 62
    aget-object v3, v3, v0

    .line 63
    .line 64
    iget-object v3, v3, Lbg/f$b;->a:Ljava/lang/Class;

    .line 65
    .line 66
    :cond_2
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Lig/e;->p()Lig/g;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {}, Lig/f;->x()Lig/f$b;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v2}, Lig/g;->r()Lig/h;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 82
    .line 83
    .line 84
    iget-object v5, v3, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 85
    .line 86
    check-cast v5, Lig/f;

    .line 87
    .line 88
    invoke-static {v5, v4}, Lig/f;->r(Lig/f;Lig/h;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2}, Lig/g;->q()I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    invoke-static {v2}, Ljg/r;->a(I)[B

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    array-length v4, v2

    .line 100
    invoke-static {v2, v0, v4}, Lcom/google/crypto/tink/shaded/protobuf/h;->f([BII)Lcom/google/crypto/tink/shaded/protobuf/h$f;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 105
    .line 106
    .line 107
    iget-object v4, v3, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 108
    .line 109
    check-cast v4, Lig/f;

    .line 110
    .line 111
    invoke-static {v4, v2}, Lig/f;->s(Lig/f;Lcom/google/crypto/tink/shaded/protobuf/h$f;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 115
    .line 116
    .line 117
    iget-object v2, v3, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 118
    .line 119
    check-cast v2, Lig/f;

    .line 120
    .line 121
    invoke-static {v2}, Lig/f;->q(Lig/f;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->f()Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    check-cast v2, Lig/f;

    .line 129
    .line 130
    new-instance v3, Lgg/c$a;

    .line 131
    .line 132
    const-class v4, Lbg/k;

    .line 133
    .line 134
    invoke-direct {v3, v4}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 135
    .line 136
    .line 137
    new-array v4, v1, [Lbg/f$b;

    .line 138
    .line 139
    aput-object v3, v4, v0

    .line 140
    .line 141
    new-instance v3, Ljava/util/HashMap;

    .line 142
    .line 143
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 144
    .line 145
    .line 146
    array-length v5, v4

    .line 147
    move v7, v0

    .line 148
    :goto_1
    if-ge v7, v5, :cond_4

    .line 149
    .line 150
    aget-object v8, v4, v7

    .line 151
    .line 152
    iget-object v9, v8, Lbg/f$b;->a:Ljava/lang/Class;

    .line 153
    .line 154
    invoke-virtual {v3, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v9

    .line 158
    iget-object v10, v8, Lbg/f$b;->a:Ljava/lang/Class;

    .line 159
    .line 160
    if-nez v9, :cond_3

    .line 161
    .line 162
    invoke-virtual {v3, v10, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    add-int/2addr v7, v1

    .line 166
    goto :goto_1

    .line 167
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 168
    .line 169
    new-instance p1, Ljava/lang/StringBuilder;

    .line 170
    .line 171
    invoke-direct {p1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-static {v10, p1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw p0

    .line 182
    :cond_4
    array-length v1, v4

    .line 183
    if-lez v1, :cond_5

    .line 184
    .line 185
    aget-object v1, v4, v0

    .line 186
    .line 187
    iget-object v1, v1, Lbg/f$b;->a:Ljava/lang/Class;

    .line 188
    .line 189
    :cond_5
    invoke-static {v3}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 190
    .line 191
    .line 192
    invoke-virtual {p1}, Lig/e;->q()Lig/w;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-static {}, Lig/v;->x()Lig/v$b;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 201
    .line 202
    .line 203
    iget-object v3, v1, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 204
    .line 205
    check-cast v3, Lig/v;

    .line 206
    .line 207
    invoke-static {v3}, Lig/v;->q(Lig/v;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {p1}, Lig/w;->r()Lig/x;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 215
    .line 216
    .line 217
    iget-object v4, v1, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 218
    .line 219
    check-cast v4, Lig/v;

    .line 220
    .line 221
    invoke-static {v4, v3}, Lig/v;->r(Lig/v;Lig/x;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p1}, Lig/w;->q()I

    .line 225
    .line 226
    .line 227
    move-result p1

    .line 228
    invoke-static {p1}, Ljg/r;->a(I)[B

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    array-length v3, p1

    .line 233
    invoke-static {p1, v0, v3}, Lcom/google/crypto/tink/shaded/protobuf/h;->f([BII)Lcom/google/crypto/tink/shaded/protobuf/h$f;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 238
    .line 239
    .line 240
    iget-object v0, v1, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 241
    .line 242
    check-cast v0, Lig/v;

    .line 243
    .line 244
    invoke-static {v0, p1}, Lig/v;->s(Lig/v;Lcom/google/crypto/tink/shaded/protobuf/h$f;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->f()Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    check-cast p1, Lig/v;

    .line 252
    .line 253
    invoke-static {}, Lig/d;->w()Lig/d$b;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 258
    .line 259
    .line 260
    iget-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 261
    .line 262
    check-cast v1, Lig/d;

    .line 263
    .line 264
    invoke-static {v1, v2}, Lig/d;->r(Lig/d;Lig/f;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 268
    .line 269
    .line 270
    iget-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 271
    .line 272
    check-cast v1, Lig/d;

    .line 273
    .line 274
    invoke-static {v1, p1}, Lig/d;->s(Lig/d;Lig/v;)V

    .line 275
    .line 276
    .line 277
    iget-object p0, p0, Lcg/d$a;->b:Lcg/d;

    .line 278
    .line 279
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 283
    .line 284
    .line 285
    iget-object p0, v0, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 286
    .line 287
    check-cast p0, Lig/d;

    .line 288
    .line 289
    invoke-static {p0}, Lig/d;->q(Lig/d;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->f()Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    check-cast p0, Lig/d;

    .line 297
    .line 298
    return-object p0
.end method

.method public final b(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/P;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/z;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1, p0}, Lig/e;->r(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/o;)Lig/e;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final c(Lcom/google/crypto/tink/shaded/protobuf/P;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    check-cast p1, Lig/e;

    .line 4
    .line 5
    new-instance v1, Lcg/e;

    .line 6
    .line 7
    const-class v2, Ljg/n;

    .line 8
    .line 9
    invoke-direct {v1, v2}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    new-array v2, v0, [Lbg/f$b;

    .line 13
    .line 14
    aput-object v1, v2, p0

    .line 15
    .line 16
    new-instance v1, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    array-length v3, v2

    .line 22
    move v4, p0

    .line 23
    :goto_0
    const-string v5, "KeyTypeManager constructed with duplicate factories for primitive "

    .line 24
    .line 25
    if-ge v4, v3, :cond_1

    .line 26
    .line 27
    aget-object v6, v2, v4

    .line 28
    .line 29
    iget-object v7, v6, Lbg/f$b;->a:Ljava/lang/Class;

    .line 30
    .line 31
    invoke-virtual {v1, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    iget-object v8, v6, Lbg/f$b;->a:Ljava/lang/Class;

    .line 36
    .line 37
    if-nez v7, :cond_0

    .line 38
    .line 39
    invoke-virtual {v1, v8, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    add-int/2addr v4, v0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 45
    .line 46
    new-instance p1, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {p1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v8, p1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_1
    array-length v3, v2

    .line 60
    if-lez v3, :cond_2

    .line 61
    .line 62
    aget-object v2, v2, p0

    .line 63
    .line 64
    iget-object v2, v2, Lbg/f$b;->a:Ljava/lang/Class;

    .line 65
    .line 66
    :cond_2
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Lig/e;->p()Lig/g;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1}, Lig/g;->q()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    invoke-static {v2}, Ljg/s;->a(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Lig/g;->r()Lig/h;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v1}, Lig/h;->q()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    const/16 v3, 0xc

    .line 89
    .line 90
    if-lt v2, v3, :cond_7

    .line 91
    .line 92
    invoke-virtual {v1}, Lig/h;->q()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    const/16 v2, 0x10

    .line 97
    .line 98
    if-gt v1, v2, :cond_7

    .line 99
    .line 100
    new-instance v1, Lgg/c$a;

    .line 101
    .line 102
    const-class v3, Lbg/k;

    .line 103
    .line 104
    invoke-direct {v1, v3}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 105
    .line 106
    .line 107
    new-array v3, v0, [Lbg/f$b;

    .line 108
    .line 109
    aput-object v1, v3, p0

    .line 110
    .line 111
    new-instance v1, Ljava/util/HashMap;

    .line 112
    .line 113
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 114
    .line 115
    .line 116
    array-length v4, v3

    .line 117
    move v6, p0

    .line 118
    :goto_1
    if-ge v6, v4, :cond_4

    .line 119
    .line 120
    aget-object v7, v3, v6

    .line 121
    .line 122
    iget-object v8, v7, Lbg/f$b;->a:Ljava/lang/Class;

    .line 123
    .line 124
    invoke-virtual {v1, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    iget-object v9, v7, Lbg/f$b;->a:Ljava/lang/Class;

    .line 129
    .line 130
    if-nez v8, :cond_3

    .line 131
    .line 132
    invoke-virtual {v1, v9, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    add-int/2addr v6, v0

    .line 136
    goto :goto_1

    .line 137
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 138
    .line 139
    new-instance p1, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {p1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-static {v9, p1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw p0

    .line 152
    :cond_4
    array-length v0, v3

    .line 153
    if-lez v0, :cond_5

    .line 154
    .line 155
    aget-object p0, v3, p0

    .line 156
    .line 157
    iget-object p0, p0, Lbg/f$b;->a:Ljava/lang/Class;

    .line 158
    .line 159
    :cond_5
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1}, Lig/e;->q()Lig/w;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    invoke-virtual {p0}, Lig/w;->q()I

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-lt v0, v2, :cond_6

    .line 171
    .line 172
    invoke-virtual {p0}, Lig/w;->r()Lig/x;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    invoke-static {p0}, Lgg/c;->g(Lig/x;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p1}, Lig/e;->p()Lig/g;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    invoke-virtual {p0}, Lig/g;->q()I

    .line 184
    .line 185
    .line 186
    move-result p0

    .line 187
    invoke-static {p0}, Ljg/s;->a(I)V

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :cond_6
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 192
    .line 193
    const-string p1, "key too short"

    .line 194
    .line 195
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw p0

    .line 199
    :cond_7
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 200
    .line 201
    const-string p1, "invalid IV size"

    .line 202
    .line 203
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    throw p0
.end method
