.class public final synthetic Lb0/L1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Lz1/X;


# direct methods
.method public synthetic constructor <init>(Lz1/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/L1;->a:Lz1/X;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    const p1, 0x5e56a525

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Lp1/o0;->h:Lz0/E1;

    .line 17
    .line 18
    invoke-interface {p2, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, LO1/c;

    .line 23
    .line 24
    sget-object p3, Lp1/o0;->k:Lz0/E1;

    .line 25
    .line 26
    invoke-interface {p2, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    check-cast p3, LD1/f$a;

    .line 31
    .line 32
    sget-object v0, Lp1/o0;->n:Lz0/E1;

    .line 33
    .line 34
    invoke-interface {p2, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, LO1/n;

    .line 39
    .line 40
    iget-object p0, p0, Lb0/L1;->a:Lz1/X;

    .line 41
    .line 42
    invoke-interface {p2, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    invoke-interface {p2, v2}, Lz0/n;->e(I)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    or-int/2addr v1, v2

    .line 55
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 60
    .line 61
    if-nez v1, :cond_0

    .line 62
    .line 63
    if-ne v2, v3, :cond_1

    .line 64
    .line 65
    :cond_0
    invoke-static {p0, v0}, Lz1/Y;->a(Lz1/X;LO1/n;)Lz1/X;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-interface {p2, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    :cond_1
    check-cast v2, Lz1/X;

    .line 73
    .line 74
    invoke-interface {p2, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    invoke-interface {p2, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    or-int/2addr v1, v4

    .line 83
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    if-nez v1, :cond_2

    .line 88
    .line 89
    if-ne v4, v3, :cond_6

    .line 90
    .line 91
    :cond_2
    iget-object v1, v2, Lz1/X;->a:Lz1/L;

    .line 92
    .line 93
    iget-object v4, v1, Lz1/L;->f:LD1/f;

    .line 94
    .line 95
    iget-object v5, v1, Lz1/L;->c:LD1/p;

    .line 96
    .line 97
    if-nez v5, :cond_3

    .line 98
    .line 99
    sget-object v5, LD1/p;->d:LD1/p;

    .line 100
    .line 101
    :cond_3
    iget-object v6, v1, Lz1/L;->d:LD1/n;

    .line 102
    .line 103
    if-eqz v6, :cond_4

    .line 104
    .line 105
    iget v6, v6, LD1/n;->a:I

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_4
    const/4 v6, 0x0

    .line 109
    :goto_0
    iget-object v1, v1, Lz1/L;->e:LD1/o;

    .line 110
    .line 111
    if-eqz v1, :cond_5

    .line 112
    .line 113
    iget v1, v1, LD1/o;->a:I

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_5
    const v1, 0xffff

    .line 117
    .line 118
    .line 119
    :goto_1
    invoke-interface {p3, v4, v5, v6, v1}, LD1/f$a;->a(LD1/f;LD1/p;II)LD1/A;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-interface {p2, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    :cond_6
    check-cast v4, Lz0/D1;

    .line 127
    .line 128
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    if-ne v1, v3, :cond_7

    .line 133
    .line 134
    new-instance v1, Lb0/K1;

    .line 135
    .line 136
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 141
    .line 142
    .line 143
    iput-object v0, v1, Lb0/K1;->a:LO1/n;

    .line 144
    .line 145
    iput-object p1, v1, Lb0/K1;->b:LO1/c;

    .line 146
    .line 147
    iput-object p3, v1, Lb0/K1;->c:LD1/f$a;

    .line 148
    .line 149
    iput-object p0, v1, Lb0/K1;->d:Lz1/X;

    .line 150
    .line 151
    iput-object v5, v1, Lb0/K1;->e:Ljava/lang/Object;

    .line 152
    .line 153
    invoke-static {p0, p1, p3}, Lb0/u1;->b(Lz1/X;LO1/c;LD1/f$a;)J

    .line 154
    .line 155
    .line 156
    move-result-wide v5

    .line 157
    iput-wide v5, v1, Lb0/K1;->f:J

    .line 158
    .line 159
    invoke-interface {p2, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    :cond_7
    check-cast v1, Lb0/K1;

    .line 163
    .line 164
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    iget-object v4, v1, Lb0/K1;->a:LO1/n;

    .line 169
    .line 170
    if-ne v0, v4, :cond_8

    .line 171
    .line 172
    iget-object v4, v1, Lb0/K1;->b:LO1/c;

    .line 173
    .line 174
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v4

    .line 178
    if-eqz v4, :cond_8

    .line 179
    .line 180
    iget-object v4, v1, Lb0/K1;->c:LD1/f$a;

    .line 181
    .line 182
    invoke-static {p3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    if-eqz v4, :cond_8

    .line 187
    .line 188
    iget-object v4, v1, Lb0/K1;->d:Lz1/X;

    .line 189
    .line 190
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v4

    .line 194
    if-eqz v4, :cond_8

    .line 195
    .line 196
    iget-object v4, v1, Lb0/K1;->e:Ljava/lang/Object;

    .line 197
    .line 198
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v4

    .line 202
    if-nez v4, :cond_9

    .line 203
    .line 204
    :cond_8
    iput-object v0, v1, Lb0/K1;->a:LO1/n;

    .line 205
    .line 206
    iput-object p1, v1, Lb0/K1;->b:LO1/c;

    .line 207
    .line 208
    iput-object p3, v1, Lb0/K1;->c:LD1/f$a;

    .line 209
    .line 210
    iput-object v2, v1, Lb0/K1;->d:Lz1/X;

    .line 211
    .line 212
    iput-object p0, v1, Lb0/K1;->e:Ljava/lang/Object;

    .line 213
    .line 214
    invoke-static {v2, p1, p3}, Lb0/u1;->b(Lz1/X;LO1/c;LD1/f$a;)J

    .line 215
    .line 216
    .line 217
    move-result-wide p0

    .line 218
    iput-wide p0, v1, Lb0/K1;->f:J

    .line 219
    .line 220
    :cond_9
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 221
    .line 222
    invoke-interface {p2, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object p3

    .line 230
    if-nez p1, :cond_a

    .line 231
    .line 232
    if-ne p3, v3, :cond_b

    .line 233
    .line 234
    :cond_a
    new-instance p3, Lb0/M1;

    .line 235
    .line 236
    invoke-direct {p3, v1}, Lb0/M1;-><init>(Lb0/K1;)V

    .line 237
    .line 238
    .line 239
    invoke-interface {p2, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    :cond_b
    check-cast p3, Loi/q;

    .line 243
    .line 244
    invoke-static {p0, p3}, Lm1/O;->a(LO0/i;Loi/q;)LO0/i;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    invoke-interface {p2}, Lz0/n;->J()V

    .line 249
    .line 250
    .line 251
    return-object p0
.end method
