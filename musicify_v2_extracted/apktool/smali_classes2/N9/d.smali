.class public final LN9/d;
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
    c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler$handleLyricsShareUri$1"
    f = "LyricsShareDeepLinkHandler.kt"
    l = {
        0x56,
        0x7c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Landroid/os/Bundle;

.field public b:Landroidx/lifecycle/d0;

.field public c:I

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Landroidx/fragment/app/t;

.field public final synthetic f:Landroid/net/Uri;

.field public final synthetic g:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroidx/fragment/app/t;Landroid/net/Uri;ILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroidx/fragment/app/t;",
            "Landroid/net/Uri;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LN9/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LN9/d;->d:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LN9/d;->e:Landroidx/fragment/app/t;

    .line 4
    .line 5
    iput-object p3, p0, LN9/d;->f:Landroid/net/Uri;

    .line 6
    .line 7
    iput p4, p0, LN9/d;->g:I

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, LN9/d;

    .line 2
    .line 3
    iget-object v3, p0, LN9/d;->f:Landroid/net/Uri;

    .line 4
    .line 5
    iget v4, p0, LN9/d;->g:I

    .line 6
    .line 7
    iget-object v1, p0, LN9/d;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, LN9/d;->e:Landroidx/fragment/app/t;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LN9/d;-><init>(Ljava/lang/String;Landroidx/fragment/app/t;Landroid/net/Uri;ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, LN9/d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LN9/d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LN9/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LN9/d;->c:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    if-eq v1, v4, :cond_1

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LN9/d;->b:Landroidx/lifecycle/d0;

    .line 15
    .line 16
    iget-object v1, p0, LN9/d;->a:Landroid/os/Bundle;

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto/16 :goto_8

    .line 22
    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    sget-object p1, Lcom/apple/android/music/navigation/deeplink/E;->a:Lcom/apple/android/music/navigation/deeplink/E;

    .line 39
    .line 40
    iget-object v1, p0, LN9/d;->d:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v5, p0, LN9/d;->e:Landroidx/fragment/app/t;

    .line 43
    .line 44
    iput v4, p0, LN9/d;->c:I

    .line 45
    .line 46
    invoke-virtual {p1, v1, v5, p0}, Lcom/apple/android/music/navigation/deeplink/E;->a(Ljava/lang/String;Landroidx/fragment/app/t;Lgi/c;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-ne p1, v0, :cond_3

    .line 51
    .line 52
    goto/16 :goto_7

    .line 53
    .line 54
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/android/music/navigation/deeplink/E$a;

    .line 55
    .line 56
    iget-object v1, p0, LN9/d;->e:Landroidx/fragment/app/t;

    .line 57
    .line 58
    iget-object v1, v1, Lk2/f;->a:Landroidx/lifecycle/D;

    .line 59
    .line 60
    iget-object v1, v1, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 61
    .line 62
    sget-object v5, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 63
    .line 64
    invoke-virtual {v1, v5}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_4

    .line 69
    .line 70
    sget-object p1, LN9/h;->a:LN9/h;

    .line 71
    .line 72
    iget-object p0, p0, LN9/d;->f:Landroid/net/Uri;

    .line 73
    .line 74
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0

    .line 80
    :cond_4
    if-nez p1, :cond_5

    .line 81
    .line 82
    sget-object p1, LN9/h;->a:LN9/h;

    .line 83
    .line 84
    sget-object p1, Lcom/apple/android/music/navigation/deeplink/e;->a:Lcom/apple/android/music/navigation/deeplink/e;

    .line 85
    .line 86
    iget-object v0, p0, LN9/d;->f:Landroid/net/Uri;

    .line 87
    .line 88
    iget-object p0, p0, LN9/d;->e:Landroidx/fragment/app/t;

    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    invoke-static {v0, p0}, Lcom/apple/android/music/navigation/deeplink/e;->d(Landroid/net/Uri;Landroidx/fragment/app/t;)V

    .line 94
    .line 95
    .line 96
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 97
    .line 98
    return-object p0

    .line 99
    :cond_5
    move v1, v2

    .line 100
    new-instance v2, Landroid/os/Bundle;

    .line 101
    .line 102
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 103
    .line 104
    .line 105
    iget-object v5, p0, LN9/d;->d:Ljava/lang/String;

    .line 106
    .line 107
    iget-object v6, p1, Lcom/apple/android/music/navigation/deeplink/E$a;->a:Ljava/lang/String;

    .line 108
    .line 109
    const-string v7, "adamId"

    .line 110
    .line 111
    invoke-virtual {v2, v7, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    iget-object v6, p1, Lcom/apple/android/music/navigation/deeplink/E$a;->b:Ljava/lang/String;

    .line 115
    .line 116
    const-string v7, "url"

    .line 117
    .line 118
    invoke-virtual {v2, v7, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    const-string v6, "highlightItemId"

    .line 122
    .line 123
    invoke-virtual {v2, v6, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    sget-object v5, LQb/a;->a:LQb/a;

    .line 127
    .line 128
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    invoke-static {}, LQb/a;->h()Z

    .line 132
    .line 133
    .line 134
    move-result v5

    .line 135
    if-nez v5, :cond_6

    .line 136
    .line 137
    new-instance v0, Lcom/apple/android/music/navigation/deeplink/b;

    .line 138
    .line 139
    sget-object p0, LN9/h;->a:LN9/h;

    .line 140
    .line 141
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    sget-object p0, LN9/h;->b:Lcom/apple/android/music/navigation/deeplink/j;

    .line 145
    .line 146
    iget v1, p0, Lcom/apple/android/music/navigation/deeplink/j;->c:I

    .line 147
    .line 148
    iget-object v3, p0, Lcom/apple/android/music/navigation/deeplink/j;->d:Lcom/apple/android/music/common/z;

    .line 149
    .line 150
    const/4 v4, 0x0

    .line 151
    const/4 v5, 0x0

    .line 152
    const/16 v6, 0x18

    .line 153
    .line 154
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/navigation/deeplink/b;-><init>(ILandroid/os/Bundle;Lcom/apple/android/music/common/z;LO4/L;ZI)V

    .line 155
    .line 156
    .line 157
    sget-object p0, LM9/p;->f:LPj/c;

    .line 158
    .line 159
    invoke-interface {p0, v0}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    new-instance v0, Lcom/apple/android/music/common/event/UpsellEvent;

    .line 167
    .line 168
    iget-object p1, p1, Lcom/apple/android/music/navigation/deeplink/E$a;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 169
    .line 170
    invoke-direct {v0, p1}, Lcom/apple/android/music/common/event/UpsellEvent;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    return-object p0

    .line 179
    :cond_6
    iget-object v5, p0, LN9/d;->e:Landroidx/fragment/app/t;

    .line 180
    .line 181
    new-instance v6, LN9/d$a;

    .line 182
    .line 183
    invoke-direct {v6, v5}, LN9/d$a;-><init>(Le/i;)V

    .line 184
    .line 185
    .line 186
    new-instance v7, Landroidx/lifecycle/d0;

    .line 187
    .line 188
    sget-object v8, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 189
    .line 190
    const-class v9, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 191
    .line 192
    invoke-virtual {v8, v9}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 193
    .line 194
    .line 195
    move-result-object v8

    .line 196
    new-instance v9, LN9/d$b;

    .line 197
    .line 198
    invoke-direct {v9, v5}, LN9/d$b;-><init>(Le/i;)V

    .line 199
    .line 200
    .line 201
    new-instance v10, LN9/d$c;

    .line 202
    .line 203
    invoke-direct {v10, v5}, LN9/d$c;-><init>(Le/i;)V

    .line 204
    .line 205
    .line 206
    invoke-direct {v7, v8, v9, v6, v10}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 207
    .line 208
    .line 209
    sget-object v5, Lia/a;->f:LJ4/x;

    .line 210
    .line 211
    if-eqz v5, :cond_7

    .line 212
    .line 213
    invoke-virtual {v5}, LJ4/B;->getPlaybackState()I

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    invoke-virtual {v5}, LJ4/B;->getPlayWhenReady()Z

    .line 218
    .line 219
    .line 220
    move-result v8

    .line 221
    invoke-static {v6, v8}, Lcom/apple/android/music/player/f1;->b(IZ)I

    .line 222
    .line 223
    .line 224
    move-result v6

    .line 225
    if-ne v6, v4, :cond_7

    .line 226
    .line 227
    move v6, v4

    .line 228
    goto :goto_1

    .line 229
    :cond_7
    move v6, v3

    .line 230
    :goto_1
    if-eqz v5, :cond_8

    .line 231
    .line 232
    invoke-virtual {v5}, LJ4/B;->i0()Lz3/y;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    if-eqz v5, :cond_8

    .line 237
    .line 238
    iget-object v5, v5, Lz3/y;->J:Landroid/os/Bundle;

    .line 239
    .line 240
    if-eqz v5, :cond_8

    .line 241
    .line 242
    const-string v8, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_TYPE"

    .line 243
    .line 244
    invoke-virtual {v5, v8, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 245
    .line 246
    .line 247
    move-result v5

    .line 248
    new-instance v8, Ljava/lang/Integer;

    .line 249
    .line 250
    invoke-direct {v8, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 251
    .line 252
    .line 253
    goto :goto_2

    .line 254
    :cond_8
    const/4 v8, 0x0

    .line 255
    :goto_2
    if-nez v8, :cond_9

    .line 256
    .line 257
    goto :goto_3

    .line 258
    :cond_9
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 259
    .line 260
    .line 261
    move-result v5

    .line 262
    const/4 v9, 0x3

    .line 263
    if-eq v5, v9, :cond_c

    .line 264
    .line 265
    :goto_3
    if-nez v8, :cond_a

    .line 266
    .line 267
    goto :goto_4

    .line 268
    :cond_a
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 269
    .line 270
    .line 271
    move-result v5

    .line 272
    const/4 v8, 0x6

    .line 273
    if-ne v5, v8, :cond_b

    .line 274
    .line 275
    goto :goto_5

    .line 276
    :cond_b
    :goto_4
    move v5, v3

    .line 277
    goto :goto_6

    .line 278
    :cond_c
    :goto_5
    move v5, v4

    .line 279
    :goto_6
    if-nez v6, :cond_10

    .line 280
    .line 281
    if-eqz v5, :cond_d

    .line 282
    .line 283
    goto :goto_9

    .line 284
    :cond_d
    sget-object v5, LN9/h;->a:LN9/h;

    .line 285
    .line 286
    iget-object p1, p1, Lcom/apple/android/music/navigation/deeplink/E$a;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 287
    .line 288
    iget v6, p0, LN9/d;->g:I

    .line 289
    .line 290
    iget-object v8, p0, LN9/d;->e:Landroidx/fragment/app/t;

    .line 291
    .line 292
    iput-object v2, p0, LN9/d;->a:Landroid/os/Bundle;

    .line 293
    .line 294
    iput-object v7, p0, LN9/d;->b:Landroidx/lifecycle/d0;

    .line 295
    .line 296
    iput v1, p0, LN9/d;->c:I

    .line 297
    .line 298
    invoke-static {v5, p1, v6, v8, p0}, LN9/h;->a(LN9/h;Lcom/apple/android/music/model/CollectionItemView;ILandroidx/fragment/app/t;Lgi/c;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    if-ne p1, v0, :cond_e

    .line 303
    .line 304
    :goto_7
    return-object v0

    .line 305
    :cond_e
    move-object v1, v2

    .line 306
    move-object v0, v7

    .line 307
    :goto_8
    if-eqz p1, :cond_f

    .line 308
    .line 309
    sget-object p1, Lcom/apple/android/music/utils/G;->x:Ljava/lang/String;

    .line 310
    .line 311
    invoke-virtual {v1, p1, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 312
    .line 313
    .line 314
    invoke-interface {v0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    check-cast p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 319
    .line 320
    iget-object v0, p0, LN9/d;->d:Ljava/lang/String;

    .line 321
    .line 322
    iget p0, p0, LN9/d;->g:I

    .line 323
    .line 324
    invoke-virtual {p1, v0, p0, v3}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->setLyricsDeeplink(Ljava/lang/String;IZ)V

    .line 325
    .line 326
    .line 327
    :cond_f
    move-object v7, v1

    .line 328
    goto :goto_a

    .line 329
    :cond_10
    :goto_9
    invoke-virtual {v7}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object p1

    .line 333
    check-cast p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 334
    .line 335
    iget-object v0, p0, LN9/d;->d:Ljava/lang/String;

    .line 336
    .line 337
    iget p0, p0, LN9/d;->g:I

    .line 338
    .line 339
    invoke-virtual {p1, v0, p0, v4}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->setLyricsDeeplink(Ljava/lang/String;IZ)V

    .line 340
    .line 341
    .line 342
    move-object v7, v2

    .line 343
    :goto_a
    new-instance v5, Lcom/apple/android/music/navigation/deeplink/b;

    .line 344
    .line 345
    sget-object p0, LN9/h;->a:LN9/h;

    .line 346
    .line 347
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 348
    .line 349
    .line 350
    sget-object p0, LN9/h;->b:Lcom/apple/android/music/navigation/deeplink/j;

    .line 351
    .line 352
    iget v6, p0, Lcom/apple/android/music/navigation/deeplink/j;->c:I

    .line 353
    .line 354
    iget-object v8, p0, Lcom/apple/android/music/navigation/deeplink/j;->d:Lcom/apple/android/music/common/z;

    .line 355
    .line 356
    const/4 v9, 0x0

    .line 357
    const/4 v10, 0x0

    .line 358
    const/16 v11, 0x18

    .line 359
    .line 360
    invoke-direct/range {v5 .. v11}, Lcom/apple/android/music/navigation/deeplink/b;-><init>(ILandroid/os/Bundle;Lcom/apple/android/music/common/z;LO4/L;ZI)V

    .line 361
    .line 362
    .line 363
    sget-object p0, LM9/p;->f:LPj/c;

    .line 364
    .line 365
    invoke-interface {p0, v5}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 369
    .line 370
    return-object p0
.end method
