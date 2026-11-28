.class public Lcom/auraudio/music/Activity/StreamArtistInfoActivity$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/StreamArtistInfoActivity;->B3(Lcom/auraudio/music/Activity/StreamArtistInfoActivity$c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Lcom/auraudio/subsonicapi/entity/Album;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Lcom/auraudio/music/Activity/StreamArtistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/StreamArtistInfoActivity;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/StreamArtistInfoActivity$a;->i:Lcom/auraudio/music/Activity/StreamArtistInfoActivity;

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
    check-cast p2, Lcom/auraudio/subsonicapi/entity/Album;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/StreamArtistInfoActivity$a;->m(LL6/c;Lcom/auraudio/subsonicapi/entity/Album;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public m(LL6/c;Lcom/auraudio/subsonicapi/entity/Album;I)V
    .locals 1

    .line 1
    iget-object p3, p2, Lcom/auraudio/subsonicapi/entity/Album;->name:Ljava/lang/String;

    .line 2
    .line 3
    const v0, 0x7f0a0019

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0, p3}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 7
    .line 8
    .line 9
    const p3, 0x7f0a0016

    .line 10
    .line 11
    .line 12
    iget-object v0, p2, Lcom/auraudio/subsonicapi/entity/Album;->artist:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p1, p3, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 15
    .line 16
    .line 17
    iget-object p3, p0, Lcom/auraudio/music/Activity/StreamArtistInfoActivity$a;->i:Lcom/auraudio/music/Activity/StreamArtistInfoActivity;

    .line 18
    .line 19
    invoke-static {p3}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Activity/StreamArtistInfoActivity$a;->n(Lcom/auraudio/subsonicapi/entity/Album;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p3, p2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    const v0, 0x7f08048f

    .line 36
    .line 37
    .line 38
    invoke-virtual {p3, v0}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    invoke-virtual {p2, p3}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    const p3, 0x7f0a0017

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, p3}, LL6/c;->e(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Landroid/widget/ImageView;

    .line 54
    .line 55
    invoke-virtual {p2, p1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final n(Lcom/auraudio/subsonicapi/entity/Album;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p1, p1, Lcom/auraudio/subsonicapi/entity/Album;->coverArt:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LH6/a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
