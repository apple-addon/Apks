.class public Lcom/apple/android/music/common/views/CustomTextView;
.super Lq/A;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/views/CustomTextView$f;,
        Lcom/apple/android/music/common/views/CustomTextView$c;,
        Lcom/apple/android/music/common/views/CustomTextView$d;,
        Lcom/apple/android/music/common/views/CustomTextView$e;,
        Lcom/apple/android/music/common/views/CustomTextView$b;
    }
.end annotation


# static fields
.field public static final T:Lcom/apple/android/music/common/views/CustomTextView$c;

.field public static final U:Lcom/apple/android/music/common/views/CustomTextView$d;

.field public static final V:Lcom/apple/android/music/common/views/CustomTextView$f;


# instance fields
.field public H:Lcom/apple/android/music/common/views/CustomTextView$e;

.field public L:Z

.field public M:Ljava/lang/Integer;

.field public Q:Z

.field public g:Ljava/lang/CharSequence;

.field public final h:Z

.field public j:Z

.field public k:Z

.field public l:Ljava/lang/Integer;

.field public final x:Ljava/lang/Integer;

.field public y:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/views/CustomTextView$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/views/CustomTextView;->T:Lcom/apple/android/music/common/views/CustomTextView$c;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/common/views/CustomTextView$d;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/common/views/CustomTextView;->U:Lcom/apple/android/music/common/views/CustomTextView$d;

    .line 14
    .line 15
    new-instance v0, Lcom/apple/android/music/common/views/CustomTextView$f;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/apple/android/music/common/views/CustomTextView;->V:Lcom/apple/android/music/common/views/CustomTextView$f;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/views/CustomTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/views/CustomTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 4

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lq/A;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    const-string p3, ""

    iput-object p3, p0, Lcom/apple/android/music/common/views/CustomTextView;->g:Ljava/lang/CharSequence;

    const/4 p3, 0x0

    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/common/views/CustomTextView;->Q:Z

    const v0, 0x7f06042c

    if-eqz p2, :cond_1

    .line 6
    sget-object v1, Lcom/apple/android/music/P0;->g:[I

    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v1

    .line 7
    invoke-virtual {p1, v0}, Landroid/content/Context;->getColor(I)I

    move-result v2

    const/4 v3, 0x2

    .line 8
    invoke-virtual {v1, v3, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/music/common/views/CustomTextView;->l:Ljava/lang/Integer;

    const v2, 0x7f0600d4

    .line 9
    invoke-virtual {p1, v2}, Landroid/content/Context;->getColor(I)I

    move-result v2

    const/4 v3, 0x3

    .line 10
    invoke-virtual {v1, v3, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/music/common/views/CustomTextView;->M:Ljava/lang/Integer;

    const/4 v2, 0x1

    .line 11
    invoke-virtual {v1, p3, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    iput-boolean v3, p0, Lcom/apple/android/music/common/views/CustomTextView;->h:Z

    .line 12
    invoke-virtual {v1, v2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    if-eqz p3, :cond_0

    .line 13
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/views/CustomTextView;->setMonospacedDigitsEnabled(Z)V

    .line 14
    :cond_0
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 15
    invoke-super {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    move-result-object p3

    invoke-virtual {p0, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    :cond_1
    iget-object p3, p0, Lcom/apple/android/music/common/views/CustomTextView;->l:Ljava/lang/Integer;

    if-eqz p3, :cond_2

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    .line 17
    invoke-virtual {p1, v0}, Landroid/content/Context;->getColor(I)I

    move-result p1

    if-eq p3, p1, :cond_2

    .line 18
    iget-object p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->l:Ljava/lang/Integer;

    iput-object p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->x:Ljava/lang/Integer;

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->x:Ljava/lang/Integer;

    .line 20
    :goto_0
    invoke-static {p0, p2}, Lcom/apple/android/music/utils/i1;->p(Landroid/widget/TextView;Landroid/util/AttributeSet;)V

    return-void
.end method

.method private getDynamicSpannableFavoriteIcon()Landroid/text/SpannableString;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f080680

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance p0, Landroid/text/SpannableString;

    .line 15
    .line 16
    const-string v0, ""

    .line 17
    .line 18
    invoke-direct {p0, v0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 19
    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-virtual {v0, v3, v3, v1, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 36
    .line 37
    .line 38
    new-instance v1, Landroid/text/SpannableString;

    .line 39
    .line 40
    const-string v2, "\u00a0\u00a0"

    .line 41
    .line 42
    invoke-direct {v1, v2}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    new-instance v2, Lcom/apple/android/music/common/views/CustomTextView$b;

    .line 46
    .line 47
    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/common/views/CustomTextView$b;-><init>(Lcom/apple/android/music/common/views/CustomTextView;Landroid/graphics/drawable/Drawable;)V

    .line 48
    .line 49
    .line 50
    const/16 p0, 0x12

    .line 51
    .line 52
    const/4 v0, 0x2

    .line 53
    const/4 v3, 0x1

    .line 54
    invoke-virtual {v1, v2, v3, v0, p0}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 55
    .line 56
    .line 57
    return-object v1
.end method

.method private getEffectiveExplicitBadgeColor()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/CustomTextView;->l:Ljava/lang/Integer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/views/CustomTextView;->x:Ljava/lang/Integer;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const v1, 0x7f06042c

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/content/Context;->getColor(I)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-nez p0, :cond_2

    .line 35
    .line 36
    const/16 p0, 0x4c

    .line 37
    .line 38
    invoke-static {v0, p0}, Ln2/a;->i(II)I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    return p0

    .line 43
    :cond_2
    return v0
.end method


# virtual methods
.method public getExplicitBadgeColor()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/CustomTextView;->l:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLeftFadingEdgeStrength()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpl-float v0, v0, v1

    .line 7
    .line 8
    if-gtz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getRightFadingEdgeStrength()F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    cmpl-float p0, p0, v1

    .line 15
    .line 16
    if-lez p0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 22
    return p0
.end method

.method public final i()V
    .locals 9

    .line 1
    new-instance v0, Landroid/text/SpannableStringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-boolean v1, p0, Lcom/apple/android/music/common/views/CustomTextView;->j:Z

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/common/views/CustomTextView;->getEffectiveExplicitBadgeColor()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    filled-new-array {v1}, [I

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sget v4, Lcom/apple/android/music/utils/f1;->a:I

    .line 24
    .line 25
    sget-object v4, Lja/L0;->q:Lai/t;

    .line 26
    .line 27
    invoke-virtual {v4}, Lai/t;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    check-cast v4, LQj/x0;

    .line 32
    .line 33
    invoke-interface {v4}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    check-cast v4, Ljava/lang/String;

    .line 38
    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    new-instance v5, Landroid/text/SpannableString;

    .line 49
    .line 50
    invoke-direct {v5, v4}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    const-string v6, "fonts/NotoSansSymbols.otf"

    .line 54
    .line 55
    invoke-static {v3, v6}, Lcom/apple/android/music/utils/b1;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    new-instance v7, Lcom/apple/android/music/common/views/M;

    .line 60
    .line 61
    invoke-direct {v7, v6}, Lcom/apple/android/music/common/views/M;-><init>(Landroid/graphics/Typeface;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    const/16 v8, 0x21

    .line 69
    .line 70
    invoke-virtual {v5, v7, v2, v6, v8}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    const v6, 0x7f06042c

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v6}, Landroid/content/res/Resources;->getColor(I)I

    .line 81
    .line 82
    .line 83
    aget v1, v1, v2

    .line 84
    .line 85
    new-instance v3, Landroid/text/style/ForegroundColorSpan;

    .line 86
    .line 87
    invoke-direct {v3, v1}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    invoke-virtual {v5, v3, v2, v1, v8}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    :goto_0
    new-instance v5, Landroid/text/SpannableStringBuilder;

    .line 99
    .line 100
    invoke-direct {v5}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    :goto_1
    invoke-virtual {v0, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 104
    .line 105
    .line 106
    :cond_2
    iget-boolean v1, p0, Lcom/apple/android/music/common/views/CustomTextView;->L:Z

    .line 107
    .line 108
    if-eqz v1, :cond_3

    .line 109
    .line 110
    invoke-direct {p0}, Lcom/apple/android/music/common/views/CustomTextView;->getDynamicSpannableFavoriteIcon()Landroid/text/SpannableString;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v0, v1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 115
    .line 116
    .line 117
    :cond_3
    invoke-virtual {p0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    sget-object v3, Lcom/apple/android/music/common/views/CustomTextView;->U:Lcom/apple/android/music/common/views/CustomTextView$d;

    .line 122
    .line 123
    sget-object v4, Lcom/apple/android/music/common/views/CustomTextView;->T:Lcom/apple/android/music/common/views/CustomTextView$c;

    .line 124
    .line 125
    const/4 v5, 0x1

    .line 126
    if-eqz v1, :cond_11

    .line 127
    .line 128
    invoke-virtual {p0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {p0}, Landroid/widget/TextView;->getLineCount()I

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    sub-int/2addr v6, v5

    .line 137
    invoke-virtual {v1, v6}, Landroid/text/Layout;->getEllipsisStart(I)I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    instance-of v6, v6, Landroid/text/Spanned;

    .line 146
    .line 147
    if-eqz v6, :cond_4

    .line 148
    .line 149
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    check-cast v6, Landroid/text/Spanned;

    .line 154
    .line 155
    sget-object v7, Lcom/apple/android/music/common/views/CustomTextView;->V:Lcom/apple/android/music/common/views/CustomTextView$f;

    .line 156
    .line 157
    invoke-interface {v6, v7}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 158
    .line 159
    .line 160
    move-result v6

    .line 161
    if-ltz v6, :cond_4

    .line 162
    .line 163
    move v6, v5

    .line 164
    goto :goto_2

    .line 165
    :cond_4
    move v6, v2

    .line 166
    :goto_2
    if-lez v1, :cond_8

    .line 167
    .line 168
    iget-boolean v7, p0, Lcom/apple/android/music/common/views/CustomTextView;->h:Z

    .line 169
    .line 170
    if-eqz v7, :cond_8

    .line 171
    .line 172
    iget-object v7, p0, Lcom/apple/android/music/common/views/CustomTextView;->g:Ljava/lang/CharSequence;

    .line 173
    .line 174
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    invoke-virtual {v7, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v7

    .line 182
    if-nez v7, :cond_5

    .line 183
    .line 184
    if-eqz v6, :cond_8

    .line 185
    .line 186
    :cond_5
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 187
    .line 188
    .line 189
    move-result v5

    .line 190
    if-lez v5, :cond_1a

    .line 191
    .line 192
    const-string v5, "\u2026"

    .line 193
    .line 194
    invoke-virtual {v0, v2, v5}, Landroid/text/SpannableStringBuilder;->insert(ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    sub-int/2addr v1, v5

    .line 202
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    iget-object v5, p0, Lcom/apple/android/music/common/views/CustomTextView;->g:Ljava/lang/CharSequence;

    .line 207
    .line 208
    invoke-interface {v5, v2, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    invoke-virtual {v0, v2, v1}, Landroid/text/SpannableStringBuilder;->insert(ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 213
    .line 214
    .line 215
    iget-boolean v1, p0, Lcom/apple/android/music/common/views/CustomTextView;->j:Z

    .line 216
    .line 217
    const/16 v5, 0x11

    .line 218
    .line 219
    if-eqz v1, :cond_6

    .line 220
    .line 221
    invoke-virtual {v0, v4, v2, v2, v5}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 222
    .line 223
    .line 224
    :cond_6
    iget-boolean v1, p0, Lcom/apple/android/music/common/views/CustomTextView;->L:Z

    .line 225
    .line 226
    if-eqz v1, :cond_7

    .line 227
    .line 228
    invoke-virtual {v0, v3, v2, v2, v5}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 229
    .line 230
    .line 231
    :cond_7
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-virtual {v0, v1}, Landroid/text/SpannableStringBuilder;->equals(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    if-nez v1, :cond_1a

    .line 240
    .line 241
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 242
    .line 243
    .line 244
    return-void

    .line 245
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/common/views/CustomTextView;->g:Ljava/lang/CharSequence;

    .line 246
    .line 247
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 248
    .line 249
    .line 250
    move-result-object v6

    .line 251
    invoke-virtual {v1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    if-eqz v1, :cond_9

    .line 256
    .line 257
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/CustomTextView;->k(Landroid/text/SpannableStringBuilder;)V

    .line 258
    .line 259
    .line 260
    return-void

    .line 261
    :cond_9
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    instance-of v1, v1, Landroid/text/Spanned;

    .line 266
    .line 267
    if-eqz v1, :cond_1a

    .line 268
    .line 269
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    check-cast v1, Landroid/text/Spanned;

    .line 274
    .line 275
    invoke-interface {v1, v4}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 276
    .line 277
    .line 278
    move-result v4

    .line 279
    if-ltz v4, :cond_a

    .line 280
    .line 281
    move v4, v5

    .line 282
    goto :goto_3

    .line 283
    :cond_a
    move v4, v2

    .line 284
    :goto_3
    invoke-interface {v1, v3}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    if-ltz v1, :cond_b

    .line 289
    .line 290
    goto :goto_4

    .line 291
    :cond_b
    move v5, v2

    .line 292
    :goto_4
    iget-boolean v1, p0, Lcom/apple/android/music/common/views/CustomTextView;->j:Z

    .line 293
    .line 294
    if-eqz v1, :cond_c

    .line 295
    .line 296
    if-eqz v4, :cond_10

    .line 297
    .line 298
    :cond_c
    iget-boolean v3, p0, Lcom/apple/android/music/common/views/CustomTextView;->L:Z

    .line 299
    .line 300
    if-eqz v3, :cond_d

    .line 301
    .line 302
    if-eqz v5, :cond_10

    .line 303
    .line 304
    :cond_d
    if-nez v1, :cond_e

    .line 305
    .line 306
    if-nez v4, :cond_10

    .line 307
    .line 308
    :cond_e
    if-nez v3, :cond_f

    .line 309
    .line 310
    if-nez v5, :cond_10

    .line 311
    .line 312
    :cond_f
    iget-boolean v1, p0, Lcom/apple/android/music/common/views/CustomTextView;->y:Z

    .line 313
    .line 314
    if-eqz v1, :cond_1a

    .line 315
    .line 316
    :cond_10
    iput-boolean v2, p0, Lcom/apple/android/music/common/views/CustomTextView;->y:Z

    .line 317
    .line 318
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/CustomTextView;->k(Landroid/text/SpannableStringBuilder;)V

    .line 319
    .line 320
    .line 321
    return-void

    .line 322
    :cond_11
    iget-object v1, p0, Lcom/apple/android/music/common/views/CustomTextView;->g:Ljava/lang/CharSequence;

    .line 323
    .line 324
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 325
    .line 326
    .line 327
    move-result-object v6

    .line 328
    invoke-virtual {v1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    if-eqz v1, :cond_12

    .line 333
    .line 334
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/CustomTextView;->k(Landroid/text/SpannableStringBuilder;)V

    .line 335
    .line 336
    .line 337
    return-void

    .line 338
    :cond_12
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    instance-of v1, v1, Landroid/text/Spanned;

    .line 343
    .line 344
    if-eqz v1, :cond_1a

    .line 345
    .line 346
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    check-cast v1, Landroid/text/Spanned;

    .line 351
    .line 352
    invoke-interface {v1, v4}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 353
    .line 354
    .line 355
    move-result v4

    .line 356
    if-ltz v4, :cond_13

    .line 357
    .line 358
    move v4, v5

    .line 359
    goto :goto_5

    .line 360
    :cond_13
    move v4, v2

    .line 361
    :goto_5
    invoke-interface {v1, v3}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 362
    .line 363
    .line 364
    move-result v1

    .line 365
    if-ltz v1, :cond_14

    .line 366
    .line 367
    goto :goto_6

    .line 368
    :cond_14
    move v5, v2

    .line 369
    :goto_6
    iget-boolean v1, p0, Lcom/apple/android/music/common/views/CustomTextView;->j:Z

    .line 370
    .line 371
    if-eqz v1, :cond_15

    .line 372
    .line 373
    if-eqz v4, :cond_19

    .line 374
    .line 375
    :cond_15
    iget-boolean v3, p0, Lcom/apple/android/music/common/views/CustomTextView;->L:Z

    .line 376
    .line 377
    if-eqz v3, :cond_16

    .line 378
    .line 379
    if-eqz v5, :cond_19

    .line 380
    .line 381
    :cond_16
    if-nez v1, :cond_17

    .line 382
    .line 383
    if-nez v4, :cond_19

    .line 384
    .line 385
    :cond_17
    if-nez v3, :cond_18

    .line 386
    .line 387
    if-nez v5, :cond_19

    .line 388
    .line 389
    :cond_18
    iget-boolean v1, p0, Lcom/apple/android/music/common/views/CustomTextView;->y:Z

    .line 390
    .line 391
    if-eqz v1, :cond_1a

    .line 392
    .line 393
    :cond_19
    iput-boolean v2, p0, Lcom/apple/android/music/common/views/CustomTextView;->y:Z

    .line 394
    .line 395
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/CustomTextView;->k(Landroid/text/SpannableStringBuilder;)V

    .line 396
    .line 397
    .line 398
    :cond_1a
    return-void
.end method

.method public final j()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLeftFadingEdgeStrength()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpl-float v0, v0, v1

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x1

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    move v0, v3

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v0, v2

    .line 15
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getRightFadingEdgeStrength()F

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    cmpl-float p0, p0, v1

    .line 20
    .line 21
    if-nez p0, :cond_1

    .line 22
    .line 23
    move v2, v3

    .line 24
    :cond_1
    xor-int p0, v0, v2

    .line 25
    .line 26
    return p0
.end method

.method public final k(Landroid/text/SpannableStringBuilder;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/text/SpannableStringBuilder;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/common/views/CustomTextView;->g:Ljava/lang/CharSequence;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p1, v1, v0}, Landroid/text/SpannableStringBuilder;->insert(ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 11
    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/CustomTextView;->j:Z

    .line 14
    .line 15
    const/16 v2, 0x11

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    sget-object v0, Lcom/apple/android/music/common/views/CustomTextView;->T:Lcom/apple/android/music/common/views/CustomTextView$c;

    .line 20
    .line 21
    invoke-virtual {p1, v0, v1, v1, v2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/CustomTextView;->L:Z

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    sget-object v0, Lcom/apple/android/music/common/views/CustomTextView;->U:Lcom/apple/android/music/common/views/CustomTextView$d;

    .line 29
    .line 30
    invoke-virtual {p1, v0, v1, v1, v2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p1, v0}, Landroid/text/SpannableStringBuilder;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_3

    .line 42
    .line 43
    sget-object v0, Lcom/apple/android/music/common/views/CustomTextView;->V:Lcom/apple/android/music/common/views/CustomTextView$f;

    .line 44
    .line 45
    invoke-virtual {p1, v0, v1, v1, v2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    new-instance p1, Lcom/apple/android/music/common/views/CustomTextView$a;

    .line 52
    .line 53
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/views/CustomTextView$a;-><init>(Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 54
    .line 55
    .line 56
    new-instance v0, LVe/p;

    .line 57
    .line 58
    invoke-direct {v0, p1, p0}, LVe/p;-><init>(Loi/l;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 59
    .line 60
    .line 61
    invoke-static {p0, v0}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->g:Ljava/lang/CharSequence;

    .line 66
    .line 67
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-nez p1, :cond_3

    .line 76
    .line 77
    iget-object p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->g:Ljava/lang/CharSequence;

    .line 78
    .line 79
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    :cond_3
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->H:Lcom/apple/android/music/common/views/CustomTextView$e;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/CustomTextView;->h()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/CustomTextView;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/common/views/CustomTextView;->H:Lcom/apple/android/music/common/views/CustomTextView$e;

    .line 21
    .line 22
    check-cast p0, Lcom/apple/android/music/player/fragment/m$j;

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m$j;->a:Lcom/apple/android/music/player/fragment/m;

    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 27
    .line 28
    const v0, 0x7f0a01ef

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 35
    .line 36
    const-wide/16 v1, 0xbb8

    .line 37
    .line 38
    invoke-virtual {p0, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public final sendAccessibilityEvent(I)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/CustomTextView;->Q:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setBlockAccessibilityAnnounceForMarquee(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->Q:Z

    .line 2
    .line 3
    return-void
.end method

.method public setEnabled(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-super {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 6
    .line 7
    .line 8
    if-eq v0, p1, :cond_1

    .line 9
    .line 10
    iget-boolean p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->j:Z

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->y:Z

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/CustomTextView;->i()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance p1, LC9/k;

    .line 28
    .line 29
    const/16 v0, 0xa

    .line 30
    .line 31
    invoke-direct {p1, p0, v0}, LC9/k;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    new-instance v0, LVe/p;

    .line 35
    .line 36
    invoke-direct {v0, p1, p0}, LVe/p;-><init>(Loi/l;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p0, v0}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public setExplicitBadgeColor(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->x:Ljava/lang/Integer;

    .line 4
    .line 5
    :cond_0
    if-nez p1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const v0, 0x7f06042c

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/content/Context;->getColor(I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/views/CustomTextView;->l:Ljava/lang/Integer;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    xor-int/lit8 v1, v0, 0x1

    .line 29
    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    iput-boolean v1, p0, Lcom/apple/android/music/common/views/CustomTextView;->y:Z

    .line 33
    .line 34
    iput-object p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->l:Ljava/lang/Integer;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public setFavoriteTintColor(Ljava/lang/Integer;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const v0, 0x7f0600d4

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/content/Context;->getColor(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/views/CustomTextView;->M:Ljava/lang/Integer;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->M:Ljava/lang/Integer;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public setIsGreyedOut(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/CustomTextView;->k:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    invoke-static {p0, p1}, Lq8/G0;->u(Landroid/widget/TextView;Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-boolean p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->k:Z

    .line 9
    .line 10
    return-void
.end method

.method public setMarqueeListener(Lcom/apple/android/music/common/views/CustomTextView$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->H:Lcom/apple/android/music/common/views/CustomTextView$e;

    .line 2
    .line 3
    return-void
.end method

.method public setMonospacedDigitsEnabled(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const-string p1, " 1"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string p1, " 0"

    .line 11
    .line 12
    :goto_0
    const-string v0, "tnum"

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setFontFeatureSettings(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public setSmoothScalingPaintFlags(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaintFlags()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    or-int/lit16 p1, p1, 0xc0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setPaintFlags(I)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaintFlags()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    and-int/lit16 p1, p1, -0xc1

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setPaintFlags(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public setSubPixelPositioningFlag(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaintFlags()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    or-int/lit16 p1, p1, 0x80

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setPaintFlags(I)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaintFlags()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    and-int/lit16 p1, p1, -0x81

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setPaintFlags(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V
    .locals 8

    .line 1
    instance-of v0, p1, Landroid/text/PrecomputedText;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroid/text/PrecomputedText;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-eqz v0, :cond_4

    .line 11
    .line 12
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    const/16 v2, 0x24

    .line 18
    .line 19
    if-lt v1, v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/widget/TextView;->getTextDirectionHeuristic()Landroid/text/TextDirectionHeuristic;

    .line 22
    .line 23
    .line 24
    invoke-static {}, LA1/y;->a()Landroid/graphics/text/LineBreakConfig$Builder;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {p0}, Lcom/apple/android/music/common/views/I;->a(Lcom/apple/android/music/common/views/CustomTextView;)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-static {v1, v2}, LA1/u;->a(Landroid/graphics/text/LineBreakConfig$Builder;I)Landroid/graphics/text/LineBreakConfig$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-static {p0}, Lcom/apple/android/music/common/views/J;->a(Lcom/apple/android/music/common/views/CustomTextView;)I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-static {v1, v2}, LA1/v;->a(Landroid/graphics/text/LineBreakConfig$Builder;I)Landroid/graphics/text/LineBreakConfig$Builder;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {v1}, LA1/w;->a(Landroid/graphics/text/LineBreakConfig$Builder;)Landroid/graphics/text/LineBreakConfig;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {p0}, Landroid/widget/TextView;->getBreakStrategy()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    invoke-virtual {p0}, Landroid/widget/TextView;->getHyphenationFrequency()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    invoke-virtual {v0}, Landroid/text/PrecomputedText;->getParams()Landroid/text/PrecomputedText$Params;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    invoke-virtual {v5}, Landroid/text/PrecomputedText$Params;->getBreakStrategy()I

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    if-ne v6, v3, :cond_3

    .line 69
    .line 70
    invoke-virtual {v5}, Landroid/text/PrecomputedText$Params;->getHyphenationFrequency()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-ne v3, v4, :cond_3

    .line 75
    .line 76
    invoke-static {v5}, Lcom/apple/android/music/common/views/K;->a(Landroid/text/PrecomputedText$Params;)Landroid/graphics/text/LineBreakConfig;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {v3, v1}, Lcom/apple/android/music/common/views/L;->a(Landroid/graphics/text/LineBreakConfig;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_3

    .line 85
    .line 86
    invoke-virtual {v5}, Landroid/text/PrecomputedText$Params;->getTextPaint()Landroid/text/TextPaint;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->equalsForTextMeasurement(Landroid/graphics/Paint;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_3

    .line 95
    .line 96
    invoke-virtual {v5}, Landroid/text/PrecomputedText$Params;->getTextDirection()Landroid/text/TextDirectionHeuristic;

    .line 97
    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_1
    invoke-virtual {p0}, Landroid/widget/TextView;->getTextMetricsParams()Landroid/text/PrecomputedText$Params;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v2}, Landroid/text/PrecomputedText$Params;->getTextPaint()Landroid/text/TextPaint;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v2}, Landroid/text/PrecomputedText$Params;->getTextDirection()Landroid/text/TextDirectionHeuristic;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2}, Landroid/text/PrecomputedText$Params;->getBreakStrategy()I

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    invoke-virtual {v2}, Landroid/text/PrecomputedText$Params;->getHyphenationFrequency()I

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    invoke-virtual {v0}, Landroid/text/PrecomputedText;->getParams()Landroid/text/PrecomputedText$Params;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    const/16 v7, 0x21

    .line 124
    .line 125
    if-lt v1, v7, :cond_2

    .line 126
    .line 127
    invoke-static {v2}, Lcom/apple/android/music/common/views/K;->a(Landroid/text/PrecomputedText$Params;)Landroid/graphics/text/LineBreakConfig;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {v6}, Landroid/text/PrecomputedText$Params;->getBreakStrategy()I

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-ne v2, v4, :cond_3

    .line 136
    .line 137
    invoke-virtual {v6}, Landroid/text/PrecomputedText$Params;->getHyphenationFrequency()I

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-ne v2, v5, :cond_3

    .line 142
    .line 143
    invoke-static {v6}, Lcom/apple/android/music/common/views/K;->a(Landroid/text/PrecomputedText$Params;)Landroid/graphics/text/LineBreakConfig;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-static {v2, v1}, Lcom/apple/android/music/common/views/L;->a(Landroid/graphics/text/LineBreakConfig;Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-eqz v1, :cond_3

    .line 152
    .line 153
    invoke-virtual {v6}, Landroid/text/PrecomputedText$Params;->getTextPaint()Landroid/text/TextPaint;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->equalsForTextMeasurement(Landroid/graphics/Paint;)Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_3

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_2
    invoke-virtual {v6}, Landroid/text/PrecomputedText$Params;->getBreakStrategy()I

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    if-ne v1, v4, :cond_3

    .line 169
    .line 170
    invoke-virtual {v6}, Landroid/text/PrecomputedText$Params;->getHyphenationFrequency()I

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-ne v1, v5, :cond_3

    .line 175
    .line 176
    invoke-virtual {v6}, Landroid/text/PrecomputedText$Params;->getTextPaint()Landroid/text/TextPaint;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->equalsForTextMeasurement(Landroid/graphics/Paint;)Z

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-eqz v1, :cond_3

    .line 185
    .line 186
    :goto_1
    invoke-virtual {v6}, Landroid/text/PrecomputedText$Params;->getTextDirection()Landroid/text/TextDirectionHeuristic;

    .line 187
    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_3
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v0}, Landroid/text/PrecomputedText;->getParams()Landroid/text/PrecomputedText$Params;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setTextMetricsParams(Landroid/text/PrecomputedText$Params;)V

    .line 198
    .line 199
    .line 200
    :cond_4
    :goto_2
    invoke-super {p0, p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V

    .line 201
    .line 202
    .line 203
    return-void
.end method
