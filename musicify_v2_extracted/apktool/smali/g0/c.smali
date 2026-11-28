.class public final Lg0/c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$showTextContextMenu$2"
    f = "AndroidTextContextMenuToolbarProvider.android.kt"
    l = {
        0xb5
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lg0/b;

.field public final synthetic c:Li0/h;


# direct methods
.method public constructor <init>(Lg0/b;Li0/h;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg0/b;",
            "Li0/h;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lg0/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lg0/c;->b:Lg0/b;

    .line 2
    .line 3
    iput-object p2, p0, Lg0/c;->c:Li0/h;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lg0/c;

    .line 2
    .line 3
    iget-object v1, p0, Lg0/c;->b:Lg0/b;

    .line 4
    .line 5
    iget-object p0, p0, Lg0/c;->c:Li0/h;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p1}, Lg0/c;-><init>(Lg0/b;Li0/h;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lg0/c;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lg0/c;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lg0/c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lg0/c;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    iget-object v4, p0, Lg0/c;->b:Lg0/b;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    goto/16 :goto_4

    .line 17
    .line 18
    :catchall_0
    move-exception p0

    .line 19
    goto/16 :goto_7

    .line 20
    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    new-instance p1, Lg0/b$b;

    .line 33
    .line 34
    invoke-direct {p1}, Lg0/b$b;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    new-instance v1, Lg0/b$a;

    .line 41
    .line 42
    new-instance v5, LSa/q;

    .line 43
    .line 44
    iget-object v6, p0, Lg0/c;->c:Li0/h;

    .line 45
    .line 46
    const/4 v7, 0x4

    .line 47
    invoke-direct {v5, v4, v7, v6}, LSa/q;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    new-instance v7, LK/x;

    .line 51
    .line 52
    const/4 v8, 0x3

    .line 53
    invoke-direct {v7, v4, v8, v6}, LK/x;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object v6, v4, Lg0/b;->a:Landroid/view/View;

    .line 57
    .line 58
    invoke-direct {v1, p1, v5, v7, v6}, Lg0/b$a;-><init>(Lg0/b$b;LSa/q;LK/x;Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    iget-object v5, v4, Lg0/b;->b:Loi/l;

    .line 62
    .line 63
    if-eqz v5, :cond_3

    .line 64
    .line 65
    invoke-interface {v5, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    check-cast v5, Lg0/v;

    .line 70
    .line 71
    if-nez v5, :cond_2

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    move-object v1, v5

    .line 75
    :cond_3
    :goto_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-virtual {v6}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    if-eqz v7, :cond_4

    .line 84
    .line 85
    invoke-virtual {v7}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    goto :goto_1

    .line 90
    :cond_4
    move-object v7, v3

    .line 91
    :goto_1
    if-eq v5, v7, :cond_6

    .line 92
    .line 93
    iget-object v5, v4, Lg0/b;->i:LJ4/g4;

    .line 94
    .line 95
    if-nez v5, :cond_5

    .line 96
    .line 97
    new-instance v5, LJ4/g4;

    .line 98
    .line 99
    const/4 v7, 0x2

    .line 100
    invoke-direct {v5, v4, v1, p1, v7}, LJ4/g4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 101
    .line 102
    .line 103
    iput-object v5, v4, Lg0/b;->i:LJ4/g4;

    .line 104
    .line 105
    :cond_5
    invoke-virtual {v6, v5}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_6
    new-instance v5, Lg0/p;

    .line 110
    .line 111
    invoke-direct {v5, v1}, Lg0/p;-><init>(Lg0/v;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v6, v5, v2}, Landroid/view/View;->startActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    if-nez v1, :cond_7

    .line 119
    .line 120
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :cond_7
    iput-object v1, v4, Lg0/b;->h:Landroid/view/ActionMode;

    .line 124
    .line 125
    :goto_2
    :try_start_1
    iput v2, p0, Lg0/c;->a:I

    .line 126
    .line 127
    iget-object p1, p1, Lg0/b$b;->a:LPj/c;

    .line 128
    .line 129
    invoke-virtual {p1, p0}, LPj/c;->F(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    if-ne p0, v0, :cond_8

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 137
    .line 138
    :goto_3
    if-ne p0, v0, :cond_9

    .line 139
    .line 140
    return-object v0

    .line 141
    :cond_9
    :goto_4
    iget-object p0, v4, Lg0/b;->e:LM0/t;

    .line 142
    .line 143
    invoke-virtual {p0}, LM0/t;->a()V

    .line 144
    .line 145
    .line 146
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    iget-object p1, v4, Lg0/b;->a:Landroid/view/View;

    .line 151
    .line 152
    invoke-virtual {p1}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    if-eqz v0, :cond_a

    .line 157
    .line 158
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    goto :goto_5

    .line 163
    :cond_a
    move-object v0, v3

    .line 164
    :goto_5
    if-eq p0, v0, :cond_c

    .line 165
    .line 166
    iget-object p0, v4, Lg0/b;->j:Ljava/lang/Runnable;

    .line 167
    .line 168
    if-nez p0, :cond_b

    .line 169
    .line 170
    new-instance p0, Lcom/apple/android/music/commerce/fragments/L;

    .line 171
    .line 172
    const/4 v0, 0x2

    .line 173
    invoke-direct {p0, v4, v0}, Lcom/apple/android/music/commerce/fragments/L;-><init>(Ljava/lang/Object;I)V

    .line 174
    .line 175
    .line 176
    iput-object p0, v4, Lg0/b;->j:Ljava/lang/Runnable;

    .line 177
    .line 178
    :cond_b
    invoke-virtual {p1, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 179
    .line 180
    .line 181
    goto :goto_6

    .line 182
    :cond_c
    iget-object p0, v4, Lg0/b;->h:Landroid/view/ActionMode;

    .line 183
    .line 184
    if-eqz p0, :cond_d

    .line 185
    .line 186
    invoke-virtual {p0}, Landroid/view/ActionMode;->finish()V

    .line 187
    .line 188
    .line 189
    :cond_d
    :goto_6
    iget-object p0, v4, Lg0/b;->i:LJ4/g4;

    .line 190
    .line 191
    if-eqz p0, :cond_e

    .line 192
    .line 193
    invoke-virtual {p1, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 194
    .line 195
    .line 196
    :cond_e
    iput-object v3, v4, Lg0/b;->h:Landroid/view/ActionMode;

    .line 197
    .line 198
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 199
    .line 200
    return-object p0

    .line 201
    :goto_7
    iget-object p1, v4, Lg0/b;->e:LM0/t;

    .line 202
    .line 203
    invoke-virtual {p1}, LM0/t;->a()V

    .line 204
    .line 205
    .line 206
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    iget-object v0, v4, Lg0/b;->a:Landroid/view/View;

    .line 211
    .line 212
    invoke-virtual {v0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    if-eqz v1, :cond_f

    .line 217
    .line 218
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    goto :goto_8

    .line 223
    :cond_f
    move-object v1, v3

    .line 224
    :goto_8
    if-eq p1, v1, :cond_11

    .line 225
    .line 226
    iget-object p1, v4, Lg0/b;->j:Ljava/lang/Runnable;

    .line 227
    .line 228
    if-nez p1, :cond_10

    .line 229
    .line 230
    new-instance p1, Lcom/apple/android/music/commerce/fragments/L;

    .line 231
    .line 232
    const/4 v1, 0x2

    .line 233
    invoke-direct {p1, v4, v1}, Lcom/apple/android/music/commerce/fragments/L;-><init>(Ljava/lang/Object;I)V

    .line 234
    .line 235
    .line 236
    iput-object p1, v4, Lg0/b;->j:Ljava/lang/Runnable;

    .line 237
    .line 238
    :cond_10
    invoke-virtual {v0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 239
    .line 240
    .line 241
    goto :goto_9

    .line 242
    :cond_11
    iget-object p1, v4, Lg0/b;->h:Landroid/view/ActionMode;

    .line 243
    .line 244
    if-eqz p1, :cond_12

    .line 245
    .line 246
    invoke-virtual {p1}, Landroid/view/ActionMode;->finish()V

    .line 247
    .line 248
    .line 249
    :cond_12
    :goto_9
    iget-object p1, v4, Lg0/b;->i:LJ4/g4;

    .line 250
    .line 251
    if-eqz p1, :cond_13

    .line 252
    .line 253
    invoke-virtual {v0, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 254
    .line 255
    .line 256
    :cond_13
    iput-object v3, v4, Lg0/b;->h:Landroid/view/ActionMode;

    .line 257
    .line 258
    throw p0
.end method
