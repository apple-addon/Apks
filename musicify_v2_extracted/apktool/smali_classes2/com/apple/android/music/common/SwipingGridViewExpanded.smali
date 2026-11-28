.class public Lcom/apple/android/music/common/SwipingGridViewExpanded;
.super Landroid/view/ViewGroup;
.source "MusicApp"


# instance fields
.field public final a:I

.field public final b:Landroid/view/LayoutInflater;

.field public c:Lcom/apple/android/music/common/R0;

.field public d:Lq8/w0;

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field public f:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/SwipingGridViewExpanded;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/SwipingGridViewExpanded;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->b:Landroid/view/LayoutInflater;

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f0703f3

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p2

    iput p2, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->a:I

    .line 6
    invoke-static {p1}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_0

    .line 7
    div-int/lit8 p2, p2, 0x2

    iput p2, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->a:I

    :cond_0
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->e:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_4

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->d:Lq8/w0;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_3

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->e:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x4

    .line 23
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iput v0, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->f:I

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    move v1, v0

    .line 31
    :goto_0
    iget v2, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->f:I

    .line 32
    .line 33
    if-ge v1, v2, :cond_3

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-gt v2, v1, :cond_2

    .line 40
    .line 41
    iget-object v2, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->d:Lq8/w0;

    .line 42
    .line 43
    const v3, 0x7f0d0396

    .line 44
    .line 45
    .line 46
    iget-object v4, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->b:Landroid/view/LayoutInflater;

    .line 47
    .line 48
    if-eqz v2, :cond_1

    .line 49
    .line 50
    invoke-static {v4, v3, p0, v0, v2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    sget-object v2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 56
    .line 57
    invoke-static {v4, v3, p0, v0, v2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    :goto_1
    iget-object v3, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 62
    .line 63
    invoke-virtual {p0, v3, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_2
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    sget-object v3, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 72
    .line 73
    invoke-static {v2}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    :goto_2
    iget-object v3, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->e:Ljava/util/List;

    .line 78
    .line 79
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    const/16 v4, 0x5c

    .line 84
    .line 85
    invoke-virtual {v2, v4, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    const/16 v3, 0x5f

    .line 89
    .line 90
    iget-object v4, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->c:Lcom/apple/android/music/common/R0;

    .line 91
    .line 92
    invoke-virtual {v2, v3, v4}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 96
    .line 97
    .line 98
    add-int/lit8 v1, v1, 0x1

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_3
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-ge v2, v0, :cond_4

    .line 106
    .line 107
    iget v0, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->f:I

    .line 108
    .line 109
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    iget v2, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->f:I

    .line 114
    .line 115
    sub-int/2addr v1, v2

    .line 116
    invoke-virtual {p0, v0, v1}, Landroid/view/ViewGroup;->removeViews(II)V

    .line 117
    .line 118
    .line 119
    :cond_4
    :goto_3
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 p3, 0x0

    .line 10
    invoke-virtual {p0, p3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p4

    .line 14
    const/4 p5, 0x1

    .line 15
    invoke-virtual {p0, p5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p5

    .line 19
    const/4 v0, 0x2

    .line 20
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x3

    .line 25
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz p4, :cond_0

    .line 30
    .line 31
    invoke-virtual {p4}, Landroid/view/View;->getMeasuredHeight()I

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    invoke-virtual {p4}, Landroid/view/View;->getMeasuredWidth()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-static {p4, p1, p2, v2, p3}, Lcom/apple/android/music/utils/f1;->k(Landroid/view/View;IIII)V

    .line 40
    .line 41
    .line 42
    move p4, p3

    .line 43
    move p3, v2

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    move p4, p3

    .line 46
    :goto_0
    iget p0, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->a:I

    .line 47
    .line 48
    if-eqz p5, :cond_1

    .line 49
    .line 50
    add-int v2, p1, p3

    .line 51
    .line 52
    add-int/2addr v2, p0

    .line 53
    invoke-static {p5, v2, p2, p3, p4}, Lcom/apple/android/music/utils/f1;->k(Landroid/view/View;IIII)V

    .line 54
    .line 55
    .line 56
    :cond_1
    if-eqz v0, :cond_2

    .line 57
    .line 58
    add-int p5, p2, p4

    .line 59
    .line 60
    add-int/2addr p5, p0

    .line 61
    invoke-static {v0, p1, p5, p3, p4}, Lcom/apple/android/music/utils/f1;->k(Landroid/view/View;IIII)V

    .line 62
    .line 63
    .line 64
    :cond_2
    if-eqz v1, :cond_3

    .line 65
    .line 66
    add-int/2addr p1, p3

    .line 67
    add-int/2addr p1, p0

    .line 68
    add-int/2addr p2, p4

    .line 69
    add-int/2addr p2, p0

    .line 70
    invoke-static {v1, p1, p2, p3, p4}, Lcom/apple/android/music/utils/f1;->k(Landroid/view/View;IIII)V

    .line 71
    .line 72
    .line 73
    :cond_3
    return-void
.end method

.method public final onMeasure(II)V
    .locals 5

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->a:I

    .line 6
    .line 7
    sub-int/2addr v0, v1

    .line 8
    int-to-float v0, v0

    .line 9
    const/high16 v2, 0x40000000    # 2.0f

    .line 10
    .line 11
    div-float/2addr v0, v2

    .line 12
    float-to-int v0, v0

    .line 13
    const/high16 v2, 0x40000000    # 2.0f

    .line 14
    .line 15
    invoke-static {v0, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0, v0, p2}, Landroid/view/ViewGroup;->measureChildren(II)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-lez v0, :cond_1

    .line 27
    .line 28
    const/4 p2, 0x0

    .line 29
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iget v3, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->f:I

    .line 38
    .line 39
    const/4 v4, 0x2

    .line 40
    if-eqz v3, :cond_0

    .line 41
    .line 42
    const/4 p2, 0x1

    .line 43
    if-eq v3, p2, :cond_0

    .line 44
    .line 45
    if-eq v3, v4, :cond_0

    .line 46
    .line 47
    move p2, v4

    .line 48
    :cond_0
    mul-int/2addr p2, v0

    .line 49
    mul-int/2addr v1, v4

    .line 50
    add-int/2addr v1, p2

    .line 51
    invoke-static {v1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    :cond_1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public setBindingComponent(Lq8/w0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->d:Lq8/w0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingGridViewExpanded;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setController(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->c:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    sget-object v3, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 15
    .line 16
    invoke-static {v2}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/16 v3, 0x5f

    .line 21
    .line 22
    invoke-virtual {v2, v3, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 26
    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public setGroupItem(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    instance-of v0, p1, Lcom/apple/android/music/model/PageModule;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Lcom/apple/android/music/model/PageModule;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->e:Ljava/util/List;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingGridViewExpanded;->a()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public setGroupItemList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingGridViewExpanded;->e:Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingGridViewExpanded;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
