.class public LLb/n;
.super LLb/o;
.source "SourceFile"

# interfaces
.implements Ljavax/security/auth/callback/CallbackHandler;
.implements LLb/c0;


# static fields
.field private static final serialVersionUID:J = -0x16e05dff60b8dbecL

.field public static final u:Lorg/slf4j/Logger;


# instance fields
.field public r:Ljava/lang/String;

.field public s:Ljavax/security/auth/Subject;

.field public t:Ljavax/security/auth/login/Configuration;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/n;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/n;->u:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 11
    const-string v0, "jcifs"

    invoke-direct {p0, v0}, LLb/n;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LLb/o;-><init>(Ljavax/security/auth/Subject;)V

    .line 3
    iput-object p1, p0, LLb/n;->r:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 12
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-direct {p0, v0, p1, p2, p3}, LLb/n;-><init>(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, v0, p2, p3, p4}, LLb/o;-><init>(Ljavax/security/auth/Subject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, LLb/n;->r:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "*>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-direct {p0, v0, p2, p3, p4}, LLb/o;-><init>(Ljavax/security/auth/Subject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    const-string p2, "static"

    iput-object p2, p0, LLb/n;->r:Ljava/lang/String;

    .line 10
    new-instance p2, LLb/t0;

    invoke-direct {p2, p1}, LLb/t0;-><init>(Ljava/util/Map;)V

    iput-object p2, p0, LLb/n;->t:Ljavax/security/auth/login/Configuration;

    return-void
.end method

.method public static L(LLb/n;LLb/n;)V
    .locals 1

    .line 1
    invoke-static {p0, p1}, LLb/o;->v(LLb/o;LLb/o;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LLb/n;->r:Ljava/lang/String;

    .line 5
    .line 6
    iput-object v0, p0, LLb/n;->r:Ljava/lang/String;

    .line 7
    .line 8
    iget-object v0, p1, LLb/n;->t:Ljavax/security/auth/login/Configuration;

    .line 9
    .line 10
    iput-object v0, p0, LLb/n;->t:Ljavax/security/auth/login/Configuration;

    .line 11
    .line 12
    iget-object p1, p1, LLb/n;->s:Ljavax/security/auth/Subject;

    .line 13
    .line 14
    iput-object p1, p0, LLb/n;->s:Ljavax/security/auth/Subject;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public D()LLb/b;
    .locals 2

    .line 1
    sget-object v0, LLb/n;->u:Lorg/slf4j/Logger;

    .line 2
    .line 3
    const-string v1, "Renewing credentials"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LLb/n;->s:Ljavax/security/auth/Subject;

    .line 10
    .line 11
    invoke-virtual {p0}, LLb/n;->p()Ljavax/security/auth/Subject;

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public c()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic clone()LLb/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/n;->u()LLb/o;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, LLb/n;->u()LLb/o;

    move-result-object v0

    return-object v0
.end method

.method public d()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic e()LLb/z;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/n;->u()LLb/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public handle([Ljavax/security/auth/callback/Callback;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljavax/security/auth/callback/UnsupportedCallbackException;
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_3

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    sget-object v3, LLb/n;->u:Lorg/slf4j/Logger;

    .line 8
    .line 9
    invoke-interface {v3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    new-instance v4, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v5, "Got callback "

    .line 21
    .line 22
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {v5}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-interface {v3, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    instance-of v3, v2, Ljavax/security/auth/callback/NameCallback;

    .line 44
    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    check-cast v2, Ljavax/security/auth/callback/NameCallback;

    .line 48
    .line 49
    invoke-virtual {p0}, LLb/z;->k()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {p0}, LLb/z;->o()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    if-eqz v4, :cond_2

    .line 58
    .line 59
    if-eqz v3, :cond_2

    .line 60
    .line 61
    new-instance v4, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, LLb/z;->o()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v5, "@"

    .line 74
    .line 75
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {v2, v3}, Ljavax/security/auth/callback/NameCallback;->setName(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_1
    instance-of v3, v2, Ljavax/security/auth/callback/PasswordCallback;

    .line 90
    .line 91
    if-eqz v3, :cond_2

    .line 92
    .line 93
    check-cast v2, Ljavax/security/auth/callback/PasswordCallback;

    .line 94
    .line 95
    invoke-virtual {p0}, LLb/z;->i()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    if-eqz v3, :cond_2

    .line 100
    .line 101
    invoke-virtual {p0}, LLb/z;->i()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-virtual {v3}, Ljava/lang/String;->toCharArray()[C

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v2, v3}, Ljavax/security/auth/callback/PasswordCallback;->setPassword([C)V

    .line 110
    .line 111
    .line 112
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_3
    return-void
.end method

.method public declared-synchronized p()Ljavax/security/auth/Subject;
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LLb/n;->s:Ljavax/security/auth/Subject;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-object v0

    .line 8
    :cond_0
    :try_start_1
    sget-object v0, LLb/n;->u:Lorg/slf4j/Logger;

    .line 9
    .line 10
    const-string v1, "Logging on"

    .line 11
    .line 12
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-super {p0}, LLb/o;->p()Ljavax/security/auth/Subject;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p0, LLb/n;->t:Ljavax/security/auth/login/Configuration;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    new-instance v2, Ljavax/security/auth/login/LoginContext;

    .line 24
    .line 25
    iget-object v3, p0, LLb/n;->r:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v4, p0, LLb/n;->t:Ljavax/security/auth/login/Configuration;

    .line 28
    .line 29
    invoke-direct {v2, v3, v1, p0, v4}, Ljavax/security/auth/login/LoginContext;-><init>(Ljava/lang/String;Ljavax/security/auth/Subject;Ljavax/security/auth/callback/CallbackHandler;Ljavax/security/auth/login/Configuration;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    goto :goto_2

    .line 35
    :catch_0
    move-exception v0

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    if-eqz v1, :cond_2

    .line 38
    .line 39
    new-instance v2, Ljavax/security/auth/login/LoginContext;

    .line 40
    .line 41
    iget-object v3, p0, LLb/n;->r:Ljava/lang/String;

    .line 42
    .line 43
    invoke-direct {v2, v3, v1, p0}, Ljavax/security/auth/login/LoginContext;-><init>(Ljava/lang/String;Ljavax/security/auth/Subject;Ljavax/security/auth/callback/CallbackHandler;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    new-instance v2, Ljavax/security/auth/login/LoginContext;

    .line 48
    .line 49
    iget-object v1, p0, LLb/n;->r:Ljava/lang/String;

    .line 50
    .line 51
    invoke-direct {v2, v1, p0}, Ljavax/security/auth/login/LoginContext;-><init>(Ljava/lang/String;Ljavax/security/auth/callback/CallbackHandler;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    invoke-virtual {v2}, Ljavax/security/auth/login/LoginContext;->login()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2}, Ljavax/security/auth/login/LoginContext;->getSubject()Ljavax/security/auth/Subject;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_3

    .line 66
    .line 67
    new-instance v2, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v3, "Got subject: "

    .line 73
    .line 74
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Ljavax/security/auth/Subject;->getPrincipals()Ljava/util/Set;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-interface {v0, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    :cond_3
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_4

    .line 96
    .line 97
    new-instance v2, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    const-string v3, "Got subject "

    .line 103
    .line 104
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-interface {v0, v2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    :cond_4
    iput-object v1, p0, LLb/n;->s:Ljavax/security/auth/Subject;
    :try_end_1
    .catch Ljavax/security/auth/login/LoginException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 118
    .line 119
    monitor-exit p0

    .line 120
    return-object v1

    .line 121
    :goto_1
    :try_start_2
    sget-object v1, LLb/n;->u:Lorg/slf4j/Logger;

    .line 122
    .line 123
    const-string v2, "Failed to create login context"

    .line 124
    .line 125
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 126
    .line 127
    .line 128
    new-instance v0, Ljavax/security/auth/Subject;

    .line 129
    .line 130
    invoke-direct {v0}, Ljavax/security/auth/Subject;-><init>()V

    .line 131
    .line 132
    .line 133
    iput-object v0, p0, LLb/n;->s:Ljavax/security/auth/Subject;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 134
    .line 135
    monitor-exit p0

    .line 136
    const/4 v0, 0x0

    .line 137
    return-object v0

    .line 138
    :goto_2
    monitor-exit p0

    .line 139
    throw v0
.end method

.method public refresh()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    sget-object v0, LLb/n;->u:Lorg/slf4j/Logger;

    .line 2
    .line 3
    const-string v1, "Refreshing JAAS credentials"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LLb/n;->s:Ljavax/security/auth/Subject;

    .line 10
    .line 11
    return-void
.end method

.method public u()LLb/o;
    .locals 1

    .line 1
    new-instance v0, LLb/n;

    .line 2
    .line 3
    invoke-direct {v0}, LLb/n;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p0}, LLb/n;->L(LLb/n;LLb/n;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method
