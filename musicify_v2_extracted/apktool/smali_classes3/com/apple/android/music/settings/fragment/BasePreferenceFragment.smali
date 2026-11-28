.class public abstract Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;
.super Landroidx/preference/b;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;",
        "Landroidx/preference/b;",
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
.field public final j:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Landroidx/preference/b;-><init>()V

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
    move-result-object v1

    .line 12
    new-instance v2, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$a;

    .line 13
    .line 14
    invoke-direct {v2, p0}, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$a;-><init>(Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$b;

    .line 18
    .line 19
    invoke-direct {v3, p0}, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$b;-><init>(Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;)V

    .line 20
    .line 21
    .line 22
    new-instance v4, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$c;

    .line 23
    .line 24
    invoke-direct {v4, p0}, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$c;-><init>(Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    const-class v1, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v1, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$d;

    .line 37
    .line 38
    invoke-direct {v1, p0}, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$d;-><init>(Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;)V

    .line 39
    .line 40
    .line 41
    new-instance v2, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$e;

    .line 42
    .line 43
    invoke-direct {v2, p0}, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$e;-><init>(Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;)V

    .line 44
    .line 45
    .line 46
    new-instance v3, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$f;

    .line 47
    .line 48
    invoke-direct {v3, p0}, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$f;-><init>(Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;->j:Landroidx/lifecycle/d0;

    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 4

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Landroidx/preference/b;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;->j:Landroidx/lifecycle/d0;

    .line 10
    .line 11
    invoke-virtual {p2}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v2, LK/n1;

    .line 26
    .line 27
    const/4 v3, 0x5

    .line 28
    invoke-direct {v2, p1, v3}, LK/n1;-><init>(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    new-instance v3, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$sam$androidx_lifecycle_Observer$0;

    .line 32
    .line 33
    invoke-direct {v3, v2}, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    check-cast p2, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 44
    .line 45
    invoke-virtual {p2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    new-instance v0, LSb/j0;

    .line 54
    .line 55
    const/4 v1, 0x5

    .line 56
    invoke-direct {v0, p1, v1}, LSb/j0;-><init>(Ljava/lang/Object;I)V

    .line 57
    .line 58
    .line 59
    new-instance p1, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$sam$androidx_lifecycle_Observer$0;

    .line 60
    .line 61
    invoke-direct {p1, v0}, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2, p0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method
