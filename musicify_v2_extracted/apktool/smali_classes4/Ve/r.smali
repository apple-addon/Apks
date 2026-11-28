.class public final LVe/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LVe/k;

.field public final synthetic b:LVe/s;


# direct methods
.method public constructor <init>(LVe/s;LVe/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LVe/r;->a:LVe/k;

    .line 5
    .line 6
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LVe/r;->b:LVe/s;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LVe/r;->b:LVe/s;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, v0, LVe/s;->b:LVe/b;

    .line 4
    .line 5
    iget-object p0, p0, LVe/r;->a:LVe/k;

    .line 6
    .line 7
    invoke-interface {v1, p0}, LVe/b;->c(LVe/k;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, LVe/k;
    :try_end_0
    .catch LVe/i; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    new-instance p0, Ljava/lang/NullPointerException;

    .line 16
    .line 17
    const-string v1, "Continuation returned null"

    .line 18
    .line 19
    invoke-direct {p0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p0}, LVe/s;->onFailure(Ljava/lang/Exception;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    sget-object v1, LVe/m;->b:LVe/D;

    .line 27
    .line 28
    invoke-virtual {p0, v1, v0}, LVe/k;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v1, v0}, LVe/k;->e(Ljava/util/concurrent/Executor;LVe/f;)LVe/F;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v1, v0}, LVe/k;->a(Ljava/util/concurrent/Executor;LVe/d;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catch_0
    move-exception p0

    .line 39
    goto :goto_0

    .line 40
    :catch_1
    move-exception p0

    .line 41
    goto :goto_1

    .line 42
    :goto_0
    iget-object v0, v0, LVe/s;->c:LVe/F;

    .line 43
    .line 44
    invoke-virtual {v0, p0}, LVe/F;->t(Ljava/lang/Exception;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    instance-of v1, v1, Ljava/lang/Exception;

    .line 53
    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Ljava/lang/Exception;

    .line 61
    .line 62
    iget-object v0, v0, LVe/s;->c:LVe/F;

    .line 63
    .line 64
    invoke-virtual {v0, p0}, LVe/F;->t(Ljava/lang/Exception;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_1
    iget-object v0, v0, LVe/s;->c:LVe/F;

    .line 69
    .line 70
    invoke-virtual {v0, p0}, LVe/F;->t(Ljava/lang/Exception;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method
