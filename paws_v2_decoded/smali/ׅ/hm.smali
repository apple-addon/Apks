.class public Lׅ/hm;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/cm;
.implements Lׅ/b22;
.implements Landroid/view/View$OnAttachStateChangeListener;
.implements Landroid/view/View$OnTouchListener;
.implements Lׅ/vt1;
.implements Lׅ/gm1;


# instance fields
.field public final A:Lׅ/fm;

.field public final B:Lׅ/em;

.field public final K:Lׅ/dm;

.field public final X:Lׅ/gm;

.field public x:Lׅ/mm1;

.field public final y:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;Lׅ/dm;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/em;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2, p3, p4}, Lׅ/em;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/hm;->B:Lׅ/em;

    .line 10
    .line 11
    iput-object p5, p0, Lׅ/hm;->y:Landroid/view/View;

    .line 12
    .line 13
    new-instance p1, Lׅ/fm;

    .line 14
    .line 15
    invoke-direct {p1, p0, p5, p0, v0}, Lׅ/fm;-><init>(Lׅ/cm;Landroid/view/View;Lׅ/gm1;Lׅ/em;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lׅ/hm;->A:Lׅ/fm;

    .line 19
    .line 20
    new-instance p2, Lׅ/gm;

    .line 21
    .line 22
    invoke-direct {p2, p0, p5, p1}, Lׅ/gm;-><init>(Lׅ/b22;Landroid/view/View;Lׅ/fm;)V

    .line 23
    .line 24
    .line 25
    iput-object p2, p0, Lׅ/hm;->X:Lׅ/gm;

    .line 26
    .line 27
    iput-object p6, p0, Lׅ/hm;->K:Lׅ/dm;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/hm;->x:Lׅ/mm1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v1, p0, Lׅ/hm;->B:Lׅ/em;

    .line 7
    .line 8
    iget-object v2, p0, Lׅ/hm;->K:Lׅ/dm;

    .line 9
    .line 10
    if-eqz v2, :cond_2

    .line 11
    .line 12
    check-cast v2, Lׅ/ze;

    .line 13
    .line 14
    iget-boolean v2, v2, Lׅ/ze;->G:Z

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    const v2, 0x7f0d021a

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const v2, 0x7f0d021b

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    iget v2, v1, Lׅ/em;->А:I

    .line 27
    .line 28
    :goto_0
    const/high16 v3, -0x80000000

    .line 29
    .line 30
    if-eq v2, v3, :cond_3

    .line 31
    .line 32
    iget v1, v1, Lׅ/em;->х:F

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    check-cast v0, Lׅ/rm1;

    .line 36
    .line 37
    invoke-virtual {v0, v2, v1, v3, p0}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 38
    .line 39
    .line 40
    :cond_3
    :goto_1
    return-void
.end method

.method public final G(IZZ)V
    .locals 6

    .line 1
    iget-object p3, p0, Lׅ/hm;->K:Lׅ/dm;

    .line 2
    .line 3
    if-eqz p3, :cond_7

    .line 4
    .line 5
    move-object v1, p3

    .line 6
    check-cast v1, Lׅ/ze;

    .line 7
    .line 8
    const/4 p3, 0x1

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    const v2, 0x7f0d021c

    .line 13
    .line 14
    .line 15
    if-ne p1, v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    :goto_1
    if-nez p2, :cond_2

    .line 22
    .line 23
    if-nez p1, :cond_3

    .line 24
    .line 25
    :cond_2
    if-eqz p2, :cond_4

    .line 26
    .line 27
    if-nez p1, :cond_4

    .line 28
    .line 29
    :cond_3
    iget-object p1, v1, Lׅ/ze;->e0:Lׅ/ve;

    .line 30
    .line 31
    invoke-virtual {v1, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Lׅ/ze;->y1()V

    .line 35
    .line 36
    .line 37
    iput-boolean v0, v1, Lׅ/ze;->F:Z

    .line 38
    .line 39
    iget-object v5, v1, Lׅ/ze;->L:[Ljava/lang/CharSequence;

    .line 40
    .line 41
    const/4 p1, 0x0

    .line 42
    iput-object p1, v1, Lׅ/ze;->L:[Ljava/lang/CharSequence;

    .line 43
    .line 44
    const-wide/16 p1, 0x0

    .line 45
    .line 46
    iput-wide p1, v1, Lׅ/ze;->M:J

    .line 47
    .line 48
    iget-object v0, v1, Lׅ/ze;->u:Lcom/maxmpz/widget/MsgBus;

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    iget-boolean v4, v1, Lׅ/ze;->N:Z

    .line 55
    .line 56
    const v2, 0x7f0d0432

    .line 57
    .line 58
    .line 59
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget p1, v1, Lׅ/ze;->Q:I

    .line 63
    .line 64
    if-ltz p1, :cond_7

    .line 65
    .line 66
    invoke-virtual {v1}, Lׅ/ze;->x1()V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_4
    if-nez p2, :cond_5

    .line 71
    .line 72
    if-eqz p1, :cond_6

    .line 73
    .line 74
    :cond_5
    if-eqz p2, :cond_7

    .line 75
    .line 76
    if-eqz p1, :cond_7

    .line 77
    .line 78
    :cond_6
    iget-boolean p1, v1, Lׅ/ze;->F:Z

    .line 79
    .line 80
    if-eqz p1, :cond_7

    .line 81
    .line 82
    iput-boolean v0, v1, Lׅ/ze;->F:Z

    .line 83
    .line 84
    iget-object p1, v1, Lׅ/ze;->t:Lׅ/hm;

    .line 85
    .line 86
    invoke-virtual {p1, v0, p3}, Lׅ/hm;->d(ZZ)V

    .line 87
    .line 88
    .line 89
    :cond_7
    return-void
.end method

.method public final N0()Z
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lׅ/hm;->K:Lׅ/dm;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    :cond_0
    return v0
.end method

.method public final R0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/hm;->X:Lׅ/gm;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/gm;->Н()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final a1()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/hm;->y:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final b0(I)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/hm;->А()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_2

    .line 6
    .line 7
    iget-object p1, p0, Lׅ/hm;->K:Lׅ/dm;

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    check-cast p1, Lׅ/ze;

    .line 12
    .line 13
    iget-boolean p1, p1, Lׅ/ze;->G:Z

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return p1

    .line 19
    :cond_0
    const p1, 0x7f0d021c

    .line 20
    .line 21
    .line 22
    return p1

    .line 23
    :cond_1
    iget-object p1, p0, Lׅ/hm;->B:Lׅ/em;

    .line 24
    .line 25
    iget p1, p1, Lׅ/em;->B:I

    .line 26
    .line 27
    return p1

    .line 28
    :cond_2
    const/high16 p1, -0x80000000

    .line 29
    .line 30
    return p1
.end method

.method public final c0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/hm;->K:Lׅ/dm;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final d(ZZ)V
    .locals 4

    .line 1
    iget-object p1, p0, Lׅ/hm;->x:Lׅ/mm1;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    invoke-virtual {p0}, Lׅ/hm;->А()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_4

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iget-object v1, p0, Lׅ/hm;->B:Lׅ/em;

    .line 14
    .line 15
    iget-object v2, p0, Lׅ/hm;->K:Lׅ/dm;

    .line 16
    .line 17
    if-eqz v2, :cond_2

    .line 18
    .line 19
    check-cast v2, Lׅ/ze;

    .line 20
    .line 21
    iget-boolean v2, v2, Lׅ/ze;->G:Z

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const v2, 0x7f0d021c

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    iget v2, v1, Lׅ/em;->B:I

    .line 32
    .line 33
    :goto_0
    const/high16 v3, -0x80000000

    .line 34
    .line 35
    if-eq v2, v3, :cond_4

    .line 36
    .line 37
    check-cast p1, Lׅ/rm1;

    .line 38
    .line 39
    invoke-virtual {p1, v2, v0}, Lׅ/rm1;->р(IZ)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    if-eqz p2, :cond_3

    .line 46
    .line 47
    iget p2, v1, Lׅ/em;->Х:F

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    const/4 p2, 0x0

    .line 51
    :goto_1
    const/4 v0, 0x1

    .line 52
    invoke-virtual {p1, v0, p2, p0}, Lׅ/rm1;->Х(ZFLׅ/gm1;)V

    .line 53
    .line 54
    .line 55
    :cond_4
    :goto_2
    return-void
.end method

.method public final i(Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/hm;->K:Lׅ/dm;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    check-cast p1, Lׅ/ze;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p1, Lׅ/ze;->N:Z

    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final m0(Z)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/hm;->X:Lׅ/gm;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lׅ/m0;->х(Landroid/view/MotionEvent;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 p2, -0x1

    .line 8
    const/4 v0, 0x1

    .line 9
    if-eq p1, p2, :cond_1

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    return v0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    return v0
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {p1}, Lׅ/yn1;->y(Landroid/view/View;)Lׅ/mm1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lׅ/hm;->x:Lׅ/mm1;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/hm;->A:Lׅ/fm;

    .line 10
    .line 11
    iput-object p1, v0, Lׅ/fm;->A:Lׅ/mm1;

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final v()Z
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/hm;->B:Lׅ/em;

    .line 2
    .line 3
    iget v1, v0, Lׅ/em;->А:I

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/hm;->K:Lׅ/dm;

    .line 6
    .line 7
    if-eqz v2, :cond_1

    .line 8
    .line 9
    move-object v1, v2

    .line 10
    check-cast v1, Lׅ/ze;

    .line 11
    .line 12
    iget-boolean v1, v1, Lׅ/ze;->G:Z

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const v1, 0x7f0d021a

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const v1, 0x7f0d021b

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    iget-object v3, p0, Lׅ/hm;->x:Lׅ/mm1;

    .line 24
    .line 25
    if-eqz v3, :cond_7

    .line 26
    .line 27
    check-cast v3, Lׅ/rm1;

    .line 28
    .line 29
    iget v4, v3, Lׅ/rm1;->X:I

    .line 30
    .line 31
    iget v3, v3, Lׅ/rm1;->B:I

    .line 32
    .line 33
    const/4 v5, 0x1

    .line 34
    if-ne v3, v5, :cond_5

    .line 35
    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    if-eqz v4, :cond_2

    .line 39
    .line 40
    const v3, 0x7f0d021c

    .line 41
    .line 42
    .line 43
    if-ne v4, v3, :cond_3

    .line 44
    .line 45
    :cond_2
    return v5

    .line 46
    :cond_3
    if-nez v2, :cond_4

    .line 47
    .line 48
    iget v0, v0, Lׅ/em;->B:I

    .line 49
    .line 50
    if-eq v4, v0, :cond_6

    .line 51
    .line 52
    :cond_4
    if-eq v4, v1, :cond_6

    .line 53
    .line 54
    :cond_5
    if-ne v4, v1, :cond_7

    .line 55
    .line 56
    :cond_6
    return v5

    .line 57
    :cond_7
    const/4 v0, 0x0

    .line 58
    return v0
.end method

.method public final y(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/hm;->X:Lׅ/gm;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/gm;->H(Landroid/view/MotionEvent;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public final А()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/hm;->x:Lׅ/mm1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    check-cast v0, Lׅ/rm1;

    .line 8
    .line 9
    iget v0, v0, Lׅ/rm1;->X:I

    .line 10
    .line 11
    iget-object v2, p0, Lׅ/hm;->K:Lׅ/dm;

    .line 12
    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    iget-object v3, p0, Lׅ/hm;->B:Lׅ/em;

    .line 16
    .line 17
    iget v3, v3, Lׅ/em;->B:I

    .line 18
    .line 19
    if-eq v0, v3, :cond_3

    .line 20
    .line 21
    :cond_1
    if-eqz v2, :cond_4

    .line 22
    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    const v2, 0x7f0d021c

    .line 26
    .line 27
    .line 28
    if-ne v0, v2, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    return v1

    .line 32
    :cond_3
    :goto_0
    const/4 v0, 0x1

    .line 33
    return v0

    .line 34
    :cond_4
    :goto_1
    return v1
.end method
