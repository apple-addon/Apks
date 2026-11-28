.class public final Lk8/x0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LH0/h;Lz0/n;I)V
    .locals 12

    .line 1
    const v0, -0x16581bec

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v8

    .line 8
    and-int/lit8 p2, p3, 0x6

    .line 9
    .line 10
    if-nez p2, :cond_1

    .line 11
    .line 12
    invoke-virtual {v8, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    const/4 p2, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p2, 0x2

    .line 21
    :goto_0
    or-int/2addr p2, p3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p2, p3

    .line 24
    :goto_1
    and-int/lit8 p2, p2, 0x13

    .line 25
    .line 26
    const/16 v0, 0x12

    .line 27
    .line 28
    if-ne p2, v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    if-nez p2, :cond_2

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_4

    .line 41
    .line 42
    :cond_3
    :goto_2
    const/high16 p2, 0x3f800000    # 1.0f

    .line 43
    .line 44
    invoke-static {p0, p2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 49
    .line 50
    invoke-virtual {v8, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Lbc/l;

    .line 55
    .line 56
    iget v1, v1, Lbc/l;->b:F

    .line 57
    .line 58
    invoke-static {p2, v1}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    const-string v1, "concert_hub_filter_bottom_sheet_options"

    .line 63
    .line 64
    invoke-static {p2, v1, v8}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    sget-object v1, LO0/c$a;->a:LO0/e;

    .line 69
    .line 70
    const/4 v2, 0x0

    .line 71
    invoke-static {v1, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    iget-wide v2, v8, Lz0/q;->T:J

    .line 76
    .line 77
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-static {p2, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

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
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 97
    .line 98
    .line 99
    iget-boolean v5, v8, Lz0/q;->S:Z

    .line 100
    .line 101
    if-eqz v5, :cond_4

    .line 102
    .line 103
    invoke-virtual {v8, v4}, Lz0/q;->H(Loi/a;)V

    .line 104
    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_4
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 108
    .line 109
    .line 110
    :goto_3
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 111
    .line 112
    invoke-static {v1, v4, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 113
    .line 114
    .line 115
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 116
    .line 117
    invoke-static {v3, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 118
    .line 119
    .line 120
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 125
    .line 126
    invoke-static {v8, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 127
    .line 128
    .line 129
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 130
    .line 131
    invoke-static {v8, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 132
    .line 133
    .line 134
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 135
    .line 136
    invoke-static {p2, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 137
    .line 138
    .line 139
    sget-object p2, LS/e;->a:LS/e$k;

    .line 140
    .line 141
    invoke-virtual {v8, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    check-cast p2, Lbc/l;

    .line 146
    .line 147
    iget p2, p2, Lbc/l;->e:F

    .line 148
    .line 149
    invoke-static {p2}, LS/e;->g(F)LS/e$j;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    new-instance p2, Lk8/w0;

    .line 154
    .line 155
    invoke-direct {p2, p1}, Lk8/w0;-><init>(LH0/h;)V

    .line 156
    .line 157
    .line 158
    const v0, 0xbed5209

    .line 159
    .line 160
    .line 161
    const/4 v11, 0x1

    .line 162
    invoke-static {v0, v11, p2, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    const/4 v5, 0x0

    .line 167
    const/4 v6, 0x0

    .line 168
    const/4 v1, 0x0

    .line 169
    const/4 v3, 0x0

    .line 170
    const/4 v4, 0x0

    .line 171
    const/high16 v9, 0x180000

    .line 172
    .line 173
    const/16 v10, 0x3d

    .line 174
    .line 175
    invoke-static/range {v1 .. v10}, LS/S;->b(LO0/i;LS/e$e;LS/e$m;LO0/e$b;IILH0/h;Lz0/n;II)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v8, v11}, Lz0/q;->Y(Z)V

    .line 179
    .line 180
    .line 181
    :goto_4
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 182
    .line 183
    .line 184
    move-result-object p2

    .line 185
    if-eqz p2, :cond_5

    .line 186
    .line 187
    new-instance v0, Lk8/v0;

    .line 188
    .line 189
    invoke-direct {v0, p0, p1, p3}, Lk8/v0;-><init>(LO0/i;LH0/h;I)V

    .line 190
    .line 191
    .line 192
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 193
    .line 194
    :cond_5
    return-void
.end method
