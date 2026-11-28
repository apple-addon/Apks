.class public final Lcom/apple/android/music/player2/e$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player2/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$2$1"
    f = "FullScreenVideoActivity.kt"
    l = {
        0x165
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/player2/FullScreenVideoActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player2/FullScreenVideoActivity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player2/e$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player2/e$a;->b:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/player2/e$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player2/e$a;->b:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/player2/e$a;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player2/e$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player2/e$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/e$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player2/e$a;->a:I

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
    goto/16 :goto_4

    .line 14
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
    sget-object p1, LG5/i;->m:LG5/i$a;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/player2/e$a;->b:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    sget-object p1, LG5/i$a;->b:Lai/t;

    .line 34
    .line 35
    invoke-virtual {p1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, LH5/a;

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    if-nez p1, :cond_7

    .line 43
    .line 44
    sget-object p1, LJ5/g;->c:LJ5/g;

    .line 45
    .line 46
    sget-object p1, LJ5/g;->c:LJ5/g;

    .line 47
    .line 48
    if-nez p1, :cond_6

    .line 49
    .line 50
    sget-object p1, LJ5/g;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 53
    .line 54
    .line 55
    :try_start_0
    sget-object v4, LJ5/g;->c:LJ5/g;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 56
    .line 57
    if-nez v4, :cond_5

    .line 58
    .line 59
    :try_start_1
    invoke-static {}, Landroidx/window/layout/adapter/sidecar/SidecarCompat$a;->b()LF5/k;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    if-nez v4, :cond_2

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    sget-object v5, LF5/k;->f:LF5/k;

    .line 67
    .line 68
    const-string v6, "other"

    .line 69
    .line 70
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iget-object v4, v4, LF5/k;->e:Lai/t;

    .line 74
    .line 75
    invoke-virtual {v4}, Lai/t;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    const-string v6, "getValue(...)"

    .line 80
    .line 81
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    check-cast v4, Ljava/math/BigInteger;

    .line 85
    .line 86
    iget-object v5, v5, LF5/k;->e:Lai/t;

    .line 87
    .line 88
    invoke-virtual {v5}, Lai/t;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    check-cast v5, Ljava/math/BigInteger;

    .line 96
    .line 97
    invoke-virtual {v4, v5}, Ljava/math/BigInteger;->compareTo(Ljava/math/BigInteger;)I

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    if-ltz v4, :cond_3

    .line 102
    .line 103
    new-instance v4, Landroidx/window/layout/adapter/sidecar/SidecarCompat;

    .line 104
    .line 105
    invoke-direct {v4, v1}, Landroidx/window/layout/adapter/sidecar/SidecarCompat;-><init>(Landroid/content/Context;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v4}, Landroidx/window/layout/adapter/sidecar/SidecarCompat;->e()Z

    .line 109
    .line 110
    .line 111
    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    if-nez v1, :cond_4

    .line 113
    .line 114
    :catchall_0
    :cond_3
    :goto_0
    move-object v4, v3

    .line 115
    :cond_4
    :try_start_2
    new-instance v1, LJ5/g;

    .line 116
    .line 117
    invoke-direct {v1, v4}, LJ5/g;-><init>(Landroidx/window/layout/adapter/sidecar/SidecarCompat;)V

    .line 118
    .line 119
    .line 120
    sput-object v1, LJ5/g;->c:LJ5/g;

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :catchall_1
    move-exception p0

    .line 124
    goto :goto_2

    .line 125
    :cond_5
    :goto_1
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 126
    .line 127
    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 128
    .line 129
    .line 130
    goto :goto_3

    .line 131
    :goto_2
    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 132
    .line 133
    .line 134
    throw p0

    .line 135
    :cond_6
    :goto_3
    sget-object p1, LJ5/g;->c:LJ5/g;

    .line 136
    .line 137
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_7
    new-instance v1, LG5/m;

    .line 141
    .line 142
    new-instance v4, LG5/q;

    .line 143
    .line 144
    invoke-direct {v4}, LG5/q;-><init>()V

    .line 145
    .line 146
    .line 147
    new-instance v4, LE5/c;

    .line 148
    .line 149
    invoke-direct {v4}, LE5/c;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 153
    .line 154
    .line 155
    iput-object p1, v1, LG5/m;->a:Ljava/lang/Object;

    .line 156
    .line 157
    sget-object p1, LG5/i$a;->c:LG5/a;

    .line 158
    .line 159
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    iget-object p1, p0, Lcom/apple/android/music/player2/e$a;->b:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 163
    .line 164
    new-instance v4, LG5/l;

    .line 165
    .line 166
    invoke-direct {v4, v1, p1, v3}, LG5/l;-><init>(LG5/m;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V

    .line 167
    .line 168
    .line 169
    invoke-static {v4}, Lcom/apple/android/music/library3/Q0;->h(Loi/p;)LQj/b;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 174
    .line 175
    sget-object v1, LUj/q;->a:LOj/e;

    .line 176
    .line 177
    invoke-static {p1, v1}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    new-instance v1, Lcom/apple/android/music/player2/e$a$a;

    .line 182
    .line 183
    iget-object v3, p0, Lcom/apple/android/music/player2/e$a;->b:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 184
    .line 185
    invoke-direct {v1, v3}, Lcom/apple/android/music/player2/e$a$a;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;)V

    .line 186
    .line 187
    .line 188
    iput v2, p0, Lcom/apple/android/music/player2/e$a;->a:I

    .line 189
    .line 190
    invoke-interface {p1, v1, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    if-ne p0, v0, :cond_8

    .line 195
    .line 196
    return-object v0

    .line 197
    :cond_8
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 198
    .line 199
    return-object p0
.end method
