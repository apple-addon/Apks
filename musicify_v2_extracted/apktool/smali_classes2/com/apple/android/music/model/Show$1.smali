.class Lcom/apple/android/music/model/Show$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/model/Show;->setTvSeasonList(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/apple/android/music/model/TvSeason;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/model/Show;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/Show;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Show$1;->this$0:Lcom/apple/android/music/model/Show;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public compare(Lcom/apple/android/music/model/TvSeason;Lcom/apple/android/music/model/TvSeason;)I
    .locals 0

    .line 2
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseShow;->getReleaseDate()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2}, Lcom/apple/android/music/model/BaseShow;->getReleaseDate()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/model/TvSeason;

    check-cast p2, Lcom/apple/android/music/model/TvSeason;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/model/Show$1;->compare(Lcom/apple/android/music/model/TvSeason;Lcom/apple/android/music/model/TvSeason;)I

    move-result p0

    return p0
.end method
