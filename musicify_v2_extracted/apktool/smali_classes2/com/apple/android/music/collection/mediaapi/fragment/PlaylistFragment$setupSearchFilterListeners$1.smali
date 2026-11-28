.class public final Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1;
.super Landroidx/recyclerview/widget/LinearLayoutManager;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"
    }
    d2 = {
        "com/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1",
        "Landroidx/recyclerview/widget/LinearLayoutManager;",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final synthetic h0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1;->h0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final I0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 3

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->I0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p3, :cond_7

    .line 6
    .line 7
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView$z;->b()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    if-lez p3, :cond_7

    .line 12
    .line 13
    sub-int/2addr p1, p2

    .line 14
    if-gtz p1, :cond_7

    .line 15
    .line 16
    if-gez p1, :cond_7

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1;->h0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 19
    .line 20
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    const-string v1, "mBinding"

    .line 24
    .line 25
    if-eqz p3, :cond_6

    .line 26
    .line 27
    iget-object p3, p3, Lq8/tb;->i0:Lq8/R1;

    .line 28
    .line 29
    iget-object p3, p3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 30
    .line 31
    const-string v2, "getRoot(...)"

    .line 32
    .line 33
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 37
    .line 38
    if-eqz v2, :cond_5

    .line 39
    .line 40
    iget-object v1, v2, Lq8/tb;->i0:Lq8/R1;

    .line 41
    .line 42
    iget-object v1, v1, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 43
    .line 44
    const-string v2, "collectionSearchViewContent"

    .line 45
    .line 46
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-boolean v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->H:Z

    .line 50
    .line 51
    if-nez v2, :cond_0

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->F1()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_3

    .line 58
    .line 59
    :cond_0
    invoke-virtual {p3}, Landroid/view/View;->getVisibility()I

    .line 60
    .line 61
    .line 62
    move-result p3

    .line 63
    if-eqz p3, :cond_3

    .line 64
    .line 65
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->L:Landroid/animation/ObjectAnimator;

    .line 66
    .line 67
    const/4 v2, 0x1

    .line 68
    if-eqz p3, :cond_1

    .line 69
    .line 70
    invoke-virtual {p3}, Landroid/animation/Animator;->isStarted()Z

    .line 71
    .line 72
    .line 73
    move-result p3

    .line 74
    if-ne p3, v2, :cond_1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_1
    const p3, 0x7f0a0884

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, p3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    instance-of v1, p3, Ljava/lang/Integer;

    .line 85
    .line 86
    if-eqz v1, :cond_2

    .line 87
    .line 88
    check-cast p3, Ljava/lang/Integer;

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_2
    move-object p3, v0

    .line 92
    :goto_0
    if-eqz p3, :cond_3

    .line 93
    .line 94
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 95
    .line 96
    .line 97
    move-result p3

    .line 98
    invoke-virtual {p0, p3, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->u1(IZ)Landroid/animation/ObjectAnimator;

    .line 99
    .line 100
    .line 101
    :cond_3
    :goto_1
    iget-boolean p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->H:Z

    .line 102
    .line 103
    if-eqz p3, :cond_7

    .line 104
    .line 105
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 106
    .line 107
    if-eqz p3, :cond_4

    .line 108
    .line 109
    invoke-virtual {p3, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->onDragOverScroll(I)V

    .line 110
    .line 111
    .line 112
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->Q:LNj/J0;

    .line 113
    .line 114
    if-nez p1, :cond_7

    .line 115
    .line 116
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    const-string p3, "getViewLifecycleOwner(...)"

    .line 121
    .line 122
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1$a;

    .line 130
    .line 131
    invoke-direct {p3, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1$a;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lkotlin/coroutines/Continuation;)V

    .line 132
    .line 133
    .line 134
    const/4 v1, 0x3

    .line 135
    invoke-static {p1, v0, v0, p3, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    new-instance p3, LCk/v;

    .line 140
    .line 141
    const/4 v0, 0x2

    .line 142
    invoke-direct {p3, p0, v0}, LCk/v;-><init>(Ljava/lang/Object;I)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1, p3}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 146
    .line 147
    .line 148
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->Q:LNj/J0;

    .line 149
    .line 150
    return p2

    .line 151
    :cond_4
    const-string p0, "playlistPageController"

    .line 152
    .line 153
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    throw v0

    .line 157
    :cond_5
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw v0

    .line 161
    :cond_6
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw v0

    .line 165
    :cond_7
    return p2
.end method
