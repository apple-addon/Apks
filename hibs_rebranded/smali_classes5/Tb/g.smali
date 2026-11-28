.class public LTb/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWb/a;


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

.method public static a(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;[B)LXb/v;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljavax/servlet/ServletException;
        }
    .end annotation

    .line 1
    const-string v0, "Authorization"

    .line 2
    .line 3
    invoke-interface {p0, v0}, Ljavax/servlet/http/HttpServletRequest;->getHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "WWW-Authenticate"

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz p0, :cond_3

    .line 12
    .line 13
    const-string v3, "NTLM "

    .line 14
    .line 15
    invoke-virtual {p0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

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
    invoke-virtual {p0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0}, LYb/a;->a(Ljava/lang/String;)[B

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const/16 v4, 0x8

    .line 31
    .line 32
    aget-byte v4, p0, v4

    .line 33
    .line 34
    const/4 v5, 0x1

    .line 35
    if-ne v4, v5, :cond_0

    .line 36
    .line 37
    new-instance v4, LWb/c;

    .line 38
    .line 39
    invoke-direct {v4, p0}, LWb/c;-><init>([B)V

    .line 40
    .line 41
    .line 42
    new-instance p0, LWb/d;

    .line 43
    .line 44
    invoke-direct {p0, v4, p2, v1}, LWb/d;-><init>(LWb/c;[BLjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, LWb/d;->i()[B

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-static {p0}, LYb/a;->b([B)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    new-instance p2, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-interface {p1, v0, p0}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    const/4 v0, 0x3

    .line 75
    if-ne v4, v0, :cond_4

    .line 76
    .line 77
    new-instance p1, LWb/e;

    .line 78
    .line 79
    invoke-direct {p1, p0}, LWb/e;-><init>([B)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, LWb/e;->t()[B

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-nez p0, :cond_1

    .line 87
    .line 88
    new-array p0, v2, [B

    .line 89
    .line 90
    :cond_1
    move-object v7, p0

    .line 91
    invoke-virtual {p1}, LWb/e;->y()[B

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    if-nez p0, :cond_2

    .line 96
    .line 97
    new-array p0, v2, [B

    .line 98
    .line 99
    :cond_2
    move-object v8, p0

    .line 100
    new-instance p0, LXb/v;

    .line 101
    .line 102
    invoke-virtual {p1}, LWb/e;->s()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-virtual {p1}, LWb/e;->B()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    move-object v3, p0

    .line 111
    move-object v6, p2

    .line 112
    invoke-direct/range {v3 .. v8}, LXb/v;-><init>(Ljava/lang/String;Ljava/lang/String;[B[B[B)V

    .line 113
    .line 114
    .line 115
    return-object p0

    .line 116
    :cond_3
    const-string p0, "NTLM"

    .line 117
    .line 118
    invoke-interface {p1, v0, p0}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    :cond_4
    :goto_0
    const/16 p0, 0x191

    .line 122
    .line 123
    invoke-interface {p1, p0}, Ljavax/servlet/http/HttpServletResponse;->setStatus(I)V

    .line 124
    .line 125
    .line 126
    invoke-interface {p1, v2}, Ljavax/servlet/ServletResponse;->setContentLength(I)V

    .line 127
    .line 128
    .line 129
    invoke-interface {p1}, Ljavax/servlet/ServletResponse;->flushBuffer()V

    .line 130
    .line 131
    .line 132
    return-object v1
.end method


# virtual methods
.method public b(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;[B)LXb/v;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljavax/servlet/ServletException;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2, p3}, LTb/g;->a(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;[B)LXb/v;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
