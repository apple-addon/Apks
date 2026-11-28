.class public final Lcom/apple/android/music/player/fragment/y;
.super Landroidx/recyclerview/widget/RecyclerView$h;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

.field public final synthetic b:Lcom/apple/android/music/player/fragment/C;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;Lcom/apple/android/music/player/fragment/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/y;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/y;->b:Lcom/apple/android/music/player/fragment/C;

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$h;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->J0:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/y;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/e;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v1, v2

    .line 16
    :goto_0
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    iget-object v5, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->E0:Ljava/lang/String;

    .line 21
    .line 22
    if-eqz v5, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-nez v5, :cond_1

    .line 29
    .line 30
    move v5, v4

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v5, v3

    .line 33
    :goto_1
    if-eqz v1, :cond_2

    .line 34
    .line 35
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->E0:Ljava/lang/String;

    .line 36
    .line 37
    if-nez v6, :cond_4

    .line 38
    .line 39
    :cond_2
    iget-object v5, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->E0:Ljava/lang/String;

    .line 40
    .line 41
    if-eq v1, v5, :cond_3

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_3
    move v4, v3

    .line 45
    :goto_2
    move v5, v4

    .line 46
    :cond_4
    iget-object v4, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->E0:Ljava/lang/String;

    .line 47
    .line 48
    if-nez v4, :cond_5

    .line 49
    .line 50
    iput-object v1, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->E0:Ljava/lang/String;

    .line 51
    .line 52
    :cond_5
    if-eqz v5, :cond_6

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->S1()Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_6

    .line 63
    .line 64
    new-array v1, v3, [I

    .line 65
    .line 66
    invoke-virtual {v0, v3, v1}, Lcom/apple/android/music/player/fragment/e;->N1(I[I)V

    .line 67
    .line 68
    .line 69
    :cond_6
    iget-boolean v1, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->l0:Z

    .line 70
    .line 71
    if-nez v1, :cond_7

    .line 72
    .line 73
    sget-object v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->K0:Landroid/os/Parcelable;

    .line 74
    .line 75
    if-eqz v1, :cond_7

    .line 76
    .line 77
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->o0:Ljava/lang/Boolean;

    .line 78
    .line 79
    if-eqz v1, :cond_8

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_8

    .line 86
    .line 87
    iput-object v2, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->o0:Ljava/lang/Boolean;

    .line 88
    .line 89
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$k;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    if-eqz v1, :cond_8

    .line 98
    .line 99
    new-instance v2, Lcom/apple/android/music/player/fragment/v;

    .line 100
    .line 101
    invoke-direct {v2, v0}, Lcom/apple/android/music/player/fragment/v;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 105
    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_7
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$k;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    if-eqz v1, :cond_8

    .line 117
    .line 118
    new-instance v2, Lcom/apple/android/music/player/fragment/w;

    .line 119
    .line 120
    invoke-direct {v2, v0}, Lcom/apple/android/music/player/fragment/w;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 124
    .line 125
    .line 126
    :cond_8
    :goto_3
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$k;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    new-instance v2, Lcom/apple/android/music/player/fragment/x;

    .line 138
    .line 139
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/y;->b:Lcom/apple/android/music/player/fragment/C;

    .line 140
    .line 141
    invoke-direct {v2, v0, p0}, Lcom/apple/android/music/player/fragment/x;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;Lcom/apple/android/music/player/fragment/C;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 145
    .line 146
    .line 147
    return-void
.end method

.method public final b(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(IILjava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final d(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(II)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/y;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/e;->b0:Landroid/animation/AnimatorSet;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    new-array p1, p1, [I

    .line 10
    .line 11
    const/4 p2, 0x4

    .line 12
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/player/fragment/e;->N1(I[I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final f(II)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    if-ne p2, p1, :cond_0

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/y;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 5
    .line 6
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->x0:Z

    .line 7
    .line 8
    :cond_0
    return-void
.end method
