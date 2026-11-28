.class public final LI3/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI3/y0;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LO3/i;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/i;->a:Landroid/content/Context;

    .line 5
    .line 6
    new-instance v0, LO3/i;

    .line 7
    .line 8
    invoke-direct {v0, p1}, LO3/i;-><init>(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LI3/i;->b:LO3/i;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Landroid/os/Handler;Landroidx/media3/exoplayer/c$b;Landroidx/media3/exoplayer/c$b;Landroidx/media3/exoplayer/c$b;Landroidx/media3/exoplayer/c$b;)[Landroidx/media3/exoplayer/j;
    .locals 10

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LX3/i$c;

    .line 7
    .line 8
    iget-object v2, p0, LI3/i;->a:Landroid/content/Context;

    .line 9
    .line 10
    invoke-direct {v1, v2}, LX3/i$c;-><init>(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    iget-object v5, p0, LI3/i;->b:LO3/i;

    .line 14
    .line 15
    iput-object v5, v1, LX3/i$c;->c:LO3/o$b;

    .line 16
    .line 17
    const-wide/16 v3, 0x1388

    .line 18
    .line 19
    iput-wide v3, v1, LX3/i$c;->d:J

    .line 20
    .line 21
    iput-object p1, v1, LX3/i$c;->e:Landroid/os/Handler;

    .line 22
    .line 23
    iput-object p2, v1, LX3/i$c;->f:Landroidx/media3/exoplayer/c$b;

    .line 24
    .line 25
    const/16 p2, 0x32

    .line 26
    .line 27
    iput p2, v1, LX3/i$c;->g:I

    .line 28
    .line 29
    iget-boolean p2, v1, LX3/i$c;->b:Z

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    xor-int/2addr p2, v3

    .line 33
    invoke-static {p2}, LF3/m;->y(Z)V

    .line 34
    .line 35
    .line 36
    iget-object p2, v1, LX3/i$c;->e:Landroid/os/Handler;

    .line 37
    .line 38
    const/4 v9, 0x0

    .line 39
    if-nez p2, :cond_0

    .line 40
    .line 41
    iget-object v4, v1, LX3/i$c;->f:Landroidx/media3/exoplayer/c$b;

    .line 42
    .line 43
    if-eqz v4, :cond_1

    .line 44
    .line 45
    :cond_0
    if-eqz p2, :cond_2

    .line 46
    .line 47
    iget-object p2, v1, LX3/i$c;->f:Landroidx/media3/exoplayer/c$b;

    .line 48
    .line 49
    if-eqz p2, :cond_2

    .line 50
    .line 51
    :cond_1
    move p2, v3

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    move p2, v9

    .line 54
    :goto_0
    invoke-static {p2}, LF3/m;->y(Z)V

    .line 55
    .line 56
    .line 57
    iput-boolean v3, v1, LX3/i$c;->b:Z

    .line 58
    .line 59
    new-instance p2, LX3/i;

    .line 60
    .line 61
    invoke-direct {p2, v1}, LX3/i;-><init>(LX3/i$c;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    new-instance p2, LK3/M$c;

    .line 68
    .line 69
    invoke-direct {p2, v2}, LK3/M$c;-><init>(Landroid/content/Context;)V

    .line 70
    .line 71
    .line 72
    iget-boolean v1, p2, LK3/M$c;->d:Z

    .line 73
    .line 74
    xor-int/2addr v1, v3

    .line 75
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 76
    .line 77
    .line 78
    iput-boolean v3, p2, LK3/M$c;->d:Z

    .line 79
    .line 80
    iget-object v1, p2, LK3/M$c;->c:LK3/M$e;

    .line 81
    .line 82
    if-nez v1, :cond_3

    .line 83
    .line 84
    new-instance v1, LK3/M$e;

    .line 85
    .line 86
    new-array v4, v9, [LA3/l;

    .line 87
    .line 88
    invoke-direct {v1, v4}, LK3/M$e;-><init>([LA3/l;)V

    .line 89
    .line 90
    .line 91
    iput-object v1, p2, LK3/M$c;->c:LK3/M$e;

    .line 92
    .line 93
    :cond_3
    iget-object v1, p2, LK3/M$c;->f:LK3/E;

    .line 94
    .line 95
    if-nez v1, :cond_9

    .line 96
    .line 97
    iget-object v1, p2, LK3/M$c;->g:LK3/J;

    .line 98
    .line 99
    if-nez v1, :cond_4

    .line 100
    .line 101
    new-instance v1, LK3/J;

    .line 102
    .line 103
    invoke-direct {v1, v2}, LK3/J;-><init>(Landroid/content/Context;)V

    .line 104
    .line 105
    .line 106
    iput-object v1, p2, LK3/M$c;->g:LK3/J;

    .line 107
    .line 108
    :cond_4
    iget-object v1, p2, LK3/M$c;->e:LK3/N;

    .line 109
    .line 110
    if-nez v1, :cond_5

    .line 111
    .line 112
    sget-object v1, LK3/M$b;->a:LK3/N;

    .line 113
    .line 114
    iput-object v1, p2, LK3/M$c;->e:LK3/N;

    .line 115
    .line 116
    :cond_5
    new-instance v1, LK3/E$a;

    .line 117
    .line 118
    invoke-direct {v1, v2}, LK3/E$a;-><init>(Landroid/content/Context;)V

    .line 119
    .line 120
    .line 121
    if-eqz v2, :cond_6

    .line 122
    .line 123
    const/4 v3, 0x0

    .line 124
    goto :goto_1

    .line 125
    :cond_6
    iget-object v3, p2, LK3/M$c;->b:LK3/a;

    .line 126
    .line 127
    :goto_1
    iget-object v4, v1, LK3/E$a;->a:Landroid/content/Context;

    .line 128
    .line 129
    if-nez v4, :cond_7

    .line 130
    .line 131
    iput-object v3, v1, LK3/E$a;->d:LK3/a;

    .line 132
    .line 133
    :cond_7
    iget-object v3, p2, LK3/M$c;->g:LK3/J;

    .line 134
    .line 135
    iput-object v3, v1, LK3/E$a;->b:LK3/J;

    .line 136
    .line 137
    iget-object v6, p2, LK3/M$c;->e:LK3/N;

    .line 138
    .line 139
    iput-object v6, v1, LK3/E$a;->c:LK3/N;

    .line 140
    .line 141
    if-nez v3, :cond_8

    .line 142
    .line 143
    new-instance v3, LK3/J;

    .line 144
    .line 145
    invoke-direct {v3, v4}, LK3/J;-><init>(Landroid/content/Context;)V

    .line 146
    .line 147
    .line 148
    iput-object v3, v1, LK3/E$a;->b:LK3/J;

    .line 149
    .line 150
    :cond_8
    new-instance v3, LK3/E;

    .line 151
    .line 152
    invoke-direct {v3, v1}, LK3/E;-><init>(LK3/E$a;)V

    .line 153
    .line 154
    .line 155
    iput-object v3, p2, LK3/M$c;->f:LK3/E;

    .line 156
    .line 157
    goto :goto_4

    .line 158
    :cond_9
    iget-object v1, p2, LK3/M$c;->g:LK3/J;

    .line 159
    .line 160
    if-nez v1, :cond_a

    .line 161
    .line 162
    move v1, v3

    .line 163
    goto :goto_2

    .line 164
    :cond_a
    move v1, v9

    .line 165
    :goto_2
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 166
    .line 167
    .line 168
    iget-object v1, p2, LK3/M$c;->e:LK3/N;

    .line 169
    .line 170
    if-nez v1, :cond_b

    .line 171
    .line 172
    goto :goto_3

    .line 173
    :cond_b
    move v3, v9

    .line 174
    :goto_3
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 175
    .line 176
    .line 177
    :goto_4
    new-instance v8, LK3/M;

    .line 178
    .line 179
    invoke-direct {v8, p2}, LK3/M;-><init>(LK3/M$c;)V

    .line 180
    .line 181
    .line 182
    new-instance v3, LK3/Q;

    .line 183
    .line 184
    iget-object v4, p0, LI3/i;->a:Landroid/content/Context;

    .line 185
    .line 186
    move-object v6, p1

    .line 187
    move-object v7, p3

    .line 188
    invoke-direct/range {v3 .. v8}, LK3/Q;-><init>(Landroid/content/Context;LO3/o$b;Landroid/os/Handler;Landroidx/media3/exoplayer/c$b;LK3/M;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    invoke-virtual {v6}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    new-instance p1, LT3/e;

    .line 199
    .line 200
    invoke-direct {p1, p4, p0}, LT3/e;-><init>(Landroidx/media3/exoplayer/c$b;Landroid/os/Looper;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    invoke-virtual {v6}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    move p1, v9

    .line 211
    :goto_5
    const/4 p2, 0x4

    .line 212
    if-ge p1, p2, :cond_c

    .line 213
    .line 214
    new-instance p2, LP3/b;

    .line 215
    .line 216
    invoke-direct {p2, p5, p0}, LP3/b;-><init>(Landroidx/media3/exoplayer/c$b;Landroid/os/Looper;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    add-int/lit8 p1, p1, 0x1

    .line 223
    .line 224
    goto :goto_5

    .line 225
    :cond_c
    new-instance p0, LY3/b;

    .line 226
    .line 227
    invoke-direct {p0}, LY3/b;-><init>()V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    new-instance p0, LN3/f;

    .line 234
    .line 235
    new-instance p1, LN3/b$a;

    .line 236
    .line 237
    invoke-direct {p1, v2}, LN3/b$a;-><init>(Landroid/content/Context;)V

    .line 238
    .line 239
    .line 240
    invoke-direct {p0, p1}, LN3/f;-><init>(LN3/b$a;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    new-array p0, v9, [Landroidx/media3/exoplayer/j;

    .line 247
    .line 248
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    check-cast p0, [Landroidx/media3/exoplayer/j;

    .line 253
    .line 254
    return-object p0
.end method

.method public final b(Landroidx/media3/exoplayer/j;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    return-void
.end method
