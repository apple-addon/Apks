.class public final LAa/E;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/E$a;,
        LAa/E$b;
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
.field public final b:J

.field public final c:Ljava/util/concurrent/TimeUnit;

.field public final d:Lja/J;


# direct methods
.method public constructor <init>(Lja/G;JLjava/util/concurrent/TimeUnit;Lja/J;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, LAa/E;->b:J

    .line 5
    .line 6
    iput-object p4, p0, LAa/E;->c:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iput-object p5, p0, LAa/E;->d:Lja/J;

    .line 9
    .line 10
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
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 2
    .line 3
    new-instance v7, LAa/E$b;

    .line 4
    .line 5
    new-instance v2, LJa/m;

    .line 6
    .line 7
    invoke-direct {v2, p1}, LJa/m;-><init>(Lja/I;)V

    .line 8
    .line 9
    .line 10
    iget-wide v3, p0, LAa/E;->b:J

    .line 11
    .line 12
    iget-object v5, p0, LAa/E;->c:Ljava/util/concurrent/TimeUnit;

    .line 13
    .line 14
    iget-object p1, p0, LAa/E;->d:Lja/J;

    .line 15
    .line 16
    invoke-virtual {p1}, Lja/J;->c()Lja/J$c;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    move-object v1, v7

    .line 21
    invoke-direct/range {v1 .. v6}, LAa/E$b;-><init>(Lja/I;JLjava/util/concurrent/TimeUnit;Lja/J$c;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v7}, Lja/G;->subscribe(Lja/I;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
