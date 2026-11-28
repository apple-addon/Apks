.class public Lk5/b$b;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk5/b;->C1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Lt4/f;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Lk5/b;


# direct methods
.method public constructor <init>(Lk5/b;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk5/b$b;->i:Lk5/b;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lk5/b$b;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lk5/b$b;->o(ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic o(ILandroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lk5/b$b;->i:Lk5/b;

    .line 2
    .line 3
    invoke-static {p2, p1}, Lk5/b;->z1(Lk5/b;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lt4/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lk5/b$b;->n(LL6/c;Lt4/f;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Lt4/f;I)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Lt4/f;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0a0019

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v1, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 9
    .line 10
    .line 11
    const v0, 0x7f0a0016

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Lt4/f;->I0()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p1, v0, v1}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lp4/b;->l()Lp4/b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p2}, Lt4/f;->getId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {v0, p2}, Lp4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, p2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const v1, 0x7f080492

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p2, v0}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    const v0, 0x7f0a0017

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Landroid/widget/ImageView;

    .line 68
    .line 69
    invoke-virtual {p2, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, LL6/c;->d()Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    new-instance p2, Lk5/c;

    .line 77
    .line 78
    invoke-direct {p2, p0, p3}, Lk5/c;-><init>(Lk5/b$b;I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method
