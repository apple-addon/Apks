.class public Lh6/n;
.super LM6/y;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# static fields
.field public static final f:Ljava/lang/String; = "SonyDownloadingFragment"


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/widget/ListView;

.field public c:Lh6/m;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/y;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t1(Lh6/n;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lh6/n;->y1(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u1(Lh6/n;)Lh6/m;
    .locals 0

    .line 1
    iget-object p0, p0, Lh6/n;->c:Lh6/m;

    .line 2
    .line 3
    return-object p0
.end method

.method private x1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lh6/n;->a:Landroid/view/View;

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
    iput-object v0, p0, Lh6/n;->b:Landroid/widget/ListView;

    .line 13
    .line 14
    iget-object v0, p0, Lh6/n;->a:Landroid/view/View;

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
    iput-object v0, p0, Lh6/n;->d:Landroid/widget/TextView;

    .line 26
    .line 27
    iget-object v0, p0, Lh6/n;->a:Landroid/view/View;

    .line 28
    .line 29
    const v1, 0x7f0a0a1a

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/TextView;

    .line 37
    .line 38
    iput-object v0, p0, Lh6/n;->e:Landroid/widget/TextView;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public getDownloadingCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lh6/n;->c:Lh6/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lh6/m;->getCount()I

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
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a0a1b

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lh6/n;->getDownloadingCount()I

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    .line 1
    const p2, 0x7f0d029c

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
    iput-object p1, p0, Lh6/n;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0}, Lh6/n;->x1()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lh6/n;->w1()V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lh6/n;->a:Landroid/view/View;

    .line 18
    .line 19
    return-object p1
.end method

.method public final w1()V
    .locals 2

    .line 1
    new-instance v0, Lh6/m;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lh6/m;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lh6/n;->c:Lh6/m;

    .line 11
    .line 12
    iget-object v1, p0, Lh6/n;->b:Landroid/widget/ListView;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->ALL:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getDownloadingTask(Ljava/lang/String;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0, v0}, Lh6/n;->y1(Ljava/util/List;)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Lh6/n$a;

    .line 35
    .line 36
    invoke-direct {v1, p0}, Lh6/n$a;-><init>(Lh6/n;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->addDownloadTaskListener(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$DownloadTaskListener;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final y1(Ljava/util/List;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lh6/n$b;

    .line 19
    .line 20
    invoke-direct {v1, p0, p1}, Lh6/n$b;-><init>(Lh6/n;Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 24
    .line 25
    .line 26
    return-void
.end method
