.class public final LAa/r;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/r$b;,
        LAa/r$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LAa/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final b:LAa/r$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAa/r$a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Lja/B;LAa/r$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/B<",
            "TT;>;",
            "LAa/r$a<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/r;->b:LAa/r$a;

    .line 5
    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LAa/r;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    return-void
.end method

.method public static e(Lja/B;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/B<",
            "TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-static {p0, v0}, LAa/r;->f(Lja/B;I)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static f(Lja/B;I)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/B<",
            "TT;>;I)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "capacityHint"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/r$a;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/r$a;-><init>(Lja/B;I)V

    .line 9
    .line 10
    .line 11
    new-instance p1, LAa/r;

    .line 12
    .line 13
    invoke-direct {p1, p0, v0}, LAa/r;-><init>(Lja/B;LAa/r$a;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, LLa/a;->T(Lja/B;)Lja/B;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method


# virtual methods
.method public d()I
    .locals 1

    .line 1
    iget-object v0, p0, LAa/r;->b:LAa/r$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LHa/n;->c()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public g()Z
    .locals 1

    .line 1
    iget-object v0, p0, LAa/r;->b:LAa/r$a;

    .line 2
    .line 3
    iget-object v0, v0, LAa/r$a;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, [LAa/r$b;

    .line 10
    .line 11
    array-length v0, v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    return v0
.end method

.method public h()Z
    .locals 1

    .line 1
    iget-object v0, p0, LAa/r;->b:LAa/r$a;

    .line 2
    .line 3
    iget-boolean v0, v0, LAa/r$a;->i:Z

    .line 4
    .line 5
    return v0
.end method

.method public subscribeActual(Lja/I;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LAa/r$b;

    .line 2
    .line 3
    iget-object v1, p0, LAa/r;->b:LAa/r$a;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LAa/r$b;-><init>(Lja/I;LAa/r$a;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LAa/r;->b:LAa/r$a;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, LAa/r$a;->d(LAa/r$b;)Z

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LAa/r;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    iget-object p1, p0, LAa/r;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    const/4 v2, 0x1

    .line 28
    invoke-virtual {p1, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    iget-object p1, p0, LAa/r;->b:LAa/r$a;

    .line 35
    .line 36
    invoke-virtual {p1}, LAa/r$a;->e()V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-virtual {v0}, LAa/r$b;->a()V

    .line 40
    .line 41
    .line 42
    return-void
.end method
