.class public final Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->downloadShareAsset(Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILwa/b;Ljava/lang/String;Loi/a;Loi/l;)V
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
    c = "com.apple.android.music.replayinapp.ReplayShareViewModel$downloadShareAsset$1"
    f = "ReplayShareViewModel.kt"
    l = {
        0x40,
        0x48
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/replayinapp/a;

.field public final synthetic d:I

.field public final synthetic e:Lwa/b;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lcom/apple/android/music/replayinapp/ReplayShareViewModel;

.field public final synthetic h:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/io/File;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILwa/b;Ljava/lang/String;Lcom/apple/android/music/replayinapp/ReplayShareViewModel;Loi/a;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/replayinapp/a;",
            "I",
            "Lwa/b;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/replayinapp/ReplayShareViewModel;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/io/File;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->b:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->c:Lcom/apple/android/music/replayinapp/a;

    .line 4
    .line 5
    iput p3, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->d:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->e:Lwa/b;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->f:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->g:Lcom/apple/android/music/replayinapp/ReplayShareViewModel;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->h:Loi/a;

    .line 14
    .line 15
    iput-object p8, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->j:Loi/l;

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1, p9}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 10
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
    new-instance v0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;

    .line 2
    .line 3
    iget-object v7, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->h:Loi/a;

    .line 4
    .line 5
    iget-object v8, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->j:Loi/l;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->b:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->c:Lcom/apple/android/music/replayinapp/a;

    .line 10
    .line 11
    iget v3, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->d:I

    .line 12
    .line 13
    iget-object v4, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->e:Lwa/b;

    .line 14
    .line 15
    iget-object v5, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->f:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v6, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->g:Lcom/apple/android/music/replayinapp/ReplayShareViewModel;

    .line 18
    .line 19
    move-object v9, p2

    .line 20
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;-><init>(Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILwa/b;Ljava/lang/String;Lcom/apple/android/music/replayinapp/ReplayShareViewModel;Loi/a;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    move-object/from16 v7, p0

    .line 2
    .line 3
    const/16 v0, 0x7df

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    sget-object v8, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 7
    .line 8
    iget v2, v7, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->a:I

    .line 9
    .line 10
    iget-object v9, v7, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->h:Loi/a;

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    const/4 v4, 0x0

    .line 14
    if-eqz v2, :cond_2

    .line 15
    .line 16
    if-eq v2, v1, :cond_1

    .line 17
    .line 18
    if-ne v2, v3, :cond_0

    .line 19
    .line 20
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    move-object/from16 v0, p1

    .line 24
    .line 25
    goto/16 :goto_6

    .line 26
    .line 27
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0

    .line 35
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    move-object/from16 v0, p1

    .line 39
    .line 40
    goto/16 :goto_3

    .line 41
    .line 42
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iget-object v5, v7, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->e:Lwa/b;

    .line 50
    .line 51
    invoke-virtual {v5}, Lwa/b;->a()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    new-instance v10, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    const-string v11, "share asset downloading: id "

    .line 58
    .line 59
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object v13, v7, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->b:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v11, ", assetKind "

    .line 68
    .line 69
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget-object v11, v7, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->c:Lcom/apple/android/music/replayinapp/a;

    .line 73
    .line 74
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v12, ", year "

    .line 78
    .line 79
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget v12, v7, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->d:I

    .line 83
    .line 84
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v14, ", colorTheme "

    .line 88
    .line 89
    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v6, " value "

    .line 96
    .line 97
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    iget-object v6, v7, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->f:Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-static {v2, v6}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    const/4 v2, -0x1

    .line 113
    if-ne v12, v2, :cond_3

    .line 114
    .line 115
    move v6, v2

    .line 116
    goto :goto_0

    .line 117
    :cond_3
    add-int/lit16 v6, v12, -0x7df

    .line 118
    .line 119
    rem-int/lit8 v6, v6, 0xa

    .line 120
    .line 121
    :goto_0
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v15

    .line 125
    if-lt v12, v0, :cond_5

    .line 126
    .line 127
    add-int/lit8 v0, v12, -0x1

    .line 128
    .line 129
    if-ne v0, v2, :cond_4

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_4
    add-int/lit16 v12, v12, -0x7e0

    .line 133
    .line 134
    rem-int/lit8 v2, v12, 0xa

    .line 135
    .line 136
    :goto_1
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    move-object/from16 v18, v0

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_5
    move-object/from16 v18, v4

    .line 144
    .line 145
    :goto_2
    iget-object v0, v7, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->g:Lcom/apple/android/music/replayinapp/ReplayShareViewModel;

    .line 146
    .line 147
    invoke-static {v0}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->access$getDataSource$p(Lcom/apple/android/music/replayinapp/ReplayShareViewModel;)Lwa/A0;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {v11}, Lcom/apple/android/music/replayinapp/a;->a()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v14

    .line 155
    invoke-virtual {v5}, Lwa/b;->a()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v16

    .line 159
    iput v1, v7, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->a:I

    .line 160
    .line 161
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    .line 163
    .line 164
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 165
    .line 166
    sget-object v0, LXj/b;->b:LXj/b;

    .line 167
    .line 168
    new-instance v12, Lwa/z0;

    .line 169
    .line 170
    iget-object v1, v7, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->f:Ljava/lang/String;

    .line 171
    .line 172
    const/16 v19, 0x0

    .line 173
    .line 174
    move-object/from16 v17, v1

    .line 175
    .line 176
    invoke-direct/range {v12 .. v19}, Lwa/z0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 177
    .line 178
    .line 179
    invoke-static {v0, v12, v7}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    if-ne v0, v8, :cond_6

    .line 184
    .line 185
    goto :goto_5

    .line 186
    :cond_6
    :goto_3
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 187
    .line 188
    if-eqz v0, :cond_7

    .line 189
    .line 190
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    if-eqz v1, :cond_7

    .line 195
    .line 196
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;->getShareAsset()Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    if-eqz v1, :cond_7

    .line 201
    .line 202
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;->getUrl()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    move-object v2, v1

    .line 207
    goto :goto_4

    .line 208
    :cond_7
    move-object v2, v4

    .line 209
    :goto_4
    if-eqz v0, :cond_c

    .line 210
    .line 211
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    if-eqz v1, :cond_8

    .line 216
    .line 217
    array-length v1, v1

    .line 218
    if-nez v1, :cond_c

    .line 219
    .line 220
    :cond_8
    if-nez v2, :cond_9

    .line 221
    .line 222
    goto :goto_7

    .line 223
    :cond_9
    sget-object v0, Lcom/apple/android/music/common/coil/b;->a:Lcom/apple/android/music/common/coil/b;

    .line 224
    .line 225
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 226
    .line 227
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    iput v3, v7, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->a:I

    .line 232
    .line 233
    sget-object v5, Lcom/apple/android/music/common/coil/a;->PNG:Lcom/apple/android/music/common/coil/a;

    .line 234
    .line 235
    const/16 v4, 0x780

    .line 236
    .line 237
    const-string v6, "replay_share_asset.png"

    .line 238
    .line 239
    const/16 v3, 0x438

    .line 240
    .line 241
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/common/coil/b;->a(Landroid/content/Context;Ljava/lang/String;IILcom/apple/android/music/common/coil/a;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    if-ne v0, v8, :cond_a

    .line 246
    .line 247
    :goto_5
    return-object v8

    .line 248
    :cond_a
    :goto_6
    check-cast v0, Ljava/io/File;

    .line 249
    .line 250
    if-nez v0, :cond_b

    .line 251
    .line 252
    invoke-interface {v9}, Loi/a;->invoke()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 256
    .line 257
    return-object v0

    .line 258
    :cond_b
    iget-object v1, v7, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;->j:Loi/l;

    .line 259
    .line 260
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 264
    .line 265
    return-object v0

    .line 266
    :cond_c
    :goto_7
    invoke-static {}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    if-eqz v0, :cond_d

    .line 271
    .line 272
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    if-eqz v2, :cond_d

    .line 277
    .line 278
    invoke-static {v2}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v2

    .line 282
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Error;

    .line 283
    .line 284
    if-eqz v2, :cond_d

    .line 285
    .line 286
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Error;->getTitle()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    goto :goto_8

    .line 291
    :cond_d
    move-object v2, v4

    .line 292
    :goto_8
    if-eqz v0, :cond_e

    .line 293
    .line 294
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    if-eqz v0, :cond_e

    .line 299
    .line 300
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 305
    .line 306
    if-eqz v0, :cond_e

    .line 307
    .line 308
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 309
    .line 310
    .line 311
    move-result-object v4

    .line 312
    :cond_e
    new-instance v0, Ljava/lang/StringBuilder;

    .line 313
    .line 314
    const-string v3, "Error on getting asset url: "

    .line 315
    .line 316
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    const-string v2, ", "

    .line 323
    .line 324
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    invoke-static {v1, v0}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    invoke-interface {v9}, Loi/a;->invoke()Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 341
    .line 342
    return-object v0
.end method
