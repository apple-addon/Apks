.class public final Lw9/m1;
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
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSocialProfile$apiCall$1"
    f = "MediaApiImpl.kt"
    l = {
        0x362,
        0x362
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lx9/Z1;

.field public b:Ljava/lang/Long;

.field public c:Ljava/lang/String;

.field public d:I

.field public final synthetic e:Lw9/Q;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lw9/Q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw9/Q;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw9/m1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw9/m1;->e:Lw9/Q;

    .line 2
    .line 3
    iput-object p2, p0, Lw9/m1;->f:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lw9/m1;->g:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lw9/m1;->h:Ljava/lang/String;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lw9/m1;

    .line 2
    .line 3
    iget-object v3, p0, Lw9/m1;->g:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v4, p0, Lw9/m1;->h:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Lw9/m1;->e:Lw9/Q;

    .line 8
    .line 9
    iget-object v2, p0, Lw9/m1;->f:Ljava/lang/String;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Lw9/m1;-><init>(Lw9/Q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw9/m1;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/m1;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/m1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lw9/m1;->d:I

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
    goto :goto_2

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
    iget-object v1, p0, Lw9/m1;->c:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v3, p0, Lw9/m1;->b:Ljava/lang/Long;

    .line 29
    .line 30
    iget-object v5, p0, Lw9/m1;->a:Lx9/Z1;

    .line 31
    .line 32
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    move-object v7, v1

    .line 36
    move-object v6, v3

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lw9/m1;->e:Lw9/Q;

    .line 42
    .line 43
    iget-object v5, p1, Lw9/Q;->l:Lx9/Z1;

    .line 44
    .line 45
    if-eqz v5, :cond_5

    .line 46
    .line 47
    invoke-static {}, Lw9/Q;->v0()J

    .line 48
    .line 49
    .line 50
    move-result-wide v6

    .line 51
    new-instance v1, Ljava/lang/Long;

    .line 52
    .line 53
    invoke-direct {v1, v6, v7}, Ljava/lang/Long;-><init>(J)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Lw9/Q;->E0()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    iput-object v5, p0, Lw9/m1;->a:Lx9/Z1;

    .line 61
    .line 62
    iput-object v1, p0, Lw9/m1;->b:Ljava/lang/Long;

    .line 63
    .line 64
    iput-object v6, p0, Lw9/m1;->c:Ljava/lang/String;

    .line 65
    .line 66
    iput v3, p0, Lw9/m1;->d:I

    .line 67
    .line 68
    invoke-virtual {p1, p0}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-ne p1, v0, :cond_3

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    move-object v7, v6

    .line 76
    move-object v6, v1

    .line 77
    :goto_0
    move-object v8, p1

    .line 78
    check-cast v8, Ljava/lang/String;

    .line 79
    .line 80
    iput-object v4, p0, Lw9/m1;->a:Lx9/Z1;

    .line 81
    .line 82
    iput-object v4, p0, Lw9/m1;->b:Ljava/lang/Long;

    .line 83
    .line 84
    iput-object v4, p0, Lw9/m1;->c:Ljava/lang/String;

    .line 85
    .line 86
    iput v2, p0, Lw9/m1;->d:I

    .line 87
    .line 88
    iget-object v9, p0, Lw9/m1;->f:Ljava/lang/String;

    .line 89
    .line 90
    iget-object v10, p0, Lw9/m1;->g:Ljava/lang/String;

    .line 91
    .line 92
    iget-object v11, p0, Lw9/m1;->h:Ljava/lang/String;

    .line 93
    .line 94
    move-object v12, p0

    .line 95
    invoke-interface/range {v5 .. v12}, Ly9/n;->l(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    if-ne p1, v0, :cond_4

    .line 100
    .line 101
    :goto_1
    return-object v0

    .line 102
    :cond_4
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 103
    .line 104
    return-object p1

    .line 105
    :cond_5
    return-object v4
.end method
