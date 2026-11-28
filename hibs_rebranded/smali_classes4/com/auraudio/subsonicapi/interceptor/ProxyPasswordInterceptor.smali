.class public Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lokhttp3/Interceptor;


# instance fields
.field private apiVersions:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

.field private forceHexPassword:Z

.field private hexInterceptor:Lcom/auraudio/subsonicapi/interceptor/PasswordHexInterceptor;

.field private md5Interceptor:Lcom/auraudio/subsonicapi/interceptor/PasswordMd5Interceptor;


# direct methods
.method public constructor <init>(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;Lcom/auraudio/subsonicapi/interceptor/PasswordHexInterceptor;Lcom/auraudio/subsonicapi/interceptor/PasswordMd5Interceptor;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;->apiVersions:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;->hexInterceptor:Lcom/auraudio/subsonicapi/interceptor/PasswordHexInterceptor;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;->md5Interceptor:Lcom/auraudio/subsonicapi/interceptor/PasswordMd5Interceptor;

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;->forceHexPassword:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public intercept(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;->apiVersions:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_13_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-lt v0, v1, :cond_1

    .line 14
    .line 15
    iget-boolean v0, p0, Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;->forceHexPassword:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;->md5Interceptor:Lcom/auraudio/subsonicapi/interceptor/PasswordMd5Interceptor;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lcom/auraudio/subsonicapi/interceptor/PasswordMd5Interceptor;->intercept(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;->hexInterceptor:Lcom/auraudio/subsonicapi/interceptor/PasswordHexInterceptor;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Lcom/auraudio/subsonicapi/interceptor/PasswordHexInterceptor;->intercept(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public setApiVersions(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;->apiVersions:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    return-void
.end method
