.class Lcom/apple/android/music/playback/model/RadioMediaItem$2;
.super Ljava/util/HashMap;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/model/RadioMediaItem;->updatePlaybackMetadata(Ljava/util/List;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/HashMap<",
        "Ljava/lang/String;",
        "Lse/e<",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/playback/model/RadioMediaItem;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/model/RadioMediaItem;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/model/RadioMediaItem$2;->this$0:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/apple/android/music/playback/model/a;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Lcom/apple/android/music/playback/model/a;-><init>(Lcom/apple/android/music/playback/model/RadioMediaItem$2;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "TIT2"

    .line 12
    .line 13
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    new-instance p1, Lcom/apple/android/music/playback/model/b;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lcom/apple/android/music/playback/model/b;-><init>(Lcom/apple/android/music/playback/model/RadioMediaItem$2;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "WXXX"

    .line 22
    .line 23
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/playback/model/RadioMediaItem$2;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/RadioMediaItem$2;->lambda$new$1(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Lcom/apple/android/music/playback/model/RadioMediaItem$2;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/RadioMediaItem$2;->lambda$new$0(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private synthetic lambda$new$0(Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/RadioMediaItem$2;->this$0:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mStationTitle:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, Lcom/apple/android/music/playback/model/RadioMediaItem;->a(Lcom/apple/android/music/playback/model/RadioMediaItem;Ljava/lang/String;Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/model/RadioMediaItem$2;->this$0:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mStationTitle:Ljava/lang/String;

    .line 14
    .line 15
    :cond_0
    return v0
.end method

.method private synthetic lambda$new$1(Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/RadioMediaItem$2;->this$0:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mStationImageUrl:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, Lcom/apple/android/music/playback/model/RadioMediaItem;->a(Lcom/apple/android/music/playback/model/RadioMediaItem;Ljava/lang/String;Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/model/RadioMediaItem$2;->this$0:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mStationImageUrl:Ljava/lang/String;

    .line 14
    .line 15
    :cond_0
    return v0
.end method
