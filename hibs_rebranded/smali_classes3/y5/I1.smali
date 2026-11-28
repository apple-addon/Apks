.class public Ly5/I1;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Lz5/g1$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly5/I1$i;
    }
.end annotation


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

.field public c:Lz5/g1;

.field public final d:Ljava/lang/Runnable;

.field public e:Landroid/view/View;

.field public f:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ly5/A1;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Ly5/A1;-><init>(Ly5/I1;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ly5/I1;->d:Ljava/lang/Runnable;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic A1(Ly5/I1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ly5/I1;->u2(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(Ly5/I1;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ly5/I1;->v2(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B2(Landroid/widget/EditText;LP6/A;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->showKeyboard(Landroid/widget/EditText;Landroid/app/Dialog;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C1(Ly5/I1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/I1;->w1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E1(Ly5/I1;Ly5/I1$i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ly5/I1;->t2(Ly5/I1$i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E2(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LK6/a;

    .line 6
    .line 7
    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemRemoved(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method public static synthetic F1(Ly5/I1;Ly5/I1$i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ly5/I1;->r2(Ly5/I1$i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G1(Ly5/I1;Ly5/I1$i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ly5/I1;->n2(Ly5/I1$i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H1(Ly5/I1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly5/I1;->C2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static H2(Landroid/widget/EditText;I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-le v1, p1, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v1, v0

    .line 22
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    add-int/lit8 v0, v0, -0x1

    .line 33
    .line 34
    if-le v0, p1, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move p1, v0

    .line 38
    :goto_1
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-le p1, v0, :cond_2

    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    :cond_2
    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p1}, Landroid/widget/EditText;->setSelection(I)V

    .line 52
    .line 53
    .line 54
    :cond_3
    return-void
.end method

.method public static synthetic M1(Ly5/I1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly5/I1;->m2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic N1(Ly5/I1;Ly5/I1$i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ly5/I1;->p2(Ly5/I1$i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic O1(Ly5/I1;Ljava/util/List;Ly4/d;ILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p9}, Ly5/I1;->G2(Ljava/util/List;Ly4/d;ILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic P1(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ly5/I1;->y2(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Q1(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ly5/I1;->z2(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic S1(Ly5/I1;Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p7}, Ly5/I1;->D2(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic T1(Ly5/I1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly5/I1;->w2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic U1(Ly5/I1;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ly5/I1;->F2(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic V1(Ly5/I1;Landroid/widget/EditText;Landroid/app/Activity;Landroid/widget/TextView;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Ly5/I1;->A2(Landroid/widget/EditText;Landroid/app/Activity;Landroid/widget/TextView;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic W1(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ly5/I1;->E2(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic X1(Ly5/I1;Ly5/I1$i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ly5/I1;->q2(Ly5/I1$i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Z1(Landroid/widget/EditText;LP6/A;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ly5/I1;->B2(Landroid/widget/EditText;LP6/A;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a2(Ly5/I1;)Lz5/g1;
    .locals 0

    .line 1
    iget-object p0, p0, Ly5/I1;->c:Lz5/g1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b2(Ly5/I1;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c2(Ly5/I1;Landroid/content/Context;Ly4/d;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Ly5/I1;->N2(Landroid/content/Context;Ly4/d;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e2(Ly5/I1;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f2(Ly5/I1;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g2(Ly5/I1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/L0;->dismissLoaddingDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h2(Ly5/I1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/L0;->dismissLoaddingDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private i2()V
    .locals 5

    .line 1
    iget-object v0, p0, Ly5/I1;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a0746

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, LK6/a;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v1, p0, Ly5/I1;->e:Landroid/view/View;

    .line 22
    .line 23
    const/16 v2, 0x8

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    const/4 v4, 0x0

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/16 v4, 0x8

    .line 41
    .line 42
    :goto_0
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    :cond_2
    iget-object v1, p0, Ly5/I1;->f:Landroid/view/View;

    .line 46
    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    const/4 v2, 0x0

    .line 61
    :goto_1
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 62
    .line 63
    .line 64
    :cond_4
    return-void
.end method

.method private j2()V
    .locals 4

    .line 1
    iget-object v0, p0, Ly5/I1;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a046b

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Ly5/I1;->e:Landroid/view/View;

    .line 11
    .line 12
    iget-object v0, p0, Ly5/I1;->a:Landroid/view/View;

    .line 13
    .line 14
    const v1, 0x7f0a0746

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Ly5/I1;->f:Landroid/view/View;

    .line 22
    .line 23
    iget-object v0, p0, Ly5/I1;->a:Landroid/view/View;

    .line 24
    .line 25
    const v1, 0x7f0a05d1

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroid/widget/ImageView;

    .line 33
    .line 34
    iget-object v1, p0, Ly5/I1;->a:Landroid/view/View;

    .line 35
    .line 36
    const v2, 0x7f0a05d3

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Landroid/widget/TextView;

    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const v3, 0x7f0803a1

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, v0, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 53
    .line 54
    .line 55
    const-string v0, "Data empty"

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method private k2()V
    .locals 5

    .line 1
    iget-object v0, p0, Ly5/I1;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a0744

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    new-instance v1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x3

    .line 19
    invoke-direct {v1, v2, v3}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 23
    .line 24
    .line 25
    new-instance v1, Ly5/I1$a;

    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    new-instance v3, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    const v4, 0x7f0d01ba

    .line 37
    .line 38
    .line 39
    invoke-direct {v1, p0, v2, v4, v3}, Ly5/I1$a;-><init>(Ly5/I1;Landroid/content/Context;ILjava/util/List;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 43
    .line 44
    .line 45
    new-instance v1, Ly5/I1$b;

    .line 46
    .line 47
    const/16 v2, 0x10

    .line 48
    .line 49
    invoke-direct {v1, p0, v0, v2}, Ly5/I1$b;-><init>(Ly5/I1;Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, LK6/a;

    .line 60
    .line 61
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    new-instance v2, Ly5/I1$i;

    .line 69
    .line 70
    const v3, 0x7f130080

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v3}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    const-string v4, "2131231347"

    .line 78
    .line 79
    invoke-direct {v2, v3, v4}, Ly5/I1$i;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    new-instance v3, Ly5/D1;

    .line 83
    .line 84
    invoke-direct {v3, p0}, Ly5/D1;-><init>(Ly5/I1;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, v3}, Ly5/I1$i;->d(Ly5/I1$i$a;)Ly5/I1$i;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    new-instance v2, Ly5/I1$i;

    .line 99
    .line 100
    const v3, 0x7f130448

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v3}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    const-string v4, "2131231345"

    .line 108
    .line 109
    invoke-direct {v2, v3, v4}, Ly5/I1$i;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    new-instance v3, Ly5/E1;

    .line 113
    .line 114
    invoke-direct {v3, p0}, Ly5/E1;-><init>(Ly5/I1;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2, v3}, Ly5/I1$i;->d(Ly5/I1$i$a;)Ly5/I1$i;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    new-instance v2, Ly5/I1$i;

    .line 129
    .line 130
    const v3, 0x7f130065

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, v3}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    const-string v4, "2131231340"

    .line 138
    .line 139
    invoke-direct {v2, v3, v4}, Ly5/I1$i;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    new-instance v3, Ly5/F1;

    .line 143
    .line 144
    invoke-direct {v3, p0}, Ly5/F1;-><init>(Ly5/I1;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v2, v3}, Ly5/I1$i;->d(Ly5/I1$i$a;)Ly5/I1$i;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    new-instance v2, Ly5/I1$i;

    .line 159
    .line 160
    const v3, 0x7f130068

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0, v3}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    const-string v4, "2131231341"

    .line 168
    .line 169
    invoke-direct {v2, v3, v4}, Ly5/I1$i;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    new-instance v3, Ly5/G1;

    .line 173
    .line 174
    invoke-direct {v3, p0}, Ly5/G1;-><init>(Ly5/I1;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v2, v3}, Ly5/I1$i;->d(Ly5/I1$i$a;)Ly5/I1$i;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    new-instance v2, Ly5/I1$i;

    .line 189
    .line 190
    const v3, 0x7f130091

    .line 191
    .line 192
    .line 193
    invoke-virtual {p0, v3}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    const-string v4, "2131231342"

    .line 198
    .line 199
    invoke-direct {v2, v3, v4}, Ly5/I1$i;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    new-instance v3, Ly5/n1;

    .line 203
    .line 204
    invoke-direct {v3, p0}, Ly5/n1;-><init>(Ly5/I1;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v2, v3}, Ly5/I1$i;->d(Ly5/I1$i$a;)Ly5/I1$i;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    new-instance v1, Ly5/I1$i;

    .line 219
    .line 220
    const v2, 0x7f130692

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    const-string v3, "2131231344"

    .line 228
    .line 229
    invoke-direct {v1, v2, v3}, Ly5/I1$i;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    new-instance v2, Ly5/o1;

    .line 233
    .line 234
    invoke-direct {v2, p0}, Ly5/o1;-><init>(Ly5/I1;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v1, v2}, Ly5/I1$i;->d(Ly5/I1$i$a;)Ly5/I1$i;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    iget-object v0, p0, Ly5/I1;->a:Landroid/view/View;

    .line 245
    .line 246
    const v1, 0x7f0a0746

    .line 247
    .line 248
    .line 249
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 254
    .line 255
    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 256
    .line 257
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    const/4 v3, 0x1

    .line 262
    const/4 v4, 0x0

    .line 263
    invoke-direct {v1, v2, v3, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 267
    .line 268
    .line 269
    new-instance v1, Ly5/I1$c;

    .line 270
    .line 271
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 272
    .line 273
    .line 274
    move-result-object v2

    .line 275
    new-instance v3, Ljava/util/ArrayList;

    .line 276
    .line 277
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 278
    .line 279
    .line 280
    const v4, 0x7f0d01ce

    .line 281
    .line 282
    .line 283
    invoke-direct {v1, p0, v2, v4, v3}, Ly5/I1$c;-><init>(Ly5/I1;Landroid/content/Context;ILjava/util/List;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 287
    .line 288
    .line 289
    iget-object v0, p0, Ly5/I1;->a:Landroid/view/View;

    .line 290
    .line 291
    const v1, 0x7f0a0447

    .line 292
    .line 293
    .line 294
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    if-eqz v0, :cond_0

    .line 299
    .line 300
    new-instance v1, Ly5/p1;

    .line 301
    .line 302
    invoke-direct {v1, p0}, Ly5/p1;-><init>(Ly5/I1;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 306
    .line 307
    .line 308
    :cond_0
    iget-object v0, p0, Ly5/I1;->a:Landroid/view/View;

    .line 309
    .line 310
    const v1, 0x7f0a0826

    .line 311
    .line 312
    .line 313
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    check-cast v0, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 318
    .line 319
    iput-object v0, p0, Ly5/I1;->b:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 320
    .line 321
    new-instance v1, Ly5/q1;

    .line 322
    .line 323
    invoke-direct {v1, p0}, Ly5/q1;-><init>(Ly5/I1;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;)V

    .line 327
    .line 328
    .line 329
    invoke-direct {p0}, Ly5/I1;->j2()V

    .line 330
    .line 331
    .line 332
    return-void
.end method

.method private synthetic u2(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ly5/I1;->M2(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic w1()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/I1;->b:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public static synthetic y1(Ly5/I1;Ly5/I1$i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ly5/I1;->l2(Ly5/I1$i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y2(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(Ly5/I1;Ly4/d;Landroid/app/Activity;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Ly5/I1;->x2(Ly4/d;Landroid/app/Activity;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z2(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic A2(Landroid/widget/EditText;Landroid/app/Activity;Landroid/widget/TextView;LP6/A;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result p5

    .line 13
    if-eqz p5, :cond_0

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const p3, 0x7f130338

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-static {p1}, Lcom/auraudio/music/tools/StringUtilities;->containsEmoji(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result p5

    .line 34
    if-eqz p5, :cond_1

    .line 35
    .line 36
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const p3, 0x7f130518

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_1
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 52
    .line 53
    .line 54
    move-result-object p5

    .line 55
    invoke-virtual {p5}, Lu4/b;->o()Ly4/c;

    .line 56
    .line 57
    .line 58
    move-result-object p5

    .line 59
    if-eqz p5, :cond_2

    .line 60
    .line 61
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 62
    .line 63
    .line 64
    move-result-object p5

    .line 65
    invoke-virtual {p5}, Lu4/b;->o()Ly4/c;

    .line 66
    .line 67
    .line 68
    move-result-object p5

    .line 69
    invoke-virtual {p5}, Ly4/c;->e()Ly4/u;

    .line 70
    .line 71
    .line 72
    move-result-object p5

    .line 73
    if-eqz p5, :cond_2

    .line 74
    .line 75
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 76
    .line 77
    .line 78
    move-result-object p5

    .line 79
    invoke-virtual {p5}, Lu4/b;->o()Ly4/c;

    .line 80
    .line 81
    .line 82
    move-result-object p5

    .line 83
    invoke-virtual {p5}, Ly4/c;->e()Ly4/u;

    .line 84
    .line 85
    .line 86
    move-result-object p5

    .line 87
    invoke-virtual {p5}, Ly4/u;->f()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p5

    .line 91
    goto :goto_0

    .line 92
    :cond_2
    const/4 p5, 0x0

    .line 93
    :goto_0
    if-nez p5, :cond_3

    .line 94
    .line 95
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    new-instance p2, Ly5/I1$f;

    .line 100
    .line 101
    invoke-direct {p2, p0, p3}, Ly5/I1$f;-><init>(Ly5/I1;Landroid/widget/TextView;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, p2}, Lu4/b;->f(Lu4/b$E;)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_3
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 109
    .line 110
    .line 111
    move-result-object p3

    .line 112
    new-instance v0, Ly5/I1$g;

    .line 113
    .line 114
    invoke-direct {v0, p0, p2}, Ly5/I1$g;-><init>(Ly5/I1;Landroid/app/Activity;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p3, p1, p5, v0}, Lu4/b;->d(Ljava/lang/String;Ljava/lang/String;Lu4/b$G;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p4}, LP6/A;->cancel()V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method public final synthetic C2()V
    .locals 2

    .line 1
    invoke-static {}, Lw5/b;->f()Lw5/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ly5/I1$d;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Ly5/I1$d;-><init>(Ly5/I1;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lw5/b;->r(Lu4/a;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final synthetic D2(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-interface {p1, p5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    const p3, 0x7f130460

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p3}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p3

    .line 18
    if-eqz p3, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Ly5/I1;->L2(Landroid/app/Activity;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const p3, 0x7f13068d

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p3}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-static {}, Lx5/a;->j()Lx5/a;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Lx5/a;->b()Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 48
    .line 49
    .line 50
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    new-instance p3, Ly5/r1;

    .line 63
    .line 64
    invoke-direct {p3, p0}, Ly5/r1;-><init>(Ly5/I1;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, p3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    :goto_0
    invoke-virtual {p2}, LP6/A;->dismiss()V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final synthetic F2(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/I1;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a0746

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    new-instance v1, Ly5/v1;

    .line 19
    .line 20
    invoke-direct {v1, v0, p1}, Ly5/v1;-><init>(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final synthetic G2(Ljava/util/List;Ly4/d;ILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-interface {p1, p7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    const p5, 0x7f1301de

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p5}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p5

    .line 14
    invoke-virtual {p5, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    new-instance p5, Ly5/C1;

    .line 23
    .line 24
    invoke-direct {p5, p0, p3}, Ly5/C1;-><init>(Ly5/I1;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1, p2, p5}, Ly5/I1;->K2(Landroid/app/Activity;Ly4/d;Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {p4}, LP6/A;->dismiss()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public H0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public I2()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/I1;->c:Lz5/g1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lz5/g1;->updateDatas()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public J2()V
    .locals 5

    .line 1
    iget-object v0, p0, Ly5/I1;->a:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const v1, 0x7f0a08f5

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/TextView;

    .line 13
    .line 14
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Lu4/b;->l()Lv4/b;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1}, Lv4/b;->r()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const-string v1, ""

    .line 30
    .line 31
    :goto_0
    if-eqz v0, :cond_1

    .line 32
    .line 33
    new-instance v2, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v3, "Jellyfin ("

    .line 39
    .line 40
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    new-instance v3, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string v4, "songsCount_"

    .line 49
    .line 50
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    const-string v3, "0"

    .line 61
    .line 62
    invoke-static {v1, v3}, LA5/a;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v1, ")"

    .line 70
    .line 71
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 79
    .line 80
    .line 81
    :cond_1
    return-void
.end method

.method public final K2(Landroid/app/Activity;Ly4/d;Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    new-instance p3, LP6/A;

    .line 2
    .line 3
    const v0, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x60

    .line 7
    .line 8
    invoke-direct {p3, p1, v0, v1}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p3, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v0, 0x7f0d00ca

    .line 16
    .line 17
    .line 18
    invoke-virtual {p3, v0}, LP6/A;->o(I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p3, LP6/A;->f:Landroid/widget/TextView;

    .line 22
    .line 23
    const v1, 0x7f1306da

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3}, LP6/A;->s()Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {p3}, LP6/A;->s()Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const v1, 0x7f0a092c

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Landroid/widget/TextView;

    .line 51
    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    const v1, 0x7f130260

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    :cond_0
    iget-object v0, p3, LP6/A;->c:Landroid/widget/TextView;

    .line 65
    .line 66
    new-instance v1, Ly5/w1;

    .line 67
    .line 68
    invoke-direct {v1, p0, p2, p1, p3}, Ly5/w1;-><init>(Ly5/I1;Ly4/d;Landroid/app/Activity;LP6/A;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p3, LP6/A;->d:Landroid/widget/TextView;

    .line 75
    .line 76
    new-instance p2, Ly5/y1;

    .line 77
    .line 78
    invoke-direct {p2, p3}, Ly5/y1;-><init>(LP6/A;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p3}, LP6/A;->show()V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public final L2(Landroid/app/Activity;)V
    .locals 10

    .line 1
    new-instance v6, LP6/A;

    .line 2
    .line 3
    const v0, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x60

    .line 7
    .line 8
    invoke-direct {v6, p1, v0, v1}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {v6, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v0, 0x7f0d00c9

    .line 16
    .line 17
    .line 18
    invoke-virtual {v6, v0}, LP6/A;->o(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v6}, LP6/A;->s()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const v1, 0x7f0a02bf

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    move-object v7, v0

    .line 33
    check-cast v7, Landroid/widget/EditText;

    .line 34
    .line 35
    const v0, 0x7f130338

    .line 36
    .line 37
    .line 38
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v7, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v6}, LP6/A;->s()Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const v1, 0x7f0a0923

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Landroid/widget/TextView;

    .line 57
    .line 58
    invoke-virtual {v6}, LP6/A;->s()Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const v2, 0x7f0a0946

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Landroid/widget/TextView;

    .line 70
    .line 71
    const-string v2, "40"

    .line 72
    .line 73
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, v6, LP6/A;->f:Landroid/widget/TextView;

    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    const v3, 0x7f130460

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 90
    .line 91
    .line 92
    iget-object v1, v6, LP6/A;->d:Landroid/widget/TextView;

    .line 93
    .line 94
    iget-object v8, v6, LP6/A;->c:Landroid/widget/TextView;

    .line 95
    .line 96
    new-instance v2, Ly5/I1$e;

    .line 97
    .line 98
    invoke-direct {v2, p0, v7, v0, p1}, Ly5/I1$e;-><init>(Ly5/I1;Landroid/widget/EditText;Landroid/widget/TextView;Landroid/app/Activity;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v7, v2}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 102
    .line 103
    .line 104
    new-instance v0, Ly5/s1;

    .line 105
    .line 106
    invoke-direct {v0, v6}, Ly5/s1;-><init>(LP6/A;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 110
    .line 111
    .line 112
    new-instance v9, Ly5/t1;

    .line 113
    .line 114
    move-object v0, v9

    .line 115
    move-object v1, p0

    .line 116
    move-object v2, v7

    .line 117
    move-object v3, p1

    .line 118
    move-object v4, v8

    .line 119
    move-object v5, v6

    .line 120
    invoke-direct/range {v0 .. v5}, Ly5/t1;-><init>(Ly5/I1;Landroid/widget/EditText;Landroid/app/Activity;Landroid/widget/TextView;LP6/A;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v8, v9}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v6}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    const/4 v0, 0x5

    .line 131
    invoke-virtual {p1, v0}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 132
    .line 133
    .line 134
    new-instance p1, Landroid/os/Handler;

    .line 135
    .line 136
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 141
    .line 142
    .line 143
    new-instance v0, Ly5/u1;

    .line 144
    .line 145
    invoke-direct {v0, v7, v6}, Ly5/u1;-><init>(Landroid/widget/EditText;LP6/A;)V

    .line 146
    .line 147
    .line 148
    const-wide/16 v1, 0x1f4

    .line 149
    .line 150
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 151
    .line 152
    .line 153
    invoke-virtual {v6}, LP6/A;->show()V

    .line 154
    .line 155
    .line 156
    return-void
.end method

.method public final M2(Landroid/content/Context;)V
    .locals 6

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f14016a

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x62

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v2, 0x7f0d00e5

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 22
    .line 23
    .line 24
    new-instance v2, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    const v3, 0x7f130460

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v3}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    const v3, 0x7f13068d

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v3}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    const v4, 0x7f0a0258

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Landroid/widget/ListView;

    .line 61
    .line 62
    iget-object v4, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 63
    .line 64
    const-string v5, "Jellyfin"

    .line 65
    .line 66
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    new-instance v4, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 70
    .line 71
    const/4 v5, 0x0

    .line 72
    invoke-direct {v4, p1, v2, v5, v1}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3, v4}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 76
    .line 77
    .line 78
    new-instance p1, Ly5/B1;

    .line 79
    .line 80
    invoke-direct {p1, p0, v2, v0}, Ly5/B1;-><init>(Ly5/I1;Ljava/util/List;LP6/A;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, LP6/A;->show()V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public final N2(Landroid/content/Context;Ly4/d;I)V
    .locals 8

    .line 1
    new-instance v6, LP6/A;

    .line 2
    .line 3
    const v0, 0x7f14016a

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x62

    .line 7
    .line 8
    invoke-direct {v6, p1, v0, v1}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {v6, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0d00e5

    .line 16
    .line 17
    .line 18
    invoke-virtual {v6, v1}, LP6/A;->m(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v6, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 22
    .line 23
    .line 24
    new-instance v2, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    const v1, 0x7f1301de

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    invoke-virtual {v6}, LP6/A;->s()Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const v3, 0x7f0a0258

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    move-object v7, v1

    .line 51
    check-cast v7, Landroid/widget/ListView;

    .line 52
    .line 53
    iget-object v1, v6, LP6/A;->f:Landroid/widget/TextView;

    .line 54
    .line 55
    invoke-virtual {p2}, Ly4/d;->getName()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 60
    .line 61
    .line 62
    new-instance v1, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 63
    .line 64
    const/4 v3, 0x0

    .line 65
    invoke-direct {v1, p1, v2, v3, v0}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v7, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 69
    .line 70
    .line 71
    new-instance p1, Ly5/z1;

    .line 72
    .line 73
    move-object v0, p1

    .line 74
    move-object v1, p0

    .line 75
    move-object v3, p2

    .line 76
    move v4, p3

    .line 77
    move-object v5, v6

    .line 78
    invoke-direct/range {v0 .. v5}, Ly5/z1;-><init>(Ly5/I1;Ljava/util/List;Ly4/d;ILP6/A;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v7, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v6}, LP6/A;->show()V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public X(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/I1;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a0746

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public a(Z)V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Ly5/x1;

    .line 12
    .line 13
    invoke-direct {v1, p0, p1}, Ly5/x1;-><init>(Ly5/I1;Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    :goto_0
    return-void
.end method

.method public c(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ly4/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly5/I1;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a0746

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, LK6/a;

    .line 17
    .line 18
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p1}, LK6/b;->addData(Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, Ly5/I1;->i2()V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    invoke-virtual {p0, p1}, Ly5/I1;->a(Z)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Ly5/I1;->J2()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public d()Landroid/view/View;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/I1;->c:Lz5/g1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Lz5/g1;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final synthetic l2(Ly5/I1$i;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f130080

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-class v1, Ly5/J3;

    .line 13
    .line 14
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/jellyfin/activity/StreamFragmentActivity;->y3(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public lazyFetchData()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->lazyFetchData()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ly5/I1;->c:Lz5/g1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lz5/g1;->updateDatas()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final synthetic m2()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/I1;->c:Lz5/g1;

    .line 2
    .line 3
    invoke-interface {v0}, Lz5/g1;->updateDatas()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ly5/I1;->J2()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic n2(Ly5/I1$i;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f130633

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-class v1, Ly5/C0;

    .line 13
    .line 14
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/jellyfin/activity/StreamFragmentActivity;->y3(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final synthetic o2(Ly5/I1$i;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f130365

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1, v0}, Lcom/auraudio/music/jellyfin/activity/StreamDetailActivity;->C3(Landroid/content/Context;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/ui/fragment/L0;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const p3, 0x7f0d0177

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
    iput-object p1, p0, Ly5/I1;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0}, Ly5/I1;->k2()V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lz5/r1;

    .line 15
    .line 16
    invoke-direct {p1}, Lz5/r1;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Ly5/I1;->c:Lz5/g1;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-interface {p1, p0, p2}, Lz5/g1;->a(Lz5/g1$a;Landroid/app/Activity;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Ly5/I1;->a:Landroid/view/View;

    .line 29
    .line 30
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ly5/I1;->c:Lz5/g1;

    .line 5
    .line 6
    invoke-interface {v0}, Lz5/g1;->onDestroy()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ly5/I1;->c:Lz5/g1;

    .line 5
    .line 6
    invoke-interface {v0}, Lz5/g1;->onDestroy()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ly5/I1;->c:Lz5/g1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lz5/g1;->onHiddenChanged(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    if-nez p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Ly5/I1;->J2()V

    .line 14
    .line 15
    .line 16
    :cond_1
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onPause()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Ly5/I1;->onHiddenChanged(Z)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ly5/I1;->J2()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic p2(Ly5/I1$i;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f130065

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-class v1, Ly5/s;

    .line 13
    .line 14
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/jellyfin/activity/StreamFragmentActivity;->y3(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final synthetic q2(Ly5/I1$i;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f130068

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-class v1, Ly5/f;

    .line 13
    .line 14
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/jellyfin/activity/StreamFragmentActivity;->y3(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final synthetic r2(Ly5/I1$i;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f130091

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-class v1, Ly5/T;

    .line 13
    .line 14
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/jellyfin/activity/StreamFragmentActivity;->y3(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final synthetic s2(Ly5/I1$i;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f1302d1

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1, v0}, Lcom/auraudio/music/jellyfin/activity/StreamDetailActivity;->C3(Landroid/content/Context;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public bridge synthetic t()Landroid/app/Activity;
    .locals 1
    .annotation build Lf/Q;
    .end annotation

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final synthetic t2(Ly5/I1$i;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f130692

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-class v1, Ly5/a1;

    .line 13
    .line 14
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/jellyfin/activity/StreamFragmentActivity;->y3(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public updateUI()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/I1;->a:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const v1, 0x7f0a0746

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, LK6/a;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final synthetic v2(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Ly5/I1;->b:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, Ly5/I1;->d:Ljava/lang/Runnable;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v0, p0, Ly5/I1;->d:Ljava/lang/Runnable;

    .line 30
    .line 31
    const-wide/16 v1, 0x1388

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final synthetic w2()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/L0;->showLoaddingDialog(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final synthetic x2(Ly4/d;Landroid/app/Activity;LP6/A;Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p4, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v0, Ly5/m1;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Ly5/m1;-><init>(Ly5/I1;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p4, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 12
    .line 13
    .line 14
    move-result-object p4

    .line 15
    invoke-virtual {p1}, Ly4/d;->getId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v0, Ly5/I1$h;

    .line 20
    .line 21
    invoke-direct {v0, p0, p2}, Ly5/I1$h;-><init>(Ly5/I1;Landroid/app/Activity;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p4, p1, v0}, Lu4/b;->e(Ljava/lang/String;Lu4/b$G;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p3}, LP6/A;->dismiss()V

    .line 28
    .line 29
    .line 30
    return-void
.end method
