.class public Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static params:Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;


# instance fields
.field public folderId:Ljava/lang/String;

.field public forcedDelete:S


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;->params:Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;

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
    const/4 v0, 0x0

    .line 5
    iput-short v0, p0, Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;->forcedDelete:S

    .line 6
    .line 7
    return-void
.end method

.method public static get()Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;->params:Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public forcedDelete(S)Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;
    .locals 0

    .line 1
    iput-short p1, p0, Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;->forcedDelete:S

    .line 2
    .line 3
    return-object p0
.end method

.method public setFolderId(Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;->folderId:Ljava/lang/String;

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
    const-string v1, "folderId="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;->folderId:Ljava/lang/String;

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
    const-string v1, "&forcedDelete="

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-short v1, p0, Lcom/auraudio/cloudpan189/entity/request/DeleteFolderParams;->forcedDelete:S

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    return-object v0
.end method
