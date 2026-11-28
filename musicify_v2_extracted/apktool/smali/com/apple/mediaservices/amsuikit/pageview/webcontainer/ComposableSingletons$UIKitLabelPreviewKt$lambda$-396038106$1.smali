.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitLabelPreviewKt$lambda$-396038106$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitLabelPreviewKt;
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitLabelPreviewKt$lambda$-396038106$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitLabelPreviewKt$lambda$-396038106$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitLabelPreviewKt$lambda$-396038106$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitLabelPreviewKt$lambda$-396038106$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitLabelPreviewKt$lambda$-396038106$1;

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


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitLabelPreviewKt$lambda$-396038106$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 30

    move-object/from16 v4, p1

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    invoke-interface {v4}, Lz0/n;->j()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    invoke-static {v0, v1}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object v2

    const/16 v3, 0x18

    int-to-float v3, v3

    .line 5
    invoke-static {v2, v3}, LS/O0;->f(LO0/i;F)LO0/i;

    move-result-object v2

    .line 6
    sget-object v5, LO0/c$a;->n:LO0/e$a;

    .line 7
    invoke-static {v3}, LS/e;->g(F)LS/e$j;

    move-result-object v3

    const/16 v6, 0x36

    .line 8
    invoke-static {v3, v5, v4, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v3

    .line 9
    invoke-interface {v4}, Lz0/n;->m()J

    move-result-wide v5

    .line 10
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    .line 11
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    move-result-object v6

    .line 12
    invoke-static {v2, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v2

    .line 13
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 15
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    move-result-object v8

    const/16 v26, 0x0

    if-eqz v8, :cond_8

    .line 16
    invoke-interface {v4}, Lz0/n;->G()V

    .line 17
    invoke-interface {v4}, Lz0/n;->g()Z

    move-result v8

    if-eqz v8, :cond_2

    .line 18
    invoke-interface {v4, v7}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 19
    :cond_2
    invoke-interface {v4}, Lz0/n;->r()V

    .line 20
    :goto_1
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 21
    invoke-static {v3, v7, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 22
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 23
    invoke-static {v6, v3, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 24
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 25
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 26
    invoke-static {v4, v3, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 27
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 28
    invoke-static {v4, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 29
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 30
    invoke-static {v2, v3, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const/16 v2, 0x12

    .line 31
    invoke-static {v2}, LO1/q;->k(I)J

    move-result-wide v2

    const/16 v20, 0x0

    const/16 v22, 0x6006

    move-object v5, v0

    const-string v0, "ILabel \u2014 TextAlignment"

    move v6, v1

    const/4 v1, 0x0

    move-object v7, v5

    move-wide v4, v2

    const-wide/16 v2, 0x0

    move v8, v6

    const/4 v6, 0x0

    move-object v9, v7

    const/4 v7, 0x0

    move v10, v8

    const/4 v8, 0x0

    move-object v11, v9

    move v12, v10

    const-wide/16 v9, 0x0

    move-object v13, v11

    const/4 v11, 0x0

    move v14, v12

    const/4 v12, 0x0

    move-object v15, v13

    move/from16 v16, v14

    const-wide/16 v13, 0x0

    move-object/from16 v17, v15

    const/4 v15, 0x0

    move/from16 v18, v16

    const/16 v16, 0x0

    move-object/from16 v19, v17

    const/16 v17, 0x0

    move/from16 v21, v18

    const/16 v18, 0x0

    move-object/from16 v23, v19

    const/16 v19, 0x0

    move-object/from16 v24, v23

    const/16 v23, 0x0

    move-object/from16 v25, v24

    const v24, 0x3ffee

    move-object/from16 v21, p1

    move-object/from16 v27, v25

    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    const/4 v1, 0x0

    const/4 v0, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x7

    move-object/from16 v4, p1

    .line 32
    invoke-static/range {v0 .. v6}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    const v0, -0x6cd1ef8f    # -2.1969994E-27f

    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 33
    invoke-static {}, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->getEntries()Lhi/a;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v29

    :goto_2
    invoke-interface/range {v29 .. v29}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface/range {v29 .. v29}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    move-object v1, v0

    .line 34
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    const/16 v2, 0xe

    invoke-static {v2}, LO1/q;->k(I)J

    move-result-wide v2

    move-wide v4, v2

    .line 35
    sget-wide v2, LV0/y;->c:J

    const/16 v20, 0x0

    const/16 v22, 0x6180

    move-object v6, v1

    const/4 v1, 0x0

    move-object v7, v6

    const/4 v6, 0x0

    move-object v8, v7

    const/4 v7, 0x0

    move-object v9, v8

    const/4 v8, 0x0

    move-object v11, v9

    const-wide/16 v9, 0x0

    move-object v12, v11

    const/4 v11, 0x0

    move-object v13, v12

    const/4 v12, 0x0

    move-object v15, v13

    const-wide/16 v13, 0x0

    move-object/from16 v16, v15

    const/4 v15, 0x0

    move-object/from16 v17, v16

    const/16 v16, 0x0

    move-object/from16 v18, v17

    const/16 v17, 0x0

    move-object/from16 v19, v18

    const/16 v18, 0x0

    move-object/from16 v21, v19

    const/16 v19, 0x0

    const/16 v23, 0x0

    const v24, 0x3ffea

    move-object/from16 p0, v21

    move-object/from16 v21, p1

    .line 36
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v4, v21

    move-object/from16 v0, v27

    const/high16 v1, 0x3f800000    # 1.0f

    .line 37
    invoke-static {v0, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v2

    .line 38
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabelPreviewKt;->access$getPreviewBackgroundLight$p()J

    move-result-wide v5

    .line 39
    sget-object v3, LV0/a0;->a:LV0/a0$a;

    invoke-static {v2, v5, v6, v3}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    move-result-object v2

    const/16 v3, 0xc

    int-to-float v3, v3

    .line 40
    invoke-static {v2, v3}, LS/O0;->f(LO0/i;F)LO0/i;

    move-result-object v2

    .line 41
    sget-object v3, LS/e;->c:LS/e$l;

    .line 42
    sget-object v5, LO0/c$a;->m:LO0/e$a;

    const/4 v6, 0x0

    .line 43
    invoke-static {v3, v5, v4, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v3

    .line 44
    invoke-interface {v4}, Lz0/n;->m()J

    move-result-wide v5

    .line 45
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    .line 46
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    move-result-object v6

    .line 47
    invoke-static {v2, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v2

    .line 48
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 50
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    move-result-object v8

    if-eqz v8, :cond_6

    .line 51
    invoke-interface {v4}, Lz0/n;->G()V

    .line 52
    invoke-interface {v4}, Lz0/n;->g()Z

    move-result v8

    if-eqz v8, :cond_3

    .line 53
    invoke-interface {v4, v7}, Lz0/n;->H(Loi/a;)V

    goto :goto_3

    .line 54
    :cond_3
    invoke-interface {v4}, Lz0/n;->r()V

    .line 55
    :goto_3
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 56
    invoke-static {v3, v7, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 57
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 58
    invoke-static {v6, v3, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 59
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 60
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 61
    invoke-static {v4, v3, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 62
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 63
    invoke-static {v4, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 64
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 65
    invoke-static {v2, v3, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v2, 0x4c5de2

    .line 66
    invoke-interface {v4, v2}, Lz0/n;->P(I)V

    .line 67
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    invoke-interface {v4, v2}, Lz0/n;->e(I)Z

    move-result v2

    .line 68
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_4

    .line 69
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v3, v2, :cond_5

    .line 70
    :cond_4
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;

    invoke-direct {v3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;-><init>()V

    .line 71
    const-string v2, "The quick brown fox jumps over the lazy dog."

    invoke-virtual {v3, v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;->setText(Ljava/lang/String;)V

    move-object/from16 v6, p0

    .line 72
    invoke-virtual {v3, v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;->setTextAlignment(Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;)V

    .line 73
    invoke-interface {v4, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 74
    :cond_5
    check-cast v3, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;

    invoke-interface {v4}, Lz0/n;->J()V

    move v14, v1

    .line 75
    invoke-static {v0, v14}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v1

    const/16 v21, 0x0

    const/16 v23, 0x30

    move-object v5, v0

    move-object v0, v3

    const-wide/16 v2, 0x0

    const/4 v4, 0x0

    move-object v7, v5

    const-wide/16 v5, 0x0

    move-object v9, v7

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v11, v9

    const/4 v9, 0x0

    move-object v13, v11

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    move-object v15, v13

    const/4 v13, 0x0

    move/from16 v16, v14

    move-object/from16 v17, v15

    const-wide/16 v14, 0x0

    move/from16 v18, v16

    const/16 v16, 0x0

    move-object/from16 v19, v17

    const/16 v17, 0x0

    move/from16 v28, v18

    const/16 v18, 0x0

    move-object/from16 v24, v19

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object/from16 v25, v24

    const/16 v24, 0x0

    move-object/from16 v27, v25

    const v25, 0x3fffc

    move-object/from16 v22, p1

    .line 76
    invoke-static/range {v0 .. v25}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabelKt;->UIKitLabelControl-Nvy7gAk(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;LO0/i;JLb0/i1;JLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 77
    invoke-interface/range {p1 .. p1}, Lz0/n;->u()V

    move-object/from16 v4, p1

    goto/16 :goto_2

    .line 78
    :cond_6
    invoke-static {}, LNj/K;->g()V

    throw v26

    .line 79
    :cond_7
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 80
    invoke-interface/range {p1 .. p1}, Lz0/n;->u()V

    return-void

    .line 81
    :cond_8
    invoke-static {}, LNj/K;->g()V

    throw v26
.end method
