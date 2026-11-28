.class public final Lcom/apple/android/music/player/Z0;
.super Lz3/M;
.source "MusicApp"


# instance fields
.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz3/w;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lz3/M;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)I
    .locals 5

    .line 1
    const-string v0, "uid"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Ljava/lang/Long;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p1, Ljava/lang/Long;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    const/4 v0, -0x1

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    iget-object p0, p0, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const/4 p1, 0x0

    .line 28
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_2

    .line 33
    .line 34
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Lz3/w;

    .line 39
    .line 40
    iget-object v3, v3, Lz3/w;->d:Lz3/y;

    .line 41
    .line 42
    iget-object v3, v3, Lz3/y;->J:Landroid/os/Bundle;

    .line 43
    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    const-string v4, "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"

    .line 47
    .line 48
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 49
    .line 50
    .line 51
    move-result-wide v3

    .line 52
    cmp-long v3, v3, v1

    .line 53
    .line 54
    if-nez v3, :cond_1

    .line 55
    .line 56
    return p1

    .line 57
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    return v0
.end method

.method public final f(ILz3/M$b;Z)Lz3/M$b;
    .locals 10

    .line 1
    const-string v1, "period"

    .line 2
    .line 3
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 7
    .line 8
    invoke-static {p1, v1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lz3/w;

    .line 13
    .line 14
    if-eqz v1, :cond_5

    .line 15
    .line 16
    iget-object v1, v1, Lz3/w;->d:Lz3/y;

    .line 17
    .line 18
    iget-object v2, v1, Lz3/y;->J:Landroid/os/Bundle;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    const-string v4, "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"

    .line 23
    .line 24
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    :goto_0
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    const-wide/16 v4, 0x0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :goto_1
    iget-object v1, v1, Lz3/y;->h:Ljava/lang/Long;

    .line 37
    .line 38
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 46
    .line 47
    .line 48
    move-result-wide v6

    .line 49
    const/16 v1, 0x3e8

    .line 50
    .line 51
    int-to-long v8, v1

    .line 52
    mul-long/2addr v6, v8

    .line 53
    goto :goto_2

    .line 54
    :cond_1
    move-wide v6, v4

    .line 55
    :goto_2
    iget-object v1, p2, Lz3/M$b;->b:Ljava/lang/Object;

    .line 56
    .line 57
    iget-wide v8, p2, Lz3/M$b;->d:J

    .line 58
    .line 59
    cmp-long v4, v8, v4

    .line 60
    .line 61
    if-eqz v4, :cond_2

    .line 62
    .line 63
    move-wide v4, v8

    .line 64
    goto :goto_3

    .line 65
    :cond_2
    move-wide v4, v6

    .line 66
    :goto_3
    iget-wide v6, p2, Lz3/M$b;->e:J

    .line 67
    .line 68
    const/4 v8, 0x0

    .line 69
    if-eqz p3, :cond_3

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_3
    move-object v2, v8

    .line 73
    :goto_4
    if-eqz p3, :cond_4

    .line 74
    .line 75
    goto :goto_5

    .line 76
    :cond_4
    move-object v1, v8

    .line 77
    :goto_5
    sget-object v8, Lz3/a;->f:Lz3/a;

    .line 78
    .line 79
    const/4 v9, 0x0

    .line 80
    move-object v0, v2

    .line 81
    move-object v2, v1

    .line 82
    move-object v1, v0

    .line 83
    move v3, p1

    .line 84
    move-object v0, p2

    .line 85
    invoke-virtual/range {v0 .. v9}, Lz3/M$b;->i(Ljava/lang/Object;Ljava/lang/Object;IJJLz3/a;Z)V

    .line 86
    .line 87
    .line 88
    :cond_5
    return-object p2
.end method

.method public final h()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final l(I)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p1, p0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lz3/w;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    const-string p1, "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 22
    .line 23
    .line 24
    move-result-wide p0

    .line 25
    :goto_0
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_0
    int-to-long p0, p1

    .line 31
    goto :goto_0
.end method

.method public final m(ILz3/M$d;J)Lz3/M$d;
    .locals 22

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    const-string v1, "window"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p0

    .line 9
    .line 10
    iget-object v1, v1, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 11
    .line 12
    move/from16 v2, p1

    .line 13
    .line 14
    invoke-static {v2, v1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lz3/w;

    .line 19
    .line 20
    if-eqz v1, :cond_6

    .line 21
    .line 22
    iget-object v3, v1, Lz3/w;->d:Lz3/y;

    .line 23
    .line 24
    iget-object v4, v3, Lz3/y;->J:Landroid/os/Bundle;

    .line 25
    .line 26
    const-wide/16 v5, 0x0

    .line 27
    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    const-string v7, "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"

    .line 31
    .line 32
    invoke-virtual {v4, v7}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 33
    .line 34
    .line 35
    move-result-wide v7

    .line 36
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    :goto_0
    iget-object v7, v3, Lz3/y;->h:Ljava/lang/Long;

    .line 46
    .line 47
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    if-eqz v7, :cond_1

    .line 53
    .line 54
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 55
    .line 56
    .line 57
    move-result-wide v10

    .line 58
    const/16 v7, 0x3e8

    .line 59
    .line 60
    int-to-long v12, v7

    .line 61
    mul-long/2addr v10, v12

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    move-wide v10, v8

    .line 64
    :goto_1
    iget-object v7, v0, Lz3/M$d;->d:LBd/c;

    .line 65
    .line 66
    iget-wide v12, v0, Lz3/M$d;->n:J

    .line 67
    .line 68
    cmp-long v14, v12, v8

    .line 69
    .line 70
    if-eqz v14, :cond_2

    .line 71
    .line 72
    move-wide v15, v12

    .line 73
    goto :goto_2

    .line 74
    :cond_2
    move-wide v15, v10

    .line 75
    :goto_2
    iget-boolean v10, v0, Lz3/M$d;->j:Z

    .line 76
    .line 77
    if-nez v10, :cond_4

    .line 78
    .line 79
    cmp-long v10, v15, v8

    .line 80
    .line 81
    if-nez v10, :cond_3

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_3
    const/4 v10, 0x0

    .line 85
    :goto_3
    move v11, v10

    .line 86
    goto :goto_5

    .line 87
    :cond_4
    :goto_4
    const/4 v10, 0x1

    .line 88
    goto :goto_3

    .line 89
    :goto_5
    iget-boolean v10, v0, Lz3/M$d;->i:Z

    .line 90
    .line 91
    iget-wide v12, v0, Lz3/M$d;->m:J

    .line 92
    .line 93
    cmp-long v8, v12, v8

    .line 94
    .line 95
    if-eqz v8, :cond_5

    .line 96
    .line 97
    move-wide v13, v12

    .line 98
    goto :goto_6

    .line 99
    :cond_5
    move-wide v13, v5

    .line 100
    :goto_6
    iget-wide v5, v0, Lz3/M$d;->q:J

    .line 101
    .line 102
    iget-object v3, v3, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 103
    .line 104
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-object v3, v4

    .line 108
    move-wide/from16 v19, v5

    .line 109
    .line 110
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    move-object v8, v3

    .line 116
    move-object v3, v7

    .line 117
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    move-object v12, v8

    .line 123
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    move-object/from16 v17, v12

    .line 129
    .line 130
    iget-object v12, v1, Lz3/w;->c:Lz3/w$f;

    .line 131
    .line 132
    move/from16 v18, p1

    .line 133
    .line 134
    move/from16 v21, v2

    .line 135
    .line 136
    move-object v2, v1

    .line 137
    move-object/from16 v1, v17

    .line 138
    .line 139
    move/from16 v17, v21

    .line 140
    .line 141
    invoke-virtual/range {v0 .. v20}, Lz3/M$d;->b(Ljava/lang/Object;Lz3/w;LBd/c;JJJZZLz3/w$f;JJIIJ)V

    .line 142
    .line 143
    .line 144
    :cond_6
    return-object p2
.end method

.method public final o()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
