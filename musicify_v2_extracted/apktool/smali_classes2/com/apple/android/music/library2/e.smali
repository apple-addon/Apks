.class public final Lcom/apple/android/music/library2/e;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/library2/e;",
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


# static fields
.field public static final synthetic e:I


# instance fields
.field public a:Lq8/D4;

.field public final b:Landroidx/lifecycle/d0;

.field public c:Lcom/apple/android/music/library2/LibraryEditEpoxyController;

.field public d:Lcom/apple/android/music/commerce/fragments/q;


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
    const-class v1, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/apple/android/music/library2/e$a;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/apple/android/music/library2/e$a;-><init>(Lcom/apple/android/music/library2/e;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Lcom/apple/android/music/library2/e$b;

    .line 18
    .line 19
    invoke-direct {v2, p0}, Lcom/apple/android/music/library2/e$b;-><init>(Lcom/apple/android/music/library2/e;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Lcom/apple/android/music/library2/e$c;

    .line 23
    .line 24
    invoke-direct {v3, p0}, Lcom/apple/android/music/library2/e$c;-><init>(Lcom/apple/android/music/library2/e;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/library2/e;->b:Landroidx/lifecycle/d0;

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
    iget-object p0, p0, Lcom/apple/android/music/library2/e;->a:Lq8/D4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "libraryEditRecycler"

    .line 6
    .line 7
    iget-object p0, p0, Lq8/D4;->Y:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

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

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/apple/android/music/commerce/fragments/q;

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/commerce/fragments/q;-><init>(Landroidx/fragment/app/o;I)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/library2/e;->d:Lcom/apple/android/music/commerce/fragments/q;

    .line 11
    .line 12
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 8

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
    const v0, 0x7f0d0244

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
    check-cast p1, Lq8/D4;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/library2/e;->a:Lq8/D4;

    .line 22
    .line 23
    new-instance v3, Lcom/apple/android/music/library2/LibraryEditEpoxyController;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string p2, "requireContext(...)"

    .line 30
    .line 31
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/library2/e;->r1()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-direct {v3, p1, p2}, Lcom/apple/android/music/library2/LibraryEditEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/library2/LibraryViewModel;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/apple/android/music/library2/e;->a:Lq8/D4;

    .line 42
    .line 43
    const/4 p2, 0x0

    .line 44
    const-string p3, "binding"

    .line 45
    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    iget-object p1, p1, Lq8/D4;->Y:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 49
    .line 50
    invoke-virtual {p1, v3}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/apple/android/music/library2/e;->a:Lq8/D4;

    .line 54
    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    const/4 v0, 0x3

    .line 58
    invoke-static {v0, v1}, Landroidx/recyclerview/widget/p$d;->n(II)I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    new-instance v7, Ljava/util/ArrayList;

    .line 63
    .line 64
    const/4 v0, 0x1

    .line 65
    invoke-direct {v7, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 66
    .line 67
    .line 68
    const-class v6, Lcom/apple/android/music/k0;

    .line 69
    .line 70
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    new-instance v2, Lcom/airbnb/epoxy/F;

    .line 74
    .line 75
    iget-object v4, p1, Lq8/D4;->Y:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 76
    .line 77
    invoke-direct/range {v2 .. v7}, Lcom/airbnb/epoxy/F;-><init>(Lcom/airbnb/epoxy/r;Landroidx/recyclerview/widget/RecyclerView;ILjava/lang/Class;Ljava/util/ArrayList;)V

    .line 78
    .line 79
    .line 80
    new-instance p1, Lcom/apple/android/music/library2/d;

    .line 81
    .line 82
    invoke-direct {p1, p0, v3}, Lcom/apple/android/music/library2/d;-><init>(Lcom/apple/android/music/library2/e;Lcom/apple/android/music/library2/LibraryEditEpoxyController;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, p1}, Lcom/airbnb/epoxy/F;->a(Lde/f;)Landroidx/recyclerview/widget/p;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {v3, p1}, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->setItemTouchHelper(Landroidx/recyclerview/widget/p;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/apple/android/music/library2/e;->r1()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {v3, p1}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    iput-object v3, p0, Lcom/apple/android/music/library2/e;->c:Lcom/apple/android/music/library2/LibraryEditEpoxyController;

    .line 108
    .line 109
    iget-object p0, p0, Lcom/apple/android/music/library2/e;->a:Lq8/D4;

    .line 110
    .line 111
    if-eqz p0, :cond_0

    .line 112
    .line 113
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 114
    .line 115
    const-string p1, "getRoot(...)"

    .line 116
    .line 117
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    return-object p0

    .line 121
    :cond_0
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p2

    .line 125
    :cond_1
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p2

    .line 129
    :cond_2
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw p2
.end method

.method public final onDestroyView()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/library2/e;->a:Lq8/D4;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lq8/D4;->Y:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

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

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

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
    iget-object p1, p0, Lcom/apple/android/music/library2/e;->d:Lcom/apple/android/music/commerce/fragments/q;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/library2/e;->r1()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p2}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p2, p0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final r1()Lcom/apple/android/music/library2/LibraryViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/e;->b:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 8
    .line 9
    return-object p0
.end method
