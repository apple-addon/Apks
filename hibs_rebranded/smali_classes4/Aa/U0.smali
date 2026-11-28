.class public final LAa/U0;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/U0$a;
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
.field public final b:Lra/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public final c:J


# direct methods
.method public constructor <init>(Lja/B;JLra/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/B<",
            "TT;>;J",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, LAa/U0;->b:Lra/r;

    .line 5
    .line 6
    iput-wide p2, p0, LAa/U0;->c:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v5, Lsa/g;

    .line 2
    .line 3
    invoke-direct {v5}, Lsa/g;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v5}, Lja/I;->onSubscribe(Loa/c;)V

    .line 7
    .line 8
    .line 9
    new-instance v7, LAa/U0$a;

    .line 10
    .line 11
    iget-wide v2, p0, LAa/U0;->c:J

    .line 12
    .line 13
    iget-object v4, p0, LAa/U0;->b:Lra/r;

    .line 14
    .line 15
    iget-object v6, p0, LAa/a;->a:Lja/G;

    .line 16
    .line 17
    move-object v0, v7

    .line 18
    move-object v1, p1

    .line 19
    invoke-direct/range {v0 .. v6}, LAa/U0$a;-><init>(Lja/I;JLra/r;Lsa/g;Lja/G;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v7}, LAa/U0$a;->a()V

    .line 23
    .line 24
    .line 25
    return-void
.end method
