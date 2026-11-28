.class public final LC9/j;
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
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$queryOfflineItems$2"
    f = "MediaLibraryUtils.kt"
    l = {
        0x102
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p0, LC9/j;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-direct {p0, v0, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, LC9/j;->b:Ljava/lang/Object;

    .line 8
    .line 9
    return-object p0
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
    invoke-virtual {p0, p1, p2}, LC9/j;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LC9/j;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LC9/j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x1

    .line 4
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 5
    .line 6
    iget v4, p0, LC9/j;->a:I

    .line 7
    .line 8
    const/4 v5, 0x0

    .line 9
    if-eqz v4, :cond_1

    .line 10
    .line 11
    if-ne v4, v2, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, LC9/j;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, LNj/G;

    .line 16
    .line 17
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    goto/16 :goto_0

    .line 21
    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto/16 :goto_2

    .line 24
    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, LC9/j;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, LNj/G;

    .line 39
    .line 40
    :try_start_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    if-eqz v4, :cond_3

    .line 45
    .line 46
    check-cast v4, Lcom/apple/android/medialibrary/library/a;

    .line 47
    .line 48
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-ne v6, v2, :cond_3

    .line 53
    .line 54
    invoke-static {}, LC9/e;->b()LN6/f;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    invoke-virtual {v4, v6}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    invoke-static {}, LC9/e;->c()LN6/f;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    invoke-virtual {v4, v7}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 67
    .line 68
    .line 69
    sget-object v7, Lcom/apple/android/music/model/AudioCapability;->Undefined:Lcom/apple/android/music/model/AudioCapability;

    .line 70
    .line 71
    invoke-virtual {v7}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    invoke-static {v7}, LC9/e;->e(I)LN6/a;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    invoke-virtual {v4, v7}, Lcom/apple/android/medialibrary/library/a;->v(LN6/g;)Lzh/m;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    sget-object v8, Lcom/apple/android/music/model/AudioCapability;->Lossless:Lcom/apple/android/music/model/AudioCapability;

    .line 84
    .line 85
    invoke-virtual {v8}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    .line 86
    .line 87
    .line 88
    move-result v8

    .line 89
    sget-object v9, Lcom/apple/android/music/model/AudioCapability;->HiResLossless:Lcom/apple/android/music/model/AudioCapability;

    .line 90
    .line 91
    invoke-virtual {v9}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    .line 92
    .line 93
    .line 94
    move-result v9

    .line 95
    or-int/2addr v8, v9

    .line 96
    invoke-static {v8}, LC9/e;->e(I)LN6/a;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    invoke-virtual {v4, v8}, Lcom/apple/android/medialibrary/library/a;->v(LN6/g;)Lzh/m;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    sget-object v9, Lcom/apple/android/music/model/AudioCapability;->DolbyAtmos:Lcom/apple/android/music/model/AudioCapability;

    .line 105
    .line 106
    invoke-virtual {v9}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    .line 107
    .line 108
    .line 109
    move-result v9

    .line 110
    invoke-static {v9}, LC9/e;->e(I)LN6/a;

    .line 111
    .line 112
    .line 113
    move-result-object v9

    .line 114
    invoke-virtual {v4, v9}, Lcom/apple/android/medialibrary/library/a;->v(LN6/g;)Lzh/m;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    new-instance v10, LN6/i$a;

    .line 119
    .line 120
    invoke-direct {v10}, LN6/i$a;-><init>()V

    .line 121
    .line 122
    .line 123
    sget-object v11, LN6/g$a;->Downloaded:LN6/g$a;

    .line 124
    .line 125
    iput-object v11, v10, LN6/h$a;->c:LN6/g$a;

    .line 126
    .line 127
    iput-boolean v2, v10, LN6/h$a;->f:Z

    .line 128
    .line 129
    invoke-virtual {v10}, LN6/i$a;->a()LN6/g;

    .line 130
    .line 131
    .line 132
    move-result-object v10

    .line 133
    invoke-virtual {v4, v10}, Lcom/apple/android/medialibrary/library/a;->R(LN6/g;)Lzh/m;

    .line 134
    .line 135
    .line 136
    move-result-object v10

    .line 137
    new-instance v11, LN6/i$a;

    .line 138
    .line 139
    invoke-direct {v11}, LN6/i$a;-><init>()V

    .line 140
    .line 141
    .line 142
    sget-object v12, LN6/i$b;->PERSONALIZED_PLAYLISTS:LN6/i$b;

    .line 143
    .line 144
    invoke-virtual {v11, v12}, LN6/i$a;->b(LN6/i$b;)V

    .line 145
    .line 146
    .line 147
    sget-object v12, LN6/g$a;->None:LN6/g$a;

    .line 148
    .line 149
    iput-object v12, v11, LN6/h$a;->c:LN6/g$a;

    .line 150
    .line 151
    iput-boolean v2, v11, LN6/h$a;->f:Z

    .line 152
    .line 153
    invoke-virtual {v11}, LN6/i$a;->a()LN6/g;

    .line 154
    .line 155
    .line 156
    move-result-object v11

    .line 157
    invoke-virtual {v4, v11}, Lcom/apple/android/medialibrary/library/a;->R(LN6/g;)Lzh/m;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 158
    .line 159
    .line 160
    :try_start_2
    new-instance v4, LC9/j$a;

    .line 161
    .line 162
    invoke-direct {v4, v7, v5}, LC9/j$a;-><init>(Lzh/m;Lkotlin/coroutines/Continuation;)V

    .line 163
    .line 164
    .line 165
    invoke-static {p1, v5, v5, v4, v1}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    new-instance v7, LC9/j$b;

    .line 170
    .line 171
    invoke-direct {v7, v10, v5}, LC9/j$b;-><init>(Lzh/m;Lkotlin/coroutines/Continuation;)V

    .line 172
    .line 173
    .line 174
    invoke-static {p1, v5, v5, v7, v1}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    new-instance v10, LC9/j$c;

    .line 179
    .line 180
    invoke-direct {v10, v8, v5}, LC9/j$c;-><init>(Lzh/m;Lkotlin/coroutines/Continuation;)V

    .line 181
    .line 182
    .line 183
    invoke-static {p1, v5, v5, v10, v1}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 184
    .line 185
    .line 186
    move-result-object v8

    .line 187
    new-instance v10, LC9/j$d;

    .line 188
    .line 189
    invoke-direct {v10, v9, v5}, LC9/j$d;-><init>(Lzh/m;Lkotlin/coroutines/Continuation;)V

    .line 190
    .line 191
    .line 192
    invoke-static {p1, v5, v5, v10, v1}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 193
    .line 194
    .line 195
    move-result-object v9

    .line 196
    new-instance v10, LC9/j$e;

    .line 197
    .line 198
    invoke-direct {v10, v6, v5}, LC9/j$e;-><init>(Lzh/m;Lkotlin/coroutines/Continuation;)V

    .line 199
    .line 200
    .line 201
    invoke-static {p1, v5, v5, v10, v1}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    const/4 v10, 0x5

    .line 206
    new-array v10, v10, [LNj/N;

    .line 207
    .line 208
    aput-object v4, v10, v0

    .line 209
    .line 210
    aput-object v7, v10, v2

    .line 211
    .line 212
    const/4 v4, 0x2

    .line 213
    aput-object v8, v10, v4

    .line 214
    .line 215
    aput-object v9, v10, v1

    .line 216
    .line 217
    const/4 v1, 0x4

    .line 218
    aput-object v6, v10, v1

    .line 219
    .line 220
    invoke-static {v10}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    check-cast v1, Ljava/util/Collection;

    .line 225
    .line 226
    iput-object p1, p0, LC9/j;->b:Ljava/lang/Object;

    .line 227
    .line 228
    iput v2, p0, LC9/j;->a:I

    .line 229
    .line 230
    invoke-static {v1, p0}, LG/b;->d(Ljava/util/Collection;Lgi/i;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 234
    if-ne p0, v3, :cond_2

    .line 235
    .line 236
    return-object v3

    .line 237
    :cond_2
    move-object v13, p1

    .line 238
    move-object p1, p0

    .line 239
    move-object p0, v13

    .line 240
    :goto_0
    :try_start_3
    check-cast p1, Ljava/util/List;

    .line 241
    .line 242
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 243
    .line 244
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>()V

    .line 245
    .line 246
    .line 247
    check-cast p1, Ljava/util/Collection;

    .line 248
    .line 249
    new-array v0, v0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 250
    .line 251
    invoke-interface {p1, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    check-cast p1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 256
    .line 257
    invoke-virtual {v1, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 258
    .line 259
    .line 260
    return-object v1

    .line 261
    :goto_1
    move-object v13, p1

    .line 262
    move-object p1, p0

    .line 263
    move-object p0, v13

    .line 264
    goto :goto_2

    .line 265
    :catchall_1
    move-exception p0

    .line 266
    goto :goto_1

    .line 267
    :goto_2
    :try_start_4
    invoke-interface {p0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-static {v0}, LNj/u0;->i(Lei/e;)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 275
    .line 276
    .line 277
    goto :goto_3

    .line 278
    :catch_0
    move-object p1, p0

    .line 279
    :catch_1
    invoke-interface {p1}, LNj/G;->getCoroutineContext()Lei/e;

    .line 280
    .line 281
    .line 282
    move-result-object p0

    .line 283
    invoke-static {p0}, LNj/u0;->i(Lei/e;)V

    .line 284
    .line 285
    .line 286
    :cond_3
    :goto_3
    return-object v5
.end method
