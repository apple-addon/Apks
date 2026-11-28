.class public final Lcom/apple/android/music/player/o0;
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.MediaSessionManager$joinMediaRemoteSession$1"
    f = "MediaSessionManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lcom/apple/android/music/player/m0;

.field public final synthetic g:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/player/m0;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/player/m0;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/o0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/o0;->a:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/o0;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/o0;->c:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player/o0;->d:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/player/o0;->e:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/player/o0;->f:Lcom/apple/android/music/player/m0;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/apple/android/music/player/o0;->g:Ljava/lang/String;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, Lcom/apple/android/music/player/o0;

    .line 2
    .line 3
    iget-object v6, p0, Lcom/apple/android/music/player/o0;->f:Lcom/apple/android/music/player/m0;

    .line 4
    .line 5
    iget-object v7, p0, Lcom/apple/android/music/player/o0;->g:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/o0;->a:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/o0;->b:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/player/o0;->c:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/apple/android/music/player/o0;->d:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v5, p0, Lcom/apple/android/music/player/o0;->e:Ljava/lang/String;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/player/o0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/player/m0;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/o0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/o0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/o0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/o0;->f:Lcom/apple/android/music/player/m0;

    .line 7
    .line 8
    iget-object v0, p1, Lcom/apple/android/music/player/m0;->i:LY9/f;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, LY9/f;->release()V

    .line 13
    .line 14
    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    iput-object v0, p1, Lcom/apple/android/music/player/m0;->i:LY9/f;

    .line 17
    .line 18
    new-instance v0, LY9/f;

    .line 19
    .line 20
    iget-object v1, p1, Lcom/apple/android/music/player/m0;->a:Landroid/os/Handler;

    .line 21
    .line 22
    invoke-direct {v0, v1}, LY9/f;-><init>(Landroid/os/Handler;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p1, Lcom/apple/android/music/player/m0;->m:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Lcom/apple/android/music/player/m0$c;

    .line 42
    .line 43
    invoke-interface {v2, v0}, Lcom/apple/android/music/player/m0$c;->g(LY9/f;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    iput-object v0, p1, Lcom/apple/android/music/player/m0;->i:LY9/f;

    .line 48
    .line 49
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Llb/a;->d()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v1}, Llb/a;->c()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v9

    .line 65
    new-instance v2, Lpa/a;

    .line 66
    .line 67
    const-string v1, ""

    .line 68
    .line 69
    iget-object v3, p0, Lcom/apple/android/music/player/o0;->d:Ljava/lang/String;

    .line 70
    .line 71
    if-nez v3, :cond_2

    .line 72
    .line 73
    move-object v5, v1

    .line 74
    goto :goto_1

    .line 75
    :cond_2
    move-object v5, v3

    .line 76
    :goto_1
    iget-object v3, p0, Lcom/apple/android/music/player/o0;->c:Ljava/lang/String;

    .line 77
    .line 78
    if-nez v3, :cond_3

    .line 79
    .line 80
    move-object v6, v1

    .line 81
    goto :goto_2

    .line 82
    :cond_3
    move-object v6, v3

    .line 83
    :goto_2
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    const-string v3, "randomUUID(...)"

    .line 88
    .line 89
    invoke-static {v7, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    if-nez v0, :cond_4

    .line 93
    .line 94
    move-object v8, v1

    .line 95
    goto :goto_3

    .line 96
    :cond_4
    move-object v8, v0

    .line 97
    :goto_3
    iget-object v0, p0, Lcom/apple/android/music/player/o0;->e:Ljava/lang/String;

    .line 98
    .line 99
    if-nez v0, :cond_5

    .line 100
    .line 101
    move-object v10, v1

    .line 102
    goto :goto_4

    .line 103
    :cond_5
    move-object v10, v0

    .line 104
    :goto_4
    iget-object v0, p0, Lcom/apple/android/music/player/o0;->g:Ljava/lang/String;

    .line 105
    .line 106
    if-nez v0, :cond_6

    .line 107
    .line 108
    move-object v11, v1

    .line 109
    goto :goto_5

    .line 110
    :cond_6
    move-object v11, v0

    .line 111
    :goto_5
    iget-object v3, p0, Lcom/apple/android/music/player/o0;->a:Ljava/lang/String;

    .line 112
    .line 113
    iget-object v4, p0, Lcom/apple/android/music/player/o0;->b:Ljava/lang/String;

    .line 114
    .line 115
    invoke-direct/range {v2 .. v11}, Lpa/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    iget-object p0, p1, Lcom/apple/android/music/player/m0;->i:LY9/f;

    .line 119
    .line 120
    if-eqz p0, :cond_7

    .line 121
    .line 122
    invoke-virtual {v2}, Lpa/a;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    const/4 p1, 0x0

    .line 126
    iput-boolean p1, p0, LY9/f;->j:Z

    .line 127
    .line 128
    iget-object p0, p0, LY9/f;->f:Lpa/e;

    .line 129
    .line 130
    if-eqz p0, :cond_7

    .line 131
    .line 132
    invoke-virtual {v2}, Lpa/a;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    iget-object p0, p0, Lpa/e;->e:Lsa/f;

    .line 136
    .line 137
    invoke-virtual {p0, v2}, Lsa/f;->b(Lpa/a;)V

    .line 138
    .line 139
    .line 140
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object p0
.end method
