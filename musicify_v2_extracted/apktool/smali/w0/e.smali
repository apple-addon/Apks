.class public final Lw0/e;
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
.field public final synthetic a:LH0/h;


# direct methods
.method public constructor <init>(LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/e;->a:LH0/h;

    .line 5
    .line 6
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
    if-eqz p2, :cond_7

    .line 25
    .line 26
    const/high16 p2, 0x3f800000    # 1.0f

    .line 27
    .line 28
    float-to-double v0, p2

    .line 29
    const-wide/16 v4, 0x0

    .line 30
    .line 31
    cmpl-double v0, v0, v4

    .line 32
    .line 33
    if-lez v0, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const-string v0, "invalid weight; must be greater than zero"

    .line 37
    .line 38
    invoke-static {v0}, LT/a;->a(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :goto_1
    new-instance v0, LS/x0;

    .line 42
    .line 43
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 44
    .line 45
    .line 46
    cmpl-float v2, p2, v1

    .line 47
    .line 48
    if-lez v2, :cond_2

    .line 49
    .line 50
    move p2, v1

    .line 51
    :cond_2
    invoke-direct {v0, p2, v3}, LS/x0;-><init>(FZ)V

    .line 52
    .line 53
    .line 54
    sget-object p2, Lw0/l;->g:LS/T0;

    .line 55
    .line 56
    invoke-static {v0, p2}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    sget-object v0, LO0/c$a;->m:LO0/e$a;

    .line 61
    .line 62
    new-instance v1, LS/e0;

    .line 63
    .line 64
    invoke-direct {v1, v0}, LS/e0;-><init>(LO0/e$a;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p2, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 72
    .line 73
    invoke-static {v0, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-interface {p1}, Lz0/n;->K()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 90
    .line 91
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 95
    .line 96
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    if-eqz v5, :cond_6

    .line 101
    .line 102
    invoke-interface {p1}, Lz0/n;->G()V

    .line 103
    .line 104
    .line 105
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    if-eqz v5, :cond_3

    .line 110
    .line 111
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_3
    invoke-interface {p1}, Lz0/n;->r()V

    .line 116
    .line 117
    .line 118
    :goto_2
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 119
    .line 120
    invoke-static {v0, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 121
    .line 122
    .line 123
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 124
    .line 125
    invoke-static {v2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 126
    .line 127
    .line 128
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 129
    .line 130
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-nez v2, :cond_4

    .line 135
    .line 136
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-nez v2, :cond_5

    .line 149
    .line 150
    :cond_4
    invoke-static {v1, p1, v1, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 151
    .line 152
    .line 153
    :cond_5
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 154
    .line 155
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 156
    .line 157
    .line 158
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    iget-object p0, p0, Lw0/e;->a:LH0/h;

    .line 163
    .line 164
    invoke-virtual {p0, p1, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    invoke-interface {p1}, Lz0/n;->u()V

    .line 168
    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 172
    .line 173
    .line 174
    const/4 p0, 0x0

    .line 175
    throw p0

    .line 176
    :cond_7
    invoke-interface {p1}, Lz0/n;->I()V

    .line 177
    .line 178
    .line 179
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 180
    .line 181
    return-object p0
.end method
