.class public Lcom/auraudio/music/ui/adapters3/l$a;
.super Landroidx/recyclerview/widget/RecyclerView$E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters3/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/widget/RelativeLayout;

.field public c:Lcom/auraudio/music/ui/widgets/BlockingImageView;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public final synthetic f:Lcom/auraudio/music/ui/adapters3/l;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters3/l;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/l$a;->f:Lcom/auraudio/music/ui/adapters3/l;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$E;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters3/l$a;->a:Landroid/view/View;

    .line 7
    .line 8
    const p1, 0x7f0a06cf

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 16
    .line 17
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/l$a;->b:Landroid/widget/RelativeLayout;

    .line 18
    .line 19
    const p1, 0x7f0a0017

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 27
    .line 28
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/l$a;->c:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 29
    .line 30
    const p1, 0x7f0a0019

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroid/widget/TextView;

    .line 38
    .line 39
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/l$a;->d:Landroid/widget/TextView;

    .line 40
    .line 41
    const p1, 0x7f0a0012

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Landroid/widget/TextView;

    .line 49
    .line 50
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/l$a;->e:Landroid/widget/TextView;

    .line 51
    .line 52
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/adapters3/l$a;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters3/l$a;->a:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/adapters3/l$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters3/l$a;->c:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/adapters3/l$a;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters3/l$a;->e:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/adapters3/l$a;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters3/l$a;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method
