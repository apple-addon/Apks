.class public final Ld2/e;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lc2/f;

.field public b:Z

.field public c:Z

.field public final d:Lc2/f;

.field public final e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ld2/p;",
            ">;"
        }
    .end annotation
.end field

.field public f:Ld2/b$b;

.field public final g:Ld2/b$a;

.field public final h:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ld2/m;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc2/f;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Ld2/e;->b:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Ld2/e;->c:Z

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Ld2/e;->e:Ljava/util/ArrayList;

    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Ld2/e;->f:Ld2/b$b;

    .line 23
    .line 24
    new-instance v0, Ld2/b$a;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Ld2/e;->g:Ld2/b$a;

    .line 30
    .line 31
    new-instance v0, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Ld2/e;->h:Ljava/util/ArrayList;

    .line 37
    .line 38
    iput-object p1, p0, Ld2/e;->a:Lc2/f;

    .line 39
    .line 40
    iput-object p1, p0, Ld2/e;->d:Lc2/f;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final a(Ld2/f;ILjava/util/ArrayList;Ld2/m;)V
    .locals 6

    .line 1
    iget-object p1, p1, Ld2/f;->d:Ld2/p;

    .line 2
    .line 3
    iget-object v0, p1, Ld2/p;->c:Ld2/m;

    .line 4
    .line 5
    if-nez v0, :cond_a

    .line 6
    .line 7
    iget-object v0, p0, Ld2/e;->a:Lc2/f;

    .line 8
    .line 9
    iget-object v1, v0, Lc2/e;->d:Ld2/l;

    .line 10
    .line 11
    if-eq p1, v1, :cond_a

    .line 12
    .line 13
    iget-object v0, v0, Lc2/e;->e:Ld2/n;

    .line 14
    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    goto/16 :goto_6

    .line 18
    .line 19
    :cond_0
    if-nez p4, :cond_1

    .line 20
    .line 21
    new-instance p4, Ld2/m;

    .line 22
    .line 23
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iput-object v0, p4, Ld2/m;->a:Ld2/p;

    .line 28
    .line 29
    new-instance v0, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p4, Ld2/m;->b:Ljava/util/ArrayList;

    .line 35
    .line 36
    iput-object p1, p4, Ld2/m;->a:Ld2/p;

    .line 37
    .line 38
    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    :cond_1
    iput-object p4, p1, Ld2/p;->c:Ld2/m;

    .line 42
    .line 43
    iget-object v0, p4, Ld2/m;->b:Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    iget-object v0, p1, Ld2/p;->h:Ld2/f;

    .line 49
    .line 50
    iget-object v1, v0, Ld2/f;->k:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_3

    .line 61
    .line 62
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Ld2/d;

    .line 67
    .line 68
    instance-of v3, v2, Ld2/f;

    .line 69
    .line 70
    if-eqz v3, :cond_2

    .line 71
    .line 72
    check-cast v2, Ld2/f;

    .line 73
    .line 74
    invoke-virtual {p0, v2, p2, p3, p4}, Ld2/e;->a(Ld2/f;ILjava/util/ArrayList;Ld2/m;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    iget-object v1, p1, Ld2/p;->i:Ld2/f;

    .line 79
    .line 80
    iget-object v2, v1, Ld2/f;->k:Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    :cond_4
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-eqz v3, :cond_5

    .line 91
    .line 92
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    check-cast v3, Ld2/d;

    .line 97
    .line 98
    instance-of v4, v3, Ld2/f;

    .line 99
    .line 100
    if-eqz v4, :cond_4

    .line 101
    .line 102
    check-cast v3, Ld2/f;

    .line 103
    .line 104
    invoke-virtual {p0, v3, p2, p3, p4}, Ld2/e;->a(Ld2/f;ILjava/util/ArrayList;Ld2/m;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_5
    const/4 v2, 0x1

    .line 109
    if-ne p2, v2, :cond_7

    .line 110
    .line 111
    instance-of v3, p1, Ld2/n;

    .line 112
    .line 113
    if-eqz v3, :cond_7

    .line 114
    .line 115
    move-object v3, p1

    .line 116
    check-cast v3, Ld2/n;

    .line 117
    .line 118
    iget-object v3, v3, Ld2/n;->k:Ld2/f;

    .line 119
    .line 120
    iget-object v3, v3, Ld2/f;->k:Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    :cond_6
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    if-eqz v4, :cond_7

    .line 131
    .line 132
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    check-cast v4, Ld2/d;

    .line 137
    .line 138
    instance-of v5, v4, Ld2/f;

    .line 139
    .line 140
    if-eqz v5, :cond_6

    .line 141
    .line 142
    check-cast v4, Ld2/f;

    .line 143
    .line 144
    invoke-virtual {p0, v4, p2, p3, p4}, Ld2/e;->a(Ld2/f;ILjava/util/ArrayList;Ld2/m;)V

    .line 145
    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_7
    iget-object v0, v0, Ld2/f;->l:Ljava/util/ArrayList;

    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    if-eqz v3, :cond_8

    .line 159
    .line 160
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    check-cast v3, Ld2/f;

    .line 165
    .line 166
    invoke-virtual {p0, v3, p2, p3, p4}, Ld2/e;->a(Ld2/f;ILjava/util/ArrayList;Ld2/m;)V

    .line 167
    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_8
    iget-object v0, v1, Ld2/f;->l:Ljava/util/ArrayList;

    .line 171
    .line 172
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    if-eqz v1, :cond_9

    .line 181
    .line 182
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    check-cast v1, Ld2/f;

    .line 187
    .line 188
    invoke-virtual {p0, v1, p2, p3, p4}, Ld2/e;->a(Ld2/f;ILjava/util/ArrayList;Ld2/m;)V

    .line 189
    .line 190
    .line 191
    goto :goto_4

    .line 192
    :cond_9
    if-ne p2, v2, :cond_a

    .line 193
    .line 194
    instance-of v0, p1, Ld2/n;

    .line 195
    .line 196
    if-eqz v0, :cond_a

    .line 197
    .line 198
    check-cast p1, Ld2/n;

    .line 199
    .line 200
    iget-object p1, p1, Ld2/n;->k:Ld2/f;

    .line 201
    .line 202
    iget-object p1, p1, Ld2/f;->l:Ljava/util/ArrayList;

    .line 203
    .line 204
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-eqz v0, :cond_a

    .line 213
    .line 214
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    check-cast v0, Ld2/f;

    .line 219
    .line 220
    invoke-virtual {p0, v0, p2, p3, p4}, Ld2/e;->a(Ld2/f;ILjava/util/ArrayList;Ld2/m;)V

    .line 221
    .line 222
    .line 223
    goto :goto_5

    .line 224
    :cond_a
    :goto_6
    return-void
.end method

.method public final b(Lc2/f;)V
    .locals 22

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    iget-object v1, v0, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_29

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    move-object v4, v2

    .line 20
    check-cast v4, Lc2/e;

    .line 21
    .line 22
    iget-object v2, v4, Lc2/e;->V:[Lc2/e$b;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    aget-object v5, v2, v3

    .line 26
    .line 27
    const/4 v9, 0x1

    .line 28
    aget-object v2, v2, v9

    .line 29
    .line 30
    iget v6, v4, Lc2/e;->j0:I

    .line 31
    .line 32
    const/16 v7, 0x8

    .line 33
    .line 34
    if-ne v6, v7, :cond_1

    .line 35
    .line 36
    iput-boolean v9, v4, Lc2/e;->a:Z

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget v6, v4, Lc2/e;->x:F

    .line 40
    .line 41
    const/high16 v10, 0x3f800000    # 1.0f

    .line 42
    .line 43
    cmpg-float v7, v6, v10

    .line 44
    .line 45
    const/4 v8, 0x2

    .line 46
    if-gez v7, :cond_2

    .line 47
    .line 48
    sget-object v7, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 49
    .line 50
    if-ne v5, v7, :cond_2

    .line 51
    .line 52
    iput v8, v4, Lc2/e;->s:I

    .line 53
    .line 54
    :cond_2
    iget v7, v4, Lc2/e;->A:F

    .line 55
    .line 56
    cmpg-float v11, v7, v10

    .line 57
    .line 58
    if-gez v11, :cond_3

    .line 59
    .line 60
    sget-object v11, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 61
    .line 62
    if-ne v2, v11, :cond_3

    .line 63
    .line 64
    iput v8, v4, Lc2/e;->t:I

    .line 65
    .line 66
    :cond_3
    iget v11, v4, Lc2/e;->Z:F

    .line 67
    .line 68
    const/4 v12, 0x0

    .line 69
    cmpl-float v11, v11, v12

    .line 70
    .line 71
    const/4 v12, 0x3

    .line 72
    if-lez v11, :cond_9

    .line 73
    .line 74
    sget-object v11, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 75
    .line 76
    if-ne v5, v11, :cond_5

    .line 77
    .line 78
    sget-object v13, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 79
    .line 80
    if-eq v2, v13, :cond_4

    .line 81
    .line 82
    sget-object v13, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 83
    .line 84
    if-ne v2, v13, :cond_5

    .line 85
    .line 86
    :cond_4
    iput v12, v4, Lc2/e;->s:I

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_5
    if-ne v2, v11, :cond_7

    .line 90
    .line 91
    sget-object v13, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 92
    .line 93
    if-eq v5, v13, :cond_6

    .line 94
    .line 95
    sget-object v13, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 96
    .line 97
    if-ne v5, v13, :cond_7

    .line 98
    .line 99
    :cond_6
    iput v12, v4, Lc2/e;->t:I

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_7
    if-ne v5, v11, :cond_9

    .line 103
    .line 104
    if-ne v2, v11, :cond_9

    .line 105
    .line 106
    iget v11, v4, Lc2/e;->s:I

    .line 107
    .line 108
    if-nez v11, :cond_8

    .line 109
    .line 110
    iput v12, v4, Lc2/e;->s:I

    .line 111
    .line 112
    :cond_8
    iget v11, v4, Lc2/e;->t:I

    .line 113
    .line 114
    if-nez v11, :cond_9

    .line 115
    .line 116
    iput v12, v4, Lc2/e;->t:I

    .line 117
    .line 118
    :cond_9
    :goto_1
    sget-object v11, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 119
    .line 120
    iget-object v13, v4, Lc2/e;->M:Lc2/d;

    .line 121
    .line 122
    iget-object v14, v4, Lc2/e;->K:Lc2/d;

    .line 123
    .line 124
    if-ne v5, v11, :cond_b

    .line 125
    .line 126
    iget v15, v4, Lc2/e;->s:I

    .line 127
    .line 128
    if-ne v15, v9, :cond_b

    .line 129
    .line 130
    iget-object v15, v14, Lc2/d;->f:Lc2/d;

    .line 131
    .line 132
    if-eqz v15, :cond_a

    .line 133
    .line 134
    iget-object v15, v13, Lc2/d;->f:Lc2/d;

    .line 135
    .line 136
    if-nez v15, :cond_b

    .line 137
    .line 138
    :cond_a
    sget-object v5, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 139
    .line 140
    :cond_b
    iget-object v15, v4, Lc2/e;->N:Lc2/d;

    .line 141
    .line 142
    move/from16 v16, v3

    .line 143
    .line 144
    iget-object v3, v4, Lc2/e;->L:Lc2/d;

    .line 145
    .line 146
    move/from16 v17, v10

    .line 147
    .line 148
    if-ne v2, v11, :cond_d

    .line 149
    .line 150
    iget v10, v4, Lc2/e;->t:I

    .line 151
    .line 152
    if-ne v10, v9, :cond_d

    .line 153
    .line 154
    iget-object v10, v3, Lc2/d;->f:Lc2/d;

    .line 155
    .line 156
    if-eqz v10, :cond_c

    .line 157
    .line 158
    iget-object v10, v15, Lc2/d;->f:Lc2/d;

    .line 159
    .line 160
    if-nez v10, :cond_d

    .line 161
    .line 162
    :cond_c
    sget-object v2, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 163
    .line 164
    :cond_d
    iget-object v10, v4, Lc2/e;->d:Ld2/l;

    .line 165
    .line 166
    iput-object v5, v10, Ld2/p;->d:Lc2/e$b;

    .line 167
    .line 168
    iget v8, v4, Lc2/e;->s:I

    .line 169
    .line 170
    iput v8, v10, Ld2/p;->a:I

    .line 171
    .line 172
    iget-object v10, v4, Lc2/e;->e:Ld2/n;

    .line 173
    .line 174
    iput-object v2, v10, Ld2/p;->d:Lc2/e$b;

    .line 175
    .line 176
    iget v9, v4, Lc2/e;->t:I

    .line 177
    .line 178
    iput v9, v10, Ld2/p;->a:I

    .line 179
    .line 180
    sget-object v10, Lc2/e$b;->MATCH_PARENT:Lc2/e$b;

    .line 181
    .line 182
    if-eq v5, v10, :cond_e

    .line 183
    .line 184
    sget-object v12, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 185
    .line 186
    if-eq v5, v12, :cond_e

    .line 187
    .line 188
    sget-object v12, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 189
    .line 190
    if-ne v5, v12, :cond_10

    .line 191
    .line 192
    :cond_e
    if-eq v2, v10, :cond_f

    .line 193
    .line 194
    sget-object v12, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 195
    .line 196
    if-eq v2, v12, :cond_f

    .line 197
    .line 198
    sget-object v12, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 199
    .line 200
    if-ne v2, v12, :cond_10

    .line 201
    .line 202
    :cond_f
    move-object v7, v5

    .line 203
    goto/16 :goto_7

    .line 204
    .line 205
    :cond_10
    iget-object v3, v4, Lc2/e;->S:[Lc2/d;

    .line 206
    .line 207
    const/high16 v12, 0x3f000000    # 0.5f

    .line 208
    .line 209
    move-object v13, v5

    .line 210
    if-ne v5, v11, :cond_12

    .line 211
    .line 212
    sget-object v5, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 213
    .line 214
    if-eq v2, v5, :cond_11

    .line 215
    .line 216
    sget-object v14, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 217
    .line 218
    if-ne v2, v14, :cond_12

    .line 219
    .line 220
    :cond_11
    const/4 v14, 0x3

    .line 221
    goto :goto_2

    .line 222
    :cond_12
    move v15, v7

    .line 223
    move-object v7, v2

    .line 224
    goto/16 :goto_3

    .line 225
    .line 226
    :goto_2
    if-ne v8, v14, :cond_14

    .line 227
    .line 228
    if-ne v2, v5, :cond_13

    .line 229
    .line 230
    const/4 v6, 0x0

    .line 231
    const/4 v8, 0x0

    .line 232
    move-object v7, v5

    .line 233
    move-object/from16 v3, p0

    .line 234
    .line 235
    invoke-virtual/range {v3 .. v8}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 236
    .line 237
    .line 238
    :cond_13
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 239
    .line 240
    .line 241
    move-result v8

    .line 242
    int-to-float v2, v8

    .line 243
    iget v3, v4, Lc2/e;->Z:F

    .line 244
    .line 245
    mul-float/2addr v2, v3

    .line 246
    add-float/2addr v2, v12

    .line 247
    float-to-int v6, v2

    .line 248
    sget-object v5, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 249
    .line 250
    move-object v7, v5

    .line 251
    move-object/from16 v3, p0

    .line 252
    .line 253
    invoke-virtual/range {v3 .. v8}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 254
    .line 255
    .line 256
    iget-object v2, v4, Lc2/e;->d:Ld2/l;

    .line 257
    .line 258
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 259
    .line 260
    invoke-virtual {v4}, Lc2/e;->v()I

    .line 261
    .line 262
    .line 263
    move-result v3

    .line 264
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 265
    .line 266
    .line 267
    iget-object v2, v4, Lc2/e;->e:Ld2/n;

    .line 268
    .line 269
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 270
    .line 271
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 276
    .line 277
    .line 278
    const/4 v5, 0x1

    .line 279
    iput-boolean v5, v4, Lc2/e;->a:Z

    .line 280
    .line 281
    goto/16 :goto_0

    .line 282
    .line 283
    :cond_14
    move-object v14, v5

    .line 284
    const/4 v5, 0x1

    .line 285
    if-ne v8, v5, :cond_15

    .line 286
    .line 287
    const/4 v6, 0x0

    .line 288
    const/4 v8, 0x0

    .line 289
    move-object/from16 v3, p0

    .line 290
    .line 291
    move-object v7, v2

    .line 292
    move-object v5, v14

    .line 293
    invoke-virtual/range {v3 .. v8}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 294
    .line 295
    .line 296
    iget-object v2, v4, Lc2/e;->d:Ld2/l;

    .line 297
    .line 298
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 299
    .line 300
    invoke-virtual {v4}, Lc2/e;->v()I

    .line 301
    .line 302
    .line 303
    move-result v3

    .line 304
    iput v3, v2, Ld2/g;->m:I

    .line 305
    .line 306
    goto/16 :goto_0

    .line 307
    .line 308
    :cond_15
    move v5, v7

    .line 309
    move-object v7, v2

    .line 310
    const/4 v2, 0x2

    .line 311
    if-ne v8, v2, :cond_17

    .line 312
    .line 313
    iget-object v2, v0, Lc2/e;->V:[Lc2/e$b;

    .line 314
    .line 315
    aget-object v2, v2, v16

    .line 316
    .line 317
    move v15, v5

    .line 318
    sget-object v5, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 319
    .line 320
    if-eq v2, v5, :cond_16

    .line 321
    .line 322
    if-ne v2, v10, :cond_19

    .line 323
    .line 324
    :cond_16
    invoke-virtual {v0}, Lc2/e;->v()I

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    int-to-float v2, v2

    .line 329
    mul-float/2addr v6, v2

    .line 330
    add-float/2addr v6, v12

    .line 331
    float-to-int v6, v6

    .line 332
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 333
    .line 334
    .line 335
    move-result v8

    .line 336
    move-object/from16 v3, p0

    .line 337
    .line 338
    invoke-virtual/range {v3 .. v8}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 339
    .line 340
    .line 341
    iget-object v2, v4, Lc2/e;->d:Ld2/l;

    .line 342
    .line 343
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 344
    .line 345
    invoke-virtual {v4}, Lc2/e;->v()I

    .line 346
    .line 347
    .line 348
    move-result v3

    .line 349
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 350
    .line 351
    .line 352
    iget-object v2, v4, Lc2/e;->e:Ld2/n;

    .line 353
    .line 354
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 355
    .line 356
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 357
    .line 358
    .line 359
    move-result v3

    .line 360
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 361
    .line 362
    .line 363
    const/4 v5, 0x1

    .line 364
    iput-boolean v5, v4, Lc2/e;->a:Z

    .line 365
    .line 366
    goto/16 :goto_0

    .line 367
    .line 368
    :cond_17
    move v15, v5

    .line 369
    const/4 v5, 0x1

    .line 370
    aget-object v2, v3, v16

    .line 371
    .line 372
    iget-object v2, v2, Lc2/d;->f:Lc2/d;

    .line 373
    .line 374
    if-eqz v2, :cond_18

    .line 375
    .line 376
    aget-object v2, v3, v5

    .line 377
    .line 378
    iget-object v2, v2, Lc2/d;->f:Lc2/d;

    .line 379
    .line 380
    if-nez v2, :cond_19

    .line 381
    .line 382
    :cond_18
    const/4 v6, 0x0

    .line 383
    const/4 v8, 0x0

    .line 384
    move-object/from16 v3, p0

    .line 385
    .line 386
    move-object v5, v14

    .line 387
    invoke-virtual/range {v3 .. v8}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 388
    .line 389
    .line 390
    iget-object v2, v4, Lc2/e;->d:Ld2/l;

    .line 391
    .line 392
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 393
    .line 394
    invoke-virtual {v4}, Lc2/e;->v()I

    .line 395
    .line 396
    .line 397
    move-result v3

    .line 398
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 399
    .line 400
    .line 401
    iget-object v2, v4, Lc2/e;->e:Ld2/n;

    .line 402
    .line 403
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 404
    .line 405
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 406
    .line 407
    .line 408
    move-result v3

    .line 409
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 410
    .line 411
    .line 412
    const/4 v5, 0x1

    .line 413
    iput-boolean v5, v4, Lc2/e;->a:Z

    .line 414
    .line 415
    goto/16 :goto_0

    .line 416
    .line 417
    :cond_19
    :goto_3
    if-ne v7, v11, :cond_1b

    .line 418
    .line 419
    sget-object v5, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 420
    .line 421
    if-eq v13, v5, :cond_1a

    .line 422
    .line 423
    sget-object v2, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 424
    .line 425
    if-ne v13, v2, :cond_1b

    .line 426
    .line 427
    :cond_1a
    const/4 v14, 0x3

    .line 428
    goto :goto_4

    .line 429
    :cond_1b
    move-object v2, v7

    .line 430
    :cond_1c
    move-object v7, v13

    .line 431
    :cond_1d
    const/4 v5, 0x1

    .line 432
    goto/16 :goto_5

    .line 433
    .line 434
    :goto_4
    if-ne v9, v14, :cond_20

    .line 435
    .line 436
    if-ne v13, v5, :cond_1e

    .line 437
    .line 438
    const/4 v6, 0x0

    .line 439
    const/4 v8, 0x0

    .line 440
    move-object v7, v5

    .line 441
    move-object/from16 v3, p0

    .line 442
    .line 443
    invoke-virtual/range {v3 .. v8}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 444
    .line 445
    .line 446
    :cond_1e
    invoke-virtual {v4}, Lc2/e;->v()I

    .line 447
    .line 448
    .line 449
    move-result v6

    .line 450
    iget v2, v4, Lc2/e;->Z:F

    .line 451
    .line 452
    iget v3, v4, Lc2/e;->a0:I

    .line 453
    .line 454
    const/4 v5, -0x1

    .line 455
    if-ne v3, v5, :cond_1f

    .line 456
    .line 457
    div-float v2, v17, v2

    .line 458
    .line 459
    :cond_1f
    int-to-float v3, v6

    .line 460
    mul-float/2addr v3, v2

    .line 461
    add-float/2addr v3, v12

    .line 462
    float-to-int v8, v3

    .line 463
    sget-object v5, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 464
    .line 465
    move-object v7, v5

    .line 466
    move-object/from16 v3, p0

    .line 467
    .line 468
    invoke-virtual/range {v3 .. v8}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 469
    .line 470
    .line 471
    iget-object v2, v4, Lc2/e;->d:Ld2/l;

    .line 472
    .line 473
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 474
    .line 475
    invoke-virtual {v4}, Lc2/e;->v()I

    .line 476
    .line 477
    .line 478
    move-result v3

    .line 479
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 480
    .line 481
    .line 482
    iget-object v2, v4, Lc2/e;->e:Ld2/n;

    .line 483
    .line 484
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 485
    .line 486
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 487
    .line 488
    .line 489
    move-result v3

    .line 490
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 491
    .line 492
    .line 493
    const/4 v5, 0x1

    .line 494
    iput-boolean v5, v4, Lc2/e;->a:Z

    .line 495
    .line 496
    goto/16 :goto_0

    .line 497
    .line 498
    :cond_20
    move-object v2, v7

    .line 499
    move-object v7, v5

    .line 500
    const/4 v5, 0x1

    .line 501
    if-ne v9, v5, :cond_21

    .line 502
    .line 503
    const/4 v6, 0x0

    .line 504
    const/4 v8, 0x0

    .line 505
    move-object/from16 v3, p0

    .line 506
    .line 507
    move-object v5, v13

    .line 508
    invoke-virtual/range {v3 .. v8}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 509
    .line 510
    .line 511
    iget-object v2, v4, Lc2/e;->e:Ld2/n;

    .line 512
    .line 513
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 514
    .line 515
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 516
    .line 517
    .line 518
    move-result v3

    .line 519
    iput v3, v2, Ld2/g;->m:I

    .line 520
    .line 521
    goto/16 :goto_0

    .line 522
    .line 523
    :cond_21
    move/from16 v19, v5

    .line 524
    .line 525
    move-object v5, v7

    .line 526
    const/4 v7, 0x2

    .line 527
    if-ne v9, v7, :cond_23

    .line 528
    .line 529
    iget-object v3, v0, Lc2/e;->V:[Lc2/e$b;

    .line 530
    .line 531
    aget-object v3, v3, v19

    .line 532
    .line 533
    sget-object v7, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 534
    .line 535
    if-eq v3, v7, :cond_22

    .line 536
    .line 537
    if-ne v3, v10, :cond_1c

    .line 538
    .line 539
    :cond_22
    invoke-virtual {v4}, Lc2/e;->v()I

    .line 540
    .line 541
    .line 542
    move-result v6

    .line 543
    invoke-virtual {v0}, Lc2/e;->p()I

    .line 544
    .line 545
    .line 546
    move-result v2

    .line 547
    int-to-float v2, v2

    .line 548
    mul-float/2addr v2, v15

    .line 549
    add-float/2addr v2, v12

    .line 550
    float-to-int v8, v2

    .line 551
    move-object/from16 v3, p0

    .line 552
    .line 553
    move-object v5, v13

    .line 554
    invoke-virtual/range {v3 .. v8}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 555
    .line 556
    .line 557
    iget-object v2, v4, Lc2/e;->d:Ld2/l;

    .line 558
    .line 559
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 560
    .line 561
    invoke-virtual {v4}, Lc2/e;->v()I

    .line 562
    .line 563
    .line 564
    move-result v3

    .line 565
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 566
    .line 567
    .line 568
    iget-object v2, v4, Lc2/e;->e:Ld2/n;

    .line 569
    .line 570
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 571
    .line 572
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 573
    .line 574
    .line 575
    move-result v3

    .line 576
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 577
    .line 578
    .line 579
    const/4 v5, 0x1

    .line 580
    iput-boolean v5, v4, Lc2/e;->a:Z

    .line 581
    .line 582
    goto/16 :goto_0

    .line 583
    .line 584
    :cond_23
    move/from16 v18, v7

    .line 585
    .line 586
    move-object v7, v13

    .line 587
    aget-object v10, v3, v18

    .line 588
    .line 589
    iget-object v10, v10, Lc2/d;->f:Lc2/d;

    .line 590
    .line 591
    if-eqz v10, :cond_24

    .line 592
    .line 593
    const/16 v20, 0x3

    .line 594
    .line 595
    aget-object v3, v3, v20

    .line 596
    .line 597
    iget-object v3, v3, Lc2/d;->f:Lc2/d;

    .line 598
    .line 599
    if-nez v3, :cond_1d

    .line 600
    .line 601
    :cond_24
    const/4 v6, 0x0

    .line 602
    const/4 v8, 0x0

    .line 603
    move-object/from16 v3, p0

    .line 604
    .line 605
    move-object v7, v2

    .line 606
    invoke-virtual/range {v3 .. v8}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 607
    .line 608
    .line 609
    iget-object v2, v4, Lc2/e;->d:Ld2/l;

    .line 610
    .line 611
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 612
    .line 613
    invoke-virtual {v4}, Lc2/e;->v()I

    .line 614
    .line 615
    .line 616
    move-result v3

    .line 617
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 618
    .line 619
    .line 620
    iget-object v2, v4, Lc2/e;->e:Ld2/n;

    .line 621
    .line 622
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 623
    .line 624
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 625
    .line 626
    .line 627
    move-result v3

    .line 628
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 629
    .line 630
    .line 631
    const/4 v5, 0x1

    .line 632
    iput-boolean v5, v4, Lc2/e;->a:Z

    .line 633
    .line 634
    goto/16 :goto_0

    .line 635
    .line 636
    :goto_5
    if-ne v7, v11, :cond_0

    .line 637
    .line 638
    if-ne v2, v11, :cond_0

    .line 639
    .line 640
    if-eq v8, v5, :cond_26

    .line 641
    .line 642
    if-ne v9, v5, :cond_25

    .line 643
    .line 644
    goto :goto_6

    .line 645
    :cond_25
    const/4 v2, 0x2

    .line 646
    if-ne v9, v2, :cond_0

    .line 647
    .line 648
    if-ne v8, v2, :cond_0

    .line 649
    .line 650
    iget-object v2, v0, Lc2/e;->V:[Lc2/e$b;

    .line 651
    .line 652
    aget-object v3, v2, v16

    .line 653
    .line 654
    move/from16 v19, v5

    .line 655
    .line 656
    sget-object v5, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 657
    .line 658
    if-ne v3, v5, :cond_0

    .line 659
    .line 660
    aget-object v2, v2, v19

    .line 661
    .line 662
    if-ne v2, v5, :cond_0

    .line 663
    .line 664
    invoke-virtual {v0}, Lc2/e;->v()I

    .line 665
    .line 666
    .line 667
    move-result v2

    .line 668
    int-to-float v2, v2

    .line 669
    mul-float/2addr v6, v2

    .line 670
    add-float/2addr v6, v12

    .line 671
    float-to-int v6, v6

    .line 672
    invoke-virtual {v0}, Lc2/e;->p()I

    .line 673
    .line 674
    .line 675
    move-result v2

    .line 676
    int-to-float v2, v2

    .line 677
    mul-float v7, v15, v2

    .line 678
    .line 679
    add-float/2addr v7, v12

    .line 680
    float-to-int v8, v7

    .line 681
    move-object v7, v5

    .line 682
    move-object/from16 v3, p0

    .line 683
    .line 684
    invoke-virtual/range {v3 .. v8}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 685
    .line 686
    .line 687
    iget-object v2, v4, Lc2/e;->d:Ld2/l;

    .line 688
    .line 689
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 690
    .line 691
    invoke-virtual {v4}, Lc2/e;->v()I

    .line 692
    .line 693
    .line 694
    move-result v3

    .line 695
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 696
    .line 697
    .line 698
    iget-object v2, v4, Lc2/e;->e:Ld2/n;

    .line 699
    .line 700
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 701
    .line 702
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 703
    .line 704
    .line 705
    move-result v3

    .line 706
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 707
    .line 708
    .line 709
    const/4 v5, 0x1

    .line 710
    iput-boolean v5, v4, Lc2/e;->a:Z

    .line 711
    .line 712
    goto/16 :goto_0

    .line 713
    .line 714
    :cond_26
    :goto_6
    sget-object v5, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 715
    .line 716
    const/4 v6, 0x0

    .line 717
    const/4 v8, 0x0

    .line 718
    move-object v7, v5

    .line 719
    move-object/from16 v3, p0

    .line 720
    .line 721
    invoke-virtual/range {v3 .. v8}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 722
    .line 723
    .line 724
    iget-object v2, v4, Lc2/e;->d:Ld2/l;

    .line 725
    .line 726
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 727
    .line 728
    invoke-virtual {v4}, Lc2/e;->v()I

    .line 729
    .line 730
    .line 731
    move-result v3

    .line 732
    iput v3, v2, Ld2/g;->m:I

    .line 733
    .line 734
    iget-object v2, v4, Lc2/e;->e:Ld2/n;

    .line 735
    .line 736
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 737
    .line 738
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 739
    .line 740
    .line 741
    move-result v3

    .line 742
    iput v3, v2, Ld2/g;->m:I

    .line 743
    .line 744
    goto/16 :goto_0

    .line 745
    .line 746
    :goto_7
    invoke-virtual {v4}, Lc2/e;->v()I

    .line 747
    .line 748
    .line 749
    move-result v5

    .line 750
    if-ne v7, v10, :cond_27

    .line 751
    .line 752
    invoke-virtual {v0}, Lc2/e;->v()I

    .line 753
    .line 754
    .line 755
    move-result v5

    .line 756
    iget v6, v14, Lc2/d;->g:I

    .line 757
    .line 758
    sub-int/2addr v5, v6

    .line 759
    iget v6, v13, Lc2/d;->g:I

    .line 760
    .line 761
    sub-int/2addr v5, v6

    .line 762
    sget-object v6, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 763
    .line 764
    move-object/from16 v21, v6

    .line 765
    .line 766
    move v6, v5

    .line 767
    move-object/from16 v5, v21

    .line 768
    .line 769
    goto :goto_8

    .line 770
    :cond_27
    move v6, v5

    .line 771
    move-object v5, v7

    .line 772
    :goto_8
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 773
    .line 774
    .line 775
    move-result v7

    .line 776
    if-ne v2, v10, :cond_28

    .line 777
    .line 778
    invoke-virtual {v0}, Lc2/e;->p()I

    .line 779
    .line 780
    .line 781
    move-result v2

    .line 782
    iget v3, v3, Lc2/d;->g:I

    .line 783
    .line 784
    sub-int/2addr v2, v3

    .line 785
    iget v3, v15, Lc2/d;->g:I

    .line 786
    .line 787
    sub-int v7, v2, v3

    .line 788
    .line 789
    sget-object v2, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 790
    .line 791
    :cond_28
    move-object/from16 v3, p0

    .line 792
    .line 793
    move v8, v7

    .line 794
    move-object v7, v2

    .line 795
    invoke-virtual/range {v3 .. v8}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 796
    .line 797
    .line 798
    iget-object v2, v4, Lc2/e;->d:Ld2/l;

    .line 799
    .line 800
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 801
    .line 802
    invoke-virtual {v4}, Lc2/e;->v()I

    .line 803
    .line 804
    .line 805
    move-result v3

    .line 806
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 807
    .line 808
    .line 809
    iget-object v2, v4, Lc2/e;->e:Ld2/n;

    .line 810
    .line 811
    iget-object v2, v2, Ld2/p;->e:Ld2/g;

    .line 812
    .line 813
    invoke-virtual {v4}, Lc2/e;->p()I

    .line 814
    .line 815
    .line 816
    move-result v3

    .line 817
    invoke-virtual {v2, v3}, Ld2/g;->d(I)V

    .line 818
    .line 819
    .line 820
    const/4 v5, 0x1

    .line 821
    iput-boolean v5, v4, Lc2/e;->a:Z

    .line 822
    .line 823
    goto/16 :goto_0

    .line 824
    .line 825
    :cond_29
    return-void
.end method

.method public final c()V
    .locals 8

    .line 1
    iget-object v0, p0, Ld2/e;->e:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Ld2/e;->d:Lc2/f;

    .line 7
    .line 8
    iget-object v2, v1, Lc2/e;->d:Ld2/l;

    .line 9
    .line 10
    invoke-virtual {v2}, Ld2/l;->f()V

    .line 11
    .line 12
    .line 13
    iget-object v2, v1, Lc2/e;->e:Ld2/n;

    .line 14
    .line 15
    invoke-virtual {v2}, Ld2/n;->f()V

    .line 16
    .line 17
    .line 18
    iget-object v2, v1, Lc2/e;->d:Ld2/l;

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    iget-object v2, v1, Lc2/e;->e:Ld2/n;

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    iget-object v2, v1, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    const/4 v3, 0x0

    .line 35
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    const/4 v5, 0x1

    .line 40
    const/4 v6, 0x0

    .line 41
    if-eqz v4, :cond_8

    .line 42
    .line 43
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Lc2/e;

    .line 48
    .line 49
    instance-of v7, v4, Lc2/h;

    .line 50
    .line 51
    if-eqz v7, :cond_1

    .line 52
    .line 53
    new-instance v5, Ld2/j;

    .line 54
    .line 55
    invoke-direct {v5, v4}, Ld2/p;-><init>(Lc2/e;)V

    .line 56
    .line 57
    .line 58
    iget-object v6, v4, Lc2/e;->d:Ld2/l;

    .line 59
    .line 60
    invoke-virtual {v6}, Ld2/l;->f()V

    .line 61
    .line 62
    .line 63
    iget-object v6, v4, Lc2/e;->e:Ld2/n;

    .line 64
    .line 65
    invoke-virtual {v6}, Ld2/n;->f()V

    .line 66
    .line 67
    .line 68
    check-cast v4, Lc2/h;

    .line 69
    .line 70
    iget v4, v4, Lc2/h;->z0:I

    .line 71
    .line 72
    iput v4, v5, Ld2/p;->f:I

    .line 73
    .line 74
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    invoke-virtual {v4}, Lc2/e;->C()Z

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    if-eqz v7, :cond_4

    .line 83
    .line 84
    iget-object v7, v4, Lc2/e;->b:Ld2/c;

    .line 85
    .line 86
    if-nez v7, :cond_2

    .line 87
    .line 88
    new-instance v7, Ld2/c;

    .line 89
    .line 90
    invoke-direct {v7, v4, v6}, Ld2/c;-><init>(Lc2/e;I)V

    .line 91
    .line 92
    .line 93
    iput-object v7, v4, Lc2/e;->b:Ld2/c;

    .line 94
    .line 95
    :cond_2
    if-nez v3, :cond_3

    .line 96
    .line 97
    new-instance v3, Ljava/util/HashSet;

    .line 98
    .line 99
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 100
    .line 101
    .line 102
    :cond_3
    iget-object v6, v4, Lc2/e;->b:Ld2/c;

    .line 103
    .line 104
    invoke-virtual {v3, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_4
    iget-object v6, v4, Lc2/e;->d:Ld2/l;

    .line 109
    .line 110
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    :goto_1
    invoke-virtual {v4}, Lc2/e;->D()Z

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    if-eqz v6, :cond_7

    .line 118
    .line 119
    iget-object v6, v4, Lc2/e;->c:Ld2/c;

    .line 120
    .line 121
    if-nez v6, :cond_5

    .line 122
    .line 123
    new-instance v6, Ld2/c;

    .line 124
    .line 125
    invoke-direct {v6, v4, v5}, Ld2/c;-><init>(Lc2/e;I)V

    .line 126
    .line 127
    .line 128
    iput-object v6, v4, Lc2/e;->c:Ld2/c;

    .line 129
    .line 130
    :cond_5
    if-nez v3, :cond_6

    .line 131
    .line 132
    new-instance v3, Ljava/util/HashSet;

    .line 133
    .line 134
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 135
    .line 136
    .line 137
    :cond_6
    iget-object v5, v4, Lc2/e;->c:Ld2/c;

    .line 138
    .line 139
    invoke-virtual {v3, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_7
    iget-object v5, v4, Lc2/e;->e:Ld2/n;

    .line 144
    .line 145
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    :goto_2
    instance-of v5, v4, Lc2/j;

    .line 149
    .line 150
    if-eqz v5, :cond_0

    .line 151
    .line 152
    new-instance v5, Ld2/k;

    .line 153
    .line 154
    invoke-direct {v5, v4}, Ld2/p;-><init>(Lc2/e;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_8
    if-eqz v3, :cond_9

    .line 162
    .line 163
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 164
    .line 165
    .line 166
    :cond_9
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    if-eqz v3, :cond_a

    .line 175
    .line 176
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    check-cast v3, Ld2/p;

    .line 181
    .line 182
    invoke-virtual {v3}, Ld2/p;->f()V

    .line 183
    .line 184
    .line 185
    goto :goto_3

    .line 186
    :cond_a
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    if-eqz v2, :cond_c

    .line 195
    .line 196
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    check-cast v2, Ld2/p;

    .line 201
    .line 202
    iget-object v3, v2, Ld2/p;->b:Lc2/e;

    .line 203
    .line 204
    if-ne v3, v1, :cond_b

    .line 205
    .line 206
    goto :goto_4

    .line 207
    :cond_b
    invoke-virtual {v2}, Ld2/p;->d()V

    .line 208
    .line 209
    .line 210
    goto :goto_4

    .line 211
    :cond_c
    iget-object v0, p0, Ld2/e;->h:Ljava/util/ArrayList;

    .line 212
    .line 213
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 214
    .line 215
    .line 216
    iget-object v1, p0, Ld2/e;->a:Lc2/f;

    .line 217
    .line 218
    iget-object v2, v1, Lc2/e;->d:Ld2/l;

    .line 219
    .line 220
    invoke-virtual {p0, v2, v6, v0}, Ld2/e;->e(Ld2/p;ILjava/util/ArrayList;)V

    .line 221
    .line 222
    .line 223
    iget-object v1, v1, Lc2/e;->e:Ld2/n;

    .line 224
    .line 225
    invoke-virtual {p0, v1, v5, v0}, Ld2/e;->e(Ld2/p;ILjava/util/ArrayList;)V

    .line 226
    .line 227
    .line 228
    iput-boolean v6, p0, Ld2/e;->b:Z

    .line 229
    .line 230
    return-void
.end method

.method public final d(Lc2/f;I)I
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    iget-object v1, v1, Ld2/e;->h:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const-wide/16 v4, 0x0

    .line 14
    .line 15
    const/4 v6, 0x0

    .line 16
    move-wide v7, v4

    .line 17
    :goto_0
    if-ge v6, v3, :cond_d

    .line 18
    .line 19
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v9

    .line 23
    check-cast v9, Ld2/m;

    .line 24
    .line 25
    iget-object v9, v9, Ld2/m;->a:Ld2/p;

    .line 26
    .line 27
    instance-of v10, v9, Ld2/c;

    .line 28
    .line 29
    if-eqz v10, :cond_0

    .line 30
    .line 31
    move-object v10, v9

    .line 32
    check-cast v10, Ld2/c;

    .line 33
    .line 34
    iget v10, v10, Ld2/p;->f:I

    .line 35
    .line 36
    if-eq v10, v2, :cond_2

    .line 37
    .line 38
    :goto_1
    move-object/from16 p0, v1

    .line 39
    .line 40
    move-wide v0, v4

    .line 41
    move/from16 v16, v6

    .line 42
    .line 43
    goto/16 :goto_8

    .line 44
    .line 45
    :cond_0
    if-nez v2, :cond_1

    .line 46
    .line 47
    instance-of v10, v9, Ld2/l;

    .line 48
    .line 49
    if-nez v10, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    instance-of v10, v9, Ld2/n;

    .line 53
    .line 54
    if-nez v10, :cond_2

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    if-nez v2, :cond_3

    .line 58
    .line 59
    iget-object v10, v0, Lc2/e;->d:Ld2/l;

    .line 60
    .line 61
    :goto_2
    iget-object v10, v10, Ld2/p;->h:Ld2/f;

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    iget-object v10, v0, Lc2/e;->e:Ld2/n;

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :goto_3
    if-nez v2, :cond_4

    .line 68
    .line 69
    iget-object v11, v0, Lc2/e;->d:Ld2/l;

    .line 70
    .line 71
    :goto_4
    iget-object v11, v11, Ld2/p;->i:Ld2/f;

    .line 72
    .line 73
    goto :goto_5

    .line 74
    :cond_4
    iget-object v11, v0, Lc2/e;->e:Ld2/n;

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :goto_5
    iget-object v12, v9, Ld2/p;->h:Ld2/f;

    .line 78
    .line 79
    iget-object v12, v12, Ld2/f;->l:Ljava/util/ArrayList;

    .line 80
    .line 81
    invoke-virtual {v12, v10}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    iget-object v12, v9, Ld2/p;->i:Ld2/f;

    .line 86
    .line 87
    iget-object v13, v12, Ld2/f;->l:Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-virtual {v13, v11}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v11

    .line 93
    invoke-virtual {v9}, Ld2/p;->j()J

    .line 94
    .line 95
    .line 96
    move-result-wide v13

    .line 97
    iget-object v15, v9, Ld2/p;->h:Ld2/f;

    .line 98
    .line 99
    if-eqz v10, :cond_a

    .line 100
    .line 101
    if-eqz v11, :cond_a

    .line 102
    .line 103
    invoke-static {v15, v4, v5}, Ld2/m;->b(Ld2/f;J)J

    .line 104
    .line 105
    .line 106
    move-result-wide v10

    .line 107
    move-object/from16 p0, v1

    .line 108
    .line 109
    invoke-static {v12, v4, v5}, Ld2/m;->a(Ld2/f;J)J

    .line 110
    .line 111
    .line 112
    move-result-wide v0

    .line 113
    sub-long/2addr v10, v13

    .line 114
    iget v4, v12, Ld2/f;->f:I

    .line 115
    .line 116
    neg-int v5, v4

    .line 117
    move/from16 v16, v6

    .line 118
    .line 119
    int-to-long v5, v5

    .line 120
    cmp-long v5, v10, v5

    .line 121
    .line 122
    if-ltz v5, :cond_5

    .line 123
    .line 124
    int-to-long v4, v4

    .line 125
    add-long/2addr v10, v4

    .line 126
    :cond_5
    neg-long v0, v0

    .line 127
    sub-long/2addr v0, v13

    .line 128
    iget v4, v15, Ld2/f;->f:I

    .line 129
    .line 130
    int-to-long v4, v4

    .line 131
    sub-long/2addr v0, v4

    .line 132
    cmp-long v6, v0, v4

    .line 133
    .line 134
    if-ltz v6, :cond_6

    .line 135
    .line 136
    sub-long/2addr v0, v4

    .line 137
    :cond_6
    iget-object v4, v9, Ld2/p;->b:Lc2/e;

    .line 138
    .line 139
    if-nez v2, :cond_7

    .line 140
    .line 141
    iget v4, v4, Lc2/e;->g0:F

    .line 142
    .line 143
    goto :goto_6

    .line 144
    :cond_7
    const/4 v5, 0x1

    .line 145
    if-ne v2, v5, :cond_8

    .line 146
    .line 147
    iget v4, v4, Lc2/e;->h0:F

    .line 148
    .line 149
    goto :goto_6

    .line 150
    :cond_8
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    const/high16 v4, -0x40800000    # -1.0f

    .line 154
    .line 155
    :goto_6
    const/4 v5, 0x0

    .line 156
    cmpl-float v5, v4, v5

    .line 157
    .line 158
    const/high16 v6, 0x3f800000    # 1.0f

    .line 159
    .line 160
    if-lez v5, :cond_9

    .line 161
    .line 162
    long-to-float v0, v0

    .line 163
    div-float/2addr v0, v4

    .line 164
    long-to-float v1, v10

    .line 165
    sub-float v5, v6, v4

    .line 166
    .line 167
    div-float/2addr v1, v5

    .line 168
    add-float/2addr v1, v0

    .line 169
    float-to-long v0, v1

    .line 170
    goto :goto_7

    .line 171
    :cond_9
    const-wide/16 v0, 0x0

    .line 172
    .line 173
    :goto_7
    long-to-float v0, v0

    .line 174
    mul-float v1, v0, v4

    .line 175
    .line 176
    const/high16 v5, 0x3f000000    # 0.5f

    .line 177
    .line 178
    add-float/2addr v1, v5

    .line 179
    float-to-long v9, v1

    .line 180
    invoke-static {v6, v4, v0, v5}, LI6/P;->a(FFFF)F

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    float-to-long v0, v0

    .line 185
    add-long/2addr v9, v13

    .line 186
    add-long/2addr v9, v0

    .line 187
    iget v0, v15, Ld2/f;->f:I

    .line 188
    .line 189
    int-to-long v0, v0

    .line 190
    add-long/2addr v0, v9

    .line 191
    iget v4, v12, Ld2/f;->f:I

    .line 192
    .line 193
    int-to-long v4, v4

    .line 194
    sub-long/2addr v0, v4

    .line 195
    goto :goto_8

    .line 196
    :cond_a
    move-object/from16 p0, v1

    .line 197
    .line 198
    move/from16 v16, v6

    .line 199
    .line 200
    if-eqz v10, :cond_b

    .line 201
    .line 202
    iget v0, v15, Ld2/f;->f:I

    .line 203
    .line 204
    int-to-long v0, v0

    .line 205
    invoke-static {v15, v0, v1}, Ld2/m;->b(Ld2/f;J)J

    .line 206
    .line 207
    .line 208
    move-result-wide v0

    .line 209
    iget v4, v15, Ld2/f;->f:I

    .line 210
    .line 211
    int-to-long v4, v4

    .line 212
    add-long/2addr v4, v13

    .line 213
    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 214
    .line 215
    .line 216
    move-result-wide v0

    .line 217
    goto :goto_8

    .line 218
    :cond_b
    if-eqz v11, :cond_c

    .line 219
    .line 220
    iget v0, v12, Ld2/f;->f:I

    .line 221
    .line 222
    int-to-long v0, v0

    .line 223
    invoke-static {v12, v0, v1}, Ld2/m;->a(Ld2/f;J)J

    .line 224
    .line 225
    .line 226
    move-result-wide v0

    .line 227
    iget v4, v12, Ld2/f;->f:I

    .line 228
    .line 229
    neg-int v4, v4

    .line 230
    int-to-long v4, v4

    .line 231
    add-long/2addr v4, v13

    .line 232
    neg-long v0, v0

    .line 233
    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 234
    .line 235
    .line 236
    move-result-wide v0

    .line 237
    goto :goto_8

    .line 238
    :cond_c
    iget v0, v15, Ld2/f;->f:I

    .line 239
    .line 240
    int-to-long v0, v0

    .line 241
    invoke-virtual {v9}, Ld2/p;->j()J

    .line 242
    .line 243
    .line 244
    move-result-wide v4

    .line 245
    add-long/2addr v4, v0

    .line 246
    iget v0, v12, Ld2/f;->f:I

    .line 247
    .line 248
    int-to-long v0, v0

    .line 249
    sub-long v0, v4, v0

    .line 250
    .line 251
    :goto_8
    invoke-static {v7, v8, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 252
    .line 253
    .line 254
    move-result-wide v7

    .line 255
    add-int/lit8 v6, v16, 0x1

    .line 256
    .line 257
    move-object/from16 v1, p0

    .line 258
    .line 259
    move-object/from16 v0, p1

    .line 260
    .line 261
    const-wide/16 v4, 0x0

    .line 262
    .line 263
    goto/16 :goto_0

    .line 264
    .line 265
    :cond_d
    long-to-int v0, v7

    .line 266
    return v0
.end method

.method public final e(Ld2/p;ILjava/util/ArrayList;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld2/p;",
            "I",
            "Ljava/util/ArrayList<",
            "Ld2/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Ld2/p;->h:Ld2/f;

    .line 2
    .line 3
    iget-object v0, v0, Ld2/f;->k:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p1, Ld2/p;->i:Ld2/f;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ld2/d;

    .line 23
    .line 24
    instance-of v2, v1, Ld2/f;

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    check-cast v1, Ld2/f;

    .line 29
    .line 30
    invoke-virtual {p0, v1, p2, p3, v3}, Ld2/e;->a(Ld2/f;ILjava/util/ArrayList;Ld2/m;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    instance-of v2, v1, Ld2/p;

    .line 35
    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    check-cast v1, Ld2/p;

    .line 39
    .line 40
    iget-object v1, v1, Ld2/p;->h:Ld2/f;

    .line 41
    .line 42
    invoke-virtual {p0, v1, p2, p3, v3}, Ld2/e;->a(Ld2/f;ILjava/util/ArrayList;Ld2/m;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    iget-object v0, v2, Ld2/f;->k:Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_5

    .line 57
    .line 58
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Ld2/d;

    .line 63
    .line 64
    instance-of v2, v1, Ld2/f;

    .line 65
    .line 66
    if-eqz v2, :cond_4

    .line 67
    .line 68
    check-cast v1, Ld2/f;

    .line 69
    .line 70
    invoke-virtual {p0, v1, p2, p3, v3}, Ld2/e;->a(Ld2/f;ILjava/util/ArrayList;Ld2/m;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_4
    instance-of v2, v1, Ld2/p;

    .line 75
    .line 76
    if-eqz v2, :cond_3

    .line 77
    .line 78
    check-cast v1, Ld2/p;

    .line 79
    .line 80
    iget-object v1, v1, Ld2/p;->i:Ld2/f;

    .line 81
    .line 82
    invoke-virtual {p0, v1, p2, p3, v3}, Ld2/e;->a(Ld2/f;ILjava/util/ArrayList;Ld2/m;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_5
    const/4 v0, 0x1

    .line 87
    if-ne p2, v0, :cond_7

    .line 88
    .line 89
    check-cast p1, Ld2/n;

    .line 90
    .line 91
    iget-object p1, p1, Ld2/n;->k:Ld2/f;

    .line 92
    .line 93
    iget-object p1, p1, Ld2/f;->k:Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    :cond_6
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_7

    .line 104
    .line 105
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Ld2/d;

    .line 110
    .line 111
    instance-of v1, v0, Ld2/f;

    .line 112
    .line 113
    if-eqz v1, :cond_6

    .line 114
    .line 115
    check-cast v0, Ld2/f;

    .line 116
    .line 117
    invoke-virtual {p0, v0, p2, p3, v3}, Ld2/e;->a(Ld2/f;ILjava/util/ArrayList;Ld2/m;)V

    .line 118
    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_7
    return-void
.end method

.method public final f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Ld2/e;->g:Ld2/b$a;

    .line 2
    .line 3
    iput-object p2, v0, Ld2/b$a;->a:Lc2/e$b;

    .line 4
    .line 5
    iput-object p4, v0, Ld2/b$a;->b:Lc2/e$b;

    .line 6
    .line 7
    iput p3, v0, Ld2/b$a;->c:I

    .line 8
    .line 9
    iput p5, v0, Ld2/b$a;->d:I

    .line 10
    .line 11
    iget-object p0, p0, Ld2/e;->f:Ld2/b$b;

    .line 12
    .line 13
    invoke-interface {p0, p1, v0}, Ld2/b$b;->b(Lc2/e;Ld2/b$a;)V

    .line 14
    .line 15
    .line 16
    iget p0, v0, Ld2/b$a;->e:I

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Lc2/e;->W(I)V

    .line 19
    .line 20
    .line 21
    iget p0, v0, Ld2/b$a;->f:I

    .line 22
    .line 23
    invoke-virtual {p1, p0}, Lc2/e;->R(I)V

    .line 24
    .line 25
    .line 26
    iget-boolean p0, v0, Ld2/b$a;->h:Z

    .line 27
    .line 28
    iput-boolean p0, p1, Lc2/e;->F:Z

    .line 29
    .line 30
    iget p0, v0, Ld2/b$a;->g:I

    .line 31
    .line 32
    invoke-virtual {p1, p0}, Lc2/e;->N(I)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final g()V
    .locals 12

    .line 1
    iget-object v0, p0, Ld2/e;->a:Lc2/f;

    .line 2
    .line 3
    iget-object v0, v0, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_b

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    move-object v3, v1

    .line 20
    check-cast v3, Lc2/e;

    .line 21
    .line 22
    iget-boolean v1, v3, Lc2/e;->a:Z

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v1, v3, Lc2/e;->V:[Lc2/e$b;

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    aget-object v8, v1, v2

    .line 31
    .line 32
    const/4 v9, 0x1

    .line 33
    aget-object v1, v1, v9

    .line 34
    .line 35
    iget v4, v3, Lc2/e;->s:I

    .line 36
    .line 37
    iget v5, v3, Lc2/e;->t:I

    .line 38
    .line 39
    sget-object v6, Lc2/e$b;->WRAP_CONTENT:Lc2/e$b;

    .line 40
    .line 41
    if-eq v8, v6, :cond_2

    .line 42
    .line 43
    sget-object v7, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 44
    .line 45
    if-ne v8, v7, :cond_1

    .line 46
    .line 47
    if-ne v4, v9, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move v4, v2

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    :goto_1
    move v4, v9

    .line 53
    :goto_2
    if-eq v1, v6, :cond_3

    .line 54
    .line 55
    sget-object v7, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 56
    .line 57
    if-ne v1, v7, :cond_4

    .line 58
    .line 59
    if-ne v5, v9, :cond_4

    .line 60
    .line 61
    :cond_3
    move v2, v9

    .line 62
    :cond_4
    iget-object v5, v3, Lc2/e;->d:Ld2/l;

    .line 63
    .line 64
    iget-object v5, v5, Ld2/p;->e:Ld2/g;

    .line 65
    .line 66
    iget-boolean v7, v5, Ld2/f;->j:Z

    .line 67
    .line 68
    iget-object v10, v3, Lc2/e;->e:Ld2/n;

    .line 69
    .line 70
    iget-object v10, v10, Ld2/p;->e:Ld2/g;

    .line 71
    .line 72
    iget-boolean v11, v10, Ld2/f;->j:Z

    .line 73
    .line 74
    if-eqz v7, :cond_5

    .line 75
    .line 76
    if-eqz v11, :cond_5

    .line 77
    .line 78
    sget-object v4, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 79
    .line 80
    iget v5, v5, Ld2/f;->g:I

    .line 81
    .line 82
    iget v7, v10, Ld2/f;->g:I

    .line 83
    .line 84
    move-object v6, v4

    .line 85
    move-object v2, p0

    .line 86
    invoke-virtual/range {v2 .. v7}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 87
    .line 88
    .line 89
    iput-boolean v9, v3, Lc2/e;->a:Z

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_5
    if-eqz v7, :cond_7

    .line 93
    .line 94
    if-eqz v2, :cond_7

    .line 95
    .line 96
    sget-object v4, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 97
    .line 98
    iget v5, v5, Ld2/f;->g:I

    .line 99
    .line 100
    iget v7, v10, Ld2/f;->g:I

    .line 101
    .line 102
    move-object v2, p0

    .line 103
    invoke-virtual/range {v2 .. v7}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 104
    .line 105
    .line 106
    sget-object p0, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 107
    .line 108
    if-ne v1, p0, :cond_6

    .line 109
    .line 110
    iget-object p0, v3, Lc2/e;->e:Ld2/n;

    .line 111
    .line 112
    iget-object p0, p0, Ld2/p;->e:Ld2/g;

    .line 113
    .line 114
    invoke-virtual {v3}, Lc2/e;->p()I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    iput v1, p0, Ld2/g;->m:I

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_6
    iget-object p0, v3, Lc2/e;->e:Ld2/n;

    .line 122
    .line 123
    iget-object p0, p0, Ld2/p;->e:Ld2/g;

    .line 124
    .line 125
    invoke-virtual {v3}, Lc2/e;->p()I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    invoke-virtual {p0, v1}, Ld2/g;->d(I)V

    .line 130
    .line 131
    .line 132
    iput-boolean v9, v3, Lc2/e;->a:Z

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_7
    move-object v2, p0

    .line 136
    if-eqz v11, :cond_9

    .line 137
    .line 138
    if-eqz v4, :cond_9

    .line 139
    .line 140
    iget v5, v5, Ld2/f;->g:I

    .line 141
    .line 142
    move-object v4, v6

    .line 143
    sget-object v6, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 144
    .line 145
    iget v7, v10, Ld2/f;->g:I

    .line 146
    .line 147
    invoke-virtual/range {v2 .. v7}, Ld2/e;->f(Lc2/e;Lc2/e$b;ILc2/e$b;I)V

    .line 148
    .line 149
    .line 150
    sget-object p0, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 151
    .line 152
    if-ne v8, p0, :cond_8

    .line 153
    .line 154
    iget-object p0, v3, Lc2/e;->d:Ld2/l;

    .line 155
    .line 156
    iget-object p0, p0, Ld2/p;->e:Ld2/g;

    .line 157
    .line 158
    invoke-virtual {v3}, Lc2/e;->v()I

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    iput v1, p0, Ld2/g;->m:I

    .line 163
    .line 164
    goto :goto_3

    .line 165
    :cond_8
    iget-object p0, v3, Lc2/e;->d:Ld2/l;

    .line 166
    .line 167
    iget-object p0, p0, Ld2/p;->e:Ld2/g;

    .line 168
    .line 169
    invoke-virtual {v3}, Lc2/e;->v()I

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    invoke-virtual {p0, v1}, Ld2/g;->d(I)V

    .line 174
    .line 175
    .line 176
    iput-boolean v9, v3, Lc2/e;->a:Z

    .line 177
    .line 178
    :cond_9
    :goto_3
    iget-boolean p0, v3, Lc2/e;->a:Z

    .line 179
    .line 180
    if-eqz p0, :cond_a

    .line 181
    .line 182
    iget-object p0, v3, Lc2/e;->e:Ld2/n;

    .line 183
    .line 184
    iget-object p0, p0, Ld2/n;->l:Ld2/a;

    .line 185
    .line 186
    if-eqz p0, :cond_a

    .line 187
    .line 188
    iget v1, v3, Lc2/e;->d0:I

    .line 189
    .line 190
    invoke-virtual {p0, v1}, Ld2/g;->d(I)V

    .line 191
    .line 192
    .line 193
    :cond_a
    move-object p0, v2

    .line 194
    goto/16 :goto_0

    .line 195
    .line 196
    :cond_b
    return-void
.end method
