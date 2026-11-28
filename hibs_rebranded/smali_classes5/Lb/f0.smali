.class public final LLb/f0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLb/g0;


# static fields
.field public static final r:Lorg/slf4j/Logger;


# instance fields
.field public final a:Ljava/util/concurrent/atomic/AtomicInteger;

.field public b:I

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LLb/o0;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LLb/h0;

.field public e:J

.field public f:Ljava/lang/String;

.field public g:Ldb/d;

.field public h:LLb/b;

.field public i:[B

.field public j:Z

.field public final k:Ljava/util/concurrent/atomic/AtomicLong;

.field public final l:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public m:J

.field public n:Llb/i;

.field public final o:Ljava/lang/String;

.field public final p:Ljava/lang/String;

.field public q:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/f0;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/d;Ljava/lang/String;Ljava/lang/String;LLb/h0;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LLb/f0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, LLb/f0;->f:Ljava/lang/String;

    .line 13
    .line 14
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 15
    .line 16
    const-wide/16 v1, 0x1

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LLb/f0;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 22
    .line 23
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, LLb/f0;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 30
    .line 31
    iput-object p1, p0, LLb/f0;->g:Ldb/d;

    .line 32
    .line 33
    iput-object p3, p0, LLb/f0;->o:Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, LLb/f0;->p:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p4}, LLb/h0;->y0()LLb/h0;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    iput-object p2, p0, LLb/f0;->d:LLb/h0;

    .line 42
    .line 43
    new-instance p2, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object p2, p0, LLb/f0;->c:Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {p1}, Ldb/d;->getCredentials()Ldb/j;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-class p2, LLb/b;

    .line 55
    .line 56
    invoke-interface {p1, p2}, Ldb/j;->a(Ljava/lang/Class;)Ldb/j;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, LLb/b;

    .line 61
    .line 62
    invoke-interface {p1}, LLb/b;->clone()LLb/b;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iput-object p1, p0, LLb/f0;->h:LLb/b;

    .line 67
    .line 68
    return-void
.end method

.method public static C(Ldb/d;LLb/z;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LLb/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LLb/y;

    .line 6
    .line 7
    invoke-virtual {p1}, LLb/y;->u()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Ldb/d;->b()Ldb/i;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, Ldb/i;->O()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    :goto_0
    return p0
.end method

.method public static f(LLb/G;[BLjavax/security/auth/Subject;)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    :try_start_0
    new-instance v0, LLb/f0$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, LLb/f0$a;-><init>(LLb/G;[B)V

    .line 6
    .line 7
    .line 8
    invoke-static {p2, v0}, Ljavax/security/auth/Subject;->doAs(Ljavax/security/auth/Subject;Ljava/security/PrivilegedExceptionAction;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, [B
    :try_end_0
    .catch Ljava/security/PrivilegedActionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    return-object p0

    .line 15
    :catch_0
    move-exception p0

    .line 16
    invoke-virtual {p0}, Ljava/security/PrivilegedActionException;->getException()Ljava/lang/Exception;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    instance-of p1, p1, LLb/O;

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/security/PrivilegedActionException;->getException()Ljava/lang/Exception;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, LLb/O;

    .line 29
    .line 30
    throw p0

    .line 31
    :cond_0
    new-instance p1, LLb/O;

    .line 32
    .line 33
    const-string p2, "Unexpected exception during context initialization"

    .line 34
    .line 35
    invoke-direct {p1, p2, p0}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :cond_1
    const/4 p2, 0x0

    .line 40
    if-nez p1, :cond_2

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    array-length v0, p1

    .line 45
    :goto_0
    invoke-interface {p0, p1, p2, v0}, LLb/G;->k([BII)[B

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method


# virtual methods
.method public final B0(Llb/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/f0;->d:LLb/h0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/h0;->o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LLb/f0;->n:Llb/i;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, LLb/f0;->d:LLb/h0;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LLb/h0;->L2(Llb/i;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method

.method public D()Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/f0;->d:LLb/h0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/h0;->H()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public D2()Z
    .locals 5

    .line 1
    iget-object v0, p0, LLb/f0;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    .line 11
    if-lez v4, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public H()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/f0;->i()Llb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, LLb/f0;->d:LLb/h0;

    .line 10
    .line 11
    invoke-virtual {v0}, LLb/h0;->h()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_1
    iget-object v0, p0, LLb/f0;->d:LLb/h0;

    .line 20
    .line 21
    invoke-virtual {v0}, LLb/h0;->H1()Llb/m;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Llb/m;->T()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method public bridge synthetic I()Ldb/I;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/f0;->s()LLb/h0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public I0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LLb/f0;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public J(ZZ)Z
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    invoke-virtual {p0}, LLb/f0;->s()LLb/h0;

    .line 4
    .line 5
    .line 6
    move-result-object v2
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    :try_start_1
    monitor-enter v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    .line 8
    :try_start_2
    iget-object v3, p0, LLb/f0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 9
    .line 10
    const/4 v4, 0x2

    .line 11
    const/4 v5, 0x3

    .line 12
    invoke-virtual {v3, v4, v5}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-nez v3, :cond_0

    .line 17
    .line 18
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 19
    :try_start_3
    invoke-virtual {v2}, LOb/f;->close()V
    :try_end_3
    .catch LLb/O; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, LLb/f0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 23
    .line 24
    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, LLb/f0;->n:Llb/i;

    .line 28
    .line 29
    iget-object p1, p0, LLb/f0;->d:LLb/h0;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    .line 32
    .line 33
    .line 34
    return v1

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto/16 :goto_b

    .line 37
    .line 38
    :catch_0
    move-exception p1

    .line 39
    const/4 p2, 0x0

    .line 40
    goto/16 :goto_9

    .line 41
    .line 42
    :catchall_1
    move-exception p1

    .line 43
    const/4 p2, 0x0

    .line 44
    goto/16 :goto_6

    .line 45
    .line 46
    :cond_0
    :try_start_4
    sget-object v3, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 47
    .line 48
    invoke-interface {v3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_1

    .line 53
    .line 54
    new-instance v4, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v5, "Logging off session on "

    .line 60
    .line 61
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-interface {v3, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    iput-object v0, p0, LLb/f0;->f:Ljava/lang/String;

    .line 75
    .line 76
    iget-object v4, p0, LLb/f0;->c:Ljava/util/List;

    .line 77
    .line 78
    monitor-enter v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 79
    :try_start_5
    iget-object v5, p0, LLb/f0;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 80
    .line 81
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 82
    .line 83
    .line 84
    move-result-wide v5

    .line 85
    if-eqz p2, :cond_2

    .line 86
    .line 87
    const-wide/16 v7, 0x1

    .line 88
    .line 89
    cmp-long v9, v5, v7

    .line 90
    .line 91
    if-nez v9, :cond_3

    .line 92
    .line 93
    :cond_2
    if-nez p2, :cond_4

    .line 94
    .line 95
    const-wide/16 v7, 0x0

    .line 96
    .line 97
    cmp-long p2, v5, v7

    .line 98
    .line 99
    if-lez p2, :cond_4

    .line 100
    .line 101
    :cond_3
    new-instance p2, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string v5, "Logging off session while still in use "

    .line 107
    .line 108
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string v5, ":"

    .line 115
    .line 116
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    iget-object v5, p0, LLb/f0;->c:Ljava/util/List;

    .line 120
    .line 121
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    invoke-interface {v3, p2}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 129
    .line 130
    .line 131
    const/4 p2, 0x1

    .line 132
    goto :goto_0

    .line 133
    :catchall_2
    move-exception p1

    .line 134
    const/4 p2, 0x0

    .line 135
    goto/16 :goto_5

    .line 136
    .line 137
    :cond_4
    const/4 p2, 0x0

    .line 138
    :goto_0
    :try_start_6
    iget-object v3, p0, LLb/f0;->c:Ljava/util/List;

    .line 139
    .line 140
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    if-eqz v5, :cond_5

    .line 149
    .line 150
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    check-cast v5, LLb/o0;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 155
    .line 156
    :try_start_7
    sget-object v6, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 157
    .line 158
    const-string v7, "Disconnect tree on logoff"

    .line 159
    .line 160
    invoke-interface {v6, v7}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v5, p1, v1}, LLb/o0;->y0(ZZ)Z

    .line 164
    .line 165
    .line 166
    move-result v5
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 167
    or-int/2addr p2, v5

    .line 168
    goto :goto_1

    .line 169
    :catchall_3
    move-exception p1

    .line 170
    goto/16 :goto_5

    .line 171
    .line 172
    :catch_1
    move-exception v6

    .line 173
    :try_start_8
    sget-object v7, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 174
    .line 175
    new-instance v8, Ljava/lang/StringBuilder;

    .line 176
    .line 177
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 178
    .line 179
    .line 180
    const-string v9, "Failed to disconnect tree "

    .line 181
    .line 182
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    invoke-interface {v7, v5, v6}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 193
    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_5
    monitor-exit v4
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 197
    if-nez p1, :cond_6

    .line 198
    .line 199
    :try_start_9
    invoke-virtual {v2}, LLb/h0;->o()Z

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    if-eqz v3, :cond_6

    .line 204
    .line 205
    new-instance p1, LDb/a;

    .line 206
    .line 207
    invoke-virtual {p0}, LLb/f0;->b()Ldb/i;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    invoke-direct {p1, v3}, LDb/a;-><init>(Ldb/i;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0}, LLb/f0;->i()Llb/i;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    invoke-virtual {p1, v3}, Lvb/b;->Y(Llb/i;)V

    .line 219
    .line 220
    .line 221
    iget-wide v3, p0, LLb/f0;->m:J

    .line 222
    .line 223
    invoke-virtual {p1, v3, v4}, Lvb/b;->P(J)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 224
    .line 225
    .line 226
    :try_start_a
    iget-object v3, p0, LLb/f0;->d:LLb/h0;

    .line 227
    .line 228
    invoke-virtual {p1}, Lvb/c;->a1()Lvb/c;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    invoke-virtual {v3, p1, v0}, LLb/h0;->x2(Llb/c;Llb/d;)Llb/d;
    :try_end_a
    .catch LLb/O; {:try_start_a .. :try_end_a} :catch_2
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 233
    .line 234
    .line 235
    goto :goto_3

    .line 236
    :catchall_4
    move-exception p1

    .line 237
    goto :goto_6

    .line 238
    :catch_2
    move-exception p1

    .line 239
    :try_start_b
    sget-object v3, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 240
    .line 241
    const-string v4, "Smb2LogoffRequest failed"

    .line 242
    .line 243
    invoke-interface {v3, v4, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 244
    .line 245
    .line 246
    goto :goto_3

    .line 247
    :cond_6
    if-nez p1, :cond_8

    .line 248
    .line 249
    invoke-virtual {v2}, LLb/h0;->H1()Llb/m;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    check-cast p1, Lqb/n;

    .line 254
    .line 255
    invoke-virtual {p1}, Lqb/n;->e1()Lqb/b;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    iget p1, p1, Lqb/b;->i:I

    .line 260
    .line 261
    if-nez p1, :cond_7

    .line 262
    .line 263
    goto :goto_3

    .line 264
    :cond_7
    new-instance p1, Lqb/j;

    .line 265
    .line 266
    invoke-virtual {p0}, LLb/f0;->b()Ldb/i;

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    invoke-direct {p1, v3, v0}, Lqb/j;-><init>(Ldb/i;Lpb/c;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {p0}, LLb/f0;->i()Llb/i;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    invoke-virtual {p1, v3}, Lpb/c;->Y(Llb/i;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {p0}, LLb/f0;->u()I

    .line 281
    .line 282
    .line 283
    move-result v3

    .line 284
    invoke-virtual {p1, v3}, Lpb/c;->G(I)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 285
    .line 286
    .line 287
    :try_start_c
    iget-object v3, p0, LLb/f0;->d:LLb/h0;

    .line 288
    .line 289
    new-instance v4, Lqb/c;

    .line 290
    .line 291
    invoke-virtual {p0}, LLb/f0;->b()Ldb/i;

    .line 292
    .line 293
    .line 294
    move-result-object v5

    .line 295
    invoke-direct {v4, v5}, Lqb/c;-><init>(Ldb/i;)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v3, p1, v4}, LLb/h0;->x2(Llb/c;Llb/d;)Llb/d;
    :try_end_c
    .catch LLb/O; {:try_start_c .. :try_end_c} :catch_3
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 299
    .line 300
    .line 301
    goto :goto_2

    .line 302
    :catch_3
    move-exception p1

    .line 303
    :try_start_d
    sget-object v3, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 304
    .line 305
    const-string v4, "SmbComLogoffAndX failed"

    .line 306
    .line 307
    invoke-interface {v3, v4, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 308
    .line 309
    .line 310
    :goto_2
    iput v1, p0, LLb/f0;->b:I

    .line 311
    .line 312
    :cond_8
    :goto_3
    monitor-exit v2
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 313
    :try_start_e
    invoke-virtual {v2}, LOb/f;->close()V
    :try_end_e
    .catch LLb/O; {:try_start_e .. :try_end_e} :catch_4
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 314
    .line 315
    .line 316
    :goto_4
    iget-object p1, p0, LLb/f0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 317
    .line 318
    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 319
    .line 320
    .line 321
    iput-object v0, p0, LLb/f0;->n:Llb/i;

    .line 322
    .line 323
    iget-object p1, p0, LLb/f0;->d:LLb/h0;

    .line 324
    .line 325
    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    .line 326
    .line 327
    .line 328
    goto :goto_a

    .line 329
    :catch_4
    move-exception p1

    .line 330
    goto :goto_9

    .line 331
    :goto_5
    :try_start_f
    monitor-exit v4
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    .line 332
    :try_start_10
    throw p1

    .line 333
    :goto_6
    monitor-exit v2
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_4

    .line 334
    :try_start_11
    throw p1
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_5

    .line 335
    :catchall_5
    move-exception p1

    .line 336
    goto :goto_7

    .line 337
    :catchall_6
    move-exception p1

    .line 338
    const/4 p2, 0x0

    .line 339
    :goto_7
    :try_start_12
    throw p1
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_7

    .line 340
    :catchall_7
    move-exception v3

    .line 341
    if-eqz v2, :cond_9

    .line 342
    .line 343
    :try_start_13
    invoke-virtual {v2}, LOb/f;->close()V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_8

    .line 344
    .line 345
    .line 346
    goto :goto_8

    .line 347
    :catchall_8
    move-exception v2

    .line 348
    :try_start_14
    invoke-virtual {p1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 349
    .line 350
    .line 351
    :cond_9
    :goto_8
    throw v3
    :try_end_14
    .catch LLb/O; {:try_start_14 .. :try_end_14} :catch_4
    .catchall {:try_start_14 .. :try_end_14} :catchall_0

    .line 352
    :goto_9
    :try_start_15
    sget-object v2, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 353
    .line 354
    const-string v3, "Error in logoff"

    .line 355
    .line 356
    invoke-interface {v2, v3, p1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_0

    .line 357
    .line 358
    .line 359
    goto :goto_4

    .line 360
    :goto_a
    return p2

    .line 361
    :goto_b
    iget-object p2, p0, LLb/f0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 362
    .line 363
    invoke-virtual {p2, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 364
    .line 365
    .line 366
    iput-object v0, p0, LLb/f0;->n:Llb/i;

    .line 367
    .line 368
    iget-object p2, p0, LLb/f0;->d:LLb/h0;

    .line 369
    .line 370
    invoke-virtual {p2}, Ljava/lang/Object;->notifyAll()V

    .line 371
    .line 372
    .line 373
    throw p1
.end method

.method public M0()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/f0;->getContext()Ldb/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ldb/i;->w0()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    :try_start_0
    invoke-virtual {p0, v0, v1}, LLb/f0;->k(Ljava/lang/String;Ljava/lang/String;)LLb/o0;

    .line 23
    .line 24
    .line 25
    move-result-object v0
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    :try_start_1
    invoke-virtual {v0, v1, v1}, LLb/o0;->p0(Llb/c;Llb/d;)Llb/d;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    .line 28
    .line 29
    :try_start_2
    invoke-virtual {v0}, LLb/o0;->close()V
    :try_end_2
    .catch Ldb/e; {:try_start_2 .. :try_end_2} :catch_0

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catch_0
    move-exception v0

    .line 34
    goto :goto_1

    .line 35
    :catchall_0
    move-exception v1

    .line 36
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 37
    :catchall_1
    move-exception v2

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    :try_start_4
    invoke-virtual {v0}, LLb/o0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_2
    move-exception v0

    .line 45
    :try_start_5
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    :goto_0
    throw v2
    :try_end_5
    .catch Ldb/e; {:try_start_5 .. :try_end_5} :catch_0

    .line 49
    :goto_1
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    throw v0

    .line 54
    :cond_1
    new-instance v0, LLb/O;

    .line 55
    .line 56
    const-string v1, "Logon share is not defined"

    .line 57
    .line 58
    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0
.end method

.method public N0(LDb/d;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LLb/f0;->j:Z

    .line 3
    .line 4
    iget-object v0, p0, LLb/f0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lvb/b;->F0()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    iput-wide v0, p0, LLb/f0;->m:J

    .line 15
    .line 16
    return-void
.end method

.method public P0(Lqb/y;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lpb/c;->z0()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput-boolean p1, p0, LLb/f0;->j:Z

    .line 6
    .line 7
    iget-object p1, p0, LLb/f0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public Q2()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/f0;->s()LLb/h0;

    .line 2
    .line 3
    .line 4
    move-result-object v6

    .line 5
    :try_start_0
    iget-object v2, p0, LLb/f0;->o:Ljava/lang/String;

    .line 6
    .line 7
    sget-object v5, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-object v1, v6

    .line 13
    invoke-virtual/range {v0 .. v5}, LLb/f0;->a0(LLb/h0;Ljava/lang/String;Llb/c;Llb/b;Ljava/util/Set;)Llb/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    if-eqz v6, :cond_0

    .line 17
    .line 18
    invoke-virtual {v6}, LOb/f;->close()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    :try_start_1
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 24
    :catchall_1
    move-exception v1

    .line 25
    if-eqz v6, :cond_1

    .line 26
    .line 27
    :try_start_2
    invoke-virtual {v6}, LOb/f;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_2
    move-exception v2

    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    :goto_0
    throw v1
.end method

.method public S0(I)V
    .locals 0

    .line 1
    iput p1, p0, LLb/f0;->b:I

    .line 2
    .line 3
    return-void
.end method

.method public X(Ldb/d;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/f0;->g()LLb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1}, Ldb/d;->getCredentials()Ldb/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, LLb/f0;->p:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p1, p2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, LLb/f0;->o:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {p1, p3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    :goto_0
    return p1
.end method

.method public bridge synthetic Z(Ljava/lang/String;Ljava/lang/String;)Ldb/K;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LLb/f0;->k(Ljava/lang/String;Ljava/lang/String;)LLb/o0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public a(Ljava/lang/Class;)Ldb/H;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ldb/H;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-class v0, LLb/f0;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/ClassCastException;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public final a0(LLb/h0;Ljava/lang/String;Llb/c;Llb/b;Ljava/util/Set;)Llb/b;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/b;",
            ">(",
            "LLb/h0;",
            "Ljava/lang/String;",
            "Llb/c;",
            "TT;",
            "Ljava/util/Set<",
            "LLb/B;",
            ">;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    move-object/from16 v9, p3

    .line 6
    .line 7
    invoke-virtual/range {p1 .. p1}, LLb/h0;->H1()Llb/m;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    move-object v10, v0

    .line 12
    check-cast v10, LBb/f;

    .line 13
    .line 14
    invoke-virtual {v10}, LBb/f;->k1()[B

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v10}, LBb/f;->l1()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iget-object v2, v7, LLb/f0;->h:LLb/b;

    .line 23
    .line 24
    invoke-interface {v2}, Ldb/j;->c()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    if-nez v2, :cond_0

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    const/4 v5, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v1, 0x0

    .line 36
    const/4 v5, 0x0

    .line 37
    :goto_0
    iget-wide v14, v7, LLb/f0;->m:J

    .line 38
    .line 39
    monitor-enter p1

    .line 40
    :try_start_0
    iget-object v1, v7, LLb/f0;->h:LLb/b;

    .line 41
    .line 42
    invoke-interface {v1}, LLb/b;->refresh()V

    .line 43
    .line 44
    .line 45
    iget-object v1, v7, LLb/f0;->h:LLb/b;

    .line 46
    .line 47
    invoke-interface {v1}, LLb/b;->p()Ljavax/security/auth/Subject;

    .line 48
    .line 49
    .line 50
    move-result-object v13

    .line 51
    move-object/from16 v1, p0

    .line 52
    .line 53
    move-object/from16 v2, p1

    .line 54
    .line 55
    move-object/from16 v3, p2

    .line 56
    .line 57
    move-object v4, v10

    .line 58
    move-object v6, v13

    .line 59
    invoke-virtual/range {v1 .. v6}, LLb/f0;->e(LLb/h0;Ljava/lang/String;LBb/f;ZLjavax/security/auth/Subject;)LLb/G;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const/4 v2, 0x0

    .line 64
    move-object v3, v2

    .line 65
    move-object v4, v3

    .line 66
    :goto_1
    invoke-static {v1, v0, v13}, LLb/f0;->f(LLb/G;[BLjavax/security/auth/Subject;)[B

    .line 67
    .line 68
    .line 69
    move-result-object v17

    .line 70
    if-eqz v17, :cond_9

    .line 71
    .line 72
    new-instance v4, LDb/c;

    .line 73
    .line 74
    invoke-virtual/range {p0 .. p0}, LLb/f0;->getContext()Ldb/d;

    .line 75
    .line 76
    .line 77
    move-result-object v12

    .line 78
    invoke-virtual {v10}, LBb/f;->l1()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    invoke-virtual {v10}, LBb/f;->g1()I

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    move-object v11, v4

    .line 87
    move-object v6, v13

    .line 88
    move v13, v0

    .line 89
    move-wide/from16 v18, v14

    .line 90
    .line 91
    move v14, v5

    .line 92
    move-wide/from16 v15, v18

    .line 93
    .line 94
    invoke-direct/range {v11 .. v17}, LDb/c;-><init>(Ldb/d;IIJ[B)V

    .line 95
    .line 96
    .line 97
    if-eqz v9, :cond_1

    .line 98
    .line 99
    move-object v0, v9

    .line 100
    check-cast v0, Lvb/b;

    .line 101
    .line 102
    invoke-virtual {v4, v0}, LDb/c;->p0(Lvb/b;)Z

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :catchall_0
    move-exception v0

    .line 107
    goto/16 :goto_9

    .line 108
    .line 109
    :cond_1
    :goto_2
    iget-object v0, v7, LLb/f0;->n:Llb/i;

    .line 110
    .line 111
    invoke-virtual {v4, v0}, Lvb/b;->Y(Llb/i;)V

    .line 112
    .line 113
    .line 114
    move-wide/from16 v11, v18

    .line 115
    .line 116
    invoke-virtual {v4, v11, v12}, Lvb/b;->P(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 117
    .line 118
    .line 119
    :try_start_1
    sget-object v0, LLb/B;->d:LLb/B;

    .line 120
    .line 121
    invoke-static {v0}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v8, v4, v2, v0}, LLb/h0;->z2(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, LDb/d;

    .line 130
    .line 131
    invoke-virtual {v0}, Lvb/b;->F0()J

    .line 132
    .line 133
    .line 134
    move-result-wide v13

    .line 135
    cmp-long v5, v13, v11

    .line 136
    .line 137
    if-nez v5, :cond_2

    .line 138
    .line 139
    goto :goto_4

    .line 140
    :cond_2
    new-instance v0, LLb/K;

    .line 141
    .line 142
    const-string v3, "Server did not reauthenticate after expiration"

    .line 143
    .line 144
    invoke-direct {v0, v3}, LLb/K;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    throw v0
    :try_end_1
    .catch LLb/K; {:try_start_1 .. :try_end_1} :catch_1
    .catch LLb/O; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 148
    :catch_0
    move-exception v0

    .line 149
    move-object v3, v0

    .line 150
    goto :goto_3

    .line 151
    :catch_1
    move-exception v0

    .line 152
    goto/16 :goto_6

    .line 153
    .line 154
    :goto_3
    :try_start_2
    invoke-virtual {v4}, Lvb/c;->E0()Lvb/d;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    check-cast v0, LDb/d;

    .line 159
    .line 160
    invoke-virtual {v0}, Lvb/d;->n0()Z

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    if-eqz v5, :cond_8

    .line 165
    .line 166
    invoke-virtual {v0}, Lvb/d;->D()Z

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    if-nez v5, :cond_8

    .line 171
    .line 172
    invoke-virtual {v0}, Lvb/b;->G0()I

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    if-eqz v5, :cond_3

    .line 177
    .line 178
    invoke-virtual {v0}, Lvb/b;->G0()I

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    const v13, -0x3fffffea    # -2.0000052f

    .line 183
    .line 184
    .line 185
    if-ne v5, v13, :cond_8

    .line 186
    .line 187
    :cond_3
    :goto_4
    invoke-virtual/range {p0 .. p0}, LLb/f0;->b()Ldb/i;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    invoke-interface {v5}, Ldb/i;->z()Z

    .line 192
    .line 193
    .line 194
    move-result v5

    .line 195
    if-nez v5, :cond_5

    .line 196
    .line 197
    invoke-virtual {v0}, LDb/d;->d1()Z

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    if-eqz v5, :cond_5

    .line 202
    .line 203
    iget-object v5, v7, LLb/f0;->h:LLb/b;

    .line 204
    .line 205
    invoke-interface {v5}, Ldb/j;->d()Z

    .line 206
    .line 207
    .line 208
    move-result v5

    .line 209
    if-nez v5, :cond_5

    .line 210
    .line 211
    iget-object v5, v7, LLb/f0;->h:LLb/b;

    .line 212
    .line 213
    invoke-interface {v5}, Ldb/j;->c()Z

    .line 214
    .line 215
    .line 216
    move-result v5

    .line 217
    if-eqz v5, :cond_4

    .line 218
    .line 219
    goto :goto_5

    .line 220
    :cond_4
    new-instance v0, LLb/K;

    .line 221
    .line 222
    const v1, -0x3fffff93    # -2.000026f

    .line 223
    .line 224
    .line 225
    invoke-direct {v0, v1}, LLb/K;-><init>(I)V

    .line 226
    .line 227
    .line 228
    throw v0

    .line 229
    :cond_5
    :goto_5
    iget-object v5, v7, LLb/f0;->h:LLb/b;

    .line 230
    .line 231
    invoke-interface {v5}, Ldb/j;->c()Z

    .line 232
    .line 233
    .line 234
    move-result v5

    .line 235
    if-nez v5, :cond_6

    .line 236
    .line 237
    invoke-virtual {v0}, LDb/d;->d1()Z

    .line 238
    .line 239
    .line 240
    :cond_6
    invoke-virtual {v4}, Lvb/b;->w0()Lvb/i;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    if-eqz v5, :cond_7

    .line 245
    .line 246
    sget-object v5, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 247
    .line 248
    const-string v13, "Setting digest"

    .line 249
    .line 250
    invoke-interface {v5, v13}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v4}, Lvb/b;->w0()Lvb/i;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    invoke-virtual {v7, v4}, LLb/f0;->B0(Llb/i;)V

    .line 258
    .line 259
    .line 260
    :cond_7
    invoke-virtual {v0}, LDb/d;->b1()[B

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    move-object/from16 v20, v4

    .line 265
    .line 266
    move-object v4, v0

    .line 267
    move-object/from16 v0, v20

    .line 268
    .line 269
    goto :goto_7

    .line 270
    :cond_8
    throw v3

    .line 271
    :goto_6
    throw v0

    .line 272
    :cond_9
    move-object v6, v13

    .line 273
    move-wide v11, v14

    .line 274
    move-object/from16 v0, v17

    .line 275
    .line 276
    :goto_7
    if-nez v3, :cond_e

    .line 277
    .line 278
    invoke-interface {v1}, LLb/G;->e()Z

    .line 279
    .line 280
    .line 281
    move-result v5

    .line 282
    if-eqz v5, :cond_d

    .line 283
    .line 284
    invoke-virtual {v7, v4}, LLb/f0;->N0(LDb/d;)V

    .line 285
    .line 286
    .line 287
    if-eqz v4, :cond_a

    .line 288
    .line 289
    invoke-virtual {v4}, Lvb/d;->e()Llb/d;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    goto :goto_8

    .line 294
    :cond_a
    move-object v0, v2

    .line 295
    :goto_8
    if-eqz v0, :cond_b

    .line 296
    .line 297
    invoke-interface {v0}, LOb/e;->n0()Z

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    if-eqz v1, :cond_b

    .line 302
    .line 303
    monitor-exit p1

    .line 304
    return-object v0

    .line 305
    :cond_b
    if-eqz v9, :cond_c

    .line 306
    .line 307
    iget-object v0, v7, LLb/f0;->d:LLb/h0;

    .line 308
    .line 309
    move-object/from16 v5, p5

    .line 310
    .line 311
    invoke-virtual {v0, v9, v2, v5}, LLb/h0;->z2(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    monitor-exit p1

    .line 316
    return-object v0

    .line 317
    :cond_c
    monitor-exit p1

    .line 318
    return-object v2

    .line 319
    :cond_d
    move-object/from16 v5, p5

    .line 320
    .line 321
    move-object v13, v6

    .line 322
    move-wide v14, v11

    .line 323
    goto/16 :goto_1

    .line 324
    .line 325
    :cond_e
    throw v3

    .line 326
    :goto_9
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 327
    throw v0
.end method

.method public final b()Ldb/i;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/f0;->g:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c()LLb/f0;
    .locals 6

    .line 1
    iget-object v0, p0, LLb/f0;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sget-object v2, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 8
    .line 9
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v4, "Acquire session "

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v4, " "

    .line 29
    .line 30
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    const-wide/16 v3, 0x1

    .line 44
    .line 45
    cmp-long v5, v0, v3

    .line 46
    .line 47
    if-nez v5, :cond_2

    .line 48
    .line 49
    monitor-enter p0

    .line 50
    :try_start_0
    iget-object v0, p0, LLb/f0;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    const/4 v3, 0x1

    .line 54
    invoke-virtual {v0, v1, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    const-string v0, "Reacquire transport"

    .line 61
    .line 62
    invoke-interface {v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, LLb/f0;->d:LLb/h0;

    .line 66
    .line 67
    invoke-virtual {v0}, LLb/h0;->y0()LLb/h0;

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :catchall_0
    move-exception v0

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    :goto_0
    monitor-exit p0

    .line 74
    goto :goto_2

    .line 75
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    throw v0

    .line 77
    :cond_2
    :goto_2
    return-object p0
.end method

.method public close()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LLb/f0;->release()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public d0(Llb/c;Llb/d;)Llb/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/d;",
            ">(",
            "Llb/c;",
            "TT;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, LLb/f0;->i0(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public e(LLb/h0;Ljava/lang/String;LBb/f;ZLjavax/security/auth/Subject;)LLb/G;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/f0;->p()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, LLb/h0;->getRemoteAddress()Ldb/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ldb/b;->e()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :try_start_0
    invoke-virtual {p1}, LLb/h0;->getRemoteAddress()Ldb/b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p1}, Ldb/b;->f()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    :cond_0
    :goto_0
    move-object v6, v0

    .line 24
    goto :goto_1

    .line 25
    :catch_0
    move-exception p1

    .line 26
    sget-object v1, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 27
    .line 28
    const-string v2, "Failed to resolve host name"

    .line 29
    .line 30
    invoke-interface {v1, v2, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :goto_1
    sget-object p1, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 35
    .line 36
    invoke-interface {p1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    new-instance v0, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string v1, "Remote host is "

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-interface {p1, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    if-nez p5, :cond_2

    .line 63
    .line 64
    iget-object v3, p0, LLb/f0;->h:LLb/b;

    .line 65
    .line 66
    invoke-virtual {p0}, LLb/f0;->getContext()Ldb/d;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {p3}, LBb/f;->k1()[B

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    move-object v5, p2

    .line 75
    move v8, p4

    .line 76
    invoke-interface/range {v3 .. v8}, LLb/b;->X(Ldb/d;Ljava/lang/String;Ljava/lang/String;[BZ)LLb/G;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    return-object p1

    .line 81
    :cond_2
    :try_start_1
    new-instance p1, LLb/f0$b;

    .line 82
    .line 83
    move-object v3, p1

    .line 84
    move-object v4, p0

    .line 85
    move-object v5, p2

    .line 86
    move-object v7, p3

    .line 87
    move v8, p4

    .line 88
    invoke-direct/range {v3 .. v8}, LLb/f0$b;-><init>(LLb/f0;Ljava/lang/String;Ljava/lang/String;LBb/f;Z)V

    .line 89
    .line 90
    .line 91
    invoke-static {p5, p1}, Ljavax/security/auth/Subject;->doAs(Ljavax/security/auth/Subject;Ljava/security/PrivilegedExceptionAction;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p1, LLb/G;
    :try_end_1
    .catch Ljava/security/PrivilegedActionException; {:try_start_1 .. :try_end_1} :catch_1

    .line 96
    .line 97
    return-object p1

    .line 98
    :catch_1
    move-exception p1

    .line 99
    invoke-virtual {p1}, Ljava/security/PrivilegedActionException;->getException()Ljava/lang/Exception;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    instance-of p2, p2, LLb/O;

    .line 104
    .line 105
    if-eqz p2, :cond_3

    .line 106
    .line 107
    invoke-virtual {p1}, Ljava/security/PrivilegedActionException;->getException()Ljava/lang/Exception;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, LLb/O;

    .line 112
    .line 113
    throw p1

    .line 114
    :cond_3
    new-instance p2, LLb/O;

    .line 115
    .line 116
    const-string p3, "Unexpected exception during context initialization"

    .line 117
    .line 118
    invoke-direct {p2, p3, p1}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    throw p2
.end method

.method public finalize()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/f0;->isConnected()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LLb/f0;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    cmp-long v4, v0, v2

    .line 16
    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    sget-object v0, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 20
    .line 21
    const-string v1, "Session was not properly released"

    .line 22
    .line 23
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public g()LLb/b;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/f0;->h:LLb/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public getContext()Ldb/d;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/f0;->d:LLb/h0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/h0;->getContext()Ldb/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i()Llb/i;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/f0;->n:Llb/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, LLb/f0;->d:LLb/h0;

    .line 7
    .line 8
    invoke-virtual {v0}, LLb/h0;->G1()Llb/i;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public i0(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/d;",
            ">(",
            "Llb/c;",
            "TT;",
            "Ljava/util/Set<",
            "LLb/B;",
            ">;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    const-string v0, "\\IPC$"

    .line 2
    .line 3
    invoke-virtual {p0}, LLb/f0;->s()LLb/h0;

    .line 4
    .line 5
    .line 6
    move-result-object v7

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    :try_start_0
    invoke-interface {p2}, LOb/e;->e0()V

    .line 10
    .line 11
    .line 12
    iget-boolean v1, p0, LLb/f0;->j:Z

    .line 13
    .line 14
    invoke-interface {p2, v1}, Llb/b;->u(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto/16 :goto_7

    .line 20
    .line 21
    :cond_0
    :goto_0
    const/4 v8, 0x0

    .line 22
    :try_start_1
    sget-object v1, LLb/B;->b:LLb/B;

    .line 23
    .line 24
    invoke-interface {p3, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    const-wide/16 v1, -0x1

    .line 31
    .line 32
    iput-wide v1, p0, LLb/f0;->e:J

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :catchall_1
    move-exception p2

    .line 36
    goto/16 :goto_6

    .line 37
    .line 38
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 39
    .line 40
    .line 41
    move-result-wide v1

    .line 42
    iget-object v3, p0, LLb/f0;->g:Ldb/d;

    .line 43
    .line 44
    invoke-interface {v3}, Ldb/d;->b()Ldb/i;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-interface {v3}, Ldb/i;->w()I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    int-to-long v3, v3

    .line 53
    add-long/2addr v1, v3

    .line 54
    iput-wide v1, p0, LLb/f0;->e:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 55
    .line 56
    :goto_1
    :try_start_2
    invoke-virtual {p0, p1, p2}, LLb/f0;->p0(Llb/c;Llb/b;)Llb/b;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Llb/d;
    :try_end_2
    .catch Ljava/security/GeneralSecurityException; {:try_start_2 .. :try_end_2} :catch_4
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 61
    .line 62
    if-eqz v1, :cond_3

    .line 63
    .line 64
    :try_start_3
    invoke-interface {v1}, LOb/e;->n0()Z

    .line 65
    .line 66
    .line 67
    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 68
    if-eqz v2, :cond_3

    .line 69
    .line 70
    :try_start_4
    invoke-interface {p1, v8}, Llb/b;->Y(Llb/i;)V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 74
    .line 75
    .line 76
    move-result-wide p1

    .line 77
    iget-object p3, p0, LLb/f0;->g:Ldb/d;

    .line 78
    .line 79
    invoke-interface {p3}, Ldb/d;->b()Ldb/i;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    invoke-interface {p3}, Ldb/i;->w()I

    .line 84
    .line 85
    .line 86
    move-result p3

    .line 87
    int-to-long v2, p3

    .line 88
    add-long/2addr p1, v2

    .line 89
    iput-wide p1, p0, LLb/f0;->e:J
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 90
    .line 91
    if-eqz v7, :cond_2

    .line 92
    .line 93
    invoke-virtual {v7}, LOb/f;->close()V

    .line 94
    .line 95
    .line 96
    :cond_2
    return-object v1

    .line 97
    :cond_3
    :try_start_5
    instance-of v1, p1, Lqb/B;

    .line 98
    .line 99
    if-eqz v1, :cond_4

    .line 100
    .line 101
    move-object v1, p1

    .line 102
    check-cast v1, Lqb/B;

    .line 103
    .line 104
    iget-object v2, p0, LLb/f0;->f:Ljava/lang/String;

    .line 105
    .line 106
    if-eqz v2, :cond_4

    .line 107
    .line 108
    invoke-virtual {v1}, Lpb/c;->getPath()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-virtual {v2, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-eqz v2, :cond_4

    .line 117
    .line 118
    new-instance v2, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 121
    .line 122
    .line 123
    const-string v3, "\\\\"

    .line 124
    .line 125
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    iget-object v3, p0, LLb/f0;->f:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {v1, v0}, Lpb/c;->setPath(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    :cond_4
    iget-wide v0, p0, LLb/f0;->m:J

    .line 144
    .line 145
    invoke-interface {p1, v0, v1}, Llb/b;->P(J)V

    .line 146
    .line 147
    .line 148
    iget v0, p0, LLb/f0;->b:I

    .line 149
    .line 150
    invoke-interface {p1, v0}, Llb/b;->G(I)V

    .line 151
    .line 152
    .line 153
    invoke-interface {p1}, Llb/b;->getDigest()Llb/i;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    if-nez v0, :cond_5

    .line 158
    .line 159
    invoke-virtual {p0}, LLb/f0;->i()Llb/i;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-interface {p1, v0}, Llb/b;->Y(Llb/i;)V

    .line 164
    .line 165
    .line 166
    :cond_5
    instance-of v0, p1, Llb/g;

    .line 167
    .line 168
    if-eqz v0, :cond_6

    .line 169
    .line 170
    move-object v0, p1

    .line 171
    check-cast v0, Llb/g;

    .line 172
    .line 173
    move-object v1, p1

    .line 174
    check-cast v1, Llb/g;

    .line 175
    .line 176
    invoke-virtual {p0}, LLb/f0;->m()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    invoke-virtual {p0}, LLb/f0;->p()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-interface {v0}, Llb/g;->F()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-interface {v1, v2, v3, v0}, Llb/g;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 189
    .line 190
    .line 191
    :cond_6
    :try_start_6
    sget-object v0, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 192
    .line 193
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    if-eqz v1, :cond_7

    .line 198
    .line 199
    new-instance v1, Ljava/lang/StringBuilder;

    .line 200
    .line 201
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 202
    .line 203
    .line 204
    const-string v2, "Request "

    .line 205
    .line 206
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V
    :try_end_6
    .catch LLb/d; {:try_start_6 .. :try_end_6} :catch_1
    .catch LLb/O; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 217
    .line 218
    .line 219
    goto :goto_2

    .line 220
    :catch_0
    move-exception p3

    .line 221
    goto/16 :goto_4

    .line 222
    .line 223
    :catch_1
    move-exception p2

    .line 224
    goto/16 :goto_5

    .line 225
    .line 226
    :cond_7
    :goto_2
    :try_start_7
    iget-object v1, p0, LLb/f0;->d:LLb/h0;

    .line 227
    .line 228
    invoke-virtual {v1, p1, p2, p3}, LLb/h0;->z2(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;

    .line 229
    .line 230
    .line 231
    move-result-object p2
    :try_end_7
    .catch LLb/O; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 232
    :try_start_8
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 233
    .line 234
    .line 235
    move-result p3

    .line 236
    if-eqz p3, :cond_8

    .line 237
    .line 238
    new-instance p3, Ljava/lang/StringBuilder;

    .line 239
    .line 240
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 241
    .line 242
    .line 243
    const-string v1, "Response "

    .line 244
    .line 245
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object p3

    .line 255
    invoke-interface {v0, p3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V
    :try_end_8
    .catch LLb/d; {:try_start_8 .. :try_end_8} :catch_1
    .catch LLb/O; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 256
    .line 257
    .line 258
    :cond_8
    :try_start_9
    invoke-interface {p1, v8}, Llb/b;->Y(Llb/i;)V

    .line 259
    .line 260
    .line 261
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 262
    .line 263
    .line 264
    move-result-wide v0

    .line 265
    iget-object p1, p0, LLb/f0;->g:Ldb/d;

    .line 266
    .line 267
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    invoke-interface {p1}, Ldb/i;->w()I

    .line 272
    .line 273
    .line 274
    move-result p1

    .line 275
    int-to-long v2, p1

    .line 276
    add-long/2addr v0, v2

    .line 277
    iput-wide v0, p0, LLb/f0;->e:J
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 278
    .line 279
    if-eqz v7, :cond_9

    .line 280
    .line 281
    invoke-virtual {v7}, LOb/f;->close()V

    .line 282
    .line 283
    .line 284
    :cond_9
    return-object p2

    .line 285
    :catch_2
    move-exception v0

    .line 286
    :try_start_a
    invoke-virtual {v0}, LLb/O;->c()I

    .line 287
    .line 288
    .line 289
    move-result v1

    .line 290
    const v2, -0x3ffffca4    # -2.000205f

    .line 291
    .line 292
    .line 293
    const v3, -0x3ffffdfd    # -2.0001228f

    .line 294
    .line 295
    .line 296
    if-eq v1, v2, :cond_a

    .line 297
    .line 298
    invoke-virtual {v0}, LLb/O;->c()I

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    if-ne v1, v3, :cond_c

    .line 303
    .line 304
    :cond_a
    invoke-virtual {v7}, LLb/h0;->o()Z

    .line 305
    .line 306
    .line 307
    move-result v1

    .line 308
    if-eqz v1, :cond_c

    .line 309
    .line 310
    invoke-virtual {v0}, LLb/O;->c()I

    .line 311
    .line 312
    .line 313
    move-result v1
    :try_end_a
    .catch LLb/d; {:try_start_a .. :try_end_a} :catch_1
    .catch LLb/O; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 314
    if-ne v1, v3, :cond_b

    .line 315
    .line 316
    :try_start_b
    sget-object v1, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 317
    .line 318
    const-string v2, "Got NT_STATUS_USER_SESSION_DELETED, disconnecting transport"

    .line 319
    .line 320
    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    iget-object v1, p0, LLb/f0;->d:LLb/h0;

    .line 324
    .line 325
    const/4 v2, 0x1

    .line 326
    invoke-virtual {v1, v2}, LOb/f;->g(Z)Z
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_3
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 327
    .line 328
    .line 329
    goto :goto_3

    .line 330
    :catch_3
    move-exception v1

    .line 331
    :try_start_c
    sget-object v2, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 332
    .line 333
    const-string v3, "Got NT_STATUS_USER_SESSION_DELETED, disconnected transport with error"

    .line 334
    .line 335
    invoke-interface {v2, v3, v1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 336
    .line 337
    .line 338
    :cond_b
    :goto_3
    sget-object v1, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 339
    .line 340
    const-string v2, "Session expired, trying reauth"

    .line 341
    .line 342
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 343
    .line 344
    .line 345
    iget-object v3, p0, LLb/f0;->o:Ljava/lang/String;

    .line 346
    .line 347
    move-object v1, p0

    .line 348
    move-object v2, v7

    .line 349
    move-object v4, p1

    .line 350
    move-object v5, p2

    .line 351
    move-object v6, p3

    .line 352
    invoke-virtual/range {v1 .. v6}, LLb/f0;->a0(LLb/h0;Ljava/lang/String;Llb/c;Llb/b;Ljava/util/Set;)Llb/b;

    .line 353
    .line 354
    .line 355
    move-result-object p3

    .line 356
    check-cast p3, Llb/d;
    :try_end_c
    .catch LLb/d; {:try_start_c .. :try_end_c} :catch_1
    .catch LLb/O; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 357
    .line 358
    :try_start_d
    invoke-interface {p1, v8}, Llb/b;->Y(Llb/i;)V

    .line 359
    .line 360
    .line 361
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 362
    .line 363
    .line 364
    move-result-wide p1

    .line 365
    iget-object v0, p0, LLb/f0;->g:Ldb/d;

    .line 366
    .line 367
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    invoke-interface {v0}, Ldb/i;->w()I

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    int-to-long v0, v0

    .line 376
    add-long/2addr p1, v0

    .line 377
    iput-wide p1, p0, LLb/f0;->e:J
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 378
    .line 379
    invoke-virtual {v7}, LOb/f;->close()V

    .line 380
    .line 381
    .line 382
    return-object p3

    .line 383
    :cond_c
    :try_start_e
    throw v0
    :try_end_e
    .catch LLb/d; {:try_start_e .. :try_end_e} :catch_1
    .catch LLb/O; {:try_start_e .. :try_end_e} :catch_0
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 384
    :goto_4
    :try_start_f
    sget-object v0, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 385
    .line 386
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 387
    .line 388
    .line 389
    move-result v1

    .line 390
    if-eqz v1, :cond_d

    .line 391
    .line 392
    const-string v1, "Send failed"

    .line 393
    .line 394
    invoke-interface {v0, v1, p3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 395
    .line 396
    .line 397
    new-instance v1, Ljava/lang/StringBuilder;

    .line 398
    .line 399
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 400
    .line 401
    .line 402
    const-string v2, "Request: "

    .line 403
    .line 404
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 405
    .line 406
    .line 407
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    new-instance v1, Ljava/lang/StringBuilder;

    .line 418
    .line 419
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 420
    .line 421
    .line 422
    const-string v2, "Response: "

    .line 423
    .line 424
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 425
    .line 426
    .line 427
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 428
    .line 429
    .line 430
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object p2

    .line 434
    invoke-interface {v0, p2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    :cond_d
    throw p3

    .line 438
    :goto_5
    sget-object p3, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 439
    .line 440
    invoke-interface {p3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 441
    .line 442
    .line 443
    move-result v0

    .line 444
    if-eqz v0, :cond_e

    .line 445
    .line 446
    new-instance v0, Ljava/lang/StringBuilder;

    .line 447
    .line 448
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 449
    .line 450
    .line 451
    const-string v1, "Have referral "

    .line 452
    .line 453
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 454
    .line 455
    .line 456
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 457
    .line 458
    .line 459
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v0

    .line 463
    invoke-interface {p3, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    :cond_e
    throw p2

    .line 467
    :catch_4
    move-exception p2

    .line 468
    new-instance p3, LLb/O;

    .line 469
    .line 470
    const-string v0, "Session setup failed"

    .line 471
    .line 472
    invoke-direct {p3, v0, p2}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 473
    .line 474
    .line 475
    throw p3
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    .line 476
    :goto_6
    :try_start_10
    invoke-interface {p1, v8}, Llb/b;->Y(Llb/i;)V

    .line 477
    .line 478
    .line 479
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 480
    .line 481
    .line 482
    move-result-wide v0

    .line 483
    iget-object p1, p0, LLb/f0;->g:Ldb/d;

    .line 484
    .line 485
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 486
    .line 487
    .line 488
    move-result-object p1

    .line 489
    invoke-interface {p1}, Ldb/i;->w()I

    .line 490
    .line 491
    .line 492
    move-result p1

    .line 493
    int-to-long v2, p1

    .line 494
    add-long/2addr v0, v2

    .line 495
    iput-wide v0, p0, LLb/f0;->e:J

    .line 496
    .line 497
    throw p2
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    .line 498
    :goto_7
    :try_start_11
    throw p1
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_2

    .line 499
    :catchall_2
    move-exception p2

    .line 500
    if-eqz v7, :cond_f

    .line 501
    .line 502
    :try_start_12
    invoke-virtual {v7}, LOb/f;->close()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_3

    .line 503
    .line 504
    .line 505
    goto :goto_8

    .line 506
    :catchall_3
    move-exception p3

    .line 507
    invoke-virtual {p1, p3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 508
    .line 509
    .line 510
    :cond_f
    :goto_8
    throw p2
.end method

.method public isConnected()Z
    .locals 2

    .line 1
    iget-object v0, p0, LLb/f0;->d:LLb/h0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/h0;->W0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LLb/f0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x2

    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    return v0
.end method

.method public j()Ljava/lang/Long;
    .locals 5

    .line 1
    iget-wide v0, p0, LLb/f0;->e:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-lez v4, :cond_0

    .line 8
    .line 9
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    return-object v0
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;)LLb/o0;
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "IPC$"

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, LLb/f0;->c:Ljava/util/List;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, LLb/f0;->c:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, LLb/o0;

    .line 25
    .line 26
    invoke-virtual {v2, p1, p2}, LLb/o0;->J(Ljava/lang/String;Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    invoke-virtual {v2}, LLb/o0;->c()LLb/o0;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    monitor-exit v0

    .line 37
    return-object p1

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    new-instance v1, LLb/o0;

    .line 41
    .line 42
    invoke-direct {v1, p0, p1, p2}, LLb/o0;-><init>(LLb/f0;Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, LLb/o0;->c()LLb/o0;

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, LLb/f0;->c:Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    monitor-exit v0

    .line 54
    return-object v1

    .line 55
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    throw p1
.end method

.method public final m()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/f0;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final p()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/f0;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public p0(Llb/c;Llb/b;)Llb/b;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/b;",
            ">(",
            "Llb/c;",
            "TT;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;,
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/f0;->s()LLb/h0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 6
    :goto_0
    :try_start_1
    iget-object v1, p0, LLb/f0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_2

    .line 15
    .line 16
    iget-object v1, p0, LLb/f0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 19
    .line 20
    .line 21
    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    const/4 v2, 0x2

    .line 23
    if-eq v1, v2, :cond_1

    .line 24
    .line 25
    const/4 v2, 0x3

    .line 26
    if-ne v1, v2, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    :try_start_2
    iget-object v1, p0, LLb/f0;->d:LLb/h0;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto/16 :goto_5

    .line 37
    .line 38
    :catch_0
    move-exception p1

    .line 39
    :try_start_3
    new-instance p2, LLb/O;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-direct {p2, v1, p1}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    throw p2

    .line 49
    :cond_1
    :goto_1
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 50
    invoke-virtual {v0}, LOb/f;->close()V

    .line 51
    .line 52
    .line 53
    return-object p2

    .line 54
    :cond_2
    :try_start_4
    invoke-virtual {v0}, LLb/h0;->S2()Z

    .line 55
    .line 56
    .line 57
    sget-object v1, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 58
    .line 59
    invoke-interface {v1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_3

    .line 64
    .line 65
    new-instance v4, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v5, "sessionSetup: "

    .line 71
    .line 72
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget-object v5, p0, LLb/f0;->h:LLb/b;

    .line 76
    .line 77
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    invoke-interface {v1, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :catchall_1
    move-exception p1

    .line 89
    goto :goto_4

    .line 90
    :catch_1
    move-exception p1

    .line 91
    goto :goto_3

    .line 92
    :cond_3
    :goto_2
    iput v2, p0, LLb/f0;->b:I

    .line 93
    .line 94
    invoke-virtual {v0}, LLb/h0;->o()Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_4

    .line 99
    .line 100
    iget-object v1, p0, LLb/f0;->o:Ljava/lang/String;

    .line 101
    .line 102
    check-cast p1, Lvb/c;

    .line 103
    .line 104
    invoke-virtual {p0, v0, v1, p1, p2}, LLb/f0;->y0(LLb/h0;Ljava/lang/String;Lvb/c;Llb/b;)Llb/b;

    .line 105
    .line 106
    .line 107
    move-result-object p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 108
    :try_start_5
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 109
    .line 110
    .line 111
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 112
    invoke-virtual {v0}, LOb/f;->close()V

    .line 113
    .line 114
    .line 115
    return-object p1

    .line 116
    :cond_4
    :try_start_6
    iget-object v1, p0, LLb/f0;->o:Ljava/lang/String;

    .line 117
    .line 118
    check-cast p1, Lpb/c;

    .line 119
    .line 120
    move-object v4, p2

    .line 121
    check-cast v4, Lpb/c;

    .line 122
    .line 123
    invoke-virtual {p0, v0, v1, p1, v4}, LLb/f0;->t0(LLb/h0;Ljava/lang/String;Lpb/c;Lpb/c;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 124
    .line 125
    .line 126
    :try_start_7
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 127
    .line 128
    .line 129
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 130
    invoke-virtual {v0}, LOb/f;->close()V

    .line 131
    .line 132
    .line 133
    return-object p2

    .line 134
    :goto_3
    :try_start_8
    sget-object p2, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 135
    .line 136
    const-string v1, "Session setup failed"

    .line 137
    .line 138
    invoke-interface {p2, v1, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 139
    .line 140
    .line 141
    iget-object p2, p0, LLb/f0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 142
    .line 143
    invoke-virtual {p2, v3, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 144
    .line 145
    .line 146
    move-result p2

    .line 147
    if-eqz p2, :cond_5

    .line 148
    .line 149
    invoke-virtual {p0, v3, v3}, LLb/f0;->J(ZZ)Z

    .line 150
    .line 151
    .line 152
    :cond_5
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 153
    :goto_4
    :try_start_9
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 154
    .line 155
    .line 156
    throw p1

    .line 157
    :goto_5
    monitor-exit v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 158
    :try_start_a
    throw p1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 159
    :catchall_2
    move-exception p1

    .line 160
    :try_start_b
    throw p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 161
    :catchall_3
    move-exception p2

    .line 162
    if-eqz v0, :cond_6

    .line 163
    .line 164
    :try_start_c
    invoke-virtual {v0}, LOb/f;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 165
    .line 166
    .line 167
    goto :goto_6

    .line 168
    :catchall_4
    move-exception v0

    .line 169
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 170
    .line 171
    .line 172
    :cond_6
    :goto_6
    throw p2
.end method

.method public release()V
    .locals 6

    .line 1
    iget-object v0, p0, LLb/f0;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sget-object v2, LLb/f0;->r:Lorg/slf4j/Logger;

    .line 8
    .line 9
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v4, "Release session "

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v4, " "

    .line 29
    .line 30
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    const-wide/16 v3, 0x0

    .line 44
    .line 45
    cmp-long v5, v0, v3

    .line 46
    .line 47
    if-nez v5, :cond_3

    .line 48
    .line 49
    invoke-interface {v2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    new-instance v0, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v1, "Usage dropped to zero, release connection "

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    iget-object v1, p0, LLb/f0;->d:LLb/h0;

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-interface {v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :cond_1
    monitor-enter p0

    .line 78
    :try_start_0
    iget-object v0, p0, LLb/f0;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 79
    .line 80
    const/4 v1, 0x1

    .line 81
    const/4 v2, 0x0

    .line 82
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_2

    .line 87
    .line 88
    iget-object v0, p0, LLb/f0;->d:LLb/h0;

    .line 89
    .line 90
    invoke-virtual {v0}, LOb/f;->release()V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :catchall_0
    move-exception v0

    .line 95
    goto :goto_1

    .line 96
    :cond_2
    :goto_0
    monitor-exit p0

    .line 97
    goto :goto_2

    .line 98
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    throw v0

    .line 100
    :cond_3
    if-ltz v5, :cond_4

    .line 101
    .line 102
    :goto_2
    return-void

    .line 103
    :cond_4
    new-instance v0, Ldb/x;

    .line 104
    .line 105
    const-string v1, "Usage count dropped below zero"

    .line 106
    .line 107
    invoke-direct {v0, v1}, Ldb/x;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw v0
.end method

.method public s()LLb/h0;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/f0;->d:LLb/h0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/h0;->y0()LLb/h0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public t()[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/f0;->i:[B

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ldb/e;

    .line 7
    .line 8
    const-string v1, "No session key available"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final t0(LLb/h0;Ljava/lang/String;Lpb/c;Lpb/c;)V
    .locals 28
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;,
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    move-object/from16 v7, p0

    move-object/from16 v8, p1

    const/4 v9, 0x0

    .line 2
    new-array v0, v9, [B

    .line 3
    invoke-virtual/range {p1 .. p1}, LLb/h0;->H1()Llb/m;

    move-result-object v1

    move-object v10, v1

    check-cast v10, Lqb/n;

    .line 4
    iget-object v1, v7, LLb/f0;->h:LLb/b;

    invoke-interface {v1}, Ldb/j;->c()Z

    move-result v1

    const/16 v12, 0xa

    move-object v13, v0

    move v14, v1

    const/4 v1, 0x0

    const/16 v15, 0xa

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    .line 5
    :goto_0
    const-string v6, "Signing required but no session key available"

    const/16 v0, 0x14

    if-eq v15, v12, :cond_19

    if-ne v15, v0, :cond_18

    .line 6
    iget-object v0, v7, LLb/f0;->h:LLb/b;

    invoke-interface {v0}, LLb/b;->p()Ljavax/security/auth/Subject;

    move-result-object v3

    if-nez v14, :cond_0

    .line 7
    invoke-virtual {v10}, Lqb/n;->a1()I

    move-result v0

    and-int/lit8 v0, v0, 0x4

    if-eqz v0, :cond_0

    const/16 v25, 0x1

    goto :goto_1

    :cond_0
    const/16 v25, 0x0

    .line 8
    :goto_1
    const-string v2, "Unexpected exception during context initialization"

    if-nez v1, :cond_3

    .line 9
    invoke-virtual/range {p0 .. p0}, LLb/f0;->p()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    .line 10
    invoke-virtual/range {p1 .. p1}, LLb/h0;->getRemoteAddress()Ldb/b;

    move-result-object v0

    invoke-interface {v0}, Ldb/b;->e()Ljava/lang/String;

    move-result-object v1

    .line 11
    :try_start_0
    invoke-virtual/range {p1 .. p1}, LLb/h0;->getRemoteAddress()Ldb/b;

    move-result-object v0

    invoke-interface {v0}, Ldb/b;->f()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    .line 12
    sget-object v4, LLb/f0;->r:Lorg/slf4j/Logger;

    const-string v5, "Failed to resolve host name"

    invoke-interface {v4, v5, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object v0, v1

    .line 13
    :cond_1
    :goto_2
    sget-object v1, LLb/f0;->r:Lorg/slf4j/Logger;

    invoke-interface {v1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    move-result v4

    if-eqz v4, :cond_2

    .line 14
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Remote host is "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    :cond_2
    if-nez v3, :cond_4

    .line 15
    iget-object v1, v7, LLb/f0;->h:LLb/b;

    invoke-virtual/range {p0 .. p0}, LLb/f0;->getContext()Ldb/d;

    move-result-object v20

    invoke-virtual {v10}, Lqb/n;->e1()Lqb/b;

    move-result-object v4

    iget-object v4, v4, Lqb/b;->r:[B

    move-object/from16 v19, v1

    move-object/from16 v21, p2

    move-object/from16 v22, v0

    move-object/from16 v23, v4

    move/from16 v24, v25

    invoke-interface/range {v19 .. v24}, LLb/b;->X(Ldb/d;Ljava/lang/String;Ljava/lang/String;[BZ)LLb/G;

    move-result-object v1

    :cond_3
    move-object v11, v2

    move-object v12, v3

    move-object/from16 v26, v6

    goto :goto_4

    .line 16
    :cond_4
    :try_start_1
    new-instance v5, LLb/f0$c;
    :try_end_1
    .catch Ljava/security/PrivilegedActionException; {:try_start_1 .. :try_end_1} :catch_2

    move-object v1, v5

    move-object v4, v2

    move-object/from16 v2, p0

    move-object v12, v3

    move-object/from16 v3, p2

    move-object v11, v4

    move-object v4, v0

    move-object v0, v5

    move-object v5, v10

    move-object/from16 v26, v6

    move/from16 v6, v25

    :try_start_2
    invoke-direct/range {v1 .. v6}, LLb/f0$c;-><init>(LLb/f0;Ljava/lang/String;Ljava/lang/String;Lqb/n;Z)V

    invoke-static {v12, v0}, Ljavax/security/auth/Subject;->doAs(Ljavax/security/auth/Subject;Ljava/security/PrivilegedExceptionAction;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, LLb/G;
    :try_end_2
    .catch Ljava/security/PrivilegedActionException; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_4

    :catch_1
    move-exception v0

    goto :goto_3

    :catch_2
    move-exception v0

    move-object v11, v2

    .line 17
    :goto_3
    invoke-virtual {v0}, Ljava/security/PrivilegedActionException;->getException()Ljava/lang/Exception;

    move-result-object v1

    instance-of v1, v1, LLb/O;

    if-eqz v1, :cond_5

    .line 18
    invoke-virtual {v0}, Ljava/security/PrivilegedActionException;->getException()Ljava/lang/Exception;

    move-result-object v0

    check-cast v0, LLb/O;

    throw v0

    .line 19
    :cond_5
    new-instance v1, LLb/O;

    invoke-direct {v1, v11, v0}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    .line 20
    :goto_4
    sget-object v0, LLb/f0;->r:Lorg/slf4j/Logger;

    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    move-result v2

    if-eqz v2, :cond_6

    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    :cond_6
    if-eqz v12, :cond_8

    .line 22
    :try_start_3
    new-instance v2, LLb/f0$d;

    invoke-direct {v2, v7, v1, v13}, LLb/f0$d;-><init>(LLb/f0;LLb/G;[B)V

    invoke-static {v12, v2}, Ljavax/security/auth/Subject;->doAs(Ljavax/security/auth/Subject;Ljava/security/PrivilegedExceptionAction;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B
    :try_end_3
    .catch Ljava/security/PrivilegedActionException; {:try_start_3 .. :try_end_3} :catch_4
    .catch LLb/O; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_6

    :catch_3
    move-exception v0

    const/4 v4, 0x1

    goto/16 :goto_f

    :catch_4
    move-exception v0

    .line 23
    :try_start_4
    invoke-virtual {v0}, Ljava/security/PrivilegedActionException;->getException()Ljava/lang/Exception;

    move-result-object v1

    instance-of v1, v1, LLb/O;

    if-eqz v1, :cond_7

    .line 24
    invoke-virtual {v0}, Ljava/security/PrivilegedActionException;->getException()Ljava/lang/Exception;

    move-result-object v0

    check-cast v0, LLb/O;

    throw v0

    .line 25
    :cond_7
    new-instance v1, LLb/O;

    invoke-direct {v1, v11, v0}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :cond_8
    if-nez v13, :cond_9

    const/4 v2, 0x0

    goto :goto_5

    .line 26
    :cond_9
    array-length v2, v13

    :goto_5
    invoke-interface {v1, v13, v9, v2}, LLb/G;->k([BII)[B

    move-result-object v2
    :try_end_4
    .catch LLb/O; {:try_start_4 .. :try_end_4} :catch_3

    :goto_6
    if-eqz v2, :cond_12

    .line 27
    new-instance v3, Lqb/x;

    invoke-virtual/range {p0 .. p0}, LLb/f0;->getContext()Ldb/d;

    move-result-object v4

    const/4 v5, 0x0

    invoke-direct {v3, v4, v10, v5, v2}, Lqb/x;-><init>(Ldb/d;Lqb/n;Lpb/c;Ljava/lang/Object;)V

    .line 28
    invoke-virtual/range {p0 .. p0}, LLb/f0;->i()Llb/i;

    move-result-object v2

    invoke-virtual {v3, v2}, Lpb/c;->Y(Llb/i;)V

    if-eqz v25, :cond_b

    .line 29
    invoke-interface {v1}, LLb/G;->e()Z

    move-result v2

    if-eqz v2, :cond_b

    invoke-virtual/range {p0 .. p0}, LLb/f0;->H()Z

    move-result v2

    if-eqz v2, :cond_b

    .line 30
    invoke-interface {v1}, LLb/G;->i()[B

    move-result-object v0

    if-eqz v0, :cond_a

    .line 31
    new-instance v2, Lpb/b;

    invoke-direct {v2, v0}, Lpb/b;-><init>([B)V

    invoke-virtual {v3, v2}, Lpb/c;->Y(Llb/i;)V

    .line 32
    :cond_a
    iput-object v0, v7, LLb/f0;->i:[B

    goto :goto_7

    .line 33
    :cond_b
    const-string v2, "Not yet initializing signing"

    invoke-interface {v0, v2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 34
    :goto_7
    new-instance v2, Lqb/y;

    invoke-virtual/range {p0 .. p0}, LLb/f0;->getContext()Ldb/d;

    move-result-object v0

    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    move-result-object v0

    const/4 v4, 0x0

    invoke-direct {v2, v0, v4}, Lqb/y;-><init>(Ldb/i;Lpb/c;)V

    const/4 v4, 0x1

    .line 35
    invoke-virtual {v2, v4}, Lpb/c;->u(Z)V

    .line 36
    invoke-virtual/range {p0 .. p0}, LLb/f0;->u()I

    move-result v0

    invoke-virtual {v3, v0}, Lpb/c;->G(I)V

    .line 37
    invoke-virtual {v7, v9}, LLb/f0;->S0(I)V

    .line 38
    :try_start_5
    invoke-virtual {v8, v3, v2}, LLb/h0;->x2(Llb/c;Llb/d;)Llb/d;
    :try_end_5
    .catch LLb/K; {:try_start_5 .. :try_end_5} :catch_7
    .catch LLb/O; {:try_start_5 .. :try_end_5} :catch_5

    goto :goto_9

    :catch_5
    move-exception v0

    move-object v5, v0

    .line 39
    invoke-virtual {v5}, LLb/O;->c()I

    move-result v0

    const v6, -0x3ffffff3    # -2.000003f

    if-ne v0, v6, :cond_c

    .line 40
    new-instance v0, LLb/K;

    const-string v6, "Login failed"

    invoke-direct {v0, v6, v5}, LLb/K;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object/from16 v16, v0

    goto :goto_8

    :cond_c
    move-object/from16 v16, v5

    .line 41
    :goto_8
    :try_start_6
    invoke-virtual {v8, v4}, LOb/f;->g(Z)Z
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_6

    goto :goto_9

    :catch_6
    move-exception v0

    move-object v5, v0

    .line 42
    sget-object v0, LLb/f0;->r:Lorg/slf4j/Logger;

    const-string v6, "Failed to disconnect transport"

    invoke-interface {v0, v6, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 43
    :goto_9
    invoke-virtual/range {p0 .. p0}, LLb/f0;->b()Ldb/i;

    move-result-object v0

    invoke-interface {v0}, Ldb/i;->z()Z

    move-result v0

    if-nez v0, :cond_e

    invoke-virtual {v2}, Lqb/y;->h1()Z

    move-result v0

    if-eqz v0, :cond_e

    iget-object v0, v7, LLb/f0;->h:LLb/b;

    .line 44
    invoke-interface {v0}, Ldb/j;->d()Z

    move-result v0

    if-nez v0, :cond_e

    iget-object v0, v7, LLb/f0;->h:LLb/b;

    invoke-interface {v0}, Ldb/j;->c()Z

    move-result v0

    if-eqz v0, :cond_d

    goto :goto_a

    .line 45
    :cond_d
    new-instance v0, LLb/K;

    const v2, -0x3fffff93    # -2.000026f

    invoke-direct {v0, v2}, LLb/K;-><init>(I)V

    throw v0

    .line 46
    :cond_e
    :goto_a
    iget-object v0, v7, LLb/f0;->h:LLb/b;

    invoke-interface {v0}, Ldb/j;->c()Z

    move-result v0

    if-nez v0, :cond_f

    invoke-virtual {v2}, Lqb/y;->h1()Z

    move-result v0

    if-eqz v0, :cond_f

    const/4 v14, 0x1

    :cond_f
    if-nez v16, :cond_11

    .line 47
    invoke-virtual {v2}, Lpb/c;->y0()I

    move-result v0

    invoke-virtual {v7, v0}, LLb/f0;->S0(I)V

    .line 48
    invoke-virtual {v3}, Lpb/c;->q0()Lpb/b;

    move-result-object v0

    if-eqz v0, :cond_10

    .line 49
    sget-object v0, LLb/f0;->r:Lorg/slf4j/Logger;

    const-string v4, "Setting digest"

    invoke-interface {v0, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 50
    invoke-virtual {v3}, Lpb/c;->q0()Lpb/b;

    move-result-object v0

    invoke-virtual {v7, v0}, LLb/f0;->B0(Llb/i;)V

    .line 51
    :cond_10
    invoke-virtual {v2}, Lqb/y;->d1()[B

    move-result-object v0

    move-object/from16 v17, v3

    move-object/from16 v27, v2

    move-object v2, v0

    move-object/from16 v0, v27

    goto :goto_b

    .line 52
    :cond_11
    throw v16

    :catch_7
    move-exception v0

    move-object v1, v0

    .line 53
    throw v1

    :cond_12
    move-object/from16 v0, v18

    .line 54
    :goto_b
    invoke-interface {v1}, LLb/G;->e()Z

    move-result v3

    if-eqz v3, :cond_17

    .line 55
    sget-object v3, LLb/f0;->r:Lorg/slf4j/Logger;

    const-string v4, "Context is established"

    invoke-interface {v3, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 56
    invoke-interface {v1}, LLb/G;->h()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v7, v3}, LLb/f0;->I0(Ljava/lang/String;)V

    .line 57
    invoke-interface {v1}, LLb/G;->i()[B

    move-result-object v3

    iput-object v3, v7, LLb/f0;->i:[B

    if-eqz v17, :cond_13

    .line 58
    invoke-virtual/range {v17 .. v17}, Lpb/c;->q0()Lpb/b;

    move-result-object v3

    if-eqz v3, :cond_13

    .line 59
    invoke-virtual/range {v17 .. v17}, Lpb/c;->q0()Lpb/b;

    move-result-object v3

    invoke-virtual {v7, v3}, LLb/f0;->B0(Llb/i;)V

    goto :goto_d

    :cond_13
    if-nez v14, :cond_16

    .line 60
    invoke-virtual/range {p0 .. p0}, LLb/f0;->H()Z

    move-result v3

    if-eqz v3, :cond_16

    .line 61
    invoke-interface {v1}, LLb/G;->i()[B

    move-result-object v3

    if-eqz v3, :cond_14

    if-eqz v0, :cond_14

    .line 62
    new-instance v4, Lpb/b;

    const/4 v5, 0x2

    invoke-direct {v4, v3, v5}, Lpb/b;-><init>([BI)V

    invoke-virtual {v7, v4}, LLb/f0;->B0(Llb/i;)V

    goto :goto_c

    .line 63
    :cond_14
    invoke-virtual/range {p1 .. p1}, LLb/h0;->getContext()Ldb/d;

    move-result-object v4

    invoke-interface {v4}, Ldb/d;->b()Ldb/i;

    move-result-object v4

    invoke-interface {v4}, Ldb/i;->d()Z

    move-result v4

    if-nez v4, :cond_15

    .line 64
    :goto_c
    iput-object v3, v7, LLb/f0;->i:[B

    goto :goto_d

    .line 65
    :cond_15
    new-instance v0, LLb/O;

    move-object/from16 v3, v26

    invoke-direct {v0, v3}, LLb/O;-><init>(Ljava/lang/String;)V

    throw v0

    .line 66
    :cond_16
    :goto_d
    invoke-virtual {v7, v0}, LLb/f0;->P0(Lqb/y;)V

    move-object/from16 v15, p3

    move-object/from16 v4, p4

    move-object/from16 v18, v0

    move-object v13, v2

    const/4 v0, 0x0

    :goto_e
    const/4 v12, 0x0

    goto/16 :goto_18

    :cond_17
    move-object/from16 v4, p4

    move-object/from16 v18, v0

    move-object v13, v2

    move v0, v15

    const/4 v12, 0x0

    move-object/from16 v15, p3

    goto/16 :goto_18

    .line 67
    :goto_f
    :try_start_7
    sget-object v1, LLb/f0;->r:Lorg/slf4j/Logger;

    const-string v2, "Exception during SSP authentication"

    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 68
    invoke-virtual {v8, v4}, LOb/f;->g(Z)Z
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_8

    goto :goto_10

    .line 69
    :catch_8
    sget-object v1, LLb/f0;->r:Lorg/slf4j/Logger;

    const-string v2, "Disconnect failed"

    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 70
    :goto_10
    invoke-virtual {v7, v9}, LLb/f0;->S0(I)V

    .line 71
    throw v0

    .line 72
    :cond_18
    new-instance v0, LLb/O;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Unexpected session setup state: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_19
    move-object v3, v6

    const v2, -0x3fffff93    # -2.000026f

    const/4 v4, 0x1

    const/high16 v5, -0x80000000

    .line 73
    invoke-virtual {v8, v5}, LLb/h0;->r(I)Z

    move-result v5

    if-eqz v5, :cond_1a

    .line 74
    sget-object v2, LLb/f0;->r:Lorg/slf4j/Logger;

    const-string v3, "Extended security negotiated"

    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    move-object/from16 v15, p3

    move-object/from16 v4, p4

    goto :goto_e

    .line 75
    :cond_1a
    invoke-virtual/range {p0 .. p0}, LLb/f0;->getContext()Ldb/d;

    move-result-object v0

    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    move-result-object v0

    invoke-interface {v0}, Ldb/i;->x()Z

    move-result v0

    if-nez v0, :cond_29

    .line 76
    sget-object v0, LLb/f0;->r:Lorg/slf4j/Logger;

    const-string v5, "Performing legacy session setup"

    invoke-interface {v0, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 77
    iget-object v5, v7, LLb/f0;->h:LLb/b;

    instance-of v6, v5, LLb/z;

    if-eqz v6, :cond_28

    .line 78
    check-cast v5, LLb/z;

    .line 79
    new-instance v6, Lqb/x;

    invoke-virtual/range {p0 .. p0}, LLb/f0;->getContext()Ldb/d;

    move-result-object v11

    invoke-virtual/range {p0 .. p0}, LLb/f0;->g()LLb/b;

    move-result-object v12

    move-object/from16 v15, p3

    invoke-direct {v6, v11, v10, v15, v12}, Lqb/x;-><init>(Ldb/d;Lqb/n;Lpb/c;Ljava/lang/Object;)V

    .line 80
    invoke-virtual/range {p0 .. p0}, LLb/f0;->i()Llb/i;

    move-result-object v11

    invoke-virtual {v6, v11}, Lpb/c;->Y(Llb/i;)V

    .line 81
    new-instance v11, Lqb/y;

    invoke-virtual/range {p0 .. p0}, LLb/f0;->getContext()Ldb/d;

    move-result-object v12

    invoke-interface {v12}, Ldb/d;->b()Ldb/i;

    move-result-object v12

    move-object/from16 v4, p4

    invoke-direct {v11, v12, v4}, Lqb/y;-><init>(Ldb/i;Lpb/c;)V

    .line 82
    invoke-virtual {v11, v9}, Lpb/c;->u(Z)V

    if-nez v14, :cond_1f

    .line 83
    invoke-virtual/range {p0 .. p0}, LLb/f0;->H()Z

    move-result v12

    if-eqz v12, :cond_1f

    .line 84
    invoke-virtual/range {p0 .. p0}, LLb/f0;->getContext()Ldb/d;

    move-result-object v12

    invoke-static {v12, v5}, LLb/f0;->C(Ldb/d;LLb/z;)Z

    move-result v12

    if-eqz v12, :cond_1d

    .line 85
    invoke-virtual/range {p0 .. p0}, LLb/f0;->getContext()Ldb/d;

    move-result-object v0

    invoke-interface {v0}, Ldb/d;->k()Ldb/d;

    move-result-object v0

    invoke-virtual {v8, v0}, LLb/h0;->R1(Ldb/d;)LLb/f0;

    move-result-object v5

    .line 86
    :try_start_8
    invoke-virtual/range {p0 .. p0}, LLb/f0;->getContext()Ldb/d;

    move-result-object v0

    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    move-result-object v0

    invoke-interface {v0}, Ldb/i;->w0()Ljava/lang/String;

    move-result-object v0

    const/4 v12, 0x0

    invoke-virtual {v5, v0, v12}, LLb/f0;->k(Ljava/lang/String;Ljava/lang/String;)LLb/o0;

    move-result-object v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 87
    :try_start_9
    invoke-virtual {v2, v12, v12}, LLb/o0;->p0(Llb/c;Llb/d;)Llb/d;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 88
    :try_start_a
    invoke-virtual {v2}, LLb/o0;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    invoke-virtual {v5}, LLb/f0;->close()V

    goto :goto_14

    :catchall_0
    move-exception v0

    move-object v1, v0

    goto :goto_12

    :catchall_1
    move-exception v0

    move-object v1, v0

    .line 89
    :try_start_b
    throw v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    :catchall_2
    move-exception v0

    move-object v3, v0

    if-eqz v2, :cond_1b

    .line 90
    :try_start_c
    invoke-virtual {v2}, LLb/o0;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    goto :goto_11

    :catchall_3
    move-exception v0

    move-object v2, v0

    :try_start_d
    invoke-virtual {v1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_1b
    :goto_11
    throw v3
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 91
    :goto_12
    :try_start_e
    throw v1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    :catchall_4
    move-exception v0

    move-object v2, v0

    if-eqz v5, :cond_1c

    .line 92
    :try_start_f
    invoke-virtual {v5}, LLb/f0;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    goto :goto_13

    :catchall_5
    move-exception v0

    move-object v3, v0

    invoke-virtual {v1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_1c
    :goto_13
    throw v2

    :cond_1d
    const/4 v12, 0x0

    .line 93
    const-string v2, "Initialize signing"

    invoke-interface {v0, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 94
    invoke-virtual/range {p0 .. p0}, LLb/f0;->getContext()Ldb/d;

    move-result-object v0

    invoke-virtual {v10}, Lqb/n;->e1()Lqb/b;

    move-result-object v2

    iget-object v2, v2, Lqb/b;->r:[B

    invoke-virtual {v5, v0, v2}, LLb/z;->j(Ldb/d;[B)[B

    move-result-object v0

    if-eqz v0, :cond_1e

    .line 95
    new-instance v2, Lpb/b;

    invoke-direct {v2, v0, v9}, Lpb/b;-><init>([BZ)V

    invoke-virtual {v6, v2}, Lpb/c;->Y(Llb/i;)V

    goto :goto_14

    .line 96
    :cond_1e
    new-instance v0, LLb/O;

    const-string v1, "Need a signature key but the server did not provide one"

    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1f
    const/4 v12, 0x0

    .line 97
    :goto_14
    :try_start_10
    invoke-virtual {v8, v6, v11}, LLb/h0;->x2(Llb/c;Llb/d;)Llb/d;
    :try_end_10
    .catch LLb/K; {:try_start_10 .. :try_end_10} :catch_a
    .catch LLb/O; {:try_start_10 .. :try_end_10} :catch_9

    goto :goto_15

    :catch_9
    move-exception v0

    move-object/from16 v16, v0

    .line 98
    :goto_15
    invoke-virtual/range {p0 .. p0}, LLb/f0;->b()Ldb/i;

    move-result-object v0

    invoke-interface {v0}, Ldb/i;->z()Z

    move-result v0

    if-nez v0, :cond_21

    invoke-virtual {v11}, Lqb/y;->h1()Z

    move-result v0

    if-eqz v0, :cond_21

    .line 99
    invoke-virtual {v10}, Lqb/n;->e1()Lqb/b;

    move-result-object v0

    iget v0, v0, Lqb/b;->i:I

    if-eqz v0, :cond_21

    iget-object v0, v7, LLb/f0;->h:LLb/b;

    .line 100
    invoke-interface {v0}, Ldb/j;->d()Z

    move-result v0

    if-nez v0, :cond_21

    iget-object v0, v7, LLb/f0;->h:LLb/b;

    invoke-interface {v0}, Ldb/j;->c()Z

    move-result v0

    if-eqz v0, :cond_20

    goto :goto_16

    .line 101
    :cond_20
    new-instance v0, LLb/K;

    const v1, -0x3fffff93    # -2.000026f

    invoke-direct {v0, v1}, LLb/K;-><init>(I)V

    throw v0

    .line 102
    :cond_21
    :goto_16
    iget-object v0, v7, LLb/f0;->h:LLb/b;

    invoke-interface {v0}, Ldb/j;->c()Z

    move-result v0

    if-nez v0, :cond_22

    invoke-virtual {v11}, Lqb/y;->h1()Z

    move-result v0

    if-eqz v0, :cond_22

    const/4 v14, 0x1

    :cond_22
    if-nez v16, :cond_27

    .line 103
    invoke-virtual {v11}, Lpb/c;->y0()I

    move-result v0

    invoke-virtual {v7, v0}, LLb/f0;->S0(I)V

    .line 104
    invoke-virtual {v6}, Lpb/c;->q0()Lpb/b;

    move-result-object v0

    if-eqz v0, :cond_23

    .line 105
    invoke-virtual {v6}, Lpb/c;->q0()Lpb/b;

    move-result-object v0

    invoke-virtual {v7, v0}, LLb/f0;->B0(Llb/i;)V

    goto :goto_17

    :cond_23
    if-nez v14, :cond_25

    .line 106
    invoke-virtual/range {p0 .. p0}, LLb/f0;->H()Z

    move-result v0

    if-nez v0, :cond_24

    goto :goto_17

    .line 107
    :cond_24
    new-instance v0, LLb/O;

    invoke-direct {v0, v3}, LLb/O;-><init>(Ljava/lang/String;)V

    throw v0

    .line 108
    :cond_25
    :goto_17
    invoke-virtual {v7, v11}, LLb/f0;->P0(Lqb/y;)V

    move-object/from16 v17, v6

    move-object/from16 v18, v11

    const/4 v0, 0x0

    :goto_18
    if-nez v0, :cond_26

    return-void

    :cond_26
    move v15, v0

    const/16 v12, 0xa

    goto/16 :goto_0

    .line 109
    :cond_27
    throw v16

    :catch_a
    move-exception v0

    move-object v1, v0

    .line 110
    throw v1

    .line 111
    :cond_28
    new-instance v0, LLb/K;

    const-string v1, "Incompatible credentials"

    invoke-direct {v0, v1}, LLb/K;-><init>(Ljava/lang/String;)V

    throw v0

    .line 112
    :cond_29
    new-instance v0, LLb/O;

    const-string v1, "Server does not supported extended security"

    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SmbSession[credentials="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LLb/f0;->g:Ldb/d;

    .line 12
    .line 13
    invoke-interface {v1}, Ldb/d;->getCredentials()Ldb/j;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, ",targetHost="

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LLb/f0;->p:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, ",targetDomain="

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, LLb/f0;->o:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, ",uid="

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget v1, p0, LLb/f0;->b:I

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v1, ",connectionState="

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget-object v1, p0, LLb/f0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v1, ",usage="

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    iget-object v1, p0, LLb/f0;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 68
    .line 69
    .line 70
    move-result-wide v1

    .line 71
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v1, "]"

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    return-object v0
.end method

.method public u()I
    .locals 1

    .line 1
    iget v0, p0, LLb/f0;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public final y0(LLb/h0;Ljava/lang/String;Lvb/c;Llb/b;)Llb/b;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/b;",
            ">(",
            "LLb/h0;",
            "Ljava/lang/String;",
            "Lvb/c<",
            "*>;TT;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;,
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    move-object/from16 v7, p0

    move-object/from16 v8, p1

    .line 2
    invoke-virtual/range {p1 .. p1}, LLb/h0;->H1()Llb/m;

    move-result-object v0

    move-object v9, v0

    check-cast v9, LBb/f;

    .line 3
    invoke-virtual {v9}, LBb/f;->k1()[B

    move-result-object v0

    .line 4
    invoke-virtual {v9}, LBb/f;->l1()I

    move-result v1

    const/4 v2, 0x2

    and-int/2addr v1, v2

    const/4 v10, 0x1

    if-nez v1, :cond_1

    invoke-virtual/range {p1 .. p1}, LLb/h0;->h()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/16 v18, 0x1

    goto :goto_1

    :cond_1
    :goto_0
    const/16 v18, 0x2

    .line 5
    :goto_1
    iget-object v1, v7, LLb/f0;->h:LLb/b;

    invoke-interface {v1}, Ldb/j;->c()Z

    move-result v1

    .line 6
    invoke-virtual {v9}, LBb/f;->q()Ldb/n;

    move-result-object v2

    sget-object v3, Ldb/n;->h:Ldb/n;

    invoke-virtual {v2, v3}, Ldb/n;->a(Ldb/n;)Z

    move-result v19

    const/4 v15, 0x0

    if-eqz v19, :cond_2

    .line 7
    invoke-virtual/range {p1 .. p1}, LLb/h0;->J1()[B

    move-result-object v2

    goto :goto_2

    :cond_2
    move-object v2, v15

    :goto_2
    iput-object v2, v7, LLb/f0;->q:[B

    if-eqz v2, :cond_3

    .line 8
    sget-object v2, LLb/f0;->r:Lorg/slf4j/Logger;

    invoke-interface {v2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    move-result v3

    if-eqz v3, :cond_3

    .line 9
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Initial session preauth hash "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v7, LLb/f0;->q:[B

    invoke-static {v4}, LNb/e;->e([B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    :cond_3
    const-wide/16 v2, 0x0

    move/from16 v20, v1

    move-wide v13, v2

    move-object v1, v15

    move-object v11, v1

    move-object/from16 v21, v11

    .line 10
    :goto_3
    iget-object v2, v7, LLb/f0;->h:LLb/b;

    invoke-interface {v2}, LLb/b;->p()Ljavax/security/auth/Subject;

    move-result-object v12

    if-nez v1, :cond_4

    xor-int/lit8 v5, v20, 0x1

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object v4, v9

    move-object v6, v12

    .line 11
    invoke-virtual/range {v1 .. v6}, LLb/f0;->e(LLb/h0;Ljava/lang/String;LBb/f;ZLjavax/security/auth/Subject;)LLb/G;

    move-result-object v1

    .line 12
    :cond_4
    invoke-static {v1, v0, v12}, LLb/f0;->f(LLb/G;[BLjavax/security/auth/Subject;)[B

    move-result-object v17

    const/4 v2, 0x0

    if-eqz v17, :cond_d

    .line 13
    new-instance v3, LDb/c;

    invoke-virtual/range {p0 .. p0}, LLb/f0;->getContext()Ldb/d;

    move-result-object v12

    invoke-virtual {v9}, LBb/f;->g1()I

    move-result v0

    const-wide/16 v4, 0x0

    move-object v11, v3

    move-wide/from16 v22, v13

    move/from16 v13, v18

    move v14, v0

    move-object v6, v15

    move-wide v15, v4

    invoke-direct/range {v11 .. v17}, LDb/c;-><init>(Ldb/d;IIJ[B)V

    move-wide/from16 v4, v22

    .line 14
    invoke-virtual {v3, v4, v5}, Lvb/b;->P(J)V

    .line 15
    invoke-virtual {v3}, Lvb/b;->H()V

    const v11, -0x3fffffea    # -2.0000052f

    .line 16
    :try_start_0
    sget-object v0, LLb/B;->d:LLb/B;

    invoke-static {v0}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    move-result-object v0

    invoke-virtual {v8, v3, v6, v0}, LLb/h0;->z2(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;

    move-result-object v0

    check-cast v0, LDb/d;

    .line 17
    invoke-virtual {v0}, Lvb/b;->F0()J

    move-result-wide v13
    :try_end_0
    .catch LLb/K; {:try_start_0 .. :try_end_0} :catch_1
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :catch_0
    move-exception v0

    goto :goto_4

    :catch_1
    move-exception v0

    goto/16 :goto_8

    .line 18
    :goto_4
    invoke-virtual {v3}, Lvb/c;->E0()Lvb/d;

    move-result-object v12

    check-cast v12, LDb/d;

    .line 19
    invoke-virtual {v0}, LLb/O;->c()I

    move-result v13

    const v14, -0x3ffffff3    # -2.000003f

    if-eq v13, v14, :cond_c

    .line 20
    invoke-virtual {v12}, Lvb/d;->n0()Z

    move-result v13

    if-eqz v13, :cond_b

    invoke-virtual {v12}, Lvb/d;->D()Z

    move-result v13

    if-nez v13, :cond_b

    invoke-virtual {v12}, Lvb/b;->G0()I

    move-result v13

    if-eqz v13, :cond_5

    .line 21
    invoke-virtual {v12}, Lvb/b;->G0()I

    move-result v13

    if-ne v13, v11, :cond_b

    :cond_5
    move-object/from16 v21, v0

    move-wide v13, v4

    move-object v0, v12

    .line 22
    :goto_5
    invoke-virtual/range {p0 .. p0}, LLb/f0;->b()Ldb/i;

    move-result-object v4

    invoke-interface {v4}, Ldb/i;->z()Z

    move-result v4

    if-nez v4, :cond_7

    invoke-virtual {v0}, LDb/d;->d1()Z

    move-result v4

    if-eqz v4, :cond_7

    iget-object v4, v7, LLb/f0;->h:LLb/b;

    .line 23
    invoke-interface {v4}, Ldb/j;->d()Z

    move-result v4

    if-nez v4, :cond_7

    iget-object v4, v7, LLb/f0;->h:LLb/b;

    invoke-interface {v4}, Ldb/j;->c()Z

    move-result v4

    if-eqz v4, :cond_6

    goto :goto_6

    .line 24
    :cond_6
    new-instance v0, LLb/K;

    const v1, -0x3fffff93    # -2.000026f

    invoke-direct {v0, v1}, LLb/K;-><init>(I)V

    throw v0

    .line 25
    :cond_7
    :goto_6
    iget-object v4, v7, LLb/f0;->h:LLb/b;

    invoke-interface {v4}, Ldb/j;->c()Z

    move-result v4

    if-nez v4, :cond_8

    invoke-virtual {v0}, LDb/d;->d1()Z

    move-result v4

    if-eqz v4, :cond_8

    const/16 v20, 0x1

    .line 26
    :cond_8
    invoke-virtual {v0}, LDb/d;->c1()I

    move-result v4

    and-int/lit8 v4, v4, 0x4

    if-nez v4, :cond_a

    if-eqz v19, :cond_9

    .line 27
    invoke-virtual {v3}, Lvb/b;->N()[B

    move-result-object v3

    .line 28
    array-length v4, v3

    iget-object v5, v7, LLb/f0;->q:[B

    invoke-virtual {v8, v3, v2, v4, v5}, LLb/h0;->B0([BII[B)[B

    move-result-object v3

    iput-object v3, v7, LLb/f0;->q:[B

    .line 29
    invoke-virtual {v0}, Lvb/b;->G0()I

    move-result v3

    if-ne v3, v11, :cond_9

    .line 30
    invoke-virtual {v0}, Lvb/b;->N()[B

    move-result-object v3

    .line 31
    array-length v4, v3

    iget-object v5, v7, LLb/f0;->q:[B

    invoke-virtual {v8, v3, v2, v4, v5}, LLb/h0;->B0([BII[B)[B

    move-result-object v3

    iput-object v3, v7, LLb/f0;->q:[B

    .line 32
    :cond_9
    invoke-virtual {v0}, LDb/d;->b1()[B

    move-result-object v3

    move-object v11, v0

    move-object v0, v3

    :goto_7
    move/from16 v3, v20

    goto :goto_9

    .line 33
    :cond_a
    new-instance v0, LLb/q0;

    const-string v1, "Server requires encryption, not yet supported."

    invoke-direct {v0, v1}, LLb/q0;-><init>(Ljava/lang/String;)V

    throw v0

    .line 34
    :cond_b
    throw v0

    .line 35
    :cond_c
    new-instance v1, LLb/K;

    const-string v2, "Login failed"

    invoke-direct {v1, v2, v0}, LLb/K;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    .line 36
    :goto_8
    throw v0

    :cond_d
    move-wide v4, v13

    move-object v6, v15

    move-object/from16 v0, v17

    goto :goto_7

    .line 37
    :goto_9
    invoke-interface {v1}, LLb/G;->e()Z

    move-result v4

    if-eqz v4, :cond_1b

    .line 38
    sget-object v0, LLb/f0;->r:Lorg/slf4j/Logger;

    const-string v4, "Context is established"

    invoke-interface {v0, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 39
    invoke-interface {v1}, LLb/G;->h()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v7, v4}, LLb/f0;->I0(Ljava/lang/String;)V

    .line 40
    invoke-interface {v1}, LLb/G;->i()[B

    move-result-object v4

    if-eqz v4, :cond_e

    const/16 v5, 0x10

    .line 41
    new-array v12, v5, [B

    .line 42
    array-length v13, v4

    invoke-static {v5, v13}, Ljava/lang/Math;->min(II)I

    move-result v5

    invoke-static {v4, v2, v12, v2, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 43
    iput-object v12, v7, LLb/f0;->i:[B

    :cond_e
    if-eqz v11, :cond_f

    .line 44
    invoke-virtual {v11}, Lvb/d;->Z0()Z

    move-result v4

    if-eqz v4, :cond_f

    goto :goto_a

    :cond_f
    const/4 v10, 0x0

    :goto_a
    if-nez v3, :cond_17

    .line 45
    invoke-virtual/range {p0 .. p0}, LLb/f0;->H()Z

    move-result v4

    if-nez v4, :cond_10

    if-eqz v10, :cond_17

    .line 46
    :cond_10
    invoke-interface {v1}, LLb/G;->i()[B

    move-result-object v1

    if-eqz v1, :cond_15

    if-eqz v11, :cond_15

    .line 47
    iget-object v1, v7, LLb/f0;->q:[B

    if-eqz v1, :cond_11

    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    move-result v1

    if-eqz v1, :cond_11

    .line 48
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Final preauth integrity hash "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v7, LLb/f0;->q:[B

    invoke-static {v3}, LNb/e;->e([B)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 49
    :cond_11
    new-instance v0, Lvb/i;

    iget-object v1, v7, LLb/f0;->i:[B

    invoke-virtual {v9}, LBb/f;->h1()I

    move-result v3

    iget-object v4, v7, LLb/f0;->q:[B

    invoke-direct {v0, v1, v3, v4}, Lvb/i;-><init>([BI[B)V

    .line 50
    invoke-virtual {v9}, LBb/f;->q()Ldb/n;

    move-result-object v1

    sget-object v3, Ldb/n;->f:Ldb/n;

    invoke-virtual {v1, v3}, Ldb/n;->a(Ldb/n;)Z

    move-result v1

    if-nez v1, :cond_12

    invoke-virtual {v11}, Lvb/d;->Z0()Z

    move-result v1

    if-eqz v1, :cond_13

    .line 51
    :cond_12
    invoke-virtual {v11, v0}, Lvb/b;->Y(Llb/i;)V

    .line 52
    invoke-virtual {v11}, Lvb/b;->N()[B

    move-result-object v1

    .line 53
    array-length v3, v1

    invoke-virtual {v11, v1, v2, v3}, Lvb/d;->y([BII)Z

    move-result v1

    if-eqz v1, :cond_14

    .line 54
    :cond_13
    invoke-virtual {v7, v0}, LLb/f0;->B0(Llb/i;)V

    goto :goto_b

    .line 55
    :cond_14
    new-instance v0, LLb/O;

    const-string v1, "Signature validation failed"

    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    throw v0

    .line 56
    :cond_15
    invoke-virtual/range {p1 .. p1}, LLb/h0;->getContext()Ldb/d;

    move-result-object v0

    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    move-result-object v0

    invoke-interface {v0}, Ldb/i;->d()Z

    move-result v0

    if-nez v0, :cond_16

    goto :goto_b

    .line 57
    :cond_16
    new-instance v0, LLb/O;

    const-string v1, "Signing enabled but no session key available"

    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    throw v0

    .line 58
    :cond_17
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    move-result v1

    if-eqz v1, :cond_18

    .line 59
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "No digest setup "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, " B "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p0 .. p0}, LLb/f0;->H()Z

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 60
    :cond_18
    :goto_b
    invoke-virtual {v7, v11}, LLb/f0;->N0(LDb/d;)V

    if-nez v21, :cond_1a

    if-eqz v11, :cond_19

    .line 61
    invoke-virtual {v11}, Lvb/d;->e()Llb/d;

    move-result-object v15

    goto :goto_c

    :cond_19
    move-object v15, v6

    :goto_c
    return-object v15

    .line 62
    :cond_1a
    throw v21

    :cond_1b
    move/from16 v20, v3

    move-object v15, v6

    goto/16 :goto_3
.end method
