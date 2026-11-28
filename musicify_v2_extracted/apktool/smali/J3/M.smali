.class public final LJ3/M;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ3/M$a;
    }
.end annotation


# static fields
.field public static final h:LJ3/L;

.field public static final i:Ljava/util/Random;


# instance fields
.field public final a:Lz3/M$d;

.field public final b:Lz3/M$b;

.field public final c:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "LJ3/M$a;",
            ">;"
        }
    .end annotation
.end field

.field public d:LJ3/O0;

.field public e:Lz3/M;

.field public f:Ljava/lang/String;

.field public g:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LJ3/L;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJ3/M;->h:LJ3/L;

    .line 7
    .line 8
    new-instance v0, Ljava/util/Random;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LJ3/M;->i:Ljava/util/Random;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lz3/M$d;

    .line 5
    .line 6
    invoke-direct {v0}, Lz3/M$d;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LJ3/M;->a:Lz3/M$d;

    .line 10
    .line 11
    new-instance v0, Lz3/M$b;

    .line 12
    .line 13
    invoke-direct {v0}, Lz3/M$b;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LJ3/M;->b:Lz3/M$b;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LJ3/M;->c:Ljava/util/HashMap;

    .line 24
    .line 25
    sget-object v0, Lz3/M;->a:Lz3/M$a;

    .line 26
    .line 27
    iput-object v0, p0, LJ3/M;->e:Lz3/M;

    .line 28
    .line 29
    const-wide/16 v0, -0x1

    .line 30
    .line 31
    iput-wide v0, p0, LJ3/M;->g:J

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final a(LJ3/M$a;)V
    .locals 4

    .line 1
    iget-wide v0, p1, LJ3/M$a;->c:J

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long v2, v0, v2

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    iget-boolean p1, p1, LJ3/M$a;->e:Z

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iput-wide v0, p0, LJ3/M;->g:J

    .line 14
    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, LJ3/M;->f:Ljava/lang/String;

    .line 17
    .line 18
    return-void
.end method

.method public final b(ILR3/v$b;)LJ3/M$a;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, LJ3/M;->c:Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-virtual {v3}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    const/4 v5, 0x0

    .line 18
    const-wide v6, 0x7fffffffffffffffL

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v8

    .line 27
    if-eqz v8, :cond_8

    .line 28
    .line 29
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    check-cast v8, LJ3/M$a;

    .line 34
    .line 35
    iget-wide v9, v8, LJ3/M$a;->c:J

    .line 36
    .line 37
    const-wide/16 v11, -0x1

    .line 38
    .line 39
    cmp-long v9, v9, v11

    .line 40
    .line 41
    if-nez v9, :cond_2

    .line 42
    .line 43
    iget v9, v8, LJ3/M$a;->b:I

    .line 44
    .line 45
    if-ne v1, v9, :cond_2

    .line 46
    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    iget-object v9, v8, LJ3/M$a;->g:LJ3/M;

    .line 50
    .line 51
    iget-object v10, v9, LJ3/M;->c:Ljava/util/HashMap;

    .line 52
    .line 53
    iget-object v13, v9, LJ3/M;->f:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v10, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v10

    .line 59
    check-cast v10, LJ3/M$a;

    .line 60
    .line 61
    if-eqz v10, :cond_1

    .line 62
    .line 63
    iget-wide v13, v10, LJ3/M$a;->c:J

    .line 64
    .line 65
    cmp-long v10, v13, v11

    .line 66
    .line 67
    if-eqz v10, :cond_1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    iget-wide v9, v9, LJ3/M;->g:J

    .line 71
    .line 72
    const-wide/16 v13, 0x1

    .line 73
    .line 74
    add-long/2addr v13, v9

    .line 75
    :goto_1
    iget-wide v9, v2, LR3/v$b;->d:J

    .line 76
    .line 77
    cmp-long v13, v9, v13

    .line 78
    .line 79
    if-ltz v13, :cond_2

    .line 80
    .line 81
    iput-wide v9, v8, LJ3/M$a;->c:J

    .line 82
    .line 83
    :cond_2
    iget-object v9, v8, LJ3/M$a;->d:LR3/v$b;

    .line 84
    .line 85
    if-eqz v2, :cond_3

    .line 86
    .line 87
    iget-wide v13, v2, LR3/v$b;->d:J

    .line 88
    .line 89
    cmp-long v10, v13, v11

    .line 90
    .line 91
    if-nez v10, :cond_4

    .line 92
    .line 93
    :cond_3
    move-wide v15, v11

    .line 94
    goto :goto_2

    .line 95
    :cond_4
    if-nez v9, :cond_5

    .line 96
    .line 97
    invoke-virtual {v2}, LR3/v$b;->b()Z

    .line 98
    .line 99
    .line 100
    move-result v10

    .line 101
    if-nez v10, :cond_0

    .line 102
    .line 103
    move-wide v15, v11

    .line 104
    iget-wide v11, v8, LJ3/M$a;->c:J

    .line 105
    .line 106
    cmp-long v10, v13, v11

    .line 107
    .line 108
    if-nez v10, :cond_0

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_5
    move-wide v15, v11

    .line 112
    iget-wide v10, v9, LR3/v$b;->d:J

    .line 113
    .line 114
    cmp-long v10, v13, v10

    .line 115
    .line 116
    if-nez v10, :cond_0

    .line 117
    .line 118
    iget v10, v2, LR3/v$b;->b:I

    .line 119
    .line 120
    iget v11, v9, LR3/v$b;->b:I

    .line 121
    .line 122
    if-ne v10, v11, :cond_0

    .line 123
    .line 124
    iget v10, v2, LR3/v$b;->c:I

    .line 125
    .line 126
    iget v11, v9, LR3/v$b;->c:I

    .line 127
    .line 128
    if-ne v10, v11, :cond_0

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :goto_2
    iget v10, v8, LJ3/M$a;->b:I

    .line 132
    .line 133
    if-ne v1, v10, :cond_0

    .line 134
    .line 135
    :goto_3
    iget-wide v10, v8, LJ3/M$a;->c:J

    .line 136
    .line 137
    cmp-long v12, v10, v15

    .line 138
    .line 139
    if-eqz v12, :cond_7

    .line 140
    .line 141
    cmp-long v12, v10, v6

    .line 142
    .line 143
    if-gez v12, :cond_6

    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_6
    if-nez v12, :cond_0

    .line 147
    .line 148
    sget v10, LC3/d0;->a:I

    .line 149
    .line 150
    iget-object v10, v5, LJ3/M$a;->d:LR3/v$b;

    .line 151
    .line 152
    if-eqz v10, :cond_0

    .line 153
    .line 154
    if-eqz v9, :cond_0

    .line 155
    .line 156
    move-object v5, v8

    .line 157
    goto/16 :goto_0

    .line 158
    .line 159
    :cond_7
    :goto_4
    move-object v5, v8

    .line 160
    move-wide v6, v10

    .line 161
    goto/16 :goto_0

    .line 162
    .line 163
    :cond_8
    if-nez v5, :cond_9

    .line 164
    .line 165
    sget-object v4, LJ3/M;->h:LJ3/L;

    .line 166
    .line 167
    invoke-virtual {v4}, LJ3/L;->get()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    check-cast v4, Ljava/lang/String;

    .line 172
    .line 173
    new-instance v5, LJ3/M$a;

    .line 174
    .line 175
    invoke-direct {v5, v0, v4, v1, v2}, LJ3/M$a;-><init>(LJ3/M;Ljava/lang/String;ILR3/v$b;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v3, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    :cond_9
    return-object v5
.end method

.method public final declared-synchronized c(Lz3/M;LR3/v$b;)Ljava/lang/String;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p2, LR3/v$b;->a:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v1, p0, LJ3/M;->b:Lz3/M$b;

    .line 5
    .line 6
    invoke-virtual {p1, v0, v1}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget p1, p1, Lz3/M$b;->c:I

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, LJ3/M;->b(ILR3/v$b;)LJ3/M$a;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object p1, p1, LJ3/M$a;->a:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-object p1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method

.method public final d(LJ3/b$a;)V
    .locals 7

    .line 1
    iget-object v0, p1, LJ3/b$a;->b:Lz3/M;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, LJ3/M;->c:Ljava/util/HashMap;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LJ3/M;->f:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz p1, :cond_2

    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, LJ3/M$a;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1}, LJ3/M;->a(LJ3/M$a;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v0, p0, LJ3/M;->f:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, LJ3/M$a;

    .line 35
    .line 36
    iget v1, p1, LJ3/b$a;->c:I

    .line 37
    .line 38
    iget-object v2, p1, LJ3/b$a;->d:LR3/v$b;

    .line 39
    .line 40
    invoke-virtual {p0, v1, v2}, LJ3/M;->b(ILR3/v$b;)LJ3/M$a;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v3, v3, LJ3/M$a;->a:Ljava/lang/String;

    .line 45
    .line 46
    iput-object v3, p0, LJ3/M;->f:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p0, p1}, LJ3/M;->e(LJ3/b$a;)V

    .line 49
    .line 50
    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    invoke-virtual {v2}, LR3/v$b;->b()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_2

    .line 58
    .line 59
    iget-wide v3, v2, LR3/v$b;->d:J

    .line 60
    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    iget-wide v5, v0, LJ3/M$a;->c:J

    .line 64
    .line 65
    cmp-long p1, v5, v3

    .line 66
    .line 67
    if-nez p1, :cond_1

    .line 68
    .line 69
    iget-object p1, v0, LJ3/M$a;->d:LR3/v$b;

    .line 70
    .line 71
    if-eqz p1, :cond_1

    .line 72
    .line 73
    iget v0, p1, LR3/v$b;->b:I

    .line 74
    .line 75
    iget v5, v2, LR3/v$b;->b:I

    .line 76
    .line 77
    if-ne v0, v5, :cond_1

    .line 78
    .line 79
    iget p1, p1, LR3/v$b;->c:I

    .line 80
    .line 81
    iget v0, v2, LR3/v$b;->c:I

    .line 82
    .line 83
    if-eq p1, v0, :cond_2

    .line 84
    .line 85
    :cond_1
    new-instance p1, LR3/v$b;

    .line 86
    .line 87
    iget-object v0, v2, LR3/v$b;->a:Ljava/lang/Object;

    .line 88
    .line 89
    invoke-direct {p1, v0, v3, v4}, LR3/v$b;-><init>(Ljava/lang/Object;J)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v1, p1}, LJ3/M;->b(ILR3/v$b;)LJ3/M$a;

    .line 93
    .line 94
    .line 95
    iget-object p0, p0, LJ3/M;->d:LJ3/O0;

    .line 96
    .line 97
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    :cond_2
    return-void
.end method

.method public final declared-synchronized e(LJ3/b$a;)V
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LJ3/M;->d:LJ3/O0;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-object v0, p1, LJ3/b$a;->b:Lz3/M;

    .line 8
    .line 9
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 10
    .line 11
    .line 12
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :cond_0
    :try_start_1
    iget-object v0, p1, LJ3/b$a;->d:LR3/v$b;

    .line 18
    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    iget-wide v0, v0, LR3/v$b;->d:J

    .line 22
    .line 23
    const-wide/16 v2, -0x1

    .line 24
    .line 25
    cmp-long v4, v0, v2

    .line 26
    .line 27
    if-eqz v4, :cond_2

    .line 28
    .line 29
    iget-object v4, p0, LJ3/M;->c:Ljava/util/HashMap;

    .line 30
    .line 31
    iget-object v5, p0, LJ3/M;->f:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    check-cast v4, LJ3/M$a;

    .line 38
    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    iget-wide v4, v4, LJ3/M$a;->c:J

    .line 42
    .line 43
    cmp-long v6, v4, v2

    .line 44
    .line 45
    if-eqz v6, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget-wide v4, p0, LJ3/M;->g:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    .line 50
    const-wide/16 v6, 0x1

    .line 51
    .line 52
    add-long/2addr v4, v6

    .line 53
    :goto_0
    cmp-long v0, v0, v4

    .line 54
    .line 55
    if-gez v0, :cond_2

    .line 56
    .line 57
    monitor-exit p0

    .line 58
    return-void

    .line 59
    :cond_2
    :try_start_2
    iget-object v0, p0, LJ3/M;->c:Ljava/util/HashMap;

    .line 60
    .line 61
    iget-object v1, p0, LJ3/M;->f:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, LJ3/M$a;

    .line 68
    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    iget-wide v4, v0, LJ3/M$a;->c:J

    .line 72
    .line 73
    cmp-long v1, v4, v2

    .line 74
    .line 75
    if-nez v1, :cond_3

    .line 76
    .line 77
    iget v0, v0, LJ3/M$a;->b:I

    .line 78
    .line 79
    iget v1, p1, LJ3/b$a;->c:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    .line 81
    if-eq v0, v1, :cond_3

    .line 82
    .line 83
    monitor-exit p0

    .line 84
    return-void

    .line 85
    :catchall_0
    move-exception p1

    .line 86
    goto/16 :goto_2

    .line 87
    .line 88
    :cond_3
    :try_start_3
    iget v0, p1, LJ3/b$a;->c:I

    .line 89
    .line 90
    iget-object v1, p1, LJ3/b$a;->d:LR3/v$b;

    .line 91
    .line 92
    invoke-virtual {p0, v0, v1}, LJ3/M;->b(ILR3/v$b;)LJ3/M$a;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iget-object v1, p0, LJ3/M;->f:Ljava/lang/String;

    .line 97
    .line 98
    if-nez v1, :cond_4

    .line 99
    .line 100
    iget-object v1, v0, LJ3/M$a;->a:Ljava/lang/String;

    .line 101
    .line 102
    iput-object v1, p0, LJ3/M;->f:Ljava/lang/String;

    .line 103
    .line 104
    :cond_4
    iget-object v1, p1, LJ3/b$a;->d:LR3/v$b;

    .line 105
    .line 106
    const/4 v2, 0x1

    .line 107
    if-eqz v1, :cond_5

    .line 108
    .line 109
    invoke-virtual {v1}, LR3/v$b;->b()Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-eqz v1, :cond_5

    .line 114
    .line 115
    new-instance v1, LR3/v$b;

    .line 116
    .line 117
    iget-object v3, p1, LJ3/b$a;->d:LR3/v$b;

    .line 118
    .line 119
    iget-object v4, v3, LR3/v$b;->a:Ljava/lang/Object;

    .line 120
    .line 121
    iget-wide v5, v3, LR3/v$b;->d:J

    .line 122
    .line 123
    iget v3, v3, LR3/v$b;->b:I

    .line 124
    .line 125
    invoke-direct {v1, v4, v5, v6, v3}, LR3/v$b;-><init>(Ljava/lang/Object;JI)V

    .line 126
    .line 127
    .line 128
    iget v3, p1, LJ3/b$a;->c:I

    .line 129
    .line 130
    invoke-virtual {p0, v3, v1}, LJ3/M;->b(ILR3/v$b;)LJ3/M$a;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    iget-boolean v3, v1, LJ3/M$a;->e:Z

    .line 135
    .line 136
    if-nez v3, :cond_5

    .line 137
    .line 138
    iput-boolean v2, v1, LJ3/M$a;->e:Z

    .line 139
    .line 140
    iget-object v1, p1, LJ3/b$a;->b:Lz3/M;

    .line 141
    .line 142
    iget-object v3, p1, LJ3/b$a;->d:LR3/v$b;

    .line 143
    .line 144
    iget-object v3, v3, LR3/v$b;->a:Ljava/lang/Object;

    .line 145
    .line 146
    iget-object v4, p0, LJ3/M;->b:Lz3/M$b;

    .line 147
    .line 148
    invoke-virtual {v1, v3, v4}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 149
    .line 150
    .line 151
    iget-object v1, p0, LJ3/M;->b:Lz3/M$b;

    .line 152
    .line 153
    iget-object v3, p1, LJ3/b$a;->d:LR3/v$b;

    .line 154
    .line 155
    iget v3, v3, LR3/v$b;->b:I

    .line 156
    .line 157
    invoke-virtual {v1, v3}, Lz3/M$b;->d(I)J

    .line 158
    .line 159
    .line 160
    move-result-wide v3

    .line 161
    invoke-static {v3, v4}, LC3/d0;->e0(J)J

    .line 162
    .line 163
    .line 164
    move-result-wide v3

    .line 165
    iget-object v1, p0, LJ3/M;->b:Lz3/M$b;

    .line 166
    .line 167
    iget-wide v5, v1, Lz3/M$b;->e:J

    .line 168
    .line 169
    invoke-static {v5, v6}, LC3/d0;->e0(J)J

    .line 170
    .line 171
    .line 172
    move-result-wide v5

    .line 173
    add-long/2addr v3, v5

    .line 174
    const-wide/16 v5, 0x0

    .line 175
    .line 176
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 177
    .line 178
    .line 179
    iget-object v1, p0, LJ3/M;->d:LJ3/O0;

    .line 180
    .line 181
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    :cond_5
    iget-boolean v1, v0, LJ3/M$a;->e:Z

    .line 185
    .line 186
    if-nez v1, :cond_6

    .line 187
    .line 188
    iput-boolean v2, v0, LJ3/M$a;->e:Z

    .line 189
    .line 190
    iget-object v1, p0, LJ3/M;->d:LJ3/O0;

    .line 191
    .line 192
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    :cond_6
    iget-object v1, v0, LJ3/M$a;->a:Ljava/lang/String;

    .line 196
    .line 197
    iget-object v3, p0, LJ3/M;->f:Ljava/lang/String;

    .line 198
    .line 199
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    if-eqz v1, :cond_8

    .line 204
    .line 205
    iget-boolean v1, v0, LJ3/M$a;->f:Z

    .line 206
    .line 207
    if-nez v1, :cond_8

    .line 208
    .line 209
    iput-boolean v2, v0, LJ3/M$a;->f:Z

    .line 210
    .line 211
    iget-object v1, p0, LJ3/M;->d:LJ3/O0;

    .line 212
    .line 213
    iget-object v0, v0, LJ3/M$a;->a:Ljava/lang/String;

    .line 214
    .line 215
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    iget-object v2, p1, LJ3/b$a;->d:LR3/v$b;

    .line 219
    .line 220
    if-eqz v2, :cond_7

    .line 221
    .line 222
    invoke-virtual {v2}, LR3/v$b;->b()Z

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    if-eqz v2, :cond_7

    .line 227
    .line 228
    goto :goto_1

    .line 229
    :cond_7
    invoke-virtual {v1}, LJ3/O0;->g()V

    .line 230
    .line 231
    .line 232
    iput-object v0, v1, LJ3/O0;->j:Ljava/lang/String;

    .line 233
    .line 234
    invoke-static {}, LJ3/E0;->a()Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    invoke-static {v0}, LJ3/e0;->a(Landroid/media/metrics/PlaybackMetrics$Builder;)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    invoke-static {v0}, LJ3/f0;->b(Landroid/media/metrics/PlaybackMetrics$Builder;)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    iput-object v0, v1, LJ3/O0;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 247
    .line 248
    iget-object v0, p1, LJ3/b$a;->b:Lz3/M;

    .line 249
    .line 250
    iget-object p1, p1, LJ3/b$a;->d:LR3/v$b;

    .line 251
    .line 252
    invoke-virtual {v1, v0, p1}, LJ3/O0;->h(Lz3/M;LR3/v$b;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 253
    .line 254
    .line 255
    :cond_8
    :goto_1
    monitor-exit p0

    .line 256
    return-void

    .line 257
    :goto_2
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 258
    throw p1
.end method
