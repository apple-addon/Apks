.class public Lcom/apple/android/music/common/activity/BaseActivity;
.super Lcom/apple/android/music/commerce/activities/StoreBaseActivity;
.source "MusicApp"

# interfaces
.implements Lt8/c;
.implements LN8/q;
.implements Lcom/apple/android/music/common/R0$a;
.implements Lce/k;
.implements Lcom/apple/android/music/common/P0;
.implements Lcom/apple/android/music/player/mediarouter/cast/CastSender;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/commerce/activities/StoreBaseActivity;",
        "Lt8/c;",
        "LN8/q;",
        "Lcom/apple/android/music/common/R0$a;",
        "Lce/k<",
        "Lce/i;",
        ">;",
        "Lcom/apple/android/music/common/P0;",
        "Lcom/apple/android/music/player/mediarouter/cast/CastSender;"
    }
.end annotation


# static fields
.field public static final synthetic R0:I


# instance fields
.field public A0:Lq8/Ef;

.field public B0:Landroid/view/MenuItem;

.field public C0:LM9/t;

.field public D0:Landroid/view/MenuItem;

.field public E0:Landroid/view/Menu;

.field public F0:Landroid/content/Intent;

.field public final G0:LAh/a;

.field public H0:I

.field public I0:Lcom/apple/android/music/common/ActivityViewModel;

.field public J0:Lcom/apple/android/music/common/ActivityViewModel;

.field public final K0:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/viewmodel/c;",
            ">;>;"
        }
    .end annotation
.end field

.field public L0:LLa/a;

.field public M0:Lgc/f;

.field public N0:Z

.field public O0:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Lcom/apple/android/medialibrary/playlist/events/f;",
            ">;"
        }
    .end annotation
.end field

.field public P0:LNj/J0;

.field public Q0:LNj/J0;

.field public o0:Lcom/apple/android/music/library2/LibraryViewModel;

.field public p0:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

.field public q0:Lt8/e;

.field public r0:Landroidx/appcompat/widget/Toolbar;

.field public s0:Landroid/view/View;

.field public t0:Landroid/view/View;

.field public u0:Landroid/view/ViewGroup;

.field public v0:Landroid/os/Handler;

.field public w0:Z

.field public x0:Z

.field public y0:LN8/d;

.field public z0:LN8/d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LAh/a;

    .line 5
    .line 6
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->G0:LAh/a;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashSet;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->K0:Ljava/util/HashSet;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->N0:Z

    .line 20
    .line 21
    return-void
.end method

.method public static t0(Lcom/apple/android/music/common/activity/BaseActivity;)LDh/e;
    .locals 3

    .line 1
    invoke-virtual {p0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v2, "factory"

    .line 14
    .line 15
    invoke-static {v1, v2, v0, v1, p0}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-class v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 20
    .line 21
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 32
    .line 33
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {p0, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/common/ActivityViewModel;->getEditSessionItemsProcessedConsumer()LDh/e;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 49
    .line 50
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 51
    .line 52
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0
.end method

.method public static u0(Lcom/apple/android/music/common/activity/BaseActivity;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->o0:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isDownloadMode()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isLibrarySectionEditMode()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0, v1, p1, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->X0(ZZZ)V

    .line 20
    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final A0(I)V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->K0:Ljava/util/HashSet;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/apple/android/music/viewmodel/c;

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-interface {v0, p1}, Lcom/apple/android/music/viewmodel/c;->notifyEvent(I)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void
.end method

.method public final B0(ILjava/lang/Object;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->K0:Ljava/util/HashSet;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/apple/android/music/viewmodel/c;

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-interface {v0, p1, p2}, Lcom/apple/android/music/viewmodel/c;->notifyEvent(ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void
.end method

.method public C0()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v2, "factory"

    .line 14
    .line 15
    invoke-static {v1, v2, v0, v1, p0}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-class v0, Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 20
    .line 21
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 32
    .line 33
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {p0, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibraryViewModel;->setPlaylistSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 49
    .line 50
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 51
    .line 52
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0
.end method

.method public D0(Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 0

    .line 1
    return-void
.end method

.method public E0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final G0(Z)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-string v3, "factory"

    .line 14
    .line 15
    invoke-static {v1, v3, v0, v1, v2}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-class v1, Lcom/apple/android/music/common/AppSettingsViewModel;

    .line 20
    .line 21
    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const-string v4, "Local and anonymous classes can not be ViewModels"

    .line 30
    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    const-string v5, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 34
    .line 35
    invoke-virtual {v5, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v0, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/apple/android/music/common/AppSettingsViewModel;

    .line 44
    .line 45
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 50
    .line 51
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/music/common/AppSettingsViewModel;->updateInvoiceSettings(Ljava/lang/Boolean;Ljava/lang/Boolean;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-static {v0, v3, p1, v0, v1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    const-class v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 71
    .line 72
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    if-eqz v1, :cond_0

    .line 81
    .line 82
    invoke-virtual {v5, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 91
    .line 92
    invoke-virtual {p1}, Lcom/apple/android/music/common/ActivityViewModel;->popPostInvoiceAction()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->z0(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const/4 p0, 0x0

    .line 100
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/ActivityViewModel;->pushPostInvoiceAction(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 105
    .line 106
    invoke-direct {p0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw p0

    .line 110
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 111
    .line 112
    invoke-direct {p0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw p0
.end method

.method public final H(Landroid/content/Intent;)V
    .locals 2

    .line 1
    const-string v0, "upNavigation"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/app/Activity;->navigateUpTo(Landroid/content/Intent;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final H0(LDh/e;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LDh/e<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const v0, 0x7f1402f8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x7f1402f7

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const v2, 0x7f1402fa

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const v3, 0x7f1402f9

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    new-instance v4, Ljava/util/ArrayList;

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    .line 34
    .line 35
    new-instance v5, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 36
    .line 37
    new-instance v6, Lcom/apple/android/music/commerce/fragments/s;

    .line 38
    .line 39
    const/4 v7, 0x1

    .line 40
    invoke-direct {v6, p1, v7, v4}, Lcom/apple/android/music/commerce/fragments/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-direct {v5, v2, v6}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 50
    .line 51
    new-instance v5, Lcom/apple/android/music/common/activity/e;

    .line 52
    .line 53
    const/4 v6, 0x0

    .line 54
    invoke-direct {v5, p1, v6, v4}, Lcom/apple/android/music/common/activity/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    invoke-direct {v2, v3, v5}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v4, v2}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    iput-object v0, v2, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 65
    .line 66
    iput-object v1, v2, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 67
    .line 68
    iput-object v4, v2, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 69
    .line 70
    new-instance v0, Lcom/apple/android/music/common/activity/f;

    .line 71
    .line 72
    invoke-direct {v0, p1, v4}, Lcom/apple/android/music/common/activity/f;-><init>(LDh/e;Ljava/util/ArrayList;)V

    .line 73
    .line 74
    .line 75
    iput-object v0, v2, Lcom/apple/android/music/commerce/fragments/b$c;->e:Landroid/content/DialogInterface$OnDismissListener;

    .line 76
    .line 77
    invoke-virtual {p0, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public I0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final J0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->u0:Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->u0:Landroid/view/ViewGroup;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroid/view/ViewGroup;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->u0:Landroid/view/ViewGroup;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->u0:Landroid/view/ViewGroup;

    .line 26
    .line 27
    return-void
.end method

.method public final K0(ILjava/lang/Object;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->K0:Ljava/util/HashSet;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/apple/android/music/viewmodel/c;

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-interface {v0, p1, p2}, Lcom/apple/android/music/viewmodel/c;->setAndNotifyAttributeChange(ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void
.end method

.method public L0()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-string v3, "factory"

    .line 14
    .line 15
    invoke-static {v1, v3, v0, v1, v2}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 20
    .line 21
    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    const-string v3, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 32
    .line 33
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v0, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 44
    .line 45
    iput-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->J0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 46
    .line 47
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$5;

    .line 48
    .line 49
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$5;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 50
    .line 51
    .line 52
    const/16 v2, 0x1c

    .line 53
    .line 54
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeAttribute(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 58
    .line 59
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$6;

    .line 60
    .line 61
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$6;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 62
    .line 63
    .line 64
    const/4 v2, 0x6

    .line 65
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 69
    .line 70
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$7;

    .line 71
    .line 72
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$7;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 73
    .line 74
    .line 75
    const/16 v2, 0xc

    .line 76
    .line 77
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 81
    .line 82
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$8;

    .line 83
    .line 84
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$8;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 85
    .line 86
    .line 87
    const/16 v2, 0x11

    .line 88
    .line 89
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 93
    .line 94
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$9;

    .line 95
    .line 96
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$9;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 97
    .line 98
    .line 99
    const/16 v2, 0x16

    .line 100
    .line 101
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 105
    .line 106
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$10;

    .line 107
    .line 108
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$10;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 109
    .line 110
    .line 111
    const/16 v2, 0x2f

    .line 112
    .line 113
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 117
    .line 118
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$11;

    .line 119
    .line 120
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$11;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 121
    .line 122
    .line 123
    const/16 v2, 0x34

    .line 124
    .line 125
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 126
    .line 127
    .line 128
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 129
    .line 130
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$12;

    .line 131
    .line 132
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$12;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 133
    .line 134
    .line 135
    const/16 v2, 0x45

    .line 136
    .line 137
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 138
    .line 139
    .line 140
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 141
    .line 142
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$13;

    .line 143
    .line 144
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$13;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 145
    .line 146
    .line 147
    const/16 v2, 0x46

    .line 148
    .line 149
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 150
    .line 151
    .line 152
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 153
    .line 154
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$14;

    .line 155
    .line 156
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$14;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 157
    .line 158
    .line 159
    const/16 v2, 0x47

    .line 160
    .line 161
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 162
    .line 163
    .line 164
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 165
    .line 166
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$15;

    .line 167
    .line 168
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$15;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 169
    .line 170
    .line 171
    const/16 v2, 0x38

    .line 172
    .line 173
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 174
    .line 175
    .line 176
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 177
    .line 178
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$16;

    .line 179
    .line 180
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$16;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 181
    .line 182
    .line 183
    const/16 v2, 0x39

    .line 184
    .line 185
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 186
    .line 187
    .line 188
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 189
    .line 190
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$17;

    .line 191
    .line 192
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$17;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 193
    .line 194
    .line 195
    const/16 v2, 0x3d

    .line 196
    .line 197
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 198
    .line 199
    .line 200
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 201
    .line 202
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$18;

    .line 203
    .line 204
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$18;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 205
    .line 206
    .line 207
    const/16 v2, 0x3e

    .line 208
    .line 209
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 210
    .line 211
    .line 212
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 213
    .line 214
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$19;

    .line 215
    .line 216
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$19;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 217
    .line 218
    .line 219
    const/16 v2, 0x3a

    .line 220
    .line 221
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 222
    .line 223
    .line 224
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 225
    .line 226
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$20;

    .line 227
    .line 228
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$20;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 229
    .line 230
    .line 231
    const/16 v2, 0x48

    .line 232
    .line 233
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 234
    .line 235
    .line 236
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 237
    .line 238
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$21;

    .line 239
    .line 240
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/BaseActivity$21;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V

    .line 241
    .line 242
    .line 243
    const/16 v2, 0xf

    .line 244
    .line 245
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 246
    .line 247
    .line 248
    sget-object v0, Lcom/apple/android/music/utils/StoreListener;->j:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 249
    .line 250
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/b2;

    .line 251
    .line 252
    const/4 v2, 0x2

    .line 253
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/b2;-><init>(Ljava/lang/Object;I)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 257
    .line 258
    .line 259
    sget-object v0, Lcom/apple/android/music/playback/SleepTimer;->Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 260
    .line 261
    invoke-virtual {v0}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getOnSleepTimerEndedLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$22;

    .line 266
    .line 267
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/activity/BaseActivity$22;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 271
    .line 272
    .line 273
    return-void

    .line 274
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 275
    .line 276
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 277
    .line 278
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    throw p0
.end method

.method public final M0(Loi/a;Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-class v1, Lcom/apple/android/music/social/lightidentity/a;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/apple/android/music/social/lightidentity/a;

    .line 23
    .line 24
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {v0, v1}, Lcom/apple/android/music/social/lightidentity/a;->showLoader(Z)V

    .line 31
    .line 32
    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    invoke-static {v0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-eqz p2, :cond_0

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    if-eqz p2, :cond_0

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const-string p2, "intent_key_open_share_play_dialog_path"

    .line 63
    .line 64
    invoke-virtual {p0, p2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    :cond_0
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/social/lightidentity/a;->h1()V

    .line 72
    .line 73
    .line 74
    :cond_2
    return-void
.end method

.method public final N0()V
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
    new-instance v7, Lcom/apple/android/music/common/activity/w;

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
    invoke-virtual {p0, v5}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final O0()V
    .locals 12

    .line 1
    sget-object v0, LQb/a;->a:LQb/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LQb/a;->h()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    sget-object v2, Lja/c;->a:Lja/c;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-wide/16 v3, 0x0

    .line 27
    .line 28
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    sget-object v6, Lja/c;->P:LO2/e$a;

    .line 33
    .line 34
    invoke-virtual {v2, v6, v5}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Ljava/lang/Number;

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 41
    .line 42
    .line 43
    move-result-wide v5

    .line 44
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 45
    .line 46
    sub-long v5, v0, v5

    .line 47
    .line 48
    invoke-virtual {v2, v5, v6}, Ljava/util/concurrent/TimeUnit;->toDays(J)J

    .line 49
    .line 50
    .line 51
    move-result-wide v5

    .line 52
    const-wide/16 v7, 0x5

    .line 53
    .line 54
    cmp-long v2, v5, v7

    .line 55
    .line 56
    if-gez v2, :cond_1

    .line 57
    .line 58
    :goto_0
    return-void

    .line 59
    :cond_1
    sget-object v2, Lja/c;->c0:Ljava/lang/Long;

    .line 60
    .line 61
    if-eqz v2, :cond_2

    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 64
    .line 65
    .line 66
    move-result-wide v2

    .line 67
    goto :goto_3

    .line 68
    :cond_2
    sget-object v2, Lja/c;->d0:Ljava/lang/Object;

    .line 69
    .line 70
    monitor-enter v2

    .line 71
    :try_start_0
    sget-object v5, Lja/c;->c0:Ljava/lang/Long;

    .line 72
    .line 73
    if-eqz v5, :cond_3

    .line 74
    .line 75
    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    .line 76
    .line 77
    .line 78
    move-result-wide v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    monitor-exit v2

    .line 80
    :goto_1
    move-wide v2, v3

    .line 81
    goto :goto_3

    .line 82
    :catchall_0
    move-exception p0

    .line 83
    goto/16 :goto_9

    .line 84
    .line 85
    :cond_3
    :try_start_1
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    sget-object v6, Lja/c;->Q:LO2/e$a;

    .line 90
    .line 91
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    invoke-virtual {v5, v6, v7}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    check-cast v5, Ljava/lang/Number;

    .line 100
    .line 101
    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    .line 102
    .line 103
    .line 104
    move-result-wide v7

    .line 105
    cmp-long v3, v7, v3

    .line 106
    .line 107
    if-nez v3, :cond_4

    .line 108
    .line 109
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 110
    .line 111
    .line 112
    move-result-wide v3

    .line 113
    sget-object v5, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 114
    .line 115
    const-wide/16 v7, 0x1e

    .line 116
    .line 117
    invoke-virtual {v5, v7, v8}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 118
    .line 119
    .line 120
    move-result-wide v7

    .line 121
    add-long/2addr v3, v7

    .line 122
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    invoke-virtual {v5, v6, v7}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_4
    move-wide v3, v7

    .line 135
    :goto_2
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    sput-object v5, Lja/c;->c0:Ljava/lang/Long;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 140
    .line 141
    monitor-exit v2

    .line 142
    goto :goto_1

    .line 143
    :goto_3
    cmp-long v4, v0, v2

    .line 144
    .line 145
    if-gez v4, :cond_5

    .line 146
    .line 147
    invoke-static {v2, v3}, LBj/a;->c(J)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :cond_5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    if-eqz v2, :cond_6

    .line 156
    .line 157
    goto :goto_4

    .line 158
    :cond_6
    move-object v2, p0

    .line 159
    :goto_4
    new-instance v3, LOf/f;

    .line 160
    .line 161
    new-instance v4, LOf/i;

    .line 162
    .line 163
    invoke-direct {v4, v2}, LOf/i;-><init>(Landroid/content/Context;)V

    .line 164
    .line 165
    .line 166
    invoke-direct {v3, v4}, LOf/f;-><init>(LOf/i;)V

    .line 167
    .line 168
    .line 169
    iget-object v2, v3, LOf/f;->a:LOf/i;

    .line 170
    .line 171
    sget-object v4, LOf/i;->c:LPf/g;

    .line 172
    .line 173
    iget-object v5, v2, LOf/i;->b:Ljava/lang/String;

    .line 174
    .line 175
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v5

    .line 179
    const-string v6, "requestInAppReview (%s)"

    .line 180
    .line 181
    invoke-virtual {v4, v6, v5}, LPf/g;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    iget-object v5, v2, LOf/i;->a:LPf/p;

    .line 185
    .line 186
    const/4 v6, 0x0

    .line 187
    if-nez v5, :cond_9

    .line 188
    .line 189
    new-array v2, v6, [Ljava/lang/Object;

    .line 190
    .line 191
    const/4 v5, 0x6

    .line 192
    const-string v6, "PlayCore"

    .line 193
    .line 194
    invoke-static {v6, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 195
    .line 196
    .line 197
    move-result v5

    .line 198
    if-eqz v5, :cond_7

    .line 199
    .line 200
    iget-object v4, v4, LPf/g;->a:Ljava/lang/String;

    .line 201
    .line 202
    const-string v5, "Play Store app is either not installed or not the official version"

    .line 203
    .line 204
    invoke-static {v4, v5, v2}, LPf/g;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    :cond_7
    new-instance v2, LOf/a;

    .line 208
    .line 209
    new-instance v4, Lcom/google/android/gms/common/api/Status;

    .line 210
    .line 211
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    const/4 v6, -0x1

    .line 216
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 217
    .line 218
    .line 219
    move-result-object v7

    .line 220
    sget-object v8, LQf/a;->a:Ljava/util/HashMap;

    .line 221
    .line 222
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 223
    .line 224
    .line 225
    move-result-object v9

    .line 226
    invoke-virtual {v8, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v10

    .line 230
    if-nez v10, :cond_8

    .line 231
    .line 232
    const-string v8, ""

    .line 233
    .line 234
    goto :goto_5

    .line 235
    :cond_8
    invoke-virtual {v8, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v8

    .line 239
    check-cast v8, Ljava/lang/String;

    .line 240
    .line 241
    sget-object v10, LQf/a;->b:Ljava/util/HashMap;

    .line 242
    .line 243
    invoke-virtual {v10, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v9

    .line 247
    check-cast v9, Ljava/lang/String;

    .line 248
    .line 249
    const-string v10, " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#"

    .line 250
    .line 251
    const-string v11, ")"

    .line 252
    .line 253
    invoke-static {v8, v10, v9, v11}, LI3/d;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v8

    .line 257
    :goto_5
    filled-new-array {v7, v8}, [Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v7

    .line 261
    const-string v8, "Review Error(%d): %s"

    .line 262
    .line 263
    invoke-static {v5, v8, v7}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v5

    .line 267
    const/4 v7, 0x0

    .line 268
    invoke-direct {v4, v6, v5, v7, v7}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 269
    .line 270
    .line 271
    invoke-direct {v2, v4}, Lke/b;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 272
    .line 273
    .line 274
    invoke-static {v2}, LVe/n;->d(Ljava/lang/Exception;)LVe/F;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    goto :goto_7

    .line 279
    :cond_9
    new-instance v4, LVe/l;

    .line 280
    .line 281
    invoke-direct {v4}, LVe/l;-><init>()V

    .line 282
    .line 283
    .line 284
    iget-object v5, v2, LOf/i;->a:LPf/p;

    .line 285
    .line 286
    new-instance v7, LOf/g;

    .line 287
    .line 288
    invoke-direct {v7, v2, v4, v4}, LOf/g;-><init>(LOf/i;LVe/l;LVe/l;)V

    .line 289
    .line 290
    .line 291
    iget-object v8, v5, LPf/p;->f:Ljava/lang/Object;

    .line 292
    .line 293
    monitor-enter v8

    .line 294
    :try_start_2
    iget-object v2, v5, LPf/p;->e:Ljava/util/HashSet;

    .line 295
    .line 296
    invoke-virtual {v2, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    iget-object v2, v4, LVe/l;->a:LVe/F;

    .line 300
    .line 301
    new-instance v9, LO/A0;

    .line 302
    .line 303
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 304
    .line 305
    .line 306
    iput-object v5, v9, LO/A0;->a:Ljava/lang/Object;

    .line 307
    .line 308
    iput-object v4, v9, LO/A0;->b:Ljava/lang/Object;

    .line 309
    .line 310
    invoke-virtual {v2, v9}, LVe/F;->b(LVe/e;)V

    .line 311
    .line 312
    .line 313
    monitor-exit v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 314
    iget-object v2, v5, LPf/p;->f:Ljava/lang/Object;

    .line 315
    .line 316
    monitor-enter v2

    .line 317
    :try_start_3
    iget-object v8, v5, LPf/p;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 318
    .line 319
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 320
    .line 321
    .line 322
    move-result v8

    .line 323
    if-lez v8, :cond_a

    .line 324
    .line 325
    iget-object v8, v5, LPf/p;->b:LPf/g;

    .line 326
    .line 327
    new-array v6, v6, [Ljava/lang/Object;

    .line 328
    .line 329
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 330
    .line 331
    .line 332
    const-string v9, "PlayCore"

    .line 333
    .line 334
    const/4 v10, 0x3

    .line 335
    invoke-static {v9, v10}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 336
    .line 337
    .line 338
    move-result v9

    .line 339
    if-eqz v9, :cond_a

    .line 340
    .line 341
    iget-object v8, v8, LPf/g;->a:Ljava/lang/String;

    .line 342
    .line 343
    const-string v9, "Already connected to the service."

    .line 344
    .line 345
    invoke-static {v8, v9, v6}, LPf/g;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    goto :goto_6

    .line 349
    :catchall_1
    move-exception p0

    .line 350
    goto :goto_8

    .line 351
    :cond_a
    :goto_6
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 352
    new-instance v2, LPf/j;

    .line 353
    .line 354
    invoke-direct {v2, v5, v4, v7}, LPf/j;-><init>(LPf/p;LVe/l;LOf/g;)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v5}, LPf/p;->a()Landroid/os/Handler;

    .line 358
    .line 359
    .line 360
    move-result-object v5

    .line 361
    invoke-virtual {v5, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 362
    .line 363
    .line 364
    iget-object v2, v4, LVe/l;->a:LVe/F;

    .line 365
    .line 366
    :goto_7
    new-instance v4, Lcom/apple/android/music/common/activity/g;

    .line 367
    .line 368
    invoke-direct {v4, p0, v3, v0, v1}, Lcom/apple/android/music/common/activity/g;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;LOf/f;J)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {v2, v4}, LVe/F;->b(LVe/e;)V

    .line 372
    .line 373
    .line 374
    return-void

    .line 375
    :goto_8
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 376
    throw p0

    .line 377
    :catchall_2
    move-exception p0

    .line 378
    :try_start_5
    monitor-exit v8
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 379
    throw p0

    .line 380
    :goto_9
    monitor-exit v2

    .line 381
    throw p0
.end method

.method public final P0()V
    .locals 5

    .line 1
    invoke-static {}, Lq8/G0;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    sget-object v0, LI7/a;->c:LI7/a;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, LI7/a;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object v0, LI7/a;->c:LI7/a;

    .line 17
    .line 18
    :cond_0
    sget-object v0, LI7/a;->c:LI7/a;

    .line 19
    .line 20
    iget-boolean v1, v0, LI7/a;->a:Z

    .line 21
    .line 22
    iget-boolean v0, v0, LI7/a;->b:Z

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    new-instance v0, Ljava/util/ArrayList;

    .line 29
    .line 30
    const/4 v1, 0x2

    .line 31
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 32
    .line 33
    .line 34
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 35
    .line 36
    const v2, 0x7f1405bb

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/Q;

    .line 44
    .line 45
    const/4 v4, 0x2

    .line 46
    invoke-direct {v3, p0, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/Q;-><init>(Ljava/lang/Object;I)V

    .line 47
    .line 48
    .line 49
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 56
    .line 57
    const v2, 0x7f1405ba

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    new-instance v3, Lcom/apple/android/music/common/activity/k;

    .line 65
    .line 66
    const/4 v4, 0x0

    .line 67
    invoke-direct {v3, p0, v4}, Lcom/apple/android/music/common/activity/k;-><init>(Ljava/lang/Object;I)V

    .line 68
    .line 69
    .line 70
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 71
    .line 72
    .line 73
    invoke-static {v0, v1}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    const v2, 0x7f1405bd

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    iput-object v2, v1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 85
    .line 86
    const v2, 0x7f1405bc

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    iput-object v2, v1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 94
    .line 95
    iput-object v0, v1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 96
    .line 97
    new-instance v0, Lcom/apple/android/music/common/activity/l;

    .line 98
    .line 99
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/activity/l;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 100
    .line 101
    .line 102
    iput-object v0, v1, Lcom/apple/android/music/commerce/fragments/b$c;->e:Landroid/content/DialogInterface$OnDismissListener;

    .line 103
    .line 104
    const/4 v0, 0x0

    .line 105
    iput-boolean v0, v1, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 106
    .line 107
    invoke-static {v1}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    const-string v1, "InvoiceDialog"

    .line 116
    .line 117
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    sget-object p0, LI7/a;->c:LI7/a;

    .line 121
    .line 122
    if-nez p0, :cond_1

    .line 123
    .line 124
    new-instance p0, LI7/a;

    .line 125
    .line 126
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 127
    .line 128
    .line 129
    sput-object p0, LI7/a;->c:LI7/a;

    .line 130
    .line 131
    :cond_1
    sget-object p0, LI7/a;->c:LI7/a;

    .line 132
    .line 133
    const/4 v0, 0x1

    .line 134
    iput-boolean v0, p0, LI7/a;->b:Z

    .line 135
    .line 136
    :cond_2
    return-void
.end method

.method public final Q0()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/view/ViewGroup;

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->J0()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1, p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getUseCellularData(Landroid/content/Context;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x0

    .line 21
    const-string v3, "NETWORK_ERROR_TAG"

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-static {p0}, Lgc/d;->e(Landroid/content/Context;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    sget-object v1, LW7/b;->c:LW7/b$c;

    .line 40
    .line 41
    invoke-static {p0, v1, v4, v3, v2}, LW7/b;->a(Landroid/content/Context;Lcom/apple/android/music/model/BaseCollectionItemView;ZLjava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/ViewGroup;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iput-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->u0:Landroid/view/ViewGroup;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    sget-object v1, LW7/b;->a:LW7/b$a;

    .line 49
    .line 50
    invoke-static {p0, v1, v4, v3, v2}, LW7/b;->a(Landroid/content/Context;Lcom/apple/android/music/model/BaseCollectionItemView;ZLjava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/ViewGroup;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    iput-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->u0:Landroid/view/ViewGroup;

    .line 55
    .line 56
    :goto_0
    instance-of v1, p0, Lcom/apple/android/music/common/MainContentActivity;

    .line 57
    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->u0:Landroid/view/ViewGroup;

    .line 61
    .line 62
    const/4 v1, -0x1

    .line 63
    invoke-virtual {v0, p0, v1, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    if-eqz p0, :cond_1

    .line 71
    .line 72
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 73
    .line 74
    .line 75
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 76
    .line 77
    .line 78
    :cond_2
    return-void
.end method

.method public R()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Landroidx/fragment/app/G;->y:Landroidx/fragment/app/o;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroidx/fragment/app/G;->Q()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    :goto_0
    const/4 p0, 0x0

    .line 27
    return p0

    .line 28
    :cond_1
    invoke-virtual {p0}, Le/i;->onBackPressed()V

    .line 29
    .line 30
    .line 31
    const/4 p0, 0x1

    .line 32
    return p0
.end method

.method public final R0(Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/view/ViewGroup;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->J0()V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$b;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/activity/BaseActivity$b;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 15
    .line 16
    .line 17
    sget-object v2, LW7/b;->d:LW7/b$d;

    .line 18
    .line 19
    const-string v3, "RESPONSE_ERROR_TAG"

    .line 20
    .line 21
    invoke-static {p0, v2, p1, v3, v1}, LW7/b;->a(Landroid/content/Context;Lcom/apple/android/music/model/BaseCollectionItemView;ZLjava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/ViewGroup;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->u0:Landroid/view/ViewGroup;

    .line 26
    .line 27
    const/4 p0, -0x1

    .line 28
    invoke-virtual {v0, p1, p0, p0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public final S0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->P0:LNj/J0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LNj/x0;->isActive()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->P0:LNj/J0;

    .line 12
    .line 13
    new-instance v1, Ljava/util/concurrent/CancellationException;

    .line 14
    .line 15
    const-string v2, "Stop listening ML app events."

    .line 16
    .line 17
    invoke-direct {v1, v2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->Q0:LNj/J0;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, LNj/x0;->isActive()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->Q0:LNj/J0;

    .line 34
    .line 35
    new-instance v0, Ljava/util/concurrent/CancellationException;

    .line 36
    .line 37
    const-string v1, "Stop listening to app events."

    .line 38
    .line 39
    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v0}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public final T0(Landroidx/fragment/app/o;)V
    .locals 2

    .line 1
    new-instance v0, Landroidx/lifecycle/e0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Landroidx/lifecycle/e0;-><init>(Landroidx/lifecycle/g0;)V

    .line 4
    .line 5
    .line 6
    const-class p1, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroidx/lifecycle/e0;->a(Ljava/lang/Class;)Landroidx/lifecycle/b0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->K0:Ljava/util/HashSet;

    .line 15
    .line 16
    const-string v0, "<this>"

    .line 17
    .line 18
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    invoke-virtual {p0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Ljava/lang/ref/WeakReference;

    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lcom/apple/android/music/viewmodel/c;

    .line 49
    .line 50
    if-ne v1, p1, :cond_2

    .line 51
    .line 52
    const/4 v1, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    const/4 v1, 0x0

    .line 55
    :goto_0
    if-eqz v1, :cond_1

    .line 56
    .line 57
    return-void

    .line 58
    :cond_3
    :goto_1
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 59
    .line 60
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public U0(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final V0(Landroidx/fragment/app/o;)V
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/e0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Landroidx/lifecycle/e0;-><init>(Landroidx/lifecycle/g0;)V

    .line 4
    .line 5
    .line 6
    const-class p1, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroidx/lifecycle/e0;->a(Ljava/lang/Class;)Landroidx/lifecycle/b0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->K0:Ljava/util/HashSet;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/apple/android/music/viewmodel/c;

    .line 37
    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    return-void
.end method

.method public W0(Z)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Lje/e;->d:Lje/e;

    .line 3
    .line 4
    sget v2, Lje/f;->a:I

    .line 5
    .line 6
    invoke-virtual {v1, p0, v2}, Lje/f;->b(Landroid/content/Context;I)I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    move v1, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v1, v0

    .line 16
    :goto_0
    iget-boolean v3, p0, Lcom/apple/android/music/common/activity/BaseActivity;->w0:Z

    .line 17
    .line 18
    if-eq v1, v3, :cond_1

    .line 19
    .line 20
    move v3, v2

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v3, v0

    .line 23
    :goto_1
    iput-boolean v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->w0:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    if-eqz v3, :cond_2

    .line 26
    .line 27
    if-nez p1, :cond_2

    .line 28
    .line 29
    return v2

    .line 30
    :catch_0
    :cond_2
    return v0
.end method

.method public final X0(ZZZ)V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->setDownloadMode(Z)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->setAddMusicMode(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p3}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->setLibrarySectionEditMode(Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    const-string v1, "factory"

    .line 28
    .line 29
    invoke-static {p2, v1, p1, p2, p3}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-class p2, Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 34
    .line 35
    invoke-static {p2}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-interface {p2}, Lvi/d;->h()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    if-eqz p3, :cond_0

    .line 44
    .line 45
    const-string v1, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 46
    .line 47
    invoke-virtual {v1, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    invoke-virtual {p1, p3, p2}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->interpretState(Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;)Lcom/apple/android/music/library/model/LibraryState;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p1, p2}, Lcom/apple/android/music/library/model/LibraryViewModel;->setLibraryStateLiveData(Lcom/apple/android/music/library/model/LibraryState;)V

    .line 62
    .line 63
    .line 64
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->o0:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 65
    .line 66
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyModeChanged(Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 71
    .line 72
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 73
    .line 74
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p0
.end method

.method public final b0()[I
    .locals 1

    .line 1
    const p0, 0x7f01000c

    .line 2
    .line 3
    .line 4
    const v0, 0x7f01000d

    .line 5
    .line 6
    .line 7
    filled-new-array {p0, v0, p0, v0}, [I

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final c()Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public e0()Z
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->x0()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string v1, "search"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    move-object v1, p0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 21
    .line 22
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 23
    .line 24
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 25
    .line 26
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;->BACK:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;->getActionDetail()Ljava/util/HashMap;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    move-object v1, p0

    .line 36
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    const/4 p0, 0x0

    .line 40
    invoke-virtual {v1, p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->j0(Landroid/content/Intent;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lcom/apple/android/music/utils/StoreListener;->a:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 44
    .line 45
    sget-object p0, Lcom/apple/android/music/utils/StoreListener$a;->DISMISS_DIALOGS:Lcom/apple/android/music/utils/StoreListener$a;

    .line 46
    .line 47
    const-string v0, "value"

    .line 48
    .line 49
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    sget-object v0, Lcom/apple/android/music/utils/StoreListener;->f:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 56
    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    invoke-virtual {v0, p0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->postEvent(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    const/4 p0, 0x0

    .line 63
    return p0
.end method

.method public g0(Lcom/apple/android/music/storeapi/model/Error;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->g0(Lcom/apple/android/music/storeapi/model/Error;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->sendRegistrationToServer(Landroid/content/Context;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final getIdForDownloadProgress()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getMetricImpressionLogger()LN8/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->isMetricEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->z0:LN8/d;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->y0:LN8/d;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    const/4 p0, 0x0

    .line 16
    return-object p0
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->getMetricPageType()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->getMetricPageId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->getMetricPageType()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, "_"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->getMetricPageId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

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

.method public getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/metrics/b;->n()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getMetricPageDetails()Ljava/util/HashMap;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getMetricPageSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->J0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 2
    .line 3
    const/4 v0, 0x6

    .line 4
    const-class v1, Ljava/lang/String;

    .line 5
    .line 6
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/String;

    .line 11
    .line 12
    return-object p0
.end method

.method public getRefApp()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getRefUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public h0(LI7/b;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, LI7/b;->b()Z

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, LI7/b;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/16 v0, 0xa

    .line 14
    .line 15
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public isMetricEnabled()Z
    .locals 0

    .line 1
    instance-of p0, p0, Lcom/apple/android/music/common/MainContentActivity;

    .line 2
    .line 3
    xor-int/lit8 p0, p0, 0x1

    .line 4
    .line 5
    return p0
.end method

.method public isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isPageReadyForMetric()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final k(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
.end method

.method public final o(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    instance-of p0, p2, LM9/t;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    check-cast p2, LM9/t;

    .line 9
    .line 10
    iget-object p0, p2, LM9/t;->a:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getProfileImage()Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 7

    .line 1
    const/16 v0, 0x3e9

    .line 2
    .line 3
    if-eq p1, v0, :cond_6

    .line 4
    .line 5
    const/16 v0, 0x3ef

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_5

    .line 10
    .line 11
    :cond_0
    const/16 v0, 0x1333

    .line 12
    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    const-string v0, "activity"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroid/app/ActivityManager;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/app/ActivityManager;->isBackgroundRestricted()Z

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/app/ActivityManager;->isBackgroundRestricted()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_b

    .line 31
    .line 32
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    sget-object v2, Lja/c;->a:Lja/c;

    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sget-object v1, Lja/c;->H:LO2/e$a;

    .line 50
    .line 51
    invoke-virtual {v2, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_7

    .line 55
    .line 56
    :cond_1
    const/16 v0, 0x21

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    if-ne p1, v0, :cond_2

    .line 60
    .line 61
    invoke-static {}, LR6/b;->g()V

    .line 62
    .line 63
    .line 64
    const-string v0, "BaseActivity"

    .line 65
    .line 66
    const-string v2, "Log file sucessfully sent"

    .line 67
    .line 68
    invoke-static {v0, v2, v1}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 69
    .line 70
    .line 71
    goto/16 :goto_7

    .line 72
    .line 73
    :cond_2
    const/16 v0, 0x3eb

    .line 74
    .line 75
    if-ne p1, v0, :cond_4

    .line 76
    .line 77
    sget-object v0, Lcom/apple/android/music/utils/StoreListener;->e:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 78
    .line 79
    if-eqz v0, :cond_3

    .line 80
    .line 81
    invoke-virtual {v0}, Landroidx/lifecycle/H;->hasActiveObservers()Z

    .line 82
    .line 83
    .line 84
    :cond_3
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    sget-object v0, Lcom/apple/android/music/utils/StoreListener;->l:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 88
    .line 89
    if-eqz v0, :cond_b

    .line 90
    .line 91
    invoke-virtual {v0, p3}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->postEvent(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    goto/16 :goto_7

    .line 95
    .line 96
    :cond_4
    const/16 v0, 0x70

    .line 97
    .line 98
    if-ne p1, v0, :cond_b

    .line 99
    .line 100
    :try_start_0
    sget-object v0, Lua/c;->d:Lua/c;

    .line 101
    .line 102
    invoke-virtual {v0}, Lua/c;->a()Lua/a;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v2}, Lua/a;->a()I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    new-instance v3, Landroid/media/audiofx/Equalizer;

    .line 111
    .line 112
    invoke-direct {v3, v1, v2}, Landroid/media/audiofx/Equalizer;-><init>(II)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3}, Landroid/media/audiofx/Equalizer;->getProperties()Landroid/media/audiofx/Equalizer$Settings;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    monitor-enter v0
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 120
    :try_start_1
    invoke-virtual {v0}, Lua/c;->b()V

    .line 121
    .line 122
    .line 123
    iget-object v4, v0, Lua/c;->b:Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 126
    .line 127
    .line 128
    iget-object v4, v0, Lua/c;->b:Ljava/util/ArrayList;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 129
    .line 130
    :try_start_2
    monitor-exit v0

    .line 131
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    if-eqz v4, :cond_b

    .line 140
    .line 141
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    check-cast v4, Lua/a;

    .line 146
    .line 147
    invoke-virtual {v4}, Lua/a;->a()I

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    if-ne v5, v2, :cond_5

    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_5
    new-instance v5, Landroid/media/audiofx/Equalizer;

    .line 155
    .line 156
    invoke-virtual {v4}, Lua/a;->a()I

    .line 157
    .line 158
    .line 159
    move-result v6

    .line 160
    invoke-direct {v5, v1, v6}, Landroid/media/audiofx/Equalizer;-><init>(II)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v5, v3}, Landroid/media/audiofx/Equalizer;->setProperties(Landroid/media/audiofx/Equalizer$Settings;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4}, Lua/a;->a()I
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0

    .line 167
    .line 168
    .line 169
    goto :goto_0

    .line 170
    :catch_0
    move-exception v0

    .line 171
    goto :goto_1

    .line 172
    :catch_1
    move-exception v0

    .line 173
    goto :goto_2

    .line 174
    :catch_2
    move-exception v0

    .line 175
    goto :goto_3

    .line 176
    :catch_3
    move-exception v0

    .line 177
    goto :goto_4

    .line 178
    :catchall_0
    move-exception v1

    .line 179
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 180
    :try_start_4
    throw v1
    :try_end_4
    .catch Ljava/lang/IllegalStateException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_0

    .line 181
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    goto/16 :goto_7

    .line 185
    .line 186
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    goto/16 :goto_7

    .line 190
    .line 191
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    goto/16 :goto_7

    .line 195
    .line 196
    :goto_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    goto/16 :goto_7

    .line 200
    .line 201
    :cond_6
    :goto_5
    const/4 v0, -0x1

    .line 202
    if-ne p2, v0, :cond_b

    .line 203
    .line 204
    if-eqz p3, :cond_7

    .line 205
    .line 206
    const-string v0, "key_needs_family_setup"

    .line 207
    .line 208
    invoke-virtual {p3, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-eqz v1, :cond_7

    .line 213
    .line 214
    iput-object p3, p0, Lcom/apple/android/music/common/activity/BaseActivity;->F0:Landroid/content/Intent;

    .line 215
    .line 216
    goto :goto_6

    .line 217
    :cond_7
    if-eqz p3, :cond_8

    .line 218
    .line 219
    const-string v0, "key_close_goto_url"

    .line 220
    .line 221
    invoke-virtual {p3, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_8

    .line 226
    .line 227
    iput-object p3, p0, Lcom/apple/android/music/common/activity/BaseActivity;->F0:Landroid/content/Intent;

    .line 228
    .line 229
    goto :goto_6

    .line 230
    :cond_8
    const/4 v0, 0x0

    .line 231
    :goto_6
    if-eqz v0, :cond_b

    .line 232
    .line 233
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    const-string v2, "InvoiceDialog"

    .line 238
    .line 239
    invoke-virtual {v1, v2}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    invoke-virtual {v1, v2}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    if-eqz v1, :cond_a

    .line 255
    .line 256
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    const-string v4, "factory"

    .line 269
    .line 270
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    const-string v4, "defaultCreationExtras"

    .line 274
    .line 275
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    new-instance v4, Lu3/d;

    .line 279
    .line 280
    invoke-direct {v4, v1, v2, v3}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 281
    .line 282
    .line 283
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 284
    .line 285
    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    if-eqz v2, :cond_9

    .line 294
    .line 295
    const-string v3, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 296
    .line 297
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    invoke-virtual {v4, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    check-cast v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 306
    .line 307
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/ActivityViewModel;->pushPostInvoiceAction(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    goto :goto_7

    .line 311
    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 312
    .line 313
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 314
    .line 315
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    throw p0

    .line 319
    :cond_a
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->z0(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    :cond_b
    :goto_7
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 323
    .line 324
    .line 325
    return-void
.end method

.method public onContentChanged()V
    .locals 1

    .line 1
    const v0, 0x7f0a0165

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->p0:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->v0()V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->N0:Z

    .line 17
    .line 18
    invoke-static {}, LC3/k;->e()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-super {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-string v3, "factory"

    .line 18
    .line 19
    invoke-static {v1, v3, p1, v1, v2}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-class v1, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 24
    .line 25
    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    if-eqz v2, :cond_7

    .line 34
    .line 35
    const-string v3, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 36
    .line 37
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {p1, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 46
    .line 47
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->o0:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 48
    .line 49
    new-instance p1, Lcom/apple/android/music/common/activity/BaseActivity$a;

    .line 50
    .line 51
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/activity/BaseActivity$a;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 52
    .line 53
    .line 54
    iget-object v1, p0, Lk2/f;->a:Landroidx/lifecycle/D;

    .line 55
    .line 56
    invoke-virtual {v1, p1}, Landroidx/lifecycle/D;->a(Landroidx/lifecycle/B;)V

    .line 57
    .line 58
    .line 59
    new-instance p1, Lcom/apple/android/music/common/activity/BaseActivity$2;

    .line 60
    .line 61
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/activity/BaseActivity$2;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->O0:Landroidx/lifecycle/K;

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->L0()V

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Lmb/b;

    .line 88
    .line 89
    invoke-virtual {p1, p0}, Lmb/b;->b(Landroid/content/Context;)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    const/4 v2, 0x0

    .line 94
    if-nez p1, :cond_0

    .line 95
    .line 96
    move-object p1, v2

    .line 97
    goto :goto_0

    .line 98
    :cond_0
    new-instance p1, LLa/a;

    .line 99
    .line 100
    invoke-direct {p1}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    new-instance v4, Landroid/content/IntentFilter;

    .line 108
    .line 109
    const-string v5, "android.net.conn.RESTRICT_BACKGROUND_CHANGED"

    .line 110
    .line 111
    invoke-direct {v4, v5}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v3, p1, v4}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 115
    .line 116
    .line 117
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->L0:LLa/a;

    .line 118
    .line 119
    invoke-static {}, Lgc/g;->a()V

    .line 120
    .line 121
    .line 122
    new-instance p1, Lgc/f;

    .line 123
    .line 124
    invoke-direct {p1}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 125
    .line 126
    .line 127
    new-instance v3, Landroid/content/IntentFilter;

    .line 128
    .line 129
    invoke-direct {v3}, Landroid/content/IntentFilter;-><init>()V

    .line 130
    .line 131
    .line 132
    const-string v4, "android.intent.action.MEDIA_MOUNTED"

    .line 133
    .line 134
    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    const-string v4, "android.intent.action.MEDIA_UNMOUNTED"

    .line 138
    .line 139
    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    const-string v4, "android.intent.action.MEDIA_REMOVED"

    .line 143
    .line 144
    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    const-string v4, "android.intent.action.MEDIA_EJECT"

    .line 148
    .line 149
    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    const-string v4, "android.intent.action.MEDIA_BAD_REMOVAL"

    .line 153
    .line 154
    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    const-string v4, "android.intent.action.MEDIA_SHARED"

    .line 158
    .line 159
    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    const-string v4, "android.intent.action.MEDIA_NOFS"

    .line 163
    .line 164
    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    const-string v4, "file"

    .line 168
    .line 169
    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-virtual {v4, p1, v3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 177
    .line 178
    .line 179
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->M0:Lgc/f;

    .line 180
    .line 181
    new-instance p1, LN8/d;

    .line 182
    .line 183
    invoke-direct {p1}, LN8/d;-><init>()V

    .line 184
    .line 185
    .line 186
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->y0:LN8/d;

    .line 187
    .line 188
    new-instance p1, Landroid/os/Handler;

    .line 189
    .line 190
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 191
    .line 192
    .line 193
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->v0:Landroid/os/Handler;

    .line 194
    .line 195
    invoke-static {}, Lt8/e;->a()Lt8/e;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->q0:Lt8/e;

    .line 200
    .line 201
    const/4 p1, 0x3

    .line 202
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setVolumeControlStream(I)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    const-string v4, "url"

    .line 210
    .line 211
    invoke-virtual {v3, v4}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 212
    .line 213
    .line 214
    move-result v5

    .line 215
    if-eqz v5, :cond_1

    .line 216
    .line 217
    iget-object v5, p0, Lcom/apple/android/music/common/activity/BaseActivity;->J0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 218
    .line 219
    const/4 v6, 0x6

    .line 220
    invoke-virtual {v3, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    invoke-interface {v5, v6, v4}, Lcom/apple/android/music/viewmodel/b;->setAttributeValue(ILjava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    :cond_1
    const-string v4, "content_uri"

    .line 228
    .line 229
    invoke-virtual {v3, v4}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 230
    .line 231
    .line 232
    move-result v5

    .line 233
    if-eqz v5, :cond_2

    .line 234
    .line 235
    invoke-virtual {v3, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    goto :goto_1

    .line 239
    :cond_2
    const-string v4, "original_url"

    .line 240
    .line 241
    invoke-virtual {v3, v4}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 242
    .line 243
    .line 244
    move-result v5

    .line 245
    if-eqz v5, :cond_3

    .line 246
    .line 247
    invoke-virtual {v3, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    :cond_3
    :goto_1
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    invoke-virtual {v3, p0}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    const/4 v4, 0x0

    .line 259
    if-nez v3, :cond_4

    .line 260
    .line 261
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 262
    .line 263
    .line 264
    move-result-object v3

    .line 265
    invoke-virtual {v3, v4, p0, v4}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 266
    .line 267
    .line 268
    :cond_4
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->W0(Z)Z

    .line 269
    .line 270
    .line 271
    iget-boolean v3, p0, Lcom/apple/android/music/common/activity/BaseActivity;->w0:Z

    .line 272
    .line 273
    if-eqz v3, :cond_6

    .line 274
    .line 275
    :try_start_0
    invoke-static {p0}, Lce/b;->e(Landroid/content/Context;)Lce/b;

    .line 276
    .line 277
    .line 278
    move-result-object v3

    .line 279
    invoke-virtual {v3}, Lce/b;->c()Lce/j;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 284
    .line 285
    .line 286
    const-string v5, "Must be called from the main thread."

    .line 287
    .line 288
    invoke-static {v5}, Lne/m;->d(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    const-class v5, Lce/i;

    .line 292
    .line 293
    invoke-virtual {v3, p0, v5}, Lce/j;->a(Lce/k;Ljava/lang/Class;)V

    .line 294
    .line 295
    .line 296
    invoke-static {p0}, Lce/b;->e(Landroid/content/Context;)Lce/b;

    .line 297
    .line 298
    .line 299
    move-result-object v3

    .line 300
    invoke-virtual {v3}, Lce/b;->c()Lce/j;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    invoke-virtual {v3}, Lce/j;->c()Lce/e;

    .line 305
    .line 306
    .line 307
    move-result-object v3

    .line 308
    if-eqz v3, :cond_5

    .line 309
    .line 310
    invoke-virtual {v3}, Lce/i;->c()Z

    .line 311
    .line 312
    .line 313
    move-result v3

    .line 314
    if-eqz v3, :cond_5

    .line 315
    .line 316
    move v3, v0

    .line 317
    goto :goto_2

    .line 318
    :cond_5
    move v3, v4

    .line 319
    :goto_2
    iput-boolean v3, p0, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 320
    .line 321
    goto :goto_3

    .line 322
    :catch_0
    iput-boolean v4, p0, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z

    .line 323
    .line 324
    iput-boolean v4, p0, Lcom/apple/android/music/common/activity/BaseActivity;->w0:Z

    .line 325
    .line 326
    :cond_6
    :goto_3
    new-instance v3, Lcom/apple/android/music/common/f;

    .line 327
    .line 328
    sget-object v4, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 329
    .line 330
    iget-object v5, p0, Lcom/apple/android/music/common/activity/BaseActivity;->G0:LAh/a;

    .line 331
    .line 332
    invoke-direct {v3, p0, v4, v5}, Lcom/apple/android/music/common/f;-><init>(Landroidx/lifecycle/C;Landroidx/lifecycle/u$b;LAh/a;)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v1, v3}, Landroidx/lifecycle/D;->a(Landroidx/lifecycle/B;)V

    .line 336
    .line 337
    .line 338
    sget v1, Lk/f;->b:I

    .line 339
    .line 340
    iput v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->H0:I

    .line 341
    .line 342
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->S0()V

    .line 343
    .line 344
    .line 345
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 346
    .line 347
    sget-object v1, LUj/q;->a:LOj/e;

    .line 348
    .line 349
    const-string v3, "dispatcher"

    .line 350
    .line 351
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    invoke-static {v1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    new-instance v3, Lcom/apple/android/music/common/activity/x;

    .line 359
    .line 360
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/activity/x;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 361
    .line 362
    .line 363
    sget-object v4, LP9/f;->a:LP9/f;

    .line 364
    .line 365
    new-instance v4, LP9/h;

    .line 366
    .line 367
    invoke-direct {v4, v3, v2}, LP9/h;-><init>(Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 368
    .line 369
    .line 370
    invoke-static {v1, v2, v2, v4, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 371
    .line 372
    .line 373
    move-result-object p1

    .line 374
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->P0:LNj/J0;

    .line 375
    .line 376
    new-instance p1, LFi/e;

    .line 377
    .line 378
    invoke-direct {p1, p0, v0}, LFi/e;-><init>(Ljava/lang/Object;I)V

    .line 379
    .line 380
    .line 381
    invoke-static {v1, p1}, LP9/f;->b(LNj/G;Loi/l;)LNj/J0;

    .line 382
    .line 383
    .line 384
    move-result-object p1

    .line 385
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->Q0:LNj/J0;

    .line 386
    .line 387
    return-void

    .line 388
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 389
    .line 390
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 391
    .line 392
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    throw p0
.end method

.method public final onCreateOptionsMenu(Landroid/view/Menu;)Z
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->E0:Landroid/view/Menu;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->w0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lk/d;->getMenuInflater()Landroid/view/MenuInflater;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->w0()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {v0, v1, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->E0:Landroid/view/Menu;

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreateOptionsMenu(Landroid/view/Menu;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Lk/d;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->w0:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {p0}, Lce/b;->e(Landroid/content/Context;)Lce/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lce/b;->c()Lce/j;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    const-string v1, "Must be called from the main thread."

    .line 20
    .line 21
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-class v1, Lce/i;

    .line 25
    .line 26
    invoke-virtual {v0, p0, v1}, Lce/j;->e(Lce/k;Ljava/lang/Class;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->L0:LLa/a;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->L0:LLa/a;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->M0:Lgc/f;

    .line 52
    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    invoke-static {}, Lgc/g;->a()V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->M0:Lgc/f;

    .line 59
    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->K0:Ljava/util/HashSet;

    .line 70
    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 74
    .line 75
    .line 76
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->S0()V

    .line 77
    .line 78
    .line 79
    const/4 v0, 0x0

    .line 80
    iput-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 81
    .line 82
    iput-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->J0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 83
    .line 84
    iput-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->z0:LN8/d;

    .line 85
    .line 86
    return-void
.end method

.method public final onDownloadEventData(Lt8/b;Ljava/lang/Object;)V
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 2
    .line 3
    new-instance p0, Lcom/apple/android/music/figarometrics/events/DownloadCompleteEvent;

    .line 4
    .line 5
    invoke-direct {p0, p2}, Lcom/apple/android/music/figarometrics/events/DownloadCompleteEvent;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1, p0}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onDownloadProgressChanged(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public onDownloadStateChanged(Lt8/b;Lt8/d;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->D0:Landroid/view/MenuItem;

    .line 5
    .line 6
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->D0:Landroid/view/MenuItem;

    .line 10
    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    sget-object v0, Lt8/d;->SERVICE_DOWNLOAD_START:Lt8/d;

    .line 19
    .line 20
    if-eq p2, v0, :cond_0

    .line 21
    .line 22
    sget-object v0, Lt8/d;->SERVICE_COMPLETE_ALL_UI:Lt8/d;

    .line 23
    .line 24
    if-eq p2, v0, :cond_0

    .line 25
    .line 26
    sget-object v0, Lt8/d;->SERVICE_COMPLETE_ALL:Lt8/d;

    .line 27
    .line 28
    if-eq p2, v0, :cond_0

    .line 29
    .line 30
    sget-object v0, Lt8/d;->SERVICE_CANCEL_ALL:Lt8/d;

    .line 31
    .line 32
    if-ne p2, v0, :cond_1

    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->E0:Landroid/view/Menu;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->onPrepareOptionsMenu(Landroid/view/Menu;)Z

    .line 39
    .line 40
    .line 41
    :cond_1
    sget-object v0, Lt8/d;->SERVER_ERROR_3770:Lt8/d;

    .line 42
    .line 43
    if-ne p2, v0, :cond_3

    .line 44
    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    new-instance v0, Ljava/util/HashMap;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v1, "adamId"

    .line 53
    .line 54
    invoke-virtual {p1}, Lt8/b;->getId()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const/4 v0, 0x0

    .line 63
    :goto_0
    new-instance p1, Lcom/apple/android/music/utils/K0;

    .line 64
    .line 65
    const-string v1, "korAgeVerificationUrl"

    .line 66
    .line 67
    invoke-direct {p1, v1}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->x0()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iput-object v1, p1, Lcom/apple/android/music/utils/K0;->c:Ljava/lang/String;

    .line 75
    .line 76
    const-string v1, ""

    .line 77
    .line 78
    iput-object v1, p1, Lcom/apple/android/music/utils/K0;->b:Ljava/lang/String;

    .line 79
    .line 80
    iput-object v0, p1, Lcom/apple/android/music/utils/K0;->d:Ljava/util/HashMap;

    .line 81
    .line 82
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    sget-object p0, Lt8/d;->SERVICE_COMPLETE_ALL_UI:Lt8/d;

    .line 86
    .line 87
    if-eq p2, p0, :cond_5

    .line 88
    .line 89
    sget-object p0, Lt8/d;->SERVICE_COMPLETE_ALL:Lt8/d;

    .line 90
    .line 91
    if-eq p2, p0, :cond_5

    .line 92
    .line 93
    sget-object p0, Lt8/d;->SERVICE_CANCEL_ALL:Lt8/d;

    .line 94
    .line 95
    if-ne p2, p0, :cond_4

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_4
    return-void

    .line 99
    :cond_5
    :goto_1
    sget-object p0, Lja/J;->a:Lja/J;

    .line 100
    .line 101
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 109
    .line 110
    sget-object p2, Lja/J;->j:LO2/e$a;

    .line 111
    .line 112
    invoke-virtual {p0, p2, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/commerce/events/OpenAppInternalUriEvent;)V
    .locals 1

    .line 29
    iget-object v0, p1, Lcom/apple/android/music/commerce/events/OpenAppInternalUriEvent;->a:Landroid/net/Uri;

    .line 30
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 31
    iget-object p1, p1, Lcom/apple/android/music/commerce/events/OpenAppInternalUriEvent;->a:Landroid/net/Uri;

    const/4 v0, 0x1

    invoke-static {p0, p1, v0}, Lcom/apple/android/music/utils/c1;->a(Landroid/content/Context;Landroid/net/Uri;Z)LM9/s$a;

    move-result-object p1

    .line 32
    invoke-static {p0, p1}, LM9/s;->a(Landroid/content/Context;LM9/s$a;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 33
    iget-object p1, p1, LM9/s$a;->b:Landroid/content/Intent;

    const/4 v0, 0x0

    .line 34
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->s0(Landroid/content/Intent;I)V

    :cond_0
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/commerce/events/ShowStorePageEvent;)V
    .locals 2

    .line 35
    iget-object v0, p1, Lcom/apple/android/music/commerce/events/ShowStorePageEvent;->b:Ljava/lang/String;

    .line 36
    const-string v1, "banner"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    iget-object v1, p1, Lcom/apple/android/music/commerce/events/ShowStorePageEvent;->a:Ljava/lang/String;

    if-eqz v0, :cond_0

    const-string v0, "welcome-carrier"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 37
    invoke-static {}, LD1/v;->e()Llb/b;

    invoke-static {}, Llb/b;->c()LPb/a;

    move-result-object p1

    new-instance v0, Lcom/apple/android/music/common/activity/h;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/common/activity/h;-><init>(Ljava/lang/Object;I)V

    .line 38
    iput-object v0, p1, LPb/a;->b:Lw2/a;

    .line 39
    new-instance p0, Lcom/apple/android/music/common/activity/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 40
    iput-object p0, p1, LPb/a;->c:Lw2/a;

    .line 41
    invoke-virtual {p1}, LPb/a;->b()V

    return-void

    .line 42
    :cond_0
    new-instance v0, Lcom/apple/android/music/utils/K0;

    invoke-direct {v0, v1}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 43
    iget-object v1, p1, Lcom/apple/android/music/commerce/events/ShowStorePageEvent;->b:Ljava/lang/String;

    iput-object v1, v0, Lcom/apple/android/music/utils/K0;->b:Ljava/lang/String;

    .line 44
    iget-object p1, p1, Lcom/apple/android/music/commerce/events/ShowStorePageEvent;->c:Ljava/util/HashMap;

    iput-object p1, v0, Lcom/apple/android/music/utils/K0;->d:Ljava/util/HashMap;

    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->x0()Ljava/lang/String;

    move-result-object p1

    .line 46
    iput-object p1, v0, Lcom/apple/android/music/utils/K0;->c:Ljava/lang/String;

    .line 47
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/common/event/ShowSongRevokedDialogEvent;)V
    .locals 1

    .line 110
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    const/4 v0, 0x0

    .line 111
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    const v0, 0x7f140ad8

    .line 112
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 113
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 114
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/download/data/DownloadConstraintError;)V
    .locals 2

    .line 98
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x1

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 99
    invoke-static {v1, p1, v0, v1}, LF9/o;->k(Ljava/lang/String;IZLcom/apple/android/music/model/BaseContentItem;)LM6/d;

    move-result-object p1

    .line 100
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 101
    :cond_0
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 102
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    move-result-object p1

    .line 103
    invoke-static {}, Lyh/a;->a()Lzh/l;

    move-result-object v0

    invoke-virtual {p1, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    move-result-object p1

    new-instance v0, LJ3/g;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, LJ3/g;-><init>(Ljava/lang/Object;I)V

    new-instance v1, Lcom/apple/android/music/common/D0;

    .line 104
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 105
    invoke-virtual {v1}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    move-result-object v1

    .line 106
    invoke-virtual {p1, v0, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    move-result-object p1

    .line 107
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->G0:LAh/a;

    invoke-virtual {p0, p1}, LAh/a;->c(LAh/b;)Z

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;)V
    .locals 1

    .line 115
    invoke-virtual {p1}, Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;->a()LDh/b;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 116
    :try_start_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p1, v0, p0}, LDh/b;->a(Ljava/io/Serializable;Ljava/lang/Object;)V

    .line 117
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->q0:Lt8/e;

    invoke-interface {p1, v0, p0}, LDh/b;->a(Ljava/io/Serializable;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    .line 118
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/download/events/ExternalSDCardUnmountedEvent;)V
    .locals 2

    .line 2
    iget-boolean p1, p1, Lcom/apple/android/music/download/events/ExternalSDCardUnmountedEvent;->a:Z

    if-eqz p1, :cond_0

    const p1, 0x7f14052b

    .line 3
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 4
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$c;

    invoke-direct {v0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    const v1, 0x7f14052c

    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 5
    iput-object v1, v0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 6
    iput-object p1, v0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    :cond_0
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/download/events/OutOfStorageEvent;)V
    .locals 2

    .line 119
    invoke-static {}, Lja/J;->a()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f03000f

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    aget-object v0, v0, v1

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const p1, 0x7f140485

    .line 120
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const p1, 0x7f140484

    .line 121
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 122
    :goto_0
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$c;

    invoke-direct {v0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    const v1, 0x7f140486

    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 123
    iput-object v1, v0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 124
    iput-object p1, v0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 125
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/download/events/ShowDownloadExplicitDialog;)V
    .locals 1

    .line 97
    sget-object p1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    sget-object v0, Lcom/apple/android/music/utils/i$b;->DOWNLOAD:Lcom/apple/android/music/utils/i$b;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0, v0}, Lcom/apple/android/music/utils/i;->D(Landroid/content/Context;Lcom/apple/android/music/utils/i$b;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/ConnectedToCellularEvent;)V
    .locals 1

    .line 126
    iget-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->u0:Landroid/view/ViewGroup;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object p1

    const-string v0, "NETWORK_ERROR_TAG"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 127
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->I0()V

    :cond_0
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/ConnectedToWifiEvent;)V
    .locals 1

    .line 128
    iget-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->u0:Landroid/view/ViewGroup;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object p1

    const-string v0, "NETWORK_ERROR_TAG"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 129
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->I0()V

    :cond_0
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/FuseCancelSubscriptionEvent;)V
    .locals 7

    .line 137
    sget-object p1, Lcom/apple/android/music/commerce/fragments/b$e;->HORIZONTAL:Lcom/apple/android/music/commerce/fragments/b$e;

    const v0, 0x7f140af8

    .line 138
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    const v1, 0x7f140af7

    .line 139
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 140
    new-instance v2, Ljava/util/ArrayList;

    const/4 v3, 0x1

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 141
    new-instance v4, Lcom/apple/android/music/commerce/fragments/b$d;

    const v5, 0x7f1400ee

    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x0

    invoke-direct {v4, v5, v6}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 142
    new-instance v4, Lcom/apple/android/music/commerce/fragments/b$d;

    const v5, 0x7f1405cd

    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    new-instance v6, Lcom/apple/android/music/common/activity/BaseActivity$c;

    invoke-direct {v6, p0}, Lcom/apple/android/music/common/activity/BaseActivity$c;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;)V

    invoke-direct {v4, v5, v6}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 143
    invoke-static {v2, v4}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    move-result-object v4

    .line 144
    iput-object v0, v4, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 145
    iput-object v1, v4, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 146
    iput-object v2, v4, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 147
    iput-boolean v3, v4, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    if-eqz p1, :cond_0

    .line 148
    iput-object p1, v4, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 149
    :cond_0
    invoke-virtual {p0, v4}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/FuseEvictionAlertCustomMessageEvent;)V
    .locals 9

    .line 10
    iget-object p1, p1, Lcom/apple/android/music/events/FuseEvictionAlertCustomMessageEvent;->a:Lcom/apple/android/music/model/notifications/Payload;

    if-nez p1, :cond_0

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->N0()V

    return-void

    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getTitle()Ljava/lang/String;

    move-result-object v0

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getText()Ljava/lang/String;

    move-result-object v1

    .line 14
    sget-object v2, Lcom/apple/android/music/commerce/fragments/b$e;->HORIZONTAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 15
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/Payload;->getButtons()Ljava/util/List;

    move-result-object v4

    if-eqz v4, :cond_1

    .line 17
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

    .line 18
    invoke-virtual {v4}, Lcom/apple/android/music/model/notifications/Button;->getTitle()Ljava/lang/String;

    move-result-object v5

    .line 19
    invoke-virtual {v4}, Lcom/apple/android/music/model/notifications/Button;->getClientActionDeepLink()Ljava/lang/String;

    move-result-object v6

    .line 20
    new-instance v7, Lcom/apple/android/music/commerce/fragments/b$d;

    new-instance v8, Lcom/apple/android/music/common/activity/v;

    invoke-direct {v8, p0, v4, v6}, Lcom/apple/android/music/common/activity/v;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/notifications/Button;Ljava/lang/String;)V

    invoke-direct {v7, v5, v8}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 21
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 22
    :cond_1
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 23
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 24
    iput-object v1, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 25
    iput-object v3, p1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    if-eqz v2, :cond_2

    .line 27
    iput-object v2, p1, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 28
    :cond_2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/FuseEvictionAlertEvent;)V
    .locals 0

    .line 167
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->N0()V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/FusePUEvent;)V
    .locals 5

    .line 153
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 154
    iget-object p1, p1, Lcom/apple/android/music/events/FusePUEvent;->a:Lcom/apple/android/music/model/notifications/PUPayload;

    .line 155
    sget-object v0, Lja/a1;->a:Lja/a1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lja/a1;->j()Lja/E0;

    move-result-object v1

    sget-object v2, Lja/a1;->m:LO2/e$a;

    const-string v3, ""

    invoke-virtual {v1, v2, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 156
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    if-eqz p1, :cond_1

    .line 157
    sget-object v2, LQb/a;->a:LQb/a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LQb/a;->h()Z

    move-result v2

    if-eqz v2, :cond_1

    if-eqz v1, :cond_1

    .line 158
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    move-result v1

    mul-int/lit16 v1, v1, 0x3e8

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v2

    const/4 v3, 0x6

    invoke-virtual {v2, v3}, Ljava/util/Calendar;->get(I)I

    move-result v2

    add-int/2addr v2, v1

    .line 159
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lja/a1;->j()Lja/E0;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v3, Lja/a1;->l:LO2/e$a;

    invoke-virtual {v0, v3, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    .line 160
    invoke-static {}, Lja/a1;->j()Lja/E0;

    move-result-object v1

    const/4 v3, 0x0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    sget-object v4, Lja/a1;->n:LO2/e$a;

    invoke-virtual {v1, v4, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    if-gt v2, v1, :cond_0

    if-eqz v0, :cond_1

    .line 161
    :cond_0
    invoke-static {}, Lja/a1;->j()Lja/E0;

    move-result-object v0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v4, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 162
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/PUPayload;->getPriceChangeSkuId()Ljava/lang/String;

    .line 163
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 164
    const-string v1, "sku_id"

    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/PUPayload;->getPriceChangeSkuId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const p1, 0x7f0a08ed

    .line 165
    invoke-static {p0, p1, v0}, LM9/p;->b(Landroid/content/Context;ILandroid/os/Bundle;)V

    :cond_1
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/RecentlyPlayedUpdateEvent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/SnackBarEvent;)V
    .locals 6

    .line 64
    iget-object v0, p1, Lcom/apple/android/music/events/SnackBarEvent;->f:Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 65
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View$OnClickListener;

    goto :goto_0

    :cond_0
    move-object v0, v1

    .line 66
    :goto_0
    iget-object v2, p1, Lcom/apple/android/music/events/SnackBarEvent;->b:Ljava/lang/String;

    iget v3, p1, Lcom/apple/android/music/events/SnackBarEvent;->a:I

    iget-object v4, p1, Lcom/apple/android/music/events/SnackBarEvent;->d:LW7/d$c;

    const/4 v5, -0x1

    if-nez v0, :cond_3

    if-nez v4, :cond_3

    if-eqz v3, :cond_1

    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    move-result-object p0

    sget-object p1, LW7/d;->a:Landroid/content/Context;

    if-eqz p0, :cond_b

    .line 68
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, v3}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-static {p0, p1, v5}, LW7/d;->c(Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar;

    move-result-object p0

    .line 69
    invoke-virtual {p0}, Lcom/google/android/material/snackbar/Snackbar;->l()V

    return-void

    .line 70
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    move-result-object p0

    if-eqz p0, :cond_2

    .line 71
    invoke-static {p0, v2, v5}, LW7/d;->c(Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar;

    move-result-object p0

    invoke-virtual {p0}, Lcom/google/android/material/snackbar/Snackbar;->l()V

    return-void

    .line 72
    :cond_2
    sget-object p0, LW7/d;->a:Landroid/content/Context;

    return-void

    :cond_3
    if-eqz v4, :cond_7

    if-eqz v2, :cond_5

    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    move-result-object p0

    .line 74
    iget-object p1, p1, Lcom/apple/android/music/events/SnackBarEvent;->g:Ljava/lang/ref/WeakReference;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    move-object v1, p1

    check-cast v1, Lcom/google/android/material/snackbar/Snackbar$a;

    .line 75
    :cond_4
    invoke-static {p0, v2, v4, v1, v5}, LW7/d;->g(Landroid/view/View;Ljava/lang/String;LW7/d$c;Lcom/google/android/material/snackbar/Snackbar$a;I)V

    return-void

    .line 76
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    move-result-object p0

    .line 77
    iget-object v0, p1, Lcom/apple/android/music/events/SnackBarEvent;->g:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lcom/google/android/material/snackbar/Snackbar$a;

    .line 78
    :cond_6
    iget p1, p1, Lcom/apple/android/music/events/SnackBarEvent;->e:I

    invoke-static {v4, p1}, LW7/d;->b(LW7/d$c;I)I

    move-result p1

    .line 79
    sget-object v0, LW7/d;->a:Landroid/content/Context;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 80
    invoke-static {p0, v0, v4, v1, v5}, LW7/d;->g(Landroid/view/View;Ljava/lang/String;LW7/d$c;Lcom/google/android/material/snackbar/Snackbar$a;I)V

    .line 81
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object p0

    .line 82
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    return-void

    .line 83
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    move-result-object p0

    .line 84
    iget-object v0, p1, Lcom/apple/android/music/events/SnackBarEvent;->f:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View$OnClickListener;

    goto :goto_1

    :cond_8
    move-object v0, v1

    .line 85
    :goto_1
    iget-object v2, p1, Lcom/apple/android/music/events/SnackBarEvent;->g:Ljava/lang/ref/WeakReference;

    if-eqz v2, :cond_9

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/material/snackbar/Snackbar$a;

    .line 86
    :cond_9
    sget-object v2, LW7/d;->a:Landroid/content/Context;

    if-eqz p0, :cond_b

    .line 87
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    move-result-object v2

    const/4 v3, 0x0

    invoke-static {p0, v2, v3}, LW7/d;->c(Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar;

    move-result-object p0

    if-eqz v1, :cond_a

    .line 88
    invoke-virtual {p0, v1}, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->a(Lcom/google/android/material/snackbar/Snackbar$a;)V

    .line 89
    :cond_a
    iget p1, p1, Lcom/apple/android/music/events/SnackBarEvent;->c:I

    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/snackbar/Snackbar;->k(ILandroid/view/View$OnClickListener;)V

    .line 90
    sget-object p1, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    .line 91
    invoke-static {}, Lcom/apple/android/music/U;->a()Landroid/content/Context;

    move-result-object p1

    const v0, 0x7f060081

    .line 92
    invoke-virtual {p1, v0}, Landroid/content/Context;->getColor(I)I

    move-result p1

    .line 93
    iget-object v0, p0, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->i:Lcom/google/android/material/snackbar/BaseTransientBottomBar$g;

    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    .line 94
    invoke-virtual {v0}, Lcom/google/android/material/snackbar/SnackbarContentLayout;->getActionView()Landroid/widget/Button;

    move-result-object v0

    .line 95
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 96
    invoke-virtual {p0}, Lcom/google/android/material/snackbar/Snackbar;->l()V

    :cond_b
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 0

    .line 166
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lm8/e;->b()Lm8/e;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 0

    .line 130
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->q0:Lt8/e;

    .line 131
    iget-object p1, p1, LE9/b;->a:Ljava/lang/String;

    .line 132
    invoke-virtual {p0, p1}, Lt8/e;->d(Ljava/lang/String;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 0

    .line 133
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->q0:Lt8/e;

    .line 134
    iget-object p1, p1, LE9/b;->a:Ljava/lang/String;

    .line 135
    invoke-virtual {p0, p1}, Lt8/e;->d(Ljava/lang/String;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/player/bookkeeper/BookKeeperUpdateEvent;)V
    .locals 1

    const/16 v0, 0x40

    .line 136
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;)V
    .locals 5

    .line 48
    iget-boolean v0, p1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;->a:Z

    .line 49
    iget-object p1, p1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;->b:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    if-eqz v0, :cond_1

    .line 50
    sget-object p0, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->SUCCESS:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    if-ne p1, p0, :cond_0

    .line 51
    invoke-static {}, Llh/b;->b()Llh/b;

    move-result-object p0

    new-instance v0, Lcom/apple/android/music/events/SnackBarEvent;

    invoke-virtual {p1}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->a()I

    move-result p1

    invoke-direct {v0, p1}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(I)V

    invoke-virtual {p0, v0}, Llh/b;->f(Ljava/lang/Object;)V

    :cond_0
    return-void

    .line 52
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->e()I

    move-result v0

    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->a()I

    move-result p1

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 54
    new-instance v1, Ljava/util/ArrayList;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 55
    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$d;

    const v3, 0x7f1407a7

    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    invoke-direct {v2, v3, v4}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 56
    invoke-static {v1, v2}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    move-result-object v2

    .line 57
    iput-object v0, v2, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 58
    iput-object p1, v2, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 59
    iput-object v1, v2, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 60
    invoke-virtual {p0, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/shows/ShowAgeGateRatingDialog;)V
    .locals 1

    .line 8
    iget-object v0, p1, Lcom/apple/android/music/shows/ShowAgeGateRatingDialog;->a:Lei/g;

    .line 9
    iget-object p1, p1, Lcom/apple/android/music/shows/ShowAgeGateRatingDialog;->b:Ljava/lang/String;

    invoke-static {p0, v0, p1}, Lcom/apple/android/music/utils/i;->C(Lcom/apple/android/music/common/activity/BaseActivity;Lei/g;Ljava/lang/String;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/shows/ShowDownloadShowsMoviesRatingDialog;)V
    .locals 0

    .line 108
    sget-object p1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 109
    sget-object p1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x1

    invoke-static {p0, p1}, Lcom/apple/android/music/utils/i;->E(Landroid/content/Context;Z)V

    return-void
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Le/i;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "upNavigation"

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->j0(Landroid/content/Intent;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->k0(Landroid/content/Intent;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->d0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1}, Landroid/app/Activity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const v1, 0x7f0a09b4

    .line 17
    .line 18
    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    const v0, 0x7f0a008c

    .line 22
    .line 23
    .line 24
    invoke-static {p0, v0}, LM9/p;->a(Landroid/content/Context;I)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const v1, 0x7f0a02de

    .line 29
    .line 30
    .line 31
    if-ne v0, v1, :cond_2

    .line 32
    .line 33
    const v0, 0x7f0a006f

    .line 34
    .line 35
    .line 36
    invoke-static {p0, v0}, LM9/p;->a(Landroid/content/Context;I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const v1, 0x7f0a009f

    .line 41
    .line 42
    .line 43
    if-ne v0, v1, :cond_3

    .line 44
    .line 45
    new-instance v0, Landroid/os/Bundle;

    .line 46
    .line 47
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->b(Landroid/os/Bundle;)V

    .line 51
    .line 52
    .line 53
    const v1, 0x7f0a0319

    .line 54
    .line 55
    .line 56
    invoke-static {p0, v1, v0}, LM9/p;->b(Landroid/content/Context;ILandroid/os/Bundle;)V

    .line 57
    .line 58
    .line 59
    :cond_3
    :goto_0
    invoke-super {p0, p1}, Landroid/app/Activity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    return p0
.end method

.method public onPause()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/t;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p0}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, p0}, Llh/b;->l(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    :catch_0
    :cond_0
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v0, v0, Lgc/d;->a:Lgc/e;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    :try_start_1
    iget-boolean v1, v0, Lgc/e;->a:Z

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    iput-boolean p0, v0, Lgc/e;->a:Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 42
    .line 43
    :catch_1
    :cond_1
    return-void
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)Z
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onPrepareOptionsMenu(Landroid/view/Menu;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a00d3

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v1}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->B0:Landroid/view/MenuItem;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_3

    .line 16
    .line 17
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-static {}, Lja/T0;->d()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->A0:Lq8/Ef;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    if-nez v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    sget v4, Lq8/Ef;->b0:I

    .line 39
    .line 40
    sget-object v4, Landroidx/databinding/g;->b:Lq8/W2;

    .line 41
    .line 42
    const v5, 0x7f0d0791

    .line 43
    .line 44
    .line 45
    invoke-static {v1, v5, v3, v2, v4}, Landroidx/databinding/ViewDataBinding;->w(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Lq8/Ef;

    .line 50
    .line 51
    iput-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->A0:Lq8/Ef;

    .line 52
    .line 53
    new-instance v4, Lcom/apple/android/music/common/r;

    .line 54
    .line 55
    invoke-direct {v4, p0, v3}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 56
    .line 57
    .line 58
    const/16 v5, 0x5f

    .line 59
    .line 60
    invoke-virtual {v1, v5, v4}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->B0:Landroid/view/MenuItem;

    .line 64
    .line 65
    iget-object v4, p0, Lcom/apple/android/music/common/activity/BaseActivity;->A0:Lq8/Ef;

    .line 66
    .line 67
    iget-object v4, v4, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 68
    .line 69
    invoke-interface {v1, v4}, Landroid/view/MenuItem;->setActionView(Landroid/view/View;)Landroid/view/MenuItem;

    .line 70
    .line 71
    .line 72
    invoke-static {}, LXa/c;->c()Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    new-instance v4, LM9/t;

    .line 77
    .line 78
    invoke-direct {v4}, LM9/t;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object v4, p0, Lcom/apple/android/music/common/activity/BaseActivity;->C0:LM9/t;

    .line 82
    .line 83
    iput-object v1, v4, LM9/t;->a:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 84
    .line 85
    sget-object v1, Lja/T0;->a:Lja/T0;

    .line 86
    .line 87
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    sget-object v5, Lja/T0;->i:LO2/e$a;

    .line 96
    .line 97
    invoke-virtual {v1, v5, v4}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    check-cast v1, Ljava/lang/Number;

    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    iget-object v4, p0, Lcom/apple/android/music/common/activity/BaseActivity;->C0:LM9/t;

    .line 108
    .line 109
    if-eqz v1, :cond_1

    .line 110
    .line 111
    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    :cond_1
    invoke-virtual {v4, v3}, LM9/t;->setCaption(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->A0:Lq8/Ef;

    .line 119
    .line 120
    if-eqz v1, :cond_3

    .line 121
    .line 122
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->C0:LM9/t;

    .line 123
    .line 124
    invoke-virtual {v1}, LM9/t;->getCaption()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->A0:Lq8/Ef;

    .line 128
    .line 129
    iget-object v3, p0, Lcom/apple/android/music/common/activity/BaseActivity;->C0:LM9/t;

    .line 130
    .line 131
    invoke-virtual {v1, v3}, Lq8/Ef;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 132
    .line 133
    .line 134
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->A0:Lq8/Ef;

    .line 135
    .line 136
    invoke-virtual {v1}, Landroidx/databinding/a;->notifyChange()V

    .line 137
    .line 138
    .line 139
    invoke-static {v2}, Lja/T0;->n(Z)V

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->B0:Landroid/view/MenuItem;

    .line 144
    .line 145
    invoke-interface {v1}, Landroid/view/MenuItem;->isVisible()Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-eqz v1, :cond_3

    .line 150
    .line 151
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->B0:Landroid/view/MenuItem;

    .line 152
    .line 153
    invoke-interface {v1, v2}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 154
    .line 155
    .line 156
    :cond_3
    :goto_0
    const v1, 0x7f0a009f

    .line 157
    .line 158
    .line 159
    invoke-interface {p1, v1}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->D0:Landroid/view/MenuItem;

    .line 164
    .line 165
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    if-eqz p1, :cond_7

    .line 169
    .line 170
    const v1, 0x7f0804d8

    .line 171
    .line 172
    .line 173
    invoke-static {p0, v1}, Lw5/d;->a(Landroid/content/Context;I)Lw5/d;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-interface {p1, v1}, Landroid/view/MenuItem;->setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;

    .line 178
    .line 179
    .line 180
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->l()Z

    .line 181
    .line 182
    .line 183
    move-result v3

    .line 184
    invoke-interface {p1}, Landroid/view/MenuItem;->isVisible()Z

    .line 185
    .line 186
    .line 187
    move-result v4

    .line 188
    if-eqz v4, :cond_5

    .line 189
    .line 190
    if-nez v3, :cond_5

    .line 191
    .line 192
    invoke-virtual {v1}, Lw5/d;->isRunning()Z

    .line 193
    .line 194
    .line 195
    move-result p0

    .line 196
    if-eqz p0, :cond_4

    .line 197
    .line 198
    invoke-virtual {v1}, Lw5/d;->stop()V

    .line 199
    .line 200
    .line 201
    :cond_4
    invoke-interface {p1, v2}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 202
    .line 203
    .line 204
    return v0

    .line 205
    :cond_5
    if-eqz v3, :cond_7

    .line 206
    .line 207
    invoke-interface {p1}, Landroid/view/MenuItem;->isVisible()Z

    .line 208
    .line 209
    .line 210
    move-result v2

    .line 211
    if-nez v2, :cond_6

    .line 212
    .line 213
    const/4 v2, 0x1

    .line 214
    invoke-interface {p1, v2}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 215
    .line 216
    .line 217
    :cond_6
    invoke-virtual {v1}, Lw5/d;->isRunning()Z

    .line 218
    .line 219
    .line 220
    invoke-virtual {v1}, Lw5/d;->isRunning()Z

    .line 221
    .line 222
    .line 223
    move-result p1

    .line 224
    if-nez p1, :cond_7

    .line 225
    .line 226
    iget-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->v0:Landroid/os/Handler;

    .line 227
    .line 228
    new-instance v2, Lcom/apple/android/music/common/activity/m;

    .line 229
    .line 230
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/activity/m;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Lw5/d;)V

    .line 231
    .line 232
    .line 233
    const-wide/16 v3, 0x1f4

    .line 234
    .line 235
    invoke-virtual {p1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 236
    .line 237
    .line 238
    :cond_7
    return v0
.end method

.method public onRestart()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onRestart()V

    .line 2
    .line 3
    .line 4
    sget v0, Lk/f;->b:I

    .line 5
    .line 6
    iget v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->H0:I

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/app/Activity;->recreate()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-super {p0}, Landroidx/fragment/app/t;->onResume()V

    .line 3
    .line 4
    .line 5
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p0}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1, v0, p0, v0}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-static {p0}, Lcom/apple/android/music/download/controller/a;->q(Lt8/c;)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v1, v1, Lgc/d;->a:Lgc/e;

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    iput-boolean v2, v1, Lgc/e;->a:Z

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    new-instance v3, Landroid/content/IntentFilter;

    .line 39
    .line 40
    const-string v4, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 41
    .line 42
    invoke-direct {v3, v4}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2, v1, v3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 46
    .line 47
    .line 48
    new-instance v1, Lcom/apple/android/music/common/activity/j;

    .line 49
    .line 50
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/common/activity/j;-><init>(Ljava/lang/Object;I)V

    .line 51
    .line 52
    .line 53
    const-string p0, "BaseActivity"

    .line 54
    .line 55
    invoke-static {p0, v1}, Lcom/apple/android/music/utils/H;->b(Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final onSessionEnded(Lce/i;I)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onSessionEnding(Lce/i;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onSessionResumeFailed(Lce/i;I)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onSessionResumed(Lce/i;Z)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onSessionResuming(Lce/i;Ljava/lang/String;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onSessionStartFailed(Lce/i;I)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onSessionStarted(Lce/i;Ljava/lang/String;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onSessionStarting(Lce/i;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onSessionSuspended(Lce/i;I)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z

    .line 3
    .line 4
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk/d;->invalidateOptionsMenu()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->u0:Landroid/view/ViewGroup;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "NETWORK_ERROR_TAG"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->I0()V

    .line 24
    .line 25
    .line 26
    :cond_0
    new-instance v0, LN8/d;

    .line 27
    .line 28
    invoke-direct {v0}, LN8/d;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->y0:LN8/d;

    .line 32
    .line 33
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Lcom/apple/android/music/metrics/b;->T(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 36
    .line 37
    .line 38
    iget-boolean v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->w0:Z

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->W0(Z)Z

    .line 44
    .line 45
    .line 46
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->E0()V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->isMetricEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->y0:LN8/d;

    .line 14
    .line 15
    invoke-static {p0, v0}, Lcom/apple/android/music/metrics/b;->B(Landroid/content/Context;LN8/d;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->v0:Landroid/os/Handler;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->E0:Landroid/view/Menu;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->D0:Landroid/view/MenuItem;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-interface {v0}, Landroid/view/MenuItem;->isVisible()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->D0:Landroid/view/MenuItem;

    .line 41
    .line 42
    invoke-interface {p0}, Landroid/view/MenuItem;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Lw5/d;

    .line 47
    .line 48
    invoke-virtual {p0}, Lw5/d;->stop()V

    .line 49
    .line 50
    .line 51
    :cond_2
    return-void
.end method

.method public final q0(Lcom/apple/android/music/utils/K0;)V
    .locals 4

    .line 1
    new-instance v0, LCk/I;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, p0, v1, p1}, LCk/I;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Lbb/a;

    .line 20
    .line 21
    invoke-direct {v2, v0, p0}, Lbb/a;-><init>(LCk/I;Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 22
    .line 23
    .line 24
    new-instance v3, Lcom/apple/android/music/commerce/activities/h;

    .line 25
    .line 26
    invoke-direct {v3, v0, p0}, Lcom/apple/android/music/commerce/activities/h;-><init>(LCk/I;Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v1, v2, v3}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->awaitBagConfigWithTimeout(LNj/G;Loi/l;Loi/p;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final r()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final shouldReceiveDownloadProgress()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public useWidescreenLayout()Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final v()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final v0()V
    .locals 7

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/common/MainContentActivity;

    .line 2
    .line 3
    const v1, 0x7f0a0af3

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Landroidx/appcompat/widget/Toolbar;

    .line 11
    .line 12
    iput-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->r0:Landroidx/appcompat/widget/Toolbar;

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    const v1, 0x7f0a074a

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Landroidx/appcompat/widget/Toolbar;

    .line 24
    .line 25
    iput-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->r0:Landroidx/appcompat/widget/Toolbar;

    .line 26
    .line 27
    :cond_0
    const v1, 0x7f0a0af4

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iput-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->s0:Landroid/view/View;

    .line 35
    .line 36
    const v1, 0x7f0a00d2

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->t0:Landroid/view/View;

    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->r0:Landroidx/appcompat/widget/Toolbar;

    .line 46
    .line 47
    if-nez v1, :cond_1

    .line 48
    .line 49
    goto/16 :goto_3

    .line 50
    .line 51
    :cond_1
    const v2, 0x7f0a0749

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 59
    .line 60
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->r0:Landroidx/appcompat/widget/Toolbar;

    .line 61
    .line 62
    const v2, 0x7f0a01e5

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 70
    .line 71
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->r0:Landroidx/appcompat/widget/Toolbar;

    .line 72
    .line 73
    invoke-virtual {p0}, Lk/d;->O()Lk/f;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    check-cast v2, Lk/h;

    .line 78
    .line 79
    iget-object v3, v2, Lk/h;->k:Ljava/lang/Object;

    .line 80
    .line 81
    instance-of v4, v3, Landroid/app/Activity;

    .line 82
    .line 83
    const/4 v5, 0x1

    .line 84
    if-nez v4, :cond_2

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_2
    invoke-virtual {v2}, Lk/h;->G()V

    .line 88
    .line 89
    .line 90
    iget-object v4, v2, Lk/h;->L:Lk/a;

    .line 91
    .line 92
    instance-of v6, v4, Lk/y;

    .line 93
    .line 94
    if-nez v6, :cond_7

    .line 95
    .line 96
    const/4 v6, 0x0

    .line 97
    iput-object v6, v2, Lk/h;->M:Lo/g;

    .line 98
    .line 99
    if-eqz v4, :cond_3

    .line 100
    .line 101
    invoke-virtual {v4}, Lk/a;->h()V

    .line 102
    .line 103
    .line 104
    :cond_3
    iput-object v6, v2, Lk/h;->L:Lk/a;

    .line 105
    .line 106
    if-eqz v1, :cond_5

    .line 107
    .line 108
    new-instance v4, Lk/v;

    .line 109
    .line 110
    if-eqz v3, :cond_4

    .line 111
    .line 112
    check-cast v3, Landroid/app/Activity;

    .line 113
    .line 114
    invoke-virtual {v3}, Landroid/app/Activity;->getTitle()Ljava/lang/CharSequence;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    goto :goto_0

    .line 119
    :cond_4
    iget-object v3, v2, Lk/h;->Q:Ljava/lang/CharSequence;

    .line 120
    .line 121
    :goto_0
    iget-object v6, v2, Lk/h;->y:Lk/h$h;

    .line 122
    .line 123
    invoke-direct {v4, v1, v3, v6}, Lk/v;-><init>(Landroidx/appcompat/widget/Toolbar;Ljava/lang/CharSequence;Landroid/view/Window$Callback;)V

    .line 124
    .line 125
    .line 126
    iput-object v4, v2, Lk/h;->L:Lk/a;

    .line 127
    .line 128
    iget-object v3, v2, Lk/h;->y:Lk/h$h;

    .line 129
    .line 130
    iget-object v4, v4, Lk/v;->c:Lk/v$e;

    .line 131
    .line 132
    iput-object v4, v3, Lk/h$h;->b:Lk/v$e;

    .line 133
    .line 134
    invoke-virtual {v1, v5}, Landroidx/appcompat/widget/Toolbar;->setBackInvokedCallbackEnabled(Z)V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_5
    iget-object v1, v2, Lk/h;->y:Lk/h$h;

    .line 139
    .line 140
    iput-object v6, v1, Lk/h$h;->b:Lk/v$e;

    .line 141
    .line 142
    :goto_1
    invoke-virtual {v2}, Lk/h;->h()V

    .line 143
    .line 144
    .line 145
    :goto_2
    invoke-virtual {p0}, Lk/d;->P()Lk/a;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    if-eqz v1, :cond_6

    .line 150
    .line 151
    xor-int/2addr v0, v5

    .line 152
    invoke-virtual {v1, v0}, Lk/a;->t(Z)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1, v0}, Lk/a;->m(Z)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v1, v0}, Lk/a;->n(Z)V

    .line 159
    .line 160
    .line 161
    const/4 v0, 0x0

    .line 162
    invoke-virtual {v1, v0}, Lk/a;->o(Z)V

    .line 163
    .line 164
    .line 165
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 166
    .line 167
    .line 168
    :cond_6
    :goto_3
    return-void

    .line 169
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 170
    .line 171
    const-string v0, "This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead."

    .line 172
    .line 173
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    throw p0
.end method

.method public w0()I
    .locals 0

    .line 1
    const p0, 0x7f0f000a

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public x0()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, ""

    .line 2
    .line 3
    return-object p0
.end method

.method public y0()Landroid/view/View;
    .locals 1

    .line 1
    const v0, 0x7f0a02bd

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public final z0(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "key_close_goto_url"

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_6

    .line 13
    .line 14
    const-string v0, "key_needs_family_setup"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_1
    sget-object p1, Lja/a1;->a:Lja/a1;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    sget-object v0, Lja/a1;->t:LO2/e$a;

    .line 33
    .line 34
    const-string v2, ""

    .line 35
    .line 36
    invoke-virtual {p1, v0, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    move-object p1, v1

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    :try_start_0
    new-instance v0, Lcom/google/gson/Gson;

    .line 51
    .line 52
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 53
    .line 54
    .line 55
    const-class v2, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 56
    .line 57
    invoke-virtual {v0, p1, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    :goto_0
    instance-of v0, p1, Lai/q$a;

    .line 70
    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    move-object p1, v1

    .line 74
    :cond_3
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 75
    .line 76
    :goto_1
    if-eqz p1, :cond_5

    .line 77
    .line 78
    sget-object v0, Lja/a1;->a:Lja/a1;

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 88
    .line 89
    sget-object v3, Lja/a1;->x:LO2/e$a;

    .line 90
    .line 91
    invoke-virtual {v0, v3, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Ljava/lang/Boolean;

    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_5

    .line 102
    .line 103
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;->getHasFamily()Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-nez p1, :cond_4

    .line 108
    .line 109
    const p1, 0x7f0a03d1

    .line 110
    .line 111
    .line 112
    invoke-static {p0, p1, v1}, LM9/p;->b(Landroid/content/Context;ILandroid/os/Bundle;)V

    .line 113
    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_4
    const p1, 0x7f0a03cc

    .line 117
    .line 118
    .line 119
    invoke-static {p0, p1, v1}, LM9/p;->b(Landroid/content/Context;ILandroid/os/Bundle;)V

    .line 120
    .line 121
    .line 122
    :cond_5
    :goto_2
    return-void

    .line 123
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->F0:Landroid/content/Intent;

    .line 124
    .line 125
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->F0:Landroid/content/Intent;

    .line 134
    .line 135
    const-string v2, "key_close_goto_url_internal"

    .line 136
    .line 137
    const/4 v3, 0x1

    .line 138
    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_7

    .line 143
    .line 144
    const/4 v0, 0x0

    .line 145
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/utils/c1;->a(Landroid/content/Context;Landroid/net/Uri;Z)LM9/s$a;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-static {p0, p1}, LM9/s;->a(Landroid/content/Context;LM9/s$a;)Z

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    if-nez v2, :cond_8

    .line 154
    .line 155
    iget-object p1, p1, LM9/s$a;->b:Landroid/content/Intent;

    .line 156
    .line 157
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->s0(Landroid/content/Intent;I)V

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_7
    new-instance v0, Landroid/content/Intent;

    .line 162
    .line 163
    const-string v2, "android.intent.action.VIEW"

    .line 164
    .line 165
    invoke-direct {v0, v2, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {v0, p1}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    if-eqz p1, :cond_8

    .line 177
    .line 178
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 179
    .line 180
    .line 181
    :cond_8
    :goto_3
    iput-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->F0:Landroid/content/Intent;

    .line 182
    .line 183
    return-void
.end method
