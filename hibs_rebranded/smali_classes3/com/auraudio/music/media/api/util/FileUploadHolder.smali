.class public Lcom/auraudio/music/media/api/util/FileUploadHolder;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public fileName:Ljava/lang/String;

.field public fileOutPutStream:Ljava/io/BufferedOutputStream;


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
.method public reset()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/media/api/util/FileUploadHolder;->fileName:Ljava/lang/String;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/auraudio/music/media/api/util/FileUploadHolder;->fileOutPutStream:Ljava/io/BufferedOutputStream;

    .line 5
    .line 6
    return-void
.end method
