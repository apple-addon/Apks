.class public final LAa/C0;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/C0$a;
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
.field public final b:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/B;Lja/Q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/B<",
            "TT;>;",
            "Lja/Q<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/C0;->b:Lja/Q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LAa/C0$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LAa/C0$a;-><init>(Lja/I;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LAa/a;->a:Lja/G;

    .line 10
    .line 11
    invoke-interface {p1, v0}, Lja/G;->subscribe(Lja/I;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, LAa/C0;->b:Lja/Q;

    .line 15
    .line 16
    iget-object v0, v0, LAa/C0$a;->c:LAa/C0$a$a;

    .line 17
    .line 18
    invoke-interface {p1, v0}, Lja/Q;->a(Lja/N;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
