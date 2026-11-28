.class public final Lcom/apple/android/music/common/I;
.super Landroidx/fragment/app/o;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/common/I;",
        "Landroidx/fragment/app/o;",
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
.field public static final synthetic c:I


# instance fields
.field public a:Lq8/S3;

.field public final b:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/o;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LN5/B;

    .line 5
    .line 6
    const/4 v1, 0x5

    .line 7
    invoke-direct {v0, p0, v1}, LN5/B;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 11
    .line 12
    new-instance v2, Lcom/apple/android/music/common/I$a;

    .line 13
    .line 14
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/I$a;-><init>(LN5/B;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 22
    .line 23
    const-class v2, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v2, Lcom/apple/android/music/common/I$b;

    .line 30
    .line 31
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/I$b;-><init>(Lai/k;)V

    .line 32
    .line 33
    .line 34
    new-instance v3, Lcom/apple/android/music/common/I$c;

    .line 35
    .line 36
    invoke-direct {v3, v0}, Lcom/apple/android/music/common/I$c;-><init>(Lai/k;)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/common/I$d;

    .line 40
    .line 41
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/common/I$d;-><init>(Lcom/apple/android/music/common/I;Lai/k;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/common/I;->b:Landroidx/lifecycle/d0;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/I;->b:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final e1(ILcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/I;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getAllReactions()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p2, p0}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/I;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getReactionList()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    add-int/lit8 p1, p1, -0x1

    .line 24
    .line 25
    invoke-static {p1, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Ljava/lang/String;

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/common/I;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getReactionToListMap()Ljava/util/Map;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/common/I;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getReactionToListMap()Ljava/util/Map;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p2, p0}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Lq8/S3;->Y:I

    .line 7
    .line 8
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 9
    .line 10
    const v0, 0x7f0d021e

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/ViewDataBinding;->w(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lq8/S3;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/music/common/I;->a:Lq8/S3;

    .line 21
    .line 22
    new-instance p1, Lcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    const-string p3, "requireActivity(...)"

    .line 29
    .line 30
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/common/I;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    invoke-direct {p1, p2, p3}, Lcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;)V

    .line 38
    .line 39
    .line 40
    iget-object p2, p0, Lcom/apple/android/music/common/I;->a:Lq8/S3;

    .line 41
    .line 42
    const/4 p3, 0x0

    .line 43
    const-string v0, "binding"

    .line 44
    .line 45
    if-eqz p2, :cond_3

    .line 46
    .line 47
    iget-object p2, p2, Lq8/S3;->X:Lcom/airbnb/epoxy/EpoxyRecyclerView;

    .line 48
    .line 49
    invoke-virtual {p2, p1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    if-eqz p2, :cond_0

    .line 57
    .line 58
    const-string v1, "position"

    .line 59
    .line 60
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    move-object p2, p3

    .line 70
    :goto_0
    if-eqz p2, :cond_1

    .line 71
    .line 72
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/common/I;->e1(ILcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;)V

    .line 77
    .line 78
    .line 79
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/I;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p2}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getCollabPageLiveData()Landroidx/lifecycle/H;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    new-instance v2, LY9/g;

    .line 92
    .line 93
    const/4 v3, 0x2

    .line 94
    invoke-direct {v2, p0, v3, p1}, LY9/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    new-instance p1, Lcom/apple/android/music/common/ReactionsFragment$sam$androidx_lifecycle_Observer$0;

    .line 98
    .line 99
    invoke-direct {p1, v2}, Lcom/apple/android/music/common/ReactionsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2, v1, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 103
    .line 104
    .line 105
    iget-object p0, p0, Lcom/apple/android/music/common/I;->a:Lq8/S3;

    .line 106
    .line 107
    if-eqz p0, :cond_2

    .line 108
    .line 109
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 110
    .line 111
    const-string p1, "getRoot(...)"

    .line 112
    .line 113
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    return-object p0

    .line 117
    :cond_2
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p3

    .line 121
    :cond_3
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p3
.end method
