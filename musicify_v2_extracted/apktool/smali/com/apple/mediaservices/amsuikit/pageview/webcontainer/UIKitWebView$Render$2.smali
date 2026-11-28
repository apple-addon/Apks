.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;->Render(Lz0/n;I)V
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
.field final synthetic $graphicsLayer:LY0/e;

.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;LY0/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->$graphicsLayer:LY0/e;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(LY0/e;LX0/c;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->invoke$lambda$3$lambda$2(LY0/e;LX0/c;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(LX0/c;LX0/e;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->invoke$lambda$3$lambda$2$lambda$1(LX0/c;LX0/e;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;Landroid/content/Context;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->invoke$lambda$5$lambda$4(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;Landroid/content/Context;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;ILandroid/view/View;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->invoke$lambda$7$lambda$6(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;ILandroid/view/View;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$3$lambda$2(LY0/e;LX0/c;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$drawWithContent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/c0;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/c0;-><init>(LX0/c;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1, p0, v0}, LX0/e;->t0(LX0/c;LY0/e;Loi/l;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p1, p0}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method private static final invoke$lambda$3$lambda$2$lambda$1(LX0/c;LX0/e;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$record"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LX0/c;->Z1()V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final invoke$lambda$5$lambda$4(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;Landroid/content/Context;)Landroid/view/View;
    .locals 1

    .line 1
    const-string v0, "activityContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;->getView(Landroid/content/Context;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final invoke$lambda$7$lambda$6(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;ILandroid/view/View;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;->setXMLTheme(I)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 13

    and-int/lit8 v1, p2, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    invoke-interface {p1}, Lz0/n;->j()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    sget-object v1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v2, 0x6

    invoke-virtual {v1, p1, v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v3

    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getTintColor-0d7_KjU()J

    move-result-wide v5

    .line 4
    new-instance v3, LV0/y;

    invoke-direct {v3, v5, v6}, LV0/y;-><init>(J)V

    const v7, -0x615d173a

    .line 5
    invoke-interface {p1, v7}, Lz0/n;->P(I)V

    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;

    invoke-interface {p1, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v8

    invoke-interface {p1, v5, v6}, Lz0/n;->f(J)Z

    move-result v9

    or-int/2addr v8, v9

    iget-object v9, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;

    .line 6
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v10

    .line 7
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    const/4 v12, 0x0

    if-nez v8, :cond_2

    if-ne v10, v11, :cond_3

    .line 8
    :cond_2
    new-instance v10, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2$1$1;

    invoke-direct {v10, v9, v5, v6, v12}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2$1$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;JLkotlin/coroutines/Continuation;)V

    .line 9
    invoke-interface {p1, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 10
    :cond_3
    check-cast v10, Loi/p;

    invoke-interface {p1}, Lz0/n;->J()V

    invoke-static {v3, v10, p1}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 11
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;

    const/4 v8, 0x0

    invoke-virtual {v3, p1, v8}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;->getWebViewState(Lz0/n;I)Lz0/D1;

    move-result-object v3

    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;

    if-nez v3, :cond_4

    const v1, 0x2d17e097

    .line 12
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    const/4 v1, 0x1

    invoke-static {v12, p1, v8, v1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/LoadingViewKt;->LoadingView(LO0/i;Lz0/n;II)V

    invoke-interface {p1}, Lz0/n;->J()V

    goto/16 :goto_2

    :cond_4
    const v5, 0x75e555c4

    .line 13
    invoke-interface {p1, v5}, Lz0/n;->P(I)V

    .line 14
    invoke-virtual {v1, p1, v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v5

    invoke-virtual {v5}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getDarkTheme()Z

    move-result v5

    if-eqz v5, :cond_5

    const v5, 0x75e70650

    .line 15
    invoke-interface {p1, v5}, Lz0/n;->P(I)V

    .line 16
    invoke-virtual {v1, p1, v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getWebContainerTheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;->getDarkModeXMLTheme()I

    move-result v1

    .line 17
    invoke-interface {p1}, Lz0/n;->J()V

    goto :goto_1

    :cond_5
    const v5, 0x75e8b0af

    .line 18
    invoke-interface {p1, v5}, Lz0/n;->P(I)V

    .line 19
    invoke-virtual {v1, p1, v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getWebContainerTheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;->getLightModeXMLTheme()I

    move-result v1

    .line 20
    invoke-interface {p1}, Lz0/n;->J()V

    .line 21
    :goto_1
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    const-string v5, "WebView"

    invoke-static {v2, v5}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v2

    const v5, 0x4c5de2

    invoke-interface {p1, v5}, Lz0/n;->P(I)V

    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->$graphicsLayer:LY0/e;

    invoke-interface {p1, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v6

    iget-object v9, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->$graphicsLayer:LY0/e;

    .line 22
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v10

    if-nez v6, :cond_6

    if-ne v10, v11, :cond_7

    .line 23
    :cond_6
    new-instance v10, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/h;

    const/4 v6, 0x1

    invoke-direct {v10, v9, v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/h;-><init>(Ljava/lang/Object;I)V

    .line 24
    invoke-interface {p1, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 25
    :cond_7
    check-cast v10, Loi/l;

    invoke-interface {p1}, Lz0/n;->J()V

    invoke-static {v2, v10}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    move-result-object v2

    invoke-interface {p1, v5}, Lz0/n;->P(I)V

    invoke-interface {p1, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v5

    .line 26
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_8

    if-ne v6, v11, :cond_9

    .line 27
    :cond_8
    new-instance v6, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/d0;

    invoke-direct {v6, v3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/d0;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;)V

    .line 28
    invoke-interface {p1, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 29
    :cond_9
    check-cast v6, Loi/l;

    invoke-interface {p1}, Lz0/n;->J()V

    .line 30
    invoke-interface {p1, v7}, Lz0/n;->P(I)V

    invoke-interface {p1, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v5

    invoke-interface {p1, v1}, Lz0/n;->e(I)Z

    move-result v7

    or-int/2addr v5, v7

    .line 31
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v5, :cond_a

    if-ne v7, v11, :cond_b

    .line 32
    :cond_a
    new-instance v7, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/e0;

    invoke-direct {v7, v3, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/e0;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;I)V

    .line 33
    invoke-interface {p1, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 34
    :cond_b
    move-object v3, v7

    check-cast v3, Loi/l;

    invoke-interface {p1}, Lz0/n;->J()V

    const/4 v5, 0x0

    move-object v1, v6

    const/4 v6, 0x0

    move-object v4, p1

    .line 35
    invoke-static/range {v1 .. v6}, LR1/e;->b(Loi/l;LO0/i;Loi/l;Lz0/n;II)V

    .line 36
    invoke-interface {p1}, Lz0/n;->J()V

    .line 37
    :goto_2
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;

    invoke-virtual {v0, p1, v8}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderSubViews(Lz0/n;I)V

    return-void
.end method
