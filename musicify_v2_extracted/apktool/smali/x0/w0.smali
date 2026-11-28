.class public final Lx0/w0;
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
.field public final synthetic a:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LU0/f;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lw0/J5$b;

.field public final synthetic c:LS/T0;

.field public final synthetic d:LH0/h;


# direct methods
.method public constructor <init>(Lz0/t0;Lw0/J5$b;LS/T0;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/w0;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p2, p0, Lx0/w0;->b:Lw0/J5$b;

    .line 7
    .line 8
    iput-object p3, p0, Lx0/w0;->c:LS/T0;

    .line 9
    .line 10
    iput-object p4, p0, Lx0/w0;->d:LH0/h;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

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
    const-string v0, "Container"

    .line 29
    .line 30
    invoke-static {p2, v0}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    new-instance v4, Lx0/v0;

    .line 35
    .line 36
    iget-object v5, p0, Lx0/w0;->a:Lz0/t0;

    .line 37
    .line 38
    const-class v6, Lz0/t0;

    .line 39
    .line 40
    const-string v7, "value"

    .line 41
    .line 42
    const-string v8, "getValue()Ljava/lang/Object;"

    .line 43
    .line 44
    const/4 v9, 0x0

    .line 45
    invoke-direct/range {v4 .. v9}, Lkotlin/jvm/internal/A;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lx0/w0;->b:Lw0/J5$b;

    .line 49
    .line 50
    invoke-static {v0}, Lx0/G0;->f(Lw0/J5;)LO0/c$b;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sget v1, Lw0/j3;->a:F

    .line 55
    .line 56
    new-instance v1, Lw0/b3;

    .line 57
    .line 58
    iget-object v5, p0, Lx0/w0;->c:LS/T0;

    .line 59
    .line 60
    invoke-direct {v1, v4, v5, v0}, Lw0/b3;-><init>(Lx0/v0;LS/T0;LO0/c$b;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p2, v1}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 68
    .line 69
    invoke-static {v0, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-interface {p1}, Lz0/n;->K()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 86
    .line 87
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 91
    .line 92
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    if-eqz v5, :cond_4

    .line 97
    .line 98
    invoke-interface {p1}, Lz0/n;->G()V

    .line 99
    .line 100
    .line 101
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    if-eqz v5, :cond_1

    .line 106
    .line 107
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_1
    invoke-interface {p1}, Lz0/n;->r()V

    .line 112
    .line 113
    .line 114
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 115
    .line 116
    invoke-static {v0, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 117
    .line 118
    .line 119
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 120
    .line 121
    invoke-static {v3, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 122
    .line 123
    .line 124
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 125
    .line 126
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    if-nez v3, :cond_2

    .line 131
    .line 132
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    if-nez v3, :cond_3

    .line 145
    .line 146
    :cond_2
    invoke-static {v1, p1, v1, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 147
    .line 148
    .line 149
    :cond_3
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 150
    .line 151
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 152
    .line 153
    .line 154
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    iget-object p0, p0, Lx0/w0;->d:LH0/h;

    .line 159
    .line 160
    invoke-virtual {p0, p1, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    invoke-interface {p1}, Lz0/n;->u()V

    .line 164
    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 168
    .line 169
    .line 170
    const/4 p0, 0x0

    .line 171
    throw p0

    .line 172
    :cond_5
    invoke-interface {p1}, Lz0/n;->I()V

    .line 173
    .line 174
    .line 175
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p0
.end method
