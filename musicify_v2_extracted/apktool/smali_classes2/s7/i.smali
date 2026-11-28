.class public final Ls7/i;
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
.field public final synthetic a:I

.field public final synthetic b:J


# direct methods
.method public constructor <init>(IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Ls7/i;->a:I

    .line 5
    .line 6
    iput-wide p2, p0, Ls7/i;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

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
    const/4 p2, 0x3

    .line 11
    and-int/2addr p1, p2

    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_1
    :goto_0
    sget-object p1, LO0/c$a;->i:LO0/e;

    .line 27
    .line 28
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 29
    .line 30
    sget v8, Ls7/n;->b:F

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    const/16 v11, 0xd

    .line 34
    .line 35
    const/4 v9, 0x0

    .line 36
    const/4 v10, 0x0

    .line 37
    invoke-static/range {v6 .. v11}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-static {v0, v1, p2}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-static {p1, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {v5}, Lz0/n;->m()J

    .line 52
    .line 53
    .line 54
    move-result-wide v2

    .line 55
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-static {p2, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 68
    .line 69
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 73
    .line 74
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    if-eqz v6, :cond_3

    .line 79
    .line 80
    invoke-interface {v5}, Lz0/n;->G()V

    .line 81
    .line 82
    .line 83
    invoke-interface {v5}, Lz0/n;->g()Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_2

    .line 88
    .line 89
    invoke-interface {v5, v4}, Lz0/n;->H(Loi/a;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    invoke-interface {v5}, Lz0/n;->r()V

    .line 94
    .line 95
    .line 96
    :goto_1
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 97
    .line 98
    invoke-static {p1, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 99
    .line 100
    .line 101
    sget-object p1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 102
    .line 103
    invoke-static {v3, p1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 111
    .line 112
    invoke-static {v5, p1, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 113
    .line 114
    .line 115
    sget-object p1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 116
    .line 117
    invoke-static {v5, p1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 118
    .line 119
    .line 120
    sget-object p1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 121
    .line 122
    invoke-static {p2, p1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 123
    .line 124
    .line 125
    iget p1, p0, Ls7/i;->a:I

    .line 126
    .line 127
    invoke-static {p1, v5, v0}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    const/16 v6, 0x38

    .line 132
    .line 133
    const/4 v7, 0x4

    .line 134
    const/4 v1, 0x0

    .line 135
    const/4 v2, 0x0

    .line 136
    iget-wide v3, p0, Ls7/i;->b:J

    .line 137
    .line 138
    invoke-static/range {v0 .. v7}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 139
    .line 140
    .line 141
    invoke-interface {v5}, Lz0/n;->u()V

    .line 142
    .line 143
    .line 144
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 145
    .line 146
    return-object p0

    .line 147
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 148
    .line 149
    .line 150
    throw v1
.end method
