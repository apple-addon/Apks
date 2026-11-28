.class public final Lcom/auris/audioplayer/preference/RoundKnobPreference;
.super Landroid/preference/Preference;
.source "_"

# interfaces
.implements Lׅ/p81;
.implements Lׅ/qk1;
.implements Lׅ/yi0;


# static fields
.field public static final C:Lׅ/vb1;

.field public static final Companion:Lׅ/sk1;


# instance fields
.field public A:Lׅ/tk1;

.field public final B:Lׅ/r81;

.field public final H:F

.field public final K:F

.field public O:I

.field public P:Ljava/lang/String;

.field public X:I

.field public o:Lׅ/cs;

.field public p:F

.field public x:I

.field public y:F

.field public О:F

.field public Р:I

.field public о:Ljava/lang/CharSequence;

.field public final р:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/sk1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->Companion:Lׅ/sk1;

    .line 7
    .line 8
    new-instance v0, Lׅ/rb;

    .line 9
    .line 10
    const/16 v1, 0xc

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lׅ/rb;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Lׅ/c62;->В(Lkotlin/jvm/functions/Function0;)Lׅ/vb1;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->C:Lׅ/vb1;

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

    invoke-direct/range {v0 .. v6}, Lcom/auris/audioplayer/preference/RoundKnobPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/auris/audioplayer/preference/RoundKnobPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/auris/audioplayer/preference/RoundKnobPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 7

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    sget-object v0, Lׅ/wa1;->s0:[I

    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p3

    const p4, 0x7f040126

    const/4 v0, 0x0

    .line 6
    invoke-virtual {p3, v0, p4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p4

    const/4 v1, 0x5

    const/16 v2, 0x64

    .line 7
    invoke-virtual {p3, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    iput v1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->X:I

    const/4 v1, 0x6

    .line 8
    invoke-virtual {p3, v1, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v0

    iput v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->x:I

    const/16 v0, 0xd

    const v1, 0x7fffffff

    .line 9
    invoke-virtual {p3, v0, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v0

    const/4 v2, 0x4

    const/high16 v3, 0x3f800000    # 1.0f

    .line 10
    invoke-virtual {p3, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    iput v2, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->y:F

    const/4 v2, 0x2

    const/high16 v3, 0x7fc00000    # Float.NaN

    .line 11
    invoke-virtual {p3, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    iput v2, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->K:F

    const/16 v2, 0x8

    const/4 v3, 0x0

    .line 12
    invoke-virtual {p3, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    iput v2, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->H:F

    const/4 v2, 0x3

    .line 13
    invoke-virtual {p3, v2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->P:Ljava/lang/String;

    const/16 v2, 0xc

    .line 14
    invoke-virtual {p3, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    iput v2, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->р:F

    const v2, 0x7f7fffff    # Float.MAX_VALUE

    if-eq v0, v1, :cond_0

    int-to-float v0, v0

    .line 15
    iget v1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->y:F

    div-float/2addr v0, v1

    goto :goto_0

    :cond_0
    const v0, 0x7f7fffff    # Float.MAX_VALUE

    :goto_0
    iput v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->p:F

    const/16 v0, 0xe

    .line 16
    invoke-virtual {p3, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->О:F

    const/4 v0, 0x1

    .line 17
    invoke-virtual {p3, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->о:Ljava/lang/CharSequence;

    if-nez v0, :cond_1

    .line 18
    invoke-virtual {p0}, Landroid/preference/Preference;->getTitle()Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->о:Ljava/lang/CharSequence;

    .line 19
    :cond_1
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 20
    invoke-virtual {p0, p4}, Landroid/preference/Preference;->setLayoutResource(I)V

    .line 21
    new-instance v1, Lׅ/r81;

    invoke-super {p0}, Landroid/preference/Preference;->getSummary()Ljava/lang/CharSequence;

    move-result-object v5

    const/4 v6, 0x1

    move-object v4, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, Lׅ/r81;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Ljava/lang/CharSequence;Z)V

    iput-object v1, v4, Lcom/auris/audioplayer/preference/RoundKnobPreference;->B:Lׅ/r81;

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

    .line 22
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auris/audioplayer/preference/RoundKnobPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public static final synthetic access$getDialogValueStrippingRegex$delegate$cp()Lkotlin/Lazy;
    .locals 1

    .line 1
    sget-object v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->C:Lׅ/vb1;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final B(I)F
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->o:Lׅ/cs;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    int-to-float p1, p1

    .line 6
    iget v1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->y:F

    .line 7
    .line 8
    div-float/2addr p1, v1

    .line 9
    float-to-double v1, p1

    .line 10
    invoke-interface {v0, v1, v2}, Lׅ/cs;->x(D)D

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
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->x:I

    .line 18
    .line 19
    int-to-float v0, v0

    .line 20
    iget v1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->X:I

    .line 21
    .line 22
    int-to-float v1, v1

    .line 23
    iget v2, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->p:F

    .line 24
    .line 25
    iget v3, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->О:F

    .line 26
    .line 27
    invoke-static {p1, v0, v1, v2, v3}, Lcom/auris/utils/Utils;->Р(FFFFF)F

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
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->y:F

    .line 2
    .line 3
    return v0
.end method

.method public getSummary()Ljava/lang/CharSequence;
    .locals 3

    .line 1
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->y:F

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
    iget-object v1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->B:Lׅ/r81;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Lׅ/r81;->А(Ljava/lang/Object;)Ljava/lang/CharSequence;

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
    sget-object v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->Companion:Lׅ/sk1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->access$getDialogValueStrippingRegex$delegate$cp()Lkotlin/Lazy;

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
    const/4 v5, 0x0

    .line 4
    const/16 v6, 0x3e

    .line 5
    .line 6
    iget-object v1, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->B:Lׅ/r81;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    move-object/from16 v2, p1

    .line 11
    .line 12
    invoke-static/range {v1 .. v6}, Lׅ/r81;->Х(Lׅ/r81;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;ZI)Lׅ/q81;

    .line 13
    .line 14
    .line 15
    invoke-super/range {p0 .. p1}, Landroid/preference/Preference;->onBindView(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    const v1, 0x1020016

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v3, "null cannot be cast to non-null type com.auris.widget.base.FastLayoutParams"

    .line 30
    .line 31
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    check-cast v1, Lׅ/r40;

    .line 35
    .line 36
    iget-object v3, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->B:Lׅ/r81;

    .line 37
    .line 38
    iget-object v4, v3, Lׅ/r81;->р:Ljava/lang/CharSequence;

    .line 39
    .line 40
    if-eqz v4, :cond_0

    .line 41
    .line 42
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-nez v4, :cond_3

    .line 47
    .line 48
    :cond_0
    iget-object v4, v3, Lׅ/r81;->P:Ljava/lang/CharSequence;

    .line 49
    .line 50
    if-eqz v4, :cond_1

    .line 51
    .line 52
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-nez v4, :cond_3

    .line 57
    .line 58
    :cond_1
    iget-object v4, v3, Lׅ/r81;->y:Ljava/lang/String;

    .line 59
    .line 60
    if-eqz v4, :cond_2

    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-nez v4, :cond_3

    .line 67
    .line 68
    :cond_2
    iget-object v3, v3, Lׅ/r81;->H:Ljava/lang/String;

    .line 69
    .line 70
    if-eqz v3, :cond_4

    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-nez v3, :cond_3

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    const v3, 0x800033

    .line 80
    .line 81
    .line 82
    iput v3, v1, Lׅ/r40;->X:I

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    :goto_0
    const v3, 0x800013

    .line 86
    .line 87
    .line 88
    iput v3, v1, Lׅ/r40;->X:I

    .line 89
    .line 90
    :goto_1
    const v1, 0x7f0d02e2

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Lcom/auris/widget/player/RoundKnob;

    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/preference/Preference;->getTitle()Ljava/lang/CharSequence;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v1, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 104
    .line 105
    .line 106
    iput-object v0, v1, Lcom/auris/widget/player/RoundKnob;->x:Lׅ/qk1;

    .line 107
    .line 108
    iget v3, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->K:F

    .line 109
    .line 110
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    const/4 v5, 0x0

    .line 115
    if-nez v4, :cond_6

    .line 116
    .line 117
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    const v6, 0x7f7fffff    # Float.MAX_VALUE

    .line 122
    .line 123
    .line 124
    cmpg-float v4, v4, v6

    .line 125
    .line 126
    if-gtz v4, :cond_5

    .line 127
    .line 128
    const/4 v4, 0x1

    .line 129
    iput-boolean v4, v1, Lcom/auris/widget/player/RoundKnob;->o:Z

    .line 130
    .line 131
    float-to-double v3, v3

    .line 132
    iput-wide v3, v1, Lcom/auris/widget/player/RoundKnob;->о:D

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_5
    iput-boolean v5, v1, Lcom/auris/widget/player/RoundKnob;->o:Z

    .line 136
    .line 137
    :cond_6
    :goto_2
    const/4 v3, 0x0

    .line 138
    iget v4, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->H:F

    .line 139
    .line 140
    cmpg-float v6, v4, v3

    .line 141
    .line 142
    if-nez v6, :cond_7

    .line 143
    .line 144
    iget v4, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 145
    .line 146
    invoke-virtual {v0, v4}, Landroid/preference/Preference;->getPersistedInt(I)I

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    iput v4, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_7
    iget v6, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 154
    .line 155
    invoke-virtual {v0, v6}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->B(I)F

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    invoke-virtual {v0, v6}, Landroid/preference/Preference;->getPersistedFloat(F)F

    .line 160
    .line 161
    .line 162
    move-result v6

    .line 163
    mul-float v6, v6, v4

    .line 164
    .line 165
    invoke-static {v6}, Lkotlin/math/MathKt;->А(F)I

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    iput v4, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 170
    .line 171
    :goto_3
    iget v4, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 172
    .line 173
    invoke-virtual {v0, v4}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->B(I)F

    .line 174
    .line 175
    .line 176
    move-result v4

    .line 177
    iget-object v6, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->o:Lׅ/cs;

    .line 178
    .line 179
    const/4 v7, 0x0

    .line 180
    if-nez v6, :cond_d

    .line 181
    .line 182
    iget-object v8, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->P:Ljava/lang/String;

    .line 183
    .line 184
    if-eqz v8, :cond_8

    .line 185
    .line 186
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 187
    .line 188
    .line 189
    move-result v8

    .line 190
    if-nez v8, :cond_9

    .line 191
    .line 192
    :cond_8
    move-object/from16 v16, v6

    .line 193
    .line 194
    const/4 v12, -0x1

    .line 195
    goto :goto_6

    .line 196
    :cond_9
    iget v8, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->y:F

    .line 197
    .line 198
    cmpg-float v3, v8, v3

    .line 199
    .line 200
    if-gez v3, :cond_a

    .line 201
    .line 202
    const/high16 v8, 0x3f800000    # 1.0f

    .line 203
    .line 204
    :cond_a
    iget-object v3, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->P:Ljava/lang/String;

    .line 205
    .line 206
    iget v10, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->x:I

    .line 207
    .line 208
    int-to-float v10, v10

    .line 209
    div-float/2addr v10, v8

    .line 210
    iget v11, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->p:F

    .line 211
    .line 212
    iget v12, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->X:I

    .line 213
    .line 214
    int-to-float v12, v12

    .line 215
    div-float/2addr v12, v8

    .line 216
    iget v8, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->О:F

    .line 217
    .line 218
    float-to-double v13, v10

    .line 219
    float-to-double v10, v11

    .line 220
    move-object/from16 v16, v6

    .line 221
    .line 222
    float-to-double v5, v12

    .line 223
    move-wide/from16 v17, v10

    .line 224
    .line 225
    float-to-double v9, v8

    .line 226
    if-eqz v3, :cond_c

    .line 227
    .line 228
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 229
    .line 230
    .line 231
    move-result v8

    .line 232
    if-nez v8, :cond_b

    .line 233
    .line 234
    goto :goto_4

    .line 235
    :cond_b
    iput-object v3, v1, Lcom/auris/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 236
    .line 237
    goto :goto_5

    .line 238
    :cond_c
    :goto_4
    iput-object v7, v1, Lcom/auris/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 239
    .line 240
    :goto_5
    iput-wide v13, v1, Lcom/auris/widget/player/RoundKnob;->j:D

    .line 241
    .line 242
    move-wide/from16 v13, v17

    .line 243
    .line 244
    iput-wide v13, v1, Lcom/auris/widget/player/RoundKnob;->l:D

    .line 245
    .line 246
    iput-wide v5, v1, Lcom/auris/widget/player/RoundKnob;->k:D

    .line 247
    .line 248
    iput-wide v9, v1, Lcom/auris/widget/player/RoundKnob;->m:D

    .line 249
    .line 250
    const/4 v12, -0x1

    .line 251
    iput v12, v1, Lcom/auris/widget/player/RoundKnob;->b0:I

    .line 252
    .line 253
    goto :goto_7

    .line 254
    :goto_6
    float-to-double v5, v3

    .line 255
    iput-object v7, v1, Lcom/auris/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 256
    .line 257
    iput-wide v5, v1, Lcom/auris/widget/player/RoundKnob;->j:D

    .line 258
    .line 259
    iput-wide v5, v1, Lcom/auris/widget/player/RoundKnob;->l:D

    .line 260
    .line 261
    iput-wide v5, v1, Lcom/auris/widget/player/RoundKnob;->k:D

    .line 262
    .line 263
    iput-wide v5, v1, Lcom/auris/widget/player/RoundKnob;->m:D

    .line 264
    .line 265
    iput v12, v1, Lcom/auris/widget/player/RoundKnob;->b0:I

    .line 266
    .line 267
    :goto_7
    move-object/from16 v5, v16

    .line 268
    .line 269
    goto :goto_8

    .line 270
    :cond_d
    move-object/from16 v16, v6

    .line 271
    .line 272
    float-to-double v3, v4

    .line 273
    move-object/from16 v5, v16

    .line 274
    .line 275
    const/4 v15, 0x0

    .line 276
    invoke-interface {v5, v3, v4, v15}, Lׅ/cs;->Р(DZ)D

    .line 277
    .line 278
    .line 279
    move-result-wide v3

    .line 280
    double-to-float v4, v3

    .line 281
    :goto_8
    if-nez v5, :cond_e

    .line 282
    .line 283
    move-object v6, v1

    .line 284
    goto :goto_9

    .line 285
    :cond_e
    move-object v6, v5

    .line 286
    :goto_9
    iput-object v6, v1, Lcom/auris/widget/player/RoundKnob;->W:Lׅ/cs;

    .line 287
    .line 288
    iget v3, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->р:F

    .line 289
    .line 290
    float-to-double v5, v3

    .line 291
    iput-wide v5, v1, Lcom/auris/widget/player/RoundKnob;->n:D

    .line 292
    .line 293
    invoke-virtual {v0}, Landroid/preference/Preference;->isEnabled()Z

    .line 294
    .line 295
    .line 296
    move-result v3

    .line 297
    invoke-virtual {v1, v3}, Lcom/auris/widget/player/RoundKnob;->setEnabled(Z)V

    .line 298
    .line 299
    .line 300
    float-to-double v3, v4

    .line 301
    const/4 v15, 0x0

    .line 302
    invoke-virtual {v1, v3, v4, v15, v15}, Lcom/auris/widget/player/RoundKnob;->с(DIZ)V

    .line 303
    .line 304
    .line 305
    const v1, 0x7f0d0705

    .line 306
    .line 307
    .line 308
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    check-cast v1, Lcom/auris/widget/player/KnobLabelAndValue;

    .line 313
    .line 314
    iget v2, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->O:I

    .line 315
    .line 316
    if-eqz v2, :cond_f

    .line 317
    .line 318
    iput v2, v1, Lcom/auris/widget/player/KnobLabelAndValue;->n:I

    .line 319
    .line 320
    iput-object v7, v1, Lcom/auris/widget/player/KnobLabelAndValue;->q:Ljava/lang/CharSequence;

    .line 321
    .line 322
    goto :goto_a

    .line 323
    :cond_f
    iget-object v2, v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->о:Ljava/lang/CharSequence;

    .line 324
    .line 325
    iput v15, v1, Lcom/auris/widget/player/KnobLabelAndValue;->n:I

    .line 326
    .line 327
    iput-object v2, v1, Lcom/auris/widget/player/KnobLabelAndValue;->q:Ljava/lang/CharSequence;

    .line 328
    .line 329
    :goto_a
    iput-object v0, v1, Lcom/auris/widget/player/KnobLabelAndValue;->s:Lׅ/yi0;

    .line 330
    .line 331
    return-void
.end method

.method public onChangesEnded(Lcom/auris/widget/player/RoundKnob;)V
    .locals 0

    .line 1
    iget p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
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
    iget-object v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->B:Lׅ/r81;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Lׅ/r81;->X(Landroid/view/View;)V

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
    iget v1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->H:F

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
    iget p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->getPersistedInt(I)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setValue(I)V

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
    iget p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->Р:I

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
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setValue(I)V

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
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setValue(I)V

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
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setValue(I)V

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
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setValue(I)V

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
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setValue(I)V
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

.method public onValueChanged(Lcom/auris/widget/player/RoundKnob;DZ)V
    .locals 0

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-boolean p2, p1, Lcom/auris/widget/player/RoundKnob;->o:Z

    .line 5
    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    iget-wide p2, p1, Lcom/auris/widget/player/RoundKnob;->C:D

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    iget-wide p2, p1, Lcom/auris/widget/player/RoundKnob;->O:D

    .line 12
    .line 13
    :goto_0
    invoke-virtual {p0, p2, p3, p1}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->В(DLcom/auris/widget/player/RoundKnob;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setDSPParamDef(Lׅ/zr;)V
    .locals 8

    .line 1
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setDSPValueSupport(Lׅ/cs;)V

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
    iget v1, p1, Lׅ/zr;->y:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    iget-wide v0, p1, Lׅ/zr;->A:D

    .line 17
    .line 18
    double-to-float v4, v0

    .line 19
    iget-wide v0, p1, Lׅ/zr;->K:D

    .line 20
    .line 21
    double-to-float v5, v0

    .line 22
    iget-wide v0, p1, Lׅ/zr;->X:D

    .line 23
    .line 24
    double-to-float v6, v0

    .line 25
    iget-wide v0, p1, Lׅ/zr;->H:D

    .line 26
    .line 27
    double-to-float v7, v0

    .line 28
    move-object v2, p0

    .line 29
    invoke-virtual/range {v2 .. v7}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setValueFormat(Ljava/lang/String;FFFF)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public final setDSPValueSupport(Lׅ/cs;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->o:Lׅ/cs;

    .line 2
    .line 3
    return-void
.end method

.method public final setMax(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->X:I

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->X:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/preference/Preference;->notifyChanged()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final setOnProgressChangedListener(Lׅ/tk1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->A:Lׅ/tk1;

    .line 2
    .line 3
    return-void
.end method

.method public final setScale(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->y:F

    .line 2
    .line 3
    return-void
.end method

.method public setSummary(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->B:Lׅ/r81;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/r81;->x(Ljava/lang/CharSequence;)V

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
    iget-object v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->B:Lׅ/r81;

    iget-object v1, v0, Lׅ/r81;->B:Landroid/preference/Preference;

    .line 3
    invoke-virtual {v1}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lׅ/r81;->y(Ljava/lang/String;)V

    return-void
.end method

.method public final setSummary2(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->B:Lׅ/r81;

    invoke-virtual {v0, p1}, Lׅ/r81;->y(Ljava/lang/String;)V

    return-void
.end method

.method public final setSup(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->B:Lׅ/r81;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/r81;->y:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, v0, Lׅ/r81;->O:Landroid/text/SpannableStringBuilder;

    .line 7
    .line 8
    return-void
.end method

.method public setTitle(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->setTitle(I)V

    .line 2
    iput p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->O:I

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->о:Ljava/lang/CharSequence;

    return-void
.end method

.method public setTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 4
    invoke-super {p0, p1}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->O:I

    .line 6
    iput-object p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->о:Ljava/lang/CharSequence;

    return-void
.end method

.method public final setValue(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->Р:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iget v1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->H:F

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
    iput-object p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->P:Ljava/lang/String;

    .line 2
    .line 3
    iget p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->y:F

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
    iput p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->x:I

    .line 12
    .line 13
    iget p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->y:F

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
    iput p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->p:F

    .line 23
    .line 24
    iget p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->y:F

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
    iput p1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->X:I

    .line 33
    .line 34
    iput p5, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->О:F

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
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->y:F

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
    iget v1, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->x:I

    .line 44
    .line 45
    int-to-float v1, v1

    .line 46
    div-float/2addr v1, v0

    .line 47
    iget v2, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->X:I

    .line 48
    .line 49
    int-to-float v2, v2

    .line 50
    div-float/2addr v2, v0

    .line 51
    iget v3, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->p:F

    .line 52
    .line 53
    div-float/2addr v3, v0

    .line 54
    iget v4, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->О:F

    .line 55
    .line 56
    div-float/2addr v4, v0

    .line 57
    invoke-static {p1, v1, v2, v3, v4}, Lcom/auris/utils/Utils;->Р(FFFFF)F

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    float-to-double v0, p1

    .line 62
    const/4 p1, 0x0

    .line 63
    invoke-virtual {p0, v0, v1, p1}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->В(DLcom/auris/widget/player/RoundKnob;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, Landroid/preference/Preference;->notifyChanged()V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    .line 69
    :catch_0
    :cond_2
    :goto_0
    return-void
.end method

.method public final setValueRaw(D)V
    .locals 11

    .line 1
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->x:I

    .line 2
    .line 3
    int-to-double v3, v0

    .line 4
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->X:I

    .line 5
    .line 6
    int-to-double v5, v0

    .line 7
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->p:F

    .line 8
    .line 9
    float-to-double v7, v0

    .line 10
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->О:F

    .line 11
    .line 12
    float-to-double v9, v0

    .line 13
    move-wide v1, p1

    .line 14
    invoke-static/range {v1 .. v10}, Lcom/auris/utils/Utils;->р(DDDDD)D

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
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setValue(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final setValueScaled(D)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->y:F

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
    iget p2, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->x:I

    .line 11
    .line 12
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->X:I

    .line 13
    .line 14
    invoke-static {p1, p2, v0}, Lcom/auris/utils/Utils;->у(III)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setValue(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final В(DLcom/auris/widget/player/RoundKnob;)V
    .locals 11

    .line 1
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->x:I

    .line 2
    .line 3
    int-to-double v3, v0

    .line 4
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->X:I

    .line 5
    .line 6
    int-to-double v5, v0

    .line 7
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->p:F

    .line 8
    .line 9
    float-to-double v7, v0

    .line 10
    iget v0, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->О:F

    .line 11
    .line 12
    float-to-double v9, v0

    .line 13
    move-wide v1, p1

    .line 14
    invoke-static/range {v1 .. v10}, Lcom/auris/utils/Utils;->р(DDDDD)D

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
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setValue(I)V

    .line 23
    .line 24
    .line 25
    iget-object p2, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->B:Lׅ/r81;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-object v0, p2, Lׅ/r81;->O:Landroid/text/SpannableStringBuilder;

    .line 29
    .line 30
    if-eqz p3, :cond_2

    .line 31
    .line 32
    :cond_0
    invoke-virtual {p3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    instance-of p3, p2, Landroid/view/ViewGroup;

    .line 39
    .line 40
    if-eqz p3, :cond_1

    .line 41
    .line 42
    move-object p3, p2

    .line 43
    check-cast p3, Landroid/view/ViewGroup;

    .line 44
    .line 45
    invoke-virtual {p3}, Landroid/view/View;->getId()I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    const v3, 0x7f0d021d

    .line 50
    .line 51
    .line 52
    if-ne p2, v3, :cond_0

    .line 53
    .line 54
    move-object v0, p3

    .line 55
    :cond_1
    if-eqz v0, :cond_2

    .line 56
    .line 57
    const p2, 0x1020010

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Landroid/widget/TextView;

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->getSummary()Ljava/lang/CharSequence;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    iget-object p2, p0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->A:Lׅ/tk1;

    .line 74
    .line 75
    if-eqz p2, :cond_3

    .line 76
    .line 77
    double-to-float p3, v1

    .line 78
    invoke-interface {p2, p1, p3}, Lׅ/tk1;->a(IF)V

    .line 79
    .line 80
    .line 81
    :cond_3
    return-void
.end method
