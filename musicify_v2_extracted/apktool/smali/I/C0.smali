.class public final LI/C0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI/C0$a;,
        LI/C0$b;,
        LI/C0$c;,
        LI/C0$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LI/b0;

.field public final b:LI/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "*>;"
        }
    .end annotation
.end field

.field public final c:Ljava/lang/String;

.field public final d:Lz0/C0;

.field public final e:Lz0/C0;

.field public final f:Lz0/B0;

.field public final g:Lz0/B0;

.field public final h:Lz0/C0;

.field public final i:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "LI/C0<",
            "TS;>.d<**>;>;"
        }
    .end annotation
.end field

.field public final j:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "LI/C0<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final k:Lz0/C0;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(LI/b0;LI/C0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LI/C0;->a:LI/b0;

    .line 3
    iput-object p2, p0, LI/C0;->b:LI/C0;

    .line 4
    iput-object p3, p0, LI/C0;->c:Ljava/lang/String;

    .line 5
    iget-object p2, p1, LI/b0;->b:Lz0/C0;

    .line 6
    invoke-virtual {p2}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object p2

    .line 7
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p2

    iput-object p2, p0, LI/C0;->d:Lz0/C0;

    .line 8
    new-instance p2, LI/C0$c;

    .line 9
    iget-object p1, p1, LI/b0;->b:Lz0/C0;

    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object p1

    .line 10
    invoke-direct {p2, p3, p1}, LI/C0$c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, LI/C0;->e:Lz0/C0;

    .line 11
    new-instance p1, Lz0/B0;

    const-wide/16 p2, 0x0

    invoke-direct {p1, p2, p3}, Lz0/B0;-><init>(J)V

    .line 12
    iput-object p1, p0, LI/C0;->f:Lz0/B0;

    .line 13
    new-instance p1, Lz0/B0;

    const-wide/high16 p2, -0x8000000000000000L

    invoke-direct {p1, p2, p3}, Lz0/B0;-><init>(J)V

    .line 14
    iput-object p1, p0, LI/C0;->g:Lz0/B0;

    .line 15
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p2

    iput-object p2, p0, LI/C0;->h:Lz0/C0;

    .line 16
    new-instance p2, LM0/q;

    invoke-direct {p2}, LM0/q;-><init>()V

    .line 17
    iput-object p2, p0, LI/C0;->i:LM0/q;

    .line 18
    new-instance p2, LM0/q;

    invoke-direct {p2}, LM0/q;-><init>()V

    .line 19
    iput-object p2, p0, LI/C0;->j:LM0/q;

    .line 20
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, LI/C0;->k:Lz0/C0;

    .line 21
    new-instance p1, LI/A0;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LI/A0;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lz0/n;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const v2, -0x59064cff

    .line 4
    .line 5
    .line 6
    invoke-interface {p2, v2}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    and-int/lit8 v2, p3, 0x6

    .line 11
    .line 12
    if-nez v2, :cond_2

    .line 13
    .line 14
    and-int/lit8 v2, p3, 0x8

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {p2, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    :goto_0
    if-eqz v2, :cond_1

    .line 28
    .line 29
    const/4 v2, 0x4

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/4 v2, 0x2

    .line 32
    :goto_1
    or-int/2addr v2, p3

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    move v2, p3

    .line 35
    :goto_2
    and-int/lit8 v3, p3, 0x30

    .line 36
    .line 37
    const/16 v4, 0x20

    .line 38
    .line 39
    if-nez v3, :cond_4

    .line 40
    .line 41
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_3

    .line 46
    .line 47
    move v3, v4

    .line 48
    goto :goto_3

    .line 49
    :cond_3
    const/16 v3, 0x10

    .line 50
    .line 51
    :goto_3
    or-int/2addr v2, v3

    .line 52
    :cond_4
    and-int/lit8 v3, v2, 0x13

    .line 53
    .line 54
    const/16 v5, 0x12

    .line 55
    .line 56
    if-eq v3, v5, :cond_5

    .line 57
    .line 58
    move v3, v0

    .line 59
    goto :goto_4

    .line 60
    :cond_5
    move v3, v1

    .line 61
    :goto_4
    and-int/lit8 v5, v2, 0x1

    .line 62
    .line 63
    invoke-virtual {p2, v5, v3}, Lz0/q;->s(IZ)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_f

    .line 68
    .line 69
    invoke-virtual {p0}, LI/C0;->f()Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    const v5, 0x18d14d41

    .line 74
    .line 75
    .line 76
    if-nez v3, :cond_e

    .line 77
    .line 78
    const v3, 0x1bc78ba1

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2, v3}, Lz0/q;->P(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, p1}, LI/C0;->j(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    and-int/lit8 v2, v2, 0x70

    .line 88
    .line 89
    if-ne v2, v4, :cond_6

    .line 90
    .line 91
    move v3, v0

    .line 92
    goto :goto_5

    .line 93
    :cond_6
    move v3, v1

    .line 94
    :goto_5
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 99
    .line 100
    if-nez v3, :cond_7

    .line 101
    .line 102
    if-ne v6, v7, :cond_8

    .line 103
    .line 104
    :cond_7
    new-instance v3, LI/x0;

    .line 105
    .line 106
    invoke-direct {v3, p0, v1}, LI/x0;-><init>(Ljava/lang/Object;I)V

    .line 107
    .line 108
    .line 109
    invoke-static {v3}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    invoke-virtual {p2, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    :cond_8
    check-cast v6, Lz0/D1;

    .line 117
    .line 118
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    check-cast v3, Ljava/lang/Boolean;

    .line 123
    .line 124
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    if-eqz v3, :cond_d

    .line 129
    .line 130
    const v3, 0x1bcdc5d4

    .line 131
    .line 132
    .line 133
    invoke-virtual {p2, v3}, Lz0/q;->P(I)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    if-ne v3, v7, :cond_9

    .line 141
    .line 142
    sget-object v3, Lz0/V;->a:Lz0/S;

    .line 143
    .line 144
    invoke-virtual {p2}, Lz0/q;->p()Lei/e;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-static {v3, p2}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    :cond_9
    check-cast v3, LNj/G;

    .line 153
    .line 154
    invoke-virtual {p2, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v5

    .line 158
    if-ne v2, v4, :cond_a

    .line 159
    .line 160
    goto :goto_6

    .line 161
    :cond_a
    move v0, v1

    .line 162
    :goto_6
    or-int/2addr v0, v5

    .line 163
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    if-nez v0, :cond_b

    .line 168
    .line 169
    if-ne v2, v7, :cond_c

    .line 170
    .line 171
    :cond_b
    new-instance v2, LI/y0;

    .line 172
    .line 173
    invoke-direct {v2, v3, v1, p0}, LI/y0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p2, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    :cond_c
    check-cast v2, Loi/l;

    .line 180
    .line 181
    invoke-static {v3, p0, v2, p2}, Lz0/V;->a(Ljava/lang/Object;Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 182
    .line 183
    .line 184
    :goto_7
    invoke-virtual {p2, v1}, Lz0/q;->Y(Z)V

    .line 185
    .line 186
    .line 187
    goto :goto_8

    .line 188
    :cond_d
    invoke-virtual {p2, v5}, Lz0/q;->P(I)V

    .line 189
    .line 190
    .line 191
    goto :goto_7

    .line 192
    :goto_8
    invoke-virtual {p2, v1}, Lz0/q;->Y(Z)V

    .line 193
    .line 194
    .line 195
    goto :goto_9

    .line 196
    :cond_e
    invoke-virtual {p2, v5}, Lz0/q;->P(I)V

    .line 197
    .line 198
    .line 199
    goto :goto_8

    .line 200
    :cond_f
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 201
    .line 202
    .line 203
    :goto_9
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    if-eqz p2, :cond_10

    .line 208
    .line 209
    new-instance v0, LI/z0;

    .line 210
    .line 211
    invoke-direct {v0, p3, v1, p0, p1}, LI/z0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 215
    .line 216
    :cond_10
    return-void
.end method

.method public final b()J
    .locals 8

    .line 1
    iget-object v0, p0, LI/C0;->i:LM0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, LM0/q;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    move v5, v4

    .line 11
    :goto_0
    if-ge v5, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, v5}, LM0/q;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    check-cast v6, LI/C0$d;

    .line 18
    .line 19
    iget-object v6, v6, LI/C0$d;->k:Lz0/B0;

    .line 20
    .line 21
    invoke-virtual {v6}, Lz0/r1;->m()J

    .line 22
    .line 23
    .line 24
    move-result-wide v6

    .line 25
    invoke-static {v2, v3, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    add-int/lit8 v5, v5, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object p0, p0, LI/C0;->j:LM0/q;

    .line 33
    .line 34
    invoke-virtual {p0}, LM0/q;->size()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    :goto_1
    if-ge v4, v0, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0, v4}, LM0/q;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, LI/C0;

    .line 45
    .line 46
    invoke-virtual {v1}, LI/C0;->b()J

    .line 47
    .line 48
    .line 49
    move-result-wide v5

    .line 50
    invoke-static {v2, v3, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 51
    .line 52
    .line 53
    move-result-wide v2

    .line 54
    add-int/lit8 v4, v4, 0x1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    return-wide v2
.end method

.method public final c()Z
    .locals 5

    .line 1
    iget-object v0, p0, LI/C0;->i:LM0/q;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :goto_0
    if-ge v3, v1, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    check-cast v4, LI/C0$d;

    .line 16
    .line 17
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    add-int/lit8 v3, v3, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p0, p0, LI/C0;->j:LM0/q;

    .line 24
    .line 25
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    move v1, v2

    .line 30
    :goto_1
    if-ge v1, v0, :cond_2

    .line 31
    .line 32
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, LI/C0;

    .line 37
    .line 38
    invoke-virtual {v3}, LI/C0;->c()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    const/4 p0, 0x1

    .line 45
    return p0

    .line 46
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    return v2
.end method

.method public final d()J
    .locals 2

    .line 1
    iget-object v0, p0, LI/C0;->b:LI/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LI/C0;->d()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-object p0, p0, LI/C0;->f:Lz0/B0;

    .line 11
    .line 12
    invoke-virtual {p0}, Lz0/r1;->m()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0
.end method

.method public final e()LI/C0$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI/C0$b<",
            "TS;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LI/C0;->e:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LI/C0$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public final f()Z
    .locals 0

    .line 1
    iget-object p0, p0, LI/C0;->k:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final g(JZ)V
    .locals 11

    .line 1
    iget-object v0, p0, LI/C0;->g:Lz0/B0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/r1;->m()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    const-wide/high16 v3, -0x8000000000000000L

    .line 8
    .line 9
    cmp-long v1, v1, v3

    .line 10
    .line 11
    iget-object v2, p0, LI/C0;->a:LI/b0;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2}, Lz0/r1;->r(J)V

    .line 16
    .line 17
    .line 18
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 19
    .line 20
    iget-object v1, v2, LI/Q0;->a:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, Lz0/C0;

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, v2, LI/Q0;->a:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Lz0/C0;

    .line 31
    .line 32
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 45
    .line 46
    iget-object v1, v2, LI/Q0;->a:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v1, Lz0/C0;

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 54
    .line 55
    iget-object v1, p0, LI/C0;->h:Lz0/C0;

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, LI/C0;->i:LM0/q;

    .line 61
    .line 62
    invoke-virtual {v0}, LM0/q;->size()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    const/4 v2, 0x1

    .line 67
    const/4 v3, 0x0

    .line 68
    move v4, v3

    .line 69
    :goto_1
    if-ge v4, v1, :cond_5

    .line 70
    .line 71
    invoke-virtual {v0, v4}, LM0/q;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    check-cast v5, LI/C0$d;

    .line 76
    .line 77
    iget-object v6, v5, LI/C0$d;->e:Lz0/C0;

    .line 78
    .line 79
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    check-cast v6, Ljava/lang/Boolean;

    .line 84
    .line 85
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    iget-object v7, v5, LI/C0$d;->e:Lz0/C0;

    .line 90
    .line 91
    if-nez v6, :cond_3

    .line 92
    .line 93
    if-eqz p3, :cond_2

    .line 94
    .line 95
    invoke-virtual {v5}, LI/C0$d;->d()LI/w0;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    invoke-virtual {v6}, LI/w0;->d()J

    .line 100
    .line 101
    .line 102
    move-result-wide v8

    .line 103
    goto :goto_2

    .line 104
    :cond_2
    move-wide v8, p1

    .line 105
    :goto_2
    invoke-virtual {v5}, LI/C0$d;->d()LI/w0;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-virtual {v6, v8, v9}, LI/w0;->f(J)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    iget-object v10, v5, LI/C0$d;->h:Lz0/C0;

    .line 114
    .line 115
    invoke-virtual {v10, v6}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v5}, LI/C0$d;->d()LI/w0;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    invoke-virtual {v6, v8, v9}, LI/w0;->b(J)LI/s;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    iput-object v6, v5, LI/C0$d;->j:LI/s;

    .line 127
    .line 128
    invoke-virtual {v5}, LI/C0$d;->d()LI/w0;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-interface {v5, v8, v9}, LI/h;->c(J)Z

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    if-eqz v5, :cond_3

    .line 137
    .line 138
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 139
    .line 140
    invoke-virtual {v7, v5}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    :cond_3
    invoke-virtual {v7}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    check-cast v5, Ljava/lang/Boolean;

    .line 148
    .line 149
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    if-nez v5, :cond_4

    .line 154
    .line 155
    move v2, v3

    .line 156
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_5
    iget-object v0, p0, LI/C0;->j:LM0/q;

    .line 160
    .line 161
    invoke-virtual {v0}, LM0/q;->size()I

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    move v4, v3

    .line 166
    :goto_3
    if-ge v4, v1, :cond_8

    .line 167
    .line 168
    invoke-virtual {v0, v4}, LM0/q;->get(I)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    check-cast v5, LI/C0;

    .line 173
    .line 174
    iget-object v6, v5, LI/C0;->d:Lz0/C0;

    .line 175
    .line 176
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    iget-object v7, v5, LI/C0;->a:LI/b0;

    .line 181
    .line 182
    iget-object v8, v7, LI/b0;->b:Lz0/C0;

    .line 183
    .line 184
    invoke-virtual {v8}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v8

    .line 188
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    if-nez v6, :cond_6

    .line 193
    .line 194
    invoke-virtual {v5, p1, p2, p3}, LI/C0;->g(JZ)V

    .line 195
    .line 196
    .line 197
    :cond_6
    iget-object v5, v5, LI/C0;->d:Lz0/C0;

    .line 198
    .line 199
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    iget-object v6, v7, LI/b0;->b:Lz0/C0;

    .line 204
    .line 205
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v5

    .line 213
    if-nez v5, :cond_7

    .line 214
    .line 215
    move v2, v3

    .line 216
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 217
    .line 218
    goto :goto_3

    .line 219
    :cond_8
    if-eqz v2, :cond_9

    .line 220
    .line 221
    invoke-virtual {p0}, LI/C0;->h()V

    .line 222
    .line 223
    .line 224
    :cond_9
    return-void
.end method

.method public final h()V
    .locals 4

    .line 1
    iget-object v0, p0, LI/C0;->g:Lz0/B0;

    .line 2
    .line 3
    const-wide/high16 v1, -0x8000000000000000L

    .line 4
    .line 5
    invoke-virtual {v0, v1, v2}, Lz0/r1;->r(J)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LI/C0;->a:LI/b0;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, LI/C0;->d:Lz0/C0;

    .line 13
    .line 14
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, LI/b0;->F(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v1, p0, LI/C0;->b:LI/C0;

    .line 22
    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, LI/C0;->f:Lz0/B0;

    .line 26
    .line 27
    const-wide/16 v2, 0x0

    .line 28
    .line 29
    invoke-virtual {v1, v2, v3}, Lz0/r1;->r(J)V

    .line 30
    .line 31
    .line 32
    :cond_1
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 33
    .line 34
    iget-object v0, v0, LI/Q0;->a:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Lz0/C0;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, LI/C0;->j:LM0/q;

    .line 42
    .line 43
    invoke-virtual {p0}, LM0/q;->size()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    const/4 v1, 0x0

    .line 48
    :goto_0
    if-ge v1, v0, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0, v1}, LM0/q;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, LI/C0;

    .line 55
    .line 56
    invoke-virtual {v2}, LI/C0;->h()V

    .line 57
    .line 58
    .line 59
    add-int/lit8 v1, v1, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    return-void
.end method

.method public final i(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget-object v0, p0, LI/C0;->g:Lz0/B0;

    .line 2
    .line 3
    const-wide/high16 v1, -0x8000000000000000L

    .line 4
    .line 5
    invoke-virtual {v0, v1, v2}, Lz0/r1;->r(J)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 9
    .line 10
    iget-object v1, p0, LI/C0;->a:LI/b0;

    .line 11
    .line 12
    iget-object v2, v1, LI/Q0;->a:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lz0/C0;

    .line 15
    .line 16
    invoke-virtual {v2, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, LI/C0;->f()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object v2, p0, LI/C0;->d:Lz0/C0;

    .line 24
    .line 25
    iget-object v3, v1, LI/b0;->b:Lz0/C0;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    :cond_0
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_1

    .line 58
    .line 59
    invoke-virtual {v1, p1}, LI/b0;->F(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    invoke-virtual {v2, p2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 66
    .line 67
    iget-object v1, p0, LI/C0;->k:Lz0/C0;

    .line 68
    .line 69
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    new-instance v0, LI/C0$c;

    .line 73
    .line 74
    invoke-direct {v0, p1, p2}, LI/C0$c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, LI/C0;->e:Lz0/C0;

    .line 78
    .line 79
    invoke-virtual {p1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    iget-object p1, p0, LI/C0;->j:LM0/q;

    .line 83
    .line 84
    invoke-virtual {p1}, LM0/q;->size()I

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    const/4 v0, 0x0

    .line 89
    move v1, v0

    .line 90
    :goto_0
    if-ge v1, p2, :cond_4

    .line 91
    .line 92
    invoke-virtual {p1, v1}, LM0/q;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    check-cast v2, LI/C0;

    .line 97
    .line 98
    const-string v3, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>"

    .line 99
    .line 100
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2}, LI/C0;->f()Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-eqz v3, :cond_3

    .line 108
    .line 109
    iget-object v3, v2, LI/C0;->a:LI/b0;

    .line 110
    .line 111
    iget-object v3, v3, LI/b0;->b:Lz0/C0;

    .line 112
    .line 113
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    iget-object v4, v2, LI/C0;->d:Lz0/C0;

    .line 118
    .line 119
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-virtual {v2, v3, v4}, LI/C0;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_4
    iget-object p0, p0, LI/C0;->i:LM0/q;

    .line 130
    .line 131
    invoke-virtual {p0}, LM0/q;->size()I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    :goto_1
    if-ge v0, p1, :cond_5

    .line 136
    .line 137
    invoke-virtual {p0, v0}, LM0/q;->get(I)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    check-cast p2, LI/C0$d;

    .line 142
    .line 143
    invoke-virtual {p2}, LI/C0$d;->e()V

    .line 144
    .line 145
    .line 146
    add-int/lit8 v0, v0, 0x1

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_5
    return-void
.end method

.method public final j(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI/C0;->d:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_2

    .line 12
    .line 13
    new-instance v1, LI/C0$c;

    .line 14
    .line 15
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-direct {v1, v2, p1}, LI/C0$c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, LI/C0;->e:Lz0/C0;

    .line 23
    .line 24
    invoke-virtual {v2, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, LI/C0;->a:LI/b0;

    .line 28
    .line 29
    iget-object v2, v1, LI/b0;->b:Lz0/C0;

    .line 30
    .line 31
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_0

    .line 44
    .line 45
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v1, v2}, LI/b0;->F(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    invoke-virtual {v0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, LI/C0;->g:Lz0/B0;

    .line 56
    .line 57
    invoke-virtual {p1}, Lz0/r1;->m()J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    const-wide/high16 v2, -0x8000000000000000L

    .line 62
    .line 63
    cmp-long p1, v0, v2

    .line 64
    .line 65
    if-eqz p1, :cond_1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 69
    .line 70
    iget-object v0, p0, LI/C0;->h:Lz0/C0;

    .line 71
    .line 72
    invoke-virtual {v0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :goto_0
    iget-object p0, p0, LI/C0;->i:LM0/q;

    .line 76
    .line 77
    invoke-virtual {p0}, LM0/q;->size()I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    const/4 v0, 0x0

    .line 82
    :goto_1
    if-ge v0, p1, :cond_2

    .line 83
    .line 84
    invoke-virtual {p0, v0}, LM0/q;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, LI/C0$d;

    .line 89
    .line 90
    iget-object v1, v1, LI/C0$d;->f:Lz0/z0;

    .line 91
    .line 92
    const/high16 v2, -0x40000000    # -2.0f

    .line 93
    .line 94
    invoke-virtual {v1, v2}, Lz0/p1;->o(F)V

    .line 95
    .line 96
    .line 97
    add-int/lit8 v0, v0, 0x1

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object p0, p0, LI/C0;->i:LM0/q;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "Transition animation values: "

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v2}, LM0/q;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    check-cast v3, LI/C0$d;

    .line 17
    .line 18
    new-instance v4, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v1, ", "

    .line 30
    .line 31
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    add-int/lit8 v2, v2, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-object v1
.end method
