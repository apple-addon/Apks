.class public final synthetic LA6/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/i;


# instance fields
.field public final synthetic a:Lcom/apple/android/medialibrary/library/a;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/viewmodel/v;

.field public final synthetic c:LM6/d;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/medialibrary/library/a;Lcom/apple/android/music/collection/mediaapi/viewmodel/v;LM6/d;Ljava/util/List;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA6/h;->a:Lcom/apple/android/medialibrary/library/a;

    .line 5
    .line 6
    iput-object p2, p0, LA6/h;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/v;

    .line 7
    .line 8
    iput-object p3, p0, LA6/h;->c:LM6/d;

    .line 9
    .line 10
    iput-object p4, p0, LA6/h;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, LA6/h;->e:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v4, p0, LA6/h;->a:Lcom/apple/android/medialibrary/library/a;

    .line 2
    .line 3
    iget-object v0, v4, Lcom/apple/android/medialibrary/library/a;->C:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;

    .line 4
    .line 5
    iget-object v7, p0, LA6/h;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/v;

    .line 6
    .line 7
    invoke-virtual {v0, v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;->tryAcquire(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin$a;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const-string p0, "addItemsToPlaylist: another add-with-dialog is already in progress"

    .line 14
    .line 15
    invoke-static {p0}, LA6/m;->a(Ljava/lang/String;)LMh/h;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    sget v0, LI6/f;->k:I

    .line 27
    .line 28
    iget-object v1, v4, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 29
    .line 30
    const-string v0, "library"

    .line 31
    .line 32
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, LA6/h;->c:LM6/d;

    .line 36
    .line 37
    const-string v0, "playlist"

    .line 38
    .line 39
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v3, p0, LA6/h;->d:Ljava/util/List;

    .line 43
    .line 44
    const-string v0, "operationManager"

    .line 45
    .line 46
    iget-object v8, v4, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 47
    .line 48
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string v0, "idGenerator"

    .line 52
    .line 53
    iget-object v5, v4, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 54
    .line 55
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    new-instance v0, LI6/f;

    .line 59
    .line 60
    iget-object v5, v5, LE5/b;->a:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v5, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 63
    .line 64
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    iget-object v6, p0, LA6/h;->e:Ljava/lang/String;

    .line 69
    .line 70
    invoke-direct/range {v0 .. v6}, LI6/f;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/d;Ljava/util/List;LG6/g;ILjava/lang/String;)V

    .line 71
    .line 72
    .line 73
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 74
    .line 75
    sget-object v1, LWh/a;->a:LOh/o;

    .line 76
    .line 77
    new-instance v1, LOh/d;

    .line 78
    .line 79
    invoke-direct {v1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    new-instance v1, LG6/i;

    .line 87
    .line 88
    invoke-direct {v1, v0, v8}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 89
    .line 90
    .line 91
    new-instance v2, LMh/f;

    .line 92
    .line 93
    invoke-direct {v2, p0, v1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 94
    .line 95
    .line 96
    new-instance p0, LG6/h;

    .line 97
    .line 98
    invoke-direct {p0, v0, v8}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 99
    .line 100
    .line 101
    new-instance v1, LMh/d;

    .line 102
    .line 103
    invoke-direct {v1, v2, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 104
    .line 105
    .line 106
    new-instance p0, LG6/j;

    .line 107
    .line 108
    invoke-direct {p0, v0, v8}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 109
    .line 110
    .line 111
    new-instance v0, LMh/g;

    .line 112
    .line 113
    invoke-direct {v0, v1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_1
    new-instance p0, LA6/b;

    .line 118
    .line 119
    new-instance v0, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    const-string v1, "addItemToPlaylist error, state = "

    .line 122
    .line 123
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    iget-object v1, v4, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-direct {p0, v0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    :goto_0
    new-instance p0, LA6/l;

    .line 143
    .line 144
    invoke-direct {p0, v4, v7}, LA6/l;-><init>(Lcom/apple/android/medialibrary/library/a;Lcom/apple/android/music/collection/mediaapi/viewmodel/v;)V

    .line 145
    .line 146
    .line 147
    new-instance v1, LMh/c;

    .line 148
    .line 149
    invoke-direct {v1, v0, p0}, LMh/c;-><init>(Lzh/m;LDh/a;)V

    .line 150
    .line 151
    .line 152
    return-object v1
.end method
