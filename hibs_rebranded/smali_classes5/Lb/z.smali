.class public LLb/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/security/Principal;
.implements LLb/b;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LLb/z$a;
    }
.end annotation


# static fields
.field public static final f:Lorg/slf4j/Logger;

.field private static final serialVersionUID:J = -0x38c38953de53f442L


# instance fields
.field public a:LLb/z$a;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/z;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/z;->f:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 5
    sget-object v0, LLb/z$a;->a:LLb/z$a;

    invoke-direct {p0, v0}, LLb/z;-><init>(LLb/z$a;)V

    return-void
.end method

.method public constructor <init>(LLb/z$a;)V
    .locals 1

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, LLb/z;->e:[B

    .line 8
    const-string v0, ""

    iput-object v0, p0, LLb/z;->b:Ljava/lang/String;

    .line 9
    iput-object v0, p0, LLb/z;->c:Ljava/lang/String;

    .line 10
    iput-object v0, p0, LLb/z;->d:Ljava/lang/String;

    .line 11
    iput-object p1, p0, LLb/z;->a:LLb/z$a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p1, p2}, LLb/z;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 12
    sget-object v0, LLb/z$a;->c:LLb/z$a;

    invoke-direct {p0, p1, p2, p3, v0}, LLb/z;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LLb/z$a;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LLb/z$a;)V
    .locals 2

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, LLb/z;->e:[B

    if-eqz p2, :cond_1

    const/16 v0, 0x40

    .line 15
    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    const/4 v1, 0x0

    if-lez v0, :cond_0

    add-int/lit8 p1, v0, 0x1

    .line 16
    invoke-virtual {p2, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    .line 17
    invoke-virtual {p2, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/16 v0, 0x5c

    .line 18
    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    if-lez v0, :cond_1

    .line 19
    invoke-virtual {p2, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    add-int/lit8 v0, v0, 0x1

    .line 20
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2

    .line 21
    :cond_1
    :goto_0
    const-string v0, ""

    if-eqz p1, :cond_2

    goto :goto_1

    :cond_2
    move-object p1, v0

    :goto_1
    iput-object p1, p0, LLb/z;->b:Ljava/lang/String;

    if-eqz p2, :cond_3

    goto :goto_2

    :cond_3
    move-object p2, v0

    .line 22
    :goto_2
    iput-object p2, p0, LLb/z;->c:Ljava/lang/String;

    if-eqz p3, :cond_4

    goto :goto_3

    :cond_4
    move-object p3, v0

    .line 23
    :goto_3
    iput-object p3, p0, LLb/z;->d:Ljava/lang/String;

    if-nez p4, :cond_5

    .line 24
    invoke-virtual {p0}, LLb/z;->q()LLb/z$a;

    move-result-object p1

    iput-object p1, p0, LLb/z;->a:LLb/z$a;

    goto :goto_4

    .line 25
    :cond_5
    iput-object p4, p0, LLb/z;->a:LLb/z$a;

    :goto_4
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    .line 3
    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 4
    invoke-direct/range {v0 .. v5}, LLb/z;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LLb/z$a;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LLb/z$a;)V
    .locals 8

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 27
    iput-object v0, p0, LLb/z;->e:[B

    if-eqz p1, :cond_3

    .line 28
    :try_start_0
    invoke-static {p1}, LLb/z;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x0

    move-object v4, v0

    const/4 v3, 0x0

    const/4 v5, 0x0

    :goto_0
    if-ge v3, v1, :cond_2

    .line 30
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    move-result v6

    const/16 v7, 0x3b

    if-ne v6, v7, :cond_0

    .line 31
    invoke-virtual {p1, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    add-int/lit8 v5, v3, 0x1

    goto :goto_1

    :cond_0
    const/16 v7, 0x3a

    if-ne v6, v7, :cond_1

    add-int/lit8 v0, v3, 0x1

    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 33
    :cond_2
    :goto_2
    invoke-virtual {p1, v5, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    move-object v1, v0

    move-object v0, v4

    goto :goto_3

    :catch_0
    move-exception p1

    .line 34
    new-instance p2, Ldb/x;

    invoke-direct {p2, p1}, Ldb/x;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :cond_3
    move-object p1, v0

    move-object v1, p1

    .line 35
    :goto_3
    const-string v2, ""

    if-eqz v0, :cond_4

    move-object p2, v0

    goto :goto_4

    :cond_4
    if-eqz p2, :cond_5

    goto :goto_4

    :cond_5
    move-object p2, v2

    :goto_4
    iput-object p2, p0, LLb/z;->b:Ljava/lang/String;

    if-eqz p1, :cond_6

    move-object p3, p1

    goto :goto_5

    :cond_6
    if-eqz p3, :cond_7

    goto :goto_5

    :cond_7
    move-object p3, v2

    .line 36
    :goto_5
    iput-object p3, p0, LLb/z;->c:Ljava/lang/String;

    if-eqz v1, :cond_8

    move-object p4, v1

    goto :goto_6

    :cond_8
    if-eqz p4, :cond_9

    goto :goto_6

    :cond_9
    move-object p4, v2

    .line 37
    :goto_6
    iput-object p4, p0, LLb/z;->d:Ljava/lang/String;

    if-nez p5, :cond_a

    .line 38
    invoke-virtual {p0}, LLb/z;->q()LLb/z$a;

    move-result-object p1

    iput-object p1, p0, LLb/z;->a:LLb/z$a;

    goto :goto_7

    .line 39
    :cond_a
    iput-object p5, p0, LLb/z;->a:LLb/z$a;

    :goto_7
    return-void
.end method

.method public static f(LLb/z;LLb/z;)V
    .locals 1

    .line 1
    iget-object v0, p1, LLb/z;->b:Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p0, LLb/z;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v0, p1, LLb/z;->c:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, LLb/z;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, p1, LLb/z;->d:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, LLb/z;->d:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p1, p1, LLb/z;->a:LLb/z$a;

    .line 14
    .line 15
    iput-object p1, p0, LLb/z;->a:LLb/z$a;

    .line 16
    .line 17
    return-void
.end method

.method public static s(Ldb/d;Ljava/lang/String;LLb/w;)LLb/G;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ldb/i;->p()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const-string p0, "cifs/%s"

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    new-array v0, v0, [Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    aput-object p1, v0, v1

    .line 20
    .line 21
    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p2, p0}, LLb/w;->r(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-object p2
.end method

.method public static t(Ljava/lang/String;)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/NumberFormatException;,
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v1, v0, [B

    .line 3
    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    new-array v3, v2, [C

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v7, 0x0

    .line 18
    :goto_0
    if-ge v5, v2, :cond_4

    .line 19
    .line 20
    if-eqz v7, :cond_2

    .line 21
    .line 22
    if-eq v7, v0, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    add-int/lit8 v7, v5, 0x2

    .line 26
    .line 27
    invoke-virtual {p0, v5, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    const/16 v8, 0x10

    .line 32
    .line 33
    invoke-static {v7, v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    and-int/lit16 v7, v7, 0xff

    .line 38
    .line 39
    int-to-byte v7, v7

    .line 40
    aput-byte v7, v1, v4

    .line 41
    .line 42
    add-int/lit8 v7, v6, 0x1

    .line 43
    .line 44
    new-instance v8, Ljava/lang/String;

    .line 45
    .line 46
    const-string v9, "ASCII"

    .line 47
    .line 48
    invoke-direct {v8, v1, v4, v0, v9}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v8, v4}, Ljava/lang/String;->charAt(I)C

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    aput-char v8, v3, v6

    .line 56
    .line 57
    add-int/lit8 v5, v5, 0x1

    .line 58
    .line 59
    move v6, v7

    .line 60
    const/4 v7, 0x0

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    const/16 v9, 0x25

    .line 67
    .line 68
    if-ne v8, v9, :cond_3

    .line 69
    .line 70
    const/4 v7, 0x1

    .line 71
    goto :goto_1

    .line 72
    :cond_3
    add-int/lit8 v9, v6, 0x1

    .line 73
    .line 74
    aput-char v8, v3, v6

    .line 75
    .line 76
    move v6, v9

    .line 77
    :goto_1
    add-int/2addr v5, v0

    .line 78
    goto :goto_0

    .line 79
    :cond_4
    new-instance p0, Ljava/lang/String;

    .line 80
    .line 81
    invoke-direct {p0, v3, v4, v6}, Ljava/lang/String;-><init>([CII)V

    .line 82
    .line 83
    .line 84
    return-object p0
.end method


# virtual methods
.method public X(Ldb/d;Ljava/lang/String;Ljava/lang/String;[BZ)LLb/G;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p2}, Ldb/i;->r()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    new-instance p2, LLb/w;

    .line 12
    .line 13
    invoke-direct {p2, p1, p0, p5}, LLb/w;-><init>(Ldb/d;LLb/z;Z)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1, p3, p2}, LLb/z;->s(Ldb/d;Ljava/lang/String;LLb/w;)LLb/G;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :cond_0
    if-eqz p4, :cond_3

    .line 22
    .line 23
    :try_start_0
    array-length p2, p4

    .line 24
    if-lez p2, :cond_3

    .line 25
    .line 26
    new-instance p2, LMb/a;

    .line 27
    .line 28
    invoke-direct {p2, p4}, LMb/a;-><init>([B)V

    .line 29
    .line 30
    .line 31
    sget-object p4, LLb/z;->f:Lorg/slf4j/Logger;

    .line 32
    .line 33
    invoke-interface {p4}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    new-instance v0, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v1, "Have initial token "

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-interface {p4, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catch_0
    move-exception p2

    .line 61
    goto :goto_1

    .line 62
    :catch_1
    move-exception p1

    .line 63
    goto :goto_2

    .line 64
    :cond_1
    :goto_0
    invoke-virtual {p2}, LMb/a;->i()[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 65
    .line 66
    .line 67
    move-result-object p4

    .line 68
    if-eqz p4, :cond_3

    .line 69
    .line 70
    new-instance p4, Ljava/util/HashSet;

    .line 71
    .line 72
    invoke-virtual {p2}, LMb/a;->i()[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-direct {p4, p2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 81
    .line 82
    .line 83
    sget-object p2, LLb/w;->z:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 84
    .line 85
    invoke-interface {p4, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    if-eqz p2, :cond_2

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_2
    new-instance p2, LLb/q0;

    .line 93
    .line 94
    const-string p4, "Server does not support NTLM authentication"

    .line 95
    .line 96
    invoke-direct {p2, p4}, LLb/q0;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw p2
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 100
    :goto_1
    sget-object p4, LLb/z;->f:Lorg/slf4j/Logger;

    .line 101
    .line 102
    const-string v0, "Ignoring invalid initial token"

    .line 103
    .line 104
    invoke-interface {p4, v0, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 105
    .line 106
    .line 107
    goto :goto_3

    .line 108
    :goto_2
    throw p1

    .line 109
    :cond_3
    :goto_3
    new-instance p2, LLb/s0;

    .line 110
    .line 111
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 112
    .line 113
    .line 114
    move-result-object p4

    .line 115
    new-instance v0, LLb/w;

    .line 116
    .line 117
    invoke-direct {v0, p1, p0, p5}, LLb/w;-><init>(Ldb/d;LLb/z;Z)V

    .line 118
    .line 119
    .line 120
    invoke-static {p1, p3, v0}, LLb/z;->s(Ldb/d;Ljava/lang/String;LLb/w;)LLb/G;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-direct {p2, p4, p1}, LLb/s0;-><init>(Ldb/i;LLb/G;)V

    .line 125
    .line 126
    .line 127
    return-object p2
.end method

.method public a(Ljava/lang/Class;)Ldb/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ldb/j;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/z;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Z
    .locals 2

    .line 1
    iget-object v0, p0, LLb/z;->a:LLb/z$a;

    .line 2
    .line 3
    sget-object v1, LLb/z$a;->a:LLb/z$a;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public bridge synthetic clone()LLb/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/z;->e()LLb/z;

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
    invoke-virtual {p0}, LLb/z;->e()LLb/z;

    move-result-object v0

    return-object v0
.end method

.method public d()Z
    .locals 2

    .line 1
    iget-object v0, p0, LLb/z;->a:LLb/z$a;

    .line 2
    .line 3
    sget-object v1, LLb/z$a;->b:LLb/z$a;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public e()LLb/z;
    .locals 1

    .line 1
    new-instance v0, LLb/z;

    .line 2
    .line 3
    invoke-direct {v0}, LLb/z;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p0}, LLb/z;->f(LLb/z;LLb/z;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    instance-of v0, p1, LLb/z;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    check-cast p1, LLb/z;

    .line 7
    .line 8
    invoke-virtual {p1}, LLb/z;->b()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, LLb/z;->b()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v0, v2

    .line 25
    :goto_0
    invoke-virtual {p0}, LLb/z;->b()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, LLb/z;->b()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    :cond_1
    iget-object v3, p1, LLb/z;->a:LLb/z$a;

    .line 40
    .line 41
    iget-object v4, p0, LLb/z;->a:LLb/z$a;

    .line 42
    .line 43
    if-ne v3, v4, :cond_2

    .line 44
    .line 45
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p1}, LLb/z;->o()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p0}, LLb/z;->o()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    invoke-virtual {p0}, LLb/z;->i()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {p1}, LLb/z;->i()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_2

    .line 78
    .line 79
    const/4 v1, 0x1

    .line 80
    :cond_2
    return v1
.end method

.method public g(Ldb/d;[B)[B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/i;->t0()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_3

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    if-eq v0, v1, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x5

    .line 24
    if-eq v0, v1, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, LLb/z;->d:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {p1, v0, p2}, LLb/A;->k(Ldb/d;Ljava/lang/String;[B)[B

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_0
    iget-object v0, p0, LLb/z;->e:[B

    .line 34
    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    const/16 v0, 0x8

    .line 38
    .line 39
    new-array v0, v0, [B

    .line 40
    .line 41
    iput-object v0, p0, LLb/z;->e:[B

    .line 42
    .line 43
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-interface {p1}, Ldb/i;->s0()Ljava/security/SecureRandom;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget-object v0, p0, LLb/z;->e:[B

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 54
    .line 55
    .line 56
    :cond_1
    iget-object p1, p0, LLb/z;->b:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v0, p0, LLb/z;->c:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v1, p0, LLb/z;->d:Ljava/lang/String;

    .line 61
    .line 62
    iget-object v2, p0, LLb/z;->e:[B

    .line 63
    .line 64
    invoke-static {p1, v0, v1, p2, v2}, LLb/A;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B[B)[B

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    return-object p1

    .line 69
    :cond_2
    iget-object p1, p0, LLb/z;->d:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {p1, p2}, LLb/A;->h(Ljava/lang/String;[B)[B

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    return-object p1

    .line 76
    :cond_3
    iget-object v0, p0, LLb/z;->d:Ljava/lang/String;

    .line 77
    .line 78
    invoke-static {p1, v0, p2}, LLb/A;->k(Ldb/d;Ljava/lang/String;[B)[B

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    return-object p1
.end method

.method public getName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LLb/z;->b:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, LLb/z;->b:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, "\\"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, LLb/z;->c:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v0, p0, LLb/z;->c:Ljava/lang/String;

    .line 37
    .line 38
    :goto_0
    return-object v0
.end method

.method public h()[B
    .locals 2

    .line 1
    invoke-static {}, LNb/b;->e()Ljava/security/MessageDigest;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LLb/z;->d:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v1}, LNb/f;->h(Ljava/lang/String;)[B

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Ljava/security/MessageDigest;->update([B)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/z;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/z;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public j(Ldb/d;[B)[B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;,
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/i;->t0()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x3

    .line 18
    if-eq v0, p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x4

    .line 21
    if-eq v0, p1, :cond_0

    .line 22
    .line 23
    const/4 p1, 0x5

    .line 24
    if-eq v0, p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return-object p1

    .line 28
    :cond_0
    new-instance p1, LLb/O;

    .line 29
    .line 30
    const-string p2, "NTLMv2 requires extended security (jcifs.smb.client.useExtendedSecurity must be true if jcifs.smb.lmCompatibility >= 3)"

    .line 31
    .line 32
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1

    .line 36
    :cond_1
    const/16 v0, 0x28

    .line 37
    .line 38
    new-array v0, v0, [B

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {p0, p1, p2, v0, v1}, LLb/z;->m(Ldb/d;[B[BI)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1, p2}, LLb/z;->l(Ldb/d;[B)[B

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const/16 p2, 0x10

    .line 49
    .line 50
    const/16 v2, 0x18

    .line 51
    .line 52
    invoke-static {p1, v1, v0, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 53
    .line 54
    .line 55
    return-object v0
.end method

.method public k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/z;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public l(Ldb/d;[B)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ldb/i;->t0()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    if-eq p1, v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x4

    .line 21
    if-eq p1, v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x5

    .line 24
    if-eq p1, v0, :cond_0

    .line 25
    .line 26
    iget-object p1, p0, LLb/z;->d:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {p1, p2}, LLb/A;->h(Ljava/lang/String;[B)[B

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    new-array p1, p1, [B

    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_1
    iget-object p1, p0, LLb/z;->d:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {p1, p2}, LLb/A;->h(Ljava/lang/String;[B)[B

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method public m(Ldb/d;[B[BI)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {}, LNb/b;->e()Ljava/security/MessageDigest;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LLb/z;->h()[B

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v2}, Ldb/i;->t0()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/16 v3, 0x10

    .line 18
    .line 19
    if-eqz v2, :cond_2

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    if-eq v2, v4, :cond_2

    .line 23
    .line 24
    const/4 v4, 0x2

    .line 25
    if-eq v2, v4, :cond_2

    .line 26
    .line 27
    const/4 v4, 0x3

    .line 28
    if-eq v2, v4, :cond_0

    .line 29
    .line 30
    const/4 v4, 0x4

    .line 31
    if-eq v2, v4, :cond_0

    .line 32
    .line 33
    const/4 v4, 0x5

    .line 34
    if-eq v2, v4, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/security/MessageDigest;->update([B)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, p3, p4, v3}, Ljava/security/MessageDigest;->digest([BII)I

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :catch_0
    move-exception p1

    .line 44
    goto :goto_3

    .line 45
    :cond_0
    monitor-enter p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    :try_start_1
    iget-object v0, p0, LLb/z;->e:[B

    .line 47
    .line 48
    if-nez v0, :cond_1

    .line 49
    .line 50
    const/16 v0, 0x8

    .line 51
    .line 52
    new-array v0, v0, [B

    .line 53
    .line 54
    iput-object v0, p0, LLb/z;->e:[B

    .line 55
    .line 56
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-interface {p1}, Ldb/i;->s0()Ljava/security/SecureRandom;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iget-object v0, p0, LLb/z;->e:[B

    .line 65
    .line 66
    invoke-virtual {p1, v0}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catchall_0
    move-exception p1

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    :try_start_2
    invoke-static {v1}, LNb/b;->d([B)Ljava/security/MessageDigest;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iget-object v0, p0, LLb/z;->c:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v0}, LNb/f;->h(Ljava/lang/String;)[B

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {p1, v0}, Ljava/security/MessageDigest;->update([B)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, LLb/z;->b:Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-static {v0}, LNb/f;->h(Ljava/lang/String;)[B

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {p1, v0}, Ljava/security/MessageDigest;->update([B)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/security/MessageDigest;->digest()[B

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-static {p1}, LNb/b;->d([B)Ljava/security/MessageDigest;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0, p2}, Ljava/security/MessageDigest;->update([B)V

    .line 112
    .line 113
    .line 114
    iget-object p2, p0, LLb/z;->e:[B

    .line 115
    .line 116
    invoke-virtual {v0, p2}, Ljava/security/MessageDigest;->update([B)V

    .line 117
    .line 118
    .line 119
    invoke-static {p1}, LNb/b;->d([B)Ljava/security/MessageDigest;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    invoke-virtual {p1, p2}, Ljava/security/MessageDigest;->update([B)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, p3, p4, v3}, Ljava/security/MessageDigest;->digest([BII)I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :goto_1
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 135
    :try_start_4
    throw p1

    .line 136
    :cond_2
    invoke-virtual {v0, v1}, Ljava/security/MessageDigest;->update([B)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, p3, p4, v3}, Ljava/security/MessageDigest;->digest([BII)I
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 140
    .line 141
    .line 142
    :goto_2
    return-void

    .line 143
    :goto_3
    new-instance p2, LLb/O;

    .line 144
    .line 145
    const-string p3, ""

    .line 146
    .line 147
    invoke-direct {p2, p3, p1}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 148
    .line 149
    .line 150
    throw p2
.end method

.method public n(Ldb/d;[B)[B
    .locals 2

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    invoke-virtual {p0, p1, p2, v0, v1}, LLb/z;->m(Ldb/d;[B[BI)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catch_0
    move-exception p1

    .line 11
    sget-object p2, LLb/z;->f:Lorg/slf4j/Logger;

    .line 12
    .line 13
    const-string v1, "Failed to get session key"

    .line 14
    .line 15
    invoke-interface {p2, v1, p1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-object v0
.end method

.method public o()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/z;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public p()Ljavax/security/auth/Subject;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public q()LLb/z$a;
    .locals 3

    .line 1
    sget-object v0, LLb/z$a;->c:LLb/z$a;

    .line 2
    .line 3
    const-string v1, "guest"

    .line 4
    .line 5
    iget-object v2, p0, LLb/z;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    sget-object v0, LLb/z$a;->b:LLb/z$a;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, LLb/z;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, LLb/z;->b()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    :cond_1
    invoke-virtual {p0}, LLb/z;->o()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, LLb/z;->i()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    sget-object v0, LLb/z$a;->a:LLb/z$a;

    .line 53
    .line 54
    :cond_2
    :goto_0
    return-object v0
.end method

.method public r(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z
    .locals 1

    .line 1
    sget-object v0, LLb/w;->z:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lorg/bouncycastle/asn1/ASN1Primitive;->equals(Lorg/bouncycastle/asn1/ASN1Primitive;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public refresh()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/z;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
