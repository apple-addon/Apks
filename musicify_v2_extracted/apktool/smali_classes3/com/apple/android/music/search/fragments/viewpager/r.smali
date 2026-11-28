.class public final synthetic Lcom/apple/android/music/search/fragments/viewpager/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;
.implements Lcom/airbnb/epoxy/e0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/r;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/r;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/r;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/music/G0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/r;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    const/4 p4, 0x1

    .line 11
    invoke-static {p1, p2, p4, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object p4, p0, Lcom/apple/android/music/search/fragments/viewpager/r;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p4, Lcom/apple/android/music/common/S0;

    .line 18
    .line 19
    check-cast p4, Lcom/apple/android/music/common/t0;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p4, v0, p2}, Lcom/apple/android/music/common/t0;->L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    .line 23
    .line 24
    .line 25
    move-result-object p4

    .line 26
    invoke-virtual {p4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Ljava/util/Map;

    .line 41
    .line 42
    const-string v2, "data.reco.dataSetId"

    .line 43
    .line 44
    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_0

    .line 49
    .line 50
    invoke-interface {v1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const-string v0, "seeAll"

    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/r;->c:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p0, Landroid/content/Context;

    .line 59
    .line 60
    invoke-static {p0, p2, v0, p4}, Lcom/apple/android/music/metrics/b;->K(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-static {p3, p0}, Lj8/w;->b(Landroid/view/View;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 6

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, LFa/g;

    .line 3
    .line 4
    move-object v4, p2

    .line 5
    check-cast v4, LFa/c;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/r;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/r;->b:Ljava/lang/Object;

    .line 10
    .line 11
    move-object v1, p1

    .line 12
    check-cast v1, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/r;->c:Ljava/lang/Object;

    .line 15
    .line 16
    move-object v2, p0

    .line 17
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Search2Hint;

    .line 18
    .line 19
    move v5, p3

    .line 20
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;Lcom/apple/android/music/mediaapi/models/Search2Hint;LFa/g;LFa/c;I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
