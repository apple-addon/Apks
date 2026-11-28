.class public Lcom/apple/android/music/common/activity/PlayerActivity;
.super Lcom/apple/android/music/common/activity/BaseActivity;
.source "MusicApp"

# interfaces
.implements Lia/a$a;
.implements Lia/a$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/activity/PlayerActivity$m;,
        Lcom/apple/android/music/common/activity/PlayerActivity$l;,
        Lcom/apple/android/music/common/activity/PlayerActivity$k;,
        Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;,
        Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;


# instance fields
.field public S0:Lcom/apple/android/music/common/activity/PlayerActivity$m;

.field public T0:Z

.field public U0:I

.field public V0:I

.field public final W0:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final X0:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final Y0:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior<",
            "Landroid/widget/FrameLayout;",
            ">;"
        }
    .end annotation
.end field

.field public a1:LKh/b$a;

.field public b1:LHh/i;

.field public final c1:LAh/a;

.field public d1:Landroid/widget/FrameLayout;

.field public e1:Lcom/apple/android/music/common/activity/PlayerActivity$l;

.field public f1:Lcom/apple/android/music/common/activity/PlayerActivity$k;

.field public g1:Z

.field public h1:Landroid/os/Handler;

.field public final i1:Lcom/apple/android/music/common/activity/PlayerActivity$c;

.field public j1:Lcom/apple/android/music/commerce/fragments/b;

.field public final k1:Lcom/apple/android/music/common/activity/PlayerActivity$d;

.field public l1:Z

.field public m1:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

.field public n1:Ljava/lang/Integer;

.field public o1:Ljava/util/HashSet;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->W0:Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 12
    .line 13
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->X0:Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Y0:Landroidx/lifecycle/MutableLiveData;

    .line 24
    .line 25
    new-instance v0, LAh/a;

    .line 26
    .line 27
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->c1:LAh/a;

    .line 31
    .line 32
    new-instance v0, Lcom/apple/android/music/common/activity/PlayerActivity$c;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/activity/PlayerActivity$c;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->i1:Lcom/apple/android/music/common/activity/PlayerActivity$c;

    .line 38
    .line 39
    new-instance v0, Lcom/apple/android/music/common/activity/PlayerActivity$d;

    .line 40
    .line 41
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/activity/PlayerActivity$d;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->k1:Lcom/apple/android/music/common/activity/PlayerActivity$d;

    .line 45
    .line 46
    new-instance v0, Ljava/util/HashSet;

    .line 47
    .line 48
    const/4 v1, 0x2

    .line 49
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const/4 v2, 0x3

    .line 54
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    const/4 v3, 0x4

    .line 59
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    const/4 v4, 0x7

    .line 64
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    const/4 v5, 0x6

    .line 69
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    filled-new-array {v1, v2, v3, v4, v5}, [Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 82
    .line 83
    .line 84
    iput-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->o1:Ljava/util/HashSet;

    .line 85
    .line 86
    return-void
.end method

.method public static Y0(Lcom/apple/android/music/common/activity/PlayerActivity;Landroid/content/Intent;)V
    .locals 8

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    :goto_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    sget-object v1, Lcom/apple/android/music/utils/G;->f:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 31
    .line 32
    move-object v6, v1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move-object v6, v0

    .line 35
    :goto_1
    if-eqz v6, :cond_2

    .line 36
    .line 37
    sget-object v1, Lcom/apple/android/music/utils/G;->f:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string v1, "page_type"

    .line 43
    .line 44
    invoke-virtual {p1, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v2, "*/lyrics/*"

    .line 49
    .line 50
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    sget-object v1, Lcom/apple/android/music/utils/G;->w:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p1, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-interface {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->getMediaBrowser()LJ4/x;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    const-string p1, "mediaBrowser"

    .line 67
    .line 68
    invoke-static {v5, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    new-instance v2, Lcom/apple/android/music/utils/o0;

    .line 82
    .line 83
    const/4 v7, 0x0

    .line 84
    move-object v3, p0

    .line 85
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/utils/o0;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;Ljava/lang/String;LJ4/x;Lcom/apple/android/music/model/CollectionItemView;Lkotlin/coroutines/Continuation;)V

    .line 86
    .line 87
    .line 88
    const/4 p0, 0x3

    .line 89
    invoke-static {p1, v0, v0, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    new-instance p1, LI/f1;

    .line 94
    .line 95
    const/4 v0, 0x3

    .line 96
    invoke-direct {p1, v0}, LI/f1;-><init>(I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, p1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 100
    .line 101
    .line 102
    :cond_2
    return-void
.end method

.method public static b1(I)I
    .locals 4

    .line 1
    invoke-static {p0}, Ljava/lang/Math;->abs(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    shr-int/lit8 v0, p0, 0x18

    .line 6
    .line 7
    and-int/lit16 v0, v0, 0xff

    .line 8
    .line 9
    shr-int/lit8 v1, p0, 0x10

    .line 10
    .line 11
    and-int/lit16 v1, v1, 0xff

    .line 12
    .line 13
    shr-int/lit8 v2, p0, 0x8

    .line 14
    .line 15
    and-int/lit16 v2, v2, 0xff

    .line 16
    .line 17
    and-int/lit16 p0, p0, 0xff

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/16 v3, 0x8

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    move v3, v0

    .line 26
    :goto_0
    if-eqz v1, :cond_1

    .line 27
    .line 28
    shl-int/2addr v1, v3

    .line 29
    or-int/2addr v0, v1

    .line 30
    add-int/lit8 v3, v3, 0x8

    .line 31
    .line 32
    :cond_1
    if-eqz v2, :cond_2

    .line 33
    .line 34
    shl-int v1, v2, v3

    .line 35
    .line 36
    or-int/2addr v0, v1

    .line 37
    add-int/lit8 v3, v3, 0x8

    .line 38
    .line 39
    :cond_2
    if-eqz p0, :cond_3

    .line 40
    .line 41
    shl-int/2addr p0, v3

    .line 42
    or-int/2addr p0, v0

    .line 43
    return p0

    .line 44
    :cond_3
    return v0
.end method


# virtual methods
.method public E0()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, LJ4/N0;

    .line 12
    .line 13
    const/4 v2, 0x7

    .line 14
    invoke-direct {v1, p0, v2}, LJ4/N0;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    sget-object v2, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 18
    .line 19
    invoke-static {v0, v1}, Lx2/E$d;->m(Landroid/view/View;Lx2/q;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const v0, 0x7f0a00d2

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/google/android/material/appbar/AppBarLayout;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    instance-of v1, v1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;

    .line 46
    .line 47
    new-instance v1, Lcom/apple/android/music/common/activity/PlayerActivity$g;

    .line 48
    .line 49
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/activity/PlayerActivity$g;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;->b(Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void
.end method

.method public L0()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->L0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-string v3, "factory"

    .line 17
    .line 18
    invoke-static {v1, v3, v0, v1, v2}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-class v1, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 23
    .line 24
    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    const-string v3, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 35
    .line 36
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v0, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 45
    .line 46
    iput-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->m1:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 50
    .line 51
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 52
    .line 53
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0
.end method

.method public final W0(Z)Z
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->W0(Z)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const v0, 0x7f0a08c5

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->D(I)Landroidx/fragment/app/o;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    instance-of v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->m1()Landroidx/fragment/app/o;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    instance-of v0, p0, Lcom/apple/android/music/player/fragment/m;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    check-cast p0, Lcom/apple/android/music/player/fragment/m;

    .line 39
    .line 40
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/ChromecastHelper;->isChromecastEnabled()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/m;->I1(Z)V

    .line 45
    .line 46
    .line 47
    return p1

    .line 48
    :cond_0
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    new-instance p0, Ljava/lang/ClassCastException;

    .line 52
    .line 53
    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 57
    .line 58
    .line 59
    :cond_1
    return p1
.end method

.method public final Z0()Lcom/apple/android/music/player/fragment/PlayerMainFragment;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_3

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    iget-boolean v0, p0, Landroidx/fragment/app/G;->I:Z

    .line 23
    .line 24
    if-nez v0, :cond_3

    .line 25
    .line 26
    const v0, 0x7f0a08c5

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->D(I)Landroidx/fragment/app/o;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 34
    .line 35
    if-nez v2, :cond_1

    .line 36
    .line 37
    sget-object v2, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 38
    .line 39
    new-instance v2, Landroid/os/Bundle;

    .line 40
    .line 41
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 42
    .line 43
    .line 44
    new-instance v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 45
    .line 46
    invoke-direct {v3}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3, v2}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 50
    .line 51
    .line 52
    move-object v2, v3

    .line 53
    :cond_1
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isAdded()Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-nez v3, :cond_2

    .line 58
    .line 59
    new-instance v3, Landroidx/fragment/app/a;

    .line 60
    .line 61
    invoke-direct {v3, p0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3, v0, v2, v1}, Landroidx/fragment/app/S;->e(ILandroidx/fragment/app/o;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const/4 v0, 0x1

    .line 68
    invoke-virtual {v3, v0}, Landroidx/fragment/app/a;->h(Z)I

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Landroidx/fragment/app/G;->B()V

    .line 72
    .line 73
    .line 74
    :cond_2
    return-object v2

    .line 75
    :cond_3
    return-object v1
.end method

.method public final varargs a1([Z)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->K(Z)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 10
    .line 11
    iget v2, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 12
    .line 13
    array-length v3, p1

    .line 14
    if-lez v3, :cond_0

    .line 15
    .line 16
    aget-boolean p1, p1, v1

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x3

    .line 22
    if-ne v2, p1, :cond_1

    .line 23
    .line 24
    :goto_0
    const/4 p0, 0x4

    .line 25
    invoke-virtual {v0, p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->g1()V

    .line 31
    .line 32
    .line 33
    :cond_2
    return v1
.end method

.method public final varargs c1([Z)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->g1:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 5
    .line 6
    if-eqz v1, :cond_3

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->K(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 12
    .line 13
    iget v2, v1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 14
    .line 15
    array-length v3, p1

    .line 16
    if-lez v3, :cond_0

    .line 17
    .line 18
    aget-boolean p1, p1, v0

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x4

    .line 24
    if-eq v2, p1, :cond_1

    .line 25
    .line 26
    const/4 p1, 0x2

    .line 27
    if-ne v2, p1, :cond_2

    .line 28
    .line 29
    :cond_1
    :goto_0
    const/4 p1, 0x3

    .line 30
    invoke-virtual {v1, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 31
    .line 32
    .line 33
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->g1()V

    .line 34
    .line 35
    .line 36
    :cond_3
    return-void
.end method

.method public final d1()LN8/e;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0a08c5

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->D(I)Landroidx/fragment/app/o;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 17
    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    iget p0, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 21
    .line 22
    const/4 v1, 0x3

    .line 23
    if-ne p0, v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->m1()Landroidx/fragment/app/o;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    instance-of v0, p0, Lcom/apple/android/music/player/fragment/m;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    check-cast p0, Lcom/apple/android/music/player/fragment/m;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->q1()LN8/e;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_0
    const/4 p0, 0x0

    .line 43
    return-object p0
.end method

.method public e0()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    if-ne v0, v2, :cond_0

    .line 13
    .line 14
    move v0, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-array v0, v1, [Z

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/PlayerActivity;->a1([Z)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    if-nez v0, :cond_1

    .line 23
    .line 24
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->e0()Z

    .line 25
    .line 26
    .line 27
    return v1

    .line 28
    :cond_1
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method public final e1()Landroid/widget/FrameLayout;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->d1:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0a08c5

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/FrameLayout;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->d1:Landroid/widget/FrameLayout;

    .line 15
    .line 16
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->d1:Landroid/widget/FrameLayout;

    .line 17
    .line 18
    return-object p0
.end method

.method public final f0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final f1(Lcom/apple/android/music/playback/model/MediaPlayerException;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const v1, 0x7f140850

    .line 16
    .line 17
    .line 18
    const v2, 0x7f140851

    .line 19
    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    const/4 v4, 0x0

    .line 23
    if-eq v0, v3, :cond_1d

    .line 24
    .line 25
    const/4 v5, 0x2

    .line 26
    if-eq v0, v5, :cond_19

    .line 27
    .line 28
    const/4 v6, 0x3

    .line 29
    if-eq v0, v6, :cond_6

    .line 30
    .line 31
    const/4 v5, 0x5

    .line 32
    if-eq v0, v5, :cond_5

    .line 33
    .line 34
    const/4 v3, 0x6

    .line 35
    if-eq v0, v3, :cond_2

    .line 36
    .line 37
    const/16 v3, 0x8

    .line 38
    .line 39
    if-eq v0, v3, :cond_1

    .line 40
    .line 41
    const/16 v3, 0xe

    .line 42
    .line 43
    if-eq v0, v3, :cond_0

    .line 44
    .line 45
    goto/16 :goto_9

    .line 46
    .line 47
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    instance-of p1, p1, Lcom/apple/android/music/playback/util/FailedActionException;

    .line 52
    .line 53
    if-eqz p1, :cond_20

    .line 54
    .line 55
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 56
    .line 57
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 73
    .line 74
    .line 75
    invoke-static {v4}, Lja/u0;->m(Ljava/util/ArrayList;)V

    .line 76
    .line 77
    .line 78
    const/4 p1, 0x0

    .line 79
    new-array p1, p1, [Z

    .line 80
    .line 81
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->a1([Z)Z

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_1
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 86
    .line 87
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 88
    .line 89
    .line 90
    const v0, 0x7f140457

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 98
    .line 99
    const v0, 0x7f140451

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_2
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    check-cast v0, Lmb/b;

    .line 117
    .line 118
    invoke-virtual {v0, p0}, Lmb/b;->h(Landroid/content/Context;)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_4

    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getExtraParams()Ljava/util/Map;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-eqz v0, :cond_3

    .line 129
    .line 130
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getExtraParams()Ljava/util/Map;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    const-string v0, "itemId"

    .line 135
    .line 136
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    check-cast p1, Ljava/lang/String;

    .line 141
    .line 142
    const-string v0, "adamId"

    .line 143
    .line 144
    invoke-static {v0, p1}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    goto :goto_0

    .line 149
    :cond_3
    move-object p1, v4

    .line 150
    :goto_0
    new-instance v0, Lcom/apple/android/music/utils/K0;

    .line 151
    .line 152
    const-string v1, "korAgeVerificationUrl"

    .line 153
    .line 154
    invoke-direct {v0, v1}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    const-string v1, ""

    .line 158
    .line 159
    iput-object v1, v0, Lcom/apple/android/music/utils/K0;->c:Ljava/lang/String;

    .line 160
    .line 161
    iput-object v1, v0, Lcom/apple/android/music/utils/K0;->b:Ljava/lang/String;

    .line 162
    .line 163
    iput-object p1, v0, Lcom/apple/android/music/utils/K0;->d:Ljava/util/HashMap;

    .line 164
    .line 165
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_4
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 170
    .line 171
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 172
    .line 173
    .line 174
    const v0, 0x7f140458

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 182
    .line 183
    const v0, 0x7f140452

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 193
    .line 194
    .line 195
    :goto_1
    invoke-static {v4}, Lja/u0;->m(Ljava/util/ArrayList;)V

    .line 196
    .line 197
    .line 198
    return-void

    .line 199
    :cond_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    check-cast p1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;

    .line 204
    .line 205
    invoke-virtual {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;->getMessage()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    new-instance v1, Ljava/util/ArrayList;

    .line 210
    .line 211
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 212
    .line 213
    .line 214
    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 215
    .line 216
    const v3, 0x7f1407a7

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    invoke-direct {v2, v3, v4}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 224
    .line 225
    .line 226
    invoke-static {v1, v2}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    const v2, 0x7f1402f6

    .line 231
    .line 232
    .line 233
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    iput-object v2, v1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 238
    .line 239
    iput-object v0, v1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 240
    .line 241
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/activity/PlayerActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 242
    .line 243
    .line 244
    invoke-static {p1}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 245
    .line 246
    .line 247
    invoke-static {v4}, Lja/u0;->m(Ljava/util/ArrayList;)V

    .line 248
    .line 249
    .line 250
    return-void

    .line 251
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    instance-of v0, v0, Lcom/apple/android/music/playback/model/EmptyPlaybackQueueException;

    .line 256
    .line 257
    if-eqz v0, :cond_7

    .line 258
    .line 259
    invoke-static {}, Lja/L0;->d()Z

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    if-nez v0, :cond_7

    .line 264
    .line 265
    sget-object p1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 266
    .line 267
    sget-object p1, Lcom/apple/android/music/utils/i$b;->PLAY:Lcom/apple/android/music/utils/i$b;

    .line 268
    .line 269
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 270
    .line 271
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 272
    .line 273
    .line 274
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/i;->D(Landroid/content/Context;Lcom/apple/android/music/utils/i$b;)V

    .line 275
    .line 276
    .line 277
    invoke-static {v4}, Lja/u0;->m(Ljava/util/ArrayList;)V

    .line 278
    .line 279
    .line 280
    return-void

    .line 281
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    instance-of v0, v0, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 286
    .line 287
    if-eqz v0, :cond_9

    .line 288
    .line 289
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 294
    .line 295
    .line 296
    invoke-static {p0}, Lgc/d;->e(Landroid/content/Context;)Z

    .line 297
    .line 298
    .line 299
    invoke-static {}, Lja/u0;->a()Z

    .line 300
    .line 301
    .line 302
    invoke-static {p0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 303
    .line 304
    .line 305
    move-result v0

    .line 306
    if-nez v0, :cond_8

    .line 307
    .line 308
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 309
    .line 310
    .line 311
    move-result p1

    .line 312
    invoke-static {p0, p1, v4}, Lgc/d;->j(Landroid/content/Context;ILcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$a;)V

    .line 313
    .line 314
    .line 315
    :cond_8
    invoke-static {p0}, Lgc/d;->e(Landroid/content/Context;)Z

    .line 316
    .line 317
    .line 318
    move-result p1

    .line 319
    if-eqz p1, :cond_20

    .line 320
    .line 321
    invoke-static {}, Lja/u0;->a()Z

    .line 322
    .line 323
    .line 324
    move-result p1

    .line 325
    if-nez p1, :cond_20

    .line 326
    .line 327
    invoke-static {p0}, Lgc/d;->k(Landroid/content/Context;)V

    .line 328
    .line 329
    .line 330
    return-void

    .line 331
    :cond_9
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    instance-of v0, v0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackNotSupportedException;

    .line 336
    .line 337
    if-eqz v0, :cond_c

    .line 338
    .line 339
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    check-cast v0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackNotSupportedException;

    .line 344
    .line 345
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackNotSupportedException;->getReason()I

    .line 346
    .line 347
    .line 348
    move-result v0

    .line 349
    if-ne v0, v3, :cond_a

    .line 350
    .line 351
    sget-object p1, LW7/d$c;->CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS:LW7/d$c;

    .line 352
    .line 353
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    new-instance v1, Lcom/apple/android/music/common/activity/K;

    .line 358
    .line 359
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/activity/K;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V

    .line 360
    .line 361
    .line 362
    invoke-static {v0, p1, v1}, LW7/d;->f(Landroid/view/View;LW7/d$c;Landroid/view/View$OnClickListener;)V

    .line 363
    .line 364
    .line 365
    goto :goto_2

    .line 366
    :cond_a
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 367
    .line 368
    .line 369
    move-result-object p1

    .line 370
    check-cast p1, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackNotSupportedException;

    .line 371
    .line 372
    invoke-virtual {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackNotSupportedException;->getReason()I

    .line 373
    .line 374
    .line 375
    move-result p1

    .line 376
    if-ne p1, v5, :cond_b

    .line 377
    .line 378
    sget-object p1, LW7/d$c;->CHROMECAST_ON_CANT_PLAY_LIVE_RADIO:LW7/d$c;

    .line 379
    .line 380
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    new-instance v1, Lcom/apple/android/music/common/activity/K;

    .line 385
    .line 386
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/activity/K;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V

    .line 387
    .line 388
    .line 389
    invoke-static {v0, p1, v1}, LW7/d;->f(Landroid/view/View;LW7/d$c;Landroid/view/View$OnClickListener;)V

    .line 390
    .line 391
    .line 392
    goto :goto_2

    .line 393
    :cond_b
    sget-object p1, LW7/d$c;->CHROMECAST_ON_CANT_PLAY_GENERAL:LW7/d$c;

    .line 394
    .line 395
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    new-instance v1, Lcom/apple/android/music/common/activity/K;

    .line 400
    .line 401
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/activity/K;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V

    .line 402
    .line 403
    .line 404
    invoke-static {v0, p1, v1}, LW7/d;->f(Landroid/view/View;LW7/d$c;Landroid/view/View$OnClickListener;)V

    .line 405
    .line 406
    .line 407
    :goto_2
    invoke-static {v4}, Lja/u0;->m(Ljava/util/ArrayList;)V

    .line 408
    .line 409
    .line 410
    return-void

    .line 411
    :cond_c
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    instance-of v0, v0, Lcom/apple/android/music/playback/model/HTTPErrorException;

    .line 416
    .line 417
    if-eqz v0, :cond_d

    .line 418
    .line 419
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    check-cast v0, Lcom/apple/android/music/playback/model/HTTPErrorException;

    .line 424
    .line 425
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/HTTPErrorException;->getHttpStatus()I

    .line 426
    .line 427
    .line 428
    move-result v0

    .line 429
    const/16 v3, 0x191

    .line 430
    .line 431
    if-ne v0, v3, :cond_d

    .line 432
    .line 433
    invoke-virtual {p0, v4}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->p0(Landroid/os/Bundle;)V

    .line 434
    .line 435
    .line 436
    return-void

    .line 437
    :cond_d
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    if-eqz v0, :cond_e

    .line 442
    .line 443
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    instance-of v0, v0, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 448
    .line 449
    if-eqz v0, :cond_e

    .line 450
    .line 451
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 452
    .line 453
    .line 454
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 455
    .line 456
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 457
    .line 458
    .line 459
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v0

    .line 463
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 464
    .line 465
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 470
    .line 471
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 472
    .line 473
    .line 474
    invoke-static {v4}, Lja/u0;->m(Ljava/util/ArrayList;)V

    .line 475
    .line 476
    .line 477
    return-void

    .line 478
    :cond_e
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 479
    .line 480
    .line 481
    move-result-object v0

    .line 482
    :goto_3
    if-eqz v0, :cond_10

    .line 483
    .line 484
    instance-of v3, v0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueException;

    .line 485
    .line 486
    if-eqz v3, :cond_f

    .line 487
    .line 488
    check-cast v0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueException;

    .line 489
    .line 490
    goto :goto_4

    .line 491
    :cond_f
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    goto :goto_3

    .line 496
    :cond_10
    move-object v0, v4

    .line 497
    :goto_4
    const/4 v3, -0x1

    .line 498
    if-eqz v0, :cond_11

    .line 499
    .line 500
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 501
    .line 502
    .line 503
    move-result-object p1

    .line 504
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 505
    .line 506
    .line 507
    move-result-object p1

    .line 508
    check-cast p1, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueException;

    .line 509
    .line 510
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueException;->getErrorCode()I

    .line 511
    .line 512
    .line 513
    move-result v0

    .line 514
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueException;->getRadioStation()Lcom/apple/android/music/model/RadioStation;

    .line 515
    .line 516
    .line 517
    move-result-object p1

    .line 518
    goto :goto_5

    .line 519
    :cond_11
    move v0, v3

    .line 520
    move-object p1, v4

    .line 521
    :goto_5
    if-eq v0, v3, :cond_18

    .line 522
    .line 523
    invoke-static {}, LA/b;->g()Z

    .line 524
    .line 525
    .line 526
    move-result v3

    .line 527
    if-eqz v3, :cond_15

    .line 528
    .line 529
    const/16 v3, 0x8c

    .line 530
    .line 531
    if-ne v0, v3, :cond_12

    .line 532
    .line 533
    goto :goto_6

    .line 534
    :cond_12
    const/16 p1, 0x7d

    .line 535
    .line 536
    if-ne v0, p1, :cond_13

    .line 537
    .line 538
    invoke-static {}, Lja/L0;->d()Z

    .line 539
    .line 540
    .line 541
    move-result p1

    .line 542
    if-nez p1, :cond_18

    .line 543
    .line 544
    sget-object p1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 545
    .line 546
    sget-object p1, Lcom/apple/android/music/utils/i$b;->PLAY:Lcom/apple/android/music/utils/i$b;

    .line 547
    .line 548
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 549
    .line 550
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 551
    .line 552
    .line 553
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/i;->D(Landroid/content/Context;Lcom/apple/android/music/utils/i$b;)V

    .line 554
    .line 555
    .line 556
    goto :goto_7

    .line 557
    :cond_13
    const/16 p1, 0x8d

    .line 558
    .line 559
    if-ne v0, p1, :cond_14

    .line 560
    .line 561
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 562
    .line 563
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 564
    .line 565
    .line 566
    const v0, 0x7f140852

    .line 567
    .line 568
    .line 569
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 570
    .line 571
    .line 572
    move-result-object v0

    .line 573
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 574
    .line 575
    iput-object v4, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 576
    .line 577
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 578
    .line 579
    .line 580
    goto :goto_7

    .line 581
    :cond_14
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 582
    .line 583
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 584
    .line 585
    .line 586
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 587
    .line 588
    .line 589
    move-result-object v0

    .line 590
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 591
    .line 592
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v0

    .line 596
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 597
    .line 598
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 599
    .line 600
    .line 601
    goto :goto_7

    .line 602
    :cond_15
    :goto_6
    invoke-static {}, LA/b;->g()Z

    .line 603
    .line 604
    .line 605
    move-result v0

    .line 606
    if-nez v0, :cond_17

    .line 607
    .line 608
    invoke-virtual {p0, v4}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->p0(Landroid/os/Bundle;)V

    .line 609
    .line 610
    .line 611
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 612
    .line 613
    .line 614
    move-result p1

    .line 615
    if-eqz p1, :cond_16

    .line 616
    .line 617
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 618
    .line 619
    .line 620
    move-result p1

    .line 621
    if-nez p1, :cond_18

    .line 622
    .line 623
    :cond_16
    invoke-virtual {p0, v4}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->p0(Landroid/os/Bundle;)V

    .line 624
    .line 625
    .line 626
    goto :goto_7

    .line 627
    :cond_17
    sget-object p0, LQb/a;->a:LQb/a;

    .line 628
    .line 629
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 630
    .line 631
    .line 632
    invoke-static {}, LQb/a;->j()Z

    .line 633
    .line 634
    .line 635
    move-result p0

    .line 636
    if-nez p0, :cond_18

    .line 637
    .line 638
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 639
    .line 640
    .line 641
    move-result-object p0

    .line 642
    new-instance v0, Lcom/apple/android/music/common/event/UpsellEvent;

    .line 643
    .line 644
    invoke-direct {v0, p1}, Lcom/apple/android/music/common/event/UpsellEvent;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 645
    .line 646
    .line 647
    invoke-virtual {p0, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 648
    .line 649
    .line 650
    :cond_18
    :goto_7
    invoke-static {v4}, Lja/u0;->m(Ljava/util/ArrayList;)V

    .line 651
    .line 652
    .line 653
    return-void

    .line 654
    :cond_19
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 655
    .line 656
    .line 657
    move-result-object p1

    .line 658
    instance-of v0, p1, Lcom/apple/android/music/playback/model/DrmException;

    .line 659
    .line 660
    if-eqz v0, :cond_20

    .line 661
    .line 662
    check-cast p1, Lcom/apple/android/music/playback/model/DrmException;

    .line 663
    .line 664
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/DrmException;->getComponentErrorCode()I

    .line 665
    .line 666
    .line 667
    move-result v0

    .line 668
    const v1, -0xa65b

    .line 669
    .line 670
    .line 671
    if-ne v0, v1, :cond_1a

    .line 672
    .line 673
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 674
    .line 675
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 676
    .line 677
    .line 678
    iput-object v4, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 679
    .line 680
    const v0, 0x7f140afb

    .line 681
    .line 682
    .line 683
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 684
    .line 685
    .line 686
    move-result-object v0

    .line 687
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 688
    .line 689
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 690
    .line 691
    .line 692
    return-void

    .line 693
    :cond_1a
    const v1, -0xa421

    .line 694
    .line 695
    .line 696
    const v2, 0x7f140af9

    .line 697
    .line 698
    .line 699
    const v5, 0x7f140afa

    .line 700
    .line 701
    .line 702
    if-ne v0, v1, :cond_1c

    .line 703
    .line 704
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/DrmException;->getItemPersistentId()J

    .line 705
    .line 706
    .line 707
    move-result-wide v6

    .line 708
    new-instance p1, Lcom/apple/android/music/common/activity/I;

    .line 709
    .line 710
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/activity/I;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V

    .line 711
    .line 712
    .line 713
    invoke-static {v3, v6, v7}, LF9/o;->h(IJ)LM6/d;

    .line 714
    .line 715
    .line 716
    move-result-object v1

    .line 717
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 718
    .line 719
    .line 720
    move-result-object v3

    .line 721
    if-nez v3, :cond_1b

    .line 722
    .line 723
    goto :goto_8

    .line 724
    :cond_1b
    check-cast v3, Lcom/apple/android/medialibrary/library/a;

    .line 725
    .line 726
    invoke-virtual {v3, v1, v4}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 727
    .line 728
    .line 729
    move-result-object v1

    .line 730
    sget-object v3, LWh/a;->c:LOh/f;

    .line 731
    .line 732
    invoke-virtual {v1, v3}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 733
    .line 734
    .line 735
    move-result-object v1

    .line 736
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 737
    .line 738
    .line 739
    move-result-object v3

    .line 740
    invoke-virtual {v1, v3}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 741
    .line 742
    .line 743
    move-result-object v1

    .line 744
    new-instance v3, LJ4/Z;

    .line 745
    .line 746
    const/4 v4, 0x4

    .line 747
    invoke-direct {v3, p1, v4}, LJ4/Z;-><init>(Ljava/lang/Object;I)V

    .line 748
    .line 749
    .line 750
    sget-object p1, LFh/a;->e:LFh/a$j;

    .line 751
    .line 752
    invoke-virtual {v1, v3, p1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 753
    .line 754
    .line 755
    move-result-object p1

    .line 756
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->c1:LAh/a;

    .line 757
    .line 758
    invoke-virtual {v1, p1}, LAh/a;->c(LAh/b;)Z

    .line 759
    .line 760
    .line 761
    :goto_8
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 762
    .line 763
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 764
    .line 765
    .line 766
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 767
    .line 768
    .line 769
    move-result-object v1

    .line 770
    iput-object v1, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 771
    .line 772
    invoke-static {v0}, Lcom/apple/android/music/common/activity/PlayerActivity;->b1(I)I

    .line 773
    .line 774
    .line 775
    move-result v0

    .line 776
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 777
    .line 778
    .line 779
    move-result-object v0

    .line 780
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 781
    .line 782
    .line 783
    move-result-object v0

    .line 784
    invoke-virtual {p0, v2, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 785
    .line 786
    .line 787
    move-result-object v0

    .line 788
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 789
    .line 790
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 791
    .line 792
    .line 793
    return-void

    .line 794
    :cond_1c
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 795
    .line 796
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 797
    .line 798
    .line 799
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 800
    .line 801
    .line 802
    move-result-object v1

    .line 803
    iput-object v1, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 804
    .line 805
    invoke-static {v0}, Lcom/apple/android/music/common/activity/PlayerActivity;->b1(I)I

    .line 806
    .line 807
    .line 808
    move-result v0

    .line 809
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 810
    .line 811
    .line 812
    move-result-object v0

    .line 813
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 814
    .line 815
    .line 816
    move-result-object v0

    .line 817
    invoke-virtual {p0, v2, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 818
    .line 819
    .line 820
    move-result-object v0

    .line 821
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 822
    .line 823
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 824
    .line 825
    .line 826
    return-void

    .line 827
    :cond_1d
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 828
    .line 829
    .line 830
    move-result-object v0

    .line 831
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 832
    .line 833
    .line 834
    invoke-static {p0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 835
    .line 836
    .line 837
    move-result v0

    .line 838
    if-nez v0, :cond_1e

    .line 839
    .line 840
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 841
    .line 842
    .line 843
    move-result v0

    .line 844
    invoke-static {p0, v0, v4}, Lgc/d;->j(Landroid/content/Context;ILcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$a;)V

    .line 845
    .line 846
    .line 847
    :cond_1e
    invoke-static {p0}, Lgc/d;->e(Landroid/content/Context;)Z

    .line 848
    .line 849
    .line 850
    move-result v0

    .line 851
    if-eqz v0, :cond_1f

    .line 852
    .line 853
    invoke-static {}, Lja/u0;->a()Z

    .line 854
    .line 855
    .line 856
    move-result v0

    .line 857
    if-nez v0, :cond_1f

    .line 858
    .line 859
    invoke-static {p0}, Lgc/d;->k(Landroid/content/Context;)V

    .line 860
    .line 861
    .line 862
    :cond_1f
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 863
    .line 864
    .line 865
    move-result-object p1

    .line 866
    instance-of p1, p1, Lcom/apple/android/music/playback/util/FailedActionException;

    .line 867
    .line 868
    if-eqz p1, :cond_20

    .line 869
    .line 870
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 871
    .line 872
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 873
    .line 874
    .line 875
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 876
    .line 877
    .line 878
    move-result-object v0

    .line 879
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 880
    .line 881
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 882
    .line 883
    .line 884
    move-result-object v0

    .line 885
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 886
    .line 887
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 888
    .line 889
    .line 890
    :cond_20
    :goto_9
    return-void
.end method

.method public final g1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->p0:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const v0, 0x7f0a0167

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const v0, 0x7f0a0166

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_0
    sget-object v1, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 22
    .line 23
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lq8/K0;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    invoke-virtual {v0, v1}, Lq8/K0;->o0(Z)V

    .line 33
    .line 34
    .line 35
    :cond_1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Y0:Landroidx/lifecycle/MutableLiveData;

    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :cond_2
    return-void
.end method

.method public final h1()V
    .locals 8

    .line 1
    sget-object v0, Lcom/apple/android/music/commerce/fragments/b$e;->HORIZONTAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 2
    .line 3
    const v1, 0x7f140583

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const v2, 0x7f140582

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v3, Ljava/util/ArrayList;

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    .line 22
    .line 23
    new-instance v5, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 24
    .line 25
    const v6, 0x7f1400ee

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    new-instance v7, Lcom/apple/android/music/common/activity/PlayerActivity$a;

    .line 33
    .line 34
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-direct {v5, v6, v7}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v3, v5}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    iput-object v1, v5, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 45
    .line 46
    iput-object v2, v5, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 47
    .line 48
    iput-object v3, v5, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 49
    .line 50
    iput-boolean v4, v5, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 51
    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    iput-object v0, v5, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 55
    .line 56
    :cond_0
    invoke-virtual {p0, v5}, Lcom/apple/android/music/common/activity/PlayerActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final i1(Lcom/apple/android/music/common/activity/PlayerActivity$m;)V
    .locals 8

    .line 1
    sget-object v0, Lcom/apple/android/music/common/activity/PlayerActivity$b;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    const/4 v2, 0x5

    .line 11
    const/4 v3, 0x4

    .line 12
    const/4 v4, 0x1

    .line 13
    const/4 v5, 0x0

    .line 14
    if-eq v0, v4, :cond_8

    .line 15
    .line 16
    const/4 v6, 0x2

    .line 17
    if-eq v0, v6, :cond_2

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    if-eq v0, v1, :cond_1

    .line 21
    .line 22
    if-eq v0, v3, :cond_0

    .line 23
    .line 24
    goto/16 :goto_4

    .line 25
    .line 26
    :cond_0
    new-array v0, v5, [Z

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/PlayerActivity;->a1([Z)Z

    .line 29
    .line 30
    .line 31
    goto/16 :goto_4

    .line 32
    .line 33
    :cond_1
    new-array v0, v5, [Z

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/PlayerActivity;->c1([Z)V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_4

    .line 39
    .line 40
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 41
    .line 42
    if-eqz v0, :cond_d

    .line 43
    .line 44
    iget v7, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 45
    .line 46
    invoke-virtual {v0, v4}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->K(Z)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 50
    .line 51
    iget-boolean v4, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->f:Z

    .line 52
    .line 53
    if-eqz v4, :cond_3

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    iget v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->e:I

    .line 57
    .line 58
    :goto_0
    if-lez v1, :cond_5

    .line 59
    .line 60
    if-eq v7, v3, :cond_4

    .line 61
    .line 62
    if-ne v7, v6, :cond_5

    .line 63
    .line 64
    :cond_4
    invoke-virtual {v0, v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 65
    .line 66
    .line 67
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->p0:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 68
    .line 69
    if-eqz v0, :cond_7

    .line 70
    .line 71
    const v0, 0x7f0a0167

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    if-nez v0, :cond_6

    .line 79
    .line 80
    const v0, 0x7f0a0166

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    :cond_6
    sget-object v1, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 88
    .line 89
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Lq8/K0;

    .line 94
    .line 95
    if-eqz v0, :cond_7

    .line 96
    .line 97
    invoke-virtual {v0, v5}, Lq8/K0;->o0(Z)V

    .line 98
    .line 99
    .line 100
    :cond_7
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 101
    .line 102
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Y0:Landroidx/lifecycle/MutableLiveData;

    .line 103
    .line 104
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v0, v2}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-nez v2, :cond_d

    .line 113
    .line 114
    invoke-virtual {v1, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    goto :goto_4

    .line 118
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 119
    .line 120
    if-eqz v0, :cond_c

    .line 121
    .line 122
    invoke-virtual {v0, v5}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->K(Z)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 126
    .line 127
    iget v6, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 128
    .line 129
    iget-boolean v7, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->f:Z

    .line 130
    .line 131
    if-eqz v7, :cond_9

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_9
    iget v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->e:I

    .line 135
    .line 136
    :goto_1
    if-eqz v1, :cond_b

    .line 137
    .line 138
    if-ne v6, v2, :cond_a

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_a
    move v4, v5

    .line 142
    goto :goto_3

    .line 143
    :cond_b
    :goto_2
    invoke-virtual {v0, v3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 144
    .line 145
    .line 146
    :goto_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->g1()V

    .line 147
    .line 148
    .line 149
    move v5, v4

    .line 150
    :cond_c
    if-nez v5, :cond_d

    .line 151
    .line 152
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->S0:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 153
    .line 154
    sget-object v1, Lcom/apple/android/music/common/activity/PlayerActivity$m;->HIDE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 155
    .line 156
    if-eq v0, v1, :cond_d

    .line 157
    .line 158
    return-void

    .line 159
    :cond_d
    :goto_4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->S0:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 160
    .line 161
    return-void
.end method

.method public final l0(Lcom/apple/android/music/commerce/fragments/b$c;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lja/u0;->m(Ljava/util/ArrayList;)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const p3, 0x7f0a0406

    .line 5
    .line 6
    .line 7
    if-ne p1, p3, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->h1:Landroid/os/Handler;

    .line 10
    .line 11
    iget-object p3, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->i1:Lcom/apple/android/music/common/activity/PlayerActivity$c;

    .line 12
    .line 13
    invoke-virtual {p1, p3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    const p1, 0x7f0a0405

    .line 17
    .line 18
    .line 19
    if-ne p2, p1, :cond_0

    .line 20
    .line 21
    new-instance p1, Lcom/apple/android/music/common/activity/PlayerActivity$j;

    .line 22
    .line 23
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lk2/f;->a:Landroidx/lifecycle/D;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroidx/lifecycle/D;->a(Landroidx/lifecycle/B;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final onBrowserConnected(LJ4/x;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LJ4/B;->m(Lz3/F$c;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, LJ4/B;->Y(Lz3/F$c;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->e1:Lcom/apple/android/music/common/activity/PlayerActivity$l;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/apple/android/music/player/e;->E(Lz3/F$c;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->f1:Lcom/apple/android/music/common/activity/PlayerActivity$k;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/apple/android/music/player/e;->F(LJ4/B$a;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->e1()Landroid/widget/FrameLayout;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->r1()V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->e1:Lcom/apple/android/music/common/activity/PlayerActivity$l;

    .line 35
    .line 36
    invoke-virtual {p1}, LJ4/B;->i0()Lz3/y;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/activity/PlayerActivity$l;->onMediaMetadataChanged(Lz3/y;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->e1:Lcom/apple/android/music/common/activity/PlayerActivity$l;

    .line 44
    .line 45
    const/4 v1, 0x4

    .line 46
    filled-new-array {v1}, [I

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-static {v1}, Lcom/apple/android/music/player/f1;->c([I)Lz3/F$b;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/music/common/activity/PlayerActivity$l;->onEvents(Lz3/F;Lz3/F$b;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 59
    .line 60
    if-eqz p1, :cond_2

    .line 61
    .line 62
    iget-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->a1:LKh/b$a;

    .line 63
    .line 64
    sget-object v0, Lcom/apple/android/music/common/activity/PlayerActivity$m;->HIDE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 65
    .line 66
    invoke-virtual {p1, v0}, LKh/b$a;->c(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    :goto_0
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    new-instance v0, Lcom/apple/android/music/common/event/MediaControllerReadyEvent;

    .line 74
    .line 75
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-eqz p1, :cond_3

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_3
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    :goto_1
    if-eqz p1, :cond_4

    .line 93
    .line 94
    sget-object v0, Lcom/apple/android/music/utils/G;->f:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {p1, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-eqz v1, :cond_4

    .line 101
    .line 102
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_4
    const/4 p1, 0x0

    .line 114
    :goto_2
    if-eqz p1, :cond_5

    .line 115
    .line 116
    iget-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->m1:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 117
    .line 118
    new-instance v0, Lcom/apple/android/music/common/activity/PlayerActivity$h;

    .line 119
    .line 120
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/activity/PlayerActivity$h;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, v0}, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->notifyPlayActionAvailable(Ljava/lang/Runnable;)V

    .line 124
    .line 125
    .line 126
    :cond_5
    return-void
.end method

.method public final onContentChanged()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onContentChanged()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->e1()Landroid/widget/FrameLayout;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->D(Landroid/view/View;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    iput-boolean v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->H:Z

    .line 21
    .line 22
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const v2, 0x7f070406

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->K(Z)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const-string v0, "PLAYER_STATE"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->S0:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 15
    .line 16
    :cond_0
    new-instance p1, Lcom/apple/android/music/common/activity/PlayerActivity$e;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/activity/PlayerActivity$e;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, LKh/b;

    .line 22
    .line 23
    invoke-direct {v0, p1}, LKh/b;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity$e;)V

    .line 24
    .line 25
    .line 26
    const-wide/16 v1, 0x1

    .line 27
    .line 28
    sget-object p1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2, p1}, Lzh/i;->e(JLjava/util/concurrent/TimeUnit;)LKh/c;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1, v0}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance v0, Lcom/apple/android/music/common/activity/PlayerActivity$f;

    .line 43
    .line 44
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/activity/PlayerActivity$f;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V

    .line 45
    .line 46
    .line 47
    new-instance v1, LI/W;

    .line 48
    .line 49
    const/4 v2, 0x7

    .line 50
    invoke-direct {v1, v2}, LI/W;-><init>(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v0, v1}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->b1:LHh/i;

    .line 58
    .line 59
    new-instance p1, Landroid/os/Handler;

    .line 60
    .line 61
    invoke-virtual {p0}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->h1:Landroid/os/Handler;

    .line 69
    .line 70
    new-instance p1, Lcom/apple/android/music/common/activity/PlayerActivity$l;

    .line 71
    .line 72
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/activity/PlayerActivity$l;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->e1:Lcom/apple/android/music/common/activity/PlayerActivity$l;

    .line 76
    .line 77
    new-instance p1, Lcom/apple/android/music/common/activity/PlayerActivity$k;

    .line 78
    .line 79
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/activity/PlayerActivity$k;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V

    .line 80
    .line 81
    .line 82
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->f1:Lcom/apple/android/music/common/activity/PlayerActivity$k;

    .line 83
    .line 84
    invoke-static {p0}, Lia/a;->a(Lia/a$a;)V

    .line 85
    .line 86
    .line 87
    sget-object p1, Lia/a;->f:LJ4/x;

    .line 88
    .line 89
    if-eqz p1, :cond_1

    .line 90
    .line 91
    iget-object p1, p1, LJ4/B;->c:LJ4/B$b;

    .line 92
    .line 93
    invoke-interface {p1}, LJ4/B$b;->k()Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    const/4 v0, 0x1

    .line 98
    if-ne p1, v0, :cond_1

    .line 99
    .line 100
    invoke-interface {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->getMediaBrowser()LJ4/x;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->onBrowserConnected(LJ4/x;)V

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_1
    invoke-static {}, Lia/a;->b()V

    .line 109
    .line 110
    .line 111
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->m1:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 112
    .line 113
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    if-eqz p0, :cond_2

    .line 118
    .line 119
    const-string v0, "intent_key_automatic_play"

    .line 120
    .line 121
    invoke-virtual {p0, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-eqz v1, :cond_2

    .line 126
    .line 127
    invoke-virtual {p0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 132
    .line 133
    .line 134
    move-result p0

    .line 135
    goto :goto_1

    .line 136
    :cond_2
    const/4 p0, 0x0

    .line 137
    :goto_1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    const/16 v0, 0x1e

    .line 142
    .line 143
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->setAttributeValue(ILjava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-static {p0}, Lia/a;->f(Lia/a$a;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->b1:LHh/i;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LHh/i;->e()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->b1:LHh/i;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->c1:LAh/a;

    .line 23
    .line 24
    invoke-virtual {v0}, LAh/a;->dispose()V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->o1:Ljava/util/HashSet;

    .line 29
    .line 30
    invoke-static {}, Lcom/apple/android/music/player/e;->release()V

    .line 31
    .line 32
    .line 33
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onDestroy()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/FuseEvictionAlertCustomMessageEvent;)V
    .locals 9

    .line 1
    iget-object p1, p1, Lcom/apple/android/music/events/FuseEvictionAlertCustomMessageEvent;->a:Lcom/apple/android/music/model/notifications/Payload;

    if-nez p1, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->h1()V

    return-void

    .line 3
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getTitle()Ljava/lang/String;

    move-result-object v0

    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getText()Ljava/lang/String;

    move-result-object v1

    .line 5
    sget-object v2, Lcom/apple/android/music/commerce/fragments/b$e;->HORIZONTAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 6
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getButtons()Ljava/util/List;

    move-result-object v4

    if-eqz v4, :cond_1

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getButtons()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/apple/android/music/model/notifications/Button;

    .line 9
    invoke-virtual {v4}, Lcom/apple/android/music/model/notifications/Button;->getTitle()Ljava/lang/String;

    move-result-object v5

    .line 10
    invoke-virtual {v4}, Lcom/apple/android/music/model/notifications/Button;->getClientActionDeepLink()Ljava/lang/String;

    move-result-object v6

    .line 11
    new-instance v7, Lcom/apple/android/music/commerce/fragments/b$d;

    new-instance v8, Lcom/apple/android/music/common/activity/L;

    invoke-direct {v8, p0, v4, v6}, Lcom/apple/android/music/common/activity/L;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;Lcom/apple/android/music/model/notifications/Button;Ljava/lang/String;)V

    invoke-direct {v7, v5, v8}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 12
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 13
    :cond_1
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 14
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 15
    iput-object v1, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 16
    iput-object v3, p1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    if-eqz v2, :cond_2

    .line 18
    iput-object v2, p1, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 19
    :cond_2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/FuseEvictionAlertEvent;)V
    .locals 0

    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->h1()V

    return-void
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v2, "com.apple.android.music.intent.showfullplayer"

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput-boolean v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->T0:Z

    .line 32
    .line 33
    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v2, "com.apple.android.music.intent.fullscreenvideo"

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput-boolean v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->l1:Z

    .line 54
    .line 55
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->getMediaBrowser()LJ4/x;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    sget-object v0, Lcom/apple/android/music/utils/G;->f:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v2, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    const/4 v0, 0x0

    .line 81
    :goto_0
    if-eqz v0, :cond_3

    .line 82
    .line 83
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->m1:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 84
    .line 85
    new-instance v2, Lcom/apple/android/music/common/activity/PlayerActivity$i;

    .line 86
    .line 87
    invoke-direct {v2, p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity$i;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;Landroid/content/Intent;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v2}, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->notifyPlayActionAvailable(Ljava/lang/Runnable;)V

    .line 91
    .line 92
    .line 93
    :cond_3
    iget-boolean p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->T0:Z

    .line 94
    .line 95
    if-nez p1, :cond_5

    .line 96
    .line 97
    iget-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 98
    .line 99
    if-eqz p1, :cond_4

    .line 100
    .line 101
    iget p1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 102
    .line 103
    const/4 v0, 0x5

    .line 104
    if-ne p1, v0, :cond_4

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_4
    new-array p1, v1, [Z

    .line 108
    .line 109
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->a1([Z)Z

    .line 110
    .line 111
    .line 112
    :cond_5
    :goto_1
    return-void
.end method

.method public final onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->S0:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 5
    .line 6
    sput-object p0, Lcom/apple/android/music/common/activity/PlayerActivity;->p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 7
    .line 8
    return-void
.end method

.method public onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const-string v3, "com.apple.android.music.intent.showfullplayer"

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2, v3, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    iput-boolean v2, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->T0:Z

    .line 38
    .line 39
    :cond_0
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const-string v3, "com.apple.android.music.intent.fullscreenvideo"

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_1

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iput-boolean v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->l1:Z

    .line 60
    .line 61
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->getMediaBrowser()LJ4/x;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    iget-object v2, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->e1:Lcom/apple/android/music/common/activity/PlayerActivity$l;

    .line 68
    .line 69
    if-eqz v2, :cond_2

    .line 70
    .line 71
    invoke-virtual {v0}, LJ4/B;->i0()Lz3/y;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/activity/PlayerActivity$l;->onMediaMetadataChanged(Lz3/y;)V

    .line 76
    .line 77
    .line 78
    iget-object v2, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->e1:Lcom/apple/android/music/common/activity/PlayerActivity$l;

    .line 79
    .line 80
    const/4 v3, 0x4

    .line 81
    filled-new-array {v3}, [I

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-static {v3}, Lcom/apple/android/music/player/f1;->c([I)Lz3/F$b;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v2, v0, v3}, Lcom/apple/android/music/common/activity/PlayerActivity$l;->onEvents(Lz3/F;Lz3/F$b;)V

    .line 90
    .line 91
    .line 92
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v2, Lcom/apple/android/music/common/event/MediaControllerReadyEvent;

    .line 97
    .line 98
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v2}, Llh/b;->f(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    :cond_2
    iget-boolean v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->T0:Z

    .line 105
    .line 106
    if-eqz v0, :cond_3

    .line 107
    .line 108
    new-array v0, v1, [Z

    .line 109
    .line 110
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/PlayerActivity;->c1([Z)V

    .line 111
    .line 112
    .line 113
    iput-boolean v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->T0:Z

    .line 114
    .line 115
    :cond_3
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Le/i;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "PLAYER_STATE"

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->S0:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 7
    .line 8
    invoke-virtual {p1, v0, p0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onStart()V
    .locals 6

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/common/activity/PlayerActivity;->p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 5
    .line 6
    if-eqz v0, :cond_6

    .line 7
    .line 8
    sget-object v1, Lcom/apple/android/music/common/activity/PlayerActivity$m;->SHOW_MINI_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 9
    .line 10
    sget-object v2, Lcom/apple/android/music/common/activity/PlayerActivity$m;->EXPAND_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 11
    .line 12
    if-ne v0, v2, :cond_0

    .line 13
    .line 14
    iget-object v3, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->S0:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 15
    .line 16
    if-nez v3, :cond_0

    .line 17
    .line 18
    sget-object v0, Lcom/apple/android/music/common/activity/PlayerActivity$m;->COLLAPSE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    sget-object v3, Lcom/apple/android/music/common/activity/PlayerActivity$m;->COLLAPSE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 22
    .line 23
    if-ne v0, v3, :cond_1

    .line 24
    .line 25
    iget-object v3, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->S0:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 26
    .line 27
    sget-object v4, Lcom/apple/android/music/common/activity/PlayerActivity$m;->HIDE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 28
    .line 29
    if-ne v3, v4, :cond_1

    .line 30
    .line 31
    :goto_0
    move-object v0, v1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->S0:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    :goto_1
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/PlayerActivity;->i1(Lcom/apple/android/music/common/activity/PlayerActivity$m;)V

    .line 39
    .line 40
    .line 41
    const/4 v1, -0x1

    .line 42
    if-ne v0, v2, :cond_3

    .line 43
    .line 44
    const/4 v0, 0x3

    .line 45
    goto :goto_2

    .line 46
    :cond_3
    sget-object v2, Lcom/apple/android/music/common/activity/PlayerActivity$m;->COLLAPSE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 47
    .line 48
    if-ne v0, v2, :cond_4

    .line 49
    .line 50
    const/4 v0, 0x4

    .line 51
    goto :goto_2

    .line 52
    :cond_4
    sget-object v2, Lcom/apple/android/music/common/activity/PlayerActivity$m;->HIDE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 53
    .line 54
    if-ne v0, v2, :cond_5

    .line 55
    .line 56
    const/4 v0, 0x5

    .line 57
    goto :goto_2

    .line 58
    :cond_5
    move v0, v1

    .line 59
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->e1()Landroid/widget/FrameLayout;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    if-eqz v2, :cond_6

    .line 64
    .line 65
    invoke-static {v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->D(Landroid/view/View;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Lcom/apple/android/music/player/PlayerBottomSheetBehavior;

    .line 70
    .line 71
    if-eq v0, v1, :cond_6

    .line 72
    .line 73
    invoke-virtual {v2, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 74
    .line 75
    .line 76
    :cond_6
    invoke-interface {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->getMediaBrowser()LJ4/x;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    if-eqz v0, :cond_7

    .line 84
    .line 85
    sget-object v1, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 86
    .line 87
    invoke-virtual {v0}, LJ4/B;->i0()Lz3/y;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v1, v2}, Lcom/apple/android/music/player/e;->onMediaMetadataChanged(Lz3/y;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v1}, LJ4/B;->m(Lz3/F$c;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v1}, LJ4/B;->Y(Lz3/F$c;)V

    .line 98
    .line 99
    .line 100
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->e1:Lcom/apple/android/music/common/activity/PlayerActivity$l;

    .line 101
    .line 102
    invoke-static {v1}, Lcom/apple/android/music/player/e;->E(Lz3/F$c;)V

    .line 103
    .line 104
    .line 105
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->f1:Lcom/apple/android/music/common/activity/PlayerActivity$k;

    .line 106
    .line 107
    invoke-static {v1}, Lcom/apple/android/music/player/e;->F(LJ4/B$a;)V

    .line 108
    .line 109
    .line 110
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->e1:Lcom/apple/android/music/common/activity/PlayerActivity$l;

    .line 111
    .line 112
    invoke-virtual {v0}, LJ4/B;->i0()Lz3/y;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/activity/PlayerActivity$l;->onMediaMetadataChanged(Lz3/y;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->e1()Landroid/widget/FrameLayout;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    if-eqz v0, :cond_7

    .line 124
    .line 125
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    if-eqz v0, :cond_7

    .line 130
    .line 131
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->r1()V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    if-eqz v0, :cond_7

    .line 139
    .line 140
    const v1, 0x7f0a08bf

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    new-instance v2, Lcom/apple/android/music/common/activity/M;

    .line 152
    .line 153
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/activity/M;-><init>(Landroid/view/View;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1, v2}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 157
    .line 158
    .line 159
    :cond_7
    const v0, 0x7f0a0166

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    if-eqz v0, :cond_8

    .line 167
    .line 168
    new-instance v1, Lcom/apple/android/music/common/activity/J;

    .line 169
    .line 170
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/activity/J;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 174
    .line 175
    .line 176
    :cond_8
    :try_start_0
    sget-boolean v0, Lja/u0;->v:Z

    .line 177
    .line 178
    const/4 v1, 0x0

    .line 179
    if-eqz v0, :cond_9

    .line 180
    .line 181
    new-instance v0, Ljava/util/ArrayList;

    .line 182
    .line 183
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 184
    .line 185
    .line 186
    goto :goto_5

    .line 187
    :cond_9
    sget-object v0, Lja/u0;->h:LO2/e$a;

    .line 188
    .line 189
    invoke-static {v0}, Lja/I0;->b(LO2/e$a;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    new-instance v2, Ljava/util/ArrayList;

    .line 194
    .line 195
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 196
    .line 197
    .line 198
    if-eqz v0, :cond_b

    .line 199
    .line 200
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 201
    .line 202
    .line 203
    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 204
    if-nez v3, :cond_a

    .line 205
    .line 206
    goto :goto_4

    .line 207
    :cond_a
    :try_start_1
    new-instance v3, Lorg/json/JSONArray;

    .line 208
    .line 209
    invoke-direct {v3, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    move v4, v1

    .line 217
    :goto_3
    if-ge v4, v0, :cond_b

    .line 218
    .line 219
    invoke-virtual {v3, v4}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 228
    .line 229
    .line 230
    add-int/lit8 v4, v4, 0x1

    .line 231
    .line 232
    goto :goto_3

    .line 233
    :catch_0
    :cond_b
    :goto_4
    move-object v0, v2

    .line 234
    :goto_5
    :try_start_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 235
    .line 236
    .line 237
    move-result v2

    .line 238
    if-nez v2, :cond_d

    .line 239
    .line 240
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 244
    .line 245
    .line 246
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 247
    .line 248
    .line 249
    move-result v2

    .line 250
    const/4 v3, 0x1

    .line 251
    if-le v2, v3, :cond_c

    .line 252
    .line 253
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    check-cast v2, Ljava/lang/String;

    .line 258
    .line 259
    const/4 v3, 0x2

    .line 260
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    check-cast v3, Ljava/lang/String;

    .line 265
    .line 266
    invoke-static {v2, v3}, Lcom/apple/android/music/utils/B0;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Exception;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    goto :goto_6

    .line 271
    :cond_c
    const/4 v2, 0x0

    .line 272
    :goto_6
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    check-cast v0, Ljava/lang/String;

    .line 277
    .line 278
    invoke-static {v0}, Lcom/apple/android/music/utils/B0;->g(Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    new-instance v1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 283
    .line 284
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    invoke-direct {v1, v0, v2}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/activity/PlayerActivity;->f1(Lcom/apple/android/music/playback/model/MediaPlayerException;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 292
    .line 293
    .line 294
    :catch_1
    :cond_d
    return-void
.end method

.method public final onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->e1:Lcom/apple/android/music/common/activity/PlayerActivity$l;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/apple/android/music/player/e;->G(Lz3/F$c;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->f1:Lcom/apple/android/music/common/activity/PlayerActivity$k;

    .line 10
    .line 11
    invoke-static {p0}, Lcom/apple/android/music/player/e;->H(LJ4/B$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final startActivityForResult(Landroid/content/Intent;I)V
    .locals 4

    .line 1
    const-string v0, "playActivityFeatureName"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    :cond_0
    const-string v1, "playActivityFeatureNameSuffix"

    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    const-string v2, " / "

    .line 30
    .line 31
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const-string v1, ""

    .line 37
    .line 38
    :goto_0
    if-eqz v1, :cond_2

    .line 39
    .line 40
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 41
    .line 42
    .line 43
    :cond_2
    const v0, 0x7f0a0406

    .line 44
    .line 45
    .line 46
    if-ne p2, v0, :cond_3

    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    iput-boolean v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->g1:Z

    .line 50
    .line 51
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->S0:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 52
    .line 53
    sget-object v1, Lcom/apple/android/music/common/activity/PlayerActivity$m;->HIDE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 54
    .line 55
    if-eq v0, v1, :cond_3

    .line 56
    .line 57
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->h1:Landroid/os/Handler;

    .line 58
    .line 59
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->i1:Lcom/apple/android/music/common/activity/PlayerActivity$c;

    .line 60
    .line 61
    const-wide/16 v2, 0x3e8

    .line 62
    .line 63
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 64
    .line 65
    .line 66
    :cond_3
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final tryConnectToCast()Z
    .locals 7

    .line 1
    sget-object v0, LQb/a;->a:LQb/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LQb/a;->j()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance v0, Lcom/apple/android/music/common/event/UpsellEvent;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/apple/android/music/common/event/UpsellEvent;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->getMediaBrowser()LJ4/x;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const/4 v2, 0x1

    .line 31
    if-eqz v0, :cond_a

    .line 32
    .line 33
    iget-boolean v3, p0, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z

    .line 34
    .line 35
    if-nez v3, :cond_a

    .line 36
    .line 37
    invoke-virtual {v0}, LJ4/B;->i0()Lz3/y;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v0, v0, Lz3/y;->J:Landroid/os/Bundle;

    .line 42
    .line 43
    if-eqz v0, :cond_a

    .line 44
    .line 45
    const-string v3, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"

    .line 46
    .line 47
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    const-string v4, "com.apple.android.music.playback.metadata.IS_LIVE_RADIO_STATION"

    .line 52
    .line 53
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    const-string v5, "com.apple.android.music.playback.metadata.METADATA_KEY_STREAM_TYPE"

    .line 58
    .line 59
    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    sget-object v6, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->HLS:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 64
    .line 65
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-ne v5, v6, :cond_1

    .line 70
    .line 71
    move v5, v2

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    move v5, v1

    .line 74
    :goto_0
    if-eqz v4, :cond_2

    .line 75
    .line 76
    invoke-static {v3}, Lcom/apple/android/music/playback/queue/radio/LiveRadioConstants;->isAppleMusicLiveRadio(Ljava/lang/String;)Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-eqz v3, :cond_2

    .line 81
    .line 82
    move v3, v2

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    move v3, v1

    .line 85
    :goto_1
    if-nez v4, :cond_3

    .line 86
    .line 87
    if-nez v5, :cond_3

    .line 88
    .line 89
    move v5, v2

    .line 90
    goto :goto_2

    .line 91
    :cond_3
    move v5, v1

    .line 92
    :goto_2
    const-string v6, "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"

    .line 93
    .line 94
    invoke-virtual {v0, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v3, :cond_4

    .line 99
    .line 100
    if-eqz v5, :cond_7

    .line 101
    .line 102
    :cond_4
    invoke-static {}, Lja/B;->a()Z

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-nez v3, :cond_6

    .line 107
    .line 108
    iget-object v3, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->o1:Ljava/util/HashSet;

    .line 109
    .line 110
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    invoke-virtual {v3, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    if-nez v3, :cond_5

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_5
    const/4 v3, 0x0

    .line 122
    goto :goto_4

    .line 123
    :cond_6
    :goto_3
    const/4 v3, 0x1

    .line 124
    :goto_4
    if-eqz v3, :cond_7

    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_7
    const/4 v2, 0x2

    .line 128
    const/4 v3, 0x0

    .line 129
    if-ne v0, v2, :cond_8

    .line 130
    .line 131
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    sget-object v0, LW7/d$c;->CHROMECAST_CANT_PLAY_MUSIC_VIDEOS:LW7/d$c;

    .line 136
    .line 137
    invoke-virtual {v0, v1, v3}, LW7/d$c;->g(ILjava/lang/String;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-static {p0, v2, v0, v3, v1}, LW7/d;->g(Landroid/view/View;Ljava/lang/String;LW7/d$c;Lcom/google/android/material/snackbar/Snackbar$a;I)V

    .line 142
    .line 143
    .line 144
    return v1

    .line 145
    :cond_8
    if-eqz v4, :cond_9

    .line 146
    .line 147
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    sget-object v0, LW7/d$c;->CHROMECAST_CANT_PLAY_LIVE_RADIO:LW7/d$c;

    .line 152
    .line 153
    invoke-virtual {v0, v1, v3}, LW7/d$c;->g(ILjava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-static {p0, v2, v0, v3, v1}, LW7/d;->g(Landroid/view/View;Ljava/lang/String;LW7/d$c;Lcom/google/android/material/snackbar/Snackbar$a;I)V

    .line 158
    .line 159
    .line 160
    return v1

    .line 161
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    sget-object v0, LW7/d$c;->CHROMECAST_CANT_PLAY_GENERAL:LW7/d$c;

    .line 166
    .line 167
    invoke-virtual {v0, v1, v3}, LW7/d$c;->g(ILjava/lang/String;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-static {p0, v2, v0, v3, v1}, LW7/d;->g(Landroid/view/View;Ljava/lang/String;LW7/d$c;Lcom/google/android/material/snackbar/Snackbar$a;I)V

    .line 172
    .line 173
    .line 174
    return v1

    .line 175
    :cond_a
    :goto_5
    return v2
.end method
