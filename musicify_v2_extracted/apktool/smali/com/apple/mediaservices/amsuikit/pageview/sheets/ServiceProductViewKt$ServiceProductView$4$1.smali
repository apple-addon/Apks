.class final Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4;->invoke(LS/v;Lz0/n;I)V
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
.field final synthetic $background:J

.field final synthetic $onAction:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $serviceProduct:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;


# direct methods
.method public constructor <init>(JLcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$1;->$background:J

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$1;->$serviceProduct:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$1;->$onAction:Loi/l;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$1;->invoke$lambda$5$lambda$4$lambda$3$lambda$2(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$1;->invoke$lambda$5$lambda$1$lambda$0(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$5$lambda$1$lambda$0(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;->getAction()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;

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

.method private static final invoke$lambda$5$lambda$4$lambda$3$lambda$2(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 35

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    const/4 v1, 0x3

    and-int/lit8 v2, p2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    invoke-interface {v7}, Lz0/n;->j()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v7}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    sget-object v2, LO0/c$a;->n:LO0/e$a;

    .line 4
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    const/high16 v5, 0x3f800000    # 1.0f

    .line 5
    invoke-static {v4, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v6

    .line 6
    iget-wide v8, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$1;->$background:J

    const v10, 0x3f666666    # 0.9f

    invoke-static {v8, v9, v10}, LV0/y;->b(JF)J

    move-result-wide v8

    .line 7
    sget-object v10, LV0/a0;->a:LV0/a0$a;

    invoke-static {v6, v8, v9, v10}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    move-result-object v6

    const/16 v8, 0x2c

    int-to-float v8, v8

    const/16 v9, 0x8

    int-to-float v9, v9

    const/16 v10, 0x19

    int-to-float v10, v10

    .line 8
    invoke-static {v6, v8, v9, v8, v10}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    move-result-object v6

    .line 9
    iget-object v8, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$1;->$serviceProduct:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;

    iget-object v0, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$1;->$onAction:Loi/l;

    .line 10
    sget-object v10, LS/e;->c:LS/e$l;

    const/16 v11, 0x30

    .line 11
    invoke-static {v10, v2, v7, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v2

    .line 12
    invoke-interface {v7}, Lz0/n;->m()J

    move-result-wide v10

    .line 13
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v10

    .line 14
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    move-result-object v11

    .line 15
    invoke-static {v6, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v6

    .line 16
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 18
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    move-result-object v13

    const/4 v14, 0x0

    if-eqz v13, :cond_f

    .line 19
    invoke-interface {v7}, Lz0/n;->G()V

    .line 20
    invoke-interface {v7}, Lz0/n;->g()Z

    move-result v13

    if-eqz v13, :cond_2

    .line 21
    invoke-interface {v7, v12}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 22
    :cond_2
    invoke-interface {v7}, Lz0/n;->r()V

    .line 23
    :goto_1
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 24
    invoke-static {v2, v12, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 25
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 26
    invoke-static {v11, v2, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 27
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 28
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 29
    invoke-static {v7, v2, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 30
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 31
    invoke-static {v7, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 32
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 33
    invoke-static {v6, v2, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object v2, v0

    .line 34
    invoke-virtual {v8}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;->getDisclaimer()Ljava/lang/String;

    move-result-object v0

    const v6, 0x13ff5c81

    invoke-interface {v7, v6}, Lz0/n;->P(I)V

    if-eqz v0, :cond_3

    .line 35
    sget-object v6, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v10, 0x6

    invoke-virtual {v6, v7, v10}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    move-result-object v11

    invoke-virtual {v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getCaption1()Lz1/X;

    move-result-object v20

    .line 36
    const-string v11, "disclaimer"

    invoke-static {v4, v11}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v21

    const/16 v11, 0x12

    int-to-float v11, v11

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v22, 0x0

    const/16 v26, 0x7

    move/from16 v25, v11

    invoke-static/range {v21 .. v26}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v11

    .line 37
    invoke-virtual {v6, v7, v10}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v6

    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    move-result-object v6

    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getLabelSecondary-0d7_KjU()J

    move-result-wide v12

    move-object v10, v2

    move v6, v3

    move-wide v2, v12

    .line 38
    new-instance v12, LK1/h;

    invoke-direct {v12, v1}, LK1/h;-><init>(I)V

    const/16 v19, 0x0

    const/16 v22, 0x30

    move-object v1, v4

    move v13, v5

    const-wide/16 v4, 0x0

    move v15, v6

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v16, v8

    const/4 v8, 0x0

    move/from16 v17, v9

    move-object/from16 v18, v10

    const-wide/16 v9, 0x0

    move-object/from16 v21, v1

    move-object v1, v11

    const/4 v11, 0x0

    move/from16 v23, v13

    move-object/from16 v24, v14

    const-wide/16 v13, 0x0

    move/from16 v25, v15

    const/4 v15, 0x0

    move-object/from16 v26, v16

    const/16 v16, 0x0

    move/from16 v27, v17

    const/16 v17, 0x0

    move-object/from16 v28, v18

    const/16 v18, 0x0

    move/from16 v29, v23

    const/16 v23, 0x0

    move-object/from16 v30, v24

    const v24, 0x1fbf8

    move-object/from16 v31, v21

    move/from16 v32, v27

    move-object/from16 v33, v28

    move-object/from16 v21, p1

    .line 39
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v7, v21

    goto :goto_2

    :cond_3
    move-object/from16 v33, v2

    move-object/from16 v31, v4

    move-object/from16 v26, v8

    move/from16 v32, v9

    :goto_2
    invoke-interface {v7}, Lz0/n;->J()V

    .line 40
    invoke-virtual/range {v26 .. v26}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;->getLoadingAction()Lz0/t0;

    move-result-object v0

    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v10, v0

    check-cast v10, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;

    .line 41
    invoke-virtual/range {v26 .. v26}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;->getAction()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;

    move-result-object v0

    invoke-interface {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;->getLabel()Ljava/lang/String;

    move-result-object v0

    .line 42
    const-string v1, "action-button"

    move-object/from16 v11, v31

    invoke-static {v11, v1}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v1

    const/high16 v13, 0x3f800000    # 1.0f

    .line 43
    invoke-static {v1, v13}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v1

    if-eqz v10, :cond_5

    .line 44
    invoke-virtual/range {v26 .. v26}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;->getAction()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;

    move-result-object v2

    if-ne v10, v2, :cond_4

    goto :goto_3

    :cond_4
    const/4 v3, 0x0

    goto :goto_4

    :cond_5
    :goto_3
    const/4 v3, 0x1

    .line 45
    :goto_4
    sget-object v15, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;->Companion:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;

    invoke-virtual/range {v26 .. v26}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;->getAction()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;

    move-result-object v2

    if-ne v10, v2, :cond_6

    const/4 v5, 0x1

    :goto_5
    const/4 v2, 0x2

    const/4 v4, 0x0

    goto :goto_6

    :cond_6
    const/4 v5, 0x0

    goto :goto_5

    :goto_6
    invoke-static {v15, v5, v4, v2, v4}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;->fromBool$default(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    move-result-object v5

    const v6, -0x615d173a

    invoke-interface {v7, v6}, Lz0/n;->P(I)V

    move-object/from16 v8, v33

    invoke-interface {v7, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v9

    move-object/from16 v12, v26

    invoke-interface {v7, v12}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v16

    or-int v9, v9, v16

    .line 46
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    .line 47
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    if-nez v9, :cond_7

    if-ne v2, v14, :cond_8

    .line 48
    :cond_7
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/sheets/G;

    invoke-direct {v2, v8, v12}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/G;-><init>(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;)V

    .line 49
    invoke-interface {v7, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 50
    :cond_8
    check-cast v2, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    move v9, v6

    move-object v6, v2

    const/4 v2, 0x0

    move-object/from16 v30, v4

    const/4 v4, 0x0

    move-object/from16 v18, v8

    const/16 v8, 0x30

    move/from16 v16, v9

    const/16 v9, 0x14

    move-object/from16 v34, v18

    .line 51
    invoke-static/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V

    .line 52
    invoke-virtual {v12}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;->getSecondaryAction()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;

    move-result-object v0

    const v1, 0x13ffe69c

    invoke-interface {v7, v1}, Lz0/n;->P(I)V

    if-nez v0, :cond_9

    goto :goto_b

    :cond_9
    move/from16 v1, v32

    .line 53
    invoke-static {v11, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v1

    invoke-static {v1, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 54
    invoke-interface {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;->getLabel()Ljava/lang/String;

    move-result-object v1

    .line 55
    const-string v2, "secondary-action-button"

    invoke-static {v11, v2}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v2

    .line 56
    invoke-static {v2, v13}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v2

    .line 57
    sget-object v4, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$Plain;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$Plain;

    if-eqz v10, :cond_b

    if-ne v10, v0, :cond_a

    goto :goto_7

    :cond_a
    const/4 v3, 0x0

    goto :goto_8

    :cond_b
    :goto_7
    const/4 v3, 0x1

    :goto_8
    if-ne v10, v0, :cond_c

    const/4 v12, 0x1

    :goto_9
    const/4 v5, 0x0

    const/4 v6, 0x2

    goto :goto_a

    :cond_c
    const/4 v12, 0x0

    goto :goto_9

    .line 58
    :goto_a
    invoke-static {v15, v12, v5, v6, v5}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;->fromBool$default(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    move-result-object v5

    const v9, -0x615d173a

    invoke-interface {v7, v9}, Lz0/n;->P(I)V

    move-object/from16 v8, v34

    invoke-interface {v7, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v6

    invoke-interface {v7, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v6, v9

    .line 59
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v9

    if-nez v6, :cond_d

    if-ne v9, v14, :cond_e

    .line 60
    :cond_d
    new-instance v9, Lcom/apple/mediaservices/amsuikit/pageview/sheets/H;

    invoke-direct {v9, v8, v0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/H;-><init>(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;)V

    .line 61
    invoke-interface {v7, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 62
    :cond_e
    move-object v6, v9

    check-cast v6, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    const/4 v9, 0x4

    move-object v0, v1

    move-object v1, v2

    const/4 v2, 0x0

    const/16 v8, 0x6030

    .line 63
    invoke-static/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V

    .line 64
    :goto_b
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 65
    invoke-interface/range {p1 .. p1}, Lz0/n;->u()V

    return-void

    :cond_f
    move-object v5, v14

    .line 66
    invoke-static {}, LNj/K;->g()V

    throw v5
.end method
