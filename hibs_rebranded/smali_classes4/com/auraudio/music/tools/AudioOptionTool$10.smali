.class Lcom/auraudio/music/tools/AudioOptionTool$10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool;->initContentUI(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$add:Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;

.field final synthetic val$dialog:LP6/A;

.field final synthetic val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;Lcom/auraudio/music/smartplayer/medialist/MediaList;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$10;->val$add:Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$10;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOptionTool$10;->val$dialog:LP6/A;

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
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$10;->val$add:Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$10;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->access$900(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$10;->val$add:Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;

    .line 12
    .line 13
    invoke-interface {p2, p3, p1}, Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;->toDoAdd(ILjava/util/List;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$10;->val$dialog:LP6/A;

    .line 17
    .line 18
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->access$602(LP6/A;)LP6/A;

    .line 23
    .line 24
    .line 25
    return-void
.end method
