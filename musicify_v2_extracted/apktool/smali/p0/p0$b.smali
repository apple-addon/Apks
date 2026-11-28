.class public final Lp0/p0$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lb0/m1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp0/p0;-><init>(Lb0/Z1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public a:Z

.field public b:Lz1/W;

.field public c:Lp0/E;

.field public final synthetic d:Lp0/p0;


# direct methods
.method public constructor <init>(Lp0/p0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/p0$b;->d:Lp0/p0;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lp0/p0$b;->a:Z

    .line 8
    .line 9
    sget-object p1, Lp0/E$a;->a:LJ3/k;

    .line 10
    .line 11
    iput-object p1, p0, Lp0/p0$b;->c:Lp0/E;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lp0/p0$b;->f()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(JLp0/E;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lp0/p0$b;->d:Lp0/p0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lp0/p0;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_5

    .line 8
    .line 9
    iget-object v1, v0, Lp0/p0;->s:Lz0/C0;

    .line 10
    .line 11
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Lb0/F0;

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    goto/16 :goto_1

    .line 20
    .line 21
    :cond_0
    sget-object v2, Lb0/F0;->SelectionEnd:Lb0/F0;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, -0x1

    .line 27
    iput v1, v0, Lp0/p0;->u:I

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    iput-boolean v1, p0, Lp0/p0$b;->a:Z

    .line 31
    .line 32
    iput-object p3, p0, Lp0/p0$b;->c:Lp0/E;

    .line 33
    .line 34
    invoke-virtual {v0}, Lp0/p0;->o()V

    .line 35
    .line 36
    .line 37
    iget-object p3, v0, Lp0/p0;->d:Lb0/U0;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    if-eqz p3, :cond_2

    .line 41
    .line 42
    invoke-virtual {p3}, Lb0/U0;->d()Lb0/O1;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    if-eqz p3, :cond_2

    .line 47
    .line 48
    invoke-virtual {p3, p1, p2}, Lb0/O1;->c(J)Z

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    if-ne p3, v1, :cond_2

    .line 53
    .line 54
    invoke-virtual {v0}, Lp0/p0;->n()LE1/L;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    iget-object p3, p3, LE1/L;->a:Lz1/c;

    .line 59
    .line 60
    iget-object p3, p3, Lz1/c;->b:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 63
    .line 64
    .line 65
    move-result p3

    .line 66
    if-nez p3, :cond_1

    .line 67
    .line 68
    goto/16 :goto_1

    .line 69
    .line 70
    :cond_1
    invoke-virtual {v0, v2}, Lp0/p0;->h(Z)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Lp0/p0;->n()LE1/L;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    sget-wide v1, Lz1/W;->b:J

    .line 78
    .line 79
    const/4 v3, 0x5

    .line 80
    const/4 v4, 0x0

    .line 81
    invoke-static {p3, v4, v1, v2, v3}, LE1/L;->a(LE1/L;Lz1/c;JI)LE1/L;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    iget-object v6, p0, Lp0/p0$b;->c:Lp0/E;

    .line 86
    .line 87
    const/4 v4, 0x1

    .line 88
    const/4 v5, 0x0

    .line 89
    const/4 v7, 0x1

    .line 90
    move-wide v2, p1

    .line 91
    invoke-static/range {v0 .. v7}, Lp0/p0;->c(Lp0/p0;LE1/L;JZZLp0/E;Z)J

    .line 92
    .line 93
    .line 94
    move-result-wide p1

    .line 95
    move-wide v3, v2

    .line 96
    new-instance p3, Lz1/W;

    .line 97
    .line 98
    invoke-direct {p3, p1, p2}, Lz1/W;-><init>(J)V

    .line 99
    .line 100
    .line 101
    iput-object p3, v0, Lp0/p0;->q:Lz1/W;

    .line 102
    .line 103
    new-instance p3, Lz1/W;

    .line 104
    .line 105
    invoke-direct {p3, p1, p2}, Lz1/W;-><init>(J)V

    .line 106
    .line 107
    .line 108
    iput-object p3, p0, Lp0/p0$b;->b:Lz1/W;

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_2
    move-wide v3, p1

    .line 112
    iget-object p1, v0, Lp0/p0;->d:Lb0/U0;

    .line 113
    .line 114
    if-eqz p1, :cond_4

    .line 115
    .line 116
    invoke-virtual {p1}, Lb0/U0;->d()Lb0/O1;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    if-eqz p1, :cond_4

    .line 121
    .line 122
    invoke-virtual {p1, v3, v4, v1}, Lb0/O1;->b(JZ)I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    iget-object p2, v0, Lp0/p0;->b:LE1/B;

    .line 127
    .line 128
    invoke-interface {p2, p1}, LE1/B;->a(I)I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    invoke-virtual {v0}, Lp0/p0;->n()LE1/L;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    iget-object p2, p2, LE1/L;->a:Lz1/c;

    .line 137
    .line 138
    invoke-static {p1, p1}, LNj/u0;->d(II)J

    .line 139
    .line 140
    .line 141
    move-result-wide v5

    .line 142
    invoke-static {p2, v5, v6}, Lp0/p0;->e(Lz1/c;J)LE1/L;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {v0, v2}, Lp0/p0;->h(Z)V

    .line 147
    .line 148
    .line 149
    iget-object p2, v0, Lp0/p0;->l:Ld1/a;

    .line 150
    .line 151
    if-eqz p2, :cond_3

    .line 152
    .line 153
    const/16 p3, 0x9

    .line 154
    .line 155
    invoke-interface {p2, p3}, Ld1/a;->a(I)V

    .line 156
    .line 157
    .line 158
    :cond_3
    iget-object p2, v0, Lp0/p0;->c:Loi/l;

    .line 159
    .line 160
    invoke-interface {p2, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    new-instance p2, Lz1/W;

    .line 164
    .line 165
    iget-wide v5, p1, LE1/L;->b:J

    .line 166
    .line 167
    invoke-direct {p2, v5, v6}, Lz1/W;-><init>(J)V

    .line 168
    .line 169
    .line 170
    iput-object p2, v0, Lp0/p0;->x:Lz1/W;

    .line 171
    .line 172
    :cond_4
    iput-boolean v2, p0, Lp0/p0$b;->a:Z

    .line 173
    .line 174
    :goto_0
    sget-object p0, Lb0/G0;->None:Lb0/G0;

    .line 175
    .line 176
    invoke-virtual {v0, p0}, Lp0/p0;->q(Lb0/G0;)V

    .line 177
    .line 178
    .line 179
    iput-wide v3, v0, Lp0/p0;->p:J

    .line 180
    .line 181
    new-instance p0, LU0/c;

    .line 182
    .line 183
    invoke-direct {p0, v3, v4}, LU0/c;-><init>(J)V

    .line 184
    .line 185
    .line 186
    iget-object p1, v0, Lp0/p0;->t:Lz0/C0;

    .line 187
    .line 188
    invoke-virtual {p1, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    const-wide/16 p0, 0x0

    .line 192
    .line 193
    iput-wide p0, v0, Lp0/p0;->r:J

    .line 194
    .line 195
    :cond_5
    :goto_1
    return-void
.end method

.method public final d()V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(J)V
    .locals 8

    .line 1
    iget-object v0, p0, Lp0/p0$b;->d:Lp0/p0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lp0/p0;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_6

    .line 8
    .line 9
    invoke-virtual {v0}, Lp0/p0;->n()LE1/L;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v1, v1, LE1/L;->a:Lz1/c;

    .line 14
    .line 15
    iget-object v1, v1, Lz1/c;->b:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    goto/16 :goto_4

    .line 24
    .line 25
    :cond_0
    iget-wide v1, v0, Lp0/p0;->r:J

    .line 26
    .line 27
    invoke-static {v1, v2, p1, p2}, LU0/c;->f(JJ)J

    .line 28
    .line 29
    .line 30
    move-result-wide p1

    .line 31
    iput-wide p1, v0, Lp0/p0;->r:J

    .line 32
    .line 33
    iget-object p1, v0, Lp0/p0;->d:Lb0/U0;

    .line 34
    .line 35
    const/4 p2, 0x0

    .line 36
    if-eqz p1, :cond_5

    .line 37
    .line 38
    invoke-virtual {p1}, Lb0/U0;->d()Lb0/O1;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p1, :cond_5

    .line 43
    .line 44
    iget-wide v1, v0, Lp0/p0;->p:J

    .line 45
    .line 46
    iget-wide v3, v0, Lp0/p0;->r:J

    .line 47
    .line 48
    invoke-static {v1, v2, v3, v4}, LU0/c;->f(JJ)J

    .line 49
    .line 50
    .line 51
    move-result-wide v1

    .line 52
    new-instance v3, LU0/c;

    .line 53
    .line 54
    invoke-direct {v3, v1, v2}, LU0/c;-><init>(J)V

    .line 55
    .line 56
    .line 57
    iget-object v1, v0, Lp0/p0;->t:Lz0/C0;

    .line 58
    .line 59
    invoke-virtual {v1, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object v1, v0, Lp0/p0;->q:Lz1/W;

    .line 63
    .line 64
    if-nez v1, :cond_2

    .line 65
    .line 66
    invoke-virtual {v0}, Lp0/p0;->i()LU0/c;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-wide v1, v1, LU0/c;->a:J

    .line 74
    .line 75
    invoke-virtual {p1, v1, v2}, Lb0/O1;->c(J)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_2

    .line 80
    .line 81
    iget-object v1, v0, Lp0/p0;->b:LE1/B;

    .line 82
    .line 83
    iget-wide v2, v0, Lp0/p0;->p:J

    .line 84
    .line 85
    const/4 v4, 0x1

    .line 86
    invoke-virtual {p1, v2, v3, v4}, Lb0/O1;->b(JZ)I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-interface {v1, v2}, LE1/B;->a(I)I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    iget-object v2, v0, Lp0/p0;->b:LE1/B;

    .line 95
    .line 96
    invoke-virtual {v0}, Lp0/p0;->i()LU0/c;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iget-wide v5, v3, LU0/c;->a:J

    .line 104
    .line 105
    invoke-virtual {p1, v5, v6, v4}, Lb0/O1;->b(JZ)I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    invoke-interface {v2, p1}, LE1/B;->a(I)I

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-ne v1, p1, :cond_1

    .line 114
    .line 115
    sget-object p1, Lp0/E$a;->a:LJ3/k;

    .line 116
    .line 117
    :goto_0
    move-object v6, p1

    .line 118
    goto :goto_1

    .line 119
    :cond_1
    sget-object p1, Lp0/E$a;->c:LJ3/m;

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :goto_1
    invoke-virtual {v0}, Lp0/p0;->n()LE1/L;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v0}, Lp0/p0;->i()LU0/c;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    iget-wide v2, p1, LU0/c;->a:J

    .line 134
    .line 135
    const/4 v4, 0x0

    .line 136
    const/4 v5, 0x0

    .line 137
    const/4 v7, 0x1

    .line 138
    invoke-static/range {v0 .. v7}, Lp0/p0;->c(Lp0/p0;LE1/L;JZZLp0/E;Z)J

    .line 139
    .line 140
    .line 141
    move-result-wide v1

    .line 142
    goto :goto_3

    .line 143
    :cond_2
    iget-object v1, v0, Lp0/p0;->q:Lz1/W;

    .line 144
    .line 145
    if-eqz v1, :cond_3

    .line 146
    .line 147
    const/16 v2, 0x20

    .line 148
    .line 149
    iget-wide v3, v1, Lz1/W;->a:J

    .line 150
    .line 151
    shr-long v1, v3, v2

    .line 152
    .line 153
    long-to-int v1, v1

    .line 154
    goto :goto_2

    .line 155
    :cond_3
    iget-wide v1, v0, Lp0/p0;->p:J

    .line 156
    .line 157
    invoke-virtual {p1, v1, v2, p2}, Lb0/O1;->b(JZ)I

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    :goto_2
    invoke-virtual {v0}, Lp0/p0;->i()LU0/c;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    iget-wide v2, v2, LU0/c;->a:J

    .line 169
    .line 170
    invoke-virtual {p1, v2, v3, p2}, Lb0/O1;->b(JZ)I

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    iget-object v2, v0, Lp0/p0;->q:Lz1/W;

    .line 175
    .line 176
    if-nez v2, :cond_4

    .line 177
    .line 178
    if-ne v1, p1, :cond_4

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_4
    invoke-virtual {v0}, Lp0/p0;->n()LE1/L;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-virtual {v0}, Lp0/p0;->i()LU0/c;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    iget-object v6, p0, Lp0/p0$b;->c:Lp0/E;

    .line 193
    .line 194
    const/4 v4, 0x0

    .line 195
    const/4 v5, 0x0

    .line 196
    iget-wide v2, p1, LU0/c;->a:J

    .line 197
    .line 198
    const/4 v7, 0x1

    .line 199
    invoke-static/range {v0 .. v7}, Lp0/p0;->c(Lp0/p0;LE1/L;JZZLp0/E;Z)J

    .line 200
    .line 201
    .line 202
    move-result-wide v1

    .line 203
    :goto_3
    new-instance p1, Lz1/W;

    .line 204
    .line 205
    invoke-direct {p1, v1, v2}, Lz1/W;-><init>(J)V

    .line 206
    .line 207
    .line 208
    iput-object p1, p0, Lp0/p0$b;->b:Lz1/W;

    .line 209
    .line 210
    iget-object p1, v0, Lp0/p0;->q:Lz1/W;

    .line 211
    .line 212
    invoke-static {v1, v2, p1}, Lz1/W;->b(JLjava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    if-nez p1, :cond_5

    .line 217
    .line 218
    iput-boolean p2, p0, Lp0/p0$b;->a:Z

    .line 219
    .line 220
    :cond_5
    invoke-virtual {v0, p2}, Lp0/p0;->t(Z)V

    .line 221
    .line 222
    .line 223
    :cond_6
    :goto_4
    return-void
.end method

.method public final f()V
    .locals 7

    .line 1
    iget-object v0, p0, Lp0/p0$b;->d:Lp0/p0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, v0, Lp0/p0;->s:Lz0/C0;

    .line 5
    .line 6
    invoke-virtual {v2, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v2, v0, Lp0/p0;->t:Lz0/C0;

    .line 10
    .line 11
    invoke-virtual {v2, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lp0/E$a;->a:LJ3/k;

    .line 15
    .line 16
    iput-object v2, p0, Lp0/p0$b;->c:Lp0/E;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v0, v2}, Lp0/p0;->t(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v3, p0, Lp0/p0$b;->b:Lz1/W;

    .line 23
    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    iget-wide v3, v3, Lz1/W;->a:J

    .line 27
    .line 28
    :goto_0
    invoke-static {v3, v4}, Lz1/W;->d(J)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    invoke-virtual {v0}, Lp0/p0;->n()LE1/L;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    iget-wide v3, v3, LE1/L;->b:J

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :goto_1
    if-eqz v3, :cond_1

    .line 41
    .line 42
    sget-object v4, Lb0/G0;->Cursor:Lb0/G0;

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_1
    sget-object v4, Lb0/G0;->Selection:Lb0/G0;

    .line 46
    .line 47
    :goto_2
    invoke-virtual {v0, v4}, Lp0/p0;->q(Lb0/G0;)V

    .line 48
    .line 49
    .line 50
    iget-object v4, v0, Lp0/p0;->d:Lb0/U0;

    .line 51
    .line 52
    const/4 v5, 0x0

    .line 53
    if-eqz v4, :cond_3

    .line 54
    .line 55
    if-nez v3, :cond_2

    .line 56
    .line 57
    invoke-static {v0, v2}, Lp0/y0;->a(Lp0/p0;Z)Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-eqz v6, :cond_2

    .line 62
    .line 63
    move v6, v2

    .line 64
    goto :goto_3

    .line 65
    :cond_2
    move v6, v5

    .line 66
    :goto_3
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    iget-object v4, v4, Lb0/U0;->m:Lz0/C0;

    .line 71
    .line 72
    invoke-virtual {v4, v6}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    iget-object v4, v0, Lp0/p0;->d:Lb0/U0;

    .line 76
    .line 77
    if-eqz v4, :cond_5

    .line 78
    .line 79
    if-nez v3, :cond_4

    .line 80
    .line 81
    invoke-static {v0, v5}, Lp0/y0;->a(Lp0/p0;Z)Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_4

    .line 86
    .line 87
    move v6, v2

    .line 88
    goto :goto_4

    .line 89
    :cond_4
    move v6, v5

    .line 90
    :goto_4
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    iget-object v4, v4, Lb0/U0;->n:Lz0/C0;

    .line 95
    .line 96
    invoke-virtual {v4, v6}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_5
    iget-object v4, v0, Lp0/p0;->d:Lb0/U0;

    .line 100
    .line 101
    if-eqz v4, :cond_7

    .line 102
    .line 103
    if-eqz v3, :cond_6

    .line 104
    .line 105
    invoke-static {v0, v2}, Lp0/y0;->a(Lp0/p0;Z)Z

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    if-eqz v3, :cond_6

    .line 110
    .line 111
    goto :goto_5

    .line 112
    :cond_6
    move v2, v5

    .line 113
    :goto_5
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    iget-object v3, v4, Lb0/U0;->o:Lz0/C0;

    .line 118
    .line 119
    invoke-virtual {v3, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    :cond_7
    iget-boolean p0, p0, Lp0/p0$b;->a:Z

    .line 123
    .line 124
    if-eqz p0, :cond_8

    .line 125
    .line 126
    iget-object p0, v0, Lp0/p0;->q:Lz1/W;

    .line 127
    .line 128
    invoke-static {v0, p0}, Lp0/p0;->b(Lp0/p0;Lz1/W;)V

    .line 129
    .line 130
    .line 131
    :cond_8
    iput-object v1, v0, Lp0/p0;->q:Lz1/W;

    .line 132
    .line 133
    return-void
.end method

.method public final onCancel()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lp0/p0$b;->f()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
