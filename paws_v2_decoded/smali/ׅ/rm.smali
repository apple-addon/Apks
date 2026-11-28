.class public final Lׅ/rm;
.super Lׅ/e5;
.source "_"


# instance fields
.field public final C:[F

.field public O:I

.field public final P:Lׅ/n82;

.field public final a:[F

.field public final b:[F

.field public final c:[F

.field public d:I

.field public final e:I

.field public o:I

.field public final p:Landroid/content/res/ColorStateList;

.field public final О:Landroid/content/res/ColorStateList;

.field public final С:[F

.field public о:I

.field public final р:Landroid/content/res/ColorStateList;

.field public final с:[F


# direct methods
.method public constructor <init>(Lׅ/n82;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 3
    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    new-array v2, v1, [F

    .line 7
    .line 8
    iput-object v2, p0, Lׅ/rm;->C:[F

    .line 9
    .line 10
    new-array v2, v1, [F

    .line 11
    .line 12
    iput-object v2, p0, Lׅ/rm;->с:[F

    .line 13
    .line 14
    new-array v2, v1, [F

    .line 15
    .line 16
    iput-object v2, p0, Lׅ/rm;->a:[F

    .line 17
    .line 18
    new-array v2, v1, [F

    .line 19
    .line 20
    iput-object v2, p0, Lׅ/rm;->b:[F

    .line 21
    .line 22
    iput-object p1, p0, Lׅ/rm;->P:Lׅ/n82;

    .line 23
    .line 24
    const/16 p1, 0x12c

    .line 25
    .line 26
    iput p1, p0, Lׅ/rm;->e:I

    .line 27
    .line 28
    iput-object p2, p0, Lׅ/rm;->р:Landroid/content/res/ColorStateList;

    .line 29
    .line 30
    iput-object p3, p0, Lׅ/rm;->О:Landroid/content/res/ColorStateList;

    .line 31
    .line 32
    iput-object p4, p0, Lׅ/rm;->p:Landroid/content/res/ColorStateList;

    .line 33
    .line 34
    if-eqz p4, :cond_1

    .line 35
    .line 36
    new-array p1, v1, [F

    .line 37
    .line 38
    iput-object p1, p0, Lׅ/rm;->С:[F

    .line 39
    .line 40
    if-eqz p3, :cond_0

    .line 41
    .line 42
    new-array p1, v1, [F

    .line 43
    .line 44
    iput-object p1, p0, Lׅ/rm;->c:[F

    .line 45
    .line 46
    :cond_0
    return-void

    .line 47
    :cond_1
    iput-object v0, p0, Lׅ/rm;->С:[F

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final P(D)V
    .locals 2

    .line 1
    double-to-float p1, p1

    .line 2
    iget-object p2, p0, Lׅ/rm;->b:[F

    .line 3
    .line 4
    iget-object v0, p0, Lׅ/rm;->с:[F

    .line 5
    .line 6
    iget-object v1, p0, Lׅ/rm;->a:[F

    .line 7
    .line 8
    invoke-static {v0, v1, p1, p2}, Lcom/maxmpz/utils/AUtils;->l([F[FF[F)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iget p2, p0, Lׅ/rm;->d:I

    .line 13
    .line 14
    if-eq p1, p2, :cond_0

    .line 15
    .line 16
    iput p1, p0, Lׅ/rm;->d:I

    .line 17
    .line 18
    iget-object p1, p0, Lׅ/rm;->P:Lׅ/n82;

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final p([IFZ)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/rm;->р:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p1, v1}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v2, 0x1

    .line 9
    iget-object v3, p0, Lׅ/rm;->p:Landroid/content/res/ColorStateList;

    .line 10
    .line 11
    if-eqz v3, :cond_3

    .line 12
    .line 13
    iget v4, p0, Lׅ/rm;->O:I

    .line 14
    .line 15
    if-eq v0, v4, :cond_0

    .line 16
    .line 17
    iput v0, p0, Lׅ/rm;->O:I

    .line 18
    .line 19
    iget-object v4, p0, Lׅ/rm;->C:[F

    .line 20
    .line 21
    invoke-static {v0, v4}, Lcom/maxmpz/utils/AUtils;->Х(I[F)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    invoke-virtual {v3, p1, v1}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    iget v4, p0, Lׅ/rm;->o:I

    .line 32
    .line 33
    if-eq v3, v4, :cond_1

    .line 34
    .line 35
    iput v3, p0, Lׅ/rm;->o:I

    .line 36
    .line 37
    iget-object v0, p0, Lׅ/rm;->С:[F

    .line 38
    .line 39
    invoke-static {v3, v0}, Lcom/maxmpz/utils/AUtils;->Х(I[F)V

    .line 40
    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    :cond_1
    iget-object v3, p0, Lׅ/rm;->О:Landroid/content/res/ColorStateList;

    .line 44
    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    invoke-virtual {v3, p1, v1}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    iget v1, p0, Lׅ/rm;->о:I

    .line 52
    .line 53
    if-eq p1, v1, :cond_2

    .line 54
    .line 55
    iput p1, p0, Lׅ/rm;->о:I

    .line 56
    .line 57
    iget-object v0, p0, Lׅ/rm;->c:[F

    .line 58
    .line 59
    invoke-static {p1, v0}, Lcom/maxmpz/utils/AUtils;->Х(I[F)V

    .line 60
    .line 61
    .line 62
    :goto_1
    const/4 v1, 0x1

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    move v1, v0

    .line 65
    goto :goto_2

    .line 66
    :cond_3
    iget p1, p0, Lׅ/rm;->d:I

    .line 67
    .line 68
    if-eq v0, p1, :cond_4

    .line 69
    .line 70
    iput v0, p0, Lׅ/rm;->O:I

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    :goto_2
    if-eqz v1, :cond_5

    .line 74
    .line 75
    invoke-virtual {p0, p2, p3}, Lׅ/rm;->р(FZ)V

    .line 76
    .line 77
    .line 78
    :cond_5
    return v1
.end method

.method public final А(Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/rm;->a:[F

    .line 2
    .line 3
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->j([F)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget v0, p0, Lׅ/rm;->d:I

    .line 8
    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    iput p1, p0, Lׅ/rm;->d:I

    .line 12
    .line 13
    iget-object p1, p0, Lׅ/rm;->P:Lׅ/n82;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final р(FZ)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Lׅ/e5;->B()Lׅ/e5;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lׅ/rm;->e:I

    .line 5
    .line 6
    iget-object v1, p0, Lׅ/rm;->С:[F

    .line 7
    .line 8
    iget-object v2, p0, Lׅ/rm;->a:[F

    .line 9
    .line 10
    iget-object v3, p0, Lׅ/rm;->с:[F

    .line 11
    .line 12
    if-eqz v1, :cond_4

    .line 13
    .line 14
    iget v4, p0, Lׅ/rm;->O:I

    .line 15
    .line 16
    iget v5, p0, Lׅ/rm;->o:I

    .line 17
    .line 18
    if-eq v4, v5, :cond_3

    .line 19
    .line 20
    iget-object v4, p0, Lׅ/rm;->C:[F

    .line 21
    .line 22
    iget-object v5, p0, Lׅ/rm;->b:[F

    .line 23
    .line 24
    iget-object v6, p0, Lׅ/rm;->c:[F

    .line 25
    .line 26
    if-eqz v6, :cond_1

    .line 27
    .line 28
    const/high16 v7, 0x40000000    # 2.0f

    .line 29
    .line 30
    const/high16 v8, 0x3f000000    # 0.5f

    .line 31
    .line 32
    cmpg-float v9, p1, v8

    .line 33
    .line 34
    if-gez v9, :cond_0

    .line 35
    .line 36
    mul-float p1, p1, v7

    .line 37
    .line 38
    invoke-static {v4, v6, p1, v5}, Lcom/maxmpz/utils/AUtils;->l([F[FF[F)I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    sub-float/2addr p1, v8

    .line 44
    mul-float p1, p1, v7

    .line 45
    .line 46
    invoke-static {v6, v1, p1, v5}, Lcom/maxmpz/utils/AUtils;->l([F[FF[F)I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-static {v4, v1, p1, v5}, Lcom/maxmpz/utils/AUtils;->l([F[FF[F)I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    :goto_0
    if-nez p2, :cond_2

    .line 56
    .line 57
    iput p1, p0, Lׅ/rm;->d:I

    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    iget p2, p0, Lׅ/rm;->d:I

    .line 61
    .line 62
    invoke-static {p2, v3}, Lcom/maxmpz/utils/AUtils;->Х(I[F)V

    .line 63
    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/maxmpz/utils/AUtils;->Х(I[F)V

    .line 66
    .line 67
    .line 68
    int-to-long p1, v0

    .line 69
    invoke-virtual {p0, p1, p2}, Lׅ/e5;->у(J)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_3
    iput v4, p0, Lׅ/rm;->d:I

    .line 74
    .line 75
    return-void

    .line 76
    :cond_4
    if-nez p2, :cond_5

    .line 77
    .line 78
    iget p1, p0, Lׅ/rm;->O:I

    .line 79
    .line 80
    iput p1, p0, Lׅ/rm;->d:I

    .line 81
    .line 82
    return-void

    .line 83
    :cond_5
    iget p1, p0, Lׅ/rm;->d:I

    .line 84
    .line 85
    invoke-static {p1, v3}, Lcom/maxmpz/utils/AUtils;->Х(I[F)V

    .line 86
    .line 87
    .line 88
    iget p1, p0, Lׅ/rm;->O:I

    .line 89
    .line 90
    invoke-static {p1, v2}, Lcom/maxmpz/utils/AUtils;->Х(I[F)V

    .line 91
    .line 92
    .line 93
    int-to-long p1, v0

    .line 94
    invoke-virtual {p0, p1, p2}, Lׅ/e5;->у(J)V

    .line 95
    .line 96
    .line 97
    return-void
.end method
