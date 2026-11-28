.class public Lcom/auraudio/music/onlinesource/sonyhires/a$g;
.super Lw9/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation


# instance fields
.field public a:Landroid/view/ViewGroup$LayoutParams;

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/a$g;->b:Lcom/auraudio/music/onlinesource/sonyhires/a;

    .line 2
    .line 3
    invoke-direct {p0}, Lw9/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic T2(Landroid/content/Context;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/a$g;->a(Landroid/content/Context;)Landroid/widget/ImageView;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/a$g;->b:Lcom/auraudio/music/onlinesource/sonyhires/a;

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
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/onlinesource/sonyhires/a$g;->b(Landroid/content/Context;Ljava/lang/Object;Landroid/widget/ImageView;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Landroid/content/Context;Ljava/lang/Object;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, LI2/q;->u(Ljava/lang/Object;)LI2/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance p2, Lcom/auraudio/music/onlinesource/sonyhires/a$g$a;

    .line 14
    .line 15
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/onlinesource/sonyhires/a$g$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/a$g;Landroid/widget/ImageView;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 19
    .line 20
    .line 21
    return-void
.end method
