.class public final Lׅ/m31;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final О:Lׅ/m31;


# instance fields
.field public final A:I

.field public final B:I

.field public final H:Z

.field public final K:I

.field public final P:I

.field public final X:I

.field public final p:I

.field public final x:I

.field public final y:I

.field public final А:I

.field public final В:J

.field public final К:I

.field public final Н:Lׅ/pz0;

.field public final Р:Lׅ/w82;

.field public final Х:I

.field public final р:J

.field public final у:Ljava/lang/String;

.field public final х:I


# direct methods
.method static constructor <clinit>()V
    .locals 21

    .line 1
    new-instance v0, Lׅ/m31;

    .line 2
    .line 3
    sget-object v14, Lׅ/pz0;->Н:Lׅ/pz0;

    .line 4
    .line 5
    sget-object v16, Lׅ/w82;->р:Lׅ/w82;

    .line 6
    .line 7
    const-wide/16 v18, 0x0

    .line 8
    .line 9
    const/16 v20, 0x0

    .line 10
    .line 11
    const-wide/16 v1, 0x0

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, -0x1

    .line 19
    const/4 v10, -0x1

    .line 20
    const/4 v11, 0x0

    .line 21
    const/4 v12, 0x0

    .line 22
    const/4 v13, 0x0

    .line 23
    const/4 v15, 0x1

    .line 24
    const/16 v17, 0x0

    .line 25
    .line 26
    move v9, v7

    .line 27
    invoke-direct/range {v0 .. v20}, Lׅ/m31;-><init>(JIIIIIIIILjava/lang/String;IILׅ/pz0;ZLׅ/w82;IJI)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lׅ/m31;->О:Lׅ/m31;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(JIIIIIIIILjava/lang/String;IILׅ/pz0;ZLׅ/w82;IJI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lׅ/m31;->В:J

    .line 5
    .line 6
    iput p3, p0, Lׅ/m31;->B:I

    .line 7
    .line 8
    iput p4, p0, Lׅ/m31;->А:I

    .line 9
    .line 10
    iput p5, p0, Lׅ/m31;->A:I

    .line 11
    .line 12
    iput p6, p0, Lׅ/m31;->х:I

    .line 13
    .line 14
    iput p7, p0, Lׅ/m31;->Х:I

    .line 15
    .line 16
    iput p8, p0, Lׅ/m31;->X:I

    .line 17
    .line 18
    iput p9, p0, Lׅ/m31;->x:I

    .line 19
    .line 20
    iput p10, p0, Lׅ/m31;->y:I

    .line 21
    .line 22
    iput-object p11, p0, Lׅ/m31;->у:Ljava/lang/String;

    .line 23
    .line 24
    iput p12, p0, Lׅ/m31;->К:I

    .line 25
    .line 26
    iput p13, p0, Lׅ/m31;->K:I

    .line 27
    .line 28
    iput-object p14, p0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 29
    .line 30
    iput-boolean p15, p0, Lׅ/m31;->H:Z

    .line 31
    .line 32
    move-object/from16 p1, p16

    .line 33
    .line 34
    iput-object p1, p0, Lׅ/m31;->Р:Lׅ/w82;

    .line 35
    .line 36
    move/from16 p1, p17

    .line 37
    .line 38
    iput p1, p0, Lׅ/m31;->P:I

    .line 39
    .line 40
    move-wide/from16 p1, p18

    .line 41
    .line 42
    iput-wide p1, p0, Lׅ/m31;->р:J

    .line 43
    .line 44
    move/from16 p1, p20

    .line 45
    .line 46
    iput p1, p0, Lׅ/m31;->p:I

    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public final B(Lׅ/m31;)Z
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/m31;->Н:Lׅ/pz0;

    .line 4
    .line 5
    iget v0, p1, Lׅ/pz0;->B:I

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 8
    .line 9
    iget v2, v1, Lׅ/pz0;->B:I

    .line 10
    .line 11
    if-ne v0, v2, :cond_1

    .line 12
    .line 13
    iget-object p1, p1, Lׅ/pz0;->X:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v0, v1, Lׅ/pz0;->X:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return p1

    .line 26
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 27
    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_1

    .line 4
    .line 5
    :cond_0
    instance-of v0, p1, Lׅ/m31;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_1
    check-cast p1, Lׅ/m31;

    .line 12
    .line 13
    iget-wide v0, p0, Lׅ/m31;->В:J

    .line 14
    .line 15
    iget-wide v2, p1, Lׅ/m31;->В:J

    .line 16
    .line 17
    cmp-long v4, v0, v2

    .line 18
    .line 19
    if-eqz v4, :cond_2

    .line 20
    .line 21
    goto/16 :goto_0

    .line 22
    .line 23
    :cond_2
    iget v0, p0, Lׅ/m31;->B:I

    .line 24
    .line 25
    iget v1, p1, Lׅ/m31;->B:I

    .line 26
    .line 27
    if-eq v0, v1, :cond_3

    .line 28
    .line 29
    goto/16 :goto_0

    .line 30
    .line 31
    :cond_3
    iget v0, p0, Lׅ/m31;->А:I

    .line 32
    .line 33
    iget v1, p1, Lׅ/m31;->А:I

    .line 34
    .line 35
    if-eq v0, v1, :cond_4

    .line 36
    .line 37
    goto/16 :goto_0

    .line 38
    .line 39
    :cond_4
    iget v0, p0, Lׅ/m31;->A:I

    .line 40
    .line 41
    iget v1, p1, Lׅ/m31;->A:I

    .line 42
    .line 43
    if-eq v0, v1, :cond_5

    .line 44
    .line 45
    goto/16 :goto_0

    .line 46
    .line 47
    :cond_5
    iget v0, p0, Lׅ/m31;->х:I

    .line 48
    .line 49
    iget v1, p1, Lׅ/m31;->х:I

    .line 50
    .line 51
    if-eq v0, v1, :cond_6

    .line 52
    .line 53
    goto/16 :goto_0

    .line 54
    .line 55
    :cond_6
    iget v0, p0, Lׅ/m31;->Х:I

    .line 56
    .line 57
    iget v1, p1, Lׅ/m31;->Х:I

    .line 58
    .line 59
    if-eq v0, v1, :cond_7

    .line 60
    .line 61
    goto/16 :goto_0

    .line 62
    .line 63
    :cond_7
    iget v0, p0, Lׅ/m31;->X:I

    .line 64
    .line 65
    iget v1, p1, Lׅ/m31;->X:I

    .line 66
    .line 67
    if-eq v0, v1, :cond_8

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_8
    iget v0, p0, Lׅ/m31;->x:I

    .line 71
    .line 72
    iget v1, p1, Lׅ/m31;->x:I

    .line 73
    .line 74
    if-eq v0, v1, :cond_9

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_9
    iget v0, p0, Lׅ/m31;->y:I

    .line 78
    .line 79
    iget v1, p1, Lׅ/m31;->y:I

    .line 80
    .line 81
    if-eq v0, v1, :cond_a

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_a
    iget-object v0, p0, Lׅ/m31;->у:Ljava/lang/String;

    .line 85
    .line 86
    iget-object v1, p1, Lׅ/m31;->у:Ljava/lang/String;

    .line 87
    .line 88
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-nez v0, :cond_b

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_b
    iget v0, p0, Lׅ/m31;->К:I

    .line 96
    .line 97
    iget v1, p1, Lׅ/m31;->К:I

    .line 98
    .line 99
    if-eq v0, v1, :cond_c

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_c
    iget v0, p0, Lׅ/m31;->K:I

    .line 103
    .line 104
    iget v1, p1, Lׅ/m31;->K:I

    .line 105
    .line 106
    if-eq v0, v1, :cond_d

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_d
    iget-object v0, p0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 110
    .line 111
    iget-object v1, p1, Lׅ/m31;->Н:Lׅ/pz0;

    .line 112
    .line 113
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-nez v0, :cond_e

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_e
    iget-boolean v0, p0, Lׅ/m31;->H:Z

    .line 121
    .line 122
    iget-boolean v1, p1, Lׅ/m31;->H:Z

    .line 123
    .line 124
    if-eq v0, v1, :cond_f

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_f
    iget-object v0, p0, Lׅ/m31;->Р:Lׅ/w82;

    .line 128
    .line 129
    iget-object v1, p1, Lׅ/m31;->Р:Lׅ/w82;

    .line 130
    .line 131
    if-eq v0, v1, :cond_10

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_10
    iget v0, p0, Lׅ/m31;->P:I

    .line 135
    .line 136
    iget v1, p1, Lׅ/m31;->P:I

    .line 137
    .line 138
    if-eq v0, v1, :cond_11

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_11
    iget-wide v0, p0, Lׅ/m31;->р:J

    .line 142
    .line 143
    iget-wide v2, p1, Lׅ/m31;->р:J

    .line 144
    .line 145
    cmp-long v4, v0, v2

    .line 146
    .line 147
    if-eqz v4, :cond_12

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_12
    iget v0, p0, Lׅ/m31;->p:I

    .line 151
    .line 152
    iget p1, p1, Lׅ/m31;->p:I

    .line 153
    .line 154
    if-eq v0, p1, :cond_13

    .line 155
    .line 156
    :goto_0
    const/4 p1, 0x0

    .line 157
    return p1

    .line 158
    :cond_13
    :goto_1
    const/4 p1, 0x1

    .line 159
    return p1
.end method

.method public final hashCode()I
    .locals 7

    .line 1
    iget-wide v0, p0, Lׅ/m31;->В:J

    .line 2
    .line 3
    const/16 v2, 0x20

    .line 4
    .line 5
    ushr-long v3, v0, v2

    .line 6
    .line 7
    xor-long/2addr v0, v3

    .line 8
    long-to-int v1, v0

    .line 9
    mul-int/lit8 v1, v1, 0x1f

    .line 10
    .line 11
    iget v0, p0, Lׅ/m31;->B:I

    .line 12
    .line 13
    add-int/2addr v1, v0

    .line 14
    mul-int/lit8 v1, v1, 0x1f

    .line 15
    .line 16
    iget v0, p0, Lׅ/m31;->А:I

    .line 17
    .line 18
    add-int/2addr v1, v0

    .line 19
    mul-int/lit8 v1, v1, 0x1f

    .line 20
    .line 21
    iget v0, p0, Lׅ/m31;->A:I

    .line 22
    .line 23
    add-int/2addr v1, v0

    .line 24
    mul-int/lit8 v1, v1, 0x1f

    .line 25
    .line 26
    iget v0, p0, Lׅ/m31;->х:I

    .line 27
    .line 28
    add-int/2addr v1, v0

    .line 29
    mul-int/lit8 v1, v1, 0x1f

    .line 30
    .line 31
    iget v0, p0, Lׅ/m31;->Х:I

    .line 32
    .line 33
    add-int/2addr v1, v0

    .line 34
    mul-int/lit8 v1, v1, 0x1f

    .line 35
    .line 36
    iget v0, p0, Lׅ/m31;->X:I

    .line 37
    .line 38
    add-int/2addr v1, v0

    .line 39
    mul-int/lit8 v1, v1, 0x1f

    .line 40
    .line 41
    iget v0, p0, Lׅ/m31;->x:I

    .line 42
    .line 43
    add-int/2addr v1, v0

    .line 44
    mul-int/lit8 v1, v1, 0x1f

    .line 45
    .line 46
    iget v0, p0, Lׅ/m31;->y:I

    .line 47
    .line 48
    add-int/2addr v1, v0

    .line 49
    mul-int/lit8 v1, v1, 0x1f

    .line 50
    .line 51
    iget-object v0, p0, Lׅ/m31;->у:Ljava/lang/String;

    .line 52
    .line 53
    if-nez v0, :cond_0

    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    :goto_0
    add-int/2addr v1, v0

    .line 62
    mul-int/lit8 v1, v1, 0x1f

    .line 63
    .line 64
    iget v0, p0, Lׅ/m31;->К:I

    .line 65
    .line 66
    add-int/2addr v1, v0

    .line 67
    mul-int/lit8 v1, v1, 0x1f

    .line 68
    .line 69
    iget v0, p0, Lׅ/m31;->K:I

    .line 70
    .line 71
    add-int/2addr v1, v0

    .line 72
    mul-int/lit8 v1, v1, 0x1f

    .line 73
    .line 74
    iget-object v0, p0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 75
    .line 76
    invoke-virtual {v0}, Lׅ/pz0;->hashCode()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    add-int/2addr v0, v1

    .line 81
    mul-int/lit8 v0, v0, 0x1f

    .line 82
    .line 83
    iget-boolean v1, p0, Lׅ/m31;->H:Z

    .line 84
    .line 85
    if-eqz v1, :cond_1

    .line 86
    .line 87
    const/16 v1, 0x4cf

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_1
    const/16 v1, 0x4d5

    .line 91
    .line 92
    :goto_1
    add-int/2addr v0, v1

    .line 93
    mul-int/lit8 v0, v0, 0x1f

    .line 94
    .line 95
    iget-object v1, p0, Lׅ/m31;->Р:Lׅ/w82;

    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    add-int/2addr v1, v0

    .line 102
    mul-int/lit8 v1, v1, 0x1f

    .line 103
    .line 104
    iget v0, p0, Lׅ/m31;->P:I

    .line 105
    .line 106
    add-int/2addr v1, v0

    .line 107
    mul-int/lit8 v1, v1, 0x1f

    .line 108
    .line 109
    iget-wide v3, p0, Lׅ/m31;->р:J

    .line 110
    .line 111
    ushr-long v5, v3, v2

    .line 112
    .line 113
    xor-long/2addr v3, v5

    .line 114
    long-to-int v0, v3

    .line 115
    add-int/2addr v1, v0

    .line 116
    mul-int/lit8 v1, v1, 0x1f

    .line 117
    .line 118
    iget v0, p0, Lׅ/m31;->p:I

    .line 119
    .line 120
    add-int/2addr v1, v0

    .line 121
    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "PipelineInfo(outputCaps="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-wide v1, p0, Lׅ/m31;->В:J

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", flags="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget v1, p0, Lׅ/m31;->B:I

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", latency="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget v1, p0, Lׅ/m31;->А:I

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", dspFrames="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v1, p0, Lׅ/m31;->A:I

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", dspBufs="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget v1, p0, Lׅ/m31;->х:I

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", dspSampleRate="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget v1, p0, Lׅ/m31;->Х:I

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", dspFormat="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget v1, p0, Lׅ/m31;->X:I

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", outputSampleRate="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget v1, p0, Lׅ/m31;->x:I

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", outputFormat="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget v1, p0, Lׅ/m31;->y:I

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", outputVariant="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lׅ/m31;->у:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, ", outputLatency="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget v1, p0, Lׅ/m31;->К:I

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v1, ", outputPresentationLatency="

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget v1, p0, Lׅ/m31;->K:I

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v1, ", outputOpts="

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    iget-object v1, p0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v1, ", isExternalReconfiguration="

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    iget-boolean v1, p0, Lׅ/m31;->H:Z

    .line 139
    .line 140
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v1, ", volumeMode="

    .line 144
    .line 145
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    iget-object v1, p0, Lׅ/m31;->Р:Lׅ/w82;

    .line 149
    .line 150
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v1, ", outputVolumeLevels="

    .line 154
    .line 155
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    iget v1, p0, Lׅ/m31;->P:I

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    const-string v1, ", outputOptions="

    .line 164
    .line 165
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    iget-wide v1, p0, Lׅ/m31;->р:J

    .line 169
    .line 170
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v1, ", deviceSampleRates="

    .line 174
    .line 175
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    const-string v1, ")"

    .line 179
    .line 180
    iget v2, p0, Lׅ/m31;->p:I

    .line 181
    .line 182
    invoke-static {v2, v1, v0}, Lׅ/hw1;->у(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    return-object v0
.end method

.method public final В()Z
    .locals 5

    .line 1
    iget-wide v0, p0, Lׅ/m31;->В:J

    .line 2
    .line 3
    const-wide/16 v2, 0x1

    .line 4
    .line 5
    and-long/2addr v0, v2

    .line 6
    const-wide/16 v2, 0x0

    .line 7
    .line 8
    cmp-long v4, v0, v2

    .line 9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method
