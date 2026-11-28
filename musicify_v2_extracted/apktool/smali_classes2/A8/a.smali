.class public abstract LA8/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz8/f;
.implements LAk/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lz8/f;",
        "LAk/f<",
        "Ljk/F;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lz8/f$e;

.field public final b:LH8/b;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;

.field public final f:Ljava/lang/String;

.field public final g:Lz8/e;

.field public h:D

.field public j:Lz8/f$c;

.field public final k:LXh/c;

.field public final l:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public x:LAk/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAk/d<",
            "Ljk/F;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz8/f$e;LH8/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz8/e;)V
    .locals 1

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LA8/a;->a:Lz8/f$e;

    .line 10
    .line 11
    iput-object p2, p0, LA8/a;->b:LH8/b;

    .line 12
    .line 13
    iput-object p3, p0, LA8/a;->c:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p4, p0, LA8/a;->d:Ljava/lang/String;

    .line 16
    .line 17
    iput-object p5, p0, LA8/a;->e:Ljava/lang/String;

    .line 18
    .line 19
    iput-object p6, p0, LA8/a;->f:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p7, p0, LA8/a;->g:Lz8/e;

    .line 22
    .line 23
    sget-object p1, Lz8/f$c;->IDLE:Lz8/f$c;

    .line 24
    .line 25
    iput-object p1, p0, LA8/a;->j:Lz8/f$c;

    .line 26
    .line 27
    invoke-static {}, LXh/c;->p()LXh/c;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, LA8/a;->k:LXh/c;

    .line 32
    .line 33
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 34
    .line 35
    const/4 p2, 0x0

    .line 36
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, LA8/a;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final a(Lz8/f$c;)V
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LA8/a;->j:Lz8/f$c;

    .line 7
    .line 8
    return-void
.end method

.method public final b()LH8/b;
    .locals 0

    .line 1
    iget-object p0, p0, LA8/a;->b:LH8/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c(LAk/d;Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/d<",
            "Ljk/F;",
            ">;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LA8/a;->j:Lz8/f$c;

    .line 10
    .line 11
    sget-object p2, Lz8/f$c;->ERROR:Lz8/f$c;

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, LA8/a;->n(Lz8/f$c;Lz8/f$c;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final cancel()V
    .locals 2

    .line 1
    iget-object v0, p0, LA8/a;->x:LAk/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LAk/d;->L()Z

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LA8/a;->x:LAk/d;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, LAk/d;->cancel()V

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, LA8/a;->j:Lz8/f$c;

    .line 19
    .line 20
    sget-object v1, Lz8/f$c;->COMPLETED:Lz8/f$c;

    .line 21
    .line 22
    if-eq v0, v1, :cond_2

    .line 23
    .line 24
    new-instance v0, Ljava/io/File;

    .line 25
    .line 26
    invoke-virtual {p0}, LA8/a;->k()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v1, "DWBase Cancel"

    .line 34
    .line 35
    invoke-virtual {p0, v0, v1}, LA8/a;->j(Ljava/io/File;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    iget-object v0, p0, LA8/a;->j:Lz8/f$c;

    .line 39
    .line 40
    sget-object v1, Lz8/f$c;->CANCELLED:Lz8/f$c;

    .line 41
    .line 42
    invoke-virtual {p0, v0, v1}, LA8/a;->n(Lz8/f$c;Lz8/f$c;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public abstract d()J
.end method

.method public final f()V
    .locals 4

    .line 1
    iget-object v0, p0, LA8/a;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->weakCompareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LA8/a;->d()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    const-wide/16 v2, 0x0

    .line 13
    .line 14
    cmp-long v2, v0, v2

    .line 15
    .line 16
    if-lez v2, :cond_0

    .line 17
    .line 18
    new-instance v2, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v3, "bytes="

    .line 21
    .line 22
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v0, "-"

    .line 29
    .line 30
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    :goto_0
    sget-object v1, LA8/c;->a:LAk/G;

    .line 40
    .line 41
    iget-object v1, p0, LA8/a;->d:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {v1, v0}, LA8/c;->a(Ljava/lang/String;Ljava/lang/String;)LAk/d;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, LA8/a;->x:LAk/d;

    .line 48
    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    invoke-interface {v0, p0}, LAk/d;->l0(LAk/f;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    return-void
.end method

.method public final g(LAk/d;LAk/E;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/d<",
            "Ljk/F;",
            ">;",
            "LAk/E<",
            "Ljk/F;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p2, LAk/E;->a:Ljk/D;

    .line 7
    .line 8
    iget-object v0, p0, LA8/a;->j:Lz8/f$c;

    .line 9
    .line 10
    sget-object v1, Lz8/f$c;->DOWNLOADING:Lz8/f$c;

    .line 11
    .line 12
    invoke-virtual {p0, v0, v1}, LA8/a;->n(Lz8/f$c;Lz8/f$c;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljk/D;->c()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    :try_start_0
    invoke-virtual {p0, p2}, LA8/a;->l(LAk/E;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, LA8/a;->j:Lz8/f$c;

    .line 28
    .line 29
    sget-object p2, Lz8/f$c;->COMPLETED:Lz8/f$c;

    .line 30
    .line 31
    invoke-virtual {p0, p1, p2}, LA8/a;->n(Lz8/f$c;Lz8/f$c;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p1, p0, LA8/a;->j:Lz8/f$c;

    .line 38
    .line 39
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, LA8/a;->j:Lz8/f$c;

    .line 43
    .line 44
    sget-object p2, Lz8/f$c;->PAUSED:Lz8/f$c;

    .line 45
    .line 46
    if-eq p1, p2, :cond_1

    .line 47
    .line 48
    sget-object p2, Lz8/f$c;->ERROR:Lz8/f$c;

    .line 49
    .line 50
    invoke-virtual {p0, p1, p2}, LA8/a;->n(Lz8/f$c;Lz8/f$c;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, LA8/a;->j:Lz8/f$c;

    .line 58
    .line 59
    sget-object p2, Lz8/f$c;->ERROR:Lz8/f$c;

    .line 60
    .line 61
    invoke-virtual {p0, p1, p2}, LA8/a;->n(Lz8/f$c;Lz8/f$c;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    return-void

    .line 65
    :cond_2
    iget-object p1, p0, LA8/a;->j:Lz8/f$c;

    .line 66
    .line 67
    sget-object p2, Lz8/f$c;->ERROR:Lz8/f$c;

    .line 68
    .line 69
    invoke-virtual {p0, p1, p2}, LA8/a;->n(Lz8/f$c;Lz8/f$c;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final i()LXh/c;
    .locals 0

    .line 1
    iget-object p0, p0, LA8/a;->k:LXh/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final id()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LA8/a;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract j(Ljava/io/File;Ljava/lang/String;)V
.end method

.method public final k()Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, LA8/a;->f:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LA8/a;->e:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public final l(LAk/E;)Z
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/E<",
            "Ljk/F;",
            ">;)Z"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    invoke-static {}, Lja/J;->c()Lcom/apple/android/music/download/g;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    sget-object v3, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    if-ne v2, v3, :cond_0

    .line 13
    .line 14
    invoke-static {}, Ls8/j;->h()Z

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    if-nez v5, :cond_0

    .line 19
    .line 20
    return v4

    .line 21
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    .line 23
    .line 24
    move-result-wide v5

    .line 25
    invoke-virtual {v1}, LA8/a;->k()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    iget-object v8, v0, LAk/E;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v8, Ljk/F;

    .line 32
    .line 33
    iget-object v0, v0, LAk/E;->a:Ljk/D;

    .line 34
    .line 35
    iget v0, v0, Ljk/D;->d:I

    .line 36
    .line 37
    const/16 v9, 0xce

    .line 38
    .line 39
    const/4 v10, 0x1

    .line 40
    if-ne v0, v9, :cond_1

    .line 41
    .line 42
    move v0, v10

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move v0, v4

    .line 45
    :goto_0
    const-wide/16 v11, 0x0

    .line 46
    .line 47
    const-wide/16 v13, -0x1

    .line 48
    .line 49
    const/4 v9, 0x0

    .line 50
    if-ne v2, v3, :cond_2

    .line 51
    .line 52
    :try_start_0
    invoke-static {}, Ls8/j;->h()Z

    .line 53
    .line 54
    .line 55
    move-result v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    if-nez v2, :cond_2

    .line 57
    .line 58
    move-wide/from16 v21, v5

    .line 59
    .line 60
    move-wide/from16 v19, v11

    .line 61
    .line 62
    goto/16 :goto_a

    .line 63
    .line 64
    :catchall_0
    move-exception v0

    .line 65
    move-object v8, v9

    .line 66
    goto/16 :goto_12

    .line 67
    .line 68
    :catch_0
    move-exception v0

    .line 69
    move-wide/from16 v21, v5

    .line 70
    .line 71
    move-object v8, v9

    .line 72
    move-wide/from16 v19, v11

    .line 73
    .line 74
    goto/16 :goto_9

    .line 75
    .line 76
    :cond_2
    :try_start_1
    new-instance v2, Ljava/io/File;

    .line 77
    .line 78
    invoke-direct {v2, v7}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const/16 v3, 0x1000

    .line 82
    .line 83
    new-array v3, v3, [B
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_5
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    .line 85
    if-eqz v8, :cond_3

    .line 86
    .line 87
    :try_start_2
    invoke-virtual {v8}, Ljk/F;->b()J

    .line 88
    .line 89
    .line 90
    move-result-wide v15
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 91
    goto :goto_1

    .line 92
    :cond_3
    move-wide v15, v11

    .line 93
    :goto_1
    :try_start_3
    invoke-virtual {v2}, Ljava/io/File;->length()J

    .line 94
    .line 95
    .line 96
    move-result-wide v17
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_5
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 97
    cmp-long v7, v17, v11

    .line 98
    .line 99
    if-lez v7, :cond_4

    .line 100
    .line 101
    add-long v15, v15, v17

    .line 102
    .line 103
    :cond_4
    move-wide/from16 v19, v11

    .line 104
    .line 105
    move-wide v11, v15

    .line 106
    if-eqz v8, :cond_5

    .line 107
    .line 108
    :try_start_4
    invoke-virtual {v8}, Ljk/F;->a()Ljava/io/InputStream;

    .line 109
    .line 110
    .line 111
    move-result-object v7
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 112
    goto :goto_3

    .line 113
    :catch_1
    move-exception v0

    .line 114
    move-wide/from16 v21, v5

    .line 115
    .line 116
    :goto_2
    move-object v8, v9

    .line 117
    goto/16 :goto_9

    .line 118
    .line 119
    :cond_5
    move-object v7, v9

    .line 120
    :goto_3
    :try_start_5
    new-instance v8, Ljava/io/FileOutputStream;

    .line 121
    .line 122
    invoke-direct {v8, v2, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 123
    .line 124
    .line 125
    move-wide/from16 v15, v19

    .line 126
    .line 127
    :goto_4
    :try_start_6
    iget-object v2, v1, LA8/a;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 128
    .line 129
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-nez v2, :cond_a

    .line 134
    .line 135
    const/4 v2, -0x1

    .line 136
    if-eqz v7, :cond_6

    .line 137
    .line 138
    invoke-virtual {v7, v3}, Ljava/io/InputStream;->read([B)I

    .line 139
    .line 140
    .line 141
    move-result v9

    .line 142
    goto :goto_7

    .line 143
    :catchall_1
    move-exception v0

    .line 144
    :goto_5
    move-object v9, v7

    .line 145
    goto/16 :goto_12

    .line 146
    .line 147
    :catch_2
    move-exception v0

    .line 148
    move-wide/from16 v21, v5

    .line 149
    .line 150
    :goto_6
    move-object v9, v7

    .line 151
    goto :goto_9

    .line 152
    :cond_6
    move v9, v2

    .line 153
    :goto_7
    if-ne v9, v2, :cond_9

    .line 154
    .line 155
    invoke-virtual {v8}, Ljava/io/OutputStream;->flush()V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v8}, Ljava/io/FileOutputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-virtual {v2}, Ljava/nio/channels/FileChannel;->size()J

    .line 163
    .line 164
    .line 165
    move-result-wide v2
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 166
    if-eqz v0, :cond_7

    .line 167
    .line 168
    move-wide v13, v2

    .line 169
    goto :goto_8

    .line 170
    :cond_7
    move-wide v13, v15

    .line 171
    :goto_8
    if-eqz v7, :cond_8

    .line 172
    .line 173
    invoke-virtual {v7}, Ljava/io/InputStream;->close()V

    .line 174
    .line 175
    .line 176
    :cond_8
    invoke-virtual {v8}, Ljava/io/FileOutputStream;->close()V

    .line 177
    .line 178
    .line 179
    move-wide/from16 v21, v5

    .line 180
    .line 181
    goto :goto_a

    .line 182
    :cond_9
    :try_start_7
    invoke-virtual {v8, v3, v4, v9}, Ljava/io/FileOutputStream;->write([BII)V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 183
    .line 184
    .line 185
    move-wide/from16 v21, v5

    .line 186
    .line 187
    int-to-long v4, v9

    .line 188
    add-long/2addr v15, v4

    .line 189
    add-long v4, v15, v17

    .line 190
    .line 191
    :try_start_8
    invoke-virtual {v1, v4, v5, v11, v12}, LA8/a;->m(JJ)V

    .line 192
    .line 193
    .line 194
    move-wide/from16 v5, v21

    .line 195
    .line 196
    const/4 v4, 0x0

    .line 197
    goto :goto_4

    .line 198
    :catch_3
    move-exception v0

    .line 199
    goto :goto_6

    .line 200
    :cond_a
    move-wide/from16 v21, v5

    .line 201
    .line 202
    new-instance v0, Ljava/io/IOException;

    .line 203
    .line 204
    const-string v3, "PAUSE"

    .line 205
    .line 206
    invoke-direct {v0, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    throw v0
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 210
    :catchall_2
    move-exception v0

    .line 211
    move-object v8, v9

    .line 212
    goto :goto_5

    .line 213
    :catch_4
    move-exception v0

    .line 214
    move-wide/from16 v21, v5

    .line 215
    .line 216
    move-object v8, v9

    .line 217
    goto :goto_6

    .line 218
    :catch_5
    move-exception v0

    .line 219
    move-wide/from16 v21, v5

    .line 220
    .line 221
    move-wide/from16 v19, v11

    .line 222
    .line 223
    goto :goto_2

    .line 224
    :goto_9
    :try_start_9
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 225
    .line 226
    .line 227
    if-eqz v9, :cond_b

    .line 228
    .line 229
    invoke-virtual {v9}, Ljava/io/InputStream;->close()V

    .line 230
    .line 231
    .line 232
    :cond_b
    if-eqz v8, :cond_c

    .line 233
    .line 234
    invoke-virtual {v8}, Ljava/io/FileOutputStream;->close()V

    .line 235
    .line 236
    .line 237
    :cond_c
    :goto_a
    cmp-long v0, v13, v19

    .line 238
    .line 239
    if-lez v0, :cond_16

    .line 240
    .line 241
    iget-object v3, v1, LA8/a;->j:Lz8/f$c;

    .line 242
    .line 243
    sget-object v4, Lz8/f$c;->PAUSED:Lz8/f$c;

    .line 244
    .line 245
    if-eq v3, v4, :cond_15

    .line 246
    .line 247
    move-object v3, v1

    .line 248
    check-cast v3, Lz8/d;

    .line 249
    .line 250
    iget-object v4, v3, LA8/a;->b:LH8/b;

    .line 251
    .line 252
    const-string v5, "ERROR setWritable() "

    .line 253
    .line 254
    const-string v6, "ERROR setReadable() "

    .line 255
    .line 256
    const-string v7, "ERROR exists() "

    .line 257
    .line 258
    invoke-static {}, Lja/J;->c()Lcom/apple/android/music/download/g;

    .line 259
    .line 260
    .line 261
    move-result-object v8

    .line 262
    sget-object v9, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    .line 263
    .line 264
    if-ne v8, v9, :cond_d

    .line 265
    .line 266
    invoke-static {}, Ls8/j;->h()Z

    .line 267
    .line 268
    .line 269
    move-result v8

    .line 270
    if-nez v8, :cond_d

    .line 271
    .line 272
    goto/16 :goto_e

    .line 273
    .line 274
    :cond_d
    iget-object v8, v3, Lz8/d;->y:Lz8/a;

    .line 275
    .line 276
    iget-object v9, v8, Lz8/a;->i:Ljava/lang/String;

    .line 277
    .line 278
    iget-object v9, v8, Lz8/a;->k:Ljava/lang/String;

    .line 279
    .line 280
    const-string v11, "HLS"

    .line 281
    .line 282
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v9

    .line 286
    if-eqz v9, :cond_e

    .line 287
    .line 288
    iget-object v9, v8, Lz8/a;->p:Ljava/lang/String;

    .line 289
    .line 290
    if-eqz v9, :cond_e

    .line 291
    .line 292
    new-instance v9, Ljava/io/File;

    .line 293
    .line 294
    iget-object v11, v8, Lz8/a;->j:Ljava/lang/String;

    .line 295
    .line 296
    sget-object v12, Ljava/io/File;->separator:Ljava/lang/String;

    .line 297
    .line 298
    iget-object v15, v8, Lz8/a;->p:Ljava/lang/String;

    .line 299
    .line 300
    invoke-static {v11, v12, v15}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v11

    .line 304
    invoke-direct {v9, v11}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    goto :goto_b

    .line 308
    :cond_e
    new-instance v9, Ljava/io/File;

    .line 309
    .line 310
    iget-object v11, v8, Lz8/a;->j:Ljava/lang/String;

    .line 311
    .line 312
    sget-object v12, Ljava/io/File;->separator:Ljava/lang/String;

    .line 313
    .line 314
    iget-object v15, v8, Lz8/a;->i:Ljava/lang/String;

    .line 315
    .line 316
    invoke-static {v11, v12, v15}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v11

    .line 320
    invoke-direct {v9, v11}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    :goto_b
    :try_start_a
    invoke-virtual {v9}, Ljava/io/File;->exists()Z

    .line 324
    .line 325
    .line 326
    move-result v11
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_6

    .line 327
    const-string v12, "/"

    .line 328
    .line 329
    if-eqz v11, :cond_14

    .line 330
    .line 331
    :try_start_b
    invoke-virtual {v9}, Ljava/io/File;->canRead()Z

    .line 332
    .line 333
    .line 334
    move-result v7

    .line 335
    if-nez v7, :cond_10

    .line 336
    .line 337
    invoke-virtual {v9, v10}, Ljava/io/File;->setReadable(Z)Z

    .line 338
    .line 339
    .line 340
    move-result v7

    .line 341
    if-eqz v7, :cond_f

    .line 342
    .line 343
    goto :goto_c

    .line 344
    :cond_f
    new-instance v0, Ljava/lang/SecurityException;

    .line 345
    .line 346
    iget-object v1, v8, Lz8/a;->j:Ljava/lang/String;

    .line 347
    .line 348
    iget-object v2, v8, Lz8/a;->i:Ljava/lang/String;

    .line 349
    .line 350
    new-instance v4, Ljava/lang/StringBuilder;

    .line 351
    .line 352
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 359
    .line 360
    .line 361
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    invoke-direct {v0, v1}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    throw v0

    .line 372
    :catch_6
    move-exception v0

    .line 373
    goto :goto_f

    .line 374
    :cond_10
    :goto_c
    invoke-virtual {v9}, Ljava/io/File;->canWrite()Z

    .line 375
    .line 376
    .line 377
    move-result v6

    .line 378
    if-nez v6, :cond_12

    .line 379
    .line 380
    invoke-virtual {v9, v10}, Ljava/io/File;->setWritable(Z)Z

    .line 381
    .line 382
    .line 383
    move-result v6

    .line 384
    if-eqz v6, :cond_11

    .line 385
    .line 386
    goto :goto_d

    .line 387
    :cond_11
    new-instance v0, Ljava/lang/SecurityException;

    .line 388
    .line 389
    iget-object v1, v8, Lz8/a;->j:Ljava/lang/String;

    .line 390
    .line 391
    iget-object v2, v8, Lz8/a;->i:Ljava/lang/String;

    .line 392
    .line 393
    new-instance v4, Ljava/lang/StringBuilder;

    .line 394
    .line 395
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 399
    .line 400
    .line 401
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 405
    .line 406
    .line 407
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v1

    .line 411
    invoke-direct {v0, v1}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    throw v0

    .line 415
    :cond_12
    :goto_d
    invoke-static {v9, v8}, Lz8/d;->o(Ljava/io/File;Lz8/a;)V

    .line 416
    .line 417
    .line 418
    iput-wide v13, v8, Lz8/a;->h:J

    .line 419
    .line 420
    const/16 v5, 0x400

    .line 421
    .line 422
    int-to-long v5, v5

    .line 423
    div-long v5, v13, v5

    .line 424
    .line 425
    invoke-virtual {v4, v5, v6}, Lcom/apple/android/music/model/BasePlaybackItem;->setFileSize(J)V

    .line 426
    .line 427
    .line 428
    invoke-virtual {v9}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v5

    .line 432
    iput-object v5, v4, LH8/b;->y:Ljava/lang/String;
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_6

    .line 433
    .line 434
    :goto_e
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 435
    .line 436
    .line 437
    move-result-wide v3

    .line 438
    sub-long v3, v3, v21

    .line 439
    .line 440
    cmp-long v5, v3, v19

    .line 441
    .line 442
    if-gtz v5, :cond_13

    .line 443
    .line 444
    const-wide/16 v3, 0x1

    .line 445
    .line 446
    :cond_13
    const/16 v5, 0x8

    .line 447
    .line 448
    int-to-long v5, v5

    .line 449
    mul-long/2addr v13, v5

    .line 450
    div-long/2addr v13, v3

    .line 451
    invoke-virtual {v1}, LA8/a;->k()Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    goto :goto_10

    .line 455
    :cond_14
    :try_start_c
    new-instance v0, Ljava/lang/SecurityException;

    .line 456
    .line 457
    iget-object v1, v8, Lz8/a;->j:Ljava/lang/String;

    .line 458
    .line 459
    iget-object v2, v8, Lz8/a;->i:Ljava/lang/String;

    .line 460
    .line 461
    new-instance v4, Ljava/lang/StringBuilder;

    .line 462
    .line 463
    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 473
    .line 474
    .line 475
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v1

    .line 479
    invoke-direct {v0, v1}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    throw v0
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_6

    .line 483
    :goto_f
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v1

    .line 487
    new-instance v2, Ljava/lang/StringBuilder;

    .line 488
    .line 489
    const-string v4, "Catch Ex:"

    .line 490
    .line 491
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 492
    .line 493
    .line 494
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 495
    .line 496
    .line 497
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v1

    .line 501
    invoke-virtual {v3, v9, v1}, Lz8/d;->j(Ljava/io/File;Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    throw v0

    .line 505
    :cond_15
    new-instance v0, Ljava/lang/Exception;

    .line 506
    .line 507
    const-string v1, "SHOULD NOT BE IN PAUSED STATE"

    .line 508
    .line 509
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    throw v0

    .line 513
    :cond_16
    :goto_10
    if-lez v0, :cond_17

    .line 514
    .line 515
    move v4, v10

    .line 516
    goto :goto_11

    .line 517
    :cond_17
    const/4 v4, 0x0

    .line 518
    :goto_11
    return v4

    .line 519
    :catchall_3
    move-exception v0

    .line 520
    :goto_12
    if-eqz v9, :cond_18

    .line 521
    .line 522
    invoke-virtual {v9}, Ljava/io/InputStream;->close()V

    .line 523
    .line 524
    .line 525
    :cond_18
    if-eqz v8, :cond_19

    .line 526
    .line 527
    invoke-virtual {v8}, Ljava/io/FileOutputStream;->close()V

    .line 528
    .line 529
    .line 530
    :cond_19
    throw v0
.end method

.method public final m(JJ)V
    .locals 11

    .line 1
    iget-object v0, p0, LA8/a;->g:Lz8/e;

    .line 2
    .line 3
    iget-boolean v1, v0, Lz8/e;->b:Z

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, LA8/a;->k:LXh/c;

    .line 8
    .line 9
    invoke-virtual {v1}, LXh/c;->q()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    long-to-double v2, p1

    .line 16
    const-wide/high16 v4, 0x4059000000000000L    # 100.0

    .line 17
    .line 18
    mul-double/2addr v2, v4

    .line 19
    long-to-double v4, p3

    .line 20
    div-double/2addr v2, v4

    .line 21
    cmp-long v4, p1, p3

    .line 22
    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    iget-wide v4, p0, LA8/a;->h:D

    .line 26
    .line 27
    iget-wide v6, v0, Lz8/e;->c:D

    .line 28
    .line 29
    add-double/2addr v4, v6

    .line 30
    cmpl-double v0, v2, v4

    .line 31
    .line 32
    if-lez v0, :cond_1

    .line 33
    .line 34
    :cond_0
    iput-wide v2, p0, LA8/a;->h:D

    .line 35
    .line 36
    new-instance v4, Lz8/f$b;

    .line 37
    .line 38
    iget-object v5, p0, LA8/a;->c:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v6, p0, LA8/a;->b:LH8/b;

    .line 41
    .line 42
    move-wide v7, p1

    .line 43
    move-wide v9, p3

    .line 44
    invoke-direct/range {v4 .. v10}, Lz8/f$b;-><init>(Ljava/lang/String;LH8/b;JJ)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v4}, LXh/c;->c(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method

.method public final n(Lz8/f$c;Lz8/f$c;)V
    .locals 3

    .line 1
    iput-object p2, p0, LA8/a;->j:Lz8/f$c;

    .line 2
    .line 3
    iget-object v0, p0, LA8/a;->g:Lz8/e;

    .line 4
    .line 5
    iget-boolean v0, v0, Lz8/e;->a:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LA8/a;->k:LXh/c;

    .line 10
    .line 11
    invoke-virtual {v0}, LXh/c;->q()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    new-instance v1, Lz8/f$d;

    .line 18
    .line 19
    iget-object v2, p0, LA8/a;->c:Ljava/lang/String;

    .line 20
    .line 21
    iget-object p0, p0, LA8/a;->b:LH8/b;

    .line 22
    .line 23
    invoke-direct {v1, v2, p0, p1, p2}, Lz8/f$d;-><init>(Ljava/lang/String;LH8/b;Lz8/f$c;Lz8/f$c;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, LXh/c;->c(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final pause()V
    .locals 3

    .line 1
    iget-object v0, p0, LA8/a;->x:LAk/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LAk/d;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LA8/a;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->weakCompareAndSet(ZZ)Z

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LA8/a;->x:LAk/d;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, LAk/d;->L()Z

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, LA8/a;->j:Lz8/f$c;

    .line 26
    .line 27
    sget-object v1, Lz8/f$c;->PAUSED:Lz8/f$c;

    .line 28
    .line 29
    invoke-virtual {p0, v0, v1}, LA8/a;->n(Lz8/f$c;Lz8/f$c;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final run()V
    .locals 2

    .line 1
    sget-object v0, LA8/c;->a:LAk/G;

    .line 2
    .line 3
    iget-object v0, p0, LA8/a;->d:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v0, v1}, LA8/c;->a(Ljava/lang/String;Ljava/lang/String;)LAk/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, LA8/a;->x:LAk/d;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0, p0}, LAk/d;->l0(LAk/f;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object p0, p0, LA8/a;->x:LAk/d;

    .line 18
    .line 19
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final state()Lz8/f$c;
    .locals 0

    .line 1
    iget-object p0, p0, LA8/a;->j:Lz8/f$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final type()Lz8/f$e;
    .locals 0

    .line 1
    iget-object p0, p0, LA8/a;->a:Lz8/f$e;

    .line 2
    .line 3
    return-object p0
.end method
