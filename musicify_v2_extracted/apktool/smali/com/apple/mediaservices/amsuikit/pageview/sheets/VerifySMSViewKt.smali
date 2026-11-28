.class public final Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u001aW\u0010\u000c\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u00072\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0001\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001aW\u0010\u000c\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u00072\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0003\u00a2\u0006\u0004\u0008\u000c\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0005H\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\"\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0019\u00b2\u0006\u000e\u0010\u0018\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;",
        "verifySMS",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "state",
        "Lkotlin/Function0;",
        "",
        "onDismissRequest",
        "Lkotlin/Function1;",
        "onRequestNewCode",
        "onClose",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
        "handlerFactory",
        "VerifyView",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V",
        "",
        "isContinueLoading",
        "isResendLoading",
        "",
        "onContinue",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Loi/a;Loi/a;Lz0/n;I)V",
        "VerifySMSPreview",
        "(Lz0/n;I)V",
        "TAG",
        "Ljava/lang/String;",
        "verificationCode",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "VerifyView"


# direct methods
.method private static final VerifySMSPreview(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, 0x5f3ba7d1

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v9

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt;->getLambda$-1265837683$AMSUIKit_release()Loi/p;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v1, 0x0

    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/high16 v10, 0xc00000

    .line 35
    .line 36
    const/16 v11, 0x7f

    .line 37
    .line 38
    invoke-static/range {v1 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    .line 39
    .line 40
    .line 41
    :goto_1
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/K;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-direct {v0, p1, v1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/K;-><init>(II)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 54
    .line 55
    :cond_2
    return-void
.end method

.method private static final VerifySMSPreview$lambda$18(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p0, p0, 0x1

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifySMSPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static final VerifyView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object/from16 v10, p4

    move-object/from16 v11, p5

    move/from16 v12, p7

    const-string v2, "verifySMS"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "state"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onDismissRequest"

    invoke-static {v8, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onRequestNewCode"

    invoke-static {v9, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onClose"

    invoke-static {v10, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "handlerFactory"

    invoke-static {v11, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v2, -0x710841e9

    move-object/from16 v3, p6

    .line 1
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    move-result-object v5

    and-int/lit8 v2, v12, 0x6

    const/4 v13, 0x4

    if-nez v2, :cond_1

    invoke-virtual {v5, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    move v2, v13

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v12

    goto :goto_1

    :cond_1
    move v2, v12

    :goto_1
    and-int/lit8 v3, v12, 0x30

    if-nez v3, :cond_3

    invoke-virtual {v5, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_3
    and-int/lit16 v3, v12, 0x180

    if-nez v3, :cond_5

    invoke-virtual {v5, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x100

    goto :goto_3

    :cond_4
    const/16 v3, 0x80

    :goto_3
    or-int/2addr v2, v3

    :cond_5
    and-int/lit16 v3, v12, 0xc00

    if-nez v3, :cond_7

    invoke-virtual {v5, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    const/16 v3, 0x800

    goto :goto_4

    :cond_6
    const/16 v3, 0x400

    :goto_4
    or-int/2addr v2, v3

    :cond_7
    and-int/lit16 v3, v12, 0x6000

    const/16 v15, 0x4000

    if-nez v3, :cond_9

    invoke-virtual {v5, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    move v3, v15

    goto :goto_5

    :cond_8
    const/16 v3, 0x2000

    :goto_5
    or-int/2addr v2, v3

    :cond_9
    const/high16 v3, 0x30000

    and-int/2addr v3, v12

    if-nez v3, :cond_b

    invoke-virtual {v5, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a

    const/high16 v3, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v3, 0x10000

    :goto_6
    or-int/2addr v2, v3

    :cond_b
    const v3, 0x12493

    and-int/2addr v3, v2

    const v4, 0x12492

    if-ne v3, v4, :cond_c

    invoke-virtual {v5}, Lz0/q;->j()Z

    move-result v3

    if-nez v3, :cond_d

    :cond_c
    move v3, v2

    goto :goto_7

    .line 2
    :cond_d
    invoke-virtual {v5}, Lz0/q;->I()V

    move-object v6, v5

    goto/16 :goto_e

    .line 3
    :goto_7
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getDidAppear()Lz0/t0;

    move-result-object v2

    const v4, 0x6e3c21fe

    invoke-virtual {v5, v4}, Lz0/q;->P(I)V

    .line 4
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v4

    .line 5
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v4, v6, :cond_e

    .line 6
    new-instance v4, LI/Y0;

    const/4 v7, 0x6

    invoke-direct {v4, v7}, LI/Y0;-><init>(I)V

    .line 7
    invoke-virtual {v5, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 8
    :cond_e
    check-cast v4, Loi/l;

    const/4 v7, 0x0

    .line 9
    invoke-virtual {v5, v7}, Lz0/q;->Y(Z)V

    shr-int/lit8 v16, v3, 0x3

    and-int/lit8 v7, v16, 0xe

    or-int/lit16 v7, v7, 0xc00

    move-object/from16 v16, v6

    move v6, v7

    const/4 v7, 0x4

    move/from16 v17, v3

    const/4 v3, 0x0

    move-object/from16 v18, v16

    move/from16 v14, v17

    .line 10
    invoke-static/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt;->PageEventMetricsHandler(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;Lz0/n;II)V

    move-object v6, v5

    .line 11
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->isContinueLoading()Lz0/t0;

    move-result-object v2

    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    .line 12
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->isResendCodeLoading()Lz0/t0;

    move-result-object v2

    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v16

    const v2, -0x48fade91

    invoke-virtual {v6, v2}, Lz0/q;->P(I)V

    invoke-virtual {v6, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v3

    and-int/lit8 v4, v14, 0xe

    const/16 v17, 0x1

    if-ne v4, v13, :cond_f

    move/from16 v5, v17

    goto :goto_8

    :cond_f
    const/4 v5, 0x0

    :goto_8
    or-int/2addr v3, v5

    invoke-virtual {v6, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    const v5, 0xe000

    and-int/2addr v5, v14

    if-ne v5, v15, :cond_10

    move/from16 v5, v17

    goto :goto_9

    :cond_10
    const/4 v5, 0x0

    :goto_9
    or-int/2addr v3, v5

    .line 13
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v15, v18

    if-nez v3, :cond_12

    if-ne v5, v15, :cond_11

    goto :goto_a

    :cond_11
    move v10, v2

    move-object v3, v11

    move-object v2, v1

    move v11, v4

    move-object v1, v0

    goto :goto_b

    .line 14
    :cond_12
    :goto_a
    new-instance v0, LR4/f;

    const/4 v5, 0x1

    move-object v3, v11

    move v11, v4

    move-object v4, v10

    move v10, v2

    move-object/from16 v2, p0

    invoke-direct/range {v0 .. v5}, LR4/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object/from16 v19, v2

    move-object v2, v1

    move-object/from16 v1, v19

    .line 15
    invoke-virtual {v6, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    move-object v5, v0

    .line 16
    :goto_b
    check-cast v5, Loi/l;

    const/4 v0, 0x0

    .line 17
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 18
    invoke-virtual {v6, v10}, Lz0/q;->P(I)V

    invoke-virtual {v6, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v0

    if-ne v11, v13, :cond_13

    move/from16 v4, v17

    goto :goto_c

    :cond_13
    const/4 v4, 0x0

    :goto_c
    or-int/2addr v0, v4

    invoke-virtual {v6, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    and-int/lit16 v4, v14, 0x1c00

    const/16 v10, 0x800

    if-ne v4, v10, :cond_14

    goto :goto_d

    :cond_14
    const/16 v17, 0x0

    :goto_d
    or-int v0, v0, v17

    .line 19
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_15

    if-ne v4, v15, :cond_16

    .line 20
    :cond_15
    new-instance v4, Lcom/apple/mediaservices/amsuikit/pageview/sheets/I;

    invoke-direct {v4, v2, v1, v3, v9}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/I;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;)V

    .line 21
    invoke-virtual {v6, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 22
    :cond_16
    check-cast v4, Loi/a;

    const/4 v0, 0x0

    .line 23
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    shl-int/lit8 v0, v14, 0x9

    const/high16 v10, 0x70000

    and-int/2addr v0, v10

    or-int/2addr v0, v11

    move v2, v7

    move v7, v0

    move-object v0, v1

    move v1, v2

    move-object v3, v5

    move-object v5, v8

    move/from16 v2, v16

    .line 24
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Loi/a;Loi/a;Lz0/n;I)V

    :goto_e
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    move-result-object v8

    if-eqz v8, :cond_17

    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/J;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object v4, v9

    move v7, v12

    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/J;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;I)V

    .line 25
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    :cond_17
    return-void
.end method

.method private static final VerifyView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Loi/a;Loi/a;Lz0/n;I)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;",
            "ZZ",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v7, p5

    move/from16 v8, p7

    const v0, 0x1b832cc0

    move-object/from16 v1, p6

    .line 26
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    move-result-object v9

    and-int/lit8 v0, v8, 0x6

    move-object/from16 v1, p0

    if-nez v0, :cond_1

    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v8

    goto :goto_1

    :cond_1
    move v0, v8

    :goto_1
    and-int/lit8 v2, v8, 0x30

    if-nez v2, :cond_3

    move/from16 v2, p1

    invoke-virtual {v9, v2}, Lz0/q;->c(Z)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v0, v5

    goto :goto_3

    :cond_3
    move/from16 v2, p1

    :goto_3
    and-int/lit16 v5, v8, 0x180

    if-nez v5, :cond_5

    invoke-virtual {v9, v3}, Lz0/q;->c(Z)Z

    move-result v5

    if-eqz v5, :cond_4

    const/16 v5, 0x100

    goto :goto_4

    :cond_4
    const/16 v5, 0x80

    :goto_4
    or-int/2addr v0, v5

    :cond_5
    and-int/lit16 v5, v8, 0xc00

    const/16 v6, 0x800

    if-nez v5, :cond_7

    invoke-virtual {v9, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    move v5, v6

    goto :goto_5

    :cond_6
    const/16 v5, 0x400

    :goto_5
    or-int/2addr v0, v5

    :cond_7
    and-int/lit16 v5, v8, 0x6000

    if-nez v5, :cond_9

    move-object/from16 v5, p4

    invoke-virtual {v9, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_8

    const/16 v10, 0x4000

    goto :goto_6

    :cond_8
    const/16 v10, 0x2000

    :goto_6
    or-int/2addr v0, v10

    goto :goto_7

    :cond_9
    move-object/from16 v5, p4

    :goto_7
    const/high16 v10, 0x30000

    and-int/2addr v10, v8

    const/high16 v11, 0x20000

    if-nez v10, :cond_b

    invoke-virtual {v9, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_a

    move v10, v11

    goto :goto_8

    :cond_a
    const/high16 v10, 0x10000

    :goto_8
    or-int/2addr v0, v10

    :cond_b
    move v10, v0

    const v0, 0x12493

    and-int/2addr v0, v10

    const v12, 0x12492

    if-ne v0, v12, :cond_d

    invoke-virtual {v9}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_c

    goto :goto_9

    .line 27
    :cond_c
    invoke-virtual {v9}, Lz0/q;->I()V

    move-object/from16 v16, v9

    goto/16 :goto_c

    :cond_d
    :goto_9
    const/4 v0, 0x0

    .line 28
    new-array v12, v0, [Ljava/lang/Object;

    const v13, 0x6e3c21fe

    invoke-virtual {v9, v13}, Lz0/q;->P(I)V

    .line 29
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v13

    .line 30
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v13, v14, :cond_e

    .line 31
    new-instance v13, LSa/h;

    const/4 v15, 0x5

    invoke-direct {v13, v15}, LSa/h;-><init>(I)V

    .line 32
    invoke-virtual {v9, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 33
    :cond_e
    check-cast v13, Loi/a;

    .line 34
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    const/16 v15, 0x30

    .line 35
    invoke-static {v12, v13, v9, v15}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lz0/t0;

    const v13, 0x4c5de2

    invoke-virtual {v9, v13}, Lz0/q;->P(I)V

    const/high16 v13, 0x70000

    and-int/2addr v13, v10

    if-ne v13, v11, :cond_f

    const/4 v11, 0x1

    goto :goto_a

    :cond_f
    move v11, v0

    .line 36
    :goto_a
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v13

    if-nez v11, :cond_10

    if-ne v13, v14, :cond_11

    .line 37
    :cond_10
    new-instance v13, Lcom/apple/mediaservices/amsuikit/pageview/controls/g;

    const/4 v11, 0x1

    invoke-direct {v13, v11, v7}, Lcom/apple/mediaservices/amsuikit/pageview/controls/g;-><init>(ILoi/a;)V

    .line 38
    invoke-virtual {v9, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 39
    :cond_11
    check-cast v13, Loi/a;

    .line 40
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 41
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    const-string v15, "VerifyView"

    invoke-static {v11, v15}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v15

    .line 42
    const-string v0, "code-continue"

    invoke-static {v11, v0}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v11

    const v0, -0x615d173a

    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    and-int/lit16 v0, v10, 0x1c00

    if-ne v0, v6, :cond_12

    const/4 v0, 0x1

    goto :goto_b

    :cond_12
    const/4 v0, 0x0

    :goto_b
    invoke-virtual {v9, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v0, v6

    .line 43
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_13

    if-ne v6, v14, :cond_14

    .line 44
    :cond_13
    new-instance v6, Lb9/y;

    const/4 v0, 0x2

    invoke-direct {v6, v4, v0, v12}, Lb9/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 45
    invoke-virtual {v9, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 46
    :cond_14
    move-object v14, v6

    check-cast v14, Loi/a;

    const/4 v0, 0x0

    .line 47
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    move-object v5, v12

    move-object v12, v14

    xor-int/lit8 v14, v3, 0x1

    .line 48
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;

    move-object/from16 v6, p4

    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Lz0/t0;Loi/a;)V

    const v1, 0x2cef2292

    const/4 v2, 0x1

    invoke-static {v1, v2, v0, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v0

    shl-int/lit8 v1, v10, 0x9

    const v2, 0xe000

    and-int/2addr v1, v2

    const v2, 0x1801b0

    or-int v17, v1, v2

    const/16 v18, 0x0

    move-object/from16 v16, v9

    move-object v9, v13

    move-object v10, v15

    move/from16 v13, p1

    move-object v15, v0

    .line 49
    invoke-static/range {v9 .. v18}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSScaffoldKt;->SMSScaffold(Loi/a;LO0/i;LO0/i;Loi/a;ZZLoi/q;Lz0/n;II)V

    :goto_c
    invoke-virtual/range {v16 .. v16}, Lz0/q;->a0()Lz0/S0;

    move-result-object v9

    if-eqz v9, :cond_15

    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/L;

    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object v6, v7

    move v7, v8

    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/L;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Loi/a;Loi/a;I)V

    .line 50
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    :cond_15
    return-void
.end method

.method private static final VerifyView$lambda$1$lambda$0(Lgk/z;)Lkotlin/Unit;
    .locals 3

    .line 1
    const-string v0, "$this$PageEventMetricsHandler"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->INSTANCE:Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getPageContext()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "transient"

    .line 13
    .line 14
    invoke-static {p0, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getPageIdentifier()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "pmtShipVerifySMS"

    .line 22
    .line 23
    invoke-static {p0, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getPageType()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, "account"

    .line 31
    .line 32
    invoke-static {p0, v0, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
.end method

.method private static final VerifyView$lambda$10$lambda$9()Lz0/t0;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private static final VerifyView$lambda$11(Lz0/t0;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/String;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final VerifyView$lambda$12(Lz0/t0;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final VerifyView$lambda$14$lambda$13(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private static final VerifyView$lambda$16$lambda$15(Loi/l;Lz0/t0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView$lambda$11(Lz0/t0;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method

.method private static final VerifyView$lambda$17(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Loi/a;Loi/a;ILz0/n;I)Lkotlin/Unit;
    .locals 8

    .line 1
    or-int/lit8 p6, p6, 0x1

    .line 2
    .line 3
    invoke-static {p6}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v7

    .line 7
    move-object v0, p0

    .line 8
    move v1, p1

    .line 9
    move v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move-object v5, p5

    .line 13
    move-object v6, p7

    .line 14
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Loi/a;Loi/a;Lz0/n;I)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method private static final VerifyView$lambda$4$lambda$3(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/a;Ljava/lang/String;)Lkotlin/Unit;
    .locals 10

    .line 1
    const-string v0, "verificationCode"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LI/X0;

    .line 7
    .line 8
    const/4 v1, 0x4

    .line 9
    invoke-direct {v0, v1}, LI/X0;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static {p0, v2, v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->handleClickMetricsEvent$AMSUIKit_release$default(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->isContinueLoading()Lz0/t0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getScope$AMSUIKit_release()LNj/G;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;

    .line 31
    .line 32
    const/4 v9, 0x0

    .line 33
    move-object v4, p0

    .line 34
    move-object v6, p1

    .line 35
    move-object v7, p2

    .line 36
    move-object v8, p3

    .line 37
    move-object v5, p4

    .line 38
    invoke-direct/range {v3 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$2$1$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    const/4 p0, 0x3

    .line 42
    invoke-static {v0, v2, v2, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0
.end method

.method private static final VerifyView$lambda$4$lambda$3$lambda$2(Lgk/z;)Lkotlin/Unit;
    .locals 3

    .line 1
    const-string v0, "$this$handleClickMetricsEvent"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->INSTANCE:Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getActionType()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "navigate"

    .line 13
    .line 14
    invoke-static {p0, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getPageContext()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "transient"

    .line 22
    .line 23
    invoke-static {p0, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getPageIdentifier()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-string v2, "pmtShipVerifySMS"

    .line 31
    .line 32
    invoke-static {p0, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getPageType()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-string v2, "account"

    .line 40
    .line 41
    invoke-static {p0, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getTargetIdentifier()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v2, "Continue"

    .line 49
    .line 50
    invoke-static {p0, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getTargetType()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v1, "button"

    .line 58
    .line 59
    invoke-static {p0, v0, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0
.end method

.method private static final VerifyView$lambda$7$lambda$6(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;)Lkotlin/Unit;
    .locals 9

    .line 1
    new-instance v0, LI/W0;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, LI/W0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-static {p0, v2, v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->handleClickMetricsEvent$AMSUIKit_release$default(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->isResendCodeLoading()Lz0/t0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getScope$AMSUIKit_release()LNj/G;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$3$1$2;

    .line 26
    .line 27
    const/4 v8, 0x0

    .line 28
    move-object v4, p0

    .line 29
    move-object v5, p1

    .line 30
    move-object v6, p2

    .line 31
    move-object v7, p3

    .line 32
    invoke-direct/range {v3 .. v8}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$3$1$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 33
    .line 34
    .line 35
    const/4 p0, 0x3

    .line 36
    invoke-static {v0, v2, v2, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method

.method private static final VerifyView$lambda$7$lambda$6$lambda$5(Lgk/z;)Lkotlin/Unit;
    .locals 3

    .line 1
    const-string v0, "$this$handleClickMetricsEvent"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->INSTANCE:Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getActionType()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "navigate"

    .line 13
    .line 14
    invoke-static {p0, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getPageContext()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "transient"

    .line 22
    .line 23
    invoke-static {p0, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getPageIdentifier()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-string v2, "pmtShipVerifySMS"

    .line 31
    .line 32
    invoke-static {p0, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getPageType()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-string v2, "account"

    .line 40
    .line 41
    invoke-static {p0, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getTargetIdentifier()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v2, "ResendCode"

    .line 49
    .line 50
    invoke-static {p0, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;->getTargetType()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v1, "link"

    .line 58
    .line 59
    invoke-static {p0, v0, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0
.end method

.method private static final VerifyView$lambda$8(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;ILz0/n;I)Lkotlin/Unit;
    .locals 8

    .line 1
    or-int/lit8 p6, p6, 0x1

    .line 2
    .line 3
    invoke-static {p6}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v7

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move-object v5, p5

    .line 13
    move-object v6, p7

    .line 14
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Loi/a;Loi/a;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView$lambda$17(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Loi/a;Loi/a;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$VerifyView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Loi/a;Loi/a;Lz0/n;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Loi/a;Loi/a;Lz0/n;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$VerifyView$lambda$11(Lz0/t0;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView$lambda$11(Lz0/t0;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$VerifyView$lambda$12(Lz0/t0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView$lambda$12(Lz0/t0;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/a;Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView$lambda$4$lambda$3(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/a;Ljava/lang/String;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c()Lz0/t0;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView$lambda$10$lambda$9()Lz0/t0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic d(Lgk/z;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView$lambda$4$lambda$3$lambda$2(Lgk/z;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lgk/z;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView$lambda$7$lambda$6$lambda$5(Lgk/z;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Loi/l;Lz0/t0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView$lambda$16$lambda$15(Loi/l;Lz0/t0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView$lambda$8(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView$lambda$14$lambda$13(Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifySMSPreview$lambda$18(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Lgk/z;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView$lambda$1$lambda$0(Lgk/z;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView$lambda$7$lambda$6(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
