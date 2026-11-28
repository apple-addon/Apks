.class public Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity$b;
    }
.end annotation


# static fields
.field public static final i:Ljava/lang/String; = "m3upath"

.field public static final j:Ljava/lang/String; = "m3udatafromdilog"


# instance fields
.field public a:Landroid/widget/ImageButton;

.field public b:Landroid/widget/ImageButton;

.field public c:Lcom/auraudio/music/ui/widgets/MarqueeTextView;

.field public d:Lt5/y;

.field public e:Ljava/lang/String;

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

.field public h:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->a:Landroid/widget/ImageButton;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->a:Landroid/widget/ImageButton;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->b:Landroid/widget/ImageButton;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->b:Landroid/widget/ImageButton;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->c:Lcom/auraudio/music/ui/widgets/MarqueeTextView;

    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->b:Landroid/widget/ImageButton;

    .line 70
    .line 71
    const v2, 0x7f08049d

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->b:Landroid/widget/ImageButton;

    .line 78
    .line 79
    const/4 v1, 0x0

    .line 80
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->a:Landroid/widget/ImageButton;

    .line 84
    .line 85
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->b:Landroid/widget/ImageButton;

    .line 89
    .line 90
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;)Lt5/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->d:Lt5/y;

    .line 2
    .line 3
    return-object p0
.end method

.method private v3()V
    .locals 3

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->f:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->f:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 15
    .line 16
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;-><init>(Landroid/content/Context;Landroid/widget/ListView;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->h:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 20
    .line 21
    new-instance v1, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->e:Ljava/lang/String;

    .line 24
    .line 25
    invoke-direct {v1, p0, v0, v2}, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;-><init>(Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->d:Lt5/y;

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->f:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->h:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->f:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 38
    .line 39
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity$b;

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity$a;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private w3()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "m3udatafromdilog"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "m3upath"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->e:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    new-instance v0, Ljava/io/File;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->e:Ljava/lang/String;

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->c:Lcom/auraudio/music/ui/widgets/MarqueeTextView;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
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
    if-eq p1, v0, :cond_1

    .line 9
    .line 10
    const v0, 0x7f0a03ed

    .line 11
    .line 12
    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->d:Lt5/y;

    .line 17
    .line 18
    invoke-interface {p1}, Lt5/y;->OnclickShutDownButton()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->d:Lt5/y;

    .line 23
    .line 24
    invoke-interface {p1}, Lt5/y;->OnclickBackButton()V

    .line 25
    .line 26
    .line 27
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
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->w3()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->v3()V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->d:Lt5/y;

    .line 20
    .line 21
    invoke-interface {p1}, Lt5/y;->prepare()V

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

.method public x3(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->c:Lcom/auraudio/music/ui/widgets/MarqueeTextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
