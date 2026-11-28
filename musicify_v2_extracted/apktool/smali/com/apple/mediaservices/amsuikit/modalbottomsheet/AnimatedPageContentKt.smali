.class public final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001am\u0010\u000b\u001a\u00020\u0008\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00042\u0016\u0008\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00080\u0007H\u0001\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a[\u0010\u000b\u001a\u00020\u0008\"\u0004\u0008\u0000\u0010\u00002\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\r2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00080\u0007H\u0001\u00a2\u0006\u0004\u0008\u000b\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "PageState",
        "state",
        "LO0/i;",
        "modifier",
        "Lkotlin/Function2;",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;",
        "slideDirection",
        "Lkotlin/Function1;",
        "",
        "onCurrentStateChange",
        "block",
        "AnimatedPageContent",
        "(Ljava/lang/Object;LO0/i;Loi/p;Loi/l;Loi/q;Lz0/n;II)V",
        "LI/C0;",
        "transition",
        "(LI/C0;LO0/i;Loi/p;Loi/q;Lz0/n;II)V",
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


# direct methods
.method public static final AnimatedPageContent(LI/C0;LO0/i;Loi/p;Loi/q;Lz0/n;II)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<PageState:",
            "Ljava/lang/Object;",
            ">(",
            "LI/C0<",
            "TPageState;>;",
            "LO0/i;",
            "Loi/p<",
            "-TPageState;-TPageState;+",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;",
            ">;",
            "Loi/q<",
            "-TPageState;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    move v9, p5

    const-string v1, "transition"

    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "slideDirection"

    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "block"

    invoke-static {p3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v1, -0x5c494b71

    move-object v2, p4

    .line 18
    invoke-interface {p4, v1}, Lz0/n;->i(I)Lz0/q;

    move-result-object v6

    and-int/lit8 v1, p6, 0x1

    if-eqz v1, :cond_0

    or-int/lit8 v1, v9, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v1, v9, 0x6

    if-nez v1, :cond_2

    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, 0x4

    goto :goto_0

    :cond_1
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v9

    goto :goto_1

    :cond_2
    move v1, v9

    :goto_1
    and-int/lit8 v2, p6, 0x2

    if-eqz v2, :cond_3

    or-int/lit8 v1, v1, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v3, v9, 0x30

    if-nez v3, :cond_5

    invoke-virtual {v6, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x20

    goto :goto_2

    :cond_4
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v1, v4

    :cond_5
    :goto_3
    and-int/lit8 v4, p6, 0x4

    const/16 v5, 0x100

    if-eqz v4, :cond_6

    or-int/lit16 v1, v1, 0x180

    goto :goto_5

    :cond_6
    and-int/lit16 v4, v9, 0x180

    if-nez v4, :cond_8

    invoke-virtual {v6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_7

    move v4, v5

    goto :goto_4

    :cond_7
    const/16 v4, 0x80

    :goto_4
    or-int/2addr v1, v4

    :cond_8
    :goto_5
    and-int/lit8 v4, p6, 0x8

    if-eqz v4, :cond_9

    or-int/lit16 v1, v1, 0xc00

    goto :goto_7

    :cond_9
    and-int/lit16 v4, v9, 0xc00

    if-nez v4, :cond_b

    invoke-virtual {v6, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_a

    const/16 v4, 0x800

    goto :goto_6

    :cond_a
    const/16 v4, 0x400

    :goto_6
    or-int/2addr v1, v4

    :cond_b
    :goto_7
    and-int/lit16 v4, v1, 0x493

    const/16 v7, 0x492

    if-ne v4, v7, :cond_d

    invoke-virtual {v6}, Lz0/q;->j()Z

    move-result v4

    if-nez v4, :cond_c

    goto :goto_8

    .line 19
    :cond_c
    invoke-virtual {v6}, Lz0/q;->I()V

    move-object v2, p1

    goto :goto_b

    :cond_d
    :goto_8
    if-eqz v2, :cond_e

    .line 20
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    goto :goto_9

    :cond_e
    move-object v2, p1

    :goto_9
    const v3, 0x4c5de2

    .line 21
    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    and-int/lit16 v3, v1, 0x380

    const/4 v4, 0x0

    const/4 v7, 0x1

    if-ne v3, v5, :cond_f

    move v3, v7

    goto :goto_a

    :cond_f
    move v3, v4

    .line 22
    :goto_a
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_10

    .line 23
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v5, v3, :cond_11

    .line 24
    :cond_10
    new-instance v5, LO4/D;

    const/16 v3, 0x8

    invoke-direct {v5, p2, v3}, LO4/D;-><init>(Ljava/lang/Object;I)V

    .line 25
    invoke-virtual {v6, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 26
    :cond_11
    check-cast v5, Loi/l;

    .line 27
    invoke-virtual {v6, v4}, Lz0/q;->Y(Z)V

    .line 28
    new-instance v3, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt$AnimatedPageContent$4;

    invoke-direct {v3, p3}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt$AnimatedPageContent$4;-><init>(Loi/q;)V

    const v4, -0x4eb79c30

    invoke-static {v4, v7, v3, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v3

    and-int/lit8 v4, v1, 0xe

    const/high16 v7, 0x30000

    or-int/2addr v4, v7

    and-int/lit8 v1, v1, 0x70

    or-int v7, v4, v1

    move-object v1, v2

    move-object v2, v5

    move-object v5, v3

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v8, 0xc

    move-object v0, p0

    .line 29
    invoke-static/range {v0 .. v8}, LH/c;->a(LI/C0;LO0/i;Loi/l;LO0/c;Loi/l;Loi/r;Lz0/n;II)V

    move-object v2, v1

    :goto_b
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    move-result-object v7

    if-eqz v7, :cond_12

    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;

    move-object v1, p0

    move-object v3, p2

    move-object v4, p3

    move/from16 v6, p6

    move v5, v9

    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;-><init>(LI/C0;LO0/i;Loi/p;Loi/q;II)V

    .line 30
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    :cond_12
    return-void
.end method

.method public static final AnimatedPageContent(Ljava/lang/Object;LO0/i;Loi/p;Loi/l;Loi/q;Lz0/n;II)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<PageState:",
            "Ljava/lang/Object;",
            ">(TPageState;",
            "LO0/i;",
            "Loi/p<",
            "-TPageState;-TPageState;+",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;",
            ">;",
            "Loi/l<",
            "-TPageState;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-TPageState;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    move-object/from16 v3, p4

    move/from16 v7, p6

    const-string v0, "slideDirection"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "block"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, -0x6568766f

    move-object/from16 v1, p5

    .line 1
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    move-result-object v4

    and-int/lit8 v0, p7, 0x1

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    or-int/lit8 v0, v7, 0x6

    goto :goto_2

    :cond_0
    and-int/lit8 v0, v7, 0x6

    if-nez v0, :cond_3

    and-int/lit8 v0, v7, 0x8

    if-nez v0, :cond_1

    invoke-virtual {v4, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_1
    invoke-virtual {v4, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_2

    const/4 v0, 0x4

    goto :goto_1

    :cond_2
    move v0, v1

    :goto_1
    or-int/2addr v0, v7

    goto :goto_2

    :cond_3
    move v0, v7

    :goto_2
    and-int/lit8 v5, p7, 0x2

    if-eqz v5, :cond_4

    or-int/lit8 v0, v0, 0x30

    goto :goto_4

    :cond_4
    and-int/lit8 v6, v7, 0x30

    if-nez v6, :cond_6

    invoke-virtual {v4, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    const/16 v6, 0x20

    goto :goto_3

    :cond_5
    const/16 v6, 0x10

    :goto_3
    or-int/2addr v0, v6

    :cond_6
    :goto_4
    and-int/lit8 v6, p7, 0x4

    if-eqz v6, :cond_7

    or-int/lit16 v0, v0, 0x180

    goto :goto_6

    :cond_7
    and-int/lit16 v6, v7, 0x180

    if-nez v6, :cond_9

    invoke-virtual {v4, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_8

    const/16 v6, 0x100

    goto :goto_5

    :cond_8
    const/16 v6, 0x80

    :goto_5
    or-int/2addr v0, v6

    :cond_9
    :goto_6
    and-int/lit8 v6, p7, 0x8

    const/16 v8, 0x800

    if-eqz v6, :cond_a

    or-int/lit16 v0, v0, 0xc00

    goto :goto_8

    :cond_a
    and-int/lit16 v9, v7, 0xc00

    if-nez v9, :cond_c

    invoke-virtual {v4, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_b

    move v10, v8

    goto :goto_7

    :cond_b
    const/16 v10, 0x400

    :goto_7
    or-int/2addr v0, v10

    :cond_c
    :goto_8
    and-int/lit8 v10, p7, 0x10

    if-eqz v10, :cond_d

    or-int/lit16 v0, v0, 0x6000

    goto :goto_a

    :cond_d
    and-int/lit16 v10, v7, 0x6000

    if-nez v10, :cond_f

    invoke-virtual {v4, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_e

    const/16 v10, 0x4000

    goto :goto_9

    :cond_e
    const/16 v10, 0x2000

    :goto_9
    or-int/2addr v0, v10

    :cond_f
    :goto_a
    and-int/lit16 v10, v0, 0x2493

    const/16 v11, 0x2492

    if-ne v10, v11, :cond_11

    invoke-virtual {v4}, Lz0/q;->j()Z

    move-result v10

    if-nez v10, :cond_10

    goto :goto_b

    .line 2
    :cond_10
    invoke-virtual {v4}, Lz0/q;->I()V

    move-object v2, p1

    move-object p1, v4

    move-object v4, p3

    goto/16 :goto_e

    :cond_11
    :goto_b
    if-eqz v5, :cond_12

    .line 3
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    :cond_12
    const/4 v5, 0x0

    if-eqz v6, :cond_13

    move-object v9, v5

    goto :goto_c

    :cond_13
    move-object v9, p3

    :goto_c
    and-int/lit8 v6, v0, 0xe

    .line 4
    invoke-static {p0, v5, v4, v6, v1}, LI/P0;->e(Ljava/lang/Object;Ljava/lang/String;Lz0/n;II)LI/C0;

    move-result-object v1

    const v6, 0x52db953c

    invoke-virtual {v4, v6}, Lz0/q;->P(I)V

    const/4 v6, 0x0

    if-eqz v9, :cond_17

    .line 5
    iget-object v10, v1, LI/C0;->a:LI/b0;

    iget-object v10, v10, LI/b0;->b:Lz0/C0;

    .line 6
    invoke-virtual {v10}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object v10

    const v11, -0x615d173a

    .line 7
    invoke-virtual {v4, v11}, Lz0/q;->P(I)V

    and-int/lit16 v11, v0, 0x1c00

    if-ne v11, v8, :cond_14

    const/4 v8, 0x1

    goto :goto_d

    :cond_14
    move v8, v6

    :goto_d
    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v8, v11

    .line 8
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v11

    if-nez v8, :cond_15

    .line 9
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v11, v8, :cond_16

    .line 10
    :cond_15
    new-instance v11, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt$AnimatedPageContent$1$1;

    invoke-direct {v11, v9, v1, v5}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt$AnimatedPageContent$1$1;-><init>(Loi/l;LI/C0;Lkotlin/coroutines/Continuation;)V

    .line 11
    invoke-virtual {v4, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 12
    :cond_16
    check-cast v11, Loi/p;

    .line 13
    invoke-virtual {v4, v6}, Lz0/q;->Y(Z)V

    .line 14
    invoke-static {v10, v11, v4}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 15
    :cond_17
    invoke-virtual {v4, v6}, Lz0/q;->Y(Z)V

    and-int/lit16 v5, v0, 0x3f0

    shr-int/lit8 v0, v0, 0x3

    and-int/lit16 v0, v0, 0x1c00

    or-int/2addr v5, v0

    const/4 v6, 0x0

    move-object v2, p2

    move-object v0, v1

    move-object v1, p1

    .line 16
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt;->AnimatedPageContent(LI/C0;LO0/i;Loi/p;Loi/q;Lz0/n;II)V

    move-object v2, v1

    move-object p1, v4

    move-object v4, v9

    :goto_e
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    move-result-object p1

    if-eqz p1, :cond_18

    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;

    move-object v1, p0

    move-object v3, p2

    move-object/from16 v5, p4

    move v6, v7

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;-><init>(Ljava/lang/Object;LO0/i;Loi/p;Loi/l;Loi/q;II)V

    .line 17
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    :cond_18
    return-void
.end method

.method private static final AnimatedPageContent$lambda$1(Ljava/lang/Object;LO0/i;Loi/p;Loi/l;Loi/q;IILz0/n;I)Lkotlin/Unit;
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
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt;->AnimatedPageContent(Ljava/lang/Object;LO0/i;Loi/p;Loi/l;Loi/q;Lz0/n;II)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method private static final AnimatedPageContent$lambda$4$lambda$3(Loi/p;LH/q;)LH/b0;
    .locals 2

    .line 1
    const-string v0, "$this$AnimatedContent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, LI/C0$b;->e()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p1}, LI/C0$b;->b()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {p0, v0, v1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;

    .line 19
    .line 20
    invoke-interface {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;->transitionSpec(LH/q;)LH/b0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method private static final AnimatedPageContent$lambda$5(LI/C0;LO0/i;Loi/p;Loi/q;IILz0/n;I)Lkotlin/Unit;
    .locals 7

    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 2
    .line 3
    invoke-static {p4}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt;->AnimatedPageContent(LI/C0;LO0/i;Loi/p;Loi/q;Lz0/n;II)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method public static synthetic a(LI/C0;LO0/i;Loi/p;Loi/q;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt;->AnimatedPageContent$lambda$5(LI/C0;LO0/i;Loi/p;Loi/q;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/Object;LO0/i;Loi/p;Loi/l;Loi/q;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt;->AnimatedPageContent$lambda$1(Ljava/lang/Object;LO0/i;Loi/p;Loi/l;Loi/q;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Loi/p;LH/q;)LH/b0;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt;->AnimatedPageContent$lambda$4$lambda$3(Loi/p;LH/q;)LH/b0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
