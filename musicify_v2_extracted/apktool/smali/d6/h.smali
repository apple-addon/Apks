.class public final Ld6/h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ld6/a$a;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "coil.intercept.EngineInterceptor$transform$3"
    f = "EngineInterceptor.kt"
    l = {
        0xf6
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/util/List;

.field public b:Li6/k;

.field public c:I

.field public d:I

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ld6/a;

.field public final synthetic h:Ld6/a$a;

.field public final synthetic j:Li6/k;

.field public final synthetic k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ll6/c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:LX5/c;

.field public final synthetic x:Li6/g;


# direct methods
.method public constructor <init>(Ld6/a;Ld6/a$a;Li6/k;Ljava/util/List;LX5/c;Li6/g;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld6/a;",
            "Ld6/a$a;",
            "Li6/k;",
            "Ljava/util/List<",
            "+",
            "Ll6/c;",
            ">;",
            "LX5/c;",
            "Li6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ld6/h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ld6/h;->g:Ld6/a;

    .line 2
    .line 3
    iput-object p2, p0, Ld6/h;->h:Ld6/a$a;

    .line 4
    .line 5
    iput-object p3, p0, Ld6/h;->j:Li6/k;

    .line 6
    .line 7
    iput-object p4, p0, Ld6/h;->k:Ljava/util/List;

    .line 8
    .line 9
    iput-object p5, p0, Ld6/h;->l:LX5/c;

    .line 10
    .line 11
    iput-object p6, p0, Ld6/h;->x:Li6/g;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ld6/h;

    .line 2
    .line 3
    iget-object v5, p0, Ld6/h;->l:LX5/c;

    .line 4
    .line 5
    iget-object v6, p0, Ld6/h;->x:Li6/g;

    .line 6
    .line 7
    iget-object v1, p0, Ld6/h;->g:Ld6/a;

    .line 8
    .line 9
    iget-object v2, p0, Ld6/h;->h:Ld6/a$a;

    .line 10
    .line 11
    iget-object v3, p0, Ld6/h;->j:Li6/k;

    .line 12
    .line 13
    iget-object v4, p0, Ld6/h;->k:Ljava/util/List;

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Ld6/h;-><init>(Ld6/a;Ld6/a$a;Li6/k;Ljava/util/List;LX5/c;Li6/g;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, v0, Ld6/h;->f:Ljava/lang/Object;

    .line 20
    .line 21
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Ld6/h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ld6/h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ld6/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Ld6/h;->e:I

    .line 6
    .line 7
    iget-object v3, v0, Ld6/h;->h:Ld6/a$a;

    .line 8
    .line 9
    iget-object v4, v0, Ld6/h;->x:Li6/g;

    .line 10
    .line 11
    iget-object v5, v0, Ld6/h;->l:LX5/c;

    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    if-ne v2, v6, :cond_0

    .line 17
    .line 18
    iget v2, v0, Ld6/h;->d:I

    .line 19
    .line 20
    iget v7, v0, Ld6/h;->c:I

    .line 21
    .line 22
    iget-object v8, v0, Ld6/h;->b:Li6/k;

    .line 23
    .line 24
    iget-object v9, v0, Ld6/h;->a:Ljava/util/List;

    .line 25
    .line 26
    check-cast v9, Ljava/util/List;

    .line 27
    .line 28
    iget-object v10, v0, Ld6/h;->f:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v10, LNj/G;

    .line 31
    .line 32
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    move v13, v6

    .line 36
    move-object v6, v10

    .line 37
    move-object v10, v9

    .line 38
    move-object/from16 v9, p1

    .line 39
    .line 40
    goto/16 :goto_3

    .line 41
    .line 42
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw v0

    .line 50
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object v2, v0, Ld6/h;->f:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v2, LNj/G;

    .line 56
    .line 57
    iget-object v7, v0, Ld6/h;->g:Ld6/a;

    .line 58
    .line 59
    iget-object v8, v3, Ld6/a$a;->a:Landroid/graphics/drawable/Drawable;

    .line 60
    .line 61
    instance-of v9, v8, Landroid/graphics/drawable/BitmapDrawable;

    .line 62
    .line 63
    iget-object v10, v0, Ld6/h;->k:Ljava/util/List;

    .line 64
    .line 65
    iget-object v11, v0, Ld6/h;->j:Li6/k;

    .line 66
    .line 67
    const/16 v13, 0x2e

    .line 68
    .line 69
    const-string v14, " to apply transformations: "

    .line 70
    .line 71
    const-string v6, "EngineInterceptor"

    .line 72
    .line 73
    iget-object v7, v7, Ld6/a;->d:LD1/v;

    .line 74
    .line 75
    if-eqz v9, :cond_4

    .line 76
    .line 77
    move-object v9, v8

    .line 78
    check-cast v9, Landroid/graphics/drawable/BitmapDrawable;

    .line 79
    .line 80
    invoke-virtual {v9}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 85
    .line 86
    .line 87
    move-result-object v16

    .line 88
    if-nez v16, :cond_2

    .line 89
    .line 90
    sget-object v16, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 91
    .line 92
    :cond_2
    move-object/from16 v12, v16

    .line 93
    .line 94
    sget-object v15, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    .line 95
    .line 96
    invoke-static {v15, v12}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v15

    .line 100
    if-eqz v15, :cond_3

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_3
    if-eqz v7, :cond_5

    .line 104
    .line 105
    new-instance v9, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    const-string v15, "Converting bitmap with config "

    .line 108
    .line 109
    invoke-direct {v9, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v9, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v9, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v9

    .line 128
    const/4 v12, 0x0

    .line 129
    const/4 v13, 0x4

    .line 130
    invoke-virtual {v7, v6, v13, v9, v12}, LD1/v;->h(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_4
    if-eqz v7, :cond_5

    .line 135
    .line 136
    new-instance v9, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    const-string v12, "Converting drawable of type "

    .line 139
    .line 140
    invoke-direct {v9, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    move-result-object v12

    .line 147
    invoke-virtual {v12}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v12

    .line 151
    invoke-virtual {v9, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v9, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v9

    .line 167
    const/4 v12, 0x0

    .line 168
    const/4 v13, 0x4

    .line 169
    invoke-virtual {v7, v6, v13, v9, v12}, LD1/v;->h(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 170
    .line 171
    .line 172
    :cond_5
    :goto_0
    iget-object v6, v11, Li6/k;->b:Landroid/graphics/Bitmap$Config;

    .line 173
    .line 174
    iget-object v7, v11, Li6/k;->d:Lj6/g;

    .line 175
    .line 176
    iget-object v9, v11, Li6/k;->e:Lj6/f;

    .line 177
    .line 178
    iget-boolean v12, v11, Li6/k;->f:Z

    .line 179
    .line 180
    invoke-static {v8, v6, v7, v9, v12}, Ln6/i;->a(Landroid/graphics/drawable/Drawable;Landroid/graphics/Bitmap$Config;Lj6/g;Lj6/f;Z)Landroid/graphics/Bitmap;

    .line 181
    .line 182
    .line 183
    move-result-object v9

    .line 184
    :goto_1
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 185
    .line 186
    .line 187
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 188
    .line 189
    .line 190
    move-result v6

    .line 191
    const/4 v7, 0x0

    .line 192
    move v8, v6

    .line 193
    move-object v6, v2

    .line 194
    move v2, v8

    .line 195
    move-object v8, v11

    .line 196
    :goto_2
    if-ge v7, v2, :cond_7

    .line 197
    .line 198
    invoke-interface {v10, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v11

    .line 202
    check-cast v11, Ll6/c;

    .line 203
    .line 204
    iget-object v12, v8, Li6/k;->d:Lj6/g;

    .line 205
    .line 206
    iput-object v6, v0, Ld6/h;->f:Ljava/lang/Object;

    .line 207
    .line 208
    move-object v13, v10

    .line 209
    check-cast v13, Ljava/util/List;

    .line 210
    .line 211
    iput-object v13, v0, Ld6/h;->a:Ljava/util/List;

    .line 212
    .line 213
    iput-object v8, v0, Ld6/h;->b:Li6/k;

    .line 214
    .line 215
    iput v7, v0, Ld6/h;->c:I

    .line 216
    .line 217
    iput v2, v0, Ld6/h;->d:I

    .line 218
    .line 219
    const/4 v13, 0x1

    .line 220
    iput v13, v0, Ld6/h;->e:I

    .line 221
    .line 222
    invoke-interface {v11, v9, v12}, Ll6/c;->b(Landroid/graphics/Bitmap;Lj6/g;)Landroid/graphics/Bitmap;

    .line 223
    .line 224
    .line 225
    move-result-object v9

    .line 226
    if-ne v9, v1, :cond_6

    .line 227
    .line 228
    return-object v1

    .line 229
    :cond_6
    :goto_3
    check-cast v9, Landroid/graphics/Bitmap;

    .line 230
    .line 231
    invoke-static {v6}, LNj/H;->f(LNj/G;)V

    .line 232
    .line 233
    .line 234
    add-int/2addr v7, v13

    .line 235
    goto :goto_2

    .line 236
    :cond_7
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 237
    .line 238
    .line 239
    iget-object v0, v4, Li6/g;->a:Landroid/content/Context;

    .line 240
    .line 241
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    new-instance v1, Landroid/graphics/drawable/BitmapDrawable;

    .line 246
    .line 247
    invoke-direct {v1, v0, v9}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 248
    .line 249
    .line 250
    new-instance v0, Ld6/a$a;

    .line 251
    .line 252
    iget-boolean v2, v3, Ld6/a$a;->b:Z

    .line 253
    .line 254
    iget-object v4, v3, Ld6/a$a;->c:LZ5/f;

    .line 255
    .line 256
    iget-object v3, v3, Ld6/a$a;->d:Ljava/lang/String;

    .line 257
    .line 258
    invoke-direct {v0, v1, v2, v4, v3}, Ld6/a$a;-><init>(Landroid/graphics/drawable/Drawable;ZLZ5/f;Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    return-object v0
.end method
