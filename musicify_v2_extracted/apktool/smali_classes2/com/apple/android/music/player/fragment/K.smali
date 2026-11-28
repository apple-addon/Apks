.class public final Lcom/apple/android/music/player/fragment/K;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n2()V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 9
    .line 10
    new-instance v2, Lcom/apple/android/music/player/fragment/K$a;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/apple/android/music/player/fragment/K$a;-><init>(Lcom/apple/android/music/player/fragment/K;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    iput-boolean p0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->T0:Z

    .line 20
    .line 21
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->I0:Ljava/util/Collection;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-interface {v1, v3}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    :cond_0
    new-instance v1, Ljava/util/LinkedList;

    .line 37
    .line 38
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->I0:Ljava/util/Collection;

    .line 42
    .line 43
    new-instance v1, Landroid/util/SparseArray;

    .line 44
    .line 45
    invoke-direct {v1, v2}, Landroid/util/SparseArray;-><init>(I)V

    .line 46
    .line 47
    .line 48
    iput-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->J0:Landroid/util/SparseArray;

    .line 49
    .line 50
    new-instance v1, Landroid/util/SparseArray;

    .line 51
    .line 52
    invoke-direct {v1, v2}, Landroid/util/SparseArray;-><init>(I)V

    .line 53
    .line 54
    .line 55
    iput-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->K0:Landroid/util/SparseArray;

    .line 56
    .line 57
    :cond_1
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/apple/android/music/player/i1;->x()Ljava/util/TreeSet;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v1}, Ljava/util/TreeSet;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-nez v3, :cond_4

    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Ljava/lang/Integer;

    .line 74
    .line 75
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-lt p1, v3, :cond_3

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    check-cast v3, Ljava/lang/Integer;

    .line 86
    .line 87
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    if-le p1, v3, :cond_2

    .line 92
    .line 93
    invoke-virtual {v1}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Ljava/lang/Integer;

    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    sub-int/2addr p1, v1

    .line 104
    if-le p1, p0, :cond_2

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_2
    return-void

    .line 108
    :cond_3
    :goto_0
    iput-boolean v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->M0:Z

    .line 109
    .line 110
    return-void

    .line 111
    :cond_4
    iput-boolean v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->M0:Z

    .line 112
    .line 113
    return-void
.end method

.method public final b(II)V
    .locals 7

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->G0:I

    .line 4
    .line 5
    iput p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->G0:I

    .line 6
    .line 7
    iput p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->H0:I

    .line 8
    .line 9
    iget-boolean v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->T0:Z

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 12
    .line 13
    iget-object v2, v2, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 14
    .line 15
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->getScrollState()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x1

    .line 20
    const/4 v4, 0x0

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    move v2, v3

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v2, v4

    .line 26
    :goto_0
    if-eqz v2, :cond_1

    .line 27
    .line 28
    iget-object v5, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 29
    .line 30
    iget-object v5, v5, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 31
    .line 32
    invoke-virtual {v5, v4}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-static {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->e2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;I)Z

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    iget-boolean v6, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->T0:Z

    .line 40
    .line 41
    if-nez v6, :cond_2

    .line 42
    .line 43
    if-eqz v2, :cond_8

    .line 44
    .line 45
    iget-boolean v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->U0:Z

    .line 46
    .line 47
    if-nez v2, :cond_8

    .line 48
    .line 49
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 50
    .line 51
    invoke-virtual {v2}, Lcom/apple/android/music/player/i1;->D()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    if-eqz v5, :cond_8

    .line 58
    .line 59
    :cond_2
    const/4 v2, -0x1

    .line 60
    if-ne p1, v2, :cond_3

    .line 61
    .line 62
    if-eq p2, v2, :cond_4

    .line 63
    .line 64
    :cond_3
    iput-boolean v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->T0:Z

    .line 65
    .line 66
    :cond_4
    iget-object v6, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 67
    .line 68
    invoke-virtual {v6, v3}, Lcom/apple/android/music/player/i1;->Q(Z)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v4}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->A2(Z)V

    .line 72
    .line 73
    .line 74
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 75
    .line 76
    iput p2, v4, Lmc/y;->u:I

    .line 77
    .line 78
    if-eq p1, v2, :cond_7

    .line 79
    .line 80
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->E0:Landroidx/databinding/j;

    .line 81
    .line 82
    iget-object p2, p2, Landroidx/databinding/j;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 83
    .line 84
    iget p2, p2, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;->a:I

    .line 85
    .line 86
    iget-boolean v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->M0:Z

    .line 87
    .line 88
    if-nez v2, :cond_5

    .line 89
    .line 90
    iput-boolean v3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->M0:Z

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_5
    if-eq p1, v0, :cond_6

    .line 94
    .line 95
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->L0:Landroid/util/SparseIntArray;

    .line 96
    .line 97
    invoke-virtual {v0}, Landroid/util/SparseIntArray;->size()I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_6

    .line 102
    .line 103
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->L0:Landroid/util/SparseIntArray;

    .line 104
    .line 105
    add-int/lit8 v2, p1, -0x1

    .line 106
    .line 107
    invoke-virtual {v0, v2}, Landroid/util/SparseIntArray;->get(I)I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    add-int/2addr p2, v0

    .line 112
    :cond_6
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

    .line 113
    .line 114
    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->u1(II)V

    .line 115
    .line 116
    .line 117
    :cond_7
    iget-boolean p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->T0:Z

    .line 118
    .line 119
    if-nez p2, :cond_8

    .line 120
    .line 121
    if-eqz v1, :cond_8

    .line 122
    .line 123
    if-nez v5, :cond_8

    .line 124
    .line 125
    iput-boolean v3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->T0:Z

    .line 126
    .line 127
    :cond_8
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 128
    .line 129
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->setCurrentHighlightedLine(I)V

    .line 130
    .line 131
    .line 132
    return-void
.end method
