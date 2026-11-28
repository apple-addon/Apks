.class public Lcom/auraudio/music/Activity/FileDirectoryActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Landroid/widget/TextView;

.field public c:Landroid/widget/ImageView;

.field public d:Ljava/io/File;

.field public e:Landroid/widget/ImageButton;

.field public f:Lcom/auraudio/music/tools/FileExplorer;

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public h:Lcom/auraudio/music/ui/adapters/FileFilterAdapter;

.field public i:Lcom/auraudio/music/tools/ExternalStorage;

.field public j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/tools/ExternalStorage;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/auraudio/music/tools/ExternalStorage;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity;->i:Lcom/auraudio/music/tools/ExternalStorage;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity;->j:Ljava/util/List;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/ui/adapters/FileFilterAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity;->h:Lcom/auraudio/music/ui/adapters/FileFilterAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/FileDirectoryActivity;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/tools/FileExplorer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity;->f:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity;->j:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public initUI()V
    .locals 2

    .line 1
    const v0, 0x7f0a0341

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity;->b:Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f0a0327

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/ListView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity;->a:Landroid/widget/ListView;

    .line 22
    .line 23
    const v0, 0x7f0a0324

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/ImageView;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity;->c:Landroid/widget/ImageView;

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity;->e:Landroid/widget/ImageButton;

    .line 35
    .line 36
    new-instance v1, Lcom/auraudio/music/Activity/FileDirectoryActivity$a;

    .line 37
    .line 38
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/FileDirectoryActivity$a;-><init>(Lcom/auraudio/music/Activity/FileDirectoryActivity;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0130

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->v2()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public v2()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/adapters/FileFilterAdapter;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters/FileFilterAdapter;-><init>(Lcom/auraudio/music/Activity/FileDirectoryActivity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity;->h:Lcom/auraudio/music/ui/adapters/FileFilterAdapter;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity;->c:Landroid/widget/ImageView;

    .line 9
    .line 10
    const v1, 0x7f06040c

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    new-array v0, v0, [Ljava/lang/String;

    .line 18
    .line 19
    new-instance v1, Lcom/auraudio/music/Activity/FileDirectoryActivity$b;

    .line 20
    .line 21
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Activity/FileDirectoryActivity$b;-><init>(Lcom/auraudio/music/Activity/FileDirectoryActivity;[Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity;->j:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    throw v0
.end method
