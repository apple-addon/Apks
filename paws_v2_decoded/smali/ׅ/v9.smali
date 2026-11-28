.class public final synthetic Lׅ/v9;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/v9;->B:I

    iput-object p3, p0, Lׅ/v9;->X:Ljava/lang/Object;

    iput p1, p0, Lׅ/v9;->A:I

    iput-object p4, p0, Lׅ/v9;->x:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/yq1;Landroid/widget/ListView;I)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, Lׅ/v9;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/v9;->X:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/v9;->x:Ljava/lang/Object;

    iput p3, p0, Lׅ/v9;->A:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 52

    move-object/from16 v1, p0

    iget v0, v1, Lׅ/v9;->B:I

    const/16 v2, 0x1d

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, Lׅ/v9;->X:Ljava/lang/Object;

    check-cast v0, Lׅ/ko1;

    iget v2, v1, Lׅ/v9;->A:I

    iget-object v6, v1, Lׅ/v9;->x:Ljava/lang/Object;

    check-cast v6, Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 1
    iget-boolean v0, v0, Lׅ/yq1;->с:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    if-ne v2, v4, :cond_1

    const v0, 0x7f0808c5

    .line 2
    invoke-virtual {v6, v0}, Landroid/preference/Preference;->setTitle(I)V

    .line 3
    invoke-virtual {v6, v4}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 4
    invoke-virtual {v6, v5}, Landroid/preference/Preference;->setEnabled(Z)V

    goto :goto_0

    :cond_1
    if-ne v2, v3, :cond_2

    .line 5
    invoke-virtual {v6, v4}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    const v0, 0x7f0808c6

    .line 6
    invoke-virtual {v6, v0}, Landroid/preference/Preference;->setTitle(I)V

    .line 7
    invoke-virtual {v6, v5}, Landroid/preference/Preference;->setEnabled(Z)V

    goto :goto_0

    :cond_2
    if-nez v2, :cond_3

    .line 8
    invoke-virtual {v6, v5}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    const v0, 0x7f0806c0

    .line 9
    invoke-virtual {v6, v0}, Landroid/preference/Preference;->setTitle(I)V

    .line 10
    invoke-virtual {v6, v4}, Landroid/preference/Preference;->setEnabled(Z)V

    :cond_3
    :goto_0
    return-void

    .line 11
    :pswitch_0
    iget-object v0, v1, Lׅ/v9;->X:Ljava/lang/Object;

    check-cast v0, Lׅ/yq1;

    iget-object v6, v1, Lׅ/v9;->x:Ljava/lang/Object;

    check-cast v6, Landroid/widget/ListView;

    iget v7, v1, Lׅ/v9;->A:I

    .line 12
    iget-boolean v8, v0, Lׅ/yq1;->с:Z

    if-eqz v8, :cond_4

    goto :goto_3

    .line 13
    :cond_4
    invoke-virtual {v6}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    move-result v8

    .line 14
    invoke-virtual {v6}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v9

    add-int/2addr v9, v8

    sub-int/2addr v9, v4

    if-ge v7, v8, :cond_5

    if-gt v7, v9, :cond_8

    :cond_5
    sub-int/2addr v7, v8

    .line 15
    invoke-virtual {v6, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v6

    if-eqz v6, :cond_8

    .line 16
    invoke-virtual {v6}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v7

    if-nez v7, :cond_6

    .line 17
    new-instance v7, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v7}, Landroid/graphics/drawable/ColorDrawable;-><init>()V

    .line 18
    :cond_6
    :try_start_0
    iget-object v8, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    const v9, 0x101042c

    filled-new-array {v9}, [I

    move-result-object v9

    invoke-virtual {v8, v9}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v8

    .line 19
    invoke-virtual {v8, v5, v5}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v9

    if-eqz v9, :cond_7

    .line 20
    new-instance v9, Landroid/graphics/drawable/TransitionDrawable;

    new-instance v10, Landroid/graphics/drawable/ColorDrawable;

    invoke-virtual {v8, v5, v5}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v11

    invoke-direct {v10, v11}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    new-array v3, v3, [Landroid/graphics/drawable/Drawable;

    aput-object v7, v3, v5

    aput-object v10, v3, v4

    invoke-direct {v9, v3}, Landroid/graphics/drawable/TransitionDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 21
    invoke-virtual {v6, v9}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/16 v3, 0xfa

    .line 22
    invoke-virtual {v9, v3}, Landroid/graphics/drawable/TransitionDrawable;->startTransition(I)V

    .line 23
    iget-object v3, v0, Lׅ/yq1;->B:Landroid/os/Handler;

    new-instance v4, Lׅ/ka;

    invoke-direct {v4, v0, v2, v9}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    const-wide/16 v5, 0x15e

    invoke-virtual {v3, v4, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    .line 24
    :cond_7
    :goto_1
    invoke-virtual {v8}, Landroid/content/res/TypedArray;->recycle()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    .line 25
    :goto_2
    const-string v2, "SettingsHelperBase"

    const-string v3, ""

    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_8
    :goto_3
    return-void

    .line 26
    :pswitch_1
    iget-object v0, v1, Lׅ/v9;->X:Ljava/lang/Object;

    check-cast v0, Lׅ/zz;

    iget v2, v1, Lׅ/v9;->A:I

    iget-object v3, v1, Lׅ/v9;->x:Ljava/lang/Object;

    .line 27
    iget-object v0, v0, Lׅ/zz;->A:Ljava/lang/Object;

    check-cast v0, Lׅ/z71;

    invoke-interface {v0, v2, v3}, Lׅ/z71;->у(ILjava/lang/Object;)V

    return-void

    .line 28
    :pswitch_2
    iget-object v0, v1, Lׅ/v9;->X:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;

    iget v0, v1, Lׅ/v9;->A:I

    iget-object v7, v1, Lׅ/v9;->x:Ljava/lang/Object;

    move-object v14, v7

    check-cast v14, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;

    sget-object v7, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->N:[Ljava/lang/String;

    .line 29
    invoke-virtual {v6}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v7

    if-eqz v7, :cond_75

    iget-boolean v7, v6, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->I:Z

    if-nez v7, :cond_75

    iget-object v15, v6, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->w:Lcom/maxmpz/widget/base/DialogBehavior;

    if-eqz v15, :cond_75

    .line 30
    iget v7, v15, Lcom/maxmpz/widget/base/DialogBehavior;->f:I

    if-ne v7, v3, :cond_75

    if-nez v15, :cond_9

    goto/16 :goto_5e

    .line 31
    :cond_9
    iget-object v12, v15, Lׅ/zb;->B:Landroid/app/Activity;

    const/16 v16, 0x0

    if-eqz v14, :cond_a

    .line 32
    iget-object v7, v14, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->Х:[I

    move-object/from16 v17, v7

    goto :goto_4

    :cond_a
    move-object/from16 v17, v16

    :goto_4
    if-eqz v14, :cond_b

    .line 33
    iget-object v7, v14, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->у:[D

    move-object/from16 v18, v7

    goto :goto_5

    :cond_b
    move-object/from16 v18, v16

    :goto_5
    if-eqz v14, :cond_c

    .line 34
    iget-object v7, v14, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->К:[B

    goto :goto_6

    :cond_c
    move-object/from16 v7, v16

    :goto_6
    if-nez v0, :cond_d

    if-eqz v14, :cond_d

    if-eqz v17, :cond_d

    if-eqz v18, :cond_d

    if-nez v7, :cond_e

    :cond_d
    move-object v1, v15

    const/4 v8, 0x0

    goto/16 :goto_5c

    .line 35
    :cond_e
    iput-object v14, v6, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->E:Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;

    const v0, 0x7f0d047f

    .line 36
    invoke-virtual {v6, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Lcom/maxmpz/widget/base/FastLayout;

    const/16 v19, 0x17

    const/16 v20, 0x21

    const/16 v21, 0x15

    if-nez v7, :cond_f

    goto :goto_7

    :cond_f
    const v10, 0x7f0d0487

    .line 37
    invoke-virtual {v6, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v10

    move-object/from16 v22, v10

    check-cast v22, Lcom/maxmpz/widget/base/FastLayout;

    if-nez v22, :cond_10

    goto :goto_7

    :cond_10
    const v10, 0x7f0d0427

    .line 38
    invoke-virtual {v6, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v10

    move-object/from16 v23, v10

    check-cast v23, Lcom/maxmpz/widget/base/FastLayout;

    if-nez v23, :cond_11

    goto :goto_7

    :cond_11
    const v10, 0x7f0d0481

    .line 39
    invoke-virtual {v6, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v10

    move-object/from16 v24, v10

    check-cast v24, Lcom/maxmpz/widget/base/FastLayout;

    if-nez v24, :cond_12

    :goto_7
    move-object/from16 v26, v12

    move-object/from16 v27, v15

    const/16 v33, 0x1c

    const/16 v36, 0x20

    const/16 v37, 0x8

    goto/16 :goto_58

    .line 40
    :cond_12
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v10

    const v11, 0x7f080361

    .line 41
    invoke-virtual {v10, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v26

    const/4 v11, 0x5

    .line 42
    aget v31, v17, v11

    and-int/lit8 v25, v31, 0x2

    if-eqz v25, :cond_13

    const/16 v32, 0x1

    :goto_8
    const/16 v33, 0x1c

    goto :goto_9

    :cond_13
    const/16 v32, 0x0

    goto :goto_8

    .line 43
    :goto_9
    aget v0, v17, v3

    const/16 v34, 0x1d

    const/16 v35, 0x3

    .line 44
    aget v2, v17, v35

    .line 45
    aget-wide v8, v18, v21

    double-to-int v8, v8

    .line 46
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    iget-object v11, v14, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->A:Ljava/lang/String;

    if-eqz v11, :cond_15

    .line 48
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v25

    if-nez v25, :cond_14

    goto :goto_a

    :cond_14
    invoke-static {v11}, Lcom/maxmpz/utils/TUtils;->у(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v11, ", "

    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_15
    :goto_a
    and-int/lit8 v39, v31, 0x1

    if-eqz v39, :cond_16

    const v11, 0x7f0800a0

    goto :goto_b

    :cond_16
    const v11, 0x7f0800a1

    .line 49
    :goto_b
    invoke-virtual {v10, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    .line 51
    iget-object v13, v6, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->M:Landroid/view/LayoutInflater;

    const v3, 0x7f04004c

    invoke-virtual {v13, v3, v7, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v3

    const v13, 0x7f0d045a

    .line 52
    invoke-virtual {v3, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Landroid/widget/TextView;

    invoke-virtual {v13, v11}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 53
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v11

    iget v13, v6, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->v:I

    invoke-static {v11, v13}, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->getFileTypeIcon(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v11

    if-eqz v11, :cond_17

    const v13, 0x7f0d0479

    .line 54
    invoke-virtual {v3, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Landroid/widget/ImageView;

    .line 55
    invoke-virtual {v13, v11}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 56
    invoke-virtual {v13, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 57
    :cond_17
    invoke-virtual {v7, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    const/16 v3, 0x11

    const/16 v42, 0x0

    .line 58
    aget-wide v4, v18, v3

    const v11, 0x7f080081

    const-wide/16 v43, 0x0

    .line 59
    const-string v13, "-"

    if-eqz v32, :cond_1a

    neg-int v0, v0

    const v3, 0x7f080400

    .line 60
    invoke-virtual {v10, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v30

    const/16 v27, 0x1

    .line 61
    const-string v28, "-"

    const/16 v29, 0x1

    move/from16 v25, v0

    invoke-static/range {v25 .. v30}, Lׅ/pl2;->О(ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v3, v26

    .line 62
    invoke-static {v4, v5}, Ljava/lang/Double;->isNaN(D)Z

    move-result v25

    if-eqz v25, :cond_18

    move-object/from16 v25, v0

    move v0, v8

    move-object v11, v13

    goto :goto_d

    :cond_18
    cmpg-double v25, v4, v43

    if-gez v25, :cond_19

    move-object/from16 v25, v0

    .line 63
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    :goto_c
    move-object v11, v0

    move v0, v8

    goto :goto_d

    :cond_19
    move-object/from16 v25, v0

    .line 64
    invoke-virtual {v6, v4, v5}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->z1(D)Ljava/lang/String;

    move-result-object v0

    goto :goto_c

    :goto_d
    const v8, 0x7f0806dd

    move-object/from16 v26, v10

    const v10, 0x7f080071

    move-object/from16 v46, v9

    move-object/from16 v9, v25

    const/16 v36, 0x20

    const/16 v37, 0x8

    .line 65
    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->u1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;)V

    move-wide/from16 v48, v4

    move-object/from16 v4, v26

    move-wide/from16 v25, v48

    move v5, v0

    move-object v1, v12

    move-object v0, v13

    move-object/from16 v27, v15

    const/4 v15, -0x2

    goto/16 :goto_12

    :cond_1a
    move-object/from16 v46, v9

    move-object/from16 v3, v26

    const/16 v36, 0x20

    const/16 v37, 0x8

    move-object/from16 v26, v10

    if-lez v0, :cond_1b

    :goto_e
    const/16 v9, 0x30

    goto :goto_f

    :cond_1b
    move v0, v2

    goto :goto_e

    .line 66
    :goto_f
    invoke-static {v3, v0, v9}, Lׅ/pl2;->O(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v0

    int-to-double v9, v2

    const-wide/high16 v27, 0x4000000000000000L    # 2.0

    div-double v9, v9, v27

    .line 67
    invoke-virtual {v6, v9, v10}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->z1(D)Ljava/lang/String;

    move-result-object v9

    .line 68
    invoke-static {v4, v5}, Ljava/lang/Double;->isNaN(D)Z

    move-result v10

    if-eqz v10, :cond_1c

    move v11, v8

    move-object v10, v13

    goto :goto_11

    :cond_1c
    cmpg-double v10, v4, v43

    if-gez v10, :cond_1d

    .line 69
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v10

    invoke-virtual {v10, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    :goto_10
    move v11, v8

    goto :goto_11

    .line 70
    :cond_1d
    invoke-virtual {v6, v4, v5}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->z1(D)Ljava/lang/String;

    move-result-object v10

    goto :goto_10

    :goto_11
    const v8, 0x7f0806dd

    move-object/from16 v25, v13

    move-object v13, v10

    const v10, 0x7f0800ab

    move-object/from16 v27, v12

    const v12, 0x7f080071

    move-object/from16 v1, v27

    move-object/from16 v27, v15

    const/4 v15, -0x2

    move-object/from16 v48, v9

    move-object v9, v0

    move-object/from16 v0, v25

    move/from16 v49, v11

    move-object/from16 v11, v48

    move-wide/from16 v50, v4

    move/from16 v5, v49

    move-object/from16 v4, v26

    move-wide/from16 v25, v50

    .line 71
    invoke-virtual/range {v6 .. v13}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->v1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;ILjava/lang/String;)V

    :goto_12
    const v12, 0x15888

    if-nez v32, :cond_1e

    if-lt v2, v12, :cond_1e

    cmpl-double v8, v25, v43

    if-lez v8, :cond_1e

    const-wide v8, 0x40d7ed0000000000L    # 24500.0

    cmpg-double v10, v25, v8

    if-gtz v10, :cond_1e

    const/4 v8, 0x1

    goto :goto_13

    :cond_1e
    const/4 v8, 0x0

    :goto_13
    const v9, 0xac44

    if-nez v8, :cond_1f

    :goto_14
    move-object/from16 v3, v16

    goto :goto_18

    .line 72
    :cond_1f
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v10

    if-nez v8, :cond_20

    :goto_15
    const v8, 0xac44

    :goto_16
    const/16 v11, 0x30

    goto :goto_17

    :cond_20
    const-wide v28, 0x40d5c70000000000L    # 22300.0

    cmpl-double v8, v25, v28

    if-ltz v8, :cond_21

    const v8, 0xbb80

    goto :goto_16

    :cond_21
    const-wide v28, 0x40d4050000000000L    # 20500.0

    cmpl-double v8, v25, v28

    if-ltz v8, :cond_22

    goto :goto_15

    .line 73
    :goto_17
    invoke-static {v3, v8, v11}, Lׅ/pl2;->O(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v3

    const/4 v8, 0x1

    new-array v11, v8, [Ljava/lang/Object;

    aput-object v3, v11, v42

    const v3, 0x7f0800bf

    invoke-virtual {v10, v3, v11}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v16

    goto :goto_14

    :cond_22
    const v3, 0x7f0800be

    .line 74
    invoke-virtual {v10, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v16

    goto :goto_14

    :goto_18
    if-eqz v3, :cond_23

    .line 75
    invoke-virtual {v6, v7, v3}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->x1(Lcom/maxmpz/widget/base/FastLayout;Ljava/lang/String;)V

    :cond_23
    const/16 v3, 0x29

    .line 76
    aget-wide v10, v18, v3

    if-eqz v39, :cond_24

    if-nez v32, :cond_24

    if-lt v2, v9, :cond_24

    const-wide v8, 0x40c57c0000000000L    # 11000.0

    cmpl-double v3, v25, v8

    if-ltz v3, :cond_24

    const-wide v8, 0x40d3560000000000L    # 19800.0

    cmpg-double v3, v25, v8

    if-gtz v3, :cond_24

    const-wide/high16 v8, 0x4036000000000000L    # 22.0

    cmpl-double v3, v10, v8

    if-ltz v3, :cond_24

    const v3, 0x7f0800a2

    .line 77
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v6, v7, v3}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->x1(Lcom/maxmpz/widget/base/FastLayout;Ljava/lang/String;)V

    :cond_24
    move-object/from16 v3, v46

    const/4 v8, 0x0

    .line 78
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 79
    aget v13, v17, v8

    if-lez v13, :cond_25

    .line 80
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v8, 0xa0

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const v8, 0x7f080126

    invoke-virtual {v4, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_19
    const/16 v41, 0x1

    goto :goto_1a

    :cond_25
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_19

    .line 81
    :goto_1a
    aget v8, v17, v41

    .line 82
    const-string v9, "\u00a0"

    if-lez v8, :cond_26

    add-int/lit16 v8, v8, 0x1f4

    div-int/lit16 v8, v8, 0x3e8

    const v10, 0x7f08035e

    invoke-virtual {v4, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    move-object v11, v8

    goto :goto_1b

    :cond_26
    move-object v11, v0

    :goto_1b
    const/16 v16, 0x10

    const/16 v25, 0x18

    if-eqz v32, :cond_27

    move-object v8, v9

    .line 83
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const v10, 0x7f080069

    move-object/from16 v26, v8

    const v8, 0x7f080068

    move-object/from16 v47, v26

    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->u1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;)V

    move-object/from16 v26, v1

    move v15, v13

    const v1, 0x15888

    goto/16 :goto_28

    :cond_27
    move-object/from16 v47, v9

    .line 84
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    .line 85
    iget-object v8, v14, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->х:Ljava/lang/String;

    .line 86
    invoke-static/range {v36 .. v36}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const/16 v26, 0x40

    .line 87
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v26

    .line 88
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v12

    if-eqz v8, :cond_35

    .line 89
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    move-result v29

    sparse-switch v29, :sswitch_data_0

    :goto_1c
    const/4 v15, 0x1

    const/16 v42, 0x0

    goto/16 :goto_25

    :sswitch_0
    const-string v10, "s24.s32"

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_28

    goto :goto_1c

    :cond_28
    const/4 v15, 0x1

    const/16 v42, 0x0

    goto/16 :goto_21

    :sswitch_1
    const-string v10, "s16.s32"

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_29

    goto :goto_1c

    :cond_29
    const/4 v15, 0x1

    const/16 v42, 0x0

    goto/16 :goto_22

    :sswitch_2
    const-string v10, "s16.s24"

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_29

    goto :goto_1c

    :sswitch_3
    const-string v10, "s64p"

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_2a

    goto :goto_1c

    :cond_2a
    const/4 v15, 0x1

    goto :goto_1d

    :sswitch_4
    const-string v15, "s32p"

    invoke-virtual {v8, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_2b

    goto :goto_1c

    :cond_2b
    const/16 v42, 0x0

    :cond_2c
    const/4 v15, 0x1

    goto :goto_20

    :sswitch_5
    const-string v10, "s16p"

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_29

    goto :goto_1c

    :sswitch_6
    const-string v15, "fltp"

    invoke-virtual {v8, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_2d

    goto :goto_1c

    :cond_2d
    const/16 v42, 0x0

    :cond_2e
    const/4 v15, 0x1

    goto/16 :goto_23

    :sswitch_7
    const-string v10, "dblp"

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_2f

    goto :goto_1c

    :cond_2f
    const/4 v15, 0x1

    const/16 v42, 0x0

    goto/16 :goto_24

    :sswitch_8
    const-string v10, "u8p"

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_30

    goto :goto_1c

    :cond_30
    const/4 v15, 0x1

    const/16 v42, 0x0

    goto/16 :goto_26

    :sswitch_9
    const-string v10, "s64"

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_2a

    goto :goto_1c

    .line 90
    :goto_1d
    new-array v8, v15, [Ljava/lang/Object;

    const/16 v42, 0x0

    aput-object v26, v8, v42

    const v10, 0x7f08009c

    invoke-virtual {v12, v10, v8}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    :goto_1e
    move-object/from16 v48, v11

    move-object v11, v8

    move v8, v13

    move-object/from16 v13, v48

    goto/16 :goto_27

    :sswitch_a
    const/16 v42, 0x0

    .line 91
    const-string v15, "s32"

    invoke-virtual {v8, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_2c

    :goto_1f
    const/4 v15, 0x1

    goto/16 :goto_25

    .line 92
    :goto_20
    new-array v8, v15, [Ljava/lang/Object;

    aput-object v10, v8, v42

    const v10, 0x7f08009c

    invoke-virtual {v12, v10, v8}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    goto :goto_1e

    :sswitch_b
    const/4 v15, 0x1

    const/16 v42, 0x0

    .line 93
    const-string v10, "s24"

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_31

    goto :goto_25

    .line 94
    :cond_31
    :goto_21
    invoke-static/range {v25 .. v25}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    new-array v10, v15, [Ljava/lang/Object;

    aput-object v8, v10, v42

    const v8, 0x7f08009c

    invoke-virtual {v12, v8, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    goto :goto_1e

    :sswitch_c
    const/4 v15, 0x1

    const/16 v42, 0x0

    .line 95
    const-string v10, "s16"

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_32

    goto :goto_25

    .line 96
    :cond_32
    :goto_22
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    new-array v10, v15, [Ljava/lang/Object;

    aput-object v8, v10, v42

    const v8, 0x7f08009c

    invoke-virtual {v12, v8, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    goto :goto_1e

    :sswitch_d
    const/16 v42, 0x0

    .line 97
    const-string v15, "flt"

    invoke-virtual {v8, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_2e

    goto :goto_1f

    .line 98
    :goto_23
    new-array v8, v15, [Ljava/lang/Object;

    aput-object v10, v8, v42

    const v10, 0x7f080080

    invoke-virtual {v12, v10, v8}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    goto :goto_1e

    :sswitch_e
    const/4 v15, 0x1

    const/16 v42, 0x0

    .line 99
    const-string v10, "dbl"

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_33

    goto :goto_25

    .line 100
    :cond_33
    :goto_24
    new-array v8, v15, [Ljava/lang/Object;

    aput-object v26, v8, v42

    const v10, 0x7f080080

    invoke-virtual {v12, v10, v8}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    goto/16 :goto_1e

    :sswitch_f
    const/4 v15, 0x1

    const/16 v42, 0x0

    .line 101
    const-string v10, "u8"

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_34

    :goto_25
    goto/16 :goto_1e

    .line 102
    :cond_34
    :goto_26
    invoke-static/range {v37 .. v37}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    new-array v10, v15, [Ljava/lang/Object;

    aput-object v8, v10, v42

    const v8, 0x7f08009c

    invoke-virtual {v12, v8, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    goto/16 :goto_1e

    :cond_35
    move v8, v13

    move-object v13, v11

    move-object v11, v0

    :goto_27
    const v12, 0x7f080069

    move v10, v8

    const v8, 0x7f080068

    move v15, v10

    const v10, 0x7f080077

    move-object/from16 v26, v1

    const v1, 0x15888

    .line 103
    invoke-virtual/range {v6 .. v13}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->v1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;ILjava/lang/String;)V

    :goto_28
    const/16 v8, 0xb

    .line 104
    aget-wide v8, v18, v8

    const/16 v28, 0x4

    if-nez v32, :cond_36

    and-int/lit8 v10, v31, 0x4

    if-eqz v10, :cond_36

    if-lez v15, :cond_36

    int-to-double v10, v15

    cmpg-double v12, v8, v10

    if-gez v12, :cond_36

    const/4 v10, 0x1

    goto :goto_29

    :cond_36
    const/4 v10, 0x0

    :goto_29
    if-eqz v10, :cond_39

    if-eqz v10, :cond_37

    double-to-int v8, v8

    goto :goto_2a

    :cond_37
    const/16 v8, 0x10

    .line 105
    :goto_2a
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    if-eqz v10, :cond_38

    move v13, v15

    goto :goto_2b

    :cond_38
    const/16 v13, 0x18

    .line 106
    :goto_2b
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v10, 0x2

    new-array v11, v10, [Ljava/lang/Object;

    const/16 v42, 0x0

    aput-object v8, v11, v42

    const/4 v15, 0x1

    aput-object v9, v11, v15

    const v8, 0x7f0800ae

    .line 107
    invoke-virtual {v4, v8, v11}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v7, v8}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->x1(Lcom/maxmpz/widget/base/FastLayout;Ljava/lang/String;)V

    goto :goto_2c

    :cond_39
    const/4 v15, 0x1

    :goto_2c
    const-wide/high16 v29, 0x3ff0000000000000L    # 1.0

    const v12, 0x7f080414

    if-ne v5, v15, :cond_3a

    .line 108
    invoke-virtual {v4, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    :goto_2d
    move-object v11, v13

    goto :goto_2e

    :cond_3a
    const/16 v8, 0xd

    .line 109
    aget-wide v8, v18, v8

    cmpg-double v10, v8, v29

    if-nez v10, :cond_3b

    const v8, 0x7f08009b

    invoke-virtual {v4, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    goto :goto_2d

    :cond_3b
    const/16 v8, 0xe

    .line 110
    aget-wide v9, v18, v8

    invoke-static {v9, v10}, Ljava/lang/Double;->isNaN(D)Z

    move-result v9

    if-nez v9, :cond_3c

    aget-wide v8, v18, v8

    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v8

    const/4 v15, 0x1

    new-array v9, v15, [Ljava/lang/Object;

    const/16 v42, 0x0

    aput-object v8, v9, v42

    const v8, 0x7f08006f

    invoke-virtual {v4, v8, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v13

    goto :goto_2d

    :cond_3c
    move-object v11, v0

    .line 111
    :goto_2e
    iget-wide v8, v14, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->X:J

    .line 112
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v10

    .line 113
    aget v13, v17, v28

    const/16 v15, 0xa

    if-ge v5, v13, :cond_3d

    .line 114
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v13, 0x2

    new-array v1, v13, [Ljava/lang/Object;

    const/16 v42, 0x0

    aput-object v8, v1, v42

    const/16 v41, 0x1

    aput-object v9, v1, v41

    const v8, 0x7f080072

    invoke-virtual {v10, v8, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object v9, v1

    const v1, 0x7f080414

    const/16 v12, 0x20

    goto :goto_31

    :cond_3d
    const/4 v1, 0x1

    const/4 v13, 0x2

    const/16 v42, 0x0

    if-eq v5, v1, :cond_41

    if-eq v5, v13, :cond_40

    .line 115
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v38

    new-array v12, v1, [Ljava/lang/Object;

    aput-object v38, v12, v42

    const v1, 0x7f0801e9

    invoke-virtual {v10, v1, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v13, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v1, 0x0

    :goto_2f
    if-ge v1, v5, :cond_3f

    const/16 v12, 0x20

    if-lez v1, :cond_3e

    .line 116
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 117
    :cond_3e
    invoke-virtual {v6, v1, v8, v9}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->y1(IJ)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    const/16 v36, 0x20

    goto :goto_2f

    :cond_3f
    const/16 v12, 0x20

    .line 118
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_30
    move-object v9, v1

    const v1, 0x7f080414

    goto :goto_31

    :cond_40
    const/16 v12, 0x20

    const v1, 0x7f0809e1

    .line 119
    invoke-virtual {v10, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_30

    :cond_41
    const v1, 0x7f080414

    const/16 v12, 0x20

    .line 120
    invoke-virtual {v10, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    move-object v9, v8

    :goto_31
    const v8, 0x7f080406

    const v10, 0x7f0809e1

    if-eqz v32, :cond_42

    .line 121
    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->u1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;)V

    const/16 v36, 0x20

    goto :goto_32

    :cond_42
    const/16 v36, 0x20

    const/4 v12, 0x0

    .line 122
    const-string v13, ""

    .line 123
    invoke-virtual/range {v6 .. v13}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->v1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;ILjava/lang/String;)V

    :goto_32
    const/16 v8, 0x22

    .line 124
    aget-wide v8, v18, v8

    .line 125
    invoke-static {v8, v9}, Ljava/lang/Double;->isNaN(D)Z

    move-result v10

    const v12, 0x7f080073

    if-nez v10, :cond_47

    const/16 v10, 0x23

    .line 126
    aget-wide v10, v18, v10

    .line 127
    invoke-static {v8, v9}, Ljava/lang/Math;->abs(D)D

    move-result-wide v38

    const-wide v45, 0x3fb999999999999aL    # 0.1

    cmpg-double v13, v38, v45

    if-gez v13, :cond_43

    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v8

    const v9, 0x7f08019a

    invoke-virtual {v8, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    :goto_33
    move-object v9, v8

    goto :goto_35

    .line 128
    :cond_43
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v13

    cmpl-double v38, v8, v43

    if-lez v38, :cond_44

    const v38, 0x7f080108

    const v15, 0x7f080108

    goto :goto_34

    :cond_44
    const v38, 0x7f080107

    const v15, 0x7f080107

    :goto_34
    invoke-virtual {v13, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    .line 129
    invoke-static {v8, v9}, Ljava/lang/Math;->abs(D)D

    move-result-wide v8

    const/4 v15, -0x2

    invoke-virtual {v6, v12, v8, v9, v15}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v8

    move-object/from16 v9, v47

    .line 130
    invoke-static {v13, v9, v8}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    goto :goto_33

    :goto_35
    const-wide/high16 v45, -0x10000000000000L    # Double.NEGATIVE_INFINITY

    cmpg-double v8, v10, v45

    if-nez v8, :cond_45

    .line 131
    invoke-virtual {v4, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    :goto_36
    move-object v11, v1

    goto :goto_37

    :cond_45
    const/4 v15, 0x1

    invoke-virtual {v6, v12, v10, v11, v15}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v1

    goto :goto_36

    :goto_37
    const v8, 0x7f080106

    const v10, 0x7f0800b8

    if-eqz v32, :cond_46

    .line 132
    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->u1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;)V

    goto :goto_38

    :cond_46
    const v1, 0x7f080073

    const/4 v12, 0x0

    .line 133
    const-string v13, ""

    .line 134
    invoke-virtual/range {v6 .. v13}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->v1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;ILjava/lang/String;)V

    goto :goto_39

    :cond_47
    :goto_38
    const v1, 0x7f080073

    :goto_39
    const/16 v8, 0x2a

    .line 135
    aget-wide v8, v18, v8

    const-wide/high16 v10, -0x4020000000000000L    # -0.5

    cmpg-double v12, v8, v10

    if-gtz v12, :cond_49

    const/16 v8, 0x2b

    aget-wide v8, v18, v8

    const-wide/high16 v10, -0x3fbc000000000000L    # -40.0

    cmpl-double v12, v8, v10

    if-gez v12, :cond_48

    goto :goto_3a

    :cond_48
    const v8, 0x7f0800b2

    .line 136
    invoke-virtual {v4, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v7, v8}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->x1(Lcom/maxmpz/widget/base/FastLayout;Ljava/lang/String;)V

    :cond_49
    :goto_3a
    const/4 v8, 0x0

    .line 137
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 138
    aget-wide v9, v18, v8

    if-lez v2, :cond_4a

    int-to-double v11, v2

    div-double v11, v9, v11

    .line 139
    invoke-static {v11, v12}, Lkotlin/math/MathKt;->A(D)J

    move-result-wide v11

    long-to-int v12, v11

    invoke-static {v3, v12, v8}, Lcom/maxmpz/utils/Utils;->х(Ljava/lang/StringBuilder;IZ)V

    goto :goto_3b

    :cond_4a
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    :goto_3b
    iget-wide v11, v14, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->x:J

    const-wide/16 v45, 0x0

    cmp-long v8, v11, v45

    if-lez v8, :cond_4b

    .line 141
    invoke-static {v4, v11, v12}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    move-result-object v13

    move-object v11, v13

    goto :goto_3c

    :cond_4b
    move-object v11, v0

    :goto_3c
    if-eqz v32, :cond_4c

    .line 142
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const v10, 0x7f080997

    const v8, 0x7f08007a

    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->u1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;)V

    goto :goto_3d

    .line 143
    :cond_4c
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    double-to-long v9, v9

    .line 144
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    const/4 v15, 0x1

    new-array v10, v15, [Ljava/lang/Object;

    const/16 v42, 0x0

    aput-object v9, v10, v42

    invoke-static {v10, v15}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v9

    const-string v10, "%,d"

    invoke-static {v10, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v13

    move-object v9, v8

    const v8, 0x7f08007a

    const v10, 0x7f080997

    const v12, 0x7f080410

    .line 145
    invoke-virtual/range {v6 .. v13}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->v1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;ILjava/lang/String;)V

    :goto_3d
    const/16 v7, 0xf

    .line 146
    aget-wide v7, v18, v7

    const v12, 0x7f0800b6

    const/4 v10, 0x2

    invoke-virtual {v6, v12, v7, v8, v10}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v9

    .line 147
    aget-wide v7, v18, v16

    invoke-virtual {v6, v12, v7, v8, v10}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v11

    const v8, 0x7f08009f

    const v10, 0x7f0800bb

    move-object/from16 v7, v22

    .line 148
    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->u1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;)V

    move-object v13, v7

    const/16 v7, 0x1f

    .line 149
    aget-wide v7, v18, v7

    .line 150
    invoke-static {v7, v8}, Ljava/lang/Double;->isNaN(D)Z

    move-result v9

    const v15, 0x7f080490

    if-eqz v9, :cond_4d

    move-object v11, v0

    :goto_3e
    const/4 v12, 0x0

    goto :goto_40

    :cond_4d
    cmpg-double v9, v7, v43

    if-nez v9, :cond_4e

    .line 151
    invoke-virtual {v4, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v7

    move-object v11, v7

    goto :goto_3e

    .line 152
    :cond_4e
    aget-wide v9, v18, v36

    const/4 v11, 0x1

    invoke-virtual {v6, v12, v9, v10, v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v9

    .line 153
    aget-wide v45, v18, v20

    invoke-static/range {v45 .. v46}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->B1(D)Ljava/lang/String;

    move-result-object v10

    cmpg-double v12, v7, v29

    if-nez v12, :cond_4f

    .line 154
    new-array v7, v11, [Ljava/lang/Object;

    const/4 v12, 0x0

    aput-object v10, v7, v12

    const v8, 0x7f080067

    invoke-virtual {v4, v8, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    const-string v8, " "

    .line 155
    invoke-static {v9, v8, v7}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    :goto_3f
    move-object v11, v7

    goto :goto_40

    :cond_4f
    const/4 v12, 0x0

    double-to-int v7, v7

    .line 156
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const/4 v8, 0x3

    const/16 v41, 0x1

    new-array v11, v8, [Ljava/lang/Object;

    aput-object v7, v11, v12

    aput-object v9, v11, v41

    const/16 v40, 0x2

    aput-object v10, v11, v40

    const v7, 0x7f080082

    invoke-virtual {v4, v7, v11}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    goto :goto_3f

    .line 157
    :goto_40
    iget-object v7, v6, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->M:Landroid/view/LayoutInflater;

    const v8, 0x7f04004a

    invoke-virtual {v7, v8, v13, v12}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v7

    const v9, 0x7f04004a

    const v8, 0x7f0d0398

    const v10, 0x7f04004a

    const v9, 0x7f0d045a

    const v12, 0x7f04004a

    const v10, 0x7f08009d

    .line 158
    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->E1(Landroid/view/View;IIILjava/lang/CharSequence;)V

    .line 159
    invoke-virtual {v13, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    const/16 v7, 0x25

    .line 160
    aget-wide v7, v18, v7

    const/4 v11, 0x1

    .line 161
    invoke-virtual {v6, v1, v7, v8, v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v9

    const/16 v7, 0x26

    .line 162
    aget-wide v7, v18, v7

    .line 163
    invoke-virtual {v6, v1, v7, v8, v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v7

    const/16 v8, 0x27

    .line 164
    aget-wide v12, v18, v8

    .line 165
    invoke-virtual {v6, v1, v12, v13, v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v13

    const v8, 0x7f08011f

    const v12, 0x7f04004a

    const v10, 0x7f0800a9

    const v11, 0x7f04004a

    const v12, 0x7f080a42

    move-object v11, v7

    move-object/from16 v7, v23

    .line 166
    invoke-virtual/range {v6 .. v13}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->v1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;ILjava/lang/String;)V

    const/16 v8, 0x24

    .line 167
    aget-wide v8, v18, v8

    const-wide/high16 v10, -0x3fb2000000000000L    # -60.0

    const/4 v12, -0x1

    cmpg-double v13, v8, v10

    if-gez v13, :cond_50

    .line 168
    invoke-virtual {v4, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    :goto_41
    move-object v9, v8

    goto :goto_42

    .line 169
    :cond_50
    invoke-virtual {v6, v1, v8, v9, v12}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v8

    goto :goto_41

    :goto_42
    if-nez v32, :cond_52

    const v8, 0x15888

    if-lt v2, v8, :cond_51

    goto :goto_43

    :cond_51
    const/4 v10, 0x0

    goto :goto_44

    :cond_52
    :goto_43
    const v2, 0x7f0800bd

    const v10, 0x7f0800bd

    :goto_44
    const/16 v2, 0x28

    move-object v11, v7

    .line 170
    aget-wide v7, v18, v2

    .line 171
    invoke-virtual {v6, v1, v7, v8, v12}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v2

    const/4 v12, 0x0

    .line 172
    const-string v13, ""

    const v8, 0x7f0800ba

    move-object v7, v11

    move-object v11, v2

    .line 173
    invoke-virtual/range {v6 .. v13}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->v1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;ILjava/lang/String;)V

    const/16 v40, 0x2

    .line 174
    aget-wide v8, v18, v40

    const/16 v35, 0x3

    .line 175
    aget-wide v22, v18, v35

    const/16 v2, 0xc

    .line 176
    aget-wide v29, v18, v2

    const/16 v2, 0x16

    .line 177
    aget-wide v11, v18, v2

    const v7, 0x7f080074

    const/4 v10, 0x2

    invoke-virtual/range {v6 .. v12}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->G1(IDID)Ljava/lang/String;

    move-result-object v2

    move-wide/from16 v45, v8

    .line 178
    aget-wide v11, v18, v19

    const v7, 0x7f080075

    move-wide/from16 v8, v22

    invoke-virtual/range {v6 .. v12}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->G1(IDID)Ljava/lang/String;

    move-result-object v11

    .line 179
    invoke-static/range {v29 .. v30}, Ljava/lang/Double;->isNaN(D)Z

    move-result v7

    if-eqz v7, :cond_53

    move-object v13, v0

    :goto_45
    const/16 v41, 0x1

    goto :goto_46

    :cond_53
    const-wide/high16 v7, 0x4059000000000000L    # 100.0

    mul-double v29, v29, v7

    invoke-static/range {v29 .. v30}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v7

    const/4 v8, 0x1

    new-array v9, v8, [Ljava/lang/Object;

    const/16 v42, 0x0

    aput-object v7, v9, v42

    invoke-static {v9, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v7

    const-string v9, "%.4f%%"

    invoke-static {v9, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v13

    goto :goto_45

    :goto_46
    const v8, 0x7f0800af

    const v10, 0x7f0800bc

    const v12, 0x7f080076

    move-object v9, v2

    move-object/from16 v7, v24

    const/4 v2, 0x1

    .line 180
    invoke-virtual/range {v6 .. v13}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->v1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;ILjava/lang/String;)V

    .line 181
    aget-wide v8, v18, v28

    const v10, 0x7f080079

    const v11, 0x7f080074

    if-le v5, v2, :cond_59

    .line 182
    invoke-virtual {v6, v11, v8, v9, v2}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v9

    const/4 v2, 0x5

    .line 183
    aget-wide v11, v18, v2

    .line 184
    invoke-static {v11, v12}, Ljava/lang/Double;->isNaN(D)Z

    move-result v8

    if-eqz v8, :cond_54

    move-object v11, v0

    const/16 v42, 0x0

    goto :goto_49

    :cond_54
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v8

    .line 185
    invoke-static {v11, v12}, Ljava/lang/Double;->isNaN(D)Z

    move-result v13

    if-eqz v13, :cond_55

    move-object v13, v0

    :goto_47
    const/4 v11, 0x1

    goto :goto_48

    :cond_55
    invoke-static {v11, v12}, Lkotlin/math/MathKt;->A(D)J

    move-result-wide v11

    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v13

    goto :goto_47

    .line 186
    :goto_48
    new-array v12, v11, [Ljava/lang/Object;

    const/16 v42, 0x0

    aput-object v13, v12, v42

    invoke-virtual {v8, v10, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v13

    move-object v11, v13

    :goto_49
    const v8, 0x7f0800b5

    const v10, 0x7f080078

    const/4 v12, 0x0

    .line 187
    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->u1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;)V

    move-object v13, v7

    .line 188
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->setLength(I)V

    const/4 v7, 0x0

    :goto_4a
    if-ge v7, v5, :cond_58

    mul-int/lit8 v8, v7, 0x7

    add-int/lit8 v9, v8, 0x2c

    .line 189
    aget-wide v9, v18, v9

    add-int/lit8 v11, v8, 0x2e

    .line 190
    aget-wide v11, v18, v11

    if-lez v7, :cond_56

    const/16 v15, 0xa

    .line 191
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 192
    :cond_56
    iget-wide v1, v14, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->X:J

    invoke-virtual {v6, v7, v1, v2}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->y1(IJ)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    invoke-static {v9, v10, v2}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->A1(DI)Ljava/lang/String;

    move-result-object v24

    .line 193
    invoke-static {v11, v12, v2}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->A1(DI)Ljava/lang/String;

    move-result-object v29

    sub-double/2addr v9, v11

    invoke-static {v9, v10, v2}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->A1(DI)Ljava/lang/String;

    move-result-object v9

    add-int/lit8 v8, v8, 0x2f

    aget-wide v10, v18, v8

    .line 194
    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    move-result v2

    if-eqz v2, :cond_57

    move-object v2, v0

    :goto_4b
    const/4 v8, 0x5

    goto :goto_4c

    :cond_57
    invoke-static {v10, v11}, Lkotlin/math/MathKt;->A(D)J

    move-result-wide v10

    invoke-static {v10, v11}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v2

    goto :goto_4b

    .line 195
    :goto_4c
    new-array v10, v8, [Ljava/lang/Object;

    const/16 v42, 0x0

    aput-object v1, v10, v42

    const/16 v41, 0x1

    aput-object v24, v10, v41

    const/16 v40, 0x2

    aput-object v29, v10, v40

    const/16 v35, 0x3

    aput-object v9, v10, v35

    aput-object v2, v10, v28

    const v1, 0x7f08006b

    .line 196
    invoke-virtual {v4, v1, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v7, v7, 0x1

    const v1, 0x7f080073

    const/4 v2, 0x5

    const v15, 0x7f080490

    goto :goto_4a

    .line 197
    :cond_58
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    .line 198
    iget-object v1, v6, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->M:Landroid/view/LayoutInflater;

    const v2, 0x7f04004a

    const/4 v8, 0x0

    invoke-virtual {v1, v2, v13, v8}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v7

    const v8, 0x7f0d0398

    const v9, 0x7f0d045a

    const v10, 0x7f0800b0

    .line 199
    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->E1(Landroid/view/View;IIILjava/lang/CharSequence;)V

    .line 200
    invoke-virtual {v13, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    move-object v7, v13

    const/4 v1, 0x1

    goto :goto_50

    :cond_59
    move-object v13, v7

    const/4 v1, 0x1

    const v2, 0x7f04004a

    .line 201
    invoke-virtual {v6, v11, v8, v9, v1}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v5

    const/16 v38, 0x5

    .line 202
    aget-wide v11, v18, v38

    .line 203
    invoke-static {v11, v12}, Ljava/lang/Double;->isNaN(D)Z

    move-result v1

    if-eqz v1, :cond_5a

    move-object v1, v0

    const/4 v11, 0x1

    goto :goto_4f

    :cond_5a
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 204
    invoke-static {v11, v12}, Ljava/lang/Double;->isNaN(D)Z

    move-result v7

    if-eqz v7, :cond_5b

    move-object v7, v0

    :goto_4d
    const/4 v11, 0x1

    goto :goto_4e

    :cond_5b
    invoke-static {v11, v12}, Lkotlin/math/MathKt;->A(D)J

    move-result-wide v11

    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v7

    goto :goto_4d

    .line 205
    :goto_4e
    new-array v12, v11, [Ljava/lang/Object;

    const/16 v42, 0x0

    aput-object v7, v12, v42

    invoke-virtual {v1, v10, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    :goto_4f
    sub-double v8, v45, v8

    const v15, 0x7f080073

    .line 206
    invoke-virtual {v6, v15, v8, v9, v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v7

    const v8, 0x7f0800b5

    const v10, 0x7f080078

    const v12, 0x7f080070

    move-object v9, v13

    move-object v13, v7

    move-object v7, v9

    move-object v11, v1

    move-object v9, v5

    const/4 v1, 0x1

    .line 207
    invoke-virtual/range {v6 .. v13}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->v1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;ILjava/lang/String;)V

    :goto_50
    const/4 v5, 0x6

    .line 208
    aget-wide v8, v18, v5

    const v10, 0x7f0800a6

    .line 209
    invoke-virtual {v6, v10, v8, v9, v1}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v10

    const v11, 0x7f0800a5

    const/4 v12, 0x7

    .line 210
    aget-wide v12, v18, v12

    invoke-virtual {v6, v11, v12, v13, v1}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v11

    .line 211
    invoke-static {v8, v9}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v12

    const-wide/high16 v28, 0x7ff8000000000000L    # Double.NaN

    if-eqz v12, :cond_5c

    move-wide/from16 v8, v28

    :goto_51
    const v15, 0x7f080073

    goto :goto_52

    :cond_5c
    sub-double v22, v22, v8

    move-wide/from16 v8, v22

    goto :goto_51

    :goto_52
    invoke-virtual {v6, v15, v8, v9, v1}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v13

    const v8, 0x7f0800a3

    move-object v9, v10

    const v10, 0x7f0800a4

    const v12, 0x7f0800b1

    .line 212
    invoke-virtual/range {v6 .. v13}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->v1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;ILjava/lang/String;)V

    move-object v13, v7

    .line 213
    aget-wide v8, v18, v25

    const/16 v1, 0x19

    aget-wide v11, v18, v1

    const v7, 0x7f0800a6

    const/4 v10, 0x1

    invoke-virtual/range {v6 .. v12}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->G1(IDID)Ljava/lang/String;

    move-result-object v1

    const/16 v7, 0x1a

    .line 214
    aget-wide v8, v18, v7

    const/16 v7, 0x1b

    aget-wide v11, v18, v7

    const v7, 0x7f0800a6

    invoke-virtual/range {v6 .. v12}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->G1(IDID)Ljava/lang/String;

    move-result-object v11

    const v8, 0x7f0800a7

    const v10, 0x7f0800a8

    move-object v9, v1

    move-object v7, v13

    .line 215
    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->u1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;)V

    .line 216
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/16 v35, 0x3

    .line 217
    aget-wide v12, v18, v35

    .line 218
    aget-wide v8, v18, v37

    .line 219
    aget v5, v17, v5

    const/16 v40, 0x2

    and-int/lit8 v5, v5, 0x2

    if-eqz v5, :cond_5d

    const/4 v5, 0x1

    goto :goto_53

    :cond_5d
    const/4 v5, 0x0

    .line 220
    :goto_53
    iget v10, v14, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->y:F

    float-to-double v10, v10

    const v15, 0x7f0800aa

    .line 221
    invoke-virtual {v1, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v22

    move-object/from16 v17, v7

    move-wide v7, v8

    const v2, 0x7f080073

    const/4 v15, -0x2

    .line 222
    invoke-virtual {v6, v2, v7, v8, v15}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v9

    if-eqz v5, :cond_5e

    .line 223
    invoke-virtual {v6, v2, v10, v11, v15}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v23

    :goto_54
    move-wide/from16 v24, v7

    goto :goto_55

    :cond_5e
    move-object/from16 v23, v22

    goto :goto_54

    :goto_55
    const v8, 0x7f0800b3

    move-wide/from16 v30, v10

    const v10, 0x7f0800b4

    move-object/from16 v7, v17

    move-object/from16 v11, v23

    .line 224
    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->u1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;)V

    .line 225
    invoke-static {v12, v13}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v2

    if-eqz v2, :cond_5f

    move-wide/from16 v12, v28

    :cond_5f
    add-double v8, v12, v24

    if-eqz v5, :cond_60

    add-double v28, v12, v30

    :cond_60
    move-wide/from16 v23, v12

    move-wide/from16 v10, v28

    const-wide/high16 v28, -0x4010000000000000L    # -1.0

    sub-double v12, v28, v23

    const v2, 0x7f080073

    const/4 v15, -0x2

    .line 226
    invoke-virtual {v6, v2, v12, v13, v15}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v2

    const v15, 0x7f080075

    const/4 v13, 0x2

    .line 227
    invoke-virtual {v6, v15, v8, v9, v13}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v12

    if-eqz v5, :cond_61

    .line 228
    invoke-virtual {v6, v15, v10, v11, v13}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v22

    :cond_61
    move-object/from16 v13, v22

    move-wide/from16 v22, v8

    const v8, 0x7f080083

    move-wide/from16 v24, v10

    const v10, 0x7f080064

    move-object v11, v12

    const v12, 0x7f080065

    move-object v9, v2

    move-object/from16 v46, v3

    move-wide/from16 v2, v28

    .line 229
    invoke-virtual/range {v6 .. v13}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->v1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;ILjava/lang/String;)V

    move-object v13, v7

    const/4 v8, 0x0

    .line 230
    invoke-virtual {v6, v15, v2, v3, v8}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    move-result-object v5

    cmpl-double v7, v22, v2

    const/4 v15, 0x1

    if-lez v7, :cond_62

    .line 231
    new-array v7, v15, [Ljava/lang/Object;

    aput-object v5, v7, v8

    const v9, 0x7f0800ac

    invoke-virtual {v1, v9, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v13, v7}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->x1(Lcom/maxmpz/widget/base/FastLayout;Ljava/lang/String;)V

    :cond_62
    cmpl-double v7, v24, v2

    if-lez v7, :cond_63

    .line 232
    new-array v2, v15, [Ljava/lang/Object;

    aput-object v5, v2, v8

    const v3, 0x7f0800ad

    invoke-virtual {v1, v3, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v13, v1}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->x1(Lcom/maxmpz/widget/base/FastLayout;Ljava/lang/String;)V

    :cond_63
    const/16 v1, 0x9

    .line 233
    aget-wide v1, v18, v1

    if-nez v32, :cond_65

    .line 234
    invoke-static {v1, v2}, Ljava/lang/Double;->isNaN(D)Z

    move-result v3

    if-eqz v3, :cond_64

    goto :goto_56

    :cond_64
    cmpg-double v0, v1, v43

    if-nez v0, :cond_66

    const v0, 0x7f080490

    .line 235
    invoke-virtual {v4, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    :cond_65
    :goto_56
    move-object v11, v0

    goto :goto_57

    :cond_66
    move-object/from16 v3, v46

    const/4 v8, 0x0

    .line 236
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->setLength(I)V

    double-to-long v0, v1

    .line 237
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    const/16 v39, 0xa

    aget-wide v1, v18, v39

    double-to-long v1, v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const/4 v10, 0x2

    new-array v2, v10, [Ljava/lang/Object;

    aput-object v0, v2, v8

    const/16 v41, 0x1

    aput-object v1, v2, v41

    const v0, 0x7f08006e

    invoke-virtual {v4, v0, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    aget-wide v0, v18, v33

    .line 239
    invoke-static {v0, v1}, Ljava/lang/Double;->isNaN(D)Z

    move-result v2

    if-nez v2, :cond_67

    const/16 v15, 0xa

    .line 240
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {v0, v1}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->B1(D)Ljava/lang/String;

    move-result-object v0

    .line 241
    aget-wide v1, v18, v34

    double-to-long v1, v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const/16 v2, 0x1e

    .line 242
    aget-wide v7, v18, v2

    invoke-static {v7, v8}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->B1(D)Ljava/lang/String;

    move-result-object v2

    const/4 v8, 0x3

    new-array v5, v8, [Ljava/lang/Object;

    const/16 v42, 0x0

    aput-object v0, v5, v42

    const/16 v41, 0x1

    aput-object v1, v5, v41

    const/16 v40, 0x2

    aput-object v2, v5, v40

    const v0, 0x7f08006c

    .line 243
    invoke-virtual {v4, v0, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    :cond_67
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_56

    .line 245
    :goto_57
    iget-object v0, v6, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->M:Landroid/view/LayoutInflater;

    const/4 v8, 0x0

    const v12, 0x7f04004a

    invoke-virtual {v0, v12, v13, v8}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v7

    const v8, 0x7f0d0398

    const v9, 0x7f0d045a

    const v10, 0x7f08006d

    .line 246
    invoke-virtual/range {v6 .. v11}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->E1(Landroid/view/View;IIILjava/lang/CharSequence;)V

    .line 247
    invoke-virtual {v13, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 248
    :goto_58
    iget-wide v0, v14, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->X:J

    .line 249
    aget-wide v2, v18, v21

    double-to-int v2, v2

    const v3, 0x7f0d043e

    .line 250
    invoke-virtual {v6, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Lcom/maxmpz/widget/base/FastLayout;

    const/4 v15, 0x1

    if-le v2, v15, :cond_68

    if-eqz v3, :cond_68

    .line 251
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    const v5, 0x7f080066

    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v6, v3, v4, v2}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->w1(Lcom/maxmpz/widget/base/FastLayout;Ljava/lang/String;I)V

    const/4 v8, 0x0

    :goto_59
    if-ge v8, v2, :cond_68

    .line 252
    invoke-virtual {v6, v8, v0, v1}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->y1(IJ)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v6, v3, v4, v8}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->w1(Lcom/maxmpz/widget/base/FastLayout;Ljava/lang/String;I)V

    add-int/lit8 v8, v8, 0x1

    goto :goto_59

    :cond_68
    const v0, 0x7f0d07e4

    .line 253
    invoke-virtual {v6, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;

    if-eqz v0, :cond_69

    aget-wide v3, v18, v19

    aget-wide v7, v18, v33

    .line 254
    aget-wide v9, v18, v20

    aget-wide v11, v18, v36

    .line 255
    iput-wide v3, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->о:D

    .line 256
    iput-wide v7, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->o:D

    .line 257
    iput-wide v9, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->C:D

    .line 258
    iput-wide v11, v0, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->С:D

    .line 259
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 260
    :cond_69
    invoke-virtual {v6, v2}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->D1(I)V

    .line 261
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object v0

    .line 262
    instance-of v1, v0, Lcom/maxmpz/audioplayer/BaseDialogActivity;

    if-eqz v1, :cond_6a

    .line 263
    check-cast v0, Lcom/maxmpz/audioplayer/BaseDialogActivity;

    const v1, 0x7f0d0234

    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->hideButton(I)Lcom/maxmpz/widget/base/FastButton;

    const v1, 0x7f0d0232

    .line 264
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->hideButton(I)Lcom/maxmpz/widget/base/FastButton;

    :cond_6a
    const v0, 0x7f0d0233

    move-object/from16 v1, v26

    .line 265
    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    .line 266
    check-cast v0, Lcom/maxmpz/widget/base/FastButton;

    if-eqz v0, :cond_6b

    const v2, 0x7f080205

    .line 267
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 268
    invoke-virtual {v0, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const/4 v8, 0x0

    .line 269
    invoke-virtual {v0, v8}, Landroid/view/View;->setVisibility(I)V

    goto :goto_5a

    :cond_6b
    const/4 v8, 0x0

    :goto_5a
    const v0, 0x7f0d0490

    .line 270
    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_6c

    const/16 v2, 0x8

    .line 271
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 272
    :cond_6c
    invoke-virtual {v6, v8}, Landroid/view/View;->setVisibility(I)V

    const v0, 0x7f0d001d

    .line 273
    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    .line 274
    check-cast v0, Lcom/maxmpz/widget/base/FastTextView;

    if-eqz v0, :cond_6d

    const v1, 0x7f020223

    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->e0(I)V

    :cond_6d
    move-object/from16 v1, v27

    .line 275
    iget-object v0, v1, Lׅ/zb;->B:Landroid/app/Activity;

    const v2, 0x7f0800ef

    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    .line 276
    iput-object v2, v1, Lcom/maxmpz/widget/base/DialogBehavior;->i:Ljava/lang/CharSequence;

    .line 277
    iget v3, v1, Lcom/maxmpz/widget/base/DialogBehavior;->f:I

    const/4 v15, 0x1

    if-eqz v3, :cond_6e

    if-eq v3, v15, :cond_6e

    goto :goto_5b

    .line 278
    :cond_6e
    invoke-virtual {v0, v2}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 279
    :goto_5b
    invoke-virtual {v1, v15}, Lcom/maxmpz/widget/base/DialogBehavior;->о(Z)V

    goto :goto_5e

    :goto_5c
    const/4 v2, -0x6

    if-eq v0, v2, :cond_73

    const/4 v2, -0x5

    if-eq v0, v2, :cond_72

    const/4 v2, -0x4

    if-eq v0, v2, :cond_71

    const/4 v2, -0x3

    if-eq v0, v2, :cond_70

    const/4 v15, -0x2

    if-eq v0, v15, :cond_6f

    const/4 v5, 0x0

    goto :goto_5d

    :cond_6f
    const v5, 0x7f08007b

    goto :goto_5d

    :cond_70
    const v5, 0x7f08007e

    goto :goto_5d

    :cond_71
    const v5, 0x7f08007c

    goto :goto_5d

    :cond_72
    const v5, 0x7f08007f

    goto :goto_5d

    :cond_73
    const v5, 0x7f08007d

    .line 280
    :goto_5d
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const v2, 0x7f0800f0

    invoke-virtual {v0, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object v10

    if-eqz v5, :cond_74

    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, v5}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object v16

    :cond_74
    move-object/from16 v11, v16

    const/4 v12, 0x1

    const/16 v13, 0x7d0

    const/4 v9, 0x0

    move-object v8, v1

    invoke-virtual/range {v8 .. v13}, Lcom/maxmpz/widget/base/DialogBehavior;->c(ILjava/lang/CharSequence;Ljava/lang/CharSequence;ZI)V

    :cond_75
    :goto_5e
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :sswitch_data_0
    .sparse-switch
        0xe63 -> :sswitch_f
        0x183ae -> :sswitch_e
        0x18c6e -> :sswitch_d
        0x1b5d8 -> :sswitch_c
        0x1b5f5 -> :sswitch_b
        0x1b612 -> :sswitch_a
        0x1b671 -> :sswitch_9
        0x1be6d -> :sswitch_8
        0x2ef282 -> :sswitch_7
        0x3001c2 -> :sswitch_6
        0x350598 -> :sswitch_5
        0x350c9e -> :sswitch_4
        0x35181f -> :sswitch_3
        0x1a19a8df -> :sswitch_2
        0x1a19a8fc -> :sswitch_1
        0x1bb25299 -> :sswitch_0
    .end sparse-switch
.end method
