.class public final LAa/V0;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/V0$a;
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
.field public final b:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-",
            "Lja/B<",
            "Ljava/lang/Throwable;",
            ">;+",
            "Lja/G<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;Lra/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lra/o<",
            "-",
            "Lja/B<",
            "Ljava/lang/Throwable;",
            ">;+",
            "Lja/G<",
            "*>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/V0;->b:Lra/o;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, LOa/e;->j()LOa/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LOa/i;->h()LOa/i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :try_start_0
    iget-object v1, p0, LAa/V0;->b:Lra/o;

    .line 10
    .line 11
    invoke-interface {v1, v0}, Lra/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "The handler returned a null ObservableSource"

    .line 16
    .line 17
    invoke-static {v1, v2}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lja/G;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    new-instance v2, LAa/V0$a;

    .line 24
    .line 25
    iget-object v3, p0, LAa/a;->a:Lja/G;

    .line 26
    .line 27
    invoke-direct {v2, p1, v0, v3}, LAa/V0$a;-><init>(Lja/I;LOa/i;Lja/G;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, v2}, Lja/I;->onSubscribe(Loa/c;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, v2, LAa/V0$a;->e:LAa/V0$a$a;

    .line 34
    .line 35
    invoke-interface {v1, p1}, Lja/G;->subscribe(Lja/I;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, LAa/V0$a;->d()V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v0, p1}, Lsa/e;->k(Ljava/lang/Throwable;Lja/I;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method
