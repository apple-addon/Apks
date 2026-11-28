.class public final Lׅ/cr;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public B:Z

.field public А:Z

.field public final В:Lcom/maxmpz/widget/list/PowerList;


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/list/PowerList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/cr;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/cr;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lׅ/cr;->B:Z

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/cr;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 11
    .line 12
    iget-object v0, v0, Lׅ/ej0;->B:Lׅ/rt;

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final B(Lׅ/c4;)V
    .locals 14

    .line 1
    iget-object v0, p0, Lׅ/cr;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 4
    .line 5
    iget-boolean v2, p0, Lׅ/cr;->А:Z

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v1, "commitDataChange !mDataChanging source="

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string p1, " me="

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-string v0, "PowerList.DataManager"

    .line 32
    .line 33
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    iget-boolean v2, p0, Lׅ/cr;->B:Z

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    if-nez v2, :cond_d

    .line 41
    .line 42
    instance-of v2, p1, Lׅ/go0;

    .line 43
    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    move-object v2, p1

    .line 47
    check-cast v2, Lׅ/go0;

    .line 48
    .line 49
    iget-boolean v4, v2, Lׅ/go0;->m:Z

    .line 50
    .line 51
    iput-boolean v3, v2, Lׅ/go0;->m:Z

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 v4, 0x0

    .line 55
    :goto_0
    const/4 v2, 0x1

    .line 56
    if-nez v4, :cond_3

    .line 57
    .line 58
    iget-object v5, v1, Lׅ/ej0;->B:Lׅ/rt;

    .line 59
    .line 60
    iget-object v6, v5, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v6, Lׅ/a61;

    .line 63
    .line 64
    if-ne p1, v6, :cond_3

    .line 65
    .line 66
    iget-object v5, v5, Lׅ/rt;->х:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v5, Lׅ/d82;

    .line 69
    .line 70
    if-eqz v5, :cond_2

    .line 71
    .line 72
    invoke-virtual {v5}, Lׅ/d82;->A()V

    .line 73
    .line 74
    .line 75
    :cond_2
    const/4 v5, 0x1

    .line 76
    goto :goto_1

    .line 77
    :cond_3
    const/4 v5, 0x0

    .line 78
    :goto_1
    iget-object v6, v1, Lׅ/ej0;->А:Lׅ/rt;

    .line 79
    .line 80
    iget-object v7, v6, Lׅ/rt;->х:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v7, Lׅ/d82;

    .line 83
    .line 84
    if-nez v4, :cond_5

    .line 85
    .line 86
    if-eqz v7, :cond_5

    .line 87
    .line 88
    iget-object v8, v1, Lׅ/ej0;->A:Lׅ/d82;

    .line 89
    .line 90
    if-ne v7, v8, :cond_4

    .line 91
    .line 92
    iget v8, v1, Lׅ/ej0;->x:I

    .line 93
    .line 94
    const/4 v9, 0x3

    .line 95
    if-ne v8, v9, :cond_5

    .line 96
    .line 97
    :cond_4
    iget-object v6, v6, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v6, Lׅ/a61;

    .line 100
    .line 101
    if-ne v6, p1, :cond_5

    .line 102
    .line 103
    iget-object v8, v1, Lׅ/ej0;->B:Lׅ/rt;

    .line 104
    .line 105
    iget-object v8, v8, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v8, Lׅ/a61;

    .line 108
    .line 109
    if-eq v6, v8, :cond_5

    .line 110
    .line 111
    invoke-virtual {v7}, Lׅ/d82;->A()V

    .line 112
    .line 113
    .line 114
    const/4 v5, 0x1

    .line 115
    :cond_5
    iget-object v6, v0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 116
    .line 117
    iget-object v7, v6, Lׅ/wn1;->X:[I

    .line 118
    .line 119
    if-eqz v7, :cond_b

    .line 120
    .line 121
    iget-object v8, v6, Lׅ/wn1;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 122
    .line 123
    iget-object v8, v8, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 124
    .line 125
    invoke-virtual {v8}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 126
    .line 127
    .line 128
    move-result-object v8

    .line 129
    invoke-static {v8}, Lׅ/s21;->o(Lׅ/aj0;)I

    .line 130
    .line 131
    .line 132
    move-result v9

    .line 133
    iget v10, v6, Lׅ/wn1;->x:I

    .line 134
    .line 135
    iget v11, p1, Lׅ/a61;->x:I

    .line 136
    .line 137
    if-eq v10, v11, :cond_6

    .line 138
    .line 139
    new-array v7, v9, [I

    .line 140
    .line 141
    iput-object v7, v6, Lׅ/wn1;->X:[I

    .line 142
    .line 143
    iput v3, v6, Lׅ/wn1;->B:I

    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_6
    iget-object v8, v8, Lׅ/aj0;->B:Lׅ/p9;

    .line 147
    .line 148
    instance-of v10, v8, Lׅ/ki0;

    .line 149
    .line 150
    const/4 v11, 0x0

    .line 151
    if-eqz v10, :cond_7

    .line 152
    .line 153
    check-cast v8, Lׅ/ki0;

    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_7
    move-object v8, v11

    .line 157
    :goto_2
    if-eqz v8, :cond_8

    .line 158
    .line 159
    iget-object v8, v8, Lׅ/ki0;->B:Lׅ/rt;

    .line 160
    .line 161
    if-eqz v8, :cond_8

    .line 162
    .line 163
    iget-object v8, v8, Lׅ/rt;->x:Ljava/lang/Object;

    .line 164
    .line 165
    move-object v11, v8

    .line 166
    check-cast v11, Lׅ/bh0;

    .line 167
    .line 168
    :cond_8
    if-eqz v11, :cond_b

    .line 169
    .line 170
    array-length v8, v7

    .line 171
    invoke-static {v9, v8}, Ljava/lang/Math;->min(II)I

    .line 172
    .line 173
    .line 174
    move-result v8

    .line 175
    new-array v9, v9, [I

    .line 176
    .line 177
    sub-int/2addr v8, v2

    .line 178
    const/4 v10, 0x0

    .line 179
    :goto_3
    const/4 v12, -0x1

    .line 180
    if-ge v12, v8, :cond_a

    .line 181
    .line 182
    invoke-interface {v11, v8}, Lׅ/bh0;->B(I)I

    .line 183
    .line 184
    .line 185
    move-result v12

    .line 186
    if-ltz v12, :cond_9

    .line 187
    .line 188
    array-length v13, v7

    .line 189
    if-ge v12, v13, :cond_9

    .line 190
    .line 191
    aget v12, v7, v12

    .line 192
    .line 193
    aput v12, v9, v8

    .line 194
    .line 195
    if-eqz v12, :cond_9

    .line 196
    .line 197
    add-int/lit8 v10, v10, 0x1

    .line 198
    .line 199
    :cond_9
    add-int/lit8 v8, v8, -0x1

    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_a
    iput v10, v6, Lׅ/wn1;->B:I

    .line 203
    .line 204
    iput-object v9, v6, Lׅ/wn1;->X:[I

    .line 205
    .line 206
    :cond_b
    :goto_4
    invoke-virtual {v0}, Lcom/maxmpz/widget/list/PowerList;->m()V

    .line 207
    .line 208
    .line 209
    if-eqz v5, :cond_c

    .line 210
    .line 211
    invoke-virtual {v1, v2, v2}, Lׅ/ej0;->р(ZZ)V

    .line 212
    .line 213
    .line 214
    :cond_c
    invoke-virtual {v0, p1, v4}, Lcom/maxmpz/widget/list/PowerList;->k(Lׅ/c4;Z)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/list/PowerList;->J(Z)V

    .line 218
    .line 219
    .line 220
    :cond_d
    iput-boolean v3, p0, Lׅ/cr;->А:Z

    .line 221
    .line 222
    return-void
.end method

.method public final А()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/cr;->B:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lׅ/cr;->B:Z

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/cr;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 9
    .line 10
    iget-boolean v1, v0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-boolean v1, v0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/maxmpz/widget/list/PowerList;->I()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final В(Lׅ/a61;)Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lׅ/cr;->А:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-boolean v0, p0, Lׅ/cr;->B:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lׅ/cr;->А:Z

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/cr;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 15
    .line 16
    iget-object v1, v1, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 17
    .line 18
    iget v2, v1, Lׅ/wn1;->Х:I

    .line 19
    .line 20
    const/4 v3, 0x3

    .line 21
    if-ne v2, v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Lׅ/wn1;->А()V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object v2, v1, Lׅ/wn1;->X:[I

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    iget v2, v1, Lׅ/wn1;->B:I

    .line 31
    .line 32
    if-lez v2, :cond_2

    .line 33
    .line 34
    iget p1, p1, Lׅ/a61;->x:I

    .line 35
    .line 36
    iput p1, v1, Lׅ/wn1;->x:I

    .line 37
    .line 38
    :cond_2
    return v0

    .line 39
    :cond_3
    new-instance v0, Ljava/lang/AssertionError;

    .line 40
    .line 41
    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    throw v0
.end method
