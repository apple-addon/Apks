.class public final LAa/f;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LAa/a<",
        "TT;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:Lra/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/r<",
            "-TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;Lra/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lra/r<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/f;->b:Lra/r;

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
            "-",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 2
    .line 3
    new-instance v1, LAa/f$a;

    .line 4
    .line 5
    iget-object v2, p0, LAa/f;->b:Lra/r;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, LAa/f$a;-><init>(Lja/I;Lra/r;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
