.class public Ly5/c0$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/c0;->initUI()V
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
.field public final synthetic i:I

.field public final synthetic j:Ly5/c0;


# direct methods
.method public constructor <init>(Ly5/c0;Landroid/content/Context;ILjava/util/List;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/c0$a;->j:Ly5/c0;

    .line 2
    .line 3
    iput p5, p0, Ly5/c0$a;->i:I

    .line 4
    .line 5
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic m(Ly5/c0$a;Ly4/d;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Ly5/c0$a;->o(Ly4/d;Landroid/widget/CompoundButton;Z)V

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
    invoke-virtual {p0, p1, p2, p3}, Ly5/c0$a;->n(LL6/c;Ly4/d;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Ly4/d;I)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Ly4/d;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    const v0, 0x7f0a08ed

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, p3}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 9
    .line 10
    .line 11
    iget p3, p0, Ly5/c0$a;->i:I

    .line 12
    .line 13
    invoke-virtual {p1, v0, p3}, LL6/c;->y(II)LL6/c;

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-static {p3}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p2}, Ly4/d;->getId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p3, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    const v0, 0x7f080245

    .line 41
    .line 42
    .line 43
    invoke-virtual {p3, v0}, LI2/f;->x0(I)LI2/f;

    .line 44
    .line 45
    .line 46
    move-result-object p3

    .line 47
    const v0, 0x7f0a043e

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Landroid/widget/ImageView;

    .line 55
    .line 56
    invoke-virtual {p3, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 57
    .line 58
    .line 59
    const p3, 0x7f0a0849

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, p3}, LL6/c;->e(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Landroid/widget/Switch;

    .line 67
    .line 68
    new-instance p3, Ly5/b0;

    .line 69
    .line 70
    invoke-direct {p3, p0, p2}, Ly5/b0;-><init>(Ly5/c0$a;Ly4/d;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, p3}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2}, Ly4/d;->A0()Z

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    invoke-virtual {p1, p2}, Landroid/widget/Switch;->setChecked(Z)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final synthetic o(Ly4/d;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p1, p3}, Ly4/d;->E4(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Ly5/c0$a;->j:Ly5/c0;

    .line 5
    .line 6
    invoke-static {p1}, Ly5/c0;->B1(Ly5/c0;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Ly5/c0$a;->j:Ly5/c0;

    .line 13
    .line 14
    invoke-virtual {p0}, LK6/b;->getDatas()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-static {p1, p2}, Ly5/c0;->C1(Ly5/c0;Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method
