.class public final Ly9/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljk/v;


# static fields
.field public static final a:Ljava/text/SimpleDateFormat;

.field public static final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v1, "yyyy-MM-dd HH:mm:ss ZZZ"

    .line 4
    .line 5
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Ly9/c;->a:Ljava/text/SimpleDateFormat;

    .line 11
    .line 12
    const-string v0, "v1"

    .line 13
    .line 14
    const-string v1, "/v1/"

    .line 15
    .line 16
    invoke-static {v0, v1}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Ly9/c;->b:Ljava/util/Map;

    .line 21
    .line 22
    return-void
.end method

.method public static b(Ljk/A;Ljava/util/Map;)Ljava/lang/String;
    .locals 14

    .line 1
    invoke-static {p0}, Ly9/c;->c(Ljk/A;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lez v1, :cond_0

    .line 10
    .line 11
    const-string v1, "POST"

    .line 12
    .line 13
    iget-object v2, p0, Ljk/A;->b:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-static {p0}, Ly9/c;->e(Ljk/A;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_0
    const-string v0, "headers"

    .line 29
    .line 30
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    instance-of v1, v0, Ljava/util/Collection;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    check-cast v0, Ljava/util/Collection;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move-object v0, v2

    .line 43
    :goto_0
    const/4 v1, 0x0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    new-array v3, v1, [Ljava/lang/String;

    .line 47
    .line 48
    invoke-interface {v0, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, [Ljava/lang/String;

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    move-object v0, v2

    .line 56
    :goto_1
    const-string v3, ""

    .line 57
    .line 58
    if-eqz v0, :cond_7

    .line 59
    .line 60
    array-length v4, v0

    .line 61
    if-nez v4, :cond_3

    .line 62
    .line 63
    goto :goto_4

    .line 64
    :cond_3
    new-instance v5, Ljava/util/ArrayList;

    .line 65
    .line 66
    array-length v4, v0

    .line 67
    invoke-direct {v5, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 68
    .line 69
    .line 70
    array-length v4, v0

    .line 71
    move v6, v1

    .line 72
    :goto_2
    if-ge v6, v4, :cond_6

    .line 73
    .line 74
    aget-object v7, v0, v6

    .line 75
    .line 76
    iget-object v8, p0, Ljk/A;->c:Ljk/t;

    .line 77
    .line 78
    invoke-virtual {v8, v7}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    if-eqz v7, :cond_4

    .line 83
    .line 84
    invoke-static {v7}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    goto :goto_3

    .line 93
    :cond_4
    move-object v7, v2

    .line 94
    :goto_3
    if-nez v7, :cond_5

    .line 95
    .line 96
    move-object v7, v3

    .line 97
    :cond_5
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    add-int/lit8 v6, v6, 0x1

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_6
    const/4 v8, 0x0

    .line 104
    const/16 v10, 0x3e

    .line 105
    .line 106
    const-string v6, ""

    .line 107
    .line 108
    const/4 v7, 0x0

    .line 109
    const/4 v9, 0x0

    .line 110
    invoke-static/range {v5 .. v10}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    goto :goto_5

    .line 115
    :cond_7
    :goto_4
    move-object v0, v3

    .line 116
    :goto_5
    const-string v4, "fields"

    .line 117
    .line 118
    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    instance-of v5, v4, Ljava/util/Collection;

    .line 123
    .line 124
    if-eqz v5, :cond_8

    .line 125
    .line 126
    check-cast v4, Ljava/util/Collection;

    .line 127
    .line 128
    goto :goto_6

    .line 129
    :cond_8
    move-object v4, v2

    .line 130
    :goto_6
    if-eqz v4, :cond_9

    .line 131
    .line 132
    new-array v5, v1, [Ljava/lang/String;

    .line 133
    .line 134
    invoke-interface {v4, v5}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    check-cast v4, [Ljava/lang/String;

    .line 139
    .line 140
    goto :goto_7

    .line 141
    :cond_9
    move-object v4, v2

    .line 142
    :goto_7
    iget-object p0, p0, Ljk/A;->a:Ljk/u;

    .line 143
    .line 144
    if-eqz v4, :cond_13

    .line 145
    .line 146
    array-length v5, v4

    .line 147
    if-nez v5, :cond_a

    .line 148
    .line 149
    goto/16 :goto_c

    .line 150
    .line 151
    :cond_a
    new-instance v6, Ljava/util/ArrayList;

    .line 152
    .line 153
    array-length v5, v4

    .line 154
    invoke-direct {v6, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 155
    .line 156
    .line 157
    array-length v5, v4

    .line 158
    move v7, v1

    .line 159
    :goto_8
    if-ge v7, v5, :cond_12

    .line 160
    .line 161
    aget-object v8, v4, v7

    .line 162
    .line 163
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    const-string v9, "name"

    .line 167
    .line 168
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    iget-object v9, p0, Ljk/u;->g:Ljava/util/ArrayList;

    .line 172
    .line 173
    if-nez v9, :cond_c

    .line 174
    .line 175
    :cond_b
    move-object v8, v2

    .line 176
    goto :goto_a

    .line 177
    :cond_c
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 178
    .line 179
    .line 180
    move-result v10

    .line 181
    invoke-static {v1, v10}, Lui/j;->n(II)Lui/f;

    .line 182
    .line 183
    .line 184
    move-result-object v10

    .line 185
    const/4 v11, 0x2

    .line 186
    invoke-static {v11, v10}, Lui/j;->m(ILui/f;)Lui/d;

    .line 187
    .line 188
    .line 189
    move-result-object v10

    .line 190
    iget v11, v10, Lui/d;->a:I

    .line 191
    .line 192
    iget v12, v10, Lui/d;->b:I

    .line 193
    .line 194
    iget v10, v10, Lui/d;->c:I

    .line 195
    .line 196
    if-lez v10, :cond_d

    .line 197
    .line 198
    if-le v11, v12, :cond_e

    .line 199
    .line 200
    :cond_d
    if-gez v10, :cond_b

    .line 201
    .line 202
    if-gt v12, v11, :cond_b

    .line 203
    .line 204
    :cond_e
    :goto_9
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v13

    .line 208
    invoke-virtual {v8, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v13

    .line 212
    if-eqz v13, :cond_f

    .line 213
    .line 214
    add-int/lit8 v11, v11, 0x1

    .line 215
    .line 216
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v8

    .line 220
    check-cast v8, Ljava/lang/String;

    .line 221
    .line 222
    goto :goto_a

    .line 223
    :cond_f
    if-eq v11, v12, :cond_b

    .line 224
    .line 225
    add-int/2addr v11, v10

    .line 226
    goto :goto_9

    .line 227
    :goto_a
    if-eqz v8, :cond_10

    .line 228
    .line 229
    invoke-static {v8}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 230
    .line 231
    .line 232
    move-result-object v8

    .line 233
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v8

    .line 237
    goto :goto_b

    .line 238
    :cond_10
    move-object v8, v2

    .line 239
    :goto_b
    if-nez v8, :cond_11

    .line 240
    .line 241
    move-object v8, v3

    .line 242
    :cond_11
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    add-int/lit8 v7, v7, 0x1

    .line 246
    .line 247
    goto :goto_8

    .line 248
    :cond_12
    const/4 v9, 0x0

    .line 249
    const/16 v11, 0x3e

    .line 250
    .line 251
    const-string v7, ""

    .line 252
    .line 253
    const/4 v8, 0x0

    .line 254
    const/4 v10, 0x0

    .line 255
    invoke-static/range {v6 .. v11}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    goto :goto_d

    .line 260
    :cond_13
    :goto_c
    move-object v1, v3

    .line 261
    :goto_d
    const-string v4, "path"

    .line 262
    .line 263
    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    instance-of v4, p1, Ljava/lang/Boolean;

    .line 268
    .line 269
    if-eqz v4, :cond_14

    .line 270
    .line 271
    move-object v2, p1

    .line 272
    check-cast v2, Ljava/lang/Boolean;

    .line 273
    .line 274
    :cond_14
    invoke-virtual {p0}, Ljk/u;->b()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object p0

    .line 278
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 279
    .line 280
    invoke-static {v2, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result p1

    .line 284
    if-eqz p1, :cond_15

    .line 285
    .line 286
    move-object v3, p0

    .line 287
    :cond_15
    invoke-static {v0, v1, v3}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object p0

    .line 291
    return-object p0
.end method

.method public static c(Ljk/A;)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object p0, p0, Ljk/A;->d:Ljk/C;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    new-instance v0, Lwk/f;

    .line 7
    .line 8
    invoke-direct {v0}, Lwk/f;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljk/C;->c(Lwk/g;)V

    .line 12
    .line 13
    .line 14
    new-instance p0, Ljava/lang/String;

    .line 15
    .line 16
    iget-wide v1, v0, Lwk/f;->b:J

    .line 17
    .line 18
    invoke-virtual {v0, v1, v2}, Lwk/f;->n(J)[B

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 23
    .line 24
    invoke-direct {p0, v0, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    return-object p0

    .line 28
    :catch_0
    :goto_0
    const-string p0, ""

    .line 29
    .line 30
    return-object p0
.end method

.method public static d(Ljk/u;)Ljava/util/Map;
    .locals 13

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getBag()Lcom/apple/android/music/storeapi/model/Bag;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    const-string v2, "signed-actions"

    .line 15
    .line 16
    filled-new-array {v2}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {v2}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget-object v3, p0, Ljk/u;->f:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    const/4 v5, 0x2

    .line 31
    const/4 v6, 0x0

    .line 32
    if-ge v4, v5, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-static {v3}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p0}, Ljk/u;->b()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const-string v5, "/v1/me/social/"

    .line 46
    .line 47
    invoke-static {p0, v5, v6}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    if-eqz v7, :cond_2

    .line 52
    .line 53
    filled-new-array {v5, v4}, [Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    const-string v5, "/v1/social/"

    .line 63
    .line 64
    invoke-static {p0, v5, v6}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    if-eqz p0, :cond_3

    .line 69
    .line 70
    filled-new-array {v5, v4}, [Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    invoke-static {v3}, Lbi/v;->W(Ljava/util/List;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    move-object v7, p0

    .line 84
    check-cast v7, Ljava/lang/Iterable;

    .line 85
    .line 86
    const/4 v10, 0x0

    .line 87
    const/16 v12, 0x3e

    .line 88
    .line 89
    const-string v8, "/"

    .line 90
    .line 91
    const/4 v9, 0x0

    .line 92
    const/4 v11, 0x0

    .line 93
    invoke-static/range {v7 .. v12}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    const-string v3, "/"

    .line 98
    .line 99
    invoke-static {v3, p0, v3}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    filled-new-array {p0, v4}, [Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    :goto_1
    check-cast v3, Ljava/util/Collection;

    .line 112
    .line 113
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 114
    .line 115
    .line 116
    new-instance p0, Ljava/util/ArrayList;

    .line 117
    .line 118
    const/16 v3, 0xa

    .line 119
    .line 120
    invoke-static {v2, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    invoke-direct {p0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    if-eqz v3, :cond_6

    .line 136
    .line 137
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    check-cast v3, Ljava/lang/String;

    .line 142
    .line 143
    sget-object v4, Ly9/c;->b:Ljava/util/Map;

    .line 144
    .line 145
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    check-cast v4, Ljava/lang/String;

    .line 150
    .line 151
    if-eqz v4, :cond_5

    .line 152
    .line 153
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 154
    .line 155
    .line 156
    move-result v5

    .line 157
    if-nez v5, :cond_4

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_4
    move-object v3, v4

    .line 161
    :cond_5
    :goto_3
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_6
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    if-eqz v0, :cond_7

    .line 169
    .line 170
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 171
    .line 172
    new-array v2, v6, [Ljava/lang/String;

    .line 173
    .line 174
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    check-cast p0, [Ljava/lang/String;

    .line 179
    .line 180
    invoke-virtual {v0, v1, p0}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    check-cast p0, Ljava/util/Map;

    .line 185
    .line 186
    return-object p0

    .line 187
    :cond_7
    return-object v1
.end method

.method public static e(Ljk/A;)Z
    .locals 3

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getBag()Lcom/apple/android/music/storeapi/model/Bag;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    const-string v2, "sign-sap-request"

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/util/Map;

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_1
    :try_start_0
    iget-object p0, p0, Ljk/A;->a:Ljk/u;

    .line 27
    .line 28
    iget-object p0, p0, Ljk/u;->i:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 31
    .line 32
    .line 33
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p0

    .line 36
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    :goto_0
    instance-of v2, p0, Lai/q$a;

    .line 41
    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    move-object v1, p0

    .line 46
    :goto_1
    check-cast v1, Landroid/net/Uri;

    .line 47
    .line 48
    if-nez v1, :cond_3

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_3
    new-instance p0, Lob/e;

    .line 52
    .line 53
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v2}, Llb/b;->h()Llb/b$b;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    iget-object v2, v2, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 62
    .line 63
    invoke-direct {p0, v2}, Lob/e;-><init>(Lcom/apple/android/music/foothill/impl/e;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v1, v0}, Lob/e;->i(Landroid/net/Uri;Ljava/util/Map;)Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    return p0

    .line 71
    :cond_4
    :goto_2
    const/4 p0, 0x0

    .line 72
    return p0
.end method


# virtual methods
.method public final a(Lok/f;)Ljk/D;
    .locals 6

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    iget-object v0, p1, Lok/f;->e:Ljk/A;

    .line 17
    .line 18
    if-eqz p0, :cond_6

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getHasSignedActions()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    const/4 v1, 0x1

    .line 25
    if-ne p0, v1, :cond_6

    .line 26
    .line 27
    iget-object p0, v0, Ljk/A;->b:Ljava/lang/String;

    .line 28
    .line 29
    const-string v1, "GET"

    .line 30
    .line 31
    invoke-virtual {p0, v1}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    const-string v2, "POST"

    .line 36
    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0, v2}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_0

    .line 44
    .line 45
    const-string v1, "PUT"

    .line 46
    .line 47
    invoke-virtual {p0, v1}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_0

    .line 52
    .line 53
    const-string v1, "DELETE"

    .line 54
    .line 55
    invoke-virtual {p0, v1}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_0

    .line 60
    .line 61
    const-string v1, "PATCH"

    .line 62
    .line 63
    invoke-virtual {p0, v1}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_6

    .line 68
    .line 69
    :cond_0
    iget-object p0, v0, Ljk/A;->a:Ljk/u;

    .line 70
    .line 71
    invoke-static {p0}, Ly9/c;->d(Ljk/u;)Ljava/util/Map;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-eqz p0, :cond_6

    .line 76
    .line 77
    invoke-virtual {v0}, Ljk/A;->b()Ljk/A$a;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    sget-object v0, Ly9/c;->a:Ljava/text/SimpleDateFormat;

    .line 82
    .line 83
    new-instance v1, Ljava/util/Date;

    .line 84
    .line 85
    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const-string v1, "format(...)"

    .line 93
    .line 94
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    const-string v1, "X-Request-TimeStamp"

    .line 98
    .line 99
    invoke-virtual {p0, v1, v0}, Ljk/A$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0}, Ljk/A$a;->b()Ljk/A;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    iget-object p0, v0, Ljk/A;->a:Ljk/u;

    .line 107
    .line 108
    invoke-static {p0}, Ly9/c;->d(Ljk/u;)Ljava/util/Map;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    const-string v1, ""

    .line 113
    .line 114
    sget-object v3, Lei/f;->a:Lei/f;

    .line 115
    .line 116
    const/4 v4, 0x0

    .line 117
    if-eqz p0, :cond_3

    .line 118
    .line 119
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-eqz v5, :cond_1

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_1
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    :try_start_0
    invoke-static {v0, p0}, Ly9/c;->b(Ljk/A;Ljava/util/Map;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    new-instance v2, Ly9/b;

    .line 138
    .line 139
    invoke-direct {v2, p0, v4}, Ly9/b;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 140
    .line 141
    .line 142
    invoke-static {v3, v2}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    check-cast p0, Ljava/lang/String;
    :try_end_0
    .catch LR8/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 147
    .line 148
    if-nez p0, :cond_2

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_2
    move-object v1, p0

    .line 152
    :goto_0
    move-object v4, v1

    .line 153
    goto :goto_2

    .line 154
    :cond_3
    :goto_1
    iget-object p0, v0, Ljk/A;->b:Ljava/lang/String;

    .line 155
    .line 156
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result p0

    .line 160
    if-eqz p0, :cond_4

    .line 161
    .line 162
    invoke-static {v0}, Ly9/c;->e(Ljk/A;)Z

    .line 163
    .line 164
    .line 165
    move-result p0

    .line 166
    if-eqz p0, :cond_4

    .line 167
    .line 168
    invoke-static {v0}, Ly9/c;->c(Ljk/A;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    if-lez v2, :cond_4

    .line 177
    .line 178
    :try_start_1
    new-instance v2, Ly9/b;

    .line 179
    .line 180
    invoke-direct {v2, p0, v4}, Ly9/b;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 181
    .line 182
    .line 183
    invoke-static {v3, v2}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    check-cast p0, Ljava/lang/String;
    :try_end_1
    .catch LR8/b; {:try_start_1 .. :try_end_1} :catch_0

    .line 188
    .line 189
    if-nez p0, :cond_2

    .line 190
    .line 191
    goto :goto_0

    .line 192
    :catch_0
    :cond_4
    :goto_2
    if-eqz v4, :cond_6

    .line 193
    .line 194
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 195
    .line 196
    .line 197
    move-result p0

    .line 198
    if-nez p0, :cond_5

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_5
    invoke-virtual {v0}, Ljk/A;->b()Ljk/A$a;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    const-string v0, "X-Apple-ActionSignature"

    .line 206
    .line 207
    invoke-virtual {p0, v0, v4}, Ljk/A$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {p0}, Ljk/A$a;->b()Ljk/A;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    :cond_6
    :goto_3
    invoke-virtual {p1, v0}, Lok/f;->b(Ljk/A;)Ljk/D;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    iget-object p1, p0, Ljk/D;->a:Ljk/A;

    .line 219
    .line 220
    iget-object p1, p1, Ljk/A;->a:Ljk/u;

    .line 221
    .line 222
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 223
    .line 224
    .line 225
    return-object p0
.end method
