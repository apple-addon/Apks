.class public final Lcom/apple/android/music/utils/o0$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/utils/o0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.utils.LyricsCoroutinesKt$handleReceivedLyricsShareDeepLink$1$1"
    f = "LyricsCoroutines.kt"
    l = {
        0x98,
        0xa0,
        0xad,
        0xb6
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/common/activity/PlayerActivity;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LJ4/x;

.field public final synthetic g:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/PlayerActivity;Ljava/lang/String;LJ4/x;Lcom/apple/android/music/model/CollectionItemView;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/activity/PlayerActivity;",
            "Ljava/lang/String;",
            "LJ4/x;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/utils/o0$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/o0$a;->d:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/utils/o0$a;->e:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/utils/o0$a;->f:LJ4/x;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/utils/o0$a;->g:Lcom/apple/android/music/model/CollectionItemView;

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
    new-instance v0, Lcom/apple/android/music/utils/o0$a;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/utils/o0$a;->f:LJ4/x;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/utils/o0$a;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/utils/o0$a;->d:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/utils/o0$a;->e:Ljava/lang/String;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/utils/o0$a;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;Ljava/lang/String;LJ4/x;Lcom/apple/android/music/model/CollectionItemView;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/utils/o0$a;->c:Ljava/lang/Object;

    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/utils/o0$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/utils/o0$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/o0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v2, 0x1

    .line 4
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 5
    .line 6
    iget v4, v0, Lcom/apple/android/music/utils/o0$a;->b:I

    .line 7
    .line 8
    iget-object v5, v0, Lcom/apple/android/music/utils/o0$a;->f:LJ4/x;

    .line 9
    .line 10
    iget-object v6, v0, Lcom/apple/android/music/utils/o0$a;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    const-string v7, " is not a Float. Unable to initialize TSL display and music playback start positions"

    .line 13
    .line 14
    const-string v8, "Local and anonymous classes can not be ViewModels"

    .line 15
    .line 16
    const-string v9, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 17
    .line 18
    const-string v10, "factory"

    .line 19
    .line 20
    const-string v11, "handleReceivedLyricsShareDeepLink(): "

    .line 21
    .line 22
    const-string v12, "getId(...)"

    .line 23
    .line 24
    const-class v13, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 25
    .line 26
    const-string v15, "LyricsCoroutines"

    .line 27
    .line 28
    iget-object v1, v0, Lcom/apple/android/music/utils/o0$a;->e:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v14, v0, Lcom/apple/android/music/utils/o0$a;->d:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 31
    .line 32
    if-eqz v4, :cond_4

    .line 33
    .line 34
    if-eq v4, v2, :cond_3

    .line 35
    .line 36
    const/4 v2, 0x2

    .line 37
    if-eq v4, v2, :cond_2

    .line 38
    .line 39
    const/4 v2, 0x3

    .line 40
    if-eq v4, v2, :cond_1

    .line 41
    .line 42
    const/4 v2, 0x4

    .line 43
    if-ne v4, v2, :cond_0

    .line 44
    .line 45
    iget v0, v0, Lcom/apple/android/music/utils/o0$a;->a:I

    .line 46
    .line 47
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    move v2, v0

    .line 51
    move-object/from16 v18, v7

    .line 52
    .line 53
    move-object/from16 v17, v15

    .line 54
    .line 55
    move-object/from16 v0, p1

    .line 56
    .line 57
    goto/16 :goto_8

    .line 58
    .line 59
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    .line 63
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw v0

    .line 67
    :cond_1
    iget v2, v0, Lcom/apple/android/music/utils/o0$a;->a:I

    .line 68
    .line 69
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    move-object/from16 v18, v7

    .line 73
    .line 74
    move-object/from16 v17, v15

    .line 75
    .line 76
    const/4 v7, 0x0

    .line 77
    goto/16 :goto_5

    .line 78
    .line 79
    :cond_2
    iget-object v2, v0, Lcom/apple/android/music/utils/o0$a;->c:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v2, LNj/G;

    .line 82
    .line 83
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    move-object/from16 v2, p1

    .line 87
    .line 88
    move-object/from16 v18, v7

    .line 89
    .line 90
    move-object/from16 v17, v15

    .line 91
    .line 92
    goto/16 :goto_3

    .line 93
    .line 94
    :cond_3
    iget-object v2, v0, Lcom/apple/android/music/utils/o0$a;->c:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v2, LNj/G;

    .line 97
    .line 98
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    move-object v4, v2

    .line 102
    move-object/from16 v2, p1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_4
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    iget-object v2, v0, Lcom/apple/android/music/utils/o0$a;->c:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v2, LNj/G;

    .line 111
    .line 112
    invoke-virtual {v14}, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    if-eqz v4, :cond_6

    .line 117
    .line 118
    iget-object v4, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->X:Landroidx/lifecycle/MutableLiveData;

    .line 119
    .line 120
    if-eqz v4, :cond_6

    .line 121
    .line 122
    iput-object v2, v0, Lcom/apple/android/music/utils/o0$a;->c:Ljava/lang/Object;

    .line 123
    .line 124
    move-object/from16 p1, v2

    .line 125
    .line 126
    const/4 v2, 0x1

    .line 127
    iput v2, v0, Lcom/apple/android/music/utils/o0$a;->b:I

    .line 128
    .line 129
    invoke-static {v4, v14, v0}, Lcom/apple/android/music/common/views/G;->g(Landroidx/lifecycle/H;Landroidx/lifecycle/C;Lgi/c;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    if-ne v2, v3, :cond_5

    .line 134
    .line 135
    goto/16 :goto_7

    .line 136
    .line 137
    :cond_5
    move-object/from16 v4, p1

    .line 138
    .line 139
    :goto_0
    check-cast v2, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 140
    .line 141
    move-object/from16 v19, v4

    .line 142
    .line 143
    move-object v4, v2

    .line 144
    move-object/from16 v2, v19

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_6
    move-object/from16 p1, v2

    .line 148
    .line 149
    move-object/from16 v2, p1

    .line 150
    .line 151
    const/4 v4, 0x0

    .line 152
    :goto_1
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-object/from16 v17, v15

    .line 156
    .line 157
    sget-object v15, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 158
    .line 159
    if-eq v4, v15, :cond_7

    .line 160
    .line 161
    invoke-virtual {v14}, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    if-eqz v4, :cond_7

    .line 166
    .line 167
    move-object/from16 v18, v7

    .line 168
    .line 169
    const/4 v7, 0x0

    .line 170
    invoke-virtual {v4, v15, v7}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->s1(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;Landroid/os/Bundle;)V

    .line 171
    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_7
    move-object/from16 v18, v7

    .line 175
    .line 176
    :goto_2
    iget-object v4, v14, Lcom/apple/android/music/common/activity/PlayerActivity;->Y0:Landroidx/lifecycle/MutableLiveData;

    .line 177
    .line 178
    const-string v7, "getLivePlayerShown(...)"

    .line 179
    .line 180
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    iput-object v2, v0, Lcom/apple/android/music/utils/o0$a;->c:Ljava/lang/Object;

    .line 184
    .line 185
    const/4 v2, 0x2

    .line 186
    iput v2, v0, Lcom/apple/android/music/utils/o0$a;->b:I

    .line 187
    .line 188
    invoke-static {v4, v14, v0}, Lcom/apple/android/music/common/views/G;->g(Landroidx/lifecycle/H;Landroidx/lifecycle/C;Lgi/c;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    if-ne v2, v3, :cond_8

    .line 193
    .line 194
    goto :goto_7

    .line 195
    :cond_8
    :goto_3
    check-cast v2, Ljava/lang/Boolean;

    .line 196
    .line 197
    iget-object v2, v14, Lcom/apple/android/music/common/activity/PlayerActivity;->m1:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 198
    .line 199
    const/16 v4, 0x28

    .line 200
    .line 201
    const-class v7, Ljava/lang/Integer;

    .line 202
    .line 203
    invoke-virtual {v2, v4, v7}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    check-cast v2, Ljava/lang/Integer;

    .line 208
    .line 209
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 210
    .line 211
    .line 212
    move-result v2

    .line 213
    const/16 v4, 0x3e8

    .line 214
    .line 215
    const/4 v7, 0x1

    .line 216
    if-eq v2, v7, :cond_11

    .line 217
    .line 218
    if-eqz v1, :cond_9

    .line 219
    .line 220
    invoke-static {v1}, LGj/v;->p(Ljava/lang/String;)Ljava/lang/Float;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    if-eqz v2, :cond_9

    .line 225
    .line 226
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    int-to-float v4, v4

    .line 231
    mul-float/2addr v2, v4

    .line 232
    invoke-static {v2}, Lqi/a;->b(F)I

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    goto :goto_4

    .line 237
    :cond_9
    const/4 v2, -0x1

    .line 238
    :goto_4
    new-instance v4, Lcom/apple/android/music/profiles/k0;

    .line 239
    .line 240
    const/4 v7, 0x1

    .line 241
    invoke-direct {v4, v2, v7, v6, v14}, Lcom/apple/android/music/profiles/k0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    const/4 v7, 0x0

    .line 245
    iput-object v7, v0, Lcom/apple/android/music/utils/o0$a;->c:Ljava/lang/Object;

    .line 246
    .line 247
    iput v2, v0, Lcom/apple/android/music/utils/o0$a;->a:I

    .line 248
    .line 249
    const/4 v15, 0x3

    .line 250
    iput v15, v0, Lcom/apple/android/music/utils/o0$a;->b:I

    .line 251
    .line 252
    const-string v15, "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"

    .line 253
    .line 254
    invoke-static {v15, v4, v0}, Lcom/apple/android/music/common/views/G;->f(Ljava/lang/String;Loi/a;Lgi/c;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    if-ne v4, v3, :cond_a

    .line 259
    .line 260
    goto :goto_7

    .line 261
    :cond_a
    :goto_5
    invoke-virtual {v5}, LJ4/B;->c()Lz3/w;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    if-eqz v4, :cond_b

    .line 266
    .line 267
    iget-object v4, v4, Lz3/w;->a:Ljava/lang/String;

    .line 268
    .line 269
    goto :goto_6

    .line 270
    :cond_b
    move-object v4, v7

    .line 271
    :goto_6
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v7

    .line 275
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v7

    .line 279
    if-eqz v7, :cond_c

    .line 280
    .line 281
    goto :goto_9

    .line 282
    :cond_c
    iput v2, v0, Lcom/apple/android/music/utils/o0$a;->a:I

    .line 283
    .line 284
    const/4 v4, 0x4

    .line 285
    iput v4, v0, Lcom/apple/android/music/utils/o0$a;->b:I

    .line 286
    .line 287
    invoke-static {v5, v0}, Lcom/apple/android/music/common/views/G;->a(LJ4/x;Lgi/i;)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    if-ne v0, v3, :cond_d

    .line 292
    .line 293
    :goto_7
    return-object v3

    .line 294
    :cond_d
    :goto_8
    move-object v4, v0

    .line 295
    check-cast v4, Ljava/lang/String;

    .line 296
    .line 297
    :goto_9
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v0

    .line 308
    if-eqz v0, :cond_10

    .line 309
    .line 310
    const/4 v0, -0x1

    .line 311
    if-eq v2, v0, :cond_f

    .line 312
    .line 313
    new-instance v0, Lcom/apple/android/music/utils/o0$a$a;

    .line 314
    .line 315
    invoke-direct {v0, v14}, Lcom/apple/android/music/utils/o0$a$a;-><init>(Le/i;)V

    .line 316
    .line 317
    .line 318
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 319
    .line 320
    invoke-virtual {v0, v13}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    new-instance v1, Lcom/apple/android/music/utils/o0$a$b;

    .line 325
    .line 326
    invoke-direct {v1, v14}, Lcom/apple/android/music/utils/o0$a$b;-><init>(Le/i;)V

    .line 327
    .line 328
    .line 329
    new-instance v1, Lcom/apple/android/music/utils/o0$a$c;

    .line 330
    .line 331
    invoke-direct {v1, v14}, Lcom/apple/android/music/utils/o0$a$c;-><init>(Le/i;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v14}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    invoke-virtual {v14}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 339
    .line 340
    .line 341
    move-result-object v3

    .line 342
    invoke-virtual {v14}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    invoke-static {v3, v10, v1, v3, v4}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v3

    .line 354
    if-eqz v3, :cond_e

    .line 355
    .line 356
    invoke-virtual {v9, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v3

    .line 360
    invoke-virtual {v1, v3, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 365
    .line 366
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    invoke-static {v1, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    const/4 v3, 0x0

    .line 374
    invoke-virtual {v0, v1, v2, v3}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->setLyricsDeeplink(Ljava/lang/String;IZ)V

    .line 375
    .line 376
    .line 377
    :goto_a
    const/4 v7, 0x1

    .line 378
    goto :goto_b

    .line 379
    :cond_e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 380
    .line 381
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    throw v0

    .line 385
    :cond_f
    new-instance v0, Ljava/lang/StringBuilder;

    .line 386
    .line 387
    invoke-direct {v0, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 391
    .line 392
    .line 393
    move-object/from16 v2, v18

    .line 394
    .line 395
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 396
    .line 397
    .line 398
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    move-object/from16 v3, v17

    .line 403
    .line 404
    invoke-static {v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    invoke-static {v0}, LNj/K;->c(I)V

    .line 409
    .line 410
    .line 411
    goto :goto_a

    .line 412
    :goto_b
    new-array v0, v7, [Z

    .line 413
    .line 414
    const/16 v16, 0x0

    .line 415
    .line 416
    aput-boolean v7, v0, v16

    .line 417
    .line 418
    invoke-virtual {v14, v0}, Lcom/apple/android/music/common/activity/PlayerActivity;->c1([Z)V

    .line 419
    .line 420
    .line 421
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 422
    .line 423
    return-object v0

    .line 424
    :cond_10
    move-object/from16 v3, v17

    .line 425
    .line 426
    const-string v0, "handleReceivedLyricsShareDeepLink(): received playbackId DOESN\'T match shared lyrics song adamId. Unable to start playback from the Lyrics Snippet Start Point!"

    .line 427
    .line 428
    invoke-static {v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 429
    .line 430
    .line 431
    move-result v0

    .line 432
    new-instance v1, Ljava/lang/Integer;

    .line 433
    .line 434
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 435
    .line 436
    .line 437
    return-object v1

    .line 438
    :cond_11
    move-object/from16 v3, v17

    .line 439
    .line 440
    move-object/from16 v2, v18

    .line 441
    .line 442
    new-array v0, v7, [Z

    .line 443
    .line 444
    const/16 v16, 0x0

    .line 445
    .line 446
    aput-boolean v7, v0, v16

    .line 447
    .line 448
    invoke-virtual {v14, v0}, Lcom/apple/android/music/common/activity/PlayerActivity;->a1([Z)Z

    .line 449
    .line 450
    .line 451
    if-eqz v1, :cond_13

    .line 452
    .line 453
    invoke-static {v1}, LGj/v;->p(Ljava/lang/String;)Ljava/lang/Float;

    .line 454
    .line 455
    .line 456
    move-result-object v0

    .line 457
    if-eqz v0, :cond_13

    .line 458
    .line 459
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 460
    .line 461
    .line 462
    move-result v0

    .line 463
    int-to-float v1, v4

    .line 464
    mul-float/2addr v0, v1

    .line 465
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    new-instance v1, Lcom/apple/android/music/utils/o0$a$d;

    .line 469
    .line 470
    invoke-direct {v1, v14}, Lcom/apple/android/music/utils/o0$a$d;-><init>(Le/i;)V

    .line 471
    .line 472
    .line 473
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 474
    .line 475
    invoke-virtual {v1, v13}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 476
    .line 477
    .line 478
    move-result-object v1

    .line 479
    new-instance v2, Lcom/apple/android/music/utils/o0$a$e;

    .line 480
    .line 481
    invoke-direct {v2, v14}, Lcom/apple/android/music/utils/o0$a$e;-><init>(Le/i;)V

    .line 482
    .line 483
    .line 484
    new-instance v2, Lcom/apple/android/music/utils/o0$a$f;

    .line 485
    .line 486
    invoke-direct {v2, v14}, Lcom/apple/android/music/utils/o0$a$f;-><init>(Le/i;)V

    .line 487
    .line 488
    .line 489
    invoke-virtual {v14}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    invoke-virtual {v14}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 494
    .line 495
    .line 496
    move-result-object v3

    .line 497
    invoke-virtual {v14}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 498
    .line 499
    .line 500
    move-result-object v4

    .line 501
    invoke-static {v3, v10, v2, v3, v4}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 502
    .line 503
    .line 504
    move-result-object v2

    .line 505
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    move-result-object v3

    .line 509
    if-eqz v3, :cond_12

    .line 510
    .line 511
    invoke-virtual {v9, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v3

    .line 515
    invoke-virtual {v2, v3, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 516
    .line 517
    .line 518
    move-result-object v1

    .line 519
    check-cast v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 520
    .line 521
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v2

    .line 525
    invoke-static {v2, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 529
    .line 530
    .line 531
    move-result v0

    .line 532
    const/4 v7, 0x1

    .line 533
    invoke-virtual {v1, v2, v0, v7}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->setLyricsDeeplink(Ljava/lang/String;IZ)V

    .line 534
    .line 535
    .line 536
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 537
    .line 538
    return-object v0

    .line 539
    :cond_12
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 540
    .line 541
    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    throw v0

    .line 545
    :cond_13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 546
    .line 547
    invoke-direct {v0, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 551
    .line 552
    .line 553
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 554
    .line 555
    .line 556
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v0

    .line 560
    invoke-static {v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 561
    .line 562
    .line 563
    move-result v0

    .line 564
    new-instance v1, Ljava/lang/Integer;

    .line 565
    .line 566
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 567
    .line 568
    .line 569
    return-object v1
.end method
