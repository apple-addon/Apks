.class public Ljb/b;
.super Ljavax/servlet/http/HttpServlet;
.source "SourceFile"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final h:Lorg/slf4j/Logger;

.field private static final serialVersionUID:J = -0x3565246264ccf0acL


# instance fields
.field public a:Ljava/lang/String;

.field public b:Z

.field public c:Z

.field public d:Z

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Ldb/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Ljb/b;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ljb/b;->h:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljavax/servlet/http/HttpServlet;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static i(Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    .line 1
    const/16 v0, 0x100

    .line 2
    .line 3
    new-array v0, v0, [C

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    :goto_0
    const/16 v5, 0x2f

    .line 16
    .line 17
    if-ge v4, v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    .line 20
    .line 21
    .line 22
    move-result v6

    .line 23
    if-ne v6, v5, :cond_1

    .line 24
    .line 25
    add-int/lit8 v4, v4, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    if-ne v4, v2, :cond_2

    .line 29
    .line 30
    return-object v1

    .line 31
    :cond_2
    const/4 v1, 0x0

    .line 32
    :goto_1
    if-ge v4, v2, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    if-eq v6, v5, :cond_3

    .line 39
    .line 40
    add-int/lit8 v7, v1, 0x1

    .line 41
    .line 42
    aput-char v6, v0, v1

    .line 43
    .line 44
    add-int/lit8 v4, v4, 0x1

    .line 45
    .line 46
    move v1, v7

    .line 47
    goto :goto_1

    .line 48
    :cond_3
    :goto_2
    if-ge v4, v2, :cond_4

    .line 49
    .line 50
    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-ne v6, v5, :cond_4

    .line 55
    .line 56
    add-int/lit8 v4, v4, 0x1

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_4
    if-ge v4, v2, :cond_6

    .line 60
    .line 61
    add-int/lit8 v6, v1, 0x1

    .line 62
    .line 63
    aput-char v5, v0, v1

    .line 64
    .line 65
    :goto_3
    add-int/lit8 v1, v6, 0x1

    .line 66
    .line 67
    add-int/lit8 v7, v4, 0x1

    .line 68
    .line 69
    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    aput-char v4, v0, v6

    .line 74
    .line 75
    if-ge v7, v2, :cond_6

    .line 76
    .line 77
    if-ne v4, v5, :cond_5

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_5
    move v6, v1

    .line 81
    move v4, v7

    .line 82
    goto :goto_3

    .line 83
    :cond_6
    :goto_4
    new-instance p0, Ljava/lang/String;

    .line 84
    .line 85
    invoke-direct {p0, v0, v3, v1}, Ljava/lang/String;-><init>([CII)V

    .line 86
    .line 87
    .line 88
    return-object p0
.end method


# virtual methods
.method public a(LLb/P;Ljava/lang/String;LLb/P;)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LLb/P;->e0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p3}, LLb/P;->e0()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, -0x1

    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1}, LLb/P;->e0()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    const/4 v2, -0x1

    .line 20
    :cond_0
    return v2

    .line 21
    :cond_1
    invoke-virtual {p1}, LLb/P;->e0()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p3}, LLb/P;->getName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p2, p1}, Ljava/lang/String;->compareToIgnoreCase(Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :cond_2
    invoke-virtual {p1}, LLb/P;->l()J

    .line 37
    .line 38
    .line 39
    move-result-wide p1

    .line 40
    invoke-virtual {p3}, LLb/P;->l()J

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    cmp-long p3, p1, v0

    .line 45
    .line 46
    if-lez p3, :cond_3

    .line 47
    .line 48
    const/4 v2, -0x1

    .line 49
    :cond_3
    return v2
.end method

.method public b(LLb/P;Ljava/lang/String;LLb/P;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LLb/P;->e0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p3}, LLb/P;->e0()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, LLb/P;->e0()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/4 p1, -0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x1

    .line 20
    :goto_0
    return p1

    .line 21
    :cond_1
    invoke-virtual {p3}, LLb/P;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p2, p1}, Ljava/lang/String;->compareToIgnoreCase(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public c(LLb/P;Ljava/lang/String;LLb/P;)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LLb/P;->e0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p3}, LLb/P;->e0()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, -0x1

    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1}, LLb/P;->e0()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    const/4 v2, -0x1

    .line 20
    :cond_0
    return v2

    .line 21
    :cond_1
    invoke-virtual {p1}, LLb/P;->e0()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p3}, LLb/P;->getName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p2, p1}, Ljava/lang/String;->compareToIgnoreCase(Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :cond_2
    invoke-virtual {p1}, LLb/P;->length()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    invoke-virtual {p3}, LLb/P;->length()J

    .line 41
    .line 42
    .line 43
    move-result-wide v4

    .line 44
    sub-long/2addr v0, v4

    .line 45
    const-wide/16 v4, 0x0

    .line 46
    .line 47
    cmp-long p1, v0, v4

    .line 48
    .line 49
    if-nez p1, :cond_3

    .line 50
    .line 51
    invoke-virtual {p3}, LLb/P;->getName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p2, p1}, Ljava/lang/String;->compareToIgnoreCase(Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1

    .line 60
    :cond_3
    if-lez p1, :cond_4

    .line 61
    .line 62
    const/4 v2, -0x1

    .line 63
    :cond_4
    return v2
.end method

.method public d(LLb/P;Ljava/lang/String;LLb/P;)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LLb/P;->e0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p3}, LLb/P;->e0()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, -0x1

    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1}, LLb/P;->e0()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    const/4 v2, -0x1

    .line 20
    :cond_0
    return v2

    .line 21
    :cond_1
    invoke-virtual {p3}, LLb/P;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-virtual {p1}, LLb/P;->e0()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    invoke-virtual {p2, p3}, Ljava/lang/String;->compareToIgnoreCase(Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :cond_2
    const/16 p1, 0x2e

    .line 37
    .line 38
    invoke-virtual {p2, p1}, Ljava/lang/String;->lastIndexOf(I)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    const-string v1, ""

    .line 43
    .line 44
    if-ne v0, v3, :cond_3

    .line 45
    .line 46
    move-object v0, v1

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    add-int/2addr v0, v2

    .line 49
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :goto_0
    invoke-virtual {p3, p1}, Ljava/lang/String;->lastIndexOf(I)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-ne p1, v3, :cond_4

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_4
    add-int/2addr p1, v2

    .line 61
    invoke-virtual {p3, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/String;->compareToIgnoreCase(Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-nez p1, :cond_5

    .line 70
    .line 71
    invoke-virtual {p2, p3}, Ljava/lang/String;->compareToIgnoreCase(Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    :cond_5
    return p1
.end method

.method public doGet(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;)V
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljavax/servlet/ServletException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    invoke-interface {v2, v4}, Ljavax/servlet/http/HttpServletRequest;->getSession(Z)Ljavax/servlet/http/HttpSession;

    .line 9
    .line 10
    .line 11
    move-result-object v5

    .line 12
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/http/HttpServletRequest;->getPathInfo()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/16 v6, 0x2f

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-static {v0}, Ljb/b;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v9

    .line 24
    if-eqz v9, :cond_0

    .line 25
    .line 26
    invoke-virtual {v9, v6}, Ljava/lang/String;->indexOf(I)I

    .line 27
    .line 28
    .line 29
    move-result v10

    .line 30
    if-lez v10, :cond_0

    .line 31
    .line 32
    invoke-virtual {v9, v4, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v9

    .line 36
    invoke-virtual {v9}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v9

    .line 40
    const/4 v10, 0x0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    :goto_0
    const/4 v10, 0x1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/4 v9, 0x0

    .line 45
    goto :goto_0

    .line 46
    :goto_1
    const-string v11, "Authorization"

    .line 47
    .line 48
    invoke-interface {v2, v11}, Ljavax/servlet/http/HttpServletRequest;->getHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v11

    .line 52
    iget-boolean v12, v1, Ljb/b;->c:Z

    .line 53
    .line 54
    if-eqz v12, :cond_3

    .line 55
    .line 56
    iget-boolean v12, v1, Ljb/b;->d:Z

    .line 57
    .line 58
    if-nez v12, :cond_2

    .line 59
    .line 60
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/ServletRequest;->isSecure()Z

    .line 61
    .line 62
    .line 63
    move-result v12

    .line 64
    if-eqz v12, :cond_3

    .line 65
    .line 66
    :cond_2
    const/4 v12, 0x1

    .line 67
    goto :goto_2

    .line 68
    :cond_3
    const/4 v12, 0x0

    .line 69
    :goto_2
    const-string v14, "close"

    .line 70
    .line 71
    const-string v15, "Connection"

    .line 72
    .line 73
    const-string v13, "\""

    .line 74
    .line 75
    const-string v6, "Basic realm=\""

    .line 76
    .line 77
    const-string v4, "NTLM"

    .line 78
    .line 79
    const-string v7, "npa-"

    .line 80
    .line 81
    const-string v8, "WWW-Authenticate"

    .line 82
    .line 83
    move-object/from16 v17, v14

    .line 84
    .line 85
    if-eqz v11, :cond_10

    .line 86
    .line 87
    const-string v14, "NTLM "

    .line 88
    .line 89
    invoke-virtual {v11, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 90
    .line 91
    .line 92
    move-result v18

    .line 93
    if-nez v18, :cond_5

    .line 94
    .line 95
    move-object/from16 v18, v15

    .line 96
    .line 97
    if-eqz v12, :cond_4

    .line 98
    .line 99
    const-string v15, "Basic "

    .line 100
    .line 101
    invoke-virtual {v11, v15}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 102
    .line 103
    .line 104
    move-result v15

    .line 105
    if-eqz v15, :cond_4

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_4
    :goto_3
    const/4 v14, 0x0

    .line 109
    goto/16 :goto_b

    .line 110
    .line 111
    :cond_5
    move-object/from16 v18, v15

    .line 112
    .line 113
    :goto_4
    invoke-virtual {v11, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 114
    .line 115
    .line 116
    move-result v14

    .line 117
    if-eqz v14, :cond_8

    .line 118
    .line 119
    invoke-virtual/range {p0 .. p0}, Ljb/b;->g()Ldb/d;

    .line 120
    .line 121
    .line 122
    move-result-object v11

    .line 123
    invoke-interface {v11}, Ldb/d;->g()Ldb/r;

    .line 124
    .line 125
    .line 126
    move-result-object v11

    .line 127
    if-eqz v0, :cond_7

    .line 128
    .line 129
    if-nez v9, :cond_6

    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_6
    invoke-interface {v11, v9, v10}, Ldb/r;->i(Ljava/lang/String;Z)Ldb/b;

    .line 133
    .line 134
    .line 135
    move-result-object v10

    .line 136
    goto :goto_6

    .line 137
    :cond_7
    :goto_5
    const-string v10, "\u0001\u0002__MSBROWSE__\u0002"

    .line 138
    .line 139
    const/4 v14, 0x0

    .line 140
    const/4 v15, 0x1

    .line 141
    invoke-interface {v11, v10, v15, v14}, Ldb/r;->b(Ljava/lang/String;ILjava/lang/String;)Ldb/s;

    .line 142
    .line 143
    .line 144
    move-result-object v10

    .line 145
    invoke-interface {v10}, Ldb/b;->e()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v10

    .line 149
    invoke-interface {v11, v10}, Ldb/r;->k(Ljava/lang/String;)Ldb/b;

    .line 150
    .line 151
    .line 152
    move-result-object v10

    .line 153
    :goto_6
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/http/HttpServletRequest;->getSession()Ljavax/servlet/http/HttpSession;

    .line 154
    .line 155
    .line 156
    invoke-virtual/range {p0 .. p0}, Ljb/b;->g()Ldb/d;

    .line 157
    .line 158
    .line 159
    move-result-object v11

    .line 160
    invoke-interface {v11}, Ldb/d;->j()Ldb/J;

    .line 161
    .line 162
    .line 163
    move-result-object v11

    .line 164
    invoke-virtual/range {p0 .. p0}, Ljb/b;->g()Ldb/d;

    .line 165
    .line 166
    .line 167
    move-result-object v14

    .line 168
    invoke-interface {v11, v14, v10}, Ldb/J;->c(Ldb/d;Ldb/b;)[B

    .line 169
    .line 170
    .line 171
    move-result-object v10

    .line 172
    invoke-virtual/range {p0 .. p0}, Ljb/b;->g()Ldb/d;

    .line 173
    .line 174
    .line 175
    move-result-object v11

    .line 176
    invoke-static {v11, v2, v3, v10}, Ljb/g;->a(Ldb/d;Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;[B)LLb/y;

    .line 177
    .line 178
    .line 179
    move-result-object v10

    .line 180
    if-nez v10, :cond_e

    .line 181
    .line 182
    return-void

    .line 183
    :cond_8
    new-instance v10, Ljava/lang/String;

    .line 184
    .line 185
    const/4 v14, 0x6

    .line 186
    invoke-virtual {v11, v14}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v11

    .line 190
    invoke-static {v11}, Lorg/bouncycastle/util/encoders/Base64;->decode(Ljava/lang/String;)[B

    .line 191
    .line 192
    .line 193
    move-result-object v11

    .line 194
    const-string v14, "US-ASCII"

    .line 195
    .line 196
    invoke-direct {v10, v11, v14}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 197
    .line 198
    .line 199
    const/16 v11, 0x3a

    .line 200
    .line 201
    invoke-virtual {v10, v11}, Ljava/lang/String;->indexOf(I)I

    .line 202
    .line 203
    .line 204
    move-result v11

    .line 205
    const/4 v14, -0x1

    .line 206
    if-eq v11, v14, :cond_9

    .line 207
    .line 208
    const/4 v15, 0x0

    .line 209
    invoke-virtual {v10, v15, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v16

    .line 213
    move-object/from16 v15, v16

    .line 214
    .line 215
    goto :goto_7

    .line 216
    :cond_9
    move-object v15, v10

    .line 217
    :goto_7
    if-eq v11, v14, :cond_a

    .line 218
    .line 219
    const/16 v16, 0x1

    .line 220
    .line 221
    add-int/lit8 v11, v11, 0x1

    .line 222
    .line 223
    invoke-virtual {v10, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v10

    .line 227
    goto :goto_8

    .line 228
    :cond_a
    const-string v10, ""

    .line 229
    .line 230
    :goto_8
    const/16 v11, 0x5c

    .line 231
    .line 232
    invoke-virtual {v15, v11}, Ljava/lang/String;->indexOf(I)I

    .line 233
    .line 234
    .line 235
    move-result v11

    .line 236
    if-ne v11, v14, :cond_b

    .line 237
    .line 238
    const/16 v14, 0x2f

    .line 239
    .line 240
    invoke-virtual {v15, v14}, Ljava/lang/String;->indexOf(I)I

    .line 241
    .line 242
    .line 243
    move-result v11

    .line 244
    const/4 v14, -0x1

    .line 245
    :cond_b
    if-eq v11, v14, :cond_c

    .line 246
    .line 247
    const/4 v14, 0x0

    .line 248
    invoke-virtual {v15, v14, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v19

    .line 252
    move-object/from16 v14, v19

    .line 253
    .line 254
    :goto_9
    const/4 v2, -0x1

    .line 255
    goto :goto_a

    .line 256
    :cond_c
    iget-object v14, v1, Ljb/b;->f:Ljava/lang/String;

    .line 257
    .line 258
    goto :goto_9

    .line 259
    :goto_a
    if-eq v11, v2, :cond_d

    .line 260
    .line 261
    const/4 v2, 0x1

    .line 262
    add-int/2addr v11, v2

    .line 263
    invoke-virtual {v15, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v15

    .line 267
    :cond_d
    new-instance v2, LLb/y;

    .line 268
    .line 269
    invoke-virtual/range {p0 .. p0}, Ljb/b;->g()Ldb/d;

    .line 270
    .line 271
    .line 272
    move-result-object v11

    .line 273
    invoke-direct {v2, v11, v14, v15, v10}, LLb/y;-><init>(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    move-object v10, v2

    .line 277
    :cond_e
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/http/HttpServletRequest;->getSession()Ljavax/servlet/http/HttpSession;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    new-instance v11, Ljava/lang/StringBuilder;

    .line 282
    .line 283
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v11

    .line 296
    invoke-interface {v2, v11, v10}, Ljavax/servlet/http/HttpSession;->setAttribute(Ljava/lang/String;Ljava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    :cond_f
    move-object/from16 v2, v17

    .line 300
    .line 301
    move-object/from16 v10, v18

    .line 302
    .line 303
    goto :goto_c

    .line 304
    :cond_10
    move-object/from16 v18, v15

    .line 305
    .line 306
    goto/16 :goto_3

    .line 307
    .line 308
    :goto_b
    iget-boolean v2, v1, Ljb/b;->b:Z

    .line 309
    .line 310
    if-nez v2, :cond_f

    .line 311
    .line 312
    if-eqz v5, :cond_11

    .line 313
    .line 314
    new-instance v2, Ljava/lang/StringBuilder;

    .line 315
    .line 316
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    invoke-interface {v5, v2}, Ljavax/servlet/http/HttpSession;->getAttribute(Ljava/lang/String;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    check-cast v2, LLb/y;

    .line 334
    .line 335
    move-object v14, v2

    .line 336
    :cond_11
    if-nez v14, :cond_f

    .line 337
    .line 338
    invoke-interface {v3, v8, v4}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    if-eqz v12, :cond_12

    .line 342
    .line 343
    new-instance v0, Ljava/lang/StringBuilder;

    .line 344
    .line 345
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    iget-object v2, v1, Ljb/b;->e:Ljava/lang/String;

    .line 352
    .line 353
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    invoke-interface {v3, v8, v0}, Ljavax/servlet/http/HttpServletResponse;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    :cond_12
    move-object/from16 v2, v17

    .line 367
    .line 368
    move-object/from16 v10, v18

    .line 369
    .line 370
    invoke-interface {v3, v10, v2}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    const/16 v2, 0x191

    .line 374
    .line 375
    invoke-interface {v3, v2}, Ljavax/servlet/http/HttpServletResponse;->setStatus(I)V

    .line 376
    .line 377
    .line 378
    invoke-interface/range {p2 .. p2}, Ljavax/servlet/ServletResponse;->flushBuffer()V

    .line 379
    .line 380
    .line 381
    return-void

    .line 382
    :goto_c
    :try_start_0
    invoke-virtual {v1, v0, v9}, Ljb/b;->h(Ljava/lang/String;Ljava/lang/String;)LLb/P;

    .line 383
    .line 384
    .line 385
    move-result-object v11
    :try_end_0
    .catch LLb/K; {:try_start_0 .. :try_end_0} :catch_3
    .catch LLb/d; {:try_start_0 .. :try_end_0} :catch_2

    .line 386
    :try_start_1
    invoke-virtual {v11}, LLb/P;->e0()Z

    .line 387
    .line 388
    .line 389
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 390
    if-eqz v0, :cond_13

    .line 391
    .line 392
    move-object/from16 v14, p1

    .line 393
    .line 394
    :try_start_2
    invoke-virtual {v1, v14, v3, v11}, Ljb/b;->e(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;LLb/P;)V

    .line 395
    .line 396
    .line 397
    goto :goto_e

    .line 398
    :catchall_0
    move-exception v0

    .line 399
    :goto_d
    move-object v15, v0

    .line 400
    goto :goto_f

    .line 401
    :cond_13
    move-object/from16 v14, p1

    .line 402
    .line 403
    invoke-virtual {v1, v14, v3, v11}, Ljb/b;->f(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;LLb/P;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 404
    .line 405
    .line 406
    :goto_e
    :try_start_3
    invoke-virtual {v11}, LLb/P;->close()V
    :try_end_3
    .catch LLb/K; {:try_start_3 .. :try_end_3} :catch_1
    .catch LLb/d; {:try_start_3 .. :try_end_3} :catch_0

    .line 407
    .line 408
    .line 409
    return-void

    .line 410
    :catch_0
    move-exception v0

    .line 411
    goto :goto_11

    .line 412
    :catch_1
    move-exception v0

    .line 413
    goto :goto_12

    .line 414
    :catchall_1
    move-exception v0

    .line 415
    move-object/from16 v14, p1

    .line 416
    .line 417
    goto :goto_d

    .line 418
    :goto_f
    :try_start_4
    throw v15
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 419
    :catchall_2
    move-exception v0

    .line 420
    move-object/from16 v16, v0

    .line 421
    .line 422
    if-eqz v11, :cond_14

    .line 423
    .line 424
    :try_start_5
    invoke-virtual {v11}, LLb/P;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 425
    .line 426
    .line 427
    goto :goto_10

    .line 428
    :catchall_3
    move-exception v0

    .line 429
    move-object v11, v0

    .line 430
    :try_start_6
    invoke-virtual {v15, v11}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 431
    .line 432
    .line 433
    :cond_14
    :goto_10
    throw v16
    :try_end_6
    .catch LLb/K; {:try_start_6 .. :try_end_6} :catch_1
    .catch LLb/d; {:try_start_6 .. :try_end_6} :catch_0

    .line 434
    :catch_2
    move-exception v0

    .line 435
    move-object/from16 v14, p1

    .line 436
    .line 437
    :goto_11
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/http/HttpServletRequest;->getRequestURL()Ljava/lang/StringBuffer;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/http/HttpServletRequest;->getQueryString()Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v4

    .line 445
    invoke-virtual {v0}, LLb/d;->g()Ldb/l;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    new-instance v5, Ljava/lang/StringBuffer;

    .line 450
    .line 451
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->length()I

    .line 452
    .line 453
    .line 454
    move-result v6

    .line 455
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/http/HttpServletRequest;->getPathInfo()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v7

    .line 459
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 460
    .line 461
    .line 462
    move-result v7

    .line 463
    sub-int/2addr v6, v7

    .line 464
    const/4 v7, 0x0

    .line 465
    invoke-virtual {v2, v7, v6}, Ljava/lang/StringBuffer;->substring(II)Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v2

    .line 469
    invoke-direct {v5, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 470
    .line 471
    .line 472
    const/16 v2, 0x2f

    .line 473
    .line 474
    invoke-virtual {v5, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 475
    .line 476
    .line 477
    invoke-interface {v0}, Ldb/l;->getServer()Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v6

    .line 481
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 482
    .line 483
    .line 484
    invoke-virtual {v5, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 485
    .line 486
    .line 487
    invoke-interface {v0}, Ldb/l;->b()Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    invoke-virtual {v5, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 492
    .line 493
    .line 494
    invoke-virtual {v5, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 495
    .line 496
    .line 497
    if-eqz v4, :cond_15

    .line 498
    .line 499
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/http/HttpServletRequest;->getQueryString()Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    invoke-virtual {v5, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 504
    .line 505
    .line 506
    :cond_15
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    invoke-interface {v3, v0}, Ljavax/servlet/http/HttpServletResponse;->sendRedirect(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    invoke-interface/range {p2 .. p2}, Ljavax/servlet/ServletResponse;->flushBuffer()V

    .line 514
    .line 515
    .line 516
    return-void

    .line 517
    :catch_3
    move-exception v0

    .line 518
    move-object/from16 v14, p1

    .line 519
    .line 520
    :goto_12
    if-eqz v5, :cond_16

    .line 521
    .line 522
    new-instance v11, Ljava/lang/StringBuilder;

    .line 523
    .line 524
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 528
    .line 529
    .line 530
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 531
    .line 532
    .line 533
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 534
    .line 535
    .line 536
    move-result-object v7

    .line 537
    invoke-interface {v5, v7}, Ljavax/servlet/http/HttpSession;->removeAttribute(Ljava/lang/String;)V

    .line 538
    .line 539
    .line 540
    :cond_16
    invoke-virtual {v0}, LLb/O;->c()I

    .line 541
    .line 542
    .line 543
    move-result v0

    .line 544
    const v5, -0x3ffffffb    # -2.0000012f

    .line 545
    .line 546
    .line 547
    if-ne v0, v5, :cond_17

    .line 548
    .line 549
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/http/HttpServletRequest;->getRequestURL()Ljava/lang/StringBuffer;

    .line 550
    .line 551
    .line 552
    move-result-object v0

    .line 553
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    invoke-interface {v3, v0}, Ljavax/servlet/http/HttpServletResponse;->sendRedirect(Ljava/lang/String;)V

    .line 558
    .line 559
    .line 560
    return-void

    .line 561
    :cond_17
    invoke-interface {v3, v8, v4}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    if-eqz v12, :cond_18

    .line 565
    .line 566
    new-instance v0, Ljava/lang/StringBuilder;

    .line 567
    .line 568
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 569
    .line 570
    .line 571
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 572
    .line 573
    .line 574
    iget-object v4, v1, Ljb/b;->e:Ljava/lang/String;

    .line 575
    .line 576
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 577
    .line 578
    .line 579
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 580
    .line 581
    .line 582
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v0

    .line 586
    invoke-interface {v3, v8, v0}, Ljavax/servlet/http/HttpServletResponse;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 587
    .line 588
    .line 589
    :cond_18
    invoke-interface {v3, v10, v2}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    const/16 v2, 0x191

    .line 593
    .line 594
    invoke-interface {v3, v2}, Ljavax/servlet/http/HttpServletResponse;->setStatus(I)V

    .line 595
    .line 596
    .line 597
    invoke-interface/range {p2 .. p2}, Ljavax/servlet/ServletResponse;->flushBuffer()V

    .line 598
    .line 599
    .line 600
    return-void
.end method

.method public e(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;LLb/P;)V
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    invoke-interface/range {p2 .. p2}, Ljavax/servlet/ServletResponse;->getWriter()Ljava/io/PrintWriter;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    new-instance v3, Ljava/text/SimpleDateFormat;

    .line 10
    .line 11
    const-string v4, "MM/d/yy h:mm a"

    .line 12
    .line 13
    invoke-direct {v3, v4}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v4, Ljava/util/GregorianCalendar;

    .line 17
    .line 18
    invoke-direct {v4}, Ljava/util/GregorianCalendar;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v3, v4}, Ljava/text/DateFormat;->setCalendar(Ljava/util/Calendar;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual/range {p3 .. p3}, LLb/P;->c1()[LLb/P;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    sget-object v5, Ljb/b;->h:Lorg/slf4j/Logger;

    .line 29
    .line 30
    invoke-interface {v5}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    if-eqz v6, :cond_0

    .line 35
    .line 36
    new-instance v6, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    array-length v7, v4

    .line 42
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v7, " items listed"

    .line 46
    .line 47
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-interface {v5, v6}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    new-instance v5, Ljava/util/LinkedList;

    .line 58
    .line 59
    invoke-direct {v5}, Ljava/util/LinkedList;-><init>()V

    .line 60
    .line 61
    .line 62
    const-string v6, "fmt"

    .line 63
    .line 64
    invoke-interface {v0, v6}, Ljavax/servlet/ServletRequest;->getParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    if-nez v6, :cond_1

    .line 69
    .line 70
    const-string v6, "col"

    .line 71
    .line 72
    :cond_1
    const-string v7, "sort"

    .line 73
    .line 74
    invoke-interface {v0, v7}, Ljavax/servlet/ServletRequest;->getParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    if-eqz v0, :cond_5

    .line 79
    .line 80
    const-string v11, "name"

    .line 81
    .line 82
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v11

    .line 86
    if-eqz v11, :cond_2

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    const-string v11, "size"

    .line 90
    .line 91
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v11

    .line 95
    if-eqz v11, :cond_3

    .line 96
    .line 97
    const/4 v11, 0x1

    .line 98
    goto :goto_1

    .line 99
    :cond_3
    const-string v11, "type"

    .line 100
    .line 101
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v11

    .line 105
    if-eqz v11, :cond_4

    .line 106
    .line 107
    const/4 v11, 0x2

    .line 108
    goto :goto_1

    .line 109
    :cond_4
    const-string v11, "date"

    .line 110
    .line 111
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_5

    .line 116
    .line 117
    const/4 v11, 0x3

    .line 118
    goto :goto_1

    .line 119
    :cond_5
    :goto_0
    const/4 v11, 0x0

    .line 120
    :goto_1
    const/16 v0, 0x1c

    .line 121
    .line 122
    const/16 v12, 0x1c

    .line 123
    .line 124
    const/4 v13, 0x0

    .line 125
    const/4 v14, 0x0

    .line 126
    const/4 v15, 0x0

    .line 127
    :goto_2
    array-length v0, v4

    .line 128
    if-ge v13, v0, :cond_10

    .line 129
    .line 130
    :try_start_0
    aget-object v0, v4, v13

    .line 131
    .line 132
    invoke-virtual {v0}, LLb/P;->getType()I

    .line 133
    .line 134
    .line 135
    move-result v0
    :try_end_0
    .catch LLb/K; {:try_start_0 .. :try_end_0} :catch_1
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 136
    const/16 v9, 0x10

    .line 137
    .line 138
    if-ne v0, v9, :cond_7

    .line 139
    .line 140
    goto/16 :goto_9

    .line 141
    .line 142
    :catch_0
    move-exception v0

    .line 143
    goto :goto_3

    .line 144
    :catch_1
    move-exception v0

    .line 145
    goto :goto_4

    .line 146
    :goto_3
    sget-object v9, Ljb/b;->h:Lorg/slf4j/Logger;

    .line 147
    .line 148
    const-string v7, "Connection failed"

    .line 149
    .line 150
    invoke-interface {v9, v7, v0}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0}, LLb/O;->c()I

    .line 154
    .line 155
    .line 156
    move-result v7

    .line 157
    const v9, -0x3fffffff    # -2.0000002f

    .line 158
    .line 159
    .line 160
    if-ne v7, v9, :cond_6

    .line 161
    .line 162
    goto :goto_5

    .line 163
    :cond_6
    throw v0

    .line 164
    :goto_4
    sget-object v7, Ljb/b;->h:Lorg/slf4j/Logger;

    .line 165
    .line 166
    const-string v9, "Auth failed"

    .line 167
    .line 168
    invoke-interface {v7, v9, v0}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 169
    .line 170
    .line 171
    :cond_7
    :goto_5
    aget-object v0, v4, v13

    .line 172
    .line 173
    invoke-virtual {v0}, LLb/P;->e0()Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_8

    .line 178
    .line 179
    add-int/lit8 v14, v14, 0x1

    .line 180
    .line 181
    goto :goto_6

    .line 182
    :cond_8
    add-int/lit8 v15, v15, 0x1

    .line 183
    .line 184
    :goto_6
    aget-object v0, v4, v13

    .line 185
    .line 186
    invoke-virtual {v0}, LLb/P;->getName()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    sget-object v7, Ljb/b;->h:Lorg/slf4j/Logger;

    .line 191
    .line 192
    invoke-interface {v7}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 193
    .line 194
    .line 195
    move-result v9

    .line 196
    if-eqz v9, :cond_9

    .line 197
    .line 198
    new-instance v9, Ljava/lang/StringBuilder;

    .line 199
    .line 200
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    const-string v8, ": "

    .line 207
    .line 208
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v8

    .line 218
    invoke-interface {v7, v8}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    :cond_9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 222
    .line 223
    .line 224
    move-result v7

    .line 225
    if-le v7, v12, :cond_a

    .line 226
    .line 227
    move v12, v7

    .line 228
    :cond_a
    invoke-virtual {v5}, Ljava/util/AbstractList;->listIterator()Ljava/util/ListIterator;

    .line 229
    .line 230
    .line 231
    move-result-object v7

    .line 232
    const/4 v8, 0x0

    .line 233
    :goto_7
    invoke-interface {v7}, Ljava/util/ListIterator;->hasNext()Z

    .line 234
    .line 235
    .line 236
    move-result v9

    .line 237
    if-eqz v9, :cond_f

    .line 238
    .line 239
    if-nez v11, :cond_b

    .line 240
    .line 241
    aget-object v9, v4, v13

    .line 242
    .line 243
    invoke-interface {v7}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v18

    .line 247
    move-object/from16 v10, v18

    .line 248
    .line 249
    check-cast v10, LLb/P;

    .line 250
    .line 251
    invoke-virtual {v1, v9, v0, v10}, Ljb/b;->b(LLb/P;Ljava/lang/String;LLb/P;)I

    .line 252
    .line 253
    .line 254
    move-result v9

    .line 255
    if-gez v9, :cond_e

    .line 256
    .line 257
    goto :goto_8

    .line 258
    :cond_b
    const/4 v9, 0x1

    .line 259
    if-ne v11, v9, :cond_c

    .line 260
    .line 261
    aget-object v9, v4, v13

    .line 262
    .line 263
    invoke-interface {v7}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v10

    .line 267
    check-cast v10, LLb/P;

    .line 268
    .line 269
    invoke-virtual {v1, v9, v0, v10}, Ljb/b;->c(LLb/P;Ljava/lang/String;LLb/P;)I

    .line 270
    .line 271
    .line 272
    move-result v9

    .line 273
    if-gez v9, :cond_e

    .line 274
    .line 275
    goto :goto_8

    .line 276
    :cond_c
    const/4 v9, 0x2

    .line 277
    if-ne v11, v9, :cond_d

    .line 278
    .line 279
    aget-object v9, v4, v13

    .line 280
    .line 281
    invoke-interface {v7}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v10

    .line 285
    check-cast v10, LLb/P;

    .line 286
    .line 287
    invoke-virtual {v1, v9, v0, v10}, Ljb/b;->d(LLb/P;Ljava/lang/String;LLb/P;)I

    .line 288
    .line 289
    .line 290
    move-result v9

    .line 291
    if-gez v9, :cond_e

    .line 292
    .line 293
    goto :goto_8

    .line 294
    :cond_d
    const/4 v9, 0x3

    .line 295
    if-ne v11, v9, :cond_e

    .line 296
    .line 297
    aget-object v10, v4, v13

    .line 298
    .line 299
    invoke-interface {v7}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v16

    .line 303
    move-object/from16 v9, v16

    .line 304
    .line 305
    check-cast v9, LLb/P;

    .line 306
    .line 307
    invoke-virtual {v1, v10, v0, v9}, Ljb/b;->a(LLb/P;Ljava/lang/String;LLb/P;)I

    .line 308
    .line 309
    .line 310
    move-result v9

    .line 311
    if-gez v9, :cond_e

    .line 312
    .line 313
    goto :goto_8

    .line 314
    :cond_e
    add-int/lit8 v8, v8, 0x1

    .line 315
    .line 316
    goto :goto_7

    .line 317
    :cond_f
    :goto_8
    aget-object v0, v4, v13

    .line 318
    .line 319
    invoke-virtual {v5, v8, v0}, Ljava/util/LinkedList;->add(ILjava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    :goto_9
    add-int/lit8 v13, v13, 0x1

    .line 323
    .line 324
    goto/16 :goto_2

    .line 325
    .line 326
    :cond_10
    const/16 v0, 0x32

    .line 327
    .line 328
    if-le v12, v0, :cond_11

    .line 329
    .line 330
    const/16 v12, 0x32

    .line 331
    .line 332
    :cond_11
    mul-int/lit8 v12, v12, 0x9

    .line 333
    .line 334
    const-string v0, "text/html"

    .line 335
    .line 336
    move-object/from16 v7, p2

    .line 337
    .line 338
    invoke-interface {v7, v0}, Ljavax/servlet/ServletResponse;->setContentType(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    const-string v0, "<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\">"

    .line 342
    .line 343
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    const-string v0, "<html><head><title>Network Explorer</title>"

    .line 347
    .line 348
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    const-string v0, "<meta HTTP-EQUIV=\"Pragma\" CONTENT=\"no-cache\">"

    .line 352
    .line 353
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    const-string v0, "<style TYPE=\"text/css\">"

    .line 357
    .line 358
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    iget-object v0, v1, Ljb/b;->a:Ljava/lang/String;

    .line 362
    .line 363
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    array-length v0, v4

    .line 367
    const/16 v4, 0xc8

    .line 368
    .line 369
    if-ge v0, v4, :cond_12

    .line 370
    .line 371
    const-string v0, "    a:hover {"

    .line 372
    .line 373
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    const-string v0, "        background: #a2ff01;"

    .line 377
    .line 378
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    const-string v0, "    }"

    .line 382
    .line 383
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    :cond_12
    const-string v0, "</STYLE>"

    .line 387
    .line 388
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    const-string v0, "</head><body>"

    .line 392
    .line 393
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    new-instance v0, Ljava/lang/StringBuilder;

    .line 397
    .line 398
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 399
    .line 400
    .line 401
    const-string v4, "<a class=\"sort\" style=\"width: "

    .line 402
    .line 403
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    const-string v4, ";\" href=\"?fmt=detail&sort=name\">Name</a>"

    .line 410
    .line 411
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    const-string v0, "<a class=\"sort\" href=\"?fmt=detail&sort=size\">Size</a>"

    .line 422
    .line 423
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    const-string v0, "<a class=\"sort\" href=\"?fmt=detail&sort=type\">Type</a>"

    .line 427
    .line 428
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    const-string v0, "<a class=\"sort\" style=\"width: 180\" href=\"?fmt=detail&sort=date\">Modified</a><br clear=\'all\'><p>"

    .line 432
    .line 433
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    invoke-virtual/range {p3 .. p3}, LLb/P;->X1()Ldb/G;

    .line 437
    .line 438
    .line 439
    move-result-object v0

    .line 440
    invoke-interface {v0}, Ldb/G;->a()Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 445
    .line 446
    .line 447
    move-result v4

    .line 448
    const/4 v7, 0x7

    .line 449
    if-ge v4, v7, :cond_13

    .line 450
    .line 451
    const-string v0, "<b><big>smb://</big></b><br>"

    .line 452
    .line 453
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 454
    .line 455
    .line 456
    const-string v0, "."

    .line 457
    .line 458
    goto :goto_a

    .line 459
    :cond_13
    new-instance v4, Ljava/lang/StringBuilder;

    .line 460
    .line 461
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 462
    .line 463
    .line 464
    const-string v7, "<b><big>"

    .line 465
    .line 466
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    const-string v0, "</big></b><br>"

    .line 473
    .line 474
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    const-string v0, "../"

    .line 485
    .line 486
    :goto_a
    new-instance v4, Ljava/lang/StringBuilder;

    .line 487
    .line 488
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 489
    .line 490
    .line 491
    add-int v7, v14, v15

    .line 492
    .line 493
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 494
    .line 495
    .line 496
    const-string v7, " objects ("

    .line 497
    .line 498
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 499
    .line 500
    .line 501
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 502
    .line 503
    .line 504
    const-string v7, " directories, "

    .line 505
    .line 506
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 507
    .line 508
    .line 509
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 510
    .line 511
    .line 512
    const-string v7, " files)<br>"

    .line 513
    .line 514
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 515
    .line 516
    .line 517
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v4

    .line 521
    invoke-virtual {v2, v4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 522
    .line 523
    .line 524
    const-string v4, "<b><a class=\"plain\" href=\".\">normal</a> | <a class=\"plain\" href=\"?fmt=detail\">detailed</a></b>"

    .line 525
    .line 526
    invoke-virtual {v2, v4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    const-string v4, "<p><table border=\'0\' cellspacing=\'0\' cellpadding=\'0\'><tr><td>"

    .line 530
    .line 531
    invoke-virtual {v2, v4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 532
    .line 533
    .line 534
    new-instance v4, Ljava/lang/StringBuilder;

    .line 535
    .line 536
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 537
    .line 538
    .line 539
    const-string v7, "<A style=\"width: "

    .line 540
    .line 541
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 542
    .line 543
    .line 544
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 545
    .line 546
    .line 547
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v4

    .line 551
    invoke-virtual {v2, v4}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 552
    .line 553
    .line 554
    const-string v4, "; height: 18;\" HREF=\""

    .line 555
    .line 556
    invoke-virtual {v2, v4}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 557
    .line 558
    .line 559
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 560
    .line 561
    .line 562
    const-string v8, "\"><b>&uarr;</b></a>"

    .line 563
    .line 564
    invoke-virtual {v2, v8}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 565
    .line 566
    .line 567
    const-string v8, "detail"

    .line 568
    .line 569
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 570
    .line 571
    .line 572
    move-result v9

    .line 573
    const-string v10, "<br clear=\'all\'>"

    .line 574
    .line 575
    if-eqz v9, :cond_14

    .line 576
    .line 577
    invoke-virtual {v2, v10}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 578
    .line 579
    .line 580
    :cond_14
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 581
    .line 582
    .line 583
    move-result v9

    .line 584
    const/4 v11, 0x1

    .line 585
    if-eq v9, v11, :cond_15

    .line 586
    .line 587
    invoke-virtual/range {p3 .. p3}, LLb/P;->getType()I

    .line 588
    .line 589
    .line 590
    move-result v9

    .line 591
    const/4 v11, 0x2

    .line 592
    if-eq v9, v11, :cond_16

    .line 593
    .line 594
    :cond_15
    const-string v0, ""

    .line 595
    .line 596
    :cond_16
    invoke-virtual {v5}, Ljava/util/AbstractList;->listIterator()Ljava/util/ListIterator;

    .line 597
    .line 598
    .line 599
    move-result-object v5

    .line 600
    :goto_b
    invoke-interface {v5}, Ljava/util/ListIterator;->hasNext()Z

    .line 601
    .line 602
    .line 603
    move-result v9

    .line 604
    if-eqz v9, :cond_1b

    .line 605
    .line 606
    invoke-interface {v5}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    move-result-object v9

    .line 610
    check-cast v9, LLb/P;

    .line 611
    .line 612
    invoke-virtual {v9}, LLb/P;->getName()Ljava/lang/String;

    .line 613
    .line 614
    .line 615
    move-result-object v11

    .line 616
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 617
    .line 618
    .line 619
    move-result v13

    .line 620
    const-string v14, "</b></a>"

    .line 621
    .line 622
    const-string v15, "\"><b>"

    .line 623
    .line 624
    if-eqz v13, :cond_19

    .line 625
    .line 626
    new-instance v13, Ljava/lang/StringBuilder;

    .line 627
    .line 628
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 629
    .line 630
    .line 631
    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 632
    .line 633
    .line 634
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 635
    .line 636
    .line 637
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v13

    .line 641
    invoke-virtual {v2, v13}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 642
    .line 643
    .line 644
    invoke-virtual {v2, v4}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 645
    .line 646
    .line 647
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 648
    .line 649
    .line 650
    invoke-virtual {v2, v11}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 651
    .line 652
    .line 653
    invoke-virtual {v9}, LLb/P;->e0()Z

    .line 654
    .line 655
    .line 656
    move-result v13

    .line 657
    if-eqz v13, :cond_17

    .line 658
    .line 659
    const-string v9, "?fmt=detail\"><b>"

    .line 660
    .line 661
    invoke-virtual {v2, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 662
    .line 663
    .line 664
    invoke-virtual {v2, v11}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 665
    .line 666
    .line 667
    invoke-virtual {v2, v14}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 668
    .line 669
    .line 670
    goto :goto_d

    .line 671
    :cond_17
    invoke-virtual {v2, v15}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 672
    .line 673
    .line 674
    invoke-virtual {v2, v11}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 675
    .line 676
    .line 677
    const-string v13, "</b></a><div align=\'right\'>"

    .line 678
    .line 679
    invoke-virtual {v2, v13}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 680
    .line 681
    .line 682
    new-instance v13, Ljava/lang/StringBuilder;

    .line 683
    .line 684
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 685
    .line 686
    .line 687
    invoke-virtual {v9}, LLb/P;->length()J

    .line 688
    .line 689
    .line 690
    move-result-wide v14

    .line 691
    const-wide/16 v16, 0x400

    .line 692
    .line 693
    div-long v14, v14, v16

    .line 694
    .line 695
    invoke-virtual {v13, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 696
    .line 697
    .line 698
    const-string v14, " KB </div><div>"

    .line 699
    .line 700
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 701
    .line 702
    .line 703
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 704
    .line 705
    .line 706
    move-result-object v13

    .line 707
    invoke-virtual {v2, v13}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 708
    .line 709
    .line 710
    const/16 v13, 0x2e

    .line 711
    .line 712
    invoke-virtual {v11, v13}, Ljava/lang/String;->lastIndexOf(I)I

    .line 713
    .line 714
    .line 715
    move-result v13

    .line 716
    const/4 v14, 0x1

    .line 717
    add-int/2addr v13, v14

    .line 718
    if-le v13, v14, :cond_18

    .line 719
    .line 720
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 721
    .line 722
    .line 723
    move-result v15

    .line 724
    sub-int/2addr v15, v13

    .line 725
    const/4 v14, 0x6

    .line 726
    if-ge v15, v14, :cond_18

    .line 727
    .line 728
    new-instance v14, Ljava/lang/StringBuilder;

    .line 729
    .line 730
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 731
    .line 732
    .line 733
    invoke-virtual {v11, v13}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 734
    .line 735
    .line 736
    move-result-object v11

    .line 737
    invoke-virtual {v11}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 738
    .line 739
    .line 740
    move-result-object v11

    .line 741
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 742
    .line 743
    .line 744
    const-string v11, "</div class=\'ext\'>"

    .line 745
    .line 746
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 747
    .line 748
    .line 749
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 750
    .line 751
    .line 752
    move-result-object v11

    .line 753
    invoke-virtual {v2, v11}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 754
    .line 755
    .line 756
    goto :goto_c

    .line 757
    :cond_18
    const-string v11, "&nbsp;</div>"

    .line 758
    .line 759
    invoke-virtual {v2, v11}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 760
    .line 761
    .line 762
    :goto_c
    const-string v11, "<div style=\'width: 180\'>"

    .line 763
    .line 764
    invoke-virtual {v2, v11}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 765
    .line 766
    .line 767
    new-instance v11, Ljava/util/Date;

    .line 768
    .line 769
    invoke-virtual {v9}, LLb/P;->l()J

    .line 770
    .line 771
    .line 772
    move-result-wide v13

    .line 773
    invoke-direct {v11, v13, v14}, Ljava/util/Date;-><init>(J)V

    .line 774
    .line 775
    .line 776
    invoke-virtual {v3, v11}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 777
    .line 778
    .line 779
    move-result-object v9

    .line 780
    invoke-virtual {v2, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 781
    .line 782
    .line 783
    const-string v9, "</div>"

    .line 784
    .line 785
    invoke-virtual {v2, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 786
    .line 787
    .line 788
    :goto_d
    invoke-virtual {v2, v10}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 789
    .line 790
    .line 791
    goto/16 :goto_b

    .line 792
    .line 793
    :cond_19
    new-instance v13, Ljava/lang/StringBuilder;

    .line 794
    .line 795
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 796
    .line 797
    .line 798
    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 799
    .line 800
    .line 801
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 802
    .line 803
    .line 804
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 805
    .line 806
    .line 807
    move-result-object v13

    .line 808
    invoke-virtual {v2, v13}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 809
    .line 810
    .line 811
    invoke-virtual {v9}, LLb/P;->e0()Z

    .line 812
    .line 813
    .line 814
    move-result v13

    .line 815
    if-eqz v13, :cond_1a

    .line 816
    .line 817
    invoke-virtual {v2, v4}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 818
    .line 819
    .line 820
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 821
    .line 822
    .line 823
    invoke-virtual {v2, v11}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 824
    .line 825
    .line 826
    invoke-virtual {v2, v15}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 827
    .line 828
    .line 829
    invoke-virtual {v2, v11}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 830
    .line 831
    .line 832
    invoke-virtual {v2, v14}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 833
    .line 834
    .line 835
    goto/16 :goto_b

    .line 836
    .line 837
    :cond_1a
    const-string v13, ";\" HREF=\""

    .line 838
    .line 839
    invoke-virtual {v2, v13}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 840
    .line 841
    .line 842
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 843
    .line 844
    .line 845
    invoke-virtual {v2, v11}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 846
    .line 847
    .line 848
    invoke-virtual {v2, v15}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 849
    .line 850
    .line 851
    invoke-virtual {v2, v11}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 852
    .line 853
    .line 854
    const-string v11, "</b><br><small>"

    .line 855
    .line 856
    invoke-virtual {v2, v11}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 857
    .line 858
    .line 859
    new-instance v11, Ljava/lang/StringBuilder;

    .line 860
    .line 861
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 862
    .line 863
    .line 864
    invoke-virtual {v9}, LLb/P;->length()J

    .line 865
    .line 866
    .line 867
    move-result-wide v13

    .line 868
    const-wide/16 v15, 0x400

    .line 869
    .line 870
    div-long/2addr v13, v15

    .line 871
    invoke-virtual {v11, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 872
    .line 873
    .line 874
    const-string v13, "KB <br>"

    .line 875
    .line 876
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 877
    .line 878
    .line 879
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 880
    .line 881
    .line 882
    move-result-object v11

    .line 883
    invoke-virtual {v2, v11}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 884
    .line 885
    .line 886
    new-instance v11, Ljava/util/Date;

    .line 887
    .line 888
    invoke-virtual {v9}, LLb/P;->l()J

    .line 889
    .line 890
    .line 891
    move-result-wide v13

    .line 892
    invoke-direct {v11, v13, v14}, Ljava/util/Date;-><init>(J)V

    .line 893
    .line 894
    .line 895
    invoke-virtual {v3, v11}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 896
    .line 897
    .line 898
    move-result-object v9

    .line 899
    invoke-virtual {v2, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 900
    .line 901
    .line 902
    const-string v9, "</small>"

    .line 903
    .line 904
    invoke-virtual {v2, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 905
    .line 906
    .line 907
    const-string v9, "</a>"

    .line 908
    .line 909
    invoke-virtual {v2, v9}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 910
    .line 911
    .line 912
    goto/16 :goto_b

    .line 913
    .line 914
    :cond_1b
    const-string v0, "</td></tr></table>"

    .line 915
    .line 916
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 917
    .line 918
    .line 919
    const-string v0, "</BODY></HTML>"

    .line 920
    .line 921
    invoke-virtual {v2, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 922
    .line 923
    .line 924
    invoke-virtual {v2}, Ljava/io/PrintWriter;->close()V

    .line 925
    .line 926
    .line 927
    return-void
.end method

.method public f(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;LLb/P;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 p1, 0x2000

    .line 2
    .line 3
    new-array p1, p1, [B

    .line 4
    .line 5
    invoke-interface {p2}, Ljavax/servlet/ServletResponse;->getOutputStream()Ljavax/servlet/ServletOutputStream;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LLb/T;

    .line 10
    .line 11
    invoke-direct {v1, p3}, LLb/T;-><init>(LLb/P;)V

    .line 12
    .line 13
    .line 14
    :try_start_0
    invoke-virtual {p3}, LLb/P;->X1()Ldb/G;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-interface {v2}, Ldb/G;->getPath()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const-string v3, "text/plain"

    .line 23
    .line 24
    invoke-interface {p2, v3}, Ljavax/servlet/ServletResponse;->setContentType(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v2}, Ljava/net/URLConnection;->guessContentTypeFromName(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-interface {p2, v2}, Ljavax/servlet/ServletResponse;->setContentType(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v2, "Content-Length"

    .line 35
    .line 36
    new-instance v3, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p3}, LLb/P;->length()J

    .line 42
    .line 43
    .line 44
    move-result-wide v4

    .line 45
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string p3, ""

    .line 49
    .line 50
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    invoke-interface {p2, v2, p3}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string p3, "Accept-Ranges"

    .line 61
    .line 62
    const-string v2, "Bytes"

    .line 63
    .line 64
    invoke-interface {p2, p3, v2}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    :goto_0
    invoke-virtual {v1, p1}, LLb/T;->read([B)I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    const/4 p3, -0x1

    .line 72
    if-eq p2, p3, :cond_0

    .line 73
    .line 74
    const/4 p3, 0x0

    .line 75
    invoke-virtual {v0, p1, p3, p2}, Ljava/io/OutputStream;->write([BII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :catchall_0
    move-exception p1

    .line 80
    goto :goto_1

    .line 81
    :cond_0
    invoke-virtual {v1}, LLb/T;->close()V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :goto_1
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 86
    :catchall_1
    move-exception p2

    .line 87
    :try_start_2
    invoke-virtual {v1}, LLb/T;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :catchall_2
    move-exception p3

    .line 92
    invoke-virtual {p1, p3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    :goto_2
    throw p2
.end method

.method public final g()Ldb/d;
    .locals 1

    .line 1
    iget-object v0, p0, Ljb/b;->g:Ldb/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h(Ljava/lang/String;Ljava/lang/String;)LLb/P;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    new-instance p1, LLb/P;

    .line 4
    .line 5
    const-string p2, "smb://"

    .line 6
    .line 7
    invoke-virtual {p0}, Ljb/b;->g()Ldb/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p1, p2, v0}, LLb/P;-><init>(Ljava/lang/String;Ldb/d;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p2, LLb/P;

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "smb:/"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p0}, Ljb/b;->g()Ldb/d;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-direct {p2, p1, v0}, LLb/P;-><init>(Ljava/lang/String;Ldb/d;)V

    .line 39
    .line 40
    .line 41
    move-object p1, p2

    .line 42
    :goto_0
    return-object p1
.end method

.method public init()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/servlet/ServletException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x400

    .line 7
    .line 8
    new-array v1, v1, [B

    .line 9
    .line 10
    new-instance v2, Ljava/util/Properties;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/util/Properties;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Ljava/lang/System;->getProperties()Ljava/util/Properties;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v2, v3}, Ljava/util/Properties;->putAll(Ljava/util/Map;)V

    .line 20
    .line 21
    .line 22
    const-string v3, "jcifs.smb.client.soTimeout"

    .line 23
    .line 24
    const-string v4, "600000"

    .line 25
    .line 26
    invoke-virtual {v2, v3, v4}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    const-string v3, "jcifs.smb.client.attrExpirationPeriod"

    .line 30
    .line 31
    const-string v4, "300000"

    .line 32
    .line 33
    invoke-virtual {v2, v3, v4}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Ljavax/servlet/GenericServlet;->getInitParameterNames()Ljava/util/Enumeration;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_1

    .line 45
    .line 46
    invoke-interface {v3}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    check-cast v4, Ljava/lang/String;

    .line 51
    .line 52
    const-string v5, "jcifs."

    .line 53
    .line 54
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_0

    .line 59
    .line 60
    invoke-virtual {p0, v4}, Ljavax/servlet/GenericServlet;->getInitParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    invoke-virtual {v2, v4, v5}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    :try_start_0
    const-string v3, "jcifs.smb.client.username"

    .line 69
    .line 70
    invoke-virtual {v2, v3}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    if-nez v3, :cond_2

    .line 75
    .line 76
    new-instance v3, Ljb/g;

    .line 77
    .line 78
    invoke-direct {v3}, Ljb/g;-><init>()V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :catch_0
    move-exception v0

    .line 83
    goto/16 :goto_6

    .line 84
    .line 85
    :cond_2
    const/4 v3, 0x1

    .line 86
    iput-boolean v3, p0, Ljb/b;->b:Z
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    .line 88
    :goto_1
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    const-string v4, "jcifs/http/ne.css"

    .line 97
    .line 98
    invoke-virtual {v3, v4}, Ljava/lang/ClassLoader;->getResourceAsStream(Ljava/lang/String;)Ljava/io/InputStream;

    .line 99
    .line 100
    .line 101
    move-result-object v3
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 102
    :goto_2
    :try_start_2
    invoke-virtual {v3, v1}, Ljava/io/InputStream;->read([B)I

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    const/4 v5, -0x1

    .line 107
    const/4 v6, 0x0

    .line 108
    if-eq v4, v5, :cond_3

    .line 109
    .line 110
    new-instance v5, Ljava/lang/String;

    .line 111
    .line 112
    const-string v7, "ISO8859_1"

    .line 113
    .line 114
    invoke-direct {v5, v1, v6, v4, v7}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 118
    .line 119
    .line 120
    goto :goto_2

    .line 121
    :catchall_0
    move-exception v0

    .line 122
    goto :goto_3

    .line 123
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    iput-object v0, p0, Ljb/b;->a:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 128
    .line 129
    :try_start_3
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 130
    .line 131
    .line 132
    :try_start_4
    const-string v0, "jcifs.http.enableBasic"

    .line 133
    .line 134
    invoke-static {v2, v0, v6}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    iput-boolean v0, p0, Ljb/b;->c:Z

    .line 139
    .line 140
    const-string v0, "jcifs.http.insecureBasic"

    .line 141
    .line 142
    invoke-static {v2, v0, v6}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    iput-boolean v0, p0, Ljb/b;->d:Z

    .line 147
    .line 148
    const-string v0, "jcifs.http.basicRealm"

    .line 149
    .line 150
    invoke-virtual {v2, v0}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    iput-object v0, p0, Ljb/b;->e:Ljava/lang/String;

    .line 155
    .line 156
    if-nez v0, :cond_4

    .line 157
    .line 158
    const-string v0, "jCIFS"

    .line 159
    .line 160
    iput-object v0, p0, Ljb/b;->e:Ljava/lang/String;

    .line 161
    .line 162
    :cond_4
    const-string v0, "jcifs.smb.client.domain"

    .line 163
    .line 164
    invoke-virtual {v2, v0}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    iput-object v0, p0, Ljb/b;->f:Ljava/lang/String;

    .line 169
    .line 170
    new-instance v0, Lfb/b;

    .line 171
    .line 172
    new-instance v1, Leb/c;

    .line 173
    .line 174
    invoke-direct {v1, v2}, Leb/c;-><init>(Ljava/util/Properties;)V

    .line 175
    .line 176
    .line 177
    invoke-direct {v0, v1}, Lfb/b;-><init>(Ldb/i;)V

    .line 178
    .line 179
    .line 180
    iput-object v0, p0, Ljb/b;->g:Ldb/d;
    :try_end_4
    .catch Ldb/e; {:try_start_4 .. :try_end_4} :catch_0

    .line 181
    .line 182
    return-void

    .line 183
    :catch_1
    move-exception v0

    .line 184
    goto :goto_5

    .line 185
    :goto_3
    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 186
    :catchall_1
    move-exception v1

    .line 187
    if-eqz v3, :cond_5

    .line 188
    .line 189
    :try_start_6
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 190
    .line 191
    .line 192
    goto :goto_4

    .line 193
    :catchall_2
    move-exception v2

    .line 194
    :try_start_7
    invoke-virtual {v0, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 195
    .line 196
    .line 197
    :cond_5
    :goto_4
    throw v1
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_1

    .line 198
    :goto_5
    :try_start_8
    new-instance v1, Ljavax/servlet/ServletException;

    .line 199
    .line 200
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-direct {v1, v0}, Ljavax/servlet/ServletException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw v1
    :try_end_8
    .catch Ldb/e; {:try_start_8 .. :try_end_8} :catch_0

    .line 208
    :goto_6
    new-instance v1, Ljavax/servlet/ServletException;

    .line 209
    .line 210
    const-string v2, "Failed to initialize CIFS context"

    .line 211
    .line 212
    invoke-direct {v1, v2, v0}, Ljavax/servlet/ServletException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 213
    .line 214
    .line 215
    throw v1
.end method
