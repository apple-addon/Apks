.class public final Lru/rustore/sdk/metrics/internal/w;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final e:Ljava/util/Set;


# instance fields
.field public final a:Lru/rustore/sdk/metrics/internal/b;

.field public final b:Lru/rustore/sdk/metrics/internal/h;

.field public final c:Ljavax/net/ssl/SSLSocketFactory;

.field public final d:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/16 v0, 0x190

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x19d

    .line 8
    .line 9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x2

    .line 14
    new-array v2, v2, [Ljava/lang/Integer;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    aput-object v0, v2, v3

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    aput-object v1, v2, v0

    .line 21
    .line 22
    invoke-static {v2}, Lkotlin/collections/SetsKt;->В([Ljava/lang/Object;)Ljava/util/Set;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lru/rustore/sdk/metrics/internal/w;->e:Ljava/util/Set;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Lru/rustore/sdk/metrics/internal/b;Lru/rustore/sdk/metrics/internal/u0;Lru/rustore/sdk/metrics/internal/b1$b;Ljavax/net/ssl/SSLSocketFactory;)V
    .locals 1

    .line 1
    const-string v0, "endpointProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "remoteMetricsEventDtoSerializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p2, "logger"

    .line 12
    .line 13
    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p2, "internalSslSocketFactory"

    .line 17
    .line 18
    invoke-static {p4, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/w;->a:Lru/rustore/sdk/metrics/internal/b;

    .line 25
    .line 26
    iput-object p3, p0, Lru/rustore/sdk/metrics/internal/w;->b:Lru/rustore/sdk/metrics/internal/h;

    .line 27
    .line 28
    iput-object p4, p0, Lru/rustore/sdk/metrics/internal/w;->c:Ljavax/net/ssl/SSLSocketFactory;

    .line 29
    .line 30
    new-instance p1, Lru/rustore/sdk/metrics/internal/s;

    .line 31
    .line 32
    invoke-direct {p1, p0}, Lru/rustore/sdk/metrics/internal/s;-><init>(Lru/rustore/sdk/metrics/internal/w;)V

    .line 33
    .line 34
    .line 35
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/w;->d:Lkotlin/Lazy;

    .line 40
    .line 41
    return-void
.end method

.method public static a(Ljava/net/URL;)Ljavax/net/ssl/HostnameVerifier;
    .locals 2

    .line 53
    new-instance v0, Lׅ/wb2;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lׅ/wb2;-><init>(Ljava/net/URL;I)V

    return-object v0
.end method

.method public static a(I)V
    .locals 2

    .line 13
    sget-object v0, Lru/rustore/sdk/metrics/internal/w;->e:Ljava/util/Set;

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const/16 v0, 0xc8

    if-gt v0, p0, :cond_0

    const/16 v0, 0x12c

    if-ge p0, v0, :cond_0

    return-void

    .line 14
    :cond_0
    const-string v0, "Metrics backend returned HTTP "

    .line 15
    invoke-static {p0, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 16
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 17
    :cond_1
    new-instance v0, Lru/rustore/sdk/metrics/internal/i;

    invoke-direct {v0, p0}, Lru/rustore/sdk/metrics/internal/i;-><init>(I)V

    throw v0
.end method

.method public static final a(Ljava/net/URL;Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z
    .locals 0

    .line 54
    invoke-virtual {p0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method


# virtual methods
.method public final a(Ljava/util/ArrayList;)Ljava/lang/String;
    .locals 10

    .line 22
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 23
    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 24
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_2

    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v3, v3, 0x1

    check-cast v4, Lru/rustore/sdk/metrics/internal/t0;

    .line 25
    new-instance v5, Lorg/json/JSONObject;

    .line 26
    const-string v6, "remoteMetricsEventDto"

    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    .line 28
    iget-object v7, v4, Lru/rustore/sdk/metrics/internal/t0;->e:Lru/rustore/sdk/metrics/MetricsEvent;

    .line 29
    iget-object v7, v7, Lru/rustore/sdk/metrics/MetricsEvent;->В:Ljava/lang/String;

    .line 30
    const-string v8, "event_name"

    invoke-virtual {v6, v8, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    iget-object v7, v4, Lru/rustore/sdk/metrics/internal/t0;->c:Ljava/lang/String;

    .line 32
    const-string v8, "user_id"

    invoke-virtual {v6, v8, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 33
    new-instance v7, Lorg/json/JSONObject;

    invoke-direct {v7}, Lorg/json/JSONObject;-><init>()V

    .line 34
    iget-object v8, v4, Lru/rustore/sdk/metrics/internal/t0;->a:Ljava/lang/String;

    .line 35
    const-string v9, "package_name"

    invoke-virtual {v7, v9, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 36
    iget-object v8, v4, Lru/rustore/sdk/metrics/internal/t0;->d:Ljava/lang/String;

    if-nez v8, :cond_0

    const/4 v8, 0x0

    .line 37
    :cond_0
    const-string v9, "appVersion"

    invoke-virtual {v7, v9, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 38
    iget-object v8, v4, Lru/rustore/sdk/metrics/internal/t0;->c:Ljava/lang/String;

    .line 39
    const-string v9, "userIdSdk"

    invoke-virtual {v7, v9, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 40
    iget-object v8, v4, Lru/rustore/sdk/metrics/internal/t0;->e:Lru/rustore/sdk/metrics/MetricsEvent;

    .line 41
    iget-wide v8, v8, Lru/rustore/sdk/metrics/MetricsEvent;->А:J

    .line 42
    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v8

    const-string v9, "time"

    invoke-virtual {v7, v9, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 43
    iget-object v4, v4, Lru/rustore/sdk/metrics/internal/t0;->e:Lru/rustore/sdk/metrics/MetricsEvent;

    .line 44
    iget-object v4, v4, Lru/rustore/sdk/metrics/MetricsEvent;->B:Ljava/util/Map;

    .line 45
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/Map$Entry;

    .line 46
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 47
    invoke-virtual {v7, v9, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1

    .line 48
    :cond_1
    const-string v4, "params"

    invoke-virtual {v6, v4, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 49
    invoke-virtual {v6}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v4

    .line 50
    invoke-direct {v5, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v5}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto/16 :goto_0

    .line 51
    :cond_2
    const-string p1, "events"

    invoke-virtual {v0, p1, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 52
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final a()Ljavax/net/ssl/HttpsURLConnection;
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/metrics/internal/w;->d:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/net/URL;

    .line 2
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljavax/net/ssl/HttpsURLConnection;

    .line 3
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/w;->c:Ljavax/net/ssl/SSLSocketFactory;

    invoke-virtual {v0, v1}, Ljavax/net/ssl/HttpsURLConnection;->setSSLSocketFactory(Ljavax/net/ssl/SSLSocketFactory;)V

    .line 4
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/w;->d:Lkotlin/Lazy;

    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/net/URL;

    .line 5
    new-instance v2, Lׅ/wb2;

    const/4 v3, 0x1

    invoke-direct {v2, v1, v3}, Lׅ/wb2;-><init>(Ljava/net/URL;I)V

    .line 6
    invoke-virtual {v0, v2}, Ljavax/net/ssl/HttpsURLConnection;->setHostnameVerifier(Ljavax/net/ssl/HostnameVerifier;)V

    .line 7
    const-string v1, "POST"

    invoke-virtual {v0, v1}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 8
    const-string v1, "content-type"

    const-string v2, "application/json"

    invoke-virtual {v0, v1, v2}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v1

    const-string v2, "X-Metrics-Request-Time"

    invoke-virtual {v0, v2, v1}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const/16 v1, 0x4e20

    .line 10
    invoke-virtual {v0, v1}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 11
    invoke-virtual {v0, v1}, Ljava/net/URLConnection;->setReadTimeout(I)V

    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Ljava/net/URLConnection;->setDoOutput(Z)V

    return-object v0
.end method

.method public final b(Ljava/util/ArrayList;)V
    .locals 6

    .line 1
    const-string v0, "values"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :try_start_0
    invoke-virtual {p0, p1}, Lru/rustore/sdk/metrics/internal/w;->a(Ljava/util/ArrayList;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0}, Lru/rustore/sdk/metrics/internal/w;->a()Ljavax/net/ssl/HttpsURLConnection;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 16
    .line 17
    .line 18
    move-result-object v2
    :try_end_0
    .catch Lru/rustore/sdk/metrics/internal/i; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 19
    :try_start_1
    sget-object v3, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 20
    .line 21
    invoke-virtual {p1, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v2, v3}, Ljava/io/OutputStream;->write([B)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/io/OutputStream;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 29
    .line 30
    .line 31
    :try_start_2
    invoke-interface {v2}, Ljava/io/Closeable;->close()V
    :try_end_2
    .catch Lru/rustore/sdk/metrics/internal/i; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 32
    .line 33
    .line 34
    :try_start_3
    invoke-virtual {v1}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    const-string v3, "X-Metrics-Request-Time"

    .line 43
    .line 44
    invoke-virtual {v1, v3}, Ljava/net/URLConnection;->getRequestProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    iget-object v4, p0, Lru/rustore/sdk/metrics/internal/w;->b:Lru/rustore/sdk/metrics/internal/h;

    .line 49
    .line 50
    new-instance v5, Lru/rustore/sdk/metrics/internal/t;

    .line 51
    .line 52
    invoke-direct {v5, v0, v2, p1, v3}, Lru/rustore/sdk/metrics/internal/t;-><init>(Ljava/net/URL;ILjava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v4, v5}, Lru/rustore/sdk/metrics/internal/h;->a(Lkotlin/jvm/functions/Function0;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v2}, Lru/rustore/sdk/metrics/internal/w;->a(I)V
    :try_end_3
    .catch Lru/rustore/sdk/metrics/internal/i; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :catchall_0
    move-exception p1

    .line 66
    goto :goto_0

    .line 67
    :catch_0
    move-exception p1

    .line 68
    goto :goto_1

    .line 69
    :goto_0
    move-object v0, v1

    .line 70
    goto :goto_2

    .line 71
    :goto_1
    move-object v0, v1

    .line 72
    goto :goto_3

    .line 73
    :catchall_1
    move-exception p1

    .line 74
    goto :goto_2

    .line 75
    :catch_1
    move-exception p1

    .line 76
    goto :goto_3

    .line 77
    :catchall_2
    move-exception p1

    .line 78
    :try_start_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 79
    :catchall_3
    move-exception v1

    .line 80
    :try_start_5
    invoke-static {v2, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    throw v1
    :try_end_5
    .catch Lru/rustore/sdk/metrics/internal/i; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 84
    :goto_2
    :try_start_6
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/w;->b:Lru/rustore/sdk/metrics/internal/h;

    .line 85
    .line 86
    new-instance v2, Lru/rustore/sdk/metrics/internal/v;

    .line 87
    .line 88
    invoke-direct {v2, p1}, Lru/rustore/sdk/metrics/internal/v;-><init>(Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    invoke-interface {v1, v2}, Lru/rustore/sdk/metrics/internal/h;->a(Lkotlin/jvm/functions/Function0;)V

    .line 92
    .line 93
    .line 94
    new-instance v1, Lru/rustore/sdk/metrics/MetricsException$NetworkError;

    .line 95
    .line 96
    const-string v2, "Http request was failed"

    .line 97
    .line 98
    invoke-direct {v1, v2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    throw v1

    .line 102
    :catchall_4
    move-exception p1

    .line 103
    goto :goto_4

    .line 104
    :goto_3
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/w;->b:Lru/rustore/sdk/metrics/internal/h;

    .line 105
    .line 106
    new-instance v2, Lru/rustore/sdk/metrics/internal/u;

    .line 107
    .line 108
    invoke-direct {v2, p1}, Lru/rustore/sdk/metrics/internal/u;-><init>(Lru/rustore/sdk/metrics/internal/i;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v1, v2}, Lru/rustore/sdk/metrics/internal/h;->a(Lkotlin/jvm/functions/Function0;)V

    .line 112
    .line 113
    .line 114
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 115
    :goto_4
    if-eqz v0, :cond_0

    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 118
    .line 119
    .line 120
    :cond_0
    throw p1
.end method
