.class public final synthetic Li0/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:LH0/h;

.field public final synthetic d:Li0/c;


# direct methods
.method public synthetic constructor <init>(LO0/i;Lz0/t0;LH0/h;Li0/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li0/e;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Li0/e;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Li0/e;->c:LH0/h;

    .line 9
    .line 10
    iput-object p4, p0, Li0/e;->d:Li0/c;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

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
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 31
    .line 32
    iget-object v1, p0, Li0/e;->b:Lz0/t0;

    .line 33
    .line 34
    if-ne p2, v0, :cond_1

    .line 35
    .line 36
    new-instance p2, Lb0/N;

    .line 37
    .line 38
    const/4 v4, 0x1

    .line 39
    invoke-direct {p2, v1, v4}, Lb0/N;-><init>(Lz0/t0;I)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    check-cast p2, Loi/l;

    .line 46
    .line 47
    iget-object v4, p0, Li0/e;->a:LO0/i;

    .line 48
    .line 49
    invoke-static {v4, p2}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    sget-object v4, LO0/c$a;->a:LO0/e;

    .line 54
    .line 55
    invoke-static {v4, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-interface {p1}, Lz0/n;->m()J

    .line 60
    .line 61
    .line 62
    move-result-wide v4

    .line 63
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 76
    .line 77
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 81
    .line 82
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    if-eqz v7, :cond_4

    .line 87
    .line 88
    invoke-interface {p1}, Lz0/n;->G()V

    .line 89
    .line 90
    .line 91
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-eqz v7, :cond_2

    .line 96
    .line 97
    invoke-interface {p1, v6}, Lz0/n;->H(Loi/a;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_2
    invoke-interface {p1}, Lz0/n;->r()V

    .line 102
    .line 103
    .line 104
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 105
    .line 106
    invoke-static {v3, v6, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 107
    .line 108
    .line 109
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 110
    .line 111
    invoke-static {v5, v3, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 112
    .line 113
    .line 114
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 119
    .line 120
    invoke-static {p1, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 121
    .line 122
    .line 123
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 124
    .line 125
    invoke-static {p1, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 126
    .line 127
    .line 128
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 129
    .line 130
    invoke-static {p2, v3, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 131
    .line 132
    .line 133
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    iget-object v2, p0, Li0/e;->c:LH0/h;

    .line 138
    .line 139
    invoke-virtual {v2, p1, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    if-ne p2, v0, :cond_3

    .line 147
    .line 148
    new-instance p2, Lg0/d;

    .line 149
    .line 150
    const/4 v0, 0x1

    .line 151
    invoke-direct {p2, v1, v0}, Lg0/d;-><init>(Lz0/t0;I)V

    .line 152
    .line 153
    .line 154
    invoke-interface {p1, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    :cond_3
    check-cast p2, Loi/a;

    .line 158
    .line 159
    const/4 v0, 0x6

    .line 160
    iget-object p0, p0, Li0/e;->d:Li0/c;

    .line 161
    .line 162
    invoke-virtual {p0, p2, p1, v0}, Li0/c;->b(Loi/a;Lz0/n;I)V

    .line 163
    .line 164
    .line 165
    invoke-interface {p1}, Lz0/n;->u()V

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 170
    .line 171
    .line 172
    const/4 p0, 0x0

    .line 173
    throw p0

    .line 174
    :cond_5
    invoke-interface {p1}, Lz0/n;->I()V

    .line 175
    .line 176
    .line 177
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    .line 179
    return-object p0
.end method
