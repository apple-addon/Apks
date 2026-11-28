.class public final Lp1/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/k0;


# instance fields
.field public final a:Landroid/view/Choreographer;

.field public final b:Lp1/T;


# direct methods
.method public constructor <init>(Landroid/view/Choreographer;Lp1/T;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp1/U;->a:Landroid/view/Choreographer;

    .line 5
    .line 6
    iput-object p2, p0, Lp1/U;->b:Lp1/T;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final fold(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Loi/p<",
            "-TR;-",
            "Lei/e$a;",
            "+TR;>;)TR;"
        }
    .end annotation

    .line 1
    invoke-interface {p2, p1, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final get(Lei/e$b;)Lei/e$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lei/e$a;",
            ">(",
            "Lei/e$b<",
            "TE;>;)TE;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lei/e$a$a;->a(Lei/e$a;Lei/e$b;)Lei/e$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final minusKey(Lei/e$b;)Lei/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lei/e$b<",
            "*>;)",
            "Lei/e;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lei/e$a$a;->b(Lei/e$a;Lei/e$b;)Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final o(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/l<",
            "-",
            "Ljava/lang/Long;",
            "+TR;>;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lp1/U;->b:Lp1/T;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-interface {p2}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lei/d$a;->a:Lei/d$a;

    .line 10
    .line 11
    invoke-interface {v0, v1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    instance-of v1, v0, Lp1/T;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    check-cast v0, Lp1/T;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :cond_1
    :goto_0
    new-instance v1, LNj/l;

    .line 24
    .line 25
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const/4 v2, 0x1

    .line 30
    invoke-direct {v1, v2, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, LNj/l;->s()V

    .line 34
    .line 35
    .line 36
    new-instance p2, Lp1/U$c;

    .line 37
    .line 38
    invoke-direct {p2, v1, p0, p1}, Lp1/U$c;-><init>(LNj/l;Lp1/U;Loi/l;)V

    .line 39
    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    iget-object p1, v0, Lp1/T;->b:Landroid/view/Choreographer;

    .line 44
    .line 45
    iget-object v3, p0, Lp1/U;->a:Landroid/view/Choreographer;

    .line 46
    .line 47
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    iget-object p0, v0, Lp1/T;->d:Ljava/lang/Object;

    .line 54
    .line 55
    monitor-enter p0

    .line 56
    :try_start_0
    iget-object p1, v0, Lp1/T;->f:Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    iget-boolean p1, v0, Lp1/T;->j:Z

    .line 62
    .line 63
    if-nez p1, :cond_2

    .line 64
    .line 65
    iput-boolean v2, v0, Lp1/T;->j:Z

    .line 66
    .line 67
    iget-object p1, v0, Lp1/T;->b:Landroid/view/Choreographer;

    .line 68
    .line 69
    iget-object v2, v0, Lp1/T;->k:Lp1/T$c;

    .line 70
    .line 71
    invoke-virtual {p1, v2}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :catchall_0
    move-exception p1

    .line 76
    goto :goto_2

    .line 77
    :cond_2
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    monitor-exit p0

    .line 80
    new-instance p0, Lp1/U$a;

    .line 81
    .line 82
    invoke-direct {p0, v0, p2}, Lp1/U$a;-><init>(Lp1/T;Lp1/U$c;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, p0}, LNj/l;->u(Loi/l;)V

    .line 86
    .line 87
    .line 88
    goto :goto_3

    .line 89
    :goto_2
    monitor-exit p0

    .line 90
    throw p1

    .line 91
    :cond_3
    iget-object p1, p0, Lp1/U;->a:Landroid/view/Choreographer;

    .line 92
    .line 93
    invoke-virtual {p1, p2}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 94
    .line 95
    .line 96
    new-instance p1, Lp1/U$b;

    .line 97
    .line 98
    invoke-direct {p1, p0, p2}, Lp1/U$b;-><init>(Lp1/U;Lp1/U$c;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1, p1}, LNj/l;->u(Loi/l;)V

    .line 102
    .line 103
    .line 104
    :goto_3
    invoke-virtual {v1}, LNj/l;->r()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 109
    .line 110
    return-object p0
.end method

.method public final plus(Lei/e;)Lei/e;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
