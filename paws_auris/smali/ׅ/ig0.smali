.class public final Lׅ/ig0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Iterable;
.implements Ljava/util/Iterator;


# instance fields
.field public A:Z

.field public final synthetic B:I

.field public final H:Ljava/lang/Object;

.field public final K:Ljava/lang/Iterable;

.field public X:I

.field public x:I

.field public y:Z


# direct methods
.method public constructor <init>(Lׅ/kg0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/ig0;->B:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/ig0;->y:Z

    .line 3
    iput-object p1, p0, Lׅ/ig0;->K:Ljava/lang/Iterable;

    .line 4
    invoke-virtual {p0}, Lׅ/ig0;->А()V

    .line 5
    new-instance p1, Lׅ/jg0;

    const/4 v0, 0x0

    .line 6
    invoke-direct {p1, v0}, Lׅ/jg0;-><init>(I)V

    .line 7
    iput-object p1, p0, Lׅ/ig0;->H:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/un0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/ig0;->B:I

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-boolean v0, p0, Lׅ/ig0;->y:Z

    .line 10
    iput-object p1, p0, Lׅ/ig0;->K:Ljava/lang/Iterable;

    .line 11
    invoke-virtual {p0}, Lׅ/ig0;->А()V

    .line 12
    new-instance p1, Lׅ/ue;

    .line 13
    invoke-direct {p1, v0}, Lׅ/ue;-><init>(I)V

    .line 14
    iput-object p1, p0, Lׅ/ig0;->H:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public B()V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/ig0;->K:Ljava/lang/Iterable;

    .line 2
    .line 3
    check-cast v0, Lׅ/un0;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/un0;->A:[J

    .line 6
    .line 7
    array-length v1, v0

    .line 8
    :cond_0
    iget v2, p0, Lׅ/ig0;->X:I

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    add-int/2addr v2, v3

    .line 12
    iput v2, p0, Lׅ/ig0;->X:I

    .line 13
    .line 14
    if-ge v2, v1, :cond_1

    .line 15
    .line 16
    aget-wide v4, v0, v2

    .line 17
    .line 18
    const-wide/16 v6, 0x0

    .line 19
    .line 20
    cmp-long v2, v4, v6

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    iput-boolean v3, p0, Lׅ/ig0;->A:Z

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Lׅ/ig0;->A:Z

    .line 29
    .line 30
    return-void
.end method

.method public final hasNext()Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ig0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lׅ/ig0;->y:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-boolean v0, p0, Lׅ/ig0;->A:Z

    .line 11
    .line 12
    return v0

    .line 13
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 14
    .line 15
    const-string v1, "#iterator() cannot be used nested."

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw v0

    .line 21
    :pswitch_0
    iget-boolean v0, p0, Lׅ/ig0;->y:Z

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-boolean v0, p0, Lׅ/ig0;->A:Z

    .line 26
    .line 27
    return v0

    .line 28
    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 29
    .line 30
    const-string v1, "#iterator() cannot be used nested."

    .line 31
    .line 32
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v0

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ig0;->B:I

    .line 2
    .line 3
    return-object p0
.end method

.method public final next()Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Lׅ/ig0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ig0;->H:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/ue;

    .line 9
    .line 10
    iget-boolean v1, p0, Lׅ/ig0;->A:Z

    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    iget-boolean v1, p0, Lׅ/ig0;->y:Z

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, Lׅ/ig0;->K:Ljava/lang/Iterable;

    .line 19
    .line 20
    check-cast v1, Lׅ/un0;

    .line 21
    .line 22
    iget-object v2, v1, Lׅ/un0;->A:[J

    .line 23
    .line 24
    iget v3, p0, Lׅ/ig0;->X:I

    .line 25
    .line 26
    const/4 v4, -0x1

    .line 27
    if-ne v3, v4, :cond_0

    .line 28
    .line 29
    const-wide/16 v4, 0x0

    .line 30
    .line 31
    iput-wide v4, v0, Lׅ/ue;->B:J

    .line 32
    .line 33
    iget v1, v1, Lׅ/un0;->x:I

    .line 34
    .line 35
    iput v1, v0, Lׅ/ue;->А:I

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    aget-wide v4, v2, v3

    .line 39
    .line 40
    iput-wide v4, v0, Lׅ/ue;->B:J

    .line 41
    .line 42
    iget-object v1, v1, Lׅ/un0;->X:[I

    .line 43
    .line 44
    aget v1, v1, v3

    .line 45
    .line 46
    iput v1, v0, Lׅ/ue;->А:I

    .line 47
    .line 48
    :goto_0
    iput v3, p0, Lׅ/ig0;->x:I

    .line 49
    .line 50
    invoke-virtual {p0}, Lׅ/ig0;->B()V

    .line 51
    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 55
    .line 56
    const-string v1, "#iterator() cannot be used nested."

    .line 57
    .line 58
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0

    .line 62
    :cond_2
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 63
    .line 64
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 65
    .line 66
    .line 67
    throw v0

    .line 68
    :pswitch_0
    iget-object v0, p0, Lׅ/ig0;->H:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v0, Lׅ/jg0;

    .line 71
    .line 72
    iget-boolean v1, p0, Lׅ/ig0;->A:Z

    .line 73
    .line 74
    if-eqz v1, :cond_7

    .line 75
    .line 76
    iget-boolean v1, p0, Lׅ/ig0;->y:Z

    .line 77
    .line 78
    if-eqz v1, :cond_6

    .line 79
    .line 80
    iget-object v1, p0, Lׅ/ig0;->K:Ljava/lang/Iterable;

    .line 81
    .line 82
    check-cast v1, Lׅ/kg0;

    .line 83
    .line 84
    iget-object v2, v1, Lׅ/kg0;->A:[I

    .line 85
    .line 86
    iget v3, p0, Lׅ/ig0;->X:I

    .line 87
    .line 88
    const/4 v4, -0x1

    .line 89
    const/4 v5, 0x0

    .line 90
    if-ne v3, v4, :cond_3

    .line 91
    .line 92
    iput v5, v0, Lׅ/jg0;->B:I

    .line 93
    .line 94
    iget v1, v1, Lׅ/kg0;->x:I

    .line 95
    .line 96
    iput v1, v0, Lׅ/jg0;->А:I

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    aget v4, v2, v3

    .line 100
    .line 101
    iput v4, v0, Lׅ/jg0;->B:I

    .line 102
    .line 103
    iget-object v1, v1, Lׅ/kg0;->X:[I

    .line 104
    .line 105
    aget v1, v1, v3

    .line 106
    .line 107
    iput v1, v0, Lׅ/jg0;->А:I

    .line 108
    .line 109
    :goto_1
    iput v3, p0, Lׅ/ig0;->x:I

    .line 110
    .line 111
    array-length v1, v2

    .line 112
    :cond_4
    iget v3, p0, Lׅ/ig0;->X:I

    .line 113
    .line 114
    const/4 v4, 0x1

    .line 115
    add-int/2addr v3, v4

    .line 116
    iput v3, p0, Lׅ/ig0;->X:I

    .line 117
    .line 118
    if-ge v3, v1, :cond_5

    .line 119
    .line 120
    aget v3, v2, v3

    .line 121
    .line 122
    if-eqz v3, :cond_4

    .line 123
    .line 124
    iput-boolean v4, p0, Lׅ/ig0;->A:Z

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_5
    iput-boolean v5, p0, Lׅ/ig0;->A:Z

    .line 128
    .line 129
    :goto_2
    return-object v0

    .line 130
    :cond_6
    new-instance v0, Ljava/lang/RuntimeException;

    .line 131
    .line 132
    const-string v1, "#iterator() cannot be used nested."

    .line 133
    .line 134
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    throw v0

    .line 138
    :cond_7
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 139
    .line 140
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 141
    .line 142
    .line 143
    throw v0

    .line 144
    nop

    .line 145
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final remove()V
    .locals 12

    .line 1
    iget v0, p0, Lׅ/ig0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ig0;->K:Ljava/lang/Iterable;

    .line 7
    .line 8
    check-cast v0, Lׅ/un0;

    .line 9
    .line 10
    iget v1, p0, Lׅ/ig0;->x:I

    .line 11
    .line 12
    const/4 v2, -0x1

    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    iget-boolean v2, v0, Lׅ/un0;->y:Z

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    iput-boolean v1, v0, Lׅ/un0;->y:Z

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    if-ltz v1, :cond_4

    .line 24
    .line 25
    iget-object v2, v0, Lׅ/un0;->A:[J

    .line 26
    .line 27
    iget-object v3, v0, Lׅ/un0;->X:[I

    .line 28
    .line 29
    iget v4, v0, Lׅ/un0;->Р:I

    .line 30
    .line 31
    add-int/lit8 v5, v1, 0x1

    .line 32
    .line 33
    :goto_0
    and-int/2addr v5, v4

    .line 34
    aget-wide v6, v2, v5

    .line 35
    .line 36
    const-wide/16 v8, 0x0

    .line 37
    .line 38
    cmp-long v10, v6, v8

    .line 39
    .line 40
    if-eqz v10, :cond_2

    .line 41
    .line 42
    const/16 v8, 0x20

    .line 43
    .line 44
    ushr-long v8, v6, v8

    .line 45
    .line 46
    xor-long/2addr v8, v6

    .line 47
    const-wide v10, -0x61c8864680b583ebL

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    mul-long v8, v8, v10

    .line 53
    .line 54
    iget v10, v0, Lׅ/un0;->H:I

    .line 55
    .line 56
    ushr-long/2addr v8, v10

    .line 57
    long-to-int v9, v8

    .line 58
    sub-int v8, v5, v9

    .line 59
    .line 60
    and-int/2addr v8, v4

    .line 61
    sub-int v9, v1, v9

    .line 62
    .line 63
    and-int/2addr v9, v4

    .line 64
    if-le v8, v9, :cond_1

    .line 65
    .line 66
    aput-wide v6, v2, v1

    .line 67
    .line 68
    aget v6, v3, v5

    .line 69
    .line 70
    aput v6, v3, v1

    .line 71
    .line 72
    move v1, v5

    .line 73
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    aput-wide v8, v2, v1

    .line 77
    .line 78
    iget v2, p0, Lׅ/ig0;->x:I

    .line 79
    .line 80
    if-eq v1, v2, :cond_3

    .line 81
    .line 82
    iget v1, p0, Lׅ/ig0;->X:I

    .line 83
    .line 84
    add-int/lit8 v1, v1, -0x1

    .line 85
    .line 86
    iput v1, p0, Lׅ/ig0;->X:I

    .line 87
    .line 88
    :cond_3
    :goto_1
    const/4 v1, -0x2

    .line 89
    iput v1, p0, Lׅ/ig0;->x:I

    .line 90
    .line 91
    iget v1, v0, Lׅ/un0;->B:I

    .line 92
    .line 93
    add-int/lit8 v1, v1, -0x1

    .line 94
    .line 95
    iput v1, v0, Lׅ/un0;->B:I

    .line 96
    .line 97
    return-void

    .line 98
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 99
    .line 100
    const-string v1, "next must be called before remove."

    .line 101
    .line 102
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw v0

    .line 106
    :pswitch_0
    iget-object v0, p0, Lׅ/ig0;->K:Ljava/lang/Iterable;

    .line 107
    .line 108
    check-cast v0, Lׅ/kg0;

    .line 109
    .line 110
    iget v1, p0, Lׅ/ig0;->x:I

    .line 111
    .line 112
    const/4 v2, -0x1

    .line 113
    const/4 v3, 0x0

    .line 114
    if-ne v1, v2, :cond_5

    .line 115
    .line 116
    iget-boolean v2, v0, Lׅ/kg0;->y:Z

    .line 117
    .line 118
    if-eqz v2, :cond_5

    .line 119
    .line 120
    iput-boolean v3, v0, Lׅ/kg0;->y:Z

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_5
    if-ltz v1, :cond_9

    .line 124
    .line 125
    iget-object v2, v0, Lׅ/kg0;->A:[I

    .line 126
    .line 127
    iget-object v4, v0, Lׅ/kg0;->X:[I

    .line 128
    .line 129
    iget v5, v0, Lׅ/kg0;->Р:I

    .line 130
    .line 131
    add-int/lit8 v6, v1, 0x1

    .line 132
    .line 133
    :goto_2
    and-int/2addr v6, v5

    .line 134
    aget v7, v2, v6

    .line 135
    .line 136
    if-eqz v7, :cond_7

    .line 137
    .line 138
    int-to-long v8, v7

    .line 139
    const-wide v10, -0x61c8864680b583ebL

    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    mul-long v8, v8, v10

    .line 145
    .line 146
    iget v10, v0, Lׅ/kg0;->H:I

    .line 147
    .line 148
    ushr-long/2addr v8, v10

    .line 149
    long-to-int v9, v8

    .line 150
    sub-int v8, v6, v9

    .line 151
    .line 152
    and-int/2addr v8, v5

    .line 153
    sub-int v9, v1, v9

    .line 154
    .line 155
    and-int/2addr v9, v5

    .line 156
    if-le v8, v9, :cond_6

    .line 157
    .line 158
    aput v7, v2, v1

    .line 159
    .line 160
    aget v7, v4, v6

    .line 161
    .line 162
    aput v7, v4, v1

    .line 163
    .line 164
    move v1, v6

    .line 165
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_7
    aput v3, v2, v1

    .line 169
    .line 170
    iget v2, p0, Lׅ/ig0;->x:I

    .line 171
    .line 172
    if-eq v1, v2, :cond_8

    .line 173
    .line 174
    iget v1, p0, Lׅ/ig0;->X:I

    .line 175
    .line 176
    add-int/lit8 v1, v1, -0x1

    .line 177
    .line 178
    iput v1, p0, Lׅ/ig0;->X:I

    .line 179
    .line 180
    :cond_8
    :goto_3
    const/4 v1, -0x2

    .line 181
    iput v1, p0, Lׅ/ig0;->x:I

    .line 182
    .line 183
    iget v1, v0, Lׅ/kg0;->B:I

    .line 184
    .line 185
    add-int/lit8 v1, v1, -0x1

    .line 186
    .line 187
    iput v1, v0, Lׅ/kg0;->B:I

    .line 188
    .line 189
    return-void

    .line 190
    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 191
    .line 192
    const-string v1, "next must be called before remove."

    .line 193
    .line 194
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    throw v0

    .line 198
    nop

    .line 199
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final А()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/ig0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, -0x2

    .line 7
    iput v0, p0, Lׅ/ig0;->x:I

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    iput v0, p0, Lׅ/ig0;->X:I

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/ig0;->K:Ljava/lang/Iterable;

    .line 13
    .line 14
    check-cast v0, Lׅ/un0;

    .line 15
    .line 16
    iget-boolean v0, v0, Lׅ/un0;->y:Z

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, Lׅ/ig0;->A:Z

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, Lׅ/ig0;->B()V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void

    .line 28
    :pswitch_0
    const/4 v0, -0x2

    .line 29
    iput v0, p0, Lׅ/ig0;->x:I

    .line 30
    .line 31
    const/4 v0, -0x1

    .line 32
    iput v0, p0, Lׅ/ig0;->X:I

    .line 33
    .line 34
    iget-object v0, p0, Lׅ/ig0;->K:Ljava/lang/Iterable;

    .line 35
    .line 36
    check-cast v0, Lׅ/kg0;

    .line 37
    .line 38
    iget-boolean v1, v0, Lׅ/kg0;->y:Z

    .line 39
    .line 40
    const/4 v2, 0x1

    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    iput-boolean v2, p0, Lׅ/ig0;->A:Z

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iget-object v0, v0, Lׅ/kg0;->A:[I

    .line 47
    .line 48
    array-length v1, v0

    .line 49
    :cond_2
    iget v3, p0, Lׅ/ig0;->X:I

    .line 50
    .line 51
    add-int/2addr v3, v2

    .line 52
    iput v3, p0, Lׅ/ig0;->X:I

    .line 53
    .line 54
    if-ge v3, v1, :cond_3

    .line 55
    .line 56
    aget v3, v0, v3

    .line 57
    .line 58
    if-eqz v3, :cond_2

    .line 59
    .line 60
    iput-boolean v2, p0, Lׅ/ig0;->A:Z

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    const/4 v0, 0x0

    .line 64
    iput-boolean v0, p0, Lׅ/ig0;->A:Z

    .line 65
    .line 66
    :goto_1
    return-void

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
