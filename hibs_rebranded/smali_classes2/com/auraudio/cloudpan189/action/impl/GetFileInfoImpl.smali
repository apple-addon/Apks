.class public Lcom/auraudio/cloudpan189/action/impl/GetFileInfoImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/cloudpan189/action/IGetFileInfo;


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
    iput-object v0, p0, Lcom/auraudio/cloudpan189/action/impl/GetFileInfoImpl;->gson:Lcom/google/gson/Gson;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getFileInfo(Ljava/lang/String;Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;)Lcom/auraudio/cloudpan189/entity/response/GetFileInfoResponse;
    .locals 2

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, Lcom/auraudio/cloudpan189/util/Api;->getInstance()Lcom/auraudio/cloudpan189/util/Api;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const/4 v0, 0x0

    .line 10
    const-string v1, "https://api.cloud.189.cn/open/file/getFileInfo.action"

    .line 11
    .line 12
    invoke-virtual {p2, v0, v1, p1}, Lcom/auraudio/cloudpan189/util/Api;->sendHttpRequestWithAccessToken(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance p2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v0, "resp:"

    .line 22
    .line 23
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    const-string v0, "resp"

    .line 34
    .line 35
    invoke-static {v0, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    iget-object p2, p0, Lcom/auraudio/cloudpan189/action/impl/GetFileInfoImpl;->gson:Lcom/google/gson/Gson;

    .line 39
    .line 40
    const-class v0, Lcom/auraudio/cloudpan189/entity/response/GetFileInfoResponse;

    .line 41
    .line 42
    invoke-virtual {p2, p1, v0}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Lcom/auraudio/cloudpan189/entity/response/GetFileInfoResponse;

    .line 47
    .line 48
    return-object p1
.end method
