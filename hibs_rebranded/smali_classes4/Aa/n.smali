.class public final LAa/n;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/n$b;,
        LAa/n$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U::",
        "Ljava/util/Collection<",
        "-TT;>;Open:",
        "Ljava/lang/Object;",
        "Close:",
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
            "TU;>;"
        }
    .end annotation
.end field

.field public final c:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "+TOpen;>;"
        }
    .end annotation
.end field

.field public final d:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TOpen;+",
            "Lja/G<",
            "+TClose;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;Lja/G;Lra/o;Ljava/util/concurrent/Callable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lja/G<",
            "+TOpen;>;",
            "Lra/o<",
            "-TOpen;+",
            "Lja/G<",
            "+TClose;>;>;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/n;->c:Lja/G;

    .line 5
    .line 6
    iput-object p3, p0, LAa/n;->d:Lra/o;

    .line 7
    .line 8
    iput-object p4, p0, LAa/n;->b:Ljava/util/concurrent/Callable;

    .line 9
    .line 10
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
    new-instance v0, LAa/n$a;

    .line 2
    .line 3
    iget-object v1, p0, LAa/n;->c:Lja/G;

    .line 4
    .line 5
    iget-object v2, p0, LAa/n;->d:Lra/o;

    .line 6
    .line 7
    iget-object v3, p0, LAa/n;->b:Ljava/util/concurrent/Callable;

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2, v3}, LAa/n$a;-><init>(Lja/I;Lja/G;Lra/o;Ljava/util/concurrent/Callable;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1, v0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, LAa/a;->a:Lja/G;

    .line 16
    .line 17
    invoke-interface {p1, v0}, Lja/G;->subscribe(Lja/I;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
