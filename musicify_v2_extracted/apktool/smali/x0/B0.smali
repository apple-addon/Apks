.class public final Lx0/B0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LO0/i;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LI/C0$d;

.field public final synthetic b:J

.field public final synthetic c:Lz1/X;

.field public final synthetic d:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI/C0$d;JLz1/X;Loi/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/B0;->a:LI/C0$d;

    .line 5
    .line 6
    iput-wide p2, p0, Lx0/B0;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lx0/B0;->c:Lz1/X;

    .line 9
    .line 10
    iput-object p5, p0, Lx0/B0;->d:Loi/p;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LO0/i;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    and-int/lit8 p3, p2, 0x6

    .line 13
    .line 14
    if-nez p3, :cond_1

    .line 15
    .line 16
    invoke-interface {v4, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    if-eqz p3, :cond_0

    .line 21
    .line 22
    const/4 p3, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p3, 0x2

    .line 25
    :goto_0
    or-int/2addr p2, p3

    .line 26
    :cond_1
    and-int/lit8 p3, p2, 0x13

    .line 27
    .line 28
    const/16 v0, 0x12

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    const/4 v2, 0x1

    .line 32
    if-eq p3, v0, :cond_2

    .line 33
    .line 34
    move p3, v2

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    move p3, v1

    .line 37
    :goto_1
    and-int/2addr p2, v2

    .line 38
    invoke-interface {v4, p2, p3}, Lz0/n;->s(IZ)Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-eqz p2, :cond_9

    .line 43
    .line 44
    iget-object p2, p0, Lx0/B0;->a:LI/C0$d;

    .line 45
    .line 46
    invoke-interface {v4, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p3

    .line 50
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-nez p3, :cond_3

    .line 55
    .line 56
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 57
    .line 58
    if-ne v0, p3, :cond_4

    .line 59
    .line 60
    :cond_3
    new-instance v0, LSa/J;

    .line 61
    .line 62
    const/4 p3, 0x7

    .line 63
    invoke-direct {v0, p2, p3}, LSa/J;-><init>(Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    invoke-interface {v4, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_4
    check-cast v0, Loi/l;

    .line 70
    .line 71
    invoke-static {p1, v0}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    sget-object p2, LO0/c$a;->a:LO0/e;

    .line 76
    .line 77
    invoke-static {p2, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-interface {v4}, Lz0/n;->K()I

    .line 82
    .line 83
    .line 84
    move-result p3

    .line 85
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {p1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    sget-object v1, Lo1/g;->I:Lo1/g$a;

    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 99
    .line 100
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    if-eqz v2, :cond_8

    .line 105
    .line 106
    invoke-interface {v4}, Lz0/n;->G()V

    .line 107
    .line 108
    .line 109
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_5

    .line 114
    .line 115
    invoke-interface {v4, v1}, Lz0/n;->H(Loi/a;)V

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_5
    invoke-interface {v4}, Lz0/n;->r()V

    .line 120
    .line 121
    .line 122
    :goto_2
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 123
    .line 124
    invoke-static {p2, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 128
    .line 129
    invoke-static {v0, p2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 130
    .line 131
    .line 132
    sget-object p2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 133
    .line 134
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-nez v0, :cond_6

    .line 139
    .line 140
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-nez v0, :cond_7

    .line 153
    .line 154
    :cond_6
    invoke-static {p3, v4, p3, p2}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 155
    .line 156
    .line 157
    :cond_7
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 158
    .line 159
    invoke-static {p1, p2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 160
    .line 161
    .line 162
    iget-object v2, p0, Lx0/B0;->c:Lz1/X;

    .line 163
    .line 164
    iget-wide v0, p0, Lx0/B0;->b:J

    .line 165
    .line 166
    iget-object v3, p0, Lx0/B0;->d:Loi/p;

    .line 167
    .line 168
    const/4 v5, 0x0

    .line 169
    invoke-static/range {v0 .. v5}, Lx0/G0;->b(JLz1/X;Loi/p;Lz0/n;I)V

    .line 170
    .line 171
    .line 172
    invoke-interface {v4}, Lz0/n;->u()V

    .line 173
    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_8
    invoke-static {}, LNj/K;->g()V

    .line 177
    .line 178
    .line 179
    const/4 p0, 0x0

    .line 180
    throw p0

    .line 181
    :cond_9
    invoke-interface {v4}, Lz0/n;->I()V

    .line 182
    .line 183
    .line 184
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 185
    .line 186
    return-object p0
.end method
