.class public LM6/Y1;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/Y1$f;,
        LM6/Y1$g;,
        LM6/Y1$e;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:LM6/Y1$f;

.field public c:Ljava/lang/String;

.field public d:Z

.field public e:Z

.field public f:Landroid/widget/ProgressBar;

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public h:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

.field public i:Z

.field public j:I

.field public k:I

.field public l:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public m:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistInfoBean;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, LM6/Y1;->c:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, LM6/Y1;->d:Z

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-boolean v1, p0, LM6/Y1;->e:Z

    .line 13
    .line 14
    new-instance v2, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v2, p0, LM6/Y1;->g:Ljava/util/List;

    .line 20
    .line 21
    iput-boolean v1, p0, LM6/Y1;->i:Z

    .line 22
    .line 23
    const/16 v1, 0x14

    .line 24
    .line 25
    iput v1, p0, LM6/Y1;->j:I

    .line 26
    .line 27
    iput v0, p0, LM6/Y1;->k:I

    .line 28
    .line 29
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, LM6/Y1;->m:Ljava/util/Map;

    .line 35
    .line 36
    return-void
.end method

.method public static synthetic A1(LM6/Y1;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LM6/Y1;->i:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic B1(LM6/Y1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/Y1;->h:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C1(LM6/Y1;Ljava/util/List;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM6/Y1;->b2(Ljava/util/List;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E1(LM6/Y1;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;
    .locals 0

    .line 1
    iput-object p1, p0, LM6/Y1;->h:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic F1(LM6/Y1;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM6/Y1;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G1(LM6/Y1;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistInfoBean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/Y1;->X1(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistInfoBean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H1(LM6/Y1;)LM6/Y1$f;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/Y1;->b:LM6/Y1$f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M1(LM6/Y1;)I
    .locals 0

    .line 1
    iget p0, p0, LM6/Y1;->j:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic N1(LM6/Y1;I)I
    .locals 0

    .line 1
    iput p1, p0, LM6/Y1;->k:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic O1(LM6/Y1;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/Y1;->W1(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic P1(LM6/Y1;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/Y1;->f:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic Q1(LM6/Y1;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/Y1;->m:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic S1(LM6/Y1;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/Y1;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method private T1(Ljava/lang/String;)Landroid/widget/ImageView;
    .locals 2

    .line 1
    new-instance v0, Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p0}, LI2/l;->L(Landroidx/fragment/app/Fragment;)LI2/q;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    sget-object v1, LO2/c;->f:LO2/c;

    .line 23
    .line 24
    invoke-virtual {p1, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v1, LM6/Y1$d;

    .line 29
    .line 30
    invoke-direct {v1, p0, v0}, LM6/Y1$d;-><init>(LM6/Y1;Landroid/widget/ImageView;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method private U1()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "window"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/view/WindowManager;

    .line 12
    .line 13
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    div-int/lit16 v0, v0, 0x1c2

    .line 22
    .line 23
    const/4 v1, 0x2

    .line 24
    if-ge v0, v1, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x2

    .line 27
    :cond_0
    return v0
.end method

.method private synthetic V1()Z
    .locals 1

    .line 1
    invoke-direct {p0}, LM6/Y1;->Z1()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    return v0
.end method

.method private W1(Z)V
    .locals 11

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput p1, p0, LM6/Y1;->k:I

    .line 5
    .line 6
    iget-object p1, p0, LM6/Y1;->f:Landroid/widget/ProgressBar;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LM6/Y1;->m:Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v2, p0, LM6/Y1;->c:Ljava/lang/String;

    .line 22
    .line 23
    iget v8, p0, LM6/Y1;->j:I

    .line 24
    .line 25
    iget v9, p0, LM6/Y1;->k:I

    .line 26
    .line 27
    new-instance v10, LM6/Y1$c;

    .line 28
    .line 29
    invoke-direct {v10, p0}, LM6/Y1$c;-><init>(LM6/Y1;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "playlist"

    .line 33
    .line 34
    const-string v3, "S"

    .line 35
    .line 36
    const-string v4, ""

    .line 37
    .line 38
    const-string v5, ""

    .line 39
    .line 40
    const-string v6, ""

    .line 41
    .line 42
    const-string v7, ""

    .line 43
    .line 44
    invoke-virtual/range {v0 .. v10}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method private Z1()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LM6/Y1;->e:Z

    .line 3
    .line 4
    iget-object v0, p0, LM6/Y1;->c:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    invoke-direct {p0, v0}, LM6/Y1;->W1(Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private a2()V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Landroid/os/Looper;->prepare()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catch_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 6
    .line 7
    const-string v1, "tag-n debug 5-24  ########### Looper is running ###########"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    invoke-static {}, Landroid/os/Looper;->myQueue()Landroid/os/MessageQueue;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, LM6/X1;

    .line 17
    .line 18
    invoke-direct {v1, p0}, LM6/X1;-><init>(LM6/Y1;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/os/MessageQueue;->addIdleHandler(Landroid/os/MessageQueue$IdleHandler;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private b2(Ljava/util/List;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistInfoBean;",
            ">;",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM6/Y1;->f:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    iget-object p2, p0, LM6/Y1;->a:Landroid/widget/TextView;

    .line 17
    .line 18
    const v0, 0x7f1305dd

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(I)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, LM6/Y1;->a:Landroid/widget/TextView;

    .line 26
    .line 27
    const v1, 0x7f130648

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCount()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    const/4 v2, 0x2

    .line 43
    new-array v2, v2, [Ljava/lang/Object;

    .line 44
    .line 45
    const-string v3, "\u6b4c\u5355"

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    aput-object v3, v2, v4

    .line 49
    .line 50
    const/4 v3, 0x1

    .line 51
    aput-object p2, v2, v3

    .line 52
    .line 53
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    iget-object p2, p0, LM6/Y1;->b:LM6/Y1$f;

    .line 61
    .line 62
    invoke-static {p2, p1}, LM6/Y1$f;->c(LM6/Y1$f;Ljava/util/List;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-static {p0}, LI2/l;->L(Landroidx/fragment/app/Fragment;)LI2/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const v0, 0x7f08048f

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 4

    .line 1
    const v0, 0x7f0a0962

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->$(Landroid/view/View;I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object v0, p0, LM6/Y1;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f0a04a0

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->$(Landroid/view/View;I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 20
    .line 21
    iput-object v0, p0, LM6/Y1;->l:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 22
    .line 23
    new-instance v0, LM6/Y1$f;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, p0, v1}, LM6/Y1$f;-><init>(LM6/Y1;Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, LM6/Y1;->b:LM6/Y1$f;

    .line 33
    .line 34
    iget-object v0, p0, LM6/Y1;->l:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 35
    .line 36
    new-instance v1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 37
    .line 38
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-direct {p0}, LM6/Y1;->U1()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    invoke-direct {v1, v2, v3}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, LM6/Y1;->l:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 53
    .line 54
    iget-object v1, p0, LM6/Y1;->b:LM6/Y1$f;

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, LM6/Y1;->b:LM6/Y1$f;

    .line 60
    .line 61
    new-instance v1, LM6/Y1$a;

    .line 62
    .line 63
    invoke-direct {v1, p0}, LM6/Y1$a;-><init>(LM6/Y1;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, LM6/Y1$f;->setOnItemClickListener(LM6/Y1$g;)V

    .line 67
    .line 68
    .line 69
    const v0, 0x7f0a06b6

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->$(Landroid/view/View;I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Landroid/widget/ProgressBar;

    .line 77
    .line 78
    iput-object p1, p0, LM6/Y1;->f:Landroid/widget/ProgressBar;

    .line 79
    .line 80
    iget-object p1, p0, LM6/Y1;->l:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 81
    .line 82
    new-instance v0, LM6/Y1$b;

    .line 83
    .line 84
    invoke-direct {v0, p0}, LM6/Y1$b;-><init>(LM6/Y1;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method private registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public static synthetic y1(LM6/Y1;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/Y1;->V1()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic z1(LM6/Y1;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LM6/Y1;->i:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public final X1(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistInfoBean;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistInfoBean;->getId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "id"

    .line 17
    .line 18
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string v1, "name"

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistInfoBean;->getTitle()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const p2, 0x7f0d029e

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
    invoke-direct {p0, p1}, LM6/Y1;->initUI(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, LM6/Y1;->registerEventBus()V

    .line 13
    .line 14
    .line 15
    return-object p1
.end method

.method public onDestroyView()V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/Y1;->unregisterEventBus()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onEvent(LH4/h;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, LH4/h;->d()I

    move-result v0

    const/16 v1, 0xd

    if-eq v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p1}, LH4/h;->c()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, LM6/Y1;->c:Ljava/lang/String;

    .line 3
    iget-boolean p1, p0, LM6/Y1;->d:Z

    if-nez p1, :cond_1

    .line 4
    invoke-direct {p0}, LM6/Y1;->a2()V

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, LM6/Y1;->e:Z

    :goto_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->BACKGROUND:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 6
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, LM6/Y1;->e:Z

    :cond_0
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LM6/Y1;->d:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-boolean p1, p0, LM6/Y1;->e:Z

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-direct {p0}, LM6/Y1;->a2()V

    .line 14
    .line 15
    .line 16
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void
.end method

.method public updateUIForCall()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/Y1;->b:LM6/Y1$f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
