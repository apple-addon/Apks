.class public final LZ2/o;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Lz0/M0<",
        "Ljava/lang/Boolean;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.glance.appwidget.AppWidgetSession$provideGlance$1$1$configIsReady$2$1"
    f = "AppWidgetSession.kt"
    l = {
        0x80
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LZ2/l;

.field public final synthetic d:Landroid/content/Context;

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LO1/h;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LZ2/l;Landroid/content/Context;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ2/l;",
            "Landroid/content/Context;",
            "Lz0/t0<",
            "LO1/h;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LZ2/o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ2/o;->c:LZ2/l;

    .line 2
    .line 3
    iput-object p2, p0, LZ2/o;->d:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, LZ2/o;->e:Lz0/t0;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, LZ2/o;

    .line 2
    .line 3
    iget-object v1, p0, LZ2/o;->d:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, LZ2/o;->e:Lz0/t0;

    .line 6
    .line 7
    iget-object p0, p0, LZ2/o;->c:LZ2/l;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, LZ2/o;-><init>(LZ2/l;Landroid/content/Context;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, LZ2/o;->b:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/M0;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LZ2/o;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LZ2/o;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LZ2/o;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LZ2/o;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LZ2/o;->d:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v3, p0, LZ2/o;->c:LZ2/l;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    if-ne v1, v4, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LZ2/o;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lz0/M0;

    .line 18
    .line 19
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, LZ2/o;->b:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, Lz0/M0;

    .line 37
    .line 38
    iget-object v1, v3, LZ2/l;->j:Lz0/C0;

    .line 39
    .line 40
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    if-nez v1, :cond_3

    .line 45
    .line 46
    iget-object v1, v3, LZ2/l;->e:LZ2/f0;

    .line 47
    .line 48
    iget-object v1, v1, LZ2/f0;->b:Lk3/h;

    .line 49
    .line 50
    if-eqz v1, :cond_3

    .line 51
    .line 52
    iput-object p1, p0, LZ2/o;->b:Ljava/lang/Object;

    .line 53
    .line 54
    iput v4, p0, LZ2/o;->a:I

    .line 55
    .line 56
    iget-object v6, v3, Lj3/j;->a:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v7, v3, LZ2/l;->g:Lk3/a;

    .line 59
    .line 60
    invoke-interface {v7, v2, v1, v6, p0}, Lk3/a;->a(Landroid/content/Context;Lk3/g;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-ne v1, v0, :cond_2

    .line 65
    .line 66
    return-object v0

    .line 67
    :cond_2
    move-object v0, p1

    .line 68
    move-object p1, v1

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    move-object v0, p1

    .line 71
    move-object p1, v5

    .line 72
    :goto_0
    iget-object p0, p0, LZ2/o;->e:Lz0/t0;

    .line 73
    .line 74
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    instance-of v6, v1, LM0/b;

    .line 79
    .line 80
    if-eqz v6, :cond_4

    .line 81
    .line 82
    check-cast v1, LM0/b;

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    move-object v1, v5

    .line 86
    :goto_1
    if-eqz v1, :cond_a

    .line 87
    .line 88
    invoke-virtual {v1, v5, v5}, LM0/b;->C(Loi/l;Loi/l;)LM0/b;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-eqz v1, :cond_a

    .line 93
    .line 94
    :try_start_0
    invoke-virtual {v1}, LM0/g;->j()LM0/g;

    .line 95
    .line 96
    .line 97
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 98
    :try_start_1
    iget-object v6, v3, LZ2/l;->f:LZ2/i;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 99
    .line 100
    iget-object v7, v3, LZ2/l;->k:Lz0/C0;

    .line 101
    .line 102
    :try_start_2
    invoke-static {v6}, LZ2/u;->b(LZ2/i;)Z

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    if-eqz v8, :cond_8

    .line 107
    .line 108
    const-string v8, "appwidget"

    .line 109
    .line 110
    invoke-virtual {v2, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    const-string v9, "null cannot be cast to non-null type android.appwidget.AppWidgetManager"

    .line 115
    .line 116
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    check-cast v8, Landroid/appwidget/AppWidgetManager;

    .line 120
    .line 121
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    iget v9, v6, LZ2/i;->a:I

    .line 130
    .line 131
    invoke-virtual {v8, v9}, Landroid/appwidget/AppWidgetManager;->getAppWidgetInfo(I)Landroid/appwidget/AppWidgetProviderInfo;

    .line 132
    .line 133
    .line 134
    move-result-object v9

    .line 135
    if-nez v9, :cond_5

    .line 136
    .line 137
    const-wide/16 v9, 0x0

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_5
    iget v10, v9, Landroid/appwidget/AppWidgetProviderInfo;->minWidth:I

    .line 141
    .line 142
    iget v11, v9, Landroid/appwidget/AppWidgetProviderInfo;->resizeMode:I

    .line 143
    .line 144
    and-int/2addr v4, v11

    .line 145
    const v11, 0x7fffffff

    .line 146
    .line 147
    .line 148
    if-eqz v4, :cond_6

    .line 149
    .line 150
    iget v4, v9, Landroid/appwidget/AppWidgetProviderInfo;->minResizeWidth:I

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_6
    move v4, v11

    .line 154
    :goto_2
    invoke-static {v10, v4}, Ljava/lang/Math;->min(II)I

    .line 155
    .line 156
    .line 157
    move-result v4

    .line 158
    iget v10, v9, Landroid/appwidget/AppWidgetProviderInfo;->minHeight:I

    .line 159
    .line 160
    iget v12, v9, Landroid/appwidget/AppWidgetProviderInfo;->resizeMode:I

    .line 161
    .line 162
    and-int/lit8 v12, v12, 0x2

    .line 163
    .line 164
    if-eqz v12, :cond_7

    .line 165
    .line 166
    iget v11, v9, Landroid/appwidget/AppWidgetProviderInfo;->minResizeHeight:I

    .line 167
    .line 168
    :cond_7
    invoke-static {v10, v11}, Ljava/lang/Math;->min(II)I

    .line 169
    .line 170
    .line 171
    move-result v9

    .line 172
    int-to-float v4, v4

    .line 173
    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    .line 174
    .line 175
    div-float/2addr v4, v2

    .line 176
    int-to-float v9, v9

    .line 177
    div-float/2addr v9, v2

    .line 178
    invoke-static {v4, v9}, LEi/k0;->b(FF)J

    .line 179
    .line 180
    .line 181
    move-result-wide v9

    .line 182
    :goto_3
    new-instance v2, LO1/h;

    .line 183
    .line 184
    invoke-direct {v2, v9, v10}, LO1/h;-><init>(J)V

    .line 185
    .line 186
    .line 187
    invoke-interface {p0, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v7}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    check-cast p0, Landroid/os/Bundle;

    .line 195
    .line 196
    if-nez p0, :cond_8

    .line 197
    .line 198
    iget p0, v6, LZ2/i;->a:I

    .line 199
    .line 200
    invoke-virtual {v8, p0}, Landroid/appwidget/AppWidgetManager;->getAppWidgetOptions(I)Landroid/os/Bundle;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    invoke-virtual {v7, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    goto :goto_4

    .line 208
    :catchall_0
    move-exception p0

    .line 209
    goto :goto_5

    .line 210
    :cond_8
    :goto_4
    if-eqz p1, :cond_9

    .line 211
    .line 212
    iget-object p0, v3, LZ2/l;->j:Lz0/C0;

    .line 213
    .line 214
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    :cond_9
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 218
    .line 219
    invoke-interface {v0, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 223
    .line 224
    :try_start_3
    invoke-static {v5}, LM0/g;->q(LM0/g;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1}, LM0/b;->w()LM0/i;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    invoke-virtual {p0}, LM0/i;->a()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 232
    .line 233
    .line 234
    invoke-virtual {v1}, LM0/b;->c()V

    .line 235
    .line 236
    .line 237
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 238
    .line 239
    return-object p0

    .line 240
    :catchall_1
    move-exception p0

    .line 241
    goto :goto_6

    .line 242
    :goto_5
    :try_start_4
    invoke-static {v5}, LM0/g;->q(LM0/g;)V

    .line 243
    .line 244
    .line 245
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 246
    :goto_6
    invoke-virtual {v1}, LM0/b;->c()V

    .line 247
    .line 248
    .line 249
    throw p0

    .line 250
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 251
    .line 252
    const-string p1, "Cannot create a mutable snapshot of an read-only snapshot"

    .line 253
    .line 254
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    throw p0
.end method
