.class public final Lmh/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lmh/a;


# instance fields
.field public final a:Lmh/k;


# direct methods
.method public constructor <init>(Lmh/k;)V
    .locals 1

    .line 1
    const-string v0, "node"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lmh/V;->a:Lmh/k;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LX0/c;)V
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lmh/m;->a:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v4, p0, Lmh/V;->a:Lmh/k;

    .line 5
    .line 6
    const-string v1, "<this>"

    .line 7
    .line 8
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, v4, Lmh/k;->g0:Lmh/z;

    .line 12
    .line 13
    invoke-virtual {v1}, Lmh/z;->a()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x0

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v1, v3

    .line 22
    :goto_0
    if-nez v1, :cond_2

    .line 23
    .line 24
    iget-object v1, v4, Lmh/k;->V:Lmh/x;

    .line 25
    .line 26
    iget-object v1, v1, Lmh/x;->e:Lmh/z;

    .line 27
    .line 28
    invoke-virtual {v1}, Lmh/z;->a()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move-object v1, v3

    .line 36
    :goto_1
    if-nez v1, :cond_2

    .line 37
    .line 38
    iget-object v1, v4, Lmh/k;->U:Lmh/x;

    .line 39
    .line 40
    iget-object v1, v1, Lmh/x;->e:Lmh/z;

    .line 41
    .line 42
    :cond_2
    invoke-virtual {v1}, Lmh/z;->a()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    move-object v1, v3

    .line 50
    :goto_2
    const/high16 v2, 0x3f800000    # 1.0f

    .line 51
    .line 52
    if-nez v1, :cond_9

    .line 53
    .line 54
    invoke-static {v4}, Lmh/m;->h(Lmh/k;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {v1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lmh/z;

    .line 63
    .line 64
    if-eqz v1, :cond_8

    .line 65
    .line 66
    invoke-static {v4}, Lmh/m;->f(Lmh/k;)F

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    if-nez v6, :cond_4

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_4
    const/4 v5, 0x0

    .line 78
    int-to-float v5, v5

    .line 79
    :goto_3
    iget-object v6, v1, Lmh/z;->c:LV0/v;

    .line 80
    .line 81
    if-eqz v6, :cond_5

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_5
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    if-nez v7, :cond_6

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_6
    sget v5, Lmh/i;->a:F

    .line 92
    .line 93
    :goto_4
    int-to-float v7, v0

    .line 94
    const/16 v8, 0x48

    .line 95
    .line 96
    int-to-float v8, v8

    .line 97
    div-float/2addr v5, v8

    .line 98
    add-float/2addr v5, v7

    .line 99
    iget-wide v7, v1, Lmh/z;->a:J

    .line 100
    .line 101
    invoke-static {v7, v8}, LV0/y;->d(J)F

    .line 102
    .line 103
    .line 104
    move-result v9

    .line 105
    mul-float/2addr v9, v5

    .line 106
    cmpl-float v5, v9, v2

    .line 107
    .line 108
    if-lez v5, :cond_7

    .line 109
    .line 110
    move v9, v2

    .line 111
    :cond_7
    invoke-static {v7, v8, v9}, LV0/y;->b(JF)J

    .line 112
    .line 113
    .line 114
    move-result-wide v7

    .line 115
    new-instance v5, Lmh/z;

    .line 116
    .line 117
    iget v1, v1, Lmh/z;->b:I

    .line 118
    .line 119
    invoke-direct {v5, v7, v8, v1, v6}, Lmh/z;-><init>(JILV0/v;)V

    .line 120
    .line 121
    .line 122
    move-object v1, v5

    .line 123
    goto :goto_5

    .line 124
    :cond_8
    move-object v1, v3

    .line 125
    :goto_5
    if-nez v1, :cond_9

    .line 126
    .line 127
    return-void

    .line 128
    :cond_9
    iget v5, v4, Lmh/k;->h0:F

    .line 129
    .line 130
    cmpg-float v2, v5, v2

    .line 131
    .line 132
    if-gez v2, :cond_a

    .line 133
    .line 134
    sget-object v2, Lp1/o0;->g:Lz0/E1;

    .line 135
    .line 136
    invoke-static {v4, v2}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    check-cast v2, LV0/I;

    .line 141
    .line 142
    invoke-interface {v2}, LV0/I;->c()LY0/e;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    :try_start_0
    const-string v4, "layer"

    .line 147
    .line 148
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v3, v5}, LY0/e;->h(F)V

    .line 152
    .line 153
    .line 154
    new-instance v4, Lcom/apple/android/music/common/views/E;

    .line 155
    .line 156
    invoke-direct {v4, v1, v0, p0}, Lcom/apple/android/music/common/views/E;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    invoke-static {p1, v3, v4}, LX0/e;->t0(LX0/c;LY0/e;Loi/l;)V

    .line 160
    .line 161
    .line 162
    invoke-static {p1, v3}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 163
    .line 164
    .line 165
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 166
    .line 167
    invoke-interface {v2, v3}, LV0/I;->a(LY0/e;)V

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :catchall_0
    move-exception v0

    .line 172
    move-object p0, v0

    .line 173
    invoke-interface {v2, v3}, LV0/I;->a(LY0/e;)V

    .line 174
    .line 175
    .line 176
    throw p0

    .line 177
    :cond_a
    iget-object p0, v4, Lmh/k;->i0:Lmh/q$a;

    .line 178
    .line 179
    if-eqz p0, :cond_b

    .line 180
    .line 181
    invoke-static {p0}, Lmh/f;->a(Lmh/q;)LV0/v;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    :cond_b
    move-object v9, v3

    .line 186
    invoke-interface {p1}, LX0/e;->c()J

    .line 187
    .line 188
    .line 189
    move-result-wide v7

    .line 190
    const-wide/16 v5, 0x0

    .line 191
    .line 192
    move-object v2, p1

    .line 193
    move-object v3, v1

    .line 194
    invoke-static/range {v2 .. v9}, Lmh/d;->c(LX0/e;Lmh/z;Lo1/h;JJLV0/v;)V

    .line 195
    .line 196
    .line 197
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    return-void
.end method
