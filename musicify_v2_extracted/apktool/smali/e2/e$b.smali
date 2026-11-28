.class public final Le2/e$b;
.super Le2/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le2/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public i:Ljava/lang/String;

.field public j:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/constraintlayout/widget/a;",
            ">;"
        }
    .end annotation
.end field

.field public k:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "[F>;"
        }
    .end annotation
.end field

.field public l:[F

.field public m:[F


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final b(FFFII)V
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    const-string p1, "don\'t call for custom attribute call setPoint(pos, ConstraintAttribute,...)"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final c(I)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Le2/e$b;->j:Landroid/util/SparseArray;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    check-cast v4, Landroidx/constraintlayout/widget/a;

    .line 15
    .line 16
    invoke-virtual {v4}, Landroidx/constraintlayout/widget/a;->c()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    new-array v5, v2, [D

    .line 21
    .line 22
    add-int/lit8 v6, v4, 0x2

    .line 23
    .line 24
    new-array v7, v6, [F

    .line 25
    .line 26
    iput-object v7, v0, Le2/e$b;->l:[F

    .line 27
    .line 28
    new-array v7, v4, [F

    .line 29
    .line 30
    iput-object v7, v0, Le2/e$b;->m:[F

    .line 31
    .line 32
    const/4 v7, 0x2

    .line 33
    new-array v7, v7, [I

    .line 34
    .line 35
    const/4 v8, 0x1

    .line 36
    aput v6, v7, v8

    .line 37
    .line 38
    aput v2, v7, v3

    .line 39
    .line 40
    sget-object v6, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 41
    .line 42
    invoke-static {v6, v7}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    check-cast v6, [[D

    .line 47
    .line 48
    move v7, v3

    .line 49
    :goto_0
    if-ge v7, v2, :cond_1

    .line 50
    .line 51
    invoke-virtual {v1, v7}, Landroid/util/SparseArray;->keyAt(I)I

    .line 52
    .line 53
    .line 54
    move-result v9

    .line 55
    invoke-virtual {v1, v7}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v10

    .line 59
    check-cast v10, Landroidx/constraintlayout/widget/a;

    .line 60
    .line 61
    iget-object v11, v0, Le2/e$b;->k:Landroid/util/SparseArray;

    .line 62
    .line 63
    invoke-virtual {v11, v7}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v11

    .line 67
    check-cast v11, [F

    .line 68
    .line 69
    int-to-double v12, v9

    .line 70
    const-wide v14, 0x3f847ae147ae147bL    # 0.01

    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    mul-double/2addr v12, v14

    .line 76
    aput-wide v12, v5, v7

    .line 77
    .line 78
    iget-object v9, v0, Le2/e$b;->l:[F

    .line 79
    .line 80
    invoke-virtual {v10, v9}, Landroidx/constraintlayout/widget/a;->b([F)V

    .line 81
    .line 82
    .line 83
    move v9, v3

    .line 84
    :goto_1
    iget-object v10, v0, Le2/e$b;->l:[F

    .line 85
    .line 86
    array-length v12, v10

    .line 87
    if-ge v9, v12, :cond_0

    .line 88
    .line 89
    aget-object v12, v6, v7

    .line 90
    .line 91
    aget v10, v10, v9

    .line 92
    .line 93
    float-to-double v13, v10

    .line 94
    aput-wide v13, v12, v9

    .line 95
    .line 96
    add-int/lit8 v9, v9, 0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_0
    aget-object v9, v6, v7

    .line 100
    .line 101
    aget v10, v11, v3

    .line 102
    .line 103
    float-to-double v12, v10

    .line 104
    aput-wide v12, v9, v4

    .line 105
    .line 106
    add-int/lit8 v10, v4, 0x1

    .line 107
    .line 108
    aget v11, v11, v8

    .line 109
    .line 110
    float-to-double v11, v11

    .line 111
    aput-wide v11, v9, v10

    .line 112
    .line 113
    add-int/lit8 v7, v7, 0x1

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_1
    move/from16 v7, p1

    .line 117
    .line 118
    invoke-static {v7, v5, v6}, LX1/b;->a(I[D[[D)LX1/b;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    iput-object v1, v0, LX1/o;->a:LX1/b;

    .line 123
    .line 124
    return-void
.end method

.method public final e(FJLM0/k;Landroid/view/View;)Z
    .locals 10

    .line 1
    iget-object v0, p0, LX1/o;->a:LX1/b;

    .line 2
    .line 3
    float-to-double v1, p1

    .line 4
    iget-object p1, p0, Le2/e$b;->l:[F

    .line 5
    .line 6
    invoke-virtual {v0, v1, v2, p1}, LX1/b;->d(D[F)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Le2/e$b;->l:[F

    .line 10
    .line 11
    array-length v0, p1

    .line 12
    add-int/lit8 v0, v0, -0x2

    .line 13
    .line 14
    aget v0, p1, v0

    .line 15
    .line 16
    array-length v1, p1

    .line 17
    const/4 v2, 0x1

    .line 18
    sub-int/2addr v1, v2

    .line 19
    aget p1, p1, v1

    .line 20
    .line 21
    iget-wide v3, p0, Le2/e$b;->last_time:J

    .line 22
    .line 23
    sub-long v3, p2, v3

    .line 24
    .line 25
    iget v1, p0, Le2/e$b;->last_cycle:F

    .line 26
    .line 27
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v5, 0x0

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    iget-object v1, p0, Le2/e$b;->i:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {p4, p5, v1}, LM0/k;->f(Landroid/view/View;Ljava/lang/String;)F

    .line 37
    .line 38
    .line 39
    move-result p4

    .line 40
    iput p4, p0, Le2/e$b;->last_cycle:F

    .line 41
    .line 42
    iget p4, p0, Le2/e$b;->last_cycle:F

    .line 43
    .line 44
    invoke-static {p4}, Ljava/lang/Float;->isNaN(F)Z

    .line 45
    .line 46
    .line 47
    move-result p4

    .line 48
    if-eqz p4, :cond_0

    .line 49
    .line 50
    iput v5, p0, Le2/e$b;->last_cycle:F

    .line 51
    .line 52
    :cond_0
    iget p4, p0, Le2/e$b;->last_cycle:F

    .line 53
    .line 54
    float-to-double v6, p4

    .line 55
    long-to-double v3, v3

    .line 56
    const-wide v8, 0x3e112e0be826d695L    # 1.0E-9

    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    mul-double/2addr v3, v8

    .line 62
    float-to-double v8, v0

    .line 63
    mul-double/2addr v3, v8

    .line 64
    add-double/2addr v3, v6

    .line 65
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 66
    .line 67
    rem-double/2addr v3, v6

    .line 68
    double-to-float p4, v3

    .line 69
    iput p4, p0, Le2/e$b;->last_cycle:F

    .line 70
    .line 71
    iput-wide p2, p0, Le2/e$b;->last_time:J

    .line 72
    .line 73
    iget p2, p0, Le2/e$b;->last_cycle:F

    .line 74
    .line 75
    invoke-virtual {p0, p2}, LX1/o;->a(F)F

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    const/4 p3, 0x0

    .line 80
    iput-boolean p3, p0, LX1/o;->h:Z

    .line 81
    .line 82
    move p4, p3

    .line 83
    :goto_0
    iget-object v1, p0, Le2/e$b;->m:[F

    .line 84
    .line 85
    array-length v3, v1

    .line 86
    if-ge p4, v3, :cond_2

    .line 87
    .line 88
    iget-boolean v3, p0, LX1/o;->h:Z

    .line 89
    .line 90
    iget-object v4, p0, Le2/e$b;->l:[F

    .line 91
    .line 92
    aget v4, v4, p4

    .line 93
    .line 94
    float-to-double v6, v4

    .line 95
    const-wide/16 v8, 0x0

    .line 96
    .line 97
    cmpl-double v6, v6, v8

    .line 98
    .line 99
    if-eqz v6, :cond_1

    .line 100
    .line 101
    move v6, v2

    .line 102
    goto :goto_1

    .line 103
    :cond_1
    move v6, p3

    .line 104
    :goto_1
    or-int/2addr v3, v6

    .line 105
    iput-boolean v3, p0, LX1/o;->h:Z

    .line 106
    .line 107
    mul-float/2addr v4, p2

    .line 108
    add-float/2addr v4, p1

    .line 109
    aput v4, v1, p4

    .line 110
    .line 111
    add-int/lit8 p4, p4, 0x1

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_2
    iget-object p1, p0, Le2/e$b;->j:Landroid/util/SparseArray;

    .line 115
    .line 116
    invoke-virtual {p1, p3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    check-cast p1, Landroidx/constraintlayout/widget/a;

    .line 121
    .line 122
    iget-object p2, p0, Le2/e$b;->m:[F

    .line 123
    .line 124
    invoke-static {p1, p5, p2}, Le2/a;->b(Landroidx/constraintlayout/widget/a;Landroid/view/View;[F)V

    .line 125
    .line 126
    .line 127
    cmpl-float p1, v0, v5

    .line 128
    .line 129
    if-eqz p1, :cond_3

    .line 130
    .line 131
    iput-boolean v2, p0, LX1/o;->h:Z

    .line 132
    .line 133
    :cond_3
    iget-boolean p0, p0, LX1/o;->h:Z

    .line 134
    .line 135
    return p0
.end method
