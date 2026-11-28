.class public Lcom/auraudio/music/Activity/StreamPodcastInfoActivity$b;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;->H3()V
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
.field public final synthetic i:Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/StreamPodcastInfoActivity$b;->i:Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/StreamPodcastInfoActivity$b;->m(LL6/c;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public m(LL6/c;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;I)V
    .locals 3

    .line 1
    iget-object p3, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->title:Ljava/lang/String;

    .line 2
    .line 3
    const v0, 0x7f0a04b5

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0, p3}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 7
    .line 8
    .line 9
    const p3, 0x7f0a04b7

    .line 10
    .line 11
    .line 12
    iget-object v1, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->artist:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p1, p3, v1}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 15
    .line 16
    .line 17
    iget-object p3, p0, Lcom/auraudio/music/Activity/StreamPodcastInfoActivity$b;->i:Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;

    .line 18
    .line 19
    invoke-static {p3}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iget-object v2, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->id:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v1, v2}, LH6/a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {p3, v1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const v2, 0x7f080492

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {p3, v1}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    const v1, 0x7f0a04b4

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Landroid/widget/ImageView;

    .line 60
    .line 61
    invoke-virtual {p3, v1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 62
    .line 63
    .line 64
    iget-object p3, p0, Lcom/auraudio/music/Activity/StreamPodcastInfoActivity$b;->i:Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;

    .line 65
    .line 66
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Landroid/widget/TextView;

    .line 71
    .line 72
    invoke-static {p3, v0, p2}, Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;->A3(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Z

    .line 73
    .line 74
    .line 75
    move-result p3

    .line 76
    const v0, 0x7f0a06b4

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    check-cast p1, Landroid/widget/ProgressBar;

    .line 84
    .line 85
    iget-object p2, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->url:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamPodcastInfoActivity$b;->i:Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;

    .line 88
    .line 89
    invoke-static {v0}, Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;->y3(Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {p3, p1, p2, v0}, Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;->B3(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method
