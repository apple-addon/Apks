.class public final LAa/O;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/O$a;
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
.field public final b:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final c:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lra/a;

.field public final e:Lra/a;


# direct methods
.method public constructor <init>(Lja/G;Lra/g;Lra/g;Lra/a;Lra/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lra/g<",
            "-TT;>;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lra/a;",
            "Lra/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/O;->b:Lra/g;

    .line 5
    .line 6
    iput-object p3, p0, LAa/O;->c:Lra/g;

    .line 7
    .line 8
    iput-object p4, p0, LAa/O;->d:Lra/a;

    .line 9
    .line 10
    iput-object p5, p0, LAa/O;->e:Lra/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 2
    .line 3
    new-instance v7, LAa/O$a;

    .line 4
    .line 5
    iget-object v3, p0, LAa/O;->b:Lra/g;

    .line 6
    .line 7
    iget-object v4, p0, LAa/O;->c:Lra/g;

    .line 8
    .line 9
    iget-object v5, p0, LAa/O;->d:Lra/a;

    .line 10
    .line 11
    iget-object v6, p0, LAa/O;->e:Lra/a;

    .line 12
    .line 13
    move-object v1, v7

    .line 14
    move-object v2, p1

    .line 15
    invoke-direct/range {v1 .. v6}, LAa/O$a;-><init>(Lja/I;Lra/g;Lra/g;Lra/a;Lra/a;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v7}, Lja/G;->subscribe(Lja/I;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
