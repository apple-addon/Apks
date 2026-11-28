.class public final Lׅ/hb0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lorg/xml/sax/ContentHandler;


# static fields
.field public static K:Ljava/util/regex/Pattern;

.field public static final X:[F

.field public static x:Ljava/util/regex/Pattern;

.field public static y:Ljava/util/regex/Pattern;

.field public static К:Ljava/util/regex/Pattern;

.field public static у:Ljava/util/regex/Pattern;


# instance fields
.field public final A:I

.field public final B:Landroid/text/SpannableStringBuilder;

.field public final А:Lׅ/hc1;

.field public final В:Landroid/content/Context;

.field public Х:I

.field public final х:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/hb0;->X:[F

    .line 8
    .line 9
    new-instance v0, Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :array_0
    .array-data 4
        0x3fc00000    # 1.5f
        0x3fb33333    # 1.4f
        0x3fa66666    # 1.3f
        0x3f99999a    # 1.2f
        0x3f8ccccd    # 1.1f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lׅ/hc1;Lׅ/z21;ILandroid/text/SpannableStringBuilder;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x1

    .line 5
    new-array p2, p2, [I

    .line 6
    .line 7
    iput-object p2, p0, Lׅ/hb0;->х:[I

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/hb0;->В:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p6, p0, Lׅ/hb0;->B:Landroid/text/SpannableStringBuilder;

    .line 12
    .line 13
    iput-object p3, p0, Lׅ/hb0;->А:Lׅ/hc1;

    .line 14
    .line 15
    iput p5, p0, Lׅ/hb0;->A:I

    .line 16
    .line 17
    return-void
.end method

.method public static A(Landroid/text/Editable;)V
    .locals 5

    .line 1
    const-class v0, Lׅ/db0;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lׅ/hb0;->Х(Landroid/text/Spanned;Ljava/lang/Class;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/db0;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v3, Landroid/text/style/StrikethroughSpan;

    .line 14
    .line 15
    invoke-direct {v3}, Landroid/text/style/StrikethroughSpan;-><init>()V

    .line 16
    .line 17
    .line 18
    new-array v4, v2, [Ljava/lang/Object;

    .line 19
    .line 20
    aput-object v3, v4, v1

    .line 21
    .line 22
    invoke-static {p0, v0, v4}, Lׅ/hb0;->x(Landroid/text/Spannable;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    const-class v0, Lׅ/pa0;

    .line 26
    .line 27
    invoke-static {p0, v0}, Lׅ/hb0;->Х(Landroid/text/Spanned;Ljava/lang/Class;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lׅ/pa0;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    new-instance v3, Landroid/text/style/BackgroundColorSpan;

    .line 36
    .line 37
    iget v4, v0, Lׅ/pa0;->В:I

    .line 38
    .line 39
    invoke-direct {v3, v4}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    .line 40
    .line 41
    .line 42
    new-array v4, v2, [Ljava/lang/Object;

    .line 43
    .line 44
    aput-object v3, v4, v1

    .line 45
    .line 46
    invoke-static {p0, v0, v4}, Lׅ/hb0;->x(Landroid/text/Spannable;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    const-class v0, Lׅ/va0;

    .line 50
    .line 51
    invoke-static {p0, v0}, Lׅ/hb0;->Х(Landroid/text/Spanned;Ljava/lang/Class;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Lׅ/va0;

    .line 56
    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    new-instance v3, Landroid/text/style/ForegroundColorSpan;

    .line 60
    .line 61
    iget v4, v0, Lׅ/va0;->В:I

    .line 62
    .line 63
    invoke-direct {v3, v4}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 64
    .line 65
    .line 66
    new-array v4, v2, [Ljava/lang/Object;

    .line 67
    .line 68
    aput-object v3, v4, v1

    .line 69
    .line 70
    invoke-static {p0, v0, v4}, Lׅ/hb0;->x(Landroid/text/Spannable;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    const-class v0, Lׅ/na0;

    .line 74
    .line 75
    invoke-static {p0, v0}, Lׅ/hb0;->Х(Landroid/text/Spanned;Ljava/lang/Class;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Lׅ/na0;

    .line 80
    .line 81
    if-eqz v0, :cond_3

    .line 82
    .line 83
    new-instance v3, Landroid/text/style/AbsoluteSizeSpan;

    .line 84
    .line 85
    iget v4, v0, Lׅ/na0;->В:I

    .line 86
    .line 87
    invoke-direct {v3, v4}, Landroid/text/style/AbsoluteSizeSpan;-><init>(I)V

    .line 88
    .line 89
    .line 90
    new-array v4, v2, [Ljava/lang/Object;

    .line 91
    .line 92
    aput-object v3, v4, v1

    .line 93
    .line 94
    invoke-static {p0, v0, v4}, Lׅ/hb0;->x(Landroid/text/Spannable;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    const-class v0, Lׅ/bb0;

    .line 98
    .line 99
    invoke-static {p0, v0}, Lׅ/hb0;->Х(Landroid/text/Spanned;Ljava/lang/Class;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    check-cast v0, Lׅ/bb0;

    .line 104
    .line 105
    if-eqz v0, :cond_4

    .line 106
    .line 107
    new-instance v3, Landroid/text/style/RelativeSizeSpan;

    .line 108
    .line 109
    iget v4, v0, Lׅ/bb0;->В:F

    .line 110
    .line 111
    invoke-direct {v3, v4}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 112
    .line 113
    .line 114
    new-array v2, v2, [Ljava/lang/Object;

    .line 115
    .line 116
    aput-object v3, v2, v1

    .line 117
    .line 118
    invoke-static {p0, v0, v2}, Lׅ/hb0;->x(Landroid/text/Spannable;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    :cond_4
    return-void
.end method

.method public static B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-static {p0, p1}, Lׅ/hb0;->Х(Landroid/text/Spanned;Ljava/lang/Class;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    new-array v0, v0, [Ljava/lang/Object;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    aput-object p2, v0, v1

    .line 12
    .line 13
    invoke-static {p0, p1, v0}, Lׅ/hb0;->x(Landroid/text/Spannable;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public static varargs x(Landroid/text/Spannable;Ljava/lang/Object;[Ljava/lang/Object;)V
    .locals 5

    .line 1
    invoke-interface {p0, p1}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p0, p1}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eq v0, p1, :cond_0

    .line 13
    .line 14
    array-length v1, p2

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_0

    .line 17
    .line 18
    aget-object v3, p2, v2

    .line 19
    .line 20
    const/16 v4, 0x21

    .line 21
    .line 22
    invoke-interface {p0, v3, v0, p1, v4}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 23
    .line 24
    .line 25
    add-int/lit8 v2, v2, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method public static y(Landroid/text/Editable;Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x11

    .line 6
    .line 7
    invoke-interface {p0, p1, v0, v0, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static А(Landroid/text/Editable;)V
    .locals 4

    .line 1
    const-class v0, Lׅ/ab0;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lׅ/hb0;->Х(Landroid/text/Spanned;Ljava/lang/Class;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/ab0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget v1, v0, Lׅ/ab0;->В:I

    .line 12
    .line 13
    invoke-static {p0, v1}, Lׅ/hb0;->В(Landroid/text/Editable;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0, v0}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const-class v0, Lׅ/oa0;

    .line 20
    .line 21
    invoke-static {p0, v0}, Lׅ/hb0;->Х(Landroid/text/Spanned;Ljava/lang/Class;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lׅ/oa0;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    new-instance v1, Landroid/text/style/AlignmentSpan$Standard;

    .line 30
    .line 31
    iget-object v2, v0, Lׅ/oa0;->В:Landroid/text/Layout$Alignment;

    .line 32
    .line 33
    invoke-direct {v1, v2}, Landroid/text/style/AlignmentSpan$Standard;-><init>(Landroid/text/Layout$Alignment;)V

    .line 34
    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    new-array v2, v2, [Ljava/lang/Object;

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    aput-object v1, v2, v3

    .line 41
    .line 42
    invoke-static {p0, v0, v2}, Lׅ/hb0;->x(Landroid/text/Spannable;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public static В(Landroid/text/Editable;I)V
    .locals 4

    .line 1
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ltz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {p0, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/16 v3, 0xa

    .line 18
    .line 19
    if-ne v2, v3, :cond_1

    .line 20
    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    add-int/lit8 v0, v0, -0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    :goto_1
    if-ge v1, p1, :cond_2

    .line 27
    .line 28
    const-string v0, "\n"

    .line 29
    .line 30
    invoke-interface {p0, v0}, Landroid/text/Editable;->append(Ljava/lang/CharSequence;)Landroid/text/Editable;

    .line 31
    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    :goto_2
    return-void
.end method

.method public static Х(Landroid/text/Spanned;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-interface {p0, v0, v1, p1}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    array-length p1, p0

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0

    .line 15
    :cond_0
    array-length p1, p0

    .line 16
    add-int/lit8 p1, p1, -0x1

    .line 17
    .line 18
    aget-object p0, p0, p1

    .line 19
    .line 20
    return-object p0
.end method

.method public static у(Landroid/text/Editable;Lorg/xml/sax/Attributes;I)V
    .locals 2

    .line 1
    if-lez p2, :cond_0

    .line 2
    .line 3
    invoke-static {p0, p2}, Lׅ/hb0;->В(Landroid/text/Editable;I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lׅ/ab0;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput p2, v0, Lׅ/ab0;->В:I

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const/16 v1, 0x11

    .line 18
    .line 19
    invoke-interface {p0, v0, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const-string p2, ""

    .line 23
    .line 24
    const-string v0, "style"

    .line 25
    .line 26
    invoke-interface {p1, p2, v0}, Lorg/xml/sax/Attributes;->getValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_4

    .line 31
    .line 32
    sget-object p2, Lׅ/hb0;->x:Ljava/util/regex/Pattern;

    .line 33
    .line 34
    if-nez p2, :cond_1

    .line 35
    .line 36
    const-string p2, "(?:\\s+|\\A)text-align\\s*:\\s*(\\S*)\\b"

    .line 37
    .line 38
    invoke-static {p2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    sput-object p2, Lׅ/hb0;->x:Ljava/util/regex/Pattern;

    .line 43
    .line 44
    :cond_1
    sget-object p2, Lׅ/hb0;->x:Ljava/util/regex/Pattern;

    .line 45
    .line 46
    invoke-virtual {p2, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->find()Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-eqz p2, :cond_4

    .line 55
    .line 56
    const/4 p2, 0x1

    .line 57
    invoke-virtual {p1, p2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const-string p2, "start"

    .line 62
    .line 63
    invoke-virtual {p1, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-eqz p2, :cond_2

    .line 68
    .line 69
    new-instance p1, Lׅ/oa0;

    .line 70
    .line 71
    sget-object p2, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 72
    .line 73
    invoke-direct {p1, p2}, Lׅ/oa0;-><init>(Landroid/text/Layout$Alignment;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p0, p1}, Lׅ/hb0;->y(Landroid/text/Editable;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_2
    const-string p2, "center"

    .line 81
    .line 82
    invoke-virtual {p1, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    if-eqz p2, :cond_3

    .line 87
    .line 88
    new-instance p1, Lׅ/oa0;

    .line 89
    .line 90
    sget-object p2, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 91
    .line 92
    invoke-direct {p1, p2}, Lׅ/oa0;-><init>(Landroid/text/Layout$Alignment;)V

    .line 93
    .line 94
    .line 95
    invoke-static {p0, p1}, Lׅ/hb0;->y(Landroid/text/Editable;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_3
    const-string p2, "end"

    .line 100
    .line 101
    invoke-virtual {p1, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_4

    .line 106
    .line 107
    new-instance p1, Lׅ/oa0;

    .line 108
    .line 109
    sget-object p2, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 110
    .line 111
    invoke-direct {p1, p2}, Lׅ/oa0;-><init>(Landroid/text/Layout$Alignment;)V

    .line 112
    .line 113
    .line 114
    invoke-static {p0, p1}, Lׅ/hb0;->y(Landroid/text/Editable;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_4
    return-void
.end method


# virtual methods
.method public final X(I)I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/hb0;->A:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1

    .line 8
    :cond_0
    const/4 p1, 0x2

    .line 9
    return p1
.end method

.method public final characters([CII)V
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget-object v2, p0, Lׅ/hb0;->B:Landroid/text/SpannableStringBuilder;

    .line 8
    .line 9
    if-ge v1, p3, :cond_5

    .line 10
    .line 11
    add-int v3, v1, p2

    .line 12
    .line 13
    aget-char v3, p1, v3

    .line 14
    .line 15
    const/16 v4, 0xa

    .line 16
    .line 17
    const/16 v5, 0x20

    .line 18
    .line 19
    if-eq v3, v5, :cond_1

    .line 20
    .line 21
    if-ne v3, v4, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    goto :goto_3

    .line 28
    :cond_1
    :goto_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_3

    .line 33
    .line 34
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_2

    .line 39
    .line 40
    const/16 v2, 0xa

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    add-int/lit8 v3, v3, -0x1

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->charAt(I)C

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    add-int/lit8 v3, v3, -0x1

    .line 51
    .line 52
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->charAt(I)C

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    :goto_2
    if-eq v2, v5, :cond_4

    .line 57
    .line 58
    if-eq v2, v4, :cond_4

    .line 59
    .line 60
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    :cond_4
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_5
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final endDocument()V
    .locals 0

    .line 1
    return-void
.end method

.method public final endElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 11

    .line 1
    const-string p1, "br"

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object p3, p0, Lׅ/hb0;->B:Landroid/text/SpannableStringBuilder;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/16 p1, 0xa

    .line 12
    .line 13
    invoke-interface {p3, p1}, Landroid/text/Editable;->append(C)Landroid/text/Editable;

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const-string p1, "p"

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-static {p3}, Lׅ/hb0;->A(Landroid/text/Editable;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p3}, Lׅ/hb0;->А(Landroid/text/Editable;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    const-string p1, "ul"

    .line 33
    .line 34
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    const/4 v0, 0x1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    iget p1, p0, Lׅ/hb0;->Х:I

    .line 42
    .line 43
    sub-int/2addr p1, v0

    .line 44
    iput p1, p0, Lׅ/hb0;->Х:I

    .line 45
    .line 46
    invoke-static {p3}, Lׅ/hb0;->А(Landroid/text/Editable;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    const-string p1, "li"

    .line 51
    .line 52
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    iget-object v1, p0, Lׅ/hb0;->В:Landroid/content/Context;

    .line 57
    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    invoke-static {p3}, Lׅ/hb0;->A(Landroid/text/Editable;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p3}, Lׅ/hb0;->А(Landroid/text/Editable;)V

    .line 64
    .line 65
    .line 66
    new-instance p1, Lׅ/mu0;

    .line 67
    .line 68
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    .line 77
    .line 78
    iget v0, p0, Lׅ/hb0;->Х:I

    .line 79
    .line 80
    invoke-direct {p1, v0, p2}, Lׅ/mu0;-><init>(IF)V

    .line 81
    .line 82
    .line 83
    const-class p2, Lׅ/ta0;

    .line 84
    .line 85
    invoke-static {p3, p2, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_3
    const-string p1, "div"

    .line 90
    .line 91
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-eqz p1, :cond_4

    .line 96
    .line 97
    invoke-static {p3}, Lׅ/hb0;->А(Landroid/text/Editable;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_4
    const-string p1, "span"

    .line 102
    .line 103
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-eqz p1, :cond_5

    .line 108
    .line 109
    invoke-static {p3}, Lׅ/hb0;->A(Landroid/text/Editable;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_5
    const-string p1, "strong"

    .line 114
    .line 115
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    const-class v2, Lׅ/sa0;

    .line 120
    .line 121
    if-eqz p1, :cond_6

    .line 122
    .line 123
    new-instance p1, Landroid/text/style/StyleSpan;

    .line 124
    .line 125
    invoke-direct {p1, v0}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 126
    .line 127
    .line 128
    invoke-static {p3, v2, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_6
    const-string p1, "b"

    .line 133
    .line 134
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    if-eqz p1, :cond_7

    .line 139
    .line 140
    new-instance p1, Landroid/text/style/StyleSpan;

    .line 141
    .line 142
    invoke-direct {p1, v0}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 143
    .line 144
    .line 145
    invoke-static {p3, v2, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_7
    const-string p1, "em"

    .line 150
    .line 151
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    const-class v2, Lׅ/ya0;

    .line 156
    .line 157
    const/4 v3, 0x2

    .line 158
    if-eqz p1, :cond_8

    .line 159
    .line 160
    new-instance p1, Landroid/text/style/StyleSpan;

    .line 161
    .line 162
    invoke-direct {p1, v3}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 163
    .line 164
    .line 165
    invoke-static {p3, v2, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :cond_8
    const-string p1, "cite"

    .line 170
    .line 171
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 172
    .line 173
    .line 174
    move-result p1

    .line 175
    if-eqz p1, :cond_9

    .line 176
    .line 177
    new-instance p1, Landroid/text/style/StyleSpan;

    .line 178
    .line 179
    invoke-direct {p1, v3}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 180
    .line 181
    .line 182
    invoke-static {p3, v2, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :cond_9
    const-string p1, "dfn"

    .line 187
    .line 188
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    if-eqz p1, :cond_a

    .line 193
    .line 194
    new-instance p1, Landroid/text/style/StyleSpan;

    .line 195
    .line 196
    invoke-direct {p1, v3}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 197
    .line 198
    .line 199
    invoke-static {p3, v2, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    return-void

    .line 203
    :cond_a
    const-string p1, "i"

    .line 204
    .line 205
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    if-eqz p1, :cond_b

    .line 210
    .line 211
    new-instance p1, Landroid/text/style/StyleSpan;

    .line 212
    .line 213
    invoke-direct {p1, v3}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 214
    .line 215
    .line 216
    invoke-static {p3, v2, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    return-void

    .line 220
    :cond_b
    const-string p1, "big"

    .line 221
    .line 222
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    if-eqz p1, :cond_c

    .line 227
    .line 228
    new-instance p1, Landroid/text/style/RelativeSizeSpan;

    .line 229
    .line 230
    const/high16 p2, 0x3fa00000    # 1.25f

    .line 231
    .line 232
    invoke-direct {p1, p2}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 233
    .line 234
    .line 235
    const-class p2, Lׅ/qa0;

    .line 236
    .line 237
    invoke-static {p3, p2, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    return-void

    .line 241
    :cond_c
    const-string p1, "small"

    .line 242
    .line 243
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    if-eqz p1, :cond_d

    .line 248
    .line 249
    new-instance p1, Landroid/text/style/RelativeSizeSpan;

    .line 250
    .line 251
    const p2, 0x3f59999a    # 0.85f

    .line 252
    .line 253
    .line 254
    invoke-direct {p1, p2}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 255
    .line 256
    .line 257
    const-class p2, Lׅ/cb0;

    .line 258
    .line 259
    invoke-static {p3, p2, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    return-void

    .line 263
    :cond_d
    const-string p1, "font"

    .line 264
    .line 265
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 266
    .line 267
    .line 268
    move-result v2

    .line 269
    const/4 v8, 0x0

    .line 270
    if-eqz v2, :cond_12

    .line 271
    .line 272
    const-class p2, Lׅ/ua0;

    .line 273
    .line 274
    invoke-static {p3, p2}, Lׅ/hb0;->Х(Landroid/text/Spanned;Ljava/lang/Class;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object p2

    .line 278
    check-cast p2, Lׅ/ua0;

    .line 279
    .line 280
    if-eqz p2, :cond_11

    .line 281
    .line 282
    iget-object v9, p2, Lׅ/ua0;->В:Ljava/lang/String;

    .line 283
    .line 284
    const/4 v10, 0x0

    .line 285
    if-eqz v9, :cond_f

    .line 286
    .line 287
    const-string v2, "@font/"

    .line 288
    .line 289
    invoke-virtual {v9, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    if-eqz v2, :cond_f

    .line 294
    .line 295
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    const/4 v3, 0x6

    .line 300
    invoke-virtual {v9, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    const v4, 0x7f0d01f0

    .line 305
    .line 306
    .line 307
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getResourcePackageName(I)Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v4

    .line 311
    invoke-virtual {v2, v3, p1, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 312
    .line 313
    .line 314
    move-result v2

    .line 315
    if-eqz v2, :cond_f

    .line 316
    .line 317
    sget-object p1, Lׅ/uc1;->В:Ljava/lang/ThreadLocal;

    .line 318
    .line 319
    invoke-virtual {v1}, Landroid/content/Context;->isRestricted()Z

    .line 320
    .line 321
    .line 322
    move-result p1

    .line 323
    if-eqz p1, :cond_e

    .line 324
    .line 325
    goto :goto_0

    .line 326
    :cond_e
    new-instance v3, Landroid/util/TypedValue;

    .line 327
    .line 328
    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    .line 329
    .line 330
    .line 331
    const/4 v6, 0x0

    .line 332
    const/4 v7, 0x0

    .line 333
    const/4 v4, 0x0

    .line 334
    const/4 v5, 0x0

    .line 335
    invoke-static/range {v1 .. v7}, Lׅ/uc1;->B(Landroid/content/Context;ILandroid/util/TypedValue;ILׅ/pl2;ZZ)Landroid/graphics/Typeface;

    .line 336
    .line 337
    .line 338
    move-result-object p1

    .line 339
    goto :goto_1

    .line 340
    :cond_f
    :goto_0
    move-object p1, v10

    .line 341
    :goto_1
    if-eqz p1, :cond_10

    .line 342
    .line 343
    new-instance v1, Lcom/pixplicity/htmlcompat/ModifiedTypefaceSpan;

    .line 344
    .line 345
    invoke-direct {v1, v10}, Landroid/text/style/TypefaceSpan;-><init>(Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    iput-object p1, v1, Lcom/pixplicity/htmlcompat/ModifiedTypefaceSpan;->B:Landroid/graphics/Typeface;

    .line 349
    .line 350
    goto :goto_2

    .line 351
    :cond_10
    new-instance v1, Landroid/text/style/TypefaceSpan;

    .line 352
    .line 353
    invoke-direct {v1, v9}, Landroid/text/style/TypefaceSpan;-><init>(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    :goto_2
    new-array p1, v0, [Ljava/lang/Object;

    .line 357
    .line 358
    aput-object v1, p1, v8

    .line 359
    .line 360
    invoke-static {p3, p2, p1}, Lׅ/hb0;->x(Landroid/text/Spannable;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 361
    .line 362
    .line 363
    :cond_11
    const-class p1, Lׅ/va0;

    .line 364
    .line 365
    invoke-static {p3, p1}, Lׅ/hb0;->Х(Landroid/text/Spanned;Ljava/lang/Class;)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object p1

    .line 369
    check-cast p1, Lׅ/va0;

    .line 370
    .line 371
    if-eqz p1, :cond_1d

    .line 372
    .line 373
    new-instance p2, Landroid/text/style/ForegroundColorSpan;

    .line 374
    .line 375
    iget v1, p1, Lׅ/va0;->В:I

    .line 376
    .line 377
    invoke-direct {p2, v1}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 378
    .line 379
    .line 380
    new-array v0, v0, [Ljava/lang/Object;

    .line 381
    .line 382
    aput-object p2, v0, v8

    .line 383
    .line 384
    invoke-static {p3, p1, v0}, Lׅ/hb0;->x(Landroid/text/Spannable;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 385
    .line 386
    .line 387
    return-void

    .line 388
    :cond_12
    const-string p1, "blockquote"

    .line 389
    .line 390
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 391
    .line 392
    .line 393
    move-result p1

    .line 394
    if-eqz p1, :cond_13

    .line 395
    .line 396
    invoke-static {p3}, Lׅ/hb0;->А(Landroid/text/Editable;)V

    .line 397
    .line 398
    .line 399
    new-instance p1, Landroid/text/style/QuoteSpan;

    .line 400
    .line 401
    invoke-direct {p1}, Landroid/text/style/QuoteSpan;-><init>()V

    .line 402
    .line 403
    .line 404
    const-class p2, Lׅ/ra0;

    .line 405
    .line 406
    invoke-static {p3, p2, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 407
    .line 408
    .line 409
    return-void

    .line 410
    :cond_13
    const-string p1, "tt"

    .line 411
    .line 412
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 413
    .line 414
    .line 415
    move-result p1

    .line 416
    if-eqz p1, :cond_14

    .line 417
    .line 418
    new-instance p1, Landroid/text/style/TypefaceSpan;

    .line 419
    .line 420
    const-string p2, "monospace"

    .line 421
    .line 422
    invoke-direct {p1, p2}, Landroid/text/style/TypefaceSpan;-><init>(Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    const-class p2, Lׅ/za0;

    .line 426
    .line 427
    invoke-static {p3, p2, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 428
    .line 429
    .line 430
    return-void

    .line 431
    :cond_14
    const-string p1, "a"

    .line 432
    .line 433
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 434
    .line 435
    .line 436
    move-result p1

    .line 437
    if-eqz p1, :cond_15

    .line 438
    .line 439
    const-class p1, Lׅ/xa0;

    .line 440
    .line 441
    invoke-static {p3, p1}, Lׅ/hb0;->Х(Landroid/text/Spanned;Ljava/lang/Class;)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object p1

    .line 445
    check-cast p1, Lׅ/xa0;

    .line 446
    .line 447
    if-eqz p1, :cond_1d

    .line 448
    .line 449
    iget-object p2, p1, Lׅ/xa0;->В:Ljava/lang/String;

    .line 450
    .line 451
    if-eqz p2, :cond_1d

    .line 452
    .line 453
    new-instance v1, Lcom/pixplicity/htmlcompat/HtmlCompat$DefensiveURLSpan;

    .line 454
    .line 455
    invoke-direct {v1, p2}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    .line 456
    .line 457
    .line 458
    new-array p2, v0, [Ljava/lang/Object;

    .line 459
    .line 460
    aput-object v1, p2, v8

    .line 461
    .line 462
    invoke-static {p3, p1, p2}, Lׅ/hb0;->x(Landroid/text/Spannable;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 463
    .line 464
    .line 465
    return-void

    .line 466
    :cond_15
    const-string p1, "u"

    .line 467
    .line 468
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 469
    .line 470
    .line 471
    move-result p1

    .line 472
    if-eqz p1, :cond_16

    .line 473
    .line 474
    new-instance p1, Landroid/text/style/UnderlineSpan;

    .line 475
    .line 476
    invoke-direct {p1}, Landroid/text/style/UnderlineSpan;-><init>()V

    .line 477
    .line 478
    .line 479
    const-class p2, Lׅ/gb0;

    .line 480
    .line 481
    invoke-static {p3, p2, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 482
    .line 483
    .line 484
    return-void

    .line 485
    :cond_16
    const-string p1, "del"

    .line 486
    .line 487
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 488
    .line 489
    .line 490
    move-result p1

    .line 491
    const-class v1, Lׅ/db0;

    .line 492
    .line 493
    if-eqz p1, :cond_17

    .line 494
    .line 495
    new-instance p1, Landroid/text/style/StrikethroughSpan;

    .line 496
    .line 497
    invoke-direct {p1}, Landroid/text/style/StrikethroughSpan;-><init>()V

    .line 498
    .line 499
    .line 500
    invoke-static {p3, v1, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 501
    .line 502
    .line 503
    return-void

    .line 504
    :cond_17
    const-string p1, "s"

    .line 505
    .line 506
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 507
    .line 508
    .line 509
    move-result p1

    .line 510
    if-eqz p1, :cond_18

    .line 511
    .line 512
    new-instance p1, Landroid/text/style/StrikethroughSpan;

    .line 513
    .line 514
    invoke-direct {p1}, Landroid/text/style/StrikethroughSpan;-><init>()V

    .line 515
    .line 516
    .line 517
    invoke-static {p3, v1, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 518
    .line 519
    .line 520
    return-void

    .line 521
    :cond_18
    const-string p1, "strike"

    .line 522
    .line 523
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 524
    .line 525
    .line 526
    move-result p1

    .line 527
    if-eqz p1, :cond_19

    .line 528
    .line 529
    new-instance p1, Landroid/text/style/StrikethroughSpan;

    .line 530
    .line 531
    invoke-direct {p1}, Landroid/text/style/StrikethroughSpan;-><init>()V

    .line 532
    .line 533
    .line 534
    invoke-static {p3, v1, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 535
    .line 536
    .line 537
    return-void

    .line 538
    :cond_19
    const-string p1, "sup"

    .line 539
    .line 540
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 541
    .line 542
    .line 543
    move-result p1

    .line 544
    if-eqz p1, :cond_1a

    .line 545
    .line 546
    new-instance p1, Landroid/text/style/SuperscriptSpan;

    .line 547
    .line 548
    invoke-direct {p1}, Landroid/text/style/SuperscriptSpan;-><init>()V

    .line 549
    .line 550
    .line 551
    const-class p2, Lׅ/fb0;

    .line 552
    .line 553
    invoke-static {p3, p2, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 554
    .line 555
    .line 556
    return-void

    .line 557
    :cond_1a
    const-string p1, "sub"

    .line 558
    .line 559
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 560
    .line 561
    .line 562
    move-result p1

    .line 563
    if-eqz p1, :cond_1b

    .line 564
    .line 565
    new-instance p1, Landroid/text/style/SubscriptSpan;

    .line 566
    .line 567
    invoke-direct {p1}, Landroid/text/style/SubscriptSpan;-><init>()V

    .line 568
    .line 569
    .line 570
    const-class p2, Lׅ/eb0;

    .line 571
    .line 572
    invoke-static {p3, p2, p1}, Lׅ/hb0;->B(Landroid/text/Editable;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 573
    .line 574
    .line 575
    return-void

    .line 576
    :cond_1b
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 577
    .line 578
    .line 579
    move-result p1

    .line 580
    if-ne p1, v3, :cond_1d

    .line 581
    .line 582
    invoke-virtual {p2, v8}, Ljava/lang/String;->charAt(I)C

    .line 583
    .line 584
    .line 585
    move-result p1

    .line 586
    invoke-static {p1}, Ljava/lang/Character;->toLowerCase(C)C

    .line 587
    .line 588
    .line 589
    move-result p1

    .line 590
    const/16 v1, 0x68

    .line 591
    .line 592
    if-ne p1, v1, :cond_1d

    .line 593
    .line 594
    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    .line 595
    .line 596
    .line 597
    move-result p1

    .line 598
    const/16 v1, 0x31

    .line 599
    .line 600
    if-lt p1, v1, :cond_1d

    .line 601
    .line 602
    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    .line 603
    .line 604
    .line 605
    move-result p1

    .line 606
    const/16 p2, 0x36

    .line 607
    .line 608
    if-gt p1, p2, :cond_1d

    .line 609
    .line 610
    const-class p1, Lׅ/wa0;

    .line 611
    .line 612
    invoke-static {p3, p1}, Lׅ/hb0;->Х(Landroid/text/Spanned;Ljava/lang/Class;)Ljava/lang/Object;

    .line 613
    .line 614
    .line 615
    move-result-object p1

    .line 616
    check-cast p1, Lׅ/wa0;

    .line 617
    .line 618
    if-eqz p1, :cond_1c

    .line 619
    .line 620
    new-instance p2, Landroid/text/style/RelativeSizeSpan;

    .line 621
    .line 622
    sget-object v1, Lׅ/hb0;->X:[F

    .line 623
    .line 624
    iget v2, p1, Lׅ/wa0;->В:I

    .line 625
    .line 626
    aget v1, v1, v2

    .line 627
    .line 628
    invoke-direct {p2, v1}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 629
    .line 630
    .line 631
    new-instance v1, Landroid/text/style/StyleSpan;

    .line 632
    .line 633
    invoke-direct {v1, v0}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 634
    .line 635
    .line 636
    new-array v2, v3, [Ljava/lang/Object;

    .line 637
    .line 638
    aput-object p2, v2, v8

    .line 639
    .line 640
    aput-object v1, v2, v0

    .line 641
    .line 642
    invoke-static {p3, p1, v2}, Lׅ/hb0;->x(Landroid/text/Spannable;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 643
    .line 644
    .line 645
    :cond_1c
    invoke-static {p3}, Lׅ/hb0;->А(Landroid/text/Editable;)V

    .line 646
    .line 647
    .line 648
    :cond_1d
    return-void
.end method

.method public final endPrefixMapping(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final ignorableWhitespace([CII)V
    .locals 0

    .line 1
    return-void
.end method

.method public final processingInstruction(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setDocumentLocator(Lorg/xml/sax/Locator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final skippedEntity(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final startDocument()V
    .locals 0

    .line 1
    return-void
.end method

.method public final startElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/xml/sax/Attributes;)V
    .locals 8

    .line 1
    const-string p1, "br"

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_b

    .line 10
    .line 11
    :cond_0
    const-string p1, "p"

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/4 p3, 0x1

    .line 18
    iget-object v0, p0, Lׅ/hb0;->B:Landroid/text/SpannableStringBuilder;

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, p3}, Lׅ/hb0;->X(I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-static {v0, p4, p1}, Lׅ/hb0;->у(Landroid/text/Editable;Lorg/xml/sax/Attributes;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p4}, Lׅ/hb0;->К(Landroid/text/Editable;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    const-string p1, "ul"

    .line 34
    .line 35
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    const/16 p1, 0x8

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lׅ/hb0;->X(I)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    invoke-static {v0, p4, p1}, Lׅ/hb0;->у(Landroid/text/Editable;Lorg/xml/sax/Attributes;I)V

    .line 48
    .line 49
    .line 50
    iget p1, p0, Lׅ/hb0;->Х:I

    .line 51
    .line 52
    add-int/2addr p1, p3

    .line 53
    iput p1, p0, Lׅ/hb0;->Х:I

    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    const-string p1, "li"

    .line 57
    .line 58
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    const/16 v1, 0x11

    .line 63
    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    const/4 p1, 0x4

    .line 67
    invoke-virtual {p0, p1}, Lׅ/hb0;->X(I)I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    invoke-static {v0, p4, p1}, Lׅ/hb0;->у(Landroid/text/Editable;Lorg/xml/sax/Attributes;I)V

    .line 72
    .line 73
    .line 74
    new-instance p1, Lׅ/ta0;

    .line 75
    .line 76
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v0, p4}, Lׅ/hb0;->К(Landroid/text/Editable;Lorg/xml/sax/Attributes;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_3
    const-string p1, "div"

    .line 91
    .line 92
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_4

    .line 97
    .line 98
    const/16 p1, 0x10

    .line 99
    .line 100
    invoke-virtual {p0, p1}, Lׅ/hb0;->X(I)I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    invoke-static {v0, p4, p1}, Lׅ/hb0;->у(Landroid/text/Editable;Lorg/xml/sax/Attributes;I)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_4
    const-string p1, "span"

    .line 109
    .line 110
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_5

    .line 115
    .line 116
    invoke-virtual {p0, v0, p4}, Lׅ/hb0;->К(Landroid/text/Editable;Lorg/xml/sax/Attributes;)V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :cond_5
    const-string p1, "strong"

    .line 121
    .line 122
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    const/4 v2, 0x0

    .line 127
    if-eqz p1, :cond_6

    .line 128
    .line 129
    new-instance p1, Lׅ/sa0;

    .line 130
    .line 131
    invoke-direct {p1, v2}, Lׅ/sa0;-><init>(I)V

    .line 132
    .line 133
    .line 134
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 135
    .line 136
    .line 137
    move-result p2

    .line 138
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :cond_6
    const-string p1, "b"

    .line 143
    .line 144
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    if-eqz p1, :cond_7

    .line 149
    .line 150
    new-instance p1, Lׅ/sa0;

    .line 151
    .line 152
    invoke-direct {p1, v2}, Lׅ/sa0;-><init>(I)V

    .line 153
    .line 154
    .line 155
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 156
    .line 157
    .line 158
    move-result p2

    .line 159
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :cond_7
    const-string p1, "em"

    .line 164
    .line 165
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    if-eqz p1, :cond_8

    .line 170
    .line 171
    new-instance p1, Lׅ/ya0;

    .line 172
    .line 173
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 174
    .line 175
    .line 176
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 177
    .line 178
    .line 179
    move-result p2

    .line 180
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :cond_8
    const-string p1, "cite"

    .line 185
    .line 186
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    if-eqz p1, :cond_9

    .line 191
    .line 192
    new-instance p1, Lׅ/ya0;

    .line 193
    .line 194
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 198
    .line 199
    .line 200
    move-result p2

    .line 201
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :cond_9
    const-string p1, "dfn"

    .line 206
    .line 207
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 208
    .line 209
    .line 210
    move-result p1

    .line 211
    if-eqz p1, :cond_a

    .line 212
    .line 213
    new-instance p1, Lׅ/ya0;

    .line 214
    .line 215
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 216
    .line 217
    .line 218
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 219
    .line 220
    .line 221
    move-result p2

    .line 222
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 223
    .line 224
    .line 225
    return-void

    .line 226
    :cond_a
    const-string p1, "i"

    .line 227
    .line 228
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 229
    .line 230
    .line 231
    move-result p1

    .line 232
    if-eqz p1, :cond_b

    .line 233
    .line 234
    new-instance p1, Lׅ/ya0;

    .line 235
    .line 236
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 237
    .line 238
    .line 239
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 240
    .line 241
    .line 242
    move-result p2

    .line 243
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 244
    .line 245
    .line 246
    return-void

    .line 247
    :cond_b
    const-string p1, "big"

    .line 248
    .line 249
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 250
    .line 251
    .line 252
    move-result p1

    .line 253
    if-eqz p1, :cond_c

    .line 254
    .line 255
    new-instance p1, Lׅ/qa0;

    .line 256
    .line 257
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 258
    .line 259
    .line 260
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 261
    .line 262
    .line 263
    move-result p2

    .line 264
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    :cond_c
    const-string p1, "small"

    .line 269
    .line 270
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 271
    .line 272
    .line 273
    move-result p1

    .line 274
    if-eqz p1, :cond_d

    .line 275
    .line 276
    new-instance p1, Lׅ/cb0;

    .line 277
    .line 278
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 279
    .line 280
    .line 281
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 282
    .line 283
    .line 284
    move-result p2

    .line 285
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 286
    .line 287
    .line 288
    return-void

    .line 289
    :cond_d
    const-string p1, "font"

    .line 290
    .line 291
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 292
    .line 293
    .line 294
    move-result p1

    .line 295
    const/4 v3, -0x1

    .line 296
    const-string v4, ""

    .line 297
    .line 298
    if-eqz p1, :cond_f

    .line 299
    .line 300
    const-string p1, "color"

    .line 301
    .line 302
    invoke-interface {p4, v4, p1}, Lorg/xml/sax/Attributes;->getValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    const-string p2, "face"

    .line 307
    .line 308
    invoke-interface {p4, v4, p2}, Lorg/xml/sax/Attributes;->getValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object p2

    .line 312
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 313
    .line 314
    .line 315
    move-result p3

    .line 316
    if-nez p3, :cond_e

    .line 317
    .line 318
    invoke-virtual {p0, p1}, Lׅ/hb0;->х(Ljava/lang/String;)I

    .line 319
    .line 320
    .line 321
    move-result p1

    .line 322
    if-eq p1, v3, :cond_e

    .line 323
    .line 324
    new-instance p3, Lׅ/va0;

    .line 325
    .line 326
    const/high16 p4, -0x1000000

    .line 327
    .line 328
    or-int/2addr p1, p4

    .line 329
    invoke-direct {p3, p1}, Lׅ/va0;-><init>(I)V

    .line 330
    .line 331
    .line 332
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 333
    .line 334
    .line 335
    move-result p1

    .line 336
    invoke-interface {v0, p3, p1, p1, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 337
    .line 338
    .line 339
    :cond_e
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 340
    .line 341
    .line 342
    move-result p1

    .line 343
    if-nez p1, :cond_2a

    .line 344
    .line 345
    new-instance p1, Lׅ/ua0;

    .line 346
    .line 347
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 348
    .line 349
    .line 350
    iput-object p2, p1, Lׅ/ua0;->В:Ljava/lang/String;

    .line 351
    .line 352
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 353
    .line 354
    .line 355
    move-result p2

    .line 356
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 357
    .line 358
    .line 359
    return-void

    .line 360
    :cond_f
    const-string p1, "blockquote"

    .line 361
    .line 362
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 363
    .line 364
    .line 365
    move-result p1

    .line 366
    if-eqz p1, :cond_10

    .line 367
    .line 368
    const/16 p1, 0x20

    .line 369
    .line 370
    invoke-virtual {p0, p1}, Lׅ/hb0;->X(I)I

    .line 371
    .line 372
    .line 373
    move-result p1

    .line 374
    invoke-static {v0, p4, p1}, Lׅ/hb0;->у(Landroid/text/Editable;Lorg/xml/sax/Attributes;I)V

    .line 375
    .line 376
    .line 377
    new-instance p1, Lׅ/ra0;

    .line 378
    .line 379
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 380
    .line 381
    .line 382
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 383
    .line 384
    .line 385
    move-result p2

    .line 386
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 387
    .line 388
    .line 389
    return-void

    .line 390
    :cond_10
    const-string p1, "tt"

    .line 391
    .line 392
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 393
    .line 394
    .line 395
    move-result p1

    .line 396
    if-eqz p1, :cond_11

    .line 397
    .line 398
    new-instance p1, Lׅ/za0;

    .line 399
    .line 400
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 401
    .line 402
    .line 403
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 404
    .line 405
    .line 406
    move-result p2

    .line 407
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 408
    .line 409
    .line 410
    return-void

    .line 411
    :cond_11
    const-string p1, "a"

    .line 412
    .line 413
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 414
    .line 415
    .line 416
    move-result p1

    .line 417
    if-eqz p1, :cond_12

    .line 418
    .line 419
    const-string p1, "href"

    .line 420
    .line 421
    invoke-interface {p4, v4, p1}, Lorg/xml/sax/Attributes;->getValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object p1

    .line 425
    new-instance p2, Lׅ/xa0;

    .line 426
    .line 427
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 428
    .line 429
    .line 430
    iput-object p1, p2, Lׅ/xa0;->В:Ljava/lang/String;

    .line 431
    .line 432
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 433
    .line 434
    .line 435
    move-result p1

    .line 436
    invoke-interface {v0, p2, p1, p1, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 437
    .line 438
    .line 439
    return-void

    .line 440
    :cond_12
    const-string p1, "u"

    .line 441
    .line 442
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 443
    .line 444
    .line 445
    move-result p1

    .line 446
    if-eqz p1, :cond_13

    .line 447
    .line 448
    new-instance p1, Lׅ/gb0;

    .line 449
    .line 450
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 451
    .line 452
    .line 453
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 454
    .line 455
    .line 456
    move-result p2

    .line 457
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 458
    .line 459
    .line 460
    return-void

    .line 461
    :cond_13
    const-string p1, "del"

    .line 462
    .line 463
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 464
    .line 465
    .line 466
    move-result p1

    .line 467
    if-eqz p1, :cond_14

    .line 468
    .line 469
    new-instance p1, Lׅ/db0;

    .line 470
    .line 471
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 472
    .line 473
    .line 474
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 475
    .line 476
    .line 477
    move-result p2

    .line 478
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 479
    .line 480
    .line 481
    return-void

    .line 482
    :cond_14
    const-string p1, "s"

    .line 483
    .line 484
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 485
    .line 486
    .line 487
    move-result p1

    .line 488
    if-eqz p1, :cond_15

    .line 489
    .line 490
    new-instance p1, Lׅ/db0;

    .line 491
    .line 492
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 493
    .line 494
    .line 495
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 496
    .line 497
    .line 498
    move-result p2

    .line 499
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 500
    .line 501
    .line 502
    return-void

    .line 503
    :cond_15
    const-string p1, "strike"

    .line 504
    .line 505
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 506
    .line 507
    .line 508
    move-result p1

    .line 509
    if-eqz p1, :cond_16

    .line 510
    .line 511
    new-instance p1, Lׅ/db0;

    .line 512
    .line 513
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 514
    .line 515
    .line 516
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 517
    .line 518
    .line 519
    move-result p2

    .line 520
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 521
    .line 522
    .line 523
    return-void

    .line 524
    :cond_16
    const-string p1, "sup"

    .line 525
    .line 526
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 527
    .line 528
    .line 529
    move-result p1

    .line 530
    if-eqz p1, :cond_17

    .line 531
    .line 532
    new-instance p1, Lׅ/fb0;

    .line 533
    .line 534
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 535
    .line 536
    .line 537
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 538
    .line 539
    .line 540
    move-result p2

    .line 541
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 542
    .line 543
    .line 544
    return-void

    .line 545
    :cond_17
    const-string p1, "sub"

    .line 546
    .line 547
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 548
    .line 549
    .line 550
    move-result p1

    .line 551
    if-eqz p1, :cond_18

    .line 552
    .line 553
    new-instance p1, Lׅ/eb0;

    .line 554
    .line 555
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 556
    .line 557
    .line 558
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 559
    .line 560
    .line 561
    move-result p2

    .line 562
    invoke-interface {v0, p1, p2, p2, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 563
    .line 564
    .line 565
    return-void

    .line 566
    :cond_18
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 567
    .line 568
    .line 569
    move-result p1

    .line 570
    const/4 v5, 0x2

    .line 571
    if-ne p1, v5, :cond_19

    .line 572
    .line 573
    invoke-virtual {p2, v2}, Ljava/lang/String;->charAt(I)C

    .line 574
    .line 575
    .line 576
    move-result p1

    .line 577
    invoke-static {p1}, Ljava/lang/Character;->toLowerCase(C)C

    .line 578
    .line 579
    .line 580
    move-result p1

    .line 581
    const/16 v6, 0x68

    .line 582
    .line 583
    if-ne p1, v6, :cond_19

    .line 584
    .line 585
    invoke-virtual {p2, p3}, Ljava/lang/String;->charAt(I)C

    .line 586
    .line 587
    .line 588
    move-result p1

    .line 589
    const/16 v6, 0x31

    .line 590
    .line 591
    if-lt p1, v6, :cond_19

    .line 592
    .line 593
    invoke-virtual {p2, p3}, Ljava/lang/String;->charAt(I)C

    .line 594
    .line 595
    .line 596
    move-result p1

    .line 597
    const/16 v7, 0x36

    .line 598
    .line 599
    if-gt p1, v7, :cond_19

    .line 600
    .line 601
    invoke-virtual {p2, p3}, Ljava/lang/String;->charAt(I)C

    .line 602
    .line 603
    .line 604
    move-result p1

    .line 605
    sub-int/2addr p1, v6

    .line 606
    invoke-virtual {p0, v5}, Lׅ/hb0;->X(I)I

    .line 607
    .line 608
    .line 609
    move-result p2

    .line 610
    invoke-static {v0, p4, p2}, Lׅ/hb0;->у(Landroid/text/Editable;Lorg/xml/sax/Attributes;I)V

    .line 611
    .line 612
    .line 613
    new-instance p2, Lׅ/wa0;

    .line 614
    .line 615
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 616
    .line 617
    .line 618
    iput p1, p2, Lׅ/wa0;->В:I

    .line 619
    .line 620
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 621
    .line 622
    .line 623
    move-result p1

    .line 624
    invoke-interface {v0, p2, p1, p1, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 625
    .line 626
    .line 627
    return-void

    .line 628
    :cond_19
    const-string p1, "img"

    .line 629
    .line 630
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 631
    .line 632
    .line 633
    move-result p1

    .line 634
    if-eqz p1, :cond_2a

    .line 635
    .line 636
    const-string p1, "src"

    .line 637
    .line 638
    invoke-interface {p4, v4, p1}, Lorg/xml/sax/Attributes;->getValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object p1

    .line 642
    iget-object p2, p0, Lׅ/hb0;->А:Lׅ/hc1;

    .line 643
    .line 644
    const/16 v1, 0x64

    .line 645
    .line 646
    const/4 v4, 0x0

    .line 647
    if-eqz p2, :cond_27

    .line 648
    .line 649
    iget-object v6, p0, Lׅ/hb0;->х:[I

    .line 650
    .line 651
    aput p3, v6, v2

    .line 652
    .line 653
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 654
    .line 655
    .line 656
    move-result v7

    .line 657
    if-eqz v7, :cond_26

    .line 658
    .line 659
    const-string v7, "align"

    .line 660
    .line 661
    invoke-interface {p4, v7}, Lorg/xml/sax/Attributes;->getValue(Ljava/lang/String;)Ljava/lang/String;

    .line 662
    .line 663
    .line 664
    move-result-object p4

    .line 665
    if-eqz p4, :cond_1e

    .line 666
    .line 667
    invoke-virtual {p4}, Ljava/lang/String;->hashCode()I

    .line 668
    .line 669
    .line 670
    move-result v7

    .line 671
    sparse-switch v7, :sswitch_data_0

    .line 672
    .line 673
    .line 674
    goto :goto_0

    .line 675
    :sswitch_0
    const-string v7, "cap"

    .line 676
    .line 677
    invoke-virtual {p4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 678
    .line 679
    .line 680
    move-result p4

    .line 681
    if-nez p4, :cond_1a

    .line 682
    .line 683
    goto :goto_0

    .line 684
    :cond_1a
    const/4 v3, 0x3

    .line 685
    goto :goto_0

    .line 686
    :sswitch_1
    const-string v7, "center"

    .line 687
    .line 688
    invoke-virtual {p4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 689
    .line 690
    .line 691
    move-result p4

    .line 692
    if-nez p4, :cond_1b

    .line 693
    .line 694
    goto :goto_0

    .line 695
    :cond_1b
    const/4 v3, 0x2

    .line 696
    goto :goto_0

    .line 697
    :sswitch_2
    const-string v7, "bottom"

    .line 698
    .line 699
    invoke-virtual {p4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 700
    .line 701
    .line 702
    move-result p4

    .line 703
    if-nez p4, :cond_1c

    .line 704
    .line 705
    goto :goto_0

    .line 706
    :cond_1c
    const/4 v3, 0x1

    .line 707
    goto :goto_0

    .line 708
    :sswitch_3
    const-string v7, "baseline"

    .line 709
    .line 710
    invoke-virtual {p4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 711
    .line 712
    .line 713
    move-result p4

    .line 714
    if-nez p4, :cond_1d

    .line 715
    .line 716
    goto :goto_0

    .line 717
    :cond_1d
    const/4 v3, 0x0

    .line 718
    :goto_0
    packed-switch v3, :pswitch_data_0

    .line 719
    .line 720
    .line 721
    goto :goto_1

    .line 722
    :pswitch_0
    aput v1, v6, v2

    .line 723
    .line 724
    goto :goto_1

    .line 725
    :pswitch_1
    aput v5, v6, v2

    .line 726
    .line 727
    goto :goto_1

    .line 728
    :pswitch_2
    aput v2, v6, v2

    .line 729
    .line 730
    goto :goto_1

    .line 731
    :pswitch_3
    aput p3, v6, v2

    .line 732
    .line 733
    goto :goto_1

    .line 734
    :cond_1e
    iget p4, p2, Lׅ/hc1;->х:I

    .line 735
    .line 736
    aput p4, v6, v2

    .line 737
    .line 738
    :goto_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 739
    .line 740
    .line 741
    move-result p4

    .line 742
    if-le p4, p3, :cond_1f

    .line 743
    .line 744
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 745
    .line 746
    .line 747
    move-result p4

    .line 748
    sub-int/2addr p4, p3

    .line 749
    invoke-virtual {p1, p4}, Ljava/lang/String;->charAt(I)C

    .line 750
    .line 751
    .line 752
    move-result p4

    .line 753
    const/16 v3, 0x2f

    .line 754
    .line 755
    if-ne p4, v3, :cond_1f

    .line 756
    .line 757
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 758
    .line 759
    .line 760
    move-result p4

    .line 761
    sub-int/2addr p4, p3

    .line 762
    invoke-virtual {p1, v2, p4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    move-result-object p4

    .line 766
    goto :goto_2

    .line 767
    :cond_1f
    move-object p4, p1

    .line 768
    :goto_2
    iget-object v3, p2, Lׅ/hc1;->В:Landroid/content/Context;

    .line 769
    .line 770
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 771
    .line 772
    .line 773
    move-result-object v3

    .line 774
    const-string v5, "drawable"

    .line 775
    .line 776
    iget-object v7, p2, Lׅ/hc1;->x:Ljava/lang/String;

    .line 777
    .line 778
    invoke-virtual {v3, p4, v5, v7}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 779
    .line 780
    .line 781
    move-result v3

    .line 782
    if-eqz v3, :cond_26

    .line 783
    .line 784
    iget-object v4, p2, Lׅ/hc1;->B:Landroid/content/res/Resources;

    .line 785
    .line 786
    iget-object v5, p2, Lׅ/hc1;->А:Landroid/content/res/Resources$Theme;

    .line 787
    .line 788
    invoke-virtual {v4, v3, v5}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    .line 789
    .line 790
    .line 791
    move-result-object v3

    .line 792
    iget v4, p2, Lׅ/hc1;->A:I

    .line 793
    .line 794
    if-eqz v4, :cond_20

    .line 795
    .line 796
    const-string v4, "_tinted"

    .line 797
    .line 798
    invoke-virtual {p4, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 799
    .line 800
    .line 801
    move-result p4

    .line 802
    if-nez p4, :cond_20

    .line 803
    .line 804
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 805
    .line 806
    .line 807
    move-result-object p4

    .line 808
    iget v3, p2, Lׅ/hc1;->A:I

    .line 809
    .line 810
    invoke-virtual {p4, v3}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 811
    .line 812
    .line 813
    move-object v4, p4

    .line 814
    goto :goto_3

    .line 815
    :cond_20
    move-object v4, v3

    .line 816
    :goto_3
    aget p4, v6, v2

    .line 817
    .line 818
    if-ne p4, v1, :cond_21

    .line 819
    .line 820
    const/4 p4, 0x1

    .line 821
    goto :goto_4

    .line 822
    :cond_21
    const/4 p4, 0x0

    .line 823
    :goto_4
    if-eqz p4, :cond_22

    .line 824
    .line 825
    const/4 v3, 0x0

    .line 826
    goto :goto_5

    .line 827
    :cond_22
    iget v3, p2, Lׅ/hc1;->Х:I

    .line 828
    .line 829
    :goto_5
    if-eqz p4, :cond_23

    .line 830
    .line 831
    const/4 p4, 0x0

    .line 832
    goto :goto_6

    .line 833
    :cond_23
    iget p4, p2, Lׅ/hc1;->X:I

    .line 834
    .line 835
    :goto_6
    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 836
    .line 837
    .line 838
    move-result v5

    .line 839
    if-eqz v3, :cond_24

    .line 840
    .line 841
    if-le v5, v3, :cond_24

    .line 842
    .line 843
    goto :goto_7

    .line 844
    :cond_24
    move v3, v5

    .line 845
    :goto_7
    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 846
    .line 847
    .line 848
    move-result v5

    .line 849
    if-eqz p4, :cond_25

    .line 850
    .line 851
    if-le v5, p4, :cond_25

    .line 852
    .line 853
    goto :goto_8

    .line 854
    :cond_25
    move p4, v5

    .line 855
    :goto_8
    invoke-virtual {v4, v2, v2, v3, p4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 856
    .line 857
    .line 858
    :cond_26
    aget p4, v6, v2

    .line 859
    .line 860
    goto :goto_9

    .line 861
    :cond_27
    const/4 p4, 0x1

    .line 862
    :goto_9
    if-nez v4, :cond_28

    .line 863
    .line 864
    iget-object p2, p0, Lׅ/hb0;->В:Landroid/content/Context;

    .line 865
    .line 866
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 867
    .line 868
    .line 869
    move-result-object p2

    .line 870
    const p3, 0x7f020176

    .line 871
    .line 872
    .line 873
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 874
    .line 875
    .line 876
    move-result-object p2

    .line 877
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 878
    .line 879
    .line 880
    move-result p3

    .line 881
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 882
    .line 883
    .line 884
    move-result v1

    .line 885
    invoke-virtual {p2, v2, v2, p3, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 886
    .line 887
    .line 888
    new-instance p3, Landroid/text/style/ImageSpan;

    .line 889
    .line 890
    invoke-direct {p3, p2, p1, p4}, Landroid/text/style/ImageSpan;-><init>(Landroid/graphics/drawable/Drawable;Ljava/lang/String;I)V

    .line 891
    .line 892
    .line 893
    goto :goto_a

    .line 894
    :cond_28
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 895
    .line 896
    .line 897
    if-ne p4, v1, :cond_29

    .line 898
    .line 899
    new-instance p1, Lׅ/c40;

    .line 900
    .line 901
    invoke-direct {p1, v4, p3}, Lׅ/c40;-><init>(Landroid/graphics/drawable/Drawable;Z)V

    .line 902
    .line 903
    .line 904
    move-object p3, p1

    .line 905
    goto :goto_a

    .line 906
    :cond_29
    new-instance p2, Landroid/text/style/ImageSpan;

    .line 907
    .line 908
    invoke-direct {p2, v4, p1, p4}, Landroid/text/style/ImageSpan;-><init>(Landroid/graphics/drawable/Drawable;Ljava/lang/String;I)V

    .line 909
    .line 910
    .line 911
    move-object p3, p2

    .line 912
    :goto_a
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 913
    .line 914
    .line 915
    move-result p1

    .line 916
    const-string p2, "\ufffc"

    .line 917
    .line 918
    invoke-interface {v0, p2}, Landroid/text/Editable;->append(Ljava/lang/CharSequence;)Landroid/text/Editable;

    .line 919
    .line 920
    .line 921
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 922
    .line 923
    .line 924
    move-result p2

    .line 925
    const/16 p4, 0x21

    .line 926
    .line 927
    invoke-interface {v0, p3, p1, p2, p4}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 928
    .line 929
    .line 930
    :cond_2a
    :goto_b
    return-void

    .line 931
    :sswitch_data_0
    .sparse-switch
        -0x669119bb -> :sswitch_3
        -0x527265d5 -> :sswitch_2
        -0x514d33ab -> :sswitch_1
        0x17fd2 -> :sswitch_0
    .end sparse-switch

    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final startPrefixMapping(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final К(Landroid/text/Editable;Lorg/xml/sax/Attributes;)V
    .locals 7

    .line 1
    const-string v0, "style"

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-interface {p2, v1, v0}, Lorg/xml/sax/Attributes;->getValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    if-eqz p2, :cond_8

    .line 10
    .line 11
    sget-object v0, Lׅ/hb0;->y:Ljava/util/regex/Pattern;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const-string v0, "(?:\\s+|\\A)color\\s*:\\s*(\\S*)\\b"

    .line 16
    .line 17
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lׅ/hb0;->y:Ljava/util/regex/Pattern;

    .line 22
    .line 23
    :cond_0
    sget-object v0, Lׅ/hb0;->y:Ljava/util/regex/Pattern;

    .line 24
    .line 25
    invoke-virtual {v0, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    const/16 v3, 0x11

    .line 34
    .line 35
    const/high16 v4, -0x1000000

    .line 36
    .line 37
    const/4 v5, -0x1

    .line 38
    const/4 v6, 0x1

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0, v0}, Lׅ/hb0;->х(Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eq v0, v5, :cond_1

    .line 50
    .line 51
    new-instance v2, Lׅ/va0;

    .line 52
    .line 53
    or-int/2addr v0, v4

    .line 54
    invoke-direct {v2, v0}, Lׅ/va0;-><init>(I)V

    .line 55
    .line 56
    .line 57
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    invoke-interface {p1, v2, v0, v0, v3}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 62
    .line 63
    .line 64
    :cond_1
    sget-object v0, Lׅ/hb0;->у:Ljava/util/regex/Pattern;

    .line 65
    .line 66
    if-nez v0, :cond_2

    .line 67
    .line 68
    const-string v0, "(?:\\s+|\\A)background(?:-color)?\\s*:\\s*(\\S*)\\b"

    .line 69
    .line 70
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    sput-object v0, Lׅ/hb0;->у:Ljava/util/regex/Pattern;

    .line 75
    .line 76
    :cond_2
    sget-object v0, Lׅ/hb0;->у:Ljava/util/regex/Pattern;

    .line 77
    .line 78
    invoke-virtual {v0, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-eqz v2, :cond_3

    .line 87
    .line 88
    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {p0, v0}, Lׅ/hb0;->х(Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eq v0, v5, :cond_3

    .line 97
    .line 98
    new-instance v2, Lׅ/pa0;

    .line 99
    .line 100
    or-int/2addr v0, v4

    .line 101
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 102
    .line 103
    .line 104
    iput v0, v2, Lׅ/pa0;->В:I

    .line 105
    .line 106
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    invoke-interface {p1, v2, v0, v0, v3}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 111
    .line 112
    .line 113
    :cond_3
    sget-object v0, Lׅ/hb0;->К:Ljava/util/regex/Pattern;

    .line 114
    .line 115
    if-nez v0, :cond_4

    .line 116
    .line 117
    const-string v0, "(?:\\s+|\\A)text-decoration\\s*:\\s*(\\S*)\\b"

    .line 118
    .line 119
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    sput-object v0, Lׅ/hb0;->К:Ljava/util/regex/Pattern;

    .line 124
    .line 125
    :cond_4
    sget-object v0, Lׅ/hb0;->К:Ljava/util/regex/Pattern;

    .line 126
    .line 127
    invoke-virtual {v0, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_5

    .line 136
    .line 137
    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    const-string v2, "line-through"

    .line 142
    .line 143
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-eqz v0, :cond_5

    .line 148
    .line 149
    new-instance v0, Lׅ/db0;

    .line 150
    .line 151
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 152
    .line 153
    .line 154
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    invoke-interface {p1, v0, v2, v2, v3}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 159
    .line 160
    .line 161
    :cond_5
    sget-object v0, Lׅ/hb0;->K:Ljava/util/regex/Pattern;

    .line 162
    .line 163
    if-nez v0, :cond_6

    .line 164
    .line 165
    const-string v0, "(?:\\s+|\\A)font-size\\s*:\\s*(\\S*)\\b"

    .line 166
    .line 167
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    sput-object v0, Lׅ/hb0;->K:Ljava/util/regex/Pattern;

    .line 172
    .line 173
    :cond_6
    sget-object v0, Lׅ/hb0;->K:Ljava/util/regex/Pattern;

    .line 174
    .line 175
    invoke-virtual {v0, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    invoke-virtual {p2}, Ljava/util/regex/Matcher;->find()Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    if-eqz v0, :cond_8

    .line 184
    .line 185
    invoke-virtual {p2, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p2

    .line 189
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-nez v0, :cond_8

    .line 194
    .line 195
    const-string v0, "px"

    .line 196
    .line 197
    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    const-string v2, "\\D+"

    .line 202
    .line 203
    if-eqz v0, :cond_7

    .line 204
    .line 205
    invoke-virtual {p2, v2, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    int-to-float v0, v0

    .line 218
    iget-object v4, p0, Lׅ/hb0;->В:Landroid/content/Context;

    .line 219
    .line 220
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    iget v4, v4, Landroid/util/DisplayMetrics;->density:F

    .line 229
    .line 230
    mul-float v0, v0, v4

    .line 231
    .line 232
    float-to-int v0, v0

    .line 233
    new-instance v4, Lׅ/na0;

    .line 234
    .line 235
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 236
    .line 237
    .line 238
    iput v0, v4, Lׅ/na0;->В:I

    .line 239
    .line 240
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    invoke-interface {p1, v4, v0, v0, v3}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 245
    .line 246
    .line 247
    :cond_7
    const-string v0, "em"

    .line 248
    .line 249
    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_8

    .line 254
    .line 255
    invoke-virtual {p2, v2, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object p2

    .line 259
    invoke-static {p2}, Ljava/lang/Float;->valueOf(Ljava/lang/String;)Ljava/lang/Float;

    .line 260
    .line 261
    .line 262
    move-result-object p2

    .line 263
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 264
    .line 265
    .line 266
    move-result p2

    .line 267
    new-instance v0, Lׅ/bb0;

    .line 268
    .line 269
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 270
    .line 271
    .line 272
    iput p2, v0, Lׅ/bb0;->В:F

    .line 273
    .line 274
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 275
    .line 276
    .line 277
    move-result p2

    .line 278
    invoke-interface {p1, v0, p2, p2, v3}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 279
    .line 280
    .line 281
    :cond_8
    return-void
.end method

.method public final х(Ljava/lang/String;)I
    .locals 9

    .line 1
    sget-object v0, Lׅ/om;->В:Ljava/util/HashMap;

    .line 2
    .line 3
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 4
    .line 5
    invoke-virtual {p1, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Integer;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 v0, -0x1

    .line 23
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/4 v4, 0x1

    .line 37
    const/16 v5, 0x2d

    .line 38
    .line 39
    if-ne v5, v3, :cond_1

    .line 40
    .line 41
    const/4 v3, 0x1

    .line 42
    const/4 v5, -0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v3, 0x0

    .line 45
    const/4 v5, 0x1

    .line 46
    :goto_0
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    const/16 v7, 0x10

    .line 51
    .line 52
    const/16 v8, 0x30

    .line 53
    .line 54
    if-ne v8, v6, :cond_5

    .line 55
    .line 56
    sub-int/2addr v1, v4

    .line 57
    if-ne v3, v1, :cond_2

    .line 58
    .line 59
    return v2

    .line 60
    :cond_2
    add-int/lit8 v1, v3, 0x1

    .line 61
    .line 62
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    const/16 v4, 0x78

    .line 67
    .line 68
    if-eq v4, v2, :cond_4

    .line 69
    .line 70
    const/16 v4, 0x58

    .line 71
    .line 72
    if-ne v4, v2, :cond_3

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    const/16 v7, 0x8

    .line 76
    .line 77
    move v3, v1

    .line 78
    goto :goto_2

    .line 79
    :cond_4
    :goto_1
    add-int/lit8 v3, v3, 0x2

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    const/16 v2, 0x23

    .line 87
    .line 88
    if-ne v2, v1, :cond_6

    .line 89
    .line 90
    add-int/lit8 v3, v3, 0x1

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_6
    const/16 v7, 0xa

    .line 94
    .line 95
    :goto_2
    invoke-virtual {p1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-static {p1, v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 100
    .line 101
    .line 102
    move-result p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    mul-int p1, p1, v5

    .line 104
    .line 105
    return p1

    .line 106
    :catch_0
    return v0
.end method
