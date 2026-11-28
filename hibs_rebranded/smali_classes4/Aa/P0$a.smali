.class public final LAa/P0$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/P0;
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
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lja/I<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x628271a96862fff0L


# instance fields
.field public final a:Lja/I;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/I<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:Lsa/g;

.field public final c:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "+TT;>;"
        }
    .end annotation
.end field

.field public d:J


# direct methods
.method public constructor <init>(Lja/I;JLsa/g;Lja/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;J",
            "Lsa/g;",
            "Lja/G<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/P0$a;->a:Lja/I;

    .line 5
    .line 6
    iput-object p4, p0, LAa/P0$a;->b:Lsa/g;

    .line 7
    .line 8
    iput-object p5, p0, LAa/P0$a;->c:Lja/G;

    .line 9
    .line 10
    iput-wide p2, p0, LAa/P0$a;->d:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    :cond_0
    iget-object v1, p0, LAa/P0$a;->b:Lsa/g;

    .line 9
    .line 10
    invoke-virtual {v1}, Lsa/g;->isDisposed()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    iget-object v1, p0, LAa/P0$a;->c:Lja/G;

    .line 18
    .line 19
    invoke-interface {v1, p0}, Lja/G;->subscribe(Lja/I;)V

    .line 20
    .line 21
    .line 22
    neg-int v0, v0

    .line 23
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    :cond_2
    return-void
.end method

.method public onComplete()V
    .locals 5

    .line 1
    iget-wide v0, p0, LAa/P0$a;->d:J

    .line 2
    .line 3
    const-wide v2, 0x7fffffffffffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v4, v0, v2

    .line 9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    .line 12
    const-wide/16 v2, 0x1

    .line 13
    .line 14
    sub-long v2, v0, v2

    .line 15
    .line 16
    iput-wide v2, p0, LAa/P0$a;->d:J

    .line 17
    .line 18
    :cond_0
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    cmp-long v4, v0, v2

    .line 21
    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, LAa/P0$a;->a()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v0, p0, LAa/P0$a;->a:Lja/I;

    .line 29
    .line 30
    invoke-interface {v0}, Lja/I;->onComplete()V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/P0$a;->a:Lja/I;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lja/I;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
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
    iget-object v0, p0, LAa/P0$a;->a:Lja/I;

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
    iget-object v0, p0, LAa/P0$a;->b:Lsa/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lsa/g;->a(Loa/c;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
