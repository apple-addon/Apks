.class public final Lcom/apple/android/music/browse/q;
.super Lcom/apple/android/music/common/g;
.source "MusicApp"


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/model/TopChartsPageResponse;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/common/g;-><init>()V

    .line 3
    .line 4
    .line 5
    new-instance v1, Lcom/apple/android/music/common/J;

    .line 6
    .line 7
    new-instance v2, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 8
    .line 9
    invoke-direct {v2, p1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v1, v2, v0}, Lcom/apple/android/music/common/w0;-><init>(Lcom/apple/android/music/model/BaseCollectionItemView;Z)V

    .line 13
    .line 14
    .line 15
    new-instance p1, Lcom/apple/android/music/browse/e;

    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/apple/android/music/model/TopChartsPageResponse;->getRootPageModule()Lcom/apple/android/music/model/PageModule;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {p2}, Lcom/apple/android/music/model/TopChartsPageResponse;->getRootPageModule()Lcom/apple/android/music/model/PageModule;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-direct {p1, v2, p2}, Lcom/apple/android/music/browse/e;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 34
    .line 35
    .line 36
    new-instance p2, Ljava/util/ArrayList;

    .line 37
    .line 38
    const/4 v2, 0x2

    .line 39
    new-array v2, v2, [Lcom/apple/android/music/common/w0;

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    aput-object v1, v2, v3

    .line 43
    .line 44
    aput-object p1, v2, v0

    .line 45
    .line 46
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-direct {p2, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 51
    .line 52
    .line 53
    iput-object p2, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public final addObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final getGroupedCollectionItemAtIndex(I)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final removeObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method
