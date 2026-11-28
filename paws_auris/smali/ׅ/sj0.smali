.class public final Lׅ/sj0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:I

.field public K:I

.field public X:F

.field public x:F

.field public y:F

.field public А:I

.field public В:I

.field public К:F

.field public Н:Lׅ/l41;

.field public Х:F

.field public у:F

.field public х:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-virtual {p0}, Lׅ/sj0;->X()V

    return-void
.end method

.method public constructor <init>(Lׅ/sj0;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 4
    invoke-virtual {p0, p1}, Lׅ/sj0;->В(Lׅ/sj0;)V

    return-void

    .line 5
    :cond_0
    invoke-virtual {p0}, Lׅ/sj0;->X()V

    return-void
.end method


# virtual methods
.method public final A()Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/sj0;->В:I

    .line 2
    .line 3
    const/high16 v1, -0x80000000

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lׅ/sj0;->А:I

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public final B()I
    .locals 2

    .line 1
    iget v0, p0, Lׅ/sj0;->A:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/sj0;->B:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public final H(I)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/sj0;->х:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lׅ/sj0;->х:I

    .line 6
    .line 7
    iget p1, p0, Lׅ/sj0;->K:I

    .line 8
    .line 9
    or-int/lit16 p1, p1, 0x80

    .line 10
    .line 11
    iput p1, p0, Lׅ/sj0;->K:I

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final K(F)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/sj0;->Х:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 13
    .line 14
    .line 15
    cmpg-float v0, v0, v1

    .line 16
    .line 17
    if-gtz v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    cmpl-float v0, p1, v0

    .line 21
    .line 22
    if-ltz v0, :cond_1

    .line 23
    .line 24
    iput p1, p0, Lׅ/sj0;->Х:F

    .line 25
    .line 26
    iget p1, p0, Lׅ/sj0;->K:I

    .line 27
    .line 28
    or-int/lit8 p1, p1, 0x1

    .line 29
    .line 30
    iput p1, p0, Lׅ/sj0;->K:I

    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method public final X()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lׅ/sj0;->A:I

    .line 3
    .line 4
    iput v0, p0, Lׅ/sj0;->А:I

    .line 5
    .line 6
    iput v0, p0, Lׅ/sj0;->B:I

    .line 7
    .line 8
    iput v0, p0, Lׅ/sj0;->В:I

    .line 9
    .line 10
    const/high16 v1, 0x3f800000    # 1.0f

    .line 11
    .line 12
    iput v1, p0, Lׅ/sj0;->Х:F

    .line 13
    .line 14
    iput v1, p0, Lׅ/sj0;->X:F

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    iput v2, p0, Lׅ/sj0;->x:F

    .line 18
    .line 19
    iput v2, p0, Lׅ/sj0;->y:F

    .line 20
    .line 21
    iput v2, p0, Lׅ/sj0;->у:F

    .line 22
    .line 23
    iput v0, p0, Lׅ/sj0;->х:I

    .line 24
    .line 25
    iput v1, p0, Lׅ/sj0;->К:F

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-object v0, p0, Lׅ/sj0;->Н:Lׅ/l41;

    .line 29
    .line 30
    const v0, 0xfffff

    .line 31
    .line 32
    .line 33
    iput v0, p0, Lׅ/sj0;->K:I

    .line 34
    .line 35
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    sget v2, Lkotlin/text/HexFormat;->В:I

    .line 8
    .line 9
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {v1, v2}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget v2, v0, Lׅ/sj0;->K:I

    .line 18
    .line 19
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-static {v2, v3}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iget v3, v0, Lׅ/sj0;->В:I

    .line 28
    .line 29
    iget v4, v0, Lׅ/sj0;->B:I

    .line 30
    .line 31
    iget v5, v0, Lׅ/sj0;->А:I

    .line 32
    .line 33
    iget v6, v0, Lׅ/sj0;->A:I

    .line 34
    .line 35
    sub-int v7, v5, v3

    .line 36
    .line 37
    sub-int v8, v6, v4

    .line 38
    .line 39
    iget v9, v0, Lׅ/sj0;->К:F

    .line 40
    .line 41
    iget v10, v0, Lׅ/sj0;->Х:F

    .line 42
    .line 43
    iget v11, v0, Lׅ/sj0;->X:F

    .line 44
    .line 45
    iget v12, v0, Lׅ/sj0;->x:F

    .line 46
    .line 47
    iget v13, v0, Lׅ/sj0;->y:F

    .line 48
    .line 49
    iget v14, v0, Lׅ/sj0;->у:F

    .line 50
    .line 51
    iget v15, v0, Lׅ/sj0;->х:I

    .line 52
    .line 53
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {v15, v0}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v15, " mDirtyBits=0x"

    .line 62
    .line 63
    move-object/from16 v16, v0

    .line 64
    .line 65
    const-string v0, " rect=("

    .line 66
    .line 67
    move/from16 v17, v14

    .line 68
    .line 69
    const-string v14, "LayoutRes@"

    .line 70
    .line 71
    invoke-static {v14, v1, v15, v2, v0}, Lׅ/su0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-string v1, ", "

    .line 76
    .line 77
    invoke-static {v0, v3, v1, v4, v1}, Lׅ/su0;->d(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const-string v2, ") w="

    .line 81
    .line 82
    invoke-static {v0, v5, v1, v6, v2}, Lׅ/su0;->d(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const-string v1, " h="

    .line 86
    .line 87
    const-string v2, " mAlpha="

    .line 88
    .line 89
    invoke-static {v0, v7, v1, v8, v2}, Lׅ/su0;->d(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v1, " scaleX="

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, " scaleY="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string v1, " rot="

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v1, " rotX="

    .line 120
    .line 121
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v1, " rotY="

    .line 128
    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    move/from16 v1, v17

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string v1, " scene=0x"

    .line 138
    .line 139
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    move-object/from16 v1, v16

    .line 143
    .line 144
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    return-object v0
.end method

.method public final x(F)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/sj0;->К:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Lׅ/sj0;->К:F

    .line 9
    .line 10
    iget p1, p0, Lׅ/sj0;->K:I

    .line 11
    .line 12
    or-int/lit8 p1, p1, 0x20

    .line 13
    .line 14
    iput p1, p0, Lׅ/sj0;->K:I

    .line 15
    .line 16
    return-void
.end method

.method public final y(FFI)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/sj0;->K:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/sj0;->х:I

    .line 4
    .line 5
    if-eq v1, p3, :cond_0

    .line 6
    .line 7
    iput p3, p0, Lׅ/sj0;->х:I

    .line 8
    .line 9
    or-int/lit16 v0, v0, 0x80

    .line 10
    .line 11
    :cond_0
    iget p3, p0, Lׅ/sj0;->К:F

    .line 12
    .line 13
    cmpg-float p3, p3, p1

    .line 14
    .line 15
    if-nez p3, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iput p1, p0, Lׅ/sj0;->К:F

    .line 19
    .line 20
    or-int/lit8 v0, v0, 0x20

    .line 21
    .line 22
    :goto_0
    iget p1, p0, Lׅ/sj0;->X:F

    .line 23
    .line 24
    cmpg-float p1, p1, p2

    .line 25
    .line 26
    if-nez p1, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    iput p2, p0, Lׅ/sj0;->X:F

    .line 30
    .line 31
    or-int/lit8 v0, v0, 0x2

    .line 32
    .line 33
    :goto_1
    iget p1, p0, Lׅ/sj0;->Х:F

    .line 34
    .line 35
    cmpg-float p1, p1, p2

    .line 36
    .line 37
    if-nez p1, :cond_3

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_3
    iput p2, p0, Lׅ/sj0;->Х:F

    .line 41
    .line 42
    or-int/lit8 v0, v0, 0x1

    .line 43
    .line 44
    :goto_2
    iget p1, p0, Lׅ/sj0;->x:F

    .line 45
    .line 46
    const/4 p2, 0x0

    .line 47
    cmpg-float p1, p1, p2

    .line 48
    .line 49
    if-nez p1, :cond_4

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    iput p2, p0, Lׅ/sj0;->x:F

    .line 53
    .line 54
    or-int/lit8 v0, v0, 0x4

    .line 55
    .line 56
    :goto_3
    iget p1, p0, Lׅ/sj0;->y:F

    .line 57
    .line 58
    cmpg-float p1, p1, p2

    .line 59
    .line 60
    if-nez p1, :cond_5

    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_5
    iput p2, p0, Lׅ/sj0;->y:F

    .line 64
    .line 65
    or-int/lit8 v0, v0, 0x8

    .line 66
    .line 67
    :goto_4
    iget p1, p0, Lׅ/sj0;->у:F

    .line 68
    .line 69
    cmpg-float p1, p1, p2

    .line 70
    .line 71
    if-nez p1, :cond_6

    .line 72
    .line 73
    goto :goto_5

    .line 74
    :cond_6
    iput p2, p0, Lׅ/sj0;->у:F

    .line 75
    .line 76
    or-int/lit8 v0, v0, 0x10

    .line 77
    .line 78
    :goto_5
    iput v0, p0, Lׅ/sj0;->K:I

    .line 79
    .line 80
    return-void
.end method

.method public final А()V
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    iput v0, p0, Lׅ/sj0;->A:I

    .line 4
    .line 5
    iput v0, p0, Lׅ/sj0;->B:I

    .line 6
    .line 7
    iput v0, p0, Lׅ/sj0;->А:I

    .line 8
    .line 9
    iput v0, p0, Lׅ/sj0;->В:I

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lׅ/sj0;->Н:Lׅ/l41;

    .line 13
    .line 14
    const v0, 0xfffff

    .line 15
    .line 16
    .line 17
    iput v0, p0, Lׅ/sj0;->K:I

    .line 18
    .line 19
    return-void
.end method

.method public final В(Lׅ/sj0;)V
    .locals 1

    .line 1
    iget v0, p1, Lׅ/sj0;->В:I

    .line 2
    .line 3
    iput v0, p0, Lׅ/sj0;->В:I

    .line 4
    .line 5
    iget v0, p1, Lׅ/sj0;->B:I

    .line 6
    .line 7
    iput v0, p0, Lׅ/sj0;->B:I

    .line 8
    .line 9
    iget v0, p1, Lׅ/sj0;->А:I

    .line 10
    .line 11
    iput v0, p0, Lׅ/sj0;->А:I

    .line 12
    .line 13
    iget v0, p1, Lׅ/sj0;->A:I

    .line 14
    .line 15
    iput v0, p0, Lׅ/sj0;->A:I

    .line 16
    .line 17
    iget v0, p1, Lׅ/sj0;->Х:F

    .line 18
    .line 19
    iput v0, p0, Lׅ/sj0;->Х:F

    .line 20
    .line 21
    iget v0, p1, Lׅ/sj0;->X:F

    .line 22
    .line 23
    iput v0, p0, Lׅ/sj0;->X:F

    .line 24
    .line 25
    iget v0, p1, Lׅ/sj0;->x:F

    .line 26
    .line 27
    iput v0, p0, Lׅ/sj0;->x:F

    .line 28
    .line 29
    iget v0, p1, Lׅ/sj0;->y:F

    .line 30
    .line 31
    iput v0, p0, Lׅ/sj0;->y:F

    .line 32
    .line 33
    iget v0, p1, Lׅ/sj0;->у:F

    .line 34
    .line 35
    iput v0, p0, Lׅ/sj0;->у:F

    .line 36
    .line 37
    iget v0, p1, Lׅ/sj0;->К:F

    .line 38
    .line 39
    iput v0, p0, Lׅ/sj0;->К:F

    .line 40
    .line 41
    iget v0, p1, Lׅ/sj0;->х:I

    .line 42
    .line 43
    iput v0, p0, Lׅ/sj0;->х:I

    .line 44
    .line 45
    iget p1, p1, Lׅ/sj0;->K:I

    .line 46
    .line 47
    iput p1, p0, Lׅ/sj0;->K:I

    .line 48
    .line 49
    return-void
.end method

.method public final К(F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/sj0;->K(F)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lׅ/sj0;->Н(F)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final Н(F)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/sj0;->X:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 13
    .line 14
    .line 15
    cmpg-float v0, v0, v1

    .line 16
    .line 17
    if-gtz v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    cmpl-float v0, p1, v0

    .line 21
    .line 22
    if-ltz v0, :cond_1

    .line 23
    .line 24
    iput p1, p0, Lׅ/sj0;->X:F

    .line 25
    .line 26
    iget p1, p0, Lׅ/sj0;->K:I

    .line 27
    .line 28
    or-int/lit8 p1, p1, 0x2

    .line 29
    .line 30
    iput p1, p0, Lׅ/sj0;->K:I

    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method public final Р()I
    .locals 2

    .line 1
    iget v0, p0, Lׅ/sj0;->А:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/sj0;->В:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public final Х(II)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/sj0;->В:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    iput v0, p0, Lׅ/sj0;->В:I

    .line 5
    .line 6
    iget v0, p0, Lׅ/sj0;->B:I

    .line 7
    .line 8
    add-int/2addr v0, p2

    .line 9
    iput v0, p0, Lׅ/sj0;->B:I

    .line 10
    .line 11
    iget v0, p0, Lׅ/sj0;->А:I

    .line 12
    .line 13
    add-int/2addr v0, p1

    .line 14
    iput v0, p0, Lׅ/sj0;->А:I

    .line 15
    .line 16
    iget p1, p0, Lׅ/sj0;->A:I

    .line 17
    .line 18
    add-int/2addr p1, p2

    .line 19
    iput p1, p0, Lׅ/sj0;->A:I

    .line 20
    .line 21
    return-void
.end method

.method public final у(IIII)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/sj0;->В:I

    .line 2
    .line 3
    iput p2, p0, Lׅ/sj0;->B:I

    .line 4
    .line 5
    iput p3, p0, Lׅ/sj0;->А:I

    .line 6
    .line 7
    iput p4, p0, Lׅ/sj0;->A:I

    .line 8
    .line 9
    return-void
.end method

.method public final х(II)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/sj0;->А:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/sj0;->В:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    iget v1, p0, Lׅ/sj0;->A:I

    .line 7
    .line 8
    iget v2, p0, Lׅ/sj0;->B:I

    .line 9
    .line 10
    sub-int/2addr v1, v2

    .line 11
    iput p1, p0, Lׅ/sj0;->В:I

    .line 12
    .line 13
    iput p2, p0, Lׅ/sj0;->B:I

    .line 14
    .line 15
    add-int/2addr p1, v0

    .line 16
    iput p1, p0, Lׅ/sj0;->А:I

    .line 17
    .line 18
    add-int/2addr p2, v1

    .line 19
    iput p2, p0, Lׅ/sj0;->A:I

    .line 20
    .line 21
    return-void
.end method
