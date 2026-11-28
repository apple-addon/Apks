.class public final Lׅ/ex1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/aa1;


# instance fields
.field public A:I

.field public final B:Landroid/view/View;

.field public C:F

.field public H:F

.field public K:F

.field public O:F

.field public P:F

.field public X:F

.field public a:I

.field public b:Lׅ/ex1;

.field public c:F

.field public d:Lׅ/co1;

.field public e:I

.field public f:[I

.field public o:F

.field public p:F

.field public x:F

.field public y:F

.field public О:F

.field public final Р:F

.field public С:F

.field public о:F

.field public р:F

.field public с:F


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p0, p0, Lׅ/ex1;->b:Lׅ/ex1;

    .line 3
    iput-object p1, p0, Lׅ/ex1;->B:Landroid/view/View;

    return-void
.end method

.method public constructor <init>(Landroid/view/View;ILandroid/util/AttributeSet;ILcom/auris/widget/base/FastTextView;Z)V
    .locals 4

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p0, p0, Lׅ/ex1;->b:Lׅ/ex1;

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 7
    sget-object v1, Lׅ/wa1;->A0:[I

    const/4 v2, 0x0

    invoke-virtual {v0, p3, v1, v2, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p4

    .line 8
    move-object v0, p1

    check-cast v0, Landroid/view/ViewGroup;

    const/4 v1, -0x1

    if-nez p5, :cond_4

    const/16 p5, 0xb

    .line 9
    invoke-virtual {p4, p5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 10
    invoke-virtual {p4, p5, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    if-eq p2, v1, :cond_0

    .line 11
    invoke-static {v0, p2, v1}, Lׅ/do1;->e(Landroid/view/ViewGroup;II)Landroid/view/View;

    move-result-object p5

    goto :goto_0

    :cond_0
    const/high16 p2, -0x80000000

    .line 12
    invoke-virtual {p4, p5, p2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p2

    if-nez p2, :cond_1

    move-object p5, v0

    goto :goto_0

    :cond_1
    if-ne p2, v1, :cond_2

    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p5

    goto :goto_0

    .line 14
    :cond_2
    new-instance p3, Landroid/view/InflateException;

    new-instance p4, Ljava/lang/StringBuilder;

    const-string p5, "bad forId value="

    invoke-direct {p4, p5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " parent="

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p3, p1}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    throw p3

    .line 15
    :cond_3
    invoke-static {v0, v1, p2}, Lׅ/do1;->e(Landroid/view/ViewGroup;II)Landroid/view/View;

    move-result-object p5

    :cond_4
    const/4 p2, -0x1

    :goto_0
    if-eqz p5, :cond_10

    .line 16
    iput-object p5, p0, Lׅ/ex1;->B:Landroid/view/View;

    const/4 p1, 0x1

    .line 17
    invoke-virtual {p4, p1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object p2

    const/4 p3, 0x4

    if-eqz p2, :cond_5

    .line 18
    iget p5, p2, Landroid/util/TypedValue;->type:I

    if-ne p5, p3, :cond_5

    .line 19
    invoke-virtual {p2}, Landroid/util/TypedValue;->getFloat()F

    move-result p2

    iput p2, p0, Lׅ/ex1;->X:F

    .line 20
    iget p2, p0, Lׅ/ex1;->A:I

    or-int/lit16 p2, p2, 0x1000

    iput p2, p0, Lׅ/ex1;->A:I

    goto :goto_1

    :cond_5
    const/high16 p2, 0x3f800000    # 1.0f

    .line 21
    iput p2, p0, Lׅ/ex1;->X:F

    :goto_1
    const/16 p2, 0xa

    .line 22
    invoke-virtual {p4, p2}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object p2

    if-eqz p2, :cond_6

    .line 23
    iget p5, p2, Landroid/util/TypedValue;->type:I

    if-ne p5, p3, :cond_6

    .line 24
    invoke-virtual {p2}, Landroid/util/TypedValue;->getFloat()F

    move-result p2

    iput p2, p0, Lׅ/ex1;->y:F

    iput p2, p0, Lׅ/ex1;->x:F

    .line 25
    iget p2, p0, Lׅ/ex1;->A:I

    or-int/lit16 p2, p2, 0x6000

    iput p2, p0, Lׅ/ex1;->A:I

    goto :goto_2

    .line 26
    :cond_6
    invoke-virtual {p4, p3}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object p2

    if-eqz p2, :cond_7

    .line 27
    iget p5, p2, Landroid/util/TypedValue;->type:I

    if-ne p5, p3, :cond_7

    .line 28
    invoke-virtual {p2}, Landroid/util/TypedValue;->getFloat()F

    move-result p2

    iput p2, p0, Lׅ/ex1;->x:F

    .line 29
    iget p2, p0, Lׅ/ex1;->A:I

    or-int/lit16 p2, p2, 0x2000

    iput p2, p0, Lׅ/ex1;->A:I

    :cond_7
    const/4 p2, 0x5

    .line 30
    invoke-virtual {p4, p2}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object p2

    if-eqz p2, :cond_8

    .line 31
    iget p5, p2, Landroid/util/TypedValue;->type:I

    if-ne p5, p3, :cond_8

    .line 32
    invoke-virtual {p2}, Landroid/util/TypedValue;->getFloat()F

    move-result p2

    iput p2, p0, Lׅ/ex1;->y:F

    .line 33
    iget p2, p0, Lׅ/ex1;->A:I

    or-int/lit16 p2, p2, 0x4000

    iput p2, p0, Lׅ/ex1;->A:I

    :cond_8
    :goto_2
    const/4 p2, 0x2

    .line 34
    invoke-virtual {p4, p2}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object p5

    if-eqz p5, :cond_9

    .line 35
    invoke-virtual {p4, p2, v2}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result p5

    int-to-float p5, p5

    iput p5, p0, Lׅ/ex1;->K:F

    .line 36
    iget p5, p0, Lׅ/ex1;->A:I

    const v0, 0x8000

    or-int/2addr p5, v0

    iput p5, p0, Lׅ/ex1;->A:I

    :cond_9
    const/4 p5, 0x3

    .line 37
    invoke-virtual {p4, p5}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object v0

    if-eqz v0, :cond_a

    .line 38
    invoke-virtual {p4, p5, v2}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v0

    int-to-float v0, v0

    iput v0, p0, Lׅ/ex1;->H:F

    .line 39
    iget v0, p0, Lׅ/ex1;->A:I

    const/high16 v3, 0x10000

    or-int/2addr v0, v3

    iput v0, p0, Lׅ/ex1;->A:I

    :cond_a
    const/16 v0, 0x9

    .line 40
    invoke-virtual {p4, v0}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object v3

    if-eqz v3, :cond_b

    .line 41
    invoke-virtual {p4, v0, v2}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v0

    int-to-float v0, v0

    iput v0, p0, Lׅ/ex1;->Р:F

    .line 42
    iget v0, p0, Lׅ/ex1;->A:I

    const/high16 v3, 0x100000

    or-int/2addr v0, v3

    iput v0, p0, Lׅ/ex1;->A:I

    :cond_b
    const/4 v0, 0x6

    .line 43
    invoke-virtual {p4, v0}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 44
    iget v3, v0, Landroid/util/TypedValue;->type:I

    if-ne v3, p3, :cond_c

    .line 45
    invoke-virtual {v0}, Landroid/util/TypedValue;->getFloat()F

    move-result v0

    iput v0, p0, Lׅ/ex1;->P:F

    .line 46
    iget v0, p0, Lׅ/ex1;->A:I

    const/high16 v3, 0x20000

    or-int/2addr v0, v3

    iput v0, p0, Lׅ/ex1;->A:I

    :cond_c
    const/4 v0, 0x7

    .line 47
    invoke-virtual {p4, v0}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object v0

    if-eqz v0, :cond_d

    .line 48
    iget v3, v0, Landroid/util/TypedValue;->type:I

    if-ne v3, p3, :cond_d

    .line 49
    invoke-virtual {v0}, Landroid/util/TypedValue;->getFloat()F

    move-result v0

    iput v0, p0, Lׅ/ex1;->р:F

    .line 50
    iget v0, p0, Lׅ/ex1;->A:I

    const/high16 v3, 0x40000

    or-int/2addr v0, v3

    iput v0, p0, Lׅ/ex1;->A:I

    :cond_d
    const/16 v0, 0x8

    .line 51
    invoke-virtual {p4, v0}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 52
    iget v3, v0, Landroid/util/TypedValue;->type:I

    if-ne v3, p3, :cond_e

    .line 53
    invoke-virtual {v0}, Landroid/util/TypedValue;->getFloat()F

    move-result p3

    iput p3, p0, Lׅ/ex1;->p:F

    .line 54
    iget p3, p0, Lׅ/ex1;->A:I

    const/high16 v0, 0x80000

    or-int/2addr p3, v0

    iput p3, p0, Lׅ/ex1;->A:I

    .line 55
    :cond_e
    invoke-virtual {p4, v2, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p3

    iput p3, p0, Lׅ/ex1;->a:I

    if-eqz p6, :cond_f

    .line 56
    sget-object p3, Lׅ/cm2;->x:[I

    const/16 p6, 0xc

    .line 57
    invoke-virtual {p4, p6, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p6

    aput p6, p3, v2

    const/16 p6, 0xd

    .line 58
    invoke-virtual {p4, p6, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p6

    aput p6, p3, p1

    const/16 p1, 0xe

    .line 59
    invoke-virtual {p4, p1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    aput p1, p3, p2

    const/16 p1, 0xf

    .line 60
    invoke-virtual {p4, p1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    aput p1, p3, p5

    .line 61
    iput-object p3, p0, Lׅ/ex1;->f:[I

    goto :goto_3

    :cond_f
    const/4 p1, 0x0

    .line 62
    iput-object p1, p0, Lׅ/ex1;->f:[I

    .line 63
    :goto_3
    invoke-virtual {p4}, Landroid/content/res/TypedArray;->recycle()V

    return-void

    .line 64
    :cond_10
    invoke-virtual {p4}, Landroid/content/res/TypedArray;->recycle()V

    .line 65
    new-instance p1, Landroid/view/InflateException;

    new-instance p5, Ljava/lang/StringBuilder;

    const-string p6, "failed to attach StateAnimParams - no children view above this tag in parent="

    invoke-direct {p5, p6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p6, " or bad forId="

    invoke-virtual {p5, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    invoke-virtual {p4}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    invoke-virtual {p4, p2}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " "

    invoke-virtual {p5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p3, :cond_11

    invoke-interface {p3}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    move-result-object p2

    goto :goto_4

    :cond_11
    const-string p2, ""

    :goto_4
    invoke-virtual {p5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 6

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
    const-string v1, " view="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lׅ/ex1;->B:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v2, " flags=0x"

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget v2, p0, Lׅ/ex1;->A:I

    .line 29
    .line 30
    const-string v3, " statesBitset=0x"

    .line 31
    .line 32
    invoke-static {v2, v3, v0}, Lׅ/su0;->C(ILjava/lang/String;Ljava/lang/StringBuilder;)V

    .line 33
    .line 34
    .line 35
    iget v2, p0, Lׅ/ex1;->e:I

    .line 36
    .line 37
    const-string v3, " "

    .line 38
    .line 39
    invoke-static {v2, v3, v0}, Lׅ/su0;->C(ILjava/lang/String;Ljava/lang/StringBuilder;)V

    .line 40
    .line 41
    .line 42
    iget v2, p0, Lׅ/ex1;->e:I

    .line 43
    .line 44
    invoke-static {v2}, Ljava/lang/Integer;->toBinaryString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v2, " statesArray="

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iget-object v2, p0, Lׅ/ex1;->f:[I

    .line 61
    .line 62
    new-instance v3, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    if-nez v2, :cond_0

    .line 68
    .line 69
    const-string v1, "null"

    .line 70
    .line 71
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_0
    const-string v4, "["

    .line 76
    .line 77
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    const/4 v4, 0x0

    .line 85
    :goto_0
    array-length v5, v2

    .line 86
    if-ge v4, v5, :cond_2

    .line 87
    .line 88
    aget v5, v2, v4

    .line 89
    .line 90
    if-eqz v5, :cond_1

    .line 91
    .line 92
    :try_start_0
    invoke-virtual {v1, v5}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :catch_0
    const-string v5, "0x"

    .line 101
    .line 102
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    aget v5, v2, v4

    .line 106
    .line 107
    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_1
    const-string v5, "0"

    .line 116
    .line 117
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    :goto_1
    const-string v5, ", "

    .line 121
    .line 122
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    add-int/lit8 v4, v4, 0x1

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_2
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    const/4 v2, 0x2

    .line 133
    if-le v1, v2, :cond_3

    .line 134
    .line 135
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    sub-int/2addr v1, v2

    .line 140
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 141
    .line 142
    .line 143
    :cond_3
    const-string v1, "]"

    .line 144
    .line 145
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    :goto_2
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    return-object v0
.end method
