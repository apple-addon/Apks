.class public Lcom/auraudio/music/Activity/StreamSearchActivity$f;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/StreamSearchActivity;->T3()V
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
.field public final synthetic i:Lcom/auraudio/music/Activity/StreamSearchActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/StreamSearchActivity;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/StreamSearchActivity$f;->i:Lcom/auraudio/music/Activity/StreamSearchActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/Activity/StreamSearchActivity$f;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/StreamSearchActivity$f;->q(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic n(Lcom/auraudio/music/Activity/StreamSearchActivity$f;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/StreamSearchActivity$f;->p(ILandroid/view/View;)V

    return-void
.end method

.method private synthetic p(ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/StreamSearchActivity$f;->i:Lcom/auraudio/music/Activity/StreamSearchActivity;

    .line 2
    .line 3
    const v0, 0x7f0a0749

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, LK6/a;

    .line 17
    .line 18
    invoke-virtual {p2}, LK6/b;->getDatas()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamSearchActivity$f;->i:Lcom/auraudio/music/Activity/StreamSearchActivity;

    .line 23
    .line 24
    invoke-static {v0, p2, p1}, Lcom/auraudio/music/Activity/StreamSearchActivity;->G3(Lcom/auraudio/music/Activity/StreamSearchActivity;Ljava/util/List;I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/StreamSearchActivity$f;->o(LL6/c;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o(LL6/c;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;I)V
    .locals 4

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
    new-instance v2, Lcom/auraudio/music/Activity/T3;

    .line 71
    .line 72
    invoke-direct {v2, p0, p3}, Lcom/auraudio/music/Activity/T3;-><init>(Lcom/auraudio/music/Activity/StreamSearchActivity$f;I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 76
    .line 77
    .line 78
    const v0, 0x7f0a06cc

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    new-instance v2, Lcom/auraudio/music/Activity/U3;

    .line 86
    .line 87
    invoke-direct {v2, p0, p2}, Lcom/auraudio/music/Activity/U3;-><init>(Lcom/auraudio/music/Activity/StreamSearchActivity$f;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamSearchActivity$f;->i:Lcom/auraudio/music/Activity/StreamSearchActivity;

    .line 94
    .line 95
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Landroid/widget/TextView;

    .line 100
    .line 101
    invoke-static {v0, v2, p2}, Lcom/auraudio/music/Activity/StreamSearchActivity;->D3(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Z

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamSearchActivity$f;->i:Lcom/auraudio/music/Activity/StreamSearchActivity;

    .line 105
    .line 106
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, Landroid/widget/TextView;

    .line 111
    .line 112
    invoke-static {v0, v1, p2}, Lcom/auraudio/music/Activity/StreamSearchActivity;->D3(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    const v1, 0x7f0a06b4

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    check-cast p1, Landroid/widget/ProgressBar;

    .line 124
    .line 125
    iget-object p2, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->url:Ljava/lang/String;

    .line 126
    .line 127
    iget-object v1, p0, Lcom/auraudio/music/Activity/StreamSearchActivity$f;->i:Lcom/auraudio/music/Activity/StreamSearchActivity;

    .line 128
    .line 129
    invoke-static {v1}, Lcom/auraudio/music/Activity/StreamSearchActivity;->H3(Lcom/auraudio/music/Activity/StreamSearchActivity;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-static {v0, p1, p2, v1}, Lcom/auraudio/music/Activity/StreamSearchActivity;->E3(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    if-eqz v0, :cond_0

    .line 137
    .line 138
    iget-object p1, p0, Lcom/auraudio/music/Activity/StreamSearchActivity$f;->i:Lcom/auraudio/music/Activity/StreamSearchActivity;

    .line 139
    .line 140
    invoke-static {p1, p3}, Lcom/auraudio/music/Activity/StreamSearchActivity;->F3(Lcom/auraudio/music/Activity/StreamSearchActivity;I)I

    .line 141
    .line 142
    .line 143
    :cond_0
    return-void
.end method

.method public final synthetic q(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/StreamSearchActivity$f;->i:Lcom/auraudio/music/Activity/StreamSearchActivity;

    .line 2
    .line 3
    invoke-static {p2, p1}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
