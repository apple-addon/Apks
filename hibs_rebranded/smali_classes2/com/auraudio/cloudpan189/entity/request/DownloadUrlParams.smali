.class public Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static downloadUrlParams:Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;


# instance fields
.field public fileId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;->downloadUrlParams:Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static get()Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;->downloadUrlParams:Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public setFileId(Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;->fileId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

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
    iget-object v1, p0, Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;->fileId:Ljava/lang/String;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    const-string v1, ""

    .line 16
    .line 17
    :cond_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method
