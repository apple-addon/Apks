.class public Lcom/auraudio/music/jellyfin/activity/SearchActivity$d;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/jellyfin/activity/SearchActivity;->T3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Lcom/auraudio/music/jellyfin/activity/SearchActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/jellyfin/activity/SearchActivity;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/activity/SearchActivity$d;->i:Lcom/auraudio/music/jellyfin/activity/SearchActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/jellyfin/activity/SearchActivity$d;Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/jellyfin/activity/SearchActivity$d;->o(Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/jellyfin/activity/SearchActivity$d;->n(LL6/c;Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;I)V
    .locals 2

    .line 1
    const p3, 0x7f0a008f

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;->a(Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p1, p3, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 9
    .line 10
    .line 11
    const p3, 0x7f0a0095

    .line 12
    .line 13
    .line 14
    invoke-static {p2}, Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;->b(Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1, p3, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-static {p3}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-static {p2}, Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;->c(Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p3, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const v1, 0x7f080492

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p3, v0}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    const v0, 0x7f0a0089

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Landroid/widget/ImageView;

    .line 60
    .line 61
    invoke-virtual {p3, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, LL6/c;->d()Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    new-instance p3, Lu5/H;

    .line 69
    .line 70
    invoke-direct {p3, p0, p2}, Lu5/H;-><init>(Lcom/auraudio/music/jellyfin/activity/SearchActivity$d;Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final synthetic o(Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/jellyfin/activity/SearchActivity$d;->i:Lcom/auraudio/music/jellyfin/activity/SearchActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;->d(Lcom/auraudio/music/jellyfin/activity/SearchActivity$g;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/subsonicapi/entity/Artist;

    .line 8
    .line 9
    invoke-static {p2, p1}, Lcom/auraudio/music/jellyfin/activity/SearchActivity;->K3(Lcom/auraudio/music/jellyfin/activity/SearchActivity;Lcom/auraudio/subsonicapi/entity/Artist;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
