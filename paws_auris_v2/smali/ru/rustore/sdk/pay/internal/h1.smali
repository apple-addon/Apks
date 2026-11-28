.class public final Lru/rustore/sdk/pay/internal/h1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/ho;

.field public final b:Lru/rustore/sdk/pay/internal/kp;

.field public final c:Ljavax/net/ssl/SSLSocketFactory;

.field public final d:Lru/rustore/sdk/pay/internal/p5;

.field public final e:Lru/rustore/sdk/pay/internal/r0;

.field public final f:Lru/rustore/sdk/pay/internal/lq;

.field public final g:Lru/rustore/sdk/pay/internal/b8;

.field public final h:Lru/rustore/sdk/pay/internal/j9;

.field public final i:Lru/rustore/sdk/pay/internal/e7;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ho;Lru/rustore/sdk/pay/internal/kp;Ljavax/net/ssl/SSLSocketFactory;Lru/rustore/sdk/pay/internal/p5;Lru/rustore/sdk/pay/internal/r0;Lru/rustore/sdk/pay/internal/lq;Lru/rustore/sdk/pay/internal/b8;Lru/rustore/sdk/pay/internal/j9;Lru/rustore/sdk/pay/internal/e7;)V
    .locals 1

    .line 1
    const-string v0, "sdkInfoRepository"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "sessionManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "internalSsLSocketFactory"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "deviceIdProvider"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "appVersionProvider"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "signatureVerifier"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "logger"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "exceptionMapper"

    .line 37
    .line 38
    invoke-static {p8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "fallbackHostRequestFactory"

    .line 42
    .line 43
    invoke-static {p9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/h1;->a:Lru/rustore/sdk/pay/internal/ho;

    .line 50
    .line 51
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/h1;->b:Lru/rustore/sdk/pay/internal/kp;

    .line 52
    .line 53
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/h1;->c:Ljavax/net/ssl/SSLSocketFactory;

    .line 54
    .line 55
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/h1;->d:Lru/rustore/sdk/pay/internal/p5;

    .line 56
    .line 57
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/h1;->e:Lru/rustore/sdk/pay/internal/r0;

    .line 58
    .line 59
    iput-object p6, p0, Lru/rustore/sdk/pay/internal/h1;->f:Lru/rustore/sdk/pay/internal/lq;

    .line 60
    .line 61
    iput-object p7, p0, Lru/rustore/sdk/pay/internal/h1;->g:Lru/rustore/sdk/pay/internal/b8;

    .line 62
    .line 63
    iput-object p8, p0, Lru/rustore/sdk/pay/internal/h1;->h:Lru/rustore/sdk/pay/internal/j9;

    .line 64
    .line 65
    iput-object p9, p0, Lru/rustore/sdk/pay/internal/h1;->i:Lru/rustore/sdk/pay/internal/e7;

    .line 66
    .line 67
    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/ym;Lru/rustore/sdk/pay/internal/jp;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/n9;
    .locals 4

    const/4 v0, 0x0

    .line 7
    :try_start_0
    new-instance v1, Ljava/net/URL;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Lru/rustore/sdk/pay/internal/ym;->a()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {v1, p3}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object p3

    const-string v2, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection"

    invoke-static {p3, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, Ljavax/net/ssl/HttpsURLConnection;

    const/16 v2, 0x7530

    .line 9
    invoke-virtual {p3, v2}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 10
    invoke-virtual {p3, v2}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 11
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/bt;->a(Ljava/net/URL;)Ljavax/net/ssl/HostnameVerifier;

    move-result-object v1

    invoke-virtual {p3, v1}, Ljavax/net/ssl/HttpsURLConnection;->setHostnameVerifier(Ljavax/net/ssl/HostnameVerifier;)V

    .line 12
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/h1;->c:Ljavax/net/ssl/SSLSocketFactory;

    invoke-virtual {p3, v1}, Ljavax/net/ssl/HttpsURLConnection;->setSSLSocketFactory(Ljavax/net/ssl/SSLSocketFactory;)V

    .line 13
    invoke-interface {p1}, Lru/rustore/sdk/pay/internal/ym;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p3, v1}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 14
    const-string v1, "content-type"

    const-string v2, "application/json"

    invoke-virtual {p3, v1, v2}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    invoke-interface {p2}, Lru/rustore/sdk/pay/internal/jp;->d()Ljava/lang/String;

    move-result-object v1

    .line 16
    const-string v2, "token"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    const-string v2, "RuStore-Payment-Token"

    invoke-virtual {p3, v2, v1}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/h1;->a:Lru/rustore/sdk/pay/internal/ho;

    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/ho;->a()Lru/rustore/sdk/pay/internal/co;

    move-result-object v1

    .line 19
    const-string v2, "Sdk-Version"

    .line 20
    const-string v3, "11.1.0"

    .line 21
    invoke-virtual {p3, v2, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    const-string v2, "Sdk-Type"

    .line 23
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/co;->a:Ljava/lang/String;

    .line 24
    invoke-virtual {p3, v2, v1}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/h1;->d:Lru/rustore/sdk/pay/internal/p5;

    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/p5;->a()Ljava/lang/String;

    move-result-object v1

    .line 26
    const-string v2, "Device-Id"

    invoke-virtual {p3, v2, v1}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/h1;->e:Lru/rustore/sdk/pay/internal/r0;

    .line 28
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/r0;->b:Lkotlin/Lazy;

    .line 29
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    if-eqz v1, :cond_0

    .line 30
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    .line 31
    const-string v3, "App-Version"

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p3, v3, v1}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception p0

    goto/16 :goto_6

    .line 32
    :cond_0
    :goto_0
    instance-of v1, p2, Lru/rustore/sdk/pay/internal/jp$b;

    if-eqz v1, :cond_1

    check-cast p2, Lru/rustore/sdk/pay/internal/jp$b;

    goto :goto_1

    :cond_1
    move-object p2, v0

    :goto_1
    if-eqz p2, :cond_3

    .line 33
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/jp$b;->f:Ljava/lang/String;

    if-eqz p2, :cond_3

    .line 34
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_2

    goto :goto_2

    :cond_2
    move-object p2, v0

    :goto_2
    if-eqz p2, :cond_3

    .line 35
    const-string v1, "deviceId"

    invoke-virtual {p3, v1, p2}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    :cond_3
    invoke-interface {p1}, Lru/rustore/sdk/pay/internal/ym;->c()Ljava/util/Map;

    move-result-object p2

    .line 37
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 38
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p3, v2, v1}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_3

    .line 39
    :cond_4
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/ym$b;

    if-eqz p2, :cond_5

    check-cast p1, Lru/rustore/sdk/pay/internal/ym$b;

    .line 40
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ym$b;->c:Ljava/lang/String;

    goto :goto_4

    .line 41
    :cond_5
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/ym$c;

    if-eqz p2, :cond_6

    check-cast p1, Lru/rustore/sdk/pay/internal/ym$c;

    .line 42
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ym$c;->c:Ljava/lang/String;

    goto :goto_4

    .line 43
    :cond_6
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/ym$a;

    if-eqz p1, :cond_8

    move-object p1, v0

    .line 44
    :goto_4
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/h1;->g:Lru/rustore/sdk/pay/internal/b8;

    invoke-interface {p2, p3}, Lru/rustore/sdk/pay/internal/b8;->a(Ljavax/net/ssl/HttpsURLConnection;)V

    if-eqz p1, :cond_7

    const/4 p2, 0x1

    .line 45
    invoke-virtual {p3, p2}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 46
    invoke-virtual {p3}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    :try_start_1
    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/io/OutputStream;->write([B)V

    .line 48
    invoke-virtual {p2}, Ljava/io/OutputStream;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 49
    :try_start_2
    invoke-interface {p2}, Ljava/io/Closeable;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_5

    :catchall_1
    move-exception p0

    .line 50
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    move-exception p1

    :try_start_4
    invoke-static {p2, p0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw p1

    :cond_7
    const/4 p1, 0x0

    .line 51
    invoke-virtual {p3, p1}, Ljava/net/URLConnection;->setDoOutput(Z)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 52
    :goto_5
    :try_start_5
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/h1;->g:Lru/rustore/sdk/pay/internal/b8;

    invoke-static {p3, p0}, Lru/rustore/sdk/pay/internal/a8;->a(Ljavax/net/ssl/HttpsURLConnection;Lru/rustore/sdk/pay/internal/b8;)Lru/rustore/sdk/pay/internal/n9;

    move-result-object p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 53
    invoke-virtual {p3}, Ljava/net/HttpURLConnection;->disconnect()V

    return-object p0

    :catchall_3
    move-exception p0

    move-object v0, p3

    goto :goto_6

    .line 54
    :cond_8
    :try_start_6
    new-instance p0, Lׅ/zm;

    .line 55
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 56
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :goto_6
    if-eqz v0, :cond_9

    .line 57
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_9
    throw p0
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/ym;)Lru/rustore/sdk/reactive/single/Single;
    .locals 2

    const-string v0, "type"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/h1;->b:Lru/rustore/sdk/pay/internal/kp;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    new-instance v1, Lru/rustore/sdk/pay/internal/sp;

    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/sp;-><init>(Lru/rustore/sdk/pay/internal/kp;)V

    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/kp;->a(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 3
    new-instance v1, Lru/rustore/sdk/pay/internal/h1$a;

    invoke-direct {v1, p0, p1}, Lru/rustore/sdk/pay/internal/h1$a;-><init>(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/ym;)V

    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 4
    new-instance v1, Lru/rustore/sdk/pay/internal/h1$b;

    invoke-direct {v1, p0, p1}, Lru/rustore/sdk/pay/internal/h1$b;-><init>(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/ym;)V

    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 5
    new-instance v0, Lru/rustore/sdk/pay/internal/h1$c;

    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/h1$c;-><init>(Lru/rustore/sdk/pay/internal/h1;)V

    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 6
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {v0}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object v0

    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    return-object p1
.end method
