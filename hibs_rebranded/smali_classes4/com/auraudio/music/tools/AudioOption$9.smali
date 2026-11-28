.class Lcom/auraudio/music/tools/AudioOption$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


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
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOption$9;->val$add:Lcom/auraudio/music/tools/AudioOption$ToDoAdd;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOption$9;->val$playlists2:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOption$9;->val$mDialog:LP6/A;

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
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$9;->val$add:Lcom/auraudio/music/tools/AudioOption$ToDoAdd;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    add-int/lit8 p3, p3, 0x1

    .line 6
    .line 7
    iget-object p2, p0, Lcom/auraudio/music/tools/AudioOption$9;->val$playlists2:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {p1, p3, p2}, Lcom/auraudio/music/tools/AudioOption$ToDoAdd;->toDoAdd(ILjava/util/List;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$9;->val$mDialog:LP6/A;

    .line 13
    .line 14
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 15
    .line 16
    .line 17
    return-void
.end method
