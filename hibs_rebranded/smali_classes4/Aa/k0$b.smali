.class public final LAa/k0$b;
.super LIa/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/k0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "T:",
        "Ljava/lang/Object;",
        ">",
        "LIa/b<",
        "TK;TT;>;"
    }
.end annotation


# instance fields
.field public final b:LAa/k0$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAa/k0$c<",
            "TT;TK;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;LAa/k0$c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "LAa/k0$c<",
            "TT;TK;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LIa/b;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/k0$b;->b:LAa/k0$c;

    .line 5
    .line 6
    return-void
.end method

.method public static e(Ljava/lang/Object;ILAa/k0$a;Z)LAa/k0$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "K:",
            "Ljava/lang/Object;",
            ">(TK;I",
            "LAa/k0$a<",
            "*TK;TT;>;Z)",
            "LAa/k0$b<",
            "TK;TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LAa/k0$c;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0, p3}, LAa/k0$c;-><init>(ILAa/k0$a;Ljava/lang/Object;Z)V

    .line 4
    .line 5
    .line 6
    new-instance p1, LAa/k0$b;

    .line 7
    .line 8
    invoke-direct {p1, p0, v0}, LAa/k0$b;-><init>(Ljava/lang/Object;LAa/k0$c;)V

    .line 9
    .line 10
    .line 11
    return-object p1
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/k0$b;->b:LAa/k0$c;

    .line 2
    .line 3
    invoke-virtual {v0}, LAa/k0$c;->c()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/k0$b;->b:LAa/k0$c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LAa/k0$c;->d(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/k0$b;->b:LAa/k0$c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LAa/k0$c;->e(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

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
    iget-object v0, p0, LAa/k0$b;->b:LAa/k0$c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LAa/k0$c;->subscribe(Lja/I;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
