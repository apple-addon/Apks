.class public Lcom/auraudio/music/onlinesource/sonyhires/b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/b;->t2(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->C1(Lcom/auraudio/music/onlinesource/sonyhires/b;Z)Z

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "onFail: "

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v0, "requestChannel"

    .line 25
    .line 26
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->f2(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->e2(Lcom/auraudio/music/onlinesource/sonyhires/b;)Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const/4 v0, 0x0

    .line 41
    invoke-virtual {p1, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 45
    .line 46
    invoke-static {p1, v1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->T1(Lcom/auraudio/music/onlinesource/sonyhires/b;Z)Z

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 50
    .line 51
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->F1(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->C1(Lcom/auraudio/music/onlinesource/sonyhires/b;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->E1(Lcom/auraudio/music/onlinesource/sonyhires/b;)Landroid/widget/ProgressBar;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p2, v0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->C1(Lcom/auraudio/music/onlinesource/sonyhires/b;Z)Z

    .line 5
    .line 6
    .line 7
    if-eqz p1, :cond_2

    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 10
    .line 11
    invoke-static {p2, v0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->T1(Lcom/auraudio/music/onlinesource/sonyhires/b;Z)Z

    .line 12
    .line 13
    .line 14
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 15
    .line 16
    check-cast p1, Ljava/util/List;

    .line 17
    .line 18
    invoke-static {p2, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->X1(Lcom/auraudio/music/onlinesource/sonyhires/b;Ljava/util/List;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->E1(Lcom/auraudio/music/onlinesource/sonyhires/b;)Landroid/widget/ProgressBar;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/16 p2, 0x8

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 33
    .line 34
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->W1(Lcom/auraudio/music/onlinesource/sonyhires/b;)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/b;->Z1(Lcom/auraudio/music/onlinesource/sonyhires/b;Ljava/util/List;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 50
    .line 51
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->a2(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 55
    .line 56
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->b2(Lcom/auraudio/music/onlinesource/sonyhires/b;)Landroidx/core/widget/NestedScrollView;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    const/4 p2, 0x0

    .line 61
    invoke-virtual {p1, p2, p2}, Landroidx/core/widget/NestedScrollView;->scrollTo(II)V

    .line 62
    .line 63
    .line 64
    if-eqz p3, :cond_1

    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 67
    .line 68
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->c2(Lcom/auraudio/music/onlinesource/sonyhires/b;Z)Z

    .line 69
    .line 70
    .line 71
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 72
    .line 73
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->e2(Lcom/auraudio/music/onlinesource/sonyhires/b;)Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1, p2}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 78
    .line 79
    .line 80
    :cond_2
    return-void
.end method
