.class public final LAa/K1;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/K1$a;,
        LAa/K1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "LAa/a<",
        "TT;TR;>;"
    }
.end annotation


# instance fields
.field public final b:Lra/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/c<",
            "-TT;-TU;+TR;>;"
        }
    .end annotation
.end field

.field public final c:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "+TU;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;Lra/c;Lja/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;",
            "Lja/G<",
            "+TU;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/K1;->b:Lra/c;

    .line 5
    .line 6
    iput-object p3, p0, LAa/K1;->c:Lja/G;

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
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LJa/m;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LJa/m;-><init>(Lja/I;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, LAa/K1$b;

    .line 7
    .line 8
    iget-object v1, p0, LAa/K1;->b:Lra/c;

    .line 9
    .line 10
    invoke-direct {p1, v0, v1}, LAa/K1$b;-><init>(Lja/I;Lra/c;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, LJa/m;->onSubscribe(Loa/c;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LAa/K1;->c:Lja/G;

    .line 17
    .line 18
    new-instance v1, LAa/K1$a;

    .line 19
    .line 20
    invoke-direct {v1, p0, p1}, LAa/K1$a;-><init>(LAa/K1;LAa/K1$b;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 27
    .line 28
    invoke-interface {v0, p1}, Lja/G;->subscribe(Lja/I;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
