.class public Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;
.super Lcom/apple/android/music/model/GroupingPageData;
.source "MusicApp"


# instance fields
.field private linksPageModule:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/GenresLinksTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "links"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation
.end field

.field private radioLinks:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/GenresLinksTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "radioLinks"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/GroupingPageData;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;->linksPageModule:Ljava/util/List;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;->radioLinks:Ljava/util/List;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getLinksPageModule()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;->linksPageModule:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRadioLinks()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BrowseNavigationGroupingPageData;->radioLinks:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method
