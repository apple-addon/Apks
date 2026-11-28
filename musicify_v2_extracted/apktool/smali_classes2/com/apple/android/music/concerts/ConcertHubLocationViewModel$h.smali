.class public final Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->updateRecentLocations(Lj8/B;)V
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
    c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$updateRecentLocations$1"
    f = "ConcertHubLocationViewModel.kt"
    l = {
        0x122,
        0xb7,
        0xbe,
        0xc4,
        0xc4
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Lj8/B;

.field public c:I

.field public final synthetic d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

.field public final synthetic e:Lj8/B;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lj8/B;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;",
            "Lj8/B;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->e:Lj8/B;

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
    new-instance p1, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->e:Lj8/B;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lj8/B;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->c:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 6
    .line 7
    const/4 v3, 0x5

    .line 8
    const/4 v4, 0x4

    .line 9
    const/4 v5, 0x3

    .line 10
    const/4 v6, 0x2

    .line 11
    const/4 v7, 0x1

    .line 12
    const/4 v8, 0x0

    .line 13
    if-eqz v1, :cond_5

    .line 14
    .line 15
    if-eq v1, v7, :cond_4

    .line 16
    .line 17
    if-eq v1, v6, :cond_3

    .line 18
    .line 19
    if-eq v1, v5, :cond_2

    .line 20
    .line 21
    if-eq v1, v4, :cond_1

    .line 22
    .line 23
    if-ne v1, v3, :cond_0

    .line 24
    .line 25
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto/16 :goto_6

    .line 29
    .line 30
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 33
    .line 34
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, LQj/j0;

    .line 41
    .line 42
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_4

    .line 46
    .line 47
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->a:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v1, LZj/a;

    .line 50
    .line 51
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    goto/16 :goto_3

    .line 55
    .line 56
    :catchall_0
    move-exception p0

    .line 57
    goto/16 :goto_7

    .line 58
    .line 59
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->b:Lj8/B;

    .line 60
    .line 61
    iget-object v6, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->a:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v6, LZj/a;

    .line 64
    .line 65
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :catchall_1
    move-exception p0

    .line 70
    move-object v1, v6

    .line 71
    goto/16 :goto_7

    .line 72
    .line 73
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->b:Lj8/B;

    .line 74
    .line 75
    iget-object v7, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->a:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v7, LZj/a;

    .line 78
    .line 79
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    move-object p1, v1

    .line 83
    move-object v1, v7

    .line 84
    goto :goto_0

    .line 85
    :cond_5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    invoke-static {v2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->access$getRecentLocationsMutex$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)LZj/a;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->a:Ljava/lang/Object;

    .line 93
    .line 94
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->e:Lj8/B;

    .line 95
    .line 96
    iput-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->b:Lj8/B;

    .line 97
    .line 98
    iput v7, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->c:I

    .line 99
    .line 100
    invoke-interface {p1, p0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    if-ne v7, v0, :cond_6

    .line 105
    .line 106
    goto/16 :goto_5

    .line 107
    .line 108
    :cond_6
    move-object v12, v1

    .line 109
    move-object v1, p1

    .line 110
    move-object p1, v12

    .line 111
    :goto_0
    :try_start_2
    sget-object v7, Lja/r;->a:Lja/r;

    .line 112
    .line 113
    iput-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->a:Ljava/lang/Object;

    .line 114
    .line 115
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->b:Lj8/B;

    .line 116
    .line 117
    iput v6, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->c:I

    .line 118
    .line 119
    invoke-virtual {v7, p0}, Lja/r;->e(Lgi/c;)Ljava/io/Serializable;

    .line 120
    .line 121
    .line 122
    move-result-object v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 123
    if-ne v6, v0, :cond_7

    .line 124
    .line 125
    goto/16 :goto_5

    .line 126
    .line 127
    :cond_7
    move-object v12, v1

    .line 128
    move-object v1, p1

    .line 129
    move-object p1, v6

    .line 130
    move-object v6, v12

    .line 131
    :goto_1
    :try_start_3
    check-cast p1, Ljava/util/List;

    .line 132
    .line 133
    invoke-static {}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 137
    .line 138
    .line 139
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    check-cast v7, Ljava/util/Collection;

    .line 144
    .line 145
    check-cast p1, Ljava/lang/Iterable;

    .line 146
    .line 147
    new-instance v9, Ljava/util/ArrayList;

    .line 148
    .line 149
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    :cond_8
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 157
    .line 158
    .line 159
    move-result v10

    .line 160
    if-eqz v10, :cond_9

    .line 161
    .line 162
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v10

    .line 166
    move-object v11, v10

    .line 167
    check-cast v11, Lj8/B;

    .line 168
    .line 169
    invoke-static {v11, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v11

    .line 173
    if-nez v11, :cond_8

    .line 174
    .line 175
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_9
    invoke-static {v9, v7}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    const/16 v1, 0x14

    .line 184
    .line 185
    invoke-static {p1, v1}, Lbi/v;->G0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    sget-object v1, Lja/r;->a:Lja/r;

    .line 190
    .line 191
    iput-object v6, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->a:Ljava/lang/Object;

    .line 192
    .line 193
    iput-object v8, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->b:Lj8/B;

    .line 194
    .line 195
    iput v5, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->c:I

    .line 196
    .line 197
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 198
    .line 199
    .line 200
    invoke-static {p1, p0}, Lja/r;->i(Ljava/util/List;Lgi/i;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 204
    if-ne p1, v0, :cond_a

    .line 205
    .line 206
    goto :goto_5

    .line 207
    :cond_a
    move-object v1, v6

    .line 208
    :goto_3
    :try_start_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 209
    .line 210
    invoke-interface {v1, v8}, LZj/a;->b(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    invoke-static {v2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->access$get_recentLocationsStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)LQj/j0;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    sget-object p1, Lj8/J;->a:Lj8/J;

    .line 218
    .line 219
    iput-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->a:Ljava/lang/Object;

    .line 220
    .line 221
    iput v4, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->c:I

    .line 222
    .line 223
    invoke-virtual {p1, p0}, Lj8/J;->g(Lgi/c;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    if-ne p1, v0, :cond_b

    .line 228
    .line 229
    goto :goto_5

    .line 230
    :cond_b
    :goto_4
    check-cast p1, Ljava/util/List;

    .line 231
    .line 232
    invoke-static {p1}, LC4/f;->m(Ljava/util/List;)LSb/B3;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    iput-object v8, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->a:Ljava/lang/Object;

    .line 237
    .line 238
    iput v3, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;->c:I

    .line 239
    .line 240
    invoke-interface {v1, p1, p0}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    if-ne p0, v0, :cond_c

    .line 245
    .line 246
    :goto_5
    return-object v0

    .line 247
    :cond_c
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 248
    .line 249
    return-object p0

    .line 250
    :goto_7
    invoke-interface {v1, v8}, LZj/a;->b(Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    throw p0
.end method
