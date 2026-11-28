.class public Lcom/apple/android/music/model/MultiplyRadioGroupingResponse;
.super Lcom/apple/android/music/model/RadioGroupingResponse;
.source "MusicApp"


# instance fields
.field private pageData:Lcom/apple/android/music/model/MultiplyRadioGroupingPageData;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "pageData"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/RadioGroupingResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/model/MultiplyRadioGroupingPageData;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/android/music/model/MultiplyRadioGroupingPageData;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/model/MultiplyRadioGroupingResponse;->pageData:Lcom/apple/android/music/model/MultiplyRadioGroupingPageData;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getItemIds()Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/model/MultiplyRadioGroupingResponse;->pageData:Lcom/apple/android/music/model/MultiplyRadioGroupingPageData;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/model/MultiplyRadioGroupingPageData;->getRootPageModule()Lcom/apple/android/music/model/PageModule;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/model/RadioGroupingResponse;->collectItemIds(Lcom/apple/android/music/model/PageModule;Ljava/util/Set;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public getPageData()Lcom/apple/android/music/model/RadioGroupingPageData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/MultiplyRadioGroupingResponse;->pageData:Lcom/apple/android/music/model/MultiplyRadioGroupingPageData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRootPageModule()Lcom/apple/android/music/model/PageModule;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/MultiplyRadioGroupingResponse;->pageData:Lcom/apple/android/music/model/MultiplyRadioGroupingPageData;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/MultiplyRadioGroupingPageData;->getRootPageModule()Lcom/apple/android/music/model/PageModule;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
