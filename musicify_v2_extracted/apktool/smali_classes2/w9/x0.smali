.class public final Lw9/x0;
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
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getNextTracks$2"
    f = "MediaApiImpl.kt"
    l = {
        0x253,
        0x250
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/util/LinkedHashMap;

.field public b:Ljk/B;

.field public c:Lx9/j1;

.field public d:Ljava/lang/Long;

.field public e:Ljava/lang/String;

.field public f:I

.field public final synthetic g:Ljava/lang/Integer;

.field public final synthetic h:Lw9/Q;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/Integer;Lw9/Q;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Integer;",
            "Lw9/Q;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw9/x0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw9/x0;->g:Ljava/lang/Integer;

    .line 2
    .line 3
    iput-object p2, p0, Lw9/x0;->h:Lw9/Q;

    .line 4
    .line 5
    iput-object p3, p0, Lw9/x0;->j:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Lw9/x0;

    .line 2
    .line 3
    iget-object v1, p0, Lw9/x0;->h:Lw9/Q;

    .line 4
    .line 5
    iget-object v2, p0, Lw9/x0;->j:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lw9/x0;->g:Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p1}, Lw9/x0;-><init>(Ljava/lang/Integer;Lw9/Q;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw9/x0;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/x0;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/x0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lw9/x0;->f:I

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
    iget-object v1, p0, Lw9/x0;->e:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p0, Lw9/x0;->d:Ljava/lang/Long;

    .line 30
    .line 31
    iget-object v5, p0, Lw9/x0;->c:Lx9/j1;

    .line 32
    .line 33
    iget-object v6, p0, Lw9/x0;->b:Ljk/B;

    .line 34
    .line 35
    iget-object v7, p0, Lw9/x0;->a:Ljava/util/LinkedHashMap;

    .line 36
    .line 37
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    move-object v10, v6

    .line 41
    move-object v11, v7

    .line 42
    move-object v7, v1

    .line 43
    move-object v6, v3

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    new-instance p1, Lkotlin/Pair;

    .line 49
    .line 50
    const-string v1, "extend[albums]"

    .line 51
    .line 52
    const-string v5, "editorialVideo"

    .line 53
    .line 54
    invoke-direct {p1, v1, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance v1, Lkotlin/Pair;

    .line 58
    .line 59
    const-string v5, "include[songs]"

    .line 60
    .line 61
    const-string v6, "albums"

    .line 62
    .line 63
    invoke-direct {v1, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    filled-new-array {p1, v1}, [Lkotlin/Pair;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-static {p1}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    iget-object p1, p0, Lw9/x0;->g:Ljava/lang/Integer;

    .line 75
    .line 76
    if-eqz p1, :cond_3

    .line 77
    .line 78
    const-string v1, "limit"

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-interface {v7, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, Ljava/lang/String;

    .line 89
    .line 90
    :cond_3
    sget-object p1, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 91
    .line 92
    const-string p1, ""

    .line 93
    .line 94
    invoke-static {p1}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-static {p1, v1}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    iget-object p1, p0, Lw9/x0;->h:Lw9/Q;

    .line 103
    .line 104
    iget-object v5, p1, Lw9/Q;->m:Lx9/j1;

    .line 105
    .line 106
    if-eqz v5, :cond_6

    .line 107
    .line 108
    invoke-static {}, Lw9/Q;->v0()J

    .line 109
    .line 110
    .line 111
    move-result-wide v8

    .line 112
    new-instance v1, Ljava/lang/Long;

    .line 113
    .line 114
    invoke-direct {v1, v8, v9}, Ljava/lang/Long;-><init>(J)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1}, Lw9/Q;->E0()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    iput-object v7, p0, Lw9/x0;->a:Ljava/util/LinkedHashMap;

    .line 122
    .line 123
    iput-object v6, p0, Lw9/x0;->b:Ljk/B;

    .line 124
    .line 125
    iput-object v5, p0, Lw9/x0;->c:Lx9/j1;

    .line 126
    .line 127
    iput-object v1, p0, Lw9/x0;->d:Ljava/lang/Long;

    .line 128
    .line 129
    iput-object v8, p0, Lw9/x0;->e:Ljava/lang/String;

    .line 130
    .line 131
    iput v3, p0, Lw9/x0;->f:I

    .line 132
    .line 133
    invoke-virtual {p1, p0}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    if-ne p1, v0, :cond_4

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_4
    move-object v10, v6

    .line 141
    move-object v11, v7

    .line 142
    move-object v7, v8

    .line 143
    move-object v6, v1

    .line 144
    :goto_0
    move-object v8, p1

    .line 145
    check-cast v8, Ljava/lang/String;

    .line 146
    .line 147
    iput-object v4, p0, Lw9/x0;->a:Ljava/util/LinkedHashMap;

    .line 148
    .line 149
    iput-object v4, p0, Lw9/x0;->b:Ljk/B;

    .line 150
    .line 151
    iput-object v4, p0, Lw9/x0;->c:Lx9/j1;

    .line 152
    .line 153
    iput-object v4, p0, Lw9/x0;->d:Ljava/lang/Long;

    .line 154
    .line 155
    iput-object v4, p0, Lw9/x0;->e:Ljava/lang/String;

    .line 156
    .line 157
    iput v2, p0, Lw9/x0;->f:I

    .line 158
    .line 159
    iget-object v9, p0, Lw9/x0;->j:Ljava/lang/String;

    .line 160
    .line 161
    move-object v12, p0

    .line 162
    invoke-interface/range {v5 .. v12}, Ly9/l;->b(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljk/C;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    if-ne p1, v0, :cond_5

    .line 167
    .line 168
    :goto_1
    return-object v0

    .line 169
    :cond_5
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 170
    .line 171
    return-object p1

    .line 172
    :cond_6
    return-object v4
.end method
