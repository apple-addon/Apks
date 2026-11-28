.class public final synthetic Lq0/X0;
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

.field public final synthetic f:LH0/h;


# direct methods
.method public synthetic constructor <init>(LO0/i;LV0/f0;JFFLH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/X0;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/X0;->b:LV0/f0;

    .line 7
    .line 8
    iput-wide p3, p0, Lq0/X0;->c:J

    .line 9
    .line 10
    iput p5, p0, Lq0/X0;->d:F

    .line 11
    .line 12
    iput p6, p0, Lq0/X0;->e:F

    .line 13
    .line 14
    iput-object p7, p0, Lq0/X0;->f:LH0/h;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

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
    if-eqz p2, :cond_7

    .line 25
    .line 26
    sget-object p2, Lq0/Q;->a:Lz0/E1;

    .line 27
    .line 28
    invoke-interface {p1, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Lq0/P;

    .line 33
    .line 34
    iget-wide v0, p0, Lq0/X0;->c:J

    .line 35
    .line 36
    iget v4, p0, Lq0/X0;->d:F

    .line 37
    .line 38
    invoke-static {v0, v1, p2, v4, p1}, Lq0/c1;->d(JLq0/P;FLz0/n;)J

    .line 39
    .line 40
    .line 41
    move-result-wide v0

    .line 42
    iget-object p2, p0, Lq0/X0;->b:LV0/f0;

    .line 43
    .line 44
    iget v4, p0, Lq0/X0;->e:F

    .line 45
    .line 46
    iget-object v5, p0, Lq0/X0;->a:LO0/i;

    .line 47
    .line 48
    invoke-static {v4, v0, v1, v5, p2}, Lq0/c1;->c(FJLO0/i;LV0/f0;)LO0/i;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 57
    .line 58
    if-ne v0, v1, :cond_1

    .line 59
    .line 60
    new-instance v0, LO/d;

    .line 61
    .line 62
    const/16 v4, 0x8

    .line 63
    .line 64
    invoke-direct {v0, v4}, LO/d;-><init>(I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    check-cast v0, Loi/l;

    .line 71
    .line 72
    invoke-static {p2, v2, v0}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    if-ne v4, v1, :cond_2

    .line 83
    .line 84
    sget-object v4, Lq0/b1;->a:Lq0/b1;

    .line 85
    .line 86
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :cond_2
    check-cast v4, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 90
    .line 91
    invoke-static {p2, v0, v4}, Li1/M;->b(LO0/i;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LO0/i;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 96
    .line 97
    invoke-static {v0, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-interface {p1}, Lz0/n;->K()I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 114
    .line 115
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 119
    .line 120
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    if-eqz v5, :cond_6

    .line 125
    .line 126
    invoke-interface {p1}, Lz0/n;->G()V

    .line 127
    .line 128
    .line 129
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    if-eqz v5, :cond_3

    .line 134
    .line 135
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_3
    invoke-interface {p1}, Lz0/n;->r()V

    .line 140
    .line 141
    .line 142
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 143
    .line 144
    invoke-static {v0, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 145
    .line 146
    .line 147
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 148
    .line 149
    invoke-static {v3, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 150
    .line 151
    .line 152
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 153
    .line 154
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    if-nez v3, :cond_4

    .line 159
    .line 160
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    if-nez v3, :cond_5

    .line 173
    .line 174
    :cond_4
    invoke-static {v1, p1, v1, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 175
    .line 176
    .line 177
    :cond_5
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 178
    .line 179
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 180
    .line 181
    .line 182
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    iget-object p0, p0, Lq0/X0;->f:LH0/h;

    .line 187
    .line 188
    invoke-virtual {p0, p1, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    invoke-interface {p1}, Lz0/n;->u()V

    .line 192
    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 196
    .line 197
    .line 198
    const/4 p0, 0x0

    .line 199
    throw p0

    .line 200
    :cond_7
    invoke-interface {p1}, Lz0/n;->I()V

    .line 201
    .line 202
    .line 203
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 204
    .line 205
    return-object p0
.end method
