.class public final Lcom/apple/android/music/player/f0;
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
        "LJ4/u<",
        "LUf/E<",
        "Lz3/w;",
        ">;>;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.MediaSessionCallbacks$onGetSearchResult$1"
    f = "MediaSessionCallbacks.kt"
    l = {
        0xbd
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LJ4/A1$a;

.field public final synthetic d:LJ4/A1$b;

.field public final synthetic e:I


# direct methods
.method public constructor <init>(Ljava/lang/String;LJ4/A1$a;LJ4/A1$b;ILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LJ4/A1$a;",
            "LJ4/A1$b;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/f0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/f0;->b:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/f0;->c:LJ4/A1$a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/f0;->d:LJ4/A1$b;

    .line 6
    .line 7
    iput p4, p0, Lcom/apple/android/music/player/f0;->e:I

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/player/f0;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/player/f0;->d:LJ4/A1$b;

    .line 4
    .line 5
    iget v4, p0, Lcom/apple/android/music/player/f0;->e:I

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/f0;->b:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/f0;->c:LJ4/A1$a;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/f0;-><init>(Ljava/lang/String;LJ4/A1$a;LJ4/A1$b;ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/f0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/f0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/f0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lcom/apple/android/music/player/f0;->a:I

    .line 5
    .line 6
    iget-object v3, p0, Lcom/apple/android/music/player/f0;->c:LJ4/A1$a;

    .line 7
    .line 8
    if-eqz v2, :cond_1

    .line 9
    .line 10
    if-ne v2, v0, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    if-eqz v3, :cond_2

    .line 29
    .line 30
    iget-object v2, v3, LJ4/A1$a;->a:Landroid/os/Bundle;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    move-object v2, p1

    .line 34
    :goto_0
    iput v0, p0, Lcom/apple/android/music/player/f0;->a:I

    .line 35
    .line 36
    sget-object v4, LEa/b;->a:LEa/b;

    .line 37
    .line 38
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    if-eqz v2, :cond_4

    .line 42
    .line 43
    invoke-static {v2}, LEa/b;->l(Landroid/os/Bundle;)V

    .line 44
    .line 45
    .line 46
    sget-object p1, LEa/b$c;->Companion:LEa/b$c$a;

    .line 47
    .line 48
    invoke-static {v2}, LEa/b;->j(Landroid/os/Bundle;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    if-nez v5, :cond_3

    .line 53
    .line 54
    const-string v5, ""

    .line 55
    .line 56
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    invoke-static {v5}, LEa/b$c$a;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    :cond_4
    iget-object v5, p0, Lcom/apple/android/music/player/f0;->b:Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {v5, p1, v2}, LEa/b;->g(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v4, v2, p1, v0, p0}, LEa/b;->m(Ljava/lang/String;Ljava/lang/String;ZLgi/c;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-ne p1, v1, :cond_5

    .line 74
    .line 75
    return-object v1

    .line 76
    :cond_5
    :goto_1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 77
    .line 78
    const/4 v1, 0x0

    .line 79
    if-eqz p1, :cond_6

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    if-eqz v2, :cond_6

    .line 86
    .line 87
    array-length v2, v2

    .line 88
    goto :goto_2

    .line 89
    :cond_6
    move v2, v1

    .line 90
    :goto_2
    iget-object v4, p0, Lcom/apple/android/music/player/f0;->d:LJ4/A1$b;

    .line 91
    .line 92
    iget-object v4, v4, LJ4/q2;->a:LJ4/G2;

    .line 93
    .line 94
    iget-object v4, v4, LJ4/G2;->i:Ljava/lang/String;

    .line 95
    .line 96
    iget p0, p0, Lcom/apple/android/music/player/f0;->e:I

    .line 97
    .line 98
    if-le v2, p0, :cond_7

    .line 99
    .line 100
    move v2, p0

    .line 101
    :cond_7
    if-eqz p1, :cond_9

    .line 102
    .line 103
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    if-eqz p0, :cond_9

    .line 108
    .line 109
    invoke-static {v1, v2}, Lui/j;->n(II)Lui/f;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    const-string v2, "indices"

    .line 114
    .line 115
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1}, Lui/f;->isEmpty()Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    if-eqz v2, :cond_8

    .line 123
    .line 124
    invoke-static {p0, v1, v1}, Lla/f0;->n([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    goto :goto_3

    .line 129
    :cond_8
    iget v2, p1, Lui/d;->b:I

    .line 130
    .line 131
    add-int/2addr v2, v0

    .line 132
    iget p1, p1, Lui/d;->a:I

    .line 133
    .line 134
    invoke-static {p0, p1, v2}, Lla/f0;->n([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    :goto_3
    check-cast p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 139
    .line 140
    new-instance p1, Ljava/util/ArrayList;

    .line 141
    .line 142
    array-length v2, p0

    .line 143
    invoke-direct {p1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 144
    .line 145
    .line 146
    array-length v2, p0

    .line 147
    :goto_4
    if-ge v1, v2, :cond_a

    .line 148
    .line 149
    aget-object v4, p0, v1

    .line 150
    .line 151
    sget-object v5, Lcom/apple/android/music/player/P;->a:Lcom/apple/android/music/player/P;

    .line 152
    .line 153
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    invoke-static {v4}, Lcom/apple/android/music/player/P;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lz3/w;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    add-int/2addr v1, v0

    .line 164
    goto :goto_4

    .line 165
    :cond_9
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 166
    .line 167
    :cond_a
    check-cast p1, Ljava/lang/Iterable;

    .line 168
    .line 169
    invoke-static {p1}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    invoke-static {p0, v3}, LJ4/u;->d(Ljava/util/List;LJ4/A1$a;)LJ4/u;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    return-object p0
.end method
