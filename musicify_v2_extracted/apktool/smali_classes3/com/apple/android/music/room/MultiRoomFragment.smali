.class public final Lcom/apple/android/music/room/MultiRoomFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/room/MultiRoomFragment;",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
        "Lcom/apple/android/music/common/I0$b;",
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
.field public static final synthetic f:I


# instance fields
.field public a:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

.field public b:Lq8/z4;

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lh8/a;",
            ">;"
        }
    .end annotation
.end field

.field public d:Ljava/lang/String;

.field public final e:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/room/MultiRoomFragment$b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/room/MultiRoomFragment$b;-><init>(Lcom/apple/android/music/room/MultiRoomFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/room/MultiRoomFragment$c;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/room/MultiRoomFragment$c;-><init>(Lcom/apple/android/music/room/MultiRoomFragment$b;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/room/MultiRoomVM;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/room/MultiRoomFragment$d;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/room/MultiRoomFragment$d;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/room/MultiRoomFragment$e;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/room/MultiRoomFragment$e;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/room/MultiRoomFragment$f;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/room/MultiRoomFragment$f;-><init>(Lcom/apple/android/music/room/MultiRoomFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/room/MultiRoomFragment;->e:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final adapterAllowsExternalRefresh()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getCallback()Lcom/apple/android/music/common/I0$b;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final getLoader()Lcom/apple/android/music/common/views/Loader;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/MultiRoomFragment;->b:Lq8/z4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/z4;->b0:Lq8/Vf;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lq8/Vf;->X:Lcom/apple/android/music/common/views/Loader;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/MultiRoomFragment;->b:Lq8/z4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/z4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public final getTitleScrollListenerViewBundles()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lh8/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/MultiRoomFragment;->c:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p0, Ljava/lang/Iterable;

    .line 6
    .line 7
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 13
    .line 14
    return-object p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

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
    invoke-virtual {p0}, Lcom/apple/android/music/room/MultiRoomFragment;->r1()Lcom/apple/android/music/room/MultiRoomVM;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "url"

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Lcom/apple/android/music/room/MultiRoomVM;->setRoomUrl(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/room/MultiRoomFragment;->r1()Lcom/apple/android/music/room/MultiRoomVM;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/room/MultiRoomVM;->getRoomUrl()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    const-string v0, "KEY_RECOMMENDATION_ID"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, Lcom/apple/android/music/room/MultiRoomFragment;->d:Ljava/lang/String;

    .line 37
    .line 38
    :cond_0
    new-instance p1, Lh8/a;

    .line 39
    .line 40
    const v0, 0x7f0a0624

    .line 41
    .line 42
    .line 43
    const v1, 0x7f0a00d2

    .line 44
    .line 45
    .line 46
    const v2, 0x7f0a062d

    .line 47
    .line 48
    .line 49
    invoke-direct {p1, v2, v0, v1}, Lh8/a;-><init>(III)V

    .line 50
    .line 51
    .line 52
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Lcom/apple/android/music/room/MultiRoomFragment;->c:Ljava/util/List;

    .line 57
    .line 58
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4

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
    const-string p3, "multi_room"

    .line 10
    .line 11
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 15
    .line 16
    const v0, 0x7f0d0242

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lq8/z4;

    .line 25
    .line 26
    iget-object p2, p1, Lq8/z4;->Y:Landroidx/compose/ui/platform/ComposeView;

    .line 27
    .line 28
    sget-object p3, Lp1/i1$c;->a:Lp1/i1$c;

    .line 29
    .line 30
    invoke-virtual {p2, p3}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 31
    .line 32
    .line 33
    new-instance p3, Lcom/apple/android/music/room/MultiRoomFragment$a;

    .line 34
    .line 35
    invoke-direct {p3, p1}, Lcom/apple/android/music/room/MultiRoomFragment$a;-><init>(Lq8/z4;)V

    .line 36
    .line 37
    .line 38
    new-instance v0, LH0/h;

    .line 39
    .line 40
    const v1, 0x676cfa64

    .line 41
    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    invoke-direct {v0, v1, p3, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, v0}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lcom/apple/android/music/room/MultiRoomFragment;->b:Lq8/z4;

    .line 51
    .line 52
    iget-object p1, p1, Lq8/z4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 53
    .line 54
    iput-object p1, p0, Lcom/apple/android/music/room/MultiRoomFragment;->a:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 55
    .line 56
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/room/MultiRoomFragment;->r1()Lcom/apple/android/music/room/MultiRoomVM;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const/4 p2, 0x0

    .line 64
    invoke-static {p1, p2, v2, p2}, Lcom/apple/android/music/room/MultiRoomVM;->loadData$default(Lcom/apple/android/music/room/MultiRoomVM;Landroidx/lifecycle/H;ILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    new-instance p1, Lcom/apple/android/music/room/MultiRoomEpoxyController;

    .line 68
    .line 69
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    const-string v0, "requireActivity(...)"

    .line 74
    .line 75
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/apple/android/music/room/MultiRoomFragment;->d:Ljava/lang/String;

    .line 79
    .line 80
    new-instance v1, LCk/G;

    .line 81
    .line 82
    const/4 v2, 0x4

    .line 83
    invoke-direct {v1, p0, v2}, LCk/G;-><init>(Ljava/lang/Object;I)V

    .line 84
    .line 85
    .line 86
    new-instance v2, LE5/a;

    .line 87
    .line 88
    const/4 v3, 0x6

    .line 89
    invoke-direct {v2, p0, v3}, LE5/a;-><init>(Ljava/lang/Object;I)V

    .line 90
    .line 91
    .line 92
    invoke-direct {p1, p3, v0, v1, v2}, Lcom/apple/android/music/room/MultiRoomEpoxyController;-><init>(Le/i;Ljava/lang/String;Loi/a;Loi/a;)V

    .line 93
    .line 94
    .line 95
    iget-object p3, p0, Lcom/apple/android/music/room/MultiRoomFragment;->a:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 96
    .line 97
    if-eqz p3, :cond_0

    .line 98
    .line 99
    invoke-virtual {p3, p1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 100
    .line 101
    .line 102
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/room/MultiRoomFragment;->r1()Lcom/apple/android/music/room/MultiRoomVM;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    invoke-virtual {p3}, Lcom/apple/android/music/room/MultiRoomVM;->getGroupingsLiveData()Landroidx/lifecycle/H;

    .line 107
    .line 108
    .line 109
    move-result-object p3

    .line 110
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    new-instance v1, LCk/I;

    .line 115
    .line 116
    const/4 v2, 0x4

    .line 117
    invoke-direct {v1, p0, v2, p1}, LCk/I;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    new-instance p1, Lcom/apple/android/music/room/MultiRoomFragment$sam$androidx_lifecycle_Observer$0;

    .line 121
    .line 122
    invoke-direct {p1, v1}, Lcom/apple/android/music/room/MultiRoomFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p3, v0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 126
    .line 127
    .line 128
    iget-object p0, p0, Lcom/apple/android/music/room/MultiRoomFragment;->b:Lq8/z4;

    .line 129
    .line 130
    if-eqz p0, :cond_1

    .line 131
    .line 132
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 133
    .line 134
    return-object p0

    .line 135
    :cond_1
    return-object p2
.end method

.method public final r1()Lcom/apple/android/music/room/MultiRoomVM;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/MultiRoomFragment;->e:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/room/MultiRoomVM;

    .line 8
    .line 9
    return-object p0
.end method

.method public final reload()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/room/MultiRoomFragment;->r1()Lcom/apple/android/music/room/MultiRoomVM;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {p0, v1, v0, v1}, Lcom/apple/android/music/room/MultiRoomVM;->loadData$default(Lcom/apple/android/music/room/MultiRoomVM;Landroidx/lifecycle/H;ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final s1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hasUber()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-static {p1, v2, v3, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUberArtwork$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :cond_1
    invoke-static {v1}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    invoke-static {p1}, Lcom/apple/android/music/utils/F;->i(I)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    sget-object p1, Lcom/apple/android/music/viewmodel/h;->DARK:Lcom/apple/android/music/viewmodel/h;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    sget-object p1, Lcom/apple/android/music/viewmodel/h;->LIGHT:Lcom/apple/android/music/viewmodel/h;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    sget-object p1, Lcom/apple/android/music/viewmodel/h;->AUTO:Lcom/apple/android/music/viewmodel/h;

    .line 49
    .line 50
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setSystemBarAppearance(Lcom/apple/android/music/viewmodel/h;)V

    .line 51
    .line 52
    .line 53
    :cond_4
    return-void
.end method
