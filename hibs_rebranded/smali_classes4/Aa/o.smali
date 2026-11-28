.class public final LAa/o;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/o$a;,
        LAa/o$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U::",
        "Ljava/util/Collection<",
        "-TT;>;B:",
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
            "+",
            "Lja/G<",
            "TB;>;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "TU;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lja/G<",
            "TB;>;>;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/o;->b:Ljava/util/concurrent/Callable;

    .line 5
    .line 6
    iput-object p3, p0, LAa/o;->c:Ljava/util/concurrent/Callable;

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
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 2
    .line 3
    new-instance v1, LAa/o$b;

    .line 4
    .line 5
    new-instance v2, LJa/m;

    .line 6
    .line 7
    invoke-direct {v2, p1}, LJa/m;-><init>(Lja/I;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LAa/o;->c:Ljava/util/concurrent/Callable;

    .line 11
    .line 12
    iget-object v3, p0, LAa/o;->b:Ljava/util/concurrent/Callable;

    .line 13
    .line 14
    invoke-direct {v1, v2, p1, v3}, LAa/o$b;-><init>(Lja/I;Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
