.class public abstract Lׅ/vf0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Z

.field public final synthetic B:I

.field public final K:Ljava/lang/Iterable;

.field public X:I

.field public x:I

.field public y:Z


# direct methods
.method public constructor <init>(Lׅ/en0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/vf0;->B:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-boolean v0, p0, Lׅ/vf0;->y:Z

    .line 3
    iput-object p1, p0, Lׅ/vf0;->K:Ljava/lang/Iterable;

    .line 4
    invoke-virtual {p0}, Lׅ/vf0;->А()V

    return-void
.end method

.method public constructor <init>(Lׅ/xf0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/vf0;->B:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lׅ/vf0;->y:Z

    .line 7
    iput-object p1, p0, Lׅ/vf0;->K:Ljava/lang/Iterable;

    .line 8
    invoke-virtual {p0}, Lׅ/vf0;->А()V

    return-void
.end method


# virtual methods
.method public final B()V
    .locals 8

    .line 1
    iget v0, p0, Lׅ/vf0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/vf0;->K:Ljava/lang/Iterable;

    .line 7
    .line 8
    check-cast v0, Lׅ/en0;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/en0;->A:[J

    .line 11
    .line 12
    array-length v1, v0

    .line 13
    :cond_0
    iget v2, p0, Lׅ/vf0;->X:I

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    add-int/2addr v2, v3

    .line 17
    iput v2, p0, Lׅ/vf0;->X:I

    .line 18
    .line 19
    if-ge v2, v1, :cond_1

    .line 20
    .line 21
    aget-wide v4, v0, v2

    .line 22
    .line 23
    const-wide/16 v6, 0x0

    .line 24
    .line 25
    cmp-long v2, v4, v6

    .line 26
    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    iput-boolean v3, p0, Lׅ/vf0;->A:Z

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v0, 0x0

    .line 33
    iput-boolean v0, p0, Lׅ/vf0;->A:Z

    .line 34
    .line 35
    :goto_0
    return-void

    .line 36
    :pswitch_0
    iget-object v0, p0, Lׅ/vf0;->K:Ljava/lang/Iterable;

    .line 37
    .line 38
    check-cast v0, Lׅ/xf0;

    .line 39
    .line 40
    iget-object v0, v0, Lׅ/xf0;->A:[I

    .line 41
    .line 42
    array-length v1, v0

    .line 43
    :cond_2
    iget v2, p0, Lׅ/vf0;->X:I

    .line 44
    .line 45
    const/4 v3, 0x1

    .line 46
    add-int/2addr v2, v3

    .line 47
    iput v2, p0, Lׅ/vf0;->X:I

    .line 48
    .line 49
    if-ge v2, v1, :cond_3

    .line 50
    .line 51
    aget v2, v0, v2

    .line 52
    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    iput-boolean v3, p0, Lׅ/vf0;->A:Z

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    const/4 v0, 0x0

    .line 59
    iput-boolean v0, p0, Lׅ/vf0;->A:Z

    .line 60
    .line 61
    :goto_1
    return-void

    .line 62
    nop

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final remove()V
    .locals 12

    .line 1
    iget v0, p0, Lׅ/vf0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/vf0;->K:Ljava/lang/Iterable;

    .line 7
    .line 8
    check-cast v0, Lׅ/en0;

    .line 9
    .line 10
    iget v1, p0, Lׅ/vf0;->x:I

    .line 11
    .line 12
    const/4 v2, -0x1

    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    iget-boolean v2, v0, Lׅ/en0;->y:Z

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    iput-boolean v1, v0, Lׅ/en0;->y:Z

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    if-ltz v1, :cond_4

    .line 24
    .line 25
    iget-object v2, v0, Lׅ/en0;->A:[J

    .line 26
    .line 27
    iget-object v3, v0, Lׅ/en0;->X:[Ljava/lang/Object;

    .line 28
    .line 29
    iget v4, v0, Lׅ/en0;->Р:I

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
    invoke-virtual {v0, v6, v7}, Lׅ/en0;->х(J)I

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    sub-int v9, v5, v8

    .line 47
    .line 48
    and-int/2addr v9, v4

    .line 49
    sub-int v8, v1, v8

    .line 50
    .line 51
    and-int/2addr v8, v4

    .line 52
    if-le v9, v8, :cond_1

    .line 53
    .line 54
    aput-wide v6, v2, v1

    .line 55
    .line 56
    aget-object v6, v3, v5

    .line 57
    .line 58
    aput-object v6, v3, v1

    .line 59
    .line 60
    move v1, v5

    .line 61
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    aput-wide v8, v2, v1

    .line 65
    .line 66
    const/4 v2, 0x0

    .line 67
    aput-object v2, v3, v1

    .line 68
    .line 69
    iget v2, p0, Lׅ/vf0;->x:I

    .line 70
    .line 71
    if-eq v1, v2, :cond_3

    .line 72
    .line 73
    iget v1, p0, Lׅ/vf0;->X:I

    .line 74
    .line 75
    add-int/lit8 v1, v1, -0x1

    .line 76
    .line 77
    iput v1, p0, Lׅ/vf0;->X:I

    .line 78
    .line 79
    :cond_3
    :goto_1
    const/4 v1, -0x2

    .line 80
    iput v1, p0, Lׅ/vf0;->x:I

    .line 81
    .line 82
    iget v1, v0, Lׅ/en0;->B:I

    .line 83
    .line 84
    add-int/lit8 v1, v1, -0x1

    .line 85
    .line 86
    iput v1, v0, Lׅ/en0;->B:I

    .line 87
    .line 88
    return-void

    .line 89
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 90
    .line 91
    const-string v1, "next must be called before remove."

    .line 92
    .line 93
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw v0

    .line 97
    :pswitch_0
    iget-object v0, p0, Lׅ/vf0;->K:Ljava/lang/Iterable;

    .line 98
    .line 99
    check-cast v0, Lׅ/xf0;

    .line 100
    .line 101
    iget v1, p0, Lׅ/vf0;->x:I

    .line 102
    .line 103
    const/4 v2, -0x1

    .line 104
    const/4 v3, 0x0

    .line 105
    if-ne v1, v2, :cond_5

    .line 106
    .line 107
    iget-boolean v2, v0, Lׅ/xf0;->y:Z

    .line 108
    .line 109
    if-eqz v2, :cond_5

    .line 110
    .line 111
    iput-boolean v3, v0, Lׅ/xf0;->y:Z

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_5
    if-ltz v1, :cond_9

    .line 115
    .line 116
    iget-object v2, v0, Lׅ/xf0;->A:[I

    .line 117
    .line 118
    iget-object v4, v0, Lׅ/xf0;->X:[Ljava/lang/Object;

    .line 119
    .line 120
    iget v5, v0, Lׅ/xf0;->Р:I

    .line 121
    .line 122
    add-int/lit8 v6, v1, 0x1

    .line 123
    .line 124
    :goto_2
    and-int/2addr v6, v5

    .line 125
    aget v7, v2, v6

    .line 126
    .line 127
    if-eqz v7, :cond_7

    .line 128
    .line 129
    int-to-long v8, v7

    .line 130
    const-wide v10, -0x61c8864680b583ebL

    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    mul-long v8, v8, v10

    .line 136
    .line 137
    iget v10, v0, Lׅ/xf0;->H:I

    .line 138
    .line 139
    ushr-long/2addr v8, v10

    .line 140
    long-to-int v9, v8

    .line 141
    sub-int v8, v6, v9

    .line 142
    .line 143
    and-int/2addr v8, v5

    .line 144
    sub-int v9, v1, v9

    .line 145
    .line 146
    and-int/2addr v9, v5

    .line 147
    if-le v8, v9, :cond_6

    .line 148
    .line 149
    aput v7, v2, v1

    .line 150
    .line 151
    aget-object v7, v4, v6

    .line 152
    .line 153
    aput-object v7, v4, v1

    .line 154
    .line 155
    move v1, v6

    .line 156
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_7
    aput v3, v2, v1

    .line 160
    .line 161
    const/4 v2, 0x0

    .line 162
    aput-object v2, v4, v1

    .line 163
    .line 164
    iget v2, p0, Lׅ/vf0;->x:I

    .line 165
    .line 166
    if-eq v1, v2, :cond_8

    .line 167
    .line 168
    iget v1, p0, Lׅ/vf0;->X:I

    .line 169
    .line 170
    add-int/lit8 v1, v1, -0x1

    .line 171
    .line 172
    iput v1, p0, Lׅ/vf0;->X:I

    .line 173
    .line 174
    :cond_8
    :goto_3
    const/4 v1, -0x2

    .line 175
    iput v1, p0, Lׅ/vf0;->x:I

    .line 176
    .line 177
    iget v1, v0, Lׅ/xf0;->B:I

    .line 178
    .line 179
    add-int/lit8 v1, v1, -0x1

    .line 180
    .line 181
    iput v1, v0, Lׅ/xf0;->B:I

    .line 182
    .line 183
    return-void

    .line 184
    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 185
    .line 186
    const-string v1, "next must be called before remove."

    .line 187
    .line 188
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw v0

    .line 192
    nop

    .line 193
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final А()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/vf0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, -0x2

    .line 7
    iput v0, p0, Lׅ/vf0;->x:I

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    iput v0, p0, Lׅ/vf0;->X:I

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/vf0;->K:Ljava/lang/Iterable;

    .line 13
    .line 14
    check-cast v0, Lׅ/en0;

    .line 15
    .line 16
    iget-boolean v0, v0, Lׅ/en0;->y:Z

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, Lׅ/vf0;->A:Z

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, Lׅ/vf0;->B()V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void

    .line 28
    :pswitch_0
    const/4 v0, -0x2

    .line 29
    iput v0, p0, Lׅ/vf0;->x:I

    .line 30
    .line 31
    const/4 v0, -0x1

    .line 32
    iput v0, p0, Lׅ/vf0;->X:I

    .line 33
    .line 34
    iget-object v0, p0, Lׅ/vf0;->K:Ljava/lang/Iterable;

    .line 35
    .line 36
    check-cast v0, Lׅ/xf0;

    .line 37
    .line 38
    iget-boolean v0, v0, Lׅ/xf0;->y:Z

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    iput-boolean v0, p0, Lׅ/vf0;->A:Z

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {p0}, Lׅ/vf0;->B()V

    .line 47
    .line 48
    .line 49
    :goto_1
    return-void

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
