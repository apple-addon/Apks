.class final Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$11;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LS1/H;LO0/i;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$11$WhenMappings;
    }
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
.field final synthetic $dialogRequest:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

.field final synthetic $textFieldState:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Lk0/e;",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Lk0/e;",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$11;->$dialogRequest:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$11;->$textFieldState:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$11;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 33

    move-object/from16 v0, p0

    move-object/from16 v12, p1

    const/4 v1, 0x3

    and-int/lit8 v2, p2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    invoke-interface {v12}, Lz0/n;->j()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v12}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    iget-object v2, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$11;->$dialogRequest:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    iget-object v0, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$11;->$textFieldState:Ljava/util/List;

    .line 4
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 5
    sget-object v5, LS/e;->c:LS/e$l;

    .line 6
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    const/4 v7, 0x0

    .line 7
    invoke-static {v5, v6, v12, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v5

    .line 8
    invoke-interface {v12}, Lz0/n;->m()J

    move-result-wide v8

    .line 9
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    .line 10
    invoke-interface {v12}, Lz0/n;->q()Lz0/J0;

    move-result-object v8

    .line 11
    invoke-static {v4, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v4

    .line 12
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 14
    invoke-interface {v12}, Lz0/n;->k()Lz0/c;

    move-result-object v10

    if-eqz v10, :cond_9

    .line 15
    invoke-interface {v12}, Lz0/n;->G()V

    .line 16
    invoke-interface {v12}, Lz0/n;->g()Z

    move-result v10

    if-eqz v10, :cond_2

    .line 17
    invoke-interface {v12, v9}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 18
    :cond_2
    invoke-interface {v12}, Lz0/n;->r()V

    .line 19
    :goto_1
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 20
    invoke-static {v5, v9, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 21
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 22
    invoke-static {v8, v5, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 23
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 24
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 25
    invoke-static {v12, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 26
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 27
    invoke-static {v12, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 28
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 29
    invoke-static {v4, v5, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 30
    invoke-virtual {v2}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->getMessage()Ljava/lang/String;

    move-result-object v2

    const v4, -0x24f17725

    invoke-interface {v12, v4}, Lz0/n;->P(I)V

    const/4 v4, 0x6

    if-nez v2, :cond_3

    move-object/from16 v26, v0

    move/from16 v28, v4

    goto :goto_2

    .line 31
    :cond_3
    sget-object v5, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    invoke-virtual {v5, v12, v4}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v6

    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    move-result-object v6

    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getLabelPrimary-0d7_KjU()J

    move-result-wide v8

    .line 32
    invoke-virtual {v5, v12, v4}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    move-result-object v5

    invoke-virtual {v5}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getSubhead()Lz1/X;

    move-result-object v20

    const/16 v19, 0x0

    const/16 v22, 0x0

    move v5, v1

    const/4 v1, 0x0

    move v10, v4

    move v6, v5

    const-wide/16 v4, 0x0

    move v11, v6

    const/4 v6, 0x0

    move v13, v7

    const/4 v7, 0x0

    move-object v14, v0

    move-object v0, v2

    move-wide/from16 v31, v8

    move v9, v3

    move-wide/from16 v2, v31

    const/4 v8, 0x0

    move v15, v9

    move/from16 v16, v10

    const-wide/16 v9, 0x0

    move/from16 v17, v11

    const/4 v11, 0x0

    const/4 v12, 0x0

    move/from16 v21, v13

    move-object/from16 v18, v14

    const-wide/16 v13, 0x0

    move/from16 v23, v15

    const/4 v15, 0x0

    move/from16 v24, v16

    const/16 v16, 0x0

    move/from16 v25, v17

    const/16 v17, 0x0

    move-object/from16 v26, v18

    const/16 v18, 0x0

    move/from16 v27, v23

    const/16 v23, 0x0

    move/from16 v28, v24

    const v24, 0x1fffa

    move-object/from16 v21, p1

    .line 33
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v12, v21

    .line 34
    :goto_2
    invoke-interface {v12}, Lz0/n;->J()V

    const v0, -0x24f14fd7

    invoke-interface {v12, v0}, Lz0/n;->P(I)V

    .line 35
    invoke-interface/range {v26 .. v26}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v14

    :goto_3
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/Pair;

    invoke-virtual {v0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk0/e;

    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;

    .line 36
    new-instance v2, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$11$1$placeholder$1;

    invoke-direct {v2, v0}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$11$1$placeholder$1;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;)V

    const v3, -0x285f0686

    const/4 v4, 0x1

    invoke-static {v3, v4, v2, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v5

    .line 37
    new-instance v6, Lb0/T0;

    .line 38
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->getKeyboardType()Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;

    move-result-object v2

    sget-object v3, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$11$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v3, v2

    if-eq v2, v4, :cond_6

    const/4 v15, 0x2

    if-eq v2, v15, :cond_5

    const/4 v3, 0x3

    if-ne v2, v3, :cond_4

    move v4, v3

    goto :goto_4

    :cond_4
    new-instance v0, Lai/n;

    .line 39
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 40
    throw v0

    :cond_5
    const/4 v3, 0x3

    move/from16 v4, v28

    goto :goto_4

    :cond_6
    const/4 v3, 0x3

    const/4 v15, 0x2

    :goto_4
    const/16 v2, 0x7b

    const/4 v7, 0x0

    .line 41
    invoke-direct {v6, v7, v4, v7, v2}, Lb0/T0;-><init>(IIII)V

    .line 42
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->isSecure()Z

    move-result v0

    if-eqz v0, :cond_7

    const v0, -0x79288b4e

    invoke-interface {v12, v0}, Lz0/n;->P(I)V

    const/4 v11, 0x0

    const/high16 v13, 0x180000

    move-object v0, v1

    const/4 v1, 0x0

    const/4 v2, 0x0

    move/from16 v29, v3

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v8, v6

    const/4 v6, 0x0

    move/from16 v30, v7

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    .line 43
    invoke-static/range {v0 .. v13}, Lw0/U3;->a(Lk0/e;LO0/i$a;ZLz1/X;Lw0/J5$b;LH0/h;ICLb0/T0;LV0/f0;Lw0/u5;LS/T0;Lz0/n;I)V

    .line 44
    invoke-interface {v12}, Lz0/n;->J()V

    goto :goto_3

    :cond_7
    move-object v0, v1

    move/from16 v29, v3

    move-object v8, v6

    move/from16 v30, v7

    const v1, -0x7924c728

    .line 45
    invoke-interface {v12, v1}, Lz0/n;->P(I)V

    const/4 v11, 0x0

    const/high16 v13, 0xc00000

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    .line 46
    invoke-static/range {v0 .. v13}, Lw0/I5;->b(Lk0/e;LO0/i$a;ZLz1/X;Lw0/J5$b;LH0/h;Lb0/T0;Lk0/d$b;LK/p1;LV0/f0;Lw0/u5;LS/T0;Lz0/n;I)V

    .line 47
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    move-object/from16 v12, p1

    goto/16 :goto_3

    :cond_8
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 48
    invoke-interface/range {p1 .. p1}, Lz0/n;->u()V

    return-void

    .line 49
    :cond_9
    invoke-static {}, LNj/K;->g()V

    const/4 v0, 0x0

    throw v0
.end method
