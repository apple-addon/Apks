.class public Lm6/r;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm6/r$b;,
        Lm6/r$a;,
        Lm6/r$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Lm6/r$b;

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;

.field public d:Landroid/content/Context;

.field public e:Lm6/r$c;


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
    iput-object v0, p0, Lm6/r;->b:Ljava/util/List;

    .line 10
    .line 11
    iput-object p1, p0, Lm6/r;->d:Landroid/content/Context;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic c(Lm6/r;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lm6/r;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lm6/r;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lm6/r;->d:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lm6/r;->d:Landroid/content/Context;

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
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v1, 0x7f08048f

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1, v0}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sget-object v0, LO2/c;->e:LO2/c;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 33
    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public e(Lcom/auraudio/music/online/onlinesource/b;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;

    .line 6
    .line 7
    iput-object p1, p0, Lm6/r;->c:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;

    .line 8
    .line 9
    :cond_0
    iget-object p1, p0, Lm6/r;->b:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lm6/r;->c:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lm6/r;->b:Ljava/util/List;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;->getItems()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lm6/r;->b:Ljava/util/List;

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
    .locals 4

    .line 1
    check-cast p1, Lm6/r$a;

    .line 2
    .line 3
    iget-object v0, p0, Lm6/r;->b:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;

    .line 10
    .line 11
    iget-object v1, p1, Lm6/r$a;->b:Landroid/widget/TextView;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getAlbumName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p1, Lm6/r$a;->c:Landroid/widget/TextView;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getArtistName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getCover()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-object v2, p1, Lm6/r$a;->a:Landroid/widget/ImageView;

    .line 38
    .line 39
    invoke-direct {p0, v1, v2}, Lm6/r;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p1, Lm6/r$a;->d:Landroid/view/View;

    .line 43
    .line 44
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {v1, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p2, p1, Lm6/r$a;->e:Landroid/widget/TextView;

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getStreamStartDate()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const/4 v2, 0x4

    .line 58
    const/4 v3, 0x0

    .line 59
    invoke-virtual {v1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p1, Lm6/r$a;->f:Landroid/widget/ImageView;

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getAudioQuality()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    const-string v0, "HI_RES"

    .line 73
    .line 74
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    if-eqz p2, :cond_0

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    const/16 v3, 0x8

    .line 82
    .line 83
    :goto_0
    invoke-virtual {p1, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 2

    .line 1
    iget-object p2, p0, Lm6/r;->d:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const v0, 0x7f0d02d9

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
    iget-object p2, p0, Lm6/r;->a:Lm6/r$b;

    .line 16
    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    new-instance p2, Lm6/r$b;

    .line 20
    .line 21
    invoke-direct {p2, p0}, Lm6/r$b;-><init>(Lm6/r;)V

    .line 22
    .line 23
    .line 24
    iput-object p2, p0, Lm6/r;->a:Lm6/r$b;

    .line 25
    .line 26
    :cond_0
    iget-object p2, p0, Lm6/r;->a:Lm6/r$b;

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    new-instance p2, Lm6/r$a;

    .line 32
    .line 33
    invoke-direct {p2, p0, p1}, Lm6/r$a;-><init>(Lm6/r;Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    return-object p2
.end method

.method public setOnRecyclerItemClickListener(Lm6/r$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/r;->e:Lm6/r$c;

    .line 2
    .line 3
    return-void
.end method
