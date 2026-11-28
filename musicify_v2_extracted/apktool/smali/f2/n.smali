.class public final Lf2/n;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public A:[Lf2/k;

.field public B:I

.field public C:I

.field public D:Landroid/view/View;

.field public E:I

.field public F:F

.field public G:Landroid/view/animation/Interpolator;

.field public H:Z

.field public final a:Landroid/graphics/Rect;

.field public final b:Landroid/view/View;

.field public final c:I

.field public d:Z

.field public e:I

.field public final f:Lf2/r;

.field public final g:Lf2/r;

.field public final h:Lf2/l;

.field public final i:Lf2/l;

.field public j:[LX1/b;

.field public k:LX1/a;

.field public l:F

.field public m:F

.field public n:F

.field public o:[I

.field public p:[D

.field public q:[D

.field public r:[Ljava/lang/String;

.field public s:[I

.field public final t:[F

.field public final u:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lf2/r;",
            ">;"
        }
    .end annotation
.end field

.field public final v:[F

.field public final w:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lf2/d;",
            ">;"
        }
    .end annotation
.end field

.field public x:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Le2/e;",
            ">;"
        }
    .end annotation
.end field

.field public y:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Le2/d;",
            ">;"
        }
    .end annotation
.end field

.field public z:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Le2/c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Rect;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lf2/n;->a:Landroid/graphics/Rect;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lf2/n;->d:Z

    .line 13
    .line 14
    const/4 v1, -0x1

    .line 15
    iput v1, p0, Lf2/n;->e:I

    .line 16
    .line 17
    new-instance v2, Lf2/r;

    .line 18
    .line 19
    invoke-direct {v2}, Lf2/r;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v2, p0, Lf2/n;->f:Lf2/r;

    .line 23
    .line 24
    new-instance v2, Lf2/r;

    .line 25
    .line 26
    invoke-direct {v2}, Lf2/r;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object v2, p0, Lf2/n;->g:Lf2/r;

    .line 30
    .line 31
    new-instance v2, Lf2/l;

    .line 32
    .line 33
    invoke-direct {v2}, Lf2/l;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v2, p0, Lf2/n;->h:Lf2/l;

    .line 37
    .line 38
    new-instance v2, Lf2/l;

    .line 39
    .line 40
    invoke-direct {v2}, Lf2/l;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v2, p0, Lf2/n;->i:Lf2/l;

    .line 44
    .line 45
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 46
    .line 47
    iput v2, p0, Lf2/n;->l:F

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    iput v3, p0, Lf2/n;->m:F

    .line 51
    .line 52
    const/high16 v3, 0x3f800000    # 1.0f

    .line 53
    .line 54
    iput v3, p0, Lf2/n;->n:F

    .line 55
    .line 56
    const/4 v3, 0x4

    .line 57
    new-array v3, v3, [F

    .line 58
    .line 59
    iput-object v3, p0, Lf2/n;->t:[F

    .line 60
    .line 61
    new-instance v3, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object v3, p0, Lf2/n;->u:Ljava/util/ArrayList;

    .line 67
    .line 68
    const/4 v3, 0x1

    .line 69
    new-array v3, v3, [F

    .line 70
    .line 71
    iput-object v3, p0, Lf2/n;->v:[F

    .line 72
    .line 73
    new-instance v3, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object v3, p0, Lf2/n;->w:Ljava/util/ArrayList;

    .line 79
    .line 80
    iput v1, p0, Lf2/n;->B:I

    .line 81
    .line 82
    iput v1, p0, Lf2/n;->C:I

    .line 83
    .line 84
    const/4 v3, 0x0

    .line 85
    iput-object v3, p0, Lf2/n;->D:Landroid/view/View;

    .line 86
    .line 87
    iput v1, p0, Lf2/n;->E:I

    .line 88
    .line 89
    iput v2, p0, Lf2/n;->F:F

    .line 90
    .line 91
    iput-object v3, p0, Lf2/n;->G:Landroid/view/animation/Interpolator;

    .line 92
    .line 93
    iput-boolean v0, p0, Lf2/n;->H:Z

    .line 94
    .line 95
    iput-object p1, p0, Lf2/n;->b:Landroid/view/View;

    .line 96
    .line 97
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iput v0, p0, Lf2/n;->c:I

    .line 102
    .line 103
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    instance-of p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 108
    .line 109
    if-eqz p1, :cond_0

    .line 110
    .line 111
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 112
    .line 113
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    :cond_0
    return-void
.end method

.method public static f(Landroid/graphics/Rect;Landroid/graphics/Rect;III)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    if-eq p2, v0, :cond_3

    .line 4
    .line 5
    if-eq p2, v1, :cond_2

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p2, v0, :cond_1

    .line 9
    .line 10
    const/4 p4, 0x4

    .line 11
    if-eq p2, p4, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget p2, p0, Landroid/graphics/Rect;->left:I

    .line 15
    .line 16
    iget p4, p0, Landroid/graphics/Rect;->right:I

    .line 17
    .line 18
    add-int/2addr p2, p4

    .line 19
    iget p4, p0, Landroid/graphics/Rect;->bottom:I

    .line 20
    .line 21
    iget v0, p0, Landroid/graphics/Rect;->top:I

    .line 22
    .line 23
    add-int/2addr p4, v0

    .line 24
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    add-int/2addr v0, p4

    .line 29
    div-int/2addr v0, v1

    .line 30
    sub-int/2addr p3, v0

    .line 31
    iput p3, p1, Landroid/graphics/Rect;->left:I

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 34
    .line 35
    .line 36
    move-result p3

    .line 37
    sub-int/2addr p2, p3

    .line 38
    div-int/2addr p2, v1

    .line 39
    iput p2, p1, Landroid/graphics/Rect;->top:I

    .line 40
    .line 41
    iget p2, p1, Landroid/graphics/Rect;->left:I

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    add-int/2addr p3, p2

    .line 48
    iput p3, p1, Landroid/graphics/Rect;->right:I

    .line 49
    .line 50
    iget p2, p1, Landroid/graphics/Rect;->top:I

    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    add-int/2addr p0, p2

    .line 57
    iput p0, p1, Landroid/graphics/Rect;->bottom:I

    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    iget p2, p0, Landroid/graphics/Rect;->left:I

    .line 61
    .line 62
    iget p3, p0, Landroid/graphics/Rect;->right:I

    .line 63
    .line 64
    add-int/2addr p2, p3

    .line 65
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 66
    .line 67
    .line 68
    move-result p3

    .line 69
    div-int/2addr p3, v1

    .line 70
    iget v0, p0, Landroid/graphics/Rect;->top:I

    .line 71
    .line 72
    add-int/2addr p3, v0

    .line 73
    div-int/lit8 v0, p2, 0x2

    .line 74
    .line 75
    sub-int/2addr p3, v0

    .line 76
    iput p3, p1, Landroid/graphics/Rect;->left:I

    .line 77
    .line 78
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 79
    .line 80
    .line 81
    move-result p3

    .line 82
    add-int/2addr p3, p2

    .line 83
    div-int/2addr p3, v1

    .line 84
    sub-int/2addr p4, p3

    .line 85
    iput p4, p1, Landroid/graphics/Rect;->top:I

    .line 86
    .line 87
    iget p2, p1, Landroid/graphics/Rect;->left:I

    .line 88
    .line 89
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 90
    .line 91
    .line 92
    move-result p3

    .line 93
    add-int/2addr p3, p2

    .line 94
    iput p3, p1, Landroid/graphics/Rect;->right:I

    .line 95
    .line 96
    iget p2, p1, Landroid/graphics/Rect;->top:I

    .line 97
    .line 98
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    add-int/2addr p0, p2

    .line 103
    iput p0, p1, Landroid/graphics/Rect;->bottom:I

    .line 104
    .line 105
    return-void

    .line 106
    :cond_2
    iget p2, p0, Landroid/graphics/Rect;->left:I

    .line 107
    .line 108
    iget p4, p0, Landroid/graphics/Rect;->right:I

    .line 109
    .line 110
    add-int/2addr p2, p4

    .line 111
    iget p4, p0, Landroid/graphics/Rect;->top:I

    .line 112
    .line 113
    iget v0, p0, Landroid/graphics/Rect;->bottom:I

    .line 114
    .line 115
    add-int/2addr p4, v0

    .line 116
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    add-int/2addr v0, p4

    .line 121
    div-int/2addr v0, v1

    .line 122
    sub-int/2addr p3, v0

    .line 123
    iput p3, p1, Landroid/graphics/Rect;->left:I

    .line 124
    .line 125
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 126
    .line 127
    .line 128
    move-result p3

    .line 129
    sub-int/2addr p2, p3

    .line 130
    div-int/2addr p2, v1

    .line 131
    iput p2, p1, Landroid/graphics/Rect;->top:I

    .line 132
    .line 133
    iget p2, p1, Landroid/graphics/Rect;->left:I

    .line 134
    .line 135
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 136
    .line 137
    .line 138
    move-result p3

    .line 139
    add-int/2addr p3, p2

    .line 140
    iput p3, p1, Landroid/graphics/Rect;->right:I

    .line 141
    .line 142
    iget p2, p1, Landroid/graphics/Rect;->top:I

    .line 143
    .line 144
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 145
    .line 146
    .line 147
    move-result p0

    .line 148
    add-int/2addr p0, p2

    .line 149
    iput p0, p1, Landroid/graphics/Rect;->bottom:I

    .line 150
    .line 151
    return-void

    .line 152
    :cond_3
    iget p2, p0, Landroid/graphics/Rect;->left:I

    .line 153
    .line 154
    iget p3, p0, Landroid/graphics/Rect;->right:I

    .line 155
    .line 156
    add-int/2addr p2, p3

    .line 157
    iget p3, p0, Landroid/graphics/Rect;->top:I

    .line 158
    .line 159
    iget v0, p0, Landroid/graphics/Rect;->bottom:I

    .line 160
    .line 161
    add-int/2addr p3, v0

    .line 162
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    sub-int/2addr p3, v0

    .line 167
    div-int/2addr p3, v1

    .line 168
    iput p3, p1, Landroid/graphics/Rect;->left:I

    .line 169
    .line 170
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 171
    .line 172
    .line 173
    move-result p3

    .line 174
    add-int/2addr p3, p2

    .line 175
    div-int/2addr p3, v1

    .line 176
    sub-int/2addr p4, p3

    .line 177
    iput p4, p1, Landroid/graphics/Rect;->top:I

    .line 178
    .line 179
    iget p2, p1, Landroid/graphics/Rect;->left:I

    .line 180
    .line 181
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 182
    .line 183
    .line 184
    move-result p3

    .line 185
    add-int/2addr p3, p2

    .line 186
    iput p3, p1, Landroid/graphics/Rect;->right:I

    .line 187
    .line 188
    iget p2, p1, Landroid/graphics/Rect;->top:I

    .line 189
    .line 190
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 191
    .line 192
    .line 193
    move-result p0

    .line 194
    add-int/2addr p0, p2

    .line 195
    iput p0, p1, Landroid/graphics/Rect;->bottom:I

    .line 196
    .line 197
    return-void
.end method


# virtual methods
.method public final a(F[F)F
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/high16 v2, 0x3f800000    # 1.0f

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    aput v2, p2, v1

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v3, p0, Lf2/n;->n:F

    .line 11
    .line 12
    float-to-double v4, v3

    .line 13
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 14
    .line 15
    cmpl-double v4, v4, v6

    .line 16
    .line 17
    if-eqz v4, :cond_2

    .line 18
    .line 19
    iget v4, p0, Lf2/n;->m:F

    .line 20
    .line 21
    cmpg-float v5, p1, v4

    .line 22
    .line 23
    if-gez v5, :cond_1

    .line 24
    .line 25
    move p1, v0

    .line 26
    :cond_1
    cmpl-float v5, p1, v4

    .line 27
    .line 28
    if-lez v5, :cond_2

    .line 29
    .line 30
    float-to-double v8, p1

    .line 31
    cmpg-double v5, v8, v6

    .line 32
    .line 33
    if-gez v5, :cond_2

    .line 34
    .line 35
    sub-float/2addr p1, v4

    .line 36
    mul-float/2addr p1, v3

    .line 37
    invoke-static {p1, v2}, Ljava/lang/Math;->min(FF)F

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    :cond_2
    :goto_0
    iget-object v3, p0, Lf2/n;->f:Lf2/r;

    .line 42
    .line 43
    iget-object v3, v3, Lf2/r;->a:LX1/c;

    .line 44
    .line 45
    iget-object p0, p0, Lf2/n;->u:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    const/high16 v4, 0x7fc00000    # Float.NaN

    .line 52
    .line 53
    :cond_3
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-eqz v5, :cond_5

    .line 58
    .line 59
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    check-cast v5, Lf2/r;

    .line 64
    .line 65
    iget-object v6, v5, Lf2/r;->a:LX1/c;

    .line 66
    .line 67
    if-eqz v6, :cond_3

    .line 68
    .line 69
    iget v7, v5, Lf2/r;->c:F

    .line 70
    .line 71
    cmpg-float v8, v7, p1

    .line 72
    .line 73
    if-gez v8, :cond_4

    .line 74
    .line 75
    move-object v3, v6

    .line 76
    move v0, v7

    .line 77
    goto :goto_1

    .line 78
    :cond_4
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    if-eqz v6, :cond_3

    .line 83
    .line 84
    iget v4, v5, Lf2/r;->c:F

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_5
    if-eqz v3, :cond_8

    .line 88
    .line 89
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    if-eqz p0, :cond_6

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_6
    move v2, v4

    .line 97
    :goto_2
    sub-float/2addr p1, v0

    .line 98
    sub-float/2addr v2, v0

    .line 99
    div-float/2addr p1, v2

    .line 100
    float-to-double p0, p1

    .line 101
    invoke-virtual {v3, p0, p1}, LX1/c;->a(D)D

    .line 102
    .line 103
    .line 104
    move-result-wide v4

    .line 105
    double-to-float v4, v4

    .line 106
    mul-float/2addr v4, v2

    .line 107
    add-float/2addr v4, v0

    .line 108
    if-eqz p2, :cond_7

    .line 109
    .line 110
    invoke-virtual {v3, p0, p1}, LX1/c;->b(D)D

    .line 111
    .line 112
    .line 113
    move-result-wide p0

    .line 114
    double-to-float p0, p0

    .line 115
    aput p0, p2, v1

    .line 116
    .line 117
    :cond_7
    return v4

    .line 118
    :cond_8
    return p1
.end method

.method public final b(D[F[F)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v3, p4

    .line 6
    .line 7
    const/4 v4, 0x4

    .line 8
    new-array v5, v4, [D

    .line 9
    .line 10
    new-array v6, v4, [D

    .line 11
    .line 12
    iget-object v7, v0, Lf2/n;->j:[LX1/b;

    .line 13
    .line 14
    const/4 v8, 0x0

    .line 15
    aget-object v7, v7, v8

    .line 16
    .line 17
    invoke-virtual {v7, v1, v2, v5}, LX1/b;->c(D[D)V

    .line 18
    .line 19
    .line 20
    iget-object v7, v0, Lf2/n;->j:[LX1/b;

    .line 21
    .line 22
    aget-object v7, v7, v8

    .line 23
    .line 24
    invoke-virtual {v7, v1, v2, v6}, LX1/b;->e(D[D)V

    .line 25
    .line 26
    .line 27
    const/4 v7, 0x0

    .line 28
    invoke-static {v3, v7}, Ljava/util/Arrays;->fill([FF)V

    .line 29
    .line 30
    .line 31
    iget-object v9, v0, Lf2/n;->o:[I

    .line 32
    .line 33
    iget-object v0, v0, Lf2/n;->f:Lf2/r;

    .line 34
    .line 35
    iget v10, v0, Lf2/r;->e:F

    .line 36
    .line 37
    iget v11, v0, Lf2/r;->f:F

    .line 38
    .line 39
    iget v12, v0, Lf2/r;->g:F

    .line 40
    .line 41
    iget v13, v0, Lf2/r;->h:F

    .line 42
    .line 43
    move v15, v7

    .line 44
    move/from16 v16, v15

    .line 45
    .line 46
    move/from16 v17, v16

    .line 47
    .line 48
    move/from16 v18, v17

    .line 49
    .line 50
    move v14, v8

    .line 51
    move/from16 v19, v14

    .line 52
    .line 53
    :goto_0
    array-length v8, v9

    .line 54
    if-ge v14, v8, :cond_4

    .line 55
    .line 56
    move-object v8, v5

    .line 57
    aget-wide v4, v8, v14

    .line 58
    .line 59
    double-to-float v4, v4

    .line 60
    move v5, v4

    .line 61
    aget-wide v3, v6, v14

    .line 62
    .line 63
    double-to-float v3, v3

    .line 64
    aget v4, v9, v14

    .line 65
    .line 66
    move/from16 v22, v3

    .line 67
    .line 68
    const/4 v3, 0x1

    .line 69
    if-eq v4, v3, :cond_3

    .line 70
    .line 71
    const/4 v3, 0x2

    .line 72
    if-eq v4, v3, :cond_2

    .line 73
    .line 74
    const/4 v3, 0x3

    .line 75
    if-eq v4, v3, :cond_1

    .line 76
    .line 77
    const/4 v3, 0x4

    .line 78
    if-eq v4, v3, :cond_0

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_0
    move v13, v5

    .line 82
    move/from16 v18, v22

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_1
    const/4 v3, 0x4

    .line 86
    move v12, v5

    .line 87
    move/from16 v16, v22

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    const/4 v3, 0x4

    .line 91
    move v11, v5

    .line 92
    move/from16 v7, v22

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    const/4 v3, 0x4

    .line 96
    move v10, v5

    .line 97
    move/from16 v15, v22

    .line 98
    .line 99
    :goto_1
    add-int/lit8 v14, v14, 0x1

    .line 100
    .line 101
    move v4, v3

    .line 102
    move-object v5, v8

    .line 103
    move-object/from16 v3, p4

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_4
    const/high16 v3, 0x40000000    # 2.0f

    .line 107
    .line 108
    div-float v16, v16, v3

    .line 109
    .line 110
    add-float v16, v16, v15

    .line 111
    .line 112
    div-float v18, v18, v3

    .line 113
    .line 114
    add-float v18, v18, v7

    .line 115
    .line 116
    iget-object v0, v0, Lf2/r;->y:Lf2/n;

    .line 117
    .line 118
    if-eqz v0, :cond_5

    .line 119
    .line 120
    const/4 v4, 0x2

    .line 121
    new-array v5, v4, [F

    .line 122
    .line 123
    new-array v4, v4, [F

    .line 124
    .line 125
    invoke-virtual {v0, v1, v2, v5, v4}, Lf2/n;->b(D[F[F)V

    .line 126
    .line 127
    .line 128
    aget v0, v5, v19

    .line 129
    .line 130
    const/4 v1, 0x1

    .line 131
    aget v2, v5, v1

    .line 132
    .line 133
    aget v5, v4, v19

    .line 134
    .line 135
    aget v4, v4, v1

    .line 136
    .line 137
    float-to-double v0, v0

    .line 138
    float-to-double v8, v10

    .line 139
    float-to-double v10, v11

    .line 140
    invoke-static {v10, v11}, Ljava/lang/Math;->sin(D)D

    .line 141
    .line 142
    .line 143
    move-result-wide v20

    .line 144
    mul-double v20, v20, v8

    .line 145
    .line 146
    add-double v20, v20, v0

    .line 147
    .line 148
    div-float v0, v12, v3

    .line 149
    .line 150
    float-to-double v0, v0

    .line 151
    sub-double v0, v20, v0

    .line 152
    .line 153
    double-to-float v0, v0

    .line 154
    float-to-double v1, v2

    .line 155
    invoke-static {v10, v11}, Ljava/lang/Math;->cos(D)D

    .line 156
    .line 157
    .line 158
    move-result-wide v20

    .line 159
    mul-double v20, v20, v8

    .line 160
    .line 161
    sub-double v1, v1, v20

    .line 162
    .line 163
    div-float v6, v13, v3

    .line 164
    .line 165
    float-to-double v8, v6

    .line 166
    sub-double/2addr v1, v8

    .line 167
    double-to-float v1, v1

    .line 168
    float-to-double v5, v5

    .line 169
    float-to-double v8, v15

    .line 170
    invoke-static {v10, v11}, Ljava/lang/Math;->sin(D)D

    .line 171
    .line 172
    .line 173
    move-result-wide v14

    .line 174
    mul-double/2addr v14, v8

    .line 175
    add-double/2addr v14, v5

    .line 176
    invoke-static {v10, v11}, Ljava/lang/Math;->cos(D)D

    .line 177
    .line 178
    .line 179
    move-result-wide v5

    .line 180
    move v2, v3

    .line 181
    move/from16 p1, v4

    .line 182
    .line 183
    float-to-double v3, v7

    .line 184
    mul-double/2addr v5, v3

    .line 185
    add-double/2addr v5, v14

    .line 186
    double-to-float v5, v5

    .line 187
    move/from16 v6, p1

    .line 188
    .line 189
    float-to-double v6, v6

    .line 190
    invoke-static {v10, v11}, Ljava/lang/Math;->cos(D)D

    .line 191
    .line 192
    .line 193
    move-result-wide v14

    .line 194
    mul-double/2addr v14, v8

    .line 195
    sub-double/2addr v6, v14

    .line 196
    invoke-static {v10, v11}, Ljava/lang/Math;->sin(D)D

    .line 197
    .line 198
    .line 199
    move-result-wide v8

    .line 200
    mul-double/2addr v8, v3

    .line 201
    add-double/2addr v8, v6

    .line 202
    double-to-float v3, v8

    .line 203
    move v10, v0

    .line 204
    move v11, v1

    .line 205
    move/from16 v18, v3

    .line 206
    .line 207
    move/from16 v16, v5

    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_5
    move v2, v3

    .line 211
    :goto_2
    div-float/2addr v12, v2

    .line 212
    add-float/2addr v12, v10

    .line 213
    add-float v12, v12, v17

    .line 214
    .line 215
    aput v12, p3, v19

    .line 216
    .line 217
    div-float/2addr v13, v2

    .line 218
    add-float/2addr v13, v11

    .line 219
    add-float v13, v13, v17

    .line 220
    .line 221
    const/4 v1, 0x1

    .line 222
    aput v13, p3, v1

    .line 223
    .line 224
    aput v16, p4, v19

    .line 225
    .line 226
    aput v18, p4, v1

    .line 227
    .line 228
    return-void
.end method

.method public final c()F
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    new-array v7, v1, [F

    .line 5
    .line 6
    const/16 v1, 0x63

    .line 7
    .line 8
    int-to-float v1, v1

    .line 9
    const/high16 v9, 0x3f800000    # 1.0f

    .line 10
    .line 11
    div-float v1, v9, v1

    .line 12
    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    move-wide v12, v2

    .line 16
    move-wide v14, v12

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_0
    const/16 v4, 0x64

    .line 20
    .line 21
    if-ge v2, v4, :cond_6

    .line 22
    .line 23
    int-to-float v4, v2

    .line 24
    mul-float/2addr v4, v1

    .line 25
    float-to-double v5, v4

    .line 26
    iget-object v8, v0, Lf2/n;->f:Lf2/r;

    .line 27
    .line 28
    iget-object v8, v8, Lf2/r;->a:LX1/c;

    .line 29
    .line 30
    iget-object v9, v0, Lf2/n;->u:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v9}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v9

    .line 36
    const/high16 v16, 0x7fc00000    # Float.NaN

    .line 37
    .line 38
    const/16 v17, 0x0

    .line 39
    .line 40
    :goto_1
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v18

    .line 44
    if-eqz v18, :cond_2

    .line 45
    .line 46
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v18

    .line 50
    move-object/from16 v10, v18

    .line 51
    .line 52
    check-cast v10, Lf2/r;

    .line 53
    .line 54
    const/16 v18, 0x0

    .line 55
    .line 56
    iget-object v11, v10, Lf2/r;->a:LX1/c;

    .line 57
    .line 58
    move/from16 v19, v1

    .line 59
    .line 60
    if-eqz v11, :cond_1

    .line 61
    .line 62
    iget v1, v10, Lf2/r;->c:F

    .line 63
    .line 64
    cmpg-float v20, v1, v4

    .line 65
    .line 66
    if-gez v20, :cond_0

    .line 67
    .line 68
    move/from16 v17, v1

    .line 69
    .line 70
    move-object v8, v11

    .line 71
    goto :goto_2

    .line 72
    :cond_0
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->isNaN(F)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_1

    .line 77
    .line 78
    iget v1, v10, Lf2/r;->c:F

    .line 79
    .line 80
    move/from16 v16, v1

    .line 81
    .line 82
    :cond_1
    :goto_2
    move/from16 v1, v19

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    move/from16 v19, v1

    .line 86
    .line 87
    const/16 v18, 0x0

    .line 88
    .line 89
    if-eqz v8, :cond_4

    .line 90
    .line 91
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->isNaN(F)Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_3

    .line 96
    .line 97
    const/high16 v16, 0x3f800000    # 1.0f

    .line 98
    .line 99
    :cond_3
    sub-float v4, v4, v17

    .line 100
    .line 101
    sub-float v16, v16, v17

    .line 102
    .line 103
    div-float v4, v4, v16

    .line 104
    .line 105
    float-to-double v4, v4

    .line 106
    invoke-virtual {v8, v4, v5}, LX1/c;->a(D)D

    .line 107
    .line 108
    .line 109
    move-result-wide v4

    .line 110
    double-to-float v1, v4

    .line 111
    mul-float v1, v1, v16

    .line 112
    .line 113
    add-float v1, v1, v17

    .line 114
    .line 115
    float-to-double v5, v1

    .line 116
    :cond_4
    iget-object v1, v0, Lf2/n;->j:[LX1/b;

    .line 117
    .line 118
    aget-object v1, v1, v18

    .line 119
    .line 120
    iget-object v4, v0, Lf2/n;->p:[D

    .line 121
    .line 122
    invoke-virtual {v1, v5, v6, v4}, LX1/b;->c(D[D)V

    .line 123
    .line 124
    .line 125
    move v10, v3

    .line 126
    move-wide v3, v5

    .line 127
    iget-object v5, v0, Lf2/n;->o:[I

    .line 128
    .line 129
    iget-object v6, v0, Lf2/n;->p:[D

    .line 130
    .line 131
    const/4 v8, 0x0

    .line 132
    move v11, v2

    .line 133
    iget-object v2, v0, Lf2/n;->f:Lf2/r;

    .line 134
    .line 135
    invoke-virtual/range {v2 .. v8}, Lf2/r;->g(D[I[D[FI)V

    .line 136
    .line 137
    .line 138
    const/4 v1, 0x1

    .line 139
    if-lez v11, :cond_5

    .line 140
    .line 141
    float-to-double v2, v10

    .line 142
    aget v4, v7, v1

    .line 143
    .line 144
    float-to-double v4, v4

    .line 145
    sub-double/2addr v14, v4

    .line 146
    aget v4, v7, v18

    .line 147
    .line 148
    float-to-double v4, v4

    .line 149
    sub-double/2addr v12, v4

    .line 150
    invoke-static {v14, v15, v12, v13}, Ljava/lang/Math;->hypot(DD)D

    .line 151
    .line 152
    .line 153
    move-result-wide v4

    .line 154
    add-double/2addr v4, v2

    .line 155
    double-to-float v3, v4

    .line 156
    goto :goto_3

    .line 157
    :cond_5
    move v3, v10

    .line 158
    :goto_3
    aget v2, v7, v18

    .line 159
    .line 160
    float-to-double v12, v2

    .line 161
    aget v1, v7, v1

    .line 162
    .line 163
    float-to-double v14, v1

    .line 164
    add-int/lit8 v2, v11, 0x1

    .line 165
    .line 166
    move/from16 v1, v19

    .line 167
    .line 168
    const/high16 v9, 0x3f800000    # 1.0f

    .line 169
    .line 170
    goto/16 :goto_0

    .line 171
    .line 172
    :cond_6
    move v10, v3

    .line 173
    return v10
.end method

.method public final d(FJLM0/k;Landroid/view/View;)Z
    .locals 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p5

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    move/from16 v2, p1

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Lf2/n;->a(F[F)F

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    iget v3, v0, Lf2/n;->E:I

    .line 13
    .line 14
    const/high16 v8, 0x3f800000    # 1.0f

    .line 15
    .line 16
    const/4 v9, -0x1

    .line 17
    if-eq v3, v9, :cond_3

    .line 18
    .line 19
    int-to-float v3, v3

    .line 20
    div-float v3, v8, v3

    .line 21
    .line 22
    div-float v4, v2, v3

    .line 23
    .line 24
    float-to-double v4, v4

    .line 25
    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    double-to-float v4, v4

    .line 30
    mul-float/2addr v4, v3

    .line 31
    rem-float/2addr v2, v3

    .line 32
    div-float/2addr v2, v3

    .line 33
    iget v5, v0, Lf2/n;->F:F

    .line 34
    .line 35
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    if-nez v5, :cond_0

    .line 40
    .line 41
    iget v5, v0, Lf2/n;->F:F

    .line 42
    .line 43
    add-float/2addr v2, v5

    .line 44
    rem-float/2addr v2, v8

    .line 45
    :cond_0
    iget-object v5, v0, Lf2/n;->G:Landroid/view/animation/Interpolator;

    .line 46
    .line 47
    if-eqz v5, :cond_1

    .line 48
    .line 49
    invoke-interface {v5, v2}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    float-to-double v10, v2

    .line 55
    const-wide/high16 v12, 0x3fe0000000000000L    # 0.5

    .line 56
    .line 57
    cmpl-double v2, v10, v12

    .line 58
    .line 59
    if-lez v2, :cond_2

    .line 60
    .line 61
    move v2, v8

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const/4 v2, 0x0

    .line 64
    :goto_0
    mul-float/2addr v2, v3

    .line 65
    add-float/2addr v2, v4

    .line 66
    :cond_3
    iget-object v3, v0, Lf2/n;->y:Ljava/util/HashMap;

    .line 67
    .line 68
    if-eqz v3, :cond_4

    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    if-eqz v4, :cond_4

    .line 83
    .line 84
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    check-cast v4, Le2/d;

    .line 89
    .line 90
    invoke-virtual {v4, v6, v2}, Le2/d;->d(Landroid/view/View;F)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_4
    iget-object v3, v0, Lf2/n;->x:Ljava/util/HashMap;

    .line 95
    .line 96
    const/4 v10, 0x0

    .line 97
    if-eqz v3, :cond_7

    .line 98
    .line 99
    invoke-virtual {v3}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    move-object v12, v1

    .line 108
    move v13, v10

    .line 109
    :goto_2
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-eqz v1, :cond_6

    .line 114
    .line 115
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Le2/e;

    .line 120
    .line 121
    instance-of v3, v1, Le2/e$d;

    .line 122
    .line 123
    if-eqz v3, :cond_5

    .line 124
    .line 125
    move-object v12, v1

    .line 126
    check-cast v12, Le2/e$d;

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_5
    move-wide/from16 v3, p2

    .line 130
    .line 131
    move-object/from16 v5, p4

    .line 132
    .line 133
    invoke-virtual/range {v1 .. v6}, Le2/e;->e(FJLM0/k;Landroid/view/View;)Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    or-int/2addr v13, v1

    .line 138
    goto :goto_2

    .line 139
    :cond_6
    move-object v1, v12

    .line 140
    goto :goto_3

    .line 141
    :cond_7
    move v13, v10

    .line 142
    :goto_3
    iget-object v3, v0, Lf2/n;->j:[LX1/b;

    .line 143
    .line 144
    iget-object v11, v0, Lf2/n;->f:Lf2/r;

    .line 145
    .line 146
    if-eqz v3, :cond_27

    .line 147
    .line 148
    aget-object v3, v3, v10

    .line 149
    .line 150
    float-to-double v14, v2

    .line 151
    const/high16 p1, 0x3f000000    # 0.5f

    .line 152
    .line 153
    iget-object v5, v0, Lf2/n;->p:[D

    .line 154
    .line 155
    invoke-virtual {v3, v14, v15, v5}, LX1/b;->c(D[D)V

    .line 156
    .line 157
    .line 158
    iget-object v3, v0, Lf2/n;->j:[LX1/b;

    .line 159
    .line 160
    aget-object v3, v3, v10

    .line 161
    .line 162
    iget-object v5, v0, Lf2/n;->q:[D

    .line 163
    .line 164
    invoke-virtual {v3, v14, v15, v5}, LX1/b;->e(D[D)V

    .line 165
    .line 166
    .line 167
    iget-object v3, v0, Lf2/n;->k:LX1/a;

    .line 168
    .line 169
    if-eqz v3, :cond_8

    .line 170
    .line 171
    iget-object v5, v0, Lf2/n;->p:[D

    .line 172
    .line 173
    move/from16 v16, v8

    .line 174
    .line 175
    array-length v8, v5

    .line 176
    if-lez v8, :cond_9

    .line 177
    .line 178
    invoke-virtual {v3, v14, v15, v5}, LX1/a;->c(D[D)V

    .line 179
    .line 180
    .line 181
    iget-object v3, v0, Lf2/n;->k:LX1/a;

    .line 182
    .line 183
    iget-object v5, v0, Lf2/n;->q:[D

    .line 184
    .line 185
    invoke-virtual {v3, v14, v15, v5}, LX1/a;->e(D[D)V

    .line 186
    .line 187
    .line 188
    goto :goto_4

    .line 189
    :cond_8
    move/from16 v16, v8

    .line 190
    .line 191
    :cond_9
    :goto_4
    iget-boolean v3, v0, Lf2/n;->H:Z

    .line 192
    .line 193
    if-nez v3, :cond_1d

    .line 194
    .line 195
    iget-object v3, v0, Lf2/n;->o:[I

    .line 196
    .line 197
    iget-object v8, v0, Lf2/n;->p:[D

    .line 198
    .line 199
    const/high16 v17, 0x40000000    # 2.0f

    .line 200
    .line 201
    iget-object v5, v0, Lf2/n;->q:[D

    .line 202
    .line 203
    iget-boolean v9, v0, Lf2/n;->d:Z

    .line 204
    .line 205
    move/from16 v18, v10

    .line 206
    .line 207
    iget v10, v11, Lf2/r;->e:F

    .line 208
    .line 209
    iget v4, v11, Lf2/r;->f:F

    .line 210
    .line 211
    iget v7, v11, Lf2/r;->g:F

    .line 212
    .line 213
    const/16 v20, 0x1

    .line 214
    .line 215
    iget v12, v11, Lf2/r;->h:F

    .line 216
    .line 217
    move-object/from16 v21, v1

    .line 218
    .line 219
    array-length v1, v3

    .line 220
    if-eqz v1, :cond_a

    .line 221
    .line 222
    iget-object v1, v11, Lf2/r;->M:[D

    .line 223
    .line 224
    array-length v1, v1

    .line 225
    move/from16 v22, v4

    .line 226
    .line 227
    array-length v4, v3

    .line 228
    add-int/lit8 v4, v4, -0x1

    .line 229
    .line 230
    aget v4, v3, v4

    .line 231
    .line 232
    if-gt v1, v4, :cond_b

    .line 233
    .line 234
    array-length v1, v3

    .line 235
    add-int/lit8 v1, v1, -0x1

    .line 236
    .line 237
    aget v1, v3, v1

    .line 238
    .line 239
    add-int/lit8 v1, v1, 0x1

    .line 240
    .line 241
    new-array v4, v1, [D

    .line 242
    .line 243
    iput-object v4, v11, Lf2/r;->M:[D

    .line 244
    .line 245
    new-array v1, v1, [D

    .line 246
    .line 247
    iput-object v1, v11, Lf2/r;->Q:[D

    .line 248
    .line 249
    goto :goto_5

    .line 250
    :cond_a
    move/from16 v22, v4

    .line 251
    .line 252
    :cond_b
    :goto_5
    iget-object v1, v11, Lf2/r;->M:[D

    .line 253
    .line 254
    move/from16 v23, v7

    .line 255
    .line 256
    move-object v4, v8

    .line 257
    const-wide/high16 v7, 0x7ff8000000000000L    # Double.NaN

    .line 258
    .line 259
    invoke-static {v1, v7, v8}, Ljava/util/Arrays;->fill([DD)V

    .line 260
    .line 261
    .line 262
    move/from16 v1, v18

    .line 263
    .line 264
    :goto_6
    array-length v7, v3

    .line 265
    if-ge v1, v7, :cond_c

    .line 266
    .line 267
    iget-object v7, v11, Lf2/r;->M:[D

    .line 268
    .line 269
    aget v8, v3, v1

    .line 270
    .line 271
    aget-wide v24, v4, v1

    .line 272
    .line 273
    aput-wide v24, v7, v8

    .line 274
    .line 275
    iget-object v7, v11, Lf2/r;->Q:[D

    .line 276
    .line 277
    aget-wide v24, v5, v1

    .line 278
    .line 279
    aput-wide v24, v7, v8

    .line 280
    .line 281
    add-int/lit8 v1, v1, 0x1

    .line 282
    .line 283
    goto :goto_6

    .line 284
    :cond_c
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 285
    .line 286
    move/from16 v25, v9

    .line 287
    .line 288
    move/from16 v3, v18

    .line 289
    .line 290
    move/from16 v4, v22

    .line 291
    .line 292
    move/from16 v22, v23

    .line 293
    .line 294
    const/4 v7, 0x0

    .line 295
    const/4 v8, 0x0

    .line 296
    const/16 v23, 0x0

    .line 297
    .line 298
    const/16 v24, 0x0

    .line 299
    .line 300
    :goto_7
    iget-object v9, v11, Lf2/r;->M:[D

    .line 301
    .line 302
    move/from16 v26, v12

    .line 303
    .line 304
    array-length v12, v9

    .line 305
    move-object/from16 v27, v9

    .line 306
    .line 307
    if-ge v3, v12, :cond_14

    .line 308
    .line 309
    aget-wide v27, v27, v3

    .line 310
    .line 311
    invoke-static/range {v27 .. v28}, Ljava/lang/Double;->isNaN(D)Z

    .line 312
    .line 313
    .line 314
    move-result v12

    .line 315
    if-eqz v12, :cond_d

    .line 316
    .line 317
    move v12, v10

    .line 318
    goto :goto_a

    .line 319
    :cond_d
    iget-object v12, v11, Lf2/r;->M:[D

    .line 320
    .line 321
    aget-wide v27, v12, v3

    .line 322
    .line 323
    invoke-static/range {v27 .. v28}, Ljava/lang/Double;->isNaN(D)Z

    .line 324
    .line 325
    .line 326
    move-result v12

    .line 327
    const-wide/16 v27, 0x0

    .line 328
    .line 329
    if-eqz v12, :cond_e

    .line 330
    .line 331
    :goto_8
    move v12, v10

    .line 332
    move-wide/from16 v9, v27

    .line 333
    .line 334
    goto :goto_9

    .line 335
    :cond_e
    iget-object v12, v11, Lf2/r;->M:[D

    .line 336
    .line 337
    aget-wide v29, v12, v3

    .line 338
    .line 339
    add-double v27, v29, v27

    .line 340
    .line 341
    goto :goto_8

    .line 342
    :goto_9
    double-to-float v9, v9

    .line 343
    iget-object v10, v11, Lf2/r;->Q:[D

    .line 344
    .line 345
    move/from16 v27, v9

    .line 346
    .line 347
    aget-wide v9, v10, v3

    .line 348
    .line 349
    double-to-float v9, v9

    .line 350
    move/from16 v10, v20

    .line 351
    .line 352
    if-eq v3, v10, :cond_13

    .line 353
    .line 354
    const/4 v10, 0x2

    .line 355
    if-eq v3, v10, :cond_12

    .line 356
    .line 357
    const/4 v10, 0x3

    .line 358
    if-eq v3, v10, :cond_11

    .line 359
    .line 360
    const/4 v10, 0x4

    .line 361
    if-eq v3, v10, :cond_10

    .line 362
    .line 363
    const/4 v9, 0x5

    .line 364
    if-eq v3, v9, :cond_f

    .line 365
    .line 366
    :goto_a
    move v10, v12

    .line 367
    move/from16 v12, v26

    .line 368
    .line 369
    goto :goto_b

    .line 370
    :cond_f
    move v10, v12

    .line 371
    move/from16 v12, v26

    .line 372
    .line 373
    move/from16 v1, v27

    .line 374
    .line 375
    goto :goto_b

    .line 376
    :cond_10
    move/from16 v24, v9

    .line 377
    .line 378
    move v10, v12

    .line 379
    move/from16 v12, v27

    .line 380
    .line 381
    goto :goto_b

    .line 382
    :cond_11
    move/from16 v23, v9

    .line 383
    .line 384
    move v10, v12

    .line 385
    move/from16 v12, v26

    .line 386
    .line 387
    move/from16 v22, v27

    .line 388
    .line 389
    goto :goto_b

    .line 390
    :cond_12
    move v7, v9

    .line 391
    move v10, v12

    .line 392
    move/from16 v12, v26

    .line 393
    .line 394
    move/from16 v4, v27

    .line 395
    .line 396
    goto :goto_b

    .line 397
    :cond_13
    move v8, v9

    .line 398
    move/from16 v12, v26

    .line 399
    .line 400
    move/from16 v10, v27

    .line 401
    .line 402
    :goto_b
    add-int/lit8 v3, v3, 0x1

    .line 403
    .line 404
    const/16 v20, 0x1

    .line 405
    .line 406
    goto :goto_7

    .line 407
    :cond_14
    move v12, v10

    .line 408
    iget-object v3, v11, Lf2/r;->y:Lf2/n;

    .line 409
    .line 410
    if-eqz v3, :cond_17

    .line 411
    .line 412
    const/4 v10, 0x2

    .line 413
    new-array v9, v10, [F

    .line 414
    .line 415
    move/from16 v27, v12

    .line 416
    .line 417
    new-array v12, v10, [F

    .line 418
    .line 419
    invoke-virtual {v3, v14, v15, v9, v12}, Lf2/n;->b(D[F[F)V

    .line 420
    .line 421
    .line 422
    aget v3, v9, v18

    .line 423
    .line 424
    const/16 v20, 0x1

    .line 425
    .line 426
    aget v9, v9, v20

    .line 427
    .line 428
    aget v10, v12, v18

    .line 429
    .line 430
    aget v12, v12, v20

    .line 431
    .line 432
    move/from16 v28, v13

    .line 433
    .line 434
    move-wide/from16 v30, v14

    .line 435
    .line 436
    float-to-double v13, v3

    .line 437
    move-wide/from16 v23, v13

    .line 438
    .line 439
    move/from16 v3, v27

    .line 440
    .line 441
    float-to-double v13, v3

    .line 442
    float-to-double v3, v4

    .line 443
    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    .line 444
    .line 445
    .line 446
    move-result-wide v32

    .line 447
    mul-double v32, v32, v13

    .line 448
    .line 449
    add-double v32, v32, v23

    .line 450
    .line 451
    div-float v15, v22, v17

    .line 452
    .line 453
    move-wide/from16 v23, v3

    .line 454
    .line 455
    float-to-double v3, v15

    .line 456
    sub-double v3, v32, v3

    .line 457
    .line 458
    double-to-float v3, v3

    .line 459
    move v15, v3

    .line 460
    float-to-double v3, v9

    .line 461
    invoke-static/range {v23 .. v24}, Ljava/lang/Math;->cos(D)D

    .line 462
    .line 463
    .line 464
    move-result-wide v32

    .line 465
    mul-double v32, v32, v13

    .line 466
    .line 467
    sub-double v3, v3, v32

    .line 468
    .line 469
    div-float v9, v26, v17

    .line 470
    .line 471
    move-wide/from16 v32, v3

    .line 472
    .line 473
    float-to-double v3, v9

    .line 474
    sub-double v3, v32, v3

    .line 475
    .line 476
    double-to-float v4, v3

    .line 477
    float-to-double v9, v10

    .line 478
    move/from16 v27, v4

    .line 479
    .line 480
    float-to-double v3, v8

    .line 481
    invoke-static/range {v23 .. v24}, Ljava/lang/Math;->sin(D)D

    .line 482
    .line 483
    .line 484
    move-result-wide v32

    .line 485
    mul-double v32, v32, v3

    .line 486
    .line 487
    add-double v32, v32, v9

    .line 488
    .line 489
    invoke-static/range {v23 .. v24}, Ljava/lang/Math;->cos(D)D

    .line 490
    .line 491
    .line 492
    move-result-wide v8

    .line 493
    mul-double/2addr v8, v13

    .line 494
    move-wide/from16 v34, v3

    .line 495
    .line 496
    float-to-double v3, v7

    .line 497
    mul-double/2addr v8, v3

    .line 498
    add-double v8, v8, v32

    .line 499
    .line 500
    double-to-float v7, v8

    .line 501
    float-to-double v8, v12

    .line 502
    invoke-static/range {v23 .. v24}, Ljava/lang/Math;->cos(D)D

    .line 503
    .line 504
    .line 505
    move-result-wide v32

    .line 506
    mul-double v32, v32, v34

    .line 507
    .line 508
    sub-double v8, v8, v32

    .line 509
    .line 510
    invoke-static/range {v23 .. v24}, Ljava/lang/Math;->sin(D)D

    .line 511
    .line 512
    .line 513
    move-result-wide v23

    .line 514
    mul-double v23, v23, v13

    .line 515
    .line 516
    mul-double v23, v23, v3

    .line 517
    .line 518
    add-double v3, v23, v8

    .line 519
    .line 520
    double-to-float v3, v3

    .line 521
    array-length v4, v5

    .line 522
    const/4 v10, 0x2

    .line 523
    if-lt v4, v10, :cond_15

    .line 524
    .line 525
    float-to-double v8, v7

    .line 526
    aput-wide v8, v5, v18

    .line 527
    .line 528
    float-to-double v8, v3

    .line 529
    const/16 v20, 0x1

    .line 530
    .line 531
    aput-wide v8, v5, v20

    .line 532
    .line 533
    :cond_15
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 534
    .line 535
    .line 536
    move-result v4

    .line 537
    if-nez v4, :cond_16

    .line 538
    .line 539
    float-to-double v4, v1

    .line 540
    float-to-double v8, v3

    .line 541
    float-to-double v12, v7

    .line 542
    invoke-static {v8, v9, v12, v13}, Ljava/lang/Math;->atan2(DD)D

    .line 543
    .line 544
    .line 545
    move-result-wide v7

    .line 546
    invoke-static {v7, v8}, Ljava/lang/Math;->toDegrees(D)D

    .line 547
    .line 548
    .line 549
    move-result-wide v7

    .line 550
    add-double/2addr v7, v4

    .line 551
    double-to-float v1, v7

    .line 552
    invoke-virtual {v6, v1}, Landroid/view/View;->setRotation(F)V

    .line 553
    .line 554
    .line 555
    :cond_16
    move v10, v15

    .line 556
    move/from16 v4, v27

    .line 557
    .line 558
    goto :goto_c

    .line 559
    :cond_17
    move v3, v12

    .line 560
    move/from16 v28, v13

    .line 561
    .line 562
    move-wide/from16 v30, v14

    .line 563
    .line 564
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 565
    .line 566
    .line 567
    move-result v5

    .line 568
    if-nez v5, :cond_18

    .line 569
    .line 570
    div-float v23, v23, v17

    .line 571
    .line 572
    add-float v5, v23, v8

    .line 573
    .line 574
    div-float v24, v24, v17

    .line 575
    .line 576
    add-float v7, v24, v7

    .line 577
    .line 578
    const/4 v8, 0x0

    .line 579
    float-to-double v9, v8

    .line 580
    float-to-double v12, v1

    .line 581
    float-to-double v7, v7

    .line 582
    float-to-double v14, v5

    .line 583
    invoke-static {v7, v8, v14, v15}, Ljava/lang/Math;->atan2(DD)D

    .line 584
    .line 585
    .line 586
    move-result-wide v7

    .line 587
    invoke-static {v7, v8}, Ljava/lang/Math;->toDegrees(D)D

    .line 588
    .line 589
    .line 590
    move-result-wide v7

    .line 591
    add-double/2addr v7, v12

    .line 592
    add-double/2addr v7, v9

    .line 593
    double-to-float v1, v7

    .line 594
    invoke-virtual {v6, v1}, Landroid/view/View;->setRotation(F)V

    .line 595
    .line 596
    .line 597
    :cond_18
    move v10, v3

    .line 598
    :goto_c
    instance-of v1, v6, Lf2/c;

    .line 599
    .line 600
    if-eqz v1, :cond_19

    .line 601
    .line 602
    move-object v1, v6

    .line 603
    check-cast v1, Lf2/c;

    .line 604
    .line 605
    invoke-interface {v1}, Lf2/c;->a()V

    .line 606
    .line 607
    .line 608
    :goto_d
    move/from16 v1, v18

    .line 609
    .line 610
    goto :goto_f

    .line 611
    :cond_19
    add-float v10, v10, p1

    .line 612
    .line 613
    float-to-int v1, v10

    .line 614
    add-float v4, v4, p1

    .line 615
    .line 616
    float-to-int v3, v4

    .line 617
    add-float v10, v10, v22

    .line 618
    .line 619
    float-to-int v5, v10

    .line 620
    add-float v4, v4, v26

    .line 621
    .line 622
    float-to-int v4, v4

    .line 623
    sub-int v7, v5, v1

    .line 624
    .line 625
    sub-int v8, v4, v3

    .line 626
    .line 627
    invoke-virtual {v6}, Landroid/view/View;->getMeasuredWidth()I

    .line 628
    .line 629
    .line 630
    move-result v9

    .line 631
    if-ne v7, v9, :cond_1b

    .line 632
    .line 633
    invoke-virtual {v6}, Landroid/view/View;->getMeasuredHeight()I

    .line 634
    .line 635
    .line 636
    move-result v9

    .line 637
    if-eq v8, v9, :cond_1a

    .line 638
    .line 639
    goto :goto_e

    .line 640
    :cond_1a
    if-eqz v25, :cond_1c

    .line 641
    .line 642
    :cond_1b
    :goto_e
    const/high16 v9, 0x40000000    # 2.0f

    .line 643
    .line 644
    invoke-static {v7, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 645
    .line 646
    .line 647
    move-result v7

    .line 648
    invoke-static {v8, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 649
    .line 650
    .line 651
    move-result v8

    .line 652
    invoke-virtual {v6, v7, v8}, Landroid/view/View;->measure(II)V

    .line 653
    .line 654
    .line 655
    :cond_1c
    invoke-virtual {v6, v1, v3, v5, v4}, Landroid/view/View;->layout(IIII)V

    .line 656
    .line 657
    .line 658
    goto :goto_d

    .line 659
    :goto_f
    iput-boolean v1, v0, Lf2/n;->d:Z

    .line 660
    .line 661
    goto :goto_10

    .line 662
    :cond_1d
    move-object/from16 v21, v1

    .line 663
    .line 664
    move/from16 v28, v13

    .line 665
    .line 666
    move-wide/from16 v30, v14

    .line 667
    .line 668
    const/high16 v17, 0x40000000    # 2.0f

    .line 669
    .line 670
    :goto_10
    iget v1, v0, Lf2/n;->C:I

    .line 671
    .line 672
    const/4 v3, -0x1

    .line 673
    if-eq v1, v3, :cond_1f

    .line 674
    .line 675
    iget-object v1, v0, Lf2/n;->D:Landroid/view/View;

    .line 676
    .line 677
    if-nez v1, :cond_1e

    .line 678
    .line 679
    invoke-virtual {v6}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 680
    .line 681
    .line 682
    move-result-object v1

    .line 683
    check-cast v1, Landroid/view/View;

    .line 684
    .line 685
    iget v3, v0, Lf2/n;->C:I

    .line 686
    .line 687
    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 688
    .line 689
    .line 690
    move-result-object v1

    .line 691
    iput-object v1, v0, Lf2/n;->D:Landroid/view/View;

    .line 692
    .line 693
    :cond_1e
    iget-object v1, v0, Lf2/n;->D:Landroid/view/View;

    .line 694
    .line 695
    if-eqz v1, :cond_1f

    .line 696
    .line 697
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 698
    .line 699
    .line 700
    move-result v1

    .line 701
    iget-object v3, v0, Lf2/n;->D:Landroid/view/View;

    .line 702
    .line 703
    invoke-virtual {v3}, Landroid/view/View;->getBottom()I

    .line 704
    .line 705
    .line 706
    move-result v3

    .line 707
    add-int/2addr v3, v1

    .line 708
    int-to-float v1, v3

    .line 709
    div-float v1, v1, v17

    .line 710
    .line 711
    iget-object v3, v0, Lf2/n;->D:Landroid/view/View;

    .line 712
    .line 713
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 714
    .line 715
    .line 716
    move-result v3

    .line 717
    iget-object v4, v0, Lf2/n;->D:Landroid/view/View;

    .line 718
    .line 719
    invoke-virtual {v4}, Landroid/view/View;->getRight()I

    .line 720
    .line 721
    .line 722
    move-result v4

    .line 723
    add-int/2addr v4, v3

    .line 724
    int-to-float v3, v4

    .line 725
    div-float v3, v3, v17

    .line 726
    .line 727
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 728
    .line 729
    .line 730
    move-result v4

    .line 731
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 732
    .line 733
    .line 734
    move-result v5

    .line 735
    sub-int/2addr v4, v5

    .line 736
    if-lez v4, :cond_1f

    .line 737
    .line 738
    invoke-virtual {v6}, Landroid/view/View;->getBottom()I

    .line 739
    .line 740
    .line 741
    move-result v4

    .line 742
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 743
    .line 744
    .line 745
    move-result v5

    .line 746
    sub-int/2addr v4, v5

    .line 747
    if-lez v4, :cond_1f

    .line 748
    .line 749
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 750
    .line 751
    .line 752
    move-result v4

    .line 753
    int-to-float v4, v4

    .line 754
    sub-float/2addr v3, v4

    .line 755
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 756
    .line 757
    .line 758
    move-result v4

    .line 759
    int-to-float v4, v4

    .line 760
    sub-float/2addr v1, v4

    .line 761
    invoke-virtual {v6, v3}, Landroid/view/View;->setPivotX(F)V

    .line 762
    .line 763
    .line 764
    invoke-virtual {v6, v1}, Landroid/view/View;->setPivotY(F)V

    .line 765
    .line 766
    .line 767
    :cond_1f
    iget-object v1, v0, Lf2/n;->y:Ljava/util/HashMap;

    .line 768
    .line 769
    if-eqz v1, :cond_21

    .line 770
    .line 771
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 772
    .line 773
    .line 774
    move-result-object v1

    .line 775
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 776
    .line 777
    .line 778
    move-result-object v1

    .line 779
    :cond_20
    :goto_11
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 780
    .line 781
    .line 782
    move-result v3

    .line 783
    if-eqz v3, :cond_21

    .line 784
    .line 785
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 786
    .line 787
    .line 788
    move-result-object v3

    .line 789
    check-cast v3, LX1/j;

    .line 790
    .line 791
    instance-of v4, v3, Le2/d$d;

    .line 792
    .line 793
    if-eqz v4, :cond_20

    .line 794
    .line 795
    iget-object v4, v0, Lf2/n;->q:[D

    .line 796
    .line 797
    array-length v5, v4

    .line 798
    const/4 v10, 0x1

    .line 799
    if-le v5, v10, :cond_20

    .line 800
    .line 801
    check-cast v3, Le2/d$d;

    .line 802
    .line 803
    const/16 v18, 0x0

    .line 804
    .line 805
    aget-wide v7, v4, v18

    .line 806
    .line 807
    aget-wide v4, v4, v10

    .line 808
    .line 809
    invoke-virtual {v3, v2}, LX1/j;->a(F)F

    .line 810
    .line 811
    .line 812
    move-result v3

    .line 813
    invoke-static {v4, v5, v7, v8}, Ljava/lang/Math;->atan2(DD)D

    .line 814
    .line 815
    .line 816
    move-result-wide v4

    .line 817
    invoke-static {v4, v5}, Ljava/lang/Math;->toDegrees(D)D

    .line 818
    .line 819
    .line 820
    move-result-wide v4

    .line 821
    double-to-float v4, v4

    .line 822
    add-float/2addr v3, v4

    .line 823
    invoke-virtual {v6, v3}, Landroid/view/View;->setRotation(F)V

    .line 824
    .line 825
    .line 826
    goto :goto_11

    .line 827
    :cond_21
    if-eqz v21, :cond_22

    .line 828
    .line 829
    iget-object v1, v0, Lf2/n;->q:[D

    .line 830
    .line 831
    const/16 v18, 0x0

    .line 832
    .line 833
    aget-wide v7, v1, v18

    .line 834
    .line 835
    const/16 v20, 0x1

    .line 836
    .line 837
    aget-wide v9, v1, v20

    .line 838
    .line 839
    move-wide/from16 v3, p2

    .line 840
    .line 841
    move-object/from16 v5, p4

    .line 842
    .line 843
    move-object/from16 v1, v21

    .line 844
    .line 845
    invoke-virtual/range {v1 .. v6}, Le2/e;->d(FJLM0/k;Landroid/view/View;)F

    .line 846
    .line 847
    .line 848
    move-result v3

    .line 849
    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->atan2(DD)D

    .line 850
    .line 851
    .line 852
    move-result-wide v4

    .line 853
    invoke-static {v4, v5}, Ljava/lang/Math;->toDegrees(D)D

    .line 854
    .line 855
    .line 856
    move-result-wide v4

    .line 857
    double-to-float v4, v4

    .line 858
    add-float/2addr v3, v4

    .line 859
    invoke-virtual {v6, v3}, Landroid/view/View;->setRotation(F)V

    .line 860
    .line 861
    .line 862
    iget-boolean v1, v1, LX1/o;->h:Z

    .line 863
    .line 864
    or-int v13, v28, v1

    .line 865
    .line 866
    goto :goto_12

    .line 867
    :cond_22
    move/from16 v13, v28

    .line 868
    .line 869
    :goto_12
    const/4 v10, 0x1

    .line 870
    :goto_13
    iget-object v1, v0, Lf2/n;->j:[LX1/b;

    .line 871
    .line 872
    array-length v3, v1

    .line 873
    if-ge v10, v3, :cond_23

    .line 874
    .line 875
    aget-object v1, v1, v10

    .line 876
    .line 877
    iget-object v3, v0, Lf2/n;->t:[F

    .line 878
    .line 879
    move-wide/from16 v4, v30

    .line 880
    .line 881
    invoke-virtual {v1, v4, v5, v3}, LX1/b;->d(D[F)V

    .line 882
    .line 883
    .line 884
    iget-object v1, v11, Lf2/r;->H:Ljava/util/LinkedHashMap;

    .line 885
    .line 886
    iget-object v7, v0, Lf2/n;->r:[Ljava/lang/String;

    .line 887
    .line 888
    add-int/lit8 v8, v10, -0x1

    .line 889
    .line 890
    aget-object v7, v7, v8

    .line 891
    .line 892
    invoke-virtual {v1, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 893
    .line 894
    .line 895
    move-result-object v1

    .line 896
    check-cast v1, Landroidx/constraintlayout/widget/a;

    .line 897
    .line 898
    invoke-static {v1, v6, v3}, Le2/a;->b(Landroidx/constraintlayout/widget/a;Landroid/view/View;[F)V

    .line 899
    .line 900
    .line 901
    add-int/lit8 v10, v10, 0x1

    .line 902
    .line 903
    goto :goto_13

    .line 904
    :cond_23
    iget-object v1, v0, Lf2/n;->h:Lf2/l;

    .line 905
    .line 906
    iget v3, v1, Lf2/l;->b:I

    .line 907
    .line 908
    if-nez v3, :cond_26

    .line 909
    .line 910
    const/16 v19, 0x0

    .line 911
    .line 912
    cmpg-float v3, v2, v19

    .line 913
    .line 914
    if-gtz v3, :cond_24

    .line 915
    .line 916
    iget v1, v1, Lf2/l;->c:I

    .line 917
    .line 918
    invoke-virtual {v6, v1}, Landroid/view/View;->setVisibility(I)V

    .line 919
    .line 920
    .line 921
    goto :goto_14

    .line 922
    :cond_24
    cmpl-float v3, v2, v16

    .line 923
    .line 924
    iget-object v4, v0, Lf2/n;->i:Lf2/l;

    .line 925
    .line 926
    if-ltz v3, :cond_25

    .line 927
    .line 928
    iget v1, v4, Lf2/l;->c:I

    .line 929
    .line 930
    invoke-virtual {v6, v1}, Landroid/view/View;->setVisibility(I)V

    .line 931
    .line 932
    .line 933
    goto :goto_14

    .line 934
    :cond_25
    iget v3, v4, Lf2/l;->c:I

    .line 935
    .line 936
    iget v1, v1, Lf2/l;->c:I

    .line 937
    .line 938
    if-eq v3, v1, :cond_26

    .line 939
    .line 940
    const/4 v1, 0x0

    .line 941
    invoke-virtual {v6, v1}, Landroid/view/View;->setVisibility(I)V

    .line 942
    .line 943
    .line 944
    :cond_26
    :goto_14
    iget-object v1, v0, Lf2/n;->A:[Lf2/k;

    .line 945
    .line 946
    if-eqz v1, :cond_2a

    .line 947
    .line 948
    const/4 v1, 0x0

    .line 949
    :goto_15
    iget-object v3, v0, Lf2/n;->A:[Lf2/k;

    .line 950
    .line 951
    array-length v4, v3

    .line 952
    if-ge v1, v4, :cond_2a

    .line 953
    .line 954
    aget-object v3, v3, v1

    .line 955
    .line 956
    invoke-virtual {v3, v6, v2}, Lf2/k;->g(Landroid/view/View;F)V

    .line 957
    .line 958
    .line 959
    add-int/lit8 v1, v1, 0x1

    .line 960
    .line 961
    goto :goto_15

    .line 962
    :cond_27
    move/from16 v28, v13

    .line 963
    .line 964
    const/high16 p1, 0x3f000000    # 0.5f

    .line 965
    .line 966
    iget v1, v11, Lf2/r;->e:F

    .line 967
    .line 968
    iget-object v3, v0, Lf2/n;->g:Lf2/r;

    .line 969
    .line 970
    iget v4, v3, Lf2/r;->e:F

    .line 971
    .line 972
    invoke-static {v4, v1, v2, v1}, LI6/P;->a(FFFF)F

    .line 973
    .line 974
    .line 975
    move-result v1

    .line 976
    iget v4, v11, Lf2/r;->f:F

    .line 977
    .line 978
    iget v5, v3, Lf2/r;->f:F

    .line 979
    .line 980
    invoke-static {v5, v4, v2, v4}, LI6/P;->a(FFFF)F

    .line 981
    .line 982
    .line 983
    move-result v4

    .line 984
    iget v5, v11, Lf2/r;->g:F

    .line 985
    .line 986
    iget v7, v3, Lf2/r;->g:F

    .line 987
    .line 988
    invoke-static {v7, v5, v2, v5}, LI6/P;->a(FFFF)F

    .line 989
    .line 990
    .line 991
    move-result v8

    .line 992
    iget v9, v11, Lf2/r;->h:F

    .line 993
    .line 994
    iget v3, v3, Lf2/r;->h:F

    .line 995
    .line 996
    invoke-static {v3, v9, v2, v9}, LI6/P;->a(FFFF)F

    .line 997
    .line 998
    .line 999
    move-result v10

    .line 1000
    add-float v1, v1, p1

    .line 1001
    .line 1002
    float-to-int v11, v1

    .line 1003
    add-float v4, v4, p1

    .line 1004
    .line 1005
    float-to-int v12, v4

    .line 1006
    add-float/2addr v1, v8

    .line 1007
    float-to-int v1, v1

    .line 1008
    add-float/2addr v4, v10

    .line 1009
    float-to-int v4, v4

    .line 1010
    sub-int v8, v1, v11

    .line 1011
    .line 1012
    sub-int v10, v4, v12

    .line 1013
    .line 1014
    cmpl-float v5, v7, v5

    .line 1015
    .line 1016
    if-nez v5, :cond_28

    .line 1017
    .line 1018
    cmpl-float v3, v3, v9

    .line 1019
    .line 1020
    if-nez v3, :cond_28

    .line 1021
    .line 1022
    iget-boolean v3, v0, Lf2/n;->d:Z

    .line 1023
    .line 1024
    if-eqz v3, :cond_29

    .line 1025
    .line 1026
    :cond_28
    const/high16 v9, 0x40000000    # 2.0f

    .line 1027
    .line 1028
    invoke-static {v8, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 1029
    .line 1030
    .line 1031
    move-result v3

    .line 1032
    invoke-static {v10, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 1033
    .line 1034
    .line 1035
    move-result v5

    .line 1036
    invoke-virtual {v6, v3, v5}, Landroid/view/View;->measure(II)V

    .line 1037
    .line 1038
    .line 1039
    const/4 v3, 0x0

    .line 1040
    iput-boolean v3, v0, Lf2/n;->d:Z

    .line 1041
    .line 1042
    :cond_29
    invoke-virtual {v6, v11, v12, v1, v4}, Landroid/view/View;->layout(IIII)V

    .line 1043
    .line 1044
    .line 1045
    move/from16 v13, v28

    .line 1046
    .line 1047
    :cond_2a
    iget-object v1, v0, Lf2/n;->z:Ljava/util/HashMap;

    .line 1048
    .line 1049
    if-eqz v1, :cond_2c

    .line 1050
    .line 1051
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v1

    .line 1055
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v1

    .line 1059
    :goto_16
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1060
    .line 1061
    .line 1062
    move-result v3

    .line 1063
    if-eqz v3, :cond_2c

    .line 1064
    .line 1065
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v3

    .line 1069
    check-cast v3, Le2/c;

    .line 1070
    .line 1071
    instance-of v4, v3, Le2/c$d;

    .line 1072
    .line 1073
    if-eqz v4, :cond_2b

    .line 1074
    .line 1075
    check-cast v3, Le2/c$d;

    .line 1076
    .line 1077
    iget-object v4, v0, Lf2/n;->q:[D

    .line 1078
    .line 1079
    const/16 v18, 0x0

    .line 1080
    .line 1081
    aget-wide v7, v4, v18

    .line 1082
    .line 1083
    const/16 v20, 0x1

    .line 1084
    .line 1085
    aget-wide v4, v4, v20

    .line 1086
    .line 1087
    invoke-virtual {v3, v2}, LX1/e;->a(F)F

    .line 1088
    .line 1089
    .line 1090
    move-result v3

    .line 1091
    invoke-static {v4, v5, v7, v8}, Ljava/lang/Math;->atan2(DD)D

    .line 1092
    .line 1093
    .line 1094
    move-result-wide v4

    .line 1095
    invoke-static {v4, v5}, Ljava/lang/Math;->toDegrees(D)D

    .line 1096
    .line 1097
    .line 1098
    move-result-wide v4

    .line 1099
    double-to-float v4, v4

    .line 1100
    add-float/2addr v3, v4

    .line 1101
    invoke-virtual {v6, v3}, Landroid/view/View;->setRotation(F)V

    .line 1102
    .line 1103
    .line 1104
    goto :goto_16

    .line 1105
    :cond_2b
    const/16 v18, 0x0

    .line 1106
    .line 1107
    const/16 v20, 0x1

    .line 1108
    .line 1109
    invoke-virtual {v3, v6, v2}, Le2/c;->d(Landroid/view/View;F)V

    .line 1110
    .line 1111
    .line 1112
    goto :goto_16

    .line 1113
    :cond_2c
    return v13
.end method

.method public final e(Lf2/r;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lf2/n;->b:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getX()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    float-to-int v0, v0

    .line 8
    int-to-float v0, v0

    .line 9
    iget-object v1, p0, Lf2/n;->b:Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/view/View;->getY()F

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    float-to-int v1, v1

    .line 16
    int-to-float v1, v1

    .line 17
    iget-object v2, p0, Lf2/n;->b:Landroid/view/View;

    .line 18
    .line 19
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    int-to-float v2, v2

    .line 24
    iget-object p0, p0, Lf2/n;->b:Landroid/view/View;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    int-to-float p0, p0

    .line 31
    invoke-virtual {p1, v0, v1, v2, p0}, Lf2/r;->n(FFFF)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final g(II)V
    .locals 52

    move-object/from16 v0, p0

    .line 1
    const-string v4, "translationZ"

    const-string v5, "translationY"

    const-string v6, "translationX"

    const-string v7, "scaleY"

    const-string v8, "scaleX"

    const-string v9, "rotationY"

    const-string v10, "rotationX"

    const-string v11, "progress"

    const-string v12, "transitionPathRotate"

    const-string v13, "rotation"

    const-string v14, "elevation"

    const-string v15, "alpha"

    const/16 v16, 0x4

    const/16 v17, 0x3

    const/16 v18, 0x5

    new-instance v20, Ljava/util/HashSet;

    invoke-direct/range {v20 .. v20}, Ljava/util/HashSet;-><init>()V

    .line 2
    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 3
    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 4
    new-instance v3, Ljava/util/HashSet;

    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    move-object/from16 v23, v2

    .line 5
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    move-object/from16 v24, v2

    .line 6
    iget v2, v0, Lf2/n;->B:I

    move-object/from16 v25, v3

    iget-object v3, v0, Lf2/n;->f:Lf2/r;

    move-object/from16 v26, v4

    const/4 v4, -0x1

    if-eq v2, v4, :cond_0

    .line 7
    iput v2, v3, Lf2/r;->k:I

    .line 8
    :cond_0
    iget-object v2, v0, Lf2/n;->h:Lf2/l;

    iget v4, v2, Lf2/l;->a:F

    move-object/from16 v27, v3

    .line 9
    iget-object v3, v0, Lf2/n;->i:Lf2/l;

    iget v0, v3, Lf2/l;->a:F

    invoke-static {v4, v0}, Lf2/l;->g(FF)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 10
    invoke-virtual {v1, v15}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 11
    :cond_1
    iget v0, v2, Lf2/l;->d:F

    iget v4, v3, Lf2/l;->d:F

    invoke-static {v0, v4}, Lf2/l;->g(FF)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 12
    invoke-virtual {v1, v14}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 13
    :cond_2
    iget v0, v2, Lf2/l;->c:I

    iget v4, v3, Lf2/l;->c:I

    if-eq v0, v4, :cond_4

    move/from16 v28, v0

    iget v0, v2, Lf2/l;->b:I

    if-nez v0, :cond_4

    if-eqz v28, :cond_3

    if-nez v4, :cond_4

    .line 14
    :cond_3
    invoke-virtual {v1, v15}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 15
    :cond_4
    iget v0, v2, Lf2/l;->e:F

    iget v4, v3, Lf2/l;->e:F

    invoke-static {v0, v4}, Lf2/l;->g(FF)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 16
    invoke-virtual {v1, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 17
    :cond_5
    iget v0, v2, Lf2/l;->L:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_6

    iget v0, v3, Lf2/l;->L:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_7

    .line 18
    :cond_6
    invoke-virtual {v1, v12}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 19
    :cond_7
    iget v0, v2, Lf2/l;->M:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_8

    iget v0, v3, Lf2/l;->M:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_9

    .line 20
    :cond_8
    invoke-virtual {v1, v11}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 21
    :cond_9
    iget v0, v2, Lf2/l;->f:F

    iget v4, v3, Lf2/l;->f:F

    invoke-static {v0, v4}, Lf2/l;->g(FF)Z

    move-result v0

    if-eqz v0, :cond_a

    .line 22
    invoke-virtual {v1, v10}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 23
    :cond_a
    iget v0, v2, Lf2/l;->g:F

    iget v4, v3, Lf2/l;->g:F

    invoke-static {v0, v4}, Lf2/l;->g(FF)Z

    move-result v0

    if-eqz v0, :cond_b

    .line 24
    invoke-virtual {v1, v9}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 25
    :cond_b
    iget v0, v2, Lf2/l;->k:F

    iget v4, v3, Lf2/l;->k:F

    invoke-static {v0, v4}, Lf2/l;->g(FF)Z

    move-result v0

    if-eqz v0, :cond_c

    .line 26
    const-string v0, "transformPivotX"

    invoke-virtual {v1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 27
    :cond_c
    iget v0, v2, Lf2/l;->l:F

    iget v4, v3, Lf2/l;->l:F

    invoke-static {v0, v4}, Lf2/l;->g(FF)Z

    move-result v0

    if-eqz v0, :cond_d

    .line 28
    const-string v0, "transformPivotY"

    invoke-virtual {v1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 29
    :cond_d
    iget v0, v2, Lf2/l;->h:F

    iget v4, v3, Lf2/l;->h:F

    invoke-static {v0, v4}, Lf2/l;->g(FF)Z

    move-result v0

    if-eqz v0, :cond_e

    .line 30
    invoke-virtual {v1, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 31
    :cond_e
    iget v0, v2, Lf2/l;->j:F

    iget v4, v3, Lf2/l;->j:F

    invoke-static {v0, v4}, Lf2/l;->g(FF)Z

    move-result v0

    if-eqz v0, :cond_f

    .line 32
    invoke-virtual {v1, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 33
    :cond_f
    iget v0, v2, Lf2/l;->x:F

    iget v4, v3, Lf2/l;->x:F

    invoke-static {v0, v4}, Lf2/l;->g(FF)Z

    move-result v0

    if-eqz v0, :cond_10

    .line 34
    invoke-virtual {v1, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 35
    :cond_10
    iget v0, v2, Lf2/l;->y:F

    iget v4, v3, Lf2/l;->y:F

    invoke-static {v0, v4}, Lf2/l;->g(FF)Z

    move-result v0

    if-eqz v0, :cond_11

    .line 36
    invoke-virtual {v1, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 37
    :cond_11
    iget v0, v2, Lf2/l;->H:F

    iget v4, v3, Lf2/l;->H:F

    invoke-static {v0, v4}, Lf2/l;->g(FF)Z

    move-result v0

    if-eqz v0, :cond_12

    move-object/from16 v0, v26

    .line 38
    invoke-virtual {v1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :goto_0
    move-object/from16 v4, p0

    move-object/from16 v26, v3

    goto :goto_1

    :cond_12
    move-object/from16 v0, v26

    goto :goto_0

    .line 39
    :goto_1
    iget-object v3, v4, Lf2/n;->w:Ljava/util/ArrayList;

    move-object/from16 v28, v3

    iget-object v3, v4, Lf2/n;->g:Lf2/r;

    move-object/from16 v29, v2

    iget-object v2, v4, Lf2/n;->u:Ljava/util/ArrayList;

    move-object/from16 v30, v10

    if-eqz v28, :cond_35

    .line 40
    invoke-virtual/range {v28 .. v28}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v32

    const/16 v33, 0x0

    :goto_2
    invoke-interface/range {v32 .. v32}, Ljava/util/Iterator;->hasNext()Z

    move-result v34

    if-eqz v34, :cond_34

    invoke-interface/range {v32 .. v32}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v34

    move-object/from16 v10, v34

    check-cast v10, Lf2/d;

    move-object/from16 v34, v9

    .line 41
    instance-of v9, v10, Lf2/h;

    if-eqz v9, :cond_2f

    .line 42
    check-cast v10, Lf2/h;

    .line 43
    new-instance v9, Lf2/r;

    .line 44
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    move-object/from16 v35, v6

    const/4 v6, 0x0

    .line 45
    iput v6, v9, Lf2/r;->b:I

    const/high16 v6, 0x7fc00000    # Float.NaN

    .line 46
    iput v6, v9, Lf2/r;->j:F

    const/4 v6, -0x1

    .line 47
    iput v6, v9, Lf2/r;->k:I

    .line 48
    iput v6, v9, Lf2/r;->l:I

    const/high16 v6, 0x7fc00000    # Float.NaN

    .line 49
    iput v6, v9, Lf2/r;->x:F

    const/4 v6, 0x0

    .line 50
    iput-object v6, v9, Lf2/r;->y:Lf2/n;

    .line 51
    new-instance v6, Ljava/util/LinkedHashMap;

    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v6, v9, Lf2/r;->H:Ljava/util/LinkedHashMap;

    const/4 v6, 0x0

    .line 52
    iput v6, v9, Lf2/r;->L:I

    move-object/from16 v36, v5

    const/16 v6, 0x12

    .line 53
    new-array v5, v6, [D

    iput-object v5, v9, Lf2/r;->M:[D

    .line 54
    new-array v5, v6, [D

    iput-object v5, v9, Lf2/r;->Q:[D

    move-object/from16 v5, v27

    .line 55
    iget v6, v5, Lf2/r;->l:I

    const/high16 v27, 0x42c80000    # 100.0f

    move-object/from16 v37, v0

    const/4 v0, -0x1

    if-eq v6, v0, :cond_1d

    .line 56
    iget v0, v10, Lf2/d;->a:I

    int-to-float v0, v0

    div-float v0, v0, v27

    .line 57
    iput v0, v9, Lf2/r;->c:F

    .line 58
    iget v6, v10, Lf2/h;->h:I

    iput v6, v9, Lf2/r;->b:I

    .line 59
    iget v6, v10, Lf2/h;->o:I

    iput v6, v9, Lf2/r;->L:I

    .line 60
    iget v6, v10, Lf2/h;->i:F

    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v6

    if-eqz v6, :cond_13

    move v6, v0

    :goto_3
    move-object/from16 v38, v11

    goto :goto_4

    :cond_13
    iget v6, v10, Lf2/h;->i:F

    goto :goto_3

    .line 61
    :goto_4
    iget v11, v10, Lf2/h;->j:F

    invoke-static {v11}, Ljava/lang/Float;->isNaN(F)Z

    move-result v11

    if-eqz v11, :cond_14

    move v11, v0

    :goto_5
    move-object/from16 v39, v8

    goto :goto_6

    :cond_14
    iget v11, v10, Lf2/h;->j:F

    goto :goto_5

    .line 62
    :goto_6
    iget v8, v3, Lf2/r;->g:F

    move/from16 v27, v8

    iget v8, v5, Lf2/r;->g:F

    sub-float v27, v27, v8

    move/from16 v40, v8

    .line 63
    iget v8, v3, Lf2/r;->h:F

    move/from16 v41, v8

    iget v8, v5, Lf2/r;->h:F

    sub-float v41, v41, v8

    move/from16 v42, v8

    .line 64
    iget v8, v9, Lf2/r;->c:F

    iput v8, v9, Lf2/r;->d:F

    mul-float v27, v27, v6

    add-float v8, v27, v40

    float-to-int v8, v8

    int-to-float v8, v8

    .line 65
    iput v8, v9, Lf2/r;->g:F

    mul-float v41, v41, v11

    add-float v8, v41, v42

    float-to-int v8, v8

    int-to-float v8, v8

    .line 66
    iput v8, v9, Lf2/r;->h:F

    .line 67
    iget v8, v10, Lf2/h;->o:I

    move-object/from16 v40, v7

    const/4 v7, 0x1

    if-eq v8, v7, :cond_1a

    const/4 v7, 0x2

    if-eq v8, v7, :cond_17

    .line 68
    iget v6, v10, Lf2/h;->k:F

    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v6

    if-eqz v6, :cond_15

    move v6, v0

    goto :goto_7

    :cond_15
    iget v6, v10, Lf2/h;->k:F

    :goto_7
    iget v7, v3, Lf2/r;->e:F

    iget v8, v5, Lf2/r;->e:F

    invoke-static {v7, v8, v6, v8}, LI6/P;->a(FFFF)F

    move-result v6

    iput v6, v9, Lf2/r;->e:F

    .line 69
    iget v6, v10, Lf2/h;->l:F

    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v6

    if-eqz v6, :cond_16

    goto :goto_8

    :cond_16
    iget v0, v10, Lf2/h;->l:F

    :goto_8
    iget v6, v3, Lf2/r;->f:F

    iget v7, v5, Lf2/r;->f:F

    invoke-static {v6, v7, v0, v7}, LI6/P;->a(FFFF)F

    move-result v0

    iput v0, v9, Lf2/r;->f:F

    goto :goto_d

    .line 70
    :cond_17
    iget v7, v10, Lf2/h;->k:F

    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    move-result v7

    if-eqz v7, :cond_18

    iget v6, v3, Lf2/r;->e:F

    iget v7, v5, Lf2/r;->e:F

    invoke-static {v6, v7, v0, v7}, LI6/P;->a(FFFF)F

    move-result v6

    goto :goto_9

    :cond_18
    iget v7, v10, Lf2/h;->k:F

    invoke-static {v11, v6}, Ljava/lang/Math;->min(FF)F

    move-result v6

    mul-float/2addr v6, v7

    :goto_9
    iput v6, v9, Lf2/r;->e:F

    .line 71
    iget v6, v10, Lf2/h;->l:F

    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v6

    if-eqz v6, :cond_19

    iget v6, v3, Lf2/r;->f:F

    iget v7, v5, Lf2/r;->f:F

    invoke-static {v6, v7, v0, v7}, LI6/P;->a(FFFF)F

    move-result v0

    goto :goto_a

    :cond_19
    iget v0, v10, Lf2/h;->l:F

    :goto_a
    iput v0, v9, Lf2/r;->f:F

    goto :goto_d

    .line 72
    :cond_1a
    iget v6, v10, Lf2/h;->k:F

    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v6

    if-eqz v6, :cond_1b

    move v6, v0

    goto :goto_b

    :cond_1b
    iget v6, v10, Lf2/h;->k:F

    :goto_b
    iget v7, v3, Lf2/r;->e:F

    iget v8, v5, Lf2/r;->e:F

    invoke-static {v7, v8, v6, v8}, LI6/P;->a(FFFF)F

    move-result v6

    iput v6, v9, Lf2/r;->e:F

    .line 73
    iget v6, v10, Lf2/h;->l:F

    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v6

    if-eqz v6, :cond_1c

    goto :goto_c

    :cond_1c
    iget v0, v10, Lf2/h;->l:F

    :goto_c
    iget v6, v3, Lf2/r;->f:F

    iget v7, v5, Lf2/r;->f:F

    invoke-static {v6, v7, v0, v7}, LI6/P;->a(FFFF)F

    move-result v0

    iput v0, v9, Lf2/r;->f:F

    .line 74
    :goto_d
    iget v0, v5, Lf2/r;->l:I

    iput v0, v9, Lf2/r;->l:I

    .line 75
    iget-object v0, v10, Lf2/h;->f:Ljava/lang/String;

    invoke-static {v0}, LX1/c;->c(Ljava/lang/String;)LX1/c;

    move-result-object v0

    iput-object v0, v9, Lf2/r;->a:LX1/c;

    .line 76
    iget v0, v10, Lf2/h;->g:I

    iput v0, v9, Lf2/r;->k:I

    goto/16 :goto_1e

    :cond_1d
    move-object/from16 v40, v7

    move-object/from16 v39, v8

    move-object/from16 v38, v11

    .line 77
    iget v0, v10, Lf2/h;->o:I

    const/4 v8, 0x1

    if-eq v0, v8, :cond_29

    const/4 v8, 0x2

    if-eq v0, v8, :cond_24

    .line 78
    iget v0, v10, Lf2/d;->a:I

    int-to-float v0, v0

    div-float v0, v0, v27

    .line 79
    iput v0, v9, Lf2/r;->c:F

    .line 80
    iget v8, v10, Lf2/h;->h:I

    iput v8, v9, Lf2/r;->b:I

    .line 81
    iget v8, v10, Lf2/h;->i:F

    invoke-static {v8}, Ljava/lang/Float;->isNaN(F)Z

    move-result v8

    if-eqz v8, :cond_1e

    move v8, v0

    goto :goto_e

    :cond_1e
    iget v8, v10, Lf2/h;->i:F

    .line 82
    :goto_e
    iget v11, v10, Lf2/h;->j:F

    invoke-static {v11}, Ljava/lang/Float;->isNaN(F)Z

    move-result v11

    if-eqz v11, :cond_1f

    move v11, v0

    goto :goto_f

    :cond_1f
    iget v11, v10, Lf2/h;->j:F

    .line 83
    :goto_f
    iget v6, v3, Lf2/r;->g:F

    const/high16 v42, 0x40000000    # 2.0f

    iget v7, v5, Lf2/r;->g:F

    sub-float v27, v6, v7

    move/from16 v43, v0

    .line 84
    iget v0, v3, Lf2/r;->h:F

    move/from16 v44, v0

    iget v0, v5, Lf2/r;->h:F

    sub-float v45, v44, v0

    move/from16 v46, v0

    .line 85
    iget v0, v9, Lf2/r;->c:F

    iput v0, v9, Lf2/r;->d:F

    .line 86
    iget v0, v5, Lf2/r;->e:F

    div-float v47, v7, v42

    add-float v47, v47, v0

    move/from16 v48, v0

    .line 87
    iget v0, v5, Lf2/r;->f:F

    div-float v49, v46, v42

    add-float v49, v49, v0

    move/from16 v50, v0

    .line 88
    iget v0, v3, Lf2/r;->e:F

    div-float v6, v6, v42

    add-float/2addr v6, v0

    .line 89
    iget v0, v3, Lf2/r;->f:F

    div-float v44, v44, v42

    add-float v44, v44, v0

    sub-float v6, v6, v47

    sub-float v44, v44, v49

    mul-float v0, v6, v43

    add-float v0, v0, v48

    mul-float v27, v27, v8

    div-float v8, v27, v42

    sub-float/2addr v0, v8

    float-to-int v0, v0

    int-to-float v0, v0

    .line 90
    iput v0, v9, Lf2/r;->e:F

    mul-float v0, v44, v43

    add-float v0, v0, v50

    mul-float v45, v45, v11

    div-float v11, v45, v42

    sub-float/2addr v0, v11

    float-to-int v0, v0

    int-to-float v0, v0

    .line 91
    iput v0, v9, Lf2/r;->f:F

    add-float v7, v7, v27

    float-to-int v0, v7

    int-to-float v0, v0

    .line 92
    iput v0, v9, Lf2/r;->g:F

    add-float v0, v46, v45

    float-to-int v0, v0

    int-to-float v0, v0

    .line 93
    iput v0, v9, Lf2/r;->h:F

    .line 94
    iget v0, v10, Lf2/h;->k:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_20

    move/from16 v0, v43

    goto :goto_10

    :cond_20
    iget v0, v10, Lf2/h;->k:F

    .line 95
    :goto_10
    iget v7, v10, Lf2/h;->n:F

    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    move-result v7

    if-eqz v7, :cond_21

    const/4 v7, 0x0

    :goto_11
    move/from16 v27, v0

    goto :goto_12

    :cond_21
    iget v7, v10, Lf2/h;->n:F

    goto :goto_11

    .line 96
    :goto_12
    iget v0, v10, Lf2/h;->l:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_22

    move/from16 v42, v43

    goto :goto_13

    :cond_22
    iget v0, v10, Lf2/h;->l:F

    move/from16 v42, v0

    .line 97
    :goto_13
    iget v0, v10, Lf2/h;->m:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_23

    const/16 v41, 0x0

    :goto_14
    const/4 v0, 0x0

    goto :goto_15

    :cond_23
    iget v0, v10, Lf2/h;->m:F

    move/from16 v41, v0

    goto :goto_14

    .line 98
    :goto_15
    iput v0, v9, Lf2/r;->L:I

    .line 99
    iget v0, v5, Lf2/r;->e:F

    mul-float v27, v27, v6

    add-float v27, v27, v0

    mul-float v41, v41, v44

    add-float v41, v41, v27

    sub-float v0, v41, v8

    float-to-int v0, v0

    int-to-float v0, v0

    iput v0, v9, Lf2/r;->e:F

    .line 100
    iget v0, v5, Lf2/r;->f:F

    mul-float/2addr v6, v7

    add-float/2addr v6, v0

    mul-float v44, v44, v42

    add-float v44, v44, v6

    sub-float v0, v44, v11

    float-to-int v0, v0

    int-to-float v0, v0

    iput v0, v9, Lf2/r;->f:F

    .line 101
    iget-object v0, v10, Lf2/h;->f:Ljava/lang/String;

    invoke-static {v0}, LX1/c;->c(Ljava/lang/String;)LX1/c;

    move-result-object v0

    iput-object v0, v9, Lf2/r;->a:LX1/c;

    .line 102
    iget v0, v10, Lf2/h;->g:I

    iput v0, v9, Lf2/r;->k:I

    goto/16 :goto_1e

    :cond_24
    const/high16 v42, 0x40000000    # 2.0f

    .line 103
    iget v0, v10, Lf2/d;->a:I

    int-to-float v0, v0

    div-float v0, v0, v27

    .line 104
    iput v0, v9, Lf2/r;->c:F

    .line 105
    iget v6, v10, Lf2/h;->h:I

    iput v6, v9, Lf2/r;->b:I

    .line 106
    iget v6, v10, Lf2/h;->i:F

    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v6

    if-eqz v6, :cond_25

    move v6, v0

    goto :goto_16

    :cond_25
    iget v6, v10, Lf2/h;->i:F

    .line 107
    :goto_16
    iget v7, v10, Lf2/h;->j:F

    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    move-result v7

    if-eqz v7, :cond_26

    move v7, v0

    goto :goto_17

    :cond_26
    iget v7, v10, Lf2/h;->j:F

    .line 108
    :goto_17
    iget v8, v3, Lf2/r;->g:F

    iget v11, v5, Lf2/r;->g:F

    sub-float v27, v8, v11

    move/from16 v41, v0

    .line 109
    iget v0, v3, Lf2/r;->h:F

    move/from16 v43, v0

    iget v0, v5, Lf2/r;->h:F

    sub-float v44, v43, v0

    move/from16 v45, v0

    .line 110
    iget v0, v9, Lf2/r;->c:F

    iput v0, v9, Lf2/r;->d:F

    .line 111
    iget v0, v5, Lf2/r;->e:F

    div-float v46, v11, v42

    add-float v46, v46, v0

    move/from16 v47, v0

    .line 112
    iget v0, v5, Lf2/r;->f:F

    div-float v48, v45, v42

    add-float v48, v48, v0

    move/from16 v49, v0

    .line 113
    iget v0, v3, Lf2/r;->e:F

    div-float v8, v8, v42

    add-float/2addr v8, v0

    .line 114
    iget v0, v3, Lf2/r;->f:F

    div-float v43, v43, v42

    add-float v43, v43, v0

    sub-float v8, v8, v46

    sub-float v43, v43, v48

    mul-float v8, v8, v41

    add-float v8, v8, v47

    mul-float v27, v27, v6

    div-float v0, v27, v42

    sub-float/2addr v8, v0

    float-to-int v0, v8

    int-to-float v0, v0

    .line 115
    iput v0, v9, Lf2/r;->e:F

    mul-float v43, v43, v41

    add-float v43, v43, v49

    mul-float v44, v44, v7

    div-float v0, v44, v42

    sub-float v0, v43, v0

    float-to-int v0, v0

    int-to-float v0, v0

    .line 116
    iput v0, v9, Lf2/r;->f:F

    add-float v11, v11, v27

    float-to-int v0, v11

    int-to-float v0, v0

    .line 117
    iput v0, v9, Lf2/r;->g:F

    add-float v0, v45, v44

    float-to-int v0, v0

    int-to-float v0, v0

    .line 118
    iput v0, v9, Lf2/r;->h:F

    const/4 v7, 0x2

    .line 119
    iput v7, v9, Lf2/r;->L:I

    .line 120
    iget v0, v10, Lf2/h;->k:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_27

    move/from16 v0, p1

    int-to-float v6, v0

    .line 121
    iget v7, v9, Lf2/r;->g:F

    sub-float/2addr v6, v7

    float-to-int v6, v6

    .line 122
    iget v7, v10, Lf2/h;->k:F

    int-to-float v6, v6

    mul-float/2addr v7, v6

    float-to-int v6, v7

    int-to-float v6, v6

    iput v6, v9, Lf2/r;->e:F

    goto :goto_18

    :cond_27
    move/from16 v0, p1

    .line 123
    :goto_18
    iget v6, v10, Lf2/h;->l:F

    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v6

    if-nez v6, :cond_28

    move/from16 v6, p2

    int-to-float v7, v6

    .line 124
    iget v8, v9, Lf2/r;->h:F

    sub-float/2addr v7, v8

    float-to-int v7, v7

    .line 125
    iget v8, v10, Lf2/h;->l:F

    int-to-float v7, v7

    mul-float/2addr v8, v7

    float-to-int v7, v8

    int-to-float v7, v7

    iput v7, v9, Lf2/r;->f:F

    goto :goto_19

    :cond_28
    move/from16 v6, p2

    .line 126
    :goto_19
    iget v7, v9, Lf2/r;->l:I

    iput v7, v9, Lf2/r;->l:I

    .line 127
    iget-object v7, v10, Lf2/h;->f:Ljava/lang/String;

    invoke-static {v7}, LX1/c;->c(Ljava/lang/String;)LX1/c;

    move-result-object v7

    iput-object v7, v9, Lf2/r;->a:LX1/c;

    .line 128
    iget v7, v10, Lf2/h;->g:I

    iput v7, v9, Lf2/r;->k:I

    goto/16 :goto_1e

    :cond_29
    move/from16 v0, p1

    move/from16 v6, p2

    const/high16 v42, 0x40000000    # 2.0f

    .line 129
    iget v7, v10, Lf2/d;->a:I

    int-to-float v7, v7

    div-float v7, v7, v27

    .line 130
    iput v7, v9, Lf2/r;->c:F

    .line 131
    iget v8, v10, Lf2/h;->h:I

    iput v8, v9, Lf2/r;->b:I

    .line 132
    iget v8, v10, Lf2/h;->i:F

    invoke-static {v8}, Ljava/lang/Float;->isNaN(F)Z

    move-result v8

    if-eqz v8, :cond_2a

    move v8, v7

    goto :goto_1a

    :cond_2a
    iget v8, v10, Lf2/h;->i:F

    .line 133
    :goto_1a
    iget v11, v10, Lf2/h;->j:F

    invoke-static {v11}, Ljava/lang/Float;->isNaN(F)Z

    move-result v11

    if-eqz v11, :cond_2b

    move v11, v7

    goto :goto_1b

    :cond_2b
    iget v11, v10, Lf2/h;->j:F

    .line 134
    :goto_1b
    iget v0, v3, Lf2/r;->g:F

    move/from16 v27, v0

    iget v0, v5, Lf2/r;->g:F

    sub-float v0, v27, v0

    move/from16 v27, v0

    .line 135
    iget v0, v3, Lf2/r;->h:F

    move/from16 v43, v0

    iget v0, v5, Lf2/r;->h:F

    sub-float v0, v43, v0

    move/from16 v43, v0

    .line 136
    iget v0, v9, Lf2/r;->c:F

    iput v0, v9, Lf2/r;->d:F

    .line 137
    iget v0, v10, Lf2/h;->k:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_2c

    goto :goto_1c

    :cond_2c
    iget v7, v10, Lf2/h;->k:F

    .line 138
    :goto_1c
    iget v0, v5, Lf2/r;->e:F

    move/from16 v44, v0

    iget v0, v5, Lf2/r;->g:F

    div-float v45, v0, v42

    add-float v45, v45, v44

    move/from16 v46, v0

    .line 139
    iget v0, v5, Lf2/r;->f:F

    move/from16 v47, v0

    iget v0, v5, Lf2/r;->h:F

    div-float v48, v0, v42

    add-float v48, v48, v47

    move/from16 v49, v0

    .line 140
    iget v0, v3, Lf2/r;->e:F

    move/from16 v50, v0

    iget v0, v3, Lf2/r;->g:F

    div-float v0, v0, v42

    add-float v0, v0, v50

    move/from16 v50, v0

    .line 141
    iget v0, v3, Lf2/r;->f:F

    move/from16 v51, v0

    iget v0, v3, Lf2/r;->h:F

    div-float v0, v0, v42

    add-float v0, v0, v51

    sub-float v45, v50, v45

    sub-float v0, v0, v48

    mul-float v48, v45, v7

    add-float v44, v44, v48

    mul-float v8, v8, v27

    div-float v27, v8, v42

    sub-float v6, v44, v27

    float-to-int v6, v6

    int-to-float v6, v6

    .line 142
    iput v6, v9, Lf2/r;->e:F

    mul-float/2addr v7, v0

    add-float v6, v47, v7

    mul-float v11, v11, v43

    div-float v42, v11, v42

    sub-float v6, v6, v42

    float-to-int v6, v6

    int-to-float v6, v6

    .line 143
    iput v6, v9, Lf2/r;->f:F

    add-float v6, v46, v8

    float-to-int v6, v6

    int-to-float v6, v6

    .line 144
    iput v6, v9, Lf2/r;->g:F

    add-float v6, v49, v11

    float-to-int v6, v6

    int-to-float v6, v6

    .line 145
    iput v6, v9, Lf2/r;->h:F

    .line 146
    iget v6, v10, Lf2/h;->l:F

    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v6

    if-eqz v6, :cond_2d

    const/4 v6, 0x0

    goto :goto_1d

    :cond_2d
    iget v6, v10, Lf2/h;->l:F

    :goto_1d
    neg-float v0, v0

    mul-float/2addr v0, v6

    mul-float v45, v45, v6

    const/4 v8, 0x1

    .line 147
    iput v8, v9, Lf2/r;->L:I

    .line 148
    iget v6, v5, Lf2/r;->e:F

    add-float v6, v6, v48

    sub-float v6, v6, v27

    float-to-int v6, v6

    int-to-float v6, v6

    .line 149
    iget v8, v5, Lf2/r;->f:F

    add-float/2addr v8, v7

    sub-float v8, v8, v42

    float-to-int v7, v8

    int-to-float v7, v7

    add-float/2addr v6, v0

    .line 150
    iput v6, v9, Lf2/r;->e:F

    add-float v7, v7, v45

    .line 151
    iput v7, v9, Lf2/r;->f:F

    .line 152
    iget v0, v9, Lf2/r;->l:I

    iput v0, v9, Lf2/r;->l:I

    .line 153
    iget-object v0, v10, Lf2/h;->f:Ljava/lang/String;

    invoke-static {v0}, LX1/c;->c(Ljava/lang/String;)LX1/c;

    move-result-object v0

    iput-object v0, v9, Lf2/r;->a:LX1/c;

    .line 154
    iget v0, v10, Lf2/h;->g:I

    iput v0, v9, Lf2/r;->k:I

    .line 155
    :goto_1e
    invoke-static {v2, v9}, Ljava/util/Collections;->binarySearch(Ljava/util/List;Ljava/lang/Object;)I

    move-result v0

    neg-int v0, v0

    const/16 v21, 0x1

    add-int/lit8 v0, v0, -0x1

    .line 156
    invoke-virtual {v2, v0, v9}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 157
    iget v0, v10, Lf2/i;->e:I

    const/4 v6, -0x1

    if-eq v0, v6, :cond_2e

    .line 158
    iput v0, v4, Lf2/n;->e:I

    :cond_2e
    move-object/from16 v6, v23

    move-object/from16 v7, v24

    move-object/from16 v0, v25

    goto :goto_20

    :cond_2f
    move-object/from16 v37, v0

    move-object/from16 v36, v5

    move-object/from16 v35, v6

    move-object/from16 v40, v7

    move-object/from16 v39, v8

    move-object/from16 v38, v11

    move-object/from16 v5, v27

    .line 159
    instance-of v0, v10, Lf2/f;

    if-eqz v0, :cond_30

    move-object/from16 v0, v25

    .line 160
    invoke-virtual {v10, v0}, Lf2/d;->d(Ljava/util/HashSet;)V

    move-object/from16 v6, v23

    goto :goto_1f

    :cond_30
    move-object/from16 v0, v25

    .line 161
    instance-of v6, v10, Lf2/j;

    if-eqz v6, :cond_31

    move-object/from16 v6, v23

    .line 162
    invoke-virtual {v10, v6}, Lf2/d;->d(Ljava/util/HashSet;)V

    goto :goto_1f

    :cond_31
    move-object/from16 v6, v23

    .line 163
    instance-of v7, v10, Lf2/k;

    if-eqz v7, :cond_33

    if-nez v33, :cond_32

    .line 164
    new-instance v33, Ljava/util/ArrayList;

    invoke-direct/range {v33 .. v33}, Ljava/util/ArrayList;-><init>()V

    :cond_32
    move-object/from16 v7, v33

    .line 165
    check-cast v10, Lf2/k;

    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v33, v7

    :goto_1f
    move-object/from16 v7, v24

    goto :goto_20

    :cond_33
    move-object/from16 v7, v24

    .line 166
    invoke-virtual {v10, v7}, Lf2/d;->f(Ljava/util/HashMap;)V

    .line 167
    invoke-virtual {v10, v1}, Lf2/d;->d(Ljava/util/HashSet;)V

    :goto_20
    move-object/from16 v25, v0

    move-object/from16 v27, v5

    move-object/from16 v23, v6

    move-object/from16 v24, v7

    move-object/from16 v9, v34

    move-object/from16 v6, v35

    move-object/from16 v5, v36

    move-object/from16 v0, v37

    move-object/from16 v11, v38

    move-object/from16 v8, v39

    move-object/from16 v7, v40

    goto/16 :goto_2

    :cond_34
    move-object/from16 v39, v8

    move-object/from16 v8, v33

    :goto_21
    move-object/from16 v37, v0

    move-object/from16 v36, v5

    move-object/from16 v35, v6

    move-object/from16 v40, v7

    move-object/from16 v34, v9

    move-object/from16 v38, v11

    move-object/from16 v6, v23

    move-object/from16 v7, v24

    move-object/from16 v0, v25

    move-object/from16 v5, v27

    goto :goto_22

    :cond_35
    move-object/from16 v39, v8

    const/4 v8, 0x0

    goto :goto_21

    :goto_22
    if-eqz v8, :cond_36

    const/4 v9, 0x0

    .line 168
    new-array v10, v9, [Lf2/k;

    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v8

    check-cast v8, [Lf2/k;

    iput-object v8, v4, Lf2/n;->A:[Lf2/k;

    .line 169
    :cond_36
    invoke-virtual {v1}, Ljava/util/HashSet;->isEmpty()Z

    move-result v8

    const-string v9, "CUSTOM,"

    const-string v10, ","

    if-nez v8, :cond_51

    .line 170
    new-instance v8, Ljava/util/HashMap;

    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    iput-object v8, v4, Lf2/n;->y:Ljava/util/HashMap;

    .line 171
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_23
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_4c

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    .line 172
    invoke-virtual {v11, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v23

    if-eqz v23, :cond_3a

    move-object/from16 v25, v0

    .line 173
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 174
    invoke-virtual {v11, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v23

    move-object/from16 v24, v2

    const/16 v21, 0x1

    aget-object v2, v23, v21

    .line 175
    invoke-virtual/range {v28 .. v28}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v23

    :goto_24
    invoke-interface/range {v23 .. v23}, Ljava/util/Iterator;->hasNext()Z

    move-result v27

    if-eqz v27, :cond_39

    invoke-interface/range {v23 .. v23}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v27

    move-object/from16 v32, v6

    move-object/from16 v6, v27

    check-cast v6, Lf2/d;

    move-object/from16 p1, v8

    .line 176
    iget-object v8, v6, Lf2/d;->d:Ljava/util/HashMap;

    if-nez v8, :cond_38

    :cond_37
    :goto_25
    move-object/from16 v8, p1

    move-object/from16 v6, v32

    goto :goto_24

    .line 177
    :cond_38
    invoke-virtual {v8, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/constraintlayout/widget/a;

    if-eqz v8, :cond_37

    .line 178
    iget v6, v6, Lf2/d;->a:I

    invoke-virtual {v0, v6, v8}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    goto :goto_25

    :cond_39
    move-object/from16 v32, v6

    move-object/from16 p1, v8

    .line 179
    new-instance v2, Le2/d$b;

    .line 180
    invoke-direct {v2}, Le2/d;-><init>()V

    .line 181
    invoke-virtual {v11, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v6

    const/16 v21, 0x1

    aget-object v6, v6, v21

    .line 182
    iput-object v0, v2, Le2/d$b;->f:Landroid/util/SparseArray;

    move-object/from16 v23, v1

    move-object/from16 v33, v3

    move-object/from16 v27, v5

    move-object/from16 v1, v36

    move-object/from16 v8, v37

    move-object/from16 v6, v38

    move-object/from16 v0, v40

    move-object v3, v2

    move-object/from16 v2, v39

    goto/16 :goto_2c

    :cond_3a
    move-object/from16 v25, v0

    move-object/from16 v24, v2

    move-object/from16 v32, v6

    move-object/from16 p1, v8

    .line 183
    invoke-virtual {v11}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    :goto_26
    move-object/from16 v23, v1

    move-object/from16 v33, v3

    move-object/from16 v27, v5

    move-object/from16 v3, v30

    move-object/from16 v5, v35

    move-object/from16 v1, v36

    move-object/from16 v8, v37

    move-object/from16 v6, v38

    move-object/from16 v2, v39

    move-object/from16 v0, v40

    :goto_27
    const/16 v30, -0x1

    goto/16 :goto_2a

    :sswitch_0
    const-string v0, "waveOffset"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3b

    goto :goto_26

    :cond_3b
    const/16 v0, 0xf

    goto :goto_28

    :sswitch_1
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3c

    goto :goto_26

    :cond_3c
    const/16 v0, 0xe

    goto :goto_28

    :sswitch_2
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3d

    goto :goto_26

    :cond_3d
    const/16 v0, 0xd

    goto :goto_28

    :sswitch_3
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3e

    goto :goto_26

    :cond_3e
    const/16 v0, 0xc

    goto :goto_28

    :sswitch_4
    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3f

    goto :goto_26

    :cond_3f
    const/16 v0, 0xb

    goto :goto_28

    :sswitch_5
    const-string v0, "transformPivotY"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_40

    goto :goto_26

    :cond_40
    const/16 v0, 0xa

    goto :goto_28

    :sswitch_6
    const-string v0, "transformPivotX"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_41

    goto :goto_26

    :cond_41
    const/16 v0, 0x9

    :goto_28
    move-object/from16 v23, v1

    move-object/from16 v33, v3

    move-object/from16 v27, v5

    move-object/from16 v3, v30

    move-object/from16 v5, v35

    move-object/from16 v1, v36

    move-object/from16 v8, v37

    move-object/from16 v6, v38

    move-object/from16 v2, v39

    move/from16 v30, v0

    move-object/from16 v0, v40

    goto/16 :goto_2a

    :sswitch_7
    const-string v0, "waveVariesBy"

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_42

    goto/16 :goto_26

    :cond_42
    move-object/from16 v23, v1

    move-object/from16 v33, v3

    move-object/from16 v27, v5

    move-object/from16 v3, v30

    move-object/from16 v5, v35

    move-object/from16 v1, v36

    move-object/from16 v8, v37

    move-object/from16 v6, v38

    move-object/from16 v2, v39

    move-object/from16 v0, v40

    const/16 v30, 0x8

    goto/16 :goto_2a

    :sswitch_8
    move-object/from16 v0, v40

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    move-object/from16 v23, v1

    move-object/from16 v33, v3

    move-object/from16 v27, v5

    move-object/from16 v3, v30

    move-object/from16 v5, v35

    move-object/from16 v1, v36

    move-object/from16 v8, v37

    move-object/from16 v6, v38

    if-nez v2, :cond_43

    move-object/from16 v2, v39

    goto/16 :goto_27

    :cond_43
    move-object/from16 v2, v39

    const/16 v30, 0x7

    goto/16 :goto_2a

    :sswitch_9
    move-object/from16 v2, v39

    move-object/from16 v0, v40

    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    move-object/from16 v23, v1

    move-object/from16 v33, v3

    move-object/from16 v27, v5

    move-object/from16 v3, v30

    move-object/from16 v5, v35

    move-object/from16 v1, v36

    move-object/from16 v8, v37

    if-nez v6, :cond_44

    move-object/from16 v6, v38

    goto/16 :goto_27

    :cond_44
    move-object/from16 v6, v38

    const/16 v30, 0x6

    goto/16 :goto_2a

    :sswitch_a
    move-object/from16 v6, v38

    move-object/from16 v2, v39

    move-object/from16 v0, v40

    invoke-virtual {v11, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    move-object/from16 v23, v1

    move-object/from16 v33, v3

    move-object/from16 v27, v5

    move-object/from16 v3, v30

    move-object/from16 v5, v35

    move-object/from16 v1, v36

    if-nez v8, :cond_45

    move-object/from16 v8, v37

    goto/16 :goto_27

    :cond_45
    move-object/from16 v8, v37

    move/from16 v30, v18

    goto/16 :goto_2a

    :sswitch_b
    move-object/from16 v8, v37

    move-object/from16 v6, v38

    move-object/from16 v2, v39

    move-object/from16 v0, v40

    invoke-virtual {v11, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v23

    if-nez v23, :cond_46

    move-object/from16 v23, v1

    move-object/from16 v33, v3

    move-object/from16 v27, v5

    move-object/from16 v3, v30

    move-object/from16 v5, v35

    move-object/from16 v1, v36

    goto/16 :goto_27

    :cond_46
    move-object/from16 v23, v1

    move-object/from16 v33, v3

    move-object/from16 v27, v5

    move-object/from16 v3, v30

    move-object/from16 v5, v35

    move-object/from16 v1, v36

    move/from16 v30, v16

    goto/16 :goto_2a

    :sswitch_c
    move-object/from16 v23, v1

    move-object/from16 v1, v36

    move-object/from16 v8, v37

    move-object/from16 v6, v38

    move-object/from16 v2, v39

    move-object/from16 v0, v40

    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v27

    move-object/from16 v33, v3

    if-nez v27, :cond_47

    move-object/from16 v27, v5

    move-object/from16 v3, v30

    move-object/from16 v5, v35

    goto/16 :goto_27

    :cond_47
    move-object/from16 v27, v5

    move-object/from16 v3, v30

    move-object/from16 v5, v35

    move/from16 v30, v17

    goto/16 :goto_2a

    :sswitch_d
    move-object/from16 v23, v1

    move-object/from16 v27, v5

    move-object/from16 v5, v35

    move-object/from16 v1, v36

    move-object/from16 v8, v37

    move-object/from16 v6, v38

    move-object/from16 v2, v39

    move-object/from16 v0, v40

    invoke-virtual {v11, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v33

    if-nez v33, :cond_48

    move-object/from16 v33, v3

    goto :goto_29

    :cond_48
    move-object/from16 v33, v3

    move-object/from16 v3, v30

    const/16 v30, 0x2

    goto :goto_2a

    :sswitch_e
    move-object/from16 v23, v1

    move-object/from16 v33, v3

    move-object/from16 v27, v5

    move-object/from16 v3, v34

    move-object/from16 v5, v35

    move-object/from16 v1, v36

    move-object/from16 v8, v37

    move-object/from16 v6, v38

    move-object/from16 v2, v39

    move-object/from16 v0, v40

    invoke-virtual {v11, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v34

    if-nez v34, :cond_49

    move-object/from16 v34, v3

    :goto_29
    move-object/from16 v3, v30

    goto/16 :goto_27

    :cond_49
    move-object/from16 v34, v3

    move-object/from16 v3, v30

    const/16 v30, 0x1

    goto :goto_2a

    :sswitch_f
    move-object/from16 v23, v1

    move-object/from16 v33, v3

    move-object/from16 v27, v5

    move-object/from16 v3, v30

    move-object/from16 v5, v35

    move-object/from16 v1, v36

    move-object/from16 v8, v37

    move-object/from16 v6, v38

    move-object/from16 v2, v39

    move-object/from16 v0, v40

    invoke-virtual {v11, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v30

    if-nez v30, :cond_4a

    goto/16 :goto_27

    :cond_4a
    const/16 v30, 0x0

    :goto_2a
    packed-switch v30, :pswitch_data_0

    move-object/from16 v30, v3

    move-object/from16 v35, v5

    const/4 v3, 0x0

    goto/16 :goto_2c

    .line 184
    :pswitch_0
    new-instance v30, Le2/d$a;

    .line 185
    invoke-direct/range {v30 .. v30}, Le2/d;-><init>()V

    :goto_2b
    move-object/from16 v35, v30

    move-object/from16 v30, v3

    move-object/from16 v3, v35

    move-object/from16 v35, v5

    goto/16 :goto_2c

    .line 186
    :pswitch_1
    new-instance v30, Le2/d$a;

    .line 187
    invoke-direct/range {v30 .. v30}, Le2/d;-><init>()V

    goto :goto_2b

    .line 188
    :pswitch_2
    new-instance v30, Le2/d$d;

    invoke-direct/range {v30 .. v30}, Le2/d$d;-><init>()V

    goto :goto_2b

    .line 189
    :pswitch_3
    new-instance v30, Le2/d$c;

    .line 190
    invoke-direct/range {v30 .. v30}, Le2/d;-><init>()V

    goto :goto_2b

    .line 191
    :pswitch_4
    new-instance v30, Le2/d$h;

    .line 192
    invoke-direct/range {v30 .. v30}, Le2/d;-><init>()V

    goto :goto_2b

    .line 193
    :pswitch_5
    new-instance v30, Le2/d$f;

    .line 194
    invoke-direct/range {v30 .. v30}, Le2/d;-><init>()V

    goto :goto_2b

    .line 195
    :pswitch_6
    new-instance v30, Le2/d$e;

    .line 196
    invoke-direct/range {v30 .. v30}, Le2/d;-><init>()V

    goto :goto_2b

    .line 197
    :pswitch_7
    new-instance v30, Le2/d$a;

    .line 198
    invoke-direct/range {v30 .. v30}, Le2/d;-><init>()V

    goto :goto_2b

    .line 199
    :pswitch_8
    new-instance v30, Le2/d$l;

    .line 200
    invoke-direct/range {v30 .. v30}, Le2/d;-><init>()V

    goto :goto_2b

    .line 201
    :pswitch_9
    new-instance v30, Le2/d$k;

    .line 202
    invoke-direct/range {v30 .. v30}, Le2/d;-><init>()V

    goto :goto_2b

    :pswitch_a
    move-object/from16 v30, v3

    .line 203
    new-instance v3, Le2/d$g;

    .line 204
    invoke-direct {v3}, Le2/d;-><init>()V

    move-object/from16 v35, v5

    const/4 v5, 0x0

    .line 205
    iput-boolean v5, v3, Le2/d$g;->f:Z

    goto :goto_2c

    :pswitch_b
    move-object/from16 v30, v3

    move-object/from16 v35, v5

    .line 206
    new-instance v3, Le2/d$o;

    .line 207
    invoke-direct {v3}, Le2/d;-><init>()V

    goto :goto_2c

    :pswitch_c
    move-object/from16 v30, v3

    move-object/from16 v35, v5

    .line 208
    new-instance v3, Le2/d$n;

    .line 209
    invoke-direct {v3}, Le2/d;-><init>()V

    goto :goto_2c

    :pswitch_d
    move-object/from16 v30, v3

    move-object/from16 v35, v5

    .line 210
    new-instance v3, Le2/d$m;

    .line 211
    invoke-direct {v3}, Le2/d;-><init>()V

    goto :goto_2c

    :pswitch_e
    move-object/from16 v30, v3

    move-object/from16 v35, v5

    .line 212
    new-instance v3, Le2/d$j;

    .line 213
    invoke-direct {v3}, Le2/d;-><init>()V

    goto :goto_2c

    :pswitch_f
    move-object/from16 v30, v3

    move-object/from16 v35, v5

    .line 214
    new-instance v3, Le2/d$i;

    .line 215
    invoke-direct {v3}, Le2/d;-><init>()V

    :goto_2c
    if-nez v3, :cond_4b

    :goto_2d
    move-object/from16 v40, v0

    move-object/from16 v36, v1

    move-object/from16 v39, v2

    move-object/from16 v38, v6

    move-object/from16 v37, v8

    move-object/from16 v1, v23

    move-object/from16 v2, v24

    move-object/from16 v0, v25

    move-object/from16 v5, v27

    move-object/from16 v6, v32

    move-object/from16 v3, v33

    move-object/from16 v8, p1

    goto/16 :goto_23

    .line 216
    :cond_4b
    iput-object v11, v3, LX1/j;->e:Ljava/lang/String;

    .line 217
    iget-object v5, v4, Lf2/n;->y:Ljava/util/HashMap;

    invoke-virtual {v5, v11, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2d

    :cond_4c
    move-object/from16 v25, v0

    move-object/from16 v23, v1

    move-object/from16 v24, v2

    move-object/from16 v33, v3

    move-object/from16 v27, v5

    move-object/from16 v32, v6

    move-object/from16 v1, v36

    move-object/from16 v8, v37

    move-object/from16 v6, v38

    move-object/from16 v2, v39

    move-object/from16 v0, v40

    if-eqz v28, :cond_4e

    .line 218
    invoke-virtual/range {v28 .. v28}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_4d
    :goto_2e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lf2/d;

    .line 219
    instance-of v11, v5, Lf2/e;

    if-eqz v11, :cond_4d

    .line 220
    iget-object v11, v4, Lf2/n;->y:Ljava/util/HashMap;

    invoke-virtual {v5, v11}, Lf2/d;->a(Ljava/util/HashMap;)V

    goto :goto_2e

    .line 221
    :cond_4e
    iget-object v3, v4, Lf2/n;->y:Ljava/util/HashMap;

    move-object/from16 v5, v29

    const/4 v11, 0x0

    invoke-virtual {v5, v3, v11}, Lf2/l;->a(Ljava/util/HashMap;I)V

    .line 222
    iget-object v3, v4, Lf2/n;->y:Ljava/util/HashMap;

    const/16 v5, 0x64

    move-object/from16 v11, v26

    invoke-virtual {v11, v3, v5}, Lf2/l;->a(Ljava/util/HashMap;I)V

    .line 223
    iget-object v3, v4, Lf2/n;->y:Ljava/util/HashMap;

    invoke-virtual {v3}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2f
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_52

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 224
    invoke-virtual {v7, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_4f

    .line 225
    invoke-virtual {v7, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Integer;

    if-eqz v11, :cond_4f

    .line 226
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v11

    :goto_30
    move-object/from16 p1, v3

    goto :goto_31

    :cond_4f
    const/4 v11, 0x0

    goto :goto_30

    .line 227
    :goto_31
    iget-object v3, v4, Lf2/n;->y:Ljava/util/HashMap;

    invoke-virtual {v3, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LX1/j;

    if-eqz v3, :cond_50

    .line 228
    invoke-virtual {v3, v11}, LX1/j;->c(I)V

    :cond_50
    move-object/from16 v3, p1

    goto :goto_2f

    :cond_51
    move-object/from16 v25, v0

    move-object/from16 v23, v1

    move-object/from16 v24, v2

    move-object/from16 v33, v3

    move-object/from16 v27, v5

    move-object/from16 v32, v6

    move-object/from16 v1, v36

    move-object/from16 v8, v37

    move-object/from16 v6, v38

    move-object/from16 v2, v39

    move-object/from16 v0, v40

    .line 229
    :cond_52
    invoke-virtual/range {v32 .. v32}, Ljava/util/HashSet;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_6a

    .line 230
    iget-object v3, v4, Lf2/n;->x:Ljava/util/HashMap;

    if-nez v3, :cond_53

    .line 231
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    iput-object v3, v4, Lf2/n;->x:Ljava/util/HashMap;

    .line 232
    :cond_53
    invoke-virtual/range {v32 .. v32}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_32
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_66

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 233
    iget-object v11, v4, Lf2/n;->x:Ljava/util/HashMap;

    invoke-virtual {v11, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_54

    goto :goto_32

    .line 234
    :cond_54
    invoke-virtual {v5, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_58

    .line 235
    new-instance v11, Landroid/util/SparseArray;

    invoke-direct {v11}, Landroid/util/SparseArray;-><init>()V

    .line 236
    invoke-virtual {v5, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v26

    move-object/from16 p1, v3

    const/16 v21, 0x1

    aget-object v3, v26, v21

    .line 237
    invoke-virtual/range {v28 .. v28}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v26

    :goto_33
    invoke-interface/range {v26 .. v26}, Ljava/util/Iterator;->hasNext()Z

    move-result v29

    if-eqz v29, :cond_57

    invoke-interface/range {v26 .. v26}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v29

    move-object/from16 p2, v9

    move-object/from16 v9, v29

    check-cast v9, Lf2/d;

    move-object/from16 v29, v7

    .line 238
    iget-object v7, v9, Lf2/d;->d:Ljava/util/HashMap;

    if-nez v7, :cond_56

    :cond_55
    :goto_34
    move-object/from16 v9, p2

    move-object/from16 v7, v29

    goto :goto_33

    .line 239
    :cond_56
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/constraintlayout/widget/a;

    if-eqz v7, :cond_55

    .line 240
    iget v9, v9, Lf2/d;->a:I

    invoke-virtual {v11, v9, v7}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    goto :goto_34

    :cond_57
    move-object/from16 v29, v7

    move-object/from16 p2, v9

    .line 241
    new-instance v3, Le2/e$b;

    .line 242
    invoke-direct {v3}, Le2/e;-><init>()V

    .line 243
    new-instance v7, Landroid/util/SparseArray;

    invoke-direct {v7}, Landroid/util/SparseArray;-><init>()V

    iput-object v7, v3, Le2/e$b;->k:Landroid/util/SparseArray;

    .line 244
    invoke-virtual {v5, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v7

    const/16 v21, 0x1

    aget-object v7, v7, v21

    iput-object v7, v3, Le2/e$b;->i:Ljava/lang/String;

    .line 245
    iput-object v11, v3, Le2/e$b;->j:Landroid/util/SparseArray;

    move-object v11, v3

    move-object/from16 v26, v10

    move-object/from16 v9, v30

    move-object/from16 v7, v34

    move-object/from16 v3, v35

    goto/16 :goto_3c

    :cond_58
    move-object/from16 p1, v3

    move-object/from16 v29, v7

    move-object/from16 p2, v9

    .line 246
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v3

    sparse-switch v3, :sswitch_data_1

    :goto_35
    move-object/from16 v9, v30

    move-object/from16 v7, v34

    move-object/from16 v3, v35

    :goto_36
    const/4 v11, -0x1

    goto/16 :goto_39

    :sswitch_10
    invoke-virtual {v5, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_59

    goto :goto_35

    :cond_59
    const/16 v3, 0xb

    goto :goto_37

    :sswitch_11
    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5a

    goto :goto_35

    :cond_5a
    const/16 v3, 0xa

    goto :goto_37

    :sswitch_12
    invoke-virtual {v5, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5b

    goto :goto_35

    :cond_5b
    const/16 v3, 0x9

    :goto_37
    move v11, v3

    goto :goto_38

    :sswitch_13
    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5c

    goto :goto_35

    :cond_5c
    move-object/from16 v9, v30

    move-object/from16 v7, v34

    move-object/from16 v3, v35

    const/16 v11, 0x8

    goto/16 :goto_39

    :sswitch_14
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5d

    goto :goto_35

    :cond_5d
    move-object/from16 v9, v30

    move-object/from16 v7, v34

    move-object/from16 v3, v35

    const/4 v11, 0x7

    goto/16 :goto_39

    :sswitch_15
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5e

    goto :goto_35

    :cond_5e
    move-object/from16 v9, v30

    move-object/from16 v7, v34

    move-object/from16 v3, v35

    const/4 v11, 0x6

    goto/16 :goto_39

    :sswitch_16
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5f

    goto :goto_35

    :cond_5f
    move/from16 v11, v18

    goto :goto_38

    :sswitch_17
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_60

    goto :goto_35

    :cond_60
    move/from16 v11, v16

    goto :goto_38

    :sswitch_18
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_61

    goto :goto_35

    :cond_61
    move/from16 v11, v17

    :goto_38
    move-object/from16 v9, v30

    move-object/from16 v7, v34

    move-object/from16 v3, v35

    goto :goto_39

    :sswitch_19
    move-object/from16 v3, v35

    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    move-object/from16 v9, v30

    if-nez v7, :cond_62

    move-object/from16 v7, v34

    goto/16 :goto_36

    :cond_62
    move-object/from16 v7, v34

    const/4 v11, 0x2

    goto :goto_39

    :sswitch_1a
    move-object/from16 v7, v34

    move-object/from16 v3, v35

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_63

    move-object/from16 v9, v30

    goto/16 :goto_36

    :cond_63
    move-object/from16 v9, v30

    const/4 v11, 0x1

    goto :goto_39

    :sswitch_1b
    move-object/from16 v9, v30

    move-object/from16 v7, v34

    move-object/from16 v3, v35

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_64

    goto/16 :goto_36

    :cond_64
    const/4 v11, 0x0

    :goto_39
    packed-switch v11, :pswitch_data_1

    move-object/from16 v26, v10

    const/4 v11, 0x0

    goto :goto_3c

    .line 247
    :pswitch_10
    new-instance v11, Le2/e$a;

    .line 248
    invoke-direct {v11}, Le2/e;-><init>()V

    :goto_3a
    move-object/from16 v26, v10

    goto :goto_3c

    .line 249
    :pswitch_11
    new-instance v11, Le2/e$d;

    invoke-direct {v11}, Le2/e$d;-><init>()V

    goto :goto_3a

    .line 250
    :pswitch_12
    new-instance v11, Le2/e$c;

    .line 251
    invoke-direct {v11}, Le2/e;-><init>()V

    goto :goto_3a

    .line 252
    :pswitch_13
    new-instance v11, Le2/e$f;

    .line 253
    invoke-direct {v11}, Le2/e;-><init>()V

    goto :goto_3a

    .line 254
    :pswitch_14
    new-instance v11, Le2/e$j;

    .line 255
    invoke-direct {v11}, Le2/e;-><init>()V

    goto :goto_3a

    .line 256
    :pswitch_15
    new-instance v11, Le2/e$i;

    .line 257
    invoke-direct {v11}, Le2/e;-><init>()V

    goto :goto_3a

    .line 258
    :pswitch_16
    new-instance v11, Le2/e$e;

    .line 259
    invoke-direct {v11}, Le2/e;-><init>()V

    move-object/from16 v26, v10

    const/4 v10, 0x0

    .line 260
    iput-boolean v10, v11, Le2/e$e;->i:Z

    goto :goto_3c

    :pswitch_17
    move-object/from16 v26, v10

    .line 261
    new-instance v10, Le2/e$m;

    .line 262
    invoke-direct {v10}, Le2/e;-><init>()V

    :goto_3b
    move-object v11, v10

    goto :goto_3c

    :pswitch_18
    move-object/from16 v26, v10

    .line 263
    new-instance v10, Le2/e$l;

    .line 264
    invoke-direct {v10}, Le2/e;-><init>()V

    goto :goto_3b

    :pswitch_19
    move-object/from16 v26, v10

    .line 265
    new-instance v10, Le2/e$k;

    .line 266
    invoke-direct {v10}, Le2/e;-><init>()V

    goto :goto_3b

    :pswitch_1a
    move-object/from16 v26, v10

    .line 267
    new-instance v10, Le2/e$h;

    .line 268
    invoke-direct {v10}, Le2/e;-><init>()V

    goto :goto_3b

    :pswitch_1b
    move-object/from16 v26, v10

    .line 269
    new-instance v10, Le2/e$g;

    .line 270
    invoke-direct {v10}, Le2/e;-><init>()V

    goto :goto_3b

    :goto_3c
    if-nez v11, :cond_65

    :goto_3d
    move-object/from16 v35, v3

    move-object/from16 v34, v7

    move-object/from16 v30, v9

    move-object/from16 v10, v26

    move-object/from16 v7, v29

    move-object/from16 v3, p1

    move-object/from16 v9, p2

    goto/16 :goto_32

    .line 271
    :cond_65
    iput-object v5, v11, LX1/o;->f:Ljava/lang/String;

    .line 272
    iget-object v10, v4, Lf2/n;->x:Ljava/util/HashMap;

    invoke-virtual {v10, v5, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3d

    :cond_66
    move-object/from16 v29, v7

    move-object/from16 p2, v9

    move-object/from16 v9, v30

    move-object/from16 v7, v34

    move-object/from16 v3, v35

    if-eqz v28, :cond_68

    .line 273
    invoke-virtual/range {v28 .. v28}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_67
    :goto_3e
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_68

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lf2/d;

    .line 274
    instance-of v11, v10, Lf2/j;

    if-eqz v11, :cond_67

    .line 275
    check-cast v10, Lf2/j;

    iget-object v11, v4, Lf2/n;->x:Ljava/util/HashMap;

    invoke-virtual {v10, v11}, Lf2/j;->g(Ljava/util/HashMap;)V

    goto :goto_3e

    .line 276
    :cond_68
    iget-object v5, v4, Lf2/n;->x:Ljava/util/HashMap;

    invoke-virtual {v5}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_3f
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_6b

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    move-object/from16 v11, v29

    .line 277
    invoke-virtual {v11, v10}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v26

    if-eqz v26, :cond_69

    .line 278
    invoke-virtual {v11, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v26

    check-cast v26, Ljava/lang/Integer;

    invoke-virtual/range {v26 .. v26}, Ljava/lang/Integer;->intValue()I

    move-result v26

    move-object/from16 p1, v5

    move/from16 v5, v26

    :goto_40
    move-object/from16 v29, v11

    goto :goto_41

    :cond_69
    move-object/from16 p1, v5

    const/4 v5, 0x0

    goto :goto_40

    .line 279
    :goto_41
    iget-object v11, v4, Lf2/n;->x:Ljava/util/HashMap;

    invoke-virtual {v11, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Le2/e;

    invoke-virtual {v10, v5}, LX1/o;->c(I)V

    move-object/from16 v5, p1

    goto :goto_3f

    :cond_6a
    move-object/from16 p2, v9

    move-object/from16 v9, v30

    move-object/from16 v7, v34

    move-object/from16 v3, v35

    .line 280
    :cond_6b
    invoke-virtual/range {v24 .. v24}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/16 v20, 0x2

    add-int/lit8 v10, v5, 0x2

    new-array v11, v10, [Lf2/r;

    move/from16 p1, v5

    const/4 v5, 0x0

    .line 281
    aput-object v27, v11, v5

    const/16 v21, 0x1

    add-int/lit8 v22, p1, 0x1

    .line 282
    aput-object v33, v11, v22

    .line 283
    invoke-virtual/range {v24 .. v24}, Ljava/util/ArrayList;->size()I

    move-result v22

    if-lez v22, :cond_6c

    move-object/from16 v26, v11

    iget v11, v4, Lf2/n;->e:I

    move-object/from16 v30, v9

    const/4 v9, -0x1

    if-ne v11, v9, :cond_6d

    .line 284
    iput v5, v4, Lf2/n;->e:I

    goto :goto_42

    :cond_6c
    move-object/from16 v30, v9

    move-object/from16 v26, v11

    .line 285
    :cond_6d
    :goto_42
    invoke-virtual/range {v24 .. v24}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    const/4 v9, 0x1

    :goto_43
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_6e

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lf2/r;

    const/16 v21, 0x1

    add-int/lit8 v24, v9, 0x1

    .line 286
    aput-object v11, v26, v9

    move/from16 v9, v24

    goto :goto_43

    .line 287
    :cond_6e
    new-instance v5, Ljava/util/HashSet;

    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    move-object/from16 v9, v33

    .line 288
    iget-object v9, v9, Lf2/r;->H:Ljava/util/LinkedHashMap;

    invoke-virtual {v9}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v9

    invoke-interface {v9}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_44
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_71

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    move-object/from16 v34, v7

    move-object/from16 p1, v9

    move-object/from16 v9, v27

    .line 289
    iget-object v7, v9, Lf2/r;->H:Ljava/util/LinkedHashMap;

    invoke-virtual {v7, v11}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6f

    .line 290
    new-instance v7, Ljava/lang/StringBuilder;

    move-object/from16 v27, v9

    move-object/from16 v9, p2

    invoke-direct {v7, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    move-object/from16 v9, v23

    invoke-virtual {v9, v7}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_70

    .line 291
    invoke-virtual {v5, v11}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_45

    :cond_6f
    move-object/from16 v27, v9

    move-object/from16 v9, v23

    :cond_70
    :goto_45
    move-object/from16 v23, v9

    move-object/from16 v7, v34

    move-object/from16 v9, p1

    goto :goto_44

    :cond_71
    move-object/from16 v34, v7

    const/4 v11, 0x0

    .line 292
    new-array v7, v11, [Ljava/lang/String;

    invoke-virtual {v5, v7}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [Ljava/lang/String;

    iput-object v5, v4, Lf2/n;->r:[Ljava/lang/String;

    .line 293
    array-length v5, v5

    new-array v5, v5, [I

    iput-object v5, v4, Lf2/n;->s:[I

    const/4 v5, 0x0

    .line 294
    :goto_46
    iget-object v7, v4, Lf2/n;->r:[Ljava/lang/String;

    array-length v9, v7

    if-ge v5, v9, :cond_74

    .line 295
    aget-object v7, v7, v5

    .line 296
    iget-object v9, v4, Lf2/n;->s:[I

    const/16 v22, 0x0

    aput v22, v9, v5

    const/4 v9, 0x0

    :goto_47
    if-ge v9, v10, :cond_72

    .line 297
    aget-object v11, v26, v9

    iget-object v11, v11, Lf2/r;->H:Ljava/util/LinkedHashMap;

    invoke-virtual {v11, v7}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_73

    .line 298
    aget-object v11, v26, v9

    iget-object v11, v11, Lf2/r;->H:Ljava/util/LinkedHashMap;

    invoke-virtual {v11, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroidx/constraintlayout/widget/a;

    if-eqz v11, :cond_73

    .line 299
    iget-object v7, v4, Lf2/n;->s:[I

    aget v9, v7, v5

    invoke-virtual {v11}, Landroidx/constraintlayout/widget/a;->c()I

    move-result v11

    add-int/2addr v11, v9

    aput v11, v7, v5

    :cond_72
    const/16 v21, 0x1

    goto :goto_48

    :cond_73
    const/16 v21, 0x1

    add-int/lit8 v9, v9, 0x1

    goto :goto_47

    :goto_48
    add-int/lit8 v5, v5, 0x1

    goto :goto_46

    :cond_74
    const/16 v22, 0x0

    .line 300
    aget-object v5, v26, v22

    iget v5, v5, Lf2/r;->k:I

    const/4 v9, -0x1

    if-eq v5, v9, :cond_75

    const/4 v5, 0x1

    goto :goto_49

    :cond_75
    const/4 v5, 0x0

    .line 301
    :goto_49
    array-length v7, v7

    const/16 v31, 0x12

    add-int v7, v31, v7

    new-array v9, v7, [Z

    const/4 v11, 0x1

    :goto_4a
    if-ge v11, v10, :cond_76

    move/from16 p1, v5

    .line 302
    aget-object v5, v26, v11

    const/16 v21, 0x1

    add-int/lit8 v23, v11, -0x1

    move-object/from16 v24, v9

    aget-object v9, v26, v23

    move/from16 v23, v11

    .line 303
    iget v11, v5, Lf2/r;->e:F

    move-object/from16 v35, v3

    .line 304
    iget v3, v9, Lf2/r;->e:F

    invoke-static {v11, v3}, Lf2/r;->e(FF)Z

    move-result v3

    .line 305
    iget v11, v5, Lf2/r;->f:F

    move/from16 p2, v3

    iget v3, v9, Lf2/r;->f:F

    invoke-static {v11, v3}, Lf2/r;->e(FF)Z

    move-result v3

    const/16 v22, 0x0

    .line 306
    aget-boolean v11, v24, v22

    move/from16 v27, v3

    iget v3, v5, Lf2/r;->d:F

    move/from16 v29, v11

    iget v11, v9, Lf2/r;->d:F

    invoke-static {v3, v11}, Lf2/r;->e(FF)Z

    move-result v3

    or-int v3, v29, v3

    aput-boolean v3, v24, v22

    const/16 v21, 0x1

    .line 307
    aget-boolean v3, v24, v21

    or-int v11, p2, v27

    or-int v11, v11, p1

    or-int/2addr v3, v11

    aput-boolean v3, v24, v21

    const/16 v20, 0x2

    .line 308
    aget-boolean v3, v24, v20

    or-int/2addr v3, v11

    aput-boolean v3, v24, v20

    .line 309
    aget-boolean v3, v24, v17

    iget v11, v5, Lf2/r;->g:F

    move/from16 p2, v3

    iget v3, v9, Lf2/r;->g:F

    invoke-static {v11, v3}, Lf2/r;->e(FF)Z

    move-result v3

    or-int v3, p2, v3

    aput-boolean v3, v24, v17

    .line 310
    aget-boolean v3, v24, v16

    iget v5, v5, Lf2/r;->h:F

    iget v9, v9, Lf2/r;->h:F

    invoke-static {v5, v9}, Lf2/r;->e(FF)Z

    move-result v5

    or-int/2addr v3, v5

    aput-boolean v3, v24, v16

    const/16 v21, 0x1

    add-int/lit8 v11, v23, 0x1

    move/from16 v5, p1

    move-object/from16 v9, v24

    move-object/from16 v3, v35

    goto :goto_4a

    :cond_76
    move-object/from16 v35, v3

    move-object/from16 v24, v9

    const/16 v21, 0x1

    move/from16 v3, v21

    const/4 v5, 0x0

    :goto_4b
    if-ge v3, v7, :cond_78

    .line 311
    aget-boolean v9, v24, v3

    if-eqz v9, :cond_77

    add-int/lit8 v5, v5, 0x1

    :cond_77
    add-int/lit8 v3, v3, 0x1

    const/16 v21, 0x1

    goto :goto_4b

    .line 312
    :cond_78
    new-array v3, v5, [I

    iput-object v3, v4, Lf2/n;->o:[I

    const/4 v3, 0x2

    .line 313
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    .line 314
    new-array v3, v5, [D

    iput-object v3, v4, Lf2/n;->p:[D

    .line 315
    new-array v3, v5, [D

    iput-object v3, v4, Lf2/n;->q:[D

    const/4 v3, 0x1

    const/4 v5, 0x0

    :goto_4c
    if-ge v3, v7, :cond_7a

    .line 316
    aget-boolean v9, v24, v3

    if-eqz v9, :cond_79

    .line 317
    iget-object v9, v4, Lf2/n;->o:[I

    const/16 v21, 0x1

    add-int/lit8 v11, v5, 0x1

    aput v3, v9, v5

    move v5, v11

    goto :goto_4d

    :cond_79
    const/16 v21, 0x1

    :goto_4d
    add-int/lit8 v3, v3, 0x1

    goto :goto_4c

    :cond_7a
    const/16 v21, 0x1

    .line 318
    iget-object v3, v4, Lf2/n;->o:[I

    array-length v3, v3

    const/4 v7, 0x2

    new-array v5, v7, [I

    aput v3, v5, v21

    const/16 v22, 0x0

    aput v10, v5, v22

    sget-object v3, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    invoke-static {v3, v5}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [[D

    .line 319
    new-array v7, v10, [D

    const/4 v9, 0x0

    :goto_4e
    if-ge v9, v10, :cond_7d

    .line 320
    aget-object v11, v26, v9

    aget-object v23, v5, v9

    move/from16 v24, v9

    iget-object v9, v4, Lf2/n;->o:[I

    move-object/from16 v36, v1

    .line 321
    iget v1, v11, Lf2/r;->d:F

    move/from16 v27, v1

    .line 322
    iget v1, v11, Lf2/r;->e:F

    move/from16 v29, v1

    iget v1, v11, Lf2/r;->f:F

    move/from16 v31, v1

    iget v1, v11, Lf2/r;->g:F

    move/from16 v32, v1

    iget v1, v11, Lf2/r;->h:F

    iget v11, v11, Lf2/r;->j:F

    move/from16 v33, v1

    move/from16 v19, v11

    const/4 v1, 0x6

    new-array v11, v1, [F

    const/16 v22, 0x0

    aput v27, v11, v22

    const/16 v21, 0x1

    aput v29, v11, v21

    const/16 v20, 0x2

    aput v31, v11, v20

    aput v32, v11, v17

    aput v33, v11, v16

    aput v19, v11, v18

    move-object/from16 v29, v11

    const/4 v1, 0x0

    const/16 v27, 0x0

    .line 323
    :goto_4f
    array-length v11, v9

    if-ge v1, v11, :cond_7c

    .line 324
    aget v11, v9, v1

    move/from16 v31, v1

    const/4 v1, 0x6

    if-ge v11, v1, :cond_7b

    add-int/lit8 v1, v27, 0x1

    .line 325
    aget v11, v29, v11

    move-object/from16 v37, v8

    move-object/from16 v32, v9

    float-to-double v8, v11

    aput-wide v8, v23, v27

    move/from16 v27, v1

    goto :goto_50

    :cond_7b
    move-object/from16 v37, v8

    move-object/from16 v32, v9

    :goto_50
    add-int/lit8 v1, v31, 0x1

    move-object/from16 v9, v32

    move-object/from16 v8, v37

    goto :goto_4f

    :cond_7c
    move-object/from16 v37, v8

    .line 326
    aget-object v1, v26, v24

    iget v1, v1, Lf2/r;->c:F

    float-to-double v8, v1

    aput-wide v8, v7, v24

    add-int/lit8 v9, v24, 0x1

    move-object/from16 v1, v36

    move-object/from16 v8, v37

    goto :goto_4e

    :cond_7d
    move-object/from16 v36, v1

    move-object/from16 v37, v8

    const/4 v1, 0x0

    .line 327
    :goto_51
    iget-object v8, v4, Lf2/n;->o:[I

    array-length v9, v8

    if-ge v1, v9, :cond_7f

    .line 328
    aget v8, v8, v1

    const/4 v9, 0x6

    if-ge v8, v9, :cond_7e

    .line 329
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v11, Lf2/r;->T:[Ljava/lang/String;

    iget-object v9, v4, Lf2/n;->o:[I

    aget v9, v9, v1

    aget-object v9, v11, v9

    const-string v11, " ["

    .line 330
    invoke-static {v8, v9, v11}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x0

    :goto_52
    if-ge v9, v10, :cond_7e

    invoke-static {v8}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    .line 331
    aget-object v11, v5, v9

    move/from16 v23, v1

    move-object/from16 v39, v2

    aget-wide v1, v11, v23

    invoke-virtual {v8, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    const/16 v21, 0x1

    add-int/lit8 v9, v9, 0x1

    move/from16 v1, v23

    move-object/from16 v2, v39

    goto :goto_52

    :cond_7e
    move/from16 v23, v1

    move-object/from16 v39, v2

    const/16 v21, 0x1

    add-int/lit8 v1, v23, 0x1

    move-object/from16 v2, v39

    goto :goto_51

    :cond_7f
    move-object/from16 v39, v2

    const/16 v21, 0x1

    .line 332
    iget-object v1, v4, Lf2/n;->r:[Ljava/lang/String;

    array-length v1, v1

    add-int/lit8 v1, v1, 0x1

    new-array v1, v1, [LX1/b;

    iput-object v1, v4, Lf2/n;->j:[LX1/b;

    const/4 v1, 0x0

    .line 333
    :goto_53
    iget-object v2, v4, Lf2/n;->r:[Ljava/lang/String;

    array-length v8, v2

    if-ge v1, v8, :cond_87

    .line 334
    aget-object v2, v2, v1

    move/from16 v23, v1

    const/4 v1, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    :goto_54
    if-ge v8, v10, :cond_86

    move/from16 v24, v8

    .line 335
    aget-object v8, v26, v24

    .line 336
    iget-object v8, v8, Lf2/r;->H:Ljava/util/LinkedHashMap;

    .line 337
    invoke-virtual {v8, v2}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_85

    if-nez v1, :cond_81

    .line 338
    new-array v11, v10, [D

    .line 339
    aget-object v1, v26, v24

    .line 340
    iget-object v1, v1, Lf2/r;->H:Ljava/util/LinkedHashMap;

    .line 341
    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/constraintlayout/widget/a;

    if-nez v1, :cond_80

    const/16 p1, 0x0

    :goto_55
    const/4 v8, 0x2

    goto :goto_56

    .line 342
    :cond_80
    invoke-virtual {v1}, Landroidx/constraintlayout/widget/a;->c()I

    move-result v1

    move/from16 p1, v1

    goto :goto_55

    .line 343
    :goto_56
    new-array v1, v8, [I

    const/16 v21, 0x1

    aput p1, v1, v21

    const/16 v22, 0x0

    aput v10, v1, v22

    invoke-static {v3, v1}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [[D

    .line 344
    :cond_81
    aget-object v8, v26, v24

    move-object/from16 p1, v1

    iget v1, v8, Lf2/r;->c:F

    move-object/from16 v40, v0

    float-to-double v0, v1

    aput-wide v0, v11, v9

    .line 345
    aget-object v0, p1, v9

    .line 346
    iget-object v1, v8, Lf2/r;->H:Ljava/util/LinkedHashMap;

    .line 347
    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/constraintlayout/widget/a;

    if-nez v1, :cond_82

    const/16 v21, 0x1

    goto :goto_58

    .line 348
    :cond_82
    invoke-virtual {v1}, Landroidx/constraintlayout/widget/a;->c()I

    move-result v8

    move-object/from16 p2, v0

    const/4 v0, 0x1

    if-ne v8, v0, :cond_83

    .line 349
    invoke-virtual {v1}, Landroidx/constraintlayout/widget/a;->a()F

    move-result v1

    move/from16 v21, v0

    float-to-double v0, v1

    const/16 v22, 0x0

    aput-wide v0, p2, v22

    goto :goto_58

    :cond_83
    move/from16 v21, v0

    .line 350
    invoke-virtual {v1}, Landroidx/constraintlayout/widget/a;->c()I

    move-result v0

    .line 351
    new-array v8, v0, [F

    .line 352
    invoke-virtual {v1, v8}, Landroidx/constraintlayout/widget/a;->b([F)V

    const/4 v1, 0x0

    const/16 v27, 0x0

    :goto_57
    if-ge v1, v0, :cond_84

    add-int/lit8 v29, v27, 0x1

    move/from16 v31, v0

    .line 353
    aget v0, v8, v1

    move/from16 v32, v1

    float-to-double v0, v0

    aput-wide v0, p2, v27

    add-int/lit8 v1, v32, 0x1

    move/from16 v27, v29

    move/from16 v0, v31

    goto :goto_57

    :cond_84
    :goto_58
    add-int/lit8 v9, v9, 0x1

    move-object/from16 v1, p1

    goto :goto_59

    :cond_85
    move-object/from16 v40, v0

    const/16 v21, 0x1

    :goto_59
    add-int/lit8 v8, v24, 0x1

    move-object/from16 v0, v40

    goto/16 :goto_54

    :cond_86
    move-object/from16 v40, v0

    const/16 v21, 0x1

    .line 354
    invoke-static {v11, v9}, Ljava/util/Arrays;->copyOf([DI)[D

    move-result-object v0

    .line 355
    invoke-static {v1, v9}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [[D

    .line 356
    iget-object v2, v4, Lf2/n;->j:[LX1/b;

    add-int/lit8 v8, v23, 0x1

    iget v9, v4, Lf2/n;->e:I

    invoke-static {v9, v0, v1}, LX1/b;->a(I[D[[D)LX1/b;

    move-result-object v0

    aput-object v0, v2, v8

    move v1, v8

    move-object/from16 v0, v40

    goto/16 :goto_53

    :cond_87
    move-object/from16 v40, v0

    .line 357
    iget-object v0, v4, Lf2/n;->j:[LX1/b;

    iget v1, v4, Lf2/n;->e:I

    invoke-static {v1, v7, v5}, LX1/b;->a(I[D[[D)LX1/b;

    move-result-object v1

    const/16 v22, 0x0

    aput-object v1, v0, v22

    .line 358
    aget-object v0, v26, v22

    iget v0, v0, Lf2/r;->k:I

    const/4 v9, -0x1

    if-eq v0, v9, :cond_89

    .line 359
    new-array v0, v10, [I

    .line 360
    new-array v1, v10, [D

    const/4 v7, 0x2

    .line 361
    new-array v2, v7, [I

    const/16 v21, 0x1

    aput v7, v2, v21

    aput v10, v2, v22

    invoke-static {v3, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [[D

    const/4 v3, 0x0

    :goto_5a
    if-ge v3, v10, :cond_88

    .line 362
    aget-object v5, v26, v3

    iget v8, v5, Lf2/r;->k:I

    aput v8, v0, v3

    .line 363
    iget v8, v5, Lf2/r;->c:F

    float-to-double v7, v8

    aput-wide v7, v1, v3

    .line 364
    aget-object v7, v2, v3

    iget v8, v5, Lf2/r;->e:F

    move/from16 p1, v10

    float-to-double v9, v8

    const/16 v22, 0x0

    aput-wide v9, v7, v22

    .line 365
    iget v5, v5, Lf2/r;->f:F

    float-to-double v8, v5

    const/16 v21, 0x1

    aput-wide v8, v7, v21

    add-int/lit8 v3, v3, 0x1

    move/from16 v10, p1

    const/4 v7, 0x2

    const/4 v9, -0x1

    goto :goto_5a

    .line 366
    :cond_88
    new-instance v3, LX1/a;

    invoke-direct {v3, v0, v1, v2}, LX1/a;-><init>([I[D[[D)V

    .line 367
    iput-object v3, v4, Lf2/n;->k:LX1/a;

    .line 368
    :cond_89
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, v4, Lf2/n;->z:Ljava/util/HashMap;

    if-eqz v28, :cond_9e

    .line 369
    invoke-virtual/range {v25 .. v25}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/high16 v10, 0x7fc00000    # Float.NaN

    :goto_5b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 370
    const-string v2, "CUSTOM"

    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_8a

    .line 371
    new-instance v2, Le2/c$b;

    invoke-direct {v2}, Le2/c$b;-><init>()V

    move-object/from16 p1, v0

    move-object v0, v2

    move-object/from16 v11, v30

    move-object/from16 v9, v34

    move-object/from16 v7, v35

    move-object/from16 v5, v36

    move-object/from16 v8, v37

    move-object/from16 v3, v39

    :goto_5c
    const/4 v2, 0x0

    goto/16 :goto_63

    .line 372
    :cond_8a
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    sparse-switch v2, :sswitch_data_2

    :goto_5d
    move-object/from16 v11, v30

    move-object/from16 v9, v34

    move-object/from16 v7, v35

    move-object/from16 v5, v36

    move-object/from16 v8, v37

    move-object/from16 v3, v39

    move-object/from16 v2, v40

    :goto_5e
    const/16 v23, -0x1

    goto/16 :goto_61

    :sswitch_1c
    const-string v2, "waveOffset"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8b

    goto :goto_5d

    :cond_8b
    const/16 v2, 0xd

    goto :goto_5f

    :sswitch_1d
    invoke-virtual {v1, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8c

    goto :goto_5d

    :cond_8c
    const/16 v2, 0xc

    goto :goto_5f

    :sswitch_1e
    invoke-virtual {v1, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8d

    goto :goto_5d

    :cond_8d
    const/16 v2, 0xb

    goto :goto_5f

    :sswitch_1f
    invoke-virtual {v1, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8e

    goto :goto_5d

    :cond_8e
    const/16 v2, 0xa

    goto :goto_5f

    :sswitch_20
    invoke-virtual {v1, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8f

    goto :goto_5d

    :cond_8f
    const/16 v2, 0x9

    :goto_5f
    move/from16 v23, v2

    move-object/from16 v11, v30

    move-object/from16 v9, v34

    move-object/from16 v7, v35

    move-object/from16 v5, v36

    move-object/from16 v8, v37

    move-object/from16 v3, v39

    move-object/from16 v2, v40

    goto/16 :goto_61

    :sswitch_21
    const-string v2, "waveVariesBy"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_90

    goto :goto_5d

    :cond_90
    move-object/from16 v11, v30

    move-object/from16 v9, v34

    move-object/from16 v7, v35

    move-object/from16 v5, v36

    move-object/from16 v8, v37

    move-object/from16 v3, v39

    move-object/from16 v2, v40

    const/16 v23, 0x8

    goto/16 :goto_61

    :sswitch_22
    move-object/from16 v2, v40

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    move-object/from16 v11, v30

    move-object/from16 v9, v34

    move-object/from16 v7, v35

    move-object/from16 v5, v36

    move-object/from16 v8, v37

    if-nez v3, :cond_91

    move-object/from16 v3, v39

    goto :goto_5e

    :cond_91
    move-object/from16 v3, v39

    const/16 v23, 0x7

    goto/16 :goto_61

    :sswitch_23
    move-object/from16 v3, v39

    move-object/from16 v2, v40

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_92

    goto :goto_60

    :cond_92
    move-object/from16 v11, v30

    move-object/from16 v9, v34

    move-object/from16 v7, v35

    move-object/from16 v5, v36

    move-object/from16 v8, v37

    const/16 v23, 0x6

    goto/16 :goto_61

    :sswitch_24
    move-object/from16 v3, v39

    move-object/from16 v2, v40

    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_93

    :goto_60
    move-object/from16 v11, v30

    move-object/from16 v9, v34

    move-object/from16 v7, v35

    move-object/from16 v5, v36

    move-object/from16 v8, v37

    goto/16 :goto_5e

    :cond_93
    move/from16 v23, v18

    move-object/from16 v11, v30

    move-object/from16 v9, v34

    move-object/from16 v7, v35

    move-object/from16 v5, v36

    move-object/from16 v8, v37

    goto/16 :goto_61

    :sswitch_25
    move-object/from16 v8, v37

    move-object/from16 v3, v39

    move-object/from16 v2, v40

    invoke-virtual {v1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_94

    move-object/from16 v11, v30

    move-object/from16 v9, v34

    move-object/from16 v7, v35

    move-object/from16 v5, v36

    goto/16 :goto_5e

    :cond_94
    move/from16 v23, v16

    move-object/from16 v11, v30

    move-object/from16 v9, v34

    move-object/from16 v7, v35

    move-object/from16 v5, v36

    goto/16 :goto_61

    :sswitch_26
    move-object/from16 v5, v36

    move-object/from16 v8, v37

    move-object/from16 v3, v39

    move-object/from16 v2, v40

    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_95

    move-object/from16 v11, v30

    move-object/from16 v9, v34

    move-object/from16 v7, v35

    goto/16 :goto_5e

    :cond_95
    move/from16 v23, v17

    move-object/from16 v11, v30

    move-object/from16 v9, v34

    move-object/from16 v7, v35

    goto :goto_61

    :sswitch_27
    move-object/from16 v7, v35

    move-object/from16 v5, v36

    move-object/from16 v8, v37

    move-object/from16 v3, v39

    move-object/from16 v2, v40

    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    move-object/from16 v11, v30

    if-nez v9, :cond_96

    move-object/from16 v9, v34

    goto/16 :goto_5e

    :cond_96
    move-object/from16 v9, v34

    const/16 v23, 0x2

    goto :goto_61

    :sswitch_28
    move-object/from16 v9, v34

    move-object/from16 v7, v35

    move-object/from16 v5, v36

    move-object/from16 v8, v37

    move-object/from16 v3, v39

    move-object/from16 v2, v40

    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_97

    move-object/from16 v11, v30

    goto/16 :goto_5e

    :cond_97
    move-object/from16 v11, v30

    const/16 v23, 0x1

    goto :goto_61

    :sswitch_29
    move-object/from16 v11, v30

    move-object/from16 v9, v34

    move-object/from16 v7, v35

    move-object/from16 v5, v36

    move-object/from16 v8, v37

    move-object/from16 v3, v39

    move-object/from16 v2, v40

    invoke-virtual {v1, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v23

    if-nez v23, :cond_98

    goto/16 :goto_5e

    :cond_98
    const/16 v23, 0x0

    :goto_61
    packed-switch v23, :pswitch_data_2

    move-object/from16 p1, v0

    move-object/from16 v40, v2

    const/4 v0, 0x0

    goto/16 :goto_5c

    .line 373
    :pswitch_1c
    new-instance v23, Le2/c$a;

    .line 374
    invoke-direct/range {v23 .. v23}, Le2/c;-><init>()V

    :goto_62
    move-object/from16 p1, v0

    move-object/from16 v40, v2

    move-object/from16 v0, v23

    goto/16 :goto_5c

    .line 375
    :pswitch_1d
    new-instance v23, Le2/c$a;

    .line 376
    invoke-direct/range {v23 .. v23}, Le2/c;-><init>()V

    goto :goto_62

    .line 377
    :pswitch_1e
    new-instance v23, Le2/c$d;

    invoke-direct/range {v23 .. v23}, Le2/c$d;-><init>()V

    goto :goto_62

    .line 378
    :pswitch_1f
    new-instance v23, Le2/c$c;

    .line 379
    invoke-direct/range {v23 .. v23}, Le2/c;-><init>()V

    goto :goto_62

    .line 380
    :pswitch_20
    new-instance v23, Le2/c$f;

    .line 381
    invoke-direct/range {v23 .. v23}, Le2/c;-><init>()V

    goto :goto_62

    .line 382
    :pswitch_21
    new-instance v23, Le2/c$a;

    .line 383
    invoke-direct/range {v23 .. v23}, Le2/c;-><init>()V

    goto :goto_62

    .line 384
    :pswitch_22
    new-instance v23, Le2/c$j;

    .line 385
    invoke-direct/range {v23 .. v23}, Le2/c;-><init>()V

    goto :goto_62

    .line 386
    :pswitch_23
    new-instance v23, Le2/c$i;

    .line 387
    invoke-direct/range {v23 .. v23}, Le2/c;-><init>()V

    goto :goto_62

    :pswitch_24
    move-object/from16 p1, v0

    .line 388
    new-instance v0, Le2/c$e;

    .line 389
    invoke-direct {v0}, Le2/c;-><init>()V

    move-object/from16 v40, v2

    const/4 v2, 0x0

    .line 390
    iput-boolean v2, v0, Le2/c$e;->g:Z

    goto :goto_63

    :pswitch_25
    move-object/from16 p1, v0

    move-object/from16 v40, v2

    const/4 v2, 0x0

    .line 391
    new-instance v0, Le2/c$m;

    .line 392
    invoke-direct {v0}, Le2/c;-><init>()V

    goto :goto_63

    :pswitch_26
    move-object/from16 p1, v0

    move-object/from16 v40, v2

    const/4 v2, 0x0

    .line 393
    new-instance v0, Le2/c$l;

    .line 394
    invoke-direct {v0}, Le2/c;-><init>()V

    goto :goto_63

    :pswitch_27
    move-object/from16 p1, v0

    move-object/from16 v40, v2

    const/4 v2, 0x0

    .line 395
    new-instance v0, Le2/c$k;

    .line 396
    invoke-direct {v0}, Le2/c;-><init>()V

    goto :goto_63

    :pswitch_28
    move-object/from16 p1, v0

    move-object/from16 v40, v2

    const/4 v2, 0x0

    .line 397
    new-instance v0, Le2/c$h;

    .line 398
    invoke-direct {v0}, Le2/c;-><init>()V

    goto :goto_63

    :pswitch_29
    move-object/from16 p1, v0

    move-object/from16 v40, v2

    const/4 v2, 0x0

    .line 399
    new-instance v0, Le2/c$g;

    .line 400
    invoke-direct {v0}, Le2/c;-><init>()V

    :goto_63
    if-nez v0, :cond_99

    move-object/from16 v0, p1

    move-object/from16 v39, v3

    :goto_64
    move-object/from16 v36, v5

    move-object/from16 v35, v7

    move-object/from16 v37, v8

    move-object/from16 v34, v9

    move-object/from16 v30, v11

    goto/16 :goto_5b

    .line 401
    :cond_99
    iget v2, v0, LX1/e;->e:I

    move-object/from16 v39, v3

    const/4 v3, 0x1

    if-ne v2, v3, :cond_9a

    .line 402
    invoke-static {v10}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-eqz v2, :cond_9a

    .line 403
    invoke-virtual {v4}, Lf2/n;->c()F

    move-result v2

    move v10, v2

    .line 404
    :cond_9a
    iput-object v1, v0, LX1/e;->b:Ljava/lang/String;

    .line 405
    iget-object v2, v4, Lf2/n;->z:Ljava/util/HashMap;

    invoke-virtual {v2, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v0, p1

    goto :goto_64

    .line 406
    :cond_9b
    invoke-virtual/range {v28 .. v28}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_9c
    :goto_65
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf2/d;

    .line 407
    instance-of v2, v1, Lf2/f;

    if-eqz v2, :cond_9c

    .line 408
    check-cast v1, Lf2/f;

    iget-object v2, v4, Lf2/n;->z:Ljava/util/HashMap;

    invoke-virtual {v1, v2}, Lf2/f;->g(Ljava/util/HashMap;)V

    goto :goto_65

    .line 409
    :cond_9d
    iget-object v0, v4, Lf2/n;->z:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_66
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Le2/c;

    .line 410
    invoke-virtual {v1}, LX1/e;->c()V

    goto :goto_66

    :cond_9e
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x4a771f66 -> :sswitch_f
        -0x4a771f65 -> :sswitch_e
        -0x490b9c39 -> :sswitch_d
        -0x490b9c38 -> :sswitch_c
        -0x490b9c37 -> :sswitch_b
        -0x3bab3dd3 -> :sswitch_a
        -0x3621dfb2 -> :sswitch_9
        -0x3621dfb1 -> :sswitch_8
        -0x2f893320 -> :sswitch_7
        -0x2d5a2d1e -> :sswitch_6
        -0x2d5a2d1d -> :sswitch_5
        -0x266f082 -> :sswitch_4
        -0x42d1a3 -> :sswitch_3
        0x2382115 -> :sswitch_2
        0x589b15e -> :sswitch_1
        0x94e04ec -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x4a771f66 -> :sswitch_1b
        -0x4a771f65 -> :sswitch_1a
        -0x490b9c39 -> :sswitch_19
        -0x490b9c38 -> :sswitch_18
        -0x490b9c37 -> :sswitch_17
        -0x3bab3dd3 -> :sswitch_16
        -0x3621dfb2 -> :sswitch_15
        -0x3621dfb1 -> :sswitch_14
        -0x266f082 -> :sswitch_13
        -0x42d1a3 -> :sswitch_12
        0x2382115 -> :sswitch_11
        0x589b15e -> :sswitch_10
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
    .end packed-switch

    :sswitch_data_2
    .sparse-switch
        -0x4a771f66 -> :sswitch_29
        -0x4a771f65 -> :sswitch_28
        -0x490b9c39 -> :sswitch_27
        -0x490b9c38 -> :sswitch_26
        -0x490b9c37 -> :sswitch_25
        -0x3bab3dd3 -> :sswitch_24
        -0x3621dfb2 -> :sswitch_23
        -0x3621dfb1 -> :sswitch_22
        -0x2f893320 -> :sswitch_21
        -0x266f082 -> :sswitch_20
        -0x42d1a3 -> :sswitch_1f
        0x2382115 -> :sswitch_1e
        0x589b15e -> :sswitch_1d
        0x94e04ec -> :sswitch_1c
    .end sparse-switch

    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
    .end packed-switch
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, " start: x: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lf2/n;->f:Lf2/r;

    .line 9
    .line 10
    iget v2, v1, Lf2/r;->e:F

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v2, " y: "

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget v1, v1, Lf2/r;->f:F

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, " end: x: "

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Lf2/n;->g:Lf2/r;

    .line 31
    .line 32
    iget v1, p0, Lf2/r;->e:F

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget p0, p0, Lf2/r;->f:F

    .line 41
    .line 42
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method
