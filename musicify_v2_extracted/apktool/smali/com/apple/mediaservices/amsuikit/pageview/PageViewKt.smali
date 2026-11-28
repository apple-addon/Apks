.class public final Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a{\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022$\u0010\u000e\u001a \u0008\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\t2$\u0010\u0010\u001a \u0008\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\t2\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0011\u001a%\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0003\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0018\u00b2\u0006\u000e\u0010\u0017\u001a\u0004\u0018\u00010\u00008\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "state",
        "Lkotlin/Function0;",
        "",
        "onClose",
        "LO0/i;",
        "modifier",
        "PageView",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;LO0/i;Lz0/n;II)V",
        "Lkotlin/Function2;",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;",
        "Lkotlin/coroutines/Continuation;",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;",
        "",
        "onAuthenticate",
        "Ljava/net/URL;",
        "onLegacyWebView",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/p;Loi/p;LO0/i;Lz0/n;II)V",
        "PageViewDialog",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Lz0/n;I)V",
        "",
        "TAG",
        "Ljava/lang/String;",
        "nestedAuthPageViewState",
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
.field private static final TAG:Ljava/lang/String; = "PageView"


# direct methods
.method public static final PageView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;LO0/i;Lz0/n;II)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LO0/i;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    const-string v2, "state"

    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onClose"

    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v2, 0x725acbca

    .line 1
    invoke-interface {p3, v2}, Lz0/n;->i(I)Lz0/q;

    move-result-object v5

    and-int/lit8 v2, p5, 0x1

    if-eqz v2, :cond_0

    or-int/lit8 v2, p4, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v2, p4, 0x6

    if-nez v2, :cond_2

    invoke-virtual {v5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x4

    goto :goto_0

    :cond_1
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, p4

    goto :goto_1

    :cond_2
    move v2, p4

    :goto_1
    and-int/lit8 v3, p5, 0x2

    if-eqz v3, :cond_3

    or-int/lit8 v2, v2, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v3, p4, 0x30

    if-nez v3, :cond_5

    invoke-virtual {v5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x20

    goto :goto_2

    :cond_4
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_5
    :goto_3
    and-int/lit8 v3, p5, 0x4

    if-eqz v3, :cond_6

    or-int/lit16 v2, v2, 0x180

    goto :goto_5

    :cond_6
    and-int/lit16 v4, p4, 0x180

    if-nez v4, :cond_8

    invoke-virtual {v5, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    const/16 v6, 0x100

    goto :goto_4

    :cond_7
    const/16 v6, 0x80

    :goto_4
    or-int/2addr v2, v6

    :cond_8
    :goto_5
    and-int/lit16 v6, v2, 0x93

    const/16 v7, 0x92

    if-ne v6, v7, :cond_a

    invoke-virtual {v5}, Lz0/q;->j()Z

    move-result v6

    if-nez v6, :cond_9

    goto :goto_6

    .line 2
    :cond_9
    invoke-virtual {v5}, Lz0/q;->I()V

    move-object v3, p2

    goto :goto_8

    :cond_a
    :goto_6
    if-eqz v3, :cond_b

    .line 3
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    move-object v4, v3

    goto :goto_7

    :cond_b
    move-object v4, p2

    :goto_7
    and-int/lit8 v3, v2, 0xe

    or-int/lit16 v3, v3, 0xd80

    and-int/lit8 v6, v2, 0x70

    or-int/2addr v3, v6

    const v6, 0xe000

    shl-int/lit8 v2, v2, 0x6

    and-int/2addr v2, v6

    or-int v6, v3, v2

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    .line 4
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/p;Loi/p;LO0/i;Lz0/n;II)V

    move-object v3, v4

    :goto_8
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    move-result-object v7

    if-eqz v7, :cond_c

    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/a;

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, p1

    move v4, p4

    move v5, p5

    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/a;-><init>(Ljava/lang/Object;Loi/a;LO0/i;III)V

    .line 5
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    :cond_c
    return-void
.end method

.method public static final PageView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/p;Loi/p;LO0/i;Lz0/n;II)V
    .locals 17
    .annotation runtime Lai/d;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Loi/p<",
            "-",
            "Ljava/net/URL;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "LO0/i;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p3

    move/from16 v10, p6

    const-string v3, "state"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onClose"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v3, -0x320b3a96

    move-object/from16 v4, p5

    .line 6
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    move-result-object v7

    and-int/lit8 v3, p7, 0x1

    if-eqz v3, :cond_0

    or-int/lit8 v3, v10, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v3, v10, 0x6

    if-nez v3, :cond_2

    invoke-virtual {v7, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v3, 0x4

    goto :goto_0

    :cond_1
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v10

    goto :goto_1

    :cond_2
    move v3, v10

    :goto_1
    and-int/lit8 v4, p7, 0x2

    if-eqz v4, :cond_3

    or-int/lit8 v3, v3, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v4, v10, 0x30

    if-nez v4, :cond_5

    invoke-virtual {v7, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x20

    goto :goto_2

    :cond_4
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v3, v4

    :cond_5
    :goto_3
    and-int/lit8 v4, p7, 0x8

    if-eqz v4, :cond_6

    or-int/lit16 v3, v3, 0xc00

    goto :goto_5

    :cond_6
    and-int/lit16 v4, v10, 0xc00

    if-nez v4, :cond_8

    invoke-virtual {v7, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_7

    const/16 v4, 0x800

    goto :goto_4

    :cond_7
    const/16 v4, 0x400

    :goto_4
    or-int/2addr v3, v4

    :cond_8
    :goto_5
    and-int/lit8 v4, p7, 0x10

    if-eqz v4, :cond_a

    or-int/lit16 v3, v3, 0x6000

    :cond_9
    move-object/from16 v5, p4

    :goto_6
    move v11, v3

    goto :goto_8

    :cond_a
    and-int/lit16 v5, v10, 0x6000

    if-nez v5, :cond_9

    move-object/from16 v5, p4

    invoke-virtual {v7, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_b

    const/16 v6, 0x4000

    goto :goto_7

    :cond_b
    const/16 v6, 0x2000

    :goto_7
    or-int/2addr v3, v6

    goto :goto_6

    :goto_8
    and-int/lit16 v3, v11, 0x2413

    const/16 v6, 0x2412

    if-ne v3, v6, :cond_d

    invoke-virtual {v7}, Lz0/q;->j()Z

    move-result v3

    if-nez v3, :cond_c

    goto :goto_9

    .line 7
    :cond_c
    invoke-virtual {v7}, Lz0/q;->I()V

    goto/16 :goto_b

    :cond_d
    :goto_9
    if-eqz v4, :cond_e

    .line 8
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    move-object v5, v3

    .line 9
    :cond_e
    sget-object v3, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v4, 0x6

    invoke-virtual {v3, v7, v4}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v3

    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getTintColor-0d7_KjU()J

    move-result-wide v3

    .line 10
    sget-object v6, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 11
    invoke-virtual {v7, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v6

    .line 12
    move-object v12, v6

    check-cast v12, Landroid/content/Context;

    .line 13
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    const v13, -0x615d173a

    invoke-virtual {v7, v13}, Lz0/q;->P(I)V

    invoke-virtual {v7, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v8

    invoke-virtual {v7, v3, v4}, Lz0/q;->f(J)Z

    move-result v9

    or-int/2addr v8, v9

    .line 14
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v9

    .line 15
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    if-nez v8, :cond_f

    if-ne v9, v14, :cond_10

    .line 16
    :cond_f
    new-instance v9, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$2$1;

    const/4 v8, 0x0

    invoke-direct {v9, v1, v3, v4, v8}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$2$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;JLkotlin/coroutines/Continuation;)V

    .line 17
    invoke-virtual {v7, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 18
    :cond_10
    check-cast v9, Loi/p;

    const/4 v15, 0x0

    .line 19
    invoke-virtual {v7, v15}, Lz0/q;->Y(Z)V

    .line 20
    invoke-static {v6, v9, v7}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 21
    invoke-virtual {v7, v13}, Lz0/q;->P(I)V

    invoke-virtual {v7, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v7, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    .line 22
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_11

    if-ne v4, v14, :cond_12

    .line 23
    :cond_11
    new-instance v4, Lcom/apple/mediaservices/amsuikit/pageview/b;

    const/4 v3, 0x0

    invoke-direct {v4, v1, v3, v12}, Lcom/apple/mediaservices/amsuikit/pageview/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 24
    invoke-virtual {v7, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 25
    :cond_12
    check-cast v4, Loi/l;

    .line 26
    invoke-virtual {v7, v15}, Lz0/q;->Y(Z)V

    .line 27
    invoke-static {v1, v12, v4, v7}, Lz0/V;->a(Ljava/lang/Object;Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 28
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    move-result-object v3

    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getModalState()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    move-result-object v3

    const v4, 0x6e3c21fe

    invoke-virtual {v7, v4}, Lz0/q;->P(I)V

    .line 29
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v14, :cond_13

    .line 30
    new-instance v4, LRb/m;

    const/4 v6, 0x2

    invoke-direct {v4, v6}, LRb/m;-><init>(I)V

    .line 31
    invoke-virtual {v7, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 32
    :cond_13
    check-cast v4, Loi/a;

    .line 33
    invoke-virtual {v7, v15}, Lz0/q;->Y(Z)V

    .line 34
    new-instance v6, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5;

    invoke-direct {v6, v1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/p;)V

    const v8, 0x1c39cc0c

    const/4 v9, 0x1

    invoke-static {v8, v9, v6, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v6

    shl-int/lit8 v8, v11, 0x3

    and-int/lit16 v8, v8, 0x380

    or-int/lit16 v8, v8, 0x6030

    shr-int/lit8 v9, v11, 0x3

    and-int/lit16 v9, v9, 0x1c00

    or-int/2addr v8, v9

    const/4 v9, 0x0

    move-object/from16 v16, v4

    move-object v4, v2

    move-object v2, v3

    move-object/from16 v3, v16

    .line 35
    invoke-static/range {v2 .. v9}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->NavigableModalBottomSheet(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;Lz0/n;II)V

    move-object v2, v4

    move-object v3, v5

    and-int/lit8 v4, v11, 0x7e

    .line 36
    invoke-static {v1, v2, v7, v4}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageViewDialog(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Lz0/n;I)V

    .line 37
    invoke-virtual {v7, v13}, Lz0/q;->P(I)V

    invoke-virtual {v7, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v7, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v4, v5

    .line 38
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_14

    if-ne v5, v14, :cond_15

    .line 39
    :cond_14
    new-instance v5, Lcom/apple/android/music/settings2/fragment/z;

    const/4 v4, 0x1

    invoke-direct {v5, v1, v4, v12}, Lcom/apple/android/music/settings2/fragment/z;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 40
    invoke-virtual {v7, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 41
    :cond_15
    check-cast v5, Loi/l;

    .line 42
    invoke-virtual {v7, v15}, Lz0/q;->Y(Z)V

    .line 43
    invoke-static {v1, v5, v7}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 44
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    move-result-object v4

    invoke-virtual {v4}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getNestedAuthPageViewState$AMSUIKit_release()LQj/j0;

    move-result-object v4

    invoke-static {v4, v7}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    move-result-object v4

    .line 45
    invoke-static {v4}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageView$lambda$10(Lz0/D1;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    move-result-object v4

    if-nez v4, :cond_16

    goto :goto_a

    :cond_16
    const v5, 0x4c5de2

    .line 46
    invoke-virtual {v7, v5}, Lz0/q;->P(I)V

    invoke-virtual {v7, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    .line 47
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_17

    if-ne v6, v14, :cond_18

    .line 48
    :cond_17
    new-instance v6, LF5/j;

    const/4 v5, 0x7

    invoke-direct {v6, v1, v5}, LF5/j;-><init>(Ljava/lang/Object;I)V

    .line 49
    invoke-virtual {v7, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 50
    :cond_18
    move-object v5, v6

    check-cast v5, Loi/a;

    .line 51
    invoke-virtual {v7, v15}, Lz0/q;->Y(Z)V

    const/4 v9, 0x4

    const/4 v6, 0x0

    const/4 v8, 0x0

    .line 52
    invoke-static/range {v4 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;LO0/i;Lz0/n;II)V

    :goto_a
    move-object v5, v3

    .line 53
    :goto_b
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    move-result-object v8

    if-eqz v8, :cond_19

    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/c;

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v7, p7

    move v6, v10

    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/c;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/p;Loi/p;LO0/i;II)V

    .line 54
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    :cond_19
    return-void
.end method

.method private static final PageView$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;LO0/i;IILz0/n;I)Lkotlin/Unit;
    .locals 6

    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    invoke-static {p3}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;LO0/i;Lz0/n;II)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method private static final PageView$lambda$10(Lz0/D1;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/D1<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            ">;)",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final PageView$lambda$13$lambda$12$lambda$11(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getNestedAuthPageViewState$AMSUIKit_release()LQj/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method

.method private static final PageView$lambda$14(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/p;Loi/p;LO0/i;IILz0/n;I)Lkotlin/Unit;
    .locals 8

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
    move v7, p6

    .line 13
    move-object v5, p7

    .line 14
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/p;Loi/p;LO0/i;Lz0/n;II)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method private static final PageView$lambda$4$lambda$3(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Landroid/content/Context;Lz0/S;)Lz0/Q;
    .locals 1

    .line 1
    const-string v0, "$this$DisposableEffect"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getActivityContextHint()LQj/j0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    new-instance p2, Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p0, p2}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    new-instance p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$lambda$4$lambda$3$$inlined$onDispose$1;

    .line 23
    .line 24
    invoke-direct {p2, p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$lambda$4$lambda$3$$inlined$onDispose$1;-><init>(LQj/j0;Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    return-object p2
.end method

.method private static final PageView$lambda$6$lambda$5()Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UserCancelled;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final PageView$lambda$9$lambda$8(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Landroid/content/Context;Lz0/S;)Lz0/Q;
    .locals 1

    .line 1
    const-string v0, "$this$DisposableEffect"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->onPresented()V

    .line 11
    .line 12
    .line 13
    new-instance p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$lambda$9$lambda$8$$inlined$onDispose$1;

    .line 14
    .line 15
    invoke-direct {p2, p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$lambda$9$lambda$8$$inlined$onDispose$1;-><init>(Landroid/content/Context;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)V

    .line 16
    .line 17
    .line 18
    return-object p2
.end method

.method private static final PageViewDialog(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Lz0/n;I)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x690f48f5

    .line 3
    .line 4
    .line 5
    invoke-interface {p2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    and-int/lit8 p2, p3, 0x6

    .line 10
    .line 11
    const/4 v1, 0x4

    .line 12
    if-nez p2, :cond_1

    .line 13
    .line 14
    invoke-virtual {v6, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    move p2, v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p2, 0x2

    .line 23
    :goto_0
    or-int/2addr p2, p3

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move p2, p3

    .line 26
    :goto_1
    and-int/lit8 v2, p3, 0x30

    .line 27
    .line 28
    const/16 v9, 0x20

    .line 29
    .line 30
    if-nez v2, :cond_3

    .line 31
    .line 32
    invoke-virtual {v6, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    move v2, v9

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    const/16 v2, 0x10

    .line 41
    .line 42
    :goto_2
    or-int/2addr p2, v2

    .line 43
    :cond_3
    and-int/lit8 v2, p2, 0x13

    .line 44
    .line 45
    const/16 v3, 0x12

    .line 46
    .line 47
    if-ne v2, v3, :cond_5

    .line 48
    .line 49
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_4

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_4
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_7

    .line 60
    .line 61
    :cond_5
    :goto_3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getDialog$AMSUIKit_release()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-static {v2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    check-cast v2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    .line 74
    .line 75
    const v3, 0x6260f7a4

    .line 76
    .line 77
    .line 78
    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    .line 79
    .line 80
    .line 81
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 82
    .line 83
    const/4 v11, 0x1

    .line 84
    if-nez v2, :cond_6

    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_6
    const v3, 0x620261ad

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;->getDialogRequest()Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-virtual {v6, v3, v4}, Lz0/q;->F(ILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    move-object v3, v2

    .line 98
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;->getDialogRequest()Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    const v4, -0x615d173a

    .line 103
    .line 104
    .line 105
    invoke-virtual {v6, v4}, Lz0/q;->P(I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v6, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    invoke-virtual {v6, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    or-int/2addr v4, v5

    .line 117
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    if-nez v4, :cond_7

    .line 122
    .line 123
    if-ne v5, v10, :cond_8

    .line 124
    .line 125
    :cond_7
    new-instance v5, Lcom/apple/mediaservices/amsuikit/pageview/d;

    .line 126
    .line 127
    invoke-direct {v5, p0, v0, v3}, Lcom/apple/mediaservices/amsuikit/pageview/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v6, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_8
    check-cast v5, Loi/l;

    .line 134
    .line 135
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 136
    .line 137
    .line 138
    new-instance v4, LS1/H;

    .line 139
    .line 140
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;->getEnableBackButton()Z

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    if-eqz v7, :cond_9

    .line 145
    .line 146
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;->getAllowDismiss()Z

    .line 147
    .line 148
    .line 149
    move-result v7

    .line 150
    if-eqz v7, :cond_9

    .line 151
    .line 152
    move v7, v11

    .line 153
    goto :goto_4

    .line 154
    :cond_9
    move v7, v0

    .line 155
    :goto_4
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;->getAllowDismiss()Z

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    invoke-direct {v4, v1, v7, v3}, LS1/H;-><init>(IZZ)V

    .line 160
    .line 161
    .line 162
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 163
    .line 164
    const-string v3, "dialog"

    .line 165
    .line 166
    invoke-static {v1, v3}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    const/16 v7, 0xc00

    .line 171
    .line 172
    const/4 v8, 0x0

    .line 173
    move-object v3, v5

    .line 174
    move-object v5, v1

    .line 175
    invoke-static/range {v2 .. v8}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LS1/H;LO0/i;Lz0/n;II)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 179
    .line 180
    .line 181
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 182
    .line 183
    :goto_5
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->isMainDialogComplete$AMSUIKit_release()Z

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    if-eqz v1, :cond_d

    .line 191
    .line 192
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 193
    .line 194
    const v2, 0x4c5de2

    .line 195
    .line 196
    .line 197
    invoke-virtual {v6, v2}, Lz0/q;->P(I)V

    .line 198
    .line 199
    .line 200
    and-int/lit8 p2, p2, 0x70

    .line 201
    .line 202
    if-ne p2, v9, :cond_a

    .line 203
    .line 204
    goto :goto_6

    .line 205
    :cond_a
    move v11, v0

    .line 206
    :goto_6
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    if-nez v11, :cond_b

    .line 211
    .line 212
    if-ne p2, v10, :cond_c

    .line 213
    .line 214
    :cond_b
    new-instance p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageViewDialog$2$1;

    .line 215
    .line 216
    const/4 v2, 0x0

    .line 217
    invoke-direct {p2, p1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageViewDialog$2$1;-><init>(Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v6, p2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    :cond_c
    check-cast p2, Loi/p;

    .line 224
    .line 225
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 226
    .line 227
    .line 228
    invoke-static {v1, p2, v6}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 229
    .line 230
    .line 231
    :cond_d
    :goto_7
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 232
    .line 233
    .line 234
    move-result-object p2

    .line 235
    if-eqz p2, :cond_e

    .line 236
    .line 237
    new-instance v0, LW/I;

    .line 238
    .line 239
    invoke-direct {v0, p0, p1, p3}, LW/I;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;I)V

    .line 240
    .line 241
    .line 242
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 243
    .line 244
    :cond_e
    return-void
.end method

.method private static final PageViewDialog$lambda$17$lambda$16$lambda$15(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->completeDialog(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;Lcom/apple/mediaservices/amskit/bindings/Expected;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method

.method private static final PageViewDialog$lambda$19(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p3, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageViewDialog(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Landroid/content/Context;Lz0/S;)Lz0/Q;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageView$lambda$9$lambda$8(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Landroid/content/Context;Lz0/S;)Lz0/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Landroid/content/Context;Lz0/S;)Lz0/Q;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageView$lambda$4$lambda$3(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Landroid/content/Context;Lz0/S;)Lz0/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageView$lambda$13$lambda$12$lambda$11(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageViewDialog$lambda$19(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageViewDialog$lambda$17$lambda$16$lambda$15(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/p;Loi/p;LO0/i;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageView$lambda$14(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/p;Loi/p;LO0/i;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g()Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageView$lambda$6$lambda$5()Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic h(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;LO0/i;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageView$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;LO0/i;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
