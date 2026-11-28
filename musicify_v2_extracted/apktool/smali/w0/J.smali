.class public final Lw0/J;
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
.field public final synthetic a:LS/T0;

.field public final synthetic b:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "LS/b1;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LS/T0;Loi/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/J;->a:LS/T0;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/J;->b:Loi/q;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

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
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    move v0, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    and-int/2addr p2, v2

    .line 19
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_5

    .line 24
    .line 25
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 26
    .line 27
    sget v0, Lw0/C;->c:F

    .line 28
    .line 29
    sget v1, Lw0/C;->d:F

    .line 30
    .line 31
    invoke-static {p2, v0, v1}, LS/f1;->a(LO0/i;FF)LO0/i;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iget-object v0, p0, Lw0/J;->a:LS/T0;

    .line 36
    .line 37
    invoke-static {p2, v0}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    sget-object v0, LS/e;->e:LS/e$c;

    .line 42
    .line 43
    sget-object v1, LO0/c$a;->k:LO0/e$b;

    .line 44
    .line 45
    const/16 v2, 0x36

    .line 46
    .line 47
    invoke-static {v0, v1, p1, v2}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-interface {p1}, Lz0/n;->K()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 69
    .line 70
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    if-eqz v4, :cond_4

    .line 75
    .line 76
    invoke-interface {p1}, Lz0/n;->G()V

    .line 77
    .line 78
    .line 79
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-eqz v4, :cond_1

    .line 84
    .line 85
    invoke-interface {p1, v3}, Lz0/n;->H(Loi/a;)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_1
    invoke-interface {p1}, Lz0/n;->r()V

    .line 90
    .line 91
    .line 92
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 93
    .line 94
    invoke-static {v0, v3, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 95
    .line 96
    .line 97
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 98
    .line 99
    invoke-static {v2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 100
    .line 101
    .line 102
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 103
    .line 104
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    if-nez v2, :cond_2

    .line 109
    .line 110
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    if-nez v2, :cond_3

    .line 123
    .line 124
    :cond_2
    invoke-static {v1, p1, v1, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 125
    .line 126
    .line 127
    :cond_3
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 128
    .line 129
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 130
    .line 131
    .line 132
    sget-object p2, LS/c1;->a:LS/c1;

    .line 133
    .line 134
    const/4 v0, 0x6

    .line 135
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    iget-object p0, p0, Lw0/J;->b:Loi/q;

    .line 140
    .line 141
    invoke-interface {p0, p2, p1, v0}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    invoke-interface {p1}, Lz0/n;->u()V

    .line 145
    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 149
    .line 150
    .line 151
    const/4 p0, 0x0

    .line 152
    throw p0

    .line 153
    :cond_5
    invoke-interface {p1}, Lz0/n;->I()V

    .line 154
    .line 155
    .line 156
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 157
    .line 158
    return-object p0
.end method
