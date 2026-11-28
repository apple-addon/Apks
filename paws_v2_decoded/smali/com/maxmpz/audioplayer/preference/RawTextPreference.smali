.class public Lcom/maxmpz/audioplayer/preference/RawTextPreference;
.super Lcom/maxmpz/audioplayer/preference/PrefBase;
.source "_"

# interfaces
.implements Lׅ/l71;
.implements Lׅ/i71;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "RtlHardcoded"
    }
.end annotation


# static fields
.field public static final Companion:Lׅ/w91;

.field public static final EXCLUDE_FONT_PADDINGS_SUMMARY:I = 0x1

.field public static final EXCLUDE_FONT_PADDINGS_TITLE:I = 0x1

.field public static final ICON_ALIGN_DEFAULT:I = 0x0

.field public static final ICON_ALIGN_TITLE_TOP:I = 0x2

.field public static final ICON_ALIGN_TOP:I = 0x1

.field public static final LINECASE_CAPITALIZE:I = 0x1

.field public static final LINECASE_DECAPITALIZE:I = 0x2

.field public static final LINECASE_NONE:I

.field public static g:Ljava/lang/Object;


# instance fields
.field public C:Z

.field public final synthetic H:Lׅ/d71;

.field public O:Landroid/graphics/drawable/Drawable;

.field public final P:Lׅ/n71;

.field public final a:I

.field public b:F

.field public c:Landroid/content/res/ColorStateList;

.field public d:I

.field public e:Z

.field public f:I

.field public o:Z

.field public p:Z

.field public О:Z

.field public final Р:I

.field public С:Z

.field public о:Z

.field public р:I

.field public с:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/w91;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->Companion:Lׅ/w91;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 6

    .line 1
    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6

    .line 2
    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    .line 3
    invoke-direct/range {p0 .. p3}, Lcom/maxmpz/audioplayer/preference/PrefBase;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    .line 4
    new-instance v3, Lׅ/d71;

    .line 5
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object v3, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->H:Lׅ/d71;

    const/4 v14, 0x1

    .line 7
    iput-boolean v14, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->с:Z

    const/high16 v3, 0x3f800000    # 1.0f

    .line 8
    iput v3, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->b:F

    .line 9
    new-instance v15, Lׅ/n71;

    invoke-direct {v15, v1, v2, v0, v14}, Lׅ/n71;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Z)V

    iput-object v15, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->P:Lׅ/n71;

    .line 10
    invoke-virtual {v0, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setPrefForAnimHelper(Lcom/maxmpz/audioplayer/preference/PrefBase;)V

    const/4 v3, 0x0

    .line 11
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 12
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1a

    if-lt v4, v5, :cond_0

    .line 13
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setSingleLineTitle(Z)V

    .line 14
    :cond_0
    sget-object v4, Lׅ/m91;->q0:[I

    invoke-virtual {v1, v2, v4, v3, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v2

    const/4 v4, 0x2

    const/16 v6, 0x33

    .line 15
    invoke-virtual {v2, v4, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v4

    iput v4, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->Р:I

    const/16 v4, 0xf

    .line 16
    invoke-virtual {v2, v4, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    iput v4, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->р:I

    const/16 v4, 0x14

    .line 17
    invoke-virtual {v2, v4, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    iput-boolean v4, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->p:Z

    const/16 v4, 0x11

    .line 18
    invoke-virtual {v2, v4, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    const/16 v6, 0x15

    .line 19
    invoke-virtual {v2, v6, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v6

    iput-boolean v6, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->О:Z

    const/16 v6, 0x13

    .line 20
    invoke-virtual {v2, v6, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v6

    const/16 v7, 0x12

    .line 21
    invoke-virtual {v2, v7, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->a:I

    const/16 v7, 0x1c

    .line 22
    iget v8, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->b:F

    invoke-virtual {v2, v7, v8}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v7

    iput v7, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->b:F

    const/16 v7, 0x1b

    .line 23
    iget v8, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->d:I

    invoke-virtual {v2, v7, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v7

    iput v7, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->d:I

    const/16 v7, 0xd

    .line 24
    invoke-virtual {v2, v7, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v7

    const/4 v8, 0x4

    .line 25
    invoke-virtual {v2, v8}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v8}, Lcom/maxmpz/audioplayer/preference/PrefBase;->setTarget(Ljava/lang/String;)V

    .line 26
    invoke-virtual {v2, v5, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    const/4 v8, 0x5

    .line 27
    invoke-virtual {v2, v8}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v8

    const/4 v9, 0x6

    .line 28
    invoke-virtual {v2, v9}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v9

    const/4 v10, 0x7

    .line 29
    invoke-virtual {v2, v10}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v10

    const/16 v11, 0x8

    .line 30
    invoke-virtual {v2, v11}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v11

    const/16 v12, 0x24

    .line 31
    invoke-virtual {v2, v12}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v13

    if-eqz v8, :cond_3

    const/16 v12, 0x16

    .line 32
    invoke-virtual {v2, v12}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v12

    if-eqz v4, :cond_1

    .line 33
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    move-result v16

    if-lez v16, :cond_1

    if-eqz v9, :cond_1

    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v16

    if-nez v16, :cond_2

    :cond_1
    const/4 v14, 0x0

    .line 34
    :cond_2
    invoke-static {v8, v12, v5, v14}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->A(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IZ)Ljava/lang/CharSequence;

    move-result-object v8

    :cond_3
    if-eqz v9, :cond_6

    const/16 v12, 0x17

    .line 35
    invoke-virtual {v2, v12}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v12

    if-eqz v4, :cond_5

    .line 36
    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v14

    if-lez v14, :cond_5

    if-eqz v10, :cond_5

    invoke-interface {v10}, Ljava/lang/CharSequence;->length()I

    move-result v14

    if-nez v14, :cond_4

    goto :goto_0

    :cond_4
    const/4 v14, 0x1

    goto :goto_1

    :cond_5
    :goto_0
    const/4 v14, 0x0

    .line 37
    :goto_1
    invoke-static {v9, v12, v5, v14}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->A(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IZ)Ljava/lang/CharSequence;

    move-result-object v9

    :cond_6
    if-eqz v10, :cond_9

    const/16 v12, 0x18

    .line 38
    invoke-virtual {v2, v12}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v12

    if-eqz v4, :cond_8

    .line 39
    invoke-interface {v10}, Ljava/lang/CharSequence;->length()I

    move-result v4

    if-nez v4, :cond_8

    if-eqz v11, :cond_8

    invoke-interface {v11}, Ljava/lang/CharSequence;->length()I

    move-result v4

    if-nez v4, :cond_7

    goto :goto_2

    :cond_7
    const/4 v4, 0x1

    goto :goto_3

    :cond_8
    :goto_2
    const/4 v4, 0x0

    .line 40
    :goto_3
    invoke-static {v10, v12, v5, v4}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->A(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IZ)Ljava/lang/CharSequence;

    move-result-object v10

    :cond_9
    if-eqz v11, :cond_a

    const/16 v4, 0x19

    .line 41
    invoke-virtual {v2, v4}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v4

    .line 42
    invoke-static {v11, v4, v5, v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->A(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IZ)Ljava/lang/CharSequence;

    move-result-object v11

    :cond_a
    const/16 v4, 0x9

    .line 43
    invoke-virtual {v2, v4}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v4

    const/16 v5, 0xa

    .line 44
    invoke-virtual {v2, v5}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v5

    const/16 v12, 0xb

    .line 45
    invoke-virtual {v2, v12}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v12

    const/16 v14, 0xc

    .line 46
    invoke-virtual {v2, v14}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v14

    const/16 v1, 0x1f

    .line 47
    invoke-virtual {v2, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->o:Z

    const/16 v1, 0x1e

    .line 48
    invoke-virtual {v2, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->C:Z

    const/16 v1, 0x1d

    .line 49
    invoke-virtual {v2, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->С:Z

    const/4 v1, 0x3

    .line 50
    invoke-virtual {v2, v1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->O:Landroid/graphics/drawable/Drawable;

    const/16 v1, 0x10

    const/4 v3, 0x1

    .line 51
    invoke-virtual {v2, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->с:Z

    .line 52
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    move v3, v6

    const/4 v1, 0x1

    move-object v6, v4

    const/4 v4, 0x1

    move-object v1, v8

    move-object v8, v5

    move-object v5, v1

    move-object/from16 v1, p1

    move v2, v7

    move-object v7, v9

    move-object v9, v10

    move-object v10, v12

    move-object v12, v14

    const/4 v14, 0x1

    .line 53
    invoke-virtual/range {v0 .. v13}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->Х(Landroid/content/Context;ZZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Lׅ/dw1;

    move-result-object v1

    .line 54
    invoke-virtual {v15, v1}, Lׅ/n71;->Х(Ljava/lang/CharSequence;)V

    .line 55
    invoke-static {v0, v14}, Lׅ/qf0;->H(Landroid/preference/Preference;Z)V

    const/16 v1, 0xff

    .line 56
    iput v1, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->f:I

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const/4 p3, 0x0

    .line 57
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    return-void
.end method

.method public static A(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IZ)Ljava/lang/CharSequence;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v2, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v2, 0x1

    .line 15
    :goto_1
    if-nez p2, :cond_3

    .line 16
    .line 17
    if-eqz v2, :cond_3

    .line 18
    .line 19
    if-eqz p3, :cond_2

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_2
    return-object p0

    .line 23
    :cond_3
    :goto_2
    new-instance v3, Lׅ/dw1;

    .line 24
    .line 25
    invoke-direct {v3}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    if-nez v2, :cond_4

    .line 29
    .line 30
    invoke-virtual {v3, p1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    :cond_4
    invoke-virtual {v3, p0}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    if-eqz p3, :cond_5

    .line 37
    .line 38
    invoke-static {p0}, Lkotlin/text/StringsKt;->y(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-nez p0, :cond_5

    .line 43
    .line 44
    const/16 p0, 0x2e

    .line 45
    .line 46
    invoke-virtual {v3, p0}, Lׅ/dw1;->В(C)V

    .line 47
    .line 48
    .line 49
    :cond_5
    if-eq p2, v0, :cond_8

    .line 50
    .line 51
    const/4 p0, 0x2

    .line 52
    if-eq p2, p0, :cond_6

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_6
    invoke-virtual {v3}, Landroid/text/SpannableStringBuilder;->length()I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-nez p0, :cond_7

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_7
    invoke-virtual {v3, v1}, Landroid/text/SpannableStringBuilder;->charAt(I)C

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    invoke-static {p0}, Ljava/lang/Character;->toLowerCase(C)C

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    invoke-static {p0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {v3, v1, v0, p0}, Landroid/text/SpannableStringBuilder;->replace(IILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 75
    .line 76
    .line 77
    return-object v3

    .line 78
    :cond_8
    invoke-virtual {v3}, Landroid/text/SpannableStringBuilder;->length()I

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    if-nez p0, :cond_9

    .line 83
    .line 84
    :goto_3
    return-object v3

    .line 85
    :cond_9
    invoke-virtual {v3, v1}, Landroid/text/SpannableStringBuilder;->charAt(I)C

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    invoke-static {p0}, Ljava/lang/Character;->toUpperCase(C)C

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    invoke-static {p0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {v3, v1, v0, p0}, Landroid/text/SpannableStringBuilder;->replace(IILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 98
    .line 99
    .line 100
    return-object v3
.end method

.method public static synthetic setLines$default(Lcom/maxmpz/audioplayer/preference/RawTextPreference;ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Object;)V
    .locals 1

    .line 1
    if-nez p12, :cond_7

    .line 2
    .line 3
    and-int/lit8 p12, p11, 0x8

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p12, :cond_0

    .line 7
    .line 8
    move-object p4, v0

    .line 9
    :cond_0
    and-int/lit8 p12, p11, 0x10

    .line 10
    .line 11
    if-eqz p12, :cond_1

    .line 12
    .line 13
    move-object p5, v0

    .line 14
    :cond_1
    and-int/lit8 p12, p11, 0x20

    .line 15
    .line 16
    if-eqz p12, :cond_2

    .line 17
    .line 18
    move-object p6, v0

    .line 19
    :cond_2
    and-int/lit8 p12, p11, 0x40

    .line 20
    .line 21
    if-eqz p12, :cond_3

    .line 22
    .line 23
    move-object p7, v0

    .line 24
    :cond_3
    and-int/lit16 p12, p11, 0x80

    .line 25
    .line 26
    if-eqz p12, :cond_4

    .line 27
    .line 28
    move-object p8, v0

    .line 29
    :cond_4
    and-int/lit16 p12, p11, 0x100

    .line 30
    .line 31
    if-eqz p12, :cond_5

    .line 32
    .line 33
    move-object p9, v0

    .line 34
    :cond_5
    and-int/lit16 p11, p11, 0x200

    .line 35
    .line 36
    if-eqz p11, :cond_6

    .line 37
    .line 38
    move-object p10, v0

    .line 39
    :cond_6
    invoke-virtual/range {p0 .. p10}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setLines(ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_7
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 44
    .line 45
    const-string p1, "Super calls with default arguments not supported in this target, function: setLines"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0
.end method


# virtual methods
.method public animateAppearanceOnceOnBind()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/d71;->animateAppearanceOnceOnBind()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public animateRemoval(Lkotlin/jvm/functions/Function0;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1, v1, p1}, Lׅ/d71;->В(IZLkotlin/jvm/functions/Function0;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public animateResizeToInitialHeight(Lkotlin/jvm/functions/Function0;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    iget v1, v0, Lׅ/d71;->H:I

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v0, v1, v2, p1}, Lׅ/d71;->В(IZLkotlin/jvm/functions/Function0;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public animateSizeChangeOnBind()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/d71;->animateSizeChangeOnBind()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public calcThrottleTimeDelayMs(I)J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/d71;->B(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public cancelAllAnims()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Lׅ/d71;->A:I

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    iput-boolean v2, v0, Lׅ/d71;->P:Z

    .line 8
    .line 9
    iget-object v2, v0, Lׅ/d71;->X:Lׅ/e5;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v2}, Lׅ/e5;->H()Lׅ/e5;

    .line 14
    .line 15
    .line 16
    :cond_0
    iput v1, v0, Lׅ/d71;->x:I

    .line 17
    .line 18
    return-void
.end method

.method public cancelNextAnimateOnBind()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Lׅ/d71;->A:I

    .line 5
    .line 6
    return-void
.end method

.method public final getApplyIconTint()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->с:Z

    .line 2
    .line 3
    return v0
.end method

.method public final getBackground()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->O:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/hw1;->В(Lׅ/gv;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final getIconAlignedHorCenter()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->p:Z

    .line 2
    .line 3
    return v0
.end method

.method public final getIconAlignedTop()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->р:I

    .line 2
    .line 3
    return v0
.end method

.method public final getIconAlpha()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public final getIconTint()Landroid/content/res/ColorStateList;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->c:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->с:Z

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const v1, 0x1010038

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    .line 25
    const/16 v3, 0x17

    .line 26
    .line 27
    if-lt v2, v3, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v2, v1, v0}, Landroid/content/res/Resources;->getColorStateList(ILandroid/content/res/Resources$Theme;)Landroid/content/res/ColorStateList;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-static {v0, v1}, Lׅ/t8;->А(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :goto_0
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->c:Landroid/content/res/ColorStateList;

    .line 47
    .line 48
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->c:Landroid/content/res/ColorStateList;

    .line 49
    .line 50
    return-object v0
.end method

.method public final getIndent()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->о:Z

    .line 2
    .line 3
    return v0
.end method

.method public final getKeepPaddings()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->О:Z

    .line 2
    .line 3
    return v0
.end method

.method public getLastBoundValidView()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/d71;->А()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getPreferenceHelper()Lׅ/n71;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->P:Lׅ/n71;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getReducedPad()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->С:Z

    .line 2
    .line 3
    return v0
.end method

.method public getSummary()Ljava/lang/CharSequence;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->P:Lׅ/n71;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lׅ/n71;->А(Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public final getSummaryLineSpacing()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public final getSummaryLineSpacingMultiplier()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->b:F

    .line 2
    .line 3
    return v0
.end method

.method public getTitle()Ljava/lang/CharSequence;
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/preference/Preference;->getTitle()Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->P:Lׅ/n71;

    .line 6
    .line 7
    iget v2, v1, Lׅ/n71;->C:I

    .line 8
    .line 9
    if-lez v2, :cond_0

    .line 10
    .line 11
    iget-object v1, v1, Lׅ/n71;->С:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v1, v0}, Lׅ/s21;->O(Ljava/lang/String;Ljava/lang/CharSequence;)Lׅ/dw1;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-super {p0}, Landroid/preference/Preference;->getTitle()Ljava/lang/CharSequence;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :cond_1
    return-object v0
.end method

.method public final getZeroBottomPad()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->C:Z

    .line 2
    .line 3
    return v0
.end method

.method public final getZeroTopPad()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->o:Z

    .line 2
    .line 3
    return v0
.end method

.method public isAimatingRemoval()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/d71;->р:Z

    .line 4
    .line 5
    return v0
.end method

.method public final notifyChanged()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-super {p0}, Landroid/preference/Preference;->notifyChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public notifyChanged2()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-super {p0}, Landroid/preference/Preference;->notifyChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public bridge synthetic onActivityResume()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStart()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStop()V
    .locals 0

    .line 1
    return-void
.end method

.method public onBindView(Landroid/view/View;)V
    .locals 13

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->с:Z

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->getIconTint()Landroid/content/res/ColorStateList;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->f:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 24
    .line 25
    .line 26
    :cond_1
    invoke-super {p0, p1}, Landroid/preference/Preference;->onBindView(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    const v0, 0x1020010

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    move-object v3, v0

    .line 37
    check-cast v3, Landroid/widget/TextView;

    .line 38
    .line 39
    const v0, 0x1020016

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    move-object v4, v0

    .line 47
    check-cast v4, Landroid/widget/TextView;

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->А()Z

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    const/16 v7, 0x10

    .line 54
    .line 55
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->P:Lׅ/n71;

    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    move-object v2, p1

    .line 59
    invoke-static/range {v1 .. v7}, Lׅ/n71;->A(Lׅ/n71;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;ZZI)Lׅ/m71;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->a:I

    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    const/4 v5, 0x1

    .line 67
    if-eqz v4, :cond_3

    .line 68
    .line 69
    and-int/lit8 v6, v0, 0x1

    .line 70
    .line 71
    if-nez v6, :cond_2

    .line 72
    .line 73
    const/4 v6, 0x1

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    const/4 v6, 0x0

    .line 76
    :goto_0
    invoke-virtual {v4, v6}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 77
    .line 78
    .line 79
    :cond_3
    invoke-virtual {v2, v1}, Landroid/view/View;->setMinimumHeight(I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    iget-object v6, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->O:Landroid/graphics/drawable/Drawable;

    .line 87
    .line 88
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    if-nez v4, :cond_4

    .line 93
    .line 94
    iget-object v4, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->O:Landroid/graphics/drawable/Drawable;

    .line 95
    .line 96
    invoke-virtual {v2, v4}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 97
    .line 98
    .line 99
    iget-object v4, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->O:Landroid/graphics/drawable/Drawable;

    .line 100
    .line 101
    if-eqz v4, :cond_4

    .line 102
    .line 103
    invoke-virtual {v2}, Landroid/view/View;->getPaddingStart()I

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    iput v4, p1, Lׅ/m71;->B:I

    .line 108
    .line 109
    :cond_4
    instance-of v4, v2, Landroid/widget/LinearLayout;

    .line 110
    .line 111
    const/16 v6, 0x10

    .line 112
    .line 113
    const/16 v7, 0x30

    .line 114
    .line 115
    if-eqz v4, :cond_6

    .line 116
    .line 117
    move-object v8, v2

    .line 118
    check-cast v8, Landroid/widget/LinearLayout;

    .line 119
    .line 120
    iget v9, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->р:I

    .line 121
    .line 122
    if-eqz v9, :cond_5

    .line 123
    .line 124
    const/16 v9, 0x30

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_5
    const/16 v9, 0x10

    .line 128
    .line 129
    :goto_1
    invoke-virtual {v8, v9}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 130
    .line 131
    .line 132
    :cond_6
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->А()Z

    .line 133
    .line 134
    .line 135
    move-result v8

    .line 136
    const/4 v9, 0x0

    .line 137
    if-nez v8, :cond_8

    .line 138
    .line 139
    instance-of v8, v2, Landroid/view/ViewGroup;

    .line 140
    .line 141
    if-eqz v8, :cond_7

    .line 142
    .line 143
    move-object v8, v2

    .line 144
    check-cast v8, Landroid/view/ViewGroup;

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_7
    move-object v8, v9

    .line 148
    :goto_2
    if-eqz v8, :cond_a

    .line 149
    .line 150
    const/high16 v10, 0x20000

    .line 151
    .line 152
    invoke-virtual {v8, v10}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 153
    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_8
    instance-of v8, v2, Landroid/view/ViewGroup;

    .line 157
    .line 158
    if-eqz v8, :cond_9

    .line 159
    .line 160
    move-object v8, v2

    .line 161
    check-cast v8, Landroid/view/ViewGroup;

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_9
    move-object v8, v9

    .line 165
    :goto_3
    if-eqz v8, :cond_a

    .line 166
    .line 167
    const/high16 v10, 0x60000

    .line 168
    .line 169
    invoke-virtual {v8, v10}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 170
    .line 171
    .line 172
    :cond_a
    :goto_4
    if-eqz v3, :cond_d

    .line 173
    .line 174
    and-int/2addr v0, v5

    .line 175
    if-nez v0, :cond_b

    .line 176
    .line 177
    const/4 v0, 0x1

    .line 178
    goto :goto_5

    .line 179
    :cond_b
    const/4 v0, 0x0

    .line 180
    :goto_5
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 181
    .line 182
    .line 183
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->Р:I

    .line 184
    .line 185
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setGravity(I)V

    .line 186
    .line 187
    .line 188
    const v0, 0x7fffffff

    .line 189
    .line 190
    .line 191
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->А()Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    if-nez v0, :cond_c

    .line 199
    .line 200
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 205
    .line 206
    .line 207
    :cond_c
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->d:I

    .line 208
    .line 209
    int-to-float v0, v0

    .line 210
    iget v8, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->b:F

    .line 211
    .line 212
    invoke-virtual {v3, v0, v8}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 213
    .line 214
    .line 215
    :cond_d
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 216
    .line 217
    const/16 v3, 0x18

    .line 218
    .line 219
    if-lt v0, v3, :cond_e

    .line 220
    .line 221
    const v8, 0x102003e

    .line 222
    .line 223
    .line 224
    invoke-virtual {v2, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    check-cast v8, Landroid/widget/LinearLayout;

    .line 229
    .line 230
    goto :goto_6

    .line 231
    :cond_e
    move-object v8, v9

    .line 232
    :goto_6
    if-eqz v8, :cond_f

    .line 233
    .line 234
    move-object v10, v8

    .line 235
    goto :goto_7

    .line 236
    :cond_f
    move-object v10, v2

    .line 237
    :goto_7
    const v11, 0x1020006

    .line 238
    .line 239
    .line 240
    invoke-virtual {v10, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 241
    .line 242
    .line 243
    move-result-object v10

    .line 244
    check-cast v10, Landroid/widget/ImageView;

    .line 245
    .line 246
    if-nez v8, :cond_10

    .line 247
    .line 248
    if-eqz v10, :cond_10

    .line 249
    .line 250
    invoke-virtual {v10}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 251
    .line 252
    .line 253
    move-result-object v11

    .line 254
    instance-of v12, v11, Landroid/widget/LinearLayout;

    .line 255
    .line 256
    if-eqz v12, :cond_10

    .line 257
    .line 258
    invoke-virtual {v11, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v12

    .line 262
    if-nez v12, :cond_10

    .line 263
    .line 264
    move-object v8, v11

    .line 265
    check-cast v8, Landroid/widget/LinearLayout;

    .line 266
    .line 267
    :cond_10
    iget-boolean v11, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->p:Z

    .line 268
    .line 269
    if-eqz v11, :cond_11

    .line 270
    .line 271
    const/4 v11, 0x1

    .line 272
    goto :goto_8

    .line 273
    :cond_11
    const v11, 0x800003

    .line 274
    .line 275
    .line 276
    :goto_8
    iget v12, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->р:I

    .line 277
    .line 278
    if-eqz v12, :cond_12

    .line 279
    .line 280
    or-int/lit8 v6, v11, 0x30

    .line 281
    .line 282
    goto :goto_9

    .line 283
    :cond_12
    or-int/2addr v6, v11

    .line 284
    :goto_9
    const/4 v7, 0x0

    .line 285
    if-eqz v12, :cond_16

    .line 286
    .line 287
    if-eq v12, v5, :cond_14

    .line 288
    .line 289
    const/4 v11, 0x2

    .line 290
    if-eq v12, v11, :cond_13

    .line 291
    .line 292
    goto :goto_a

    .line 293
    :cond_13
    const/high16 v7, 0x41000000    # 8.0f

    .line 294
    .line 295
    goto :goto_a

    .line 296
    :cond_14
    const/16 v7, 0x1b

    .line 297
    .line 298
    if-lt v0, v7, :cond_15

    .line 299
    .line 300
    const/high16 v7, 0x41a00000    # 20.0f

    .line 301
    .line 302
    goto :goto_a

    .line 303
    :cond_15
    const/high16 v7, 0x41800000    # 16.0f

    .line 304
    .line 305
    :cond_16
    :goto_a
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 306
    .line 307
    .line 308
    move-result-object v11

    .line 309
    invoke-virtual {v11}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 310
    .line 311
    .line 312
    move-result-object v11

    .line 313
    iget v11, v11, Landroid/util/DisplayMetrics;->density:F

    .line 314
    .line 315
    mul-float v11, v11, v7

    .line 316
    .line 317
    const/high16 v7, 0x3f000000    # 0.5f

    .line 318
    .line 319
    add-float/2addr v11, v7

    .line 320
    float-to-int v7, v11

    .line 321
    if-eqz v8, :cond_17

    .line 322
    .line 323
    invoke-virtual {v8, v6}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v8, v1, v7, v1, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 327
    .line 328
    .line 329
    if-ge v0, v3, :cond_1a

    .line 330
    .line 331
    invoke-virtual {v10}, Landroid/view/View;->getVisibility()I

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    invoke-virtual {v8, v0}, Landroid/view/View;->setVisibility(I)V

    .line 336
    .line 337
    .line 338
    goto :goto_c

    .line 339
    :cond_17
    if-eqz v10, :cond_18

    .line 340
    .line 341
    invoke-virtual {v10}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    goto :goto_b

    .line 346
    :cond_18
    move-object v0, v9

    .line 347
    :goto_b
    instance-of v3, v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 348
    .line 349
    if-eqz v3, :cond_19

    .line 350
    .line 351
    move-object v9, v0

    .line 352
    check-cast v9, Landroid/widget/LinearLayout$LayoutParams;

    .line 353
    .line 354
    :cond_19
    if-eqz v9, :cond_1a

    .line 355
    .line 356
    iput v7, v9, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 357
    .line 358
    iput v6, v9, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 359
    .line 360
    :cond_1a
    :goto_c
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->О:Z

    .line 361
    .line 362
    if-nez v0, :cond_22

    .line 363
    .line 364
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->о:Z

    .line 365
    .line 366
    if-eqz v0, :cond_1b

    .line 367
    .line 368
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    const v3, 0x7f01062f

    .line 373
    .line 374
    .line 375
    invoke-static {v0, v3}, Lcom/maxmpz/utils/AUtils;->z(Landroid/content/Context;I)I

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    goto :goto_d

    .line 380
    :cond_1b
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->O:Landroid/graphics/drawable/Drawable;

    .line 381
    .line 382
    if-eqz v0, :cond_1c

    .line 383
    .line 384
    iget v0, p1, Lׅ/m71;->B:I

    .line 385
    .line 386
    goto :goto_d

    .line 387
    :cond_1c
    iget v0, p1, Lׅ/m71;->В:I

    .line 388
    .line 389
    :goto_d
    iget v3, p1, Lׅ/m71;->А:I

    .line 390
    .line 391
    iget p1, p1, Lׅ/m71;->A:I

    .line 392
    .line 393
    iget-boolean v6, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->o:Z

    .line 394
    .line 395
    if-eqz v6, :cond_1d

    .line 396
    .line 397
    const/4 v3, 0x0

    .line 398
    goto :goto_e

    .line 399
    :cond_1d
    iget-boolean v6, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->С:Z

    .line 400
    .line 401
    if-eqz v6, :cond_1e

    .line 402
    .line 403
    div-int/lit8 v3, v3, 0x2

    .line 404
    .line 405
    :cond_1e
    :goto_e
    iget-boolean v6, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->C:Z

    .line 406
    .line 407
    if-eqz v6, :cond_1f

    .line 408
    .line 409
    goto :goto_f

    .line 410
    :cond_1f
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->С:Z

    .line 411
    .line 412
    if-eqz v1, :cond_20

    .line 413
    .line 414
    div-int/lit8 v1, p1, 0x2

    .line 415
    .line 416
    goto :goto_f

    .line 417
    :cond_20
    move v1, p1

    .line 418
    :goto_f
    if-eqz v4, :cond_21

    .line 419
    .line 420
    move-object p1, v2

    .line 421
    check-cast p1, Landroid/widget/LinearLayout;

    .line 422
    .line 423
    invoke-virtual {p1, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 424
    .line 425
    .line 426
    move-result-object p1

    .line 427
    instance-of v4, p1, Landroid/widget/RelativeLayout;

    .line 428
    .line 429
    if-eqz v4, :cond_21

    .line 430
    .line 431
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 432
    .line 433
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 434
    .line 435
    .line 436
    move-result v4

    .line 437
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 438
    .line 439
    .line 440
    move-result v5

    .line 441
    invoke-virtual {p1, v4, v3, v5, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 442
    .line 443
    .line 444
    :cond_21
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    .line 445
    .line 446
    .line 447
    move-result p1

    .line 448
    invoke-virtual {v2}, Landroid/view/View;->getPaddingEnd()I

    .line 449
    .line 450
    .line 451
    move-result v1

    .line 452
    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    .line 453
    .line 454
    .line 455
    move-result v3

    .line 456
    invoke-virtual {v2, v0, p1, v1, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 457
    .line 458
    .line 459
    goto :goto_11

    .line 460
    :cond_22
    iget v0, p1, Lׅ/m71;->А:I

    .line 461
    .line 462
    iget v1, p1, Lׅ/m71;->A:I

    .line 463
    .line 464
    if-eqz v4, :cond_23

    .line 465
    .line 466
    move-object v3, v2

    .line 467
    check-cast v3, Landroid/widget/LinearLayout;

    .line 468
    .line 469
    invoke-virtual {v3, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 470
    .line 471
    .line 472
    move-result-object v3

    .line 473
    instance-of v4, v3, Landroid/widget/RelativeLayout;

    .line 474
    .line 475
    if-eqz v4, :cond_23

    .line 476
    .line 477
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 478
    .line 479
    invoke-virtual {v3}, Landroid/view/View;->getPaddingLeft()I

    .line 480
    .line 481
    .line 482
    move-result v4

    .line 483
    invoke-virtual {v3}, Landroid/view/View;->getPaddingRight()I

    .line 484
    .line 485
    .line 486
    move-result v5

    .line 487
    invoke-virtual {v3, v4, v0, v5, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 488
    .line 489
    .line 490
    :cond_23
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->O:Landroid/graphics/drawable/Drawable;

    .line 491
    .line 492
    if-eqz v0, :cond_24

    .line 493
    .line 494
    iget p1, p1, Lׅ/m71;->B:I

    .line 495
    .line 496
    goto :goto_10

    .line 497
    :cond_24
    iget p1, p1, Lׅ/m71;->В:I

    .line 498
    .line 499
    :goto_10
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    .line 500
    .line 501
    .line 502
    move-result v0

    .line 503
    invoke-virtual {v2}, Landroid/view/View;->getPaddingEnd()I

    .line 504
    .line 505
    .line 506
    move-result v1

    .line 507
    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    .line 508
    .line 509
    .line 510
    move-result v3

    .line 511
    invoke-virtual {v2, p1, v0, v1, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 512
    .line 513
    .line 514
    :goto_11
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->onBindViewAnimHelper(Landroid/view/View;)V

    .line 515
    .line 516
    .line 517
    return-void
.end method

.method public onBindViewAnimHelper(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/d71;->х(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClick()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->A:Lׅ/ls0;

    invoke-virtual {v0}, Lׅ/ls0;->D()V

    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->onClick()V

    return-void
.end method

.method public onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->P:Lׅ/n71;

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

.method public final setApplyIconTint(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->с:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->O:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-void
.end method

.method public setIcon(I)V
    .locals 0

    .line 1
    :try_start_0
    invoke-super {p0, p1}, Landroid/preference/Preference;->setIcon(I)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    const/4 p1, 0x0

    .line 2
    invoke-super {p0, p1}, Landroid/preference/Preference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setIcon(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 3
    invoke-virtual {p0}, Landroid/preference/Preference;->getIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    const/4 v2, 0x0

    if-lt v0, v1, :cond_0

    goto :goto_2

    .line 5
    :cond_0
    sget-object v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->g:Ljava/lang/Object;

    if-nez v0, :cond_1

    .line 6
    :try_start_0
    const-class v0, Landroid/preference/Preference;

    const-string v1, "mIconResId"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 8
    sput-object v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->g:Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    .line 9
    :cond_1
    instance-of v1, v0, Ljava/lang/reflect/Field;

    if-nez v1, :cond_2

    goto :goto_2

    .line 10
    :cond_2
    :goto_0
    check-cast v0, Ljava/lang/reflect/Field;

    invoke-virtual {v0, p0, v2}, Ljava/lang/reflect/Field;->setInt(Ljava/lang/Object;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    .line 11
    :goto_1
    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    sput-object v1, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->g:Ljava/lang/Object;

    .line 12
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    const-string v3, "RawTextPreference"

    invoke-static {v3, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 13
    :goto_2
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 14
    :cond_3
    :goto_3
    invoke-super {p0, p1}, Landroid/preference/Preference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public final setIconAlignedHorCenter(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->p:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setIconAlignedTop(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->р:I

    .line 2
    .line 3
    return-void
.end method

.method public final setIconAlpha(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->f:I

    .line 2
    .line 3
    return-void
.end method

.method public final setIconTint(Landroid/content/res/ColorStateList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->c:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->с:Z

    .line 5
    .line 6
    return-void
.end method

.method public final setIndent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->о:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setKeepPaddings(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->О:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setLines(ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V
    .locals 14

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v13, 0x0

    .line 7
    move-object v0, p0

    .line 8
    move v2, p1

    .line 9
    move/from16 v3, p2

    .line 10
    .line 11
    move-object/from16 v5, p3

    .line 12
    .line 13
    move-object/from16 v6, p4

    .line 14
    .line 15
    move-object/from16 v7, p5

    .line 16
    .line 17
    move-object/from16 v8, p6

    .line 18
    .line 19
    move-object/from16 v9, p7

    .line 20
    .line 21
    move-object/from16 v10, p8

    .line 22
    .line 23
    move-object/from16 v11, p9

    .line 24
    .line 25
    move-object/from16 v12, p10

    .line 26
    .line 27
    invoke-virtual/range {v0 .. v13}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->Х(Landroid/content/Context;ZZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Lׅ/dw1;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public setPrefForAnimHelper(Lcom/maxmpz/audioplayer/preference/PrefBase;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->H:Lׅ/d71;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/d71;->B:Lcom/maxmpz/audioplayer/preference/PrefBase;

    .line 4
    .line 5
    return-void
.end method

.method public final setReducedPad(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->С:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSummary(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->P:Lׅ/n71;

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

.method public final setSummaryDirect(Ljava/lang/CharSequence;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->getSummary()Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->getLastBoundValidView()Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    const v3, 0x1020010

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/widget/TextView;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->e:Z

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->e:Z

    .line 37
    .line 38
    iget-object v2, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->P:Lׅ/n71;

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->getSummary()Ljava/lang/CharSequence;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v2, v3}, Lׅ/n71;->Х(Ljava/lang/CharSequence;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    return v1

    .line 51
    :cond_1
    return v2
.end method

.method public final setSummaryLineSpacing(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->d:I

    .line 2
    .line 3
    return-void
.end method

.method public final setSummaryLineSpacingMultiplier(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->b:F

    .line 2
    .line 3
    return-void
.end method

.method public final setZeroBottomPad(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->C:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setZeroTopPad(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->o:Z

    .line 2
    .line 3
    return-void
.end method

.method public А()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->getOnPreferenceClickListener()Landroid/preference/Preference$OnPreferenceClickListener;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_3

    .line 7
    .line 8
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->A:Lׅ/ls0;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Ljava/lang/String;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 27
    :goto_1
    if-nez v0, :cond_2

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_2
    return v2

    .line 31
    :cond_3
    :goto_2
    return v1
.end method

.method public final Х(Landroid/content/Context;ZZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Lׅ/dw1;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    move-object/from16 v3, p6

    .line 8
    .line 9
    move-object/from16 v4, p7

    .line 10
    .line 11
    move-object/from16 v5, p8

    .line 12
    .line 13
    move-object/from16 v6, p9

    .line 14
    .line 15
    move-object/from16 v7, p10

    .line 16
    .line 17
    move-object/from16 v8, p11

    .line 18
    .line 19
    move-object/from16 v9, p12

    .line 20
    .line 21
    move-object/from16 v10, p13

    .line 22
    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    const-string v11, "\n"

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const-string v11, "\n\n"

    .line 29
    .line 30
    :goto_0
    new-instance v12, Lׅ/dw1;

    .line 31
    .line 32
    invoke-direct {v12}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const/4 v13, 0x1

    .line 36
    if-eqz p4, :cond_2

    .line 37
    .line 38
    invoke-super {v0}, Landroid/preference/Preference;->getSummary()Ljava/lang/CharSequence;

    .line 39
    .line 40
    .line 41
    move-result-object v14

    .line 42
    if-eqz v14, :cond_2

    .line 43
    .line 44
    invoke-interface {v14}, Ljava/lang/CharSequence;->length()I

    .line 45
    .line 46
    .line 47
    move-result v15

    .line 48
    if-nez v15, :cond_1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    invoke-virtual {v0, v14}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->х(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 52
    .line 53
    .line 54
    move-result-object v14

    .line 55
    invoke-virtual {v12, v14}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 56
    .line 57
    .line 58
    const/4 v14, 0x1

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    :goto_1
    const/4 v14, 0x0

    .line 61
    :goto_2
    if-eqz v2, :cond_5

    .line 62
    .line 63
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 64
    .line 65
    .line 66
    move-result v15

    .line 67
    if-nez v15, :cond_3

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_3
    if-eqz v14, :cond_4

    .line 71
    .line 72
    invoke-virtual {v12, v11}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    :cond_4
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->х(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v12, v2}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    const/4 v14, 0x1

    .line 83
    :cond_5
    :goto_3
    const v2, 0x7f0e0168

    .line 84
    .line 85
    .line 86
    if-eqz v3, :cond_8

    .line 87
    .line 88
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 89
    .line 90
    .line 91
    move-result v15

    .line 92
    if-nez v15, :cond_6

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_6
    if-eqz v14, :cond_7

    .line 96
    .line 97
    invoke-virtual {v12, v11, v1, v2}, Lׅ/dw1;->A(Ljava/lang/CharSequence;Landroid/content/Context;I)V

    .line 98
    .line 99
    .line 100
    :cond_7
    invoke-virtual {v0, v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->х(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v12, v3, v1, v2}, Lׅ/dw1;->A(Ljava/lang/CharSequence;Landroid/content/Context;I)V

    .line 105
    .line 106
    .line 107
    const/4 v14, 0x1

    .line 108
    :cond_8
    :goto_4
    if-eqz v4, :cond_b

    .line 109
    .line 110
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    if-nez v3, :cond_9

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_9
    if-eqz v14, :cond_a

    .line 118
    .line 119
    invoke-virtual {v12, v11}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 120
    .line 121
    .line 122
    if-eqz p3, :cond_a

    .line 123
    .line 124
    invoke-virtual {v12, v11}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 125
    .line 126
    .line 127
    :cond_a
    invoke-virtual {v0, v4}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->х(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    invoke-virtual {v12, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 132
    .line 133
    .line 134
    const/4 v14, 0x1

    .line 135
    :cond_b
    :goto_5
    if-eqz v5, :cond_e

    .line 136
    .line 137
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-nez v3, :cond_c

    .line 142
    .line 143
    goto :goto_6

    .line 144
    :cond_c
    if-eqz v14, :cond_d

    .line 145
    .line 146
    invoke-virtual {v12, v11, v1, v2}, Lׅ/dw1;->A(Ljava/lang/CharSequence;Landroid/content/Context;I)V

    .line 147
    .line 148
    .line 149
    :cond_d
    invoke-virtual {v0, v5}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->х(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    invoke-virtual {v12, v3, v1, v2}, Lׅ/dw1;->A(Ljava/lang/CharSequence;Landroid/content/Context;I)V

    .line 154
    .line 155
    .line 156
    const/4 v14, 0x1

    .line 157
    :cond_e
    :goto_6
    if-eqz v6, :cond_11

    .line 158
    .line 159
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    if-nez v3, :cond_f

    .line 164
    .line 165
    goto :goto_7

    .line 166
    :cond_f
    if-eqz v14, :cond_10

    .line 167
    .line 168
    invoke-virtual {v12, v11}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 169
    .line 170
    .line 171
    if-eqz p3, :cond_10

    .line 172
    .line 173
    invoke-virtual {v12, v11}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 174
    .line 175
    .line 176
    :cond_10
    invoke-virtual {v0, v6}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->х(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    invoke-virtual {v12, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 181
    .line 182
    .line 183
    const/4 v14, 0x1

    .line 184
    :cond_11
    :goto_7
    if-eqz v7, :cond_14

    .line 185
    .line 186
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    .line 187
    .line 188
    .line 189
    move-result v3

    .line 190
    if-nez v3, :cond_12

    .line 191
    .line 192
    goto :goto_8

    .line 193
    :cond_12
    if-eqz v14, :cond_13

    .line 194
    .line 195
    invoke-virtual {v12, v11, v1, v2}, Lׅ/dw1;->A(Ljava/lang/CharSequence;Landroid/content/Context;I)V

    .line 196
    .line 197
    .line 198
    :cond_13
    invoke-virtual {v0, v7}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->х(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    invoke-virtual {v12, v3, v1, v2}, Lׅ/dw1;->A(Ljava/lang/CharSequence;Landroid/content/Context;I)V

    .line 203
    .line 204
    .line 205
    const/4 v14, 0x1

    .line 206
    :cond_14
    :goto_8
    if-eqz v8, :cond_17

    .line 207
    .line 208
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    .line 209
    .line 210
    .line 211
    move-result v3

    .line 212
    if-nez v3, :cond_15

    .line 213
    .line 214
    goto :goto_9

    .line 215
    :cond_15
    if-eqz v14, :cond_16

    .line 216
    .line 217
    invoke-virtual {v12, v11}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 218
    .line 219
    .line 220
    if-eqz p3, :cond_16

    .line 221
    .line 222
    invoke-virtual {v12, v11}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 223
    .line 224
    .line 225
    :cond_16
    invoke-virtual {v0, v8}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->х(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    invoke-virtual {v12, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 230
    .line 231
    .line 232
    const/4 v14, 0x1

    .line 233
    :cond_17
    :goto_9
    if-eqz v9, :cond_1a

    .line 234
    .line 235
    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    .line 236
    .line 237
    .line 238
    move-result v3

    .line 239
    if-nez v3, :cond_18

    .line 240
    .line 241
    goto :goto_a

    .line 242
    :cond_18
    if-eqz v14, :cond_19

    .line 243
    .line 244
    invoke-virtual {v12, v11, v1, v2}, Lׅ/dw1;->A(Ljava/lang/CharSequence;Landroid/content/Context;I)V

    .line 245
    .line 246
    .line 247
    :cond_19
    invoke-virtual {v0, v9}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->х(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    if-eqz v3, :cond_1b

    .line 252
    .line 253
    invoke-static {v1, v2}, Lcom/maxmpz/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    invoke-virtual {v12, v3, v2}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    goto :goto_b

    .line 261
    :cond_1a
    :goto_a
    move v13, v14

    .line 262
    :cond_1b
    :goto_b
    if-eqz v10, :cond_1e

    .line 263
    .line 264
    invoke-interface {v10}, Ljava/lang/CharSequence;->length()I

    .line 265
    .line 266
    .line 267
    move-result v2

    .line 268
    if-nez v2, :cond_1c

    .line 269
    .line 270
    goto :goto_c

    .line 271
    :cond_1c
    if-eqz v13, :cond_1d

    .line 272
    .line 273
    invoke-virtual {v12, v11}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 274
    .line 275
    .line 276
    :cond_1d
    invoke-static {v1}, Lׅ/qf0;->Х(Landroid/content/Context;)Lׅ/jz1;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    invoke-virtual {v12, v10, v1}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    :cond_1e
    :goto_c
    return-object v12
.end method

.method public final х(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    instance-of v0, p1, Landroid/text/Spannable;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->А(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->P:Lׅ/n71;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1, p1}, Lׅ/n71;->В(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-object v0

    .line 22
    :cond_1
    :goto_0
    return-object p1
.end method
