.class public Lcom/auraudio/music/onlinesource/sonyhires/b$g;
.super Lw9/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation


# instance fields
.field public a:Landroid/view/ViewGroup$LayoutParams;

.field public b:I

.field public c:I

.field public final synthetic d:Lcom/auraudio/music/onlinesource/sonyhires/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->d:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 2
    .line 3
    invoke-direct {p0}, Lw9/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/onlinesource/sonyhires/b$g;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic c(Lcom/auraudio/music/onlinesource/sonyhires/b$g;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->c:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic d(Lcom/auraudio/music/onlinesource/sonyhires/b$g;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic e(Lcom/auraudio/music/onlinesource/sonyhires/b$g;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->b:I

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public bridge synthetic T2(Landroid/content/Context;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->a(Landroid/content/Context;)Landroid/widget/ImageView;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public a(Landroid/content/Context;)Landroid/widget/ImageView;
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lw9/a;->a(Landroid/content/Context;)Landroid/widget/ImageView;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->d:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 6
    .line 7
    const v1, 0x7f13012b

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    return-object p1
.end method

.method public bridge synthetic a0(Landroid/content/Context;Ljava/lang/Object;Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p3, Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/onlinesource/sonyhires/b$g;->f(Landroid/content/Context;Ljava/lang/Object;Landroid/widget/ImageView;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Landroid/content/Context;Ljava/lang/Object;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p3, v0}, Landroid/widget/ImageView;->setAdjustViewBounds(Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1, p2}, LI2/q;->u(Ljava/lang/Object;)LI2/g;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance p2, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;

    .line 18
    .line 19
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/onlinesource/sonyhires/b$g$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b$g;Landroid/widget/ImageView;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p2}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 23
    .line 24
    .line 25
    return-void
.end method
