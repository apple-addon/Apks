.class public final Lj8/p;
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
    c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchConcert$1"
    f = "ConcertRemoteDataSource.kt"
    l = {
        0x45,
        0x49,
        0x49
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lj8/p;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lj8/p;->c:Ljava/lang/String;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance v0, Lj8/p;

    .line 2
    .line 3
    iget-object p0, p0, Lj8/p;->c:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lj8/p;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lj8/p;->b:Ljava/lang/Object;

    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lj8/p;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lj8/p;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lj8/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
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
    iget v2, v0, Lj8/p;->a:I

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
    iget-object v2, v0, Lj8/p;->b:Ljava/lang/Object;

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
    iget-object v2, v0, Lj8/p;->b:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v2, LQj/h;

    .line 50
    .line 51
    iget-object v7, v0, Lj8/p;->c:Ljava/lang/String;

    .line 52
    .line 53
    if-nez v7, :cond_4

    .line 54
    .line 55
    iput v6, v0, Lj8/p;->a:I

    .line 56
    .line 57
    invoke-interface {v2, v3, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-ne v0, v1, :cond_6

    .line 62
    .line 63
    goto/16 :goto_2

    .line 64
    .line 65
    :cond_4
    new-instance v8, Lkotlin/Pair;

    .line 66
    .line 67
    const-string v6, "platform"

    .line 68
    .line 69
    const-string v9, "android"

    .line 70
    .line 71
    invoke-direct {v8, v6, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const-string v6, "playlists"

    .line 75
    .line 76
    const-string v9, "artists"

    .line 77
    .line 78
    const-string v10, "venues"

    .line 79
    .line 80
    filled-new-array {v9, v10, v6}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-static {v6}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    move-object v11, v6

    .line 89
    check-cast v11, Ljava/lang/Iterable;

    .line 90
    .line 91
    const/4 v14, 0x0

    .line 92
    const/16 v16, 0x3e

    .line 93
    .line 94
    const-string v12, ","

    .line 95
    .line 96
    const/4 v13, 0x0

    .line 97
    const/4 v15, 0x0

    .line 98
    invoke-static/range {v11 .. v16}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    new-instance v11, Lkotlin/Pair;

    .line 103
    .line 104
    const-string v12, "include"

    .line 105
    .line 106
    invoke-direct {v11, v12, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    new-instance v6, Lkotlin/Pair;

    .line 110
    .line 111
    const-string v12, "views"

    .line 112
    .line 113
    const-string v13, "more-upcoming-concerts"

    .line 114
    .line 115
    invoke-direct {v6, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    move-object v12, v11

    .line 119
    new-instance v11, Lkotlin/Pair;

    .line 120
    .line 121
    const-string v13, "extend"

    .line 122
    .line 123
    const-string v14, "tickets,eventDataProviders"

    .line 124
    .line 125
    invoke-direct {v11, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    filled-new-array {v9, v10}, [Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v9

    .line 132
    invoke-static {v9}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v9

    .line 136
    move-object v13, v9

    .line 137
    check-cast v13, Ljava/lang/Iterable;

    .line 138
    .line 139
    const/16 v16, 0x0

    .line 140
    .line 141
    const/16 v18, 0x3e

    .line 142
    .line 143
    const-string v14, ","

    .line 144
    .line 145
    const/4 v15, 0x0

    .line 146
    const/16 v17, 0x0

    .line 147
    .line 148
    invoke-static/range {v13 .. v18}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    move-object v10, v12

    .line 153
    new-instance v12, Lkotlin/Pair;

    .line 154
    .line 155
    const-string v13, "include[concerts]"

    .line 156
    .line 157
    invoke-direct {v12, v13, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    new-instance v13, Lkotlin/Pair;

    .line 161
    .line 162
    const-string v9, "include[artists]"

    .line 163
    .line 164
    const-string v14, "default-playable-content"

    .line 165
    .line 166
    invoke-direct {v13, v9, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    new-instance v14, Lkotlin/Pair;

    .line 170
    .line 171
    const-string v9, "limit[more-upcoming-concerts]"

    .line 172
    .line 173
    const-string v15, "5"

    .line 174
    .line 175
    invoke-direct {v14, v9, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    move-object v9, v10

    .line 179
    move-object v10, v6

    .line 180
    filled-new-array/range {v8 .. v14}, [Lkotlin/Pair;

    .line 181
    .line 182
    .line 183
    move-result-object v6

    .line 184
    invoke-static {v6}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    sget-object v8, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 189
    .line 190
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 191
    .line 192
    .line 193
    move-result-object v8

    .line 194
    iput-object v2, v0, Lj8/p;->b:Ljava/lang/Object;

    .line 195
    .line 196
    iput v5, v0, Lj8/p;->a:I

    .line 197
    .line 198
    invoke-interface {v8, v0, v7, v6}, Lw9/a;->I(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    if-ne v5, v1, :cond_5

    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_5
    :goto_1
    iput-object v3, v0, Lj8/p;->b:Ljava/lang/Object;

    .line 206
    .line 207
    iput v4, v0, Lj8/p;->a:I

    .line 208
    .line 209
    invoke-interface {v2, v5, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    if-ne v0, v1, :cond_6

    .line 214
    .line 215
    :goto_2
    return-object v1

    .line 216
    :cond_6
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 217
    .line 218
    return-object v0
.end method
