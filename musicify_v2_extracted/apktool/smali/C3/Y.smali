.class public final synthetic LC3/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LZf/q;

.field public final synthetic b:LZf/v;

.field public final synthetic c:LZf/g;


# direct methods
.method public synthetic constructor <init>(LZf/q;LZf/v;LZf/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC3/Y;->a:LZf/q;

    .line 5
    .line 6
    iput-object p2, p0, LC3/Y;->b:LZf/v;

    .line 7
    .line 8
    iput-object p3, p0, LC3/Y;->c:LZf/g;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LC3/Y;->a:LZf/q;

    .line 2
    .line 3
    iget-object v1, p0, LC3/Y;->b:LZf/v;

    .line 4
    .line 5
    iget-object p0, p0, LC3/Y;->c:LZf/g;

    .line 6
    .line 7
    :try_start_0
    invoke-static {v0}, LZf/m;->i1(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    :try_start_1
    invoke-interface {p0, v0}, LZf/g;->apply(Ljava/lang/Object;)LZf/q;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {v1, p0}, LZf/b;->n(LZf/q;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    invoke-virtual {v1, p0}, LZf/b;->m(Ljava/lang/Throwable;)Z

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :catch_0
    move-exception p0

    .line 25
    invoke-virtual {v1, p0}, LZf/b;->m(Ljava/lang/Throwable;)Z

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :catch_1
    move-exception p0

    .line 30
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move-object p0, v0

    .line 38
    :goto_0
    invoke-virtual {v1, p0}, LZf/b;->m(Ljava/lang/Throwable;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catch_2
    const/4 p0, 0x0

    .line 43
    invoke-virtual {v1, p0}, LZf/b;->cancel(Z)Z

    .line 44
    .line 45
    .line 46
    :goto_1
    return-void
.end method
