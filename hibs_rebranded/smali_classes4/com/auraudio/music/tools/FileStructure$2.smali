.class Lcom/auraudio/music/tools/FileStructure$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/FileStructure$FinishScan;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/FileStructure;->remaneDirForFolder(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/FileStructure;

.field final synthetic val$newPath:Ljava/lang/String;

.field final synthetic val$odlPath:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileStructure;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileStructure$2;->this$0:Lcom/auraudio/music/tools/FileStructure;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/FileStructure$2;->val$odlPath:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/FileStructure$2;->val$newPath:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public finishScan(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileStructure$2;->val$odlPath:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/FileStructure$2;->val$newPath:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/FileStructure$2;->this$0:Lcom/auraudio/music/tools/FileStructure;

    .line 17
    .line 18
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/tools/FileStructure$2;->val$odlPath:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/tools/FileStructure;->access$200(Lcom/auraudio/music/tools/FileStructure;Ljava/util/List;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, v0, Lcom/auraudio/music/tools/FileStructure;->getfoldernuber:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public startScan()V
    .locals 0

    return-void
.end method
