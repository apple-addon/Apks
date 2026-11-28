.class public final Lw0/Q0;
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
    iput-object p1, p0, Lw0/Q0;->a:LH0/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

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
    const/4 v1, 0x1

    .line 12
    const/4 v2, 0x2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    move v0, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v3

    .line 19
    :goto_0
    and-int/2addr p2, v1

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
    float-to-double v4, p2

    .line 29
    const-wide/16 v6, 0x0

    .line 30
    .line 31
    cmpl-double v0, v4, v6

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
    const v2, 0x7f7fffff    # Float.MAX_VALUE

    .line 44
    .line 45
    .line 46
    cmpl-float v4, p2, v2

    .line 47
    .line 48
    if-lez v4, :cond_2

    .line 49
    .line 50
    move p2, v2

    .line 51
    :cond_2
    invoke-direct {v0, p2, v1}, LS/x0;-><init>(FZ)V

    .line 52
    .line 53
    .line 54
    sget-object p2, LO0/c$a;->a:LO0/e;

    .line 55
    .line 56
    invoke-static {p2, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-interface {p1}, Lz0/n;->K()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-static {v0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 78
    .line 79
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    if-eqz v5, :cond_6

    .line 84
    .line 85
    invoke-interface {p1}, Lz0/n;->G()V

    .line 86
    .line 87
    .line 88
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-eqz v5, :cond_3

    .line 93
    .line 94
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_3
    invoke-interface {p1}, Lz0/n;->r()V

    .line 99
    .line 100
    .line 101
    :goto_2
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 102
    .line 103
    invoke-static {p2, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 107
    .line 108
    invoke-static {v2, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 109
    .line 110
    .line 111
    sget-object p2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 112
    .line 113
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-nez v2, :cond_4

    .line 118
    .line 119
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    if-nez v2, :cond_5

    .line 132
    .line 133
    :cond_4
    invoke-static {v1, p1, v1, p2}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 134
    .line 135
    .line 136
    :cond_5
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 137
    .line 138
    invoke-static {v0, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 139
    .line 140
    .line 141
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    iget-object p0, p0, Lw0/Q0;->a:LH0/h;

    .line 146
    .line 147
    invoke-virtual {p0, p1, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    invoke-interface {p1}, Lz0/n;->u()V

    .line 151
    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 155
    .line 156
    .line 157
    const/4 p0, 0x0

    .line 158
    throw p0

    .line 159
    :cond_7
    invoke-interface {p1}, Lz0/n;->I()V

    .line 160
    .line 161
    .line 162
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 163
    .line 164
    return-object p0
.end method
