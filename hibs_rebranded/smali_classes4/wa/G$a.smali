.class public final Lwa/G$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/f;
.implements Loa/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lwa/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Lja/f;

.field public b:Loa/c;

.field public final synthetic c:Lwa/G;


# direct methods
.method public constructor <init>(Lwa/G;Lja/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lwa/G$a;->c:Lwa/G;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lwa/G$a;->a:Lja/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lwa/G$a;->c:Lwa/G;

    .line 2
    .line 3
    iget-object v0, v0, Lwa/G;->f:Lra/a;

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

.method public dispose()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lwa/G$a;->c:Lwa/G;

    .line 2
    .line 3
    iget-object v0, v0, Lwa/G;->g:Lra/a;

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
    iget-object v0, p0, Lwa/G$a;->b:Loa/c;

    .line 17
    .line 18
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lwa/G$a;->b:Loa/c;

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
    iget-object v0, p0, Lwa/G$a;->b:Loa/c;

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
    iget-object v0, p0, Lwa/G$a;->c:Lwa/G;

    .line 9
    .line 10
    iget-object v0, v0, Lwa/G;->d:Lra/a;

    .line 11
    .line 12
    invoke-interface {v0}, Lra/a;->run()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lwa/G$a;->c:Lwa/G;

    .line 16
    .line 17
    iget-object v0, v0, Lwa/G;->e:Lra/a;

    .line 18
    .line 19
    invoke-interface {v0}, Lra/a;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lwa/G$a;->a:Lja/f;

    .line 23
    .line 24
    invoke-interface {v0}, Lja/f;->onComplete()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lwa/G$a;->a()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lwa/G$a;->a:Lja/f;

    .line 36
    .line 37
    invoke-interface {v1, v0}, Lja/f;->onError(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lwa/G$a;->b:Loa/c;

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
    :try_start_0
    iget-object v0, p0, Lwa/G$a;->c:Lwa/G;

    .line 12
    .line 13
    iget-object v0, v0, Lwa/G;->c:Lra/g;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Lra/g;->accept(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lwa/G$a;->c:Lwa/G;

    .line 19
    .line 20
    iget-object v0, v0, Lwa/G;->e:Lra/a;

    .line 21
    .line 22
    invoke-interface {v0}, Lra/a;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Lpa/a;

    .line 31
    .line 32
    const/4 v2, 0x2

    .line 33
    new-array v2, v2, [Ljava/lang/Throwable;

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    aput-object p1, v2, v3

    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    aput-object v0, v2, p1

    .line 40
    .line 41
    invoke-direct {v1, v2}, Lpa/a;-><init>([Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    move-object p1, v1

    .line 45
    :goto_0
    iget-object v0, p0, Lwa/G$a;->a:Lja/f;

    .line 46
    .line 47
    invoke-interface {v0, p1}, Lja/f;->onError(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lwa/G$a;->a()V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lwa/G$a;->c:Lwa/G;

    .line 2
    .line 3
    iget-object v0, v0, Lwa/G;->b:Lra/g;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lra/g;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lwa/G$a;->b:Loa/c;

    .line 9
    .line 10
    invoke-static {v0, p1}, Lsa/d;->h(Loa/c;Loa/c;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iput-object p1, p0, Lwa/G$a;->b:Loa/c;

    .line 17
    .line 18
    iget-object p1, p0, Lwa/G$a;->a:Lja/f;

    .line 19
    .line 20
    invoke-interface {p1, p0}, Lja/f;->onSubscribe(Loa/c;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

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
    iput-object p1, p0, Lwa/G$a;->b:Loa/c;

    .line 34
    .line 35
    iget-object p1, p0, Lwa/G$a;->a:Lja/f;

    .line 36
    .line 37
    invoke-static {v0, p1}, Lsa/e;->i(Ljava/lang/Throwable;Lja/f;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method
