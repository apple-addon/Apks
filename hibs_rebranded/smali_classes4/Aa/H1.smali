.class public final LAa/H1;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/H1$a;,
        LAa/H1$b;,
        LAa/H1$d;,
        LAa/H1$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "B:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "LAa/a<",
        "TT;",
        "Lja/B<",
        "TT;>;>;"
    }
.end annotation


# instance fields
.field public final b:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "TB;>;"
        }
    .end annotation
.end field

.field public final c:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TB;+",
            "Lja/G<",
            "TV;>;>;"
        }
    .end annotation
.end field

.field public final d:I


# direct methods
.method public constructor <init>(Lja/G;Lja/G;Lra/o;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lja/G<",
            "TB;>;",
            "Lra/o<",
            "-TB;+",
            "Lja/G<",
            "TV;>;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAa/H1;->b:Lja/G;

    .line 5
    .line 6
    iput-object p3, p0, LAa/H1;->c:Lra/o;

    .line 7
    .line 8
    iput p4, p0, LAa/H1;->d:I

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
            "-",
            "Lja/B<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 2
    .line 3
    new-instance v1, LAa/H1$c;

    .line 4
    .line 5
    new-instance v2, LJa/m;

    .line 6
    .line 7
    invoke-direct {v2, p1}, LJa/m;-><init>(Lja/I;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LAa/H1;->b:Lja/G;

    .line 11
    .line 12
    iget-object v3, p0, LAa/H1;->c:Lra/o;

    .line 13
    .line 14
    iget v4, p0, LAa/H1;->d:I

    .line 15
    .line 16
    invoke-direct {v1, v2, p1, v3, v4}, LAa/H1$c;-><init>(Lja/I;Lja/G;Lra/o;I)V

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
