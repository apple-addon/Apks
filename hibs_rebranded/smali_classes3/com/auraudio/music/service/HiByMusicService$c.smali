.class public Lcom/auraudio/music/service/HiByMusicService$c;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/service/HiByMusicService;->d0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/bumptech/glide/request/target/j<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public final synthetic b:LR4/g$b;

.field public final synthetic c:Lcom/auraudio/music/service/HiByMusicService;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/service/HiByMusicService;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LR4/g$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$c;->c:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/service/HiByMusicService$c;->a:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/service/HiByMusicService$c;->b:LR4/g$b;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/j;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/bumptech/glide/request/target/b;->onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$c;->c:Lcom/auraudio/music/service/HiByMusicService;

    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService$c;->a:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService$c;->b:LR4/g$b;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {p1, v1, p2, v0}, Lcom/auraudio/music/service/HiByMusicService;->s(Lcom/auraudio/music/service/HiByMusicService;Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LR4/g$b;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "Li3/c<",
            "-",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService$c;->c:Lcom/auraudio/music/service/HiByMusicService;

    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService$c;->a:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService$c;->b:LR4/g$b;

    invoke-static {p2, p1, v0, v1}, Lcom/auraudio/music/service/HiByMusicService;->s(Lcom/auraudio/music/service/HiByMusicService;Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LR4/g$b;)V

    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/service/HiByMusicService$c;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
