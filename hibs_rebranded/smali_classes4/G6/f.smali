.class public LG6/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG6/f$e;,
        LG6/f$d;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(LG6/h;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG6/h;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, LG6/g;->k()LG6/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, LG6/g;->t(Z)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    iget v1, p0, LG6/h;->c:I

    .line 17
    .line 18
    iget-object v2, p0, LG6/h;->b:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v3, p0, LG6/h;->d:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v4, p0, LG6/h;->g:[Ljava/lang/String;

    .line 23
    .line 24
    iget-object p0, p0, LG6/h;->f:Ljava/lang/String;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x0

    .line 28
    const/4 v1, -0x1

    .line 29
    move-object p0, v2

    .line 30
    move-object v3, p0

    .line 31
    move-object v4, v3

    .line 32
    :goto_0
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    const-class v6, Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;

    .line 37
    .line 38
    if-eqz v5, :cond_4

    .line 39
    .line 40
    if-lez v1, :cond_2

    .line 41
    .line 42
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_1

    .line 47
    .line 48
    new-instance p0, Lcom/activeandroid/query/Select;

    .line 49
    .line 50
    invoke-direct {p0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0, v6}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {p0, v1}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p0, v3}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    goto/16 :goto_1

    .line 74
    .line 75
    :cond_1
    new-instance p0, Lcom/activeandroid/query/Select;

    .line 76
    .line 77
    filled-new-array {v2}, [Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-direct {p0, v2}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-virtual {p0, v6}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-virtual {p0, v1}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-virtual {p0, v3}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    goto/16 :goto_1

    .line 105
    .line 106
    :cond_2
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 107
    .line 108
    .line 109
    move-result p0

    .line 110
    if-eqz p0, :cond_3

    .line 111
    .line 112
    new-instance p0, Lcom/activeandroid/query/Select;

    .line 113
    .line 114
    invoke-direct {p0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-virtual {p0, v6}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-virtual {p0, v3}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    goto/16 :goto_1

    .line 134
    .line 135
    :cond_3
    new-instance p0, Lcom/activeandroid/query/Select;

    .line 136
    .line 137
    filled-new-array {v2}, [Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-direct {p0, v1}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-virtual {p0, v6}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    invoke-virtual {p0, v3}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    goto/16 :goto_1

    .line 161
    .line 162
    :cond_4
    if-lez v1, :cond_6

    .line 163
    .line 164
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    if-eqz v5, :cond_5

    .line 169
    .line 170
    new-instance v2, Lcom/activeandroid/query/Select;

    .line 171
    .line 172
    invoke-direct {v2}, Lcom/activeandroid/query/Select;-><init>()V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v2}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    invoke-virtual {v2, v6}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-virtual {v2, p0, v4}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    invoke-virtual {p0, v1}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    invoke-virtual {p0, v3}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    goto :goto_1

    .line 200
    :cond_5
    new-instance v5, Lcom/activeandroid/query/Select;

    .line 201
    .line 202
    filled-new-array {v2}, [Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    invoke-direct {v5, v2}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v5}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    invoke-virtual {v2, v6}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    invoke-virtual {v2, p0, v4}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    invoke-virtual {p0, v1}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    invoke-virtual {p0, v3}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    goto :goto_1

    .line 234
    :cond_6
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    if-eqz v1, :cond_7

    .line 239
    .line 240
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 241
    .line 242
    invoke-direct {v1}, Lcom/activeandroid/query/Select;-><init>()V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v1}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    invoke-virtual {v1, v6}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-virtual {v1, p0, v4}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    invoke-virtual {p0, v3}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 258
    .line 259
    .line 260
    move-result-object p0

    .line 261
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 262
    .line 263
    .line 264
    move-result-object p0

    .line 265
    goto :goto_1

    .line 266
    :cond_7
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 267
    .line 268
    filled-new-array {v2}, [Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    invoke-direct {v1, v2}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v1}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    invoke-virtual {v1, v6}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    invoke-virtual {v1, p0, v4}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 284
    .line 285
    .line 286
    move-result-object p0

    .line 287
    invoke-virtual {p0, v3}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 288
    .line 289
    .line 290
    move-result-object p0

    .line 291
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    :goto_1
    invoke-static {}, LG6/g;->k()LG6/g;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    const/4 v2, 0x1

    .line 300
    invoke-virtual {v1, v2}, LG6/g;->t(Z)V

    .line 301
    .line 302
    .line 303
    if-eqz p0, :cond_8

    .line 304
    .line 305
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 306
    .line 307
    .line 308
    move-result v1

    .line 309
    if-lez v1, :cond_8

    .line 310
    .line 311
    invoke-interface {v0, p0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 312
    .line 313
    .line 314
    :cond_8
    return-object v0
.end method

.method public static b(LG6/h;LG6/f$e;)V
    .locals 2

    .line 1
    invoke-static {}, LG6/g;->k()LG6/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LG6/g;->r()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {p0}, LG6/f;->a(LG6/h;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-interface {p1, p0}, LG6/f$e;->updateUI(Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-static {}, LG6/g;->k()LG6/g;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, LG6/f$a;

    .line 26
    .line 27
    invoke-direct {v1, p0, p1}, LG6/f$a;-><init>(Ljava/lang/Object;LG6/f$e;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, LG6/g;->c(LG6/i;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    :goto_0
    return-void
.end method

.method public static c(LG6/h;LG6/f$d;)V
    .locals 2

    .line 1
    invoke-static {}, LG6/g;->k()LG6/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LG6/g;->r()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, LG6/f$b;

    .line 12
    .line 13
    invoke-direct {v0, p1, p0}, LG6/f$b;-><init>(LG6/f$d;LG6/h;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    new-array p0, p0, [Ljava/lang/Void;

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {}, LG6/g;->k()LG6/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, LG6/f$c;

    .line 28
    .line 29
    invoke-direct {v1, p0, p1}, LG6/f$c;-><init>(Ljava/lang/Object;LG6/f$d;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, LG6/g;->c(LG6/i;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method public static synthetic d(LG6/h;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, LG6/f;->a(LG6/h;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
