.class public Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$f;,
        Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$e;,
        Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$d;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field public b:Lcom/auraudio/music/widget/m;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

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
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->a:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->G3(Ljava/lang/String;Z)V

    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->H3()V

    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;ILcom/auraudio/music/ui/adapters3/v;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->Q3(ILcom/auraudio/music/ui/adapters3/v;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private E3()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "INTENT_CLIENT_CONFIG"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lz5/B1$b;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const v1, 0x7f0a0978

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Landroid/widget/TextView;

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    iget-object v2, v0, Lz5/B1$b;->j:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    new-instance v2, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$c;

    .line 37
    .line 38
    invoke-direct {v2, p0}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$c;-><init>(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v2}, Lu4/b;->setOnAuthListener(Lu4/b$F;)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lv4/e;->a()Lv4/b;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iget-object v2, v0, Lz5/B1$b;->a:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Lv4/b;->T(Ljava/lang/String;)Lv4/b;

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v2, v1}, Lu4/b;->L(Lv4/b;)V

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    new-instance v2, Ly4/b;

    .line 65
    .line 66
    invoke-direct {v2}, Ly4/b;-><init>()V

    .line 67
    .line 68
    .line 69
    iget-object v3, v0, Lz5/B1$b;->b:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v2, v3}, Ly4/b;->b(Ljava/lang/String;)Ly4/b;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    iget-object v0, v0, Lz5/B1$b;->c:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v2, v0}, Ly4/b;->a(Ljava/lang/String;)Ly4/b;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v1, v0}, Lu4/b;->M(Ly4/b;)V

    .line 82
    .line 83
    .line 84
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const/4 v1, 0x0

    .line 89
    invoke-virtual {v0, v1}, Lu4/b;->f(Lu4/b$E;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public static synthetic I3()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic K3(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic L3(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic M3(Ljava/lang/Runnable;LP6/A;Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p4}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const/4 p3, 0x4

    .line 6
    if-ne p2, p3, :cond_1

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_1
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public static O3(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/Runnable;Ljava/lang/Runnable;)V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x60

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    const-string v3, ""

    .line 18
    .line 19
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    new-instance v2, Landroid/widget/TextView;

    .line 23
    .line 24
    invoke-direct {v2, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    const/high16 p1, 0x41200000    # 10.0f

    .line 31
    .line 32
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-virtual {v2, p0, p0, p0, p0}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 40
    .line 41
    .line 42
    const/high16 p0, 0x41700000    # 15.0f

    .line 43
    .line 44
    invoke-virtual {v2, p0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 45
    .line 46
    .line 47
    const p0, -0x777778

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2, p0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v2}, LP6/A;->p(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 57
    .line 58
    new-instance p1, Lu5/t;

    .line 59
    .line 60
    invoke-direct {p1, p2, v0}, Lu5/t;-><init>(Ljava/lang/Runnable;LP6/A;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    iget-object p0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 67
    .line 68
    new-instance p1, Lu5/u;

    .line 69
    .line 70
    invoke-direct {p1, p3, v0}, Lu5/u;-><init>(Ljava/lang/Runnable;LP6/A;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, LP6/A;->show()V

    .line 77
    .line 78
    .line 79
    new-instance p0, Lu5/v;

    .line 80
    .line 81
    invoke-direct {p0, p3, v0}, Lu5/v;-><init>(Ljava/lang/Runnable;LP6/A;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, p0}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method private P3(Landroid/content/res/Configuration;)V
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
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->b:Lcom/auraudio/music/widget/m;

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
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->b:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->b:Lcom/auraudio/music/widget/m;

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
    iget-object v1, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->b:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v0}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->P3(Landroid/content/res/Configuration;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->b:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->b:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Ljava/lang/Runnable;LP6/A;Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->M3(Ljava/lang/Runnable;LP6/A;Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private v2()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->E3()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a09f4

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;

    .line 12
    .line 13
    const v1, 0x7f0a09f2

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->a:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->a:Ljava/util/List;

    .line 28
    .line 29
    new-instance v3, Ly5/l1;

    .line 30
    .line 31
    invoke-direct {v3}, Ly5/l1;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    iget-object v2, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->a:Ljava/util/List;

    .line 38
    .line 39
    new-instance v3, Ly5/I1;

    .line 40
    .line 41
    invoke-direct {v3}, Ly5/I1;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->a:Ljava/util/List;

    .line 48
    .line 49
    new-instance v3, Ly5/o3;

    .line 50
    .line 51
    invoke-direct {v3}, Ly5/o3;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    new-instance v2, Lcom/auraudio/music/ui/adapters3/v;

    .line 58
    .line 59
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    iget-object v4, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->a:Ljava/util/List;

    .line 64
    .line 65
    invoke-direct {v2, v3, v4}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 66
    .line 67
    .line 68
    iget-object v3, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->a:Ljava/util/List;

    .line 69
    .line 70
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    invoke-virtual {v1, v3}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v2}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 78
    .line 79
    .line 80
    new-instance v3, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$a;

    .line 81
    .line 82
    invoke-direct {v3, p0, v2}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$a;-><init>(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;Lcom/auraudio/music/ui/adapters3/v;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v3}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->setOnPageChangedListener(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$b;)V

    .line 86
    .line 87
    .line 88
    new-instance v3, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$b;

    .line 89
    .line 90
    invoke-direct {v3, p0}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$b;-><init>(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v3}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->setTextView(Ljava/util/List;)V

    .line 94
    .line 95
    .line 96
    const/4 v3, 0x1

    .line 97
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->i(Landroidx/viewpager/widget/ViewPager;I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v3, v2}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->Q3(ILcom/auraudio/music/ui/adapters3/v;)V

    .line 101
    .line 102
    .line 103
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->initBottomPlayBar()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->D3()V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->F3(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic w3()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->I3()V

    return-void
.end method

.method public static synthetic x3(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->L3(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;Lcom/auraudio/music/ui/widgets/ChildViewPager;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->J3(Lcom/auraudio/music/ui/widgets/ChildViewPager;)V

    return-void
.end method

.method public static synthetic z3(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->K3(Ljava/lang/Runnable;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final D3()V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "lastSyncAt_"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lw5/b;->h()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, ""

    .line 23
    .line 24
    invoke-static {v0, v1}, LA5/a;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    const v0, 0x7f1301a3

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v1, Lu5/w;

    .line 42
    .line 43
    invoke-direct {v1, p0}, Lu5/w;-><init>(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;)V

    .line 44
    .line 45
    .line 46
    new-instance v2, Lu5/x;

    .line 47
    .line 48
    invoke-direct {v2}, Lu5/x;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-static {p0, v0, v1, v2}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->O3(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method public final synthetic F3(Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final synthetic G3(Ljava/lang/String;Z)V
    .locals 1

    .line 1
    new-instance v0, Lu5/r;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lu5/r;-><init>(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    new-instance p1, Lu5/s;

    .line 12
    .line 13
    invoke-direct {p1, p0}, Lu5/s;-><init>(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p2, v0}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    const v0, 0x7f13067d

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    new-instance p2, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$f;

    .line 50
    .line 51
    invoke-direct {p2}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$f;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->N3()V

    .line 58
    .line 59
    .line 60
    :cond_0
    return-void
.end method

.method public final synthetic H3()V
    .locals 2

    .line 1
    invoke-static {}, Lw5/b;->f()Lw5/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lu5/q;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lu5/q;-><init>(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lw5/b;->k(Lw5/b$d;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final synthetic J3(Lcom/auraudio/music/ui/widgets/ChildViewPager;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lg1/a;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->a:Ljava/util/List;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    instance-of v0, v0, Ly5/I1;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->a:Ljava/util/List;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Ly5/I1;

    .line 39
    .line 40
    invoke-virtual {p1}, Ly5/I1;->I2()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    :goto_0
    return-void
.end method

.method public final N3()V
    .locals 2

    .line 1
    const v0, 0x7f0a09f2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 9
    .line 10
    new-instance v1, Lu5/y;

    .line 11
    .line 12
    invoke-direct {v1, p0, v0}, Lu5/y;-><init>(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;Lcom/auraudio/music/ui/widgets/ChildViewPager;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final Q3(ILcom/auraudio/music/ui/adapters3/v;)V
    .locals 1

    .line 1
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/adapters3/v;->getItem(I)Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Ly5/I1;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/adapters3/v;->getItem(I)Landroidx/fragment/app/Fragment;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ly5/I1;

    .line 14
    .line 15
    invoke-virtual {p1}, Ly5/I1;->J2()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/adapters3/v;->getItem(I)Landroidx/fragment/app/Fragment;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    instance-of v0, v0, Ly5/o3;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/adapters3/v;->getItem(I)Landroidx/fragment/app/Fragment;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Ly5/o3;

    .line 32
    .line 33
    invoke-virtual {p1}, Ly5/o3;->m2()V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method public onBackPressed()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->P3(Landroid/content/res/Configuration;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0067

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->v2()V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f0a05b6

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lx5/a;->j()Lx5/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lx5/a;->i()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$d;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$e;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object p1

    const v0, 0x7f13037a

    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$f;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->N3()V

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

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
