.class public final synthetic Lb0/n1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:LV0/i0;

.field public final synthetic b:Lb0/U0;

.field public final synthetic c:LE1/L;

.field public final synthetic d:LE1/B;


# direct methods
.method public synthetic constructor <init>(LV0/i0;Lb0/U0;LE1/L;LE1/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/n1;->a:LV0/i0;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/n1;->b:Lb0/U0;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/n1;->c:LE1/L;

    .line 9
    .line 10
    iput-object p4, p0, Lb0/n1;->d:LE1/B;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, LO0/i;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const p3, -0x5097aed    # -6.4000205E35f

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p3}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    sget-object p3, Lp1/o0;->w:Lz0/E1;

    .line 17
    .line 18
    invoke-interface {p2, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    check-cast p3, Ljava/lang/Boolean;

    .line 23
    .line 24
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 25
    .line 26
    .line 27
    move-result p3

    .line 28
    invoke-interface {p2, p3}, Lz0/n;->c(Z)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 37
    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    if-ne v1, v2, :cond_1

    .line 41
    .line 42
    :cond_0
    new-instance v1, Ll0/D;

    .line 43
    .line 44
    invoke-direct {v1, p3}, Ll0/D;-><init>(Z)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p2, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    move-object v4, v1

    .line 51
    check-cast v4, Ll0/D;

    .line 52
    .line 53
    iget-object v8, p0, Lb0/n1;->a:LV0/i0;

    .line 54
    .line 55
    if-eqz v8, :cond_2

    .line 56
    .line 57
    iget-wide v0, v8, LV0/i0;->a:J

    .line 58
    .line 59
    const-wide/16 v5, 0x10

    .line 60
    .line 61
    cmp-long p3, v0, v5

    .line 62
    .line 63
    if-nez p3, :cond_2

    .line 64
    .line 65
    const/4 p3, 0x0

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    const/4 p3, 0x1

    .line 68
    :goto_0
    sget-object v0, Lp1/o0;->t:Lz0/E1;

    .line 69
    .line 70
    invoke-interface {p2, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Lp1/r1;

    .line 75
    .line 76
    invoke-interface {v0}, Lp1/r1;->b()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_7

    .line 81
    .line 82
    iget-object v7, p0, Lb0/n1;->b:Lb0/U0;

    .line 83
    .line 84
    invoke-virtual {v7}, Lb0/U0;->b()Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_7

    .line 89
    .line 90
    iget-object v6, p0, Lb0/n1;->c:LE1/L;

    .line 91
    .line 92
    iget-wide v0, v6, LE1/L;->b:J

    .line 93
    .line 94
    invoke-static {v0, v1}, Lz1/W;->d(J)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_7

    .line 99
    .line 100
    if-eqz p3, :cond_7

    .line 101
    .line 102
    const p3, -0x2a2b68da

    .line 103
    .line 104
    .line 105
    invoke-interface {p2, p3}, Lz0/n;->P(I)V

    .line 106
    .line 107
    .line 108
    new-instance p3, Lz1/W;

    .line 109
    .line 110
    iget-wide v0, v6, LE1/L;->b:J

    .line 111
    .line 112
    invoke-direct {p3, v0, v1}, Lz1/W;-><init>(J)V

    .line 113
    .line 114
    .line 115
    invoke-interface {p2, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    if-nez v0, :cond_3

    .line 124
    .line 125
    if-ne v1, v2, :cond_4

    .line 126
    .line 127
    :cond_3
    new-instance v1, Lb0/p1;

    .line 128
    .line 129
    const/4 v0, 0x0

    .line 130
    invoke-direct {v1, v4, v0}, Lb0/p1;-><init>(Ll0/D;Lkotlin/coroutines/Continuation;)V

    .line 131
    .line 132
    .line 133
    invoke-interface {p2, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_4
    check-cast v1, Loi/p;

    .line 137
    .line 138
    iget-object v0, v6, LE1/L;->a:Lz1/c;

    .line 139
    .line 140
    invoke-static {v0, p3, v1, p2}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 141
    .line 142
    .line 143
    invoke-interface {p2, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result p3

    .line 147
    iget-object v5, p0, Lb0/n1;->d:LE1/B;

    .line 148
    .line 149
    invoke-interface {p2, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    or-int/2addr p0, p3

    .line 154
    invoke-interface {p2, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result p3

    .line 158
    or-int/2addr p0, p3

    .line 159
    invoke-interface {p2, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result p3

    .line 163
    or-int/2addr p0, p3

    .line 164
    invoke-interface {p2, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result p3

    .line 168
    or-int/2addr p0, p3

    .line 169
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p3

    .line 173
    if-nez p0, :cond_5

    .line 174
    .line 175
    if-ne p3, v2, :cond_6

    .line 176
    .line 177
    :cond_5
    new-instance v3, Lb0/o1;

    .line 178
    .line 179
    invoke-direct/range {v3 .. v8}, Lb0/o1;-><init>(Ll0/D;LE1/B;LE1/L;Lb0/U0;LV0/i0;)V

    .line 180
    .line 181
    .line 182
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    move-object p3, v3

    .line 186
    :cond_6
    check-cast p3, Loi/l;

    .line 187
    .line 188
    invoke-static {p1, p3}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-interface {p2}, Lz0/n;->J()V

    .line 193
    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_7
    const p0, -0x2a0caad9

    .line 197
    .line 198
    .line 199
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 200
    .line 201
    .line 202
    invoke-interface {p2}, Lz0/n;->J()V

    .line 203
    .line 204
    .line 205
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 206
    .line 207
    :goto_1
    invoke-interface {p2}, Lz0/n;->J()V

    .line 208
    .line 209
    .line 210
    return-object p0
.end method
