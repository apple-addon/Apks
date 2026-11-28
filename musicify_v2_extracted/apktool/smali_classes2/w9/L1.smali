.class public final Lw9/L1;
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
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$reportAConcern$2"
    f = "MediaApiImpl.kt"
    l = {
        0x55d,
        0x55e,
        0x55a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljk/C;

.field public b:Ly9/i;

.field public c:Ljava/lang/Long;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:I

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Lw9/Q;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;Lw9/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw9/L1;->g:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p3, p0, Lw9/L1;->h:Lw9/Q;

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
    new-instance v0, Lw9/L1;

    .line 2
    .line 3
    iget-object v1, p0, Lw9/L1;->g:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lw9/L1;->h:Lw9/Q;

    .line 6
    .line 7
    invoke-direct {v0, v1, p1, p0}, Lw9/L1;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;Lw9/Q;)V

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
    invoke-virtual {p0, p1}, Lw9/L1;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/L1;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/L1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lw9/L1;->f:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    iget-object v5, p0, Lw9/L1;->h:Lw9/Q;

    .line 9
    .line 10
    const/4 v6, 0x0

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v4, :cond_2

    .line 14
    .line 15
    if-eq v1, v3, :cond_1

    .line 16
    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    .line 19
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_4

    .line 23
    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    iget-object v1, p0, Lw9/L1;->e:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v3, p0, Lw9/L1;->d:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v4, p0, Lw9/L1;->c:Ljava/lang/Long;

    .line 37
    .line 38
    iget-object v5, p0, Lw9/L1;->b:Ly9/i;

    .line 39
    .line 40
    iget-object v7, p0, Lw9/L1;->a:Ljk/C;

    .line 41
    .line 42
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    move-object v10, v1

    .line 46
    move-object v9, v3

    .line 47
    move-object v12, v7

    .line 48
    move-object v7, v5

    .line 49
    :goto_0
    move-object v8, v4

    .line 50
    goto/16 :goto_2

    .line 51
    .line 52
    :cond_2
    iget-object v1, p0, Lw9/L1;->d:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v4, p0, Lw9/L1;->c:Ljava/lang/Long;

    .line 55
    .line 56
    iget-object v7, p0, Lw9/L1;->b:Ly9/i;

    .line 57
    .line 58
    iget-object v8, p0, Lw9/L1;->a:Ljk/C;

    .line 59
    .line 60
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    sget-object p1, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 68
    .line 69
    const-string p1, "application/json"

    .line 70
    .line 71
    invoke-static {p1}, Ljk/w$a;->a(Ljava/lang/String;)Ljk/w;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iget-object v1, p0, Lw9/L1;->g:Ljava/lang/String;

    .line 76
    .line 77
    invoke-static {v1, p1}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object v1, v5, Lw9/Q;->e:Lx9/P0;

    .line 82
    .line 83
    if-eqz v1, :cond_7

    .line 84
    .line 85
    invoke-static {}, Lw9/Q;->v0()J

    .line 86
    .line 87
    .line 88
    move-result-wide v7

    .line 89
    new-instance v9, Ljava/lang/Long;

    .line 90
    .line 91
    invoke-direct {v9, v7, v8}, Ljava/lang/Long;-><init>(J)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v5}, Lw9/Q;->E0()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    iput-object p1, p0, Lw9/L1;->a:Ljk/C;

    .line 99
    .line 100
    iput-object v1, p0, Lw9/L1;->b:Ly9/i;

    .line 101
    .line 102
    iput-object v9, p0, Lw9/L1;->c:Ljava/lang/Long;

    .line 103
    .line 104
    iput-object v7, p0, Lw9/L1;->d:Ljava/lang/String;

    .line 105
    .line 106
    iput v4, p0, Lw9/L1;->f:I

    .line 107
    .line 108
    invoke-virtual {v5, p0}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    if-ne v4, v0, :cond_4

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_4
    move-object v8, v7

    .line 116
    move-object v7, v1

    .line 117
    move-object v1, v8

    .line 118
    move-object v8, p1

    .line 119
    move-object p1, v4

    .line 120
    move-object v4, v9

    .line 121
    :goto_1
    check-cast p1, Ljava/lang/String;

    .line 122
    .line 123
    iput-object v8, p0, Lw9/L1;->a:Ljk/C;

    .line 124
    .line 125
    iput-object v7, p0, Lw9/L1;->b:Ly9/i;

    .line 126
    .line 127
    iput-object v4, p0, Lw9/L1;->c:Ljava/lang/Long;

    .line 128
    .line 129
    iput-object v1, p0, Lw9/L1;->d:Ljava/lang/String;

    .line 130
    .line 131
    iput-object p1, p0, Lw9/L1;->e:Ljava/lang/String;

    .line 132
    .line 133
    iput v3, p0, Lw9/L1;->f:I

    .line 134
    .line 135
    invoke-virtual {v5, p0}, Lw9/Q;->f0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    if-ne v3, v0, :cond_5

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_5
    move-object v10, p1

    .line 143
    move-object v9, v1

    .line 144
    move-object p1, v3

    .line 145
    move-object v12, v8

    .line 146
    goto :goto_0

    .line 147
    :goto_2
    move-object v11, p1

    .line 148
    check-cast v11, Ljava/lang/String;

    .line 149
    .line 150
    iput-object v6, p0, Lw9/L1;->a:Ljk/C;

    .line 151
    .line 152
    iput-object v6, p0, Lw9/L1;->b:Ly9/i;

    .line 153
    .line 154
    iput-object v6, p0, Lw9/L1;->c:Ljava/lang/Long;

    .line 155
    .line 156
    iput-object v6, p0, Lw9/L1;->d:Ljava/lang/String;

    .line 157
    .line 158
    iput-object v6, p0, Lw9/L1;->e:Ljava/lang/String;

    .line 159
    .line 160
    iput v2, p0, Lw9/L1;->f:I

    .line 161
    .line 162
    move-object v13, p0

    .line 163
    invoke-interface/range {v7 .. v13}, Ly9/i;->s(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    if-ne p1, v0, :cond_6

    .line 168
    .line 169
    :goto_3
    return-object v0

    .line 170
    :cond_6
    :goto_4
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 171
    .line 172
    return-object p1

    .line 173
    :cond_7
    return-object v6
.end method
