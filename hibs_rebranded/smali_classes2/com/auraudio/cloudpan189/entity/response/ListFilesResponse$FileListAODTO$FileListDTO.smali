.class public Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "FileListDTO"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO$IconDTO;
    }
.end annotation


# instance fields
.field private createDate:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "createDate"
    .end annotation
.end field

.field private fileCata:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "fileCata"
    .end annotation
.end field

.field private icon:Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO$IconDTO;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "icon"
    .end annotation
.end field

.field private id:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "id"
    .end annotation
.end field

.field private lastOpTime:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "lastOpTime"
    .end annotation
.end field

.field private md5:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "md5"
    .end annotation
.end field

.field private mediaType:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "mediaType"
    .end annotation
.end field

.field private name:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "name"
    .end annotation
.end field

.field private orientation:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "orientation"
    .end annotation
.end field

.field private rev:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "rev"
    .end annotation
.end field

.field private size:Ljava/lang/Long;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "size"
    .end annotation
.end field

.field private starLabel:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "starLabel"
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
.method public getCreateDate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->createDate:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFileCata()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->fileCata:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIcon()Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO$IconDTO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->icon:Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO$IconDTO;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLastOpTime()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->lastOpTime:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMd5()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->md5:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMediaType()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->mediaType:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOrientation()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->orientation:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRev()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->rev:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSize()Ljava/lang/Long;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->size:Ljava/lang/Long;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStarLabel()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->starLabel:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCreateDate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->createDate:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFileCata(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->fileCata:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setIcon(Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO$IconDTO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->icon:Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO$IconDTO;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLastOpTime(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->lastOpTime:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMd5(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->md5:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMediaType(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->mediaType:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setOrientation(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->orientation:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setRev(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->rev:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSize(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->size:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public setStarLabel(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;->starLabel:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
