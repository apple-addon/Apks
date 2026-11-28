.class public Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;
.super Lg1/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public c:Landroid/view/ViewGroup$LayoutParams;

.field public final synthetic d:Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;Landroid/content/Context;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->d:Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lg1/a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->b:Ljava/util/List;

    .line 12
    .line 13
    new-instance p1, Landroid/view/ViewGroup$LayoutParams;

    .line 14
    .line 15
    const/4 v0, -0x1

    .line 16
    invoke-direct {p1, v0, v0}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->c:Landroid/view/ViewGroup$LayoutParams;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->a:Landroid/content/Context;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->b:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lg1/a;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public destroyItem(Landroid/view/ViewGroup;ILjava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->d:Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;

    .line 2
    .line 3
    iget-object p3, p3, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->c:Ljava/util/Map;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->b:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-interface {p3, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Landroid/view/View;

    .line 16
    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public instantiateItem(Landroid/view/ViewGroup;I)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->d:Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;

    .line 14
    .line 15
    iget-object v1, v1, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->c:Ljava/util/Map;

    .line 16
    .line 17
    invoke-interface {v1, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    new-instance v1, Landroid/widget/ImageView;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->a:Landroid/content/Context;

    .line 26
    .line 27
    invoke-direct {v1, v2}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->c:Landroid/view/ViewGroup$LayoutParams;

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 36
    .line 37
    .line 38
    sget-object v0, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->d:Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;

    .line 44
    .line 45
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->c:Ljava/util/Map;

    .line 46
    .line 47
    invoke-interface {v0, p2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->d:Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;

    .line 52
    .line 53
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->c:Ljava/util/Map;

    .line 54
    .line 55
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    move-object v1, p2

    .line 60
    check-cast v1, Landroid/widget/ImageView;

    .line 61
    .line 62
    :goto_0
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 63
    .line 64
    .line 65
    return-object v1
.end method

.method public isViewFromObject(Landroid/view/View;Ljava/lang/Object;)Z
    .locals 0

    if-ne p1, p2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method
