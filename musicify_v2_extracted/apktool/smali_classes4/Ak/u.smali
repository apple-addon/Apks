.class public final LAk/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LAk/t;Ljava/lang/Throwable;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LAk/u;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LAk/u;->b:Ljava/lang/Object;

    iput-object p2, p0, LAk/u;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LVe/A;LVe/k;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LAk/u;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LAk/u;->b:Ljava/lang/Object;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, LAk/u;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, LAk/u;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LAk/u;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LVe/A;

    .line 9
    .line 10
    :try_start_0
    iget-object v1, v0, LVe/A;->b:LVe/j;

    .line 11
    .line 12
    iget-object p0, p0, LAk/u;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, LVe/k;

    .line 15
    .line 16
    invoke-virtual {p0}, LVe/k;->k()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {v1, p0}, LVe/j;->a(Ljava/lang/Object;)LVe/k;

    .line 21
    .line 22
    .line 23
    move-result-object p0
    :try_end_0
    .catch LVe/i; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    if-nez p0, :cond_0

    .line 25
    .line 26
    new-instance p0, Ljava/lang/NullPointerException;

    .line 27
    .line 28
    const-string v1, "Continuation returned null"

    .line 29
    .line 30
    invoke-direct {p0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p0}, LVe/A;->onFailure(Ljava/lang/Exception;)V

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_0
    sget-object v1, LVe/m;->b:LVe/D;

    .line 38
    .line 39
    invoke-virtual {p0, v1, v0}, LVe/k;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v1, v0}, LVe/k;->e(Ljava/util/concurrent/Executor;LVe/f;)LVe/F;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v1, v0}, LVe/k;->a(Ljava/util/concurrent/Executor;LVe/d;)V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :catch_0
    move-exception p0

    .line 50
    goto :goto_0

    .line 51
    :catch_1
    move-exception p0

    .line 52
    goto :goto_1

    .line 53
    :goto_0
    invoke-virtual {v0, p0}, LVe/A;->onFailure(Ljava/lang/Exception;)V

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :catch_2
    invoke-virtual {v0}, LVe/A;->onCanceled()V

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    instance-of v1, v1, Ljava/lang/Exception;

    .line 66
    .line 67
    if-eqz v1, :cond_1

    .line 68
    .line 69
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    check-cast p0, Ljava/lang/Exception;

    .line 74
    .line 75
    invoke-virtual {v0, p0}, LVe/A;->onFailure(Ljava/lang/Exception;)V

    .line 76
    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_1
    invoke-virtual {v0, p0}, LVe/A;->onFailure(Ljava/lang/Exception;)V

    .line 80
    .line 81
    .line 82
    :goto_2
    return-void

    .line 83
    :pswitch_0
    iget-object v0, p0, LAk/u;->b:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v0, LAk/t;

    .line 86
    .line 87
    invoke-static {v0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iget-object p0, p0, LAk/u;->c:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast p0, Ljava/lang/Throwable;

    .line 94
    .line 95
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-interface {v0, p0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
