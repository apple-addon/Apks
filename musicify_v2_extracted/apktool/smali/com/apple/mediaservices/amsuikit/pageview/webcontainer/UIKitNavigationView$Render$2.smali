.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;->Render(Lz0/n;I)V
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
.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2;->invoke$lambda$2$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lz0/r0;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2;->invoke$lambda$6$lambda$5(Lz0/r0;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$2$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;
    .locals 1

    .line 1
    const-string v0, "initialState"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "targetState"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;->getAnimationSpec()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final invoke$lambda$6$lambda$5(Lz0/r0;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lz0/r0;->f(I)V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 9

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
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;

    invoke-static {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;->access$getCurrentPage$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;)Lz0/t0;

    move-result-object p2

    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object p2

    move-object v0, p2

    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;

    const p2, -0x3b68bdd5

    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    const v8, 0x6e3c21fe

    if-nez v0, :cond_2

    move-object v5, p1

    goto :goto_1

    .line 4
    :cond_2
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    const/high16 v2, 0x3f800000    # 1.0f

    .line 5
    invoke-static {v1, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object v1

    .line 6
    invoke-interface {p1, v8}, Lz0/n;->P(I)V

    .line 7
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, p2, :cond_3

    .line 8
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/E;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 9
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 10
    :cond_3
    check-cast v2, Loi/p;

    invoke-interface {p1}, Lz0/n;->J()V

    sget-object v3, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationViewKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationViewKt;

    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationViewKt;->getLambda$61065285$AMSUIKit_release()Loi/q;

    move-result-object v4

    const/16 v7, 0x8

    const/4 v3, 0x0

    const/16 v6, 0x61b0

    move-object v5, p1

    .line 11
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt;->AnimatedPageContent(Ljava/lang/Object;LO0/i;Loi/p;Loi/l;Loi/q;Lz0/n;II)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    :goto_1
    invoke-static {v5, v8}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, p2, :cond_4

    .line 14
    new-instance p1, Lz0/A0;

    const/high16 v0, -0x80000000

    invoke-direct {p1, v0}, Lz0/A0;-><init>(I)V

    .line 15
    invoke-interface {v5, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 16
    :cond_4
    check-cast p1, Lz0/r0;

    invoke-interface {v5}, Lz0/n;->J()V

    .line 17
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;

    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;->getNavigationBar$AMSUIKit_release()Lz0/t0;

    move-result-object v0

    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    const v1, -0x3b68871f

    invoke-interface {v5, v1}, Lz0/n;->P(I)V

    const/4 v1, 0x0

    if-nez v0, :cond_5

    goto :goto_3

    .line 18
    :cond_5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;

    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;->getWebview()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;

    move-result-object v2

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;->getScrollYPx$AMSUIKit_release()Lz0/q0;

    move-result-object v2

    goto :goto_2

    :cond_6
    move-object v2, v1

    :goto_2
    const v3, -0x3b68848c

    invoke-interface {v5, v3}, Lz0/n;->P(I)V

    if-nez v2, :cond_8

    invoke-interface {v5, v8}, Lz0/n;->P(I)V

    .line 19
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, p2, :cond_7

    .line 20
    new-instance v2, Lz0/z0;

    const/4 v3, 0x0

    invoke-direct {v2, v3}, Lz0/z0;-><init>(F)V

    .line 21
    invoke-interface {v5, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 22
    :cond_7
    check-cast v2, Lz0/q0;

    invoke-interface {v5}, Lz0/n;->J()V

    :cond_8
    const v3, 0x4c5de2

    .line 23
    invoke-static {v5, v3}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, p2, :cond_9

    .line 24
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/F;

    invoke-direct {v3, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/F;-><init>(Lz0/r0;)V

    .line 25
    invoke-interface {v5, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 26
    :cond_9
    check-cast v3, Loi/l;

    invoke-interface {v5}, Lz0/n;->J()V

    const/16 v4, 0x30

    .line 27
    invoke-virtual {v0, v2, v3, v5, v4}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->Render(Lz0/W;Loi/l;Lz0/n;I)V

    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    :goto_3
    invoke-interface {v5}, Lz0/n;->J()V

    .line 28
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;

    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;->getWebview()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;

    move-result-object v0

    invoke-interface {p1}, Lz0/r0;->p()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const v3, -0x615d173a

    invoke-interface {v5, v3}, Lz0/n;->P(I)V

    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;

    invoke-interface {v5, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v3

    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;

    .line 29
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez v3, :cond_a

    if-ne v6, p2, :cond_b

    .line 30
    :cond_a
    new-instance v6, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2$4$1;

    invoke-direct {v6, p1, v4, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2$4$1;-><init>(Lz0/r0;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;Lkotlin/coroutines/Continuation;)V

    .line 31
    invoke-interface {v5, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 32
    :cond_b
    check-cast v6, Loi/p;

    invoke-interface {v5}, Lz0/n;->J()V

    invoke-static {v0, v2, v6, v5}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 33
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;

    const/4 p1, 0x0

    invoke-virtual {p0, v5, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderSubViews(Lz0/n;I)V

    return-void
.end method
