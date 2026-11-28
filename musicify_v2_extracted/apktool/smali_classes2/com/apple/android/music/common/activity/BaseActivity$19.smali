.class Lcom/apple/android/music/common/activity/BaseActivity$19;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/BaseActivity;->L0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Lcom/apple/android/medialibrary/playlist/events/f;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$19;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 3

    .line 1
    iget-object v0, p1, Lcom/apple/android/medialibrary/playlist/events/f;->a:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 2
    sget-object v1, Lcom/apple/android/medialibrary/playlist/events/f$a;->DUPLICATES_DIALOG:Lcom/apple/android/medialibrary/playlist/events/f$a;

    if-eq v0, v1, :cond_1

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity$19;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 4
    const-string v0, "owner"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    move-result-object v0

    .line 6
    invoke-virtual {p0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    move-result-object v1

    .line 7
    invoke-virtual {p0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    move-result-object p0

    .line 8
    const-string v2, "factory"

    .line 9
    invoke-static {v1, v2, v0, v1, p0}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    move-result-object p0

    .line 10
    const-class v0, Lcom/apple/android/music/library/model/LibraryViewModel;

    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    move-result-object v0

    .line 11
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 12
    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 13
    invoke-virtual {p0, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    move-result-object p0

    .line 14
    check-cast p0, Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/model/LibraryViewModel;->setPlaylistSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V

    return-void

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Local and anonymous classes can not be ViewModels"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 17
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity$19;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->D0(Lcom/apple/android/medialibrary/playlist/events/f;)V

    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 21
    check-cast p1, Lcom/apple/android/medialibrary/playlist/events/f;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity$19;->onUpdate(Lcom/apple/android/medialibrary/playlist/events/f;)V

    return-void
.end method
