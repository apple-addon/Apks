.class final LV0/K;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "LV0/h0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0082\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LV0/K;",
        "Lo1/Y;",
        "LV0/h0;",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:F

.field public final b:F

.field public final c:F

.field public final d:F

.field public final e:F

.field public final f:F

.field public final g:J

.field public final h:LV0/f0;

.field public final j:Z

.field public final k:J

.field public final l:J

.field public final x:I

.field public final y:I


# direct methods
.method public constructor <init>(FFFFFJLV0/f0;ZJJII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LV0/K;->a:F

    .line 5
    .line 6
    iput p2, p0, LV0/K;->b:F

    .line 7
    .line 8
    iput p3, p0, LV0/K;->c:F

    .line 9
    .line 10
    iput p4, p0, LV0/K;->d:F

    .line 11
    .line 12
    iput p5, p0, LV0/K;->e:F

    .line 13
    .line 14
    const/high16 p1, 0x41000000    # 8.0f

    .line 15
    .line 16
    iput p1, p0, LV0/K;->f:F

    .line 17
    .line 18
    iput-wide p6, p0, LV0/K;->g:J

    .line 19
    .line 20
    iput-object p8, p0, LV0/K;->h:LV0/f0;

    .line 21
    .line 22
    iput-boolean p9, p0, LV0/K;->j:Z

    .line 23
    .line 24
    iput-wide p10, p0, LV0/K;->k:J

    .line 25
    .line 26
    iput-wide p12, p0, LV0/K;->l:J

    .line 27
    .line 28
    iput p14, p0, LV0/K;->x:I

    .line 29
    .line 30
    iput p15, p0, LV0/K;->y:I

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 3

    .line 1
    new-instance v0, LV0/h0;

    .line 2
    .line 3
    invoke-direct {v0}, LO0/i$c;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, LV0/K;->a:F

    .line 7
    .line 8
    iput v1, v0, LV0/h0;->L:F

    .line 9
    .line 10
    iget v1, p0, LV0/K;->b:F

    .line 11
    .line 12
    iput v1, v0, LV0/h0;->M:F

    .line 13
    .line 14
    iget v1, p0, LV0/K;->c:F

    .line 15
    .line 16
    iput v1, v0, LV0/h0;->Q:F

    .line 17
    .line 18
    iget v1, p0, LV0/K;->d:F

    .line 19
    .line 20
    iput v1, v0, LV0/h0;->T:F

    .line 21
    .line 22
    iget v1, p0, LV0/K;->e:F

    .line 23
    .line 24
    iput v1, v0, LV0/h0;->U:F

    .line 25
    .line 26
    iget v1, p0, LV0/K;->f:F

    .line 27
    .line 28
    iput v1, v0, LV0/h0;->V:F

    .line 29
    .line 30
    iget-wide v1, p0, LV0/K;->g:J

    .line 31
    .line 32
    iput-wide v1, v0, LV0/h0;->W:J

    .line 33
    .line 34
    iget-object v1, p0, LV0/K;->h:LV0/f0;

    .line 35
    .line 36
    iput-object v1, v0, LV0/h0;->X:LV0/f0;

    .line 37
    .line 38
    iget-boolean v1, p0, LV0/K;->j:Z

    .line 39
    .line 40
    iput-boolean v1, v0, LV0/h0;->Y:Z

    .line 41
    .line 42
    iget-wide v1, p0, LV0/K;->k:J

    .line 43
    .line 44
    iput-wide v1, v0, LV0/h0;->Z:J

    .line 45
    .line 46
    iget-wide v1, p0, LV0/K;->l:J

    .line 47
    .line 48
    iput-wide v1, v0, LV0/h0;->a0:J

    .line 49
    .line 50
    iget v1, p0, LV0/K;->x:I

    .line 51
    .line 52
    iput v1, v0, LV0/h0;->b0:I

    .line 53
    .line 54
    iget p0, p0, LV0/K;->y:I

    .line 55
    .line 56
    iput p0, v0, LV0/h0;->c0:I

    .line 57
    .line 58
    new-instance p0, LV0/g0;

    .line 59
    .line 60
    const/4 v1, 0x0

    .line 61
    invoke-direct {p0, v0, v1}, LV0/g0;-><init>(Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    iput-object p0, v0, LV0/h0;->d0:LV0/g0;

    .line 65
    .line 66
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 2

    .line 1
    check-cast p1, LV0/h0;

    .line 2
    .line 3
    iget v0, p0, LV0/K;->a:F

    .line 4
    .line 5
    iput v0, p1, LV0/h0;->L:F

    .line 6
    .line 7
    iget v0, p0, LV0/K;->b:F

    .line 8
    .line 9
    iput v0, p1, LV0/h0;->M:F

    .line 10
    .line 11
    iget v0, p0, LV0/K;->c:F

    .line 12
    .line 13
    iput v0, p1, LV0/h0;->Q:F

    .line 14
    .line 15
    iget v0, p0, LV0/K;->d:F

    .line 16
    .line 17
    iput v0, p1, LV0/h0;->T:F

    .line 18
    .line 19
    iget v0, p0, LV0/K;->e:F

    .line 20
    .line 21
    iput v0, p1, LV0/h0;->U:F

    .line 22
    .line 23
    iget v0, p0, LV0/K;->f:F

    .line 24
    .line 25
    iput v0, p1, LV0/h0;->V:F

    .line 26
    .line 27
    iget-wide v0, p0, LV0/K;->g:J

    .line 28
    .line 29
    iput-wide v0, p1, LV0/h0;->W:J

    .line 30
    .line 31
    iget-object v0, p0, LV0/K;->h:LV0/f0;

    .line 32
    .line 33
    iput-object v0, p1, LV0/h0;->X:LV0/f0;

    .line 34
    .line 35
    iget-boolean v0, p0, LV0/K;->j:Z

    .line 36
    .line 37
    iput-boolean v0, p1, LV0/h0;->Y:Z

    .line 38
    .line 39
    iget-wide v0, p0, LV0/K;->k:J

    .line 40
    .line 41
    iput-wide v0, p1, LV0/h0;->Z:J

    .line 42
    .line 43
    iget-wide v0, p0, LV0/K;->l:J

    .line 44
    .line 45
    iput-wide v0, p1, LV0/h0;->a0:J

    .line 46
    .line 47
    iget v0, p0, LV0/K;->x:I

    .line 48
    .line 49
    iput v0, p1, LV0/h0;->b0:I

    .line 50
    .line 51
    iget p0, p0, LV0/K;->y:I

    .line 52
    .line 53
    iput p0, p1, LV0/h0;->c0:I

    .line 54
    .line 55
    iget-object p0, p1, LV0/h0;->d0:LV0/g0;

    .line 56
    .line 57
    iget-object v0, p1, LO0/i$c;->a:LO0/i$c;

    .line 58
    .line 59
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 60
    .line 61
    if-nez v0, :cond_0

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    const/4 v0, 0x2

    .line 65
    invoke-static {p1, v0}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget-object p1, p1, Lo1/d0;->U:Lo1/d0;

    .line 70
    .line 71
    if-eqz p1, :cond_1

    .line 72
    .line 73
    const/4 v0, 0x1

    .line 74
    invoke-virtual {p1, p0, v0}, Lo1/d0;->g2(Loi/l;Z)V

    .line 75
    .line 76
    .line 77
    :cond_1
    :goto_0
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_0

    .line 4
    .line 5
    :cond_0
    instance-of v0, p1, LV0/K;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :cond_1
    check-cast p1, LV0/K;

    .line 12
    .line 13
    iget v0, p1, LV0/K;->a:F

    .line 14
    .line 15
    iget v1, p0, LV0/K;->a:F

    .line 16
    .line 17
    invoke-static {v1, v0}, Ljava/lang/Float;->compare(FF)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    goto/16 :goto_1

    .line 24
    .line 25
    :cond_2
    iget v0, p0, LV0/K;->b:F

    .line 26
    .line 27
    iget v1, p1, LV0/K;->b:F

    .line 28
    .line 29
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    goto/16 :goto_1

    .line 36
    .line 37
    :cond_3
    iget v0, p0, LV0/K;->c:F

    .line 38
    .line 39
    iget v1, p1, LV0/K;->c:F

    .line 40
    .line 41
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    goto/16 :goto_1

    .line 48
    .line 49
    :cond_4
    const/4 v0, 0x0

    .line 50
    invoke-static {v0, v0}, Ljava/lang/Float;->compare(FF)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_5

    .line 55
    .line 56
    goto/16 :goto_1

    .line 57
    .line 58
    :cond_5
    invoke-static {v0, v0}, Ljava/lang/Float;->compare(FF)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_6

    .line 63
    .line 64
    goto/16 :goto_1

    .line 65
    .line 66
    :cond_6
    iget v1, p0, LV0/K;->d:F

    .line 67
    .line 68
    iget v2, p1, LV0/K;->d:F

    .line 69
    .line 70
    invoke-static {v1, v2}, Ljava/lang/Float;->compare(FF)I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_7

    .line 75
    .line 76
    goto/16 :goto_1

    .line 77
    .line 78
    :cond_7
    invoke-static {v0, v0}, Ljava/lang/Float;->compare(FF)I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_8

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_8
    invoke-static {v0, v0}, Ljava/lang/Float;->compare(FF)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_9

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_9
    iget v0, p0, LV0/K;->e:F

    .line 93
    .line 94
    iget v1, p1, LV0/K;->e:F

    .line 95
    .line 96
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_a

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_a
    iget v0, p0, LV0/K;->f:F

    .line 104
    .line 105
    iget v1, p1, LV0/K;->f:F

    .line 106
    .line 107
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_b

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_b
    iget-wide v0, p0, LV0/K;->g:J

    .line 115
    .line 116
    iget-wide v2, p1, LV0/K;->g:J

    .line 117
    .line 118
    invoke-static {v0, v1, v2, v3}, LV0/l0;->a(JJ)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-nez v0, :cond_c

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_c
    iget-object v0, p0, LV0/K;->h:LV0/f0;

    .line 126
    .line 127
    iget-object v1, p1, LV0/K;->h:LV0/f0;

    .line 128
    .line 129
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-nez v0, :cond_d

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_d
    iget-boolean v0, p0, LV0/K;->j:Z

    .line 137
    .line 138
    iget-boolean v1, p1, LV0/K;->j:Z

    .line 139
    .line 140
    if-eq v0, v1, :cond_e

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_e
    iget-wide v0, p0, LV0/K;->k:J

    .line 144
    .line 145
    iget-wide v2, p1, LV0/K;->k:J

    .line 146
    .line 147
    invoke-static {v0, v1, v2, v3}, LV0/y;->c(JJ)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-nez v0, :cond_f

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_f
    iget-wide v0, p0, LV0/K;->l:J

    .line 155
    .line 156
    iget-wide v2, p1, LV0/K;->l:J

    .line 157
    .line 158
    invoke-static {v0, v1, v2, v3}, LV0/y;->c(JJ)Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-nez v0, :cond_10

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_10
    iget v0, p0, LV0/K;->x:I

    .line 166
    .line 167
    iget v1, p1, LV0/K;->x:I

    .line 168
    .line 169
    if-ne v0, v1, :cond_11

    .line 170
    .line 171
    iget p0, p0, LV0/K;->y:I

    .line 172
    .line 173
    iget p1, p1, LV0/K;->y:I

    .line 174
    .line 175
    if-ne p0, p1, :cond_11

    .line 176
    .line 177
    :goto_0
    const/4 p0, 0x1

    .line 178
    return p0

    .line 179
    :cond_11
    :goto_1
    const/4 p0, 0x0

    .line 180
    return p0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget v0, p0, LV0/K;->a:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, LV0/K;->b:F

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v2, p0, LV0/K;->c:F

    .line 17
    .line 18
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget v3, p0, LV0/K;->d:F

    .line 32
    .line 33
    invoke-static {v3, v0, v1}, LF9/g;->b(FII)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iget v2, p0, LV0/K;->e:F

    .line 46
    .line 47
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iget v2, p0, LV0/K;->f:F

    .line 52
    .line 53
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    sget v2, LV0/l0;->c:I

    .line 58
    .line 59
    iget-wide v2, p0, LV0/K;->g:J

    .line 60
    .line 61
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    iget-object v2, p0, LV0/K;->h:LV0/f0;

    .line 66
    .line 67
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    add-int/2addr v2, v0

    .line 72
    mul-int/2addr v2, v1

    .line 73
    iget-boolean v0, p0, LV0/K;->j:Z

    .line 74
    .line 75
    const/16 v3, 0x3c1

    .line 76
    .line 77
    invoke-static {v2, v3, v0}, LF9/j;->b(IIZ)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    sget v2, LV0/y;->j:I

    .line 82
    .line 83
    iget-wide v2, p0, LV0/K;->k:J

    .line 84
    .line 85
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    iget-wide v2, p0, LV0/K;->l:J

    .line 90
    .line 91
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    iget v2, p0, LV0/K;->x:I

    .line 96
    .line 97
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iget p0, p0, LV0/K;->y:I

    .line 102
    .line 103
    invoke-static {p0, v0, v1}, LI/W;->a(III)I

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "GraphicsLayerElement(scaleX="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, LV0/K;->a:F

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", scaleY="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget v1, p0, LV0/K;->b:F

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", alpha="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget v1, p0, LV0/K;->c:F

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", translationX=0.0, translationY=0.0, shadowElevation="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v1, p0, LV0/K;->d:F

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", rotationX=0.0, rotationY=0.0, rotationZ="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget v1, p0, LV0/K;->e:F

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", cameraDistance="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget v1, p0, LV0/K;->f:F

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", transformOrigin="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-wide v1, p0, LV0/K;->g:J

    .line 69
    .line 70
    invoke-static {v1, v2}, LV0/l0;->d(J)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v1, ", shape="

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget-object v1, p0, LV0/K;->h:LV0/f0;

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v1, ", clip="

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    iget-boolean v1, p0, LV0/K;->j:Z

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v1, ", renderEffect=null, ambientShadowColor="

    .line 98
    .line 99
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    iget-wide v1, p0, LV0/K;->k:J

    .line 103
    .line 104
    const-string v3, ", spotShadowColor="

    .line 105
    .line 106
    invoke-static {v1, v2, v3, v0}, LG4/c;->f(JLjava/lang/String;Ljava/lang/StringBuilder;)V

    .line 107
    .line 108
    .line 109
    iget-wide v1, p0, LV0/K;->l:J

    .line 110
    .line 111
    invoke-static {v1, v2}, LV0/y;->i(J)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string v1, ", compositingStrategy="

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    new-instance v1, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    const-string v2, "CompositingStrategy(value="

    .line 126
    .line 127
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    iget v2, p0, LV0/K;->x:I

    .line 131
    .line 132
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const/16 v2, 0x29

    .line 136
    .line 137
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v1, ", blendMode="

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    iget p0, p0, LV0/K;->y:I

    .line 153
    .line 154
    invoke-static {p0}, LV0/q;->b(I)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    const-string p0, ", colorFilter=null)"

    .line 162
    .line 163
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    return-object p0
.end method
