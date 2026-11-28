.class public final Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$4;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/MainContentActivity;->L0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "LJ9/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/common/MainContentActivity$setUpViewModel$4",
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;",
        "LJ9/a;",
        "session",
        "",
        "onUpdate",
        "(LJ9/a;)V",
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
.field final synthetic this$0:Lcom/apple/android/music/common/MainContentActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/MainContentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$4;->this$0:Lcom/apple/android/music/common/MainContentActivity;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(LJ9/a;)V
    .locals 5

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$4;->this$0:Lcom/apple/android/music/common/MainContentActivity;

    .line 3
    iget-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->J0:Lcom/apple/android/music/common/ActivityViewModel;

    const/16 v0, 0x2f

    .line 4
    const-class v1, Ljava/lang/Boolean;

    invoke-interface {p1, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->J0:Lcom/apple/android/music/common/ActivityViewModel;

    const/16 v1, 0x20

    const-class v2, LJ9/a;

    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    const/4 v2, 0x0

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v2

    :goto_1
    const v3, 0x7f0a00a4

    .line 6
    invoke-virtual {p0, v3}, Lk/d;->findViewById(I)Landroid/view/View;

    move-result-object v4

    if-eqz v4, :cond_6

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainContentActivity;->b()Landroidx/navigation/fragment/NavHostFragment;

    move-result-object v4

    if-eqz v4, :cond_6

    if-eqz v0, :cond_4

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainContentActivity;->b()Landroidx/navigation/fragment/NavHostFragment;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 9
    invoke-virtual {v0}, Landroidx/navigation/fragment/NavHostFragment;->d1()LO4/J;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 10
    iget-object v0, v0, LO4/w;->b:LR4/m;

    invoke-virtual {v0}, LR4/m;->f()LO4/G;

    move-result-object v2

    :cond_2
    if-eqz v2, :cond_4

    .line 11
    iget-object v0, v2, LO4/G;->b:LR4/o;

    iget v0, v0, LR4/o;->e:I

    const v2, 0x7f0a0059

    if-eq v0, v2, :cond_3

    const v2, 0x7f0a0085

    if-eq v0, v2, :cond_3

    goto :goto_2

    .line 12
    :cond_3
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 13
    :cond_4
    :goto_2
    invoke-virtual {p0, v3}, Lk/d;->findViewById(I)Landroid/view/View;

    move-result-object p0

    if-eqz p0, :cond_6

    .line 14
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    goto :goto_3

    :cond_5
    const/16 v1, 0x8

    :goto_3
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    :cond_6
    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ9/a;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$4;->onUpdate(LJ9/a;)V

    return-void
.end method
