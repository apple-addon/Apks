.class public final LAa/n1;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/n1$a;,
        LAa/n1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "LAa/a<",
        "TT;TR;>;"
    }
.end annotation


# instance fields
.field public final b:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field public final c:I

.field public final d:Z


# direct methods
.method public constructor <init>(Lja/G;Lra/o;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;IZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/n1;->b:Lra/o;

    .line 5
    .line 6
    iput p3, p0, LAa/n1;->c:I

    .line 7
    .line 8
    iput-boolean p4, p0, LAa/n1;->d:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 2
    .line 3
    iget-object v1, p0, LAa/n1;->b:Lra/o;

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, LAa/Y0;->b(Lja/G;Lja/I;Lra/o;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 13
    .line 14
    new-instance v1, LAa/n1$b;

    .line 15
    .line 16
    iget-object v2, p0, LAa/n1;->b:Lra/o;

    .line 17
    .line 18
    iget v3, p0, LAa/n1;->c:I

    .line 19
    .line 20
    iget-boolean v4, p0, LAa/n1;->d:Z

    .line 21
    .line 22
    invoke-direct {v1, p1, v2, v3, v4}, LAa/n1$b;-><init>(Lja/I;Lra/o;IZ)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
