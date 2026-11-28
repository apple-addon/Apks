.class public final LF9/q;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF9/q$a;
    }
.end annotation


# static fields
.field public static final a:LF9/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LF9/q;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LF9/q;->a:LF9/q;

    .line 7
    .line 8
    return-void
.end method

.method public static a(ILjava/util/List;)LF9/q$a;
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    if-eqz p1, :cond_5

    .line 12
    .line 13
    check-cast p1, Ljava/lang/Iterable;

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v2, 0x0

    .line 20
    move v3, v2

    .line 21
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_5

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    add-int/lit8 v5, v3, 0x1

    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    if-ltz v3, :cond_4

    .line 35
    .line 36
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 37
    .line 38
    const/4 v7, 0x1

    .line 39
    invoke-static {v4, v6, v7, v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-static {v4}, LM6/d;->a(Lcom/apple/android/music/model/CollectionItemView;)LM6/d;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    if-eqz v6, :cond_3

    .line 48
    .line 49
    if-eqz v4, :cond_3

    .line 50
    .line 51
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    if-eq p0, v7, :cond_2

    .line 55
    .line 56
    const/4 v7, 0x2

    .line 57
    if-eq p0, v7, :cond_1

    .line 58
    .line 59
    const/4 v3, 0x3

    .line 60
    if-eq p0, v3, :cond_0

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_0
    invoke-virtual {v6, v2}, LM6/d;->f(I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v6, v3}, LM6/d;->g(I)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-virtual {v6, v7}, LM6/d;->g(I)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getPinAction()I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    invoke-virtual {v6, v4}, LM6/d;->f(I)V

    .line 78
    .line 79
    .line 80
    iget-object v4, v6, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 81
    .line 82
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-virtual {v4, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;->setPinNewPosition(I)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getPinAction()I

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    invoke-virtual {v6, v3}, LM6/d;->f(I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v6, v7}, LM6/d;->g(I)V

    .line 98
    .line 99
    .line 100
    :goto_1
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    :cond_3
    move v3, v5

    .line 104
    goto :goto_0

    .line 105
    :cond_4
    invoke-static {}, Lbi/o;->z()V

    .line 106
    .line 107
    .line 108
    throw v6

    .line 109
    :cond_5
    new-instance p0, LF9/q$a;

    .line 110
    .line 111
    invoke-direct {p0, v0, v1}, LF9/q$a;-><init>(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 112
    .line 113
    .line 114
    return-object p0
.end method


# virtual methods
.method public final b(Ljava/util/ArrayList;Ljava/util/List;Lgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p3, LF9/r;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LF9/r;

    .line 7
    .line 8
    iget v1, v0, LF9/r;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LF9/r;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LF9/r;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LF9/r;-><init>(LF9/q;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LF9/r;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LF9/r;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_5

    .line 40
    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 53
    .line 54
    .line 55
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    new-instance p0, Ljava/util/ArrayList;

    .line 59
    .line 60
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_6

    .line 72
    .line 73
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    move-object v4, v3

    .line 78
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 79
    .line 80
    move-object v5, p2

    .line 81
    check-cast v5, Ljava/lang/Iterable;

    .line 82
    .line 83
    instance-of v6, v5, Ljava/util/Collection;

    .line 84
    .line 85
    if-eqz v6, :cond_3

    .line 86
    .line 87
    move-object v6, v5

    .line 88
    check-cast v6, Ljava/util/Collection;

    .line 89
    .line 90
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    if-eqz v6, :cond_3

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_3
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    :cond_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    if-eqz v6, :cond_5

    .line 106
    .line 107
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 112
    .line 113
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v7

    .line 121
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    if-eqz v6, :cond_4

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_5
    :goto_2
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_6
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 133
    .line 134
    .line 135
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 136
    .line 137
    .line 138
    invoke-static {p1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 143
    .line 144
    .line 145
    move-object v3, p2

    .line 146
    check-cast v3, Ljava/lang/Iterable;

    .line 147
    .line 148
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    const/4 v4, 0x0

    .line 153
    move v5, v4

    .line 154
    move v6, v5

    .line 155
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 156
    .line 157
    .line 158
    move-result v7

    .line 159
    if-eqz v7, :cond_8

    .line 160
    .line 161
    add-int/lit8 v7, v6, 0x1

    .line 162
    .line 163
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 168
    .line 169
    .line 170
    move-result v8

    .line 171
    const/4 v9, -0x1

    .line 172
    if-eq v8, v9, :cond_7

    .line 173
    .line 174
    if-eq v8, v6, :cond_7

    .line 175
    .line 176
    move v5, v2

    .line 177
    :cond_7
    move v6, v7

    .line 178
    goto :goto_3

    .line 179
    :cond_8
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    if-nez v1, :cond_9

    .line 187
    .line 188
    if-nez v5, :cond_9

    .line 189
    .line 190
    move v4, v2

    .line 191
    :cond_9
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 196
    .line 197
    .line 198
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 199
    .line 200
    .line 201
    const/4 v1, 0x3

    .line 202
    if-eqz v4, :cond_a

    .line 203
    .line 204
    invoke-static {v1, p0}, LF9/q;->a(ILjava/util/List;)LF9/q$a;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    goto :goto_4

    .line 209
    :cond_a
    if-eqz v5, :cond_b

    .line 210
    .line 211
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 212
    .line 213
    .line 214
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 215
    .line 216
    .line 217
    invoke-static {v1, p1}, LF9/q;->a(ILjava/util/List;)LF9/q$a;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    iget-object p1, p0, LF9/q$a;->a:Ljava/util/ArrayList;

    .line 222
    .line 223
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 224
    .line 225
    .line 226
    invoke-static {v2, p2}, LF9/q;->a(ILjava/util/List;)LF9/q$a;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    iget-object v1, p2, LF9/q$a;->a:Ljava/util/ArrayList;

    .line 231
    .line 232
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 233
    .line 234
    .line 235
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 236
    .line 237
    .line 238
    iget-object p1, p0, LF9/q$a;->b:Ljava/util/ArrayList;

    .line 239
    .line 240
    iget-object p2, p2, LF9/q$a;->b:Ljava/util/ArrayList;

    .line 241
    .line 242
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 243
    .line 244
    .line 245
    goto :goto_4

    .line 246
    :cond_b
    const/4 p0, 0x0

    .line 247
    :goto_4
    if-eqz p0, :cond_c

    .line 248
    .line 249
    iget-object p1, p0, LF9/q$a;->a:Ljava/util/ArrayList;

    .line 250
    .line 251
    if-eqz p1, :cond_c

    .line 252
    .line 253
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 254
    .line 255
    .line 256
    move-result p1

    .line 257
    new-instance p2, Ljava/lang/Integer;

    .line 258
    .line 259
    invoke-direct {p2, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 260
    .line 261
    .line 262
    :cond_c
    if-eqz p0, :cond_d

    .line 263
    .line 264
    iget-object p1, p0, LF9/q$a;->b:Ljava/util/ArrayList;

    .line 265
    .line 266
    if-eqz p1, :cond_d

    .line 267
    .line 268
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 269
    .line 270
    .line 271
    move-result p1

    .line 272
    new-instance p2, Ljava/lang/Integer;

    .line 273
    .line 274
    invoke-direct {p2, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 275
    .line 276
    .line 277
    :cond_d
    if-eqz p0, :cond_10

    .line 278
    .line 279
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    if-eqz p1, :cond_f

    .line 284
    .line 285
    iget-object p2, p0, LF9/q$a;->a:Ljava/util/ArrayList;

    .line 286
    .line 287
    iget-object p0, p0, LF9/q$a;->b:Ljava/util/ArrayList;

    .line 288
    .line 289
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 290
    .line 291
    invoke-virtual {p1, p2, p0}, Lcom/apple/android/medialibrary/library/a;->s(Ljava/util/List;Ljava/util/List;)Lzh/m;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    iput v2, v0, LF9/r;->c:I

    .line 296
    .line 297
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    if-ne p0, p3, :cond_e

    .line 302
    .line 303
    return-object p3

    .line 304
    :cond_e
    :goto_5
    const-string p1, "toSuspendable(...)"

    .line 305
    .line 306
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    check-cast p0, Lcom/apple/android/medialibrary/results/c;

    .line 310
    .line 311
    iget-object p0, p0, Lcom/apple/android/medialibrary/results/c;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 312
    .line 313
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 314
    .line 315
    .line 316
    move-result-object p0

    .line 317
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    goto :goto_6

    .line 321
    :cond_f
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 322
    .line 323
    return-object p0

    .line 324
    :cond_10
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 325
    .line 326
    return-object p0
.end method
