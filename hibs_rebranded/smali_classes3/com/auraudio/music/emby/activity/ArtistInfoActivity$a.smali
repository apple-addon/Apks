.class public Lcom/auraudio/music/emby/activity/ArtistInfoActivity$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/emby/activity/ArtistInfoActivity;->B3(Lcom/auraudio/music/emby/activity/ArtistInfoActivity$c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Lt4/f;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Lcom/auraudio/music/emby/activity/ArtistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/emby/activity/ArtistInfoActivity;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/emby/activity/ArtistInfoActivity$a;->i:Lcom/auraudio/music/emby/activity/ArtistInfoActivity;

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
    check-cast p2, Lt4/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/emby/activity/ArtistInfoActivity$a;->m(LL6/c;Lt4/f;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public m(LL6/c;Lt4/f;I)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Lt4/f;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    const v0, 0x7f0a0019

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, p3}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 9
    .line 10
    .line 11
    const p3, 0x7f0a0016

    .line 12
    .line 13
    .line 14
    const-string v0, ""

    .line 15
    .line 16
    invoke-virtual {p1, p3, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 17
    .line 18
    .line 19
    iget-object p3, p0, Lcom/auraudio/music/emby/activity/ArtistInfoActivity$a;->i:Lcom/auraudio/music/emby/activity/ArtistInfoActivity;

    .line 20
    .line 21
    invoke-static {p3}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-virtual {p0, p2}, Lcom/auraudio/music/emby/activity/ArtistInfoActivity$a;->n(Lt4/f;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p3, p2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    const v0, 0x7f08048f

    .line 38
    .line 39
    .line 40
    invoke-virtual {p3, v0}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 41
    .line 42
    .line 43
    move-result-object p3

    .line 44
    invoke-virtual {p2, p3}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    const p3, 0x7f0a0017

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p3}, LL6/c;->e(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Landroid/widget/ImageView;

    .line 56
    .line 57
    invoke-virtual {p2, p1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final n(Lt4/f;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lt4/f;->h1()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
