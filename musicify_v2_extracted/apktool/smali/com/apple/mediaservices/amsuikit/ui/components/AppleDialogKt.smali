.class public final Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a;\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\u000c\u0012\u0004\u0012\u00020\u00030\u000b2\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u000f\u001aC\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\u000c\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0012\u001a\'\u0010\u0016\u001a\u00020\u00032\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\u0003H\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\u0003H\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u0019\u00a8\u0006\u001b"
    }
    d2 = {
        "",
        "text",
        "Lkotlin/Function0;",
        "",
        "onDismiss",
        "LO0/i;",
        "modifier",
        "AppleDialog",
        "(Ljava/lang/String;Loi/a;LO0/i;Lz0/n;II)V",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
        "dialogRequest",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
        "onComplete",
        "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LO0/i;Lz0/n;II)V",
        "LS1/H;",
        "properties",
        "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LS1/H;LO0/i;Lz0/n;II)V",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
        "dialogAction",
        "onClick",
        "DialogActionButton",
        "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;Lz0/n;I)V",
        "AppleDialogPreview",
        "(Lz0/n;I)V",
        "AppleDialogPreviewTextFields",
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
.method public static final AppleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LO0/i;Lz0/n;II)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "LO0/i;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    const-string v0, "dialogRequest"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onComplete"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, 0x23ba6987

    .line 15
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    move-result-object v5

    and-int/lit8 p3, p5, 0x1

    if-eqz p3, :cond_0

    or-int/lit8 p3, p4, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 p3, p4, 0x6

    if-nez p3, :cond_2

    invoke-virtual {v5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_1

    const/4 p3, 0x4

    goto :goto_0

    :cond_1
    const/4 p3, 0x2

    :goto_0
    or-int/2addr p3, p4

    goto :goto_1

    :cond_2
    move p3, p4

    :goto_1
    and-int/lit8 v0, p5, 0x2

    if-eqz v0, :cond_3

    or-int/lit8 p3, p3, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v0, p4, 0x30

    if-nez v0, :cond_5

    invoke-virtual {v5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    const/16 v0, 0x20

    goto :goto_2

    :cond_4
    const/16 v0, 0x10

    :goto_2
    or-int/2addr p3, v0

    :cond_5
    :goto_3
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_6

    or-int/lit16 p3, p3, 0x180

    goto :goto_5

    :cond_6
    and-int/lit16 v1, p4, 0x180

    if-nez v1, :cond_8

    invoke-virtual {v5, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    const/16 v1, 0x100

    goto :goto_4

    :cond_7
    const/16 v1, 0x80

    :goto_4
    or-int/2addr p3, v1

    :cond_8
    :goto_5
    and-int/lit16 v1, p3, 0x93

    const/16 v2, 0x92

    if-ne v1, v2, :cond_a

    invoke-virtual {v5}, Lz0/q;->j()Z

    move-result v1

    if-nez v1, :cond_9

    goto :goto_6

    :cond_9
    invoke-virtual {v5}, Lz0/q;->I()V

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_7

    :cond_a
    :goto_6
    if-eqz v0, :cond_b

    .line 16
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    :cond_b
    move-object v4, p2

    .line 17
    new-instance v3, LS1/H;

    const/4 p2, 0x7

    const/4 v0, 0x0

    invoke-direct {v3, p2, v0, v0}, LS1/H;-><init>(IZZ)V

    and-int/lit8 p2, p3, 0xe

    or-int/lit16 p2, p2, 0x180

    and-int/lit8 v0, p3, 0x70

    or-int/2addr p2, v0

    shl-int/lit8 p3, p3, 0x3

    and-int/lit16 p3, p3, 0x1c00

    or-int v6, p2, p3

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    invoke-static/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LS1/H;LO0/i;Lz0/n;II)V

    move-object p1, v1

    move-object p2, v2

    move-object p3, v4

    :goto_7
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_c

    new-instance p0, Lcom/apple/mediaservices/amsuikit/ui/components/b;

    invoke-direct/range {p0 .. p5}, Lcom/apple/mediaservices/amsuikit/ui/components/b;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LO0/i;II)V

    .line 18
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    :cond_c
    return-void
.end method

.method public static final AppleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LS1/H;LO0/i;Lz0/n;II)V
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "LS1/H;",
            "LO0/i;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v0, p5

    const-string v4, "dialogRequest"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "onComplete"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "properties"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v4, 0x52d9a000

    move-object/from16 v5, p4

    .line 19
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    move-result-object v4

    and-int/lit8 v5, p6, 0x1

    if-eqz v5, :cond_0

    or-int/lit8 v5, v0, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v5, v0, 0x6

    if-nez v5, :cond_2

    invoke-virtual {v4, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    const/4 v5, 0x4

    goto :goto_0

    :cond_1
    const/4 v5, 0x2

    :goto_0
    or-int/2addr v5, v0

    goto :goto_1

    :cond_2
    move v5, v0

    :goto_1
    and-int/lit8 v6, p6, 0x2

    if-eqz v6, :cond_3

    or-int/lit8 v5, v5, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v6, v0, 0x30

    if-nez v6, :cond_5

    invoke-virtual {v4, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    const/16 v6, 0x20

    goto :goto_2

    :cond_4
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v5, v6

    :cond_5
    :goto_3
    and-int/lit8 v6, p6, 0x4

    if-eqz v6, :cond_6

    or-int/lit16 v5, v5, 0x180

    goto :goto_5

    :cond_6
    and-int/lit16 v6, v0, 0x180

    if-nez v6, :cond_8

    invoke-virtual {v4, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    const/16 v6, 0x100

    goto :goto_4

    :cond_7
    const/16 v6, 0x80

    :goto_4
    or-int/2addr v5, v6

    :cond_8
    :goto_5
    and-int/lit8 v6, p6, 0x8

    if-eqz v6, :cond_a

    or-int/lit16 v5, v5, 0xc00

    :cond_9
    move-object/from16 v8, p3

    goto :goto_7

    :cond_a
    and-int/lit16 v8, v0, 0xc00

    if-nez v8, :cond_9

    move-object/from16 v8, p3

    invoke-virtual {v4, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_b

    const/16 v9, 0x800

    goto :goto_6

    :cond_b
    const/16 v9, 0x400

    :goto_6
    or-int/2addr v5, v9

    :goto_7
    and-int/lit16 v9, v5, 0x493

    const/16 v10, 0x492

    if-ne v9, v10, :cond_d

    invoke-virtual {v4}, Lz0/q;->j()Z

    move-result v9

    if-nez v9, :cond_c

    goto :goto_8

    .line 20
    :cond_c
    invoke-virtual {v4}, Lz0/q;->I()V

    move-object/from16 v20, v4

    move-object v4, v8

    goto/16 :goto_e

    :cond_d
    :goto_8
    if-eqz v6, :cond_e

    .line 21
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    goto :goto_9

    :cond_e
    move-object v6, v8

    :goto_9
    const v8, 0x4c5de2

    invoke-virtual {v4, v8}, Lz0/q;->P(I)V

    .line 22
    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v9

    .line 23
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v10

    .line 24
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    if-nez v9, :cond_f

    if-ne v10, v11, :cond_12

    .line 25
    :cond_f
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->getActions()Ljava/util/List;

    move-result-object v9

    .line 26
    check-cast v9, Ljava/lang/Iterable;

    .line 27
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 28
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 29
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_a
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_11

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    .line 30
    move-object v14, v13

    check-cast v14, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 31
    invoke-virtual {v14}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;->getStyle()Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;

    move-result-object v14

    sget-object v15, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;->Normal:Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;

    if-ne v14, v15, :cond_10

    .line 32
    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    .line 33
    :cond_10
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    .line 34
    :cond_11
    new-instance v9, Lkotlin/Pair;

    invoke-direct {v9, v10, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    invoke-virtual {v4, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    move-object v10, v9

    .line 36
    :cond_12
    check-cast v10, Lkotlin/Pair;

    const/4 v9, 0x0

    .line 37
    invoke-virtual {v4, v9}, Lz0/q;->Y(Z)V

    .line 38
    invoke-virtual {v10}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-virtual {v10}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/util/List;

    invoke-virtual {v4, v8}, Lz0/q;->P(I)V

    .line 39
    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v13

    .line 40
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v14

    if-nez v13, :cond_13

    if-ne v14, v11, :cond_16

    .line 41
    :cond_13
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->getTextFields()Ljava/util/List;

    move-result-object v13

    check-cast v13, Ljava/lang/Iterable;

    .line 42
    new-instance v14, Ljava/util/ArrayList;

    const/16 v15, 0xa

    invoke-static {v13, v15}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    move-result v15

    invoke-direct {v14, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 43
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_b
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_15

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    .line 44
    check-cast v15, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;

    .line 45
    new-instance v8, Lk0/e;

    invoke-virtual {v15}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->getInitialText()Ljava/lang/String;

    move-result-object v16

    if-nez v16, :cond_14

    const-string v16, ""

    :cond_14
    move-object/from16 v7, v16

    invoke-direct {v8, v7}, Lk0/e;-><init>(Ljava/lang/String;)V

    .line 46
    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v8, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    invoke-virtual {v14, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const v8, 0x4c5de2

    goto :goto_b

    .line 48
    :cond_15
    invoke-virtual {v4, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 49
    :cond_16
    check-cast v14, Ljava/util/List;

    .line 50
    invoke-virtual {v4, v9}, Lz0/q;->Y(Z)V

    const v7, -0x6815fd56

    .line 51
    invoke-virtual {v4, v7}, Lz0/q;->P(I)V

    invoke-virtual {v4, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v7

    and-int/lit8 v8, v5, 0x70

    const/16 v15, 0x20

    if-ne v8, v15, :cond_17

    const/4 v15, 0x1

    goto :goto_c

    :cond_17
    move v15, v9

    :goto_c
    or-int/2addr v7, v15

    invoke-virtual {v4, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v15

    or-int/2addr v7, v15

    .line 52
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v15

    if-nez v7, :cond_18

    if-ne v15, v11, :cond_19

    .line 53
    :cond_18
    new-instance v15, Lcom/apple/mediaservices/amsuikit/ui/components/e;

    const/4 v7, 0x0

    invoke-direct {v15, v14, v2, v1, v7}, Lcom/apple/mediaservices/amsuikit/ui/components/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 54
    invoke-virtual {v4, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 55
    :cond_19
    check-cast v15, Loi/l;

    .line 56
    invoke-virtual {v4, v9}, Lz0/q;->Y(Z)V

    .line 57
    const-string v7, "apple-dialog"

    invoke-static {v6, v7}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v7

    const v13, 0x4c5de2

    invoke-virtual {v4, v13}, Lz0/q;->P(I)V

    const/16 v13, 0x20

    if-ne v8, v13, :cond_1a

    const/4 v8, 0x1

    goto :goto_d

    :cond_1a
    move v8, v9

    .line 58
    :goto_d
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v13

    if-nez v8, :cond_1b

    if-ne v13, v11, :cond_1c

    .line 59
    :cond_1b
    new-instance v13, LN5/Y;

    const/4 v8, 0x4

    invoke-direct {v13, v2, v8}, LN5/Y;-><init>(Ljava/lang/Object;I)V

    .line 60
    invoke-virtual {v4, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 61
    :cond_1c
    check-cast v13, Loi/a;

    .line 62
    invoke-virtual {v4, v9}, Lz0/q;->Y(Z)V

    .line 63
    new-instance v8, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$8;

    invoke-direct {v8, v12, v15}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$8;-><init>(Ljava/util/List;Loi/l;)V

    const v9, 0x78f528b8

    const/4 v11, 0x1

    invoke-static {v9, v11, v8, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v8

    .line 64
    new-instance v9, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$9;

    invoke-direct {v9, v10, v15}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$9;-><init>(Ljava/util/List;Loi/l;)V

    const v10, 0x4a1bc876    # 2552349.5f

    invoke-static {v10, v11, v9, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v9

    .line 65
    new-instance v10, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$10;

    invoke-direct {v10, v1}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$10;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;)V

    const v12, 0x1b426834

    invoke-static {v12, v11, v10, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v10

    .line 66
    new-instance v12, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$11;

    invoke-direct {v12, v1, v14}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$11;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Ljava/util/List;)V

    const v14, 0x3d5b813

    invoke-static {v14, v11, v12, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v11

    shl-int/lit8 v5, v5, 0x3

    and-int/lit16 v5, v5, 0x1c00

    const/16 v18, 0x0

    const v21, 0x1b0c30

    move-object v12, v6

    move-object v6, v9

    const/4 v9, 0x0

    move-object/from16 v20, v4

    move/from16 v22, v5

    move-object v5, v7

    move-object v4, v8

    move-object v7, v10

    move-object v8, v11

    const-wide/16 v10, 0x0

    move-object v14, v12

    move-object v3, v13

    const-wide/16 v12, 0x0

    move-object/from16 v16, v14

    const-wide/16 v14, 0x0

    move-object/from16 v19, v16

    const-wide/16 v16, 0x0

    const/16 v23, 0x1f90

    move-object/from16 v24, v19

    move-object/from16 v19, p2

    .line 67
    invoke-static/range {v3 .. v23}, Lw0/n;->a(Loi/a;LH0/h;LO0/i;Loi/p;Loi/p;LH0/h;LV0/f0;JJJJFLS1/H;Lz0/n;III)V

    move-object/from16 v4, v24

    :goto_e
    invoke-virtual/range {v20 .. v20}, Lz0/q;->a0()Lz0/S0;

    move-result-object v7

    if-eqz v7, :cond_1d

    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/f;

    move-object/from16 v3, p2

    move/from16 v5, p5

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/ui/components/f;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LS1/H;LO0/i;II)V

    .line 68
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    :cond_1d
    return-void
.end method

.method public static final AppleDialog(Ljava/lang/String;Loi/a;LO0/i;Lz0/n;II)V
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LO0/i;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v4, p4

    const-string v0, "text"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onDismiss"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, -0x73332daa

    move-object/from16 v3, p3

    .line 1
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    move-result-object v0

    and-int/lit8 v3, p5, 0x1

    if-eqz v3, :cond_0

    or-int/lit8 v3, v4, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v3, v4, 0x6

    if-nez v3, :cond_2

    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v3, 0x4

    goto :goto_0

    :cond_1
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v4

    goto :goto_1

    :cond_2
    move v3, v4

    :goto_1
    and-int/lit8 v5, p5, 0x2

    const/16 v6, 0x20

    if-eqz v5, :cond_3

    or-int/lit8 v3, v3, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v5, v4, 0x30

    if-nez v5, :cond_5

    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    move v5, v6

    goto :goto_2

    :cond_4
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v3, v5

    :cond_5
    :goto_3
    and-int/lit8 v5, p5, 0x4

    if-eqz v5, :cond_7

    or-int/lit16 v3, v3, 0x180

    :cond_6
    move-object/from16 v7, p2

    goto :goto_5

    :cond_7
    and-int/lit16 v7, v4, 0x180

    if-nez v7, :cond_6

    move-object/from16 v7, p2

    invoke-virtual {v0, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_8

    const/16 v8, 0x100

    goto :goto_4

    :cond_8
    const/16 v8, 0x80

    :goto_4
    or-int/2addr v3, v8

    :goto_5
    and-int/lit16 v8, v3, 0x93

    const/16 v9, 0x92

    if-ne v8, v9, :cond_a

    invoke-virtual {v0}, Lz0/q;->j()Z

    move-result v8

    if-nez v8, :cond_9

    goto :goto_7

    .line 2
    :cond_9
    invoke-virtual {v0}, Lz0/q;->I()V

    move-object/from16 v22, v0

    :goto_6
    move-object v3, v7

    goto :goto_9

    :cond_a
    :goto_7
    if-eqz v5, :cond_b

    .line 3
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    move-object v7, v5

    :cond_b
    const v5, 0x4c5de2

    invoke-virtual {v0, v5}, Lz0/q;->P(I)V

    and-int/lit8 v5, v3, 0x70

    const/4 v8, 0x0

    const/4 v9, 0x1

    if-ne v5, v6, :cond_c

    move v5, v9

    goto :goto_8

    :cond_c
    move v5, v8

    .line 4
    :goto_8
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_d

    .line 5
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v6, v5, :cond_e

    .line 6
    :cond_d
    new-instance v6, Lcom/apple/mediaservices/amsuikit/ui/components/c;

    const/4 v5, 0x0

    invoke-direct {v6, v5, v2}, Lcom/apple/mediaservices/amsuikit/ui/components/c;-><init>(ILoi/a;)V

    .line 7
    invoke-virtual {v0, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 8
    :cond_e
    move-object v5, v6

    check-cast v5, Loi/a;

    .line 9
    invoke-virtual {v0, v8}, Lz0/q;->Y(Z)V

    .line 10
    new-instance v6, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$2;

    invoke-direct {v6, v2}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$2;-><init>(Loi/a;)V

    const v8, 0x3dc1030e

    invoke-static {v8, v9, v6, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v6

    .line 11
    sget-object v8, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AppleDialogKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AppleDialogKt;

    invoke-virtual {v8}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AppleDialogKt;->getLambda$1871836810$AMSUIKit_release()Loi/p;

    move-result-object v8

    .line 12
    new-instance v10, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$3;

    invoke-direct {v10, v1}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$3;-><init>(Ljava/lang/String;)V

    const v11, -0x3f9cc97

    invoke-static {v11, v9, v10, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v10

    and-int/lit16 v3, v3, 0x380

    const v9, 0x1b0c30

    or-int v23, v3, v9

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object v9, v8

    const/4 v8, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const-wide/16 v14, 0x0

    const-wide/16 v16, 0x0

    const-wide/16 v18, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x3f90

    move-object/from16 v22, v0

    .line 13
    invoke-static/range {v5 .. v25}, Lw0/n;->a(Loi/a;LH0/h;LO0/i;Loi/p;Loi/p;LH0/h;LV0/f0;JJJJFLS1/H;Lz0/n;III)V

    goto :goto_6

    :goto_9
    invoke-virtual/range {v22 .. v22}, Lz0/q;->a0()Lz0/S0;

    move-result-object v7

    if-eqz v7, :cond_f

    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/a;

    const/4 v6, 0x1

    move/from16 v5, p5

    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/a;-><init>(Ljava/lang/Object;Loi/a;LO0/i;III)V

    .line 14
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    :cond_f
    return-void
.end method

.method private static final AppleDialog$lambda$1$lambda$0(Loi/a;)Lkotlin/Unit;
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

.method private static final AppleDialog$lambda$10$lambda$9(Ljava/util/List;Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;)Lkotlin/Unit;
    .locals 2

    .line 1
    const-string v0, "button"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p0, Ljava/lang/Iterable;

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    const/16 v1, 0xa

    .line 11
    .line 12
    invoke-static {p0, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lkotlin/Pair;

    .line 34
    .line 35
    invoke-virtual {v1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Lk0/e;

    .line 40
    .line 41
    invoke-virtual {v1}, Lk0/e;->b()Lk0/b;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iget-object v1, v1, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    sget-object p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;->Companion:Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;

    .line 56
    .line 57
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;->getIdentifier()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    invoke-virtual {p0, p2, p3, v0}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;->make(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Ljava/lang/String;Ljava/util/List;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0
.end method

.method private static final AppleDialog$lambda$12$lambda$11(Loi/l;)Lkotlin/Unit;
    .locals 10

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->userCancelled:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 8
    .line 9
    const/16 v8, 0x38

    .line 10
    .line 11
    const/4 v9, 0x0

    .line 12
    const-string v4, "user cancelled dialog"

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v7, 0x0

    .line 17
    invoke-direct/range {v1 .. v9}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method

.method private static final AppleDialog$lambda$13(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LS1/H;LO0/i;IILz0/n;I)Lkotlin/Unit;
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
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LS1/H;LO0/i;Lz0/n;II)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method private static final AppleDialog$lambda$2(Ljava/lang/String;Loi/a;LO0/i;IILz0/n;I)Lkotlin/Unit;
    .locals 6

    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    invoke-static {p3}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog(Ljava/lang/String;Loi/a;LO0/i;Lz0/n;II)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method private static final AppleDialog$lambda$3(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LO0/i;IILz0/n;I)Lkotlin/Unit;
    .locals 6

    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    invoke-static {p3}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LO0/i;Lz0/n;II)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method private static final AppleDialogPreview(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, 0x46510cb8

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v9

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/mediaservices/amskit/AMSKit;->Companion:Lcom/apple/mediaservices/amskit/AMSKit$Companion;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/AMSKit$Companion;->init()V

    .line 24
    .line 25
    .line 26
    new-instance v0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    const-string v1, "title"

    .line 31
    .line 32
    const-string v2, "message"

    .line 33
    .line 34
    const/16 v5, 0x8

    .line 35
    .line 36
    const/4 v6, 0x0

    .line 37
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    .line 38
    .line 39
    .line 40
    new-instance p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 41
    .line 42
    const-string v1, "ok"

    .line 43
    .line 44
    const-string v2, ""

    .line 45
    .line 46
    invoke-direct {p0, v1, v2}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v1, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 50
    .line 51
    const-string v3, "cancel"

    .line 52
    .line 53
    sget-object v4, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;->Cancel:Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;

    .line 54
    .line 55
    invoke-direct {v1, v3, v4, v2}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    filled-new-array {p0, v1}, [Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->setActions(Ljava/util/List;)V

    .line 67
    .line 68
    .line 69
    new-instance p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreview$1;

    .line 70
    .line 71
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreview$1;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;)V

    .line 72
    .line 73
    .line 74
    const v0, 0x7c7b7d74

    .line 75
    .line 76
    .line 77
    const/4 v1, 0x1

    .line 78
    invoke-static {v0, v1, p0, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    const/4 v7, 0x0

    .line 83
    const/4 v1, 0x0

    .line 84
    const/4 v2, 0x0

    .line 85
    const/4 v3, 0x0

    .line 86
    const/4 v4, 0x0

    .line 87
    const/4 v5, 0x0

    .line 88
    const/high16 v10, 0xc00000

    .line 89
    .line 90
    const/16 v11, 0x7f

    .line 91
    .line 92
    invoke-static/range {v1 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    .line 93
    .line 94
    .line 95
    :goto_1
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    if-eqz p0, :cond_2

    .line 100
    .line 101
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/g;

    .line 102
    .line 103
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsuikit/ui/components/g;-><init>(I)V

    .line 104
    .line 105
    .line 106
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 107
    .line 108
    :cond_2
    return-void
.end method

.method private static final AppleDialogPreview$lambda$18(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p0, p0, 0x1

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialogPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final AppleDialogPreviewTextFields(Lz0/n;I)V
    .locals 20

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    const v1, -0x480f6aee

    .line 4
    .line 5
    .line 6
    move-object/from16 v2, p0

    .line 7
    .line 8
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v10

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_1

    .line 25
    .line 26
    :cond_1
    :goto_0
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSKit;->Companion:Lcom/apple/mediaservices/amskit/AMSKit$Companion;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/AMSKit$Companion;->init()V

    .line 29
    .line 30
    .line 31
    new-instance v1, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 32
    .line 33
    new-instance v2, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;

    .line 34
    .line 35
    sget-object v3, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;->Email:Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    const-string v5, "email"

    .line 39
    .line 40
    const/4 v6, 0x0

    .line 41
    const-wide/16 v7, 0x1

    .line 42
    .line 43
    invoke-direct/range {v2 .. v8}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;ZLjava/lang/String;Ljava/lang/String;J)V

    .line 44
    .line 45
    .line 46
    new-instance v3, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;

    .line 47
    .line 48
    sget-object v12, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;->Alphanumeric:Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    const-string v6, "alphanumeric"

    .line 52
    .line 53
    const/4 v7, 0x0

    .line 54
    const-wide/16 v8, 0x2

    .line 55
    .line 56
    move-object v4, v12

    .line 57
    invoke-direct/range {v3 .. v9}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;ZLjava/lang/String;Ljava/lang/String;J)V

    .line 58
    .line 59
    .line 60
    new-instance v13, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;

    .line 61
    .line 62
    sget-object v14, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;->Numeric:Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;

    .line 63
    .line 64
    const/4 v15, 0x0

    .line 65
    const-string v16, "numeric"

    .line 66
    .line 67
    const/16 v17, 0x0

    .line 68
    .line 69
    const-wide/16 v18, 0x3

    .line 70
    .line 71
    invoke-direct/range {v13 .. v19}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;ZLjava/lang/String;Ljava/lang/String;J)V

    .line 72
    .line 73
    .line 74
    move-object v4, v13

    .line 75
    new-instance v11, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;

    .line 76
    .line 77
    const/4 v13, 0x0

    .line 78
    const-string v14, "prefilled value"

    .line 79
    .line 80
    const-string v15, "prefilled"

    .line 81
    .line 82
    const-wide/16 v16, 0x4

    .line 83
    .line 84
    invoke-direct/range {v11 .. v17}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;ZLjava/lang/String;Ljava/lang/String;J)V

    .line 85
    .line 86
    .line 87
    move-object v5, v11

    .line 88
    new-instance v11, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;

    .line 89
    .line 90
    const/4 v13, 0x1

    .line 91
    const-string v14, "secure"

    .line 92
    .line 93
    const/4 v15, 0x0

    .line 94
    const-wide/16 v16, 0x5

    .line 95
    .line 96
    invoke-direct/range {v11 .. v17}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;ZLjava/lang/String;Ljava/lang/String;J)V

    .line 97
    .line 98
    .line 99
    filled-new-array {v2, v3, v4, v5, v11}, [Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-static {v2}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    const-string v3, "message"

    .line 108
    .line 109
    const/4 v4, 0x0

    .line 110
    const-string v5, "title"

    .line 111
    .line 112
    invoke-direct {v1, v5, v3, v4, v2}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;Ljava/util/List;)V

    .line 113
    .line 114
    .line 115
    new-instance v2, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 116
    .line 117
    const-string v3, "ok"

    .line 118
    .line 119
    const-string v4, ""

    .line 120
    .line 121
    invoke-direct {v2, v3, v4}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    new-instance v3, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 125
    .line 126
    const-string v5, "cancel"

    .line 127
    .line 128
    sget-object v6, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;->Cancel:Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;

    .line 129
    .line 130
    invoke-direct {v3, v5, v6, v4}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    filled-new-array {v2, v3}, [Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-static {v2}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v1, v2}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->setActions(Ljava/util/List;)V

    .line 142
    .line 143
    .line 144
    const/4 v2, 0x0

    .line 145
    new-array v3, v2, [Ljava/lang/Object;

    .line 146
    .line 147
    const v4, 0x6e3c21fe

    .line 148
    .line 149
    .line 150
    invoke-virtual {v10, v4}, Lz0/q;->P(I)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 158
    .line 159
    if-ne v5, v6, :cond_2

    .line 160
    .line 161
    new-instance v5, LQa/a;

    .line 162
    .line 163
    const/4 v7, 0x4

    .line 164
    invoke-direct {v5, v7}, LQa/a;-><init>(I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v10, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    :cond_2
    check-cast v5, Loi/a;

    .line 171
    .line 172
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 173
    .line 174
    .line 175
    const/16 v7, 0x30

    .line 176
    .line 177
    invoke-static {v3, v5, v10, v7}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    check-cast v3, Lz0/t0;

    .line 182
    .line 183
    new-array v5, v2, [Ljava/lang/Object;

    .line 184
    .line 185
    invoke-virtual {v10, v4}, Lz0/q;->P(I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    if-ne v4, v6, :cond_3

    .line 193
    .line 194
    new-instance v4, LQa/b;

    .line 195
    .line 196
    const/4 v6, 0x5

    .line 197
    invoke-direct {v4, v6}, LQa/b;-><init>(I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v10, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    :cond_3
    check-cast v4, Loi/a;

    .line 204
    .line 205
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 206
    .line 207
    .line 208
    invoke-static {v5, v4, v10, v7}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    check-cast v2, Lz0/t0;

    .line 213
    .line 214
    new-instance v4, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreviewTextFields$1;

    .line 215
    .line 216
    invoke-direct {v4, v2, v1, v3}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreviewTextFields$1;-><init>(Lz0/t0;Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lz0/t0;)V

    .line 217
    .line 218
    .line 219
    const v1, 0x27c24ace

    .line 220
    .line 221
    .line 222
    const/4 v2, 0x1

    .line 223
    invoke-static {v1, v2, v4, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 224
    .line 225
    .line 226
    move-result-object v9

    .line 227
    const/4 v7, 0x0

    .line 228
    const/4 v8, 0x0

    .line 229
    const/4 v2, 0x0

    .line 230
    const/4 v3, 0x0

    .line 231
    const/4 v4, 0x0

    .line 232
    const/4 v5, 0x0

    .line 233
    const/4 v6, 0x0

    .line 234
    const/high16 v11, 0xc00000

    .line 235
    .line 236
    const/16 v12, 0x7f

    .line 237
    .line 238
    invoke-static/range {v2 .. v12}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    .line 239
    .line 240
    .line 241
    :goto_1
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    if-eqz v1, :cond_4

    .line 246
    .line 247
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/w;

    .line 248
    .line 249
    const/4 v3, 0x1

    .line 250
    invoke-direct {v2, v0, v3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/w;-><init>(II)V

    .line 251
    .line 252
    .line 253
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 254
    .line 255
    :cond_4
    return-void
.end method

.method private static final AppleDialogPreviewTextFields$lambda$20$lambda$19()Lz0/t0;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private static final AppleDialogPreviewTextFields$lambda$22$lambda$21()Lz0/t0;
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private static final AppleDialogPreviewTextFields$lambda$23(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p0, p0, 0x1

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialogPreviewTextFields(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final DialogActionButton(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;Lz0/n;I)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, -0x726fdf08

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v8

    .line 8
    and-int/lit8 p2, p3, 0x6

    .line 9
    .line 10
    if-nez p2, :cond_1

    .line 11
    .line 12
    invoke-virtual {v8, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    const/4 p2, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p2, 0x2

    .line 21
    :goto_0
    or-int/2addr p2, p3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p2, p3

    .line 24
    :goto_1
    and-int/lit8 v0, p3, 0x30

    .line 25
    .line 26
    const/16 v1, 0x20

    .line 27
    .line 28
    if-nez v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {v8, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    move v0, v1

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/16 v0, 0x10

    .line 39
    .line 40
    :goto_2
    or-int/2addr p2, v0

    .line 41
    :cond_3
    and-int/lit8 v0, p2, 0x13

    .line 42
    .line 43
    const/16 v2, 0x12

    .line 44
    .line 45
    if-ne v0, v2, :cond_5

    .line 46
    .line 47
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_4

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 55
    .line 56
    .line 57
    goto :goto_5

    .line 58
    :cond_5
    :goto_3
    if-nez p0, :cond_6

    .line 59
    .line 60
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    if-eqz p2, :cond_a

    .line 65
    .line 66
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/a;

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    invoke-direct {v0, p3, v1, p0, p1}, Lcom/apple/mediaservices/amsuikit/ui/components/a;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 73
    .line 74
    return-void

    .line 75
    :cond_6
    const v0, 0x4c5de2

    .line 76
    .line 77
    .line 78
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 79
    .line 80
    .line 81
    and-int/lit8 p2, p2, 0x70

    .line 82
    .line 83
    const/4 v0, 0x0

    .line 84
    const/4 v2, 0x1

    .line 85
    if-ne p2, v1, :cond_7

    .line 86
    .line 87
    move p2, v2

    .line 88
    goto :goto_4

    .line 89
    :cond_7
    move p2, v0

    .line 90
    :goto_4
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    if-nez p2, :cond_8

    .line 95
    .line 96
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 97
    .line 98
    if-ne v1, p2, :cond_9

    .line 99
    .line 100
    :cond_8
    new-instance v1, LVb/A;

    .line 101
    .line 102
    const/4 p2, 0x1

    .line 103
    invoke-direct {v1, p2, p1}, LVb/A;-><init>(ILoi/a;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v8, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    :cond_9
    check-cast v1, Loi/a;

    .line 110
    .line 111
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 112
    .line 113
    .line 114
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 115
    .line 116
    const-string v0, "apple-dialog-button"

    .line 117
    .line 118
    invoke-static {p2, v0}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$DialogActionButton$3;

    .line 123
    .line 124
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$DialogActionButton$3;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;)V

    .line 125
    .line 126
    .line 127
    const v3, -0x74952c4b

    .line 128
    .line 129
    .line 130
    invoke-static {v3, v2, v0, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    const/4 v5, 0x0

    .line 135
    const/4 v6, 0x0

    .line 136
    const/4 v3, 0x0

    .line 137
    const/4 v4, 0x0

    .line 138
    const v9, 0x30000030

    .line 139
    .line 140
    .line 141
    const/16 v10, 0x1fc

    .line 142
    .line 143
    move-object v2, p2

    .line 144
    invoke-static/range {v1 .. v10}, Lw0/L;->c(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LS/T0;Loi/q;Lz0/n;II)V

    .line 145
    .line 146
    .line 147
    :goto_5
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    if-eqz p2, :cond_a

    .line 152
    .line 153
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/d;

    .line 154
    .line 155
    invoke-direct {v0, p0, p1, p3}, Lcom/apple/mediaservices/amsuikit/ui/components/d;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;I)V

    .line 156
    .line 157
    .line 158
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 159
    .line 160
    :cond_a
    return-void
.end method

.method private static final DialogActionButton$lambda$14(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p3, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->DialogActionButton(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final DialogActionButton$lambda$16$lambda$15(Loi/a;)Lkotlin/Unit;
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

.method private static final DialogActionButton$lambda$17(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p3, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->DialogActionButton(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LO0/i;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog$lambda$3(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LO0/i;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$DialogActionButton(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;Lz0/n;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->DialogActionButton(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;Lz0/n;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Ljava/util/List;Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog$lambda$10$lambda$9(Ljava/util/List;Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c()Lz0/t0;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialogPreviewTextFields$lambda$22$lambda$21()Lz0/t0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic d(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->DialogActionButton$lambda$17(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialogPreview$lambda$18(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f()Lz0/t0;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialogPreviewTextFields$lambda$20$lambda$19()Lz0/t0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic g(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->DialogActionButton$lambda$14(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Loi/l;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog$lambda$12$lambda$11(Loi/l;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Ljava/lang/String;Loi/a;LO0/i;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog$lambda$2(Ljava/lang/String;Loi/a;LO0/i;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog$lambda$1$lambda$0(Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->DialogActionButton$lambda$16$lambda$15(Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialogPreviewTextFields$lambda$23(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LS1/H;LO0/i;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog$lambda$13(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LS1/H;LO0/i;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
