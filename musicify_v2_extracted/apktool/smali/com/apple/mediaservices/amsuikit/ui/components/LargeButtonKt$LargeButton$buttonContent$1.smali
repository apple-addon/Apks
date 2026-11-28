.class final Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$buttonContent$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LO0/i;",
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
.field final synthetic $buttonStyle:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

.field final synthetic $subline:Ljava/lang/String;

.field final synthetic $text:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$buttonContent$1;->$buttonStyle:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$buttonContent$1;->$text:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$buttonContent$1;->$subline:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LO0/i;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$buttonContent$1;->invoke(LO0/i;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LO0/i;Lz0/n;I)V
    .locals 29

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const-string v3, "modifier"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v3, p3, 0x6

    if-nez v3, :cond_1

    invoke-interface {v2, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int v3, p3, v3

    goto :goto_1

    :cond_1
    move/from16 v3, p3

    :goto_1
    and-int/lit8 v3, v3, 0x13

    const/16 v4, 0x12

    if-ne v3, v4, :cond_3

    invoke-interface {v2}, Lz0/n;->j()Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    .line 2
    :cond_2
    invoke-interface {v2}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_3
    :goto_2
    sget-object v3, LO0/c$a;->n:LO0/e$a;

    iget-object v4, v0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$buttonContent$1;->$buttonStyle:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

    iget-object v5, v0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$buttonContent$1;->$text:Ljava/lang/String;

    iget-object v0, v0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$buttonContent$1;->$subline:Ljava/lang/String;

    .line 4
    sget-object v6, LS/e;->c:LS/e$l;

    const/16 v7, 0x30

    .line 5
    invoke-static {v6, v3, v2, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v3

    .line 6
    invoke-interface {v2}, Lz0/n;->m()J

    move-result-wide v6

    .line 7
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    .line 8
    invoke-interface {v2}, Lz0/n;->q()Lz0/J0;

    move-result-object v7

    .line 9
    invoke-static/range {p1 .. p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v1

    .line 10
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 12
    invoke-interface {v2}, Lz0/n;->k()Lz0/c;

    move-result-object v9

    if-eqz v9, :cond_6

    .line 13
    invoke-interface {v2}, Lz0/n;->G()V

    .line 14
    invoke-interface {v2}, Lz0/n;->g()Z

    move-result v9

    if-eqz v9, :cond_4

    .line 15
    invoke-interface {v2, v8}, Lz0/n;->H(Loi/a;)V

    goto :goto_3

    .line 16
    :cond_4
    invoke-interface {v2}, Lz0/n;->r()V

    .line 17
    :goto_3
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 18
    invoke-static {v3, v8, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 19
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 20
    invoke-static {v7, v3, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 21
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 22
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 23
    invoke-static {v2, v3, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 24
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 25
    invoke-static {v2, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 26
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 27
    invoke-static {v1, v3, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 28
    sget-object v1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v3, 0x6

    invoke-virtual {v1, v2, v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getHeadline()Lz1/X;

    move-result-object v20

    const/4 v1, 0x0

    move-object v6, v2

    move v7, v3

    invoke-interface {v4, v6, v1}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;->getTextColor(Lz0/n;I)J

    move-result-wide v2

    const/16 v19, 0x0

    const/16 v22, 0x0

    move v8, v1

    const/4 v1, 0x0

    move-object v10, v0

    move-object v9, v4

    move-object v0, v5

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    move v11, v7

    const/4 v7, 0x0

    move v12, v8

    const/4 v8, 0x0

    move-object v13, v9

    move-object v14, v10

    const-wide/16 v9, 0x0

    move v15, v11

    const/4 v11, 0x0

    move/from16 v16, v12

    const/4 v12, 0x0

    move-object/from16 v17, v13

    move-object/from16 v18, v14

    const-wide/16 v13, 0x0

    move/from16 v21, v15

    const/4 v15, 0x0

    move/from16 v23, v16

    const/16 v16, 0x0

    move-object/from16 v24, v17

    const/16 v17, 0x0

    move-object/from16 v25, v18

    const/16 v18, 0x0

    move/from16 v26, v23

    const/16 v23, 0x0

    move-object/from16 v27, v24

    const v24, 0x1fffa

    move/from16 v26, v21

    move-object/from16 v28, v27

    move-object/from16 v21, p2

    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v2, v21

    const v0, 0x3097268

    invoke-interface {v2, v0}, Lz0/n;->P(I)V

    if-nez v25, :cond_5

    goto :goto_4

    .line 29
    :cond_5
    invoke-static/range {v26 .. v26}, LO1/q;->k(I)J

    move-result-wide v4

    move-object/from16 v13, v28

    const/4 v12, 0x0

    invoke-interface {v13, v2, v12}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;->getTextColor(Lz0/n;I)J

    move-result-wide v0

    const/16 v20, 0x0

    const/16 v22, 0x6000

    move-wide v2, v0

    const/4 v1, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v23, 0x0

    const v24, 0x3ffea

    move-object/from16 v21, p2

    move-object/from16 v0, v25

    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    :goto_4
    invoke-interface/range {p2 .. p2}, Lz0/n;->J()V

    .line 30
    invoke-interface/range {p2 .. p2}, Lz0/n;->u()V

    return-void

    .line 31
    :cond_6
    invoke-static {}, LNj/K;->g()V

    const/4 v0, 0x0

    throw v0
.end method
