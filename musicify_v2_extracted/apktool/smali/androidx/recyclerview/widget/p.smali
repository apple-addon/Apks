.class public Landroidx/recyclerview/widget/p;
.super Landroidx/recyclerview/widget/RecyclerView$m;
.source "MusicApp"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/p$f;,
        Landroidx/recyclerview/widget/p$e;,
        Landroidx/recyclerview/widget/p$d;,
        Landroidx/recyclerview/widget/p$g;
    }
.end annotation


# instance fields
.field public A:Landroid/graphics/Rect;

.field public B:J

.field public final a:Ljava/util/ArrayList;

.field public final b:[F

.field public c:Landroidx/recyclerview/widget/RecyclerView$D;

.field public d:F

.field public e:F

.field public f:F

.field public g:F

.field public h:F

.field public i:F

.field public j:F

.field public k:F

.field public l:I

.field public final m:Landroidx/recyclerview/widget/p$d;

.field public n:I

.field public o:I

.field public final p:Ljava/util/ArrayList;

.field public q:I

.field public r:Landroidx/recyclerview/widget/RecyclerView;

.field public final s:Landroidx/recyclerview/widget/p$a;

.field public t:Landroid/view/VelocityTracker;

.field public u:Ljava/util/ArrayList;

.field public v:Ljava/util/ArrayList;

.field public w:Landroid/view/View;

.field public x:Lx2/f;

.field public y:Landroidx/recyclerview/widget/p$e;

.field public final z:Landroidx/recyclerview/widget/p$b;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/p$d;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$m;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/recyclerview/widget/p;->a:Ljava/util/ArrayList;

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v0, v0, [F

    .line 13
    .line 14
    iput-object v0, p0, Landroidx/recyclerview/widget/p;->b:[F

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 18
    .line 19
    const/4 v1, -0x1

    .line 20
    iput v1, p0, Landroidx/recyclerview/widget/p;->l:I

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    iput v1, p0, Landroidx/recyclerview/widget/p;->n:I

    .line 24
    .line 25
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, Landroidx/recyclerview/widget/p;->p:Ljava/util/ArrayList;

    .line 31
    .line 32
    new-instance v1, Landroidx/recyclerview/widget/p$a;

    .line 33
    .line 34
    invoke-direct {v1, p0}, Landroidx/recyclerview/widget/p$a;-><init>(Landroidx/recyclerview/widget/p;)V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, Landroidx/recyclerview/widget/p;->s:Landroidx/recyclerview/widget/p$a;

    .line 38
    .line 39
    iput-object v0, p0, Landroidx/recyclerview/widget/p;->w:Landroid/view/View;

    .line 40
    .line 41
    new-instance v0, Landroidx/recyclerview/widget/p$b;

    .line 42
    .line 43
    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/p$b;-><init>(Landroidx/recyclerview/widget/p;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Landroidx/recyclerview/widget/p;->z:Landroidx/recyclerview/widget/p$b;

    .line 47
    .line 48
    iput-object p1, p0, Landroidx/recyclerview/widget/p;->m:Landroidx/recyclerview/widget/p$d;

    .line 49
    .line 50
    return-void
.end method

.method public static p(Landroid/view/View;FFFF)Z
    .locals 1

    .line 1
    cmpl-float v0, p1, p3

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-float v0, v0

    .line 10
    add-float/2addr p3, v0

    .line 11
    cmpg-float p1, p1, p3

    .line 12
    .line 13
    if-gtz p1, :cond_0

    .line 14
    .line 15
    cmpl-float p1, p2, p4

    .line 16
    .line 17
    if-ltz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    int-to-float p0, p0

    .line 24
    add-float/2addr p4, p0

    .line 25
    cmpg-float p0, p2, p4

    .line 26
    .line 27
    if-gtz p0, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
.end method


# virtual methods
.method public final b(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/p;->r(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->N(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    if-ne p1, v0, :cond_1

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    invoke-virtual {p0, p1, v1}, Landroidx/recyclerview/widget/p;->s(Landroidx/recyclerview/widget/RecyclerView$D;I)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-virtual {p0, p1, v1}, Landroidx/recyclerview/widget/p;->m(Landroidx/recyclerview/widget/RecyclerView$D;Z)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Landroidx/recyclerview/widget/p;->a:Ljava/util/ArrayList;

    .line 29
    .line 30
    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v0, p0, Landroidx/recyclerview/widget/p;->m:Landroidx/recyclerview/widget/p$d;

    .line 39
    .line 40
    iget-object p0, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 41
    .line 42
    invoke-virtual {v0, p0, p1}, Landroidx/recyclerview/widget/p$d;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    :goto_0
    return-void
.end method

.method public final d(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Rect;->setEmpty()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final g(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 16
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, v0, Landroidx/recyclerview/widget/p;->b:[F

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/p;->o([F)V

    .line 11
    .line 12
    .line 13
    aget v3, v1, v2

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    aget v1, v1, v4

    .line 17
    .line 18
    move v8, v1

    .line 19
    move v9, v3

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v3, 0x0

    .line 22
    move v8, v3

    .line 23
    move v9, v8

    .line 24
    :goto_0
    iget-object v10, v0, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 25
    .line 26
    iget-object v11, v0, Landroidx/recyclerview/widget/p;->p:Ljava/util/ArrayList;

    .line 27
    .line 28
    iget v12, v0, Landroidx/recyclerview/widget/p;->n:I

    .line 29
    .line 30
    iget-object v0, v0, Landroidx/recyclerview/widget/p;->m:Landroidx/recyclerview/widget/p$d;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v13

    .line 39
    move v14, v2

    .line 40
    :goto_1
    if-ge v14, v13, :cond_3

    .line 41
    .line 42
    invoke-interface {v11, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Landroidx/recyclerview/widget/p$f;

    .line 47
    .line 48
    iget v2, v1, Landroidx/recyclerview/widget/p$f;->a:F

    .line 49
    .line 50
    iget v3, v1, Landroidx/recyclerview/widget/p$f;->c:F

    .line 51
    .line 52
    cmpl-float v4, v2, v3

    .line 53
    .line 54
    iget-object v5, v1, Landroidx/recyclerview/widget/p$f;->e:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 55
    .line 56
    if-nez v4, :cond_1

    .line 57
    .line 58
    iget-object v2, v5, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 59
    .line 60
    invoke-virtual {v2}, Landroid/view/View;->getTranslationX()F

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    iput v2, v1, Landroidx/recyclerview/widget/p$f;->j:F

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_1
    iget v4, v1, Landroidx/recyclerview/widget/p$f;->y:F

    .line 68
    .line 69
    invoke-static {v3, v2, v4, v2}, LI6/P;->a(FFFF)F

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    iput v2, v1, Landroidx/recyclerview/widget/p$f;->j:F

    .line 74
    .line 75
    :goto_2
    iget v2, v1, Landroidx/recyclerview/widget/p$f;->b:F

    .line 76
    .line 77
    iget v3, v1, Landroidx/recyclerview/widget/p$f;->d:F

    .line 78
    .line 79
    cmpl-float v4, v2, v3

    .line 80
    .line 81
    if-nez v4, :cond_2

    .line 82
    .line 83
    iget-object v2, v5, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 84
    .line 85
    invoke-virtual {v2}, Landroid/view/View;->getTranslationY()F

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    iput v2, v1, Landroidx/recyclerview/widget/p$f;->k:F

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_2
    iget v4, v1, Landroidx/recyclerview/widget/p$f;->y:F

    .line 93
    .line 94
    invoke-static {v3, v2, v4, v2}, LI6/P;->a(FFFF)F

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    iput v2, v1, Landroidx/recyclerview/widget/p$f;->k:F

    .line 99
    .line 100
    :goto_3
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    .line 101
    .line 102
    .line 103
    move-result v15

    .line 104
    iget v4, v1, Landroidx/recyclerview/widget/p$f;->j:F

    .line 105
    .line 106
    iget v5, v1, Landroidx/recyclerview/widget/p$f;->k:F

    .line 107
    .line 108
    iget-object v3, v1, Landroidx/recyclerview/widget/p$f;->e:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 109
    .line 110
    iget v6, v1, Landroidx/recyclerview/widget/p$f;->f:I

    .line 111
    .line 112
    const/4 v7, 0x0

    .line 113
    move-object/from16 v1, p1

    .line 114
    .line 115
    move-object/from16 v2, p2

    .line 116
    .line 117
    invoke-virtual/range {v0 .. v7}, Landroidx/recyclerview/widget/p$d;->o(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FFIZ)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1, v15}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 121
    .line 122
    .line 123
    add-int/lit8 v14, v14, 0x1

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_3
    move-object/from16 v1, p1

    .line 127
    .line 128
    if-eqz v10, :cond_4

    .line 129
    .line 130
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 131
    .line 132
    .line 133
    move-result v11

    .line 134
    const/4 v7, 0x1

    .line 135
    move-object/from16 v2, p2

    .line 136
    .line 137
    move v5, v8

    .line 138
    move v4, v9

    .line 139
    move-object v3, v10

    .line 140
    move v6, v12

    .line 141
    invoke-virtual/range {v0 .. v7}, Landroidx/recyclerview/widget/p$d;->o(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FFIZ)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v1, v11}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 145
    .line 146
    .line 147
    :cond_4
    return-void
.end method

.method public final h(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 4
    .line 5
    const/4 v7, 0x0

    .line 6
    const/4 v8, 0x1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v1, v0, Landroidx/recyclerview/widget/p;->b:[F

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/p;->o([F)V

    .line 12
    .line 13
    .line 14
    aget v2, v1, v7

    .line 15
    .line 16
    aget v1, v1, v8

    .line 17
    .line 18
    :goto_0
    move v9, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    goto :goto_0

    .line 22
    :goto_1
    iget-object v10, v0, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 23
    .line 24
    iget-object v11, v0, Landroidx/recyclerview/widget/p;->p:Ljava/util/ArrayList;

    .line 25
    .line 26
    iget v12, v0, Landroidx/recyclerview/widget/p;->n:I

    .line 27
    .line 28
    iget-object v0, v0, Landroidx/recyclerview/widget/p;->m:Landroidx/recyclerview/widget/p$d;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 34
    .line 35
    .line 36
    move-result v13

    .line 37
    move v14, v7

    .line 38
    :goto_2
    if-ge v14, v13, :cond_1

    .line 39
    .line 40
    invoke-interface {v11, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroidx/recyclerview/widget/p$f;

    .line 45
    .line 46
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    .line 47
    .line 48
    .line 49
    move-result v15

    .line 50
    iget-object v3, v1, Landroidx/recyclerview/widget/p$f;->e:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 51
    .line 52
    iget v4, v1, Landroidx/recyclerview/widget/p$f;->k:F

    .line 53
    .line 54
    iget v5, v1, Landroidx/recyclerview/widget/p$f;->f:I

    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    move-object/from16 v1, p1

    .line 58
    .line 59
    move-object/from16 v2, p2

    .line 60
    .line 61
    invoke-virtual/range {v0 .. v6}, Landroidx/recyclerview/widget/p$d;->p(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FIZ)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, v15}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 65
    .line 66
    .line 67
    add-int/lit8 v14, v14, 0x1

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_1
    move-object/from16 v1, p1

    .line 71
    .line 72
    if-eqz v10, :cond_2

    .line 73
    .line 74
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 75
    .line 76
    .line 77
    move-result v14

    .line 78
    const/4 v6, 0x1

    .line 79
    move-object/from16 v2, p2

    .line 80
    .line 81
    move v4, v9

    .line 82
    move-object v3, v10

    .line 83
    move v5, v12

    .line 84
    invoke-virtual/range {v0 .. v6}, Landroidx/recyclerview/widget/p$d;->p(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FIZ)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, v14}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 88
    .line 89
    .line 90
    :cond_2
    sub-int/2addr v13, v8

    .line 91
    :goto_3
    if-ltz v13, :cond_5

    .line 92
    .line 93
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Landroidx/recyclerview/widget/p$f;

    .line 98
    .line 99
    iget-boolean v1, v0, Landroidx/recyclerview/widget/p$f;->x:Z

    .line 100
    .line 101
    if-eqz v1, :cond_3

    .line 102
    .line 103
    iget-boolean v0, v0, Landroidx/recyclerview/widget/p$f;->h:Z

    .line 104
    .line 105
    if-nez v0, :cond_3

    .line 106
    .line 107
    invoke-interface {v11, v13}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    goto :goto_4

    .line 111
    :cond_3
    if-nez v1, :cond_4

    .line 112
    .line 113
    move v7, v8

    .line 114
    :cond_4
    :goto_4
    add-int/lit8 v13, v13, -0x1

    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_5
    if-eqz v7, :cond_6

    .line 118
    .line 119
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->invalidate()V

    .line 120
    .line 121
    .line 122
    :cond_6
    return-void
.end method

.method public final i(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/p;->z:Landroidx/recyclerview/widget/p$b;

    .line 8
    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->i0(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->k0(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 20
    .line 21
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->i0:Ljava/util/ArrayList;

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v0, p0, Landroidx/recyclerview/widget/p;->p:Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    add-int/lit8 v2, v2, -0x1

    .line 36
    .line 37
    :goto_1
    const/4 v3, 0x0

    .line 38
    if-ltz v2, :cond_2

    .line 39
    .line 40
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Landroidx/recyclerview/widget/p$f;

    .line 45
    .line 46
    iget-object v4, v3, Landroidx/recyclerview/widget/p$f;->g:Landroid/animation/ValueAnimator;

    .line 47
    .line 48
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->cancel()V

    .line 49
    .line 50
    .line 51
    iget-object v4, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 52
    .line 53
    iget-object v3, v3, Landroidx/recyclerview/widget/p$f;->e:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 54
    .line 55
    iget-object v5, p0, Landroidx/recyclerview/widget/p;->m:Landroidx/recyclerview/widget/p$d;

    .line 56
    .line 57
    invoke-virtual {v5, v4, v3}, Landroidx/recyclerview/widget/p$d;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 58
    .line 59
    .line 60
    add-int/lit8 v2, v2, -0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 64
    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    iput-object v0, p0, Landroidx/recyclerview/widget/p;->w:Landroid/view/View;

    .line 68
    .line 69
    iget-object v2, p0, Landroidx/recyclerview/widget/p;->t:Landroid/view/VelocityTracker;

    .line 70
    .line 71
    if-eqz v2, :cond_3

    .line 72
    .line 73
    invoke-virtual {v2}, Landroid/view/VelocityTracker;->recycle()V

    .line 74
    .line 75
    .line 76
    iput-object v0, p0, Landroidx/recyclerview/widget/p;->t:Landroid/view/VelocityTracker;

    .line 77
    .line 78
    :cond_3
    iget-object v2, p0, Landroidx/recyclerview/widget/p;->y:Landroidx/recyclerview/widget/p$e;

    .line 79
    .line 80
    if-eqz v2, :cond_4

    .line 81
    .line 82
    iput-boolean v3, v2, Landroidx/recyclerview/widget/p$e;->a:Z

    .line 83
    .line 84
    iput-object v0, p0, Landroidx/recyclerview/widget/p;->y:Landroidx/recyclerview/widget/p$e;

    .line 85
    .line 86
    :cond_4
    iget-object v2, p0, Landroidx/recyclerview/widget/p;->x:Lx2/f;

    .line 87
    .line 88
    if-eqz v2, :cond_5

    .line 89
    .line 90
    iput-object v0, p0, Landroidx/recyclerview/widget/p;->x:Lx2/f;

    .line 91
    .line 92
    :cond_5
    iput-object p1, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 93
    .line 94
    if-eqz p1, :cond_6

    .line 95
    .line 96
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    const v0, 0x7f0701c6

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    iput v0, p0, Landroidx/recyclerview/widget/p;->f:F

    .line 108
    .line 109
    const v0, 0x7f0701c5

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    iput p1, p0, Landroidx/recyclerview/widget/p;->g:F

    .line 117
    .line 118
    iget-object p1, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 119
    .line 120
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    iput p1, p0, Landroidx/recyclerview/widget/p;->q:I

    .line 133
    .line 134
    iget-object p1, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 135
    .line 136
    invoke-virtual {p1, p0}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 137
    .line 138
    .line 139
    iget-object p1, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 140
    .line 141
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->i(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 142
    .line 143
    .line 144
    iget-object p1, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 145
    .line 146
    invoke-virtual {p1, p0}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroidx/recyclerview/widget/RecyclerView$p;)V

    .line 147
    .line 148
    .line 149
    new-instance p1, Landroidx/recyclerview/widget/p$e;

    .line 150
    .line 151
    invoke-direct {p1, p0}, Landroidx/recyclerview/widget/p$e;-><init>(Landroidx/recyclerview/widget/p;)V

    .line 152
    .line 153
    .line 154
    iput-object p1, p0, Landroidx/recyclerview/widget/p;->y:Landroidx/recyclerview/widget/p$e;

    .line 155
    .line 156
    new-instance p1, Lx2/f;

    .line 157
    .line 158
    iget-object v0, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 159
    .line 160
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    iget-object v1, p0, Landroidx/recyclerview/widget/p;->y:Landroidx/recyclerview/widget/p$e;

    .line 165
    .line 166
    invoke-direct {p1, v0, v1}, Lx2/f;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    .line 167
    .line 168
    .line 169
    iput-object p1, p0, Landroidx/recyclerview/widget/p;->x:Lx2/f;

    .line 170
    .line 171
    :cond_6
    :goto_2
    return-void
.end method

.method public final j(Landroidx/recyclerview/widget/RecyclerView$D;I)I
    .locals 8

    .line 1
    and-int/lit8 v0, p2, 0xc

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget v0, p0, Landroidx/recyclerview/widget/p;->h:F

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    cmpl-float v0, v0, v1

    .line 9
    .line 10
    const/4 v2, 0x4

    .line 11
    const/16 v3, 0x8

    .line 12
    .line 13
    if-lez v0, :cond_0

    .line 14
    .line 15
    move v0, v3

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v0, v2

    .line 18
    :goto_0
    iget-object v4, p0, Landroidx/recyclerview/widget/p;->t:Landroid/view/VelocityTracker;

    .line 19
    .line 20
    iget-object v5, p0, Landroidx/recyclerview/widget/p;->m:Landroidx/recyclerview/widget/p$d;

    .line 21
    .line 22
    if-eqz v4, :cond_2

    .line 23
    .line 24
    iget v6, p0, Landroidx/recyclerview/widget/p;->l:I

    .line 25
    .line 26
    const/4 v7, -0x1

    .line 27
    if-le v6, v7, :cond_2

    .line 28
    .line 29
    iget v6, p0, Landroidx/recyclerview/widget/p;->g:F

    .line 30
    .line 31
    invoke-virtual {v5, v6}, Landroidx/recyclerview/widget/p$d;->j(F)F

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    const/16 v7, 0x3e8

    .line 36
    .line 37
    invoke-virtual {v4, v7, v6}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 38
    .line 39
    .line 40
    iget-object v4, p0, Landroidx/recyclerview/widget/p;->t:Landroid/view/VelocityTracker;

    .line 41
    .line 42
    iget v6, p0, Landroidx/recyclerview/widget/p;->l:I

    .line 43
    .line 44
    invoke-virtual {v4, v6}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    iget-object v6, p0, Landroidx/recyclerview/widget/p;->t:Landroid/view/VelocityTracker;

    .line 49
    .line 50
    iget v7, p0, Landroidx/recyclerview/widget/p;->l:I

    .line 51
    .line 52
    invoke-virtual {v6, v7}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    cmpl-float v1, v4, v1

    .line 57
    .line 58
    if-lez v1, :cond_1

    .line 59
    .line 60
    move v2, v3

    .line 61
    :cond_1
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    and-int v3, v2, p2

    .line 66
    .line 67
    if-eqz v3, :cond_2

    .line 68
    .line 69
    if-ne v0, v2, :cond_2

    .line 70
    .line 71
    iget v3, p0, Landroidx/recyclerview/widget/p;->f:F

    .line 72
    .line 73
    invoke-virtual {v5, v3}, Landroidx/recyclerview/widget/p$d;->h(F)F

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    cmpl-float v3, v1, v3

    .line 78
    .line 79
    if-ltz v3, :cond_2

    .line 80
    .line 81
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    cmpl-float v1, v1, v3

    .line 86
    .line 87
    if-lez v1, :cond_2

    .line 88
    .line 89
    return v2

    .line 90
    :cond_2
    iget-object v1, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 91
    .line 92
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    int-to-float v1, v1

    .line 97
    invoke-virtual {v5, p1}, Landroidx/recyclerview/widget/p$d;->i(Landroidx/recyclerview/widget/RecyclerView$D;)F

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    mul-float/2addr p1, v1

    .line 102
    and-int/2addr p2, v0

    .line 103
    if-eqz p2, :cond_3

    .line 104
    .line 105
    iget p0, p0, Landroidx/recyclerview/widget/p;->h:F

    .line 106
    .line 107
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    cmpl-float p0, p0, p1

    .line 112
    .line 113
    if-lez p0, :cond_3

    .line 114
    .line 115
    return v0

    .line 116
    :cond_3
    const/4 p0, 0x0

    .line 117
    return p0
.end method

.method public final k(IILandroid/view/MotionEvent;)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 3
    .line 4
    if-nez v1, :cond_e

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-ne p1, v1, :cond_e

    .line 8
    .line 9
    iget p1, p0, Landroidx/recyclerview/widget/p;->n:I

    .line 10
    .line 11
    if-eq p1, v1, :cond_e

    .line 12
    .line 13
    iget-object p1, p0, Landroidx/recyclerview/widget/p;->m:Landroidx/recyclerview/widget/p$d;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroidx/recyclerview/widget/p$d;->l()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    goto/16 :goto_1

    .line 22
    .line 23
    :cond_0
    iget-object v2, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 24
    .line 25
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->getScrollState()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-ne v2, v0, :cond_1

    .line 30
    .line 31
    goto/16 :goto_1

    .line 32
    .line 33
    :cond_1
    iget-object v2, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 34
    .line 35
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget v3, p0, Landroidx/recyclerview/widget/p;->l:I

    .line 40
    .line 41
    const/4 v4, -0x1

    .line 42
    const/4 v5, 0x0

    .line 43
    if-ne v3, v4, :cond_2

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-virtual {p3, v3}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-virtual {p3, v3}, Landroid/view/MotionEvent;->getX(I)F

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    iget v6, p0, Landroidx/recyclerview/widget/p;->d:F

    .line 55
    .line 56
    sub-float/2addr v4, v6

    .line 57
    invoke-virtual {p3, v3}, Landroid/view/MotionEvent;->getY(I)F

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    iget v6, p0, Landroidx/recyclerview/widget/p;->e:F

    .line 62
    .line 63
    sub-float/2addr v3, v6

    .line 64
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    iget v6, p0, Landroidx/recyclerview/widget/p;->q:I

    .line 73
    .line 74
    int-to-float v6, v6

    .line 75
    cmpg-float v7, v4, v6

    .line 76
    .line 77
    if-gez v7, :cond_3

    .line 78
    .line 79
    cmpg-float v6, v3, v6

    .line 80
    .line 81
    if-gez v6, :cond_3

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    cmpl-float v6, v4, v3

    .line 85
    .line 86
    if-lez v6, :cond_4

    .line 87
    .line 88
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$n;->r()Z

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    if-eqz v6, :cond_4

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_4
    cmpl-float v3, v3, v4

    .line 96
    .line 97
    if-lez v3, :cond_5

    .line 98
    .line 99
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$n;->s()Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_5

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_5
    invoke-virtual {p0, p3}, Landroidx/recyclerview/widget/p;->n(Landroid/view/MotionEvent;)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    if-nez v2, :cond_6

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_6
    iget-object v3, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 114
    .line 115
    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/RecyclerView;->N(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    :goto_0
    if-nez v5, :cond_7

    .line 120
    .line 121
    goto/16 :goto_1

    .line 122
    .line 123
    :cond_7
    iget-object v2, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 124
    .line 125
    invoke-virtual {p1, v2, v5}, Landroidx/recyclerview/widget/p$d;->g(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    sget-object v3, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 130
    .line 131
    invoke-virtual {v2}, Landroid/view/View;->getLayoutDirection()I

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    invoke-static {p1, v2}, Landroidx/recyclerview/widget/p$d;->d(II)I

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    const v2, 0xff00

    .line 140
    .line 141
    .line 142
    and-int/2addr p1, v2

    .line 143
    shr-int/lit8 p1, p1, 0x8

    .line 144
    .line 145
    if-nez p1, :cond_8

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_8
    invoke-virtual {p3, p2}, Landroid/view/MotionEvent;->getX(I)F

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    invoke-virtual {p3, p2}, Landroid/view/MotionEvent;->getY(I)F

    .line 153
    .line 154
    .line 155
    move-result p2

    .line 156
    iget v3, p0, Landroidx/recyclerview/widget/p;->d:F

    .line 157
    .line 158
    sub-float/2addr v2, v3

    .line 159
    iget v3, p0, Landroidx/recyclerview/widget/p;->e:F

    .line 160
    .line 161
    sub-float/2addr p2, v3

    .line 162
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 163
    .line 164
    .line 165
    move-result v3

    .line 166
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    iget v6, p0, Landroidx/recyclerview/widget/p;->q:I

    .line 171
    .line 172
    int-to-float v6, v6

    .line 173
    cmpg-float v7, v3, v6

    .line 174
    .line 175
    if-gez v7, :cond_9

    .line 176
    .line 177
    cmpg-float v6, v4, v6

    .line 178
    .line 179
    if-gez v6, :cond_9

    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_9
    cmpl-float v3, v3, v4

    .line 183
    .line 184
    const/4 v4, 0x0

    .line 185
    if-lez v3, :cond_b

    .line 186
    .line 187
    cmpg-float p2, v2, v4

    .line 188
    .line 189
    if-gez p2, :cond_a

    .line 190
    .line 191
    and-int/lit8 p2, p1, 0x4

    .line 192
    .line 193
    if-nez p2, :cond_a

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_a
    cmpl-float p2, v2, v4

    .line 197
    .line 198
    if-lez p2, :cond_d

    .line 199
    .line 200
    and-int/lit8 p1, p1, 0x8

    .line 201
    .line 202
    if-nez p1, :cond_d

    .line 203
    .line 204
    goto :goto_1

    .line 205
    :cond_b
    cmpg-float v2, p2, v4

    .line 206
    .line 207
    if-gez v2, :cond_c

    .line 208
    .line 209
    and-int/lit8 v2, p1, 0x1

    .line 210
    .line 211
    if-nez v2, :cond_c

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_c
    cmpl-float p2, p2, v4

    .line 215
    .line 216
    if-lez p2, :cond_d

    .line 217
    .line 218
    and-int/2addr p1, v1

    .line 219
    if-nez p1, :cond_d

    .line 220
    .line 221
    goto :goto_1

    .line 222
    :cond_d
    iput v4, p0, Landroidx/recyclerview/widget/p;->i:F

    .line 223
    .line 224
    iput v4, p0, Landroidx/recyclerview/widget/p;->h:F

    .line 225
    .line 226
    const/4 p1, 0x0

    .line 227
    invoke-virtual {p3, p1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 228
    .line 229
    .line 230
    move-result p1

    .line 231
    iput p1, p0, Landroidx/recyclerview/widget/p;->l:I

    .line 232
    .line 233
    invoke-virtual {p0, v5, v0}, Landroidx/recyclerview/widget/p;->s(Landroidx/recyclerview/widget/RecyclerView$D;I)V

    .line 234
    .line 235
    .line 236
    :cond_e
    :goto_1
    return-void
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)I
    .locals 8

    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget v0, p0, Landroidx/recyclerview/widget/p;->i:F

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    cmpl-float v0, v0, v1

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    const/4 v3, 0x2

    .line 12
    if-lez v0, :cond_0

    .line 13
    .line 14
    move v0, v3

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v0, v2

    .line 17
    :goto_0
    iget-object v4, p0, Landroidx/recyclerview/widget/p;->t:Landroid/view/VelocityTracker;

    .line 18
    .line 19
    iget-object v5, p0, Landroidx/recyclerview/widget/p;->m:Landroidx/recyclerview/widget/p$d;

    .line 20
    .line 21
    if-eqz v4, :cond_2

    .line 22
    .line 23
    iget v6, p0, Landroidx/recyclerview/widget/p;->l:I

    .line 24
    .line 25
    const/4 v7, -0x1

    .line 26
    if-le v6, v7, :cond_2

    .line 27
    .line 28
    iget v6, p0, Landroidx/recyclerview/widget/p;->g:F

    .line 29
    .line 30
    invoke-virtual {v5, v6}, Landroidx/recyclerview/widget/p$d;->j(F)F

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    const/16 v7, 0x3e8

    .line 35
    .line 36
    invoke-virtual {v4, v7, v6}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 37
    .line 38
    .line 39
    iget-object v4, p0, Landroidx/recyclerview/widget/p;->t:Landroid/view/VelocityTracker;

    .line 40
    .line 41
    iget v6, p0, Landroidx/recyclerview/widget/p;->l:I

    .line 42
    .line 43
    invoke-virtual {v4, v6}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    iget-object v6, p0, Landroidx/recyclerview/widget/p;->t:Landroid/view/VelocityTracker;

    .line 48
    .line 49
    iget v7, p0, Landroidx/recyclerview/widget/p;->l:I

    .line 50
    .line 51
    invoke-virtual {v6, v7}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    cmpl-float v1, v6, v1

    .line 56
    .line 57
    if-lez v1, :cond_1

    .line 58
    .line 59
    move v2, v3

    .line 60
    :cond_1
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    and-int v3, v2, p2

    .line 65
    .line 66
    if-eqz v3, :cond_2

    .line 67
    .line 68
    if-ne v2, v0, :cond_2

    .line 69
    .line 70
    iget v3, p0, Landroidx/recyclerview/widget/p;->f:F

    .line 71
    .line 72
    invoke-virtual {v5, v3}, Landroidx/recyclerview/widget/p$d;->h(F)F

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    cmpl-float v3, v1, v3

    .line 77
    .line 78
    if-ltz v3, :cond_2

    .line 79
    .line 80
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    cmpl-float v1, v1, v3

    .line 85
    .line 86
    if-lez v1, :cond_2

    .line 87
    .line 88
    return v2

    .line 89
    :cond_2
    iget-object v1, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 90
    .line 91
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    int-to-float v1, v1

    .line 96
    invoke-virtual {v5, p1}, Landroidx/recyclerview/widget/p$d;->i(Landroidx/recyclerview/widget/RecyclerView$D;)F

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    mul-float/2addr p1, v1

    .line 101
    and-int/2addr p2, v0

    .line 102
    if-eqz p2, :cond_3

    .line 103
    .line 104
    iget p0, p0, Landroidx/recyclerview/widget/p;->i:F

    .line 105
    .line 106
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 107
    .line 108
    .line 109
    move-result p0

    .line 110
    cmpl-float p0, p0, p1

    .line 111
    .line 112
    if-lez p0, :cond_3

    .line 113
    .line 114
    return v0

    .line 115
    :cond_3
    const/4 p0, 0x0

    .line 116
    return p0
.end method

.method public final m(Landroidx/recyclerview/widget/RecyclerView$D;Z)V
    .locals 3

    .line 1
    iget-object p0, p0, Landroidx/recyclerview/widget/p;->p:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    :goto_0
    if-ltz v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Landroidx/recyclerview/widget/p$f;

    .line 16
    .line 17
    iget-object v2, v1, Landroidx/recyclerview/widget/p$f;->e:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 18
    .line 19
    if-ne v2, p1, :cond_1

    .line 20
    .line 21
    iget-boolean p1, v1, Landroidx/recyclerview/widget/p$f;->l:Z

    .line 22
    .line 23
    or-int/2addr p1, p2

    .line 24
    iput-boolean p1, v1, Landroidx/recyclerview/widget/p$f;->l:Z

    .line 25
    .line 26
    iget-boolean p1, v1, Landroidx/recyclerview/widget/p$f;->x:Z

    .line 27
    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    iget-object p1, v1, Landroidx/recyclerview/widget/p$f;->g:Landroid/animation/ValueAnimator;

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    add-int/lit8 v0, v0, -0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    return-void
.end method

.method public final n(Landroid/view/MotionEvent;)Landroid/view/View;
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget-object v1, p0, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget v2, p0, Landroidx/recyclerview/widget/p;->j:F

    .line 14
    .line 15
    iget v3, p0, Landroidx/recyclerview/widget/p;->h:F

    .line 16
    .line 17
    add-float/2addr v2, v3

    .line 18
    iget v3, p0, Landroidx/recyclerview/widget/p;->k:F

    .line 19
    .line 20
    iget v4, p0, Landroidx/recyclerview/widget/p;->i:F

    .line 21
    .line 22
    add-float/2addr v3, v4

    .line 23
    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 24
    .line 25
    invoke-static {v1, v0, p1, v2, v3}, Landroidx/recyclerview/widget/p;->p(Landroid/view/View;FFFF)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    return-object v1

    .line 32
    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/p;->p:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    add-int/lit8 v2, v2, -0x1

    .line 39
    .line 40
    :goto_0
    if-ltz v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Landroidx/recyclerview/widget/p$f;

    .line 47
    .line 48
    iget-object v4, v3, Landroidx/recyclerview/widget/p$f;->e:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 49
    .line 50
    iget-object v4, v4, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 51
    .line 52
    iget v5, v3, Landroidx/recyclerview/widget/p$f;->j:F

    .line 53
    .line 54
    iget v3, v3, Landroidx/recyclerview/widget/p$f;->k:F

    .line 55
    .line 56
    invoke-static {v4, v0, p1, v5, v3}, Landroidx/recyclerview/widget/p;->p(Landroid/view/View;FFFF)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_1

    .line 61
    .line 62
    return-object v4

    .line 63
    :cond_1
    add-int/lit8 v2, v2, -0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    iget-object p0, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 67
    .line 68
    invoke-virtual {p0, v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->E(FF)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method

.method public final o([F)V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/p;->o:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0xc

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget v0, p0, Landroidx/recyclerview/widget/p;->j:F

    .line 9
    .line 10
    iget v2, p0, Landroidx/recyclerview/widget/p;->h:F

    .line 11
    .line 12
    add-float/2addr v0, v2

    .line 13
    iget-object v2, p0, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 14
    .line 15
    iget-object v2, v2, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    int-to-float v2, v2

    .line 22
    sub-float/2addr v0, v2

    .line 23
    aput v0, p1, v1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 27
    .line 28
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getTranslationX()F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    aput v0, p1, v1

    .line 35
    .line 36
    :goto_0
    iget v0, p0, Landroidx/recyclerview/widget/p;->o:I

    .line 37
    .line 38
    and-int/lit8 v0, v0, 0x3

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iget v0, p0, Landroidx/recyclerview/widget/p;->k:F

    .line 44
    .line 45
    iget v2, p0, Landroidx/recyclerview/widget/p;->i:F

    .line 46
    .line 47
    add-float/2addr v0, v2

    .line 48
    iget-object p0, p0, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 49
    .line 50
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    int-to-float p0, p0

    .line 57
    sub-float/2addr v0, p0

    .line 58
    aput v0, p1, v1

    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    iget-object p0, p0, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 62
    .line 63
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 64
    .line 65
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    aput p0, p1, v1

    .line 70
    .line 71
    return-void
.end method

.method public final q(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    iget-object v1, v0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/view/View;->isLayoutRequested()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto/16 :goto_5

    .line 14
    .line 15
    :cond_0
    iget v1, v0, Landroidx/recyclerview/widget/p;->n:I

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    if-eq v1, v3, :cond_1

    .line 19
    .line 20
    goto/16 :goto_5

    .line 21
    .line 22
    :cond_1
    iget-object v1, v0, Landroidx/recyclerview/widget/p;->m:Landroidx/recyclerview/widget/p$d;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/p$d;->f(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 25
    .line 26
    .line 27
    iget v4, v0, Landroidx/recyclerview/widget/p;->j:F

    .line 28
    .line 29
    iget v5, v0, Landroidx/recyclerview/widget/p;->h:F

    .line 30
    .line 31
    add-float/2addr v4, v5

    .line 32
    float-to-int v6, v4

    .line 33
    iget v4, v0, Landroidx/recyclerview/widget/p;->k:F

    .line 34
    .line 35
    iget v5, v0, Landroidx/recyclerview/widget/p;->i:F

    .line 36
    .line 37
    add-float/2addr v4, v5

    .line 38
    float-to-int v7, v4

    .line 39
    iget-object v4, v2, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 40
    .line 41
    invoke-virtual {v4}, Landroid/view/View;->getTop()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    sub-int v4, v7, v4

    .line 46
    .line 47
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    int-to-float v4, v4

    .line 52
    iget-object v5, v2, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 53
    .line 54
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    int-to-float v8, v8

    .line 59
    const/high16 v9, 0x3f000000    # 0.5f

    .line 60
    .line 61
    mul-float/2addr v8, v9

    .line 62
    cmpg-float v4, v4, v8

    .line 63
    .line 64
    if-gez v4, :cond_2

    .line 65
    .line 66
    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    sub-int v4, v6, v4

    .line 71
    .line 72
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    int-to-float v4, v4

    .line 77
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    int-to-float v8, v8

    .line 82
    mul-float/2addr v8, v9

    .line 83
    cmpg-float v4, v4, v8

    .line 84
    .line 85
    if-gez v4, :cond_2

    .line 86
    .line 87
    goto/16 :goto_5

    .line 88
    .line 89
    :cond_2
    iget-object v4, v0, Landroidx/recyclerview/widget/p;->u:Ljava/util/ArrayList;

    .line 90
    .line 91
    if-nez v4, :cond_3

    .line 92
    .line 93
    new-instance v4, Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 96
    .line 97
    .line 98
    iput-object v4, v0, Landroidx/recyclerview/widget/p;->u:Ljava/util/ArrayList;

    .line 99
    .line 100
    new-instance v4, Ljava/util/ArrayList;

    .line 101
    .line 102
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 103
    .line 104
    .line 105
    iput-object v4, v0, Landroidx/recyclerview/widget/p;->v:Ljava/util/ArrayList;

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_3
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 109
    .line 110
    .line 111
    iget-object v4, v0, Landroidx/recyclerview/widget/p;->v:Ljava/util/ArrayList;

    .line 112
    .line 113
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 114
    .line 115
    .line 116
    :goto_0
    iget v4, v0, Landroidx/recyclerview/widget/p;->j:F

    .line 117
    .line 118
    iget v8, v0, Landroidx/recyclerview/widget/p;->h:F

    .line 119
    .line 120
    add-float/2addr v4, v8

    .line 121
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    iget v8, v0, Landroidx/recyclerview/widget/p;->k:F

    .line 126
    .line 127
    iget v9, v0, Landroidx/recyclerview/widget/p;->i:F

    .line 128
    .line 129
    add-float/2addr v8, v9

    .line 130
    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    .line 131
    .line 132
    .line 133
    move-result v8

    .line 134
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 135
    .line 136
    .line 137
    move-result v9

    .line 138
    add-int/2addr v9, v4

    .line 139
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    add-int/2addr v10, v8

    .line 144
    add-int v11, v4, v9

    .line 145
    .line 146
    div-int/2addr v11, v3

    .line 147
    add-int v12, v8, v10

    .line 148
    .line 149
    div-int/2addr v12, v3

    .line 150
    iget-object v13, v0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 151
    .line 152
    invoke-virtual {v13}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 153
    .line 154
    .line 155
    move-result-object v13

    .line 156
    invoke-virtual {v13}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 157
    .line 158
    .line 159
    move-result v14

    .line 160
    move/from16 v16, v3

    .line 161
    .line 162
    const/4 v3, 0x0

    .line 163
    :goto_1
    if-ge v3, v14, :cond_9

    .line 164
    .line 165
    invoke-virtual {v13, v3}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object v15

    .line 169
    if-ne v15, v5, :cond_6

    .line 170
    .line 171
    move/from16 v17, v3

    .line 172
    .line 173
    :cond_4
    :goto_2
    move/from16 v18, v4

    .line 174
    .line 175
    move-object/from16 v19, v5

    .line 176
    .line 177
    :cond_5
    move/from16 v20, v8

    .line 178
    .line 179
    goto/16 :goto_4

    .line 180
    .line 181
    :cond_6
    move/from16 v17, v3

    .line 182
    .line 183
    invoke-virtual {v15}, Landroid/view/View;->getBottom()I

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    if-lt v3, v8, :cond_4

    .line 188
    .line 189
    invoke-virtual {v15}, Landroid/view/View;->getTop()I

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    if-gt v3, v10, :cond_4

    .line 194
    .line 195
    invoke-virtual {v15}, Landroid/view/View;->getRight()I

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    if-lt v3, v4, :cond_4

    .line 200
    .line 201
    invoke-virtual {v15}, Landroid/view/View;->getLeft()I

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    if-le v3, v9, :cond_7

    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_7
    iget-object v3, v0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 209
    .line 210
    invoke-virtual {v3, v15}, Landroidx/recyclerview/widget/RecyclerView;->N(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    move/from16 v18, v4

    .line 215
    .line 216
    iget-object v4, v0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 217
    .line 218
    move-object/from16 v19, v5

    .line 219
    .line 220
    iget-object v5, v0, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 221
    .line 222
    invoke-virtual {v1, v4, v5, v3}, Landroidx/recyclerview/widget/p$d;->a(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;Landroidx/recyclerview/widget/RecyclerView$D;)Z

    .line 223
    .line 224
    .line 225
    move-result v4

    .line 226
    if-eqz v4, :cond_5

    .line 227
    .line 228
    invoke-virtual {v15}, Landroid/view/View;->getLeft()I

    .line 229
    .line 230
    .line 231
    move-result v4

    .line 232
    invoke-virtual {v15}, Landroid/view/View;->getRight()I

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    add-int/2addr v5, v4

    .line 237
    div-int/lit8 v5, v5, 0x2

    .line 238
    .line 239
    sub-int v4, v11, v5

    .line 240
    .line 241
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 242
    .line 243
    .line 244
    move-result v4

    .line 245
    invoke-virtual {v15}, Landroid/view/View;->getTop()I

    .line 246
    .line 247
    .line 248
    move-result v5

    .line 249
    invoke-virtual {v15}, Landroid/view/View;->getBottom()I

    .line 250
    .line 251
    .line 252
    move-result v15

    .line 253
    add-int/2addr v15, v5

    .line 254
    div-int/lit8 v15, v15, 0x2

    .line 255
    .line 256
    sub-int v5, v12, v15

    .line 257
    .line 258
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 259
    .line 260
    .line 261
    move-result v5

    .line 262
    mul-int/2addr v4, v4

    .line 263
    mul-int/2addr v5, v5

    .line 264
    add-int/2addr v5, v4

    .line 265
    iget-object v4, v0, Landroidx/recyclerview/widget/p;->u:Ljava/util/ArrayList;

    .line 266
    .line 267
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 268
    .line 269
    .line 270
    move-result v4

    .line 271
    move/from16 v20, v8

    .line 272
    .line 273
    const/4 v8, 0x0

    .line 274
    const/4 v15, 0x0

    .line 275
    :goto_3
    if-ge v15, v4, :cond_8

    .line 276
    .line 277
    move/from16 v21, v4

    .line 278
    .line 279
    iget-object v4, v0, Landroidx/recyclerview/widget/p;->v:Ljava/util/ArrayList;

    .line 280
    .line 281
    invoke-virtual {v4, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v4

    .line 285
    check-cast v4, Ljava/lang/Integer;

    .line 286
    .line 287
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 288
    .line 289
    .line 290
    move-result v4

    .line 291
    if-le v5, v4, :cond_8

    .line 292
    .line 293
    add-int/lit8 v8, v8, 0x1

    .line 294
    .line 295
    add-int/lit8 v15, v15, 0x1

    .line 296
    .line 297
    move/from16 v4, v21

    .line 298
    .line 299
    goto :goto_3

    .line 300
    :cond_8
    iget-object v4, v0, Landroidx/recyclerview/widget/p;->u:Ljava/util/ArrayList;

    .line 301
    .line 302
    invoke-virtual {v4, v8, v3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 303
    .line 304
    .line 305
    iget-object v3, v0, Landroidx/recyclerview/widget/p;->v:Ljava/util/ArrayList;

    .line 306
    .line 307
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 308
    .line 309
    .line 310
    move-result-object v4

    .line 311
    invoke-virtual {v3, v8, v4}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    :goto_4
    add-int/lit8 v3, v17, 0x1

    .line 315
    .line 316
    move/from16 v4, v18

    .line 317
    .line 318
    move-object/from16 v5, v19

    .line 319
    .line 320
    move/from16 v8, v20

    .line 321
    .line 322
    goto/16 :goto_1

    .line 323
    .line 324
    :cond_9
    iget-object v3, v0, Landroidx/recyclerview/widget/p;->u:Ljava/util/ArrayList;

    .line 325
    .line 326
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 327
    .line 328
    .line 329
    move-result v4

    .line 330
    if-nez v4, :cond_a

    .line 331
    .line 332
    goto :goto_5

    .line 333
    :cond_a
    invoke-virtual {v1, v2, v3, v6, v7}, Landroidx/recyclerview/widget/p$d;->b(Landroidx/recyclerview/widget/RecyclerView$D;Ljava/util/ArrayList;II)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 334
    .line 335
    .line 336
    move-result-object v4

    .line 337
    if-nez v4, :cond_b

    .line 338
    .line 339
    iget-object v1, v0, Landroidx/recyclerview/widget/p;->u:Ljava/util/ArrayList;

    .line 340
    .line 341
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 342
    .line 343
    .line 344
    iget-object v0, v0, Landroidx/recyclerview/widget/p;->v:Ljava/util/ArrayList;

    .line 345
    .line 346
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 347
    .line 348
    .line 349
    return-void

    .line 350
    :cond_b
    invoke-virtual {v4}, Landroidx/recyclerview/widget/RecyclerView$D;->b()I

    .line 351
    .line 352
    .line 353
    move-result v5

    .line 354
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$D;->b()I

    .line 355
    .line 356
    .line 357
    move-result v3

    .line 358
    iget-object v8, v0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 359
    .line 360
    invoke-virtual {v1, v8, v2, v4}, Landroidx/recyclerview/widget/p$d;->q(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;Landroidx/recyclerview/widget/RecyclerView$D;)Z

    .line 361
    .line 362
    .line 363
    move-result v1

    .line 364
    if-eqz v1, :cond_c

    .line 365
    .line 366
    iget-object v1, v0, Landroidx/recyclerview/widget/p;->m:Landroidx/recyclerview/widget/p$d;

    .line 367
    .line 368
    iget-object v0, v0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 369
    .line 370
    move-object/from16 v22, v1

    .line 371
    .line 372
    move-object v1, v0

    .line 373
    move-object/from16 v0, v22

    .line 374
    .line 375
    invoke-virtual/range {v0 .. v7}, Landroidx/recyclerview/widget/p$d;->r(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;ILandroidx/recyclerview/widget/RecyclerView$D;III)V

    .line 376
    .line 377
    .line 378
    :cond_c
    :goto_5
    return-void
.end method

.method public final r(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/p;->w:Landroid/view/View;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Landroidx/recyclerview/widget/p;->w:Landroid/view/View;

    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final s(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    move/from16 v11, p2

    .line 6
    .line 7
    const/16 v12, 0x8

    .line 8
    .line 9
    iget-object v0, v1, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 10
    .line 11
    if-ne v10, v0, :cond_0

    .line 12
    .line 13
    iget v0, v1, Landroidx/recyclerview/widget/p;->n:I

    .line 14
    .line 15
    if-ne v11, v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    const-wide/high16 v2, -0x8000000000000000L

    .line 19
    .line 20
    iput-wide v2, v1, Landroidx/recyclerview/widget/p;->B:J

    .line 21
    .line 22
    iget v3, v1, Landroidx/recyclerview/widget/p;->n:I

    .line 23
    .line 24
    const/4 v13, 0x1

    .line 25
    invoke-virtual {v1, v10, v13}, Landroidx/recyclerview/widget/p;->m(Landroidx/recyclerview/widget/RecyclerView$D;Z)V

    .line 26
    .line 27
    .line 28
    iput v11, v1, Landroidx/recyclerview/widget/p;->n:I

    .line 29
    .line 30
    const/4 v14, 0x2

    .line 31
    if-ne v11, v14, :cond_2

    .line 32
    .line 33
    if-eqz v10, :cond_1

    .line 34
    .line 35
    iget-object v0, v10, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 36
    .line 37
    iput-object v0, v1, Landroidx/recyclerview/widget/p;->w:Landroid/view/View;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 41
    .line 42
    const-string v1, "Must pass a ViewHolder when dragging"

    .line 43
    .line 44
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v0

    .line 48
    :cond_2
    :goto_0
    mul-int/lit8 v0, v11, 0x8

    .line 49
    .line 50
    add-int/2addr v0, v12

    .line 51
    shl-int v0, v13, v0

    .line 52
    .line 53
    add-int/lit8 v15, v0, -0x1

    .line 54
    .line 55
    iget-object v2, v1, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 56
    .line 57
    iget-object v0, v1, Landroidx/recyclerview/widget/p;->m:Landroidx/recyclerview/widget/p$d;

    .line 58
    .line 59
    if-eqz v2, :cond_14

    .line 60
    .line 61
    iget-object v5, v2, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 62
    .line 63
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    const/4 v7, 0x0

    .line 68
    if-eqz v6, :cond_13

    .line 69
    .line 70
    if-ne v3, v14, :cond_4

    .line 71
    .line 72
    :cond_3
    :goto_1
    const/4 v8, 0x0

    .line 73
    goto :goto_2

    .line 74
    :cond_4
    iget v5, v1, Landroidx/recyclerview/widget/p;->n:I

    .line 75
    .line 76
    if-ne v5, v14, :cond_5

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_5
    iget-object v5, v1, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 80
    .line 81
    invoke-virtual {v0, v5, v2}, Landroidx/recyclerview/widget/p$d;->g(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    iget-object v6, v1, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 86
    .line 87
    sget-object v8, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 88
    .line 89
    invoke-virtual {v6}, Landroid/view/View;->getLayoutDirection()I

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    invoke-static {v5, v6}, Landroidx/recyclerview/widget/p$d;->d(II)I

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    const v8, 0xff00

    .line 98
    .line 99
    .line 100
    and-int/2addr v6, v8

    .line 101
    shr-int/2addr v6, v12

    .line 102
    if-nez v6, :cond_6

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_6
    and-int/2addr v5, v8

    .line 106
    shr-int/2addr v5, v12

    .line 107
    iget v8, v1, Landroidx/recyclerview/widget/p;->h:F

    .line 108
    .line 109
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    iget v9, v1, Landroidx/recyclerview/widget/p;->i:F

    .line 114
    .line 115
    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    .line 116
    .line 117
    .line 118
    move-result v9

    .line 119
    cmpl-float v8, v8, v9

    .line 120
    .line 121
    if-lez v8, :cond_8

    .line 122
    .line 123
    invoke-virtual {v1, v2, v6}, Landroidx/recyclerview/widget/p;->j(Landroidx/recyclerview/widget/RecyclerView$D;I)I

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    if-lez v8, :cond_7

    .line 128
    .line 129
    and-int/2addr v5, v8

    .line 130
    if-nez v5, :cond_a

    .line 131
    .line 132
    iget-object v5, v1, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 133
    .line 134
    invoke-virtual {v5}, Landroid/view/View;->getLayoutDirection()I

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    invoke-static {v8, v5}, Landroidx/recyclerview/widget/p$d;->e(II)I

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    goto :goto_2

    .line 143
    :cond_7
    invoke-virtual {v1, v2, v6}, Landroidx/recyclerview/widget/p;->l(Landroidx/recyclerview/widget/RecyclerView$D;I)I

    .line 144
    .line 145
    .line 146
    move-result v8

    .line 147
    if-lez v8, :cond_3

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_8
    invoke-virtual {v1, v2, v6}, Landroidx/recyclerview/widget/p;->l(Landroidx/recyclerview/widget/RecyclerView$D;I)I

    .line 151
    .line 152
    .line 153
    move-result v8

    .line 154
    if-lez v8, :cond_9

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_9
    invoke-virtual {v1, v2, v6}, Landroidx/recyclerview/widget/p;->j(Landroidx/recyclerview/widget/RecyclerView$D;I)I

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    if-lez v8, :cond_3

    .line 162
    .line 163
    and-int/2addr v5, v8

    .line 164
    if-nez v5, :cond_a

    .line 165
    .line 166
    iget-object v5, v1, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 167
    .line 168
    invoke-virtual {v5}, Landroid/view/View;->getLayoutDirection()I

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    invoke-static {v8, v5}, Landroidx/recyclerview/widget/p$d;->e(II)I

    .line 173
    .line 174
    .line 175
    move-result v8

    .line 176
    :cond_a
    :goto_2
    iget-object v5, v1, Landroidx/recyclerview/widget/p;->t:Landroid/view/VelocityTracker;

    .line 177
    .line 178
    if-eqz v5, :cond_b

    .line 179
    .line 180
    invoke-virtual {v5}, Landroid/view/VelocityTracker;->recycle()V

    .line 181
    .line 182
    .line 183
    iput-object v7, v1, Landroidx/recyclerview/widget/p;->t:Landroid/view/VelocityTracker;

    .line 184
    .line 185
    :cond_b
    const/4 v5, 0x4

    .line 186
    const/4 v6, 0x0

    .line 187
    if-eq v8, v13, :cond_d

    .line 188
    .line 189
    if-eq v8, v14, :cond_d

    .line 190
    .line 191
    if-eq v8, v5, :cond_c

    .line 192
    .line 193
    if-eq v8, v12, :cond_c

    .line 194
    .line 195
    const/16 v9, 0x10

    .line 196
    .line 197
    if-eq v8, v9, :cond_c

    .line 198
    .line 199
    const/16 v9, 0x20

    .line 200
    .line 201
    if-eq v8, v9, :cond_c

    .line 202
    .line 203
    move-object v4, v7

    .line 204
    const/16 v16, 0x0

    .line 205
    .line 206
    move v7, v6

    .line 207
    goto :goto_3

    .line 208
    :cond_c
    iget v9, v1, Landroidx/recyclerview/widget/p;->h:F

    .line 209
    .line 210
    invoke-static {v9}, Ljava/lang/Math;->signum(F)F

    .line 211
    .line 212
    .line 213
    move-result v9

    .line 214
    const/16 v16, 0x0

    .line 215
    .line 216
    iget-object v4, v1, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 217
    .line 218
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    int-to-float v4, v4

    .line 223
    mul-float/2addr v9, v4

    .line 224
    move-object v4, v7

    .line 225
    move v7, v6

    .line 226
    move v6, v9

    .line 227
    goto :goto_3

    .line 228
    :cond_d
    const/16 v16, 0x0

    .line 229
    .line 230
    iget v4, v1, Landroidx/recyclerview/widget/p;->i:F

    .line 231
    .line 232
    invoke-static {v4}, Ljava/lang/Math;->signum(F)F

    .line 233
    .line 234
    .line 235
    move-result v4

    .line 236
    iget-object v9, v1, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 237
    .line 238
    invoke-virtual {v9}, Landroid/view/View;->getHeight()I

    .line 239
    .line 240
    .line 241
    move-result v9

    .line 242
    int-to-float v9, v9

    .line 243
    mul-float/2addr v4, v9

    .line 244
    move-object/from16 v20, v7

    .line 245
    .line 246
    move v7, v4

    .line 247
    move-object/from16 v4, v20

    .line 248
    .line 249
    :goto_3
    if-ne v3, v14, :cond_e

    .line 250
    .line 251
    move v5, v12

    .line 252
    goto :goto_4

    .line 253
    :cond_e
    if-lez v8, :cond_f

    .line 254
    .line 255
    move v5, v14

    .line 256
    :cond_f
    :goto_4
    iget-object v9, v1, Landroidx/recyclerview/widget/p;->b:[F

    .line 257
    .line 258
    invoke-virtual {v1, v9}, Landroidx/recyclerview/widget/p;->o([F)V

    .line 259
    .line 260
    .line 261
    move-object/from16 v17, v4

    .line 262
    .line 263
    aget v4, v9, v16

    .line 264
    .line 265
    aget v9, v9, v13

    .line 266
    .line 267
    move-object/from16 v18, v0

    .line 268
    .line 269
    new-instance v0, Landroidx/recyclerview/widget/p$c;

    .line 270
    .line 271
    move/from16 v19, v5

    .line 272
    .line 273
    move v5, v9

    .line 274
    move-object v9, v2

    .line 275
    move/from16 v13, v16

    .line 276
    .line 277
    move/from16 v14, v19

    .line 278
    .line 279
    invoke-direct/range {v0 .. v9}, Landroidx/recyclerview/widget/p$c;-><init>(Landroidx/recyclerview/widget/p;Landroidx/recyclerview/widget/RecyclerView$D;IFFFFILandroidx/recyclerview/widget/RecyclerView$D;)V

    .line 280
    .line 281
    .line 282
    iget-object v3, v1, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 283
    .line 284
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$k;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    if-nez v3, :cond_11

    .line 292
    .line 293
    if-ne v14, v12, :cond_10

    .line 294
    .line 295
    const-wide/16 v3, 0xc8

    .line 296
    .line 297
    goto :goto_5

    .line 298
    :cond_10
    const-wide/16 v3, 0xfa

    .line 299
    .line 300
    goto :goto_5

    .line 301
    :cond_11
    if-ne v14, v12, :cond_12

    .line 302
    .line 303
    iget-wide v3, v3, Landroidx/recyclerview/widget/RecyclerView$k;->e:J

    .line 304
    .line 305
    goto :goto_5

    .line 306
    :cond_12
    iget-wide v3, v3, Landroidx/recyclerview/widget/RecyclerView$k;->d:J

    .line 307
    .line 308
    :goto_5
    iget-object v5, v0, Landroidx/recyclerview/widget/p$f;->g:Landroid/animation/ValueAnimator;

    .line 309
    .line 310
    invoke-virtual {v5, v3, v4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 311
    .line 312
    .line 313
    iget-object v3, v1, Landroidx/recyclerview/widget/p;->p:Ljava/util/ArrayList;

    .line 314
    .line 315
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    invoke-virtual {v2, v13}, Landroidx/recyclerview/widget/RecyclerView$D;->p(Z)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v5}, Landroid/animation/ValueAnimator;->start()V

    .line 322
    .line 323
    .line 324
    move-object/from16 v3, v18

    .line 325
    .line 326
    const/4 v4, 0x1

    .line 327
    :goto_6
    const/4 v0, 0x0

    .line 328
    goto :goto_7

    .line 329
    :cond_13
    move-object/from16 v18, v0

    .line 330
    .line 331
    const/4 v13, 0x0

    .line 332
    invoke-virtual {v1, v5}, Landroidx/recyclerview/widget/p;->r(Landroid/view/View;)V

    .line 333
    .line 334
    .line 335
    iget-object v0, v1, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 336
    .line 337
    move-object/from16 v3, v18

    .line 338
    .line 339
    invoke-virtual {v3, v0, v2}, Landroidx/recyclerview/widget/p$d;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 340
    .line 341
    .line 342
    move v4, v13

    .line 343
    goto :goto_6

    .line 344
    :goto_7
    iput-object v0, v1, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 345
    .line 346
    goto :goto_8

    .line 347
    :cond_14
    move-object v3, v0

    .line 348
    const/4 v13, 0x0

    .line 349
    move v4, v13

    .line 350
    :goto_8
    if-eqz v10, :cond_15

    .line 351
    .line 352
    iget-object v0, v1, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 353
    .line 354
    invoke-virtual {v3, v0, v10}, Landroidx/recyclerview/widget/p$d;->g(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)I

    .line 355
    .line 356
    .line 357
    move-result v2

    .line 358
    sget-object v5, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 359
    .line 360
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 361
    .line 362
    .line 363
    move-result v0

    .line 364
    invoke-static {v2, v0}, Landroidx/recyclerview/widget/p$d;->d(II)I

    .line 365
    .line 366
    .line 367
    move-result v0

    .line 368
    and-int/2addr v0, v15

    .line 369
    iget v2, v1, Landroidx/recyclerview/widget/p;->n:I

    .line 370
    .line 371
    mul-int/2addr v2, v12

    .line 372
    shr-int/2addr v0, v2

    .line 373
    iput v0, v1, Landroidx/recyclerview/widget/p;->o:I

    .line 374
    .line 375
    iget-object v0, v10, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 376
    .line 377
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 378
    .line 379
    .line 380
    move-result v2

    .line 381
    int-to-float v2, v2

    .line 382
    iput v2, v1, Landroidx/recyclerview/widget/p;->j:F

    .line 383
    .line 384
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 385
    .line 386
    .line 387
    move-result v2

    .line 388
    int-to-float v2, v2

    .line 389
    iput v2, v1, Landroidx/recyclerview/widget/p;->k:F

    .line 390
    .line 391
    iput-object v10, v1, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 392
    .line 393
    const/4 v2, 0x2

    .line 394
    if-ne v11, v2, :cond_15

    .line 395
    .line 396
    invoke-virtual {v0, v13}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 397
    .line 398
    .line 399
    :cond_15
    iget-object v0, v1, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 400
    .line 401
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    if-eqz v0, :cond_17

    .line 406
    .line 407
    iget-object v2, v1, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 408
    .line 409
    if-eqz v2, :cond_16

    .line 410
    .line 411
    const/4 v13, 0x1

    .line 412
    :cond_16
    invoke-interface {v0, v13}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 413
    .line 414
    .line 415
    :cond_17
    if-nez v4, :cond_18

    .line 416
    .line 417
    iget-object v0, v1, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 418
    .line 419
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    const/4 v2, 0x1

    .line 424
    iput-boolean v2, v0, Landroidx/recyclerview/widget/RecyclerView$n;->f:Z

    .line 425
    .line 426
    :cond_18
    iget-object v0, v1, Landroidx/recyclerview/widget/p;->c:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 427
    .line 428
    iget v2, v1, Landroidx/recyclerview/widget/p;->n:I

    .line 429
    .line 430
    invoke-virtual {v3, v0, v2}, Landroidx/recyclerview/widget/p$d;->s(Landroidx/recyclerview/widget/RecyclerView$D;I)V

    .line 431
    .line 432
    .line 433
    iget-object v0, v1, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 434
    .line 435
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 436
    .line 437
    .line 438
    return-void
.end method

.method public final t(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/p;->m:Landroidx/recyclerview/widget/p$d;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Landroidx/recyclerview/widget/p$d;->g(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    sget-object v2, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/view/View;->getLayoutDirection()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v0, v1}, Landroidx/recyclerview/widget/p$d;->d(II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/high16 v1, 0xff0000

    .line 20
    .line 21
    and-int/2addr v0, v1

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Landroidx/recyclerview/widget/p;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 31
    .line 32
    if-eq v0, v1, :cond_0

    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/p;->t:Landroid/view/VelocityTracker;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Landroidx/recyclerview/widget/p;->t:Landroid/view/VelocityTracker;

    .line 47
    .line 48
    const/4 v0, 0x0

    .line 49
    iput v0, p0, Landroidx/recyclerview/widget/p;->i:F

    .line 50
    .line 51
    iput v0, p0, Landroidx/recyclerview/widget/p;->h:F

    .line 52
    .line 53
    const/4 v0, 0x2

    .line 54
    invoke-virtual {p0, p1, v0}, Landroidx/recyclerview/widget/p;->s(Landroidx/recyclerview/widget/RecyclerView$D;I)V

    .line 55
    .line 56
    .line 57
    :cond_2
    return-void
.end method

.method public final u(IILandroid/view/MotionEvent;)V
    .locals 1

    .line 1
    invoke-virtual {p3, p2}, Landroid/view/MotionEvent;->getX(I)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p3, p2}, Landroid/view/MotionEvent;->getY(I)F

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    iget p3, p0, Landroidx/recyclerview/widget/p;->d:F

    .line 10
    .line 11
    sub-float/2addr v0, p3

    .line 12
    iput v0, p0, Landroidx/recyclerview/widget/p;->h:F

    .line 13
    .line 14
    iget p3, p0, Landroidx/recyclerview/widget/p;->e:F

    .line 15
    .line 16
    sub-float/2addr p2, p3

    .line 17
    iput p2, p0, Landroidx/recyclerview/widget/p;->i:F

    .line 18
    .line 19
    and-int/lit8 p2, p1, 0x4

    .line 20
    .line 21
    const/4 p3, 0x0

    .line 22
    if-nez p2, :cond_0

    .line 23
    .line 24
    invoke-static {p3, v0}, Ljava/lang/Math;->max(FF)F

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    iput p2, p0, Landroidx/recyclerview/widget/p;->h:F

    .line 29
    .line 30
    :cond_0
    and-int/lit8 p2, p1, 0x8

    .line 31
    .line 32
    if-nez p2, :cond_1

    .line 33
    .line 34
    iget p2, p0, Landroidx/recyclerview/widget/p;->h:F

    .line 35
    .line 36
    invoke-static {p3, p2}, Ljava/lang/Math;->min(FF)F

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    iput p2, p0, Landroidx/recyclerview/widget/p;->h:F

    .line 41
    .line 42
    :cond_1
    and-int/lit8 p2, p1, 0x1

    .line 43
    .line 44
    if-nez p2, :cond_2

    .line 45
    .line 46
    iget p2, p0, Landroidx/recyclerview/widget/p;->i:F

    .line 47
    .line 48
    invoke-static {p3, p2}, Ljava/lang/Math;->max(FF)F

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    iput p2, p0, Landroidx/recyclerview/widget/p;->i:F

    .line 53
    .line 54
    :cond_2
    and-int/lit8 p1, p1, 0x2

    .line 55
    .line 56
    if-nez p1, :cond_3

    .line 57
    .line 58
    iget p1, p0, Landroidx/recyclerview/widget/p;->i:F

    .line 59
    .line 60
    invoke-static {p3, p1}, Ljava/lang/Math;->min(FF)F

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    iput p1, p0, Landroidx/recyclerview/widget/p;->i:F

    .line 65
    .line 66
    :cond_3
    return-void
.end method
