.class public Lq8/G0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq8/G0$c;
    }
.end annotation


# static fields
.field public static final a:Ljava/text/DateFormat;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v0, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-static {v1, v0}, Ljava/text/DateFormat;->getDateInstance(ILjava/util/Locale;)Ljava/text/DateFormat;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 17
    .line 18
    return-void
.end method

.method public static A(Landroid/view/View;FF)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 6
    .line 7
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 8
    .line 9
    int-to-float v1, v1

    .line 10
    cmpl-float v1, p1, v1

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 15
    .line 16
    int-to-float v1, v1

    .line 17
    cmpl-float v1, p2, v1

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void

    .line 23
    :cond_1
    :goto_0
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 24
    .line 25
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 30
    .line 31
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    invoke-virtual {v0, v1, p1, v2, p2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public static B(Landroid/view/View;FF)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v1, p1, v0

    .line 3
    .line 4
    if-nez v1, :cond_1

    .line 5
    .line 6
    cmpl-float v2, p2, v0

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    return-void

    .line 12
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    goto :goto_1

    .line 23
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    cmpl-float v0, p2, v0

    .line 32
    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    goto :goto_2

    .line 40
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    :goto_2
    invoke-virtual {p0, v2, p1, v1, p2}, Landroid/view/View;->setPadding(IIII)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public static C(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const v1, 0x7f1406df

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const v0, 0x7f060081

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const v0, 0x7f06010f

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void
.end method

.method public static D(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/i0;->e(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/i0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object v0, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const p1, 0x800003

    .line 14
    .line 15
    .line 16
    :goto_0
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setGravity(I)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public static E(Lq8/w0;Landroidx/recyclerview/widget/RecyclerView;LZ6/f;Lf8/g;Landroidx/recyclerview/widget/RecyclerView$t;II)V
    .locals 37

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v3, p2

    move/from16 v10, p5

    const/4 v2, 0x2

    const/4 v4, 0x1

    if-nez v3, :cond_0

    return-void

    :cond_0
    move-object/from16 v5, p4

    .line 1
    invoke-virtual {v1, v5}, Landroidx/recyclerview/widget/RecyclerView;->setRecycledViewPool(Landroidx/recyclerview/widget/RecyclerView$t;)V

    const/4 v5, 0x0

    const/16 v6, 0xca

    const/16 v7, 0xc9

    const/16 v8, 0xe

    const/4 v9, 0x7

    const/4 v11, 0x6

    const/4 v12, 0x5

    if-eq v10, v4, :cond_6

    const/16 v14, 0x12c

    if-eq v10, v14, :cond_5

    if-eq v10, v12, :cond_6

    if-eq v10, v11, :cond_6

    if-eq v10, v9, :cond_4

    if-eq v10, v8, :cond_3

    const/16 v14, 0xf

    if-eq v10, v14, :cond_2

    if-eq v10, v7, :cond_6

    if-eq v10, v6, :cond_1

    packed-switch v10, :pswitch_data_0

    packed-switch v10, :pswitch_data_1

    packed-switch v10, :pswitch_data_2

    const/4 v14, 0x0

    goto/16 :goto_0

    .line 2
    :pswitch_0
    new-instance v14, Llc/i;

    .line 3
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    .line 4
    iput v2, v14, Llc/i;->c:I

    goto/16 :goto_0

    .line 5
    :pswitch_1
    new-instance v14, Llc/i;

    invoke-direct {v14}, Llc/i;-><init>()V

    goto/16 :goto_0

    .line 6
    :pswitch_2
    new-instance v14, Lcom/apple/android/music/shows/e;

    .line 7
    invoke-direct {v14, v5}, Lcom/apple/android/music/shows/e;-><init>(Z)V

    goto/16 :goto_0

    .line 8
    :pswitch_3
    new-instance v14, Llc/g;

    .line 9
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    goto/16 :goto_0

    .line 10
    :pswitch_4
    new-instance v14, Lcom/apple/android/music/common/x;

    const v15, 0x7f0d075c

    invoke-direct {v14, v15}, Lcom/apple/android/music/common/x;-><init>(I)V

    goto/16 :goto_0

    .line 11
    :pswitch_5
    new-instance v14, Llc/k;

    .line 12
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    goto/16 :goto_0

    .line 13
    :pswitch_6
    new-instance v14, Llc/l;

    .line 14
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    goto/16 :goto_0

    .line 15
    :pswitch_7
    new-instance v14, Llc/j;

    .line 16
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    goto :goto_0

    .line 17
    :pswitch_8
    new-instance v14, Llc/m;

    .line 18
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    goto :goto_0

    .line 19
    :pswitch_9
    new-instance v14, Llc/d;

    .line 20
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    .line 21
    new-instance v15, Llc/e;

    .line 22
    invoke-direct {v15}, Lcom/apple/android/music/common/x;-><init>()V

    .line 23
    iput-object v15, v14, Llc/d;->c:Llc/e;

    goto :goto_0

    .line 24
    :pswitch_a
    new-instance v14, Lcom/apple/android/music/common/x;

    const v15, 0x7f0d0753

    invoke-direct {v14, v15}, Lcom/apple/android/music/common/x;-><init>(I)V

    goto :goto_0

    .line 25
    :pswitch_b
    new-instance v14, Lcom/apple/android/music/common/x;

    const v15, 0x7f0d0230

    invoke-direct {v14, v15}, Lcom/apple/android/music/common/x;-><init>(I)V

    goto :goto_0

    .line 26
    :pswitch_c
    new-instance v14, Llc/a;

    .line 27
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    goto :goto_0

    .line 28
    :pswitch_d
    new-instance v14, Llc/n;

    .line 29
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    goto :goto_0

    .line 30
    :pswitch_e
    new-instance v14, Llc/i;

    invoke-direct {v14}, Llc/i;-><init>()V

    goto :goto_0

    .line 31
    :pswitch_f
    new-instance v14, Llc/b;

    .line 32
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    goto :goto_0

    .line 33
    :cond_1
    new-instance v14, Lcom/apple/android/music/browse/h;

    .line 34
    invoke-direct {v14, v4}, Lcom/apple/android/music/browse/h;-><init>(I)V

    goto :goto_0

    .line 35
    :cond_2
    new-instance v14, Llc/f;

    .line 36
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    goto :goto_0

    .line 37
    :cond_3
    new-instance v14, Llc/b;

    .line 38
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    goto :goto_0

    .line 39
    :cond_4
    new-instance v14, Llc/e;

    .line 40
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    goto :goto_0

    .line 41
    :cond_5
    new-instance v14, Llc/c;

    .line 42
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    goto :goto_0

    .line 43
    :cond_6
    :pswitch_10
    new-instance v14, Llc/h;

    .line 44
    invoke-direct {v14}, Lcom/apple/android/music/common/x;-><init>()V

    .line 45
    :goto_0
    instance-of v15, v3, Lcom/apple/android/music/model/PageModule;

    if-eqz v15, :cond_7

    .line 46
    move-object/from16 v16, v3

    check-cast v16, Lcom/apple/android/music/model/PageModule;

    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/model/PageModule;->isCompact()Z

    move-result v22

    .line 47
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/model/PageModule;->getKind()I

    move-result v23

    .line 48
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/model/PageModule;->getRecoId()Ljava/lang/String;

    move-result-object v24

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    move/from16 v17, p6

    .line 49
    invoke-static/range {v16 .. v21}, Lcom/apple/android/music/metrics/b;->a(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object v16

    move-object/from16 v13, v16

    move-object/from16 v25, v24

    goto :goto_1

    :cond_7
    const/16 v23, 0x13b

    move/from16 v22, v5

    const/4 v13, 0x0

    const/16 v25, 0x0

    .line 50
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v35, Lq8/W2;->a:LR6/b;

    .line 51
    sget-object v16, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/apple/android/music/utils/i1;->x()Lcom/apple/android/music/utils/K;

    move-result-object v6

    .line 52
    sget-object v7, Lcom/apple/android/music/utils/K;->FOLDABLE:Lcom/apple/android/music/utils/K;

    if-ne v6, v7, :cond_a

    .line 53
    invoke-static {}, Lcom/apple/android/music/utils/i1;->y()Ljava/lang/Integer;

    move-result-object v6

    if-eqz v6, :cond_9

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    const/16 v7, 0x258

    if-lt v6, v7, :cond_8

    .line 54
    sget-object v6, Lcom/apple/android/music/utils/K;->TABLET:Lcom/apple/android/music/utils/K;

    goto :goto_2

    .line 55
    :cond_8
    sget-object v6, Lcom/apple/android/music/utils/K;->PHONE:Lcom/apple/android/music/utils/K;

    goto :goto_2

    :cond_9
    const/4 v6, 0x0

    .line 56
    :cond_a
    :goto_2
    sget-object v7, Lcom/apple/android/music/utils/K;->TABLET:Lcom/apple/android/music/utils/K;

    const/high16 v24, 0x40000000    # 2.0f

    if-ne v6, v7, :cond_1d

    .line 57
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const v7, 0x7f0b001f

    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v6

    .line 58
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v22

    invoke-virtual/range {v22 .. v22}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v12

    const v7, 0x7f0b0021

    invoke-virtual {v12, v7}, Landroid/content/res/Resources;->getInteger(I)I

    .line 59
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v12

    invoke-virtual {v12}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v12

    const v7, 0x7f0b0020

    invoke-virtual {v12, v7}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v7

    .line 60
    invoke-interface {v3}, LZ6/f;->getItemCount()I

    move-result v12

    if-lez v12, :cond_b

    .line 61
    invoke-interface {v3, v5}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v12

    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v12

    goto :goto_3

    :cond_b
    move v12, v5

    :goto_3
    if-eq v10, v4, :cond_10

    const/16 v5, 0x9

    if-eq v10, v5, :cond_d

    const/16 v5, 0xb

    if-eq v10, v5, :cond_f

    const/16 v5, 0x15

    if-eq v10, v5, :cond_d

    const/16 v5, 0x18f

    if-eq v10, v5, :cond_d

    const/16 v5, 0x191

    if-eq v10, v5, :cond_d

    if-eq v10, v11, :cond_e

    if-eq v10, v9, :cond_10

    const/16 v5, 0xd

    if-eq v10, v5, :cond_d

    if-eq v10, v8, :cond_d

    :cond_c
    move v5, v4

    goto :goto_5

    :cond_d
    :goto_4
    move v5, v2

    goto :goto_5

    :cond_e
    if-eq v12, v2, :cond_d

    if-eq v12, v8, :cond_d

    const/16 v5, 0x1f

    if-ne v12, v5, :cond_c

    goto :goto_4

    :cond_f
    const/4 v5, 0x3

    goto :goto_5

    :cond_10
    if-nez v12, :cond_c

    goto :goto_4

    .line 62
    :goto_5
    sget-object v8, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object v8

    .line 63
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    const v12, 0x7f0b001e

    invoke-virtual {v8, v12}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v8

    .line 64
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object v12

    .line 65
    invoke-virtual {v12}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v12

    move/from16 v28, v2

    const v2, 0x7f0b001f

    invoke-virtual {v12, v2}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v2

    .line 66
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object v12

    .line 67
    invoke-virtual {v12}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v12

    const v9, 0x7f0b0021

    invoke-virtual {v12, v9}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v9

    const/4 v12, 0x5

    if-eq v10, v12, :cond_11

    const/16 v9, 0xc

    if-eq v10, v9, :cond_12

    move v8, v2

    goto :goto_6

    :cond_11
    move v8, v9

    :cond_12
    :goto_6
    if-eq v10, v4, :cond_1c

    const/16 v2, 0x12

    if-eq v10, v2, :cond_1b

    if-eq v10, v11, :cond_1a

    const/4 v2, 0x7

    if-eq v10, v2, :cond_19

    const/16 v2, 0xc9

    if-eq v10, v2, :cond_18

    const/16 v2, 0xca

    if-eq v10, v2, :cond_17

    packed-switch v10, :pswitch_data_3

    packed-switch v10, :pswitch_data_4

    packed-switch v10, :pswitch_data_5

    .line 68
    new-instance v2, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    int-to-float v6, v8

    invoke-direct {v2, v6, v5}, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;-><init>(FLandroid/content/Context;)V

    :goto_7
    move-object v11, v2

    goto/16 :goto_16

    .line 69
    :pswitch_11
    new-instance v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 70
    invoke-direct {v2, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    goto :goto_7

    .line 71
    :pswitch_12
    new-instance v26, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v27

    int-to-float v2, v8

    int-to-float v5, v5

    div-float/2addr v2, v5

    .line 72
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    if-nez v5, :cond_13

    const/4 v6, 0x0

    goto :goto_8

    .line 73
    :cond_13
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const v7, 0x7f07013a

    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v6

    :goto_8
    if-nez v5, :cond_14

    const/4 v5, 0x0

    goto :goto_9

    .line 74
    :cond_14
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v7, 0x7f070194

    invoke-virtual {v5, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v5

    :goto_9
    sub-int v29, v6, v5

    .line 75
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    if-nez v5, :cond_15

    const/4 v5, 0x0

    goto :goto_b

    .line 76
    :cond_15
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const v7, 0x7f07013a

    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v6

    .line 77
    invoke-static {v5}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    move-result v7

    if-eqz v7, :cond_16

    .line 78
    div-int/lit8 v6, v6, 0x2

    .line 79
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v7, 0x7f070194

    invoke-virtual {v5, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v5

    :goto_a
    add-int/2addr v5, v6

    goto :goto_b

    .line 80
    :cond_16
    div-int/lit8 v5, v6, 0x2

    goto :goto_a

    .line 81
    :goto_b
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v34

    const/16 v32, 0x0

    const/16 v33, -0x1

    const/16 v30, 0x0

    const/16 v31, -0x1

    move/from16 v28, v2

    invoke-direct/range {v26 .. v35}, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;-><init>(Landroid/content/Context;FIIIIILjava/lang/Integer;LR6/b;)V

    :goto_c
    move-object/from16 v11, v26

    goto/16 :goto_16

    :pswitch_13
    int-to-float v2, v6

    int-to-float v5, v7

    div-float/2addr v2, v5

    const/high16 v5, 0x3f800000    # 1.0f

    .line 82
    invoke-static {v2, v5}, Ljava/lang/Math;->max(FF)F

    move-result v2

    .line 83
    new-instance v5, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-direct {v5, v2, v6}, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;-><init>(FLandroid/content/Context;)V

    move-object v11, v5

    goto/16 :goto_16

    .line 84
    :pswitch_14
    new-instance v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 85
    invoke-direct {v2, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    goto/16 :goto_7

    .line 86
    :cond_17
    :pswitch_15
    new-instance v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 87
    invoke-direct {v2, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    goto/16 :goto_7

    .line 88
    :cond_18
    new-instance v2, Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    invoke-direct {v2, v8}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    goto/16 :goto_7

    .line 89
    :cond_19
    :pswitch_16
    new-instance v2, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    int-to-float v6, v6

    div-float v6, v6, v24

    invoke-direct {v2, v6, v5}, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;-><init>(FLandroid/content/Context;)V

    goto/16 :goto_7

    .line 90
    :cond_1a
    new-instance v26, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v27

    int-to-float v2, v8

    int-to-float v5, v5

    div-float v28, v2, v5

    const/16 v31, -0x1

    const/16 v32, 0x0

    const/16 v29, -0x1

    const/16 v30, 0x0

    const/16 v33, -0x1

    const/16 v34, 0x0

    invoke-direct/range {v26 .. v35}, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;-><init>(Landroid/content/Context;FIIIIILjava/lang/Integer;LR6/b;)V

    goto :goto_c

    .line 91
    :cond_1b
    new-instance v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    invoke-direct {v2, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    goto/16 :goto_7

    .line 92
    :cond_1c
    :pswitch_17
    new-instance v2, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    int-to-float v7, v8

    int-to-float v5, v5

    div-float/2addr v7, v5

    invoke-direct {v2, v7, v6}, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;-><init>(FLandroid/content/Context;)V

    goto/16 :goto_7

    :cond_1d
    move/from16 v28, v2

    .line 93
    invoke-interface {v3}, LZ6/f;->getItemCount()I

    move-result v2

    if-lez v2, :cond_1f

    const/4 v2, 0x0

    .line 94
    invoke-interface {v3, v2}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v5

    .line 95
    invoke-static {v5}, Lcom/apple/android/music/i0;->e(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/i0;

    move-result-object v2

    sget-object v5, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    if-ne v2, v5, :cond_1e

    goto :goto_d

    :cond_1e
    const/4 v2, 0x0

    goto :goto_e

    :cond_1f
    :goto_d
    move v2, v4

    :goto_e
    const/high16 v5, 0x40400000    # 3.0f

    if-eq v10, v4, :cond_29

    const/4 v12, 0x5

    if-eq v10, v12, :cond_20

    const/4 v6, 0x7

    if-eq v10, v6, :cond_27

    const/16 v6, 0xc9

    if-eq v10, v6, :cond_26

    const/16 v6, 0xca

    if-eq v10, v6, :cond_25

    packed-switch v10, :pswitch_data_6

    packed-switch v10, :pswitch_data_7

    packed-switch v10, :pswitch_data_8

    .line 96
    new-instance v2, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    move/from16 v6, v24

    invoke-direct {v2, v6, v5}, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;-><init>(FLandroid/content/Context;)V

    goto/16 :goto_7

    .line 97
    :pswitch_18
    new-instance v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 98
    invoke-direct {v2, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    goto/16 :goto_7

    :cond_20
    :pswitch_19
    move/from16 v6, v24

    goto/16 :goto_13

    .line 99
    :pswitch_1a
    new-instance v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    invoke-direct {v2, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    goto/16 :goto_7

    .line 100
    :pswitch_1b
    new-instance v26, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    if-nez v5, :cond_21

    const/4 v6, 0x0

    goto :goto_f

    .line 101
    :cond_21
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const v7, 0x7f07013a

    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v6

    :goto_f
    if-nez v5, :cond_22

    const/4 v5, 0x0

    goto :goto_10

    .line 102
    :cond_22
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v7, 0x7f070194

    invoke-virtual {v5, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v5

    :goto_10
    sub-int v29, v6, v5

    .line 103
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    if-nez v5, :cond_23

    const/4 v5, 0x0

    goto :goto_12

    .line 104
    :cond_23
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const v7, 0x7f07013a

    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v6

    .line 105
    invoke-static {v5}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    move-result v7

    if-eqz v7, :cond_24

    .line 106
    div-int/lit8 v6, v6, 0x2

    .line 107
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v7, 0x7f070194

    invoke-virtual {v5, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v5

    :goto_11
    add-int/2addr v5, v6

    goto :goto_12

    .line 108
    :cond_24
    div-int/lit8 v5, v6, 0x2

    goto :goto_11

    .line 109
    :goto_12
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v30

    .line 110
    const-string v5, "context"

    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/high16 v28, 0x3f800000    # 1.0f

    const/16 v31, 0x100

    move-object/from16 v27, v2

    invoke-direct/range {v26 .. v31}, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;-><init>(Landroid/content/Context;FILjava/lang/Integer;I)V

    move-object/from16 v2, v26

    goto/16 :goto_7

    .line 111
    :pswitch_1c
    new-instance v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 112
    invoke-direct {v2, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    goto/16 :goto_7

    .line 113
    :cond_25
    :pswitch_1d
    new-instance v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 114
    invoke-direct {v2, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    goto/16 :goto_7

    .line 115
    :cond_26
    new-instance v2, Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move/from16 v5, v28

    invoke-direct {v2, v5}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    goto/16 :goto_7

    .line 116
    :cond_27
    :pswitch_1e
    new-instance v2, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {v2, v6, v5}, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;-><init>(FLandroid/content/Context;)V

    goto/16 :goto_7

    .line 117
    :goto_13
    new-instance v7, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v8

    if-eqz v22, :cond_28

    if-nez v2, :cond_28

    move v12, v5

    goto :goto_14

    :cond_28
    move v12, v6

    :goto_14
    invoke-direct {v7, v12, v8}, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;-><init>(FLandroid/content/Context;)V

    move-object v2, v7

    goto/16 :goto_7

    :cond_29
    move/from16 v6, v24

    .line 118
    new-instance v2, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v7

    if-eqz v22, :cond_2a

    move v12, v5

    goto :goto_15

    :cond_2a
    move v12, v6

    :goto_15
    invoke-direct {v2, v12, v7}, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;-><init>(FLandroid/content/Context;)V

    goto/16 :goto_7

    .line 119
    :goto_16
    instance-of v2, v11, Lcom/apple/android/music/common/SnappyGridLayoutManager;

    if-eqz v2, :cond_35

    invoke-interface {v3}, LZ6/f;->getItemCount()I

    move-result v2

    if-lez v2, :cond_35

    .line 120
    invoke-interface {v0, v3}, Lq8/w0;->n(LZ6/f;)Z

    move-result v2

    .line 121
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    move-result-object v6

    iget v6, v6, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 122
    sget v6, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Y:I

    const/4 v6, 0x0

    int-to-float v7, v6

    div-float v8, v7, v7

    sub-float/2addr v8, v7

    float-to-int v7, v8

    const/high16 v8, 0x40000000    # 2.0f

    .line 123
    invoke-static {v7, v8}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v7

    const v8, 0x3fffffff    # 1.9999999f

    .line 124
    invoke-static {v8, v6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v8

    if-eqz v2, :cond_2b

    .line 125
    instance-of v6, v3, Lcom/apple/android/music/model/ItemWrapper;

    if-eqz v6, :cond_2b

    move-object v6, v3

    check-cast v6, Lcom/apple/android/music/model/ItemWrapper;

    invoke-interface {v6}, Lcom/apple/android/music/model/ItemWrapper;->getSourceItem()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v9

    instance-of v9, v9, Lcom/apple/android/music/model/PageModule;

    if-eqz v9, :cond_2b

    .line 126
    invoke-interface {v6}, Lcom/apple/android/music/model/ItemWrapper;->getSourceItem()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v6

    check-cast v6, Lcom/apple/android/music/model/PageModule;

    const/4 v9, 0x4

    invoke-virtual {v6, v9}, Lcom/apple/android/music/model/PageModule;->setTrackChartViewItemCount(I)V

    :cond_2b
    if-nez v2, :cond_2d

    const/4 v2, 0x0

    .line 127
    invoke-interface {v3, v2}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v6

    .line 128
    invoke-virtual {v14, v6}, Lcom/apple/android/music/common/x;->a(Lcom/apple/android/music/model/CollectionItemView;)I

    move-result v2

    if-eqz v2, :cond_2c

    .line 129
    new-instance v9, Landroid/widget/FrameLayout;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v12

    invoke-direct {v9, v12}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 130
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v12

    invoke-static {v12}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v12

    invoke-static {v12, v2, v9, v4, v0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object v2

    goto :goto_17

    :cond_2c
    const/4 v2, 0x0

    :goto_17
    const/16 v9, 0x5c

    .line 131
    invoke-virtual {v2, v9, v6}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 132
    instance-of v9, v6, Lcom/apple/android/music/model/PageModule;

    if-eqz v9, :cond_2f

    .line 133
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getKind()I

    move-result v23

    goto :goto_19

    :cond_2d
    const/4 v2, 0x0

    .line 134
    invoke-interface {v3, v2}, LZ6/f;->getGroupedCollectionItemAtIndex(I)Ljava/util/List;

    move-result-object v6

    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/apple/android/music/model/CollectionItemView;

    .line 135
    invoke-virtual {v14, v6}, Lcom/apple/android/music/common/x;->a(Lcom/apple/android/music/model/CollectionItemView;)I

    move-result v2

    if-eqz v2, :cond_2e

    .line 136
    new-instance v6, Landroid/widget/FrameLayout;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v9

    invoke-direct {v6, v9}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 137
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v9

    invoke-static {v9}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v9

    invoke-static {v9, v2, v6, v4, v0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object v2

    goto :goto_18

    :cond_2e
    const/4 v2, 0x0

    :goto_18
    const/16 v6, 0x2d

    .line 138
    invoke-virtual {v2, v6, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    const/16 v6, 0x55

    const/4 v9, 0x0

    .line 139
    invoke-interface {v3, v9}, LZ6/f;->getGroupedCollectionItemAtIndex(I)Ljava/util/List;

    move-result-object v12

    invoke-virtual {v2, v6, v12}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 140
    :cond_2f
    :goto_19
    invoke-virtual {v2}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 141
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    instance-of v6, v2, Landroid/view/ViewGroup;

    if-eqz v6, :cond_34

    .line 142
    move-object v6, v2

    check-cast v6, Landroid/view/ViewGroup;

    .line 143
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 144
    invoke-virtual {v6}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v12

    move/from16 v16, v4

    const/4 v4, 0x0

    :goto_1a
    if-ge v4, v12, :cond_30

    .line 145
    invoke-virtual {v6, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v5

    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_1a

    :cond_30
    const/4 v4, 0x0

    .line 146
    :goto_1b
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-ge v4, v5, :cond_34

    .line 147
    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/view/View;

    .line 148
    instance-of v6, v5, Landroid/widget/TextView;

    if-eqz v6, :cond_31

    move-object v6, v5

    check-cast v6, Landroid/widget/TextView;

    invoke-virtual {v6}, Landroid/widget/TextView;->getMaxLines()I

    move-result v12

    move/from16 v17, v4

    const v4, 0x7fffffff

    if-eq v12, v4, :cond_32

    const v5, 0x7f140643

    .line 149
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setText(I)V

    goto :goto_1d

    :cond_31
    move/from16 v17, v4

    const v4, 0x7fffffff

    .line 150
    :cond_32
    instance-of v6, v5, Landroid/view/ViewGroup;

    if-eqz v6, :cond_33

    .line 151
    check-cast v5, Landroid/view/ViewGroup;

    .line 152
    invoke-virtual {v5}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v6

    const/4 v12, 0x0

    :goto_1c
    if-ge v12, v6, :cond_33

    .line 153
    invoke-virtual {v5, v12}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v4

    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v12, v12, 0x1

    const v4, 0x7fffffff

    goto :goto_1c

    :cond_33
    :goto_1d
    add-int/lit8 v4, v17, 0x1

    goto :goto_1b

    .line 154
    :cond_34
    invoke-virtual {v2, v7, v8}, Landroid/view/View;->measure(II)V

    .line 155
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    move-result v2

    const/4 v9, 0x0

    invoke-static {v9, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    .line 156
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v4

    iput v2, v4, Landroid/view/ViewGroup$LayoutParams;->height:I

    :goto_1e
    move/from16 v12, v23

    goto :goto_1f

    :cond_35
    const/4 v9, 0x0

    goto :goto_1e

    .line 157
    :goto_1f
    new-instance v2, Landroidx/paging/T$d$a;

    invoke-direct {v2}, Landroidx/paging/T$d$a;-><init>()V

    .line 158
    iput-boolean v9, v2, Landroidx/paging/T$d$a;->d:Z

    const/4 v4, 0x5

    .line 159
    invoke-virtual {v2, v4}, Landroidx/paging/T$d$a;->b(I)V

    invoke-virtual {v2}, Landroidx/paging/T$d$a;->a()Landroidx/paging/T$d;

    move-result-object v5

    .line 160
    invoke-interface {v0}, Lq8/w0;->g()I

    move-result v2

    if-eqz v15, :cond_36

    .line 161
    move-object v4, v3

    check-cast v4, Lcom/apple/android/music/model/PageModule;

    invoke-interface {v0, v4}, Lq8/w0;->w(Lcom/apple/android/music/model/PageModule;)Z

    move-result v4

    move v9, v4

    .line 162
    :cond_36
    invoke-interface {v0, v3}, Lq8/w0;->n(LZ6/f;)Z

    move-result v4

    if-eqz v4, :cond_38

    .line 163
    new-instance v4, LZ6/g;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    .line 164
    sget-object v7, Lf8/d;->a:Lf8/d;

    invoke-direct {v4, v6, v14, v7}, LZ6/a;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/x;Landroidx/recyclerview/widget/m$e;)V

    .line 165
    new-instance v6, LZ7/h;

    if-eqz v9, :cond_37

    goto :goto_20

    :cond_37
    const v2, 0x7fffffff

    .line 166
    :goto_20
    invoke-direct {v6}, Landroidx/paging/h$b;-><init>()V

    .line 167
    iput-object v3, v6, LZ7/h;->a:LZ6/f;

    .line 168
    iput v2, v6, LZ7/h;->b:I

    :goto_21
    move-object/from16 v36, v6

    move-object v6, v4

    move-object/from16 v4, v36

    goto :goto_22

    .line 169
    :cond_38
    new-instance v4, LZ6/e;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-direct {v4, v6, v14}, LZ6/e;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/x;)V

    .line 170
    new-instance v6, LZ7/f;

    invoke-direct {v6, v3, v9, v2}, LZ7/f;-><init>(LZ6/f;ZI)V

    goto :goto_21

    .line 171
    :goto_22
    invoke-virtual {v4}, Landroidx/paging/h$b;->a()Landroidx/paging/h;

    move-result-object v2

    .line 172
    const-string v7, "dataSource"

    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 173
    sget-object v28, LNj/k0;->a:LNj/k0;

    .line 174
    sget-object v7, LNj/Y;->a:LXj/c;

    .line 175
    sget-object v7, LXj/b;->b:LXj/b;

    .line 176
    new-instance v8, Landroidx/paging/u;

    invoke-direct {v8, v7, v2}, Landroidx/paging/u;-><init>(Lei/e;Landroidx/paging/h;)V

    .line 177
    iget v2, v5, Landroidx/paging/T$d;->a:I

    invoke-virtual {v8, v2}, Landroidx/paging/u;->a(I)V

    .line 178
    sget v2, Landroidx/paging/T;->k:I

    .line 179
    sget-object v2, LUj/q;->a:LOj/e;

    .line 180
    invoke-virtual {v2}, LOj/e;->z0()LOj/e;

    move-result-object v26

    const/16 v29, 0x0

    const/16 v33, 0x0

    const/16 v31, 0x0

    move-object/from16 v30, v5

    move-object/from16 v27, v7

    move-object/from16 v32, v8

    .line 181
    invoke-static/range {v26 .. v33}, Landroidx/paging/T$c;->a(LNj/C;LNj/C;LNj/G;Landroidx/paging/T$a;Landroidx/paging/T$d;Landroidx/paging/b0$b$b;Landroidx/paging/b0;Ljava/lang/Object;)Landroidx/paging/g;

    move-result-object v9

    .line 182
    iget-object v2, v6, LT4/Y;->d:Landroidx/paging/a;

    invoke-virtual {v2, v9}, Landroidx/paging/a;->d(Landroidx/paging/T;)V

    .line 183
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-interface {v0, v2, v3}, Lq8/w0;->f(Landroid/content/Context;LZ6/f;)Lcom/apple/android/music/common/R0;

    move-result-object v14

    .line 184
    new-instance v2, Lq8/G0$a;

    move-object/from16 v7, p3

    move/from16 v8, p6

    move-object/from16 v5, v30

    invoke-direct/range {v2 .. v9}, Lq8/G0$a;-><init>(LZ6/f;Landroidx/paging/h$b;Landroidx/paging/T$d;LZ6/a;Lf8/g;ILandroidx/paging/g;)V

    check-cast v14, Lcom/apple/android/music/common/r;

    invoke-virtual {v14, v2}, Lcom/apple/android/music/common/r;->l(Lcom/apple/android/music/common/R0$a;)V

    .line 185
    invoke-virtual {v14, v3}, Lcom/apple/android/music/common/r;->i0(LZ6/f;)V

    .line 186
    iput-object v14, v6, LZ6/a;->g:Lcom/apple/android/music/common/R0;

    .line 187
    iput-object v14, v6, LZ6/a;->l:Ll7/b;

    .line 188
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    .line 189
    iput-object v0, v6, LZ6/a;->h:Lq8/w0;

    .line 190
    iget-object v4, v6, LZ6/a;->g:Lcom/apple/android/music/common/R0;

    if-nez v4, :cond_39

    .line 191
    invoke-interface {v0, v2, v3}, Lq8/w0;->f(Landroid/content/Context;LZ6/f;)Lcom/apple/android/music/common/R0;

    move-result-object v0

    iput-object v0, v6, LZ6/a;->g:Lcom/apple/android/music/common/R0;

    if-nez v0, :cond_39

    .line 192
    new-instance v0, Lcom/apple/android/music/common/r;

    invoke-direct {v0, v2, v3}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    iput-object v0, v6, LZ6/a;->g:Lcom/apple/android/music/common/R0;

    .line 193
    :cond_39
    iput v12, v6, LZ6/a;->i:I

    move-object/from16 v0, v25

    .line 194
    iput-object v0, v6, LZ6/a;->k:Ljava/lang/String;

    .line 195
    iget-object v0, v6, LZ6/a;->g:Lcom/apple/android/music/common/R0;

    if-eqz v0, :cond_3a

    .line 196
    invoke-interface {v0, v13}, Lcom/apple/android/music/common/R0;->p(Ljava/util/Map;)V

    .line 197
    :cond_3a
    instance-of v0, v11, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;

    if-eqz v0, :cond_3c

    instance-of v0, v1, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    if-eqz v0, :cond_3c

    .line 198
    move-object v0, v1

    check-cast v0, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    check-cast v11, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;

    .line 199
    iget v2, v11, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->M:F

    invoke-virtual {v0, v2}, Lcom/airbnb/epoxy/Carousel;->setNumViewsToShowOnScreen(F)V

    .line 200
    iget-object v2, v11, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->X:Ljava/lang/Integer;

    if-eqz v2, :cond_3b

    .line 201
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;->setPeek(I)V

    .line 202
    :cond_3b
    new-instance v12, Lcom/airbnb/epoxy/Carousel$b;

    .line 203
    iget v2, v11, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->V:I

    iget v3, v11, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->W:I

    iget v13, v11, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->Q:I

    iget v14, v11, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->T:I

    iget v15, v11, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->U:I

    move/from16 v16, v2

    move/from16 v17, v3

    invoke-direct/range {v12 .. v17}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 204
    invoke-virtual {v0, v12}, Lcom/airbnb/epoxy/Carousel;->setPadding(Lcom/airbnb/epoxy/Carousel$b;)V

    goto :goto_23

    .line 205
    :cond_3c
    invoke-virtual {v1, v11}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    const/16 v2, 0x12

    if-ne v10, v2, :cond_3d

    .line 206
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Landroidx/recyclerview/widget/RecyclerView$t;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$t;->a()V

    .line 207
    :cond_3d
    :goto_23
    invoke-virtual {v1, v6}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x9
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x12
        :pswitch_b
        :pswitch_a
        :pswitch_10
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_10
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x18d
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x9
        :pswitch_16
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_16
        :pswitch_17
    .end packed-switch

    :pswitch_data_4
    .packed-switch 0x14
        :pswitch_11
        :pswitch_16
        :pswitch_17
        :pswitch_17
        :pswitch_17
        :pswitch_17
    .end packed-switch

    :pswitch_data_5
    .packed-switch 0x18d
        :pswitch_14
        :pswitch_14
        :pswitch_16
        :pswitch_15
        :pswitch_16
    .end packed-switch

    :pswitch_data_6
    .packed-switch 0x9
        :pswitch_1e
        :pswitch_1c
        :pswitch_1e
        :pswitch_1b
        :pswitch_1e
        :pswitch_1e
    .end packed-switch

    :pswitch_data_7
    .packed-switch 0x12
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_1e
    .end packed-switch

    :pswitch_data_8
    .packed-switch 0x18d
        :pswitch_1c
        :pswitch_1c
        :pswitch_1e
        :pswitch_1d
        :pswitch_1e
    .end packed-switch
.end method

.method public static F(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v1}, LF9/o;->u(I)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {}, Lja/L0;->d()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const/4 v4, 0x1

    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    move v3, v4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move v3, v0

    .line 37
    :goto_0
    if-eqz v1, :cond_2

    .line 38
    .line 39
    if-nez v2, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_4

    .line 46
    .line 47
    :cond_2
    if-eqz v1, :cond_3

    .line 48
    .line 49
    if-eqz p1, :cond_3

    .line 50
    .line 51
    if-eqz v3, :cond_4

    .line 52
    .line 53
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-nez p0, :cond_5

    .line 58
    .line 59
    :cond_4
    return v4

    .line 60
    :cond_5
    return v0
.end method

.method public static G(Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 3

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/SocialProfile;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    check-cast p0, Lcom/apple/android/music/model/SocialProfile;

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/apple/android/music/model/SocialProfile;->isVerified:Z

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/model/SocialProfile;->networkBadgeUrl:Ljava/lang/String;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return v2

    .line 18
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/model/SocialProfile;->isPrivate:Z

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/model/SocialProfile;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    sget-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_SELF:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 27
    .line 28
    if-ne p0, v0, :cond_1

    .line 29
    .line 30
    return v2

    .line 31
    :cond_1
    return v1
.end method

.method public static a(Landroid/view/View;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 10
    .line 11
    iput-object p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->G:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public static b(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 3

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    check-cast p0, Lcom/apple/android/music/model/PageModule;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getSeparatorOverride()Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getSeparatorOverride()Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v2, Lcom/apple/android/music/model/PageModule$SeparatorOverride;->HIDDEN:Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getSeparatorOverride()Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object v0, Lcom/apple/android/music/model/PageModule$SeparatorOverride;->HIDE:Lcom/apple/android/music/model/PageModule$SeparatorOverride;

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    :cond_0
    const/4 p0, 0x4

    .line 39
    return p0

    .line 40
    :cond_1
    return v1
.end method

.method public static c(FLandroid/content/Context;)F
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f07013a

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    sub-float/2addr p1, p0

    .line 13
    return p1
.end method

.method public static d(Lcom/apple/android/music/model/SocialProfileStatus;)I
    .locals 1

    .line 1
    sget-object v0, Lq8/G0$b;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p0, v0, :cond_4

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p0, v0, :cond_3

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p0, v0, :cond_2

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-eq p0, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x5

    .line 22
    if-eq p0, v0, :cond_0

    .line 23
    .line 24
    const p0, 0x7f140ab0

    .line 25
    .line 26
    .line 27
    return p0

    .line 28
    :cond_0
    const p0, 0x7f140aaf

    .line 29
    .line 30
    .line 31
    return p0

    .line 32
    :cond_1
    const p0, 0x7f140aac

    .line 33
    .line 34
    .line 35
    return p0

    .line 36
    :cond_2
    const p0, 0x7f140aad

    .line 37
    .line 38
    .line 39
    return p0

    .line 40
    :cond_3
    const p0, 0x7f140aae

    .line 41
    .line 42
    .line 43
    return p0

    .line 44
    :cond_4
    const p0, 0x7f140ab1

    .line 45
    .line 46
    .line 47
    return p0
.end method

.method public static e(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/SocialProfile;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/model/SocialProfile;

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/apple/android/music/model/SocialProfile;->isVerified:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const p0, 0x7f08083c

    .line 12
    .line 13
    .line 14
    return p0

    .line 15
    :cond_0
    iget-boolean p0, p0, Lcom/apple/android/music/model/SocialProfile;->isPrivate:Z

    .line 16
    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    const p0, 0x7f080836

    .line 20
    .line 21
    .line 22
    return p0

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public static f(Landroid/content/Context;ILcom/apple/android/music/model/SocialProfileStatus;ILjava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const/16 v0, 0x25

    .line 2
    .line 3
    if-ne p1, v0, :cond_4

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    if-eq p3, p1, :cond_3

    .line 7
    .line 8
    if-eqz p3, :cond_2

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    if-eq p3, p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object p1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 15
    .line 16
    if-ne p2, p1, :cond_1

    .line 17
    .line 18
    const p1, 0x7f140aad

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_1
    const p1, 0x7f140aae

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_2
    invoke-static {p2}, Lq8/G0;->d(Lcom/apple/android/music/model/SocialProfileStatus;)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_3
    const p1, 0x7f140ab0

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_4
    const/16 p0, 0xd

    .line 52
    .line 53
    if-ne p1, p0, :cond_5

    .line 54
    .line 55
    return-object p4

    .line 56
    :cond_5
    :goto_0
    const/4 p0, 0x0

    .line 57
    return-object p0
.end method

.method public static g(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x25

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_4

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/music/model/SocialProfile;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/model/SocialProfile;->getSubTitle()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/model/SocialProfile;->getSubTitle()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const v1, 0x7f140124

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/model/SocialProfile;->getSubTitle()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/SocialProfile;->getSubTitle()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const v0, 0x7f140a98

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v0, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getSecondarySubTitle()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getSecondarySubTitle()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/model/SocialProfile;->getCaption()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/apple/android/music/model/SocialProfile;->getCaption()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0

    .line 78
    :cond_3
    iget-boolean p1, p1, Lcom/apple/android/music/model/SocialProfile;->isPrivate:Z

    .line 79
    .line 80
    if-eqz p1, :cond_4

    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    const p1, 0x7f140a7f

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :cond_4
    return-object v2
.end method

.method public static h(Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/model/extensions/Delegator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/music/model/extensions/Delegator;

    .line 6
    .line 7
    invoke-interface {p1}, Lcom/apple/android/music/model/extensions/Delegator;->getDelegate()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast p1, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSmart()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSmartGenius()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isHasCloudArtwork()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    if-nez p0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getArtworkToken()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-nez p0, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isFolder()Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-nez p0, :cond_1

    .line 48
    .line 49
    const/4 p0, 0x1

    .line 50
    return p0

    .line 51
    :cond_1
    const/4 p0, 0x0

    .line 52
    return p0
.end method

.method public static i()Z
    .locals 1

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isInvoiceSettingsEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    return v0
.end method

.method public static j(Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 7

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_5

    .line 5
    .line 6
    move-object v0, p0

    .line 7
    check-cast v0, Lcom/apple/android/music/model/PageModule;

    .line 8
    .line 9
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/16 v2, 0xb

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    if-ne p0, v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-ge p0, v2, :cond_0

    .line 35
    .line 36
    return v3

    .line 37
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    const/16 v2, 0x146

    .line 42
    .line 43
    if-ne p0, v2, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getRoomUrl()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-eqz p0, :cond_1

    .line 54
    .line 55
    return v1

    .line 56
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getTotalItemCount()I

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    move v2, v1

    .line 61
    :goto_0
    if-ge v2, p0, :cond_3

    .line 62
    .line 63
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/PageModule;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    instance-of v5, v4, Lcom/apple/android/music/model/RadioStation;

    .line 68
    .line 69
    if-eqz v5, :cond_2

    .line 70
    .line 71
    move-object v5, v4

    .line 72
    check-cast v5, Lcom/apple/android/music/model/RadioStation;

    .line 73
    .line 74
    invoke-virtual {v5}, Lcom/apple/android/music/model/RadioStation;->getStreamType()Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    sget-object v6, Lcom/apple/android/music/model/RadioStation$StreamType;->HLS:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 79
    .line 80
    if-ne v5, v6, :cond_2

    .line 81
    .line 82
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getStationProviderName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    if-eqz v4, :cond_2

    .line 87
    .line 88
    return v1

    .line 89
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_3
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    if-eqz p0, :cond_4

    .line 97
    .line 98
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    const/16 v2, 0x8

    .line 107
    .line 108
    if-gt p0, v2, :cond_4

    .line 109
    .line 110
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 115
    .line 116
    .line 117
    return v1

    .line 118
    :cond_4
    return v3

    .line 119
    :cond_5
    return v1
.end method

.method public static k(Landroid/view/View;Ljava/lang/String;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const v0, 0x7f0a01a5

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lq8/H0;

    .line 27
    .line 28
    invoke-direct {v1, p0, p1}, Lq8/H0;-><init>(Landroid/widget/TextView;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public static l(Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 1

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    instance-of v0, p0, Lcom/apple/android/music/model/PageModule;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p0

    .line 9
    check-cast v0, Lcom/apple/android/music/model/PageModule;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getTag()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    :cond_1
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_2
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public static m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v3, p3

    .line 4
    .line 5
    move-object/from16 v1, p5

    .line 6
    .line 7
    move-object/from16 v2, p6

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Li7/k;->a(Landroid/view/View;)Li7/k$a;

    .line 13
    .line 14
    .line 15
    instance-of v4, v0, Lcom/apple/android/music/common/CustomImageView;

    .line 16
    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    move-object v4, v0

    .line 20
    check-cast v4, Lcom/apple/android/music/common/CustomImageView;

    .line 21
    .line 22
    invoke-virtual {v4}, Lcom/apple/android/music/common/CustomImageView;->k()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 27
    .line 28
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-static {v4}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)LXc/i;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {v5, v4}, LXc/i;->c(Landroid/content/Context;)Lcom/bumptech/glide/l;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    new-instance v5, Lcom/bumptech/glide/l$b;

    .line 44
    .line 45
    invoke-direct {v5, v0}, Lbd/d;-><init>(Landroid/view/View;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v5}, Lcom/bumptech/glide/l;->n(Lbd/i;)V

    .line 49
    .line 50
    .line 51
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    const/16 v5, 0x8

    .line 56
    .line 57
    if-ne v4, v5, :cond_1

    .line 58
    .line 59
    goto/16 :goto_b

    .line 60
    .line 61
    :cond_1
    instance-of v4, v0, Lcom/apple/android/music/common/b;

    .line 62
    .line 63
    const/4 v5, 0x1

    .line 64
    if-eqz v4, :cond_10

    .line 65
    .line 66
    move-object v4, v0

    .line 67
    check-cast v4, Lcom/apple/android/music/common/b;

    .line 68
    .line 69
    const/4 v6, 0x0

    .line 70
    invoke-interface {v4, v6}, Lcom/apple/android/music/common/b;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 71
    .line 72
    .line 73
    if-eqz p7, :cond_2

    .line 74
    .line 75
    invoke-virtual/range {p7 .. p7}, Ljava/lang/Integer;->intValue()I

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    goto :goto_1

    .line 80
    :cond_2
    const v6, 0x7f08078a

    .line 81
    .line 82
    .line 83
    :goto_1
    const/4 v7, 0x0

    .line 84
    if-eqz v1, :cond_4

    .line 85
    .line 86
    sget-object v8, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 87
    .line 88
    if-ne v1, v8, :cond_3

    .line 89
    .line 90
    invoke-interface {v4, v5}, Lcom/apple/android/music/common/b;->setCircularImage(Z)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v5}, Landroid/view/View;->setClipToOutline(Z)V

    .line 94
    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_3
    invoke-interface {v4, v7}, Lcom/apple/android/music/common/b;->setCircularImage(Z)V

    .line 98
    .line 99
    .line 100
    :cond_4
    :goto_2
    move-object/from16 v8, p0

    .line 101
    .line 102
    if-eqz v3, :cond_6

    .line 103
    .line 104
    invoke-interface {v8, v3}, Lq8/w0;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-nez v1, :cond_6

    .line 109
    .line 110
    invoke-static {v3}, Lcom/apple/android/music/i0;->e(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/i0;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    sget-object v9, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 115
    .line 116
    if-ne v1, v9, :cond_5

    .line 117
    .line 118
    invoke-interface {v4, v5}, Lcom/apple/android/music/common/b;->setCircularImage(Z)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v5}, Landroid/view/View;->setClipToOutline(Z)V

    .line 122
    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_5
    invoke-interface {v4, v7}, Lcom/apple/android/music/common/b;->setCircularImage(Z)V

    .line 126
    .line 127
    .line 128
    :cond_6
    :goto_3
    instance-of v0, v3, Lcom/apple/android/music/model/Playlist;

    .line 129
    .line 130
    if-eqz v0, :cond_c

    .line 131
    .line 132
    move-object v0, v3

    .line 133
    check-cast v0, Lcom/apple/android/music/model/Playlist;

    .line 134
    .line 135
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getAllArtworkTokens()Ljava/util/Map;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-virtual {v0}, Lcom/apple/android/music/model/Playlist;->getTitle()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isUserCreatedPlaylist()Z

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getAllArtworkTokens()Ljava/util/Map;

    .line 146
    .line 147
    .line 148
    move-result-object v9

    .line 149
    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 153
    .line 154
    .line 155
    move-result-wide v9

    .line 156
    if-eqz p10, :cond_7

    .line 157
    .line 158
    move-object/from16 v11, p10

    .line 159
    .line 160
    goto :goto_4

    .line 161
    :cond_7
    sget-object v11, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 162
    .line 163
    :goto_4
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 164
    .line 165
    .line 166
    move-result-object v12

    .line 167
    invoke-interface {v12}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 168
    .line 169
    .line 170
    move-result-object v12

    .line 171
    move v13, v7

    .line 172
    :goto_5
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 173
    .line 174
    .line 175
    move-result v14

    .line 176
    if-eqz v14, :cond_a

    .line 177
    .line 178
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v14

    .line 182
    check-cast v14, Lcom/apple/android/music/model/ArtworkVariantType;

    .line 183
    .line 184
    invoke-interface {v1, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v15

    .line 188
    check-cast v15, Ljava/lang/String;

    .line 189
    .line 190
    invoke-static {v9, v10, v15, v11}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v15

    .line 194
    invoke-static {v14}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    if-eqz v15, :cond_9

    .line 198
    .line 199
    move/from16 p7, v7

    .line 200
    .line 201
    :try_start_0
    sget-object v7, Li7/j;->INSTANCE:Li7/j;

    .line 202
    .line 203
    invoke-virtual {v7, v15}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v7

    .line 207
    sget-object v15, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 208
    .line 209
    if-ne v14, v15, :cond_8

    .line 210
    .line 211
    if-eqz v7, :cond_8

    .line 212
    .line 213
    move v13, v5

    .line 214
    :cond_8
    invoke-static {v14}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 215
    .line 216
    .line 217
    goto :goto_6

    .line 218
    :catch_0
    invoke-virtual {v0}, Lcom/apple/android/music/model/Playlist;->getTitle()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    invoke-static {v14}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    goto :goto_6

    .line 225
    :cond_9
    move/from16 p7, v7

    .line 226
    .line 227
    :goto_6
    move/from16 v7, p7

    .line 228
    .line 229
    goto :goto_5

    .line 230
    :cond_a
    move/from16 p7, v7

    .line 231
    .line 232
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isUserCreatedPlaylist()Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    if-eqz v0, :cond_b

    .line 237
    .line 238
    if-nez v13, :cond_b

    .line 239
    .line 240
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 241
    .line 242
    goto :goto_7

    .line 243
    :cond_b
    move-object/from16 v0, p10

    .line 244
    .line 245
    :goto_7
    move-object v7, v0

    .line 246
    goto :goto_8

    .line 247
    :cond_c
    move/from16 p7, v7

    .line 248
    .line 249
    move-object/from16 v7, p10

    .line 250
    .line 251
    :goto_8
    invoke-static/range {p2 .. p3}, Lq8/G0;->h(Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    if-nez v0, :cond_d

    .line 256
    .line 257
    if-nez v3, :cond_e

    .line 258
    .line 259
    if-eqz v2, :cond_e

    .line 260
    .line 261
    array-length v0, v2

    .line 262
    if-le v0, v5, :cond_e

    .line 263
    .line 264
    :cond_d
    move-object v1, v4

    .line 265
    move v4, v6

    .line 266
    goto :goto_9

    .line 267
    :cond_e
    move-object/from16 v2, p2

    .line 268
    .line 269
    move-object/from16 v5, p4

    .line 270
    .line 271
    move-object v1, v4

    .line 272
    move v4, v6

    .line 273
    move-object v0, v8

    .line 274
    move-object/from16 v6, p8

    .line 275
    .line 276
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/common/G;->f(Lq8/w0;Lcom/apple/android/music/common/b;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;ILj7/a;Lq8/G0$c;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 277
    .line 278
    .line 279
    goto/16 :goto_b

    .line 280
    .line 281
    :goto_9
    if-eqz v2, :cond_f

    .line 282
    .line 283
    array-length v0, v2

    .line 284
    if-lez v0, :cond_f

    .line 285
    .line 286
    new-instance v0, Ljava/util/HashSet;

    .line 287
    .line 288
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 289
    .line 290
    .line 291
    move-result-object v6

    .line 292
    invoke-direct {v0, v6}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    .line 296
    .line 297
    .line 298
    move-result v0

    .line 299
    if-gt v0, v5, :cond_f

    .line 300
    .line 301
    array-length v0, v2

    .line 302
    const/4 v5, 0x2

    .line 303
    if-le v0, v5, :cond_f

    .line 304
    .line 305
    aget-object v0, v2, p7

    .line 306
    .line 307
    filled-new-array {v0}, [Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    move-object/from16 v6, p8

    .line 312
    .line 313
    move-object v2, v0

    .line 314
    goto :goto_a

    .line 315
    :cond_f
    move-object/from16 v6, p8

    .line 316
    .line 317
    :goto_a
    invoke-static {v1, v2, v3, v4, v6}, Lcom/apple/android/music/common/G;->e(Lcom/apple/android/music/common/b;[Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;ILq8/G0$c;)V

    .line 318
    .line 319
    .line 320
    goto :goto_b

    .line 321
    :cond_10
    move-object/from16 v2, p2

    .line 322
    .line 323
    if-eqz v2, :cond_12

    .line 324
    .line 325
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 326
    .line 327
    .line 328
    move-result v1

    .line 329
    if-nez v1, :cond_12

    .line 330
    .line 331
    instance-of v1, v0, Landroid/widget/ImageView;

    .line 332
    .line 333
    if-eqz v1, :cond_12

    .line 334
    .line 335
    const/4 v1, 0x0

    .line 336
    cmpl-float v1, p9, v1

    .line 337
    .line 338
    if-lez v1, :cond_11

    .line 339
    .line 340
    invoke-static {v0}, Lcom/bumptech/glide/c;->e(Landroid/view/View;)Lcom/bumptech/glide/l;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-virtual {v1, v2}, Lcom/bumptech/glide/l;->s(Ljava/lang/String;)Lcom/bumptech/glide/k;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    new-instance v2, LRc/z;

    .line 349
    .line 350
    invoke-static/range {p9 .. p9}, Ljava/lang/Math;->round(F)I

    .line 351
    .line 352
    .line 353
    move-result v3

    .line 354
    invoke-direct {v2, v3}, LRc/z;-><init>(I)V

    .line 355
    .line 356
    .line 357
    new-instance v3, Lad/h;

    .line 358
    .line 359
    invoke-direct {v3}, Lad/h;-><init>()V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v3, v2, v5}, Lad/a;->E(LIc/m;Z)Lad/a;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    check-cast v2, Lad/h;

    .line 367
    .line 368
    invoke-virtual {v1, v2}, Lcom/bumptech/glide/k;->J(Lad/a;)Lcom/bumptech/glide/k;

    .line 369
    .line 370
    .line 371
    move-result-object v1

    .line 372
    check-cast v0, Landroid/widget/ImageView;

    .line 373
    .line 374
    invoke-virtual {v1, v0}, Lcom/bumptech/glide/k;->O(Landroid/widget/ImageView;)V

    .line 375
    .line 376
    .line 377
    return-void

    .line 378
    :cond_11
    invoke-static {v0}, Lcom/bumptech/glide/c;->e(Landroid/view/View;)Lcom/bumptech/glide/l;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    invoke-virtual {v1, v2}, Lcom/bumptech/glide/l;->s(Ljava/lang/String;)Lcom/bumptech/glide/k;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    check-cast v0, Landroid/widget/ImageView;

    .line 387
    .line 388
    invoke-virtual {v1, v0}, Lcom/bumptech/glide/k;->O(Landroid/widget/ImageView;)V

    .line 389
    .line 390
    .line 391
    :cond_12
    :goto_b
    return-void
.end method

.method public static n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V
    .locals 15

    .line 1
    move-object/from16 v5, p1

    .line 2
    .line 3
    move-object/from16 v0, p3

    .line 4
    .line 5
    move-object/from16 v1, p4

    .line 6
    .line 7
    move-object/from16 v2, p7

    .line 8
    .line 9
    move/from16 v3, p9

    .line 10
    .line 11
    invoke-static {v5}, Li7/k;->a(Landroid/view/View;)Li7/k$a;

    .line 12
    .line 13
    .line 14
    instance-of v4, v5, Lcom/apple/android/music/common/CustomImageView;

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    move-object v4, v5

    .line 19
    check-cast v4, Lcom/apple/android/music/common/CustomImageView;

    .line 20
    .line 21
    invoke-virtual {v4}, Lcom/apple/android/music/common/CustomImageView;->k()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget-object v4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 26
    .line 27
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-static {v4}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)LXc/i;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    invoke-virtual {v6, v4}, LXc/i;->c(Landroid/content/Context;)Lcom/bumptech/glide/l;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    new-instance v6, Lcom/bumptech/glide/l$b;

    .line 43
    .line 44
    invoke-direct {v6, v5}, Lbd/d;-><init>(Landroid/view/View;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v4, v6}, Lcom/bumptech/glide/l;->n(Lbd/i;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    const v7, 0x7f0a03dd

    .line 51
    .line 52
    .line 53
    invoke-virtual {v5, v7}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    instance-of v6, v4, LAh/b;

    .line 58
    .line 59
    if-eqz v6, :cond_1

    .line 60
    .line 61
    check-cast v4, LAh/b;

    .line 62
    .line 63
    invoke-interface {v4}, LAh/b;->dispose()V

    .line 64
    .line 65
    .line 66
    :cond_1
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    const/16 v6, 0x8

    .line 71
    .line 72
    if-ne v4, v6, :cond_2

    .line 73
    .line 74
    goto/16 :goto_8

    .line 75
    .line 76
    :cond_2
    instance-of v4, v5, Lcom/apple/android/music/common/b;

    .line 77
    .line 78
    if-eqz v4, :cond_11

    .line 79
    .line 80
    move-object v4, v5

    .line 81
    check-cast v4, Lcom/apple/android/music/common/b;

    .line 82
    .line 83
    const/4 v6, 0x0

    .line 84
    invoke-interface {v4, v6}, Lcom/apple/android/music/common/b;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 85
    .line 86
    .line 87
    const/4 v8, 0x1

    .line 88
    const/4 v9, 0x0

    .line 89
    if-eqz v2, :cond_4

    .line 90
    .line 91
    sget-object v10, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 92
    .line 93
    if-ne v2, v10, :cond_3

    .line 94
    .line 95
    invoke-interface {v4, v8}, Lcom/apple/android/music/common/b;->setCircularImage(Z)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v5, v8}, Landroid/view/View;->setClipToOutline(Z)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    invoke-interface {v4, v9}, Lcom/apple/android/music/common/b;->setCircularImage(Z)V

    .line 103
    .line 104
    .line 105
    :cond_4
    :goto_1
    if-nez p10, :cond_6

    .line 106
    .line 107
    if-eqz p8, :cond_5

    .line 108
    .line 109
    invoke-virtual/range {p8 .. p8}, Ljava/lang/Integer;->intValue()I

    .line 110
    .line 111
    .line 112
    move-result v10

    .line 113
    goto :goto_2

    .line 114
    :cond_5
    invoke-interface {p0, v3}, Lq8/w0;->t(I)I

    .line 115
    .line 116
    .line 117
    move-result v10

    .line 118
    goto :goto_2

    .line 119
    :cond_6
    move v10, v9

    .line 120
    :goto_2
    const/4 v11, 0x6

    .line 121
    if-nez v2, :cond_8

    .line 122
    .line 123
    if-eq v3, v11, :cond_7

    .line 124
    .line 125
    const/16 v2, 0xb

    .line 126
    .line 127
    if-eq v3, v2, :cond_7

    .line 128
    .line 129
    const/16 v2, 0x25

    .line 130
    .line 131
    if-eq v3, v2, :cond_7

    .line 132
    .line 133
    const/16 v2, 0x2d

    .line 134
    .line 135
    if-eq v3, v2, :cond_7

    .line 136
    .line 137
    invoke-interface {v4, v9}, Lcom/apple/android/music/common/b;->setCircularImage(Z)V

    .line 138
    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_7
    invoke-interface {v4, v8}, Lcom/apple/android/music/common/b;->setCircularImage(Z)V

    .line 142
    .line 143
    .line 144
    :cond_8
    :goto_3
    const/4 v2, 0x0

    .line 145
    if-eqz p2, :cond_a

    .line 146
    .line 147
    if-nez p6, :cond_9

    .line 148
    .line 149
    invoke-static {v3}, Lcom/apple/android/music/common/G;->b(I)Lj7/a;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    goto :goto_4

    .line 154
    :cond_9
    move-object/from16 v0, p6

    .line 155
    .line 156
    :goto_4
    const/4 v1, 0x0

    .line 157
    sget-object v3, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 158
    .line 159
    move-object/from16 p3, p0

    .line 160
    .line 161
    move-object/from16 p5, p2

    .line 162
    .line 163
    move-object/from16 p8, v0

    .line 164
    .line 165
    move-object/from16 p6, v1

    .line 166
    .line 167
    move-object/from16 p9, v2

    .line 168
    .line 169
    move-object/from16 p10, v3

    .line 170
    .line 171
    move-object/from16 p4, v4

    .line 172
    .line 173
    move/from16 p7, v10

    .line 174
    .line 175
    invoke-static/range {p3 .. p10}, Lcom/apple/android/music/common/G;->f(Lq8/w0;Lcom/apple/android/music/common/b;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;ILj7/a;Lq8/G0$c;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 176
    .line 177
    .line 178
    return-void

    .line 179
    :cond_a
    move-object v14, v4

    .line 180
    move-object v4, v2

    .line 181
    move-object v2, v14

    .line 182
    if-eqz v0, :cond_b

    .line 183
    .line 184
    invoke-static {v2, v0, v6, v10, v4}, Lcom/apple/android/music/common/G;->e(Lcom/apple/android/music/common/b;[Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;ILq8/G0$c;)V

    .line 185
    .line 186
    .line 187
    return-void

    .line 188
    :cond_b
    new-array v0, v8, [Ljava/lang/String;

    .line 189
    .line 190
    if-ne v3, v11, :cond_c

    .line 191
    .line 192
    :try_start_0
    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 193
    .line 194
    .line 195
    move-result-wide v11

    .line 196
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbumArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 197
    .line 198
    sget-object v8, LM6/d$b;->ID_TYPE_STORE_ID:LM6/d$b;

    .line 199
    .line 200
    new-instance v13, LM6/d;

    .line 201
    .line 202
    invoke-direct {v13, v1, v8, v11, v12}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 203
    .line 204
    .line 205
    invoke-static {v11, v12}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    invoke-static {v13, v1}, Lcom/apple/android/music/common/G;->c(LM6/d;Ljava/lang/String;)LMh/l;

    .line 210
    .line 211
    .line 212
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_1

    .line 213
    :try_start_1
    aput-object v6, v0, v9
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 214
    .line 215
    :catch_0
    move-object v6, v1

    .line 216
    goto :goto_6

    .line 217
    :cond_c
    if-eqz v1, :cond_e

    .line 218
    .line 219
    if-eqz p5, :cond_d

    .line 220
    .line 221
    invoke-static {v3}, Lcom/apple/android/music/data/storeplatform/ContentTypeToMediaLibraryEntityType;->mapContentTypeToEntityType(I)Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 222
    .line 223
    .line 224
    move-result-object v6

    .line 225
    invoke-static {v6, v1}, LM6/d;->b(Lcom/apple/android/medialibrary/library/MediaLibrary$e;Ljava/lang/String;)LM6/d;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    goto :goto_5

    .line 230
    :cond_d
    invoke-static {v3}, Lcom/apple/android/music/data/storeplatform/ContentTypeToMediaLibraryEntityType;->mapContentTypeToEntityType(I)Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    sget-object v8, LM6/d$b;->ID_TYPE_STORE_CLOUD_ID:LM6/d$b;

    .line 235
    .line 236
    new-instance v11, LM6/d;

    .line 237
    .line 238
    invoke-direct {v11, v6, v8, v1}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    move-object v6, v11

    .line 242
    :goto_5
    invoke-static {v6, v1}, Lcom/apple/android/music/common/G;->c(LM6/d;Ljava/lang/String;)LMh/l;

    .line 243
    .line 244
    .line 245
    move-result-object v6

    .line 246
    aput-object v1, v0, v9

    .line 247
    .line 248
    :catch_1
    :cond_e
    :goto_6
    if-eqz v6, :cond_f

    .line 249
    .line 250
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-virtual {v6, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 255
    .line 256
    .line 257
    move-result-object v8

    .line 258
    move-object v1, v0

    .line 259
    new-instance v0, Lq8/E0;

    .line 260
    .line 261
    move-object v4, p0

    .line 262
    move-object/from16 v2, p6

    .line 263
    .line 264
    move v6, v10

    .line 265
    invoke-direct/range {v0 .. v6}, Lq8/E0;-><init>([Ljava/lang/String;Lj7/a;ILq8/w0;Landroid/view/View;I)V

    .line 266
    .line 267
    .line 268
    move-object v9, v0

    .line 269
    new-instance v0, Lq8/F0;

    .line 270
    .line 271
    move-object v3, p0

    .line 272
    move-object/from16 v4, p1

    .line 273
    .line 274
    move-object/from16 v5, p2

    .line 275
    .line 276
    move-object/from16 v1, p6

    .line 277
    .line 278
    move/from16 v2, p9

    .line 279
    .line 280
    invoke-direct/range {v0 .. v6}, Lq8/F0;-><init>(Lj7/a;ILq8/w0;Landroid/view/View;Ljava/lang/String;I)V

    .line 281
    .line 282
    .line 283
    move-object v5, v4

    .line 284
    invoke-virtual {v8, v9, v0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    invoke-virtual {v5, v7, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    goto :goto_8

    .line 292
    :cond_f
    move v6, v10

    .line 293
    if-nez p6, :cond_10

    .line 294
    .line 295
    invoke-static/range {p9 .. p9}, Lcom/apple/android/music/common/G;->b(I)Lj7/a;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    goto :goto_7

    .line 300
    :cond_10
    move-object/from16 v0, p6

    .line 301
    .line 302
    :goto_7
    const/4 v1, 0x0

    .line 303
    sget-object v3, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 304
    .line 305
    move-object/from16 p3, p0

    .line 306
    .line 307
    move-object/from16 p5, p2

    .line 308
    .line 309
    move-object/from16 p8, v0

    .line 310
    .line 311
    move-object/from16 p6, v1

    .line 312
    .line 313
    move-object/from16 p4, v2

    .line 314
    .line 315
    move-object/from16 p10, v3

    .line 316
    .line 317
    move-object/from16 p9, v4

    .line 318
    .line 319
    move/from16 p7, v6

    .line 320
    .line 321
    invoke-static/range {p3 .. p10}, Lcom/apple/android/music/common/G;->f(Lq8/w0;Lcom/apple/android/music/common/b;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;ILj7/a;Lq8/G0$c;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 322
    .line 323
    .line 324
    goto :goto_8

    .line 325
    :cond_11
    move-object/from16 p0, p2

    .line 326
    .line 327
    if-eqz p0, :cond_12

    .line 328
    .line 329
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    if-nez v0, :cond_12

    .line 334
    .line 335
    instance-of v0, v5, Landroid/widget/ImageView;

    .line 336
    .line 337
    if-eqz v0, :cond_12

    .line 338
    .line 339
    invoke-static {v5}, Lcom/bumptech/glide/c;->e(Landroid/view/View;)Lcom/bumptech/glide/l;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/l;->s(Ljava/lang/String;)Lcom/bumptech/glide/k;

    .line 344
    .line 345
    .line 346
    move-result-object p0

    .line 347
    move-object v0, v5

    .line 348
    check-cast v0, Landroid/widget/ImageView;

    .line 349
    .line 350
    invoke-virtual {p0, v0}, Lcom/bumptech/glide/k;->O(Landroid/widget/ImageView;)V

    .line 351
    .line 352
    .line 353
    :cond_12
    :goto_8
    return-void
.end method

.method public static o(Landroid/view/View;Ljava/lang/String;)V
    .locals 8

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    check-cast v1, Lcom/apple/android/music/common/CustomImageView;

    .line 5
    .line 6
    sget-object v7, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 7
    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v0, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    move-object v2, p1

    .line 14
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/common/G;->f(Lq8/w0;Lcom/apple/android/music/common/b;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;ILj7/a;Lq8/G0$c;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    move-object p1, p0

    .line 19
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const v0, 0x7f080833

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/CustomImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public static p(Landroid/view/View;F)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v1, p1, v0

    .line 3
    .line 4
    if-ltz v1, :cond_0

    .line 5
    .line 6
    invoke-static {p0, p1, v0}, Lq8/G0;->r(Landroid/view/View;FF)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public static q(Landroid/view/View;F)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 3
    .line 4
    if-ltz v0, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    instance-of v1, v1, Lcom/apple/android/music/common/P0;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/apple/android/music/common/P0;

    .line 25
    .line 26
    invoke-interface {v1}, Lcom/apple/android/music/common/P0;->useWidescreenLayout()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    sget v1, Lcom/apple/android/music/utils/f1;->a:I

    .line 33
    .line 34
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 35
    .line 36
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iget v1, v1, Landroid/content/res/Configuration;->orientation:I

    .line 49
    .line 50
    const/4 v2, 0x2

    .line 51
    if-ne v1, v2, :cond_0

    .line 52
    .line 53
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget p1, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 58
    .line 59
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iget v1, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 64
    .line 65
    sub-int/2addr p1, v1

    .line 66
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    int-to-float p1, p1

    .line 71
    const/high16 v1, 0x40000000    # 2.0f

    .line 72
    .line 73
    div-float/2addr p1, v1

    .line 74
    :cond_0
    float-to-int p1, p1

    .line 75
    iput p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 76
    .line 77
    iput p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 78
    .line 79
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 80
    .line 81
    .line 82
    :cond_1
    return-void
.end method

.method public static r(Landroid/view/View;FF)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/apple/android/music/common/P0;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/apple/android/music/common/P0;

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/apple/android/music/common/P0;->useWidescreenLayout()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    sget p2, Lcom/apple/android/music/utils/f1;->a:I

    .line 22
    .line 23
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    iget p2, p2, Landroid/content/res/Configuration;->orientation:I

    .line 38
    .line 39
    const/4 v0, 0x2

    .line 40
    if-ne p2, v0, :cond_0

    .line 41
    .line 42
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iget p1, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 47
    .line 48
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    iget p2, p2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 53
    .line 54
    sub-int/2addr p1, p2

    .line 55
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    div-int/2addr p1, v0

    .line 60
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    invoke-virtual {p0, p1, p2, p1, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_0
    float-to-int p1, p1

    .line 73
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    invoke-virtual {p0, p1, p2, p1, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_1
    float-to-int p1, p2

    .line 86
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-virtual {p0, p1, p2, p1, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public static s(Landroid/widget/TextView;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lq8/G0;->F(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p0, p1}, Lq8/G0;->u(Landroid/widget/TextView;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    goto :goto_2

    .line 5
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v1}, LF9/o;->u(I)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {}, Lja/L0;->d()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x1

    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-nez v4, :cond_2

    .line 25
    .line 26
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    sget-object v5, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 31
    .line 32
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 40
    .line 41
    .line 42
    move-result-wide v6

    .line 43
    iget-object v4, v4, Lgc/d;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 44
    .line 45
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    check-cast v8, Lgc/d$c;

    .line 50
    .line 51
    if-eqz v8, :cond_1

    .line 52
    .line 53
    iget-wide v9, v8, Lgc/d$c;->b:J

    .line 54
    .line 55
    sub-long v9, v6, v9

    .line 56
    .line 57
    const-wide/16 v11, 0x3e8

    .line 58
    .line 59
    cmp-long v9, v9, v11

    .line 60
    .line 61
    if-gez v9, :cond_1

    .line 62
    .line 63
    iget-boolean v4, v8, Lgc/d$c;->a:Z

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    invoke-static {v5}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    new-instance v8, Lgc/d$c;

    .line 71
    .line 72
    invoke-direct {v8, v6, v7, v5}, Lgc/d$c;-><init>(JZ)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4, v8}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    move v4, v5

    .line 79
    :goto_0
    if-nez v4, :cond_2

    .line 80
    .line 81
    move v4, v3

    .line 82
    goto :goto_1

    .line 83
    :cond_2
    move v4, v0

    .line 84
    :goto_1
    if-eqz v1, :cond_3

    .line 85
    .line 86
    if-nez v2, :cond_3

    .line 87
    .line 88
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_4

    .line 93
    .line 94
    :cond_3
    if-nez v4, :cond_4

    .line 95
    .line 96
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isAvailable()Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-nez p1, :cond_5

    .line 101
    .line 102
    :cond_4
    move v0, v3

    .line 103
    :cond_5
    :goto_2
    invoke-static {p0, v0}, Lq8/G0;->u(Landroid/widget/TextView;Z)V

    .line 104
    .line 105
    .line 106
    return-void
.end method

.method public static u(Landroid/widget/TextView;Z)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getTextColors()Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, -0x101009e

    .line 6
    .line 7
    .line 8
    filled-new-array {v1}, [I

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-virtual {v0, v1, v2}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x1

    .line 26
    if-eq v1, v2, :cond_0

    .line 27
    .line 28
    move v2, v4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v2, v3

    .line 31
    :goto_0
    if-eqz p1, :cond_5

    .line 32
    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    invoke-static {v1}, Lcom/apple/android/music/utils/F;->g(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-static {p1}, Lcom/apple/android/music/utils/F;->g(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    invoke-static {v1}, Lcom/apple/android/music/utils/F;->g(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    invoke-static {p1}, Lcom/apple/android/music/utils/F;->g(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    const v0, 0xffffff

    .line 85
    .line 86
    .line 87
    and-int/2addr p1, v0

    .line 88
    const/high16 v0, 0x4c000000    # 3.3554432E7f

    .line 89
    .line 90
    or-int v1, p1, v0

    .line 91
    .line 92
    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    invoke-static {v1}, Lcom/apple/android/music/utils/F;->g(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    :goto_1
    instance-of p1, p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 106
    .line 107
    if-eqz p1, :cond_b

    .line 108
    .line 109
    move-object p1, p0

    .line 110
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 111
    .line 112
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/CustomTextView;->getExplicitBadgeColor()Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    if-eqz v0, :cond_3

    .line 117
    .line 118
    iget-boolean v2, p1, Lcom/apple/android/music/common/views/CustomTextView;->k:Z

    .line 119
    .line 120
    if-nez v2, :cond_3

    .line 121
    .line 122
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    const v1, 0x3e99999a    # 0.3f

    .line 127
    .line 128
    .line 129
    invoke-static {v1, v0}, Lcom/apple/android/music/utils/F;->e(FI)I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    invoke-static {v0}, Lcom/apple/android/music/utils/F;->g(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/views/CustomTextView;->setExplicitBadgeColor(Ljava/lang/Integer;)V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :cond_3
    if-nez v0, :cond_4

    .line 152
    .line 153
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/views/CustomTextView;->setExplicitBadgeColor(Ljava/lang/Integer;)V

    .line 165
    .line 166
    .line 167
    return-void

    .line 168
    :cond_4
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :cond_5
    if-eqz v2, :cond_7

    .line 177
    .line 178
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-nez p1, :cond_6

    .line 183
    .line 184
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    invoke-static {v1}, Lcom/apple/android/music/utils/F;->g(I)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    invoke-static {p1}, Lcom/apple/android/music/utils/F;->g(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0, v4}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 202
    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_6
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    invoke-static {v1}, Lcom/apple/android/music/utils/F;->g(I)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 216
    .line 217
    .line 218
    move-result p1

    .line 219
    invoke-static {p1}, Lcom/apple/android/music/utils/F;->g(I)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    goto :goto_2

    .line 223
    :cond_7
    invoke-virtual {p0}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 224
    .line 225
    .line 226
    move-result p1

    .line 227
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    if-eq p1, v1, :cond_8

    .line 232
    .line 233
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 234
    .line 235
    .line 236
    move-result p1

    .line 237
    const/high16 v0, -0x1000000

    .line 238
    .line 239
    or-int/2addr p1, v0

    .line 240
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    invoke-static {p1}, Lcom/apple/android/music/utils/F;->g(I)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    :cond_8
    :goto_2
    instance-of p1, p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 254
    .line 255
    if-eqz p1, :cond_b

    .line 256
    .line 257
    move-object p1, p0

    .line 258
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 259
    .line 260
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/CustomTextView;->getExplicitBadgeColor()Ljava/lang/Integer;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    if-eqz v0, :cond_9

    .line 265
    .line 266
    iget-boolean v1, p1, Lcom/apple/android/music/common/views/CustomTextView;->k:Z

    .line 267
    .line 268
    if-eqz v1, :cond_9

    .line 269
    .line 270
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 271
    .line 272
    .line 273
    move-result-object p0

    .line 274
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 278
    .line 279
    .line 280
    move-result p0

    .line 281
    invoke-static {p0}, Lcom/apple/android/music/utils/F;->g(I)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/views/CustomTextView;->setExplicitBadgeColor(Ljava/lang/Integer;)V

    .line 285
    .line 286
    .line 287
    return-void

    .line 288
    :cond_9
    if-nez v0, :cond_a

    .line 289
    .line 290
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 291
    .line 292
    .line 293
    move-result-object p0

    .line 294
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    const/4 p0, 0x0

    .line 298
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/views/CustomTextView;->setExplicitBadgeColor(Ljava/lang/Integer;)V

    .line 299
    .line 300
    .line 301
    return-void

    .line 302
    :cond_a
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 303
    .line 304
    .line 305
    move-result-object p0

    .line 306
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    :cond_b
    return-void
.end method

.method public static v(Landroid/view/View;F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 3
    .line 4
    if-lez v0, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    float-to-int p1, p1

    .line 13
    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 14
    .line 15
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 22
    .line 23
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    return-void
.end method

.method public static w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x2b

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const v2, 0x7f1406df

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const v0, 0x7f140115

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    new-instance v0, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const v1, 0x7f140523

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 94
    .line 95
    .line 96
    :cond_2
    return-void
.end method

.method public static x(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 20
    .line 21
    int-to-float v1, v1

    .line 22
    const/high16 v2, 0x40400000    # 3.0f

    .line 23
    .line 24
    div-float/2addr v1, v2

    .line 25
    float-to-int v1, v1

    .line 26
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public static y(Landroid/view/View;F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public static z(Landroid/view/View;F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
