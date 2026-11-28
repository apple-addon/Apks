.class public LM6/h0;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# static fields
.field public static final k:Lorg/apache/log4j/Logger;

.field public static final l:Ljava/lang/String; = "UUID"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public c:Lcom/auraudio/music/ui/widgets/ChildViewPager;

.field public d:Z

.field public e:Landroid/app/Dialog;

.field public f:Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;

.field public g:Landroid/widget/TextView;

.field public h:Loa/c;

.field public i:I

.field public j:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LM6/h0;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LM6/h0;->k:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, LM6/h0;->i:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic A1(LM6/h0;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/h0;->U1(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(LM6/h0;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/h0;->G1(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C1(LM6/h0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/h0;->S1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E1(LM6/h0;)Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/h0;->f:Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F1(LM6/h0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/h0;->c2(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static V1(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)LM6/h0;
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "MusicInfo"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "UUID"

    .line 12
    .line 13
    invoke-virtual {v0, p0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance p0, LM6/h0;

    .line 17
    .line 18
    invoke-direct {p0}, LM6/h0;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method private Z1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/h0;->a:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    const v1, 0x7f13035a

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, v1}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 22
    .line 23
    :cond_1
    iget-object v0, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    iget-object v0, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
.end method

.method public static synthetic s1(LM6/h0;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/h0;->Q1(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t1(LM6/h0;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/h0;->N1(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u1(LM6/h0;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/h0;->O1(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w1(LM6/h0;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/h0;->H1(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x1(LM6/h0;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/h0;->P1(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y1(LM6/h0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/h0;->M1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(LM6/h0;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/h0;->T1(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic G1(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-lez p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 22
    .line 23
    .line 24
    :cond_0
    const/4 p1, 0x1

    .line 25
    iput-boolean p1, p0, LM6/h0;->d:Z

    .line 26
    .line 27
    return-void
.end method

.method public final synthetic H1(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-lez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, LM6/h0;->g:Landroid/widget/TextView;

    .line 10
    .line 11
    const/16 v0, 0x8

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final synthetic M1()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final synthetic N1(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LM6/h0;->f:Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;->addDatas(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object p1, p0, LM6/h0;->c:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-virtual {p0, p1}, LM6/h0;->c2(I)V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public final synthetic O1(Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, LM6/h0;->d:Z

    .line 18
    .line 19
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final synthetic P1(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-lez p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 20
    .line 21
    .line 22
    :cond_0
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, LM6/h0;->d:Z

    .line 24
    .line 25
    return-void
.end method

.method public final synthetic Q1(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-lez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, LM6/h0;->g:Landroid/widget/TextView;

    .line 10
    .line 11
    const/16 v0, 0x8

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final synthetic S1()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final synthetic T1(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LM6/h0;->f:Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;->addDatas(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LM6/h0;->c:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-virtual {p0, p1}, LM6/h0;->c2(I)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final synthetic U1(Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LM6/h0;->e:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, LM6/h0;->d:Z

    .line 18
    .line 19
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public W1(I)V
    .locals 0

    .line 1
    iput p1, p0, LM6/h0;->i:I

    .line 2
    .line 3
    return-void
.end method

.method public X1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/h0;->a2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public a2()V
    .locals 4

    .line 1
    iget-object v0, p0, LM6/h0;->h:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LM6/h0;->h:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, LM6/h0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->copyOf()Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, LM6/h0;->c:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, LM6/h0;->c:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViewsInLayout()V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, LM6/h0;->f:Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;->removeAll()V

    .line 37
    .line 38
    .line 39
    :cond_1
    new-instance v1, Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;

    .line 40
    .line 41
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iget-object v3, p0, LM6/h0;->j:Ljava/lang/String;

    .line 46
    .line 47
    invoke-direct {v1, v2, v0, v3}, Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;-><init>(Landroidx/fragment/app/FragmentManager;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iput-object v1, p0, LM6/h0;->f:Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;

    .line 51
    .line 52
    iget-object v2, p0, LM6/h0;->c:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 53
    .line 54
    invoke-virtual {v2, v1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 55
    .line 56
    .line 57
    invoke-static {}, LF5/e;->f()LF5/e;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v1, v0}, LF5/e;->h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LF5/e;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, LF5/e;->b()Lja/B;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v1, LM6/X;

    .line 70
    .line 71
    invoke-direct {v1, p0}, LM6/X;-><init>(LM6/h0;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    new-instance v1, LM6/Y;

    .line 87
    .line 88
    invoke-direct {v1, p0}, LM6/Y;-><init>(LM6/h0;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    new-instance v1, LM6/Z;

    .line 96
    .line 97
    invoke-direct {v1, p0}, LM6/Z;-><init>(LM6/h0;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v1}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    new-instance v1, LM6/a0;

    .line 105
    .line 106
    invoke-direct {v1, p0}, LM6/a0;-><init>(LM6/h0;)V

    .line 107
    .line 108
    .line 109
    new-instance v2, LM6/b0;

    .line 110
    .line 111
    invoke-direct {v2, p0}, LM6/b0;-><init>(LM6/h0;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v1, v2}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    iput-object v0, p0, LM6/h0;->h:Loa/c;

    .line 119
    .line 120
    return-void
.end method

.method public b2()V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/h0;->h:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LM6/h0;->h:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {}, LF5/e;->f()LF5/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, LM6/h0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, LF5/e;->h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LF5/e;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, LF5/e;->b()Lja/B;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, LM6/c0;

    .line 31
    .line 32
    invoke-direct {v1, p0}, LM6/c0;-><init>(LM6/h0;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, LM6/d0;

    .line 48
    .line 49
    invoke-direct {v1, p0}, LM6/d0;-><init>(LM6/h0;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v1, LM6/e0;

    .line 57
    .line 58
    invoke-direct {v1, p0}, LM6/e0;-><init>(LM6/h0;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    new-instance v1, LM6/f0;

    .line 66
    .line 67
    invoke-direct {v1, p0}, LM6/f0;-><init>(LM6/h0;)V

    .line 68
    .line 69
    .line 70
    new-instance v2, LM6/g0;

    .line 71
    .line 72
    invoke-direct {v2, p0}, LM6/g0;-><init>(LM6/h0;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v1, v2}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iput-object v0, p0, LM6/h0;->h:Loa/c;

    .line 80
    .line 81
    return-void
.end method

.method public final c2(I)V
    .locals 4

    .line 1
    iget-object v0, p0, LM6/h0;->f:Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;->getFragment(I)Landroidx/fragment/app/Fragment;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LM6/p0;

    .line 8
    .line 9
    iget-object v1, p0, LM6/h0;->f:Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;->getLrcUrl(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget v2, p0, LM6/h0;->i:I

    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    if-ne p1, v2, :cond_1

    .line 22
    .line 23
    add-int/2addr p1, v3

    .line 24
    iget-object v2, p0, LM6/h0;->f:Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;

    .line 25
    .line 26
    invoke-virtual {v2}, Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;->getCount()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-virtual {v0, v3, p1, v2, v1}, LM6/p0;->V1(ZIILjava/lang/String;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    add-int/2addr p1, v3

    .line 35
    iget-object v2, p0, LM6/h0;->f:Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;

    .line 36
    .line 37
    invoke-virtual {v2}, Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;->getCount()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-virtual {v0, v3, p1, v2, v1}, LM6/p0;->V1(ZIILjava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void
.end method

.method public onActivityCreated(Landroid/os/Bundle;)V
    .locals 3
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "UUID"

    .line 5
    .line 6
    const-string v1, "MusicInfo"

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 15
    .line 16
    iput-object v1, p0, LM6/h0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LM6/h0;->j:Ljava/lang/String;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 34
    .line 35
    iput-object p1, p0, LM6/h0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, LM6/h0;->j:Ljava/lang/String;

    .line 46
    .line 47
    :goto_0
    new-instance p1, Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;

    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget-object v1, p0, LM6/h0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 54
    .line 55
    iget-object v2, p0, LM6/h0;->j:Ljava/lang/String;

    .line 56
    .line 57
    invoke-direct {p1, v0, v1, v2}, Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;-><init>(Landroidx/fragment/app/FragmentManager;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iput-object p1, p0, LM6/h0;->f:Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;

    .line 61
    .line 62
    iget-object v0, p0, LM6/h0;->c:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 63
    .line 64
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, LM6/h0;->b2()V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public onAttach(Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/h0;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    const p3, 0x7f0d015f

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
    const p2, 0x7f0a0516

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 17
    .line 18
    iput-object p2, p0, LM6/h0;->c:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 19
    .line 20
    const p2, 0x7f0a094f

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Landroid/widget/TextView;

    .line 28
    .line 29
    iput-object p2, p0, LM6/h0;->g:Landroid/widget/TextView;

    .line 30
    .line 31
    iget-object p2, p0, LM6/h0;->c:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 32
    .line 33
    new-instance p3, LM6/h0$a;

    .line 34
    .line 35
    invoke-direct {p3, p0}, LM6/h0$a;-><init>(LM6/h0;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, p3}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 39
    .line 40
    .line 41
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/h0;->h:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LM6/h0;->h:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, LM6/h0;->h:Loa/c;

    .line 18
    .line 19
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "MusicInfo"

    .line 5
    .line 6
    iget-object v1, p0, LM6/h0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "UUID"

    .line 12
    .line 13
    iget-object v1, p0, LM6/h0;->j:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setUserVisibleHint(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->setUserVisibleHint(Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-boolean p1, p0, LM6/h0;->d:Z

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    invoke-direct {p0}, LM6/h0;->Z1()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
