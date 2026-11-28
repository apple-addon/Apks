.class public Lu9/e$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lu9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Lu9/e$a;
    .annotation build Lf/Q;
    .end annotation
.end field

.field public b:Lu9/e$a;
    .annotation build Lf/Q;
    .end annotation
.end field

.field public final c:Ljava/lang/Runnable;
    .annotation build Lf/O;
    .end annotation
.end field

.field public final d:Lu9/e$c;
    .annotation build Lf/O;
    .end annotation
.end field

.field public e:Ljava/util/concurrent/locks/Lock;
    .annotation build Lf/O;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/concurrent/locks/Lock;Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Ljava/util/concurrent/locks/Lock;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lu9/e$a;->c:Ljava/lang/Runnable;

    .line 5
    .line 6
    iput-object p1, p0, Lu9/e$a;->e:Ljava/util/concurrent/locks/Lock;

    .line 7
    .line 8
    new-instance p1, Lu9/e$c;

    .line 9
    .line 10
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 11
    .line 12
    invoke-direct {v0, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance p2, Ljava/lang/ref/WeakReference;

    .line 16
    .line 17
    invoke-direct {p2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p1, v0, p2}, Lu9/e$c;-><init>(Ljava/lang/ref/WeakReference;Ljava/lang/ref/WeakReference;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lu9/e$a;->d:Lu9/e$c;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public a(Lu9/e$a;)V
    .locals 1
    .param p1    # Lu9/e$a;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lu9/e$a;->e:Ljava/util/concurrent/locks/Lock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lu9/e$a;->a:Lu9/e$a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iput-object p1, v0, Lu9/e$a;->b:Lu9/e$a;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    :goto_0
    iput-object v0, p1, Lu9/e$a;->a:Lu9/e$a;

    .line 16
    .line 17
    iput-object p1, p0, Lu9/e$a;->a:Lu9/e$a;

    .line 18
    .line 19
    iput-object p0, p1, Lu9/e$a;->b:Lu9/e$a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    iget-object p1, p0, Lu9/e$a;->e:Ljava/util/concurrent/locks/Lock;

    .line 22
    .line 23
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :goto_1
    iget-object v0, p0, Lu9/e$a;->e:Ljava/util/concurrent/locks/Lock;

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 30
    .line 31
    .line 32
    throw p1
.end method

.method public b()Lu9/e$c;
    .locals 2

    .line 1
    iget-object v0, p0, Lu9/e$a;->e:Ljava/util/concurrent/locks/Lock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lu9/e$a;->b:Lu9/e$a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lu9/e$a;->a:Lu9/e$a;

    .line 11
    .line 12
    iput-object v1, v0, Lu9/e$a;->a:Lu9/e$a;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    iget-object v1, p0, Lu9/e$a;->a:Lu9/e$a;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iput-object v0, v1, Lu9/e$a;->b:Lu9/e$a;

    .line 22
    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, Lu9/e$a;->b:Lu9/e$a;

    .line 25
    .line 26
    iput-object v0, p0, Lu9/e$a;->a:Lu9/e$a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    iget-object v0, p0, Lu9/e$a;->e:Ljava/util/concurrent/locks/Lock;

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lu9/e$a;->d:Lu9/e$c;

    .line 34
    .line 35
    return-object v0

    .line 36
    :goto_1
    iget-object v1, p0, Lu9/e$a;->e:Ljava/util/concurrent/locks/Lock;

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 39
    .line 40
    .line 41
    throw v0
.end method

.method public c(Ljava/lang/Runnable;)Lu9/e$c;
    .locals 2
    .annotation build Lf/Q;
    .end annotation

    .line 1
    iget-object v0, p0, Lu9/e$a;->e:Ljava/util/concurrent/locks/Lock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lu9/e$a;->a:Lu9/e$a;

    .line 7
    .line 8
    :goto_0
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v1, v0, Lu9/e$a;->c:Ljava/lang/Runnable;

    .line 11
    .line 12
    if-ne v1, p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lu9/e$a;->b()Lu9/e$c;

    .line 15
    .line 16
    .line 17
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    iget-object v0, p0, Lu9/e$a;->e:Ljava/util/concurrent/locks/Lock;

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 21
    .line 22
    .line 23
    return-object p1

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :try_start_1
    iget-object v0, v0, Lu9/e$a;->a:Lu9/e$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object p1, p0, Lu9/e$a;->e:Ljava/util/concurrent/locks/Lock;

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    return-object p1

    .line 36
    :goto_1
    iget-object v0, p0, Lu9/e$a;->e:Ljava/util/concurrent/locks/Lock;

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 39
    .line 40
    .line 41
    throw p1
.end method
