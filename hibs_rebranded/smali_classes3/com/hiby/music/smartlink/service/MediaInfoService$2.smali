.class Lcom/hiby/music/smartlink/service/MediaInfoService$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/service/MediaInfoService;->getCover(Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;Landroid/os/Handler;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$lisenter:Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;

.field final synthetic val$musicInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/service/MediaInfoService$2;->val$musicInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/hiby/music/smartlink/service/MediaInfoService$2;->val$lisenter:Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaInfoService;->access$100()LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hiby/music/smartlink/service/MediaInfoService$2;->val$musicInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/hiby/music/smartlink/service/MediaInfoService$2$1;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/service/MediaInfoService$2$1;-><init>(Lcom/hiby/music/smartlink/service/MediaInfoService$2;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 17
    .line 18
    .line 19
    return-void
.end method
