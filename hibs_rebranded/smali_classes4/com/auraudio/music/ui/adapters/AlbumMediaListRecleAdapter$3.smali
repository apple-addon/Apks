.class Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->initCurrentPlayItem(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field D:Loa/c;

.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

.field final synthetic val$nameTextView:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Landroid/widget/TextView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$3;->val$nameTextView:Landroid/widget/TextView;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$3;->D:Loa/c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$3;->D:Loa/c;

    .line 10
    .line 11
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$3;->D:Loa/c;

    .line 2
    .line 3
    invoke-interface {p1}, Loa/c;->isDisposed()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$3;->D:Loa/c;

    .line 10
    .line 11
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onNext(Ljava/lang/Boolean;)V
    .locals 3

    .line 2
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object p1

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 4
    sget-object p1, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    goto :goto_0

    .line 5
    :cond_0
    sget-object p1, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 6
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->access$000(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;)Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$3;->val$nameTextView:Landroid/widget/TextView;

    const/4 v2, 0x1

    invoke-static {v0, v1, p1, v2}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;Z)V

    goto :goto_1

    .line 7
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$3;->val$nameTextView:Landroid/widget/TextView;

    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    :goto_1
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$3;->onNext(Ljava/lang/Boolean;)V

    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$3;->D:Loa/c;

    .line 2
    .line 3
    return-void
.end method
