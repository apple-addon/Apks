.class public final Lcom/apple/android/music/library2/U;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/library2/U;",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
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


# instance fields
.field public a:Lq8/J4;

.field public final b:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/apple/android/music/library2/U$c;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/apple/android/music/library2/U$c;-><init>(Lcom/apple/android/music/library2/U;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Lcom/apple/android/music/library2/U$d;

    .line 18
    .line 19
    invoke-direct {v2, p0}, Lcom/apple/android/music/library2/U$d;-><init>(Lcom/apple/android/music/library2/U;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Lcom/apple/android/music/library2/U$e;

    .line 23
    .line 24
    invoke-direct {v3, p0}, Lcom/apple/android/music/library2/U$e;-><init>(Lcom/apple/android/music/library2/U;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/library2/U;->b:Landroidx/lifecycle/d0;

    .line 32
    .line 33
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

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/U;->a:Lq8/J4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "libraryUpsellRecycler"

    .line 6
    .line 7
    iget-object p0, p0, Lq8/J4;->Y:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const-string p0, "binding"

    .line 14
    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    throw p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 9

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
    const v0, 0x7f0d0247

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
    check-cast p1, Lq8/J4;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/library2/U;->a:Lq8/J4;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    instance-of p2, p1, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 28
    .line 29
    const/4 p3, 0x0

    .line 30
    if-eqz p2, :cond_0

    .line 31
    .line 32
    check-cast p1, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 33
    .line 34
    move-object v2, p1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v2, p3

    .line 37
    :goto_0
    if-eqz v2, :cond_1

    .line 38
    .line 39
    new-instance v0, Lcom/apple/android/music/library2/U$b;

    .line 40
    .line 41
    const-string v5, "showNetworkErrorPage()V"

    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    const/4 v1, 0x0

    .line 45
    const-class v3, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 46
    .line 47
    const-string v4, "showNetworkErrorPage"

    .line 48
    .line 49
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move-object v0, p3

    .line 54
    :goto_1
    new-instance p1, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;

    .line 55
    .line 56
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    const-string v1, "requireContext(...)"

    .line 61
    .line 62
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget-object v1, p0, Lcom/apple/android/music/library2/U;->b:Landroidx/lifecycle/d0;

    .line 66
    .line 67
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 72
    .line 73
    new-instance v2, Lcom/apple/android/music/library2/U$a;

    .line 74
    .line 75
    const-string v7, "canLoadContent()Z"

    .line 76
    .line 77
    const/4 v8, 0x0

    .line 78
    const/4 v3, 0x0

    .line 79
    const-class v5, Lcom/apple/android/music/library2/U;

    .line 80
    .line 81
    const-string v6, "canLoadContent"

    .line 82
    .line 83
    move-object v4, p0

    .line 84
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 85
    .line 86
    .line 87
    invoke-direct {p1, p2, v1, v2, v0}, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/viewmodel/c;Loi/a;Loi/a;)V

    .line 88
    .line 89
    .line 90
    iget-object p0, v4, Lcom/apple/android/music/library2/U;->a:Lq8/J4;

    .line 91
    .line 92
    const-string p2, "binding"

    .line 93
    .line 94
    if-eqz p0, :cond_3

    .line 95
    .line 96
    iget-object p0, p0, Lq8/J4;->Y:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 97
    .line 98
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 102
    .line 103
    .line 104
    iget-object p0, v4, Lcom/apple/android/music/library2/U;->a:Lq8/J4;

    .line 105
    .line 106
    if-eqz p0, :cond_2

    .line 107
    .line 108
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 109
    .line 110
    const-string p1, "getRoot(...)"

    .line 111
    .line 112
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    return-object p0

    .line 116
    :cond_2
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw p3

    .line 120
    :cond_3
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw p3
.end method

.method public final onDestroyView()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/library2/U;->a:Lq8/J4;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lq8/J4;->Y:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->z0()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const-string p0, "binding"

    .line 15
    .line 16
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    throw p0
.end method
