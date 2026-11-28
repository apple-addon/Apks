.class Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;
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

.field final synthetic val$exitAppDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;->val$exitAppDialog:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;->val$exitAppDialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;

    .line 7
    .line 8
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 9
    .line 10
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->myList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$100(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)LP6/s1;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 21
    .line 22
    new-instance v1, LP6/s1;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;->this$1:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;

    .line 25
    .line 26
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 27
    .line 28
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 29
    .line 30
    const v3, 0x7f140154

    .line 31
    .line 32
    .line 33
    invoke-direct {v1, v2, v3}, LP6/s1;-><init>(Landroid/content/Context;I)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1, v1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$102(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;LP6/s1;)LP6/s1;

    .line 37
    .line 38
    .line 39
    :cond_0
    new-instance p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2$1;

    .line 40
    .line 41
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2$1;-><init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 42
    .line 43
    .line 44
    const/4 v0, 0x0

    .line 45
    new-array v0, v0, [Ljava/lang/Void;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 48
    .line 49
    .line 50
    return-void
.end method
