.class public interface abstract LV0/X;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV0/X$a;
    }
.end annotation


# direct methods
.method public static B(LV0/k;LV0/X;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LV0/k;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p1, LV0/k;

    .line 9
    .line 10
    iget-object p1, p1, LV0/k;->a:Landroid/graphics/Path;

    .line 11
    .line 12
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    long-to-int v0, v0

    .line 15
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object p0, p0, LV0/k;->a:Landroid/graphics/Path;

    .line 24
    .line 25
    invoke-virtual {p0, p1, v1, v0}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;FF)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 30
    .line 31
    const-string p1, "Unable to obtain android.graphics.Path"

    .line 32
    .line 33
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0
.end method

.method public static synthetic F(LV0/X;LU0/e;)V
    .locals 1

    .line 1
    sget-object v0, LV0/X$a;->CounterClockwise:LV0/X$a;

    .line 2
    .line 3
    invoke-interface {p0, p1, v0}, LV0/X;->A(LU0/e;LV0/X$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic H(LV0/X;LU0/d;)V
    .locals 1

    .line 1
    sget-object v0, LV0/X$a;->CounterClockwise:LV0/X$a;

    .line 2
    .line 3
    invoke-interface {p0, p1, v0}, LV0/X;->E(LU0/d;LV0/X$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public abstract A(LU0/e;LV0/X$a;)V
.end method

.method public abstract C(J)V
.end method

.method public D(FFFF)V
    .locals 0

    .line 1
    invoke-interface {p0, p1, p2, p3, p4}, LV0/X;->x(FFFF)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public abstract E(LU0/d;LV0/X$a;)V
.end method

.method public abstract G(LU0/d;LV0/X$a;)V
.end method

.method public abstract I()I
.end method

.method public abstract J(FF)V
.end method

.method public abstract K(FFFFFF)V
.end method

.method public abstract L(FF)V
.end method

.method public abstract M(FF)V
.end method

.method public abstract close()V
.end method

.method public abstract reset()V
.end method

.method public t()V
    .locals 0

    .line 1
    invoke-interface {p0}, LV0/X;->reset()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public abstract u(FF)V
.end method

.method public abstract v(FFFFFF)V
.end method

.method public abstract w(FFFF)V
    .annotation runtime Lai/d;
    .end annotation
.end method

.method public abstract x(FFFF)V
    .annotation runtime Lai/d;
    .end annotation
.end method

.method public abstract y(I)V
.end method

.method public z(FFFF)V
    .locals 0

    .line 1
    invoke-interface {p0, p1, p2, p3, p4}, LV0/X;->w(FFFF)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
