.class public final Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lt8/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->getTrackDownloadProgressListener(Ljava/lang/String;J)Lt8/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

.field public final synthetic c:J


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;Ljava/lang/String;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController$c;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController$c;->b:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController$c;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final getIdForDownloadProgress()Ljava/lang/String;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController$c;->c:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final onDownloadProgressChanged(F)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController$c;->b:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->getIdsToIndex()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController$c;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-interface {v1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Ljava/lang/Integer;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object p0, v2

    .line 23
    :goto_0
    if-eqz p0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    invoke-static {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->access$getResultsHintsResponse$p(Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;)Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;->getSuggestions()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-interface {v1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Search2Hint;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move-object p0, v2

    .line 49
    :goto_1
    if-eqz p0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Search2Hint;->getContent()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    :cond_2
    if-eqz v2, :cond_6

    .line 56
    .line 57
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-eqz p0, :cond_3

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    const/4 v1, 0x1

    .line 68
    if-ne p0, v1, :cond_3

    .line 69
    .line 70
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eqz p0, :cond_5

    .line 75
    .line 76
    const/4 p1, 0x0

    .line 77
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_3
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    if-eqz p0, :cond_4

    .line 90
    .line 91
    const/4 v1, 0x2

    .line 92
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 93
    .line 94
    .line 95
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    if-eqz p0, :cond_5

    .line 100
    .line 101
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 106
    .line 107
    .line 108
    :cond_5
    :goto_2
    invoke-virtual {v0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 109
    .line 110
    .line 111
    :cond_6
    return-void
.end method

.method public final onDownloadStateChanged(Lt8/b;Lt8/d;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final shouldReceiveDownloadProgress()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
