.class public final LAa/l1;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/l1$b;,
        LAa/l1$a;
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
.field public final b:Lja/J;


# direct methods
.method public constructor <init>(Lja/G;Lja/J;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lja/J;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/l1;->b:Lja/J;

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
    new-instance v0, LAa/l1$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LAa/l1$a;-><init>(Lja/I;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LAa/l1;->b:Lja/J;

    .line 10
    .line 11
    new-instance v1, LAa/l1$b;

    .line 12
    .line 13
    invoke-direct {v1, p0, v0}, LAa/l1$b;-><init>(LAa/l1;LAa/l1$a;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v1}, Lja/J;->e(Ljava/lang/Runnable;)Loa/c;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p1}, LAa/l1$a;->a(Loa/c;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
