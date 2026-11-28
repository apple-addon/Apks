.class public LM6/W;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters/CoverListAdapter$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/W$a;
    }
.end annotation


# static fields
.field public static final l:Ljava/lang/String; = "CustomCoverFragment"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroidx/recyclerview/widget/RecyclerView;

.field public c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

.field public e:Landroid/app/Dialog;

.field public f:Loa/c;

.field public g:LF5/d;

.field public h:LM6/W$a;

.field public i:Loa/c;

.field public j:Landroid/widget/TextView;

.field public k:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic A1(LM6/W;Ljava/lang/Long;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/W;->S1(Ljava/lang/Long;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static T1(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LM6/W;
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
    new-instance p0, LM6/W;

    .line 12
    .line 13
    invoke-direct {p0}, LM6/W;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public static synthetic s1(LM6/W;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/W;->H1(Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic t1(LM6/W;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/W;->P1(Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic u1(LM6/W;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/W;->M1(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w1(LM6/W;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/W;->Q1(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x1(LM6/W;Loa/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/W;->G1(Loa/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y1(LM6/W;Loa/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/W;->O1(Loa/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(LM6/W;Ljava/lang/Long;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/W;->N1(Ljava/lang/Long;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final B1(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, ".gif"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public final C1(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final E1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/W;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LM6/W;->a:Landroid/content/Context;

    .line 10
    .line 11
    const v1, 0x7f130158

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public F1()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 12
    .line 13
    iget-object v1, p0, LM6/W;->a:Landroid/content/Context;

    .line 14
    .line 15
    const/4 v2, 0x6

    .line 16
    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 21
    .line 22
    iget-object v1, p0, LM6/W;->a:Landroid/content/Context;

    .line 23
    .line 24
    const/4 v2, 0x3

    .line 25
    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object v1, p0, LM6/W;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final synthetic G1(Loa/c;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LM6/W;->E1()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LM6/W;->Z1()V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->clearData()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, LI2/q;->E()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, LI2/q;->G()V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->getDatas()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    new-instance v0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    const-string v2, "hibylink"

    .line 44
    .line 45
    const-string v3, "defaultImg"

    .line 46
    .line 47
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final synthetic H1(Ljava/util/List;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;->getUri()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v2, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 27
    .line 28
    invoke-virtual {v2, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->isUselessUrl(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_0

    .line 40
    .line 41
    invoke-virtual {p0, v1}, LM6/W;->B1(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_0

    .line 46
    .line 47
    new-instance v2, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    const-string v4, "hibylink"

    .line 51
    .line 52
    invoke-direct {v2, v1, v3, v4}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    return-object v0
.end method

.method public final synthetic M1(Ljava/util/List;)V
    .locals 2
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
    iget-object v0, p0, LM6/W;->e:Landroid/app/Dialog;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LM6/W;->e:Landroid/app/Dialog;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->addData(Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-lez v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, LM6/W;->j:Landroid/widget/TextView;

    .line 32
    .line 33
    const/16 v1, 0x8

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object v0, p0, LM6/W;->h:LM6/W$a;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-interface {v0, v1}, LM6/W$a;->H1(I)V

    .line 44
    .line 45
    .line 46
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-lez p1, :cond_4

    .line 51
    .line 52
    iget-object p1, p0, LM6/W;->h:LM6/W$a;

    .line 53
    .line 54
    if-eqz p1, :cond_4

    .line 55
    .line 56
    iget-object p1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_3

    .line 67
    .line 68
    iget-object p1, p0, LM6/W;->h:LM6/W$a;

    .line 69
    .line 70
    iget-object v0, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-interface {p1, v0}, LM6/W$a;->P0(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    iget-object p1, p0, LM6/W;->h:LM6/W$a;

    .line 81
    .line 82
    iget-object v0, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-interface {p1, v0}, LM6/W$a;->P0(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    :cond_4
    :goto_0
    return-void
.end method

.method public final synthetic N1(Ljava/lang/Long;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LM6/W;->e:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LM6/W;->e:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final synthetic O1(Loa/c;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LM6/W;->E1()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LM6/W;->Z1()V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->clearData()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, LI2/q;->E()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, LI2/q;->G()V

    .line 32
    .line 33
    .line 34
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object v0, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p1, v0}, LH5/e;->f(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const/4 v0, 0x0

    .line 49
    const-string v1, "defaultImg"

    .line 50
    .line 51
    const/4 v2, 0x1

    .line 52
    const-string v3, "old"

    .line 53
    .line 54
    if-nez p1, :cond_2

    .line 55
    .line 56
    iget-object p1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->getDatas()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    new-instance v4, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 63
    .line 64
    invoke-direct {v4, v1, v0, v3}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->hasCoverFile(Ljava/lang/String;)Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_0

    .line 81
    .line 82
    iget-object p1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->getDatas()Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-instance v0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 89
    .line 90
    iget-object v1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 91
    .line 92
    invoke-static {v1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    :cond_0
    iget-object p1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 103
    .line 104
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->hasEmbeddedCover(Ljava/lang/String;)Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_1

    .line 113
    .line 114
    iget-object p1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 115
    .line 116
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->getDatas()Ljava/util/List;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    new-instance v0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 121
    .line 122
    iget-object v1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 123
    .line 124
    invoke-static {v1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->k(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    iget-object v4, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 129
    .line 130
    invoke-virtual {v4}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-static {v4}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->hasCoverFile(Ljava/lang/String;)Z

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    xor-int/2addr v2, v4

    .line 139
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    :cond_1
    iget-object p1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 146
    .line 147
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    const-string v5, "embedded"

    .line 160
    .line 161
    if-nez v4, :cond_8

    .line 162
    .line 163
    iput-object p1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 164
    .line 165
    new-instance v4, Ljava/util/ArrayList;

    .line 166
    .line 167
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 168
    .line 169
    .line 170
    new-instance v6, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 171
    .line 172
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v7

    .line 176
    invoke-direct {v6, v7, v2, v3}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v6

    .line 190
    if-nez v6, :cond_5

    .line 191
    .line 192
    iget-object v2, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 193
    .line 194
    invoke-virtual {v2}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->getDatas()Ljava/util/List;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    new-instance v6, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 199
    .line 200
    invoke-direct {v6, v1, v0, v3}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 201
    .line 202
    .line 203
    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->hasCoverFile(Ljava/lang/String;)Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-eqz v0, :cond_3

    .line 215
    .line 216
    iget-object v0, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 217
    .line 218
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->getDatas()Ljava/util/List;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    new-instance v1, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 223
    .line 224
    invoke-static {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    invoke-static {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v7

    .line 236
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v6

    .line 240
    invoke-direct {v1, v2, v6, v3}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 241
    .line 242
    .line 243
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    :cond_3
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->hasEmbeddedCover(Ljava/lang/String;)Z

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    if-eqz v0, :cond_4

    .line 255
    .line 256
    iget-object v0, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 257
    .line 258
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->getDatas()Ljava/util/List;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    new-instance v1, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 263
    .line 264
    invoke-static {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->k(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    invoke-static {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->k(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result p1

    .line 280
    invoke-direct {v1, v2, p1, v5}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 281
    .line 282
    .line 283
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    :cond_4
    iget-object p1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 287
    .line 288
    invoke-virtual {p1, v4}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->addData(Ljava/util/List;)V

    .line 289
    .line 290
    .line 291
    iget-object p1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 292
    .line 293
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 294
    .line 295
    .line 296
    goto/16 :goto_0

    .line 297
    .line 298
    :cond_5
    iget-object v4, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 299
    .line 300
    invoke-virtual {v4}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->getDatas()Ljava/util/List;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    new-instance v6, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 305
    .line 306
    invoke-direct {v6, v1, v2, v3}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 307
    .line 308
    .line 309
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->hasCoverFile(Ljava/lang/String;)Z

    .line 317
    .line 318
    .line 319
    move-result v1

    .line 320
    if-eqz v1, :cond_6

    .line 321
    .line 322
    iget-object v1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 323
    .line 324
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->getDatas()Ljava/util/List;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    new-instance v2, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 329
    .line 330
    invoke-static {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v4

    .line 334
    invoke-direct {v2, v4, v0, v3}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 335
    .line 336
    .line 337
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    :cond_6
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->hasEmbeddedCover(Ljava/lang/String;)Z

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    if-eqz v1, :cond_7

    .line 349
    .line 350
    iget-object v1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 351
    .line 352
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->getDatas()Ljava/util/List;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    new-instance v2, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 357
    .line 358
    invoke-static {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->k(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object p1

    .line 362
    invoke-direct {v2, p1, v0, v5}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 363
    .line 364
    .line 365
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    :cond_7
    iget-object p1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 369
    .line 370
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 371
    .line 372
    .line 373
    goto :goto_0

    .line 374
    :cond_8
    iget-object v0, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 375
    .line 376
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->getDatas()Ljava/util/List;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    new-instance v4, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 381
    .line 382
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->isHasLocal()Z

    .line 383
    .line 384
    .line 385
    move-result v6

    .line 386
    xor-int/2addr v6, v2

    .line 387
    invoke-direct {v4, v1, v6, v3}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 388
    .line 389
    .line 390
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->hasCoverFile(Ljava/lang/String;)Z

    .line 398
    .line 399
    .line 400
    move-result v0

    .line 401
    if-eqz v0, :cond_9

    .line 402
    .line 403
    iget-object v0, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 404
    .line 405
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->getDatas()Ljava/util/List;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    new-instance v1, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 410
    .line 411
    invoke-static {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v4

    .line 415
    invoke-direct {v1, v4, v2, v3}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 416
    .line 417
    .line 418
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 419
    .line 420
    .line 421
    :cond_9
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->hasEmbeddedCover(Ljava/lang/String;)Z

    .line 426
    .line 427
    .line 428
    move-result v0

    .line 429
    if-eqz v0, :cond_a

    .line 430
    .line 431
    iget-object v0, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 432
    .line 433
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->getDatas()Ljava/util/List;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    new-instance v1, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 438
    .line 439
    invoke-static {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->k(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v3

    .line 443
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object p1

    .line 447
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->hasCoverFile(Ljava/lang/String;)Z

    .line 448
    .line 449
    .line 450
    move-result p1

    .line 451
    xor-int/2addr p1, v2

    .line 452
    invoke-direct {v1, v3, p1, v5}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 453
    .line 454
    .line 455
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    :cond_a
    iget-object p1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 459
    .line 460
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 461
    .line 462
    .line 463
    :goto_0
    return-void
.end method

.method public final synthetic P1(Ljava/util/List;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;->getUri()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget-object v3, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 27
    .line 28
    invoke-virtual {v3, v2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->isUselessUrl(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_0

    .line 40
    .line 41
    invoke-virtual {p0, v2}, LM6/W;->B1(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-nez v3, :cond_0

    .line 46
    .line 47
    new-instance v3, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;->getBelong()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-direct {v3, v2, v4, v1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    return-object v0
.end method

.method public final synthetic Q1(Ljava/util/List;)V
    .locals 2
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
    iget-object v0, p0, LM6/W;->e:Landroid/app/Dialog;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LM6/W;->e:Landroid/app/Dialog;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->addData(Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-lez v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, LM6/W;->j:Landroid/widget/TextView;

    .line 32
    .line 33
    const/16 v1, 0x8

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object v0, p0, LM6/W;->h:LM6/W$a;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-interface {v0, v1}, LM6/W$a;->H1(I)V

    .line 44
    .line 45
    .line 46
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-lez p1, :cond_4

    .line 51
    .line 52
    iget-object p1, p0, LM6/W;->h:LM6/W$a;

    .line 53
    .line 54
    if-eqz p1, :cond_4

    .line 55
    .line 56
    iget-object p1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_3

    .line 67
    .line 68
    iget-object p1, p0, LM6/W;->h:LM6/W$a;

    .line 69
    .line 70
    iget-object v0, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-interface {p1, v0}, LM6/W$a;->P0(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    iget-object p1, p0, LM6/W;->h:LM6/W$a;

    .line 81
    .line 82
    iget-object v0, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-interface {p1, v0}, LM6/W$a;->P0(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    :cond_4
    :goto_0
    return-void
.end method

.method public final synthetic S1(Ljava/lang/Long;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LM6/W;->e:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LM6/W;->e:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public U1()V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicNameSearch()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 11
    .line 12
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSingerNameSearch()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-object v2, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getAlbumNameSearch()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {p0, v0, v1, v2}, LM6/W;->V1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public V1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2, p3}, LM6/W;->X1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LM6/W;->W1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-void
.end method

.method public W1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setMusicNameSearch(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setSingerNameSearch(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 12
    .line 13
    invoke-virtual {p1, p3}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setAlbumNameSearch(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, LF5/d;->f()LF5/d;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 21
    .line 22
    invoke-virtual {p1, p2}, LF5/d;->h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LF5/d;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, LF5/d;->b()Lja/B;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance p2, LM6/N;

    .line 47
    .line 48
    invoke-direct {p2, p0}, LM6/N;-><init>(LM6/W;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2}, Lja/B;->doOnSubscribe(Lra/g;)Lja/B;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    new-instance p2, LM6/O;

    .line 56
    .line 57
    invoke-direct {p2, p0}, LM6/O;-><init>(LM6/W;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, p2}, Lja/B;->map(Lra/o;)Lja/B;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    new-instance p2, LM6/P;

    .line 73
    .line 74
    invoke-direct {p2, p0}, LM6/P;-><init>(LM6/W;)V

    .line 75
    .line 76
    .line 77
    new-instance p3, LB4/Q;

    .line 78
    .line 79
    invoke-direct {p3}, LB4/Q;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, p2, p3}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iput-object p1, p0, LM6/W;->f:Loa/c;

    .line 87
    .line 88
    const-wide/16 p1, 0x4

    .line 89
    .line 90
    sget-object p3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 91
    .line 92
    invoke-static {p1, p2, p3}, Lja/B;->timer(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    new-instance p2, LM6/Q;

    .line 105
    .line 106
    invoke-direct {p2, p0}, LM6/Q;-><init>(LM6/W;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iput-object p1, p0, LM6/W;->i:Loa/c;

    .line 114
    .line 115
    return-void
.end method

.method public X1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setMusicNameSearch(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setSingerNameSearch(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 12
    .line 13
    invoke-virtual {p1, p3}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setAlbumNameSearch(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, LF5/d;->f()LF5/d;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 21
    .line 22
    invoke-virtual {p1, p2}, LF5/d;->h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LF5/d;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, LF5/d;->b()Lja/B;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance p2, LM6/S;

    .line 47
    .line 48
    invoke-direct {p2, p0}, LM6/S;-><init>(LM6/W;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2}, Lja/B;->doOnSubscribe(Lra/g;)Lja/B;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    new-instance p2, LM6/T;

    .line 56
    .line 57
    invoke-direct {p2, p0}, LM6/T;-><init>(LM6/W;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, p2}, Lja/B;->map(Lra/o;)Lja/B;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    new-instance p2, LM6/U;

    .line 73
    .line 74
    invoke-direct {p2, p0}, LM6/U;-><init>(LM6/W;)V

    .line 75
    .line 76
    .line 77
    new-instance p3, LB4/Q;

    .line 78
    .line 79
    invoke-direct {p3}, LB4/Q;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, p2, p3}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iput-object p1, p0, LM6/W;->f:Loa/c;

    .line 87
    .line 88
    const-wide/16 p1, 0x4

    .line 89
    .line 90
    sget-object p3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 91
    .line 92
    invoke-static {p1, p2, p3}, Lja/B;->timer(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    new-instance p2, LM6/V;

    .line 105
    .line 106
    invoke-direct {p2, p0}, LM6/V;-><init>(LM6/W;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iput-object p1, p0, LM6/W;->i:Loa/c;

    .line 114
    .line 115
    return-void
.end method

.method public final Z1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/W;->e:Landroid/app/Dialog;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f13035a

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v0, v1}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, LM6/W;->e:Landroid/app/Dialog;

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LM6/W;->e:Landroid/app/Dialog;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, LM6/W;->e:Landroid/app/Dialog;

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public onActivityCreated(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "MusicInfo"

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 13
    .line 14
    iput-object p1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 26
    .line 27
    iput-object p1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 28
    .line 29
    :goto_0
    new-instance p1, Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 30
    .line 31
    iget-object v0, p0, LM6/W;->a:Landroid/content/Context;

    .line 32
    .line 33
    iget-object v1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 34
    .line 35
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 39
    .line 40
    iget-object v0, p0, LM6/W;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, LM6/W;->F1()V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 49
    .line 50
    invoke-virtual {p1, p0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/CoverListAdapter$OnItemClickListener;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 62
    .line 63
    iput p1, p0, LM6/W;->k:I

    .line 64
    .line 65
    invoke-static {}, LF5/d;->f()LF5/d;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget-object v0, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 70
    .line 71
    invoke-virtual {p1, v0}, LF5/d;->h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LF5/d;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iput-object p1, p0, LM6/W;->g:LF5/d;

    .line 76
    .line 77
    iget-object p1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicNameSearch()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iget-object v0, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 84
    .line 85
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSingerNameSearch()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iget-object v1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 90
    .line 91
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getAlbumNameSearch()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {p0, p1, v0, v1}, LM6/W;->V1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public onAttach(Landroid/content/Context;)V
    .locals 1

    .line 1
    iput-object p1, p0, LM6/W;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LM6/W$a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p1, LM6/W$a;

    .line 11
    .line 12
    iput-object p1, p0, LM6/W;->h:LM6/W$a;

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, LM6/W;->k:I

    .line 5
    .line 6
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 7
    .line 8
    if-eq v0, p1, :cond_0

    .line 9
    .line 10
    iput p1, p0, LM6/W;->k:I

    .line 11
    .line 12
    invoke-virtual {p0}, LM6/W;->F1()V

    .line 13
    .line 14
    .line 15
    :cond_0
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
    const p3, 0x7f0d015d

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
    const p2, 0x7f0a021b

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 17
    .line 18
    iput-object p2, p0, LM6/W;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    .line 20
    const p2, 0x7f0a094e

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
    iput-object p2, p0, LM6/W;->j:Landroid/widget/TextView;

    .line 30
    .line 31
    return-object p1
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/W;->f:Loa/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LM6/W;->f:Loa/c;

    .line 13
    .line 14
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, LM6/W;->f:Loa/c;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, LM6/W;->i:Loa/c;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, LM6/W;->i:Loa/c;

    .line 30
    .line 31
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, LM6/W;->i:Loa/c;

    .line 35
    .line 36
    :cond_1
    iput-object v1, p0, LM6/W;->h:LM6/W$a;

    .line 37
    .line 38
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public onItemClick(I)V
    .locals 3

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, LM6/W;->d:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->getDatas()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 15
    .line 16
    iget-object v1, p0, LM6/W;->h:LM6/W$a;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    iget-object v2, p1, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;->url:Ljava/lang/String;

    .line 21
    .line 22
    invoke-interface {v1, v2}, LM6/W$a;->U0(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    iput-boolean v2, v1, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;->check:Z

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    const/4 v0, 0x1

    .line 46
    iput-boolean v0, p1, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;->check:Z

    .line 47
    .line 48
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
    iget-object v1, p0, LM6/W;->c:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
