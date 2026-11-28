.class public Lcom/apple/android/music/library/FastScroller;
.super Landroid/widget/LinearLayout;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library/FastScroller$c;,
        Lcom/apple/android/music/library/FastScroller$d;
    }
.end annotation


# static fields
.field public static H:Z = false


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/view/View;

.field public c:Landroid/view/View;

.field public d:Landroidx/recyclerview/widget/RecyclerView;

.field public e:Lcom/apple/android/music/library/FastScroller$d;

.field public f:I

.field public g:Ljava/util/Vector;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Vector<",
            "LN6/k;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Ljava/util/HashMap;

.field public j:Landroid/view/GestureDetector;

.field public k:Ljava/lang/String;

.field public l:Z

.field public x:Z

.field public y:Lf9/b;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/library/FastScroller;->h:Ljava/util/HashMap;

    const/4 p2, 0x0

    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/library/FastScroller;->x:Z

    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/FastScroller;->f(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 6
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/library/FastScroller;->h:Ljava/util/HashMap;

    const/4 p2, 0x0

    .line 7
    iput-boolean p2, p0, Lcom/apple/android/music/library/FastScroller;->x:Z

    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/FastScroller;->f(Landroid/content/Context;)V

    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/library/FastScroller;F)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/FastScroller;->setPosition(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/library/FastScroller;F)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/FastScroller;->setRecyclerViewPosition(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static c(Lcom/apple/android/music/library/FastScroller;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    iget-object v2, p0, Lcom/apple/android/music/library/FastScroller;->g:Ljava/util/Vector;

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/util/Vector;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-lez v2, :cond_0

    .line 12
    .line 13
    iget-object v2, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    new-instance v2, Landroid/animation/AnimatorSet;

    .line 22
    .line 23
    invoke-direct {v2}, Landroid/animation/AnimatorSet;-><init>()V

    .line 24
    .line 25
    .line 26
    iget-object v3, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 27
    .line 28
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    int-to-float v4, v4

    .line 33
    invoke-virtual {v3, v4}, Landroid/view/View;->setPivotX(F)V

    .line 34
    .line 35
    .line 36
    iget-object v3, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    int-to-float v4, v4

    .line 43
    invoke-virtual {v3, v4}, Landroid/view/View;->setPivotY(F)V

    .line 44
    .line 45
    .line 46
    iget-object v3, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 47
    .line 48
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    iget-object v3, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 52
    .line 53
    new-array v4, v1, [F

    .line 54
    .line 55
    fill-array-data v4, :array_0

    .line 56
    .line 57
    .line 58
    const-string v5, "scaleX"

    .line 59
    .line 60
    invoke-static {v3, v5, v4}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    const-wide/16 v4, 0x64

    .line 65
    .line 66
    invoke-virtual {v3, v4, v5}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    iget-object v6, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 71
    .line 72
    const-string v7, "scaleY"

    .line 73
    .line 74
    new-array v8, v1, [F

    .line 75
    .line 76
    fill-array-data v8, :array_1

    .line 77
    .line 78
    .line 79
    invoke-static {v6, v7, v8}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    invoke-virtual {v6, v4, v5}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    iget-object p0, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 88
    .line 89
    const-string v7, "alpha"

    .line 90
    .line 91
    new-array v8, v1, [F

    .line 92
    .line 93
    fill-array-data v8, :array_2

    .line 94
    .line 95
    .line 96
    invoke-static {p0, v7, v8}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-virtual {p0, v4, v5}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    const/4 v4, 0x3

    .line 105
    new-array v4, v4, [Landroid/animation/Animator;

    .line 106
    .line 107
    aput-object v3, v4, v0

    .line 108
    .line 109
    const/4 v0, 0x1

    .line 110
    aput-object v6, v4, v0

    .line 111
    .line 112
    aput-object p0, v4, v1

    .line 113
    .line 114
    invoke-virtual {v2, v4}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2}, Landroid/animation/AnimatorSet;->start()V

    .line 118
    .line 119
    .line 120
    :cond_0
    return-void

    .line 121
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    :array_2
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private setPosition(F)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/library/FastScroller;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    int-to-float v0, v0

    .line 6
    div-float/2addr p1, v0

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/library/FastScroller;->a:Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lcom/apple/android/music/library/FastScroller;->a:Landroid/view/View;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iget v1, p0, Lcom/apple/android/music/library/FastScroller;->f:I

    .line 20
    .line 21
    sub-int/2addr v1, v0

    .line 22
    int-to-float v0, v1

    .line 23
    mul-float/2addr v0, p1

    .line 24
    float-to-int v0, v0

    .line 25
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    int-to-float v0, v0

    .line 34
    iget-object v1, p0, Lcom/apple/android/music/library/FastScroller;->a:Landroid/view/View;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Landroid/view/View;->setY(F)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iget-object v1, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 46
    .line 47
    iget v3, p0, Lcom/apple/android/music/library/FastScroller;->f:I

    .line 48
    .line 49
    sub-int/2addr v3, v0

    .line 50
    int-to-float v0, v3

    .line 51
    mul-float/2addr v0, p1

    .line 52
    float-to-int v0, v0

    .line 53
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    int-to-float v0, v0

    .line 62
    invoke-virtual {v1, v0}, Landroid/view/View;->setY(F)V

    .line 63
    .line 64
    .line 65
    sget-boolean v0, Lcom/apple/android/music/library/FastScroller;->H:Z

    .line 66
    .line 67
    const/4 v1, 0x4

    .line 68
    if-nez v0, :cond_0

    .line 69
    .line 70
    iget-object v0, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 73
    .line 74
    .line 75
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/FastScroller;->g:Ljava/util/Vector;

    .line 76
    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-lez v0, :cond_3

    .line 84
    .line 85
    sget-boolean v0, Lcom/apple/android/music/library/FastScroller;->H:Z

    .line 86
    .line 87
    if-eqz v0, :cond_4

    .line 88
    .line 89
    iget-object v0, p0, Lcom/apple/android/music/library/FastScroller;->g:Ljava/util/Vector;

    .line 90
    .line 91
    if-nez v0, :cond_1

    .line 92
    .line 93
    move p1, v2

    .line 94
    goto :goto_0

    .line 95
    :cond_1
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    add-int/lit8 v0, v0, -0x1

    .line 100
    .line 101
    invoke-virtual {p0, p1, v2, v0}, Lcom/apple/android/music/library/FastScroller;->e(FII)I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/library/FastScroller;->g:Ljava/util/Vector;

    .line 106
    .line 107
    invoke-virtual {v0, p1}, Ljava/util/Vector;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, LN6/k;

    .line 112
    .line 113
    iget-object p1, p1, LN6/k;->a:Ljava/lang/String;

    .line 114
    .line 115
    iget-object v0, p0, Lcom/apple/android/music/library/FastScroller;->k:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-nez v0, :cond_2

    .line 122
    .line 123
    iput-object p1, p0, Lcom/apple/android/music/library/FastScroller;->k:Ljava/lang/String;

    .line 124
    .line 125
    iget-object v0, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 126
    .line 127
    check-cast v0, Landroid/widget/TextView;

    .line 128
    .line 129
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 130
    .line 131
    .line 132
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 133
    .line 134
    invoke-virtual {p0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 139
    .line 140
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 141
    .line 142
    .line 143
    :cond_4
    return-void
.end method

.method private setRecyclerViewPosition(F)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/FastScroller;->d:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lcom/apple/android/music/library/FastScroller;->a:Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/view/View;->getY()F

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    cmpg-float v1, v1, v2

    .line 21
    .line 22
    if-gtz v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/library/FastScroller;->a:Landroid/view/View;

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/view/View;->getY()F

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    iget-object v2, p0, Lcom/apple/android/music/library/FastScroller;->a:Landroid/view/View;

    .line 32
    .line 33
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    int-to-float v2, v2

    .line 38
    add-float/2addr v1, v2

    .line 39
    iget v2, p0, Lcom/apple/android/music/library/FastScroller;->f:I

    .line 40
    .line 41
    add-int/lit8 v3, v2, -0x5

    .line 42
    .line 43
    int-to-float v3, v3

    .line 44
    cmpl-float v1, v1, v3

    .line 45
    .line 46
    if-ltz v1, :cond_1

    .line 47
    .line 48
    const/high16 v2, 0x3f800000    # 1.0f

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    int-to-float v1, v2

    .line 52
    div-float v2, p1, v1

    .line 53
    .line 54
    :goto_0
    add-int/lit8 p1, v0, -0x1

    .line 55
    .line 56
    int-to-float v0, v0

    .line 57
    mul-float/2addr v2, v0

    .line 58
    float-to-int v0, v2

    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    iget-object p0, p0, Lcom/apple/android/music/library/FastScroller;->d:Landroidx/recyclerview/widget/RecyclerView;

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->q0(I)V

    .line 71
    .line 72
    .line 73
    :cond_2
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/FastScroller;->y:Lf9/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {v0}, Lf9/b;->getItemCount()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/library/FastScroller;->g:Ljava/util/Vector;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/util/Vector;->size()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-ge v1, v2, :cond_1

    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/library/FastScroller;->g:Ljava/util/Vector;

    .line 20
    .line 21
    invoke-virtual {v2, v1}, Ljava/util/Vector;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, LN6/k;

    .line 26
    .line 27
    iget-object v3, p0, Lcom/apple/android/music/library/FastScroller;->g:Ljava/util/Vector;

    .line 28
    .line 29
    invoke-virtual {v3, v1}, Ljava/util/Vector;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, LN6/k;

    .line 34
    .line 35
    iget-wide v3, v3, LN6/k;->b:J

    .line 36
    .line 37
    iget-wide v5, v2, LN6/k;->c:J

    .line 38
    .line 39
    add-long/2addr v3, v5

    .line 40
    long-to-float v2, v3

    .line 41
    int-to-float v3, v0

    .line 42
    div-float/2addr v2, v3

    .line 43
    iget-object v3, p0, Lcom/apple/android/music/library/FastScroller;->h:Ljava/util/HashMap;

    .line 44
    .line 45
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v3, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    :goto_1
    return-void
.end method

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x3

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v1, :cond_5

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x2

    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    iget-boolean v0, p0, Lcom/apple/android/music/library/FastScroller;->l:Z

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/library/FastScroller;->c:Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 30
    .line 31
    .line 32
    return v2

    .line 33
    :cond_1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 34
    .line 35
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const v1, 0x7f050016

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_4

    .line 55
    .line 56
    if-nez v0, :cond_2

    .line 57
    .line 58
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    iget-object v3, p0, Lcom/apple/android/music/library/FastScroller;->a:Landroid/view/View;

    .line 63
    .line 64
    invoke-virtual {v3}, Landroid/view/View;->getX()F

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    cmpl-float v1, v1, v3

    .line 69
    .line 70
    if-gtz v1, :cond_3

    .line 71
    .line 72
    :cond_2
    if-eqz v0, :cond_4

    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iget-object v1, p0, Lcom/apple/android/music/library/FastScroller;->a:Landroid/view/View;

    .line 79
    .line 80
    invoke-virtual {v1}, Landroid/view/View;->getX()F

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    cmpg-float v0, v0, v1

    .line 85
    .line 86
    if-gez v0, :cond_4

    .line 87
    .line 88
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/library/FastScroller;->c:Landroid/view/View;

    .line 89
    .line 90
    invoke-virtual {v0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 91
    .line 92
    .line 93
    iget-object p0, p0, Lcom/apple/android/music/library/FastScroller;->a:Landroid/view/View;

    .line 94
    .line 95
    invoke-virtual {p0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 96
    .line 97
    .line 98
    return v2

    .line 99
    :cond_4
    invoke-super {p0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    return p0

    .line 104
    :cond_5
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 105
    .line 106
    const/4 v0, 0x4

    .line 107
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 108
    .line 109
    .line 110
    const/4 p1, 0x0

    .line 111
    iput-boolean p1, p0, Lcom/apple/android/music/library/FastScroller;->l:Z

    .line 112
    .line 113
    sput-boolean p1, Lcom/apple/android/music/library/FastScroller;->H:Z

    .line 114
    .line 115
    return v2
.end method

.method public final e(FII)I
    .locals 6

    .line 1
    sub-int v0, p3, p2

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/library/FastScroller;->h:Ljava/util/HashMap;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-gt v0, v2, :cond_1

    .line 7
    .line 8
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v1, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Ljava/lang/Float;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    cmpg-float p0, p1, p0

    .line 23
    .line 24
    if-gez p0, :cond_0

    .line 25
    .line 26
    return p2

    .line 27
    :cond_0
    return p3

    .line 28
    :cond_1
    add-int v0, p2, p3

    .line 29
    .line 30
    int-to-double v2, v0

    .line 31
    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    .line 32
    .line 33
    div-double/2addr v2, v4

    .line 34
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 35
    .line 36
    .line 37
    move-result-wide v2

    .line 38
    double-to-int v0, v2

    .line 39
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Ljava/lang/Float;

    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    cmpg-float v1, p1, v1

    .line 54
    .line 55
    if-gez v1, :cond_2

    .line 56
    .line 57
    invoke-virtual {p0, p1, p2, v0}, Lcom/apple/android/music/library/FastScroller;->e(FII)I

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    return p0

    .line 62
    :cond_2
    invoke-virtual {p0, p1, v0, p3}, Lcom/apple/android/music/library/FastScroller;->e(FII)I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    return p0
.end method

.method public final f(Landroid/content/Context;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/View;->setActivated(Z)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f0d022c

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    const v0, 0x7f0a03d6

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/apple/android/music/library/FastScroller;->a:Landroid/view/View;

    .line 30
    .line 31
    const v0, 0x7f0a03d7

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 39
    .line 40
    const v0, 0x7f0a096e

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/library/FastScroller;->c:Landroid/view/View;

    .line 48
    .line 49
    new-instance v0, Landroid/view/GestureDetector;

    .line 50
    .line 51
    new-instance v1, Lcom/apple/android/music/library/FastScroller$c;

    .line 52
    .line 53
    invoke-direct {v1, p0}, Lcom/apple/android/music/library/FastScroller$c;-><init>(Lcom/apple/android/music/library/FastScroller;)V

    .line 54
    .line 55
    .line 56
    invoke-direct {v0, p1, v1}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, Lcom/apple/android/music/library/FastScroller;->j:Landroid/view/GestureDetector;

    .line 60
    .line 61
    iget-object p1, p0, Lcom/apple/android/music/library/FastScroller;->c:Landroid/view/View;

    .line 62
    .line 63
    new-instance v0, Lcom/apple/android/music/library/FastScroller$a;

    .line 64
    .line 65
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/FastScroller$a;-><init>(Lcom/apple/android/music/library/FastScroller;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/apple/android/music/library/FastScroller;->a:Landroid/view/View;

    .line 72
    .line 73
    new-instance v0, Lcom/apple/android/music/library/FastScroller$b;

    .line 74
    .line 75
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/FastScroller$b;-><init>(Lcom/apple/android/music/library/FastScroller;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public getBubble()Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/FastScroller;->a:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public getHandle()Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/FastScroller;->b:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public getScrollBase()Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/FastScroller;->c:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public getScrollListener()Lcom/apple/android/music/library/FastScroller$d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/FastScroller;->e:Lcom/apple/android/music/library/FastScroller$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lcom/apple/android/music/library/FastScroller;->f:I

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library/FastScroller;->e:Lcom/apple/android/music/library/FastScroller$d;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    iput p2, p0, Lcom/apple/android/music/library/FastScroller$d;->c:I

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setDataSource(Lf9/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/FastScroller;->y:Lf9/b;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-object p1, p1, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->n()Ljava/util/Vector;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/library/FastScroller;->g:Ljava/util/Vector;

    .line 16
    .line 17
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/library/FastScroller;->g:Ljava/util/Vector;

    .line 18
    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/util/Vector;->size()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-lez p1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/library/FastScroller;->d()V

    .line 28
    .line 29
    .line 30
    :cond_2
    return-void
.end method

.method public setRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/FastScroller;->d:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-void
.end method

.method public setScrollListener(Lcom/apple/android/music/library/FastScroller$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/FastScroller;->e:Lcom/apple/android/music/library/FastScroller$d;

    .line 2
    .line 3
    return-void
.end method

.method public setSectionsData(Ljava/util/Vector;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Vector<",
            "LN6/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/FastScroller;->g:Ljava/util/Vector;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/util/Vector;->size()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-lez p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/library/FastScroller;->d()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
