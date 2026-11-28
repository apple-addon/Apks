.class public final LRe/t3;
.super LRe/Y3;
.source "MusicApp"


# instance fields
.field public final d:Ljava/util/HashMap;

.field public final e:LRe/y0;

.field public final f:LRe/y0;

.field public final g:LRe/y0;

.field public final h:LRe/y0;

.field public final j:LRe/y0;

.field public final k:LRe/y0;


# direct methods
.method public constructor <init>(LRe/c4;)V
    .locals 4

    .line 1
    invoke-direct {p0, p1}, LRe/Y3;-><init>(LRe/c4;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LRe/t3;->d:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance p1, LRe/y0;

    .line 12
    .line 13
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "last_delete_stale"

    .line 18
    .line 19
    const-wide/16 v2, 0x0

    .line 20
    .line 21
    invoke-direct {p1, v0, v1, v2, v3}, LRe/y0;-><init>(LRe/x0;Ljava/lang/String;J)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LRe/t3;->e:LRe/y0;

    .line 25
    .line 26
    new-instance p1, LRe/y0;

    .line 27
    .line 28
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "last_delete_stale_batch"

    .line 33
    .line 34
    invoke-direct {p1, v0, v1, v2, v3}, LRe/y0;-><init>(LRe/x0;Ljava/lang/String;J)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, LRe/t3;->f:LRe/y0;

    .line 38
    .line 39
    new-instance p1, LRe/y0;

    .line 40
    .line 41
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "backoff"

    .line 46
    .line 47
    invoke-direct {p1, v0, v1, v2, v3}, LRe/y0;-><init>(LRe/x0;Ljava/lang/String;J)V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, LRe/t3;->g:LRe/y0;

    .line 51
    .line 52
    new-instance p1, LRe/y0;

    .line 53
    .line 54
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v1, "last_upload"

    .line 59
    .line 60
    invoke-direct {p1, v0, v1, v2, v3}, LRe/y0;-><init>(LRe/x0;Ljava/lang/String;J)V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, LRe/t3;->h:LRe/y0;

    .line 64
    .line 65
    new-instance p1, LRe/y0;

    .line 66
    .line 67
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const-string v1, "last_upload_attempt"

    .line 72
    .line 73
    invoke-direct {p1, v0, v1, v2, v3}, LRe/y0;-><init>(LRe/x0;Ljava/lang/String;J)V

    .line 74
    .line 75
    .line 76
    iput-object p1, p0, LRe/t3;->j:LRe/y0;

    .line 77
    .line 78
    new-instance p1, LRe/y0;

    .line 79
    .line 80
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const-string v1, "midnight_offset"

    .line 85
    .line 86
    invoke-direct {p1, v0, v1, v2, v3}, LRe/y0;-><init>(LRe/x0;Ljava/lang/String;J)V

    .line 87
    .line 88
    .line 89
    iput-object p1, p0, LRe/t3;->k:LRe/y0;

    .line 90
    .line 91
    return-void
.end method


# virtual methods
.method public final o()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final p(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LRe/t3;->q(Ljava/lang/String;)Landroid/util/Pair;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    iget-object p0, p0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Ljava/lang/String;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string p0, "00000000-0000-0000-0000-000000000000"

    .line 16
    .line 17
    :goto_0
    invoke-static {}, LRe/o4;->u0()Ljava/security/MessageDigest;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    return-object p0

    .line 25
    :cond_1
    sget-object p2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 26
    .line 27
    new-instance v0, Ljava/math/BigInteger;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p1, p0}, Ljava/security/MessageDigest;->digest([B)[B

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const/4 p1, 0x1

    .line 38
    invoke-direct {v0, p1, p0}, Ljava/math/BigInteger;-><init>(I[B)V

    .line 39
    .line 40
    .line 41
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const-string p1, "%032X"

    .line 46
    .line 47
    invoke-static {p2, p1, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method

.method public final q(Ljava/lang/String;)Landroid/util/Pair;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LRe/u1;->a:LRe/R0;

    .line 7
    .line 8
    iget-object v2, v1, LRe/R0;->H:Lse/a;

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    iget-object v4, p0, LRe/t3;->d:Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-virtual {v4, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    check-cast v5, LRe/r3;

    .line 24
    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    iget-wide v6, v5, LRe/r3;->c:J

    .line 28
    .line 29
    cmp-long v6, v2, v6

    .line 30
    .line 31
    if-gez v6, :cond_0

    .line 32
    .line 33
    new-instance p0, Landroid/util/Pair;

    .line 34
    .line 35
    iget-boolean p1, v5, LRe/r3;->b:Z

    .line 36
    .line 37
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object v0, v5, LRe/r3;->a:Ljava/lang/String;

    .line 42
    .line 43
    invoke-direct {p0, v0, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_0
    iget-object v6, v1, LRe/R0;->g:LRe/j;

    .line 48
    .line 49
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    sget-object v7, LRe/I;->b:LRe/S;

    .line 53
    .line 54
    invoke-virtual {v6, p1, v7}, LRe/j;->n(Ljava/lang/String;LRe/S;)J

    .line 55
    .line 56
    .line 57
    move-result-wide v7

    .line 58
    add-long/2addr v7, v2

    .line 59
    :try_start_0
    iget-object v1, v1, LRe/R0;->a:Landroid/content/Context;

    .line 60
    .line 61
    invoke-static {v1}, LVd/a;->a(Landroid/content/Context;)LVd/a$a;

    .line 62
    .line 63
    .line 64
    move-result-object v1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    goto :goto_0

    .line 66
    :catch_0
    move-exception v1

    .line 67
    goto :goto_1

    .line 68
    :catch_1
    if-eqz v5, :cond_1

    .line 69
    .line 70
    :try_start_1
    iget-wide v9, v5, LRe/r3;->c:J

    .line 71
    .line 72
    sget-object v1, LRe/I;->c:LRe/S;

    .line 73
    .line 74
    invoke-virtual {v6, p1, v1}, LRe/j;->n(Ljava/lang/String;LRe/S;)J

    .line 75
    .line 76
    .line 77
    move-result-wide v11

    .line 78
    add-long/2addr v9, v11

    .line 79
    cmp-long v1, v2, v9

    .line 80
    .line 81
    if-gez v1, :cond_1

    .line 82
    .line 83
    new-instance v1, Landroid/util/Pair;

    .line 84
    .line 85
    iget-object v2, v5, LRe/r3;->a:Ljava/lang/String;

    .line 86
    .line 87
    iget-boolean v3, v5, LRe/r3;->b:Z

    .line 88
    .line 89
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-direct {v1, v2, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    return-object v1

    .line 97
    :cond_1
    const/4 v1, 0x0

    .line 98
    :goto_0
    if-nez v1, :cond_2

    .line 99
    .line 100
    new-instance v1, Landroid/util/Pair;

    .line 101
    .line 102
    const-string v2, "00000000-0000-0000-0000-000000000000"

    .line 103
    .line 104
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 105
    .line 106
    invoke-direct {v1, v2, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    return-object v1

    .line 110
    :cond_2
    iget-object v2, v1, LVd/a$a;->a:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 111
    .line 112
    iget-boolean v1, v1, LVd/a$a;->b:Z

    .line 113
    .line 114
    if-eqz v2, :cond_3

    .line 115
    .line 116
    :try_start_2
    new-instance v3, LRe/r3;

    .line 117
    .line 118
    invoke-direct {v3, v1, v2, v7, v8}, LRe/r3;-><init>(ZLjava/lang/String;J)V

    .line 119
    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_3
    new-instance v3, LRe/r3;

    .line 123
    .line 124
    invoke-direct {v3, v1, v0, v7, v8}, LRe/r3;-><init>(ZLjava/lang/String;J)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :goto_1
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    const-string v2, "Unable to get advertising id"

    .line 133
    .line 134
    iget-object p0, p0, LRe/m0;->y:LRe/o0;

    .line 135
    .line 136
    invoke-virtual {p0, v1, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    new-instance v3, LRe/r3;

    .line 140
    .line 141
    const/4 p0, 0x0

    .line 142
    invoke-direct {v3, p0, v0, v7, v8}, LRe/r3;-><init>(ZLjava/lang/String;J)V

    .line 143
    .line 144
    .line 145
    :goto_2
    invoke-virtual {v4, p1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    new-instance p0, Landroid/util/Pair;

    .line 149
    .line 150
    iget-boolean p1, v3, LRe/r3;->b:Z

    .line 151
    .line 152
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    iget-object v0, v3, LRe/r3;->a:Ljava/lang/String;

    .line 157
    .line 158
    invoke-direct {p0, v0, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    return-object p0
.end method
