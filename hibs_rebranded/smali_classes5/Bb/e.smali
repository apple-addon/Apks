.class public LBb/e;
.super Lvb/c;
.source "SourceFile"

# interfaces
.implements Llb/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvb/c<",
        "LBb/f;",
        ">;",
        "Llb/l;"
    }
.end annotation


# instance fields
.field public V1:[I

.field public b2:I

.field public g2:[B

.field public h2:I

.field public p2:[LBb/b;

.field public q2:[B


# direct methods
.method public constructor <init>(Ldb/i;I)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    .line 3
    .line 4
    .line 5
    const/16 v1, 0x10

    .line 6
    .line 7
    new-array v1, v1, [B

    .line 8
    .line 9
    iput-object v1, p0, LBb/e;->g2:[B

    .line 10
    .line 11
    iput p2, p0, LBb/e;->h2:I

    .line 12
    .line 13
    invoke-interface {p1}, Ldb/i;->p0()Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const/4 v1, 0x1

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    iget p2, p0, LBb/e;->b2:I

    .line 21
    .line 22
    or-int/2addr p2, v1

    .line 23
    iput p2, p0, LBb/e;->b2:I

    .line 24
    .line 25
    :cond_0
    invoke-interface {p1}, Ldb/i;->o()Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-eqz p2, :cond_1

    .line 30
    .line 31
    invoke-interface {p1}, Ldb/i;->n0()Ldb/n;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    invoke-interface {p1}, Ldb/i;->n0()Ldb/n;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    sget-object v2, Ldb/n;->f:Ldb/n;

    .line 42
    .line 43
    invoke-virtual {p2, v2}, Ldb/n;->a(Ldb/n;)Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_1

    .line 48
    .line 49
    iget p2, p0, LBb/e;->b2:I

    .line 50
    .line 51
    or-int/lit8 p2, p2, 0x40

    .line 52
    .line 53
    iput p2, p0, LBb/e;->b2:I

    .line 54
    .line 55
    :cond_1
    sget-object p2, Ldb/n;->d:Ldb/n;

    .line 56
    .line 57
    invoke-interface {p1}, Ldb/i;->k()Ldb/n;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-static {p2, v2}, Ldb/n;->e(Ldb/n;Ldb/n;)Ldb/n;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-interface {p1}, Ldb/i;->n0()Ldb/n;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-static {p2, v2}, Ldb/n;->g(Ldb/n;Ldb/n;)Ljava/util/Set;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-interface {p2}, Ljava/util/Set;->size()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    new-array v2, v2, [I

    .line 78
    .line 79
    iput-object v2, p0, LBb/e;->V1:[I

    .line 80
    .line 81
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    const/4 v2, 0x0

    .line 86
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-eqz v3, :cond_2

    .line 91
    .line 92
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    check-cast v3, Ldb/n;

    .line 97
    .line 98
    iget-object v4, p0, LBb/e;->V1:[I

    .line 99
    .line 100
    invoke-virtual {v3}, Ldb/n;->c()I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    aput v3, v4, v2

    .line 105
    .line 106
    add-int/2addr v2, v1

    .line 107
    goto :goto_0

    .line 108
    :cond_2
    invoke-interface {p1}, Ldb/i;->n0()Ldb/n;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    sget-object v2, Ldb/n;->e:Ldb/n;

    .line 113
    .line 114
    invoke-virtual {p2, v2}, Ldb/n;->a(Ldb/n;)Z

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    if-eqz p2, :cond_3

    .line 119
    .line 120
    invoke-interface {p1}, Ldb/i;->u()[B

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    iget-object v2, p0, LBb/e;->g2:[B

    .line 125
    .line 126
    array-length v3, v2

    .line 127
    invoke-static {p2, v0, v2, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 128
    .line 129
    .line 130
    :cond_3
    new-instance p2, Ljava/util/LinkedList;

    .line 131
    .line 132
    invoke-direct {p2}, Ljava/util/LinkedList;-><init>()V

    .line 133
    .line 134
    .line 135
    invoke-interface {p1}, Ldb/i;->n0()Ldb/n;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    if-eqz v0, :cond_4

    .line 140
    .line 141
    invoke-interface {p1}, Ldb/i;->n0()Ldb/n;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    sget-object v2, Ldb/n;->h:Ldb/n;

    .line 146
    .line 147
    invoke-virtual {v0, v2}, Ldb/n;->a(Ldb/n;)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-eqz v0, :cond_4

    .line 152
    .line 153
    const/16 v0, 0x20

    .line 154
    .line 155
    new-array v0, v0, [B

    .line 156
    .line 157
    invoke-interface {p1}, Ldb/i;->s0()Ljava/security/SecureRandom;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-virtual {v2, v0}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 162
    .line 163
    .line 164
    new-instance v2, LBb/d;

    .line 165
    .line 166
    filled-new-array {v1}, [I

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    invoke-direct {v2, p1, v3, v0}, LBb/d;-><init>(Ldb/i;[I[B)V

    .line 171
    .line 172
    .line 173
    invoke-interface {p2, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    iput-object v0, p0, LBb/e;->q2:[B

    .line 177
    .line 178
    invoke-interface {p1}, Ldb/i;->o()Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    if-eqz v0, :cond_4

    .line 183
    .line 184
    new-instance v0, LBb/a;

    .line 185
    .line 186
    const/4 v2, 0x2

    .line 187
    filled-new-array {v2, v1}, [I

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-direct {v0, p1, v1}, LBb/a;-><init>(Ldb/i;[I)V

    .line 192
    .line 193
    .line 194
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    :cond_4
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 198
    .line 199
    .line 200
    move-result p1

    .line 201
    new-array p1, p1, [LBb/b;

    .line 202
    .line 203
    invoke-interface {p2, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    check-cast p1, [LBb/b;

    .line 208
    .line 209
    iput-object p1, p0, LBb/e;->p2:[LBb/b;

    .line 210
    .line 211
    return-void
.end method


# virtual methods
.method public M0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public W0([BI)I
    .locals 10

    .line 1
    const-wide/16 v0, 0x24

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LBb/e;->V1:[I

    .line 7
    .line 8
    array-length v0, v0

    .line 9
    int-to-long v0, v0

    .line 10
    add-int/lit8 v2, p2, 0x2

    .line 11
    .line 12
    invoke-static {v0, v1, p1, v2}, LFb/a;->f(J[BI)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x4

    .line 16
    .line 17
    iget v1, p0, LBb/e;->h2:I

    .line 18
    .line 19
    int-to-long v1, v1

    .line 20
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v0, p2, 0x6

    .line 24
    .line 25
    const-wide/16 v1, 0x0

    .line 26
    .line 27
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v0, p2, 0x8

    .line 31
    .line 32
    iget v3, p0, LBb/e;->b2:I

    .line 33
    .line 34
    int-to-long v3, v3

    .line 35
    invoke-static {v3, v4, p1, v0}, LFb/a;->g(J[BI)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v0, p2, 0xc

    .line 39
    .line 40
    iget-object v3, p0, LBb/e;->g2:[B

    .line 41
    .line 42
    const/16 v4, 0x10

    .line 43
    .line 44
    const/4 v5, 0x0

    .line 45
    invoke-static {v3, v5, p1, v0, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v0, p2, 0x1c

    .line 49
    .line 50
    iget-object v3, p0, LBb/e;->p2:[LBb/b;

    .line 51
    .line 52
    if-eqz v3, :cond_1

    .line 53
    .line 54
    array-length v4, v3

    .line 55
    if-nez v4, :cond_0

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    array-length v3, v3

    .line 59
    int-to-long v3, v3

    .line 60
    add-int/lit8 v6, p2, 0x20

    .line 61
    .line 62
    invoke-static {v3, v4, p1, v6}, LFb/a;->f(J[BI)V

    .line 63
    .line 64
    .line 65
    add-int/lit8 v3, p2, 0x22

    .line 66
    .line 67
    invoke-static {v1, v2, p1, v3}, LFb/a;->f(J[BI)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    :goto_0
    invoke-static {v1, v2, p1, v0}, LFb/a;->h(J[BI)V

    .line 72
    .line 73
    .line 74
    const/4 v0, 0x0

    .line 75
    :goto_1
    add-int/lit8 v3, p2, 0x24

    .line 76
    .line 77
    iget-object v4, p0, LBb/e;->V1:[I

    .line 78
    .line 79
    array-length v6, v4

    .line 80
    const/4 v7, 0x0

    .line 81
    :goto_2
    if-ge v7, v6, :cond_2

    .line 82
    .line 83
    aget v8, v4, v7

    .line 84
    .line 85
    int-to-long v8, v8

    .line 86
    invoke-static {v8, v9, p1, v3}, LFb/a;->f(J[BI)V

    .line 87
    .line 88
    .line 89
    add-int/lit8 v3, v3, 0x2

    .line 90
    .line 91
    add-int/lit8 v7, v7, 0x1

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_2
    invoke-virtual {p0, v3}, Lvb/b;->L0(I)I

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    add-int/2addr v3, v4

    .line 99
    iget-object v4, p0, LBb/e;->p2:[LBb/b;

    .line 100
    .line 101
    if-eqz v4, :cond_3

    .line 102
    .line 103
    array-length v4, v4

    .line 104
    if-eqz v4, :cond_3

    .line 105
    .line 106
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    sub-int v4, v3, v4

    .line 111
    .line 112
    int-to-long v6, v4

    .line 113
    invoke-static {v6, v7, p1, v0}, LFb/a;->g(J[BI)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, LBb/e;->p2:[LBb/b;

    .line 117
    .line 118
    array-length v4, v0

    .line 119
    :goto_3
    if-ge v5, v4, :cond_3

    .line 120
    .line 121
    aget-object v6, v0, v5

    .line 122
    .line 123
    invoke-interface {v6}, LBb/b;->c()I

    .line 124
    .line 125
    .line 126
    move-result v7

    .line 127
    int-to-long v7, v7

    .line 128
    invoke-static {v7, v8, p1, v3}, LFb/a;->f(J[BI)V

    .line 129
    .line 130
    .line 131
    add-int/lit8 v7, v3, 0x2

    .line 132
    .line 133
    add-int/lit8 v8, v3, 0x4

    .line 134
    .line 135
    invoke-static {v1, v2, p1, v8}, LFb/a;->g(J[BI)V

    .line 136
    .line 137
    .line 138
    add-int/lit8 v3, v3, 0x8

    .line 139
    .line 140
    invoke-interface {v6, p1, v3}, Ldb/p;->k([BI)I

    .line 141
    .line 142
    .line 143
    move-result v6

    .line 144
    invoke-static {v6}, Lvb/b;->U0(I)I

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    int-to-long v8, v6

    .line 149
    invoke-static {v8, v9, p1, v7}, LFb/a;->f(J[BI)V

    .line 150
    .line 151
    .line 152
    add-int/2addr v3, v6

    .line 153
    add-int/lit8 v5, v5, 0x1

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_3
    sub-int/2addr v3, p2

    .line 157
    return v3
.end method

.method public bridge synthetic Y0(Ldb/d;Lvb/c;)Lvb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LBb/e;->e1(Ldb/d;Lvb/c;)LBb/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e1(Ldb/d;Lvb/c;)LBb/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "LBb/f;",
            ">;)",
            "LBb/f;"
        }
    .end annotation

    .line 1
    new-instance p2, LBb/f;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p2, p1}, LBb/f;-><init>(Ldb/i;)V

    .line 8
    .line 9
    .line 10
    return-object p2
.end method

.method public f1()I
    .locals 1

    .line 1
    iget v0, p0, LBb/e;->b2:I

    .line 2
    .line 3
    return v0
.end method

.method public g1()[B
    .locals 1

    .line 1
    iget-object v0, p0, LBb/e;->g2:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LBb/e;->k1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit8 v0, v0, 0x2

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public h1()[I
    .locals 1

    .line 1
    iget-object v0, p0, LBb/e;->V1:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public i1()[LBb/b;
    .locals 1

    .line 1
    iget-object v0, p0, LBb/e;->p2:[LBb/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public j1()[B
    .locals 1

    .line 1
    iget-object v0, p0, LBb/e;->q2:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public k1()I
    .locals 1

    .line 1
    iget v0, p0, LBb/e;->h2:I

    .line 2
    .line 3
    return v0
.end method

.method public size()I
    .locals 5

    .line 1
    iget-object v0, p0, LBb/e;->V1:[I

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    mul-int/lit8 v0, v0, 0x2

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-static {v0, v1}, Lvb/b;->V0(II)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, 0x64

    .line 12
    .line 13
    iget-object v1, p0, LBb/e;->p2:[LBb/b;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    array-length v2, v1

    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_0
    if-ge v3, v2, :cond_0

    .line 20
    .line 21
    aget-object v4, v1, v3

    .line 22
    .line 23
    invoke-interface {v4}, Ldb/p;->size()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-static {v4}, Lvb/b;->U0(I)I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    add-int/lit8 v4, v4, 0x8

    .line 32
    .line 33
    add-int/2addr v0, v4

    .line 34
    add-int/lit8 v3, v3, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-static {v0}, Lvb/b;->U0(I)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    return v0
.end method
