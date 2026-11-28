.class public final Lw0/Y5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:F

.field public final synthetic b:J

.field public final synthetic c:LH0/h;


# direct methods
.method public constructor <init>(FJLH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lw0/Y5;->a:F

    .line 5
    .line 6
    iput-wide p2, p0, Lw0/Y5;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lw0/Y5;->c:LH0/h;

    .line 9
    .line 10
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
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    sget v0, Lw0/c6;->c:F

    .line 29
    .line 30
    sget v1, Lw0/c6;->b:F

    .line 31
    .line 32
    iget v3, p0, Lw0/Y5;->a:F

    .line 33
    .line 34
    const/16 v4, 0x8

    .line 35
    .line 36
    invoke-static {p2, v0, v1, v3, v4}, LS/f1;->r(LO0/i;FFFI)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    sget-object v0, Lw0/c6;->d:LS/T0;

    .line 41
    .line 42
    invoke-static {p2, v0}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 47
    .line 48
    invoke-static {v0, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-interface {p1}, Lz0/n;->K()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 65
    .line 66
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 70
    .line 71
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    if-eqz v5, :cond_4

    .line 76
    .line 77
    invoke-interface {p1}, Lz0/n;->G()V

    .line 78
    .line 79
    .line 80
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-eqz v5, :cond_1

    .line 85
    .line 86
    invoke-interface {p1, v3}, Lz0/n;->H(Loi/a;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_1
    invoke-interface {p1}, Lz0/n;->r()V

    .line 91
    .line 92
    .line 93
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 94
    .line 95
    invoke-static {v0, v3, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 96
    .line 97
    .line 98
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 99
    .line 100
    invoke-static {v2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 101
    .line 102
    .line 103
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 104
    .line 105
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-nez v2, :cond_2

    .line 110
    .line 111
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    if-nez v2, :cond_3

    .line 124
    .line 125
    :cond_2
    invoke-static {v1, p1, v1, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 126
    .line 127
    .line 128
    :cond_3
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 129
    .line 130
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 131
    .line 132
    .line 133
    sget-object p2, Ly0/F;->d:Ly0/V;

    .line 134
    .line 135
    invoke-static {p2, p1}, Lw0/o6;->a(Ly0/V;Lz0/n;)Lz1/X;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    sget-object v0, Lw0/w0;->a:Lz0/T;

    .line 140
    .line 141
    new-instance v1, LV0/y;

    .line 142
    .line 143
    iget-wide v2, p0, Lw0/Y5;->b:J

    .line 144
    .line 145
    invoke-direct {v1, v2, v3}, LV0/y;-><init>(J)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, v1}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    sget-object v1, Lw0/S5;->a:Lz0/T;

    .line 153
    .line 154
    invoke-virtual {v1, p2}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    filled-new-array {v0, p2}, [Lz0/P0;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    iget-object p0, p0, Lw0/Y5;->c:LH0/h;

    .line 163
    .line 164
    invoke-static {p2, p0, p1, v4}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 165
    .line 166
    .line 167
    invoke-interface {p1}, Lz0/n;->u()V

    .line 168
    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 172
    .line 173
    .line 174
    const/4 p0, 0x0

    .line 175
    throw p0

    .line 176
    :cond_5
    invoke-interface {p1}, Lz0/n;->I()V

    .line 177
    .line 178
    .line 179
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 180
    .line 181
    return-object p0
.end method
