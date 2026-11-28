.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt;->ViewNavigationPreview(Lz0/n;I)V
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
.field final synthetic $animated:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $rootView:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

.field final synthetic $scope:LNj/G;

.field final synthetic $viewFactory:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LNj/G;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            "LNj/G;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1;->$viewFactory:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1;->$rootView:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1;->$scope:LNj/G;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1;->$animated:Lz0/t0;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lz0/t0;LNj/G;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1;->invoke$lambda$3$lambda$2$lambda$1(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lz0/t0;LNj/G;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$3$lambda$2$lambda$1(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lz0/t0;LNj/G;)Lkotlin/Unit;
    .locals 8

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;->None:Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents$None;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->makeNavigationView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    move-object v5, p0

    .line 12
    move-object v6, p1

    .line 13
    move-object v7, p2

    .line 14
    invoke-direct/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;-><init>(IILcom/apple/mediaservices/amskit/webcontainers/INavigationView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;Lcom/apple/mediaservices/amskit/webcontainers/IView;Lz0/t0;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, Ljava/util/Stack;

    .line 18
    .line 19
    invoke-direct {p0}, Ljava/util/Stack;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-static {v1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt;->access$makeTestNavView(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Ljava/util/Stack;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1$1$1$1$navView$1$1;

    .line 30
    .line 31
    const/4 p2, 0x0

    .line 32
    invoke-direct {p0, v4, p1, v1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1$1$1$1$navView$1$1;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Lkotlin/coroutines/Continuation;)V

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x3

    .line 36
    invoke-static {p3, p2, p2, p0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 37
    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    invoke-virtual {v6, v4, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->present(Lcom/apple/mediaservices/amskit/webcontainers/IView;Z)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 15

    move-object/from16 v10, p1

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    invoke-interface {v10}, Lz0/n;->j()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v10}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    invoke-static {v0, v1}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object v0

    .line 5
    sget-wide v1, LV0/y;->f:J

    .line 6
    sget-object v3, LV0/a0;->a:LV0/a0$a;

    invoke-static {v0, v1, v2, v3}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1;->$viewFactory:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;

    iget-object v13, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1;->$rootView:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1;->$scope:LNj/G;

    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1;->$animated:Lz0/t0;

    .line 8
    sget-object v3, LO0/c$a;->a:LO0/e;

    const/4 v4, 0x0

    .line 9
    invoke-static {v3, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v3

    .line 10
    invoke-interface {v10}, Lz0/n;->m()J

    move-result-wide v4

    .line 11
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    .line 12
    invoke-interface {v10}, Lz0/n;->q()Lz0/J0;

    move-result-object v5

    .line 13
    invoke-static {v0, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v0

    .line 14
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 16
    invoke-interface {v10}, Lz0/n;->k()Lz0/c;

    move-result-object v7

    const/4 v14, 0x0

    if-eqz v7, :cond_7

    .line 17
    invoke-interface {v10}, Lz0/n;->G()V

    .line 18
    invoke-interface {v10}, Lz0/n;->g()Z

    move-result v7

    if-eqz v7, :cond_2

    .line 19
    invoke-interface {v10, v6}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 20
    :cond_2
    invoke-interface {v10}, Lz0/n;->r()V

    .line 21
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 22
    invoke-static {v3, v6, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 23
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 24
    invoke-static {v5, v3, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 25
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 26
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 27
    invoke-static {v10, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 28
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 29
    invoke-static {v10, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 30
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 31
    invoke-static {v0, v3, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v0, -0x48fade91

    .line 32
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    invoke-interface {v10, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v0

    invoke-interface {v10, v13}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-interface {v10, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    .line 33
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_3

    .line 34
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v3, v0, :cond_4

    .line 35
    :cond_3
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/T;

    invoke-direct {v3, v1, v13, p0, v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/T;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lz0/t0;LNj/G;)V

    .line 36
    invoke-interface {v10, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 37
    :cond_4
    move-object v0, v3

    check-cast v0, Loi/a;

    invoke-interface {v10}, Lz0/n;->J()V

    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitViewFactoryKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitViewFactoryKt;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitViewFactoryKt;->getLambda$1108897357$AMSUIKit_release()Loi/q;

    move-result-object v9

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/high16 v11, 0x30000000

    const/16 v12, 0x1fe

    invoke-static/range {v0 .. v12}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 38
    invoke-virtual {v13}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->getPresentedView$AMSUIKit_release()Lz0/D1;

    move-result-object p0

    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;

    if-eqz p0, :cond_5

    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;->getState()LI/b0;

    move-result-object v14

    :cond_5
    const p0, -0x74bc0f7a

    invoke-interface {v10, p0}, Lz0/n;->P(I)V

    if-eqz v14, :cond_6

    .line 39
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1$1$2;

    invoke-direct {p0, v13}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1$1$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)V

    const v0, 0x482e1fae

    const/4 v1, 0x1

    invoke-static {v0, v1, p0, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object p0

    const/16 v0, 0x30

    invoke-static {v14, p0, v10, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->ModalDialogForBottomSheet(LI/b0;Loi/p;Lz0/n;I)V

    :cond_6
    invoke-interface {v10}, Lz0/n;->J()V

    .line 40
    invoke-interface {v10}, Lz0/n;->u()V

    return-void

    .line 41
    :cond_7
    invoke-static {}, LNj/K;->g()V

    throw v14
.end method
