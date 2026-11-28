.class public Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;
.super Landroidx/recyclerview/widget/RecyclerView;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/view/HIbyTvRecyclerView$a;
    }
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView$a;

.field public b:D

.field public c:Z

.field public d:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;-><init>(Landroid/content/Context;)V

    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 2
    iput-wide v0, p0, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->b:D

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->c:Z

    .line 4
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->d:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 5
    invoke-direct {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const-wide/high16 p1, 0x3ff0000000000000L    # 1.0

    .line 6
    iput-wide p1, p0, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->b:D

    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->c:Z

    .line 8
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->d:Z

    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->H()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 10
    invoke-direct {p0, p1, p2, p3}, Landroidx/recyclerview/widget/RecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const-wide/high16 p1, 0x3ff0000000000000L    # 1.0

    .line 11
    iput-wide p1, p0, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->b:D

    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->c:Z

    .line 13
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->d:Z

    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->H()V

    return-void
.end method

.method private H()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$l;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final G(Landroid/content/Context;F)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    mul-float p2, p2, p1

    .line 12
    .line 13
    const/high16 p1, 0x3f000000    # 0.5f

    .line 14
    .line 15
    add-float/2addr p2, p1

    .line 16
    float-to-int p1, p2

    .line 17
    return p1
.end method

.method public I(Landroid/view/KeyEvent;)Z
    .locals 9

    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getFocusedChild()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eqz v1, :cond_8

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/RecyclerView$o;->getPosition(Landroid/view/View;)I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$o;->getItemCount()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v4, 0x1

    .line 24
    if-eq v2, v4, :cond_1

    .line 25
    .line 26
    add-int/lit8 v5, v2, -0x1

    .line 27
    .line 28
    int-to-double v5, v5

    .line 29
    int-to-double v7, v4

    .line 30
    div-double/2addr v5, v7

    .line 31
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    .line 32
    .line 33
    .line 34
    move-result-wide v5

    .line 35
    const-wide/high16 v7, 0x3ff0000000000000L    # 1.0

    .line 36
    .line 37
    add-double/2addr v5, v7

    .line 38
    double-to-int v5, v5

    .line 39
    if-eqz v3, :cond_0

    .line 40
    .line 41
    add-int/lit8 v6, v3, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move v6, v3

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    int-to-double v5, v2

    .line 47
    int-to-double v7, v4

    .line 48
    div-double/2addr v5, v7

    .line 49
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    .line 50
    .line 51
    .line 52
    move-result-wide v5

    .line 53
    double-to-int v5, v5

    .line 54
    add-int/lit8 v6, v3, 0x1

    .line 55
    .line 56
    :goto_0
    invoke-virtual {p1}, Landroid/view/KeyEvent;->hasNoModifiers()Z

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    if-eqz v7, :cond_8

    .line 61
    .line 62
    const/16 v7, 0x14

    .line 63
    .line 64
    if-eq v0, v7, :cond_2

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_2
    if-ne v6, v5, :cond_3

    .line 68
    .line 69
    sub-int/2addr v2, v4

    .line 70
    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView$a;

    .line 74
    .line 75
    if-eqz v0, :cond_8

    .line 76
    .line 77
    invoke-interface {v0}, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView$a;->a()Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    return p1

    .line 82
    :cond_3
    add-int/2addr v3, v4

    .line 83
    if-ge v3, v2, :cond_4

    .line 84
    .line 85
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    const/16 v5, 0x2bc

    .line 90
    .line 91
    if-le v0, v5, :cond_4

    .line 92
    .line 93
    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 94
    .line 95
    .line 96
    :cond_4
    const/16 v0, 0x82

    .line 97
    .line 98
    invoke-virtual {v1, v0}, Landroid/view/View;->focusSearch(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    if-eqz v0, :cond_8

    .line 103
    .line 104
    invoke-virtual {v0}, Landroid/view/View;->willNotDraw()Z

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    if-eqz v5, :cond_7

    .line 109
    .line 110
    invoke-virtual {v0}, Landroid/view/View;->isDirty()Z

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    if-eqz v5, :cond_5

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    const/high16 v6, 0x44480000    # 800.0f

    .line 126
    .line 127
    invoke-virtual {p0, v5, v6}, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->G(Landroid/content/Context;F)I

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    if-le v0, v5, :cond_6

    .line 132
    .line 133
    return v4

    .line 134
    :cond_6
    if-ge v3, v2, :cond_8

    .line 135
    .line 136
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    const/4 v1, 0x0

    .line 141
    invoke-virtual {p0, v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollBy(II)V

    .line 142
    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_7
    :goto_1
    return v4

    .line 146
    :cond_8
    :goto_2
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    return p1
.end method

.method public dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->I(Landroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public fling(II)Z
    .locals 4

    .line 1
    int-to-double v0, p2

    .line 2
    iget-wide v2, p0, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;->b:D

    .line 3
    .line 4
    mul-double v0, v0, v2

    .line 5
    .line 6
    double-to-int p2, v0

    .line 7
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->fling(II)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public getChildDrawingOrder(II)I
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->getChildDrawingOrder(II)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
