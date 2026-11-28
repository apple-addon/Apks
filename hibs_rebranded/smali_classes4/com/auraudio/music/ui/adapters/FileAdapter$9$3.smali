.class Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/SortCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/FileAdapter$9;->pasterFileFinish(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

.field final synthetic val$isCut:Z

.field final synthetic val$list_selection:Ljava/util/List;

.field final synthetic val$pasterDirPath:Ljava/lang/String;

.field final synthetic val$successList:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/FileAdapter$9;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->val$list_selection:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->val$successList:Ljava/util/List;

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->val$isCut:Z

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->val$pasterDirPath:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 9
    .line 10
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->val$list_selection:Ljava/util/List;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->val$successList:Ljava/util/List;

    .line 15
    .line 16
    iget v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_PASTER:I

    .line 17
    .line 18
    iget-boolean v4, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->val$isCut:Z

    .line 19
    .line 20
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->val$pasterDirPath:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkUpdatePlaylist(Ljava/util/List;Ljava/util/List;IZLjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 26
    .line 27
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$2000(Lcom/auraudio/music/ui/adapters/FileAdapter;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 37
    .line 38
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 39
    .line 40
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 46
    .line 47
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 48
    .line 49
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 50
    .line 51
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$3;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 55
    .line 56
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->cancelSelect()V

    .line 59
    .line 60
    .line 61
    return-void
.end method
