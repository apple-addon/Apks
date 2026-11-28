.class Lcom/google/android/material/timepicker/TimePickerView;
.super Landroidx/constraintlayout/widget/ConstraintLayout;
.source "_"


# static fields
.field public static final synthetic С:I


# instance fields
.field public final C:Lcom/google/android/material/button/MaterialButtonToggleGroup;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/constraintlayout/widget/ConstraintLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    new-instance p2, Lcom/google/android/material/timepicker/х;

    .line 6
    .line 7
    invoke-direct {p2, p0}, Lcom/google/android/material/timepicker/х;-><init>(Lcom/google/android/material/timepicker/TimePickerView;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const v0, 0x7f0400c3

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    const p1, 0x7f0d05c5

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lcom/google/android/material/timepicker/ClockFaceView;

    .line 28
    .line 29
    const p1, 0x7f0d05c9

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 37
    .line 38
    iput-object p1, p0, Lcom/google/android/material/timepicker/TimePickerView;->C:Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 39
    .line 40
    new-instance v0, Lcom/google/android/material/timepicker/X;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    iget-object p1, p1, Lcom/google/android/material/button/MaterialButtonToggleGroup;->y:Ljava/util/LinkedHashSet;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    const p1, 0x7f0d05cf

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Lcom/google/android/material/chip/Chip;

    .line 58
    .line 59
    const v0, 0x7f0d05cb

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Lcom/google/android/material/chip/Chip;

    .line 67
    .line 68
    const v1, 0x7f0d05c6

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Lcom/google/android/material/timepicker/ClockHandView;

    .line 76
    .line 77
    sget-object v1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 78
    .line 79
    const/4 v1, 0x2

    .line 80
    invoke-virtual {p1, v1}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 84
    .line 85
    .line 86
    new-instance v1, Landroid/view/GestureDetector;

    .line 87
    .line 88
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    new-instance v3, Lcom/google/android/material/timepicker/y;

    .line 93
    .line 94
    invoke-direct {v3, p0}, Lcom/google/android/material/timepicker/y;-><init>(Lcom/google/android/material/timepicker/TimePickerView;)V

    .line 95
    .line 96
    .line 97
    invoke-direct {v1, v2, v3}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    .line 98
    .line 99
    .line 100
    new-instance v2, Lׅ/we;

    .line 101
    .line 102
    const/4 v3, 0x4

    .line 103
    invoke-direct {v2, v3, v1}, Lׅ/we;-><init>(ILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 110
    .line 111
    .line 112
    const/16 v1, 0xc

    .line 113
    .line 114
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    const v2, 0x7f0d07d8

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1, v2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    const/16 v1, 0xa

    .line 125
    .line 126
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 137
    .line 138
    .line 139
    return-void
.end method


# virtual methods
.method public final onAttachedToWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/TimePickerView;->х()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    if-ne p1, p0, :cond_0

    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/TimePickerView;->х()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final х()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/TimePickerView;->C:Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    new-instance v0, Lׅ/gp;

    .line 10
    .line 11
    invoke-direct {v0}, Lׅ/gp;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p0}, Lׅ/gp;->B(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 15
    .line 16
    .line 17
    sget-object v1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    const/4 v1, 0x2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v1, 0x1

    .line 28
    :goto_0
    const v2, 0x7f0d05c4

    .line 29
    .line 30
    .line 31
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    iget-object v4, v0, Lׅ/gp;->А:Ljava/util/HashMap;

    .line 36
    .line 37
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, Lׅ/bp;

    .line 52
    .line 53
    const/4 v3, -0x1

    .line 54
    packed-switch v1, :pswitch_data_0

    .line 55
    .line 56
    .line 57
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 58
    .line 59
    const-string v1, "unknown constraint"

    .line 60
    .line 61
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :pswitch_0
    iget-object v1, v2, Lׅ/bp;->A:Lׅ/cp;

    .line 66
    .line 67
    iput v3, v1, Lׅ/cp;->p:I

    .line 68
    .line 69
    iput v3, v1, Lׅ/cp;->О:I

    .line 70
    .line 71
    iput v3, v1, Lׅ/cp;->h:I

    .line 72
    .line 73
    iput v3, v1, Lׅ/cp;->n:I

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :pswitch_1
    iget-object v1, v2, Lׅ/bp;->A:Lׅ/cp;

    .line 77
    .line 78
    iput v3, v1, Lׅ/cp;->P:I

    .line 79
    .line 80
    iput v3, v1, Lׅ/cp;->р:I

    .line 81
    .line 82
    iput v3, v1, Lׅ/cp;->i:I

    .line 83
    .line 84
    iput v3, v1, Lׅ/cp;->q:I

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :pswitch_2
    iget-object v1, v2, Lׅ/bp;->A:Lׅ/cp;

    .line 88
    .line 89
    iput v3, v1, Lׅ/cp;->Р:I

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :pswitch_3
    iget-object v1, v2, Lׅ/bp;->A:Lׅ/cp;

    .line 93
    .line 94
    iput v3, v1, Lׅ/cp;->Н:I

    .line 95
    .line 96
    iput v3, v1, Lׅ/cp;->H:I

    .line 97
    .line 98
    iput v3, v1, Lׅ/cp;->g:I

    .line 99
    .line 100
    iput v3, v1, Lׅ/cp;->m:I

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :pswitch_4
    iget-object v1, v2, Lׅ/bp;->A:Lׅ/cp;

    .line 104
    .line 105
    iput v3, v1, Lׅ/cp;->K:I

    .line 106
    .line 107
    iput v3, v1, Lׅ/cp;->К:I

    .line 108
    .line 109
    iput v3, v1, Lׅ/cp;->f:I

    .line 110
    .line 111
    iput v3, v1, Lׅ/cp;->k:I

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :pswitch_5
    iget-object v1, v2, Lׅ/bp;->A:Lׅ/cp;

    .line 115
    .line 116
    iput v3, v1, Lׅ/cp;->у:I

    .line 117
    .line 118
    iput v3, v1, Lׅ/cp;->y:I

    .line 119
    .line 120
    iput v3, v1, Lׅ/cp;->e:I

    .line 121
    .line 122
    iput v3, v1, Lׅ/cp;->l:I

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :pswitch_6
    iget-object v1, v2, Lׅ/bp;->A:Lׅ/cp;

    .line 126
    .line 127
    iput v3, v1, Lׅ/cp;->x:I

    .line 128
    .line 129
    iput v3, v1, Lׅ/cp;->X:I

    .line 130
    .line 131
    iput v3, v1, Lׅ/cp;->d:I

    .line 132
    .line 133
    iput v3, v1, Lׅ/cp;->j:I

    .line 134
    .line 135
    :cond_1
    :goto_1
    invoke-virtual {v0, p0}, Lׅ/gp;->В(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 136
    .line 137
    .line 138
    const/4 v0, 0x0

    .line 139
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->p:Lׅ/gp;

    .line 140
    .line 141
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    .line 142
    .line 143
    .line 144
    :cond_2
    return-void

    .line 145
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
