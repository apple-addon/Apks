.class public Lcom/auraudio/music/Activity/StreamGenreInfoActivity$b;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->G3()V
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
.field public final synthetic i:Lcom/auraudio/music/Activity/StreamGenreInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$b;->i:Lcom/auraudio/music/Activity/StreamGenreInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/Activity/StreamGenreInfoActivity$b;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$b;->o(ILandroid/view/View;)V

    return-void
.end method

.method private synthetic o(ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$b;->i:Lcom/auraudio/music/Activity/StreamGenreInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->B3(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)Lt5/h0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$b;->i:Lcom/auraudio/music/Activity/StreamGenreInfoActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->B3(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)Lt5/h0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p2, p1}, Lt5/p;->onClickOptionButton(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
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
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$b;->n(LL6/c;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;I)V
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
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$b;->i:Lcom/auraudio/music/Activity/StreamGenreInfoActivity;

    .line 18
    .line 19
    invoke-static {v0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iget-object v3, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->id:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v2, v3}, LH6/a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v0, v2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const v3, 0x7f080492

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v3}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v0, v2}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const v2, 0x7f0a04b4

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v2}, LL6/c;->e(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Landroid/widget/ImageView;

    .line 60
    .line 61
    invoke-virtual {v0, v2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$b;->i:Lcom/auraudio/music/Activity/StreamGenreInfoActivity;

    .line 65
    .line 66
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    check-cast v1, Landroid/widget/TextView;

    .line 71
    .line 72
    invoke-static {v0, v1, p2}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->z3(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    const v1, 0x7f0a06b4

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    check-cast v1, Landroid/widget/ProgressBar;

    .line 84
    .line 85
    iget-object p2, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->url:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v2, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$b;->i:Lcom/auraudio/music/Activity/StreamGenreInfoActivity;

    .line 88
    .line 89
    invoke-static {v2}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->x3(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-static {v0, v1, p2, v2}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->A3(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    new-instance p2, Lcom/auraudio/music/Activity/B3;

    .line 97
    .line 98
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/Activity/B3;-><init>(Lcom/auraudio/music/Activity/StreamGenreInfoActivity$b;I)V

    .line 99
    .line 100
    .line 101
    const p3, 0x7f0a06cc

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, p3, p2}, LL6/c;->o(ILandroid/view/View$OnClickListener;)LL6/c;

    .line 105
    .line 106
    .line 107
    return-void
.end method
