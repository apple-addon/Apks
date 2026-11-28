.class public final Lya/c0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/v;
.implements Loa/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lya/c0;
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
        "Lja/v<",
        "TT;>;",
        "Loa/c;"
    }
.end annotation


# instance fields
.field public final a:Lja/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/v<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:Lya/c0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lya/c0<",
            "TT;>;"
        }
    .end annotation
.end field

.field public c:Loa/c;


# direct methods
.method public constructor <init>(Lja/v;Lya/c0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;",
            "Lya/c0<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/c0$a;->a:Lja/v;

    .line 5
    .line 6
    iput-object p2, p0, Lya/c0$a;->b:Lya/c0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lya/c0$a;->b:Lya/c0;

    .line 2
    .line 3
    iget-object v0, v0, Lya/c0;->f:Lra/a;

    .line 4
    .line 5
    invoke-interface {v0}, Lra/a;->run()V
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
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public b(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lya/c0$a;->b:Lya/c0;

    .line 2
    .line 3
    iget-object v0, v0, Lya/c0;->d:Lra/g;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lra/g;->accept(Ljava/lang/Object;)V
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
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lpa/a;

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    new-array v2, v2, [Ljava/lang/Throwable;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    aput-object p1, v2, v3

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    aput-object v0, v2, p1

    .line 23
    .line 24
    invoke-direct {v1, v2}, Lpa/a;-><init>([Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    move-object p1, v1

    .line 28
    :goto_0
    sget-object v0, Lsa/d;->a:Lsa/d;

    .line 29
    .line 30
    iput-object v0, p0, Lya/c0$a;->c:Loa/c;

    .line 31
    .line 32
    iget-object v0, p0, Lya/c0$a;->a:Lja/v;

    .line 33
    .line 34
    invoke-interface {v0, p1}, Lja/v;->onError(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lya/c0$a;->a()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public dispose()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lya/c0$a;->b:Lya/c0;

    .line 2
    .line 3
    iget-object v0, v0, Lya/c0;->g:Lra/a;

    .line 4
    .line 5
    invoke-interface {v0}, Lra/a;->run()V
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
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    iget-object v0, p0, Lya/c0$a;->c:Loa/c;

    .line 17
    .line 18
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lsa/d;->a:Lsa/d;

    .line 22
    .line 23
    iput-object v0, p0, Lya/c0$a;->c:Loa/c;

    .line 24
    .line 25
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lya/c0$a;->c:Loa/c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public onComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, Lya/c0$a;->c:Loa/c;

    .line 2
    .line 3
    sget-object v1, Lsa/d;->a:Lsa/d;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    iget-object v0, p0, Lya/c0$a;->b:Lya/c0;

    .line 9
    .line 10
    iget-object v0, v0, Lya/c0;->e:Lra/a;

    .line 11
    .line 12
    invoke-interface {v0}, Lra/a;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lya/c0$a;->c:Loa/c;

    .line 16
    .line 17
    iget-object v0, p0, Lya/c0$a;->a:Lja/v;

    .line 18
    .line 19
    invoke-interface {v0}, Lja/v;->onComplete()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lya/c0$a;->a()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lya/c0$a;->b(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lya/c0$a;->c:Loa/c;

    .line 2
    .line 3
    sget-object v1, Lsa/d;->a:Lsa/d;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0, p1}, Lya/c0$a;->b(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lya/c0$a;->c:Loa/c;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lsa/d;->h(Loa/c;Loa/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    :try_start_0
    iget-object v0, p0, Lya/c0$a;->b:Lya/c0;

    .line 10
    .line 11
    iget-object v0, v0, Lya/c0;->b:Lra/g;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lra/g;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lya/c0$a;->c:Loa/c;

    .line 17
    .line 18
    iget-object p1, p0, Lya/c0$a;->a:Lja/v;

    .line 19
    .line 20
    invoke-interface {p1, p0}, Lja/v;->onSubscribe(Loa/c;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 29
    .line 30
    .line 31
    sget-object p1, Lsa/d;->a:Lsa/d;

    .line 32
    .line 33
    iput-object p1, p0, Lya/c0$a;->c:Loa/c;

    .line 34
    .line 35
    iget-object p1, p0, Lya/c0$a;->a:Lja/v;

    .line 36
    .line 37
    invoke-static {v0, p1}, Lsa/e;->j(Ljava/lang/Throwable;Lja/v;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    :goto_0
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lya/c0$a;->c:Loa/c;

    .line 2
    .line 3
    sget-object v1, Lsa/d;->a:Lsa/d;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    iget-object v0, p0, Lya/c0$a;->b:Lya/c0;

    .line 9
    .line 10
    iget-object v0, v0, Lya/c0;->c:Lra/g;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Lra/g;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lya/c0$a;->c:Loa/c;

    .line 16
    .line 17
    iget-object v0, p0, Lya/c0$a;->a:Lja/v;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lja/v;->onSuccess(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lya/c0$a;->a()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1}, Lya/c0$a;->b(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
