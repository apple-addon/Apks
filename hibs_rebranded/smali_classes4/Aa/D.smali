.class public final LAa/D;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/D$a;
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
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final b:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "TU;>;>;"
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
            "-TT;+",
            "Lja/G<",
            "TU;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/D;->b:Lra/o;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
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
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 2
    .line 3
    new-instance v1, LAa/D$a;

    .line 4
    .line 5
    new-instance v2, LJa/m;

    .line 6
    .line 7
    invoke-direct {v2, p1}, LJa/m;-><init>(Lja/I;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LAa/D;->b:Lra/o;

    .line 11
    .line 12
    invoke-direct {v1, v2, p1}, LAa/D$a;-><init>(Lja/I;Lra/o;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
