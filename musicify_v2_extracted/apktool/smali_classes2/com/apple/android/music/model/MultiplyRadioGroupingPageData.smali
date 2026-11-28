.class public Lcom/apple/android/music/model/MultiplyRadioGroupingPageData;
.super Lcom/apple/android/music/model/RadioGroupingPageData;
.source "MusicApp"


# instance fields
.field private multiplyLiveURLDataArray:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "liveURLDataArray"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/LiveUrlData;",
            ">;"
        }
    .end annotation
.end field

.field private rootPageModule:Lcom/apple/android/music/model/PageModule;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/MultiplyFcStructureTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "fcStructure"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/RadioGroupingPageData;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/model/MultiplyRadioGroupingPageData;->multiplyLiveURLDataArray:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getLiveURLData()Ljava/util/List;
    .locals 0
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
    iget-object p0, p0, Lcom/apple/android/music/model/MultiplyRadioGroupingPageData;->multiplyLiveURLDataArray:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRootPageModule()Lcom/apple/android/music/model/PageModule;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/MultiplyRadioGroupingPageData;->rootPageModule:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    return-object p0
.end method
