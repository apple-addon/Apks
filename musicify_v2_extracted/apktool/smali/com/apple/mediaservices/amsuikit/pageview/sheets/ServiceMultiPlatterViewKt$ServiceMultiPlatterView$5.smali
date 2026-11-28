.class final Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt;->ServiceMultiPlatterView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Loi/a;Loi/l;Loi/a;Lz0/n;I)V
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

.field final synthetic $onContinue:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $page:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;JLoi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;",
            "J",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$5;->$page:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$5;->$background:J

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$5;->$onContinue:Loi/a;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$5;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 32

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
    iget-object v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$5;->$page:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;->getSelectedPlan()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;

    move-result-object v25

    if-nez v25, :cond_2

    return-void

    .line 4
    :cond_2
    sget-object v2, LO0/c$a;->n:LO0/e$a;

    .line 5
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    const/high16 v5, 0x3f800000    # 1.0f

    .line 6
    invoke-static {v4, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v6

    .line 7
    iget-wide v8, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$5;->$background:J

    const v10, 0x3f666666    # 0.9f

    invoke-static {v8, v9, v10}, LV0/y;->b(JF)J

    move-result-wide v8

    .line 8
    sget-object v10, LV0/a0;->a:LV0/a0$a;

    invoke-static {v6, v8, v9, v10}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    move-result-object v6

    .line 9
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt;->access$getSHEET_MARGIN$p()F

    move-result v8

    .line 10
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt;->access$getSHEET_MARGIN$p()F

    move-result v9

    const/16 v10, 0x8

    int-to-float v10, v10

    const/16 v11, 0x19

    int-to-float v11, v11

    .line 11
    invoke-static {v6, v8, v10, v9, v11}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    move-result-object v6

    .line 12
    iget-object v8, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$5;->$page:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

    iget-object v0, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$5;->$onContinue:Loi/a;

    .line 13
    sget-object v9, LS/e;->c:LS/e$l;

    const/16 v10, 0x30

    .line 14
    invoke-static {v9, v2, v7, v10}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v2

    .line 15
    invoke-interface {v7}, Lz0/n;->m()J

    move-result-wide v9

    .line 16
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v9

    .line 17
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    move-result-object v10

    .line 18
    invoke-static {v6, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v6

    .line 19
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 21
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    move-result-object v12

    const/4 v13, 0x0

    if-eqz v12, :cond_5

    .line 22
    invoke-interface {v7}, Lz0/n;->G()V

    .line 23
    invoke-interface {v7}, Lz0/n;->g()Z

    move-result v12

    if-eqz v12, :cond_3

    .line 24
    invoke-interface {v7, v11}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 25
    :cond_3
    invoke-interface {v7}, Lz0/n;->r()V

    .line 26
    :goto_1
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 27
    invoke-static {v2, v11, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 28
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 29
    invoke-static {v10, v2, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 30
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 31
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 32
    invoke-static {v7, v2, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 33
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 34
    invoke-static {v7, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 35
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 36
    invoke-static {v6, v2, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object v6, v0

    .line 37
    invoke-virtual/range {v25 .. v25}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;->getDisclaimer()Ljava/lang/String;

    move-result-object v0

    const v2, -0x7527cd75

    invoke-interface {v7, v2}, Lz0/n;->P(I)V

    if-nez v0, :cond_4

    move-object/from16 v31, v4

    move-object/from16 v26, v6

    move-object/from16 v30, v8

    goto/16 :goto_2

    .line 38
    :cond_4
    sget-object v2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v9, 0x6

    invoke-virtual {v2, v7, v9}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    move-result-object v10

    invoke-virtual {v10}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getCaption1()Lz1/X;

    move-result-object v20

    .line 39
    const-string v10, "disclaimer"

    invoke-static {v4, v10}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v14

    const/16 v10, 0x12

    int-to-float v10, v10

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/4 v15, 0x0

    const/16 v19, 0x7

    move/from16 v18, v10

    invoke-static/range {v14 .. v19}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v10

    .line 40
    invoke-virtual {v2, v7, v9}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v2

    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    move-result-object v2

    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getLabelSecondary-0d7_KjU()J

    move-result-wide v11

    move v9, v3

    move-wide v2, v11

    .line 41
    new-instance v12, LK1/h;

    invoke-direct {v12, v1}, LK1/h;-><init>(I)V

    const/16 v19, 0x0

    const/16 v22, 0x30

    move-object v1, v4

    move v11, v5

    const-wide/16 v4, 0x0

    move-object v14, v6

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v15, v8

    const/4 v8, 0x0

    move-object/from16 v17, v1

    move/from16 v16, v9

    move-object v1, v10

    const-wide/16 v9, 0x0

    move/from16 v18, v11

    const/4 v11, 0x0

    move-object/from16 v23, v13

    move-object/from16 v21, v14

    const-wide/16 v13, 0x0

    move-object/from16 v24, v15

    const/4 v15, 0x0

    move/from16 v26, v16

    const/16 v16, 0x0

    move-object/from16 v27, v17

    const/16 v17, 0x0

    move/from16 v28, v18

    const/16 v18, 0x0

    move-object/from16 v29, v23

    const/16 v23, 0x0

    move-object/from16 v30, v24

    const v24, 0x1fbf8

    move-object/from16 v26, v21

    move-object/from16 v31, v27

    move-object/from16 v21, p1

    .line 42
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 43
    :goto_2
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 44
    invoke-virtual/range {v25 .. v25}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;->getCallToActionLabel()Ljava/lang/String;

    move-result-object v0

    .line 45
    const-string v1, "action-button"

    move-object/from16 v2, v31

    invoke-static {v2, v1}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v1

    const/high16 v11, 0x3f800000    # 1.0f

    .line 46
    invoke-static {v1, v11}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v1

    .line 47
    sget-object v2, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;->Companion:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;

    invoke-virtual/range {v30 .. v30}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;->isLoading()Lz0/t0;

    move-result-object v3

    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    const/4 v4, 0x0

    const/4 v9, 0x2

    invoke-static {v2, v3, v4, v9, v4}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;->fromBool$default(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    move-result-object v5

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v2, 0x0

    const/16 v8, 0x30

    const/16 v9, 0x1c

    move-object/from16 v7, p1

    move-object/from16 v6, v26

    .line 48
    invoke-static/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V

    .line 49
    invoke-interface/range {p1 .. p1}, Lz0/n;->u()V

    return-void

    :cond_5
    move-object v4, v13

    .line 50
    invoke-static {}, LNj/K;->g()V

    throw v4
.end method
