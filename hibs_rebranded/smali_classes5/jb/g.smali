.class public Ljb/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHb/a;


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Ldb/d;Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;[B)LLb/y;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "Authorization"

    .line 2
    .line 3
    invoke-interface {p1, v0}, Ljavax/servlet/http/HttpServletRequest;->getHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "WWW-Authenticate"

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz p1, :cond_3

    .line 12
    .line 13
    const-string v3, "NTLM "

    .line 14
    .line 15
    invoke-virtual {p1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_3

    .line 20
    .line 21
    const/4 v4, 0x5

    .line 22
    invoke-virtual {p1, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, Lorg/bouncycastle/util/encoders/Base64;->decode(Ljava/lang/String;)[B

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/16 v4, 0x8

    .line 31
    .line 32
    aget-byte v4, p1, v4

    .line 33
    .line 34
    const/4 v5, 0x1

    .line 35
    if-ne v4, v5, :cond_0

    .line 36
    .line 37
    new-instance v4, LHb/c;

    .line 38
    .line 39
    invoke-direct {v4, p1}, LHb/c;-><init>([B)V

    .line 40
    .line 41
    .line 42
    new-instance p1, LHb/d;

    .line 43
    .line 44
    invoke-direct {p1, p0, v4, p3, v1}, LHb/d;-><init>(Ldb/d;LHb/c;[BLjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    new-instance p0, Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {p1}, LHb/d;->i()[B

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {p1}, Lorg/bouncycastle/util/encoders/Base64;->encode([B)[B

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const-string p3, "US-ASCII"

    .line 58
    .line 59
    invoke-direct {p0, p1, p3}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 60
    .line 61
    .line 62
    new-instance p1, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-interface {p2, v0, p0}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    const/4 p0, 0x3

    .line 82
    if-ne v4, p0, :cond_4

    .line 83
    .line 84
    new-instance p0, LHb/e;

    .line 85
    .line 86
    invoke-direct {p0, p1}, LHb/e;-><init>([B)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, LHb/e;->r()[B

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-nez p1, :cond_1

    .line 94
    .line 95
    new-array p1, v2, [B

    .line 96
    .line 97
    :cond_1
    move-object v7, p1

    .line 98
    invoke-virtual {p0}, LHb/e;->y()[B

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    if-nez p1, :cond_2

    .line 103
    .line 104
    new-array p1, v2, [B

    .line 105
    .line 106
    :cond_2
    move-object v8, p1

    .line 107
    new-instance p1, LLb/y;

    .line 108
    .line 109
    invoke-virtual {p0}, LHb/e;->p()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {p0}, LHb/e;->B()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    move-object v3, p1

    .line 118
    move-object v6, p3

    .line 119
    invoke-direct/range {v3 .. v8}, LLb/y;-><init>(Ljava/lang/String;Ljava/lang/String;[B[B[B)V

    .line 120
    .line 121
    .line 122
    return-object p1

    .line 123
    :cond_3
    const-string p0, "NTLM"

    .line 124
    .line 125
    invoke-interface {p2, v0, p0}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    :cond_4
    :goto_0
    const/16 p0, 0x191

    .line 129
    .line 130
    invoke-interface {p2, p0}, Ljavax/servlet/http/HttpServletResponse;->setStatus(I)V

    .line 131
    .line 132
    .line 133
    invoke-interface {p2, v2}, Ljavax/servlet/ServletResponse;->setContentLength(I)V

    .line 134
    .line 135
    .line 136
    invoke-interface {p2}, Ljavax/servlet/ServletResponse;->flushBuffer()V

    .line 137
    .line 138
    .line 139
    return-object v1
.end method


# virtual methods
.method public b(Ldb/d;Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;[B)LLb/y;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2, p3, p4}, Ljb/g;->a(Ldb/d;Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;[B)LLb/y;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
