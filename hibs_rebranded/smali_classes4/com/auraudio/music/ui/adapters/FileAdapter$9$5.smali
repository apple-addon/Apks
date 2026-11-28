.class Lcom/auraudio/music/ui/adapters/FileAdapter$9$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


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


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/FileAdapter$9;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$5;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$5;->val$lists:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$5;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$9$5;->val$lists:Ljava/util/List;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->deleteCache(Lcom/auraudio/music/smartplayer/meta/AudioItem;ILjava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
