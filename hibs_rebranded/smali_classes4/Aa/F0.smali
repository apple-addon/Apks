.class public final LAa/F0;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/F0$a;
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
.field public final b:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/G<",
            "+TT;>;>;"
        }
    .end annotation
.end field

.field public final c:Z


# direct methods
.method public constructor <init>(Lja/G;Lra/o;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/G<",
            "+TT;>;>;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/F0;->b:Lra/o;

    .line 5
    .line 6
    iput-boolean p3, p0, LAa/F0;->c:Z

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
    new-instance v0, LAa/F0$a;

    .line 2
    .line 3
    iget-object v1, p0, LAa/F0;->b:Lra/o;

    .line 4
    .line 5
    iget-boolean v2, p0, LAa/F0;->c:Z

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, LAa/F0$a;-><init>(Lja/I;Lra/o;Z)V

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, LAa/F0$a;->d:Lsa/g;

    .line 11
    .line 12
    invoke-interface {p1, v1}, Lja/I;->onSubscribe(Loa/c;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, LAa/a;->a:Lja/G;

    .line 16
    .line 17
    invoke-interface {p1, v0}, Lja/G;->subscribe(Lja/I;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
