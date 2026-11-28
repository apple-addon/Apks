.class public Ly5/f$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/f;->Q1(Landroid/view/View;)V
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
.field public final synthetic i:Ly5/f;


# direct methods
.method public constructor <init>(Ly5/f;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/f$a;->i:Ly5/f;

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
    invoke-virtual {p0, p1, p2, p3}, Ly5/f$a;->m(LL6/c;Ly4/d;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public m(LL6/c;Ly4/d;I)V
    .locals 1

    .line 1
    const p3, 0x7f0a04b5

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p3}, LL6/c;->e(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    check-cast p3, Landroid/widget/TextView;

    .line 9
    .line 10
    invoke-virtual {p2}, Ly4/d;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    instance-of v0, p3, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    check-cast p3, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-virtual {p3, v0}, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;->setFocused(Z)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object p3, p0, Ly5/f$a;->i:Ly5/f;

    .line 28
    .line 29
    invoke-static {p3}, Ly5/f;->E1(Ly5/f;)Landroid/app/Activity;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-static {p3}, LI2/l;->I(Landroid/app/Activity;)LI2/q;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p2}, Ly4/d;->getId()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {v0, p2}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p3, p2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    sget-object p3, LO2/c;->c:LO2/c;

    .line 54
    .line 55
    invoke-virtual {p2, p3}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    const v0, 0x7f080491

    .line 64
    .line 65
    .line 66
    invoke-virtual {p3, v0}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    invoke-virtual {p2, p3}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    const p3, 0x7f0a04b4

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, p3}, LL6/c;->e(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Landroid/widget/ImageView;

    .line 82
    .line 83
    invoke-virtual {p2, p1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 84
    .line 85
    .line 86
    return-void
.end method
