.class public final Lcom/apple/android/music/common/fragment/v;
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.common.fragment.MusicContentFragment$receiveDeepLinks$1"
    f = "MusicContentFragment.kt"
    l = {
        0x260,
        0x26a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LPj/j;

.field public b:Lcom/apple/android/music/navigation/deeplink/b;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lcom/apple/android/music/common/fragment/MusicContentFragment;

.field public final synthetic f:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Landroid/view/View;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/fragment/MusicContentFragment;",
            "Landroid/view/View;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/fragment/v;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/v;->e:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/v;->f:Landroid/view/View;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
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
    new-instance v0, Lcom/apple/android/music/common/fragment/v;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/v;->e:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/v;->f:Landroid/view/View;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/common/fragment/v;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Landroid/view/View;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/common/fragment/v;->d:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/fragment/v;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/fragment/v;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/v;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v0, v1, Lcom/apple/android/music/common/fragment/v;->c:I

    .line 6
    .line 7
    iget-object v3, v1, Lcom/apple/android/music/common/fragment/v;->e:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    const-string v6, "MusicContentFragment"

    .line 12
    .line 13
    const/4 v7, 0x0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    if-eq v0, v5, :cond_1

    .line 17
    .line 18
    if-ne v0, v4, :cond_0

    .line 19
    .line 20
    iget-object v8, v1, Lcom/apple/android/music/common/fragment/v;->b:Lcom/apple/android/music/navigation/deeplink/b;

    .line 21
    .line 22
    iget-object v9, v1, Lcom/apple/android/music/common/fragment/v;->a:LPj/j;

    .line 23
    .line 24
    iget-object v0, v1, Lcom/apple/android/music/common/fragment/v;->d:Ljava/lang/Object;

    .line 25
    .line 26
    move-object v10, v0

    .line 27
    check-cast v10, LNj/G;

    .line 28
    .line 29
    :try_start_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    move-object/from16 v19, v10

    .line 33
    .line 34
    move-object v10, v9

    .line 35
    move-object/from16 v9, v19

    .line 36
    .line 37
    goto/16 :goto_6

    .line 38
    .line 39
    :catch_0
    move-exception v0

    .line 40
    move-object/from16 v19, v10

    .line 41
    .line 42
    move-object v10, v9

    .line 43
    move-object/from16 v9, v19

    .line 44
    .line 45
    goto/16 :goto_8

    .line 46
    .line 47
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_1
    iget-object v0, v1, Lcom/apple/android/music/common/fragment/v;->a:LPj/j;

    .line 56
    .line 57
    iget-object v8, v1, Lcom/apple/android/music/common/fragment/v;->d:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v8, LNj/G;

    .line 60
    .line 61
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    move-object v10, v0

    .line 65
    move-object v9, v8

    .line 66
    move-object/from16 v8, p1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, v1, Lcom/apple/android/music/common/fragment/v;->d:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, LNj/G;

    .line 75
    .line 76
    sget-object v8, LM9/p;->a:LM9/p;

    .line 77
    .line 78
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    sget-object v8, LM9/p;->f:LPj/c;

    .line 82
    .line 83
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    new-instance v9, LPj/c$a;

    .line 87
    .line 88
    invoke-direct {v9, v8}, LPj/c$a;-><init>(LPj/c;)V

    .line 89
    .line 90
    .line 91
    :goto_0
    iput-object v0, v1, Lcom/apple/android/music/common/fragment/v;->d:Ljava/lang/Object;

    .line 92
    .line 93
    iput-object v9, v1, Lcom/apple/android/music/common/fragment/v;->a:LPj/j;

    .line 94
    .line 95
    iput-object v7, v1, Lcom/apple/android/music/common/fragment/v;->b:Lcom/apple/android/music/navigation/deeplink/b;

    .line 96
    .line 97
    iput v5, v1, Lcom/apple/android/music/common/fragment/v;->c:I

    .line 98
    .line 99
    invoke-interface {v9, v1}, LPj/j;->a(Lgi/c;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    if-ne v8, v2, :cond_3

    .line 104
    .line 105
    goto/16 :goto_5

    .line 106
    .line 107
    :cond_3
    move-object v10, v9

    .line 108
    move-object v9, v0

    .line 109
    :goto_1
    check-cast v8, Ljava/lang/Boolean;

    .line 110
    .line 111
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_10

    .line 116
    .line 117
    invoke-interface {v10}, LPj/j;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    move-object v8, v0

    .line 122
    check-cast v8, Lcom/apple/android/music/navigation/deeplink/b;

    .line 123
    .line 124
    :try_start_1
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    iget-object v0, v8, Lcom/apple/android/music/navigation/deeplink/b;->b:Landroid/os/Bundle;

    .line 128
    .line 129
    if-eqz v0, :cond_4

    .line 130
    .line 131
    const-string v11, "intent_key_play_content_url"

    .line 132
    .line 133
    invoke-virtual {v0, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    goto :goto_2

    .line 138
    :catch_1
    move-exception v0

    .line 139
    goto/16 :goto_8

    .line 140
    .line 141
    :cond_4
    move-object v0, v7

    .line 142
    :goto_2
    if-eqz v0, :cond_7

    .line 143
    .line 144
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 145
    .line 146
    .line 147
    move-result-object v11

    .line 148
    invoke-virtual {v11}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 149
    .line 150
    .line 151
    move-result-object v11

    .line 152
    invoke-interface {v11}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 153
    .line 154
    .line 155
    move-result v11

    .line 156
    if-nez v11, :cond_5

    .line 157
    .line 158
    sget-object v11, LQb/a;->a:LQb/a;

    .line 159
    .line 160
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    .line 162
    .line 163
    invoke-static {}, LQb/a;->k()Z

    .line 164
    .line 165
    .line 166
    move-result v11

    .line 167
    if-eqz v11, :cond_7

    .line 168
    .line 169
    :cond_5
    iget-object v11, v3, Lcom/apple/android/music/common/fragment/MusicContentFragment;->H:Landroidx/lifecycle/d0;

    .line 170
    .line 171
    invoke-virtual {v11}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    check-cast v11, Lcom/apple/android/music/radio3/RadioViewModel;

    .line 176
    .line 177
    invoke-virtual {v11, v0}, Lcom/apple/android/music/radio3/RadioViewModel;->shouldUseDirectPlay(Ljava/lang/String;)Z

    .line 178
    .line 179
    .line 180
    move-result v11

    .line 181
    if-eqz v11, :cond_6

    .line 182
    .line 183
    invoke-virtual {v3}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 184
    .line 185
    .line 186
    move-result-object v11

    .line 187
    const-string v12, "requireContext(...)"

    .line 188
    .line 189
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-static {v11, v0}, Lcom/apple/android/music/player/L0;->J(Landroid/content/Context;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    :cond_6
    :goto_3
    move-object v0, v9

    .line 196
    move-object v9, v10

    .line 197
    goto :goto_0

    .line 198
    :cond_7
    iput-object v9, v1, Lcom/apple/android/music/common/fragment/v;->d:Ljava/lang/Object;

    .line 199
    .line 200
    iput-object v10, v1, Lcom/apple/android/music/common/fragment/v;->a:LPj/j;

    .line 201
    .line 202
    iput-object v8, v1, Lcom/apple/android/music/common/fragment/v;->b:Lcom/apple/android/music/navigation/deeplink/b;

    .line 203
    .line 204
    iput v4, v1, Lcom/apple/android/music/common/fragment/v;->c:I

    .line 205
    .line 206
    new-instance v0, Lcom/apple/android/music/common/fragment/q;

    .line 207
    .line 208
    invoke-direct {v0, v3, v7}, Lcom/apple/android/music/common/fragment/q;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 209
    .line 210
    .line 211
    const-wide/16 v11, 0xbb8

    .line 212
    .line 213
    invoke-static {v11, v12, v0, v1}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    sget-object v11, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 218
    .line 219
    if-ne v0, v11, :cond_8

    .line 220
    .line 221
    goto :goto_4

    .line 222
    :cond_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 223
    .line 224
    :goto_4
    if-ne v0, v2, :cond_9

    .line 225
    .line 226
    :goto_5
    return-object v2

    .line 227
    :cond_9
    :goto_6
    iget-object v0, v8, Lcom/apple/android/music/navigation/deeplink/b;->c:Lcom/apple/android/music/common/z;

    .line 228
    .line 229
    if-eqz v0, :cond_a

    .line 230
    .line 231
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    iget-object v0, v8, Lcom/apple/android/music/navigation/deeplink/b;->c:Lcom/apple/android/music/common/z;

    .line 235
    .line 236
    invoke-static {v3, v0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->k1(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lcom/apple/android/music/common/z;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 237
    .line 238
    .line 239
    :cond_a
    const v0, 0x7f0a02f3

    .line 240
    .line 241
    .line 242
    iget-object v11, v8, Lcom/apple/android/music/navigation/deeplink/b;->b:Landroid/os/Bundle;

    .line 243
    .line 244
    iget v12, v8, Lcom/apple/android/music/navigation/deeplink/b;->a:I

    .line 245
    .line 246
    if-ne v12, v0, :cond_b

    .line 247
    .line 248
    :try_start_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 249
    .line 250
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 251
    .line 252
    .line 253
    const-string v12, "receiveDeepLinks(): destinationId is none, nothing to navigate to for "

    .line 254
    .line 255
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    invoke-static {v6, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    invoke-static {v0}, LNj/K;->c(I)V

    .line 270
    .line 271
    .line 272
    goto :goto_7

    .line 273
    :cond_b
    iget-boolean v0, v8, Lcom/apple/android/music/navigation/deeplink/b;->e:Z

    .line 274
    .line 275
    if-eqz v0, :cond_d

    .line 276
    .line 277
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    if-eqz v0, :cond_c

    .line 282
    .line 283
    const/4 v13, 0x4

    .line 284
    invoke-static {v0, v12, v11, v13}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 285
    .line 286
    .line 287
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 288
    .line 289
    goto :goto_7

    .line 290
    :cond_c
    new-instance v0, Ljava/lang/StringBuilder;

    .line 291
    .line 292
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 293
    .line 294
    .line 295
    const-string v12, "receiveDeepLinks(): parent activity is null. Unable to navigate to "

    .line 296
    .line 297
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    const-string v12, "!"

    .line 304
    .line 305
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    invoke-static {v0}, LNj/K;->c(I)V

    .line 317
    .line 318
    .line 319
    goto :goto_7

    .line 320
    :cond_d
    sget-object v0, LM9/p;->a:LM9/p;

    .line 321
    .line 322
    iget-object v12, v1, Lcom/apple/android/music/common/fragment/v;->f:Landroid/view/View;

    .line 323
    .line 324
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 325
    .line 326
    .line 327
    const/4 v0, 0x0

    .line 328
    invoke-static {v12, v0}, LM9/p;->f(Landroid/view/View;Z)LO4/w;

    .line 329
    .line 330
    .line 331
    move-result-object v13

    .line 332
    if-eqz v13, :cond_e

    .line 333
    .line 334
    iget v14, v8, Lcom/apple/android/music/navigation/deeplink/b;->a:I

    .line 335
    .line 336
    iget-object v15, v8, Lcom/apple/android/music/navigation/deeplink/b;->b:Landroid/os/Bundle;

    .line 337
    .line 338
    iget-object v0, v8, Lcom/apple/android/music/navigation/deeplink/b;->d:LO4/L;

    .line 339
    .line 340
    const/16 v18, 0x8

    .line 341
    .line 342
    const/16 v17, 0x0

    .line 343
    .line 344
    move-object/from16 v16, v0

    .line 345
    .line 346
    invoke-static/range {v13 .. v18}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 347
    .line 348
    .line 349
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 350
    .line 351
    goto :goto_7

    .line 352
    :cond_e
    const-string v0, "receiveDeepLinks(): unable to find the active fragment NavController!"

    .line 353
    .line 354
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 355
    .line 356
    .line 357
    move-result v0

    .line 358
    invoke-static {v0}, LNj/K;->c(I)V

    .line 359
    .line 360
    .line 361
    :goto_7
    if-eqz v11, :cond_f

    .line 362
    .line 363
    sget-object v0, Lcom/apple/android/music/utils/G;->x:Ljava/lang/String;

    .line 364
    .line 365
    invoke-virtual {v11, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 366
    .line 367
    .line 368
    move-result v0

    .line 369
    if-ne v0, v5, :cond_f

    .line 370
    .line 371
    invoke-virtual {v3}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->o1()V

    .line 372
    .line 373
    .line 374
    goto/16 :goto_3

    .line 375
    .line 376
    :cond_f
    invoke-static {v3}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->i1(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 377
    .line 378
    .line 379
    goto/16 :goto_3

    .line 380
    .line 381
    :goto_8
    new-instance v11, Ljava/lang/StringBuilder;

    .line 382
    .line 383
    const-string v12, "receiveDeepLinks(): error handling deep link "

    .line 384
    .line 385
    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 389
    .line 390
    .line 391
    const-string v8, "}"

    .line 392
    .line 393
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 394
    .line 395
    .line 396
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v8

    .line 400
    invoke-static {v6, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    invoke-static {v0}, LNj/K;->c(I)V

    .line 405
    .line 406
    .line 407
    goto/16 :goto_3

    .line 408
    .line 409
    :catch_2
    move-exception v0

    .line 410
    throw v0

    .line 411
    :cond_10
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 412
    .line 413
    return-object v0
.end method
