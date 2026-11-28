.class public final LU3/n$f;
.super LU3/n$g;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU3/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LU3/n$g<",
        "LU3/n$f;",
        ">;",
        "Ljava/lang/Comparable<",
        "LU3/n$f;",
        ">;"
    }
.end annotation


# instance fields
.field public final H:Z

.field public final e:I

.field public final f:Z

.field public final g:Z

.field public final h:Z

.field public final j:I

.field public final k:I

.field public final l:I

.field public final x:I

.field public final y:I


# direct methods
.method public constructor <init>(ILz3/N;ILU3/n$d;ILjava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    invoke-direct {p0, p1, p2, p3}, LU3/n$g;-><init>(ILz3/N;I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-static {p5, p1}, Landroidx/media3/exoplayer/k;->c(IZ)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    iput-boolean p2, p0, LU3/n$f;->f:Z

    .line 10
    .line 11
    iget-object p2, p0, LU3/n$g;->d:Lz3/r;

    .line 12
    .line 13
    iget p2, p2, Lz3/r;->e:I

    .line 14
    .line 15
    iget p3, p4, Lz3/P;->C:I

    .line 16
    .line 17
    not-int p3, p3

    .line 18
    and-int/2addr p2, p3

    .line 19
    const/4 p3, 0x1

    .line 20
    and-int/lit8 v0, p2, 0x1

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    move v0, p3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v0, p1

    .line 27
    :goto_0
    iput-boolean v0, p0, LU3/n$f;->g:Z

    .line 28
    .line 29
    const/4 v0, 0x2

    .line 30
    and-int/2addr p2, v0

    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    move p2, p3

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move p2, p1

    .line 36
    :goto_1
    iput-boolean p2, p0, LU3/n$f;->h:Z

    .line 37
    .line 38
    iget-object p2, p4, Lz3/P;->y:LUf/l0;

    .line 39
    .line 40
    if-eqz p7, :cond_2

    .line 41
    .line 42
    invoke-static {p7}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    invoke-virtual {p2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    const-string v1, ""

    .line 54
    .line 55
    invoke-static {v1}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    goto :goto_2

    .line 60
    :cond_3
    move-object v1, p2

    .line 61
    :goto_2
    move v2, p1

    .line 62
    :goto_3
    iget v3, v1, LUf/l0;->d:I

    .line 63
    .line 64
    const v4, 0x7fffffff

    .line 65
    .line 66
    .line 67
    if-ge v2, v3, :cond_5

    .line 68
    .line 69
    iget-object v3, p0, LU3/n$g;->d:Lz3/r;

    .line 70
    .line 71
    invoke-virtual {v1, v2}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    check-cast v5, Ljava/lang/String;

    .line 76
    .line 77
    iget-boolean v6, p4, Lz3/P;->D:Z

    .line 78
    .line 79
    invoke-static {v3, v5, v6}, LU3/n;->n(Lz3/r;Ljava/lang/String;Z)I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-lez v3, :cond_4

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_4
    add-int/2addr v2, p3

    .line 87
    goto :goto_3

    .line 88
    :cond_5
    move v3, p1

    .line 89
    move v2, v4

    .line 90
    :goto_4
    iput v2, p0, LU3/n$f;->j:I

    .line 91
    .line 92
    iput v3, p0, LU3/n$f;->k:I

    .line 93
    .line 94
    if-eqz p7, :cond_6

    .line 95
    .line 96
    const/16 p7, 0x440

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_6
    iget p7, p4, Lz3/P;->A:I

    .line 100
    .line 101
    :goto_5
    iget-object v1, p0, LU3/n$g;->d:Lz3/r;

    .line 102
    .line 103
    iget v1, v1, Lz3/r;->f:I

    .line 104
    .line 105
    sget-object v2, LU3/n;->k:LUf/j0;

    .line 106
    .line 107
    if-eqz v1, :cond_7

    .line 108
    .line 109
    if-ne v1, p7, :cond_7

    .line 110
    .line 111
    move p7, v4

    .line 112
    goto :goto_6

    .line 113
    :cond_7
    and-int/2addr p7, v1

    .line 114
    invoke-static {p7}, Ljava/lang/Integer;->bitCount(I)I

    .line 115
    .line 116
    .line 117
    move-result p7

    .line 118
    :goto_6
    iput p7, p0, LU3/n$f;->l:I

    .line 119
    .line 120
    iget-object v1, p0, LU3/n$g;->d:Lz3/r;

    .line 121
    .line 122
    iget v2, v1, Lz3/r;->f:I

    .line 123
    .line 124
    and-int/lit16 v2, v2, 0x1440

    .line 125
    .line 126
    if-eqz v2, :cond_8

    .line 127
    .line 128
    move v2, p3

    .line 129
    goto :goto_7

    .line 130
    :cond_8
    move v2, p1

    .line 131
    :goto_7
    iput-boolean v2, p0, LU3/n$f;->H:Z

    .line 132
    .line 133
    iget-object v2, p4, Lz3/P;->z:LUf/l0;

    .line 134
    .line 135
    invoke-static {v1, v2}, LU3/n;->h(Lz3/r;LUf/l0;)I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    iput v1, p0, LU3/n$f;->x:I

    .line 140
    .line 141
    invoke-static {p6}, LU3/n;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    if-nez v2, :cond_9

    .line 146
    .line 147
    move v2, p3

    .line 148
    goto :goto_8

    .line 149
    :cond_9
    move v2, p1

    .line 150
    :goto_8
    iget-object v5, p0, LU3/n$g;->d:Lz3/r;

    .line 151
    .line 152
    invoke-static {v5, p6, v2}, LU3/n;->n(Lz3/r;Ljava/lang/String;Z)I

    .line 153
    .line 154
    .line 155
    move-result p6

    .line 156
    iput p6, p0, LU3/n$f;->y:I

    .line 157
    .line 158
    if-gtz v3, :cond_e

    .line 159
    .line 160
    invoke-virtual {p2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-eqz v2, :cond_a

    .line 165
    .line 166
    if-gtz p7, :cond_e

    .line 167
    .line 168
    :cond_a
    invoke-virtual {p2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 169
    .line 170
    .line 171
    move-result p2

    .line 172
    if-eqz p2, :cond_b

    .line 173
    .line 174
    if-ne v1, v4, :cond_e

    .line 175
    .line 176
    :cond_b
    iget-boolean p2, p0, LU3/n$f;->g:Z

    .line 177
    .line 178
    if-nez p2, :cond_e

    .line 179
    .line 180
    iget-boolean p2, p0, LU3/n$f;->h:Z

    .line 181
    .line 182
    if-eqz p2, :cond_c

    .line 183
    .line 184
    if-gtz p6, :cond_e

    .line 185
    .line 186
    :cond_c
    iget-boolean p2, p4, Lz3/P;->x:Z

    .line 187
    .line 188
    if-eqz p2, :cond_d

    .line 189
    .line 190
    goto :goto_9

    .line 191
    :cond_d
    move p3, p1

    .line 192
    :cond_e
    :goto_9
    iget-boolean p2, p4, LU3/n$d;->B0:Z

    .line 193
    .line 194
    invoke-static {p5, p2}, Landroidx/media3/exoplayer/k;->c(IZ)Z

    .line 195
    .line 196
    .line 197
    move-result p2

    .line 198
    if-eqz p2, :cond_f

    .line 199
    .line 200
    if-eqz p3, :cond_f

    .line 201
    .line 202
    move p1, v0

    .line 203
    :cond_f
    iput p1, p0, LU3/n$f;->e:I

    .line 204
    .line 205
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LU3/n$f;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public final bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, LU3/n$f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LU3/n$f;->g(LU3/n$f;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final e(LU3/n$g;)Z
    .locals 4

    .line 1
    check-cast p1, LU3/n$f;

    .line 2
    .line 3
    iget-object v0, p0, LU3/n$g;->d:Lz3/r;

    .line 4
    .line 5
    iget-object v1, v0, Lz3/r;->o:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p1, LU3/n$g;->d:Lz3/r;

    .line 8
    .line 9
    iget-object v3, v2, Lz3/r;->o:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object v1, v2, Lz3/r;->d:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v3, v0, Lz3/r;->d:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v3, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    iget v0, v0, Lz3/r;->f:I

    .line 28
    .line 29
    iget v1, v2, Lz3/r;->f:I

    .line 30
    .line 31
    if-ne v0, v1, :cond_0

    .line 32
    .line 33
    iget-boolean v0, p0, LU3/n$f;->h:Z

    .line 34
    .line 35
    iget-boolean v1, p1, LU3/n$f;->h:Z

    .line 36
    .line 37
    if-ne v0, v1, :cond_0

    .line 38
    .line 39
    iget-boolean p0, p0, LU3/n$f;->g:Z

    .line 40
    .line 41
    iget-boolean p1, p1, LU3/n$f;->g:Z

    .line 42
    .line 43
    if-ne p0, p1, :cond_0

    .line 44
    .line 45
    const/4 p0, 0x1

    .line 46
    return p0

    .line 47
    :cond_0
    const/4 p0, 0x0

    .line 48
    return p0
.end method

.method public final g(LU3/n$f;)I
    .locals 7

    .line 1
    sget-object v0, LUf/v;->a:LUf/v$a;

    .line 2
    .line 3
    iget-boolean v1, p1, LU3/n$f;->f:Z

    .line 4
    .line 5
    iget-boolean v2, p0, LU3/n$f;->f:Z

    .line 6
    .line 7
    invoke-virtual {v0, v2, v1}, LUf/v$a;->c(ZZ)LUf/v;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v1, p0, LU3/n$f;->j:I

    .line 12
    .line 13
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget v2, p1, LU3/n$f;->j:I

    .line 18
    .line 19
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    sget-object v3, LUf/h0;->a:LUf/h0;

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    sget-object v4, LUf/p0;->a:LUf/p0;

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2, v4}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget v1, p0, LU3/n$f;->k:I

    .line 35
    .line 36
    iget v2, p1, LU3/n$f;->k:I

    .line 37
    .line 38
    invoke-virtual {v0, v1, v2}, LUf/v;->a(II)LUf/v;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget v2, p0, LU3/n$f;->l:I

    .line 43
    .line 44
    iget v5, p1, LU3/n$f;->l:I

    .line 45
    .line 46
    invoke-virtual {v0, v2, v5}, LUf/v;->a(II)LUf/v;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget v5, p0, LU3/n$f;->x:I

    .line 51
    .line 52
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    iget v6, p1, LU3/n$f;->x:I

    .line 57
    .line 58
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {v0, v5, v6, v4}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget-boolean v5, p0, LU3/n$f;->g:Z

    .line 67
    .line 68
    iget-boolean v6, p1, LU3/n$f;->g:Z

    .line 69
    .line 70
    invoke-virtual {v0, v5, v6}, LUf/v;->c(ZZ)LUf/v;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iget-boolean v5, p0, LU3/n$f;->h:Z

    .line 75
    .line 76
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    iget-boolean v6, p1, LU3/n$f;->h:Z

    .line 81
    .line 82
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    if-nez v1, :cond_0

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_0
    move-object v3, v4

    .line 90
    :goto_0
    invoke-virtual {v0, v5, v6, v3}, LUf/v;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iget v1, p0, LU3/n$f;->y:I

    .line 95
    .line 96
    iget v3, p1, LU3/n$f;->y:I

    .line 97
    .line 98
    invoke-virtual {v0, v1, v3}, LUf/v;->a(II)LUf/v;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    if-nez v2, :cond_1

    .line 103
    .line 104
    iget-boolean p0, p0, LU3/n$f;->H:Z

    .line 105
    .line 106
    iget-boolean p1, p1, LU3/n$f;->H:Z

    .line 107
    .line 108
    invoke-virtual {v0, p0, p1}, LUf/v;->d(ZZ)LUf/v;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    :cond_1
    invoke-virtual {v0}, LUf/v;->e()I

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    return p0
.end method
