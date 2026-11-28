.class Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;

.field final synthetic val$position:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$1;->this$1:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$1;->val$position:I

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
    .locals 3

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$1;->this$1:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 6
    .line 7
    const-class v1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$1;->this$1:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;

    .line 18
    .line 19
    iget-object v1, v1, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$900(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget v2, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$1;->val$position:I

    .line 26
    .line 27
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;->getId()J

    .line 34
    .line 35
    .line 36
    move-result-wide v1

    .line 37
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, ""

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-string v1, "contentid"

    .line 50
    .line 51
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$1;->this$1:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;

    .line 55
    .line 56
    iget-object v0, v0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method
