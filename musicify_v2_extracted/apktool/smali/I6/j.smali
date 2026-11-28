.class public final LI6/j;
.super LI6/V;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI6/V<",
        "Lcom/apple/android/medialibrary/results/SVMediaError;",
        ">;"
    }
.end annotation


# instance fields
.field public f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public g:LM6/d;

.field public h:I

.field public i:Lcom/apple/android/medialibrary/library/MediaLibrary$d;

.field public j:Ljava/lang/String;

.field public k:J

.field public l:J

.field public m:Lcom/apple/android/music/model/AudioCapability;

.field public n:Z

.field public o:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/d;ILcom/apple/android/medialibrary/library/MediaLibrary$d;Lcom/apple/android/medialibrary/library/a;I)V
    .locals 1

    .line 1
    const-string v0, "j"

    .line 2
    .line 3
    invoke-direct {p0, p6, v0, p5}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LI6/j;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 7
    .line 8
    iput-object p2, p0, LI6/j;->g:LM6/d;

    .line 9
    .line 10
    iput p3, p0, LI6/j;->h:I

    .line 11
    .line 12
    iput-object p4, p0, LI6/j;->i:Lcom/apple/android/medialibrary/library/MediaLibrary$d;

    .line 13
    .line 14
    const-string p1, ""

    .line 15
    .line 16
    iput-object p1, p0, LI6/j;->j:Ljava/lang/String;

    .line 17
    .line 18
    const-wide/16 p1, 0x0

    .line 19
    .line 20
    iput-wide p1, p0, LI6/j;->k:J

    .line 21
    .line 22
    iput-wide p1, p0, LI6/j;->l:J

    .line 23
    .line 24
    sget-object p3, Lcom/apple/android/music/model/AudioCapability;->Undefined:Lcom/apple/android/music/model/AudioCapability;

    .line 25
    .line 26
    iput-object p3, p0, LI6/j;->m:Lcom/apple/android/music/model/AudioCapability;

    .line 27
    .line 28
    const/4 p3, 0x0

    .line 29
    iput-boolean p3, p0, LI6/j;->n:Z

    .line 30
    .line 31
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, LI6/j;->o:Ljava/lang/Long;

    .line 36
    .line 37
    return-void
.end method

.method public static v(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/a;Lcom/apple/android/medialibrary/library/MediaLibrary$d;Lcom/apple/android/medialibrary/library/a;LE6/a;LE5/b;)LMh/g;
    .locals 2

    .line 1
    new-instance v0, LI6/j;

    .line 2
    .line 3
    iget-object p5, p5, LE5/b;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p5, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    .line 7
    invoke-virtual {p5}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 8
    .line 9
    .line 10
    move-result p5

    .line 11
    const-string v1, "j"

    .line 12
    .line 13
    invoke-direct {v0, p5, v1, p3}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 14
    .line 15
    .line 16
    iput-object p0, v0, LI6/j;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 17
    .line 18
    iget-object p0, p1, LM6/a;->a:LM6/d;

    .line 19
    .line 20
    iput-object p0, v0, LI6/j;->g:LM6/d;

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    iput p0, v0, LI6/j;->h:I

    .line 24
    .line 25
    iput-object p2, v0, LI6/j;->i:Lcom/apple/android/medialibrary/library/MediaLibrary$d;

    .line 26
    .line 27
    iget-object p2, p1, LM6/a;->b:Ljava/lang/String;

    .line 28
    .line 29
    iput-object p2, v0, LI6/j;->j:Ljava/lang/String;

    .line 30
    .line 31
    iget-wide p2, p1, LM6/a;->c:J

    .line 32
    .line 33
    iput-wide p2, v0, LI6/j;->k:J

    .line 34
    .line 35
    iget-wide p2, p1, LM6/a;->d:J

    .line 36
    .line 37
    iput-wide p2, v0, LI6/j;->l:J

    .line 38
    .line 39
    iget-object p2, p1, LM6/a;->e:Lcom/apple/android/music/model/AudioCapability;

    .line 40
    .line 41
    iput-object p2, v0, LI6/j;->m:Lcom/apple/android/music/model/AudioCapability;

    .line 42
    .line 43
    sget-object p2, LM6/b;->LYRICS:LM6/b;

    .line 44
    .line 45
    iget-object p3, p1, LM6/a;->f:LM6/b;

    .line 46
    .line 47
    if-ne p3, p2, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 p0, 0x0

    .line 51
    :goto_0
    iput-boolean p0, v0, LI6/j;->n:Z

    .line 52
    .line 53
    iget-wide p0, p1, LM6/a;->g:J

    .line 54
    .line 55
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    iput-object p0, v0, LI6/j;->o:Ljava/lang/Long;

    .line 60
    .line 61
    sget-object p0, LWh/a;->a:LOh/o;

    .line 62
    .line 63
    new-instance p0, LOh/d;

    .line 64
    .line 65
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 66
    .line 67
    invoke-direct {p0, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, p0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    new-instance p1, LG6/i;

    .line 75
    .line 76
    invoke-direct {p1, v0, p4}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 77
    .line 78
    .line 79
    new-instance p2, LMh/f;

    .line 80
    .line 81
    invoke-direct {p2, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 82
    .line 83
    .line 84
    new-instance p0, LG6/h;

    .line 85
    .line 86
    invoke-direct {p0, v0, p4}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 87
    .line 88
    .line 89
    new-instance p1, LMh/d;

    .line 90
    .line 91
    invoke-direct {p1, p2, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 92
    .line 93
    .line 94
    new-instance p0, LG6/j;

    .line 95
    .line 96
    invoke-direct {p0, v0, p4}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 97
    .line 98
    .line 99
    new-instance p2, LMh/g;

    .line 100
    .line 101
    invoke-direct {p2, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 102
    .line 103
    .line 104
    return-object p2
.end method


# virtual methods
.method public final u(Lzh/o;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 4
    .line 5
    invoke-direct {v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, v0, LI6/j;->i:Lcom/apple/android/medialibrary/library/MediaLibrary$d;

    .line 9
    .line 10
    iget-object v3, v0, LI6/j;->g:LM6/d;

    .line 11
    .line 12
    iget-object v4, v0, LI6/j;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 13
    .line 14
    iget v5, v0, LI6/j;->h:I

    .line 15
    .line 16
    const/4 v6, 0x0

    .line 17
    if-nez v5, :cond_0

    .line 18
    .line 19
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    iget-object v8, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/MediaLibrary$d;->a()I

    .line 26
    .line 27
    .line 28
    move-result v9

    .line 29
    invoke-virtual {v7, v8, v9}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->clearItemDownloadState(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;I)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object v7, v6

    .line 35
    :goto_0
    const/4 v8, 0x1

    .line 36
    if-ne v5, v8, :cond_1

    .line 37
    .line 38
    iget-object v2, v0, LI6/j;->m:Lcom/apple/android/music/model/AudioCapability;

    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    .line 41
    .line 42
    .line 43
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    iget-object v8, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 48
    .line 49
    invoke-virtual {v2}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    .line 50
    .line 51
    .line 52
    move-result v14

    .line 53
    iget-object v2, v0, LI6/j;->o:Ljava/lang/Long;

    .line 54
    .line 55
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 56
    .line 57
    .line 58
    move-result-wide v16

    .line 59
    iget-object v9, v0, LI6/j;->j:Ljava/lang/String;

    .line 60
    .line 61
    iget-wide v10, v0, LI6/j;->k:J

    .line 62
    .line 63
    iget-wide v12, v0, LI6/j;->l:J

    .line 64
    .line 65
    iget-boolean v15, v0, LI6/j;->n:Z

    .line 66
    .line 67
    invoke-virtual/range {v7 .. v17}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->setItemDownloaded(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Ljava/lang/String;JJIZJ)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    const/4 v8, 0x2

    .line 73
    if-ne v5, v8, :cond_2

    .line 74
    .line 75
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    iget-object v3, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 80
    .line 81
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/MediaLibrary$d;->a()I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    invoke-virtual {v4, v3, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->setCollectionPartiallyDownloaded(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;I)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    :cond_2
    :goto_1
    if-eqz v7, :cond_3

    .line 90
    .line 91
    new-instance v1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 92
    .line 93
    invoke-virtual {v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    invoke-direct {v1, v2}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v7}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 101
    .line 102
    .line 103
    :cond_3
    move-object/from16 v2, p1

    .line 104
    .line 105
    invoke-virtual {v0, v2, v1, v6}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 106
    .line 107
    .line 108
    return-void
.end method
