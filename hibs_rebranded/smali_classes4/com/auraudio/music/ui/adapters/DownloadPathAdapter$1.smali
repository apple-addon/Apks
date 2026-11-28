.class Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/sortlistview/a$h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->setdata(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SortStatusCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

.field final synthetic val$callback:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SortStatusCallback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SortStatusCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$1;->val$callback:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SortStatusCallback;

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
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 2
    .line 3
    iput-object p1, p2, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    .line 4
    .line 5
    iget-object p1, p2, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->filepathss:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 p2, 0x0

    .line 12
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-ge p2, v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 23
    .line 24
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 25
    .line 26
    invoke-virtual {v0, p2, p1}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 27
    .line 28
    .line 29
    add-int/lit8 p2, p2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    :goto_1
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-ge p1, p2, :cond_1

    .line 37
    .line 38
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 39
    .line 40
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->filepathss:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Ljava/io/File;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    add-int/lit8 p1, p1, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 59
    .line 60
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->access$000(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)Landroid/os/Handler;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    new-instance p2, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$1$1;

    .line 65
    .line 66
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$1$1;-><init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$1;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 70
    .line 71
    .line 72
    return-void
.end method
