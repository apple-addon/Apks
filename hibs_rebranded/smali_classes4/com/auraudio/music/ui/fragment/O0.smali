.class public Lcom/auraudio/music/ui/fragment/O0;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/O0$j;,
        Lcom/auraudio/music/ui/fragment/O0$h;,
        Lcom/auraudio/music/ui/fragment/O0$g;,
        Lcom/auraudio/music/ui/fragment/O0$k;,
        Lcom/auraudio/music/ui/fragment/O0$i;
    }
.end annotation


# static fields
.field public static D:I = 0x0

.field public static E:I = 0x0

.field public static H:Z = true

.field public static final I:[Ljava/lang/String;

.field public static K:Ljava/lang/String; = "/"

.field public static L:Ljava/lang/String;


# instance fields
.field public C:Lcom/auraudio/music/ui/fragment/O0$k;

.field public a:Landroid/view/View;

.field public b:Landroid/widget/ListView;

.field public c:Landroid/widget/ProgressBar;

.field public d:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

.field public e:Landroid/view/View;

.field public f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public h:Lcom/auraudio/music/tools/FileExplorer;

.field public i:Lcom/auraudio/music/tools/FileExplorer;

.field public j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public k:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/fragment/O0$i;",
            ">;"
        }
    .end annotation
.end field

.field public l:Landroid/widget/RelativeLayout;

.field public m:Landroid/widget/TextView;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/ImageView;

.field public p:J

.field public q:J

.field public r:F

.field public s:F

.field public t:F

.field public u:F

.field public v:Z

.field public final w:Z

.field public x:Ljava/io/FilenameFilter;

.field public y:Landroid/app/Activity;

.field public z:Lcom/auraudio/music/ui/fragment/O0$j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/String;

    .line 3
    .line 4
    sput-object v0, Lcom/auraudio/music/ui/fragment/O0;->I:[Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->f:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/tools/FileExplorer;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/auraudio/music/tools/FileExplorer;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->k:Ljava/util/HashMap;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/O0;->v:Z

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/O0;->w:Z

    .line 30
    .line 31
    new-instance v0, Lcom/auraudio/music/ui/fragment/O0$a;

    .line 32
    .line 33
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/O0$a;-><init>(Lcom/auraudio/music/ui/fragment/O0;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->x:Ljava/io/FilenameFilter;

    .line 37
    .line 38
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/O0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/O0;->r:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/O0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/O0;->s:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment/O0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/O0;->s:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment/O0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/fragment/O0;->v:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic F1(Lcom/auraudio/music/ui/fragment/O0;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/O0;->v:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic G1(Lcom/auraudio/music/ui/fragment/O0;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/O0;->b2()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic H1(Lcom/auraudio/music/ui/fragment/O0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/fragment/O0;->q:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic M1(Lcom/auraudio/music/ui/fragment/O0;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/ui/fragment/O0;->q:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic N1(Lcom/auraudio/music/ui/fragment/O0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/O0;->t:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic O1(Lcom/auraudio/music/ui/fragment/O0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/O0;->t:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic P1(Lcom/auraudio/music/ui/fragment/O0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/O0;->u:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic Q1(Lcom/auraudio/music/ui/fragment/O0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/O0;->u:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic S1(Lcom/auraudio/music/ui/fragment/O0;)Lcom/auraudio/music/tools/FileExplorer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/O0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic T1(Lcom/auraudio/music/ui/fragment/O0;Lcom/auraudio/music/tools/FileExplorer;)Lcom/auraudio/music/tools/FileExplorer;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic U1(Lcom/auraudio/music/ui/fragment/O0;)Lcom/auraudio/music/tools/FileExplorer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/O0;->i:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic V1(Lcom/auraudio/music/ui/fragment/O0;Lcom/auraudio/music/tools/FileExplorer;)Lcom/auraudio/music/tools/FileExplorer;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O0;->i:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic W1(Lcom/auraudio/music/ui/fragment/O0;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/O0;->o:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic X1(Lcom/auraudio/music/ui/fragment/O0;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/O0;->m:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic Z1(Lcom/auraudio/music/ui/fragment/O0;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/O0;->h2(Ljava/io/File;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a2(Lcom/auraudio/music/ui/fragment/O0;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/O0;->k:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method private f2(Landroid/view/View;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const v0, 0x7f0a0564

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/widget/ListView;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->b:Landroid/widget/ListView;

    .line 14
    .line 15
    const v0, 0x7f0a001b

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/ProgressBar;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->c:Landroid/widget/ProgressBar;

    .line 25
    .line 26
    const v0, 0x7f0a039f

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->l:Landroid/widget/RelativeLayout;

    .line 36
    .line 37
    const/16 v1, 0x8

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    const v0, 0x7f0a00d2

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/widget/ImageView;

    .line 50
    .line 51
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->o:Landroid/widget/ImageView;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    const v0, 0x7f0a0991

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Landroid/widget/TextView;

    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->m:Landroid/widget/TextView;

    .line 67
    .line 68
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/O0;->c2(Landroid/view/View;)V

    .line 69
    .line 70
    .line 71
    const v0, 0x7f0a0992

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Landroid/widget/TextView;

    .line 79
    .line 80
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O0;->n:Landroid/widget/TextView;

    .line 81
    .line 82
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 83
    .line 84
    .line 85
    new-instance p1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 86
    .line 87
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->y:Landroid/app/Activity;

    .line 88
    .line 89
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/O0;->b:Landroid/widget/ListView;

    .line 90
    .line 91
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;-><init>(Landroid/content/Context;Landroid/widget/ListView;)V

    .line 92
    .line 93
    .line 94
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O0;->d:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 95
    .line 96
    const/4 v0, 0x1

    .line 97
    iput-boolean v0, p1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->isEsMode:Z

    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->b:Landroid/widget/ListView;

    .line 100
    .line 101
    invoke-virtual {v0, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method private i2()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/O0;->j2()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 8
    .line 9
    new-instance v1, Lcom/auraudio/music/ui/fragment/O0$c;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/O0$c;-><init>(Lcom/auraudio/music/ui/fragment/O0;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->m:Landroid/widget/TextView;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/O0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Ljava/io/File;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/O0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 31
    .line 32
    invoke-virtual {v1}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/O0;->h2(Ljava/io/File;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->m:Landroid/widget/TextView;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    sput-object v0, Lcom/auraudio/music/ui/fragment/O0;->L:Ljava/lang/String;

    .line 53
    .line 54
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->b:Landroid/widget/ListView;

    .line 55
    .line 56
    new-instance v1, Lcom/auraudio/music/ui/fragment/O0$h;

    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/ui/fragment/O0$h;-><init>(Lcom/auraudio/music/ui/fragment/O0;Lcom/auraudio/music/ui/fragment/O0$a;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->b:Landroid/widget/ListView;

    .line 66
    .line 67
    new-instance v1, Lcom/auraudio/music/ui/fragment/O0$g;

    .line 68
    .line 69
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/ui/fragment/O0$g;-><init>(Lcom/auraudio/music/ui/fragment/O0;Lcom/auraudio/music/ui/fragment/O0$a;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->o:Landroid/widget/ImageView;

    .line 76
    .line 77
    new-instance v1, Lcom/auraudio/music/ui/fragment/O0$d;

    .line 78
    .line 79
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/O0$d;-><init>(Lcom/auraudio/music/ui/fragment/O0;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public static synthetic s1(Lcom/auraudio/music/ui/fragment/O0;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/O0;->c:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic t1(Lcom/auraudio/music/ui/fragment/O0;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/O0;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic u1(Lcom/auraudio/music/ui/fragment/O0;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/O0;->l2(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w1(Lcom/auraudio/music/ui/fragment/O0;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O0;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic x1(Lcom/auraudio/music/ui/fragment/O0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/fragment/O0;->p:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/O0;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/ui/fragment/O0;->p:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/O0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/O0;->r:F

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public final b2()Z
    .locals 4

    .line 1
    sget-object v0, Lcom/auraudio/music/ui/fragment/O0;->L:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "/sdcard"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    sget-boolean v0, Lcom/auraudio/music/ui/fragment/O0;->H:Z

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    if-nez v0, :cond_5

    .line 17
    .line 18
    sget-object v0, Lcom/auraudio/music/ui/fragment/O0;->L:Ljava/lang/String;

    .line 19
    .line 20
    const-string v3, "/storage"

    .line 21
    .line 22
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    new-instance v0, Ljava/io/File;

    .line 30
    .line 31
    sget-object v3, Lcom/auraudio/music/ui/fragment/O0;->L:Ljava/lang/String;

    .line 32
    .line 33
    invoke-direct {v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance v0, Ljava/io/File;

    .line 37
    .line 38
    sget-object v3, Lcom/auraudio/music/ui/fragment/O0;->L:Ljava/lang/String;

    .line 39
    .line 40
    invoke-direct {v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    return v2

    .line 50
    :cond_2
    new-instance v0, Ljava/io/File;

    .line 51
    .line 52
    sget-object v3, Lcom/auraudio/music/ui/fragment/O0;->L:Ljava/lang/String;

    .line 53
    .line 54
    invoke-direct {v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v3, "/"

    .line 62
    .line 63
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    return v2

    .line 70
    :cond_3
    new-instance v0, Ljava/io/File;

    .line 71
    .line 72
    sget-object v3, Lcom/auraudio/music/ui/fragment/O0;->L:Ljava/lang/String;

    .line 73
    .line 74
    invoke-direct {v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    const-string v3, "/storage/emulated"

    .line 82
    .line 83
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_4

    .line 88
    .line 89
    return v2

    .line 90
    :cond_4
    return v1

    .line 91
    :cond_5
    :goto_0
    return v2
.end method

.method public final c2(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0;->b:Landroid/widget/ListView;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/ui/fragment/O0$f;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/O0$f;-><init>(Lcom/auraudio/music/ui/fragment/O0;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final e2()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/O0;->x:Ljava/io/FilenameFilter;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/FileExplorer;->setFileNameFilter(Ljava/io/FilenameFilter;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljava/io/File;

    .line 9
    .line 10
    const-string v1, "/"

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->f:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    sput v0, Lcom/auraudio/music/ui/fragment/O0;->D:I

    .line 24
    .line 25
    sput v0, Lcom/auraudio/music/ui/fragment/O0;->E:I

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->o:Landroid/widget/ImageView;

    .line 28
    .line 29
    const/16 v2, 0x8

    .line 30
    .line 31
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 32
    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    sput-boolean v0, Lcom/auraudio/music/ui/fragment/O0;->H:Z

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->y:Landroid/app/Activity;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/tools/FileTools;->initSDcardList(Landroid/content/Context;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->f:Ljava/util/List;

    .line 44
    .line 45
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->j:Ljava/util/List;

    .line 46
    .line 47
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/O0;->d:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 48
    .line 49
    invoke-virtual {v2, v0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->setdata(Ljava/util/List;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->m:Landroid/widget/TextView;

    .line 53
    .line 54
    const-string v2, "/storage"

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    new-instance v0, Ljava/io/File;

    .line 60
    .line 61
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/O0;->h2(Ljava/io/File;)V

    .line 65
    .line 66
    .line 67
    sput-object v1, Lcom/auraudio/music/ui/fragment/O0;->L:Ljava/lang/String;

    .line 68
    .line 69
    return-void
.end method

.method public final g2(Ljava/lang/String;)Z
    .locals 3

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->f:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_2

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/io/File;

    .line 26
    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_2
    return v1
.end method

.method public final h2(Ljava/io/File;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->z:Lcom/auraudio/music/ui/fragment/O0$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/ui/fragment/O0$j;->a(Ljava/io/File;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final j2()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/O0;->e2()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    return v0
.end method

.method public k2()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/auraudio/music/tools/FileExplorer;->LOADING_END:Z

    .line 4
    .line 5
    if-eqz v1, :cond_4

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/O0;->g2(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/O0;->e2()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/fragment/O0;->l2(Z)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/O0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 26
    .line 27
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/O0;->y:Landroid/app/Activity;

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Lcom/auraudio/music/tools/FileExplorer;->back(Landroid/content/Context;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/16 v3, 0x8

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/O0;->c:Landroid/widget/ProgressBar;

    .line 39
    .line 40
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/O0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 44
    .line 45
    new-instance v4, Lcom/auraudio/music/ui/fragment/O0$e;

    .line 46
    .line 47
    invoke-direct {v4, p0, v0}, Lcom/auraudio/music/ui/fragment/O0$e;-><init>(Lcom/auraudio/music/ui/fragment/O0;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v4}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->f:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-le v0, v2, :cond_1

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sget-object v1, Lcom/auraudio/music/ui/fragment/O0;->K:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_2

    .line 82
    .line 83
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->o:Landroid/widget/ImageView;

    .line 84
    .line 85
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 86
    .line 87
    .line 88
    sput-boolean v2, Lcom/auraudio/music/ui/fragment/O0;->H:Z

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 92
    .line 93
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    sget-object v1, Lcom/auraudio/music/ui/fragment/O0;->K:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_2

    .line 112
    .line 113
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->o:Landroid/widget/ImageView;

    .line 114
    .line 115
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 116
    .line 117
    .line 118
    sput-boolean v2, Lcom/auraudio/music/ui/fragment/O0;->H:Z

    .line 119
    .line 120
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->m:Landroid/widget/TextView;

    .line 121
    .line 122
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/O0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 123
    .line 124
    invoke-virtual {v1}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 129
    .line 130
    .line 131
    new-instance v0, Ljava/io/File;

    .line 132
    .line 133
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/O0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 134
    .line 135
    invoke-virtual {v1}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/O0;->h2(Ljava/io/File;)V

    .line 143
    .line 144
    .line 145
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->m:Landroid/widget/TextView;

    .line 146
    .line 147
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    sput-object v0, Lcom/auraudio/music/ui/fragment/O0;->L:Ljava/lang/String;

    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->o:Landroid/widget/ImageView;

    .line 159
    .line 160
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 161
    .line 162
    .line 163
    sput-boolean v2, Lcom/auraudio/music/ui/fragment/O0;->H:Z

    .line 164
    .line 165
    sput v4, Lcom/auraudio/music/ui/fragment/O0;->D:I

    .line 166
    .line 167
    sput v4, Lcom/auraudio/music/ui/fragment/O0;->E:I

    .line 168
    .line 169
    :cond_4
    :goto_1
    return-void
.end method

.method public final l2(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->C:Lcom/auraudio/music/ui/fragment/O0$k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/ui/fragment/O0$k;->a(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public m2(Lcom/auraudio/music/ui/fragment/O0$k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O0;->C:Lcom/auraudio/music/ui/fragment/O0$k;

    .line 2
    .line 3
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O0;->y:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/auraudio/music/ui/fragment/O0$b;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/fragment/O0$b;-><init>(Lcom/auraudio/music/ui/fragment/O0;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->getInstance(Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;)Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const p3, 0x7f0d0030

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O0;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/O0;->f2(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/O0;->i2()V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0;->a:Landroid/view/View;

    .line 18
    .line 19
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/O0;->y:Landroid/app/Activity;

    .line 3
    .line 4
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setOnFolderChangeListener(Lcom/auraudio/music/ui/fragment/O0$j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O0;->z:Lcom/auraudio/music/ui/fragment/O0$j;

    .line 2
    .line 3
    return-void
.end method
