.class public Lcom/auraudio/music/onlinesource/sonyhires/a;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Li6/a$d;
.implements Li6/c$c;
.implements Li6/b$c;
.implements Li6/e$d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/a$g;,
        Lcom/auraudio/music/onlinesource/sonyhires/a$i;,
        Lcom/auraudio/music/onlinesource/sonyhires/a$h;
    }
.end annotation


# static fields
.field public static final b2:Ljava/lang/String; = "SonyHiResDownMallFragme"


# instance fields
.field public C:Landroid/widget/LinearLayout;

.field public C1:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

.field public D:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;"
        }
    .end annotation
.end field

.field public E:Landroid/widget/TextView;

.field public H:Landroid/widget/TextView;

.field public I:Landroid/widget/TextView;

.field public I1:Z

.field public K:Landroid/widget/TextView;

.field public L:Landroid/widget/TextView;

.field public M:Landroid/widget/TextView;

.field public O:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public Q:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public T:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public T1:Landroidx/recyclerview/widget/GridLayoutManager;

.field public V1:I

.field public X:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public Y:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public Z:Li6/a;

.field public a:Landroid/view/View;

.field public b:Lcom/youth/banner/Banner;

.field public b1:Li6/b;

.field public c:Z

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;",
            ">;"
        }
    .end annotation
.end field

.field public e:Landroidx/core/widget/NestedScrollView;

.field public f:Landroid/content/Context;

.field public g:Lcom/auraudio/music/widget/m;

.field public g1:Li6/e;

.field public h:Z

.field public h1:Li6/f;

.field public i:Z

.field public j:Landroid/widget/RelativeLayout;

.field public k:Landroid/widget/ProgressBar;

.field public k0:Li6/a;

.field public k1:Landroid/widget/LinearLayout;

.field public l:Landroid/widget/TextView;

.field public m:Landroid/widget/TextView;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/RelativeLayout;

.field public p:Landroid/widget/RelativeLayout;

.field public p1:Landroid/widget/LinearLayout;

.field public q:Landroid/widget/LinearLayout;

.field public q1:Landroid/widget/LinearLayout;

.field public r:Landroid/widget/LinearLayout;

.field public s:Landroid/widget/LinearLayout;

.field public t:Landroid/widget/LinearLayout;

.field public u:Landroid/widget/LinearLayout;

.field public v:Landroid/widget/LinearLayout;

.field public w:Landroid/widget/LinearLayout;

.field public x:Landroid/widget/LinearLayout;

.field public x1:Landroid/widget/LinearLayout;

.field public y:Landroid/widget/LinearLayout;

.field public y1:Landroid/widget/LinearLayout;

.field public z:Landroid/widget/LinearLayout;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->c:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->h:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->i:Z

    .line 11
    .line 12
    sget v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_LOCAL:I

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->V1:I

    .line 15
    .line 16
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/onlinesource/sonyhires/a;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->k:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B1(Lcom/auraudio/music/onlinesource/sonyhires/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/L0;->dismissLoaddingDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C1(Lcom/auraudio/music/onlinesource/sonyhires/a;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->c:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic E1(Lcom/auraudio/music/onlinesource/sonyhires/a;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->r2(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F1(Lcom/auraudio/music/onlinesource/sonyhires/a;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G1(Lcom/auraudio/music/onlinesource/sonyhires/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->D:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H1(Lcom/auraudio/music/onlinesource/sonyhires/a;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/a;->o2(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M1(Lcom/auraudio/music/onlinesource/sonyhires/a;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->n2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic N1(Lcom/auraudio/music/onlinesource/sonyhires/a;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->p2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic O1(Lcom/auraudio/music/onlinesource/sonyhires/a;)Lcom/youth/banner/Banner;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->b:Lcom/youth/banner/Banner;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P1(Lcom/auraudio/music/onlinesource/sonyhires/a;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->I1:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic Q1(Lcom/auraudio/music/onlinesource/sonyhires/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic S1(Lcom/auraudio/music/onlinesource/sonyhires/a;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic T1(Lcom/auraudio/music/onlinesource/sonyhires/a;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->s2(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic U1(Lcom/auraudio/music/onlinesource/sonyhires/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/L0;->dismissLoaddingDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic V1(Lcom/auraudio/music/onlinesource/sonyhires/a;)Landroidx/core/widget/NestedScrollView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->e:Landroidx/core/widget/NestedScrollView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic W1(Lcom/auraudio/music/onlinesource/sonyhires/a;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->h:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic X1(Lcom/auraudio/music/onlinesource/sonyhires/a;)Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->C1:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic Z1(Lcom/auraudio/music/onlinesource/sonyhires/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->j2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const v0, 0x7f080492

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, LI2/b;->y0(I)LI2/b;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1, p2}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private g2()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v0, :cond_5

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_5

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->getHiByLinkButtonState(Landroid/content/Context;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->j:Landroid/widget/RelativeLayout;

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    return v2

    .line 40
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->d:Ljava/util/List;

    .line 49
    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->j2()V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->j:Landroid/widget/RelativeLayout;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 62
    .line 63
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->d:Ljava/util/List;

    .line 67
    .line 68
    if-nez v0, :cond_3

    .line 69
    .line 70
    sget v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_LOCAL:I

    .line 71
    .line 72
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->V1:I

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    iget-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->h:Z

    .line 76
    .line 77
    if-nez v0, :cond_4

    .line 78
    .line 79
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->SONY_SOURCE:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_4

    .line 94
    .line 95
    sget v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_NETWORK:I

    .line 96
    .line 97
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->V1:I

    .line 98
    .line 99
    :cond_4
    :goto_0
    return v2

    .line 100
    :cond_5
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->j:Landroid/widget/RelativeLayout;

    .line 101
    .line 102
    const/4 v3, 0x1

    .line 103
    if-nez v0, :cond_6

    .line 104
    .line 105
    return v3

    .line 106
    :cond_6
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->l:Landroid/widget/TextView;

    .line 110
    .line 111
    const v2, 0x7f13030e

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(I)V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 118
    .line 119
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 120
    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->m:Landroid/widget/TextView;

    .line 123
    .line 124
    const/4 v1, 0x4

    .line 125
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 126
    .line 127
    .line 128
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->n:Landroid/widget/TextView;

    .line 129
    .line 130
    if-eqz v0, :cond_7

    .line 131
    .line 132
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 133
    .line 134
    .line 135
    :cond_7
    return v3
.end method

.method public static getHiByLinkButtonState(Landroid/content/Context;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "HIBYLINK_OPEN_STATE"

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v1, v2, p0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const-string v4, "HL_SERVER_START"

    .line 21
    .line 22
    invoke-virtual {v2, v4, p0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-nez v1, :cond_2

    .line 27
    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    :cond_2
    :goto_0
    return v0
.end method

.method private initView(Landroid/view/View;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->c2(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->b2(Landroid/view/View;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->e2(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    const v0, 0x7f0a0738

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/core/widget/NestedScrollView;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->e:Landroidx/core/widget/NestedScrollView;

    .line 20
    .line 21
    const v0, 0x7f0a03b9

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/widget/LinearLayout;

    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 31
    .line 32
    const v0, 0x7f0a0624

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 40
    .line 41
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->j:Landroid/widget/RelativeLayout;

    .line 42
    .line 43
    const v0, 0x7f0a05ed

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Landroid/widget/ProgressBar;

    .line 51
    .line 52
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->k:Landroid/widget/ProgressBar;

    .line 53
    .line 54
    const v0, 0x7f0a0625

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Landroid/widget/TextView;

    .line 62
    .line 63
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->l:Landroid/widget/TextView;

    .line 64
    .line 65
    const v0, 0x7f0a0601

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Landroid/widget/TextView;

    .line 73
    .line 74
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->m:Landroid/widget/TextView;

    .line 75
    .line 76
    const v0, 0x7f0a0626

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Landroid/widget/TextView;

    .line 84
    .line 85
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->n:Landroid/widget/TextView;

    .line 86
    .line 87
    const v0, 0x7f0a0628

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 95
    .line 96
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->o:Landroid/widget/RelativeLayout;

    .line 97
    .line 98
    const/4 v1, 0x0

    .line 99
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->j:Landroid/widget/RelativeLayout;

    .line 103
    .line 104
    const/16 v1, 0x8

    .line 105
    .line 106
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->k:Landroid/widget/ProgressBar;

    .line 110
    .line 111
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 112
    .line 113
    .line 114
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->k:Landroid/widget/ProgressBar;

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 121
    .line 122
    .line 123
    const v0, 0x7f0a0269

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Landroid/widget/LinearLayout;

    .line 131
    .line 132
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->r:Landroid/widget/LinearLayout;

    .line 133
    .line 134
    const v0, 0x7f0a06c1

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 142
    .line 143
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 144
    .line 145
    .line 146
    const v0, 0x7f0a0278

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 154
    .line 155
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 156
    .line 157
    .line 158
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getExclusiveResourceList()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->f2()Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->i:Z

    .line 170
    .line 171
    const v0, 0x7f0a0826

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    check-cast p1, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 179
    .line 180
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->C1:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 181
    .line 182
    new-instance v0, Lh6/p;

    .line 183
    .line 184
    invoke-direct {v0, p0}, Lh6/p;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/a;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p1, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;)V

    .line 188
    .line 189
    .line 190
    return-void
.end method

.method private j2()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->j:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->k:Landroid/widget/ProgressBar;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->l:Landroid/widget/TextView;

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    const v1, 0x7f130452

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 37
    .line 38
    .line 39
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->m:Landroid/widget/TextView;

    .line 40
    .line 41
    if-eqz v0, :cond_4

    .line 42
    .line 43
    const v1, 0x7f130453

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->m:Landroid/widget/TextView;

    .line 54
    .line 55
    if-eqz v0, :cond_5

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->n:Landroid/widget/TextView;

    .line 61
    .line 62
    if-eqz v0, :cond_6

    .line 63
    .line 64
    const v1, 0x7f130165

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 72
    .line 73
    .line 74
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->n:Landroid/widget/TextView;

    .line 75
    .line 76
    if-eqz v0, :cond_7

    .line 77
    .line 78
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 79
    .line 80
    .line 81
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->n:Landroid/widget/TextView;

    .line 82
    .line 83
    if-eqz v0, :cond_8

    .line 84
    .line 85
    new-instance v1, Lh6/o;

    .line 86
    .line 87
    invoke-direct {v1, p0}, Lh6/o;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/a;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 91
    .line 92
    .line 93
    :cond_8
    return-void
.end method

.method private k2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->j:Landroid/widget/RelativeLayout;

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private p2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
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
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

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
    const-string v1, "icon"

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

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

.method private updateUI()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->j2()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->k2()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->g2()Z

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->f2()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->i:Z

    .line 24
    .line 25
    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/music/onlinesource/sonyhires/a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->i2(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z1(Lcom/auraudio/music/onlinesource/sonyhires/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->h2()V

    return-void
.end method


# virtual methods
.method public final a2(ILjava/lang/String;)Landroid/text/SpannableStringBuilder;
    .locals 3

    .line 1
    new-instance v0, Landroid/text/SpannableStringBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    const/4 p2, 0x3

    .line 7
    if-ge p1, p2, :cond_0

    .line 8
    .line 9
    new-instance p1, Landroid/text/style/ForegroundColorSpan;

    .line 10
    .line 11
    const-string p2, "#ff0000"

    .line 12
    .line 13
    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    invoke-direct {p1, p2}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 18
    .line 19
    .line 20
    const/4 p2, 0x6

    .line 21
    const/16 v1, 0x21

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-virtual {v0, p1, v2, p2, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-object v0
.end method

.method public final b2(Landroid/view/View;)V
    .locals 6

    .line 1
    const v0, 0x7f0a00b3

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/LinearLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->C:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    const v0, 0x7f0a00b8

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/TextView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->M:Landroid/widget/TextView;

    .line 22
    .line 23
    const v0, 0x7f0a00b4

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->Y:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 33
    .line 34
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const/4 v2, 0x2

    .line 41
    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 42
    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->setOrientation(I)V

    .line 46
    .line 47
    .line 48
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->Y:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 49
    .line 50
    invoke-virtual {v3, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 51
    .line 52
    .line 53
    new-instance v0, Li6/b;

    .line 54
    .line 55
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-direct {v0, v3}, Li6/b;-><init>(Landroid/content/Context;)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->b1:Li6/b;

    .line 63
    .line 64
    invoke-virtual {v0, p0}, Li6/b;->setOnRecyclerItemClickListener(Li6/b$c;)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->Y:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 68
    .line 69
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->b1:Li6/b;

    .line 70
    .line 71
    invoke-virtual {v0, v3}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->Y:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 75
    .line 76
    const/4 v3, 0x1

    .line 77
    invoke-virtual {v0, v3}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->J(Z)V

    .line 78
    .line 79
    .line 80
    const v0, 0x7f0a008a

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Landroid/widget/LinearLayout;

    .line 88
    .line 89
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->t:Landroid/widget/LinearLayout;

    .line 90
    .line 91
    const v0, 0x7f0a015f

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 99
    .line 100
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->O:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 101
    .line 102
    const v0, 0x7f0a008c

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Landroid/widget/LinearLayout;

    .line 110
    .line 111
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->k1:Landroid/widget/LinearLayout;

    .line 112
    .line 113
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->k1:Landroid/widget/LinearLayout;

    .line 117
    .line 118
    const v4, 0x7f0a091c

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    check-cast v0, Landroid/widget/TextView;

    .line 126
    .line 127
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->E:Landroid/widget/TextView;

    .line 128
    .line 129
    const-string v5, "\u6700\u65b0\u4e13\u8f91"

    .line 130
    .line 131
    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 132
    .line 133
    .line 134
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 135
    .line 136
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    invoke-direct {v0, v5, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->setOrientation(I)V

    .line 144
    .line 145
    .line 146
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->O:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 147
    .line 148
    invoke-virtual {v5, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 149
    .line 150
    .line 151
    new-instance v0, Li6/a;

    .line 152
    .line 153
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    invoke-direct {v0, v5}, Li6/a;-><init>(Landroid/content/Context;)V

    .line 158
    .line 159
    .line 160
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->Z:Li6/a;

    .line 161
    .line 162
    invoke-virtual {v0, p0}, Li6/a;->setOnRecyclerItemClickListener(Li6/a$d;)V

    .line 163
    .line 164
    .line 165
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->O:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 166
    .line 167
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->Z:Li6/a;

    .line 168
    .line 169
    invoke-virtual {v0, v5}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 170
    .line 171
    .line 172
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->O:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 173
    .line 174
    invoke-virtual {v0, v3}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->J(Z)V

    .line 175
    .line 176
    .line 177
    const v0, 0x7f0a0091

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    check-cast v0, Landroid/widget/LinearLayout;

    .line 185
    .line 186
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->u:Landroid/widget/LinearLayout;

    .line 187
    .line 188
    const v0, 0x7f0a0160

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 196
    .line 197
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->Q:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 198
    .line 199
    const v0, 0x7f0a008e

    .line 200
    .line 201
    .line 202
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    check-cast v0, Landroid/widget/LinearLayout;

    .line 207
    .line 208
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->p1:Landroid/widget/LinearLayout;

    .line 209
    .line 210
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 211
    .line 212
    .line 213
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->p1:Landroid/widget/LinearLayout;

    .line 214
    .line 215
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    check-cast v0, Landroid/widget/TextView;

    .line 220
    .line 221
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->H:Landroid/widget/TextView;

    .line 222
    .line 223
    const-string v5, "\u4e13\u8f91\u63a8\u8350"

    .line 224
    .line 225
    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 226
    .line 227
    .line 228
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 229
    .line 230
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    invoke-direct {v0, v5, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->setOrientation(I)V

    .line 238
    .line 239
    .line 240
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->Q:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 241
    .line 242
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 243
    .line 244
    .line 245
    new-instance v0, Li6/a;

    .line 246
    .line 247
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    invoke-direct {v0, v2}, Li6/a;-><init>(Landroid/content/Context;)V

    .line 252
    .line 253
    .line 254
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->k0:Li6/a;

    .line 255
    .line 256
    invoke-virtual {v0, p0}, Li6/a;->setOnRecyclerItemClickListener(Li6/a$d;)V

    .line 257
    .line 258
    .line 259
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->Q:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 260
    .line 261
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->k0:Li6/a;

    .line 262
    .line 263
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 264
    .line 265
    .line 266
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->Q:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 267
    .line 268
    invoke-virtual {v0, v3}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->J(Z)V

    .line 269
    .line 270
    .line 271
    const v0, 0x7f0a08b3

    .line 272
    .line 273
    .line 274
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    check-cast v0, Landroid/widget/LinearLayout;

    .line 279
    .line 280
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->s:Landroid/widget/LinearLayout;

    .line 281
    .line 282
    const v0, 0x7f0a0166

    .line 283
    .line 284
    .line 285
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 290
    .line 291
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->T:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 292
    .line 293
    const v0, 0x7f0a08b5

    .line 294
    .line 295
    .line 296
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    check-cast p1, Landroid/widget/LinearLayout;

    .line 301
    .line 302
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q1:Landroid/widget/LinearLayout;

    .line 303
    .line 304
    const v0, 0x7f0a0121

    .line 305
    .line 306
    .line 307
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 308
    .line 309
    .line 310
    move-result-object p1

    .line 311
    check-cast p1, Landroid/widget/LinearLayout;

    .line 312
    .line 313
    if-eqz p1, :cond_0

    .line 314
    .line 315
    const/4 v0, 0x4

    .line 316
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 317
    .line 318
    .line 319
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q1:Landroid/widget/LinearLayout;

    .line 320
    .line 321
    invoke-virtual {p1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    check-cast p1, Landroid/widget/TextView;

    .line 326
    .line 327
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->I:Landroid/widget/TextView;

    .line 328
    .line 329
    new-instance p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 330
    .line 331
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    const/4 v2, 0x3

    .line 336
    invoke-direct {p1, v0, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 337
    .line 338
    .line 339
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->T1:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 340
    .line 341
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->setOrientation(I)V

    .line 342
    .line 343
    .line 344
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->T:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 345
    .line 346
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->T1:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 347
    .line 348
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 349
    .line 350
    .line 351
    new-instance p1, Li6/f;

    .line 352
    .line 353
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    invoke-direct {p1, v0}, Li6/f;-><init>(Landroid/content/Context;)V

    .line 358
    .line 359
    .line 360
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->h1:Li6/f;

    .line 361
    .line 362
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->T:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 363
    .line 364
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 365
    .line 366
    .line 367
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->T:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 368
    .line 369
    invoke-virtual {p1, v3}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->J(Z)V

    .line 370
    .line 371
    .line 372
    return-void
.end method

.method public final c2(Landroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a08a8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/youth/banner/Banner;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->b:Lcom/youth/banner/Banner;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/a$g;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/a$g;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/a;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/youth/banner/Banner;->y(Lw9/b;)Lcom/youth/banner/Banner;

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->b:Lcom/youth/banner/Banner;

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, v1}, Lcom/youth/banner/Banner;->q(Z)Lcom/youth/banner/Banner;

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->b:Lcom/youth/banner/Banner;

    .line 27
    .line 28
    const/16 v2, 0xdac

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Lcom/youth/banner/Banner;->x(I)Lcom/youth/banner/Banner;

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->b:Lcom/youth/banner/Banner;

    .line 34
    .line 35
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/a$c;

    .line 36
    .line 37
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/sonyhires/a$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/a;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v2}, Lcom/youth/banner/Banner;->D(Lv9/b;)Lcom/youth/banner/Banner;

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->b:Lcom/youth/banner/Banner;

    .line 44
    .line 45
    const-string v2, "\u63a8\u8350"

    .line 46
    .line 47
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->b:Lcom/youth/banner/Banner;

    .line 51
    .line 52
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/a$d;

    .line 53
    .line 54
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/sonyhires/a$d;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/a;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v2}, Lcom/youth/banner/Banner;->setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 58
    .line 59
    .line 60
    const v0, 0x7f0a0163

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 68
    .line 69
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->X:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 70
    .line 71
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 72
    .line 73
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-direct {v0, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 78
    .line 79
    .line 80
    const/4 v2, 0x0

    .line 81
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->setOrientation(I)V

    .line 82
    .line 83
    .line 84
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->X:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 85
    .line 86
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 87
    .line 88
    .line 89
    new-instance v0, Li6/e;

    .line 90
    .line 91
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-direct {v0, v2}, Li6/e;-><init>(Landroid/content/Context;)V

    .line 96
    .line 97
    .line 98
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->g1:Li6/e;

    .line 99
    .line 100
    invoke-virtual {v0, p0}, Li6/e;->setOnRecyclerMiddleBannerClickListener(Li6/e$d;)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->X:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 104
    .line 105
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->g1:Li6/e;

    .line 106
    .line 107
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->X:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 111
    .line 112
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->J(Z)V

    .line 113
    .line 114
    .line 115
    const v0, 0x7f0a0271

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    check-cast v0, Landroid/widget/LinearLayout;

    .line 123
    .line 124
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->v:Landroid/widget/LinearLayout;

    .line 125
    .line 126
    const v0, 0x7f0a0781

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 134
    .line 135
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->p:Landroid/widget/RelativeLayout;

    .line 136
    .line 137
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 138
    .line 139
    .line 140
    return-void
.end method

.method public d0(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

    .line 10
    .line 11
    const v0, 0x7f130158

    .line 12
    .line 13
    .line 14
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkExtraClick()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getResourceType()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "link"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getResourceUrl()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->o2(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getResourceType()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v1, "album"

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->n2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getResourceType()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const-string v1, "playlist"

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_4

    .line 76
    .line 77
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->p2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V

    .line 78
    .line 79
    .line 80
    :cond_4
    :goto_0
    return-void
.end method

.method public d1(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

    .line 10
    .line 11
    const v0, 0x7f130158

    .line 12
    .line 13
    .line 14
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

    .line 21
    .line 22
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 23
    .line 24
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 25
    .line 26
    .line 27
    const-string v1, "id"

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final e2(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a06d7

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/LinearLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->w:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    const v0, 0x7f0a06d9

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/LinearLayout;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->x:Landroid/widget/LinearLayout;

    .line 22
    .line 23
    const v0, 0x7f0a06d8

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/LinearLayout;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->y:Landroid/widget/LinearLayout;

    .line 33
    .line 34
    const v0, 0x7f0a06da

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroid/widget/LinearLayout;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->z:Landroid/widget/LinearLayout;

    .line 44
    .line 45
    const v0, 0x7f0a008d

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Landroid/widget/LinearLayout;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->x1:Landroid/widget/LinearLayout;

    .line 55
    .line 56
    const v0, 0x7f0a08b6

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Landroid/widget/LinearLayout;

    .line 64
    .line 65
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->y1:Landroid/widget/LinearLayout;

    .line 66
    .line 67
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->x1:Landroid/widget/LinearLayout;

    .line 68
    .line 69
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->y1:Landroid/widget/LinearLayout;

    .line 73
    .line 74
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->x1:Landroid/widget/LinearLayout;

    .line 78
    .line 79
    const v0, 0x7f0a091c

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    check-cast p1, Landroid/widget/TextView;

    .line 87
    .line 88
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->K:Landroid/widget/TextView;

    .line 89
    .line 90
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->y1:Landroid/widget/LinearLayout;

    .line 91
    .line 92
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    check-cast p1, Landroid/widget/TextView;

    .line 97
    .line 98
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->L:Landroid/widget/TextView;

    .line 99
    .line 100
    return-void
.end method

.method public f1(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

    .line 10
    .line 11
    const v0, 0x7f130158

    .line 12
    .line 13
    .line 14
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

    .line 21
    .line 22
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 23
    .line 24
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 25
    .line 26
    .line 27
    const-string v1, "id"

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final f2()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, "close_recommend"

    .line 9
    .line 10
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public final synthetic h2()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->updateUI()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->V1:I

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->m2(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic i2(Landroid/view/View;)V
    .locals 0

    .line 1
    sget p1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_LOCAL:I

    .line 2
    .line 3
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->V1:I

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->updateUI()V

    .line 6
    .line 7
    .line 8
    iget p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->V1:I

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->m2(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public l2()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->V1:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->m2(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public lazyFetchData()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->lazyFetchData()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->updateUI()V

    .line 5
    .line 6
    .line 7
    sget v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_LOCAL:I

    .line 8
    .line 9
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->V1:I

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->m2(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final m2(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_3

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->g2()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    iget-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->c:Z

    .line 36
    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/L0;->showLoaddingDialog()V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->C1:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sget-object v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->DOWNMALL:Ljava/lang/String;

    .line 54
    .line 55
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/a$a;

    .line 56
    .line 57
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/sonyhires/a$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/a;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, p1, v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestChannelList(ILjava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/a$b;

    .line 68
    .line 69
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/a$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/a;)V

    .line 70
    .line 71
    .line 72
    const-string v1, "top"

    .line 73
    .line 74
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestAlbumCategoryList(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_3
    :goto_0
    new-instance p1, Ljava/lang/Exception;

    .line 79
    .line 80
    const-string v0, "getActivity() == null"

    .line 81
    .line 82
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final n2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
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
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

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
    const-string v1, "icon"

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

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

.method public final o2(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const p2, 0x7f130158

    .line 16
    .line 17
    .line 18
    invoke-static {p1, p2}, LG4/c;->a(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-class v2, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;

    .line 29
    .line 30
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 31
    .line 32
    .line 33
    const-string v1, "url"

    .line 34
    .line 35
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    const-string p1, "name"

    .line 39
    .line 40
    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkExtraClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const-string v1, "name"

    .line 13
    .line 14
    const-string v2, "track"

    .line 15
    .line 16
    const-string v3, ""

    .line 17
    .line 18
    const-string v4, "album"

    .line 19
    .line 20
    sparse-switch v0, :sswitch_data_0

    .line 21
    .line 22
    .line 23
    move-object v0, v3

    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :sswitch_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->L:Landroid/widget/TextView;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    :goto_0
    move-object v0, v3

    .line 37
    move-object v3, v2

    .line 38
    goto/16 :goto_2

    .line 39
    .line 40
    :sswitch_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->I:Landroid/widget/TextView;

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    goto :goto_0

    .line 51
    :sswitch_2
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->q2()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :sswitch_3
    invoke-static {}, Lcom/auraudio/music/onlinesource/sonyhires/c;->z()Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/a$e;

    .line 64
    .line 65
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/a$e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/a;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->t(Landroid/app/Activity;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :sswitch_4
    invoke-static {}, Lcom/auraudio/music/onlinesource/sonyhires/c;->z()Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/a$f;

    .line 81
    .line 82
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/a$f;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/a;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->t(Landroid/app/Activity;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :sswitch_5
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;

    .line 94
    .line 95
    new-instance v0, Landroid/content/Intent;

    .line 96
    .line 97
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    const-class v4, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 102
    .line 103
    invoke-direct {v0, v2, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 104
    .line 105
    .line 106
    new-instance v2, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;->getId()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    const-string v3, "categoryId"

    .line 126
    .line 127
    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;->getName()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 138
    .line 139
    .line 140
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    new-instance v1, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 154
    .line 155
    .line 156
    const-string v2, "download_category_"

    .line 157
    .line 158
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;->getId()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    const/4 v1, 0x2

    .line 173
    const/4 v2, 0x1

    .line 174
    invoke-virtual {v0, p1, v1, v2}, Lcom/auraudio/music/tools/StatisticTool;->recordOnlineVisitStatistics(Ljava/lang/String;II)V

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :sswitch_6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->H:Landroid/widget/TextView;

    .line 179
    .line 180
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    :goto_1
    move-object v0, v3

    .line 189
    move-object v3, v4

    .line 190
    goto :goto_2

    .line 191
    :sswitch_7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->K:Landroid/widget/TextView;

    .line 192
    .line 193
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    goto :goto_1

    .line 202
    :sswitch_8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->E:Landroid/widget/TextView;

    .line 203
    .line 204
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    goto :goto_1

    .line 213
    :goto_2
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v4

    .line 217
    if-eqz v4, :cond_1

    .line 218
    .line 219
    new-instance v2, Landroid/content/Intent;

    .line 220
    .line 221
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    const-class v5, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelAlbumListMallActivity;

    .line 226
    .line 227
    invoke-direct {v2, v4, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 228
    .line 229
    .line 230
    goto :goto_3

    .line 231
    :cond_1
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    if-eqz v2, :cond_2

    .line 236
    .line 237
    new-instance v2, Landroid/content/Intent;

    .line 238
    .line 239
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

    .line 240
    .line 241
    const-class v5, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 242
    .line 243
    invoke-direct {v2, v4, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 244
    .line 245
    .line 246
    goto :goto_3

    .line 247
    :cond_2
    const/4 v2, 0x0

    .line 248
    :goto_3
    if-eqz v2, :cond_3

    .line 249
    .line 250
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    check-cast p1, Ljava/lang/String;

    .line 255
    .line 256
    const-string v4, "channelId"

    .line 257
    .line 258
    invoke-virtual {v2, v4, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v2, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 262
    .line 263
    .line 264
    const-string p1, "resourceType"

    .line 265
    .line 266
    invoke-virtual {v2, p1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 267
    .line 268
    .line 269
    invoke-virtual {p0, v2}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 270
    .line 271
    .line 272
    :cond_3
    return-void

    .line 273
    :sswitch_data_0
    .sparse-switch
        0x7f0a008c -> :sswitch_8
        0x7f0a008d -> :sswitch_7
        0x7f0a008e -> :sswitch_6
        0x7f0a026a -> :sswitch_5
        0x7f0a0278 -> :sswitch_4
        0x7f0a06c1 -> :sswitch_3
        0x7f0a0781 -> :sswitch_2
        0x7f0a08b5 -> :sswitch_1
        0x7f0a08b6 -> :sswitch_0
    .end sparse-switch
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

    .line 1
    const p3, 0x7f0d02ab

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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->a:Landroid/view/View;

    .line 18
    .line 19
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->initView(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->a:Landroid/view/View;

    .line 23
    .line 24
    return-object p1
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_2

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/a;->updateUI()V

    .line 34
    .line 35
    .line 36
    iget-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->I1:Z

    .line 37
    .line 38
    if-nez p1, :cond_2

    .line 39
    .line 40
    iget p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->V1:I

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a;->m2(I)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    :goto_0
    new-instance p1, Ljava/lang/Exception;

    .line 47
    .line 48
    const-string v0, "getActivity() == null"

    .line 49
    .line 50
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 54
    .line 55
    .line 56
    :cond_2
    :goto_1
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/O;
        .end annotation
    .end param

    return-void
.end method

.method public final q2()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "extra_search_type"

    .line 11
    .line 12
    const/4 v2, 0x5

    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final r2(Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;",
            ">;)V"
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
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->r:Landroid/widget/LinearLayout;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->r:Landroid/widget/LinearLayout;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-ge v1, v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const v2, 0x7f0d02aa

    .line 35
    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    invoke-virtual {v0, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 43
    .line 44
    const/4 v3, -0x2

    .line 45
    const/high16 v4, 0x3f800000    # 1.0f

    .line 46
    .line 47
    const/4 v5, -0x1

    .line 48
    invoke-direct {v2, v5, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 52
    .line 53
    .line 54
    const v2, 0x7f0a013f

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Landroid/widget/ImageView;

    .line 62
    .line 63
    const v3, 0x7f0a0141

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    check-cast v3, Landroid/widget/TextView;

    .line 71
    .line 72
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    check-cast v4, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;

    .line 77
    .line 78
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-static {v5}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;->getIconUrl()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    invoke-virtual {v5, v6}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-virtual {v5}, LI2/g;->K0()LI2/c;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-virtual {v5, v2}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;->getName()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 112
    .line 113
    .line 114
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->r:Landroid/widget/LinearLayout;

    .line 115
    .line 116
    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 117
    .line 118
    .line 119
    add-int/lit8 v1, v1, 0x1

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_0
    return-void
.end method

.method public final s2(Ljava/util/List;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_10

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_2

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->v:Landroid/widget/LinearLayout;

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const/4 v0, 0x0

    .line 34
    const/4 v2, 0x0

    .line 35
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_f

    .line 40
    .line 41
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;

    .line 46
    .line 47
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getChannelResourceList()Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-eqz v5, :cond_2

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    const-string v5, "top_banner_D"

    .line 61
    .line 62
    const/4 v6, 0x1

    .line 63
    if-nez v0, :cond_3

    .line 64
    .line 65
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-eqz v7, :cond_4

    .line 74
    .line 75
    :cond_3
    if-ne v0, v6, :cond_5

    .line 76
    .line 77
    if-nez v2, :cond_5

    .line 78
    .line 79
    :cond_4
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 80
    .line 81
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->p:Landroid/widget/RelativeLayout;

    .line 82
    .line 83
    invoke-virtual {v2, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 84
    .line 85
    .line 86
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->p:Landroid/widget/RelativeLayout;

    .line 87
    .line 88
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 89
    .line 90
    .line 91
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 92
    .line 93
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->r:Landroid/widget/LinearLayout;

    .line 94
    .line 95
    invoke-virtual {v2, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 96
    .line 97
    .line 98
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->r:Landroid/widget/LinearLayout;

    .line 99
    .line 100
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 101
    .line 102
    .line 103
    const/4 v2, 0x1

    .line 104
    :cond_5
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getResourceType()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    const-string v8, "album"

    .line 109
    .line 110
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    if-eqz v7, :cond_8

    .line 115
    .line 116
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    const-string v6, "latest_album_D"

    .line 121
    .line 122
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    if-eqz v5, :cond_6

    .line 127
    .line 128
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 129
    .line 130
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->t:Landroid/widget/LinearLayout;

    .line 131
    .line 132
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 133
    .line 134
    .line 135
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->t:Landroid/widget/LinearLayout;

    .line 136
    .line 137
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    .line 138
    .line 139
    .line 140
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->Z:Li6/a;

    .line 141
    .line 142
    invoke-virtual {v4, v3}, Li6/a;->g(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)V

    .line 143
    .line 144
    .line 145
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->E:Landroid/widget/TextView;

    .line 146
    .line 147
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getName()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 152
    .line 153
    .line 154
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->k1:Landroid/widget/LinearLayout;

    .line 155
    .line 156
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getId()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    invoke-virtual {v4, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    goto/16 :goto_1

    .line 164
    .line 165
    :cond_6
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    const-string v6, "recommend_album_D"

    .line 170
    .line 171
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    if-eqz v5, :cond_7

    .line 176
    .line 177
    iget-boolean v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->i:Z

    .line 178
    .line 179
    if-nez v4, :cond_e

    .line 180
    .line 181
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 182
    .line 183
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->u:Landroid/widget/LinearLayout;

    .line 184
    .line 185
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 186
    .line 187
    .line 188
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->u:Landroid/widget/LinearLayout;

    .line 189
    .line 190
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    .line 191
    .line 192
    .line 193
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->k0:Li6/a;

    .line 194
    .line 195
    invoke-virtual {v4, v3}, Li6/a;->g(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)V

    .line 196
    .line 197
    .line 198
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->H:Landroid/widget/TextView;

    .line 199
    .line 200
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getName()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v5

    .line 204
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 205
    .line 206
    .line 207
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->p1:Landroid/widget/LinearLayout;

    .line 208
    .line 209
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getId()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    invoke-virtual {v4, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    goto/16 :goto_1

    .line 217
    .line 218
    :cond_7
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    const-string v6, "purchaseRanking_album_D"

    .line 223
    .line 224
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-eqz v5, :cond_e

    .line 229
    .line 230
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 231
    .line 232
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->w:Landroid/widget/LinearLayout;

    .line 233
    .line 234
    invoke-virtual {v5, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 235
    .line 236
    .line 237
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->w:Landroid/widget/LinearLayout;

    .line 238
    .line 239
    invoke-virtual {v5, v1}, Landroid/view/View;->setVisibility(I)V

    .line 240
    .line 241
    .line 242
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->K:Landroid/widget/TextView;

    .line 243
    .line 244
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getName()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v6

    .line 248
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 249
    .line 250
    .line 251
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->K:Landroid/widget/TextView;

    .line 252
    .line 253
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getId()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    invoke-virtual {v5, v6}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->x1:Landroid/widget/LinearLayout;

    .line 261
    .line 262
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getId()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    invoke-virtual {v5, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {p0, v4}, Lcom/auraudio/music/onlinesource/sonyhires/a;->u2(Ljava/util/List;)V

    .line 270
    .line 271
    .line 272
    goto/16 :goto_1

    .line 273
    .line 274
    :cond_8
    const-string v7, "track"

    .line 275
    .line 276
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getResourceType()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v8

    .line 280
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v7

    .line 284
    if-eqz v7, :cond_b

    .line 285
    .line 286
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    const-string v7, "purchaseRanking_track_D"

    .line 291
    .line 292
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v5

    .line 296
    if-eqz v5, :cond_9

    .line 297
    .line 298
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 299
    .line 300
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->x:Landroid/widget/LinearLayout;

    .line 301
    .line 302
    invoke-virtual {v5, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 303
    .line 304
    .line 305
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->x:Landroid/widget/LinearLayout;

    .line 306
    .line 307
    invoke-virtual {v5, v1}, Landroid/view/View;->setVisibility(I)V

    .line 308
    .line 309
    .line 310
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->L:Landroid/widget/TextView;

    .line 311
    .line 312
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getName()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v6

    .line 316
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 317
    .line 318
    .line 319
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->L:Landroid/widget/TextView;

    .line 320
    .line 321
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getId()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v6

    .line 325
    invoke-virtual {v5, v6}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->y1:Landroid/widget/LinearLayout;

    .line 329
    .line 330
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getId()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    invoke-virtual {v5, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {p0, v4}, Lcom/auraudio/music/onlinesource/sonyhires/a;->v2(Ljava/util/List;)V

    .line 338
    .line 339
    .line 340
    goto/16 :goto_1

    .line 341
    .line 342
    :cond_9
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v5

    .line 346
    const-string v7, "free_track_D"

    .line 347
    .line 348
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    move-result v5

    .line 352
    if-eqz v5, :cond_e

    .line 353
    .line 354
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 355
    .line 356
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->s:Landroid/widget/LinearLayout;

    .line 357
    .line 358
    invoke-virtual {v5, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 359
    .line 360
    .line 361
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->s:Landroid/widget/LinearLayout;

    .line 362
    .line 363
    invoke-virtual {v5, v1}, Landroid/view/View;->setVisibility(I)V

    .line 364
    .line 365
    .line 366
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->I:Landroid/widget/TextView;

    .line 367
    .line 368
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getName()Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v7

    .line 372
    invoke-virtual {v5, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 373
    .line 374
    .line 375
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 376
    .line 377
    .line 378
    move-result v4

    .line 379
    const/4 v5, 0x3

    .line 380
    if-ge v4, v5, :cond_a

    .line 381
    .line 382
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->T1:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 383
    .line 384
    invoke-virtual {v4, v6}, Landroidx/recyclerview/widget/GridLayoutManager;->b0(I)V

    .line 385
    .line 386
    .line 387
    :cond_a
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->h1:Li6/f;

    .line 388
    .line 389
    invoke-virtual {v4, v3}, Li6/f;->k(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)V

    .line 390
    .line 391
    .line 392
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q1:Landroid/widget/LinearLayout;

    .line 393
    .line 394
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getId()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v3

    .line 398
    invoke-virtual {v4, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 399
    .line 400
    .line 401
    goto :goto_1

    .line 402
    :cond_b
    const-string v6, "banner"

    .line 403
    .line 404
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getResourceType()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v7

    .line 408
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    move-result v6

    .line 412
    if-eqz v6, :cond_d

    .line 413
    .line 414
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v6

    .line 418
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 419
    .line 420
    .line 421
    move-result v5

    .line 422
    if-eqz v5, :cond_c

    .line 423
    .line 424
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 425
    .line 426
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->b:Lcom/youth/banner/Banner;

    .line 427
    .line 428
    invoke-virtual {v3, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {p0, v4}, Lcom/auraudio/music/onlinesource/sonyhires/a;->w2(Ljava/util/List;)V

    .line 432
    .line 433
    .line 434
    goto :goto_1

    .line 435
    :cond_c
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    const-string v5, "middle_banner_D"

    .line 440
    .line 441
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    move-result v3

    .line 445
    if-eqz v3, :cond_e

    .line 446
    .line 447
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 448
    .line 449
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->X:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 450
    .line 451
    invoke-virtual {v3, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 452
    .line 453
    .line 454
    invoke-virtual {p0, v4}, Lcom/auraudio/music/onlinesource/sonyhires/a;->t2(Ljava/util/List;)V

    .line 455
    .line 456
    .line 457
    goto :goto_1

    .line 458
    :cond_d
    const-string v4, "area"

    .line 459
    .line 460
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getResourceType()Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v5

    .line 464
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 465
    .line 466
    .line 467
    move-result v4

    .line 468
    if-eqz v4, :cond_e

    .line 469
    .line 470
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v4

    .line 474
    const-string v5, "recommend_area_D"

    .line 475
    .line 476
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    move-result v4

    .line 480
    if-eqz v4, :cond_e

    .line 481
    .line 482
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 483
    .line 484
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->C:Landroid/widget/LinearLayout;

    .line 485
    .line 486
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 487
    .line 488
    .line 489
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->C:Landroid/widget/LinearLayout;

    .line 490
    .line 491
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    .line 492
    .line 493
    .line 494
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->b1:Li6/b;

    .line 495
    .line 496
    invoke-virtual {v4, v3}, Li6/b;->e(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)V

    .line 497
    .line 498
    .line 499
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->M:Landroid/widget/TextView;

    .line 500
    .line 501
    const-string v4, "\u9ad8\u6e05\u4e13\u533a"

    .line 502
    .line 503
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 504
    .line 505
    .line 506
    :cond_e
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 507
    .line 508
    goto/16 :goto_0

    .line 509
    .line 510
    :cond_f
    return-void

    .line 511
    :cond_10
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->q:Landroid/widget/LinearLayout;

    .line 512
    .line 513
    const/16 v0, 0x8

    .line 514
    .line 515
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 516
    .line 517
    .line 518
    return-void
.end method

.method public final t2(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->g1:Li6/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Li6/e;->f(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final u2(Ljava/util/List;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/a;->y:Landroid/widget/LinearLayout;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/a$h;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/a$h;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/a;)V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v5, v2

    .line 16
    const/4 v4, 0x0

    .line 17
    :goto_0
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    if-ge v4, v6, :cond_4

    .line 22
    .line 23
    const/4 v6, 0x6

    .line 24
    if-ge v4, v6, :cond_4

    .line 25
    .line 26
    move-object/from16 v6, p1

    .line 27
    .line 28
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    check-cast v7, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 33
    .line 34
    new-instance v8, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v9, "[NO."

    .line 40
    .line 41
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    add-int/lit8 v9, v4, 0x1

    .line 45
    .line 46
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v10, "]"

    .line 50
    .line 51
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v10

    .line 58
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v8

    .line 65
    invoke-virtual {v0, v4, v8}, Lcom/auraudio/music/onlinesource/sonyhires/a;->a2(ILjava/lang/String;)Landroid/text/SpannableStringBuilder;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    rem-int/lit8 v10, v4, 0x3

    .line 70
    .line 71
    const v11, 0x7f0603e3

    .line 72
    .line 73
    .line 74
    const v12, 0x7f0603e2

    .line 75
    .line 76
    .line 77
    const/4 v13, 0x1

    .line 78
    if-nez v10, :cond_0

    .line 79
    .line 80
    iget-object v5, v0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

    .line 81
    .line 82
    invoke-static {v5}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    const v14, 0x7f0d0292

    .line 87
    .line 88
    .line 89
    invoke-virtual {v5, v14, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    const v14, 0x7f0a0431

    .line 94
    .line 95
    .line 96
    invoke-virtual {v5, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v14

    .line 100
    check-cast v14, Landroid/widget/TextView;

    .line 101
    .line 102
    const v15, 0x7f0a0436

    .line 103
    .line 104
    .line 105
    invoke-virtual {v5, v15}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v15

    .line 109
    check-cast v15, Landroid/widget/TextView;

    .line 110
    .line 111
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {v2, v14, v12}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 116
    .line 117
    .line 118
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {v2, v15, v11}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 123
    .line 124
    .line 125
    const v2, 0x7f0a042b

    .line 126
    .line 127
    .line 128
    invoke-virtual {v5, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    check-cast v2, Landroid/widget/ImageView;

    .line 133
    .line 134
    const v11, 0x7f0a042e

    .line 135
    .line 136
    .line 137
    invoke-virtual {v5, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object v11

    .line 141
    check-cast v11, Landroid/widget/LinearLayout;

    .line 142
    .line 143
    invoke-virtual {v11, v3}, Landroid/view/View;->setVisibility(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v12

    .line 150
    invoke-virtual {v11, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v11, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v14, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getArtist()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    invoke-virtual {v15, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v7

    .line 170
    invoke-direct {v0, v7, v2}, Lcom/auraudio/music/onlinesource/sonyhires/a;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 171
    .line 172
    .line 173
    goto/16 :goto_1

    .line 174
    .line 175
    :cond_0
    if-ne v10, v13, :cond_1

    .line 176
    .line 177
    const v2, 0x7f0a0432

    .line 178
    .line 179
    .line 180
    invoke-virtual {v5, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    check-cast v2, Landroid/widget/TextView;

    .line 185
    .line 186
    const v14, 0x7f0a0437

    .line 187
    .line 188
    .line 189
    invoke-virtual {v5, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 190
    .line 191
    .line 192
    move-result-object v14

    .line 193
    check-cast v14, Landroid/widget/TextView;

    .line 194
    .line 195
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 196
    .line 197
    .line 198
    move-result-object v15

    .line 199
    invoke-virtual {v15, v2, v12}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 200
    .line 201
    .line 202
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 203
    .line 204
    .line 205
    move-result-object v12

    .line 206
    invoke-virtual {v12, v14, v11}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 207
    .line 208
    .line 209
    const v11, 0x7f0a042c

    .line 210
    .line 211
    .line 212
    invoke-virtual {v5, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 213
    .line 214
    .line 215
    move-result-object v11

    .line 216
    check-cast v11, Landroid/widget/ImageView;

    .line 217
    .line 218
    const v12, 0x7f0a042f

    .line 219
    .line 220
    .line 221
    invoke-virtual {v5, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 222
    .line 223
    .line 224
    move-result-object v12

    .line 225
    check-cast v12, Landroid/widget/LinearLayout;

    .line 226
    .line 227
    invoke-virtual {v12, v3}, Landroid/view/View;->setVisibility(I)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v15

    .line 234
    invoke-virtual {v12, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v12, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v2, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getArtist()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    invoke-virtual {v14, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    invoke-direct {v0, v2, v11}, Lcom/auraudio/music/onlinesource/sonyhires/a;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 255
    .line 256
    .line 257
    goto :goto_1

    .line 258
    :cond_1
    const v2, 0x7f0a0433

    .line 259
    .line 260
    .line 261
    invoke-virtual {v5, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    check-cast v2, Landroid/widget/TextView;

    .line 266
    .line 267
    const v14, 0x7f0a0438

    .line 268
    .line 269
    .line 270
    invoke-virtual {v5, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 271
    .line 272
    .line 273
    move-result-object v14

    .line 274
    check-cast v14, Landroid/widget/TextView;

    .line 275
    .line 276
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 277
    .line 278
    .line 279
    move-result-object v15

    .line 280
    invoke-virtual {v15, v2, v12}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 281
    .line 282
    .line 283
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 284
    .line 285
    .line 286
    move-result-object v12

    .line 287
    invoke-virtual {v12, v14, v11}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 288
    .line 289
    .line 290
    const v11, 0x7f0a042d

    .line 291
    .line 292
    .line 293
    invoke-virtual {v5, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 294
    .line 295
    .line 296
    move-result-object v11

    .line 297
    check-cast v11, Landroid/widget/ImageView;

    .line 298
    .line 299
    const v12, 0x7f0a0430

    .line 300
    .line 301
    .line 302
    invoke-virtual {v5, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 303
    .line 304
    .line 305
    move-result-object v12

    .line 306
    check-cast v12, Landroid/widget/LinearLayout;

    .line 307
    .line 308
    invoke-virtual {v12, v3}, Landroid/view/View;->setVisibility(I)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v15

    .line 315
    invoke-virtual {v12, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v12, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v2, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getArtist()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    invoke-virtual {v14, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v2

    .line 335
    invoke-direct {v0, v2, v11}, Lcom/auraudio/music/onlinesource/sonyhires/a;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 336
    .line 337
    .line 338
    :goto_1
    const/4 v2, 0x2

    .line 339
    if-eq v10, v2, :cond_2

    .line 340
    .line 341
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 342
    .line 343
    .line 344
    move-result v2

    .line 345
    sub-int/2addr v2, v13

    .line 346
    if-ne v4, v2, :cond_3

    .line 347
    .line 348
    :cond_2
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/a;->y:Landroid/widget/LinearLayout;

    .line 349
    .line 350
    invoke-virtual {v2, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 351
    .line 352
    .line 353
    :cond_3
    move v4, v9

    .line 354
    const/4 v2, 0x0

    .line 355
    goto/16 :goto_0

    .line 356
    .line 357
    :cond_4
    return-void
.end method

.method public final v2(Ljava/util/List;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/auraudio/music/onlinesource/sonyhires/a;->z:Landroid/widget/LinearLayout;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/a$i;

    .line 11
    .line 12
    invoke-direct {v2, v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/a$i;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/a;Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    move-object v6, v3

    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_0
    const/4 v7, 0x6

    .line 20
    if-ge v5, v7, :cond_4

    .line 21
    .line 22
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v7

    .line 26
    check-cast v7, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 27
    .line 28
    new-instance v8, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v9, "[NO."

    .line 34
    .line 35
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    add-int/lit8 v9, v5, 0x1

    .line 39
    .line 40
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v10, "]"

    .line 44
    .line 45
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v10

    .line 52
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    invoke-virtual {v0, v5, v8}, Lcom/auraudio/music/onlinesource/sonyhires/a;->a2(ILjava/lang/String;)Landroid/text/SpannableStringBuilder;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    rem-int/lit8 v10, v5, 0x3

    .line 64
    .line 65
    const/4 v11, 0x1

    .line 66
    if-nez v10, :cond_0

    .line 67
    .line 68
    iget-object v6, v0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

    .line 69
    .line 70
    invoke-static {v6}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    const v12, 0x7f0d0292

    .line 75
    .line 76
    .line 77
    invoke-virtual {v6, v12, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    const v12, 0x7f0a0431

    .line 82
    .line 83
    .line 84
    invoke-virtual {v6, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v12

    .line 88
    check-cast v12, Landroid/widget/TextView;

    .line 89
    .line 90
    const v13, 0x7f0a0436

    .line 91
    .line 92
    .line 93
    invoke-virtual {v6, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v13

    .line 97
    check-cast v13, Landroid/widget/TextView;

    .line 98
    .line 99
    const v14, 0x7f0a042b

    .line 100
    .line 101
    .line 102
    invoke-virtual {v6, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v14

    .line 106
    check-cast v14, Landroid/widget/ImageView;

    .line 107
    .line 108
    const v15, 0x7f0a042e

    .line 109
    .line 110
    .line 111
    invoke-virtual {v6, v15}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v15

    .line 115
    check-cast v15, Landroid/widget/LinearLayout;

    .line 116
    .line 117
    invoke-virtual {v15, v4}, Landroid/view/View;->setVisibility(I)V

    .line 118
    .line 119
    .line 120
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    invoke-virtual {v15, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v15, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v12, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getArtist()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-virtual {v13, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-direct {v0, v3, v14}, Lcom/auraudio/music/onlinesource/sonyhires/a;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 145
    .line 146
    .line 147
    goto/16 :goto_1

    .line 148
    .line 149
    :cond_0
    if-ne v10, v11, :cond_1

    .line 150
    .line 151
    const v3, 0x7f0a0432

    .line 152
    .line 153
    .line 154
    invoke-virtual {v6, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    check-cast v3, Landroid/widget/TextView;

    .line 159
    .line 160
    const v12, 0x7f0a0437

    .line 161
    .line 162
    .line 163
    invoke-virtual {v6, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 164
    .line 165
    .line 166
    move-result-object v12

    .line 167
    check-cast v12, Landroid/widget/TextView;

    .line 168
    .line 169
    const v13, 0x7f0a042c

    .line 170
    .line 171
    .line 172
    invoke-virtual {v6, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 173
    .line 174
    .line 175
    move-result-object v13

    .line 176
    check-cast v13, Landroid/widget/ImageView;

    .line 177
    .line 178
    const v14, 0x7f0a042f

    .line 179
    .line 180
    .line 181
    invoke-virtual {v6, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v14

    .line 185
    check-cast v14, Landroid/widget/LinearLayout;

    .line 186
    .line 187
    invoke-virtual {v14, v4}, Landroid/view/View;->setVisibility(I)V

    .line 188
    .line 189
    .line 190
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 191
    .line 192
    .line 193
    move-result-object v15

    .line 194
    invoke-virtual {v14, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v14, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v3, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getArtist()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v3

    .line 207
    invoke-virtual {v12, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    invoke-direct {v0, v3, v13}, Lcom/auraudio/music/onlinesource/sonyhires/a;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 215
    .line 216
    .line 217
    goto :goto_1

    .line 218
    :cond_1
    const v3, 0x7f0a0433

    .line 219
    .line 220
    .line 221
    invoke-virtual {v6, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    check-cast v3, Landroid/widget/TextView;

    .line 226
    .line 227
    const v12, 0x7f0a0438

    .line 228
    .line 229
    .line 230
    invoke-virtual {v6, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 231
    .line 232
    .line 233
    move-result-object v12

    .line 234
    check-cast v12, Landroid/widget/TextView;

    .line 235
    .line 236
    const v13, 0x7f0a042d

    .line 237
    .line 238
    .line 239
    invoke-virtual {v6, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 240
    .line 241
    .line 242
    move-result-object v13

    .line 243
    check-cast v13, Landroid/widget/ImageView;

    .line 244
    .line 245
    const v14, 0x7f0a0430

    .line 246
    .line 247
    .line 248
    invoke-virtual {v6, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 249
    .line 250
    .line 251
    move-result-object v14

    .line 252
    check-cast v14, Landroid/widget/LinearLayout;

    .line 253
    .line 254
    invoke-virtual {v14, v4}, Landroid/view/View;->setVisibility(I)V

    .line 255
    .line 256
    .line 257
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 258
    .line 259
    .line 260
    move-result-object v15

    .line 261
    invoke-virtual {v14, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v14, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v3, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getArtist()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    invoke-virtual {v12, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v3

    .line 281
    invoke-direct {v0, v3, v13}, Lcom/auraudio/music/onlinesource/sonyhires/a;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 282
    .line 283
    .line 284
    :goto_1
    const/4 v3, 0x2

    .line 285
    if-eq v10, v3, :cond_2

    .line 286
    .line 287
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 288
    .line 289
    .line 290
    move-result v3

    .line 291
    sub-int/2addr v3, v11

    .line 292
    if-ne v5, v3, :cond_3

    .line 293
    .line 294
    :cond_2
    iget-object v3, v0, Lcom/auraudio/music/onlinesource/sonyhires/a;->z:Landroid/widget/LinearLayout;

    .line 295
    .line 296
    invoke-virtual {v3, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 297
    .line 298
    .line 299
    :cond_3
    move v5, v9

    .line 300
    const/4 v3, 0x0

    .line 301
    goto/16 :goto_0

    .line 302
    .line 303
    :cond_4
    return-void
.end method

.method public final w2(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->D:Ljava/util/List;

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->b:Lcom/youth/banner/Banner;

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-lez v1, :cond_1

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/16 v1, 0x8

    .line 45
    .line 46
    :goto_1
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->b:Lcom/youth/banner/Banner;

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Lcom/youth/banner/Banner;->z(Ljava/util/List;)Lcom/youth/banner/Banner;

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->b:Lcom/youth/banner/Banner;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/youth/banner/Banner;->H()Lcom/youth/banner/Banner;

    .line 57
    .line 58
    .line 59
    :cond_2
    return-void
.end method

.method public z0(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a;->f:Landroid/content/Context;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "id"

    .line 15
    .line 16
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 17
    .line 18
    .line 19
    const-string v1, "name"

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
