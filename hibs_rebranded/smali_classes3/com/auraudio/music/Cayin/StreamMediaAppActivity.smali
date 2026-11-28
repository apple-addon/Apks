.class public Lcom/auraudio/music/Cayin/StreamMediaAppActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements LD4/a;


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroid/widget/FrameLayout;

.field public c:Landroid/widget/FrameLayout;

.field public d:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

.field public e:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;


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
    .locals 2

    .line 1
    const v0, 0x7f0a094a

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
    iput-object v0, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    const v1, 0x7f130684

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a03e9

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lcom/auraudio/music/Cayin/StreamMediaAppActivity$a;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lcom/auraudio/music/Cayin/StreamMediaAppActivity$a;-><init>(Lcom/auraudio/music/Cayin/StreamMediaAppActivity;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 31
    .line 32
    .line 33
    const v0, 0x7f0a037c

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroid/widget/FrameLayout;

    .line 41
    .line 42
    iput-object v0, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->b:Landroid/widget/FrameLayout;

    .line 43
    .line 44
    const v0, 0x7f0a037d

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Landroid/widget/FrameLayout;

    .line 52
    .line 53
    iput-object v0, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->c:Landroid/widget/FrameLayout;

    .line 54
    .line 55
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const v1, 0x7f0a00aa

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroidx/fragment/app/FragmentManager;->p0(I)Landroidx/fragment/app/Fragment;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

    .line 67
    .line 68
    iput-object v1, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->d:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

    .line 69
    .line 70
    const v1, 0x7f0a00ad

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroidx/fragment/app/FragmentManager;->p0(I)Landroidx/fragment/app/Fragment;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 78
    .line 79
    iput-object v0, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->e:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 80
    .line 81
    iget-object v0, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->d:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

    .line 82
    .line 83
    invoke-virtual {v0, p0}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->B1(LD4/a;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Cayin/StreamMediaAppActivity;)Landroid/widget/FrameLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->b:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic v3(Lcom/auraudio/music/Cayin/StreamMediaAppActivity;)Landroid/widget/FrameLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->c:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public G0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->b:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->c:Landroid/widget/FrameLayout;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->e:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->d:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d02cb

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->b:Landroid/widget/FrameLayout;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/16 v1, 0x8

    .line 11
    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->c:Landroid/widget/FrameLayout;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->b:Landroid/widget/FrameLayout;

    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->c:Landroid/widget/FrameLayout;

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/Activity/BaseActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    return p1
.end method
