.class public LO9/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LN9/p;


# static fields
.field public static final h:LG3/u;


# instance fields
.field public a:LN9/j;

.field public b:LN9/b;

.field public c:Ljava/lang/String;

.field public d:LN9/z;

.field public e:Ljava/security/Key;

.field public f:[B

.field public g:LN9/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LG3/u;

    .line 2
    .line 3
    invoke-direct {v0}, LG3/u;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO9/k;->h:LG3/u;

    .line 7
    .line 8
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


# virtual methods
.method public A()LN9/j;
    .locals 1

    .line 1
    iget-object v0, p0, LO9/k;->a:LN9/j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LO9/g;

    .line 6
    .line 7
    invoke-direct {v0}, LO9/g;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LO9/k;->a:LN9/j;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LO9/k;->a:LN9/j;

    .line 13
    .line 14
    return-object v0
.end method

.method public B(Ljava/lang/Object;)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    sget-object v0, LO9/k;->h:LG3/u;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/u;->B3(Ljava/lang/Object;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public a(Ljava/lang/String;Ljava/lang/Object;)LN9/p;
    .locals 1

    .line 1
    const-string v0, "Claim property name cannot be null or empty."

    .line 2
    .line 3
    invoke-static {p1, v0}, LR9/b;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO9/k;->b:LN9/b;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    if-eqz p2, :cond_2

    .line 11
    .line 12
    invoke-virtual {p0}, LO9/k;->z()LN9/b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    if-nez p2, :cond_1

    .line 21
    .line 22
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    :cond_2
    :goto_0
    return-object p0
.end method

.method public b(Ljava/util/Map;)LN9/p;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "LN9/p;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LN9/u;->c(Ljava/util/Map;)LN9/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LO9/k;->b:LN9/b;

    .line 6
    .line 7
    return-object p0
.end method

.method public bridge synthetic c(Ljava/lang/String;)LN9/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO9/k;->c(Ljava/lang/String;)LN9/p;

    move-result-object p1

    return-object p1
.end method

.method public c(Ljava/lang/String;)LN9/p;
    .locals 1

    .line 2
    invoke-static {p1}, LR9/h;->C(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p0}, LO9/k;->z()LN9/b;

    move-result-object v0

    invoke-interface {v0, p1}, LN9/b;->c(Ljava/lang/String;)LN9/b;

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LO9/k;->b:LN9/b;

    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0, p1}, LN9/b;->c(Ljava/lang/String;)LN9/b;

    :cond_1
    :goto_0
    return-object p0
.end method

.method public d(Ljava/util/Map;)LN9/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "LN9/p;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LO9/k;->z()LN9/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public bridge synthetic e(Ljava/util/Date;)LN9/c;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, LO9/k;->e(Ljava/util/Date;)LN9/p;

    move-result-object p1

    return-object p1
.end method

.method public e(Ljava/util/Date;)LN9/p;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p0}, LO9/k;->z()LN9/b;

    move-result-object v0

    invoke-interface {v0, p1}, LN9/b;->e(Ljava/util/Date;)LN9/b;

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, LO9/k;->b:LN9/b;

    if-eqz v0, :cond_1

    .line 4
    invoke-interface {v0, p1}, LN9/b;->e(Ljava/util/Date;)LN9/b;

    :cond_1
    :goto_0
    return-object p0
.end method

.method public bridge synthetic f(Ljava/util/Date;)LN9/c;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, LO9/k;->f(Ljava/util/Date;)LN9/p;

    move-result-object p1

    return-object p1
.end method

.method public f(Ljava/util/Date;)LN9/p;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p0}, LO9/k;->z()LN9/b;

    move-result-object v0

    invoke-interface {v0, p1}, LN9/b;->f(Ljava/util/Date;)LN9/b;

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, LO9/k;->b:LN9/b;

    if-eqz v0, :cond_1

    .line 4
    invoke-interface {v0, p1}, LN9/b;->f(Ljava/util/Date;)LN9/b;

    :cond_1
    :goto_0
    return-object p0
.end method

.method public bridge synthetic g(Ljava/lang/String;)LN9/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO9/k;->g(Ljava/lang/String;)LN9/p;

    move-result-object p1

    return-object p1
.end method

.method public g(Ljava/lang/String;)LN9/p;
    .locals 1

    .line 2
    invoke-static {p1}, LR9/h;->C(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p0}, LO9/k;->z()LN9/b;

    move-result-object v0

    invoke-interface {v0, p1}, LN9/b;->g(Ljava/lang/String;)LN9/b;

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LO9/k;->b:LN9/b;

    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0, p1}, LN9/b;->g(Ljava/lang/String;)LN9/b;

    :cond_1
    :goto_0
    return-object p0
.end method

.method public h(LN9/z;[B)LN9/p;
    .locals 2

    .line 1
    const-string v0, "SignatureAlgorithm cannot be null."

    .line 2
    .line 3
    invoke-static {p1, v0}, LR9/b;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "secret key byte array cannot be null or empty."

    .line 7
    .line 8
    invoke-static {p2, v0}, LR9/b;->u([BLjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LN9/z;->g()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const-string v1, "Key bytes may only be specified for HMAC signatures.  If using RSA or Elliptic Curve, use the signWith(SignatureAlgorithm, Key) method instead."

    .line 16
    .line 17
    invoke-static {v0, v1}, LR9/b;->n(ZLjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LO9/k;->d:LN9/z;

    .line 21
    .line 22
    iput-object p2, p0, LO9/k;->f:[B

    .line 23
    .line 24
    return-object p0
.end method

.method public bridge synthetic i(Ljava/util/Date;)LN9/c;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, LO9/k;->i(Ljava/util/Date;)LN9/p;

    move-result-object p1

    return-object p1
.end method

.method public i(Ljava/util/Date;)LN9/p;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p0}, LO9/k;->z()LN9/b;

    move-result-object v0

    invoke-interface {v0, p1}, LN9/b;->i(Ljava/util/Date;)LN9/b;

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, LO9/k;->b:LN9/b;

    if-eqz v0, :cond_1

    .line 4
    invoke-interface {v0, p1}, LN9/b;->i(Ljava/util/Date;)LN9/b;

    :cond_1
    :goto_0
    return-object p0
.end method

.method public bridge synthetic k(Ljava/lang/String;)LN9/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO9/k;->k(Ljava/lang/String;)LN9/p;

    move-result-object p1

    return-object p1
.end method

.method public k(Ljava/lang/String;)LN9/p;
    .locals 1

    .line 2
    invoke-static {p1}, LR9/h;->C(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p0}, LO9/k;->z()LN9/b;

    move-result-object v0

    invoke-interface {v0, p1}, LN9/b;->k(Ljava/lang/String;)LN9/b;

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LO9/k;->b:LN9/b;

    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0, p1}, LN9/b;->k(Ljava/lang/String;)LN9/b;

    :cond_1
    :goto_0
    return-object p0
.end method

.method public l(Ljava/util/Map;)LN9/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "LN9/p;"
        }
    .end annotation

    .line 1
    new-instance v0, LO9/g;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LO9/g;-><init>(Ljava/util/Map;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LO9/k;->a:LN9/j;

    .line 7
    .line 8
    return-object p0
.end method

.method public bridge synthetic m(Ljava/lang/String;)LN9/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO9/k;->m(Ljava/lang/String;)LN9/p;

    move-result-object p1

    return-object p1
.end method

.method public m(Ljava/lang/String;)LN9/p;
    .locals 1

    .line 2
    invoke-static {p1}, LR9/h;->C(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p0}, LO9/k;->z()LN9/b;

    move-result-object v0

    invoke-interface {v0, p1}, LN9/b;->m(Ljava/lang/String;)LN9/b;

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LO9/k;->b:LN9/b;

    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0, p1}, LN9/b;->m(Ljava/lang/String;)LN9/b;

    :cond_1
    :goto_0
    return-object p0
.end method

.method public n(LN9/z;Ljava/lang/String;)LN9/p;
    .locals 2

    .line 1
    const-string v0, "base64-encoded secret key cannot be null or empty."

    .line 2
    .line 3
    invoke-static {p2, v0}, LR9/b;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LN9/z;->g()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const-string v1, "Base64-encoded key bytes may only be specified for HMAC signatures.  If using RSA or Elliptic Curve, use the signWith(SignatureAlgorithm, Key) method instead."

    .line 11
    .line 12
    invoke-static {v0, v1}, LR9/b;->n(ZLjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, LO9/p;->a:LO9/p;

    .line 16
    .line 17
    invoke-interface {v0, p2}, LO9/p;->a(Ljava/lang/String;)[B

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p0, p1, p2}, LO9/k;->h(LN9/z;[B)LN9/p;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public o()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, LO9/k;->c:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LO9/k;->b:LN9/b;

    .line 6
    .line 7
    invoke-static {v0}, LR9/d;->l(Ljava/util/Map;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v1, "Either \'payload\' or \'claims\' must be specified."

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :cond_1
    :goto_0
    iget-object v0, p0, LO9/k;->c:Ljava/lang/String;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    iget-object v0, p0, LO9/k;->b:LN9/b;

    .line 27
    .line 28
    invoke-static {v0}, LR9/d;->l(Ljava/util/Map;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    const-string v1, "Both \'payload\' and \'claims\' cannot both be specified. Choose either one."

    .line 38
    .line 39
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v0

    .line 43
    :cond_3
    :goto_1
    iget-object v0, p0, LO9/k;->e:Ljava/security/Key;

    .line 44
    .line 45
    if-eqz v0, :cond_5

    .line 46
    .line 47
    iget-object v0, p0, LO9/k;->f:[B

    .line 48
    .line 49
    if-nez v0, :cond_4

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string v1, "A key object and key bytes cannot both be specified. Choose either one."

    .line 55
    .line 56
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v0

    .line 60
    :cond_5
    :goto_2
    invoke-virtual {p0}, LO9/k;->A()LN9/j;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iget-object v1, p0, LO9/k;->e:Ljava/security/Key;

    .line 65
    .line 66
    if-nez v1, :cond_6

    .line 67
    .line 68
    iget-object v2, p0, LO9/k;->f:[B

    .line 69
    .line 70
    invoke-static {v2}, LR9/f;->p([B)Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-nez v2, :cond_6

    .line 75
    .line 76
    new-instance v1, Ljavax/crypto/spec/SecretKeySpec;

    .line 77
    .line 78
    iget-object v2, p0, LO9/k;->f:[B

    .line 79
    .line 80
    iget-object v3, p0, LO9/k;->d:LN9/z;

    .line 81
    .line 82
    invoke-virtual {v3}, LN9/z;->d()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-direct {v1, v2, v3}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :cond_6
    instance-of v2, v0, LN9/n;

    .line 90
    .line 91
    if-eqz v2, :cond_7

    .line 92
    .line 93
    check-cast v0, LN9/n;

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_7
    new-instance v2, LO9/i;

    .line 97
    .line 98
    invoke-direct {v2, v0}, LO9/i;-><init>(Ljava/util/Map;)V

    .line 99
    .line 100
    .line 101
    move-object v0, v2

    .line 102
    :goto_3
    if-eqz v1, :cond_8

    .line 103
    .line 104
    iget-object v2, p0, LO9/k;->d:LN9/z;

    .line 105
    .line 106
    invoke-virtual {v2}, LN9/z;->e()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-interface {v0, v2}, LN9/n;->i0(Ljava/lang/String;)LN9/n;

    .line 111
    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_8
    sget-object v2, LN9/z;->f:LN9/z;

    .line 115
    .line 116
    invoke-virtual {v2}, LN9/z;->e()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-interface {v0, v2}, LN9/n;->i0(Ljava/lang/String;)LN9/n;

    .line 121
    .line 122
    .line 123
    :goto_4
    iget-object v2, p0, LO9/k;->g:LN9/e;

    .line 124
    .line 125
    if-eqz v2, :cond_9

    .line 126
    .line 127
    invoke-interface {v2}, LN9/e;->getAlgorithmName()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-interface {v0, v2}, LN9/j;->e3(Ljava/lang/String;)LN9/j;

    .line 132
    .line 133
    .line 134
    :cond_9
    const-string v2, "Unable to serialize header to json."

    .line 135
    .line 136
    invoke-virtual {p0, v0, v2}, LO9/k;->x(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    iget-object v2, p0, LO9/k;->g:LN9/e;

    .line 141
    .line 142
    const-string v3, "Unable to serialize claims object to json."

    .line 143
    .line 144
    if-eqz v2, :cond_b

    .line 145
    .line 146
    :try_start_0
    iget-object v2, p0, LO9/k;->c:Ljava/lang/String;

    .line 147
    .line 148
    if-eqz v2, :cond_a

    .line 149
    .line 150
    sget-object v4, LR9/h;->g:Ljava/nio/charset/Charset;

    .line 151
    .line 152
    invoke-virtual {v2, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    goto :goto_5

    .line 157
    :cond_a
    iget-object v2, p0, LO9/k;->b:LN9/b;

    .line 158
    .line 159
    invoke-virtual {p0, v2}, LO9/k;->B(Ljava/lang/Object;)[B

    .line 160
    .line 161
    .line 162
    move-result-object v2
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/n; {:try_start_0 .. :try_end_0} :catch_0

    .line 163
    :goto_5
    sget-object v3, LO9/p;->b:LO9/p;

    .line 164
    .line 165
    iget-object v4, p0, LO9/k;->g:LN9/e;

    .line 166
    .line 167
    invoke-interface {v4, v2}, LN9/e;->b([B)[B

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-interface {v3, v2}, LO9/p;->d([B)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    goto :goto_6

    .line 176
    :catch_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 177
    .line 178
    invoke-direct {v0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw v0

    .line 182
    :cond_b
    iget-object v2, p0, LO9/k;->c:Ljava/lang/String;

    .line 183
    .line 184
    if-eqz v2, :cond_c

    .line 185
    .line 186
    sget-object v3, LO9/p;->b:LO9/p;

    .line 187
    .line 188
    invoke-interface {v3, v2}, LO9/p;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    goto :goto_6

    .line 193
    :cond_c
    iget-object v2, p0, LO9/k;->b:LN9/b;

    .line 194
    .line 195
    invoke-virtual {p0, v2, v3}, LO9/k;->x(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    :goto_6
    new-instance v3, Ljava/lang/StringBuilder;

    .line 200
    .line 201
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    const/16 v0, 0x2e

    .line 208
    .line 209
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    if-eqz v1, :cond_d

    .line 220
    .line 221
    iget-object v3, p0, LO9/k;->d:LN9/z;

    .line 222
    .line 223
    invoke-virtual {p0, v3, v1}, LO9/k;->y(LN9/z;Ljava/security/Key;)LQ9/i;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-interface {v1, v2}, LQ9/i;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    new-instance v3, Ljava/lang/StringBuilder;

    .line 232
    .line 233
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    goto :goto_7

    .line 250
    :cond_d
    new-instance v1, Ljava/lang/StringBuilder;

    .line 251
    .line 252
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    :goto_7
    return-object v0
.end method

.method public q(Ljava/lang/String;)LN9/p;
    .locals 0

    .line 1
    iput-object p1, p0, LO9/k;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public r(Ljava/util/Map;)LN9/p;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "LN9/p;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LR9/d;->l(Ljava/util/Map;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LO9/k;->A()LN9/j;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Ljava/util/Map$Entry;

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-object p0
.end method

.method public s(Ljava/lang/String;Ljava/lang/Object;)LN9/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, LO9/k;->A()LN9/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public t(LN9/j;)LN9/p;
    .locals 0

    .line 1
    iput-object p1, p0, LO9/k;->a:LN9/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public u(LN9/e;)LN9/p;
    .locals 1

    .line 1
    const-string v0, "compressionCodec cannot be null"

    .line 2
    .line 3
    invoke-static {p1, v0}, LR9/b;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LO9/k;->g:LN9/e;

    .line 7
    .line 8
    return-object p0
.end method

.method public v(LN9/b;)LN9/p;
    .locals 0

    .line 1
    iput-object p1, p0, LO9/k;->b:LN9/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public w(LN9/z;Ljava/security/Key;)LN9/p;
    .locals 1

    .line 1
    const-string v0, "SignatureAlgorithm cannot be null."

    .line 2
    .line 3
    invoke-static {p1, v0}, LR9/b;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "Key argument cannot be null."

    .line 7
    .line 8
    invoke-static {p2, v0}, LR9/b;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LO9/k;->d:LN9/z;

    .line 12
    .line 13
    iput-object p2, p0, LO9/k;->e:Ljava/security/Key;

    .line 14
    .line 15
    return-object p0
.end method

.method public x(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, LO9/k;->B(Ljava/lang/Object;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p1
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/n; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    sget-object p2, LO9/p;->b:LO9/p;

    .line 6
    .line 7
    invoke-interface {p2, p1}, LO9/p;->d([B)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :catch_0
    move-exception p1

    .line 13
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    invoke-direct {v0, p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    throw v0
.end method

.method public y(LN9/z;Ljava/security/Key;)LQ9/i;
    .locals 1

    .line 1
    new-instance v0, LQ9/b;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LQ9/b;-><init>(LN9/z;Ljava/security/Key;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public z()LN9/b;
    .locals 1

    .line 1
    iget-object v0, p0, LO9/k;->b:LN9/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LO9/e;

    .line 6
    .line 7
    invoke-direct {v0}, LO9/e;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LO9/k;->b:LN9/b;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LO9/k;->b:LN9/b;

    .line 13
    .line 14
    return-object v0
.end method
