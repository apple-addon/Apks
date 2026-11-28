.class Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1$1;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1$1;->doInBackground([Ljava/lang/Void;)Ljava/lang/Void;

    move-result-object p1

    return-object p1
.end method

.method public varargs doInBackground([Ljava/lang/Void;)Ljava/lang/Void;
    .locals 2

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;

    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$000(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    const/4 p1, 0x0

    .line 3
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;

    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$000(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge p1, v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;

    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    iget-object v1, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->myList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$000(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    sub-int/2addr v0, p1

    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1$1;->onPostExecute(Ljava/lang/Void;)V

    return-void
.end method

.method public onPostExecute(Ljava/lang/Void;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;

    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$100(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)LP6/s1;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;

    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;

    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->cancelSelect()V

    .line 5
    invoke-super {p0, p1}, Landroid/os/AsyncTask;->onPostExecute(Ljava/lang/Object;)V

    return-void
.end method

.method public onPreExecute()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$100(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)LP6/s1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 10
    .line 11
    .line 12
    invoke-super {p0}, Landroid/os/AsyncTask;->onPreExecute()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
