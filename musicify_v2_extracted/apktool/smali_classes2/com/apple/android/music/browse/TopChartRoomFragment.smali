.class public Lcom/apple/android/music/browse/TopChartRoomFragment;
.super Lcom/apple/android/music/room/BaseRoomFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/room/BaseRoomFragment<",
        "Lcom/apple/android/music/model/TopChartRoomResponse;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic x:I


# instance fields
.field public j:Z

.field public k:Lcom/apple/android/music/browse/TopChartRoomViewModel;

.field public l:La8/a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/room/BaseRoomFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/browse/TopChartRoomFragment;->j:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final B1(Lcom/apple/android/music/common/w0;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/room/BaseRoomFragment;->B1(Lcom/apple/android/music/common/w0;)V

    .line 2
    .line 3
    .line 4
    const/16 p1, 0x16

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    const p0, 0x7f0f0012

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 5

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/browse/TopChartRoomFragment;->k:Lcom/apple/android/music/browse/TopChartRoomViewModel;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/browse/TopChartRoomViewModel;->getChartGenreList()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object p2, p0, Lcom/apple/android/music/browse/TopChartRoomFragment;->k:Lcom/apple/android/music/browse/TopChartRoomViewModel;

    .line 11
    .line 12
    invoke-virtual {p2}, Lcom/apple/android/music/browse/TopChartRoomViewModel;->getSelectedChartGenre()Lcom/apple/android/music/model/Link;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    new-instance v0, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-ge v1, v2, :cond_0

    .line 35
    .line 36
    new-instance v2, La8/a;

    .line 37
    .line 38
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Lcom/apple/android/music/model/Link;

    .line 43
    .line 44
    invoke-virtual {v3}, Lcom/apple/android/music/model/Link;->getTitle()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-direct {v2, v1, v3}, La8/a;-><init>(ILjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const/4 v3, 0x1

    .line 52
    iput-boolean v3, v2, La8/a;->f:Z

    .line 53
    .line 54
    invoke-virtual {p2}, Lcom/apple/android/music/model/Link;->getId()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    check-cast v4, Lcom/apple/android/music/model/Link;

    .line 63
    .line 64
    invoke-virtual {v4}, Lcom/apple/android/music/model/Link;->getId()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    iput-boolean v3, v2, La8/a;->a:Z

    .line 73
    .line 74
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    add-int/lit8 v1, v1, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_0
    new-instance p1, La8/a;

    .line 81
    .line 82
    const/16 p2, -0xa

    .line 83
    .line 84
    const v1, 0x7f14058d

    .line 85
    .line 86
    .line 87
    invoke-direct {p1, p2, v1}, La8/a;-><init>(II)V

    .line 88
    .line 89
    .line 90
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartRoomFragment;->l:La8/a;

    .line 91
    .line 92
    iput-object v0, p1, La8/a;->c:Ljava/util/ArrayList;

    .line 93
    .line 94
    :cond_1
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 4

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a0081

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v1, La8/a;

    .line 24
    .line 25
    const v2, 0x7f140938

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const/16 v3, 0x3e9

    .line 33
    .line 34
    invoke-direct {v1, v3, v2}, La8/a;-><init>(ILjava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lcom/apple/android/music/browse/TopChartRoomFragment;->l:La8/a;

    .line 41
    .line 42
    if-eqz v1, :cond_0

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Lcom/apple/android/music/browse/TopChartRoomFragment;->l:La8/a;

    .line 48
    .line 49
    iget-object v1, v1, La8/a;->c:Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_0

    .line 60
    .line 61
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    check-cast v2, La8/a;

    .line 66
    .line 67
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    new-instance v2, Lcom/apple/android/music/browse/TopChartRoomFragment$a;

    .line 76
    .line 77
    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/browse/TopChartRoomFragment$a;-><init>(Lcom/apple/android/music/browse/TopChartRoomFragment;Ljava/util/ArrayList;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v1, p1, v0, v2}, La8/b;->a(Landroid/content/Context;Landroid/view/View;Ljava/util/ArrayList;La8/d$a;)V

    .line 81
    .line 82
    .line 83
    const/4 p0, 0x0

    .line 84
    return p0

    .line 85
    :cond_1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    return p0
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/room/BaseRoomFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/apple/android/music/player/e;->g:LQj/l0;

    .line 5
    .line 6
    const-string p2, "<this>"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p2, 0x3

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p2}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v0, Lcom/apple/android/music/browse/f;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/apple/android/music/browse/f;-><init>(Lcom/apple/android/music/browse/TopChartRoomFragment;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final s1()Lq8/w0;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/browse/d;

    .line 2
    .line 3
    invoke-direct {p0}, Lq8/W2;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final u1()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Lcom/apple/android/music/common/w0;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final v1(Lcom/apple/android/music/common/w0;Z)Landroidx/recyclerview/widget/RecyclerView$m;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/browse/TopChartRoomFragment;->j:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-interface {p1, v0}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x1

    .line 19
    if-eq v0, v1, :cond_2

    .line 20
    .line 21
    const/16 v1, 0x2a

    .line 22
    .line 23
    if-ne v0, v1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/room/BaseRoomFragment;->v1(Lcom/apple/android/music/common/w0;Z)Landroidx/recyclerview/widget/RecyclerView$m;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_2
    :goto_0
    new-instance p1, Lcom/apple/android/music/browse/g;

    .line 32
    .line 33
    invoke-direct {p1, p0}, Lcom/apple/android/music/browse/g;-><init>(Lcom/apple/android/music/browse/TopChartRoomFragment;)V

    .line 34
    .line 35
    .line 36
    return-object p1
.end method

.method public final y1()Lcom/apple/android/music/common/x;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/android/music/browse/h;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/browse/h;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method

.method public final z1()Lcom/apple/android/music/room/BaseRoomViewModel;
    .locals 4

    .line 1
    new-instance v0, Lic/b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lic/b;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-string v3, "store"

    .line 17
    .line 18
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v3, "defaultCreationExtras"

    .line 22
    .line 23
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v3, Lu3/d;

    .line 27
    .line 28
    invoke-direct {v3, v1, v0, v2}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 29
    .line 30
    .line 31
    const-class v0, Lcom/apple/android/music/browse/TopChartRoomViewModel;

    .line 32
    .line 33
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 44
    .line 45
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v3, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Lcom/apple/android/music/browse/TopChartRoomViewModel;

    .line 54
    .line 55
    iput-object v0, p0, Lcom/apple/android/music/browse/TopChartRoomFragment;->k:Lcom/apple/android/music/browse/TopChartRoomViewModel;

    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 59
    .line 60
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 61
    .line 62
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0
.end method
