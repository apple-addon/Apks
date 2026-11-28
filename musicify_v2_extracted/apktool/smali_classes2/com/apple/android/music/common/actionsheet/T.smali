.class public final Lcom/apple/android/music/common/actionsheet/T;
.super Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/T$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/T;",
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
.field public final H:Landroidx/lifecycle/d0;

.field public L:Lcom/apple/android/music/common/actionsheet/T$b;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LUa/N;

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    invoke-direct {v0, v1}, LUa/N;-><init>(I)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 11
    .line 12
    const-class v2, Lcom/apple/android/music/search/SearchViewModel;

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Lcom/apple/android/music/common/actionsheet/T$c;

    .line 19
    .line 20
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/actionsheet/T$c;-><init>(Lcom/apple/android/music/common/actionsheet/T;)V

    .line 21
    .line 22
    .line 23
    new-instance v3, Lcom/apple/android/music/common/actionsheet/T$d;

    .line 24
    .line 25
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/actionsheet/T$d;-><init>(Lcom/apple/android/music/common/actionsheet/T;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0, v1, v2, v3, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/T;->H:Landroidx/lifecycle/d0;

    .line 33
    .line 34
    new-instance v0, Lcom/apple/android/music/common/actionsheet/T$b;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/actionsheet/T$b;-><init>(Lcom/apple/android/music/common/actionsheet/T;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/T;->L:Lcom/apple/android/music/common/actionsheet/T$b;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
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
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 7
    .line 8
    const v0, 0x7f0d0022

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string p2, "inflate(...)"

    .line 17
    .line 18
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    check-cast p1, Lq8/k;

    .line 22
    .line 23
    iget-object p2, p1, Lq8/k;->X:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 24
    .line 25
    const-string p3, "actionSheetList"

    .line 26
    .line 27
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object p3, p0, Lcom/apple/android/music/common/actionsheet/T;->H:Landroidx/lifecycle/d0;

    .line 31
    .line 32
    invoke-virtual {p3}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/apple/android/music/search/SearchViewModel;

    .line 37
    .line 38
    iget-object v0, v0, Lcom/apple/android/music/search/SearchViewModel;->citations:[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 39
    .line 40
    new-instance v0, Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;

    .line 41
    .line 42
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/T;->L:Lcom/apple/android/music/common/actionsheet/T$b;

    .line 43
    .line 44
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;-><init>(Lcom/apple/android/music/common/actionsheet/T$a;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, v0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p3}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Lcom/apple/android/music/search/SearchViewModel;

    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->citations:[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 57
    .line 58
    invoke-virtual {v0, p0}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 62
    .line 63
    const-string p1, "getRoot(...)"

    .line 64
    .line 65
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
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
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/T;->L:Lcom/apple/android/music/common/actionsheet/T$b;

    .line 6
    .line 7
    return-void
.end method
