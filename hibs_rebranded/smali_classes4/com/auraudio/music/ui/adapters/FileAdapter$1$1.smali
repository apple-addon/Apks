.class Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/FileAdapter$1;->sortFileList(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$1;

.field final synthetic val$audioFiles:Ljava/util/List;

.field final synthetic val$fileList:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/FileAdapter$1;Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$1;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;->val$fileList:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;->val$audioFiles:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$1;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;->val$fileList:Ljava/util/List;

    .line 6
    .line 7
    iput-object v1, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filepathss:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$1;

    .line 17
    .line 18
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/FileAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 19
    .line 20
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-ge v1, v2, :cond_0

    .line 27
    .line 28
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$1;

    .line 29
    .line 30
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/FileAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 31
    .line 32
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/FileAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 33
    .line 34
    invoke-virtual {v2, v1, v0}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;->val$audioFiles:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-ge v0, v1, :cond_1

    .line 47
    .line 48
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$1;

    .line 49
    .line 50
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 51
    .line 52
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter;->filepathss:Ljava/util/List;

    .line 53
    .line 54
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;->val$audioFiles:Ljava/util/List;

    .line 55
    .line 56
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Ljava/io/File;

    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    add-int/lit8 v0, v0, 0x1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$1;

    .line 73
    .line 74
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 75
    .line 76
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$1$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$1;

    .line 80
    .line 81
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter$1;->val$callback:Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;

    .line 82
    .line 83
    if-eqz v0, :cond_2

    .line 84
    .line 85
    invoke-interface {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;->onResponse()V

    .line 86
    .line 87
    .line 88
    :cond_2
    return-void
.end method
