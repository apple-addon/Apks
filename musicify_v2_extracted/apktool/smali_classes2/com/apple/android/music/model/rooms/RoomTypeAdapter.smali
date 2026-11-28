.class public Lcom/apple/android/music/model/rooms/RoomTypeAdapter;
.super Lcom/google/gson/TypeAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/gson/TypeAdapter<",
        "Lcom/apple/android/music/model/rooms/RoomPageData;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/gson/TypeAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public read(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/model/rooms/RoomPageData;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/apple/android/music/model/rooms/RoomPageData;

    invoke-direct {v0}, Lcom/apple/android/music/model/rooms/RoomPageData;-><init>()V

    .line 3
    new-instance v1, Lcom/apple/android/music/model/PageModule;

    invoke-direct {v1}, Lcom/apple/android/music/model/PageModule;-><init>()V

    iput-object v1, v0, Lcom/apple/android/music/model/rooms/RoomPageData;->rootModule:Lcom/apple/android/music/model/PageModule;

    .line 4
    new-instance v1, Lcom/apple/android/music/model/MetricsBase;

    invoke-direct {v1}, Lcom/apple/android/music/model/MetricsBase;-><init>()V

    iput-object v1, v0, Lcom/apple/android/music/model/rooms/RoomPageData;->metricsBase:Lcom/apple/android/music/model/MetricsBase;

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginObject()V

    .line 7
    :goto_0
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    .line 8
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextName()Ljava/lang/String;

    move-result-object v2

    .line 9
    const-string v3, "adamIds"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 10
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginArray()V

    .line 11
    :goto_1
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 12
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 13
    :cond_0
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endArray()V

    goto :goto_0

    .line 14
    :cond_1
    const-string v3, "pageTitle"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 15
    iget-object v2, v0, Lcom/apple/android/music/model/rooms/RoomPageData;->rootModule:Lcom/apple/android/music/model/PageModule;

    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/apple/android/music/model/PageModule;->setTitle(Ljava/lang/String;)V

    goto :goto_0

    .line 16
    :cond_2
    const-string v3, "componentName"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 17
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lcom/apple/android/music/model/rooms/RoomPageData;->componentName:Ljava/lang/String;

    goto :goto_0

    .line 18
    :cond_3
    const-string v3, "metricsBase"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    .line 19
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/model/rooms/RoomTypeAdapter;->readMetricBaseData(Lcom/google/gson/stream/JsonReader;Lcom/apple/android/music/model/rooms/RoomPageData;)V

    goto :goto_0

    .line 20
    :cond_4
    const-string v3, "shouldShowAsTracklist"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    .line 21
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextBoolean()Z

    move-result v2

    iput-boolean v2, v0, Lcom/apple/android/music/model/rooms/RoomPageData;->shouldShowAsTracklist:Z

    goto :goto_0

    .line 22
    :cond_5
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->skipValue()V

    goto :goto_0

    .line 23
    :cond_6
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endObject()V

    .line 24
    iget-object p0, v0, Lcom/apple/android/music/model/rooms/RoomPageData;->rootModule:Lcom/apple/android/music/model/PageModule;

    invoke-virtual {p0, v1}, Lcom/apple/android/music/model/PageModule;->setContentIds(Ljava/util/List;)V

    return-object v0
.end method

.method public bridge synthetic read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/rooms/RoomTypeAdapter;->read(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/model/rooms/RoomPageData;

    move-result-object p0

    return-object p0
.end method

.method public readMetricBaseData(Lcom/google/gson/stream/JsonReader;Lcom/apple/android/music/model/rooms/RoomPageData;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->beginObject()V

    .line 2
    .line 3
    .line 4
    :goto_0
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->hasNext()Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    if-eqz p0, :cond_4

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string v0, "pageType"

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object p0, p2, Lcom/apple/android/music/model/rooms/RoomPageData;->metricsBase:Lcom/apple/android/music/model/MetricsBase;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/model/MetricsBase;->pageType:Ljava/lang/String;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const-string v0, "pageId"

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget-object p0, p2, Lcom/apple/android/music/model/rooms/RoomPageData;->metricsBase:Lcom/apple/android/music/model/MetricsBase;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lcom/apple/android/music/model/MetricsBase;->pageId:Ljava/lang/String;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const-string v0, "pageDetails"

    .line 49
    .line 50
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    iget-object p0, p2, Lcom/apple/android/music/model/rooms/RoomPageData;->metricsBase:Lcom/apple/android/music/model/MetricsBase;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Lcom/apple/android/music/model/MetricsBase;->pageDetails:Ljava/lang/Object;

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    const-string v0, "page"

    .line 66
    .line 67
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-eqz p0, :cond_3

    .line 72
    .line 73
    iget-object p0, p2, Lcom/apple/android/music/model/rooms/RoomPageData;->metricsBase:Lcom/apple/android/music/model/MetricsBase;

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iput-object v0, p0, Lcom/apple/android/music/model/MetricsBase;->page:Ljava/lang/String;

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_3
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->skipValue()V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_4
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->endObject()V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public write(Lcom/google/gson/stream/JsonWriter;Lcom/apple/android/music/model/rooms/RoomPageData;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public bridge synthetic write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    check-cast p2, Lcom/apple/android/music/model/rooms/RoomPageData;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/model/rooms/RoomTypeAdapter;->write(Lcom/google/gson/stream/JsonWriter;Lcom/apple/android/music/model/rooms/RoomPageData;)V

    return-void
.end method
