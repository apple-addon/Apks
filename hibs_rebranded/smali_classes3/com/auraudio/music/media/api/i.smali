.class public final synthetic Lcom/auraudio/music/media/api/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA7/v;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/media/api/i;->a:Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;

    return-void
.end method


# virtual methods
.method public final a(LA7/c;LA7/e;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/i;->a:Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/media/api/MediaServer;->d(Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;LA7/c;LA7/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
