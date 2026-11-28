.class public Ly5/l0$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/l0;->O1(Landroid/view/View;)V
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
.field public final synthetic i:Ly5/l0;


# direct methods
.method public constructor <init>(Ly5/l0;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/l0$a;->i:Ly5/l0;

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
    check-cast p2, Ly4/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Ly5/l0$a;->m(LL6/c;Ly4/d;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public m(LL6/c;Ly4/d;I)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Ly4/d;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    const v0, 0x7f0a04b5

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, p3}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 9
    .line 10
    .line 11
    iget-object p3, p0, Ly5/l0$a;->i:Ly5/l0;

    .line 12
    .line 13
    invoke-static {p3}, Ly5/l0;->y1(Ly5/l0;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    invoke-static {p3}, LI2/l;->I(Landroid/app/Activity;)LI2/q;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p2}, Ly4/d;->getId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {v0, p2}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p3, p2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    const v0, 0x7f080491

    .line 42
    .line 43
    .line 44
    invoke-virtual {p3, v0}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    invoke-virtual {p2, p3}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    const p3, 0x7f0a04b4

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, p3}, LL6/c;->e(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Landroid/widget/ImageView;

    .line 60
    .line 61
    invoke-virtual {p2, p1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 62
    .line 63
    .line 64
    return-void
.end method
