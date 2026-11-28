.class public abstract Lcom/apple/android/music/model/RadioGroupingPageData;
.super Lcom/apple/android/music/model/PageModule;
.source "MusicApp"


# instance fields
.field liveURLData:Lcom/apple/android/music/model/LiveUrlData;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "liveURLData"
    .end annotation
.end field

.field public metricsBase:Lcom/apple/android/music/model/MetricsBase;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "metricsBase"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getLiveURLData()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/model/LiveUrlData;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/model/RadioGroupingPageData;->liveURLData:Lcom/apple/android/music/model/LiveUrlData;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-object v0
.end method

.method public abstract getRootPageModule()Lcom/apple/android/music/model/PageModule;
.end method
