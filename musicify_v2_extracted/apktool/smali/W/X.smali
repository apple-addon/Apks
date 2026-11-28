.class public final LW/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/W;
.implements Lm1/d0;


# instance fields
.field public final a:LW/H;

.field public final b:Lm1/N0;

.field public final c:LW/L;

.field public final d:LF/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/B<",
            "Ljava/util/List<",
            "Lm1/Z;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LW/H;Lm1/N0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/X;->a:LW/H;

    .line 5
    .line 6
    iput-object p2, p0, LW/X;->b:Lm1/N0;

    .line 7
    .line 8
    iget-object p1, p1, LW/H;->b:LF7/f;

    .line 9
    .line 10
    invoke-virtual {p1}, LF7/f;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, LW/L;

    .line 15
    .line 16
    iput-object p1, p0, LW/X;->c:LW/L;

    .line 17
    .line 18
    invoke-static {}, LF/l;->a()LF/B;

    .line 19
    .line 20
    .line 21
    new-instance p1, LF/B;

    .line 22
    .line 23
    invoke-direct {p1}, LF/B;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LW/X;->d:LF/B;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final A1(F)F
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->A1(F)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final B(F)J
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->B(F)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final C(J)J
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->C(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final G0(IILjava/util/Map;Loi/l;)Lm1/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/Map<",
            "Lm1/a;",
            "Ljava/lang/Integer;",
            ">;",
            "Loi/l<",
            "-",
            "Lm1/y0$a;",
            "Lkotlin/Unit;",
            ">;)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3, p4}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final H0(J)F
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->H0(J)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final K(J)F
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->K(J)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final U(F)J
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->U(F)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final U1(J)J
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->U1(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final b(I)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lm1/Z;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW/X;->d:LF/B;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LF/k;->b(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/util/List;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    return-object v1

    .line 12
    :cond_0
    iget-object v1, p0, LW/X;->c:LW/L;

    .line 13
    .line 14
    invoke-interface {v1, p1}, LW/L;->f(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-interface {v1, p1}, LW/L;->d(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v3, p0, LW/X;->a:LW/H;

    .line 23
    .line 24
    invoke-virtual {v3, v2, p1, v1}, LW/H;->a(Ljava/lang/Object;ILjava/lang/Object;)Loi/p;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 29
    .line 30
    invoke-interface {p0, v2, v1}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {v0, p1, p0}, LF/B;->i(ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-object p0
.end method

.method public final e2(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;Loi/l;)Lm1/b0;
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface/range {p0 .. p5}, Lm1/d0;->e2(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;Loi/l;)Lm1/b0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getDensity()F
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0}, LO1/c;->getDensity()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getLayoutDirection()LO1/n;
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final k0()Z
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/v;->k0()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final q1(I)F
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->q1(I)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final r1(F)F
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->r1(F)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final x0(F)I
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->x0(F)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final y1()F
    .locals 0

    .line 1
    iget-object p0, p0, LW/X;->b:Lm1/N0;

    .line 2
    .line 3
    invoke-interface {p0}, LO1/c;->y1()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
