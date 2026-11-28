.class public final Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;
.super Landroid/preference/Preference;
.source "_"

# interfaces
.implements Lׅ/l71;
.implements Lׅ/hj1;
.implements Lׅ/hi0;


# static fields
.field public static final Companion:Lׅ/jj1;

.field public static final С:Lׅ/ka1;


# instance fields
.field public A:Lׅ/kj1;

.field public final B:Lׅ/n71;

.field public C:Lׅ/vq;

.field public final H:F

.field public final K:F

.field public O:F

.field public P:I

.field public X:I

.field public o:Ljava/lang/CharSequence;

.field public final p:F

.field public x:I

.field public y:F

.field public О:F

.field public Р:I

.field public о:I

.field public р:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/jj1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->Companion:Lׅ/jj1;

    .line 7
    .line 8
    new-instance v0, Lׅ/b0;

    .line 9
    .line 10
    const/16 v1, 0xf

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lׅ/b0;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->С:Lׅ/ka1;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    const/16 v5, 0xe

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 2
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 3
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 7

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->P:I

    .line 6
    sget-object v1, Lׅ/m91;->u0:[I

    invoke-virtual {p1, p2, v1, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p3

    const p4, 0x7f04012d

    const/4 v1, 0x0

    .line 7
    invoke-virtual {p3, v1, p4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p4

    const/4 v2, 0x5

    const/16 v3, 0x64

    .line 8
    invoke-virtual {p3, v2, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v2

    iput v2, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->X:I

    const/4 v2, 0x6

    .line 9
    invoke-virtual {p3, v2, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    iput v1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->x:I

    const/16 v1, 0xd

    const v2, 0x7fffffff

    .line 10
    invoke-virtual {p3, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    const/4 v3, 0x4

    const/high16 v4, 0x3f800000    # 1.0f

    .line 11
    invoke-virtual {p3, v3, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v3

    iput v3, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->y:F

    const/4 v3, 0x2

    const/high16 v4, 0x7fc00000    # Float.NaN

    .line 12
    invoke-virtual {p3, v3, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v3

    iput v3, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->K:F

    const/16 v3, 0x8

    const/4 v4, 0x0

    .line 13
    invoke-virtual {p3, v3, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v3

    iput v3, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->H:F

    const/4 v3, 0x3

    .line 14
    invoke-virtual {p3, v3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->р:Ljava/lang/String;

    const/16 v3, 0xc

    .line 15
    invoke-virtual {p3, v3, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v3

    iput v3, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->p:F

    const v3, 0x7f7fffff    # Float.MAX_VALUE

    if-eq v1, v2, :cond_0

    int-to-float v1, v1

    .line 16
    iget v2, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->y:F

    div-float/2addr v1, v2

    goto :goto_0

    :cond_0
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    :goto_0
    iput v1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->О:F

    const/16 v1, 0xe

    .line 17
    invoke-virtual {p3, v1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    iput v1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->O:F

    .line 18
    invoke-virtual {p3, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->o:Ljava/lang/CharSequence;

    if-nez v0, :cond_1

    .line 19
    invoke-virtual {p0}, Landroid/preference/Preference;->getTitle()Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->o:Ljava/lang/CharSequence;

    .line 20
    :cond_1
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 21
    invoke-virtual {p0, p4}, Landroid/preference/Preference;->setLayoutResource(I)V

    .line 22
    new-instance v1, Lׅ/n71;

    invoke-super {p0}, Landroid/preference/Preference;->getSummary()Ljava/lang/CharSequence;

    move-result-object v5

    const/4 v6, 0x1

    move-object v4, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, Lׅ/n71;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Ljava/lang/CharSequence;Z)V

    iput-object v1, v4, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->B:Lׅ/n71;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 23
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public static final synthetic access$getDialogValueStrippingRegex$delegate$cp()Lkotlin/Lazy;
    .locals 1

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->С:Lׅ/ka1;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final B(I)F
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->C:Lׅ/vq;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    int-to-float p1, p1

    .line 6
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->y:F

    .line 7
    .line 8
    div-float/2addr p1, v1

    .line 9
    float-to-double v1, p1

    .line 10
    invoke-interface {v0, v1, v2}, Lׅ/vq;->x(D)D

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    double-to-float p1, v0

    .line 15
    return p1

    .line 16
    :cond_0
    int-to-float p1, p1

    .line 17
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->x:I

    .line 18
    .line 19
    int-to-float v0, v0

    .line 20
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->X:I

    .line 21
    .line 22
    int-to-float v1, v1

    .line 23
    iget v2, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->О:F

    .line 24
    .line 25
    iget v3, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->O:F

    .line 26
    .line 27
    invoke-static {p1, v0, v1, v2, v3}, Lcom/maxmpz/utils/Utils;->Р(FFFFF)F

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    return p1
.end method

.method public final getScale()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->y:F

    .line 2
    .line 3
    return v0
.end method

.method public final getStepMinMax()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->P:I

    .line 2
    .line 3
    return v0
.end method

.method public getSummary()Ljava/lang/CharSequence;
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 2
    .line 3
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->y:F

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    cmpg-float v2, v1, v2

    .line 7
    .line 8
    if-gez v2, :cond_0

    .line 9
    .line 10
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    int-to-float v0, v0

    .line 16
    div-float/2addr v0, v1

    .line 17
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->B:Lׅ/n71;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Lׅ/n71;->А(Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public getValueForDialog(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->Companion:Lׅ/jj1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->access$getDialogValueStrippingRegex$delegate$cp()Lkotlin/Lazy;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v0, ""

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public notifyChanged2()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onBindView(Landroid/view/View;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    const/16 v7, 0x3e

    .line 5
    .line 6
    iget-object v1, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->B:Lׅ/n71;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    move-object/from16 v2, p1

    .line 12
    .line 13
    invoke-static/range {v1 .. v7}, Lׅ/n71;->A(Lׅ/n71;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;ZZI)Lׅ/m71;

    .line 14
    .line 15
    .line 16
    invoke-super/range {p0 .. p1}, Landroid/preference/Preference;->onBindView(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    const v1, 0x1020016

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-string v3, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayoutParams"

    .line 31
    .line 32
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    check-cast v1, Lׅ/f30;

    .line 36
    .line 37
    iget-object v3, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->B:Lׅ/n71;

    .line 38
    .line 39
    iget-object v4, v3, Lׅ/n71;->р:Ljava/lang/CharSequence;

    .line 40
    .line 41
    if-eqz v4, :cond_0

    .line 42
    .line 43
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-nez v4, :cond_3

    .line 48
    .line 49
    :cond_0
    iget-object v4, v3, Lׅ/n71;->P:Ljava/lang/CharSequence;

    .line 50
    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-nez v4, :cond_3

    .line 58
    .line 59
    :cond_1
    iget-object v4, v3, Lׅ/n71;->y:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v4, :cond_2

    .line 62
    .line 63
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-nez v4, :cond_3

    .line 68
    .line 69
    :cond_2
    iget-object v3, v3, Lׅ/n71;->H:Ljava/lang/String;

    .line 70
    .line 71
    if-eqz v3, :cond_4

    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-nez v3, :cond_3

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    const v3, 0x800033

    .line 81
    .line 82
    .line 83
    iput v3, v1, Lׅ/f30;->X:I

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    :goto_0
    const v3, 0x800013

    .line 87
    .line 88
    .line 89
    iput v3, v1, Lׅ/f30;->X:I

    .line 90
    .line 91
    :goto_1
    const v1, 0x7f0d02e2

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    check-cast v1, Lcom/maxmpz/widget/player/RoundKnob;

    .line 99
    .line 100
    invoke-virtual {v0}, Landroid/preference/Preference;->getTitle()Ljava/lang/CharSequence;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v1, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 105
    .line 106
    .line 107
    iput-object v0, v1, Lcom/maxmpz/widget/player/RoundKnob;->x:Lׅ/hj1;

    .line 108
    .line 109
    iget v3, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->K:F

    .line 110
    .line 111
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    const/4 v5, 0x0

    .line 116
    if-nez v4, :cond_6

    .line 117
    .line 118
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    const v6, 0x7f7fffff    # Float.MAX_VALUE

    .line 123
    .line 124
    .line 125
    cmpg-float v4, v4, v6

    .line 126
    .line 127
    if-gtz v4, :cond_5

    .line 128
    .line 129
    const/4 v4, 0x1

    .line 130
    iput-boolean v4, v1, Lcom/maxmpz/widget/player/RoundKnob;->o:Z

    .line 131
    .line 132
    float-to-double v3, v3

    .line 133
    iput-wide v3, v1, Lcom/maxmpz/widget/player/RoundKnob;->о:D

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_5
    iput-boolean v5, v1, Lcom/maxmpz/widget/player/RoundKnob;->o:Z

    .line 137
    .line 138
    :cond_6
    :goto_2
    const/4 v3, 0x0

    .line 139
    iget v4, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->H:F

    .line 140
    .line 141
    cmpg-float v6, v4, v3

    .line 142
    .line 143
    if-nez v6, :cond_7

    .line 144
    .line 145
    iget v4, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 146
    .line 147
    invoke-virtual {v0, v4}, Landroid/preference/Preference;->getPersistedInt(I)I

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    iput v4, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_7
    iget v6, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 155
    .line 156
    invoke-virtual {v0, v6}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->B(I)F

    .line 157
    .line 158
    .line 159
    move-result v6

    .line 160
    invoke-virtual {v0, v6}, Landroid/preference/Preference;->getPersistedFloat(F)F

    .line 161
    .line 162
    .line 163
    move-result v6

    .line 164
    mul-float v6, v6, v4

    .line 165
    .line 166
    invoke-static {v6}, Lkotlin/math/MathKt;->А(F)I

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    iput v4, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 171
    .line 172
    :goto_3
    iget v4, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 173
    .line 174
    invoke-virtual {v0, v4}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->B(I)F

    .line 175
    .line 176
    .line 177
    move-result v4

    .line 178
    iget-object v6, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->C:Lׅ/vq;

    .line 179
    .line 180
    const/4 v7, 0x0

    .line 181
    if-nez v6, :cond_d

    .line 182
    .line 183
    iget-object v8, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->р:Ljava/lang/String;

    .line 184
    .line 185
    if-eqz v8, :cond_8

    .line 186
    .line 187
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 188
    .line 189
    .line 190
    move-result v8

    .line 191
    if-nez v8, :cond_9

    .line 192
    .line 193
    :cond_8
    move-object/from16 v16, v6

    .line 194
    .line 195
    const/4 v12, -0x1

    .line 196
    goto :goto_6

    .line 197
    :cond_9
    iget v8, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->y:F

    .line 198
    .line 199
    cmpg-float v3, v8, v3

    .line 200
    .line 201
    if-gez v3, :cond_a

    .line 202
    .line 203
    const/high16 v8, 0x3f800000    # 1.0f

    .line 204
    .line 205
    :cond_a
    iget-object v3, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->р:Ljava/lang/String;

    .line 206
    .line 207
    iget v10, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->x:I

    .line 208
    .line 209
    int-to-float v10, v10

    .line 210
    div-float/2addr v10, v8

    .line 211
    iget v11, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->О:F

    .line 212
    .line 213
    iget v12, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->X:I

    .line 214
    .line 215
    int-to-float v12, v12

    .line 216
    div-float/2addr v12, v8

    .line 217
    iget v8, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->O:F

    .line 218
    .line 219
    float-to-double v13, v10

    .line 220
    float-to-double v10, v11

    .line 221
    move-object/from16 v16, v6

    .line 222
    .line 223
    float-to-double v5, v12

    .line 224
    move-wide/from16 v17, v10

    .line 225
    .line 226
    float-to-double v9, v8

    .line 227
    if-eqz v3, :cond_c

    .line 228
    .line 229
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 230
    .line 231
    .line 232
    move-result v8

    .line 233
    if-nez v8, :cond_b

    .line 234
    .line 235
    goto :goto_4

    .line 236
    :cond_b
    iput-object v3, v1, Lcom/maxmpz/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 237
    .line 238
    goto :goto_5

    .line 239
    :cond_c
    :goto_4
    iput-object v7, v1, Lcom/maxmpz/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 240
    .line 241
    :goto_5
    iput-wide v13, v1, Lcom/maxmpz/widget/player/RoundKnob;->j:D

    .line 242
    .line 243
    move-wide/from16 v13, v17

    .line 244
    .line 245
    iput-wide v13, v1, Lcom/maxmpz/widget/player/RoundKnob;->l:D

    .line 246
    .line 247
    iput-wide v5, v1, Lcom/maxmpz/widget/player/RoundKnob;->k:D

    .line 248
    .line 249
    iput-wide v9, v1, Lcom/maxmpz/widget/player/RoundKnob;->m:D

    .line 250
    .line 251
    const/4 v12, -0x1

    .line 252
    iput v12, v1, Lcom/maxmpz/widget/player/RoundKnob;->b0:I

    .line 253
    .line 254
    goto :goto_7

    .line 255
    :goto_6
    float-to-double v5, v3

    .line 256
    iput-object v7, v1, Lcom/maxmpz/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 257
    .line 258
    iput-wide v5, v1, Lcom/maxmpz/widget/player/RoundKnob;->j:D

    .line 259
    .line 260
    iput-wide v5, v1, Lcom/maxmpz/widget/player/RoundKnob;->l:D

    .line 261
    .line 262
    iput-wide v5, v1, Lcom/maxmpz/widget/player/RoundKnob;->k:D

    .line 263
    .line 264
    iput-wide v5, v1, Lcom/maxmpz/widget/player/RoundKnob;->m:D

    .line 265
    .line 266
    iput v12, v1, Lcom/maxmpz/widget/player/RoundKnob;->b0:I

    .line 267
    .line 268
    :goto_7
    move-object/from16 v5, v16

    .line 269
    .line 270
    goto :goto_8

    .line 271
    :cond_d
    move-object/from16 v16, v6

    .line 272
    .line 273
    float-to-double v3, v4

    .line 274
    move-object/from16 v5, v16

    .line 275
    .line 276
    const/4 v15, 0x0

    .line 277
    invoke-interface {v5, v3, v4, v15}, Lׅ/vq;->Р(DZ)D

    .line 278
    .line 279
    .line 280
    move-result-wide v3

    .line 281
    double-to-float v4, v3

    .line 282
    :goto_8
    if-nez v5, :cond_e

    .line 283
    .line 284
    move-object v6, v1

    .line 285
    goto :goto_9

    .line 286
    :cond_e
    move-object v6, v5

    .line 287
    :goto_9
    iput-object v6, v1, Lcom/maxmpz/widget/player/RoundKnob;->W:Lׅ/vq;

    .line 288
    .line 289
    iget v3, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->p:F

    .line 290
    .line 291
    float-to-double v5, v3

    .line 292
    iput-wide v5, v1, Lcom/maxmpz/widget/player/RoundKnob;->n:D

    .line 293
    .line 294
    invoke-virtual {v0}, Landroid/preference/Preference;->isEnabled()Z

    .line 295
    .line 296
    .line 297
    move-result v3

    .line 298
    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/player/RoundKnob;->setEnabled(Z)V

    .line 299
    .line 300
    .line 301
    float-to-double v3, v4

    .line 302
    const/4 v15, 0x0

    .line 303
    invoke-virtual {v1, v3, v4, v15, v15}, Lcom/maxmpz/widget/player/RoundKnob;->с(DIZ)V

    .line 304
    .line 305
    .line 306
    const v1, 0x7f0d0705

    .line 307
    .line 308
    .line 309
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    check-cast v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;

    .line 314
    .line 315
    iget v2, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->о:I

    .line 316
    .line 317
    if-eqz v2, :cond_f

    .line 318
    .line 319
    iput v2, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->n:I

    .line 320
    .line 321
    iput-object v7, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->q:Ljava/lang/CharSequence;

    .line 322
    .line 323
    goto :goto_a

    .line 324
    :cond_f
    iget-object v2, v0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->o:Ljava/lang/CharSequence;

    .line 325
    .line 326
    iput v15, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->n:I

    .line 327
    .line 328
    iput-object v2, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->q:Ljava/lang/CharSequence;

    .line 329
    .line 330
    :goto_a
    iput-object v0, v1, Lcom/maxmpz/widget/player/KnobLabelAndValue;->s:Lׅ/hi0;

    .line 331
    .line 332
    return-void
.end method

.method public onChangesEnded(Lcom/maxmpz/widget/player/RoundKnob;)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->P:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-le p1, v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/preference/Preference;->notifyChanged()V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->onClick()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->B:Lׅ/n71;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Lׅ/n71;->х(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-object p1
.end method

.method public final onGetDefaultValue(Landroid/content/res/TypedArray;I)Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final onSetInitialValue(ZLjava/lang/Object;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->H:F

    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    cmpg-float p1, v1, v0

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    :try_start_0
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->getPersistedInt(I)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setValue(I)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catch_0
    move-exception p1

    .line 21
    goto :goto_2

    .line 22
    :cond_0
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 23
    .line 24
    int-to-float p1, p1

    .line 25
    div-float/2addr p1, v1

    .line 26
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->getPersistedFloat(F)F

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    mul-float p1, p1, v1

    .line 31
    .line 32
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setValue(I)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    instance-of p1, p2, Ljava/lang/Integer;

    .line 41
    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    check-cast p2, Ljava/lang/Number;

    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setValue(I)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_2
    instance-of p1, p2, Ljava/lang/Float;

    .line 55
    .line 56
    if-eqz p1, :cond_4

    .line 57
    .line 58
    cmpg-float p1, v1, v0

    .line 59
    .line 60
    if-nez p1, :cond_3

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    check-cast p2, Ljava/lang/Number;

    .line 64
    .line 65
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    mul-float p1, p1, v1

    .line 70
    .line 71
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setValue(I)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_4
    :goto_0
    instance-of p1, p2, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    .line 81
    if-eqz p1, :cond_6

    .line 82
    .line 83
    cmpg-float p1, v1, v0

    .line 84
    .line 85
    if-nez p1, :cond_5

    .line 86
    .line 87
    :try_start_1
    check-cast p2, Ljava/lang/String;

    .line 88
    .line 89
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setValue(I)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :catch_1
    move-exception p1

    .line 98
    goto :goto_1

    .line 99
    :cond_5
    check-cast p2, Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {p2}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    mul-float p1, p1, v1

    .line 106
    .line 107
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setValue(I)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :goto_1
    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_2
    .catch Ljava/lang/ClassCastException; {:try_start_2 .. :try_end_2} :catch_0

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 120
    .line 121
    .line 122
    :cond_6
    :goto_3
    return-void
.end method

.method public onValueChanged(Lcom/maxmpz/widget/player/RoundKnob;DZ)V
    .locals 0

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-boolean p2, p1, Lcom/maxmpz/widget/player/RoundKnob;->o:Z

    .line 5
    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    iget-wide p2, p1, Lcom/maxmpz/widget/player/RoundKnob;->C:D

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    iget-wide p2, p1, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 12
    .line 13
    :goto_0
    invoke-virtual {p0, p2, p3, p1}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->В(DLcom/maxmpz/widget/player/RoundKnob;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setDSPParamDef(Lׅ/sq;)V
    .locals 8

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setDSPValueSupport(Lׅ/vq;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v1, p1, Lׅ/sq;->y:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    iget-wide v0, p1, Lׅ/sq;->A:D

    .line 17
    .line 18
    double-to-float v4, v0

    .line 19
    iget-wide v0, p1, Lׅ/sq;->K:D

    .line 20
    .line 21
    double-to-float v5, v0

    .line 22
    iget-wide v0, p1, Lׅ/sq;->X:D

    .line 23
    .line 24
    double-to-float v6, v0

    .line 25
    iget-wide v0, p1, Lׅ/sq;->H:D

    .line 26
    .line 27
    double-to-float v7, v0

    .line 28
    move-object v2, p0

    .line 29
    invoke-virtual/range {v2 .. v7}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setValueFormat(Ljava/lang/String;FFFF)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public final setDSPValueSupport(Lׅ/vq;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->C:Lׅ/vq;

    .line 2
    .line 3
    return-void
.end method

.method public final setMax(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->X:I

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->X:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/preference/Preference;->notifyChanged()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final setOnProgressChangedListener(Lׅ/kj1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->A:Lׅ/kj1;

    .line 2
    .line 3
    return-void
.end method

.method public final setScale(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->y:F

    .line 2
    .line 3
    return-void
.end method

.method public final setStepMinMax(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->P:I

    .line 2
    .line 3
    return-void
.end method

.method public setSummary(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->B:Lׅ/n71;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/n71;->Х(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setSummary2(I)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->B:Lׅ/n71;

    iget-object v1, v0, Lׅ/n71;->B:Landroid/preference/Preference;

    .line 3
    invoke-virtual {v1}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lׅ/n71;->X(Ljava/lang/String;)V

    return-void
.end method

.method public final setSummary2(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->B:Lׅ/n71;

    invoke-virtual {v0, p1}, Lׅ/n71;->X(Ljava/lang/String;)V

    return-void
.end method

.method public final setSup(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->B:Lׅ/n71;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/n71;->y:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, v0, Lׅ/n71;->O:Landroid/text/SpannableStringBuilder;

    .line 7
    .line 8
    return-void
.end method

.method public setTitle(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->setTitle(I)V

    .line 2
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->о:I

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->o:Ljava/lang/CharSequence;

    return-void
.end method

.method public setTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 4
    invoke-super {p0, p1}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->о:I

    .line 6
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->o:Ljava/lang/CharSequence;

    return-void
.end method

.method public final setValue(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->H:F

    .line 5
    .line 6
    cmpg-float v0, v1, v0

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->persistInt(I)Z

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    int-to-float p1, p1

    .line 15
    div-float/2addr p1, v1

    .line 16
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->persistFloat(F)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final setValueFormat(Ljava/lang/String;FFFF)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->р:Ljava/lang/String;

    .line 2
    .line 3
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->y:F

    .line 4
    .line 5
    mul-float p2, p2, p1

    .line 6
    .line 7
    invoke-static {p2}, Lkotlin/math/MathKt;->А(F)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->x:I

    .line 12
    .line 13
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->y:F

    .line 14
    .line 15
    mul-float p3, p3, p1

    .line 16
    .line 17
    invoke-static {p3}, Lkotlin/math/MathKt;->А(F)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    int-to-float p1, p1

    .line 22
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->О:F

    .line 23
    .line 24
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->y:F

    .line 25
    .line 26
    mul-float p4, p4, p1

    .line 27
    .line 28
    invoke-static {p4}, Lkotlin/math/MathKt;->А(F)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->X:I

    .line 33
    .line 34
    iput p5, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->O:F

    .line 35
    .line 36
    return-void
.end method

.method public setValueFromDialog(Ljava/lang/String;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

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
    const/16 v0, 0x2c

    .line 11
    .line 12
    const/16 v1, 0x2e

    .line 13
    .line 14
    invoke-static {p1, v0, v1}, Lkotlin/text/StringsKt;->b(Ljava/lang/String;CC)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :try_start_0
    invoke-static {p1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 27
    .line 28
    .line 29
    cmpg-float v0, v0, v1

    .line 30
    .line 31
    if-gtz v0, :cond_2

    .line 32
    .line 33
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->y:F

    .line 34
    .line 35
    const/high16 v1, -0x40800000    # -1.0f

    .line 36
    .line 37
    cmpg-float v1, v0, v1

    .line 38
    .line 39
    if-nez v1, :cond_1

    .line 40
    .line 41
    const/high16 v0, 0x3f800000    # 1.0f

    .line 42
    .line 43
    :cond_1
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->x:I

    .line 44
    .line 45
    int-to-float v1, v1

    .line 46
    div-float/2addr v1, v0

    .line 47
    iget v2, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->X:I

    .line 48
    .line 49
    int-to-float v2, v2

    .line 50
    div-float/2addr v2, v0

    .line 51
    iget v3, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->О:F

    .line 52
    .line 53
    div-float/2addr v3, v0

    .line 54
    iget v4, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->O:F

    .line 55
    .line 56
    div-float/2addr v4, v0

    .line 57
    invoke-static {p1, v1, v2, v3, v4}, Lcom/maxmpz/utils/Utils;->Р(FFFFF)F

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    float-to-double v0, p1

    .line 62
    const/4 p1, 0x0

    .line 63
    invoke-virtual {p0, v0, v1, p1}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->В(DLcom/maxmpz/widget/player/RoundKnob;)V

    .line 64
    .line 65
    .line 66
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 67
    .line 68
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Landroid/preference/Preference;->notifyChanged()V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    .line 77
    .line 78
    :catch_0
    :cond_2
    :goto_0
    return-void
.end method

.method public final setValueRaw(D)V
    .locals 11

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->x:I

    .line 2
    .line 3
    int-to-double v3, v0

    .line 4
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->X:I

    .line 5
    .line 6
    int-to-double v5, v0

    .line 7
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->О:F

    .line 8
    .line 9
    float-to-double v7, v0

    .line 10
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->O:F

    .line 11
    .line 12
    float-to-double v9, v0

    .line 13
    move-wide v1, p1

    .line 14
    invoke-static/range {v1 .. v10}, Lcom/maxmpz/utils/Utils;->р(DDDDD)D

    .line 15
    .line 16
    .line 17
    move-result-wide p1

    .line 18
    invoke-static {p1, p2}, Lkotlin/math/MathKt;->B(D)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setValue(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final setValueScaled(D)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->y:F

    .line 2
    .line 3
    float-to-double v0, v0

    .line 4
    mul-double p1, p1, v0

    .line 5
    .line 6
    invoke-static {p1, p2}, Lkotlin/math/MathKt;->B(D)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iget p2, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->x:I

    .line 11
    .line 12
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->X:I

    .line 13
    .line 14
    invoke-static {p1, p2, v0}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setValue(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final В(DLcom/maxmpz/widget/player/RoundKnob;)V
    .locals 11

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->x:I

    .line 2
    .line 3
    int-to-double v3, v0

    .line 4
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->X:I

    .line 5
    .line 6
    int-to-double v5, v0

    .line 7
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->О:F

    .line 8
    .line 9
    float-to-double v7, v0

    .line 10
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->O:F

    .line 11
    .line 12
    float-to-double v9, v0

    .line 13
    move-wide v1, p1

    .line 14
    invoke-static/range {v1 .. v10}, Lcom/maxmpz/utils/Utils;->р(DDDDD)D

    .line 15
    .line 16
    .line 17
    move-result-wide p1

    .line 18
    invoke-static {p1, p2}, Lkotlin/math/MathKt;->B(D)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iget p2, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->P:I

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    if-le p2, v0, :cond_0

    .line 26
    .line 27
    int-to-double v3, p1

    .line 28
    int-to-double p1, p2

    .line 29
    div-double/2addr v3, p1

    .line 30
    invoke-static {v3, v4}, Lkotlin/math/MathKt;->B(D)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iget p2, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->P:I

    .line 35
    .line 36
    mul-int p1, p1, p2

    .line 37
    .line 38
    iget p2, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->x:I

    .line 39
    .line 40
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->X:I

    .line 41
    .line 42
    invoke-static {p1, p2, v0}, Lkotlin/text/CharsKt;->А(III)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    :cond_0
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setValue(I)V

    .line 47
    .line 48
    .line 49
    iget-object p2, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->B:Lׅ/n71;

    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    iput-object v0, p2, Lׅ/n71;->O:Landroid/text/SpannableStringBuilder;

    .line 53
    .line 54
    if-eqz p3, :cond_3

    .line 55
    .line 56
    :cond_1
    invoke-virtual {p3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    if-eqz p2, :cond_2

    .line 61
    .line 62
    instance-of p3, p2, Landroid/view/ViewGroup;

    .line 63
    .line 64
    if-eqz p3, :cond_2

    .line 65
    .line 66
    move-object p3, p2

    .line 67
    check-cast p3, Landroid/view/ViewGroup;

    .line 68
    .line 69
    invoke-virtual {p3}, Landroid/view/View;->getId()I

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    const v3, 0x7f0d021d

    .line 74
    .line 75
    .line 76
    if-ne p2, v3, :cond_1

    .line 77
    .line 78
    move-object v0, p3

    .line 79
    :cond_2
    if-eqz v0, :cond_3

    .line 80
    .line 81
    const p2, 0x1020010

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    check-cast p2, Landroid/widget/TextView;

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->getSummary()Ljava/lang/CharSequence;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    iget-object p2, p0, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->A:Lׅ/kj1;

    .line 98
    .line 99
    if-eqz p2, :cond_4

    .line 100
    .line 101
    double-to-float p3, v1

    .line 102
    invoke-interface {p2, p1, p3}, Lׅ/kj1;->х(IF)V

    .line 103
    .line 104
    .line 105
    :cond_4
    return-void
.end method
