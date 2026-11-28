.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->J3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;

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
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)Landroid/widget/ProgressBar;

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
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;

    .line 2
    .line 3
    const/4 p3, 0x1

    .line 4
    invoke-static {p2, p3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;

    .line 8
    .line 9
    check-cast p1, Ljava/util/List;

    .line 10
    .line 11
    invoke-static {p2, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;Ljava/util/List;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method
