.class public final Lx0/C0;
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
    iput-object p1, p0, Lx0/C0;->a:LI/C0$d;

    .line 5
    .line 6
    iput-wide p2, p0, Lx0/C0;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lx0/C0;->c:Lz1/X;

    .line 9
    .line 10
    iput-object p5, p0, Lx0/C0;->d:Loi/p;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p2, p1, 0x3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x1

    .line 15
    if-eq p2, v0, :cond_0

    .line 16
    .line 17
    move p2, v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move p2, v1

    .line 20
    :goto_0
    and-int/2addr p1, v2

    .line 21
    invoke-interface {v4, p1, p2}, Lz0/n;->s(IZ)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_7

    .line 26
    .line 27
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 28
    .line 29
    iget-object p2, p0, Lx0/C0;->a:LI/C0$d;

    .line 30
    .line 31
    invoke-interface {v4, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 42
    .line 43
    if-ne v2, v0, :cond_2

    .line 44
    .line 45
    :cond_1
    new-instance v2, LO/g1;

    .line 46
    .line 47
    const/16 v0, 0x9

    .line 48
    .line 49
    invoke-direct {v2, p2, v0}, LO/g1;-><init>(Ljava/lang/Object;I)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v4, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    check-cast v2, Loi/l;

    .line 56
    .line 57
    invoke-static {p1, v2}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    sget-object p2, LO0/c$a;->a:LO0/e;

    .line 62
    .line 63
    invoke-static {p2, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-interface {v4}, Lz0/n;->K()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-static {p1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    sget-object v2, Lo1/g;->I:Lo1/g$a;

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    sget-object v2, Lo1/g$a;->b:Lo1/E$a;

    .line 85
    .line 86
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    if-eqz v3, :cond_6

    .line 91
    .line 92
    invoke-interface {v4}, Lz0/n;->G()V

    .line 93
    .line 94
    .line 95
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-eqz v3, :cond_3

    .line 100
    .line 101
    invoke-interface {v4, v2}, Lz0/n;->H(Loi/a;)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_3
    invoke-interface {v4}, Lz0/n;->r()V

    .line 106
    .line 107
    .line 108
    :goto_1
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 109
    .line 110
    invoke-static {p2, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 111
    .line 112
    .line 113
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 114
    .line 115
    invoke-static {v1, p2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 116
    .line 117
    .line 118
    sget-object p2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 119
    .line 120
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-nez v1, :cond_4

    .line 125
    .line 126
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-nez v1, :cond_5

    .line 139
    .line 140
    :cond_4
    invoke-static {v0, v4, v0, p2}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 141
    .line 142
    .line 143
    :cond_5
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 144
    .line 145
    invoke-static {p1, p2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 146
    .line 147
    .line 148
    iget-object v2, p0, Lx0/C0;->c:Lz1/X;

    .line 149
    .line 150
    iget-wide v0, p0, Lx0/C0;->b:J

    .line 151
    .line 152
    iget-object v3, p0, Lx0/C0;->d:Loi/p;

    .line 153
    .line 154
    const/4 v5, 0x0

    .line 155
    invoke-static/range {v0 .. v5}, Lx0/G0;->b(JLz1/X;Loi/p;Lz0/n;I)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v4}, Lz0/n;->u()V

    .line 159
    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 163
    .line 164
    .line 165
    const/4 p0, 0x0

    .line 166
    throw p0

    .line 167
    :cond_7
    invoke-interface {v4}, Lz0/n;->I()V

    .line 168
    .line 169
    .line 170
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 171
    .line 172
    return-object p0
.end method
