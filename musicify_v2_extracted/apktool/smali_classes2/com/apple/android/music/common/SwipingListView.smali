.class public Lcom/apple/android/music/common/SwipingListView;
.super Landroid/view/ViewGroup;
.source "MusicApp"


# static fields
.field public static final j:Landroidx/lifecycle/CoroutineLiveData;


# instance fields
.field public a:I

.field public b:I

.field public final c:Landroid/view/LayoutInflater;

.field public d:Lcom/apple/android/music/common/R0;

.field public e:Lq8/w0;

.field public f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field public g:Lcom/apple/android/music/player/a;

.field public final h:Lcom/apple/android/music/common/H0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/player/e;->g:LQj/l0;

    .line 2
    .line 3
    const-string v1, "<this>"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {v0, v2, v1}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/apple/android/music/common/SwipingListView;->j:Landroidx/lifecycle/CoroutineLiveData;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/SwipingListView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/SwipingListView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    sget-object p2, Lcom/apple/android/music/player/a;->g:Lcom/apple/android/music/player/a;

    iput-object p2, p0, Lcom/apple/android/music/common/SwipingListView;->g:Lcom/apple/android/music/player/a;

    .line 5
    new-instance p2, Lcom/apple/android/music/common/H0;

    invoke-direct {p2, p0}, Lcom/apple/android/music/common/H0;-><init>(Lcom/apple/android/music/common/SwipingListView;)V

    iput-object p2, p0, Lcom/apple/android/music/common/SwipingListView;->h:Lcom/apple/android/music/common/H0;

    .line 6
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/common/SwipingListView;->c:Landroid/view/LayoutInflater;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/common/SwipingListView;->f:Ljava/util/List;

    .line 3
    .line 4
    if-eqz v1, :cond_5

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_5

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/common/SwipingListView;->e:Lq8/w0;

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    goto/16 :goto_3

    .line 17
    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    move v2, v1

    .line 20
    :goto_0
    iget v3, p0, Lcom/apple/android/music/common/SwipingListView;->a:I

    .line 21
    .line 22
    if-ge v2, v3, :cond_4

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-gt v3, v2, :cond_2

    .line 29
    .line 30
    iget-object v3, p0, Lcom/apple/android/music/common/SwipingListView;->e:Lq8/w0;

    .line 31
    .line 32
    iget-object v4, p0, Lcom/apple/android/music/common/SwipingListView;->c:Landroid/view/LayoutInflater;

    .line 33
    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    iget v5, p0, Lcom/apple/android/music/common/SwipingListView;->b:I

    .line 37
    .line 38
    invoke-static {v4, v5, p0, v0, v3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    iget v3, p0, Lcom/apple/android/music/common/SwipingListView;->b:I

    .line 44
    .line 45
    sget-object v5, Landroidx/databinding/g;->b:Lq8/W2;

    .line 46
    .line 47
    invoke-static {v4, v3, p0, v0, v5}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    sget-object v4, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 57
    .line 58
    invoke-static {v3}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    :goto_1
    iget-object v4, p0, Lcom/apple/android/music/common/SwipingListView;->f:Ljava/util/List;

    .line 63
    .line 64
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    const/16 v5, 0x5c

    .line 69
    .line 70
    invoke-virtual {v3, v5, v4}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    const/16 v4, 0x5f

    .line 74
    .line 75
    iget-object v5, p0, Lcom/apple/android/music/common/SwipingListView;->d:Lcom/apple/android/music/common/R0;

    .line 76
    .line 77
    invoke-virtual {v3, v4, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 81
    .line 82
    const/16 v5, 0x108

    .line 83
    .line 84
    invoke-virtual {v3, v5, v4}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    const/16 v5, 0x150

    .line 92
    .line 93
    invoke-virtual {v3, v5, v4}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    iget-object v4, p0, Lcom/apple/android/music/common/SwipingListView;->f:Ljava/util/List;

    .line 97
    .line 98
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    check-cast v4, Lcom/apple/android/music/model/CollectionItemView;

    .line 103
    .line 104
    if-eqz v4, :cond_3

    .line 105
    .line 106
    iget-object v5, p0, Lcom/apple/android/music/common/SwipingListView;->g:Lcom/apple/android/music/player/a;

    .line 107
    .line 108
    invoke-virtual {v5, v4}, Lcom/apple/android/music/player/a;->d(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    if-eqz v4, :cond_3

    .line 113
    .line 114
    move v4, v0

    .line 115
    goto :goto_2

    .line 116
    :cond_3
    move v4, v1

    .line 117
    :goto_2
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    const/16 v5, 0xf0

    .line 122
    .line 123
    invoke-virtual {v3, v5, v4}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    invoke-virtual {v3}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 127
    .line 128
    .line 129
    add-int/2addr v2, v0

    .line 130
    goto :goto_0

    .line 131
    :cond_4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-ge v3, v0, :cond_5

    .line 136
    .line 137
    iget v0, p0, Lcom/apple/android/music/common/SwipingListView;->a:I

    .line 138
    .line 139
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    iget v2, p0, Lcom/apple/android/music/common/SwipingListView;->a:I

    .line 144
    .line 145
    sub-int/2addr v1, v2

    .line 146
    invoke-virtual {p0, v0, v1}, Landroid/view/ViewGroup;->removeViews(II)V

    .line 147
    .line 148
    .line 149
    :cond_5
    :goto_3
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, LJc/a;->b(Landroid/view/View;)Landroidx/lifecycle/C;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    sget-object v1, Lcom/apple/android/music/common/SwipingListView;->j:Landroidx/lifecycle/CoroutineLiveData;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingListView;->h:Lcom/apple/android/music/common/H0;

    .line 13
    .line 14
    invoke-virtual {v1, v0, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/common/SwipingListView;->j:Landroidx/lifecycle/CoroutineLiveData;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingListView;->h:Lcom/apple/android/music/common/H0;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 p2, 0x0

    .line 13
    move p3, p2

    .line 14
    move p4, p3

    .line 15
    move p5, p4

    .line 16
    :goto_0
    if-ge p3, p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, p3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-static {v0, p4}, Ljava/lang/Math;->max(II)I

    .line 27
    .line 28
    .line 29
    move-result p4

    .line 30
    invoke-virtual {p0, p3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-static {v0, p5}, Ljava/lang/Math;->max(II)I

    .line 39
    .line 40
    .line 41
    move-result p5

    .line 42
    add-int/lit8 p3, p3, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move p1, p2

    .line 46
    :goto_1
    iget p3, p0, Lcom/apple/android/music/common/SwipingListView;->a:I

    .line 47
    .line 48
    if-ge p1, p3, :cond_3

    .line 49
    .line 50
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    if-eqz p3, :cond_2

    .line 55
    .line 56
    mul-int v0, p4, p1

    .line 57
    .line 58
    invoke-static {p3, p2, v0, p5, p4}, Lcom/apple/android/music/utils/f1;->k(Landroid/view/View;IIII)V

    .line 59
    .line 60
    .line 61
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    :goto_2
    return-void
.end method

.method public final onMeasure(II)V
    .locals 4

    .line 1
    invoke-virtual {p0, p1, p2}, Landroid/view/ViewGroup;->measureChildren(II)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-lez v0, :cond_2

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    const/4 v0, 0x0

    .line 15
    move v1, v0

    .line 16
    move v2, v1

    .line 17
    :goto_0
    if-ge v1, p2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredHeight()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-static {p2}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-eqz p2, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    const v0, 0x7f0705ff

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    float-to-int v0, p2

    .line 60
    :cond_1
    iget p2, p0, Lcom/apple/android/music/common/SwipingListView;->a:I

    .line 61
    .line 62
    mul-int/2addr p2, v2

    .line 63
    add-int/2addr p2, v0

    .line 64
    const/high16 v0, 0x40000000    # 2.0f

    .line 65
    .line 66
    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    :cond_2
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public setBindingComponent(Lq8/w0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingListView;->e:Lq8/w0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingListView;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setChartGroupItem(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_3

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/16 v1, 0x2a

    .line 22
    .line 23
    const/16 v2, 0x24

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    if-eq v0, v3, :cond_2

    .line 27
    .line 28
    const/16 v4, 0x9

    .line 29
    .line 30
    if-eq v0, v4, :cond_1

    .line 31
    .line 32
    if-eq v0, v2, :cond_2

    .line 33
    .line 34
    if-eq v0, v1, :cond_2

    .line 35
    .line 36
    const v4, 0x7f0d03e8

    .line 37
    .line 38
    .line 39
    iput v4, p0, Lcom/apple/android/music/common/SwipingListView;->b:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const v4, 0x7f0d03e1

    .line 43
    .line 44
    .line 45
    iput v4, p0, Lcom/apple/android/music/common/SwipingListView;->b:I

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const v4, 0x7f0d0767

    .line 49
    .line 50
    .line 51
    iput v4, p0, Lcom/apple/android/music/common/SwipingListView;->b:I

    .line 52
    .line 53
    :goto_0
    if-eq v0, v3, :cond_4

    .line 54
    .line 55
    if-eq v0, v1, :cond_4

    .line 56
    .line 57
    if-ne v0, v2, :cond_3

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    const/4 v0, 0x3

    .line 61
    goto :goto_2

    .line 62
    :cond_4
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingListView;->e:Lq8/w0;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    const/4 v0, 0x4

    .line 68
    :goto_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    iput v0, p0, Lcom/apple/android/music/common/SwipingListView;->a:I

    .line 77
    .line 78
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingListView;->f:Ljava/util/List;

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingListView;->a()V

    .line 81
    .line 82
    .line 83
    :cond_5
    :goto_3
    return-void
.end method

.method public setController(Lcom/apple/android/music/common/R0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingListView;->d:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingListView;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
