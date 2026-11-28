.class public Lcom/auraudio/music/ui/fragment/k1$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/k1;->C1()V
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
.field public final synthetic i:Lcom/auraudio/music/ui/fragment/k1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/k1;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/k1$a;->i:Lcom/auraudio/music/ui/fragment/k1;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/ui/fragment/k1$a;Lcom/auraudio/subsonicapi/entity/Album;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/k1$a;->o(Lcom/auraudio/subsonicapi/entity/Album;Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/subsonicapi/entity/Album;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/k1$a;->n(LL6/c;Lcom/auraudio/subsonicapi/entity/Album;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Lcom/auraudio/subsonicapi/entity/Album;I)V
    .locals 2

    .line 1
    iget-object p3, p2, Lcom/auraudio/subsonicapi/entity/Album;->title:Ljava/lang/String;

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
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    iget-object v0, p2, Lcom/auraudio/subsonicapi/entity/Album;->coverArt:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p3, v0}, LH6/a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0, p3}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const v1, 0x7f080492

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p3, v0}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    const v0, 0x7f0a0017

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Landroid/widget/ImageView;

    .line 62
    .line 63
    invoke-virtual {p3, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, LL6/c;->d()Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance p3, Lcom/auraudio/music/ui/fragment/j1;

    .line 71
    .line 72
    invoke-direct {p3, p0, p2}, Lcom/auraudio/music/ui/fragment/j1;-><init>(Lcom/auraudio/music/ui/fragment/k1$a;Lcom/auraudio/subsonicapi/entity/Album;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final synthetic o(Lcom/auraudio/subsonicapi/entity/Album;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/k1$a;->i:Lcom/auraudio/music/ui/fragment/k1;

    .line 2
    .line 3
    invoke-static {p2, p1}, Lcom/auraudio/music/ui/fragment/k1;->A1(Lcom/auraudio/music/ui/fragment/k1;Lcom/auraudio/subsonicapi/entity/Album;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
