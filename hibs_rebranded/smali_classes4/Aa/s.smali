.class public final LAa/s;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/s$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "LAa/a<",
        "TT;TU;>;"
    }
.end annotation


# instance fields
.field public final b:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "+TU;>;"
        }
    .end annotation
.end field

.field public final c:Lra/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/b<",
            "-TU;-TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;Ljava/util/concurrent/Callable;Lra/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Ljava/util/concurrent/Callable<",
            "+TU;>;",
            "Lra/b<",
            "-TU;-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/s;->b:Ljava/util/concurrent/Callable;

    .line 5
    .line 6
    iput-object p3, p0, LAa/s;->c:Lra/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TU;>;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LAa/s;->b:Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The initialSupplier returned a null value"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    iget-object v1, p0, LAa/a;->a:Lja/G;

    .line 14
    .line 15
    new-instance v2, LAa/s$a;

    .line 16
    .line 17
    iget-object v3, p0, LAa/s;->c:Lra/b;

    .line 18
    .line 19
    invoke-direct {v2, p1, v0, v3}, LAa/s$a;-><init>(Lja/I;Ljava/lang/Object;Lra/b;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v1, v2}, Lja/G;->subscribe(Lja/I;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    invoke-static {v0, p1}, Lsa/e;->k(Ljava/lang/Throwable;Lja/I;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
