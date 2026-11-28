.class Lcom/auraudio/music/tools/AudioOption$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioOption$ToDoAdd;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOption;->showPlaylistContentDialog(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Landroid/database/Cursor;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$cursor:Landroid/database/Cursor;

.field final synthetic val$mContext:Landroid/content/Context;

.field final synthetic val$selectedItem_AudioItem:Ljava/util/List;

.field final synthetic val$selectedItem_Integer:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/util/List;Landroid/content/Context;Ljava/util/List;Landroid/database/Cursor;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$selectedItem_AudioItem:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$mContext:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$selectedItem_Integer:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$cursor:Landroid/database/Cursor;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public toDoAdd(ILjava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$selectedItem_AudioItem:Ljava/util/List;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$mContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/AudioOption;->access$500(Landroid/content/Context;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$mContext:Landroid/content/Context;

    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$selectedItem_Integer:Ljava/util/List;

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$cursor:Landroid/database/Cursor;

    .line 18
    .line 19
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/AudioOption;->access$600(Landroid/content/Context;Ljava/util/List;Landroid/database/Cursor;)V

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    add-int/lit8 p1, p1, -0x1

    .line 24
    .line 25
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 30
    .line 31
    iget-object p2, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$selectedItem_AudioItem:Ljava/util/List;

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    if-eqz p2, :cond_2

    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$mContext:Landroid/content/Context;

    .line 37
    .line 38
    invoke-static {v1, p1, p2, v0, v0}, Lcom/auraudio/music/tools/AudioOption;->access$700(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/util/List;Landroid/database/Cursor;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$mContext:Landroid/content/Context;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$selectedItem_Integer:Ljava/util/List;

    .line 45
    .line 46
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$cursor:Landroid/database/Cursor;

    .line 47
    .line 48
    invoke-static {p2, p1, v0, v1, v2}, Lcom/auraudio/music/tools/AudioOption;->access$700(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/util/List;Landroid/database/Cursor;)V

    .line 49
    .line 50
    .line 51
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/AudioOption;->getInstance()Lcom/auraudio/music/tools/AudioOption;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AudioOption;->notifyUpdateView()V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$3;->val$mContext:Landroid/content/Context;

    .line 59
    .line 60
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOption;->access$200(Landroid/content/Context;)V

    .line 61
    .line 62
    .line 63
    :goto_1
    return-void
.end method
