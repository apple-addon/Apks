.class public Lcom/google/android/material/button/MaterialButtonToggleGroup;
.super Landroid/widget/LinearLayout;
.source "_"


# static fields
.field public static final synthetic О:I


# instance fields
.field public final A:Lׅ/cq0;

.field public final B:Ljava/util/ArrayList;

.field public H:[Ljava/lang/Integer;

.field public final K:Lׅ/bq0;

.field public final P:Z

.field public p:I

.field public final x:Lׅ/yf0;

.field public final y:Ljava/util/LinkedHashSet;

.field public Р:Z

.field public final р:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const v0, 0x7f0e0a6c

    .line 2
    .line 3
    .line 4
    const v4, 0x7f010b2e

    .line 5
    .line 6
    .line 7
    invoke-static {p1, p2, v4, v0}, Lׅ/u31;->v(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, p1, p2, v4}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->B:Ljava/util/ArrayList;

    .line 20
    .line 21
    new-instance p1, Lׅ/cq0;

    .line 22
    .line 23
    invoke-direct {p1, p0}, Lׅ/cq0;-><init>(Lcom/google/android/material/button/MaterialButtonToggleGroup;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->A:Lׅ/cq0;

    .line 27
    .line 28
    new-instance p1, Lׅ/yf0;

    .line 29
    .line 30
    const/4 v0, 0x6

    .line 31
    invoke-direct {p1, v0, p0}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->x:Lׅ/yf0;

    .line 35
    .line 36
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 37
    .line 38
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->y:Ljava/util/LinkedHashSet;

    .line 42
    .line 43
    new-instance p1, Lׅ/bq0;

    .line 44
    .line 45
    invoke-direct {p1, p0}, Lׅ/bq0;-><init>(Lcom/google/android/material/button/MaterialButtonToggleGroup;)V

    .line 46
    .line 47
    .line 48
    iput-object p1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->K:Lׅ/bq0;

    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    iput-boolean p1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->Р:Z

    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const v5, 0x7f0e0a6c

    .line 58
    .line 59
    .line 60
    new-array v6, p1, [I

    .line 61
    .line 62
    sget-object v3, Lׅ/va1;->Р:[I

    .line 63
    .line 64
    move-object v2, p2

    .line 65
    invoke-static/range {v1 .. v6}, Lׅ/uh;->T(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    const/4 v0, 0x2

    .line 70
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    iget-boolean v1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->P:Z

    .line 75
    .line 76
    const/4 v2, -0x1

    .line 77
    const/4 v3, 0x1

    .line 78
    if-eq v1, v0, :cond_1

    .line 79
    .line 80
    iput-boolean v0, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->P:Z

    .line 81
    .line 82
    iput-boolean v3, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->Р:Z

    .line 83
    .line 84
    const/4 v0, 0x0

    .line 85
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-ge v0, v1, :cond_0

    .line 90
    .line 91
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    check-cast v1, Lcom/google/android/material/button/MaterialButton;

    .line 96
    .line 97
    invoke-virtual {v1, p1}, Lcom/google/android/material/button/MaterialButton;->setChecked(Z)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->B()V

    .line 104
    .line 105
    .line 106
    add-int/lit8 v0, v0, 0x1

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_0
    iput-boolean p1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->Р:Z

    .line 110
    .line 111
    iput v2, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->p:I

    .line 112
    .line 113
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->B()V

    .line 114
    .line 115
    .line 116
    :cond_1
    invoke-virtual {p2, p1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    iput v0, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->p:I

    .line 121
    .line 122
    invoke-virtual {p2, v3, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    iput-boolean p1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->р:Z

    .line 127
    .line 128
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->setChildrenDrawingOrderEnabled(Z)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 132
    .line 133
    .line 134
    sget-object p1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 135
    .line 136
    invoke-virtual {p0, v3}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 137
    .line 138
    .line 139
    return-void
.end method


# virtual methods
.method public final A(IZ)Z
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-ge v2, v3, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Lcom/google/android/material/button/MaterialButton;

    .line 19
    .line 20
    iget-boolean v4, v3, Lcom/google/android/material/button/MaterialButton;->o:Z

    .line 21
    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-boolean v2, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->р:Z

    .line 39
    .line 40
    const/4 v3, 0x1

    .line 41
    if-eqz v2, :cond_3

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_3

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    instance-of v0, p2, Lcom/google/android/material/button/MaterialButton;

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    iput-boolean v3, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->Р:Z

    .line 58
    .line 59
    check-cast p2, Lcom/google/android/material/button/MaterialButton;

    .line 60
    .line 61
    invoke-virtual {p2, v3}, Lcom/google/android/material/button/MaterialButton;->setChecked(Z)V

    .line 62
    .line 63
    .line 64
    iput-boolean v1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->Р:Z

    .line 65
    .line 66
    :cond_2
    iput p1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->p:I

    .line 67
    .line 68
    return v1

    .line 69
    :cond_3
    if-eqz p2, :cond_5

    .line 70
    .line 71
    iget-boolean p2, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->P:Z

    .line 72
    .line 73
    if-eqz p2, :cond_5

    .line 74
    .line 75
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    const/4 p2, 0x0

    .line 87
    :goto_1
    if-ge p2, p1, :cond_5

    .line 88
    .line 89
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    add-int/lit8 p2, p2, 0x1

    .line 94
    .line 95
    check-cast v2, Ljava/lang/Integer;

    .line 96
    .line 97
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    invoke-virtual {p0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    instance-of v4, v2, Lcom/google/android/material/button/MaterialButton;

    .line 106
    .line 107
    if-eqz v4, :cond_4

    .line 108
    .line 109
    iput-boolean v3, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->Р:Z

    .line 110
    .line 111
    check-cast v2, Lcom/google/android/material/button/MaterialButton;

    .line 112
    .line 113
    invoke-virtual {v2, v1}, Lcom/google/android/material/button/MaterialButton;->setChecked(Z)V

    .line 114
    .line 115
    .line 116
    iput-boolean v1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->Р:Z

    .line 117
    .line 118
    :cond_4
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->B()V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_5
    return v3
.end method

.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->y:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/google/android/material/timepicker/X;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/google/android/material/timepicker/X;->В()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public final addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V
    .locals 6

    .line 1
    instance-of v0, p1, Lcom/google/android/material/button/MaterialButton;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string p1, "MaterialButtonToggleGroup"

    .line 6
    .line 7
    const-string p2, "Child views must be of type MaterialButton."

    .line 8
    .line 9
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-super {p0, p1, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 14
    .line 15
    .line 16
    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    .line 17
    .line 18
    iget-object p2, p1, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    const/4 v0, -0x1

    .line 25
    if-ne p3, v0, :cond_1

    .line 26
    .line 27
    sget-object p3, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 28
    .line 29
    invoke-static {}, Landroid/view/View;->generateViewId()I

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    invoke-virtual {p1, p3}, Landroid/view/View;->setId(I)V

    .line 34
    .line 35
    .line 36
    :cond_1
    const/4 p3, 0x1

    .line 37
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 38
    .line 39
    .line 40
    sget-object v0, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    iput-boolean p3, p2, Lׅ/aq0;->Р:Z

    .line 52
    .line 53
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->A:Lׅ/cq0;

    .line 54
    .line 55
    iget-object v1, p1, Lcom/google/android/material/button/MaterialButton;->K:Ljava/util/LinkedHashSet;

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->x:Lׅ/yf0;

    .line 61
    .line 62
    iput-object v0, p1, Lcom/google/android/material/button/MaterialButton;->H:Lׅ/yf0;

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_5

    .line 69
    .line 70
    iput-boolean p3, p2, Lׅ/aq0;->Н:Z

    .line 71
    .line 72
    const/4 v0, 0x0

    .line 73
    invoke-virtual {p2, v0}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {p2, p3}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    if-eqz v1, :cond_5

    .line 82
    .line 83
    iget v3, p2, Lׅ/aq0;->X:I

    .line 84
    .line 85
    int-to-float v3, v3

    .line 86
    iget-object v4, p2, Lׅ/aq0;->у:Landroid/content/res/ColorStateList;

    .line 87
    .line 88
    iget-object v5, v1, Lׅ/nq0;->B:Lׅ/mq0;

    .line 89
    .line 90
    iput v3, v5, Lׅ/mq0;->у:F

    .line 91
    .line 92
    invoke-virtual {v1}, Lׅ/nq0;->invalidateSelf()V

    .line 93
    .line 94
    .line 95
    iget-object v3, v1, Lׅ/nq0;->B:Lׅ/mq0;

    .line 96
    .line 97
    iget-object v5, v3, Lׅ/mq0;->A:Landroid/content/res/ColorStateList;

    .line 98
    .line 99
    if-eq v5, v4, :cond_3

    .line 100
    .line 101
    iput-object v4, v3, Lׅ/mq0;->A:Landroid/content/res/ColorStateList;

    .line 102
    .line 103
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-virtual {v1, v3}, Lׅ/nq0;->onStateChange([I)Z

    .line 108
    .line 109
    .line 110
    :cond_3
    if-eqz v2, :cond_5

    .line 111
    .line 112
    iget v1, p2, Lׅ/aq0;->X:I

    .line 113
    .line 114
    int-to-float v1, v1

    .line 115
    iget-boolean v3, p2, Lׅ/aq0;->Н:Z

    .line 116
    .line 117
    if-eqz v3, :cond_4

    .line 118
    .line 119
    iget-object v0, p2, Lׅ/aq0;->В:Lcom/google/android/material/button/MaterialButton;

    .line 120
    .line 121
    const v3, 0x7f01099b

    .line 122
    .line 123
    .line 124
    invoke-static {v0, v3}, Lׅ/vs;->р(Landroid/view/View;I)I

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    :cond_4
    iget-object v3, v2, Lׅ/nq0;->B:Lׅ/mq0;

    .line 129
    .line 130
    iput v1, v3, Lׅ/mq0;->у:F

    .line 131
    .line 132
    invoke-virtual {v2}, Lׅ/nq0;->invalidateSelf()V

    .line 133
    .line 134
    .line 135
    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    iget-object v1, v2, Lׅ/nq0;->B:Lׅ/mq0;

    .line 140
    .line 141
    iget-object v3, v1, Lׅ/mq0;->A:Landroid/content/res/ColorStateList;

    .line 142
    .line 143
    if-eq v3, v0, :cond_5

    .line 144
    .line 145
    iput-object v0, v1, Lׅ/mq0;->A:Landroid/content/res/ColorStateList;

    .line 146
    .line 147
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {v2, v0}, Lׅ/nq0;->onStateChange([I)Z

    .line 152
    .line 153
    .line 154
    :cond_5
    iget-boolean v0, p1, Lcom/google/android/material/button/MaterialButton;->o:Z

    .line 155
    .line 156
    if-eqz v0, :cond_6

    .line 157
    .line 158
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    invoke-virtual {p0, v0, p3}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->A(IZ)Z

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 166
    .line 167
    .line 168
    move-result p3

    .line 169
    iput p3, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->p:I

    .line 170
    .line 171
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->B()V

    .line 172
    .line 173
    .line 174
    :cond_6
    invoke-virtual {p1}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 175
    .line 176
    .line 177
    move-result p3

    .line 178
    if-eqz p3, :cond_7

    .line 179
    .line 180
    iget-object p2, p2, Lׅ/aq0;->B:Lׅ/lu1;

    .line 181
    .line 182
    new-instance p3, Lׅ/dq0;

    .line 183
    .line 184
    iget-object v0, p2, Lׅ/lu1;->х:Lׅ/fq;

    .line 185
    .line 186
    iget-object v1, p2, Lׅ/lu1;->x:Lׅ/fq;

    .line 187
    .line 188
    iget-object v2, p2, Lׅ/lu1;->Х:Lׅ/fq;

    .line 189
    .line 190
    iget-object p2, p2, Lׅ/lu1;->X:Lׅ/fq;

    .line 191
    .line 192
    invoke-direct {p3, v0, v1, v2, p2}, Lׅ/dq0;-><init>(Lׅ/fq;Lׅ/fq;Lׅ/fq;Lׅ/fq;)V

    .line 193
    .line 194
    .line 195
    iget-object p2, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->B:Ljava/util/ArrayList;

    .line 196
    .line 197
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    new-instance p2, Lׅ/gf;

    .line 201
    .line 202
    const/4 p3, 0x3

    .line 203
    invoke-direct {p2, p3, p0}, Lׅ/gf;-><init>(ILjava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    invoke-static {p1, p2}, Lׅ/t72;->О(Landroid/view/View;Lׅ/i1;)V

    .line 207
    .line 208
    .line 209
    return-void

    .line 210
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 211
    .line 212
    const-string p2, "Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background."

    .line 213
    .line 214
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    throw p1
.end method

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    new-instance v0, Ljava/util/TreeMap;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->K:Lׅ/bq0;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/TreeMap;-><init>(Ljava/util/Comparator;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_0
    if-ge v3, v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    check-cast v4, Lcom/google/android/material/button/MaterialButton;

    .line 21
    .line 22
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-virtual {v0, v4, v5}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    add-int/lit8 v3, v3, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {v0}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-array v1, v2, [Ljava/lang/Integer;

    .line 37
    .line 38
    invoke-interface {v0, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, [Ljava/lang/Integer;

    .line 43
    .line 44
    iput-object v0, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->H:[Ljava/lang/Integer;

    .line 45
    .line 46
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    const-class v0, Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getChildDrawingOrder(II)I
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->H:[Ljava/lang/Integer;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    array-length v0, p1

    .line 6
    if-lt p2, v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    aget-object p1, p1, p2

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_1
    :goto_0
    const-string p1, "MaterialButtonToggleGroup"

    .line 17
    .line 18
    const-string v0, "Child order wasn\'t updated"

    .line 19
    .line 20
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    return p2
.end method

.method public final onFinishInflate()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/widget/LinearLayout;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->p:I

    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {v0, v1}, Lcom/google/android/material/button/MaterialButton;->setChecked(Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-ge v1, v3, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    instance-of v3, v3, Lcom/google/android/material/button/MaterialButton;

    .line 18
    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->А(I)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-boolean v1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->P:Z

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    const/4 v1, 0x2

    .line 40
    :goto_1
    invoke-static {v3, v2, v0, v1}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;->obtain(IIZI)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final onMeasure(II)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->х()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->В()V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1, p2}, Landroid/widget/LinearLayout;->onMeasure(II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onViewRemoved(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->onViewRemoved(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lcom/google/android/material/button/MaterialButton;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->A:Lׅ/cq0;

    .line 12
    .line 13
    iget-object v2, v0, Lcom/google/android/material/button/MaterialButton;->K:Ljava/util/LinkedHashSet;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iput-object v1, v0, Lcom/google/android/material/button/MaterialButton;->H:Lׅ/yf0;

    .line 20
    .line 21
    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-ltz p1, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->B:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->х()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->В()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final А(I)Z
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public final В()V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    const/4 v3, -0x1

    .line 8
    if-ge v2, v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0, v2}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->А(I)Z

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v2, -0x1

    .line 21
    :goto_1
    if-ne v2, v3, :cond_2

    .line 22
    .line 23
    goto/16 :goto_7

    .line 24
    .line 25
    :cond_2
    add-int/lit8 v0, v2, 0x1

    .line 26
    .line 27
    :goto_2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-ge v0, v4, :cond_7

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    check-cast v4, Lcom/google/android/material/button/MaterialButton;

    .line 38
    .line 39
    add-int/lit8 v5, v0, -0x1

    .line 40
    .line 41
    invoke-virtual {p0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    check-cast v5, Lcom/google/android/material/button/MaterialButton;

    .line 46
    .line 47
    invoke-virtual {v4}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    if-eqz v6, :cond_3

    .line 52
    .line 53
    iget-object v6, v4, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 54
    .line 55
    iget v6, v6, Lׅ/aq0;->X:I

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_3
    const/4 v6, 0x0

    .line 59
    :goto_3
    invoke-virtual {v5}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    if-eqz v7, :cond_4

    .line 64
    .line 65
    iget-object v5, v5, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 66
    .line 67
    iget v5, v5, Lׅ/aq0;->X:I

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_4
    const/4 v5, 0x0

    .line 71
    :goto_4
    invoke-static {v6, v5}, Ljava/lang/Math;->min(II)I

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    instance-of v7, v6, Landroid/widget/LinearLayout$LayoutParams;

    .line 80
    .line 81
    if-eqz v7, :cond_5

    .line 82
    .line 83
    check-cast v6, Landroid/widget/LinearLayout$LayoutParams;

    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_5
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    .line 87
    .line 88
    iget v8, v6, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 89
    .line 90
    iget v6, v6, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 91
    .line 92
    invoke-direct {v7, v8, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 93
    .line 94
    .line 95
    move-object v6, v7

    .line 96
    :goto_5
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    if-nez v7, :cond_6

    .line 101
    .line 102
    invoke-virtual {v6, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 103
    .line 104
    .line 105
    neg-int v5, v5

    .line 106
    invoke-virtual {v6, v5}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 107
    .line 108
    .line 109
    iput v1, v6, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_6
    iput v1, v6, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 113
    .line 114
    neg-int v5, v5

    .line 115
    iput v5, v6, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 116
    .line 117
    invoke-virtual {v6, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 118
    .line 119
    .line 120
    :goto_6
    invoke-virtual {v4, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 121
    .line 122
    .line 123
    add-int/lit8 v0, v0, 0x1

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_7
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_a

    .line 131
    .line 132
    if-ne v2, v3, :cond_8

    .line 133
    .line 134
    goto :goto_7

    .line 135
    :cond_8
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    .line 140
    .line 141
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 146
    .line 147
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    const/4 v3, 0x1

    .line 152
    if-ne v2, v3, :cond_9

    .line 153
    .line 154
    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 155
    .line 156
    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 157
    .line 158
    return-void

    .line 159
    :cond_9
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 163
    .line 164
    .line 165
    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 166
    .line 167
    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 168
    .line 169
    :cond_a
    :goto_7
    return-void
.end method

.method public final х()V
    .locals 12

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    :goto_0
    const/4 v4, -0x1

    .line 12
    if-ge v3, v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, v3}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->А(I)Z

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v3, -0x1

    .line 25
    :goto_1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/4 v5, 0x1

    .line 30
    sub-int/2addr v1, v5

    .line 31
    :goto_2
    if-ltz v1, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->А(I)Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-eqz v6, :cond_2

    .line 38
    .line 39
    move v4, v1

    .line 40
    goto :goto_3

    .line 41
    :cond_2
    add-int/lit8 v1, v1, -0x1

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_3
    :goto_3
    const/4 v1, 0x0

    .line 45
    :goto_4
    if-ge v1, v0, :cond_f

    .line 46
    .line 47
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    check-cast v6, Lcom/google/android/material/button/MaterialButton;

    .line 52
    .line 53
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    const/16 v8, 0x8

    .line 58
    .line 59
    if-ne v7, v8, :cond_4

    .line 60
    .line 61
    goto/16 :goto_9

    .line 62
    .line 63
    :cond_4
    invoke-virtual {v6}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    if-eqz v7, :cond_e

    .line 68
    .line 69
    iget-object v7, v6, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 70
    .line 71
    iget-object v7, v7, Lׅ/aq0;->B:Lׅ/lu1;

    .line 72
    .line 73
    invoke-virtual {v7}, Lׅ/lu1;->Х()Lׅ/lu1;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    iget-object v8, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->B:Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v8

    .line 83
    check-cast v8, Lׅ/dq0;

    .line 84
    .line 85
    if-ne v3, v4, :cond_5

    .line 86
    .line 87
    goto :goto_7

    .line 88
    :cond_5
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 89
    .line 90
    .line 91
    move-result v9

    .line 92
    if-nez v9, :cond_6

    .line 93
    .line 94
    const/4 v9, 0x1

    .line 95
    goto :goto_5

    .line 96
    :cond_6
    const/4 v9, 0x0

    .line 97
    :goto_5
    sget-object v10, Lׅ/dq0;->х:Lׅ/t0;

    .line 98
    .line 99
    if-ne v1, v3, :cond_9

    .line 100
    .line 101
    if-eqz v9, :cond_8

    .line 102
    .line 103
    invoke-static {p0}, Lׅ/g12;->х(Landroid/view/View;)Z

    .line 104
    .line 105
    .line 106
    move-result v9

    .line 107
    if-eqz v9, :cond_7

    .line 108
    .line 109
    new-instance v9, Lׅ/dq0;

    .line 110
    .line 111
    iget-object v11, v8, Lׅ/dq0;->B:Lׅ/fq;

    .line 112
    .line 113
    iget-object v8, v8, Lׅ/dq0;->А:Lׅ/fq;

    .line 114
    .line 115
    invoke-direct {v9, v10, v10, v11, v8}, Lׅ/dq0;-><init>(Lׅ/fq;Lׅ/fq;Lׅ/fq;Lׅ/fq;)V

    .line 116
    .line 117
    .line 118
    :goto_6
    move-object v8, v9

    .line 119
    goto :goto_7

    .line 120
    :cond_7
    new-instance v9, Lׅ/dq0;

    .line 121
    .line 122
    iget-object v11, v8, Lׅ/dq0;->В:Lׅ/fq;

    .line 123
    .line 124
    iget-object v8, v8, Lׅ/dq0;->A:Lׅ/fq;

    .line 125
    .line 126
    invoke-direct {v9, v11, v8, v10, v10}, Lׅ/dq0;-><init>(Lׅ/fq;Lׅ/fq;Lׅ/fq;Lׅ/fq;)V

    .line 127
    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_8
    new-instance v9, Lׅ/dq0;

    .line 131
    .line 132
    iget-object v11, v8, Lׅ/dq0;->В:Lׅ/fq;

    .line 133
    .line 134
    iget-object v8, v8, Lׅ/dq0;->B:Lׅ/fq;

    .line 135
    .line 136
    invoke-direct {v9, v11, v10, v8, v10}, Lׅ/dq0;-><init>(Lׅ/fq;Lׅ/fq;Lׅ/fq;Lׅ/fq;)V

    .line 137
    .line 138
    .line 139
    goto :goto_6

    .line 140
    :cond_9
    if-ne v1, v4, :cond_c

    .line 141
    .line 142
    if-eqz v9, :cond_b

    .line 143
    .line 144
    invoke-static {p0}, Lׅ/g12;->х(Landroid/view/View;)Z

    .line 145
    .line 146
    .line 147
    move-result v9

    .line 148
    if-eqz v9, :cond_a

    .line 149
    .line 150
    new-instance v9, Lׅ/dq0;

    .line 151
    .line 152
    iget-object v11, v8, Lׅ/dq0;->В:Lׅ/fq;

    .line 153
    .line 154
    iget-object v8, v8, Lׅ/dq0;->A:Lׅ/fq;

    .line 155
    .line 156
    invoke-direct {v9, v11, v8, v10, v10}, Lׅ/dq0;-><init>(Lׅ/fq;Lׅ/fq;Lׅ/fq;Lׅ/fq;)V

    .line 157
    .line 158
    .line 159
    goto :goto_6

    .line 160
    :cond_a
    new-instance v9, Lׅ/dq0;

    .line 161
    .line 162
    iget-object v11, v8, Lׅ/dq0;->B:Lׅ/fq;

    .line 163
    .line 164
    iget-object v8, v8, Lׅ/dq0;->А:Lׅ/fq;

    .line 165
    .line 166
    invoke-direct {v9, v10, v10, v11, v8}, Lׅ/dq0;-><init>(Lׅ/fq;Lׅ/fq;Lׅ/fq;Lׅ/fq;)V

    .line 167
    .line 168
    .line 169
    goto :goto_6

    .line 170
    :cond_b
    new-instance v9, Lׅ/dq0;

    .line 171
    .line 172
    iget-object v11, v8, Lׅ/dq0;->A:Lׅ/fq;

    .line 173
    .line 174
    iget-object v8, v8, Lׅ/dq0;->А:Lׅ/fq;

    .line 175
    .line 176
    invoke-direct {v9, v10, v11, v10, v8}, Lׅ/dq0;-><init>(Lׅ/fq;Lׅ/fq;Lׅ/fq;Lׅ/fq;)V

    .line 177
    .line 178
    .line 179
    goto :goto_6

    .line 180
    :cond_c
    const/4 v8, 0x0

    .line 181
    :goto_7
    if-nez v8, :cond_d

    .line 182
    .line 183
    new-instance v8, Lׅ/t0;

    .line 184
    .line 185
    const/4 v9, 0x0

    .line 186
    invoke-direct {v8, v9}, Lׅ/t0;-><init>(F)V

    .line 187
    .line 188
    .line 189
    iput-object v8, v7, Lׅ/lu1;->х:Lׅ/fq;

    .line 190
    .line 191
    new-instance v8, Lׅ/t0;

    .line 192
    .line 193
    invoke-direct {v8, v9}, Lׅ/t0;-><init>(F)V

    .line 194
    .line 195
    .line 196
    iput-object v8, v7, Lׅ/lu1;->Х:Lׅ/fq;

    .line 197
    .line 198
    new-instance v8, Lׅ/t0;

    .line 199
    .line 200
    invoke-direct {v8, v9}, Lׅ/t0;-><init>(F)V

    .line 201
    .line 202
    .line 203
    iput-object v8, v7, Lׅ/lu1;->X:Lׅ/fq;

    .line 204
    .line 205
    new-instance v8, Lׅ/t0;

    .line 206
    .line 207
    invoke-direct {v8, v9}, Lׅ/t0;-><init>(F)V

    .line 208
    .line 209
    .line 210
    iput-object v8, v7, Lׅ/lu1;->x:Lׅ/fq;

    .line 211
    .line 212
    goto :goto_8

    .line 213
    :cond_d
    iget-object v9, v8, Lׅ/dq0;->В:Lׅ/fq;

    .line 214
    .line 215
    iput-object v9, v7, Lׅ/lu1;->х:Lׅ/fq;

    .line 216
    .line 217
    iget-object v9, v8, Lׅ/dq0;->A:Lׅ/fq;

    .line 218
    .line 219
    iput-object v9, v7, Lׅ/lu1;->x:Lׅ/fq;

    .line 220
    .line 221
    iget-object v9, v8, Lׅ/dq0;->B:Lׅ/fq;

    .line 222
    .line 223
    iput-object v9, v7, Lׅ/lu1;->Х:Lׅ/fq;

    .line 224
    .line 225
    iget-object v8, v8, Lׅ/dq0;->А:Lׅ/fq;

    .line 226
    .line 227
    iput-object v8, v7, Lׅ/lu1;->X:Lׅ/fq;

    .line 228
    .line 229
    :goto_8
    invoke-virtual {v7}, Lׅ/lu1;->В()Lׅ/lu1;

    .line 230
    .line 231
    .line 232
    move-result-object v7

    .line 233
    invoke-virtual {v6, v7}, Lcom/google/android/material/button/MaterialButton;->В(Lׅ/lu1;)V

    .line 234
    .line 235
    .line 236
    :goto_9
    add-int/lit8 v1, v1, 0x1

    .line 237
    .line 238
    goto/16 :goto_4

    .line 239
    .line 240
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 241
    .line 242
    const-string v1, "Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background."

    .line 243
    .line 244
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    throw v0

    .line 248
    :cond_f
    return-void
.end method
