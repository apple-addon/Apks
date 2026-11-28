.class public final Lcom/apple/android/music/common/actionsheet/M;
.super Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/M$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/M;",
        "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;",
        "<init>",
        "()V",
        "a",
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
.field public static final synthetic M:I


# instance fields
.field public H:Lq8/k;

.field public final L:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/common/actionsheet/M$b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/actionsheet/M$b;-><init>(Lcom/apple/android/music/common/actionsheet/M;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/common/actionsheet/M$c;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/actionsheet/M$c;-><init>(Lcom/apple/android/music/common/actionsheet/M$b;)V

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
    const-class v2, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/common/actionsheet/M$d;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/actionsheet/M$d;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/common/actionsheet/M$e;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/common/actionsheet/M$e;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/common/actionsheet/M$f;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/common/actionsheet/M$f;-><init>(Lcom/apple/android/music/common/actionsheet/M;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/M;->L:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final e1()Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/M;->L:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/M;->e1()Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p3, v0}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->parseArguments(Landroid/os/Bundle;)V

    .line 15
    .line 16
    .line 17
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 18
    .line 19
    const v0, 0x7f0d0022

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lq8/k;

    .line 28
    .line 29
    new-instance p2, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    const-string v0, "requireContext(...)"

    .line 36
    .line 37
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/M;->e1()Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-direct {p2, p3, v0}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/apple/android/music/common/actionsheet/M$a;->a()Lhi/a;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    const/4 v0, 0x0

    .line 52
    new-array v0, v0, [Lcom/apple/android/music/common/actionsheet/M$a;

    .line 53
    .line 54
    invoke-interface {p3, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    check-cast p3, [Lcom/apple/android/music/common/actionsheet/M$a;

    .line 59
    .line 60
    invoke-virtual {p2, p3}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object p3, p1, Lq8/k;->X:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 64
    .line 65
    invoke-virtual {p3, p2}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/M;->H:Lq8/k;

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/M;->e1()Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->getEventsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/fragment/j;

    .line 83
    .line 84
    const/4 v0, 0x2

    .line 85
    invoke-direct {p3, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/j;-><init>(Ljava/lang/Object;I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, p2, p3}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 89
    .line 90
    .line 91
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/M;->H:Lq8/k;

    .line 92
    .line 93
    if-eqz p0, :cond_0

    .line 94
    .line 95
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 96
    .line 97
    return-object p0

    .line 98
    :cond_0
    const/4 p0, 0x0

    .line 99
    return-object p0
.end method

.method public final onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/M;->H:Lq8/k;

    .line 6
    .line 7
    return-void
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
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/M;->H:Lq8/k;

    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p1, Lq8/k;->X:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object p1, p2

    .line 18
    :goto_0
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string v0, "getViewLifecycleOwner(...)"

    .line 25
    .line 26
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-static {p1, p0, p2, v0, v0}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->b(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;ZZ)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method
