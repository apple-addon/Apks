.class public Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "FileListAODTO"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FolderListDTO;,
        Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;
    }
.end annotation


# instance fields
.field private count:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "count"
    .end annotation
.end field

.field private fileList:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "fileList"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;",
            ">;"
        }
    .end annotation
.end field

.field private fileListSize:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "fileListSize"
    .end annotation
.end field

.field private folderList:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "folderList"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FolderListDTO;",
            ">;"
        }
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
.method public getCount()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;->count:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFileList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;->fileList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFileListSize()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;->fileListSize:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFolderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FolderListDTO;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;->folderList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCount(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;->count:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setFileList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;->fileList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setFileListSize(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;->fileListSize:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setFolderList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FolderListDTO;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;->folderList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method
