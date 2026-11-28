.class public final LCa/z$b;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "SourceFile"

# interfaces
.implements Lja/N;
.implements Loa/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LCa/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "Loa/c;",
        ">;",
        "Lja/N<",
        "TT;>;",
        "Loa/c;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x5119332c5c483496L


# instance fields
.field public final a:Lja/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/v<",
            "-TR;>;"
        }
    .end annotation
.end field

.field public final b:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/v;Lra/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TR;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCa/z$b;->a:Lja/v;

    .line 5
    .line 6
    iput-object p2, p0, LCa/z$b;->b:Lra/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 0

    .line 1
    invoke-static {p0}, Lsa/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Loa/c;

    .line 6
    .line 7
    invoke-static {v0}, Lsa/d;->b(Loa/c;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LCa/z$b;->a:Lja/v;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lja/v;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lsa/d;->f(Ljava/util/concurrent/atomic/AtomicReference;Loa/c;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LCa/z$b;->a:Lja/v;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lja/v;->onSubscribe(Loa/c;)V

    .line 10
    .line 11
    .line 12
    :cond_0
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
    :try_start_0
    iget-object v0, p0, LCa/z$b;->b:Lra/o;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lra/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "The mapper returned a null MaybeSource"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lja/y;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    invoke-virtual {p0}, LCa/z$b;->isDisposed()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    new-instance v0, LCa/z$a;

    .line 22
    .line 23
    iget-object v1, p0, LCa/z$b;->a:Lja/v;

    .line 24
    .line 25
    invoke-direct {v0, p0, v1}, LCa/z$a;-><init>(Ljava/util/concurrent/atomic/AtomicReference;Lja/v;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, v0}, Lja/y;->a(Lja/v;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p1}, LCa/z$b;->onError(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
