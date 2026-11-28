.class public Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lz5/a1$a;
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$c;
    }
.end annotation


# instance fields
.field public a:Lz5/a1;

.field public b:LK6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK6/a<",
            "Ly4/d;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$c;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ly4/d;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ly4/d;

.field public f:Lcom/auraudio/music/widget/m;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$c;->c:Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$c;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->c:Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$c;

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->d:Ljava/util/List;

    .line 14
    .line 15
    return-void
.end method

.method private A3(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    :goto_1
    const v0, 0x7f0a01c8

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/widget/FrameLayout;

    .line 29
    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    const/16 v1, 0x8

    .line 35
    .line 36
    :cond_2
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->f:Lcom/auraudio/music/widget/m;

    .line 40
    .line 41
    if-eqz p1, :cond_4

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->H0()V

    .line 44
    .line 45
    .line 46
    :cond_4
    return-void
.end method

.method private initBottomPlayBar()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->f:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->f:Lcom/auraudio/music/widget/m;

    .line 11
    .line 12
    const v0, 0x7f0a01c8

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/FrameLayout;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->f:Lcom/auraudio/music/widget/m;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-direct {p0, v0}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->A3(Landroid/content/res/Configuration;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->f:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->f:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->y3(Landroid/view/View;)V

    return-void
.end method

.method private v2()V
    .locals 2

    .line 1
    new-instance v0, Lz5/Y;

    .line 2
    .line 3
    invoke-direct {v0}, Lz5/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->a:Lz5/a1;

    .line 7
    .line 8
    invoke-interface {v0, p0, p0}, Lz5/a1;->t(Lz5/a1$a;Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "artistInfo"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ly4/d;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->e:Ly4/d;

    .line 24
    .line 25
    const v0, 0x7f0a0489

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroid/widget/TextView;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->e:Ly4/d;

    .line 35
    .line 36
    invoke-virtual {v1}, Ly4/d;->getName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    const v0, 0x7f0a0122

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v1, Lu5/f;

    .line 51
    .line 52
    invoke-direct {v1, p0}, Lu5/f;-><init>(Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 56
    .line 57
    .line 58
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->x3()V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->a:Lz5/a1;

    .line 62
    .line 63
    invoke-interface {v0}, Lt5/p;->updateDatas()V

    .line 64
    .line 65
    .line 66
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->initBottomPlayBar()V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->z3(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private x3()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->c:Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$c;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->B3(Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic y3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private z3(I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ly4/d;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v7, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$f;

    .line 13
    .line 14
    invoke-virtual {p1}, Ly4/d;->getId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p1}, Ly4/d;->getName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1}, Ly4/d;->getId()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v0, v3}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {p1}, Ly4/d;->j0()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {p1}, Ly4/d;->Z0()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v5, ""

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {p1}, Ly4/d;->Z0()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    move-object v6, v0

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    move-object v6, v5

    .line 57
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Ly4/d;->S1()Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    move-object v0, v7

    .line 77
    move-object v5, v6

    .line 78
    move-object v6, p1

    .line 79
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$f;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-static {p0, v7}, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;->O3(Landroid/content/Context;Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$f;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method


# virtual methods
.method public B3(Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$c;)V
    .locals 5

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->c:Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$c;

    .line 2
    .line 3
    const v0, 0x7f0a06f2

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    sget-object v1, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$c;->b:Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$c;

    .line 13
    .line 14
    if-ne p1, v1, :cond_0

    .line 15
    .line 16
    new-instance v2, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 17
    .line 18
    const/4 v3, 0x3

    .line 19
    invoke-direct {v2, p0, v3}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-direct {v2, p0, v3, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 28
    .line 29
    .line 30
    :goto_0
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 31
    .line 32
    .line 33
    if-ne p1, v1, :cond_1

    .line 34
    .line 35
    const p1, 0x7f0d019e

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const p1, 0x7f0d019d

    .line 40
    .line 41
    .line 42
    :goto_1
    new-instance v1, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$a;

    .line 43
    .line 44
    iget-object v2, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->d:Ljava/util/List;

    .line 45
    .line 46
    invoke-direct {v1, p0, p0, p1, v2}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$a;-><init>(Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;Landroid/content/Context;ILjava/util/List;)V

    .line 47
    .line 48
    .line 49
    iput-object v1, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->b:LK6/a;

    .line 50
    .line 51
    new-instance p1, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$b;

    .line 52
    .line 53
    invoke-direct {p1, p0}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity$b;-><init>(Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, p1}, LK6/b;->setOnItemClickListener(LK6/b$c;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->b:LK6/a;

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public f(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ly4/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->b:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->b:LK6/a;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LK6/b;->addData(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public h(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->a:Lz5/a1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3}, Lz5/a1;->onActivityResult(IILandroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a0122

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->a:Lz5/a1;

    .line 12
    .line 13
    invoke-interface {p1}, Lz5/a1;->onClickBackButton()V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->A3(Landroid/content/res/Configuration;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->darkStatus:Z

    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 5
    .line 6
    .line 7
    const p1, 0x7f0d0020

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->v2()V

    .line 14
    .line 15
    .line 16
    const p1, 0x7f0a0488

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->a:Lz5/a1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/p;->onDestroy()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->a:Lz5/a1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lz5/a1;->onResume()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->a:Lz5/a1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lz5/a1;->onStart()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->a:Lz5/a1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lz5/a1;->onStop()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public updateUI()V
    .locals 0

    return-void
.end method

.method public w3()Ly4/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;->e:Ly4/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public x(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public y(Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0

    .line 1
    return-void
.end method
