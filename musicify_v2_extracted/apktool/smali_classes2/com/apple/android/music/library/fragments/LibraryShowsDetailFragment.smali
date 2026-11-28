.class public Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;
.super Lcom/apple/android/music/library/fragments/g0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/library/fragments/g0<",
        "Lcom/apple/android/music/library/LibraryShowsDetailViewModel;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic Z:I


# instance fields
.field public L:Landroidx/recyclerview/widget/RecyclerView;

.field public M:I

.field public Q:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

.field public T:Landroid/widget/ProgressBar;

.field public U:Lcom/apple/android/music/library/FastScroller;

.field public V:LZ6/d;

.field public W:Lh9/c;

.field public X:Lcom/apple/android/music/library/fragments/e0;

.field public Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/fragments/g0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->M:I

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final B1(ILcom/apple/android/music/common/x;Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$b;)LZ6/d;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->V:LZ6/d;

    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    new-instance v1, LZ6/d;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-direct {v1, v2, v0, p2, v0}, LZ6/d;-><init>(Landroid/content/Context;LZ6/f;Lcom/apple/android/music/common/x;Lcom/apple/android/music/common/views/l0;)V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->V:LZ6/d;

    .line 20
    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    iput-object p3, v1, LZ6/d;->l:Lq8/w0;

    .line 24
    .line 25
    :cond_0
    new-instance p2, Lh9/c;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    invoke-direct {p2, p3, v0, v0, v0}, Lh9/c;-><init>(Landroid/content/Context;Lf9/b;LJ9/a;Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 32
    .line 33
    .line 34
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->W:Lh9/c;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    if-eqz p2, :cond_1

    .line 41
    .line 42
    const-string p3, "intent_key_add_item_to_playlist"

    .line 43
    .line 44
    invoke-virtual {p2, p3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-eqz p2, :cond_1

    .line 49
    .line 50
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->W:Lh9/c;

    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0, p3}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 57
    .line 58
    .line 59
    move-result-object p3

    .line 60
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 61
    .line 62
    iput-object p3, p2, Lcom/apple/android/music/common/r;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 63
    .line 64
    :cond_1
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->W:Lh9/c;

    .line 65
    .line 66
    iput p1, p2, Lh9/c;->V:I

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    iput-boolean p1, p2, Lh9/c;->Z:Z

    .line 73
    .line 74
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->V:LZ6/d;

    .line 75
    .line 76
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->W:Lh9/c;

    .line 77
    .line 78
    invoke-virtual {p1, p2}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->V:LZ6/d;

    .line 82
    .line 83
    iget-object p2, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 84
    .line 85
    iput-object p2, p1, LZ6/d;->m:LN8/d;

    .line 86
    .line 87
    iget p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->M:I

    .line 88
    .line 89
    if-lez p1, :cond_2

    .line 90
    .line 91
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 92
    .line 93
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->q0(I)V

    .line 94
    .line 95
    .line 96
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->V:LZ6/d;

    .line 97
    .line 98
    return-object p0
.end method

.method public final loadData()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->loadData()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 1

    .line 1
    iget p1, p1, LE9/b;->c:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getContentType()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->loadData()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/library/fragments/g0;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "store"

    .line 17
    .line 18
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v2, "factory"

    .line 22
    .line 23
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v2, "defaultCreationExtras"

    .line 27
    .line 28
    invoke-static {v1, v2, p1, v0, v1}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-class v0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 33
    .line 34
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 55
    .line 56
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 57
    .line 58
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const-string v0, "content_type"

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 70
    .line 71
    invoke-virtual {v0, p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->setContentType(I)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getContentType()I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    const/16 v0, 0x1e

    .line 81
    .line 82
    if-eq p1, v0, :cond_1

    .line 83
    .line 84
    const/16 v0, 0x21

    .line 85
    .line 86
    if-eq p1, v0, :cond_0

    .line 87
    .line 88
    return-void

    .line 89
    :cond_0
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 90
    .line 91
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 92
    .line 93
    invoke-virtual {v0, p1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setDetailTypeSection(Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 97
    .line 98
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setDetailTypeSection(Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_1
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 103
    .line 104
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/g0;->y:Lcom/apple/android/music/library/LibrarySortOptionsViewModel;

    .line 105
    .line 106
    invoke-virtual {v0, p1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setDetailTypeSection(Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 107
    .line 108
    .line 109
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 110
    .line 111
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setDetailTypeSection(Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 116
    .line 117
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 118
    .line 119
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, LYb/f;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x1

    .line 5
    invoke-virtual {p0, p3}, Landroidx/fragment/app/o;->setRetainInstance(Z)V

    .line 6
    .line 7
    .line 8
    const p0, 0x7f0d0728

    .line 9
    .line 10
    .line 11
    const/4 p3, 0x0

    .line 12
    invoke-virtual {p1, p0, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 1

    .line 1
    iget p1, p1, LE9/b;->c:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getContentType()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->loadData()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget p1, p1, LE9/b;->c:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getContentType()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->loadData()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->onStart()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onStop()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x1

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-virtual {v0, v3, v1, v2, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->h1(IIZZ)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    const/4 v0, -0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-static {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    :goto_0
    iput v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->M:I

    .line 34
    .line 35
    :cond_1
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onStop()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 5

    .line 1
    const p2, 0x7f0a06ca

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    const p2, 0x7f0a06da

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Q:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Q:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p2, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Q:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 37
    .line 38
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$a;

    .line 39
    .line 40
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$a;-><init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$f;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    const p2, 0x7f0a06d7

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    check-cast p2, Landroid/widget/ProgressBar;

    .line 54
    .line 55
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->T:Landroid/widget/ProgressBar;

    .line 56
    .line 57
    invoke-virtual {p2}, Landroid/widget/ProgressBar;->getProgressDrawable()Landroid/graphics/drawable/Drawable;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const v1, 0x7f060086

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 73
    .line 74
    invoke-virtual {p2, v0, v1}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 75
    .line 76
    .line 77
    const p2, 0x7f0a03d5

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    check-cast p2, Lcom/apple/android/music/library/FastScroller;

    .line 85
    .line 86
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->U:Lcom/apple/android/music/library/FastScroller;

    .line 87
    .line 88
    const p2, 0x7f0a036e

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p1, Landroid/widget/LinearLayout;

    .line 96
    .line 97
    iput-object p1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 98
    .line 99
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->U:Lcom/apple/android/music/library/FastScroller;

    .line 100
    .line 101
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 102
    .line 103
    invoke-virtual {p1, p2}, Lcom/apple/android/music/library/FastScroller;->setRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->U:Lcom/apple/android/music/library/FastScroller;

    .line 107
    .line 108
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 109
    .line 110
    new-instance v0, Lcom/apple/android/music/library/FastScroller$d;

    .line 111
    .line 112
    invoke-direct {v0, p2, p1}, Lcom/apple/android/music/library/FastScroller$d;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/library/FastScroller;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    if-eqz p2, :cond_1

    .line 120
    .line 121
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 122
    .line 123
    .line 124
    move-result p2

    .line 125
    iput p2, v0, Lcom/apple/android/music/library/FastScroller$d;->c:I

    .line 126
    .line 127
    :cond_1
    invoke-virtual {p1, v0}, Lcom/apple/android/music/library/FastScroller;->setScrollListener(Lcom/apple/android/music/library/FastScroller$d;)V

    .line 128
    .line 129
    .line 130
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 131
    .line 132
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getContentType()I

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    const/16 p2, 0x1e

    .line 137
    .line 138
    if-eq p1, p2, :cond_6

    .line 139
    .line 140
    const/16 p2, 0x21

    .line 141
    .line 142
    if-eq p1, p2, :cond_2

    .line 143
    .line 144
    goto/16 :goto_5

    .line 145
    .line 146
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 147
    .line 148
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getContentType()I

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 153
    .line 154
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 155
    .line 156
    .line 157
    if-ne p1, p2, :cond_3

    .line 158
    .line 159
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    invoke-static {p2}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 164
    .line 165
    .line 166
    move-result p2

    .line 167
    if-eqz p2, :cond_3

    .line 168
    .line 169
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    invoke-static {p2}, Lcom/apple/android/music/utils/f1;->e(Landroid/content/Context;)I

    .line 174
    .line 175
    .line 176
    move-result p2

    .line 177
    goto :goto_1

    .line 178
    :cond_3
    const/4 p2, 0x2

    .line 179
    :goto_1
    invoke-direct {v0, p2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    .line 180
    .line 181
    .line 182
    new-instance p2, Li9/a;

    .line 183
    .line 184
    invoke-direct {p2}, Lcom/apple/android/music/common/x;-><init>()V

    .line 185
    .line 186
    .line 187
    const/4 v1, 0x0

    .line 188
    invoke-virtual {p0, p1, p2, v1}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->B1(ILcom/apple/android/music/common/x;Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$b;)LZ6/d;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 193
    .line 194
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 195
    .line 196
    .line 197
    :goto_2
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 198
    .line 199
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getItemDecorationCount()I

    .line 200
    .line 201
    .line 202
    move-result p2

    .line 203
    if-eqz p2, :cond_4

    .line 204
    .line 205
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 206
    .line 207
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->j0()V

    .line 208
    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_4
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 212
    .line 213
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    if-eqz v0, :cond_5

    .line 218
    .line 219
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    goto :goto_3

    .line 224
    :cond_5
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 225
    .line 226
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    :goto_3
    new-instance v1, Lcom/apple/android/music/common/F0;

    .line 231
    .line 232
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->e(Landroid/content/Context;)I

    .line 237
    .line 238
    .line 239
    move-result v0

    .line 240
    invoke-direct {v1, v2, v0}, Lcom/apple/android/music/common/F0;-><init>(Landroid/content/Context;I)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p2, v1}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 244
    .line 245
    .line 246
    if-eqz p1, :cond_a

    .line 247
    .line 248
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 249
    .line 250
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getContentType()I

    .line 251
    .line 252
    .line 253
    move-result p2

    .line 254
    const v0, 0x7f1408ff

    .line 255
    .line 256
    .line 257
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    new-instance v1, Lcom/apple/android/music/library/fragments/e0;

    .line 262
    .line 263
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    invoke-direct {v1, p0, v2, v0, p2}, Lcom/apple/android/music/library/fragments/e0;-><init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;Landroid/content/Context;Ljava/lang/String;I)V

    .line 268
    .line 269
    .line 270
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->X:Lcom/apple/android/music/library/fragments/e0;

    .line 271
    .line 272
    iput p2, v1, Lh9/c;->V:I

    .line 273
    .line 274
    invoke-virtual {p1, v1}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 275
    .line 276
    .line 277
    goto :goto_5

    .line 278
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 279
    .line 280
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getContentType()I

    .line 281
    .line 282
    .line 283
    move-result p1

    .line 284
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 285
    .line 286
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    if-nez v0, :cond_7

    .line 291
    .line 292
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 293
    .line 294
    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 295
    .line 296
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 297
    .line 298
    .line 299
    const/4 v2, 0x1

    .line 300
    invoke-direct {v1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 304
    .line 305
    .line 306
    :cond_7
    new-instance v0, Li9/b;

    .line 307
    .line 308
    invoke-direct {v0}, Li9/b;-><init>()V

    .line 309
    .line 310
    .line 311
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$b;

    .line 312
    .line 313
    invoke-direct {v1}, Lq8/W2;-><init>()V

    .line 314
    .line 315
    .line 316
    :goto_4
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 317
    .line 318
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->getItemDecorationCount()I

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    if-eqz v2, :cond_8

    .line 323
    .line 324
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 325
    .line 326
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->j0()V

    .line 327
    .line 328
    .line 329
    goto :goto_4

    .line 330
    :cond_8
    if-ne p1, p2, :cond_9

    .line 331
    .line 332
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 333
    .line 334
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    const v3, 0x7f0700e6

    .line 339
    .line 340
    .line 341
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 342
    .line 343
    .line 344
    move-result v2

    .line 345
    new-instance v3, LV7/b;

    .line 346
    .line 347
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 348
    .line 349
    .line 350
    move-result-object v4

    .line 351
    invoke-direct {v3, v2, v4}, LV7/c;-><init>(FLandroid/content/Context;)V

    .line 352
    .line 353
    .line 354
    const v2, 0x7f06044c

    .line 355
    .line 356
    .line 357
    invoke-virtual {v4, v2}, Landroid/content/Context;->getColor(I)I

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    iget-object v4, v3, LV7/c;->a:Landroid/graphics/Paint;

    .line 362
    .line 363
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {p2, v3}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 367
    .line 368
    .line 369
    :cond_9
    invoke-virtual {p0, p1, v0, v1}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->B1(ILcom/apple/android/music/common/x;Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$b;)LZ6/d;

    .line 370
    .line 371
    .line 372
    :cond_a
    :goto_5
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 373
    .line 374
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->V:LZ6/d;

    .line 375
    .line 376
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 377
    .line 378
    .line 379
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 380
    .line 381
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 382
    .line 383
    .line 384
    move-result p2

    .line 385
    invoke-virtual {p1, p2}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->setDownloadedMusicMode(Z)V

    .line 386
    .line 387
    .line 388
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->L:Landroidx/recyclerview/widget/RecyclerView;

    .line 389
    .line 390
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 391
    .line 392
    .line 393
    move-result-object p2

    .line 394
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    invoke-virtual {v0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    invoke-static {p1, p2, v0}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->a(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;)V

    .line 403
    .line 404
    .line 405
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 406
    .line 407
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getIsErrorLayoutVisibleLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 408
    .line 409
    .line 410
    move-result-object p1

    .line 411
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 412
    .line 413
    .line 414
    move-result-object p2

    .line 415
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$2;

    .line 416
    .line 417
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$2;-><init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 421
    .line 422
    .line 423
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 424
    .line 425
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getIsFastScrollerEnabled()Landroidx/lifecycle/MutableLiveData;

    .line 426
    .line 427
    .line 428
    move-result-object p1

    .line 429
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 430
    .line 431
    .line 432
    move-result-object p2

    .line 433
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$3;

    .line 434
    .line 435
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$3;-><init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;)V

    .line 436
    .line 437
    .line 438
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 439
    .line 440
    .line 441
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 442
    .line 443
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getIsRefreshLibraryProgressBarVisible()Landroidx/lifecycle/MutableLiveData;

    .line 444
    .line 445
    .line 446
    move-result-object p1

    .line 447
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 448
    .line 449
    .line 450
    move-result-object p2

    .line 451
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$4;

    .line 452
    .line 453
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$4;-><init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;)V

    .line 454
    .line 455
    .line 456
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 457
    .line 458
    .line 459
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 460
    .line 461
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getRefreshLayoutRefreshing()Landroidx/lifecycle/MutableLiveData;

    .line 462
    .line 463
    .line 464
    move-result-object p1

    .line 465
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 466
    .line 467
    .line 468
    move-result-object p2

    .line 469
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$5;

    .line 470
    .line 471
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$5;-><init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;)V

    .line 472
    .line 473
    .line 474
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 475
    .line 476
    .line 477
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 478
    .line 479
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getLibraryProgressBarProgress()Landroidx/lifecycle/MutableLiveData;

    .line 480
    .line 481
    .line 482
    move-result-object p1

    .line 483
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 484
    .line 485
    .line 486
    move-result-object p2

    .line 487
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$6;

    .line 488
    .line 489
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$6;-><init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;)V

    .line 490
    .line 491
    .line 492
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 493
    .line 494
    .line 495
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 496
    .line 497
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getDataSourceMutableLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 498
    .line 499
    .line 500
    move-result-object p1

    .line 501
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 502
    .line 503
    .line 504
    move-result-object p2

    .line 505
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$7;

    .line 506
    .line 507
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$7;-><init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 511
    .line 512
    .line 513
    return-void
.end method

.method public final w1()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Lcom/apple/android/music/library/LibraryShowsDetailViewModel;",
            ">;"
        }
    .end annotation

    .line 1
    const-class p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public final x1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->loadData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
