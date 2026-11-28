.class public final LAa/I;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/I$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LAa/a<",
        "Lja/A<",
        "TT;>;TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lja/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "Lja/A<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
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
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 2
    .line 3
    new-instance v1, LAa/I$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, LAa/I$a;-><init>(Lja/I;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
