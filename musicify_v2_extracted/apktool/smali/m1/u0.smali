.class public final Lm1/u0;
.super Lm1/y0$a;
.source "MusicApp"


# instance fields
.field public final b:Lo1/q0;


# direct methods
.method public constructor <init>(Lo1/q0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lm1/y0$a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm1/u0;->b:Lo1/q0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final f()LO1/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/u0;->b:Lo1/q0;

    .line 2
    .line 3
    invoke-interface {p0}, Lo1/q0;->getLayoutDirection()LO1/n;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/u0;->b:Lo1/q0;

    .line 2
    .line 3
    invoke-interface {p0}, Lo1/q0;->getRoot()Lo1/E;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 8
    .line 9
    iget-object p0, p0, Lo1/J;->p:Lo1/T;

    .line 10
    .line 11
    iget p0, p0, Lm1/y0;->a:I

    .line 12
    .line 13
    return p0
.end method

.method public final getDensity()F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/u0;->b:Lo1/q0;

    .line 2
    .line 3
    invoke-interface {p0}, Lo1/q0;->getDensity()LO1/c;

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
    iget-object p0, p0, Lm1/u0;->b:Lo1/q0;

    .line 2
    .line 3
    invoke-interface {p0}, Lo1/q0;->getDensity()LO1/c;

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
