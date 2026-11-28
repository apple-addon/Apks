.class public Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hierynomus/smbj/auth/Authenticator;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hierynomus/smbj/auth/SpnegoAuthenticator$Factory;
    }
.end annotation


# static fields
.field private static final logger:Lorg/slf4j/Logger;


# instance fields
.field private gssContext:Lorg/ietf/jgss/GSSContext;

.field private gssContextConfig:Lcom/hierynomus/smbj/GSSContextConfig;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;->logger:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;Lcom/hierynomus/smbj/auth/GSSAuthenticationContext;[BLcom/hierynomus/smbj/session/Session;)Lcom/hierynomus/smbj/auth/AuthenticateResponse;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;->authenticateSession(Lcom/hierynomus/smbj/auth/GSSAuthenticationContext;[BLcom/hierynomus/smbj/session/Session;)Lcom/hierynomus/smbj/auth/AuthenticateResponse;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private adjustSessionKeyLength([B)[B
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/16 v2, 0x10

    .line 4
    .line 5
    if-le v0, v2, :cond_0

    .line 6
    .line 7
    invoke-static {p1, v1, v2}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    array-length v0, p1

    .line 13
    if-ge v0, v2, :cond_1

    .line 14
    .line 15
    new-array v0, v2, [B

    .line 16
    .line 17
    array-length v2, p1

    .line 18
    invoke-static {p1, v1, v0, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 19
    .line 20
    .line 21
    array-length p1, p1

    .line 22
    const/16 v2, 0xf

    .line 23
    .line 24
    invoke-static {v0, p1, v2, v1}, Ljava/util/Arrays;->fill([BIIB)V

    .line 25
    .line 26
    .line 27
    move-object p1, v0

    .line 28
    :cond_1
    :goto_0
    return-object p1
.end method

.method private authenticateSession(Lcom/hierynomus/smbj/auth/GSSAuthenticationContext;[BLcom/hierynomus/smbj/session/Session;)Lcom/hierynomus/smbj/auth/AuthenticateResponse;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 1
    :try_start_0
    sget-object v0, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;->logger:Lorg/slf4j/Logger;

    .line 2
    .line 3
    const-string v1, "Authenticating {} on {} using SPNEGO"

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/hierynomus/smbj/auth/AuthenticationContext;->getUsername()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {p3}, Lcom/hierynomus/smbj/session/Session;->getConnection()Lcom/hierynomus/smbj/connection/Connection;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v3}, Lcom/hierynomus/smbj/connection/Connection;->getRemoteHostname()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-interface {v0, v1, v2, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;->gssContext:Lorg/ietf/jgss/GSSContext;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    invoke-static {}, Lorg/ietf/jgss/GSSManager;->getInstance()Lorg/ietf/jgss/GSSManager;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v3, Lorg/ietf/jgss/Oid;

    .line 30
    .line 31
    const-string v4, "1.3.6.1.5.5.2"

    .line 32
    .line 33
    invoke-direct {v3, v4}, Lorg/ietf/jgss/Oid;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v4, "cifs"

    .line 37
    .line 38
    invoke-virtual {p3}, Lcom/hierynomus/smbj/session/Session;->getConnection()Lcom/hierynomus/smbj/connection/Connection;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    invoke-virtual {p3}, Lcom/hierynomus/smbj/connection/Connection;->getRemoteHostname()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    new-instance v5, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v4, "@"

    .line 55
    .line 56
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v5, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    sget-object v4, Lorg/ietf/jgss/GSSName;->NT_HOSTBASED_SERVICE:Lorg/ietf/jgss/Oid;

    .line 67
    .line 68
    invoke-virtual {v1, p3, v4}, Lorg/ietf/jgss/GSSManager;->createName(Ljava/lang/String;Lorg/ietf/jgss/Oid;)Lorg/ietf/jgss/GSSName;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    invoke-virtual {p1}, Lcom/hierynomus/smbj/auth/GSSAuthenticationContext;->getCreds()Lorg/ietf/jgss/GSSCredential;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {v1, p3, v3, p1, v2}, Lorg/ietf/jgss/GSSManager;->createContext(Lorg/ietf/jgss/GSSName;Lorg/ietf/jgss/Oid;Lorg/ietf/jgss/GSSCredential;I)Lorg/ietf/jgss/GSSContext;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iput-object p1, p0, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;->gssContext:Lorg/ietf/jgss/GSSContext;

    .line 81
    .line 82
    iget-object p3, p0, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;->gssContextConfig:Lcom/hierynomus/smbj/GSSContextConfig;

    .line 83
    .line 84
    invoke-virtual {p3}, Lcom/hierynomus/smbj/GSSContextConfig;->isRequestMutualAuth()Z

    .line 85
    .line 86
    .line 87
    move-result p3

    .line 88
    invoke-interface {p1, p3}, Lorg/ietf/jgss/GSSContext;->requestMutualAuth(Z)V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;->gssContext:Lorg/ietf/jgss/GSSContext;

    .line 92
    .line 93
    iget-object p3, p0, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;->gssContextConfig:Lcom/hierynomus/smbj/GSSContextConfig;

    .line 94
    .line 95
    invoke-virtual {p3}, Lcom/hierynomus/smbj/GSSContextConfig;->isRequestCredDeleg()Z

    .line 96
    .line 97
    .line 98
    move-result p3

    .line 99
    invoke-interface {p1, p3}, Lorg/ietf/jgss/GSSContext;->requestCredDeleg(Z)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :catch_0
    move-exception p1

    .line 104
    goto :goto_1

    .line 105
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;->gssContext:Lorg/ietf/jgss/GSSContext;

    .line 106
    .line 107
    array-length p3, p2

    .line 108
    invoke-interface {p1, p2, v2, p3}, Lorg/ietf/jgss/GSSContext;->initSecContext([BII)[B

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-eqz p1, :cond_1

    .line 113
    .line 114
    const-string p2, "Received token: {}"

    .line 115
    .line 116
    invoke-static {p1}, Lcom/hierynomus/protocol/commons/ByteArrayUtils;->printHex([B)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p3

    .line 120
    invoke-interface {v0, p2, p3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_1
    new-instance p2, Lcom/hierynomus/smbj/auth/AuthenticateResponse;

    .line 124
    .line 125
    invoke-direct {p2, p1}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;-><init>([B)V

    .line 126
    .line 127
    .line 128
    iget-object p1, p0, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;->gssContext:Lorg/ietf/jgss/GSSContext;

    .line 129
    .line 130
    invoke-interface {p1}, Lorg/ietf/jgss/GSSContext;->isEstablished()Z

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    if-eqz p1, :cond_2

    .line 135
    .line 136
    iget-object p1, p0, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;->gssContext:Lorg/ietf/jgss/GSSContext;

    .line 137
    .line 138
    invoke-static {p1}, Lcom/hierynomus/smbj/auth/ExtendedGSSContext;->krb5GetSessionKey(Lorg/ietf/jgss/GSSContext;)Ljava/security/Key;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    if-eqz p1, :cond_2

    .line 143
    .line 144
    invoke-interface {p1}, Ljava/security/Key;->getEncoded()[B

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-direct {p0, p1}, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;->adjustSessionKeyLength([B)[B

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p2, p1}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->setSigningKey([B)V
    :try_end_0
    .catch Lorg/ietf/jgss/GSSException; {:try_start_0 .. :try_end_0} :catch_0

    .line 153
    .line 154
    .line 155
    :cond_2
    return-object p2

    .line 156
    :goto_1
    new-instance p2, Lcom/hierynomus/protocol/transport/TransportException;

    .line 157
    .line 158
    invoke-direct {p2, p1}, Lcom/hierynomus/protocol/transport/TransportException;-><init>(Ljava/lang/Throwable;)V

    .line 159
    .line 160
    .line 161
    throw p2
.end method


# virtual methods
.method public authenticate(Lcom/hierynomus/smbj/auth/AuthenticationContext;[BLcom/hierynomus/smbj/session/Session;)Lcom/hierynomus/smbj/auth/AuthenticateResponse;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/hierynomus/smbj/auth/GSSAuthenticationContext;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/hierynomus/smbj/auth/GSSAuthenticationContext;->getSubject()Ljavax/security/auth/Subject;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator$1;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator$1;-><init>(Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;Lcom/hierynomus/smbj/auth/GSSAuthenticationContext;[BLcom/hierynomus/smbj/session/Session;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Ljavax/security/auth/Subject;->doAs(Ljavax/security/auth/Subject;Ljava/security/PrivilegedExceptionAction;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/hierynomus/smbj/auth/AuthenticateResponse;
    :try_end_0
    .catch Ljava/security/PrivilegedActionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    return-object p1

    .line 19
    :catch_0
    move-exception p1

    .line 20
    new-instance p2, Lcom/hierynomus/protocol/transport/TransportException;

    .line 21
    .line 22
    invoke-direct {p2, p1}, Lcom/hierynomus/protocol/transport/TransportException;-><init>(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    throw p2
.end method

.method public init(Lcom/hierynomus/smbj/SmbConfig;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/hierynomus/smbj/SmbConfig;->getClientGSSContextConfig()Lcom/hierynomus/smbj/GSSContextConfig;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator;->gssContextConfig:Lcom/hierynomus/smbj/GSSContextConfig;

    .line 6
    .line 7
    return-void
.end method

.method public supports(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-class v0, Lcom/hierynomus/smbj/auth/GSSAuthenticationContext;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
