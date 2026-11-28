.class public Lcom/auraudio/music/ui/fragment/B1$b;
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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/B1$b;->k:Lcom/auraudio/music/ui/fragment/B1;

    .line 2
    .line 3
    iput-object p5, p0, Lcom/auraudio/music/ui/fragment/B1$b;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p6, p0, Lcom/auraudio/music/ui/fragment/B1$b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/ui/fragment/B1$b;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/B1$b;->q(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic n(Lcom/auraudio/music/ui/fragment/B1$b;Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/fragment/B1$b;->p(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V

    return-void
.end method

.method private synthetic q(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/B1$b;->k:Lcom/auraudio/music/ui/fragment/B1;

    .line 2
    .line 3
    iget-object p2, p2, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-static {p2, p1}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/B1$b;->o(LL6/c;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o(LL6/c;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;I)V
    .locals 5

    .line 1
    iget-object v0, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->title:Ljava/lang/String;

    .line 2
    .line 3
    const v1, 0x7f0a04b5

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v1, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 7
    .line 8
    .line 9
    const v0, 0x7f0a04b7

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
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/B1$b;->k:Lcom/auraudio/music/ui/fragment/B1;

    .line 28
    .line 29
    iget-object v2, v2, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 30
    .line 31
    invoke-static {v2}, LI2/l;->I(Landroid/app/Activity;)LI2/q;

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
    const v2, 0x7f0a04b4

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
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/B1$b;->i:Landroid/view/View;

    .line 71
    .line 72
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/B1$b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 73
    .line 74
    new-instance v4, Lcom/auraudio/music/ui/fragment/C1;

    .line 75
    .line 76
    invoke-direct {v4, p0, v2, p3, v3}, Lcom/auraudio/music/ui/fragment/C1;-><init>(Lcom/auraudio/music/ui/fragment/B1$b;Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 80
    .line 81
    .line 82
    const p3, 0x7f0a06cc

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, p3}, LL6/c;->e(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    new-instance v0, Lcom/auraudio/music/ui/fragment/D1;

    .line 90
    .line 91
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/ui/fragment/D1;-><init>(Lcom/auraudio/music/ui/fragment/B1$b;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 95
    .line 96
    .line 97
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/B1$b;->k:Lcom/auraudio/music/ui/fragment/B1;

    .line 98
    .line 99
    iget-object p3, p3, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 100
    .line 101
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Landroid/widget/TextView;

    .line 106
    .line 107
    invoke-static {p3, v0, p2}, Lcom/auraudio/music/ui/fragment/B1;->E1(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Z

    .line 108
    .line 109
    .line 110
    move-result p3

    .line 111
    const v0, 0x7f0a06b4

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Landroid/widget/ProgressBar;

    .line 119
    .line 120
    iget-object p2, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->url:Ljava/lang/String;

    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/B1$b;->k:Lcom/auraudio/music/ui/fragment/B1;

    .line 123
    .line 124
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/B1;->F1(Lcom/auraudio/music/ui/fragment/B1;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-static {p3, p1, p2, v0}, Lcom/auraudio/music/ui/fragment/B1;->H1(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    return-void
.end method

.method public final synthetic p(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V
    .locals 0

    .line 1
    const p4, 0x7f0a0747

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
    iget-object p4, p0, Lcom/auraudio/music/ui/fragment/B1$b;->k:Lcom/auraudio/music/ui/fragment/B1;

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
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/B1$b;->k:Lcom/auraudio/music/ui/fragment/B1;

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
