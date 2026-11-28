.class final Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$ForAllButtonStyles$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->ForAllButtonStyles(Loi/p;Loi/q;Lz0/n;II)V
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
.field final synthetic $block:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $header:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/p;Loi/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$ForAllButtonStyles$1;->$header:Loi/p;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$ForAllButtonStyles$1;->$block:Loi/q;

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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$ForAllButtonStyles$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 30

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x3

    and-int/lit8 v5, p2, 0x3

    const/4 v6, 0x2

    if-ne v5, v6, :cond_1

    invoke-interface {v1}, Lz0/n;->j()Z

    move-result v5

    if-nez v5, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v1}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    const/high16 v7, 0x3f800000    # 1.0f

    .line 4
    invoke-static {v5, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v5

    .line 5
    sget-object v7, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v8, 0x6

    invoke-virtual {v7, v1, v8}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v7

    invoke-virtual {v7}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getWhite-0d7_KjU()J

    move-result-wide v7

    .line 6
    sget-object v9, LV0/a0;->a:LV0/a0$a;

    invoke-static {v5, v7, v8, v9}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    move-result-object v5

    .line 7
    invoke-static {v1}, LK/i1;->b(Lz0/n;)LK/p1;

    move-result-object v7

    .line 8
    invoke-static {v5, v7, v3, v3}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    move-result-object v5

    .line 9
    iget-object v7, v0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$ForAllButtonStyles$1;->$header:Loi/p;

    iget-object v0, v0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$ForAllButtonStyles$1;->$block:Loi/q;

    .line 10
    sget-object v8, LS/e;->c:LS/e$l;

    .line 11
    sget-object v9, LO0/c$a;->m:LO0/e$a;

    .line 12
    invoke-static {v8, v9, v1, v2}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v8

    .line 13
    invoke-interface {v1}, Lz0/n;->m()J

    move-result-wide v9

    .line 14
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v9

    .line 15
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    move-result-object v10

    .line 16
    invoke-static {v5, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v5

    .line 17
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 19
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    move-result-object v12

    if-eqz v12, :cond_4

    .line 20
    invoke-interface {v1}, Lz0/n;->G()V

    .line 21
    invoke-interface {v1}, Lz0/n;->g()Z

    move-result v12

    if-eqz v12, :cond_2

    .line 22
    invoke-interface {v1, v11}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 23
    :cond_2
    invoke-interface {v1}, Lz0/n;->r()V

    .line 24
    :goto_1
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 25
    invoke-static {v8, v11, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 26
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 27
    invoke-static {v10, v8, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 28
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    .line 29
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 30
    invoke-static {v1, v8, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 31
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 32
    invoke-static {v1, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 33
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 34
    invoke-static {v5, v8, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 35
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v7, v1, v5}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v5, 0x4

    .line 36
    new-array v5, v5, [Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

    sget-object v7, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$Plain;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$Plain;

    aput-object v7, v5, v2

    sget-object v7, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledGray;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledGray;

    aput-object v7, v5, v3

    sget-object v3, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledTinted;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledTinted;

    aput-object v3, v5, v6

    sget-object v3, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledFilled;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledFilled;

    aput-object v3, v5, v4

    .line 37
    invoke-static {v5}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    const v4, -0x45acfe81

    .line 38
    invoke-interface {v1, v4}, Lz0/n;->P(I)V

    .line 39
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v25

    :goto_2
    invoke-interface/range {v25 .. v25}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface/range {v25 .. v25}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

    move-object v4, v0

    .line 40
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/4 v1, 0x0

    move v6, v2

    move-object v5, v3

    const-wide/16 v2, 0x0

    move-object v7, v4

    move-object v8, v5

    const-wide/16 v4, 0x0

    move v9, v6

    const/4 v6, 0x0

    move-object v10, v7

    const/4 v7, 0x0

    move-object v11, v8

    const/4 v8, 0x0

    move v13, v9

    move-object v12, v10

    const-wide/16 v9, 0x0

    move-object v14, v11

    const/4 v11, 0x0

    move-object v15, v12

    const/4 v12, 0x0

    move/from16 v17, v13

    move-object/from16 v16, v14

    const-wide/16 v13, 0x0

    move-object/from16 v18, v15

    const/4 v15, 0x0

    move-object/from16 v19, v16

    const/16 v16, 0x0

    move/from16 v21, v17

    const/16 v17, 0x0

    move-object/from16 v23, v18

    const/16 v18, 0x0

    move-object/from16 v24, v19

    const/16 v19, 0x0

    move-object/from16 v26, v23

    const/16 v23, 0x0

    move-object/from16 v27, v24

    const v24, 0x3fffe

    move-object/from16 v28, v26

    move-object/from16 v29, v27

    move/from16 v26, v21

    move-object/from16 v21, p1

    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v1, v21

    .line 41
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v15, v28

    move-object/from16 v14, v29

    invoke-interface {v15, v14, v1, v0}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v0, v15

    move/from16 v2, v26

    goto :goto_2

    :cond_3
    invoke-interface {v1}, Lz0/n;->J()V

    .line 42
    invoke-interface {v1}, Lz0/n;->u()V

    return-void

    .line 43
    :cond_4
    invoke-static {}, LNj/K;->g()V

    const/4 v0, 0x0

    throw v0
.end method
