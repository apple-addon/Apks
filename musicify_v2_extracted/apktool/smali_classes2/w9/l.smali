.class public final Lw9/l;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$changeStation$2"
    f = "MediaApiImpl.kt"
    l = {
        0x23f,
        0x23c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljk/B;

.field public b:Lx9/P0;

.field public c:Ljava/lang/Long;

.field public d:Ljava/lang/String;

.field public e:I

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lw9/Q;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;Lw9/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw9/l;->f:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p3, p0, Lw9/l;->g:Lw9/Q;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lw9/l;

    .line 2
    .line 3
    iget-object v1, p0, Lw9/l;->f:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lw9/l;->g:Lw9/Q;

    .line 6
    .line 7
    invoke-direct {v0, v1, p1, p0}, Lw9/l;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;Lw9/Q;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw9/l;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/l;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lw9/l;->e:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    if-eq v1, v3, :cond_1

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto/16 :goto_2

    .line 18
    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    iget-object v1, p0, Lw9/l;->d:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p0, Lw9/l;->c:Ljava/lang/Long;

    .line 30
    .line 31
    iget-object v5, p0, Lw9/l;->b:Lx9/P0;

    .line 32
    .line 33
    iget-object v6, p0, Lw9/l;->a:Ljk/B;

    .line 34
    .line 35
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    move-object v7, v1

    .line 39
    move-object v10, v6

    .line 40
    move-object v6, v3

    .line 41
    goto/16 :goto_0

    .line 42
    .line 43
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    new-instance p1, Lkotlin/Pair;

    .line 47
    .line 48
    const-string v1, "id"

    .line 49
    .line 50
    iget-object v5, p0, Lw9/l;->f:Ljava/lang/String;

    .line 51
    .line 52
    invoke-direct {p1, v1, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    new-instance v1, Lkotlin/Pair;

    .line 56
    .line 57
    const-string v5, "type"

    .line 58
    .line 59
    const-string v6, "songs"

    .line 60
    .line 61
    invoke-direct {v1, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    filled-new-array {p1, v1}, [Lkotlin/Pair;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-static {p1}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    new-instance v1, Lkotlin/Pair;

    .line 73
    .line 74
    const-string v5, "currentlyPlaying"

    .line 75
    .line 76
    invoke-direct {v1, v5, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    new-instance p1, Ljava/lang/Integer;

    .line 80
    .line 81
    const/4 v5, 0x0

    .line 82
    invoke-direct {p1, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 83
    .line 84
    .line 85
    new-instance v5, Lkotlin/Pair;

    .line 86
    .line 87
    const-string v6, "weight"

    .line 88
    .line 89
    invoke-direct {v5, v6, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    filled-new-array {v1, v5}, [Lkotlin/Pair;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-static {p1}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    sget-object v1, Lw9/Q;->x:Lgk/r;

    .line 101
    .line 102
    iget-object v5, v1, Lgk/c;->b:Lik/c;

    .line 103
    .line 104
    new-instance v6, Lfk/L;

    .line 105
    .line 106
    sget-object v7, Lfk/o0;->a:Lfk/o0;

    .line 107
    .line 108
    sget-object v8, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 109
    .line 110
    const-class v9, Ljava/lang/Object;

    .line 111
    .line 112
    invoke-virtual {v8, v9}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 113
    .line 114
    .line 115
    move-result-object v8

    .line 116
    invoke-static {v5, v8}, LEg/b;->d(Lik/c;Lvi/d;)Lbk/c;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-direct {v6, v7, v5}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v6, p1}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    sget-object v1, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 128
    .line 129
    const-string v1, "application/json"

    .line 130
    .line 131
    invoke-static {v1}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-static {p1, v1}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    iget-object p1, p0, Lw9/l;->g:Lw9/Q;

    .line 140
    .line 141
    iget-object v5, p1, Lw9/Q;->e:Lx9/P0;

    .line 142
    .line 143
    if-eqz v5, :cond_5

    .line 144
    .line 145
    invoke-static {}, Lw9/Q;->v0()J

    .line 146
    .line 147
    .line 148
    move-result-wide v7

    .line 149
    new-instance v1, Ljava/lang/Long;

    .line 150
    .line 151
    invoke-direct {v1, v7, v8}, Ljava/lang/Long;-><init>(J)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1}, Lw9/Q;->E0()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    iput-object v6, p0, Lw9/l;->a:Ljk/B;

    .line 159
    .line 160
    iput-object v5, p0, Lw9/l;->b:Lx9/P0;

    .line 161
    .line 162
    iput-object v1, p0, Lw9/l;->c:Ljava/lang/Long;

    .line 163
    .line 164
    iput-object v7, p0, Lw9/l;->d:Ljava/lang/String;

    .line 165
    .line 166
    iput v3, p0, Lw9/l;->e:I

    .line 167
    .line 168
    invoke-virtual {p1, p0}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    if-ne p1, v0, :cond_3

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_3
    move-object v10, v6

    .line 176
    move-object v6, v1

    .line 177
    :goto_0
    move-object v8, p1

    .line 178
    check-cast v8, Ljava/lang/String;

    .line 179
    .line 180
    sget-object v11, Lbi/y;->a:Lbi/y;

    .line 181
    .line 182
    iput-object v4, p0, Lw9/l;->a:Ljk/B;

    .line 183
    .line 184
    iput-object v4, p0, Lw9/l;->b:Lx9/P0;

    .line 185
    .line 186
    iput-object v4, p0, Lw9/l;->c:Ljava/lang/Long;

    .line 187
    .line 188
    iput-object v4, p0, Lw9/l;->d:Ljava/lang/String;

    .line 189
    .line 190
    iput v2, p0, Lw9/l;->e:I

    .line 191
    .line 192
    iget-object v9, p0, Lw9/l;->f:Ljava/lang/String;

    .line 193
    .line 194
    move-object v12, p0

    .line 195
    invoke-interface/range {v5 .. v12}, Ly9/i;->h(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljk/C;Lbi/y;Lgi/c;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    if-ne p1, v0, :cond_4

    .line 200
    .line 201
    :goto_1
    return-object v0

    .line 202
    :cond_4
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 203
    .line 204
    return-object p1

    .line 205
    :cond_5
    return-object v4
.end method
