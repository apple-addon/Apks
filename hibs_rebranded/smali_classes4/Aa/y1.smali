.class public final LAa/y1;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/y1$a;,
        LAa/y1$b;,
        LAa/y1$c;,
        LAa/y1$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        "V:",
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

.field public final c:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "TV;>;>;"
        }
    .end annotation
.end field

.field public final d:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/B;Lja/G;Lra/o;Lja/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/B<",
            "TT;>;",
            "Lja/G<",
            "TU;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "TV;>;>;",
            "Lja/G<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/y1;->b:Lja/G;

    .line 5
    .line 6
    iput-object p3, p0, LAa/y1;->c:Lra/o;

    .line 7
    .line 8
    iput-object p4, p0, LAa/y1;->d:Lja/G;

    .line 9
    .line 10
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
    iget-object v0, p0, LAa/y1;->d:Lja/G;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LAa/y1$c;

    .line 6
    .line 7
    iget-object v1, p0, LAa/y1;->c:Lra/o;

    .line 8
    .line 9
    invoke-direct {v0, p1, v1}, LAa/y1$c;-><init>(Lja/I;Lra/o;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1, v0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, LAa/y1;->b:Lja/G;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, LAa/y1$c;->c(Lja/G;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, LAa/a;->a:Lja/G;

    .line 21
    .line 22
    invoke-interface {p1, v0}, Lja/G;->subscribe(Lja/I;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v0, LAa/y1$b;

    .line 27
    .line 28
    iget-object v1, p0, LAa/y1;->c:Lra/o;

    .line 29
    .line 30
    iget-object v2, p0, LAa/y1;->d:Lja/G;

    .line 31
    .line 32
    invoke-direct {v0, p1, v1, v2}, LAa/y1$b;-><init>(Lja/I;Lra/o;Lja/G;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1, v0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LAa/y1;->b:Lja/G;

    .line 39
    .line 40
    invoke-virtual {v0, p1}, LAa/y1$b;->c(Lja/G;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, LAa/a;->a:Lja/G;

    .line 44
    .line 45
    invoke-interface {p1, v0}, Lja/G;->subscribe(Lja/I;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    return-void
.end method
