.class public final Lׅ/jz0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final X:Lׅ/jz0;

.field public static final x:Lׅ/jz0;

.field public static final y:Lׅ/jz0;

.field public static final Х:Lׅ/jz0;


# instance fields
.field public A:I

.field public B:I

.field public А:I

.field public В:I

.field public х:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Lׅ/jz0;

    .line 2
    .line 3
    const/4 v4, 0x0

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/16 v2, 0x14

    .line 7
    .line 8
    const/4 v3, 0x2

    .line 9
    invoke-direct/range {v0 .. v5}, Lׅ/jz0;-><init>(IIIII)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lׅ/jz0;->Х:Lׅ/jz0;

    .line 13
    .line 14
    new-instance v1, Lׅ/jz0;

    .line 15
    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v2, 0x2

    .line 18
    const/16 v3, 0x32

    .line 19
    .line 20
    const/4 v4, 0x2

    .line 21
    invoke-direct/range {v1 .. v6}, Lׅ/jz0;-><init>(IIIII)V

    .line 22
    .line 23
    .line 24
    sput-object v1, Lׅ/jz0;->X:Lׅ/jz0;

    .line 25
    .line 26
    new-instance v2, Lׅ/jz0;

    .line 27
    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v3, 0x3

    .line 30
    const/16 v4, 0x46

    .line 31
    .line 32
    const/4 v5, 0x2

    .line 33
    invoke-direct/range {v2 .. v7}, Lׅ/jz0;-><init>(IIIII)V

    .line 34
    .line 35
    .line 36
    sput-object v2, Lׅ/jz0;->x:Lׅ/jz0;

    .line 37
    .line 38
    new-instance v3, Lׅ/jz0;

    .line 39
    .line 40
    const/4 v8, 0x0

    .line 41
    const/4 v4, 0x4

    .line 42
    const/16 v5, 0x64

    .line 43
    .line 44
    const/4 v6, 0x3

    .line 45
    invoke-direct/range {v3 .. v8}, Lׅ/jz0;-><init>(IIIII)V

    .line 46
    .line 47
    .line 48
    sput-object v3, Lׅ/jz0;->y:Lׅ/jz0;

    .line 49
    .line 50
    return-void
.end method

.method public constructor <init>(IIIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lׅ/jz0;->В:I

    .line 5
    .line 6
    iput p2, p0, Lׅ/jz0;->B:I

    .line 7
    .line 8
    iput p3, p0, Lׅ/jz0;->А:I

    .line 9
    .line 10
    iput p4, p0, Lׅ/jz0;->A:I

    .line 11
    .line 12
    iput p5, p0, Lׅ/jz0;->х:I

    .line 13
    .line 14
    return-void
.end method

.method public static А(Landroid/content/Context;IIFI)I
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lׅ/m91;->y:[I

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v1, p1, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v4, 0x0

    .line 11
    invoke-virtual {p1, v3, v4}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    cmpg-float v6, v5, v4

    .line 16
    .line 17
    if-gtz v6, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1, v2, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    invoke-virtual {p0, v5, v1}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-virtual {v5, v3, v4}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-virtual {v5}, Landroid/content/res/TypedArray;->recycle()V

    .line 32
    .line 33
    .line 34
    move v5, v3

    .line 35
    :cond_0
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, v1, p2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const/4 p1, 0x5

    .line 43
    const/high16 p2, 0x3f800000    # 1.0f

    .line 44
    .line 45
    invoke-virtual {p0, p1, p2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    .line 50
    .line 51
    .line 52
    mul-float v5, v5, p3

    .line 53
    .line 54
    float-to-double p2, v5

    .line 55
    invoke-static {p2, p3}, Ljava/lang/Math;->ceil(D)D

    .line 56
    .line 57
    .line 58
    move-result-wide p2

    .line 59
    double-to-int p0, p2

    .line 60
    add-int/2addr p0, p4

    .line 61
    int-to-float p0, p0

    .line 62
    mul-float p0, p0, p1

    .line 63
    .line 64
    float-to-double p0, p0

    .line 65
    invoke-static {p0, p1}, Ljava/lang/Math;->ceil(D)D

    .line 66
    .line 67
    .line 68
    move-result-wide p0

    .line 69
    double-to-int p0, p0

    .line 70
    return p0
.end method


# virtual methods
.method public B(ILjava/lang/String;)Lׅ/jz0;
    .locals 13

    .line 1
    iget v0, p0, Lׅ/jz0;->А:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/jz0;->A:I

    .line 4
    .line 5
    iget v2, p0, Lׅ/jz0;->х:I

    .line 6
    .line 7
    iget v3, p0, Lׅ/jz0;->B:I

    .line 8
    .line 9
    const-string v4, "com.maxmpz.audioplayer/output.at"

    .line 10
    .line 11
    invoke-virtual {v4, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    const/4 v6, 0x1

    .line 16
    if-eqz v5, :cond_0

    .line 17
    .line 18
    :goto_0
    const/4 v0, 0x1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const-string v5, "com.maxmpz.audioplayer/output.cc"

    .line 21
    .line 22
    invoke-virtual {v5, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-eqz v5, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :goto_1
    const/4 v5, 0x2

    .line 30
    if-ne p1, v5, :cond_3

    .line 31
    .line 32
    const-string p1, "com.maxmpz.audioplayer/output.aa"

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_2

    .line 39
    .line 40
    const/4 p1, 0x3

    .line 41
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    :cond_2
    const/16 p1, 0x12c

    .line 46
    .line 47
    invoke-static {v2, p1}, Ljava/lang/Math;->max(II)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    :cond_3
    move v10, v0

    .line 52
    move v12, v2

    .line 53
    const-string p1, "nexus 6"

    .line 54
    .line 55
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_5

    .line 62
    .line 63
    const-string p1, "motorola"

    .line 64
    .line 65
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_5

    .line 72
    .line 73
    invoke-static {v6, v1}, Ljava/lang/Math;->max(II)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    :cond_4
    :goto_2
    move v11, v1

    .line 78
    move v9, v3

    .line 79
    goto :goto_3

    .line 80
    :cond_5
    const-string p1, "com.maxmpz.audioplayer/output.osl"

    .line 81
    .line 82
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    const/16 v0, 0x1a

    .line 87
    .line 88
    if-eqz p1, :cond_6

    .line 89
    .line 90
    invoke-static {v6, v1}, Ljava/lang/Math;->max(II)I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 95
    .line 96
    if-lt p1, v0, :cond_4

    .line 97
    .line 98
    add-int/lit8 v3, v3, 0xa

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_6
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 102
    .line 103
    if-lt p1, v0, :cond_4

    .line 104
    .line 105
    invoke-virtual {v4, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-eqz p1, :cond_4

    .line 110
    .line 111
    move v9, v3

    .line 112
    const/4 v11, 0x1

    .line 113
    :goto_3
    new-instance v7, Lׅ/jz0;

    .line 114
    .line 115
    iget v8, p0, Lׅ/jz0;->В:I

    .line 116
    .line 117
    invoke-direct/range {v7 .. v12}, Lׅ/jz0;-><init>(IIIII)V

    .line 118
    .line 119
    .line 120
    return-object v7
.end method

.method public В()Z
    .locals 6

    .line 1
    iget v0, p0, Lׅ/jz0;->В:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x7

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x4

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    iget v1, p0, Lׅ/jz0;->A:I

    .line 11
    .line 12
    iget v5, p0, Lׅ/jz0;->B:I

    .line 13
    .line 14
    if-le v1, v5, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    if-ne v1, v5, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v1, 0x4

    .line 23
    :goto_0
    and-int/2addr v1, v0

    .line 24
    if-nez v1, :cond_2

    .line 25
    .line 26
    goto :goto_4

    .line 27
    :cond_2
    and-int/lit8 v1, v0, 0x70

    .line 28
    .line 29
    if-eqz v1, :cond_5

    .line 30
    .line 31
    iget v1, p0, Lׅ/jz0;->A:I

    .line 32
    .line 33
    iget v5, p0, Lׅ/jz0;->А:I

    .line 34
    .line 35
    if-le v1, v5, :cond_3

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    goto :goto_1

    .line 39
    :cond_3
    if-ne v1, v5, :cond_4

    .line 40
    .line 41
    const/4 v1, 0x2

    .line 42
    goto :goto_1

    .line 43
    :cond_4
    const/4 v1, 0x4

    .line 44
    :goto_1
    shl-int/2addr v1, v3

    .line 45
    and-int/2addr v1, v0

    .line 46
    if-nez v1, :cond_5

    .line 47
    .line 48
    goto :goto_4

    .line 49
    :cond_5
    and-int/lit16 v1, v0, 0x700

    .line 50
    .line 51
    if-eqz v1, :cond_8

    .line 52
    .line 53
    iget v1, p0, Lׅ/jz0;->х:I

    .line 54
    .line 55
    iget v5, p0, Lׅ/jz0;->B:I

    .line 56
    .line 57
    if-le v1, v5, :cond_6

    .line 58
    .line 59
    const/4 v1, 0x1

    .line 60
    goto :goto_2

    .line 61
    :cond_6
    if-ne v1, v5, :cond_7

    .line 62
    .line 63
    const/4 v1, 0x2

    .line 64
    goto :goto_2

    .line 65
    :cond_7
    const/4 v1, 0x4

    .line 66
    :goto_2
    shl-int/lit8 v1, v1, 0x8

    .line 67
    .line 68
    and-int/2addr v1, v0

    .line 69
    if-nez v1, :cond_8

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_8
    and-int/lit16 v1, v0, 0x7000

    .line 73
    .line 74
    if-eqz v1, :cond_b

    .line 75
    .line 76
    iget v1, p0, Lׅ/jz0;->х:I

    .line 77
    .line 78
    iget v5, p0, Lׅ/jz0;->А:I

    .line 79
    .line 80
    if-le v1, v5, :cond_9

    .line 81
    .line 82
    const/4 v2, 0x1

    .line 83
    goto :goto_3

    .line 84
    :cond_9
    if-ne v1, v5, :cond_a

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_a
    const/4 v2, 0x4

    .line 88
    :goto_3
    shl-int/lit8 v1, v2, 0xc

    .line 89
    .line 90
    and-int/2addr v0, v1

    .line 91
    if-nez v0, :cond_b

    .line 92
    .line 93
    :goto_4
    const/4 v0, 0x0

    .line 94
    return v0

    .line 95
    :cond_b
    return v4
.end method
