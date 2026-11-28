.class public final Lcom/apple/android/music/search2/RecentlySearchedEpoxyController$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lt8/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->getTrackDownloadProgressListener(Ljava/lang/String;J)Lt8/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

.field public final synthetic c:J


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;Ljava/lang/String;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController$c;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController$c;->b:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController$c;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final getIdForDownloadProgress()Ljava/lang/String;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController$c;->c:J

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
    invoke-static {}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController$c;->b:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->access$getIdsToIndex$p(Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;)Ljava/util/Map;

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
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController$c;->a:Ljava/lang/String;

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
    invoke-static {v0}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->access$getMRecentlySearchedList$p(Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-interface {v1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    move-object v2, p0

    .line 40
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 41
    .line 42
    :cond_1
    if-eqz v2, :cond_5

    .line 43
    .line 44
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    const/4 v1, 0x1

    .line 55
    if-ne p0, v1, :cond_2

    .line 56
    .line 57
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-eqz p0, :cond_4

    .line 62
    .line 63
    const/4 p1, 0x0

    .line 64
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-eqz p0, :cond_3

    .line 77
    .line 78
    const/4 v1, 0x2

    .line 79
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 80
    .line 81
    .line 82
    :cond_3
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-eqz p0, :cond_4

    .line 87
    .line 88
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 93
    .line 94
    .line 95
    :cond_4
    :goto_1
    invoke-virtual {v0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 96
    .line 97
    .line 98
    :cond_5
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
