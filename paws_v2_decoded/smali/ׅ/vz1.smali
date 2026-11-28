.class public abstract Lׅ/vz1;
.super Lcom/maxmpz/widget/base/FastLayout;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lׅ/c30;


# instance fields
.field public D:Lcom/maxmpz/audioplayer/preference/TagsPreference;

.field public E:Z

.field public final F:Z

.field public final G:I

.field public final I:I

.field public final J:I

.field public final L:Ljava/lang/String;

.field public final t:Landroid/widget/TextView;

.field public u:Landroid/widget/TextView;

.field public v:Ljava/lang/String;

.field public w:I

.field public z:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x64

    .line 5
    .line 6
    iput v0, p0, Lׅ/vz1;->w:I

    .line 7
    .line 8
    sget-object v0, Lׅ/m91;->G0:[I

    .line 9
    .line 10
    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const/4 p3, 0x2

    .line 15
    const/4 p4, 0x1

    .line 16
    invoke-virtual {p2, p3, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    iput-boolean p3, p0, Lׅ/vz1;->F:Z

    .line 21
    .line 22
    const/4 p3, 0x3

    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-virtual {p2, p3, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 25
    .line 26
    .line 27
    move-result p3

    .line 28
    iput p3, p0, Lׅ/vz1;->I:I

    .line 29
    .line 30
    const/4 p3, 0x4

    .line 31
    invoke-virtual {p2, p3, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    iput p3, p0, Lׅ/vz1;->G:I

    .line 36
    .line 37
    invoke-virtual {p2, p4, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 38
    .line 39
    .line 40
    move-result p3

    .line 41
    iput p3, p0, Lׅ/vz1;->J:I

    .line 42
    .line 43
    invoke-virtual {p2, v0, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    if-eqz p3, :cond_0

    .line 48
    .line 49
    new-instance p3, Landroid/widget/TextView;

    .line 50
    .line 51
    const/4 p4, 0x0

    .line 52
    const v1, 0x7f0e0632

    .line 53
    .line 54
    .line 55
    invoke-direct {p3, p1, p4, v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 56
    .line 57
    .line 58
    iput-object p3, p0, Lׅ/vz1;->t:Landroid/widget/TextView;

    .line 59
    .line 60
    new-instance p4, Lׅ/f30;

    .line 61
    .line 62
    const/4 v0, -0x1

    .line 63
    const/4 v1, -0x2

    .line 64
    invoke-direct {p4, v0, v1}, Lׅ/f30;-><init>(II)V

    .line 65
    .line 66
    .line 67
    iget v0, p4, Lׅ/f30;->C:I

    .line 68
    .line 69
    const/high16 v1, 0x2000000

    .line 70
    .line 71
    or-int/2addr v0, v1

    .line 72
    iput v0, p4, Lׅ/f30;->C:I

    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 83
    .line 84
    const/high16 v0, 0x41800000    # 16.0f

    .line 85
    .line 86
    mul-float p1, p1, v0

    .line 87
    .line 88
    const/high16 v0, 0x3f000000    # 0.5f

    .line 89
    .line 90
    add-float/2addr p1, v0

    .line 91
    float-to-int p1, p1

    .line 92
    iput p1, p4, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 93
    .line 94
    const/16 p1, 0x8

    .line 95
    .line 96
    invoke-virtual {p3, p1}, Landroid/view/View;->setVisibility(I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, p3, p4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 100
    .line 101
    .line 102
    :cond_0
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 103
    .line 104
    .line 105
    const-string p1, ""

    .line 106
    .line 107
    iput-object p1, p0, Lׅ/vz1;->L:Ljava/lang/String;

    .line 108
    .line 109
    return-void
.end method


# virtual methods
.method public onAttachedToWindow()V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super {v0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/vz1;->x1()V

    .line 7
    .line 8
    .line 9
    iget-boolean v1, v0, Lׅ/vz1;->E:Z

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    invoke-static {v0}, Lׅ/yn1;->у(Landroid/view/ViewGroup;)Lׅ/mm1;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v3, "null cannot be cast to non-null type android.view.View"

    .line 24
    .line 25
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast v2, Landroid/view/View;

    .line 29
    .line 30
    new-instance v4, Lׅ/nm1;

    .line 31
    .line 32
    const/4 v11, 0x1

    .line 33
    invoke-direct {v4, v2, v11}, Lׅ/nm1;-><init>(Landroid/view/View;Z)V

    .line 34
    .line 35
    .line 36
    move-object v3, v1

    .line 37
    check-cast v3, Lׅ/rm1;

    .line 38
    .line 39
    const v5, 0x7f0d0154

    .line 40
    .line 41
    .line 42
    const/4 v6, 0x0

    .line 43
    const/4 v7, 0x0

    .line 44
    const/4 v8, 0x0

    .line 45
    const/4 v9, 0x0

    .line 46
    const/4 v10, 0x0

    .line 47
    invoke-virtual/range {v3 .. v10}, Lׅ/rm1;->B(Lׅ/nm1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    const/4 v2, 0x0

    .line 55
    :goto_0
    if-ge v2, v1, :cond_1

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    const-string v5, "TAG"

    .line 62
    .line 63
    invoke-virtual {v4}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    if-eqz v5, :cond_0

    .line 72
    .line 73
    new-instance v13, Lׅ/nm1;

    .line 74
    .line 75
    invoke-direct {v13, v4, v11}, Lׅ/nm1;-><init>(Landroid/view/View;Z)V

    .line 76
    .line 77
    .line 78
    const/16 v18, 0x0

    .line 79
    .line 80
    const/16 v19, 0x0

    .line 81
    .line 82
    const v14, 0x7f0d0154

    .line 83
    .line 84
    .line 85
    const/4 v15, 0x0

    .line 86
    const/16 v16, 0x0

    .line 87
    .line 88
    const/16 v17, 0x0

    .line 89
    .line 90
    move-object v12, v3

    .line 91
    invoke-virtual/range {v12 .. v19}, Lׅ/rm1;->B(Lׅ/nm1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 92
    .line 93
    .line 94
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 10

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    const-string v0, "TAG"

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_4

    .line 15
    .line 16
    invoke-static {p1}, Lׅ/yn1;->y(Landroid/view/View;)Lׅ/mm1;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-eqz v0, :cond_3

    .line 22
    .line 23
    move-object v2, v0

    .line 24
    check-cast v2, Lׅ/rm1;

    .line 25
    .line 26
    iget v0, v2, Lׅ/rm1;->B:I

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget v4, v2, Lׅ/rm1;->X:I

    .line 32
    .line 33
    invoke-virtual {p1, v4}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lׅ/nm1;

    .line 38
    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    new-instance v0, Lׅ/nm1;

    .line 42
    .line 43
    invoke-direct {v0, p1, v1}, Lׅ/nm1;-><init>(Landroid/view/View;Z)V

    .line 44
    .line 45
    .line 46
    :cond_2
    move-object v3, v0

    .line 47
    const v0, 0x3dcccccd    # 0.1f

    .line 48
    .line 49
    .line 50
    iput v0, v3, Lׅ/nm1;->Р:F

    .line 51
    .line 52
    iget v0, v3, Lׅ/nm1;->A:I

    .line 53
    .line 54
    or-int/lit16 v0, v0, 0x400

    .line 55
    .line 56
    iput v0, v3, Lׅ/nm1;->A:I

    .line 57
    .line 58
    const/16 v0, 0x8

    .line 59
    .line 60
    invoke-virtual {v3, v0}, Lׅ/nm1;->А(I)V

    .line 61
    .line 62
    .line 63
    const/4 v8, 0x0

    .line 64
    const/4 v9, 0x0

    .line 65
    const/4 v5, 0x0

    .line 66
    const/4 v6, 0x0

    .line 67
    const/4 v7, 0x0

    .line 68
    invoke-virtual/range {v2 .. v9}, Lׅ/rm1;->B(Lׅ/nm1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 69
    .line 70
    .line 71
    iget v0, p0, Lׅ/vz1;->z:I

    .line 72
    .line 73
    add-int/lit8 v0, v0, -0x1

    .line 74
    .line 75
    iput v0, p0, Lׅ/vz1;->z:I

    .line 76
    .line 77
    invoke-virtual {p0}, Lׅ/vz1;->x1()V

    .line 78
    .line 79
    .line 80
    new-instance v0, Lׅ/o10;

    .line 81
    .line 82
    const/4 v3, 0x6

    .line 83
    invoke-direct {v0, p0, v3, p1}, Lׅ/o10;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    const/high16 p1, 0x3e800000    # 0.25f

    .line 87
    .line 88
    invoke-virtual {v2, v4, p1, v1, v0}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_3
    invoke-virtual {p0, p1, v1}, Lׅ/vz1;->w1(Landroid/view/View;Z)V

    .line 93
    .line 94
    .line 95
    :cond_4
    :goto_0
    return-void
.end method

.method public final u1(Landroid/content/Context;Landroid/view/View;Ljava/lang/String;Z)Lׅ/uz1;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    invoke-static {v0}, Lׅ/yn1;->у(Landroid/view/ViewGroup;)Lׅ/mm1;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    const/4 v5, 0x1

    .line 14
    const/4 v6, 0x0

    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    if-eqz p4, :cond_0

    .line 18
    .line 19
    const/4 v7, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v7, 0x0

    .line 22
    :goto_0
    iget-boolean v8, v0, Lׅ/vz1;->E:Z

    .line 23
    .line 24
    if-eqz v8, :cond_1

    .line 25
    .line 26
    iget v8, v0, Lׅ/vz1;->G:I

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    iget v8, v0, Lׅ/vz1;->I:I

    .line 30
    .line 31
    :goto_1
    instance-of v9, v2, Lׅ/uz1;

    .line 32
    .line 33
    const/4 v10, 0x0

    .line 34
    if-eqz v9, :cond_2

    .line 35
    .line 36
    check-cast v2, Lׅ/uz1;

    .line 37
    .line 38
    invoke-virtual {v2}, Landroid/view/View;->isAttachedToWindow()Z

    .line 39
    .line 40
    .line 41
    move-result v9

    .line 42
    if-nez v9, :cond_2

    .line 43
    .line 44
    iget v9, v2, Lׅ/uz1;->w0:I

    .line 45
    .line 46
    if-ne v9, v8, :cond_2

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    new-instance v2, Lׅ/uz1;

    .line 50
    .line 51
    invoke-direct {v2, v1, v10, v6, v8}, Lcom/maxmpz/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 52
    .line 53
    .line 54
    iput v8, v2, Lׅ/uz1;->w0:I

    .line 55
    .line 56
    :goto_2
    invoke-virtual {v2, v3}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-boolean v9, v0, Lׅ/vz1;->E:Z

    .line 60
    .line 61
    if-nez v9, :cond_3

    .line 62
    .line 63
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_3
    invoke-virtual {v2, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, v6}, Landroid/view/View;->setClickable(Z)V

    .line 71
    .line 72
    .line 73
    :goto_3
    const-string v9, "TAG"

    .line 74
    .line 75
    invoke-virtual {v2, v9}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    new-instance v9, Lׅ/f30;

    .line 79
    .line 80
    invoke-direct {v9, v1, v10, v6, v8}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 81
    .line 82
    .line 83
    if-eqz v7, :cond_4

    .line 84
    .line 85
    const/4 v11, 0x4

    .line 86
    goto :goto_4

    .line 87
    :cond_4
    const/4 v11, 0x0

    .line 88
    :goto_4
    invoke-virtual {v2, v11}, Landroid/view/View;->setVisibility(I)V

    .line 89
    .line 90
    .line 91
    if-eqz v7, :cond_5

    .line 92
    .line 93
    const v11, 0x3dcccccd    # 0.1f

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2, v11}, Landroid/view/View;->setScaleX(F)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2, v11}, Landroid/view/View;->setScaleY(F)V

    .line 100
    .line 101
    .line 102
    :cond_5
    invoke-virtual {v0, v2, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->о(Landroid/view/View;)V

    .line 106
    .line 107
    .line 108
    if-eqz v4, :cond_6

    .line 109
    .line 110
    move-object v9, v4

    .line 111
    check-cast v9, Lׅ/rm1;

    .line 112
    .line 113
    iget v9, v9, Lׅ/rm1;->X:I

    .line 114
    .line 115
    move v13, v9

    .line 116
    goto :goto_5

    .line 117
    :cond_6
    const v9, 0x7f0d0154

    .line 118
    .line 119
    .line 120
    const v13, 0x7f0d0154

    .line 121
    .line 122
    .line 123
    :goto_5
    new-instance v12, Lׅ/nm1;

    .line 124
    .line 125
    invoke-direct {v12, v2, v5}, Lׅ/nm1;-><init>(Landroid/view/View;Z)V

    .line 126
    .line 127
    .line 128
    if-eqz v4, :cond_8

    .line 129
    .line 130
    invoke-virtual {v12, v6}, Lׅ/nm1;->А(I)V

    .line 131
    .line 132
    .line 133
    if-eqz v7, :cond_7

    .line 134
    .line 135
    new-instance v15, Lׅ/f30;

    .line 136
    .line 137
    invoke-direct {v15, v1, v10, v6, v8}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 138
    .line 139
    .line 140
    const/16 v18, 0x0

    .line 141
    .line 142
    move-object v11, v4

    .line 143
    check-cast v11, Lׅ/rm1;

    .line 144
    .line 145
    const/4 v14, 0x0

    .line 146
    const/16 v16, 0x0

    .line 147
    .line 148
    const/16 v17, 0x0

    .line 149
    .line 150
    invoke-virtual/range {v11 .. v18}, Lׅ/rm1;->B(Lׅ/nm1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 151
    .line 152
    .line 153
    const/high16 v1, 0x3f800000    # 1.0f

    .line 154
    .line 155
    iput v1, v12, Lׅ/nm1;->Р:F

    .line 156
    .line 157
    iget v1, v12, Lׅ/nm1;->A:I

    .line 158
    .line 159
    or-int/lit16 v1, v1, 0x400

    .line 160
    .line 161
    iput v1, v12, Lׅ/nm1;->A:I

    .line 162
    .line 163
    goto :goto_6

    .line 164
    :cond_7
    const/16 v18, 0x0

    .line 165
    .line 166
    move-object v11, v4

    .line 167
    check-cast v11, Lׅ/rm1;

    .line 168
    .line 169
    const/4 v14, 0x0

    .line 170
    const/4 v15, 0x0

    .line 171
    const/16 v16, 0x0

    .line 172
    .line 173
    const/16 v17, 0x0

    .line 174
    .line 175
    invoke-virtual/range {v11 .. v18}, Lׅ/rm1;->B(Lׅ/nm1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 176
    .line 177
    .line 178
    :cond_8
    :goto_6
    if-eqz v7, :cond_9

    .line 179
    .line 180
    new-instance v1, Lׅ/ka1;

    .line 181
    .line 182
    const/16 v6, 0x9

    .line 183
    .line 184
    invoke-direct {v1, v2, v6, v4}, Lׅ/ka1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    check-cast v4, Lׅ/rm1;

    .line 188
    .line 189
    const/high16 v6, 0x3e800000    # 0.25f

    .line 190
    .line 191
    invoke-virtual {v4, v13, v6, v5, v1}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 192
    .line 193
    .line 194
    :cond_9
    iget v1, v0, Lׅ/vz1;->z:I

    .line 195
    .line 196
    add-int/2addr v1, v5

    .line 197
    iput v1, v0, Lׅ/vz1;->z:I

    .line 198
    .line 199
    invoke-virtual {v0}, Lׅ/vz1;->x1()V

    .line 200
    .line 201
    .line 202
    iget-object v1, v0, Lׅ/vz1;->D:Lcom/maxmpz/audioplayer/preference/TagsPreference;

    .line 203
    .line 204
    if-eqz v1, :cond_a

    .line 205
    .line 206
    invoke-interface {v1, v3}, Lׅ/tz1;->onTagAdded(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    :cond_a
    return-object v2
.end method

.method public final v1(Ljava/util/ArrayList;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    :goto_0
    const/4 v1, -0x1

    .line 8
    if-ge v1, v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "TAG"

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 27
    .line 28
    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-object p1, p0, Lׅ/vz1;->D:Lcom/maxmpz/audioplayer/preference/TagsPreference;

    .line 38
    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    invoke-interface {p1}, Lׅ/tz1;->onTagsCleared()V

    .line 42
    .line 43
    .line 44
    :cond_2
    const/4 p1, 0x0

    .line 45
    iput p1, p0, Lׅ/vz1;->z:I

    .line 46
    .line 47
    invoke-virtual {p0}, Lׅ/vz1;->x1()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final w1(Landroid/view/View;Z)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ltz v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 8
    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    iget p2, p0, Lׅ/vz1;->z:I

    .line 13
    .line 14
    if-lez p2, :cond_0

    .line 15
    .line 16
    add-int/lit8 p2, p2, -0x1

    .line 17
    .line 18
    iput p2, p0, Lׅ/vz1;->z:I

    .line 19
    .line 20
    invoke-virtual {p0}, Lׅ/vz1;->x1()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p2, p0, Lׅ/vz1;->D:Lcom/maxmpz/audioplayer/preference/TagsPreference;

    .line 24
    .line 25
    if-eqz p2, :cond_2

    .line 26
    .line 27
    check-cast p1, Lcom/maxmpz/widget/base/FastTextView;

    .line 28
    .line 29
    iget-object p1, p1, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 30
    .line 31
    invoke-static {p1}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-nez p1, :cond_1

    .line 36
    .line 37
    const-string p1, ""

    .line 38
    .line 39
    :cond_1
    invoke-interface {p2, p1}, Lׅ/tz1;->onTagRemoved(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public final x1()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/vz1;->u:Landroid/widget/TextView;

    .line 2
    .line 3
    iget v1, p0, Lׅ/vz1;->z:I

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    if-nez v1, :cond_4

    .line 8
    .line 9
    iget-boolean v1, p0, Lׅ/vz1;->F:Z

    .line 10
    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    new-instance v0, Landroid/widget/TextView;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const/4 v3, 0x0

    .line 23
    const v4, 0x7f0e062f

    .line 24
    .line 25
    .line 26
    invoke-direct {v0, v2, v3, v1, v4}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lׅ/vz1;->u:Landroid/widget/TextView;

    .line 30
    .line 31
    new-instance v2, Lׅ/f30;

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-direct {v2, v5, v3, v1, v4}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lׅ/vz1;->v:Ljava/lang/String;

    .line 41
    .line 42
    const-string v3, " -"

    .line 43
    .line 44
    const-string v4, "- "

    .line 45
    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-nez v5, :cond_0

    .line 53
    .line 54
    const-string v1, ""

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-static {v4, v1, v3}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const v5, 0x7f080005

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-static {v4, v1, v3}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_2
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_3
    if-eqz v0, :cond_5

    .line 93
    .line 94
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_4
    if-eqz v0, :cond_5

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 101
    .line 102
    .line 103
    :cond_5
    return-void
.end method

.method public final y0()Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/vz1;->z:I

    .line 2
    .line 3
    if-gtz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method
