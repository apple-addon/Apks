.class public Lcom/auraudio/music/ui/fragment/DownloadingFragment;
.super LM6/y;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/DownloadingFragment$DownloadBroadCast;
    }
.end annotation


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/widget/ListView;

.field public c:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

.field public d:Landroid/widget/TextView;

.field public e:Lcom/auraudio/music/ui/fragment/DownloadingFragment$DownloadBroadCast;

.field public f:Landroid/widget/LinearLayout;

.field public g:Landroid/widget/ImageView;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/TextView;

.field public j:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LM6/y;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->j:Z

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic t1(Lcom/auraudio/music/ui/fragment/DownloadingFragment;)Lcom/auraudio/music/ui/adapters/DownloadingAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->c:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method private w1()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;-><init>(Lcom/auraudio/music/ui/fragment/DownloadingFragment;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->c:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->b:Landroid/widget/ListView;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->u1(Landroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->f:Landroid/widget/LinearLayout;

    .line 21
    .line 22
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->h:Landroid/widget/TextView;

    .line 26
    .line 27
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private x1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->i:Landroid/widget/TextView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->h:Landroid/widget/TextView;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private y1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a04a6

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/widget/ListView;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->b:Landroid/widget/ListView;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->a:Landroid/view/View;

    .line 15
    .line 16
    const v1, 0x7f0a04ad

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/widget/TextView;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->d:Landroid/widget/TextView;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->a:Landroid/view/View;

    .line 28
    .line 29
    const v1, 0x7f0a0a19

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/ImageView;

    .line 37
    .line 38
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->g:Landroid/widget/ImageView;

    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->a:Landroid/view/View;

    .line 41
    .line 42
    const v1, 0x7f0a0a1a

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/widget/TextView;

    .line 50
    .line 51
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->i:Landroid/widget/TextView;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->a:Landroid/view/View;

    .line 54
    .line 55
    const v1, 0x7f0a0a1c

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/widget/TextView;

    .line 63
    .line 64
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->h:Landroid/widget/TextView;

    .line 65
    .line 66
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->a:Landroid/view/View;

    .line 67
    .line 68
    const v1, 0x7f0a0a1b

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Landroid/widget/LinearLayout;

    .line 76
    .line 77
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->f:Landroid/widget/LinearLayout;

    .line 78
    .line 79
    return-void
.end method


# virtual methods
.method public getDownloadingCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->c:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->getCount()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->c:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->clearAllItem()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :pswitch_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->getDownloadingCount()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-lez p1, :cond_1

    .line 20
    .line 21
    iget-boolean p1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->j:Z

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->j:Z

    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->g:Landroid/widget/ImageView;

    .line 29
    .line 30
    const v0, 0x7f0804a6

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->i:Landroid/widget/TextView;

    .line 37
    .line 38
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const v1, 0x7f13007e

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->c:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->suspendAllDownloading()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const/4 p1, 0x1

    .line 59
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->j:Z

    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->g:Landroid/widget/ImageView;

    .line 62
    .line 63
    const v0, 0x7f0804a8

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->i:Landroid/widget/TextView;

    .line 70
    .line 71
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const v1, 0x7f13069c

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->c:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->continueDownloading()V

    .line 88
    .line 89
    .line 90
    :cond_1
    :goto_0
    return-void

    .line 91
    :pswitch_data_0
    .packed-switch 0x7f0a0a1b
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    .line 1
    const p2, 0x7f0d0149

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->y1()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->w1()V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->x1()V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->a:Landroid/view/View;

    .line 27
    .line 28
    return-object p1
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->e:Lcom/auraudio/music/ui/fragment/DownloadingFragment$DownloadBroadCast;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->e:Lcom/auraudio/music/ui/fragment/DownloadingFragment$DownloadBroadCast;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->c:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->stopRefresh()V

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final u1(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->e:Lcom/auraudio/music/ui/fragment/DownloadingFragment$DownloadBroadCast;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/ui/fragment/DownloadingFragment$DownloadBroadCast;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/DownloadingFragment$DownloadBroadCast;-><init>(Lcom/auraudio/music/ui/fragment/DownloadingFragment;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->e:Lcom/auraudio/music/ui/fragment/DownloadingFragment$DownloadBroadCast;

    .line 11
    .line 12
    :cond_0
    new-instance v0, Landroid/content/IntentFilter;

    .line 13
    .line 14
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 15
    .line 16
    .line 17
    sget-object v1, Lh5/e;->p:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->e:Lcom/auraudio/music/ui/fragment/DownloadingFragment$DownloadBroadCast;

    .line 27
    .line 28
    invoke-virtual {p1, v1, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
