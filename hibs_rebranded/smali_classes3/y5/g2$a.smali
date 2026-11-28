.class public Ly5/g2$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/g2;->S1(Landroid/view/View;)V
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
.field public final synthetic i:Ly5/g2;


# direct methods
.method public constructor <init>(Ly5/g2;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/g2$a;->i:Ly5/g2;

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
    invoke-virtual {p0, p1, p2, p3}, Ly5/g2$a;->m(LL6/c;Ly4/d;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public m(LL6/c;Ly4/d;I)V
    .locals 3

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
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    check-cast p3, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 16
    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {p3, v1}, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;->setFocused(Z)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p3, p0, Ly5/g2$a;->i:Ly5/g2;

    .line 24
    .line 25
    invoke-static {p3}, Ly5/g2;->z1(Ly5/g2;)Landroid/app/Activity;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-static {p3}, LI2/l;->I(Landroid/app/Activity;)LI2/q;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {p2}, Ly4/d;->getId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p3, v1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const v2, 0x7f080491

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {p3, v1}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    const v1, 0x7f0a04b4

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Landroid/widget/ImageView;

    .line 72
    .line 73
    invoke-virtual {p3, v1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 74
    .line 75
    .line 76
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    invoke-virtual {p2}, Ly4/d;->getId()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-virtual {p3, p2}, Lu4/b;->F(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    iget-object p3, p0, Ly5/g2$a;->i:Ly5/g2;

    .line 89
    .line 90
    invoke-static {p3}, Ly5/g2;->A1(Ly5/g2;)Landroid/app/Activity;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    check-cast v0, Landroid/widget/TextView;

    .line 99
    .line 100
    invoke-static {p3, v0, p2}, Ly5/h1;->A1(Landroid/content/Context;Landroid/widget/TextView;Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result p3

    .line 104
    const v0, 0x7f0a06b4

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, Landroid/widget/ProgressBar;

    .line 112
    .line 113
    iget-object v0, p0, Ly5/g2$a;->i:Ly5/g2;

    .line 114
    .line 115
    invoke-static {v0}, Ly5/g2;->B1(Ly5/g2;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-static {p3, p1, p2, v0}, Ly5/h1;->C1(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    return-void
.end method
