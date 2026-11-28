.class public final Lxa/d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource$loadInternal$2"
    f = "PathRoomPositionalDataSource.kt"
    l = {
        0xbd
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Z

.field public final synthetic d:Lxa/b;

.field public final synthetic e:Ljava/lang/Integer;

.field public final synthetic f:Ljava/lang/Integer;

.field public final synthetic g:Z

.field public final synthetic h:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLxa/b;Ljava/lang/Integer;Ljava/lang/Integer;ZLkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Lxa/b;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Z",
            "Lkotlin/jvm/internal/F<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lxa/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lxa/d;->b:Ljava/lang/String;

    .line 2
    .line 3
    iput-boolean p2, p0, Lxa/d;->c:Z

    .line 4
    .line 5
    iput-object p3, p0, Lxa/d;->d:Lxa/b;

    .line 6
    .line 7
    iput-object p4, p0, Lxa/d;->e:Ljava/lang/Integer;

    .line 8
    .line 9
    iput-object p5, p0, Lxa/d;->f:Ljava/lang/Integer;

    .line 10
    .line 11
    iput-boolean p6, p0, Lxa/d;->g:Z

    .line 12
    .line 13
    iput-object p7, p0, Lxa/d;->h:Lkotlin/jvm/internal/F;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/d;

    .line 2
    .line 3
    iget-object v7, p0, Lxa/d;->h:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iget-object v1, p0, Lxa/d;->b:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v5, p0, Lxa/d;->f:Ljava/lang/Integer;

    .line 8
    .line 9
    iget-boolean v2, p0, Lxa/d;->c:Z

    .line 10
    .line 11
    iget-object v3, p0, Lxa/d;->d:Lxa/b;

    .line 12
    .line 13
    iget-object v4, p0, Lxa/d;->e:Ljava/lang/Integer;

    .line 14
    .line 15
    iget-boolean v6, p0, Lxa/d;->g:Z

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Lxa/d;-><init>(Ljava/lang/String;ZLxa/b;Ljava/lang/Integer;Ljava/lang/Integer;ZLkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lxa/d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lxa/d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lxa/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lxa/d;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 26
    .line 27
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 28
    .line 29
    .line 30
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;->FROM_PATH:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;

    .line 31
    .line 32
    iget-object v3, p0, Lxa/d;->b:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p1, v1, v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withGroup(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 35
    .line 36
    .line 37
    iget-boolean v1, p0, Lxa/d;->c:Z

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    const-string v1, "platform"

    .line 42
    .line 43
    const-string v3, "android"

    .line 44
    .line 45
    invoke-static {v1, v3}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    iget-object v1, p0, Lxa/d;->d:Lxa/b;

    .line 51
    .line 52
    iget-object v3, v1, Lxa/b;->d:Ljava/util/Map;

    .line 53
    .line 54
    iget-object v4, p0, Lxa/d;->e:Ljava/lang/Integer;

    .line 55
    .line 56
    iget-object v5, p0, Lxa/d;->f:Ljava/lang/Integer;

    .line 57
    .line 58
    invoke-static {v3}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    if-eqz v4, :cond_3

    .line 63
    .line 64
    const-string v6, "offset"

    .line 65
    .line 66
    invoke-virtual {v4}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-interface {v3, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    :cond_3
    iget-boolean v4, v1, Lxa/b;->g:Z

    .line 74
    .line 75
    if-eqz v4, :cond_4

    .line 76
    .line 77
    const-string v4, "limit[contents]"

    .line 78
    .line 79
    invoke-virtual {v5}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    invoke-interface {v3, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_4
    const-string v4, "limit"

    .line 88
    .line 89
    invoke-virtual {v5}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    invoke-interface {v3, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    :goto_0
    iput-object v3, v1, Lxa/b;->d:Ljava/util/Map;

    .line 97
    .line 98
    iget-object v1, p0, Lxa/d;->d:Lxa/b;

    .line 99
    .line 100
    iget-object v1, v1, Lxa/b;->d:Ljava/util/Map;

    .line 101
    .line 102
    :goto_1
    sget-object v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 103
    .line 104
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    iput v2, p0, Lxa/d;->a:I

    .line 113
    .line 114
    invoke-interface {v3, p1, v1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->getGroupResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    if-ne p1, v0, :cond_5

    .line 119
    .line 120
    return-object v0

    .line 121
    :cond_5
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 122
    .line 123
    iget-object v0, p0, Lxa/d;->d:Lxa/b;

    .line 124
    .line 125
    iget-boolean v1, p0, Lxa/d;->c:Z

    .line 126
    .line 127
    const-string v3, "contents"

    .line 128
    .line 129
    const/4 v4, 0x0

    .line 130
    if-nez v1, :cond_7

    .line 131
    .line 132
    iget-boolean v1, v0, Lxa/b;->g:Z

    .line 133
    .line 134
    if-eqz v1, :cond_7

    .line 135
    .line 136
    if-eqz p1, :cond_6

    .line 137
    .line 138
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    if-eqz v1, :cond_6

    .line 143
    .line 144
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 149
    .line 150
    if-eqz v1, :cond_6

    .line 151
    .line 152
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    if-eqz v1, :cond_6

    .line 157
    .line 158
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 163
    .line 164
    if-eqz v1, :cond_6

    .line 165
    .line 166
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    goto :goto_3

    .line 171
    :cond_6
    move-object v1, v4

    .line 172
    goto :goto_3

    .line 173
    :cond_7
    if-eqz p1, :cond_6

    .line 174
    .line 175
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getNext()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    :goto_3
    iput-object v1, v0, Lxa/b;->i:Ljava/lang/String;

    .line 180
    .line 181
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 182
    .line 183
    invoke-direct {v0}, Lkotlin/jvm/internal/B;-><init>()V

    .line 184
    .line 185
    .line 186
    iget-boolean v1, p0, Lxa/d;->c:Z

    .line 187
    .line 188
    if-nez v1, :cond_9

    .line 189
    .line 190
    iget-object v1, p0, Lxa/d;->d:Lxa/b;

    .line 191
    .line 192
    iget-object v1, v1, Lxa/b;->d:Ljava/util/Map;

    .line 193
    .line 194
    const-string v5, "omit[resource]"

    .line 195
    .line 196
    invoke-interface {v1, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-eqz v1, :cond_8

    .line 201
    .line 202
    iget-object v1, p0, Lxa/d;->d:Lxa/b;

    .line 203
    .line 204
    iget-boolean v1, v1, Lxa/b;->g:Z

    .line 205
    .line 206
    if-eqz v1, :cond_9

    .line 207
    .line 208
    :cond_8
    if-eqz p1, :cond_a

    .line 209
    .line 210
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    if-eqz v1, :cond_a

    .line 215
    .line 216
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 221
    .line 222
    if-eqz v1, :cond_a

    .line 223
    .line 224
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    if-eqz v1, :cond_a

    .line 229
    .line 230
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 235
    .line 236
    if-eqz v1, :cond_a

    .line 237
    .line 238
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    if-eqz v1, :cond_a

    .line 243
    .line 244
    iget-object v3, p0, Lxa/d;->h:Lkotlin/jvm/internal/F;

    .line 245
    .line 246
    iput-boolean v2, v0, Lkotlin/jvm/internal/B;->a:Z

    .line 247
    .line 248
    invoke-static {v1}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    iput-object v1, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 253
    .line 254
    goto :goto_4

    .line 255
    :cond_9
    if-eqz p1, :cond_a

    .line 256
    .line 257
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    if-eqz v1, :cond_a

    .line 262
    .line 263
    iget-object v3, p0, Lxa/d;->h:Lkotlin/jvm/internal/F;

    .line 264
    .line 265
    iput-boolean v2, v0, Lkotlin/jvm/internal/B;->a:Z

    .line 266
    .line 267
    invoke-static {v1}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    iput-object v1, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 272
    .line 273
    :cond_a
    :goto_4
    iget-boolean v0, v0, Lkotlin/jvm/internal/B;->a:Z

    .line 274
    .line 275
    if-eqz v0, :cond_b

    .line 276
    .line 277
    iget-object p0, p0, Lxa/d;->d:Lxa/b;

    .line 278
    .line 279
    iget-object p0, p0, Lxa/b;->e:Landroidx/lifecycle/MutableLiveData;

    .line 280
    .line 281
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 282
    .line 283
    sget-object v0, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 284
    .line 285
    invoke-direct {p1, v0, v4, v4}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 292
    .line 293
    return-object p0

    .line 294
    :cond_b
    if-eqz p1, :cond_c

    .line 295
    .line 296
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    if-eqz p1, :cond_c

    .line 301
    .line 302
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Error;

    .line 307
    .line 308
    goto :goto_5

    .line 309
    :cond_c
    move-object p1, v4

    .line 310
    :goto_5
    if-eqz p1, :cond_d

    .line 311
    .line 312
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Error;->getCode()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v4

    .line 316
    :cond_d
    const-string v0, "40403"

    .line 317
    .line 318
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    move-result v0

    .line 322
    if-eqz v0, :cond_e

    .line 323
    .line 324
    iget-object p0, p0, Lxa/d;->b:Ljava/lang/String;

    .line 325
    .line 326
    const-string p1, "loadInternal(): End of data pagination reached for "

    .line 327
    .line 328
    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object p0

    .line 332
    const-string p1, "b"

    .line 333
    .line 334
    invoke-static {p1, p0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 335
    .line 336
    .line 337
    move-result p0

    .line 338
    new-instance p1, Ljava/lang/Integer;

    .line 339
    .line 340
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 341
    .line 342
    .line 343
    return-object p1

    .line 344
    :cond_e
    new-instance v0, Ljava/lang/Exception;

    .line 345
    .line 346
    new-instance v1, Ljava/lang/StringBuilder;

    .line 347
    .line 348
    const-string v2, "Unable to find array of entities in the response. Error: "

    .line 349
    .line 350
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object p1

    .line 360
    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    iget-boolean p1, p0, Lxa/d;->g:Z

    .line 367
    .line 368
    if-eqz p1, :cond_f

    .line 369
    .line 370
    iget-object p0, p0, Lxa/d;->d:Lxa/b;

    .line 371
    .line 372
    iget-object p0, p0, Lxa/b;->e:Landroidx/lifecycle/MutableLiveData;

    .line 373
    .line 374
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 375
    .line 376
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 377
    .line 378
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 379
    .line 380
    invoke-direct {p1, v1, v2, v0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 384
    .line 385
    .line 386
    return-object v2

    .line 387
    :cond_f
    throw v0
.end method
