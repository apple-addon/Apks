.class Lcom/auraudio/music/tools/AudioOption$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOption;->showPlaylistContentDialog(Ljava/util/List;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$audioInfo:Ljava/util/List;

.field final synthetic val$list_AllPlaylist:Ljava/util/List;

.field final synthetic val$mContext:Landroid/content/Context;


# direct methods
.method public constructor <init>(Ljava/util/List;Landroid/content/Context;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOption$4;->val$audioInfo:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOption$4;->val$mContext:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOption$4;->val$list_AllPlaylist:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$4;->val$audioInfo:Ljava/util/List;

    .line 4
    .line 5
    iget-object p2, p0, Lcom/auraudio/music/tools/AudioOption$4;->val$mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/AudioOption;->access$800(Ljava/util/List;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$4;->val$list_AllPlaylist:Ljava/util/List;

    .line 12
    .line 13
    add-int/lit8 p3, p3, -0x1

    .line 14
    .line 15
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 20
    .line 21
    iget-object p2, p0, Lcom/auraudio/music/tools/AudioOption$4;->val$mContext:Landroid/content/Context;

    .line 22
    .line 23
    iget-object p3, p0, Lcom/auraudio/music/tools/AudioOption$4;->val$audioInfo:Ljava/util/List;

    .line 24
    .line 25
    invoke-static {p2, p3, p1}, Lcom/auraudio/music/tools/AudioOption;->access$900(Landroid/content/Context;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/tools/AudioOption;->getInstance()Lcom/auraudio/music/tools/AudioOption;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AudioOption;->notifyUpdateView()V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance p2, LH4/D;

    .line 40
    .line 41
    sget-object p3, LH4/D;->e:Ljava/lang/String;

    .line 42
    .line 43
    const/4 p4, 0x3

    .line 44
    invoke-direct {p2, p3, p4}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$4;->val$mContext:Landroid/content/Context;

    .line 51
    .line 52
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOption;->access$200(Landroid/content/Context;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    return-void
.end method
