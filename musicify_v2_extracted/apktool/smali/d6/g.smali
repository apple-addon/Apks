.class public final Ld6/g;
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
        "Li6/o;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "coil.intercept.EngineInterceptor$intercept$2"
    f = "EngineInterceptor.kt"
    l = {
        0x4d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ld6/a;

.field public final synthetic c:Li6/g;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Li6/k;

.field public final synthetic f:LX5/c;

.field public final synthetic g:Lg6/b$a;

.field public final synthetic h:Ld6/k;


# direct methods
.method public constructor <init>(Ld6/a;Li6/g;Ljava/lang/Object;Li6/k;LX5/c;Lg6/b$a;Ld6/k;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld6/g;->b:Ld6/a;

    .line 2
    .line 3
    iput-object p2, p0, Ld6/g;->c:Li6/g;

    .line 4
    .line 5
    iput-object p3, p0, Ld6/g;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p4, p0, Ld6/g;->e:Li6/k;

    .line 8
    .line 9
    iput-object p5, p0, Ld6/g;->f:LX5/c;

    .line 10
    .line 11
    iput-object p6, p0, Ld6/g;->g:Lg6/b$a;

    .line 12
    .line 13
    iput-object p7, p0, Ld6/g;->h:Ld6/k;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, Ld6/g;

    .line 2
    .line 3
    iget-object v2, p0, Ld6/g;->c:Li6/g;

    .line 4
    .line 5
    iget-object v4, p0, Ld6/g;->e:Li6/k;

    .line 6
    .line 7
    iget-object v5, p0, Ld6/g;->f:LX5/c;

    .line 8
    .line 9
    iget-object v1, p0, Ld6/g;->b:Ld6/a;

    .line 10
    .line 11
    iget-object v3, p0, Ld6/g;->d:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v6, p0, Ld6/g;->g:Lg6/b$a;

    .line 14
    .line 15
    iget-object v7, p0, Ld6/g;->h:Ld6/k;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Ld6/g;-><init>(Ld6/a;Li6/g;Ljava/lang/Object;Li6/k;LX5/c;Lg6/b$a;Ld6/k;Lkotlin/coroutines/Continuation;)V

    .line 19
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
    invoke-virtual {p0, p1, p2}, Ld6/g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ld6/g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ld6/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Ld6/g;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    move-object v8, p0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v3, p0, Ld6/g;->b:Ld6/a;

    .line 27
    .line 28
    iget-object v4, p0, Ld6/g;->c:Li6/g;

    .line 29
    .line 30
    iget-object v5, p0, Ld6/g;->d:Ljava/lang/Object;

    .line 31
    .line 32
    iget-object v6, p0, Ld6/g;->e:Li6/k;

    .line 33
    .line 34
    iget-object v7, p0, Ld6/g;->f:LX5/c;

    .line 35
    .line 36
    iput v2, p0, Ld6/g;->a:I

    .line 37
    .line 38
    move-object v8, p0

    .line 39
    invoke-static/range {v3 .. v8}, Ld6/a;->c(Ld6/a;Li6/g;Ljava/lang/Object;Li6/k;LX5/c;Lgi/c;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-ne p1, v0, :cond_2

    .line 44
    .line 45
    return-object v0

    .line 46
    :cond_2
    :goto_0
    check-cast p1, Ld6/a$a;

    .line 47
    .line 48
    iget-object p0, v8, Ld6/g;->b:Ld6/a;

    .line 49
    .line 50
    iget-object p0, p0, Ld6/a;->b:Ln6/l;

    .line 51
    .line 52
    monitor-enter p0

    .line 53
    :try_start_0
    iget-object v0, p0, Ln6/l;->a:Ljava/lang/ref/WeakReference;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, LX5/n;

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    if-eqz v0, :cond_4

    .line 63
    .line 64
    iget-object v3, p0, Ln6/l;->b:Landroid/content/Context;

    .line 65
    .line 66
    if-nez v3, :cond_3

    .line 67
    .line 68
    iget-object v0, v0, LX5/n;->a:Landroid/content/Context;

    .line 69
    .line 70
    iput-object v0, p0, Ln6/l;->b:Landroid/content/Context;

    .line 71
    .line 72
    invoke-virtual {v0, p0}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :catchall_0
    move-exception v0

    .line 77
    move-object p1, v0

    .line 78
    goto/16 :goto_8

    .line 79
    .line 80
    :cond_3
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_4
    move-object v0, v1

    .line 84
    :goto_2
    if-nez v0, :cond_5

    .line 85
    .line 86
    invoke-virtual {p0}, Ln6/l;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    .line 88
    .line 89
    :cond_5
    monitor-exit p0

    .line 90
    iget-object p0, v8, Ld6/g;->b:Ld6/a;

    .line 91
    .line 92
    iget-object p0, p0, Ld6/a;->e:Lg6/c;

    .line 93
    .line 94
    iget-object v0, v8, Ld6/g;->g:Lg6/b$a;

    .line 95
    .line 96
    iget-object v3, v8, Ld6/g;->c:Li6/g;

    .line 97
    .line 98
    iget-object v3, v3, Li6/g;->o:Li6/b;

    .line 99
    .line 100
    invoke-virtual {v3}, Li6/b;->e()Z

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    const/4 v4, 0x0

    .line 105
    if-nez v3, :cond_7

    .line 106
    .line 107
    :cond_6
    :goto_3
    move p0, v4

    .line 108
    goto :goto_5

    .line 109
    :cond_7
    iget-object p0, p0, Lg6/c;->a:LX5/n;

    .line 110
    .line 111
    invoke-virtual {p0}, LX5/n;->d()Lg6/b;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-eqz p0, :cond_6

    .line 116
    .line 117
    if-nez v0, :cond_8

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_8
    iget-object v3, p1, Ld6/a$a;->a:Landroid/graphics/drawable/Drawable;

    .line 121
    .line 122
    instance-of v5, v3, Landroid/graphics/drawable/BitmapDrawable;

    .line 123
    .line 124
    if-eqz v5, :cond_9

    .line 125
    .line 126
    check-cast v3, Landroid/graphics/drawable/BitmapDrawable;

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_9
    move-object v3, v1

    .line 130
    :goto_4
    if-eqz v3, :cond_6

    .line 131
    .line 132
    invoke-virtual {v3}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    if-nez v3, :cond_a

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_a
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 140
    .line 141
    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    .line 142
    .line 143
    .line 144
    iget-boolean v6, p1, Ld6/a$a;->b:Z

    .line 145
    .line 146
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    const-string v7, "coil#is_sampled"

    .line 151
    .line 152
    invoke-interface {v5, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    iget-object v6, p1, Ld6/a$a;->d:Ljava/lang/String;

    .line 156
    .line 157
    if-eqz v6, :cond_b

    .line 158
    .line 159
    const-string v7, "coil#disk_cache_key"

    .line 160
    .line 161
    invoke-interface {v5, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    :cond_b
    new-instance v6, Lg6/b$b;

    .line 165
    .line 166
    invoke-direct {v6, v3, v5}, Lg6/b$b;-><init>(Landroid/graphics/Bitmap;Ljava/util/Map;)V

    .line 167
    .line 168
    .line 169
    invoke-interface {p0, v0, v6}, Lg6/b;->c(Lg6/b$a;Lg6/b$b;)V

    .line 170
    .line 171
    .line 172
    move p0, v2

    .line 173
    :goto_5
    iget-object v6, p1, Ld6/a$a;->a:Landroid/graphics/drawable/Drawable;

    .line 174
    .line 175
    iget-object v7, v8, Ld6/g;->c:Li6/g;

    .line 176
    .line 177
    move-object v0, v8

    .line 178
    iget-object v8, p1, Ld6/a$a;->c:LZ5/f;

    .line 179
    .line 180
    iget-object v3, v0, Ld6/g;->g:Lg6/b$a;

    .line 181
    .line 182
    if-eqz p0, :cond_c

    .line 183
    .line 184
    move-object v9, v3

    .line 185
    goto :goto_6

    .line 186
    :cond_c
    move-object v9, v1

    .line 187
    :goto_6
    iget-object v10, p1, Ld6/a$a;->d:Ljava/lang/String;

    .line 188
    .line 189
    iget-boolean v11, p1, Ld6/a$a;->b:Z

    .line 190
    .line 191
    iget-object p0, v0, Ld6/g;->h:Ld6/k;

    .line 192
    .line 193
    sget-object p1, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    .line 194
    .line 195
    if-eqz p0, :cond_d

    .line 196
    .line 197
    iget-boolean p0, p0, Ld6/k;->g:Z

    .line 198
    .line 199
    if-eqz p0, :cond_d

    .line 200
    .line 201
    move v12, v2

    .line 202
    goto :goto_7

    .line 203
    :cond_d
    move v12, v4

    .line 204
    :goto_7
    new-instance v5, Li6/o;

    .line 205
    .line 206
    invoke-direct/range {v5 .. v12}, Li6/o;-><init>(Landroid/graphics/drawable/Drawable;Li6/g;LZ5/f;Lg6/b$a;Ljava/lang/String;ZZ)V

    .line 207
    .line 208
    .line 209
    return-object v5

    .line 210
    :goto_8
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 211
    throw p1
.end method
