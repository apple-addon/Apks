.class public final Lt1/c;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lo1/j;Loi/a;Lgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    const-string v0, "visitAncestors called on an unattached node"

    .line 21
    .line 22
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 30
    .line 31
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    :goto_0
    const/4 v2, 0x0

    .line 36
    if-eqz v1, :cond_c

    .line 37
    .line 38
    iget-object v3, v1, Lo1/E;->i0:Lo1/b0;

    .line 39
    .line 40
    iget-object v3, v3, Lo1/b0;->f:LO0/i$c;

    .line 41
    .line 42
    iget v3, v3, LO0/i$c;->d:I

    .line 43
    .line 44
    const/high16 v4, 0x80000

    .line 45
    .line 46
    and-int/2addr v3, v4

    .line 47
    if-eqz v3, :cond_a

    .line 48
    .line 49
    :goto_1
    if-eqz v0, :cond_a

    .line 50
    .line 51
    iget v3, v0, LO0/i$c;->c:I

    .line 52
    .line 53
    and-int/2addr v3, v4

    .line 54
    if-eqz v3, :cond_9

    .line 55
    .line 56
    move-object v3, v0

    .line 57
    move-object v5, v2

    .line 58
    :goto_2
    if-eqz v3, :cond_9

    .line 59
    .line 60
    instance-of v6, v3, Lt1/a;

    .line 61
    .line 62
    if-eqz v6, :cond_2

    .line 63
    .line 64
    move-object v2, v3

    .line 65
    goto :goto_5

    .line 66
    :cond_2
    iget v6, v3, LO0/i$c;->c:I

    .line 67
    .line 68
    and-int/2addr v6, v4

    .line 69
    if-eqz v6, :cond_8

    .line 70
    .line 71
    instance-of v6, v3, Lo1/m;

    .line 72
    .line 73
    if-eqz v6, :cond_8

    .line 74
    .line 75
    move-object v6, v3

    .line 76
    check-cast v6, Lo1/m;

    .line 77
    .line 78
    iget-object v6, v6, Lo1/m;->M:LO0/i$c;

    .line 79
    .line 80
    const/4 v7, 0x0

    .line 81
    move v8, v7

    .line 82
    :goto_3
    const/4 v9, 0x1

    .line 83
    if-eqz v6, :cond_7

    .line 84
    .line 85
    iget v10, v6, LO0/i$c;->c:I

    .line 86
    .line 87
    and-int/2addr v10, v4

    .line 88
    if-eqz v10, :cond_6

    .line 89
    .line 90
    add-int/lit8 v8, v8, 0x1

    .line 91
    .line 92
    if-ne v8, v9, :cond_3

    .line 93
    .line 94
    move-object v3, v6

    .line 95
    goto :goto_4

    .line 96
    :cond_3
    if-nez v5, :cond_4

    .line 97
    .line 98
    new-instance v5, LB0/c;

    .line 99
    .line 100
    const/16 v9, 0x10

    .line 101
    .line 102
    new-array v9, v9, [LO0/i$c;

    .line 103
    .line 104
    invoke-direct {v5, v7, v9}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_4
    if-eqz v3, :cond_5

    .line 108
    .line 109
    invoke-virtual {v5, v3}, LB0/c;->e(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    move-object v3, v2

    .line 113
    :cond_5
    invoke-virtual {v5, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    :cond_6
    :goto_4
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_7
    if-ne v8, v9, :cond_8

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_8
    invoke-static {v5}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    goto :goto_2

    .line 127
    :cond_9
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_a
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    if-eqz v1, :cond_b

    .line 135
    .line 136
    iget-object v0, v1, Lo1/E;->i0:Lo1/b0;

    .line 137
    .line 138
    if-eqz v0, :cond_b

    .line 139
    .line 140
    iget-object v0, v0, Lo1/b0;->e:Lo1/I0;

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_b
    move-object v0, v2

    .line 144
    goto :goto_0

    .line 145
    :cond_c
    :goto_5
    check-cast v2, Lt1/a;

    .line 146
    .line 147
    if-nez v2, :cond_d

    .line 148
    .line 149
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0

    .line 152
    :cond_d
    invoke-static {p0}, Lo1/k;->f(Lo1/j;)Lo1/d0;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    new-instance v0, Lt1/b;

    .line 157
    .line 158
    invoke-direct {v0, p1, p0}, Lt1/b;-><init>(Loi/a;Lo1/d0;)V

    .line 159
    .line 160
    .line 161
    invoke-interface {v2, p0, v0, p2}, Lt1/a;->Y1(Lo1/d0;Lt1/b;Lgi/c;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 166
    .line 167
    if-ne p0, p1, :cond_e

    .line 168
    .line 169
    return-object p0

    .line 170
    :cond_e
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 171
    .line 172
    return-object p0
.end method
