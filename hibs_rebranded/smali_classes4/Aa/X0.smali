.class public final LAa/X0;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/X0$a;,
        LAa/X0$b;,
        LAa/X0$d;,
        LAa/X0$c;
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
.field public final b:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "*>;"
        }
    .end annotation
.end field

.field public final c:Z


# direct methods
.method public constructor <init>(Lja/G;Lja/G;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lja/G<",
            "*>;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/X0;->b:Lja/G;

    .line 5
    .line 6
    iput-boolean p3, p0, LAa/X0;->c:Z

    .line 7
    .line 8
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
    new-instance v0, LJa/m;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LJa/m;-><init>(Lja/I;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, LAa/X0;->c:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, LAa/a;->a:Lja/G;

    .line 11
    .line 12
    new-instance v1, LAa/X0$a;

    .line 13
    .line 14
    iget-object v2, p0, LAa/X0;->b:Lja/G;

    .line 15
    .line 16
    invoke-direct {v1, v0, v2}, LAa/X0$a;-><init>(Lja/I;Lja/G;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p1, p0, LAa/a;->a:Lja/G;

    .line 24
    .line 25
    new-instance v1, LAa/X0$b;

    .line 26
    .line 27
    iget-object v2, p0, LAa/X0;->b:Lja/G;

    .line 28
    .line 29
    invoke-direct {v1, v0, v2}, LAa/X0$b;-><init>(Lja/I;Lja/G;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p1, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method
