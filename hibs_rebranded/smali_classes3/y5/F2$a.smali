.class public Ly5/F2$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/F2;->c2(Landroid/view/View;)V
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
.field public final synthetic i:Ly5/F2;


# direct methods
.method public constructor <init>(Ly5/F2;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/F2$a;->i:Ly5/F2;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Ly5/F2$a;Ly4/d;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ly5/F2$a;->o(Ly4/d;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic o(Ly4/d;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Ly5/F2$a;->i:Ly5/F2;

    .line 2
    .line 3
    invoke-static {p2}, Ly5/F2;->O1(Ly5/F2;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-static {p2, p1}, Ly5/F2;->P1(Landroid/content/Context;Ly4/d;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Ly4/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Ly5/F2$a;->n(LL6/c;Ly4/d;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Ly4/d;I)V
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
    const p3, 0x7f0a04b7

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Ly4/d;->j0()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p1, p3, v1}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 19
    .line 20
    .line 21
    new-instance p3, Ly5/E2;

    .line 22
    .line 23
    invoke-direct {p3, p0, p2}, Ly5/E2;-><init>(Ly5/F2$a;Ly4/d;)V

    .line 24
    .line 25
    .line 26
    const v1, 0x7f0a06cc

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v1, p3}, LL6/c;->o(ILandroid/view/View$OnClickListener;)LL6/c;

    .line 30
    .line 31
    .line 32
    iget-object p3, p0, Ly5/F2$a;->i:Ly5/F2;

    .line 33
    .line 34
    invoke-static {p3}, Ly5/F2;->F1(Ly5/F2;)Landroid/app/Activity;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-static {p3}, LI2/l;->I(Landroid/app/Activity;)LI2/q;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p2}, Ly4/d;->getId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v1, v2}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {p3, v1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const v2, 0x7f080491

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {p3, v1}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    const v1, 0x7f0a04b4

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Landroid/widget/ImageView;

    .line 81
    .line 82
    invoke-virtual {p3, v1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 83
    .line 84
    .line 85
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    invoke-virtual {p2}, Ly4/d;->getId()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-virtual {p3, p2}, Lu4/b;->F(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    iget-object p3, p0, Ly5/F2$a;->i:Ly5/F2;

    .line 98
    .line 99
    invoke-static {p3}, Ly5/F2;->G1(Ly5/F2;)Landroid/app/Activity;

    .line 100
    .line 101
    .line 102
    move-result-object p3

    .line 103
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Landroid/widget/TextView;

    .line 108
    .line 109
    invoke-static {p3, v0, p2}, Ly5/h1;->A1(Landroid/content/Context;Landroid/widget/TextView;Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result p3

    .line 113
    const v0, 0x7f0a06b4

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    check-cast p1, Landroid/widget/ProgressBar;

    .line 121
    .line 122
    iget-object v0, p0, Ly5/F2$a;->i:Ly5/F2;

    .line 123
    .line 124
    invoke-static {v0}, Ly5/F2;->N1(Ly5/F2;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-static {p3, p1, p2, v0}, Ly5/h1;->C1(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    return-void
.end method
