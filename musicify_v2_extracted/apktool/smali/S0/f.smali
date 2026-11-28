.class public final LS0/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO1/c;


# instance fields
.field public a:LS0/b;

.field public b:Llh/f;

.field public c:Lo1/H;

.field public d:LS0/d$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LS0/p;->a:LS0/p;

    .line 5
    .line 6
    iput-object v0, p0, LS0/f;->a:LS0/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(Loi/l;)Llh/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LX0/e;",
            "Lkotlin/Unit;",
            ">;)",
            "Llh/f;"
        }
    .end annotation

    .line 1
    new-instance v0, LS0/f$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LS0/f$a;-><init>(Loi/l;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LS0/f;->d(Loi/l;)Llh/f;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final d(Loi/l;)Llh/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LX0/c;",
            "Lkotlin/Unit;",
            ">;)",
            "Llh/f;"
        }
    .end annotation

    .line 1
    new-instance v0, Llh/f;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Llh/f;->a:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object v0, p0, LS0/f;->b:Llh/f;

    .line 9
    .line 10
    return-object v0
.end method

.method public final getDensity()F
    .locals 0

    .line 1
    iget-object p0, p0, LS0/f;->a:LS0/b;

    .line 2
    .line 3
    invoke-interface {p0}, LS0/b;->getDensity()LO1/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, LO1/c;->getDensity()F

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final y1()F
    .locals 0

    .line 1
    iget-object p0, p0, LS0/f;->a:LS0/b;

    .line 2
    .line 3
    invoke-interface {p0}, LS0/b;->getDensity()LO1/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, LO1/c;->y1()F

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
