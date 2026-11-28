.class public final LAa/s1;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/s1$a;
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
            "+TU;>;"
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
            "+TU;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/s1;->b:Lja/G;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LAa/s1$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LAa/s1$a;-><init>(Lja/I;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LAa/s1;->b:Lja/G;

    .line 10
    .line 11
    iget-object v1, v0, LAa/s1$a;->c:LAa/s1$a$a;

    .line 12
    .line 13
    invoke-interface {p1, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LAa/a;->a:Lja/G;

    .line 17
    .line 18
    invoke-interface {p1, v0}, Lja/G;->subscribe(Lja/I;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
