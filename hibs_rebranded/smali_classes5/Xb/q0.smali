.class public final LXb/q0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final l:Ljava/lang/String;

.field public static final m:I

.field public static final n:Ljava/lang/String;

.field public static final o:Ljava/lang/String;

.field public static final p:I

.field public static q:[LVb/g;

.field public static r:J

.field public static s:I


# instance fields
.field public a:I

.field public b:I

.field public c:Ljava/util/Vector;

.field public d:LPb/b;

.field public e:I

.field public f:I

.field public g:Ljava/net/InetAddress;

.field public h:LXb/s0;

.field public i:LXb/v;

.field public j:J

.field public k:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "jcifs.smb.client.logonShare"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, LPb/a;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, LXb/q0;->l:Ljava/lang/String;

    .line 9
    .line 10
    const-string v0, "jcifs.netbios.lookupRespLimit"

    .line 11
    .line 12
    const/4 v2, 0x3

    .line 13
    invoke-static {v0, v2}, LPb/a;->f(Ljava/lang/String;I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sput v0, LXb/q0;->m:I

    .line 18
    .line 19
    const-string v0, "jcifs.smb.client.domain"

    .line 20
    .line 21
    invoke-static {v0, v1}, LPb/a;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, LXb/q0;->n:Ljava/lang/String;

    .line 26
    .line 27
    const-string v0, "jcifs.smb.client.username"

    .line 28
    .line 29
    invoke-static {v0, v1}, LPb/a;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, LXb/q0;->o:Ljava/lang/String;

    .line 34
    .line 35
    const-string v0, "jcifs.netbios.cachePolicy"

    .line 36
    .line 37
    const/16 v2, 0x258

    .line 38
    .line 39
    invoke-static {v0, v2}, LPb/a;->f(Ljava/lang/String;I)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    mul-int/lit8 v0, v0, 0x3c

    .line 44
    .line 45
    sput v0, LXb/q0;->p:I

    .line 46
    .line 47
    sput-object v1, LXb/q0;->q:[LVb/g;

    .line 48
    .line 49
    return-void
.end method

.method public constructor <init>(LPb/b;ILjava/net/InetAddress;ILXb/v;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LXb/q0;->h:LXb/s0;

    .line 6
    .line 7
    iput-object v0, p0, LXb/q0;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p1, p0, LXb/q0;->d:LPb/b;

    .line 10
    .line 11
    iput p2, p0, LXb/q0;->e:I

    .line 12
    .line 13
    iput-object p3, p0, LXb/q0;->g:Ljava/net/InetAddress;

    .line 14
    .line 15
    iput p4, p0, LXb/q0;->f:I

    .line 16
    .line 17
    iput-object p5, p0, LXb/q0;->i:LXb/v;

    .line 18
    .line 19
    new-instance p1, Ljava/util/Vector;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/util/Vector;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LXb/q0;->c:Ljava/util/Vector;

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    iput p1, p0, LXb/q0;->a:I

    .line 28
    .line 29
    return-void
.end method

.method public static a(LPb/b;)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, LXb/q0;->b(LPb/b;I)[B

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static b(LPb/b;I)[B
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, LXb/s0;->u(LPb/b;I)LXb/s0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LXb/s0;->o()V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LXb/s0;->v:LXb/s0$a;

    .line 9
    .line 10
    iget-object p0, p0, LXb/s0$a;->r:[B

    .line 11
    .line 12
    return-object p0
.end method

.method public static c()LXb/t;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    sget-object v0, LXb/q0;->n:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    const/4 v3, 0x1

    .line 11
    :goto_0
    sget-wide v4, LXb/q0;->r:J

    .line 12
    .line 13
    const-wide/32 v6, 0xdbba0

    .line 14
    .line 15
    .line 16
    const/4 v8, 0x2

    .line 17
    const/4 v9, 0x0

    .line 18
    cmp-long v10, v4, v1

    .line 19
    .line 20
    if-gez v10, :cond_1

    .line 21
    .line 22
    sget-object v4, LXb/q0;->n:Ljava/lang/String;

    .line 23
    .line 24
    const/16 v5, 0x1c

    .line 25
    .line 26
    invoke-static {v4, v5, v9, v9}, LVb/g;->m(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)[LVb/g;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    sget v5, LXb/q0;->p:I

    .line 31
    .line 32
    int-to-long v10, v5

    .line 33
    const-wide/16 v12, 0x3e8

    .line 34
    .line 35
    mul-long v10, v10, v12

    .line 36
    .line 37
    add-long/2addr v10, v1

    .line 38
    sput-wide v10, LXb/q0;->r:J

    .line 39
    .line 40
    if-eqz v4, :cond_0

    .line 41
    .line 42
    array-length v5, v4

    .line 43
    if-lez v5, :cond_0

    .line 44
    .line 45
    sput-object v4, LXb/q0;->q:[LVb/g;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :catchall_0
    move-exception v1

    .line 49
    goto/16 :goto_3

    .line 50
    .line 51
    :cond_0
    add-long v4, v1, v6

    .line 52
    .line 53
    sput-wide v4, LXb/q0;->r:J

    .line 54
    .line 55
    sget-object v4, LXb/s0;->L:LYb/f;

    .line 56
    .line 57
    sget v4, LYb/f;->b:I

    .line 58
    .line 59
    if-lt v4, v8, :cond_1

    .line 60
    .line 61
    sget-object v4, LXb/s0;->L:LYb/f;

    .line 62
    .line 63
    const-string v5, "Failed to retrieve DC list from WINS"

    .line 64
    .line 65
    invoke-virtual {v4, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    :goto_1
    sget-object v4, LXb/q0;->q:[LVb/g;

    .line 69
    .line 70
    array-length v4, v4

    .line 71
    sget v5, LXb/q0;->m:I

    .line 72
    .line 73
    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    const/4 v5, 0x0

    .line 78
    :goto_2
    if-ge v5, v4, :cond_4

    .line 79
    .line 80
    sget v10, LXb/q0;->s:I

    .line 81
    .line 82
    add-int/lit8 v11, v10, 0x1

    .line 83
    .line 84
    sput v11, LXb/q0;->s:I

    .line 85
    .line 86
    rem-int/2addr v10, v4

    .line 87
    sget-object v11, LXb/q0;->q:[LVb/g;

    .line 88
    .line 89
    aget-object v11, v11, v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    .line 91
    if-eqz v11, :cond_3

    .line 92
    .line 93
    :try_start_1
    invoke-static {v11}, LXb/q0;->e(LVb/g;)LXb/t;

    .line 94
    .line 95
    .line 96
    move-result-object v1
    :try_end_1
    .catch LXb/i0; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 97
    :try_start_2
    monitor-exit v0

    .line 98
    return-object v1

    .line 99
    :catch_0
    move-exception v11

    .line 100
    sget-object v12, LXb/s0;->L:LYb/f;

    .line 101
    .line 102
    sget v12, LYb/f;->b:I

    .line 103
    .line 104
    if-lt v12, v8, :cond_2

    .line 105
    .line 106
    sget-object v12, LXb/s0;->L:LYb/f;

    .line 107
    .line 108
    new-instance v13, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v14, "Failed validate DC: "

    .line 114
    .line 115
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    sget-object v14, LXb/q0;->q:[LVb/g;

    .line 119
    .line 120
    aget-object v14, v14, v10

    .line 121
    .line 122
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v13

    .line 129
    invoke-virtual {v12, v13}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    sget-object v12, LXb/s0;->L:LYb/f;

    .line 133
    .line 134
    sget v12, LYb/f;->b:I

    .line 135
    .line 136
    if-le v12, v8, :cond_2

    .line 137
    .line 138
    sget-object v12, LXb/s0;->L:LYb/f;

    .line 139
    .line 140
    invoke-virtual {v11, v12}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 141
    .line 142
    .line 143
    :cond_2
    sget-object v11, LXb/q0;->q:[LVb/g;

    .line 144
    .line 145
    aput-object v9, v11, v10

    .line 146
    .line 147
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_4
    const-wide/16 v4, 0x0

    .line 151
    .line 152
    sput-wide v4, LXb/q0;->r:J

    .line 153
    .line 154
    add-int/lit8 v4, v3, -0x1

    .line 155
    .line 156
    if-lez v3, :cond_5

    .line 157
    .line 158
    move v3, v4

    .line 159
    goto/16 :goto_0

    .line 160
    .line 161
    :cond_5
    add-long/2addr v1, v6

    .line 162
    sput-wide v1, LXb/q0;->r:J

    .line 163
    .line 164
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 165
    new-instance v0, Ljava/net/UnknownHostException;

    .line 166
    .line 167
    new-instance v1, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 170
    .line 171
    .line 172
    const-string v2, "Failed to negotiate with a suitable domain controller for "

    .line 173
    .line 174
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    sget-object v2, LXb/q0;->n:Ljava/lang/String;

    .line 178
    .line 179
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-direct {v0, v1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    throw v0

    .line 190
    :goto_3
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 191
    throw v1

    .line 192
    :cond_6
    new-instance v0, LXb/i0;

    .line 193
    .line 194
    const-string v1, "A domain was not specified"

    .line 195
    .line 196
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    throw v0
.end method

.method public static e(LVb/g;)LXb/t;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    new-instance v0, LPb/b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LPb/b;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    invoke-static {v0, p0}, LXb/s0;->u(LPb/b;I)LXb/s0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sget-object v1, LXb/q0;->o:Ljava/lang/String;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, LXb/s0;->o()V

    .line 16
    .line 17
    .line 18
    sget-object v1, LXb/s0;->L:LYb/f;

    .line 19
    .line 20
    sget v1, LYb/f;->b:I

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    if-lt v1, v2, :cond_1

    .line 24
    .line 25
    sget-object v1, LXb/s0;->L:LYb/f;

    .line 26
    .line 27
    const-string v2, "Default credentials (jcifs.smb.client.username/password) not specified. SMB signing may not work propertly.  Skipping DC interrogation."

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget-object v1, LXb/v;->t:LXb/v;

    .line 34
    .line 35
    invoke-virtual {p0, v1}, LXb/s0;->t(LXb/v;)LXb/q0;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sget-object v2, LXb/q0;->l:Ljava/lang/String;

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-virtual {v1, v2, v3}, LXb/q0;->d(Ljava/lang/String;Ljava/lang/String;)LXb/t0;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1, v3, v3}, LXb/t0;->c(LXb/y;LXb/y;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    :goto_0
    new-instance v1, LXb/t;

    .line 50
    .line 51
    iget-object p0, p0, LXb/s0;->v:LXb/s0$a;

    .line 52
    .line 53
    iget-object p0, p0, LXb/s0$a;->r:[B

    .line 54
    .line 55
    invoke-direct {v1, p0, v0}, LXb/t;-><init>([BLPb/b;)V

    .line 56
    .line 57
    .line 58
    return-object v1
.end method

.method public static g(LPb/b;ILXb/v;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, LXb/s0;->u(LPb/b;I)LXb/s0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p2}, LXb/s0;->t(LXb/v;)LXb/q0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, LXb/q0;->l:Ljava/lang/String;

    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    invoke-virtual {p0, p1, p2}, LXb/q0;->d(Ljava/lang/String;Ljava/lang/String;)LXb/t0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p2, p2}, LXb/t0;->c(LXb/y;LXb/y;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p1, LXb/v0;

    .line 23
    .line 24
    const-string p2, "*"

    .line 25
    .line 26
    const/16 v0, 0x10

    .line 27
    .line 28
    const-string v1, "\\"

    .line 29
    .line 30
    invoke-direct {p1, v1, p2, v0}, LXb/v0;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    new-instance p2, LXb/w0;

    .line 34
    .line 35
    invoke-direct {p2}, LXb/w0;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p1, p2}, LXb/t0;->b(LXb/y;LXb/y;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void
.end method

.method public static h(LPb/b;LXb/v;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0, p1}, LXb/q0;->g(LPb/b;ILXb/v;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public declared-synchronized d(Ljava/lang/String;Ljava/lang/String;)LXb/t0;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    :try_start_0
    const-string p1, "IPC$"

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catchall_0
    move-exception p1

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    :goto_0
    iget-object v0, p0, LXb/q0;->c:Ljava/util/Vector;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/Vector;->elements()Ljava/util/Enumeration;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_1
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, LXb/t0;

    .line 26
    .line 27
    invoke-virtual {v1, p1, p2}, LXb/t0;->a(Ljava/lang/String;Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    monitor-exit p0

    .line 34
    return-object v1

    .line 35
    :cond_2
    :try_start_1
    new-instance v0, LXb/t0;

    .line 36
    .line 37
    invoke-direct {v0, p0, p1, p2}, LXb/t0;-><init>(LXb/q0;Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, LXb/q0;->c:Ljava/util/Vector;

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    .line 44
    .line 45
    monitor-exit p0

    .line 46
    return-object v0

    .line 47
    :goto_1
    monitor-exit p0

    .line 48
    throw p1
.end method

.method public f(Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, LXb/q0;->l()LXb/s0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget v1, p0, LXb/q0;->a:I

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    if-eq v1, v2, :cond_0

    .line 10
    .line 11
    monitor-exit v0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v1, 0x3

    .line 16
    iput v1, p0, LXb/q0;->a:I

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iput-object v1, p0, LXb/q0;->k:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v2, p0, LXb/q0;->c:Ljava/util/Vector;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/util/Vector;->elements()Ljava/util/Enumeration;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    :goto_0
    invoke-interface {v2}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    invoke-interface {v2}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, LXb/t0;

    .line 38
    .line 39
    invoke-virtual {v3, p1}, LXb/t0;->d(Z)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v2, 0x0

    .line 44
    if-nez p1, :cond_2

    .line 45
    .line 46
    iget-object p1, p0, LXb/q0;->h:LXb/s0;

    .line 47
    .line 48
    iget-object p1, p1, LXb/s0;->v:LXb/s0$a;

    .line 49
    .line 50
    iget p1, p1, LXb/s0$a;->i:I

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    new-instance p1, LXb/H;

    .line 55
    .line 56
    invoke-direct {p1, v1}, LXb/H;-><init>(LXb/y;)V

    .line 57
    .line 58
    .line 59
    iget v3, p0, LXb/q0;->b:I

    .line 60
    .line 61
    iput v3, p1, LXb/y;->l:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    :try_start_1
    iget-object v3, p0, LXb/q0;->h:LXb/s0;

    .line 64
    .line 65
    invoke-virtual {v3, p1, v1}, LXb/s0;->A(LXb/y;LXb/y;)V
    :try_end_1
    .catch LXb/i0; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    .line 67
    .line 68
    :catch_0
    :try_start_2
    iput v2, p0, LXb/q0;->b:I

    .line 69
    .line 70
    :cond_2
    iput v2, p0, LXb/q0;->a:I

    .line 71
    .line 72
    iget-object p1, p0, LXb/q0;->h:LXb/s0;

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    .line 75
    .line 76
    .line 77
    monitor-exit v0

    .line 78
    return-void

    .line 79
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    throw p1
.end method

.method public i(LXb/v;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LXb/q0;->i:LXb/v;

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LXb/v;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 15
    :goto_1
    return p1
.end method

.method public j(LXb/y;LXb/y;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/q0;->l()LXb/s0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    monitor-enter v0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :try_start_0
    iput-boolean v1, p2, LXb/y;->q:Z

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 15
    .line 16
    .line 17
    move-result-wide v1

    .line 18
    sget v3, LXb/h0;->n6:I

    .line 19
    .line 20
    int-to-long v3, v3

    .line 21
    add-long/2addr v1, v3

    .line 22
    iput-wide v1, p0, LXb/q0;->j:J

    .line 23
    .line 24
    invoke-virtual {p0, p1, p2}, LXb/q0;->k(LXb/y;LXb/y;)V

    .line 25
    .line 26
    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    iget-boolean v1, p2, LXb/y;->q:Z

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    monitor-exit v0

    .line 34
    return-void

    .line 35
    :cond_1
    instance-of v1, p1, LXb/a0;

    .line 36
    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    move-object v1, p1

    .line 40
    check-cast v1, LXb/a0;

    .line 41
    .line 42
    iget-object v2, p0, LXb/q0;->k:Ljava/lang/String;

    .line 43
    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    iget-object v2, v1, LXb/a0;->h3:Ljava/lang/String;

    .line 47
    .line 48
    const-string v3, "\\IPC$"

    .line 49
    .line 50
    invoke-virtual {v2, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_2

    .line 55
    .line 56
    new-instance v2, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    const-string v3, "\\\\"

    .line 62
    .line 63
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    iget-object v3, p0, LXb/q0;->k:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v3, "\\IPC$"

    .line 72
    .line 73
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    iput-object v2, v1, LXb/a0;->h3:Ljava/lang/String;

    .line 81
    .line 82
    :cond_2
    iget v1, p0, LXb/q0;->b:I

    .line 83
    .line 84
    iput v1, p1, LXb/y;->l:I

    .line 85
    .line 86
    iget-object v1, p0, LXb/q0;->i:LXb/v;

    .line 87
    .line 88
    iput-object v1, p1, LXb/y;->v:LXb/v;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    .line 90
    :try_start_1
    iget-object v1, p0, LXb/q0;->h:LXb/s0;

    .line 91
    .line 92
    invoke-virtual {v1, p1, p2}, LXb/s0;->A(LXb/y;LXb/y;)V
    :try_end_1
    .catch LXb/i0; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 93
    .line 94
    .line 95
    :try_start_2
    monitor-exit v0

    .line 96
    return-void

    .line 97
    :catch_0
    move-exception p2

    .line 98
    instance-of v1, p1, LXb/a0;

    .line 99
    .line 100
    if-eqz v1, :cond_3

    .line 101
    .line 102
    const/4 v1, 0x1

    .line 103
    invoke-virtual {p0, v1}, LXb/q0;->f(Z)V

    .line 104
    .line 105
    .line 106
    :cond_3
    const/4 v1, 0x0

    .line 107
    iput-object v1, p1, LXb/y;->x:LXb/z;

    .line 108
    .line 109
    throw p2

    .line 110
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 111
    throw p1
.end method

.method public k(LXb/y;LXb/y;)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p0}, LXb/q0;->l()LXb/s0;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    monitor-enter v2

    .line 8
    const/4 v3, 0x0

    .line 9
    :try_start_0
    new-array v0, v3, [B

    .line 10
    .line 11
    :goto_0
    iget v4, v1, LXb/q0;->a:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    const/4 v5, 0x2

    .line 14
    if-eqz v4, :cond_2

    .line 15
    .line 16
    if-eq v4, v5, :cond_1

    .line 17
    .line 18
    const/4 v5, 0x3

    .line 19
    if-ne v4, v5, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :try_start_1
    iget-object v4, v1, LXb/q0;->h:LXb/s0;

    .line 23
    .line 24
    invoke-virtual {v4}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    goto/16 :goto_11

    .line 30
    .line 31
    :catch_0
    move-exception v0

    .line 32
    :try_start_2
    new-instance v3, LXb/i0;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-direct {v3, v4, v0}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    throw v3

    .line 42
    :cond_1
    :goto_1
    monitor-exit v2

    .line 43
    return-void

    .line 44
    :cond_2
    const/4 v4, 0x1

    .line 45
    iput v4, v1, LXb/q0;->a:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 46
    .line 47
    :try_start_3
    iget-object v6, v1, LXb/q0;->h:LXb/s0;

    .line 48
    .line 49
    invoke-virtual {v6}, LXb/s0;->o()V

    .line 50
    .line 51
    .line 52
    sget-object v6, LXb/s0;->L:LYb/f;

    .line 53
    .line 54
    sget v6, LYb/f;->b:I
    :try_end_3
    .catch LXb/i0; {:try_start_3 .. :try_end_3} :catch_7
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 55
    .line 56
    const/4 v7, 0x4

    .line 57
    if-lt v6, v7, :cond_3

    .line 58
    .line 59
    :try_start_4
    sget-object v6, LXb/s0;->L:LYb/f;

    .line 60
    .line 61
    new-instance v8, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v9, "sessionSetup: accountName="

    .line 67
    .line 68
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget-object v9, v1, LXb/q0;->i:LXb/v;

    .line 72
    .line 73
    iget-object v9, v9, LXb/v;->b:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v9, ",primaryDomain="

    .line 79
    .line 80
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    iget-object v9, v1, LXb/q0;->i:LXb/v;

    .line 84
    .line 85
    iget-object v9, v9, LXb/v;->a:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    invoke-virtual {v6, v8}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_4
    .catch LXb/i0; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :catchall_1
    move-exception v0

    .line 99
    goto/16 :goto_10

    .line 100
    .line 101
    :catch_1
    move-exception v0

    .line 102
    goto/16 :goto_f

    .line 103
    .line 104
    :cond_3
    :goto_2
    :try_start_5
    iput v3, v1, LXb/q0;->b:I
    :try_end_5
    .catch LXb/i0; {:try_start_5 .. :try_end_5} :catch_7
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 105
    .line 106
    const/16 v6, 0xa

    .line 107
    .line 108
    const/4 v8, 0x0

    .line 109
    move-object v9, v0

    .line 110
    move-object v0, v8

    .line 111
    move-object v11, v0

    .line 112
    const/16 v10, 0xa

    .line 113
    .line 114
    :goto_3
    const v12, -0x3fffff93    # -2.000026f

    .line 115
    .line 116
    .line 117
    const/16 v13, 0x14

    .line 118
    .line 119
    if-eq v10, v6, :cond_f

    .line 120
    .line 121
    if-ne v10, v13, :cond_e

    .line 122
    .line 123
    if-nez v11, :cond_5

    .line 124
    .line 125
    :try_start_6
    iget-object v11, v1, LXb/q0;->h:LXb/s0;

    .line 126
    .line 127
    iget v11, v11, LXb/s0;->w:I

    .line 128
    .line 129
    and-int/2addr v11, v7

    .line 130
    if-eqz v11, :cond_4

    .line 131
    .line 132
    const/4 v11, 0x1

    .line 133
    goto :goto_4

    .line 134
    :cond_4
    const/4 v11, 0x0

    .line 135
    :goto_4
    new-instance v13, LXb/u;

    .line 136
    .line 137
    iget-object v14, v1, LXb/q0;->i:LXb/v;

    .line 138
    .line 139
    invoke-direct {v13, v14, v11}, LXb/u;-><init>(LXb/v;Z)V

    .line 140
    .line 141
    .line 142
    move-object v11, v13

    .line 143
    :cond_5
    sget-object v13, LXb/s0;->L:LYb/f;

    .line 144
    .line 145
    sget v13, LYb/f;->b:I

    .line 146
    .line 147
    if-lt v13, v7, :cond_6

    .line 148
    .line 149
    sget-object v13, LXb/s0;->L:LYb/f;

    .line 150
    .line 151
    invoke-virtual {v13, v11}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    :cond_6
    invoke-virtual {v11}, LXb/u;->f()Z

    .line 155
    .line 156
    .line 157
    move-result v13

    .line 158
    if-eqz v13, :cond_7

    .line 159
    .line 160
    invoke-virtual {v11}, LXb/u;->a()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v10

    .line 164
    iput-object v10, v1, LXb/q0;->k:Ljava/lang/String;

    .line 165
    .line 166
    iput v5, v1, LXb/q0;->a:I
    :try_end_6
    .catch LXb/i0; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 167
    .line 168
    move-object/from16 v14, p1

    .line 169
    .line 170
    move-object/from16 v15, p2

    .line 171
    .line 172
    :goto_5
    const/4 v10, 0x0

    .line 173
    goto/16 :goto_d

    .line 174
    .line 175
    :cond_7
    :try_start_7
    array-length v13, v9

    .line 176
    invoke-virtual {v11, v9, v3, v13}, LXb/u;->e([BII)[B

    .line 177
    .line 178
    .line 179
    move-result-object v9
    :try_end_7
    .catch LXb/i0; {:try_start_7 .. :try_end_7} :catch_5
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 180
    if-eqz v9, :cond_c

    .line 181
    .line 182
    :try_start_8
    new-instance v13, LXb/W;

    .line 183
    .line 184
    invoke-direct {v13, v1, v8, v9}, LXb/W;-><init>(LXb/q0;LXb/y;Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    new-instance v9, LXb/X;

    .line 188
    .line 189
    invoke-direct {v9, v8}, LXb/X;-><init>(LXb/y;)V

    .line 190
    .line 191
    .line 192
    iget-object v14, v1, LXb/q0;->h:LXb/s0;

    .line 193
    .line 194
    iget-object v15, v1, LXb/q0;->i:LXb/v;

    .line 195
    .line 196
    invoke-virtual {v14, v15}, LXb/s0;->x(LXb/v;)Z

    .line 197
    .line 198
    .line 199
    move-result v14

    .line 200
    if-eqz v14, :cond_8

    .line 201
    .line 202
    invoke-virtual {v11}, LXb/u;->d()[B

    .line 203
    .line 204
    .line 205
    move-result-object v14

    .line 206
    if-eqz v14, :cond_8

    .line 207
    .line 208
    new-instance v15, LXb/z;

    .line 209
    .line 210
    invoke-direct {v15, v14, v4}, LXb/z;-><init>([BZ)V

    .line 211
    .line 212
    .line 213
    iput-object v15, v13, LXb/y;->x:LXb/z;

    .line 214
    .line 215
    :cond_8
    iget v14, v1, LXb/q0;->b:I

    .line 216
    .line 217
    iput v14, v13, LXb/y;->l:I

    .line 218
    .line 219
    iput v3, v1, LXb/q0;->b:I
    :try_end_8
    .catch LXb/i0; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 220
    .line 221
    :try_start_9
    iget-object v14, v1, LXb/q0;->h:LXb/s0;

    .line 222
    .line 223
    invoke-virtual {v14, v13, v9}, LXb/s0;->A(LXb/y;LXb/y;)V
    :try_end_9
    .catch LXb/A; {:try_start_9 .. :try_end_9} :catch_3
    .catch LXb/i0; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 224
    .line 225
    .line 226
    goto :goto_7

    .line 227
    :catch_2
    move-exception v0

    .line 228
    goto :goto_6

    .line 229
    :catch_3
    move-exception v0

    .line 230
    goto :goto_9

    .line 231
    :goto_6
    :try_start_a
    iget-object v14, v1, LXb/q0;->h:LXb/s0;

    .line 232
    .line 233
    invoke-virtual {v14, v4}, LZb/c;->b(Z)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_4
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 234
    .line 235
    .line 236
    :catch_4
    :goto_7
    :try_start_b
    iget-boolean v14, v9, LXb/X;->I2:Z

    .line 237
    .line 238
    if-eqz v14, :cond_a

    .line 239
    .line 240
    const-string v14, "GUEST"

    .line 241
    .line 242
    iget-object v15, v1, LXb/q0;->i:LXb/v;

    .line 243
    .line 244
    iget-object v15, v15, LXb/v;->b:Ljava/lang/String;

    .line 245
    .line 246
    invoke-virtual {v14, v15}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 247
    .line 248
    .line 249
    move-result v14

    .line 250
    if-eqz v14, :cond_9

    .line 251
    .line 252
    goto :goto_8

    .line 253
    :cond_9
    new-instance v0, LXb/A;

    .line 254
    .line 255
    invoke-direct {v0, v12}, LXb/A;-><init>(I)V

    .line 256
    .line 257
    .line 258
    throw v0

    .line 259
    :cond_a
    :goto_8
    if-nez v0, :cond_d

    .line 260
    .line 261
    iget v12, v9, LXb/y;->l:I

    .line 262
    .line 263
    iput v12, v1, LXb/q0;->b:I

    .line 264
    .line 265
    iget-object v12, v13, LXb/y;->x:LXb/z;

    .line 266
    .line 267
    if-eqz v12, :cond_b

    .line 268
    .line 269
    iget-object v13, v1, LXb/q0;->h:LXb/s0;

    .line 270
    .line 271
    iput-object v12, v13, LXb/s0;->t:LXb/z;

    .line 272
    .line 273
    :cond_b
    iget-object v9, v9, LXb/X;->V2:[B

    .line 274
    .line 275
    :cond_c
    move-object/from16 v14, p1

    .line 276
    .line 277
    move-object/from16 v15, p2

    .line 278
    .line 279
    goto/16 :goto_d

    .line 280
    .line 281
    :cond_d
    throw v0

    .line 282
    :goto_9
    throw v0
    :try_end_b
    .catch LXb/i0; {:try_start_b .. :try_end_b} :catch_1
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 283
    :catch_5
    move-exception v0

    .line 284
    :try_start_c
    iget-object v5, v1, LXb/q0;->h:LXb/s0;

    .line 285
    .line 286
    invoke-virtual {v5, v4}, LZb/c;->b(Z)V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_6
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 287
    .line 288
    .line 289
    :catch_6
    :try_start_d
    iput v3, v1, LXb/q0;->b:I

    .line 290
    .line 291
    throw v0

    .line 292
    :cond_e
    new-instance v0, LXb/i0;

    .line 293
    .line 294
    new-instance v5, Ljava/lang/StringBuilder;

    .line 295
    .line 296
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 297
    .line 298
    .line 299
    const-string v6, "Unexpected session setup state: "

    .line 300
    .line 301
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 302
    .line 303
    .line 304
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v5

    .line 311
    invoke-direct {v0, v5}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    throw v0
    :try_end_d
    .catch LXb/i0; {:try_start_d .. :try_end_d} :catch_1
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    .line 315
    :cond_f
    :try_start_e
    iget-object v10, v1, LXb/q0;->i:LXb/v;

    .line 316
    .line 317
    sget-object v14, LXb/v;->q:LXb/v;
    :try_end_e
    .catch LXb/i0; {:try_start_e .. :try_end_e} :catch_7
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 318
    .line 319
    if-eq v10, v14, :cond_10

    .line 320
    .line 321
    :try_start_f
    iget-object v10, v1, LXb/q0;->h:LXb/s0;

    .line 322
    .line 323
    const/high16 v14, -0x80000000

    .line 324
    .line 325
    invoke-virtual {v10, v14}, LXb/s0;->w(I)Z

    .line 326
    .line 327
    .line 328
    move-result v10
    :try_end_f
    .catch LXb/i0; {:try_start_f .. :try_end_f} :catch_1
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    .line 329
    if-eqz v10, :cond_10

    .line 330
    .line 331
    move-object/from16 v14, p1

    .line 332
    .line 333
    move-object/from16 v15, p2

    .line 334
    .line 335
    const/16 v10, 0x14

    .line 336
    .line 337
    goto/16 :goto_d

    .line 338
    .line 339
    :cond_10
    :try_start_10
    new-instance v10, LXb/W;

    .line 340
    .line 341
    iget-object v13, v1, LXb/q0;->i:LXb/v;

    .line 342
    .line 343
    move-object/from16 v14, p1

    .line 344
    .line 345
    invoke-direct {v10, v1, v14, v13}, LXb/W;-><init>(LXb/q0;LXb/y;Ljava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    new-instance v13, LXb/X;

    .line 349
    .line 350
    move-object/from16 v15, p2

    .line 351
    .line 352
    invoke-direct {v13, v15}, LXb/X;-><init>(LXb/y;)V

    .line 353
    .line 354
    .line 355
    iget-object v6, v1, LXb/q0;->h:LXb/s0;

    .line 356
    .line 357
    iget-object v7, v1, LXb/q0;->i:LXb/v;

    .line 358
    .line 359
    invoke-virtual {v6, v7}, LXb/s0;->x(LXb/v;)Z

    .line 360
    .line 361
    .line 362
    move-result v6

    .line 363
    if-eqz v6, :cond_12

    .line 364
    .line 365
    iget-object v6, v1, LXb/q0;->i:LXb/v;

    .line 366
    .line 367
    iget-boolean v7, v6, LXb/v;->f:Z

    .line 368
    .line 369
    if-eqz v7, :cond_11

    .line 370
    .line 371
    sget-object v7, LXb/v;->o:Ljava/lang/String;

    .line 372
    .line 373
    const-string v4, ""

    .line 374
    .line 375
    if-eq v7, v4, :cond_11

    .line 376
    .line 377
    iget-object v4, v1, LXb/q0;->h:LXb/s0;

    .line 378
    .line 379
    sget-object v6, LXb/v;->t:LXb/v;

    .line 380
    .line 381
    invoke-virtual {v4, v6}, LXb/s0;->t(LXb/v;)LXb/q0;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    sget-object v6, LXb/q0;->l:Ljava/lang/String;

    .line 386
    .line 387
    invoke-virtual {v4, v6, v8}, LXb/q0;->d(Ljava/lang/String;Ljava/lang/String;)LXb/t0;

    .line 388
    .line 389
    .line 390
    move-result-object v4

    .line 391
    invoke-virtual {v4, v8, v8}, LXb/t0;->c(LXb/y;LXb/y;)V

    .line 392
    .line 393
    .line 394
    goto :goto_a

    .line 395
    :catch_7
    move-exception v0

    .line 396
    const/4 v4, 0x1

    .line 397
    goto :goto_f

    .line 398
    :cond_11
    iget-object v4, v1, LXb/q0;->h:LXb/s0;

    .line 399
    .line 400
    iget-object v4, v4, LXb/s0;->v:LXb/s0$a;

    .line 401
    .line 402
    iget-object v4, v4, LXb/s0$a;->r:[B

    .line 403
    .line 404
    invoke-virtual {v6, v4}, LXb/v;->l([B)[B

    .line 405
    .line 406
    .line 407
    move-result-object v4

    .line 408
    new-instance v6, LXb/z;

    .line 409
    .line 410
    invoke-direct {v6, v4, v3}, LXb/z;-><init>([BZ)V

    .line 411
    .line 412
    .line 413
    iput-object v6, v10, LXb/y;->x:LXb/z;

    .line 414
    .line 415
    :cond_12
    :goto_a
    iget-object v4, v1, LXb/q0;->i:LXb/v;

    .line 416
    .line 417
    iput-object v4, v10, LXb/y;->v:LXb/v;
    :try_end_10
    .catch LXb/i0; {:try_start_10 .. :try_end_10} :catch_7
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    .line 418
    .line 419
    :try_start_11
    iget-object v4, v1, LXb/q0;->h:LXb/s0;

    .line 420
    .line 421
    invoke-virtual {v4, v10, v13}, LXb/s0;->A(LXb/y;LXb/y;)V
    :try_end_11
    .catch LXb/A; {:try_start_11 .. :try_end_11} :catch_9
    .catch LXb/i0; {:try_start_11 .. :try_end_11} :catch_8
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    .line 422
    .line 423
    .line 424
    goto :goto_b

    .line 425
    :catch_8
    move-exception v0

    .line 426
    goto :goto_b

    .line 427
    :catch_9
    move-exception v0

    .line 428
    goto :goto_e

    .line 429
    :goto_b
    :try_start_12
    iget-boolean v4, v13, LXb/X;->I2:Z

    .line 430
    .line 431
    if-eqz v4, :cond_14

    .line 432
    .line 433
    const-string v4, "GUEST"

    .line 434
    .line 435
    iget-object v6, v1, LXb/q0;->i:LXb/v;

    .line 436
    .line 437
    iget-object v6, v6, LXb/v;->b:Ljava/lang/String;

    .line 438
    .line 439
    invoke-virtual {v4, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 440
    .line 441
    .line 442
    move-result v4

    .line 443
    if-nez v4, :cond_14

    .line 444
    .line 445
    iget-object v4, v1, LXb/q0;->h:LXb/s0;

    .line 446
    .line 447
    iget-object v4, v4, LXb/s0;->v:LXb/s0$a;

    .line 448
    .line 449
    iget v4, v4, LXb/s0$a;->i:I

    .line 450
    .line 451
    if-eqz v4, :cond_14

    .line 452
    .line 453
    iget-object v4, v1, LXb/q0;->i:LXb/v;

    .line 454
    .line 455
    sget-object v6, LXb/v;->q:LXb/v;

    .line 456
    .line 457
    if-ne v4, v6, :cond_13

    .line 458
    .line 459
    goto :goto_c

    .line 460
    :cond_13
    new-instance v0, LXb/A;

    .line 461
    .line 462
    invoke-direct {v0, v12}, LXb/A;-><init>(I)V

    .line 463
    .line 464
    .line 465
    throw v0

    .line 466
    :cond_14
    :goto_c
    if-nez v0, :cond_17

    .line 467
    .line 468
    iget v4, v13, LXb/y;->l:I

    .line 469
    .line 470
    iput v4, v1, LXb/q0;->b:I

    .line 471
    .line 472
    iget-object v4, v10, LXb/y;->x:LXb/z;

    .line 473
    .line 474
    if-eqz v4, :cond_15

    .line 475
    .line 476
    iget-object v6, v1, LXb/q0;->h:LXb/s0;

    .line 477
    .line 478
    iput-object v4, v6, LXb/s0;->t:LXb/z;

    .line 479
    .line 480
    :cond_15
    iput v5, v1, LXb/q0;->a:I
    :try_end_12
    .catch LXb/i0; {:try_start_12 .. :try_end_12} :catch_7
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    .line 481
    .line 482
    goto/16 :goto_5

    .line 483
    .line 484
    :goto_d
    if-nez v10, :cond_16

    .line 485
    .line 486
    :try_start_13
    iget-object v0, v1, LXb/q0;->h:LXb/s0;

    .line 487
    .line 488
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 489
    .line 490
    .line 491
    monitor-exit v2
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_0

    .line 492
    return-void

    .line 493
    :cond_16
    const/4 v4, 0x1

    .line 494
    const/16 v6, 0xa

    .line 495
    .line 496
    const/4 v7, 0x4

    .line 497
    goto/16 :goto_3

    .line 498
    .line 499
    :cond_17
    :try_start_14
    throw v0

    .line 500
    :goto_e
    throw v0
    :try_end_14
    .catch LXb/i0; {:try_start_14 .. :try_end_14} :catch_7
    .catchall {:try_start_14 .. :try_end_14} :catchall_1

    .line 501
    :goto_f
    :try_start_15
    invoke-virtual {v1, v4}, LXb/q0;->f(Z)V

    .line 502
    .line 503
    .line 504
    iput v3, v1, LXb/q0;->a:I

    .line 505
    .line 506
    throw v0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_1

    .line 507
    :goto_10
    :try_start_16
    iget-object v3, v1, LXb/q0;->h:LXb/s0;

    .line 508
    .line 509
    invoke-virtual {v3}, Ljava/lang/Object;->notifyAll()V

    .line 510
    .line 511
    .line 512
    throw v0

    .line 513
    :goto_11
    monitor-exit v2
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_0

    .line 514
    throw v0
.end method

.method public declared-synchronized l()LXb/s0;
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LXb/q0;->h:LXb/s0;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, LXb/q0;->d:LPb/b;

    .line 7
    .line 8
    iget v1, p0, LXb/q0;->e:I

    .line 9
    .line 10
    iget-object v2, p0, LXb/q0;->g:Ljava/net/InetAddress;

    .line 11
    .line 12
    iget v3, p0, LXb/q0;->f:I

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-static {v0, v1, v2, v3, v4}, LXb/s0;->v(LPb/b;ILjava/net/InetAddress;ILjava/lang/String;)LXb/s0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, LXb/q0;->h:LXb/s0;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    iget-object v0, p0, LXb/q0;->h:LXb/s0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    monitor-exit p0

    .line 27
    return-object v0

    .line 28
    :goto_1
    monitor-exit p0

    .line 29
    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SmbSession[accountName="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LXb/q0;->i:LXb/v;

    .line 12
    .line 13
    iget-object v1, v1, LXb/v;->b:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, ",primaryDomain="

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, LXb/q0;->i:LXb/v;

    .line 24
    .line 25
    iget-object v1, v1, LXb/v;->a:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, ",uid="

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v1, p0, LXb/q0;->b:I

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, ",connectionState="

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget v1, p0, LXb/q0;->a:I

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v1, "]"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    return-object v0
.end method
