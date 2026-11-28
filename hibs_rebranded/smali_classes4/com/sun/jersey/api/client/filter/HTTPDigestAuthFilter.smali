.class public final Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;
.super Lcom/sun/jersey/api/client/filter/ClientFilter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;,
        Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;
    }
.end annotation


# static fields
.field private static final CNONCE_NB_BYTES:I = 0x4

.field private static final TOKENS_PATTERN:Ljava/util/regex/Pattern;

.field private static final randomGenerator:Ljava/security/SecureRandom;


# instance fields
.field private final pass:Ljava/lang/String;

.field private final state:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;",
            ">;"
        }
    .end annotation
.end field

.field private final user:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "SHA1PRNG"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/security/SecureRandom;->getInstance(Ljava/lang/String;)Ljava/security/SecureRandom;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->randomGenerator:Ljava/security/SecureRandom;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    const-string v0, "(\\w+)\\s*=\\s*(\"([^\"]+)\"|(\\w+))\\s*,?\\s*"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->TOKENS_PATTERN:Ljava/util/regex/Pattern;

    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    move-exception v0

    .line 19
    new-instance v1, Ljava/lang/Error;

    .line 20
    .line 21
    invoke-direct {v1, v0}, Ljava/lang/Error;-><init>(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    throw v1
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/client/filter/ClientFilter;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$1;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$1;-><init>(Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->user:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->pass:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method

.method public static MD5(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    :try_start_0
    const-string v0, "MD5"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "iso-8859-1"

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v0, v1, v2, p0}, Ljava/security/MessageDigest;->update([BII)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->convertToHex([B)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    return-object p0

    .line 30
    :catch_0
    move-exception p0

    .line 31
    new-instance v0, Ljava/lang/Error;

    .line 32
    .line 33
    invoke-direct {v0, p0}, Ljava/lang/Error;-><init>(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    throw v0
.end method

.method private static addKeyVal(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x1

    .line 3
    invoke-static {p0, p1, p2, v0}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->addKeyVal(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method private static addKeyVal(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1

    if-eqz p3, :cond_0

    .line 1
    const-string p3, "\""

    goto :goto_0

    :cond_0
    const-string p3, ""

    .line 2
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x3d

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x2c

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    return-void
.end method

.method public static varargs concatMD5([Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    array-length v1, p0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    .line 10
    aget-object v3, p0, v2

    .line 11
    .line 12
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const/16 v3, 0x3a

    .line 16
    .line 17
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    add-int/lit8 p0, p0, -0x1

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->deleteCharAt(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->MD5(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method private static convertToHex([B)Ljava/lang/String;
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    array-length v3, p0

    .line 9
    if-ge v2, v3, :cond_2

    .line 10
    .line 11
    aget-byte v3, p0, v2

    .line 12
    .line 13
    ushr-int/lit8 v3, v3, 0x4

    .line 14
    .line 15
    and-int/lit8 v3, v3, 0xf

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_1
    if-ltz v3, :cond_0

    .line 19
    .line 20
    const/16 v5, 0x9

    .line 21
    .line 22
    if-gt v3, v5, :cond_0

    .line 23
    .line 24
    add-int/lit8 v3, v3, 0x30

    .line 25
    .line 26
    int-to-char v3, v3

    .line 27
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 28
    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_0
    add-int/lit8 v3, v3, 0x57

    .line 32
    .line 33
    int-to-char v3, v3

    .line 34
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    :goto_2
    aget-byte v3, p0, v2

    .line 38
    .line 39
    and-int/lit8 v3, v3, 0xf

    .line 40
    .line 41
    add-int/lit8 v5, v4, 0x1

    .line 42
    .line 43
    const/4 v6, 0x1

    .line 44
    if-lt v4, v6, :cond_1

    .line 45
    .line 46
    add-int/lit8 v2, v2, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    move v4, v5

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method public static parseHeaders(Ljava/util/Collection;)Ljava/util/HashMap;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "\\s+"

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    array-length v1, v0

    .line 29
    if-eq v1, v2, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v1, 0x0

    .line 33
    aget-object v1, v0, v1

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-string v2, "digest"

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    sget-object p0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->TOKENS_PATTERN:Ljava/util/regex/Pattern;

    .line 49
    .line 50
    const/4 v1, 0x1

    .line 51
    aget-object v0, v0, v1

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    new-instance v0, Ljava/util/HashMap;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 60
    .line 61
    .line 62
    :goto_1
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_4

    .line 67
    .line 68
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->groupCount()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    const/4 v3, 0x4

    .line 73
    if-eq v2, v3, :cond_2

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    invoke-virtual {p0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    const/4 v4, 0x3

    .line 81
    invoke-virtual {p0, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {p0, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    if-nez v4, :cond_3

    .line 90
    .line 91
    move-object v4, v3

    .line 92
    :cond_3
    invoke-virtual {v0, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_4
    return-object v0

    .line 97
    :cond_5
    const/4 p0, 0x0

    .line 98
    return-object p0
.end method


# virtual methods
.method public handle(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/ClientResponse;
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/ClientHandlerException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 5
    .line 6
    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    check-cast v2, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 11
    .line 12
    iget-object v2, v2, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->nextNonce:Ljava/lang/String;

    .line 13
    .line 14
    const-string v3, "qop"

    .line 15
    .line 16
    const-string v4, "algorithm"

    .line 17
    .line 18
    const-string v5, "opaque"

    .line 19
    .line 20
    const-string v6, "nonce"

    .line 21
    .line 22
    const-string v7, "realm"

    .line 23
    .line 24
    const-string v8, "auth"

    .line 25
    .line 26
    const-string v9, "auth-int"

    .line 27
    .line 28
    const/4 v11, 0x0

    .line 29
    if-eqz v2, :cond_7

    .line 30
    .line 31
    iget-object v2, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 38
    .line 39
    iget-object v2, v2, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->qop:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

    .line 40
    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    iget-object v2, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 50
    .line 51
    iget-object v2, v2, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->qop:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

    .line 52
    .line 53
    sget-object v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;->AUTH_INT:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

    .line 54
    .line 55
    if-ne v2, v12, :cond_0

    .line 56
    .line 57
    move-object v2, v9

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    move-object v2, v8

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    const/4 v2, 0x0

    .line 62
    :goto_0
    new-instance v15, Ljava/lang/StringBuffer;

    .line 63
    .line 64
    invoke-direct {v15}, Ljava/lang/StringBuffer;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string v12, "Digest "

    .line 68
    .line 69
    invoke-virtual {v15, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 70
    .line 71
    .line 72
    const-string v12, "username"

    .line 73
    .line 74
    iget-object v13, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->user:Ljava/lang/String;

    .line 75
    .line 76
    invoke-static {v15, v12, v13}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->addKeyVal(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v12, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 80
    .line 81
    invoke-virtual {v12}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v12

    .line 85
    check-cast v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 86
    .line 87
    iget-object v12, v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->realm:Ljava/lang/String;

    .line 88
    .line 89
    invoke-static {v15, v7, v12}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->addKeyVal(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iget-object v12, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 93
    .line 94
    invoke-virtual {v12}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v12

    .line 98
    check-cast v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 99
    .line 100
    iget-object v12, v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->nextNonce:Ljava/lang/String;

    .line 101
    .line 102
    invoke-static {v15, v6, v12}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->addKeyVal(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iget-object v12, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 106
    .line 107
    invoke-virtual {v12}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v12

    .line 111
    check-cast v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 112
    .line 113
    iget-object v12, v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->opaque:Ljava/lang/String;

    .line 114
    .line 115
    if-eqz v12, :cond_2

    .line 116
    .line 117
    iget-object v12, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 118
    .line 119
    invoke-virtual {v12}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v12

    .line 123
    check-cast v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 124
    .line 125
    iget-object v12, v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->opaque:Ljava/lang/String;

    .line 126
    .line 127
    invoke-static {v15, v5, v12}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->addKeyVal(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    :cond_2
    iget-object v12, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 131
    .line 132
    invoke-virtual {v12}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v12

    .line 136
    check-cast v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 137
    .line 138
    iget-object v12, v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->algorithm:Ljava/lang/String;

    .line 139
    .line 140
    if-eqz v12, :cond_3

    .line 141
    .line 142
    iget-object v12, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 143
    .line 144
    invoke-virtual {v12}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v12

    .line 148
    check-cast v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 149
    .line 150
    iget-object v12, v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->algorithm:Ljava/lang/String;

    .line 151
    .line 152
    invoke-static {v15, v4, v12, v11}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->addKeyVal(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 153
    .line 154
    .line 155
    :cond_3
    iget-object v12, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 156
    .line 157
    invoke-virtual {v12}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v12

    .line 161
    check-cast v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 162
    .line 163
    iget-object v12, v12, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->qop:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

    .line 164
    .line 165
    if-eqz v12, :cond_4

    .line 166
    .line 167
    invoke-static {v15, v3, v2, v11}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->addKeyVal(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 168
    .line 169
    .line 170
    :cond_4
    iget-object v12, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->user:Ljava/lang/String;

    .line 171
    .line 172
    iget-object v13, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 173
    .line 174
    invoke-virtual {v13}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v13

    .line 178
    check-cast v13, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 179
    .line 180
    iget-object v13, v13, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->realm:Ljava/lang/String;

    .line 181
    .line 182
    iget-object v14, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->pass:Ljava/lang/String;

    .line 183
    .line 184
    filled-new-array {v12, v13, v14}, [Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v12

    .line 188
    invoke-static {v12}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->concatMD5([Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v12

    .line 192
    invoke-virtual/range {p1 .. p1}, Lcom/sun/jersey/api/client/ClientRequest;->getURI()Ljava/net/URI;

    .line 193
    .line 194
    .line 195
    move-result-object v13

    .line 196
    invoke-virtual {v13}, Ljava/net/URI;->getPath()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v13

    .line 200
    const-string v14, "uri"

    .line 201
    .line 202
    invoke-static {v15, v14, v13}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->addKeyVal(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    iget-object v14, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 206
    .line 207
    invoke-virtual {v14}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v14

    .line 211
    check-cast v14, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 212
    .line 213
    iget-object v14, v14, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->qop:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

    .line 214
    .line 215
    sget-object v10, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;->AUTH_INT:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

    .line 216
    .line 217
    if-ne v14, v10, :cond_5

    .line 218
    .line 219
    invoke-virtual/range {p1 .. p1}, Lcom/sun/jersey/api/client/ClientRequest;->getEntity()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v10

    .line 223
    if-eqz v10, :cond_5

    .line 224
    .line 225
    invoke-virtual/range {p1 .. p1}, Lcom/sun/jersey/api/client/ClientRequest;->getMethod()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v10

    .line 229
    invoke-virtual/range {p1 .. p1}, Lcom/sun/jersey/api/client/ClientRequest;->getEntity()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v14

    .line 233
    invoke-virtual {v14}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v14

    .line 237
    filled-new-array {v10, v13, v14}, [Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v10

    .line 241
    invoke-static {v10}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->concatMD5([Ljava/lang/String;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v10

    .line 245
    goto :goto_1

    .line 246
    :cond_5
    invoke-virtual/range {p1 .. p1}, Lcom/sun/jersey/api/client/ClientRequest;->getMethod()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v10

    .line 250
    filled-new-array {v10, v13}, [Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v10

    .line 254
    invoke-static {v10}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->concatMD5([Ljava/lang/String;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v10

    .line 258
    :goto_1
    iget-object v13, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 259
    .line 260
    invoke-virtual {v13}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v13

    .line 264
    check-cast v13, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 265
    .line 266
    iget-object v13, v13, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->qop:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

    .line 267
    .line 268
    if-nez v13, :cond_6

    .line 269
    .line 270
    iget-object v2, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 271
    .line 272
    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    check-cast v2, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 277
    .line 278
    iget-object v2, v2, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->nextNonce:Ljava/lang/String;

    .line 279
    .line 280
    filled-new-array {v12, v2, v10}, [Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    invoke-static {v2}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->concatMD5([Ljava/lang/String;)Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    move-object/from16 v18, v8

    .line 289
    .line 290
    move-object v8, v15

    .line 291
    goto :goto_2

    .line 292
    :cond_6
    const/4 v13, 0x4

    .line 293
    invoke-virtual {v0, v13}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->randHexBytes(I)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v14

    .line 297
    iget-object v13, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 298
    .line 299
    invoke-virtual {v13}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v13

    .line 303
    check-cast v13, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 304
    .line 305
    iget v13, v13, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->counter:I

    .line 306
    .line 307
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 308
    .line 309
    .line 310
    move-result-object v13

    .line 311
    move-object/from16 v18, v8

    .line 312
    .line 313
    new-array v8, v1, [Ljava/lang/Object;

    .line 314
    .line 315
    aput-object v13, v8, v11

    .line 316
    .line 317
    const-string v13, "%08x"

    .line 318
    .line 319
    invoke-static {v13, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v8

    .line 323
    iget-object v13, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 324
    .line 325
    invoke-virtual {v13}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v13

    .line 329
    check-cast v13, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 330
    .line 331
    iget v11, v13, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->counter:I

    .line 332
    .line 333
    add-int/2addr v11, v1

    .line 334
    iput v11, v13, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->counter:I

    .line 335
    .line 336
    const-string v11, "cnonce"

    .line 337
    .line 338
    invoke-static {v15, v11, v14}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->addKeyVal(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    const-string v11, "nc"

    .line 342
    .line 343
    const/4 v13, 0x0

    .line 344
    invoke-static {v15, v11, v8, v13}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->addKeyVal(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 345
    .line 346
    .line 347
    iget-object v11, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 348
    .line 349
    invoke-virtual {v11}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v11

    .line 353
    check-cast v11, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 354
    .line 355
    iget-object v13, v11, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->nextNonce:Ljava/lang/String;

    .line 356
    .line 357
    move-object v11, v14

    .line 358
    move-object v14, v8

    .line 359
    move-object v8, v15

    .line 360
    move-object v15, v11

    .line 361
    move-object/from16 v16, v2

    .line 362
    .line 363
    move-object/from16 v17, v10

    .line 364
    .line 365
    filled-new-array/range {v12 .. v17}, [Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    invoke-static {v2}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->concatMD5([Ljava/lang/String;)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    :goto_2
    const-string v10, "response"

    .line 374
    .line 375
    invoke-static {v8, v10, v2}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->addKeyVal(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->length()I

    .line 379
    .line 380
    .line 381
    move-result v2

    .line 382
    sub-int/2addr v2, v1

    .line 383
    invoke-virtual {v8, v2}, Ljava/lang/StringBuffer;->deleteCharAt(I)Ljava/lang/StringBuffer;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    invoke-virtual/range {p1 .. p1}, Lcom/sun/jersey/api/client/ClientRequest;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 391
    .line 392
    .line 393
    move-result-object v8

    .line 394
    const-string v10, "Authorization"

    .line 395
    .line 396
    invoke-interface {v8, v10, v2}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 397
    .line 398
    .line 399
    goto :goto_3

    .line 400
    :cond_7
    move-object/from16 v18, v8

    .line 401
    .line 402
    const/4 v13, 0x0

    .line 403
    const/4 v1, 0x0

    .line 404
    :goto_3
    invoke-virtual/range {p0 .. p0}, Lcom/sun/jersey/api/client/filter/ClientFilter;->getNext()Lcom/sun/jersey/api/client/ClientHandler;

    .line 405
    .line 406
    .line 407
    move-result-object v2

    .line 408
    move-object/from16 v8, p1

    .line 409
    .line 410
    invoke-interface {v2, v8}, Lcom/sun/jersey/api/client/ClientHandler;->handle(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/ClientResponse;

    .line 411
    .line 412
    .line 413
    move-result-object v2

    .line 414
    invoke-virtual {v2}, Lcom/sun/jersey/api/client/ClientResponse;->getClientResponseStatus()Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 415
    .line 416
    .line 417
    move-result-object v10

    .line 418
    sget-object v11, Lcom/sun/jersey/api/client/ClientResponse$Status;->UNAUTHORIZED:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 419
    .line 420
    if-ne v10, v11, :cond_d

    .line 421
    .line 422
    invoke-virtual {v2}, Lcom/sun/jersey/api/client/ClientResponse;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 423
    .line 424
    .line 425
    move-result-object v10

    .line 426
    const-string v11, "WWW-Authenticate"

    .line 427
    .line 428
    invoke-interface {v10, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v10

    .line 432
    check-cast v10, Ljava/util/Collection;

    .line 433
    .line 434
    invoke-static {v10}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->parseHeaders(Ljava/util/Collection;)Ljava/util/HashMap;

    .line 435
    .line 436
    .line 437
    move-result-object v10

    .line 438
    if-nez v10, :cond_8

    .line 439
    .line 440
    return-object v2

    .line 441
    :cond_8
    iget-object v11, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 442
    .line 443
    invoke-virtual {v11}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v11

    .line 447
    check-cast v11, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 448
    .line 449
    invoke-virtual {v10, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v7

    .line 453
    check-cast v7, Ljava/lang/String;

    .line 454
    .line 455
    iput-object v7, v11, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->realm:Ljava/lang/String;

    .line 456
    .line 457
    iget-object v7, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 458
    .line 459
    invoke-virtual {v7}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object v7

    .line 463
    check-cast v7, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 464
    .line 465
    invoke-virtual {v10, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v6

    .line 469
    check-cast v6, Ljava/lang/String;

    .line 470
    .line 471
    iput-object v6, v7, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->nextNonce:Ljava/lang/String;

    .line 472
    .line 473
    iget-object v6, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 474
    .line 475
    invoke-virtual {v6}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v6

    .line 479
    check-cast v6, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 480
    .line 481
    invoke-virtual {v10, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v5

    .line 485
    check-cast v5, Ljava/lang/String;

    .line 486
    .line 487
    iput-object v5, v6, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->opaque:Ljava/lang/String;

    .line 488
    .line 489
    iget-object v5, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 490
    .line 491
    invoke-virtual {v5}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v5

    .line 495
    check-cast v5, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 496
    .line 497
    invoke-virtual {v10, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object v4

    .line 501
    check-cast v4, Ljava/lang/String;

    .line 502
    .line 503
    iput-object v4, v5, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->algorithm:Ljava/lang/String;

    .line 504
    .line 505
    iget-object v4, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 506
    .line 507
    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v4

    .line 511
    check-cast v4, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 512
    .line 513
    const-string v5, "domain"

    .line 514
    .line 515
    invoke-virtual {v10, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    move-result-object v5

    .line 519
    check-cast v5, Ljava/lang/String;

    .line 520
    .line 521
    iput-object v5, v4, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->domain:Ljava/lang/String;

    .line 522
    .line 523
    invoke-virtual {v10, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v3

    .line 527
    check-cast v3, Ljava/lang/String;

    .line 528
    .line 529
    if-nez v3, :cond_9

    .line 530
    .line 531
    iget-object v3, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 532
    .line 533
    invoke-virtual {v3}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object v3

    .line 537
    check-cast v3, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 538
    .line 539
    const/4 v4, 0x0

    .line 540
    iput-object v4, v3, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->qop:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

    .line 541
    .line 542
    goto :goto_4

    .line 543
    :cond_9
    invoke-virtual {v3, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 544
    .line 545
    .line 546
    move-result v4

    .line 547
    if-eqz v4, :cond_a

    .line 548
    .line 549
    iget-object v3, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 550
    .line 551
    invoke-virtual {v3}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object v3

    .line 555
    check-cast v3, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 556
    .line 557
    sget-object v4, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;->AUTH_INT:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

    .line 558
    .line 559
    iput-object v4, v3, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->qop:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

    .line 560
    .line 561
    goto :goto_4

    .line 562
    :cond_a
    move-object/from16 v4, v18

    .line 563
    .line 564
    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 565
    .line 566
    .line 567
    move-result v3

    .line 568
    if-eqz v3, :cond_b

    .line 569
    .line 570
    iget-object v3, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 571
    .line 572
    invoke-virtual {v3}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 573
    .line 574
    .line 575
    move-result-object v3

    .line 576
    check-cast v3, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 577
    .line 578
    sget-object v4, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;->AUTH:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

    .line 579
    .line 580
    iput-object v4, v3, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->qop:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

    .line 581
    .line 582
    goto :goto_4

    .line 583
    :cond_b
    iget-object v3, v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->state:Ljava/lang/ThreadLocal;

    .line 584
    .line 585
    invoke-virtual {v3}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v3

    .line 589
    check-cast v3, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    .line 590
    .line 591
    const/4 v4, 0x0

    .line 592
    iput-object v4, v3, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->qop:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

    .line 593
    .line 594
    :goto_4
    const-string v3, "stale"

    .line 595
    .line 596
    invoke-virtual {v10, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v3

    .line 600
    check-cast v3, Ljava/lang/String;

    .line 601
    .line 602
    if-eqz v3, :cond_c

    .line 603
    .line 604
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object v3

    .line 608
    const-string v4, "true"

    .line 609
    .line 610
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 611
    .line 612
    .line 613
    move-result v3

    .line 614
    if-eqz v3, :cond_c

    .line 615
    .line 616
    goto :goto_5

    .line 617
    :cond_c
    if-nez v1, :cond_d

    .line 618
    .line 619
    :goto_5
    invoke-virtual/range {p0 .. p1}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->handle(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/ClientResponse;

    .line 620
    .line 621
    .line 622
    move-result-object v1

    .line 623
    return-object v1

    .line 624
    :cond_d
    return-object v2
.end method

.method public randHexBytes(I)Ljava/lang/String;
    .locals 1

    .line 1
    new-array p1, p1, [B

    .line 2
    .line 3
    sget-object v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->randomGenerator:Ljava/security/SecureRandom;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;->convertToHex([B)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
