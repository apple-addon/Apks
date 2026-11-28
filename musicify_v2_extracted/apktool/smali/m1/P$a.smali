.class public final Lm1/P$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/N0;
.implements Lm1/d0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm1/P;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lm1/P$c;

.field public final synthetic b:Lm1/P;


# direct methods
.method public constructor <init>(Lm1/P;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm1/P$a;->b:Lm1/P;

    .line 5
    .line 6
    iget-object p1, p1, Lm1/P;->h:Lm1/P$c;

    .line 7
    .line 8
    iput-object p1, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final A1(F)F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    invoke-virtual {p0}, Lm1/P$c;->getDensity()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    mul-float/2addr p0, p1

    .line 8
    return p0
.end method

.method public final B(F)J
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->B(F)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final C(J)J
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->C(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final G0(IILjava/util/Map;Loi/l;)Lm1/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/Map<",
            "Lm1/a;",
            "Ljava/lang/Integer;",
            ">;",
            "Loi/l<",
            "-",
            "Lm1/y0$a;",
            "Lkotlin/Unit;",
            ">;)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    const/4 v4, 0x0

    .line 2
    iget-object v0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 3
    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v5, p4

    .line 8
    invoke-virtual/range {v0 .. v5}, Lm1/P$c;->e2(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;Loi/l;)Lm1/b0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final H0(J)F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->H0(J)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final K(J)F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->K(J)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final S(Ljava/lang/Object;Loi/p;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/util/List<",
            "Lm1/Z;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lm1/P$a;->b:Lm1/P;

    .line 2
    .line 3
    iget-object v0, p0, Lm1/P;->g:LF/K;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lo1/E;

    .line 10
    .line 11
    iget-object v1, p0, Lm1/P;->a:Lo1/E;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Lo1/E;->B()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, LB0/c$a;

    .line 20
    .line 21
    iget-object v2, v2, LB0/c$a;->a:LB0/c;

    .line 22
    .line 23
    invoke-virtual {v2, v0}, LB0/c;->r(Ljava/lang/Object;)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iget v3, p0, Lm1/P;->d:I

    .line 28
    .line 29
    if-ge v2, v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lo1/E;->z()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    iget-object v0, p0, Lm1/P;->y:LB0/c;

    .line 37
    .line 38
    iget v2, v0, LB0/c;->c:I

    .line 39
    .line 40
    iget v3, p0, Lm1/P;->e:I

    .line 41
    .line 42
    if-lt v2, v3, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const-string v2, "Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list."

    .line 46
    .line 47
    invoke-static {v2}, Ll1/a;->a(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    iget-object v2, p0, Lm1/P;->g:LF/K;

    .line 51
    .line 52
    invoke-virtual {v2, p1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Lo1/E;

    .line 57
    .line 58
    iget v4, v0, LB0/c;->c:I

    .line 59
    .line 60
    iget v5, p0, Lm1/P;->e:I

    .line 61
    .line 62
    if-ne v4, v5, :cond_2

    .line 63
    .line 64
    invoke-virtual {v0, p1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    iget-object v0, v0, LB0/c;->a:[Ljava/lang/Object;

    .line 69
    .line 70
    aget-object v4, v0, v5

    .line 71
    .line 72
    aput-object p1, v0, v5

    .line 73
    .line 74
    :goto_1
    iget v0, p0, Lm1/P;->e:I

    .line 75
    .line 76
    const/4 v4, 0x1

    .line 77
    add-int/2addr v0, v4

    .line 78
    iput v0, p0, Lm1/P;->e:I

    .line 79
    .line 80
    iget-object v0, p0, Lm1/P;->k:LF/K;

    .line 81
    .line 82
    invoke-virtual {v0, p1}, LF/V;->a(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    const/4 v6, 0x0

    .line 87
    iget-object v7, p0, Lm1/P;->x:LF/K;

    .line 88
    .line 89
    if-nez v5, :cond_3

    .line 90
    .line 91
    if-nez v3, :cond_3

    .line 92
    .line 93
    invoke-virtual {p0, p1, p2, v6}, Lm1/P;->l(Ljava/lang/Object;Loi/p;Z)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, p1}, Lm1/P;->f(Ljava/lang/Object;)Lm1/M0$b;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-virtual {v7, p1, p0}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_3
    if-nez v5, :cond_4

    .line 105
    .line 106
    if-eqz v3, :cond_4

    .line 107
    .line 108
    invoke-virtual {v1}, Lo1/E;->B()Ljava/util/List;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    check-cast v5, LB0/c$a;

    .line 113
    .line 114
    iget-object v5, v5, LB0/c$a;->a:LB0/c;

    .line 115
    .line 116
    invoke-virtual {v5, v3}, LB0/c;->r(Ljava/lang/Object;)I

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    invoke-virtual {v1}, Lo1/E;->B()Ljava/util/List;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    check-cast v8, LB0/c$a;

    .line 125
    .line 126
    iget-object v8, v8, LB0/c$a;->a:LB0/c;

    .line 127
    .line 128
    iget v8, v8, LB0/c;->c:I

    .line 129
    .line 130
    invoke-virtual {p0, v5, v8}, Lm1/P;->k(II)V

    .line 131
    .line 132
    .line 133
    iget v5, p0, Lm1/P;->L:I

    .line 134
    .line 135
    add-int/2addr v5, v4

    .line 136
    iput v5, p0, Lm1/P;->L:I

    .line 137
    .line 138
    invoke-virtual {v2, p1}, LF/K;->k(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, p1, v3}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, p1}, Lm1/P;->f(Ljava/lang/Object;)Lm1/M0$b;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-virtual {v7, p1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1}, Lo1/E;->b()Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    if-eqz v1, :cond_4

    .line 156
    .line 157
    invoke-virtual {p0}, Lm1/P;->i()V

    .line 158
    .line 159
    .line 160
    :cond_4
    invoke-virtual {v0, p1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    check-cast v1, Lo1/E;

    .line 165
    .line 166
    if-eqz v1, :cond_5

    .line 167
    .line 168
    iget-object v2, p0, Lm1/P;->f:LF/K;

    .line 169
    .line 170
    invoke-virtual {v2, v1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    check-cast v2, Lm1/P$b;

    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_5
    const/4 v2, 0x0

    .line 178
    :goto_2
    if-eqz v2, :cond_6

    .line 179
    .line 180
    iget-boolean v2, v2, Lm1/P$b;->d:Z

    .line 181
    .line 182
    if-ne v2, v4, :cond_6

    .line 183
    .line 184
    invoke-virtual {p0, v1, p1, v6, p2}, Lm1/P;->n(Lo1/E;Ljava/lang/Object;ZLoi/p;)V

    .line 185
    .line 186
    .line 187
    :cond_6
    :goto_3
    invoke-virtual {v0, p1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    check-cast p0, Lo1/E;

    .line 192
    .line 193
    if-eqz p0, :cond_8

    .line 194
    .line 195
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 196
    .line 197
    iget-object p0, p0, Lo1/J;->p:Lo1/T;

    .line 198
    .line 199
    invoke-virtual {p0}, Lo1/T;->c0()Ljava/util/List;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    :goto_4
    if-ge v6, p1, :cond_7

    .line 208
    .line 209
    move-object p2, p0

    .line 210
    check-cast p2, LB0/c$a;

    .line 211
    .line 212
    invoke-virtual {p2, v6}, LB0/c$a;->get(I)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object p2

    .line 216
    check-cast p2, Lo1/T;

    .line 217
    .line 218
    iget-object p2, p2, Lo1/T;->f:Lo1/J;

    .line 219
    .line 220
    iput-boolean v4, p2, Lo1/J;->b:Z

    .line 221
    .line 222
    add-int/lit8 v6, v6, 0x1

    .line 223
    .line 224
    goto :goto_4

    .line 225
    :cond_7
    return-object p0

    .line 226
    :cond_8
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 227
    .line 228
    return-object p0
.end method

.method public final U(F)J
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->U(F)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final U1(J)J
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->U1(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final e2(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;Loi/l;)Lm1/b0;
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p5}, Lm1/P$c;->e2(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;Loi/l;)Lm1/b0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getDensity()F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    iget p0, p0, Lm1/P$c;->b:F

    .line 4
    .line 5
    return p0
.end method

.method public final getLayoutDirection()LO1/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    iget-object p0, p0, Lm1/P$c;->a:LO1/n;

    .line 4
    .line 5
    return-object p0
.end method

.method public final k0()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    invoke-virtual {p0}, Lm1/P$c;->k0()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final q1(I)F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->q1(I)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final r1(F)F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    invoke-virtual {p0}, Lm1/P$c;->getDensity()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    div-float/2addr p1, p0

    .line 8
    return p1
.end method

.method public final x0(F)I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->x0(F)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final y1()F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/P$a;->a:Lm1/P$c;

    .line 2
    .line 3
    iget p0, p0, Lm1/P$c;->c:F

    .line 4
    .line 5
    return p0
.end method
