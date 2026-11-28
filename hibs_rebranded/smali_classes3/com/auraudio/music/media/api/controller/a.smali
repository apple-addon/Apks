.class public final synthetic Lcom/auraudio/music/media/api/controller/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/d;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/controller/FileController;

.field public final synthetic b:Lcom/auraudio/music/media/api/util/FileUploadHolder;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:LA7/e;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/controller/FileController;Lcom/auraudio/music/media/api/util/FileUploadHolder;Ljava/lang/String;LA7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/media/api/controller/a;->a:Lcom/auraudio/music/media/api/controller/FileController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/media/api/controller/a;->b:Lcom/auraudio/music/media/api/util/FileUploadHolder;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/media/api/controller/a;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/media/api/controller/a;->d:LA7/e;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final w(Lr7/I;Lr7/G;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/controller/a;->a:Lcom/auraudio/music/media/api/controller/FileController;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/media/api/controller/a;->b:Lcom/auraudio/music/media/api/util/FileUploadHolder;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/media/api/controller/a;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/auraudio/music/media/api/controller/a;->d:LA7/e;

    .line 8
    .line 9
    move-object v4, p1

    .line 10
    move-object v5, p2

    .line 11
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/media/api/controller/FileController;->b(Lcom/auraudio/music/media/api/controller/FileController;Lcom/auraudio/music/media/api/util/FileUploadHolder;Ljava/lang/String;LA7/e;Lr7/I;Lr7/G;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
