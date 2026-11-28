.class public LLb/o;
.super LLb/z;
.source "SourceFile"


# static fields
.field public static final o:Lorg/slf4j/Logger;

.field public static final p:Ljava/lang/String; = "cifs"

.field public static final q:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;",
            ">;"
        }
    .end annotation
.end field

.field private static final serialVersionUID:J = 0x1bbf4bbf1dda07e0L


# instance fields
.field public g:Ljavax/security/auth/Subject;

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;

.field public k:I

.field public l:I

.field public m:Z

.field public n:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, LLb/o;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/o;->o:Lorg/slf4j/Logger;

    .line 8
    .line 9
    new-instance v0, Ljava/util/HashSet;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, LLb/o;->q:Ljava/util/Set;

    .line 15
    .line 16
    new-instance v1, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 17
    .line 18
    const-string v2, "1.2.840.113554.1.2.2"

    .line 19
    .line 20
    invoke-direct {v1, v2}, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    new-instance v1, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 27
    .line 28
    const-string v2, "1.2.840.48018.1.2.2"

    .line 29
    .line 30
    invoke-direct {v1, v2}, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public constructor <init>(Ljavax/security/auth/Subject;)V
    .locals 1

    .line 1
    invoke-direct {p0}, LLb/z;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LLb/o;->h:Ljava/lang/String;

    .line 3
    iput-object v0, p0, LLb/o;->i:Ljava/lang/String;

    .line 4
    const-string v0, "cifs"

    iput-object v0, p0, LLb/o;->j:Ljava/lang/String;

    const/4 v0, 0x0

    .line 5
    iput v0, p0, LLb/o;->k:I

    .line 6
    iput v0, p0, LLb/o;->l:I

    .line 7
    iput-boolean v0, p0, LLb/o;->m:Z

    .line 8
    iput-object p1, p0, LLb/o;->g:Ljavax/security/auth/Subject;

    return-void
.end method

.method public constructor <init>(Ljavax/security/auth/Subject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 9
    invoke-direct {p0, p2, p3, p4}, LLb/z;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 p2, 0x0

    .line 10
    iput-object p2, p0, LLb/o;->h:Ljava/lang/String;

    .line 11
    iput-object p2, p0, LLb/o;->i:Ljava/lang/String;

    .line 12
    const-string p2, "cifs"

    iput-object p2, p0, LLb/o;->j:Ljava/lang/String;

    const/4 p2, 0x0

    .line 13
    iput p2, p0, LLb/o;->k:I

    .line 14
    iput p2, p0, LLb/o;->l:I

    const/4 p2, 0x1

    .line 15
    iput-boolean p2, p0, LLb/o;->m:Z

    .line 16
    iput-object p1, p0, LLb/o;->g:Ljavax/security/auth/Subject;

    return-void
.end method

.method public static v(LLb/o;LLb/o;)V
    .locals 1

    .line 1
    invoke-static {p0, p1}, LLb/z;->f(LLb/z;LLb/z;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, LLb/o;->A()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0, v0}, LLb/o;->I(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LLb/o;->y()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, v0}, LLb/o;->F(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, LLb/o;->z()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0, v0}, LLb/o;->G(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, LLb/o;->x()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-virtual {p0, v0}, LLb/o;->E(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, LLb/o;->B()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p0, v0}, LLb/o;->K(I)V

    .line 37
    .line 38
    .line 39
    iget-boolean v0, p1, LLb/o;->m:Z

    .line 40
    .line 41
    iput-boolean v0, p0, LLb/o;->m:Z

    .line 42
    .line 43
    iget-boolean p1, p1, LLb/o;->n:Z

    .line 44
    .line 45
    iput-boolean p1, p0, LLb/o;->n:Z

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public A()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/o;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public B()I
    .locals 1

    .line 1
    iget v0, p0, LLb/o;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public C(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LLb/o;->n:Z

    .line 2
    .line 3
    return-void
.end method

.method public E(I)V
    .locals 0

    .line 1
    iput p1, p0, LLb/o;->l:I

    .line 2
    .line 3
    return-void
.end method

.method public F(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LLb/o;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public G(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LLb/o;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public H(Ljavax/security/auth/Subject;)V
    .locals 0

    .line 1
    iput-object p1, p0, LLb/o;->g:Ljavax/security/auth/Subject;

    .line 2
    .line 3
    return-void
.end method

.method public I(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LLb/o;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public K(I)V
    .locals 0

    .line 1
    iput p1, p0, LLb/o;->k:I

    .line 2
    .line 3
    return-void
.end method

.method public X(Ldb/d;Ljava/lang/String;Ljava/lang/String;[BZ)LLb/G;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/16 v0, 0x2e

    .line 2
    .line 3
    invoke-virtual {p3, v0}, Ljava/lang/String;->indexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-gez v0, :cond_1

    .line 8
    .line 9
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 10
    .line 11
    invoke-virtual {p3, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p1, LLb/q0;

    .line 23
    .line 24
    new-instance p2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string p4, "Cannot use netbios/short names with kerberos authentication, have "

    .line 30
    .line 31
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-direct {p1, p2}, LLb/q0;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1

    .line 45
    :cond_1
    :goto_0
    :try_start_0
    new-instance v0, LMb/a;

    .line 46
    .line 47
    invoke-direct {v0, p4}, LMb/a;-><init>([B)V

    .line 48
    .line 49
    .line 50
    sget-object v1, LLb/o;->o:Lorg/slf4j/Logger;

    .line 51
    .line 52
    invoke-interface {v1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_2

    .line 57
    .line 58
    new-instance v2, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v3, "Have initial token "

    .line 64
    .line 65
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :catch_0
    move-exception p4

    .line 80
    goto :goto_3

    .line 81
    :catch_1
    move-exception p1

    .line 82
    goto :goto_5

    .line 83
    :cond_2
    :goto_1
    invoke-virtual {v0}, LMb/a;->i()[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    if-eqz v1, :cond_7

    .line 88
    .line 89
    new-instance v1, Ljava/util/HashSet;

    .line 90
    .line 91
    invoke-virtual {v0}, LMb/a;->i()[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-direct {v1, v0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 100
    .line 101
    .line 102
    sget-object v0, LLb/p;->g:[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 103
    .line 104
    array-length v2, v0

    .line 105
    const/4 v3, 0x0

    .line 106
    const/4 v4, 0x0

    .line 107
    :goto_2
    if-ge v3, v2, :cond_3

    .line 108
    .line 109
    aget-object v5, v0, v3

    .line 110
    .line 111
    invoke-interface {v1, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    or-int/2addr v4, v5

    .line 116
    add-int/lit8 v3, v3, 0x1

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_3
    if-eqz v4, :cond_4

    .line 120
    .line 121
    iget-boolean v0, p0, LLb/o;->n:Z

    .line 122
    .line 123
    if-eqz v0, :cond_5

    .line 124
    .line 125
    :cond_4
    iget-boolean v0, p0, LLb/o;->m:Z

    .line 126
    .line 127
    if-eqz v0, :cond_5

    .line 128
    .line 129
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-interface {v0}, Ldb/i;->i0()Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_5

    .line 138
    .line 139
    sget-object v0, LLb/o;->o:Lorg/slf4j/Logger;

    .line 140
    .line 141
    const-string v1, "Falling back to NTLM authentication"

    .line 142
    .line 143
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-super/range {p0 .. p5}, LLb/z;->X(Ldb/d;Ljava/lang/String;Ljava/lang/String;[BZ)LLb/G;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    return-object p1

    .line 151
    :cond_5
    if-eqz v4, :cond_6

    .line 152
    .line 153
    goto :goto_4

    .line 154
    :cond_6
    new-instance p4, LLb/q0;

    .line 155
    .line 156
    const-string p5, "Server does not support kerberos authentication"

    .line 157
    .line 158
    invoke-direct {p4, p5}, LLb/q0;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    throw p4
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 162
    :goto_3
    sget-object p5, LLb/o;->o:Lorg/slf4j/Logger;

    .line 163
    .line 164
    const-string v0, "Ignoring invalid initial token"

    .line 165
    .line 166
    invoke-interface {p5, v0, p4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 167
    .line 168
    .line 169
    :cond_7
    :goto_4
    :try_start_1
    invoke-virtual {p0, p1, p2, p3}, LLb/o;->w(Ldb/d;Ljava/lang/String;Ljava/lang/String;)LLb/s0;

    .line 170
    .line 171
    .line 172
    move-result-object p1
    :try_end_1
    .catch Lorg/ietf/jgss/GSSException; {:try_start_1 .. :try_end_1} :catch_2

    .line 173
    return-object p1

    .line 174
    :catch_2
    move-exception p1

    .line 175
    new-instance p2, LLb/O;

    .line 176
    .line 177
    const-string p3, "Context setup failed"

    .line 178
    .line 179
    invoke-direct {p2, p3, p1}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 180
    .line 181
    .line 182
    throw p2

    .line 183
    :goto_5
    throw p1
.end method

.method public b()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LLb/o;->i:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LLb/o;->p()Ljavax/security/auth/Subject;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LLb/o;->p()Ljavax/security/auth/Subject;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljavax/security/auth/Subject;->getPrincipals()Ljava/util/Set;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    :try_start_0
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljavax/security/auth/kerberos/KerberosPrincipal;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljavax/security/auth/kerberos/KerberosPrincipal;->getRealm()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    return-object v0

    .line 40
    :catch_0
    nop

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-object v0, p0, LLb/o;->i:Ljava/lang/String;

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_1
    invoke-super {p0}, LLb/z;->b()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    return-object v0
.end method

.method public c()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/o;->p()Ljavax/security/auth/Subject;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0}, LLb/z;->c()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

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

.method public bridge synthetic clone()LLb/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/o;->u()LLb/o;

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
    invoke-virtual {p0}, LLb/o;->u()LLb/o;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic e()LLb/z;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/o;->u()LLb/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    instance-of v0, p1, LLb/o;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LLb/o;->p()Ljavax/security/auth/Subject;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast p1, LLb/o;

    .line 12
    .line 13
    invoke-virtual {p1}, LLb/o;->p()Ljavax/security/auth/Subject;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    invoke-super {p0}, LLb/z;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public p()Ljavax/security/auth/Subject;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/o;->g:Ljavax/security/auth/Subject;

    .line 2
    .line 3
    return-object v0
.end method

.method public r(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/o;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1}, LLb/z;->r(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    sget-object v0, LLb/o;->q:Ljava/util/Set;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public refresh()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    new-instance v0, LLb/q0;

    .line 2
    .line 3
    const-string v1, "Refreshing credentials is not supported by this authenticator"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LLb/q0;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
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
    const-string v1, "Kerb5Authenticatior[subject="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LLb/o;->p()Ljavax/security/auth/Subject;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, LLb/o;->p()Ljavax/security/auth/Subject;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Ljavax/security/auth/Subject;->getPrincipals()Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x0

    .line 27
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, ",user="

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, LLb/o;->h:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, ",realm="

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, LLb/o;->i:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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

.method public u()LLb/o;
    .locals 2

    .line 1
    new-instance v0, LLb/o;

    .line 2
    .line 3
    invoke-virtual {p0}, LLb/o;->p()Ljavax/security/auth/Subject;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, LLb/o;-><init>(Ljavax/security/auth/Subject;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, p0}, LLb/o;->v(LLb/o;LLb/o;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final w(Ldb/d;Ljava/lang/String;Ljava/lang/String;)LLb/s0;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/ietf/jgss/GSSException;
        }
    .end annotation

    .line 1
    new-instance v0, LLb/s0;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v8, LLb/p;

    .line 8
    .line 9
    iget-object v3, p0, LLb/o;->j:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v4, p0, LLb/o;->h:Ljava/lang/String;

    .line 12
    .line 13
    iget v5, p0, LLb/o;->k:I

    .line 14
    .line 15
    iget v6, p0, LLb/o;->l:I

    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 20
    .line 21
    invoke-virtual {p2, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    :goto_0
    move-object v7, p2

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    const/4 p2, 0x0

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    move-object v1, v8

    .line 30
    move-object v2, p3

    .line 31
    invoke-direct/range {v1 .. v7}, LLb/p;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {v0, p1, v8}, LLb/s0;-><init>(Ldb/i;LLb/G;)V

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method public x()I
    .locals 1

    .line 1
    iget v0, p0, LLb/o;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public y()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/o;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public z()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/o;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
