.class public final synthetic Lcom/apple/android/music/player/I0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    sget-object p0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    new-instance p1, LA6/b;

    .line 21
    .line 22
    new-instance v0, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v1, "clearHistoryPlaylist error, state = "

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 30
    .line 31
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 47
    .line 48
    new-instance v0, LI6/n;

    .line 49
    .line 50
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 51
    .line 52
    iget-object v1, v1, LE5/b;->a:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    const-string v2, "n"

    .line 61
    .line 62
    invoke-direct {v0, v1, v2, p0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 63
    .line 64
    .line 65
    iput-object p1, v0, LI6/n;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 66
    .line 67
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 68
    .line 69
    sget-object v1, LWh/a;->a:LOh/o;

    .line 70
    .line 71
    new-instance v1, LOh/d;

    .line 72
    .line 73
    invoke-direct {v1, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    new-instance v1, LG6/i;

    .line 81
    .line 82
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 83
    .line 84
    invoke-direct {v1, v0, v2}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 85
    .line 86
    .line 87
    new-instance v3, LMh/f;

    .line 88
    .line 89
    invoke-direct {v3, p1, v1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 90
    .line 91
    .line 92
    new-instance p1, LG6/h;

    .line 93
    .line 94
    invoke-direct {p1, v0, v2}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 95
    .line 96
    .line 97
    new-instance v1, LMh/d;

    .line 98
    .line 99
    invoke-direct {v1, v3, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 100
    .line 101
    .line 102
    new-instance p1, LG6/j;

    .line 103
    .line 104
    invoke-direct {p1, v0, v2}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 105
    .line 106
    .line 107
    new-instance v0, LMh/g;

    .line 108
    .line 109
    invoke-direct {v0, v1, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 110
    .line 111
    .line 112
    new-instance p1, LA6/j;

    .line 113
    .line 114
    invoke-direct {p1, p0}, LA6/j;-><init>(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, p1}, Lzh/m;->f(LDh/g;)LMh/i;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    :goto_0
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p0, p1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    new-instance p1, Lcom/apple/android/music/player/M0;

    .line 130
    .line 131
    const/4 v0, 0x0

    .line 132
    invoke-direct {p1, v0}, LSh/b;-><init>(I)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, p1}, Lzh/m;->b(Lzh/o;)V

    .line 136
    .line 137
    .line 138
    :cond_1
    return-void
.end method
