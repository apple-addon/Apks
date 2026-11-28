.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->Render(Lz0/W;Loi/l;Lz0/n;I)V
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
.field final synthetic $animationSpec:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;

.field final synthetic $item:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;

.field final synthetic $onHeightChange:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $scrolly:Lz0/W;

.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;Lz0/W;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;",
            "Lz0/W;",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->$item:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->$scrolly:Lz0/W;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->$animationSpec:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->$onHeightChange:Loi/l;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->invoke(Lz0/n;I)V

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
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->$item:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;

    invoke-interface {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;->getTitle()Ljava/lang/String;

    move-result-object v0

    .line 4
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->$item:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;

    invoke-interface {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;->getPrefersLargeTitles()Z

    move-result v1

    .line 5
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->$item:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;

    invoke-interface {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;->getLeftItems()Ljava/util/List;

    move-result-object v2

    .line 6
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->$item:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;

    invoke-interface {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;->getRightItems()Ljava/util/List;

    move-result-object v3

    .line 7
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->$item:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;

    invoke-interface {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;->getBackgroundColor()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;

    move-result-object p2

    const/4 v11, 0x0

    invoke-interface {p2, p1, v11}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;->toAndroidColor-WaAFU9c(Lz0/n;I)J

    move-result-wide v7

    .line 8
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->$scrolly:Lz0/W;

    .line 9
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->$animationSpec:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;

    .line 10
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->$onHeightChange:Loi/l;

    const/4 v10, 0x0

    move-object v9, p1

    .line 11
    invoke-static/range {v0 .. v10}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt;->access$NavigationBarContent-ikp_DcA(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lz0/W;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;Loi/l;JLz0/n;I)V

    .line 12
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    invoke-virtual {p0, v9, v11}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderSubViews(Lz0/n;I)V

    return-void
.end method
