.class public Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static fileInfoParams:Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;


# instance fields
.field public fileId:Ljava/lang/String;

.field public filePath:Ljava/lang/String;

.field public iconOption:I

.field public mediaAttr:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;->fileInfoParams:Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;->mediaAttr:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;->iconOption:I

    .line 8
    .line 9
    return-void
.end method

.method public static get()Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;->fileInfoParams:Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public setFileId(Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;->fileId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setFilePath(Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;->filePath:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setIconOption(I)Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;->iconOption:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setMediaAttr(I)Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;->mediaAttr:I

    .line 2
    .line 3
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "fileId="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;->fileId:Ljava/lang/String;

    .line 12
    .line 13
    const-string v2, ""

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    move-object v1, v2

    .line 18
    :cond_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, "&filePath="

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;->filePath:Ljava/lang/String;

    .line 27
    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move-object v2, v1

    .line 32
    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v1, "&mediaAttr="

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget v1, p0, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;->mediaAttr:I

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v1, "&iconOption="

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget v1, p0, Lcom/auraudio/cloudpan189/entity/request/FileInfoParams;->iconOption:I

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    return-object v0
.end method
