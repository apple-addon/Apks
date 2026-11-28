.class Lcom/auraudio/music/ui/adapters/FileAdapter$9$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/SortCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/FileAdapter$9;->deletedFinish(Ljava/util/List;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

.field final synthetic val$lists:Ljava/util/List;

.field final synthetic val$successList:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/FileAdapter$9;Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$6;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$6;->val$lists:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$6;->val$successList:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public UpdateDate(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$6;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$1800(Lcom/auraudio/music/ui/adapters/FileAdapter;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$6;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$6;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 20
    .line 21
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 22
    .line 23
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$6;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 32
    .line 33
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$6;->val$lists:Ljava/util/List;

    .line 36
    .line 37
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$6;->val$successList:Ljava/util/List;

    .line 38
    .line 39
    iget v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_DELETE:I

    .line 40
    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v5, 0x0

    .line 43
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkUpdatePlaylist(Ljava/util/List;Ljava/util/List;IZLjava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string p1, "FileAdapter"

    .line 47
    .line 48
    const-string v0, "\u5220\u9664\u7ed3\u675f\uff0c\u6e05\u9664\u9009\u62e9\u6570\u636e  cancelSelect();"

    .line 49
    .line 50
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$6;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 54
    .line 55
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->cancelSelect()V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$6;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 61
    .line 62
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 63
    .line 64
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 65
    .line 66
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 67
    .line 68
    .line 69
    return-void
.end method
