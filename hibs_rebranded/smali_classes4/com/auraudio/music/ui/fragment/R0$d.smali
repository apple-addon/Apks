.class public Lcom/auraudio/music/ui/fragment/R0$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/SortCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/R0;->A2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/R0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/R0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$d;->a:Lcom/auraudio/music/ui/fragment/R0;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0$d;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/R0;->g2(Lcom/auraudio/music/ui/fragment/R0;)Landroid/widget/ProgressBar;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0$d;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 12
    .line 13
    iput-object p1, v0, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/R0;->h2(Lcom/auraudio/music/ui/fragment/R0;)Ljava/util/List;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$d;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 23
    .line 24
    iget-object v1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 25
    .line 26
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 27
    .line 28
    invoke-virtual {v1, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    sput-boolean v0, Lcom/auraudio/music/ui/fragment/N0;->C1:Z

    .line 33
    .line 34
    sput-boolean v0, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$d;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 37
    .line 38
    iget-object v1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->h2(Lcom/auraudio/music/ui/fragment/R0;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v1, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/util/List;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$d;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 48
    .line 49
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->l2(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {p1, v1}, Lcom/auraudio/music/ui/fragment/R0;->k2(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/tools/FileExplorer;)Lcom/auraudio/music/tools/FileExplorer;

    .line 54
    .line 55
    .line 56
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$d;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 57
    .line 58
    iget-object v1, p1, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 59
    .line 60
    invoke-static {p1, v1}, Lcom/auraudio/music/ui/fragment/R0;->i2(Lcom/auraudio/music/ui/fragment/R0;Ljava/util/List;)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$d;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 64
    .line 65
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->j2(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-static {p1, v1}, Lcom/auraudio/music/ui/fragment/R0;->m2(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/tools/FileExplorer;)Lcom/auraudio/music/tools/FileExplorer;

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$d;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 73
    .line 74
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->n2(Lcom/auraudio/music/ui/fragment/R0;)Landroid/app/Activity;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {p1}, Lcom/auraudio/music/tools/FileTools;->getRecorderFileLocation(Landroid/content/Context;)LH4/p;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_1

    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0$d;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 85
    .line 86
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 87
    .line 88
    iget v1, p1, LH4/p;->a:I

    .line 89
    .line 90
    iget p1, p1, LH4/p;->b:I

    .line 91
    .line 92
    invoke-virtual {v0, v1, p1}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$d;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 97
    .line 98
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 99
    .line 100
    invoke-virtual {p1, v0, v0}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 101
    .line 102
    .line 103
    :goto_1
    return-void
.end method
