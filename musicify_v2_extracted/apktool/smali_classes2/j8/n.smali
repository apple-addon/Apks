.class public final Lj8/n;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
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
    c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchArtistConcertRoom$1"
    f = "ConcertRemoteDataSource.kt"
    l = {
        0x53,
        0x57,
        0x57
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lj8/n;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lj8/n;->c:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lj8/n;->d:Ljava/lang/String;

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
    new-instance v0, Lj8/n;

    .line 2
    .line 3
    iget-object v1, p0, Lj8/n;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lj8/n;->d:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lj8/n;-><init>(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lj8/n;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lj8/n;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lj8/n;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lj8/n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lj8/n;->a:I

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x3

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x1

    .line 11
    if-eqz v2, :cond_3

    .line 12
    .line 13
    if-eq v2, v6, :cond_2

    .line 14
    .line 15
    if-eq v2, v5, :cond_1

    .line 16
    .line 17
    if-ne v2, v4, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0

    .line 28
    :cond_1
    iget-object v2, v0, Lj8/n;->b:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v2, LQj/h;

    .line 31
    .line 32
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    move-object/from16 v5, p1

    .line 36
    .line 37
    goto/16 :goto_1

    .line 38
    .line 39
    :cond_2
    :goto_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto/16 :goto_3

    .line 43
    .line 44
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object v2, v0, Lj8/n;->b:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v2, LQj/h;

    .line 50
    .line 51
    iget-object v7, v0, Lj8/n;->c:Ljava/lang/String;

    .line 52
    .line 53
    if-nez v7, :cond_4

    .line 54
    .line 55
    iput v6, v0, Lj8/n;->a:I

    .line 56
    .line 57
    invoke-interface {v2, v3, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-ne v0, v1, :cond_7

    .line 62
    .line 63
    goto/16 :goto_2

    .line 64
    .line 65
    :cond_4
    const-string v6, "all-upcoming-concerts"

    .line 66
    .line 67
    filled-new-array {v6}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    invoke-static {v6}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    new-instance v6, Lkotlin/Pair;

    .line 76
    .line 77
    const-string v9, "platform"

    .line 78
    .line 79
    const-string v10, "android"

    .line 80
    .line 81
    invoke-direct {v6, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    new-instance v9, Lkotlin/Pair;

    .line 85
    .line 86
    const-string v10, "art[url]"

    .line 87
    .line 88
    const-string v11, "c,f"

    .line 89
    .line 90
    invoke-direct {v9, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    new-instance v10, Lkotlin/Pair;

    .line 94
    .line 95
    const-string v11, "extend[concerts]"

    .line 96
    .line 97
    const-string v12, "tickets,eventDataProviders"

    .line 98
    .line 99
    invoke-direct {v10, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    const-string v11, "artists"

    .line 103
    .line 104
    const-string v12, "venues"

    .line 105
    .line 106
    filled-new-array {v11, v12}, [Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v11

    .line 110
    invoke-static {v11}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v11

    .line 114
    move-object v12, v11

    .line 115
    check-cast v12, Ljava/lang/Iterable;

    .line 116
    .line 117
    const/4 v15, 0x0

    .line 118
    const/16 v17, 0x3e

    .line 119
    .line 120
    const-string v13, ","

    .line 121
    .line 122
    const/4 v14, 0x0

    .line 123
    const/16 v16, 0x0

    .line 124
    .line 125
    invoke-static/range {v12 .. v17}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v11

    .line 129
    new-instance v12, Lkotlin/Pair;

    .line 130
    .line 131
    const-string v13, "include[concerts]"

    .line 132
    .line 133
    invoke-direct {v12, v13, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    filled-new-array {v6, v9, v10, v12}, [Lkotlin/Pair;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    invoke-static {v6}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    iget-object v9, v0, Lj8/n;->d:Ljava/lang/String;

    .line 145
    .line 146
    if-eqz v9, :cond_5

    .line 147
    .line 148
    const-string v10, "nearby-upcoming-concerts"

    .line 149
    .line 150
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    const-string v10, "geoHashLocation"

    .line 154
    .line 155
    invoke-virtual {v6, v10, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    :cond_5
    const/4 v11, 0x0

    .line 159
    const/16 v13, 0x3e

    .line 160
    .line 161
    const-string v9, ","

    .line 162
    .line 163
    const/4 v10, 0x0

    .line 164
    const/4 v12, 0x0

    .line 165
    invoke-static/range {v8 .. v13}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v8

    .line 169
    const-string v9, "views"

    .line 170
    .line 171
    invoke-virtual {v6, v9, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    sget-object v8, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 175
    .line 176
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    sget-object v9, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 181
    .line 182
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    iput-object v2, v0, Lj8/n;->b:Ljava/lang/Object;

    .line 187
    .line 188
    iput v5, v0, Lj8/n;->a:I

    .line 189
    .line 190
    invoke-interface {v8, v0, v9, v7, v6}, Lw9/a;->b0(Lgi/c;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    if-ne v5, v1, :cond_6

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_6
    :goto_1
    iput-object v3, v0, Lj8/n;->b:Ljava/lang/Object;

    .line 198
    .line 199
    iput v4, v0, Lj8/n;->a:I

    .line 200
    .line 201
    invoke-interface {v2, v5, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    if-ne v0, v1, :cond_7

    .line 206
    .line 207
    :goto_2
    return-object v1

    .line 208
    :cond_7
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 209
    .line 210
    return-object v0
.end method
