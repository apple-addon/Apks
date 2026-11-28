.class public final Lcom/apple/android/music/library3/librarypin/k;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p0, v0, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq p0, v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq p0, v1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    if-eq p0, v1, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x5

    .line 18
    if-eq p0, v1, :cond_0

    .line 19
    .line 20
    const/16 v1, 0x24

    .line 21
    .line 22
    if-eq p0, v1, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    return p0

    .line 26
    :cond_0
    return v0
.end method

.method public static final b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/common/t0;Loi/a;Loi/l;Loi/l;LN8/q;Lz0/n;)Lcom/apple/android/music/ui/modal/O0;
    .locals 44

    move-object/from16 v2, p0

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    const/4 v8, 0x1

    const-string v9, "libraryViewModel"

    invoke-static {v0, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "onDismissModalBottomSheet"

    invoke-static {v3, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "onUnpinItem"

    invoke-static {v4, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "onShowSubMenu"

    invoke-static {v5, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "metricProvider"

    invoke-static {v6, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v9, 0x756afe25

    invoke-interface {v7, v9}, Lz0/n;->P(I)V

    const v9, -0x2dab2590

    .line 1
    invoke-interface {v7, v9}, Lz0/n;->P(I)V

    .line 2
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v9

    .line 3
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    const/4 v11, 0x0

    if-ne v9, v10, :cond_1

    .line 4
    const-class v9, Lcom/apple/android/music/library3/librarypin/j;

    invoke-virtual {v9}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    move-result-object v9

    if-eqz v9, :cond_0

    invoke-virtual {v9}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v9

    goto :goto_0

    :cond_0
    move-object v9, v11

    .line 5
    :goto_0
    invoke-interface {v7, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 6
    :cond_1
    check-cast v9, Ljava/lang/String;

    invoke-interface {v7}, Lz0/n;->J()V

    .line 7
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 8
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    const v12, -0x32347189

    .line 9
    invoke-interface {v7, v12}, Lz0/n;->P(I)V

    .line 10
    sget-object v12, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 11
    invoke-interface {v7, v12}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v13

    .line 12
    check-cast v13, Landroid/content/Context;

    .line 13
    sget-object v14, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 14
    invoke-interface {v7, v14}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v14

    .line 15
    check-cast v14, Landroid/view/View;

    .line 16
    invoke-static {v2, v11, v8, v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v15

    .line 17
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/k;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v16

    .line 18
    sget v11, Lcom/apple/android/music/library3/librarypin/l;->b:F

    .line 19
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 20
    invoke-static {v8, v11}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v0

    .line 21
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    move-result v2

    const/4 v5, 0x0

    .line 22
    invoke-static {v0, v2, v5}, LS/J0;->a(LO0/i;FZ)LO0/i;

    move-result-object v0

    .line 23
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v2

    const/4 v5, 0x6

    if-ne v2, v5, :cond_2

    sget-object v2, La0/h;->a:La0/g;

    .line 24
    new-instance v2, La0/e;

    const/16 v5, 0x32

    int-to-float v5, v5

    invoke-direct {v2, v5}, La0/e;-><init>(F)V

    .line 25
    new-instance v5, La0/g;

    .line 26
    invoke-direct {v5, v2, v2, v2, v2}, La0/a;-><init>(La0/b;La0/b;La0/b;La0/b;)V

    const/4 v2, 0x1

    goto :goto_1

    :cond_2
    const/4 v2, 0x1

    int-to-float v5, v2

    .line 27
    invoke-static {v5}, La0/h;->a(F)La0/g;

    move-result-object v5

    .line 28
    :goto_1
    invoke-static {v0, v5}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    move-result-object v0

    .line 29
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v5

    const/4 v2, 0x2

    if-ne v5, v2, :cond_3

    .line 30
    sget-object v5, Lj7/a;->BOUNDED_BOX:Lj7/a;

    invoke-virtual {v5}, Lj7/a;->a()Ljava/lang/String;

    move-result-object v5

    :goto_2
    move-object/from16 v27, v0

    goto :goto_3

    .line 31
    :cond_3
    sget-object v5, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    invoke-virtual {v5}, Lj7/a;->a()Ljava/lang/String;

    move-result-object v5

    goto :goto_2

    .line 32
    :goto_3
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v0

    if-ne v0, v2, :cond_4

    .line 33
    sget-object v0, Lm1/k$a;->a:Lm1/k$a$a;

    :goto_4
    move-object/from16 v18, v8

    move v8, v11

    goto :goto_5

    .line 34
    :cond_4
    sget-object v0, Lm1/k$a;->b:Lm1/k$a$e;

    goto :goto_4

    .line 35
    :goto_5
    invoke-static/range {p0 .. p0}, Lcom/apple/android/music/library3/librarypin/k;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v11

    const v2, -0xfc63a86

    .line 36
    invoke-interface {v7, v2}, Lz0/n;->P(I)V

    invoke-interface {v7, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v2

    invoke-interface {v7, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v19

    or-int v2, v2, v19

    invoke-interface {v7, v15}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v19

    or-int v2, v2, v19

    invoke-interface {v7, v14}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v19

    or-int v2, v2, v19

    move-object/from16 v29, v0

    .line 37
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    if-nez v2, :cond_5

    if-ne v0, v10, :cond_6

    .line 38
    :cond_5
    new-instance v0, Lcom/apple/android/music/library3/librarypin/i;

    invoke-direct {v0, v3, v1, v15, v14}, Lcom/apple/android/music/library3/librarypin/i;-><init>(Loi/a;Lcom/apple/android/music/common/t0;Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;)V

    .line 39
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 40
    :cond_6
    move-object/from16 v22, v0

    check-cast v22, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    const/16 v20, 0x0

    const/16 v23, 0xf

    const/16 v19, 0x0

    const/16 v21, 0x0

    invoke-static/range {v18 .. v23}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    move-result-object v0

    .line 41
    new-instance v31, Lcom/apple/android/music/ui/modal/X;

    move-object v2, v10

    const/4 v10, 0x0

    move-object/from16 v19, v15

    const v15, 0x27f37

    const/4 v1, 0x0

    move-object/from16 v20, v2

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object/from16 v21, v9

    move-object v9, v5

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    move-object/from16 v39, v12

    move-object/from16 v40, v13

    move-object/from16 v41, v14

    move-object/from16 v42, v19

    move-object/from16 v37, v20

    move-object/from16 v38, v21

    move-object/from16 v4, v27

    move-object/from16 v13, v29

    move-object/from16 v14, p0

    move-object v12, v0

    move-object/from16 v0, v31

    invoke-direct/range {v0 .. v15}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    const v0, -0xfc617ff

    move-object/from16 v7, p7

    .line 42
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    move-object/from16 v6, p3

    invoke-interface {v7, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v8, v42

    invoke-interface {v7, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v13, v40

    invoke-interface {v7, v13}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v9, v41

    invoke-interface {v7, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    .line 43
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v10, v37

    if-nez v0, :cond_7

    if-ne v1, v10, :cond_8

    .line 44
    :cond_7
    new-instance v1, Lcom/apple/android/music/library3/P;

    invoke-direct {v1, v6, v8, v13, v9}, Lcom/apple/android/music/library3/P;-><init>(Loi/a;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Landroid/view/View;)V

    .line 45
    invoke-interface {v7, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 46
    :cond_8
    move-object v4, v1

    check-cast v4, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    const/4 v2, 0x0

    const/16 v5, 0xe

    const/4 v3, 0x0

    move/from16 v1, v16

    move-object/from16 v0, v18

    invoke-static/range {v0 .. v5}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    move-result-object v20

    move-object v11, v0

    .line 47
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    move-result-object v21

    .line 48
    sget-object v12, LRb/n;->e:Lz0/E1;

    .line 49
    invoke-interface {v7, v12}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    .line 50
    check-cast v0, Lbc/g;

    .line 51
    iget-object v0, v0, Lbc/g;->t:Lg8/a;

    .line 52
    invoke-virtual {v0, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v24

    if-eqz v1, :cond_9

    const v0, -0xfc5e1aa

    .line 53
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    const v0, 0x7f060081

    :goto_6
    invoke-static {v7, v0}, Lu1/a;->a(Lz0/n;I)J

    move-result-wide v0

    invoke-interface {v7}, Lz0/n;->J()V

    move-wide/from16 v22, v0

    goto :goto_7

    :cond_9
    const v0, -0xfc5dc4e

    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    const v0, 0x7f06042c

    goto :goto_6

    .line 54
    :goto_7
    new-instance v34, Lcom/apple/android/music/ui/modal/c0;

    const/16 v25, 0x1

    const/16 v26, 0x50

    move-object/from16 v19, v34

    invoke-direct/range {v19 .. v26}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    .line 55
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v17

    .line 56
    sget-object v13, LRb/n;->d:Lz0/E1;

    .line 57
    invoke-interface {v7, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    .line 58
    check-cast v0, Lbc/a;

    .line 59
    iget-wide v0, v0, Lbc/a;->z:J

    .line 60
    invoke-interface {v7, v12}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 61
    check-cast v2, Lbc/g;

    .line 62
    iget-object v2, v2, Lbc/g;->m:Lg8/a;

    .line 63
    invoke-virtual {v2, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v20

    .line 64
    new-instance v15, Lcom/apple/android/music/ui/modal/c0;

    const/16 v16, 0x0

    const/16 v22, 0x51

    const/16 v21, 0x2

    move-wide/from16 v18, v0

    invoke-direct/range {v15 .. v22}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    const v0, -0xfc5aff5

    .line 65
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    invoke-interface {v7, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v1, p2

    invoke-interface {v7, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-interface {v7, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-interface {v7, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    .line 66
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_b

    if-ne v2, v10, :cond_a

    goto :goto_8

    :cond_a
    move-object v3, v6

    goto :goto_9

    .line 67
    :cond_b
    :goto_8
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/q1;

    const/4 v5, 0x1

    move-object v2, v1

    move-object v1, v6

    move-object v3, v8

    move-object v4, v9

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/fragment/q1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object v3, v1

    .line 68
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    move-object v2, v0

    .line 69
    :goto_9
    move-object/from16 v35, v2

    check-cast v35, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    .line 70
    new-instance v30, Lcom/apple/android/music/ui/modal/b1;

    const/16 v36, 0x4

    const/16 v33, 0x0

    move-object/from16 v32, v15

    invoke-direct/range {v30 .. v36}, Lcom/apple/android/music/ui/modal/b1;-><init>(Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    move-object/from16 v8, v30

    invoke-interface {v7}, Lz0/n;->J()V

    const v0, -0x567c5ceb

    .line 71
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 72
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const v1, 0x6158bc7b

    invoke-interface {v7, v1}, Lz0/n;->P(I)V

    invoke-interface {v7, v14}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v1

    .line 73
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_c

    if-ne v2, v10, :cond_d

    .line 74
    :cond_c
    new-instance v2, LE5/a;

    const/4 v1, 0x5

    invoke-direct {v2, v14, v1}, LE5/a;-><init>(Ljava/lang/Object;I)V

    .line 75
    invoke-interface {v7, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 76
    :cond_d
    check-cast v2, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    const/4 v1, 0x0

    invoke-static {v0, v2, v7, v1}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Lz0/r0;

    .line 77
    new-instance v15, Lcom/apple/android/music/ui/modal/Z;

    .line 78
    new-instance v16, Lcom/apple/android/music/ui/modal/X;

    const v9, 0x7f0804d2

    .line 79
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v17

    .line 80
    invoke-static {v7}, LE0/x;->m(Lz0/n;)Lbc/a;

    move-result-object v0

    .line 81
    iget-wide v0, v0, Lbc/a;->z:J

    .line 82
    sget v25, Lcom/apple/android/music/ui/modal/H;->g:F

    const/16 v28, 0x0

    const v31, 0xfffce

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v24, 0x0

    move/from16 v23, v25

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    move-wide/from16 v21, v0

    .line 83
    invoke-direct/range {v16 .. v31}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    move/from16 v25, v23

    .line 84
    new-instance v17, Lcom/apple/android/music/ui/modal/c0;

    .line 85
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 86
    invoke-interface {v7, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    .line 87
    check-cast v0, Lbc/l;

    .line 88
    iget v0, v0, Lbc/l;->g:F

    const/4 v1, 0x0

    const/4 v2, 0x2

    .line 89
    invoke-static {v11, v0, v1, v2}, LS/O0;->h(LO0/i;FFI)LO0/i;

    move-result-object v0

    const/4 v1, 0x3

    const/4 v2, 0x0

    .line 90
    invoke-static {v0, v2, v1}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    move-result-object v18

    const v0, 0x7f1405fe

    .line 91
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v19

    .line 92
    invoke-static {v7}, LE0/x;->m(Lz0/n;)Lbc/a;

    move-result-object v4

    move/from16 v34, v9

    move-object/from16 v37, v10

    .line 93
    iget-wide v9, v4, Lbc/a;->b:J

    .line 94
    invoke-static {v7}, LE0/x;->n(Lz0/n;)Lbc/g;

    move-result-object v4

    .line 95
    iget-object v4, v4, Lbc/g;->l:Lg8/a;

    .line 96
    invoke-virtual {v4, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v22

    const/16 v23, 0x0

    const/16 v24, 0x70

    move-wide/from16 v20, v9

    .line 97
    invoke-direct/range {v17 .. v24}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    const/16 v20, 0x0

    move-object/from16 v18, v17

    move-object/from16 v17, v16

    .line 98
    const-string v16, "actions_title"

    const/16 v19, 0x0

    invoke-direct/range {v15 .. v20}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    .line 99
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 100
    new-instance v18, Lcom/apple/android/music/ui/modal/X;

    .line 101
    invoke-static/range {v34 .. v34}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    .line 102
    invoke-static {v7}, LE0/x;->m(Lz0/n;)Lbc/a;

    move-result-object v4

    .line 103
    iget-wide v0, v4, Lbc/a;->z:J

    const/16 v30, 0x0

    const v33, 0xfffce

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    move-wide/from16 v23, v0

    .line 104
    invoke-direct/range {v18 .. v33}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 105
    new-instance v26, Lcom/apple/android/music/ui/modal/c0;

    const/4 v10, 0x3

    .line 106
    invoke-static {v11, v2, v10}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    move-result-object v27

    const v0, 0x1b072a35

    .line 107
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    const v0, 0x7f70f507

    .line 108
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 109
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v37

    if-ne v0, v1, :cond_f

    .line 110
    const-class v0, Lcom/apple/android/music/library3/librarypin/o;

    invoke-virtual {v0}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    move-result-object v0

    if-eqz v0, :cond_e

    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v0

    goto :goto_a

    :cond_e
    move-object v0, v2

    .line 111
    :goto_a
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 112
    :cond_f
    check-cast v0, Ljava/lang/String;

    invoke-interface {v7}, Lz0/n;->J()V

    .line 113
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 114
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v0

    const/16 v4, 0x24

    if-eq v0, v4, :cond_10

    packed-switch v0, :pswitch_data_0

    const v0, 0x6ebaf3af

    .line 115
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    invoke-interface {v7}, Lz0/n;->J()V

    .line 116
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 117
    invoke-interface {v7}, Lz0/n;->J()V

    move-object/from16 v28, v2

    goto :goto_c

    :pswitch_0
    const v0, 0x6eb543c6

    .line 118
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    const v0, 0x7f140602

    .line 119
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v7}, Lz0/n;->J()V

    invoke-interface {v7}, Lz0/n;->J()V

    :goto_b
    move-object/from16 v28, v0

    goto :goto_c

    :pswitch_1
    const v0, 0x6eb36f24

    .line 120
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    const v0, 0x7f140604

    .line 121
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v7}, Lz0/n;->J()V

    invoke-interface {v7}, Lz0/n;->J()V

    goto :goto_b

    :pswitch_2
    const v0, 0x6eb19dc7

    .line 122
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    const v0, 0x7f140601

    .line 123
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v7}, Lz0/n;->J()V

    invoke-interface {v7}, Lz0/n;->J()V

    goto :goto_b

    :pswitch_3
    const v0, 0x6eb93f81

    .line 124
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    const v0, 0x7f140603

    .line 125
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v7}, Lz0/n;->J()V

    invoke-interface {v7}, Lz0/n;->J()V

    goto :goto_b

    :cond_10
    :pswitch_4
    const v0, 0x6eb77d28

    .line 126
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    const v0, 0x7f140605

    .line 127
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v7}, Lz0/n;->J()V

    invoke-interface {v7}, Lz0/n;->J()V

    goto :goto_b

    .line 128
    :goto_c
    invoke-static {v7}, LE0/x;->n(Lz0/n;)Lbc/g;

    move-result-object v0

    .line 129
    iget-object v0, v0, Lbc/g;->l:Lg8/a;

    .line 130
    invoke-virtual {v0, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v31

    const-wide/16 v29, 0x0

    const/16 v33, 0x74

    const/16 v32, 0x0

    .line 131
    invoke-direct/range {v26 .. v33}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    const v0, 0x6159856c

    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    invoke-interface {v7, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v2, p1

    invoke-interface {v7, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v19

    or-int v0, v0, v19

    invoke-interface {v7, v14}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v19

    or-int v0, v0, v19

    invoke-interface {v7, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v19

    or-int v0, v0, v19

    move-object/from16 v4, p6

    invoke-interface {v7, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v20

    or-int v0, v0, v20

    .line 132
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_12

    if-ne v10, v1, :cond_11

    goto :goto_d

    :cond_11
    move-object v0, v10

    const/4 v6, 0x3

    move-object v10, v1

    move-object v1, v2

    move-object v2, v14

    const/4 v14, 0x0

    goto :goto_e

    .line 133
    :cond_12
    :goto_d
    new-instance v0, Lcom/apple/android/music/library3/librarypin/f;

    move-object v10, v1

    move-object v1, v2

    move-object v2, v14

    const/4 v6, 0x3

    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library3/librarypin/f;-><init>(Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;LN8/q;Lz0/r0;)V

    .line 134
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 135
    :goto_e
    move-object/from16 v20, v0

    check-cast v20, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    .line 136
    new-instance v16, Lcom/apple/android/music/ui/modal/Z;

    const-string v17, "go_to_entity_page_action"

    const/16 v21, 0x3

    move-object/from16 v19, v26

    invoke-direct/range {v16 .. v21}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    move-object/from16 v0, v16

    .line 137
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 138
    new-instance v18, Lcom/apple/android/music/ui/modal/X;

    .line 139
    invoke-static/range {v34 .. v34}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    .line 140
    invoke-static {v7}, LE0/x;->m(Lz0/n;)Lbc/a;

    move-result-object v0

    .line 141
    iget-wide v6, v0, Lbc/a;->z:J

    const/16 v30, 0x0

    const v33, 0xfffce

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    move-wide/from16 v23, v6

    .line 142
    invoke-direct/range {v18 .. v33}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 143
    new-instance v26, Lcom/apple/android/music/ui/modal/c0;

    const/4 v6, 0x3

    .line 144
    invoke-static {v11, v14, v6}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    move-result-object v27

    const v0, 0x7f1407d1

    move-object/from16 v7, p7

    .line 145
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v28

    .line 146
    invoke-static {v7}, LE0/x;->n(Lz0/n;)Lbc/g;

    move-result-object v0

    .line 147
    iget-object v0, v0, Lbc/g;->l:Lg8/a;

    .line 148
    invoke-virtual {v0, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v31

    const-wide/16 v29, 0x0

    const/16 v33, 0x74

    const/16 v32, 0x0

    .line 149
    invoke-direct/range {v26 .. v33}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    const v0, 0x615a4ef8

    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    invoke-interface {v7, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    invoke-interface {v7, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v0, v6

    invoke-interface {v7, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v0, v6

    invoke-interface {v7, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v0, v6

    invoke-interface {v7, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v0, v6

    .line 150
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_13

    if-ne v6, v10, :cond_14

    .line 151
    :cond_13
    new-instance v0, Lcom/apple/android/music/library3/librarypin/g;

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library3/librarypin/g;-><init>(Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;LN8/q;Lz0/r0;)V

    .line 152
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    move-object v6, v0

    .line 153
    :cond_14
    move-object/from16 v20, v6

    check-cast v20, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    .line 154
    new-instance v16, Lcom/apple/android/music/ui/modal/Z;

    const-string v17, "play_action"

    const/16 v21, 0x1

    move-object/from16 v19, v26

    invoke-direct/range {v16 .. v21}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    move-object/from16 v0, v16

    .line 155
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 156
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v0

    if-eqz v0, :cond_17

    .line 157
    new-instance v18, Lcom/apple/android/music/ui/modal/X;

    .line 158
    invoke-static/range {v34 .. v34}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    .line 159
    invoke-static {v7}, LE0/x;->m(Lz0/n;)Lbc/a;

    move-result-object v0

    move-object v6, v15

    .line 160
    iget-wide v14, v0, Lbc/a;->z:J

    const/16 v30, 0x0

    const v33, 0xfffce

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    move-wide/from16 v23, v14

    .line 161
    invoke-direct/range {v18 .. v33}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 162
    new-instance v26, Lcom/apple/android/music/ui/modal/c0;

    const/4 v0, 0x3

    const/4 v14, 0x0

    .line 163
    invoke-static {v11, v14, v0}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    move-result-object v27

    const v0, 0x7f140a0e

    .line 164
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v28

    .line 165
    invoke-static {v7}, LE0/x;->n(Lz0/n;)Lbc/g;

    move-result-object v0

    .line 166
    iget-object v0, v0, Lbc/g;->l:Lg8/a;

    .line 167
    invoke-virtual {v0, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v31

    const-wide/16 v29, 0x0

    const/16 v33, 0x74

    const/16 v32, 0x0

    .line 168
    invoke-direct/range {v26 .. v33}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    const v0, 0x615b17e7

    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    invoke-interface {v7, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    invoke-interface {v7, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v0, v14

    invoke-interface {v7, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v0, v14

    invoke-interface {v7, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v0, v14

    invoke-interface {v7, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v0, v14

    .line 169
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v14

    if-nez v0, :cond_16

    if-ne v14, v10, :cond_15

    goto :goto_f

    :cond_15
    move-object v0, v14

    move-object v14, v4

    goto :goto_10

    .line 170
    :cond_16
    :goto_f
    new-instance v0, Lcom/apple/android/music/library3/librarypin/h;

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library3/librarypin/h;-><init>(Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;LN8/q;Lz0/r0;)V

    move-object v14, v4

    .line 171
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 172
    :goto_10
    move-object/from16 v20, v0

    check-cast v20, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    .line 173
    new-instance v16, Lcom/apple/android/music/ui/modal/Z;

    const-string v17, "shuffle_action"

    const/16 v21, 0x2

    move-object/from16 v19, v26

    invoke-direct/range {v16 .. v21}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    move-object/from16 v0, v16

    .line 174
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_11

    :cond_17
    move-object v14, v4

    move-object v6, v15

    .line 175
    :goto_11
    new-instance v0, Lcom/apple/android/music/ui/modal/K;

    .line 176
    invoke-interface {v5}, Lz0/r0;->p()I

    move-result v1

    move-object v15, v6

    const/4 v4, 0x1

    .line 177
    invoke-direct {v0, v9, v4, v1, v15}, Lcom/apple/android/music/ui/modal/K;-><init>(Ljava/util/ArrayList;ZILcom/apple/android/music/ui/modal/Z;)V

    filled-new-array {v0}, [Lcom/apple/android/music/ui/modal/K;

    move-result-object v0

    .line 178
    invoke-static {v0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-interface {v7}, Lz0/n;->J()V

    .line 179
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 180
    new-instance v17, Lcom/apple/android/music/ui/modal/X;

    const v1, 0x7f080331

    .line 181
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    .line 182
    invoke-static {v7}, LE0/x;->m(Lz0/n;)Lbc/a;

    move-result-object v1

    .line 183
    iget-wide v4, v1, Lbc/a;->z:J

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const v33, 0xfffce

    move-wide/from16 v23, v4

    move-object/from16 v18, v17

    .line 184
    invoke-direct/range {v18 .. v33}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 185
    new-instance v26, Lcom/apple/android/music/ui/modal/c0;

    const/4 v1, 0x0

    const/4 v4, 0x3

    .line 186
    invoke-static {v11, v1, v4}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    move-result-object v27

    const v1, 0x7f1405fe

    .line 187
    invoke-static {v7, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v28

    .line 188
    invoke-static {v7}, LE0/x;->n(Lz0/n;)Lbc/g;

    move-result-object v1

    .line 189
    iget-object v1, v1, Lbc/g;->l:Lg8/a;

    .line 190
    invoke-virtual {v1, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v31

    const-wide/16 v29, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x74

    .line 191
    invoke-direct/range {v26 .. v33}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    const v1, -0x2daa6382

    invoke-interface {v7, v1}, Lz0/n;->P(I)V

    invoke-interface {v7, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v1

    invoke-interface {v7, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v1, v4

    move-object/from16 v5, p5

    invoke-interface {v7, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v1, v4

    .line 192
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_18

    if-ne v4, v10, :cond_19

    .line 193
    :cond_18
    new-instance v4, LSb/v4;

    const/4 v1, 0x1

    invoke-direct {v4, v0, v8, v5, v1}, LSb/v4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 194
    invoke-interface {v7, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 195
    :cond_19
    move-object/from16 v19, v4

    check-cast v19, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    .line 196
    new-instance v15, Lcom/apple/android/music/ui/modal/Z;

    const/16 v20, 0x0

    .line 197
    const-string v16, "pin_actions_main_item"

    move-object/from16 v18, v26

    invoke-direct/range {v15 .. v20}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    .line 198
    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 199
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    move-result-object v4

    const v0, 0x7f07677b

    .line 200
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    move-object/from16 v9, v39

    .line 201
    invoke-interface {v7, v9}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    .line 202
    check-cast v0, Landroid/content/Context;

    .line 203
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 204
    new-instance v18, Lcom/apple/android/music/ui/modal/X;

    const v1, 0x7f08033a

    .line 205
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    .line 206
    invoke-interface {v7, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v1

    .line 207
    check-cast v1, Lbc/a;

    move-object/from16 v36, v6

    .line 208
    iget-wide v5, v1, Lbc/a;->z:J

    const/16 v30, 0x0

    const v33, 0xfffce

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    move-wide/from16 v23, v5

    .line 209
    invoke-direct/range {v18 .. v33}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 210
    new-instance v26, Lcom/apple/android/music/ui/modal/c0;

    const/4 v1, 0x0

    const/4 v6, 0x3

    .line 211
    invoke-static {v11, v1, v6}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    move-result-object v27

    const v1, 0x7f140606

    .line 212
    invoke-static {v7, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v28

    .line 213
    invoke-interface {v7, v12}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v1

    .line 214
    check-cast v1, Lbc/g;

    .line 215
    iget-object v1, v1, Lbc/g;->l:Lg8/a;

    .line 216
    invoke-virtual {v1, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v31

    const-wide/16 v29, 0x0

    const/16 v33, 0x74

    const/16 v32, 0x0

    .line 217
    invoke-direct/range {v26 .. v33}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    const v1, 0x3fa1e6ec

    invoke-interface {v7, v1}, Lz0/n;->P(I)V

    invoke-interface {v7, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v1

    invoke-interface {v7, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v1, v5

    invoke-interface {v7, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v1, v5

    invoke-interface {v7, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v1, v5

    move-object/from16 v5, p2

    invoke-interface {v7, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v1, v6

    .line 218
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez v1, :cond_1a

    if-ne v6, v10, :cond_1b

    :cond_1a
    move-object v3, v0

    goto :goto_12

    :cond_1b
    move-object v1, v0

    goto :goto_13

    .line 219
    :goto_12
    new-instance v0, Lcom/apple/android/music/library3/librarypin/a;

    move-object/from16 v1, p3

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library3/librarypin/a;-><init>(Loi/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/content/Context;Lcom/apple/android/music/library/model/LibraryState;Lcom/apple/android/music/common/t0;)V

    move-object/from16 v43, v3

    move-object v3, v1

    move-object/from16 v1, v43

    .line 220
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    move-object v6, v0

    .line 221
    :goto_13
    move-object/from16 v20, v6

    check-cast v20, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    .line 222
    new-instance v16, Lcom/apple/android/music/ui/modal/Z;

    const/16 v21, 0x0

    .line 223
    const-string v17, "play_item_id"

    move-object/from16 v19, v26

    invoke-direct/range {v16 .. v21}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    move-object/from16 v0, v16

    .line 224
    invoke-virtual {v15, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 225
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v0

    if-eqz v0, :cond_1e

    .line 226
    new-instance v18, Lcom/apple/android/music/ui/modal/X;

    const v0, 0x7f080342

    .line 227
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    .line 228
    invoke-interface {v7, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    .line 229
    check-cast v0, Lbc/a;

    .line 230
    iget-wide v5, v0, Lbc/a;->z:J

    const/16 v30, 0x0

    const v33, 0xfffce

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    move-wide/from16 v23, v5

    .line 231
    invoke-direct/range {v18 .. v33}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 232
    new-instance v26, Lcom/apple/android/music/ui/modal/c0;

    const/4 v0, 0x0

    const/4 v6, 0x3

    .line 233
    invoke-static {v11, v0, v6}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    move-result-object v27

    const v0, 0x7f140608

    .line 234
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v28

    .line 235
    invoke-interface {v7, v12}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    .line 236
    check-cast v0, Lbc/g;

    .line 237
    iget-object v0, v0, Lbc/g;->l:Lg8/a;

    .line 238
    invoke-virtual {v0, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v31

    const-wide/16 v29, 0x0

    const/16 v33, 0x74

    const/16 v32, 0x0

    .line 239
    invoke-direct/range {v26 .. v33}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    const v0, 0x3fa276dc

    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    invoke-interface {v7, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    invoke-interface {v7, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-interface {v7, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-interface {v7, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    .line 240
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_1c

    if-ne v5, v10, :cond_1d

    .line 241
    :cond_1c
    new-instance v5, Lcom/apple/android/music/library3/librarypin/b;

    invoke-direct {v5, v3, v2, v1, v4}, Lcom/apple/android/music/library3/librarypin/b;-><init>(Loi/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/content/Context;Lcom/apple/android/music/library/model/LibraryState;)V

    .line 242
    invoke-interface {v7, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 243
    :cond_1d
    move-object/from16 v20, v5

    check-cast v20, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    .line 244
    new-instance v16, Lcom/apple/android/music/ui/modal/Z;

    const/16 v21, 0x0

    .line 245
    const-string v17, "shuffle_item_id"

    move-object/from16 v19, v26

    invoke-direct/range {v16 .. v21}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    move-object/from16 v0, v16

    .line 246
    invoke-virtual {v15, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 247
    :cond_1e
    new-instance v6, Lcom/apple/android/music/ui/modal/K;

    const/16 v0, 0xe

    invoke-direct {v6, v0, v15}, Lcom/apple/android/music/ui/modal/K;-><init>(ILjava/util/ArrayList;)V

    invoke-interface {v7}, Lz0/n;->J()V

    .line 248
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    move-result-object v1

    const v4, 0x798c60ee

    .line 249
    invoke-interface {v7, v4}, Lz0/n;->P(I)V

    .line 250
    invoke-interface {v7, v9}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v4

    .line 251
    check-cast v4, Landroid/content/Context;

    .line 252
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 253
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v5

    const/4 v15, 0x6

    if-eq v5, v15, :cond_23

    .line 254
    new-instance v18, Lcom/apple/android/music/ui/modal/X;

    .line 255
    invoke-static/range {v34 .. v34}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    .line 256
    invoke-interface {v7, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v5

    .line 257
    check-cast v5, Lbc/a;

    move-object/from16 p1, v1

    .line 258
    iget-wide v0, v5, Lbc/a;->z:J

    .line 259
    sget v5, Lcom/apple/android/music/ui/modal/H;->a:F

    const/16 v30, 0x0

    const v33, 0xfffce

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    move-wide/from16 v23, v0

    .line 260
    invoke-direct/range {v18 .. v33}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 261
    new-instance v26, Lcom/apple/android/music/ui/modal/c0;

    const/4 v0, 0x3

    const/4 v1, 0x0

    .line 262
    invoke-static {v11, v1, v0}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    move-result-object v27

    const v0, 0x7f1407d8

    .line 263
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v28

    .line 264
    invoke-interface {v7, v12}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    .line 265
    check-cast v0, Lbc/g;

    .line 266
    iget-object v0, v0, Lbc/g;->l:Lg8/a;

    .line 267
    invoke-virtual {v0, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v31

    const-wide/16 v29, 0x0

    const/16 v33, 0x74

    const/16 v32, 0x0

    .line 268
    invoke-direct/range {v26 .. v33}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    const v0, -0x4387fe4c

    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    invoke-interface {v7, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v0

    invoke-interface {v7, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, p1

    invoke-interface {v7, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-interface {v7, v14}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-interface {v7, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    .line 269
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_20

    if-ne v5, v10, :cond_1f

    goto :goto_14

    :cond_1f
    move-object v0, v5

    move-object v5, v4

    move-object v4, v14

    const/16 v14, 0xe

    goto :goto_15

    .line 270
    :cond_20
    :goto_14
    new-instance v0, Lcom/apple/android/music/library3/librarypin/d;

    move-object v5, v3

    move-object v3, v1

    move-object v1, v2

    move-object v2, v4

    move-object v4, v14

    const/16 v14, 0xe

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library3/librarypin/d;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/content/Context;Lcom/apple/android/music/library/model/LibraryState;LN8/q;Loi/a;)V

    move-object/from16 v43, v2

    move-object v2, v1

    move-object v1, v3

    move-object v3, v5

    move-object/from16 v5, v43

    .line 271
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 272
    :goto_15
    move-object/from16 v20, v0

    check-cast v20, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    .line 273
    new-instance v16, Lcom/apple/android/music/ui/modal/Z;

    const/16 v21, 0x0

    .line 274
    const-string v17, "play_next"

    move-object/from16 v19, v26

    invoke-direct/range {v16 .. v21}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    move-object/from16 v0, v16

    .line 275
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 276
    new-instance v17, Lcom/apple/android/music/ui/modal/X;

    const v0, 0x7f0804c8

    .line 277
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    .line 278
    invoke-interface {v7, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    .line 279
    check-cast v0, Lbc/a;

    .line 280
    iget-wide v14, v0, Lbc/a;->z:J

    const/16 v30, 0x0

    const v33, 0xfffce

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    move-wide/from16 v23, v14

    move-object/from16 v18, v17

    .line 281
    invoke-direct/range {v18 .. v33}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 282
    new-instance v26, Lcom/apple/android/music/ui/modal/c0;

    const/4 v0, 0x3

    const/4 v14, 0x0

    .line 283
    invoke-static {v11, v14, v0}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    move-result-object v27

    const v0, 0x7f140607

    .line 284
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v28

    .line 285
    invoke-interface {v7, v12}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    .line 286
    check-cast v0, Lbc/g;

    .line 287
    iget-object v0, v0, Lbc/g;->l:Lg8/a;

    .line 288
    invoke-virtual {v0, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v31

    const-wide/16 v29, 0x0

    const/16 v33, 0x74

    const/16 v32, 0x0

    .line 289
    invoke-direct/range {v26 .. v33}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    const v0, -0x438731bb

    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    invoke-interface {v7, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v0

    invoke-interface {v7, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v0, v14

    invoke-interface {v7, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v0, v14

    invoke-interface {v7, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v0, v14

    invoke-interface {v7, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v0, v14

    .line 290
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v14

    if-nez v0, :cond_21

    if-ne v14, v10, :cond_22

    .line 291
    :cond_21
    new-instance v0, Lcom/apple/android/music/library3/librarypin/e;

    move-object/from16 v43, v3

    move-object v3, v1

    move-object v1, v2

    move-object v2, v5

    move-object/from16 v5, v43

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library3/librarypin/e;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/content/Context;Lcom/apple/android/music/library/model/LibraryState;LN8/q;Loi/a;)V

    move-object v2, v1

    move-object v3, v5

    .line 292
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    move-object v14, v0

    .line 293
    :cond_22
    move-object/from16 v19, v14

    check-cast v19, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    .line 294
    new-instance v15, Lcom/apple/android/music/ui/modal/Z;

    const/16 v20, 0x0

    .line 295
    const-string v16, "play_after"

    move-object/from16 v18, v26

    invoke-direct/range {v15 .. v20}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    .line 296
    invoke-virtual {v9, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 297
    :cond_23
    new-instance v0, Lcom/apple/android/music/ui/modal/K;

    const/16 v1, 0xc

    invoke-direct {v0, v1, v9}, Lcom/apple/android/music/ui/modal/K;-><init>(ILjava/util/ArrayList;)V

    invoke-interface {v7}, Lz0/n;->J()V

    const v4, -0x7649141f

    .line 298
    invoke-interface {v7, v4}, Lz0/n;->P(I)V

    .line 299
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 300
    new-instance v16, Lcom/apple/android/music/ui/modal/X;

    const v5, 0x7f080339

    .line 301
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    .line 302
    invoke-interface {v7, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v5

    .line 303
    check-cast v5, Lbc/a;

    .line 304
    iget-wide v13, v5, Lbc/a;->z:J

    const/16 v30, 0x0

    const v33, 0xfffce

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    move-wide/from16 v23, v13

    move-object/from16 v18, v16

    .line 305
    invoke-direct/range {v18 .. v33}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 306
    new-instance v17, Lcom/apple/android/music/ui/modal/c0;

    const/4 v5, 0x3

    const/4 v14, 0x0

    .line 307
    invoke-static {v11, v14, v5}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    move-result-object v18

    const v5, 0x568d4010

    .line 308
    invoke-interface {v7, v5}, Lz0/n;->P(I)V

    .line 309
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v5

    const/16 v9, 0x24

    if-eq v5, v9, :cond_24

    packed-switch v5, :pswitch_data_1

    const v5, -0x6d4fee31

    .line 310
    invoke-interface {v7, v5}, Lz0/n;->P(I)V

    invoke-interface {v7}, Lz0/n;->J()V

    move-object/from16 v19, v14

    goto :goto_17

    :pswitch_5
    const v5, 0x153f4bf3

    const v9, 0x7f140b7a

    .line 311
    :goto_16
    invoke-static {v7, v5, v9, v7}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    move-result-object v11

    move-object/from16 v19, v11

    goto :goto_17

    :pswitch_6
    const v5, 0x153f6155

    const v9, 0x7f140b7b

    goto :goto_16

    :pswitch_7
    const v5, 0x153f5892

    const v9, 0x7f140b79

    goto :goto_16

    :pswitch_8
    const v5, 0x153f75f2

    const v9, 0x7f140b7d

    goto :goto_16

    :cond_24
    :pswitch_9
    const v5, 0x153f6db1

    const v9, 0x7f140b7c

    goto :goto_16

    .line 312
    :goto_17
    invoke-interface {v7}, Lz0/n;->J()V

    .line 313
    invoke-interface {v7, v12}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v5

    .line 314
    check-cast v5, Lbc/g;

    .line 315
    iget-object v5, v5, Lbc/g;->l:Lg8/a;

    .line 316
    invoke-virtual {v5, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v22

    const/16 v23, 0x0

    const/16 v24, 0x74

    const-wide/16 v20, 0x0

    .line 317
    invoke-direct/range {v17 .. v24}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    const v5, 0x2eab4b2

    invoke-interface {v7, v5}, Lz0/n;->P(I)V

    invoke-interface {v7, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v5

    move-object/from16 v9, p4

    invoke-interface {v7, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v5, v11

    invoke-interface {v7, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v5, v11

    .line 318
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v11

    if-nez v5, :cond_25

    if-ne v11, v10, :cond_26

    .line 319
    :cond_25
    new-instance v11, Lcom/apple/android/music/library3/librarypin/c;

    invoke-direct {v11, v3, v9, v2}, Lcom/apple/android/music/library3/librarypin/c;-><init>(Loi/a;Loi/l;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 320
    invoke-interface {v7, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 321
    :cond_26
    move-object/from16 v18, v11

    check-cast v18, Loi/a;

    invoke-interface {v7}, Lz0/n;->J()V

    .line 322
    new-instance v14, Lcom/apple/android/music/ui/modal/Z;

    const/16 v19, 0x0

    .line 323
    const-string v15, "unpin_item"

    invoke-direct/range {v14 .. v19}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    .line 324
    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 325
    new-instance v2, Lcom/apple/android/music/ui/modal/K;

    const/16 v14, 0xe

    invoke-direct {v2, v14, v4}, Lcom/apple/android/music/ui/modal/K;-><init>(ILjava/util/ArrayList;)V

    invoke-interface {v7}, Lz0/n;->J()V

    move-object/from16 v3, v38

    .line 326
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 327
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 328
    new-instance v0, Lcom/apple/android/music/ui/modal/K;

    move-object/from16 v4, v36

    invoke-direct {v0, v1, v4}, Lcom/apple/android/music/ui/modal/K;-><init>(ILjava/util/ArrayList;)V

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 329
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 330
    new-instance v0, Lcom/apple/android/music/ui/modal/y0;

    invoke-direct {v0, v3}, Lcom/apple/android/music/ui/modal/y0;-><init>(Ljava/util/ArrayList;)V

    .line 331
    new-instance v1, Lcom/apple/android/music/ui/modal/O0;

    .line 332
    sget-object v2, Lbi/x;->a:Lbi/x;

    const/16 v3, 0x14

    const/4 v4, 0x0

    move-object/from16 p2, v0

    move-object/from16 p0, v1

    move-object/from16 p1, v2

    move/from16 p5, v3

    move-object/from16 p3, v4

    move-object/from16 p4, v8

    .line 333
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/ui/modal/O0;-><init>(Ljava/util/List;Lcom/apple/android/music/ui/modal/y0;LO0/i;Lcom/apple/android/music/ui/modal/b1;I)V

    move-object/from16 v0, p0

    invoke-interface {v7}, Lz0/n;->J()V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_7
        :pswitch_5
    .end packed-switch
.end method
