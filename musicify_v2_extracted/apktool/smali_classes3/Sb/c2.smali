.class public final synthetic LSb/c2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LH0/h;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:LH0/h;

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:LO2/e;

.field public final synthetic g:Lja/E0;

.field public final synthetic h:F


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LH0/h;Ljava/util/List;LH0/h;Ljava/util/List;LO2/e;Lja/E0;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/c2;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LSb/c2;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, LSb/c2;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, LSb/c2;->d:LH0/h;

    .line 11
    .line 12
    iput-object p5, p0, LSb/c2;->e:Ljava/util/List;

    .line 13
    .line 14
    iput-object p6, p0, LSb/c2;->f:LO2/e;

    .line 15
    .line 16
    iput-object p7, p0, LSb/c2;->g:Lja/E0;

    .line 17
    .line 18
    iput p8, p0, LSb/c2;->h:F

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, LU/E;

    .line 2
    .line 3
    const-string v0, "$this$LazyColumn"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x3

    .line 10
    iget-object v2, p0, LSb/c2;->a:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    new-instance v4, LSb/e2;

    .line 16
    .line 17
    iget-object v5, p0, LSb/c2;->e:Ljava/util/List;

    .line 18
    .line 19
    invoke-direct {v4, v2, v5}, LSb/e2;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    new-instance v2, LH0/h;

    .line 23
    .line 24
    const v5, 0x2e427de1

    .line 25
    .line 26
    .line 27
    invoke-direct {v2, v5, v4, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1, v0, v2, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v2, p0, LSb/c2;->b:LH0/h;

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    new-instance v4, LSb/f2;

    .line 38
    .line 39
    const/4 v5, 0x0

    .line 40
    invoke-direct {v4, v2, v5}, LSb/f2;-><init>(Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    new-instance v2, LH0/h;

    .line 44
    .line 45
    const v5, 0x1c71b398

    .line 46
    .line 47
    .line 48
    invoke-direct {v2, v5, v4, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1, v0, v2, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 52
    .line 53
    .line 54
    :cond_1
    iget-object v2, p0, LSb/c2;->c:Ljava/util/List;

    .line 55
    .line 56
    check-cast v2, Ljava/lang/Iterable;

    .line 57
    .line 58
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-eqz v4, :cond_6

    .line 67
    .line 68
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    check-cast v4, Lcom/apple/android/music/settings2/model/b;

    .line 73
    .line 74
    instance-of v5, v4, Lcom/apple/android/music/settings2/model/b$a;

    .line 75
    .line 76
    iget-object v6, p0, LSb/c2;->f:LO2/e;

    .line 77
    .line 78
    iget-object v7, p0, LSb/c2;->g:Lja/E0;

    .line 79
    .line 80
    if-eqz v5, :cond_4

    .line 81
    .line 82
    new-instance v5, LSb/g2;

    .line 83
    .line 84
    move-object v8, v4

    .line 85
    check-cast v8, Lcom/apple/android/music/settings2/model/b$a;

    .line 86
    .line 87
    invoke-direct {v5, v8}, LSb/g2;-><init>(Lcom/apple/android/music/settings2/model/b$a;)V

    .line 88
    .line 89
    .line 90
    new-instance v9, LH0/h;

    .line 91
    .line 92
    const v10, 0x2abd4c06

    .line 93
    .line 94
    .line 95
    invoke-direct {v9, v10, v5, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 96
    .line 97
    .line 98
    invoke-static {p1, v0, v9, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 99
    .line 100
    .line 101
    check-cast v4, Lcom/apple/android/music/settings2/model/b$a;

    .line 102
    .line 103
    iget-object v5, v4, Lcom/apple/android/music/settings2/model/b$a;->c:Ljava/util/List;

    .line 104
    .line 105
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    new-instance v9, LK/n1;

    .line 110
    .line 111
    const/4 v10, 0x1

    .line 112
    invoke-direct {v9, v8, v10}, LK/n1;-><init>(Ljava/lang/Object;I)V

    .line 113
    .line 114
    .line 115
    new-instance v10, LSb/h2;

    .line 116
    .line 117
    invoke-direct {v10, v8, v6, v7}, LSb/h2;-><init>(Lcom/apple/android/music/settings2/model/b$a;LO2/e;Lja/E0;)V

    .line 118
    .line 119
    .line 120
    new-instance v6, LH0/h;

    .line 121
    .line 122
    const v7, 0x2b2cbfdd

    .line 123
    .line 124
    .line 125
    invoke-direct {v6, v7, v10, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 126
    .line 127
    .line 128
    const/4 v7, 0x4

    .line 129
    invoke-static {p1, v5, v9, v6, v7}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 130
    .line 131
    .line 132
    iget-object v4, v4, Lcom/apple/android/music/settings2/model/b$a;->d:Ljava/lang/CharSequence;

    .line 133
    .line 134
    if-eqz v4, :cond_3

    .line 135
    .line 136
    instance-of v5, v4, Lz1/c;

    .line 137
    .line 138
    if-eqz v5, :cond_2

    .line 139
    .line 140
    new-instance v5, LSb/i2;

    .line 141
    .line 142
    invoke-direct {v5, v4}, LSb/i2;-><init>(Ljava/lang/CharSequence;)V

    .line 143
    .line 144
    .line 145
    new-instance v4, LH0/h;

    .line 146
    .line 147
    const v6, 0x34ddefd0

    .line 148
    .line 149
    .line 150
    invoke-direct {v4, v6, v5, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 151
    .line 152
    .line 153
    invoke-static {p1, v0, v4, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 154
    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_2
    new-instance v5, LSb/j2;

    .line 158
    .line 159
    invoke-direct {v5, v4}, LSb/j2;-><init>(Ljava/lang/CharSequence;)V

    .line 160
    .line 161
    .line 162
    new-instance v4, LH0/h;

    .line 163
    .line 164
    const v6, -0x2eb75a19

    .line 165
    .line 166
    .line 167
    invoke-direct {v4, v6, v5, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 168
    .line 169
    .line 170
    invoke-static {p1, v0, v4, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 171
    .line 172
    .line 173
    :cond_3
    :goto_1
    new-instance v4, LSb/k2;

    .line 174
    .line 175
    iget v5, p0, LSb/c2;->h:F

    .line 176
    .line 177
    invoke-direct {v4, v5}, LSb/k2;-><init>(F)V

    .line 178
    .line 179
    .line 180
    new-instance v5, LH0/h;

    .line 181
    .line 182
    const v6, -0x3e5a1751

    .line 183
    .line 184
    .line 185
    invoke-direct {v5, v6, v4, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 186
    .line 187
    .line 188
    invoke-static {p1, v0, v5, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 189
    .line 190
    .line 191
    goto/16 :goto_0

    .line 192
    .line 193
    :cond_4
    instance-of v5, v4, Lcom/apple/android/music/settings2/model/b$b;

    .line 194
    .line 195
    if-eqz v5, :cond_5

    .line 196
    .line 197
    new-instance v5, LSb/l2;

    .line 198
    .line 199
    check-cast v4, Lcom/apple/android/music/settings2/model/b$b;

    .line 200
    .line 201
    invoke-direct {v5, v4, v6, v7}, LSb/l2;-><init>(Lcom/apple/android/music/settings2/model/b$b;LO2/e;Lja/E0;)V

    .line 202
    .line 203
    .line 204
    new-instance v4, LH0/h;

    .line 205
    .line 206
    const v6, -0x42bcccc3

    .line 207
    .line 208
    .line 209
    invoke-direct {v4, v6, v5, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 210
    .line 211
    .line 212
    invoke-static {p1, v0, v4, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 213
    .line 214
    .line 215
    goto/16 :goto_0

    .line 216
    .line 217
    :cond_5
    new-instance p0, Lai/n;

    .line 218
    .line 219
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 220
    .line 221
    .line 222
    throw p0

    .line 223
    :cond_6
    iget-object p0, p0, LSb/c2;->d:LH0/h;

    .line 224
    .line 225
    if-eqz p0, :cond_7

    .line 226
    .line 227
    new-instance v2, LSb/m2;

    .line 228
    .line 229
    const/4 v4, 0x0

    .line 230
    invoke-direct {v2, p0, v4}, LSb/m2;-><init>(Ljava/lang/Object;I)V

    .line 231
    .line 232
    .line 233
    new-instance p0, LH0/h;

    .line 234
    .line 235
    const v4, -0x4f2c17a7

    .line 236
    .line 237
    .line 238
    invoke-direct {p0, v4, v2, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 239
    .line 240
    .line 241
    invoke-static {p1, v0, p0, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 242
    .line 243
    .line 244
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 245
    .line 246
    return-object p0
.end method
