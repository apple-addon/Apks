.class public Lcom/apple/android/music/model/search/PageData;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private componentName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "componentName"
    .end annotation
.end field

.field private maxResultsCount:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "maxResultsCount"
    .end annotation
.end field

.field public metrics:Lcom/google/gson/internal/LinkedTreeMap;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "metrics"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/gson/internal/LinkedTreeMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public metricsBase:Lcom/apple/android/music/model/MetricsBase;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "metricsBase"
    .end annotation
.end field

.field private seeAllUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "seeAllUrl"
    .end annotation
.end field

.field private storeResults:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "bubbles"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/search/StoreResults;",
            ">;"
        }
    .end annotation
.end field

.field private swooshItemCount:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "swooshItemCount"
    .end annotation
.end field

.field private term:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "term"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/model/search/PageData;->storeResults:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getBubbles()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/search/StoreResults;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/PageData;->storeResults:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getComponentName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/PageData;->componentName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMaxResultsCount()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/PageData;->maxResultsCount:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMetricsBase()Lcom/apple/android/music/model/MetricsBase;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/PageData;->metricsBase:Lcom/apple/android/music/model/MetricsBase;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSeeAllUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/PageData;->seeAllUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSwooshItemCount()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/PageData;->swooshItemCount:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/PageData;->term:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setBubbles(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/search/StoreResults;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/search/PageData;->storeResults:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setComponentName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/search/PageData;->componentName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMaxResultsCount(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/search/PageData;->maxResultsCount:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setSeeAllUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/search/PageData;->seeAllUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSwooshItemCount(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/search/PageData;->swooshItemCount:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setTerm(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/search/PageData;->term:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
