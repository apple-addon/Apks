.class public final Lru/rustore/sdk/pay/internal/yh;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/gh;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/gh;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/yh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/sa;

    .line 2
    .line 3
    if-eqz p1, :cond_9

    .line 4
    .line 5
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/yh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 6
    .line 7
    sget-object v1, Lru/rustore/sdk/pay/internal/gh;->h:Ljava/util/Set;

    .line 8
    .line 9
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/sa;->b:Lru/rustore/sdk/pay/internal/qb;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/sa;->a:Ljava/util/List;

    .line 14
    .line 15
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->Н(Ljava/util/List;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lru/rustore/sdk/pay/internal/qb;

    .line 20
    .line 21
    :cond_0
    move-object v7, v1

    .line 22
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 23
    .line 24
    iget-object v1, v1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v1, Lru/rustore/sdk/pay/internal/fh;

    .line 27
    .line 28
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/fh$b;

    .line 29
    .line 30
    const/4 v3, 0x1

    .line 31
    const/4 v4, 0x0

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    iget-object v10, v0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 35
    .line 36
    move-object v2, v1

    .line 37
    check-cast v2, Lru/rustore/sdk/pay/internal/fh$b;

    .line 38
    .line 39
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 40
    .line 41
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->z3:Lkotlin/Lazy;

    .line 42
    .line 43
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lru/rustore/sdk/pay/internal/dt;

    .line 48
    .line 49
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/sa;->a:Ljava/util/List;

    .line 50
    .line 51
    iget-boolean v5, v2, Lru/rustore/sdk/pay/internal/fh$b;->i:Z

    .line 52
    .line 53
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 54
    .line 55
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/rd;->i:Lru/rustore/sdk/pay/internal/eb;

    .line 56
    .line 57
    sget-object v8, Lru/rustore/sdk/pay/internal/eb;->a:Lru/rustore/sdk/pay/internal/eb;

    .line 58
    .line 59
    if-ne v6, v8, :cond_1

    .line 60
    .line 61
    sget-object v6, Lru/rustore/sdk/pay/internal/gh;->h:Ljava/util/Set;

    .line 62
    .line 63
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/sa;->d:Lru/rustore/sdk/pay/internal/ue;

    .line 64
    .line 65
    invoke-interface {v6, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-eqz v6, :cond_1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    const/4 v3, 0x0

    .line 73
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    invoke-static {v1, v7, v5, v3}, Lru/rustore/sdk/pay/internal/dt;->a(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;ZZ)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/sa;->d:Lru/rustore/sdk/pay/internal/ue;

    .line 81
    .line 82
    const/4 v6, 0x0

    .line 83
    const/16 v9, 0x7be

    .line 84
    .line 85
    const/4 v4, 0x0

    .line 86
    const/4 v5, 0x0

    .line 87
    invoke-static/range {v2 .. v9}, Lru/rustore/sdk/pay/internal/fh$b;->a(Lru/rustore/sdk/pay/internal/fh$b;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$b;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {v10, p1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    goto/16 :goto_3

    .line 95
    .line 96
    :cond_2
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/fh$d;

    .line 97
    .line 98
    if-eqz v2, :cond_4

    .line 99
    .line 100
    iget-object v10, v0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 101
    .line 102
    move-object v2, v1

    .line 103
    check-cast v2, Lru/rustore/sdk/pay/internal/fh$d;

    .line 104
    .line 105
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 106
    .line 107
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->z3:Lkotlin/Lazy;

    .line 108
    .line 109
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Lru/rustore/sdk/pay/internal/dt;

    .line 114
    .line 115
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/sa;->a:Ljava/util/List;

    .line 116
    .line 117
    iget-boolean v5, v2, Lru/rustore/sdk/pay/internal/fh$d;->g:Z

    .line 118
    .line 119
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 120
    .line 121
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/rd;->i:Lru/rustore/sdk/pay/internal/eb;

    .line 122
    .line 123
    sget-object v8, Lru/rustore/sdk/pay/internal/eb;->a:Lru/rustore/sdk/pay/internal/eb;

    .line 124
    .line 125
    if-ne v6, v8, :cond_3

    .line 126
    .line 127
    sget-object v6, Lru/rustore/sdk/pay/internal/gh;->h:Ljava/util/Set;

    .line 128
    .line 129
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/sa;->d:Lru/rustore/sdk/pay/internal/ue;

    .line 130
    .line 131
    invoke-interface {v6, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v6

    .line 135
    if-eqz v6, :cond_3

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_3
    const/4 v3, 0x0

    .line 139
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    invoke-static {v1, v7, v5, v3}, Lru/rustore/sdk/pay/internal/dt;->a(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;ZZ)Ljava/util/List;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/sa;->d:Lru/rustore/sdk/pay/internal/ue;

    .line 147
    .line 148
    move-object v6, v7

    .line 149
    const/4 v7, 0x0

    .line 150
    const/16 v9, 0x7ee

    .line 151
    .line 152
    const/4 v4, 0x0

    .line 153
    const/4 v5, 0x0

    .line 154
    invoke-static/range {v2 .. v9}, Lru/rustore/sdk/pay/internal/fh$d;->a(Lru/rustore/sdk/pay/internal/fh$d;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/qb;ZLru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$d;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {v10, p1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    goto/16 :goto_3

    .line 162
    .line 163
    :cond_4
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/fh$c;

    .line 164
    .line 165
    if-eqz v2, :cond_8

    .line 166
    .line 167
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 168
    .line 169
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 170
    .line 171
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    check-cast v1, Lru/rustore/sdk/pay/internal/n7;

    .line 176
    .line 177
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 178
    .line 179
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 180
    .line 181
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 182
    .line 183
    if-nez v1, :cond_5

    .line 184
    .line 185
    goto :goto_3

    .line 186
    :cond_5
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/rd;->i:Lru/rustore/sdk/pay/internal/eb;

    .line 187
    .line 188
    sget-object v5, Lru/rustore/sdk/pay/internal/eb;->a:Lru/rustore/sdk/pay/internal/eb;

    .line 189
    .line 190
    if-ne v2, v5, :cond_9

    .line 191
    .line 192
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/sa;->d:Lru/rustore/sdk/pay/internal/ue;

    .line 193
    .line 194
    sget-object v5, Lru/rustore/sdk/pay/internal/ue;->c:Lru/rustore/sdk/pay/internal/ue;

    .line 195
    .line 196
    if-eq v2, v5, :cond_9

    .line 197
    .line 198
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 199
    .line 200
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 201
    .line 202
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    check-cast v2, Lru/rustore/sdk/pay/internal/tt;

    .line 207
    .line 208
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/tt;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 209
    .line 210
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 211
    .line 212
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 213
    .line 214
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    check-cast v2, Lru/rustore/sdk/pay/internal/jp;

    .line 219
    .line 220
    instance-of v2, v2, Lru/rustore/sdk/pay/internal/jp$b;

    .line 221
    .line 222
    if-nez v2, :cond_7

    .line 223
    .line 224
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 225
    .line 226
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 227
    .line 228
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    check-cast v2, Lru/rustore/sdk/pay/internal/tt;

    .line 233
    .line 234
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/tt;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 235
    .line 236
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 237
    .line 238
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 239
    .line 240
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    check-cast v2, Lru/rustore/sdk/pay/internal/jp;

    .line 245
    .line 246
    instance-of v2, v2, Lru/rustore/sdk/pay/internal/jp$c;

    .line 247
    .line 248
    if-eqz v2, :cond_6

    .line 249
    .line 250
    goto :goto_2

    .line 251
    :cond_6
    const/4 v3, 0x0

    .line 252
    :cond_7
    :goto_2
    invoke-virtual {v0, p1, v1, v3}, Lru/rustore/sdk/pay/internal/gh;->a(Lru/rustore/sdk/pay/internal/sa;Lru/rustore/sdk/pay/internal/rd;Z)V

    .line 253
    .line 254
    .line 255
    goto :goto_3

    .line 256
    :cond_8
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/fh$a;

    .line 257
    .line 258
    if-eqz v2, :cond_9

    .line 259
    .line 260
    iget-object v9, v0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 261
    .line 262
    move-object v2, v1

    .line 263
    check-cast v2, Lru/rustore/sdk/pay/internal/fh$a;

    .line 264
    .line 265
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 266
    .line 267
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->z3:Lkotlin/Lazy;

    .line 268
    .line 269
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    check-cast v0, Lru/rustore/sdk/pay/internal/dt;

    .line 274
    .line 275
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/sa;->a:Ljava/util/List;

    .line 276
    .line 277
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    invoke-static {p1, v7, v4, v4}, Lru/rustore/sdk/pay/internal/dt;->a(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;ZZ)Ljava/util/List;

    .line 281
    .line 282
    .line 283
    move-result-object v3

    .line 284
    const/4 v6, 0x0

    .line 285
    const/16 v8, 0xbe

    .line 286
    .line 287
    const/4 v4, 0x0

    .line 288
    const/4 v5, 0x0

    .line 289
    invoke-static/range {v2 .. v8}, Lru/rustore/sdk/pay/internal/fh$a;->a(Lru/rustore/sdk/pay/internal/fh$a;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;I)Lru/rustore/sdk/pay/internal/fh$a;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    invoke-virtual {v9, p1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 294
    .line 295
    .line 296
    :cond_9
    :goto_3
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 297
    .line 298
    return-object p1
.end method
