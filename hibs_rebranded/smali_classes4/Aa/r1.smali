.class public final LAa/r1;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/r1$a;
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

.field public final c:J

.field public final d:Ljava/util/concurrent/TimeUnit;

.field public final e:Lja/J;

.field public final f:I

.field public final g:Z


# direct methods
.method public constructor <init>(Lja/G;JJLjava/util/concurrent/TimeUnit;Lja/J;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "IZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, LAa/r1;->b:J

    .line 5
    .line 6
    iput-wide p4, p0, LAa/r1;->c:J

    .line 7
    .line 8
    iput-object p6, p0, LAa/r1;->d:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p7, p0, LAa/r1;->e:Lja/J;

    .line 11
    .line 12
    iput p8, p0, LAa/r1;->f:I

    .line 13
    .line 14
    iput-boolean p9, p0, LAa/r1;->g:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 12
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
    new-instance v11, LAa/r1$a;

    .line 4
    .line 5
    iget-wide v3, p0, LAa/r1;->b:J

    .line 6
    .line 7
    iget-wide v5, p0, LAa/r1;->c:J

    .line 8
    .line 9
    iget-object v7, p0, LAa/r1;->d:Ljava/util/concurrent/TimeUnit;

    .line 10
    .line 11
    iget-object v8, p0, LAa/r1;->e:Lja/J;

    .line 12
    .line 13
    iget v9, p0, LAa/r1;->f:I

    .line 14
    .line 15
    iget-boolean v10, p0, LAa/r1;->g:Z

    .line 16
    .line 17
    move-object v1, v11

    .line 18
    move-object v2, p1

    .line 19
    invoke-direct/range {v1 .. v10}, LAa/r1$a;-><init>(Lja/I;JJLjava/util/concurrent/TimeUnit;Lja/J;IZ)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v11}, Lja/G;->subscribe(Lja/I;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
