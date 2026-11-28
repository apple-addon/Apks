.class Lcom/auraudio/music/tools/AudioOption$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioOption$ToDoAdd;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOption;->showPlaylistContentDialogForAudioInfo(Landroid/content/Context;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$mContext:Landroid/content/Context;

.field final synthetic val$mSelectedItem:Ljava/util/List;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOption$5;->val$mContext:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOption$5;->val$mSelectedItem:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public toDoAdd(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$5;->val$mContext:Landroid/content/Context;

    .line 4
    .line 5
    iget-object p2, p0, Lcom/auraudio/music/tools/AudioOption$5;->val$mSelectedItem:Ljava/util/List;

    .line 6
    .line 7
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/AudioOption;->access$1000(Landroid/content/Context;Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    add-int/lit8 p1, p1, -0x1

    .line 12
    .line 13
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 18
    .line 19
    iget-object p2, p0, Lcom/auraudio/music/tools/AudioOption$5;->val$mContext:Landroid/content/Context;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOption$5;->val$mSelectedItem:Ljava/util/List;

    .line 22
    .line 23
    invoke-static {p2, p1, v0}, Lcom/auraudio/music/tools/AudioOption;->access$1100(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/AudioOption;->getInstance()Lcom/auraudio/music/tools/AudioOption;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AudioOption;->notifyUpdateView()V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$5;->val$mContext:Landroid/content/Context;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOption;->access$200(Landroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void
.end method
