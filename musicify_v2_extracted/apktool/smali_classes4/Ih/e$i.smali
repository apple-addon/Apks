.class public final LIh/e$i;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "MusicApp"

# interfaces
.implements Lzh/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIh/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "i"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lzh/d<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x43c4fdd95fbcd5c6L


# instance fields
.field public final a:LIh/e$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIh/e$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:LRh/c;

.field public final c:LTh/i;

.field public volatile d:Z


# direct methods
.method public constructor <init>(LIh/e$b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIh/e$b<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LIh/e$i;->a:LIh/e$b;

    .line 5
    .line 6
    new-instance p1, LRh/c;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LIh/e$i;->b:LRh/c;

    .line 12
    .line 13
    new-instance p1, LTh/i;

    .line 14
    .line 15
    const/16 v0, 0x10

    .line 16
    .line 17
    invoke-direct {p1, v0}, LTh/i;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LIh/e$i;->c:LTh/i;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 8

    .line 1
    iget-object v0, p0, LIh/e$i;->a:LIh/e$b;

    .line 2
    .line 3
    iget-object v1, p0, LIh/e$i;->c:LTh/i;

    .line 4
    .line 5
    iget-object v2, p0, LIh/e$i;->b:LRh/c;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    move v4, v3

    .line 9
    :cond_0
    :goto_0
    iget-object v5, v0, LIh/e$b;->b:LEh/e;

    .line 10
    .line 11
    invoke-virtual {v5}, LEh/e;->e()Z

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    if-eqz v5, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, LTh/i;->clear()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    if-eqz v5, :cond_3

    .line 26
    .line 27
    invoke-virtual {v1}, LTh/i;->clear()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, LRh/c;->a()Ljava/lang/Throwable;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-nez p0, :cond_2

    .line 35
    .line 36
    invoke-interface {v0}, Lzh/b;->b()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    sget-object v1, LRh/f;->a:LRh/f$a;

    .line 41
    .line 42
    if-eq p0, v1, :cond_6

    .line 43
    .line 44
    invoke-virtual {v0, p0}, LIh/e$b;->e(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_3
    iget-boolean v5, p0, LIh/e$i;->d:Z

    .line 49
    .line 50
    invoke-virtual {v1}, LTh/i;->poll()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    if-nez v6, :cond_4

    .line 55
    .line 56
    move v7, v3

    .line 57
    goto :goto_1

    .line 58
    :cond_4
    const/4 v7, 0x0

    .line 59
    :goto_1
    if-eqz v5, :cond_5

    .line 60
    .line 61
    if-eqz v7, :cond_5

    .line 62
    .line 63
    invoke-virtual {v0}, LIh/e$b;->b()V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_5
    if-eqz v7, :cond_7

    .line 68
    .line 69
    neg-int v4, v4

    .line 70
    invoke-virtual {p0, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-nez v4, :cond_0

    .line 75
    .line 76
    :cond_6
    return-void

    .line 77
    :cond_7
    invoke-interface {v0, v6}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, LIh/e$i;->a:LIh/e$b;

    .line 2
    .line 3
    iget-object v0, v0, LIh/e$b;->b:LEh/e;

    .line 4
    .line 5
    invoke-virtual {v0}, LEh/e;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-boolean v0, p0, LIh/e$i;->d:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, LIh/e$i;->d:Z

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, LIh/e$i;->a()V

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LIh/e$i;->a:LIh/e$b;

    .line 2
    .line 3
    iget-object v0, v0, LIh/e$b;->b:LEh/e;

    .line 4
    .line 5
    invoke-virtual {v0}, LEh/e;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_3

    .line 10
    .line 11
    iget-boolean v0, p0, LIh/e$i;->d:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, LIh/e$i;->a:LIh/e$b;

    .line 31
    .line 32
    invoke-interface {v0, p1}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object v0, p0, LIh/e$i;->c:LTh/i;

    .line 43
    .line 44
    monitor-enter v0

    .line 45
    :try_start_0
    invoke-virtual {v0, p1}, LTh/i;->offer(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    invoke-virtual {p0}, LIh/e$i;->a()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :catchall_0
    move-exception p0

    .line 61
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    throw p0

    .line 63
    :cond_3
    :goto_0
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LIh/e$i;->a:LIh/e$b;

    .line 2
    .line 3
    invoke-virtual {p0}, LIh/e$b;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
