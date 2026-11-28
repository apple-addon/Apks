.class final Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchCatalogueHints(Ljava/lang/String;Ljava/util/Map;)V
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
    c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogueHints$1"
    f = "MediaApiSearchSessionImpl.kt"
    l = {
        0x213,
        0x224,
        0x22b
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $queryParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $searchTerm:Ljava/lang/String;

.field I$0:I

.field I$1:I

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field L$4:Ljava/lang/Object;

.field L$5:Ljava/lang/Object;

.field L$6:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->$searchTerm:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->$queryParams:Ljava/util/Map;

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
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->$searchTerm:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->$queryParams:Ljava/util/Map;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->label:I

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v6, 0x3

    .line 9
    const/4 v7, 0x2

    .line 10
    if-eqz v2, :cond_3

    .line 11
    .line 12
    if-eq v2, v4, :cond_2

    .line 13
    .line 14
    if-eq v2, v7, :cond_1

    .line 15
    .line 16
    if-ne v2, v6, :cond_0

    .line 17
    .line 18
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->I$1:I

    .line 19
    .line 20
    iget v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->I$0:I

    .line 21
    .line 22
    iget-object v8, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$6:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v8, Ljava/lang/Integer;

    .line 25
    .line 26
    iget-object v9, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$5:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v9, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 29
    .line 30
    iget-object v10, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$4:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v10, Ljava/util/List;

    .line 33
    .line 34
    iget-object v11, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$3:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v11, Ljava/util/HashMap;

    .line 37
    .line 38
    iget-object v12, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$2:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v12, Ljava/util/HashMap;

    .line 41
    .line 42
    iget-object v13, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$1:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v13, Ljava/util/List;

    .line 45
    .line 46
    iget-object v14, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$0:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v14, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;

    .line 49
    .line 50
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    move-object/from16 v3, p1

    .line 54
    .line 55
    move/from16 v18, v4

    .line 56
    .line 57
    move v15, v6

    .line 58
    const/16 v16, 0x0

    .line 59
    .line 60
    goto/16 :goto_c

    .line 61
    .line 62
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :cond_1
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$3:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v2, Ljava/util/HashMap;

    .line 73
    .line 74
    iget-object v8, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$2:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v8, Ljava/util/HashMap;

    .line 77
    .line 78
    iget-object v9, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$1:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v9, Ljava/util/List;

    .line 81
    .line 82
    iget-object v10, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$0:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v10, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;

    .line 85
    .line 86
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    move-object/from16 v3, p1

    .line 90
    .line 91
    const/16 v16, 0x0

    .line 92
    .line 93
    goto/16 :goto_7

    .line 94
    .line 95
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    move-object/from16 v2, p1

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 105
    .line 106
    invoke-static {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getMediaApi$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Lw9/a;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    iget-object v8, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->$searchTerm:Ljava/lang/String;

    .line 111
    .line 112
    iget-object v9, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->$queryParams:Ljava/util/Map;

    .line 113
    .line 114
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->label:I

    .line 115
    .line 116
    invoke-interface {v2, v0, v8, v9}, Lw9/a;->h(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    if-ne v2, v1, :cond_4

    .line 121
    .line 122
    goto/16 :goto_b

    .line 123
    .line 124
    :cond_4
    :goto_0
    move-object v10, v2

    .line 125
    check-cast v10, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;

    .line 126
    .line 127
    if-eqz v10, :cond_5

    .line 128
    .line 129
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    if-eqz v2, :cond_5

    .line 134
    .line 135
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;->getSuggestions()Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    move-object v9, v2

    .line 140
    goto :goto_1

    .line 141
    :cond_5
    const/4 v9, 0x0

    .line 142
    :goto_1
    new-instance v8, Ljava/util/HashMap;

    .line 143
    .line 144
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 145
    .line 146
    .line 147
    new-instance v2, Ljava/util/HashMap;

    .line 148
    .line 149
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 150
    .line 151
    .line 152
    if-eqz v9, :cond_b

    .line 153
    .line 154
    move-object v11, v9

    .line 155
    check-cast v11, Ljava/lang/Iterable;

    .line 156
    .line 157
    iget-object v12, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 158
    .line 159
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 160
    .line 161
    .line 162
    move-result-object v11

    .line 163
    const/4 v13, 0x0

    .line 164
    :goto_2
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 165
    .line 166
    .line 167
    move-result v14

    .line 168
    if-eqz v14, :cond_b

    .line 169
    .line 170
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v14

    .line 174
    add-int/lit8 v15, v13, 0x1

    .line 175
    .line 176
    if-ltz v13, :cond_a

    .line 177
    .line 178
    check-cast v14, Lcom/apple/android/music/mediaapi/models/Search2Hint;

    .line 179
    .line 180
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Search2Hint;->getContent()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 181
    .line 182
    .line 183
    move-result-object v16

    .line 184
    if-eqz v16, :cond_6

    .line 185
    .line 186
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v16

    .line 190
    move-object/from16 v3, v16

    .line 191
    .line 192
    :goto_3
    const/16 v16, 0x0

    .line 193
    .line 194
    goto :goto_4

    .line 195
    :cond_6
    const/4 v3, 0x0

    .line 196
    goto :goto_3

    .line 197
    :goto_4
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Search2Hint;->getContent()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 198
    .line 199
    .line 200
    move-result-object v17

    .line 201
    if-eqz v17, :cond_7

    .line 202
    .line 203
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 204
    .line 205
    .line 206
    move-result v5

    .line 207
    new-instance v6, Ljava/lang/Integer;

    .line 208
    .line 209
    invoke-direct {v6, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 210
    .line 211
    .line 212
    goto :goto_5

    .line 213
    :cond_7
    move-object/from16 v6, v16

    .line 214
    .line 215
    :goto_5
    invoke-static {v12, v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getContentTypeToLookInML(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/lang/Integer;)Z

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    if-eqz v3, :cond_9

    .line 220
    .line 221
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 222
    .line 223
    .line 224
    move-result v6

    .line 225
    if-nez v6, :cond_8

    .line 226
    .line 227
    goto :goto_6

    .line 228
    :cond_8
    if-eqz v5, :cond_9

    .line 229
    .line 230
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Search2Hint;->getContent()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    invoke-virtual {v8, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    new-instance v5, Ljava/lang/Integer;

    .line 238
    .line 239
    invoke-direct {v5, v13}, Ljava/lang/Integer;-><init>(I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v2, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    :cond_9
    :goto_6
    move v13, v15

    .line 246
    const/4 v6, 0x3

    .line 247
    goto :goto_2

    .line 248
    :cond_a
    const/16 v16, 0x0

    .line 249
    .line 250
    invoke-static {}, Lbi/o;->z()V

    .line 251
    .line 252
    .line 253
    throw v16

    .line 254
    :cond_b
    const/16 v16, 0x0

    .line 255
    .line 256
    invoke-virtual {v8}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    if-eqz v3, :cond_18

    .line 261
    .line 262
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 263
    .line 264
    .line 265
    move-result v3

    .line 266
    if-eqz v3, :cond_c

    .line 267
    .line 268
    goto/16 :goto_e

    .line 269
    .line 270
    :cond_c
    sget-object v3, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->Companion:Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;

    .line 271
    .line 272
    invoke-virtual {v8}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 273
    .line 274
    .line 275
    move-result-object v5

    .line 276
    const-string v6, "<get-values>(...)"

    .line 277
    .line 278
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    check-cast v5, Ljava/lang/Iterable;

    .line 282
    .line 283
    invoke-static {v5}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 284
    .line 285
    .line 286
    move-result-object v5

    .line 287
    iget-object v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 288
    .line 289
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->getScope()LNj/G;

    .line 290
    .line 291
    .line 292
    move-result-object v6

    .line 293
    iput-object v10, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$0:Ljava/lang/Object;

    .line 294
    .line 295
    iput-object v9, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$1:Ljava/lang/Object;

    .line 296
    .line 297
    iput-object v8, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$2:Ljava/lang/Object;

    .line 298
    .line 299
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$3:Ljava/lang/Object;

    .line 300
    .line 301
    iput v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->label:I

    .line 302
    .line 303
    invoke-virtual {v3, v5, v6, v0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->queryEntitiesInLibrary(Ljava/util/List;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v3

    .line 307
    if-ne v3, v1, :cond_d

    .line 308
    .line 309
    goto/16 :goto_b

    .line 310
    .line 311
    :cond_d
    :goto_7
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 312
    .line 313
    if-eqz v3, :cond_e

    .line 314
    .line 315
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    goto :goto_8

    .line 320
    :cond_e
    move-object/from16 v3, v16

    .line 321
    .line 322
    :goto_8
    if-eqz v9, :cond_f

    .line 323
    .line 324
    move-object v5, v9

    .line 325
    check-cast v5, Ljava/util/Collection;

    .line 326
    .line 327
    invoke-static {v5}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 328
    .line 329
    .line 330
    move-result-object v5

    .line 331
    goto :goto_9

    .line 332
    :cond_f
    move-object/from16 v5, v16

    .line 333
    .line 334
    :goto_9
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    if-eqz v3, :cond_10

    .line 338
    .line 339
    array-length v6, v3

    .line 340
    new-instance v11, Ljava/lang/Integer;

    .line 341
    .line 342
    invoke-direct {v11, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 343
    .line 344
    .line 345
    :cond_10
    if-eqz v3, :cond_16

    .line 346
    .line 347
    array-length v6, v3

    .line 348
    move-object v11, v2

    .line 349
    move v2, v6

    .line 350
    move-object v12, v8

    .line 351
    move-object v13, v9

    .line 352
    move-object v14, v10

    .line 353
    move-object v9, v3

    .line 354
    move-object v10, v5

    .line 355
    const/4 v5, 0x0

    .line 356
    :goto_a
    if-ge v5, v2, :cond_15

    .line 357
    .line 358
    aget-object v3, v9, v5

    .line 359
    .line 360
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v6

    .line 364
    invoke-interface {v11, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v6

    .line 368
    move-object v8, v6

    .line 369
    check-cast v8, Ljava/lang/Integer;

    .line 370
    .line 371
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v6

    .line 375
    invoke-interface {v12, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v6

    .line 379
    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 380
    .line 381
    new-instance v15, Ljava/lang/Integer;

    .line 382
    .line 383
    invoke-direct {v15, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 384
    .line 385
    .line 386
    move/from16 v18, v4

    .line 387
    .line 388
    new-instance v4, Ljava/lang/Integer;

    .line 389
    .line 390
    invoke-direct {v4, v7}, Ljava/lang/Integer;-><init>(I)V

    .line 391
    .line 392
    .line 393
    filled-new-array {v15, v4}, [Ljava/lang/Integer;

    .line 394
    .line 395
    .line 396
    move-result-object v4

    .line 397
    invoke-static {v4}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 398
    .line 399
    .line 400
    move-result-object v4

    .line 401
    iput-object v14, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$0:Ljava/lang/Object;

    .line 402
    .line 403
    iput-object v13, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$1:Ljava/lang/Object;

    .line 404
    .line 405
    iput-object v12, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$2:Ljava/lang/Object;

    .line 406
    .line 407
    iput-object v11, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$3:Ljava/lang/Object;

    .line 408
    .line 409
    iput-object v10, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$4:Ljava/lang/Object;

    .line 410
    .line 411
    iput-object v9, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$5:Ljava/lang/Object;

    .line 412
    .line 413
    iput-object v8, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->L$6:Ljava/lang/Object;

    .line 414
    .line 415
    iput v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->I$0:I

    .line 416
    .line 417
    iput v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->I$1:I

    .line 418
    .line 419
    const/4 v15, 0x3

    .line 420
    iput v15, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->label:I

    .line 421
    .line 422
    sget-object v7, Lbi/z;->a:Lbi/z;

    .line 423
    .line 424
    invoke-static {v6, v3, v4, v7, v0}, LC9/E;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Set;Ljava/util/Set;Lgi/c;)Ljava/io/Serializable;

    .line 425
    .line 426
    .line 427
    move-result-object v3

    .line 428
    if-ne v3, v1, :cond_11

    .line 429
    .line 430
    :goto_b
    return-object v1

    .line 431
    :cond_11
    :goto_c
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 432
    .line 433
    if-eqz v8, :cond_14

    .line 434
    .line 435
    if-eqz v13, :cond_12

    .line 436
    .line 437
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 438
    .line 439
    .line 440
    move-result v4

    .line 441
    invoke-interface {v13, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v4

    .line 445
    check-cast v4, Lcom/apple/android/music/mediaapi/models/Search2Hint;

    .line 446
    .line 447
    goto :goto_d

    .line 448
    :cond_12
    move-object/from16 v4, v16

    .line 449
    .line 450
    :goto_d
    if-eqz v4, :cond_14

    .line 451
    .line 452
    if-eqz v3, :cond_13

    .line 453
    .line 454
    invoke-virtual {v4, v3}, Lcom/apple/android/music/mediaapi/models/Search2Hint;->setContent(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 455
    .line 456
    .line 457
    :cond_13
    if-eqz v10, :cond_14

    .line 458
    .line 459
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 460
    .line 461
    .line 462
    move-result v3

    .line 463
    invoke-interface {v10, v3, v4}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v3

    .line 467
    check-cast v3, Lcom/apple/android/music/mediaapi/models/Search2Hint;

    .line 468
    .line 469
    :cond_14
    add-int/lit8 v5, v5, 0x1

    .line 470
    .line 471
    move/from16 v4, v18

    .line 472
    .line 473
    const/4 v7, 0x2

    .line 474
    goto :goto_a

    .line 475
    :cond_15
    move-object v5, v10

    .line 476
    move-object v10, v14

    .line 477
    :cond_16
    move-object v1, v5

    .line 478
    check-cast v1, Ljava/util/Collection;

    .line 479
    .line 480
    if-eqz v1, :cond_18

    .line 481
    .line 482
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 483
    .line 484
    .line 485
    move-result v1

    .line 486
    if-eqz v1, :cond_17

    .line 487
    .line 488
    goto :goto_e

    .line 489
    :cond_17
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;

    .line 490
    .line 491
    .line 492
    move-result-object v1

    .line 493
    if-eqz v1, :cond_18

    .line 494
    .line 495
    invoke-virtual {v1, v5}, Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;->setSuggestions(Ljava/util/List;)V

    .line 496
    .line 497
    .line 498
    :cond_18
    :goto_e
    if-eqz v10, :cond_19

    .line 499
    .line 500
    iget-object v0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 501
    .line 502
    invoke-static {v0, v10}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$postHintsSearchValue(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;)V

    .line 503
    .line 504
    .line 505
    :cond_19
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 506
    .line 507
    return-object v0
.end method
