.class public final LAa/P;
.super LAa/a;
.source "SourceFile"


# annotations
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
            "-",
            "Loa/c;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lra/a;


# direct methods
.method public constructor <init>(Lja/B;Lra/g;Lra/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/B<",
            "TT;>;",
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;",
            "Lra/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/P;->b:Lra/g;

    .line 5
    .line 6
    iput-object p3, p0, LAa/P;->c:Lra/a;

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
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 2
    .line 3
    new-instance v1, Lva/n;

    .line 4
    .line 5
    iget-object v2, p0, LAa/P;->b:Lra/g;

    .line 6
    .line 7
    iget-object v3, p0, LAa/P;->c:Lra/a;

    .line 8
    .line 9
    invoke-direct {v1, p1, v2, v3}, Lva/n;-><init>(Lja/I;Lra/g;Lra/a;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
