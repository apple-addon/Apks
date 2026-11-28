.class public final synthetic Lcom/auraudio/music/media/api/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA7/v;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/MediaServer;

.field public final synthetic b:Ljava/io/File;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/MediaServer;Ljava/io/File;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/media/api/k;->a:Lcom/auraudio/music/media/api/MediaServer;

    iput-object p2, p0, Lcom/auraudio/music/media/api/k;->b:Ljava/io/File;

    iput-boolean p3, p0, Lcom/auraudio/music/media/api/k;->c:Z

    return-void
.end method


# virtual methods
.method public final a(LA7/c;LA7/e;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/k;->a:Lcom/auraudio/music/media/api/MediaServer;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/media/api/k;->b:Ljava/io/File;

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/auraudio/music/media/api/k;->c:Z

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1, p2}, Lcom/auraudio/music/media/api/MediaServer;->a(Lcom/auraudio/music/media/api/MediaServer;Ljava/io/File;ZLA7/c;LA7/e;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
