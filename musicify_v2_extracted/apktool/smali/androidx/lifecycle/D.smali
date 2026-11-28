.class public final Landroidx/lifecycle/D;
.super Landroidx/lifecycle/u;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/D$a;
    }
.end annotation


# instance fields
.field public final b:Z

.field public c:Ls/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls/a<",
            "Landroidx/lifecycle/B;",
            "Landroidx/lifecycle/D$a;",
            ">;"
        }
    .end annotation
.end field

.field public d:Landroidx/lifecycle/u$b;

.field public final e:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/lifecycle/C;",
            ">;"
        }
    .end annotation
.end field

.field public f:I

.field public g:Z

.field public h:Z

.field public final i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/lifecycle/u$b;",
            ">;"
        }
    .end annotation
.end field

.field public final j:LQj/y0;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/C;)V
    .locals 1

    const-string v0, "provider"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 8
    invoke-direct {p0, p1, v0}, Landroidx/lifecycle/D;-><init>(Landroidx/lifecycle/C;Z)V

    return-void
.end method

.method public constructor <init>(Landroidx/lifecycle/C;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/u;-><init>()V

    .line 2
    iput-boolean p2, p0, Landroidx/lifecycle/D;->b:Z

    .line 3
    new-instance p2, Ls/a;

    invoke-direct {p2}, Ls/a;-><init>()V

    iput-object p2, p0, Landroidx/lifecycle/D;->c:Ls/a;

    .line 4
    sget-object p2, Landroidx/lifecycle/u$b;->INITIALIZED:Landroidx/lifecycle/u$b;

    iput-object p2, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/lifecycle/D;->i:Ljava/util/ArrayList;

    .line 6
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Landroidx/lifecycle/D;->e:Ljava/lang/ref/WeakReference;

    .line 7
    invoke-static {p2}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object p1

    iput-object p1, p0, Landroidx/lifecycle/D;->j:LQj/y0;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/B;)V
    .locals 10

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/D;->i:Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const-string v2, "observer"

    .line 5
    .line 6
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v2, "addObserver"

    .line 10
    .line 11
    invoke-virtual {p0, v2}, Landroidx/lifecycle/D;->f(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 15
    .line 16
    sget-object v3, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 17
    .line 18
    if-ne v2, v3, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object v3, Landroidx/lifecycle/u$b;->INITIALIZED:Landroidx/lifecycle/u$b;

    .line 22
    .line 23
    :goto_0
    new-instance v2, Landroidx/lifecycle/D$a;

    .line 24
    .line 25
    const-string v4, "initialState"

    .line 26
    .line 27
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 31
    .line 32
    .line 33
    sget-object v4, Landroidx/lifecycle/G;->a:Ljava/util/HashMap;

    .line 34
    .line 35
    instance-of v4, p1, Landroidx/lifecycle/A;

    .line 36
    .line 37
    instance-of v5, p1, Landroidx/lifecycle/h;

    .line 38
    .line 39
    const/4 v6, 0x0

    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    if-eqz v5, :cond_1

    .line 43
    .line 44
    new-instance v4, Landroidx/lifecycle/i;

    .line 45
    .line 46
    move-object v5, p1

    .line 47
    check-cast v5, Landroidx/lifecycle/h;

    .line 48
    .line 49
    move-object v7, p1

    .line 50
    check-cast v7, Landroidx/lifecycle/A;

    .line 51
    .line 52
    invoke-direct {v4, v5, v7}, Landroidx/lifecycle/i;-><init>(Landroidx/lifecycle/h;Landroidx/lifecycle/A;)V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_1
    if-eqz v5, :cond_2

    .line 57
    .line 58
    new-instance v4, Landroidx/lifecycle/i;

    .line 59
    .line 60
    move-object v5, p1

    .line 61
    check-cast v5, Landroidx/lifecycle/h;

    .line 62
    .line 63
    const/4 v7, 0x0

    .line 64
    invoke-direct {v4, v5, v7}, Landroidx/lifecycle/i;-><init>(Landroidx/lifecycle/h;Landroidx/lifecycle/A;)V

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    if-eqz v4, :cond_3

    .line 69
    .line 70
    move-object v4, p1

    .line 71
    check-cast v4, Landroidx/lifecycle/A;

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-static {v4}, Landroidx/lifecycle/G;->b(Ljava/lang/Class;)I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    const/4 v7, 0x2

    .line 83
    if-ne v5, v7, :cond_6

    .line 84
    .line 85
    sget-object v5, Landroidx/lifecycle/G;->b:Ljava/util/HashMap;

    .line 86
    .line 87
    invoke-virtual {v5, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    check-cast v4, Ljava/util/List;

    .line 95
    .line 96
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-ne v5, v1, :cond_4

    .line 101
    .line 102
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    check-cast v4, Ljava/lang/reflect/Constructor;

    .line 107
    .line 108
    invoke-static {v4, p1}, Landroidx/lifecycle/G;->a(Ljava/lang/reflect/Constructor;Landroidx/lifecycle/B;)Landroidx/lifecycle/p;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    new-instance v5, Landroidx/lifecycle/Z;

    .line 113
    .line 114
    invoke-direct {v5, v4}, Landroidx/lifecycle/Z;-><init>(Landroidx/lifecycle/p;)V

    .line 115
    .line 116
    .line 117
    move-object v4, v5

    .line 118
    goto :goto_2

    .line 119
    :cond_4
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    new-array v7, v5, [Landroidx/lifecycle/p;

    .line 124
    .line 125
    move v8, v6

    .line 126
    :goto_1
    if-ge v8, v5, :cond_5

    .line 127
    .line 128
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v9

    .line 132
    check-cast v9, Ljava/lang/reflect/Constructor;

    .line 133
    .line 134
    invoke-static {v9, p1}, Landroidx/lifecycle/G;->a(Ljava/lang/reflect/Constructor;Landroidx/lifecycle/B;)Landroidx/lifecycle/p;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    aput-object v9, v7, v8

    .line 139
    .line 140
    add-int/2addr v8, v1

    .line 141
    goto :goto_1

    .line 142
    :cond_5
    new-instance v4, Landroidx/lifecycle/e;

    .line 143
    .line 144
    invoke-direct {v4, v7}, Landroidx/lifecycle/e;-><init>([Landroidx/lifecycle/p;)V

    .line 145
    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_6
    new-instance v4, Landroidx/lifecycle/O;

    .line 149
    .line 150
    invoke-direct {v4, p1}, Landroidx/lifecycle/O;-><init>(Landroidx/lifecycle/B;)V

    .line 151
    .line 152
    .line 153
    :goto_2
    iput-object v4, v2, Landroidx/lifecycle/D$a;->b:Landroidx/lifecycle/A;

    .line 154
    .line 155
    iput-object v3, v2, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 156
    .line 157
    iget-object v3, p0, Landroidx/lifecycle/D;->c:Ls/a;

    .line 158
    .line 159
    invoke-virtual {v3, p1, v2}, Ls/a;->e(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    check-cast v3, Landroidx/lifecycle/D$a;

    .line 164
    .line 165
    if-eqz v3, :cond_7

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_7
    iget-object v3, p0, Landroidx/lifecycle/D;->e:Ljava/lang/ref/WeakReference;

    .line 169
    .line 170
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    check-cast v3, Landroidx/lifecycle/C;

    .line 175
    .line 176
    if-nez v3, :cond_8

    .line 177
    .line 178
    :goto_3
    return-void

    .line 179
    :cond_8
    iget v4, p0, Landroidx/lifecycle/D;->f:I

    .line 180
    .line 181
    if-nez v4, :cond_9

    .line 182
    .line 183
    iget-boolean v4, p0, Landroidx/lifecycle/D;->g:Z

    .line 184
    .line 185
    if-eqz v4, :cond_a

    .line 186
    .line 187
    :cond_9
    move v6, v1

    .line 188
    :cond_a
    invoke-virtual {p0, p1}, Landroidx/lifecycle/D;->e(Landroidx/lifecycle/B;)Landroidx/lifecycle/u$b;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    iget v5, p0, Landroidx/lifecycle/D;->f:I

    .line 193
    .line 194
    add-int/2addr v5, v1

    .line 195
    iput v5, p0, Landroidx/lifecycle/D;->f:I

    .line 196
    .line 197
    :goto_4
    iget-object v5, v2, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 198
    .line 199
    invoke-virtual {v5, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    if-gez v4, :cond_c

    .line 204
    .line 205
    iget-object v4, p0, Landroidx/lifecycle/D;->c:Ls/a;

    .line 206
    .line 207
    iget-object v4, v4, Ls/a;->e:Ljava/util/HashMap;

    .line 208
    .line 209
    invoke-virtual {v4, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    if-eqz v4, :cond_c

    .line 214
    .line 215
    iget-object v4, v2, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 216
    .line 217
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    sget-object v4, Landroidx/lifecycle/u$a;->Companion:Landroidx/lifecycle/u$a$a;

    .line 221
    .line 222
    iget-object v5, v2, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 223
    .line 224
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 225
    .line 226
    .line 227
    invoke-static {v5}, Landroidx/lifecycle/u$a$a;->b(Landroidx/lifecycle/u$b;)Landroidx/lifecycle/u$a;

    .line 228
    .line 229
    .line 230
    move-result-object v4

    .line 231
    if-eqz v4, :cond_b

    .line 232
    .line 233
    invoke-virtual {v2, v3, v4}, Landroidx/lifecycle/D$a;->a(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 237
    .line 238
    .line 239
    move-result v4

    .line 240
    sub-int/2addr v4, v1

    .line 241
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    invoke-virtual {p0, p1}, Landroidx/lifecycle/D;->e(Landroidx/lifecycle/B;)Landroidx/lifecycle/u$b;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    goto :goto_4

    .line 249
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 250
    .line 251
    new-instance p1, Ljava/lang/StringBuilder;

    .line 252
    .line 253
    const-string v0, "no event up from "

    .line 254
    .line 255
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    iget-object v0, v2, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 259
    .line 260
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    throw p0

    .line 271
    :cond_c
    if-nez v6, :cond_d

    .line 272
    .line 273
    invoke-virtual {p0}, Landroidx/lifecycle/D;->j()V

    .line 274
    .line 275
    .line 276
    :cond_d
    iget p1, p0, Landroidx/lifecycle/D;->f:I

    .line 277
    .line 278
    add-int/lit8 p1, p1, -0x1

    .line 279
    .line 280
    iput p1, p0, Landroidx/lifecycle/D;->f:I

    .line 281
    .line 282
    return-void
.end method

.method public final b()Landroidx/lifecycle/u$b;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()LQj/l0;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/lifecycle/D;->j:LQj/y0;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final d(Landroidx/lifecycle/B;)V
    .locals 1

    .line 1
    const-string v0, "observer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "removeObserver"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/lifecycle/D;->f(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Landroidx/lifecycle/D;->c:Ls/a;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ls/a;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final e(Landroidx/lifecycle/B;)Landroidx/lifecycle/u$b;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/D;->c:Ls/a;

    .line 2
    .line 3
    iget-object v0, v0, Ls/a;->e:Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ls/b$c;

    .line 17
    .line 18
    iget-object p1, p1, Ls/b$c;->d:Ls/b$c;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object p1, v2

    .line 22
    :goto_0
    if-eqz p1, :cond_1

    .line 23
    .line 24
    iget-object p1, p1, Ls/b$c;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Landroidx/lifecycle/D$a;

    .line 27
    .line 28
    iget-object p1, p1, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object p1, v2

    .line 32
    :goto_1
    iget-object v0, p0, Landroidx/lifecycle/D;->i:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    invoke-static {v1, v0}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    move-object v2, v0

    .line 46
    check-cast v2, Landroidx/lifecycle/u$b;

    .line 47
    .line 48
    :cond_2
    iget-object p0, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 49
    .line 50
    const-string v0, "state1"

    .line 51
    .line 52
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    invoke-virtual {p1, p0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-gez v0, :cond_3

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    move-object p1, p0

    .line 65
    :goto_2
    if-eqz v2, :cond_4

    .line 66
    .line 67
    invoke-virtual {v2, p1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-gez p0, :cond_4

    .line 72
    .line 73
    return-object v2

    .line 74
    :cond_4
    return-object p1
.end method

.method public final f(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-boolean p0, p0, Landroidx/lifecycle/D;->b:Z

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Lr/c;->h1()Lr/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget-object p0, p0, Lr/c;->b:Lr/d;

    .line 10
    .line 11
    invoke-virtual {p0}, Lr/d;->h1()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-string p0, "Method "

    .line 19
    .line 20
    const-string v0, " must be called on the main thread"

    .line 21
    .line 22
    invoke-static {p0, p1, v0}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1

    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method public final g(Landroidx/lifecycle/u$a;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "handleLifecycleEvent"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/lifecycle/D;->f(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroidx/lifecycle/u$a;->a()Landroidx/lifecycle/u$b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Landroidx/lifecycle/D;->h(Landroidx/lifecycle/u$b;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final h(Landroidx/lifecycle/u$b;)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/lifecycle/D;->e:Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/lifecycle/C;

    .line 14
    .line 15
    iget-object v1, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 16
    .line 17
    const-string v2, "current"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v2, "next"

    .line 23
    .line 24
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget-object v2, Landroidx/lifecycle/u$b;->INITIALIZED:Landroidx/lifecycle/u$b;

    .line 28
    .line 29
    if-ne v1, v2, :cond_2

    .line 30
    .line 31
    sget-object v2, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 32
    .line 33
    if-eq p1, v2, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v2, "State must be at least \'"

    .line 41
    .line 42
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sget-object v2, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v2, "\' to be moved to \'"

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string p1, "\' in component "

    .line 59
    .line 60
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p0

    .line 78
    :cond_2
    :goto_0
    sget-object v2, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 79
    .line 80
    if-ne v1, v2, :cond_4

    .line 81
    .line 82
    if-ne v1, p1, :cond_3

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 86
    .line 87
    new-instance v1, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    const-string v3, "State is \'"

    .line 90
    .line 91
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v2, "\' and cannot be moved to `"

    .line 98
    .line 99
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const-string p1, "` in component "

    .line 106
    .line 107
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p0

    .line 125
    :cond_4
    :goto_1
    iput-object p1, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 126
    .line 127
    iget-boolean p1, p0, Landroidx/lifecycle/D;->g:Z

    .line 128
    .line 129
    const/4 v0, 0x1

    .line 130
    if-nez p1, :cond_7

    .line 131
    .line 132
    iget p1, p0, Landroidx/lifecycle/D;->f:I

    .line 133
    .line 134
    if-eqz p1, :cond_5

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_5
    iput-boolean v0, p0, Landroidx/lifecycle/D;->g:Z

    .line 138
    .line 139
    invoke-virtual {p0}, Landroidx/lifecycle/D;->j()V

    .line 140
    .line 141
    .line 142
    const/4 p1, 0x0

    .line 143
    iput-boolean p1, p0, Landroidx/lifecycle/D;->g:Z

    .line 144
    .line 145
    iget-object p1, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 146
    .line 147
    if-ne p1, v2, :cond_6

    .line 148
    .line 149
    new-instance p1, Ls/a;

    .line 150
    .line 151
    invoke-direct {p1}, Ls/a;-><init>()V

    .line 152
    .line 153
    .line 154
    iput-object p1, p0, Landroidx/lifecycle/D;->c:Ls/a;

    .line 155
    .line 156
    :cond_6
    :goto_2
    return-void

    .line 157
    :cond_7
    :goto_3
    iput-boolean v0, p0, Landroidx/lifecycle/D;->h:Z

    .line 158
    .line 159
    return-void
.end method

.method public final i(Landroidx/lifecycle/u$b;)V
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "setCurrentState"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/lifecycle/D;->f(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroidx/lifecycle/D;->h(Landroidx/lifecycle/u$b;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final j()V
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/D;->e:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/lifecycle/C;

    .line 8
    .line 9
    if-eqz v0, :cond_8

    .line 10
    .line 11
    :cond_0
    iget-object v1, p0, Landroidx/lifecycle/D;->c:Ls/a;

    .line 12
    .line 13
    iget v2, v1, Ls/b;->d:I

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    iget-object v1, v1, Ls/b;->a:Ls/b$c;

    .line 20
    .line 21
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, v1, Ls/b$c;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v1, Landroidx/lifecycle/D$a;

    .line 27
    .line 28
    iget-object v1, v1, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 29
    .line 30
    iget-object v2, p0, Landroidx/lifecycle/D;->c:Ls/a;

    .line 31
    .line 32
    iget-object v2, v2, Ls/b;->b:Ls/b$c;

    .line 33
    .line 34
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object v2, v2, Ls/b$c;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v2, Landroidx/lifecycle/D$a;

    .line 40
    .line 41
    iget-object v2, v2, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 42
    .line 43
    if-ne v1, v2, :cond_2

    .line 44
    .line 45
    iget-object v1, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 46
    .line 47
    if-ne v1, v2, :cond_2

    .line 48
    .line 49
    :goto_0
    iput-boolean v3, p0, Landroidx/lifecycle/D;->h:Z

    .line 50
    .line 51
    iget-object v0, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 52
    .line 53
    iget-object p0, p0, Landroidx/lifecycle/D;->j:LQj/y0;

    .line 54
    .line 55
    invoke-virtual {p0, v0}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    iput-boolean v3, p0, Landroidx/lifecycle/D;->h:Z

    .line 60
    .line 61
    iget-object v1, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 62
    .line 63
    iget-object v2, p0, Landroidx/lifecycle/D;->c:Ls/a;

    .line 64
    .line 65
    iget-object v2, v2, Ls/b;->a:Ls/b$c;

    .line 66
    .line 67
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object v2, v2, Ls/b$c;->b:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v2, Landroidx/lifecycle/D$a;

    .line 73
    .line 74
    iget-object v2, v2, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 75
    .line 76
    invoke-virtual {v1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-gez v1, :cond_5

    .line 81
    .line 82
    iget-object v1, p0, Landroidx/lifecycle/D;->c:Ls/a;

    .line 83
    .line 84
    new-instance v2, Ls/b$b;

    .line 85
    .line 86
    iget-object v3, v1, Ls/b;->b:Ls/b$c;

    .line 87
    .line 88
    iget-object v4, v1, Ls/b;->a:Ls/b$c;

    .line 89
    .line 90
    invoke-direct {v2, v3, v4}, Ls/b$e;-><init>(Ls/b$c;Ls/b$c;)V

    .line 91
    .line 92
    .line 93
    iget-object v1, v1, Ls/b;->c:Ljava/util/WeakHashMap;

    .line 94
    .line 95
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 96
    .line 97
    invoke-virtual {v1, v2, v3}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    :cond_3
    invoke-virtual {v2}, Ls/b$e;->hasNext()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_5

    .line 105
    .line 106
    iget-boolean v1, p0, Landroidx/lifecycle/D;->h:Z

    .line 107
    .line 108
    if-nez v1, :cond_5

    .line 109
    .line 110
    invoke-virtual {v2}, Ls/b$e;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Ljava/util/Map$Entry;

    .line 115
    .line 116
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    check-cast v3, Landroidx/lifecycle/B;

    .line 124
    .line 125
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    check-cast v1, Landroidx/lifecycle/D$a;

    .line 130
    .line 131
    :goto_1
    iget-object v4, v1, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 132
    .line 133
    iget-object v5, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 134
    .line 135
    invoke-virtual {v4, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    if-lez v4, :cond_3

    .line 140
    .line 141
    iget-boolean v4, p0, Landroidx/lifecycle/D;->h:Z

    .line 142
    .line 143
    if-nez v4, :cond_3

    .line 144
    .line 145
    iget-object v4, p0, Landroidx/lifecycle/D;->c:Ls/a;

    .line 146
    .line 147
    iget-object v4, v4, Ls/a;->e:Ljava/util/HashMap;

    .line 148
    .line 149
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    if-eqz v4, :cond_3

    .line 154
    .line 155
    sget-object v4, Landroidx/lifecycle/u$a;->Companion:Landroidx/lifecycle/u$a$a;

    .line 156
    .line 157
    iget-object v5, v1, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 158
    .line 159
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    invoke-static {v5}, Landroidx/lifecycle/u$a$a;->a(Landroidx/lifecycle/u$b;)Landroidx/lifecycle/u$a;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    if-eqz v4, :cond_4

    .line 167
    .line 168
    invoke-virtual {v4}, Landroidx/lifecycle/u$a;->a()Landroidx/lifecycle/u$b;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    iget-object v6, p0, Landroidx/lifecycle/D;->i:Ljava/util/ArrayList;

    .line 173
    .line 174
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    invoke-virtual {v1, v0, v4}, Landroidx/lifecycle/D$a;->a(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V

    .line 178
    .line 179
    .line 180
    iget-object v4, p0, Landroidx/lifecycle/D;->i:Ljava/util/ArrayList;

    .line 181
    .line 182
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 183
    .line 184
    .line 185
    move-result v5

    .line 186
    add-int/lit8 v5, v5, -0x1

    .line 187
    .line 188
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 193
    .line 194
    new-instance v0, Ljava/lang/StringBuilder;

    .line 195
    .line 196
    const-string v2, "no event down from "

    .line 197
    .line 198
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    iget-object v1, v1, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 202
    .line 203
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    throw p0

    .line 214
    :cond_5
    iget-object v1, p0, Landroidx/lifecycle/D;->c:Ls/a;

    .line 215
    .line 216
    iget-object v1, v1, Ls/b;->b:Ls/b$c;

    .line 217
    .line 218
    iget-boolean v2, p0, Landroidx/lifecycle/D;->h:Z

    .line 219
    .line 220
    if-nez v2, :cond_0

    .line 221
    .line 222
    if-eqz v1, :cond_0

    .line 223
    .line 224
    iget-object v2, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 225
    .line 226
    iget-object v1, v1, Ls/b$c;->b:Ljava/lang/Object;

    .line 227
    .line 228
    check-cast v1, Landroidx/lifecycle/D$a;

    .line 229
    .line 230
    iget-object v1, v1, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 231
    .line 232
    invoke-virtual {v2, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    if-lez v1, :cond_0

    .line 237
    .line 238
    iget-object v1, p0, Landroidx/lifecycle/D;->c:Ls/a;

    .line 239
    .line 240
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 241
    .line 242
    .line 243
    new-instance v2, Ls/b$d;

    .line 244
    .line 245
    invoke-direct {v2, v1}, Ls/b$d;-><init>(Ls/b;)V

    .line 246
    .line 247
    .line 248
    iget-object v1, v1, Ls/b;->c:Ljava/util/WeakHashMap;

    .line 249
    .line 250
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 251
    .line 252
    invoke-virtual {v1, v2, v3}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    :cond_6
    invoke-virtual {v2}, Ls/b$d;->hasNext()Z

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    if-eqz v1, :cond_0

    .line 260
    .line 261
    iget-boolean v1, p0, Landroidx/lifecycle/D;->h:Z

    .line 262
    .line 263
    if-nez v1, :cond_0

    .line 264
    .line 265
    invoke-virtual {v2}, Ls/b$d;->next()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    check-cast v1, Ljava/util/Map$Entry;

    .line 270
    .line 271
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    check-cast v3, Landroidx/lifecycle/B;

    .line 276
    .line 277
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    check-cast v1, Landroidx/lifecycle/D$a;

    .line 282
    .line 283
    :goto_2
    iget-object v4, v1, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 284
    .line 285
    iget-object v5, p0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 286
    .line 287
    invoke-virtual {v4, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 288
    .line 289
    .line 290
    move-result v4

    .line 291
    if-gez v4, :cond_6

    .line 292
    .line 293
    iget-boolean v4, p0, Landroidx/lifecycle/D;->h:Z

    .line 294
    .line 295
    if-nez v4, :cond_6

    .line 296
    .line 297
    iget-object v4, p0, Landroidx/lifecycle/D;->c:Ls/a;

    .line 298
    .line 299
    iget-object v4, v4, Ls/a;->e:Ljava/util/HashMap;

    .line 300
    .line 301
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v4

    .line 305
    if-eqz v4, :cond_6

    .line 306
    .line 307
    iget-object v4, v1, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 308
    .line 309
    iget-object v5, p0, Landroidx/lifecycle/D;->i:Ljava/util/ArrayList;

    .line 310
    .line 311
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    sget-object v4, Landroidx/lifecycle/u$a;->Companion:Landroidx/lifecycle/u$a$a;

    .line 315
    .line 316
    iget-object v5, v1, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 317
    .line 318
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 319
    .line 320
    .line 321
    invoke-static {v5}, Landroidx/lifecycle/u$a$a;->b(Landroidx/lifecycle/u$b;)Landroidx/lifecycle/u$a;

    .line 322
    .line 323
    .line 324
    move-result-object v4

    .line 325
    if-eqz v4, :cond_7

    .line 326
    .line 327
    invoke-virtual {v1, v0, v4}, Landroidx/lifecycle/D$a;->a(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V

    .line 328
    .line 329
    .line 330
    iget-object v4, p0, Landroidx/lifecycle/D;->i:Ljava/util/ArrayList;

    .line 331
    .line 332
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 333
    .line 334
    .line 335
    move-result v5

    .line 336
    add-int/lit8 v5, v5, -0x1

    .line 337
    .line 338
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    goto :goto_2

    .line 342
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 343
    .line 344
    new-instance v0, Ljava/lang/StringBuilder;

    .line 345
    .line 346
    const-string v2, "no event up from "

    .line 347
    .line 348
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    iget-object v1, v1, Landroidx/lifecycle/D$a;->a:Landroidx/lifecycle/u$b;

    .line 352
    .line 353
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    throw p0

    .line 364
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 365
    .line 366
    const-string v0, "LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state."

    .line 367
    .line 368
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    throw p0
.end method
