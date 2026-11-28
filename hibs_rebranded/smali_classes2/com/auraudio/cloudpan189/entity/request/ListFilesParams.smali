.class public Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final listFileParams:Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;


# instance fields
.field public descending:Ljava/lang/String;

.field public folderId:Ljava/lang/String;

.field public iconOption:I

.field public mediaAttr:Ljava/lang/String;

.field public mediaType:Ljava/lang/String;

.field public orderBy:Ljava/lang/String;

.field public pageNum:I

.field public pageSize:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->listFileParams:Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->pageNum:I

    .line 6
    .line 7
    const/16 v1, 0x3c

    .line 8
    .line 9
    iput v1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->pageSize:I

    .line 10
    .line 11
    const-string v1, "-14"

    .line 12
    .line 13
    iput-object v1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->folderId:Ljava/lang/String;

    .line 14
    .line 15
    iput v0, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->iconOption:I

    .line 16
    .line 17
    const-string v0, "lastOpTime"

    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->orderBy:Ljava/lang/String;

    .line 20
    .line 21
    const-string v0, "true"

    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->descending:Ljava/lang/String;

    .line 24
    .line 25
    const-string v0, "0"

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->mediaType:Ljava/lang/String;

    .line 28
    .line 29
    const-string v0, "1"

    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->mediaAttr:Ljava/lang/String;

    .line 32
    .line 33
    return-void
.end method

.method public static get()Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->listFileParams:Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public setDescending(Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->descending:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setFolderId(Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->folderId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setIconOption(I)Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->iconOption:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setMediaAttr(Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->mediaAttr:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setMediaType(Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->mediaType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setOrderBy(Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->orderBy:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setPageNum(I)Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->pageNum:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setPageSize(I)Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->pageSize:I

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
    const-string v1, "pageNum="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->pageNum:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "&pageSize="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->pageSize:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, "&folderId="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->folderId:Ljava/lang/String;

    .line 32
    .line 33
    const-string v2, ""

    .line 34
    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    move-object v1, v2

    .line 38
    :cond_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v1, "&iconOption="

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget v1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->iconOption:I

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v1, "&orderBy="

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->orderBy:Ljava/lang/String;

    .line 57
    .line 58
    if-nez v1, :cond_1

    .line 59
    .line 60
    move-object v1, v2

    .line 61
    :cond_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v1, "&descending="

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->descending:Ljava/lang/String;

    .line 70
    .line 71
    if-nez v1, :cond_2

    .line 72
    .line 73
    move-object v1, v2

    .line 74
    :cond_2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v1, "&mediaType="

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget-object v1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->mediaType:Ljava/lang/String;

    .line 83
    .line 84
    if-nez v1, :cond_3

    .line 85
    .line 86
    move-object v1, v2

    .line 87
    :cond_3
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v1, "&mediaAttr="

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->mediaAttr:Ljava/lang/String;

    .line 96
    .line 97
    if-nez v1, :cond_4

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_4
    move-object v2, v1

    .line 101
    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    return-object v0
.end method
