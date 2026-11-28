.class Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;

.field final synthetic val$audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

.field final synthetic val$exitAppDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;Lcom/auraudio/music/smartplayer/meta/AudioItem;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$4;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$4;->val$audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$4;->val$exitAppDialog:LP6/A;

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
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$4;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$4;->val$audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->myList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 10
    .line 11
    iget p1, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->val$mpos:I

    .line 12
    .line 13
    invoke-static {v1, v2, v0, p1}, Lcom/auraudio/music/tools/AudioOption;->deleteFile(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$4;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;

    .line 17
    .line 18
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$4;->val$exitAppDialog:LP6/A;

    .line 24
    .line 25
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 26
    .line 27
    .line 28
    return-void
.end method
