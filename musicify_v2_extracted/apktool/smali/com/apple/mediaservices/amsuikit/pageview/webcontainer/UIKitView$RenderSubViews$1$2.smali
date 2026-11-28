.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderSubViews(Lz0/n;I)V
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
.field final synthetic $state:LI/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/b0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;


# direct methods
.method public constructor <init>(LI/b0;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/b0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$2;->$state:LI/b0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$2;->$view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$2;->invoke$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Lkotlin/Unit;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->dismiss(Z)V

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$2;->invoke(Lz0/n;I)V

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

    .line 3
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$2;->$state:LI/b0;

    const p2, 0x4c5de2

    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    invoke-interface {p1, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result p2

    .line 4
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 5
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-nez p2, :cond_2

    .line 6
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v2, p2, :cond_3

    .line 7
    :cond_2
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/P;

    invoke-direct {v2, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/P;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)V

    .line 8
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 9
    :cond_3
    move-object v1, v2

    check-cast v1, Loi/a;

    invoke-interface {p1}, Lz0/n;->J()V

    .line 10
    new-instance p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$2$2;

    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$2;->$view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    invoke-direct {p2, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$2$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)V

    const p0, -0x325bcf0f

    const/4 v2, 0x1

    invoke-static {p0, v2, p2, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v3

    const/4 v6, 0x4

    const/4 v2, 0x0

    const/16 v5, 0xc00

    move-object v4, p1

    .line 11
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->BottomSheet(LI/b0;Loi/a;LO0/i;Loi/p;Lz0/n;II)V

    return-void
.end method
