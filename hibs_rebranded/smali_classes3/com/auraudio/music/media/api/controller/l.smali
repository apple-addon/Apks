.class public final synthetic Lcom/auraudio/music/media/api/controller/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/controller/LocalController;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LA7/e;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/controller/LocalController;Ljava/lang/String;LA7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/media/api/controller/l;->a:Lcom/auraudio/music/media/api/controller/LocalController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/media/api/controller/l;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/media/api/controller/l;->c:LA7/e;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/controller/l;->a:Lcom/auraudio/music/media/api/controller/LocalController;

    iget-object v1, p0, Lcom/auraudio/music/media/api/controller/l;->b:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/media/api/controller/l;->c:LA7/e;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/media/api/controller/LocalController;->e(Lcom/auraudio/music/media/api/controller/LocalController;Ljava/lang/String;LA7/e;)V

    return-void
.end method
