.class public final Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment$special$$inlined$viewModels$default$4;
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
        "Ls3/a;",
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
        "Ls3/a;",
        "invoke",
        "()Ls3/a;",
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
.field final synthetic $extrasProducer:Loi/a;

.field final synthetic $owner$delegate:Lai/k;


# direct methods
.method public constructor <init>(Loi/a;Lai/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment$special$$inlined$viewModels$default$4;->$extrasProducer:Loi/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment$special$$inlined$viewModels$default$4;->$owner$delegate:Lai/k;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment$special$$inlined$viewModels$default$4;->invoke()Ls3/a;

    move-result-object p0

    return-object p0
.end method

.method public final invoke()Ls3/a;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment$special$$inlined$viewModels$default$4;->$extrasProducer:Loi/a;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls3/a;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    .line 3
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment$special$$inlined$viewModels$default$4;->$owner$delegate:Lai/k;

    .line 4
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroidx/lifecycle/g0;

    .line 5
    instance-of v0, p0, Landroidx/lifecycle/q;

    if-eqz v0, :cond_2

    check-cast p0, Landroidx/lifecycle/q;

    goto :goto_1

    :cond_2
    const/4 p0, 0x0

    :goto_1
    if-eqz p0, :cond_3

    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    move-result-object p0

    return-object p0

    .line 6
    :cond_3
    sget-object p0, Ls3/a$a;->b:Ls3/a$a;

    return-object p0
.end method
