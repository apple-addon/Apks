.class public final synthetic Lcom/auraudio/music/media/api/controller/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/controller/FileController;

.field public final synthetic b:LA7/e;

.field public final synthetic c:Lcom/auraudio/music/media/api/util/FileUploadHolder;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/controller/FileController;LA7/e;Lcom/auraudio/music/media/api/util/FileUploadHolder;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/media/api/controller/e;->a:Lcom/auraudio/music/media/api/controller/FileController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/media/api/controller/e;->b:LA7/e;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/media/api/controller/e;->c:Lcom/auraudio/music/media/api/util/FileUploadHolder;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onCompleted(Ljava/lang/Exception;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/controller/e;->a:Lcom/auraudio/music/media/api/controller/FileController;

    iget-object v1, p0, Lcom/auraudio/music/media/api/controller/e;->b:LA7/e;

    iget-object v2, p0, Lcom/auraudio/music/media/api/controller/e;->c:Lcom/auraudio/music/media/api/util/FileUploadHolder;

    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/media/api/controller/FileController;->c(Lcom/auraudio/music/media/api/controller/FileController;LA7/e;Lcom/auraudio/music/media/api/util/FileUploadHolder;Ljava/lang/Exception;)V

    return-void
.end method
