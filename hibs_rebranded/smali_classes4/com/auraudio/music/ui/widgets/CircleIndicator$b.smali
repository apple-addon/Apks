.class public Lcom/auraudio/music/ui/widgets/CircleIndicator$b;
.super Landroid/database/DataSetObserver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/CircleIndicator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/CircleIndicator;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/CircleIndicator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/database/DataSetObserver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/database/DataSetObserver;->onChanged()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->a(Lcom/auraudio/music/ui/widgets/CircleIndicator;)Landroidx/viewpager/widget/ViewPager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->a(Lcom/auraudio/music/ui/widgets/CircleIndicator;)Landroidx/viewpager/widget/ViewPager;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lg1/a;->getCount()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-ne v0, v1, :cond_1

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 37
    .line 38
    invoke-static {v1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->d(Lcom/auraudio/music/ui/widgets/CircleIndicator;)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-ge v1, v0, :cond_2

    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 45
    .line 46
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->a(Lcom/auraudio/music/ui/widgets/CircleIndicator;)Landroidx/viewpager/widget/ViewPager;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->e(Lcom/auraudio/music/ui/widgets/CircleIndicator;I)I

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 59
    .line 60
    const/4 v1, -0x1

    .line 61
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->e(Lcom/auraudio/music/ui/widgets/CircleIndicator;I)I

    .line 62
    .line 63
    .line 64
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 65
    .line 66
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->h(Lcom/auraudio/music/ui/widgets/CircleIndicator;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method
