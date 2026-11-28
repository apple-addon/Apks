.class public final synthetic Lg0/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:LH0/h;

.field public final synthetic d:Li0/c;

.field public final synthetic e:Loi/a;


# direct methods
.method public synthetic constructor <init>(LO0/i;Lz0/t0;LH0/h;Li0/c;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/t;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lg0/t;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lg0/t;->c:LH0/h;

    .line 9
    .line 10
    iput-object p4, p0, Lg0/t;->d:Li0/c;

    .line 11
    .line 12
    iput-object p5, p0, Lg0/t;->e:Loi/a;

    .line 13
    .line 14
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
    if-eqz p2, :cond_4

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
    if-ne p2, v0, :cond_1

    .line 33
    .line 34
    new-instance p2, LU5/G;

    .line 35
    .line 36
    iget-object v0, p0, Lg0/t;->b:Lz0/t0;

    .line 37
    .line 38
    const/16 v1, 0x8

    .line 39
    .line 40
    invoke-direct {p2, v0, v1}, LU5/G;-><init>(Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    check-cast p2, Loi/l;

    .line 47
    .line 48
    iget-object v0, p0, Lg0/t;->a:LO0/i;

    .line 49
    .line 50
    invoke-static {v0, p2}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 55
    .line 56
    invoke-static {v0, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {p1}, Lz0/n;->m()J

    .line 61
    .line 62
    .line 63
    move-result-wide v3

    .line 64
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 77
    .line 78
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 82
    .line 83
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    if-eqz v5, :cond_3

    .line 88
    .line 89
    invoke-interface {p1}, Lz0/n;->G()V

    .line 90
    .line 91
    .line 92
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    if-eqz v5, :cond_2

    .line 97
    .line 98
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_2
    invoke-interface {p1}, Lz0/n;->r()V

    .line 103
    .line 104
    .line 105
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 106
    .line 107
    invoke-static {v0, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 108
    .line 109
    .line 110
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 111
    .line 112
    invoke-static {v3, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 113
    .line 114
    .line 115
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 120
    .line 121
    invoke-static {p1, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 122
    .line 123
    .line 124
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 125
    .line 126
    invoke-static {p1, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 127
    .line 128
    .line 129
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 130
    .line 131
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    iget-object v0, p0, Lg0/t;->c:LH0/h;

    .line 139
    .line 140
    invoke-virtual {v0, p1, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    iget-object p2, p0, Lg0/t;->d:Li0/c;

    .line 144
    .line 145
    iget-object p0, p0, Lg0/t;->e:Loi/a;

    .line 146
    .line 147
    const/4 v0, 0x6

    .line 148
    invoke-virtual {p2, p0, p1, v0}, Li0/c;->b(Loi/a;Lz0/n;I)V

    .line 149
    .line 150
    .line 151
    invoke-interface {p1}, Lz0/n;->u()V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 156
    .line 157
    .line 158
    const/4 p0, 0x0

    .line 159
    throw p0

    .line 160
    :cond_4
    invoke-interface {p1}, Lz0/n;->I()V

    .line 161
    .line 162
    .line 163
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 164
    .line 165
    return-object p0
.end method
