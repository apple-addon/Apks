.class public final synthetic Lcom/auraudio/music/media/api/controller/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/controller/UserController;

.field public final synthetic b:LA7/e;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/controller/UserController;LA7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/media/api/controller/C;->a:Lcom/auraudio/music/media/api/controller/UserController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/media/api/controller/C;->b:LA7/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/controller/C;->a:Lcom/auraudio/music/media/api/controller/UserController;

    iget-object v1, p0, Lcom/auraudio/music/media/api/controller/C;->b:LA7/e;

    invoke-static {v0, v1}, Lcom/auraudio/music/media/api/controller/UserController;->a(Lcom/auraudio/music/media/api/controller/UserController;LA7/e;)V

    return-void
.end method
