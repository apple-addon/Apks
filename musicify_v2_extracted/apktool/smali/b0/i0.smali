.class public final synthetic Lb0/i0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lb0/U0;

.field public final synthetic b:Z

.field public final synthetic c:Lp1/r1;

.field public final synthetic d:Lp0/p0;

.field public final synthetic e:LE1/L;

.field public final synthetic f:LE1/B;


# direct methods
.method public synthetic constructor <init>(Lb0/U0;ZLp1/r1;Lp0/p0;LE1/L;LE1/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/i0;->a:Lb0/U0;

    .line 5
    .line 6
    iput-boolean p2, p0, Lb0/i0;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lb0/i0;->c:Lp1/r1;

    .line 9
    .line 10
    iput-object p4, p0, Lb0/i0;->d:Lp0/p0;

    .line 11
    .line 12
    iput-object p5, p0, Lb0/i0;->e:LE1/L;

    .line 13
    .line 14
    iput-object p6, p0, Lb0/i0;->f:LE1/B;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Lm1/A;

    .line 2
    .line 3
    iget-object v0, p0, Lb0/i0;->a:Lb0/U0;

    .line 4
    .line 5
    iput-object p1, v0, Lb0/U0;->h:Lm1/A;

    .line 6
    .line 7
    invoke-virtual {v0}, Lb0/U0;->d()Lb0/O1;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iput-object p1, v1, Lb0/O1;->b:Lm1/A;

    .line 14
    .line 15
    :cond_0
    iget-boolean p1, p0, Lb0/i0;->b:Z

    .line 16
    .line 17
    if-eqz p1, :cond_5

    .line 18
    .line 19
    invoke-virtual {v0}, Lb0/U0;->a()Lb0/G0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object v1, Lb0/G0;->Selection:Lb0/G0;

    .line 24
    .line 25
    iget-object v2, p0, Lb0/i0;->d:Lp0/p0;

    .line 26
    .line 27
    iget-object v3, v0, Lb0/U0;->o:Lz0/C0;

    .line 28
    .line 29
    iget-object v5, p0, Lb0/i0;->e:LE1/L;

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    const/4 v6, 0x1

    .line 33
    if-ne p1, v1, :cond_2

    .line 34
    .line 35
    iget-object p1, v0, Lb0/U0;->l:Lz0/C0;

    .line 36
    .line 37
    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    iget-object p1, p0, Lb0/i0;->c:Lp1/r1;

    .line 50
    .line 51
    invoke-interface {p1}, Lp1/r1;->b()Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    invoke-virtual {v2}, Lp0/p0;->r()V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    invoke-virtual {v2}, Lp0/p0;->o()V

    .line 62
    .line 63
    .line 64
    :goto_0
    invoke-static {v2, v6}, Lp0/y0;->a(Lp0/p0;Z)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iget-object v1, v0, Lb0/U0;->m:Lz0/C0;

    .line 73
    .line 74
    invoke-virtual {v1, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v2, v4}, Lp0/y0;->a(Lp0/p0;Z)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iget-object v1, v0, Lb0/U0;->n:Lz0/C0;

    .line 86
    .line 87
    invoke-virtual {v1, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-wide v1, v5, LE1/L;->b:J

    .line 91
    .line 92
    invoke-static {v1, v2}, Lz1/W;->d(J)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {v3, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_2
    invoke-virtual {v0}, Lb0/U0;->a()Lb0/G0;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    sget-object v1, Lb0/G0;->Cursor:Lb0/G0;

    .line 109
    .line 110
    if-ne p1, v1, :cond_3

    .line 111
    .line 112
    invoke-static {v2, v6}, Lp0/y0;->a(Lp0/p0;Z)Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {v3, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_3
    :goto_1
    iget-object v6, p0, Lb0/i0;->f:LE1/B;

    .line 124
    .line 125
    invoke-static {v0, v5, v6}, Lb0/B0;->f(Lb0/U0;LE1/L;LE1/B;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0}, Lb0/U0;->d()Lb0/O1;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    if-eqz p0, :cond_5

    .line 133
    .line 134
    iget-object p1, v0, Lb0/U0;->e:LE1/X;

    .line 135
    .line 136
    if-eqz p1, :cond_5

    .line 137
    .line 138
    invoke-virtual {v0}, Lb0/U0;->b()Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_5

    .line 143
    .line 144
    iget-object v0, p0, Lb0/O1;->b:Lm1/A;

    .line 145
    .line 146
    if-eqz v0, :cond_5

    .line 147
    .line 148
    invoke-interface {v0}, Lm1/A;->b()Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-nez v1, :cond_4

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_4
    iget-object v1, p0, Lb0/O1;->c:Lm1/A;

    .line 156
    .line 157
    if-eqz v1, :cond_5

    .line 158
    .line 159
    new-instance v8, Lb0/s1;

    .line 160
    .line 161
    const/4 v2, 0x0

    .line 162
    invoke-direct {v8, v0, v2}, Lb0/s1;-><init>(Ljava/lang/Object;I)V

    .line 163
    .line 164
    .line 165
    invoke-static {v0}, Lp0/Y;->b(Lm1/A;)LU0/d;

    .line 166
    .line 167
    .line 168
    move-result-object v9

    .line 169
    invoke-interface {v0, v1, v4}, Lm1/A;->N(Lm1/A;Z)LU0/d;

    .line 170
    .line 171
    .line 172
    move-result-object v10

    .line 173
    iget-object v0, p1, LE1/X;->a:LE1/N;

    .line 174
    .line 175
    iget-object v0, v0, LE1/N;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 176
    .line 177
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    check-cast v0, LE1/X;

    .line 182
    .line 183
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-eqz v0, :cond_5

    .line 188
    .line 189
    iget-object v7, p0, Lb0/O1;->a:Lz1/Q;

    .line 190
    .line 191
    iget-object v4, p1, LE1/X;->b:LE1/E;

    .line 192
    .line 193
    invoke-interface/range {v4 .. v10}, LE1/E;->b(LE1/L;LE1/B;Lz1/Q;Lb0/s1;LU0/d;LU0/d;)V

    .line 194
    .line 195
    .line 196
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 197
    .line 198
    return-object p0
.end method
