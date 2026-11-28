.class public final Lׅ/r81;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnTouchListener;
.implements Lׅ/sw;


# instance fields
.field public final A:Z

.field public final B:Landroid/preference/Preference;

.field public final C:I

.field public final H:Ljava/lang/String;

.field public final K:Ljava/lang/String;

.field public O:Landroid/text/SpannableStringBuilder;

.field public P:Ljava/lang/CharSequence;

.field public final X:Z

.field public a:F

.field public b:F

.field public final c:Z

.field public final o:Ljava/lang/String;

.field public final p:I

.field public final x:Z

.field public y:Ljava/lang/String;

.field public О:Lׅ/oo0;

.field public final Р:Ljava/lang/String;

.field public final С:Ljava/lang/String;

.field public final о:Landroid/graphics/drawable/Drawable;

.field public р:Ljava/lang/CharSequence;

.field public final с:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Ljava/lang/CharSequence;Z)V
    .locals 0

    .line 27
    invoke-direct {p0, p1, p2, p3, p5}, Lׅ/r81;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Z)V

    .line 28
    iget-object p1, p0, Lׅ/r81;->o:Ljava/lang/String;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 29
    :cond_0
    const-string p1, ""

    if-eqz p4, :cond_1

    .line 30
    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, Lׅ/r81;->o:Ljava/lang/String;

    invoke-static {p2, p3, p1}, Lkotlin/text/StringsKt;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    .line 31
    :cond_1
    iget-object p2, p0, Lׅ/r81;->P:Ljava/lang/CharSequence;

    if-eqz p2, :cond_2

    .line 32
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, Lׅ/r81;->o:Ljava/lang/String;

    invoke-static {p2, p3, p1}, Lkotlin/text/StringsKt;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lׅ/r81;->P:Ljava/lang/CharSequence;

    .line 33
    :cond_2
    :goto_0
    invoke-virtual {p0, p4}, Lׅ/r81;->x(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Z)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p3, p0, Lׅ/r81;->B:Landroid/preference/Preference;

    .line 3
    iput-boolean p4, p0, Lׅ/r81;->A:Z

    .line 4
    sget-object p4, Lׅ/wa1;->Z:[I

    const/4 v0, 0x0

    invoke-virtual {p1, p2, p4, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p2

    const/4 p4, 0x1

    .line 5
    invoke-virtual {p2, p4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lׅ/r81;->P:Ljava/lang/CharSequence;

    const/4 v1, 0x3

    .line 6
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lׅ/r81;->y:Ljava/lang/String;

    const/4 v1, 0x4

    .line 7
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lׅ/r81;->K:Ljava/lang/String;

    const/16 v2, 0xa

    .line 8
    invoke-virtual {p2, v2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lׅ/r81;->H:Ljava/lang/String;

    const/16 v2, 0xb

    .line 9
    invoke-virtual {p2, v2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lׅ/r81;->Р:Ljava/lang/String;

    const/high16 v2, -0x10000

    .line 10
    invoke-virtual {p2, v0, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v2

    iput v2, p0, Lׅ/r81;->p:I

    const/4 v2, 0x5

    .line 11
    invoke-virtual {p2, v2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    iput-object v2, p0, Lׅ/r81;->о:Landroid/graphics/drawable/Drawable;

    const/4 v2, 0x6

    .line 12
    invoke-virtual {p2, v2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lׅ/r81;->o:Ljava/lang/String;

    const/4 v2, 0x2

    .line 13
    invoke-virtual {p2, v2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    iput-boolean v3, p0, Lׅ/r81;->X:Z

    const/16 v3, 0x9

    .line 14
    invoke-virtual {p2, v3, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    iput-boolean v3, p0, Lׅ/r81;->x:Z

    const/4 v3, 0x7

    .line 15
    invoke-virtual {p2, v3, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v3

    iput v3, p0, Lׅ/r81;->C:I

    if-lez v3, :cond_1

    if-ne v3, p4, :cond_0

    const v4, 0x7f08020e

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    .line 16
    :goto_0
    invoke-virtual {p1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lׅ/r81;->С:Ljava/lang/String;

    :cond_1
    const/16 p1, 0x8

    .line 17
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    iput-boolean p1, p0, Lׅ/r81;->с:Z

    if-eqz p1, :cond_2

    .line 18
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1a

    if-lt v4, v5, :cond_2

    .line 19
    invoke-virtual {p3, p1}, Landroid/preference/Preference;->setIconSpaceReserved(Z)V

    .line 20
    :cond_2
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    if-lez v3, :cond_5

    if-ne v3, p4, :cond_4

    .line 21
    sget-object p1, Lׅ/dj0;->В:Ljava/nio/ByteBuffer;

    .line 22
    invoke-static {p1, v2}, Lׅ/ul1;->В(Ljava/nio/ByteBuffer;I)I

    move-result p2

    if-lt p2, p4, :cond_3

    goto :goto_1

    .line 23
    :cond_3
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result p1

    if-ne p1, v1, :cond_4

    goto :goto_1

    .line 24
    :cond_4
    invoke-virtual {p3, p4}, Landroid/preference/Preference;->setShouldDisableView(Z)V

    .line 25
    invoke-virtual {p3, v0}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 26
    iput-boolean p4, p0, Lׅ/r81;->c:Z

    :cond_5
    :goto_1
    return-void
.end method

.method public static X(Landroid/view/View;)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    const v0, 0x1020016

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/TextView;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    new-instance v0, Lׅ/q81;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    const v1, 0x7f0d06e4

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getPaddingStart()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    iput v1, v0, Lׅ/q81;->В:I

    .line 38
    .line 39
    instance-of v1, p0, Landroid/widget/LinearLayout;

    .line 40
    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    check-cast p0, Landroid/widget/LinearLayout;

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    instance-of v1, p0, Landroid/widget/RelativeLayout;

    .line 51
    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    check-cast p0, Landroid/widget/RelativeLayout;

    .line 55
    .line 56
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    iput v1, v0, Lׅ/q81;->А:I

    .line 61
    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    iput p0, v0, Lׅ/q81;->A:I

    .line 67
    .line 68
    :cond_1
    return-void
.end method

.method public static synthetic Х(Lׅ/r81;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;ZI)Lׅ/q81;
    .locals 9

    .line 1
    and-int/lit8 v0, p5, 0x2

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object v4, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move-object v4, p2

    .line 9
    :goto_0
    and-int/lit8 p2, p5, 0x4

    .line 10
    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    move-object v5, v1

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move-object v5, p3

    .line 16
    :goto_1
    and-int/lit8 p2, p5, 0x8

    .line 17
    .line 18
    if-eqz p2, :cond_2

    .line 19
    .line 20
    const/4 p4, 0x1

    .line 21
    const/4 v6, 0x1

    .line 22
    goto :goto_2

    .line 23
    :cond_2
    move v6, p4

    .line 24
    :goto_2
    const/4 v7, 0x1

    .line 25
    const/high16 v8, 0x20000

    .line 26
    .line 27
    move-object v2, p0

    .line 28
    move-object v3, p1

    .line 29
    invoke-virtual/range {v2 .. v8}, Lׅ/r81;->х(Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;ZZI)Lׅ/q81;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method


# virtual methods
.method public final A(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 5

    .line 1
    iget v0, p0, Lׅ/r81;->C:I

    .line 2
    .line 3
    if-lez v0, :cond_3

    .line 4
    .line 5
    sget-object v0, Lׅ/dj0;->В:Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-static {v0, v1}, Lׅ/ul1;->В(Ljava/nio/ByteBuffer;I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-lt v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    const v0, 0x3f59999a    # 0.85f

    .line 18
    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    const v2, 0x3f59999a    # 0.85f

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/high16 v2, 0x3f800000    # 1.0f

    .line 27
    .line 28
    :goto_1
    new-instance v3, Lׅ/lw1;

    .line 29
    .line 30
    invoke-direct {v3}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, p1}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    const-string p1, "\n"

    .line 37
    .line 38
    invoke-virtual {v3, p1}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    new-instance p1, Landroid/text/style/RelativeSizeSpan;

    .line 42
    .line 43
    const/high16 v4, 0x3f400000    # 0.75f

    .line 44
    .line 45
    mul-float v4, v4, v2

    .line 46
    .line 47
    invoke-direct {p1, v4}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 48
    .line 49
    .line 50
    const-string v4, "\ud83d\udce6"

    .line 51
    .line 52
    invoke-virtual {v3, v4, p1}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    const-string p1, " "

    .line 56
    .line 57
    invoke-virtual {v3, p1}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3}, Landroid/text/SpannableStringBuilder;->length()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    new-instance v4, Landroid/text/style/RelativeSizeSpan;

    .line 65
    .line 66
    mul-float v2, v2, v0

    .line 67
    .line 68
    invoke-direct {v4, v2}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lׅ/r81;->С:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v3, v0, v4}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    if-nez v1, :cond_2

    .line 77
    .line 78
    new-instance v0, Lcom/pixplicity/htmlcompat/HtmlCompat$DefensiveURLSpan;

    .line 79
    .line 80
    const-string v1, "settings/feature_packages"

    .line 81
    .line 82
    invoke-direct {v0, v1}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3}, Landroid/text/SpannableStringBuilder;->length()I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    const/16 v2, 0x21

    .line 90
    .line 91
    invoke-virtual {v3, v0, p1, v1, v2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 92
    .line 93
    .line 94
    :cond_2
    return-object v3

    .line 95
    :cond_3
    return-object p1
.end method

.method public final B(Landroid/view/View;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    instance-of v2, v1, Landroid/widget/ListView;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    check-cast v1, Landroid/widget/ListView;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    move-object v1, v3

    .line 20
    :goto_0
    if-eqz v1, :cond_3

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/widget/AbsListView;->getSelector()Landroid/graphics/drawable/Drawable;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_3

    .line 27
    .line 28
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    :cond_1
    if-eqz v3, :cond_3

    .line 39
    .line 40
    invoke-virtual {p1, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 41
    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    invoke-virtual {p1, v1}, Landroid/view/View;->setPressed(Z)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getCurrent()Landroid/graphics/drawable/Drawable;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    instance-of v4, v2, Landroid/graphics/drawable/TransitionDrawable;

    .line 52
    .line 53
    if-eqz v4, :cond_2

    .line 54
    .line 55
    check-cast v2, Landroid/graphics/drawable/TransitionDrawable;

    .line 56
    .line 57
    invoke-static {}, Landroid/view/ViewConfiguration;->getPressedStateDuration()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    invoke-virtual {v2, v4}, Landroid/graphics/drawable/TransitionDrawable;->startTransition(I)V

    .line 62
    .line 63
    .line 64
    :cond_2
    sget-object v2, Lׅ/rx1;->х:[I

    .line 65
    .line 66
    invoke-virtual {p1, v2}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 67
    .line 68
    .line 69
    iget v4, p0, Lׅ/r81;->a:F

    .line 70
    .line 71
    const/4 v5, 0x0

    .line 72
    aget v5, v2, v5

    .line 73
    .line 74
    int-to-float v5, v5

    .line 75
    sub-float/2addr v4, v5

    .line 76
    iget v5, p0, Lׅ/r81;->b:F

    .line 77
    .line 78
    aget v1, v2, v1

    .line 79
    .line 80
    int-to-float v1, v1

    .line 81
    sub-float/2addr v5, v1

    .line 82
    invoke-virtual {v3, v4, v5}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 83
    .line 84
    .line 85
    new-instance v1, Lׅ/ka;

    .line 86
    .line 87
    const/16 v2, 0x13

    .line 88
    .line 89
    invoke-direct {v1, p1, v2, v0}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    const-wide/16 v2, 0x3e8

    .line 93
    .line 94
    invoke-virtual {p1, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    .line 97
    :cond_3
    return-void

    .line 98
    :goto_1
    const-string v0, "PreferenceHelper"

    .line 99
    .line 100
    const-string v1, ""

    .line 101
    .line 102
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public final getContext()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/r81;->B:Landroid/preference/Preference;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/r81;->B:Landroid/preference/Preference;

    .line 2
    .line 3
    :try_start_0
    new-instance v1, Lׅ/ex;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-direct {v1, v2}, Lׅ/ex;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/auris/utils/AUtils;->О(Landroid/view/View;Ljava/util/function/Predicate;)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lׅ/r81;->B(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string v1, "performClick"

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    new-array v3, v2, [Ljava/lang/Class;

    .line 29
    .line 30
    const-class v4, Landroid/preference/PreferenceScreen;

    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    aput-object v4, v3, v5

    .line 34
    .line 35
    invoke-virtual {p1, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-array v1, v2, [Ljava/lang/Object;

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    aput-object v2, v1, v5

    .line 43
    .line 44
    invoke-virtual {p1, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :goto_1
    const-string v0, "PreferenceHelper"

    .line 49
    .line 50
    const-string v1, ""

    .line 51
    .line 52
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lׅ/r81;->a:F

    .line 13
    .line 14
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iput p1, p0, Lׅ/r81;->b:F

    .line 19
    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method public final x(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/r81;->р:Ljava/lang/CharSequence;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lׅ/r81;->O:Landroid/text/SpannableStringBuilder;

    .line 5
    .line 6
    return-void
.end method

.method public final y(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/r81;->P:Ljava/lang/CharSequence;

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    :cond_0
    if-eqz p1, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/r81;->P:Ljava/lang/CharSequence;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    :cond_1
    iput-object p1, p0, Lׅ/r81;->P:Ljava/lang/CharSequence;

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    iput-object p1, p0, Lׅ/r81;->O:Landroid/text/SpannableStringBuilder;

    .line 21
    .line 22
    iget-object p1, p0, Lׅ/r81;->B:Landroid/preference/Preference;

    .line 23
    .line 24
    check-cast p1, Lׅ/p81;

    .line 25
    .line 26
    invoke-interface {p1}, Lׅ/p81;->notifyChanged2()V

    .line 27
    .line 28
    .line 29
    :cond_2
    return-void
.end method

.method public final А(Ljava/lang/Object;)Ljava/lang/CharSequence;
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/r81;->O:Landroid/text/SpannableStringBuilder;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Landroid/text/SpannableStringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const/16 v1, 0x21

    .line 12
    .line 13
    iget-object v2, p0, Lׅ/r81;->о:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    const/4 v5, 0x0

    .line 26
    invoke-virtual {v2, v5, v5, v3, v4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 27
    .line 28
    .line 29
    new-instance v3, Landroid/text/style/ImageSpan;

    .line 30
    .line 31
    const-string v4, ""

    .line 32
    .line 33
    invoke-direct {v3, v2, v4, v5}, Landroid/text/style/ImageSpan;-><init>(Landroid/graphics/drawable/Drawable;Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    const-string v2, "\ufffc"

    .line 37
    .line 38
    invoke-virtual {v0, v5, v2}, Landroid/text/SpannableStringBuilder;->insert(ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 39
    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    invoke-virtual {v0, v3, v5, v2, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 43
    .line 44
    .line 45
    const-string v3, "  "

    .line 46
    .line 47
    invoke-virtual {v0, v2, v3}, Landroid/text/SpannableStringBuilder;->insert(ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 48
    .line 49
    .line 50
    :cond_1
    const-string v2, "\n"

    .line 51
    .line 52
    const v3, 0x3f4ccccd    # 0.8f

    .line 53
    .line 54
    .line 55
    iget-object v4, p0, Lׅ/r81;->H:Ljava/lang/String;

    .line 56
    .line 57
    if-eqz v4, :cond_3

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    new-instance v6, Landroid/text/style/RelativeSizeSpan;

    .line 64
    .line 65
    invoke-direct {v6, v3}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 66
    .line 67
    .line 68
    invoke-static {v0, v4, v6}, Lcom/auris/utils/AUtils;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    new-instance v4, Landroid/text/style/SuperscriptSpan;

    .line 72
    .line 73
    invoke-direct {v4}, Landroid/text/style/SuperscriptSpan;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    invoke-virtual {v0, v4, v5, v6, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 81
    .line 82
    .line 83
    iget-object v4, p0, Lׅ/r81;->Р:Ljava/lang/String;

    .line 84
    .line 85
    if-eqz v4, :cond_2

    .line 86
    .line 87
    new-instance v6, Lcom/pixplicity/htmlcompat/HtmlCompat$DefensiveURLSpan;

    .line 88
    .line 89
    invoke-direct {v6, v4}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    invoke-virtual {v0, v6, v5, v4, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 97
    .line 98
    .line 99
    :cond_2
    invoke-virtual {v0, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 100
    .line 101
    .line 102
    :cond_3
    iget-object v4, p0, Lׅ/r81;->y:Ljava/lang/String;

    .line 103
    .line 104
    if-eqz v4, :cond_5

    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    iget-object v5, p0, Lׅ/r81;->y:Ljava/lang/String;

    .line 111
    .line 112
    new-instance v6, Landroid/text/style/RelativeSizeSpan;

    .line 113
    .line 114
    invoke-direct {v6, v3}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 115
    .line 116
    .line 117
    invoke-static {v0, v5, v6}, Lcom/auris/utils/AUtils;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    new-instance v3, Landroid/text/style/SuperscriptSpan;

    .line 121
    .line 122
    invoke-direct {v3}, Landroid/text/style/SuperscriptSpan;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    invoke-virtual {v0, v3, v4, v5, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 130
    .line 131
    .line 132
    iget-object v3, p0, Lׅ/r81;->K:Ljava/lang/String;

    .line 133
    .line 134
    if-eqz v3, :cond_4

    .line 135
    .line 136
    new-instance v5, Lcom/pixplicity/htmlcompat/HtmlCompat$DefensiveURLSpan;

    .line 137
    .line 138
    invoke-direct {v5, v3}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    invoke-virtual {v0, v5, v4, v3, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 146
    .line 147
    .line 148
    :cond_4
    invoke-virtual {v0, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 149
    .line 150
    .line 151
    :cond_5
    iget-object v1, p0, Lׅ/r81;->р:Ljava/lang/CharSequence;

    .line 152
    .line 153
    iget-object v2, p0, Lׅ/r81;->P:Ljava/lang/CharSequence;

    .line 154
    .line 155
    if-eqz p1, :cond_9

    .line 156
    .line 157
    if-eqz v1, :cond_7

    .line 158
    .line 159
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    if-nez v3, :cond_6

    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_6
    invoke-static {v1}, Lcom/auris/utils/TUtils;->x(Ljava/lang/CharSequence;)Z

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    if-eqz v3, :cond_7

    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-static {p1, v1}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    :cond_7
    :goto_0
    if-eqz v2, :cond_9

    .line 181
    .line 182
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    if-nez v3, :cond_8

    .line 187
    .line 188
    goto :goto_1

    .line 189
    :cond_8
    invoke-static {v2}, Lcom/auris/utils/TUtils;->x(Ljava/lang/CharSequence;)Z

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    if-eqz v3, :cond_9

    .line 194
    .line 195
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-static {p1, v2}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    :cond_9
    :goto_1
    if-eqz v1, :cond_c

    .line 204
    .line 205
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    if-nez p1, :cond_a

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_a
    instance-of p1, v1, Landroid/text/Spanned;

    .line 213
    .line 214
    if-nez p1, :cond_b

    .line 215
    .line 216
    invoke-static {v1}, Lcom/auris/utils/TUtils;->А(Ljava/lang/CharSequence;)Z

    .line 217
    .line 218
    .line 219
    move-result p1

    .line 220
    if-eqz p1, :cond_b

    .line 221
    .line 222
    invoke-virtual {p0, v1, v0}, Lׅ/r81;->В(Ljava/lang/CharSequence;Landroid/text/SpannableStringBuilder;)Ljava/lang/CharSequence;

    .line 223
    .line 224
    .line 225
    goto :goto_2

    .line 226
    :cond_b
    invoke-virtual {v0, v1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 227
    .line 228
    .line 229
    :cond_c
    :goto_2
    if-eqz v2, :cond_11

    .line 230
    .line 231
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    if-nez p1, :cond_d

    .line 236
    .line 237
    goto :goto_3

    .line 238
    :cond_d
    const/16 p1, 0xa

    .line 239
    .line 240
    invoke-virtual {v0, p1}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 241
    .line 242
    .line 243
    iget-boolean v1, p0, Lׅ/r81;->A:Z

    .line 244
    .line 245
    if-eqz v1, :cond_e

    .line 246
    .line 247
    invoke-virtual {v0, p1}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 248
    .line 249
    .line 250
    :cond_e
    iget-object p1, p0, Lׅ/r81;->B:Landroid/preference/Preference;

    .line 251
    .line 252
    invoke-virtual {p1}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    const v1, 0x7f0e0788

    .line 257
    .line 258
    .line 259
    invoke-static {p1, v1}, Lcom/auris/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    instance-of v1, v2, Landroid/text/Spanned;

    .line 264
    .line 265
    if-nez v1, :cond_f

    .line 266
    .line 267
    invoke-static {v2}, Lcom/auris/utils/TUtils;->А(Ljava/lang/CharSequence;)Z

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    if-eqz v1, :cond_f

    .line 272
    .line 273
    invoke-virtual {p0, v2, v0}, Lׅ/r81;->В(Ljava/lang/CharSequence;Landroid/text/SpannableStringBuilder;)Ljava/lang/CharSequence;

    .line 274
    .line 275
    .line 276
    goto :goto_3

    .line 277
    :cond_f
    if-eqz p1, :cond_10

    .line 278
    .line 279
    invoke-static {v0, v2, p1}, Lcom/auris/utils/AUtils;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    goto :goto_3

    .line 283
    :cond_10
    invoke-virtual {v0, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 284
    .line 285
    .line 286
    :cond_11
    :goto_3
    iput-object v0, p0, Lׅ/r81;->O:Landroid/text/SpannableStringBuilder;

    .line 287
    .line 288
    return-object v0
.end method

.method public final В(Ljava/lang/CharSequence;Landroid/text/SpannableStringBuilder;)Ljava/lang/CharSequence;
    .locals 5

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/r81;->B:Landroid/preference/Preference;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lׅ/r81;->О:Lׅ/oo0;

    .line 17
    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    sget-object v1, Lׅ/wa1;->H0:[I

    .line 21
    .line 22
    const v2, 0x1010034

    .line 23
    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-virtual {v0, v3, v1, v2, v4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1, v4, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    new-instance v3, Lׅ/oo0;

    .line 36
    .line 37
    iget v4, p0, Lׅ/r81;->p:I

    .line 38
    .line 39
    invoke-direct {v3, v0, v4}, Lׅ/oo0;-><init>(Landroid/content/Context;I)V

    .line 40
    .line 41
    .line 42
    iput v2, v3, Lׅ/oo0;->A:I

    .line 43
    .line 44
    iput v2, v3, Lׅ/oo0;->х:I

    .line 45
    .line 46
    iput-object v3, p0, Lׅ/r81;->О:Lׅ/oo0;

    .line 47
    .line 48
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const/16 v1, 0x3f

    .line 56
    .line 57
    iget-object v2, p0, Lׅ/r81;->О:Lׅ/oo0;

    .line 58
    .line 59
    invoke-static {v0, p1, v1, v2, p2}, Lׅ/lp1;->H(Landroid/content/Context;Ljava/lang/String;ILׅ/oo0;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1

    .line 64
    :cond_2
    :goto_0
    if-eqz p2, :cond_3

    .line 65
    .line 66
    return-object p2

    .line 67
    :cond_3
    return-object p1
.end method

.method public final х(Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;ZZI)Lׅ/q81;
    .locals 5

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const p2, 0x1020010

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, Landroid/widget/TextView;

    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    const-string v1, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz p5, :cond_5

    .line 17
    .line 18
    iget-object v3, p0, Lׅ/r81;->y:Ljava/lang/String;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    iget-object v3, p0, Lׅ/r81;->K:Ljava/lang/String;

    .line 23
    .line 24
    if-nez v3, :cond_3

    .line 25
    .line 26
    :cond_1
    iget-object v3, p0, Lׅ/r81;->H:Ljava/lang/String;

    .line 27
    .line 28
    if-eqz v3, :cond_2

    .line 29
    .line 30
    iget-object v3, p0, Lׅ/r81;->Р:Ljava/lang/String;

    .line 31
    .line 32
    if-nez v3, :cond_3

    .line 33
    .line 34
    :cond_2
    iget-boolean v3, p0, Lׅ/r81;->X:Z

    .line 35
    .line 36
    if-eqz v3, :cond_5

    .line 37
    .line 38
    :cond_3
    if-eqz p2, :cond_4

    .line 39
    .line 40
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 41
    .line 42
    .line 43
    move-result-object p6

    .line 44
    invoke-virtual {p2, p6}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    :cond_4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    move-object p2, p1

    .line 57
    check-cast p2, Landroid/view/ViewGroup;

    .line 58
    .line 59
    const/high16 p6, 0x60000

    .line 60
    .line 61
    invoke-virtual {p2, p6}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_5
    if-eqz p2, :cond_6

    .line 66
    .line 67
    invoke-virtual {p2, v2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2, v2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2, v0}, Landroid/view/View;->setClickable(Z)V

    .line 77
    .line 78
    .line 79
    :cond_6
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    move-object p2, p1

    .line 83
    check-cast p2, Landroid/view/ViewGroup;

    .line 84
    .line 85
    invoke-virtual {p2, p6}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 86
    .line 87
    .line 88
    :goto_0
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 89
    .line 90
    const/16 p6, 0x1a

    .line 91
    .line 92
    if-gt p2, p6, :cond_a

    .line 93
    .line 94
    iget-boolean p2, p0, Lׅ/r81;->с:Z

    .line 95
    .line 96
    if-eqz p2, :cond_a

    .line 97
    .line 98
    iget-object p6, p0, Lׅ/r81;->B:Landroid/preference/Preference;

    .line 99
    .line 100
    invoke-virtual {p6}, Landroid/preference/Preference;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 101
    .line 102
    .line 103
    move-result-object p6

    .line 104
    if-nez p6, :cond_a

    .line 105
    .line 106
    const p6, 0x1020006

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, p6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 110
    .line 111
    .line 112
    move-result-object p6

    .line 113
    check-cast p6, Landroid/widget/ImageView;

    .line 114
    .line 115
    if-eqz p6, :cond_a

    .line 116
    .line 117
    const/16 v1, 0x8

    .line 118
    .line 119
    const/4 v3, 0x4

    .line 120
    if-eqz p2, :cond_7

    .line 121
    .line 122
    const/4 v4, 0x4

    .line 123
    goto :goto_1

    .line 124
    :cond_7
    const/16 v4, 0x8

    .line 125
    .line 126
    :goto_1
    invoke-virtual {p6, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p6}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 130
    .line 131
    .line 132
    move-result-object p6

    .line 133
    instance-of v4, p6, Landroid/view/View;

    .line 134
    .line 135
    if-eqz v4, :cond_8

    .line 136
    .line 137
    check-cast p6, Landroid/view/View;

    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_8
    move-object p6, v2

    .line 141
    :goto_2
    if-eqz p6, :cond_a

    .line 142
    .line 143
    if-eqz p2, :cond_9

    .line 144
    .line 145
    const/4 v1, 0x4

    .line 146
    :cond_9
    invoke-virtual {p6, v1}, Landroid/view/View;->setVisibility(I)V

    .line 147
    .line 148
    .line 149
    :cond_a
    if-nez p3, :cond_b

    .line 150
    .line 151
    const p2, 0x1020016

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    move-object p3, p2

    .line 159
    check-cast p3, Landroid/widget/TextView;

    .line 160
    .line 161
    :cond_b
    const/4 p2, 0x1

    .line 162
    if-eqz p3, :cond_d

    .line 163
    .line 164
    if-eqz p5, :cond_c

    .line 165
    .line 166
    iget p5, p0, Lׅ/r81;->C:I

    .line 167
    .line 168
    if-lez p5, :cond_c

    .line 169
    .line 170
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 171
    .line 172
    .line 173
    move-result-object p5

    .line 174
    invoke-virtual {p3, p5}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p3, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p3, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 181
    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_c
    invoke-virtual {p3, v2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p3, v2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p3, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p3, v0}, Landroid/view/View;->setClickable(Z)V

    .line 194
    .line 195
    .line 196
    :goto_3
    iget-boolean p5, p0, Lׅ/r81;->c:Z

    .line 197
    .line 198
    if-eqz p5, :cond_d

    .line 199
    .line 200
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 201
    .line 202
    .line 203
    :cond_d
    const p3, 0x7f0d06e4

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1, p3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object p3

    .line 210
    check-cast p3, Lׅ/q81;

    .line 211
    .line 212
    if-nez p3, :cond_e

    .line 213
    .line 214
    sget-object p3, Lׅ/q81;->х:Lׅ/q81;

    .line 215
    .line 216
    :cond_e
    instance-of p5, p1, Landroid/widget/LinearLayout;

    .line 217
    .line 218
    if-eqz p5, :cond_11

    .line 219
    .line 220
    check-cast p1, Landroid/widget/LinearLayout;

    .line 221
    .line 222
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    instance-of p2, p1, Landroid/widget/RelativeLayout;

    .line 227
    .line 228
    if-eqz p2, :cond_11

    .line 229
    .line 230
    iget p2, p3, Lׅ/q81;->А:I

    .line 231
    .line 232
    iget p5, p3, Lׅ/q81;->A:I

    .line 233
    .line 234
    iget-boolean p6, p0, Lׅ/r81;->x:Z

    .line 235
    .line 236
    if-eqz p4, :cond_f

    .line 237
    .line 238
    if-eqz p6, :cond_f

    .line 239
    .line 240
    div-int/lit8 p2, p2, 0x2

    .line 241
    .line 242
    :cond_f
    if-eqz p4, :cond_10

    .line 243
    .line 244
    if-eqz p6, :cond_10

    .line 245
    .line 246
    div-int/lit8 p5, p5, 0x2

    .line 247
    .line 248
    :cond_10
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 249
    .line 250
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 251
    .line 252
    .line 253
    move-result p4

    .line 254
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 255
    .line 256
    .line 257
    move-result p6

    .line 258
    invoke-virtual {p1, p4, p2, p6, p5}, Landroid/view/View;->setPadding(IIII)V

    .line 259
    .line 260
    .line 261
    :cond_11
    return-object p3
.end method
