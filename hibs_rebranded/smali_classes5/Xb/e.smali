.class public LXb/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LXb/e$a;
    }
.end annotation


# static fields
.field public static c:LYb/f;

.field public static final d:Z

.field public static final e:J

.field public static final f:Z

.field public static g:LXb/e$a;


# instance fields
.field public a:LXb/e$a;

.field public b:LXb/e$a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    invoke-static {}, LYb/f;->c()LYb/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, LXb/e;->c:LYb/f;

    .line 6
    .line 7
    const-string v0, "jcifs.smb.client.dfs.strictView"

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, v1}, LPb/a;->b(Ljava/lang/String;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    sput-boolean v0, LXb/e;->d:Z

    .line 15
    .line 16
    const-string v0, "jcifs.smb.client.dfs.ttl"

    .line 17
    .line 18
    const-wide/16 v2, 0x12c

    .line 19
    .line 20
    invoke-static {v0, v2, v3}, LPb/a;->h(Ljava/lang/String;J)J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    sput-wide v2, LXb/e;->e:J

    .line 25
    .line 26
    const-string v0, "jcifs.smb.client.dfs.disabled"

    .line 27
    .line 28
    invoke-static {v0, v1}, LPb/a;->b(Ljava/lang/String;Z)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    sput-boolean v0, LXb/e;->f:Z

    .line 33
    .line 34
    new-instance v0, LXb/e$a;

    .line 35
    .line 36
    const-wide/16 v1, 0x0

    .line 37
    .line 38
    invoke-direct {v0, v1, v2}, LXb/e$a;-><init>(J)V

    .line 39
    .line 40
    .line 41
    sput-object v0, LXb/e;->g:LXb/e$a;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LXb/e;->a:LXb/e$a;

    .line 6
    .line 7
    iput-object v0, p0, LXb/e;->b:LXb/e$a;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;LXb/v;)LXb/s0;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/A;
        }
    .end annotation

    .line 1
    sget-boolean v0, LXb/e;->f:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    :try_start_0
    invoke-static {p1, v0}, LPb/b;->e(Ljava/lang/String;Z)LPb/b;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-static {v2, v3}, LXb/s0;->u(LPb/b;I)LXb/s0;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v4, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v5, "\\"

    .line 23
    .line 24
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v2, p2, p1, v0}, LXb/s0;->r(LXb/v;Ljava/lang/String;I)LXb/f;

    .line 35
    .line 36
    .line 37
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 38
    if-eqz p1, :cond_4

    .line 39
    .line 40
    move-object p2, p1

    .line 41
    :goto_0
    :try_start_1
    iget-object v0, p2, LXb/f;->e:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {v0}, LPb/b;->d(Ljava/lang/String;)LPb/b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0, v3}, LXb/s0;->u(LPb/b;I)LXb/s0;

    .line 48
    .line 49
    .line 50
    move-result-object p1
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 51
    return-object p1

    .line 52
    :catch_0
    move-exception v0

    .line 53
    :try_start_2
    iget-object p2, p2, LXb/f;->k:LXb/f;

    .line 54
    .line 55
    if-eq p2, p1, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    throw v0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 59
    :catch_1
    move-exception p1

    .line 60
    sget p2, LYb/f;->b:I

    .line 61
    .line 62
    const/4 v0, 0x3

    .line 63
    if-lt p2, v0, :cond_2

    .line 64
    .line 65
    sget-object p2, LXb/e;->c:LYb/f;

    .line 66
    .line 67
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    sget-boolean p2, LXb/e;->d:Z

    .line 71
    .line 72
    if-eqz p2, :cond_4

    .line 73
    .line 74
    instance-of p2, p1, LXb/A;

    .line 75
    .line 76
    if-nez p2, :cond_3

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    check-cast p1, LXb/A;

    .line 80
    .line 81
    throw p1

    .line 82
    :cond_4
    :goto_1
    return-object v1
.end method

.method public b(LXb/s0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LXb/v;)LXb/f;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/A;
        }
    .end annotation

    .line 1
    const-string v0, "\\"

    .line 2
    .line 3
    sget-boolean v1, LXb/e;->f:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    return-object v2

    .line 9
    :cond_0
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    if-eqz p4, :cond_1

    .line 31
    .line 32
    new-instance p3, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    goto :goto_0

    .line 48
    :catch_0
    move-exception p1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    :goto_0
    const/4 p3, 0x0

    .line 51
    invoke-virtual {p1, p5, p2, p3}, LXb/s0;->r(LXb/v;Ljava/lang/String;I)LXb/f;

    .line 52
    .line 53
    .line 54
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    if-eqz p1, :cond_4

    .line 56
    .line 57
    return-object p1

    .line 58
    :goto_1
    sget p2, LYb/f;->b:I

    .line 59
    .line 60
    const/4 p3, 0x4

    .line 61
    if-lt p2, p3, :cond_2

    .line 62
    .line 63
    sget-object p2, LXb/e;->c:LYb/f;

    .line 64
    .line 65
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 66
    .line 67
    .line 68
    :cond_2
    sget-boolean p2, LXb/e;->d:Z

    .line 69
    .line 70
    if-eqz p2, :cond_4

    .line 71
    .line 72
    instance-of p2, p1, LXb/A;

    .line 73
    .line 74
    if-nez p2, :cond_3

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_3
    check-cast p1, LXb/A;

    .line 78
    .line 79
    throw p1

    .line 80
    :cond_4
    :goto_2
    return-object v2
.end method

.method public c(LXb/v;)Ljava/util/HashMap;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/A;
        }
    .end annotation

    .line 1
    sget-boolean v0, LXb/e;->f:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_6

    .line 5
    .line 6
    iget-object v0, p1, LXb/v;->a:Ljava/lang/String;

    .line 7
    .line 8
    const-string v2, "?"

    .line 9
    .line 10
    if-ne v0, v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, LXb/e;->a:LXb/e$a;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    iget-object v0, p0, LXb/e;->a:LXb/e$a;

    .line 22
    .line 23
    iget-wide v4, v0, LXb/e$a;->a:J

    .line 24
    .line 25
    cmp-long v0, v2, v4

    .line 26
    .line 27
    if-lez v0, :cond_1

    .line 28
    .line 29
    iput-object v1, p0, LXb/e;->a:LXb/e$a;

    .line 30
    .line 31
    :cond_1
    iget-object v0, p0, LXb/e;->a:LXb/e$a;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    iget-object p1, v0, LXb/e$a;->b:Ljava/util/HashMap;

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_2
    :try_start_0
    iget-object v0, p1, LXb/v;->a:Ljava/lang/String;

    .line 39
    .line 40
    const/4 v2, 0x1

    .line 41
    invoke-static {v0, v2}, LPb/b;->e(Ljava/lang/String;Z)LPb/b;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-static {v0, v2}, LXb/s0;->u(LPb/b;I)LXb/s0;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v3, LXb/e$a;

    .line 51
    .line 52
    sget-wide v4, LXb/e;->e:J

    .line 53
    .line 54
    const-wide/16 v6, 0xa

    .line 55
    .line 56
    mul-long v4, v4, v6

    .line 57
    .line 58
    invoke-direct {v3, v4, v5}, LXb/e$a;-><init>(J)V

    .line 59
    .line 60
    .line 61
    const-string v4, ""

    .line 62
    .line 63
    invoke-virtual {v0, p1, v4, v2}, LXb/s0;->r(LXb/v;Ljava/lang/String;I)LXb/f;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-eqz p1, :cond_6

    .line 68
    .line 69
    move-object v0, p1

    .line 70
    :cond_3
    iget-object v2, v0, LXb/f;->e:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    iget-object v4, v3, LXb/e$a;->b:Ljava/util/HashMap;

    .line 77
    .line 78
    new-instance v5, Ljava/util/HashMap;

    .line 79
    .line 80
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4, v2, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    iget-object v0, v0, LXb/f;->k:LXb/f;

    .line 87
    .line 88
    if-ne v0, p1, :cond_3

    .line 89
    .line 90
    iput-object v3, p0, LXb/e;->a:LXb/e$a;

    .line 91
    .line 92
    iget-object p1, v3, LXb/e$a;->b:Ljava/util/HashMap;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    .line 94
    return-object p1

    .line 95
    :catch_0
    move-exception p1

    .line 96
    sget v0, LYb/f;->b:I

    .line 97
    .line 98
    const/4 v2, 0x3

    .line 99
    if-lt v0, v2, :cond_4

    .line 100
    .line 101
    sget-object v0, LXb/e;->c:LYb/f;

    .line 102
    .line 103
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 104
    .line 105
    .line 106
    :cond_4
    sget-boolean v0, LXb/e;->d:Z

    .line 107
    .line 108
    if-eqz v0, :cond_6

    .line 109
    .line 110
    instance-of v0, p1, LXb/A;

    .line 111
    .line 112
    if-nez v0, :cond_5

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_5
    check-cast p1, LXb/A;

    .line 116
    .line 117
    throw p1

    .line 118
    :cond_6
    :goto_0
    return-object v1
.end method

.method public declared-synchronized d(Ljava/lang/String;LXb/f;)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-boolean v0, LXb/e;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    const/16 v0, 0x5c

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    :try_start_1
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->indexOf(II)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    add-int/lit8 v3, v2, 0x1

    .line 16
    .line 17
    invoke-virtual {p1, v0, v3}, Ljava/lang/String;->indexOf(II)I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {p1, v3, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    iget v4, p2, LXb/f;->c:I

    .line 30
    .line 31
    const/4 v5, 0x0

    .line 32
    invoke-virtual {p1, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    :goto_0
    if-le v4, v1, :cond_1

    .line 45
    .line 46
    add-int/lit8 v6, v4, -0x1

    .line 47
    .line 48
    invoke-virtual {p1, v6}, Ljava/lang/String;->charAt(I)C

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-ne v6, v0, :cond_1

    .line 53
    .line 54
    add-int/lit8 v4, v4, -0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-ge v4, v0, :cond_2

    .line 64
    .line 65
    invoke-virtual {p1, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    :cond_2
    iget v0, p2, LXb/f;->c:I

    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    add-int/lit8 v1, v1, 0x2

    .line 76
    .line 77
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    add-int/2addr v1, v2

    .line 82
    sub-int/2addr v0, v1

    .line 83
    iput v0, p2, LXb/f;->c:I

    .line 84
    .line 85
    iget-object v0, p0, LXb/e;->b:LXb/e$a;

    .line 86
    .line 87
    if-eqz v0, :cond_3

    .line 88
    .line 89
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 90
    .line 91
    .line 92
    move-result-wide v0

    .line 93
    const-wide/16 v2, 0x2710

    .line 94
    .line 95
    add-long/2addr v0, v2

    .line 96
    iget-object v2, p0, LXb/e;->b:LXb/e$a;

    .line 97
    .line 98
    iget-wide v2, v2, LXb/e$a;->a:J

    .line 99
    .line 100
    cmp-long v4, v0, v2

    .line 101
    .line 102
    if-lez v4, :cond_3

    .line 103
    .line 104
    const/4 v0, 0x0

    .line 105
    iput-object v0, p0, LXb/e;->b:LXb/e$a;

    .line 106
    .line 107
    :cond_3
    iget-object v0, p0, LXb/e;->b:LXb/e$a;

    .line 108
    .line 109
    if-nez v0, :cond_4

    .line 110
    .line 111
    new-instance v0, LXb/e$a;

    .line 112
    .line 113
    const-wide/16 v1, 0x0

    .line 114
    .line 115
    invoke-direct {v0, v1, v2}, LXb/e$a;-><init>(J)V

    .line 116
    .line 117
    .line 118
    iput-object v0, p0, LXb/e;->b:LXb/e$a;

    .line 119
    .line 120
    :cond_4
    iget-object v0, p0, LXb/e;->b:LXb/e$a;

    .line 121
    .line 122
    iget-object v0, v0, LXb/e$a;->b:Ljava/util/HashMap;

    .line 123
    .line 124
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 125
    .line 126
    .line 127
    monitor-exit p0

    .line 128
    return-void

    .line 129
    :goto_1
    monitor-exit p0

    .line 130
    throw p1
.end method

.method public e(Ljava/lang/String;LXb/v;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/A;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, LXb/e;->c(LXb/v;)Ljava/util/HashMap;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    :cond_1
    return v0
.end method

.method public declared-synchronized f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LXb/v;)LXb/f;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/A;
        }
    .end annotation

    .line 1
    move-object/from16 v7, p0

    move-object/from16 v0, p3

    move-object/from16 v8, p4

    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    .line 3
    sget-boolean v1, LXb/e;->f:Z

    const/4 v11, 0x0

    if-nez v1, :cond_17

    const-string v1, "IPC$"

    move-object/from16 v2, p2

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto/16 :goto_a

    .line 4
    :cond_0
    invoke-virtual {v7, v8}, LXb/e;->c(LXb/v;)Ljava/util/HashMap;

    move-result-object v1

    const-wide/16 v12, 0x0

    if-eqz v1, :cond_10

    .line 5
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v14

    .line 6
    invoke-virtual {v1, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v15, v1

    check-cast v15, Ljava/util/HashMap;

    if-eqz v15, :cond_f

    .line 7
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v6

    .line 8
    invoke-virtual {v15, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LXb/e$a;

    if-eqz v1, :cond_1

    .line 9
    iget-wide v2, v1, LXb/e$a;->a:J

    cmp-long v4, v9, v2

    if-lez v4, :cond_1

    .line 10
    invoke-virtual {v15, v6}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-object v5, v11

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_b

    :cond_1
    move-object v5, v1

    :goto_0
    if-nez v5, :cond_7

    .line 11
    invoke-virtual {v7, v14, v8}, LXb/e;->a(Ljava/lang/String;LXb/v;)LXb/s0;

    move-result-object v16
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v16, :cond_2

    .line 12
    monitor-exit p0

    return-object v11

    :cond_2
    move-object/from16 v1, p0

    move-object/from16 v2, v16

    move-object v3, v14

    move-object v4, v6

    move-object v11, v5

    move-object/from16 v5, p3

    move-object/from16 p1, v6

    move-object/from16 v6, p4

    .line 13
    :try_start_1
    invoke-virtual/range {v1 .. v6}, LXb/e;->b(LXb/s0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LXb/v;)LXb/f;

    move-result-object v1

    if-eqz v1, :cond_6

    .line 14
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v2

    add-int/lit8 v2, v2, 0x2

    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v3

    add-int/2addr v2, v3

    .line 15
    new-instance v5, LXb/e$a;

    invoke-direct {v5, v12, v13}, LXb/e$a;-><init>(J)V

    move-object v3, v1

    :cond_3
    if-nez v0, :cond_4

    .line 16
    iget-object v4, v5, LXb/e$a;->b:Ljava/util/HashMap;

    iput-object v4, v3, LXb/f;->l:Ljava/util/Map;

    .line 17
    const-string v4, "\\"

    iput-object v4, v3, LXb/f;->m:Ljava/lang/String;

    .line 18
    :cond_4
    iget v4, v3, LXb/f;->c:I

    sub-int/2addr v4, v2

    iput v4, v3, LXb/f;->c:I

    .line 19
    iget-object v3, v3, LXb/f;->k:LXb/f;

    if-ne v3, v1, :cond_3

    .line 20
    iget-object v2, v1, LXb/f;->m:Ljava/lang/String;

    if-eqz v2, :cond_5

    .line 21
    iget-object v3, v5, LXb/e$a;->b:Ljava/util/HashMap;

    invoke-virtual {v3, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    move-object/from16 v6, p1

    .line 22
    invoke-virtual {v15, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v11, v5

    goto :goto_2

    :cond_6
    move-object/from16 v6, p1

    if-nez v0, :cond_9

    .line 23
    sget-object v2, LXb/e;->g:LXb/e$a;

    invoke-virtual {v15, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_7
    move-object v11, v5

    .line 24
    sget-object v1, LXb/e;->g:LXb/e$a;

    if-ne v11, v1, :cond_8

    const/4 v1, 0x0

    const/4 v11, 0x0

    :goto_1
    const/16 v16, 0x0

    goto :goto_2

    :cond_8
    const/4 v1, 0x0

    goto :goto_1

    :cond_9
    :goto_2
    if-eqz v11, :cond_e

    .line 25
    const-string v15, "\\"

    .line 26
    iget-object v1, v11, LXb/e$a;->b:Ljava/util/HashMap;

    invoke-virtual {v1, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LXb/f;

    if-eqz v1, :cond_a

    .line 27
    iget-wide v2, v1, LXb/f;->j:J

    cmp-long v4, v9, v2

    if-lez v4, :cond_a

    .line 28
    iget-object v1, v11, LXb/e$a;->b:Ljava/util/HashMap;

    invoke-virtual {v1, v15}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x0

    :cond_a
    if-nez v1, :cond_e

    if-nez v16, :cond_c

    .line 29
    invoke-virtual {v7, v14, v8}, LXb/e;->a(Ljava/lang/String;LXb/v;)LXb/s0;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v1, :cond_b

    .line 30
    monitor-exit p0

    :goto_3
    const/4 v0, 0x0

    return-object v0

    :cond_b
    move-object v2, v1

    goto :goto_4

    :cond_c
    move-object/from16 v2, v16

    :goto_4
    move-object/from16 v1, p0

    move-object v3, v14

    move-object v4, v6

    move-object/from16 v5, p3

    move-object/from16 v16, v6

    move-object/from16 v6, p4

    .line 31
    :try_start_2
    invoke-virtual/range {v1 .. v6}, LXb/e;->b(LXb/s0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LXb/v;)LXb/f;

    move-result-object v1

    if-eqz v1, :cond_d

    .line 32
    iget v2, v1, LXb/f;->c:I

    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v3

    add-int/lit8 v3, v3, 0x2

    invoke-virtual/range {v16 .. v16}, Ljava/lang/String;->length()I

    move-result v4

    add-int/2addr v3, v4

    sub-int/2addr v2, v3

    iput v2, v1, LXb/f;->c:I

    .line 33
    iput-object v15, v1, LXb/f;->g:Ljava/lang/String;

    .line 34
    iget-object v2, v11, LXb/e$a;->b:Ljava/util/HashMap;

    invoke-virtual {v2, v15, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_d
    :goto_5
    move-object/from16 v2, v16

    goto :goto_7

    :cond_e
    move-object/from16 v16, v6

    goto :goto_5

    :cond_f
    :goto_6
    const/4 v1, 0x0

    goto :goto_7

    :cond_10
    move-object/from16 v14, p1

    goto :goto_6

    :goto_7
    if-nez v1, :cond_16

    if-eqz v0, :cond_16

    .line 35
    iget-object v3, v7, LXb/e;->b:LXb/e$a;

    if-eqz v3, :cond_11

    iget-wide v3, v3, LXb/e$a;->a:J

    cmp-long v5, v9, v3

    if-lez v5, :cond_11

    const/4 v3, 0x0

    .line 36
    iput-object v3, v7, LXb/e;->b:LXb/e$a;

    .line 37
    :cond_11
    iget-object v3, v7, LXb/e;->b:LXb/e$a;

    if-nez v3, :cond_12

    .line 38
    new-instance v3, LXb/e$a;

    invoke-direct {v3, v12, v13}, LXb/e$a;-><init>(J)V

    iput-object v3, v7, LXb/e;->b:LXb/e$a;

    .line 39
    :cond_12
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "\\"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "\\"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 40
    const-string v3, "\\"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_13

    .line 41
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 42
    :cond_13
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    .line 43
    iget-object v2, v7, LXb/e;->b:LXb/e$a;

    iget-object v2, v2, LXb/e$a;->b:Ljava/util/HashMap;

    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    .line 44
    :cond_14
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_16

    .line 45
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 46
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    .line 47
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v5

    if-ne v4, v5, :cond_15

    .line 48
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_14

    goto :goto_9

    .line 49
    :cond_15
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v5

    if-ge v4, v5, :cond_14

    const/4 v5, 0x0

    .line 50
    invoke-virtual {v3, v5, v0, v5, v4}, Ljava/lang/String;->regionMatches(ILjava/lang/String;II)Z

    move-result v5

    if-eqz v5, :cond_14

    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const/16 v5, 0x5c

    if-ne v4, v5, :cond_14

    .line 51
    :goto_9
    iget-object v1, v7, LXb/e;->b:LXb/e$a;

    iget-object v1, v1, LXb/e$a;->b:Ljava/util/HashMap;

    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LXb/f;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_8

    .line 52
    :cond_16
    monitor-exit p0

    return-object v1

    .line 53
    :cond_17
    :goto_a
    monitor-exit p0

    goto/16 :goto_3

    :goto_b
    monitor-exit p0

    throw v0
.end method
