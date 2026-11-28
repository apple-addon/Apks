.class public abstract Lׅ/ql0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Lׅ/pg0;

.field public B:Z

.field public X:Z

.field public final x:Lׅ/pi1;

.field public final y:Lcom/maxmpz/widget/list/PowerList;

.field public А:Z

.field public final В:Lcom/maxmpz/widget/list/PowerList;

.field public Х:Z

.field public х:F


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/list/PowerList;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ql0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 5
    .line 6
    new-instance v0, Lׅ/pi1;

    .line 7
    .line 8
    const/16 v1, 0x18

    .line 9
    .line 10
    invoke-direct {v0, v1, p0}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/ql0;->x:Lׅ/pi1;

    .line 14
    .line 15
    iput-object p1, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public abstract A()F
.end method

.method public B(F)F
    .locals 0

    .line 1
    return p1
.end method

.method public abstract H(FZ)Z
.end method

.method public K()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/ql0;->А:Z

    .line 3
    .line 4
    return-void
.end method

.method public final P(ZZ)Z
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lׅ/ql0;->х(Z)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Lׅ/ql0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 10
    .line 11
    iget-object v2, p0, Lׅ/ql0;->x:Lׅ/pi1;

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    iput-boolean v1, p0, Lׅ/ql0;->Х:Z

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lׅ/ql0;->р(Z)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    const/16 v0, 0xf

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    iput v2, p0, Lׅ/ql0;->х:F

    .line 29
    .line 30
    iput-boolean v1, p0, Lׅ/ql0;->B:Z

    .line 31
    .line 32
    iput-boolean v3, p0, Lׅ/ql0;->X:Z

    .line 33
    .line 34
    iget-object p1, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/list/PowerList;->S(I)V

    .line 37
    .line 38
    .line 39
    return v3

    .line 40
    :cond_1
    if-nez p2, :cond_3

    .line 41
    .line 42
    iget p1, p0, Lׅ/ql0;->х:F

    .line 43
    .line 44
    cmpg-float p2, p1, v2

    .line 45
    .line 46
    if-nez p2, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-virtual {p0, p1}, Lׅ/ql0;->В(F)F

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    iput p1, p0, Lׅ/ql0;->х:F

    .line 54
    .line 55
    :cond_3
    :goto_0
    iput-boolean v1, p0, Lׅ/ql0;->X:Z

    .line 56
    .line 57
    iget-boolean p1, p0, Lׅ/ql0;->B:Z

    .line 58
    .line 59
    if-nez p1, :cond_4

    .line 60
    .line 61
    iput-boolean v3, p0, Lׅ/ql0;->B:Z

    .line 62
    .line 63
    iget-object p1, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/list/PowerList;->S(I)V

    .line 66
    .line 67
    .line 68
    :cond_4
    return v3
.end method

.method public final X()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 4
    .line 5
    iget v1, v0, Lׅ/ej0;->х:F

    .line 6
    .line 7
    const/high16 v2, 0x3f800000    # 1.0f

    .line 8
    .line 9
    cmpg-float v3, v1, v2

    .line 10
    .line 11
    if-nez v3, :cond_0

    .line 12
    .line 13
    iget v3, v0, Lׅ/ej0;->Х:F

    .line 14
    .line 15
    cmpl-float v2, v3, v2

    .line 16
    .line 17
    if-gtz v2, :cond_1

    .line 18
    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    cmpg-float v1, v1, v2

    .line 21
    .line 22
    if-nez v1, :cond_2

    .line 23
    .line 24
    iget v0, v0, Lׅ/ej0;->Х:F

    .line 25
    .line 26
    cmpg-float v0, v0, v2

    .line 27
    .line 28
    if-gez v0, :cond_2

    .line 29
    .line 30
    :cond_1
    invoke-virtual {p0}, Lׅ/ql0;->Х()V

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void
.end method

.method public p(FF)V
    .locals 0

    .line 1
    iget p2, p0, Lׅ/ql0;->х:F

    .line 2
    .line 3
    sub-float/2addr p2, p1

    .line 4
    iput p2, p0, Lׅ/ql0;->х:F

    .line 5
    .line 6
    invoke-virtual {p0, p2}, Lׅ/ql0;->B(F)F

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 p2, 0x1

    .line 11
    invoke-virtual {p0, p1, p2}, Lׅ/ql0;->H(FZ)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 18
    .line 19
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 20
    .line 21
    invoke-virtual {p1, p2, p2}, Lׅ/ej0;->р(ZZ)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public x()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ql0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ql0;->x:Lׅ/pi1;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lׅ/ql0;->Х:Z

    .line 10
    .line 11
    iget-boolean v0, p0, Lׅ/ql0;->X:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/16 v0, 0xf

    .line 17
    .line 18
    iget-object v1, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Lcom/maxmpz/widget/list/PowerList;->f0(I)V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    iput-object v0, v1, Lcom/maxmpz/widget/list/PowerList;->о:Lׅ/ql0;

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    invoke-virtual {v1, v0}, Lcom/maxmpz/widget/list/PowerList;->f0(I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/maxmpz/widget/list/PowerList;->f()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public y()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/ql0;->B:Z

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput v1, p0, Lׅ/ql0;->х:F

    .line 6
    .line 7
    iput-boolean v0, p0, Lׅ/ql0;->X:Z

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/ql0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 10
    .line 11
    iget-object v2, p0, Lׅ/ql0;->x:Lׅ/pi1;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    iput-boolean v0, p0, Lׅ/ql0;->Х:Z

    .line 17
    .line 18
    const/16 v0, 0xf

    .line 19
    .line 20
    iget-object v1, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Lcom/maxmpz/widget/list/PowerList;->f0(I)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-object v0, v1, Lcom/maxmpz/widget/list/PowerList;->о:Lׅ/ql0;

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    invoke-virtual {v1, v0}, Lcom/maxmpz/widget/list/PowerList;->f0(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Lcom/maxmpz/widget/list/PowerList;->f()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final А()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/ql0;->X:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 8
    .line 9
    iget-object v1, v0, Lׅ/l32;->у:Lׅ/x22;

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget-boolean v2, v0, Lׅ/l32;->х:Z

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, v0, Lׅ/l32;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 19
    .line 20
    invoke-interface {v1, v0}, Lׅ/x22;->х(Lcom/maxmpz/widget/list/PowerList;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    iget-object v0, p0, Lׅ/ql0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 24
    .line 25
    iget-object v1, p0, Lׅ/ql0;->x:Lׅ/pi1;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    iput-boolean v0, p0, Lׅ/ql0;->Х:Z

    .line 32
    .line 33
    iget-boolean v0, p0, Lׅ/ql0;->B:Z

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0}, Lׅ/ql0;->x()V

    .line 38
    .line 39
    .line 40
    :cond_2
    iget-boolean v0, p0, Lׅ/ql0;->X:Z

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0}, Lׅ/ql0;->y()V

    .line 45
    .line 46
    .line 47
    :cond_3
    return-void
.end method

.method public В(F)F
    .locals 0

    .line 1
    return p1
.end method

.method public abstract К(FFZ)V
.end method

.method public abstract Н(F)Z
.end method

.method public abstract О(F)V
.end method

.method public Р(Z)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lׅ/ql0;->P(ZZ)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public final Х()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/ql0;->Х:Z

    .line 3
    .line 4
    iget-object v0, p0, Lׅ/ql0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 5
    .line 6
    iget-object v1, p0, Lׅ/ql0;->x:Lׅ/pi1;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/ql0;->A()F

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    cmpg-float v4, v2, v3

    .line 17
    .line 18
    if-nez v4, :cond_0

    .line 19
    .line 20
    iput v3, p0, Lׅ/ql0;->х:F

    .line 21
    .line 22
    invoke-virtual {p0}, Lׅ/ql0;->x()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object v3, p0, Lׅ/ql0;->A:Lׅ/pg0;

    .line 27
    .line 28
    if-nez v3, :cond_1

    .line 29
    .line 30
    new-instance v3, Lׅ/pg0;

    .line 31
    .line 32
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v3, p0, Lׅ/ql0;->A:Lׅ/pg0;

    .line 36
    .line 37
    :cond_1
    const v4, 0x3eb33333    # 0.35f

    .line 38
    .line 39
    .line 40
    const/high16 v5, 0x40000000    # 2.0f

    .line 41
    .line 42
    const/4 v6, 0x1

    .line 43
    invoke-virtual {v3, v2, v4, v5, v6}, Lׅ/pg0;->B(FFFZ)V

    .line 44
    .line 45
    .line 46
    iput-boolean v6, p0, Lׅ/ql0;->Х:Z

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public abstract р(Z)Z
.end method

.method public abstract у(FF)V
.end method

.method public abstract х(Z)Z
.end method
