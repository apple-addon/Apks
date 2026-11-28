.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView$Render$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;->Render(Lz0/n;I)V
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
.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;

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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView$Render$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 7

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

    :cond_1
    :goto_0
    const p2, -0x4591c6b5

    .line 3
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 4
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;->getBitmap()LV0/O;

    move-result-object p2

    if-eqz p2, :cond_2

    .line 5
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;->getBitmap()LV0/O;

    move-result-object v0

    .line 6
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    const-string v1, "SnapShot"

    invoke-static {p2, v1}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v2

    .line 7
    sget-object v3, Lm1/k$a;->f:Lm1/m;

    const/16 v6, 0xe8

    .line 8
    const-string v1, "WebView snapshot"

    const/16 v5, 0x61b0

    move-object v4, p1

    invoke-static/range {v0 .. v6}, LK/A0;->c(LV0/O;Ljava/lang/String;LO0/i;Lm1/k;Lz0/n;II)V

    goto :goto_1

    :cond_2
    move-object v4, p1

    :goto_1
    invoke-interface {v4}, Lz0/n;->J()V

    .line 9
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;

    const/4 p1, 0x0

    invoke-virtual {p0, v4, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderSubViews(Lz0/n;I)V

    return-void
.end method
