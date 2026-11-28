.class final Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->SendSMSView(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;ZLoi/a;Loi/l;Lz0/n;I)V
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
.field final synthetic $carrierName:Ljava/lang/String;

.field final synthetic $error:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

.field final synthetic $isLoading:Z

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

.field final synthetic $phoneNumber$delegate:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;Loi/l;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$carrierName:Ljava/lang/String;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$isLoading:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$error:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$onContinue:Loi/l;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$phoneNumber$delegate:Lz0/t0;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic a(Lz0/t0;Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->invoke$lambda$3$lambda$2(Lz0/t0;Ljava/lang/String;)Lkotlin/Unit;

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
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->invoke$lambda$1$lambda$0(Loi/l;Lz0/t0;Lb0/R0;)Lkotlin/Unit;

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
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->access$SendSMSView$lambda$8(Lz0/t0;)Ljava/lang/String;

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
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->access$SendSMSView$lambda$9(Lz0/t0;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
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

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->invoke(LS/A;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LS/A;Lz0/n;I)V
    .locals 28

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v4, p2

    const-string v2, "$this$SMSScaffold"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v2, p3, 0x6

    if-nez v2, :cond_1

    invoke-interface {v4, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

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
    sget v3, Lcom/apple/applemediaservices/amsuikit/R$string;->verify_phone_number_title:I

    invoke-static {v4, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v3

    and-int/lit8 v5, v2, 0xe

    const/4 v6, 0x2

    move-object v2, v3

    const/4 v3, 0x0

    invoke-static/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/controls/UpsellInformationLockupKt;->UpsellInformationLockupTitle-8iNrtrE(LS/A;Ljava/lang/String;ILz0/n;II)V

    .line 4
    sget v1, Lcom/apple/applemediaservices/amsuikit/R$string;->verify_phone_number_description:I

    iget-object v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$carrierName:Ljava/lang/String;

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1, v2, v4}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    move-result-object v1

    .line 5
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    const/high16 v3, 0x3f800000    # 1.0f

    move-object v5, v2

    .line 6
    invoke-static {v5, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v2

    .line 7
    sget-object v6, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v7, 0x6

    invoke-virtual {v6, v4, v7}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v6

    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    move-result-object v6

    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getLabelPrimary-0d7_KjU()J

    move-result-wide v6

    .line 8
    new-instance v13, LK1/h;

    const/4 v8, 0x3

    invoke-direct {v13, v8}, LK1/h;-><init>(I)V

    const/16 v21, 0x0

    const/16 v23, 0x30

    move v8, v3

    move-wide v3, v6

    move-object v7, v5

    const-wide/16 v5, 0x0

    move-object v9, v7

    const/4 v7, 0x0

    move v10, v8

    const/4 v8, 0x0

    move-object v11, v9

    const/4 v9, 0x0

    move v14, v10

    move-object v12, v11

    const-wide/16 v10, 0x0

    move-object v15, v12

    const/4 v12, 0x0

    move/from16 v17, v14

    move-object/from16 v16, v15

    const-wide/16 v14, 0x0

    move-object/from16 v18, v16

    const/16 v16, 0x0

    move/from16 v19, v17

    const/16 v17, 0x0

    move-object/from16 v20, v18

    const/16 v18, 0x0

    move/from16 v22, v19

    const/16 v19, 0x0

    move-object/from16 v24, v20

    const/16 v20, 0x0

    move-object/from16 v25, v24

    const/16 v24, 0x0

    move-object/from16 v26, v25

    const v25, 0x3fbf8

    move-object/from16 v22, p2

    move-object/from16 v27, v26

    .line 9
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v4, v22

    .line 10
    iget-object v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$phoneNumber$delegate:Lz0/t0;

    invoke-static {v1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->access$SendSMSView$lambda$8(Lz0/t0;)Ljava/lang/String;

    move-result-object v1

    .line 11
    iget-boolean v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$isLoading:Z

    const/4 v3, 0x1

    xor-int/2addr v2, v3

    .line 12
    const-string v5, "phone-number-input"

    move-object/from16 v11, v27

    invoke-static {v11, v5}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v5

    const/high16 v14, 0x3f800000    # 1.0f

    .line 13
    invoke-static {v5, v14}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v5

    .line 14
    iget-object v6, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$error:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    const/4 v12, 0x0

    if-eqz v6, :cond_4

    goto :goto_3

    :cond_4
    move v3, v12

    .line 15
    :goto_3
    sget v6, Lcom/apple/applemediaservices/amsuikit/R$string;->phone_number_input_placeholder:I

    invoke-static {v4, v6}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v6

    const v7, -0x615d173a

    .line 16
    invoke-interface {v4, v7}, Lz0/n;->P(I)V

    iget-object v7, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$onContinue:Loi/l;

    invoke-interface {v4, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v7

    iget-object v8, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$phoneNumber$delegate:Lz0/t0;

    invoke-interface {v4, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v7, v8

    iget-object v8, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$onContinue:Loi/l;

    iget-object v9, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$phoneNumber$delegate:Lz0/t0;

    .line 17
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v10

    .line 18
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    if-nez v7, :cond_5

    if-ne v10, v13, :cond_6

    .line 19
    :cond_5
    new-instance v10, Lcom/apple/mediaservices/amsuikit/pageview/sheets/p;

    invoke-direct {v10, v8, v9}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/p;-><init>(Loi/l;Lz0/t0;)V

    .line 20
    invoke-interface {v4, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 21
    :cond_6
    move-object v15, v10

    check-cast v15, Loi/l;

    invoke-interface {v4}, Lz0/n;->J()V

    new-instance v14, Lb0/S0;

    const/16 v19, 0x0

    const/16 v20, 0x3e

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-direct/range {v14 .. v20}, Lb0/S0;-><init>(Loi/l;Loi/l;Loi/l;Loi/l;Loi/l;I)V

    const v7, 0x4c5de2

    invoke-interface {v4, v7}, Lz0/n;->P(I)V

    iget-object v7, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$phoneNumber$delegate:Lz0/t0;

    invoke-interface {v4, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v7

    .line 22
    iget-object v8, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$phoneNumber$delegate:Lz0/t0;

    .line 23
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v9

    if-nez v7, :cond_7

    if-ne v9, v13, :cond_8

    .line 24
    :cond_7
    new-instance v9, Lcom/apple/mediaservices/amsuikit/pageview/sheets/q;

    invoke-direct {v9, v8}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/q;-><init>(Lz0/t0;)V

    .line 25
    invoke-interface {v4, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 26
    :cond_8
    move-object v7, v9

    check-cast v7, Loi/l;

    invoke-interface {v4}, Lz0/n;->J()V

    const/16 v9, 0x30

    const/4 v10, 0x0

    move v8, v3

    move v3, v2

    move-object v2, v5

    move v5, v8

    move-object v8, v4

    move-object v4, v6

    move-object v6, v14

    .line 27
    invoke-static/range {v1 .. v10}, Lcom/apple/mediaservices/amsuikit/pageview/controls/PhoneNumberFieldKt;->PhoneNumberField(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;Lz0/n;II)V

    move-object v4, v8

    .line 28
    iget-object v0, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt$SendSMSView$6;->$error:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    const v1, -0x7cf786cf

    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    if-nez v0, :cond_9

    const/4 v0, 0x0

    goto :goto_4

    :cond_9
    invoke-virtual {v0, v4, v12}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;->getLocalizedErrorMessage(Lz0/n;I)Ljava/lang/String;

    move-result-object v0

    :goto_4
    invoke-interface {v4}, Lz0/n;->J()V

    const-string v1, "send-sms-error-message"

    invoke-static {v11, v1}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v1

    const/16 v2, 0x30

    invoke-static {v0, v1, v4, v2}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSInputKt;->SMSInputError(Ljava/lang/String;LO0/i;Lz0/n;I)V

    return-void
.end method
