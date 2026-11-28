.class public final Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$a;
.super Landroidx/recyclerview/widget/RecyclerView$m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->b(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;ZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/lifecycle/MediatorLiveData;

.field public final synthetic b:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/MediatorLiveData;Landroidx/lifecycle/H;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$a;->a:Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$a;->b:Landroidx/lifecycle/H;

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$m;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 5

    .line 1
    const-string v0, "outRect"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "view"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "parent"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "state"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    instance-of v0, p4, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    check-cast p4, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move-object p4, v1

    .line 34
    :goto_0
    const/4 v0, 0x1

    .line 35
    if-eqz p4, :cond_1

    .line 36
    .line 37
    iget v2, p4, Landroidx/recyclerview/widget/GridLayoutManager;->i0:I

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v2, v0

    .line 41
    :goto_1
    if-eqz p4, :cond_2

    .line 42
    .line 43
    iget-object v1, p4, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 44
    .line 45
    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    sub-int/2addr v3, v0

    .line 50
    iget v4, p4, Landroidx/recyclerview/widget/GridLayoutManager;->i0:I

    .line 51
    .line 52
    invoke-virtual {v1, v3, v4}, Landroidx/recyclerview/widget/GridLayoutManager$c;->d(II)I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    :cond_2
    invoke-static {p2}, Landroidx/recyclerview/widget/RecyclerView;->M(Landroid/view/View;)I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    if-eqz p3, :cond_6

    .line 69
    .line 70
    if-ne v2, v0, :cond_3

    .line 71
    .line 72
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 73
    .line 74
    .line 75
    move-result p3

    .line 76
    sub-int/2addr p3, v0

    .line 77
    if-eq p2, p3, :cond_4

    .line 78
    .line 79
    :cond_3
    if-eqz v1, :cond_6

    .line 80
    .line 81
    iget-object p3, p4, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 82
    .line 83
    invoke-virtual {p3, p2, v2}, Landroidx/recyclerview/widget/GridLayoutManager$c;->d(II)I

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 88
    .line 89
    .line 90
    move-result p3

    .line 91
    if-ne p2, p3, :cond_6

    .line 92
    .line 93
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$a;->a:Landroidx/lifecycle/MediatorLiveData;

    .line 94
    .line 95
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    check-cast p0, Ljava/lang/Integer;

    .line 100
    .line 101
    if-eqz p0, :cond_5

    .line 102
    .line 103
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    goto :goto_2

    .line 108
    :cond_5
    const/4 p0, 0x0

    .line 109
    :goto_2
    iput p0, p1, Landroid/graphics/Rect;->bottom:I

    .line 110
    .line 111
    :cond_6
    return-void
.end method

.method public final g(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 3

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "state"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p3, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$a;->b:Landroidx/lifecycle/H;

    .line 12
    .line 13
    if-eqz p3, :cond_1

    .line 14
    .line 15
    invoke-virtual {p3}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    check-cast p3, Ljava/lang/Integer;

    .line 20
    .line 21
    if-eqz p3, :cond_1

    .line 22
    .line 23
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    add-int/lit8 v0, v0, -0x1

    .line 38
    .line 39
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    add-int/lit8 v1, v1, -0x1

    .line 44
    .line 45
    invoke-virtual {p2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    invoke-static {v1}, Landroidx/recyclerview/widget/RecyclerView;->M(Landroid/view/View;)I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-ne v2, v0, :cond_1

    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    iget-object p0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$a;->a:Landroidx/lifecycle/MediatorLiveData;

    .line 66
    .line 67
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, Ljava/lang/Integer;

    .line 72
    .line 73
    const/4 v1, 0x0

    .line 74
    if-eqz p0, :cond_0

    .line 75
    .line 76
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    goto :goto_0

    .line 81
    :cond_0
    move p0, v1

    .line 82
    :goto_0
    add-int/2addr p0, v0

    .line 83
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    invoke-virtual {p1, v1, v0, p2, p0}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    .line 88
    .line 89
    .line 90
    :try_start_0
    invoke-virtual {p1, p3}, Landroid/graphics/Canvas;->drawColor(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :catchall_0
    move-exception p0

    .line 98
    invoke-virtual {p1, v2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 99
    .line 100
    .line 101
    throw p0

    .line 102
    :cond_1
    return-void
.end method
