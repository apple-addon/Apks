.class public Lcom/auraudio/cloudpan189/action/impl/GetFileDownloadUrlImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/cloudpan189/action/IGetFileDownloadUrl;


# instance fields
.field private final gson:Lcom/google/gson/Gson;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/google/gson/Gson;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/cloudpan189/action/impl/GetFileDownloadUrlImpl;->gson:Lcom/google/gson/Gson;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getFileDownloadUrl(Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;)Lcom/auraudio/cloudpan189/entity/response/DownloadUrlResponse;
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, Lcom/auraudio/cloudpan189/util/Api;->getInstance()Lcom/auraudio/cloudpan189/util/Api;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const-string v2, "https://api.cloud.189.cn/open/file/getFileDownloadUrl.action"

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2, p1}, Lcom/auraudio/cloudpan189/util/Api;->sendHttpRequestWithAccessToken(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/auraudio/cloudpan189/action/impl/GetFileDownloadUrlImpl;->gson:Lcom/google/gson/Gson;

    .line 17
    .line 18
    const-class v1, Lcom/auraudio/cloudpan189/entity/response/DownloadUrlResponse;

    .line 19
    .line 20
    invoke-virtual {v0, p1, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lcom/auraudio/cloudpan189/entity/response/DownloadUrlResponse;

    .line 25
    .line 26
    return-object p1
.end method
