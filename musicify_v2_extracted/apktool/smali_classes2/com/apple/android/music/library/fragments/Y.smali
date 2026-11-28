.class public Lcom/apple/android/music/library/fragments/Y;
.super Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;
.source "MusicApp"


# static fields
.field public static final synthetic Z:I


# instance fields
.field public H:Landroidx/recyclerview/widget/RecyclerView;

.field public L:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

.field public M:Lcom/apple/android/music/library/model/LibraryQueryHelper;

.field public Q:Z

.field public T:Lf9/c;

.field public U:Lcom/apple/android/music/library/fragments/b0;

.field public final V:I

.field public W:LHh/f;

.field public X:LAh/a;

.field public Y:Lcom/apple/android/music/library/fragments/Z;

.field public x:Ljava/lang/String;

.field public y:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/library/fragments/Y;->Q:Z

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lcom/apple/android/music/library/fragments/Y;->V:I

    .line 9
    .line 10
    new-instance v0, LAh/a;

    .line 11
    .line 12
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->X:LAh/a;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->Y:Lcom/apple/android/music/library/fragments/Z;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    const p0, 0x7f0f000b

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final loadData()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/library/fragments/Y;->Q:Z

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, Lcom/apple/android/music/library/fragments/Y;->Q:Z

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->M:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryShows()Lzh/m;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->M:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryMovies()Lzh/m;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    new-instance v2, Lcom/apple/android/music/library/fragments/Y$a;

    .line 56
    .line 57
    invoke-direct {v2, p0}, Lcom/apple/android/music/library/fragments/Y$a;-><init>(Lcom/apple/android/music/library/fragments/Y;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v0, v1, v2}, Lzh/m;->m(Lzh/m;Lzh/m;LDh/c;)Lzh/m;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    new-instance v1, LG4/f;

    .line 65
    .line 66
    const/4 v2, 0x5

    .line 67
    invoke-direct {v1, v2}, LG4/f;-><init>(I)V

    .line 68
    .line 69
    .line 70
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 71
    .line 72
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->W:LHh/f;

    .line 84
    .line 85
    :cond_1
    return-void

    .line 86
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage()V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public final onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/Y;->loadData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/Y;->w1()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-static {p1, v0, v1}, Lcom/apple/android/music/utils/f1;->l(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    instance-of p1, p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 24
    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 34
    .line 35
    new-instance v0, Lcom/apple/android/music/library/fragments/a0;

    .line 36
    .line 37
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/a0;-><init>(Lcom/apple/android/music/library/fragments/Y;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p1, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const-string v0, "intent_key_library_detail_title"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->x:Ljava/lang/String;

    .line 17
    .line 18
    const-string v0, "num"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iput p1, p0, Lcom/apple/android/music/library/fragments/Y;->y:I

    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, LYb/f;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    const p3, 0x7f0d03f5

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroid/view/ViewGroup;

    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 15
    .line 16
    const p2, 0x7f0a06ca

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 24
    .line 25
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 28
    .line 29
    const p2, 0x7f0a06da

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 37
    .line 38
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/Y;->L:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 39
    .line 40
    new-instance p2, Lcom/apple/android/music/library/fragments/X;

    .line 41
    .line 42
    invoke-direct {p2, p0}, Lcom/apple/android/music/library/fragments/X;-><init>(Lcom/apple/android/music/library/fragments/Y;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p2}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$f;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 49
    .line 50
    const p2, 0x7f0a036e

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iput-object p1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 58
    .line 59
    new-instance p1, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    invoke-direct {p1, p2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/Y;->M:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 69
    .line 70
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {p1}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_0

    .line 79
    .line 80
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 81
    .line 82
    const p2, 0x7f0a00d1

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    check-cast p1, Lcom/google/android/material/appbar/AppBarLayout;

    .line 90
    .line 91
    const/16 p2, 0x8

    .line 92
    .line 93
    invoke-virtual {p1, p2}, Lcom/google/android/material/appbar/AppBarLayout;->setVisibility(I)V

    .line 94
    .line 95
    .line 96
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    const-string p2, "intent_key_library_downloaded_music"

    .line 101
    .line 102
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 103
    .line 104
    .line 105
    move-result p3

    .line 106
    invoke-virtual {p1, p2, p3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    if-eq p1, p2, :cond_1

    .line 115
    .line 116
    new-instance p1, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    invoke-direct {p1, p2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 123
    .line 124
    .line 125
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/Y;->M:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 126
    .line 127
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/Y;->loadData()V

    .line 128
    .line 129
    .line 130
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 131
    .line 132
    return-object p0
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->M:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->W:LHh/f;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-static {v1}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->X:LAh/a;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v1}, LAh/a;->d()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->X:LAh/a;

    .line 19
    .line 20
    :cond_1
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onDestroy()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onDestroyView()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->T:Lf9/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lf9/c;->release()V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->T:Lf9/c;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->L:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$f;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    .line 20
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->L:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 21
    .line 22
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->U:Lcom/apple/android/music/library/fragments/b0;

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/Y;->Y:Lcom/apple/android/music/library/fragments/Z;

    .line 25
    .line 26
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onDestroyView()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a06cc

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->setIsShowLibrarySectionEditMode(Z)V

    .line 12
    .line 13
    .line 14
    return p1

    .line 15
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public final onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 3

    .line 1
    const v0, 0x7f0a06cc

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {}, LA/b;->g()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const/4 p0, 0x1

    .line 34
    invoke-interface {v0, p0}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-interface {v0, v2}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 41
    .line 42
    .line 43
    :cond_1
    :goto_0
    const p0, 0x7f0a083b

    .line 44
    .line 45
    .line 46
    invoke-interface {p1, p0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    if-eqz p0, :cond_2

    .line 51
    .line 52
    invoke-interface {p0, v2}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 53
    .line 54
    .line 55
    :cond_2
    return-void
.end method

.method public final onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/Y;->loadData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/Y;->loadData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v2, "intent_key_library_downloaded_music"

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eq v0, v2, :cond_1

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    invoke-direct {v0, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->M:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->L:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 43
    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    xor-int/2addr v2, v1

    .line 51
    invoke-virtual {v0, v2}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    .line 52
    .line 53
    .line 54
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/Y;->loadData()V

    .line 55
    .line 56
    .line 57
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 64
    .line 65
    .line 66
    :cond_2
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "intent_key_library_downloaded_music"

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/Y;->loadData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onStart()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/library/fragments/c0;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/c0;-><init>(Lcom/apple/android/music/library/fragments/Y;)V

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, v1}, LF9/o;->l(Lzh/k;Lzh/k;)LKh/o;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, LG4/f;

    .line 15
    .line 16
    const/4 v2, 0x5

    .line 17
    invoke-direct {v1, v2}, LG4/f;-><init>(I)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 21
    .line 22
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v0, v1, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/Y;->X:LAh/a;

    .line 34
    .line 35
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final onStop()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/Y;->X:LAh/a;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, LAh/a;->d()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/Y;->L:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    xor-int/lit8 p0, p0, 0x1

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final reload()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/Y;->loadData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final t1()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->M:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/Y;->L:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    xor-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/Y;->loadData()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final w1()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    :goto_0
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->e(Landroid/content/Context;)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0

    .line 33
    :cond_1
    const/4 p0, 0x2

    .line 34
    return p0
.end method
