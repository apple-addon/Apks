.class Lcom/auraudio/music/ui/adapters/FileAdapter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/sortlistview/a$h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

.field final synthetic val$callback:Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/FileAdapter;Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1;->val$callback:Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public sortFileList(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$000(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    new-instance v0, Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1, p3}, Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter$1;Ljava/util/List;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method
