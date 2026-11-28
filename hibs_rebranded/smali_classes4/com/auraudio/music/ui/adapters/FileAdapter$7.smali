.class Lcom/auraudio/music/ui/adapters/FileAdapter$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioOption$OnResultByDeleteDb;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/FileAdapter;->deleteFile(Lcom/auraudio/music/smartplayer/meta/AudioItem;ILjava/io/File;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

.field final synthetic val$audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

.field final synthetic val$file:Ljava/io/File;

.field final synthetic val$mpos:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/AudioItem;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$7;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$7;->val$file:Ljava/io/File;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$7;->val$audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 6
    .line 7
    iput p4, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$7;->val$mpos:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onResult()V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$7;->val$file:Ljava/io/File;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$7;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$7;->val$audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 18
    .line 19
    iget v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$7;->val$mpos:I

    .line 20
    .line 21
    invoke-virtual {v1, v2, v3, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->deleteCache(Lcom/auraudio/music/smartplayer/meta/AudioItem;ILjava/util/List;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
