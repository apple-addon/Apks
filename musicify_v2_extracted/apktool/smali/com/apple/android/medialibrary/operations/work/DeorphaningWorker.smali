.class public Lcom/apple/android/medialibrary/operations/work/DeorphaningWorker;
.super Landroidx/work/Worker;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/work/Worker;",
        "LDh/e<",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :cond_0
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 14
    .line 15
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    if-ne p0, p1, :cond_3

    .line 19
    .line 20
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-eqz p0, :cond_2

    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 39
    .line 40
    new-instance v1, LI6/p;

    .line 41
    .line 42
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 43
    .line 44
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    const-string v3, "p"

    .line 53
    .line 54
    invoke-direct {v1, v2, v3, p0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 55
    .line 56
    .line 57
    iput-object p1, v1, LI6/p;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 58
    .line 59
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->o:Lcom/apple/android/music/download/b;

    .line 60
    .line 61
    iput-object p1, v1, LI6/p;->g:Lcom/apple/android/music/download/b;

    .line 62
    .line 63
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 64
    .line 65
    sget-object v2, LWh/a;->a:LOh/o;

    .line 66
    .line 67
    new-instance v2, LOh/d;

    .line 68
    .line 69
    invoke-direct {v2, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v2}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    new-instance v2, LG6/i;

    .line 77
    .line 78
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 79
    .line 80
    invoke-direct {v2, v1, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 81
    .line 82
    .line 83
    new-instance v3, LMh/f;

    .line 84
    .line 85
    invoke-direct {v3, p1, v2}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 86
    .line 87
    .line 88
    new-instance p1, LG6/h;

    .line 89
    .line 90
    invoke-direct {p1, v1, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 91
    .line 92
    .line 93
    new-instance v2, LMh/d;

    .line 94
    .line 95
    invoke-direct {v2, v3, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 96
    .line 97
    .line 98
    new-instance p1, LG6/j;

    .line 99
    .line 100
    invoke-direct {p1, v1, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 101
    .line 102
    .line 103
    new-instance p0, LMh/g;

    .line 104
    .line 105
    invoke-direct {p0, v2, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_1
    new-instance p1, LA6/b;

    .line 110
    .line 111
    new-instance v1, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    const-string v2, "deorphanLibraryItems error, state = "

    .line 114
    .line 115
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 119
    .line 120
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    :goto_0
    sget-object p1, LWh/a;->c:LOh/f;

    .line 135
    .line 136
    invoke-virtual {p0, p1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    new-instance p1, LH6/a;

    .line 141
    .line 142
    const/4 v1, 0x0

    .line 143
    invoke-direct {p1, v1}, LSh/b;-><init>(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, p1}, Lzh/m;->b(Lzh/o;)V

    .line 147
    .line 148
    .line 149
    :cond_2
    throw v0

    .line 150
    :cond_3
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 151
    .line 152
    if-eq p0, p1, :cond_4

    .line 153
    .line 154
    :goto_1
    return-void

    .line 155
    :cond_4
    throw v0
.end method

.method public final doWork()Landroidx/work/c$a;
    .locals 0

    .line 1
    new-instance p0, Landroidx/work/c$a$c;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/work/c$a$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
