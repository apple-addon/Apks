.class Lcom/auraudio/music/tools/AudioOption$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOption;->showPlaylist(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOption$ToDoAdd;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$add:Lcom/auraudio/music/tools/AudioOption$ToDoAdd;

.field final synthetic val$mDialog:LP6/A;

.field final synthetic val$playlists2:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOption$ToDoAdd;Ljava/util/List;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOption$8;->val$add:Lcom/auraudio/music/tools/AudioOption$ToDoAdd;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOption$8;->val$playlists2:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOption$8;->val$mDialog:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$8;->val$add:Lcom/auraudio/music/tools/AudioOption$ToDoAdd;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOption$8;->val$playlists2:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p1, v0, v1}, Lcom/auraudio/music/tools/AudioOption$ToDoAdd;->toDoAdd(ILjava/util/List;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$8;->val$mDialog:LP6/A;

    .line 12
    .line 13
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 14
    .line 15
    .line 16
    return-void
.end method
