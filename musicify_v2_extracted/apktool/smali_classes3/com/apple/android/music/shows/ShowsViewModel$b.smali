.class public final Lcom/apple/android/music/shows/ShowsViewModel$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/shows/ShowsViewModel;->loadDataFromServer()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/g<",
        "Lcom/apple/android/music/model/ShowsGroupingPageResponse;",
        "Lzh/q<",
        "Lcom/apple/android/music/shows/ShowsViewModel;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/shows/ShowsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/shows/ShowsViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/shows/ShowsViewModel$b;->a:Lcom/apple/android/music/shows/ShowsViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/model/ShowsGroupingPageResponse;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/model/GroupingPageResponse;->getPageData()Lcom/apple/android/music/model/GroupingPageData;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/model/GroupingPageData;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseStorePlatformResponse;->getStorePlatformData()Ljava/util/Map;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/model/GroupingPageData;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/apple/android/music/model/BaseShow;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    :goto_0
    if-eqz v0, :cond_3

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsViewModel$b;->a:Lcom/apple/android/music/shows/ShowsViewModel;

    .line 34
    .line 35
    invoke-static {p0}, Lcom/apple/android/music/shows/ShowsViewModel;->c(Lcom/apple/android/music/shows/ShowsViewModel;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    invoke-static {p0}, Lcom/apple/android/music/shows/ShowsViewModel;->c(Lcom/apple/android/music/shows/ShowsViewModel;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseCollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    new-instance v1, LU9/d;

    .line 63
    .line 64
    invoke-static {}, Lcom/apple/android/music/shows/ShowsViewModel;->access$000()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-direct {v1, v2}, LU9/d;-><init>(Landroid/content/Context;)V

    .line 69
    .line 70
    .line 71
    new-instance v2, Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    instance-of v3, v0, Lcom/apple/android/music/model/Show;

    .line 84
    .line 85
    if-eqz v3, :cond_2

    .line 86
    .line 87
    check-cast v0, Lcom/apple/android/music/model/Show;

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseStorePlatformResponse;->getStorePlatformData()Ljava/util/Map;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-static {p0, v0, v3}, Lcom/apple/android/music/shows/ShowsViewModel;->d(Lcom/apple/android/music/shows/ShowsViewModel;Lcom/apple/android/music/model/Show;Ljava/util/Map;)Ljava/util/ArrayList;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 98
    .line 99
    .line 100
    :cond_2
    invoke-virtual {v1, v2}, LU9/d;->a(Ljava/util/ArrayList;)LF/a;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-static {p0, p1}, Lcom/apple/android/music/shows/ShowsViewModel;->g(Lcom/apple/android/music/shows/ShowsViewModel;Lcom/apple/android/music/model/ShowsGroupingPageResponse;)V

    .line 105
    .line 106
    .line 107
    invoke-static {p0, v0}, Lcom/apple/android/music/shows/ShowsViewModel;->f(Lcom/apple/android/music/shows/ShowsViewModel;LF/a;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    return-object p0

    .line 115
    :cond_3
    new-instance p0, Ljava/lang/Throwable;

    .line 116
    .line 117
    const-string p1, "loadDataFromServer error Null collectionItem "

    .line 118
    .line 119
    invoke-direct {p0, p1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    return-object p0
.end method
