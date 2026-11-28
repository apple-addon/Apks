.class public Lcom/auraudio/music/service/HiByMusicService$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/service/HiByMusicService;->f0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/util/List<",
        "Landroid/media/session/MediaSession$QueueItem;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/service/HiByMusicService;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/service/HiByMusicService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$e;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/media/session/MediaSession$QueueItem;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LR4/i;->B(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService$e;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 13
    .line 14
    const v1, 0x7f130632

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1, v0}, LR4/i;->C(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/service/HiByMusicService$e;->a(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
