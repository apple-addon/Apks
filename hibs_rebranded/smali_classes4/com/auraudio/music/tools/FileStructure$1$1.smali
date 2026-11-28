.class Lcom/auraudio/music/tools/FileStructure$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/FileStructure$1;->onPostExecute(Ljava/lang/Void;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/tools/FileStructure$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileStructure$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileStructure$1$1;->this$1:Lcom/auraudio/music/tools/FileStructure$1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/tools/FileStructure$1$1;->this$1:Lcom/auraudio/music/tools/FileStructure$1;

    .line 7
    .line 8
    iget-object v1, v1, Lcom/auraudio/music/tools/FileStructure$1;->this$0:Lcom/auraudio/music/tools/FileStructure;

    .line 9
    .line 10
    invoke-static {v1}, Lcom/auraudio/music/tools/FileStructure;->access$000(Lcom/auraudio/music/tools/FileStructure;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/auraudio/music/tools/FileStructure$1$1;->this$1:Lcom/auraudio/music/tools/FileStructure$1;

    .line 19
    .line 20
    iget-object v1, v1, Lcom/auraudio/music/tools/FileStructure$1;->this$0:Lcom/auraudio/music/tools/FileStructure;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Lcom/auraudio/music/tools/FileStructure;->writeData(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
