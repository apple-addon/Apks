.class public Lcom/apple/android/music/common/views/ExpandCollapseTextView;
.super Lcom/apple/android/music/common/views/CustomTextView;
.source "MusicApp"


# static fields
.field public static final synthetic h0:I


# instance fields
.field public W:Z

.field public a0:I

.field public b0:Ljava/lang/String;

.field public c0:Ljava/lang/String;

.field public d0:Ljava/lang/CharSequence;

.field public e0:I

.field public f0:Ljava/lang/String;

.field public g0:Landroid/view/View$OnClickListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 3

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/common/views/CustomTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p3, 0x0

    .line 4
    iput-boolean p3, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->W:Z

    const/4 v0, 0x2

    .line 5
    iput v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->a0:I

    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->g0:Landroid/view/View$OnClickListener;

    .line 7
    new-instance v1, Lcom/apple/android/music/common/views/ExpandCollapseTextView$a;

    invoke-direct {v1, p0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView$a;-><init>(Lcom/apple/android/music/common/views/ExpandCollapseTextView;)V

    .line 8
    invoke-virtual {p0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v1, 0x7f140493

    .line 9
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 10
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->setCustomEllipsizeText(Ljava/lang/String;)V

    .line 11
    new-instance v1, Landroid/text/method/ScrollingMovementMethod;

    invoke-direct {v1}, Landroid/text/method/ScrollingMovementMethod;-><init>()V

    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 12
    sget-object v1, Lcom/apple/android/music/P0;->h:[I

    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    const/4 v1, 0x1

    .line 13
    :try_start_0
    invoke-virtual {p2, v1, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v2

    iput v2, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->a0:I

    const v2, 0x7f06010f

    .line 14
    invoke-virtual {p1, v2}, Landroid/content/Context;->getColor(I)I

    move-result v2

    .line 15
    invoke-virtual {p2, v0, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->e0:I

    .line 16
    invoke-virtual {p2, p3, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 17
    new-instance p3, Landroid/util/TypedValue;

    invoke-direct {p3}, Landroid/util/TypedValue;-><init>()V

    .line 18
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1

    const v0, 0x7f0404d3

    invoke-virtual {p1, v0, p3, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 19
    iget p1, p3, Landroid/util/TypedValue;->resourceId:I

    invoke-virtual {p0, p1}, Lq/A;->setBackgroundResource(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    return-void

    :catchall_0
    move-exception p0

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 21
    throw p0
.end method


# virtual methods
.method public getActionContext()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->f0:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final l()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->W:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->d0:Ljava/lang/CharSequence;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lcom/apple/android/music/utils/L0;->c(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->d0:Ljava/lang/CharSequence;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->d0:Ljava/lang/CharSequence;

    .line 28
    .line 29
    :goto_0
    sget-object v1, Landroid/widget/TextView$BufferType;->SPANNABLE:Landroid/widget/TextView$BufferType;

    .line 30
    .line 31
    invoke-super {p0, v0, v1}, Lcom/apple/android/music/common/views/CustomTextView;->setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final m()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->W:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/apple/android/music/utils/L0;->c(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 20
    .line 21
    :goto_0
    sget-object v1, Landroid/widget/TextView$BufferType;->SPANNABLE:Landroid/widget/TextView$BufferType;

    .line 22
    .line 23
    invoke-super {p0, v0, v1}, Lcom/apple/android/music/common/views/CustomTextView;->setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final n(Lcom/apple/android/music/common/views/ExpandCollapseTextView;Ljava/lang/String;)Ljava/lang/CharSequence;
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p1}, Landroid/widget/TextView;->getLineCount()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    iget v3, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->a0:I

    .line 8
    .line 9
    if-gt v2, v3, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1, v1}, Landroid/text/Layout;->getLineStart(I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    iget v3, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->a0:I

    .line 22
    .line 23
    sub-int/2addr v3, v0

    .line 24
    invoke-virtual {p1, v3}, Landroid/text/Layout;->getLineStart(I)I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    iget v4, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->a0:I

    .line 29
    .line 30
    sub-int/2addr v4, v0

    .line 31
    invoke-virtual {p1, v4}, Landroid/text/Layout;->getLineEnd(I)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    new-instance v4, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string v5, "...&nbsp;<small><font color="

    .line 38
    .line 39
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget v5, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->e0:I

    .line 43
    .line 44
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v5, "><b>"

    .line 48
    .line 49
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string p2, "</b></font></small>"

    .line 56
    .line 57
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-static {p2}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    sget-object v5, Landroid/widget/TextView$BufferType;->SPANNABLE:Landroid/widget/TextView$BufferType;

    .line 69
    .line 70
    invoke-super {p0, v4, v5}, Lcom/apple/android/music/common/views/CustomTextView;->setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V

    .line 71
    .line 72
    .line 73
    new-instance v6, Landroid/graphics/Rect;

    .line 74
    .line 75
    invoke-direct {v6}, Landroid/graphics/Rect;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    invoke-virtual {v7, v4, v1, v8, v6}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/CharSequence;IILandroid/graphics/Rect;)V

    .line 87
    .line 88
    .line 89
    iget v4, v6, Landroid/graphics/Rect;->right:I

    .line 90
    .line 91
    iget-object v6, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 92
    .line 93
    invoke-super {p0, v6, v5}, Lcom/apple/android/music/common/views/CustomTextView;->setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V

    .line 94
    .line 95
    .line 96
    iget-object v5, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {v5, v3, p1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    .line 107
    .line 108
    .line 109
    move-result v9

    .line 110
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    sub-int/2addr p1, v4

    .line 115
    int-to-float v11, p1

    .line 116
    const/4 v8, 0x0

    .line 117
    const/4 v10, 0x1

    .line 118
    const/4 v12, 0x0

    .line 119
    invoke-virtual/range {v6 .. v12}, Landroid/graphics/Paint;->breakText(Ljava/lang/CharSequence;IIZF[F)I

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    add-int/2addr v3, p1

    .line 124
    if-lez v3, :cond_1

    .line 125
    .line 126
    iget-object p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {p1, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    goto :goto_0

    .line 133
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 134
    .line 135
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 136
    .line 137
    invoke-static {p0}, Lcom/apple/android/music/utils/L0;->c(Ljava/lang/String;)Z

    .line 138
    .line 139
    .line 140
    move-result p0

    .line 141
    if-eqz p0, :cond_2

    .line 142
    .line 143
    new-instance p0, Ljava/lang/StringBuilder;

    .line 144
    .line 145
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-static {p0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :cond_2
    invoke-static {p2}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    const/4 p2, 0x2

    .line 168
    new-array p2, p2, [Ljava/lang/CharSequence;

    .line 169
    .line 170
    aput-object p1, p2, v1

    .line 171
    .line 172
    aput-object p0, p2, v0

    .line 173
    .line 174
    invoke-static {p2}, Landroid/text/TextUtils;->concat([Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    return-object p0
.end method

.method public final o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->d0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->b0:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p0, p0, v0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->n(Lcom/apple/android/music/common/views/ExpandCollapseTextView;Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->d0:Ljava/lang/CharSequence;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->d0:Ljava/lang/CharSequence;

    .line 18
    .line 19
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->W:Z

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->d0:Ljava/lang/CharSequence;

    .line 24
    .line 25
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->l()V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {p0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p1, p0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setText(Ljava/lang/CharSequence;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onMeasure(II)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->o()V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lcom/apple/android/music/common/views/ExpandCollapseTextView$b;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView$b;-><init>(Lcom/apple/android/music/common/views/ExpandCollapseTextView;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    invoke-super {p0, p1, p2}, Lq/A;->onMeasure(II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public setActionContext(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->f0:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCustomEllipsizeText(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->b0:Ljava/lang/String;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setEllipsizeEnabled(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setExpanded(Z)V
    .locals 10

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->W:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->W:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->d0:Ljava/lang/CharSequence;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->b0:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p0, p0, v0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->n(Lcom/apple/android/music/common/views/ExpandCollapseTextView;Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->d0:Ljava/lang/CharSequence;

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->d0:Ljava/lang/CharSequence;

    .line 25
    .line 26
    :cond_1
    if-eqz p1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->m()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 36
    .line 37
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->getActionContext()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v9

    .line 43
    const/4 v6, 0x0

    .line 44
    const/4 v7, 0x0

    .line 45
    const-string v4, "More"

    .line 46
    .line 47
    const/4 v5, 0x0

    .line 48
    const/4 v8, 0x0

    .line 49
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->l()V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public setExternalListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->g0:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setMaxCollapseLines(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->a0:I

    .line 2
    .line 3
    return-void
.end method

.method public setMoreColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->e0:I

    .line 2
    .line 3
    return-void
.end method

.method public final setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    :goto_0
    return-void

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->d0:Ljava/lang/CharSequence;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->W:Z

    .line 22
    .line 23
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v0, "\n"

    .line 28
    .line 29
    const-string v1, "<br/>"

    .line 30
    .line 31
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/apple/android/music/utils/L0;->c(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    iget-object p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {p1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 51
    .line 52
    :goto_1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/views/CustomTextView;->setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
