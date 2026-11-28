.class public final Lcom/apple/android/music/mli/MLIViewModel$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mli/MLIViewModel;->startMli(Lcom/apple/android/music/mli/MLIViewModel$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mli.MLIViewModel$startMli$1$1"
    f = "MLIViewModel.kt"
    l = {
        0x158,
        0x189
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/mli/MLIViewModel;

.field public b:Lcom/apple/android/music/mli/MLIViewModel$a;

.field public c:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;

.field public d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lcom/apple/android/music/mli/MLIViewModel;

.field public final synthetic g:Lcom/apple/android/music/mli/MLIViewModel$a;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mli/MLIViewModel$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mli/MLIViewModel;",
            "Lcom/apple/android/music/mli/MLIViewModel$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mli/MLIViewModel$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel$h;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mli/MLIViewModel$h;->f:Lcom/apple/android/music/mli/MLIViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mli/MLIViewModel$h;->g:Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, Lcom/apple/android/music/mli/MLIViewModel$h;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/mli/MLIViewModel$h;->f:Lcom/apple/android/music/mli/MLIViewModel;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/mli/MLIViewModel$h;->g:Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel$h;->e:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/mli/MLIViewModel$h;-><init>(Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mli/MLIViewModel$a;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mli/MLIViewModel$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/mli/MLIViewModel$h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mli/MLIViewModel$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/android/music/mli/MLIViewModel$h;->d:I

    .line 6
    .line 7
    iget-object v3, v0, Lcom/apple/android/music/mli/MLIViewModel$h;->f:Lcom/apple/android/music/mli/MLIViewModel;

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz v2, :cond_2

    .line 12
    .line 13
    if-eq v2, v5, :cond_1

    .line 14
    .line 15
    if-ne v2, v4, :cond_0

    .line 16
    .line 17
    iget-object v1, v0, Lcom/apple/android/music/mli/MLIViewModel$h;->c:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;

    .line 18
    .line 19
    iget-object v2, v0, Lcom/apple/android/music/mli/MLIViewModel$h;->b:Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 20
    .line 21
    iget-object v3, v0, Lcom/apple/android/music/mli/MLIViewModel$h;->a:Lcom/apple/android/music/mli/MLIViewModel;

    .line 22
    .line 23
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    move-object/from16 v0, p1

    .line 27
    .line 28
    goto/16 :goto_3

    .line 29
    .line 30
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 33
    .line 34
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    move-object/from16 v2, p1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    sget-object v2, Lja/Y;->a:Lja/Y;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    sget-object v6, Lja/Y;->z:LO2/e$a;

    .line 57
    .line 58
    iget-object v7, v0, Lcom/apple/android/music/mli/MLIViewModel$h;->e:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v2, v6, v7}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-static {v3}, Lcom/apple/android/music/mli/MLIViewModel;->access$getLang(Lcom/apple/android/music/mli/MLIViewModel;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    new-instance v6, Lkotlin/Pair;

    .line 68
    .line 69
    const-string v8, "l"

    .line 70
    .line 71
    invoke-direct {v6, v8, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v2}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    new-instance v8, Lkotlin/Pair;

    .line 83
    .line 84
    const-string v9, "acceptLanguage"

    .line 85
    .line 86
    invoke-direct {v8, v9, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    new-instance v2, Lkotlin/Pair;

    .line 90
    .line 91
    const-string v9, "platform"

    .line 92
    .line 93
    const-string v10, "android"

    .line 94
    .line 95
    invoke-direct {v2, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    filled-new-array {v6, v8, v2}, [Lkotlin/Pair;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-static {v2}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-static {v3}, Lcom/apple/android/music/mli/MLIViewModel;->access$getMediaApi(Lcom/apple/android/music/mli/MLIViewModel;)Lw9/a;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    iput v5, v0, Lcom/apple/android/music/mli/MLIViewModel$h;->d:I

    .line 111
    .line 112
    invoke-interface {v6, v7, v2, v0}, Lw9/a;->K(Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    if-ne v2, v1, :cond_3

    .line 117
    .line 118
    goto/16 :goto_2

    .line 119
    .line 120
    :cond_3
    :goto_0
    check-cast v2, Lcom/apple/android/music/mediaapi/models/mli/MliProgress;

    .line 121
    .line 122
    if-eqz v2, :cond_15

    .line 123
    .line 124
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    const/4 v7, 0x0

    .line 129
    if-eqz v6, :cond_4

    .line 130
    .line 131
    const/4 v8, 0x0

    .line 132
    invoke-static {v8, v6}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    check-cast v6, Lcom/apple/android/music/mediaapi/models/Error;

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_4
    move-object v6, v7

    .line 140
    :goto_1
    if-eqz v6, :cond_6

    .line 141
    .line 142
    invoke-static {v3}, Lcom/apple/android/music/mli/MLIViewModel;->access$getProgressStartBannerTimer$p(Lcom/apple/android/music/mli/MLIViewModel;)LNj/r0;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    if-eqz v0, :cond_5

    .line 147
    .line 148
    const-string v1, "Transfer error received."

    .line 149
    .line 150
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    :cond_5
    invoke-static {}, Lcom/apple/android/music/mli/MLIViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 157
    .line 158
    .line 159
    invoke-static {v3}, Lcom/apple/android/music/mli/MLIViewModel;->access$deleteSessionId(Lcom/apple/android/music/mli/MLIViewModel;)V

    .line 160
    .line 161
    .line 162
    invoke-static {v3}, Lcom/apple/android/music/mli/MLIViewModel;->access$getPostBannerAction$p(Lcom/apple/android/music/mli/MLIViewModel;)Loi/l;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-interface {v0, v7}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    goto/16 :goto_6

    .line 170
    .line 171
    :cond_6
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress;->getResults()Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    if-eqz v2, :cond_15

    .line 176
    .line 177
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getAction()Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getTitle()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 186
    .line 187
    .line 188
    move-result v7

    .line 189
    const-string v8, "message"

    .line 190
    .line 191
    const/4 v9, 0x0

    .line 192
    iget-object v10, v0, Lcom/apple/android/music/mli/MLIViewModel$h;->g:Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 193
    .line 194
    if-lez v7, :cond_7

    .line 195
    .line 196
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getProgress()F

    .line 197
    .line 198
    .line 199
    move-result v7

    .line 200
    cmpg-float v7, v7, v9

    .line 201
    .line 202
    if-gtz v7, :cond_7

    .line 203
    .line 204
    if-nez v6, :cond_7

    .line 205
    .line 206
    invoke-static {v3}, Lcom/apple/android/music/mli/MLIViewModel;->access$getPostBannerAction$p(Lcom/apple/android/music/mli/MLIViewModel;)Loi/l;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getTitle()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v13

    .line 214
    invoke-static {v13, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    new-instance v11, LQ7/e;

    .line 218
    .line 219
    sget-object v12, LQ7/e$a;->MLI_PROGRESS_INDICATOR:LQ7/e$a;

    .line 220
    .line 221
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 222
    .line 223
    .line 224
    move-result-object v16

    .line 225
    const/16 v19, 0x0

    .line 226
    .line 227
    const/16 v22, 0x7dc

    .line 228
    .line 229
    const/4 v14, 0x0

    .line 230
    const/4 v15, 0x0

    .line 231
    const/16 v17, 0x0

    .line 232
    .line 233
    const/16 v18, 0x0

    .line 234
    .line 235
    const/16 v20, 0x0

    .line 236
    .line 237
    const/16 v21, 0x0

    .line 238
    .line 239
    invoke-direct/range {v11 .. v22}, LQ7/e;-><init>(LQ7/e$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Loi/a;Loi/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 240
    .line 241
    .line 242
    invoke-interface {v0, v11}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    goto/16 :goto_5

    .line 246
    .line 247
    :cond_7
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getTitle()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v7

    .line 251
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 252
    .line 253
    .line 254
    move-result v7

    .line 255
    const-string v11, "Positive transfer progress received."

    .line 256
    .line 257
    if-lez v7, :cond_9

    .line 258
    .line 259
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getProgress()F

    .line 260
    .line 261
    .line 262
    move-result v7

    .line 263
    cmpl-float v7, v7, v9

    .line 264
    .line 265
    if-lez v7, :cond_9

    .line 266
    .line 267
    invoke-static {}, Lcom/apple/android/music/mli/MLIViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getProgress()F

    .line 271
    .line 272
    .line 273
    sget-object v0, Lcom/apple/android/music/mli/n;->TRANSFERRING:Lcom/apple/android/music/mli/n;

    .line 274
    .line 275
    invoke-virtual {v3, v0}, Lcom/apple/android/music/mli/MLIViewModel;->setProgressStatus(Lcom/apple/android/music/mli/n;)V

    .line 276
    .line 277
    .line 278
    invoke-static {v3}, Lcom/apple/android/music/mli/MLIViewModel;->access$getProgressStartBannerTimer$p(Lcom/apple/android/music/mli/MLIViewModel;)LNj/r0;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    if-eqz v0, :cond_8

    .line 283
    .line 284
    invoke-static {v0, v11}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    :cond_8
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getProgress()F

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    invoke-virtual {v3, v0}, Lcom/apple/android/music/mli/MLIViewModel;->setProgress(F)V

    .line 292
    .line 293
    .line 294
    invoke-static {v3}, Lcom/apple/android/music/mli/MLIViewModel;->access$getPostBannerAction$p(Lcom/apple/android/music/mli/MLIViewModel;)Loi/l;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getTitle()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v13

    .line 302
    invoke-virtual {v3}, Lcom/apple/android/music/mli/MLIViewModel;->getProgress()F

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    const/16 v4, 0x64

    .line 307
    .line 308
    int-to-float v4, v4

    .line 309
    mul-float/2addr v1, v4

    .line 310
    new-instance v4, Ljava/lang/Float;

    .line 311
    .line 312
    invoke-direct {v4, v1}, Ljava/lang/Float;-><init>(F)V

    .line 313
    .line 314
    .line 315
    invoke-static {v13, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    new-instance v11, LQ7/e;

    .line 319
    .line 320
    sget-object v12, LQ7/e$a;->MLI_PROGRESS_INDICATOR:LQ7/e$a;

    .line 321
    .line 322
    const/16 v19, 0x0

    .line 323
    .line 324
    const/16 v22, 0x7dc

    .line 325
    .line 326
    const/4 v14, 0x0

    .line 327
    const/4 v15, 0x0

    .line 328
    const/16 v17, 0x0

    .line 329
    .line 330
    const/16 v18, 0x0

    .line 331
    .line 332
    const/16 v20, 0x0

    .line 333
    .line 334
    const/16 v21, 0x0

    .line 335
    .line 336
    move-object/from16 v16, v4

    .line 337
    .line 338
    invoke-direct/range {v11 .. v22}, LQ7/e;-><init>(LQ7/e$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Loi/a;Loi/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 339
    .line 340
    .line 341
    invoke-interface {v0, v11}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    goto/16 :goto_5

    .line 345
    .line 346
    :cond_9
    if-eqz v6, :cond_14

    .line 347
    .line 348
    sget-object v7, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->review:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 349
    .line 350
    if-eq v6, v7, :cond_a

    .line 351
    .line 352
    sget-object v9, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->close:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 353
    .line 354
    if-ne v6, v9, :cond_b

    .line 355
    .line 356
    :cond_a
    invoke-virtual {v3}, Lcom/apple/android/music/mli/MLIViewModel;->getProgress()F

    .line 357
    .line 358
    .line 359
    move-result v9

    .line 360
    const/high16 v12, 0x3f800000    # 1.0f

    .line 361
    .line 362
    cmpg-float v9, v9, v12

    .line 363
    .line 364
    if-gez v9, :cond_b

    .line 365
    .line 366
    invoke-static {v3}, Lcom/apple/android/music/mli/MLIViewModel;->access$getPostBannerAction$p(Lcom/apple/android/music/mli/MLIViewModel;)Loi/l;

    .line 367
    .line 368
    .line 369
    move-result-object v9

    .line 370
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getTitle()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v14

    .line 374
    new-instance v12, Ljava/lang/Float;

    .line 375
    .line 376
    const/high16 v13, 0x42c80000    # 100.0f

    .line 377
    .line 378
    invoke-direct {v12, v13}, Ljava/lang/Float;-><init>(F)V

    .line 379
    .line 380
    .line 381
    invoke-static {v14, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    move-object/from16 v17, v12

    .line 385
    .line 386
    new-instance v12, LQ7/e;

    .line 387
    .line 388
    sget-object v13, LQ7/e$a;->MLI_PROGRESS_INDICATOR:LQ7/e$a;

    .line 389
    .line 390
    const/16 v20, 0x0

    .line 391
    .line 392
    const/16 v23, 0x7dc

    .line 393
    .line 394
    const/4 v15, 0x0

    .line 395
    const/16 v16, 0x0

    .line 396
    .line 397
    const/16 v18, 0x0

    .line 398
    .line 399
    const/16 v19, 0x0

    .line 400
    .line 401
    const/16 v21, 0x0

    .line 402
    .line 403
    const/16 v22, 0x0

    .line 404
    .line 405
    invoke-direct/range {v12 .. v23}, LQ7/e;-><init>(LQ7/e$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Loi/a;Loi/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 406
    .line 407
    .line 408
    invoke-interface {v9, v12}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    invoke-static {v3, v5}, Lcom/apple/android/music/mli/MLIViewModel;->access$setInNeedForDelay$p(Lcom/apple/android/music/mli/MLIViewModel;Z)V

    .line 412
    .line 413
    .line 414
    :cond_b
    invoke-static {v3}, Lcom/apple/android/music/mli/MLIViewModel;->access$getProgressStartBannerTimer$p(Lcom/apple/android/music/mli/MLIViewModel;)LNj/r0;

    .line 415
    .line 416
    .line 417
    move-result-object v8

    .line 418
    if-eqz v8, :cond_c

    .line 419
    .line 420
    invoke-static {v8, v11}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    :cond_c
    if-ne v7, v6, :cond_11

    .line 424
    .line 425
    invoke-static {v5}, Lja/Y;->v(Z)V

    .line 426
    .line 427
    .line 428
    invoke-static {}, Lcom/apple/android/music/mli/MLIViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    invoke-static {}, Lcom/apple/android/music/utils/i;->g()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    sget-object v5, Lja/Y;->a:Lja/Y;

    .line 435
    .line 436
    iput-object v3, v0, Lcom/apple/android/music/mli/MLIViewModel$h;->a:Lcom/apple/android/music/mli/MLIViewModel;

    .line 437
    .line 438
    iput-object v10, v0, Lcom/apple/android/music/mli/MLIViewModel$h;->b:Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 439
    .line 440
    iput-object v2, v0, Lcom/apple/android/music/mli/MLIViewModel$h;->c:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;

    .line 441
    .line 442
    iput v4, v0, Lcom/apple/android/music/mli/MLIViewModel$h;->d:I

    .line 443
    .line 444
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 445
    .line 446
    .line 447
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 448
    .line 449
    .line 450
    move-result-object v4

    .line 451
    sget-object v5, Lja/Y;->y:LO2/e$a;

    .line 452
    .line 453
    const-string v6, ""

    .line 454
    .line 455
    invoke-virtual {v4, v5, v6, v0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v0

    .line 459
    if-ne v0, v1, :cond_d

    .line 460
    .line 461
    :goto_2
    return-object v1

    .line 462
    :cond_d
    move-object v1, v2

    .line 463
    move-object v2, v10

    .line 464
    :goto_3
    check-cast v0, Ljava/lang/CharSequence;

    .line 465
    .line 466
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 467
    .line 468
    .line 469
    move-result v0

    .line 470
    if-nez v0, :cond_e

    .line 471
    .line 472
    invoke-static {}, Lcom/apple/android/music/utils/i;->g()Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v0

    .line 476
    sget-object v4, Lja/Y;->a:Lja/Y;

    .line 477
    .line 478
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 479
    .line 480
    .line 481
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    sget-object v5, Lja/Y;->y:LO2/e$a;

    .line 486
    .line 487
    invoke-virtual {v4, v5, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 488
    .line 489
    .line 490
    :cond_e
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getItemsToReview()Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;

    .line 491
    .line 492
    .line 493
    move-result-object v0

    .line 494
    if-eqz v0, :cond_f

    .line 495
    .line 496
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->getMusicVideos()I

    .line 497
    .line 498
    .line 499
    move-result v4

    .line 500
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->getSongs()I

    .line 501
    .line 502
    .line 503
    move-result v5

    .line 504
    add-int/2addr v5, v4

    .line 505
    invoke-virtual {v3, v5}, Lcom/apple/android/music/mli/MLIViewModel;->setSongs(I)V

    .line 506
    .line 507
    .line 508
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->getAlbums()I

    .line 509
    .line 510
    .line 511
    move-result v0

    .line 512
    invoke-virtual {v3, v0}, Lcom/apple/android/music/mli/MLIViewModel;->setAlbums(I)V

    .line 513
    .line 514
    .line 515
    invoke-virtual {v3}, Lcom/apple/android/music/mli/MLIViewModel;->getSongs()I

    .line 516
    .line 517
    .line 518
    move-result v0

    .line 519
    sget-object v4, Lja/Y;->a:Lja/Y;

    .line 520
    .line 521
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 522
    .line 523
    .line 524
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 525
    .line 526
    .line 527
    move-result-object v4

    .line 528
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 529
    .line 530
    .line 531
    move-result-object v0

    .line 532
    sget-object v5, Lja/Y;->A:LO2/e$a;

    .line 533
    .line 534
    invoke-virtual {v4, v5, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 535
    .line 536
    .line 537
    invoke-virtual {v3}, Lcom/apple/android/music/mli/MLIViewModel;->getAlbums()I

    .line 538
    .line 539
    .line 540
    move-result v0

    .line 541
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 542
    .line 543
    .line 544
    move-result-object v4

    .line 545
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    sget-object v5, Lja/Y;->u:LO2/e$a;

    .line 550
    .line 551
    invoke-virtual {v4, v5, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 552
    .line 553
    .line 554
    invoke-static {}, Lcom/apple/android/music/mli/MLIViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object v0

    .line 558
    invoke-virtual {v3}, Lcom/apple/android/music/mli/MLIViewModel;->getSongs()I

    .line 559
    .line 560
    .line 561
    move-result v4

    .line 562
    invoke-virtual {v3}, Lcom/apple/android/music/mli/MLIViewModel;->getAlbums()I

    .line 563
    .line 564
    .line 565
    move-result v5

    .line 566
    new-instance v6, Ljava/lang/StringBuilder;

    .line 567
    .line 568
    const-string v7, "Songs "

    .line 569
    .line 570
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 574
    .line 575
    .line 576
    const-string v4, " Albums "

    .line 577
    .line 578
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 579
    .line 580
    .line 581
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 582
    .line 583
    .line 584
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 585
    .line 586
    .line 587
    move-result-object v4

    .line 588
    invoke-static {v0, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 589
    .line 590
    .line 591
    move-result v0

    .line 592
    invoke-static {v0}, LNj/K;->c(I)V

    .line 593
    .line 594
    .line 595
    :cond_f
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 596
    .line 597
    .line 598
    move-result-object v0

    .line 599
    if-eqz v0, :cond_10

    .line 600
    .line 601
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getMliReviewMatchesUrl()Ljava/lang/String;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    invoke-virtual {v3, v0}, Lcom/apple/android/music/mli/MLIViewModel;->setMetricsActionUrl(Ljava/lang/String;)V

    .line 606
    .line 607
    .line 608
    :cond_10
    sget-object v0, Lcom/apple/android/music/mli/n;->REQUIRES_REVIEW:Lcom/apple/android/music/mli/n;

    .line 609
    .line 610
    invoke-virtual {v3, v0}, Lcom/apple/android/music/mli/MLIViewModel;->setProgressStatus(Lcom/apple/android/music/mli/n;)V

    .line 611
    .line 612
    .line 613
    move-object v10, v2

    .line 614
    move-object v2, v1

    .line 615
    goto :goto_4

    .line 616
    :cond_11
    sget-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->close:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 617
    .line 618
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getAction()Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 619
    .line 620
    .line 621
    move-result-object v1

    .line 622
    if-ne v0, v1, :cond_12

    .line 623
    .line 624
    sget-object v0, Lcom/apple/android/music/mli/n;->COMPLETE:Lcom/apple/android/music/mli/n;

    .line 625
    .line 626
    invoke-virtual {v3, v0}, Lcom/apple/android/music/mli/MLIViewModel;->setProgressStatus(Lcom/apple/android/music/mli/n;)V

    .line 627
    .line 628
    .line 629
    :cond_12
    :goto_4
    invoke-static {v3}, Lcom/apple/android/music/mli/MLIViewModel;->access$isInNeedForDelay$p(Lcom/apple/android/music/mli/MLIViewModel;)Z

    .line 630
    .line 631
    .line 632
    move-result v0

    .line 633
    if-eqz v0, :cond_13

    .line 634
    .line 635
    new-instance v0, Landroid/os/Handler;

    .line 636
    .line 637
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 638
    .line 639
    .line 640
    move-result-object v1

    .line 641
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 642
    .line 643
    .line 644
    new-instance v1, Landroidx/work/impl/utils/a;

    .line 645
    .line 646
    const/4 v4, 0x1

    .line 647
    invoke-direct {v1, v3, v2, v10, v4}, Landroidx/work/impl/utils/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 648
    .line 649
    .line 650
    const-wide/16 v4, 0x3e8

    .line 651
    .line 652
    invoke-virtual {v0, v1, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 653
    .line 654
    .line 655
    goto :goto_5

    .line 656
    :cond_13
    invoke-static {v3, v2, v10}, Lcom/apple/android/music/mli/MLIViewModel;->access$showCompletionBanner(Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 657
    .line 658
    .line 659
    :cond_14
    :goto_5
    invoke-static {}, Lcom/apple/android/music/mli/MLIViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 660
    .line 661
    .line 662
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getNextRefreshInSeconds()Ljava/lang/Integer;

    .line 663
    .line 664
    .line 665
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getNextRefreshInSeconds()Ljava/lang/Integer;

    .line 666
    .line 667
    .line 668
    move-result-object v0

    .line 669
    if-eqz v0, :cond_15

    .line 670
    .line 671
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 672
    .line 673
    .line 674
    move-result v0

    .line 675
    new-instance v1, Landroid/os/Handler;

    .line 676
    .line 677
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 678
    .line 679
    .line 680
    move-result-object v2

    .line 681
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 682
    .line 683
    .line 684
    new-instance v2, LC3/f0;

    .line 685
    .line 686
    const/4 v4, 0x2

    .line 687
    invoke-direct {v2, v3, v4, v10}, LC3/f0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 688
    .line 689
    .line 690
    int-to-long v3, v0

    .line 691
    const/16 v0, 0x3e8

    .line 692
    .line 693
    int-to-long v5, v0

    .line 694
    mul-long/2addr v3, v5

    .line 695
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 696
    .line 697
    .line 698
    :cond_15
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 699
    .line 700
    return-object v0
.end method
