.class public Lcom/auraudio/music/ui/fragment/B1$c;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/B1;->Q1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic k:Lcom/auraudio/music/ui/fragment/B1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/B1;Landroid/content/Context;ILjava/util/List;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/B1$c;->k:Lcom/auraudio/music/ui/fragment/B1;

    .line 2
    .line 3
    iput-object p5, p0, Lcom/auraudio/music/ui/fragment/B1$c;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p6, p0, Lcom/auraudio/music/ui/fragment/B1$c;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/ui/fragment/B1$c;Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/fragment/B1$c;->o(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V

    return-void
.end method

.method private synthetic o(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V
    .locals 0

    .line 1
    const p4, 0x7f0a0745

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, LK6/a;

    .line 15
    .line 16
    invoke-virtual {p1}, LK6/b;->getDatas()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p4, p0, Lcom/auraudio/music/ui/fragment/B1$c;->k:Lcom/auraudio/music/ui/fragment/B1;

    .line 21
    .line 22
    invoke-static {p4, p1, p2}, Lcom/auraudio/music/ui/fragment/B1;->M1(Lcom/auraudio/music/ui/fragment/B1;Ljava/util/List;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/B1$c;->k:Lcom/auraudio/music/ui/fragment/B1;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/fragment/B1;->m(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/B1$c;->n(LL6/c;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;I)V
    .locals 5

    .line 1
    iget-object v0, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->title:Ljava/lang/String;

    .line 2
    .line 3
    const v1, 0x7f0a008f

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v1, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 7
    .line 8
    .line 9
    const v0, 0x7f0a0095

    .line 10
    .line 11
    .line 12
    iget-object v2, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->artist:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p1, v0, v2}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 15
    .line 16
    .line 17
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v2, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->coverArt:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v2}, LH6/a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-static {v2}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const v3, 0x7f080492

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v3}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v0, v2}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const v2, 0x7f0a0089

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, v2}, LL6/c;->e(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Landroid/widget/ImageView;

    .line 62
    .line 63
    invoke-virtual {v0, v2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, LL6/c;->d()Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/B1$c;->i:Landroid/view/View;

    .line 71
    .line 72
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/B1$c;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 73
    .line 74
    new-instance v4, Lcom/auraudio/music/ui/fragment/E1;

    .line 75
    .line 76
    invoke-direct {v4, p0, v2, p3, v3}, Lcom/auraudio/music/ui/fragment/E1;-><init>(Lcom/auraudio/music/ui/fragment/B1$c;Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 80
    .line 81
    .line 82
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/B1$c;->k:Lcom/auraudio/music/ui/fragment/B1;

    .line 83
    .line 84
    iget-object p3, p3, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 85
    .line 86
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Landroid/widget/TextView;

    .line 91
    .line 92
    invoke-static {p3, v0, p2}, Lcom/auraudio/music/ui/fragment/B1;->E1(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Z

    .line 93
    .line 94
    .line 95
    move-result p3

    .line 96
    const v0, 0x7f0a06b4

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    check-cast p1, Landroid/widget/ProgressBar;

    .line 104
    .line 105
    iget-object p2, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->url:Ljava/lang/String;

    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/B1$c;->k:Lcom/auraudio/music/ui/fragment/B1;

    .line 108
    .line 109
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/B1;->F1(Lcom/auraudio/music/ui/fragment/B1;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-static {p3, p1, p2, v0}, Lcom/auraudio/music/ui/fragment/B1;->H1(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    return-void
.end method
