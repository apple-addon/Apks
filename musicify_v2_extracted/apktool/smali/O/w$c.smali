.class public final LO/w$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO/w;->t2(J)V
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
    c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2"
    f = "ContentInViewNode.kt"
    l = {
        0x11a
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LO/w;

.field public final synthetic d:LO/B1;

.field public final synthetic e:LO/t;

.field public final synthetic f:J


# direct methods
.method public constructor <init>(LO/w;LO/B1;LO/t;JLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO/w;",
            "LO/B1;",
            "LO/t;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO/w$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO/w$c;->c:LO/w;

    .line 2
    .line 3
    iput-object p2, p0, LO/w$c;->d:LO/B1;

    .line 4
    .line 5
    iput-object p3, p0, LO/w$c;->e:LO/t;

    .line 6
    .line 7
    iput-wide p4, p0, LO/w$c;->f:J

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, LO/w$c;

    .line 2
    .line 3
    iget-object v3, p0, LO/w$c;->e:LO/t;

    .line 4
    .line 5
    iget-wide v4, p0, LO/w$c;->f:J

    .line 6
    .line 7
    iget-object v1, p0, LO/w$c;->c:LO/w;

    .line 8
    .line 9
    iget-object v2, p0, LO/w$c;->d:LO/B1;

    .line 10
    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, LO/w$c;-><init>(LO/w;LO/B1;LO/t;JLkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, LO/w$c;->b:Ljava/lang/Object;

    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, LO/w$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO/w$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO/w$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LO/w$c;->a:I

    .line 4
    .line 5
    iget-object v4, p0, LO/w$c;->c:LO/w;

    .line 6
    .line 7
    const/4 v10, 0x1

    .line 8
    const/4 v11, 0x0

    .line 9
    const/4 v12, 0x0

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v10, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    move-object p0, v0

    .line 20
    goto :goto_2

    .line 21
    :catch_0
    move-exception v0

    .line 22
    move-object p0, v0

    .line 23
    move-object v12, p0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, LO/w$c;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, LNj/G;

    .line 39
    .line 40
    invoke-interface {p1}, LNj/G;->getCoroutineContext()Lei/e;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1}, LNj/u0;->k(Lei/e;)LNj/r0;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    :try_start_1
    iput-boolean v10, v4, LO/w;->Y:Z

    .line 49
    .line 50
    iget-object p1, v4, LO/w;->M:LO/m1;

    .line 51
    .line 52
    sget-object v1, LK/O0;->Default:LK/O0;

    .line 53
    .line 54
    new-instance v2, LO/w$c$a;

    .line 55
    .line 56
    iget-object v3, p0, LO/w$c;->d:LO/B1;

    .line 57
    .line 58
    iget-object v5, p0, LO/w$c;->e:LO/t;

    .line 59
    .line 60
    iget-wide v6, p0, LO/w$c;->f:J

    .line 61
    .line 62
    const/4 v9, 0x0

    .line 63
    invoke-direct/range {v2 .. v9}, LO/w$c$a;-><init>(LO/B1;LO/w;LO/t;JLNj/r0;Lkotlin/coroutines/Continuation;)V

    .line 64
    .line 65
    .line 66
    iput v10, p0, LO/w$c;->a:I

    .line 67
    .line 68
    invoke-virtual {p1, v1, v2, p0}, LO/m1;->f(LK/O0;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    if-ne p0, v0, :cond_2

    .line 73
    .line 74
    return-object v0

    .line 75
    :cond_2
    :goto_0
    iget-object p0, v4, LO/w;->V:LO/s;

    .line 76
    .line 77
    invoke-virtual {p0}, LO/s;->b()V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    .line 79
    .line 80
    iput-boolean v11, v4, LO/w;->Y:Z

    .line 81
    .line 82
    iget-object p0, v4, LO/w;->V:LO/s;

    .line 83
    .line 84
    invoke-virtual {p0, v12}, LO/s;->a(Ljava/util/concurrent/CancellationException;)V

    .line 85
    .line 86
    .line 87
    iput-boolean v11, v4, LO/w;->W:Z

    .line 88
    .line 89
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0

    .line 92
    :goto_1
    :try_start_2
    throw v12
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 93
    :goto_2
    iput-boolean v11, v4, LO/w;->Y:Z

    .line 94
    .line 95
    iget-object p1, v4, LO/w;->V:LO/s;

    .line 96
    .line 97
    invoke-virtual {p1, v12}, LO/s;->a(Ljava/util/concurrent/CancellationException;)V

    .line 98
    .line 99
    .line 100
    iput-boolean v11, v4, LO/w;->W:Z

    .line 101
    .line 102
    throw p0
.end method
