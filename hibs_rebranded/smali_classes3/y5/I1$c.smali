.class public Ly5/I1$c;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/I1;->k2()V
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
.field public final synthetic i:Ly5/I1;


# direct methods
.method public constructor <init>(Ly5/I1;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/I1$c;->i:Ly5/I1;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Ly5/I1$c;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ly5/I1$c;->q(ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(Ly5/I1$c;Ly4/d;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Ly5/I1$c;->p(Ly4/d;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic q(ILandroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Ly5/I1$c;->i:Ly5/I1;

    .line 2
    .line 3
    invoke-static {p2}, Ly5/I1;->a2(Ly5/I1;)Lz5/g1;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Ly5/I1$c;->i:Ly5/I1;

    .line 10
    .line 11
    invoke-static {p2}, Ly5/I1;->a2(Ly5/I1;)Lz5/g1;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p2, p1}, Lz5/g1;->onItemClick(I)V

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
    invoke-virtual {p0, p1, p2, p3}, Ly5/I1$c;->o(LL6/c;Ly4/d;I)V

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
    const v1, 0x7f0a08ed

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v1, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Ly5/I1$c;->i:Ly5/I1;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    new-array v1, v1, [Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {p2}, Ly4/d;->C0()Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/4 v3, 0x0

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p2}, Ly4/d;->C0()Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    :goto_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    aput-object v2, v1, v3

    .line 38
    .line 39
    const v2, 0x7f13068f

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v2, v1}, Landroidx/fragment/app/Fragment;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const v1, 0x7f0a08d8

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v1, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 50
    .line 51
    .line 52
    new-instance v0, Ly5/J1;

    .line 53
    .line 54
    invoke-direct {v0, p0, p2, p3}, Ly5/J1;-><init>(Ly5/I1$c;Ly4/d;I)V

    .line 55
    .line 56
    .line 57
    const v1, 0x7f0a0443

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v1, v0}, LL6/c;->o(ILandroid/view/View$OnClickListener;)LL6/c;

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {p2}, Ly4/d;->getId()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {v1, p2}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {v0, p2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    sget-object v0, LO2/c;->c:LO2/c;

    .line 88
    .line 89
    invoke-virtual {p2, v0}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    const v0, 0x7f080245

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2, v0}, LI2/f;->x0(I)LI2/f;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    const v0, 0x7f0a043e

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Landroid/widget/ImageView;

    .line 108
    .line 109
    invoke-virtual {p2, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1}, LL6/c;->d()Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    new-instance p2, Ly5/K1;

    .line 117
    .line 118
    invoke-direct {p2, p0, p3}, Ly5/K1;-><init>(Ly5/I1$c;I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method public final synthetic p(Ly4/d;ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object p3, p0, Ly5/I1$c;->i:Ly5/I1;

    .line 2
    .line 3
    invoke-static {p3}, Ly5/I1;->b2(Ly5/I1;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p3, v0, p1, p2}, Ly5/I1;->c2(Ly5/I1;Landroid/content/Context;Ly4/d;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
