.class public final LHi/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LHi/G;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LHi/G;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LHi/G;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LHi/G;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Lyi/y;

    .line 10
    .line 11
    iget-object p0, v1, Lyi/y;->b:Ljava/lang/Class;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Class;->isAnonymousClass()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v1}, Lyi/y;->A()Ldj/b;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    iget-boolean v1, p0, Ldj/b;->c:Z

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {p0}, Ldj/b;->a()Ldj/c;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 34
    .line 35
    iget-object v0, p0, Ldj/d;->a:Ljava/lang/String;

    .line 36
    .line 37
    :goto_0
    return-object v0

    .line 38
    :pswitch_0
    const/4 p0, 0x1

    .line 39
    check-cast v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 40
    .line 41
    invoke-static {v1, v0, p0, v0}, LYb/f;->dismissModalBottomSheet$default(LYb/f;Loi/a;ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_1
    check-cast v1, LRi/L;

    .line 48
    .line 49
    invoke-virtual {v1}, LRi/L;->k()LRi/c;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :pswitch_2
    sget-object p0, LOi/f;->a:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v1, LOi/k;

    .line 57
    .line 58
    iget-object p0, v1, LOi/c;->d:LUi/b;

    .line 59
    .line 60
    instance-of v1, p0, LUi/m;

    .line 61
    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    check-cast p0, LUi/m;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    move-object p0, v0

    .line 68
    :goto_1
    if-eqz p0, :cond_3

    .line 69
    .line 70
    sget-object v1, LOi/f;->b:Ljava/lang/Object;

    .line 71
    .line 72
    invoke-interface {p0}, LUi/m;->d()Ldj/f;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {p0}, Ldj/f;->e()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-interface {v1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    check-cast p0, LFi/p;

    .line 85
    .line 86
    if-eqz p0, :cond_3

    .line 87
    .line 88
    new-instance v1, Lij/j;

    .line 89
    .line 90
    sget-object v2, LBi/s$a;->v:Ldj/c;

    .line 91
    .line 92
    const-string v3, "topLevelFqName"

    .line 93
    .line 94
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance v3, Ldj/b;

    .line 98
    .line 99
    invoke-virtual {v2}, Ldj/c;->b()Ldj/c;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    iget-object v2, v2, Ldj/c;->a:Ldj/d;

    .line 104
    .line 105
    invoke-virtual {v2}, Ldj/d;->f()Ldj/f;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-direct {v3, v4, v2}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-static {p0}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-direct {v1, v3, p0}, Lij/j;-><init>(Ldj/b;Ldj/f;)V

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_3
    move-object v1, v0

    .line 125
    :goto_2
    if-eqz v1, :cond_4

    .line 126
    .line 127
    sget-object p0, LOi/d;->c:Ldj/f;

    .line 128
    .line 129
    new-instance v0, Lkotlin/Pair;

    .line 130
    .line 131
    invoke-direct {v0, p0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v0}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    :cond_4
    if-nez v0, :cond_5

    .line 139
    .line 140
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 141
    .line 142
    :cond_5
    return-object v0

    .line 143
    :pswitch_3
    check-cast v1, LHi/H;

    .line 144
    .line 145
    invoke-virtual {v1}, LHi/H;->isEmpty()Z

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    if-eqz p0, :cond_6

    .line 150
    .line 151
    sget-object p0, Lnj/l$b;->b:Lnj/l$b;

    .line 152
    .line 153
    goto :goto_4

    .line 154
    :cond_6
    invoke-virtual {v1}, LHi/H;->f0()Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    check-cast p0, Ljava/lang/Iterable;

    .line 159
    .line 160
    new-instance v0, Ljava/util/ArrayList;

    .line 161
    .line 162
    const/16 v2, 0xa

    .line 163
    .line 164
    invoke-static {p0, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 169
    .line 170
    .line 171
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 176
    .line 177
    .line 178
    move-result v2

    .line 179
    if-eqz v2, :cond_7

    .line 180
    .line 181
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    check-cast v2, LEi/I;

    .line 186
    .line 187
    invoke-interface {v2}, LEi/I;->l()Lnj/l;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_7
    new-instance p0, LHi/Y;

    .line 196
    .line 197
    iget-object v2, v1, LHi/H;->c:LHi/N;

    .line 198
    .line 199
    iget-object v1, v1, LHi/H;->d:Ldj/c;

    .line 200
    .line 201
    invoke-direct {p0, v2, v1}, LHi/Y;-><init>(LEi/D;Ldj/c;)V

    .line 202
    .line 203
    .line 204
    invoke-static {p0, v0}, Lbi/v;->v0(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    new-instance v0, Ljava/lang/StringBuilder;

    .line 209
    .line 210
    const-string v3, "package view scope for "

    .line 211
    .line 212
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    const-string v1, " in "

    .line 219
    .line 220
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    invoke-virtual {v2}, LHi/s;->getName()Ldj/f;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-static {v0, p0}, Lnj/b$a;->a(Ljava/lang/String;Ljava/lang/Iterable;)Lnj/l;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    :goto_4
    return-object p0

    .line 239
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
