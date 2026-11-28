.class public final synthetic Lb0/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:LO0/i;


# direct methods
.method public synthetic constructor <init>(JLO0/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lb0/b;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lb0/b;->b:LO0/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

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
    const/4 v2, 0x1

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    move v0, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v3

    .line 19
    :goto_0
    and-int/2addr p2, v2

    .line 20
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-eqz p2, :cond_4

    .line 25
    .line 26
    iget-wide v0, p0, Lb0/b;->a:J

    .line 27
    .line 28
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    cmp-long p2, v0, v4

    .line 34
    .line 35
    iget-object v4, p0, Lb0/b;->b:LO0/i;

    .line 36
    .line 37
    if-eqz p2, :cond_3

    .line 38
    .line 39
    const p0, -0x4a262578

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0, v1}, LO1/h;->c(J)F

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    invoke-static {v0, v1}, LO1/h;->b(J)F

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    const/4 v7, 0x0

    .line 54
    const/4 v8, 0x0

    .line 55
    const/16 v9, 0xc

    .line 56
    .line 57
    invoke-static/range {v4 .. v9}, LS/f1;->m(LO0/i;FFFFI)LO0/i;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    sget-object p2, LO0/c$a;->b:LO0/e;

    .line 62
    .line 63
    invoke-static {p2, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-interface {p1}, Lz0/n;->m()J

    .line 68
    .line 69
    .line 70
    move-result-wide v0

    .line 71
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-static {p0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 84
    .line 85
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 89
    .line 90
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    const/4 v6, 0x0

    .line 95
    if-eqz v5, :cond_2

    .line 96
    .line 97
    invoke-interface {p1}, Lz0/n;->G()V

    .line 98
    .line 99
    .line 100
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    if-eqz v5, :cond_1

    .line 105
    .line 106
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_1
    invoke-interface {p1}, Lz0/n;->r()V

    .line 111
    .line 112
    .line 113
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 114
    .line 115
    invoke-static {p2, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 116
    .line 117
    .line 118
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 119
    .line 120
    invoke-static {v1, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 121
    .line 122
    .line 123
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 128
    .line 129
    invoke-static {p1, p2, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 130
    .line 131
    .line 132
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 133
    .line 134
    invoke-static {p1, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 135
    .line 136
    .line 137
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 138
    .line 139
    invoke-static {p0, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 140
    .line 141
    .line 142
    invoke-static {v6, p1, v3, v2}, Lb0/g;->b(LO0/i;Lz0/n;II)V

    .line 143
    .line 144
    .line 145
    invoke-interface {p1}, Lz0/n;->u()V

    .line 146
    .line 147
    .line 148
    invoke-interface {p1}, Lz0/n;->J()V

    .line 149
    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_2
    invoke-static {}, LNj/K;->g()V

    .line 153
    .line 154
    .line 155
    throw v6

    .line 156
    :cond_3
    const p0, -0x4a2083ba

    .line 157
    .line 158
    .line 159
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 160
    .line 161
    .line 162
    invoke-static {v4, p1, v3, v3}, Lb0/g;->b(LO0/i;Lz0/n;II)V

    .line 163
    .line 164
    .line 165
    invoke-interface {p1}, Lz0/n;->J()V

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_4
    invoke-interface {p1}, Lz0/n;->I()V

    .line 170
    .line 171
    .line 172
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    return-object p0
.end method
