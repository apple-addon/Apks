.class public Lz/u$b;
.super Lz/u;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public p:Ljava/lang/String;

.field public q:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/constraintlayout/widget/a;",
            ">;"
        }
    .end annotation
.end field

.field public r:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "[F>;"
        }
    .end annotation
.end field

.field public s:[F

.field public t:[F


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/util/SparseArray;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/util/SparseArray<",
            "Landroidx/constraintlayout/widget/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lz/u;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lz/u$b;->r:Landroid/util/SparseArray;

    .line 10
    .line 11
    const-string v0, ","

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x1

    .line 18
    aget-object p1, p1, v0

    .line 19
    .line 20
    iput-object p1, p0, Lz/u$b;->p:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p2, p0, Lz/u$b;->q:Landroid/util/SparseArray;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public f(IFFIF)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    const-string p2, "don\'t call for custom attribute call setPoint(pos, ConstraintAttribute,...)"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public g(Landroid/view/View;FJLz/g;)Z
    .locals 10

    .line 1
    iget-object p5, p0, Lz/u;->a:Ly/b;

    .line 2
    .line 3
    float-to-double v0, p2

    .line 4
    iget-object p2, p0, Lz/u$b;->s:[F

    .line 5
    .line 6
    invoke-virtual {p5, v0, v1, p2}, Ly/b;->e(D[F)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lz/u$b;->s:[F

    .line 10
    .line 11
    array-length p5, p2

    .line 12
    add-int/lit8 p5, p5, -0x2

    .line 13
    .line 14
    aget p5, p2, p5

    .line 15
    .line 16
    array-length v0, p2

    .line 17
    const/4 v1, 0x1

    .line 18
    sub-int/2addr v0, v1

    .line 19
    aget p2, p2, v0

    .line 20
    .line 21
    iget-wide v2, p0, Lz/u;->i:J

    .line 22
    .line 23
    sub-long v2, p3, v2

    .line 24
    .line 25
    iget v0, p0, Lz/u;->j:F

    .line 26
    .line 27
    float-to-double v4, v0

    .line 28
    long-to-double v2, v2

    .line 29
    const-wide v6, 0x3e112e0be826d695L    # 1.0E-9

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    mul-double v2, v2, v6

    .line 35
    .line 36
    float-to-double v6, p5

    .line 37
    mul-double v2, v2, v6

    .line 38
    .line 39
    add-double/2addr v4, v2

    .line 40
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 41
    .line 42
    rem-double/2addr v4, v2

    .line 43
    double-to-float v0, v4

    .line 44
    iput v0, p0, Lz/u;->j:F

    .line 45
    .line 46
    iput-wide p3, p0, Lz/u;->i:J

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lz/u;->a(F)F

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    const/4 p4, 0x0

    .line 53
    iput-boolean p4, p0, Lz/u;->h:Z

    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    :goto_0
    iget-object v2, p0, Lz/u$b;->t:[F

    .line 57
    .line 58
    array-length v3, v2

    .line 59
    if-ge v0, v3, :cond_1

    .line 60
    .line 61
    iget-boolean v3, p0, Lz/u;->h:Z

    .line 62
    .line 63
    iget-object v4, p0, Lz/u$b;->s:[F

    .line 64
    .line 65
    aget v4, v4, v0

    .line 66
    .line 67
    float-to-double v5, v4

    .line 68
    const-wide/16 v7, 0x0

    .line 69
    .line 70
    cmpl-double v9, v5, v7

    .line 71
    .line 72
    if-eqz v9, :cond_0

    .line 73
    .line 74
    const/4 v5, 0x1

    .line 75
    goto :goto_1

    .line 76
    :cond_0
    const/4 v5, 0x0

    .line 77
    :goto_1
    or-int/2addr v3, v5

    .line 78
    iput-boolean v3, p0, Lz/u;->h:Z

    .line 79
    .line 80
    mul-float v4, v4, p3

    .line 81
    .line 82
    add-float/2addr v4, p2

    .line 83
    aput v4, v2, v0

    .line 84
    .line 85
    add-int/lit8 v0, v0, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    iget-object p2, p0, Lz/u$b;->q:Landroid/util/SparseArray;

    .line 89
    .line 90
    invoke-virtual {p2, p4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    check-cast p2, Landroidx/constraintlayout/widget/a;

    .line 95
    .line 96
    iget-object p3, p0, Lz/u$b;->t:[F

    .line 97
    .line 98
    invoke-virtual {p2, p1, p3}, Landroidx/constraintlayout/widget/a;->m(Landroid/view/View;[F)V

    .line 99
    .line 100
    .line 101
    const/4 p1, 0x0

    .line 102
    cmpl-float p1, p5, p1

    .line 103
    .line 104
    if-eqz p1, :cond_2

    .line 105
    .line 106
    iput-boolean v1, p0, Lz/u;->h:Z

    .line 107
    .line 108
    :cond_2
    iget-boolean p1, p0, Lz/u;->h:Z

    .line 109
    .line 110
    return p1
.end method

.method public j(I)V
    .locals 13

    .line 1
    iget-object v0, p0, Lz/u$b;->q:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lz/u$b;->q:Landroid/util/SparseArray;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v1, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Landroidx/constraintlayout/widget/a;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroidx/constraintlayout/widget/a;->g()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    new-array v3, v0, [D

    .line 21
    .line 22
    add-int/lit8 v4, v1, 0x2

    .line 23
    .line 24
    new-array v5, v4, [F

    .line 25
    .line 26
    iput-object v5, p0, Lz/u$b;->s:[F

    .line 27
    .line 28
    new-array v5, v1, [F

    .line 29
    .line 30
    iput-object v5, p0, Lz/u$b;->t:[F

    .line 31
    .line 32
    filled-new-array {v0, v4}, [I

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    sget-object v5, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 37
    .line 38
    invoke-static {v5, v4}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    check-cast v4, [[D

    .line 43
    .line 44
    const/4 v5, 0x0

    .line 45
    :goto_0
    if-ge v5, v0, :cond_1

    .line 46
    .line 47
    iget-object v6, p0, Lz/u$b;->q:Landroid/util/SparseArray;

    .line 48
    .line 49
    invoke-virtual {v6, v5}, Landroid/util/SparseArray;->keyAt(I)I

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    iget-object v7, p0, Lz/u$b;->q:Landroid/util/SparseArray;

    .line 54
    .line 55
    invoke-virtual {v7, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    check-cast v7, Landroidx/constraintlayout/widget/a;

    .line 60
    .line 61
    iget-object v8, p0, Lz/u$b;->r:Landroid/util/SparseArray;

    .line 62
    .line 63
    invoke-virtual {v8, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    check-cast v8, [F

    .line 68
    .line 69
    int-to-double v9, v6

    .line 70
    const-wide v11, 0x3f847ae147ae147bL    # 0.01

    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    mul-double v9, v9, v11

    .line 76
    .line 77
    aput-wide v9, v3, v5

    .line 78
    .line 79
    iget-object v6, p0, Lz/u$b;->s:[F

    .line 80
    .line 81
    invoke-virtual {v7, v6}, Landroidx/constraintlayout/widget/a;->f([F)V

    .line 82
    .line 83
    .line 84
    const/4 v6, 0x0

    .line 85
    :goto_1
    iget-object v7, p0, Lz/u$b;->s:[F

    .line 86
    .line 87
    array-length v9, v7

    .line 88
    if-ge v6, v9, :cond_0

    .line 89
    .line 90
    aget-object v9, v4, v5

    .line 91
    .line 92
    aget v7, v7, v6

    .line 93
    .line 94
    float-to-double v10, v7

    .line 95
    aput-wide v10, v9, v6

    .line 96
    .line 97
    add-int/lit8 v6, v6, 0x1

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_0
    aget-object v6, v4, v5

    .line 101
    .line 102
    aget v7, v8, v2

    .line 103
    .line 104
    float-to-double v9, v7

    .line 105
    aput-wide v9, v6, v1

    .line 106
    .line 107
    const/4 v7, 0x1

    .line 108
    add-int/lit8 v9, v1, 0x1

    .line 109
    .line 110
    aget v7, v8, v7

    .line 111
    .line 112
    float-to-double v7, v7

    .line 113
    aput-wide v7, v6, v9

    .line 114
    .line 115
    add-int/lit8 v5, v5, 0x1

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_1
    invoke-static {p1, v3, v4}, Ly/b;->a(I[D[[D)Ly/b;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iput-object p1, p0, Lz/u;->a:Ly/b;

    .line 123
    .line 124
    return-void
.end method

.method public k(ILandroidx/constraintlayout/widget/a;FIF)V
    .locals 2

    .line 1
    iget-object v0, p0, Lz/u$b;->q:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lz/u$b;->r:Landroid/util/SparseArray;

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    new-array v0, v0, [F

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    aput p3, v0, v1

    .line 13
    .line 14
    const/4 p3, 0x1

    .line 15
    aput p5, v0, p3

    .line 16
    .line 17
    invoke-virtual {p2, p1, v0}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget p1, p0, Lz/u;->b:I

    .line 21
    .line 22
    invoke-static {p1, p4}, Ljava/lang/Math;->max(II)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iput p1, p0, Lz/u;->b:I

    .line 27
    .line 28
    return-void
.end method
