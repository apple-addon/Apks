.class public final synthetic Lcom/apple/android/music/common/H0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/SwipingListView;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/SwipingListView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/H0;->a:Lcom/apple/android/music/common/SwipingListView;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p1, Lcom/apple/android/music/player/a;

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/H0;->a:Lcom/apple/android/music/common/SwipingListView;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/common/SwipingListView;->g:Lcom/apple/android/music/player/a;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingListView;->g:Lcom/apple/android/music/player/a;

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Lcom/apple/android/music/player/a;->e(Lcom/apple/android/music/player/a;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_3

    .line 15
    .line 16
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingListView;->f:Ljava/util/List;

    .line 17
    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    iget p1, p0, Lcom/apple/android/music/common/SwipingListView;->a:I

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    const/4 v1, 0x0

    .line 32
    move v2, v1

    .line 33
    :goto_0
    if-ge v2, p1, :cond_3

    .line 34
    .line 35
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    sget-object v4, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 40
    .line 41
    invoke-static {v3}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    iget-object v4, p0, Lcom/apple/android/music/common/SwipingListView;->f:Ljava/util/List;

    .line 48
    .line 49
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    check-cast v4, Lcom/apple/android/music/model/CollectionItemView;

    .line 54
    .line 55
    if-eqz v4, :cond_1

    .line 56
    .line 57
    iget-object v5, p0, Lcom/apple/android/music/common/SwipingListView;->g:Lcom/apple/android/music/player/a;

    .line 58
    .line 59
    invoke-virtual {v5, v4}, Lcom/apple/android/music/player/a;->d(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_1

    .line 64
    .line 65
    move v4, v0

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    move v4, v1

    .line 68
    :goto_1
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    const/16 v5, 0xf0

    .line 73
    .line 74
    invoke-virtual {v3, v5, v4}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 78
    .line 79
    .line 80
    :cond_2
    add-int/2addr v2, v0

    .line 81
    goto :goto_0

    .line 82
    :cond_3
    :goto_2
    return-void
.end method
