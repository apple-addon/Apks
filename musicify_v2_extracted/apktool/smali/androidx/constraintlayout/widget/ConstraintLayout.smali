.class public Landroidx/constraintlayout/widget/ConstraintLayout;
.super Landroid/view/ViewGroup;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/widget/ConstraintLayout$b;,
        Landroidx/constraintlayout/widget/ConstraintLayout$c;
    }
.end annotation


# static fields
.field public static T:Lg2/e;


# instance fields
.field public final H:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lc2/e;",
            ">;"
        }
    .end annotation
.end field

.field public final L:Landroidx/constraintlayout/widget/ConstraintLayout$c;

.field public M:I

.field public Q:I

.field public final a:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/widget/b;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc2/f;

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:Z

.field public j:I

.field public k:Landroidx/constraintlayout/widget/c;

.field public l:Lg2/a;

.field public x:I

.field public y:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    .line 3
    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    .line 4
    new-instance p1, Lc2/f;

    invoke-direct {p1}, Lc2/f;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    const/4 p1, 0x0

    .line 5
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    .line 6
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    const v0, 0x7fffffff

    .line 7
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    .line 8
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    const/16 v0, 0x101

    .line 10
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Landroidx/constraintlayout/widget/c;

    .line 12
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:Lg2/a;

    const/4 v1, -0x1

    .line 13
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->x:I

    .line 14
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->y:Ljava/util/HashMap;

    .line 15
    new-instance v1, Landroid/util/SparseArray;

    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->H:Landroid/util/SparseArray;

    .line 16
    new-instance v1, Landroidx/constraintlayout/widget/ConstraintLayout$c;

    invoke-direct {v1, p0, p0}, Landroidx/constraintlayout/widget/ConstraintLayout$c;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->L:Landroidx/constraintlayout/widget/ConstraintLayout$c;

    .line 17
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->M:I

    .line 18
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Q:I

    .line 19
    invoke-virtual {p0, v0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 20
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 21
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    .line 22
    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    .line 23
    new-instance p1, Lc2/f;

    invoke-direct {p1}, Lc2/f;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    const/4 p1, 0x0

    .line 24
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    .line 25
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    const v0, 0x7fffffff

    .line 26
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    .line 27
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    const/4 v0, 0x1

    .line 28
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    const/16 v0, 0x101

    .line 29
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    const/4 v0, 0x0

    .line 30
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Landroidx/constraintlayout/widget/c;

    .line 31
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:Lg2/a;

    const/4 v0, -0x1

    .line 32
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->x:I

    .line 33
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->y:Ljava/util/HashMap;

    .line 34
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->H:Landroid/util/SparseArray;

    .line 35
    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;

    invoke-direct {v0, p0, p0}, Landroidx/constraintlayout/widget/ConstraintLayout$c;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->L:Landroidx/constraintlayout/widget/ConstraintLayout$c;

    .line 36
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->M:I

    .line 37
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Q:I

    .line 38
    invoke-virtual {p0, p2, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 39
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 40
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    .line 41
    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    .line 42
    new-instance p1, Lc2/f;

    invoke-direct {p1}, Lc2/f;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    const/4 p1, 0x0

    .line 43
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    .line 44
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    const v0, 0x7fffffff

    .line 45
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    .line 46
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    const/4 v0, 0x1

    .line 47
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    const/16 v0, 0x101

    .line 48
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    const/4 v0, 0x0

    .line 49
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Landroidx/constraintlayout/widget/c;

    .line 50
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:Lg2/a;

    const/4 v0, -0x1

    .line 51
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->x:I

    .line 52
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->y:Ljava/util/HashMap;

    .line 53
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->H:Landroid/util/SparseArray;

    .line 54
    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;

    invoke-direct {v0, p0, p0}, Landroidx/constraintlayout/widget/ConstraintLayout$c;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->L:Landroidx/constraintlayout/widget/ConstraintLayout$c;

    .line 55
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->M:I

    .line 56
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->Q:I

    .line 57
    invoke-virtual {p0, p2, p3}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method private getPaddingWidth()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    add-int/2addr v2, v0

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getPaddingStart()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getPaddingEnd()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    invoke-static {v1, p0}, Ljava/lang/Math;->max(II)I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    add-int/2addr p0, v0

    .line 36
    if-lez p0, :cond_0

    .line 37
    .line 38
    return p0

    .line 39
    :cond_0
    return v2
.end method

.method public static getSharedValues()Lg2/e;
    .locals 2

    .line 1
    sget-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->T:Lg2/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lg2/e;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Landroid/util/SparseIntArray;

    .line 11
    .line 12
    invoke-direct {v1}, Landroid/util/SparseIntArray;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v1, Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v1, v0, Lg2/e;->a:Ljava/util/HashMap;

    .line 21
    .line 22
    sput-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->T:Lg2/e;

    .line 23
    .line 24
    :cond_0
    sget-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->T:Lg2/e;

    .line 25
    .line 26
    return-object v0
.end method


# virtual methods
.method public final b(ZLandroid/view/View;Lc2/e;Landroidx/constraintlayout/widget/ConstraintLayout$b;Landroid/util/SparseArray;)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroid/view/View;",
            "Lc2/e;",
            "Landroidx/constraintlayout/widget/ConstraintLayout$b;",
            "Landroid/util/SparseArray<",
            "Lc2/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v6, p4

    .line 6
    .line 7
    move-object/from16 v7, p5

    .line 8
    .line 9
    invoke-virtual {v6}, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iput v2, v1, Lc2/e;->j0:I

    .line 17
    .line 18
    iget-boolean v2, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->f0:Z

    .line 19
    .line 20
    const/4 v8, 0x1

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    iput-boolean v8, v1, Lc2/e;->G:Z

    .line 24
    .line 25
    const/16 v2, 0x8

    .line 26
    .line 27
    iput v2, v1, Lc2/e;->j0:I

    .line 28
    .line 29
    :cond_0
    iput-object v0, v1, Lc2/e;->i0:Ljava/lang/Object;

    .line 30
    .line 31
    instance-of v2, v0, Landroidx/constraintlayout/widget/b;

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    check-cast v0, Landroidx/constraintlayout/widget/b;

    .line 36
    .line 37
    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    .line 38
    .line 39
    iget-boolean v2, v2, Lc2/f;->A0:Z

    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/widget/b;->j(Lc2/e;Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    iget-boolean v0, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->d0:Z

    .line 45
    .line 46
    const/4 v9, -0x1

    .line 47
    if-eqz v0, :cond_5

    .line 48
    .line 49
    move-object p0, v1

    .line 50
    check-cast p0, Lc2/h;

    .line 51
    .line 52
    iget p1, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->n0:I

    .line 53
    .line 54
    iget v0, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->o0:I

    .line 55
    .line 56
    iget v1, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->p0:F

    .line 57
    .line 58
    const/high16 v2, -0x40800000    # -1.0f

    .line 59
    .line 60
    cmpl-float v3, v1, v2

    .line 61
    .line 62
    if-eqz v3, :cond_2

    .line 63
    .line 64
    if-lez v3, :cond_4

    .line 65
    .line 66
    iput v1, p0, Lc2/h;->v0:F

    .line 67
    .line 68
    iput v9, p0, Lc2/h;->w0:I

    .line 69
    .line 70
    iput v9, p0, Lc2/h;->x0:I

    .line 71
    .line 72
    return-void

    .line 73
    :cond_2
    if-eq p1, v9, :cond_3

    .line 74
    .line 75
    if-le p1, v9, :cond_4

    .line 76
    .line 77
    iput v2, p0, Lc2/h;->v0:F

    .line 78
    .line 79
    iput p1, p0, Lc2/h;->w0:I

    .line 80
    .line 81
    iput v9, p0, Lc2/h;->x0:I

    .line 82
    .line 83
    return-void

    .line 84
    :cond_3
    if-eq v0, v9, :cond_4

    .line 85
    .line 86
    if-le v0, v9, :cond_4

    .line 87
    .line 88
    iput v2, p0, Lc2/h;->v0:F

    .line 89
    .line 90
    iput v9, p0, Lc2/h;->w0:I

    .line 91
    .line 92
    iput v0, p0, Lc2/h;->x0:I

    .line 93
    .line 94
    :cond_4
    return-void

    .line 95
    :cond_5
    iget v0, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->g0:I

    .line 96
    .line 97
    iget v2, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->h0:I

    .line 98
    .line 99
    iget v10, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->i0:I

    .line 100
    .line 101
    iget v11, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->j0:I

    .line 102
    .line 103
    iget v5, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->k0:I

    .line 104
    .line 105
    iget v12, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->l0:I

    .line 106
    .line 107
    iget v13, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->m0:F

    .line 108
    .line 109
    iget v3, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->p:I

    .line 110
    .line 111
    if-eq v3, v9, :cond_7

    .line 112
    .line 113
    invoke-virtual {v7, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    move-object v2, p0

    .line 118
    check-cast v2, Lc2/e;

    .line 119
    .line 120
    if-eqz v2, :cond_6

    .line 121
    .line 122
    iget p0, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->r:F

    .line 123
    .line 124
    iget v4, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->q:I

    .line 125
    .line 126
    sget-object v1, Lc2/d$a;->CENTER:Lc2/d$a;

    .line 127
    .line 128
    const/4 v5, 0x0

    .line 129
    move-object v3, v1

    .line 130
    move-object/from16 v0, p3

    .line 131
    .line 132
    invoke-virtual/range {v0 .. v5}, Lc2/e;->A(Lc2/d$a;Lc2/e;Lc2/d$a;II)V

    .line 133
    .line 134
    .line 135
    move-object v1, v0

    .line 136
    iput p0, v1, Lc2/e;->E:F

    .line 137
    .line 138
    :cond_6
    move-object v0, v1

    .line 139
    move-object v2, v6

    .line 140
    goto/16 :goto_6

    .line 141
    .line 142
    :cond_7
    if-eq v0, v9, :cond_8

    .line 143
    .line 144
    invoke-virtual {v7, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    move-object v2, v0

    .line 149
    check-cast v2, Lc2/e;

    .line 150
    .line 151
    if-eqz v2, :cond_9

    .line 152
    .line 153
    sget-object v1, Lc2/d$a;->LEFT:Lc2/d$a;

    .line 154
    .line 155
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 156
    .line 157
    move-object v3, v1

    .line 158
    move-object/from16 v0, p3

    .line 159
    .line 160
    invoke-virtual/range {v0 .. v5}, Lc2/e;->A(Lc2/d$a;Lc2/e;Lc2/d$a;II)V

    .line 161
    .line 162
    .line 163
    goto :goto_0

    .line 164
    :cond_8
    if-eq v2, v9, :cond_9

    .line 165
    .line 166
    invoke-virtual {v7, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    move-object v2, v0

    .line 171
    check-cast v2, Lc2/e;

    .line 172
    .line 173
    if-eqz v2, :cond_9

    .line 174
    .line 175
    sget-object v1, Lc2/d$a;->LEFT:Lc2/d$a;

    .line 176
    .line 177
    sget-object v3, Lc2/d$a;->RIGHT:Lc2/d$a;

    .line 178
    .line 179
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 180
    .line 181
    move-object/from16 v0, p3

    .line 182
    .line 183
    invoke-virtual/range {v0 .. v5}, Lc2/e;->A(Lc2/d$a;Lc2/e;Lc2/d$a;II)V

    .line 184
    .line 185
    .line 186
    :cond_9
    :goto_0
    if-eq v10, v9, :cond_a

    .line 187
    .line 188
    invoke-virtual {v7, v10}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    move-object v2, v0

    .line 193
    check-cast v2, Lc2/e;

    .line 194
    .line 195
    if-eqz v2, :cond_b

    .line 196
    .line 197
    sget-object v1, Lc2/d$a;->RIGHT:Lc2/d$a;

    .line 198
    .line 199
    sget-object v3, Lc2/d$a;->LEFT:Lc2/d$a;

    .line 200
    .line 201
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 202
    .line 203
    move-object/from16 v0, p3

    .line 204
    .line 205
    move v5, v12

    .line 206
    invoke-virtual/range {v0 .. v5}, Lc2/e;->A(Lc2/d$a;Lc2/e;Lc2/d$a;II)V

    .line 207
    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_a
    move v5, v12

    .line 211
    if-eq v11, v9, :cond_b

    .line 212
    .line 213
    invoke-virtual {v7, v11}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    move-object v2, v0

    .line 218
    check-cast v2, Lc2/e;

    .line 219
    .line 220
    if-eqz v2, :cond_b

    .line 221
    .line 222
    sget-object v1, Lc2/d$a;->RIGHT:Lc2/d$a;

    .line 223
    .line 224
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 225
    .line 226
    move-object v3, v1

    .line 227
    move-object/from16 v0, p3

    .line 228
    .line 229
    invoke-virtual/range {v0 .. v5}, Lc2/e;->A(Lc2/d$a;Lc2/e;Lc2/d$a;II)V

    .line 230
    .line 231
    .line 232
    :cond_b
    :goto_1
    iget v0, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->i:I

    .line 233
    .line 234
    if-eq v0, v9, :cond_c

    .line 235
    .line 236
    invoke-virtual {v7, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    move-object v2, v0

    .line 241
    check-cast v2, Lc2/e;

    .line 242
    .line 243
    if-eqz v2, :cond_d

    .line 244
    .line 245
    sget-object v1, Lc2/d$a;->TOP:Lc2/d$a;

    .line 246
    .line 247
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 248
    .line 249
    iget v5, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->x:I

    .line 250
    .line 251
    move-object v3, v1

    .line 252
    move-object/from16 v0, p3

    .line 253
    .line 254
    invoke-virtual/range {v0 .. v5}, Lc2/e;->A(Lc2/d$a;Lc2/e;Lc2/d$a;II)V

    .line 255
    .line 256
    .line 257
    goto :goto_2

    .line 258
    :cond_c
    iget v0, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->j:I

    .line 259
    .line 260
    if-eq v0, v9, :cond_d

    .line 261
    .line 262
    invoke-virtual {v7, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    move-object v2, v0

    .line 267
    check-cast v2, Lc2/e;

    .line 268
    .line 269
    if-eqz v2, :cond_d

    .line 270
    .line 271
    sget-object v1, Lc2/d$a;->TOP:Lc2/d$a;

    .line 272
    .line 273
    sget-object v3, Lc2/d$a;->BOTTOM:Lc2/d$a;

    .line 274
    .line 275
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 276
    .line 277
    iget v5, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->x:I

    .line 278
    .line 279
    move-object/from16 v0, p3

    .line 280
    .line 281
    invoke-virtual/range {v0 .. v5}, Lc2/e;->A(Lc2/d$a;Lc2/e;Lc2/d$a;II)V

    .line 282
    .line 283
    .line 284
    :cond_d
    :goto_2
    iget v0, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->k:I

    .line 285
    .line 286
    if-eq v0, v9, :cond_e

    .line 287
    .line 288
    invoke-virtual {v7, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    move-object v2, v0

    .line 293
    check-cast v2, Lc2/e;

    .line 294
    .line 295
    if-eqz v2, :cond_f

    .line 296
    .line 297
    sget-object v1, Lc2/d$a;->BOTTOM:Lc2/d$a;

    .line 298
    .line 299
    sget-object v3, Lc2/d$a;->TOP:Lc2/d$a;

    .line 300
    .line 301
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 302
    .line 303
    iget v5, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->z:I

    .line 304
    .line 305
    move-object/from16 v0, p3

    .line 306
    .line 307
    invoke-virtual/range {v0 .. v5}, Lc2/e;->A(Lc2/d$a;Lc2/e;Lc2/d$a;II)V

    .line 308
    .line 309
    .line 310
    goto :goto_3

    .line 311
    :cond_e
    iget v0, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->l:I

    .line 312
    .line 313
    if-eq v0, v9, :cond_f

    .line 314
    .line 315
    invoke-virtual {v7, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    move-object v2, v0

    .line 320
    check-cast v2, Lc2/e;

    .line 321
    .line 322
    if-eqz v2, :cond_f

    .line 323
    .line 324
    sget-object v1, Lc2/d$a;->BOTTOM:Lc2/d$a;

    .line 325
    .line 326
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 327
    .line 328
    iget v5, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->z:I

    .line 329
    .line 330
    move-object v3, v1

    .line 331
    move-object/from16 v0, p3

    .line 332
    .line 333
    invoke-virtual/range {v0 .. v5}, Lc2/e;->A(Lc2/d$a;Lc2/e;Lc2/d$a;II)V

    .line 334
    .line 335
    .line 336
    :cond_f
    :goto_3
    iget v4, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->m:I

    .line 337
    .line 338
    if-eq v4, v9, :cond_11

    .line 339
    .line 340
    sget-object v5, Lc2/d$a;->BASELINE:Lc2/d$a;

    .line 341
    .line 342
    move-object v0, p0

    .line 343
    move-object/from16 v1, p3

    .line 344
    .line 345
    move-object v2, v6

    .line 346
    move-object v3, v7

    .line 347
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->p(Lc2/e;Landroidx/constraintlayout/widget/ConstraintLayout$b;Landroid/util/SparseArray;ILc2/d$a;)V

    .line 348
    .line 349
    .line 350
    :cond_10
    :goto_4
    move-object/from16 v0, p3

    .line 351
    .line 352
    goto :goto_5

    .line 353
    :cond_11
    move-object v2, v6

    .line 354
    iget v4, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->n:I

    .line 355
    .line 356
    if-eq v4, v9, :cond_12

    .line 357
    .line 358
    sget-object v5, Lc2/d$a;->TOP:Lc2/d$a;

    .line 359
    .line 360
    move-object v0, p0

    .line 361
    move-object/from16 v1, p3

    .line 362
    .line 363
    move-object/from16 v3, p5

    .line 364
    .line 365
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->p(Lc2/e;Landroidx/constraintlayout/widget/ConstraintLayout$b;Landroid/util/SparseArray;ILc2/d$a;)V

    .line 366
    .line 367
    .line 368
    goto :goto_4

    .line 369
    :cond_12
    iget v4, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->o:I

    .line 370
    .line 371
    if-eq v4, v9, :cond_10

    .line 372
    .line 373
    sget-object v5, Lc2/d$a;->BOTTOM:Lc2/d$a;

    .line 374
    .line 375
    move-object v0, p0

    .line 376
    move-object/from16 v1, p3

    .line 377
    .line 378
    move-object/from16 v3, p5

    .line 379
    .line 380
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->p(Lc2/e;Landroidx/constraintlayout/widget/ConstraintLayout$b;Landroid/util/SparseArray;ILc2/d$a;)V

    .line 381
    .line 382
    .line 383
    move-object v0, v1

    .line 384
    :goto_5
    const/4 p0, 0x0

    .line 385
    cmpl-float v1, v13, p0

    .line 386
    .line 387
    if-ltz v1, :cond_13

    .line 388
    .line 389
    iput v13, v0, Lc2/e;->g0:F

    .line 390
    .line 391
    :cond_13
    iget v1, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->F:F

    .line 392
    .line 393
    cmpl-float p0, v1, p0

    .line 394
    .line 395
    if-ltz p0, :cond_14

    .line 396
    .line 397
    iput v1, v0, Lc2/e;->h0:F

    .line 398
    .line 399
    :cond_14
    :goto_6
    if-eqz p1, :cond_16

    .line 400
    .line 401
    iget p0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->T:I

    .line 402
    .line 403
    if-ne p0, v9, :cond_15

    .line 404
    .line 405
    iget p1, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->U:I

    .line 406
    .line 407
    if-eq p1, v9, :cond_16

    .line 408
    .line 409
    :cond_15
    iget p1, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->U:I

    .line 410
    .line 411
    iput p0, v0, Lc2/e;->b0:I

    .line 412
    .line 413
    iput p1, v0, Lc2/e;->c0:I

    .line 414
    .line 415
    :cond_16
    iget-boolean p0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a0:Z

    .line 416
    .line 417
    const/4 p1, 0x0

    .line 418
    const/4 v1, -0x2

    .line 419
    if-nez p0, :cond_19

    .line 420
    .line 421
    iget p0, v2, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 422
    .line 423
    if-ne p0, v9, :cond_18

    .line 424
    .line 425
    iget-boolean p0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->W:Z

    .line 426
    .line 427
    if-eqz p0, :cond_17

    .line 428
    .line 429
    sget-object p0, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 430
    .line 431
    invoke-virtual {v0, p0}, Lc2/e;->S(Lc2/e$b;)V

    .line 432
    .line 433
    .line 434
    goto :goto_7

    .line 435
    :cond_17
    sget-object p0, Lc2/e$b;->MATCH_PARENT:Lc2/e$b;

    .line 436
    .line 437
    invoke-virtual {v0, p0}, Lc2/e;->S(Lc2/e$b;)V

    .line 438
    .line 439
    .line 440
    :goto_7
    sget-object p0, Lc2/d$a;->LEFT:Lc2/d$a;

    .line 441
    .line 442
    invoke-virtual {v0, p0}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 443
    .line 444
    .line 445
    move-result-object p0

    .line 446
    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 447
    .line 448
    iput v3, p0, Lc2/d;->g:I

    .line 449
    .line 450
    sget-object p0, Lc2/d$a;->RIGHT:Lc2/d$a;

    .line 451
    .line 452
    invoke-virtual {v0, p0}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 453
    .line 454
    .line 455
    move-result-object p0

    .line 456
    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 457
    .line 458
    iput v3, p0, Lc2/d;->g:I

    .line 459
    .line 460
    goto :goto_8

    .line 461
    :cond_18
    sget-object p0, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 462
    .line 463
    invoke-virtual {v0, p0}, Lc2/e;->S(Lc2/e$b;)V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v0, p1}, Lc2/e;->W(I)V

    .line 467
    .line 468
    .line 469
    goto :goto_8

    .line 470
    :cond_19
    sget-object p0, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 471
    .line 472
    invoke-virtual {v0, p0}, Lc2/e;->S(Lc2/e$b;)V

    .line 473
    .line 474
    .line 475
    iget p0, v2, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 476
    .line 477
    invoke-virtual {v0, p0}, Lc2/e;->W(I)V

    .line 478
    .line 479
    .line 480
    iget p0, v2, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 481
    .line 482
    if-ne p0, v1, :cond_1a

    .line 483
    .line 484
    sget-object p0, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 485
    .line 486
    invoke-virtual {v0, p0}, Lc2/e;->S(Lc2/e$b;)V

    .line 487
    .line 488
    .line 489
    :cond_1a
    :goto_8
    iget-boolean p0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->b0:Z

    .line 490
    .line 491
    if-nez p0, :cond_1d

    .line 492
    .line 493
    iget p0, v2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 494
    .line 495
    if-ne p0, v9, :cond_1c

    .line 496
    .line 497
    iget-boolean p0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->X:Z

    .line 498
    .line 499
    if-eqz p0, :cond_1b

    .line 500
    .line 501
    sget-object p0, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 502
    .line 503
    invoke-virtual {v0, p0}, Lc2/e;->U(Lc2/e$b;)V

    .line 504
    .line 505
    .line 506
    goto :goto_9

    .line 507
    :cond_1b
    sget-object p0, Lc2/e$b;->MATCH_PARENT:Lc2/e$b;

    .line 508
    .line 509
    invoke-virtual {v0, p0}, Lc2/e;->U(Lc2/e$b;)V

    .line 510
    .line 511
    .line 512
    :goto_9
    sget-object p0, Lc2/d$a;->TOP:Lc2/d$a;

    .line 513
    .line 514
    invoke-virtual {v0, p0}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 515
    .line 516
    .line 517
    move-result-object p0

    .line 518
    iget v1, v2, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 519
    .line 520
    iput v1, p0, Lc2/d;->g:I

    .line 521
    .line 522
    sget-object p0, Lc2/d$a;->BOTTOM:Lc2/d$a;

    .line 523
    .line 524
    invoke-virtual {v0, p0}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 525
    .line 526
    .line 527
    move-result-object p0

    .line 528
    iget v1, v2, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 529
    .line 530
    iput v1, p0, Lc2/d;->g:I

    .line 531
    .line 532
    goto :goto_a

    .line 533
    :cond_1c
    sget-object p0, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 534
    .line 535
    invoke-virtual {v0, p0}, Lc2/e;->U(Lc2/e$b;)V

    .line 536
    .line 537
    .line 538
    invoke-virtual {v0, p1}, Lc2/e;->R(I)V

    .line 539
    .line 540
    .line 541
    goto :goto_a

    .line 542
    :cond_1d
    sget-object p0, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 543
    .line 544
    invoke-virtual {v0, p0}, Lc2/e;->U(Lc2/e$b;)V

    .line 545
    .line 546
    .line 547
    iget p0, v2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 548
    .line 549
    invoke-virtual {v0, p0}, Lc2/e;->R(I)V

    .line 550
    .line 551
    .line 552
    iget p0, v2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 553
    .line 554
    if-ne p0, v1, :cond_1e

    .line 555
    .line 556
    sget-object p0, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 557
    .line 558
    invoke-virtual {v0, p0}, Lc2/e;->U(Lc2/e$b;)V

    .line 559
    .line 560
    .line 561
    :cond_1e
    :goto_a
    iget-object p0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->G:Ljava/lang/String;

    .line 562
    .line 563
    invoke-virtual {v0, p0}, Lc2/e;->O(Ljava/lang/String;)V

    .line 564
    .line 565
    .line 566
    iget p0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->H:F

    .line 567
    .line 568
    iget-object v1, v0, Lc2/e;->o0:[F

    .line 569
    .line 570
    aput p0, v1, p1

    .line 571
    .line 572
    iget p0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->I:F

    .line 573
    .line 574
    aput p0, v1, v8

    .line 575
    .line 576
    iget p0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->J:I

    .line 577
    .line 578
    iput p0, v0, Lc2/e;->m0:I

    .line 579
    .line 580
    iget p0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->K:I

    .line 581
    .line 582
    iput p0, v0, Lc2/e;->n0:I

    .line 583
    .line 584
    iget p0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->Z:I

    .line 585
    .line 586
    if-ltz p0, :cond_1f

    .line 587
    .line 588
    const/4 p1, 0x3

    .line 589
    if-gt p0, p1, :cond_1f

    .line 590
    .line 591
    iput p0, v0, Lc2/e;->r:I

    .line 592
    .line 593
    :cond_1f
    iget p0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->L:I

    .line 594
    .line 595
    iget p1, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->N:I

    .line 596
    .line 597
    iget v1, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->P:I

    .line 598
    .line 599
    iget v3, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->R:F

    .line 600
    .line 601
    invoke-virtual {v0, p0, p1, v1, v3}, Lc2/e;->T(IIIF)V

    .line 602
    .line 603
    .line 604
    iget p0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->M:I

    .line 605
    .line 606
    iget p1, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->O:I

    .line 607
    .line 608
    iget v1, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->Q:I

    .line 609
    .line 610
    iget v2, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->S:F

    .line 611
    .line 612
    invoke-virtual {v0, p0, p1, v1, v2}, Lc2/e;->V(IIIF)V

    .line 613
    .line 614
    .line 615
    return-void
.end method

.method public final c(I)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/view/View;

    .line 8
    .line 9
    return-object p0
.end method

.method public final checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    .line 1
    instance-of p0, p1, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 2
    .line 3
    return p0
.end method

.method public final d(Landroid/view/View;)Lc2/e;
    .locals 1

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    if-eqz p1, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    instance-of p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 21
    .line 22
    iget-object p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->q0:Lc2/e;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 30
    .line 31
    invoke-direct {v0, p0}, Landroidx/constraintlayout/widget/ConstraintLayout$b;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    instance-of p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 42
    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 50
    .line 51
    iget-object p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->q0:Lc2/e;

    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_2
    const/4 p0, 0x0

    .line 55
    return-object p0
.end method

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    .line 5
    .line 6
    if-eqz v2, :cond_0

    .line 7
    .line 8
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-lez v3, :cond_0

    .line 13
    .line 14
    move v4, v1

    .line 15
    :goto_0
    if-ge v4, v3, :cond_0

    .line 16
    .line 17
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    check-cast v5, Landroidx/constraintlayout/widget/b;

    .line 22
    .line 23
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    add-int/lit8 v4, v4, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-super/range {p0 .. p1}, Landroid/view/ViewGroup;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    int-to-float v2, v2

    .line 43
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    int-to-float v3, v3

    .line 48
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    move v5, v1

    .line 53
    :goto_1
    if-ge v5, v4, :cond_3

    .line 54
    .line 55
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    const/16 v8, 0x8

    .line 64
    .line 65
    if-ne v7, v8, :cond_1

    .line 66
    .line 67
    goto/16 :goto_2

    .line 68
    .line 69
    :cond_1
    invoke-virtual {v6}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    if-eqz v6, :cond_2

    .line 74
    .line 75
    instance-of v7, v6, Ljava/lang/String;

    .line 76
    .line 77
    if-eqz v7, :cond_2

    .line 78
    .line 79
    check-cast v6, Ljava/lang/String;

    .line 80
    .line 81
    const-string v7, ","

    .line 82
    .line 83
    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    array-length v7, v6

    .line 88
    const/4 v8, 0x4

    .line 89
    if-ne v7, v8, :cond_2

    .line 90
    .line 91
    aget-object v7, v6, v1

    .line 92
    .line 93
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    const/4 v8, 0x1

    .line 98
    aget-object v8, v6, v8

    .line 99
    .line 100
    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    const/4 v9, 0x2

    .line 105
    aget-object v9, v6, v9

    .line 106
    .line 107
    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 108
    .line 109
    .line 110
    move-result v9

    .line 111
    const/4 v10, 0x3

    .line 112
    aget-object v6, v6, v10

    .line 113
    .line 114
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    int-to-float v7, v7

    .line 119
    const/high16 v10, 0x44870000    # 1080.0f

    .line 120
    .line 121
    div-float/2addr v7, v10

    .line 122
    mul-float/2addr v7, v2

    .line 123
    float-to-int v7, v7

    .line 124
    int-to-float v8, v8

    .line 125
    const/high16 v11, 0x44f00000    # 1920.0f

    .line 126
    .line 127
    div-float/2addr v8, v11

    .line 128
    mul-float/2addr v8, v3

    .line 129
    float-to-int v8, v8

    .line 130
    int-to-float v9, v9

    .line 131
    div-float/2addr v9, v10

    .line 132
    mul-float/2addr v9, v2

    .line 133
    float-to-int v9, v9

    .line 134
    int-to-float v6, v6

    .line 135
    div-float/2addr v6, v11

    .line 136
    mul-float/2addr v6, v3

    .line 137
    float-to-int v6, v6

    .line 138
    new-instance v15, Landroid/graphics/Paint;

    .line 139
    .line 140
    invoke-direct {v15}, Landroid/graphics/Paint;-><init>()V

    .line 141
    .line 142
    .line 143
    const/high16 v10, -0x10000

    .line 144
    .line 145
    invoke-virtual {v15, v10}, Landroid/graphics/Paint;->setColor(I)V

    .line 146
    .line 147
    .line 148
    int-to-float v11, v7

    .line 149
    int-to-float v12, v8

    .line 150
    add-int/2addr v7, v9

    .line 151
    int-to-float v13, v7

    .line 152
    move v14, v12

    .line 153
    move-object/from16 v10, p1

    .line 154
    .line 155
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 156
    .line 157
    .line 158
    move v7, v11

    .line 159
    add-int/2addr v8, v6

    .line 160
    int-to-float v14, v8

    .line 161
    move v11, v13

    .line 162
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 163
    .line 164
    .line 165
    move v6, v12

    .line 166
    move v12, v14

    .line 167
    move v13, v7

    .line 168
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 169
    .line 170
    .line 171
    move v7, v11

    .line 172
    move v11, v13

    .line 173
    move v14, v6

    .line 174
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 175
    .line 176
    .line 177
    move/from16 v16, v14

    .line 178
    .line 179
    move v14, v12

    .line 180
    move/from16 v12, v16

    .line 181
    .line 182
    const v6, -0xff0100

    .line 183
    .line 184
    .line 185
    invoke-virtual {v15, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 186
    .line 187
    .line 188
    move v13, v7

    .line 189
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 190
    .line 191
    .line 192
    move/from16 v16, v14

    .line 193
    .line 194
    move v14, v12

    .line 195
    move/from16 v12, v16

    .line 196
    .line 197
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 198
    .line 199
    .line 200
    :cond_2
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 201
    .line 202
    goto/16 :goto_1

    .line 203
    .line 204
    :cond_3
    return-void
.end method

.method public final e(Landroid/util/AttributeSet;I)V
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    .line 2
    .line 3
    iput-object p0, v0, Lc2/e;->i0:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->L:Landroidx/constraintlayout/widget/ConstraintLayout$c;

    .line 6
    .line 7
    iput-object v1, v0, Lc2/f;->z0:Ld2/b$b;

    .line 8
    .line 9
    iget-object v2, v0, Lc2/f;->x0:Ld2/e;

    .line 10
    .line 11
    iput-object v1, v2, Ld2/e;->f:Ld2/b$b;

    .line 12
    .line 13
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {v1, v2, p0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Landroidx/constraintlayout/widget/c;

    .line 24
    .line 25
    if-eqz p1, :cond_8

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sget-object v3, Lg2/d;->b:[I

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-virtual {v2, p1, v3, p2, v4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    move v2, v4

    .line 43
    :goto_0
    if-ge v2, p2, :cond_7

    .line 44
    .line 45
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    const/16 v5, 0x10

    .line 50
    .line 51
    if-ne v3, v5, :cond_0

    .line 52
    .line 53
    iget v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    .line 54
    .line 55
    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_0
    const/16 v5, 0x11

    .line 63
    .line 64
    if-ne v3, v5, :cond_1

    .line 65
    .line 66
    iget v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    .line 67
    .line 68
    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_1
    const/16 v5, 0xe

    .line 76
    .line 77
    if-ne v3, v5, :cond_2

    .line 78
    .line 79
    iget v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    .line 80
    .line 81
    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_2
    const/16 v5, 0xf

    .line 89
    .line 90
    if-ne v3, v5, :cond_3

    .line 91
    .line 92
    iget v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    .line 93
    .line 94
    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_3
    const/16 v5, 0x71

    .line 102
    .line 103
    if-ne v3, v5, :cond_4

    .line 104
    .line 105
    iget v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    .line 106
    .line 107
    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_4
    const/16 v5, 0x38

    .line 115
    .line 116
    if-ne v3, v5, :cond_5

    .line 117
    .line 118
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    if-eqz v3, :cond_6

    .line 123
    .line 124
    :try_start_0
    invoke-virtual {p0, v3}, Landroidx/constraintlayout/widget/ConstraintLayout;->g(I)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :catch_0
    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:Lg2/a;

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_5
    const/16 v5, 0x22

    .line 132
    .line 133
    if-ne v3, v5, :cond_6

    .line 134
    .line 135
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    :try_start_1
    new-instance v5, Landroidx/constraintlayout/widget/c;

    .line 140
    .line 141
    invoke-direct {v5}, Landroidx/constraintlayout/widget/c;-><init>()V

    .line 142
    .line 143
    .line 144
    iput-object v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Landroidx/constraintlayout/widget/c;

    .line 145
    .line 146
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    invoke-virtual {v5, v6, v3}, Landroidx/constraintlayout/widget/c;->k(Landroid/content/Context;I)V
    :try_end_1
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :catch_1
    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Landroidx/constraintlayout/widget/c;

    .line 155
    .line 156
    :goto_1
    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->x:I

    .line 157
    .line 158
    :cond_6
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_7
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 162
    .line 163
    .line 164
    :cond_8
    iget p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    .line 165
    .line 166
    iput p0, v0, Lc2/f;->I0:I

    .line 167
    .line 168
    const/16 p0, 0x200

    .line 169
    .line 170
    invoke-virtual {v0, p0}, Lc2/f;->f0(I)Z

    .line 171
    .line 172
    .line 173
    move-result p0

    .line 174
    sput-boolean p0, LV1/d;->q:Z

    .line 175
    .line 176
    return-void
.end method

.method public final f()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 10
    .line 11
    const/high16 v1, 0x400000

    .line 12
    .line 13
    and-int/2addr v0, v1

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    const/4 v0, 0x1

    .line 21
    if-ne v0, p0, :cond_0

    .line 22
    .line 23
    return v0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
.end method

.method public final forceLayout()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    .line 3
    .line 4
    invoke-super {p0}, Landroid/view/View;->forceLayout()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public g(I)V
    .locals 2

    .line 1
    new-instance v0, Lg2/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p0, p1}, Lg2/a;-><init>(Landroid/content/Context;Landroidx/constraintlayout/widget/ConstraintLayout;I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:Lg2/a;

    .line 11
    .line 12
    return-void
.end method

.method public final generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 1
    new-instance p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 2
    .line 3
    const/4 v0, -0x2

    .line 4
    invoke-direct {p0, v0}, Landroidx/constraintlayout/widget/ConstraintLayout$b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method

.method public final generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 1
    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p0

    invoke-direct {v0, p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout$b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0
.end method

.method public final generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 2
    new-instance p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout$b;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object p0
.end method

.method public getMaxHeight()I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    .line 2
    .line 3
    return p0
.end method

.method public getMaxWidth()I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    .line 2
    .line 3
    return p0
.end method

.method public getMinHeight()I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public getMinWidth()I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public getOptimizationLevel()I
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    .line 2
    .line 3
    iget p0, p0, Lc2/f;->I0:I

    .line 4
    .line 5
    return p0
.end method

.method public getSceneString()Ljava/lang/String;
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    .line 7
    .line 8
    iget-object v2, v1, Lc2/e;->k:Ljava/lang/String;

    .line 9
    .line 10
    const/4 v3, -0x1

    .line 11
    if-nez v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eq v2, v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v4, v2}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iput-object v2, v1, Lc2/e;->k:Ljava/lang/String;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-string v2, "parent"

    .line 35
    .line 36
    iput-object v2, v1, Lc2/e;->k:Ljava/lang/String;

    .line 37
    .line 38
    :cond_1
    :goto_0
    iget-object v2, v1, Lc2/e;->l0:Ljava/lang/String;

    .line 39
    .line 40
    if-nez v2, :cond_2

    .line 41
    .line 42
    iget-object v2, v1, Lc2/e;->k:Ljava/lang/String;

    .line 43
    .line 44
    iput-object v2, v1, Lc2/e;->l0:Ljava/lang/String;

    .line 45
    .line 46
    :cond_2
    iget-object v2, v1, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    :cond_3
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_5

    .line 57
    .line 58
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    check-cast v4, Lc2/e;

    .line 63
    .line 64
    iget-object v5, v4, Lc2/e;->i0:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v5, Landroid/view/View;

    .line 67
    .line 68
    if-eqz v5, :cond_3

    .line 69
    .line 70
    iget-object v6, v4, Lc2/e;->k:Ljava/lang/String;

    .line 71
    .line 72
    if-nez v6, :cond_4

    .line 73
    .line 74
    invoke-virtual {v5}, Landroid/view/View;->getId()I

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-eq v5, v3, :cond_4

    .line 79
    .line 80
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    invoke-virtual {v6, v5}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    iput-object v5, v4, Lc2/e;->k:Ljava/lang/String;

    .line 93
    .line 94
    :cond_4
    iget-object v5, v4, Lc2/e;->l0:Ljava/lang/String;

    .line 95
    .line 96
    if-nez v5, :cond_3

    .line 97
    .line 98
    iget-object v5, v4, Lc2/e;->k:Ljava/lang/String;

    .line 99
    .line 100
    iput-object v5, v4, Lc2/e;->l0:Ljava/lang/String;

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_5
    invoke-virtual {v1, v0}, Lc2/f;->s(Ljava/lang/StringBuilder;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0
.end method

.method public final h(IIIIZZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->L:Landroidx/constraintlayout/widget/ConstraintLayout$c;

    .line 2
    .line 3
    iget v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->e:I

    .line 4
    .line 5
    iget v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->d:I

    .line 6
    .line 7
    add-int/2addr p3, v0

    .line 8
    add-int/2addr p4, v1

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-static {p3, p1, v0}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-static {p4, p2, v0}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    const p3, 0xffffff

    .line 19
    .line 20
    .line 21
    and-int/2addr p1, p3

    .line 22
    and-int/2addr p2, p3

    .line 23
    iget p3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    .line 24
    .line 25
    invoke-static {p3, p1}, Ljava/lang/Math;->min(II)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iget p3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    .line 30
    .line 31
    invoke-static {p3, p2}, Ljava/lang/Math;->min(II)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    const/high16 p3, 0x1000000

    .line 36
    .line 37
    if-eqz p5, :cond_0

    .line 38
    .line 39
    or-int/2addr p1, p3

    .line 40
    :cond_0
    if-eqz p6, :cond_1

    .line 41
    .line 42
    or-int/2addr p2, p3

    .line 43
    :cond_1
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final l(Lc2/f;III)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static/range {p3 .. p3}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-static/range {p3 .. p3}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    invoke-static/range {p4 .. p4}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    invoke-static/range {p4 .. p4}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    const/4 v7, 0x0

    .line 26
    invoke-static {v7, v6}, Ljava/lang/Math;->max(II)I

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 31
    .line 32
    .line 33
    move-result v8

    .line 34
    invoke-static {v7, v8}, Ljava/lang/Math;->max(II)I

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    add-int v9, v6, v8

    .line 39
    .line 40
    invoke-direct {v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->getPaddingWidth()I

    .line 41
    .line 42
    .line 43
    move-result v10

    .line 44
    iget-object v11, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->L:Landroidx/constraintlayout/widget/ConstraintLayout$c;

    .line 45
    .line 46
    iput v6, v11, Landroidx/constraintlayout/widget/ConstraintLayout$c;->b:I

    .line 47
    .line 48
    iput v8, v11, Landroidx/constraintlayout/widget/ConstraintLayout$c;->c:I

    .line 49
    .line 50
    iput v10, v11, Landroidx/constraintlayout/widget/ConstraintLayout$c;->d:I

    .line 51
    .line 52
    iput v9, v11, Landroidx/constraintlayout/widget/ConstraintLayout$c;->e:I

    .line 53
    .line 54
    move/from16 v8, p3

    .line 55
    .line 56
    iput v8, v11, Landroidx/constraintlayout/widget/ConstraintLayout$c;->f:I

    .line 57
    .line 58
    move/from16 v8, p4

    .line 59
    .line 60
    iput v8, v11, Landroidx/constraintlayout/widget/ConstraintLayout$c;->g:I

    .line 61
    .line 62
    invoke-virtual {v0}, Landroid/view/View;->getPaddingStart()I

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    invoke-static {v7, v8}, Ljava/lang/Math;->max(II)I

    .line 67
    .line 68
    .line 69
    move-result v8

    .line 70
    invoke-virtual {v0}, Landroid/view/View;->getPaddingEnd()I

    .line 71
    .line 72
    .line 73
    move-result v12

    .line 74
    invoke-static {v7, v12}, Ljava/lang/Math;->max(II)I

    .line 75
    .line 76
    .line 77
    move-result v12

    .line 78
    if-gtz v8, :cond_1

    .line 79
    .line 80
    if-lez v12, :cond_0

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    invoke-static {v7, v8}, Ljava/lang/Math;->max(II)I

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    goto :goto_1

    .line 92
    :cond_1
    :goto_0
    invoke-virtual {v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->f()Z

    .line 93
    .line 94
    .line 95
    move-result v13

    .line 96
    if-eqz v13, :cond_2

    .line 97
    .line 98
    move v8, v12

    .line 99
    :cond_2
    :goto_1
    sub-int/2addr v3, v10

    .line 100
    sub-int/2addr v5, v9

    .line 101
    iget v9, v11, Landroidx/constraintlayout/widget/ConstraintLayout$c;->e:I

    .line 102
    .line 103
    iget v10, v11, Landroidx/constraintlayout/widget/ConstraintLayout$c;->d:I

    .line 104
    .line 105
    sget-object v11, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 106
    .line 107
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 108
    .line 109
    .line 110
    move-result v12

    .line 111
    const/high16 v13, 0x40000000    # 2.0f

    .line 112
    .line 113
    const/high16 v14, -0x80000000

    .line 114
    .line 115
    if-eq v2, v14, :cond_6

    .line 116
    .line 117
    if-eqz v2, :cond_4

    .line 118
    .line 119
    if-eq v2, v13, :cond_3

    .line 120
    .line 121
    move v15, v7

    .line 122
    :goto_2
    move-object v13, v11

    .line 123
    goto :goto_4

    .line 124
    :cond_3
    iget v15, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    .line 125
    .line 126
    sub-int/2addr v15, v10

    .line 127
    invoke-static {v15, v3}, Ljava/lang/Math;->min(II)I

    .line 128
    .line 129
    .line 130
    move-result v15

    .line 131
    goto :goto_2

    .line 132
    :cond_4
    sget-object v15, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 133
    .line 134
    if-nez v12, :cond_5

    .line 135
    .line 136
    iget v13, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    .line 137
    .line 138
    invoke-static {v7, v13}, Ljava/lang/Math;->max(II)I

    .line 139
    .line 140
    .line 141
    move-result v13

    .line 142
    :goto_3
    move-object/from16 v17, v15

    .line 143
    .line 144
    move v15, v13

    .line 145
    move-object/from16 v13, v17

    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_5
    move-object v13, v15

    .line 149
    move v15, v7

    .line 150
    goto :goto_4

    .line 151
    :cond_6
    sget-object v15, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 152
    .line 153
    if-nez v12, :cond_7

    .line 154
    .line 155
    iget v13, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    .line 156
    .line 157
    invoke-static {v7, v13}, Ljava/lang/Math;->max(II)I

    .line 158
    .line 159
    .line 160
    move-result v13

    .line 161
    goto :goto_3

    .line 162
    :cond_7
    move-object v13, v15

    .line 163
    move v15, v3

    .line 164
    :goto_4
    if-eq v4, v14, :cond_b

    .line 165
    .line 166
    if-eqz v4, :cond_a

    .line 167
    .line 168
    const/high16 v14, 0x40000000    # 2.0f

    .line 169
    .line 170
    if-eq v4, v14, :cond_9

    .line 171
    .line 172
    :cond_8
    move v12, v7

    .line 173
    goto :goto_5

    .line 174
    :cond_9
    iget v12, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    .line 175
    .line 176
    sub-int/2addr v12, v9

    .line 177
    invoke-static {v12, v5}, Ljava/lang/Math;->min(II)I

    .line 178
    .line 179
    .line 180
    move-result v12

    .line 181
    goto :goto_5

    .line 182
    :cond_a
    sget-object v11, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 183
    .line 184
    if-nez v12, :cond_8

    .line 185
    .line 186
    iget v12, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    .line 187
    .line 188
    invoke-static {v7, v12}, Ljava/lang/Math;->max(II)I

    .line 189
    .line 190
    .line 191
    move-result v12

    .line 192
    goto :goto_5

    .line 193
    :cond_b
    sget-object v11, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 194
    .line 195
    if-nez v12, :cond_c

    .line 196
    .line 197
    iget v12, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    .line 198
    .line 199
    invoke-static {v7, v12}, Ljava/lang/Math;->max(II)I

    .line 200
    .line 201
    .line 202
    move-result v12

    .line 203
    goto :goto_5

    .line 204
    :cond_c
    move v12, v5

    .line 205
    :goto_5
    invoke-virtual {v1}, Lc2/e;->v()I

    .line 206
    .line 207
    .line 208
    move-result v14

    .line 209
    const/4 v7, 0x1

    .line 210
    if-ne v15, v14, :cond_e

    .line 211
    .line 212
    invoke-virtual {v1}, Lc2/e;->p()I

    .line 213
    .line 214
    .line 215
    move-result v14

    .line 216
    if-eq v12, v14, :cond_d

    .line 217
    .line 218
    goto :goto_7

    .line 219
    :cond_d
    :goto_6
    const/4 v14, 0x0

    .line 220
    goto :goto_8

    .line 221
    :cond_e
    :goto_7
    iget-object v14, v1, Lc2/f;->x0:Ld2/e;

    .line 222
    .line 223
    iput-boolean v7, v14, Ld2/e;->c:Z

    .line 224
    .line 225
    goto :goto_6

    .line 226
    :goto_8
    iput v14, v1, Lc2/e;->b0:I

    .line 227
    .line 228
    iput v14, v1, Lc2/e;->c0:I

    .line 229
    .line 230
    move/from16 p3, v7

    .line 231
    .line 232
    iget v7, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    .line 233
    .line 234
    sub-int/2addr v7, v10

    .line 235
    move/from16 v16, v14

    .line 236
    .line 237
    iget-object v14, v1, Lc2/e;->D:[I

    .line 238
    .line 239
    aput v7, v14, v16

    .line 240
    .line 241
    iget v7, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    .line 242
    .line 243
    sub-int/2addr v7, v9

    .line 244
    aput v7, v14, p3

    .line 245
    .line 246
    move/from16 v14, v16

    .line 247
    .line 248
    iput v14, v1, Lc2/e;->e0:I

    .line 249
    .line 250
    iput v14, v1, Lc2/e;->f0:I

    .line 251
    .line 252
    invoke-virtual {v1, v13}, Lc2/e;->S(Lc2/e$b;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v1, v15}, Lc2/e;->W(I)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v1, v11}, Lc2/e;->U(Lc2/e$b;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v1, v12}, Lc2/e;->R(I)V

    .line 262
    .line 263
    .line 264
    iget v7, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    .line 265
    .line 266
    sub-int/2addr v7, v10

    .line 267
    if-gez v7, :cond_f

    .line 268
    .line 269
    iput v14, v1, Lc2/e;->e0:I

    .line 270
    .line 271
    goto :goto_9

    .line 272
    :cond_f
    iput v7, v1, Lc2/e;->e0:I

    .line 273
    .line 274
    :goto_9
    iget v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    .line 275
    .line 276
    sub-int/2addr v0, v9

    .line 277
    if-gez v0, :cond_10

    .line 278
    .line 279
    iput v14, v1, Lc2/e;->f0:I

    .line 280
    .line 281
    :goto_a
    move-object v0, v1

    .line 282
    move v7, v6

    .line 283
    move v6, v8

    .line 284
    move/from16 v1, p2

    .line 285
    .line 286
    goto :goto_b

    .line 287
    :cond_10
    iput v0, v1, Lc2/e;->f0:I

    .line 288
    .line 289
    goto :goto_a

    .line 290
    :goto_b
    invoke-virtual/range {v0 .. v7}, Lc2/f;->d0(IIIIIII)V

    .line 291
    .line 292
    .line 293
    return-void
.end method

.method public onLayout(ZIIII)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 p3, 0x0

    .line 10
    move p4, p3

    .line 11
    :goto_0
    if-ge p4, p1, :cond_3

    .line 12
    .line 13
    invoke-virtual {p0, p4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p5

    .line 17
    invoke-virtual {p5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 22
    .line 23
    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->q0:Lc2/e;

    .line 24
    .line 25
    invoke-virtual {p5}, Landroid/view/View;->getVisibility()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/16 v3, 0x8

    .line 30
    .line 31
    if-ne v2, v3, :cond_0

    .line 32
    .line 33
    iget-boolean v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->d0:Z

    .line 34
    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    iget-boolean v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->e0:Z

    .line 38
    .line 39
    if-nez v2, :cond_0

    .line 40
    .line 41
    if-nez p2, :cond_0

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    iget-boolean v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->f0:Z

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-virtual {v1}, Lc2/e;->w()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {v1}, Lc2/e;->x()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-virtual {v1}, Lc2/e;->v()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    add-int/2addr v3, v0

    .line 62
    invoke-virtual {v1}, Lc2/e;->p()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    add-int/2addr v1, v2

    .line 67
    invoke-virtual {p5, v0, v2, v3, v1}, Landroid/view/View;->layout(IIII)V

    .line 68
    .line 69
    .line 70
    instance-of v4, p5, Landroidx/constraintlayout/widget/e;

    .line 71
    .line 72
    if-eqz v4, :cond_2

    .line 73
    .line 74
    check-cast p5, Landroidx/constraintlayout/widget/e;

    .line 75
    .line 76
    invoke-virtual {p5}, Landroidx/constraintlayout/widget/e;->getContent()Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object p5

    .line 80
    if-eqz p5, :cond_2

    .line 81
    .line 82
    invoke-virtual {p5, p3}, Landroid/view/View;->setVisibility(I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p5, v0, v2, v3, v1}, Landroid/view/View;->layout(IIII)V

    .line 86
    .line 87
    .line 88
    :cond_2
    :goto_1
    add-int/lit8 p4, p4, 0x1

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_3
    iget-object p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-lez p1, :cond_4

    .line 98
    .line 99
    :goto_2
    if-ge p3, p1, :cond_4

    .line 100
    .line 101
    invoke-virtual {p0, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    check-cast p2, Landroidx/constraintlayout/widget/b;

    .line 106
    .line 107
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    add-int/lit8 p3, p3, 0x1

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_4
    return-void
.end method

.method public onMeasure(II)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v6, p1

    .line 4
    .line 5
    move/from16 v7, p2

    .line 6
    .line 7
    iget v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->M:I

    .line 8
    .line 9
    if-ne v1, v6, :cond_0

    .line 10
    .line 11
    iget v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->Q:I

    .line 12
    .line 13
    :cond_0
    iget-boolean v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    const/4 v3, 0x0

    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    move v4, v3

    .line 24
    :goto_0
    if-ge v4, v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    invoke-virtual {v5}, Landroid/view/View;->isLayoutRequested()Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    iput-boolean v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    :goto_1
    iput v6, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->M:I

    .line 43
    .line 44
    iput v7, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->Q:I

    .line 45
    .line 46
    invoke-virtual {v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->f()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    iget-object v8, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    .line 51
    .line 52
    iput-boolean v1, v8, Lc2/f;->A0:Z

    .line 53
    .line 54
    iget-boolean v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    .line 55
    .line 56
    if-eqz v1, :cond_20

    .line 57
    .line 58
    iput-boolean v3, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    move v4, v3

    .line 65
    :goto_2
    if-ge v4, v1, :cond_4

    .line 66
    .line 67
    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {v5}, Landroid/view/View;->isLayoutRequested()Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    if-eqz v5, :cond_3

    .line 76
    .line 77
    move v9, v2

    .line 78
    goto :goto_3

    .line 79
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_4
    move v9, v3

    .line 83
    :goto_3
    if-eqz v9, :cond_1f

    .line 84
    .line 85
    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 90
    .line 91
    .line 92
    move-result v10

    .line 93
    move v4, v3

    .line 94
    :goto_4
    if-ge v4, v10, :cond_6

    .line 95
    .line 96
    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-virtual {v0, v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->d(Landroid/view/View;)Lc2/e;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    if-nez v5, :cond_5

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_5
    invoke-virtual {v5}, Lc2/e;->H()V

    .line 108
    .line 109
    .line 110
    :goto_5
    add-int/lit8 v4, v4, 0x1

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_6
    const/4 v4, -0x1

    .line 114
    if-eqz v1, :cond_f

    .line 115
    .line 116
    move v5, v3

    .line 117
    :goto_6
    if-ge v5, v10, :cond_f

    .line 118
    .line 119
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object v11

    .line 123
    :try_start_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 124
    .line 125
    .line 126
    move-result-object v12

    .line 127
    invoke-virtual {v11}, Landroid/view/View;->getId()I

    .line 128
    .line 129
    .line 130
    move-result v13

    .line 131
    invoke-virtual {v12, v13}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v12

    .line 135
    invoke-virtual {v11}, Landroid/view/View;->getId()I

    .line 136
    .line 137
    .line 138
    move-result v13

    .line 139
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 140
    .line 141
    .line 142
    move-result-object v13

    .line 143
    if-eqz v12, :cond_9

    .line 144
    .line 145
    iget-object v14, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->y:Ljava/util/HashMap;

    .line 146
    .line 147
    if-nez v14, :cond_7

    .line 148
    .line 149
    new-instance v14, Ljava/util/HashMap;

    .line 150
    .line 151
    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 152
    .line 153
    .line 154
    iput-object v14, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->y:Ljava/util/HashMap;

    .line 155
    .line 156
    :cond_7
    const-string v14, "/"

    .line 157
    .line 158
    invoke-virtual {v12, v14}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 159
    .line 160
    .line 161
    move-result v14

    .line 162
    if-eq v14, v4, :cond_8

    .line 163
    .line 164
    add-int/lit8 v14, v14, 0x1

    .line 165
    .line 166
    invoke-virtual {v12, v14}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v14

    .line 170
    goto :goto_7

    .line 171
    :cond_8
    move-object v14, v12

    .line 172
    :goto_7
    iget-object v15, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->y:Ljava/util/HashMap;

    .line 173
    .line 174
    invoke-virtual {v15, v14, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    :cond_9
    const/16 v13, 0x2f

    .line 178
    .line 179
    invoke-virtual {v12, v13}, Ljava/lang/String;->indexOf(I)I

    .line 180
    .line 181
    .line 182
    move-result v13

    .line 183
    if-eq v13, v4, :cond_a

    .line 184
    .line 185
    add-int/lit8 v13, v13, 0x1

    .line 186
    .line 187
    invoke-virtual {v12, v13}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v12

    .line 191
    :cond_a
    invoke-virtual {v11}, Landroid/view/View;->getId()I

    .line 192
    .line 193
    .line 194
    move-result v11

    .line 195
    if-nez v11, :cond_b

    .line 196
    .line 197
    :goto_8
    move-object v11, v8

    .line 198
    goto :goto_9

    .line 199
    :cond_b
    iget-object v13, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    .line 200
    .line 201
    invoke-virtual {v13, v11}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v13

    .line 205
    check-cast v13, Landroid/view/View;

    .line 206
    .line 207
    if-nez v13, :cond_c

    .line 208
    .line 209
    invoke-virtual {v0, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 210
    .line 211
    .line 212
    move-result-object v13

    .line 213
    if-eqz v13, :cond_c

    .line 214
    .line 215
    if-eq v13, v0, :cond_c

    .line 216
    .line 217
    invoke-virtual {v13}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 218
    .line 219
    .line 220
    move-result-object v11

    .line 221
    if-ne v11, v0, :cond_c

    .line 222
    .line 223
    invoke-virtual {v0, v13}, Landroidx/constraintlayout/widget/ConstraintLayout;->onViewAdded(Landroid/view/View;)V

    .line 224
    .line 225
    .line 226
    :cond_c
    if-ne v13, v0, :cond_d

    .line 227
    .line 228
    goto :goto_8

    .line 229
    :cond_d
    if-nez v13, :cond_e

    .line 230
    .line 231
    const/4 v11, 0x0

    .line 232
    goto :goto_9

    .line 233
    :cond_e
    invoke-virtual {v13}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 234
    .line 235
    .line 236
    move-result-object v11

    .line 237
    check-cast v11, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 238
    .line 239
    iget-object v11, v11, Landroidx/constraintlayout/widget/ConstraintLayout$b;->q0:Lc2/e;

    .line 240
    .line 241
    :goto_9
    iput-object v12, v11, Lc2/e;->l0:Ljava/lang/String;
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 242
    .line 243
    :catch_0
    add-int/lit8 v5, v5, 0x1

    .line 244
    .line 245
    goto/16 :goto_6

    .line 246
    .line 247
    :cond_f
    iget v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->x:I

    .line 248
    .line 249
    if-eq v5, v4, :cond_11

    .line 250
    .line 251
    move v5, v3

    .line 252
    :goto_a
    if-ge v5, v10, :cond_11

    .line 253
    .line 254
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 255
    .line 256
    .line 257
    move-result-object v11

    .line 258
    invoke-virtual {v11}, Landroid/view/View;->getId()I

    .line 259
    .line 260
    .line 261
    move-result v12

    .line 262
    iget v13, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->x:I

    .line 263
    .line 264
    if-ne v12, v13, :cond_10

    .line 265
    .line 266
    instance-of v12, v11, Landroidx/constraintlayout/widget/d;

    .line 267
    .line 268
    if-eqz v12, :cond_10

    .line 269
    .line 270
    check-cast v11, Landroidx/constraintlayout/widget/d;

    .line 271
    .line 272
    invoke-virtual {v11}, Landroidx/constraintlayout/widget/d;->getConstraintSet()Landroidx/constraintlayout/widget/c;

    .line 273
    .line 274
    .line 275
    move-result-object v11

    .line 276
    iput-object v11, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Landroidx/constraintlayout/widget/c;

    .line 277
    .line 278
    :cond_10
    add-int/lit8 v5, v5, 0x1

    .line 279
    .line 280
    goto :goto_a

    .line 281
    :cond_11
    iget-object v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Landroidx/constraintlayout/widget/c;

    .line 282
    .line 283
    if-eqz v5, :cond_12

    .line 284
    .line 285
    invoke-virtual {v5, v0}, Landroidx/constraintlayout/widget/c;->c(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 286
    .line 287
    .line 288
    :cond_12
    iget-object v5, v8, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 289
    .line 290
    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    .line 291
    .line 292
    .line 293
    iget-object v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    .line 294
    .line 295
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 296
    .line 297
    .line 298
    move-result v11

    .line 299
    if-lez v11, :cond_18

    .line 300
    .line 301
    move v12, v3

    .line 302
    :goto_b
    if-ge v12, v11, :cond_18

    .line 303
    .line 304
    invoke-virtual {v5, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v13

    .line 308
    check-cast v13, Landroidx/constraintlayout/widget/b;

    .line 309
    .line 310
    invoke-virtual {v13}, Landroid/view/View;->isInEditMode()Z

    .line 311
    .line 312
    .line 313
    move-result v14

    .line 314
    if-eqz v14, :cond_13

    .line 315
    .line 316
    iget-object v14, v13, Landroidx/constraintlayout/widget/b;->e:Ljava/lang/String;

    .line 317
    .line 318
    invoke-virtual {v13, v14}, Landroidx/constraintlayout/widget/b;->setIds(Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    :cond_13
    iget-object v14, v13, Landroidx/constraintlayout/widget/b;->d:Lc2/j;

    .line 322
    .line 323
    if-nez v14, :cond_14

    .line 324
    .line 325
    goto :goto_d

    .line 326
    :cond_14
    invoke-virtual {v14}, Lc2/j;->b()V

    .line 327
    .line 328
    .line 329
    move v14, v3

    .line 330
    :goto_c
    iget v15, v13, Landroidx/constraintlayout/widget/b;->b:I

    .line 331
    .line 332
    if-ge v14, v15, :cond_17

    .line 333
    .line 334
    iget-object v15, v13, Landroidx/constraintlayout/widget/b;->a:[I

    .line 335
    .line 336
    aget v15, v15, v14

    .line 337
    .line 338
    invoke-virtual {v0, v15}, Landroidx/constraintlayout/widget/ConstraintLayout;->c(I)Landroid/view/View;

    .line 339
    .line 340
    .line 341
    move-result-object v16

    .line 342
    if-nez v16, :cond_15

    .line 343
    .line 344
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 345
    .line 346
    .line 347
    move-result-object v15

    .line 348
    iget-object v3, v13, Landroidx/constraintlayout/widget/b;->h:Ljava/util/HashMap;

    .line 349
    .line 350
    invoke-virtual {v3, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v15

    .line 354
    check-cast v15, Ljava/lang/String;

    .line 355
    .line 356
    invoke-virtual {v13, v0, v15}, Landroidx/constraintlayout/widget/b;->f(Landroidx/constraintlayout/widget/ConstraintLayout;Ljava/lang/String;)I

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    if-eqz v2, :cond_15

    .line 361
    .line 362
    iget-object v4, v13, Landroidx/constraintlayout/widget/b;->a:[I

    .line 363
    .line 364
    aput v2, v4, v14

    .line 365
    .line 366
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 367
    .line 368
    .line 369
    move-result-object v4

    .line 370
    invoke-virtual {v3, v4, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->c(I)Landroid/view/View;

    .line 374
    .line 375
    .line 376
    move-result-object v16

    .line 377
    :cond_15
    move-object/from16 v2, v16

    .line 378
    .line 379
    if-eqz v2, :cond_16

    .line 380
    .line 381
    iget-object v3, v13, Landroidx/constraintlayout/widget/b;->d:Lc2/j;

    .line 382
    .line 383
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->d(Landroid/view/View;)Lc2/e;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    invoke-virtual {v3, v2}, Lc2/j;->a(Lc2/e;)V

    .line 388
    .line 389
    .line 390
    :cond_16
    add-int/lit8 v14, v14, 0x1

    .line 391
    .line 392
    const/4 v2, 0x1

    .line 393
    const/4 v3, 0x0

    .line 394
    const/4 v4, -0x1

    .line 395
    goto :goto_c

    .line 396
    :cond_17
    iget-object v2, v13, Landroidx/constraintlayout/widget/b;->d:Lc2/j;

    .line 397
    .line 398
    invoke-interface {v2}, Lc2/i;->c()V

    .line 399
    .line 400
    .line 401
    :goto_d
    add-int/lit8 v12, v12, 0x1

    .line 402
    .line 403
    const/4 v2, 0x1

    .line 404
    const/4 v3, 0x0

    .line 405
    const/4 v4, -0x1

    .line 406
    goto :goto_b

    .line 407
    :cond_18
    const/4 v2, 0x0

    .line 408
    :goto_e
    if-ge v2, v10, :cond_1c

    .line 409
    .line 410
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 411
    .line 412
    .line 413
    move-result-object v3

    .line 414
    instance-of v4, v3, Landroidx/constraintlayout/widget/e;

    .line 415
    .line 416
    if-eqz v4, :cond_1a

    .line 417
    .line 418
    check-cast v3, Landroidx/constraintlayout/widget/e;

    .line 419
    .line 420
    iget v4, v3, Landroidx/constraintlayout/widget/e;->a:I

    .line 421
    .line 422
    const/4 v5, -0x1

    .line 423
    if-ne v4, v5, :cond_19

    .line 424
    .line 425
    invoke-virtual {v3}, Landroid/view/View;->isInEditMode()Z

    .line 426
    .line 427
    .line 428
    move-result v4

    .line 429
    if-nez v4, :cond_19

    .line 430
    .line 431
    iget v4, v3, Landroidx/constraintlayout/widget/e;->c:I

    .line 432
    .line 433
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 434
    .line 435
    .line 436
    :cond_19
    iget v4, v3, Landroidx/constraintlayout/widget/e;->a:I

    .line 437
    .line 438
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 439
    .line 440
    .line 441
    move-result-object v4

    .line 442
    iput-object v4, v3, Landroidx/constraintlayout/widget/e;->b:Landroid/view/View;

    .line 443
    .line 444
    if-eqz v4, :cond_1b

    .line 445
    .line 446
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 447
    .line 448
    .line 449
    move-result-object v4

    .line 450
    check-cast v4, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 451
    .line 452
    const/4 v11, 0x1

    .line 453
    iput-boolean v11, v4, Landroidx/constraintlayout/widget/ConstraintLayout$b;->f0:Z

    .line 454
    .line 455
    iget-object v4, v3, Landroidx/constraintlayout/widget/e;->b:Landroid/view/View;

    .line 456
    .line 457
    const/4 v12, 0x0

    .line 458
    invoke-virtual {v4, v12}, Landroid/view/View;->setVisibility(I)V

    .line 459
    .line 460
    .line 461
    invoke-virtual {v3, v12}, Landroid/view/View;->setVisibility(I)V

    .line 462
    .line 463
    .line 464
    goto :goto_f

    .line 465
    :cond_1a
    const/4 v5, -0x1

    .line 466
    :cond_1b
    const/4 v11, 0x1

    .line 467
    const/4 v12, 0x0

    .line 468
    :goto_f
    add-int/lit8 v2, v2, 0x1

    .line 469
    .line 470
    goto :goto_e

    .line 471
    :cond_1c
    const/4 v12, 0x0

    .line 472
    iget-object v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->H:Landroid/util/SparseArray;

    .line 473
    .line 474
    invoke-virtual {v5}, Landroid/util/SparseArray;->clear()V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v5, v12, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 481
    .line 482
    .line 483
    move-result v2

    .line 484
    invoke-virtual {v5, v2, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 485
    .line 486
    .line 487
    move v2, v12

    .line 488
    :goto_10
    if-ge v2, v10, :cond_1d

    .line 489
    .line 490
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 491
    .line 492
    .line 493
    move-result-object v3

    .line 494
    invoke-virtual {v0, v3}, Landroidx/constraintlayout/widget/ConstraintLayout;->d(Landroid/view/View;)Lc2/e;

    .line 495
    .line 496
    .line 497
    move-result-object v4

    .line 498
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 499
    .line 500
    .line 501
    move-result v3

    .line 502
    invoke-virtual {v5, v3, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 503
    .line 504
    .line 505
    add-int/lit8 v2, v2, 0x1

    .line 506
    .line 507
    goto :goto_10

    .line 508
    :cond_1d
    :goto_11
    if-ge v12, v10, :cond_1f

    .line 509
    .line 510
    invoke-virtual {v0, v12}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 511
    .line 512
    .line 513
    move-result-object v2

    .line 514
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->d(Landroid/view/View;)Lc2/e;

    .line 515
    .line 516
    .line 517
    move-result-object v3

    .line 518
    if-nez v3, :cond_1e

    .line 519
    .line 520
    goto :goto_12

    .line 521
    :cond_1e
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 522
    .line 523
    .line 524
    move-result-object v4

    .line 525
    check-cast v4, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 526
    .line 527
    invoke-virtual {v8, v3}, Lc2/n;->a(Lc2/e;)V

    .line 528
    .line 529
    .line 530
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->b(ZLandroid/view/View;Lc2/e;Landroidx/constraintlayout/widget/ConstraintLayout$b;Landroid/util/SparseArray;)V

    .line 531
    .line 532
    .line 533
    :goto_12
    add-int/lit8 v12, v12, 0x1

    .line 534
    .line 535
    goto :goto_11

    .line 536
    :cond_1f
    if-eqz v9, :cond_20

    .line 537
    .line 538
    iget-object v1, v8, Lc2/f;->w0:Ld2/b;

    .line 539
    .line 540
    invoke-virtual {v1, v8}, Ld2/b;->c(Lc2/f;)V

    .line 541
    .line 542
    .line 543
    :cond_20
    iget v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    .line 544
    .line 545
    invoke-virtual {v0, v8, v1, v6, v7}, Landroidx/constraintlayout/widget/ConstraintLayout;->l(Lc2/f;III)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v8}, Lc2/e;->v()I

    .line 549
    .line 550
    .line 551
    move-result v3

    .line 552
    invoke-virtual {v8}, Lc2/e;->p()I

    .line 553
    .line 554
    .line 555
    move-result v4

    .line 556
    iget-boolean v5, v8, Lc2/f;->J0:Z

    .line 557
    .line 558
    iget-boolean v1, v8, Lc2/f;->K0:Z

    .line 559
    .line 560
    move v2, v6

    .line 561
    move v6, v1

    .line 562
    move v1, v2

    .line 563
    move v2, v7

    .line 564
    invoke-virtual/range {v0 .. v6}, Landroidx/constraintlayout/widget/ConstraintLayout;->h(IIIIZZ)V

    .line 565
    .line 566
    .line 567
    return-void
.end method

.method public onViewAdded(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onViewAdded(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->d(Landroid/view/View;)Lc2/e;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    instance-of v1, p1, Landroidx/constraintlayout/widget/Guideline;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    instance-of v0, v0, Lc2/h;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 22
    .line 23
    new-instance v1, Lc2/h;

    .line 24
    .line 25
    invoke-direct {v1}, Lc2/h;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->q0:Lc2/e;

    .line 29
    .line 30
    iput-boolean v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->d0:Z

    .line 31
    .line 32
    iget v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->V:I

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Lc2/h;->a0(I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    instance-of v0, p1, Landroidx/constraintlayout/widget/b;

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    move-object v0, p1

    .line 42
    check-cast v0, Landroidx/constraintlayout/widget/b;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroidx/constraintlayout/widget/b;->k()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 52
    .line 53
    iput-boolean v2, v1, Landroidx/constraintlayout/widget/ConstraintLayout$b;->e0:Z

    .line 54
    .line 55
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-nez v3, :cond_1

    .line 62
    .line 63
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    .line 71
    .line 72
    invoke-virtual {v1, v0, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iput-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    .line 76
    .line 77
    return-void
.end method

.method public onViewRemoved(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onViewRemoved(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->remove(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->d(Landroid/view/View;)Lc2/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    .line 18
    .line 19
    iget-object v1, v1, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lc2/e;->H()V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    iput-boolean p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    .line 34
    .line 35
    return-void
.end method

.method public final p(Lc2/e;Landroidx/constraintlayout/widget/ConstraintLayout$b;Landroid/util/SparseArray;ILc2/d$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc2/e;",
            "Landroidx/constraintlayout/widget/ConstraintLayout$b;",
            "Landroid/util/SparseArray<",
            "Lc2/e;",
            ">;I",
            "Lc2/d$a;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {p0, p4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {p3, p4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    check-cast p3, Lc2/e;

    .line 14
    .line 15
    if-eqz p3, :cond_1

    .line 16
    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 20
    .line 21
    .line 22
    move-result-object p4

    .line 23
    instance-of p4, p4, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 24
    .line 25
    if-eqz p4, :cond_1

    .line 26
    .line 27
    const/4 p4, 0x1

    .line 28
    iput-boolean p4, p2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->c0:Z

    .line 29
    .line 30
    sget-object v0, Lc2/d$a;->BASELINE:Lc2/d$a;

    .line 31
    .line 32
    if-ne p5, v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 39
    .line 40
    iput-boolean p4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->c0:Z

    .line 41
    .line 42
    iget-object p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->q0:Lc2/e;

    .line 43
    .line 44
    iput-boolean p4, p0, Lc2/e;->F:Z

    .line 45
    .line 46
    :cond_0
    invoke-virtual {p1, v0}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p3, p5}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    iget p5, p2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->D:I

    .line 55
    .line 56
    iget p2, p2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->C:I

    .line 57
    .line 58
    invoke-virtual {p0, p3, p5, p2, p4}, Lc2/d;->b(Lc2/d;IIZ)Z

    .line 59
    .line 60
    .line 61
    iput-boolean p4, p1, Lc2/e;->F:Z

    .line 62
    .line 63
    sget-object p0, Lc2/d$a;->TOP:Lc2/d$a;

    .line 64
    .line 65
    invoke-virtual {p1, p0}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p0}, Lc2/d;->j()V

    .line 70
    .line 71
    .line 72
    sget-object p0, Lc2/d$a;->BOTTOM:Lc2/d$a;

    .line 73
    .line 74
    invoke-virtual {p1, p0}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p0}, Lc2/d;->j()V

    .line 79
    .line 80
    .line 81
    :cond_1
    return-void
.end method

.method public requestLayout()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    .line 3
    .line 4
    invoke-super {p0}, Landroid/view/View;->requestLayout()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setConstraintSet(Landroidx/constraintlayout/widget/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Landroidx/constraintlayout/widget/c;

    .line 2
    .line 3
    return-void
.end method

.method public setId(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->a:Landroid/util/SparseArray;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->remove(I)V

    .line 8
    .line 9
    .line 10
    invoke-super {p0, p1}, Landroid/view/View;->setId(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {v1, p1, p0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public setMaxHeight(I)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setMaxWidth(I)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:I

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setMinHeight(I)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:I

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setMinWidth(I)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:I

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setOnConstraintsChanged(Lg2/b;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:Lg2/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setOptimizationLevel(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    .line 4
    .line 5
    iput p1, p0, Lc2/f;->I0:I

    .line 6
    .line 7
    const/16 p1, 0x200

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lc2/f;->f0(I)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    sput-boolean p0, LV1/d;->q:Z

    .line 14
    .line 15
    return-void
.end method

.method public final shouldDelayChildPressedState()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
