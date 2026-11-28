.class public final synthetic LHd/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LC3/o;
.implements LTf/e;
.implements LDh/g;
.implements Lv5/p$e;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LHd/a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LJ3/b$a;LR3/q;LR3/t;)V
    .locals 0

    .line 2
    const/4 p1, 0x1

    iput p1, p0, LHd/a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(IIII)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/shaded/protobuf/k;->t1(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    add-int/2addr p0, p1

    .line 6
    add-int/2addr p0, p2

    .line 7
    add-int/2addr p0, p3

    .line 8
    return p0
.end method

.method public static b(Ltb/f;Ljava/lang/String;)Lcom/google/gson/Gson;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    new-instance p0, Lcom/google/gson/Gson;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 7
    .line 8
    .line 9
    return-object p0
.end method

.method public static c(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static d(Lcom/google/gson/stream/JsonReader;)Ljava/util/ArrayList;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/gson/stream/JsonReader;->beginArray()V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static f(Ljava/lang/Class;LLg/a$a;)Ljava/util/HashMap;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ4/n4;

    .line 2
    .line 3
    invoke-virtual {p1}, LJ4/n4;->g0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iget p0, p0, LHd/a;->a:I

    .line 3
    .line 4
    packed-switch p0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    check-cast p1, Ljava/lang/Throwable;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->s(Ljava/lang/Throwable;)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :pswitch_0
    check-cast p1, Ljava/util/Collection;

    .line 15
    .line 16
    sget p0, LUf/J;->d:I

    .line 17
    .line 18
    instance-of p0, p1, LUf/J;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    move-object p0, p1

    .line 23
    check-cast p0, LUf/J;

    .line 24
    .line 25
    invoke-virtual {p0}, LUf/C;->q()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    goto/16 :goto_5

    .line 32
    .line 33
    :cond_0
    new-instance p0, LUf/J$b;

    .line 34
    .line 35
    instance-of v1, p1, LUf/f0;

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    move-object v2, p1

    .line 40
    check-cast v2, LUf/f0;

    .line 41
    .line 42
    invoke-interface {v2}, LUf/f0;->e0()Ljava/util/Set;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-interface {v2}, Ljava/util/Set;->size()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const/16 v2, 0xb

    .line 52
    .line 53
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 54
    .line 55
    .line 56
    const/4 v3, 0x0

    .line 57
    iput-boolean v3, p0, LUf/J$b;->b:Z

    .line 58
    .line 59
    new-instance v4, LUf/i0;

    .line 60
    .line 61
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4, v2}, LUf/i0;->e(I)V

    .line 65
    .line 66
    .line 67
    iput-object v4, p0, LUf/J$b;->a:LUf/i0;

    .line 68
    .line 69
    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    if-eqz v1, :cond_7

    .line 73
    .line 74
    check-cast p1, LUf/f0;

    .line 75
    .line 76
    instance-of v1, p1, LUf/n0;

    .line 77
    .line 78
    if-eqz v1, :cond_2

    .line 79
    .line 80
    move-object v1, p1

    .line 81
    check-cast v1, LUf/n0;

    .line 82
    .line 83
    iget-object v1, v1, LUf/n0;->e:LUf/i0;

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    instance-of v1, p1, LUf/h;

    .line 87
    .line 88
    if-eqz v1, :cond_3

    .line 89
    .line 90
    move-object v1, p1

    .line 91
    check-cast v1, LUf/h;

    .line 92
    .line 93
    iget-object v1, v1, LUf/h;->c:LUf/i0;

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_3
    const/4 v1, 0x0

    .line 97
    :goto_1
    if-eqz v1, :cond_6

    .line 98
    .line 99
    iget-object p1, p0, LUf/J$b;->a:LUf/i0;

    .line 100
    .line 101
    iget v2, p1, LUf/i0;->c:I

    .line 102
    .line 103
    iget v4, v1, LUf/i0;->c:I

    .line 104
    .line 105
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    invoke-virtual {p1, v2}, LUf/i0;->a(I)V

    .line 110
    .line 111
    .line 112
    iget p1, v1, LUf/i0;->c:I

    .line 113
    .line 114
    const/4 v2, -0x1

    .line 115
    if-nez p1, :cond_5

    .line 116
    .line 117
    :cond_4
    move v3, v2

    .line 118
    :cond_5
    :goto_2
    if-ltz v3, :cond_8

    .line 119
    .line 120
    iget p1, v1, LUf/i0;->c:I

    .line 121
    .line 122
    invoke-static {v3, p1}, LF3/m;->s(II)V

    .line 123
    .line 124
    .line 125
    iget-object p1, v1, LUf/i0;->a:[Ljava/lang/Object;

    .line 126
    .line 127
    aget-object p1, p1, v3

    .line 128
    .line 129
    invoke-virtual {v1, v3}, LUf/i0;->c(I)I

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    invoke-virtual {p0, v4, p1}, LUf/J$b;->c(ILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    add-int/2addr v3, v0

    .line 137
    iget p1, v1, LUf/i0;->c:I

    .line 138
    .line 139
    if-ge v3, p1, :cond_4

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_6
    invoke-interface {p1}, LUf/f0;->entrySet()Ljava/util/Set;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    iget-object v2, p0, LUf/J$b;->a:LUf/i0;

    .line 147
    .line 148
    iget v3, v2, LUf/i0;->c:I

    .line 149
    .line 150
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    invoke-virtual {v2, v1}, LUf/i0;->a(I)V

    .line 159
    .line 160
    .line 161
    invoke-interface {p1}, LUf/f0;->entrySet()Ljava/util/Set;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    if-eqz v1, :cond_8

    .line 174
    .line 175
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    check-cast v1, LUf/f0$a;

    .line 180
    .line 181
    invoke-interface {v1}, LUf/f0$a;->a()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    invoke-interface {v1}, LUf/f0$a;->getCount()I

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    invoke-virtual {p0, v1, v2}, LUf/J$b;->c(ILjava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_7
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    if-eqz v1, :cond_8

    .line 202
    .line 203
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-virtual {p0, v1}, LUf/J$b;->a(Ljava/lang/Object;)LUf/C$b;

    .line 208
    .line 209
    .line 210
    goto :goto_4

    .line 211
    :cond_8
    iget-object p1, p0, LUf/J$b;->a:LUf/i0;

    .line 212
    .line 213
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    iget-object p1, p0, LUf/J$b;->a:LUf/i0;

    .line 217
    .line 218
    iget p1, p1, LUf/i0;->c:I

    .line 219
    .line 220
    if-nez p1, :cond_9

    .line 221
    .line 222
    sget p0, LUf/J;->d:I

    .line 223
    .line 224
    sget-object p0, LUf/n0;->h:LUf/n0;

    .line 225
    .line 226
    goto :goto_5

    .line 227
    :cond_9
    iput-boolean v0, p0, LUf/J$b;->b:Z

    .line 228
    .line 229
    new-instance p1, LUf/n0;

    .line 230
    .line 231
    iget-object p0, p0, LUf/J$b;->a:LUf/i0;

    .line 232
    .line 233
    invoke-direct {p1, p0}, LUf/n0;-><init>(LUf/i0;)V

    .line 234
    .line 235
    .line 236
    move-object p0, p1

    .line 237
    :goto_5
    return-object p0

    .line 238
    nop

    .line 239
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public e(Lv5/p$d;Lv5/p;)V
    .locals 0

    .line 1
    invoke-interface {p1}, Lv5/p$d;->d()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method
