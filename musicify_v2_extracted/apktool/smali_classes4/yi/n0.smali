.class public final Lyi/n0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ldj/b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ldj/c;

    .line 2
    .line 3
    const-string v1, "java.lang.Void"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ldj/b;

    .line 9
    .line 10
    invoke-virtual {v0}, Ldj/c;->b()Ldj/c;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iget-object v0, v0, Ldj/c;->a:Ldj/d;

    .line 15
    .line 16
    invoke-virtual {v0}, Ldj/d;->f()Ldj/f;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {v1, v2, v0}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lyi/n0;->a:Ldj/b;

    .line 24
    .line 25
    return-void
.end method

.method public static a(LEi/v;)Lyi/j$e;
    .locals 4

    .line 1
    new-instance v0, Lyi/j$e;

    .line 2
    .line 3
    new-instance v1, Lcj/d$b;

    .line 4
    .line 5
    invoke-static {p0}, LNi/J;->a(LEi/v;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-nez v2, :cond_2

    .line 10
    .line 11
    instance-of v2, p0, LEi/V;

    .line 12
    .line 13
    const-string v3, "asString(...)"

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-static {p0}, Lkj/d;->k(LEi/b;)LEi/b;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2}, LEi/k;->getName()Ldj/f;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2}, Ldj/f;->e()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v2}, LNi/A;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    instance-of v2, p0, LEi/W;

    .line 38
    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    invoke-static {p0}, Lkj/d;->k(LEi/b;)LEi/b;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-interface {v2}, LEi/k;->getName()Ldj/f;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2}, Ldj/f;->e()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v2}, LNi/A;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    invoke-interface {p0}, LEi/k;->getName()Ldj/f;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2}, Ldj/f;->e()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    :cond_2
    :goto_0
    const/4 v3, 0x1

    .line 73
    invoke-static {p0, v3}, LWi/y;->a(LEi/v;I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-direct {v1, v2, p0}, Lcj/d$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-direct {v0, v1}, Lyi/j$e;-><init>(Lcj/d$b;)V

    .line 81
    .line 82
    .line 83
    return-object v0
.end method

.method public static b(LEi/U;)Lyi/l;
    .locals 6

    .line 1
    const-string v0, "possiblyOverriddenProperty"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lgj/h;->t(LEi/b;)LEi/b;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, LEi/U;

    .line 11
    .line 12
    invoke-interface {p0}, LEi/U;->a()LEi/U;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string p0, "getOriginal(...)"

    .line 17
    .line 18
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    instance-of p0, v1, Lsj/u;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    move-object p0, v1

    .line 27
    check-cast p0, Lsj/u;

    .line 28
    .line 29
    sget-object v2, Lbj/a;->d:Lej/h$f;

    .line 30
    .line 31
    const-string v3, "propertySignature"

    .line 32
    .line 33
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    move-object v3, v2

    .line 37
    iget-object v2, p0, Lsj/u;->c0:LYi/m;

    .line 38
    .line 39
    invoke-static {v2, v3}, Laj/e;->a(Lej/h$d;Lej/h$f;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Lbj/a$c;

    .line 44
    .line 45
    if-eqz v3, :cond_a

    .line 46
    .line 47
    new-instance v0, Lyi/l$c;

    .line 48
    .line 49
    iget-object v4, p0, Lsj/u;->d0:Laj/c;

    .line 50
    .line 51
    iget-object v5, p0, Lsj/u;->e0:Laj/g;

    .line 52
    .line 53
    invoke-direct/range {v0 .. v5}, Lyi/l$c;-><init>(LEi/U;LYi/m;Lbj/a$c;Laj/c;Laj/g;)V

    .line 54
    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_0
    instance-of p0, v1, LPi/f;

    .line 58
    .line 59
    if-eqz p0, :cond_a

    .line 60
    .line 61
    move-object p0, v1

    .line 62
    check-cast p0, LPi/f;

    .line 63
    .line 64
    invoke-virtual {p0}, LHi/t;->h()LEi/b0;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    instance-of v3, v2, LTi/a;

    .line 69
    .line 70
    if-eqz v3, :cond_1

    .line 71
    .line 72
    check-cast v2, LTi/a;

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    move-object v2, v0

    .line 76
    :goto_0
    if-eqz v2, :cond_2

    .line 77
    .line 78
    invoke-interface {v2}, LTi/a;->a()LKi/x;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    goto :goto_1

    .line 83
    :cond_2
    move-object v2, v0

    .line 84
    :goto_1
    instance-of v3, v2, LKi/z;

    .line 85
    .line 86
    if-eqz v3, :cond_3

    .line 87
    .line 88
    new-instance p0, Lyi/l$a;

    .line 89
    .line 90
    check-cast v2, LKi/z;

    .line 91
    .line 92
    iget-object v0, v2, LKi/z;->a:Ljava/lang/reflect/Field;

    .line 93
    .line 94
    invoke-direct {p0, v0}, Lyi/l$a;-><init>(Ljava/lang/reflect/Field;)V

    .line 95
    .line 96
    .line 97
    return-object p0

    .line 98
    :cond_3
    instance-of v3, v2, LKi/C;

    .line 99
    .line 100
    if-eqz v3, :cond_9

    .line 101
    .line 102
    new-instance v1, Lyi/l$b;

    .line 103
    .line 104
    check-cast v2, LKi/C;

    .line 105
    .line 106
    iget-object v2, v2, LKi/C;->a:Ljava/lang/reflect/Method;

    .line 107
    .line 108
    iget-object p0, p0, LHi/T;->Z:LHi/V;

    .line 109
    .line 110
    if-eqz p0, :cond_4

    .line 111
    .line 112
    invoke-virtual {p0}, LHi/t;->h()LEi/b0;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    goto :goto_2

    .line 117
    :cond_4
    move-object p0, v0

    .line 118
    :goto_2
    instance-of v3, p0, LTi/a;

    .line 119
    .line 120
    if-eqz v3, :cond_5

    .line 121
    .line 122
    check-cast p0, LTi/a;

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_5
    move-object p0, v0

    .line 126
    :goto_3
    if-eqz p0, :cond_6

    .line 127
    .line 128
    invoke-interface {p0}, LTi/a;->a()LKi/x;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    goto :goto_4

    .line 133
    :cond_6
    move-object p0, v0

    .line 134
    :goto_4
    instance-of v3, p0, LKi/C;

    .line 135
    .line 136
    if-eqz v3, :cond_7

    .line 137
    .line 138
    check-cast p0, LKi/C;

    .line 139
    .line 140
    goto :goto_5

    .line 141
    :cond_7
    move-object p0, v0

    .line 142
    :goto_5
    if-eqz p0, :cond_8

    .line 143
    .line 144
    iget-object v0, p0, LKi/C;->a:Ljava/lang/reflect/Method;

    .line 145
    .line 146
    :cond_8
    invoke-direct {v1, v2, v0}, Lyi/l$b;-><init>(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    .line 147
    .line 148
    .line 149
    return-object v1

    .line 150
    :cond_9
    new-instance p0, Lyi/h0;

    .line 151
    .line 152
    new-instance v0, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    const-string v3, "Incorrect resolution sequence for Java field "

    .line 155
    .line 156
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    const-string v1, " (source = "

    .line 163
    .line 164
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const/16 v1, 0x29

    .line 171
    .line 172
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-direct {p0, v0}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    throw p0

    .line 183
    :cond_a
    invoke-interface {v1}, LEi/U;->getGetter()LHi/U;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    invoke-static {p0}, Lyi/n0;->a(LEi/v;)Lyi/j$e;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    invoke-interface {v1}, LEi/U;->e()LEi/W;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    if-eqz v1, :cond_b

    .line 199
    .line 200
    invoke-static {v1}, Lyi/n0;->a(LEi/v;)Lyi/j$e;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    :cond_b
    new-instance v1, Lyi/l$d;

    .line 205
    .line 206
    invoke-direct {v1, p0, v0}, Lyi/l$d;-><init>(Lyi/j$e;Lyi/j$e;)V

    .line 207
    .line 208
    .line 209
    return-object v1
.end method

.method public static c(LEi/v;)Lyi/j;
    .locals 8

    .line 1
    const-string v0, "possiblySubstitutedFunction"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lgj/h;->t(LEi/b;)LEi/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, LEi/v;

    .line 11
    .line 12
    invoke-interface {v0}, LEi/v;->a()LEi/v;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "getOriginal(...)"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    instance-of v1, v0, Lsj/b;

    .line 22
    .line 23
    if-eqz v1, :cond_9

    .line 24
    .line 25
    move-object v1, v0

    .line 26
    check-cast v1, Lsj/p;

    .line 27
    .line 28
    invoke-interface {v1}, Lsj/p;->d0()Lej/p;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    instance-of v3, v2, LYi/h;

    .line 33
    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    sget-object v3, Lcj/h;->a:Lej/f;

    .line 37
    .line 38
    move-object v3, v2

    .line 39
    check-cast v3, LYi/h;

    .line 40
    .line 41
    invoke-interface {v1}, Lsj/p;->I()Laj/c;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-interface {v1}, Lsj/p;->G()Laj/g;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-static {v3, v4, v5}, Lcj/h;->c(LYi/h;Laj/c;Laj/g;)Lcj/d$b;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    if-eqz v3, :cond_0

    .line 54
    .line 55
    new-instance p0, Lyi/j$e;

    .line 56
    .line 57
    invoke-direct {p0, v3}, Lyi/j$e;-><init>(Lcj/d$b;)V

    .line 58
    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_0
    instance-of v3, v2, LYi/c;

    .line 62
    .line 63
    if-eqz v3, :cond_8

    .line 64
    .line 65
    sget-object v3, Lcj/h;->a:Lej/f;

    .line 66
    .line 67
    check-cast v2, LYi/c;

    .line 68
    .line 69
    invoke-interface {v1}, Lsj/p;->I()Laj/c;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-interface {v1}, Lsj/p;->G()Laj/g;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-static {v2, v3, v1}, Lcj/h;->a(LYi/c;Laj/c;Laj/g;)Lcj/d$b;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-eqz v1, :cond_8

    .line 82
    .line 83
    invoke-interface {p0}, LEi/k;->d()LEi/k;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const-string v2, "getContainingDeclaration(...)"

    .line 88
    .line 89
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v0}, Lgj/j;->b(LEi/k;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_1

    .line 97
    .line 98
    new-instance p0, Lyi/j$e;

    .line 99
    .line 100
    invoke-direct {p0, v1}, Lyi/j$e;-><init>(Lcj/d$b;)V

    .line 101
    .line 102
    .line 103
    return-object p0

    .line 104
    :cond_1
    invoke-interface {p0}, LEi/k;->d()LEi/k;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-static {v0}, Lgj/j;->d(LEi/k;)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_7

    .line 116
    .line 117
    check-cast p0, LEi/j;

    .line 118
    .line 119
    invoke-interface {p0}, LEi/j;->a0()Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    const/4 v2, 0x0

    .line 124
    const-string v3, ")V"

    .line 125
    .line 126
    const-string v4, "constructor-impl"

    .line 127
    .line 128
    const-string v5, "Invalid signature: "

    .line 129
    .line 130
    iget-object v6, v1, Lcj/d$b;->a:Ljava/lang/String;

    .line 131
    .line 132
    iget-object v7, v1, Lcj/d$b;->b:Ljava/lang/String;

    .line 133
    .line 134
    if-eqz v0, :cond_3

    .line 135
    .line 136
    invoke-static {v6, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result p0

    .line 140
    if-eqz p0, :cond_2

    .line 141
    .line 142
    invoke-static {v7, v3, v2}, LGj/w;->x(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    if-eqz p0, :cond_2

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 150
    .line 151
    invoke-direct {p0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 162
    .line 163
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw v0

    .line 171
    :cond_3
    invoke-static {v6, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-eqz v0, :cond_6

    .line 176
    .line 177
    invoke-interface {p0}, LEi/j;->b0()LEi/e;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    const-string v0, "getConstructedClass(...)"

    .line 182
    .line 183
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-static {p0}, Lkj/d;->f(LEi/h;)Ldj/b;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p0}, Ldj/b;->b()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    invoke-static {p0}, Lcj/b;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    invoke-static {v7, v3, v2}, LGj/w;->x(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-eqz v0, :cond_4

    .line 206
    .line 207
    new-instance v0, Ljava/lang/StringBuilder;

    .line 208
    .line 209
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 210
    .line 211
    .line 212
    const-string v1, "V"

    .line 213
    .line 214
    invoke-static {v7, v1}, LGj/A;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    const-string v0, "name"

    .line 229
    .line 230
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    const-string v0, "desc"

    .line 234
    .line 235
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    new-instance v1, Lcj/d$b;

    .line 239
    .line 240
    invoke-direct {v1, v6, p0}, Lcj/d$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    goto :goto_0

    .line 244
    :cond_4
    invoke-static {v7, p0, v2}, LGj/w;->x(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 245
    .line 246
    .line 247
    move-result p0

    .line 248
    if-eqz p0, :cond_5

    .line 249
    .line 250
    :goto_0
    new-instance p0, Lyi/j$e;

    .line 251
    .line 252
    invoke-direct {p0, v1}, Lyi/j$e;-><init>(Lcj/d$b;)V

    .line 253
    .line 254
    .line 255
    return-object p0

    .line 256
    :cond_5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 257
    .line 258
    invoke-direct {p0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 269
    .line 270
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object p0

    .line 274
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    throw v0

    .line 278
    :cond_6
    new-instance p0, Ljava/lang/StringBuilder;

    .line 279
    .line 280
    invoke-direct {p0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 291
    .line 292
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    throw v0

    .line 300
    :cond_7
    new-instance p0, Lyi/j$d;

    .line 301
    .line 302
    invoke-direct {p0, v1}, Lyi/j$d;-><init>(Lcj/d$b;)V

    .line 303
    .line 304
    .line 305
    return-object p0

    .line 306
    :cond_8
    invoke-static {v0}, Lyi/n0;->a(LEi/v;)Lyi/j$e;

    .line 307
    .line 308
    .line 309
    move-result-object p0

    .line 310
    return-object p0

    .line 311
    :cond_9
    instance-of p0, v0, LPi/e;

    .line 312
    .line 313
    const/4 v1, 0x0

    .line 314
    if-eqz p0, :cond_e

    .line 315
    .line 316
    move-object p0, v0

    .line 317
    check-cast p0, LPi/e;

    .line 318
    .line 319
    invoke-virtual {p0}, LHi/t;->h()LEi/b0;

    .line 320
    .line 321
    .line 322
    move-result-object p0

    .line 323
    instance-of v2, p0, LTi/a;

    .line 324
    .line 325
    if-eqz v2, :cond_a

    .line 326
    .line 327
    check-cast p0, LTi/a;

    .line 328
    .line 329
    goto :goto_1

    .line 330
    :cond_a
    move-object p0, v1

    .line 331
    :goto_1
    if-eqz p0, :cond_b

    .line 332
    .line 333
    invoke-interface {p0}, LTi/a;->a()LKi/x;

    .line 334
    .line 335
    .line 336
    move-result-object p0

    .line 337
    goto :goto_2

    .line 338
    :cond_b
    move-object p0, v1

    .line 339
    :goto_2
    instance-of v2, p0, LKi/C;

    .line 340
    .line 341
    if-eqz v2, :cond_c

    .line 342
    .line 343
    move-object v1, p0

    .line 344
    check-cast v1, LKi/C;

    .line 345
    .line 346
    :cond_c
    if-eqz v1, :cond_d

    .line 347
    .line 348
    iget-object p0, v1, LKi/C;->a:Ljava/lang/reflect/Method;

    .line 349
    .line 350
    if-eqz p0, :cond_d

    .line 351
    .line 352
    new-instance v0, Lyi/j$c;

    .line 353
    .line 354
    invoke-direct {v0, p0}, Lyi/j$c;-><init>(Ljava/lang/reflect/Method;)V

    .line 355
    .line 356
    .line 357
    return-object v0

    .line 358
    :cond_d
    new-instance p0, Lyi/h0;

    .line 359
    .line 360
    new-instance v1, Ljava/lang/StringBuilder;

    .line 361
    .line 362
    const-string v2, "Incorrect resolution sequence for Java method "

    .line 363
    .line 364
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    invoke-direct {p0, v0}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 375
    .line 376
    .line 377
    throw p0

    .line 378
    :cond_e
    instance-of p0, v0, LPi/b;

    .line 379
    .line 380
    const/16 v2, 0x29

    .line 381
    .line 382
    const-string v3, " ("

    .line 383
    .line 384
    if-eqz p0, :cond_13

    .line 385
    .line 386
    move-object p0, v0

    .line 387
    check-cast p0, LPi/b;

    .line 388
    .line 389
    invoke-virtual {p0}, LHi/t;->h()LEi/b0;

    .line 390
    .line 391
    .line 392
    move-result-object p0

    .line 393
    instance-of v4, p0, LTi/a;

    .line 394
    .line 395
    if-eqz v4, :cond_f

    .line 396
    .line 397
    check-cast p0, LTi/a;

    .line 398
    .line 399
    goto :goto_3

    .line 400
    :cond_f
    move-object p0, v1

    .line 401
    :goto_3
    if-eqz p0, :cond_10

    .line 402
    .line 403
    invoke-interface {p0}, LTi/a;->a()LKi/x;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    :cond_10
    instance-of p0, v1, LKi/w;

    .line 408
    .line 409
    if-eqz p0, :cond_11

    .line 410
    .line 411
    new-instance p0, Lyi/j$b;

    .line 412
    .line 413
    check-cast v1, LKi/w;

    .line 414
    .line 415
    iget-object v0, v1, LKi/w;->a:Ljava/lang/reflect/Constructor;

    .line 416
    .line 417
    invoke-direct {p0, v0}, Lyi/j$b;-><init>(Ljava/lang/reflect/Constructor;)V

    .line 418
    .line 419
    .line 420
    return-object p0

    .line 421
    :cond_11
    instance-of p0, v1, LKi/t;

    .line 422
    .line 423
    if-eqz p0, :cond_12

    .line 424
    .line 425
    move-object p0, v1

    .line 426
    check-cast p0, LKi/t;

    .line 427
    .line 428
    iget-object v4, p0, LKi/t;->a:Ljava/lang/Class;

    .line 429
    .line 430
    invoke-virtual {v4}, Ljava/lang/Class;->isAnnotation()Z

    .line 431
    .line 432
    .line 433
    move-result v4

    .line 434
    if-eqz v4, :cond_12

    .line 435
    .line 436
    new-instance v0, Lyi/j$a;

    .line 437
    .line 438
    iget-object p0, p0, LKi/t;->a:Ljava/lang/Class;

    .line 439
    .line 440
    invoke-direct {v0, p0}, Lyi/j$a;-><init>(Ljava/lang/Class;)V

    .line 441
    .line 442
    .line 443
    return-object v0

    .line 444
    :cond_12
    new-instance p0, Lyi/h0;

    .line 445
    .line 446
    new-instance v4, Ljava/lang/StringBuilder;

    .line 447
    .line 448
    const-string v5, "Incorrect resolution sequence for Java constructor "

    .line 449
    .line 450
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 454
    .line 455
    .line 456
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 457
    .line 458
    .line 459
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 460
    .line 461
    .line 462
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 463
    .line 464
    .line 465
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    invoke-direct {p0, v0}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 470
    .line 471
    .line 472
    throw p0

    .line 473
    :cond_13
    invoke-interface {v0}, LEi/k;->getName()Ldj/f;

    .line 474
    .line 475
    .line 476
    move-result-object p0

    .line 477
    sget-object v1, LBi/s;->c:Ldj/f;

    .line 478
    .line 479
    invoke-virtual {p0, v1}, Ldj/f;->equals(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result p0

    .line 483
    if-eqz p0, :cond_14

    .line 484
    .line 485
    invoke-static {v0}, Lgj/g;->k(LEi/v;)Z

    .line 486
    .line 487
    .line 488
    move-result p0

    .line 489
    if-eqz p0, :cond_14

    .line 490
    .line 491
    goto :goto_4

    .line 492
    :cond_14
    invoke-interface {v0}, LEi/k;->getName()Ldj/f;

    .line 493
    .line 494
    .line 495
    move-result-object p0

    .line 496
    sget-object v1, LBi/s;->a:Ldj/f;

    .line 497
    .line 498
    invoke-virtual {p0, v1}, Ldj/f;->equals(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result p0

    .line 502
    if-eqz p0, :cond_15

    .line 503
    .line 504
    invoke-static {v0}, Lgj/g;->k(LEi/v;)Z

    .line 505
    .line 506
    .line 507
    move-result p0

    .line 508
    if-eqz p0, :cond_15

    .line 509
    .line 510
    goto :goto_4

    .line 511
    :cond_15
    invoke-interface {v0}, LEi/k;->getName()Ldj/f;

    .line 512
    .line 513
    .line 514
    move-result-object p0

    .line 515
    sget-object v1, LDi/a;->e:Ldj/f;

    .line 516
    .line 517
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 518
    .line 519
    .line 520
    move-result p0

    .line 521
    if-eqz p0, :cond_16

    .line 522
    .line 523
    invoke-interface {v0}, LEi/a;->g()Ljava/util/List;

    .line 524
    .line 525
    .line 526
    move-result-object p0

    .line 527
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 528
    .line 529
    .line 530
    move-result p0

    .line 531
    if-eqz p0, :cond_16

    .line 532
    .line 533
    :goto_4
    invoke-static {v0}, Lyi/n0;->a(LEi/v;)Lyi/j$e;

    .line 534
    .line 535
    .line 536
    move-result-object p0

    .line 537
    return-object p0

    .line 538
    :cond_16
    new-instance p0, Lyi/h0;

    .line 539
    .line 540
    new-instance v1, Ljava/lang/StringBuilder;

    .line 541
    .line 542
    const-string v4, "Unknown origin of "

    .line 543
    .line 544
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 548
    .line 549
    .line 550
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 551
    .line 552
    .line 553
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 558
    .line 559
    .line 560
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 561
    .line 562
    .line 563
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    invoke-direct {p0, v0}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 568
    .line 569
    .line 570
    throw p0
.end method
