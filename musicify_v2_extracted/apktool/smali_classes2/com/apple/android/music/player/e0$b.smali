.class public final Lcom/apple/android/music/player/e0$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/e0;->r(LJ4/A1$a;LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/q;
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
        "LJ4/u<",
        "Ljava/lang/Void;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.MediaSessionCallbacks$onSearch$1"
    f = "MediaSessionCallbacks.kt"
    l = {
        0x11b
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LJ4/A1$a;

.field public final synthetic d:LJ4/A1$b;

.field public final synthetic e:LJ4/q2$e;


# direct methods
.method public constructor <init>(Ljava/lang/String;LJ4/A1$a;LJ4/A1$b;LJ4/q2$e;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LJ4/A1$a;",
            "LJ4/A1$b;",
            "LJ4/q2$e;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/e0$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/e0$b;->b:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/e0$b;->c:LJ4/A1$a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/e0$b;->d:LJ4/A1$b;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player/e0$b;->e:LJ4/q2$e;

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
    new-instance v0, Lcom/apple/android/music/player/e0$b;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/player/e0$b;->d:LJ4/A1$b;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/player/e0$b;->e:LJ4/q2$e;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/e0$b;->b:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/e0$b;->c:LJ4/A1$a;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/e0$b;-><init>(Ljava/lang/String;LJ4/A1$a;LJ4/A1$b;LJ4/q2$e;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/e0$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/e0$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/e0$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/player/e0$b;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Lcom/apple/android/music/player/e0$b;->c:LJ4/A1$a;

    .line 7
    .line 8
    iget-object v4, p0, Lcom/apple/android/music/player/e0$b;->b:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    if-eqz v3, :cond_2

    .line 31
    .line 32
    iget-object v1, v3, LJ4/A1$a;->a:Landroid/os/Bundle;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    move-object v1, p1

    .line 36
    :goto_0
    iput v2, p0, Lcom/apple/android/music/player/e0$b;->a:I

    .line 37
    .line 38
    sget-object v5, LEa/b;->a:LEa/b;

    .line 39
    .line 40
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    if-eqz v1, :cond_4

    .line 44
    .line 45
    invoke-static {v1}, LEa/b;->l(Landroid/os/Bundle;)V

    .line 46
    .line 47
    .line 48
    sget-object p1, LEa/b$c;->Companion:LEa/b$c$a;

    .line 49
    .line 50
    invoke-static {v1}, LEa/b;->j(Landroid/os/Bundle;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    if-nez v6, :cond_3

    .line 55
    .line 56
    const-string v6, ""

    .line 57
    .line 58
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    invoke-static {v6}, LEa/b$c$a;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    :cond_4
    invoke-static {v4, p1, v1}, LEa/b;->g(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v5, v1, p1, v2, p0}, LEa/b;->m(Ljava/lang/String;Ljava/lang/String;ZLgi/c;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-ne p1, v0, :cond_5

    .line 74
    .line 75
    return-object v0

    .line 76
    :cond_5
    :goto_1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 77
    .line 78
    const/4 v0, 0x0

    .line 79
    if-eqz p1, :cond_6

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-eqz p1, :cond_6

    .line 86
    .line 87
    array-length p1, p1

    .line 88
    goto :goto_2

    .line 89
    :cond_6
    move p1, v0

    .line 90
    :goto_2
    iget-object v1, p0, Lcom/apple/android/music/player/e0$b;->d:LJ4/A1$b;

    .line 91
    .line 92
    iget-object v5, v1, LJ4/q2;->a:LJ4/G2;

    .line 93
    .line 94
    iget-object v5, v5, LJ4/G2;->i:Ljava/lang/String;

    .line 95
    .line 96
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    xor-int/2addr v5, v2

    .line 101
    invoke-static {v5}, LF3/m;->n(Z)V

    .line 102
    .line 103
    .line 104
    if-ltz p1, :cond_7

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_7
    move v2, v0

    .line 108
    :goto_3
    invoke-static {v2}, LF3/m;->n(Z)V

    .line 109
    .line 110
    .line 111
    iget-object v0, v1, LJ4/q2;->a:LJ4/G2;

    .line 112
    .line 113
    check-cast v0, LJ4/b2;

    .line 114
    .line 115
    iget-object p0, p0, Lcom/apple/android/music/player/e0$b;->e:LJ4/q2$e;

    .line 116
    .line 117
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    iget-boolean v1, v0, LJ4/G2;->A:Z

    .line 121
    .line 122
    if-eqz v1, :cond_8

    .line 123
    .line 124
    invoke-virtual {v0, p0}, LJ4/G2;->o(LJ4/q2$e;)Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_8

    .line 129
    .line 130
    invoke-virtual {v0}, LJ4/G2;->k()LJ4/q2$e;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    if-nez p0, :cond_8

    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_8
    new-instance v1, LJ4/T1;

    .line 138
    .line 139
    invoke-direct {v1, v4, p1, v3}, LJ4/T1;-><init>(Ljava/lang/String;ILJ4/A1$a;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, p0, v1}, LJ4/G2;->f(LJ4/q2$e;LJ4/G2$e;)V

    .line 143
    .line 144
    .line 145
    :goto_4
    new-instance v5, LJ4/u;

    .line 146
    .line 147
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 148
    .line 149
    .line 150
    move-result-wide v7

    .line 151
    const/4 v9, 0x0

    .line 152
    const/4 v10, 0x0

    .line 153
    const/4 v6, 0x0

    .line 154
    const/4 v11, 0x0

    .line 155
    const/4 v12, 0x1

    .line 156
    invoke-direct/range {v5 .. v12}, LJ4/u;-><init>(IJLJ4/A1$a;LJ4/t4;Ljava/lang/Object;I)V

    .line 157
    .line 158
    .line 159
    return-object v5
.end method
