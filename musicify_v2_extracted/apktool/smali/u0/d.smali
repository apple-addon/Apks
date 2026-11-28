.class public final synthetic Lu0/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lu0/m;


# direct methods
.method public synthetic constructor <init>(JLu0/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lu0/d;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lu0/d;->b:Lu0/m;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    move-object v4, p2

    .line 8
    check-cast v4, Lz0/n;

    .line 9
    .line 10
    check-cast p3, Ljava/lang/Integer;

    .line 11
    .line 12
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    and-int/lit8 p3, p2, 0x6

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    if-nez p3, :cond_1

    .line 20
    .line 21
    invoke-interface {v4, p1}, Lz0/n;->c(Z)Z

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    if-eqz p3, :cond_0

    .line 26
    .line 27
    const/4 p3, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move p3, v0

    .line 30
    :goto_0
    or-int/2addr p2, p3

    .line 31
    :cond_1
    and-int/lit8 p3, p2, 0x13

    .line 32
    .line 33
    const/16 v1, 0x12

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    const/4 v3, 0x1

    .line 37
    if-eq p3, v1, :cond_2

    .line 38
    .line 39
    move p3, v3

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move p3, v2

    .line 42
    :goto_1
    and-int/2addr p2, v3

    .line 43
    invoke-interface {v4, p2, p3}, Lz0/n;->s(IZ)Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_8

    .line 48
    .line 49
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 50
    .line 51
    const/high16 p3, 0x3f800000    # 1.0f

    .line 52
    .line 53
    invoke-static {p2, p3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    sget-object v1, LO0/c$a;->e:LO0/e;

    .line 58
    .line 59
    invoke-static {v1, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-interface {v4}, Lz0/n;->K()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-static {p3, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 76
    .line 77
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 81
    .line 82
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    if-eqz v6, :cond_7

    .line 87
    .line 88
    invoke-interface {v4}, Lz0/n;->G()V

    .line 89
    .line 90
    .line 91
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-eqz v6, :cond_3

    .line 96
    .line 97
    invoke-interface {v4, v5}, Lz0/n;->H(Loi/a;)V

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_3
    invoke-interface {v4}, Lz0/n;->r()V

    .line 102
    .line 103
    .line 104
    :goto_2
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 105
    .line 106
    invoke-static {v1, v5, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 107
    .line 108
    .line 109
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 110
    .line 111
    invoke-static {v3, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 112
    .line 113
    .line 114
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 115
    .line 116
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    if-nez v3, :cond_4

    .line 121
    .line 122
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    if-nez v3, :cond_5

    .line 135
    .line 136
    :cond_4
    invoke-static {v2, v4, v2, v1}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 137
    .line 138
    .line 139
    :cond_5
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 140
    .line 141
    invoke-static {p3, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 142
    .line 143
    .line 144
    sget p3, Lu0/h;->c:F

    .line 145
    .line 146
    sget v3, Lu0/h;->d:F

    .line 147
    .line 148
    add-float/2addr p3, v3

    .line 149
    int-to-float v0, v0

    .line 150
    mul-float/2addr p3, v0

    .line 151
    iget-wide v1, p0, Lu0/d;->a:J

    .line 152
    .line 153
    if-eqz p1, :cond_6

    .line 154
    .line 155
    const p0, -0x723cd4df

    .line 156
    .line 157
    .line 158
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 159
    .line 160
    .line 161
    invoke-static {p2, p3}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    move-object v7, v4

    .line 166
    const-wide/16 v4, 0x0

    .line 167
    .line 168
    const/4 v6, 0x0

    .line 169
    const/16 v8, 0x186

    .line 170
    .line 171
    invoke-static/range {v0 .. v8}, Lq0/o0;->a(LO0/i;JFJILz0/n;I)V

    .line 172
    .line 173
    .line 174
    invoke-interface {v7}, Lz0/n;->J()V

    .line 175
    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_6
    move-object v7, v4

    .line 179
    const p1, -0x72395d9e

    .line 180
    .line 181
    .line 182
    invoke-interface {v7, p1}, Lz0/n;->P(I)V

    .line 183
    .line 184
    .line 185
    invoke-static {p2, p3}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    const/16 v5, 0x180

    .line 190
    .line 191
    iget-object v0, p0, Lu0/d;->b:Lu0/m;

    .line 192
    .line 193
    invoke-static/range {v0 .. v5}, Lu0/h;->a(Lu0/m;JLO0/i;Lz0/n;I)V

    .line 194
    .line 195
    .line 196
    invoke-interface {v7}, Lz0/n;->J()V

    .line 197
    .line 198
    .line 199
    :goto_3
    invoke-interface {v7}, Lz0/n;->u()V

    .line 200
    .line 201
    .line 202
    goto :goto_4

    .line 203
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 204
    .line 205
    .line 206
    const/4 p0, 0x0

    .line 207
    throw p0

    .line 208
    :cond_8
    move-object v7, v4

    .line 209
    invoke-interface {v7}, Lz0/n;->I()V

    .line 210
    .line 211
    .line 212
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 213
    .line 214
    return-object p0
.end method
