.class public final Lwb/B;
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
    c = "com.apple.android.music.storeapi.protocolactions.ShowDialogAction$execute$2$1$1$1"
    f = "ShowDialogAction.kt"
    l = {
        0x54
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lyb/d;

.field public final synthetic c:Lxb/a;

.field public final synthetic d:LNj/l;

.field public final synthetic e:Lwb/A;

.field public final synthetic f:LNj/t0;


# direct methods
.method public constructor <init>(Lyb/d;Lxb/a;LNj/l;Lwb/A;LNj/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lwb/B;->b:Lyb/d;

    .line 2
    .line 3
    iput-object p2, p0, Lwb/B;->c:Lxb/a;

    .line 4
    .line 5
    iput-object p3, p0, Lwb/B;->d:LNj/l;

    .line 6
    .line 7
    iput-object p4, p0, Lwb/B;->e:Lwb/A;

    .line 8
    .line 9
    iput-object p5, p0, Lwb/B;->f:LNj/t0;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    new-instance v0, Lwb/B;

    .line 2
    .line 3
    iget-object v5, p0, Lwb/B;->f:LNj/t0;

    .line 4
    .line 5
    iget-object v3, p0, Lwb/B;->d:LNj/l;

    .line 6
    .line 7
    iget-object v1, p0, Lwb/B;->b:Lyb/d;

    .line 8
    .line 9
    iget-object v2, p0, Lwb/B;->c:Lxb/a;

    .line 10
    .line 11
    iget-object v4, p0, Lwb/B;->e:Lwb/A;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lwb/B;-><init>(Lyb/d;Lxb/a;LNj/l;Lwb/A;LNj/t0;Lkotlin/coroutines/Continuation;)V

    .line 15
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
    invoke-virtual {p0, p1, p2}, Lwb/B;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lwb/B;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lwb/B;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lwb/B;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lwb/B;->d:LNj/l;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget-object v4, p0, Lwb/B;->e:Lwb/A;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v3, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :catch_0
    move-exception p1

    .line 19
    goto :goto_2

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :try_start_1
    iget-object p1, p0, Lwb/B;->b:Lyb/d;

    .line 32
    .line 33
    iget-object p1, p1, Lyb/d;->a:Lyb/b;

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    iget-object p1, p1, Lyb/b;->b:Lxb/d;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 p1, 0x0

    .line 41
    :goto_0
    if-eqz p1, :cond_4

    .line 42
    .line 43
    iget-object v1, p0, Lwb/B;->c:Lxb/a;

    .line 44
    .line 45
    iput v3, p0, Lwb/B;->a:I

    .line 46
    .line 47
    invoke-interface {p1, v1, p0}, Lxb/d;->a(Lxb/a;Lgi/c;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-ne p1, v0, :cond_3

    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_3
    :goto_1
    check-cast p1, Lxb/d$a;

    .line 55
    .line 56
    if-nez p1, :cond_5

    .line 57
    .line 58
    :cond_4
    sget-object p1, Lxb/d$a;->Success:Lxb/d$a;

    .line 59
    .line 60
    :cond_5
    invoke-virtual {v2}, LNj/l;->w()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_6

    .line 65
    .line 66
    invoke-virtual {v2, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_6
    iget-object p1, v4, Lwb/A;->b:Ljava/lang/String;

    .line 71
    .line 72
    invoke-static {}, Ljava/lang/Thread;->dumpStack()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 73
    .line 74
    .line 75
    goto :goto_3

    .line 76
    :goto_2
    iget-object v0, v4, Lwb/A;->b:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2}, LNj/l;->w()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-nez v0, :cond_7

    .line 86
    .line 87
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {v2, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_7
    invoke-static {}, Ljava/lang/Thread;->dumpStack()V

    .line 96
    .line 97
    .line 98
    :goto_3
    iget-object p0, p0, Lwb/B;->f:LNj/t0;

    .line 99
    .line 100
    invoke-virtual {p0}, LNj/t0;->z0()Z

    .line 101
    .line 102
    .line 103
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p0
.end method
