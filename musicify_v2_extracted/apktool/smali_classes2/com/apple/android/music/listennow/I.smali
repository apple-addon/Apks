.class public final synthetic Lcom/apple/android/music/listennow/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowFragment;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/SocialProfile;

.field public final synthetic d:Ljava/util/Map;

.field public final synthetic e:Ljava/util/Map;

.field public final synthetic f:Lcom/apple/android/music/model/BaseCollectionItemView;

.field public final synthetic g:Lcom/apple/android/music/listennow/b;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/listennow/ListenNowFragment;Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/I;->a:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/I;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/I;->c:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/I;->d:Ljava/util/Map;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/listennow/I;->e:Ljava/util/Map;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/listennow/I;->f:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/listennow/I;->g:Lcom/apple/android/music/listennow/b;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lcom/apple/android/music/listennow/ListenNowFragment;->d0:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/listennow/I;->a:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lcom/apple/android/music/listennow/I;->b:Ljava/util/List;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    invoke-static {v2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentRecommendationId()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    :goto_0
    iput-object v1, v0, Lcom/apple/android/music/listennow/ListenNowFragment;->X:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    iget-object v7, p0, Lcom/apple/android/music/listennow/I;->g:Lcom/apple/android/music/listennow/b;

    .line 33
    .line 34
    iget-object v3, p0, Lcom/apple/android/music/listennow/I;->c:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 35
    .line 36
    iget-object v4, p0, Lcom/apple/android/music/listennow/I;->d:Ljava/util/Map;

    .line 37
    .line 38
    iget-object v5, p0, Lcom/apple/android/music/listennow/I;->e:Ljava/util/Map;

    .line 39
    .line 40
    iget-object v6, p0, Lcom/apple/android/music/listennow/I;->f:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 41
    .line 42
    invoke-virtual/range {v1 .. v7}, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0
.end method
