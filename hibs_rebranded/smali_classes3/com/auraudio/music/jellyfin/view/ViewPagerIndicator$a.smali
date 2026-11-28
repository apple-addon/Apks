.class public Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->i(Landroidx/viewpager/widget/ViewPager;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;->a:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onPageScrollStateChanged(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;->a:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->n:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$b;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$b;->onPageScrollStateChanged(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;->a:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->h(IF)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;->a:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->n:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$b;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$b;->onPageScrolled(IFI)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public onPageSelected(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;->a:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->b(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/widget/TextView;

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;->a:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;

    .line 22
    .line 23
    invoke-static {v2}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->c(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;->a:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->b(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;->a:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;

    .line 41
    .line 42
    invoke-static {v1}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->d(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;->a:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;

    .line 53
    .line 54
    invoke-static {v0}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->b(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget-object v1, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;->a:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;

    .line 59
    .line 60
    invoke-static {v1}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->d(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;)I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Landroid/widget/TextView;

    .line 69
    .line 70
    const v1, -0x777778

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;->a:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;

    .line 77
    .line 78
    invoke-static {v0, p1}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->e(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;I)I

    .line 79
    .line 80
    .line 81
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$a;->a:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;

    .line 82
    .line 83
    iget-object v0, v0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->n:Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$b;

    .line 84
    .line 85
    if-eqz v0, :cond_1

    .line 86
    .line 87
    invoke-interface {v0, p1}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$b;->onPageSelected(I)V

    .line 88
    .line 89
    .line 90
    :cond_1
    return-void
.end method
