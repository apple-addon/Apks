.class public Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;
    }
.end annotation


# instance fields
.field private fileListAO:Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "fileListAO"
    .end annotation
.end field

.field private lastRev:Ljava/lang/Long;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "lastRev"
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
.method public getFileListAO()Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;->fileListAO:Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLastRev()Ljava/lang/Long;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;->lastRev:Ljava/lang/Long;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResCode()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;->resCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;->resMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setFileListAO(Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;->fileListAO:Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;

    .line 2
    .line 3
    return-void
.end method

.method public setLastRev(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;->lastRev:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public setResCode(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;->resCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setResMessage(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;->resMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
