.class public final LKh/e$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/k;
.implements LAh/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKh/e;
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
        "Lzh/k<",
        "TT;>;",
        "LAh/b;"
    }
.end annotation


# instance fields
.field public final a:Lzh/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/k<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:LFh/a$e;

.field public final c:LDh/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/e<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LFh/a$d;

.field public final e:LFh/a$d;

.field public f:LAh/b;

.field public g:Z


# direct methods
.method public constructor <init>(Lzh/k;LFh/a$e;LDh/e;LFh/a$d;LFh/a$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/e$a;->a:Lzh/k;

    .line 5
    .line 6
    iput-object p2, p0, LKh/e$a;->b:LFh/a$e;

    .line 7
    .line 8
    iput-object p3, p0, LKh/e$a;->c:LDh/e;

    .line 9
    .line 10
    iput-object p4, p0, LKh/e$a;->d:LFh/a$d;

    .line 11
    .line 12
    iput-object p5, p0, LKh/e$a;->e:LFh/a$d;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LKh/e$a;->f:LAh/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, LEh/b;->p(LAh/b;LAh/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LKh/e$a;->f:LAh/b;

    .line 10
    .line 11
    iget-object p1, p0, LKh/e$a;->a:Lzh/k;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lzh/k;->a(LAh/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LKh/e$a;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    iget-object v0, p0, LKh/e$a;->d:LFh/a$d;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, LKh/e$a;->g:Z

    .line 13
    .line 14
    iget-object v0, p0, LKh/e$a;->a:Lzh/k;

    .line 15
    .line 16
    invoke-interface {v0}, Lzh/k;->b()V

    .line 17
    .line 18
    .line 19
    :try_start_1
    iget-object p0, p0, LKh/e$a;->e:LFh/a$d;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p0

    .line 26
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-void

    .line 33
    :catchall_1
    move-exception v0

    .line 34
    invoke-static {v0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, LKh/e$a;->onError(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LKh/e$a;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    iget-object v0, p0, LKh/e$a;->b:LFh/a$e;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LKh/e$a;->a:Lzh/k;

    .line 12
    .line 13
    invoke-interface {p0, p1}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    invoke-static {p1}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LKh/e$a;->f:LAh/b;

    .line 22
    .line 23
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, LKh/e$a;->onError(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final dispose()V
    .locals 0

    .line 1
    iget-object p0, p0, LKh/e$a;->f:LAh/b;

    .line 2
    .line 3
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-object p0, p0, LKh/e$a;->f:LAh/b;

    .line 2
    .line 3
    invoke-interface {p0}, LAh/b;->e()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, LKh/e$a;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, LKh/e$a;->g:Z

    .line 11
    .line 12
    :try_start_0
    iget-object v0, p0, LKh/e$a;->c:LDh/e;

    .line 13
    .line 14
    invoke-interface {v0, p1}, LDh/e;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    invoke-static {v0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, LBh/a;

    .line 23
    .line 24
    filled-new-array {p1, v0}, [Ljava/lang/Throwable;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {v1, p1}, LBh/a;-><init>([Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    move-object p1, v1

    .line 32
    :goto_0
    iget-object v0, p0, LKh/e$a;->a:Lzh/k;

    .line 33
    .line 34
    invoke-interface {v0, p1}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    :try_start_1
    iget-object p0, p0, LKh/e$a;->e:LFh/a$d;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :catchall_1
    move-exception p0

    .line 44
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    :goto_1
    return-void
.end method
