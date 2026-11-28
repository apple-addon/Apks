.class public final Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$lambda$9$lambda$8$$inlined$onDispose$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/p;Loi/p;LO0/i;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "com/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$lambda$9$lambda$8$$inlined$onDispose$1",
        "Lz0/Q;",
        "",
        "dispose",
        "()V",
        "runtime"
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
.field final synthetic $activityContext$inlined:Landroid/content/Context;

.field final synthetic $state$inlined:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$lambda$9$lambda$8$$inlined$onDispose$1;->$activityContext$inlined:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$lambda$9$lambda$8$$inlined$onDispose$1;->$state$inlined:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$lambda$9$lambda$8$$inlined$onDispose$1;->$activityContext$inlined:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/utils/ContextUtilsKt;->findActivity(Landroid/content/Context;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$lambda$9$lambda$8$$inlined$onDispose$1;->$state$inlined:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->onPresenterGone()V

    .line 24
    .line 25
    .line 26
    return-void
.end method
