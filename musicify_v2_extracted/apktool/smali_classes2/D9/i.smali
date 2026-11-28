.class public final LD9/i;
.super LD9/q;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LD9/i$a;
    }
.end annotation


# instance fields
.field public final g:Ljava/lang/String;

.field public final h:J

.field public final i:Lcom/apple/android/music/model/BaseContentItem;

.field public j:LHh/f;


# direct methods
.method public constructor <init>(Ljava/lang/String;JLcom/apple/android/music/model/BaseContentItem;)V
    .locals 1

    .line 1
    const-string v0, "playlistId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "item"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, LD9/q;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LD9/i;->g:Ljava/lang/String;

    .line 15
    .line 16
    iput-wide p2, p0, LD9/i;->h:J

    .line 17
    .line 18
    iput-object p4, p0, LD9/i;->i:Lcom/apple/android/music/model/BaseContentItem;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final e(LDh/e;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LDh/e<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LD9/i;->i:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getPositionInPlaylist()I

    .line 4
    .line 5
    .line 6
    move-result v4

    .line 7
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 8
    .line 9
    sget-object v1, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 10
    .line 11
    new-instance v3, LM6/d;

    .line 12
    .line 13
    iget-wide v5, p0, LD9/i;->h:J

    .line 14
    .line 15
    invoke-direct {v3, v0, v1, v5, v6}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    move-object v5, v0

    .line 25
    check-cast v5, Lcom/apple/android/medialibrary/library/a;

    .line 26
    .line 27
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    sget v0, LI6/B;->i:I

    .line 34
    .line 35
    iget-object v2, v5, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 36
    .line 37
    const-string v0, "library"

    .line 38
    .line 39
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string v0, "operationManager"

    .line 43
    .line 44
    iget-object v7, v5, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 45
    .line 46
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v0, "idGenerator"

    .line 50
    .line 51
    iget-object v1, v5, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 52
    .line 53
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    move-object v0, v1

    .line 57
    new-instance v1, LI6/B;

    .line 58
    .line 59
    iget-object v0, v0, LE5/b;->a:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    invoke-direct/range {v1 .. v6}, LI6/B;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/d;ILcom/apple/android/medialibrary/library/a;I)V

    .line 68
    .line 69
    .line 70
    sget-object v0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 71
    .line 72
    sget-object v2, LWh/a;->a:LOh/o;

    .line 73
    .line 74
    new-instance v2, LOh/d;

    .line 75
    .line 76
    invoke-direct {v2, v0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, v2}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    new-instance v2, LG6/i;

    .line 84
    .line 85
    invoke-direct {v2, v1, v7}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 86
    .line 87
    .line 88
    new-instance v3, LMh/f;

    .line 89
    .line 90
    invoke-direct {v3, v0, v2}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 91
    .line 92
    .line 93
    new-instance v0, LG6/h;

    .line 94
    .line 95
    invoke-direct {v0, v1, v7}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 96
    .line 97
    .line 98
    new-instance v2, LMh/d;

    .line 99
    .line 100
    invoke-direct {v2, v3, v0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 101
    .line 102
    .line 103
    new-instance v0, LG6/j;

    .line 104
    .line 105
    invoke-direct {v0, v1, v7}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 106
    .line 107
    .line 108
    new-instance v1, LMh/g;

    .line 109
    .line 110
    invoke-direct {v1, v2, v0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_0
    new-instance v0, LA6/b;

    .line 115
    .line 116
    new-instance v1, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    const-string v2, "removeItemFromPlaylist error, state = "

    .line 119
    .line 120
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    iget-object v2, v5, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 124
    .line 125
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-direct {v0, v1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-static {v0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    goto :goto_0

    .line 140
    :cond_1
    new-instance v0, Ljava/lang/Throwable;

    .line 141
    .line 142
    const-string v1, "i"

    .line 143
    .line 144
    const-string v2, " : removeFromPlaylist: MediaLibrary is null"

    .line 145
    .line 146
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-direct {v0, v1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-static {v0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    :goto_0
    new-instance v0, LC2/e;

    .line 158
    .line 159
    const/4 v2, 0x1

    .line 160
    invoke-direct {v0, p0, v2}, LC2/e;-><init>(Ljava/lang/Object;I)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1, p1, v0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    iput-object p1, p0, LD9/i;->j:LHh/f;

    .line 168
    .line 169
    return-void
.end method

.method public final f()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LD9/i;->i:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LD9/i;->j:LHh/f;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, LHh/f;->e()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, LD9/i;->j:LHh/f;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-static {v1}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    new-instance v1, LE9/c;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    iget-object p0, p0, LD9/i;->g:Ljava/lang/String;

    .line 31
    .line 32
    invoke-direct {v1, p0, v2, v3}, LE9/b;-><init>(Ljava/lang/String;J)V

    .line 33
    .line 34
    .line 35
    return-object v1
.end method

.method public final g()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object p0, p0, LD9/i;->i:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v0, LD9/i$a;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    invoke-direct {v0, p0, v2, v3, v1}, LE9/b;-><init>(IJLjava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public final h()Ljava/lang/Object;
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;

    .line 2
    .line 3
    iget-object v6, p0, LD9/i;->i:Lcom/apple/android/music/model/BaseContentItem;

    .line 4
    .line 5
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v4

    .line 9
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget v5, p0, LD9/q;->f:I

    .line 18
    .line 19
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;-><init>(IJLjava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseContentItem;->getCollectionId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LD9/i;->j:LHh/f;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1}, LHh/f;->e()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    iget-object p0, p0, LD9/i;->j:LHh/f;

    .line 36
    .line 37
    if-eqz p0, :cond_0

    .line 38
    .line 39
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-object v0
.end method

.method public final i()I
    .locals 0

    .line 1
    const/16 p0, 0x54

    .line 2
    .line 3
    return p0
.end method

.method public final j()I
    .locals 0

    .line 1
    const/16 p0, 0x55

    .line 2
    .line 3
    return p0
.end method

.method public final k()I
    .locals 0

    .line 1
    const/16 p0, 0x49

    .line 2
    .line 3
    return p0
.end method

.method public final l()Landroid/view/View$OnClickListener;
    .locals 2

    .line 1
    new-instance v0, LD9/h;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LD9/h;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public final n()I
    .locals 0

    .line 1
    iget-object p0, p0, LD9/i;->i:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 4
    .line 5
    .line 6
    const p0, 0x7f140a62

    .line 7
    .line 8
    .line 9
    return p0
.end method
