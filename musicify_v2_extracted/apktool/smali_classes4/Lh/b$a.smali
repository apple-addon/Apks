.class public final LLh/b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/f;
.implements Lzk/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LLh/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lzh/f<",
        "TT;>;",
        "Lzk/c;"
    }
.end annotation


# instance fields
.field public final a:Lzk/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzk/b<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:LLh/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LLh/b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public c:Lzk/c;

.field public d:Z


# direct methods
.method public constructor <init>(Lzk/b;LLh/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzk/b<",
            "-TT;>;",
            "LLh/b<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LLh/b$a;->a:Lzk/b;

    .line 5
    .line 6
    iput-object p2, p0, LLh/b$a;->b:LLh/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, LLh/b$a;->a:Lzk/b;

    .line 2
    .line 3
    iget-object v1, p0, LLh/b$a;->b:LLh/b;

    .line 4
    .line 5
    iget-boolean v2, p0, LLh/b$a;->d:Z

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    iput-boolean v2, p0, LLh/b$a;->d:Z

    .line 11
    .line 12
    :try_start_0
    iget-object p0, v1, LLh/b;->f:LO7/f;

    .line 13
    .line 14
    invoke-virtual {p0}, LO7/f;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    .line 16
    .line 17
    invoke-interface {v0}, Lzk/b;->b()V

    .line 18
    .line 19
    .line 20
    :try_start_1
    iget-object p0, v1, LLh/b;->g:LFh/a$d;

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p0

    .line 27
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_1
    move-exception p0

    .line 35
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {v0, p0}, Lzk/b;->onError(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :cond_0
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
    iget-object v0, p0, LLh/b$a;->b:LLh/b;

    .line 2
    .line 3
    iget-boolean v1, p0, LLh/b$a;->d:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    :try_start_0
    iget-object v1, v0, LLh/b;->c:LFh/a$e;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, LLh/b$a;->a:Lzk/b;

    .line 13
    .line 14
    invoke-interface {v1, p1}, Lzk/b;->c(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :try_start_1
    iget-object p1, v0, LLh/b;->d:LFh/a$e;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    invoke-static {p1}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, LLh/b$a;->onError(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_1
    move-exception p1

    .line 32
    invoke-static {p1}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p1}, LLh/b$a;->onError(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    :goto_0
    return-void
.end method

.method public final cancel()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, LLh/b$a;->b:LLh/b;

    .line 2
    .line 3
    iget-object v0, v0, LLh/b;->k:LFh/a$d;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    invoke-static {v0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    iget-object p0, p0, LLh/b$a;->c:Lzk/c;

    .line 17
    .line 18
    invoke-interface {p0}, Lzk/c;->cancel()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final d(Lzk/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LLh/b$a;->a:Lzk/b;

    .line 2
    .line 3
    iget-object v1, p0, LLh/b$a;->c:Lzk/c;

    .line 4
    .line 5
    invoke-static {v1, p1}, LQh/g;->n(Lzk/c;Lzk/c;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iput-object p1, p0, LLh/b$a;->c:Lzk/c;

    .line 12
    .line 13
    :try_start_0
    iget-object v1, p0, LLh/b$a;->b:LLh/b;

    .line 14
    .line 15
    iget-object v1, v1, LLh/b;->h:LFh/a$e;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    invoke-interface {v0, p0}, Lzk/b;->d(Lzk/c;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception v1

    .line 25
    invoke-static {v1}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p1}, Lzk/c;->cancel()V

    .line 29
    .line 30
    .line 31
    sget-object p1, LQh/d;->INSTANCE:LQh/d;

    .line 32
    .line 33
    invoke-interface {v0, p1}, Lzk/b;->d(Lzk/c;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v1}, LLh/b$a;->onError(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object v0, p0, LLh/b$a;->b:LLh/b;

    .line 2
    .line 3
    iget-boolean v1, p0, LLh/b$a;->d:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const/4 v1, 0x1

    .line 12
    iput-boolean v1, p0, LLh/b$a;->d:Z

    .line 13
    .line 14
    :try_start_0
    iget-object v1, v0, LLh/b;->e:LFh/a$e;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    invoke-static {v1}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    new-instance v2, LBh/a;

    .line 25
    .line 26
    filled-new-array {p1, v1}, [Ljava/lang/Throwable;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-direct {v2, p1}, LBh/a;-><init>([Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    move-object p1, v2

    .line 34
    :goto_0
    iget-object p0, p0, LLh/b$a;->a:Lzk/b;

    .line 35
    .line 36
    invoke-interface {p0, p1}, Lzk/b;->onError(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :try_start_1
    iget-object p0, v0, LLh/b;->g:LFh/a$d;

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :catchall_1
    move-exception p0

    .line 46
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    invoke-static {p0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    :goto_1
    return-void
.end method

.method public final s(J)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, LLh/b$a;->b:LLh/b;

    .line 2
    .line 3
    iget-object v0, v0, LLh/b;->j:LFh/a$f;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    invoke-static {v0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    iget-object p0, p0, LLh/b$a;->c:Lzk/c;

    .line 17
    .line 18
    invoke-interface {p0, p1, p2}, Lzk/c;->s(J)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
