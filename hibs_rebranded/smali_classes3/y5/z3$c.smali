.class public Ly5/z3$c;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/z3;->X1(Landroid/view/View;)V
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
.field public final synthetic i:Ly5/z3;


# direct methods
.method public constructor <init>(Ly5/z3;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/z3$c;->i:Ly5/z3;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Ly5/z3$c;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ly5/z3$c;->o(ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic o(ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/z3$c;->i:Ly5/z3;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/z3;->Q1(Ly5/z3;)Lz5/Y0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ly5/z3$c;->i:Ly5/z3;

    .line 10
    .line 11
    invoke-static {v0}, Ly5/z3;->Q1(Ly5/z3;)Lz5/Y0;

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
    check-cast p2, Ly4/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Ly5/z3$c;->n(LL6/c;Ly4/d;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Ly4/d;I)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Ly4/d;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0a04b5

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v1, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 9
    .line 10
    .line 11
    const v0, 0x7f0a04b7

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Ly4/d;->j0()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {p1, v0, v2}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Ly5/z3$c;->i:Ly5/z3;

    .line 22
    .line 23
    invoke-static {v0}, Ly5/z3;->M1(Ly5/z3;)Landroid/app/Activity;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, LI2/l;->I(Landroid/app/Activity;)LI2/q;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {p2}, Ly4/d;->getId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v2, v3}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    const v3, 0x7f080492

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, v3}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v0, v2}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const v2, 0x7f0a04b4

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v2}, LL6/c;->e(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Landroid/widget/ImageView;

    .line 70
    .line 71
    invoke-virtual {v0, v2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Ly5/z3$c;->i:Ly5/z3;

    .line 75
    .line 76
    invoke-static {v0}, Ly5/z3;->M1(Ly5/z3;)Landroid/app/Activity;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Landroid/widget/TextView;

    .line 85
    .line 86
    invoke-static {v0, v1, p2}, Ly5/z3;->N1(Landroid/content/Context;Landroid/widget/TextView;Ly4/d;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    const v1, 0x7f0a06b4

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Landroid/widget/ProgressBar;

    .line 98
    .line 99
    invoke-virtual {p2}, Ly4/d;->H0()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    iget-object v2, p0, Ly5/z3$c;->i:Ly5/z3;

    .line 104
    .line 105
    invoke-static {v2}, Ly5/z3;->F1(Ly5/z3;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-static {v0, v1, p2, v2}, Ly5/z3;->O1(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    if-eqz v0, :cond_0

    .line 113
    .line 114
    iget-object p2, p0, Ly5/z3$c;->i:Ly5/z3;

    .line 115
    .line 116
    invoke-static {p2, p3}, Ly5/z3;->P1(Ly5/z3;I)I

    .line 117
    .line 118
    .line 119
    :cond_0
    new-instance p2, Ly5/A3;

    .line 120
    .line 121
    invoke-direct {p2, p0, p3}, Ly5/A3;-><init>(Ly5/z3$c;I)V

    .line 122
    .line 123
    .line 124
    const p3, 0x7f0a06cc

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, p3, p2}, LL6/c;->o(ILandroid/view/View$OnClickListener;)LL6/c;

    .line 128
    .line 129
    .line 130
    return-void
.end method
