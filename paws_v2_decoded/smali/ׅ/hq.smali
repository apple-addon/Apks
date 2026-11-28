.class public final Lׅ/hq;
.super Lׅ/iq;
.source "_"


# static fields
.field public static final P:Lׅ/v82;

.field public static final p:Lׅ/v82;

.field public static final О:Lׅ/v82;

.field public static final р:Lׅ/v82;


# instance fields
.field public H:F

.field public K:Lׅ/w82;

.field public К:Lׅ/v82;

.field public Н:I

.field public Р:Z

.field public final у:[Lׅ/xw;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/v82;

    .line 2
    .line 3
    const v1, 0x7f080a7c

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-direct {v0, v1, v2}, Lׅ/v82;-><init>(IZ)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lׅ/hq;->P:Lׅ/v82;

    .line 11
    .line 12
    new-instance v0, Lׅ/v82;

    .line 13
    .line 14
    const v1, 0x7f0802e4

    .line 15
    .line 16
    .line 17
    invoke-direct {v0, v1, v2}, Lׅ/v82;-><init>(IZ)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/hq;->р:Lׅ/v82;

    .line 21
    .line 22
    new-instance v0, Lׅ/v82;

    .line 23
    .line 24
    const v1, 0x7f0809d1

    .line 25
    .line 26
    .line 27
    invoke-direct {v0, v1, v2}, Lׅ/v82;-><init>(IZ)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lׅ/hq;->p:Lׅ/v82;

    .line 31
    .line 32
    new-instance v0, Lׅ/v82;

    .line 33
    .line 34
    const v1, 0x7f080285

    .line 35
    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    invoke-direct {v0, v1, v2}, Lׅ/v82;-><init>(IZ)V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/hq;->О:Lׅ/v82;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>(III)V
    .locals 6

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lׅ/iq;-><init>(III)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/xw;

    .line 5
    .line 6
    const-string p2, ""

    .line 7
    .line 8
    const/4 p3, 0x0

    .line 9
    invoke-direct {p1, p2, p3, p3}, Lׅ/xw;-><init>(Ljava/lang/String;II)V

    .line 10
    .line 11
    .line 12
    new-instance p2, Lׅ/xw;

    .line 13
    .line 14
    const-string v0, "Limiter"

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-direct {p2, v0, v1, v1}, Lׅ/xw;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lׅ/xw;

    .line 21
    .line 22
    const-string v2, "StereoWide"

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    invoke-direct {v0, v2, v3, p3}, Lׅ/xw;-><init>(Ljava/lang/String;II)V

    .line 26
    .line 27
    .line 28
    new-instance v2, Lׅ/xw;

    .line 29
    .line 30
    const-string v4, "Balance"

    .line 31
    .line 32
    const/4 v5, 0x3

    .line 33
    invoke-direct {v2, v4, v5}, Lׅ/xw;-><init>(Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    iput p3, v2, Lׅ/xw;->X:I

    .line 37
    .line 38
    const/4 v4, 0x0

    .line 39
    iput v4, v2, Lׅ/xw;->x:F

    .line 40
    .line 41
    const/4 v4, 0x4

    .line 42
    new-array v4, v4, [Lׅ/xw;

    .line 43
    .line 44
    aput-object p1, v4, p3

    .line 45
    .line 46
    aput-object p2, v4, v1

    .line 47
    .line 48
    aput-object v0, v4, v3

    .line 49
    .line 50
    aput-object v2, v4, v5

    .line 51
    .line 52
    iput-object v4, p0, Lׅ/hq;->у:[Lׅ/xw;

    .line 53
    .line 54
    sget-object p1, Lׅ/hq;->P:Lׅ/v82;

    .line 55
    .line 56
    iput-object p1, p0, Lׅ/hq;->К:Lׅ/v82;

    .line 57
    .line 58
    sget-object p1, Lׅ/w82;->р:Lׅ/w82;

    .line 59
    .line 60
    iput-object p1, p0, Lׅ/hq;->K:Lׅ/w82;

    .line 61
    .line 62
    const/4 p1, -0x1

    .line 63
    iput p1, p0, Lׅ/hq;->Н:I

    .line 64
    .line 65
    return-void
.end method


# virtual methods
.method public final P(I)Z
    .locals 11

    .line 1
    invoke-virtual {p0}, Lׅ/iq;->К()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 9
    .line 10
    array-length v1, v0

    .line 11
    const/4 v2, 0x2

    .line 12
    sub-int/2addr v1, v2

    .line 13
    const/16 v3, 0x40

    .line 14
    .line 15
    if-ge v1, v3, :cond_3

    .line 16
    .line 17
    array-length v1, v0

    .line 18
    const/4 v3, 0x1

    .line 19
    if-gt v1, v2, :cond_1

    .line 20
    .line 21
    new-instance v4, Lcom/maxmpz/dsp/data/Band;

    .line 22
    .line 23
    const/4 v9, 0x1

    .line 24
    const/4 v10, 0x1

    .line 25
    const/4 v5, 0x2

    .line 26
    const/16 v6, 0x1f

    .line 27
    .line 28
    const/high16 v7, 0x3fc00000    # 1.5f

    .line 29
    .line 30
    const-string v8, "0"

    .line 31
    .line 32
    invoke-direct/range {v4 .. v10}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    array-length v1, v0

    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    array-length v1, v0

    .line 40
    sub-int/2addr v1, v3

    .line 41
    aget-object v1, v0, v1

    .line 42
    .line 43
    new-instance v4, Lcom/maxmpz/dsp/data/Band;

    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/maxmpz/dsp/data/Band;->A()I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    invoke-virtual {v1}, Lcom/maxmpz/dsp/data/Band;->B()I

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    mul-int/lit8 v6, v6, 0x2

    .line 54
    .line 55
    const/16 v2, 0x4e20

    .line 56
    .line 57
    invoke-static {v6, v2}, Ljava/lang/Math;->min(II)I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    invoke-virtual {v1}, Lcom/maxmpz/dsp/data/Band;->А()F

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    array-length v1, v0

    .line 66
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    const/4 v9, 0x1

    .line 71
    const/4 v10, 0x1

    .line 72
    invoke-direct/range {v4 .. v10}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 73
    .line 74
    .line 75
    :goto_0
    iput p1, v4, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 76
    .line 77
    array-length p1, v0

    .line 78
    add-int/lit8 v1, p1, 0x1

    .line 79
    .line 80
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    aput-object v4, v0, p1

    .line 85
    .line 86
    check-cast v0, [Lcom/maxmpz/dsp/data/Band;

    .line 87
    .line 88
    invoke-virtual {p0, v3, v0}, Lׅ/iq;->Н(Z[Lcom/maxmpz/dsp/data/Band;)Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_3

    .line 93
    .line 94
    return v3

    .line 95
    :cond_2
    new-instance p1, Ljava/util/NoSuchElementException;

    .line 96
    .line 97
    const-string v0, "Array is empty."

    .line 98
    .line 99
    invoke-direct {p1, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw p1

    .line 103
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 104
    return p1
.end method

.method public final X()F
    .locals 4

    .line 1
    sget-object v0, Lׅ/p20;->X1:Lׅ/ot1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/i40;->А:F

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    cmpg-float v1, v0, v1

    .line 7
    .line 8
    if-gtz v1, :cond_0

    .line 9
    .line 10
    const v0, 0x3f4ccccd    # 0.8f

    .line 11
    .line 12
    .line 13
    return v0

    .line 14
    :cond_0
    sget-object v1, Lcom/maxmpz/dsp/data/Band;->Н:Lׅ/sq;

    .line 15
    .line 16
    const-wide v1, 0x3fb999999999999aL    # 0.1

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    double-to-int v1, v1

    .line 22
    int-to-float v1, v1

    .line 23
    const-wide/high16 v2, 0x4028000000000000L    # 12.0

    .line 24
    .line 25
    double-to-int v2, v2

    .line 26
    int-to-float v2, v2

    .line 27
    invoke-static {v0, v1, v2}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    return v0
.end method

.method public final x()I
    .locals 4

    .line 1
    sget-object v0, Lׅ/p20;->Y1:Lׅ/pt1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    if-gtz v0, :cond_0

    .line 6
    .line 7
    const/16 v0, 0x2710

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    sget-object v1, Lcom/maxmpz/dsp/data/Band;->Н:Lׅ/sq;

    .line 11
    .line 12
    const-wide/high16 v1, 0x4034000000000000L    # 20.0

    .line 13
    .line 14
    double-to-int v1, v1

    .line 15
    const-wide v2, 0x40d7700000000000L    # 24000.0

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    double-to-int v2, v2

    .line 21
    invoke-static {v0, v1, v2}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    return v0
.end method

.method public final y()F
    .locals 4

    .line 1
    sget-object v0, Lׅ/p20;->Z1:Lׅ/ot1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/i40;->А:F

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    cmpg-float v1, v0, v1

    .line 7
    .line 8
    if-gtz v1, :cond_0

    .line 9
    .line 10
    const v0, 0x3f19999a    # 0.6f

    .line 11
    .line 12
    .line 13
    return v0

    .line 14
    :cond_0
    sget-object v1, Lcom/maxmpz/dsp/data/Band;->Н:Lׅ/sq;

    .line 15
    .line 16
    const-wide v1, 0x3fb999999999999aL    # 0.1

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    double-to-int v1, v1

    .line 22
    int-to-float v1, v1

    .line 23
    const-wide/high16 v2, 0x4028000000000000L    # 12.0

    .line 24
    .line 25
    double-to-int v2, v2

    .line 26
    int-to-float v2, v2

    .line 27
    invoke-static {v0, v1, v2}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    return v0
.end method

.method public final Х()I
    .locals 4

    .line 1
    sget-object v0, Lׅ/p20;->W1:Lׅ/pt1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    if-gtz v0, :cond_0

    .line 6
    .line 7
    const/16 v0, 0x5a

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    sget-object v1, Lcom/maxmpz/dsp/data/Band;->Н:Lׅ/sq;

    .line 11
    .line 12
    const-wide/high16 v1, 0x4034000000000000L    # 20.0

    .line 13
    .line 14
    double-to-int v1, v1

    .line 15
    const-wide v2, 0x40d7700000000000L    # 24000.0

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    double-to-int v2, v2

    .line 21
    invoke-static {v0, v1, v2}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    return v0
.end method

.method public final р([I)Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Lׅ/iq;->К()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_3

    .line 9
    :cond_0
    iget-object v0, p0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 10
    .line 11
    array-length v2, v0

    .line 12
    const/4 v3, 0x2

    .line 13
    sub-int/2addr v2, v3

    .line 14
    array-length v4, p1

    .line 15
    if-ne v2, v4, :cond_6

    .line 16
    .line 17
    array-length v2, v0

    .line 18
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, [Lcom/maxmpz/dsp/data/Band;

    .line 23
    .line 24
    array-length v4, v0

    .line 25
    const/4 v5, 0x2

    .line 26
    :goto_0
    if-ge v5, v4, :cond_1

    .line 27
    .line 28
    add-int/lit8 v6, v5, -0x2

    .line 29
    .line 30
    aget v6, p1, v6

    .line 31
    .line 32
    add-int/2addr v6, v3

    .line 33
    aget-object v6, v0, v6

    .line 34
    .line 35
    aput-object v6, v2, v5

    .line 36
    .line 37
    add-int/lit8 v5, v5, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    new-instance p1, Ljava/util/HashSet;

    .line 41
    .line 42
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 43
    .line 44
    .line 45
    array-length v3, v2

    .line 46
    const/4 v4, 0x0

    .line 47
    :goto_1
    if-ge v4, v3, :cond_3

    .line 48
    .line 49
    aget-object v5, v2, v4

    .line 50
    .line 51
    invoke-virtual {p1, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    if-eqz v6, :cond_2

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_2
    invoke-virtual {p1, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    add-int/lit8 v4, v4, 0x1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    array-length p1, v0

    .line 65
    const/4 v3, 0x0

    .line 66
    :goto_2
    if-ge v3, p1, :cond_5

    .line 67
    .line 68
    aget-object v4, v0, v3

    .line 69
    .line 70
    aget-object v5, v2, v3

    .line 71
    .line 72
    if-eq v4, v5, :cond_4

    .line 73
    .line 74
    invoke-virtual {v5}, Lcom/maxmpz/dsp/data/Band;->Х()V

    .line 75
    .line 76
    .line 77
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_5
    const/4 p1, 0x1

    .line 81
    invoke-virtual {p0, p1, v2}, Lׅ/iq;->Н(Z[Lcom/maxmpz/dsp/data/Band;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_6

    .line 86
    .line 87
    return p1

    .line 88
    :cond_6
    :goto_3
    return v1
.end method
