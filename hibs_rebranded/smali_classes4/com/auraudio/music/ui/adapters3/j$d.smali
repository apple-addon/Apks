.class public Lcom/auraudio/music/ui/adapters3/j$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters3/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:LH4/u;

.field public c:Lcom/auraudio/music/smartplayer/model/ItemModel;

.field public d:Z

.field public final synthetic e:Lcom/auraudio/music/ui/adapters3/j;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters3/j;Ljava/lang/String;LH4/u;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/j$d;->e:Lcom/auraudio/music/ui/adapters3/j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters3/j$d;->a:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters3/j$d;->b:LH4/u;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/ui/adapters3/j$d;->c:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/adapters3/j$d;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters3/j$d;->b()V

    return-void
.end method


# virtual methods
.method public final synthetic b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/j$d;->b:LH4/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/auraudio/music/ui/adapters3/j$d;->d:Z

    .line 6
    .line 7
    iget-object v0, v0, LH4/u;->l:Landroid/widget/ImageView;

    .line 8
    .line 9
    invoke-static {v1, v0}, LH4/u;->initMmqShow(ZLandroid/widget/ImageView;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public run()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/j$d;->c:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 12
    .line 13
    iget-boolean v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isDir:Z

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters3/j$d;->a:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/MmqStateTools;->isMmqForNativeMeta(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters3/j$d;->d:Z

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/j$d;->c:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 31
    .line 32
    iget-boolean v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mIsMmq:Z

    .line 33
    .line 34
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters3/j$d;->d:Z

    .line 35
    .line 36
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/j$d;->e:Lcom/auraudio/music/ui/adapters3/j;

    .line 37
    .line 38
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters3/j;->e:Landroid/os/Handler;

    .line 39
    .line 40
    new-instance v1, Lcom/auraudio/music/ui/adapters3/k;

    .line 41
    .line 42
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/adapters3/k;-><init>(Lcom/auraudio/music/ui/adapters3/j$d;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 46
    .line 47
    .line 48
    return-void
.end method
