.class public LLb/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLb/G;


# static fields
.field public static final d:Lorg/slf4j/Logger;

.field public static final e:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

.field public static final f:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

.field public static final g:[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

.field public static final h:Lorg/ietf/jgss/Oid;

.field public static final i:Lorg/ietf/jgss/Oid;

.field public static final j:Ljava/lang/String; = "com.sun.security.jgss.InquireType"

.field public static final k:Ljava/lang/String; = "com.sun.security.jgss.ExtendedGSSContext"

.field public static final l:Ljava/lang/String; = "com.ibm.security.jgss.InquireType"

.field public static final m:Ljava/lang/String; = "com.ibm.security.jgss.ExtendedGSSContext"

.field public static final n:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final o:Ljava/lang/reflect/Method;

.field public static final p:Ljava/lang/Object;


# instance fields
.field public final a:Lorg/ietf/jgss/GSSContext;

.field public final b:Lorg/ietf/jgss/GSSName;

.field public final c:Lorg/ietf/jgss/GSSName;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    const-string v0, "inquireSecContext"

    .line 2
    .line 3
    const-class v1, LLb/p;

    .line 4
    .line 5
    invoke-static {v1}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sput-object v1, LLb/p;->d:Lorg/slf4j/Logger;

    .line 10
    .line 11
    new-instance v1, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 12
    .line 13
    const-string v2, "1.2.840.113554.1.2.2"

    .line 14
    .line 15
    invoke-direct {v1, v2}, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    sput-object v1, LLb/p;->e:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 19
    .line 20
    new-instance v3, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 21
    .line 22
    const-string v4, "1.2.840.48018.1.2.2"

    .line 23
    .line 24
    invoke-direct {v3, v4}, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sput-object v3, LLb/p;->f:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 28
    .line 29
    const/4 v4, 0x2

    .line 30
    new-array v4, v4, [Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    aput-object v1, v4, v5

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    aput-object v3, v4, v1

    .line 37
    .line 38
    sput-object v4, LLb/p;->g:[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    :try_start_0
    new-instance v4, Lorg/ietf/jgss/Oid;

    .line 42
    .line 43
    const-string v6, "1.2.840.113554.1.2.2.1"

    .line 44
    .line 45
    invoke-direct {v4, v6}, Lorg/ietf/jgss/Oid;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 46
    .line 47
    .line 48
    :try_start_1
    new-instance v6, Lorg/ietf/jgss/Oid;

    .line 49
    .line 50
    invoke-direct {v6, v2}, Lorg/ietf/jgss/Oid;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :catch_0
    move-exception v2

    .line 55
    goto :goto_0

    .line 56
    :catch_1
    move-exception v2

    .line 57
    move-object v4, v3

    .line 58
    :goto_0
    sget-object v6, LLb/p;->d:Lorg/slf4j/Logger;

    .line 59
    .line 60
    const-string v7, "Failed to initialize kerberos OIDs"

    .line 61
    .line 62
    invoke-interface {v6, v7, v2}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    move-object v6, v3

    .line 66
    :goto_1
    sput-object v4, LLb/p;->h:Lorg/ietf/jgss/Oid;

    .line 67
    .line 68
    sput-object v6, LLb/p;->i:Lorg/ietf/jgss/Oid;

    .line 69
    .line 70
    :try_start_2
    const-string v2, "com.sun.security.jgss.ExtendedGSSContext"

    .line 71
    .line 72
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    move-result-object v2
    :try_end_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_a
    .catch Ljava/lang/NoSuchMethodException; {:try_start_2 .. :try_end_2} :catch_9
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_8

    .line 76
    :try_start_3
    const-string v4, "com.sun.security.jgss.InquireType"

    .line 77
    .line 78
    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-static {v4}, LLb/p;->l(Ljava/lang/Class;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v6
    :try_end_3
    .catch Ljava/lang/ClassNotFoundException; {:try_start_3 .. :try_end_3} :catch_7
    .catch Ljava/lang/NoSuchMethodException; {:try_start_3 .. :try_end_3} :catch_6
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_5

    .line 86
    :try_start_4
    new-array v7, v1, [Ljava/lang/Class;

    .line 87
    .line 88
    aput-object v4, v7, v5

    .line 89
    .line 90
    invoke-virtual {v2, v0, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 91
    .line 92
    .line 93
    move-result-object v3
    :try_end_4
    .catch Ljava/lang/ClassNotFoundException; {:try_start_4 .. :try_end_4} :catch_4
    .catch Ljava/lang/NoSuchMethodException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_2

    .line 94
    goto :goto_5

    .line 95
    :catch_2
    move-exception v4

    .line 96
    goto :goto_4

    .line 97
    :catch_3
    move-exception v4

    .line 98
    goto :goto_4

    .line 99
    :catch_4
    move-exception v4

    .line 100
    goto :goto_4

    .line 101
    :catch_5
    move-exception v4

    .line 102
    :goto_2
    move-object v6, v3

    .line 103
    goto :goto_4

    .line 104
    :catch_6
    move-exception v4

    .line 105
    goto :goto_2

    .line 106
    :catch_7
    move-exception v4

    .line 107
    goto :goto_2

    .line 108
    :catch_8
    move-exception v4

    .line 109
    :goto_3
    move-object v2, v3

    .line 110
    move-object v6, v2

    .line 111
    goto :goto_4

    .line 112
    :catch_9
    move-exception v4

    .line 113
    goto :goto_3

    .line 114
    :catch_a
    move-exception v4

    .line 115
    goto :goto_3

    .line 116
    :goto_4
    sget-object v7, LLb/p;->d:Lorg/slf4j/Logger;

    .line 117
    .line 118
    invoke-interface {v7}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 119
    .line 120
    .line 121
    move-result v8

    .line 122
    if-eqz v8, :cond_0

    .line 123
    .line 124
    const-string v8, "Failed to initalize ExtendedGSSContext initializdation for OracleJDK / OpenJDK"

    .line 125
    .line 126
    invoke-interface {v7, v8, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 127
    .line 128
    .line 129
    :cond_0
    :goto_5
    if-eqz v2, :cond_1

    .line 130
    .line 131
    if-eqz v3, :cond_1

    .line 132
    .line 133
    if-nez v6, :cond_2

    .line 134
    .line 135
    :cond_1
    :try_start_5
    const-string v4, "com.ibm.security.jgss.ExtendedGSSContext"

    .line 136
    .line 137
    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    const-string v4, "com.ibm.security.jgss.InquireType"

    .line 142
    .line 143
    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-static {v4}, LLb/p;->l(Ljava/lang/Class;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    new-array v1, v1, [Ljava/lang/Class;

    .line 152
    .line 153
    aput-object v4, v1, v5

    .line 154
    .line 155
    invoke-virtual {v2, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 156
    .line 157
    .line 158
    move-result-object v3
    :try_end_5
    .catch Ljava/lang/ClassNotFoundException; {:try_start_5 .. :try_end_5} :catch_d
    .catch Ljava/lang/NoSuchMethodException; {:try_start_5 .. :try_end_5} :catch_c
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_b

    .line 159
    goto :goto_7

    .line 160
    :catch_b
    move-exception v0

    .line 161
    goto :goto_6

    .line 162
    :catch_c
    move-exception v0

    .line 163
    goto :goto_6

    .line 164
    :catch_d
    move-exception v0

    .line 165
    :goto_6
    sget-object v1, LLb/p;->d:Lorg/slf4j/Logger;

    .line 166
    .line 167
    invoke-interface {v1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    if-eqz v4, :cond_2

    .line 172
    .line 173
    const-string v4, "Failed to initalize ExtendedGSSContext initializdation for IBM JDK"

    .line 174
    .line 175
    invoke-interface {v1, v4, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 176
    .line 177
    .line 178
    :cond_2
    :goto_7
    sput-object v2, LLb/p;->n:Ljava/lang/Class;

    .line 179
    .line 180
    sput-object v3, LLb/p;->o:Ljava/lang/reflect/Method;

    .line 181
    .line 182
    sput-object v6, LLb/p;->p:Ljava/lang/Object;

    .line 183
    .line 184
    if-eqz v2, :cond_3

    .line 185
    .line 186
    if-eqz v3, :cond_3

    .line 187
    .line 188
    if-eqz v6, :cond_3

    .line 189
    .line 190
    sget-object v0, LLb/p;->d:Lorg/slf4j/Logger;

    .line 191
    .line 192
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    if-eqz v1, :cond_3

    .line 197
    .line 198
    new-instance v1, Ljava/lang/StringBuilder;

    .line 199
    .line 200
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 201
    .line 202
    .line 203
    const-string v3, "Found ExtendedGSSContext implementation: "

    .line 204
    .line 205
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    :cond_3
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/ietf/jgss/GSSException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lorg/ietf/jgss/GSSManager;->getInstance()Lorg/ietf/jgss/GSSManager;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, LLb/p;->i:Lorg/ietf/jgss/Oid;

    .line 9
    .line 10
    const-string v2, "@"

    .line 11
    .line 12
    if-eqz p6, :cond_0

    .line 13
    .line 14
    new-instance v3, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p2, "/"

    .line 23
    .line 24
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    sget-object p2, LLb/p;->h:Lorg/ietf/jgss/Oid;

    .line 41
    .line 42
    invoke-virtual {v0, p1, p2, v1}, Lorg/ietf/jgss/GSSManager;->createName(Ljava/lang/String;Lorg/ietf/jgss/Oid;Lorg/ietf/jgss/Oid;)Lorg/ietf/jgss/GSSName;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, LLb/p;->c:Lorg/ietf/jgss/GSSName;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    new-instance p6, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {p6}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {p6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    sget-object p2, Lorg/ietf/jgss/GSSName;->NT_HOSTBASED_SERVICE:Lorg/ietf/jgss/Oid;

    .line 68
    .line 69
    invoke-virtual {v0, p1, p2, v1}, Lorg/ietf/jgss/GSSManager;->createName(Ljava/lang/String;Lorg/ietf/jgss/Oid;Lorg/ietf/jgss/Oid;)Lorg/ietf/jgss/GSSName;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-object p1, p0, LLb/p;->c:Lorg/ietf/jgss/GSSName;

    .line 74
    .line 75
    :goto_0
    sget-object p1, LLb/p;->d:Lorg/slf4j/Logger;

    .line 76
    .line 77
    invoke-interface {p1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-eqz p2, :cond_1

    .line 82
    .line 83
    new-instance p2, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    const-string p6, "Service name is "

    .line 89
    .line 90
    invoke-virtual {p2, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget-object p6, p0, LLb/p;->c:Lorg/ietf/jgss/GSSName;

    .line 94
    .line 95
    invoke-virtual {p2, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    :cond_1
    const/4 p1, 0x1

    .line 106
    if-eqz p3, :cond_2

    .line 107
    .line 108
    sget-object p2, Lorg/ietf/jgss/GSSName;->NT_USER_NAME:Lorg/ietf/jgss/Oid;

    .line 109
    .line 110
    invoke-virtual {v0, p3, p2, v1}, Lorg/ietf/jgss/GSSManager;->createName(Ljava/lang/String;Lorg/ietf/jgss/Oid;Lorg/ietf/jgss/Oid;)Lorg/ietf/jgss/GSSName;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    iput-object p2, p0, LLb/p;->b:Lorg/ietf/jgss/GSSName;

    .line 115
    .line 116
    invoke-virtual {v0, p2, p4, v1, p1}, Lorg/ietf/jgss/GSSManager;->createCredential(Lorg/ietf/jgss/GSSName;ILorg/ietf/jgss/Oid;I)Lorg/ietf/jgss/GSSCredential;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    goto :goto_1

    .line 121
    :cond_2
    const/4 p2, 0x0

    .line 122
    iput-object p2, p0, LLb/p;->b:Lorg/ietf/jgss/GSSName;

    .line 123
    .line 124
    :goto_1
    iget-object p3, p0, LLb/p;->c:Lorg/ietf/jgss/GSSName;

    .line 125
    .line 126
    invoke-virtual {v0, p3, v1, p2, p5}, Lorg/ietf/jgss/GSSManager;->createContext(Lorg/ietf/jgss/GSSName;Lorg/ietf/jgss/Oid;Lorg/ietf/jgss/GSSCredential;I)Lorg/ietf/jgss/GSSContext;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    iput-object p2, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 131
    .line 132
    const/4 p3, 0x0

    .line 133
    invoke-interface {p2, p3}, Lorg/ietf/jgss/GSSContext;->requestAnonymity(Z)V

    .line 134
    .line 135
    .line 136
    invoke-interface {p2, p3}, Lorg/ietf/jgss/GSSContext;->requestSequenceDet(Z)V

    .line 137
    .line 138
    .line 139
    invoke-interface {p2, p3}, Lorg/ietf/jgss/GSSContext;->requestConf(Z)V

    .line 140
    .line 141
    .line 142
    invoke-interface {p2, p3}, Lorg/ietf/jgss/GSSContext;->requestInteg(Z)V

    .line 143
    .line 144
    .line 145
    invoke-interface {p2, p3}, Lorg/ietf/jgss/GSSContext;->requestReplayDet(Z)V

    .line 146
    .line 147
    .line 148
    invoke-interface {p2, p1}, Lorg/ietf/jgss/GSSContext;->requestMutualAuth(Z)V

    .line 149
    .line 150
    .line 151
    invoke-interface {p2, p1}, Lorg/ietf/jgss/GSSContext;->requestCredDeleg(Z)V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public static l(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Enum<",
            "TT;>;>(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const-string v0, "KRB5_GET_SESSION_KEY"

    .line 2
    .line 3
    invoke-static {p0, v0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lorg/ietf/jgss/GSSContext;->getIntegState()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z
    .locals 1

    .line 1
    sget-object v0, LLb/p;->e:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lorg/bouncycastle/asn1/ASN1Primitive;->equals(Lorg/bouncycastle/asn1/ASN1Primitive;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    sget-object v0, LLb/p;->f:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lorg/bouncycastle/asn1/ASN1Primitive;->equals(Lorg/bouncycastle/asn1/ASN1Primitive;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    :goto_1
    return p1
.end method

.method public c([B[B)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 2
    .line 3
    array-length v3, p2

    .line 4
    array-length v6, p1

    .line 5
    new-instance v7, Lorg/ietf/jgss/MessageProp;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v7, v1}, Lorg/ietf/jgss/MessageProp;-><init>(Z)V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    move-object v1, p2

    .line 14
    move-object v4, p1

    .line 15
    invoke-interface/range {v0 .. v7}, Lorg/ietf/jgss/GSSContext;->verifyMIC([BII[BIILorg/ietf/jgss/MessageProp;)V
    :try_end_0
    .catch Lorg/ietf/jgss/GSSException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catch_0
    move-exception p1

    .line 20
    new-instance p2, Ldb/e;

    .line 21
    .line 22
    const-string v0, "Failed to verify MIC"

    .line 23
    .line 24
    invoke-direct {p2, v0, p1}, Ldb/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    throw p2
.end method

.method public d()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public dispose()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-interface {v0}, Lorg/ietf/jgss/GSSContext;->dispose()V
    :try_end_0
    .catch Lorg/ietf/jgss/GSSException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception v0

    .line 10
    new-instance v1, LLb/O;

    .line 11
    .line 12
    const-string v2, "Context disposal failed"

    .line 13
    .line 14
    invoke-direct {v1, v2, v0}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    throw v1

    .line 18
    :cond_0
    :goto_0
    return-void
.end method

.method public e()Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lorg/ietf/jgss/GSSContext;->isEstablished()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public f()[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;
    .locals 1

    .line 1
    sget-object v0, LLb/p;->g:[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 2
    .line 3
    return-object v0
.end method

.method public g(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LLb/p;->b(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public getFlags()I
    .locals 2

    .line 1
    iget-object v0, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lorg/ietf/jgss/GSSContext;->getCredDelegState()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0x80

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    iget-object v1, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 14
    .line 15
    invoke-interface {v1}, Lorg/ietf/jgss/GSSContext;->getMutualAuthState()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    or-int/lit8 v0, v0, 0x40

    .line 22
    .line 23
    :cond_1
    iget-object v1, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 24
    .line 25
    invoke-interface {v1}, Lorg/ietf/jgss/GSSContext;->getReplayDetState()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    or-int/lit8 v0, v0, 0x20

    .line 32
    .line 33
    :cond_2
    iget-object v1, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 34
    .line 35
    invoke-interface {v1}, Lorg/ietf/jgss/GSSContext;->getSequenceDetState()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    or-int/lit8 v0, v0, 0x10

    .line 42
    .line 43
    :cond_3
    iget-object v1, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 44
    .line 45
    invoke-interface {v1}, Lorg/ietf/jgss/GSSContext;->getAnonymityState()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    or-int/lit8 v0, v0, 0x8

    .line 52
    .line 53
    :cond_4
    iget-object v1, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 54
    .line 55
    invoke-interface {v1}, Lorg/ietf/jgss/GSSContext;->getConfState()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_5

    .line 60
    .line 61
    or-int/lit8 v0, v0, 0x4

    .line 62
    .line 63
    :cond_5
    iget-object v1, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 64
    .line 65
    invoke-interface {v1}, Lorg/ietf/jgss/GSSContext;->getIntegState()Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_6

    .line 70
    .line 71
    or-int/lit8 v0, v0, 0x2

    .line 72
    .line 73
    :cond_6
    return v0
.end method

.method public h()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public i()[B
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    sget-object v0, LLb/p;->n:Ljava/lang/Class;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    sget-object v1, LLb/p;->o:Ljava/lang/reflect/Method;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    sget-object v2, LLb/p;->p:Ljava/lang/Object;

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    iget-object v3, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v0, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    :try_start_0
    iget-object v0, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    new-array v3, v3, [Ljava/lang/Object;

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    aput-object v2, v3, v4

    .line 32
    .line 33
    invoke-virtual {v1, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/security/Key;

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/security/Key;->getEncoded()[B

    .line 40
    .line 41
    .line 42
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    return-object v0

    .line 44
    :catch_0
    move-exception v0

    .line 45
    goto :goto_0

    .line 46
    :catch_1
    move-exception v0

    .line 47
    goto :goto_0

    .line 48
    :catch_2
    move-exception v0

    .line 49
    :goto_0
    new-instance v1, LLb/O;

    .line 50
    .line 51
    const-string v2, "Failed to query Kerberos session key from ExtendedGSSContext"

    .line 52
    .line 53
    invoke-direct {v1, v2, v0}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    throw v1

    .line 57
    :cond_0
    new-instance v0, LLb/O;

    .line 58
    .line 59
    const-string v1, "ExtendedGSSContext is not implemented by GSSContext"

    .line 60
    .line 61
    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :cond_1
    new-instance v0, LLb/O;

    .line 66
    .line 67
    const-string v1, "ExtendedGSSContext support not available from JRE"

    .line 68
    .line 69
    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw v0
.end method

.method public j([B)[B
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    new-instance v2, Lorg/ietf/jgss/MessageProp;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v2, v3}, Lorg/ietf/jgss/MessageProp;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, p1, v3, v1, v2}, Lorg/ietf/jgss/GSSContext;->getMIC([BIILorg/ietf/jgss/MessageProp;)[B

    .line 11
    .line 12
    .line 13
    move-result-object p1
    :try_end_0
    .catch Lorg/ietf/jgss/GSSException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    return-object p1

    .line 15
    :catch_0
    move-exception p1

    .line 16
    new-instance v0, Ldb/e;

    .line 17
    .line 18
    const-string v1, "Failed to calculate MIC"

    .line 19
    .line 20
    invoke-direct {v0, v1, p1}, Ldb/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    throw v0
.end method

.method public k([BII)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lorg/ietf/jgss/GSSContext;->initSecContext([BII)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1
    :try_end_0
    .catch Lorg/ietf/jgss/GSSException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object p1

    .line 8
    :catch_0
    move-exception p1

    .line 9
    new-instance p2, LLb/K;

    .line 10
    .line 11
    const-string p3, "GSSAPI mechanism failed"

    .line 12
    .line 13
    invoke-direct {p2, p3, p1}, LLb/K;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    throw p2
.end method

.method public m(Ljavax/security/auth/Subject;)Ljava/security/Key;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/ietf/jgss/GSSException;
        }
    .end annotation

    .line 1
    new-instance v0, LLb/q;

    .line 2
    .line 3
    iget-object v1, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 4
    .line 5
    invoke-interface {v1}, Lorg/ietf/jgss/GSSContext;->getSrcName()Lorg/ietf/jgss/GSSName;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Lorg/ietf/jgss/GSSName;->export()[B

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1}, LLb/q;-><init>([B)V

    .line 14
    .line 15
    .line 16
    new-instance v1, LLb/q;

    .line 17
    .line 18
    iget-object v2, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 19
    .line 20
    invoke-interface {v2}, Lorg/ietf/jgss/GSSContext;->getTargName()Lorg/ietf/jgss/GSSName;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-interface {v2}, Lorg/ietf/jgss/GSSName;->export()[B

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-direct {v1, v2}, LLb/q;-><init>([B)V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 32
    .line 33
    invoke-interface {v2}, Lorg/ietf/jgss/GSSContext;->getMech()Lorg/ietf/jgss/Oid;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v2}, Lorg/ietf/jgss/Oid;->getDER()[B

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-static {v2}, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;->getInstance(Ljava/lang/Object;)Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const-class v3, Ljavax/security/auth/kerberos/KerberosTicket;

    .line 46
    .line 47
    invoke-virtual {p1, v3}, Ljavax/security/auth/Subject;->getPrivateCredentials(Ljava/lang/Class;)Ljava/util/Set;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, Ljavax/security/auth/kerberos/KerberosTicket;

    .line 66
    .line 67
    new-instance v4, LLb/q;

    .line 68
    .line 69
    invoke-virtual {v3}, Ljavax/security/auth/kerberos/KerberosTicket;->getClient()Ljavax/security/auth/kerberos/KerberosPrincipal;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v5}, Ljavax/security/auth/kerberos/KerberosPrincipal;->getName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-direct {v4, v2, v5}, LLb/q;-><init>(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    new-instance v5, LLb/q;

    .line 81
    .line 82
    invoke-virtual {v3}, Ljavax/security/auth/kerberos/KerberosTicket;->getServer()Ljavax/security/auth/kerberos/KerberosPrincipal;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    invoke-virtual {v6}, Ljavax/security/auth/kerberos/KerberosPrincipal;->getName()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    invoke-direct {v5, v2, v6}, LLb/q;-><init>(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v4}, LLb/q;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_0

    .line 98
    .line 99
    invoke-virtual {v1, v5}, LLb/q;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    if-eqz v4, :cond_0

    .line 104
    .line 105
    invoke-virtual {v3}, Ljavax/security/auth/kerberos/KerberosTicket;->getSessionKey()Ljavax/crypto/SecretKey;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    return-object p1

    .line 110
    :cond_1
    const/4 p1, 0x0

    .line 111
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 5
    .line 6
    if-eqz v3, :cond_1

    .line 7
    .line 8
    invoke-interface {v3}, Lorg/ietf/jgss/GSSContext;->isEstablished()Z

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    :try_start_0
    const-string v3, "KERB5[src=%s,targ=%s,mech=%s]"

    .line 16
    .line 17
    const/4 v4, 0x3

    .line 18
    new-array v4, v4, [Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v5, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 21
    .line 22
    invoke-interface {v5}, Lorg/ietf/jgss/GSSContext;->getSrcName()Lorg/ietf/jgss/GSSName;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    aput-object v5, v4, v2

    .line 27
    .line 28
    iget-object v2, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 29
    .line 30
    invoke-interface {v2}, Lorg/ietf/jgss/GSSContext;->getTargName()Lorg/ietf/jgss/GSSName;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    aput-object v2, v4, v1

    .line 35
    .line 36
    iget-object v1, p0, LLb/p;->a:Lorg/ietf/jgss/GSSContext;

    .line 37
    .line 38
    invoke-interface {v1}, Lorg/ietf/jgss/GSSContext;->getMech()Lorg/ietf/jgss/Oid;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    aput-object v1, v4, v0

    .line 43
    .line 44
    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0
    :try_end_0
    .catch Lorg/ietf/jgss/GSSException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    return-object v0

    .line 49
    :catch_0
    move-exception v0

    .line 50
    sget-object v1, LLb/p;->d:Lorg/slf4j/Logger;

    .line 51
    .line 52
    const-string v2, "Failed to get info"

    .line 53
    .line 54
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    return-object v0

    .line 62
    :cond_1
    :goto_0
    iget-object v3, p0, LLb/p;->b:Lorg/ietf/jgss/GSSName;

    .line 63
    .line 64
    iget-object v4, p0, LLb/p;->c:Lorg/ietf/jgss/GSSName;

    .line 65
    .line 66
    new-array v0, v0, [Ljava/lang/Object;

    .line 67
    .line 68
    aput-object v3, v0, v2

    .line 69
    .line 70
    aput-object v4, v0, v1

    .line 71
    .line 72
    const-string v1, "KERB5[src=%s,targ=%s]"

    .line 73
    .line 74
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    return-object v0
.end method
