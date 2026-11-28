.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView$Render$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView;->Render(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView$Render$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 1

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    invoke-interface {p1}, Lz0/n;->j()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView;->getContainedView()Lz0/t0;

    move-result-object p2

    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    const v0, -0x437720d0

    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    const/4 v0, 0x0

    if-nez p2, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {p2, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->Render(Lz0/n;I)V

    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    :goto_1
    invoke-interface {p1}, Lz0/n;->J()V

    .line 4
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView;

    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderSubViews(Lz0/n;I)V

    return-void
.end method
