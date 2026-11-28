.class public Lc6/d;
.super Lcom/auraudio/music/online/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc6/d$k;
    }
.end annotation


# static fields
.field public static final l:Lorg/apache/log4j/Logger;

.field public static final m:Ljava/lang/String; = "www.tidal.com"

.field public static final n:Ljava/lang/String; = "US"

.field public static final o:Ljava/lang/String; = "https://resources.tidal.com/images/"

.field public static final p:Ljava/lang/String; = "-"

.field public static final q:Ljava/lang/String; = "/"

.field public static final r:Ljava/lang/String; = ".jpg"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Lc6/e;

.field public final c:Ljava/lang/String;

.field public d:Lcom/auraudio/music/online/tidal/TidalApiService;

.field public final e:Ljava/lang/String;

.field public final f:Ljava/lang/String;

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lc6/d;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lc6/d;->l:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/online/f;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "TidalManager"

    .line 5
    .line 6
    iput-object v0, p0, Lc6/d;->c:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "8Ky7IQAz2AVnuy4x"

    .line 9
    .line 10
    iput-object v0, p0, Lc6/d;->e:Ljava/lang/String;

    .line 11
    .line 12
    const-string v0, "TX6C2zpsS4JnmduzltEYEXnpM4NO8VrIuBCnhMHIHpo="

    .line 13
    .line 14
    iput-object v0, p0, Lc6/d;->f:Ljava/lang/String;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput v0, p0, Lc6/d;->g:I

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput v0, p0, Lc6/d;->h:I

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    iput v0, p0, Lc6/d;->i:I

    .line 24
    .line 25
    const/4 v0, 0x3

    .line 26
    iput v0, p0, Lc6/d;->j:I

    .line 27
    .line 28
    const-string v0, ""

    .line 29
    .line 30
    iput-object v0, p0, Lc6/d;->k:Ljava/lang/String;

    .line 31
    .line 32
    iput-object p1, p0, Lc6/d;->a:Landroid/content/Context;

    .line 33
    .line 34
    invoke-static {}, Lc6/c;->b()Lc6/c;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lc6/c;->a()Lretrofit2/Retrofit;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const-class v0, Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 49
    .line 50
    iput-object p1, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 51
    .line 52
    iget-object p1, p0, Lc6/d;->a:Landroid/content/Context;

    .line 53
    .line 54
    invoke-static {p1}, Lc6/f;->b(Landroid/content/Context;)Lc6/e;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Lc6/d;->b:Lc6/e;

    .line 59
    .line 60
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, Lc6/d;->k:Ljava/lang/String;

    .line 65
    .line 66
    return-void
.end method

.method public static synthetic b(Lc6/d;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lc6/d;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lc6/d;Lc6/e;)Lc6/e;
    .locals 0

    .line 1
    iput-object p1, p0, Lc6/d;->b:Lc6/e;

    .line 2
    .line 3
    return-object p1
.end method

.method private checkException(Lcom/google/gson/JsonObject;)I
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    const/16 v1, -0x14d

    .line 16
    .line 17
    :try_start_0
    const-string v2, "status"

    .line 18
    .line 19
    invoke-virtual {p1, v2}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->getAsInt()I

    .line 24
    .line 25
    .line 26
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    const/4 v2, 0x0

    .line 28
    goto :goto_0

    .line 29
    :catch_0
    const/4 p1, 0x1

    .line 30
    const/16 p1, -0x14d

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    :goto_0
    if-ne p1, v1, :cond_1

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    return v0

    .line 38
    :cond_1
    return p1

    .line 39
    :cond_2
    :goto_1
    const/4 p1, -0x1

    .line 40
    return p1
.end method

.method public static synthetic d(Lc6/d;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lc6/d;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic e(Lc6/d;Ljava/lang/Throwable;Lc6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lc6/d;->onErrorResponse(Ljava/lang/Throwable;Lc6/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lc6/d;Lcom/google/gson/JsonObject;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lc6/d;->checkException(Lcom/google/gson/JsonObject;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic g(Lc6/d;Lcom/google/gson/JsonObject;Lc6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lc6/d;->onSuccessResponse(Lcom/google/gson/JsonObject;Lc6/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private onErrorResponse(Ljava/lang/Throwable;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Throwable;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lretrofit2/HttpException;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    :try_start_0
    move-object v0, p1

    .line 6
    check-cast v0, Lretrofit2/HttpException;

    .line 7
    .line 8
    invoke-virtual {v0}, Lretrofit2/HttpException;->response()Lretrofit2/Response;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lretrofit2/Response;->errorBody()Lokhttp3/ResponseBody;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    move-object v1, p1

    .line 21
    check-cast v1, Lretrofit2/HttpException;

    .line 22
    .line 23
    invoke-virtual {v1}, Lretrofit2/HttpException;->response()Lretrofit2/Response;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lretrofit2/Response;->code()I

    .line 28
    .line 29
    .line 30
    move-result v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    :try_start_1
    new-instance v2, Lorg/json/JSONObject;

    .line 32
    .line 33
    invoke-direct {v2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v3, "subStatus"

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v2
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 42
    const/16 v3, 0x1771

    .line 43
    .line 44
    if-ne v2, v3, :cond_0

    .line 45
    .line 46
    :try_start_2
    iget-object v2, p0, Lc6/d;->a:Landroid/content/Context;

    .line 47
    .line 48
    invoke-static {v2}, Lc6/f;->l(Landroid/content/Context;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catch_0
    move-exception v0

    .line 53
    goto :goto_2

    .line 54
    :catch_1
    move-exception v2

    .line 55
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    :cond_0
    :goto_0
    const/16 v2, 0xc8

    .line 59
    .line 60
    if-le v1, v2, :cond_1

    .line 61
    .line 62
    const/16 v2, 0x12b

    .line 63
    .line 64
    if-ge v1, v2, :cond_1

    .line 65
    .line 66
    new-instance v2, Lc6/b;

    .line 67
    .line 68
    invoke-direct {v2, v1, v0}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {p2, v2}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    new-instance v1, Ljava/lang/Exception;

    .line 76
    .line 77
    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-interface {p2, v1}, Lc6/a;->onError(Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 81
    .line 82
    .line 83
    :goto_1
    return-void

    .line 84
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 85
    .line 86
    .line 87
    :cond_2
    invoke-interface {p2, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method private onSuccessResponse(Lcom/google/gson/JsonObject;Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/gson/JsonObject;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lc6/d;->checkException(Lcom/google/gson/JsonObject;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lc6/b;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {v0, v1, p1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v1, Lc6/b;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {v1, v0, p1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 25
    .line 26
    .line 27
    move-object v0, v1

    .line 28
    :goto_0
    invoke-interface {p2, v0}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public static r(Lc6/e;)Ljava/lang/String;
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, "US"

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, Lc6/e;->a()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :goto_0
    return-object p0
.end method

.method public static x(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "-"

    .line 2
    .line 3
    const-string v1, "/"

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "https://resources.tidal.com/images/"

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string p0, "640x640"

    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p0, ".jpg"

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method


# virtual methods
.method public A(Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "TidalManager"

    .line 8
    .line 9
    const-string v1, "Please login first."

    .line 10
    .line 11
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance v0, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {v0}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v0}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 24
    .line 25
    invoke-virtual {v0}, Lc6/e;->c()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, "Bearer "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 51
    .line 52
    invoke-interface {v2, v1, v0}, Lcom/auraudio/music/online/tidal/TidalApiService;->getSubscription(Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iget v1, p0, Lc6/d;->g:I

    .line 57
    .line 58
    invoke-virtual {p0, v0, v1, p1}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public B()Lc6/e$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lc6/e;->c()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lc6/f;->i(Ljava/lang/String;)Lc6/e$a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return-object v0
.end method

.method public C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string p2, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p4, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-static {v0}, Lc6/d;->r(Lc6/e;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 51
    .line 52
    move-object v4, p1

    .line 53
    move-object v6, p2

    .line 54
    move-object v7, p3

    .line 55
    invoke-interface/range {v2 .. v7}, Lcom/auraudio/music/online/tidal/TidalApiService;->getTopTracksOnArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget p2, p0, Lc6/d;->g:I

    .line 60
    .line 61
    invoke-virtual {p0, p1, p2, p4}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public D(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string p2, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p3, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 45
    .line 46
    invoke-interface {v1, v0, p1, p2}, Lcom/auraudio/music/online/tidal/TidalApiService;->getTrackStreamUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget p2, p0, Lc6/d;->g:I

    .line 51
    .line 52
    invoke-virtual {p0, p1, p2, p3}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string p2, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    const-string p2, "tidal is not login"

    .line 17
    .line 18
    invoke-direct {p1, p2}, Lc6/d$k;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p4, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v1, "Bearer "

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 47
    .line 48
    invoke-static {v0}, Lc6/d;->r(Lc6/e;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 53
    .line 54
    move-object v4, p1

    .line 55
    move-object v6, p2

    .line 56
    move-object v7, p3

    .line 57
    invoke-interface/range {v2 .. v7}, Lcom/auraudio/music/online/tidal/TidalApiService;->getTracksOnAlbum(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget p2, p0, Lc6/d;->g:I

    .line 62
    .line 63
    invoke-virtual {p0, p1, p2, p4}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public F()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lc6/e;->c()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const-string v0, ""

    .line 11
    .line 12
    return-object v0
.end method

.method public G()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lc6/d;->a:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0}, Lc6/f;->b(Landroid/content/Context;)Lc6/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lc6/d;->a:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {v0}, Lc6/f;->g(Landroid/content/Context;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    :goto_0
    return v0
.end method

.method public H(Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "TidalManager"

    .line 8
    .line 9
    const-string v1, "Please login first."

    .line 10
    .line 11
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance v0, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {v0}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v0}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Lc6/d;->a:Landroid/content/Context;

    .line 24
    .line 25
    invoke-static {v0}, Lc6/f;->e(Landroid/content/Context;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 30
    .line 31
    invoke-interface {v1, v0}, Lcom/auraudio/music/online/tidal/TidalApiService;->logout(Ljava/lang/String;)Lja/B;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    new-instance v1, Lc6/d$b;

    .line 52
    .line 53
    invoke-direct {v1, p0, p1}, Lc6/d$b;-><init>(Lc6/d;Lc6/a;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final I(Lorg/json/JSONArray;Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONArray;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Lc6/b;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-direct {v0, v1, p1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p2, v0}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    new-instance p1, Ljava/lang/Exception;

    .line 27
    .line 28
    const-string v0, "arrayData is null"

    .line 29
    .line 30
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p2, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public J(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string p2, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p4, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 45
    .line 46
    invoke-interface {v1, v0, p1, p2, p3}, Lcom/auraudio/music/online/tidal/TidalApiService;->reNamePlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget p2, p0, Lc6/d;->h:I

    .line 51
    .line 52
    invoke-virtual {p0, p1, p2, p4}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public K(Ljava/lang/String;Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string v0, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p2, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 45
    .line 46
    invoke-interface {v1, v0, p1}, Lcom/auraudio/music/online/tidal/TidalApiService;->removeCustomPlaylist(Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget v0, p0, Lc6/d;->h:I

    .line 51
    .line 52
    invoke-virtual {p0, p1, v0, p2}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public L(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string p2, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p3, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-virtual {v1}, Lc6/e;->c()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 51
    .line 52
    invoke-interface {v2, v0, v1, p1, p2}, Lcom/auraudio/music/online/tidal/TidalApiService;->removeFavInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget p2, p0, Lc6/d;->h:I

    .line 57
    .line 58
    invoke-virtual {p0, p1, p2, p3}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public M(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string p2, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p4, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 45
    .line 46
    invoke-interface {v1, v0, p2, p1, p3}, Lcom/auraudio/music/online/tidal/TidalApiService;->removeItemForUserPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget p2, p0, Lc6/d;->h:I

    .line 51
    .line 52
    invoke-virtual {p0, p1, p2, p4}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public N(Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 2
    .line 3
    const-string v1, "8Ky7IQAz2AVnuy4x"

    .line 4
    .line 5
    const-string v2, "r_usr"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/online/tidal/TidalApiService;->requestLoginUrl(Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lc6/d$c;

    .line 28
    .line 29
    invoke-direct {v1, p0, p1}, Lc6/d$c;-><init>(Lc6/d;Lc6/a;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public O(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v4, "ALBUMS"

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v5, p4

    .line 8
    invoke-virtual/range {v0 .. v5}, Lc6/d;->search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v4, "ARTISTS"

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v5, p4

    .line 8
    invoke-virtual/range {v0 .. v5}, Lc6/d;->search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public Q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v4, "PLAYLISTS"

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v5, p4

    .line 8
    invoke-virtual/range {v0 .. v5}, Lc6/d;->search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public R(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v4, "TRACKS"

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v5, p4

    .line 8
    invoke-virtual/range {v0 .. v5}, Lc6/d;->search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final S(Lja/B;ILc6/a;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    new-instance v0, Lc6/d$g;

    .line 2
    .line 3
    invoke-direct {v0, p0, p3}, Lc6/d$g;-><init>(Lc6/d;Lc6/a;)V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lc6/d;->g:I

    .line 7
    .line 8
    if-ne p2, v1, :cond_0

    .line 9
    .line 10
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance p2, Lc6/d$h;

    .line 27
    .line 28
    invoke-direct {p2, p0, p3}, Lc6/d$h;-><init>(Lc6/d;Lc6/a;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget v1, p0, Lc6/d;->j:I

    .line 36
    .line 37
    if-ne p2, v1, :cond_1

    .line 38
    .line 39
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    new-instance p2, Lc6/d$i;

    .line 56
    .line 57
    invoke-direct {p2, p0, p3}, Lc6/d$i;-><init>(Lc6/d;Lc6/a;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    iget v1, p0, Lc6/d;->h:I

    .line 65
    .line 66
    if-ne p2, v1, :cond_2

    .line 67
    .line 68
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    new-instance p2, Lc6/d$j;

    .line 85
    .line 86
    invoke-direct {p2, p0, p3}, Lc6/d$j;-><init>(Lc6/d;Lc6/a;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_2
    iget v1, p0, Lc6/d;->i:I

    .line 94
    .line 95
    if-ne p2, v1, :cond_3

    .line 96
    .line 97
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    new-instance p2, Lc6/d$a;

    .line 114
    .line 115
    invoke-direct {p2, p0, p3}, Lc6/d$a;-><init>(Lc6/d;Lc6/a;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 119
    .line 120
    .line 121
    :cond_3
    :goto_0
    return-void
.end method

.method public getBearer()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lc6/d;->k:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lc6/d;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {v0}, Lc6/f;->c(Landroid/content/Context;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lc6/d;->k:Ljava/lang/String;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lc6/d;->k:Ljava/lang/String;

    .line 18
    .line 19
    return-object v0
.end method

.method public getProviderId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "www.tidal.com"

    .line 2
    .line 3
    return-object v0
.end method

.method public getToken(Ljava/lang/String;Lc6/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lc6/d;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    const-string v1, "urn:ietf:params:oauth:grant-type:device_code"

    .line 10
    .line 11
    const-string v2, "8Ky7IQAz2AVnuy4x"

    .line 12
    .line 13
    const-string v3, "TX6C2zpsS4JnmduzltEYEXnpM4NO8VrIuBCnhMHIHpo="

    .line 14
    .line 15
    const-string v4, "r_usr"

    .line 16
    .line 17
    move-object v5, p1

    .line 18
    invoke-interface/range {v0 .. v6}, Lcom/auraudio/music/online/tidal/TidalApiService;->getToken(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    new-instance v0, Lc6/d$d;

    .line 39
    .line 40
    invoke-direct {v0, p0, p2}, Lc6/d$d;-><init>(Lc6/d;Lc6/a;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public h(Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string v0, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p2, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-virtual {v1}, Lc6/e;->c()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, p0, Lc6/d;->b:Lc6/e;

    .line 51
    .line 52
    invoke-virtual {v2}, Lc6/e;->a()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    iget-object v3, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 57
    .line 58
    invoke-interface {v3, v0, v1, v2, p1}, Lcom/auraudio/music/online/tidal/TidalApiService;->addAlbumOnFav(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget v0, p0, Lc6/d;->h:I

    .line 63
    .line 64
    invoke-virtual {p0, p1, v0, p2}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public i(Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string v0, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p2, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-virtual {v1}, Lc6/e;->c()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, p0, Lc6/d;->b:Lc6/e;

    .line 51
    .line 52
    invoke-virtual {v2}, Lc6/e;->a()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    iget-object v3, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 57
    .line 58
    invoke-interface {v3, v0, v1, v2, p1}, Lcom/auraudio/music/online/tidal/TidalApiService;->addArtistOnFav(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget v0, p0, Lc6/d;->h:I

    .line 63
    .line 64
    invoke-virtual {p0, p1, v0, p2}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public isTokenValid()Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_2

    .line 11
    .line 12
    invoke-static {}, Lc6/f;->k()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    return v1

    .line 19
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    iget-object v0, p0, Lc6/d;->a:Landroid/content/Context;

    .line 24
    .line 25
    invoke-static {v0}, Lc6/f;->d(Landroid/content/Context;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    sub-long/2addr v2, v4

    .line 30
    const-wide/16 v4, 0x3e8

    .line 31
    .line 32
    div-long/2addr v2, v4

    .line 33
    const-wide/16 v4, 0xe10

    .line 34
    .line 35
    div-long/2addr v2, v4

    .line 36
    const-wide/16 v4, 0x8

    .line 37
    .line 38
    cmp-long v0, v2, v4

    .line 39
    .line 40
    if-gtz v0, :cond_1

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    return v0

    .line 44
    :cond_1
    invoke-static {}, Lc6/f;->q()V

    .line 45
    .line 46
    .line 47
    :cond_2
    return v1
.end method

.method public j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string p2, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p4, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-virtual {v0}, Lc6/e;->a()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 51
    .line 52
    move-object v4, p3

    .line 53
    move-object v5, p1

    .line 54
    move-object v7, p2

    .line 55
    invoke-interface/range {v2 .. v7}, Lcom/auraudio/music/online/tidal/TidalApiService;->addItemsToPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget p2, p0, Lc6/d;->h:I

    .line 60
    .line 61
    invoke-virtual {p0, p1, p2, p4}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public k(Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string v0, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p2, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-virtual {v1}, Lc6/e;->c()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, p0, Lc6/d;->b:Lc6/e;

    .line 51
    .line 52
    invoke-virtual {v2}, Lc6/e;->a()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    iget-object v3, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 57
    .line 58
    invoke-interface {v3, v0, v1, v2, p1}, Lcom/auraudio/music/online/tidal/TidalApiService;->addPlaylistOnFav(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget v0, p0, Lc6/d;->h:I

    .line 63
    .line 64
    invoke-virtual {p0, p1, v0, p2}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public l(Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string v0, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p2, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-virtual {v1}, Lc6/e;->c()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, p0, Lc6/d;->b:Lc6/e;

    .line 51
    .line 52
    invoke-virtual {v2}, Lc6/e;->a()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    iget-object v3, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 57
    .line 58
    invoke-interface {v3, v0, v1, v2, p1}, Lcom/auraudio/music/online/tidal/TidalApiService;->addTrackOnFav(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget v0, p0, Lc6/d;->h:I

    .line 63
    .line 64
    invoke-virtual {p0, p1, v0, p2}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public m(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string p2, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p3, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-virtual {v1}, Lc6/e;->c()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 51
    .line 52
    invoke-interface {v2, v0, v1, p1, p2}, Lcom/auraudio/music/online/tidal/TidalApiService;->createNewPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget p2, p0, Lc6/d;->i:I

    .line 57
    .line 58
    invoke-virtual {p0, p1, p2, p3}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public n(Ljava/lang/String;Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Bearer "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/tidal/TidalApiService;->fetchSession(Ljava/lang/String;)Lja/B;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    new-instance v0, Lc6/d$f;

    .line 41
    .line 42
    invoke-direct {v0, p0, p2}, Lc6/d$f;-><init>(Lc6/d;Lc6/a;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string p2, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p4, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-static {v0}, Lc6/d;->r(Lc6/e;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 51
    .line 52
    move-object v4, p1

    .line 53
    move-object v6, p2

    .line 54
    move-object v7, p3

    .line 55
    invoke-interface/range {v2 .. v7}, Lcom/auraudio/music/online/tidal/TidalApiService;->getAlbumsOnArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget p2, p0, Lc6/d;->g:I

    .line 60
    .line 61
    invoke-virtual {p0, p1, p2, p4}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public onRequestActiveUser(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestAlbum(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestAlbumBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "JJ)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestAlbumByArtistId(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestArtist(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestArtistGroup(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestArtistGroupById(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestBuyProduct(ILjava/util/Map;Lcom/auraudio/music/online/p;)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/auraudio/music/online/p;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestFavAlbum(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestFavTrack(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestHotspot(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestMenuContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestMenuPlaylistContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestMusicListBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "JJ)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestOrderPlanListByPlanTyep(ILjava/util/Map;JI)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;JI)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestPlaylist(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestSearch(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestTrack(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestTrackBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "JJ)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestTrialInfo(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestUserId(ILjava/util/Map;)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestUserInfo(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestUserProfile(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onRequestUserProfileByPlanType(ILjava/util/Map;JI)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;JI)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public p(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string p2, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p3, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-virtual {v0}, Lc6/e;->c()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 51
    .line 52
    invoke-virtual {v0}, Lc6/e;->a()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 57
    .line 58
    const-string v5, "DATE"

    .line 59
    .line 60
    const-string v6, "DESC"

    .line 61
    .line 62
    move-object v8, p1

    .line 63
    move-object v9, p2

    .line 64
    invoke-interface/range {v2 .. v9}, Lcom/auraudio/music/online/tidal/TidalApiService;->getAllPlaylists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iget p2, p0, Lc6/d;->g:I

    .line 69
    .line 70
    invoke-virtual {p0, p1, p2, p3}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public q(Ljava/lang/String;Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string v0, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p2, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-virtual {v1}, Lc6/e;->a()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 51
    .line 52
    invoke-interface {v2, v0, p1, v1}, Lcom/auraudio/music/online/tidal/TidalApiService;->getContributors(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget v0, p0, Lc6/d;->g:I

    .line 57
    .line 58
    invoke-virtual {p0, p1, v0, p2}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public refreshToken(Ljava/lang/String;Lc6/a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 2
    .line 3
    const-string v4, "r_usr"

    .line 4
    .line 5
    const-string v5, "refresh_token"

    .line 6
    .line 7
    const-string v2, "8Ky7IQAz2AVnuy4x"

    .line 8
    .line 9
    const-string v3, "TX6C2zpsS4JnmduzltEYEXnpM4NO8VrIuBCnhMHIHpo="

    .line 10
    .line 11
    move-object v1, p1

    .line 12
    invoke-interface/range {v0 .. v5}, Lcom/auraudio/music/online/tidal/TidalApiService;->refreshToken(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lc6/d$e;

    .line 33
    .line 34
    invoke-direct {v0, p0, p2}, Lc6/d$e;-><init>(Lc6/d;Lc6/a;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public s(Lc6/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "TidalManager"

    .line 8
    .line 9
    const-string v1, "Please login first."

    .line 10
    .line 11
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance v0, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {v0}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v0}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 24
    .line 25
    invoke-virtual {v0}, Lc6/e;->c()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    new-instance v0, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v1, "Bearer "

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 51
    .line 52
    invoke-virtual {v0}, Lc6/e;->a()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    const-string v6, "DESC"

    .line 57
    .line 58
    iget-object v1, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 59
    .line 60
    const-string v5, "DATE"

    .line 61
    .line 62
    invoke-interface/range {v1 .. v6}, Lcom/auraudio/music/online/tidal/TidalApiService;->getCreatedPlaylists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget v1, p0, Lc6/d;->g:I

    .line 67
    .line 68
    invoke-virtual {p0, v0, v1, p1}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string p2, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p5, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-static {v0}, Lc6/d;->r(Lc6/e;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 51
    .line 52
    move-object v5, p1

    .line 53
    move-object v6, p2

    .line 54
    move-object v7, p3

    .line 55
    move-object v8, p4

    .line 56
    invoke-interface/range {v2 .. v8}, Lcom/auraudio/music/online/tidal/TidalApiService;->search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget p2, p0, Lc6/d;->g:I

    .line 61
    .line 62
    invoke-virtual {p0, p1, p2, p5}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public t(Ljava/lang/String;Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string v0, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p2, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-static {v1}, Lc6/d;->r(Lc6/e;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 51
    .line 52
    invoke-interface {v2, v0, p1, v1}, Lcom/auraudio/music/online/tidal/TidalApiService;->getEditorialListPath(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget v0, p0, Lc6/d;->j:I

    .line 57
    .line 58
    invoke-virtual {p0, p1, v0, p2}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p6

    .line 3
    .line 4
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    const-string v2, "TidalManager"

    .line 11
    .line 12
    const-string v3, "Please login first."

    .line 13
    .line 14
    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    new-instance v2, Lc6/d$k;

    .line 18
    .line 19
    invoke-direct {v2}, Lc6/d$k;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-interface {v1, v2}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v3, "Bearer "

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    iget-object v2, v0, Lc6/d;->b:Lc6/e;

    .line 48
    .line 49
    invoke-static {v2}, Lc6/d;->r(Lc6/e;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    iget-object v4, v0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 54
    .line 55
    move-object v6, p1

    .line 56
    move-object v7, p2

    .line 57
    move-object v8, p3

    .line 58
    move-object/from16 v10, p4

    .line 59
    .line 60
    move-object/from16 v11, p5

    .line 61
    .line 62
    invoke-interface/range {v4 .. v11}, Lcom/auraudio/music/online/tidal/TidalApiService;->getEditorialPathInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iget v3, v0, Lc6/d;->g:I

    .line 67
    .line 68
    invoke-virtual {p0, v2, v3, v1}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string p2, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p4, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-virtual {v0}, Lc6/e;->c()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 51
    .line 52
    invoke-virtual {v0}, Lc6/e;->a()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 57
    .line 58
    const-string v6, "DATE"

    .line 59
    .line 60
    const-string v7, "DESC"

    .line 61
    .line 62
    move-object v5, p1

    .line 63
    move-object v9, p2

    .line 64
    move-object v10, p3

    .line 65
    invoke-interface/range {v2 .. v10}, Lcom/auraudio/music/online/tidal/TidalApiService;->getInfoOnFav(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget p2, p0, Lc6/d;->g:I

    .line 70
    .line 71
    invoke-virtual {p0, p1, p2, p4}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string p2, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p4, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-virtual {v0}, Lc6/e;->a()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 51
    .line 52
    const-string v5, "DATE"

    .line 53
    .line 54
    const-string v6, "ASC"

    .line 55
    .line 56
    move-object v4, p1

    .line 57
    move-object v8, p2

    .line 58
    move-object v9, p3

    .line 59
    invoke-interface/range {v2 .. v9}, Lcom/auraudio/music/online/tidal/TidalApiService;->getItemsOnPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget p2, p0, Lc6/d;->g:I

    .line 64
    .line 65
    invoke-virtual {p0, p1, p2, p4}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public y(Ljava/lang/String;Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string v0, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p2, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-virtual {v1}, Lc6/e;->a()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 51
    .line 52
    invoke-interface {v2, v0, p1, v1}, Lcom/auraudio/music/online/tidal/TidalApiService;->getPlaylistInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget v0, p0, Lc6/d;->i:I

    .line 57
    .line 58
    invoke-virtual {p0, p1, v0, p2}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lc6/d;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "TidalManager"

    .line 8
    .line 9
    const-string p2, "Please login first."

    .line 10
    .line 11
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    new-instance p1, Lc6/d$k;

    .line 15
    .line 16
    invoke-direct {p1}, Lc6/d$k;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p4, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Bearer "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lc6/d;->getBearer()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v0, p0, Lc6/d;->b:Lc6/e;

    .line 45
    .line 46
    invoke-static {v0}, Lc6/d;->r(Lc6/e;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    iget-object v2, p0, Lc6/d;->d:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 51
    .line 52
    move-object v4, p1

    .line 53
    move-object v6, p2

    .line 54
    move-object v7, p3

    .line 55
    invoke-interface/range {v2 .. v7}, Lcom/auraudio/music/online/tidal/TidalApiService;->getSimilarOnArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget p2, p0, Lc6/d;->g:I

    .line 60
    .line 61
    invoke-virtual {p0, p1, p2, p4}, Lc6/d;->S(Lja/B;ILc6/a;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method
