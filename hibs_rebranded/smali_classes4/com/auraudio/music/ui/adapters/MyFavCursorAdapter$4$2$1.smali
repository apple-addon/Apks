.class Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2$1;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;->onClick(Landroid/view/View;)V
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
.field final synthetic this$2:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;

.field final synthetic val$pl:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2$1;->this$2:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2$1;->val$pl:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2$1;->doInBackground([Ljava/lang/Void;)Ljava/lang/Void;

    move-result-object p1

    return-object p1
.end method

.method public varargs doInBackground([Ljava/lang/Void;)Ljava/lang/Void;
    .locals 1

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2$1;->val$pl:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2$1;->this$2:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;

    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;

    iget v0, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->val$mpos:I

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2$1;->onPostExecute(Ljava/lang/Void;)V

    return-void
.end method

.method public onPostExecute(Ljava/lang/Void;)V
    .locals 1

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2$1;->this$2:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;

    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;

    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 3
    new-instance p1, Landroid/content/Intent;

    const-string v0, "update.songframent"

    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2$1;->this$2:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;

    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;

    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    move-result-object v0

    invoke-virtual {v0, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2$1;->this$2:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;

    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;

    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$100(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)LP6/s1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method

.method public onPreExecute()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2$1;->this$2:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$100(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)LP6/s1;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 12
    .line 13
    .line 14
    invoke-super {p0}, Landroid/os/AsyncTask;->onPreExecute()V

    .line 15
    .line 16
    .line 17
    return-void
.end method
