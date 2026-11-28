.class public final LAa/s1$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "SourceFile"

# interfaces
.implements Lja/I;
.implements Loa/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/s1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/s1$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lja/I<",
        "TT;>;",
        "Loa/c;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x13afb1a8379f6a45L


# instance fields
.field public final a:Lja/I;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/I<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Loa/c;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LAa/s1$a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAa/s1$a<",
            "TT;TU;>.a;"
        }
    .end annotation
.end field

.field public final d:LHa/c;


# direct methods
.method public constructor <init>(Lja/I;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/s1$a;->a:Lja/I;

    .line 5
    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LAa/s1$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    new-instance p1, LAa/s1$a$a;

    .line 14
    .line 15
    invoke-direct {p1, p0}, LAa/s1$a$a;-><init>(LAa/s1$a;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LAa/s1$a;->c:LAa/s1$a$a;

    .line 19
    .line 20
    new-instance p1, LHa/c;

    .line 21
    .line 22
    invoke-direct {p1}, LHa/c;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, LAa/s1$a;->d:LHa/c;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, LAa/s1$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0}, Lsa/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LAa/s1$a;->a:Lja/I;

    .line 7
    .line 8
    iget-object v1, p0, LAa/s1$a;->d:LHa/c;

    .line 9
    .line 10
    invoke-static {v0, p0, v1}, LHa/l;->a(Lja/I;Ljava/util/concurrent/atomic/AtomicInteger;LHa/c;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public b(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, LAa/s1$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0}, Lsa/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LAa/s1$a;->a:Lja/I;

    .line 7
    .line 8
    iget-object v1, p0, LAa/s1$a;->d:LHa/c;

    .line 9
    .line 10
    invoke-static {v0, p1, p0, v1}, LHa/l;->c(Lja/I;Ljava/lang/Throwable;Ljava/util/concurrent/atomic/AtomicInteger;LHa/c;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/s1$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0}, Lsa/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LAa/s1$a;->c:LAa/s1$a$a;

    .line 7
    .line 8
    invoke-static {v0}, Lsa/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    iget-object v0, p0, LAa/s1$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Loa/c;

    .line 8
    .line 9
    invoke-static {v0}, Lsa/d;->b(Loa/c;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public onComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, LAa/s1$a;->c:LAa/s1$a$a;

    .line 2
    .line 3
    invoke-static {v0}, Lsa/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LAa/s1$a;->a:Lja/I;

    .line 7
    .line 8
    iget-object v1, p0, LAa/s1$a;->d:LHa/c;

    .line 9
    .line 10
    invoke-static {v0, p0, v1}, LHa/l;->a(Lja/I;Ljava/util/concurrent/atomic/AtomicInteger;LHa/c;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, LAa/s1$a;->c:LAa/s1$a$a;

    .line 2
    .line 3
    invoke-static {v0}, Lsa/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LAa/s1$a;->a:Lja/I;

    .line 7
    .line 8
    iget-object v1, p0, LAa/s1$a;->d:LHa/c;

    .line 9
    .line 10
    invoke-static {v0, p1, p0, v1}, LHa/l;->c(Lja/I;Ljava/lang/Throwable;Ljava/util/concurrent/atomic/AtomicInteger;LHa/c;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/s1$a;->a:Lja/I;

    .line 2
    .line 3
    iget-object v1, p0, LAa/s1$a;->d:LHa/c;

    .line 4
    .line 5
    invoke-static {v0, p1, p0, v1}, LHa/l;->e(Lja/I;Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicInteger;LHa/c;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/s1$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lsa/d;->f(Ljava/util/concurrent/atomic/AtomicReference;Loa/c;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
