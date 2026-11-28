.class final Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->VerifyView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Loi/a;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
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
.field final synthetic $isContinueLoading:Z

.field final synthetic $isResendLoading:Z

.field final synthetic $onContinue:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $onRequestNewCode:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $verificationCode$delegate:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $verifySMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;ZZLoi/l;Lz0/t0;Loi/a;)V
    .locals 0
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
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$verifySMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$isContinueLoading:Z

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$isResendLoading:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$onContinue:Loi/l;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$verificationCode$delegate:Lz0/t0;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$onRequestNewCode:Loi/a;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic a(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->invoke$lambda$5$lambda$4(Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Loi/l;Lz0/t0;Lb0/R0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->invoke$lambda$1$lambda$0(Loi/l;Lz0/t0;Lb0/R0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lz0/t0;Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->invoke$lambda$3$lambda$2(Lz0/t0;Ljava/lang/String;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1$lambda$0(Loi/l;Lz0/t0;Lb0/R0;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$KeyboardActions"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->access$VerifyView$lambda$11(Lz0/t0;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method

.method private static final invoke$lambda$3$lambda$2(Lz0/t0;Ljava/lang/String;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->access$VerifyView$lambda$12(Lz0/t0;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final invoke$lambda$5$lambda$4(Loi/a;)Lkotlin/Unit;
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


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LS/A;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->invoke(LS/A;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LS/A;Lz0/n;I)V
    .locals 31

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v4, p2

    const-string v2, "$this$SMSScaffold"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v2, p3, 0x6

    const/4 v7, 0x2

    if-nez v2, :cond_1

    invoke-interface {v4, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    move v2, v7

    :goto_0
    or-int v2, p3, v2

    goto :goto_1

    :cond_1
    move/from16 v2, p3

    :goto_1
    and-int/lit8 v3, v2, 0x13

    const/16 v5, 0x12

    if-ne v3, v5, :cond_3

    invoke-interface {v4}, Lz0/n;->j()Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    .line 2
    :cond_2
    invoke-interface {v4}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_3
    :goto_2
    sget v3, Lcom/apple/applemediaservices/amsuikit/R$string;->enter_verification_code:I

    invoke-static {v4, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v3

    and-int/lit8 v5, v2, 0xe

    const/4 v6, 0x2

    move-object v2, v3

    const/4 v3, 0x0

    invoke-static/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/controls/UpsellInformationLockupKt;->UpsellInformationLockupTitle-8iNrtrE(LS/A;Ljava/lang/String;ILz0/n;II)V

    .line 4
    sget v1, Lcom/apple/applemediaservices/amsuikit/R$string;->verify_code_description:I

    iget-object v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$verifySMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getMsisdn()Ljava/lang/String;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1, v2, v4}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    move-result-object v1

    .line 5
    sget-object v2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v3, 0x6

    invoke-virtual {v2, v4, v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    move-result-object v5

    invoke-virtual {v5}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getBody()Lz1/X;

    move-result-object v21

    .line 6
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    const/high16 v6, 0x3f800000    # 1.0f

    .line 7
    invoke-static {v5, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v8

    .line 8
    invoke-virtual {v2, v4, v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v2

    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    move-result-object v2

    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getLabelPrimary-0d7_KjU()J

    move-result-wide v2

    .line 9
    new-instance v13, LK1/h;

    const/4 v9, 0x3

    invoke-direct {v13, v9}, LK1/h;-><init>(I)V

    const/16 v20, 0x0

    const/16 v23, 0x30

    move-object v9, v5

    move v10, v6

    const-wide/16 v5, 0x0

    move v11, v7

    const/4 v7, 0x0

    move-wide v3, v2

    move-object v2, v8

    const/4 v8, 0x0

    move-object v12, v9

    const/4 v9, 0x0

    move v15, v10

    move v14, v11

    const-wide/16 v10, 0x0

    move-object/from16 v16, v12

    const/4 v12, 0x0

    move/from16 v17, v14

    move/from16 v18, v15

    const-wide/16 v14, 0x0

    move-object/from16 v19, v16

    const/16 v16, 0x0

    move/from16 v22, v17

    const/16 v17, 0x0

    move/from16 v24, v18

    const/16 v18, 0x0

    move-object/from16 v25, v19

    const/16 v19, 0x0

    move/from16 v26, v24

    const/16 v24, 0x0

    move-object/from16 v27, v25

    const v25, 0x1fbf8

    move-object/from16 v22, p2

    move-object/from16 v28, v27

    .line 10
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v4, v22

    .line 11
    iget-object v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$verifySMS:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getError()Lz0/t0;

    move-result-object v1

    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 12
    iget-object v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$verificationCode$delegate:Lz0/t0;

    invoke-static {v2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->access$VerifyView$lambda$11(Lz0/t0;)Ljava/lang/String;

    move-result-object v2

    .line 13
    iget-boolean v3, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$isContinueLoading:Z

    const/4 v5, 0x0

    const/16 v20, 0x1

    if-nez v3, :cond_4

    iget-boolean v3, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$isResendLoading:Z

    if-nez v3, :cond_4

    move/from16 v3, v20

    goto :goto_3

    :cond_4
    move v3, v5

    .line 14
    :goto_3
    const-string v6, "code-input"

    move-object/from16 v7, v28

    invoke-static {v7, v6}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v6

    const/high16 v15, 0x3f800000    # 1.0f

    .line 15
    invoke-static {v6, v15}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v6

    .line 16
    invoke-static {v4, v5}, Lcom/apple/mediaservices/amsuikit/pageview/controls/AppleTextFieldColorsKt;->appleTextFieldColors(Lz0/n;I)Lw0/u5;

    move-result-object v15

    move-object v12, v7

    if-eqz v1, :cond_5

    move/from16 v7, v20

    goto :goto_4

    :cond_5
    move v7, v5

    :goto_4
    const v8, -0x615d173a

    .line 17
    invoke-interface {v4, v8}, Lz0/n;->P(I)V

    iget-object v8, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$onContinue:Loi/l;

    invoke-interface {v4, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v8

    iget-object v9, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$verificationCode$delegate:Lz0/t0;

    invoke-interface {v4, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v8, v9

    iget-object v9, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$onContinue:Loi/l;

    iget-object v10, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$verificationCode$delegate:Lz0/t0;

    .line 18
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v11

    .line 19
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    if-nez v8, :cond_6

    if-ne v11, v13, :cond_7

    .line 20
    :cond_6
    new-instance v11, Lcom/apple/mediaservices/amsuikit/pageview/sheets/M;

    invoke-direct {v11, v9, v10}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/M;-><init>(Loi/l;Lz0/t0;)V

    .line 21
    invoke-interface {v4, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 22
    :cond_7
    move-object/from16 v22, v11

    check-cast v22, Loi/l;

    invoke-interface {v4}, Lz0/n;->J()V

    new-instance v21, Lb0/S0;

    const/16 v26, 0x0

    const/16 v27, 0x3e

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    invoke-direct/range {v21 .. v27}, Lb0/S0;-><init>(Loi/l;Loi/l;Loi/l;Loi/l;Loi/l;I)V

    const v8, 0x4c5de2

    .line 23
    invoke-interface {v4, v8}, Lz0/n;->P(I)V

    iget-object v9, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$verificationCode$delegate:Lz0/t0;

    invoke-interface {v4, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v9

    .line 24
    iget-object v10, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$verificationCode$delegate:Lz0/t0;

    .line 25
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v11

    if-nez v9, :cond_8

    if-ne v11, v13, :cond_9

    .line 26
    :cond_8
    new-instance v11, Lcom/apple/mediaservices/amsuikit/pageview/sheets/N;

    invoke-direct {v11, v10}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/N;-><init>(Lz0/t0;)V

    .line 27
    invoke-interface {v4, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 28
    :cond_9
    check-cast v11, Loi/l;

    invoke-interface {v4}, Lz0/n;->J()V

    .line 29
    sget-object v9, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt;

    invoke-virtual {v9}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt;->getLambda$-1644746419$AMSUIKit_release()Loi/p;

    move-result-object v9

    const v17, 0xc00180

    const/high16 v18, 0xc00000

    move v10, v5

    const/4 v5, 0x0

    move v14, v8

    const/4 v8, 0x0

    move v4, v3

    move-object v3, v6

    move-object v6, v9

    const/4 v9, 0x0

    move-object/from16 v16, v1

    move-object v1, v2

    move-object v2, v11

    const/4 v11, 0x1

    move-object/from16 v28, v12

    const/4 v12, 0x0

    move-object/from16 v19, v13

    const/4 v13, 0x0

    move/from16 v22, v14

    const/4 v14, 0x0

    move-object/from16 v23, v19

    const v19, 0x3cdf70

    move-object/from16 v0, v16

    move-object/from16 v10, v21

    move-object/from16 v30, v23

    move-object/from16 v29, v28

    move-object/from16 v16, p2

    .line 30
    invoke-static/range {v1 .. v19}, Lw0/I5;->a(Ljava/lang/String;Loi/l;LO0/i;ZLz1/X;Loi/p;ZLA/c;Lb0/T0;Lb0/S0;ZIILV0/f0;Lw0/u5;Lz0/n;III)V

    move-object/from16 v4, v16

    const v1, -0x524ea994

    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    const/4 v1, 0x0

    if-nez v0, :cond_a

    move-object v0, v1

    const/4 v10, 0x0

    goto :goto_5

    :cond_a
    const/4 v10, 0x0

    .line 31
    invoke-virtual {v0, v4, v10}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;->getLocalizedErrorMessage(Lz0/n;I)Ljava/lang/String;

    move-result-object v0

    :goto_5
    invoke-interface {v4}, Lz0/n;->J()V

    .line 32
    const-string v2, "verify-sms-error-message"

    move-object/from16 v12, v29

    invoke-static {v12, v2}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v2

    const/16 v3, 0x30

    .line 33
    invoke-static {v0, v2, v4, v3}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSInputKt;->SMSInputError(Ljava/lang/String;LO0/i;Lz0/n;I)V

    .line 34
    sget v0, Lcom/apple/applemediaservices/amsuikit/R$string;->request_a_new_code:I

    invoke-static {v4, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v0

    .line 35
    sget-object v2, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$Plain;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$Plain;

    move-object/from16 v3, p0

    .line 36
    iget-boolean v5, v3, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$isContinueLoading:Z

    if-nez v5, :cond_b

    iget-boolean v5, v3, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$isResendLoading:Z

    if-nez v5, :cond_b

    move/from16 v5, v20

    goto :goto_6

    :cond_b
    move v5, v10

    .line 37
    :goto_6
    sget-object v6, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;->Companion:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;

    iget-boolean v7, v3, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$isResendLoading:Z

    const/4 v14, 0x2

    invoke-static {v6, v7, v1, v14, v1}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;->fromBool$default(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    move-result-object v1

    .line 38
    const-string v6, "request-new-code"

    invoke-static {v12, v6}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v6

    sget-object v7, LO0/c$a;->n:LO0/e$a;

    move-object/from16 v8, p1

    invoke-interface {v8, v6, v7}, LS/A;->b(LO0/i;LO0/e$a;)LO0/i;

    move-result-object v6

    const v14, 0x4c5de2

    .line 39
    invoke-interface {v4, v14}, Lz0/n;->P(I)V

    iget-object v7, v3, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$onRequestNewCode:Loi/a;

    invoke-interface {v4, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v7

    .line 40
    iget-object v3, v3, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt$VerifyView$7;->$onRequestNewCode:Loi/a;

    .line 41
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_c

    move-object/from16 v7, v30

    if-ne v8, v7, :cond_d

    .line 42
    :cond_c
    new-instance v8, Lcom/apple/mediaservices/amsuikit/pageview/sheets/O;

    invoke-direct {v8, v3}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/O;-><init>(Loi/a;)V

    .line 43
    invoke-interface {v4, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 44
    :cond_d
    check-cast v8, Loi/a;

    invoke-interface {v4}, Lz0/n;->J()V

    const/4 v9, 0x4

    move-object v4, v2

    const/4 v2, 0x0

    move v3, v5

    move-object v5, v1

    move-object v1, v6

    move-object v6, v8

    const/16 v8, 0x6000

    move-object/from16 v7, p2

    .line 45
    invoke-static/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V

    return-void
.end method
