.class public Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$b;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;->I3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Ly4/d;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$b;->i:Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$b;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$b;->o(ILandroid/view/View;)V

    return-void
.end method

.method private synthetic o(ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$b;->i:Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;->D3(Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;)Lz5/d1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$b;->i:Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;->D3(Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;)Lz5/d1;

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
    check-cast p2, Ly4/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$b;->n(LL6/c;Ly4/d;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Ly4/d;I)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Ly4/d;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0a04b5

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v1, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 9
    .line 10
    .line 11
    const v0, 0x7f0a04b7

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Ly4/d;->j0()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {p1, v0, v2}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$b;->i:Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;

    .line 22
    .line 23
    invoke-static {v0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {p2}, Ly4/d;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v2, v3}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v0, v2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const v3, 0x7f080492

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2, v3}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v0, v2}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const v2, 0x7f0a04b4

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v2}, LL6/c;->e(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Landroid/widget/ImageView;

    .line 66
    .line 67
    invoke-virtual {v0, v2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$b;->i:Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;

    .line 71
    .line 72
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Landroid/widget/TextView;

    .line 77
    .line 78
    invoke-static {v0, v1, p2}, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;->B3(Landroid/content/Context;Landroid/widget/TextView;Ly4/d;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    const v1, 0x7f0a06b4

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Landroid/widget/ProgressBar;

    .line 90
    .line 91
    invoke-virtual {p2}, Ly4/d;->t2()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    iget-object v2, p0, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$b;->i:Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;

    .line 96
    .line 97
    invoke-static {v2}, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;->z3(Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-static {v0, v1, p2, v2}, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;->C3(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    new-instance p2, Lu5/m;

    .line 105
    .line 106
    invoke-direct {p2, p0, p3}, Lu5/m;-><init>(Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$b;I)V

    .line 107
    .line 108
    .line 109
    const p3, 0x7f0a06cc

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1, p3, p2}, LL6/c;->o(ILandroid/view/View$OnClickListener;)LL6/c;

    .line 113
    .line 114
    .line 115
    return-void
.end method
