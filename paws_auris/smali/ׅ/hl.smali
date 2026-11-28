.class public final Lׅ/hl;
.super Lׅ/i1;
.source "_"


# static fields
.field public static final H:Landroid/graphics/Rect;


# instance fields
.field public final A:Landroid/graphics/Rect;

.field public K:I

.field public final X:[I

.field public final x:Landroid/view/accessibility/AccessibilityManager;

.field public final y:Lcom/google/android/material/chip/Chip;

.field public К:I

.field public final synthetic Н:Lcom/google/android/material/chip/Chip;

.field public final Х:Landroid/graphics/Rect;

.field public у:Lׅ/v20;

.field public final х:Landroid/graphics/Rect;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    const v1, 0x7fffffff

    .line 4
    .line 5
    .line 6
    const/high16 v2, -0x80000000

    .line 7
    .line 8
    invoke-direct {v0, v1, v1, v2, v2}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lׅ/hl;->H:Landroid/graphics/Rect;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/chip/Chip;Lcom/google/android/material/chip/Chip;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lׅ/hl;->Н:Lcom/google/android/material/chip/Chip;

    .line 2
    .line 3
    invoke-direct {p0}, Lׅ/i1;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroid/graphics/Rect;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/hl;->A:Landroid/graphics/Rect;

    .line 12
    .line 13
    new-instance p1, Landroid/graphics/Rect;

    .line 14
    .line 15
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lׅ/hl;->х:Landroid/graphics/Rect;

    .line 19
    .line 20
    new-instance p1, Landroid/graphics/Rect;

    .line 21
    .line 22
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lׅ/hl;->Х:Landroid/graphics/Rect;

    .line 26
    .line 27
    const/4 p1, 0x2

    .line 28
    new-array p1, p1, [I

    .line 29
    .line 30
    iput-object p1, p0, Lׅ/hl;->X:[I

    .line 31
    .line 32
    const/high16 p1, -0x80000000

    .line 33
    .line 34
    iput p1, p0, Lׅ/hl;->К:I

    .line 35
    .line 36
    iput p1, p0, Lׅ/hl;->K:I

    .line 37
    .line 38
    iput-object p2, p0, Lׅ/hl;->y:Lcom/google/android/material/chip/Chip;

    .line 39
    .line 40
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const-string v0, "accessibility"

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Landroid/view/accessibility/AccessibilityManager;

    .line 51
    .line 52
    iput-object p1, p0, Lׅ/hl;->x:Landroid/view/accessibility/AccessibilityManager;

    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    invoke-virtual {p2, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2}, Landroid/view/View;->getImportantForAccessibility()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_0

    .line 63
    .line 64
    invoke-virtual {p2, p1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 65
    .line 66
    .line 67
    :cond_0
    return-void
.end method


# virtual methods
.method public final A(Landroid/view/View;Lׅ/n1;)V
    .locals 3

    .line 1
    iget-object v0, p2, Lׅ/n1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/i1;->В:Landroid/view/View$AccessibilityDelegate;

    .line 4
    .line 5
    invoke-virtual {v1, p1, v0}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lׅ/hl;->Н:Lcom/google/android/material/chip/Chip;

    .line 9
    .line 10
    iget-object v1, p1, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-boolean v1, v1, Lׅ/jl;->E:Z

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/view/View;->isClickable()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/google/android/material/chip/Chip;->getAccessibilityClassName()Ljava/lang/CharSequence;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 45
    .line 46
    const/16 v2, 0x17

    .line 47
    .line 48
    if-lt v1, v2, :cond_1

    .line 49
    .line 50
    invoke-virtual {p2, p1}, Lׅ/n1;->H(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    invoke-virtual {v0, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final B(Landroid/view/View;)Lׅ/c5;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/hl;->у:Lׅ/v20;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lׅ/v20;

    .line 6
    .line 7
    invoke-direct {p1, p0}, Lׅ/v20;-><init>(Lׅ/hl;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lׅ/hl;->у:Lׅ/v20;

    .line 11
    .line 12
    :cond_0
    iget-object p1, p0, Lׅ/hl;->у:Lׅ/v20;

    .line 13
    .line 14
    return-object p1
.end method

.method public final К(II)V
    .locals 5

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    if-eq p1, v0, :cond_5

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/hl;->x:Landroid/view/accessibility/AccessibilityManager;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_2

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lׅ/hl;->y:Lcom/google/android/material/chip/Chip;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_1
    const/4 v2, -0x1

    .line 25
    if-eq p1, v2, :cond_4

    .line 26
    .line 27
    invoke-static {p2}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p0, p1}, Lׅ/hl;->у(I)Lׅ/n1;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v2}, Lׅ/n1;->Х()Ljava/lang/CharSequence;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    iget-object v2, v2, Lׅ/n1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 47
    .line 48
    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->getContentDescription()Ljava/lang/CharSequence;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {p2, v3}, Landroid/view/accessibility/AccessibilityRecord;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->isScrollable()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    invoke-virtual {p2, v3}, Landroid/view/accessibility/AccessibilityRecord;->setScrollable(Z)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->isPassword()Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    invoke-virtual {p2, v3}, Landroid/view/accessibility/AccessibilityRecord;->setPassword(Z)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->isEnabled()Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    invoke-virtual {p2, v3}, Landroid/view/accessibility/AccessibilityRecord;->setEnabled(Z)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->isChecked()Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    invoke-virtual {p2, v3}, Landroid/view/accessibility/AccessibilityRecord;->setChecked(Z)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    if-eqz v3, :cond_3

    .line 92
    .line 93
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityRecord;->getContentDescription()Ljava/lang/CharSequence;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    if-eqz v3, :cond_2

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 101
    .line 102
    const-string p2, "Callbacks must add text or a content description in populateEventForVirtualViewId()"

    .line 103
    .line 104
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw p1

    .line 108
    :cond_3
    :goto_0
    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->getClassName()Ljava/lang/CharSequence;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-virtual {p2, v2}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p2, v0, p1}, Landroid/view/accessibility/AccessibilityRecord;->setSource(Landroid/view/View;I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityEvent;->setPackageName(Ljava/lang/CharSequence;)V

    .line 127
    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_4
    invoke-static {p2}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-virtual {v0, p2}, Landroid/view/View;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 135
    .line 136
    .line 137
    :goto_1
    invoke-interface {v1, v0, p2}, Landroid/view/ViewParent;->requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 138
    .line 139
    .line 140
    :cond_5
    :goto_2
    return-void
.end method

.method public final у(I)Lׅ/n1;
    .locals 13

    .line 1
    const/4 v0, -0x1

    .line 2
    iget-object v1, p0, Lׅ/hl;->y:Lcom/google/android/material/chip/Chip;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    if-ne p1, v0, :cond_4

    .line 6
    .line 7
    invoke-static {v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->obtain(Landroid/view/View;)Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance v0, Lׅ/n1;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Lׅ/n1;-><init>(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 14
    .line 15
    .line 16
    sget-object v3, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lcom/google/android/material/chip/Chip;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 19
    .line 20
    .line 21
    new-instance v3, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    sget-object v4, Lcom/google/android/material/chip/Chip;->a:Landroid/graphics/Rect;

    .line 34
    .line 35
    iget-object v4, p0, Lׅ/hl;->Н:Lcom/google/android/material/chip/Chip;

    .line 36
    .line 37
    iget-object v4, v4, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 38
    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    iget-object v4, v4, Lׅ/jl;->v:Landroid/graphics/drawable/Drawable;

    .line 42
    .line 43
    if-eqz v4, :cond_0

    .line 44
    .line 45
    instance-of v5, v4, Lׅ/mb2;

    .line 46
    .line 47
    if-eqz v5, :cond_0

    .line 48
    .line 49
    check-cast v4, Lׅ/mb2;

    .line 50
    .line 51
    :cond_0
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->getChildCount()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-lez p1, :cond_2

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-gtz p1, :cond_1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 65
    .line 66
    const-string v0, "Views cannot have both real and virtual children"

    .line 67
    .line 68
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p1

    .line 72
    :cond_2
    :goto_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    :goto_1
    if-ge v2, p1, :cond_3

    .line 77
    .line 78
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    check-cast v4, Ljava/lang/Integer;

    .line 83
    .line 84
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    iget-object v5, v0, Lׅ/n1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 89
    .line 90
    invoke-virtual {v5, v1, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addChild(Landroid/view/View;I)V

    .line 91
    .line 92
    .line 93
    add-int/lit8 v2, v2, 0x1

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_3
    return-object v0

    .line 97
    :cond_4
    invoke-static {}, Landroid/view/accessibility/AccessibilityNodeInfo;->obtain()Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    new-instance v3, Lׅ/n1;

    .line 102
    .line 103
    invoke-direct {v3, v0}, Lׅ/n1;-><init>(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 104
    .line 105
    .line 106
    const/4 v4, 0x1

    .line 107
    invoke-virtual {v0, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setEnabled(Z)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setFocusable(Z)V

    .line 111
    .line 112
    .line 113
    const-string v5, "android.view.View"

    .line 114
    .line 115
    invoke-virtual {v0, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 116
    .line 117
    .line 118
    sget-object v5, Lׅ/hl;->H:Landroid/graphics/Rect;

    .line 119
    .line 120
    invoke-virtual {v0, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInParent(Landroid/graphics/Rect;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInScreen(Landroid/graphics/Rect;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setParent(Landroid/view/View;)V

    .line 127
    .line 128
    .line 129
    iget-object v6, v3, Lׅ/n1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 130
    .line 131
    const-string v7, ""

    .line 132
    .line 133
    if-ne p1, v4, :cond_7

    .line 134
    .line 135
    iget-object v8, p0, Lׅ/hl;->Н:Lcom/google/android/material/chip/Chip;

    .line 136
    .line 137
    invoke-virtual {v8}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 138
    .line 139
    .line 140
    move-result-object v9

    .line 141
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 142
    .line 143
    .line 144
    move-result-object v10

    .line 145
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 146
    .line 147
    .line 148
    move-result v11

    .line 149
    if-nez v11, :cond_5

    .line 150
    .line 151
    move-object v7, v9

    .line 152
    :cond_5
    new-array v9, v4, [Ljava/lang/Object;

    .line 153
    .line 154
    aput-object v7, v9, v2

    .line 155
    .line 156
    const v7, 0x7f0803b9

    .line 157
    .line 158
    .line 159
    invoke-virtual {v10, v7, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v7

    .line 167
    invoke-virtual {v6, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 168
    .line 169
    .line 170
    iget-object v7, v8, Lcom/google/android/material/chip/Chip;->c:Landroid/graphics/RectF;

    .line 171
    .line 172
    invoke-virtual {v7}, Landroid/graphics/RectF;->setEmpty()V

    .line 173
    .line 174
    .line 175
    iget-object v9, v8, Lcom/google/android/material/chip/Chip;->K:Lׅ/jl;

    .line 176
    .line 177
    if-eqz v9, :cond_6

    .line 178
    .line 179
    iget-object v9, v9, Lׅ/jl;->v:Landroid/graphics/drawable/Drawable;

    .line 180
    .line 181
    if-eqz v9, :cond_6

    .line 182
    .line 183
    instance-of v10, v9, Lׅ/mb2;

    .line 184
    .line 185
    if-eqz v10, :cond_6

    .line 186
    .line 187
    check-cast v9, Lׅ/mb2;

    .line 188
    .line 189
    :cond_6
    iget-object v9, v8, Lcom/google/android/material/chip/Chip;->С:Landroid/graphics/Rect;

    .line 190
    .line 191
    iget v10, v7, Landroid/graphics/RectF;->left:F

    .line 192
    .line 193
    float-to-int v10, v10

    .line 194
    iget v11, v7, Landroid/graphics/RectF;->top:F

    .line 195
    .line 196
    float-to-int v11, v11

    .line 197
    iget v12, v7, Landroid/graphics/RectF;->right:F

    .line 198
    .line 199
    float-to-int v12, v12

    .line 200
    iget v7, v7, Landroid/graphics/RectF;->bottom:F

    .line 201
    .line 202
    float-to-int v7, v7

    .line 203
    invoke-virtual {v9, v10, v11, v12, v7}, Landroid/graphics/Rect;->set(IIII)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v6, v9}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInParent(Landroid/graphics/Rect;)V

    .line 207
    .line 208
    .line 209
    sget-object v7, Lׅ/j1;->х:Lׅ/j1;

    .line 210
    .line 211
    invoke-virtual {v3, v7}, Lׅ/n1;->B(Lׅ/j1;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v8}, Landroid/view/View;->isEnabled()Z

    .line 215
    .line 216
    .line 217
    move-result v7

    .line 218
    invoke-virtual {v6, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setEnabled(Z)V

    .line 219
    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_7
    invoke-virtual {v6, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 223
    .line 224
    .line 225
    sget-object v7, Lcom/google/android/material/chip/Chip;->a:Landroid/graphics/Rect;

    .line 226
    .line 227
    invoke-virtual {v6, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInParent(Landroid/graphics/Rect;)V

    .line 228
    .line 229
    .line 230
    :goto_2
    invoke-virtual {v3}, Lׅ/n1;->Х()Ljava/lang/CharSequence;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    if-nez v6, :cond_9

    .line 235
    .line 236
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->getContentDescription()Ljava/lang/CharSequence;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    if-eqz v6, :cond_8

    .line 241
    .line 242
    goto :goto_3

    .line 243
    :cond_8
    new-instance p1, Ljava/lang/RuntimeException;

    .line 244
    .line 245
    const-string v0, "Callbacks must add text or a content description in populateNodeForVirtualViewId()"

    .line 246
    .line 247
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    throw p1

    .line 251
    :cond_9
    :goto_3
    iget-object v6, p0, Lׅ/hl;->х:Landroid/graphics/Rect;

    .line 252
    .line 253
    invoke-virtual {v0, v6}, Landroid/view/accessibility/AccessibilityNodeInfo;->getBoundsInParent(Landroid/graphics/Rect;)V

    .line 254
    .line 255
    .line 256
    iget-object v7, p0, Lׅ/hl;->A:Landroid/graphics/Rect;

    .line 257
    .line 258
    invoke-virtual {v0, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getBoundsInScreen(Landroid/graphics/Rect;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v6, v5}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v8

    .line 265
    if-eqz v8, :cond_b

    .line 266
    .line 267
    invoke-virtual {v7, v5}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v8

    .line 271
    if-nez v8, :cond_a

    .line 272
    .line 273
    goto :goto_4

    .line 274
    :cond_a
    new-instance p1, Ljava/lang/RuntimeException;

    .line 275
    .line 276
    const-string v0, "Callbacks must set parent bounds or screen bounds in populateNodeForVirtualViewId()"

    .line 277
    .line 278
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    throw p1

    .line 282
    :cond_b
    :goto_4
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->getActions()I

    .line 283
    .line 284
    .line 285
    move-result v8

    .line 286
    and-int/lit8 v9, v8, 0x40

    .line 287
    .line 288
    if-nez v9, :cond_17

    .line 289
    .line 290
    const/16 v9, 0x80

    .line 291
    .line 292
    and-int/2addr v8, v9

    .line 293
    if-nez v8, :cond_16

    .line 294
    .line 295
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 296
    .line 297
    .line 298
    move-result-object v8

    .line 299
    invoke-virtual {v8}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v8

    .line 303
    invoke-virtual {v0, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setPackageName(Ljava/lang/CharSequence;)V

    .line 304
    .line 305
    .line 306
    iput p1, v3, Lׅ/n1;->B:I

    .line 307
    .line 308
    invoke-virtual {v0, v1, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setSource(Landroid/view/View;I)V

    .line 309
    .line 310
    .line 311
    iget v8, p0, Lׅ/hl;->К:I

    .line 312
    .line 313
    if-ne v8, p1, :cond_c

    .line 314
    .line 315
    invoke-virtual {v0, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setAccessibilityFocused(Z)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v3, v9}, Lׅ/n1;->В(I)V

    .line 319
    .line 320
    .line 321
    goto :goto_5

    .line 322
    :cond_c
    invoke-virtual {v0, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setAccessibilityFocused(Z)V

    .line 323
    .line 324
    .line 325
    const/16 v8, 0x40

    .line 326
    .line 327
    invoke-virtual {v3, v8}, Lׅ/n1;->В(I)V

    .line 328
    .line 329
    .line 330
    :goto_5
    iget v8, p0, Lׅ/hl;->K:I

    .line 331
    .line 332
    if-ne v8, p1, :cond_d

    .line 333
    .line 334
    const/4 p1, 0x1

    .line 335
    goto :goto_6

    .line 336
    :cond_d
    const/4 p1, 0x0

    .line 337
    :goto_6
    if-eqz p1, :cond_e

    .line 338
    .line 339
    const/4 v8, 0x2

    .line 340
    invoke-virtual {v3, v8}, Lׅ/n1;->В(I)V

    .line 341
    .line 342
    .line 343
    goto :goto_7

    .line 344
    :cond_e
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->isFocusable()Z

    .line 345
    .line 346
    .line 347
    move-result v8

    .line 348
    if-eqz v8, :cond_f

    .line 349
    .line 350
    invoke-virtual {v3, v4}, Lׅ/n1;->В(I)V

    .line 351
    .line 352
    .line 353
    :cond_f
    :goto_7
    invoke-virtual {v0, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setFocused(Z)V

    .line 354
    .line 355
    .line 356
    iget-object p1, p0, Lׅ/hl;->X:[I

    .line 357
    .line 358
    invoke-virtual {v1, p1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v7, v5}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v5

    .line 365
    if-eqz v5, :cond_10

    .line 366
    .line 367
    invoke-virtual {v0, v6}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInParent(Landroid/graphics/Rect;)V

    .line 368
    .line 369
    .line 370
    new-instance v5, Landroid/graphics/Rect;

    .line 371
    .line 372
    invoke-direct {v5}, Landroid/graphics/Rect;-><init>()V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v5, v6}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v1, p1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 379
    .line 380
    .line 381
    aget v6, p1, v2

    .line 382
    .line 383
    invoke-virtual {v1}, Landroid/view/View;->getScrollX()I

    .line 384
    .line 385
    .line 386
    move-result v8

    .line 387
    sub-int/2addr v6, v8

    .line 388
    aget v8, p1, v4

    .line 389
    .line 390
    invoke-virtual {v1}, Landroid/view/View;->getScrollY()I

    .line 391
    .line 392
    .line 393
    move-result v9

    .line 394
    sub-int/2addr v8, v9

    .line 395
    invoke-virtual {v5, v6, v8}, Landroid/graphics/Rect;->offset(II)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v0, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInScreen(Landroid/graphics/Rect;)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v0, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getBoundsInScreen(Landroid/graphics/Rect;)V

    .line 402
    .line 403
    .line 404
    :cond_10
    iget-object v5, p0, Lׅ/hl;->Х:Landroid/graphics/Rect;

    .line 405
    .line 406
    invoke-virtual {v1, v5}, Landroid/view/View;->getLocalVisibleRect(Landroid/graphics/Rect;)Z

    .line 407
    .line 408
    .line 409
    move-result v6

    .line 410
    if-eqz v6, :cond_15

    .line 411
    .line 412
    aget v2, p1, v2

    .line 413
    .line 414
    invoke-virtual {v1}, Landroid/view/View;->getScrollX()I

    .line 415
    .line 416
    .line 417
    move-result v6

    .line 418
    sub-int/2addr v2, v6

    .line 419
    aget p1, p1, v4

    .line 420
    .line 421
    invoke-virtual {v1}, Landroid/view/View;->getScrollY()I

    .line 422
    .line 423
    .line 424
    move-result v6

    .line 425
    sub-int/2addr p1, v6

    .line 426
    invoke-virtual {v5, v2, p1}, Landroid/graphics/Rect;->offset(II)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v7, v5}, Landroid/graphics/Rect;->intersect(Landroid/graphics/Rect;)Z

    .line 430
    .line 431
    .line 432
    move-result p1

    .line 433
    if-eqz p1, :cond_15

    .line 434
    .line 435
    invoke-virtual {v0, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInScreen(Landroid/graphics/Rect;)V

    .line 436
    .line 437
    .line 438
    invoke-virtual {v7}, Landroid/graphics/Rect;->isEmpty()Z

    .line 439
    .line 440
    .line 441
    move-result p1

    .line 442
    if-eqz p1, :cond_11

    .line 443
    .line 444
    goto :goto_9

    .line 445
    :cond_11
    invoke-virtual {v1}, Landroid/view/View;->getWindowVisibility()I

    .line 446
    .line 447
    .line 448
    move-result p1

    .line 449
    if-eqz p1, :cond_12

    .line 450
    .line 451
    goto :goto_9

    .line 452
    :cond_12
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 453
    .line 454
    .line 455
    move-result-object p1

    .line 456
    :goto_8
    instance-of v1, p1, Landroid/view/View;

    .line 457
    .line 458
    if-eqz v1, :cond_14

    .line 459
    .line 460
    check-cast p1, Landroid/view/View;

    .line 461
    .line 462
    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    .line 463
    .line 464
    .line 465
    move-result v1

    .line 466
    const/4 v2, 0x0

    .line 467
    cmpg-float v1, v1, v2

    .line 468
    .line 469
    if-lez v1, :cond_15

    .line 470
    .line 471
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 472
    .line 473
    .line 474
    move-result v1

    .line 475
    if-eqz v1, :cond_13

    .line 476
    .line 477
    goto :goto_9

    .line 478
    :cond_13
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 479
    .line 480
    .line 481
    move-result-object p1

    .line 482
    goto :goto_8

    .line 483
    :cond_14
    if-eqz p1, :cond_15

    .line 484
    .line 485
    invoke-virtual {v0, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setVisibleToUser(Z)V

    .line 486
    .line 487
    .line 488
    :cond_15
    :goto_9
    return-object v3

    .line 489
    :cond_16
    new-instance p1, Ljava/lang/RuntimeException;

    .line 490
    .line 491
    const-string v0, "Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()"

    .line 492
    .line 493
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    throw p1

    .line 497
    :cond_17
    new-instance p1, Ljava/lang/RuntimeException;

    .line 498
    .line 499
    const-string v0, "Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()"

    .line 500
    .line 501
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    throw p1
.end method
