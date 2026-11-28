.class public final Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$20;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesForNavigationFragment()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0017\u0010\u0003\u001a\u00020\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$20",
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;",
        "",
        "onUpdate",
        "",
        "newExplicitSetting",
        "(Ljava/lang/Boolean;)V",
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
.field final synthetic this$0:Lcom/apple/android/music/common/BaseActivityFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/BaseActivityFragment;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$20;->this$0:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(Ljava/lang/Boolean;)V
    .locals 3

    .line 2
    iget-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$20;->this$0:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 3
    const-string v0, "owner"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-interface {p1}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    move-result-object v0

    .line 5
    invoke-interface {p1}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    move-result-object v1

    .line 6
    invoke-interface {p1}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    move-result-object p1

    .line 7
    const-string v2, "store"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "factory"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "defaultCreationExtras"

    .line 8
    invoke-static {p1, v2, v0, v1, p1}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    move-result-object p1

    .line 9
    const-class v0, Lcom/apple/android/music/common/ExplicitSettingViewModel;

    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    move-result-object v0

    .line 10
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 11
    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 12
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    move-result-object p1

    .line 13
    check-cast p1, Lcom/apple/android/music/common/ExplicitSettingViewModel;

    .line 14
    invoke-static {}, Lja/U;->c()Z

    move-result v0

    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/common/ExplicitSettingViewModel;->getCurrentExplicitSettingUsed()Ljava/lang/Boolean;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {p1}, Lcom/apple/android/music/common/ExplicitSettingViewModel;->getCurrentExplicitSettingUsed()Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    .line 16
    :cond_1
    :goto_0
    invoke-static {}, Lcom/apple/android/music/common/BaseActivityFragment;->access$getTAG$cp()Ljava/lang/String;

    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/common/ExplicitSettingViewModel;->getCurrentExplicitSettingUsed()Ljava/lang/Boolean;

    .line 18
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/ExplicitSettingViewModel;->setCurrentExplicitSettingUsed(Z)V

    .line 19
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$20;->this$0:Lcom/apple/android/music/common/BaseActivityFragment;

    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->refreshViews()V

    return-void

    .line 20
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Local and anonymous classes can not be ViewModels"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment$observeChangesForNavigationFragment$20;->onUpdate(Ljava/lang/Boolean;)V

    return-void
.end method
