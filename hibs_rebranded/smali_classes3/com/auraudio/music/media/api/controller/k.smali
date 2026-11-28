.class public final synthetic Lcom/auraudio/music/media/api/controller/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/controller/LocalController;

.field public final synthetic b:J

.field public final synthetic c:LA7/e;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/controller/LocalController;JLA7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/media/api/controller/k;->a:Lcom/auraudio/music/media/api/controller/LocalController;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/auraudio/music/media/api/controller/k;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lcom/auraudio/music/media/api/controller/k;->c:LA7/e;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/controller/k;->a:Lcom/auraudio/music/media/api/controller/LocalController;

    iget-wide v1, p0, Lcom/auraudio/music/media/api/controller/k;->b:J

    iget-object v3, p0, Lcom/auraudio/music/media/api/controller/k;->c:LA7/e;

    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/media/api/controller/LocalController;->g(Lcom/auraudio/music/media/api/controller/LocalController;JLA7/e;)V

    return-void
.end method
