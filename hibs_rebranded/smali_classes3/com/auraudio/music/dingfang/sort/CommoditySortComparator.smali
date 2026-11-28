.class public Lcom/auraudio/music/dingfang/sort/CommoditySortComparator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public compare(Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;)I
    .locals 0

    .line 2
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;->getSort()I

    move-result p1

    .line 3
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;->getSort()I

    move-result p2

    if-ne p1, p2, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    if-le p1, p2, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, -0x1

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;

    check-cast p2, Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/dingfang/sort/CommoditySortComparator;->compare(Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;)I

    move-result p1

    return p1
.end method
