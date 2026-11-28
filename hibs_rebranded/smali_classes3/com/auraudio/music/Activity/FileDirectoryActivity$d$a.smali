.class public Lcom/auraudio/music/Activity/FileDirectoryActivity$d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/SortCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/FileDirectoryActivity$d;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/FileDirectoryActivity$d;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/FileDirectoryActivity$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$d$a;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity$d;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$d$a;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity$d;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/FileDirectoryActivity$d;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->u3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/ui/adapters/FileFilterAdapter;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/FileFilterAdapter;->setdata(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
