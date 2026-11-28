.class public Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO$IconDTO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "IconDTO"
.end annotation


# instance fields
.field private largeUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "largeUrl"
    .end annotation
.end field

.field private smallUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "smallUrl"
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
.method public getLargeUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO$IconDTO;->largeUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSmallUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO$IconDTO;->smallUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setLargeUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO$IconDTO;->largeUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSmallUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/response/ListFilesResponse$FileListAODTO$FileListDTO$IconDTO;->smallUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
