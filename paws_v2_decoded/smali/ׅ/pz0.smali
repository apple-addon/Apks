.class public final Lׅ/pz0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final Н:Lׅ/pz0;


# instance fields
.field public final A:[B

.field public final B:I

.field public final K:J

.field public final X:Ljava/lang/String;

.field public final x:Ljava/lang/String;

.field public final y:I

.field public final А:Ljava/lang/String;

.field public final В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

.field public final К:I

.field public final Х:Ljava/lang/String;

.field public final у:I

.field public final х:Z


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v0, Lׅ/pz0;

    .line 2
    .line 3
    sget-object v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->NULL:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    new-array v4, v2, [B

    .line 7
    .line 8
    const/16 v2, 0xff

    .line 9
    .line 10
    invoke-static {v2}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v6

    .line 14
    const/4 v11, -0x1

    .line 15
    const-wide/16 v12, 0x0

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v7, 0x0

    .line 20
    const/4 v9, 0x0

    .line 21
    const/4 v10, 0x0

    .line 22
    move-object v8, v7

    .line 23
    invoke-direct/range {v0 .. v13}, Lׅ/pz0;-><init>(Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;ILjava/lang/String;[BZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIJ)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lׅ/pz0;->Н:Lׅ/pz0;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;ILjava/lang/String;[BZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 5
    .line 6
    iput p2, p0, Lׅ/pz0;->B:I

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/pz0;->А:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/pz0;->A:[B

    .line 11
    .line 12
    iput-boolean p5, p0, Lׅ/pz0;->х:Z

    .line 13
    .line 14
    iput-object p6, p0, Lׅ/pz0;->Х:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lׅ/pz0;->X:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Lׅ/pz0;->x:Ljava/lang/String;

    .line 19
    .line 20
    iput p9, p0, Lׅ/pz0;->y:I

    .line 21
    .line 22
    iput p10, p0, Lׅ/pz0;->у:I

    .line 23
    .line 24
    iput p11, p0, Lׅ/pz0;->К:I

    .line 25
    .line 26
    iput-wide p12, p0, Lׅ/pz0;->K:J

    .line 27
    .line 28
    return-void
.end method


# virtual methods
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
    instance-of v0, p1, Lׅ/pz0;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_1
    check-cast p1, Lׅ/pz0;

    .line 12
    .line 13
    iget v0, p1, Lׅ/pz0;->B:I

    .line 14
    .line 15
    iget v1, p0, Lׅ/pz0;->B:I

    .line 16
    .line 17
    if-eq v1, v0, :cond_2

    .line 18
    .line 19
    goto/16 :goto_0

    .line 20
    .line 21
    :cond_2
    iget-boolean v0, p0, Lׅ/pz0;->х:Z

    .line 22
    .line 23
    iget-boolean v1, p1, Lׅ/pz0;->х:Z

    .line 24
    .line 25
    if-eq v0, v1, :cond_3

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_3
    iget v0, p0, Lׅ/pz0;->y:I

    .line 29
    .line 30
    iget v1, p1, Lׅ/pz0;->y:I

    .line 31
    .line 32
    if-eq v0, v1, :cond_4

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_4
    iget v0, p0, Lׅ/pz0;->у:I

    .line 36
    .line 37
    iget v1, p1, Lׅ/pz0;->у:I

    .line 38
    .line 39
    if-eq v0, v1, :cond_5

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_5
    iget v0, p0, Lׅ/pz0;->К:I

    .line 43
    .line 44
    iget v1, p1, Lׅ/pz0;->К:I

    .line 45
    .line 46
    if-eq v0, v1, :cond_6

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_6
    iget-wide v0, p0, Lׅ/pz0;->K:J

    .line 50
    .line 51
    iget-wide v2, p1, Lׅ/pz0;->K:J

    .line 52
    .line 53
    cmp-long v4, v0, v2

    .line 54
    .line 55
    if-eqz v4, :cond_7

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_7
    iget-object v0, p0, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 59
    .line 60
    iget-object v1, p1, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 61
    .line 62
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_8

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_8
    iget-object v0, p0, Lׅ/pz0;->А:Ljava/lang/String;

    .line 70
    .line 71
    iget-object v1, p1, Lׅ/pz0;->А:Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_9

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_9
    iget-object v0, p0, Lׅ/pz0;->A:[B

    .line 81
    .line 82
    iget-object v1, p1, Lׅ/pz0;->A:[B

    .line 83
    .line 84
    invoke-static {v0, v1}, Ljava/util/Arrays;->equals([B[B)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-nez v0, :cond_a

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_a
    iget-object v0, p0, Lׅ/pz0;->Х:Ljava/lang/String;

    .line 92
    .line 93
    iget-object v1, p1, Lׅ/pz0;->Х:Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-nez v0, :cond_b

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_b
    iget-object v0, p0, Lׅ/pz0;->X:Ljava/lang/String;

    .line 103
    .line 104
    iget-object v1, p1, Lׅ/pz0;->X:Ljava/lang/String;

    .line 105
    .line 106
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-nez v0, :cond_c

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_c
    iget-object v0, p0, Lׅ/pz0;->x:Ljava/lang/String;

    .line 114
    .line 115
    iget-object p1, p1, Lׅ/pz0;->x:Ljava/lang/String;

    .line 116
    .line 117
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-nez p1, :cond_d

    .line 122
    .line 123
    :goto_0
    const/4 p1, 0x0

    .line 124
    return p1

    .line 125
    :cond_d
    :goto_1
    const/4 p1, 0x1

    .line 126
    return p1
.end method

.method public final hashCode()I
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget v1, p0, Lׅ/pz0;->B:I

    .line 10
    .line 11
    add-int/2addr v0, v1

    .line 12
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    iget-object v2, p0, Lׅ/pz0;->А:Ljava/lang/String;

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    :goto_0
    add-int/2addr v0, v2

    .line 26
    mul-int/lit8 v0, v0, 0x1f

    .line 27
    .line 28
    iget-object v2, p0, Lׅ/pz0;->A:[B

    .line 29
    .line 30
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([B)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    add-int/2addr v2, v0

    .line 35
    mul-int/lit8 v2, v2, 0x1f

    .line 36
    .line 37
    iget-boolean v0, p0, Lׅ/pz0;->х:Z

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    const/16 v0, 0x4cf

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/16 v0, 0x4d5

    .line 45
    .line 46
    :goto_1
    add-int/2addr v2, v0

    .line 47
    mul-int/lit8 v2, v2, 0x1f

    .line 48
    .line 49
    iget-object v0, p0, Lׅ/pz0;->Х:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    add-int/2addr v0, v2

    .line 56
    mul-int/lit8 v0, v0, 0x1f

    .line 57
    .line 58
    iget-object v2, p0, Lׅ/pz0;->X:Ljava/lang/String;

    .line 59
    .line 60
    if-nez v2, :cond_2

    .line 61
    .line 62
    const/4 v2, 0x0

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    :goto_2
    add-int/2addr v0, v2

    .line 69
    mul-int/lit8 v0, v0, 0x1f

    .line 70
    .line 71
    iget-object v2, p0, Lׅ/pz0;->x:Ljava/lang/String;

    .line 72
    .line 73
    if-nez v2, :cond_3

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_3
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    :goto_3
    add-int/2addr v0, v1

    .line 81
    mul-int/lit8 v0, v0, 0x1f

    .line 82
    .line 83
    iget v1, p0, Lׅ/pz0;->y:I

    .line 84
    .line 85
    add-int/2addr v0, v1

    .line 86
    mul-int/lit8 v0, v0, 0x1f

    .line 87
    .line 88
    iget v1, p0, Lׅ/pz0;->у:I

    .line 89
    .line 90
    add-int/2addr v0, v1

    .line 91
    mul-int/lit8 v0, v0, 0x1f

    .line 92
    .line 93
    iget v1, p0, Lׅ/pz0;->К:I

    .line 94
    .line 95
    add-int/2addr v0, v1

    .line 96
    mul-int/lit8 v0, v0, 0x1f

    .line 97
    .line 98
    const/16 v1, 0x20

    .line 99
    .line 100
    iget-wide v2, p0, Lׅ/pz0;->K:J

    .line 101
    .line 102
    ushr-long v4, v2, v1

    .line 103
    .line 104
    xor-long/2addr v2, v4

    .line 105
    long-to-int v1, v2

    .line 106
    add-int/2addr v0, v1

    .line 107
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/pz0;->A:[B

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v2, "OutputOpts(outputPlugin="

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v2, ", device="

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget v2, p0, Lׅ/pz0;->B:I

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v2, ", profileName="

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, ", blob="

    .line 35
    .line 36
    const-string v3, ", isSafe="

    .line 37
    .line 38
    iget-object v4, p0, Lׅ/pz0;->А:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {v1, v4, v2, v0, v3}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-boolean v0, p0, Lׅ/pz0;->х:Z

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v0, ", routedDeviceName="

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lׅ/pz0;->Х:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v0, ", routedEndDeviceName="

    .line 59
    .line 60
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v0, ", routedEndDeviceAddress="

    .line 64
    .line 65
    const-string v2, ", optsResolveFlags="

    .line 66
    .line 67
    iget-object v3, p0, Lׅ/pz0;->X:Ljava/lang/String;

    .line 68
    .line 69
    iget-object v4, p0, Lׅ/pz0;->x:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {v1, v3, v0, v4, v2}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const-string v0, ", sampleRate="

    .line 75
    .line 76
    const-string v2, ", sampleFormat="

    .line 77
    .line 78
    iget v3, p0, Lׅ/pz0;->y:I

    .line 79
    .line 80
    iget v4, p0, Lׅ/pz0;->у:I

    .line 81
    .line 82
    invoke-static {v1, v3, v0, v4, v2}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget v0, p0, Lׅ/pz0;->К:I

    .line 86
    .line 87
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v0, ", flags="

    .line 91
    .line 92
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    iget-wide v2, p0, Lׅ/pz0;->K:J

    .line 96
    .line 97
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string v0, ")"

    .line 101
    .line 102
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    return-object v0
.end method

.method public final В()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 4
    .line 5
    iget v1, p0, Lׅ/pz0;->B:I

    .line 6
    .line 7
    invoke-static {v1}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lׅ/pz0;->А:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {v0, v1, v2}, Lׅ/qz0;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0

    .line 27
    :cond_1
    :goto_0
    invoke-static {v0, v1}, Lׅ/qz0;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method
