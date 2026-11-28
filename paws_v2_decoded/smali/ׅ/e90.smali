.class public final Lׅ/e90;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final p:I


# instance fields
.field public final A:Ljava/lang/StringBuilder;

.field public volatile B:Z

.field public final H:Ljava/io/FileDescriptor;

.field public K:Lokhttp3/OkHttpClient;

.field public final P:Landroid/database/CharArrayBuffer;

.field public final X:[C

.field public x:Lׅ/hb2;

.field public y:Ljava/util/regex/Matcher;

.field public А:Z

.field public final В:Landroid/content/Context;

.field public final К:Lׅ/cy0;

.field public final Н:Lokhttp3/Request$Builder;

.field public Р:Lׅ/fc1;

.field public final Х:Ljava/lang/StringBuilder;

.field public р:[Ljava/lang/String;

.field public final у:Lׅ/cy0;

.field public final х:Ljava/lang/StringBuffer;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v0, 0xfa0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 v0, 0x1b58

    .line 11
    .line 12
    :goto_0
    sput v0, Lׅ/e90;->p:I

    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Z)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/e90;->A:Ljava/lang/StringBuilder;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuffer;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/e90;->х:Ljava/lang/StringBuffer;

    .line 17
    .line 18
    const/16 v0, 0x2000

    .line 19
    .line 20
    new-array v0, v0, [C

    .line 21
    .line 22
    iput-object v0, p0, Lׅ/e90;->X:[C

    .line 23
    .line 24
    new-instance v0, Lׅ/cy0;

    .line 25
    .line 26
    invoke-direct {v0}, Lׅ/cy0;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lׅ/e90;->у:Lׅ/cy0;

    .line 30
    .line 31
    new-instance v0, Lׅ/cy0;

    .line 32
    .line 33
    invoke-direct {v0}, Lׅ/cy0;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lׅ/e90;->К:Lׅ/cy0;

    .line 37
    .line 38
    new-instance v0, Ljava/io/FileDescriptor;

    .line 39
    .line 40
    invoke-direct {v0}, Ljava/io/FileDescriptor;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Lׅ/e90;->H:Ljava/io/FileDescriptor;

    .line 44
    .line 45
    new-instance v0, Landroid/database/CharArrayBuffer;

    .line 46
    .line 47
    const/16 v1, 0x100

    .line 48
    .line 49
    invoke-direct {v0, v1}, Landroid/database/CharArrayBuffer;-><init>(I)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lׅ/e90;->P:Landroid/database/CharArrayBuffer;

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Lׅ/e90;->В:Landroid/content/Context;

    .line 59
    .line 60
    if-eqz p2, :cond_0

    .line 61
    .line 62
    new-instance p2, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object p2, p0, Lׅ/e90;->Х:Ljava/lang/StringBuilder;

    .line 68
    .line 69
    :cond_0
    new-instance p2, Lokhttp3/Request$Builder;

    .line 70
    .line 71
    invoke-direct {p2}, Lokhttp3/Request$Builder;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object p2, p0, Lׅ/e90;->Н:Lokhttp3/Request$Builder;

    .line 75
    .line 76
    iget-object p2, v0, Landroid/database/CharArrayBuffer;->data:[C

    .line 77
    .line 78
    const/4 v1, 0x0

    .line 79
    if-nez p2, :cond_1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_1
    array-length v2, p2

    .line 83
    if-gez v2, :cond_2

    .line 84
    .line 85
    array-length v1, p2

    .line 86
    :cond_2
    :goto_0
    iget p2, v0, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 87
    .line 88
    if-le v1, p2, :cond_3

    .line 89
    .line 90
    move v1, p2

    .line 91
    :cond_3
    iput v1, v0, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 92
    .line 93
    invoke-static {p1}, Lׅ/tt0;->С(Landroid/content/Context;)Ljava/io/File;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-static {v0, p1}, Lׅ/mr;->х(Landroid/database/CharArrayBuffer;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-static {v0}, Lׅ/mr;->A(Landroid/database/CharArrayBuffer;)V

    .line 105
    .line 106
    .line 107
    const-string p1, "temp."

    .line 108
    .line 109
    invoke-static {v0, p1}, Lׅ/mr;->х(Landroid/database/CharArrayBuffer;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-static {v0, p1}, Lׅ/mr;->х(Landroid/database/CharArrayBuffer;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method


# virtual methods
.method public final A()Lokhttp3/OkHttpClient;
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/e90;->K:Lokhttp3/OkHttpClient;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lokhttp3/OkHttpClient$Builder;

    .line 6
    .line 7
    invoke-direct {v0}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->followSslRedirects(Z)Lokhttp3/OkHttpClient$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->followRedirects(Z)Lokhttp3/OkHttpClient$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v2, Lokhttp3/ConnectionPool;

    .line 20
    .line 21
    const-wide/16 v3, 0x14

    .line 22
    .line 23
    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 24
    .line 25
    const/4 v6, 0x5

    .line 26
    invoke-direct {v2, v6, v3, v4, v5}, Lokhttp3/ConnectionPool;-><init>(IJLjava/util/concurrent/TimeUnit;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, Lokhttp3/OkHttpClient$Builder;->connectionPool(Lokhttp3/ConnectionPool;)Lokhttp3/OkHttpClient$Builder;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget v2, Lׅ/e90;->p:I

    .line 34
    .line 35
    int-to-long v2, v2

    .line 36
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 37
    .line 38
    invoke-virtual {v0, v2, v3, v4}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0, v2, v3, v4}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0, v2, v3, v4}, Lokhttp3/OkHttpClient$Builder;->writeTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v2, Lׅ/b90;

    .line 51
    .line 52
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v2}, Lokhttp3/OkHttpClient$Builder;->hostnameVerifier(Ljavax/net/ssl/HostnameVerifier;)Lokhttp3/OkHttpClient$Builder;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const/4 v2, 0x0

    .line 60
    invoke-virtual {v0, v2}, Lokhttp3/OkHttpClient$Builder;->retryOnConnectionFailure(Z)Lokhttp3/OkHttpClient$Builder;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    :try_start_0
    const-string v3, "SSL"

    .line 65
    .line 66
    invoke-static {v3}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    new-instance v4, Lׅ/d90;

    .line 71
    .line 72
    invoke-direct {v4}, Lׅ/d90;-><init>()V

    .line 73
    .line 74
    .line 75
    new-array v1, v1, [Ljavax/net/ssl/TrustManager;

    .line 76
    .line 77
    aput-object v4, v1, v2

    .line 78
    .line 79
    new-instance v2, Ljava/security/SecureRandom;

    .line 80
    .line 81
    invoke-direct {v2}, Ljava/security/SecureRandom;-><init>()V

    .line 82
    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    invoke-virtual {v3, v5, v1, v2}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3}, Ljavax/net/ssl/SSLContext;->getSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v0, v1, v4}, Lokhttp3/OkHttpClient$Builder;->sslSocketFactory(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lokhttp3/OkHttpClient$Builder;
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/security/KeyManagementException; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :catch_0
    move-exception v1

    .line 97
    goto :goto_0

    .line 98
    :catch_1
    move-exception v1

    .line 99
    :goto_0
    const-string v2, "GoogleArtDownloader"

    .line 100
    .line 101
    const-string v3, ""

    .line 102
    .line 103
    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 104
    .line 105
    .line 106
    :goto_1
    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iput-object v0, p0, Lׅ/e90;->K:Lokhttp3/OkHttpClient;

    .line 111
    .line 112
    :cond_0
    iget-object v0, p0, Lׅ/e90;->K:Lokhttp3/OkHttpClient;

    .line 113
    .line 114
    return-object v0
.end method

.method public final B(Ljava/lang/StringBuilder;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/regex/Matcher;Ljava/lang/String;)I
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p6

    .line 4
    .line 5
    move-object/from16 v2, p7

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    move/from16 v4, p5

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    :goto_0
    const/4 v6, 0x3

    .line 12
    if-ge v4, v6, :cond_6

    .line 13
    .line 14
    move-object/from16 v6, p3

    .line 15
    .line 16
    invoke-virtual {v0, v6, v5}, Ljava/lang/StringBuilder;->indexOf(Ljava/lang/String;I)I

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    const/4 v7, -0x1

    .line 21
    if-eq v5, v7, :cond_6

    .line 22
    .line 23
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result v8

    .line 27
    add-int/2addr v8, v5

    .line 28
    move-object/from16 v9, p4

    .line 29
    .line 30
    invoke-virtual {v0, v9, v8}, Ljava/lang/StringBuilder;->indexOf(Ljava/lang/String;I)I

    .line 31
    .line 32
    .line 33
    move-result v8

    .line 34
    if-eq v8, v7, :cond_6

    .line 35
    .line 36
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 37
    .line 38
    .line 39
    move-result v10

    .line 40
    add-int/2addr v10, v5

    .line 41
    invoke-virtual {v0, v10, v8}, Ljava/lang/StringBuilder;->substring(II)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    const-string v10, "gstatic"

    .line 46
    .line 47
    invoke-virtual {v5, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v10

    .line 51
    if-eqz v10, :cond_0

    .line 52
    .line 53
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    :goto_1
    add-int/2addr v5, v8

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    move-object/from16 v10, p0

    .line 60
    .line 61
    :try_start_0
    iget-object v11, v10, Lׅ/e90;->х:Ljava/lang/StringBuffer;

    .line 62
    .line 63
    invoke-virtual {v11, v3}, Ljava/lang/StringBuffer;->setLength(I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v5}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 67
    .line 68
    .line 69
    :cond_1
    :goto_2
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->find()Z

    .line 70
    .line 71
    .line 72
    move-result v12

    .line 73
    if-eqz v12, :cond_2

    .line 74
    .line 75
    const/4 v12, 0x1

    .line 76
    invoke-virtual {v1, v12}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v12

    .line 80
    if-eqz v12, :cond_1

    .line 81
    .line 82
    const/16 v13, 0x10

    .line 83
    .line 84
    invoke-static {v12, v13}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 85
    .line 86
    .line 87
    move-result v12

    .line 88
    int-to-char v12, v12

    .line 89
    invoke-static {v12}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v12

    .line 93
    invoke-virtual {v1, v11, v12}, Ljava/util/regex/Matcher;->appendReplacement(Ljava/lang/StringBuffer;Ljava/lang/String;)Ljava/util/regex/Matcher;

    .line 94
    .line 95
    .line 96
    goto :goto_2

    .line 97
    :catch_0
    nop

    .line 98
    goto :goto_3

    .line 99
    :cond_2
    invoke-virtual {v1, v11}, Ljava/util/regex/Matcher;->appendTail(Ljava/lang/StringBuffer;)Ljava/lang/StringBuffer;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v11}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 106
    :goto_3
    invoke-static {v5}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    if-eqz v2, :cond_3

    .line 111
    .line 112
    invoke-static {v2, v5}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    :cond_3
    move-object v11, v5

    .line 117
    const-string v5, "//"

    .line 118
    .line 119
    invoke-virtual {v11, v5}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-eq v5, v7, :cond_5

    .line 124
    .line 125
    add-int/lit8 v13, v5, 0x2

    .line 126
    .line 127
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    if-ge v13, v5, :cond_5

    .line 132
    .line 133
    const/4 v5, 0x0

    .line 134
    :goto_4
    sget-object v7, Lׅ/gc1;->Р:[Ljava/lang/String;

    .line 135
    .line 136
    array-length v12, v7

    .line 137
    if-ge v5, v12, :cond_5

    .line 138
    .line 139
    aget-object v14, v7, v5

    .line 140
    .line 141
    const/4 v15, 0x0

    .line 142
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 143
    .line 144
    .line 145
    move-result v16

    .line 146
    const/4 v12, 0x1

    .line 147
    invoke-virtual/range {v11 .. v16}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    if-eqz v7, :cond_4

    .line 152
    .line 153
    goto :goto_5

    .line 154
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_5
    add-int/lit8 v5, v4, 0x1

    .line 158
    .line 159
    aput-object v11, p2, v4

    .line 160
    .line 161
    move v4, v5

    .line 162
    :goto_5
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 163
    .line 164
    .line 165
    move-result v5

    .line 166
    goto :goto_1

    .line 167
    :cond_6
    move-object/from16 v10, p0

    .line 168
    .line 169
    return v4
.end method

.method public final X(Lׅ/q;ZLׅ/vg;Landroid/os/Handler;)V
    .locals 2

    .line 1
    const/16 v0, 0x3e9

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lׅ/e90;->Х(Lׅ/q;ZLׅ/vg;Landroid/os/Handler;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    :goto_0
    invoke-virtual {p4, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p2

    .line 15
    :try_start_1
    const-string p3, "GoogleArtDownloader"

    .line 16
    .line 17
    const-string v1, ""

    .line 18
    .line 19
    invoke-static {p3, v1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_1
    move-exception p2

    .line 24
    invoke-virtual {p4, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 29
    .line 30
    .line 31
    throw p2
.end method

.method public final x([BLandroid/database/CharArrayBuffer;Lׅ/vg;)Z
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    iget-object v4, v1, Lׅ/e90;->P:Landroid/database/CharArrayBuffer;

    .line 10
    .line 11
    iget-object v5, v1, Lׅ/e90;->H:Ljava/io/FileDescriptor;

    .line 12
    .line 13
    const-string v6, "saveStreamToCacheAtomicallyLowPriority FAIL to open path="

    .line 14
    .line 15
    invoke-static {}, Landroid/os/Process;->myTid()I

    .line 16
    .line 17
    .line 18
    move-result v7

    .line 19
    invoke-static {v7}, Landroid/os/Process;->getThreadPriority(I)I

    .line 20
    .line 21
    .line 22
    move-result v8

    .line 23
    const/16 v9, 0xa

    .line 24
    .line 25
    invoke-static {v7, v9}, Landroid/os/Process;->setThreadPriority(II)V

    .line 26
    .line 27
    .line 28
    const/4 v9, 0x0

    .line 29
    const/4 v10, -0x1

    .line 30
    :try_start_0
    iget-object v11, v4, Landroid/database/CharArrayBuffer;->data:[C

    .line 31
    .line 32
    iget v13, v4, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 33
    .line 34
    const/4 v15, 0x0

    .line 35
    const/16 v14, 0x241

    .line 36
    .line 37
    const/16 v16, 0x0

    .line 38
    .line 39
    const/4 v12, 0x0

    .line 40
    invoke-static/range {v11 .. v16}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_open_fd([CIIIIZ)I

    .line 41
    .line 42
    .line 43
    move-result v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 44
    const/4 v12, 0x0

    .line 45
    if-ltz v11, :cond_8

    .line 46
    .line 47
    :try_start_1
    invoke-static {v5, v11}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_set_fd(Ljava/io/FileDescriptor;I)Z

    .line 48
    .line 49
    .line 50
    new-instance v6, Ljava/io/FileOutputStream;

    .line 51
    .line 52
    invoke-direct {v6, v5}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 53
    .line 54
    .line 55
    :try_start_2
    iget v9, v3, Lׅ/vg;->A:I

    .line 56
    .line 57
    if-eqz v9, :cond_3

    .line 58
    .line 59
    invoke-static {v0, v3}, Lׅ/wg;->X([BLׅ/vg;)Landroid/graphics/Bitmap;

    .line 60
    .line 61
    .line 62
    move-result-object v9
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 63
    if-nez v9, :cond_1

    .line 64
    .line 65
    :try_start_3
    invoke-virtual {v6}, Ljava/io/FileOutputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :catch_0
    nop

    .line 70
    :goto_0
    if-ltz v11, :cond_0

    .line 71
    .line 72
    invoke-virtual {v5}, Ljava/io/FileDescriptor;->valid()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_0

    .line 77
    .line 78
    invoke-static {v5, v10}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_set_fd(Ljava/io/FileDescriptor;I)Z

    .line 79
    .line 80
    .line 81
    invoke-static {v11}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 82
    .line 83
    .line 84
    :cond_0
    invoke-static {v7, v8}, Landroid/os/Process;->setThreadPriority(II)V

    .line 85
    .line 86
    .line 87
    return v12

    .line 88
    :cond_1
    :try_start_4
    iget v13, v3, Lׅ/vg;->X:I

    .line 89
    .line 90
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getWidth()I

    .line 91
    .line 92
    .line 93
    move-result v14

    .line 94
    if-ne v13, v14, :cond_2

    .line 95
    .line 96
    iget v3, v3, Lׅ/vg;->x:I

    .line 97
    .line 98
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getHeight()I

    .line 99
    .line 100
    .line 101
    move-result v13

    .line 102
    if-eq v3, v13, :cond_3

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :catchall_0
    move-exception v0

    .line 106
    move-object v9, v6

    .line 107
    goto/16 :goto_5

    .line 108
    .line 109
    :cond_2
    :goto_1
    sget-object v3, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 110
    .line 111
    const/16 v13, 0x5f

    .line 112
    .line 113
    invoke-virtual {v9, v3, v13, v6}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    goto :goto_2

    .line 118
    :cond_3
    const/4 v3, 0x0

    .line 119
    :goto_2
    if-nez v3, :cond_4

    .line 120
    .line 121
    array-length v3, v0

    .line 122
    invoke-virtual {v6, v0, v12, v3}, Ljava/io/FileOutputStream;->write([BII)V

    .line 123
    .line 124
    .line 125
    :cond_4
    invoke-virtual {v6}, Ljava/io/OutputStream;->flush()V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v6}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v0}, Ljava/io/FileDescriptor;->sync()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 133
    .line 134
    .line 135
    :try_start_5
    invoke-virtual {v6}, Ljava/io/FileOutputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    .line 136
    .line 137
    .line 138
    goto :goto_3

    .line 139
    :catch_1
    nop

    .line 140
    :goto_3
    if-ltz v11, :cond_7

    .line 141
    .line 142
    invoke-virtual {v5}, Ljava/io/FileDescriptor;->valid()Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-eqz v0, :cond_5

    .line 147
    .line 148
    invoke-static {v5, v10}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_set_fd(Ljava/io/FileDescriptor;I)Z

    .line 149
    .line 150
    .line 151
    invoke-static {v11}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 152
    .line 153
    .line 154
    :cond_5
    iget-object v0, v2, Landroid/database/CharArrayBuffer;->data:[C

    .line 155
    .line 156
    iget v3, v2, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 157
    .line 158
    invoke-static {v0, v12, v3}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_mkdirs_for_file_ar([CII)Z

    .line 159
    .line 160
    .line 161
    iget-object v13, v4, Landroid/database/CharArrayBuffer;->data:[C

    .line 162
    .line 163
    iget v15, v4, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 164
    .line 165
    iget-object v0, v2, Landroid/database/CharArrayBuffer;->data:[C

    .line 166
    .line 167
    const/16 v17, 0x0

    .line 168
    .line 169
    iget v2, v2, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 170
    .line 171
    const/4 v14, 0x0

    .line 172
    move-object/from16 v16, v0

    .line 173
    .line 174
    move/from16 v18, v2

    .line 175
    .line 176
    invoke-static/range {v13 .. v18}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_file_rename_ar([CII[CII)Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-eqz v0, :cond_6

    .line 181
    .line 182
    goto :goto_4

    .line 183
    :cond_6
    new-instance v0, Ljava/io/IOException;

    .line 184
    .line 185
    const-string v2, "failed to rename"

    .line 186
    .line 187
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw v0

    .line 191
    :cond_7
    :goto_4
    invoke-static {v7, v8}, Landroid/os/Process;->setThreadPriority(II)V

    .line 192
    .line 193
    .line 194
    const/4 v0, 0x1

    .line 195
    return v0

    .line 196
    :catchall_1
    move-exception v0

    .line 197
    goto :goto_5

    .line 198
    :cond_8
    :try_start_6
    const-string v0, "GoogleArtDownloader"

    .line 199
    .line 200
    new-instance v2, Ljava/lang/StringBuilder;

    .line 201
    .line 202
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    invoke-static {v4}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 217
    .line 218
    .line 219
    if-ltz v11, :cond_9

    .line 220
    .line 221
    invoke-virtual {v5}, Ljava/io/FileDescriptor;->valid()Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-eqz v0, :cond_9

    .line 226
    .line 227
    invoke-static {v5, v10}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_set_fd(Ljava/io/FileDescriptor;I)Z

    .line 228
    .line 229
    .line 230
    invoke-static {v11}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 231
    .line 232
    .line 233
    :cond_9
    invoke-static {v7, v8}, Landroid/os/Process;->setThreadPriority(II)V

    .line 234
    .line 235
    .line 236
    return v12

    .line 237
    :catchall_2
    move-exception v0

    .line 238
    const/4 v11, -0x1

    .line 239
    :goto_5
    if-eqz v9, :cond_a

    .line 240
    .line 241
    :try_start_7
    invoke-virtual {v9}, Ljava/io/FileOutputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2

    .line 242
    .line 243
    .line 244
    goto :goto_6

    .line 245
    :catch_2
    nop

    .line 246
    :cond_a
    :goto_6
    if-ltz v11, :cond_b

    .line 247
    .line 248
    invoke-virtual {v5}, Ljava/io/FileDescriptor;->valid()Z

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    if-eqz v2, :cond_b

    .line 253
    .line 254
    invoke-static {v5, v10}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_set_fd(Ljava/io/FileDescriptor;I)Z

    .line 255
    .line 256
    .line 257
    invoke-static {v11}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 258
    .line 259
    .line 260
    :cond_b
    invoke-static {v7, v8}, Landroid/os/Process;->setThreadPriority(II)V

    .line 261
    .line 262
    .line 263
    throw v0
.end method

.method public final А(Lׅ/q;Ljava/lang/String;Z)[Ljava/lang/String;
    .locals 15

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v2, p3

    .line 4
    .line 5
    const-string v3, "GoogleArtDownloader"

    .line 6
    .line 7
    iget-object v4, p0, Lׅ/e90;->Н:Lokhttp3/Request$Builder;

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    sget-object v5, Lׅ/fc1;->р:Lׅ/fc1;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v5, Lׅ/fc1;->P:Lׅ/fc1;

    .line 15
    .line 16
    :goto_0
    iput-object v5, p0, Lׅ/e90;->Р:Lׅ/fc1;

    .line 17
    .line 18
    iget-object v5, p0, Lׅ/e90;->В:Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {v5}, Lׅ/jp;->A(Landroid/content/Context;)Z

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    const/4 v9, 0x3

    .line 25
    const/4 v6, 0x0

    .line 26
    const/4 v10, 0x0

    .line 27
    if-eqz v5, :cond_7

    .line 28
    .line 29
    iget-object v5, p0, Lׅ/e90;->x:Lׅ/hb2;

    .line 30
    .line 31
    if-nez v5, :cond_1

    .line 32
    .line 33
    new-instance v5, Lׅ/hb2;

    .line 34
    .line 35
    invoke-virtual {p0}, Lׅ/e90;->A()Lokhttp3/OkHttpClient;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    sget-object v8, Lׅ/gc1;->x:Ljava/lang/String;

    .line 40
    .line 41
    invoke-direct {v5, v7, v8}, Lׅ/hb2;-><init>(Lokhttp3/OkHttpClient;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iput-object v5, p0, Lׅ/e90;->x:Lׅ/hb2;

    .line 45
    .line 46
    :cond_1
    iget-object v5, p0, Lׅ/e90;->x:Lׅ/hb2;

    .line 47
    .line 48
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    iget-object v7, v0, Lׅ/q;->р:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v5, v7}, Lׅ/hb2;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    iget-object v8, v0, Lׅ/q;->P:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v5, v8}, Lׅ/hb2;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    iget-object v0, v0, Lׅ/q;->Р:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v5, v0}, Lׅ/hb2;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    :try_start_0
    invoke-static {v7, v8, v0}, Lׅ/hb2;->х(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    if-eqz v7, :cond_2

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_2
    new-instance v7, Ljava/util/ArrayList;

    .line 81
    .line 82
    const/16 v8, 0x8

    .line 83
    .line 84
    invoke-static {v9, v8}, Ljava/lang/Math;->min(II)I

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 89
    .line 90
    .line 91
    new-instance v8, Ljava/util/HashSet;

    .line 92
    .line 93
    invoke-direct {v8}, Ljava/util/HashSet;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 97
    .line 98
    .line 99
    move-result v11

    .line 100
    const/4 v12, 0x0

    .line 101
    :goto_1
    if-ge v12, v11, :cond_4

    .line 102
    .line 103
    invoke-virtual {v0, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v13

    .line 107
    add-int/lit8 v12, v12, 0x1

    .line 108
    .line 109
    check-cast v13, Lׅ/gb2;

    .line 110
    .line 111
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 112
    .line 113
    .line 114
    move-result v14

    .line 115
    if-ge v14, v9, :cond_4

    .line 116
    .line 117
    iget-object v14, v13, Lׅ/gb2;->В:Ljava/lang/String;

    .line 118
    .line 119
    iget-object v13, v13, Lׅ/gb2;->B:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v5, v14, v13}, Lׅ/hb2;->X(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v13

    .line 125
    if-nez v13, :cond_3

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_3
    invoke-static {v13, v7, v8, v2}, Lׅ/hb2;->x(Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashSet;Z)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :catchall_0
    nop

    .line 133
    goto :goto_3

    .line 134
    :cond_4
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_5

    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_5
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    new-array v0, v0, [Ljava/lang/String;

    .line 146
    .line 147
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    const/4 v5, 0x0

    .line 152
    :goto_2
    if-ge v5, v2, :cond_6

    .line 153
    .line 154
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    aput-object v8, v0, v5
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 159
    .line 160
    add-int/lit8 v5, v5, 0x1

    .line 161
    .line 162
    goto :goto_2

    .line 163
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 168
    .line 169
    .line 170
    :goto_3
    move-object v0, v10

    .line 171
    :cond_6
    if-eqz v0, :cond_7

    .line 172
    .line 173
    return-object v0

    .line 174
    :cond_7
    iget-boolean v0, p0, Lׅ/e90;->А:Z

    .line 175
    .line 176
    if-eqz v0, :cond_8

    .line 177
    .line 178
    goto/16 :goto_c

    .line 179
    .line 180
    :cond_8
    iget-object v0, p0, Lׅ/e90;->р:[Ljava/lang/String;

    .line 181
    .line 182
    if-eqz v0, :cond_a

    .line 183
    .line 184
    array-length v2, v0

    .line 185
    if-ge v2, v9, :cond_9

    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_9
    invoke-static {v0, v10}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_a
    :goto_4
    new-array v0, v9, [Ljava/lang/String;

    .line 193
    .line 194
    iput-object v0, p0, Lׅ/e90;->р:[Ljava/lang/String;

    .line 195
    .line 196
    :goto_5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 197
    .line 198
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 199
    .line 200
    .line 201
    iget-object v2, p0, Lׅ/e90;->Р:Lׅ/fc1;

    .line 202
    .line 203
    iget-object v2, v2, Lׅ/fc1;->A:Ljava/lang/String;

    .line 204
    .line 205
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-static/range {p2 .. p2}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    iget-object v2, p0, Lׅ/e90;->Р:Lׅ/fc1;

    .line 216
    .line 217
    iget-object v2, v2, Lׅ/fc1;->X:Ljava/lang/String;

    .line 218
    .line 219
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    :try_start_1
    invoke-virtual {v4, v0}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_7

    .line 227
    .line 228
    .line 229
    :try_start_2
    iget-object v0, p0, Lׅ/e90;->Р:Lׅ/fc1;

    .line 230
    .line 231
    iget-object v0, v0, Lׅ/fc1;->Р:Lׅ/ec1;

    .line 232
    .line 233
    if-eqz v0, :cond_b

    .line 234
    .line 235
    invoke-interface {v0, v4}, Lׅ/ec1;->В(Lokhttp3/Request$Builder;)V

    .line 236
    .line 237
    .line 238
    :cond_b
    const-string v0, "User-Agent"

    .line 239
    .line 240
    iget-object v2, p0, Lׅ/e90;->Р:Lׅ/fc1;

    .line 241
    .line 242
    iget-object v2, v2, Lׅ/fc1;->B:Ljava/lang/String;

    .line 243
    .line 244
    invoke-virtual {v4, v0, v2}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 245
    .line 246
    .line 247
    goto :goto_6

    .line 248
    :catchall_1
    move-exception v0

    .line 249
    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 254
    .line 255
    .line 256
    :goto_6
    invoke-virtual {v4}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 257
    .line 258
    .line 259
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_7

    .line 260
    :try_start_4
    invoke-virtual {p0}, Lׅ/e90;->A()Lokhttp3/OkHttpClient;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    invoke-virtual {v2, v0}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    invoke-interface {v0}, Lokhttp3/Call;->execute()Lokhttp3/Response;

    .line 269
    .line 270
    .line 271
    move-result-object v11
    :try_end_4
    .catch Ljava/lang/OutOfMemoryError; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_6

    .line 272
    :try_start_5
    invoke-virtual {v11}, Lokhttp3/Response;->isSuccessful()Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    if-eqz v0, :cond_f

    .line 277
    .line 278
    invoke-virtual {v11}, Lokhttp3/Response;->isRedirect()Z

    .line 279
    .line 280
    .line 281
    move-result v0

    .line 282
    if-nez v0, :cond_f

    .line 283
    .line 284
    invoke-virtual {v11}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    if-eqz v0, :cond_f

    .line 289
    .line 290
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->charStream()Ljava/io/Reader;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    if-eqz v0, :cond_f

    .line 295
    .line 296
    new-instance v12, Lׅ/u42;

    .line 297
    .line 298
    iget-object v2, p0, Lׅ/e90;->X:[C

    .line 299
    .line 300
    iget-object v3, p0, Lׅ/e90;->Х:Ljava/lang/StringBuilder;

    .line 301
    .line 302
    invoke-direct {v12, v0, v2, v3}, Lׅ/u42;-><init>(Ljava/io/Reader;[CLjava/lang/StringBuilder;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 303
    .line 304
    .line 305
    :goto_7
    if-ge v6, v9, :cond_e

    .line 306
    .line 307
    :try_start_6
    invoke-virtual {v12}, Lׅ/u42;->A()Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    if-eqz v2, :cond_e

    .line 312
    .line 313
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    .line 314
    .line 315
    .line 316
    const-string v0, "/captcha"

    .line 317
    .line 318
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->indexOf(Ljava/lang/String;)I

    .line 319
    .line 320
    .line 321
    move-result v0

    .line 322
    if-lez v0, :cond_d

    .line 323
    .line 324
    const/4 v0, 0x1

    .line 325
    iput-boolean v0, p0, Lׅ/e90;->А:Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 326
    .line 327
    :try_start_7
    invoke-virtual {v12}, Lׅ/u42;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 328
    .line 329
    .line 330
    :cond_c
    :try_start_8
    invoke-virtual {v11}, Lokhttp3/Response;->close()V
    :try_end_8
    .catch Ljava/lang/OutOfMemoryError; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 331
    .line 332
    .line 333
    goto :goto_c

    .line 334
    :catchall_2
    move-exception v0

    .line 335
    move-object v2, v0

    .line 336
    goto :goto_a

    .line 337
    :catchall_3
    move-exception v0

    .line 338
    move-object v2, v0

    .line 339
    goto :goto_8

    .line 340
    :cond_d
    :try_start_9
    iget-object v3, p0, Lׅ/e90;->р:[Ljava/lang/String;

    .line 341
    .line 342
    iget-object v0, p0, Lׅ/e90;->Р:Lׅ/fc1;

    .line 343
    .line 344
    iget-object v4, v0, Lׅ/fc1;->x:Ljava/lang/String;

    .line 345
    .line 346
    iget-object v5, v0, Lׅ/fc1;->y:Ljava/lang/String;

    .line 347
    .line 348
    iget-object v7, v0, Lׅ/fc1;->K:Ljava/util/regex/Matcher;

    .line 349
    .line 350
    iget-object v8, v0, Lׅ/fc1;->H:Ljava/lang/String;

    .line 351
    .line 352
    move-object v1, p0

    .line 353
    invoke-virtual/range {v1 .. v8}, Lׅ/e90;->B(Ljava/lang/StringBuilder;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/regex/Matcher;Ljava/lang/String;)I

    .line 354
    .line 355
    .line 356
    move-result v6
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 357
    goto :goto_7

    .line 358
    :goto_8
    :try_start_a
    invoke-virtual {v12}, Lׅ/u42;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 359
    .line 360
    .line 361
    goto :goto_9

    .line 362
    :catchall_4
    move-exception v0

    .line 363
    :try_start_b
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 364
    .line 365
    .line 366
    :goto_9
    throw v2

    .line 367
    :cond_e
    invoke-virtual {v12}, Lׅ/u42;->close()V

    .line 368
    .line 369
    .line 370
    :cond_f
    if-lez v6, :cond_c

    .line 371
    .line 372
    iget-object v0, p0, Lׅ/e90;->р:[Ljava/lang/String;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 373
    .line 374
    :try_start_c
    invoke-virtual {v11}, Lokhttp3/Response;->close()V
    :try_end_c
    .catch Ljava/lang/OutOfMemoryError; {:try_start_c .. :try_end_c} :catch_1
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 375
    .line 376
    .line 377
    return-object v0

    .line 378
    :goto_a
    if-eqz v11, :cond_10

    .line 379
    .line 380
    :try_start_d
    invoke-virtual {v11}, Lokhttp3/Response;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 381
    .line 382
    .line 383
    goto :goto_b

    .line 384
    :catchall_5
    move-exception v0

    .line 385
    :try_start_e
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 386
    .line 387
    .line 388
    :cond_10
    :goto_b
    throw v2
    :try_end_e
    .catch Ljava/lang/OutOfMemoryError; {:try_start_e .. :try_end_e} :catch_1
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    .line 389
    :catch_1
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 390
    .line 391
    .line 392
    invoke-static {}, Ljava/lang/System;->runFinalization()V

    .line 393
    .line 394
    .line 395
    :catchall_6
    :goto_c
    return-object v10

    .line 396
    :catchall_7
    move-exception v0

    .line 397
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 402
    .line 403
    .line 404
    return-object v10
.end method

.method public final В(Lׅ/q;Lׅ/tf1;)Ljava/lang/String;
    .locals 8

    .line 1
    iget-object v1, p1, Lׅ/q;->р:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v2, p1, Lׅ/q;->Р:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v3, p1, Lׅ/q;->P:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v4, p1, Lׅ/q;->K:Ljava/lang/String;

    .line 8
    .line 9
    iget v5, p1, Lׅ/q;->О:I

    .line 10
    .line 11
    iget-object p1, p0, Lׅ/e90;->y:Ljava/util/regex/Matcher;

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    const-string p1, "http(s?)://.*$|www\\.[\\w\\d\\.-=_&;]+|\\[[^\\]]*\\]|[*\\+\\-\"()]+|\\sby\\s|\\bEP\\b|\\bLP\\b|\\bsingle\\b|\\s\\.[\\w\\d]{1,3}"

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-static {p1, v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string v0, ""

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lׅ/e90;->y:Ljava/util/regex/Matcher;

    .line 29
    .line 30
    :cond_0
    move-object v6, p1

    .line 31
    iget-object v7, p0, Lׅ/e90;->A:Ljava/lang/StringBuilder;

    .line 32
    .line 33
    move-object v0, p2

    .line 34
    invoke-interface/range {v0 .. v7}, Lׅ/tf1;->o(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/util/regex/Matcher;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    const/4 p1, 0x0

    .line 41
    return-object p1

    .line 42
    :cond_1
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    return-object p1
.end method

.method public final Х(Lׅ/q;ZLׅ/vg;Landroid/os/Handler;)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    const-string v6, "GoogleArtDownloader"

    .line 12
    .line 13
    const/4 v7, 0x0

    .line 14
    iput-boolean v7, v1, Lׅ/e90;->B:Z

    .line 15
    .line 16
    iget-object v0, v2, Lׅ/q;->H:Lׅ/ff1;

    .line 17
    .line 18
    instance-of v8, v0, Lׅ/tf1;

    .line 19
    .line 20
    if-nez v8, :cond_0

    .line 21
    .line 22
    goto/16 :goto_15

    .line 23
    .line 24
    :cond_0
    iget-object v8, v1, Lׅ/e90;->В:Landroid/content/Context;

    .line 25
    .line 26
    invoke-static {v8}, Lׅ/i2;->C(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    check-cast v0, Lׅ/tf1;

    .line 30
    .line 31
    invoke-virtual {v1, v2, v0}, Lׅ/e90;->В(Lׅ/q;Lׅ/tf1;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    .line 38
    move-result v8

    .line 39
    if-eqz v8, :cond_1

    .line 40
    .line 41
    goto/16 :goto_15

    .line 42
    .line 43
    :cond_1
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    invoke-virtual {v8}, Ljava/lang/Runtime;->maxMemory()J

    .line 48
    .line 49
    .line 50
    move-result-wide v9

    .line 51
    invoke-virtual {v1, v2, v0, v3}, Lׅ/e90;->А(Lׅ/q;Ljava/lang/String;Z)[Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v11

    .line 55
    if-eqz v11, :cond_1a

    .line 56
    .line 57
    array-length v12, v11

    .line 58
    const/4 v13, 0x0

    .line 59
    :goto_0
    if-ge v13, v12, :cond_1a

    .line 60
    .line 61
    aget-object v0, v11, v13

    .line 62
    .line 63
    if-nez v0, :cond_2

    .line 64
    .line 65
    goto/16 :goto_14

    .line 66
    .line 67
    :cond_2
    iget-boolean v14, v1, Lׅ/e90;->B:Z

    .line 68
    .line 69
    if-eqz v14, :cond_3

    .line 70
    .line 71
    goto/16 :goto_15

    .line 72
    .line 73
    :cond_3
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v14

    .line 77
    if-eqz v14, :cond_4

    .line 78
    .line 79
    move-object/from16 v18, v8

    .line 80
    .line 81
    goto/16 :goto_13

    .line 82
    .line 83
    :cond_4
    iget-object v14, v1, Lׅ/e90;->Н:Lokhttp3/Request$Builder;

    .line 84
    .line 85
    :try_start_0
    invoke-virtual {v14, v0}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_c

    .line 86
    .line 87
    .line 88
    :try_start_1
    const-string v0, "User-Agent"

    .line 89
    .line 90
    iget-object v15, v1, Lׅ/e90;->Р:Lׅ/fc1;

    .line 91
    .line 92
    iget-object v15, v15, Lׅ/fc1;->B:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v14, v0, v15}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :catchall_0
    move-exception v0

    .line 99
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    :goto_1
    invoke-virtual {v14}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v1}, Lׅ/e90;->A()Lokhttp3/OkHttpClient;

    .line 111
    .line 112
    .line 113
    move-result-object v14

    .line 114
    invoke-virtual {v14, v0}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-interface {v0}, Lokhttp3/Call;->execute()Lokhttp3/Response;

    .line 119
    .line 120
    .line 121
    move-result-object v14
    :try_end_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_c

    .line 122
    :try_start_3
    invoke-virtual {v14}, Lokhttp3/Response;->isSuccessful()Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_14

    .line 127
    .line 128
    invoke-virtual {v14}, Lokhttp3/Response;->isRedirect()Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-nez v0, :cond_14

    .line 133
    .line 134
    invoke-virtual {v14}, Lokhttp3/Response;->code()I

    .line 135
    .line 136
    .line 137
    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_a

    .line 138
    const/16 v15, 0xc8

    .line 139
    .line 140
    if-eq v0, v15, :cond_5

    .line 141
    .line 142
    :goto_2
    :try_start_4
    invoke-virtual {v14}, Lokhttp3/Response;->close()V
    :try_end_4
    .catch Ljava/lang/OutOfMemoryError; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 143
    .line 144
    .line 145
    :goto_3
    move-object/from16 v18, v8

    .line 146
    .line 147
    :goto_4
    const/4 v15, 0x0

    .line 148
    goto/16 :goto_12

    .line 149
    .line 150
    :catchall_1
    nop

    .line 151
    goto :goto_3

    .line 152
    :catch_0
    move-object/from16 v18, v8

    .line 153
    .line 154
    goto/16 :goto_11

    .line 155
    .line 156
    :cond_5
    :try_start_5
    const-string v0, "Content-Type"

    .line 157
    .line 158
    invoke-virtual {v14, v0}, Lokhttp3/Response;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    if-nez v0, :cond_6

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_6
    const-string v15, "image"

    .line 166
    .line 167
    invoke-virtual {v0, v15}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 168
    .line 169
    .line 170
    move-result v15

    .line 171
    if-eqz v15, :cond_7

    .line 172
    .line 173
    const-string v15, "jpeg"

    .line 174
    .line 175
    invoke-virtual {v0, v15}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 176
    .line 177
    .line 178
    move-result v15
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_a

    .line 179
    if-nez v15, :cond_8

    .line 180
    .line 181
    :try_start_6
    const-string v15, "jpg"

    .line 182
    .line 183
    invoke-virtual {v0, v15}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 184
    .line 185
    .line 186
    move-result v15

    .line 187
    if-nez v15, :cond_8

    .line 188
    .line 189
    const-string v15, "webp"

    .line 190
    .line 191
    invoke-virtual {v0, v15}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 192
    .line 193
    .line 194
    move-result v15

    .line 195
    if-nez v15, :cond_8

    .line 196
    .line 197
    const-string v15, "png"

    .line 198
    .line 199
    invoke-virtual {v0, v15}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 200
    .line 201
    .line 202
    move-result v15

    .line 203
    if-nez v15, :cond_8

    .line 204
    .line 205
    const-string v15, "gif"

    .line 206
    .line 207
    invoke-virtual {v0, v15}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 208
    .line 209
    .line 210
    move-result v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 211
    if-nez v0, :cond_8

    .line 212
    .line 213
    :cond_7
    move-object/from16 v18, v8

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :catchall_2
    move-exception v0

    .line 217
    move-object v7, v0

    .line 218
    move-object/from16 v18, v8

    .line 219
    .line 220
    goto/16 :goto_f

    .line 221
    .line 222
    :cond_8
    :try_start_7
    invoke-virtual {v14}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 223
    .line 224
    .line 225
    move-result-object v15
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_a

    .line 226
    if-eqz v15, :cond_a

    .line 227
    .line 228
    :try_start_8
    invoke-virtual {v15}, Lokhttp3/ResponseBody;->contentLength()J

    .line 229
    .line 230
    .line 231
    move-result-wide v16

    .line 232
    sget v0, Lׅ/gk0;->B:I
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 233
    .line 234
    move-object/from16 v18, v8

    .line 235
    .line 236
    int-to-long v7, v0

    .line 237
    cmp-long v0, v16, v7

    .line 238
    .line 239
    if-lez v0, :cond_b

    .line 240
    .line 241
    :try_start_9
    invoke-virtual {v15}, Lokhttp3/ResponseBody;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 242
    .line 243
    .line 244
    :cond_9
    :goto_5
    :try_start_a
    invoke-virtual {v14}, Lokhttp3/Response;->close()V
    :try_end_a
    .catch Ljava/lang/OutOfMemoryError; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 245
    .line 246
    .line 247
    goto :goto_4

    .line 248
    :catchall_3
    :goto_6
    nop

    .line 249
    goto :goto_4

    .line 250
    :catchall_4
    move-exception v0

    .line 251
    :goto_7
    move-object v7, v0

    .line 252
    goto/16 :goto_f

    .line 253
    .line 254
    :catchall_5
    move-exception v0

    .line 255
    move-object/from16 v18, v8

    .line 256
    .line 257
    :goto_8
    move-object v7, v0

    .line 258
    goto/16 :goto_d

    .line 259
    .line 260
    :cond_a
    move-object/from16 v18, v8

    .line 261
    .line 262
    :cond_b
    :try_start_b
    sget v0, Lׅ/gk0;->B:I

    .line 263
    .line 264
    int-to-long v7, v0

    .line 265
    invoke-virtual {v14, v7, v8}, Lokhttp3/Response;->peekBody(J)Lokhttp3/ResponseBody;

    .line 266
    .line 267
    .line 268
    move-result-object v16
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 269
    :try_start_c
    invoke-virtual/range {v16 .. v16}, Lokhttp3/ResponseBody;->contentLength()J

    .line 270
    .line 271
    .line 272
    move-result-wide v19

    .line 273
    cmp-long v17, v19, v7

    .line 274
    .line 275
    if-gtz v17, :cond_11

    .line 276
    .line 277
    const-wide/16 v7, 0x1000

    .line 278
    .line 279
    cmp-long v17, v19, v7

    .line 280
    .line 281
    if-gez v17, :cond_c

    .line 282
    .line 283
    goto :goto_a

    .line 284
    :cond_c
    invoke-virtual/range {v16 .. v16}, Lokhttp3/ResponseBody;->bytes()[B

    .line 285
    .line 286
    .line 287
    move-result-object v7
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 288
    if-nez v7, :cond_d

    .line 289
    .line 290
    :try_start_d
    invoke-virtual/range {v16 .. v16}, Lokhttp3/ResponseBody;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 291
    .line 292
    .line 293
    if-eqz v15, :cond_9

    .line 294
    .line 295
    :try_start_e
    invoke-virtual {v15}, Lokhttp3/ResponseBody;->close()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    .line 296
    .line 297
    .line 298
    goto :goto_5

    .line 299
    :catchall_6
    move-exception v0

    .line 300
    goto :goto_8

    .line 301
    :cond_d
    :try_start_f
    array-length v8, v7

    .line 302
    if-gt v8, v0, :cond_10

    .line 303
    .line 304
    array-length v0, v7
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 305
    const/16 v8, 0x1000

    .line 306
    .line 307
    if-ge v0, v8, :cond_e

    .line 308
    .line 309
    goto :goto_9

    .line 310
    :cond_e
    :try_start_10
    invoke-virtual/range {v16 .. v16}, Lokhttp3/ResponseBody;->close()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    .line 311
    .line 312
    .line 313
    if-eqz v15, :cond_f

    .line 314
    .line 315
    :try_start_11
    invoke-virtual {v15}, Lokhttp3/ResponseBody;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_4

    .line 316
    .line 317
    .line 318
    :cond_f
    :try_start_12
    invoke-virtual {v14}, Lokhttp3/Response;->close()V
    :try_end_12
    .catch Ljava/lang/OutOfMemoryError; {:try_start_12 .. :try_end_12} :catch_1
    .catchall {:try_start_12 .. :try_end_12} :catchall_3

    .line 319
    .line 320
    .line 321
    move-object v15, v7

    .line 322
    goto :goto_12

    .line 323
    :catchall_7
    move-exception v0

    .line 324
    move-object v7, v0

    .line 325
    goto :goto_b

    .line 326
    :cond_10
    :goto_9
    :try_start_13
    invoke-virtual/range {v16 .. v16}, Lokhttp3/ResponseBody;->close()V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_6

    .line 327
    .line 328
    .line 329
    if-eqz v15, :cond_9

    .line 330
    .line 331
    :try_start_14
    invoke-virtual {v15}, Lokhttp3/ResponseBody;->close()V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_4

    .line 332
    .line 333
    .line 334
    goto :goto_5

    .line 335
    :cond_11
    :goto_a
    :try_start_15
    invoke-virtual/range {v16 .. v16}, Lokhttp3/ResponseBody;->close()V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_6

    .line 336
    .line 337
    .line 338
    if-eqz v15, :cond_9

    .line 339
    .line 340
    :try_start_16
    invoke-virtual {v15}, Lokhttp3/ResponseBody;->close()V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_4

    .line 341
    .line 342
    .line 343
    goto :goto_5

    .line 344
    :goto_b
    if-eqz v16, :cond_12

    .line 345
    .line 346
    :try_start_17
    invoke-virtual/range {v16 .. v16}, Lokhttp3/ResponseBody;->close()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_8

    .line 347
    .line 348
    .line 349
    goto :goto_c

    .line 350
    :catchall_8
    move-exception v0

    .line 351
    :try_start_18
    invoke-virtual {v7, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 352
    .line 353
    .line 354
    :cond_12
    :goto_c
    throw v7
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_6

    .line 355
    :goto_d
    if-eqz v15, :cond_13

    .line 356
    .line 357
    :try_start_19
    invoke-virtual {v15}, Lokhttp3/ResponseBody;->close()V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_9

    .line 358
    .line 359
    .line 360
    goto :goto_e

    .line 361
    :catchall_9
    move-exception v0

    .line 362
    :try_start_1a
    invoke-virtual {v7, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 363
    .line 364
    .line 365
    :cond_13
    :goto_e
    throw v7
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_4

    .line 366
    :catchall_a
    move-exception v0

    .line 367
    move-object/from16 v18, v8

    .line 368
    .line 369
    goto :goto_7

    .line 370
    :cond_14
    move-object/from16 v18, v8

    .line 371
    .line 372
    goto/16 :goto_5

    .line 373
    .line 374
    :goto_f
    if-eqz v14, :cond_15

    .line 375
    .line 376
    :try_start_1b
    invoke-virtual {v14}, Lokhttp3/Response;->close()V
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_b

    .line 377
    .line 378
    .line 379
    goto :goto_10

    .line 380
    :catchall_b
    move-exception v0

    .line 381
    :try_start_1c
    invoke-virtual {v7, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 382
    .line 383
    .line 384
    :cond_15
    :goto_10
    throw v7
    :try_end_1c
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1c .. :try_end_1c} :catch_1
    .catchall {:try_start_1c .. :try_end_1c} :catchall_3

    .line 385
    :catchall_c
    move-object/from16 v18, v8

    .line 386
    .line 387
    goto/16 :goto_6

    .line 388
    .line 389
    :catch_1
    :goto_11
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 390
    .line 391
    .line 392
    invoke-static {}, Ljava/lang/System;->runFinalization()V

    .line 393
    .line 394
    .line 395
    goto/16 :goto_4

    .line 396
    .line 397
    :goto_12
    iget-boolean v0, v1, Lׅ/e90;->B:Z

    .line 398
    .line 399
    if-eqz v0, :cond_16

    .line 400
    .line 401
    goto/16 :goto_15

    .line 402
    .line 403
    :cond_16
    if-eqz v15, :cond_19

    .line 404
    .line 405
    array-length v0, v15

    .line 406
    if-lez v0, :cond_19

    .line 407
    .line 408
    invoke-static {v15, v4}, Lׅ/wg;->X([BLׅ/vg;)Landroid/graphics/Bitmap;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    iget-object v7, v4, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 413
    .line 414
    iget-object v7, v7, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 415
    .line 416
    iget-boolean v8, v1, Lׅ/e90;->B:Z

    .line 417
    .line 418
    if-eqz v8, :cond_17

    .line 419
    .line 420
    goto :goto_15

    .line 421
    :cond_17
    if-eqz v0, :cond_18

    .line 422
    .line 423
    const/16 v8, 0x3e8

    .line 424
    .line 425
    invoke-virtual {v5, v8}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 426
    .line 427
    .line 428
    move-result-object v8

    .line 429
    const/4 v14, 0x1

    .line 430
    invoke-virtual {v8, v14}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 431
    .line 432
    .line 433
    new-instance v14, Lׅ/c90;

    .line 434
    .line 435
    invoke-direct {v14, v7, v0}, Lׅ/c90;-><init>(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 436
    .line 437
    .line 438
    iput-object v14, v8, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 439
    .line 440
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 441
    .line 442
    .line 443
    move-result v7

    .line 444
    iput v7, v8, Landroid/os/Message;->arg1:I

    .line 445
    .line 446
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 447
    .line 448
    .line 449
    move-result v0

    .line 450
    iput v0, v8, Landroid/os/Message;->arg2:I

    .line 451
    .line 452
    invoke-virtual {v5, v8}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 453
    .line 454
    .line 455
    :cond_18
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Runtime;->totalMemory()J

    .line 456
    .line 457
    .line 458
    move-result-wide v7

    .line 459
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Runtime;->freeMemory()J

    .line 460
    .line 461
    .line 462
    move-result-wide v14

    .line 463
    sub-long/2addr v7, v14

    .line 464
    sub-long v7, v9, v7

    .line 465
    .line 466
    const-wide/32 v14, 0xa00000

    .line 467
    .line 468
    .line 469
    cmp-long v0, v7, v14

    .line 470
    .line 471
    if-gez v0, :cond_19

    .line 472
    .line 473
    new-instance v0, Ljava/lang/StringBuilder;

    .line 474
    .line 475
    const-string v2, "Not enough mem="

    .line 476
    .line 477
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 481
    .line 482
    .line 483
    const-string v2, " to load more images, canceling..."

    .line 484
    .line 485
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 486
    .line 487
    .line 488
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v0

    .line 492
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 493
    .line 494
    .line 495
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 496
    .line 497
    const/16 v2, 0x17

    .line 498
    .line 499
    if-gt v0, v2, :cond_1b

    .line 500
    .line 501
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 502
    .line 503
    .line 504
    goto :goto_15

    .line 505
    :cond_19
    :goto_13
    add-int/lit8 v13, v13, 0x1

    .line 506
    .line 507
    move-object/from16 v8, v18

    .line 508
    .line 509
    const/4 v7, 0x0

    .line 510
    goto/16 :goto_0

    .line 511
    .line 512
    :cond_1a
    :goto_14
    if-eqz v3, :cond_1b

    .line 513
    .line 514
    const/4 v3, 0x0

    .line 515
    invoke-virtual {v1, v2, v3, v4, v5}, Lׅ/e90;->X(Lׅ/q;ZLׅ/vg;Landroid/os/Handler;)V

    .line 516
    .line 517
    .line 518
    :cond_1b
    :goto_15
    return-void
.end method

.method public final х(Ljava/lang/String;Landroid/database/CharArrayBuffer;Lׅ/vg;Lׅ/vg;)Landroid/graphics/Bitmap;
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/e90;->Н:Lokhttp3/Request$Builder;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/e90;->К:Lׅ/cy0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    invoke-virtual {v0, p1}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_7

    .line 7
    .line 8
    .line 9
    :try_start_1
    const-string p1, "User-Agent"

    .line 10
    .line 11
    iget-object v3, p0, Lׅ/e90;->Р:Lׅ/fc1;

    .line 12
    .line 13
    iget-object v3, v3, Lׅ/fc1;->B:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, p1, v3}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    :try_start_2
    const-string v3, "GoogleArtDownloader"

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :goto_0
    invoke-virtual {v0}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/net/SocketTimeoutException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_7

    .line 41
    :try_start_3
    invoke-virtual {v1, v0}, Lׅ/cy0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ljava/lang/Integer;

    .line 46
    .line 47
    if-eqz v3, :cond_0

    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    const/4 v4, 0x2

    .line 54
    if-lt v3, v4, :cond_0

    .line 55
    .line 56
    goto/16 :goto_c

    .line 57
    .line 58
    :catch_0
    nop

    .line 59
    goto/16 :goto_a

    .line 60
    .line 61
    :cond_0
    invoke-virtual {p0}, Lׅ/e90;->A()Lokhttp3/OkHttpClient;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v3, p1}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-interface {p1}, Lokhttp3/Call;->execute()Lokhttp3/Response;

    .line 70
    .line 71
    .line 72
    move-result-object p1
    :try_end_3
    .catch Ljava/lang/OutOfMemoryError; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/net/SocketTimeoutException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_7

    .line 73
    :try_start_4
    invoke-virtual {p1}, Lokhttp3/Response;->isSuccessful()Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_1

    .line 78
    .line 79
    invoke-virtual {p1}, Lokhttp3/Response;->isRedirect()Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_1

    .line 84
    .line 85
    invoke-virtual {p1}, Lokhttp3/Response;->code()I

    .line 86
    .line 87
    .line 88
    move-result v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 89
    const/16 v4, 0xc8

    .line 90
    .line 91
    if-eq v3, v4, :cond_2

    .line 92
    .line 93
    :cond_1
    :goto_1
    :try_start_5
    invoke-virtual {p1}, Lokhttp3/Response;->close()V
    :try_end_5
    .catch Ljava/lang/OutOfMemoryError; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/net/SocketTimeoutException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_7

    .line 94
    .line 95
    .line 96
    goto/16 :goto_c

    .line 97
    .line 98
    :cond_2
    :try_start_6
    const-string v3, "Content-Type"

    .line 99
    .line 100
    invoke-virtual {p1, v3}, Lokhttp3/Response;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    if-nez v3, :cond_3

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_3
    const-string v4, "image"

    .line 108
    .line 109
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_1

    .line 114
    .line 115
    const-string v4, "jpeg"

    .line 116
    .line 117
    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-nez v4, :cond_4

    .line 122
    .line 123
    const-string v4, "jpg"

    .line 124
    .line 125
    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    if-nez v4, :cond_4

    .line 130
    .line 131
    const-string v4, "png"

    .line 132
    .line 133
    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    if-nez v4, :cond_4

    .line 138
    .line 139
    const-string v4, "webp"

    .line 140
    .line 141
    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    if-nez v4, :cond_4

    .line 146
    .line 147
    const-string v4, "gif"

    .line 148
    .line 149
    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    if-nez v3, :cond_4

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :catchall_1
    move-exception p2

    .line 157
    goto/16 :goto_8

    .line 158
    .line 159
    :cond_4
    invoke-virtual {p1}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 160
    .line 161
    .line 162
    move-result-object v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 163
    if-eqz v3, :cond_5

    .line 164
    .line 165
    :try_start_7
    invoke-virtual {v3}, Lokhttp3/ResponseBody;->contentLength()J

    .line 166
    .line 167
    .line 168
    move-result-wide v4

    .line 169
    sget v6, Lׅ/gk0;->B:I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 170
    .line 171
    int-to-long v6, v6

    .line 172
    cmp-long v8, v4, v6

    .line 173
    .line 174
    if-lez v8, :cond_5

    .line 175
    .line 176
    :try_start_8
    invoke-virtual {v3}, Lokhttp3/ResponseBody;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 177
    .line 178
    .line 179
    goto :goto_1

    .line 180
    :catchall_2
    move-exception p2

    .line 181
    goto/16 :goto_6

    .line 182
    .line 183
    :cond_5
    :try_start_9
    sget v4, Lׅ/gk0;->B:I

    .line 184
    .line 185
    int-to-long v5, v4

    .line 186
    invoke-virtual {p1, v5, v6}, Lokhttp3/Response;->peekBody(J)Lokhttp3/ResponseBody;

    .line 187
    .line 188
    .line 189
    move-result-object v7
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 190
    :try_start_a
    invoke-virtual {v7}, Lokhttp3/ResponseBody;->contentLength()J

    .line 191
    .line 192
    .line 193
    move-result-wide v8

    .line 194
    cmp-long v10, v8, v5

    .line 195
    .line 196
    if-gtz v10, :cond_c

    .line 197
    .line 198
    const-wide/16 v5, 0x1000

    .line 199
    .line 200
    cmp-long v10, v8, v5

    .line 201
    .line 202
    if-gez v10, :cond_6

    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_6
    invoke-virtual {v7}, Lokhttp3/ResponseBody;->bytes()[B

    .line 206
    .line 207
    .line 208
    move-result-object v5
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 209
    if-nez v5, :cond_7

    .line 210
    .line 211
    :try_start_b
    invoke-virtual {v7}, Lokhttp3/ResponseBody;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 212
    .line 213
    .line 214
    if-eqz v3, :cond_1

    .line 215
    .line 216
    :try_start_c
    invoke-virtual {v3}, Lokhttp3/ResponseBody;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 217
    .line 218
    .line 219
    goto :goto_1

    .line 220
    :cond_7
    :try_start_d
    array-length v6, v5

    .line 221
    if-gt v6, v4, :cond_b

    .line 222
    .line 223
    array-length v4, v5

    .line 224
    const/16 v6, 0x1000

    .line 225
    .line 226
    if-ge v4, v6, :cond_8

    .line 227
    .line 228
    goto :goto_2

    .line 229
    :cond_8
    invoke-virtual {p0, v5, p2, p3}, Lׅ/e90;->x([BLandroid/database/CharArrayBuffer;Lׅ/vg;)Z

    .line 230
    .line 231
    .line 232
    move-result p2

    .line 233
    if-eqz p2, :cond_a

    .line 234
    .line 235
    invoke-static {v5, p4}, Lׅ/wg;->X([BLׅ/vg;)Landroid/graphics/Bitmap;

    .line 236
    .line 237
    .line 238
    move-result-object p2
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    .line 239
    :try_start_e
    invoke-virtual {v7}, Lokhttp3/ResponseBody;->close()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    .line 240
    .line 241
    .line 242
    if-eqz v3, :cond_9

    .line 243
    .line 244
    :try_start_f
    invoke-virtual {v3}, Lokhttp3/ResponseBody;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    .line 245
    .line 246
    .line 247
    :cond_9
    :try_start_10
    invoke-virtual {p1}, Lokhttp3/Response;->close()V
    :try_end_10
    .catch Ljava/lang/OutOfMemoryError; {:try_start_10 .. :try_end_10} :catch_2
    .catch Ljava/net/SocketTimeoutException; {:try_start_10 .. :try_end_10} :catch_0
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    .line 248
    .line 249
    .line 250
    return-object p2

    .line 251
    :catchall_3
    move-exception p2

    .line 252
    goto :goto_4

    .line 253
    :cond_a
    :try_start_11
    invoke-virtual {v7}, Lokhttp3/ResponseBody;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_2

    .line 254
    .line 255
    .line 256
    if-eqz v3, :cond_1

    .line 257
    .line 258
    :try_start_12
    invoke-virtual {v3}, Lokhttp3/ResponseBody;->close()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    .line 259
    .line 260
    .line 261
    goto/16 :goto_1

    .line 262
    .line 263
    :cond_b
    :goto_2
    :try_start_13
    invoke-virtual {v7}, Lokhttp3/ResponseBody;->close()V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_2

    .line 264
    .line 265
    .line 266
    if-eqz v3, :cond_1

    .line 267
    .line 268
    :try_start_14
    invoke-virtual {v3}, Lokhttp3/ResponseBody;->close()V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_1

    .line 269
    .line 270
    .line 271
    goto/16 :goto_1

    .line 272
    .line 273
    :cond_c
    :goto_3
    :try_start_15
    invoke-virtual {v7}, Lokhttp3/ResponseBody;->close()V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_2

    .line 274
    .line 275
    .line 276
    if-eqz v3, :cond_1

    .line 277
    .line 278
    :try_start_16
    invoke-virtual {v3}, Lokhttp3/ResponseBody;->close()V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_1

    .line 279
    .line 280
    .line 281
    goto/16 :goto_1

    .line 282
    .line 283
    :goto_4
    if-eqz v7, :cond_d

    .line 284
    .line 285
    :try_start_17
    invoke-virtual {v7}, Lokhttp3/ResponseBody;->close()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_4

    .line 286
    .line 287
    .line 288
    goto :goto_5

    .line 289
    :catchall_4
    move-exception p3

    .line 290
    :try_start_18
    invoke-virtual {p2, p3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 291
    .line 292
    .line 293
    :cond_d
    :goto_5
    throw p2
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_2

    .line 294
    :goto_6
    if-eqz v3, :cond_e

    .line 295
    .line 296
    :try_start_19
    invoke-virtual {v3}, Lokhttp3/ResponseBody;->close()V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_5

    .line 297
    .line 298
    .line 299
    goto :goto_7

    .line 300
    :catchall_5
    move-exception p3

    .line 301
    :try_start_1a
    invoke-virtual {p2, p3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 302
    .line 303
    .line 304
    :cond_e
    :goto_7
    throw p2
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_1

    .line 305
    :goto_8
    if-eqz p1, :cond_f

    .line 306
    .line 307
    :try_start_1b
    invoke-virtual {p1}, Lokhttp3/Response;->close()V
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_6

    .line 308
    .line 309
    .line 310
    goto :goto_9

    .line 311
    :catchall_6
    move-exception p1

    .line 312
    :try_start_1c
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 313
    .line 314
    .line 315
    :cond_f
    :goto_9
    throw p2
    :try_end_1c
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1c .. :try_end_1c} :catch_2
    .catch Ljava/net/SocketTimeoutException; {:try_start_1c .. :try_end_1c} :catch_0
    .catchall {:try_start_1c .. :try_end_1c} :catchall_7

    .line 316
    :catch_1
    nop

    .line 317
    move-object v0, v2

    .line 318
    :goto_a
    if-eqz v0, :cond_12

    .line 319
    .line 320
    invoke-virtual {v1, v0}, Lׅ/cy0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    check-cast p1, Ljava/lang/Integer;

    .line 325
    .line 326
    const/4 p2, 0x1

    .line 327
    if-eqz p1, :cond_10

    .line 328
    .line 329
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 330
    .line 331
    .line 332
    move-result p1

    .line 333
    add-int/2addr p1, p2

    .line 334
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 335
    .line 336
    .line 337
    move-result-object p1

    .line 338
    invoke-virtual {v1, v0, p1}, Lׅ/cy0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    goto :goto_b

    .line 342
    :cond_10
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 343
    .line 344
    .line 345
    move-result-object p1

    .line 346
    invoke-virtual {v1, v0, p1}, Lׅ/cy0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    :goto_b
    iget p1, v1, Lׅ/cy0;->B:I

    .line 350
    .line 351
    const/16 p2, 0x2ee

    .line 352
    .line 353
    if-le p1, p2, :cond_12

    .line 354
    .line 355
    const p1, 0x3f4ccccd    # 0.8f

    .line 356
    .line 357
    .line 358
    invoke-static {p2, p1}, Lׅ/dy0;->B(IF)I

    .line 359
    .line 360
    .line 361
    move-result p1

    .line 362
    iget-object p2, v1, Lׅ/cy0;->A:[Ljava/lang/Object;

    .line 363
    .line 364
    array-length p2, p2

    .line 365
    if-gt p2, p1, :cond_11

    .line 366
    .line 367
    invoke-virtual {v1}, Lׅ/cy0;->B()V

    .line 368
    .line 369
    .line 370
    goto :goto_c

    .line 371
    :cond_11
    const/4 p2, 0x0

    .line 372
    iput p2, v1, Lׅ/cy0;->B:I

    .line 373
    .line 374
    invoke-virtual {v1, p1}, Lׅ/cy0;->Х(I)V

    .line 375
    .line 376
    .line 377
    goto :goto_c

    .line 378
    :catch_2
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 379
    .line 380
    .line 381
    invoke-static {}, Ljava/lang/System;->runFinalization()V

    .line 382
    .line 383
    .line 384
    :catchall_7
    :cond_12
    :goto_c
    return-object v2
.end method
