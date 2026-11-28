.class public final LAa/G1;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/G1$a;,
        LAa/G1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "B:",
        "Ljava/lang/Object;",
        ">",
        "LAa/a<",
        "TT;",
        "Lja/B<",
        "TT;>;>;"
    }
.end annotation


# instance fields
.field public final b:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "TB;>;"
        }
    .end annotation
.end field

.field public final c:I


# direct methods
.method public constructor <init>(Lja/G;Lja/G;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lja/G<",
            "TB;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/G1;->b:Lja/G;

    .line 5
    .line 6
    iput p3, p0, LAa/G1;->c:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-",
            "Lja/B<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LAa/G1$b;

    .line 2
    .line 3
    iget v1, p0, LAa/G1;->c:I

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LAa/G1$b;-><init>(Lja/I;I)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LAa/G1;->b:Lja/G;

    .line 12
    .line 13
    iget-object v1, v0, LAa/G1$b;->c:LAa/G1$a;

    .line 14
    .line 15
    invoke-interface {p1, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LAa/a;->a:Lja/G;

    .line 19
    .line 20
    invoke-interface {p1, v0}, Lja/G;->subscribe(Lja/I;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
