.class Lcom/auraudio/music/ui/adapters/FileAdapter$9$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/SortCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/FileAdapter$9;->renameFileFinish()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/FileAdapter$9;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$2;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public UpdateDate(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$2;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$2;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$2;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$2;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 32
    .line 33
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$1900(Lcom/auraudio/music/ui/adapters/FileAdapter;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
