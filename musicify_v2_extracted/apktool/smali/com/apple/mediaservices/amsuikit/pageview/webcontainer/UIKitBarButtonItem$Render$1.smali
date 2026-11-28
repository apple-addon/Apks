.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->Render(Lz0/n;I)V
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
.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->invoke$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->getAction()Loi/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 12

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
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    invoke-static {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->access$getHasActivityIndicator(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;)Z

    move-result p2

    const/4 v0, 0x0

    if-eqz p2, :cond_2

    const p2, -0xa6e3fe

    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 4
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderSubViews(Lz0/n;I)V

    .line 5
    invoke-interface {p1}, Lz0/n;->J()V

    return-void

    :cond_2
    const p2, -0xa281b2

    .line 6
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 7
    sget-object p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$Companion;

    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->getSystemImage()Ljava/lang/Integer;

    move-result-object v1

    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->getIconUrl()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$Companion;->from(Ljava/lang/Integer;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;

    move-result-object v3

    .line 8
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->getAccessibilityLabel()Ljava/lang/String;

    move-result-object v4

    .line 9
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->isBold()Z

    move-result v5

    .line 10
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->isEnabled()Z

    move-result v6

    .line 11
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->getStyle()Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    move-result-object v7

    .line 12
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->getTitle()Ljava/lang/String;

    move-result-object v8

    const p2, 0x4c5de2

    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    invoke-interface {p1, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result p2

    .line 13
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    .line 14
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-nez p2, :cond_3

    .line 15
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v2, p2, :cond_4

    .line 16
    :cond_3
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/k;

    invoke-direct {v2, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/k;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;)V

    .line 17
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 18
    :cond_4
    move-object v9, v2

    check-cast v9, Loi/a;

    invoke-interface {p1}, Lz0/n;->J()V

    const/4 v11, 0x0

    move-object v10, p1

    .line 19
    invoke-static/range {v3 .. v11}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt;->access$BarButtonItemContent(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;Ljava/lang/String;ZZLcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;Ljava/lang/String;Loi/a;Lz0/n;I)V

    .line 20
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    invoke-virtual {p0, v10, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderSubViews(Lz0/n;I)V

    .line 21
    invoke-interface {v10}, Lz0/n;->J()V

    return-void
.end method
