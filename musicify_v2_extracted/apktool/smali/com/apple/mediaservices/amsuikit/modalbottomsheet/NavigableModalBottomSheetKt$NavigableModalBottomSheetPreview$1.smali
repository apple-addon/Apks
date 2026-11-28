.class final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->NavigableModalBottomSheetPreview(Lz0/n;I)V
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


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1;->invoke$lambda$8$lambda$5$lambda$4()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic b(Lz0/t0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1;->invoke$lambda$8$lambda$7$lambda$6(Lz0/t0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$8$lambda$2(Lz0/t0;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final invoke$lambda$8$lambda$3(Lz0/t0;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static final invoke$lambda$8$lambda$5$lambda$4()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final invoke$lambda$8$lambda$7$lambda$6(Lz0/t0;)Lkotlin/Unit;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1;->invoke$lambda$8$lambda$3(Lz0/t0;Z)V

    .line 3
    .line 4
    .line 5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    .line 7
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 27

    move-object/from16 v5, p1

    invoke-interface {v5}, Lz0/n;->b()I

    move-result v0

    and-int/lit8 v1, p2, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    invoke-interface {v5}, Lz0/n;->j()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 4
    sget-object v2, LO0/c$a;->a:LO0/e;

    const/4 v3, 0x0

    .line 5
    invoke-static {v2, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v2

    .line 6
    invoke-interface {v5}, Lz0/n;->m()J

    move-result-wide v3

    .line 7
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 8
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    move-result-object v4

    .line 9
    invoke-static {v1, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v6

    .line 10
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 12
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    move-result-object v8

    if-eqz v8, :cond_8

    .line 13
    invoke-interface {v5}, Lz0/n;->G()V

    .line 14
    invoke-interface {v5}, Lz0/n;->g()Z

    move-result v8

    if-eqz v8, :cond_2

    .line 15
    invoke-interface {v5, v7}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 16
    :cond_2
    invoke-interface {v5}, Lz0/n;->r()V

    .line 17
    :goto_1
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 18
    invoke-static {v2, v7, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 19
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 20
    invoke-static {v4, v2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 21
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 22
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 23
    invoke-static {v5, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 24
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 25
    invoke-static {v5, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 26
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 27
    invoke-static {v6, v2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v2, 0x56c78020

    .line 28
    invoke-interface {v5, v2}, Lz0/n;->P(I)V

    const v2, 0x6e3c21fe

    invoke-interface {v5, v2}, Lz0/n;->P(I)V

    .line 29
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v3

    .line 30
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    const/4 v6, 0x1

    if-ne v3, v4, :cond_3

    .line 31
    new-instance v7, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    new-instance v8, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State;

    invoke-direct {v8, v6, v6}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$State;-><init>(II)V

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v9, 0x0

    const/16 v12, 0xe

    const/4 v13, 0x0

    invoke-direct/range {v7 .. v13}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;-><init>(Ljava/lang/Object;ZZLoi/l;ILkotlin/jvm/internal/g;)V

    .line 32
    invoke-interface {v5, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    move-object v3, v7

    .line 33
    :cond_3
    check-cast v3, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 34
    invoke-static {v5, v2}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v4, :cond_4

    .line 35
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v7}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v7

    .line 36
    invoke-interface {v5, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 37
    :cond_4
    check-cast v7, Lz0/t0;

    invoke-interface {v5}, Lz0/n;->J()V

    const v8, 0x766991f4

    invoke-interface {v5, v8}, Lz0/n;->P(I)V

    .line 38
    invoke-static {v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1;->invoke$lambda$8$lambda$2(Lz0/t0;)Z

    move-result v8

    if-eqz v8, :cond_5

    const/16 v20, 0x0

    const/16 v22, 0x6

    move v1, v0

    .line 39
    const-string v0, "Done"

    move v2, v1

    const/4 v1, 0x0

    move v4, v2

    const-wide/16 v2, 0x0

    move v6, v4

    const-wide/16 v4, 0x0

    move v7, v6

    const/4 v6, 0x0

    move v8, v7

    const/4 v7, 0x0

    move v9, v8

    const/4 v8, 0x0

    move v11, v9

    const-wide/16 v9, 0x0

    move v12, v11

    const/4 v11, 0x0

    move v13, v12

    const/4 v12, 0x0

    move v15, v13

    const-wide/16 v13, 0x0

    move/from16 v16, v15

    const/4 v15, 0x0

    move/from16 v17, v16

    const/16 v16, 0x0

    move/from16 v18, v17

    const/16 v17, 0x0

    move/from16 v19, v18

    const/16 v18, 0x0

    move/from16 v21, v19

    const/16 v19, 0x0

    const/16 v23, 0x0

    const v24, 0x3fffe

    move/from16 v25, v21

    move-object/from16 v21, p1

    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v5, v21

    move/from16 v1, v25

    invoke-interface {v5, v1}, Lz0/n;->n(I)V

    return-void

    .line 40
    :cond_5
    invoke-interface {v5}, Lz0/n;->J()V

    const/high16 v0, 0x3f800000    # 1.0f

    .line 41
    invoke-static {v1, v0}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object v0

    .line 42
    invoke-interface {v5, v2}, Lz0/n;->P(I)V

    .line 43
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v4, :cond_6

    .line 44
    new-instance v1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/n;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 45
    invoke-interface {v5, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 46
    :cond_6
    check-cast v1, Loi/a;

    const v2, 0x4c5de2

    .line 47
    invoke-static {v5, v2}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_7

    .line 48
    new-instance v2, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/o;

    invoke-direct {v2, v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/o;-><init>(Lz0/t0;)V

    .line 49
    invoke-interface {v5, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 50
    :cond_7
    check-cast v2, Loi/a;

    invoke-interface {v5}, Lz0/n;->J()V

    .line 51
    new-instance v4, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3;

    invoke-direct {v4, v3}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;)V

    const v7, -0x4cc0a03c

    invoke-static {v7, v6, v4, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v4

    const/16 v6, 0x6db6

    const/4 v7, 0x0

    move-object/from16 v26, v3

    move-object v3, v0

    move-object/from16 v0, v26

    .line 52
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->NavigableModalBottomSheet(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;Lz0/n;II)V

    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 53
    invoke-interface/range {p1 .. p1}, Lz0/n;->u()V

    return-void

    .line 54
    :cond_8
    invoke-static {}, LNj/K;->g()V

    const/4 v0, 0x0

    throw v0
.end method
