.class public Ljb/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/servlet/Filter;


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final l:Lorg/slf4j/Logger;

.field public static m:I


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:Ljava/lang/String;

.field public g:Ldb/d;

.field public h:[Ldb/b;

.field public i:J

.field public j:I

.field public k:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Ljb/c;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ljb/c;->l:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Ljb/c;->h:[Ldb/b;

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    iput v0, p0, Ljb/c;->j:I

    .line 9
    .line 10
    const-wide/32 v0, 0x8ca0

    .line 11
    .line 12
    .line 13
    iput-wide v0, p0, Ljb/c;->k:J

    .line 14
    .line 15
    return-void
.end method

.method public static d(Ldb/d;Ldb/b;)LLb/v;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    new-instance v6, LGb/n;

    .line 2
    .line 3
    invoke-direct {v6, p1}, LGb/n;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-interface {p0}, Ldb/d;->j()Ldb/J;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p0}, Ldb/d;->e()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-interface {p0}, Ldb/d;->b()Ldb/i;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p1}, Ldb/i;->r0()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    const/4 v5, 0x1

    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception p0

    .line 30
    goto :goto_5

    .line 31
    :catch_1
    move-exception p0

    .line 32
    goto :goto_6

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    :goto_0
    const/4 v3, 0x0

    .line 36
    const/4 v4, 0x0

    .line 37
    move-object v1, p0

    .line 38
    move-object v2, v6

    .line 39
    invoke-interface/range {v0 .. v5}, Ldb/J;->e(Ldb/d;Ldb/b;IZZ)Ldb/I;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const-class v0, LLb/i0;

    .line 44
    .line 45
    invoke-interface {p1, v0}, Ldb/I;->a(Ljava/lang/Class;)Ldb/I;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, LLb/i0;
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    :try_start_1
    invoke-interface {p0}, Ldb/d;->e()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_1

    .line 56
    .line 57
    invoke-interface {p1}, LLb/i0;->S2()Z

    .line 58
    .line 59
    .line 60
    sget-object p0, Ljb/c;->l:Lorg/slf4j/Logger;

    .line 61
    .line 62
    const-string v0, "Default credentials (jcifs.smb.client.username/password) not specified. SMB signing may not work propertly.  Skipping DC interrogation."

    .line 63
    .line 64
    invoke-interface {p0, v0}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :catchall_0
    move-exception p0

    .line 69
    goto :goto_3

    .line 70
    :cond_1
    invoke-interface {p0}, Ldb/d;->k()Ldb/d;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-interface {p1, p0}, LLb/i0;->F0(Ldb/d;)Ldb/H;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    const-class v0, LLb/g0;

    .line 79
    .line 80
    invoke-interface {p0, v0}, Ldb/H;->a(Ljava/lang/Class;)Ldb/H;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    check-cast p0, LLb/g0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    .line 86
    :try_start_2
    invoke-interface {p0}, LLb/g0;->M0()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 87
    .line 88
    .line 89
    :try_start_3
    invoke-interface {p0}, Ldb/H;->close()V

    .line 90
    .line 91
    .line 92
    :goto_1
    new-instance p0, LLb/v;

    .line 93
    .line 94
    invoke-interface {p1}, LLb/i0;->H0()[B

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-direct {p0, v0, v6}, LLb/v;-><init>([BLGb/n;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 99
    .line 100
    .line 101
    :try_start_4
    invoke-interface {p1}, Ldb/I;->close()V
    :try_end_4
    .catch LLb/O; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 102
    .line 103
    .line 104
    return-object p0

    .line 105
    :catchall_1
    move-exception v0

    .line 106
    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 107
    :catchall_2
    move-exception v1

    .line 108
    if-eqz p0, :cond_2

    .line 109
    .line 110
    :try_start_6
    invoke-interface {p0}, Ldb/H;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :catchall_3
    move-exception p0

    .line 115
    :try_start_7
    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 116
    .line 117
    .line 118
    :cond_2
    :goto_2
    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 119
    :goto_3
    :try_start_8
    throw p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 120
    :catchall_4
    move-exception v0

    .line 121
    if-eqz p1, :cond_3

    .line 122
    .line 123
    :try_start_9
    invoke-interface {p1}, Ldb/I;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 124
    .line 125
    .line 126
    goto :goto_4

    .line 127
    :catchall_5
    move-exception p1

    .line 128
    :try_start_a
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    :cond_3
    :goto_4
    throw v0
    :try_end_a
    .catch LLb/O; {:try_start_a .. :try_end_a} :catch_1
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_0

    .line 132
    :goto_5
    new-instance p1, LLb/O;

    .line 133
    .line 134
    const-string v0, "Connection failed"

    .line 135
    .line 136
    invoke-direct {p1, v0, p0}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 137
    .line 138
    .line 139
    throw p1

    .line 140
    :goto_6
    throw p0
.end method


# virtual methods
.method public final declared-synchronized a(Ljava/lang/String;)LLb/v;
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;,
            Ljavax/servlet/ServletException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    if-eqz p1, :cond_5

    .line 3
    .line 4
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    const/4 v2, 0x1

    .line 9
    :goto_0
    iget-wide v3, p0, Ljb/c;->i:J

    .line 10
    .line 11
    const-wide/32 v5, 0xdbba0

    .line 12
    .line 13
    .line 14
    const/4 v7, 0x0

    .line 15
    cmp-long v8, v3, v0

    .line 16
    .line 17
    if-gez v8, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Ljb/c;->c()Ldb/d;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-interface {v3}, Ldb/d;->g()Ldb/r;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/16 v4, 0x1c

    .line 28
    .line 29
    invoke-interface {v3, p1, v4, v7, v7}, Ldb/r;->e(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)[Ldb/s;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-wide v8, p0, Ljb/c;->k:J

    .line 34
    .line 35
    const-wide/16 v10, 0x3e8

    .line 36
    .line 37
    mul-long v8, v8, v10

    .line 38
    .line 39
    add-long/2addr v8, v0

    .line 40
    iput-wide v8, p0, Ljb/c;->i:J

    .line 41
    .line 42
    if-eqz v3, :cond_0

    .line 43
    .line 44
    array-length v4, v3

    .line 45
    if-lez v4, :cond_0

    .line 46
    .line 47
    iput-object v3, p0, Ljb/c;->h:[Ldb/b;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto/16 :goto_3

    .line 52
    .line 53
    :cond_0
    add-long v3, v0, v5

    .line 54
    .line 55
    iput-wide v3, p0, Ljb/c;->i:J

    .line 56
    .line 57
    sget-object v3, Ljb/c;->l:Lorg/slf4j/Logger;

    .line 58
    .line 59
    const-string v4, "Failed to retrieve DC list from WINS"

    .line 60
    .line 61
    invoke-interface {v3, v4}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    :goto_1
    iget-object v3, p0, Ljb/c;->h:[Ldb/b;

    .line 65
    .line 66
    array-length v3, v3

    .line 67
    iget v4, p0, Ljb/c;->j:I

    .line 68
    .line 69
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    const/4 v4, 0x0

    .line 74
    :goto_2
    if-ge v4, v3, :cond_3

    .line 75
    .line 76
    sget v8, Ljb/c;->m:I

    .line 77
    .line 78
    add-int/lit8 v9, v8, 0x1

    .line 79
    .line 80
    sput v9, Ljb/c;->m:I

    .line 81
    .line 82
    rem-int/2addr v8, v3

    .line 83
    iget-object v9, p0, Ljb/c;->h:[Ldb/b;

    .line 84
    .line 85
    aget-object v9, v9, v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    .line 87
    if-eqz v9, :cond_2

    .line 88
    .line 89
    :try_start_1
    invoke-virtual {p0}, Ljb/c;->c()Ldb/d;

    .line 90
    .line 91
    .line 92
    move-result-object v9

    .line 93
    iget-object v10, p0, Ljb/c;->h:[Ldb/b;

    .line 94
    .line 95
    aget-object v10, v10, v8

    .line 96
    .line 97
    invoke-static {v9, v10}, Ljb/c;->d(Ldb/d;Ldb/b;)LLb/v;

    .line 98
    .line 99
    .line 100
    move-result-object p1
    :try_end_1
    .catch LLb/O; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 101
    monitor-exit p0

    .line 102
    return-object p1

    .line 103
    :catch_0
    move-exception v9

    .line 104
    :try_start_2
    sget-object v10, Ljb/c;->l:Lorg/slf4j/Logger;

    .line 105
    .line 106
    new-instance v11, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 109
    .line 110
    .line 111
    const-string v12, "Failed validate DC: "

    .line 112
    .line 113
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    iget-object v12, p0, Ljb/c;->h:[Ldb/b;

    .line 117
    .line 118
    aget-object v12, v12, v8

    .line 119
    .line 120
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v11

    .line 127
    invoke-interface {v10, v11, v9}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 128
    .line 129
    .line 130
    iget-object v9, p0, Ljb/c;->h:[Ldb/b;

    .line 131
    .line 132
    aput-object v7, v9, v8

    .line 133
    .line 134
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_3
    const-wide/16 v3, 0x0

    .line 138
    .line 139
    iput-wide v3, p0, Ljb/c;->i:J

    .line 140
    .line 141
    add-int/lit8 v3, v2, -0x1

    .line 142
    .line 143
    if-lez v2, :cond_4

    .line 144
    .line 145
    move v2, v3

    .line 146
    goto/16 :goto_0

    .line 147
    .line 148
    :cond_4
    add-long/2addr v0, v5

    .line 149
    iput-wide v0, p0, Ljb/c;->i:J

    .line 150
    .line 151
    new-instance v0, Ljava/net/UnknownHostException;

    .line 152
    .line 153
    new-instance v1, Ljava/lang/StringBuilder;

    .line 154
    .line 155
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 156
    .line 157
    .line 158
    const-string v2, "Failed to negotiate with a suitable domain controller for "

    .line 159
    .line 160
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-direct {v0, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw v0

    .line 174
    :cond_5
    new-instance p1, Ljavax/servlet/ServletException;

    .line 175
    .line 176
    const-string v0, "A domain was not specified"

    .line 177
    .line 178
    invoke-direct {p1, v0}, Ljavax/servlet/ServletException;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 182
    :goto_3
    monitor-exit p0

    .line 183
    throw p1
.end method

.method public b()Ljavax/servlet/FilterConfig;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final c()Ldb/d;
    .locals 1

    .line 1
    iget-object v0, p0, Ljb/c;->g:Ldb/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public destroy()V
    .locals 0

    .line 1
    return-void
.end method

.method public doFilter(Ljavax/servlet/ServletRequest;Ljavax/servlet/ServletResponse;Ljavax/servlet/FilterChain;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljavax/servlet/ServletException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljavax/servlet/http/HttpServletRequest;

    .line 2
    .line 3
    move-object v0, p2

    .line 4
    check-cast v0, Ljavax/servlet/http/HttpServletResponse;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p0, p1, v0, v1}, Ljb/c;->e(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;Z)LLb/y;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v1, Ljb/d;

    .line 15
    .line 16
    invoke-direct {v1, p1, v0}, Ljb/d;-><init>(Ljavax/servlet/http/HttpServletRequest;Ljava/security/Principal;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p3, v1, p2}, Ljavax/servlet/FilterChain;->doFilter(Ljavax/servlet/ServletRequest;Ljavax/servlet/ServletResponse;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public e(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;Z)LLb/y;
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljavax/servlet/ServletException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    const-string v4, "NtlmHttpFilter: "

    .line 8
    .line 9
    const-string v0, "Authorization"

    .line 10
    .line 11
    invoke-interface {v2, v0}, Ljavax/servlet/http/HttpServletRequest;->getHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-boolean v5, v1, Ljb/c;->d:Z

    .line 16
    .line 17
    const/4 v6, 0x1

    .line 18
    if-eqz v5, :cond_1

    .line 19
    .line 20
    iget-boolean v5, v1, Ljb/c;->e:Z

    .line 21
    .line 22
    if-nez v5, :cond_0

    .line 23
    .line 24
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/ServletRequest;->isSecure()Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-eqz v5, :cond_1

    .line 29
    .line 30
    :cond_0
    const/4 v5, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v5, 0x0

    .line 33
    :goto_0
    const-string v9, "\""

    .line 34
    .line 35
    const-string v10, "Basic realm=\""

    .line 36
    .line 37
    const-string v11, "NTLM"

    .line 38
    .line 39
    const-string v12, "NtlmHttpAuth"

    .line 40
    .line 41
    const-string v13, "WWW-Authenticate"

    .line 42
    .line 43
    const/4 v14, 0x0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    const-string v15, "NTLM "

    .line 47
    .line 48
    invoke-virtual {v0, v15}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v16

    .line 52
    if-nez v16, :cond_3

    .line 53
    .line 54
    if-eqz v5, :cond_2

    .line 55
    .line 56
    const-string v8, "Basic "

    .line 57
    .line 58
    invoke-virtual {v0, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    if-eqz v8, :cond_2

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    const/4 v4, 0x0

    .line 66
    goto/16 :goto_a

    .line 67
    .line 68
    :cond_3
    :goto_1
    invoke-virtual {v0, v15}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    if-eqz v8, :cond_7

    .line 73
    .line 74
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/http/HttpServletRequest;->getSession()Ljavax/servlet/http/HttpSession;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-boolean v8, v1, Ljb/c;->c:Z

    .line 79
    .line 80
    const-string v15, "NtlmHttpChal"

    .line 81
    .line 82
    if-eqz v8, :cond_5

    .line 83
    .line 84
    invoke-interface {v0, v15}, Ljavax/servlet/http/HttpSession;->getAttribute(Ljava/lang/String;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    check-cast v6, LLb/v;

    .line 89
    .line 90
    if-nez v6, :cond_4

    .line 91
    .line 92
    iget-object v6, v1, Ljb/c;->a:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v1, v6}, Ljb/c;->a(Ljava/lang/String;)LLb/v;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    invoke-interface {v0, v15, v6}, Ljavax/servlet/http/HttpSession;->setAttribute(Ljava/lang/String;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    :cond_4
    iget-object v8, v6, LLb/v;->b:LGb/n;

    .line 102
    .line 103
    iget-object v6, v6, LLb/v;->a:[B

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_5
    invoke-virtual/range {p0 .. p0}, Ljb/c;->c()Ldb/d;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    invoke-interface {v8}, Ldb/d;->g()Ldb/r;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    iget-object v7, v1, Ljb/c;->b:Ljava/lang/String;

    .line 115
    .line 116
    invoke-interface {v8, v7, v6}, Ldb/r;->i(Ljava/lang/String;Z)Ldb/b;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    invoke-virtual/range {p0 .. p0}, Ljb/c;->c()Ldb/d;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    invoke-interface {v6}, Ldb/d;->j()Ldb/J;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    invoke-virtual/range {p0 .. p0}, Ljb/c;->c()Ldb/d;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    invoke-interface {v6, v7, v8}, Ldb/J;->c(Ldb/d;Ldb/b;)[B

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    :goto_2
    invoke-virtual/range {p0 .. p0}, Ljb/c;->c()Ldb/d;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    invoke-static {v7, v2, v3, v6}, Ljb/g;->a(Ldb/d;Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;[B)LLb/y;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    if-nez v6, :cond_6

    .line 145
    .line 146
    return-object v14

    .line 147
    :cond_6
    invoke-interface {v0, v15}, Ljavax/servlet/http/HttpSession;->removeAttribute(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    goto :goto_6

    .line 151
    :cond_7
    new-instance v7, Ljava/lang/String;

    .line 152
    .line 153
    const/4 v8, 0x6

    .line 154
    invoke-virtual {v0, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-static {v0}, Lorg/bouncycastle/util/encoders/Base64;->decode(Ljava/lang/String;)[B

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    const-string v8, "US-ASCII"

    .line 163
    .line 164
    invoke-direct {v7, v0, v8}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 165
    .line 166
    .line 167
    const/16 v0, 0x3a

    .line 168
    .line 169
    invoke-virtual {v7, v0}, Ljava/lang/String;->indexOf(I)I

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    const/4 v8, -0x1

    .line 174
    if-eq v0, v8, :cond_8

    .line 175
    .line 176
    const/4 v15, 0x0

    .line 177
    invoke-virtual {v7, v15, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v17

    .line 181
    move-object/from16 v15, v17

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_8
    move-object v15, v7

    .line 185
    :goto_3
    if-eq v0, v8, :cond_9

    .line 186
    .line 187
    add-int/2addr v0, v6

    .line 188
    invoke-virtual {v7, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    goto :goto_4

    .line 193
    :cond_9
    const-string v0, ""

    .line 194
    .line 195
    :goto_4
    const/16 v7, 0x5c

    .line 196
    .line 197
    invoke-virtual {v15, v7}, Ljava/lang/String;->indexOf(I)I

    .line 198
    .line 199
    .line 200
    move-result v7

    .line 201
    if-ne v7, v8, :cond_a

    .line 202
    .line 203
    const/16 v7, 0x2f

    .line 204
    .line 205
    invoke-virtual {v15, v7}, Ljava/lang/String;->indexOf(I)I

    .line 206
    .line 207
    .line 208
    move-result v7

    .line 209
    :cond_a
    if-eq v7, v8, :cond_b

    .line 210
    .line 211
    const/4 v14, 0x0

    .line 212
    invoke-virtual {v15, v14, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v18

    .line 216
    move-object/from16 v14, v18

    .line 217
    .line 218
    goto :goto_5

    .line 219
    :cond_b
    iget-object v14, v1, Ljb/c;->a:Ljava/lang/String;

    .line 220
    .line 221
    :goto_5
    if-eq v7, v8, :cond_c

    .line 222
    .line 223
    add-int/2addr v7, v6

    .line 224
    invoke-virtual {v15, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v15

    .line 228
    :cond_c
    new-instance v7, LLb/y;

    .line 229
    .line 230
    invoke-virtual/range {p0 .. p0}, Ljb/c;->c()Ldb/d;

    .line 231
    .line 232
    .line 233
    move-result-object v8

    .line 234
    invoke-direct {v7, v8, v14, v15, v0}, LLb/y;-><init>(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual/range {p0 .. p0}, Ljb/c;->c()Ldb/d;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-interface {v0}, Ldb/d;->g()Ldb/r;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    iget-object v8, v1, Ljb/c;->b:Ljava/lang/String;

    .line 246
    .line 247
    invoke-interface {v0, v8, v6}, Ldb/r;->i(Ljava/lang/String;Z)Ldb/b;

    .line 248
    .line 249
    .line 250
    move-result-object v8

    .line 251
    move-object v6, v7

    .line 252
    :goto_6
    :try_start_0
    invoke-virtual/range {p0 .. p0}, Ljb/c;->c()Ldb/d;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    invoke-interface {v0}, Ldb/d;->j()Ldb/J;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-virtual/range {p0 .. p0}, Ljb/c;->c()Ldb/d;

    .line 261
    .line 262
    .line 263
    move-result-object v7

    .line 264
    invoke-interface {v0, v7, v8}, Ldb/J;->b(Ldb/d;Ldb/b;)V

    .line 265
    .line 266
    .line 267
    sget-object v0, Ljb/c;->l:Lorg/slf4j/Logger;

    .line 268
    .line 269
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 270
    .line 271
    .line 272
    move-result v7

    .line 273
    if-eqz v7, :cond_d

    .line 274
    .line 275
    new-instance v7, Ljava/lang/StringBuilder;

    .line 276
    .line 277
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    const-string v14, " successfully authenticated against "

    .line 287
    .line 288
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v7

    .line 298
    invoke-interface {v0, v7}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_0
    .catch LLb/K; {:try_start_0 .. :try_end_0} :catch_0

    .line 299
    .line 300
    .line 301
    goto :goto_7

    .line 302
    :catch_0
    move-exception v0

    .line 303
    goto :goto_8

    .line 304
    :cond_d
    :goto_7
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/http/HttpServletRequest;->getSession()Ljavax/servlet/http/HttpSession;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    invoke-interface {v0, v12, v6}, Ljavax/servlet/http/HttpSession;->setAttribute(Ljava/lang/String;Ljava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    move-object v14, v6

    .line 312
    goto/16 :goto_c

    .line 313
    .line 314
    :goto_8
    sget-object v7, Ljb/c;->l:Lorg/slf4j/Logger;

    .line 315
    .line 316
    new-instance v8, Ljava/lang/StringBuilder;

    .line 317
    .line 318
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v6}, LLb/z;->getName()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v4

    .line 328
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    const-string v4, ": 0x"

    .line 332
    .line 333
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v0}, LLb/O;->c()I

    .line 337
    .line 338
    .line 339
    move-result v4

    .line 340
    const/16 v6, 0x8

    .line 341
    .line 342
    invoke-static {v4, v6}, LNb/e;->c(II)Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 347
    .line 348
    .line 349
    const-string v4, ": "

    .line 350
    .line 351
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v4

    .line 361
    invoke-interface {v7, v4}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v0}, LLb/O;->c()I

    .line 365
    .line 366
    .line 367
    move-result v0

    .line 368
    const v4, -0x3ffffffb    # -2.0000012f

    .line 369
    .line 370
    .line 371
    if-ne v0, v4, :cond_e

    .line 372
    .line 373
    const/4 v4, 0x0

    .line 374
    invoke-interface {v2, v4}, Ljavax/servlet/http/HttpServletRequest;->getSession(Z)Ljavax/servlet/http/HttpSession;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    if-eqz v0, :cond_e

    .line 379
    .line 380
    invoke-interface {v0, v12}, Ljavax/servlet/http/HttpSession;->removeAttribute(Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    :cond_e
    invoke-interface {v3, v13, v11}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    if-eqz v5, :cond_f

    .line 387
    .line 388
    new-instance v0, Ljava/lang/StringBuilder;

    .line 389
    .line 390
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 394
    .line 395
    .line 396
    iget-object v2, v1, Ljb/c;->f:Ljava/lang/String;

    .line 397
    .line 398
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 399
    .line 400
    .line 401
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    invoke-interface {v3, v13, v0}, Ljavax/servlet/http/HttpServletResponse;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    :cond_f
    const/16 v2, 0x191

    .line 412
    .line 413
    invoke-interface {v3, v2}, Ljavax/servlet/http/HttpServletResponse;->setStatus(I)V

    .line 414
    .line 415
    .line 416
    const/4 v4, 0x0

    .line 417
    invoke-interface {v3, v4}, Ljavax/servlet/ServletResponse;->setContentLength(I)V

    .line 418
    .line 419
    .line 420
    invoke-interface/range {p2 .. p2}, Ljavax/servlet/ServletResponse;->flushBuffer()V

    .line 421
    .line 422
    .line 423
    :goto_9
    const/4 v2, 0x0

    .line 424
    return-object v2

    .line 425
    :goto_a
    if-nez p3, :cond_13

    .line 426
    .line 427
    invoke-interface {v2, v4}, Ljavax/servlet/http/HttpServletRequest;->getSession(Z)Ljavax/servlet/http/HttpSession;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    if-eqz v0, :cond_11

    .line 432
    .line 433
    invoke-interface {v0, v12}, Ljavax/servlet/http/HttpSession;->getAttribute(Ljava/lang/String;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    check-cast v0, LLb/y;

    .line 438
    .line 439
    if-nez v0, :cond_10

    .line 440
    .line 441
    goto :goto_b

    .line 442
    :cond_10
    move-object v14, v0

    .line 443
    goto :goto_c

    .line 444
    :cond_11
    :goto_b
    invoke-interface {v3, v13, v11}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    if-eqz v5, :cond_12

    .line 448
    .line 449
    new-instance v0, Ljava/lang/StringBuilder;

    .line 450
    .line 451
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 452
    .line 453
    .line 454
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 455
    .line 456
    .line 457
    iget-object v2, v1, Ljb/c;->f:Ljava/lang/String;

    .line 458
    .line 459
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 460
    .line 461
    .line 462
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 463
    .line 464
    .line 465
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    invoke-interface {v3, v13, v0}, Ljavax/servlet/http/HttpServletResponse;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 470
    .line 471
    .line 472
    :cond_12
    const/16 v2, 0x191

    .line 473
    .line 474
    invoke-interface {v3, v2}, Ljavax/servlet/http/HttpServletResponse;->setStatus(I)V

    .line 475
    .line 476
    .line 477
    const/4 v2, 0x0

    .line 478
    invoke-interface {v3, v2}, Ljavax/servlet/ServletResponse;->setContentLength(I)V

    .line 479
    .line 480
    .line 481
    invoke-interface/range {p2 .. p2}, Ljavax/servlet/ServletResponse;->flushBuffer()V

    .line 482
    .line 483
    .line 484
    goto :goto_9

    .line 485
    :cond_13
    const/4 v2, 0x0

    .line 486
    move-object v14, v2

    .line 487
    :goto_c
    return-object v14
.end method

.method public f(Ljavax/servlet/FilterConfig;)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Ljb/c;->init(Ljavax/servlet/FilterConfig;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catch_0
    move-exception p1

    .line 6
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 7
    .line 8
    .line 9
    :goto_0
    return-void
.end method

.method public init(Ljavax/servlet/FilterConfig;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/servlet/ServletException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/Properties;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/Properties;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "jcifs.smb.client.soTimeout"

    .line 7
    .line 8
    const-string v2, "1800000"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    const-string v1, "1200"

    .line 14
    .line 15
    const-string v2, "jcifs.netbios.cachePolicy"

    .line 16
    .line 17
    invoke-virtual {v0, v2, v1}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    const-string v1, "jcifs.smb.lmCompatibility"

    .line 21
    .line 22
    const-string v3, "0"

    .line 23
    .line 24
    invoke-virtual {v0, v1, v3}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    const-string v1, "jcifs.smb.client.useExtendedSecurity"

    .line 28
    .line 29
    const-string v3, "false"

    .line 30
    .line 31
    invoke-virtual {v0, v1, v3}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    invoke-interface {p1}, Ljavax/servlet/FilterConfig;->getInitParameterNames()Ljava/util/Enumeration;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    invoke-interface {v1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Ljava/lang/String;

    .line 49
    .line 50
    const-string v4, "jcifs."

    .line 51
    .line 52
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_0

    .line 57
    .line 58
    invoke-interface {p1, v3}, Ljavax/servlet/FilterConfig;->getInitParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v0, v3, v4}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    :try_start_0
    const-string p1, "jcifs.smb.client.domain"

    .line 67
    .line 68
    invoke-virtual {v0, p1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, Ljb/c;->a:Ljava/lang/String;

    .line 73
    .line 74
    const-string p1, "jcifs.http.domainController"

    .line 75
    .line 76
    invoke-virtual {v0, p1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iput-object p1, p0, Ljb/c;->b:Ljava/lang/String;

    .line 81
    .line 82
    if-nez p1, :cond_2

    .line 83
    .line 84
    iget-object p1, p0, Ljb/c;->a:Ljava/lang/String;

    .line 85
    .line 86
    iput-object p1, p0, Ljb/c;->b:Ljava/lang/String;

    .line 87
    .line 88
    const-string p1, "jcifs.http.loadBalance"

    .line 89
    .line 90
    const/4 v1, 0x1

    .line 91
    invoke-static {v0, p1, v1}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    iput-boolean p1, p0, Ljb/c;->c:Z

    .line 96
    .line 97
    :cond_2
    const-string p1, "jcifs.http.enableBasic"

    .line 98
    .line 99
    invoke-virtual {v0, p1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    iput-boolean p1, p0, Ljb/c;->d:Z

    .line 112
    .line 113
    const-string p1, "jcifs.http.insecureBasic"

    .line 114
    .line 115
    invoke-virtual {v0, p1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    iput-boolean p1, p0, Ljb/c;->e:Z

    .line 128
    .line 129
    const-string p1, "jcifs.http.basicRealm"

    .line 130
    .line 131
    invoke-virtual {v0, p1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    iput-object p1, p0, Ljb/c;->f:Ljava/lang/String;

    .line 136
    .line 137
    const-string p1, "jcifs.netbios.lookupRespLimit"

    .line 138
    .line 139
    const/4 v1, 0x3

    .line 140
    invoke-static {v0, p1, v1}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    iput p1, p0, Ljb/c;->j:I

    .line 145
    .line 146
    const/16 p1, 0x258

    .line 147
    .line 148
    invoke-static {v0, v2, p1}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    mul-int/lit8 p1, p1, 0x3c

    .line 153
    .line 154
    int-to-long v1, p1

    .line 155
    iput-wide v1, p0, Ljb/c;->k:J

    .line 156
    .line 157
    iget-object p1, p0, Ljb/c;->f:Ljava/lang/String;

    .line 158
    .line 159
    if-nez p1, :cond_3

    .line 160
    .line 161
    const-string p1, "jCIFS"

    .line 162
    .line 163
    iput-object p1, p0, Ljb/c;->f:Ljava/lang/String;

    .line 164
    .line 165
    :cond_3
    new-instance p1, Lfb/b;

    .line 166
    .line 167
    new-instance v1, Leb/c;

    .line 168
    .line 169
    invoke-direct {v1, v0}, Leb/c;-><init>(Ljava/util/Properties;)V

    .line 170
    .line 171
    .line 172
    invoke-direct {p1, v1}, Lfb/b;-><init>(Ldb/i;)V

    .line 173
    .line 174
    .line 175
    iput-object p1, p0, Ljb/c;->g:Ldb/d;
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 176
    .line 177
    return-void

    .line 178
    :catch_0
    new-instance p1, Ljavax/servlet/ServletException;

    .line 179
    .line 180
    const-string v0, "Failed to initialize CIFS context"

    .line 181
    .line 182
    invoke-direct {p1, v0}, Ljavax/servlet/ServletException;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw p1
.end method
