.class public final LAa/b0;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/b0$a;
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
            "Lja/Q<",
            "+TR;>;>;"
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
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/b0;->b:Lra/o;

    .line 5
    .line 6
    iput-boolean p3, p0, LAa/b0;->c:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 4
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
    new-instance v1, LAa/b0$a;

    .line 4
    .line 5
    iget-object v2, p0, LAa/b0;->b:Lra/o;

    .line 6
    .line 7
    iget-boolean v3, p0, LAa/b0;->c:Z

    .line 8
    .line 9
    invoke-direct {v1, p1, v2, v3}, LAa/b0$a;-><init>(Lja/I;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
