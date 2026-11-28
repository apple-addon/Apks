.class public Lcom/auraudio/music/ui/fragment/O0$g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/SortCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/O0$g;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/O0$g;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/O0$g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$g$a;->a:Lcom/auraudio/music/ui/fragment/O0$g;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0$g$a;->a:Lcom/auraudio/music/ui/fragment/O0$g;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/O0;->s1(Lcom/auraudio/music/ui/fragment/O0;)Landroid/widget/ProgressBar;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x4

    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0$g$a;->a:Lcom/auraudio/music/ui/fragment/O0$g;

    .line 14
    .line 15
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 16
    .line 17
    iput-object p1, v0, Lcom/auraudio/music/ui/fragment/O0;->j:Ljava/util/List;

    .line 18
    .line 19
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/O0;->d:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->setdata(Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0$g$a;->a:Lcom/auraudio/music/ui/fragment/O0$g;

    .line 25
    .line 26
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 27
    .line 28
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/O0;->b:Landroid/widget/ListView;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-virtual {v0, v1, v1}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0$g$a;->a:Lcom/auraudio/music/ui/fragment/O0$g;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 37
    .line 38
    invoke-static {v0, p1}, Lcom/auraudio/music/ui/fragment/O0;->w1(Lcom/auraudio/music/ui/fragment/O0;Ljava/util/List;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$g$a;->a:Lcom/auraudio/music/ui/fragment/O0$g;

    .line 42
    .line 43
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->S1(Lcom/auraudio/music/ui/fragment/O0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/O0;->V1(Lcom/auraudio/music/ui/fragment/O0;Lcom/auraudio/music/tools/FileExplorer;)Lcom/auraudio/music/tools/FileExplorer;

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$g$a;->a:Lcom/auraudio/music/ui/fragment/O0$g;

    .line 53
    .line 54
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 55
    .line 56
    invoke-static {p1, v1}, Lcom/auraudio/music/ui/fragment/O0;->u1(Lcom/auraudio/music/ui/fragment/O0;Z)V

    .line 57
    .line 58
    .line 59
    return-void
.end method
