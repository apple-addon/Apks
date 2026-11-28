.class public final Lcom/apple/android/music/common/actionsheet/U;
.super Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/U$a;,
        Lcom/apple/android/music/common/actionsheet/U$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/U;",
        "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;",
        "<init>",
        "()V",
        "b",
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


# instance fields
.field public H:Z

.field public L:Lcom/apple/android/music/common/actionsheet/U$a;

.field public M:Landroid/support/v4/media/session/MediaControllerCompat;

.field public Q:Lq8/u5;

.field public T:Lcom/apple/android/music/model/CollectionItemView;

.field public U:Ljava/lang/String;

.field public final V:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v0, 0x2

    .line 10
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const/16 v0, 0x1b

    .line 15
    .line 16
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    const/16 v0, 0x1e

    .line 21
    .line 22
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    const/16 v0, 0x24

    .line 27
    .line 28
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    const/16 v0, 0x21

    .line 33
    .line 34
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    filled-new-array/range {v1 .. v6}, [Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/U;->V:Ljava/util/List;

    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const-string v1, "BUNDLE_KEY_ITEM"

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object p1, v0

    .line 19
    :goto_0
    instance-of v1, p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    move-object v0, p1

    .line 24
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 25
    .line 26
    :cond_1
    if-eqz v0, :cond_3

    .line 27
    .line 28
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/U;->T:Lcom/apple/android/music/model/CollectionItemView;

    .line 29
    .line 30
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/U;->V:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    iput-boolean p1, p0, Lcom/apple/android/music/common/actionsheet/U;->H:Z

    .line 45
    .line 46
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    const-string v0, "BUNDLE_KEY_TITLE"

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/U;->U:Ljava/lang/String;

    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 64
    .line 65
    const-string p1, "You must pass in a title for this fragment through the arguments Bundle!"

    .line 66
    .line 67
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 72
    .line 73
    const-string p1, "You must pass in a CollectionItemView to share through the arguments Bundle of this fragment!"

    .line 74
    .line 75
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 5

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p3, Lcom/apple/android/music/common/actionsheet/V;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/U;->U:Ljava/lang/String;

    .line 13
    .line 14
    const-string v2, "shareSheetTitle"

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    if-eqz v1, :cond_6

    .line 18
    .line 19
    invoke-direct {p3, v0, v1, v3}, Lcom/apple/android/music/common/actionsheet/V;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/util/HashSet;)V

    .line 20
    .line 21
    .line 22
    new-instance v0, Lcom/apple/android/music/common/actionsheet/U$b;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/U;->T:Lcom/apple/android/music/model/CollectionItemView;

    .line 25
    .line 26
    if-eqz v1, :cond_5

    .line 27
    .line 28
    iget-object v4, p0, Lcom/apple/android/music/common/actionsheet/U;->U:Ljava/lang/String;

    .line 29
    .line 30
    if-eqz v4, :cond_4

    .line 31
    .line 32
    invoke-direct {v0, v1, p0, v4}, Lcom/apple/android/music/common/actionsheet/U$b;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/actionsheet/U;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v1, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const-string v4, "requireActivity(...)"

    .line 42
    .line 43
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {v1, v2, v0}, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/R0;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, p3}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 53
    .line 54
    const v0, 0x7f0d025d

    .line 55
    .line 56
    .line 57
    const/4 v2, 0x0

    .line 58
    invoke-static {p1, v0, p2, v2, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Lq8/u5;

    .line 63
    .line 64
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/U;->Q:Lq8/u5;

    .line 65
    .line 66
    const-string p2, "binding"

    .line 67
    .line 68
    if-eqz p1, :cond_3

    .line 69
    .line 70
    new-instance p3, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 71
    .line 72
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 73
    .line 74
    .line 75
    const/4 v0, 0x1

    .line 76
    invoke-direct {p3, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p1, Lq8/u5;->Y:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 80
    .line 81
    invoke-virtual {p1, p3}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 82
    .line 83
    .line 84
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/U;->Q:Lq8/u5;

    .line 85
    .line 86
    if-eqz p1, :cond_2

    .line 87
    .line 88
    iget-object p1, p1, Lq8/u5;->Y:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 89
    .line 90
    invoke-virtual {p1, v1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/U;->Q:Lq8/u5;

    .line 94
    .line 95
    if-eqz p1, :cond_1

    .line 96
    .line 97
    iget-object p1, p1, Lq8/u5;->Y:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 98
    .line 99
    const-string p3, "actionSheetList"

    .line 100
    .line 101
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 105
    .line 106
    .line 107
    move-result-object p3

    .line 108
    const-string v0, "getViewLifecycleOwner(...)"

    .line 109
    .line 110
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const/4 v0, 0x4

    .line 114
    invoke-static {p1, p3, v3, v2, v0}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;ZI)V

    .line 115
    .line 116
    .line 117
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/U;->Q:Lq8/u5;

    .line 118
    .line 119
    if-eqz p0, :cond_0

    .line 120
    .line 121
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 122
    .line 123
    return-object p0

    .line 124
    :cond_0
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw v3

    .line 128
    :cond_1
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw v3

    .line 132
    :cond_2
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    throw v3

    .line 136
    :cond_3
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw v3

    .line 140
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw v3

    .line 144
    :cond_5
    const-string p0, "itemToShare"

    .line 145
    .line 146
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    throw v3

    .line 150
    :cond_6
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    throw v3
.end method

.method public final onDestroyView()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/U;->Q:Lq8/u5;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lq8/u5;->Y:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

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

.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 2

    .line 1
    const-string v0, "dialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/apple/android/music/common/actionsheet/U;->H:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/U;->L:Lcom/apple/android/music/common/actionsheet/U$a;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/U;->M:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v0}, Landroid/support/v4/media/session/MediaControllerCompat;->e(Landroid/support/v4/media/session/MediaControllerCompat$a;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onDismiss(Landroid/content/DialogInterface;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final onStart()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/DialogFragment;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/common/actionsheet/U;->H:Z

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "null cannot be cast to non-null type android.app.Activity"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v0, Landroid/app/Activity;

    .line 18
    .line 19
    invoke-static {v0}, Landroid/support/v4/media/session/MediaControllerCompat;->a(Landroid/app/Activity;)Landroid/support/v4/media/session/MediaControllerCompat;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/U;->M:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/android/music/common/actionsheet/U$a;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/U;->T:Lcom/apple/android/music/model/CollectionItemView;

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-direct {v0, v1, p0}, Lcom/apple/android/music/common/actionsheet/U$a;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/actionsheet/U;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/U;->L:Lcom/apple/android/music/common/actionsheet/U$a;

    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/U;->M:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/support/v4/media/session/MediaControllerCompat;->b()Landroid/support/v4/media/MediaMetadataCompat;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/U;->L:Lcom/apple/android/music/common/actionsheet/U$a;

    .line 47
    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/U;->M:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 51
    .line 52
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/support/v4/media/session/MediaControllerCompat;->b()Landroid/support/v4/media/MediaMetadataCompat;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const-string v2, "getMetadata(...)"

    .line 60
    .line 61
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/actionsheet/U$a;->a(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 65
    .line 66
    .line 67
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/U;->L:Lcom/apple/android/music/common/actionsheet/U$a;

    .line 68
    .line 69
    if-eqz v0, :cond_1

    .line 70
    .line 71
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/U;->M:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 72
    .line 73
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Landroid/support/v4/media/session/MediaControllerCompat;->c()Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 77
    .line 78
    .line 79
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/U;->M:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 80
    .line 81
    if-eqz v0, :cond_3

    .line 82
    .line 83
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/U;->L:Lcom/apple/android/music/common/actionsheet/U$a;

    .line 84
    .line 85
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    new-instance v1, Landroid/os/Handler;

    .line 89
    .line 90
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, p0, v1}, Landroid/support/v4/media/session/MediaControllerCompat;->d(Landroid/support/v4/media/session/MediaControllerCompat$a;Landroid/os/Handler;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_2
    const-string p0, "itemToShare"

    .line 102
    .line 103
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const/4 p0, 0x0

    .line 107
    throw p0

    .line 108
    :cond_3
    return-void
.end method
