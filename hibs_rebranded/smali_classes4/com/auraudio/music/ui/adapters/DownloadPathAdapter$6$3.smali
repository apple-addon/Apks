.class Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/SortCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;->createFolderFinish()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6$3;->this$1:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;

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
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6$3;->this$1:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->setdata(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
