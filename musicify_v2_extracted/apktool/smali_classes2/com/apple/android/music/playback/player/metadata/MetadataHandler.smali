.class public final Lcom/apple/android/music/playback/player/metadata/MetadataHandler;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/metadata/MetadataOutput;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/metadata/MetadataHandler$Listener;
    }
.end annotation


# instance fields
.field private final listeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/player/metadata/MetadataHandler$Listener;",
            ">;"
        }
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
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/playback/player/metadata/MetadataHandler;->listeners:Ljava/util/Set;

    .line 10
    .line 11
    return-void
.end method

.method private convertMetadata(Lcom/google/android/exoplayer2/metadata/Metadata$Entry;)Lcom/apple/android/music/playback/player/metadata/MetadataItem;
    .locals 0

    .line 1
    instance-of p0, p1, Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    new-instance p0, Lcom/apple/android/music/playback/player/metadata/TextInfoFrameMetadataItem;

    .line 6
    .line 7
    check-cast p1, Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;

    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/metadata/TextInfoFrameMetadataItem;-><init>(Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    instance-of p0, p1, Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    new-instance p0, Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;

    .line 18
    .line 19
    check-cast p1, Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;

    .line 20
    .line 21
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;-><init>(Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;)V

    .line 22
    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_1
    instance-of p0, p1, Lcom/google/android/exoplayer2/metadata/id3/UrlLinkFrame;

    .line 26
    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    new-instance p0, Lcom/apple/android/music/playback/player/metadata/UrlLinkFrameMetadataItem;

    .line 30
    .line 31
    check-cast p1, Lcom/google/android/exoplayer2/metadata/id3/UrlLinkFrame;

    .line 32
    .line 33
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/metadata/UrlLinkFrameMetadataItem;-><init>(Lcom/google/android/exoplayer2/metadata/id3/UrlLinkFrame;)V

    .line 34
    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_2
    const/4 p0, 0x0

    .line 38
    return-object p0
.end method


# virtual methods
.method public addListener(Lcom/apple/android/music/playback/player/metadata/MetadataHandler$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/MetadataHandler;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onMetadata(Lcom/google/android/exoplayer2/metadata/Metadata;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/metadata/Metadata;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1, v2}, Lcom/google/android/exoplayer2/metadata/Metadata;->get(I)Lcom/google/android/exoplayer2/metadata/Metadata$Entry;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-direct {p0, v3}, Lcom/apple/android/music/playback/player/metadata/MetadataHandler;->convertMetadata(Lcom/google/android/exoplayer2/metadata/Metadata$Entry;)Lcom/apple/android/music/playback/player/metadata/MetadataItem;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_2

    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/MetadataHandler;->listeners:Ljava/util/Set;

    .line 36
    .line 37
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Lcom/apple/android/music/playback/player/metadata/MetadataHandler$Listener;

    .line 52
    .line 53
    invoke-interface {p1, v1}, Lcom/apple/android/music/playback/player/metadata/MetadataHandler$Listener;->onPlaybackMetadataUpdated(Ljava/util/List;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    return-void
.end method

.method public removeListener(Lcom/apple/android/music/playback/player/metadata/MetadataHandler$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/MetadataHandler;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
