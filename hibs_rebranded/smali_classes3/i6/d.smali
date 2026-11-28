.class public Li6/d;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li6/d$c;,
        Li6/d$b;,
        Li6/d$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:Ljava/lang/String; = "ChannelListViewAdapter"


# instance fields
.field public a:Li6/d$b;

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;"
        }
    .end annotation
.end field

.field public c:Landroid/content/Context;

.field public d:Li6/d$c;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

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
    iput-object v0, p0, Li6/d;->b:Ljava/util/List;

    .line 10
    .line 11
    iput-object p1, p0, Li6/d;->c:Landroid/content/Context;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic c(Li6/d;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Li6/d;->c:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Li6/d;)Li6/d$c;
    .locals 0

    .line 1
    iget-object p0, p0, Li6/d;->d:Li6/d$c;

    .line 2
    .line 3
    return-object p0
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    iget-object v0, p0, Li6/d;->c:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const v0, 0x7f080492

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, LI2/b;->y0(I)LI2/b;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1, p2}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static synthetic e(Li6/d;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Li6/d;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method private f(Ljava/lang/String;)Landroid/widget/ImageView;
    .locals 2

    .line 1
    new-instance v0, Landroid/widget/ImageView;

    .line 2
    .line 3
    iget-object v1, p0, Li6/d;->c:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Li6/d;->c:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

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
    new-instance v1, Li6/d$a;

    .line 29
    .line 30
    invoke-direct {v1, p0, v0}, Li6/d$a;-><init>(Li6/d;Landroid/widget/ImageView;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 34
    .line 35
    .line 36
    return-object v0
.end method


# virtual methods
.method public g(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Li6/d;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Li6/d;->b:Ljava/util/List;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getChannelResourceList()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Li6/d;->b:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 3

    .line 1
    check-cast p1, Li6/d$d;

    .line 2
    .line 3
    iget-object v0, p0, Li6/d;->b:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 10
    .line 11
    iget-object v1, p1, Li6/d$d;->e:Landroid/view/View;

    .line 12
    .line 13
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {v1, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object p2, p1, Li6/d$d;->a:Landroid/widget/TextView;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    iget-object p2, p1, Li6/d$d;->b:Landroid/widget/TextView;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getArtist()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    iget-object v1, p1, Li6/d$d;->c:Landroid/widget/ImageView;

    .line 43
    .line 44
    invoke-direct {p0, p2, v1}, Li6/d;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getLabelList()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    iget-object v0, p1, Li6/d$d;->d:Landroid/widget/LinearLayout;

    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 54
    .line 55
    .line 56
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_1

    .line 61
    .line 62
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 63
    .line 64
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    if-eqz p2, :cond_1

    .line 69
    .line 70
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-lez v0, :cond_1

    .line 75
    .line 76
    const/4 v0, 0x0

    .line 77
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-ge v0, v1, :cond_1

    .line 82
    .line 83
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 88
    .line 89
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;->getName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    const-string v2, "membershipPremium"

    .line 94
    .line 95
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_0

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_0
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 107
    .line 108
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;->getUrl()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-direct {p0, v1}, Li6/d;->f(Ljava/lang/String;)Landroid/widget/ImageView;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    iget-object v2, p1, Li6/d$d;->d:Landroid/widget/LinearLayout;

    .line 117
    .line 118
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 119
    .line 120
    .line 121
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_1
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 2

    .line 1
    iget-object p2, p0, Li6/d;->c:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const v0, 0x7f0d02b4

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p2, p0, Li6/d;->a:Li6/d$b;

    .line 16
    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    new-instance p2, Li6/d$b;

    .line 20
    .line 21
    invoke-direct {p2, p0}, Li6/d$b;-><init>(Li6/d;)V

    .line 22
    .line 23
    .line 24
    iput-object p2, p0, Li6/d;->a:Li6/d$b;

    .line 25
    .line 26
    :cond_0
    iget-object p2, p0, Li6/d;->a:Li6/d$b;

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    new-instance p2, Li6/d$d;

    .line 32
    .line 33
    invoke-direct {p2, p0, p1}, Li6/d$d;-><init>(Li6/d;Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    return-object p2
.end method

.method public setTrackItemClickListener(Li6/d$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li6/d;->d:Li6/d$c;

    .line 2
    .line 3
    return-void
.end method
