.class public final LAa/L;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/L$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "K:",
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
            "-TT;TK;>;"
        }
    .end annotation
.end field

.field public final c:Lra/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/d<",
            "-TK;-TK;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;Lra/o;Lra/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lra/o<",
            "-TT;TK;>;",
            "Lra/d<",
            "-TK;-TK;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/L;->b:Lra/o;

    .line 5
    .line 6
    iput-object p3, p0, LAa/L;->c:Lra/d;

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
    new-instance v1, LAa/L$a;

    .line 4
    .line 5
    iget-object v2, p0, LAa/L;->b:Lra/o;

    .line 6
    .line 7
    iget-object v3, p0, LAa/L;->c:Lra/d;

    .line 8
    .line 9
    invoke-direct {v1, p1, v2, v3}, LAa/L$a;-><init>(Lja/I;Lra/o;Lra/d;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
