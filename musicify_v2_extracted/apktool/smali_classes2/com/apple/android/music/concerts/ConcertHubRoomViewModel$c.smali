.class public final Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;-><init>(Ljava/lang/String;Ljava/util/Map;Lj8/u;)V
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
        "Lcom/apple/android/music/concerts/x;",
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
    c = "com.apple.android.music.concerts.ConcertHubRoomViewModel$shelvesUiStateFlow$2$1"
    f = "ConcertHubRoomViewModel.kt"
    l = {
        0x23,
        0x30,
        0x33,
        0x55
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;

.field public final synthetic e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->c:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->d:Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->e:Ljava/util/Map;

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
    .locals 3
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
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->d:Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->e:Ljava/util/Map;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->c:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v0, v1, p0, v2, p2}, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;-><init>(Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->b:Ljava/lang/Object;

    .line 13
    .line 14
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->a:I

    .line 5
    .line 6
    iget-object v3, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->c:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v4, 0x4

    .line 9
    const/4 v5, 0x3

    .line 10
    const/4 v6, 0x2

    .line 11
    const/4 v7, 0x0

    .line 12
    if-eqz v2, :cond_4

    .line 13
    .line 14
    if-eq v2, v0, :cond_3

    .line 15
    .line 16
    if-eq v2, v6, :cond_2

    .line 17
    .line 18
    if-eq v2, v5, :cond_1

    .line 19
    .line 20
    if-ne v2, v4, :cond_0

    .line 21
    .line 22
    goto :goto_0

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
    iget-object v2, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v2, LQj/h;

    .line 34
    .line 35
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    iget-object v2, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->b:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v2, LQj/h;

    .line 42
    .line 43
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    :goto_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_a

    .line 51
    .line 52
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->b:Ljava/lang/Object;

    .line 56
    .line 57
    move-object v2, p1

    .line 58
    check-cast v2, LQj/h;

    .line 59
    .line 60
    if-nez v3, :cond_5

    .line 61
    .line 62
    new-instance p1, Lcom/apple/android/music/concerts/x$a;

    .line 63
    .line 64
    invoke-direct {p1, v7}, Lcom/apple/android/music/concerts/x$a;-><init>(Ljava/util/List;)V

    .line 65
    .line 66
    .line 67
    iput v0, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->a:I

    .line 68
    .line 69
    invoke-interface {v2, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    if-ne p0, v1, :cond_12

    .line 74
    .line 75
    goto/16 :goto_9

    .line 76
    .line 77
    :cond_5
    :try_start_2
    iput-object v2, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->b:Ljava/lang/Object;

    .line 78
    .line 79
    iput v6, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->a:I

    .line 80
    .line 81
    invoke-static {p0}, Lja/r;->a(Lgi/c;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-ne p1, v1, :cond_6

    .line 86
    .line 87
    goto/16 :goto_9

    .line 88
    .line 89
    :cond_6
    :goto_1
    check-cast p1, Lj8/B;

    .line 90
    .line 91
    invoke-static {p1}, Lj8/J;->f(Lj8/B;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iget-object v6, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->d:Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;

    .line 96
    .line 97
    invoke-static {v6}, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;->access$getDataSource$p(Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;)Lj8/u;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    iget-object v8, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->e:Ljava/util/Map;

    .line 102
    .line 103
    iput-object v2, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->b:Ljava/lang/Object;

    .line 104
    .line 105
    iput v5, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->a:I

    .line 106
    .line 107
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    sget-object v5, LNj/Y;->a:LXj/c;

    .line 111
    .line 112
    sget-object v5, LXj/b;->b:LXj/b;

    .line 113
    .line 114
    new-instance v6, Lj8/r;

    .line 115
    .line 116
    invoke-direct {v6, v8, p1, v3, v7}, Lj8/r;-><init>(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 117
    .line 118
    .line 119
    invoke-static {v5, v6, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    if-ne p1, v1, :cond_7

    .line 124
    .line 125
    goto/16 :goto_9

    .line 126
    .line 127
    :cond_7
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;

    .line 128
    .line 129
    if-eqz p1, :cond_10

    .line 130
    .line 131
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    if-eqz v3, :cond_8

    .line 136
    .line 137
    array-length v3, v3

    .line 138
    if-nez v3, :cond_10

    .line 139
    .line 140
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    if-eqz v3, :cond_9

    .line 145
    .line 146
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    if-eqz v3, :cond_9

    .line 151
    .line 152
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getContainers()Lcom/apple/android/music/mediaapi/models/internals/Containers;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    if-eqz v3, :cond_9

    .line 157
    .line 158
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Containers;->getOrder()[Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    goto :goto_3

    .line 163
    :cond_9
    move-object v3, v7

    .line 164
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    if-eqz p1, :cond_a

    .line 169
    .line 170
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;->getContainers()Ljava/util/Map;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    goto :goto_4

    .line 175
    :cond_a
    move-object p1, v7

    .line 176
    :goto_4
    if-eqz v3, :cond_f

    .line 177
    .line 178
    array-length v5, v3

    .line 179
    if-nez v5, :cond_b

    .line 180
    .line 181
    goto :goto_6

    .line 182
    :cond_b
    if-eqz p1, :cond_f

    .line 183
    .line 184
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 185
    .line 186
    .line 187
    move-result v5

    .line 188
    if-eqz v5, :cond_c

    .line 189
    .line 190
    goto :goto_6

    .line 191
    :cond_c
    new-instance v5, Ljava/util/ArrayList;

    .line 192
    .line 193
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 194
    .line 195
    .line 196
    array-length v6, v3

    .line 197
    const/4 v8, 0x0

    .line 198
    :goto_5
    if-ge v8, v6, :cond_e

    .line 199
    .line 200
    aget-object v9, v3, v8

    .line 201
    .line 202
    invoke-interface {p1, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v10

    .line 206
    check-cast v10, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 207
    .line 208
    if-eqz v10, :cond_d

    .line 209
    .line 210
    new-instance v11, Lkotlin/Pair;

    .line 211
    .line 212
    invoke-direct {v11, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    :cond_d
    add-int/2addr v8, v0

    .line 219
    goto :goto_5

    .line 220
    :cond_e
    new-instance p1, Lcom/apple/android/music/concerts/x$c;

    .line 221
    .line 222
    invoke-direct {p1, v5}, Lcom/apple/android/music/concerts/x$c;-><init>(Ljava/util/ArrayList;)V

    .line 223
    .line 224
    .line 225
    goto :goto_8

    .line 226
    :cond_f
    :goto_6
    new-instance p1, Lcom/apple/android/music/concerts/x$a;

    .line 227
    .line 228
    invoke-direct {p1, v7}, Lcom/apple/android/music/concerts/x$a;-><init>(Ljava/util/List;)V

    .line 229
    .line 230
    .line 231
    goto :goto_8

    .line 232
    :cond_10
    new-instance v0, Lcom/apple/android/music/concerts/x$a;

    .line 233
    .line 234
    if-eqz p1, :cond_11

    .line 235
    .line 236
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    if-eqz p1, :cond_11

    .line 241
    .line 242
    invoke-static {p1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    goto :goto_7

    .line 247
    :cond_11
    move-object p1, v7

    .line 248
    :goto_7
    invoke-direct {v0, p1}, Lcom/apple/android/music/concerts/x$a;-><init>(Ljava/util/List;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 249
    .line 250
    .line 251
    move-object p1, v0

    .line 252
    goto :goto_8

    .line 253
    :catchall_0
    new-instance p1, Lcom/apple/android/music/concerts/x$a;

    .line 254
    .line 255
    invoke-direct {p1, v7}, Lcom/apple/android/music/concerts/x$a;-><init>(Ljava/util/List;)V

    .line 256
    .line 257
    .line 258
    :goto_8
    iput-object v7, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->b:Ljava/lang/Object;

    .line 259
    .line 260
    iput v4, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$c;->a:I

    .line 261
    .line 262
    invoke-interface {v2, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    if-ne p0, v1, :cond_12

    .line 267
    .line 268
    :goto_9
    return-object v1

    .line 269
    :cond_12
    :goto_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 270
    .line 271
    return-object p0

    .line 272
    :catch_0
    move-exception p0

    .line 273
    throw p0
.end method
