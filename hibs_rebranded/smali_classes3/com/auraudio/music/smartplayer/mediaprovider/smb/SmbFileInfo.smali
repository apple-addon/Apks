.class public Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;
    }
.end annotation


# instance fields
.field private embeddedCueString:Ljava/lang/String;

.field private isRoot:Z

.field private length:J

.field private mIsDirectory:Z

.field private mRootName:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private path:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mIsDirectory:Z

    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->name:Ljava/lang/String;

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->path:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mRootName:Ljava/lang/String;

    .line 6
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->isRoot:Z

    .line 7
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->parseRootNameAndRootPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;

    move-result-object p1

    .line 8
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;->rootName:Ljava/lang/String;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->name:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p2, 0x1

    .line 19
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mIsDirectory:Z

    .line 20
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mRootName:Ljava/lang/String;

    .line 21
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getParentPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->path:Ljava/lang/String;

    .line 22
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mRootName:Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->parseRootNameAndRootPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;

    move-result-object p1

    .line 23
    iget-object p3, p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;->rootPath:Ljava/lang/String;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->path:Ljava/lang/String;

    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_1

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;->rootPath:Ljava/lang/String;

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "/"

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->path:Ljava/lang/String;

    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :cond_1
    :goto_0
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->isRoot:Z

    if-eqz p2, :cond_2

    .line 24
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;->rootName:Ljava/lang/String;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->name:Ljava/lang/String;

    goto :goto_1

    .line 25
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->path:Ljava/lang/String;

    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getParentName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->name:Ljava/lang/String;

    :goto_1
    return-void
.end method

.method public constructor <init>(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 1

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mIsDirectory:Z

    .line 11
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->name:Ljava/lang/String;

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    .line 12
    const-string p1, "/"

    invoke-virtual {p2, p1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->name:Ljava/lang/String;

    const-string p2, "\\"

    invoke-virtual {p1, p2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 13
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->name:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    add-int/lit8 p2, p2, -0x1

    invoke-virtual {p1, v0, p2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->name:Ljava/lang/String;

    .line 14
    :cond_1
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->path:Ljava/lang/String;

    .line 15
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mRootName:Ljava/lang/String;

    .line 16
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->isRoot:Z

    .line 17
    iput-wide p5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->length:J

    return-void
.end method

.method public static getNoHeaderPath(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->fileterCredentialsString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->SMB_START_STRING:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->SMB_START_STRING:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    :cond_0
    const-string v0, "/"

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v1, -0x1

    .line 34
    if-eq v0, v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    :cond_1
    return-object p0
.end method

.method private getParentName(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const-string v0, "/"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    sub-int/2addr v2, v1

    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-virtual {p1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    :cond_1
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v2, -0x1

    .line 34
    if-eq v0, v2, :cond_2

    .line 35
    .line 36
    add-int/2addr v0, v1

    .line 37
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    :cond_2
    :goto_0
    return-object p1
.end method

.method private getParentPath(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const-string v0, "/"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x0

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    sub-int/2addr v2, v1

    .line 25
    invoke-virtual {p1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    :cond_1
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v2, -0x1

    .line 34
    if-eq v0, v2, :cond_2

    .line 35
    .line 36
    add-int/2addr v0, v1

    .line 37
    invoke-virtual {p1, v3, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :cond_2
    :goto_0
    return-object p1
.end method


# virtual methods
.method public getDisplayPath()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "/"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mRootName:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->path:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getNoHeaderPath(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public getEmbeddedCueString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->embeddedCueString:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->path:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRootName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mRootName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isDirectory()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mIsDirectory:Z

    .line 2
    .line 3
    return v0
.end method

.method public isRoot()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->isRoot:Z

    .line 2
    .line 3
    return v0
.end method

.method public parseRootNameAndRootPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mRootName:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "|"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, -0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mRootName:Ljava/lang/String;

    .line 13
    .line 14
    add-int/lit8 v1, v0, 0x1

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mRootName:Ljava/lang/String;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {v1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;

    .line 28
    .line 29
    invoke-direct {v1, v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object v1

    .line 33
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;

    .line 34
    .line 35
    const-string v1, ""

    .line 36
    .line 37
    invoke-direct {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method

.method public setEmbeddedCueString(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->embeddedCueString:Ljava/lang/String;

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
    const-string v1, "SmbFileInfo{mIsDirectory="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mIsDirectory:Z

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", name=\'"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->name:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const/16 v1, 0x27

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v2, ", path=\'"

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->path:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v2, ", mRootName=\'"

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->mRootName:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v2, ", isRoot="

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->isRoot:Z

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v2, ", embeddedCueString=\'"

    .line 68
    .line 69
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->embeddedCueString:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const/16 v1, 0x7d

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    return-object v0
.end method
