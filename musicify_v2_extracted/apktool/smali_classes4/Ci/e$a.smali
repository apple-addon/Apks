.class public final LCi/e$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LCi/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(LCi/b;Z)LCi/e;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "functionClass"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v2, LCi/e;

    .line 9
    .line 10
    sget-object v1, LEi/b$a;->DECLARATION:LEi/b$a;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    move/from16 v4, p1

    .line 14
    .line 15
    invoke-direct {v2, v0, v3, v1, v4}, LCi/e;-><init>(LEi/k;LCi/e;LEi/b$a;Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, LHi/d;->H0()LEi/X;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    sget-object v14, Lbi/x;->a:Lbi/x;

    .line 23
    .line 24
    iget-object v0, v0, LCi/b;->l:Ljava/util/List;

    .line 25
    .line 26
    move-object v3, v0

    .line 27
    check-cast v3, Ljava/lang/Iterable;

    .line 28
    .line 29
    new-instance v4, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_0

    .line 43
    .line 44
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    move-object v6, v5

    .line 49
    check-cast v6, LEi/g0;

    .line 50
    .line 51
    invoke-interface {v6}, LEi/g0;->B()Luj/p0;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    sget-object v7, Luj/p0;->IN_VARIANCE:Luj/p0;

    .line 56
    .line 57
    if-ne v6, v7, :cond_0

    .line 58
    .line 59
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-static {v4}, Lbi/v;->T0(Ljava/lang/Iterable;)Lbi/B;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    new-instance v15, Ljava/util/ArrayList;

    .line 68
    .line 69
    const/16 v4, 0xa

    .line 70
    .line 71
    invoke-static {v3, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    invoke-direct {v15, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3}, Lbi/B;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v16

    .line 82
    :goto_1
    move-object/from16 v3, v16

    .line 83
    .line 84
    check-cast v3, Lbi/C;

    .line 85
    .line 86
    iget-object v4, v3, Lbi/C;->a:Ljava/util/Iterator;

    .line 87
    .line 88
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    if-eqz v4, :cond_3

    .line 93
    .line 94
    invoke-virtual {v3}, Lbi/C;->next()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    check-cast v3, Lbi/A;

    .line 99
    .line 100
    iget v5, v3, Lbi/A;->a:I

    .line 101
    .line 102
    iget-object v3, v3, Lbi/A;->b:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v3, LEi/g0;

    .line 105
    .line 106
    invoke-interface {v3}, LEi/k;->getName()Ldj/f;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    invoke-virtual {v4}, Ldj/f;->e()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    const-string v6, "asString(...)"

    .line 115
    .line 116
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    const-string v6, "T"

    .line 120
    .line 121
    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    if-eqz v6, :cond_1

    .line 126
    .line 127
    const-string v4, "instance"

    .line 128
    .line 129
    :goto_2
    move-object v6, v3

    .line 130
    move-object v3, v2

    .line 131
    goto :goto_3

    .line 132
    :cond_1
    const-string v6, "E"

    .line 133
    .line 134
    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    if-eqz v6, :cond_2

    .line 139
    .line 140
    const-string v4, "receiver"

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_2
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 144
    .line 145
    invoke-virtual {v4, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    const-string v6, "toLowerCase(...)"

    .line 150
    .line 151
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :goto_3
    new-instance v2, LHi/e0;

    .line 156
    .line 157
    move-object v7, v6

    .line 158
    sget-object v6, LFi/g$a;->a:LFi/g$a$a;

    .line 159
    .line 160
    invoke-static {v4}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    invoke-interface {v7}, LEi/h;->m()Luj/H;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    const-string v7, "getDefaultType(...)"

    .line 169
    .line 170
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    sget-object v13, LEi/b0;->a:LEi/b0$a;

    .line 174
    .line 175
    const/4 v9, 0x0

    .line 176
    const/4 v10, 0x0

    .line 177
    move-object v7, v4

    .line 178
    const/4 v4, 0x0

    .line 179
    const/4 v11, 0x0

    .line 180
    const/4 v12, 0x0

    .line 181
    invoke-direct/range {v2 .. v13}, LHi/e0;-><init>(LEi/a;LEi/n0;ILFi/g;Ldj/f;Luj/z;ZZZLuj/z;LEi/b0;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-object v2, v3

    .line 188
    goto :goto_1

    .line 189
    :cond_3
    move-object v3, v2

    .line 190
    invoke-static {v0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    check-cast v0, LEi/g0;

    .line 195
    .line 196
    invoke-interface {v0}, LEi/h;->m()Luj/H;

    .line 197
    .line 198
    .line 199
    move-result-object v8

    .line 200
    sget-object v9, LEi/B;->ABSTRACT:LEi/B;

    .line 201
    .line 202
    sget-object v10, LEi/q;->e:LEi/q$h;

    .line 203
    .line 204
    const/4 v3, 0x0

    .line 205
    move-object v6, v14

    .line 206
    move-object v4, v1

    .line 207
    move-object v5, v14

    .line 208
    move-object v7, v15

    .line 209
    invoke-virtual/range {v2 .. v10}, LHi/X;->Z0(LHi/W;LEi/X;Ljava/util/List;Ljava/util/List;Ljava/util/List;Luj/z;LEi/B;LEi/r;)LHi/X;

    .line 210
    .line 211
    .line 212
    move-object v3, v2

    .line 213
    const/4 v0, 0x1

    .line 214
    iput-boolean v0, v3, LHi/D;->Z:Z

    .line 215
    .line 216
    return-object v3
.end method
