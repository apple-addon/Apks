.class public Ly5/J3$c;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/J3;->c2(Landroid/view/View;)V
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
.field public final synthetic i:Ly5/J3;


# direct methods
.method public constructor <init>(Ly5/J3;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/J3$c;->i:Ly5/J3;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Ly5/J3$c;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ly5/J3$c;->o(ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic o(ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/J3$c;->i:Ly5/J3;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/J3;->S1(Ly5/J3;)Lz5/Y0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ly5/J3$c;->i:Ly5/J3;

    .line 10
    .line 11
    invoke-static {v0}, Ly5/J3;->S1(Ly5/J3;)Lz5/Y0;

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
    invoke-virtual {p0, p1, p2, p3}, Ly5/J3$c;->n(LL6/c;Ly4/d;I)V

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
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;->setFocused(Z)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Ly5/J3$c;->i:Ly5/J3;

    .line 32
    .line 33
    invoke-static {v0}, Ly5/J3;->O1(Ly5/J3;)Landroid/app/Activity;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, LI2/l;->I(Landroid/app/Activity;)LI2/q;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {p2}, Ly4/d;->getId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v2, v3}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v0, v2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    sget-object v2, LO2/c;->c:LO2/c;

    .line 58
    .line 59
    invoke-virtual {v0, v2}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    const v3, 0x7f080492

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, v3}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v0, v2}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const v2, 0x7f0a04b4

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v2}, LL6/c;->e(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Landroid/widget/ImageView;

    .line 86
    .line 87
    invoke-virtual {v0, v2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Ly5/J3$c;->i:Ly5/J3;

    .line 91
    .line 92
    invoke-static {v0}, Ly5/J3;->O1(Ly5/J3;)Landroid/app/Activity;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    check-cast v1, Landroid/widget/TextView;

    .line 101
    .line 102
    invoke-static {v0, v1, p2}, Ly5/J3;->Z1(Landroid/content/Context;Landroid/widget/TextView;Ly4/d;)Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    const v1, 0x7f0a06b4

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    check-cast v1, Landroid/widget/ProgressBar;

    .line 114
    .line 115
    invoke-virtual {p2}, Ly4/d;->H0()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    iget-object v2, p0, Ly5/J3$c;->i:Ly5/J3;

    .line 120
    .line 121
    invoke-static {v2}, Ly5/J3;->H1(Ly5/J3;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-static {v0, v1, p2, v2}, Ly5/J3;->P1(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    if-eqz v0, :cond_0

    .line 129
    .line 130
    iget-object p2, p0, Ly5/J3$c;->i:Ly5/J3;

    .line 131
    .line 132
    invoke-static {p2, p3}, Ly5/J3;->Q1(Ly5/J3;I)I

    .line 133
    .line 134
    .line 135
    :cond_0
    new-instance p2, Ly5/K3;

    .line 136
    .line 137
    invoke-direct {p2, p0, p3}, Ly5/K3;-><init>(Ly5/J3$c;I)V

    .line 138
    .line 139
    .line 140
    const p3, 0x7f0a06cc

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1, p3, p2}, LL6/c;->o(ILandroid/view/View$OnClickListener;)LL6/c;

    .line 144
    .line 145
    .line 146
    return-void
.end method
