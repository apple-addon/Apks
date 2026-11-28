.class public final synthetic Lm0/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/E;

.field public final synthetic b:Lm0/q;

.field public final synthetic c:Lb0/F0;

.field public final synthetic d:Lkotlin/jvm/internal/E;

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(Lb0/F0;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lm0/k;->a:Lkotlin/jvm/internal/E;

    .line 5
    .line 6
    iput-object p4, p0, Lm0/k;->b:Lm0/q;

    .line 7
    .line 8
    iput-object p1, p0, Lm0/k;->c:Lb0/F0;

    .line 9
    .line 10
    iput-object p3, p0, Lm0/k;->d:Lkotlin/jvm/internal/E;

    .line 11
    .line 12
    iput-boolean p5, p0, Lm0/k;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Li1/x;

    .line 2
    .line 3
    check-cast p2, LU0/c;

    .line 4
    .line 5
    iget-object p1, p0, Lm0/k;->a:Lkotlin/jvm/internal/E;

    .line 6
    .line 7
    iget-wide v0, p1, Lkotlin/jvm/internal/E;->a:J

    .line 8
    .line 9
    iget-wide v2, p2, LU0/c;->a:J

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3}, LU0/c;->f(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iput-wide v0, p1, Lkotlin/jvm/internal/E;->a:J

    .line 16
    .line 17
    iget-object v2, p0, Lm0/k;->b:Lm0/q;

    .line 18
    .line 19
    iget-object p2, v2, Lm0/q;->b:Ll0/l1;

    .line 20
    .line 21
    invoke-virtual {p2}, Ll0/l1;->c()Lz1/Q;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    if-nez p2, :cond_0

    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    iget-object v0, p0, Lm0/k;->d:Lkotlin/jvm/internal/E;

    .line 31
    .line 32
    iget-wide v0, v0, Lkotlin/jvm/internal/E;->a:J

    .line 33
    .line 34
    iget-wide v3, p1, Lkotlin/jvm/internal/E;->a:J

    .line 35
    .line 36
    invoke-static {v0, v1, v3, v4}, LU0/c;->f(JJ)J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    iget-object p1, p0, Lm0/k;->c:Lb0/F0;

    .line 41
    .line 42
    invoke-virtual {v2, p1, v0, v1}, Lm0/q;->z(Lb0/F0;J)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p2, Lz1/Q;->b:Lz1/s;

    .line 46
    .line 47
    iget-boolean v6, p0, Lm0/k;->e:Z

    .line 48
    .line 49
    iget-object p0, v2, Lm0/q;->a:Ll0/m1;

    .line 50
    .line 51
    if-eqz v6, :cond_1

    .line 52
    .line 53
    invoke-virtual {v2}, Lm0/q;->n()J

    .line 54
    .line 55
    .line 56
    move-result-wide v0

    .line 57
    invoke-virtual {p1, v0, v1}, Lz1/s;->g(J)I

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    :goto_0
    move v4, p2

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    iget-wide v0, p2, Lk0/b;->d:J

    .line 68
    .line 69
    sget p2, Lz1/W;->c:I

    .line 70
    .line 71
    const/16 p2, 0x20

    .line 72
    .line 73
    shr-long/2addr v0, p2

    .line 74
    long-to-int p2, v0

    .line 75
    goto :goto_0

    .line 76
    :goto_1
    if-eqz v6, :cond_2

    .line 77
    .line 78
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iget-wide p1, p1, Lk0/b;->d:J

    .line 83
    .line 84
    sget v0, Lz1/W;->c:I

    .line 85
    .line 86
    const-wide v0, 0xffffffffL

    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    and-long/2addr p1, v0

    .line 92
    long-to-int p1, p1

    .line 93
    :goto_2
    move v5, p1

    .line 94
    goto :goto_3

    .line 95
    :cond_2
    invoke-virtual {v2}, Lm0/q;->n()J

    .line 96
    .line 97
    .line 98
    move-result-wide v0

    .line 99
    invoke-virtual {p1, v0, v1}, Lz1/s;->g(J)I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    goto :goto_2

    .line 104
    :goto_3
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    iget-wide p1, p1, Lk0/b;->d:J

    .line 109
    .line 110
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    sget-object v7, Lp0/E$a;->e:LI3/d;

    .line 115
    .line 116
    const/4 v9, 0x0

    .line 117
    const/4 v8, 0x0

    .line 118
    invoke-virtual/range {v2 .. v9}, Lm0/q;->A(Lk0/b;IIZLp0/E;ZZ)J

    .line 119
    .line 120
    .line 121
    move-result-wide v0

    .line 122
    invoke-static {p1, p2}, Lz1/W;->d(J)Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-nez p1, :cond_3

    .line 127
    .line 128
    invoke-static {v0, v1}, Lz1/W;->d(J)Z

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    if-nez p1, :cond_4

    .line 133
    .line 134
    :cond_3
    invoke-virtual {p0, v0, v1}, Ll0/m1;->j(J)V

    .line 135
    .line 136
    .line 137
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object p0
.end method
