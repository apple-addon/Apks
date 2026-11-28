.class public final LI9/d$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI9/d;->release()V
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
    c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$release$1"
    f = "MediaApiPlaylistSessionImpl.kt"
    l = {
        0x306,
        0x31d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LI9/d;


# direct methods
.method public constructor <init>(LI9/d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI9/d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LI9/d$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI9/d$b;->b:LI9/d;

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
    new-instance p1, LI9/d$b;

    .line 2
    .line 3
    iget-object p0, p0, LI9/d$b;->b:LI9/d;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, LI9/d$b;-><init>(LI9/d;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LI9/d$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LI9/d$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LI9/d$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LI9/d$b;->a:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    iget-object v5, p0, LI9/d$b;->b:LI9/d;

    .line 9
    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v4, :cond_1

    .line 13
    .line 14
    if-ne v1, v3, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, v5, LI9/d;->v:LNj/O;

    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    invoke-virtual {p1}, LNj/x0;->isActive()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-ne p1, v4, :cond_3

    .line 44
    .line 45
    iget-object p1, v5, LI9/d;->v:LNj/O;

    .line 46
    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    iput v4, p0, LI9/d$b;->a:I

    .line 50
    .line 51
    invoke-virtual {p1, p0}, LNj/x0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p1, v0, :cond_3

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    :goto_0
    iget-object p1, v5, LI9/d;->g:Ljava/lang/String;

    .line 59
    .line 60
    sput-boolean v4, LJ6/q;->o:Z

    .line 61
    .line 62
    invoke-virtual {v5}, LI9/d;->T()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_8

    .line 67
    .line 68
    iget-object p1, v5, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 69
    .line 70
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_9

    .line 75
    .line 76
    iget-object p1, v5, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->cancel()V

    .line 83
    .line 84
    .line 85
    iget-object p1, v5, LI9/d;->s:LNj/J0;

    .line 86
    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    invoke-virtual {p1}, LNj/x0;->isActive()Z

    .line 90
    .line 91
    .line 92
    :cond_4
    iget-object p1, v5, LI9/d;->s:LNj/J0;

    .line 93
    .line 94
    if-eqz p1, :cond_7

    .line 95
    .line 96
    invoke-virtual {p1}, LNj/x0;->isActive()Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-ne p1, v4, :cond_7

    .line 101
    .line 102
    iget-object p1, v5, LI9/d;->s:LNj/J0;

    .line 103
    .line 104
    if-eqz p1, :cond_5

    .line 105
    .line 106
    invoke-virtual {p1, v2}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 107
    .line 108
    .line 109
    :cond_5
    iget-object p1, v5, LI9/d;->s:LNj/J0;

    .line 110
    .line 111
    if-eqz p1, :cond_6

    .line 112
    .line 113
    iput v3, p0, LI9/d$b;->a:I

    .line 114
    .line 115
    invoke-virtual {p1, p0}, LNj/x0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    if-ne p0, v0, :cond_6

    .line 120
    .line 121
    :goto_1
    return-object v0

    .line 122
    :cond_6
    :goto_2
    iget-object p0, v5, LI9/d;->g:Ljava/lang/String;

    .line 123
    .line 124
    :cond_7
    iget-object p0, v5, LI9/d;->g:Ljava/lang/String;

    .line 125
    .line 126
    iget-object p0, v5, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 127
    .line 128
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 129
    .line 130
    .line 131
    iget-object p0, v5, LI9/d;->m:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 132
    .line 133
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->setNull()V

    .line 134
    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_8
    const-string p0, "release"

    .line 138
    .line 139
    invoke-static {p0}, LI9/d;->V(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    :cond_9
    :goto_3
    iget-object p0, v5, LI9/d;->i:LK9/j;

    .line 143
    .line 144
    invoke-virtual {p0}, LK9/j;->a()V

    .line 145
    .line 146
    .line 147
    iget-object p0, v5, LI9/d;->h:LI9/y;

    .line 148
    .line 149
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    .line 151
    .line 152
    new-instance p1, LK9/h;

    .line 153
    .line 154
    const/16 v0, 0x3f

    .line 155
    .line 156
    invoke-direct {p1, v2, v2, v2, v0}, LK9/h;-><init>(Ljava/lang/String;Lo8/i;Ljava/util/LinkedHashMap;I)V

    .line 157
    .line 158
    .line 159
    iput-object p1, p0, LI9/y;->a:LK9/h;

    .line 160
    .line 161
    iget-object p0, v5, LI9/d;->s:LNj/J0;

    .line 162
    .line 163
    if-eqz p0, :cond_a

    .line 164
    .line 165
    invoke-virtual {p0, v2}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 166
    .line 167
    .line 168
    :cond_a
    iget-object p0, v5, LI9/d;->x:LG9/g;

    .line 169
    .line 170
    iget-object p1, p0, LG9/g;->b:Ljava/util/LinkedHashMap;

    .line 171
    .line 172
    invoke-virtual {p1}, Ljava/util/LinkedHashMap;->clear()V

    .line 173
    .line 174
    .line 175
    iget-object p1, p0, LG9/g;->c:Ljava/util/ArrayList;

    .line 176
    .line 177
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 178
    .line 179
    .line 180
    iget-object p0, p0, LG9/g;->d:LG9/s;

    .line 181
    .line 182
    iget-object p1, p0, LG9/s;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 183
    .line 184
    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    iget-object p0, p0, LG9/s;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 188
    .line 189
    invoke-virtual {p0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    iget-object p0, v5, LI9/d;->o:LUj/d;

    .line 193
    .line 194
    invoke-static {p0, v2}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 195
    .line 196
    .line 197
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 198
    .line 199
    return-object p0
.end method
