.class public final LAa/D1$a;
.super Ljava/util/concurrent/atomic/AtomicBoolean;
.source "SourceFile"

# interfaces
.implements Lja/I;
.implements Loa/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/D1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/D1$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "Lja/I<",
        "TT;>;",
        "Loa/c;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0xe16dfcddd56a9f0L


# instance fields
.field public final a:Lja/I;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/I<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:Lja/J;

.field public c:Loa/c;


# direct methods
.method public constructor <init>(Lja/I;Lja/J;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;",
            "Lja/J;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/D1$a;->a:Lja/I;

    .line 5
    .line 6
    iput-object p2, p0, LAa/D1$a;->b:Lja/J;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public dispose()V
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
    iget-object v0, p0, LAa/D1$a;->b:Lja/J;

    .line 10
    .line 11
    new-instance v1, LAa/D1$a$a;

    .line 12
    .line 13
    invoke-direct {v1, p0}, LAa/D1$a$a;-><init>(LAa/D1$a;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lja/J;->e(Ljava/lang/Runnable;)Loa/c;

    .line 17
    .line 18
    .line 19
    :cond_0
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
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LAa/D1$a;->a:Lja/I;

    .line 8
    .line 9
    invoke-interface {v0}, Lja/I;->onComplete()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, LAa/D1$a;->a:Lja/I;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lja/I;->onError(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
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
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LAa/D1$a;->a:Lja/I;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lja/I;->onNext(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/D1$a;->c:Loa/c;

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
    iput-object p1, p0, LAa/D1$a;->c:Loa/c;

    .line 10
    .line 11
    iget-object p1, p0, LAa/D1$a;->a:Lja/I;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
