.class public final Lׅ/bv0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Lׅ/z12;

.field public final B:Z

.field public C:F

.field public final H:[I

.field public final K:[I

.field public O:I

.field public final P:Lׅ/bj0;

.field public final X:I

.field public a:I

.field public b:I

.field public c:F

.field public d:I

.field public e:Z

.field public f:Z

.field public g:I

.field public h:I

.field public final i:[I

.field public final j:Lׅ/bj0;

.field public k:[Lׅ/s51;

.field public final l:I

.field public m:F

.field public final n:Lׅ/ka1;

.field public o:F

.field public p:I

.field public final q:Lׅ/ka1;

.field public final x:F

.field public final y:I

.field public final А:Lׅ/s51;

.field public final В:Lcom/maxmpz/widget/list/PowerList;

.field public final К:Lׅ/k90;

.field public final Н:I

.field public О:I

.field public final Р:I

.field public С:Z

.field public final Х:I

.field public о:I

.field public р:Z

.field public final с:I

.field public у:I

.field public final х:Lׅ/qv;


# direct methods
.method public constructor <init>(Lׅ/dv0;Lcom/maxmpz/widget/list/PowerList;ZLׅ/s51;ILׅ/z12;Lׅ/qv;Lׅ/a61;IIFFI)V
    .locals 1

    .line 1
    iget-object v0, p2, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lׅ/bv0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 7
    .line 8
    iput-boolean p3, p0, Lׅ/bv0;->B:Z

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/bv0;->А:Lׅ/s51;

    .line 11
    .line 12
    iput-object p6, p0, Lׅ/bv0;->A:Lׅ/z12;

    .line 13
    .line 14
    iput-object p7, p0, Lׅ/bv0;->х:Lׅ/qv;

    .line 15
    .line 16
    iput p9, p0, Lׅ/bv0;->Х:I

    .line 17
    .line 18
    iput p10, p0, Lׅ/bv0;->X:I

    .line 19
    .line 20
    iput p11, p0, Lׅ/bv0;->x:F

    .line 21
    .line 22
    iput p13, p0, Lׅ/bv0;->y:I

    .line 23
    .line 24
    instance-of p2, p6, Lׅ/m0;

    .line 25
    .line 26
    const/4 p7, 0x0

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    check-cast p6, Lׅ/m0;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object p6, p7

    .line 33
    :goto_0
    if-eqz p6, :cond_1

    .line 34
    .line 35
    iget-object p2, p6, Lׅ/m0;->B:Lׅ/r61;

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-object p2, p7

    .line 39
    :goto_1
    instance-of p6, p2, Lׅ/k90;

    .line 40
    .line 41
    if-eqz p6, :cond_2

    .line 42
    .line 43
    check-cast p2, Lׅ/k90;

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    move-object p2, p7

    .line 47
    :goto_2
    iput-object p2, p0, Lׅ/bv0;->К:Lׅ/k90;

    .line 48
    .line 49
    const/4 p2, -0x1

    .line 50
    iput p2, p0, Lׅ/bv0;->Р:I

    .line 51
    .line 52
    new-instance p6, Lׅ/bj0;

    .line 53
    .line 54
    invoke-direct {p6}, Lׅ/bj0;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p6, p0, Lׅ/bv0;->P:Lׅ/bj0;

    .line 58
    .line 59
    iput p2, p0, Lׅ/bv0;->p:I

    .line 60
    .line 61
    iput p2, p0, Lׅ/bv0;->О:I

    .line 62
    .line 63
    mul-float p12, p12, p11

    .line 64
    .line 65
    const/high16 p10, 0x3f000000    # 0.5f

    .line 66
    .line 67
    add-float/2addr p12, p10

    .line 68
    float-to-int p10, p12

    .line 69
    iput p10, p0, Lׅ/bv0;->с:I

    .line 70
    .line 71
    const/4 p10, 0x1

    .line 72
    new-array p10, p10, [I

    .line 73
    .line 74
    iput-object p10, p0, Lׅ/bv0;->i:[I

    .line 75
    .line 76
    new-instance p10, Lׅ/bj0;

    .line 77
    .line 78
    invoke-direct {p10}, Lׅ/bj0;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object p10, p0, Lׅ/bv0;->j:Lׅ/bj0;

    .line 82
    .line 83
    const/high16 p10, 0x3f800000    # 1.0f

    .line 84
    .line 85
    iput p10, p0, Lׅ/bv0;->m:F

    .line 86
    .line 87
    new-instance p10, Lׅ/yu0;

    .line 88
    .line 89
    invoke-direct {p10, p1, p0}, Lׅ/yu0;-><init>(Lׅ/dv0;Lׅ/bv0;)V

    .line 90
    .line 91
    .line 92
    invoke-static {p10}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 93
    .line 94
    .line 95
    move-result-object p10

    .line 96
    iput-object p10, p0, Lׅ/bv0;->n:Lׅ/ka1;

    .line 97
    .line 98
    new-instance p10, Lׅ/yu0;

    .line 99
    .line 100
    invoke-direct {p10, p0, p1}, Lׅ/yu0;-><init>(Lׅ/bv0;Lׅ/dv0;)V

    .line 101
    .line 102
    .line 103
    invoke-static {p10}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iput-object p1, p0, Lׅ/bv0;->q:Lׅ/ka1;

    .line 108
    .line 109
    invoke-virtual {p4, p5}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p6, p1}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 114
    .line 115
    .line 116
    if-eqz p3, :cond_3

    .line 117
    .line 118
    iget p1, v0, Lׅ/wn1;->B:I

    .line 119
    .line 120
    if-lez p1, :cond_3

    .line 121
    .line 122
    iget-object p1, v0, Lׅ/wn1;->X:[I

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_3
    move-object p1, p7

    .line 126
    :goto_3
    iget p4, p8, Lׅ/a61;->x:I

    .line 127
    .line 128
    new-array p5, p4, [I

    .line 129
    .line 130
    iput-object p5, p0, Lׅ/bv0;->K:[I

    .line 131
    .line 132
    if-eqz p3, :cond_4

    .line 133
    .line 134
    iget p6, v0, Lׅ/wn1;->A:I

    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_4
    move p6, p4

    .line 138
    :goto_4
    iput p6, p0, Lׅ/bv0;->l:I

    .line 139
    .line 140
    if-eqz p3, :cond_5

    .line 141
    .line 142
    iget p6, v0, Lׅ/wn1;->B:I

    .line 143
    .line 144
    new-array p7, p6, [I

    .line 145
    .line 146
    :cond_5
    iput-object p7, p0, Lׅ/bv0;->H:[I

    .line 147
    .line 148
    const/4 p6, 0x0

    .line 149
    if-eqz p3, :cond_c

    .line 150
    .line 151
    if-eqz p1, :cond_c

    .line 152
    .line 153
    if-eqz p7, :cond_c

    .line 154
    .line 155
    const/4 p3, 0x0

    .line 156
    const/4 p8, 0x0

    .line 157
    const/4 p10, -0x1

    .line 158
    :goto_5
    if-ge p6, p4, :cond_a

    .line 159
    .line 160
    if-ne p6, p9, :cond_6

    .line 161
    .line 162
    move p10, p3

    .line 163
    :cond_6
    aget p11, p1, p6

    .line 164
    .line 165
    if-eqz p11, :cond_7

    .line 166
    .line 167
    if-ne p6, p9, :cond_8

    .line 168
    .line 169
    :cond_7
    add-int/lit8 p11, p3, 0x1

    .line 170
    .line 171
    aput p6, p5, p3

    .line 172
    .line 173
    move p3, p11

    .line 174
    :cond_8
    aget p11, p1, p6

    .line 175
    .line 176
    if-eqz p11, :cond_9

    .line 177
    .line 178
    add-int/lit8 p11, p8, 0x1

    .line 179
    .line 180
    aput p6, p7, p8

    .line 181
    .line 182
    move p8, p11

    .line 183
    :cond_9
    add-int/lit8 p6, p6, 0x1

    .line 184
    .line 185
    goto :goto_5

    .line 186
    :cond_a
    move p1, p3

    .line 187
    :goto_6
    if-ge p1, p4, :cond_b

    .line 188
    .line 189
    aput p2, p5, p1

    .line 190
    .line 191
    add-int/lit8 p1, p1, 0x1

    .line 192
    .line 193
    goto :goto_6

    .line 194
    :cond_b
    iput p10, p0, Lׅ/bv0;->Р:I

    .line 195
    .line 196
    move p4, p3

    .line 197
    goto :goto_8

    .line 198
    :cond_c
    :goto_7
    if-ge p6, p4, :cond_d

    .line 199
    .line 200
    aput p6, p5, p6

    .line 201
    .line 202
    add-int/lit8 p6, p6, 0x1

    .line 203
    .line 204
    goto :goto_7

    .line 205
    :cond_d
    iput p9, p0, Lׅ/bv0;->Р:I

    .line 206
    .line 207
    :goto_8
    iput p4, p0, Lׅ/bv0;->Н:I

    .line 208
    .line 209
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 13

    .line 1
    iget v0, p0, Lׅ/bv0;->у:I

    .line 2
    .line 3
    iget-boolean v1, p0, Lׅ/bv0;->р:Z

    .line 4
    .line 5
    iget-boolean v2, p0, Lׅ/bv0;->С:Z

    .line 6
    .line 7
    iget v3, p0, Lׅ/bv0;->p:I

    .line 8
    .line 9
    iget v4, p0, Lׅ/bv0;->О:I

    .line 10
    .line 11
    iget v5, p0, Lׅ/bv0;->O:I

    .line 12
    .line 13
    iget v6, p0, Lׅ/bv0;->о:I

    .line 14
    .line 15
    iget v7, p0, Lׅ/bv0;->o:F

    .line 16
    .line 17
    iget v8, p0, Lׅ/bv0;->C:F

    .line 18
    .line 19
    iget v9, p0, Lׅ/bv0;->c:F

    .line 20
    .line 21
    iget-object v10, p0, Lׅ/bv0;->K:[I

    .line 22
    .line 23
    invoke-static {v10}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v10

    .line 27
    new-instance v11, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v12, "GridDragHelper.State{state="

    .line 30
    .line 31
    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v0, ", draggedItem="

    .line 38
    .line 39
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lׅ/bv0;->А:Lׅ/s51;

    .line 43
    .line 44
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v0, ", list="

    .line 48
    .line 49
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lׅ/bv0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 53
    .line 54
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v0, ", touchDraggingSupport="

    .line 58
    .line 59
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lׅ/bv0;->A:Lׅ/z12;

    .line 63
    .line 64
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v0, ", scroller="

    .line 68
    .line 69
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lׅ/bv0;->К:Lׅ/k90;

    .line 73
    .line 74
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v0, ", endListener="

    .line 78
    .line 79
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lׅ/bv0;->х:Lׅ/qv;

    .line 83
    .line 84
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v0, ", touchInProgress="

    .line 88
    .line 89
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v0, ", forceDraggedXYCoordss="

    .line 96
    .line 97
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v0, ", gapPos="

    .line 104
    .line 105
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v0, ", prevOverlappedPos="

    .line 109
    .line 110
    const-string v1, ", gapX="

    .line 111
    .line 112
    invoke-static {v11, v3, v0, v4, v1}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 113
    .line 114
    .line 115
    const-string v0, ", gapY="

    .line 116
    .line 117
    const-string v1, ", draggedX="

    .line 118
    .line 119
    invoke-static {v11, v5, v0, v6, v1}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const-string v0, ", draggedY="

    .line 126
    .line 127
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v0, ", previousBackgroundlevel="

    .line 134
    .line 135
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    iget v0, p0, Lׅ/bv0;->X:I

    .line 139
    .line 140
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v0, ", accumulatedScrolledOffset="

    .line 144
    .line 145
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    const-string v0, ", remapPoses="

    .line 152
    .line 153
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    const-string v0, ", overlapSearchPadding="

    .line 160
    .line 161
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    iget v0, p0, Lׅ/bv0;->с:I

    .line 165
    .line 166
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    const-string v0, ", density="

    .line 170
    .line 171
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    iget v0, p0, Lׅ/bv0;->x:F

    .line 175
    .line 176
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    const-string v0, ", dragItemBackAnim="

    .line 180
    .line 181
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    iget-object v0, p0, Lׅ/bv0;->q:Lׅ/ka1;

    .line 185
    .line 186
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    const-string v0, ", maxOvershoot="

    .line 190
    .line 191
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    const-string v0, "}"

    .line 195
    .line 196
    iget v1, p0, Lׅ/bv0;->y:I

    .line 197
    .line 198
    invoke-static {v1, v0, v11}, Lׅ/hw1;->у(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    return-object v0
.end method

.method public final В(IIZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/bv0;->K:[I

    .line 2
    .line 3
    if-eqz p3, :cond_2

    .line 4
    .line 5
    sub-int p3, p1, p2

    .line 6
    .line 7
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const/4 v1, 0x1

    .line 12
    if-le p3, v1, :cond_2

    .line 13
    .line 14
    if-ge p1, p2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, -0x1

    .line 18
    :goto_0
    if-eq p1, p2, :cond_1

    .line 19
    .line 20
    add-int p3, p1, v1

    .line 21
    .line 22
    aget v2, v0, p1

    .line 23
    .line 24
    aget v3, v0, p3

    .line 25
    .line 26
    aput v3, v0, p1

    .line 27
    .line 28
    aput v2, v0, p3

    .line 29
    .line 30
    move p1, p3

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void

    .line 33
    :cond_2
    aget p3, v0, p1

    .line 34
    .line 35
    aget v1, v0, p2

    .line 36
    .line 37
    aput v1, v0, p1

    .line 38
    .line 39
    aput p3, v0, p2

    .line 40
    .line 41
    return-void
.end method
