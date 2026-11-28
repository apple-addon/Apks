.class public final Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u001aI\u0010\u000c\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0001\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001aK\u0010\u000c\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00082\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0004H\u0003\u00a2\u0006\u0004\u0008\u000c\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\u0006H\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\"\u0014\u0010\u0017\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a\u00b2\u0006\u000e\u0010\u0019\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "state",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;",
        "sendSMS",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;",
        "",
        "onContinue",
        "Lkotlin/Function0;",
        "onDismissRequest",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
        "handlerFactory",
        "SendSMSView",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V",
        "",
        "carrierName",
        "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;",
        "error",
        "",
        "isLoading",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;ZLoi/a;Loi/l;Lz0/n;I)V",
        "SendSMSViewPreview",
        "(Lz0/n;I)V",
        "TAG",
        "Ljava/lang/String;",
        "phoneNumber",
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
.field private static final TAG:Ljava/lang/String; = "SendSMSView"


# direct methods
.method public static final SendSMSView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;",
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

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object/from16 v10, p4

    move/from16 v11, p6

    const-string v1, "state"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "sendSMS"

    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "onContinue"

    invoke-static {v8, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "onDismissRequest"

    invoke-static {v9, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "handlerFactory"

    invoke-static {v10, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v1, 0x45b48c47

    move-object/from16 v2, p5

    .line 1
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    move-result-object v4

    and-int/lit8 v1, v11, 0x6

    if-nez v1, :cond_1

    invoke-virtual {v4, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v11

    goto :goto_1

    :cond_1
    move v1, v11

    :goto_1
    and-int/lit8 v2, v11, 0x30

    const/16 v12, 0x20

    if-nez v2, :cond_3

    invoke-virtual {v4, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    move v2, v12

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v1, v2

    :cond_3
    and-int/lit16 v2, v11, 0x180

    const/16 v13, 0x100

    if-nez v2, :cond_5

    invoke-virtual {v4, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    move v2, v13

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v1, v2

    :cond_5
    and-int/lit16 v2, v11, 0xc00

    if-nez v2, :cond_7

    invoke-virtual {v4, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x800

    goto :goto_4

    :cond_6
    const/16 v2, 0x400

    :goto_4
    or-int/2addr v1, v2

    :cond_7
    and-int/lit16 v2, v11, 0x6000

    if-nez v2, :cond_9

    invoke-virtual {v4, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    const/16 v2, 0x4000

    goto :goto_5

    :cond_8
    const/16 v2, 0x2000

    :goto_5
    or-int/2addr v1, v2

    :cond_9
    move v14, v1

    and-int/lit16 v1, v14, 0x2493

    const/16 v2, 0x2492

    if-ne v1, v2, :cond_b

    invoke-virtual {v4}, Lz0/q;->j()Z

    move-result v1

    if-nez v1, :cond_a

    goto :goto_6

    .line 2
    :cond_a
    invoke-virtual {v4}, Lz0/q;->I()V

    goto/16 :goto_9

    .line 3
    :cond_b
    :goto_6
    invoke-virtual {v7}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;->getDidAppear()Lz0/t0;

    move-result-object v1

    const v2, 0x6e3c21fe

    invoke-virtual {v4, v2}, Lz0/q;->P(I)V

    .line 4
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v2

    .line 5
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v2, v15, :cond_c

    .line 6
    new-instance v2, LO/u;

    const/4 v3, 0x3

    invoke-direct {v2, v3}, LO/u;-><init>(I)V

    .line 7
    invoke-virtual {v4, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 8
    :cond_c
    move-object v3, v2

    check-cast v3, Loi/l;

    const/4 v2, 0x0

    .line 9
    invoke-virtual {v4, v2}, Lz0/q;->Y(Z)V

    and-int/lit8 v5, v14, 0xe

    or-int/lit16 v5, v5, 0xc00

    const/4 v6, 0x4

    move/from16 v16, v2

    const/4 v2, 0x0

    .line 10
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt;->PageEventMetricsHandler(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;Lz0/n;II)V

    .line 11
    invoke-virtual {v7}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;->getCarrierName()Ljava/lang/String;

    move-result-object v1

    .line 12
    invoke-virtual {v7}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;->getError()Lz0/t0;

    move-result-object v2

    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 13
    invoke-virtual {v7}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;->isLoading()Lz0/t0;

    move-result-object v3

    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    const v5, -0x48fade91

    .line 14
    invoke-virtual {v4, v5}, Lz0/q;->P(I)V

    invoke-virtual {v4, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    and-int/lit8 v6, v14, 0x70

    const/16 v16, 0x1

    if-ne v6, v12, :cond_d

    move/from16 v6, v16

    goto :goto_7

    :cond_d
    const/4 v6, 0x0

    :goto_7
    or-int/2addr v5, v6

    invoke-virtual {v4, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    and-int/lit16 v6, v14, 0x380

    if-ne v6, v13, :cond_e

    goto :goto_8

    :cond_e
    const/16 v16, 0x0

    :goto_8
    or-int v5, v5, v16

    .line 15
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_f

    if-ne v6, v15, :cond_10

    .line 16
    :cond_f
    new-instance v6, Lcom/apple/mediaservices/amsuikit/pageview/sheets/l;

    invoke-direct {v6, v0, v7, v10, v8}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/l;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;)V

    .line 17
    invoke-virtual {v4, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 18
    :cond_10
    check-cast v6, Loi/l;

    const/4 v5, 0x0

    .line 19
    invoke-virtual {v4, v5}, Lz0/q;->Y(Z)V

    and-int/lit16 v5, v14, 0x1c00

    move v0, v5

    move-object v5, v4

    move-object v4, v6

    move v6, v0

    move-object v0, v1

    move-object v1, v2

    move v2, v3

    move-object v3, v9

    .line 20
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;ZLoi/a;Loi/l;Lz0/n;I)V

    move-object v4, v5

    :goto_9
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    move-result-object v9

    if-eqz v9, :cond_11

    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/m;

    move-object/from16 v1, p0

    move-object/from16 v4, p3

    move-object v2, v7

    move-object v3, v8

    move-object v5, v10

    move v6, v11

    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/m;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;I)V

    .line 21
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    :cond_11
    return-void
.end method

.method private static final SendSMSView(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;ZLoi/a;Loi/l;Lz0/n;I)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;",
            "Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    move-object/from16 v4, p3

    move-object/from16 v9, p4

    move/from16 v0, p6

    const v1, -0x29924217

    move-object/from16 v2, p5

    .line 22
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    move-result-object v12

    and-int/lit8 v1, v0, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p0

    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v0

    goto :goto_1

    :cond_1
    move-object/from16 v1, p0

    move v2, v0

    :goto_1
    and-int/lit8 v3, v0, 0x30

    move-object/from16 v8, p1

    if-nez v3, :cond_3

    invoke-virtual {v12, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_3
    and-int/lit16 v3, v0, 0x180

    if-nez v3, :cond_5

    move/from16 v3, p2

    invoke-virtual {v12, v3}, Lz0/q;->c(Z)Z

    move-result v5

    if-eqz v5, :cond_4

    const/16 v5, 0x100

    goto :goto_3

    :cond_4
    const/16 v5, 0x80

    :goto_3
    or-int/2addr v2, v5

    goto :goto_4

    :cond_5
    move/from16 v3, p2

    :goto_4
    and-int/lit16 v5, v0, 0xc00

    const/16 v6, 0x800

    if-nez v5, :cond_7

    invoke-virtual {v12, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    move v5, v6

    goto :goto_5

    :cond_6
    const/16 v5, 0x400

    :goto_5
    or-int/2addr v2, v5

    :cond_7
    and-int/lit16 v5, v0, 0x6000

    const/16 v7, 0x4000

    if-nez v5, :cond_9

    invoke-virtual {v12, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    move v5, v7

    goto :goto_6

    :cond_8
    const/16 v5, 0x2000

    :goto_6
    or-int/2addr v2, v5

    :cond_9
    and-int/lit16 v5, v2, 0x2493

    const/16 v10, 0x2492

    if-ne v5, v10, :cond_b

    invoke-virtual {v12}, Lz0/q;->j()Z

    move-result v5

    if-nez v5, :cond_a

    goto :goto_7

    .line 23
    :cond_a
    invoke-virtual {v12}, Lz0/q;->I()V

    goto/16 :goto_a

    :cond_b
    :goto_7
    const/4 v5, 0x0

    .line 24
    new-array v10, v5, [Ljava/lang/Object;

    const v11, 0x6e3c21fe

    invoke-virtual {v12, v11}, Lz0/q;->P(I)V

    .line 25
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v11

    .line 26
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v11, v13, :cond_c

    .line 27
    new-instance v11, LRb/l;

    const/4 v14, 0x5

    invoke-direct {v11, v14}, LRb/l;-><init>(I)V

    .line 28
    invoke-virtual {v12, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 29
    :cond_c
    check-cast v11, Loi/a;

    .line 30
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    const/16 v14, 0x30

    .line 31
    invoke-static {v10, v11, v12, v14}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lz0/t0;

    const v11, 0x4c5de2

    invoke-virtual {v12, v11}, Lz0/q;->P(I)V

    and-int/lit16 v11, v2, 0x1c00

    if-ne v11, v6, :cond_d

    const/4 v6, 0x1

    goto :goto_8

    :cond_d
    move v6, v5

    .line 32
    :goto_8
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v11

    if-nez v6, :cond_e

    if-ne v11, v13, :cond_f

    .line 33
    :cond_e
    new-instance v11, LN5/S;

    const/16 v6, 0x9

    invoke-direct {v11, v4, v6}, LN5/S;-><init>(Ljava/lang/Object;I)V

    .line 34
    invoke-virtual {v12, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 35
    :cond_f
    check-cast v11, Loi/a;

    .line 36
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 37
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    const-string v15, "SendSMSView"

    invoke-static {v6, v15}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v15

    .line 38
    const-string v14, "phone-number-continue"

    invoke-static {v6, v14}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v14

    const v6, -0x615d173a

    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    const v16, 0xe000

    and-int v6, v2, v16

    if-ne v6, v7, :cond_10

    const/4 v6, 0x1

    goto :goto_9

    :cond_10
    move v6, v5

    :goto_9
    invoke-virtual {v12, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v6, v7

    .line 39
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_11

    if-ne v7, v13, :cond_12

    .line 40
    :cond_11
    new-instance v7, Lb0/Q;

    const/4 v6, 0x2

    invoke-direct {v7, v9, v6, v10}, Lb0/Q;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 41
    invoke-virtual {v12, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 42
    :cond_12
    move-object v13, v7

    check-cast v13, Loi/a;

    .line 43
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 44
    new-instance v5, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;

    move-object v6, v1

    move v7, v3

    invoke-direct/range {v5 .. v10}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;-><init>(Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;Loi/l;Lz0/t0;)V

    const v1, 0x174fecd7

    const/4 v3, 0x1

    invoke-static {v1, v3, v5, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v1

    shl-int/lit8 v2, v2, 0x6

    and-int v2, v2, v16

    const v3, 0x1b01b0

    or-int/2addr v2, v3

    move-object v7, v14

    const/4 v14, 0x0

    const/4 v10, 0x1

    move/from16 v9, p2

    move-object v5, v11

    move-object v8, v13

    move-object v6, v15

    move-object v11, v1

    move v13, v2

    .line 45
    invoke-static/range {v5 .. v14}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSScaffoldKt;->SMSScaffold(Loi/a;LO0/i;LO0/i;Loi/a;ZZLoi/q;Lz0/n;II)V

    :goto_a
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    move-result-object v7

    if-eqz v7, :cond_13

    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/o;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v5, p4

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/o;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;ZLoi/a;Loi/l;I)V

    .line 46
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    :cond_13
    return-void
.end method

.method private static final SendSMSView$lambda$1$lambda$0(Lgk/z;)Lkotlin/Unit;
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
    const-string v2, "CarrierPhoneNumberLink"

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

.method private static final SendSMSView$lambda$11$lambda$10(Loi/a;)Lkotlin/Unit;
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

.method private static final SendSMSView$lambda$13$lambda$12(Loi/l;Lz0/t0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView$lambda$8(Lz0/t0;)Ljava/lang/String;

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

.method private static final SendSMSView$lambda$14(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;ZLoi/a;Loi/l;ILz0/n;I)Lkotlin/Unit;
    .locals 7

    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 2
    .line 3
    invoke-static {p5}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v6

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move-object v5, p6

    .line 13
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;ZLoi/a;Loi/l;Lz0/n;I)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method private static final SendSMSView$lambda$4$lambda$3(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;Ljava/lang/String;)Lkotlin/Unit;
    .locals 10

    .line 1
    const-string v0, "phoneNumber"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/common/views/N0;

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    invoke-direct {v0, v1}, Lcom/apple/android/music/common/views/N0;-><init>(I)V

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
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getScope$AMSUIKit_release()LNj/G;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;

    .line 22
    .line 23
    const/4 v9, 0x0

    .line 24
    move-object v5, p0

    .line 25
    move-object v4, p1

    .line 26
    move-object v7, p2

    .line 27
    move-object v8, p3

    .line 28
    move-object v6, p4

    .line 29
    invoke-direct/range {v3 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$2$1$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x3

    .line 33
    invoke-static {v0, v2, v2, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method

.method private static final SendSMSView$lambda$4$lambda$3$lambda$2(Lgk/z;)Lkotlin/Unit;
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
    const-string v2, "CarrierPhoneNumberLink"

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

.method private static final SendSMSView$lambda$5(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;ILz0/n;I)Lkotlin/Unit;
    .locals 7

    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 2
    .line 3
    invoke-static {p5}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v6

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
    move-object v5, p6

    .line 13
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lz0/n;I)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method private static final SendSMSView$lambda$7$lambda$6()Lz0/t0;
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

.method private static final SendSMSView$lambda$8(Lz0/t0;)Ljava/lang/String;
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

.method private static final SendSMSView$lambda$9(Lz0/t0;Ljava/lang/String;)V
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

.method private static final SendSMSViewPreview(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, -0x737e4c4a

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
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$SendSMSViewKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$SendSMSViewKt;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$SendSMSViewKt;->getLambda$-506272398$AMSUIKit_release()Loi/p;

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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/n;

    .line 48
    .line 49
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/n;-><init>(I)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method private static final SendSMSViewPreview$lambda$15(ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSViewPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(Lgk/z;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView$lambda$1$lambda$0(Lgk/z;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$SendSMSView(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;ZLoi/a;Loi/l;Lz0/n;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;ZLoi/a;Loi/l;Lz0/n;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$SendSMSView$lambda$8(Lz0/t0;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView$lambda$8(Lz0/t0;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$SendSMSView$lambda$9(Lz0/t0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView$lambda$9(Lz0/t0;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Loi/l;Lz0/t0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView$lambda$13$lambda$12(Loi/l;Lz0/t0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView$lambda$11$lambda$10(Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d()Lz0/t0;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView$lambda$7$lambda$6()Lz0/t0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic e(Lgk/z;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView$lambda$4$lambda$3$lambda$2(Lgk/z;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView$lambda$4$lambda$3(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;Ljava/lang/String;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView$lambda$5(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Loi/l;Loi/a;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;ZLoi/a;Loi/l;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView$lambda$14(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;ZLoi/a;Loi/l;ILz0/n;I)Lkotlin/Unit;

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
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSViewPreview$lambda$15(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
