.class public Lcom/auraudio/music/ui/fragment/M1$b;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/M1;->U1(Landroid/view/View;)V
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
.field public final synthetic i:Lcom/auraudio/music/ui/fragment/M1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/M1;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/M1$b;->i:Lcom/auraudio/music/ui/fragment/M1;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/ui/fragment/M1$b;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/M1$b;->o(ILandroid/view/View;)V

    return-void
.end method

.method private synthetic o(ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/M1$b;->i:Lcom/auraudio/music/ui/fragment/M1;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/M1;->O1(Lcom/auraudio/music/ui/fragment/M1;)Lt5/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/M1$b;->i:Lcom/auraudio/music/ui/fragment/M1;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/M1;->O1(Lcom/auraudio/music/ui/fragment/M1;)Lt5/d0;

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
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/M1$b;->n(LL6/c;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;I)V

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/M1$b;->i:Lcom/auraudio/music/ui/fragment/M1;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/M1;->G1(Lcom/auraudio/music/ui/fragment/M1;)Landroid/app/Activity;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, LI2/l;->I(Landroid/app/Activity;)LI2/q;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object v3, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->id:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v2, v3}, LH6/a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v0, v2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const v3, 0x7f080492

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2, v3}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v0, v2}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const v2, 0x7f0a04b4

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v2}, LL6/c;->e(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Landroid/widget/ImageView;

    .line 64
    .line 65
    invoke-virtual {v0, v2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/M1$b;->i:Lcom/auraudio/music/ui/fragment/M1;

    .line 69
    .line 70
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/M1;->G1(Lcom/auraudio/music/ui/fragment/M1;)Landroid/app/Activity;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Landroid/widget/TextView;

    .line 79
    .line 80
    invoke-static {v0, v1, p2}, Lcom/auraudio/music/ui/fragment/M1;->H1(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    const v1, 0x7f0a06b4

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    check-cast v1, Landroid/widget/ProgressBar;

    .line 92
    .line 93
    iget-object p2, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->url:Ljava/lang/String;

    .line 94
    .line 95
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/M1$b;->i:Lcom/auraudio/music/ui/fragment/M1;

    .line 96
    .line 97
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/M1;->E1(Lcom/auraudio/music/ui/fragment/M1;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-static {v0, v1, p2, v2}, Lcom/auraudio/music/ui/fragment/M1;->M1(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    if-eqz v0, :cond_0

    .line 105
    .line 106
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/M1$b;->i:Lcom/auraudio/music/ui/fragment/M1;

    .line 107
    .line 108
    invoke-static {p2, p3}, Lcom/auraudio/music/ui/fragment/M1;->N1(Lcom/auraudio/music/ui/fragment/M1;I)I

    .line 109
    .line 110
    .line 111
    :cond_0
    new-instance p2, Lcom/auraudio/music/ui/fragment/N1;

    .line 112
    .line 113
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/ui/fragment/N1;-><init>(Lcom/auraudio/music/ui/fragment/M1$b;I)V

    .line 114
    .line 115
    .line 116
    const p3, 0x7f0a06cc

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, p3, p2}, LL6/c;->o(ILandroid/view/View$OnClickListener;)LL6/c;

    .line 120
    .line 121
    .line 122
    return-void
.end method
