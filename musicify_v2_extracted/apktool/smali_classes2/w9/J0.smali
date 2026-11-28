.class public final Lw9/J0;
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
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getRecentlyPlayed$2"
    f = "MediaApiImpl.kt"
    l = {
        0x1da,
        0x1d7
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lx9/c1;

.field public b:Ljava/lang/Long;

.field public c:Ljava/lang/String;

.field public d:I

.field public final synthetic e:Lw9/Q;

.field public final synthetic f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Z


# direct methods
.method public constructor <init>(Lw9/Q;Ljava/util/Map;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw9/Q;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw9/J0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw9/J0;->e:Lw9/Q;

    .line 2
    .line 3
    iput-object p2, p0, Lw9/J0;->f:Ljava/util/Map;

    .line 4
    .line 5
    iput-boolean p3, p0, Lw9/J0;->g:Z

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
    new-instance v0, Lw9/J0;

    .line 2
    .line 3
    iget-object v1, p0, Lw9/J0;->f:Ljava/util/Map;

    .line 4
    .line 5
    iget-boolean v2, p0, Lw9/J0;->g:Z

    .line 6
    .line 7
    iget-object p0, p0, Lw9/J0;->e:Lw9/Q;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p1}, Lw9/J0;-><init>(Lw9/Q;Ljava/util/Map;ZLkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1}, Lw9/J0;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/J0;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/J0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lw9/J0;->d:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    iget-object v5, p0, Lw9/J0;->e:Lw9/Q;

    .line 9
    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v3, :cond_1

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_3

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    iget-object v1, p0, Lw9/J0;->c:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v3, p0, Lw9/J0;->b:Ljava/lang/Long;

    .line 31
    .line 32
    iget-object v6, p0, Lw9/J0;->a:Lx9/c1;

    .line 33
    .line 34
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    move-object v7, v3

    .line 38
    :goto_0
    move-object v8, v1

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object v6, v5, Lw9/Q;->f:Lx9/c1;

    .line 44
    .line 45
    if-eqz v6, :cond_5

    .line 46
    .line 47
    invoke-static {}, Lw9/Q;->v0()J

    .line 48
    .line 49
    .line 50
    move-result-wide v7

    .line 51
    new-instance p1, Ljava/lang/Long;

    .line 52
    .line 53
    invoke-direct {p1, v7, v8}, Ljava/lang/Long;-><init>(J)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v5}, Lw9/Q;->E0()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iput-object v6, p0, Lw9/J0;->a:Lx9/c1;

    .line 61
    .line 62
    iput-object p1, p0, Lw9/J0;->b:Ljava/lang/Long;

    .line 63
    .line 64
    iput-object v1, p0, Lw9/J0;->c:Ljava/lang/String;

    .line 65
    .line 66
    iput v3, p0, Lw9/J0;->d:I

    .line 67
    .line 68
    invoke-virtual {v5, p0}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    if-ne v3, v0, :cond_3

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_3
    move-object v7, p1

    .line 76
    move-object p1, v3

    .line 77
    goto :goto_0

    .line 78
    :goto_1
    move-object v9, p1

    .line 79
    check-cast v9, Ljava/lang/String;

    .line 80
    .line 81
    sget-object p1, Lw9/Q;->x:Lgk/r;

    .line 82
    .line 83
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    iget-object p1, p0, Lw9/J0;->f:Ljava/util/Map;

    .line 87
    .line 88
    invoke-static {p1}, Lw9/Q;->q0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    iput-object v4, p0, Lw9/J0;->a:Lx9/c1;

    .line 93
    .line 94
    iput-object v4, p0, Lw9/J0;->b:Ljava/lang/Long;

    .line 95
    .line 96
    iput-object v4, p0, Lw9/J0;->c:Ljava/lang/String;

    .line 97
    .line 98
    iput v2, p0, Lw9/J0;->d:I

    .line 99
    .line 100
    iget-boolean v11, p0, Lw9/J0;->g:Z

    .line 101
    .line 102
    move-object v12, p0

    .line 103
    invoke-interface/range {v6 .. v12}, Ly9/j;->a(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;ZLgi/c;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-ne p1, v0, :cond_4

    .line 108
    .line 109
    :goto_2
    return-object v0

    .line 110
    :cond_4
    :goto_3
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 111
    .line 112
    return-object p1

    .line 113
    :cond_5
    return-object v4
.end method
