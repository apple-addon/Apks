.class public final synthetic LZ2/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/F;

.field public final synthetic b:Lkotlin/jvm/internal/F;

.field public final synthetic c:Lkotlin/jvm/internal/F;

.field public final synthetic d:Landroid/widget/RemoteViews;

.field public final synthetic e:LZ2/x0;

.field public final synthetic f:Lkotlin/jvm/internal/F;

.field public final synthetic g:Lkotlin/jvm/internal/F;

.field public final synthetic h:Lkotlin/jvm/internal/F;

.field public final synthetic j:Lkotlin/jvm/internal/F;

.field public final synthetic k:Lkotlin/jvm/internal/F;

.field public final synthetic l:Lkotlin/jvm/internal/F;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Landroid/content/Context;Landroid/widget/RemoteViews;LZ2/x0;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;LZ2/o1;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ2/w;->a:Lkotlin/jvm/internal/F;

    .line 5
    .line 6
    iput-object p2, p0, LZ2/w;->b:Lkotlin/jvm/internal/F;

    .line 7
    .line 8
    iput-object p3, p0, LZ2/w;->c:Lkotlin/jvm/internal/F;

    .line 9
    .line 10
    iput-object p5, p0, LZ2/w;->d:Landroid/widget/RemoteViews;

    .line 11
    .line 12
    iput-object p6, p0, LZ2/w;->e:LZ2/x0;

    .line 13
    .line 14
    iput-object p7, p0, LZ2/w;->f:Lkotlin/jvm/internal/F;

    .line 15
    .line 16
    iput-object p8, p0, LZ2/w;->g:Lkotlin/jvm/internal/F;

    .line 17
    .line 18
    iput-object p9, p0, LZ2/w;->h:Lkotlin/jvm/internal/F;

    .line 19
    .line 20
    iput-object p11, p0, LZ2/w;->j:Lkotlin/jvm/internal/F;

    .line 21
    .line 22
    iput-object p12, p0, LZ2/w;->k:Lkotlin/jvm/internal/F;

    .line 23
    .line 24
    iput-object p13, p0, LZ2/w;->l:Lkotlin/jvm/internal/F;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    check-cast p2, LX2/s$b;

    .line 4
    .line 5
    instance-of p1, p2, LY2/b;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, LZ2/w;->a:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    iput-object p2, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 12
    .line 13
    goto/16 :goto_1

    .line 14
    .line 15
    :cond_0
    instance-of p1, p2, Lg3/E;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    iget-object p0, p0, LZ2/w;->b:Lkotlin/jvm/internal/F;

    .line 20
    .line 21
    iput-object p2, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 22
    .line 23
    goto/16 :goto_1

    .line 24
    .line 25
    :cond_1
    instance-of p1, p2, Lg3/r;

    .line 26
    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    iget-object p0, p0, LZ2/w;->c:Lkotlin/jvm/internal/F;

    .line 30
    .line 31
    iput-object p2, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 32
    .line 33
    goto/16 :goto_1

    .line 34
    .line 35
    :cond_2
    instance-of p1, p2, LX2/d;

    .line 36
    .line 37
    if-eqz p1, :cond_6

    .line 38
    .line 39
    check-cast p2, LX2/d;

    .line 40
    .line 41
    iget-object p1, p0, LZ2/w;->e:LZ2/x0;

    .line 42
    .line 43
    instance-of v0, p2, LX2/d$b;

    .line 44
    .line 45
    const-string v1, "<this>"

    .line 46
    .line 47
    iget p1, p1, LZ2/x0;->a:I

    .line 48
    .line 49
    iget-object p0, p0, LZ2/w;->d:Landroid/widget/RemoteViews;

    .line 50
    .line 51
    const-string v2, "setBackgroundResource"

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    check-cast p2, LX2/d$b;

    .line 56
    .line 57
    iget-object p2, p2, LX2/d$b;->a:LX2/E;

    .line 58
    .line 59
    instance-of v0, p2, LX2/a;

    .line 60
    .line 61
    if-eqz v0, :cond_e

    .line 62
    .line 63
    check-cast p2, LX2/a;

    .line 64
    .line 65
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget p2, p2, LX2/a;->a:I

    .line 69
    .line 70
    invoke-virtual {p0, p1, v2, p2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_1

    .line 74
    .line 75
    :cond_3
    instance-of v0, p2, LX2/d$a;

    .line 76
    .line 77
    if-eqz v0, :cond_5

    .line 78
    .line 79
    check-cast p2, LX2/d$a;

    .line 80
    .line 81
    iget-object p2, p2, LX2/d$a;->a:Lm3/d;

    .line 82
    .line 83
    const-string v0, "setBackgroundColor"

    .line 84
    .line 85
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 89
    .line 90
    const/16 v3, 0x1f

    .line 91
    .line 92
    iget p2, p2, Lm3/d;->a:I

    .line 93
    .line 94
    if-lt v1, v3, :cond_4

    .line 95
    .line 96
    invoke-static {p0, p1, v0, p2}, LB2/d;->d(Landroid/widget/RemoteViews;ILjava/lang/String;I)V

    .line 97
    .line 98
    .line 99
    goto/16 :goto_1

    .line 100
    .line 101
    :cond_4
    invoke-virtual {p0, p1, v2, p2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 102
    .line 103
    .line 104
    goto/16 :goto_1

    .line 105
    .line 106
    :cond_5
    new-instance p0, Lai/n;

    .line 107
    .line 108
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 109
    .line 110
    .line 111
    throw p0

    .line 112
    :cond_6
    instance-of p1, p2, Lg3/u;

    .line 113
    .line 114
    if-eqz p1, :cond_8

    .line 115
    .line 116
    iget-object p0, p0, LZ2/w;->f:Lkotlin/jvm/internal/F;

    .line 117
    .line 118
    iget-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast p1, Lg3/u;

    .line 121
    .line 122
    if-eqz p1, :cond_7

    .line 123
    .line 124
    check-cast p2, Lg3/u;

    .line 125
    .line 126
    new-instance v0, Lg3/u;

    .line 127
    .line 128
    iget-object v1, p2, Lg3/u;->a:Lg3/s;

    .line 129
    .line 130
    iget-object v2, p1, Lg3/u;->a:Lg3/s;

    .line 131
    .line 132
    invoke-virtual {v2, v1}, Lg3/s;->a(Lg3/s;)Lg3/s;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    iget-object v2, p1, Lg3/u;->b:Lg3/s;

    .line 137
    .line 138
    iget-object v3, p2, Lg3/u;->b:Lg3/s;

    .line 139
    .line 140
    invoke-virtual {v2, v3}, Lg3/s;->a(Lg3/s;)Lg3/s;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    iget-object v3, p1, Lg3/u;->c:Lg3/s;

    .line 145
    .line 146
    iget-object v4, p2, Lg3/u;->c:Lg3/s;

    .line 147
    .line 148
    invoke-virtual {v3, v4}, Lg3/s;->a(Lg3/s;)Lg3/s;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    iget-object v4, p1, Lg3/u;->d:Lg3/s;

    .line 153
    .line 154
    iget-object v5, p2, Lg3/u;->d:Lg3/s;

    .line 155
    .line 156
    invoke-virtual {v4, v5}, Lg3/s;->a(Lg3/s;)Lg3/s;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    iget-object v5, p1, Lg3/u;->e:Lg3/s;

    .line 161
    .line 162
    iget-object v6, p2, Lg3/u;->e:Lg3/s;

    .line 163
    .line 164
    invoke-virtual {v5, v6}, Lg3/s;->a(Lg3/s;)Lg3/s;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    iget-object p1, p1, Lg3/u;->f:Lg3/s;

    .line 169
    .line 170
    iget-object p2, p2, Lg3/u;->f:Lg3/s;

    .line 171
    .line 172
    invoke-virtual {p1, p2}, Lg3/s;->a(Lg3/s;)Lg3/s;

    .line 173
    .line 174
    .line 175
    move-result-object v6

    .line 176
    invoke-direct/range {v0 .. v6}, Lg3/u;-><init>(Lg3/s;Lg3/s;Lg3/s;Lg3/s;Lg3/s;Lg3/s;)V

    .line 177
    .line 178
    .line 179
    goto :goto_0

    .line 180
    :cond_7
    move-object v0, p2

    .line 181
    check-cast v0, Lg3/u;

    .line 182
    .line 183
    :goto_0
    iput-object v0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 184
    .line 185
    goto :goto_1

    .line 186
    :cond_8
    instance-of p1, p2, LX2/H;

    .line 187
    .line 188
    if-eqz p1, :cond_9

    .line 189
    .line 190
    check-cast p2, LX2/H;

    .line 191
    .line 192
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    iget-object p0, p0, LZ2/w;->g:Lkotlin/jvm/internal/F;

    .line 196
    .line 197
    const/4 p1, 0x0

    .line 198
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 199
    .line 200
    goto :goto_1

    .line 201
    :cond_9
    instance-of p1, p2, LZ2/I;

    .line 202
    .line 203
    if-eqz p1, :cond_a

    .line 204
    .line 205
    check-cast p2, LZ2/I;

    .line 206
    .line 207
    iget-object p1, p2, LZ2/I;->a:Lm3/b$a;

    .line 208
    .line 209
    iget-object p0, p0, LZ2/w;->h:Lkotlin/jvm/internal/F;

    .line 210
    .line 211
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_a
    instance-of p1, p2, LZ2/h;

    .line 215
    .line 216
    if-nez p1, :cond_e

    .line 217
    .line 218
    instance-of p1, p2, LZ2/a;

    .line 219
    .line 220
    if-nez p1, :cond_e

    .line 221
    .line 222
    instance-of p1, p2, LZ2/z;

    .line 223
    .line 224
    if-eqz p1, :cond_b

    .line 225
    .line 226
    iget-object p0, p0, LZ2/w;->j:Lkotlin/jvm/internal/F;

    .line 227
    .line 228
    iput-object p2, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 229
    .line 230
    goto :goto_1

    .line 231
    :cond_b
    instance-of p1, p2, LZ2/U;

    .line 232
    .line 233
    if-eqz p1, :cond_c

    .line 234
    .line 235
    iget-object p0, p0, LZ2/w;->k:Lkotlin/jvm/internal/F;

    .line 236
    .line 237
    iput-object p2, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 238
    .line 239
    goto :goto_1

    .line 240
    :cond_c
    instance-of p1, p2, Li3/b;

    .line 241
    .line 242
    if-eqz p1, :cond_d

    .line 243
    .line 244
    iget-object p0, p0, LZ2/w;->l:Lkotlin/jvm/internal/F;

    .line 245
    .line 246
    iput-object p2, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 247
    .line 248
    goto :goto_1

    .line 249
    :cond_d
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    :cond_e
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 253
    .line 254
    return-object p0
.end method
