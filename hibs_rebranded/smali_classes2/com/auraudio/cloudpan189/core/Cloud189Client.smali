.class public Lcom/auraudio/cloudpan189/core/Cloud189Client;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/cloudpan189/action/IAppLogin;
.implements Lcom/auraudio/cloudpan189/action/IGetFileDownloadUrl;
.implements Lcom/auraudio/cloudpan189/action/IListFiles;
.implements Lcom/auraudio/cloudpan189/action/IGetFileInfo;
.implements Lcom/auraudio/cloudpan189/action/IDeleteFile;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/cloudpan189/core/Cloud189Client$InstanceHolder;
    }
.end annotation


# instance fields
.field private accessToken:Ljava/lang/String;

.field private appLoginImpl:Lcom/auraudio/cloudpan189/action/IAppLogin;

.field private deleteFilesImpl:Lcom/auraudio/cloudpan189/action/IDeleteFile;

.field private getFileDownloadUrlImpl:Lcom/auraudio/cloudpan189/action/IGetFileDownloadUrl;

.field private getFileInfoImpl:Lcom/auraudio/cloudpan189/action/IGetFileInfo;

.field private listFilesImpl:Lcom/auraudio/cloudpan189/action/IListFiles;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl;

    invoke-direct {v0}, Lcom/auraudio/cloudpan189/action/impl/AppLoginImpl;-><init>()V

    iput-object v0, p0, Lcom/auraudio/cloudpan189/core/Cloud189Client;->appLoginImpl:Lcom/auraudio/cloudpan189/action/IAppLogin;

    .line 4
    new-instance v0, Lcom/auraudio/cloudpan189/action/impl/GetFileDownloadUrlImpl;

    invoke-direct {v0}, Lcom/auraudio/cloudpan189/action/impl/GetFileDownloadUrlImpl;-><init>()V

    iput-object v0, p0, Lcom/auraudio/cloudpan189/core/Cloud189Client;->getFileDownloadUrlImpl:Lcom/auraudio/cloudpan189/action/IGetFileDownloadUrl;

    .line 5
    new-instance v0, Lcom/auraudio/cloudpan189/action/impl/ListFilesImpl;

    invoke-direct {v0}, Lcom/auraudio/cloudpan189/action/impl/ListFilesImpl;-><init>()V

    iput-object v0, p0, Lcom/auraudio/cloudpan189/core/Cloud189Client;->listFilesImpl:Lcom/auraudio/cloudpan189/action/IListFiles;

    .line 6
    new-instance v0, Lcom/auraudio/cloudpan189/action/impl/GetFileInfoImpl;

    invoke-direct {v0}, Lcom/auraudio/cloudpan189/action/impl/GetFileInfoImpl;-><init>()V

    iput-object v0, p0, Lcom/auraudio/cloudpan189/core/Cloud189Client;->getFileInfoImpl:Lcom/auraudio/cloudpan189/action/IGetFileInfo;

    .line 7
    new-instance v0, Lcom/auraudio/cloudpan189/action/impl/DeleteFileImpl;

    invoke-direct {v0}, Lcom/auraudio/cloudpan189/action/impl/DeleteFileImpl;-><init>()V

    iput-object v0, p0, Lcom/auraudio/cloudpan189/core/Cloud189Client;->deleteFilesImpl:Lcom/auraudio/cloudpan189/action/IDeleteFile;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/cloudpan189/core/Cloud189Client$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/cloudpan189/core/Cloud189Client;-><init>()V

    return-void
.end method

.method public static getInstance()Lcom/auraudio/cloudpan189/core/Cloud189Client;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/cloudpan189/core/Cloud189Client$InstanceHolder;->instance:Lcom/auraudio/cloudpan189/core/Cloud189Client;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public deleteFiles(Lcom/auraudio/cloudpan189/entity/request/DeleteFileParams;)Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/core/Cloud189Client;->deleteFilesImpl:Lcom/auraudio/cloudpan189/action/IDeleteFile;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/cloudpan189/action/IDeleteFile;->deleteFiles(Lcom/auraudio/cloudpan189/entity/request/DeleteFileParams;)Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getAccessToken()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/core/Cloud189Client;->accessToken:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFileDownloadUrl(Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;)Lcom/auraudio/cloudpan189/entity/response/DownloadUrlResponse;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/core/Cloud189Client;->getFileDownloadUrlImpl:Lcom/auraudio/cloudpan189/action/IGetFileDownloadUrl;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/cloudpan189/action/IGetFileDownloadUrl;->getFileDownloadUrl(Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;)Lcom/auraudio/cloudpan189/entity/response/DownloadUrlResponse;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getFileInfo(Ljava/lang/String;Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;)Lcom/auraudio/cloudpan189/entity/response/GetFileInfoResponse;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/core/Cloud189Client;->getFileInfoImpl:Lcom/auraudio/cloudpan189/action/IGetFileInfo;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/auraudio/cloudpan189/action/IGetFileInfo;->getFileInfo(Ljava/lang/String;Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;)Lcom/auraudio/cloudpan189/entity/response/GetFileInfoResponse;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getFileInfoByPath(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public getFilePath(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public init(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/cloudpan189/core/Cloud189Client;->setAccessToken(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public listFiles(Ljava/lang/String;Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;)Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/core/Cloud189Client;->listFilesImpl:Lcom/auraudio/cloudpan189/action/IListFiles;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/auraudio/cloudpan189/action/IListFiles;->listFiles(Ljava/lang/String;Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;)Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public login(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/cloudpan189/core/Cloud189Client;->appLoginImpl:Lcom/auraudio/cloudpan189/action/IAppLogin;

    invoke-interface {v0, p1, p2, p3, p4}, Lcom/auraudio/cloudpan189/action/IAppLogin;->login(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;

    move-result-object p1

    return-object p1
.end method

.method public login(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/core/Cloud189Client;->appLoginImpl:Lcom/auraudio/cloudpan189/action/IAppLogin;

    invoke-interface {v0, p1, p2}, Lcom/auraudio/cloudpan189/action/IAppLogin;->login(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/action/AppLoginToken;

    move-result-object p1

    return-object p1
.end method

.method public setAccessToken(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/core/Cloud189Client;->accessToken:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
