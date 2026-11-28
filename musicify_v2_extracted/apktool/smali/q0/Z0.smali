.class public final synthetic Lq0/Z0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LV0/f0;

.field public final synthetic c:J

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:LQ/k;

.field public final synthetic g:Z

.field public final synthetic h:Loi/a;

.field public final synthetic j:LH0/h;


# direct methods
.method public synthetic constructor <init>(LO0/i;LV0/f0;JFFLQ/k;ZLoi/a;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/Z0;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/Z0;->b:LV0/f0;

    .line 7
    .line 8
    iput-wide p3, p0, Lq0/Z0;->c:J

    .line 9
    .line 10
    iput p5, p0, Lq0/Z0;->d:F

    .line 11
    .line 12
    iput p6, p0, Lq0/Z0;->e:F

    .line 13
    .line 14
    iput-object p7, p0, Lq0/Z0;->f:LQ/k;

    .line 15
    .line 16
    iput-boolean p8, p0, Lq0/Z0;->g:Z

    .line 17
    .line 18
    iput-object p9, p0, Lq0/Z0;->h:Loi/a;

    .line 19
    .line 20
    iput-object p10, p0, Lq0/Z0;->j:LH0/h;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 v0, p2, 0x3

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x1

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    move v0, v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v2

    .line 19
    :goto_0
    and-int/2addr p2, v3

    .line 20
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-eqz p2, :cond_5

    .line 25
    .line 26
    sget-object p2, Lq0/d0;->a:Lz0/E1;

    .line 27
    .line 28
    sget-object p2, Lq0/h0;->a:Lq0/h0;

    .line 29
    .line 30
    iget-object v0, p0, Lq0/Z0;->a:LO0/i;

    .line 31
    .line 32
    invoke-interface {v0, p2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    sget-object v0, Lq0/Q;->a:Lz0/E1;

    .line 37
    .line 38
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lq0/P;

    .line 43
    .line 44
    iget-wide v4, p0, Lq0/Z0;->c:J

    .line 45
    .line 46
    iget v1, p0, Lq0/Z0;->d:F

    .line 47
    .line 48
    invoke-static {v4, v5, v0, v1, p1}, Lq0/c1;->d(JLq0/P;FLz0/n;)J

    .line 49
    .line 50
    .line 51
    move-result-wide v0

    .line 52
    iget-object v4, p0, Lq0/Z0;->b:LV0/f0;

    .line 53
    .line 54
    iget v5, p0, Lq0/Z0;->e:F

    .line 55
    .line 56
    invoke-static {v5, v0, v1, p2, v4}, Lq0/c1;->c(FJLO0/i;LV0/f0;)LO0/i;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    invoke-static {}, Lq0/q0;->a()Lq0/r0;

    .line 61
    .line 62
    .line 63
    move-result-object v8

    .line 64
    const/4 v10, 0x0

    .line 65
    iget-object v11, p0, Lq0/Z0;->h:Loi/a;

    .line 66
    .line 67
    iget-object v7, p0, Lq0/Z0;->f:LQ/k;

    .line 68
    .line 69
    iget-boolean v9, p0, Lq0/Z0;->g:Z

    .line 70
    .line 71
    const/16 v12, 0x18

    .line 72
    .line 73
    invoke-static/range {v6 .. v12}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 78
    .line 79
    invoke-static {v0, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-interface {p1}, Lz0/n;->K()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 96
    .line 97
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 101
    .line 102
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    if-eqz v5, :cond_4

    .line 107
    .line 108
    invoke-interface {p1}, Lz0/n;->G()V

    .line 109
    .line 110
    .line 111
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-eqz v5, :cond_1

    .line 116
    .line 117
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_1
    invoke-interface {p1}, Lz0/n;->r()V

    .line 122
    .line 123
    .line 124
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 125
    .line 126
    invoke-static {v0, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 127
    .line 128
    .line 129
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 130
    .line 131
    invoke-static {v3, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 132
    .line 133
    .line 134
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 135
    .line 136
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    if-nez v3, :cond_2

    .line 141
    .line 142
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-nez v3, :cond_3

    .line 155
    .line 156
    :cond_2
    invoke-static {v1, p1, v1, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 157
    .line 158
    .line 159
    :cond_3
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 160
    .line 161
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 162
    .line 163
    .line 164
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    iget-object p0, p0, Lq0/Z0;->j:LH0/h;

    .line 169
    .line 170
    invoke-virtual {p0, p1, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    invoke-interface {p1}, Lz0/n;->u()V

    .line 174
    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 178
    .line 179
    .line 180
    const/4 p0, 0x0

    .line 181
    throw p0

    .line 182
    :cond_5
    invoke-interface {p1}, Lz0/n;->I()V

    .line 183
    .line 184
    .line 185
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 186
    .line 187
    return-object p0
.end method
