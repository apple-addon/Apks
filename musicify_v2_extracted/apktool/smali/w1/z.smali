.class public final Lw1/z;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lo1/E;Z)Lw1/y;
    .locals 9

    .line 1
    iget-object v0, p0, Lo1/E;->i0:Lo1/b0;

    .line 2
    .line 3
    iget-object v0, v0, Lo1/b0;->f:LO0/i$c;

    .line 4
    .line 5
    iget v1, v0, LO0/i$c;->d:I

    .line 6
    .line 7
    and-int/lit8 v1, v1, 0x8

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_8

    .line 11
    .line 12
    :goto_0
    if-eqz v0, :cond_8

    .line 13
    .line 14
    iget v1, v0, LO0/i$c;->c:I

    .line 15
    .line 16
    and-int/lit8 v1, v1, 0x8

    .line 17
    .line 18
    if-eqz v1, :cond_7

    .line 19
    .line 20
    move-object v1, v0

    .line 21
    move-object v3, v2

    .line 22
    :goto_1
    if-eqz v1, :cond_7

    .line 23
    .line 24
    instance-of v4, v1, Lo1/G0;

    .line 25
    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    move-object v2, v1

    .line 29
    goto :goto_4

    .line 30
    :cond_0
    iget v4, v1, LO0/i$c;->c:I

    .line 31
    .line 32
    and-int/lit8 v4, v4, 0x8

    .line 33
    .line 34
    if-eqz v4, :cond_6

    .line 35
    .line 36
    instance-of v4, v1, Lo1/m;

    .line 37
    .line 38
    if-eqz v4, :cond_6

    .line 39
    .line 40
    move-object v4, v1

    .line 41
    check-cast v4, Lo1/m;

    .line 42
    .line 43
    iget-object v4, v4, Lo1/m;->M:LO0/i$c;

    .line 44
    .line 45
    const/4 v5, 0x0

    .line 46
    move v6, v5

    .line 47
    :goto_2
    const/4 v7, 0x1

    .line 48
    if-eqz v4, :cond_5

    .line 49
    .line 50
    iget v8, v4, LO0/i$c;->c:I

    .line 51
    .line 52
    and-int/lit8 v8, v8, 0x8

    .line 53
    .line 54
    if-eqz v8, :cond_4

    .line 55
    .line 56
    add-int/lit8 v6, v6, 0x1

    .line 57
    .line 58
    if-ne v6, v7, :cond_1

    .line 59
    .line 60
    move-object v1, v4

    .line 61
    goto :goto_3

    .line 62
    :cond_1
    if-nez v3, :cond_2

    .line 63
    .line 64
    new-instance v3, LB0/c;

    .line 65
    .line 66
    const/16 v7, 0x10

    .line 67
    .line 68
    new-array v7, v7, [LO0/i$c;

    .line 69
    .line 70
    invoke-direct {v3, v5, v7}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    if-eqz v1, :cond_3

    .line 74
    .line 75
    invoke-virtual {v3, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    move-object v1, v2

    .line 79
    :cond_3
    invoke-virtual {v3, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    :cond_4
    :goto_3
    iget-object v4, v4, LO0/i$c;->f:LO0/i$c;

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_5
    if-ne v6, v7, :cond_6

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_6
    invoke-static {v3}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    goto :goto_1

    .line 93
    :cond_7
    iget v1, v0, LO0/i$c;->d:I

    .line 94
    .line 95
    and-int/lit8 v1, v1, 0x8

    .line 96
    .line 97
    if-eqz v1, :cond_8

    .line 98
    .line 99
    iget-object v0, v0, LO0/i$c;->f:LO0/i$c;

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_8
    :goto_4
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    check-cast v2, Lo1/G0;

    .line 106
    .line 107
    invoke-interface {v2}, Lo1/j;->g()LO0/i$c;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {p0}, Lo1/E;->u()Lw1/q;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    if-nez v1, :cond_9

    .line 116
    .line 117
    new-instance v1, Lw1/q;

    .line 118
    .line 119
    invoke-direct {v1}, Lw1/q;-><init>()V

    .line 120
    .line 121
    .line 122
    :cond_9
    new-instance v2, Lw1/y;

    .line 123
    .line 124
    invoke-direct {v2, v0, p1, p0, v1}, Lw1/y;-><init>(LO0/i$c;ZLo1/E;Lw1/q;)V

    .line 125
    .line 126
    .line 127
    return-object v2
.end method
