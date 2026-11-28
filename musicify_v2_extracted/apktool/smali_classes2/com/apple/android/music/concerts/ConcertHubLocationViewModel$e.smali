.class public final Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;-><init>(Lj8/u;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/music/concerts/z;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$searchResultUiStateFlow$1$1"
    f = "ConcertHubLocationViewModel.kt"
    l = {
        0xd0,
        0xd3,
        0xfd
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->c:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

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
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 6
    .line 7
    invoke-direct {v0, p0, v1, p2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->b:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    const/4 v1, 0x1

    .line 4
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 5
    .line 6
    iget v3, v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->a:I

    .line 7
    .line 8
    const/4 v4, 0x3

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x0

    .line 11
    if-eqz v3, :cond_3

    .line 12
    .line 13
    if-eq v3, v1, :cond_2

    .line 14
    .line 15
    if-eq v3, v5, :cond_1

    .line 16
    .line 17
    if-ne v3, v4, :cond_0

    .line 18
    .line 19
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_11

    .line 23
    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v0

    .line 32
    :cond_1
    iget-object v3, v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v3, LQj/h;

    .line 35
    .line 36
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    move-object/from16 v5, p1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object v3, v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->b:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v3, LQj/h;

    .line 52
    .line 53
    iget-object v7, v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->c:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    if-nez v8, :cond_5

    .line 60
    .line 61
    sget-object v4, Lcom/apple/android/music/concerts/z$a;->a:Lcom/apple/android/music/concerts/z$a;

    .line 62
    .line 63
    iput v1, v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->a:I

    .line 64
    .line 65
    invoke-interface {v3, v4, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-ne v0, v2, :cond_4

    .line 70
    .line 71
    goto/16 :goto_10

    .line 72
    .line 73
    :cond_4
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object v0

    .line 76
    :cond_5
    iget-object v8, v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 77
    .line 78
    invoke-static {v8}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->access$getDataSource$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)Lj8/u;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    iput-object v3, v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->b:Ljava/lang/Object;

    .line 83
    .line 84
    iput v5, v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->a:I

    .line 85
    .line 86
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    sget-object v5, LNj/Y;->a:LXj/c;

    .line 90
    .line 91
    sget-object v5, LXj/b;->b:LXj/b;

    .line 92
    .line 93
    new-instance v8, Lj8/s;

    .line 94
    .line 95
    invoke-direct {v8, v7, v6}, Lj8/s;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 96
    .line 97
    .line 98
    invoke-static {v5, v8, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    if-ne v5, v2, :cond_6

    .line 103
    .line 104
    goto/16 :goto_10

    .line 105
    .line 106
    :cond_6
    :goto_1
    check-cast v5, Lk9/l;

    .line 107
    .line 108
    if-eqz v5, :cond_7

    .line 109
    .line 110
    iget-object v7, v5, Lk9/l;->a:[Lk9/m;

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_7
    move-object v7, v6

    .line 114
    :goto_2
    if-eqz v5, :cond_8

    .line 115
    .line 116
    iget-object v5, v5, Lk9/l;->b:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_8
    move-object v5, v6

    .line 120
    :goto_3
    if-eqz v5, :cond_a

    .line 121
    .line 122
    array-length v5, v5

    .line 123
    if-nez v5, :cond_9

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_9
    new-instance v1, Lcom/apple/android/music/concerts/z$b;

    .line 127
    .line 128
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 129
    .line 130
    .line 131
    goto/16 :goto_f

    .line 132
    .line 133
    :cond_a
    :goto_4
    if-eqz v7, :cond_15

    .line 134
    .line 135
    array-length v5, v7

    .line 136
    if-nez v5, :cond_b

    .line 137
    .line 138
    goto/16 :goto_e

    .line 139
    .line 140
    :cond_b
    new-instance v5, Ljava/util/ArrayList;

    .line 141
    .line 142
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 143
    .line 144
    .line 145
    array-length v8, v7

    .line 146
    const/4 v9, 0x0

    .line 147
    :goto_5
    if-ge v9, v8, :cond_14

    .line 148
    .line 149
    aget-object v10, v7, v9

    .line 150
    .line 151
    iget-object v11, v10, Lk9/m;->b:Lk9/k;

    .line 152
    .line 153
    if-eqz v11, :cond_c

    .line 154
    .line 155
    iget-object v12, v11, Lk9/k;->a:Ljava/lang/Double;

    .line 156
    .line 157
    goto :goto_6

    .line 158
    :cond_c
    move-object v12, v6

    .line 159
    :goto_6
    if-eqz v11, :cond_d

    .line 160
    .line 161
    iget-object v11, v11, Lk9/k;->b:Ljava/lang/Double;

    .line 162
    .line 163
    goto :goto_7

    .line 164
    :cond_d
    move-object v11, v6

    .line 165
    :goto_7
    if-eqz v12, :cond_12

    .line 166
    .line 167
    if-eqz v11, :cond_12

    .line 168
    .line 169
    new-instance v14, Lj8/B;

    .line 170
    .line 171
    invoke-virtual {v12}, Ljava/lang/Double;->doubleValue()D

    .line 172
    .line 173
    .line 174
    move-result-wide v12

    .line 175
    invoke-virtual {v11}, Ljava/lang/Double;->doubleValue()D

    .line 176
    .line 177
    .line 178
    move-result-wide v16

    .line 179
    sget-object v11, Lj8/J;->a:Lj8/J;

    .line 180
    .line 181
    iget-object v15, v10, Lk9/m;->d:Ljava/lang/String;

    .line 182
    .line 183
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    invoke-static {v15}, Lj8/J;->i(Ljava/lang/String;)Lj8/K;

    .line 187
    .line 188
    .line 189
    move-result-object v18

    .line 190
    const/16 v19, 0x4

    .line 191
    .line 192
    move-wide/from16 v20, v12

    .line 193
    .line 194
    move-object v13, v14

    .line 195
    move-wide/from16 v14, v20

    .line 196
    .line 197
    invoke-direct/range {v13 .. v19}, Lj8/B;-><init>(DDLj8/K;I)V

    .line 198
    .line 199
    .line 200
    move-object v14, v13

    .line 201
    invoke-static {v14}, Lj8/J;->f(Lj8/B;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v15

    .line 205
    iget-object v11, v10, Lk9/m;->a:[Ljava/lang/String;

    .line 206
    .line 207
    if-eqz v11, :cond_e

    .line 208
    .line 209
    invoke-static {v11}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v12

    .line 213
    check-cast v12, Ljava/lang/String;

    .line 214
    .line 215
    move-object/from16 v17, v12

    .line 216
    .line 217
    goto :goto_8

    .line 218
    :cond_e
    move-object/from16 v17, v6

    .line 219
    .line 220
    :goto_8
    if-eqz v11, :cond_10

    .line 221
    .line 222
    invoke-static {v1, v11}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v11

    .line 226
    check-cast v11, Ljava/lang/String;

    .line 227
    .line 228
    if-nez v11, :cond_f

    .line 229
    .line 230
    goto :goto_a

    .line 231
    :cond_f
    :goto_9
    move-object/from16 v18, v11

    .line 232
    .line 233
    goto :goto_b

    .line 234
    :cond_10
    :goto_a
    const-string v11, ""

    .line 235
    .line 236
    goto :goto_9

    .line 237
    :goto_b
    if-eqz v15, :cond_12

    .line 238
    .line 239
    if-eqz v17, :cond_12

    .line 240
    .line 241
    new-instance v13, Lj8/C;

    .line 242
    .line 243
    iget-object v10, v10, Lk9/m;->g:Ljava/lang/String;

    .line 244
    .line 245
    if-nez v10, :cond_11

    .line 246
    .line 247
    move-object/from16 v16, v17

    .line 248
    .line 249
    goto :goto_c

    .line 250
    :cond_11
    move-object/from16 v16, v10

    .line 251
    .line 252
    :goto_c
    invoke-direct/range {v13 .. v18}, Lj8/C;-><init>(Lj8/B;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    goto :goto_d

    .line 256
    :cond_12
    move-object v13, v6

    .line 257
    :goto_d
    if-eqz v13, :cond_13

    .line 258
    .line 259
    invoke-virtual {v5, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    :cond_13
    add-int/2addr v9, v1

    .line 263
    goto :goto_5

    .line 264
    :cond_14
    new-instance v1, Lcom/apple/android/music/concerts/z$c;

    .line 265
    .line 266
    invoke-static {v5}, LC4/f;->m(Ljava/util/List;)LSb/B3;

    .line 267
    .line 268
    .line 269
    move-result-object v5

    .line 270
    invoke-direct {v1, v5}, Lcom/apple/android/music/concerts/z$c;-><init>(LSb/B3;)V

    .line 271
    .line 272
    .line 273
    goto :goto_f

    .line 274
    :cond_15
    :goto_e
    sget-object v1, Lcom/apple/android/music/concerts/z$a;->a:Lcom/apple/android/music/concerts/z$a;

    .line 275
    .line 276
    :goto_f
    iput-object v6, v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->b:Ljava/lang/Object;

    .line 277
    .line 278
    iput v4, v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$e;->a:I

    .line 279
    .line 280
    invoke-interface {v3, v1, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    if-ne v0, v2, :cond_16

    .line 285
    .line 286
    :goto_10
    return-object v2

    .line 287
    :cond_16
    :goto_11
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 288
    .line 289
    return-object v0
.end method
