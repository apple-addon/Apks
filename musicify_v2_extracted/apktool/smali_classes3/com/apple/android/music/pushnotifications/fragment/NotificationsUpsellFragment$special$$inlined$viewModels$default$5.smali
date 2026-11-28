.class public final Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment$special$$inlined$viewModels$default$5;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Landroidx/lifecycle/e0$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002\"\n\u0008\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroidx/lifecycle/b0;",
        "VM",
        "Landroidx/lifecycle/e0$c;",
        "invoke",
        "()Landroidx/lifecycle/e0$c;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $owner$delegate:Lai/k;

.field final synthetic $this_viewModels:Landroidx/fragment/app/o;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/o;Lai/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment$special$$inlined$viewModels$default$5;->$this_viewModels:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment$special$$inlined$viewModels$default$5;->$owner$delegate:Lai/k;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Landroidx/lifecycle/e0$c;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment$special$$inlined$viewModels$default$5;->$owner$delegate:Lai/k;

    .line 3
    invoke-interface {v0}, Lai/k;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/lifecycle/g0;

    .line 4
    instance-of v1, v0, Landroidx/lifecycle/q;

    if-eqz v1, :cond_0

    check-cast v0, Landroidx/lifecycle/q;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    invoke-interface {v0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    return-object v0

    .line 5
    :cond_2
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment$special$$inlined$viewModels$default$5;->$this_viewModels:Landroidx/fragment/app/o;

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    move-result-object p0

    const-string v0, "defaultViewModelProviderFactory"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment$special$$inlined$viewModels$default$5;->invoke()Landroidx/lifecycle/e0$c;

    move-result-object p0

    return-object p0
.end method
