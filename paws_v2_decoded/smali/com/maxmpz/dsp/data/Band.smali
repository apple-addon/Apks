.class public final Lcom/maxmpz/dsp/data/Band;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final H:Lׅ/gq;

.field public static final P:Ljava/util/concurrent/atomic/AtomicInteger;

.field public static final Н:Lׅ/sq;

.field public static final Р:Ljava/util/concurrent/atomic/AtomicInteger;


# instance fields
.field public final A:Z

.field public final B:Lׅ/sq;

.field public K:I

.field public X:F

.field private channels:I

.field private frequency:I

.field private q:F

.field private type:I

.field public x:Ljava/lang/String;

.field public y:Z

.field public final А:F

.field public final В:Lׅ/gq;

.field public К:Z

.field public final Х:I

.field public у:I

.field public final х:Z


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .line 1
    new-instance v0, Lׅ/sq;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/sq;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/dsp/data/Band;->Н:Lׅ/sq;

    .line 7
    .line 8
    new-instance v1, Lׅ/gq;

    .line 9
    .line 10
    const/high16 v0, 0x43dc0000    # 440.0f

    .line 11
    .line 12
    float-to-double v7, v0

    .line 13
    const/4 v10, 0x0

    .line 14
    const v2, 0x7f080109

    .line 15
    .line 16
    .line 17
    const-wide/high16 v3, 0x4034000000000000L    # 20.0

    .line 18
    .line 19
    const-wide v5, 0x40d7700000000000L    # 24000.0

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    const v9, 0x7f080262

    .line 25
    .line 26
    .line 27
    invoke-direct/range {v1 .. v10}, Lׅ/sq;-><init>(IDDDII)V

    .line 28
    .line 29
    .line 30
    sput-object v1, Lcom/maxmpz/dsp/data/Band;->H:Lׅ/gq;

    .line 31
    .line 32
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lcom/maxmpz/dsp/data/Band;->Р:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 39
    .line 40
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 41
    .line 42
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 43
    .line 44
    .line 45
    sput-object v0, Lcom/maxmpz/dsp/data/Band;->P:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 46
    .line 47
    return-void
.end method

.method public synthetic constructor <init>(IIFLjava/lang/String;ZZ)V
    .locals 9

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move-object v4, p4

    move v5, p5

    move v6, p6

    .line 1
    invoke-direct/range {v0 .. v8}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZII)V

    return-void
.end method

.method public constructor <init>(IIFLjava/lang/String;ZZII)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    sget-object v0, Lcom/maxmpz/dsp/data/Band;->H:Lׅ/gq;

    iput-object v0, p0, Lcom/maxmpz/dsp/data/Band;->В:Lׅ/gq;

    .line 4
    sget-object v0, Lcom/maxmpz/dsp/data/Band;->Н:Lׅ/sq;

    iput-object v0, p0, Lcom/maxmpz/dsp/data/Band;->B:Lׅ/sq;

    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/dsp/data/Band;->y:Z

    .line 6
    sget-object v0, Lcom/maxmpz/dsp/data/Band;->P:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result v0

    iput v0, p0, Lcom/maxmpz/dsp/data/Band;->Х:I

    if-ltz p1, :cond_1

    const/4 v0, 0x6

    if-gt p1, v0, :cond_1

    .line 7
    iput p1, p0, Lcom/maxmpz/dsp/data/Band;->type:I

    .line 8
    iput p2, p0, Lcom/maxmpz/dsp/data/Band;->frequency:I

    .line 9
    iput p3, p0, Lcom/maxmpz/dsp/data/Band;->q:F

    .line 10
    iput p7, p0, Lcom/maxmpz/dsp/data/Band;->channels:I

    .line 11
    iput p8, p0, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 12
    iput-object p4, p0, Lcom/maxmpz/dsp/data/Band;->x:Ljava/lang/String;

    .line 13
    iput-boolean p5, p0, Lcom/maxmpz/dsp/data/Band;->A:Z

    if-eqz p5, :cond_0

    const/high16 p1, -0x40800000    # -1.0f

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    iput p1, p0, Lcom/maxmpz/dsp/data/Band;->А:F

    .line 15
    iput-boolean p6, p0, Lcom/maxmpz/dsp/data/Band;->х:Z

    .line 16
    invoke-virtual {p0}, Lcom/maxmpz/dsp/data/Band;->Х()V

    return-void

    .line 17
    :cond_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string p3, "type="

    .line 18
    invoke-static {p1, p3}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 19
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method


# virtual methods
.method public final A()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/dsp/data/Band;->type:I

    .line 2
    .line 3
    return v0
.end method

.method public final B()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/dsp/data/Band;->frequency:I

    .line 2
    .line 3
    return v0
.end method

.method public final H(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/dsp/data/Band;->type:I

    .line 2
    .line 3
    return-void
.end method

.method public final K(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/dsp/data/Band;->q:F

    .line 2
    .line 3
    return-void
.end method

.method public final X(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/dsp/data/Band;->frequency:I

    .line 2
    .line 3
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 12

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/maxmpz/dsp/data/Band;->type:I

    .line 6
    .line 7
    iget v2, p0, Lcom/maxmpz/dsp/data/Band;->frequency:I

    .line 8
    .line 9
    iget v3, p0, Lcom/maxmpz/dsp/data/Band;->q:F

    .line 10
    .line 11
    iget v4, p0, Lcom/maxmpz/dsp/data/Band;->channels:I

    .line 12
    .line 13
    iget v5, p0, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 14
    .line 15
    iget-object v6, p0, Lcom/maxmpz/dsp/data/Band;->x:Ljava/lang/String;

    .line 16
    .line 17
    iget v7, p0, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 18
    .line 19
    sget v8, Lkotlin/text/HexFormat;->В:I

    .line 20
    .line 21
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 22
    .line 23
    .line 24
    move-result-object v8

    .line 25
    invoke-static {v7, v8}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    iget v8, p0, Lcom/maxmpz/dsp/data/Band;->K:I

    .line 30
    .line 31
    iget-boolean v9, p0, Lcom/maxmpz/dsp/data/Band;->y:Z

    .line 32
    .line 33
    iget-boolean v10, p0, Lcom/maxmpz/dsp/data/Band;->К:Z

    .line 34
    .line 35
    new-instance v11, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v0, " [isEqu="

    .line 44
    .line 45
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-boolean v0, p0, Lcom/maxmpz/dsp/data/Band;->A:Z

    .line 49
    .line 50
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v0, ", serial="

    .line 54
    .line 55
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget v0, p0, Lcom/maxmpz/dsp/data/Band;->Х:I

    .line 59
    .line 60
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v0, ", type="

    .line 64
    .line 65
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v0, ", frequency="

    .line 72
    .line 73
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v0, ", q="

    .line 80
    .line 81
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v0, ", channels="

    .line 88
    .line 89
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v0, ", gain="

    .line 96
    .line 97
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v0, ", name="

    .line 104
    .line 105
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string v0, ", color=0x"

    .line 112
    .line 113
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v0, ", dirtySerial="

    .line 120
    .line 121
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v0, ", _enabled="

    .line 128
    .line 129
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const-string v0, ", locked="

    .line 136
    .line 137
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v0, "]"

    .line 144
    .line 145
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    return-object v0
.end method

.method public final x(I)Z
    .locals 2

    .line 1
    const/16 v0, 0x5dc0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {p1, v1, v0}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iget v0, p0, Lcom/maxmpz/dsp/data/Band;->frequency:I

    .line 9
    .line 10
    if-eq v0, p1, :cond_0

    .line 11
    .line 12
    iput p1, p0, Lcom/maxmpz/dsp/data/Band;->frequency:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/maxmpz/dsp/data/Band;->Х()V

    .line 15
    .line 16
    .line 17
    return v1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method public final y(F)V
    .locals 2

    .line 1
    const/high16 v0, 0x41700000    # 15.0f

    .line 2
    .line 3
    div-float/2addr p1, v0

    .line 4
    iget v0, p0, Lcom/maxmpz/dsp/data/Band;->А:F

    .line 5
    .line 6
    const/high16 v1, 0x3f800000    # 1.0f

    .line 7
    .line 8
    invoke-static {p1, v0, v1}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 13
    .line 14
    return-void
.end method

.method public final А()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/dsp/data/Band;->q:F

    .line 2
    .line 3
    return v0
.end method

.method public final В()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/dsp/data/Band;->channels:I

    .line 2
    .line 3
    return v0
.end method

.method public final К(Z)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/dsp/data/Band;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/maxmpz/dsp/data/Band;->К:Z

    .line 6
    .line 7
    if-eq v0, p1, :cond_0

    .line 8
    .line 9
    iput-boolean p1, p0, Lcom/maxmpz/dsp/data/Band;->К:Z

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public final Н(F)Z
    .locals 3

    .line 1
    const-wide v0, 0x3fb999999999999aL    # 0.1

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    double-to-float v0, v0

    .line 7
    const-wide/high16 v1, 0x4028000000000000L    # 12.0

    .line 8
    .line 9
    double-to-float v1, v1

    .line 10
    invoke-static {p1, v0, v1}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iget v0, p0, Lcom/maxmpz/dsp/data/Band;->q:F

    .line 15
    .line 16
    cmpg-float v0, v0, p1

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    return p1

    .line 22
    :cond_0
    iput p1, p0, Lcom/maxmpz/dsp/data/Band;->q:F

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/maxmpz/dsp/data/Band;->Х()V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    return p1
.end method

.method public final Р(I)Z
    .locals 2

    .line 1
    const/4 v0, 0x6

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, v1, v0}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget v0, p0, Lcom/maxmpz/dsp/data/Band;->type:I

    .line 8
    .line 9
    if-eq v0, p1, :cond_0

    .line 10
    .line 11
    iput p1, p0, Lcom/maxmpz/dsp/data/Band;->type:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/maxmpz/dsp/data/Band;->Х()V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_0
    return v1
.end method

.method public final Х()V
    .locals 1

    .line 1
    sget-object v0, Lcom/maxmpz/dsp/data/Band;->Р:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput v0, p0, Lcom/maxmpz/dsp/data/Band;->K:I

    .line 8
    .line 9
    return-void
.end method

.method public final у(F)Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/dsp/data/Band;->А:F

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    invoke-static {p1, v0, v1}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget v0, p0, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 10
    .line 11
    cmpg-float v0, v0, p1

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :cond_0
    iput p1, p0, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/maxmpz/dsp/data/Band;->Х()V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    return p1
.end method

.method public final х(I)Z
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, v1, v0}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget v0, p0, Lcom/maxmpz/dsp/data/Band;->channels:I

    .line 8
    .line 9
    if-eq v0, p1, :cond_0

    .line 10
    .line 11
    iput p1, p0, Lcom/maxmpz/dsp/data/Band;->channels:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/maxmpz/dsp/data/Band;->Х()V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_0
    return v1
.end method
