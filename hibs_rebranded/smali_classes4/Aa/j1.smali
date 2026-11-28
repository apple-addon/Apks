.class public final LAa/j1;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/j1$a;,
        LAa/j1$b;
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
.field public final b:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "TU;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;Lja/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lja/G<",
            "TU;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/j1;->b:Lja/G;

    .line 5
    .line 6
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
    new-instance v0, LJa/m;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LJa/m;-><init>(Lja/I;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lsa/a;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    invoke-direct {p1, v1}, Lsa/a;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, LJa/m;->onSubscribe(Loa/c;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, LAa/j1$b;

    .line 16
    .line 17
    invoke-direct {v1, v0, p1}, LAa/j1$b;-><init>(Lja/I;Lsa/a;)V

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, LAa/j1;->b:Lja/G;

    .line 21
    .line 22
    new-instance v3, LAa/j1$a;

    .line 23
    .line 24
    invoke-direct {v3, p0, p1, v1, v0}, LAa/j1$a;-><init>(LAa/j1;Lsa/a;LAa/j1$b;LJa/m;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v2, v3}, Lja/G;->subscribe(Lja/I;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, LAa/a;->a:Lja/G;

    .line 31
    .line 32
    invoke-interface {p1, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
