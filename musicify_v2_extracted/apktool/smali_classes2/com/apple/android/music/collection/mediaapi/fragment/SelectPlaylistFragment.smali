.class public final Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
        "Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;",
        "<init>",
        "()V",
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


# static fields
.field public static final x:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public b:Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;

.field public c:Lq8/s5;

.field public d:Lcom/apple/android/music/common/views/CustomSearchView;

.field public e:LHh/i;

.field public f:Ljava/lang/String;

.field public g:Lcom/apple/android/music/collection/mediaapi/fragment/b2;

.field public h:Lcom/apple/android/music/collection/mediaapi/fragment/c2;

.field public j:Lcom/apple/android/music/collection/mediaapi/fragment/d2;

.field public k:Lcom/apple/android/medialibrary/results/l;

.field public final l:Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$c;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v1, "pageType"

    .line 4
    .line 5
    const-string v2, "Picker"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lkotlin/Pair;

    .line 11
    .line 12
    const-string v2, "pageDisplayType"

    .line 13
    .line 14
    const-string v3, "cardView"

    .line 15
    .line 16
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lkotlin/Pair;

    .line 20
    .line 21
    const-string v3, "pageId"

    .line 22
    .line 23
    const-string v4, "PlaylistPicker"

    .line 24
    .line 25
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    filled-new-array {v0, v1, v2}, [Lkotlin/Pair;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->x:Ljava/util/HashMap;

    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LBa/M;

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    invoke-direct {v0, p0, v1}, LBa/M;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$d;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$d;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$e;

    .line 18
    .line 19
    invoke-direct {v3, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$e;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$d;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 27
    .line 28
    const-class v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$f;

    .line 35
    .line 36
    invoke-direct {v3, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$f;-><init>(Lai/k;)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$g;

    .line 40
    .line 41
    invoke-direct {v4, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$g;-><init>(Lai/k;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->a:Landroidx/lifecycle/d0;

    .line 49
    .line 50
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$c;

    .line 51
    .line 52
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$c;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->l:Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$c;

    .line 56
    .line 57
    return-void
.end method

.method public static r1(Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;)Lic/a;
    .locals 2

    .line 1
    new-instance v0, Lic/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 8
    .line 9
    invoke-direct {v0, v1, p0}, Lic/a;-><init>(Landroidx/fragment/app/t;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method


# virtual methods
.method public final dismissKeyboard()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v0, v1

    .line 17
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->dismissKeyboard()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move-object p0, v1

    .line 41
    :goto_1
    instance-of v0, p0, Landroidx/appcompat/widget/SearchView$SearchAutoComplete;

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    move-object v1, p0

    .line 46
    check-cast v1, Landroidx/appcompat/widget/SearchView$SearchAutoComplete;

    .line 47
    .line 48
    :cond_2
    if-eqz v1, :cond_3

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/view/View;->clearFocus()V

    .line 51
    .line 52
    .line 53
    :cond_3
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v1}, LM9/p;->k(Landroid/content/Context;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->setArgs(Landroid/os/Bundle;Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    const-string v0, "intent_key_is_adding_multiple_items_to_playlist"

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 p1, 0x0

    .line 42
    :goto_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 43
    .line 44
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    const-string v0, "intent_key_add_item_to_playlist"

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/b2;

    .line 62
    .line 63
    const/4 v0, 0x0

    .line 64
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/b2;-><init>(Ljava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/fragment/b2;

    .line 68
    .line 69
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/c2;

    .line 70
    .line 71
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/c2;-><init>(Landroidx/fragment/app/o;I)V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->h:Lcom/apple/android/music/collection/mediaapi/fragment/c2;

    .line 75
    .line 76
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/d2;

    .line 77
    .line 78
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/d2;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 79
    .line 80
    .line 81
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->j:Lcom/apple/android/music/collection/mediaapi/fragment/d2;

    .line 82
    .line 83
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 10
    .line 11
    const v0, 0x7f0d025b

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lq8/s5;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->c:Lq8/s5;

    .line 22
    .line 23
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const-string p3, "requireActivity(...)"

    .line 30
    .line 31
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v1, "getViewLifecycleOwner(...)"

    .line 43
    .line 44
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {p1, p2, p3, v0, p0}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;-><init>(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Landroidx/lifecycle/C;Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;)V

    .line 48
    .line 49
    .line 50
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->c:Lq8/s5;

    .line 51
    .line 52
    const/4 p3, 0x0

    .line 53
    const-string v0, "mBinding"

    .line 54
    .line 55
    if-eqz p2, :cond_2

    .line 56
    .line 57
    iget-object p2, p2, Lq8/s5;->X:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 58
    .line 59
    invoke-virtual {p2, p1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 60
    .line 61
    .line 62
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->b:Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;

    .line 63
    .line 64
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->c:Lq8/s5;

    .line 65
    .line 66
    if-eqz p1, :cond_1

    .line 67
    .line 68
    iget-object p2, p1, Lq8/s5;->Y:Lq8/u8;

    .line 69
    .line 70
    iget-object p2, p2, Lq8/u8;->Y:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 71
    .line 72
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->d:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 73
    .line 74
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->l:Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$c;

    .line 75
    .line 76
    iget-object p1, p1, Lq8/s5;->X:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 77
    .line 78
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->i(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 79
    .line 80
    .line 81
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->x:Ljava/util/HashMap;

    .line 82
    .line 83
    invoke-static {p0, p1}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 84
    .line 85
    .line 86
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->c:Lq8/s5;

    .line 87
    .line 88
    if-eqz p0, :cond_0

    .line 89
    .line 90
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 91
    .line 92
    const-string p1, "getRoot(...)"

    .line 93
    .line 94
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    return-object p0

    .line 98
    :cond_0
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p3

    .line 102
    :cond_1
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw p3

    .line 106
    :cond_2
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw p3
.end method

.method public final onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->e:LHh/i;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, LHh/i;->e()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->e:LHh/i;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->e:LHh/i;

    .line 23
    .line 24
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->k:Lcom/apple/android/medialibrary/results/l;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 29
    .line 30
    .line 31
    :cond_2
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->k:Lcom/apple/android/medialibrary/results/l;

    .line 32
    .line 33
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->f:Ljava/lang/String;

    .line 34
    .line 35
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->d:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 36
    .line 37
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/fragment/b2;

    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-static {v0, p2, v1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getRecentAndUserPlaylistFromLibrary$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Ljava/lang/String;ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getSuggestedPlaylistResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->h:Lcom/apple/android/music/collection/mediaapi/fragment/c2;

    .line 38
    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getLibraryUserPlaylistResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->j:Lcom/apple/android/music/collection/mediaapi/fragment/d2;

    .line 57
    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getLibraryUserPlaylistWithAddToPlaylistItem()Landroidx/lifecycle/H;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v0, v1, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getSearchResultsLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    new-instance v1, LBa/W;

    .line 88
    .line 89
    const/4 v2, 0x5

    .line 90
    invoke-direct {v1, p0, v2}, LBa/W;-><init>(Ljava/lang/Object;I)V

    .line 91
    .line 92
    .line 93
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$sam$androidx_lifecycle_Observer$0;

    .line 94
    .line 95
    invoke-direct {v2, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v0, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    const-string v0, "getViewLifecycleOwner(...)"

    .line 106
    .line 107
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$b;

    .line 115
    .line 116
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$b;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;Lkotlin/coroutines/Continuation;)V

    .line 117
    .line 118
    .line 119
    const/4 v1, 0x3

    .line 120
    invoke-static {p1, p2, p2, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 121
    .line 122
    .line 123
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->d:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 124
    .line 125
    const v0, 0x7f140184

    .line 126
    .line 127
    .line 128
    if-eqz p1, :cond_3

    .line 129
    .line 130
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {p1, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 135
    .line 136
    .line 137
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->d:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 138
    .line 139
    if-eqz p1, :cond_4

    .line 140
    .line 141
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/SearchView;->setQueryHint(Ljava/lang/CharSequence;)V

    .line 146
    .line 147
    .line 148
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->d:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 149
    .line 150
    if-eqz p1, :cond_5

    .line 151
    .line 152
    const v0, 0x7f0a098a

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    check-cast p1, Landroid/widget/EditText;

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_5
    move-object p1, p2

    .line 163
    :goto_0
    const/4 v0, 0x2

    .line 164
    if-eqz p1, :cond_6

    .line 165
    .line 166
    invoke-virtual {p1, v0}, Landroid/view/View;->setTextDirection(I)V

    .line 167
    .line 168
    .line 169
    :cond_6
    if-eqz p1, :cond_7

    .line 170
    .line 171
    invoke-virtual {p1, v0}, Landroid/view/View;->setTextAlignment(I)V

    .line 172
    .line 173
    .line 174
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->d:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 175
    .line 176
    if-eqz p1, :cond_8

    .line 177
    .line 178
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/e2;

    .line 179
    .line 180
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/e2;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/SearchView;->setOnQueryTextFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 184
    .line 185
    .line 186
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->e:LHh/i;

    .line 187
    .line 188
    if-eqz p1, :cond_9

    .line 189
    .line 190
    invoke-virtual {p1}, LHh/i;->e()Z

    .line 191
    .line 192
    .line 193
    move-result p1

    .line 194
    if-nez p1, :cond_9

    .line 195
    .line 196
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->e:LHh/i;

    .line 197
    .line 198
    if-eqz p1, :cond_9

    .line 199
    .line 200
    invoke-static {p1}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 201
    .line 202
    .line 203
    :cond_9
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->d:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 204
    .line 205
    invoke-static {p1}, Lcom/apple/android/music/search/f;->a(Landroidx/appcompat/widget/SearchView;)LXh/b;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 210
    .line 211
    invoke-virtual {p1}, Lzh/i;->n()LKh/r;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    invoke-virtual {p1, v1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    const-wide/16 v1, 0xfa

    .line 224
    .line 225
    invoke-virtual {p1, v1, v2, v0}, Lzh/i;->e(JLjava/util/concurrent/TimeUnit;)LKh/c;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/f2;

    .line 230
    .line 231
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/f2;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p1, v0}, Lzh/i;->m(LDh/g;)Lzh/i;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/g2;->a:Lcom/apple/android/music/collection/mediaapi/fragment/g2;

    .line 239
    .line 240
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 241
    .line 242
    .line 243
    new-instance v1, LKh/q;

    .line 244
    .line 245
    invoke-direct {v1, p1, v0}, LKh/q;-><init>(Lzh/i;LDh/g;)V

    .line 246
    .line 247
    .line 248
    sget-object p1, LFh/a;->d:LFh/a$e;

    .line 249
    .line 250
    sget-object v0, LFh/a;->e:LFh/a$j;

    .line 251
    .line 252
    invoke-virtual {v1, p1, v0}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->e:LHh/i;

    .line 257
    .line 258
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    instance-of p1, p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 263
    .line 264
    if-eqz p1, :cond_a

    .line 265
    .line 266
    move-object p2, p0

    .line 267
    check-cast p2, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 268
    .line 269
    :cond_a
    if-eqz p2, :cond_b

    .line 270
    .line 271
    invoke-virtual {p2}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 272
    .line 273
    .line 274
    move-result-object p0

    .line 275
    if-eqz p0, :cond_b

    .line 276
    .line 277
    const/4 p1, 0x0

    .line 278
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/DialogHostViewModel;->notifyPositiveOptionEnabled(Z)V

    .line 279
    .line 280
    .line 281
    :cond_b
    return-void
.end method

.method public final s(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 12

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes"

    .line 11
    .line 12
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isFolder()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 24
    .line 25
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/models/Playlist;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getItemToAddToPlaylist()Lcom/apple/android/music/model/CollectionItemView;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isAddingMultipleItems()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    new-instance v4, Landroid/os/Bundle;

    .line 48
    .line 49
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v2, "intent_destination_id"

    .line 53
    .line 54
    const v3, 0x7f0a008b

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 58
    .line 59
    .line 60
    invoke-static {p0, v4}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->f(Landroidx/fragment/app/o;Landroid/os/Bundle;)V

    .line 61
    .line 62
    .line 63
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 64
    .line 65
    invoke-virtual {v2}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    const-string v3, "intent_key_library_detail_pagetype_position"

    .line 70
    .line 71
    invoke-virtual {v4, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    const-string v2, "intent_key_add_item_to_playlist"

    .line 75
    .line 76
    invoke-virtual {v4, v2, v0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 77
    .line 78
    .line 79
    const-string v0, "intent_key_is_adding_multiple_items_to_playlist"

    .line 80
    .line 81
    invoke-virtual {v4, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 82
    .line 83
    .line 84
    const-string v0, "startEnterTransition"

    .line 85
    .line 86
    const v1, 0x7f010014

    .line 87
    .line 88
    .line 89
    invoke-virtual {v4, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 90
    .line 91
    .line 92
    const-string v0, "startExitTransition"

    .line 93
    .line 94
    const v1, 0x7f01000e

    .line 95
    .line 96
    .line 97
    invoke-virtual {v4, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 98
    .line 99
    .line 100
    const-string v0, "finishEnterTransition"

    .line 101
    .line 102
    invoke-virtual {v4, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 103
    .line 104
    .line 105
    const-string v0, "finishExitTransition"

    .line 106
    .line 107
    const v1, 0x7f01000f

    .line 108
    .line 109
    .line 110
    invoke-virtual {v4, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 111
    .line 112
    .line 113
    const-string v0, "intent_key_add_item_to_playlist_in_mode"

    .line 114
    .line 115
    const/4 v1, 0x1

    .line 116
    invoke-virtual {v4, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 117
    .line 118
    .line 119
    const-string v0, "intent_key_is_playlist_folder"

    .line 120
    .line 121
    invoke-virtual {v4, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 122
    .line 123
    .line 124
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 125
    .line 126
    .line 127
    move-result-wide v2

    .line 128
    const-string v0, "medialibrary_pid"

    .line 129
    .line 130
    invoke-virtual {v4, v0, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    const/4 v2, 0x0

    .line 138
    const-string v3, "intent_key_fragments_to_pop"

    .line 139
    .line 140
    if-eqz v0, :cond_0

    .line 141
    .line 142
    invoke-virtual {v0, v3, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    :cond_0
    add-int/2addr v2, v1

    .line 147
    invoke-virtual {v4, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;->ADD_TO_PLAYLIST:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;

    .line 159
    .line 160
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;->getActionDetail()Ljava/util/HashMap;

    .line 161
    .line 162
    .line 163
    move-result-object v11

    .line 164
    sget-object p1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 165
    .line 166
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 167
    .line 168
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 169
    .line 170
    const/4 v9, 0x0

    .line 171
    const/4 v10, 0x0

    .line 172
    invoke-static/range {v5 .. v11}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 173
    .line 174
    .line 175
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    const v3, 0x7f0a008b

    .line 180
    .line 181
    .line 182
    const/16 v7, 0xc

    .line 183
    .line 184
    const/4 v5, 0x0

    .line 185
    const/4 v6, 0x0

    .line 186
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 187
    .line 188
    .line 189
    :cond_1
    return-void

    .line 190
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    const-string v2, "getViewLifecycleOwner(...)"

    .line 195
    .line 196
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;

    .line 204
    .line 205
    invoke-direct {v2, p0, p1, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 206
    .line 207
    .line 208
    const/4 p0, 0x3

    .line 209
    invoke-static {v0, v1, v1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 210
    .line 211
    .line 212
    return-void
.end method

.method public final s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final v()V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getParentPidForNewPlaylists()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getFilterByEntity()LF9/a;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v5, Landroid/os/Bundle;

    .line 18
    .line 19
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 20
    .line 21
    .line 22
    sget-object v3, Lcom/apple/android/music/utils/w0;->NEW_PLAYLIST_WITH_TRACKS:Lcom/apple/android/music/utils/w0;

    .line 23
    .line 24
    invoke-static {v5, v3}, Lcom/apple/android/music/utils/ExtensionsKt;->k(Landroid/os/Bundle;Lcom/apple/android/music/utils/w0;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getItemToAddToPlaylist()Lcom/apple/android/music/model/CollectionItemView;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const-string v4, "intent_key_add_item_to_playlist"

    .line 36
    .line 37
    invoke-virtual {v5, v4, v3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isAddingMultipleItems()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    const-string v4, "intent_key_is_adding_multiple_items_to_playlist"

    .line 49
    .line 50
    invoke-virtual {v5, v4, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    const-string v3, "intent_key_new_playlist_parent_pid"

    .line 54
    .line 55
    invoke-virtual {v5, v3, v0, v1}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 56
    .line 57
    .line 58
    const-string v0, "intent_key_library_downloaded_music"

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    invoke-virtual {v5, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->isLibraryContext()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    const-string v1, "intent_key_add_item_to_playlist_in_mode"

    .line 76
    .line 77
    invoke-virtual {v5, v1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 78
    .line 79
    .line 80
    const-string v0, "launchMode"

    .line 81
    .line 82
    const/4 v1, 0x2

    .line 83
    invoke-virtual {v5, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 84
    .line 85
    .line 86
    if-eqz v2, :cond_0

    .line 87
    .line 88
    const-string v0, "intent_key_filter_by_entity"

    .line 89
    .line 90
    invoke-virtual {v5, v0, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 91
    .line 92
    .line 93
    :cond_0
    const-string v0, "intent_destination_id"

    .line 94
    .line 95
    const v1, 0x7f0a02f3

    .line 96
    .line 97
    .line 98
    invoke-virtual {v5, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    const/4 v7, 0x0

    .line 107
    const/16 v8, 0xc

    .line 108
    .line 109
    const/4 v6, 0x0

    .line 110
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 111
    .line 112
    .line 113
    return-void
.end method
