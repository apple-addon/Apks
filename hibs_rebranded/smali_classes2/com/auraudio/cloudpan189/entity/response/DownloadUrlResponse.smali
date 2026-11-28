.class public Lcom/auraudio/cloudpan189/entity/response/DownloadUrlResponse;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private fileDownloadUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "fileDownloadUrl"
    .end annotation
.end field

.field private resCode:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "res_code"
    .end annotation
.end field

.field private resMessage:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "res_message"
    .end annotation
.end field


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
.method public getFileDownloadUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/DownloadUrlResponse;->fileDownloadUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResCode()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/DownloadUrlResponse;->resCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/DownloadUrlResponse;->resMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setFileDownloadUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/DownloadUrlResponse;->fileDownloadUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setResCode(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/DownloadUrlResponse;->resCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setResMessage(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/DownloadUrlResponse;->resMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
