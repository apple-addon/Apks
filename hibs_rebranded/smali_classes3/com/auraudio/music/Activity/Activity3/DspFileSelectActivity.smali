.class public Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity$b;
    }
.end annotation


# static fields
.field public static final m:Ljava/lang/String; = "file_type"

.field public static final n:Ljava/lang/String; = "select_file"

.field public static final o:Ljava/lang/String; = "size_limit"

.field public static final p:Ljava/lang/String; = "start_Path"

.field public static final q:Ljava/lang/String; = "is_select_save_path"


# instance fields
.field public a:Landroid/widget/ImageButton;

.field public b:Landroid/widget/ImageButton;

.field public c:Lcom/auraudio/music/ui/widgets/MarqueeTextView;

.field public d:Lt5/u;

.field public e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public h:Ljava/lang/String;

.field public i:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

.field public j:Z

.field public k:Landroid/widget/Button;

.field public l:J


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "/storage/0"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->h:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->j:Z

    .line 10
    .line 11
    return-void
.end method

.method private initUI()V
    .locals 3

    .line 1
    const v0, 0x7f0a03e9

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageButton;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->a:Landroid/widget/ImageButton;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->a:Landroid/widget/ImageButton;

    .line 17
    .line 18
    const v2, 0x7f1300fa

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    const v0, 0x7f0a03ed

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroid/widget/ImageButton;

    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->b:Landroid/widget/ImageButton;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->b:Landroid/widget/ImageButton;

    .line 43
    .line 44
    const v1, 0x7f130103

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    const v0, 0x7f0a094a

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Lcom/auraudio/music/ui/widgets/MarqueeTextView;

    .line 62
    .line 63
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->c:Lcom/auraudio/music/ui/widgets/MarqueeTextView;

    .line 64
    .line 65
    const v0, 0x7f0a079e

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Landroid/widget/Button;

    .line 73
    .line 74
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->k:Landroid/widget/Button;

    .line 75
    .line 76
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->b:Landroid/widget/ImageButton;

    .line 81
    .line 82
    const v2, 0x7f08049d

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->b:Landroid/widget/ImageButton;

    .line 89
    .line 90
    const/4 v1, 0x0

    .line 91
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->a:Landroid/widget/ImageButton;

    .line 95
    .line 96
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->b:Landroid/widget/ImageButton;

    .line 100
    .line 101
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->k:Landroid/widget/Button;

    .line 105
    .line 106
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;)Lt5/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->d:Lt5/u;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a03e9

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_2

    .line 9
    .line 10
    const v0, 0x7f0a03ed

    .line 11
    .line 12
    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const v0, 0x7f0a079e

    .line 16
    .line 17
    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->d:Lt5/u;

    .line 22
    .line 23
    invoke-interface {p1}, Lt5/u;->OnclickSelcetPath()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->d:Lt5/u;

    .line 28
    .line 29
    invoke-interface {p1}, Lt5/u;->OnclickShutDownButton()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->d:Lt5/u;

    .line 34
    .line 35
    invoke-interface {p1}, Lt5/u;->OnclickBackButton()V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d017d

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->w3()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->v3()V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->d:Lt5/u;

    .line 20
    .line 21
    invoke-interface {p1}, Lt5/u;->prepare()V

    .line 22
    .line 23
    .line 24
    const p1, 0x7f0a01ec

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final v3()V
    .locals 8

    .line 1
    const v0, 0x7f0a0564

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->f:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 11
    .line 12
    new-instance v3, Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->f:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 15
    .line 16
    invoke-direct {v3, p0, v0}, Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;-><init>(Landroid/content/Context;Landroid/widget/ListView;)V

    .line 17
    .line 18
    .line 19
    iput-object v3, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->i:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;

    .line 22
    .line 23
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->h:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v5, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->e:Ljava/util/ArrayList;

    .line 26
    .line 27
    iget-wide v6, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->l:J

    .line 28
    .line 29
    move-object v1, v0

    .line 30
    move-object v2, p0

    .line 31
    invoke-direct/range {v1 .. v7}, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;-><init>(Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;Ljava/lang/String;Ljava/util/ArrayList;J)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->d:Lt5/u;

    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->f:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->i:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->f:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 44
    .line 45
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity$b;

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity$a;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final w3()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "select_file"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    const-string v1, "file_type"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->e:Ljava/util/ArrayList;

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    new-instance v1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->e:Ljava/util/ArrayList;

    .line 29
    .line 30
    :cond_0
    const-string v1, "size_limit"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 33
    .line 34
    .line 35
    move-result-wide v1

    .line 36
    iput-wide v1, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->l:J

    .line 37
    .line 38
    const-string v1, "start_Path"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const-string v2, "is_select_save_path"

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->j:Z

    .line 51
    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->k:Landroid/widget/Button;

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->k:Landroid/widget/Button;

    .line 62
    .line 63
    const/16 v2, 0x8

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 66
    .line 67
    .line 68
    :goto_0
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_2

    .line 73
    .line 74
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->h:Ljava/lang/String;

    .line 75
    .line 76
    :cond_2
    new-instance v0, Ljava/io/File;

    .line 77
    .line 78
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->h:Ljava/lang/String;

    .line 79
    .line 80
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->c:Lcom/auraudio/music/ui/widgets/MarqueeTextView;

    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public x3(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->c:Lcom/auraudio/music/ui/widgets/MarqueeTextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
