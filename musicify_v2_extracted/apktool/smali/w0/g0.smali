.class public final Lw0/g0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LH/U;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LH0/h;

.field public final synthetic b:J


# direct methods
.method public constructor <init>(JLH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lw0/g0;->a:LH0/h;

    .line 5
    .line 6
    iput-wide p1, p0, Lw0/g0;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LH/U;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    sget p1, Lw0/l0;->a:F

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iget-object p3, p0, Lw0/g0;->a:LH0/h;

    .line 14
    .line 15
    if-eqz p3, :cond_0

    .line 16
    .line 17
    const v0, 0x5de68e5d

    .line 18
    .line 19
    .line 20
    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lw0/k0;

    .line 24
    .line 25
    iget-wide v1, p0, Lw0/g0;->b:J

    .line 26
    .line 27
    invoke-direct {v0, v1, v2, p3}, Lw0/k0;-><init>(JLH0/h;)V

    .line 28
    .line 29
    .line 30
    const p0, -0xe25aefa

    .line 31
    .line 32
    .line 33
    const/4 p3, 0x1

    .line 34
    invoke-static {p0, p3, v0, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-interface {p2}, Lz0/n;->J()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const p0, 0x5dea06d3

    .line 43
    .line 44
    .line 45
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p2}, Lz0/n;->J()V

    .line 49
    .line 50
    .line 51
    move-object p0, p1

    .line 52
    :goto_0
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 57
    .line 58
    if-ne p3, v0, :cond_1

    .line 59
    .line 60
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    invoke-interface {p2, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    check-cast p3, Lz0/t0;

    .line 68
    .line 69
    if-eqz p0, :cond_2

    .line 70
    .line 71
    invoke-interface {p3, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    sget-object p0, LO0/c$a;->e:LO0/e;

    .line 75
    .line 76
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 77
    .line 78
    const/4 v1, 0x0

    .line 79
    invoke-static {p0, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-interface {p2}, Lz0/n;->K()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    invoke-interface {p2}, Lz0/n;->q()Lz0/J0;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-static {v0, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 92
    .line 93
    .line 94
    move-result-object v0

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
    invoke-interface {p2}, Lz0/n;->k()Lz0/c;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    if-eqz v5, :cond_7

    .line 107
    .line 108
    invoke-interface {p2}, Lz0/n;->G()V

    .line 109
    .line 110
    .line 111
    invoke-interface {p2}, Lz0/n;->g()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_3

    .line 116
    .line 117
    invoke-interface {p2, v4}, Lz0/n;->H(Loi/a;)V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_3
    invoke-interface {p2}, Lz0/n;->r()V

    .line 122
    .line 123
    .line 124
    :goto_1
    sget-object p1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 125
    .line 126
    invoke-static {p0, p1, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 127
    .line 128
    .line 129
    sget-object p0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 130
    .line 131
    invoke-static {v3, p0, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 132
    .line 133
    .line 134
    sget-object p0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 135
    .line 136
    invoke-interface {p2}, Lz0/n;->g()Z

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    if-nez p1, :cond_4

    .line 141
    .line 142
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-nez p1, :cond_5

    .line 155
    .line 156
    :cond_4
    invoke-static {v2, p2, v2, p0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 157
    .line 158
    .line 159
    :cond_5
    sget-object p0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 160
    .line 161
    invoke-static {v0, p0, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 162
    .line 163
    .line 164
    invoke-interface {p3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    check-cast p0, Loi/p;

    .line 169
    .line 170
    if-nez p0, :cond_6

    .line 171
    .line 172
    const p0, -0x5bad9868

    .line 173
    .line 174
    .line 175
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 176
    .line 177
    .line 178
    :goto_2
    invoke-interface {p2}, Lz0/n;->J()V

    .line 179
    .line 180
    .line 181
    goto :goto_3

    .line 182
    :cond_6
    const p1, -0x13793677

    .line 183
    .line 184
    .line 185
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 186
    .line 187
    .line 188
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-interface {p0, p2, p1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    goto :goto_2

    .line 196
    :goto_3
    invoke-interface {p2}, Lz0/n;->u()V

    .line 197
    .line 198
    .line 199
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 200
    .line 201
    return-object p0

    .line 202
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 203
    .line 204
    .line 205
    throw p1
.end method
