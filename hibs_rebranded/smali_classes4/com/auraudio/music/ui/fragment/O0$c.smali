.class public Lcom/auraudio/music/ui/fragment/O0$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/SortCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/O0;->i2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/O0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$c;->a:Lcom/auraudio/music/ui/fragment/O0;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0$c;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/O0;->s1(Lcom/auraudio/music/ui/fragment/O0;)Landroid/widget/ProgressBar;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x4

    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0$c;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 12
    .line 13
    iput-object p1, v0, Lcom/auraudio/music/ui/fragment/O0;->j:Ljava/util/List;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/O0;->t1(Lcom/auraudio/music/ui/fragment/O0;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x0

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$c;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 23
    .line 24
    iget-object v1, p1, Lcom/auraudio/music/ui/fragment/O0;->d:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 25
    .line 26
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/O0;->j:Ljava/util/List;

    .line 27
    .line 28
    invoke-virtual {v1, p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->setdata(Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    sput-boolean v0, Lcom/auraudio/music/ui/fragment/O0;->H:Z

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$c;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 35
    .line 36
    iget-object v1, p1, Lcom/auraudio/music/ui/fragment/O0;->d:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->t1(Lcom/auraudio/music/ui/fragment/O0;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v1, p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->setdata(Ljava/util/List;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$c;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->U1(Lcom/auraudio/music/ui/fragment/O0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {p1, v1}, Lcom/auraudio/music/ui/fragment/O0;->T1(Lcom/auraudio/music/ui/fragment/O0;Lcom/auraudio/music/tools/FileExplorer;)Lcom/auraudio/music/tools/FileExplorer;

    .line 52
    .line 53
    .line 54
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$c;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 55
    .line 56
    iget-object v1, p1, Lcom/auraudio/music/ui/fragment/O0;->j:Ljava/util/List;

    .line 57
    .line 58
    invoke-static {p1, v1}, Lcom/auraudio/music/ui/fragment/O0;->w1(Lcom/auraudio/music/ui/fragment/O0;Ljava/util/List;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$c;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->S1(Lcom/auraudio/music/ui/fragment/O0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-static {p1, v1}, Lcom/auraudio/music/ui/fragment/O0;->V1(Lcom/auraudio/music/ui/fragment/O0;Lcom/auraudio/music/tools/FileExplorer;)Lcom/auraudio/music/tools/FileExplorer;

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$c;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 71
    .line 72
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/O0;->b:Landroid/widget/ListView;

    .line 73
    .line 74
    invoke-virtual {p1, v0, v0}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 75
    .line 76
    .line 77
    return-void
.end method
