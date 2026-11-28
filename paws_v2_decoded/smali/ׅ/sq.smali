.class public Lׅ/sq;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/vq;


# instance fields
.field public final A:D

.field public final B:I

.field public final H:D

.field public final K:D

.field public P:Ljava/lang/String;

.field public final X:D

.field public final x:D

.field public final y:I

.field public final Р:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x7f08011a

    .line 11
    iput v0, p0, Lׅ/sq;->B:I

    const-wide v0, 0x3fb999999999999aL    # 0.1

    .line 12
    iput-wide v0, p0, Lׅ/sq;->A:D

    const-wide/high16 v0, 0x4028000000000000L    # 12.0

    .line 13
    iput-wide v0, p0, Lׅ/sq;->X:D

    const-wide/high16 v0, 0x3ff8000000000000L    # 1.5

    .line 14
    iput-wide v0, p0, Lׅ/sq;->x:D

    const v2, 0x7f080268

    .line 15
    iput v2, p0, Lׅ/sq;->y:I

    .line 16
    iput-wide v0, p0, Lׅ/sq;->K:D

    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 17
    iput-wide v0, p0, Lׅ/sq;->H:D

    const/4 v0, 0x3

    .line 18
    iput v0, p0, Lׅ/sq;->Р:I

    return-void
.end method

.method public constructor <init>(IDDDII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lׅ/sq;->B:I

    .line 3
    iput-wide p2, p0, Lׅ/sq;->A:D

    .line 4
    iput-wide p4, p0, Lׅ/sq;->X:D

    .line 5
    iput-wide p6, p0, Lׅ/sq;->x:D

    .line 6
    iput p8, p0, Lׅ/sq;->y:I

    const-wide p1, 0x47efffffe0000000L    # 3.4028234663852886E38

    .line 7
    iput-wide p1, p0, Lׅ/sq;->H:D

    .line 8
    iput-wide p1, p0, Lׅ/sq;->K:D

    .line 9
    iput p9, p0, Lׅ/sq;->Р:I

    return-void
.end method


# virtual methods
.method public B(D)D
    .locals 0

    .line 1
    return-wide p1
.end method

.method public H(Landroid/content/res/Resources;D)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0, p2, p3}, Lׅ/sq;->B(D)D

    .line 2
    .line 3
    .line 4
    move-result-wide p2

    .line 5
    iget v0, p0, Lׅ/sq;->y:I

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/sq;->P:Ljava/lang/String;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iput-object v1, p0, Lׅ/sq;->P:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1, v1}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_1
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public P(D)D
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lׅ/sq;->Р(DZ)D

    .line 3
    .line 4
    .line 5
    move-result-wide p1

    .line 6
    return-wide p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lׅ/sq;->P:Ljava/lang/String;

    .line 14
    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v3, "DSPParamDef@"

    .line 18
    .line 19
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, "(labelRes="

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget v0, p0, Lׅ/sq;->B:I

    .line 31
    .line 32
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, ", min="

    .line 36
    .line 37
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-wide v3, p0, Lׅ/sq;->A:D

    .line 41
    .line 42
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v0, ", max="

    .line 46
    .line 47
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget-wide v3, p0, Lׅ/sq;->X:D

    .line 51
    .line 52
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, ", defaultValue="

    .line 56
    .line 57
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    iget-wide v3, p0, Lׅ/sq;->x:D

    .line 61
    .line 62
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v0, ", valueRes="

    .line 66
    .line 67
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    iget v0, p0, Lׅ/sq;->y:I

    .line 71
    .line 72
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v0, ", mid="

    .line 76
    .line 77
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    iget-wide v3, p0, Lׅ/sq;->K:D

    .line 81
    .line 82
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v0, ", midPos="

    .line 86
    .line 87
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    iget-wide v3, p0, Lׅ/sq;->H:D

    .line 91
    .line 92
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v0, ", manualPrecision="

    .line 96
    .line 97
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    iget v0, p0, Lׅ/sq;->Р:I

    .line 101
    .line 102
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const-string v0, ", cachedValueFormat="

    .line 106
    .line 107
    const-string v3, ")"

    .line 108
    .line 109
    invoke-static {v2, v0, v1, v3}, Lׅ/hw1;->О(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    return-object v0
.end method

.method public x(D)D
    .locals 10

    .line 1
    iget-wide v6, p0, Lׅ/sq;->K:D

    .line 2
    .line 3
    iget-wide v8, p0, Lׅ/sq;->H:D

    .line 4
    .line 5
    iget-wide v2, p0, Lׅ/sq;->A:D

    .line 6
    .line 7
    iget-wide v4, p0, Lׅ/sq;->X:D

    .line 8
    .line 9
    move-wide v0, p1

    .line 10
    invoke-static/range {v0 .. v9}, Lcom/maxmpz/utils/Utils;->Н(DDDDD)D

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    return-wide p1
.end method

.method public А()Z
    .locals 1

    .line 1
    instance-of v0, p0, Lׅ/gq;

    .line 2
    .line 3
    return v0
.end method

.method public В(D)D
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lׅ/sq;->x(D)D

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method public Р(DZ)D
    .locals 10

    .line 1
    iget-wide v6, p0, Lׅ/sq;->K:D

    .line 2
    .line 3
    iget-wide v8, p0, Lׅ/sq;->H:D

    .line 4
    .line 5
    iget-wide v2, p0, Lׅ/sq;->A:D

    .line 6
    .line 7
    iget-wide v4, p0, Lׅ/sq;->X:D

    .line 8
    .line 9
    move-wide v0, p1

    .line 10
    invoke-static/range {v0 .. v9}, Lcom/maxmpz/utils/Utils;->р(DDDDD)D

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    return-wide p1
.end method
