.class public Ly5/C0$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/C0;->q2(Landroid/view/View;)V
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
.field public final synthetic i:Ly5/C0;


# direct methods
.method public constructor <init>(Ly5/C0;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/C0$a;->i:Ly5/C0;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Ly5/C0$a;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ly5/C0$a;->q(ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(Ly5/C0$a;Ly4/d;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ly5/C0$a;->p(Ly4/d;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Ly4/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Ly5/C0$a;->o(LL6/c;Ly4/d;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o(LL6/c;Ly4/d;I)V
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
    new-instance v0, Ly5/A0;

    .line 22
    .line 23
    invoke-direct {v0, p0, p2}, Ly5/A0;-><init>(Ly5/C0$a;Ly4/d;)V

    .line 24
    .line 25
    .line 26
    const v2, 0x7f0a06cc

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v2, v0}, LL6/c;->o(ILandroid/view/View$OnClickListener;)LL6/c;

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Ly5/C0$a;->i:Ly5/C0;

    .line 33
    .line 34
    invoke-static {v0}, Ly5/C0;->O1(Ly5/C0;)Landroid/app/Activity;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, LI2/l;->I(Landroid/app/Activity;)LI2/q;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {p2}, Ly4/d;->getId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v2, v3}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v0, v2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    const v3, 0x7f080491

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, v3}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v0, v2}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const v2, 0x7f0a04b4

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v2}, LL6/c;->e(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Landroid/widget/ImageView;

    .line 81
    .line 82
    invoke-virtual {v0, v2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, LL6/c;->d()Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    new-instance v2, Ly5/B0;

    .line 90
    .line 91
    invoke-direct {v2, p0, p3}, Ly5/B0;-><init>(Ly5/C0$a;I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Ly5/C0$a;->i:Ly5/C0;

    .line 98
    .line 99
    invoke-static {v0}, Ly5/C0;->P1(Ly5/C0;)Landroid/app/Activity;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    check-cast v2, Landroid/widget/TextView;

    .line 108
    .line 109
    invoke-static {v0, v2, p2}, Ly5/C0;->r2(Landroid/content/Context;Landroid/widget/TextView;Ly4/d;)Z

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, Ly5/C0$a;->i:Ly5/C0;

    .line 113
    .line 114
    invoke-static {v0}, Ly5/C0;->c2(Ly5/C0;)Landroid/app/Activity;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Landroid/widget/TextView;

    .line 123
    .line 124
    invoke-static {v0, v1, p2}, Ly5/C0;->r2(Landroid/content/Context;Landroid/widget/TextView;Ly4/d;)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    const v1, 0x7f0a06b4

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    check-cast p1, Landroid/widget/ProgressBar;

    .line 136
    .line 137
    iget-object p2, p2, Ly4/d;->Yb:Ljava/lang/String;

    .line 138
    .line 139
    iget-object v1, p0, Ly5/C0$a;->i:Ly5/C0;

    .line 140
    .line 141
    invoke-static {v1}, Ly5/C0;->e2(Ly5/C0;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-static {v0, p1, p2, v1}, Ly5/C0;->g2(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    if-eqz v0, :cond_0

    .line 149
    .line 150
    iget-object p1, p0, Ly5/C0$a;->i:Ly5/C0;

    .line 151
    .line 152
    invoke-static {p1, p3}, Ly5/C0;->h2(Ly5/C0;I)I

    .line 153
    .line 154
    .line 155
    :cond_0
    return-void
.end method

.method public final synthetic p(Ly4/d;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Ly5/C0$a;->i:Ly5/C0;

    .line 2
    .line 3
    invoke-static {p2}, Ly5/C0;->j2(Ly5/C0;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-static {p2, p1}, Ly5/C0;->k2(Landroid/content/Context;Ly4/d;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic q(ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object p2, p0, Ly5/C0$a;->i:Ly5/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, LK6/b;->getDatas()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p2, v0, p1}, Ly5/C0;->i2(Ly5/C0;Ljava/util/List;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
