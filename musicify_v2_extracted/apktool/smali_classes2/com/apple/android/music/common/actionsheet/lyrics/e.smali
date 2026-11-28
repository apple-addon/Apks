.class public final Lcom/apple/android/music/common/actionsheet/lyrics/e;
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
    c = "com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$SharePlatformViewController$performLyricsShare$1"
    f = "ShareLyricsActionSheetFragment.kt"
    l = {
        0x4db
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public b:Lcom/apple/android/music/ttml/j;

.field public c:I

.field public final synthetic d:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

.field public final synthetic e:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;

.field public final synthetic f:Ljava/util/SortedSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/SortedSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic h:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

.field public final synthetic j:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;Ljava/util/SortedSet;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;",
            "Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;",
            "Ljava/util/SortedSet<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;",
            "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/actionsheet/lyrics/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->d:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->e:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->f:Ljava/util/SortedSet;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->h:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->j:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/e;

    .line 2
    .line 3
    iget-object v5, p0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->h:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 4
    .line 5
    iget-object v6, p0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->j:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->d:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->e:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->f:Ljava/util/SortedSet;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/common/actionsheet/lyrics/e;-><init>(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;Ljava/util/SortedSet;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/lyrics/e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/actionsheet/lyrics/e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/lyrics/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v3, v0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->c:I

    .line 6
    .line 7
    const-string v4, ""

    .line 8
    .line 9
    iget-object v5, v0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->f:Ljava/util/SortedSet;

    .line 10
    .line 11
    iget-object v6, v0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const/4 v7, 0x1

    .line 14
    iget-object v8, v0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->e:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;

    .line 15
    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    if-ne v3, v7, :cond_0

    .line 19
    .line 20
    iget v7, v0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->a:I

    .line 21
    .line 22
    iget-object v2, v0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->b:Lcom/apple/android/music/ttml/j;

    .line 23
    .line 24
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    move-object/from16 v1, p1

    .line 28
    .line 29
    move-object/from16 v21, v4

    .line 30
    .line 31
    goto/16 :goto_0

    .line 32
    .line 33
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 36
    .line 37
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0

    .line 41
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object v3, v0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->d:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 45
    .line 46
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getSections()Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;

    .line 47
    .line 48
    .line 49
    move-result-object v9

    .line 50
    new-instance v10, Lcom/apple/android/music/ttml/j;

    .line 51
    .line 52
    invoke-direct {v10, v9}, Lcom/apple/android/music/ttml/j;-><init>(Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;)V

    .line 53
    .line 54
    .line 55
    iput-object v10, v0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->b:Lcom/apple/android/music/ttml/j;

    .line 56
    .line 57
    iput v7, v0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->a:I

    .line 58
    .line 59
    iput v7, v0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->c:I

    .line 60
    .line 61
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    invoke-virtual {v9}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 69
    .line 70
    .line 71
    move-result-object v9

    .line 72
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    if-eqz v9, :cond_2

    .line 77
    .line 78
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/model/BagConfig;->getLyricsShareSignaturePrefix()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    if-nez v9, :cond_3

    .line 83
    .line 84
    :cond_2
    move-object v9, v4

    .line 85
    :cond_3
    invoke-interface {v5}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v11

    .line 89
    const-string v12, "first(...)"

    .line 90
    .line 91
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    check-cast v11, Ljava/lang/Number;

    .line 95
    .line 96
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result v11

    .line 100
    invoke-virtual {v10, v11}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 101
    .line 102
    .line 103
    move-result-object v11

    .line 104
    invoke-virtual {v11}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 105
    .line 106
    .line 107
    move-result-object v11

    .line 108
    invoke-virtual {v11}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    .line 109
    .line 110
    .line 111
    move-result v11

    .line 112
    int-to-float v11, v11

    .line 113
    const/high16 v12, 0x447a0000    # 1000.0f

    .line 114
    .line 115
    div-float/2addr v11, v12

    .line 116
    invoke-interface {v5}, Ljava/util/SortedSet;->last()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v13

    .line 120
    const-string v14, "last(...)"

    .line 121
    .line 122
    invoke-static {v13, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    check-cast v13, Ljava/lang/Number;

    .line 126
    .line 127
    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    .line 128
    .line 129
    .line 130
    move-result v13

    .line 131
    invoke-virtual {v10, v13}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 132
    .line 133
    .line 134
    move-result-object v13

    .line 135
    invoke-virtual {v13}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 136
    .line 137
    .line 138
    move-result-object v13

    .line 139
    invoke-virtual {v13}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getEnd()I

    .line 140
    .line 141
    .line 142
    move-result v13

    .line 143
    int-to-float v13, v13

    .line 144
    div-float/2addr v13, v12

    .line 145
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getLanguage()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v12

    .line 149
    if-nez v12, :cond_4

    .line 150
    .line 151
    invoke-static {}, Lcom/apple/android/music/playback/util/LocaleUtil;->getSystemLyricsLanguage()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v12

    .line 155
    :cond_4
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 156
    .line 157
    .line 158
    move-result-object v14

    .line 159
    invoke-virtual {v14}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 160
    .line 161
    .line 162
    move-result-object v14

    .line 163
    invoke-virtual {v14}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->countryCodeOrDefault()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v14

    .line 167
    move-object/from16 v20, v2

    .line 168
    .line 169
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 170
    .line 171
    .line 172
    move-result-wide v1

    .line 173
    new-instance v15, Ljava/lang/Float;

    .line 174
    .line 175
    invoke-direct {v15, v11}, Ljava/lang/Float;-><init>(F)V

    .line 176
    .line 177
    .line 178
    filled-new-array {v15}, [Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v15

    .line 182
    invoke-static {v15, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v15

    .line 186
    const-string v7, "%1$.3f"

    .line 187
    .line 188
    invoke-static {v7, v15}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v15

    .line 192
    move-object/from16 v16, v3

    .line 193
    .line 194
    new-instance v3, Ljava/lang/Float;

    .line 195
    .line 196
    invoke-direct {v3, v13}, Ljava/lang/Float;-><init>(F)V

    .line 197
    .line 198
    .line 199
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    move-object/from16 v21, v4

    .line 204
    .line 205
    const/4 v4, 0x1

    .line 206
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    invoke-static {v7, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    new-instance v4, Ljava/lang/StringBuilder;

    .line 215
    .line 216
    move-object/from16 p1, v10

    .line 217
    .line 218
    const-string v10, "lyrics"

    .line 219
    .line 220
    invoke-direct {v4, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v4, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-static {v4, v3, v12}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    sget-object v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 237
    .line 238
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 239
    .line 240
    .line 241
    new-instance v2, Ljava/lang/Float;

    .line 242
    .line 243
    invoke-direct {v2, v11}, Ljava/lang/Float;-><init>(F)V

    .line 244
    .line 245
    .line 246
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    const/4 v4, 0x1

    .line 251
    invoke-static {v2, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    invoke-static {v7, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    new-instance v2, Ljava/lang/Float;

    .line 259
    .line 260
    invoke-direct {v2, v13}, Ljava/lang/Float;-><init>(F)V

    .line 261
    .line 262
    .line 263
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    invoke-static {v2, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    invoke-static {v7, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    invoke-static {v1}, Lzb/j;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    new-instance v2, Ljava/lang/StringBuilder;

    .line 279
    .line 280
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    const-string v2, "utf-8"

    .line 294
    .line 295
    invoke-static {v1, v2}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v19

    .line 299
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 300
    .line 301
    .line 302
    move-result-wide v1

    .line 303
    new-instance v15, Ljava/lang/Long;

    .line 304
    .line 305
    invoke-direct {v15, v1, v2}, Ljava/lang/Long;-><init>(J)V

    .line 306
    .line 307
    .line 308
    new-instance v1, Ljava/lang/Float;

    .line 309
    .line 310
    invoke-direct {v1, v11}, Ljava/lang/Float;-><init>(F)V

    .line 311
    .line 312
    .line 313
    new-instance v2, Ljava/lang/Float;

    .line 314
    .line 315
    invoke-direct {v2, v13}, Ljava/lang/Float;-><init>(F)V

    .line 316
    .line 317
    .line 318
    move-object/from16 v16, v1

    .line 319
    .line 320
    move-object/from16 v17, v2

    .line 321
    .line 322
    move-object/from16 v18, v12

    .line 323
    .line 324
    filled-new-array/range {v14 .. v19}, [Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    const/4 v2, 0x6

    .line 329
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    const-string v2, "https://music.apple.com/%1$s/lyrics/%2$d?ts=%3$.3f&te=%4$.3f&l=%5$s&tk=%6$s"

    .line 334
    .line 335
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    invoke-static {v1, v6}, Lcom/apple/android/music/utils/f1;->a(Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    move-object/from16 v2, v20

    .line 347
    .line 348
    if-ne v1, v2, :cond_5

    .line 349
    .line 350
    return-object v2

    .line 351
    :cond_5
    move-object/from16 v2, p1

    .line 352
    .line 353
    move v7, v4

    .line 354
    :goto_0
    check-cast v1, Ljava/lang/String;

    .line 355
    .line 356
    sget-object v3, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 357
    .line 358
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v3

    .line 362
    iget-object v4, v0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->h:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 363
    .line 364
    if-eqz v3, :cond_b

    .line 365
    .line 366
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 367
    .line 368
    .line 369
    move-result v9

    .line 370
    const-string v10, "Messages_Share"

    .line 371
    .line 372
    sparse-switch v9, :sswitch_data_0

    .line 373
    .line 374
    .line 375
    goto/16 :goto_4

    .line 376
    .line 377
    :sswitch_0
    const-string v9, "whatsapp"

    .line 378
    .line 379
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v3

    .line 383
    if-nez v3, :cond_6

    .line 384
    .line 385
    goto/16 :goto_4

    .line 386
    .line 387
    :cond_6
    new-instance v2, Landroid/content/Intent;

    .line 388
    .line 389
    const-string v3, "android.intent.action.SEND"

    .line 390
    .line 391
    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    const-string v3, "android.intent.extra.TEXT"

    .line 395
    .line 396
    invoke-virtual {v2, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 397
    .line 398
    .line 399
    const-string v1, "text/plain"

    .line 400
    .line 401
    invoke-virtual {v2, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 402
    .line 403
    .line 404
    const-string v1, "com.whatsapp"

    .line 405
    .line 406
    invoke-virtual {v2, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 407
    .line 408
    .line 409
    invoke-virtual {v8}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 410
    .line 411
    .line 412
    move-result-object v1

    .line 413
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    invoke-virtual {v2, v1}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 418
    .line 419
    .line 420
    move-result-object v1

    .line 421
    if-eqz v1, :cond_7

    .line 422
    .line 423
    invoke-virtual {v8}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    invoke-static {v1}, Lcom/apple/android/music/metrics/b;->M(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v8}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 431
    .line 432
    .line 433
    move-result-object v1

    .line 434
    invoke-virtual {v1, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 435
    .line 436
    .line 437
    :cond_7
    :goto_1
    move v1, v7

    .line 438
    :goto_2
    move-object v13, v10

    .line 439
    goto/16 :goto_6

    .line 440
    .line 441
    :sswitch_1
    const-string v9, "default.sms"

    .line 442
    .line 443
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v3

    .line 447
    if-nez v3, :cond_8

    .line 448
    .line 449
    goto/16 :goto_4

    .line 450
    .line 451
    :sswitch_2
    const-string v9, "messages"

    .line 452
    .line 453
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 454
    .line 455
    .line 456
    move-result v3

    .line 457
    if-nez v3, :cond_8

    .line 458
    .line 459
    goto/16 :goto_4

    .line 460
    .line 461
    :cond_8
    new-instance v2, Landroid/content/Intent;

    .line 462
    .line 463
    const-string v3, "android.intent.action.VIEW"

    .line 464
    .line 465
    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    const-string v3, "smsto:"

    .line 469
    .line 470
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 471
    .line 472
    .line 473
    move-result-object v3

    .line 474
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 475
    .line 476
    .line 477
    const-string v3, "sms_body"

    .line 478
    .line 479
    invoke-virtual {v2, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 480
    .line 481
    .line 482
    invoke-virtual {v8}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 483
    .line 484
    .line 485
    move-result-object v1

    .line 486
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 487
    .line 488
    .line 489
    move-result-object v1

    .line 490
    invoke-virtual {v2, v1}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 491
    .line 492
    .line 493
    move-result-object v1

    .line 494
    if-eqz v1, :cond_7

    .line 495
    .line 496
    invoke-virtual {v8}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 497
    .line 498
    .line 499
    move-result-object v1

    .line 500
    invoke-static {v1}, Lcom/apple/android/music/metrics/b;->M(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 501
    .line 502
    .line 503
    invoke-virtual {v8}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 504
    .line 505
    .line 506
    move-result-object v1

    .line 507
    invoke-virtual {v1, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 508
    .line 509
    .line 510
    goto :goto_1

    .line 511
    :sswitch_3
    const-string v9, "copyLink"

    .line 512
    .line 513
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 514
    .line 515
    .line 516
    move-result v3

    .line 517
    if-nez v3, :cond_9

    .line 518
    .line 519
    goto :goto_4

    .line 520
    :cond_9
    invoke-virtual {v8}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 521
    .line 522
    .line 523
    move-result-object v2

    .line 524
    invoke-static {v2}, Lcom/apple/android/music/metrics/b;->M(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v8}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 528
    .line 529
    .line 530
    move-result-object v2

    .line 531
    const-string v3, "access$getContext(...)"

    .line 532
    .line 533
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    sget-object v3, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 537
    .line 538
    const-string v3, "clipboard"

    .line 539
    .line 540
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v2

    .line 544
    const-string v3, "null cannot be cast to non-null type android.content.ClipboardManager"

    .line 545
    .line 546
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 547
    .line 548
    .line 549
    check-cast v2, Landroid/content/ClipboardManager;

    .line 550
    .line 551
    const-string v3, "COPY_URL"

    .line 552
    .line 553
    invoke-static {v3, v1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 554
    .line 555
    .line 556
    move-result-object v1

    .line 557
    invoke-virtual {v2, v1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    instance-of v2, v1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 565
    .line 566
    const/4 v10, 0x0

    .line 567
    if-eqz v2, :cond_a

    .line 568
    .line 569
    check-cast v1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 570
    .line 571
    goto :goto_3

    .line 572
    :cond_a
    move-object v1, v10

    .line 573
    :goto_3
    if-eqz v1, :cond_7

    .line 574
    .line 575
    invoke-virtual {v1}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 576
    .line 577
    .line 578
    move-result-object v1

    .line 579
    sget-object v2, LW7/d;->a:Landroid/content/Context;

    .line 580
    .line 581
    if-eqz v1, :cond_7

    .line 582
    .line 583
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 584
    .line 585
    .line 586
    move-result-object v2

    .line 587
    const v3, 0x7f1409ae

    .line 588
    .line 589
    .line 590
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 591
    .line 592
    .line 593
    move-result-object v2

    .line 594
    const/4 v3, 0x0

    .line 595
    invoke-static {v1, v2, v3}, LW7/d;->c(Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar;

    .line 596
    .line 597
    .line 598
    move-result-object v1

    .line 599
    invoke-virtual {v1}, Lcom/google/android/material/snackbar/Snackbar;->l()V

    .line 600
    .line 601
    .line 602
    goto/16 :goto_1

    .line 603
    .line 604
    :cond_b
    :goto_4
    new-instance v3, Ljava/util/ArrayList;

    .line 605
    .line 606
    const/16 v7, 0xa

    .line 607
    .line 608
    invoke-static {v5, v7}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 609
    .line 610
    .line 611
    move-result v7

    .line 612
    invoke-direct {v3, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 613
    .line 614
    .line 615
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 616
    .line 617
    .line 618
    move-result-object v5

    .line 619
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 620
    .line 621
    .line 622
    move-result v7

    .line 623
    if-eqz v7, :cond_d

    .line 624
    .line 625
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    move-result-object v7

    .line 629
    check-cast v7, Ljava/lang/Integer;

    .line 630
    .line 631
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 632
    .line 633
    .line 634
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 635
    .line 636
    .line 637
    move-result v7

    .line 638
    invoke-virtual {v2, v7}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 639
    .line 640
    .line 641
    move-result-object v7

    .line 642
    invoke-virtual {v7}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 643
    .line 644
    .line 645
    move-result-object v7

    .line 646
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 647
    .line 648
    .line 649
    invoke-static {v7}, Lcom/apple/android/music/common/actionsheet/lyrics/a;->a(Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;)Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v7

    .line 653
    if-nez v7, :cond_c

    .line 654
    .line 655
    move-object/from16 v7, v21

    .line 656
    .line 657
    :cond_c
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 658
    .line 659
    .line 660
    goto :goto_5

    .line 661
    :cond_d
    new-instance v2, Landroid/os/Bundle;

    .line 662
    .line 663
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 664
    .line 665
    .line 666
    sget-object v5, Lcom/apple/android/music/common/actionsheet/S;->j:Ljava/lang/String;

    .line 667
    .line 668
    iget-object v7, v8, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;->T:Lcom/apple/android/music/model/CollectionItemView;

    .line 669
    .line 670
    invoke-virtual {v2, v5, v7}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 671
    .line 672
    .line 673
    sget-object v5, Lcom/apple/android/music/common/actionsheet/S;->k:Ljava/lang/String;

    .line 674
    .line 675
    invoke-virtual {v2, v5, v6}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 676
    .line 677
    .line 678
    sget-object v5, Lcom/apple/android/music/common/actionsheet/S;->l:Ljava/lang/String;

    .line 679
    .line 680
    const/4 v6, 0x0

    .line 681
    new-array v7, v6, [Ljava/lang/String;

    .line 682
    .line 683
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    move-result-object v3

    .line 687
    check-cast v3, [Ljava/lang/String;

    .line 688
    .line 689
    invoke-virtual {v2, v5, v3}, Landroid/os/BaseBundle;->putStringArray(Ljava/lang/String;[Ljava/lang/String;)V

    .line 690
    .line 691
    .line 692
    sget-object v3, Lcom/apple/android/music/common/actionsheet/S;->x:Ljava/lang/String;

    .line 693
    .line 694
    invoke-virtual {v2, v3, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 695
    .line 696
    .line 697
    new-instance v1, Lcom/apple/android/music/common/actionsheet/S;

    .line 698
    .line 699
    invoke-direct {v1}, Lcom/apple/android/music/common/actionsheet/S;-><init>()V

    .line 700
    .line 701
    .line 702
    invoke-virtual {v1, v2}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 703
    .line 704
    .line 705
    iget-object v2, v1, Lcom/apple/android/music/common/actionsheet/S;->h:Landroidx/lifecycle/MutableLiveData;

    .line 706
    .line 707
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 708
    .line 709
    .line 710
    move-result-object v3

    .line 711
    new-instance v5, Lcom/apple/android/music/common/actionsheet/lyrics/d;

    .line 712
    .line 713
    const/4 v6, 0x0

    .line 714
    invoke-direct {v5, v4, v6}, Lcom/apple/android/music/common/actionsheet/lyrics/d;-><init>(Landroidx/fragment/app/DialogFragment;I)V

    .line 715
    .line 716
    .line 717
    invoke-virtual {v2, v3, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 718
    .line 719
    .line 720
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 721
    .line 722
    .line 723
    move-result-object v2

    .line 724
    const-string v3, "ShareProgressDialog"

    .line 725
    .line 726
    invoke-virtual {v1, v2, v3}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 727
    .line 728
    .line 729
    const-string v10, "Social_Share"

    .line 730
    .line 731
    move v1, v6

    .line 732
    goto/16 :goto_2

    .line 733
    .line 734
    :goto_6
    if-eqz v13, :cond_e

    .line 735
    .line 736
    sget-object v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 737
    .line 738
    invoke-static {}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->getInstance()Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 739
    .line 740
    .line 741
    move-result-object v5

    .line 742
    new-instance v6, Lcom/apple/android/music/ttml/i;

    .line 743
    .line 744
    iget-object v0, v0, Lcom/apple/android/music/common/actionsheet/lyrics/e;->j:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 745
    .line 746
    invoke-direct {v6, v0}, Lcom/apple/android/music/ttml/i;-><init>(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V

    .line 747
    .line 748
    .line 749
    const-wide/16 v7, 0x0

    .line 750
    .line 751
    const-wide/16 v9, 0x0

    .line 752
    .line 753
    const/16 v11, 0xf

    .line 754
    .line 755
    const/4 v12, 0x1

    .line 756
    invoke-virtual/range {v5 .. v13}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addLyricsPlayEvent(Lcom/apple/android/music/playback/reporting/LyricsSongInfo;JJIZLjava/lang/String;)V

    .line 757
    .line 758
    .line 759
    :cond_e
    if-eqz v1, :cond_f

    .line 760
    .line 761
    invoke-static {v4}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 762
    .line 763
    .line 764
    :cond_f
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 765
    .line 766
    return-object v0

    .line 767
    :sswitch_data_0
    .sparse-switch
        -0x1e2beef1 -> :sswitch_3
        -0x1b8afeb4 -> :sswitch_2
        -0x1a1c8bd4 -> :sswitch_1
        0x73526992 -> :sswitch_0
    .end sparse-switch
.end method
