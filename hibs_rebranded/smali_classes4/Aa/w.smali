.class public final LAa/w;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/w$a;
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

.field public final c:LHa/j;

.field public final d:I

.field public final e:I


# direct methods
.method public constructor <init>(Lja/G;Lra/o;LHa/j;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;",
            "LHa/j;",
            "II)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/w;->b:Lra/o;

    .line 5
    .line 6
    iput-object p3, p0, LAa/w;->c:LHa/j;

    .line 7
    .line 8
    iput p4, p0, LAa/w;->d:I

    .line 9
    .line 10
    iput p5, p0, LAa/w;->e:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 8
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
    new-instance v7, LAa/w$a;

    .line 4
    .line 5
    iget-object v3, p0, LAa/w;->b:Lra/o;

    .line 6
    .line 7
    iget v4, p0, LAa/w;->d:I

    .line 8
    .line 9
    iget v5, p0, LAa/w;->e:I

    .line 10
    .line 11
    iget-object v6, p0, LAa/w;->c:LHa/j;

    .line 12
    .line 13
    move-object v1, v7

    .line 14
    move-object v2, p1

    .line 15
    invoke-direct/range {v1 .. v6}, LAa/w$a;-><init>(Lja/I;Lra/o;IILHa/j;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v7}, Lja/G;->subscribe(Lja/I;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
