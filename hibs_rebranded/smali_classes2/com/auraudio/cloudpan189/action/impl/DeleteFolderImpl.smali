.class public Lcom/auraudio/cloudpan189/action/impl/DeleteFolderImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/cloudpan189/action/IDeleteFolder;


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


# virtual methods
.method public deleteFolder(Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;)Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;->toString()Ljava/lang/String;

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
    const/4 v1, 0x1

    .line 10
    const-string v2, "https://api.cloud.189.cn/open/file/deleteFolder.action"

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2, p1}, Lcom/auraudio/cloudpan189/util/Api;->sendHttpRequestWithAccessToken(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return-object p1
.end method
