.class public final synthetic LH/o0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LH/T0;


# instance fields
.field public final synthetic a:LI/C0$a;

.field public final synthetic b:LI/C0$a;

.field public final synthetic c:LI/C0;

.field public final synthetic d:LH/M0;

.field public final synthetic e:LH/O0;

.field public final synthetic f:LI/C0$a;


# direct methods
.method public synthetic constructor <init>(LI/C0$a;LI/C0$a;LI/C0;LH/M0;LH/O0;LI/C0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH/o0;->a:LI/C0$a;

    .line 5
    .line 6
    iput-object p2, p0, LH/o0;->b:LI/C0$a;

    .line 7
    .line 8
    iput-object p3, p0, LH/o0;->c:LI/C0;

    .line 9
    .line 10
    iput-object p4, p0, LH/o0;->d:LH/M0;

    .line 11
    .line 12
    iput-object p5, p0, LH/o0;->e:LH/O0;

    .line 13
    .line 14
    iput-object p6, p0, LH/o0;->f:LI/C0$a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a()LH/s0;
    .locals 9

    .line 1
    iget-object v0, p0, LH/o0;->d:LH/M0;

    .line 2
    .line 3
    iget-object v1, p0, LH/o0;->a:LI/C0$a;

    .line 4
    .line 5
    iget-object v2, p0, LH/o0;->e:LH/O0;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    new-instance v4, LH/q0;

    .line 11
    .line 12
    invoke-direct {v4, v0, v2}, LH/q0;-><init>(LH/M0;LH/O0;)V

    .line 13
    .line 14
    .line 15
    new-instance v5, LH/r0;

    .line 16
    .line 17
    invoke-direct {v5, v0, v2}, LH/r0;-><init>(LH/M0;LH/O0;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v4, v5}, LI/C0$a;->a(Loi/l;Loi/l;)LI/C0$a$a;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v1, v3

    .line 26
    :goto_0
    iget-object v4, p0, LH/o0;->b:LI/C0$a;

    .line 27
    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    new-instance v5, LH/t0;

    .line 31
    .line 32
    invoke-direct {v5, v0, v2}, LH/t0;-><init>(LH/M0;LH/O0;)V

    .line 33
    .line 34
    .line 35
    new-instance v6, LH/u0;

    .line 36
    .line 37
    invoke-direct {v6, v0, v2}, LH/u0;-><init>(LH/M0;LH/O0;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4, v5, v6}, LI/C0$a;->a(Loi/l;Loi/l;)LI/C0$a$a;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move-object v4, v3

    .line 46
    :goto_1
    iget-object v5, p0, LH/o0;->c:LI/C0;

    .line 47
    .line 48
    iget-object v5, v5, LI/C0;->a:LI/b0;

    .line 49
    .line 50
    iget-object v5, v5, LI/b0;->b:Lz0/C0;

    .line 51
    .line 52
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    sget-object v6, LH/m0;->PreEnter:LH/m0;

    .line 57
    .line 58
    if-ne v5, v6, :cond_4

    .line 59
    .line 60
    invoke-virtual {v0}, LH/M0;->a()LH/f1;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    iget-object v5, v5, LH/f1;->d:LH/V0;

    .line 65
    .line 66
    if-eqz v5, :cond_2

    .line 67
    .line 68
    new-instance v6, LV0/l0;

    .line 69
    .line 70
    iget-wide v7, v5, LH/V0;->b:J

    .line 71
    .line 72
    invoke-direct {v6, v7, v8}, LV0/l0;-><init>(J)V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_2
    invoke-virtual {v2}, LH/O0;->a()LH/f1;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    iget-object v5, v5, LH/f1;->d:LH/V0;

    .line 81
    .line 82
    if-eqz v5, :cond_3

    .line 83
    .line 84
    new-instance v6, LV0/l0;

    .line 85
    .line 86
    iget-wide v7, v5, LH/V0;->b:J

    .line 87
    .line 88
    invoke-direct {v6, v7, v8}, LV0/l0;-><init>(J)V

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_3
    move-object v6, v3

    .line 93
    goto :goto_2

    .line 94
    :cond_4
    invoke-virtual {v2}, LH/O0;->a()LH/f1;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    iget-object v5, v5, LH/f1;->d:LH/V0;

    .line 99
    .line 100
    if-eqz v5, :cond_5

    .line 101
    .line 102
    new-instance v6, LV0/l0;

    .line 103
    .line 104
    iget-wide v7, v5, LH/V0;->b:J

    .line 105
    .line 106
    invoke-direct {v6, v7, v8}, LV0/l0;-><init>(J)V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_5
    invoke-virtual {v0}, LH/M0;->a()LH/f1;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    iget-object v5, v5, LH/f1;->d:LH/V0;

    .line 115
    .line 116
    if-eqz v5, :cond_3

    .line 117
    .line 118
    new-instance v6, LV0/l0;

    .line 119
    .line 120
    iget-wide v7, v5, LH/V0;->b:J

    .line 121
    .line 122
    invoke-direct {v6, v7, v8}, LV0/l0;-><init>(J)V

    .line 123
    .line 124
    .line 125
    :goto_2
    iget-object p0, p0, LH/o0;->f:LI/C0$a;

    .line 126
    .line 127
    if-eqz p0, :cond_6

    .line 128
    .line 129
    new-instance v3, LH/w0;

    .line 130
    .line 131
    invoke-direct {v3, v6, v0, v2}, LH/w0;-><init>(LV0/l0;LH/M0;LH/O0;)V

    .line 132
    .line 133
    .line 134
    sget-object v0, LH/v0;->a:LH/v0;

    .line 135
    .line 136
    invoke-virtual {p0, v0, v3}, LI/C0$a;->a(Loi/l;Loi/l;)LI/C0$a$a;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    :cond_6
    new-instance p0, LH/s0;

    .line 141
    .line 142
    invoke-direct {p0, v1, v4, v3}, LH/s0;-><init>(LI/C0$a$a;LI/C0$a$a;LI/C0$a$a;)V

    .line 143
    .line 144
    .line 145
    return-object p0
.end method
