.class public final Loc/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ll3/f;

.field public static final b:Ll3/f;

.field public static final c:Ll3/f;

.field public static final d:Ll3/f;

.field public static final e:Ll3/f;

.field public static final f:Ll3/f;

.field public static final g:Ll3/f;

.field public static final h:Ll3/f;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    sget-object v0, Loc/a;->a:Lf3/b;

    .line 2
    .line 3
    iget-object v1, v0, Lf3/a;->t:Lm3/a;

    .line 4
    .line 5
    const/16 v1, 0x11

    .line 6
    .line 7
    invoke-static {v1}, LO1/q;->k(I)J

    .line 8
    .line 9
    .line 10
    new-instance v2, LO1/p;

    .line 11
    .line 12
    new-instance v3, Ll3/f;

    .line 13
    .line 14
    iget-object v5, v0, Lf3/a;->e:Lm3/a;

    .line 15
    .line 16
    invoke-static {v1}, LO1/q;->k(I)J

    .line 17
    .line 18
    .line 19
    move-result-wide v6

    .line 20
    move-object v4, v5

    .line 21
    new-instance v5, LO1/p;

    .line 22
    .line 23
    invoke-direct {v5, v6, v7}, LO1/p;-><init>(J)V

    .line 24
    .line 25
    .line 26
    new-instance v6, Ll3/b;

    .line 27
    .line 28
    const/16 v2, 0x190

    .line 29
    .line 30
    invoke-direct {v6, v2}, Ll3/b;-><init>(I)V

    .line 31
    .line 32
    .line 33
    const/16 v8, 0x78

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    invoke-direct/range {v3 .. v8}, Ll3/f;-><init>(Lm3/a;LO1/p;Ll3/b;Ll3/c;I)V

    .line 37
    .line 38
    .line 39
    move-object v5, v4

    .line 40
    sput-object v3, Loc/c;->a:Ll3/f;

    .line 41
    .line 42
    new-instance v6, Ll3/f;

    .line 43
    .line 44
    iget-object v8, v0, Lf3/a;->t:Lm3/a;

    .line 45
    .line 46
    invoke-static {v1}, LO1/q;->k(I)J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    move-object v7, v8

    .line 51
    new-instance v8, LO1/p;

    .line 52
    .line 53
    invoke-direct {v8, v0, v1}, LO1/p;-><init>(J)V

    .line 54
    .line 55
    .line 56
    new-instance v9, Ll3/b;

    .line 57
    .line 58
    const/16 v0, 0x1f4

    .line 59
    .line 60
    invoke-direct {v9, v0}, Ll3/b;-><init>(I)V

    .line 61
    .line 62
    .line 63
    const/16 v11, 0x78

    .line 64
    .line 65
    const/4 v10, 0x0

    .line 66
    invoke-direct/range {v6 .. v11}, Ll3/f;-><init>(Lm3/a;LO1/p;Ll3/b;Ll3/c;I)V

    .line 67
    .line 68
    .line 69
    move-object v8, v7

    .line 70
    sput-object v6, Loc/c;->b:Ll3/f;

    .line 71
    .line 72
    new-instance v7, Ll3/f;

    .line 73
    .line 74
    const/16 v1, 0xf

    .line 75
    .line 76
    invoke-static {v1}, LO1/q;->k(I)J

    .line 77
    .line 78
    .line 79
    move-result-wide v3

    .line 80
    new-instance v9, LO1/p;

    .line 81
    .line 82
    invoke-direct {v9, v3, v4}, LO1/p;-><init>(J)V

    .line 83
    .line 84
    .line 85
    new-instance v10, Ll3/b;

    .line 86
    .line 87
    invoke-direct {v10, v0}, Ll3/b;-><init>(I)V

    .line 88
    .line 89
    .line 90
    const/16 v12, 0x78

    .line 91
    .line 92
    const/4 v11, 0x0

    .line 93
    invoke-direct/range {v7 .. v12}, Ll3/f;-><init>(Lm3/a;LO1/p;Ll3/b;Ll3/c;I)V

    .line 94
    .line 95
    .line 96
    move-object v3, v8

    .line 97
    sput-object v7, Loc/c;->c:Ll3/f;

    .line 98
    .line 99
    new-instance v4, Ll3/f;

    .line 100
    .line 101
    invoke-static {v1}, LO1/q;->k(I)J

    .line 102
    .line 103
    .line 104
    move-result-wide v6

    .line 105
    move-wide v7, v6

    .line 106
    new-instance v6, LO1/p;

    .line 107
    .line 108
    invoke-direct {v6, v7, v8}, LO1/p;-><init>(J)V

    .line 109
    .line 110
    .line 111
    new-instance v7, Ll3/b;

    .line 112
    .line 113
    invoke-direct {v7, v2}, Ll3/b;-><init>(I)V

    .line 114
    .line 115
    .line 116
    const/16 v9, 0x78

    .line 117
    .line 118
    const/4 v8, 0x0

    .line 119
    invoke-direct/range {v4 .. v9}, Ll3/f;-><init>(Lm3/a;LO1/p;Ll3/b;Ll3/c;I)V

    .line 120
    .line 121
    .line 122
    sput-object v4, Loc/c;->d:Ll3/f;

    .line 123
    .line 124
    new-instance v7, Ll3/f;

    .line 125
    .line 126
    const/16 v1, 0xd

    .line 127
    .line 128
    invoke-static {v1}, LO1/q;->k(I)J

    .line 129
    .line 130
    .line 131
    move-result-wide v8

    .line 132
    move-wide v10, v8

    .line 133
    new-instance v9, LO1/p;

    .line 134
    .line 135
    invoke-direct {v9, v10, v11}, LO1/p;-><init>(J)V

    .line 136
    .line 137
    .line 138
    new-instance v10, Ll3/b;

    .line 139
    .line 140
    invoke-direct {v10, v0}, Ll3/b;-><init>(I)V

    .line 141
    .line 142
    .line 143
    const/16 v12, 0x78

    .line 144
    .line 145
    const/4 v11, 0x0

    .line 146
    move-object v8, v3

    .line 147
    invoke-direct/range {v7 .. v12}, Ll3/f;-><init>(Lm3/a;LO1/p;Ll3/b;Ll3/c;I)V

    .line 148
    .line 149
    .line 150
    sput-object v7, Loc/c;->e:Ll3/f;

    .line 151
    .line 152
    invoke-static {v1}, LO1/q;->k(I)J

    .line 153
    .line 154
    .line 155
    new-instance v1, LO1/p;

    .line 156
    .line 157
    new-instance v7, Ll3/f;

    .line 158
    .line 159
    const/16 v1, 0xc

    .line 160
    .line 161
    invoke-static {v1}, LO1/q;->k(I)J

    .line 162
    .line 163
    .line 164
    move-result-wide v3

    .line 165
    new-instance v9, LO1/p;

    .line 166
    .line 167
    invoke-direct {v9, v3, v4}, LO1/p;-><init>(J)V

    .line 168
    .line 169
    .line 170
    new-instance v10, Ll3/b;

    .line 171
    .line 172
    invoke-direct {v10, v0}, Ll3/b;-><init>(I)V

    .line 173
    .line 174
    .line 175
    const/16 v12, 0x78

    .line 176
    .line 177
    const/4 v11, 0x0

    .line 178
    invoke-direct/range {v7 .. v12}, Ll3/f;-><init>(Lm3/a;LO1/p;Ll3/b;Ll3/c;I)V

    .line 179
    .line 180
    .line 181
    sput-object v7, Loc/c;->f:Ll3/f;

    .line 182
    .line 183
    new-instance v4, Ll3/f;

    .line 184
    .line 185
    invoke-static {v1}, LO1/q;->k(I)J

    .line 186
    .line 187
    .line 188
    move-result-wide v6

    .line 189
    move-wide v7, v6

    .line 190
    new-instance v6, LO1/p;

    .line 191
    .line 192
    invoke-direct {v6, v7, v8}, LO1/p;-><init>(J)V

    .line 193
    .line 194
    .line 195
    new-instance v7, Ll3/b;

    .line 196
    .line 197
    invoke-direct {v7, v2}, Ll3/b;-><init>(I)V

    .line 198
    .line 199
    .line 200
    const/16 v9, 0x78

    .line 201
    .line 202
    const/4 v8, 0x0

    .line 203
    invoke-direct/range {v4 .. v9}, Ll3/f;-><init>(Lm3/a;LO1/p;Ll3/b;Ll3/c;I)V

    .line 204
    .line 205
    .line 206
    sput-object v4, Loc/c;->g:Ll3/f;

    .line 207
    .line 208
    new-instance v4, Ll3/f;

    .line 209
    .line 210
    const/16 v1, 0xb

    .line 211
    .line 212
    invoke-static {v1}, LO1/q;->k(I)J

    .line 213
    .line 214
    .line 215
    move-result-wide v1

    .line 216
    new-instance v6, LO1/p;

    .line 217
    .line 218
    invoke-direct {v6, v1, v2}, LO1/p;-><init>(J)V

    .line 219
    .line 220
    .line 221
    new-instance v7, Ll3/b;

    .line 222
    .line 223
    invoke-direct {v7, v0}, Ll3/b;-><init>(I)V

    .line 224
    .line 225
    .line 226
    new-instance v8, Ll3/c;

    .line 227
    .line 228
    const/4 v0, 0x4

    .line 229
    invoke-direct {v8, v0}, Ll3/c;-><init>(I)V

    .line 230
    .line 231
    .line 232
    const/16 v9, 0x68

    .line 233
    .line 234
    invoke-direct/range {v4 .. v9}, Ll3/f;-><init>(Lm3/a;LO1/p;Ll3/b;Ll3/c;I)V

    .line 235
    .line 236
    .line 237
    sput-object v4, Loc/c;->h:Ll3/f;

    .line 238
    .line 239
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 240
    .line 241
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 242
    .line 243
    .line 244
    return-void
.end method

.method public static a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;
    .locals 11

    .line 1
    const-string v0, "style"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x170b381d

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    and-int/2addr p3, v0

    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x3

    .line 18
    :goto_0
    const-wide v1, 0x100000000L

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    iget-object p3, p0, Ll3/f;->b:LO1/p;

    .line 24
    .line 25
    if-eqz p3, :cond_1

    .line 26
    .line 27
    iget-wide v3, p3, LO1/p;->a:J

    .line 28
    .line 29
    invoke-static {v3, v4}, LO1/p;->c(J)F

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    invoke-static {v1, v2, p3}, LO1/q;->p(JF)J

    .line 34
    .line 35
    .line 36
    move-result-wide v3

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 p3, 0xf

    .line 39
    .line 40
    invoke-static {p3}, LO1/q;->k(I)J

    .line 41
    .line 42
    .line 43
    move-result-wide v3

    .line 44
    :goto_1
    new-instance v5, Ll3/f;

    .line 45
    .line 46
    invoke-static {v3, v4}, LO1/p;->c(J)F

    .line 47
    .line 48
    .line 49
    move-result p3

    .line 50
    invoke-static {v1, v2, p3}, LO1/q;->p(JF)J

    .line 51
    .line 52
    .line 53
    move-result-wide v1

    .line 54
    new-instance v7, LO1/p;

    .line 55
    .line 56
    invoke-direct {v7, v1, v2}, LO1/p;-><init>(J)V

    .line 57
    .line 58
    .line 59
    new-instance v9, Ll3/c;

    .line 60
    .line 61
    invoke-direct {v9, v0}, Ll3/c;-><init>(I)V

    .line 62
    .line 63
    .line 64
    const/16 v10, 0x68

    .line 65
    .line 66
    iget-object v8, p0, Ll3/f;->c:Ll3/b;

    .line 67
    .line 68
    move-object v6, p1

    .line 69
    invoke-direct/range {v5 .. v10}, Ll3/f;-><init>(Lm3/a;LO1/p;Ll3/b;Ll3/c;I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {p2}, Lz0/n;->J()V

    .line 73
    .line 74
    .line 75
    return-object v5
.end method
