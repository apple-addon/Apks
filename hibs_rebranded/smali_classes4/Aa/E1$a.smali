.class public final LAa/E1$a;
.super Ljava/util/concurrent/atomic/AtomicBoolean;
.source "SourceFile"

# interfaces
.implements Lja/I;
.implements Loa/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/E1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "D:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "Lja/I<",
        "TT;>;",
        "Loa/c;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x51f0e7a17ed319a6L


# instance fields
.field public final a:Lja/I;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/I<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TD;"
        }
    .end annotation
.end field

.field public final c:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-TD;>;"
        }
    .end annotation
.end field

.field public final d:Z

.field public e:Loa/c;


# direct methods
.method public constructor <init>(Lja/I;Ljava/lang/Object;Lra/g;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;TD;",
            "Lra/g<",
            "-TD;>;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/E1$a;->a:Lja/I;

    .line 5
    .line 6
    iput-object p2, p0, LAa/E1$a;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, LAa/E1$a;->c:Lra/g;

    .line 9
    .line 10
    iput-boolean p4, p0, LAa/E1$a;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    :try_start_0
    iget-object v0, p0, LAa/E1$a;->c:Lra/g;

    .line 10
    .line 11
    iget-object v1, p0, LAa/E1$a;->b:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-interface {v0, v1}, Lra/g;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    :goto_0
    return-void
.end method

.method public dispose()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LAa/E1$a;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LAa/E1$a;->e:Loa/c;

    .line 5
    .line 6
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public onComplete()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LAa/E1$a;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    :try_start_0
    iget-object v0, p0, LAa/E1$a;->c:Lra/g;

    .line 14
    .line 15
    iget-object v1, p0, LAa/E1$a;->b:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-interface {v0, v1}, Lra/g;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LAa/E1$a;->a:Lja/I;

    .line 26
    .line 27
    invoke-interface {v1, v0}, Lja/I;->onError(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    :goto_0
    iget-object v0, p0, LAa/E1$a;->e:Loa/c;

    .line 32
    .line 33
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LAa/E1$a;->a:Lja/I;

    .line 37
    .line 38
    invoke-interface {v0}, Lja/I;->onComplete()V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    iget-object v0, p0, LAa/E1$a;->a:Lja/I;

    .line 43
    .line 44
    invoke-interface {v0}, Lja/I;->onComplete()V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, LAa/E1$a;->e:Loa/c;

    .line 48
    .line 49
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, LAa/E1$a;->a()V

    .line 53
    .line 54
    .line 55
    :goto_1
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-boolean v2, p0, LAa/E1$a;->d:Z

    .line 4
    .line 5
    if-eqz v2, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0, v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    :try_start_0
    iget-object v2, p0, LAa/E1$a;->c:Lra/g;

    .line 14
    .line 15
    iget-object v3, p0, LAa/E1$a;->b:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-interface {v2, v3}, Lra/g;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v2

    .line 22
    invoke-static {v2}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    new-instance v3, Lpa/a;

    .line 26
    .line 27
    const/4 v4, 0x2

    .line 28
    new-array v4, v4, [Ljava/lang/Throwable;

    .line 29
    .line 30
    aput-object p1, v4, v1

    .line 31
    .line 32
    aput-object v2, v4, v0

    .line 33
    .line 34
    invoke-direct {v3, v4}, Lpa/a;-><init>([Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    move-object p1, v3

    .line 38
    :cond_0
    :goto_0
    iget-object v0, p0, LAa/E1$a;->e:Loa/c;

    .line 39
    .line 40
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, LAa/E1$a;->a:Lja/I;

    .line 44
    .line 45
    invoke-interface {v0, p1}, Lja/I;->onError(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    iget-object v0, p0, LAa/E1$a;->a:Lja/I;

    .line 50
    .line 51
    invoke-interface {v0, p1}, Lja/I;->onError(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, LAa/E1$a;->e:Loa/c;

    .line 55
    .line 56
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, LAa/E1$a;->a()V

    .line 60
    .line 61
    .line 62
    :goto_1
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/E1$a;->a:Lja/I;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lja/I;->onNext(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/E1$a;->e:Loa/c;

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
    iput-object p1, p0, LAa/E1$a;->e:Loa/c;

    .line 10
    .line 11
    iget-object p1, p0, LAa/E1$a;->a:Lja/I;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
