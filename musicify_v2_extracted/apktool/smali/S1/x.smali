.class public final LS1/x;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LS1/L;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(LS1/L;Lz0/t0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/x;->a:LS1/L;

    .line 2
    .line 3
    iput-object p2, p0, LS1/x;->b:Lz0/t0;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 v0, p2, 0x3

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x2

    .line 13
    const/4 v3, 0x1

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    move v0, v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v1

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
    if-eqz p2, :cond_8

    .line 25
    .line 26
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 33
    .line 34
    if-ne v0, v2, :cond_1

    .line 35
    .line 36
    sget-object v0, LS1/v;->a:LS1/v;

    .line 37
    .line 38
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    check-cast v0, Loi/l;

    .line 42
    .line 43
    invoke-static {p2, v1, v0}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    iget-object v0, p0, LS1/x;->a:LS1/L;

    .line 48
    .line 49
    invoke-interface {p1, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    if-nez v3, :cond_2

    .line 58
    .line 59
    if-ne v4, v2, :cond_3

    .line 60
    .line 61
    :cond_2
    new-instance v4, LS1/w;

    .line 62
    .line 63
    invoke-direct {v4, v0}, LS1/w;-><init>(LS1/L;)V

    .line 64
    .line 65
    .line 66
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    check-cast v4, Loi/l;

    .line 70
    .line 71
    invoke-static {p2, v4}, Lm1/r0;->a(LO0/i;Loi/l;)LO0/i;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {v0}, LS1/L;->getCanCalculatePosition()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    const/high16 v0, 0x3f800000    # 1.0f

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_4
    const/4 v0, 0x0

    .line 85
    :goto_1
    invoke-static {p2, v0}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    sget-object v0, LS1/k;->a:Lz0/T;

    .line 90
    .line 91
    iget-object p0, p0, LS1/x;->b:Lz0/t0;

    .line 92
    .line 93
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    check-cast p0, Loi/p;

    .line 98
    .line 99
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    if-ne v0, v2, :cond_5

    .line 104
    .line 105
    sget-object v0, LS1/z;->a:LS1/z;

    .line 106
    .line 107
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    :cond_5
    check-cast v0, Lm1/a0;

    .line 111
    .line 112
    invoke-interface {p1}, Lz0/n;->m()J

    .line 113
    .line 114
    .line 115
    move-result-wide v2

    .line 116
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 129
    .line 130
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 134
    .line 135
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    if-eqz v5, :cond_7

    .line 140
    .line 141
    invoke-interface {p1}, Lz0/n;->G()V

    .line 142
    .line 143
    .line 144
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    if-eqz v5, :cond_6

    .line 149
    .line 150
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 151
    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_6
    invoke-interface {p1}, Lz0/n;->r()V

    .line 155
    .line 156
    .line 157
    :goto_2
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 158
    .line 159
    invoke-static {v0, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 160
    .line 161
    .line 162
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 163
    .line 164
    invoke-static {v3, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 165
    .line 166
    .line 167
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 172
    .line 173
    invoke-static {p1, v0, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 174
    .line 175
    .line 176
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 177
    .line 178
    invoke-static {p1, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 179
    .line 180
    .line 181
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 182
    .line 183
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 184
    .line 185
    .line 186
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    .line 188
    .line 189
    move-result-object p2

    .line 190
    invoke-interface {p0, p1, p2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    invoke-interface {p1}, Lz0/n;->u()V

    .line 194
    .line 195
    .line 196
    goto :goto_3

    .line 197
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 198
    .line 199
    .line 200
    const/4 p0, 0x0

    .line 201
    throw p0

    .line 202
    :cond_8
    invoke-interface {p1}, Lz0/n;->I()V

    .line 203
    .line 204
    .line 205
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 206
    .line 207
    return-object p0
.end method
