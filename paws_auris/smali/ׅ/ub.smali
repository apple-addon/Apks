.class public final Lׅ/ub;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:I

.field public final B:I

.field public final X:Z

.field public final А:I

.field public final В:I

.field public final Х:Z

.field public final х:Ljava/lang/Object;


# direct methods
.method public constructor <init>(IIIILjava/lang/Object;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lׅ/ub;->В:I

    .line 5
    .line 6
    iput p2, p0, Lׅ/ub;->B:I

    .line 7
    .line 8
    iput p3, p0, Lׅ/ub;->А:I

    .line 9
    .line 10
    iput p4, p0, Lׅ/ub;->A:I

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/ub;->х:Ljava/lang/Object;

    .line 13
    .line 14
    iput-boolean p6, p0, Lׅ/ub;->Х:Z

    .line 15
    .line 16
    iput-boolean p7, p0, Lׅ/ub;->X:Z

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lׅ/ub;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lׅ/ub;

    .line 12
    .line 13
    iget v1, p0, Lׅ/ub;->В:I

    .line 14
    .line 15
    iget v3, p1, Lׅ/ub;->В:I

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget v1, p0, Lׅ/ub;->B:I

    .line 21
    .line 22
    iget v3, p1, Lׅ/ub;->B:I

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    iget v1, p0, Lׅ/ub;->А:I

    .line 28
    .line 29
    iget v3, p1, Lׅ/ub;->А:I

    .line 30
    .line 31
    if-eq v1, v3, :cond_4

    .line 32
    .line 33
    return v2

    .line 34
    :cond_4
    iget v1, p0, Lׅ/ub;->A:I

    .line 35
    .line 36
    iget v3, p1, Lׅ/ub;->A:I

    .line 37
    .line 38
    if-eq v1, v3, :cond_5

    .line 39
    .line 40
    return v2

    .line 41
    :cond_5
    iget-object v1, p0, Lׅ/ub;->х:Ljava/lang/Object;

    .line 42
    .line 43
    iget-object v3, p1, Lׅ/ub;->х:Ljava/lang/Object;

    .line 44
    .line 45
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_6

    .line 50
    .line 51
    return v2

    .line 52
    :cond_6
    iget-boolean v1, p0, Lׅ/ub;->Х:Z

    .line 53
    .line 54
    iget-boolean v3, p1, Lׅ/ub;->Х:Z

    .line 55
    .line 56
    if-eq v1, v3, :cond_7

    .line 57
    .line 58
    return v2

    .line 59
    :cond_7
    iget-boolean v1, p0, Lׅ/ub;->X:Z

    .line 60
    .line 61
    iget-boolean p1, p1, Lׅ/ub;->X:Z

    .line 62
    .line 63
    if-eq v1, p1, :cond_8

    .line 64
    .line 65
    return v2

    .line 66
    :cond_8
    return v0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget v0, p0, Lׅ/ub;->В:I

    .line 2
    .line 3
    mul-int/lit8 v0, v0, 0x1f

    .line 4
    .line 5
    iget v1, p0, Lׅ/ub;->B:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    .line 10
    iget v1, p0, Lׅ/ub;->А:I

    .line 11
    .line 12
    add-int/2addr v0, v1

    .line 13
    mul-int/lit8 v0, v0, 0x1f

    .line 14
    .line 15
    iget v1, p0, Lׅ/ub;->A:I

    .line 16
    .line 17
    add-int/2addr v0, v1

    .line 18
    mul-int/lit8 v0, v0, 0x1f

    .line 19
    .line 20
    iget-object v1, p0, Lׅ/ub;->х:Ljava/lang/Object;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    add-int/2addr v1, v0

    .line 27
    mul-int/lit8 v1, v1, 0x1f

    .line 28
    .line 29
    iget-boolean v0, p0, Lׅ/ub;->Х:Z

    .line 30
    .line 31
    const/16 v2, 0x4d5

    .line 32
    .line 33
    const/16 v3, 0x4cf

    .line 34
    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    const/16 v0, 0x4cf

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/16 v0, 0x4d5

    .line 41
    .line 42
    :goto_0
    add-int/2addr v1, v0

    .line 43
    mul-int/lit8 v1, v1, 0x1f

    .line 44
    .line 45
    iget-boolean v0, p0, Lׅ/ub;->X:Z

    .line 46
    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    const/16 v2, 0x4cf

    .line 50
    .line 51
    :cond_1
    add-int/2addr v1, v2

    .line 52
    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    const-string v0, ", codecSampleRate="

    .line 2
    .line 3
    const-string v1, ", bitsPerSample="

    .line 4
    .line 5
    const-string v2, "SelectedCodecConfig(sampleRate="

    .line 6
    .line 7
    iget v3, p0, Lׅ/ub;->В:I

    .line 8
    .line 9
    iget v4, p0, Lׅ/ub;->B:I

    .line 10
    .line 11
    invoke-static {v2, v3, v0, v4, v1}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, ", codecBitsPerSample="

    .line 16
    .line 17
    const-string v2, ", codecConfig="

    .line 18
    .line 19
    iget v3, p0, Lׅ/ub;->А:I

    .line 20
    .line 21
    iget v4, p0, Lׅ/ub;->A:I

    .line 22
    .line 23
    invoke-static {v0, v3, v1, v4, v2}, Lׅ/su0;->d(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lׅ/ub;->х:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v1, ", exact="

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-boolean v1, p0, Lׅ/ub;->Х:Z

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v1, ", bitsExact="

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget-boolean v1, p0, Lׅ/ub;->X:Z

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v1, ")"

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    return-object v0
.end method
