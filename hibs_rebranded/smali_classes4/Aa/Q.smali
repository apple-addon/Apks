.class public final LAa/Q;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/Q$a;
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

.field public final c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final d:Z


# direct methods
.method public constructor <init>(Lja/G;JLjava/lang/Object;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;JTT;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, LAa/Q;->b:J

    .line 5
    .line 6
    iput-object p4, p0, LAa/Q;->c:Ljava/lang/Object;

    .line 7
    .line 8
    iput-boolean p5, p0, LAa/Q;->d:Z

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
    new-instance v7, LAa/Q$a;

    .line 4
    .line 5
    iget-wide v3, p0, LAa/Q;->b:J

    .line 6
    .line 7
    iget-object v5, p0, LAa/Q;->c:Ljava/lang/Object;

    .line 8
    .line 9
    iget-boolean v6, p0, LAa/Q;->d:Z

    .line 10
    .line 11
    move-object v1, v7

    .line 12
    move-object v2, p1

    .line 13
    invoke-direct/range {v1 .. v6}, LAa/Q$a;-><init>(Lja/I;JLjava/lang/Object;Z)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v7}, Lja/G;->subscribe(Lja/I;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
