.class public final LAa/y0;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/y0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "LAa/a<",
        "TT;",
        "Lja/G<",
        "+TR;>;>;"
    }
.end annotation


# instance fields
.field public final b:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field public final c:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/G<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lja/G<",
            "+TR;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;Lra/o;Lra/o;Ljava/util/concurrent/Callable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/G<",
            "+TR;>;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lja/G<",
            "+TR;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/y0;->b:Lra/o;

    .line 5
    .line 6
    iput-object p3, p0, LAa/y0;->c:Lra/o;

    .line 7
    .line 8
    iput-object p4, p0, LAa/y0;->d:Ljava/util/concurrent/Callable;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-",
            "Lja/G<",
            "+TR;>;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 2
    .line 3
    new-instance v1, LAa/y0$a;

    .line 4
    .line 5
    iget-object v2, p0, LAa/y0;->b:Lra/o;

    .line 6
    .line 7
    iget-object v3, p0, LAa/y0;->c:Lra/o;

    .line 8
    .line 9
    iget-object v4, p0, LAa/y0;->d:Ljava/util/concurrent/Callable;

    .line 10
    .line 11
    invoke-direct {v1, p1, v2, v3, v4}, LAa/y0$a;-><init>(Lja/I;Lra/o;Lra/o;Ljava/util/concurrent/Callable;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
