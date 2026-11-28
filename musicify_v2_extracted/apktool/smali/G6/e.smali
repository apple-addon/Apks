.class public final LG6/e;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# static fields
.field public static final synthetic b:I


# instance fields
.field public a:Z


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lmb/b;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lmb/b;->g(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_2

    .line 12
    .line 13
    new-instance p0, Landroid/app/ActivityManager$RunningAppProcessInfo;

    .line 14
    .line 15
    invoke-direct {p0}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    .line 19
    .line 20
    .line 21
    iget p0, p0, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    .line 22
    .line 23
    const/16 p1, 0x64

    .line 24
    .line 25
    if-eq p0, p1, :cond_0

    .line 26
    .line 27
    const/16 p1, 0xc8

    .line 28
    .line 29
    if-ne p0, p1, :cond_2

    .line 30
    .line 31
    :cond_0
    invoke-static {}, LA/b;->g()Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-eqz p0, :cond_2

    .line 36
    .line 37
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-eqz p0, :cond_2

    .line 54
    .line 55
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_1

    .line 66
    .line 67
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 68
    .line 69
    new-instance p2, LI6/s;

    .line 70
    .line 71
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 72
    .line 73
    iget-object v0, v0, LE5/b;->a:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    const-string v1, "s"

    .line 82
    .line 83
    invoke-direct {p2, v0, v1, p0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 84
    .line 85
    .line 86
    iput-object p1, p2, LI6/s;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 87
    .line 88
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 89
    .line 90
    sget-object v0, LWh/a;->a:LOh/o;

    .line 91
    .line 92
    new-instance v0, LOh/d;

    .line 93
    .line 94
    invoke-direct {v0, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    new-instance v0, LG6/i;

    .line 102
    .line 103
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 104
    .line 105
    invoke-direct {v0, p2, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 106
    .line 107
    .line 108
    new-instance v1, LMh/f;

    .line 109
    .line 110
    invoke-direct {v1, p1, v0}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 111
    .line 112
    .line 113
    new-instance p1, LG6/h;

    .line 114
    .line 115
    invoke-direct {p1, p2, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 116
    .line 117
    .line 118
    new-instance v0, LMh/d;

    .line 119
    .line 120
    invoke-direct {v0, v1, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 121
    .line 122
    .line 123
    new-instance p1, LG6/j;

    .line 124
    .line 125
    invoke-direct {p1, p2, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 126
    .line 127
    .line 128
    new-instance p0, LMh/g;

    .line 129
    .line 130
    invoke-direct {p0, v0, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_1
    new-instance p1, LA6/b;

    .line 135
    .line 136
    new-instance p2, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    const-string v0, "flushPendingChanges error, state = "

    .line 139
    .line 140
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 144
    .line 145
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    :goto_0
    sget-object p1, LWh/a;->c:LOh/f;

    .line 160
    .line 161
    invoke-virtual {p0, p1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    new-instance p1, LG6/e$a;

    .line 166
    .line 167
    const/4 p2, 0x0

    .line 168
    invoke-direct {p1, p2}, LSh/b;-><init>(I)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, p1}, Lzh/m;->b(Lzh/o;)V

    .line 172
    .line 173
    .line 174
    :cond_2
    return-void
.end method
