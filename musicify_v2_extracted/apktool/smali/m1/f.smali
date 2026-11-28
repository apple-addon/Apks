.class public final Lm1/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/c;
.implements Lm1/d0;


# instance fields
.field public final a:Lo1/C;

.field public b:Lm1/d;

.field public c:Z


# direct methods
.method public constructor <init>(Lo1/C;Lm1/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm1/f;->a:Lo1/C;

    .line 5
    .line 6
    iput-object p2, p0, Lm1/f;->b:Lm1/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final A1(F)F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/f;->a:Lo1/C;

    .line 2
    .line 3
    invoke-virtual {p0}, Lo1/d0;->getDensity()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    mul-float/2addr p0, p1

    .line 8
    return p0
.end method

.method public final B(F)J
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/f;->a:Lo1/C;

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
    iget-object p0, p0, Lm1/f;->a:Lo1/C;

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
    .locals 6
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
    const/4 v4, 0x0

    .line 2
    iget-object v0, p0, Lm1/f;->a:Lo1/C;

    .line 3
    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v5, p4

    .line 8
    invoke-virtual/range {v0 .. v5}, Lo1/L;->e2(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;Loi/l;)Lm1/b0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final H0(J)F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/f;->a:Lo1/C;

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
    iget-object p0, p0, Lm1/f;->a:Lo1/C;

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
    iget-object p0, p0, Lm1/f;->a:Lo1/C;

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
    iget-object p0, p0, Lm1/f;->a:Lo1/C;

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

.method public final e2(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;Loi/l;)Lm1/b0;
    .locals 8

    .line 1
    const/high16 v0, -0x1000000

    .line 2
    .line 3
    and-int v1, p1, v0

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    and-int/2addr v0, p2

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v1, "Size("

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, " x "

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v1, ") is out of range. Each dimension must be between 0 and 16777215."

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    new-instance v1, Lm1/e;

    .line 42
    .line 43
    move-object v7, p0

    .line 44
    move v2, p1

    .line 45
    move v3, p2

    .line 46
    move-object v4, p3

    .line 47
    move-object v5, p4

    .line 48
    move-object v6, p5

    .line 49
    invoke-direct/range {v1 .. v7}, Lm1/e;-><init>(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;Loi/l;Lm1/f;)V

    .line 50
    .line 51
    .line 52
    return-object v1
.end method

.method public final getDensity()F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/f;->a:Lo1/C;

    .line 2
    .line 3
    invoke-virtual {p0}, Lo1/d0;->getDensity()F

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
    iget-object p0, p0, Lm1/f;->a:Lo1/C;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 4
    .line 5
    iget-object p0, p0, Lo1/E;->c0:LO1/n;

    .line 6
    .line 7
    return-object p0
.end method

.method public final k0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final q1(I)F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/f;->a:Lo1/C;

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
    iget-object p0, p0, Lm1/f;->a:Lo1/C;

    .line 2
    .line 3
    invoke-virtual {p0}, Lo1/d0;->getDensity()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    div-float/2addr p1, p0

    .line 8
    return p1
.end method

.method public final x0(F)I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/f;->a:Lo1/C;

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
    iget-object p0, p0, Lm1/f;->a:Lo1/C;

    .line 2
    .line 3
    invoke-virtual {p0}, Lo1/d0;->y1()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
