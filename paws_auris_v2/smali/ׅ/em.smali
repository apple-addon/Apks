.class public final Lׅ/em;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Z

.field public final B:I

.field public final X:F

.field public final x:Z

.field public final y:F

.field public final А:I

.field public final В:I

.field public final Х:F

.field public final у:F

.field public final х:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lׅ/m91;->о:[I

    .line 5
    .line 6
    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 p2, 0x5

    .line 11
    const/4 p3, 0x1

    .line 12
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iput p2, p0, Lׅ/em;->В:I

    .line 17
    .line 18
    const/16 p2, 0xfa

    .line 19
    .line 20
    const/4 p4, 0x0

    .line 21
    invoke-virtual {p1, p4, p2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    const/high16 v0, 0x447a0000    # 1000.0f

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    if-ltz p2, :cond_0

    .line 29
    .line 30
    int-to-float p2, p2

    .line 31
    div-float/2addr p2, v0

    .line 32
    add-float/2addr p2, v1

    .line 33
    iput p2, p0, Lׅ/em;->х:F

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iput v1, p0, Lׅ/em;->х:F

    .line 37
    .line 38
    :goto_0
    const/4 p2, -0x1

    .line 39
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-ltz p2, :cond_1

    .line 44
    .line 45
    int-to-float p2, p2

    .line 46
    div-float/2addr p2, v0

    .line 47
    add-float/2addr p2, v1

    .line 48
    iput p2, p0, Lׅ/em;->Х:F

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    iget p2, p0, Lׅ/em;->х:F

    .line 52
    .line 53
    iput p2, p0, Lׅ/em;->Х:F

    .line 54
    .line 55
    :goto_1
    const/4 p2, 0x2

    .line 56
    const/16 v2, 0x1f4

    .line 57
    .line 58
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    if-ltz p2, :cond_2

    .line 63
    .line 64
    int-to-float p2, p2

    .line 65
    div-float/2addr p2, v0

    .line 66
    add-float/2addr p2, v1

    .line 67
    iput p2, p0, Lׅ/em;->X:F

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_2
    iput v1, p0, Lׅ/em;->X:F

    .line 71
    .line 72
    :goto_2
    const/4 p2, 0x3

    .line 73
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    iput-boolean p2, p0, Lׅ/em;->A:Z

    .line 78
    .line 79
    const/4 p2, 0x4

    .line 80
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    iput-boolean p2, p0, Lׅ/em;->x:Z

    .line 85
    .line 86
    const/4 p2, 0x6

    .line 87
    const p3, 0x3f4ccccd    # 0.8f

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 91
    .line 92
    .line 93
    move-result p2

    .line 94
    iput p2, p0, Lׅ/em;->y:F

    .line 95
    .line 96
    const/4 p2, 0x7

    .line 97
    const/16 p3, 0x3e8

    .line 98
    .line 99
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 100
    .line 101
    .line 102
    move-result p2

    .line 103
    int-to-float p2, p2

    .line 104
    iput p2, p0, Lׅ/em;->у:F

    .line 105
    .line 106
    const/16 p2, 0x8

    .line 107
    .line 108
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    iput p2, p0, Lׅ/em;->B:I

    .line 113
    .line 114
    const/16 p2, 0x9

    .line 115
    .line 116
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    iput p2, p0, Lׅ/em;->А:I

    .line 121
    .line 122
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 123
    .line 124
    .line 125
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " animTimeS="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget v1, p0, Lׅ/em;->х:F

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, " animExitTimeS="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget v1, p0, Lׅ/em;->Х:F

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, " manualAnimTimeS="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v1, p0, Lׅ/em;->X:F

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, " thresholdRatioForCommit="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget v1, p0, Lׅ/em;->y:F

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, " dragDirection="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget v1, p0, Lׅ/em;->В:I

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, " allowScrollDragging="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-boolean v1, p0, Lׅ/em;->A:Z

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method
