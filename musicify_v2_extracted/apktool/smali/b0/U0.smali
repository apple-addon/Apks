.class public final Lb0/U0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final A:Lz0/C0;

.field public final B:Lz0/C0;

.field public a:Lb0/k1;

.field public final b:Lz0/Q0;

.field public final c:Lp1/a1;

.field public final d:LE1/l;

.field public e:LE1/X;

.field public final f:Lz0/C0;

.field public final g:Lz0/C0;

.field public h:Lm1/A;

.field public final i:Lz0/C0;

.field public j:Lz1/c;

.field public final k:Lz0/C0;

.field public final l:Lz0/C0;

.field public final m:Lz0/C0;

.field public final n:Lz0/C0;

.field public final o:Lz0/C0;

.field public p:Z

.field public final q:Lz0/C0;

.field public final r:Lb0/Q0;

.field public final s:Lz0/C0;

.field public final t:Lz0/C0;

.field public u:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LE1/L;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final v:LU5/V;

.field public final w:LBa/a0;

.field public final x:LCk/H;

.field public final y:LV0/i;

.field public z:J


# direct methods
.method public constructor <init>(Lb0/k1;Lz0/Q0;Lp1/a1;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/U0;->a:Lb0/k1;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/U0;->b:Lz0/Q0;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/U0;->c:Lp1/a1;

    .line 9
    .line 10
    new-instance p1, LE1/l;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance p2, LE1/L;

    .line 16
    .line 17
    sget-object v0, Lz1/e;->a:Lz1/c;

    .line 18
    .line 19
    sget-wide v1, Lz1/W;->b:J

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-direct {p2, v0, v1, v2, v3}, LE1/L;-><init>(Lz1/c;JLz1/W;)V

    .line 23
    .line 24
    .line 25
    iput-object p2, p1, LE1/l;->a:LE1/L;

    .line 26
    .line 27
    new-instance v4, LE1/m;

    .line 28
    .line 29
    iget-wide v5, p2, LE1/L;->b:J

    .line 30
    .line 31
    invoke-direct {v4, v0, v5, v6}, LE1/m;-><init>(Lz1/c;J)V

    .line 32
    .line 33
    .line 34
    iput-object v4, p1, LE1/l;->b:LE1/m;

    .line 35
    .line 36
    iput-object p1, p0, Lb0/U0;->d:LE1/l;

    .line 37
    .line 38
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    iput-object p2, p0, Lb0/U0;->f:Lz0/C0;

    .line 45
    .line 46
    const/4 p2, 0x0

    .line 47
    int-to-float p2, p2

    .line 48
    new-instance v0, LO1/f;

    .line 49
    .line 50
    invoke-direct {v0, p2}, LO1/f;-><init>(F)V

    .line 51
    .line 52
    .line 53
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    iput-object p2, p0, Lb0/U0;->g:Lz0/C0;

    .line 58
    .line 59
    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    iput-object p2, p0, Lb0/U0;->i:Lz0/C0;

    .line 64
    .line 65
    sget-object p2, Lb0/G0;->None:Lb0/G0;

    .line 66
    .line 67
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    iput-object p2, p0, Lb0/U0;->k:Lz0/C0;

    .line 72
    .line 73
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    iput-object p2, p0, Lb0/U0;->l:Lz0/C0;

    .line 78
    .line 79
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    iput-object p2, p0, Lb0/U0;->m:Lz0/C0;

    .line 84
    .line 85
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    iput-object p2, p0, Lb0/U0;->n:Lz0/C0;

    .line 90
    .line 91
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    iput-object p2, p0, Lb0/U0;->o:Lz0/C0;

    .line 96
    .line 97
    const/4 p2, 0x1

    .line 98
    iput-boolean p2, p0, Lb0/U0;->p:Z

    .line 99
    .line 100
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 101
    .line 102
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    iput-object p2, p0, Lb0/U0;->q:Lz0/C0;

    .line 107
    .line 108
    new-instance p2, Lb0/Q0;

    .line 109
    .line 110
    invoke-direct {p2, p3}, Lb0/Q0;-><init>(Lp1/a1;)V

    .line 111
    .line 112
    .line 113
    iput-object p2, p0, Lb0/U0;->r:Lb0/Q0;

    .line 114
    .line 115
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    iput-object p2, p0, Lb0/U0;->s:Lz0/C0;

    .line 120
    .line 121
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    iput-object p1, p0, Lb0/U0;->t:Lz0/C0;

    .line 126
    .line 127
    new-instance p1, LS/z1;

    .line 128
    .line 129
    const/4 p2, 0x3

    .line 130
    invoke-direct {p1, p2}, LS/z1;-><init>(I)V

    .line 131
    .line 132
    .line 133
    iput-object p1, p0, Lb0/U0;->u:Loi/l;

    .line 134
    .line 135
    new-instance p1, LU5/V;

    .line 136
    .line 137
    const/4 p2, 0x2

    .line 138
    invoke-direct {p1, p0, p2}, LU5/V;-><init>(Ljava/lang/Object;I)V

    .line 139
    .line 140
    .line 141
    iput-object p1, p0, Lb0/U0;->v:LU5/V;

    .line 142
    .line 143
    new-instance p1, LBa/a0;

    .line 144
    .line 145
    invoke-direct {p1, p0, p2}, LBa/a0;-><init>(Ljava/lang/Object;I)V

    .line 146
    .line 147
    .line 148
    iput-object p1, p0, Lb0/U0;->w:LBa/a0;

    .line 149
    .line 150
    new-instance p1, LCk/H;

    .line 151
    .line 152
    invoke-direct {p1, p0, p2}, LCk/H;-><init>(Ljava/lang/Object;I)V

    .line 153
    .line 154
    .line 155
    iput-object p1, p0, Lb0/U0;->x:LCk/H;

    .line 156
    .line 157
    invoke-static {}, LV0/j;->a()LV0/i;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    iput-object p1, p0, Lb0/U0;->y:LV0/i;

    .line 162
    .line 163
    sget-wide p1, LV0/y;->i:J

    .line 164
    .line 165
    iput-wide p1, p0, Lb0/U0;->z:J

    .line 166
    .line 167
    new-instance p1, Lz1/W;

    .line 168
    .line 169
    invoke-direct {p1, v1, v2}, Lz1/W;-><init>(J)V

    .line 170
    .line 171
    .line 172
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    iput-object p1, p0, Lb0/U0;->A:Lz0/C0;

    .line 177
    .line 178
    new-instance p1, Lz1/W;

    .line 179
    .line 180
    invoke-direct {p1, v1, v2}, Lz1/W;-><init>(J)V

    .line 181
    .line 182
    .line 183
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    iput-object p1, p0, Lb0/U0;->B:Lz0/C0;

    .line 188
    .line 189
    return-void
.end method


# virtual methods
.method public final a()Lb0/G0;
    .locals 0

    .line 1
    iget-object p0, p0, Lb0/U0;->k:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lb0/G0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lb0/U0;->f:Lz0/C0;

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

.method public final c()Lm1/A;
    .locals 1

    .line 1
    iget-object p0, p0, Lb0/U0;->h:Lm1/A;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lm1/A;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final d()Lb0/O1;
    .locals 0

    .line 1
    iget-object p0, p0, Lb0/U0;->i:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lb0/O1;

    .line 8
    .line 9
    return-object p0
.end method

.method public final e(J)V
    .locals 1

    .line 1
    new-instance v0, Lz1/W;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lz1/W;-><init>(J)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lb0/U0;->B:Lz0/C0;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final f(J)V
    .locals 1

    .line 1
    new-instance v0, Lz1/W;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lz1/W;-><init>(J)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lb0/U0;->A:Lz0/C0;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
