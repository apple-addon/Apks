.class public LH6/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH6/a$b;
    }
.end annotation


# instance fields
.field public a:Lcom/auraudio/subsonicapi/SubsonicApiClient;

.field public b:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LH6/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LH6/a;-><init>()V

    return-void
.end method

.method public static e()LH6/a;
    .locals 1

    .line 1
    invoke-static {}, LH6/a$b;->a()LH6/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, LH6/a;->a:Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getOkhttpClient()Lokhttp3/OkHttpClient;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lokhttp3/OkHttpClient;->dispatcher()Lokhttp3/Dispatcher;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lokhttp3/Dispatcher;->cancelAll()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public b()Lcom/auraudio/subsonicapi/SubsonicApiClient;
    .locals 9

    .line 1
    iget-object v0, p0, LH6/a;->a:Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, LH6/a;->b:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    return-object v0

    .line 12
    :cond_1
    iget-object v2, v0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->baseUrl:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v3, v0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->username:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v4, v0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->password:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v6, v0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->clientID:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v7, v0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->name:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v5, v0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->minimalProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 23
    .line 24
    iget-boolean v8, v0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->allowSelfSignedCertificate:Z

    .line 25
    .line 26
    new-instance v0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    invoke-direct/range {v1 .. v8}, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    new-instance v1, Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 33
    .line 34
    invoke-direct {v1, v0}, Lcom/auraudio/subsonicapi/SubsonicApiClient;-><init>(Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;)V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, LH6/a;->a:Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 38
    .line 39
    return-object v1
.end method

.method public c()Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;
    .locals 1

    .line 1
    iget-object v0, p0, LH6/a;->b:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 2
    .line 3
    return-object v0
.end method

.method public d(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LH6/a;->b:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 7
    .line 8
    iget-object v1, v1, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->baseUrl:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, "/rest/getCoverArt.view?id="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string p1, "&u="

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, LH6/a;->b:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 27
    .line 28
    iget-object p1, p1, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->username:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string p1, "&c=hiby&f=json&v="

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LH6/a;->b:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 39
    .line 40
    iget-object p1, p1, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->minimalProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 41
    .line 42
    iget-object p1, p1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->restApiVersion:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string p1, "&p="

    .line 48
    .line 49
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, LH6/a;->b:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 53
    .line 54
    iget-object p1, p1, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->password:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1
.end method

.method public f(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LH6/a;->b:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 7
    .line 8
    iget-object v1, v1, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->baseUrl:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, "/rest/stream.view?id="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object p1, p1, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->id:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p1, "&u="

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LH6/a;->b:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 29
    .line 30
    iget-object p1, p1, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->username:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p1, "&c=hiby&f=json&v="

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, LH6/a;->b:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 41
    .line 42
    iget-object p1, p1, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->minimalProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 43
    .line 44
    iget-object p1, p1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->restApiVersion:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p1, "&p="

    .line 50
    .line 51
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, LH6/a;->b:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 55
    .line 56
    iget-object p1, p1, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->password:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    return-object p1
.end method

.method public g(Lcom/auraudio/subsonicapi/SubsonicApiClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH6/a;->a:Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 2
    .line 3
    return-void
.end method

.method public h(Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH6/a;->b:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, LH6/a;->a:Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 5
    .line 6
    return-void
.end method
